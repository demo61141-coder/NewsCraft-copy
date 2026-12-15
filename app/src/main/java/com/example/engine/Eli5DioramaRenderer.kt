package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.abs
import kotlin.math.sin

/**
 * Full-frame animated 2D ELI5 Forest-Emerald Chalkboard Stage backdrops (`BG_ELI5_*`).
 * Zero per-frame allocations with bounded shader caches.
 */
object Eli5DioramaRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rectF = RectF()
    private val radialCache = HashMap<Long, RadialGradient>(16)
    private val linearCache = HashMap<Long, LinearGradient>(16)

    private fun getRadialGlow(cx: Float, cy: Float, radius: Float, centerCol: Int, edgeCol: Int): RadialGradient {
        val key = (cx.toInt().toLong() shl 44) xor (cy.toInt().toLong() shl 28) xor
            (radius.toInt().toLong() shl 12) xor (centerCol.toLong() and 0xFFFL) xor edgeCol.toLong()
        return radialCache[key] ?: RadialGradient(
            cx, cy, radius.coerceAtLeast(10f),
            centerCol, edgeCol, Shader.TileMode.CLAMP
        ).also {
            if (radialCache.size >= 24) radialCache.clear()
            radialCache[key] = it
        }
    }

    private fun getVerticalGradient(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 40) xor (topCol.toLong() shl 20) xor botCol.toLong()
        return linearCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (linearCache.size >= 24) linearCache.clear()
            linearCache[key] = it
        }
    }

    fun drawEli5Backdrop(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        if (!themeId.startsWith("BG_ELI5_")) return false
        val t = localMs / 1000f
        val minDim = minOf(w, h).toFloat()

        when (themeId) {
            "BG_ELI5_EMERALD_STAGE" -> drawEmeraldStage(canvas, w, h, minDim, t, alpha)
            "BG_ELI5_TIMELINE_DARK" -> drawTimelineDark(canvas, w, h, minDim, t, progress, alpha)
            "BG_ELI5_BORDER_HORIZON" -> drawBorderHorizon(canvas, w, h, minDim, t, alpha)
            "BG_ELI5_THEATER_DARK" -> drawTheaterDark(canvas, w, h, minDim, t, alpha)
            else -> drawEmeraldStage(canvas, w, h, minDim, t, alpha)
        }
        return true
    }

    private fun drawBaseRadialStage(c: Canvas, w: Int, h: Int, centerRgb: Int, edgeRgb: Int, alpha: Int) {
        val cx = w * 0.5f
        val cy = h * 0.43f
        val rad = maxOf(w, h) * 0.72f
        fillPaint.shader = getRadialGlow(
            cx, cy, rad,
            applyA(centerRgb, alpha),
            applyA(edgeRgb, alpha)
        )
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null
    }

    private fun drawDotGridAndHorizon(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, horizonY: Float, alpha: Int) {
        // Subtle chalkboard dot grid across upper stage
        fillPaint.color = Color.argb((alpha * 0.14f).toInt(), 52, 211, 153)
        val step = (minDim * 0.095f).coerceAtLeast(28f)
        var gx = step * 0.6f
        while (gx < w) {
            var gy = h * 0.14f
            while (gy < horizonY - step * 0.4f) {
                c.drawCircle(gx, gy, (minDim * 0.0024f).coerceAtLeast(1.3f), fillPaint)
                gy += step
            }
            gx += step
        }

        // Ground shadow slab below horizon
        fillPaint.shader = getVerticalGradient(
            h,
            Color.argb((alpha * 0.36f).toInt(), 5, 22, 16),
            Color.argb((alpha * 0.92f).toInt(), 2, 7, 5)
        )
        c.drawRect(0f, horizonY, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Crisp glowing forest-emerald horizon line (#1E4D3B + soft #10B981 highlight)
        strokePaint.color = Color.argb((alpha * 0.28f).toInt(), 16, 185, 129)
        strokePaint.strokeWidth = (minDim * 0.012f).coerceAtLeast(4f)
        c.drawLine(0f, horizonY, w.toFloat(), horizonY, strokePaint)

        strokePaint.color = Color.argb((alpha * 0.92f).toInt(), 30, 77, 59)
        strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2.2f)
        c.drawLine(0f, horizonY, w.toFloat(), horizonY, strokePaint)

        // Subtle ruler ticks under horizon line
        strokePaint.color = Color.argb((alpha * 0.35f).toInt(), 52, 211, 153)
        strokePaint.strokeWidth = 1.6f
        val tickStep = (minDim * 0.06f).coerceAtLeast(22f)
        val shift = ((t * 10f) % tickStep)
        var tx = -tickStep + shift
        var idx = 0
        while (tx < w) {
            val len = if (idx % 4 == 0) minDim * 0.016f else minDim * 0.009f
            c.drawLine(tx, horizonY + 3f, tx, horizonY + 3f + len, strokePaint)
            tx += tickStep
            idx++
        }
    }

    private fun drawFloatingMotes(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int, warmAmber: Boolean) {
        for (i in 0 until 12) {
            val baseX = ((i * 193 + 37) % 100) / 100f * w
            val baseY = ((i * 127 + 23) % 62) / 100f * h + h * 0.08f
            val driftY = sin(t * (0.9f + (i % 3) * 0.35f) + i) * minDim * 0.018f
            val pulse = 0.35f + 0.55f * abs(sin(t * 1.4f + i * 0.9f))
            fillPaint.color = if (warmAmber && i % 3 == 0) {
                Color.argb((alpha * 0.28f * pulse).toInt(), 245, 158, 11)
            } else {
                Color.argb((alpha * 0.24f * pulse).toInt(), 52, 211, 153)
            }
            c.drawCircle(baseX, baseY + driftY, (minDim * 0.004f).coerceAtLeast(2f), fillPaint)
        }
    }

    private fun drawEmeraldStage(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int) {
        drawBaseRadialStage(c, w, h, Color.rgb(9, 32, 24), Color.rgb(3, 10, 8), alpha)
        val horizonY = h * 0.635f
        drawDotGridAndHorizon(c, w, h, minDim, t, horizonY, alpha)
        drawFloatingMotes(c, w, h, minDim, t, alpha, warmAmber = true)
    }

    private fun drawTimelineDark(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, progress: Float, alpha: Int) {
        drawBaseRadialStage(c, w, h, Color.rgb(11, 38, 28), Color.rgb(3, 10, 8), alpha)
        val horizonY = h * 0.635f
        drawDotGridAndHorizon(c, w, h, minDim, t, horizonY, alpha)

        // Subtle timeline track bar near top & glowing year notches
        val trackY = h * 0.145f
        val leftX = w * 0.14f
        val rightX = w * 0.86f
        strokePaint.color = Color.argb((alpha * 0.32f).toInt(), 52, 211, 153)
        strokePaint.strokeWidth = (minDim * 0.0038f).coerceAtLeast(1.8f)
        c.drawLine(leftX, trackY, rightX, trackY, strokePaint)

        for (i in 0..3) {
            val nx = leftX + (rightX - leftX) * (i / 3f)
            fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 16, 185, 129)
            c.drawCircle(nx, trackY, (minDim * 0.0085f).coerceAtLeast(3.5f), fillPaint)
        }
        val activeX = leftX + (rightX - leftX) * progress.coerceIn(0f, 1f)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(activeX, trackY, (minDim * 0.0115f).coerceAtLeast(4.5f), fillPaint)

        drawFloatingMotes(c, w, h, minDim, t, alpha, warmAmber = true)
    }

    private fun drawBorderHorizon(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int) {
        drawBaseRadialStage(c, w, h, Color.rgb(10, 34, 29), Color.rgb(3, 9, 8), alpha)
        val horizonY = h * 0.635f

        // Distant flat-vector mountain silhouettes right above horizon
        path.reset()
        path.moveTo(0f, horizonY)
        path.lineTo(w * 0.16f, horizonY - h * 0.085f)
        path.lineTo(w * 0.34f, horizonY - h * 0.025f)
        path.lineTo(w * 0.56f, horizonY - h * 0.115f)
        path.lineTo(w * 0.78f, horizonY - h * 0.04f)
        path.lineTo(w * 0.92f, horizonY - h * 0.08f)
        path.lineTo(w.toFloat(), horizonY - h * 0.015f)
        path.lineTo(w.toFloat(), horizonY)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.36f).toInt(), 14, 46, 36)
        c.drawPath(path, fillPaint)

        drawDotGridAndHorizon(c, w, h, minDim, t, horizonY, alpha)

        // Subtle dashed border line right on horizon
        strokePaint.color = Color.argb((alpha * 0.42f).toInt(), 245, 158, 11)
        strokePaint.strokeWidth = 2.0f
        val dash = minDim * 0.045f
        val shift = (t * 24f) % (dash * 1.8f)
        var bx = -dash + shift
        while (bx < w) {
            c.drawLine(bx, horizonY - minDim * 0.006f, bx + dash * 0.85f, horizonY - minDim * 0.006f, strokePaint)
            bx += dash * 1.8f
        }
    }

    private fun drawTheaterDark(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int) {
        drawBaseRadialStage(c, w, h, Color.rgb(12, 34, 26), Color.rgb(3, 9, 7), alpha)
        val horizonY = h * 0.635f

        // Twin subtle overhead cinema beam cones
        val sway = sin(t * 1.1f) * w * 0.03f
        path.reset()
        path.moveTo(w * 0.25f, 0f)
        path.lineTo(w * 0.06f + sway, horizonY)
        path.lineTo(w * 0.46f + sway, horizonY)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.065f).toInt(), 245, 158, 11)
        c.drawPath(path, fillPaint)

        path.reset()
        path.moveTo(w * 0.75f, 0f)
        path.lineTo(w * 0.54f - sway, horizonY)
        path.lineTo(w * 0.94f - sway, horizonY)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.065f).toInt(), 52, 211, 153)
        c.drawPath(path, fillPaint)

        drawDotGridAndHorizon(c, w, h, minDim, t, horizonY, alpha)
        drawFloatingMotes(c, w, h, minDim, t, alpha, warmAmber = true)
    }

    private fun applyA(color: Int, alpha: Int): Int {
        val a = (Color.alpha(color) * (alpha / 255f)).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }
}
