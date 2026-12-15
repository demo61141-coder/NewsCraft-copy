package com.example.engine

import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * 6 zero-allocation light pastel flat-vector animated stage backdrops for
 * the "নিউজ রাজনীতি" (News Politics 2D) editorial explainer category:
 *  - BG_POL_PASTEL_SKY_STAGE
 *  - BG_POL_CREAM_EDITORIAL_STAGE
 *  - BG_POL_ROSE_ALERT_STAGE
 *  - BG_POL_AMBER_SUMMIT_STAGE
 *  - BG_POL_LAVENDER_HISTORY_STAGE
 *  - BG_POL_MINT_UNITY_STAGE
 */
internal object PoliticalExplainerDioramaRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val stageRect = RectF()
    private val shadowRect = RectF()
    private val clipPath = Path()
    private val skylinePath = Path()

    private var cachedKey = ""
    private var cachedOuterShader: Shader? = null
    private var cachedCardShader: Shader? = null
    private var cachedGlowShader: Shader? = null

    fun drawPoliticalDiorama(
        canvas: Canvas,
        themeId: String,
        w: Float,
        h: Float,
        t: Float
    ): Boolean {
        return when (themeId) {
            "BG_POL_PASTEL_SKY_STAGE" -> {
                drawFramedPastelStage(
                    canvas, w, h, t,
                    outerTop = 0xFFECF4FF.toInt(), outerBot = 0xFFE8F6F1.toInt(),
                    cardTop = 0xFFDCEBFF.toInt(), cardBot = 0xFFF2FAFF.toInt(),
                    groundColor = 0xFFCEECD8.toInt(), horizonLine = 0xFFB3DEC2.toInt(),
                    skylineColor = 0x38EF6C7E.toInt(), glowColor = 0x3360A5FA.toInt(),
                    barLeft = 0xFF2563EB.toInt(), barRight = 0xFF16A34A.toInt(),
                    showSkyline = true, showDais = false, framed = true, key = "sky"
                )
                true
            }
            "BG_POL_CREAM_EDITORIAL_STAGE" -> {
                drawFramedPastelStage(
                    canvas, w, h, t,
                    outerTop = 0xFFFDFBF5.toInt(), outerBot = 0xFFF9F4E8.toInt(),
                    cardTop = 0xFFFDFBF5.toInt(), cardBot = 0xFFF8F3E7.toInt(),
                    groundColor = 0xFFEBE2CE.toInt(), horizonLine = 0xFFD6C9AD.toInt(),
                    skylineColor = 0x2294A3B8.toInt(), glowColor = 0x28F59E0B.toInt(),
                    barLeft = 0xFF16A34A.toInt(), barRight = 0xFF0F766E.toInt(),
                    showSkyline = false, showDais = false, framed = false, key = "cream"
                )
                true
            }
            "BG_POL_ROSE_ALERT_STAGE" -> {
                drawFramedPastelStage(
                    canvas, w, h, t,
                    outerTop = 0xFFFFF1F2.toInt(), outerBot = 0xFFFFF5EB.toInt(),
                    cardTop = 0xFFFEE2E5.toInt(), cardBot = 0xFFFFF4F0.toInt(),
                    groundColor = 0xFFF0D8D4.toInt(), horizonLine = 0xFFE2BEBA.toInt(),
                    skylineColor = 0x33E11D48.toInt(), glowColor = 0x26FB7185.toInt(),
                    barLeft = 0xFFE11D48.toInt(), barRight = 0xFFF97316.toInt(),
                    showSkyline = true, showDais = false, framed = true, key = "rose"
                )
                true
            }
            "BG_POL_AMBER_SUMMIT_STAGE" -> {
                drawFramedPastelStage(
                    canvas, w, h, t,
                    outerTop = 0xFFFFF7ED.toInt(), outerBot = 0xFFFEF3C7.toInt(),
                    cardTop = 0xFFFEEDD6.toInt(), cardBot = 0xFFFFF9EE.toInt(),
                    groundColor = 0xFFEED9B9.toInt(), horizonLine = 0xFFDDC097.toInt(),
                    skylineColor = 0x26D97706.toInt(), glowColor = 0x2AF59E0B.toInt(),
                    barLeft = 0xFFEA580C.toInt(), barRight = 0xFFF59E0B.toInt(),
                    showSkyline = false, showDais = true, framed = true, key = "amber"
                )
                true
            }
            "BG_POL_LAVENDER_HISTORY_STAGE" -> {
                drawFramedPastelStage(
                    canvas, w, h, t,
                    outerTop = 0xFFF3F0FF.toInt(), outerBot = 0xFFEEF2FF.toInt(),
                    cardTop = 0xFFE5DFFF.toInt(), cardBot = 0xFFF6F4FF.toInt(),
                    groundColor = 0xFFDDD6F7.toInt(), horizonLine = 0xFFC4B5FD.toInt(),
                    skylineColor = 0x286366F1.toInt(), glowColor = 0x288B5CF6.toInt(),
                    barLeft = 0xFF6366F1.toInt(), barRight = 0xFF8B5CF6.toInt(),
                    showSkyline = false, showDais = false, framed = true, key = "lav"
                )
                true
            }
            "BG_POL_MINT_UNITY_STAGE" -> {
                drawFramedPastelStage(
                    canvas, w, h, t,
                    outerTop = 0xFFECFDF5.toInt(), outerBot = 0xFFF0F9FF.toInt(),
                    cardTop = 0xFFD8F7E8.toInt(), cardBot = 0xFFF2FCF7.toInt(),
                    groundColor = 0xFFC8EBD9.toInt(), horizonLine = 0xFFA3DEC1.toInt(),
                    skylineColor = 0x2A059669.toInt(), glowColor = 0x3322C55E.toInt(),
                    barLeft = 0xFF16A34A.toInt(), barRight = 0xFF0EA5E9.toInt(),
                    showSkyline = false, showDais = false, framed = true, key = "mint"
                )
                true
            }
            else -> false
        }
    }

    @Suppress("LongParameterList")
    private fun drawFramedPastelStage(
        canvas: Canvas,
        w: Float,
        h: Float,
        t: Float,
        outerTop: Int,
        outerBot: Int,
        cardTop: Int,
        cardBot: Int,
        groundColor: Int,
        horizonLine: Int,
        skylineColor: Int,
        glowColor: Int,
        barLeft: Int,
        barRight: Int,
        showSkyline: Boolean,
        showDais: Boolean,
        framed: Boolean,
        key: String
    ) {
        val cacheId = "${key}_${w.toInt()}_${h.toInt()}"
        val marginX = if (framed) w * 0.042f else 0f
        val topY = if (framed) h * 0.098f else 0f
        val botY = if (framed) h * 0.745f else h
        val corner = if (framed) minOf(w, h) * 0.042f else 0f

        if (cachedKey != cacheId) {
            cachedKey = cacheId
            cachedOuterShader = LinearGradient(0f, 0f, w, h, outerTop, outerBot, Shader.TileMode.CLAMP)
            cachedCardShader = LinearGradient(0f, topY, 0f, botY, cardTop, cardBot, Shader.TileMode.CLAMP)
            cachedGlowShader = RadialGradient(
                w * 0.5f, h * 0.42f, minOf(w, h) * 0.55f,
                glowColor, 0x00FFFFFF, Shader.TileMode.CLAMP
            )
        }

        // Soft pastel ambient outer frame
        fillPaint.shader = cachedOuterShader
        canvas.drawRect(0f, 0f, w, h, fillPaint)

        // Subtle animated radial bloom
        fillPaint.shader = cachedGlowShader
        canvas.drawRect(0f, 0f, w, h, fillPaint)
        fillPaint.shader = null

        stageRect.set(marginX, topY, w - marginX, botY)
        if (framed) {
            // Soft outer elevation shadow beneath stage card
            shadowRect.set(stageRect.left, stageRect.top + h * 0.008f, stageRect.right, stageRect.bottom + h * 0.012f)
            fillPaint.color = 0x160F172A
            canvas.drawRoundRect(shadowRect, corner, corner, fillPaint)
        }

        canvas.save()
        if (framed) {
            clipPath.reset()
            clipPath.addRoundRect(stageRect, corner, corner, Path.Direction.CW)
            canvas.clipPath(clipPath)
        }

        // Stage sky gradient
        fillPaint.shader = cachedCardShader
        canvas.drawRect(stageRect, fillPaint)
        fillPaint.shader = null

        // Slow-drifting translucent pastel bokeh circles
        val minDim = minOf(w, h)
        for (i in 0 until 5) {
            val phase = t * (0.28f + i * 0.07f) + i * 1.4f
            val bx = stageRect.left + stageRect.width() * (0.14f + i * 0.19f) + cos(phase) * minDim * 0.025f
            val by = stageRect.top + stageRect.height() * (0.20f + (i % 3) * 0.18f) + sin(phase * 0.9f) * minDim * 0.02f
            val br = minDim * (0.048f + (i % 2) * 0.032f)
            fillPaint.color = if (i % 2 == 0) 0x26FFFFFF else 0x14D97706
            canvas.drawCircle(bx, by, br, fillPaint)
        }

        val groundY = if (framed) stageRect.top + stageRect.height() * 0.77f else h * 0.625f

        // Optional flat-vector landmark city skyline silhouette above the right horizon
        if (showSkyline) {
            val baseX = stageRect.right - stageRect.width() * 0.44f
            val drift = sin(t * 0.45f) * minDim * 0.005f
            val sx = baseX + drift
            val sw = stageRect.width() * 0.46f
            val sh = stageRect.height() * 0.145f
            fillPaint.color = skylineColor
            // Buildings + stylized dome + minaret tower
            canvas.drawRect(sx, groundY - sh * 0.62f, sx + sw * 0.14f, groundY, fillPaint)
            canvas.drawRect(sx + sw * 0.16f, groundY - sh * 0.80f, sx + sw * 0.28f, groundY, fillPaint)
            skylinePath.reset()
            skylinePath.moveTo(sx + sw * 0.30f, groundY)
            skylinePath.lineTo(sx + sw * 0.30f, groundY - sh * 0.52f)
            skylinePath.quadTo(sx + sw * 0.44f, groundY - sh * 1.08f, sx + sw * 0.58f, groundY - sh * 0.52f)
            skylinePath.lineTo(sx + sw * 0.58f, groundY)
            skylinePath.close()
            canvas.drawPath(skylinePath, fillPaint)
            canvas.drawRect(sx + sw * 0.62f, groundY - sh * 0.94f, sx + sw * 0.69f, groundY, fillPaint)
            canvas.drawRect(sx + sw * 0.72f, groundY - sh * 0.58f, sx + sw * 0.86f, groundY, fillPaint)
            canvas.drawRect(sx + sw * 0.88f, groundY - sh * 0.70f, sx + sw * 1.02f, groundY, fillPaint)
            // Soft lit window speckles
            fillPaint.color = 0x55FFFFFF
            for (b in 0..3) {
                val wx = sx + sw * (0.04f + b * 0.23f)
                canvas.drawRect(wx, groundY - sh * 0.44f, wx + sw * 0.025f, groundY - sh * 0.32f, fillPaint)
                canvas.drawRect(wx, groundY - sh * 0.26f, wx + sw * 0.025f, groundY - sh * 0.14f, fillPaint)
            }
        }

        // Ground strip
        fillPaint.color = groundColor
        canvas.drawRect(stageRect.left, groundY, stageRect.right, stageRect.bottom, fillPaint)
        strokePaint.color = horizonLine
        strokePaint.strokeWidth = maxOf(1.5f, minDim * 0.0028f)
        canvas.drawLine(stageRect.left, groundY, stageRect.right, groundY, strokePaint)

        // Optional circular conference dais on amber summit stage
        if (showDais) {
            val daisW = stageRect.width() * 0.76f
            val daisH = stageRect.height() * 0.085f
            val cx = stageRect.centerX()
            shadowRect.set(cx - daisW * 0.5f, groundY - daisH * 0.42f, cx + daisW * 0.5f, groundY + daisH * 0.58f)
            fillPaint.color = 0xFFD9BC94.toInt()
            canvas.drawOval(shadowRect, fillPaint)
            shadowRect.offset(0f, -daisH * 0.16f)
            fillPaint.color = 0xFFEAD4B4.toInt()
            canvas.drawOval(shadowRect, fillPaint)
            strokePaint.color = 0xFFC5A375.toInt()
            canvas.drawOval(shadowRect, strokePaint)
        }

        canvas.restore()

        if (framed) {
            // Hairline translucent white edge bevel around the stage card
            strokePaint.color = 0xAAFFFFFF.toInt()
            strokePaint.strokeWidth = maxOf(1.5f, minDim * 0.0025f)
            canvas.drawRoundRect(stageRect, corner, corner, strokePaint)

            // Minimal bottom animated editorial progress accent track
            val trackLeft = w * 0.085f
            val trackRight = w * 0.915f
            val trackY = h * 0.952f
            val trackH = maxOf(3f, minDim * 0.0055f)
            fillPaint.color = 0x220F172A
            shadowRect.set(trackLeft, trackY - trackH * 0.5f, trackRight, trackY + trackH * 0.5f)
            canvas.drawRoundRect(shadowRect, trackH, trackH, fillPaint)
            val progress = (0.18f + 0.68f * (0.5f - 0.5f * cos(t * (PI.toFloat() / 6f))))
            val fillRight = trackLeft + (trackRight - trackLeft) * progress
            fillPaint.color = barLeft
            shadowRect.set(trackLeft, trackY - trackH * 0.5f, fillRight, trackY + trackH * 0.5f)
            canvas.drawRoundRect(shadowRect, trackH, trackH, fillPaint)
            fillPaint.color = barRight
            shadowRect.set(trackLeft + (fillRight - trackLeft) * 0.55f, trackY - trackH * 0.5f, fillRight, trackY + trackH * 0.5f)
            canvas.drawRoundRect(shadowRect, trackH, trackH, fillPaint)
        }
    }
}
