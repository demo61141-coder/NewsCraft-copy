package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.text.TextPaint
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.vector.PathParser
import com.example.model.AnimatedStickerKind
import java.util.concurrent.ConcurrentHashMap
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToLong
import kotlin.math.sin

/**
 * Pure offline Scalable SVG Path Renderer (`SVG_*` primitives).
 * Parses genuine SVG `d="..."` path strings once via Compose `PathParser` and caches
 * immutable template `Path` objects, transforming cleanly into `(cx=0, cy=0, r)` per frame.
 */
object SvgVectorSceneRenderer {

    private val cachedSvgPaths = ConcurrentHashMap<String, Path>(128)
    private val scratchPath = object : ThreadLocal<Path>() {
        override fun initialValue(): Path = Path()
    }
    private val scratchMatrix = object : ThreadLocal<Matrix>() {
        override fun initialValue(): Matrix = Matrix()
    }
    private val scratchRect = object : ThreadLocal<RectF>() {
        override fun initialValue(): RectF = RectF()
    }

    private val fillPaint by lazy {
        Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    }
    private val strokePaint by lazy {
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
    }
    private val textPaint by lazy {
        TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            textAlign = Paint.Align.CENTER
        }
    }

    private val digitOnlyPattern = Regex("""[\d০-৯]+(?:[.,][\d০-৯]+)?""")

    fun containsAnyDigit(text: String): Boolean {
        for (i in text.indices) {
            val c = text[i]
            if (c in '0'..'9' || c in '০'..'৯') return true
        }
        return false
    }

    /**
     * Animates the leading integer/formatted number inside a callout metric (e.g. "১০০ জন" or "১,০২৩")
     * smoothly during the first 360ms of the beat, then locks onto the exact string.
     */
    fun animateMetricCounterText(rawMetric: String, localMs: Long): String {
        if (rawMetric.isBlank() || localMs >= 360L) return rawMetric
        val match = digitOnlyPattern.find(rawMetric) ?: return rawMetric
        val token = match.value
        if ('.' in token) return rawMetric

        val usesBengaliDigits = token.any { it in '০'..'৯' }
        val hasComma = ',' in token
        val asciiDigits = buildString(token.length) {
            for (c in token) {
                when (c) {
                    in '০'..'৯' -> append(('0'.code + (c.code - '০'.code)).toChar())
                    in '0'..'9' -> append(c)
                }
            }
        }
        val target = asciiDigits.toLongOrNull() ?: return rawMetric
        if (target <= 1L || target in 1900L..2100L) return rawMetric

        val p = (localMs.coerceAtLeast(0L) / 360f).coerceIn(0f, 1f)
        val eased = 1f - (1f - p) * (1f - p)
        val current = (target * eased).roundToLong().coerceIn(0L, target)
        val formatted = if (hasComma) {
            val base = current.toString()
            val sb = StringBuilder()
            var count = 0
            for (i in base.length - 1 downTo 0) {
                sb.append(base[i])
                count++
                if (count % 3 == 0 && i != 0) sb.append(',')
            }
            sb.reverse().toString()
        } else {
            current.toString()
        }
        val finalDigits = if (usesBengaliDigits) toBengaliDigits(formatted) else formatted
        return rawMetric.replaceRange(match.range, finalDigits)
    }

    fun toBengaliDigits(input: String): String {
        val sb = StringBuilder(input.length)
        for (c in input) {
            if (c in '0'..'9') {
                sb.append(('০'.code + (c.code - '0'.code)).toChar())
            } else {
                sb.append(c)
            }
        }
        return sb.toString()
    }

    private fun getSvgPath(d: String): Path {
        return cachedSvgPaths.getOrPut(d) {
            runCatching {
                PathParser().parsePathString(d).toPath().asAndroidPath()
            }.getOrElse { Path() }
        }
    }

    private fun drawSvgLayer(
        c: Canvas,
        d: String,
        r: Float,
        fillColor: Int,
        strokeColor: Int = Color.TRANSPARENT,
        strokeWidthPx: Float = 0f,
        dx: Float = 0f,
        dy: Float = 0f,
        scaleFactor: Float = 1f
    ) {
        val base = getSvgPath(d)
        val dst = scratchPath.get() ?: Path()
        val m = scratchMatrix.get() ?: Matrix()
        m.reset()
        val viewportScale = (r * 1.88f * scaleFactor) / 100f
        m.postTranslate(-50f, -50f)
        m.postScale(viewportScale, viewportScale)
        if (dx != 0f || dy != 0f) m.postTranslate(dx, dy)
        dst.reset()
        base.transform(m, dst)

        if (fillColor != Color.TRANSPARENT) {
            fillPaint.color = fillColor
            c.drawPath(dst, fillPaint)
        }
        if (strokeColor != Color.TRANSPARENT && strokeWidthPx > 0f) {
            strokePaint.color = strokeColor
            strokePaint.strokeWidth = strokeWidthPx
            c.drawPath(dst, strokePaint)
        }
    }

    // Verified 100x100 SVG path definitions
    private const val SVG_SHIELD_D =
        "M50 8 L86 22 L86 50 C86 73 68 88 50 94 C32 88 14 73 14 50 L14 22 Z"
    private const val SVG_SHIELD_INNER_D =
        "M50 18 L76 28 L76 50 C76 67 62 79 50 84 C38 79 24 67 24 50 L24 28 Z"
    private const val SVG_GLOBE_CONTINENT_A =
        "M26 32 C34 26 44 29 47 38 C50 47 42 56 36 62 C30 68 25 56 22 46 C20 39 22 35 26 32 Z"
    private const val SVG_GLOBE_CONTINENT_B =
        "M56 27 C66 25 76 33 77 44 C78 56 69 72 60 72 C55 72 52 60 55 50 C58 40 50 29 56 27 Z"
    private const val SVG_MAP_PIN_D =
        "M50 12 C62 12 72 22 72 34 C72 50 50 74 50 74 C50 74 28 50 28 34 C28 22 38 12 50 12 Z"
    private const val SVG_FIGHTER_BODY_D =
        "M50 8 L58 32 L90 54 L90 64 L58 54 L56 76 L70 86 L70 92 L50 86 L30 92 L30 86 L44 76 L42 54 L10 64 L10 54 L42 32 Z"
    private const val SVG_COCKPIT_D =
        "M50 20 C54 24 55 34 50 38 C45 34 46 24 50 20 Z"
    private const val SVG_TROPHY_CUP_D =
        "M30 20 L70 20 L66 48 C64 59 56 65 50 66 C44 65 36 59 34 48 Z"
    private const val SVG_TROPHY_BASE_D =
        "M45 65 L55 65 L55 76 L68 78 L70 88 L30 88 L32 78 L45 76 Z"
    private const val SVG_BASKETBALL_STRIPE_D =
        "M26 50 C38 40 62 40 74 50 M26 50 C38 60 62 60 74 50 M50 26 L50 74"
    private const val SVG_CAPITOL_DOME_D =
        "M24 46 C24 28 36 18 50 18 C64 18 76 28 76 46 Z"
    private const val SVG_CAPITOL_BASE_D =
        "M14 48 L86 48 L86 55 L82 55 L82 82 L90 82 L90 90 L10 90 L10 82 L18 82 L18 55 L14 55 Z"
    private const val SVG_CHART_AREA_D =
        "M14 78 L14 60 L34 46 L52 54 L78 24 L86 24 L86 78 Z"
    private const val SVG_CHART_LINE_D =
        "M14 60 L34 46 L52 54 L78 24 L86 24"
    private const val SVG_PERSON_HEAD_D =
        "M50 18 C57 18 62 23 62 30 C62 37 57 42 50 42 C43 42 38 37 38 30 C38 23 43 18 50 18 Z"
    private const val SVG_PERSON_TORSO_D =
        "M24 84 C24 62 35 48 50 48 C65 48 76 62 76 84 Z"
    private const val SVG_MIC_BODY_D =
        "M38 16 C38 9 62 9 62 16 L62 48 C62 56 38 56 38 48 Z"
    private const val SVG_MIC_CRADLE_D =
        "M28 42 C28 60 72 60 72 42 M50 58 L50 82 M34 82 L66 82"
    private const val SVG_MED_CROSS_D =
        "M42 26 L58 26 L58 42 L74 42 L74 58 L58 58 L58 74 L42 74 L42 58 L26 58 L26 42 L42 42 Z"
    private const val SVG_AI_HEX_D =
        "M50 14 L81 32 L81 68 L50 86 L19 68 L19 32 Z"
    private const val SVG_FACTORY_ROOF_D =
        "M14 86 L14 44 L36 30 L36 44 L58 30 L58 44 L86 44 L86 86 Z"
    private const val SVG_CHIMNEY_D =
        "M68 16 L80 16 L80 46 L68 46 Z"
    private const val SVG_BOOK_LEFT_D =
        "M12 24 C26 20 40 23 49 30 L49 82 C38 75 26 73 12 77 Z"
    private const val SVG_BOOK_RIGHT_D =
        "M88 24 C74 20 60 23 51 30 L51 82 C62 75 74 73 88 77 Z"
    private const val SVG_CARGO_SHIP_HULL_D =
        "M10 60 L90 60 L78 82 L22 82 Z"
    private const val SVG_SHIP_CABIN_D =
        "M24 38 L52 38 L52 60 L24 60 Z"
    private const val SVG_LEAF_D =
        "M22 76 C22 44 44 18 82 18 C82 56 58 78 22 76 Z"
    private const val SVG_FLAME_CANDLE_D =
        "M50 14 C58 24 60 33 50 38 C40 33 42 24 50 14 Z"
    private const val SVG_RIBBON_BOW_D =
        "M28 76 L50 64 L72 76 L64 88 L50 80 L36 88 Z"

    fun drawSvgSceneShape(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        val ink = Color.argb(alpha, 12, 19, 32)
        val white = Color.argb(alpha, 248, 250, 252)
        val strokeW = (r * 0.045f).coerceAtLeast(2.2f)
        val localMs = (t * 1000f).toLong()

        when (kind) {
            AnimatedStickerKind.SVG_GLOBE_GEO -> {
                fillPaint.color = Color.argb(alpha, 14, 116, 144)
                c.drawCircle(0f, 0f, r * 0.78f, fillPaint)
                drawSvgLayer(c, SVG_GLOBE_CONTINENT_A, r, Color.argb(alpha, 16, 185, 129), ink, strokeW * 0.7f)
                drawSvgLayer(c, SVG_GLOBE_CONTINENT_B, r, Color.argb(alpha, 52, 211, 153), ink, strokeW * 0.7f)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW
                c.drawCircle(0f, 0f, r * 0.78f, strokePaint)
                val pulse = 0.85f + 0.15f * abs(sin(t * 4.5f))
                drawSvgLayer(
                    c, SVG_MAP_PIN_D, r,
                    Color.argb(alpha, 239, 68, 68), ink, strokeW * 0.8f,
                    dy = -r * 0.14f, scaleFactor = 0.48f * pulse
                )
                fillPaint.color = white
                c.drawCircle(0f, -r * 0.28f, r * 0.08f, fillPaint)
            }

            AnimatedStickerKind.SVG_FIGHTER_AIRSPACE -> {
                val sweep = (t * 85f) % 360f
                strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 34, 211, 238)
                strokePaint.strokeWidth = strokeW * 0.75f
                c.drawCircle(0f, 0f, r * 0.82f, strokePaint)
                c.drawCircle(0f, 0f, r * 0.48f, strokePaint)
                val rad = Math.toRadians(sweep.toDouble())
                c.drawLine(0f, 0f, (cos(rad) * r * 0.82f).toFloat(), (sin(rad) * r * 0.82f).toFloat(), strokePaint)

                val bob = sin(t * 5f) * r * 0.06f
                c.save()
                c.rotate(-22f)
                drawSvgLayer(
                    c, SVG_FIGHTER_BODY_D, r,
                    Color.argb(alpha, 226, 232, 240), ink, strokeW,
                    dy = bob, scaleFactor = 0.82f
                )
                drawSvgLayer(
                    c, SVG_COCKPIT_D, r,
                    Color.argb(alpha, 14, 165, 233), ink, strokeW * 0.6f,
                    dy = bob, scaleFactor = 0.82f
                )
                c.restore()
            }

            AnimatedStickerKind.SVG_ATHLETE_SPORTS -> {
                val hop = -abs(sin(t * 4.2f)) * r * 0.08f
                drawSvgLayer(c, SVG_TROPHY_CUP_D, r, Color.argb(alpha, 250, 204, 21), ink, strokeW, dy = hop)
                drawSvgLayer(c, SVG_TROPHY_BASE_D, r, Color.argb(alpha, 217, 119, 6), ink, strokeW, dy = hop)
                // Basketball emblem in front right
                val bx = r * 0.44f
                val by = r * 0.36f
                fillPaint.color = Color.argb(alpha, 249, 115, 22)
                c.drawCircle(bx, by, r * 0.28f, fillPaint)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW * 0.75f
                c.drawCircle(bx, by, r * 0.28f, strokePaint)
                drawSvgLayer(c, SVG_BASKETBALL_STRIPE_D, r, Color.TRANSPARENT, ink, strokeW * 0.6f, dx = bx, dy = by, scaleFactor = 0.56f)
            }

            AnimatedStickerKind.SVG_PARLIAMENT_CIVIC -> {
                drawSvgLayer(c, SVG_CAPITOL_DOME_D, r, Color.argb(alpha, 56, 189, 248), ink, strokeW)
                drawSvgLayer(c, SVG_CAPITOL_BASE_D, r, Color.argb(alpha, 241, 245, 249), ink, strokeW)
                // Crisp columns
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW * 0.85f
                for (i in -2..2) {
                    val px = i * r * 0.22f
                    c.drawLine(px, r * 0.06f, px, r * 0.54f, strokePaint)
                }
            }

            AnimatedStickerKind.SVG_FINANCE_CHART -> {
                // Soft grid frame
                strokePaint.color = Color.argb((alpha * 0.30f).toInt(), 148, 163, 184)
                strokePaint.strokeWidth = strokeW * 0.5f
                c.drawLine(-r * 0.74f, -r * 0.35f, r * 0.74f, -r * 0.35f, strokePaint)
                c.drawLine(-r * 0.74f, r * 0.05f, r * 0.74f, r * 0.05f, strokePaint)
                drawSvgLayer(c, SVG_CHART_AREA_D, r, Color.argb((alpha * 0.42f).toInt(), 16, 185, 129))
                drawSvgLayer(c, SVG_CHART_LINE_D, r, Color.TRANSPARENT, Color.argb(alpha, 52, 211, 153), strokeW * 1.4f)
                val pulse = 0.9f + 0.16f * abs(sin(t * 5f))
                fillPaint.color = Color.argb(alpha, 250, 204, 21)
                c.drawCircle(r * 0.52f, -r * 0.46f, r * 0.12f * pulse, fillPaint)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW * 0.7f
                c.drawCircle(r * 0.52f, -r * 0.46f, r * 0.12f * pulse, strokePaint)
            }

            AnimatedStickerKind.SVG_PEOPLE_CROWD -> {
                val offsets = floatArrayOf(-0.42f, 0.42f, 0f)
                val colors = intArrayOf(
                    Color.argb(alpha, 56, 189, 248),
                    Color.argb(alpha, 245, 158, 11),
                    Color.argb(alpha, 16, 185, 129)
                )
                offsets.forEachIndexed { idx, ox ->
                    val scale = if (idx == 2) 0.78f else 0.60f
                    val bob = sin(t * 4f + idx) * r * 0.04f
                    drawSvgLayer(c, SVG_PERSON_HEAD_D, r, Color.argb(alpha, 253, 186, 116), ink, strokeW * 0.7f, dx = ox * r, dy = bob, scaleFactor = scale)
                    drawSvgLayer(c, SVG_PERSON_TORSO_D, r, colors[idx], ink, strokeW * 0.7f, dx = ox * r, dy = bob, scaleFactor = scale)
                }
            }

            AnimatedStickerKind.SVG_NEWS_MIC_PRESS -> {
                val pulse = 0.7f + 0.3f * abs(sin(t * 7f))
                strokePaint.color = Color.argb((alpha * 0.45f * pulse).toInt(), 239, 68, 68)
                strokePaint.strokeWidth = strokeW * 0.9f
                c.drawCircle(0f, -r * 0.25f, r * (0.56f + 0.14f * pulse), strokePaint)
                drawSvgLayer(c, SVG_MIC_BODY_D, r, Color.argb(alpha, 226, 232, 240), ink, strokeW)
                drawSvgLayer(c, SVG_MIC_CRADLE_D, r, Color.TRANSPARENT, Color.argb(alpha, 6, 182, 212), strokeW * 1.1f)
            }

            AnimatedStickerKind.SVG_CRISIS_SHIELD -> {
                drawSvgLayer(c, SVG_SHIELD_D, r, Color.argb(alpha, 220, 38, 38), ink, strokeW)
                drawSvgLayer(c, SVG_SHIELD_INNER_D, r, Color.argb(alpha, 30, 41, 59), Color.argb(alpha, 250, 204, 21), strokeW * 0.8f)
                // Crisp warning exclamation
                fillPaint.color = Color.argb(alpha, 250, 204, 21)
                val rect = scratchRect.get() ?: RectF()
                rect.set(-r * 0.08f, -r * 0.32f, r * 0.08f, r * 0.14f)
                c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fillPaint)
                c.drawCircle(0f, r * 0.32f, r * 0.09f, fillPaint)
            }

            AnimatedStickerKind.SVG_MEDICAL_AID -> {
                val beat = 0.94f + 0.09f * abs(sin(t * 5f))
                fillPaint.color = white
                val rect = scratchRect.get() ?: RectF()
                rect.set(-r * 0.72f * beat, -r * 0.72f * beat, r * 0.72f * beat, r * 0.72f * beat)
                c.drawRoundRect(rect, r * 0.22f, r * 0.22f, fillPaint)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW
                c.drawRoundRect(rect, r * 0.22f, r * 0.22f, strokePaint)
                drawSvgLayer(c, SVG_MED_CROSS_D, r, Color.argb(alpha, 225, 29, 72), ink, strokeW * 0.7f, scaleFactor = beat)
            }

            AnimatedStickerKind.SVG_AI_BRAIN_NET -> {
                c.save()
                c.rotate(sin(t * 1.4f) * 8f)
                drawSvgLayer(c, SVG_AI_HEX_D, r, Color.argb(alpha, 15, 23, 42), Color.argb(alpha, 6, 182, 212), strokeW * 1.25f)
                c.restore()
                val coreR = r * (0.24f + 0.06f * sin(t * 6f))
                fillPaint.color = Color.argb(alpha, 56, 189, 248)
                c.drawCircle(0f, 0f, coreR, fillPaint)
                strokePaint.color = Color.argb(alpha, 167, 243, 208)
                strokePaint.strokeWidth = strokeW * 0.65f
                for (i in 0 until 6) {
                    val ang = (i * 60.0 + t * 28.0) * PI / 180.0
                    val nx = (cos(ang) * r * 0.56f).toFloat()
                    val ny = (sin(ang) * r * 0.56f).toFloat()
                    c.drawLine(0f, 0f, nx, ny, strokePaint)
                    fillPaint.color = Color.argb(alpha, 250, 204, 21)
                    c.drawCircle(nx, ny, r * 0.08f, fillPaint)
                }
            }

            AnimatedStickerKind.SVG_FACTORY_POWER -> {
                drawSvgLayer(c, SVG_CHIMNEY_D, r, Color.argb(alpha, 100, 116, 139), ink, strokeW * 0.8f)
                drawSvgLayer(c, SVG_FACTORY_ROOF_D, r, Color.argb(alpha, 245, 158, 11), ink, strokeW)
                // Animated smoke puffs
                for (p in 0..2) {
                    val phase = ((t * 0.7f + p * 0.33f) % 1f)
                    val sx = r * (0.44f + phase * 0.16f)
                    val sy = -r * (0.68f + phase * 0.25f)
                    fillPaint.color = Color.argb((alpha * (1f - phase) * 0.75f).toInt(), 226, 232, 240)
                    c.drawCircle(sx, sy, r * (0.09f + phase * 0.09f), fillPaint)
                }
            }

            AnimatedStickerKind.SVG_EDUCATION_BOOK -> {
                drawSvgLayer(c, SVG_BOOK_LEFT_D, r, Color.argb(alpha, 248, 250, 252), ink, strokeW)
                drawSvgLayer(c, SVG_BOOK_RIGHT_D, r, Color.argb(alpha, 224, 242, 254), ink, strokeW)
                strokePaint.color = Color.argb(alpha, 37, 99, 235)
                strokePaint.strokeWidth = strokeW * 0.7f
                c.drawLine(-r * 0.56f, -r * 0.12f, -r * 0.16f, -r * 0.06f, strokePaint)
                c.drawLine(-r * 0.56f, r * 0.10f, -r * 0.16f, r * 0.16f, strokePaint)
                c.drawLine(r * 0.16f, -r * 0.06f, r * 0.56f, -r * 0.12f, strokePaint)
                c.drawLine(r * 0.16f, r * 0.16f, r * 0.56f, r * 0.10f, strokePaint)
            }

            AnimatedStickerKind.SVG_CARGO_TRANSIT -> {
                val bob = sin(t * 3.2f) * r * 0.04f
                drawSvgLayer(c, SVG_SHIP_CABIN_D, r, Color.argb(alpha, 248, 250, 252), ink, strokeW, dy = bob)
                drawSvgLayer(c, SVG_CARGO_SHIP_HULL_D, r, Color.argb(alpha, 37, 99, 235), ink, strokeW, dy = bob)
                // Cargo containers
                fillPaint.color = Color.argb(alpha, 239, 68, 68)
                c.drawRect(r * 0.06f, -r * 0.02f + bob, r * 0.42f, r * 0.18f + bob, fillPaint)
                fillPaint.color = Color.argb(alpha, 16, 185, 129)
                c.drawRect(r * 0.06f, -r * 0.24f + bob, r * 0.42f, -r * 0.04f + bob, fillPaint)
                strokePaint.color = Color.argb(alpha, 56, 189, 248)
                strokePaint.strokeWidth = strokeW * 0.9f
                c.drawLine(-r * 0.85f, r * 0.72f, r * 0.85f, r * 0.72f, strokePaint)
            }

            AnimatedStickerKind.SVG_CLIMATE_NATURE -> {
                fillPaint.color = Color.argb(alpha, 14, 165, 233)
                c.drawCircle(0f, 0f, r * 0.74f, fillPaint)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW
                c.drawCircle(0f, 0f, r * 0.74f, strokePaint)
                val sway = sin(t * 3f) * r * 0.04f
                drawSvgLayer(c, SVG_LEAF_D, r, Color.argb(alpha, 34, 197, 94), ink, strokeW * 0.9f, dx = sway, scaleFactor = 0.78f)
            }

            AnimatedStickerKind.SVG_TIMELINE_CLOCK -> {
                fillPaint.color = white
                c.drawCircle(0f, 0f, r * 0.74f, fillPaint)
                strokePaint.color = Color.argb(alpha, 245, 158, 11)
                strokePaint.strokeWidth = strokeW * 1.4f
                c.drawCircle(0f, 0f, r * 0.74f, strokePaint)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW
                c.drawCircle(0f, 0f, r * 0.74f, strokePaint)
                val secAng = (t * 60.0) * PI / 180.0
                c.drawLine(0f, 0f, 0f, -r * 0.44f, strokePaint)
                strokePaint.color = Color.argb(alpha, 225, 29, 72)
                c.drawLine(0f, 0f, (cos(secAng) * r * 0.54f).toFloat(), (sin(secAng) * r * 0.54f).toFloat(), strokePaint)
                fillPaint.color = ink
                c.drawCircle(0f, 0f, r * 0.09f, fillPaint)
            }

            AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE -> {
                val glow = 0.72f + 0.28f * abs(sin(t * 5.2f))
                fillPaint.color = Color.argb((alpha * 0.30f * glow).toInt(), 250, 204, 21)
                c.drawCircle(0f, -r * 0.42f, r * 0.46f, fillPaint)
                // Candle pillar
                val rect = scratchRect.get() ?: RectF()
                rect.set(-r * 0.22f, -r * 0.16f, r * 0.22f, r * 0.52f)
                fillPaint.color = Color.argb(alpha, 254, 243, 199)
                c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fillPaint)
                strokePaint.color = ink
                strokePaint.strokeWidth = strokeW
                c.drawRoundRect(rect, r * 0.08f, r * 0.08f, strokePaint)
                drawSvgLayer(c, SVG_FLAME_CANDLE_D, r, Color.argb(alpha, 250, 204, 21), Color.argb(alpha, 239, 68, 68), strokeW * 0.7f, scaleFactor = 0.85f)
                drawSvgLayer(c, SVG_RIBBON_BOW_D, r, Color.argb(alpha, 245, 158, 11), ink, strokeW * 0.8f)
            }

            else -> return false
        }

        // Exact Script Number Callout Badge inside the SVG vector composition whenever labelText contains digits!
        if (labelText.isNotBlank() && containsAnyDigit(labelText)) {
            val displayNum = animateMetricCounterText(labelText.trim(), localMs)
            textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = (r * 0.32f).coerceIn(14f, 44f)
            val maxW = r * 1.90f
            val m = textPaint.measureText(displayNum)
            if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
            val padH = textPaint.textSize * 0.56f
            val padV = textPaint.textSize * 0.26f
            val pillW = textPaint.measureText(displayNum) + padH * 2f
            val pillH = textPaint.textSize + padV * 2f
            val pillCy = r * 0.86f
            val rect = scratchRect.get() ?: RectF()
            rect.set(-pillW * 0.5f, pillCy - pillH * 0.5f, pillW * 0.5f, pillCy + pillH * 0.5f)
            fillPaint.color = Color.argb((alpha * 0.94f).toInt(), 15, 23, 42)
            c.drawRoundRect(rect, pillH * 0.5f, pillH * 0.5f, fillPaint)
            strokePaint.color = Color.argb(alpha, 250, 204, 21)
            strokePaint.strokeWidth = (r * 0.036f).coerceAtLeast(1.8f)
            c.drawRoundRect(rect, pillH * 0.5f, pillH * 0.5f, strokePaint)
            textPaint.color = Color.argb(alpha, 250, 204, 21)
            c.drawText(displayNum, 0f, pillCy + textPaint.textSize * 0.34f, textPaint)
        }
        return true
    }
}
