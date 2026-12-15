package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.text.TextPaint
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * 16 Advanced Analytical, Storytelling, Flowchart, KPI & Documentary 2D Animated Shapes (`ADV_*`).
 * Reuses pre-allocated Paint/Path/RectF instances so 60fps rendering produces zero GC pressure.
 */
object AnimatedStickerAdvancedShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val outlinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val accentStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawAdvancedShape(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        outlinePaint.color = Color.argb(alpha, 9, 17, 14)
        outlinePaint.strokeWidth = (r * 0.042f).coerceAtLeast(2.2f)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD

        when (kind) {
            AnimatedStickerKind.ADV_FUNNEL_CONVERSION -> drawFunnelConversion(c, r, t, alpha)
            AnimatedStickerKind.ADV_CAUSE_EFFECT_DOMINO -> drawCauseEffectDomino(c, r, t, alpha)
            AnimatedStickerKind.ADV_FLOWCHART_DECISION -> drawFlowchartDecision(c, r, t, alpha)
            AnimatedStickerKind.ADV_KPI_SPEEDOMETER -> drawKpiSpeedometer(c, r, t, alpha, labelText)
            AnimatedStickerKind.ADV_VENN_OVERLAP_2D -> drawVennOverlap(c, r, t, alpha)
            AnimatedStickerKind.ADV_BAR_RACE_COMPARE -> drawBarRaceCompare(c, r, t, alpha)
            AnimatedStickerKind.ADV_PIPELINE_STAGES -> drawPipelineStages(c, r, t, alpha)
            AnimatedStickerKind.ADV_PYRAMID_HIERARCHY -> drawPyramidHierarchy(c, r, t, alpha)
            AnimatedStickerKind.ADV_GEO_PIN_RADAR -> drawGeoPinRadar(c, r, t, alpha)
            AnimatedStickerKind.ADV_PERSONA_QUOTE_SPLIT -> drawPersonaQuoteSplit(c, r, t, alpha, labelText)
            AnimatedStickerKind.ADV_BEFORE_AFTER_SLIDER -> drawBeforeAfterSlider(c, r, t, alpha)
            AnimatedStickerKind.ADV_RISK_MATRIX_GRID -> drawRiskMatrixGrid(c, r, t, alpha)
            AnimatedStickerKind.ADV_SUPPLY_CHAIN_NODES -> drawSupplyChainNodes(c, r, t, alpha)
            AnimatedStickerKind.ADV_TIMELINE_MILESTONES_4 -> drawTimelineMilestones4(c, r, t, alpha)
            AnimatedStickerKind.ADV_ALERT_BROADCAST_HUB -> drawAlertBroadcastHub(c, r, t, alpha)
            AnimatedStickerKind.ADV_AI_CORE_SYNAPSE -> drawAiCoreSynapse(c, r, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawFunnelConversion(c: Canvas, r: Float, t: Float, alpha: Int) {
        val tiers = listOf(
            Triple(-r * 0.56f, r * 0.56f, Color.argb(alpha, 56, 189, 248)),
            Triple(-r * 0.42f, r * 0.42f, Color.argb(alpha, 16, 185, 129)),
            Triple(-r * 0.27f, r * 0.27f, Color.argb(alpha, 245, 158, 11)),
            Triple(-r * 0.14f, r * 0.14f, Color.argb(alpha, 239, 68, 68))
        )
        for (i in tiers.indices) {
            val y0 = -r * 0.48f + i * r * 0.24f
            val y1 = y0 + r * 0.19f
            val halfTop = tiers[i].first.let { abs(it) }
            val halfBot = (halfTop - r * 0.11f).coerceAtLeast(r * 0.08f)
            fillPaint.color = tiers[i].third
            path.reset()
            path.moveTo(-halfTop, y0)
            path.lineTo(halfTop, y0)
            path.lineTo(halfBot, y1)
            path.lineTo(-halfBot, y1)
            path.close()
            c.drawPath(path, fillPaint)
            c.drawPath(path, outlinePaint)
        }
        val dropY = ((t * 0.85f) % 1f) * r * 0.96f - r * 0.52f
        fillPaint.color = Color.argb(alpha, 253, 224, 71)
        c.drawCircle(sin(t * 6f) * r * 0.06f, dropY, r * 0.075f, fillPaint)
        c.drawCircle(sin(t * 6f) * r * 0.06f, dropY, r * 0.075f, outlinePaint)
    }

    private fun drawCauseEffectDomino(c: Canvas, r: Float, t: Float, alpha: Int) {
        val phase = (t * 0.7f) % 1f
        val colors = intArrayOf(
            Color.argb(alpha, 239, 68, 68),
            Color.argb(alpha, 245, 158, 11),
            Color.argb(alpha, 56, 189, 248),
            Color.argb(alpha, 16, 185, 129)
        )
        for (i in 0 until 4) {
            val bx = -r * 0.44f + i * r * 0.29f
            val hitT = ((phase - i * 0.16f) * 3.2f).coerceIn(0f, 1f)
            val tilt = hitT * 36f
            c.save()
            c.translate(bx, r * 0.34f)
            c.rotate(tilt)
            fillPaint.color = colors[i]
            rectF.set(-r * 0.09f, -r * 0.62f, r * 0.09f, 0f)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
            fillPaint.color = Color.argb(alpha, 255, 255, 255)
            c.drawCircle(0f, -r * 0.44f, r * 0.03f, fillPaint)
            c.drawCircle(0f, -r * 0.18f, r * 0.03f, fillPaint)
            c.restore()
        }
        c.drawLine(-r * 0.60f, r * 0.36f, r * 0.62f, r * 0.36f, outlinePaint)
    }

    private fun drawFlowchartDecision(c: Canvas, r: Float, t: Float, alpha: Int) {
        accentStroke.color = Color.argb(alpha, 148, 163, 184)
        accentStroke.strokeWidth = r * 0.045f
        c.drawLine(0f, -r * 0.22f, -r * 0.38f, r * 0.22f, accentStroke)
        c.drawLine(0f, -r * 0.22f, r * 0.38f, r * 0.22f, accentStroke)

        // Decision diamond at top
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(0f, -r * 0.56f)
        path.lineTo(r * 0.30f, -r * 0.26f)
        path.lineTo(0f, r * 0.04f)
        path.lineTo(-r * 0.30f, -r * 0.26f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Active path pulse
        val pickRight = sin(t * 2.4f) >= 0f
        fillPaint.color = if (!pickRight) Color.argb(alpha, 16, 185, 129) else Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.56f, r * 0.18f, -r * 0.16f, r * 0.48f)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, outlinePaint)

        fillPaint.color = if (pickRight) Color.argb(alpha, 239, 68, 68) else Color.argb(alpha, 51, 65, 85)
        rectF.set(r * 0.16f, r * 0.18f, r * 0.56f, r * 0.48f)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, outlinePaint)

        textPaint.color = Color.argb(alpha, 255, 255, 255)
        textPaint.textSize = r * 0.16f
        c.drawText("?", 0f, -r * 0.20f, textPaint)
    }

    private fun drawKpiSpeedometer(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        accentStroke.strokeWidth = r * 0.14f
        rectF.set(-r * 0.54f, -r * 0.44f, r * 0.54f, r * 0.64f)
        accentStroke.color = Color.argb(alpha, 16, 185, 129)
        c.drawArc(rectF, 180f, 60f, false, accentStroke)
        accentStroke.color = Color.argb(alpha, 245, 158, 11)
        c.drawArc(rectF, 240f, 60f, false, accentStroke)
        accentStroke.color = Color.argb(alpha, 239, 68, 68)
        c.drawArc(rectF, 300f, 60f, false, accentStroke)

        // Needle sweep
        val angleDeg = -80f + (0.5f + 0.5f * sin(t * 2.5f)) * 160f
        c.save()
        c.translate(0f, r * 0.12f)
        c.rotate(angleDeg)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        path.reset()
        path.moveTo(-r * 0.045f, 0f)
        path.lineTo(0f, -r * 0.44f)
        path.lineTo(r * 0.045f, 0f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)
        c.restore()

        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.12f, r * 0.09f, fillPaint)
        c.drawCircle(0f, r * 0.12f, r * 0.09f, outlinePaint)

        if (labelText.isNotBlank()) {
            textPaint.color = Color.argb(alpha, 248, 250, 252)
            textPaint.textSize = r * 0.16f
            c.drawText(labelText.take(10), 0f, r * 0.42f, textPaint)
        }
    }

    private fun drawVennOverlap(c: Canvas, r: Float, t: Float, alpha: Int) {
        val shift = sin(t * 2.6f) * r * 0.05f
        fillPaint.color = Color.argb((alpha * 0.72f).toInt(), 56, 189, 248)
        c.drawCircle(-r * 0.22f + shift, 0f, r * 0.38f, fillPaint)
        c.drawCircle(-r * 0.22f + shift, 0f, r * 0.38f, outlinePaint)

        fillPaint.color = Color.argb((alpha * 0.72f).toInt(), 16, 185, 129)
        c.drawCircle(r * 0.22f - shift, 0f, r * 0.38f, fillPaint)
        c.drawCircle(r * 0.22f - shift, 0f, r * 0.38f, outlinePaint)

        // Glowing center core
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.12f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.12f, outlinePaint)
    }

    private fun drawBarRaceCompare(c: Canvas, r: Float, t: Float, alpha: Int) {
        val wave = 0.5f + 0.5f * sin(t * 2.4f)
        val widths = floatArrayOf(0.88f, 0.52f + 0.30f * wave, 0.44f, 0.32f + 0.22f * (1f - wave))
        val colors = intArrayOf(
            Color.argb(alpha, 16, 185, 129),
            Color.argb(alpha, 245, 158, 11),
            Color.argb(alpha, 56, 189, 248),
            Color.argb(alpha, 244, 63, 94)
        )
        for (i in 0 until 4) {
            val y = -r * 0.42f + i * r * 0.23f
            fillPaint.color = colors[i]
            rectF.set(-r * 0.54f, y, -r * 0.54f + r * 1.06f * widths[i], y + r * 0.15f)
            c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
            c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)
        }
        c.drawLine(-r * 0.54f, -r * 0.50f, -r * 0.54f, r * 0.52f, outlinePaint)
    }

    private fun drawPipelineStages(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.drawLine(-r * 0.52f, 0f, r * 0.52f, 0f, outlinePaint)
        val activeIdx = ((t * 2.2f).toInt()) % 4
        val colors = intArrayOf(
            Color.argb(alpha, 56, 189, 248),
            Color.argb(alpha, 16, 185, 129),
            Color.argb(alpha, 245, 158, 11),
            Color.argb(alpha, 168, 85, 247)
        )
        for (i in 0 until 4) {
            val cx = -r * 0.48f + i * r * 0.32f
            val rad = if (i == activeIdx) r * 0.16f else r * 0.12f
            fillPaint.color = colors[i]
            c.drawCircle(cx, 0f, rad, fillPaint)
            c.drawCircle(cx, 0f, rad, outlinePaint)
            textPaint.color = Color.argb(alpha, 255, 255, 255)
            textPaint.textSize = r * 0.12f
            c.drawText("${i + 1}", cx, r * 0.04f, textPaint)
        }
    }

    private fun drawPyramidHierarchy(c: Canvas, r: Float, t: Float, alpha: Int) {
        val active = ((t * 1.8f).toInt()) % 4
        val colors = intArrayOf(
            Color.argb(alpha, 239, 68, 68),
            Color.argb(alpha, 245, 158, 11),
            Color.argb(alpha, 56, 189, 248),
            Color.argb(alpha, 16, 185, 129)
        )
        for (i in 0 until 4) {
            val y0 = -r * 0.54f + i * r * 0.27f
            val y1 = y0 + r * 0.22f
            val topW = i * r * 0.14f
            val botW = (i + 1) * r * 0.14f
            val pop = if (i == active) r * 0.03f else 0f
            fillPaint.color = colors[i]
            path.reset()
            path.moveTo(-topW - pop, y0)
            path.lineTo(topW + pop, y0)
            path.lineTo(botW + pop, y1)
            path.lineTo(-botW - pop, y1)
            path.close()
            c.drawPath(path, fillPaint)
            c.drawPath(path, outlinePaint)
        }
    }

    private fun drawGeoPinRadar(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Map base card
        fillPaint.color = Color.argb(alpha, 15, 76, 58)
        rectF.set(-r * 0.58f, -r * 0.22f, r * 0.58f, r * 0.50f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)

        // Pulsing radar wave on map
        val wave = (t * 1.4f) % 1f
        accentStroke.color = Color.argb((alpha * (1f - wave)).toInt(), 52, 211, 153)
        accentStroke.strokeWidth = r * 0.035f
        c.drawCircle(0f, r * 0.16f, r * (0.08f + wave * 0.34f), accentStroke)

        // Bouncing pin marker
        val bob = abs(sin(t * 4.5f)) * r * 0.10f
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, -r * 0.22f - bob, r * 0.22f, fillPaint)
        c.drawCircle(0f, -r * 0.22f - bob, r * 0.22f, outlinePaint)
        path.reset()
        path.moveTo(-r * 0.16f, -r * 0.12f - bob)
        path.lineTo(r * 0.16f, -r * 0.12f - bob)
        path.lineTo(0f, r * 0.14f - bob)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(0f, -r * 0.22f - bob, r * 0.08f, fillPaint)
    }

    private fun drawPersonaQuoteSplit(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        val bob = sin(t * 3.2f) * r * 0.03f
        // Speaker bust left
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(-r * 0.32f, -r * 0.14f + bob, r * 0.16f, fillPaint)
        c.drawCircle(-r * 0.32f, -r * 0.14f + bob, r * 0.16f, outlinePaint)
        fillPaint.color = Color.argb(alpha, 30, 64, 54)
        rectF.set(-r * 0.52f, r * 0.04f + bob, -r * 0.12f, r * 0.44f + bob)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)

        // Speech bubble right
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.04f, -r * 0.42f, r * 0.58f, r * 0.14f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)

        // Equalizer quote lines
        accentStroke.color = Color.argb(alpha, 16, 185, 129)
        accentStroke.strokeWidth = r * 0.04f
        c.drawLine(r * 0.08f, -r * 0.24f, r * 0.46f, -r * 0.24f, accentStroke)
        c.drawLine(r * 0.08f, -r * 0.10f, r * 0.38f, -r * 0.10f, accentStroke)
        if (labelText.isNotBlank()) {
            textPaint.color = Color.argb(alpha, 15, 23, 42)
            textPaint.textSize = r * 0.11f
            c.drawText(labelText.take(10), r * 0.27f, r * 0.04f, textPaint)
        }
    }

    private fun drawBeforeAfterSlider(c: Canvas, r: Float, t: Float, alpha: Int) {
        val divider = sin(t * 2.2f) * r * 0.26f
        // Left half (before - coral)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        rectF.set(-r * 0.56f, -r * 0.40f, divider, r * 0.40f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, outlinePaint)

        // Right half (after - emerald)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(divider, -r * 0.40f, r * 0.56f, r * 0.40f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, outlinePaint)

        // Center slider handle
        accentStroke.color = Color.argb(alpha, 255, 255, 255)
        accentStroke.strokeWidth = r * 0.045f
        c.drawLine(divider, -r * 0.48f, divider, r * 0.48f, accentStroke)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(divider, 0f, r * 0.11f, fillPaint)
        c.drawCircle(divider, 0f, r * 0.11f, outlinePaint)
    }

    private fun drawRiskMatrixGrid(c: Canvas, r: Float, t: Float, alpha: Int) {
        val activeRow = ((t * 2f).toInt()) % 3
        val activeCol = ((t * 3f).toInt()) % 3
        for (row in 0..2) {
            for (col in 0..2) {
                val x0 = -r * 0.46f + col * r * 0.32f
                val y0 = -r * 0.46f + row * r * 0.32f
                val score = (2 - row) + col
                fillPaint.color = when {
                    score >= 3 -> Color.argb(alpha, 239, 68, 68)
                    score >= 2 -> Color.argb(alpha, 245, 158, 11)
                    else -> Color.argb(alpha, 16, 185, 129)
                }
                rectF.set(x0, y0, x0 + r * 0.28f, y0 + r * 0.28f)
                c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
                c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)
                if (row == activeRow && col == activeCol) {
                    accentStroke.color = Color.argb(alpha, 255, 255, 255)
                    accentStroke.strokeWidth = r * 0.04f
                    c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, accentStroke)
                }
            }
        }
    }

    private fun drawSupplyChainNodes(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pts = arrayOf(
            0f to -r * 0.42f,
            r * 0.44f to 0f,
            0f to r * 0.42f,
            -r * 0.44f to 0f
        )
        accentStroke.color = Color.argb(alpha, 148, 163, 184)
        accentStroke.strokeWidth = r * 0.04f
        c.drawCircle(0f, 0f, r * 0.42f, accentStroke)

        val colors = intArrayOf(
            Color.argb(alpha, 56, 189, 248),
            Color.argb(alpha, 245, 158, 11),
            Color.argb(alpha, 16, 185, 129),
            Color.argb(alpha, 168, 85, 247)
        )
        for (i in pts.indices) {
            fillPaint.color = colors[i]
            c.drawCircle(pts[i].first, pts[i].second, r * 0.14f, fillPaint)
            c.drawCircle(pts[i].first, pts[i].second, r * 0.14f, outlinePaint)
        }
        val a = t * 2.2f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(cos(a) * r * 0.42f, sin(a) * r * 0.42f, r * 0.08f, fillPaint)
    }

    private fun drawTimelineMilestones4(c: Canvas, r: Float, t: Float, alpha: Int) {
        accentStroke.color = Color.argb(alpha, 56, 189, 248)
        accentStroke.strokeWidth = r * 0.055f
        c.drawLine(-r * 0.56f, 0f, r * 0.56f, 0f, accentStroke)

        val cursor = ((t * 0.65f) % 1f)
        val dotX = -r * 0.52f + cursor * r * 1.04f
        for (i in 0 until 4) {
            val nx = -r * 0.48f + i * r * 0.32f
            val reached = dotX >= nx - r * 0.04f
            fillPaint.color = if (reached) Color.argb(alpha, 16, 185, 129) else Color.argb(alpha, 51, 65, 85)
            c.drawCircle(nx, 0f, r * 0.11f, fillPaint)
            c.drawCircle(nx, 0f, r * 0.11f, outlinePaint)
            val cardY = if (i % 2 == 0) -r * 0.36f else r * 0.16f
            fillPaint.color = Color.argb(alpha, 248, 250, 252)
            rectF.set(nx - r * 0.14f, cardY, nx + r * 0.14f, cardY + r * 0.20f)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
        }
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(dotX, 0f, r * 0.075f, fillPaint)
    }

    private fun drawAlertBroadcastHub(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Tower triangle
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        path.reset()
        path.moveTo(0f, -r * 0.22f)
        path.lineTo(r * 0.24f, r * 0.50f)
        path.lineTo(-r * 0.24f, r * 0.50f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Beacon core
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, -r * 0.24f, r * 0.11f, fillPaint)
        c.drawCircle(0f, -r * 0.24f, r * 0.11f, outlinePaint)

        // Expanding waves
        for (k in 0..1) {
            val p = (t * 1.4f + k * 0.5f) % 1f
            accentStroke.color = Color.argb((alpha * (1f - p)).toInt(), 245, 158, 11)
            accentStroke.strokeWidth = r * 0.042f
            val rad = r * (0.18f + p * 0.42f)
            c.drawCircle(0f, -r * 0.24f, rad, accentStroke)
        }
    }

    private fun drawAiCoreSynapse(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Outer hexagon core
        fillPaint.color = Color.argb(alpha, 99, 102, 241)
        path.reset()
        for (i in 0 until 6) {
            val a = i * (PI.toFloat() / 3f) + t * 0.4f
            val px = cos(a) * r * 0.34f
            val py = sin(a) * r * 0.34f
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // 6 synaptic spokes + orbiting nodes
        accentStroke.color = Color.argb(alpha, 56, 189, 248)
        accentStroke.strokeWidth = r * 0.036f
        for (i in 0 until 6) {
            val a = i * (PI.toFloat() / 3f) - t * 0.6f
            val ox = cos(a) * r * 0.56f
            val oy = sin(a) * r * 0.56f
            c.drawLine(0f, 0f, ox, oy, accentStroke)
            fillPaint.color = if (i % 2 == 0) Color.argb(alpha, 52, 211, 153) else Color.argb(alpha, 250, 204, 21)
            c.drawCircle(ox, oy, r * 0.085f, fillPaint)
            c.drawCircle(ox, oy, r * 0.085f, outlinePaint)
        }
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(0f, 0f, r * 0.13f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.13f, outlinePaint)
    }
}
