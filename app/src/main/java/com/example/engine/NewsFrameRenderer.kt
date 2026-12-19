package com.example.engine

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.core.content.res.ResourcesCompat
import com.example.R
import com.example.data.StudioSettings
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.ClipType
import com.example.model.FitMode
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LowerThirdStyle
import com.example.model.MediaClip
import com.example.model.MotionCardStyle
import com.example.model.NewsFilter
import com.example.model.NewsProject
import com.example.model.NewsTransition
import com.example.model.OverlayStyle
import com.example.model.OverlayVideoItem
import com.example.model.PhotoMotionPreset
import com.example.model.StickerMotion
import com.example.model.SubtitleAnimation
import com.example.model.SubtitleFontOption
import com.example.model.SubtitleLineMode
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import com.example.model.VectorPathPreset
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Unified WYSIWYG broadcast frame renderer with Smart Auto-Fit (never crops subjects on 9:16),
 * cached layouts/shaders for ultra-fast rendering, and English + Bengali typography.
 */
class NewsFrameRenderer(
    context: Context,
    private val bitmapLoader: BitmapLoader
) {
    private val appContext: Context = context.applicationContext ?: context

    /**
     * Global Studio Settings synced live from DataStore via ViewModel.
     * Turning News Overlays OFF here hides Headline Box, Breaking News Box, and Ticker
     * across ALL projects (preview + MP4 export); turning ON shows them across ALL projects.
     */
    @Volatile
    var globalOverlaySettings: StudioSettings = StudioSettings()

    private val headlineTypeface: Typeface =
        ResourcesCompat.getFont(context, R.font.barlow_condensed) ?: Typeface.DEFAULT_BOLD
    private val bodyTypeface: Typeface =
        ResourcesCompat.getFont(context, R.font.plus_jakarta_sans) ?: Typeface.SANS_SERIF
    private val monoTypeface: Typeface =
        ResourcesCompat.getFont(context, R.font.jetbrains_mono) ?: Typeface.MONOSPACE
    private val bengaliTypeface: Typeface =
        ResourcesCompat.getFont(context, R.font.hind_siliguri) ?: Typeface.SANS_SERIF
    private val notoSansBengaliTypeface: Typeface =
        ResourcesCompat.getFont(context, R.font.noto_sans_bengali) ?: bengaliTypeface
    private val kalpurushSerifTypeface: Typeface =
        ResourcesCompat.getFont(context, R.font.noto_serif_bengali) ?: bengaliTypeface

    private val bitmapPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
    private val backdropPaint = Paint(Paint.FILTER_BITMAP_FLAG)
    private val solidPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val matrix = Matrix()
    private val srcRect = Rect()
    private val rectF = RectF()
    private val clipPath = Path()
    private val penCurvePath = Path()
    private val penCurvePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        pathEffect = DashPathEffect(floatArrayOf(14f, 10f), 0f)
    }
    private val blendLayerPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
    private val backdropBlurHelper = VectorMotionEngine.LayerBlurBitmapHelper()
    private val stickerBlurHelper = VectorMotionEngine.LayerBlurBitmapHelper()

    // Per-renderer caches to avoid allocations across 500+ export frames
    private var cachedVignetteKey: Long = -1L
    private var cachedVignetteShader: LinearGradient? = null

    private var cachedEmptyKey: Long = -1L
    private var cachedEmptyShader: LinearGradient? = null

    private var cachedHeadlineKey: String = ""
    private var cachedHeadlineLayout: StaticLayout? = null

    private var cachedSubKey: String = ""
    private var cachedSubLines: List<List<Pair<String, Int>>> = emptyList()
    private var cachedSubJoinedLines: List<String> = emptyList()

    private val filterCache = HashMap<Long, ColorMatrixColorFilter?>(16)

    private val paperGrainPaint: Paint by lazy {
        val size = 64
        val bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
        val pixels = IntArray(size * size)
        var seed = 0x5EED1234
        for (i in pixels.indices) {
            seed = seed * 1103515245 + 12345
            val v = (seed ushr 16) and 0xFF
            pixels[i] = if (v > 140) {
                Color.argb(14, 255, 248, 232)
            } else if (v < 90) {
                Color.argb(12, 18, 22, 20)
            } else {
                Color.TRANSPARENT
            }
        }
        bmp.setPixels(pixels, 0, size, 0, 0, size, size)
        Paint().apply {
            shader = BitmapShader(bmp, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT)
            isFilterBitmap = false
        }
    }

    companion object {
        private val WHITESPACE_REGEX = Regex("""\s+""")
    }

    fun release() {
        backdropBlurHelper.release()
        stickerBlurHelper.release()
        filterCache.clear()
        cachedHeadlineLayout = null
        cachedVignetteShader = null
        cachedEmptyShader = null
    }

    private fun resolveTypeface(text: String, preferred: Typeface): Typeface {
        val hasBengali = text.any { it in '\u0980'..'\u09FF' }
        return if (hasBengali) bengaliTypeface else preferred
    }

    private fun getColorFilter(clip: MediaClip): ColorMatrixColorFilter? {
        val hasCustomTone = abs(clip.brightness) > 0.01f || abs(clip.contrast - 1f) > 0.01f
        if (clip.filter == NewsFilter.NONE && !hasCustomTone) return null

        val bInt = (clip.brightness * 100f).toInt()
        val cInt = (clip.contrast * 100f).toInt()
        val key = (clip.filter.ordinal.toLong() shl 32) xor
            ((bInt.toLong() and 0xFFFFL) shl 16) xor
            (cInt.toLong() and 0xFFFFL)
        filterCache[key]?.let { return it }

        val cm = ColorMatrix()
        when (clip.filter) {
            NewsFilter.NONE -> Unit
            NewsFilter.BROADCAST_CRISP -> cm.setSaturation(1.16f)
            NewsFilter.CINEMA_DRAMA -> cm.set(floatArrayOf(
                1.15f, 0f, 0f, 0f, -15f,
                0f, 1.08f, 0f, 0f, -10f,
                0f, 0f, 1.02f, 0f, -5f,
                0f, 0f, 0f, 1f, 0f
            ))
            NewsFilter.COOL_TECH -> cm.set(floatArrayOf(
                0.92f, 0f, 0f, 0f, 0f,
                0f, 1.02f, 0f, 0f, 4f,
                0f, 0f, 1.18f, 0f, 12f,
                0f, 0f, 0f, 1f, 0f
            ))
            NewsFilter.WARM_ARCHIVE -> cm.set(floatArrayOf(
                1.15f, 0.08f, 0f, 0f, 8f,
                0.05f, 1.05f, 0f, 0f, 4f,
                0f, 0f, 0.84f, 0f, 0f,
                0f, 0f, 0f, 1f, 0f
            ))
            NewsFilter.NOIR_DOC -> cm.setSaturation(0.15f)
            NewsFilter.VIRAL_PUNCH -> {
                cm.setSaturation(1.34f)
                val punch = ColorMatrix(floatArrayOf(
                    1.12f, 0f, 0f, 0f, -10f,
                    0f, 1.12f, 0f, 0f, -10f,
                    0f, 0f, 1.14f, 0f, -8f,
                    0f, 0f, 0f, 1f, 0f
                ))
                cm.postConcat(punch)
            }
            NewsFilter.ISLAMIC_WARM_GOLD -> cm.set(floatArrayOf(
                1.12f, 0.06f, 0f, 0f, 10f,
                0.04f, 1.08f, 0.02f, 0f, 6f,
                0f, 0.02f, 0.86f, 0f, -4f,
                0f, 0f, 0f, 1f, 0f
            ))
            NewsFilter.ROAST_HIGH_CONTRAST -> {
                cm.setSaturation(1.18f)
                val roast = ColorMatrix(floatArrayOf(
                    1.28f, 0f, 0f, 0f, -18f,
                    0f, 1.16f, 0f, 0f, -22f,
                    0f, 0f, 1.14f, 0f, -18f,
                    0f, 0f, 0f, 1f, 0f
                ))
                cm.postConcat(roast)
            }
            NewsFilter.COMEDY_POP -> {
                cm.setSaturation(1.38f)
                val bright = ColorMatrix(floatArrayOf(
                    1.06f, 0f, 0f, 0f, 10f,
                    0f, 1.06f, 0f, 0f, 10f,
                    0f, 0f, 1.06f, 0f, 12f,
                    0f, 0f, 0f, 1f, 0f
                ))
                cm.postConcat(bright)
            }
            NewsFilter.FIELD_REPORT_RAW -> {
                cm.setSaturation(0.84f)
                val raw = ColorMatrix(floatArrayOf(
                    1.14f, 0f, 0f, 0f, -8f,
                    0f, 1.14f, 0f, 0f, -8f,
                    0f, 0f, 1.18f, 0f, -6f,
                    0f, 0f, 0f, 1f, 0f
                ))
                cm.postConcat(raw)
            }
        }

        if (hasCustomTone) {
            val c = clip.contrast.coerceIn(0.6f, 1.5f)
            val b = (clip.brightness * 90f).coerceIn(-80f, 80f)
            val translate = (-0.5f * c + 0.5f) * 255f + b
            val tone = ColorMatrix(floatArrayOf(
                c, 0f, 0f, 0f, translate,
                0f, c, 0f, 0f, translate,
                0f, 0f, c, 0f, translate,
                0f, 0f, 0f, 1f, 0f
            ))
            cm.postConcat(tone)
        }
        return ColorMatrixColorFilter(cm).also {
            if (filterCache.size >= 32) filterCache.clear()
            filterCache[key] = it
        }
    }

    fun renderFrame(
        canvas: Canvas,
        width: Int,
        height: Int,
        project: NewsProject,
        positionMs: Long,
        targetBitmapDim: Int = 720,
        allowSyncBitmapDecode: Boolean = true
    ) {
        canvas.drawColor(Color.rgb(9, 12, 18))

        val clips = project.clips
        if (clips.isEmpty()) {
            drawEmptyStage(canvas, width, height, project)
            drawBroadcastChrome(
                canvas, width, height, project, positionMs, targetBitmapDim, -1, 0f, allowSyncBitmapDecode
            )
            return
        }

        var cursorMs = 0L
        var activeIdx = clips.lastIndex
        var clipLocalMs = 0L
        var clipEffectiveDurMs = 4000L

        for (i in clips.indices) {
            val dur = effectiveDurationMs(clips[i])
            if (positionMs < cursorMs + dur || i == clips.lastIndex) {
                activeIdx = i
                clipLocalMs = (positionMs - cursorMs).coerceIn(0L, dur)
                clipEffectiveDurMs = dur
                break
            }
            cursorMs += dur
        }

        val currentClip = clips[activeIdx]
        val currentProgress = (clipLocalMs.toFloat() / clipEffectiveDurMs.coerceAtLeast(1L)).coerceIn(0f, 1f)
        val totalClipsDurMs = clips.sumOf { effectiveDurationMs(it) }.coerceAtLeast(1L)
        val totalProjectDur = project.totalDurationMs.coerceAtLeast(totalClipsDurMs)
        val overallProgress = (positionMs.toFloat() / totalProjectDur).coerceIn(0f, 1f)

        val clipOverride = RenderGuard.detectClipOverride(currentClip)
        val isMapOrCustomClip = !RenderGuard.shouldShowFactCard(
            override = clipOverride,
            sceneThemeId = currentClip.sceneThemeId,
            reenactmentSpec = currentClip.reenactmentSpec,
            factDocSpec = currentClip.factDocSpec
        )
        val visualBeats = if (project.subtitles.cues.isNotEmpty()) {
            CueMerger.mergeCuesIntoBeats(project.subtitles.cues)
        } else {
            CueMerger.buildBeatsFromClips(clips, emptyList())
        }
        val guardState = RenderGuard.resolveBeatWithHold(
            beats = visualBeats,
            positionMs = positionMs,
            bridgeGapMs = RenderGuard.DEFAULT_BRIDGE_GAP_MS,
            maxHoldZoom = RenderGuard.MAX_HOLD_ZOOM,
            activeOverride = clipOverride,
            isMapOrCustomClip = isMapOrCustomClip
        )
        val isPastClipsTail = positionMs > totalClipsDurMs
        val effectiveHoldZoom = when {
            guardState.isHolding -> guardState.holdZoom
            isPastClipsTail -> RenderGuard.resolveBeatWithHold(
                beats = CueMerger.buildBeatsFromClips(clips, emptyList()),
                positionMs = positionMs,
                activeOverride = clipOverride,
                isMapOrCustomClip = isMapOrCustomClip
            ).holdZoom
            else -> 1.0f
        }.coerceIn(1.0f, RenderGuard.MAX_HOLD_ZOOM)

        val effectiveBackdropBlur = maxOf(currentClip.backdropBlur, project.globalBackdropBlur)
        val backdropBlurPx = VectorMotionEngine.computeEffectiveBlurPx(
            radiusNorm = effectiveBackdropBlur,
            mode = project.backdropBlurMode,
            progress01 = overallProgress,
            timeSec = positionMs / 1000f,
            minDim = minOf(width, height).toFloat()
        )

        val transition = currentClip.transitionOut
        val transDur = transition.durationMs.coerceAtMost(clipEffectiveDurMs / 2L)
        val hasNext = activeIdx < clips.lastIndex
        val inTransition = hasNext && transDur > 0L && clipLocalMs >= (clipEffectiveDurMs - transDur)

        backdropBlurHelper.renderWithBlur(
            targetCanvas = canvas,
            width = width,
            height = height,
            blurPx = backdropBlurPx
        ) { bgCanvas ->
            val applyHoldScale = effectiveHoldZoom > 1.0005f
            if (applyHoldScale) {
                bgCanvas.save()
                bgCanvas.scale(effectiveHoldZoom, effectiveHoldZoom, width * 0.5f, height * 0.5f)
            }
            if (!inTransition) {
                drawClipFrame(
                    canvas = bgCanvas,
                    width = width,
                    height = height,
                    clip = currentClip,
                    progress = currentProgress,
                    localMs = clipLocalMs,
                    targetDim = targetBitmapDim,
                    alpha = 255,
                    allowSyncBitmapDecode = allowSyncBitmapDecode
                )
            } else {
                val t = ((clipLocalMs - (clipEffectiveDurMs - transDur)).toFloat() / transDur.toFloat()).coerceIn(0f, 1f)
                val nextClip = clips[activeIdx + 1]
                renderTransitionPair(
                    canvas = bgCanvas,
                    width = width,
                    height = height,
                    outgoing = currentClip,
                    outProgress = currentProgress,
                    outLocalMs = clipLocalMs,
                    incoming = nextClip,
                    transition = transition,
                    t = t,
                    primaryColor = project.primaryColorHex.toInt(),
                    targetDim = targetBitmapDim,
                    allowSyncBitmapDecode = allowSyncBitmapDecode
                )
            }
            if (applyHoldScale) {
                bgCanvas.restore()
            }
        }

        drawBroadcastVignette(canvas, width, height)
        drawBroadcastChrome(
            canvas, width, height, project, positionMs, targetBitmapDim,
            activeIdx, currentProgress, allowSyncBitmapDecode, guardState
        )
    }

    private fun effectiveDurationMs(clip: MediaClip): Long =
        (clip.durationMs / clip.speed.coerceAtLeast(0.25f)).toLong().coerceAtLeast(800L)

    private fun drawEmptyStage(canvas: Canvas, w: Int, h: Int, project: NewsProject) {
        val emptyKey = (w.toLong() shl 32) xor h.toLong()
        val emptyShader = if (cachedEmptyKey == emptyKey && cachedEmptyShader != null) {
            cachedEmptyShader
        } else {
            LinearGradient(
                0f, 0f, w.toFloat(), h.toFloat(),
                Color.rgb(15, 22, 36),
                Color.rgb(9, 12, 18),
                Shader.TileMode.CLAMP
            ).also {
                cachedEmptyKey = emptyKey
                cachedEmptyShader = it
            }
        }
        solidPaint.shader = emptyShader
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), solidPaint)
        solidPaint.shader = null

        textPaint.typeface = headlineTypeface
        textPaint.color = Color.argb(180, 226, 232, 240)
        textPaint.textSize = w * 0.045f
        textPaint.textAlign = Paint.Align.CENTER
        canvas.drawText("ADD PHOTOS OR VIDEO CLIPS TO BEGIN", w / 2f, h * 0.44f, textPaint)

        textPaint.typeface = bodyTypeface
        textPaint.color = Color.argb(130, 148, 163, 184)
        textPaint.textSize = w * 0.025f
        canvas.drawText(
            "Auto-animations & ${project.liveBadgeLabel} graphics ready",
            w / 2f,
            h * 0.51f,
            textPaint
        )
    }

    private fun renderTransitionPair(
        canvas: Canvas,
        width: Int,
        height: Int,
        outgoing: MediaClip,
        outProgress: Float,
        outLocalMs: Long,
        incoming: MediaClip,
        transition: NewsTransition,
        t: Float,
        primaryColor: Int,
        targetDim: Int,
        allowSyncBitmapDecode: Boolean
    ) {
        val eased = easeInOut(t)
        when (transition) {
            NewsTransition.CROSSFADE -> {
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, (eased * 255).toInt(), allowSyncBitmapDecode)
            }
            NewsTransition.FLASH_WHITE -> {
                if (t < 0.5f) {
                    drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                    val flashAlpha = ((t / 0.5f) * 235).toInt()
                    solidPaint.color = Color.argb(flashAlpha, 255, 255, 255)
                    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), solidPaint)
                } else {
                    drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                    val flashAlpha = (((1f - t) / 0.5f) * 235).toInt()
                    solidPaint.color = Color.argb(flashAlpha, 255, 255, 255)
                    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), solidPaint)
                }
            }
            NewsTransition.SLIDE_LEFT -> {
                canvas.save()
                canvas.translate(-width * eased, 0f)
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()

                canvas.save()
                canvas.translate(width * (1f - eased), 0f)
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
            }
            NewsTransition.SLIDE_RIGHT -> {
                canvas.save()
                canvas.translate(width * eased, 0f)
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()

                canvas.save()
                canvas.translate(-width * (1f - eased), 0f)
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
            }
            NewsTransition.WIPE_BAR -> {
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                val wipeX = width * eased
                canvas.save()
                canvas.clipRect(0f, 0f, wipeX, height.toFloat())
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
                solidPaint.color = primaryColor
                val barW = width * 0.025f
                canvas.drawRect(wipeX - barW / 2f, 0f, wipeX + barW / 2f, height.toFloat(), solidPaint)
            }
            NewsTransition.ZOOM_CUT -> {
                if (t < 0.5f) {
                    val zoom = 1f + (t / 0.5f) * 0.25f
                    canvas.save()
                    canvas.scale(zoom, zoom, width / 2f, height / 2f)
                    drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                    canvas.restore()
                } else {
                    val zoom = 1.2f - ((t - 0.5f) / 0.5f) * 0.2f
                    canvas.save()
                    canvas.scale(zoom, zoom, width / 2f, height / 2f)
                    drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                    canvas.restore()
                }
            }
            NewsTransition.SHUTTER_BLIND -> {
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                val split = (height / 2f) * eased
                canvas.save()
                canvas.clipRect(0f, 0f, width.toFloat(), (height / 2f) - split)
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
                canvas.save()
                canvas.clipRect(0f, (height / 2f) + split, width.toFloat(), height.toFloat())
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
            }
            NewsTransition.GLITCH_SCAN -> {
                val baseClip = if (t < 0.5f) outgoing else incoming
                val baseProg = if (t < 0.5f) outProgress else 0f
                val baseMs = if (t < 0.5f) outLocalMs else 0L
                drawClipFrame(canvas, width, height, baseClip, baseProg, baseMs, targetDim, 255, allowSyncBitmapDecode)
                for (b in 0 until 5) {
                    val y = height * ((b * 0.19f + t * 0.7f) % 1f)
                    solidPaint.color = if (b % 2 == 0) Color.argb(130, 6, 182, 212) else Color.argb(130, 225, 29, 72)
                    canvas.drawRect(0f, y, width.toFloat(), y + height * 0.025f, solidPaint)
                }
            }
            NewsTransition.DIP_BLACK -> {
                // Smooth broadcast dim crossfade without ever hitting a pure blank/black frame (alpha >= 115)
                val outAlpha = (255 - (eased * 140f).toInt()).coerceIn(115, 255)
                val inAlpha = (eased * 255f).toInt().coerceIn(0, 255)
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, outAlpha, allowSyncBitmapDecode)
                if (inAlpha > 4) {
                    drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, inAlpha, allowSyncBitmapDecode)
                }
            }
            NewsTransition.IRIS_CIRCLE -> {
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                val cx = width * 0.50f
                val cy = height * 0.55f
                val maxR = kotlin.math.hypot(width.toFloat(), height.toFloat()) * 0.78f
                val r = (maxR * eased).coerceAtLeast(1f)
                canvas.save()
                clipPath.reset()
                clipPath.addCircle(cx, cy, r, Path.Direction.CW)
                canvas.clipPath(clipPath)
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
                strokePaint.color = Color.argb(((1f - eased) * 180f).toInt().coerceIn(0, 180), 232, 165, 72)
                strokePaint.strokeWidth = (minOf(width, height) * 0.008f).coerceAtLeast(2.5f)
                canvas.drawCircle(cx, cy, r, strokePaint)
            }
            NewsTransition.RGB_SPLIT_GLITCH -> {
                val baseClip = if (t < 0.48f) outgoing else incoming
                val baseProg = if (t < 0.48f) outProgress else 0f
                val baseMs = if (t < 0.48f) outLocalMs else 0L
                val shake = sin(t * 28f) * width * 0.025f
                canvas.save()
                canvas.translate(shake, 0f)
                drawClipFrame(canvas, width, height, baseClip, baseProg, baseMs, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()
                for (b in 0 until 6) {
                    val y = height * ((b * 0.17f + t * 1.1f) % 1f)
                    val hBand = height * (0.018f + (b % 3) * 0.012f)
                    solidPaint.color = when (b % 3) {
                        0 -> Color.argb(135, 244, 63, 94)
                        1 -> Color.argb(135, 34, 211, 238)
                        else -> Color.argb(120, 250, 204, 21)
                    }
                    canvas.drawRect(0f, y, width.toFloat(), y + hBand, solidPaint)
                }
            }
            NewsTransition.FLASH_GOLD_GLOW -> {
                if (t < 0.5f) {
                    drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                    val a = ((t / 0.5f) * 215).toInt().coerceIn(0, 255)
                    solidPaint.color = Color.argb(a, 251, 191, 36)
                    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), solidPaint)
                } else {
                    drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                    val a = (((1f - t) / 0.5f) * 215).toInt().coerceIn(0, 255)
                    solidPaint.color = Color.argb(a, 251, 191, 36)
                    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), solidPaint)
                }
            }
            NewsTransition.BOUNCE_ZOOM_POP -> {
                if (t < 0.35f) {
                    val s = 1f + (t / 0.35f) * 0.12f
                    canvas.save()
                    canvas.scale(s, s, width * 0.5f, height * 0.5f)
                    drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                    canvas.restore()
                } else {
                    val u = ((t - 0.35f) / 0.65f).coerceIn(0f, 1f)
                    val s = 0.84f + 0.16f * u + sin(u * PI.toFloat()) * 0.14f
                    canvas.save()
                    canvas.scale(s, s, width * 0.5f, height * 0.5f)
                    drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                    canvas.restore()
                }
            }
            NewsTransition.NEWS_SWEEP_WIPE -> {
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
                val skew = width * 0.18f
                val leadX = -skew + (width + skew * 2f) * eased
                canvas.save()
                clipPath.reset()
                clipPath.moveTo(0f, 0f)
                clipPath.lineTo(leadX, 0f)
                clipPath.lineTo(leadX - skew, height.toFloat())
                clipPath.lineTo(0f, height.toFloat())
                clipPath.close()
                canvas.clipPath(clipPath)
                drawClipFrame(canvas, width, height, incoming, 0f, 0L, targetDim, 255, allowSyncBitmapDecode)
                canvas.restore()

                strokePaint.color = primaryColor
                strokePaint.strokeWidth = (width * 0.032f).coerceAtLeast(8f)
                canvas.drawLine(leadX, 0f, leadX - skew, height.toFloat(), strokePaint)
                strokePaint.color = Color.rgb(250, 204, 21)
                strokePaint.strokeWidth = (width * 0.010f).coerceAtLeast(3f)
                canvas.drawLine(leadX + strokePaint.strokeWidth * 1.4f, 0f, leadX - skew + strokePaint.strokeWidth * 1.4f, height.toFloat(), strokePaint)
            }
            NewsTransition.HARD_CUT -> {
                drawClipFrame(canvas, width, height, outgoing, outProgress, outLocalMs, targetDim, 255, allowSyncBitmapDecode)
            }
        }
    }

    private fun drawClipFrame(
        canvas: Canvas,
        width: Int,
        height: Int,
        clip: MediaClip,
        progress: Float,
        localMs: Long,
        targetDim: Int,
        alpha: Int,
        allowSyncBitmapDecode: Boolean = true
    ) {
        if (clip.type == ClipType.ANIMATED_SCENE) {
            val sceneSlots = clip.sceneSlots
            if (sceneSlots != null && sceneSlots.backgroundSlotId.isNotBlank()) {
                PackCanvasFallbackRenderer.drawSceneSlots(
                    context = appContext,
                    canvas = canvas,
                    w = width,
                    h = height,
                    slots = sceneSlots,
                    clipTitle = clip.title,
                    progress = progress,
                    localMs = localMs,
                    alpha = alpha,
                    bengaliFace = notoSansBengaliTypeface,
                    headlineFace = headlineTypeface,
                    monoFace = monoTypeface
                )
                return
            }
            if (FactDocCinemaCodec.isFactDocSpec(clip.reenactmentSpec) &&
                FactDocCinemaRenderer.drawFactDocScene(
                    canvas = canvas,
                    w = width,
                    h = height,
                    specRaw = clip.reenactmentSpec,
                    progress = progress,
                    localMs = localMs,
                    alpha = alpha,
                    headlineFace = headlineTypeface,
                    bengaliFace = bengaliTypeface,
                    monoFace = monoTypeface
                )
            ) {
                return
            }
            val isExplainerDiorama = clip.sceneThemeId.startsWith("BG_STORY_") ||
                clip.sceneThemeId.startsWith("BG_POL_") ||
                clip.sceneThemeId.startsWith("BG_FACT_") ||
                clip.sceneThemeId.startsWith("BG_ELI5_") ||
                clip.sceneThemeId.startsWith("BG_DEF_")
            if (isExplainerDiorama) {
                val e = easeInOut(progress)
                var camScale = 1.0f
                var camPanX = 0f
                var camPanY = 0f
                when (clip.motionPreset) {
                    PhotoMotionPreset.ZOOM_IN -> camScale = 1.0f + 0.10f * e
                    PhotoMotionPreset.ZOOM_OUT -> camScale = 1.10f - 0.10f * e
                    PhotoMotionPreset.PAN_LEFT -> {
                        camScale = 1.08f
                        camPanX = width * (0.024f - 0.048f * e)
                    }
                    PhotoMotionPreset.PAN_RIGHT -> {
                        camScale = 1.08f
                        camPanX = width * (-0.024f + 0.048f * e)
                    }
                    PhotoMotionPreset.DIAG_SWEEP -> {
                        camScale = 1.06f + 0.05f * e
                        camPanX = width * (-0.02f + 0.04f * e)
                        camPanY = height * (0.012f - 0.024f * e)
                    }
                    PhotoMotionPreset.POP_PUNCH -> {
                        val punch = if (progress < 0.18f) easeInOut(progress / 0.18f) else 1f
                        camScale = 1.0f + 0.07f * punch
                    }
                    else -> camScale = 1.0f + 0.06f * e
                }
                canvas.save()
                canvas.translate(camPanX, camPanY)
                canvas.scale(camScale, camScale, width * 0.50f, height * 0.52f)
                AnimatedStickerCanvasRenderer.drawAnimatedSceneBackdrop(
                    canvas = canvas,
                    w = width,
                    h = height,
                    categoryName = clip.sceneThemeId,
                    progress = progress,
                    localMs = localMs,
                    alpha = alpha
                )
                canvas.restore()
                // Subtle warm editorial paper-grain texture matching flat 2D comic-explainer look
                paperGrainPaint.alpha = (alpha * 0.85f).toInt().coerceIn(0, 255)
                canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paperGrainPaint)
            } else {
                val e = easeInOut(progress)
                val bgScale = 1.045f + when (clip.motionPreset) {
                    PhotoMotionPreset.ZOOM_IN -> 0.055f * e
                    PhotoMotionPreset.ZOOM_OUT -> 0.055f * (1f - e)
                    else -> 0.03f * sin(progress * PI.toFloat())
                }
                val bgPanX = when (clip.motionPreset) {
                    PhotoMotionPreset.PAN_LEFT -> width * (0.018f - 0.036f * e)
                    PhotoMotionPreset.PAN_RIGHT -> width * (-0.018f + 0.036f * e)
                    else -> width * (-0.012f + 0.024f * e)
                }
                val bgPanY = height * (0.008f - 0.016f * e)
                canvas.save()
                canvas.translate(bgPanX, bgPanY)
                canvas.scale(bgScale, bgScale, width * 0.50f, height * 0.50f)
                AnimatedStickerCanvasRenderer.drawAnimatedSceneBackdrop(
                    canvas = canvas,
                    w = width,
                    h = height,
                    categoryName = clip.sceneThemeId,
                    progress = progress,
                    localMs = localMs,
                    alpha = alpha
                )
                canvas.restore()
                paperGrainPaint.alpha = (alpha * 0.55f).toInt().coerceIn(0, 255)
                canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paperGrainPaint)
            }
            // Multi-pass broadcast cinema atmosphere + bundled Lottie motion graphics pack
            BroadcastCinemaCompositor.drawStageAtmosphere(
                canvas = canvas,
                w = width,
                h = height,
                sceneThemeId = clip.sceneThemeId,
                localMs = localMs,
                progress = progress,
                primaryColor = Color.rgb(225, 29, 72),
                accentColor = Color.rgb(56, 189, 248),
                alpha = alpha,
                monoFace = monoTypeface
            )
            LottieMotionPackEngine.drawBackdropLottie(
                context = appContext,
                canvas = canvas,
                w = width,
                h = height,
                sceneThemeId = clip.sceneThemeId,
                localMs = localMs,
                alpha = alpha
            )
            if (clip.reenactmentSpec.isNotBlank() && EventReenactmentRenderer.drawEventReenactment(
                    canvas = canvas,
                    w = width,
                    h = height,
                    specRaw = clip.reenactmentSpec,
                    progress = progress,
                    localMs = localMs,
                    alpha = alpha,
                    headlineFace = headlineTypeface,
                    bengaliFace = bengaliTypeface,
                    monoFace = monoTypeface
                )
            ) {
                return
            }
            if (clip.pinnedKind != null) {
                val minDim = minOf(width, height).toFloat()
                val visualSize = (minDim * 0.48f).coerceIn(64f, minDim * 0.72f)
                val cx = width * 0.50f
                val cy = height * 0.42f
                val enterT = (localMs / 260f).coerceIn(0f, 1f)
                val easeEnter = 1f - (1f - enterT) * (1f - enterT) * (1f - enterT)
                val stageScale = 0.86f + 0.14f * easeEnter
                val stageAlpha = (alpha * (0.25f + 0.75f * easeEnter)).toInt().coerceIn(0, 255)

                canvas.save()
                canvas.scale(stageScale, stageScale, cx, cy)

                // Bundled Lottie After-Effects focal accent behind pinned stage visual
                val focalLottie = LottieMotionPackEngine.pickFocalAssetForSticker(
                    kind = clip.pinnedKind,
                    catalogId = clip.pinnedCatalogId
                )
                LottieMotionPackEngine.drawAssetCentered(
                    context = appContext,
                    canvas = canvas,
                    assetFileName = focalLottie,
                    cx = cx,
                    cy = cy,
                    sizePx = visualSize * 1.32f,
                    localMs = localMs,
                    loopDurationMs = 3600L,
                    alpha = (stageAlpha * 0.52f).toInt().coerceIn(0, 255)
                )

                // Soft broadcast spotlight disc behind focal subject
                solidPaint.color = Color.argb((stageAlpha * 0.14f).toInt(), 56, 189, 248)
                canvas.drawCircle(cx, cy, visualSize * 0.64f, solidPaint)
                solidPaint.color = Color.argb((stageAlpha * 0.08f).toInt(), 255, 255, 255)
                canvas.drawCircle(cx, cy, visualSize * 0.44f, solidPaint)

                // Subtle broadcast viewfinder corner reticles
                val halfBox = visualSize * 0.58f
                val brLen = visualSize * 0.14f
                strokePaint.color = Color.argb((stageAlpha * 0.42f).toInt(), 56, 189, 248)
                strokePaint.strokeWidth = (minDim * 0.004f).coerceIn(1.5f, 3.5f)
                canvas.drawLine(cx - halfBox, cy - halfBox + brLen, cx - halfBox, cy - halfBox, strokePaint)
                canvas.drawLine(cx - halfBox, cy - halfBox, cx - halfBox + brLen, cy - halfBox, strokePaint)
                canvas.drawLine(cx + halfBox - brLen, cy - halfBox, cx + halfBox, cy - halfBox, strokePaint)
                canvas.drawLine(cx + halfBox, cy - halfBox, cx + halfBox, cy - halfBox + brLen, strokePaint)
                canvas.drawLine(cx - halfBox, cy + halfBox - brLen, cx - halfBox, cy + halfBox, strokePaint)
                canvas.drawLine(cx - halfBox, cy + halfBox, cx - halfBox + brLen, cy + halfBox, strokePaint)
                canvas.drawLine(cx + halfBox - brLen, cy + halfBox, cx + halfBox, cy + halfBox, strokePaint)
                canvas.drawLine(cx + halfBox, cy + halfBox - brLen, cx + halfBox, cy + halfBox, strokePaint)

                AnimatedStickerCanvasRenderer.drawSticker(
                    canvas = canvas,
                    kind = clip.pinnedKind,
                    centerX = cx,
                    centerY = cy,
                    sizePx = visualSize,
                    timeMs = localMs,
                    motion = clip.pinnedMotion,
                    alpha = stageAlpha,
                    applyMotion = true,
                    labelText = "",
                    typeface = resolveTypeface(clip.pinnedLabel, headlineTypeface),
                    catalogId = clip.pinnedCatalogId
                )

                val pinnedCaption = clip.pinnedLabel.trim()
                if (pinnedCaption.isNotBlank()) {
                    textPaint.typeface = resolveTypeface(pinnedCaption, headlineTypeface)
                    textPaint.textAlign = Paint.Align.CENTER
                    textPaint.textSize = (minDim * 0.031f).coerceIn(11f, 32f)
                    val maxW = width * 0.72f
                    val m = textPaint.measureText(pinnedCaption)
                    if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
                    val padH = textPaint.textSize * 0.85f
                    val padV = textPaint.textSize * 0.34f
                    val pillW = textPaint.measureText(pinnedCaption) + padH * 2f
                    val pillH = textPaint.textSize + padV * 2f
                    val pillCy = (cy + visualSize * 0.62f).coerceAtMost(height * 0.70f)
                    rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                    solidPaint.color = Color.argb((stageAlpha * 0.88f).toInt(), 12, 18, 28)
                    canvas.drawRoundRect(rectF, pillH * 0.30f, pillH * 0.30f, solidPaint)
                    solidPaint.color = Color.argb(stageAlpha, 56, 189, 248)
                    canvas.drawRect(rectF.left, rectF.top, rectF.left + (minDim * 0.010f).coerceAtLeast(3.5f), rectF.bottom, solidPaint)
                    textPaint.color = Color.argb(stageAlpha, 241, 245, 249)
                    canvas.drawText(pinnedCaption, cx + minDim * 0.003f, pillCy + textPaint.textSize * 0.34f, textPaint)
                }
                canvas.restore()
            }
            return
        }

        val sampleTime = if (clip.type == ClipType.VIDEO) {
            val maxTrimEnd = clip.trimEndMs.coerceAtLeast(clip.trimStartMs + 100L)
            (clip.trimStartMs + (localMs * clip.speed).toLong()).coerceIn(clip.trimStartMs, maxTrimEnd)
        } else {
            0L
        }
        val clipGifMovie = if (clip.type == ClipType.PHOTO) {
            bitmapLoader.loadLogoMovieIfGif(clip.uri)
        } else {
            null
        }
        val bmp = bitmapLoader.loadBitmap(
            uriStr = clip.uri,
            targetMaxDim = targetDim,
            videoTimeMs = sampleTime,
            allowSyncDecode = allowSyncBitmapDecode
        )
        if (bmp == null || bmp.isRecycled || bmp.width <= 0 || bmp.height <= 0) {
            if (clipGifMovie != null && clipGifMovie.width() > 0 && clipGifMovie.height() > 0) {
                val mw = clipGifMovie.width().toFloat()
                val mh = clipGifMovie.height().toFloat()
                val s = minOf(width / mw, height / mh)
                val dw = mw * s
                val dh = mh * s
                val dur = clipGifMovie.duration().coerceAtLeast(1)
                clipGifMovie.setTime((localMs % dur).toInt())
                canvas.save()
                canvas.translate((width - dw) / 2f, (height - dh) / 2f)
                canvas.scale(s, s)
                @Suppress("DEPRECATION")
                clipGifMovie.draw(canvas, 0f, 0f)
                canvas.restore()
            }
            return
        }

        val cL = clip.cropLeft.coerceIn(0f, 0.85f)
        val cT = clip.cropTop.coerceIn(0f, 0.85f)
        val cR = clip.cropRight.coerceIn(cL + 0.1f, 1f)
        val cB = clip.cropBottom.coerceIn(cT + 0.1f, 1f)
        val isCropped = cL > 0.005f || cT > 0.005f || cR < 0.995f || cB < 0.995f

        val srcL = bmp.width * cL
        val srcT = bmp.height * cT
        val srcW = (bmp.width * (cR - cL)).coerceAtLeast(8f)
        val srcH = (bmp.height * (cB - cT)).coerceAtLeast(8f)

        val scaleX = width.toFloat() / srcW
        val scaleY = height.toFloat() / srcH
        val bmpRatio = srcW / srcH
        val canvasRatio = width.toFloat() / height.coerceAtLeast(1)

        // Smart Auto-Fit: if orientation/aspect ratio differs (e.g. wide photo in 9:16), never crop people/scene!
        val useBlurBackdrop = clip.fitMode == FitMode.BLUR_FIT ||
            (clip.fitMode == FitMode.AUTO_FIT && abs(bmpRatio - canvasRatio) > 0.22f)

        val baseScale = if (useBlurBackdrop) {
            val blurBmp = bitmapLoader.loadBlurredBackdrop(clip.uri, bmp)
            rectF.set(0f, 0f, width.toFloat(), height.toFloat())
            if (blurBmp != null && !blurBmp.isRecycled && blurBmp.width > 0 && blurBmp.height > 0) {
                srcRect.set(
                    (blurBmp.width * cL).toInt().coerceIn(0, blurBmp.width - 1),
                    (blurBmp.height * cT).toInt().coerceIn(0, blurBmp.height - 1),
                    (blurBmp.width * cR).toInt().coerceIn(1, blurBmp.width),
                    (blurBmp.height * cB).toInt().coerceIn(1, blurBmp.height)
                )
                backdropPaint.alpha = alpha
                canvas.drawBitmap(blurBmp, srcRect, rectF, backdropPaint)
            }
            solidPaint.color = Color.argb((alpha * 0.45f).toInt(), 6, 9, 14)
            canvas.drawRect(rectF, solidPaint)
            minOf(scaleX, scaleY)
        } else {
            maxOf(scaleX, scaleY)
        }

        var motionScale = 1.0f
        var panX = 0f
        var panY = 0f
        var rotationDeg = 0f
        var flashBoost = 0f

        if (clip.type == ClipType.PHOTO) {
            val e = easeInOut(progress)
            val amp = if (useBlurBackdrop) 0.72f else 1.0f
            when (clip.motionPreset) {
                PhotoMotionPreset.ZOOM_IN -> motionScale = 1.0f + 0.14f * amp * e
                PhotoMotionPreset.ZOOM_OUT -> motionScale = (1.0f + 0.14f * amp) - 0.14f * amp * e
                PhotoMotionPreset.PAN_LEFT -> {
                    motionScale = 1.0f + 0.12f * amp
                    panX = width * (0.04f - 0.08f * e) * amp
                }
                PhotoMotionPreset.PAN_RIGHT -> {
                    motionScale = 1.0f + 0.12f * amp
                    panX = width * (-0.04f + 0.08f * e) * amp
                }
                PhotoMotionPreset.DIAG_SWEEP -> {
                    motionScale = 1.0f + 0.10f * amp + 0.05f * amp * e
                    panX = width * (-0.03f + 0.06f * e) * amp
                    panY = height * (0.025f - 0.05f * e) * amp
                }
                PhotoMotionPreset.FLASH_PULSE -> {
                    motionScale = 1.02f + 0.10f * amp * e
                    if (progress < 0.14f) {
                        flashBoost = 1f - (progress / 0.14f)
                    }
                }
                PhotoMotionPreset.HEARTBEAT -> {
                    val beat = abs(sin(progress * PI * 3.0)).toFloat()
                    motionScale = 1.02f + 0.06f * amp * beat
                }
                PhotoMotionPreset.TILT_DRIFT -> {
                    motionScale = 1.0f + 0.12f * amp
                    rotationDeg = (-1.6f + 3.2f * e) * amp
                }
                PhotoMotionPreset.POP_PUNCH -> {
                    val punch = if (progress < 0.2f) (progress / 0.2f) else 1f
                    motionScale = 1.0f + 0.10f * amp * easeInOut(punch)
                }
                PhotoMotionPreset.STATIC -> motionScale = 1.0f
            }
        }

        val finalScale = baseScale * motionScale
        matrix.reset()
        matrix.postTranslate(-(srcL + srcW / 2f), -(srcT + srcH / 2f))
        matrix.postScale(finalScale, finalScale)
        if (rotationDeg != 0f) {
            matrix.postRotate(rotationDeg)
        }
        // Center slightly higher in 9:16 Smart Fit so lower-third doesn't cover faces!
        val verticalBias = if (useBlurBackdrop && height > width) height * 0.45f else height / 2f
        matrix.postTranslate(width / 2f + panX, verticalBias + panY)

        bitmapPaint.alpha = alpha
        bitmapPaint.colorFilter = getColorFilter(clip)

        val drawVisualContent: () -> Unit = {
            if (clipGifMovie != null && clipGifMovie.width() > 0 && clipGifMovie.height() > 0) {
                val dur = clipGifMovie.duration().coerceAtLeast(1)
                clipGifMovie.setTime((localMs % dur).toInt())
                val gifScaleX = bmp.width.toFloat() / clipGifMovie.width().toFloat()
                val gifScaleY = bmp.height.toFloat() / clipGifMovie.height().toFloat()
                canvas.save()
                canvas.concat(matrix)
                canvas.scale(gifScaleX, gifScaleY)
                @Suppress("DEPRECATION")
                clipGifMovie.draw(canvas, 0f, 0f)
                canvas.restore()
            } else {
                canvas.drawBitmap(bmp, matrix, bitmapPaint)
            }
        }

        if (useBlurBackdrop) {
            val dispW = srcW * baseScale
            val dispH = srcH * baseScale
            rectF.set(
                (width / 2f) - dispW / 2f,
                verticalBias - dispH / 2f,
                (width / 2f) + dispW / 2f,
                verticalBias + dispH / 2f
            )
            // Subtle accent border frame around fitted news photo
            solidPaint.color = Color.argb((alpha * 0.35f).toInt(), 255, 255, 255)
            canvas.drawRect(rectF.left - 1.5f, rectF.top - 1.5f, rectF.right + 1.5f, rectF.bottom + 1.5f, solidPaint)

            canvas.save()
            canvas.clipRect(rectF)
            drawVisualContent()
            canvas.restore()
        } else if (isCropped) {
            val dispW = srcW * finalScale
            val dispH = srcH * finalScale
            rectF.set(
                (width / 2f + panX) - dispW / 2f,
                (verticalBias + panY) - dispH / 2f,
                (width / 2f + panX) + dispW / 2f,
                (verticalBias + panY) + dispH / 2f
            )
            canvas.save()
            canvas.clipRect(rectF)
            drawVisualContent()
            canvas.restore()
        } else {
            drawVisualContent()
        }

        bitmapPaint.colorFilter = null
        bitmapPaint.alpha = 255

        if (flashBoost > 0.01f) {
            solidPaint.color = Color.argb((flashBoost * 185).toInt(), 255, 255, 255)
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), solidPaint)
        }
    }

    private fun drawBroadcastVignette(canvas: Canvas, w: Int, h: Int) {
        BroadcastCinemaCompositor.drawCinemaRadialVignette(canvas, w, h)
        val key = (w.toLong() shl 16) or h.toLong()
        if (cachedVignetteKey != key || cachedVignetteShader == null) {
            cachedVignetteShader = LinearGradient(
                0f, h * 0.55f, 0f, h.toFloat(),
                Color.TRANSPARENT,
                Color.argb(175, 5, 8, 14),
                Shader.TileMode.CLAMP
            )
            cachedVignetteKey = key
        }
        solidPaint.shader = cachedVignetteShader
        canvas.drawRect(0f, h * 0.55f, w.toFloat(), h.toFloat(), solidPaint)
        solidPaint.shader = null
    }

    private fun drawOverlayVideoLayer(
        canvas: Canvas,
        w: Int,
        h: Int,
        item: OverlayVideoItem,
        positionMs: Long,
        targetBitmapDim: Int,
        accentColor: Int,
        allowSyncBitmapDecode: Boolean
    ) {
        val localMs = (positionMs - item.startMs).coerceAtLeast(0L)
        val srcDur = item.sourceDurationMs.coerceAtLeast(500L)
        val videoTimeMs = if (item.loopPlayback) {
            localMs % srcDur
        } else {
            localMs.coerceAtMost(srcDur - 33L).coerceAtLeast(0L)
        }
        val decodeDim = (targetBitmapDim * 0.72f).toInt().coerceIn(280, 720)
        val bmp = bitmapLoader.loadBitmap(
            uriStr = item.uri,
            targetMaxDim = decodeDim,
            videoTimeMs = videoTimeMs,
            allowSyncDecode = allowSyncBitmapDecode
        ) ?: return

        val dur = (item.endMs - item.startMs).coerceAtLeast(250L)
        val fadeIn = (localMs.toFloat() / 220f).coerceIn(0f, 1f)
        val fadeOut = ((item.endMs - positionMs).toFloat() / 220f).coerceIn(0f, 1f)
        val edgeAlpha = if (dur > 600L) minOf(fadeIn, fadeOut) else 1f
        val alphaInt = (item.opacity.coerceIn(0.10f, 1f) * edgeAlpha * 255f).toInt().coerceIn(0, 255)
        if (alphaInt <= 2) return

        val isFullOverlay = item.scale >= 0.96f
        val bmpAspect = bmp.width.toFloat() / bmp.height.coerceAtLeast(1).toFloat()
        val drawW: Float
        val drawH: Float
        if (isFullOverlay) {
            // Full-frame VFX overlay (e.g., Screen / Add light leaks, snow, dust, film grain)
            val canvasAspect = w.toFloat() / h.coerceAtLeast(1).toFloat()
            if (bmpAspect >= canvasAspect) {
                drawH = h.toFloat()
                drawW = drawH * bmpAspect
            } else {
                drawW = w.toFloat()
                drawH = drawW / bmpAspect
            }
        } else {
            val maxW = w * item.scale.coerceIn(0.18f, 0.96f)
            val maxH = h * item.scale.coerceIn(0.18f, 0.96f)
            if (maxW / bmpAspect <= maxH) {
                drawW = maxW
                drawH = maxW / bmpAspect
            } else {
                drawH = maxH
                drawW = maxH * bmpAspect
            }
        }

        val cx = if (isFullOverlay) w / 2f else w * item.xNorm.coerceIn(0.08f, 0.92f)
        val cy = if (isFullOverlay) h / 2f else h * item.yNorm.coerceIn(0.08f, 0.92f)
        rectF.set(cx - drawW / 2f, cy - drawH / 2f, cx + drawW / 2f, cy + drawH / 2f)

        val hasBlend = item.blendMode != LayerBlendMode.NORMAL
        val layerSave = if (hasBlend) {
            VectorMotionEngine.applyBlendMode(blendLayerPaint, item.blendMode)
            canvas.saveLayer(0f, 0f, w.toFloat(), h.toFloat(), blendLayerPaint)
        } else {
            -1
        }

        val cornerR = if (isFullOverlay) 0f else minOf(drawW, drawH) * item.cornerRadiusNorm.coerceIn(0f, 0.25f)

        if (!isFullOverlay && !hasBlend && item.showFrameBorder) {
            solidPaint.color = Color.argb((alphaInt * 0.45f).toInt(), 5, 8, 16)
            canvas.drawRoundRect(
                rectF.left + 4f,
                rectF.top + 6f,
                rectF.right + 4f,
                rectF.bottom + 6f,
                cornerR,
                cornerR,
                solidPaint
            )
        }

        canvas.save()
        if (cornerR > 1f) {
            clipPath.reset()
            clipPath.addRoundRect(rectF, cornerR, cornerR, Path.Direction.CW)
            canvas.clipPath(clipPath)
        }
        srcRect.set(0, 0, bmp.width, bmp.height)
        bitmapPaint.alpha = alphaInt
        bitmapPaint.colorFilter = null
        canvas.drawBitmap(bmp, srcRect, rectF, bitmapPaint)
        bitmapPaint.alpha = 255
        canvas.restore()

        if (!isFullOverlay && !hasBlend && item.showFrameBorder) {
            strokePaint.color = Color.argb((alphaInt * 0.85f).toInt(), Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
            strokePaint.strokeWidth = (minOf(w, h) * 0.0045f).coerceAtLeast(2f)
            canvas.drawRoundRect(rectF, cornerR, cornerR, strokePaint)
        }

        if (hasBlend && layerSave >= 0) {
            canvas.restoreToCount(layerSave)
            VectorMotionEngine.applyBlendMode(blendLayerPaint, LayerBlendMode.NORMAL)
        }
    }

    private fun drawBroadcastChrome(
        canvas: Canvas,
        w: Int,
        h: Int,
        project: NewsProject,
        positionMs: Long,
        targetBitmapDim: Int,
        activeClipIndex: Int = -1,
        clipProgress: Float = 0f,
        allowSyncBitmapDecode: Boolean = true,
        guardState: FrameGuardState? = null
    ) {
        val primary = project.primaryColorHex.toInt()
        val accent = project.accentColorHex.toInt()
        val minDim = minOf(w, h).toFloat()
        val gSettings = globalOverlaySettings
        val globalOn = gSettings.globalNewsOverlayEnabled

        val effectiveBadgeLabel = gSettings.globalBreakingBadgeText.trim()
            .ifBlank { project.liveBadgeLabel.trim() }
            .ifBlank { "ব্রেকিং নিউজ" }
        val effectiveHeadline = gSettings.globalHeadlineText.trim()
            .ifBlank { project.headlineText.trim() }
            .ifBlank { project.title.trim() }
        val effectiveTicker = gSettings.globalTickerText.trim()
            .ifBlank { project.tickerText.trim() }
            .ifBlank { effectiveHeadline }

        val hasTopLeftLiveBadge = globalOn && gSettings.globalBreakingBoxEnabled && effectiveBadgeLabel.isNotBlank()
        val showHeadlineNow = globalOn && gSettings.globalHeadlineBoxEnabled && effectiveHeadline.isNotBlank()
        val showTickerNow = globalOn && gSettings.globalTickerEnabled && effectiveTicker.isNotBlank()
        val effectiveLowerThirdStyle = if (gSettings.globalApplyStyleToAll) {
            gSettings.globalLowerThirdStyle
        } else {
            project.lowerThirdStyle
        }

        project.overlayVideos.forEach { ov ->
            if (positionMs in ov.startMs..ov.endMs) {
                drawOverlayVideoLayer(
                    canvas = canvas,
                    w = w,
                    h = h,
                    item = ov,
                    positionMs = positionMs,
                    targetBitmapDim = targetBitmapDim,
                    accentColor = accent,
                    allowSyncBitmapDecode = allowSyncBitmapDecode
                )
            }
        }

        val resolvedStickers = RenderGuard.resolveStickersWithHold(
            stickers = project.animatedStickers,
            positionMs = positionMs,
            bridgeGapMs = RenderGuard.DEFAULT_BRIDGE_GAP_MS,
            maxHoldZoom = RenderGuard.MAX_HOLD_ZOOM
        )
        resolvedStickers.forEach { resolved ->
            val st = resolved.sticker
            val applyHold = resolved.isHolding && resolved.holdZoom > 1.0005f
            if (applyHold) {
                canvas.save()
                canvas.scale(resolved.holdZoom, resolved.holdZoom, w * st.xNorm, h * st.yNorm)
            }
            drawAnimatedStickerOverlay(
                canvas, w, h, st, resolved.renderPositionMs, primary, accent, allowSyncBitmapDecode
            )
            if (applyHold) {
                canvas.restore()
            }
        }

        val allowFactCard = guardState?.showFactCard ?: true
        var drewFactCardNow = false
        project.textOverlays.forEach { item ->
            if (positionMs in item.startMs..item.endMs) {
                val isFactCard = RenderGuard.isFactCardOverlay(item)
                if (!allowFactCard && isFactCard) {
                    return@forEach
                }
                if (isFactCard) drewFactCardNow = true
                drawCustomOverlay(
                    canvas, w, h, item, positionMs, primary, accent, hasTopLeftLiveBadge
                )
            }
        }

        val tickerH = if (showTickerNow) minDim * 0.078f else 0f
        val isPortrait9x16 = h > w
        val activeClip = project.clips.getOrNull(activeClipIndex)
        val hasClipFactCallout = allowFactCard && activeClip != null &&
            (activeClip.reenactmentSpec.isNotBlank() || activeClip.factDocSpec.isNotBlank())
        val resolvedSubAnchorYNorm = SafeZones9x16.resolveSubtitleAnchorYNorm(
            requestedYNorm = project.subtitles.yNorm,
            showHeadline = showHeadlineNow,
            showTicker = showTickerNow,
            showFactCard = drewFactCardNow || hasClipFactCallout,
            isPortrait9x16 = isPortrait9x16
        )

        if (project.subtitles.enabled && project.subtitles.cues.isNotEmpty()) {
            drawActiveSubtitle(canvas, w, h, project.subtitles, positionMs, resolvedSubAnchorYNorm)
        }

        if (hasTopLeftLiveBadge) {
            val padX = w * 0.032f
            val padY = h * 0.042f
            val label = if (effectiveBadgeLabel.any { it in '\u0980'..'\u09FF' }) {
                effectiveBadgeLabel
            } else {
                effectiveBadgeLabel.uppercase()
            }
            textPaint.typeface = resolveTypeface(label, headlineTypeface)
            textPaint.textSize = (minDim * 0.040f).coerceAtLeast(15f)
            textPaint.textAlign = Paint.Align.LEFT
            val textW = textPaint.measureText(label)
            val dotSpace = minDim * 0.046f
            val boxW = (textW + dotSpace + minDim * 0.062f).coerceAtMost(w * 0.72f)
            val boxH = minDim * 0.074f

            // Subtle drop shadow + glossy studio gradient breaking frame
            rectF.set(padX + 2f, padY + 4f, padX + boxW + 2f, padY + boxH + 4f)
            solidPaint.color = Color.argb(135, 4, 8, 16)
            canvas.drawRoundRect(rectF, boxH * 0.22f, boxH * 0.22f, solidPaint)

            rectF.set(padX, padY, padX + boxW, padY + boxH)
            val darkerPrimary = Color.rgb(
                (Color.red(primary) * 0.72f).toInt().coerceIn(0, 255),
                (Color.green(primary) * 0.72f).toInt().coerceIn(0, 255),
                (Color.blue(primary) * 0.72f).toInt().coerceIn(0, 255)
            )
            solidPaint.shader = LinearGradient(
                0f, padY, 0f, padY + boxH,
                primary, darkerPrimary, Shader.TileMode.CLAMP
            )
            canvas.drawRoundRect(rectF, boxH * 0.22f, boxH * 0.22f, solidPaint)
            solidPaint.shader = null

            strokePaint.color = Color.argb(145, 255, 255, 255)
            strokePaint.strokeWidth = (minDim * 0.003f).coerceAtLeast(1.4f)
            canvas.drawRoundRect(rectF, boxH * 0.22f, boxH * 0.22f, strokePaint)

            val pulsePhase = abs(sin(positionMs / 350.0)).toFloat()
            val pulseAlpha = (140 + 115 * pulsePhase).toInt()
            val dotCx = padX + minDim * 0.03f
            val dotCy = padY + boxH / 2f
            solidPaint.color = Color.argb((pulsePhase * 110).toInt(), 255, 255, 255)
            canvas.drawCircle(dotCx, dotCy, minDim * 0.022f, solidPaint)
            solidPaint.color = Color.argb(pulseAlpha, 255, 255, 255)
            canvas.drawCircle(dotCx, dotCy, minDim * 0.012f, solidPaint)

            textPaint.color = Color.WHITE
            val textY = padY + boxH * 0.71f
            canvas.drawText(label, padX + dotSpace + minDim * 0.01f, textY, textPaint)
        }

        if (project.logo.enabled) {
            drawChannelLogo(canvas, w, h, project, positionMs, targetBitmapDim, allowSyncBitmapDecode)
        }

        if (project.sourceCredit.isNotBlank()) {
            val credit = project.sourceCredit.trim()
            textPaint.typeface = resolveTypeface(credit, bodyTypeface)
            textPaint.textSize = (minDim * 0.026f).coerceAtLeast(11f)
            textPaint.textAlign = Paint.Align.RIGHT
            val creditW = textPaint.measureText(credit) + minDim * 0.04f
            val creditH = minDim * 0.045f
            val baseBottom = h - tickerH - (if (showHeadlineNow) minDim * 0.22f else h * 0.03f)
            rectF.set(w - w * 0.035f - creditW, baseBottom - creditH, w - w * 0.035f, baseBottom)
            solidPaint.color = Color.argb(165, 10, 14, 22)
            canvas.drawRoundRect(rectF, creditH * 0.3f, creditH * 0.3f, solidPaint)
            textPaint.color = Color.argb(230, 226, 232, 240)
            canvas.drawText(credit, w - w * 0.035f - minDim * 0.02f, baseBottom - creditH * 0.28f, textPaint)
        }

        if (showHeadlineNow) {
            drawLowerThird(
                canvas = canvas,
                w = w,
                h = h,
                project = project,
                primary = primary,
                accent = accent,
                tickerHeight = tickerH,
                headlineOverride = effectiveHeadline,
                badgeOverride = effectiveBadgeLabel,
                styleOverride = effectiveLowerThirdStyle
            )
        }
        if (tickerH > 0f) {
            drawScrollingTicker(
                canvas = canvas,
                w = w,
                h = h,
                project = project,
                primary = primary,
                accent = accent,
                tickerHeight = tickerH,
                positionMs = positionMs,
                tickerOverride = effectiveTicker
            )
        }

        // Sleek bottom segmented step-progress indicator for Explainer / Doc Reel mode (no lower-third/ticker)
        if (project.clips.size > 1 && !showHeadlineNow && !showTickerNow && activeClipIndex >= 0) {
            val totalSegs = project.clips.size.coerceAtMost(24)
            val mappedIdx = ((activeClipIndex * totalSegs) / project.clips.size.coerceAtLeast(1)).coerceIn(0, totalSegs - 1)
            val barLeft = w * 0.06f
            val barRight = w * 0.94f
            val gap = (minDim * 0.012f).coerceIn(3f, 9f)
            val segW = ((barRight - barLeft) - gap * (totalSegs - 1)) / totalSegs
            val segH = (minDim * 0.009f).coerceIn(3f, 7f)
            val segTop = h * 0.962f
            for (s in 0 until totalSegs) {
                val sx = barLeft + s * (segW + gap)
                rectF.set(sx, segTop, sx + segW, segTop + segH)
                solidPaint.color = Color.argb(85, 255, 255, 255)
                canvas.drawRoundRect(rectF, segH * 0.5f, segH * 0.5f, solidPaint)
                if (s < mappedIdx) {
                    solidPaint.color = accent
                    canvas.drawRoundRect(rectF, segH * 0.5f, segH * 0.5f, solidPaint)
                } else if (s == mappedIdx) {
                    val fillW = (segW * clipProgress.coerceIn(0.08f, 1f))
                    rectF.set(sx, segTop, sx + fillW, segTop + segH)
                    solidPaint.color = accent
                    canvas.drawRoundRect(rectF, segH * 0.5f, segH * 0.5f, solidPaint)
                }
            }
        }

        // Sleek Cinematic Top Story Progress Bar (opt-in feature)
        if (project.showProgressBar) {
            val totalDur = project.totalDurationMs.coerceAtLeast(1000L).toFloat()
            val overallFrac = (positionMs / totalDur).coerceIn(0f, 1f)
            val barH = (minDim * 0.011f).coerceIn(4f, 9f)
            solidPaint.color = Color.argb(95, 10, 14, 24)
            canvas.drawRect(0f, 0f, w.toFloat(), barH, solidPaint)
            solidPaint.color = accent
            canvas.drawRect(0f, 0f, w * overallFrac, barH, solidPaint)
            // Glowing tip pip
            solidPaint.color = Color.WHITE
            canvas.drawCircle((w * overallFrac).coerceIn(barH, w - barH), barH * 0.5f, barH * 0.72f, solidPaint)
        }
    }

    private fun drawChannelLogo(
        canvas: Canvas,
        w: Int,
        h: Int,
        project: NewsProject,
        positionMs: Long,
        targetBitmapDim: Int,
        allowSyncBitmapDecode: Boolean = true
    ) {
        val logoCfg = project.logo
        val minDim = minOf(w, h).toFloat()
        val logoSize = minDim * logoCfg.sizePercent.coerceIn(0.07f, 0.48f)
        val cx = w * logoCfg.position.xNorm
        val cy = h * logoCfg.position.yNorm
        val left = (cx - logoSize / 2f).coerceIn(w * 0.025f, w - logoSize - w * 0.025f)
        val top = (cy - logoSize / 2f).coerceIn(h * 0.03f, h - logoSize - h * 0.20f)

        val pulseScale = if (logoCfg.animatedPulse) {
            1.0f + 0.025f * sin(positionMs / 500.0).toFloat()
        } else {
            1.0f
        }

        canvas.save()
        canvas.scale(pulseScale, pulseScale, left + logoSize / 2f, top + logoSize / 2f)

        val alphaInt = (logoCfg.opacity * 255).toInt().coerceIn(40, 255)
        val gifMovie = bitmapLoader.loadLogoMovieIfGif(logoCfg.customUri)
        if (gifMovie != null) {
            bitmapLoader.drawGifFrame(canvas, gifMovie, positionMs, left, top, logoSize, alphaInt)
        } else {
            val bmp: Bitmap? = bitmapLoader.loadDefaultLogoBitmap(
                customUri = logoCfg.customUri,
                targetSize = (targetBitmapDim / 2).coerceAtLeast(220),
                allowSyncDecode = allowSyncBitmapDecode
            )
            if (bmp != null) {
                rectF.set(left, top, left + logoSize, top + logoSize)
                solidPaint.color = Color.argb((alphaInt * 0.5f).toInt(), 255, 255, 255)
                val corner = logoSize * 0.16f
                canvas.drawRoundRect(
                    left - 2f,
                    top - 2f,
                    left + logoSize + 2f,
                    top + logoSize + 2f,
                    corner,
                    corner,
                    solidPaint
                )
                bitmapPaint.alpha = alphaInt
                canvas.save()
                clipPath.reset()
                clipPath.addRoundRect(rectF, corner, corner, Path.Direction.CW)
                canvas.clipPath(clipPath)
                canvas.drawBitmap(bmp, null, rectF, bitmapPaint)
                canvas.restore()
                bitmapPaint.alpha = 255
            }
        }

        if (logoCfg.channelTag.isNotBlank()) {
            val tag = logoCfg.channelTag.trim()
            textPaint.typeface = resolveTypeface(tag, headlineTypeface)
            textPaint.textSize = (minDim * 0.026f).coerceAtLeast(10f)
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.color = Color.argb(alphaInt, 255, 255, 255)
            canvas.drawText(tag, left + logoSize / 2f, top + logoSize + minDim * 0.032f, textPaint)
        }
        canvas.restore()
    }

    private fun drawLowerThird(
        canvas: Canvas,
        w: Int,
        h: Int,
        project: NewsProject,
        primary: Int,
        accent: Int,
        tickerHeight: Float,
        headlineOverride: String = project.headlineText,
        badgeOverride: String = project.liveBadgeLabel,
        styleOverride: LowerThirdStyle = project.lowerThirdStyle
    ) {
        val minDim = minOf(w, h).toFloat()
        val marginX = w * 0.035f
        val bottomY = h - tickerHeight - h * 0.022f

        val headlineRaw = headlineOverride.trim()
        if (headlineRaw.isBlank()) return
        val headlineDisplay = if (headlineRaw.any { it in '\u0980'..'\u09FF' }) headlineRaw else headlineRaw.uppercase()
        val availTextW = (w - marginX * 2f - minDim * 0.09f).toInt().coerceAtLeast(80)
        val headlineSize = (minDim * 0.050f).coerceIn(14f, 54f)

        textPaint.typeface = resolveTypeface(headlineDisplay, headlineTypeface)
        textPaint.textSize = headlineSize
        textPaint.textAlign = Paint.Align.LEFT

        val layoutKey = "$headlineDisplay|$availTextW|${styleOverride.ordinal}|${headlineSize.toInt()}"
        val layout = if (cachedHeadlineKey == layoutKey && cachedHeadlineLayout != null) {
            cachedHeadlineLayout!!
        } else {
            StaticLayout.Builder
                .obtain(headlineDisplay, 0, headlineDisplay.length, textPaint, availTextW)
                .setAlignment(
                    if (styleOverride == LowerThirdStyle.BOLD_BANNER) {
                        Layout.Alignment.ALIGN_CENTER
                    } else {
                        Layout.Alignment.ALIGN_NORMAL
                    }
                )
                .setMaxLines(2)
                .setEllipsize(android.text.TextUtils.TruncateAt.END)
                .build()
                .also {
                    cachedHeadlineKey = layoutKey
                    cachedHeadlineLayout = it
                }
        }

        val hasSub = project.subHeadlineText.isNotBlank() &&
            (styleOverride == LowerThirdStyle.BREAKING_BAR ||
                styleOverride == LowerThirdStyle.DUAL_DECK ||
                styleOverride == LowerThirdStyle.NEWSPAPER_CUTOUT)
        val isNewspaper = styleOverride == LowerThirdStyle.NEWSPAPER_CUTOUT
        val mastheadH = if (isNewspaper) minDim * 0.052f else 0f
        val subH = if (hasSub) minDim * 0.044f else 0f
        val padV = minDim * 0.024f
        val cardH = mastheadH + subH + layout.height + padV * 2f
        val topY = bottomY - cardH

        when (styleOverride) {
            LowerThirdStyle.NEWSPAPER_CUTOUT -> {
                // Realistic archival newspaper print clipping card
                rectF.set(marginX + 3f, topY + 6f, w - marginX + 3f, bottomY + 6f)
                solidPaint.color = Color.argb(125, 8, 10, 14)
                canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, solidPaint)

                rectF.set(marginX, topY, w - marginX, bottomY)
                solidPaint.color = Color.rgb(244, 239, 226) // Warm newsprint cream
                canvas.drawRoundRect(rectF, minDim * 0.010f, minDim * 0.010f, solidPaint)
                canvas.drawRoundRect(rectF, minDim * 0.010f, minDim * 0.010f, paperGrainPaint)

                // Dark ink outer print border
                strokePaint.color = Color.rgb(24, 24, 27)
                strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2f)
                canvas.drawRoundRect(rectF, minDim * 0.010f, minDim * 0.010f, strokePaint)

                // Masthead strip (ink black + crimson news flag)
                solidPaint.color = Color.rgb(20, 20, 22)
                canvas.drawRect(marginX, topY, w - marginX, topY + mastheadH, solidPaint)

                val flagW = minDim * 0.022f
                solidPaint.color = Color.rgb(185, 28, 28)
                canvas.drawRect(marginX, topY, marginX + flagW, topY + mastheadH, solidPaint)

                val mastheadTitle = badgeOverride.trim().ifBlank { "দৈনিক সংবাদ • SPECIAL REPORT" }
                textPaint.typeface = resolveTypeface(mastheadTitle, headlineTypeface)
                textPaint.color = Color.rgb(250, 247, 240)
                textPaint.textSize = (mastheadH * 0.58f).coerceAtLeast(10f)
                textPaint.textAlign = Paint.Align.LEFT
                canvas.drawText(
                    mastheadTitle,
                    marginX + flagW + minDim * 0.022f,
                    topY + mastheadH * 0.72f,
                    textPaint
                )

                // Right-aligned edition stamp on masthead
                textPaint.typeface = monoTypeface
                textPaint.color = Color.rgb(250, 204, 21)
                textPaint.textSize = (mastheadH * 0.44f).coerceAtLeast(9f)
                textPaint.textAlign = Paint.Align.RIGHT
                canvas.drawText(
                    "PRINT EDITION",
                    w - marginX - minDim * 0.024f,
                    topY + mastheadH * 0.69f,
                    textPaint
                )

                // Classic double horizontal newspaper ink rule under masthead
                val ruleY = topY + mastheadH + 4f
                solidPaint.color = Color.rgb(185, 28, 28)
                canvas.drawRect(marginX + minDim * 0.02f, ruleY, w - marginX - minDim * 0.02f, ruleY + 3f, solidPaint)
                solidPaint.color = Color.rgb(24, 24, 27)
                canvas.drawRect(marginX + minDim * 0.02f, ruleY + 5f, w - marginX - minDim * 0.02f, ruleY + 6.5f, solidPaint)

                // Dark ink bold newspaper headline
                layout.paint.color = Color.rgb(17, 24, 39)
                canvas.save()
                canvas.translate(marginX + minDim * 0.034f, topY + mastheadH + padV * 0.95f)
                layout.draw(canvas)
                canvas.restore()

                // Optional sub-headline deck below main newspaper headline
                if (hasSub) {
                    val subStr = project.subHeadlineText.trim()
                    textPaint.typeface = resolveTypeface(subStr, bodyTypeface)
                    textPaint.color = Color.rgb(55, 65, 81)
                    textPaint.textSize = (subH * 0.56f).coerceAtLeast(10f)
                    textPaint.textAlign = Paint.Align.LEFT
                    canvas.drawText(
                        subStr,
                        marginX + minDim * 0.034f,
                        bottomY - padV * 0.55f,
                        textPaint
                    )
                }
            }
            LowerThirdStyle.BREAKING_BAR, LowerThirdStyle.DUAL_DECK -> {
                rectF.set(marginX + 2f, topY + 5f, w - marginX + 2f, bottomY + 5f)
                solidPaint.color = Color.argb(125, 2, 5, 12)
                canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, solidPaint)

                rectF.set(marginX, topY, w - marginX, bottomY)
                solidPaint.shader = LinearGradient(
                    0f, topY, 0f, bottomY,
                    Color.argb(242, 20, 28, 44),
                    Color.argb(246, 9, 13, 22),
                    Shader.TileMode.CLAMP
                )
                canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, solidPaint)
                solidPaint.shader = null

                strokePaint.color = Color.argb(58, 255, 255, 255)
                strokePaint.strokeWidth = (minDim * 0.0022f).coerceAtLeast(1.1f)
                canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, strokePaint)

                solidPaint.color = primary
                canvas.drawRect(marginX, topY, marginX + minDim * 0.018f, bottomY, solidPaint)

                if (hasSub) {
                    solidPaint.color = accent
                    canvas.drawRect(marginX + minDim * 0.018f, topY, w - marginX, topY + subH, solidPaint)
                    textPaint.typeface = resolveTypeface(project.subHeadlineText, bodyTypeface)
                    textPaint.color = Color.rgb(12, 15, 22)
                    textPaint.textSize = (subH * 0.60f).coerceAtLeast(10f)
                    textPaint.textAlign = Paint.Align.LEFT
                    canvas.drawText(
                        project.subHeadlineText.uppercase(),
                        marginX + minDim * 0.036f,
                        topY + subH * 0.72f,
                        textPaint
                    )
                }

                layout.paint.color = Color.WHITE
                canvas.save()
                canvas.translate(marginX + minDim * 0.040f, topY + subH + padV)
                layout.draw(canvas)
                canvas.restore()
            }
            LowerThirdStyle.MINIMAL_GLASS -> {
                rectF.set(marginX + 2f, topY + 4f, w - marginX + 2f, bottomY + 4f)
                solidPaint.color = Color.argb(110, 2, 6, 14)
                canvas.drawRoundRect(rectF, minDim * 0.025f, minDim * 0.025f, solidPaint)

                rectF.set(marginX, topY, w - marginX, bottomY)
                solidPaint.shader = LinearGradient(
                    0f, topY, 0f, bottomY,
                    Color.argb(214, 24, 34, 52),
                    Color.argb(226, 11, 16, 28),
                    Shader.TileMode.CLAMP
                )
                canvas.drawRoundRect(rectF, minDim * 0.025f, minDim * 0.025f, solidPaint)
                solidPaint.shader = null

                strokePaint.color = Color.argb(72, 255, 255, 255)
                strokePaint.strokeWidth = (minDim * 0.0022f).coerceAtLeast(1.1f)
                canvas.drawRoundRect(rectF, minDim * 0.025f, minDim * 0.025f, strokePaint)

                solidPaint.color = accent
                canvas.drawRect(marginX, bottomY - 4f, w - marginX, bottomY, solidPaint)

                layout.paint.color = Color.WHITE
                canvas.save()
                canvas.translate(marginX + minDim * 0.035f, topY + padV)
                layout.draw(canvas)
                canvas.restore()
            }
            LowerThirdStyle.BOLD_BANNER -> {
                rectF.set(marginX + 2f, topY + 5f, w - marginX + 2f, bottomY + 5f)
                solidPaint.color = Color.argb(120, 4, 6, 12)
                canvas.drawRoundRect(rectF, minDim * 0.018f, minDim * 0.018f, solidPaint)

                rectF.set(marginX, topY, w - marginX, bottomY)
                val darkerPrimary = Color.rgb(
                    (Color.red(primary) * 0.68f).toInt().coerceIn(0, 255),
                    (Color.green(primary) * 0.68f).toInt().coerceIn(0, 255),
                    (Color.blue(primary) * 0.68f).toInt().coerceIn(0, 255)
                )
                solidPaint.shader = LinearGradient(
                    0f, topY, 0f, bottomY,
                    primary, darkerPrimary, Shader.TileMode.CLAMP
                )
                canvas.drawRoundRect(rectF, minDim * 0.018f, minDim * 0.018f, solidPaint)
                solidPaint.shader = null

                strokePaint.color = Color.argb(85, 255, 255, 255)
                strokePaint.strokeWidth = (minDim * 0.0024f).coerceAtLeast(1.1f)
                canvas.drawRoundRect(rectF, minDim * 0.018f, minDim * 0.018f, strokePaint)

                layout.paint.color = Color.WHITE
                canvas.save()
                canvas.translate(marginX + minDim * 0.045f, topY + padV)
                layout.draw(canvas)
                canvas.restore()
            }
            LowerThirdStyle.DOCUMENTARY_SLATE -> {
                rectF.set(marginX, topY, w - marginX, bottomY)
                solidPaint.color = Color.argb(215, 20, 20, 24)
                canvas.drawRect(rectF, solidPaint)
                solidPaint.color = accent
                canvas.drawRect(marginX, topY, marginX + minDim * 0.012f, bottomY, solidPaint)

                layout.paint.color = Color.WHITE
                canvas.save()
                canvas.translate(marginX + minDim * 0.035f, topY + padV)
                layout.draw(canvas)
                canvas.restore()
            }
            LowerThirdStyle.TICKER_ONLY -> {
                rectF.set(marginX, topY, w - marginX, bottomY)
                solidPaint.color = Color.argb(220, 10, 14, 22)
                canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, solidPaint)

                layout.paint.color = Color.WHITE
                canvas.save()
                canvas.translate(marginX + minDim * 0.035f, topY + padV)
                layout.draw(canvas)
                canvas.restore()
            }
        }
    }

    private fun drawScrollingTicker(
        canvas: Canvas,
        w: Int,
        h: Int,
        project: NewsProject,
        primary: Int,
        accent: Int,
        tickerHeight: Float,
        positionMs: Long,
        tickerOverride: String = project.tickerText
    ) {
        val top = h - tickerHeight
        solidPaint.color = Color.rgb(10, 13, 20)
        canvas.drawRect(0f, top, w.toFloat(), h.toFloat(), solidPaint)

        solidPaint.color = primary
        canvas.drawRect(0f, top, w.toFloat(), top + 3f, solidPaint)

        val badgeLabel = "BREAKING"
        textPaint.typeface = monoTypeface
        textPaint.textSize = (tickerHeight * 0.42f).coerceAtLeast(10f)
        textPaint.textAlign = Paint.Align.CENTER
        val tagW = maxOf(w * 0.21f, textPaint.measureText(badgeLabel) + w * 0.05f)

        solidPaint.color = accent
        canvas.drawRect(0f, top, tagW, h.toFloat(), solidPaint)

        textPaint.color = Color.rgb(10, 13, 20)
        canvas.drawText(badgeLabel, tagW / 2f, top + tickerHeight * 0.67f, textPaint)

        val rawTicker = tickerOverride.ifBlank { "NEWS DESK LIVE COVERAGE" }.trim()
        val tickerStr = if (rawTicker.endsWith("•") || rawTicker.endsWith("• ")) "$rawTicker " else "$rawTicker  •  "
        textPaint.typeface = resolveTypeface(tickerStr, bodyTypeface)
        textPaint.color = Color.WHITE
        textPaint.textSize = (tickerHeight * 0.46f).coerceAtLeast(11f)
        textPaint.textAlign = Paint.Align.LEFT

        val unitW = textPaint.measureText(tickerStr).coerceAtLeast(100f)
        val scrollPx = ((positionMs / 1000f) * (w * 0.18f)) % unitW

        canvas.save()
        canvas.clipRect(tagW, top, w.toFloat(), h.toFloat())
        var drawX = tagW + w * 0.04f - scrollPx
        while (drawX < w + unitW) {
            canvas.drawText(tickerStr, drawX, top + tickerHeight * 0.67f, textPaint)
            drawX += unitW
        }
        canvas.restore()
    }

    private fun drawAnimatedStickerOverlay(
        canvas: Canvas,
        w: Int,
        h: Int,
        st: AnimatedStickerItem,
        positionMs: Long,
        primaryColor: Int,
        accentColor: Int,
        allowSyncBitmapDecode: Boolean = true
    ) {
        val customGif = if (!st.customGifUri.isNullOrBlank()) {
            bitmapLoader.loadLogoMovieIfGif(st.customGifUri)
        } else {
            null
        }
        val customBitmap = if (customGif == null && !st.customImageUri.isNullOrBlank()) {
            bitmapLoader.loadBitmap(
                uriStr = st.customImageUri,
                targetMaxDim = 512,
                allowSyncDecode = allowSyncBitmapDecode
            )
        } else {
            null
        }

        val minDim = minOf(w, h).toFloat()
        val localTimeMs = (positionMs - st.startMs).coerceAtLeast(0L)
        val totalDurMs = (st.endMs - st.startMs).coerceAtLeast(1L).toFloat()
        val stProgress = (localTimeMs.toFloat() / totalDurMs).coerceIn(0f, 1f)
        val stTimeSec = localTimeMs / 1000f

        val pathSample = VectorMotionEngine.evaluateMotionPathNorm(
            preset = st.motionPathPreset,
            penPoints = st.penPathPoints,
            baseXNorm = st.xNorm,
            baseYNorm = st.yNorm,
            progress01 = stProgress,
            orientAlongPath = st.orientAlongPath
        )

        // Draw delicate motion-path trajectory trail when curved path or custom Pen points are active
        if (pathSample.hasPath &&
            st.motionPathPreset != VectorPathPreset.NONE &&
            VectorMotionEngine.buildMotionCurveAndroidPath(
                preset = st.motionPathPreset,
                penPoints = st.penPathPoints,
                baseXNorm = st.xNorm,
                baseYNorm = st.yNorm,
                widthPx = w.toFloat(),
                heightPx = h.toFloat(),
                outPath = penCurvePath
            )
        ) {
            penCurvePaint.color = Color.argb(115, Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
            penCurvePaint.strokeWidth = (minDim * 0.0045f).coerceIn(1.8f, 5f)
            canvas.drawPath(penCurvePath, penCurvePaint)
        }

        val effectiveItem = if (pathSample.hasPath) {
            st.copy(xNorm = pathSample.xNorm, yNorm = pathSample.yNorm)
        } else {
            st
        }
        val layerBlurPx = VectorMotionEngine.computeEffectiveBlurPx(
            radiusNorm = st.blurRadius,
            mode = st.blurMode,
            progress01 = stProgress,
            timeSec = stTimeSec,
            minDim = minDim
        )

        val renderStickerLayer: (Canvas) -> Unit = { layerCanvas ->
            // After-Effects Lottie motion accent behind focal overlay (subtle halo rings / shockwave / radar)
            if (effectiveItem.customImageUri.isNullOrBlank() && effectiveItem.customGifUri.isNullOrBlank()) {
                val lottieSize = (minDim * 0.56f * effectiveItem.scale.coerceIn(0.45f, 2.5f)).coerceIn(80f, minDim * 0.92f)
                LottieMotionPackEngine.drawOverlayLottieAccent(
                    context = appContext,
                    canvas = layerCanvas,
                    item = effectiveItem,
                    cx = w * effectiveItem.xNorm.coerceIn(0.08f, 0.92f),
                    cy = h * effectiveItem.yNorm.coerceIn(0.10f, 0.86f),
                    sizePx = lottieSize,
                    localMs = localTimeMs,
                    alpha = 210
                )
            }
            if (effectiveItem.motionCardStyle != MotionCardStyle.NONE) {
                val resolvedFace = resolveTypeface(effectiveItem.calloutBadge.ifBlank { effectiveItem.label }, headlineTypeface)
                MotionCardRenderer.drawMotionPhotoCard(
                    canvas = layerCanvas,
                    w = w,
                    h = h,
                    item = effectiveItem,
                    positionMs = positionMs,
                    primaryColor = primaryColor,
                    accentColor = accentColor,
                    headlineFace = resolvedFace,
                    monoFace = monoTypeface
                ) { cx, cy, visualSize, localMs, alpha ->
                    layerCanvas.save()
                    if (pathSample.hasPath && st.orientAlongPath && abs(pathSample.angleDeg) > 0.1f) {
                        layerCanvas.rotate(pathSample.angleDeg.coerceIn(-45f, 45f), cx, cy)
                    }
                    when {
                        customGif != null -> bitmapLoader.drawGifFrame(
                            canvas = layerCanvas,
                            movie = customGif,
                            timeMs = localMs,
                            left = cx - visualSize / 2f,
                            top = cy - visualSize / 2f,
                            size = visualSize,
                            alpha = alpha
                        )
                        customBitmap != null && !customBitmap.isRecycled -> drawCustomAssetBitmap(
                            canvas = layerCanvas,
                            bitmap = customBitmap,
                            centerX = cx,
                            centerY = cy,
                            sizePx = visualSize * if (effectiveItem.customImageIsPortrait) 1.12f else 1.16f,
                            timeMs = localMs,
                            motion = effectiveItem.motion,
                            alpha = alpha,
                            isPortrait = effectiveItem.customImageIsPortrait,
                            accentColor = accentColor,
                            drawStandaloneBacking = false
                        )
                        effectiveItem.kind == AnimatedStickerKind.VECTOR_MORPH_SHAPE -> {
                            layerCanvas.save()
                            layerCanvas.translate(cx, cy)
                            AnimatedStickerCanvasRenderer.drawVectorMorphShape(
                                canvas = layerCanvas,
                                r = visualSize * 0.5f,
                                t = localMs / 1000f,
                                alpha = alpha,
                                morphFrom = effectiveItem.morphFromShape,
                                morphTo = effectiveItem.morphToShape,
                                morphSpeed = effectiveItem.morphSpeed,
                                gradient = effectiveItem.gradient,
                                fallbackPrimary = primaryColor,
                                fallbackAccent = accentColor
                            )
                            layerCanvas.restore()
                        }
                        else -> AnimatedStickerCanvasRenderer.drawSticker(
                            canvas = layerCanvas,
                            kind = effectiveItem.kind,
                            centerX = cx,
                            centerY = cy,
                            sizePx = visualSize,
                            timeMs = localMs,
                            motion = effectiveItem.motion,
                            alpha = alpha,
                            applyMotion = true,
                            labelText = if (effectiveItem.showLabelOnVideo) effectiveItem.label else "",
                            typeface = resolveTypeface(effectiveItem.label, headlineTypeface),
                            catalogId = effectiveItem.catalogId,
                            entityCount = effectiveItem.entityCount
                        )
                    }
                    layerCanvas.restore()
                }
            } else {
                val isCustomMedia = customBitmap != null || customGif != null
                val baseMultiplier = if (isCustomMedia) 0.44f else 0.28f
                val maxCap = if (isCustomMedia) minDim * 0.96f else minDim * 0.84f
                val stickerSize = (minDim * baseMultiplier * effectiveItem.scale.coerceIn(0.35f, 3.60f)).coerceIn(36f, maxCap)
                val cx = w * effectiveItem.xNorm.coerceIn(0.06f, 0.94f)
                val cy = h * effectiveItem.yNorm.coerceIn(0.08f, 0.88f)

                layerCanvas.save()
                if (pathSample.hasPath && st.orientAlongPath && abs(pathSample.angleDeg) > 0.1f) {
                    layerCanvas.rotate(pathSample.angleDeg, cx, cy)
                }
                when {
                    customGif != null -> bitmapLoader.drawGifFrame(
                        canvas = layerCanvas,
                        movie = customGif,
                        timeMs = localTimeMs,
                        left = cx - stickerSize / 2f,
                        top = cy - stickerSize / 2f,
                        size = stickerSize,
                        alpha = 255
                    )
                    customBitmap != null && !customBitmap.isRecycled -> drawCustomAssetBitmap(
                        canvas = layerCanvas,
                        bitmap = customBitmap,
                        centerX = cx,
                        centerY = cy,
                        sizePx = stickerSize,
                        timeMs = localTimeMs,
                        motion = effectiveItem.motion,
                        alpha = 255,
                        isPortrait = effectiveItem.customImageIsPortrait,
                        accentColor = accentColor,
                        drawStandaloneBacking = effectiveItem.showLabelOnVideo
                    )
                    effectiveItem.kind == AnimatedStickerKind.VECTOR_MORPH_SHAPE -> {
                        layerCanvas.save()
                        layerCanvas.translate(cx, cy)
                        AnimatedStickerCanvasRenderer.drawVectorMorphShape(
                            canvas = layerCanvas,
                            r = stickerSize * 0.52f,
                            t = stTimeSec,
                            alpha = 255,
                            morphFrom = effectiveItem.morphFromShape,
                            morphTo = effectiveItem.morphToShape,
                            morphSpeed = effectiveItem.morphSpeed,
                            gradient = effectiveItem.gradient,
                            fallbackPrimary = primaryColor,
                            fallbackAccent = accentColor
                        )
                        layerCanvas.restore()
                    }
                    else -> {
                        if (effectiveItem.showLabelOnVideo) {
                            solidPaint.color = Color.argb(38, Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
                            layerCanvas.drawCircle(cx, cy, stickerSize * 0.62f, solidPaint)
                        }
                        AnimatedStickerCanvasRenderer.drawSticker(
                            canvas = layerCanvas,
                            kind = effectiveItem.kind,
                            centerX = cx,
                            centerY = cy,
                            sizePx = stickerSize,
                            timeMs = localTimeMs,
                            motion = effectiveItem.motion,
                            alpha = 255,
                            applyMotion = true,
                            labelText = if (effectiveItem.showLabelOnVideo) effectiveItem.label else "",
                            typeface = resolveTypeface(effectiveItem.label, headlineTypeface),
                            catalogId = effectiveItem.catalogId,
                            entityCount = effectiveItem.entityCount
                        )
                    }
                }
                layerCanvas.restore()

                // Documentary Callout Context Pill Badge above animated visual
                if (effectiveItem.showLabelOnVideo && effectiveItem.calloutBadge.isNotBlank()) {
                    val badgeText = if (SvgVectorSceneRenderer.containsAnyDigit(effectiveItem.calloutBadge)) {
                        SvgVectorSceneRenderer.animateMetricCounterText(effectiveItem.calloutBadge, localTimeMs)
                    } else {
                        effectiveItem.calloutBadge
                    }
                    textPaint.typeface = resolveTypeface(badgeText, headlineTypeface)
                    textPaint.textSize = (minDim * 0.032f).coerceIn(11f, 36f)
                    textPaint.textAlign = Paint.Align.CENTER
                    textPaint.style = Paint.Style.FILL
                    val maxBadgeW = w * 0.72f
                    val measuredW = textPaint.measureText(badgeText)
                    if (measuredW > maxBadgeW && measuredW > 1f) {
                        textPaint.textSize *= (maxBadgeW / measuredW)
                    }
                    val padH = textPaint.textSize * 0.62f
                    val padV = textPaint.textSize * 0.34f
                    val pillW = textPaint.measureText(badgeText) + padH * 2f
                    val pillH = textPaint.textSize + padV * 2f
                    val pillCy = (cy - stickerSize * 0.56f).coerceIn(pillH * 0.7f, h * 0.72f)
                    val pillCx = cx.coerceIn(pillW * 0.54f, w - pillW * 0.54f)

                    rectF.set(pillCx - pillW / 2f, pillCy - pillH / 2f, pillCx + pillW / 2f, pillCy + pillH / 2f)
                    val pillShader = if (effectiveItem.gradient.preset != GradientPreset.NONE && effectiveItem.gradient.applyToFill) {
                        VectorMotionEngine.createAnimatedShader(effectiveItem.gradient, rectF.left, rectF.top, rectF.right, rectF.bottom, stTimeSec, 235)
                    } else {
                        null
                    }
                    solidPaint.shader = pillShader
                    solidPaint.color = Color.argb(230, 15, 23, 42)
                    layerCanvas.drawRoundRect(rectF, pillH * 0.45f, pillH * 0.45f, solidPaint)
                    solidPaint.shader = null

                    strokePaint.shader = if (effectiveItem.gradient.preset != GradientPreset.NONE && effectiveItem.gradient.applyToStroke) {
                        VectorMotionEngine.createAnimatedShader(effectiveItem.gradient, rectF.left, rectF.top, rectF.right, rectF.bottom, stTimeSec, 255)
                    } else {
                        null
                    }
                    strokePaint.color = if (effectiveItem.isNegated) Color.rgb(239, 68, 68) else Color.rgb(56, 189, 248)
                    strokePaint.strokeWidth = (minDim * 0.004f).coerceAtLeast(1.8f)
                    layerCanvas.drawRoundRect(rectF, pillH * 0.45f, pillH * 0.45f, strokePaint)
                    strokePaint.shader = null

                    textPaint.color = Color.WHITE
                    layerCanvas.drawText(badgeText, pillCx, pillCy + textPaint.textSize * 0.34f, textPaint)
                }

                if (effectiveItem.isNegated) {
                    val rx = (cx + stickerSize * 0.34f).coerceAtMost(w - minDim * 0.08f)
                    val ry = (cy - stickerSize * 0.34f).coerceAtLeast(minDim * 0.08f)
                    val badgeR = (stickerSize * 0.19f).coerceIn(13f, minDim * 0.09f)

                    solidPaint.color = Color.argb(90, 239, 68, 68)
                    layerCanvas.drawCircle(rx, ry, badgeR * 1.32f, solidPaint)

                    solidPaint.color = Color.rgb(220, 38, 38)
                    layerCanvas.drawCircle(rx, ry, badgeR, solidPaint)

                    strokePaint.color = Color.WHITE
                    strokePaint.strokeWidth = (badgeR * 0.22f).coerceAtLeast(2f)
                    val arm = badgeR * 0.46f
                    layerCanvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                    layerCanvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
                }
            }
        }

        val hasBlend = st.blendMode != LayerBlendMode.NORMAL
        if (hasBlend) {
            VectorMotionEngine.applyBlendMode(blendLayerPaint, st.blendMode)
            val saveCount = canvas.saveLayer(0f, 0f, w.toFloat(), h.toFloat(), blendLayerPaint)
            stickerBlurHelper.renderWithBlur(canvas, w, h, layerBlurPx, drawBlock = renderStickerLayer)
            canvas.restoreToCount(saveCount)
            VectorMotionEngine.applyBlendMode(blendLayerPaint, LayerBlendMode.NORMAL)
        } else {
            stickerBlurHelper.renderWithBlur(canvas, w, h, layerBlurPx, drawBlock = renderStickerLayer)
        }
    }

    private fun drawCustomOverlay(
        canvas: Canvas,
        w: Int,
        h: Int,
        item: com.example.model.TextOverlayItem,
        positionMs: Long,
        primary: Int,
        accent: Int,
        avoidTopLeftBadge: Boolean = false
    ) {
        val minDim = minOf(w, h).toFloat()
        val elapsedMs = (positionMs - item.startMs).coerceAtLeast(0L).toFloat()
        val remainMs = (item.endMs - positionMs).coerceAtLeast(0L).toFloat()
        val enterP = (elapsedMs / 280f).coerceIn(0f, 1f)
        val exitP = (remainMs / 150f).coerceIn(0f, 1f)
        val animAlpha = (255 * enterP * exitP).toInt().coerceIn(0, 255)
        val slideY = (1f - easeInOut(enterP)) * (minDim * 0.022f)
        val timeSec = elapsedMs / 1000f

        val hasBlend = item.blendMode != LayerBlendMode.NORMAL
        val blendSave = if (hasBlend) {
            VectorMotionEngine.applyBlendMode(blendLayerPaint, item.blendMode)
            canvas.saveLayer(0f, 0f, w.toFloat(), h.toFloat(), blendLayerPaint)
        } else {
            -1
        }

        try {
            val isEditorialStyle = item.style == OverlayStyle.DOC_HEADLINE_OCHRE ||
                item.style == OverlayStyle.DOC_FACT_CHIP ||
                item.style == OverlayStyle.DOC_SPEAKER_CARD ||
                item.style == OverlayStyle.DOC_QUOTE_CREAM

            if (isEditorialStyle) {
                val leftAligned = item.xNorm < 0.36f
                val baseFontRatio = when (item.style) {
                    OverlayStyle.DOC_HEADLINE_OCHRE -> 0.048f
                    OverlayStyle.DOC_SPEAKER_CARD -> 0.044f
                    OverlayStyle.DOC_QUOTE_CREAM -> 0.040f
                    else -> 0.036f
                }
                textPaint.typeface = resolveTypeface(item.text, headlineTypeface)
                textPaint.textSize = (minDim * baseFontRatio * item.scale).coerceIn(13f, 68f)

                val parts = if (item.style == OverlayStyle.DOC_SPEAKER_CARD && item.text.contains("|")) {
                    item.text.split("|", limit = 2).map { it.trim() }
                } else {
                    listOf(item.text)
                }
                val primaryLine = parts.firstOrNull().orEmpty()
                val roleLine = parts.getOrNull(1).orEmpty()

                val maxBoxW = w * 0.88f
                val stripeW = (minDim * 0.013f).coerceAtLeast(4f)
                val padH = minDim * 0.028f
                val padV = minDim * 0.016f

                val mainW = textPaint.measureText(primaryLine)
                if (mainW > maxBoxW - padH * 2f - stripeW && mainW > 1f) {
                    textPaint.textSize *= ((maxBoxW - padH * 2f - stripeW) / mainW)
                }

                val roleTextSize = (textPaint.textSize * 0.72f).coerceAtLeast(10f)
                val measuredMainW = textPaint.measureText(primaryLine)
                textPaint.textSize = roleTextSize
                val measuredRoleW = if (roleLine.isNotEmpty()) textPaint.measureText(roleLine) else 0f
                textPaint.textSize = (minDim * baseFontRatio * item.scale).coerceIn(13f, 68f).let {
                    if (mainW > maxBoxW - padH * 2f - stripeW && mainW > 1f) it * ((maxBoxW - padH * 2f - stripeW) / mainW) else it
                }

                val contentW = maxOf(measuredMainW, measuredRoleW)
                val boxW = (contentW + padH * 2f + if (item.style != OverlayStyle.DOC_FACT_CHIP) stripeW else 0f)
                    .coerceAtMost(maxBoxW)
                val boxH = textPaint.textSize + padV * 2f + if (roleLine.isNotEmpty()) roleTextSize * 1.32f else 0f

                val left = if (leftAligned) {
                    (w * item.xNorm).coerceIn(w * 0.04f, w - boxW - w * 0.04f)
                } else {
                    (w * item.xNorm - boxW / 2f).coerceIn(w * 0.04f, w - boxW - w * 0.04f)
                }
                val minSafeTop = if (avoidTopLeftBadge && item.xNorm < 0.45f) {
                    maxOf(h * 0.132f, h * 0.048f + minDim * 0.088f)
                } else {
                    h * 0.04f
                }
                val isPortrait9x16 = h > w
                val maxSafeTop = if (isPortrait9x16 && RenderGuard.isFactCardOverlay(item)) {
                    (h * SafeZones9x16.factCardZone.bottomNorm() - boxH).coerceAtLeast(minSafeTop)
                } else if (isPortrait9x16) {
                    (h * SafeZones9x16.subtitleCaptionZone.topNorm() - boxH - h * 0.015f).coerceAtLeast(minSafeTop)
                } else {
                    (h - boxH - h * 0.05f).coerceAtLeast(minSafeTop)
                }
                val clampedMinTop = if (isPortrait9x16 && RenderGuard.isFactCardOverlay(item) && item.yNorm >= 0.48f) {
                    maxOf(minSafeTop, h * SafeZones9x16.factCardZone.topNorm()).coerceAtMost(maxSafeTop)
                } else {
                    minSafeTop.coerceAtMost(maxSafeTop)
                }
                val top = (h * item.yNorm - boxH / 2f + slideY).coerceIn(clampedMinTop, maxSafeTop)
                rectF.set(left, top, left + boxW, top + boxH)

                val (bgColor, stripeColor, mainColor) = when (item.style) {
                    OverlayStyle.DOC_HEADLINE_OCHRE -> Triple(
                        Color.argb((animAlpha * 0.96f).toInt(), 16, 26, 25),
                        Color.argb(animAlpha, 232, 165, 72),
                        Color.argb(animAlpha, 255, 255, 255)
                    )
                    OverlayStyle.DOC_FACT_CHIP -> Triple(
                        Color.argb((animAlpha * 0.95f).toInt(), 241, 236, 224),
                        Color.TRANSPARENT,
                        Color.argb(animAlpha, 16, 26, 25)
                    )
                    OverlayStyle.DOC_SPEAKER_CARD -> Triple(
                        Color.argb((animAlpha * 0.96f).toInt(), 16, 26, 25),
                        Color.argb(animAlpha, 179, 38, 30),
                        Color.argb(animAlpha, 255, 255, 255)
                    )
                    else -> Triple(
                        Color.argb((animAlpha * 0.96f).toInt(), 241, 236, 224),
                        Color.argb(animAlpha, 232, 165, 72),
                        Color.argb(animAlpha, 16, 26, 25)
                    )
                }

                val gradShader = if (item.gradient.preset != GradientPreset.NONE) {
                    VectorMotionEngine.createAnimatedShader(item.gradient, rectF.left, rectF.top, rectF.right, rectF.bottom, timeSec, animAlpha)
                } else {
                    null
                }
                solidPaint.shader = if (item.gradient.applyToFill) gradShader else null
                solidPaint.color = bgColor
                val corner = if (item.style == OverlayStyle.DOC_FACT_CHIP) minDim * 0.012f else minDim * 0.006f
                canvas.drawRoundRect(rectF, corner, corner, solidPaint)
                solidPaint.shader = null

                if (item.gradient.applyToStroke && gradShader != null) {
                    strokePaint.shader = gradShader
                    strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(1.8f)
                    canvas.drawRoundRect(rectF, corner, corner, strokePaint)
                    strokePaint.shader = null
                }

                if (stripeColor != Color.TRANSPARENT) {
                    solidPaint.color = stripeColor
                    canvas.drawRect(left, top, left + stripeW, top + boxH, solidPaint)
                }

                textPaint.textAlign = Paint.Align.LEFT
                textPaint.shader = if (item.gradient.applyToText) gradShader else null
                textPaint.color = mainColor
                val textX = left + padH + (if (stripeColor != Color.TRANSPARENT) stripeW * 0.65f else 0f)
                val mainY = top + padV + textPaint.textSize * 0.86f
                canvas.drawText(primaryLine, textX, mainY, textPaint)
                textPaint.shader = null

                if (roleLine.isNotEmpty()) {
                    textPaint.typeface = resolveTypeface(roleLine, bodyTypeface)
                    textPaint.textSize = roleTextSize
                    textPaint.color = Color.argb(animAlpha, 207, 216, 211)
                    canvas.drawText(roleLine, textX, mainY + roleTextSize * 1.25f, textPaint)
                }
                textPaint.textAlign = Paint.Align.CENTER
                return
            }

            textPaint.typeface = resolveTypeface(item.text, headlineTypeface)
            textPaint.textSize = (minDim * 0.052f * item.scale).coerceIn(14f, 84f)
            textPaint.textAlign = Paint.Align.CENTER

            val textW = textPaint.measureText(item.text)
            val padH = minDim * 0.032f
            val padV = minDim * 0.018f
            val cx = w * item.xNorm.coerceIn(0.12f, 0.88f)
            val cy = h * item.yNorm.coerceIn(0.12f, 0.80f)
            val boxW = textW + padH * 2f
            val boxH = textPaint.textSize + padV * 2f

            rectF.set(cx - boxW / 2f, cy - boxH / 2f, cx + boxW / 2f, cy + boxH / 2f)
            val gradShader = if (item.gradient.preset != GradientPreset.NONE) {
                VectorMotionEngine.createAnimatedShader(item.gradient, rectF.left, rectF.top, rectF.right, rectF.bottom, timeSec, animAlpha)
            } else {
                null
            }
            solidPaint.shader = if (item.gradient.applyToFill) gradShader else null

            when (item.style) {
                OverlayStyle.RED_PILL -> {
                    solidPaint.color = primary
                    canvas.drawRoundRect(rectF, boxH * 0.35f, boxH * 0.35f, solidPaint)
                }
                OverlayStyle.DARK_BOX -> {
                    solidPaint.color = Color.argb(210, 12, 16, 26)
                    canvas.drawRoundRect(rectF, boxH * 0.2f, boxH * 0.2f, solidPaint)
                }
                OverlayStyle.AMBER_TAG -> {
                    solidPaint.color = accent
                    canvas.drawRoundRect(rectF, boxH * 0.2f, boxH * 0.2f, solidPaint)
                }
                OverlayStyle.CLEAN_SHADOW -> {
                    textPaint.color = Color.argb(180, 0, 0, 0)
                    canvas.drawText(item.text, cx + 2f, cy + textPaint.textSize * 0.35f + 2f, textPaint)
                }
                OverlayStyle.NEON_SLAM -> {
                    solidPaint.color = Color.argb(228, 8, 16, 32)
                    canvas.drawRoundRect(rectF, boxH * 0.28f, boxH * 0.28f, solidPaint)
                    strokePaint.shader = if (item.gradient.applyToStroke) gradShader else null
                    strokePaint.color = Color.rgb(6, 182, 212)
                    strokePaint.strokeWidth = (minDim * 0.005f).coerceAtLeast(2f)
                    canvas.drawRoundRect(rectF, boxH * 0.28f, boxH * 0.28f, strokePaint)
                    strokePaint.shader = null
                    textPaint.color = Color.argb(160, 236, 72, 153)
                    canvas.drawText(item.text, cx + 2.5f, cy + textPaint.textSize * 0.35f + 2f, textPaint)
                }
                OverlayStyle.ROAST_STAMP -> {
                    solidPaint.shader = null
                    canvas.save()
                    canvas.rotate(-2.5f, cx, cy)
                    solidPaint.shader = if (item.gradient.applyToFill) gradShader else null
                    solidPaint.color = Color.argb(238, 190, 18, 60)
                    canvas.drawRoundRect(rectF, boxH * 0.22f, boxH * 0.22f, solidPaint)
                    solidPaint.shader = null
                    strokePaint.shader = if (item.gradient.applyToStroke) gradShader else null
                    strokePaint.color = Color.rgb(250, 204, 21)
                    strokePaint.strokeWidth = (minDim * 0.005f).coerceAtLeast(2f)
                    canvas.drawRoundRect(rectF, boxH * 0.22f, boxH * 0.22f, strokePaint)
                    strokePaint.shader = null
                    textPaint.shader = if (item.gradient.applyToText) gradShader else null
                    textPaint.color = Color.rgb(250, 204, 21)
                    canvas.drawText(item.text, cx, cy + textPaint.textSize * 0.35f, textPaint)
                    textPaint.shader = null
                    canvas.restore()
                    return
                }
                OverlayStyle.DOC_LEADER_CALLOUT -> {
                    // Format supported: "tx|ty|label" (normalized 0..1 target coords) or plain "label"
                    val segs = item.text.split("|", limit = 3)
                    val targetXNorm = if (segs.size == 3) segs[0].toFloatOrNull()?.coerceIn(0.08f, 0.92f) ?: 0.50f else 0.50f
                    val targetYNorm = if (segs.size == 3) segs[1].toFloatOrNull()?.coerceIn(0.14f, 0.80f) ?: 0.50f else 0.48f
                    val labelTxt = (if (segs.size == 3) segs[2] else item.text).trim()
                    if (labelTxt.isEmpty()) return

                    textPaint.typeface = resolveTypeface(labelTxt, headlineTypeface)
                    textPaint.textSize = (minDim * 0.034f * item.scale).coerceIn(12f, 44f)
                    val lblW = textPaint.measureText(labelTxt)
                    val lblBoxW = (lblW + minDim * 0.046f).coerceAtMost(w * 0.72f)
                    val lblBoxH = textPaint.textSize + minDim * 0.026f
                    val lcx = (w * item.xNorm).coerceIn(lblBoxW * 0.54f, w - lblBoxW * 0.54f)
                    val lcy = (h * item.yNorm + slideY).coerceIn(lblBoxH * 0.75f, h * 0.74f)
                    val tx = w * targetXNorm
                    val ty = h * targetYNorm

                    // Leader line with crisp contrast halo
                    strokePaint.shader = null
                    strokePaint.color = Color.argb((animAlpha * 0.65f).toInt(), 241, 236, 224)
                    strokePaint.strokeWidth = (minDim * 0.009f).coerceAtLeast(3.5f)
                    canvas.drawLine(lcx, lcy, tx, ty, strokePaint)
                    strokePaint.color = Color.argb(animAlpha, 16, 26, 25)
                    strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2f)
                    canvas.drawLine(lcx, lcy, tx, ty, strokePaint)

                    // Target pin ring & pulsing core
                    val pulseR = minDim * (0.015f + 0.004f * sin(timeSec * 5f))
                    solidPaint.color = Color.argb((animAlpha * 0.35f).toInt(), 232, 165, 72)
                    canvas.drawCircle(tx, ty, pulseR * 1.9f, solidPaint)
                    solidPaint.color = Color.argb(animAlpha, 232, 165, 72)
                    canvas.drawCircle(tx, ty, pulseR, solidPaint)
                    strokePaint.color = Color.argb(animAlpha, 16, 26, 25)
                    strokePaint.strokeWidth = (minDim * 0.004f).coerceAtLeast(1.8f)
                    canvas.drawCircle(tx, ty, pulseR, strokePaint)

                    // Callout pill box
                    rectF.set(lcx - lblBoxW / 2f, lcy - lblBoxH / 2f, lcx + lblBoxW / 2f, lcy + lblBoxH / 2f)
                    solidPaint.color = Color.argb((animAlpha * 0.96f).toInt(), 241, 236, 224)
                    canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, solidPaint)
                    strokePaint.color = Color.argb(animAlpha, 16, 26, 25)
                    strokePaint.strokeWidth = (minDim * 0.005f).coerceAtLeast(2f)
                    canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, strokePaint)

                    textPaint.shader = null
                    textPaint.color = Color.argb(animAlpha, 16, 26, 25)
                    canvas.drawText(labelTxt, lcx, lcy + textPaint.textSize * 0.34f, textPaint)
                    return
                }
                OverlayStyle.DOC_STARBURST_BADGE -> {
                    val burstText = item.text.trim()
                    if (burstText.isEmpty()) return
                    textPaint.typeface = resolveTypeface(burstText, headlineTypeface)
                    textPaint.textSize = (minDim * 0.040f * item.scale).coerceIn(13f, 52f)
                    val maxTxtW = w * 0.56f
                    val measured = textPaint.measureText(burstText)
                    if (measured > maxTxtW && measured > 1f) textPaint.textSize *= (maxTxtW / measured)

                    val pop = if (enterP < 0.7f) 0.72f + 0.34f * (enterP / 0.7f) else 1.06f - 0.06f * ((enterP - 0.7f) / 0.3f)
                    val breathe = 1f + 0.025f * sin(timeSec * 3.8f)
                    val bx = (w * item.xNorm).coerceIn(w * 0.20f, w * 0.80f)
                    val by = (h * item.yNorm + slideY).coerceIn(h * 0.14f, h * 0.70f)
                    val rxOuter = maxOf(minDim * 0.18f, textPaint.measureText(burstText) * 0.68f)
                    val ryOuter = maxOf(minDim * 0.11f, textPaint.textSize * 1.95f)
                    val spikes = 18

                    clipPath.reset()
                    for (s in 0 until spikes * 2) {
                        val angle = (s * PI / spikes).toFloat()
                        val mult = if (s % 2 == 0) 1.0f else 0.78f
                        val px = cos(angle) * rxOuter * mult
                        val py = sin(angle) * ryOuter * mult
                        if (s == 0) clipPath.moveTo(px, py) else clipPath.lineTo(px, py)
                    }
                    clipPath.close()

                    canvas.save()
                    canvas.translate(bx, by)
                    canvas.rotate(-3.5f)
                    canvas.scale(pop * breathe, pop * breathe)
                    // Offset hard ink drop shadow
                    canvas.save()
                    canvas.translate(minDim * 0.010f, minDim * 0.012f)
                    solidPaint.shader = null
                    solidPaint.color = Color.argb((animAlpha * 0.78f).toInt(), 16, 26, 25)
                    canvas.drawPath(clipPath, solidPaint)
                    canvas.restore()

                    solidPaint.color = Color.argb(animAlpha, 232, 165, 72)
                    canvas.drawPath(clipPath, solidPaint)
                    strokePaint.shader = null
                    strokePaint.color = Color.argb(animAlpha, 16, 26, 25)
                    strokePaint.strokeWidth = (minDim * 0.007f).coerceAtLeast(2.8f)
                    canvas.drawPath(clipPath, strokePaint)

                    textPaint.shader = null
                    textPaint.color = Color.argb(animAlpha, 16, 26, 25)
                    canvas.drawText(burstText, 0f, textPaint.textSize * 0.34f, textPaint)
                    canvas.restore()
                    return
                }
                OverlayStyle.DOC_RUBBER_STAMP -> {
                    val stampTxt = item.text.trim()
                    if (stampTxt.isEmpty()) return
                    textPaint.typeface = resolveTypeface(stampTxt, headlineTypeface)
                    textPaint.textSize = (minDim * 0.056f * item.scale).coerceIn(16f, 74f)
                    val stampW = (textPaint.measureText(stampTxt) + minDim * 0.068f).coerceAtMost(w * 0.76f)
                    val stampH = textPaint.textSize + minDim * 0.036f
                    val sx = (w * item.xNorm).coerceIn(stampW * 0.54f, w - stampW * 0.54f)
                    val sy = (h * item.yNorm).coerceIn(stampH * 0.7f, h * 0.72f)
                    val slam = if (enterP < 0.35f) 1.38f - 0.38f * (enterP / 0.35f) else 1.0f

                    canvas.save()
                    canvas.translate(sx, sy)
                    canvas.rotate(-7.5f)
                    canvas.scale(slam, slam)
                    rectF.set(-stampW / 2f, -stampH / 2f, stampW / 2f, stampH / 2f)
                    solidPaint.shader = null
                    solidPaint.color = Color.argb((animAlpha * 0.16f).toInt(), 179, 38, 30)
                    canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, solidPaint)

                    strokePaint.shader = null
                    strokePaint.color = Color.argb(animAlpha, 179, 38, 30)
                    strokePaint.strokeWidth = (minDim * 0.0085f).coerceAtLeast(3f)
                    canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, strokePaint)

                    val inset = minDim * 0.009f
                    rectF.inset(inset, inset)
                    strokePaint.strokeWidth = (minDim * 0.003f).coerceAtLeast(1.4f)
                    canvas.drawRoundRect(rectF, minDim * 0.008f, minDim * 0.008f, strokePaint)

                    textPaint.shader = null
                    textPaint.color = Color.argb(animAlpha, 179, 38, 30)
                    canvas.drawText(stampTxt, 0f, textPaint.textSize * 0.34f, textPaint)
                    canvas.restore()
                    return
                }
                OverlayStyle.DOC_HEADLINE_OCHRE,
                OverlayStyle.DOC_FACT_CHIP,
                OverlayStyle.DOC_SPEAKER_CARD,
                OverlayStyle.DOC_QUOTE_CREAM -> Unit
            }
            solidPaint.shader = null

            if (item.gradient.applyToStroke && gradShader != null && item.style != OverlayStyle.CLEAN_SHADOW) {
                strokePaint.shader = gradShader
                strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(1.8f)
                canvas.drawRoundRect(rectF, boxH * 0.25f, boxH * 0.25f, strokePaint)
                strokePaint.shader = null
            }

            textPaint.shader = if (item.gradient.applyToText) gradShader else null
            textPaint.color = if (item.style == OverlayStyle.AMBER_TAG) Color.rgb(12, 15, 22) else item.textColorArgb.toInt()
            canvas.drawText(item.text, cx, cy + textPaint.textSize * 0.35f, textPaint)
            textPaint.shader = null
        } finally {
            if (blendSave >= 0) {
                canvas.restoreToCount(blendSave)
                VectorMotionEngine.applyBlendMode(blendLayerPaint, LayerBlendMode.NORMAL)
            }
        }
    }

    private fun drawActiveSubtitle(
        canvas: Canvas,
        w: Int,
        h: Int,
        sub: SubtitleStyleConfig,
        positionMs: Long,
        maxYNorm: Float = 0.90f
    ) {
        val cue = sub.cues.firstOrNull { positionMs in it.startMs..it.endMs } ?: return
        val cueDur = (cue.endMs - cue.startMs).coerceAtLeast(300L).toFloat()
        val elapsedMs = (positionMs - cue.startMs).coerceAtLeast(0L).toFloat()
        val progress = (elapsedMs / cueDur).coerceIn(0f, 1f)

        val baseTypeface = when (sub.font) {
            SubtitleFontOption.HIND_SILIGURI -> bengaliTypeface
            SubtitleFontOption.NOTO_SANS_BENGALI -> notoSansBengaliTypeface
            SubtitleFontOption.KALPURUSH_SERIF -> kalpurushSerifTypeface
            SubtitleFontOption.BARLOW_CONDENSED -> headlineTypeface
            SubtitleFontOption.PLUS_JAKARTA -> bodyTypeface
            SubtitleFontOption.JETBRAINS_MONO -> monoTypeface
        }
        val resolvedFace = resolveTypeface(cue.text, baseTypeface)
        val minDim = minOf(w, h).toFloat()
        val baseTextSize = (minDim * 0.048f * sub.fontSizeScale.coerceIn(0.45f, 2.40f)).coerceIn(11f, 112f)

        // Animation state
        var animAlpha = 1f
        var animScale = 1f
        var animOffsetY = 0f
        var visibleWordRatio = 1f
        var activeWordIdx = -1

        val rawWords = cue.text.replace('\n', ' ').trim().split(WHITESPACE_REGEX).filter { it.isNotEmpty() }
        if (rawWords.isEmpty()) return

        when (sub.animation) {
            SubtitleAnimation.NONE -> Unit
            SubtitleAnimation.POP_IN -> {
                val t = (elapsedMs / 180f).coerceIn(0f, 1f)
                animScale = if (t < 0.65f) {
                    0.82f + (t / 0.65f) * 0.25f
                } else {
                    1.07f - ((t - 0.65f) / 0.35f) * 0.07f
                }
                animAlpha = (elapsedMs / 100f).coerceIn(0f, 1f)
            }
            SubtitleAnimation.FADE -> {
                val fadeIn = (elapsedMs / 200f).coerceIn(0f, 1f)
                val fadeOut = ((cue.endMs - positionMs).coerceAtLeast(0L) / 180f).coerceIn(0f, 1f)
                animAlpha = minOf(fadeIn, fadeOut)
            }
            SubtitleAnimation.SLIDE_UP -> {
                val t = easeInOut((elapsedMs / 220f).coerceIn(0f, 1f))
                animOffsetY = (1f - t) * (minDim * 0.045f)
                animAlpha = t
            }
            SubtitleAnimation.TYPEWRITER -> {
                visibleWordRatio = (progress * 1.15f).coerceIn(0.12f, 1f)
            }
            SubtitleAnimation.WORD_HIGHLIGHT -> {
                activeWordIdx = (progress * rawWords.size).toInt().coerceIn(0, rawWords.size - 1)
            }
            SubtitleAnimation.GLITCH_FLICKER -> {
                val flick = sin(elapsedMs * 0.045f)
                animScale = if (elapsedMs < 140f) 1.08f else 1.0f + 0.02f * flick
                animOffsetY = if (elapsedMs < 120f) flick * (minDim * 0.008f) else 0f
                activeWordIdx = (progress * rawWords.size).toInt().coerceIn(0, rawWords.size - 1)
            }
            SubtitleAnimation.BOUNCE_WORD -> {
                val t = (elapsedMs / 160f).coerceIn(0f, 1f)
                animScale = 0.88f + 0.16f * sin(t * PI).toFloat()
                activeWordIdx = (progress * rawWords.size).toInt().coerceIn(0, rawWords.size - 1)
            }
        }
        if ((sub.preset == SubtitlePresetStyle.DOC_WORD_BOX ||
                sub.preset == SubtitlePresetStyle.KINETIC_NEON ||
                sub.preset == SubtitlePresetStyle.ROAST_CRIMSON ||
                sub.preset == SubtitlePresetStyle.DEFENSE_TACTICAL_BAR ||
                sub.preset == SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT) &&
            sub.animation != SubtitleAnimation.TYPEWRITER
        ) {
            activeWordIdx = (progress * rawWords.size).toInt().coerceIn(0, rawWords.size - 1)
        }

        val shownWords = if (sub.animation == SubtitleAnimation.TYPEWRITER) {
            val count = (rawWords.size * visibleWordRatio).toInt().coerceIn(1, rawWords.size)
            rawWords.take(count)
        } else {
            rawWords
        }

        textPaint.typeface = resolvedFace
        textPaint.textSize = baseTextSize
        textPaint.textAlign = Paint.Align.CENTER

        val maxLineW = w * 0.90f
        val subCacheKey = "${cue.text}|${shownWords.size}|${sub.lineMode.ordinal}|${sub.font.ordinal}|${(sub.fontSizeScale * 100).toInt()}|${maxLineW.toInt()}"
        val lines: List<List<Pair<String, Int>>>
        val joinedLines: List<String>
        if (cachedSubKey == subCacheKey && cachedSubLines.isNotEmpty()) {
            lines = cachedSubLines
            joinedLines = cachedSubJoinedLines
        } else {
            lines = buildSubtitleLines(
                originalText = cue.text,
                shownWords = shownWords,
                lineMode = sub.lineMode,
                maxLineWidthPx = maxLineW
            )
            joinedLines = lines.map { lp -> lp.joinToString(" ") { it.first } }
            cachedSubKey = subCacheKey
            cachedSubLines = lines
            cachedSubJoinedLines = joinedLines
        }
        if (lines.isEmpty()) return

        val centerX = w / 2f
        val anchorY = h * maxYNorm.coerceIn(0.08f, 0.90f) + animOffsetY
        val lineSpacing = baseTextSize * 1.44f
        val totalBlockH = lines.size * lineSpacing

        canvas.save()
        canvas.scale(animScale, animScale, centerX, anchorY)

        val alphaInt = (animAlpha * 255).toInt().coerceIn(0, 255)
        val textColor = applyAlpha(sub.textColorArgb.toInt(), alphaInt)
        val highlightColor = applyAlpha(sub.highlightColorArgb.toInt(), alphaInt)
        val strokeColor = applyAlpha(sub.strokeColorArgb.toInt(), alphaInt)

        val maxRenderedLineW = joinedLines.maxOfOrNull { textPaint.measureText(it) } ?: 0f

        if (sub.preset == SubtitlePresetStyle.CHAT_BUBBLES ||
            sub.preset == SubtitlePresetStyle.GHOSTED ||
            sub.preset == SubtitlePresetStyle.QUIET_HEADLINE ||
            sub.preset == SubtitlePresetStyle.DOC_WORD_BOX ||
            sub.preset == SubtitlePresetStyle.KINETIC_NEON ||
            sub.preset == SubtitlePresetStyle.ROAST_CRIMSON ||
            sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL ||
            sub.preset == SubtitlePresetStyle.FACT_MINT_PILL ||
            sub.preset == SubtitlePresetStyle.FACT_AMBER_PILL ||
            sub.preset == SubtitlePresetStyle.POLITICS_WHITE_PILL ||
            sub.preset == SubtitlePresetStyle.DEFENSE_TACTICAL_BAR ||
            sub.preset == SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT ||
            sub.preset == SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX
        ) {
            val isFactPill = sub.preset == SubtitlePresetStyle.FACT_MINT_PILL || sub.preset == SubtitlePresetStyle.FACT_AMBER_PILL
            val isPolPill = sub.preset == SubtitlePresetStyle.POLITICS_WHITE_PILL
            val isDefOrGlass = sub.preset == SubtitlePresetStyle.DEFENSE_TACTICAL_BAR || sub.preset == SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT
            val isEli5 = sub.preset == SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX
            val padH = when {
                sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL || isPolPill -> baseTextSize * 0.98f
                isFactPill || isDefOrGlass || isEli5 -> baseTextSize * 0.80f
                else -> baseTextSize * 0.65f
            }
            val padV = when {
                sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL || isPolPill -> baseTextSize * 0.46f
                isFactPill || isDefOrGlass || isEli5 -> baseTextSize * 0.39f
                else -> baseTextSize * 0.34f
            }
            val topB = anchorY - totalBlockH / 2f - padV
            val botB = anchorY + totalBlockH / 2f + padV - (lineSpacing - baseTextSize) * 0.4f
            val radius = when (sub.preset) {
                SubtitlePresetStyle.CHAT_BUBBLES, SubtitlePresetStyle.POLITICS_WHITE_PILL -> (botB - topB) * 0.50f
                SubtitlePresetStyle.CREAM_STORY_PILL -> baseTextSize * 0.68f
                SubtitlePresetStyle.FACT_MINT_PILL, SubtitlePresetStyle.FACT_AMBER_PILL -> baseTextSize * 0.46f
                SubtitlePresetStyle.DEFENSE_TACTICAL_BAR, SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT,
                SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX -> baseTextSize * 0.36f
                SubtitlePresetStyle.GHOSTED, SubtitlePresetStyle.DOC_WORD_BOX,
                SubtitlePresetStyle.KINETIC_NEON, SubtitlePresetStyle.ROAST_CRIMSON -> baseTextSize * 0.38f
                else -> baseTextSize * 0.16f
            }
            if (sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL || isFactPill || isPolPill || isDefOrGlass || isEli5) {
                rectF.set(centerX - maxRenderedLineW / 2f - padH, topB + 6f, centerX + maxRenderedLineW / 2f + padH, botB + 9f)
                solidPaint.color = if (isPolPill) {
                    Color.argb((alphaInt * 0.14f).toInt(), 15, 23, 42)
                } else {
                    Color.argb((alphaInt * 0.30f).toInt(), 4, 6, 10)
                }
                canvas.drawRoundRect(rectF, radius, radius, solidPaint)
            }
            rectF.set(centerX - maxRenderedLineW / 2f - padH, topB, centerX + maxRenderedLineW / 2f + padH, botB)

            solidPaint.color = when (sub.preset) {
                SubtitlePresetStyle.CHAT_BUBBLES -> highlightColor
                SubtitlePresetStyle.GHOSTED -> Color.argb((alphaInt * 0.78f).toInt(), 14, 17, 24)
                SubtitlePresetStyle.QUIET_HEADLINE -> Color.argb((alphaInt * 0.88f).toInt(), 18, 22, 30)
                SubtitlePresetStyle.DOC_WORD_BOX -> Color.argb((alphaInt * 0.88f).toInt(), 12, 16, 26)
                SubtitlePresetStyle.KINETIC_NEON -> Color.argb((alphaInt * 0.88f).toInt(), 8, 18, 36)
                SubtitlePresetStyle.ROAST_CRIMSON -> Color.argb((alphaInt * 0.90f).toInt(), 36, 8, 16)
                SubtitlePresetStyle.CREAM_STORY_PILL -> Color.argb((alphaInt * 0.97f).toInt(), 246, 243, 235)
                SubtitlePresetStyle.FACT_MINT_PILL -> Color.argb((alphaInt * 0.90f).toInt(), 15, 20, 28)
                SubtitlePresetStyle.FACT_AMBER_PILL -> Color.argb((alphaInt * 0.90f).toInt(), 20, 23, 17)
                SubtitlePresetStyle.POLITICS_WHITE_PILL -> Color.argb((alphaInt * 0.98f).toInt(), 255, 255, 255)
                SubtitlePresetStyle.DEFENSE_TACTICAL_BAR -> Color.argb((alphaInt * 0.92f).toInt(), 8, 18, 32)
                SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT -> Color.argb((alphaInt * 0.84f).toInt(), 12, 20, 34)
                SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX -> Color.argb((alphaInt * 0.92f).toInt(), 20, 30, 28)
            }
            canvas.drawRoundRect(rectF, radius, radius, solidPaint)
            if (sub.preset == SubtitlePresetStyle.DOC_WORD_BOX ||
                sub.preset == SubtitlePresetStyle.KINETIC_NEON ||
                sub.preset == SubtitlePresetStyle.ROAST_CRIMSON ||
                sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL ||
                isFactPill ||
                isPolPill ||
                isDefOrGlass ||
                isEli5
            ) {
                strokePaint.color = when (sub.preset) {
                    SubtitlePresetStyle.ROAST_CRIMSON -> Color.argb((alphaInt * 0.65f).toInt(), 244, 63, 94)
                    SubtitlePresetStyle.KINETIC_NEON -> Color.argb((alphaInt * 0.65f).toInt(), 6, 182, 212)
                    SubtitlePresetStyle.CREAM_STORY_PILL -> Color.argb((alphaInt * 0.88f).toInt(), 221, 210, 188)
                    SubtitlePresetStyle.FACT_MINT_PILL -> Color.argb((alphaInt * 0.28f).toInt(), 46, 242, 167)
                    SubtitlePresetStyle.FACT_AMBER_PILL -> Color.argb((alphaInt * 0.30f).toInt(), 251, 191, 36)
                    SubtitlePresetStyle.POLITICS_WHITE_PILL -> Color.argb((alphaInt * 0.75f).toInt(), 203, 213, 225)
                    SubtitlePresetStyle.DEFENSE_TACTICAL_BAR -> Color.argb((alphaInt * 0.72f).toInt(), 239, 68, 68)
                    SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT -> Color.argb((alphaInt * 0.55f).toInt(), 56, 189, 248)
                    SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX -> Color.argb((alphaInt * 0.65f).toInt(), 51, 71, 65)
                    else -> Color.argb((alphaInt * 0.48f).toInt(), 56, 189, 248)
                }
                strokePaint.strokeWidth = (baseTextSize * 0.048f).coerceAtLeast(1.3f)
                canvas.drawRoundRect(rectF, radius, radius, strokePaint)
            }
        }

        val startTopY = anchorY - totalBlockH / 2f + baseTextSize * 0.88f
        val subTextGradientShader = if (sub.gradient.preset != GradientPreset.NONE && sub.gradient.applyToText) {
            val halfW = (maxRenderedLineW * 0.54f).coerceAtLeast(baseTextSize * 2f)
            VectorMotionEngine.createAnimatedShader(
                config = sub.gradient,
                left = centerX - halfW,
                top = anchorY - totalBlockH * 0.55f,
                right = centerX + halfW,
                bottom = anchorY + totalBlockH * 0.55f,
                timeSec = positionMs / 1000f,
                alpha = alphaInt
            )
        } else {
            null
        }

        lines.forEachIndexed { lineIdx, wordPairs ->
            val scaleFactor = if (sub.preset == SubtitlePresetStyle.RANDOM_SCALE) {
                if (lineIdx % 2 == 0) 1.14f else 0.88f
            } else {
                1.0f
            }
            textPaint.textSize = baseTextSize * scaleFactor
            val lineText = joinedLines[lineIdx]
            val lineW = textPaint.measureText(lineText)
            val baselineY = startTopY + lineIdx * lineSpacing

            // Per-line Highlighter Pen marker strip (exactly like screenshot)
            if (sub.preset == SubtitlePresetStyle.HIGHLIGHTER_PEN) {
                val padX = baseTextSize * 0.34f
                val markerTop = baselineY - textPaint.textSize * 0.88f
                val markerBot = baselineY + textPaint.textSize * 0.24f
                rectF.set(centerX - lineW / 2f - padX, markerTop, centerX + lineW / 2f + padX, markerBot)
                solidPaint.color = highlightColor
                canvas.save()
                val tilt = if (lineIdx % 2 == 0) -0.9f else 0.7f
                canvas.rotate(tilt, centerX, (markerTop + markerBot) / 2f)
                canvas.drawRoundRect(rectF, baseTextSize * 0.18f, baseTextSize * 0.18f, solidPaint)
                canvas.restore()
            }

            if ((sub.animation == SubtitleAnimation.WORD_HIGHLIGHT ||
                    sub.animation == SubtitleAnimation.BOUNCE_WORD ||
                    sub.animation == SubtitleAnimation.GLITCH_FLICKER ||
                    sub.preset == SubtitlePresetStyle.DOC_WORD_BOX ||
                    sub.preset == SubtitlePresetStyle.KINETIC_NEON ||
                    sub.preset == SubtitlePresetStyle.ROAST_CRIMSON ||
                    sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL ||
                    sub.preset == SubtitlePresetStyle.FACT_MINT_PILL ||
                    sub.preset == SubtitlePresetStyle.FACT_AMBER_PILL ||
                    sub.preset == SubtitlePresetStyle.POLITICS_WHITE_PILL ||
                    sub.preset == SubtitlePresetStyle.DEFENSE_TACTICAL_BAR ||
                    sub.preset == SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT ||
                    sub.preset == SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX) && activeWordIdx >= 0
            ) {
                // Draw word by word so active spoken word pops with highlight
                val spaceW = textPaint.measureText(" ")
                var cursorX = centerX - lineW / 2f
                textPaint.textAlign = Paint.Align.LEFT
                wordPairs.forEachIndexed { wIdx, (word, globalWordIdx) ->
                    val wWidth = textPaint.measureText(word)
                    val isHot = globalWordIdx == activeWordIdx
                    if (isHot && sub.preset != SubtitlePresetStyle.HIGHLIGHTER_PEN && sub.preset != SubtitlePresetStyle.CREAM_STORY_PILL && sub.preset != SubtitlePresetStyle.POLITICS_WHITE_PILL) {
                        rectF.set(
                            cursorX - baseTextSize * 0.18f,
                            baselineY - textPaint.textSize * 0.86f,
                            cursorX + wWidth + baseTextSize * 0.18f,
                            baselineY + textPaint.textSize * 0.24f
                        )
                        solidPaint.color = highlightColor
                        canvas.drawRoundRect(rectF, baseTextSize * 0.26f, baseTextSize * 0.26f, solidPaint)
                    }
                    val wordTextColor = when {
                        isHot && (sub.preset == SubtitlePresetStyle.CREAM_STORY_PILL || sub.preset == SubtitlePresetStyle.POLITICS_WHITE_PILL) ->
                            highlightColor
                        isHot && (sub.preset == SubtitlePresetStyle.FACT_MINT_PILL ||
                            sub.preset == SubtitlePresetStyle.FACT_AMBER_PILL ||
                            sub.preset == SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT ||
                            sub.preset == SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX) ->
                            Color.argb(alphaInt, 13, 17, 16)
                        isHot && (sub.preset == SubtitlePresetStyle.DOC_WORD_BOX || sub.preset == SubtitlePresetStyle.KINETIC_NEON) ->
                            Color.argb(alphaInt, 10, 13, 20)
                        isHot && sub.preset == SubtitlePresetStyle.ROAST_CRIMSON ->
                            Color.argb(alphaInt, 250, 204, 21)
                        isHot && sub.preset == SubtitlePresetStyle.HIGHLIGHTER_PEN ->
                            Color.argb(alphaInt, 250, 204, 21)
                        else -> textColor
                    }
                    drawStyledSubtitleRun(
                        canvas = canvas,
                        text = word,
                        x = cursorX,
                        y = baselineY,
                        preset = sub.preset,
                        textColor = wordTextColor,
                        strokeColor = strokeColor,
                        alphaInt = alphaInt,
                        fillShader = if (isHot) null else subTextGradientShader
                    )
                    cursorX += wWidth + (if (wIdx < wordPairs.lastIndex) spaceW else 0f)
                }
                textPaint.textAlign = Paint.Align.CENTER
            } else {
                textPaint.textAlign = Paint.Align.CENTER
                drawStyledSubtitleRun(
                    canvas = canvas,
                    text = lineText,
                    x = centerX,
                    y = baselineY,
                    preset = sub.preset,
                    textColor = textColor,
                    strokeColor = strokeColor,
                    alphaInt = alphaInt,
                    fillShader = subTextGradientShader
                )
            }
        }

        textPaint.shader = null
        canvas.restore()
    }

    private fun drawStyledSubtitleRun(
        canvas: Canvas,
        text: String,
        x: Float,
        y: Float,
        preset: SubtitlePresetStyle,
        textColor: Int,
        strokeColor: Int,
        alphaInt: Int,
        fillShader: Shader? = null
    ) {
        when (preset) {
            SubtitlePresetStyle.HEAVY,
            SubtitlePresetStyle.MINIMAL,
            SubtitlePresetStyle.RANDOM_SCALE,
            SubtitlePresetStyle.MEME_IMPACT,
            SubtitlePresetStyle.DOC_YELLOW_STROKE -> {
                val prevBold = textPaint.isFakeBoldText
                textPaint.isFakeBoldText = true
                textPaint.shader = null
                textPaint.style = Paint.Style.STROKE
                textPaint.strokeCap = Paint.Cap.ROUND
                textPaint.strokeJoin = Paint.Join.ROUND
                textPaint.strokeWidth = textPaint.textSize * when (preset) {
                    SubtitlePresetStyle.DOC_YELLOW_STROKE -> 0.22f
                    SubtitlePresetStyle.HEAVY, SubtitlePresetStyle.MEME_IMPACT -> 0.19f
                    else -> 0.11f
                }
                textPaint.color = strokeColor
                canvas.drawText(text, x, y, textPaint)
                textPaint.style = Paint.Style.FILL
                textPaint.shader = fillShader
                textPaint.color = textColor
                canvas.drawText(text, x, y, textPaint)
                textPaint.shader = null
                textPaint.isFakeBoldText = prevBold
            }
            SubtitlePresetStyle.CLASSIC_REVEAL -> {
                textPaint.shader = null
                textPaint.style = Paint.Style.FILL
                textPaint.color = Color.argb((alphaInt * 0.78f).toInt(), 0, 0, 0)
                canvas.drawText(text, x + 2.5f, y + 3f, textPaint)
                textPaint.shader = fillShader
                textPaint.color = textColor
                canvas.drawText(text, x, y, textPaint)
                textPaint.shader = null
            }
            SubtitlePresetStyle.HIGHLIGHTER_PEN,
            SubtitlePresetStyle.RANDOM_SCALE,
            SubtitlePresetStyle.CHAT_BUBBLES,
            SubtitlePresetStyle.GHOSTED,
            SubtitlePresetStyle.QUIET_HEADLINE,
            SubtitlePresetStyle.DOC_WORD_BOX,
            SubtitlePresetStyle.KINETIC_NEON,
            SubtitlePresetStyle.ROAST_CRIMSON -> {
                textPaint.shader = null
                textPaint.style = Paint.Style.FILL
                textPaint.color = Color.argb((alphaInt * 0.55f).toInt(), 0, 0, 0)
                canvas.drawText(text, x + 1.5f, y + 2f, textPaint)
                textPaint.shader = fillShader
                textPaint.color = textColor
                canvas.drawText(text, x, y, textPaint)
                textPaint.shader = null
            }
            SubtitlePresetStyle.CREAM_STORY_PILL,
            SubtitlePresetStyle.FACT_MINT_PILL,
            SubtitlePresetStyle.FACT_AMBER_PILL,
            SubtitlePresetStyle.POLITICS_WHITE_PILL,
            SubtitlePresetStyle.DEFENSE_TACTICAL_BAR,
            SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT,
            SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX -> {
                textPaint.style = Paint.Style.FILL
                textPaint.shader = fillShader
                textPaint.color = textColor
                canvas.drawText(text, x, y, textPaint)
                textPaint.shader = null
            }
        }
    }

    private fun buildSubtitleLines(
        originalText: String,
        shownWords: List<String>,
        lineMode: SubtitleLineMode,
        maxLineWidthPx: Float
    ): List<List<Pair<String, Int>>> {
        if (lineMode == SubtitleLineMode.MONOLINE) {
            // Single clean line (trim slightly if extremely long)
            val result = mutableListOf<Pair<String, Int>>()
            var running = ""
            shownWords.forEachIndexed { idx, w ->
                val candidate = if (running.isEmpty()) w else "$running $w"
                if (textPaint.measureText(candidate) <= maxLineWidthPx * 1.05f || result.isEmpty()) {
                    running = candidate
                    result.add(w to idx)
                }
            }
            return listOf(result)
        }

        // Preserve explicit SRT line breaks if ALL mode and <= 3 lines fit, otherwise smart wrap into 2-3 balanced lines
        if (lineMode == SubtitleLineMode.ALL && originalText.contains('\n')) {
            val rawLines = originalText.lines().map { it.trim() }.filter { it.isNotEmpty() }
            val out = mutableListOf<List<Pair<String, Int>>>()
            var globalIdx = 0
            for (ln in rawLines) {
                val words = ln.split(WHITESPACE_REGEX).filter { it.isNotEmpty() }
                val linePairs = mutableListOf<Pair<String, Int>>()
                for (w in words) {
                    if (globalIdx < shownWords.size) {
                        linePairs.add(shownWords[globalIdx] to globalIdx)
                        globalIdx++
                    }
                }
                if (linePairs.isNotEmpty()) out.add(linePairs)
            }
            if (out.isNotEmpty()) return out
        }

        val lines = mutableListOf<MutableList<Pair<String, Int>>>()
        var currentLine = mutableListOf<Pair<String, Int>>()
        var currentStr = ""
        shownWords.forEachIndexed { idx, word ->
            val candidate = if (currentStr.isEmpty()) word else "$currentStr $word"
            if (currentLine.isNotEmpty() && textPaint.measureText(candidate) > maxLineWidthPx * 0.88f) {
                lines.add(currentLine)
                currentLine = mutableListOf(word to idx)
                currentStr = word
            } else {
                currentLine.add(word to idx)
                currentStr = candidate
            }
        }
        if (currentLine.isNotEmpty()) lines.add(currentLine)
        return lines
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val origA = Color.alpha(argb)
        val combined = (origA * alpha) / 255
        return Color.argb(combined, Color.red(argb), Color.green(argb), Color.blue(argb))
    }

    private fun drawCustomAssetBitmap(
        canvas: Canvas,
        bitmap: Bitmap,
        centerX: Float,
        centerY: Float,
        sizePx: Float,
        timeMs: Long,
        motion: StickerMotion,
        alpha: Int,
        isPortrait: Boolean,
        accentColor: Int,
        drawStandaloneBacking: Boolean
    ) {
        val bw = bitmap.width
        val bh = bitmap.height
        if (bw <= 0 || bh <= 0 || sizePx <= 2f) return

        val t = (timeMs % 60_000L) / 1000f
        var offX = 0f
        var offY = 0f
        var scaleX = 1f
        var scaleY = 1f
        var rotDeg = 0f

        when (motion) {
            StickerMotion.FLOAT -> {
                offY = sin(t * 2.8f) * (sizePx * 0.05f)
                rotDeg = sin(t * 1.8f) * 2.2f
            }
            StickerMotion.BOUNCE -> {
                val b = abs(sin(t * 3.8f))
                offY = -b * (sizePx * 0.08f)
                val s = 1f + 0.045f * b
                scaleX = s
                scaleY = s
            }
            StickerMotion.PULSE -> {
                val s = 1f + 0.075f * sin(t * 4.4f)
                scaleX = s
                scaleY = s
            }
            StickerMotion.FLY_ACROSS -> {
                val enter = easeInOut((timeMs / 420f).coerceIn(0f, 1f))
                offX = (-0.36f * (1f - enter)) * sizePx
                offY = sin(t * 3.0f) * (sizePx * 0.03f)
            }
            StickerMotion.SHAKE -> {
                offX = sin(t * 22f) * (sizePx * 0.025f)
                offY = cos(t * 19f) * (sizePx * 0.02f)
                rotDeg = sin(t * 16f) * 2.8f
            }
            StickerMotion.POP_SPRING -> {
                val p = (timeMs / 360f).coerceIn(0f, 1f)
                val s = if (p < 1f) {
                    0.68f + 0.38f * sin(p * PI.toFloat() * 0.84f)
                } else {
                    1.0f + 0.03f * sin(t * 3.6f)
                }
                scaleX = s
                scaleY = s
            }
            StickerMotion.SPIN_ORBIT -> {
                offX = cos(t * 2.6f) * (sizePx * 0.03f)
                offY = sin(t * 2.6f) * (sizePx * 0.03f)
                rotDeg = sin(t * 2.0f) * 5.5f
            }
            StickerMotion.SWING_PENDULUM -> {
                rotDeg = sin(t * 3.6f) * 7.5f
                offX = sin(t * 3.6f) * (sizePx * 0.025f)
            }
            StickerMotion.ZOOM_SLAM -> {
                val p = (timeMs / 280f).coerceIn(0f, 1f)
                val s = if (p < 1f) 1.24f - 0.24f * easeInOut(p) else 1.0f + 0.025f * sin(t * 3.2f)
                scaleX = s
                scaleY = s
            }
            StickerMotion.HEARTBEAT_DOUBLE -> {
                val beat = (t * 1.35f) % 1f
                val bump = when {
                    beat < 0.14f -> sin((beat / 0.14f) * PI.toFloat()) * 0.11f
                    beat in 0.20f..0.34f -> sin(((beat - 0.20f) / 0.14f) * PI.toFloat()) * 0.075f
                    else -> 0f
                }
                scaleX = 1f + bump
                scaleY = 1f + bump
            }
            else -> {
                val enter = easeInOut((timeMs / 360f).coerceIn(0f, 1f))
                offY = (1f - enter) * (sizePx * 0.16f) + sin(t * 2.6f) * (sizePx * 0.03f)
                val s = 0.94f + 0.06f * enter
                scaleX = s
                scaleY = s
            }
        }

        val clampedAlpha = alpha.coerceIn(0, 255)
        canvas.save()
        canvas.translate(centerX + offX, centerY + offY)
        canvas.rotate(rotDeg)
        canvas.scale(scaleX, scaleY)

        if (isPortrait) {
            val frameW = sizePx * 0.92f
            val frameH = sizePx * 1.06f
            val radius = (frameW * 0.14f).coerceIn(8f, 34f)
            rectF.set(-frameW / 2f, -frameH / 2f, frameW / 2f, frameH / 2f)

            solidPaint.color = applyAlpha(Color.argb(190, 12, 18, 30), clampedAlpha)
            canvas.drawRoundRect(rectF, radius, radius, solidPaint)

            // Face-safe center crop (biased slightly toward top so heads are preserved)
            val srcAspect = bw.toFloat() / bh.toFloat()
            val dstAspect = frameW / frameH
            if (srcAspect > dstAspect) {
                val cropW = (bh * dstAspect).toInt().coerceIn(1, bw)
                val left = (bw - cropW) / 2
                srcRect.set(left, 0, left + cropW, bh)
            } else {
                val cropH = (bw / dstAspect).toInt().coerceIn(1, bh)
                val top = ((bh - cropH) * 0.22f).toInt().coerceIn(0, (bh - cropH).coerceAtLeast(0))
                srcRect.set(0, top, bw, top + cropH)
            }

            canvas.save()
            clipPath.reset()
            clipPath.addRoundRect(rectF, radius, radius, Path.Direction.CW)
            canvas.clipPath(clipPath)
            bitmapPaint.alpha = clampedAlpha
            bitmapPaint.colorFilter = null
            canvas.drawBitmap(bitmap, srcRect, rectF, bitmapPaint)
            canvas.restore()

            strokePaint.color = applyAlpha(accentColor, clampedAlpha)
            strokePaint.strokeWidth = (sizePx * 0.032f).coerceIn(2.2f, 7f)
            canvas.drawRoundRect(rectF, radius, radius, strokePaint)
        } else {
            // Logo / badge: aspect-ratio-preserving fitCenter, keeping PNG transparency intact
            if (drawStandaloneBacking) {
                val plateR = sizePx * 0.56f
                rectF.set(-plateR, -plateR, plateR, plateR)
                solidPaint.color = applyAlpha(Color.argb(165, 11, 16, 26), clampedAlpha)
                val cr = (sizePx * 0.18f).coerceIn(10f, 36f)
                canvas.drawRoundRect(rectF, cr, cr, solidPaint)
                strokePaint.color = applyAlpha(accentColor, (clampedAlpha * 0.85f).toInt())
                strokePaint.strokeWidth = (sizePx * 0.028f).coerceIn(1.8f, 6f)
                canvas.drawRoundRect(rectF, cr, cr, strokePaint)
            }

            val maxBox = if (drawStandaloneBacking) sizePx * 0.92f else sizePx * 1.0f
            val scale = minOf(maxBox / bw.toFloat(), maxBox / bh.toFloat())
            val drawW = bw * scale
            val drawH = bh * scale
            srcRect.set(0, 0, bw, bh)
            rectF.set(-drawW / 2f, -drawH / 2f, drawW / 2f, drawH / 2f)
            bitmapPaint.alpha = clampedAlpha
            bitmapPaint.colorFilter = null
            canvas.drawBitmap(bitmap, srcRect, rectF, bitmapPaint)
        }

        bitmapPaint.alpha = 255
        canvas.restore()
    }

    private fun easeInOut(t: Float): Float {
        val x = t.coerceIn(0f, 1f)
        return x * x * (3f - 2f * x)
    }
}
