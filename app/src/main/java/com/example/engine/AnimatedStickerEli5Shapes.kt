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
 * Clean 2D flat-vector dark-outlined animated shapes for ELI5 Explainer videos (`ELI5_*`).
 * Reuses pre-allocated Paint/Path/RectF objects so rendering remains 60fps smooth with zero GC churn.
 */
object AnimatedStickerEli5Shapes {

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

    fun drawEli5Shape(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        outlinePaint.color = Color.argb(alpha, 9, 17, 14)
        outlinePaint.strokeWidth = (r * 0.045f).coerceAtLeast(2.2f)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD

        when (kind) {
            AnimatedStickerKind.ELI5_PODIUM_SPEECH -> drawPodiumSpeech(c, r, t, alpha)
            AnimatedStickerKind.ELI5_FENCE_SIGNPOST -> drawFenceSignpost(c, r, t, alpha)
            AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM -> drawNewspaperClaim(c, r, t, alpha)
            AnimatedStickerKind.ELI5_CHECKLIST_QUESTION -> drawChecklistQuestion(c, r, t, alpha)
            AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL -> drawCapitolVsTeaStall(c, r, t, alpha)
            AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS -> drawTimelineChapters(c, r, t, alpha, labelText)
            AnimatedStickerKind.ELI5_BORDER_DOGFIGHT -> drawBorderDogfight(c, r, t, alpha)
            AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION -> drawMountainDetention(c, r, t, alpha)
            AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER -> drawBorderLoudspeaker(c, r, t, alpha)
            AnimatedStickerKind.ELI5_CINEMA_VS_REALITY -> drawCinemaVsReality(c, r, t, alpha)
            AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY -> drawCitizensSolidarity(c, r, t, alpha)
            AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED -> drawMythBubbleDenied(c, r, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawPodiumSpeech(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 3.4f) * r * 0.03f

        // Speaker character behind podium
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(0f, -r * 0.44f + bob, r * 0.17f, fillPaint)
        c.drawCircle(0f, -r * 0.44f + bob, r * 0.17f, outlinePaint)

        // Suit torso
        fillPaint.color = Color.argb(alpha, 30, 64, 54)
        rectF.set(-r * 0.25f, -r * 0.25f + bob, r * 0.25f, r * 0.15f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)

        // Raised gesturing arm
        val armAngle = -28f + sin(t * 4.5f) * 14f
        c.save()
        c.translate(r * 0.24f, -r * 0.18f + bob)
        c.rotate(armAngle)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.05f, -r * 0.28f, r * 0.05f, r * 0.04f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
        c.restore()

        // Podium stand
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        path.reset()
        path.moveTo(-r * 0.36f, -r * 0.02f)
        path.lineTo(r * 0.36f, -r * 0.02f)
        path.lineTo(r * 0.26f, r * 0.62f)
        path.lineTo(-r * 0.26f, r * 0.62f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Podium top lip & microphone
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.42f, -r * 0.08f, r * 0.42f, r * 0.03f)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, outlinePaint)

        // Animated speech waves
        val pulse = 0.55f + 0.45f * abs(sin(t * 4.5f))
        accentStroke.color = Color.argb((alpha * pulse).toInt(), 52, 211, 153)
        accentStroke.strokeWidth = r * 0.045f
        for (k in 1..2) {
            val rad = r * (0.20f + k * 0.13f)
            rectF.set(-r * 0.35f - rad, -r * 0.50f - rad * 0.6f, -r * 0.35f + rad, -r * 0.50f + rad * 0.6f)
            c.drawArc(rectF, 130f, 100f, false, accentStroke)
        }
    }

    private fun drawFenceSignpost(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Vertical fence posts
        fillPaint.color = Color.argb(alpha, 100, 116, 139)
        for (i in -1..1) {
            val px = i * r * 0.52f
            rectF.set(px - r * 0.06f, -r * 0.28f, px + r * 0.06f, r * 0.60f)
            c.drawRoundRect(rectF, r * 0.02f, r * 0.02f, fillPaint)
            c.drawRoundRect(rectF, r * 0.02f, r * 0.02f, outlinePaint)
        }
        // Horizontal wire bars
        accentStroke.color = Color.argb(alpha, 203, 213, 225)
        accentStroke.strokeWidth = r * 0.035f
        c.drawLine(-r * 0.72f, -r * 0.10f, r * 0.72f, -r * 0.10f, accentStroke)
        c.drawLine(-r * 0.72f, r * 0.18f, r * 0.72f, r * 0.18f, accentStroke)

        // Tilted directional signpost board
        val tilt = sin(t * 2.5f) * 3.5f
        c.save()
        c.translate(0f, -r * 0.36f)
        c.rotate(tilt)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.54f, -r * 0.18f)
        path.lineTo(r * 0.34f, -r * 0.18f)
        path.lineTo(r * 0.60f, 0f)
        path.lineTo(r * 0.34f, r * 0.18f)
        path.lineTo(-r * 0.54f, r * 0.18f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.38f, -r * 0.04f, r * 0.22f, r * 0.04f)
        c.drawRoundRect(rectF, r * 0.02f, r * 0.02f, fillPaint)
        c.restore()
    }

    private fun drawNewspaperClaim(c: Canvas, r: Float, t: Float, alpha: Int) {
        val wobble = sin(t * 2.8f) * 3f
        c.save()
        c.rotate(wobble)
        // Paper shadow & sheet
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.62f, -r * 0.58f, r * 0.62f, r * 0.58f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, outlinePaint)

        // Header banner bar
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.48f, -r * 0.44f, r * 0.48f, -r * 0.24f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)

        // Photo thumbnail + headline lines
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.48f, -r * 0.14f, -r * 0.04f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)

        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        for (row in 0..3) {
            val y = -r * 0.10f + row * r * 0.14f
            rectF.set(r * 0.06f, y, r * 0.48f, y + r * 0.06f)
            c.drawRoundRect(rectF, r * 0.02f, r * 0.02f, fillPaint)
        }
        c.restore()

        // Orbiting magnifying lens highlight
        val lx = r * 0.36f + cos(t * 2.2f) * r * 0.08f
        val ly = r * 0.28f + sin(t * 2.2f) * r * 0.06f
        fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 56, 189, 248)
        c.drawCircle(lx, ly, r * 0.22f, fillPaint)
        accentStroke.color = Color.argb(alpha, 15, 23, 42)
        accentStroke.strokeWidth = r * 0.055f
        c.drawCircle(lx, ly, r * 0.22f, accentStroke)
        c.drawLine(lx + r * 0.15f, ly + r * 0.15f, lx + r * 0.34f, ly + r * 0.34f, accentStroke)
    }

    private fun drawChecklistQuestion(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Clipboard body
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.56f, -r * 0.54f, r * 0.42f, r * 0.60f)
        c.drawRoundRect(rectF, r * 0.09f, r * 0.09f, fillPaint)
        c.drawRoundRect(rectF, r * 0.09f, r * 0.09f, outlinePaint)

        // Top metal clip
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.26f, -r * 0.66f, r * 0.12f, -r * 0.46f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)

        // 3 checklist rows
        for (row in 0..2) {
            val ry = -r * 0.26f + row * r * 0.28f
            fillPaint.color = Color.argb(alpha, 52, 211, 153)
            rectF.set(-r * 0.42f, ry - r * 0.08f, -r * 0.26f, ry + r * 0.08f)
            c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)

            fillPaint.color = Color.argb(alpha, 51, 65, 85)
            rectF.set(-r * 0.16f, ry - r * 0.04f, r * 0.30f, ry + r * 0.04f)
            c.drawRoundRect(rectF, r * 0.02f, r * 0.02f, fillPaint)
        }

        // Bouncing amber question badge
        val pop = 1f + 0.08f * sin(t * 4.2f)
        c.save()
        c.translate(r * 0.44f, -r * 0.28f)
        c.scale(pop, pop)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(0f, 0f, r * 0.26f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.26f, outlinePaint)
        textPaint.color = Color.argb(alpha, 13, 17, 16)
        textPaint.textSize = r * 0.34f
        c.drawText("?", 0f, r * 0.12f, textPaint)
        c.restore()
    }

    private fun drawCapitolVsTeaStall(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Left: Capitol / Parliament dome
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.82f, -r * 0.04f, -r * 0.18f, r * 0.42f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
        rectF.set(-r * 0.68f, -r * 0.36f, -r * 0.32f, r * 0.04f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        c.drawArc(rectF, 180f, 180f, true, outlinePaint)

        // Right: Cozy Tea Stall & steaming cup
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(r * 0.14f, -r * 0.08f)
        path.lineTo(r * 0.84f, -r * 0.08f)
        path.lineTo(r * 0.76f, -r * 0.28f)
        path.lineTo(r * 0.22f, -r * 0.28f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        fillPaint.color = Color.argb(alpha, 30, 64, 54)
        rectF.set(r * 0.20f, -r * 0.08f, r * 0.78f, r * 0.42f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)

        // Steaming cup emblem on stall counter
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        rectF.set(r * 0.38f, r * 0.06f, r * 0.60f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)

        // Glowing VS circle center
        val pulse = 1f + 0.07f * sin(t * 4.5f)
        c.save()
        c.scale(pulse, pulse)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, r * 0.06f, r * 0.19f, fillPaint)
        c.drawCircle(0f, r * 0.06f, r * 0.19f, outlinePaint)
        textPaint.color = Color.argb(alpha, 13, 17, 16)
        textPaint.textSize = r * 0.17f
        c.drawText("VS", 0f, r * 0.12f, textPaint)
        c.restore()
    }

    private fun drawTimelineChapters(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Horizontal emerald timeline track
        accentStroke.color = Color.argb(alpha, 52, 211, 153)
        accentStroke.strokeWidth = r * 0.06f
        c.drawLine(-r * 0.74f, 0f, r * 0.74f, 0f, accentStroke)

        val activeIdx = ((t * 1.1f).toInt()) % 3
        val xs = floatArrayOf(-r * 0.56f, 0f, r * 0.56f)
        val years = if (labelText.any { it in '০'..'৯' }) {
            arrayOf("১ম", "২য়", "৩য়")
        } else {
            arrayOf("2019", "2020", "2025")
        }

        for (i in 0..2) {
            val isHot = i == activeIdx
            val rad = if (isHot) r * 0.23f else r * 0.17f
            fillPaint.color = if (isHot) Color.argb(alpha, 245, 158, 11) else Color.argb(alpha, 20, 48, 38)
            c.drawCircle(xs[i], 0f, rad, fillPaint)
            c.drawCircle(xs[i], 0f, rad, outlinePaint)

            textPaint.color = if (isHot) Color.argb(alpha, 13, 17, 16) else Color.argb(alpha, 226, 232, 240)
            textPaint.textSize = r * 0.13f
            c.drawText(years[i], xs[i], r * 0.045f, textPaint)
        }
    }

    private fun drawBorderDogfight(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Mountain peaks below
        fillPaint.color = Color.argb(alpha, 20, 52, 42)
        path.reset()
        path.moveTo(-r * 0.85f, r * 0.56f)
        path.lineTo(-r * 0.40f, r * 0.14f)
        path.lineTo(0f, r * 0.42f)
        path.lineTo(r * 0.42f, r * 0.08f)
        path.lineTo(r * 0.85f, r * 0.56f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Two banking jets
        val bank = sin(t * 3.0f) * r * 0.08f
        drawMiniJet(c, -r * 0.34f, -r * 0.24f + bank, 16f, r * 0.26f, Color.argb(alpha, 56, 189, 248))
        drawMiniJet(c, r * 0.36f, -r * 0.30f - bank, -162f, r * 0.26f, Color.argb(alpha, 245, 158, 11))

        // Target ping center
        val ping = 0.6f + 0.4f * abs(sin(t * 5f))
        accentStroke.color = Color.argb((alpha * ping).toInt(), 239, 68, 68)
        accentStroke.strokeWidth = r * 0.035f
        c.drawCircle(0f, -r * 0.26f, r * (0.14f + 0.08f * ping), accentStroke)
    }

    private fun drawMiniJet(c: Canvas, x: Float, y: Float, deg: Float, size: Float, color: Int) {
        c.save()
        c.translate(x, y)
        c.rotate(deg)
        fillPaint.color = color
        path.reset()
        path.moveTo(size, 0f)
        path.lineTo(-size * 0.5f, -size * 0.55f)
        path.lineTo(-size * 0.22f, 0f)
        path.lineTo(-size * 0.5f, size * 0.55f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)
        c.restore()
    }

    private fun drawMountainDetention(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Jagged border peaks
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        path.reset()
        path.moveTo(-r * 0.80f, r * 0.55f)
        path.lineTo(-r * 0.22f, -r * 0.28f)
        path.lineTo(r * 0.16f, r * 0.22f)
        path.lineTo(r * 0.54f, -r * 0.16f)
        path.lineTo(r * 0.80f, r * 0.55f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Watchtower silhouette & pulsing amber spotlight
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.14f, -r * 0.52f, r * 0.14f, -r * 0.26f)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, outlinePaint)

        val sweep = 0.5f + 0.5f * abs(sin(t * 4f))
        fillPaint.color = Color.argb((alpha * sweep).toInt(), 245, 158, 11)
        c.drawCircle(0f, -r * 0.39f, r * 0.08f, fillPaint)
    }

    private fun drawBorderLoudspeaker(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Pole + speaker horn
        fillPaint.color = Color.argb(alpha, 71, 85, 105)
        rectF.set(-r * 0.44f, -r * 0.36f, -r * 0.32f, r * 0.58f)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, outlinePaint)

        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.32f, -r * 0.24f)
        path.lineTo(r * 0.18f, -r * 0.44f)
        path.lineTo(r * 0.18f, r * 0.06f)
        path.lineTo(-r * 0.32f, -r * 0.12f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Animated soundwaves
        val phase = (t * 2.5f) % 1f
        accentStroke.strokeWidth = r * 0.045f
        for (k in 0..2) {
            val s = ((phase + k * 0.33f) % 1f)
            val rad = r * (0.20f + s * 0.55f)
            accentStroke.color = Color.argb((alpha * (1f - s)).toInt(), 52, 211, 153)
            rectF.set(r * 0.16f - rad * 0.4f, -r * 0.19f - rad * 0.7f, r * 0.16f + rad, -r * 0.19f + rad * 0.7f)
            c.drawArc(rectF, -50f, 100f, false, accentStroke)
        }
    }

    private fun drawCinemaVsReality(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Left: Cinema slate / screen
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.78f, -r * 0.34f, -r * 0.10f, r * 0.32f)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, outlinePaint)

        // Play triangle inside screen
        fillPaint.color = Color.argb(alpha, 13, 17, 16)
        path.reset()
        path.moveTo(-r * 0.52f, -r * 0.14f)
        path.lineTo(-r * 0.28f, 0f)
        path.lineTo(-r * 0.52f, r * 0.14f)
        path.close()
        c.drawPath(path, fillPaint)

        // Right: Reality magnifying card
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(r * 0.10f, -r * 0.34f, r * 0.78f, r * 0.32f)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, outlinePaint)

        // Pulsing X vs check truth contrast
        val pulse = 0.85f + 0.15f * sin(t * 4f)
        accentStroke.color = Color.argb(alpha, 16, 185, 129)
        accentStroke.strokeWidth = r * 0.06f * pulse
        c.drawLine(r * 0.28f, 0f, r * 0.40f, r * 0.12f, accentStroke)
        c.drawLine(r * 0.40f, r * 0.12f, r * 0.62f, -r * 0.12f, accentStroke)
    }

    private fun drawCitizensSolidarity(c: Canvas, r: Float, t: Float, alpha: Int) {
        val offsets = floatArrayOf(-r * 0.44f, 0f, r * 0.44f)
        val colors = intArrayOf(
            Color.argb(alpha, 52, 211, 153),
            Color.argb(alpha, 245, 158, 11),
            Color.argb(alpha, 56, 189, 248)
        )
        for (i in 0..2) {
            val bob = sin(t * 3f + i * 0.9f) * r * 0.03f
            val x = offsets[i]
            val headY = if (i == 1) -r * 0.22f + bob else -r * 0.14f + bob
            fillPaint.color = colors[i]
            c.drawCircle(x, headY, r * 0.13f, fillPaint)
            c.drawCircle(x, headY, r * 0.13f, outlinePaint)

            rectF.set(x - r * 0.18f, headY + r * 0.15f, x + r * 0.18f, r * 0.52f)
            c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
            c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)
        }

        // Unity glow arc above
        val pulse = 0.6f + 0.4f * abs(sin(t * 3.5f))
        accentStroke.color = Color.argb((alpha * pulse).toInt(), 245, 158, 11)
        accentStroke.strokeWidth = r * 0.045f
        rectF.set(-r * 0.56f, -r * 0.64f, r * 0.56f, -r * 0.10f)
        c.drawArc(rectF, 200f, 140f, false, accentStroke)
    }

    private fun drawMythBubbleDenied(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 2.8f) * r * 0.04f
        // Dotted speech bubble
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.68f, -r * 0.46f + bob, r * 0.68f, r * 0.28f + bob)
        c.drawRoundRect(rectF, r * 0.20f, r * 0.20f, fillPaint)
        c.drawRoundRect(rectF, r * 0.20f, r * 0.20f, outlinePaint)

        // Tail
        path.reset()
        path.moveTo(-r * 0.28f, r * 0.26f + bob)
        path.lineTo(-r * 0.42f, r * 0.50f + bob)
        path.lineTo(-r * 0.08f, r * 0.26f + bob)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Crisp red X denial stamp over bubble
        val pulse = 1f + 0.06f * sin(t * 5f)
        c.save()
        c.translate(0f, -r * 0.09f + bob)
        c.scale(pulse, pulse)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, 0f, r * 0.25f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.25f, outlinePaint)
        accentStroke.color = Color.argb(alpha, 255, 255, 255)
        accentStroke.strokeWidth = r * 0.065f
        val d = r * 0.11f
        c.drawLine(-d, -d, d, d, accentStroke)
        c.drawLine(d, -d, -d, d, accentStroke)
        c.restore()
    }
}
