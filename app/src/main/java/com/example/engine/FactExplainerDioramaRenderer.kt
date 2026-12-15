package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.SweepGradient
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Zero-Allocation Canvas Backdrop Renderer for dark tactical geopolitics, historical olive archive,
 * dramatic spotlight expose/roast explainers, satellite radar maps, blueprints, and poetic midnight moon scenes.
 */
object FactExplainerDioramaRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val auxPath = Path()
    private val rectF = RectF()
    private val dashEffect = DashPathEffect(floatArrayOf(14f, 10f), 0f)
    private val fineDashEffect = DashPathEffect(floatArrayOf(6f, 8f), 0f)
    private val linearCache = HashMap<Long, LinearGradient>(24)
    private val radialCache = HashMap<Long, RadialGradient>(24)

    private fun applyAlpha(color: Int, alpha: Int): Int {
        val a = ((Color.alpha(color) * alpha) / 255).coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }

    private fun cachedLinear(w: Int, h: Int, c0: Int, c1: Int): LinearGradient {
        val key = (w.toLong() shl 48) xor (h.toLong() shl 32) xor (c0.toLong() shl 16) xor c1.toLong()
        return linearCache[key] ?: LinearGradient(0f, 0f, 0f, h.toFloat(), c0, c1, Shader.TileMode.CLAMP).also {
            if (linearCache.size >= 24) linearCache.clear()
            linearCache[key] = it
        }
    }

    private fun cachedRadial(cx: Float, cy: Float, radius: Float, c0: Int, c1: Int): RadialGradient {
        val r = radius.coerceAtLeast(10f)
        val key = (cx.toInt().toLong() shl 44) xor (cy.toInt().toLong() shl 28) xor (r.toInt().toLong() shl 12) xor c0.toLong() xor (c1.toLong() ushr 4)
        return radialCache[key] ?: RadialGradient(cx, cy, r, c0, c1, Shader.TileMode.CLAMP).also {
            if (radialCache.size >= 24) radialCache.clear()
            radialCache[key] = it
        }
    }

    fun drawFactExplainerDiorama(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        t: Float,
        alpha: Int
    ): Boolean {
        when (themeId) {
            "BG_FACT_TACTICAL_GRID_MINT" -> drawDottedStudioStage(
                canvas, w, h, t, alpha,
                topRgb = Color.rgb(6, 15, 22),
                midGlowRgb = Color.rgb(12, 46, 54),
                botRgb = Color.rgb(4, 8, 12),
                accentRgb = Color.rgb(46, 242, 167),
                dotRgb = Color.rgb(120, 210, 195),
                showRadarArc = true,
                showSpotlight = false
            )
            "BG_FACT_ARCHIVE_OLIVE_GOLD" -> drawDottedStudioStage(
                canvas, w, h, t, alpha,
                topRgb = Color.rgb(10, 15, 11),
                midGlowRgb = Color.rgb(28, 38, 24),
                botRgb = Color.rgb(6, 9, 7),
                accentRgb = Color.rgb(251, 191, 36),
                dotRgb = Color.rgb(180, 190, 155),
                showRadarArc = false,
                showSpotlight = false
            )
            "BG_FACT_EXPOSE_SPOTLIGHT_RED" -> drawDottedStudioStage(
                canvas, w, h, t, alpha,
                topRgb = Color.rgb(9, 11, 16),
                midGlowRgb = Color.rgb(38, 14, 18),
                botRgb = Color.rgb(5, 6, 9),
                accentRgb = Color.rgb(239, 68, 68),
                dotRgb = Color.rgb(160, 170, 185),
                showRadarArc = false,
                showSpotlight = true
            )
            "BG_FACT_SATELLITE_RADAR_MAP" -> drawSatelliteRadarMap(canvas, w, h, progress, t, alpha)
            "BG_FACT_BLUEPRINT_SCHEMATIC" -> drawBlueprintSchematic(canvas, w, h, t, alpha)
            "BG_FACT_MIDNIGHT_WINDOW_MOON" -> drawMidnightWindowMoon(canvas, w, h, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawDottedStudioStage(
        canvas: Canvas,
        w: Int,
        h: Int,
        t: Float,
        alpha: Int,
        topRgb: Int,
        midGlowRgb: Int,
        botRgb: Int,
        accentRgb: Int,
        dotRgb: Int,
        showRadarArc: Boolean,
        showSpotlight: Boolean
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)

        fillPaint.shader = cachedLinear(w, h, applyAlpha(topRgb, alpha), applyAlpha(botRgb, alpha))
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)

        // Subtle atmospheric center glow breathing slowly
        val glowR = minDim * (0.64f + 0.04f * sin(t * 1.1f))
        fillPaint.shader = cachedRadial(
            wf * 0.50f,
            hf * 0.42f,
            glowR,
            applyAlpha(midGlowRgb, (alpha * 0.85f).toInt()),
            Color.TRANSPARENT
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // Crisp subtle studio dot matrix (like Fact ফোড়ন dark explainers)
        val step = (minDim * 0.055f).coerceIn(20f, 52f)
        fillPaint.color = applyAlpha(dotRgb, (alpha * 0.11f).toInt())
        val dotR = (minDim * 0.0024f).coerceIn(1.0f, 2.4f)
        var y = step * 0.5f
        while (y < hf * 0.65f) {
            var x = step * 0.5f
            while (x < wf) {
                canvas.drawCircle(x, y, dotR, fillPaint)
                x += step
            }
            y += step
        }

        // Studio stage floor plane & thin glowing horizon line
        val floorY = hf * 0.62f
        fillPaint.shader = cachedLinear(
            w,
            (hf - floorY).toInt().coerceAtLeast(2),
            applyAlpha(Color.rgb(20, 25, 30), (alpha * 0.55f).toInt()),
            applyAlpha(botRgb, alpha)
        )
        canvas.drawRect(0f, floorY, wf, hf, fillPaint)
        fillPaint.shader = null

        strokePaint.pathEffect = null
        strokePaint.color = applyAlpha(accentRgb, (alpha * 0.28f).toInt())
        strokePaint.strokeWidth = (minDim * 0.0028f).coerceAtLeast(1.4f)
        canvas.drawLine(0f, floorY, wf, floorY, strokePaint)

        if (showSpotlight) {
            // Dramatic overhead volumetric cone spotlight swaying very gently
            val sway = sin(t * 0.7f) * wf * 0.045f
            path.reset()
            path.moveTo(wf * 0.44f, 0f)
            path.lineTo(wf * 0.56f, 0f)
            path.lineTo(wf * 0.82f + sway, floorY + minDim * 0.04f)
            path.lineTo(wf * 0.18f + sway, floorY + minDim * 0.04f)
            path.close()
            fillPaint.shader = cachedLinear(
                w, h,
                applyAlpha(accentRgb, (alpha * 0.24f).toInt()),
                applyAlpha(accentRgb, (alpha * 0.03f).toInt())
            )
            canvas.drawPath(path, fillPaint)
            fillPaint.shader = null

            // Oval floor glow pool
            rectF.set(
                wf * 0.24f + sway,
                floorY - minDim * 0.025f,
                wf * 0.76f + sway,
                floorY + minDim * 0.042f
            )
            fillPaint.color = applyAlpha(accentRgb, (alpha * 0.16f).toInt())
            canvas.drawOval(rectF, fillPaint)
        }

        if (showRadarArc) {
            val cx = wf * 0.50f
            val cy = hf * 0.42f
            strokePaint.pathEffect = fineDashEffect
            strokePaint.strokeWidth = (minDim * 0.0022f).coerceAtLeast(1.2f)
            for (ring in 1..3) {
                val r = minDim * (0.18f * ring)
                strokePaint.color = applyAlpha(accentRgb, (alpha * (0.16f - ring * 0.035f)).toInt())
                canvas.drawCircle(cx, cy, r, strokePaint)
            }
            strokePaint.pathEffect = null
            val angle = (t * 0.55f) % (2f * PI.toFloat())
            val sweepR = minDim * 0.52f
            strokePaint.color = applyAlpha(accentRgb, (alpha * 0.24f).toInt())
            canvas.drawLine(cx, cy, cx + cos(angle) * sweepR, cy + sin(angle) * sweepR, strokePaint)
        }

        // Slow drifting faint floating embers / dust motes
        for (i in 0 until 14) {
            val seed = i * 73.13f
            val px = ((sin(seed) * 0.5f + 0.5f) * wf + sin(t * 0.45f + i) * 14f + wf) % wf
            val py = ((cos(seed * 1.4f) * 0.5f + 0.5f) * floorY - t * (8f + (i % 4) * 3f) + floorY * 4f) % floorY
            val pr = (minDim * (0.0022f + (i % 3) * 0.0011f)).coerceAtLeast(1.2f)
            fillPaint.color = applyAlpha(accentRgb, (alpha * (0.14f + 0.10f * sin(t * 2.1f + i))).toInt())
            canvas.drawCircle(px, py, pr, fillPaint)
        }

        drawCornerViewfinderBrackets(canvas, wf, hf, minDim, accentRgb, alpha)
    }

    private fun drawSatelliteRadarMap(
        canvas: Canvas,
        w: Int,
        h: Int,
        progress: Float,
        t: Float,
        alpha: Int
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val mint = Color.rgb(46, 242, 167)

        // Deep maritime ocean navy/black gradient
        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(16, 28, 22), alpha),
            applyAlpha(Color.rgb(3, 6, 8), alpha)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        val driftX = (progress - 0.5f) * wf * 0.03f
        val driftY = (progress - 0.5f) * hf * 0.02f
        canvas.save()
        canvas.translate(driftX, driftY)

        // Surrounding dark topographic landmass relief
        path.reset()
        path.moveTo(-wf * 0.08f, hf * 0.08f)
        path.lineTo(wf * 1.08f, hf * 0.10f)
        path.lineTo(wf * 1.08f, hf * 0.62f)
        path.lineTo(wf * 0.84f, hf * 0.54f)
        path.lineTo(wf * 0.69f, hf * 0.48f)
        path.lineTo(wf * 0.52f, hf * 0.47f)
        path.lineTo(wf * 0.32f, hf * 0.52f)
        path.lineTo(wf * 0.10f, hf * 0.59f)
        path.lineTo(-wf * 0.08f, hf * 0.50f)
        path.close()
        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(54, 62, 42), (alpha * 0.82f).toInt()),
            applyAlpha(Color.rgb(18, 34, 22), (alpha * 0.90f).toInt())
        )
        canvas.drawPath(path, fillPaint)
        fillPaint.shader = null

        // Northern mountain ridge sheen
        strokePaint.pathEffect = null
        strokePaint.color = applyAlpha(Color.rgb(212, 224, 218), (alpha * 0.28f).toInt())
        strokePaint.strokeWidth = (minDim * 0.008f).coerceAtLeast(3f)
        auxPath.reset()
        auxPath.moveTo(0f, hf * 0.21f)
        auxPath.cubicTo(wf * 0.28f, hf * 0.28f, wf * 0.62f, hf * 0.27f, wf, hf * 0.18f)
        canvas.drawPath(auxPath, strokePaint)

        // Glowing central tactical border contour silhouette
        val cx = wf * 0.50f
        val cy = hf * 0.39f
        val s = minDim * 0.24f
        path.reset()
        path.moveTo(cx - s * 0.42f, cy - s * 0.76f)
        path.lineTo(cx - s * 0.10f, cy - s * 0.56f)
        path.lineTo(cx + s * 0.48f, cy - s * 0.42f)
        path.lineTo(cx + s * 0.64f, cy - s * 0.18f)
        path.lineTo(cx + s * 0.38f, cy + s * 0.06f)
        path.lineTo(cx + s * 0.62f, cy + s * 0.68f)
        path.lineTo(cx + s * 0.46f, cy + s * 0.74f)
        path.lineTo(cx + s * 0.22f, cy + s * 0.34f)
        path.lineTo(cx - s * 0.06f, cy + s * 0.48f)
        path.lineTo(cx - s * 0.42f, cy + s * 0.44f)
        path.lineTo(cx - s * 0.52f, cy + s * 0.04f)
        path.lineTo(cx - s * 0.36f, cy - s * 0.26f)
        path.close()

        fillPaint.color = applyAlpha(mint, (alpha * 0.14f).toInt())
        canvas.drawPath(path, fillPaint)
        strokePaint.color = applyAlpha(mint, (alpha * 0.28f).toInt())
        strokePaint.strokeWidth = (minDim * 0.014f).coerceAtLeast(5f)
        canvas.drawPath(path, strokePaint)
        strokePaint.color = applyAlpha(mint, (alpha * 0.90f).toInt())
        strokePaint.strokeWidth = (minDim * 0.0042f).coerceAtLeast(2f)
        canvas.drawPath(path, strokePaint)

        // Dashed radar range rings + pulsing defense nodes
        strokePaint.pathEffect = dashEffect
        strokePaint.strokeWidth = (minDim * 0.0026f).coerceAtLeast(1.4f)
        for (i in 1..3) {
            val r = s * (0.58f * i)
            strokePaint.color = applyAlpha(mint, (alpha * (0.42f - i * 0.10f)).toInt())
            canvas.drawCircle(cx, cy, r, strokePaint)
        }
        strokePaint.pathEffect = null

        val angleDeg = (t * 58f) % 360f
        val rad = Math.toRadians(angleDeg.toDouble()).toFloat()
        val sweepR = s * 1.72f
        strokePaint.color = applyAlpha(mint, (alpha * 0.78f).toInt())
        strokePaint.strokeWidth = (minDim * 0.004f).coerceAtLeast(2f)
        canvas.drawLine(cx, cy, cx + cos(rad) * sweepR, cy + sin(rad) * sweepR, strokePaint)

        val pulseR = s * (0.14f + 0.18f * ((t * 0.9f) % 1f))
        strokePaint.color = applyAlpha(mint, (alpha * (1f - (t * 0.9f) % 1f) * 0.75f).toInt())
        canvas.drawCircle(cx, cy, pulseR, strokePaint)
        fillPaint.color = applyAlpha(mint, alpha)
        canvas.drawCircle(cx, cy, (minDim * 0.008f).coerceAtLeast(3.5f), fillPaint)

        canvas.restore()

        // Bottom vignette fade so subtitle pills read ultra-crisply
        fillPaint.shader = cachedLinear(
            w, h,
            Color.TRANSPARENT,
            applyAlpha(Color.rgb(2, 4, 6), (alpha * 0.96f).toInt())
        )
        canvas.drawRect(0f, hf * 0.56f, wf, hf, fillPaint)
        fillPaint.shader = null

        drawCornerViewfinderBrackets(canvas, wf, hf, minDim, mint, alpha)
    }

    private fun drawBlueprintSchematic(
        canvas: Canvas,
        w: Int,
        h: Int,
        t: Float,
        alpha: Int
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val cyan = Color.rgb(56, 189, 248)

        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(5, 16, 30), alpha),
            applyAlpha(Color.rgb(3, 8, 16), alpha)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // Blueprint orthographic grid
        val cell = (minDim * 0.085f).coerceIn(28f, 72f)
        strokePaint.pathEffect = null
        strokePaint.strokeWidth = 1f
        strokePaint.color = applyAlpha(cyan, (alpha * 0.14f).toInt())
        var x = 0f
        while (x <= wf) {
            canvas.drawLine(x, 0f, x, hf, strokePaint)
            x += cell
        }
        var y = 0f
        while (y <= hf) {
            canvas.drawLine(0f, y, wf, y, strokePaint)
            y += cell
        }

        // Crosshair reticle centered behind floating visual
        val cx = wf * 0.50f
        val cy = hf * 0.42f
        val retR = minDim * 0.28f
        strokePaint.pathEffect = dashEffect
        strokePaint.strokeWidth = (minDim * 0.003f).coerceAtLeast(1.5f)
        strokePaint.color = applyAlpha(cyan, (alpha * 0.30f).toInt())
        canvas.drawCircle(cx, cy, retR, strokePaint)
        strokePaint.pathEffect = null
        canvas.drawLine(cx - retR * 1.25f, cy, cx + retR * 1.25f, cy, strokePaint)
        canvas.drawLine(cx, cy - retR * 1.25f, cx, cy + retR * 1.25f, strokePaint)

        // Vertical scanning laser sweep line
        val scanY = ((t * 0.22f) % 1f) * hf
        strokePaint.color = applyAlpha(cyan, (alpha * 0.36f).toInt())
        strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2f)
        canvas.drawLine(0f, scanY, wf, scanY, strokePaint)

        drawCornerViewfinderBrackets(canvas, wf, hf, minDim, cyan, alpha)
    }

    private fun drawMidnightWindowMoon(
        canvas: Canvas,
        w: Int,
        h: Int,
        t: Float,
        alpha: Int
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)

        // Deep serene midnight indigo sky
        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(6, 12, 28), alpha),
            applyAlpha(Color.rgb(12, 24, 48), alpha)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // Twinkling night stars
        for (i in 0 until 32) {
            val sx = ((sin(i * 41.7f) * 0.5f + 0.5f) * wf)
            val sy = ((cos(i * 63.3f) * 0.5f + 0.5f) * hf * 0.58f)
            val twinkle = 0.35f + 0.65f * (0.5f + 0.5f * sin(t * (1.8f + (i % 4) * 0.6f) + i))
            val sr = (minDim * (0.002f + (i % 3) * 0.0012f)).coerceAtLeast(1.1f)
            fillPaint.color = Color.argb((alpha * twinkle * 0.85f).toInt(), 226, 238, 255)
            canvas.drawCircle(sx, sy, sr, fillPaint)
        }

        // Occasional diagonal shooting star
        val shootPhase = (t * 0.34f) % 1f
        if (shootPhase < 0.32f) {
            val u = shootPhase / 0.32f
            val sx = wf * (0.86f - u * 0.42f)
            val sy = hf * (0.10f + u * 0.14f)
            strokePaint.pathEffect = null
            strokePaint.strokeWidth = (minDim * 0.004f).coerceAtLeast(2f)
            strokePaint.color = Color.argb((alpha * (1f - u) * 0.85f).toInt(), 220, 238, 255)
            canvas.drawLine(sx, sy, sx + minDim * 0.09f, sy - minDim * 0.03f, strokePaint)
        }

        // Luminous arched window glowing with blue moonlight
        val winW = minDim * 0.24f
        val winH = minDim * 0.36f
        val winCx = wf * 0.50f
        val winTop = hf * 0.14f
        val winBot = winTop + winH

        // Soft moon halo behind arch
        fillPaint.shader = cachedRadial(
            winCx, winTop + winH * 0.36f, minDim * 0.42f,
            applyAlpha(Color.rgb(96, 165, 250), (alpha * 0.32f).toInt()),
            Color.TRANSPARENT
        )
        canvas.drawCircle(winCx, winTop + winH * 0.36f, minDim * 0.42f, fillPaint)

        // Volumetric moonlight shaft down to floor
        val floorY = hf * 0.68f
        path.reset()
        path.moveTo(winCx - winW * 0.50f, winBot)
        path.lineTo(winCx + winW * 0.50f, winBot)
        path.lineTo(winCx + winW * 1.45f, floorY)
        path.lineTo(winCx - winW * 1.45f, floorY)
        path.close()
        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(147, 197, 253), (alpha * 0.26f).toInt()),
            applyAlpha(Color.rgb(253, 224, 71), (alpha * 0.12f).toInt())
        )
        canvas.drawPath(path, fillPaint)
        fillPaint.shader = null

        // Arched window glass
        rectF.set(winCx - winW / 2f, winTop, winCx + winW / 2f, winBot)
        fillPaint.color = Color.argb((alpha * 0.82f).toInt(), 76, 132, 228)
        path.reset()
        path.addRoundRect(rectF, floatArrayOf(winW / 2f, winW / 2f, winW / 2f, winW / 2f, 4f, 4f, 4f, 4f), Path.Direction.CW)
        canvas.drawPath(path, fillPaint)

        // Bright full moon inside arch
        fillPaint.color = Color.argb(alpha, 245, 250, 255)
        canvas.drawCircle(winCx, winTop + winH * 0.36f, winW * 0.22f, fillPaint)

        // Dark calm floor & soft warm golden prayer-light pool
        fillPaint.color = Color.argb(alpha, 5, 8, 15)
        canvas.drawRect(0f, floorY, wf, hf, fillPaint)
        fillPaint.shader = cachedRadial(
            winCx, floorY, minDim * 0.34f,
            applyAlpha(Color.rgb(251, 191, 36), (alpha * 0.32f).toInt()),
            Color.TRANSPARENT
        )
        rectF.set(winCx - minDim * 0.34f, floorY - minDim * 0.06f, winCx + minDim * 0.34f, floorY + minDim * 0.08f)
        canvas.drawOval(rectF, fillPaint)
        fillPaint.shader = null
    }

    private fun drawCornerViewfinderBrackets(
        canvas: Canvas,
        wf: Float,
        hf: Float,
        minDim: Float,
        accentRgb: Int,
        alpha: Int
    ) {
        val m = minDim * 0.048f
        val arm = minDim * 0.042f
        val topY = hf * 0.065f
        val botY = hf * 0.745f
        strokePaint.pathEffect = null
        strokePaint.color = applyAlpha(accentRgb, (alpha * 0.30f).toInt())
        strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.6f)
        // Top-left
        canvas.drawLine(m, topY + arm, m, topY, strokePaint)
        canvas.drawLine(m, topY, m + arm, topY, strokePaint)
        // Top-right
        canvas.drawLine(wf - m - arm, topY, wf - m, topY, strokePaint)
        canvas.drawLine(wf - m, topY, wf - m, topY + arm, strokePaint)
        // Bottom-left
        canvas.drawLine(m, botY - arm, m, botY, strokePaint)
        canvas.drawLine(m, botY, m + arm, botY, strokePaint)
        // Bottom-right
        canvas.drawLine(wf - m - arm, botY, wf - m, botY, strokePaint)
        canvas.drawLine(wf - m, botY, wf - m, botY - arm, strokePaint)
    }
}
