package com.example.engine

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RadialGradient
import android.graphics.Rect
import android.graphics.Shader
import android.graphics.SweepGradient
import android.os.Build
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LayerBlurMode
import com.example.model.PathAnchorPoint
import com.example.model.VectorMorphShape
import com.example.model.VectorPathPreset
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

data class PathSample(
    val xNorm: Float,
    val yNorm: Float,
    val angleDeg: Float,
    val hasPath: Boolean
)

/**
 * Pure Kotlin + Android Canvas Vector Motion, Pen Curve, Shape Morphing,
 * Animated Multi-Stop Gradients, Fast Offscreen Blur, and Blend Mode Engine.
 */
object VectorMotionEngine {

    private const val CONTOUR_POINTS = 24
    private val contourCache = HashMap<VectorMorphShape, List<Pair<Float, Float>>>(16)
    private val shaderMatrix = Matrix()

    fun shapeContour24(shape: VectorMorphShape): List<Pair<Float, Float>> {
        contourCache[shape]?.let { return it }
        val pts = when (shape) {
            VectorMorphShape.CIRCLE -> List(CONTOUR_POINTS) { i ->
                val a = (i.toFloat() / CONTOUR_POINTS) * (2f * PI.toFloat()) - (PI.toFloat() / 2f)
                cos(a) * 0.88f to sin(a) * 0.88f
            }
            VectorMorphShape.STAR -> {
                val verts = (0 until 10).map { i ->
                    val a = (i.toFloat() / 10f) * (2f * PI.toFloat()) - (PI.toFloat() / 2f)
                    val rad = if (i % 2 == 0) 0.96f else 0.42f
                    cos(a) * rad to sin(a) * rad
                }
                resamplePolygon24(verts)
            }
            VectorMorphShape.SHIELD -> resamplePolygon24(
                listOf(
                    0f to -0.94f,
                    0.76f to -0.64f,
                    0.72f to 0.08f,
                    0.46f to 0.58f,
                    0f to 0.96f,
                    -0.46f to 0.58f,
                    -0.72f to 0.08f,
                    -0.76f to -0.64f
                )
            )
            VectorMorphShape.CRESCENT -> {
                // Closed 24-pt crescent: 12 outer arc + 12 inner arc back
                val out = ArrayList<Pair<Float, Float>>(CONTOUR_POINTS)
                for (i in 0 until 12) {
                    val f = i / 11f
                    val a = (-0.78f + 1.56f * f) * PI.toFloat()
                    out.add(cos(a) * 0.88f - 0.08f to sin(a) * 0.88f)
                }
                for (i in 11 downTo 0) {
                    val f = i / 11f
                    val a = (-0.65f + 1.30f * f) * PI.toFloat()
                    out.add(cos(a) * 0.56f + 0.24f to sin(a) * 0.68f)
                }
                out
            }
            VectorMorphShape.ARROW_RIGHT -> resamplePolygon24(
                listOf(
                    -0.88f to -0.34f,
                    0.08f to -0.34f,
                    0.08f to -0.78f,
                    0.94f to 0f,
                    0.08f to 0.78f,
                    0.08f to 0.34f,
                    -0.88f to 0.34f
                )
            )
            VectorMorphShape.DIAMOND -> resamplePolygon24(
                listOf(
                    0f to -0.96f,
                    0.82f to 0f,
                    0f to 0.96f,
                    -0.82f to 0f
                )
            )
            VectorMorphShape.HEART -> List(CONTOUR_POINTS) { i ->
                val t = (i.toFloat() / CONTOUR_POINTS) * (2f * PI.toFloat())
                val hx = 16f * sin(t) * sin(t) * sin(t)
                val hy = -(13f * cos(t) - 5f * cos(2f * t) - 2f * cos(3f * t) - cos(4f * t))
                (hx / 18f).coerceIn(-0.98f, 0.98f) to (hy / 18f).coerceIn(-0.98f, 0.98f)
            }
            VectorMorphShape.HEXAGON -> resamplePolygon24(
                (0 until 6).map { i ->
                    val a = (i.toFloat() / 6f) * (2f * PI.toFloat()) - (PI.toFloat() / 2f)
                    cos(a) * 0.90f to sin(a) * 0.90f
                }
            )
            VectorMorphShape.SPEECH_BUBBLE -> resamplePolygon24(
                listOf(
                    -0.78f to -0.68f,
                    0.78f to -0.68f,
                    0.88f to -0.45f,
                    0.88f to 0.25f,
                    0.74f to 0.44f,
                    -0.12f to 0.44f,
                    -0.52f to 0.88f,
                    -0.44f to 0.44f,
                    -0.78f to 0.44f,
                    -0.88f to 0.25f,
                    -0.88f to -0.45f
                )
            )
            VectorMorphShape.WAVE_BLOB -> List(CONTOUR_POINTS) { i ->
                val a = (i.toFloat() / CONTOUR_POINTS) * (2f * PI.toFloat()) - (PI.toFloat() / 2f)
                val r = 0.78f + 0.16f * sin(a * 3f) + 0.08f * cos(a * 5f)
                cos(a) * r to sin(a) * r
            }
        }
        contourCache[shape] = pts
        return pts
    }

    private fun resamplePolygon24(vertices: List<Pair<Float, Float>>): List<Pair<Float, Float>> {
        if (vertices.size < 3) return List(CONTOUR_POINTS) { 0f to 0f }
        val segLengths = FloatArray(vertices.size)
        var perimeter = 0f
        for (i in vertices.indices) {
            val a = vertices[i]
            val b = vertices[(i + 1) % vertices.size]
            val len = hypot(b.first - a.first, b.second - a.second).coerceAtLeast(1e-4f)
            segLengths[i] = len
            perimeter += len
        }
        val out = ArrayList<Pair<Float, Float>>(CONTOUR_POINTS)
        for (k in 0 until CONTOUR_POINTS) {
            val targetDist = (k.toFloat() / CONTOUR_POINTS) * perimeter
            var accum = 0f
            var px = vertices[0].first
            var py = vertices[0].second
            for (i in vertices.indices) {
                val segLen = segLengths[i]
                if (accum + segLen >= targetDist || i == vertices.lastIndex) {
                    val localT = ((targetDist - accum) / segLen).coerceIn(0f, 1f)
                    val a = vertices[i]
                    val b = vertices[(i + 1) % vertices.size]
                    px = a.first + (b.first - a.first) * localT
                    py = a.second + (b.second - a.second) * localT
                    break
                }
                accum += segLen
            }
            out.add(px to py)
        }
        return out
    }

    fun interpolateMorphContour(
        from: VectorMorphShape,
        to: VectorMorphShape,
        t01: Float
    ): List<Pair<Float, Float>> {
        val c0 = shapeContour24(from)
        val c1 = shapeContour24(to)
        val t = smoothStep(t01.coerceIn(0f, 1f))
        return List(CONTOUR_POINTS) { i ->
            val p0 = c0[i]
            val p1 = c1[i]
            (p0.first + (p1.first - p0.first) * t) to (p0.second + (p1.second - p0.second) * t)
        }
    }

    private fun smoothStep(t: Float): Float = t * t * (3f - 2f * t)

    /**
     * Evaluates position & tangent angle along a curved Pen path or preset trajectory.
     */
    fun evaluateMotionPathNorm(
        preset: VectorPathPreset,
        penPoints: List<PathAnchorPoint>,
        baseXNorm: Float,
        baseYNorm: Float,
        progress01: Float,
        orientAlongPath: Boolean
    ): PathSample {
        val p = progress01.coerceIn(0f, 1f)

        if ((preset == VectorPathPreset.PEN_CUSTOM || preset == VectorPathPreset.NONE) && penPoints.size >= 2) {
            val (x, y, tan) = evalCatmullRom(penPoints, p)
            return PathSample(
                xNorm = x.coerceIn(0.05f, 0.95f),
                yNorm = y.coerceIn(0.06f, 0.92f),
                angleDeg = if (orientAlongPath) tan else 0f,
                hasPath = true
            )
        }
        if (preset == VectorPathPreset.PEN_CUSTOM && penPoints.size == 1) {
            return PathSample(
                xNorm = penPoints[0].xNorm.coerceIn(0.05f, 0.95f),
                yNorm = penPoints[0].yNorm.coerceIn(0.06f, 0.92f),
                angleDeg = 0f,
                hasPath = true
            )
        }
        if (preset == VectorPathPreset.NONE || preset == VectorPathPreset.PEN_CUSTOM) {
            return PathSample(baseXNorm, baseYNorm, 0f, false)
        }

        val (x, y) = evalPresetPoint(preset, baseXNorm, baseYNorm, p)
        val angleDeg = if (orientAlongPath) {
            val eps = 0.015f
            val pPrev = (p - eps).coerceAtLeast(0f)
            val pNext = (p + eps).coerceAtMost(1f)
            val a = evalPresetPoint(preset, baseXNorm, baseYNorm, pPrev)
            val b = evalPresetPoint(preset, baseXNorm, baseYNorm, pNext)
            val dx = b.first - a.first
            val dy = b.second - a.second
            if (abs(dx) < 1e-4f && abs(dy) < 1e-4f) 0f else (atan2(dy, dx) * (180f / PI.toFloat()))
        } else {
            0f
        }
        return PathSample(
            xNorm = x.coerceIn(0.06f, 0.94f),
            yNorm = y.coerceIn(0.08f, 0.88f),
            angleDeg = angleDeg,
            hasPath = true
        )
    }

    private fun evalPresetPoint(
        preset: VectorPathPreset,
        baseX: Float,
        baseY: Float,
        p: Float
    ): Pair<Float, Float> {
        return when (preset) {
            VectorPathPreset.ARC_UP -> {
                val x = (baseX - 0.24f) + 0.48f * p
                val y = baseY - sin(p * PI.toFloat()) * 0.18f
                x to y
            }
            VectorPathPreset.S_CURVE -> {
                val x = (baseX - 0.24f) + 0.48f * p
                val y = baseY + sin(p * 2f * PI.toFloat()) * 0.13f
                x to y
            }
            VectorPathPreset.ORBIT_LOOP -> {
                val a = p * 2f * PI.toFloat() - PI.toFloat() / 2f
                (baseX + cos(a) * 0.18f) to (baseY + sin(a) * 0.11f)
            }
            VectorPathPreset.FIGURE_8 -> {
                val a = p * 2f * PI.toFloat()
                (baseX + sin(a) * 0.21f) to (baseY + sin(2f * a) * 0.10f)
            }
            VectorPathPreset.BOUNCE_HOP -> {
                val x = (baseX - 0.25f) + 0.50f * p
                val hops = abs(sin(p * 3f * PI.toFloat()))
                val y = baseY - hops * 0.16f
                x to y
            }
            VectorPathPreset.NONE, VectorPathPreset.PEN_CUSTOM -> baseX to baseY
        }
    }

    fun evalCatmullRom(points: List<PathAnchorPoint>, progress01: Float): Triple<Float, Float, Float> {
        val n = points.size
        if (n == 0) return Triple(0.5f, 0.5f, 0f)
        if (n == 1) return Triple(points[0].xNorm, points[0].yNorm, 0f)
        val totalSegs = n - 1
        val scaled = progress01.coerceIn(0f, 1f) * totalSegs
        val seg = scaled.toInt().coerceIn(0, totalSegs - 1)
        val t = (scaled - seg).coerceIn(0f, 1f)

        val p0 = points[(seg - 1).coerceAtLeast(0)]
        val p1 = points[seg]
        val p2 = points[(seg + 1).coerceAtMost(n - 1)]
        val p3 = points[(seg + 2).coerceAtMost(n - 1)]

        val t2 = t * t
        val t3 = t2 * t

        val x = 0.5f * (
            (2f * p1.xNorm) +
                (-p0.xNorm + p2.xNorm) * t +
                (2f * p0.xNorm - 5f * p1.xNorm + 4f * p2.xNorm - p3.xNorm) * t2 +
                (-p0.xNorm + 3f * p1.xNorm - 3f * p2.xNorm + p3.xNorm) * t3
            )
        val y = 0.5f * (
            (2f * p1.yNorm) +
                (-p0.yNorm + p2.yNorm) * t +
                (2f * p0.yNorm - 5f * p1.yNorm + 4f * p2.yNorm - p3.yNorm) * t2 +
                (-p0.yNorm + 3f * p1.yNorm - 3f * p2.yNorm + p3.yNorm) * t3
            )

        // Exact derivative tangent
        val dx = 0.5f * (
            (-p0.xNorm + p2.xNorm) +
                2f * (2f * p0.xNorm - 5f * p1.xNorm + 4f * p2.xNorm - p3.xNorm) * t +
                3f * (-p0.xNorm + 3f * p1.xNorm - 3f * p2.xNorm + p3.xNorm) * t2
            )
        val dy = 0.5f * (
            (-p0.yNorm + p2.yNorm) +
                2f * (2f * p0.yNorm - 5f * p1.yNorm + 4f * p2.yNorm - p3.yNorm) * t +
                3f * (-p0.yNorm + 3f * p1.yNorm - 3f * p2.yNorm + p3.yNorm) * t2
            )
        val deg = if (abs(dx) < 1e-4f && abs(dy) < 1e-4f) 0f else (atan2(dy, dx) * (180f / PI.toFloat()))
        return Triple(x, y, deg)
    }

    fun sampleMotionCurvePreviewPoints(
        preset: VectorPathPreset,
        penPoints: List<PathAnchorPoint>,
        baseXNorm: Float,
        baseYNorm: Float,
        steps: Int = 28
    ): List<Pair<Float, Float>> {
        val count = steps.coerceIn(8, 64)
        return List(count + 1) { i ->
            val p = i.toFloat() / count
            val sample = evaluateMotionPathNorm(preset, penPoints, baseXNorm, baseYNorm, p, orientAlongPath = false)
            sample.xNorm to sample.yNorm
        }
    }

    fun gradientStopsArgb(preset: GradientPreset): IntArray = when (preset) {
        GradientPreset.NONE -> intArrayOf(0xFFFFFFFF.toInt(), 0xFFFFFFFF.toInt())
        GradientPreset.CYBER_NEON_3 -> intArrayOf(0xFF06B6D4.toInt(), 0xFF6366F1.toInt(), 0xFFEC4899.toInt())
        GradientPreset.GOLD_ROYAL_4 -> intArrayOf(0xFFFEF08A.toInt(), 0xFFF59E0B.toInt(), 0xFFD97706.toInt(), 0xFFFDE047.toInt())
        GradientPreset.SUNSET_FIRE_3 -> intArrayOf(0xFFFACC15.toInt(), 0xFFF97316.toInt(), 0xFFE11D48.toInt())
        GradientPreset.ISLAMIC_EMERALD_GOLD -> intArrayOf(0xFF10B981.toInt(), 0xFF047857.toInt(), 0xFFFBBF24.toInt(), 0xFF34D399.toInt())
        GradientPreset.ROAST_CRIMSON_FLAME -> intArrayOf(0xFFFF1E56.toInt(), 0xFF9333EA.toInt(), 0xFFFACC15.toInt())
        GradientPreset.VIRAL_PRISM_4 -> intArrayOf(0xFF22D3EE.toInt(), 0xFFA855F7.toInt(), 0xFFEC4899.toInt(), 0xFFFACC15.toInt())
        GradientPreset.ARCTIC_CYAN_BLUE -> intArrayOf(0xFFE0F2FE.toInt(), 0xFF38BDF8.toInt(), 0xFF2563EB.toInt())
    }

    fun computeEffectiveBlurPx(
        radiusNorm: Float,
        mode: LayerBlurMode,
        progress01: Float,
        timeSec: Float,
        minDim: Float
    ): Float {
        val norm = radiusNorm.coerceIn(0f, 1f)
        if (norm <= 0.01f) return 0f
        val maxPx = (minDim * 0.036f * norm).coerceIn(0f, 44f)
        val p = progress01.coerceIn(0f, 1f)
        return when (mode) {
            LayerBlurMode.STATIC -> maxPx
            LayerBlurMode.RACK_FOCUS -> {
                // Starts soft-blurred and snaps sharply into focus around 30%, softens lightly at exit
                val factor = when {
                    p < 0.28f -> 1f - smoothStep(p / 0.28f)
                    p > 0.85f -> smoothStep((p - 0.85f) / 0.15f) * 0.75f
                    else -> 0f
                }
                maxPx * factor
            }
            LayerBlurMode.BREATHE_PULSE -> maxPx * (0.28f + 0.72f * (0.5f + 0.5f * sin(timeSec * 3.1f)))
            LayerBlurMode.EXIT_FADE_BLUR -> {
                val factor = if (p < 0.55f) 0f else smoothStep((p - 0.55f) / 0.45f)
                maxPx * factor
            }
        }
    }

    fun buildMorphAndroidPath(
        points: List<Pair<Float, Float>>,
        radiusPx: Float,
        outPath: Path
    ) {
        outPath.reset()
        if (points.size < 3) return
        val n = points.size
        val startMidX = ((points[n - 1].first + points[0].first) * 0.5f) * radiusPx
        val startMidY = ((points[n - 1].second + points[0].second) * 0.5f) * radiusPx
        outPath.moveTo(startMidX, startMidY)
        for (i in 0 until n) {
            val cur = points[i]
            val next = points[(i + 1) % n]
            val cx = cur.first * radiusPx
            val cy = cur.second * radiusPx
            val mx = ((cur.first + next.first) * 0.5f) * radiusPx
            val my = ((cur.second + next.second) * 0.5f) * radiusPx
            outPath.quadTo(cx, cy, mx, my)
        }
        outPath.close()
    }

    fun buildMotionCurveAndroidPath(
        preset: VectorPathPreset,
        penPoints: List<PathAnchorPoint>,
        baseXNorm: Float,
        baseYNorm: Float,
        widthPx: Float,
        heightPx: Float,
        outPath: Path
    ): Boolean {
        if (preset == VectorPathPreset.NONE && penPoints.size < 2) return false
        val samples = sampleMotionCurvePreviewPoints(preset, penPoints, baseXNorm, baseYNorm, steps = 30)
        if (samples.size < 2) return false
        outPath.reset()
        samples.forEachIndexed { idx, (xn, yn) ->
            val sx = xn * widthPx
            val sy = yn * heightPx
            if (idx == 0) outPath.moveTo(sx, sy) else outPath.lineTo(sx, sy)
        }
        return true
    }

    fun createAnimatedShader(
        config: GradientConfig,
        left: Float,
        top: Float,
        right: Float,
        bottom: Float,
        timeSec: Float,
        alpha: Int = 255
    ): Shader? {
        if (config.preset == GradientPreset.NONE) return null
        val w = (right - left).coerceAtLeast(4f)
        val h = (bottom - top).coerceAtLeast(4f)
        val cx = (left + right) * 0.5f
        val cy = (top + bottom) * 0.5f
        val rawStops = gradientStopsArgb(config.preset)
        val stops = if (alpha >= 255) {
            rawStops
        } else {
            IntArray(rawStops.size) { i ->
                val c = rawStops[i]
                Color.argb((Color.alpha(c) * alpha) / 255, Color.red(c), Color.green(c), Color.blue(c))
            }
        }
        val spd = config.speed.coerceIn(0.2f, 3.0f)

        return when (config.animMode) {
            GradientAnimMode.STATIC -> {
                val rad = config.angleDeg * (PI.toFloat() / 180f)
                val dx = cos(rad) * w * 0.55f
                val dy = sin(rad) * h * 0.55f
                LinearGradient(cx - dx, cy - dy, cx + dx, cy + dy, stops, null, Shader.TileMode.CLAMP)
            }
            GradientAnimMode.FLOW_SLIDE -> {
                val rad = config.angleDeg * (PI.toFloat() / 180f)
                val dx = cos(rad) * w * 0.65f
                val dy = sin(rad) * h * 0.65f
                val shift = ((timeSec * spd * 0.45f) % 2f) * maxOf(w, h)
                LinearGradient(cx - dx, cy - dy, cx + dx, cy + dy, stops, null, Shader.TileMode.MIRROR).apply {
                    shaderMatrix.reset()
                    shaderMatrix.setTranslate(cos(rad) * shift, sin(rad) * shift)
                    setLocalMatrix(shaderMatrix)
                }
            }
            GradientAnimMode.ROTATE_SWEEP -> {
                val loopStops = IntArray(stops.size + 1) { i -> stops[i % stops.size] }
                SweepGradient(cx, cy, loopStops, null).apply {
                    shaderMatrix.reset()
                    shaderMatrix.setRotate((timeSec * spd * 95f) % 360f, cx, cy)
                    setLocalMatrix(shaderMatrix)
                }
            }
            GradientAnimMode.PULSE_RADIAL -> {
                val pulse = 0.65f + 0.55f * (0.5f + 0.5f * sin(timeSec * spd * 3.2f))
                val r = (maxOf(w, h) * 0.62f * pulse).coerceAtLeast(8f)
                RadialGradient(cx, cy, r, stops, null, Shader.TileMode.MIRROR)
            }
        }
    }

    fun applyBlendMode(paint: Paint, blendMode: LayerBlendMode) {
        if (blendMode == LayerBlendMode.NORMAL) {
            paint.xfermode = null
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                paint.blendMode = null
            }
            return
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            paint.blendMode = when (blendMode) {
                LayerBlendMode.NORMAL -> null
                LayerBlendMode.SCREEN -> android.graphics.BlendMode.SCREEN
                LayerBlendMode.ADD -> android.graphics.BlendMode.PLUS
                LayerBlendMode.MULTIPLY -> android.graphics.BlendMode.MULTIPLY
                LayerBlendMode.OVERLAY -> android.graphics.BlendMode.OVERLAY
                LayerBlendMode.DARKEN -> android.graphics.BlendMode.DARKEN
                LayerBlendMode.LIGHTEN -> android.graphics.BlendMode.LIGHTEN
                LayerBlendMode.SOFT_LIGHT -> android.graphics.BlendMode.SOFT_LIGHT
            }
        } else {
            val mode = when (blendMode) {
                LayerBlendMode.NORMAL -> PorterDuff.Mode.SRC_OVER
                LayerBlendMode.SCREEN -> PorterDuff.Mode.SCREEN
                LayerBlendMode.ADD -> PorterDuff.Mode.ADD
                LayerBlendMode.MULTIPLY -> PorterDuff.Mode.MULTIPLY
                LayerBlendMode.OVERLAY -> PorterDuff.Mode.OVERLAY
                LayerBlendMode.DARKEN -> PorterDuff.Mode.DARKEN
                LayerBlendMode.LIGHTEN -> PorterDuff.Mode.LIGHTEN
                LayerBlendMode.SOFT_LIGHT -> PorterDuff.Mode.OVERLAY
            }
            paint.xfermode = PorterDuffXfermode(mode)
        }
    }

    /**
     * Reusable offscreen multi-pass bilinear blur buffer (API 26–35 compatible on both HW preview & SW MP4 export).
     */
    class LayerBlurBitmapHelper {
        private var fullBitmap: Bitmap? = null
        private var smallA: Bitmap? = null
        private var smallB: Bitmap? = null
        private val fullCanvas = Canvas()
        private val smallACanvas = Canvas()
        private val smallBCanvas = Canvas()
        private val fullSrcRect = Rect()
        private val fullDstRect = Rect()
        private val smallRect = Rect()
        private val blitPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        private val passPaint = Paint(Paint.FILTER_BITMAP_FLAG)

        fun renderWithBlur(
            targetCanvas: Canvas,
            width: Int,
            height: Int,
            blurPx: Float,
            blendPaint: Paint? = null,
            drawBlock: (Canvas) -> Unit
        ) {
            if (width <= 8 || height <= 8 || blurPx <= 0.6f) {
                drawBlock(targetCanvas)
                return
            }

            try {
                val full = ensureFullBitmap(width, height)
                full.eraseColor(Color.TRANSPARENT)
                fullCanvas.setBitmap(full)
                drawBlock(fullCanvas)

                // Downscale ratio scales smoothly with blurPx for fast Gaussian-like dual-pass blur
                val downScale = (1.6f + blurPx * 0.42f).coerceIn(2f, 16f)
                val sw = (width / downScale).toInt().coerceIn(24, width)
                val sh = (height / downScale).toInt().coerceIn(24, height)

                val bA = ensureSmallBitmapA(sw, sh)
                val bB = ensureSmallBitmapB(sw, sh)
                smallRect.set(0, 0, sw, sh)
                fullSrcRect.set(0, 0, width, height)

                // Downscale crisp full frame -> smallA
                bA.eraseColor(Color.TRANSPARENT)
                smallACanvas.setBitmap(bA)
                passPaint.alpha = 255
                smallACanvas.drawBitmap(full, fullSrcRect, smallRect, passPaint)

                // Dual directional box-bilinear smoothing pass between smallA & smallB
                val spread = (blurPx / downScale * 0.55f).coerceIn(0.6f, 2.4f)
                bB.eraseColor(Color.TRANSPARENT)
                smallBCanvas.setBitmap(bB)
                passPaint.alpha = 140
                smallBCanvas.drawBitmap(bA, -spread, 0f, passPaint)
                smallBCanvas.drawBitmap(bA, spread, 0f, passPaint)
                smallBCanvas.drawBitmap(bA, 0f, -spread, passPaint)
                smallBCanvas.drawBitmap(bA, 0f, spread, passPaint)

                bA.eraseColor(Color.TRANSPARENT)
                smallACanvas.setBitmap(bA)
                passPaint.alpha = 175
                smallACanvas.drawBitmap(bB, -spread * 0.6f, -spread * 0.6f, passPaint)
                smallACanvas.drawBitmap(bB, spread * 0.6f, spread * 0.6f, passPaint)

                fullDstRect.set(0, 0, width, height)
                targetCanvas.drawBitmap(bA, smallRect, fullDstRect, blendPaint ?: blitPaint)
            } catch (_: OutOfMemoryError) {
                release()
                drawBlock(targetCanvas)
            } catch (_: Throwable) {
                drawBlock(targetCanvas)
            }
        }

        fun release() {
            runCatching { fullBitmap?.recycle() }
            runCatching { smallA?.recycle() }
            runCatching { smallB?.recycle() }
            fullBitmap = null
            smallA = null
            smallB = null
        }

        private fun ensureFullBitmap(w: Int, h: Int): Bitmap {
            val cur = fullBitmap
            if (cur != null && !cur.isRecycled && cur.width == w && cur.height == h) return cur
            cur?.recycle()
            return Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888).also { fullBitmap = it }
        }

        private fun ensureSmallBitmapA(w: Int, h: Int): Bitmap {
            val cur = smallA
            if (cur != null && !cur.isRecycled && cur.width == w && cur.height == h) return cur
            cur?.recycle()
            return Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888).also { smallA = it }
        }

        private fun ensureSmallBitmapB(w: Int, h: Int): Bitmap {
            val cur = smallB
            if (cur != null && !cur.isRecycled && cur.width == w && cur.height == h) return cur
            cur?.recycle()
            return Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888).also { smallB = it }
        }
    }
}
