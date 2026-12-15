package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Full-frame animated 2D Defense, Airspace & Tactical Intelligence dioramas (`BG_DEF_*`)
 * with cached shaders and zero per-frame allocations.
 */
object DefenseAeroDioramaRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rectF = RectF()
    private val shaderCache = HashMap<Long, LinearGradient>(16)

    private fun getGradient(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 42) xor (topCol.toLong() shl 20) xor botCol.toLong()
        return shaderCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (shaderCache.size >= 24) shaderCache.clear()
            shaderCache[key] = it
        }
    }

    fun drawDefenseBackdrop(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        if (!themeId.startsWith("BG_DEF_")) return false
        val t = localMs / 1000f
        val minDim = minOf(w, h).toFloat()

        when (themeId) {
            "BG_DEF_AIRSPACE_RADAR" -> drawAirspaceRadar(canvas, w, h, minDim, t, alpha)
            "BG_DEF_NIGHT_INTERCEPT" -> drawNightIntercept(canvas, w, h, minDim, t, progress, alpha)
            "BG_DEF_MARITIME_FLEET" -> drawMaritimeFleet(canvas, w, h, minDim, t, alpha)
            "BG_DEF_COMMAND_BUNKER" -> drawCommandBunker(canvas, w, h, minDim, t, alpha)
            else -> drawAirspaceRadar(canvas, w, h, minDim, t, alpha)
        }
        return true
    }

    private fun drawAirspaceRadar(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int) {
        fillPaint.shader = getGradient(h, applyA(Color.rgb(6, 20, 34), alpha), applyA(Color.rgb(4, 10, 18), alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Subtle tactical coordinate grid
        strokePaint.color = Color.argb((alpha * 0.14f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = 1.4f
        val step = minDim * 0.11f
        var x = 0f
        while (x < w) {
            c.drawLine(x, 0f, x, h.toFloat(), strokePaint)
            x += step
        }
        var y = 0f
        while (y < h) {
            c.drawLine(0f, y, w.toFloat(), y, strokePaint)
            y += step
        }

        // Giant concentric radar sweep
        val cx = w * 0.5f
        val cy = h * 0.44f
        val maxR = minDim * 0.42f
        strokePaint.color = Color.argb((alpha * 0.30f).toInt(), 34, 211, 238)
        strokePaint.strokeWidth = (minDim * 0.004f).coerceAtLeast(1.8f)
        for (k in 1..4) {
            c.drawCircle(cx, cy, maxR * (k / 4f), strokePaint)
        }
        c.drawLine(cx - maxR, cy, cx + maxR, cy, strokePaint)
        c.drawLine(cx, cy - maxR, cx, cy + maxR, strokePaint)

        // Sweeping beam wedge
        val sweepDeg = (t * 95f) % 360f
        rectF.set(cx - maxR, cy - maxR, cx + maxR, cy + maxR)
        fillPaint.color = Color.argb((alpha * 0.16f).toInt(), 34, 211, 238)
        c.drawArc(rectF, sweepDeg - 36f, 36f, true, fillPaint)
        val rad = sweepDeg * PI.toFloat() / 180f
        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 34, 211, 238)
        strokePaint.strokeWidth = (minDim * 0.0055f).coerceAtLeast(2f)
        c.drawLine(cx, cy, cx + cos(rad) * maxR, cy + sin(rad) * maxR, strokePaint)

        // Pulsing bogey blip
        val blipAlpha = (0.4f + 0.6f * abs(sin(t * 4.5f)))
        fillPaint.color = Color.argb((alpha * blipAlpha).toInt(), 239, 68, 68)
        c.drawCircle(cx + maxR * 0.44f, cy - maxR * 0.38f, minDim * 0.015f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.65f).toInt(), 239, 68, 68)
        c.drawCircle(cx + maxR * 0.44f, cy - maxR * 0.38f, minDim * (0.025f + 0.02f * blipAlpha), strokePaint)
    }

    private fun drawNightIntercept(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, progress: Float, alpha: Int) {
        fillPaint.shader = getGradient(h, applyA(Color.rgb(9, 14, 34), alpha), applyA(Color.rgb(16, 8, 20), alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // High-altitude stars
        fillPaint.color = Color.argb((alpha * 0.48f).toInt(), 226, 232, 240)
        for (i in 0 until 18) {
            val sx = ((i * 197 + 41) % 100) / 100f * w
            val sy = ((i * 131 + 19) % 58) / 100f * h
            val r = if (i % 3 == 0) 2.6f else 1.5f
            c.drawCircle(sx, sy, r, fillPaint)
        }

        // Sweeping ground searchlights
        for (i in 0..2) {
            val bx = w * (0.18f + i * 0.32f)
            val sway = sin(t * (1.6f + i * 0.4f) + i) * w * 0.20f
            path.reset()
            path.moveTo(bx - minDim * 0.02f, h * 0.96f)
            path.lineTo(bx + sway - minDim * 0.14f, h * 0.10f)
            path.lineTo(bx + sway + minDim * 0.14f, h * 0.10f)
            path.lineTo(bx + minDim * 0.02f, h * 0.96f)
            path.close()
            fillPaint.color = Color.argb((alpha * 0.085f).toInt(), 125, 211, 252)
            c.drawPath(path, fillPaint)
        }

        // Horizon cloud ridge & airbase skyline
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 8, 12, 22)
        c.drawRect(0f, h * 0.78f, w.toFloat(), h.toFloat(), fillPaint)
        strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 239, 68, 68)
        strokePaint.strokeWidth = 2.2f
        val dashW = minDim * 0.08f
        val dashShift = (progress * w * 0.4f) % (dashW * 2f)
        var rx = -dashW + dashShift
        while (rx < w) {
            c.drawLine(rx, h * 0.86f, rx + dashW * 0.7f, h * 0.86f, strokePaint)
            rx += dashW * 1.4f
        }
    }

    private fun drawMaritimeFleet(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int) {
        fillPaint.shader = getGradient(h, applyA(Color.rgb(10, 32, 58), alpha), applyA(Color.rgb(5, 16, 30), alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Horizon radar arc
        strokePaint.color = Color.argb((alpha * 0.25f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = 2f
        c.drawLine(0f, h * 0.62f, w.toFloat(), h * 0.62f, strokePaint)

        // Deep sea animated waves
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 7, 26, 46)
        c.drawRect(0f, h * 0.62f, w.toFloat(), h.toFloat(), fillPaint)

        strokePaint.color = Color.argb((alpha * 0.35f).toInt(), 125, 211, 252)
        strokePaint.strokeWidth = (minDim * 0.005f).coerceAtLeast(2f)
        for (row in 0..3) {
            val baseY = h * (0.68f + row * 0.075f)
            val shift = sin(t * (2.2f + row * 0.3f) + row) * w * 0.04f
            var wx = -w * 0.1f + shift
            while (wx < w * 1.1f) {
                c.drawLine(wx, baseY, wx + w * 0.18f, baseY, strokePaint)
                wx += w * 0.28f
            }
        }
    }

    private fun drawCommandBunker(c: Canvas, w: Int, h: Int, minDim: Float, t: Float, alpha: Int) {
        fillPaint.shader = getGradient(h, applyA(Color.rgb(15, 23, 38), alpha), applyA(Color.rgb(6, 9, 16), alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Tactical screen grid behind command bunker
        val margin = w * 0.08f
        rectF.set(margin, h * 0.14f, w - margin, h * 0.72f)
        fillPaint.color = Color.argb((alpha * 0.42f).toInt(), 8, 16, 28)
        c.drawRoundRect(rectF, minDim * 0.02f, minDim * 0.02f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.35f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = 2f
        c.drawRoundRect(rectF, minDim * 0.02f, minDim * 0.02f, strokePaint)

        // Pulsing status nodes across command screen
        for (i in 0..4) {
            val nx = w * (0.20f + i * 0.15f)
            val ny = h * (0.26f + ((i * 37) % 30) / 100f)
            val p = 0.5f + 0.5f * sin(t * 4f + i)
            fillPaint.color = Color.argb((alpha * p).toInt(), 34, 211, 238)
            c.drawCircle(nx, ny, minDim * 0.011f, fillPaint)
        }
    }

    private fun applyA(color: Int, alpha: Int): Int {
        val a = (Color.alpha(color) * (alpha / 255f)).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }
}
