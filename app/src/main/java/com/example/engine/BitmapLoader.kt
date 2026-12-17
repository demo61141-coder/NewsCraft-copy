package com.example.engine

import android.app.ActivityManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Movie
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.util.LruCache
import com.example.R
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import java.io.File
import java.io.FileInputStream
import java.io.InputStream
import java.util.Collections
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors

data class VideoProbeMeta(
    val durationMs: Long,
    val width: Int,
    val height: Int
)

/**
 * Low-RAM optimized media decoder and bounded cache (safe for 1GB-2GB RAM phones)
 * with non-blocking background frame decoding for lag-free live editor playback.
 */
class BitmapLoader(private val context: Context) {

    private val maxCacheBytes: Int by lazy {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
        val memClassMb = am?.memoryClass ?: 64
        val budgetMb = if (memClassMb <= 128) {
            (memClassMb / 12).coerceIn(5, 8)
        } else {
            (memClassMb / 10).coerceIn(8, 16)
        }
        budgetMb * 1024 * 1024
    }

    private val bitmapCache = object : LruCache<String, Bitmap>(maxCacheBytes) {
        override fun sizeOf(key: String, value: Bitmap): Int =
            if (value.isRecycled) 0 else value.byteCount
    }

    private val lastFrameByUri = object : LruCache<String, Bitmap>(8) {}
    private val blurCache = object : LruCache<String, Bitmap>(6) {}
    private val gifMovieCache = object : LruCache<String, Movie>(4) {}
    private val videoUriCache = ConcurrentHashMap<String, Boolean>(32)

    private val pendingDecodeKeys = Collections.synchronizedSet(HashSet<String>())
    private val decodeExecutor = Executors.newSingleThreadExecutor()

    private val _frameReadyEvents = MutableSharedFlow<Long>(
        replay = 0,
        extraBufferCapacity = 8,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val frameReadyEvents: SharedFlow<Long> = _frameReadyEvents.asSharedFlow()

    private var cachedRetrieverUri: String? = null
    private var cachedRetriever: MediaMetadataRetriever? = null

    @Synchronized
    fun clearCache() {
        bitmapCache.evictAll()
        lastFrameByUri.evictAll()
        blurCache.evictAll()
        gifMovieCache.evictAll()
        videoUriCache.clear()
        pendingDecodeKeys.clear()
        runCatching { cachedRetriever?.release() }
        cachedRetriever = null
        cachedRetrieverUri = null
    }

    @Synchronized
    fun trimMemory(aggressive: Boolean) {
        if (aggressive) {
            clearCache()
        } else {
            bitmapCache.trimToSize(maxCacheBytes / 3)
            blurCache.evictAll()
        }
    }

    fun loadLogoMovieIfGif(uriStr: String?): Movie? {
        if (uriStr.isNullOrBlank()) return null
        gifMovieCache.get(uriStr)?.let { return it }
        return runCatching {
            val parsed = Uri.parse(uriStr)
            val mime = if (parsed.scheme == "file") "" else (context.contentResolver.getType(parsed) ?: "")
            if (!mime.contains("gif", ignoreCase = true) && !uriStr.endsWith(".gif", ignoreCase = true)) {
                return null
            }
            @Suppress("DEPRECATION")
            openStream(parsed)?.use { stream ->
                val bytes = stream.readBytes()
                val movie = Movie.decodeByteArray(bytes, 0, bytes.size)
                if (movie != null && movie.duration() > 0) {
                    gifMovieCache.put(uriStr, movie)
                    movie
                } else {
                    null
                }
            }
        }.getOrNull()
    }

    fun loadBitmap(
        uriStr: String,
        targetMaxDim: Int = 720,
        videoTimeMs: Long = 0L,
        allowSyncDecode: Boolean = true
    ): Bitmap? {
        val isVideo = isVideoUri(uriStr)
        val timeBucket = if (isVideo) videoTimeMs / 66L else 0L
        val cacheKey = "$uriStr@$targetMaxDim@$timeBucket"
        bitmapCache.get(cacheKey)?.let { if (!it.isRecycled) return it }

        if (uriStr.startsWith("drawable://")) {
            val bmp = decodeDrawable(uriStr, targetMaxDim)
            if (bmp != null) {
                bitmapCache.put(cacheKey, bmp)
                lastFrameByUri.put(uriStr, bmp)
            }
            return bmp
        }

        if (!allowSyncDecode) {
            if (pendingDecodeKeys.add(cacheKey)) {
                decodeExecutor.execute {
                    try {
                        val decoded = if (isVideo) {
                            decodeVideoFrame(uriStr, targetMaxDim, videoTimeMs)
                        } else {
                            decodeImageUri(uriStr, targetMaxDim)
                        }
                        if (decoded != null) {
                            bitmapCache.put(cacheKey, decoded)
                            lastFrameByUri.put(uriStr, decoded)
                            _frameReadyEvents.tryEmit(System.nanoTime())
                        }
                    } finally {
                        pendingDecodeKeys.remove(cacheKey)
                    }
                }
            }
            return lastFrameByUri.get(uriStr)?.takeIf { !it.isRecycled }
        }

        val bmp = if (isVideo) {
            decodeVideoFrame(uriStr, targetMaxDim, videoTimeMs)
        } else {
            decodeImageUri(uriStr, targetMaxDim)
        }

        if (bmp != null) {
            bitmapCache.put(cacheKey, bmp)
            lastFrameByUri.put(uriStr, bmp)
        }
        return bmp
    }

    fun loadBlurredBackdrop(uriStr: String, sourceBitmap: Bitmap): Bitmap? {
        if (sourceBitmap.isRecycled || sourceBitmap.width <= 0 || sourceBitmap.height <= 0) return null
        blurCache.get(uriStr)?.let { if (!it.isRecycled) return it }
        return runCatching {
            val tinyW = 24
            val tinyH = ((24f * sourceBitmap.height) / sourceBitmap.width.coerceAtLeast(1)).toInt().coerceIn(14, 42)
            val tiny = Bitmap.createScaledBitmap(sourceBitmap, tinyW, tinyH, true)
            blurCache.put(uriStr, tiny)
            tiny
        }.getOrNull()
    }

    fun loadDefaultLogoBitmap(
        customUri: String?,
        targetSize: Int = 256,
        allowSyncDecode: Boolean = true
    ): Bitmap? {
        return if (!customUri.isNullOrBlank()) {
            loadBitmap(customUri, targetSize, allowSyncDecode = allowSyncDecode)
        } else {
            loadBitmap("drawable://img_default_news_logo", targetSize, allowSyncDecode = allowSyncDecode)
        }
    }

    fun drawGifFrame(
        canvas: Canvas,
        movie: Movie,
        timeMs: Long,
        left: Float,
        top: Float,
        size: Float,
        alpha: Int
    ) {
        val dur = movie.duration().coerceAtLeast(1)
        movie.setTime((timeMs % dur).toInt())
        val scaleX = size / movie.width().coerceAtLeast(1)
        val scaleY = size / movie.height().coerceAtLeast(1)
        val scale = minOf(scaleX, scaleY)
        canvas.save()
        canvas.translate(left, top)
        canvas.scale(scale, scale)
        @Suppress("DEPRECATION")
        movie.draw(canvas, 0f, 0f)
        canvas.restore()
    }

    /**
     * Standalone video frame decode for Trim & Crop modal (runs safely on caller IO thread).
     */
    fun decodeVideoPreviewFrame(uriStr: String, targetMaxDim: Int, timeMs: Long): Bitmap? {
        return if (isVideoUri(uriStr)) {
            decodeVideoFrame(uriStr, targetMaxDim, timeMs)
        } else {
            loadBitmap(uriStr, targetMaxDim, allowSyncDecode = true)
        }
    }

    private fun decodeDrawable(uriStr: String, targetMaxDim: Int): Bitmap? {
        val resId = when (uriStr.removePrefix("drawable://")) {
            "img_sample_news_city" -> R.drawable.img_sample_news_city
            "img_sample_news_tech" -> R.drawable.img_sample_news_tech
            "img_studio_hero" -> R.drawable.img_studio_hero
            "img_default_news_logo" -> R.drawable.img_default_news_logo
            else -> R.drawable.img_sample_news_city
        }
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeResource(context.resources, resId, bounds)
        val sample = calculateInSampleSize(bounds.outWidth, bounds.outHeight, targetMaxDim)
        val opts = BitmapFactory.Options().apply {
            inSampleSize = sample
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        return BitmapFactory.decodeResource(context.resources, resId, opts)
    }

    private fun decodeImageUri(uriStr: String, targetMaxDim: Int): Bitmap? {
        return try {
            val uri = Uri.parse(uriStr)
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            openStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return null
            val sample = calculateInSampleSize(bounds.outWidth, bounds.outHeight, targetMaxDim)
            val mime = bounds.outMimeType.orEmpty()
            val needsAlpha = mime.contains("png", ignoreCase = true) ||
                mime.contains("webp", ignoreCase = true) ||
                uriStr.endsWith(".png", ignoreCase = true) ||
                uriStr.endsWith(".webp", ignoreCase = true)
            val opts = BitmapFactory.Options().apply {
                inSampleSize = sample
                inPreferredConfig = if (needsAlpha) Bitmap.Config.ARGB_8888 else Bitmap.Config.RGB_565
            }
            val decoded = try {
                openStream(uri)?.use { BitmapFactory.decodeStream(it, null, opts) }
            } catch (_: OutOfMemoryError) {
                trimMemory(aggressive = true)
                val retryOpts = BitmapFactory.Options().apply {
                    inSampleSize = (sample * 2).coerceAtLeast(2)
                    inPreferredConfig = Bitmap.Config.RGB_565
                }
                runCatching {
                    openStream(uri)?.use { BitmapFactory.decodeStream(it, null, retryOpts) }
                }.getOrNull()
            }
            decoded?.let { scaleDownIfNeeded(it, (targetMaxDim * 1.25f).toInt().coerceAtLeast(targetMaxDim)) }
        } catch (_: Throwable) {
            null
        }
    }

    @Synchronized
    private fun decodeVideoFrame(uriStr: String, targetMaxDim: Int, timeMs: Long): Bitmap? {
        return try {
            if (cachedRetrieverUri != uriStr || cachedRetriever == null) {
                runCatching { cachedRetriever?.release() }
                cachedRetriever = MediaMetadataRetriever().apply {
                    setDataSource(context, Uri.parse(uriStr))
                }
                cachedRetrieverUri = uriStr
            }
            val retriever = cachedRetriever ?: return null
            val raw = retriever.getFrameAtTime(
                timeMs.coerceAtLeast(0L) * 1000L,
                MediaMetadataRetriever.OPTION_CLOSEST_SYNC
            ) ?: retriever.frameAtTime
            raw?.let { scaleDownIfNeeded(it, targetMaxDim) }
        } catch (_: Throwable) {
            null
        }
    }

    private fun isVideoUri(uriStr: String): Boolean {
        if (uriStr.startsWith("drawable://") || uriStr.startsWith("scene://")) return false
        videoUriCache[uriStr]?.let { return it }
        val result = uriStr.endsWith(".mp4", ignoreCase = true) ||
            uriStr.endsWith(".mov", ignoreCase = true) ||
            uriStr.endsWith(".mkv", ignoreCase = true) ||
            uriStr.endsWith(".webm", ignoreCase = true) ||
            (runCatching { context.contentResolver.getType(Uri.parse(uriStr)) }.getOrNull()?.startsWith("video/") == true)
        if (videoUriCache.size < 64) {
            videoUriCache[uriStr] = result
        }
        return result
    }

    private fun openStream(uri: Uri): InputStream? {
        if (uri.scheme == "file") {
            val path = uri.path ?: return null
            val file = File(path)
            return if (file.exists()) FileInputStream(file) else null
        }
        return context.contentResolver.openInputStream(uri)
    }

    private fun calculateInSampleSize(rawW: Int, rawH: Int, targetMaxDim: Int): Int {
        if (rawW <= 0 || rawH <= 0) return 1
        var inSampleSize = 1
        val maxSide = maxOf(rawW, rawH)
        while ((maxSide / inSampleSize) > targetMaxDim * 2) {
            inSampleSize *= 2
        }
        return inSampleSize.coerceAtLeast(1)
    }

    private fun scaleDownIfNeeded(bitmap: Bitmap, targetMaxDim: Int): Bitmap {
        val maxSide = maxOf(bitmap.width, bitmap.height)
        if (maxSide <= targetMaxDim) return bitmap
        val ratio = targetMaxDim.toFloat() / maxSide.toFloat()
        val newW = (bitmap.width * ratio).toInt().coerceAtLeast(1)
        val newH = (bitmap.height * ratio).toInt().coerceAtLeast(1)
        val scaled = Bitmap.createScaledBitmap(bitmap, newW, newH, true)
        if (scaled !== bitmap) bitmap.recycle()
        return scaled
    }

    fun probeVideoMetadata(uri: Uri): VideoProbeMeta {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(context, uri)
            val dur = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
                ?.toLongOrNull() ?: 5000L
            val w = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH)
                ?.toIntOrNull() ?: 1280
            val h = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT)
                ?.toIntOrNull() ?: 720
            val rot = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)
                ?.toIntOrNull() ?: 0
            val swapped = rot == 90 || rot == 270
            VideoProbeMeta(
                durationMs = dur.coerceAtLeast(1000L),
                width = if (swapped) h else w,
                height = if (swapped) w else h
            )
        } catch (_: Throwable) {
            VideoProbeMeta(durationMs = 5000L, width = 1280, height = 720)
        } finally {
            runCatching { retriever.release() }
        }
    }

    fun probeVideoDurationMs(uri: Uri): Long = probeVideoMetadata(uri).durationMs

    fun probeAudioDurationMs(uri: Uri): Long {
        val retriever = MediaMetadataRetriever()
        return try {
            retriever.setDataSource(context, uri)
            val dur = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
                ?.toLongOrNull() ?: 0L
            dur
        } catch (_: Throwable) {
            0L
        } finally {
            runCatching { retriever.release() }
        }
    }
}
