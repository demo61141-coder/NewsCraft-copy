package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/**
 * 8 Soft Reference-Style Broadcast Explainer 2D Dioramas + 6 Soft Matte Backdrops (`BG_SOFT_REF_*`)
 * with gentle pastel-slate palettes, smooth bezier shapes, and zero-allocation Canvas drawing.
 */
object SoftExplainerDioramaShapes {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val dashStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        pathEffect = DashPathEffect(floatArrayOf(10f, 8f), 0f)
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }
    private val rect = RectF()
    private val path = Path()
    private val bgShaderCache = HashMap<Long, LinearGradient>(24)

    private fun aColor(rgb: Int, alpha: Int, factor: Float = 1f): Int {
        val a = (alpha * factor).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
    }

    private fun getGradient(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 44) xor (topCol.toLong() shl 22) xor botCol.toLong()
        return bgShaderCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(), topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (bgShaderCache.size >= 32) bgShaderCache.clear()
            bgShaderCache[key] = it
        }
    }

    /**
     * Full-screen soft pastel/matte studio backdrops (`BG_SOFT_REF_*`).
     */
    fun drawSoftBackdrop(
        c: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        val t = localMs / 1000f
        val minDim = minOf(w, h).toFloat()
        val (topCol, botCol, blobCol, accentCol, mode) = when (themeId) {
            "BG_SOFT_REF_TEAL_MIST" -> arrayOf(
                Color.rgb(19, 44, 54), Color.rgb(11, 25, 34),
                Color.rgb(94, 234, 212), Color.rgb(125, 211, 252), 0
            )
            "BG_SOFT_REF_CREAM_PAPER" -> arrayOf(
                Color.rgb(245, 239, 228), Color.rgb(231, 222, 206),
                Color.rgb(217, 119, 6), Color.rgb(15, 118, 110), 1
            )
            "BG_SOFT_REF_SLATE_CORAL" -> arrayOf(
                Color.rgb(30, 35, 54), Color.rgb(18, 22, 36),
                Color.rgb(251, 146, 120), Color.rgb(147, 197, 253), 2
            )
            "BG_SOFT_REF_OLIVE_SAGE" -> arrayOf(
                Color.rgb(24, 44, 36), Color.rgb(14, 26, 22),
                Color.rgb(134, 239, 172), Color.rgb(253, 224, 71), 3
            )
            "BG_SOFT_REF_SAND_AMBER" -> arrayOf(
                Color.rgb(46, 36, 28), Color.rgb(24, 18, 15),
                Color.rgb(251, 191, 36), Color.rgb(244, 162, 97), 4
            )
            "BG_SOFT_REF_NAVY_PASTEL" -> arrayOf(
                Color.rgb(20, 30, 56), Color.rgb(12, 18, 36),
                Color.rgb(165, 180, 252), Color.rgb(103, 232, 249), 5
            )
            else -> return false
        }

        fill.shader = getGradient(h, aColor(topCol, alpha), aColor(botCol, alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fill)
        fill.shader = null

        val driftX = sin(t * 0.48f) * minDim * 0.04f
        val driftY = cos(t * 0.42f) * minDim * 0.03f

        // Smooth ambient pastel bokeh circles
        fill.color = aColor(blobCol, alpha, if (mode == 1) 0.10f else 0.12f)
        c.drawCircle(w * 0.24f + driftX, h * 0.28f + driftY, minDim * 0.34f, fill)
        fill.color = aColor(accentCol, alpha, if (mode == 1) 0.09f else 0.10f)
        c.drawCircle(w * 0.78f - driftX, h * 0.62f - driftY, minDim * 0.38f, fill)

        // Subtle soft bezier horizon wave
        path.reset()
        val waveBaseY = h * 0.74f + sin(progress * 3.14f) * minDim * 0.015f
        path.moveTo(0f, h.toFloat())
        path.lineTo(0f, waveBaseY)
        path.cubicTo(
            w * 0.32f, waveBaseY - minDim * 0.08f,
            w * 0.68f, waveBaseY + minDim * 0.07f,
            w.toFloat(), waveBaseY - minDim * 0.03f
        )
        path.lineTo(w.toFloat(), h.toFloat())
        path.close()
        fill.color = aColor(blobCol, alpha, if (mode == 1) 0.07f else 0.06f)
        c.drawPath(path, fill)

        // Minimalist soft dot matrix in top band (editorial reference vibe)
        fill.color = aColor(accentCol, alpha, if (mode == 1) 0.16f else 0.14f)
        val dotStep = minDim * 0.07f
        var dx = minDim * 0.08f
        while (dx < w * 0.92f) {
            var dy = minDim * 0.08f
            while (dy < h * 0.24f) {
                c.drawCircle(dx, dy, 1.8f, fill)
                dy += dotStep
            }
            dx += dotStep
        }
        return true
    }

    /**
     * Renders the 8 `SOFT_*` animated reference-style dioramas cleanly centered around (0, 0).
     */
    fun drawSoftDiorama(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?,
        entityCount: Int = 0
    ): Boolean {
        when (kind) {
            AnimatedStickerKind.SOFT_DECISION_BALANCE_CARD -> drawDecisionBalance(c, r, t, alpha)
            AnimatedStickerKind.SOFT_SOCIETY_COMMUNITY_CIRCLE -> drawSocietyCommunityCircle(c, r, t, alpha, typeface, entityCount)
            AnimatedStickerKind.SOFT_DIPLOMACY_GLOBE_ARCS -> drawDiplomacyGlobeArcs(c, r, t, alpha)
            AnimatedStickerKind.SOFT_TIMELINE_CHAPTER_FLOW -> drawTimelineChapterFlow(c, r, t, alpha, typeface)
            AnimatedStickerKind.SOFT_ECONOMY_BASKET_TREND -> drawEconomyBasketTrend(c, r, t, alpha)
            AnimatedStickerKind.SOFT_COURTHOUSE_VERDICT_PILLAR -> drawCourthouseVerdictPillar(c, r, t, alpha)
            AnimatedStickerKind.SOFT_TECH_SHIELD_VAULT -> drawTechShieldVault(c, r, t, alpha)
            AnimatedStickerKind.SOFT_NATURE_CLIMATE_LEAF -> drawNatureClimateLeaf(c, r, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawRoundedBackdropDisc(c: Canvas, r: Float, baseCol: Int, rimCol: Int, alpha: Int) {
        fill.color = aColor(baseCol, alpha, 0.92f)
        c.drawCircle(0f, 0f, r * 0.88f, fill)
        stroke.color = aColor(rimCol, alpha, 0.42f)
        stroke.strokeWidth = max(2f, r * 0.028f)
        c.drawCircle(0f, 0f, r * 0.88f, stroke)
    }

    private fun drawDecisionBalance(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawRoundedBackdropDisc(c, r, Color.rgb(30, 44, 58), Color.rgb(125, 211, 252), alpha)
        val tilt = sin(t * 2.1f) * 0.16f

        // Center base pillar
        fill.color = aColor(Color.rgb(244, 239, 228), alpha)
        rect.set(-r * 0.24f, r * 0.46f, r * 0.24f, r * 0.56f)
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        stroke.color = aColor(Color.rgb(226, 232, 240), alpha)
        stroke.strokeWidth = r * 0.06f
        c.drawLine(0f, -r * 0.36f, 0f, r * 0.46f, stroke)

        // Tilting soft beam
        val lx = -r * 0.46f * cos(tilt)
        val ly = -r * 0.30f - r * 0.46f * sin(tilt)
        val rx = r * 0.46f * cos(tilt)
        val ry = -r * 0.30f + r * 0.46f * sin(tilt)
        stroke.color = aColor(Color.rgb(251, 191, 36), alpha)
        stroke.strokeWidth = r * 0.05f
        c.drawLine(lx, ly, rx, ry, stroke)

        // Left pan (Soft Emerald Option)
        stroke.color = aColor(Color.rgb(203, 213, 225), alpha, 0.8f)
        stroke.strokeWidth = r * 0.02f
        c.drawLine(lx, ly, lx - r * 0.16f, ly + r * 0.32f, stroke)
        c.drawLine(lx, ly, lx + r * 0.16f, ly + r * 0.32f, stroke)
        fill.color = aColor(Color.rgb(52, 211, 153), alpha)
        rect.set(lx - r * 0.20f, ly + r * 0.30f, lx + r * 0.20f, ly + r * 0.40f)
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        c.drawCircle(lx, ly + r * 0.22f, r * 0.09f, fill)

        // Right pan (Soft Coral Option)
        c.drawLine(rx, ry, rx - r * 0.16f, ry + r * 0.32f, stroke)
        c.drawLine(rx, ry, rx + r * 0.16f, ry + r * 0.32f, stroke)
        fill.color = aColor(Color.rgb(251, 146, 120), alpha)
        rect.set(rx - r * 0.20f, ry + r * 0.30f, rx + r * 0.20f, ry + r * 0.40f)
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        c.drawCircle(rx, ry + r * 0.22f, r * 0.09f, fill)
    }

    private fun drawSocietyCommunityCircle(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?,
        entityCount: Int
    ) {
        drawRoundedBackdropDisc(c, r, Color.rgb(24, 42, 52), Color.rgb(94, 234, 212), alpha)
        val count = if (entityCount in 1..20) entityCount else 5
        val palette = intArrayOf(
            Color.rgb(94, 234, 212),
            Color.rgb(253, 186, 116),
            Color.rgb(147, 197, 253),
            Color.rgb(249, 168, 212),
            Color.rgb(167, 243, 208)
        )

        if (count == 1) {
            // Single highlighted citizen node
            fill.color = aColor(Color.rgb(94, 234, 212), alpha, 0.22f)
            c.drawCircle(0f, 0f, r * 0.46f, fill)
            fill.color = aColor(Color.rgb(94, 234, 212), alpha)
            c.drawCircle(0f, -r * 0.16f, r * 0.15f, fill)
            rect.set(-r * 0.20f, 0f, r * 0.20f, r * 0.32f)
            c.drawRoundRect(rect, r * 0.12f, r * 0.12f, fill)
        } else {
            val cols = min(count, 5)
            val rows = (count + cols - 1) / cols
            val cellW = (r * 1.18f) / cols
            val rowH = (r * 0.85f) / max(1, rows)
            val figS = min(cellW * 0.36f, rowH * 0.36f).coerceIn(r * 0.07f, r * 0.18f)

            for (i in 0 until count) {
                val row = i / cols
                val col = i % cols
                val itemsInRow = if (row == rows - 1) count - row * cols else cols
                val startX = -((itemsInRow - 1) * cellW) * 0.5f
                val px = startX + col * cellW
                val py = -((rows - 1) * rowH) * 0.5f + row * rowH + sin(t * 2.5f + i * 0.7f) * r * 0.02f
                val colRgb = palette[i % palette.size]

                // Soft connecting ring to center
                stroke.color = aColor(colRgb, alpha, 0.28f)
                stroke.strokeWidth = max(1.5f, r * 0.015f)
                c.drawLine(0f, 0f, px, py, stroke)

                fill.color = aColor(colRgb, alpha)
                c.drawCircle(px, py - figS * 0.48f, figS * 0.42f, fill)
                rect.set(px - figS * 0.52f, py - figS * 0.05f, px + figS * 0.52f, py + figS * 0.65f)
                c.drawRoundRect(rect, figS * 0.30f, figS * 0.30f, fill)
            }
        }

        // Clean count pill when explicit count > 0
        if (entityCount in 1..20) {
            val badgeText = "${OfflineStoryboardEngine.toBnNum(entityCount)} জন"
            textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
            textPaint.textSize = r * 0.18f
            val pw = textPaint.measureText(badgeText) + r * 0.24f
            val ph = r * 0.26f
            rect.set(-pw * 0.5f, r * 0.50f, pw * 0.5f, r * 0.50f + ph)
            fill.color = aColor(Color.rgb(15, 23, 42), alpha, 0.92f)
            c.drawRoundRect(rect, ph * 0.5f, ph * 0.5f, fill)
            stroke.color = aColor(Color.rgb(94, 234, 212), alpha, 0.8f)
            stroke.strokeWidth = r * 0.018f
            c.drawRoundRect(rect, ph * 0.5f, ph * 0.5f, stroke)
            textPaint.color = aColor(Color.rgb(240, 253, 250), alpha)
            c.drawText(badgeText, 0f, rect.centerY() + textPaint.textSize * 0.34f, textPaint)
        }
    }

    private fun drawDiplomacyGlobeArcs(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawRoundedBackdropDisc(c, r, Color.rgb(22, 34, 58), Color.rgb(147, 197, 253), alpha)
        // Soft pastel globe sphere
        fill.color = aColor(Color.rgb(37, 99, 156), alpha, 0.72f)
        c.drawCircle(0f, 0f, r * 0.56f, fill)
        stroke.color = aColor(Color.rgb(191, 219, 254), alpha, 0.45f)
        stroke.strokeWidth = r * 0.022f
        c.drawCircle(0f, 0f, r * 0.56f, stroke)
        rect.set(-r * 0.28f, -r * 0.56f, r * 0.28f, r * 0.56f)
        c.drawOval(rect, stroke)
        c.drawLine(-r * 0.56f, 0f, r * 0.56f, 0f, stroke)

        // Glowing dashed connection arc across nodes
        path.reset()
        path.moveTo(-r * 0.44f, r * 0.14f)
        path.quadTo(0f, -r * 0.54f, r * 0.44f, -r * 0.08f)
        dashStroke.color = aColor(Color.rgb(253, 224, 71), alpha)
        dashStroke.strokeWidth = r * 0.036f
        c.drawPath(path, dashStroke)

        // Animated ping dot moving along diplomacy arc
        val u = (t * 0.55f) % 1f
        val inv = 1f - u
        val bx = inv * inv * (-r * 0.44f) + 2f * inv * u * 0f + u * u * (r * 0.44f)
        val by = inv * inv * (r * 0.14f) + 2f * inv * u * (-r * 0.54f) + u * u * (-r * 0.08f)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(bx, by, r * 0.075f, fill)

        // Two node pins
        fill.color = aColor(Color.rgb(52, 211, 153), alpha)
        c.drawCircle(-r * 0.44f, r * 0.14f, r * 0.085f, fill)
        fill.color = aColor(Color.rgb(251, 146, 120), alpha)
        c.drawCircle(r * 0.44f, -r * 0.08f, r * 0.085f, fill)
    }

    private fun drawTimelineChapterFlow(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        drawRoundedBackdropDisc(c, r, Color.rgb(34, 38, 56), Color.rgb(165, 180, 252), alpha)
        val stepXs = floatArrayOf(-r * 0.48f, 0f, r * 0.48f)
        val labels = arrayOf("১", "২", "৩")
        val cols = intArrayOf(
            Color.rgb(125, 211, 252),
            Color.rgb(253, 224, 71),
            Color.rgb(110, 231, 183)
        )
        // Connecting soft track
        stroke.color = aColor(Color.rgb(203, 213, 225), alpha, 0.45f)
        stroke.strokeWidth = r * 0.045f
        c.drawLine(stepXs[0], 0f, stepXs[2], 0f, stroke)

        val activeIdx = ((t * 0.9f).toInt()) % 3
        for (i in 0..2) {
            val pulse = if (i == activeIdx) 1.15f + 0.08f * sin(t * 6f) else 0.94f
            val nodeR = r * 0.18f * pulse
            fill.color = aColor(cols[i], alpha, if (i == activeIdx) 0.28f else 0.14f)
            c.drawCircle(stepXs[i], 0f, nodeR * 1.45f, fill)
            fill.color = aColor(cols[i], alpha)
            c.drawCircle(stepXs[i], 0f, nodeR, fill)
            textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
            textPaint.textSize = nodeR * 0.95f
            textPaint.color = aColor(Color.rgb(15, 23, 42), alpha)
            c.drawText(labels[i], stepXs[i], textPaint.textSize * 0.34f, textPaint)
        }
    }

    private fun drawEconomyBasketTrend(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawRoundedBackdropDisc(c, r, Color.rgb(38, 34, 28), Color.rgb(251, 191, 36), alpha)
        val bars = floatArrayOf(0.32f, 0.54f, 0.42f, 0.72f)
        val barCols = intArrayOf(
            Color.rgb(147, 197, 253),
            Color.rgb(253, 224, 71),
            Color.rgb(251, 146, 120),
            Color.rgb(52, 211, 153)
        )
        val baseY = r * 0.42f
        val barW = r * 0.18f
        val gap = r * 0.28f
        for (i in bars.indices) {
            val bx = -gap * 1.5f + i * gap
            val animH = r * bars[i] * (0.86f + 0.14f * sin(t * 2.4f + i * 0.8f))
            rect.set(bx - barW * 0.5f, baseY - animH, bx + barW * 0.5f, baseY)
            fill.color = aColor(barCols[i], alpha)
            c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        }
        // Soft curved trend line
        path.reset()
        path.moveTo(-gap * 1.5f, baseY - r * 0.36f)
        path.quadTo(-gap * 0.3f, baseY - r * 0.58f, gap * 1.5f, baseY - r * 0.78f)
        stroke.color = aColor(Color.rgb(254, 240, 138), alpha)
        stroke.strokeWidth = r * 0.036f
        c.drawPath(path, stroke)
    }

    private fun drawCourthouseVerdictPillar(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawRoundedBackdropDisc(c, r, Color.rgb(28, 34, 48), Color.rgb(245, 239, 228), alpha)
        // Soft classical pediment roof
        path.reset()
        path.moveTo(0f, -r * 0.56f)
        path.lineTo(-r * 0.52f, -r * 0.28f)
        path.lineTo(r * 0.52f, -r * 0.28f)
        path.close()
        fill.color = aColor(Color.rgb(245, 239, 228), alpha)
        c.drawPath(path, fill)

        // Pillars
        val pillarXs = floatArrayOf(-r * 0.34f, 0f, r * 0.34f)
        fill.color = aColor(Color.rgb(226, 232, 240), alpha, 0.92f)
        for (px in pillarXs) {
            rect.set(px - r * 0.07f, -r * 0.24f, px + r * 0.07f, r * 0.34f)
            c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
        }
        // Base steps
        fill.color = aColor(Color.rgb(251, 191, 36), alpha)
        rect.set(-r * 0.52f, r * 0.34f, r * 0.52f, r * 0.46f)
        c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)

        // Gentle gavel/seal pulse badge
        val pulse = 0.92f + 0.08f * sin(t * 3.5f)
        fill.color = aColor(Color.rgb(52, 211, 153), alpha)
        c.drawCircle(r * 0.36f, -r * 0.36f, r * 0.14f * pulse, fill)
        stroke.color = aColor(Color.rgb(255, 255, 255), alpha)
        stroke.strokeWidth = r * 0.032f
        c.drawLine(r * 0.29f, -r * 0.36f, r * 0.34f, -r * 0.31f, stroke)
        c.drawLine(r * 0.34f, -r * 0.31f, r * 0.43f, -r * 0.41f, stroke)
    }

    private fun drawTechShieldVault(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawRoundedBackdropDisc(c, r, Color.rgb(16, 36, 48), Color.rgb(103, 232, 249), alpha)
        val pulseR = r * (0.62f + 0.08f * abs(sin(t * 2.4f)))
        stroke.color = aColor(Color.rgb(103, 232, 249), alpha, 0.26f)
        stroke.strokeWidth = r * 0.025f
        c.drawCircle(0f, 0f, pulseR, stroke)

        // Soft shield contour
        path.reset()
        path.moveTo(0f, -r * 0.48f)
        path.lineTo(r * 0.40f, -r * 0.32f)
        path.quadTo(r * 0.38f, r * 0.24f, 0f, r * 0.48f)
        path.quadTo(-r * 0.38f, r * 0.24f, -r * 0.40f, -r * 0.32f)
        path.close()
        fill.color = aColor(Color.rgb(56, 189, 248), alpha, 0.28f)
        c.drawPath(path, fill)
        stroke.color = aColor(Color.rgb(125, 211, 252), alpha)
        stroke.strokeWidth = r * 0.042f
        c.drawPath(path, stroke)

        // Lock icon inside shield
        fill.color = aColor(Color.rgb(240, 249, 255), alpha)
        rect.set(-r * 0.16f, -r * 0.04f, r * 0.16f, r * 0.20f)
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        rect.set(-r * 0.10f, -r * 0.18f, r * 0.10f, -r * 0.02f)
        stroke.color = aColor(Color.rgb(240, 249, 255), alpha)
        stroke.strokeWidth = r * 0.036f
        c.drawArc(rect, 180f, 180f, false, stroke)
    }

    private fun drawNatureClimateLeaf(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawRoundedBackdropDisc(c, r, Color.rgb(22, 46, 36), Color.rgb(134, 239, 172), alpha)
        val sway = sin(t * 2.1f) * r * 0.04f
        // Rounded green leaf
        path.reset()
        path.moveTo(-r * 0.34f, r * 0.34f)
        path.quadTo(-r * 0.42f, -r * 0.38f, r * 0.36f + sway, -r * 0.40f)
        path.quadTo(r * 0.38f + sway, r * 0.32f, -r * 0.34f, r * 0.34f)
        path.close()
        fill.color = aColor(Color.rgb(52, 211, 153), alpha, 0.90f)
        c.drawPath(path, fill)

        // Center leaf vein
        stroke.color = aColor(Color.rgb(236, 253, 245), alpha, 0.85f)
        stroke.strokeWidth = r * 0.032f
        c.drawLine(-r * 0.34f, r * 0.34f, r * 0.24f + sway, -r * 0.26f, stroke)

        // Soft orbiting sun disc
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(-r * 0.34f, -r * 0.34f, r * 0.13f, fill)
    }
}
