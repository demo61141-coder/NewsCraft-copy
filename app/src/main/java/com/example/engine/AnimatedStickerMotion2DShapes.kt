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
 * 16 Zero-Allocation 2D Motion Graphics & Studio Sticker Animation Vector Primitives.
 * Designed for butter-smooth 60fps mobile Canvas preview & MP4 hardware encode.
 */
object AnimatedStickerMotion2DShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawMotion2D(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        when (kind) {
            AnimatedStickerKind.NEON_RING_PULSE -> drawNeonRingPulse(c, r, t, alpha)
            AnimatedStickerKind.LOADING_PROGRESS_BAR -> drawLoadingProgressBar(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.SUBSCRIBE_BELL_SWING -> drawSubscribeBellSwing(c, r, t, alpha)
            AnimatedStickerKind.THUMBS_UP_POP -> drawThumbsUpPop(c, r, t, alpha)
            AnimatedStickerKind.PIN_DROP_MAP -> drawPinDropMap(c, r, t, alpha)
            AnimatedStickerKind.MAGNET_VIRAL_PULL -> drawMagnetViralPull(c, r, t, alpha)
            AnimatedStickerKind.BREAKING_TICKER_CUBE -> drawBreakingTickerCube(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.STOPWATCH_CHRONO -> drawStopwatchChrono(c, r, t, alpha)
            AnimatedStickerKind.WAVE_EQUALIZER_3D -> drawWaveEqualizer3D(c, r, t, alpha)
            AnimatedStickerKind.ROCKET_ORBIT_LOOP -> drawRocketOrbitLoop(c, r, t, alpha)
            AnimatedStickerKind.MAGIC_SPARKLE_STAR -> drawMagicSparkleStar(c, r, t, alpha)
            AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW -> drawCheckmarkSuccessDraw(c, r, t, alpha)
            AnimatedStickerKind.MEGAPHONE_BLAST_WAVES -> drawMegaphoneBlastWaves(c, r, t, alpha)
            AnimatedStickerKind.COIN_STACK_GROW -> drawCoinStackGrow(c, r, t, alpha, typeface)
            AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM -> drawSpotlightStageBeam(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.SOCIAL_SHARE_NETWORK -> drawSocialShareNetwork(c, r, t, alpha)
            else -> Unit
        }
    }

    private fun drawNeonRingPulse(c: Canvas, r: Float, t: Float, alpha: Int) {
        val rot = (t * 95f) % 360f
        strokePaint.strokeWidth = r * 0.08f
        strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 6, 182, 212)
        c.drawCircle(0f, 0f, r * 0.84f, strokePaint)

        rectF.set(-r * 0.78f, -r * 0.78f, r * 0.78f, r * 0.78f)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.11f
        c.drawArc(rectF, rot, 110f, false, strokePaint)

        strokePaint.color = Color.argb(alpha, 236, 72, 153)
        rectF.set(-r * 0.56f, -r * 0.56f, r * 0.56f, r * 0.56f)
        c.drawArc(rectF, -rot * 1.4f, 140f, false, strokePaint)

        val orbAng = Math.toRadians(rot.toDouble())
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle((cos(orbAng) * r * 0.78f).toFloat(), (sin(orbAng) * r * 0.78f).toFloat(), r * 0.11f, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(0f, 0f, r * (0.20f + 0.06f * sin(t * 6f)), fillPaint)
    }

    private fun drawLoadingProgressBar(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, typeface: Typeface?) {
        val fillFrac = ((t * 0.45f) % 1f).coerceIn(0.12f, 1f)
        rectF.set(-r * 0.88f, -r * 0.36f, r * 0.88f, r * 0.36f)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.055f
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, strokePaint)

        // Track
        val barLeft = -r * 0.74f
        val barRight = r * 0.74f
        rectF.set(barLeft, r * 0.02f, barRight, r * 0.22f)
        fillPaint.color = Color.argb((alpha * 0.45f).toInt(), 51, 65, 85)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)

        // Active bar
        val activeRight = barLeft + (barRight - barLeft) * fillFrac
        rectF.set(barLeft, r * 0.02f, activeRight, r * 0.22f)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(activeRight, r * 0.12f, r * 0.11f, fillPaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.24f).coerceAtLeast(9f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        val pct = (fillFrac * 100f).toInt()
        val txt = if (labelText.length in 2..10 && !labelText.contains("প্রোগ্রেস")) "$labelText $pct%" else "LOADING $pct%"
        c.drawText(txt, 0f, -r * 0.09f, textPaint)
    }

    private fun drawSubscribeBellSwing(c: Canvas, r: Float, t: Float, alpha: Int) {
        val swing = sin(t * 8f) * 18f
        c.save()
        c.rotate(swing)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.42f, -r * 0.56f, r * 0.42f, r * 0.34f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        rectF.set(-r * 0.42f, -r * 0.14f, r * 0.42f, r * 0.28f)
        c.drawRect(rectF, fillPaint)
        rectF.set(-r * 0.56f, r * 0.20f, r * 0.56f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(0f, r * 0.46f, r * 0.14f, fillPaint)
        c.restore()

        // Radiating sound wave arcs
        val wavePhase = abs(sin(t * 5f))
        strokePaint.color = Color.argb((alpha * (0.45f + 0.50f * wavePhase)).toInt(), 225, 29, 72)
        strokePaint.strokeWidth = r * 0.07f
        rectF.set(-r * 0.84f, -r * 0.56f, r * 0.84f, r * 0.42f)
        c.drawArc(rectF, -38f, 65f, false, strokePaint)
        c.drawArc(rectF, 153f, 65f, false, strokePaint)

        // Notification dot
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.36f, -r * 0.48f, r * 0.18f, fillPaint)
    }

    private fun drawThumbsUpPop(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pop = 0.92f + 0.10f * abs(sin(t * 6f))
        c.save()
        c.scale(pop, pop)
        // Blue/Cyan circle plate
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawCircle(0f, 0f, r * 0.78f, fillPaint)
        strokePaint.color = Color.argb(alpha, 186, 230, 253)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, 0f, r * 0.78f, strokePaint)

        // White cuff + thumb + fist
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        rectF.set(-r * 0.42f, -r * 0.08f, -r * 0.20f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)

        rectF.set(-r * 0.14f, -r * 0.08f, r * 0.36f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)

        path.reset()
        path.moveTo(-r * 0.14f, -r * 0.06f)
        path.lineTo(r * 0.02f, -r * 0.48f)
        path.quadTo(r * 0.18f, -r * 0.50f, r * 0.16f, -r * 0.08f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()

        // Burst particles
        for (i in 0..5) {
            val ang = i * (PI / 3.0) + t * 1.4
            val dist = r * (0.82f + 0.12f * abs(sin(t * 5f + i)))
            fillPaint.color = Color.argb(alpha, 250, 204, 21)
            c.drawCircle((cos(ang) * dist).toFloat(), (sin(ang) * dist).toFloat(), r * 0.065f, fillPaint)
        }
    }

    private fun drawPinDropMap(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bounceY = -abs(sin(t * 4.5f)) * r * 0.24f
        val ripple = (t * 0.9f) % 1f
        // Ground ripple rings
        strokePaint.color = Color.argb((alpha * (1f - ripple)).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = r * 0.055f
        rectF.set(-r * (0.25f + 0.58f * ripple), r * (0.34f - 0.14f * ripple), r * (0.25f + 0.58f * ripple), r * (0.64f + 0.14f * ripple))
        c.drawOval(rectF, strokePaint)

        // Pin body
        c.save()
        c.translate(0f, bounceY)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(0f, -r * 0.22f, r * 0.40f, fillPaint)
        path.reset()
        path.moveTo(-r * 0.36f, -r * 0.05f)
        path.lineTo(0f, r * 0.48f)
        path.lineTo(r * 0.36f, -r * 0.05f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(0f, -r * 0.22f, r * 0.16f, fillPaint)
        c.restore()
    }

    private fun drawMagnetViralPull(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        c.rotate(-25f)
        strokePaint.strokeWidth = r * 0.22f
        strokePaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.48f, -r * 0.46f, r * 0.48f, r * 0.48f)
        c.drawArc(rectF, 180f, 180f, false, strokePaint)
        c.drawLine(-r * 0.48f, 0f, -r * 0.48f, r * 0.36f, strokePaint)
        c.drawLine(r * 0.48f, 0f, r * 0.48f, r * 0.36f, strokePaint)

        // Silver magnet tips
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.60f, r * 0.22f, -r * 0.36f, r * 0.46f)
        c.drawRect(rectF, fillPaint)
        rectF.set(r * 0.36f, r * 0.22f, r * 0.60f, r * 0.46f)
        c.drawRect(rectF, fillPaint)

        // Pulsing attraction waves
        val p = 0.6f + 0.4f * abs(sin(t * 7f))
        strokePaint.strokeWidth = r * 0.06f
        strokePaint.color = Color.argb((alpha * p).toInt(), 250, 204, 21)
        rectF.set(-r * 0.26f, r * 0.52f, r * 0.26f, r * 0.84f)
        c.drawArc(rectF, 195f, 150f, false, strokePaint)
        c.restore()
    }

    private fun drawBreakingTickerCube(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, typeface: Typeface?) {
        val tilt = sin(t * 2.5f) * 0.25f
        c.save()
        c.scale(1f - abs(tilt) * 0.2f, 1f)
        // Isometric diamond cube face 1
        path.reset()
        path.moveTo(0f, -r * 0.82f)
        path.lineTo(r * 0.72f, -r * 0.36f)
        path.lineTo(0f, r * 0.10f)
        path.lineTo(-r * 0.72f, -r * 0.36f)
        path.close()
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawPath(path, fillPaint)

        // Left face
        path.reset()
        path.moveTo(-r * 0.72f, -r * 0.36f)
        path.lineTo(0f, r * 0.10f)
        path.lineTo(0f, r * 0.82f)
        path.lineTo(-r * 0.72f, r * 0.36f)
        path.close()
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawPath(path, fillPaint)

        // Right face
        path.reset()
        path.moveTo(r * 0.72f, -r * 0.36f)
        path.lineTo(0f, r * 0.10f)
        path.lineTo(0f, r * 0.82f)
        path.lineTo(r * 0.72f, r * 0.36f)
        path.close()
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawPath(path, fillPaint)

        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.04f
        c.drawLine(0f, -r * 0.82f, 0f, r * 0.82f, strokePaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.22f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText(labelText.take(6).ifBlank { "LIVE" }, r * 0.36f, r * 0.32f, textPaint)
        c.restore()
    }

    private fun drawStopwatchChrono(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Crown button
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.16f, -r * 0.90f, r * 0.16f, -r * 0.68f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)

        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, r * 0.05f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.09f
        c.drawCircle(0f, r * 0.05f, r * 0.72f, strokePaint)

        val sweep = ((t * 180f) % 360f)
        strokePaint.color = Color.argb(alpha, 225, 29, 72)
        strokePaint.strokeWidth = r * 0.07f
        val rad = Math.toRadians((sweep - 90f).toDouble())
        c.drawLine(0f, r * 0.05f, (cos(rad) * r * 0.52f).toFloat(), r * 0.05f + (sin(rad) * r * 0.52f).toFloat(), strokePaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(0f, r * 0.05f, r * 0.09f, fillPaint)
    }

    private fun drawWaveEqualizer3D(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bars = 7
        val totalW = r * 1.56f
        val barW = totalW / (bars * 1.45f)
        val gap = barW * 0.45f
        val startX = -totalW * 0.5f + barW * 0.25f

        for (i in 0 until bars) {
            val hFrac = 0.28f + 0.66f * abs(sin(t * 7.5f + i * 0.85f))
            val bh = r * 1.35f * hFrac
            val bx = startX + i * (barW + gap)
            rectF.set(bx, -bh * 0.5f, bx + barW, bh * 0.5f)
            fillPaint.color = when (i % 3) {
                0 -> Color.argb(alpha, 6, 182, 212)
                1 -> Color.argb(alpha, 236, 72, 153)
                else -> Color.argb(alpha, 250, 204, 21)
            }
            c.drawRoundRect(rectF, barW * 0.45f, barW * 0.45f, fillPaint)
        }
    }

    private fun drawRocketOrbitLoop(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Central planet
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawCircle(0f, 0f, r * 0.34f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(-r * 0.10f, -r * 0.06f, r * 0.14f, fillPaint)

        // Orbit ring
        strokePaint.color = Color.argb((alpha * 0.65f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = r * 0.05f
        c.drawCircle(0f, 0f, r * 0.72f, strokePaint)

        // Orbiting rocket
        val ang = t * 2.8f
        val rx = cos(ang.toDouble()).toFloat() * r * 0.72f
        val ry = sin(ang.toDouble()).toFloat() * r * 0.72f
        c.save()
        c.translate(rx, ry)
        c.rotate(Math.toDegrees(ang.toDouble()).toFloat() + 90f)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        path.reset()
        path.moveTo(0f, -r * 0.24f)
        path.lineTo(r * 0.14f, r * 0.16f)
        path.lineTo(-r * 0.14f, r * 0.16f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 249, 115, 22)
        c.drawCircle(0f, r * 0.22f, r * 0.09f, fillPaint)
        c.restore()
    }

    private fun drawMagicSparkleStar(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawFourPointStar(c, 0f, 0f, r * (0.72f + 0.10f * sin(t * 5f)), Color.argb(alpha, 250, 204, 21))
        val sub1 = 0.7f + 0.3f * abs(sin(t * 6.2f + 1.1f))
        drawFourPointStar(c, -r * 0.56f, -r * 0.46f, r * 0.26f * sub1, Color.argb(alpha, 56, 189, 248))
        val sub2 = 0.7f + 0.3f * abs(sin(t * 6.2f + 2.4f))
        drawFourPointStar(c, r * 0.58f, r * 0.42f, r * 0.28f * sub2, Color.argb(alpha, 236, 72, 153))
    }

    private fun drawFourPointStar(c: Canvas, cx: Float, cy: Float, rad: Float, color: Int) {
        path.reset()
        path.moveTo(cx, cy - rad)
        path.quadTo(cx + rad * 0.18f, cy - rad * 0.18f, cx + rad, cy)
        path.quadTo(cx + rad * 0.18f, cy + rad * 0.18f, cx, cy + rad)
        path.quadTo(cx - rad * 0.18f, cy + rad * 0.18f, cx - rad, cy)
        path.quadTo(cx - rad * 0.18f, cy - rad * 0.18f, cx, cy - rad)
        path.close()
        fillPaint.color = color
        c.drawPath(path, fillPaint)
    }

    private fun drawCheckmarkSuccessDraw(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.94f + 0.06f * sin(t * 5f)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, 0f, r * 0.78f * pulse, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.75f).toInt(), 167, 243, 208)
        strokePaint.strokeWidth = r * 0.07f
        c.drawCircle(0f, 0f, r * 0.90f, strokePaint)

        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.16f
        path.reset()
        path.moveTo(-r * 0.34f, r * 0.04f)
        path.lineTo(-r * 0.08f, r * 0.30f)
        path.lineTo(r * 0.38f, -r * 0.26f)
        c.drawPath(path, strokePaint)
    }

    private fun drawMegaphoneBlastWaves(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Megaphone cone
        path.reset()
        path.moveTo(-r * 0.56f, -r * 0.14f)
        path.lineTo(r * 0.24f, -r * 0.48f)
        path.lineTo(r * 0.24f, r * 0.48f)
        path.lineTo(-r * 0.56f, r * 0.14f)
        path.close()
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawPath(path, fillPaint)

        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.70f, -r * 0.16f, -r * 0.48f, r * 0.16f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        rectF.set(-r * 0.36f, r * 0.16f, -r * 0.20f, r * 0.54f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)

        // Sound wave arcs
        strokePaint.strokeWidth = r * 0.075f
        for (i in 0..2) {
            val waveAlpha = (alpha * (0.4f + 0.55f * abs(sin(t * 7f - i * 0.9f)))).toInt()
            strokePaint.color = Color.argb(waveAlpha, 56, 189, 248)
            val rad = r * (0.46f + i * 0.18f)
            rectF.set(-rad + r * 0.22f, -rad, rad + r * 0.22f, rad)
            c.drawArc(rectF, -42f, 84f, false, strokePaint)
        }
    }

    private fun drawCoinStackGrow(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        val barHeights = floatArrayOf(0.45f, 0.72f, 1.05f)
        val xPos = floatArrayOf(-r * 0.50f, 0f, r * 0.50f)
        for (i in 0..2) {
            val anim = 0.75f + 0.25f * abs(sin(t * 4f + i * 0.8f))
            val topY = r * 0.56f - r * barHeights[i] * anim
            rectF.set(xPos[i] - r * 0.18f, topY, xPos[i] + r * 0.18f, r * 0.56f)
            fillPaint.color = Color.argb(alpha, 245, 158, 11)
            c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
            strokePaint.color = Color.argb(alpha, 253, 224, 71)
            strokePaint.strokeWidth = r * 0.035f
            c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, strokePaint)
        }
        // Floating dollar coin top
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(r * 0.50f, -r * 0.62f, r * 0.22f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.26f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText("$", r * 0.50f, -r * 0.53f, textPaint)
    }

    private fun drawSpotlightStageBeam(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, typeface: Typeface?) {
        val swing = sin(t * 3.2f) * r * 0.30f
        // Left beam
        path.reset()
        path.moveTo(-r * 0.74f, -r * 0.82f)
        path.lineTo(-r * 0.28f + swing, r * 0.68f)
        path.lineTo(r * 0.24f + swing, r * 0.68f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 56, 189, 248)
        c.drawPath(path, fillPaint)

        // Right beam
        path.reset()
        path.moveTo(r * 0.74f, -r * 0.82f)
        path.lineTo(-r * 0.24f - swing, r * 0.68f)
        path.lineTo(r * 0.28f - swing, r * 0.68f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 250, 204, 21)
        c.drawPath(path, fillPaint)

        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, r * 0.14f, r * 0.42f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, r * 0.14f, r * 0.42f, strokePaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.24f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(6).ifBlank { "STAR" }, 0f, r * 0.22f, textPaint)
    }

    private fun drawSocialShareNetwork(c: Canvas, r: Float, t: Float, alpha: Int) {
        val ax = -r * 0.56f
        val ay = 0f
        val bx = r * 0.48f
        val by1 = -r * 0.50f
        val by2 = r * 0.50f

        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(ax, ay, bx, by1, strokePaint)
        c.drawLine(ax, ay, bx, by2, strokePaint)

        // Traveling data packet dots
        val p = (t * 1.4f) % 1f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(ax + (bx - ax) * p, ay + (by1 - ay) * p, r * 0.09f, fillPaint)
        c.drawCircle(ax + (bx - ax) * p, ay + (by2 - ay) * p, r * 0.09f, fillPaint)

        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(ax, ay, r * 0.24f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(bx, by1, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 139, 92, 246)
        c.drawCircle(bx, by2, r * 0.22f, fillPaint)
    }
}
