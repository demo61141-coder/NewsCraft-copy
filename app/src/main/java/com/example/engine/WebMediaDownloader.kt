package com.example.engine

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID

data class WebMediaDownloadResult(
    val fileUri: String,
    val isGif: Boolean,
    val byteSize: Long,
    val errorMessage: String? = null
)

/**
 * Play-Policy-compliant downloader that fetches photos and animated GIFs from web URLs or
 * base64 data URIs directly into app-private permanent vault storage (`filesDir/custom_assets/`).
 * Requires only INTERNET permission (zero broad external storage permissions).
 */
object WebMediaDownloader {

    private const val MAX_DOWNLOAD_BYTES = 18 * 1024 * 1024 // 18 MB safety cap
    private const val MAX_PHOTO_DIM = 1280
    private const val USER_AGENT =
        "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36"

    suspend fun downloadImageOrGifToVault(
        context: Context,
        rawUrl: String,
        refererUrl: String? = null
    ): WebMediaDownloadResult = withContext(Dispatchers.IO) {
        val cleaned = rawUrl.trim()
        if (cleaned.isEmpty()) {
            return@withContext WebMediaDownloadResult("", false, 0L, "ছবির লিংক খালি রয়েছে")
        }

        val vaultDir = File(context.filesDir, "custom_assets").apply { if (!exists()) mkdirs() }

        // 1. Support inline data:image/...;base64,... (frequently served by Google Images thumbnails)
        if (cleaned.startsWith("data:image/", ignoreCase = true)) {
            return@withContext decodeAndSaveDataUri(vaultDir, cleaned)
        }

        // 2. HTTP / HTTPS download
        if (!cleaned.startsWith("https://", ignoreCase = true) && !cleaned.startsWith("http://", ignoreCase = true)) {
            return@withContext WebMediaDownloadResult("", false, 0L, "সঠিক http/https ছবি বা GIF লিংক দিন")
        }

        val fetched = fetchBytesFollowingRedirects(cleaned, refererUrl)
            ?: return@withContext WebMediaDownloadResult(
                "",
                false,
                0L,
                "ছবিটি ডাউনলোড করা যায়নি। ইন্টারনেট সংযোগ দেখুন বা অন্য ছবি বেছে নিন।"
            )

        val (bytes, contentType) = fetched
        saveValidatedImageBytes(vaultDir, bytes, contentType, cleaned)
    }

    private fun decodeAndSaveDataUri(vaultDir: File, dataUri: String): WebMediaDownloadResult {
        val commaIdx = dataUri.indexOf(',')
        if (commaIdx <= 0 || commaIdx >= dataUri.length - 1) {
            return WebMediaDownloadResult("", false, 0L, "ছবির ডাটা সঠিক নয়")
        }
        val header = dataUri.substring(0, commaIdx).lowercase()
        val payload = dataUri.substring(commaIdx + 1)
        val mime = header.removePrefix("data:").substringBefore(';')
        val bytes = runCatching {
            if (header.contains(";base64")) {
                Base64.decode(payload, Base64.DEFAULT)
            } else {
                Uri.decode(payload).toByteArray(Charsets.UTF_8)
            }
        }.getOrNull() ?: return WebMediaDownloadResult("", false, 0L, "ছবিটি ডিকোড করা যায়নি")

        return saveValidatedImageBytes(vaultDir, bytes, mime, dataUri)
    }

    private fun fetchBytesFollowingRedirects(
        startUrl: String,
        refererUrl: String?
    ): Pair<ByteArray, String>? {
        var currentUrl = startUrl
        var redirects = 0
        while (redirects < 5) {
            var conn: HttpURLConnection? = null
            try {
                conn = (URL(currentUrl).openConnection() as HttpURLConnection).apply {
                    instanceFollowRedirects = true
                    connectTimeout = 15_000
                    readTimeout = 20_000
                    requestMethod = "GET"
                    setRequestProperty("User-Agent", USER_AGENT)
                    setRequestProperty("Accept", "image/avif,image/webp,image/apng,image/gif,image/*,*/*;q=0.8")
                    if (!refererUrl.isNullOrBlank()) {
                        setRequestProperty("Referer", refererUrl)
                    }
                }
                val code = conn.responseCode
                if (code in 300..399) {
                    val loc = conn.getHeaderField("Location")
                    conn.disconnect()
                    if (loc.isNullOrBlank()) return null
                    currentUrl = URL(URL(currentUrl), loc).toString()
                    redirects++
                    continue
                }
                if (code !in 200..299) {
                    conn.disconnect()
                    return null
                }
                val mime = (conn.contentType ?: "").lowercase()
                val baos = ByteArrayOutputStream()
                conn.inputStream.use { input ->
                    val buf = ByteArray(16 * 1024)
                    var total = 0
                    while (true) {
                        val read = input.read(buf)
                        if (read <= 0) break
                        total += read
                        if (total > MAX_DOWNLOAD_BYTES) {
                            return null
                        }
                        baos.write(buf, 0, read)
                    }
                }
                return baos.toByteArray() to mime
            } catch (_: Throwable) {
                return null
            } finally {
                runCatching { conn?.disconnect() }
            }
        }
        return null
    }

    internal fun detectGifMagicBytes(bytes: ByteArray): Boolean {
        if (bytes.size < 6) return false
        return bytes[0] == 'G'.code.toByte() &&
            bytes[1] == 'I'.code.toByte() &&
            bytes[2] == 'F'.code.toByte() &&
            bytes[3] == '8'.code.toByte() &&
            (bytes[4] == '7'.code.toByte() || bytes[4] == '9'.code.toByte()) &&
            bytes[5] == 'a'.code.toByte()
    }

    private fun saveValidatedImageBytes(
        vaultDir: File,
        bytes: ByteArray,
        contentType: String,
        sourceHint: String
    ): WebMediaDownloadResult {
        if (bytes.size < 64) {
            return WebMediaDownloadResult("", false, 0L, "ফাইলটি ছবি বা GIF নয়")
        }

        // Preserve animated GIFs untouched so multi-frame playback works smoothly
        val isGif = detectGifMagicBytes(bytes) ||
            contentType.contains("image/gif") ||
            sourceHint.substringBefore('?').endsWith(".gif", ignoreCase = true)

        if (isGif && detectGifMagicBytes(bytes)) {
            val outFile = File(vaultDir, "asset_web_${UUID.randomUUID()}.gif")
            FileOutputStream(outFile).use { it.write(bytes) }
            return WebMediaDownloadResult(
                fileUri = Uri.fromFile(outFile).toString(),
                isGif = true,
                byteSize = outFile.length()
            )
        }

        // Validate & decode bitmap safely with downscaling to <= MAX_PHOTO_DIM
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
        if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
            return WebMediaDownloadResult(
                "",
                false,
                0L,
                "এই লিংকটি সরাসরি ছবি নয় (HTML পেজ)। ছবির উপর চাপ দিয়ে ধরুন বা অন্য ছবি বেছে নিন।"
            )
        }

        var sample = 1
        while ((bounds.outWidth / 2) / sample >= MAX_PHOTO_DIM &&
            (bounds.outHeight / 2) / sample >= MAX_PHOTO_DIM
        ) {
            sample *= 2
        }
        val opts = BitmapFactory.Options().apply {
            inSampleSize = sample
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }
        val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts)
            ?: return WebMediaDownloadResult("", false, 0L, "ছবিটি প্রসেস করা যায়নি")

        val maxSide = maxOf(decoded.width, decoded.height)
        val finalBmp = if (maxSide > MAX_PHOTO_DIM) {
            val ratio = MAX_PHOTO_DIM.toFloat() / maxSide.toFloat()
            val scaled = Bitmap.createScaledBitmap(
                decoded,
                (decoded.width * ratio).toInt().coerceAtLeast(1),
                (decoded.height * ratio).toInt().coerceAtLeast(1),
                true
            )
            if (scaled !== decoded) decoded.recycle()
            scaled
        } else {
            decoded
        }

        val keepAlpha = contentType.contains("png") ||
            contentType.contains("webp") ||
            sourceHint.substringBefore('?').endsWith(".png", ignoreCase = true) ||
            sourceHint.substringBefore('?').endsWith(".webp", ignoreCase = true) ||
            finalBmp.hasAlpha()
        val ext = if (keepAlpha) "png" else "jpg"
        val outFile = File(vaultDir, "asset_web_${UUID.randomUUID()}.$ext")
        FileOutputStream(outFile).use { out ->
            if (keepAlpha) {
                finalBmp.compress(Bitmap.CompressFormat.PNG, 100, out)
            } else {
                finalBmp.compress(Bitmap.CompressFormat.JPEG, 90, out)
            }
        }
        finalBmp.recycle()

        return WebMediaDownloadResult(
            fileUri = Uri.fromFile(outFile).toString(),
            isGif = false,
            byteSize = outFile.length()
        )
    }
}
