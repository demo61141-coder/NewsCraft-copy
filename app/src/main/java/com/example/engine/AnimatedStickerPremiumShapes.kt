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
 * Zero-Allocation Canvas Renderer for 12 Premium Broadcast, Documentary,
 * Holographic, Podcast & Prestige Vector Sticker Primitives.
 */
object AnimatedStickerPremiumShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawPremium(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String = kind.bnTitle,
        typeface: Typeface? = null
    ) {
        when (kind) {
            AnimatedStickerKind.GOLD_CROWN_VIP -> drawGoldCrown(c, r, t, alpha)
            AnimatedStickerKind.CINEMA_CLAPPER_SLATE -> drawCinemaClapper(c, r, t, alpha)
            AnimatedStickerKind.LIVE_STREAM_PULSE -> drawLiveStreamPulse(c, r, t, alpha, typeface)
            AnimatedStickerKind.HOLO_GLOBE_WIRE -> drawHoloGlobe(c, r, t, alpha)
            AnimatedStickerKind.DNA_HELIX_SCIENCE -> drawDnaHelix(c, r, t, alpha)
            AnimatedStickerKind.CYBER_LOCK_VAULT -> drawCyberVault(c, r, t, alpha)
            AnimatedStickerKind.AUDIO_VINYL_SPIN -> drawVinylSpin(c, r, t, alpha)
            AnimatedStickerKind.PODCAST_STUDIO_MIC -> drawPodcastMic(c, r, t, alpha)
            AnimatedStickerKind.MEDAL_RIBBON_HONOR -> drawHonorMedal(c, r, t, alpha)
            AnimatedStickerKind.WEATHER_RADAR_DOPPLER -> drawDopplerRadar(c, r, t, alpha)
            AnimatedStickerKind.CRYPTO_DIAMOND_GEM -> drawDiamondGem(c, r, t, alpha)
            AnimatedStickerKind.TIMELINE_MILESTONE_ARC -> drawTimelineArc(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.STARBURST_CALLOUT -> drawStarburstCallout(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.EVIDENCE_POINTER_SCENE -> drawEvidencePointerScene(c, r, t, alpha)
            AnimatedStickerKind.TALKING_CITIZEN_FIG -> drawTalkingCitizenFig(c, r, t, alpha)
            AnimatedStickerKind.MIGRATION_TRAVEL_ARC -> drawMigrationTravelArc(c, r, t, alpha)
            else -> Unit
        }
    }

    private fun drawGoldCrown(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.85f + 0.15f * sin(t * 4.2f)
        fillPaint.color = Color.argb((alpha * 0.24f * pulse).toInt(), 250, 204, 21)
        c.drawCircle(0f, -r * 0.04f, r * 0.82f, fillPaint)

        // Crown body
        path.reset()
        path.moveTo(-r * 0.62f, r * 0.36f)
        path.lineTo(-r * 0.70f, -r * 0.24f)
        path.lineTo(-r * 0.32f, r * 0.04f)
        path.lineTo(0f, -r * 0.48f)
        path.lineTo(r * 0.32f, r * 0.04f)
        path.lineTo(r * 0.70f, -r * 0.24f)
        path.lineTo(r * 0.62f, r * 0.36f)
        path.close()
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawPath(path, fillPaint)

        strokePaint.color = Color.argb(alpha, 254, 240, 138)
        strokePaint.strokeWidth = r * 0.06f
        c.drawPath(path, strokePaint)

        // Velvet base band
        rectF.set(-r * 0.64f, r * 0.36f, r * 0.64f, r * 0.56f)
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        // Jewels at peaks & center
        val jewelColors = intArrayOf(Color.rgb(56, 189, 248), Color.rgb(244, 63, 94), Color.rgb(16, 185, 129))
        val ptsX = floatArrayOf(-r * 0.70f, 0f, r * 0.70f)
        val ptsY = floatArrayOf(-r * 0.26f, -r * 0.50f, -r * 0.26f)
        for (i in 0..2) {
            fillPaint.color = applyAlpha(jewelColors[i], alpha)
            c.drawCircle(ptsX[i], ptsY[i], r * 0.11f * (0.9f + 0.15f * sin(t * 5f + i)), fillPaint)
        }
    }

    private fun drawCinemaClapper(c: Canvas, r: Float, t: Float, alpha: Int) {
        val snap = abs(sin(t * 3.2f))
        val clapAngle = -24f * snap

        // Slate bottom rectangle
        rectF.set(-r * 0.68f, -r * 0.18f, r * 0.68f, r * 0.62f)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.05f
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, strokePaint)

        // Timecode lines on slate
        strokePaint.color = Color.argb((alpha * 0.75f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = r * 0.045f
        c.drawLine(-r * 0.48f, r * 0.12f, r * 0.48f, r * 0.12f, strokePaint)
        c.drawLine(-r * 0.48f, r * 0.34f, r * 0.18f, r * 0.34f, strokePaint)
        fillPaint.color = Color.argb(alpha, 244, 63, 94)
        c.drawCircle(r * 0.42f, r * 0.34f, r * 0.09f, fillPaint)

        // Animated clapper top bar
        c.save()
        c.rotate(clapAngle, -r * 0.65f, -r * 0.18f)
        rectF.set(-r * 0.68f, -r * 0.46f, r * 0.68f, -r * 0.18f)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        for (i in 0..3) {
            val sx = -r * 0.56f + i * r * 0.34f
            c.drawRect(sx, -r * 0.44f, sx + r * 0.16f, -r * 0.20f, fillPaint)
        }
        c.restore()
    }

    private fun drawLiveStreamPulse(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        // Expanding broadcast waves
        for (i in 0..2) {
            val p = ((t * 0.9f + i * 0.33f) % 1f)
            val rad = r * (0.48f + p * 0.48f)
            strokePaint.color = Color.argb((alpha * (1f - p) * 0.75f).toInt(), 244, 63, 94)
            strokePaint.strokeWidth = r * 0.05f
            c.drawCircle(0f, 0f, rad, strokePaint)
        }

        // Pill housing
        rectF.set(-r * 0.74f, -r * 0.30f, r * 0.74f, r * 0.30f)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRoundRect(rectF, r * 0.28f, r * 0.28f, fillPaint)
        strokePaint.color = Color.argb(alpha, 254, 205, 211)
        strokePaint.strokeWidth = r * 0.045f
        c.drawRoundRect(rectF, r * 0.28f, r * 0.28f, strokePaint)

        // Blinking dot + LIVE label
        val blink = 0.45f + 0.55f * abs(sin(t * 6.0f))
        fillPaint.color = Color.argb((alpha * blink).toInt(), 255, 255, 255)
        c.drawCircle(-r * 0.42f, 0f, r * 0.11f, fillPaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        textPaint.textSize = r * 0.34f
        c.drawText("LIVE", r * 0.14f, r * 0.12f, textPaint)
    }

    private fun drawHoloGlobe(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 6, 182, 212)
        c.drawCircle(0f, 0f, r * 0.76f, fillPaint)

        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.055f
        c.drawCircle(0f, 0f, r * 0.66f, strokePaint)

        // Rotating meridians
        strokePaint.strokeWidth = r * 0.035f
        for (i in 0..2) {
            val phase = abs(cos((t * 1.4f + i * 1.047f).toDouble())).toFloat().coerceAtLeast(0.15f)
            rectF.set(-r * 0.66f * phase, -r * 0.66f, r * 0.66f * phase, r * 0.66f)
            strokePaint.color = Color.argb((alpha * 0.72f).toInt(), 34, 211, 238)
            c.drawOval(rectF, strokePaint)
        }
        // Equator + tropic lines
        c.drawLine(-r * 0.66f, 0f, r * 0.66f, 0f, strokePaint)
        c.drawLine(-r * 0.56f, -r * 0.32f, r * 0.56f, -r * 0.32f, strokePaint)
        c.drawLine(-r * 0.56f, r * 0.32f, r * 0.56f, r * 0.32f, strokePaint)

        // Orbiting satellite node
        val ang = t * 2.8f
        val sx = cos(ang) * r * 0.82f
        val sy = sin(ang) * r * 0.32f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(sx, sy, r * 0.10f, fillPaint)
    }

    private fun drawDnaHelix(c: Canvas, r: Float, t: Float, alpha: Int) {
        val steps = 7
        for (i in 0 until steps) {
            val frac = i / (steps - 1f)
            val y = -r * 0.68f + frac * r * 1.36f
            val wave = sin(t * 4.0f + frac * PI.toFloat() * 2.2f)
            val x1 = wave * r * 0.44f
            val x2 = -wave * r * 0.44f

            strokePaint.color = Color.argb((alpha * 0.70f).toInt(), 167, 139, 250)
            strokePaint.strokeWidth = r * 0.04f
            c.drawLine(x1, y, x2, y, strokePaint)

            fillPaint.color = Color.argb(alpha, 56, 189, 248)
            c.drawCircle(x1, y, r * 0.09f, fillPaint)

            fillPaint.color = Color.argb(alpha, 236, 72, 153)
            c.drawCircle(x2, y, r * 0.09f, fillPaint)
        }
    }

    private fun drawCyberVault(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Outer security ring
        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 16, 185, 129)
        strokePaint.strokeWidth = r * 0.05f
        c.drawCircle(0f, 0f, r * 0.82f, strokePaint)

        // Shackle
        rectF.set(-r * 0.30f, -r * 0.64f, r * 0.30f, -r * 0.02f)
        strokePaint.color = Color.argb(alpha, 52, 211, 153)
        strokePaint.strokeWidth = r * 0.11f
        c.drawArc(rectF, 180f, 180f, false, strokePaint)

        // Vault body
        rectF.set(-r * 0.48f, -r * 0.18f, r * 0.48f, r * 0.58f)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        strokePaint.strokeWidth = r * 0.06f
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)

        // Keyhole + scanning laser
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.14f, r * 0.11f, fillPaint)
        c.drawRect(-r * 0.05f, r * 0.18f, r * 0.05f, r * 0.38f, fillPaint)

        val scanY = -r * 0.12f + ((t * 0.8f) % 1f) * r * 0.64f
        strokePaint.color = Color.argb(alpha, 34, 211, 238)
        strokePaint.strokeWidth = r * 0.045f
        c.drawLine(-r * 0.42f, scanY, r * 0.42f, scanY, strokePaint)
    }

    private fun drawVinylSpin(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        c.rotate((t * 140f) % 360f)

        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, 0f, r * 0.78f, fillPaint)

        strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = r * 0.03f
        c.drawCircle(0f, 0f, r * 0.64f, strokePaint)
        c.drawCircle(0f, 0f, r * 0.50f, strokePaint)

        // Highlight reflective arc
        rectF.set(-r * 0.58f, -r * 0.58f, r * 0.58f, r * 0.58f)
        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = r * 0.05f
        c.drawArc(rectF, -35f, 70f, false, strokePaint)
        c.drawArc(rectF, 145f, 70f, false, strokePaint)

        // Center crimson label
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(0f, 0f, r * 0.28f, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(0f, 0f, r * 0.07f, fillPaint)

        c.restore()
    }

    private fun drawPodcastMic(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Sound wave arcs left/right
        for (i in 0..1) {
            val pulse = 0.6f + 0.4f * abs(sin(t * 5.2f + i * 1.1f))
            val arcR = r * (0.55f + i * 0.20f)
            rectF.set(-arcR, -arcR - r * 0.14f, arcR, arcR - r * 0.14f)
            strokePaint.color = Color.argb((alpha * pulse).toInt(), 6, 182, 212)
            strokePaint.strokeWidth = r * 0.05f
            c.drawArc(rectF, -35f, 70f, false, strokePaint)
            c.drawArc(rectF, 145f, 70f, false, strokePaint)
        }

        // Mic capsule
        rectF.set(-r * 0.24f, -r * 0.58f, r * 0.24f, r * 0.12f)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawRoundRect(rectF, r * 0.24f, r * 0.24f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.055f
        c.drawRoundRect(rectF, r * 0.24f, r * 0.24f, strokePaint)

        // Shock mount U & stand
        rectF.set(-r * 0.38f, -r * 0.24f, r * 0.38f, r * 0.26f)
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.06f
        c.drawArc(rectF, 0f, 180f, false, strokePaint)
        c.drawLine(0f, r * 0.26f, 0f, r * 0.56f, strokePaint)
        c.drawLine(-r * 0.28f, r * 0.56f, r * 0.28f, r * 0.56f, strokePaint)
    }

    private fun drawHonorMedal(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Ribbons
        path.reset()
        path.moveTo(-r * 0.34f, -r * 0.72f)
        path.lineTo(0f, -r * 0.10f)
        path.lineTo(-r * 0.12f, -r * 0.72f)
        path.close()
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawPath(path, fillPaint)

        path.reset()
        path.moveTo(r * 0.34f, -r * 0.72f)
        path.lineTo(0f, -r * 0.10f)
        path.lineTo(r * 0.12f, -r * 0.72f)
        path.close()
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawPath(path, fillPaint)

        // Gold disc
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(0f, r * 0.18f, r * 0.48f, fillPaint)
        strokePaint.color = Color.argb(alpha, 254, 240, 138)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, r * 0.18f, r * 0.48f, strokePaint)

        // Inner pulsing star
        val sc = 0.88f + 0.12f * sin(t * 4.5f)
        path.reset()
        for (i in 0 until 10) {
            val rad = if (i % 2 == 0) r * 0.28f * sc else r * 0.12f * sc
            val ang = -PI / 2 + i * (PI / 5)
            val px = (cos(ang) * rad).toFloat()
            val py = r * 0.18f + (sin(ang) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawPath(path, fillPaint)
    }

    private fun drawDopplerRadar(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 8, 28, 42)
        c.drawCircle(0f, 0f, r * 0.78f, fillPaint)

        // Swirling storm rings
        c.save()
        c.rotate((t * 110f) % 360f)
        strokePaint.strokeWidth = r * 0.07f
        for (ring in 1..3) {
            val rr = r * (0.20f * ring + 0.08f)
            rectF.set(-rr, -rr, rr, rr)
            strokePaint.color = when (ring) {
                1 -> Color.argb(alpha, 239, 68, 68)
                2 -> Color.argb(alpha, 250, 204, 21)
                else -> Color.argb(alpha, 16, 185, 129)
            }
            c.drawArc(rectF, 0f, 235f, false, strokePaint)
        }
        c.restore()

        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(0f, 0f, r * 0.10f, fillPaint)
    }

    private fun drawDiamondGem(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.92f + 0.08f * sin(t * 4.5f)
        c.save()
        c.scale(pulse, pulse)

        path.reset()
        path.moveTo(-r * 0.42f, -r * 0.48f)
        path.lineTo(r * 0.42f, -r * 0.48f)
        path.lineTo(r * 0.70f, -r * 0.08f)
        path.lineTo(0f, r * 0.66f)
        path.lineTo(-r * 0.70f, -r * 0.08f)
        path.close()
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawPath(path, fillPaint)

        // Center bright facet
        path.reset()
        path.moveTo(-r * 0.24f, -r * 0.48f)
        path.lineTo(r * 0.24f, -r * 0.48f)
        path.lineTo(r * 0.34f, -r * 0.08f)
        path.lineTo(0f, r * 0.66f)
        path.lineTo(-r * 0.34f, -r * 0.08f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.55f).toInt(), 186, 230, 253)
        c.drawPath(path, fillPaint)

        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.05f
        c.drawLine(-r * 0.70f, -r * 0.08f, r * 0.70f, -r * 0.08f, strokePaint)
        c.restore()
    }

    private fun drawTimelineArc(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        rectF.set(-r * 0.72f, -r * 0.42f, r * 0.72f, r * 0.68f)
        strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = r * 0.07f
        c.drawArc(rectF, 195f, 150f, false, strokePaint)

        val sweep = ((t * 0.5f) % 1f) * 150f
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawArc(rectF, 195f, sweep, false, strokePaint)

        // 3 milestone dots
        val angles = doubleArrayOf(Math.toRadians(205.0), Math.toRadians(270.0), Math.toRadians(335.0))
        val rx = r * 0.72f
        val ry = r * 0.55f
        for ((idx, ang) in angles.withIndex()) {
            val px = (cos(ang) * rx).toFloat()
            val py = r * 0.13f + (sin(ang) * ry).toFloat()
            fillPaint.color = if (idx == 1) Color.argb(alpha, 56, 189, 248) else Color.argb(alpha, 250, 204, 21)
            c.drawCircle(px, py, r * 0.11f, fillPaint)
        }

        if (labelText.isNotBlank()) {
            textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
            textPaint.color = Color.argb(alpha, 255, 255, 255)
            textPaint.textSize = r * 0.24f
            c.drawText(labelText.take(14), 0f, r * 0.48f, textPaint)
        }
    }

    private fun drawStarburstCallout(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val scale = 0.94f + 0.06f * abs(sin(t * 4.5f))
        c.save()
        c.rotate(-6f)
        c.scale(scale, scale)

        // 18-point jagged editorial starburst in Ochre #E8A548 with dark ink outline
        val points = 18
        path.reset()
        for (i in 0 until points * 2) {
            val rad = if (i % 2 == 0) r * 0.88f else r * 0.62f
            val ang = -PI / 2 + i * (PI / points)
            val px = (cos(ang) * rad).toFloat()
            val py = (sin(ang) * rad * 0.86f).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()

        fillPaint.color = Color.argb(alpha, 232, 165, 72)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 16, 26, 25)
        strokePaint.strokeWidth = r * 0.055f
        c.drawPath(path, strokePaint)

        val display = labelText.ifBlank { "আতংক" }.take(14)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = Color.argb(alpha, 16, 26, 25)
        textPaint.textSize = (r * 0.32f).coerceAtLeast(10f)
        val measured = textPaint.measureText(display)
        if (measured > r * 1.15f && measured > 1f) {
            textPaint.textSize *= ((r * 1.15f) / measured)
        }
        c.drawText(display, 0f, textPaint.textSize * 0.34f, textPaint)
        c.restore()
    }

    private fun drawEvidencePointerScene(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Outer cream parchment ring + earthy charcoal center
        rectF.set(-r * 0.82f, -r * 0.58f, r * 0.82f, r * 0.58f)
        fillPaint.color = Color.argb(alpha, 241, 236, 224)
        c.drawOval(rectF, fillPaint)
        rectF.set(-r * 0.72f, -r * 0.50f, r * 0.72f, r * 0.50f)
        fillPaint.color = Color.argb(alpha, 43, 36, 27)
        c.drawOval(rectF, fillPaint)

        // Crimson evidence specks
        val dots = floatArrayOf(-0.42f, -0.22f, 0.36f, -0.26f, -0.32f, 0.28f, 0.40f, 0.24f)
        for (i in dots.indices step 2) {
            fillPaint.color = Color.argb((alpha * 0.86f).toInt(), 179, 38, 30)
            c.drawCircle(r * dots[i], r * dots[i + 1], r * 0.065f, fillPaint)
        }

        // Wrapped object & thorn pins
        rectF.set(-r * 0.42f, -r * 0.20f, r * 0.42f, r * 0.20f)
        fillPaint.color = Color.argb(alpha, 247, 243, 234)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 179, 38, 30)
        c.drawCircle(-r * 0.08f, 0f, r * 0.13f, fillPaint)

        strokePaint.color = Color.argb(alpha, 216, 198, 144)
        strokePaint.strokeWidth = r * 0.045f
        for (pIdx in -2..2) {
            val px = pIdx * r * 0.14f
            val bob = sin(t * 4f + pIdx) * r * 0.02f
            c.drawLine(px, -r * 0.05f + bob, px + r * 0.05f, -r * 0.26f + bob, strokePaint)
        }

        // Golden pointer line to upper-right label dot
        strokePaint.color = Color.argb(alpha, 232, 165, 72)
        strokePaint.strokeWidth = r * 0.045f
        c.drawLine(0f, -r * 0.18f, r * 0.56f, -r * 0.68f, strokePaint)
        fillPaint.color = Color.argb(alpha, 232, 165, 72)
        c.drawCircle(0f, -r * 0.18f, r * 0.07f, fillPaint)
    }

    private fun drawTalkingCitizenFig(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bobY = sin(t * 2.8f) * r * 0.04f
        c.save()
        c.translate(0f, bobY)

        fillPaint.color = Color.argb(alpha, 16, 32, 29)
        // Torso
        path.reset()
        path.moveTo(-r * 0.36f, -r * 0.06f)
        path.quadTo(0f, -r * 0.20f, r * 0.36f, -r * 0.06f)
        path.lineTo(r * 0.44f, r * 0.72f)
        path.lineTo(-r * 0.44f, r * 0.72f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawCircle(0f, -r * 0.40f, r * 0.26f, fillPaint)

        strokePaint.color = Color.argb(alpha, 111, 179, 165)
        strokePaint.strokeWidth = r * 0.04f
        c.drawPath(path, strokePaint)
        c.drawCircle(0f, -r * 0.40f, r * 0.26f, strokePaint)

        // Eyes & animated talking mouth
        fillPaint.color = Color.argb(alpha, 241, 236, 224)
        c.drawCircle(-r * 0.09f, -r * 0.46f, r * 0.036f, fillPaint)
        c.drawCircle(r * 0.09f, -r * 0.46f, r * 0.036f, fillPaint)
        val mouthH = r * (0.035f + 0.045f * abs(sin(t * 9.5f)))
        rectF.set(-r * 0.07f, -r * 0.34f - mouthH * 0.5f, r * 0.07f, -r * 0.34f + mouthH * 0.5f)
        c.drawRoundRect(rectF, mouthH * 0.4f, mouthH * 0.4f, fillPaint)

        c.restore()
    }

    private fun drawMigrationTravelArc(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Curved travel route from left golden node to right parchment home node
        path.reset()
        path.moveTo(-r * 0.66f, r * 0.22f)
        path.quadTo(0f, -r * 0.68f, r * 0.66f, r * 0.22f)

        strokePaint.color = Color.argb((alpha * 0.30f).toInt(), 241, 236, 224)
        strokePaint.strokeWidth = r * 0.06f
        c.drawPath(path, strokePaint)

        // Sweeping progress dot along quadratic arc
        val u = (t * 0.6f) % 1f
        val oneMinusU = 1f - u
        val dotX = oneMinusU * oneMinusU * (-r * 0.66f) + 2f * oneMinusU * u * 0f + u * u * (r * 0.66f)
        val dotY = oneMinusU * oneMinusU * (r * 0.22f) + 2f * oneMinusU * u * (-r * 0.68f) + u * u * (r * 0.22f)

        strokePaint.color = Color.argb(alpha, 232, 165, 72)
        c.drawPath(path, strokePaint)

        fillPaint.color = Color.argb(alpha, 232, 165, 72)
        c.drawCircle(-r * 0.66f, r * 0.22f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 241, 236, 224)
        c.drawCircle(r * 0.66f, r * 0.22f, r * 0.14f, fillPaint)

        fillPaint.color = Color.argb(alpha, 255, 225, 77)
        c.drawCircle(dotX, dotY, r * 0.11f, fillPaint)
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val combined = (Color.alpha(argb) * alpha) / 255
        return Color.argb(combined, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
