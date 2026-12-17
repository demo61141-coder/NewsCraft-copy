package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.TextPaint
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Multi-Pass Broadcast Cinema Compositor.
 * Adds volumetric studio lighting, 3D receding perspective floor grids, depth-layered
 * drifting light particles/bokeh, anamorphic lens streaks, and corner telemetry HUD polish
 * across both real-time Compose preview and 1080p MP4 export.
 */
object BroadcastCinemaCompositor {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)
    private val rectF = RectF()

    private val radialCache = HashMap<Long, RadialGradient>(24)
    private val linearCache = HashMap<Long, LinearGradient>(24)

    fun isLightOrganicTheme(sceneThemeId: String): Boolean {
        val u = sceneThemeId.uppercase()
        return u.contains("CREAM") ||
            u.contains("WARM") ||
            u.contains("WHITE") ||
            u.contains("PAPER") ||
            u.contains("PARCHMENT") ||
            u.contains("MEADOW") ||
            u.contains("SKY")
    }

    private fun resolveAccentPalette(sceneThemeId: String, primaryColor: Int, accentColor: Int): Triple<Int, Int, Int> {
        val u = sceneThemeId.uppercase()
        return when {
            u.contains("BREAKING") || u.contains("CRIME") || u.contains("PROTEST") || u.contains("WAR") ->
                Triple(Color.rgb(239, 68, 68), Color.rgb(245, 158, 11), Color.rgb(56, 189, 248))
            u.contains("DEF") || u.contains("RADAR") || u.contains("CYBER") || u.contains("TECH") ->
                Triple(Color.rgb(16, 185, 129), Color.rgb(34, 211, 238), Color.rgb(14, 165, 233))
            u.contains("STORY") || u.contains("ISLAM") || u.contains("DOC") ->
                Triple(Color.rgb(245, 158, 11), Color.rgb(251, 191, 36), Color.rgb(94, 234, 212))
            u.contains("POL") ->
                Triple(Color.rgb(59, 130, 246), Color.rgb(249, 115, 22), Color.rgb(250, 204, 21))
            else -> Triple(primaryColor, accentColor, Color.rgb(56, 189, 248))
        }
    }

    fun drawStageAtmosphere(
        canvas: Canvas,
        w: Int,
        h: Int,
        sceneThemeId: String,
        localMs: Long,
        progress: Float,
        primaryColor: Int,
        accentColor: Int,
        alpha: Int,
        monoFace: Typeface
    ) {
        if (alpha <= 4 || w <= 8 || h <= 8) return
        val minDim = minOf(w, h).toFloat()
        val t = localMs / 1000f
        val organicLight = isLightOrganicTheme(sceneThemeId)
        val (colA, colB, colC) = resolveAccentPalette(sceneThemeId, primaryColor, accentColor)

        // 1. Volumetric key spotlight + warm/cool rim gradient wash
        val keyCx = w * (0.28f + 0.08f * sin(t * 0.55f))
        val keyCy = h * 0.24f
        val keyRadius = maxOf(w, h) * 0.68f
        val keyCore = Color.argb(
            (alpha * if (organicLight) 0.16f else 0.20f).toInt().coerceIn(0, 255),
            Color.red(colB), Color.green(colB), Color.blue(colB)
        )
        fillPaint.shader = getRadialShader(keyCx, keyCy, keyRadius, keyCore, Color.TRANSPARENT)
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val rimCx = w * 0.80f
        val rimCy = h * 0.62f
        val rimRadius = maxOf(w, h) * 0.55f
        val rimCore = Color.argb(
            (alpha * if (organicLight) 0.10f else 0.16f).toInt().coerceIn(0, 255),
            Color.red(colC), Color.green(colC), Color.blue(colC)
        )
        fillPaint.shader = getRadialShader(rimCx, rimCy, rimRadius, rimCore, Color.TRANSPARENT)
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // 2. 3D receding perspective floor grid on dark broadcast / studio stages
        if (!organicLight) {
            drawPerspectiveFloorGrid(
                canvas = canvas,
                w = w.toFloat(),
                h = h.toFloat(),
                horizonY = h * 0.58f,
                gridColor = colC,
                alpha = (alpha * 0.22f).toInt(),
                scrollOffset = (t * 0.35f) % 1f
            )
        }

        // 3. Soft sweeping anamorphic optical light streak across upper focal third
        val streakY = h * 0.38f + sin(t * 0.9f) * (minDim * 0.025f)
        val streakHalfH = (minDim * 0.008f).coerceIn(2f, 8f)
        val streakMidCol = Color.argb(
            (alpha * if (organicLight) 0.14f else 0.22f).toInt().coerceIn(0, 255),
            Color.red(colB), Color.green(colB), Color.blue(colB)
        )
        fillPaint.shader = getLinearHorizontalFade(0f, w.toFloat(), streakMidCol)
        rectF.set(0f, streakY - streakHalfH, w.toFloat(), streakY + streakHalfH)
        canvas.drawRect(rectF, fillPaint)
        fillPaint.shader = null

        // 4. Multi-depth drifting light bokeh / floating embers
        val particleCount = 22
        for (i in 0 until particleCount) {
            val seed = (i * 2654435761L xor 0x9E3779B9L).toInt()
            val laneX = ((seed ushr 3) and 0xFF) / 255f
            val basePhase = ((seed ushr 11) and 0xFF) / 255f
            val depth = 0.35f + (((seed ushr 19) and 0x3F) / 63f) * 0.85f
            val speed = 0.055f + depth * 0.065f
            val yNorm = ((basePhase - t * speed) % 1f + 1f) % 1f
            val driftX = sin(t * (0.9f + (i % 5) * 0.22f) + i) * (minDim * 0.018f)
            val px = w * laneX + driftX
            val py = h * (0.08f + yNorm * 0.82f)
            val radius = (minDim * (0.0032f + depth * 0.0068f)).coerceIn(1.5f, 12f)
            val edgeFade = sin(yNorm * PI.toFloat()).coerceIn(0f, 1f)
            val pColor = when (i % 3) {
                0 -> colB
                1 -> colC
                else -> colA
            }
            val pAlpha = (alpha * edgeFade * (0.14f + 0.24f * (depth / 1.2f))).toInt().coerceIn(0, 255)
            if (pAlpha > 4) {
                // Soft outer halo + crisp core
                fillPaint.color = applyAlpha(pColor, (pAlpha * 0.38f).toInt())
                canvas.drawCircle(px, py, radius * 2.1f, fillPaint)
                fillPaint.color = applyAlpha(Color.WHITE, (pAlpha * 0.85f).toInt())
                canvas.drawCircle(px, py, radius * 0.55f, fillPaint)
            }
        }

        // 5. Crisp broadcast telemetry micro-bar in top-right safe band on HUD/News/Fact stages
        if (!organicLight) {
            drawTelemetryHudMicroBar(
                canvas = canvas,
                w = w,
                h = h,
                localMs = localMs,
                progress = progress,
                accentColor = colC,
                alpha = (alpha * 0.72f).toInt(),
                monoFace = monoFace
            )
        }
    }

    private fun drawPerspectiveFloorGrid(
        canvas: Canvas,
        w: Float,
        h: Float,
        horizonY: Float,
        gridColor: Int,
        alpha: Int,
        scrollOffset: Float
    ) {
        if (alpha <= 2) return
        val bottomY = h
        val floorH = (bottomY - horizonY).coerceAtLeast(10f)
        val cx = w * 0.5f

        strokePaint.strokeWidth = (minOf(w, h) * 0.0022f).coerceIn(1f, 2.2f)

        // Glowing horizon hairline
        strokePaint.color = applyAlpha(gridColor, (alpha * 1.15f).toInt().coerceAtMost(255))
        canvas.drawLine(0f, horizonY, w, horizonY, strokePaint)

        // Converging radial floor spokes
        val spokes = 12
        for (i in -spokes..spokes) {
            val topX = cx + i * (w * 0.042f)
            val botX = cx + i * (w * 0.165f)
            val edgeAtten = (1f - abs(i) / (spokes + 1f)).coerceIn(0.15f, 1f)
            strokePaint.color = applyAlpha(gridColor, (alpha * edgeAtten * 0.8f).toInt())
            canvas.drawLine(topX, horizonY, botX, bottomY, strokePaint)
        }

        // Receding horizontal grid rungs (quadratic perspective spacing)
        val rungs = 7
        for (r in 0 until rungs) {
            val u = ((r.toFloat() / rungs.toFloat()) + scrollOffset / rungs.toFloat()) % 1f
            val persp = u * u
            val ry = horizonY + floorH * persp
            strokePaint.color = applyAlpha(gridColor, (alpha * (0.25f + 0.75f * persp)).toInt())
            canvas.drawLine(0f, ry, w, ry, strokePaint)
        }
    }

    private fun drawTelemetryHudMicroBar(
        canvas: Canvas,
        w: Int,
        h: Int,
        localMs: Long,
        progress: Float,
        accentColor: Int,
        alpha: Int,
        monoFace: Typeface
    ) {
        if (alpha <= 6) return
        val minDim = minOf(w, h).toFloat()
        val rightX = w * 0.962f
        val barTop = h * 0.155f
        val barW = (minDim * 0.008f).coerceIn(3f, 7f)
        val gap = (minDim * 0.006f).coerceIn(2f, 5f)
        val eqBars = 6
        val eqTotalW = eqBars * barW + (eqBars - 1) * gap
        val t = localMs / 1000f

        for (i in 0 until eqBars) {
            val level = 0.25f + 0.75f * abs(sin(t * (3.2f + i * 0.8f) + i * 0.9f))
            val maxH = minDim * 0.028f
            val bh = maxH * level
            val bx = rightX - eqTotalW + i * (barW + gap)
            val by = barTop + (maxH - bh)
            rectF.set(bx, by, bx + barW, barTop + maxH)
            fillPaint.color = applyAlpha(accentColor, (alpha * 0.82f).toInt())
            canvas.drawRoundRect(rectF, barW * 0.4f, barW * 0.4f, fillPaint)
        }

        val totalSec = (localMs / 1000L).toInt()
        val mm = (totalSec / 60).toString().padStart(2, '0')
        val ss = (totalSec % 60).toString().padStart(2, '0')
        val ff = ((localMs % 1000L) / 33L).toString().padStart(2, '0')
        val pct = (progress * 100f).toInt().coerceIn(0, 100)
        val hudText = "HD • $mm:$ss:$ff • $pct%"

        textPaint.typeface = monoFace
        textPaint.textSize = (minDim * 0.019f).coerceIn(8.5f, 19f)
        textPaint.textAlign = Paint.Align.RIGHT
        textPaint.color = applyAlpha(Color.rgb(226, 232, 240), (alpha * 0.78f).toInt())
        canvas.drawText(hudText, rightX, barTop + minDim * 0.052f, textPaint)
    }

    /**
     * Multi-stop radial corner optical vignette so every scene (including footage & 2D animation)
     * has cinematic studio lens depth without darkening the focal center.
     */
    fun drawCinemaRadialVignette(canvas: Canvas, w: Int, h: Int) {
        if (w <= 8 || h <= 8) return
        val cx = w * 0.5f
        val cy = h * 0.46f
        val radius = maxOf(w, h) * 0.76f
        val key = (w.toLong() shl 16) xor h.toLong() xor 0x3A91L
        val shader = radialCache[key] ?: RadialGradient(
            cx, cy, radius,
            intArrayOf(
                Color.TRANSPARENT,
                Color.TRANSPARENT,
                Color.argb(65, 4, 8, 16),
                Color.argb(155, 4, 7, 14)
            ),
            floatArrayOf(0f, 0.54f, 0.82f, 1f),
            Shader.TileMode.CLAMP
        ).also {
            if (radialCache.size >= 24) radialCache.clear()
            radialCache[key] = it
        }
        fillPaint.shader = shader
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null
    }

    private fun getRadialShader(cx: Float, cy: Float, radius: Float, innerCol: Int, outerCol: Int): RadialGradient {
        val key = ((cx.toInt().toLong() and 0xFFF) shl 44) xor
            ((cy.toInt().toLong() and 0xFFF) shl 32) xor
            ((radius.toInt().toLong() and 0xFFF) shl 20) xor
            (innerCol.toLong() and 0xFFFFFL)
        return radialCache[key] ?: RadialGradient(
            cx, cy, radius.coerceAtLeast(4f),
            innerCol, outerCol, Shader.TileMode.CLAMP
        ).also {
            if (radialCache.size >= 24) radialCache.clear()
            radialCache[key] = it
        }
    }

    private fun getLinearHorizontalFade(left: Float, right: Float, midCol: Int): LinearGradient {
        val key = ((right - left).toLong() shl 24) xor midCol.toLong()
        return linearCache[key] ?: LinearGradient(
            left, 0f, right, 0f,
            intArrayOf(Color.TRANSPARENT, midCol, Color.WHITE.let { applyAlpha(it, Color.alpha(midCol)) }, midCol, Color.TRANSPARENT),
            floatArrayOf(0f, 0.25f, 0.5f, 0.75f, 1f),
            Shader.TileMode.CLAMP
        ).also {
            if (linearCache.size >= 24) linearCache.clear()
            linearCache[key] = it
        }
    }

    private fun applyAlpha(color: Int, alpha: Int): Int {
        val a = (Color.alpha(color) * (alpha.coerceIn(0, 255) / 255f)).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }
}
