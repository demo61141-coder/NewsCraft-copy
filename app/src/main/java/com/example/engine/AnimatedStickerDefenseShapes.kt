package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * 12 dedicated animated 2D Defense, Fighter Jet, Airspace Radar & Geopolitical vector primitives (`DEF_*`).
 */
object AnimatedStickerDefenseShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val path = Path()
    private val rectF = RectF()

    fun drawDefenseShape(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        when (kind) {
            AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT -> drawFighterJet(c, r, t, alpha)
            AnimatedStickerKind.DEF_RADAR_UFO_LOCK -> drawRadarUfoLock(c, r, t, alpha)
            AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY -> drawAirDefenseBattery(c, r, t, alpha)
            AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL -> drawNavalFrigate(c, r, t, alpha)
            AnimatedStickerKind.DEF_CYBER_SHIELD_DOME -> drawCyberShield(c, r, t, alpha)
            AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT -> drawReconSatellite(c, r, t, alpha)
            AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC -> drawMissileArc(c, r, t, alpha)
            AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE -> drawArmedForcesHonor(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.DEF_HELI_RESCUE_HOVER -> drawTacticalHeli(c, r, t, alpha)
            AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE -> drawBorderTower(c, r, t, alpha)
            AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP -> drawTacticalMap(c, r, t, alpha)
            AnimatedStickerKind.DEF_SONAR_PING_WAVE -> drawSonarWave(c, r, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawFighterJet(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        val bank = sin(t * 2.8f) * 6f
        c.rotate(-24f + bank)
        // Afterburner flame
        val flameLen = r * (0.42f + 0.16f * abs(sin(t * 22f)))
        fillPaint.color = Color.argb(alpha, 249, 115, 22)
        path.reset()
        path.moveTo(-r * 0.42f, -r * 0.08f)
        path.lineTo(-r * 0.42f - flameLen, 0f)
        path.lineTo(-r * 0.42f, r * 0.08f)
        path.close()
        c.drawPath(path, fillPaint)

        // Fighter wings & delta fuselage
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        path.reset()
        path.moveTo(r * 0.85f, 0f)
        path.lineTo(r * 0.10f, -r * 0.14f)
        path.lineTo(-r * 0.36f, -r * 0.72f)
        path.lineTo(-r * 0.56f, -r * 0.62f)
        path.lineTo(-r * 0.40f, -r * 0.14f)
        path.lineTo(-r * 0.58f, -r * 0.24f)
        path.lineTo(-r * 0.52f, 0f)
        path.lineTo(-r * 0.58f, r * 0.24f)
        path.lineTo(-r * 0.40f, r * 0.14f)
        path.lineTo(-r * 0.56f, r * 0.62f)
        path.lineTo(-r * 0.36f, r * 0.72f)
        path.lineTo(r * 0.10f, r * 0.14f)
        path.close()
        c.drawPath(path, fillPaint)

        // Cockpit glass canopy
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(r * 0.12f, -r * 0.07f, r * 0.48f, r * 0.07f)
        c.drawOval(rectF, fillPaint)
        c.restore()
    }

    private fun drawRadarUfoLock(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.92f + 0.10f * sin(t * 5.2f)
        strokePaint.color = Color.argb((alpha * 0.78f).toInt(), 34, 211, 238)
        strokePaint.strokeWidth = (r * 0.06f).coerceAtLeast(2f)
        c.drawCircle(0f, 0f, r * 0.82f * pulse, strokePaint)
        c.drawCircle(0f, 0f, r * 0.48f, strokePaint)

        // Target lock brackets around unknown aerial craft
        val rot = (t * 68f) % 360f
        c.save()
        c.rotate(rot)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawLine(0f, 0f, r * 0.76f, 0f, strokePaint)
        c.restore()

        // UFO saucer silhouette inside target lock
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.30f, -r * 0.16f, r * 0.30f, r * 0.12f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.46f, -r * 0.04f, r * 0.46f, r * 0.16f)
        c.drawOval(rectF, fillPaint)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, r * 0.06f, r * 0.06f, fillPaint)
    }

    private fun drawAirDefenseBattery(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Armored SAM launcher platform + angled missile tubes
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.72f, r * 0.34f, r * 0.72f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)

        c.save()
        c.rotate(-42f)
        fillPaint.color = Color.argb(alpha, 100, 116, 139)
        rectF.set(-r * 0.36f, -r * 0.18f, r * 0.42f, r * 0.18f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        // Launching rocket tip
        val shoot = (t * 0.9f) % 1f
        val mx = r * (0.28f + shoot * 0.48f)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        path.reset()
        path.moveTo(mx + r * 0.24f, 0f)
        path.lineTo(mx, -r * 0.10f)
        path.lineTo(mx, r * 0.10f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb((alpha * (1f - shoot)).toInt(), 250, 204, 21)
        c.drawCircle(mx - r * 0.08f, 0f, r * 0.12f, fillPaint)
        c.restore()
    }

    private fun drawNavalFrigate(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 2.5f) * r * 0.04f
        c.save()
        c.translate(0f, bob)
        // Bridge & radar mast
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        rectF.set(-r * 0.26f, -r * 0.36f, r * 0.22f, r * 0.10f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = (r * 0.05f).coerceAtLeast(2f)
        c.drawLine(0f, -r * 0.36f, 0f, -r * 0.64f, strokePaint)

        // Grey naval hull
        fillPaint.color = Color.argb(alpha, 100, 116, 139)
        path.reset()
        path.moveTo(-r * 0.80f, r * 0.10f)
        path.lineTo(r * 0.88f, r * 0.02f)
        path.lineTo(r * 0.66f, r * 0.42f)
        path.lineTo(-r * 0.66f, r * 0.42f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()

        // Sea wave streak
        strokePaint.color = Color.argb((alpha * 0.72f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = (r * 0.06f).coerceAtLeast(2f)
        c.drawLine(-r * 0.86f, r * 0.56f, r * 0.86f, r * 0.56f, strokePaint)
    }

    private fun drawCyberShield(c: Canvas, r: Float, t: Float, alpha: Int) {
        val glow = 0.90f + 0.08f * sin(t * 4.5f)
        path.reset()
        path.moveTo(0f, -r * 0.85f * glow)
        path.lineTo(r * 0.72f * glow, -r * 0.50f)
        path.quadTo(r * 0.68f, r * 0.44f, 0f, r * 0.88f)
        path.quadTo(-r * 0.68f, r * 0.44f, -r * 0.72f * glow, -r * 0.50f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.88f).toInt(), 15, 23, 42)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 34, 211, 238)
        strokePaint.strokeWidth = (r * 0.08f).coerceAtLeast(2.4f)
        c.drawPath(path, strokePaint)

        // Emerald sovereignty star inside shield
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, -r * 0.04f, r * 0.24f, fillPaint)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, -r * 0.04f, r * 0.13f, fillPaint)
    }

    private fun drawReconSatellite(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        c.rotate(-22f + sin(t * 2f) * 8f)
        // Solar wings
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        rectF.set(-r * 0.86f, -r * 0.18f, -r * 0.28f, r * 0.18f)
        c.drawRoundRect(rectF, 6f, 6f, fillPaint)
        rectF.set(r * 0.28f, -r * 0.18f, r * 0.86f, r * 0.18f)
        c.drawRoundRect(rectF, 6f, 6f, fillPaint)
        // Core bus
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.22f, -r * 0.26f, r * 0.22f, r * 0.26f)
        c.drawRoundRect(rectF, 8f, 8f, fillPaint)
        c.restore()

        // Downward telemetry signal arcs
        val wave = (t * 2.2f) % 1f
        strokePaint.color = Color.argb((alpha * (1f - wave)).toInt(), 34, 211, 238)
        strokePaint.strokeWidth = (r * 0.05f).coerceAtLeast(2f)
        val arcR = r * (0.28f + wave * 0.55f)
        rectF.set(-arcR, 0f, arcR, arcR * 1.4f)
        c.drawArc(rectF, 35f, 110f, false, strokePaint)
    }

    private fun drawMissileArc(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.color = Color.argb((alpha * 0.72f).toInt(), 245, 158, 11)
        strokePaint.strokeWidth = (r * 0.06f).coerceAtLeast(2f)
        path.reset()
        path.moveTo(-r * 0.76f, r * 0.56f)
        path.quadTo(0f, -r * 0.90f, r * 0.76f, r * 0.36f)
        c.drawPath(path, strokePaint)

        // Intercept burst near apex
        val flash = 0.7f + 0.35f * abs(sin(t * 9f))
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(r * 0.06f, -r * 0.20f, r * 0.22f * flash, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(r * 0.06f, -r * 0.20f, r * 0.11f * flash, fillPaint)
    }

    private fun drawArmedForcesHonor(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, typeface: Typeface?) {
        // Golden laurel crescent + red-green circular crest
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = (r * 0.08f).coerceAtLeast(2.4f)
        rectF.set(-r * 0.78f, -r * 0.78f, r * 0.78f, r * 0.78f)
        c.drawArc(rectF, 25f, 130f, false, strokePaint)
        c.drawArc(rectF, 205f, 130f, false, strokePaint)

        fillPaint.color = Color.argb(alpha, 6, 95, 70)
        c.drawCircle(0f, 0f, r * 0.54f, fillPaint)
        val pulse = 0.92f + 0.08f * sin(t * 4f)
        fillPaint.color = Color.argb(alpha, 220, 38, 38)
        c.drawCircle(0f, 0f, r * 0.25f * pulse, fillPaint)

        if (labelText.isNotBlank()) {
            textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
            textPaint.textSize = (r * 0.22f).coerceIn(10f, 28f)
            textPaint.color = Color.argb(alpha, 255, 255, 255)
            c.drawText(labelText.take(14), 0f, r * 0.86f, textPaint)
        }
    }

    private fun drawTacticalHeli(c: Canvas, r: Float, t: Float, alpha: Int) {
        val hover = sin(t * 4f) * r * 0.06f
        c.save()
        c.translate(0f, hover)
        // Spinning rotor blur
        val rotorW = r * (0.45f + 0.45f * abs(cos(t * 24f)))
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = (r * 0.07f).coerceAtLeast(2f)
        c.drawLine(-rotorW, -r * 0.44f, rotorW, -r * 0.44f, strokePaint)
        c.drawLine(0f, -r * 0.44f, 0f, -r * 0.22f, strokePaint)

        // Tail boom
        fillPaint.color = Color.argb(alpha, 71, 85, 105)
        rectF.set(-r * 0.82f, -r * 0.08f, -r * 0.20f, r * 0.06f)
        c.drawRoundRect(rectF, 6f, 6f, fillPaint)

        // Fuselage & tinted glass
        fillPaint.color = Color.argb(alpha, 30, 58, 138)
        rectF.set(-r * 0.34f, -r * 0.26f, r * 0.56f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(r * 0.14f, -r * 0.18f, r * 0.50f, r * 0.12f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        c.restore()
    }

    private fun drawBorderTower(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Watchtower legs + top cabin + searchlight cone
        strokePaint.color = Color.argb(alpha, 148, 163, 184)
        strokePaint.strokeWidth = (r * 0.07f).coerceAtLeast(2f)
        c.drawLine(-r * 0.38f, r * 0.72f, -r * 0.18f, -r * 0.22f, strokePaint)
        c.drawLine(r * 0.38f, r * 0.72f, r * 0.18f, -r * 0.22f, strokePaint)

        fillPaint.color = Color.argb(alpha, 22, 101, 52)
        rectF.set(-r * 0.32f, -r * 0.54f, r * 0.32f, -r * 0.18f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)

        val sweep = sin(t * 2.5f) * r * 0.28f
        path.reset()
        path.moveTo(0f, -r * 0.38f)
        path.lineTo(r * 0.82f, -r * 0.62f + sweep)
        path.lineTo(r * 0.82f, -r * 0.10f + sweep)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.34f).toInt(), 250, 204, 21)
        c.drawPath(path, fillPaint)
    }

    private fun drawTacticalMap(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 15, 23, 42)
        rectF.set(-r * 0.80f, -r * 0.64f, r * 0.80f, r * 0.64f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = (r * 0.05f).coerceAtLeast(2f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, strokePaint)

        // Flight corridor spline + animated waypoint marker
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawLine(-r * 0.54f, r * 0.30f, r * 0.48f, -r * 0.28f, strokePaint)
        val prog = (t * 0.6f) % 1f
        val wx = -r * 0.54f + (r * 1.02f) * prog
        val wy = r * 0.30f - (r * 0.58f) * prog
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(wx, wy, r * 0.12f, fillPaint)
    }

    private fun drawSonarWave(c: Canvas, r: Float, t: Float, alpha: Int) {
        for (i in 0..2) {
            val phase = ((t * 0.8f + i * 0.33f) % 1f)
            val waveAlpha = (alpha * (1f - phase)).toInt().coerceIn(0, 255)
            strokePaint.color = Color.argb(waveAlpha, 34, 211, 238)
            strokePaint.strokeWidth = (r * 0.06f).coerceAtLeast(2f)
            c.drawCircle(0f, 0f, r * (0.20f + 0.70f * phase), strokePaint)
        }
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, 0f, r * 0.18f, fillPaint)
    }
}
