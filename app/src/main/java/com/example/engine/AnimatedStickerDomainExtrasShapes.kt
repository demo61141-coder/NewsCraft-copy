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
 * Zero-Allocation Canvas Vector Drawings for 8 Missing Real-World Domains:
 * - Traffic Congestion & Signal
 * - Climate & AQI Environment
 * - Culture, Book Fair & Heritage
 * - Passport, Visa & Remittance
 * - Civic Utilities & Dengue/Drainage
 * - Cyber Scam & Phishing Shield
 * - Agro Supply Chain & Fertilizer
 * - Mental Health & Mindset Wave
 */
object AnimatedStickerDomainExtrasShapes {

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

    fun drawDomainExtra(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        when (kind) {
            AnimatedStickerKind.TRAFFIC_CONGESTION_JAM -> drawTrafficJam(c, r, t, alpha)
            AnimatedStickerKind.CLIMATE_ENVIRONMENT -> drawClimateAqi(c, r, t, alpha)
            AnimatedStickerKind.CULTURE_HERITAGE_FEST -> drawCultureHeritage(c, r, t, alpha, typeface)
            AnimatedStickerKind.PASSPORT_REMITTANCE -> drawPassportRemittance(c, r, t, alpha)
            AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC -> drawCivicUtilities(c, r, t, alpha)
            AnimatedStickerKind.SCAM_CYBER_AWARENESS -> drawScamPhishing(c, r, t, alpha)
            AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN -> drawAgroSupply(c, r, t, alpha)
            AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY -> drawMindsetHealth(c, r, t, alpha)
            else -> Unit
        }
    }

    private fun drawTrafficJam(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Traffic light housing + blinking signal + bumper cars
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.78f, -r * 0.78f, -r * 0.34f, r * 0.30f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 148, 163, 184)
        strokePaint.strokeWidth = r * 0.04f
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)

        val phase = ((t * 1.4f) % 3f).toInt()
        fillPaint.color = Color.argb(if (phase == 0) alpha else (alpha * 0.25f).toInt(), 239, 68, 68)
        c.drawCircle(-r * 0.56f, -r * 0.54f, r * 0.11f, fillPaint)
        fillPaint.color = Color.argb(if (phase == 1) alpha else (alpha * 0.25f).toInt(), 250, 204, 21)
        c.drawCircle(-r * 0.56f, -r * 0.24f, r * 0.11f, fillPaint)
        fillPaint.color = Color.argb(if (phase == 2) alpha else (alpha * 0.25f).toInt(), 16, 185, 129)
        c.drawCircle(-r * 0.56f, r * 0.06f, r * 0.11f, fillPaint)

        // Two gridlocked cars with pulsing tail lights
        val jitter = sin(t * 18f) * r * 0.02f
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(-r * 0.14f + jitter, r * 0.06f, r * 0.78f + jitter, r * 0.54f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(-r * 0.04f + jitter, r * 0.36f, r * 0.09f, fillPaint)
        c.drawCircle(r * 0.68f + jitter, r * 0.36f, r * 0.09f, fillPaint)

        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.24f, -r * 0.42f, r * 0.52f, -r * 0.04f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
    }

    private fun drawClimateAqi(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Rotating Earth globe + rising leaf + warning AQI orbit ring
        fillPaint.color = Color.argb(alpha, 14, 116, 144)
        c.drawCircle(-r * 0.08f, r * 0.10f, r * 0.58f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(-r * 0.24f, 0f, r * 0.24f, fillPaint)
        c.drawCircle(r * 0.14f, r * 0.22f, r * 0.20f, fillPaint)

        // Orbiting climate alert ring
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        rectF.set(-r * 0.78f, -r * 0.22f, r * 0.64f, r * 0.44f)
        c.save()
        c.rotate(-18f + sin(t * 2f) * 4f)
        c.drawOval(rectF, strokePaint)
        c.restore()

        // Rising sprout leaf on top right
        val bob = sin(t * 3.5f) * r * 0.05f
        path.reset()
        path.moveTo(r * 0.30f, -r * 0.10f + bob)
        path.quadTo(r * 0.85f, -r * 0.72f + bob, r * 0.82f, -r * 0.12f + bob)
        path.quadTo(r * 0.58f, r * 0.10f + bob, r * 0.30f, -r * 0.10f + bob)
        path.close()
        fillPaint.color = Color.argb(alpha, 74, 222, 128)
        c.drawPath(path, fillPaint)
    }

    private fun drawCultureHeritage(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        // Shaheed Minar inspired columns + rising sun disc + open book base
        val glow = 0.86f + 0.14f * sin(t * 3f)
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 220, 38, 38)
        c.drawCircle(0f, -r * 0.12f, r * 0.44f * glow, fillPaint)

        // Twin side & center arch pillars
        strokePaint.color = Color.argb(alpha, 248, 250, 252)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(-r * 0.50f, r * 0.42f, -r * 0.44f, -r * 0.44f, strokePaint)
        c.drawLine(r * 0.50f, r * 0.42f, r * 0.44f, -r * 0.44f, strokePaint)
        c.drawLine(-r * 0.14f, r * 0.42f, -r * 0.12f, -r * 0.68f, strokePaint)
        c.drawLine(r * 0.14f, r * 0.42f, r * 0.12f, -r * 0.68f, strokePaint)
        c.drawLine(-r * 0.12f, -r * 0.68f, r * 0.12f, -r * 0.68f, strokePaint)

        // Open book pages at bottom
        fillPaint.color = Color.argb(alpha, 254, 240, 138)
        path.reset()
        path.moveTo(0f, r * 0.36f)
        path.lineTo(-r * 0.72f, r * 0.24f)
        path.lineTo(-r * 0.66f, r * 0.72f)
        path.lineTo(0f, r * 0.80f)
        path.lineTo(r * 0.66f, r * 0.72f)
        path.lineTo(r * 0.72f, r * 0.24f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawPassportRemittance(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Passport booklet + golden globe seal + orbiting airplane trajectory
        fillPaint.color = Color.argb(alpha, 22, 101, 52)
        rectF.set(-r * 0.56f, -r * 0.64f, r * 0.36f, r * 0.64f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.05f
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)
        c.drawCircle(-r * 0.10f, -r * 0.08f, r * 0.24f, strokePaint)

        // Remittance golden badge overlapping right
        val bob = sin(t * 4f) * r * 0.05f
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(r * 0.44f, r * 0.26f + bob, r * 0.34f, fillPaint)
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.06f
        c.drawLine(r * 0.30f, r * 0.26f + bob, r * 0.58f, r * 0.26f + bob, strokePaint)
        c.drawLine(r * 0.44f, r * 0.12f + bob, r * 0.58f, r * 0.26f + bob, strokePaint)
        c.drawLine(r * 0.44f, r * 0.40f + bob, r * 0.58f, r * 0.26f + bob, strokePaint)
    }

    private fun drawCivicUtilities(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Civic gear + water drop + power bolt triangle
        val ang = t * 35f
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.09f
        for (i in 0 until 8) {
            val a = Math.toRadians((i * 45f + ang).toDouble())
            c.drawLine(
                (cos(a) * r * 0.48f).toFloat(),
                (sin(a) * r * 0.48f).toFloat(),
                (cos(a) * r * 0.72f).toFloat(),
                (sin(a) * r * 0.72f).toFloat(),
                strokePaint
            )
        }
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, 0f, r * 0.54f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, 0f, r * 0.54f, strokePaint)

        // Water droplet inside left, lightning bolt right
        path.reset()
        path.moveTo(-r * 0.18f, -r * 0.28f)
        path.quadTo(-r * 0.38f, r * 0.08f, -r * 0.18f, r * 0.24f)
        path.quadTo(r * 0.02f, r * 0.08f, -r * 0.18f, -r * 0.28f)
        path.close()
        fillPaint.color = Color.argb(alpha, 34, 211, 238)
        c.drawPath(path, fillPaint)

        path.reset()
        path.moveTo(r * 0.22f, -r * 0.30f)
        path.lineTo(r * 0.05f, r * 0.02f)
        path.lineTo(r * 0.20f, r * 0.02f)
        path.lineTo(r * 0.10f, r * 0.32f)
        path.lineTo(r * 0.34f, -r * 0.04f)
        path.lineTo(r * 0.18f, -r * 0.04f)
        path.close()
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawPath(path, fillPaint)
    }

    private fun drawScamPhishing(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Phishing hook + cracked shield + pulsing danger ring
        val pulse = 0.85f + 0.15f * abs(sin(t * 7f))
        strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 244, 63, 94)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, 0f, r * 0.84f * pulse, strokePaint)

        // Shield body
        path.reset()
        path.moveTo(0f, -r * 0.68f)
        path.lineTo(r * 0.58f, -r * 0.42f)
        path.lineTo(r * 0.48f, r * 0.24f)
        path.lineTo(0f, r * 0.72f)
        path.lineTo(-r * 0.48f, r * 0.24f)
        path.lineTo(-r * 0.58f, -r * 0.42f)
        path.close()
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 244, 63, 94)
        strokePaint.strokeWidth = r * 0.07f
        c.drawPath(path, strokePaint)

        // Phishing hook curve inside
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(r * 0.08f, -r * 0.42f, r * 0.08f, r * 0.18f, strokePaint)
        rectF.set(-r * 0.22f, -r * 0.02f, r * 0.08f, r * 0.34f)
        c.drawArc(rectF, 0f, 180f, false, strokePaint)
    }

    private fun drawAgroSupply(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Rising golden wheat stalks + supply crate + price arrow
        val sway = sin(t * 3f) * r * 0.06f
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        rectF.set(-r * 0.64f, r * 0.08f, r * 0.64f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.05f
        c.drawLine(-r * 0.64f, r * 0.38f, r * 0.64f, r * 0.38f, strokePaint)

        // Three green/gold grain ears rising above crate
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        for (i in -1..1) {
            val gx = i * r * 0.28f + sway
            c.drawOval(gx - r * 0.11f, -r * 0.66f, gx + r * 0.11f, r * 0.04f, fillPaint)
        }
        // Upward supply chain arrow
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(r * 0.42f, -r * 0.36f, r * 0.22f, fillPaint)
    }

    private fun drawMindsetHealth(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Brain/mind halo + calm heartbeat ECG wave + lotus glow
        val pulse = 0.88f + 0.12f * sin(t * 3.8f)
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 56, 189, 248)
        c.drawCircle(0f, -r * 0.06f, r * 0.82f * pulse, fillPaint)

        fillPaint.color = Color.argb(alpha, 139, 92, 246)
        c.drawCircle(-r * 0.20f, -r * 0.14f, r * 0.38f, fillPaint)
        c.drawCircle(r * 0.20f, -r * 0.14f, r * 0.38f, fillPaint)
        c.drawCircle(0f, r * 0.10f, r * 0.36f, fillPaint)

        // Glowing mindfulness ECG pulse line across center
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.08f
        path.reset()
        path.moveTo(-r * 0.66f, r * 0.02f)
        path.lineTo(-r * 0.24f, r * 0.02f)
        path.lineTo(-r * 0.10f, -r * 0.34f)
        path.lineTo(r * 0.08f, r * 0.36f)
        path.lineTo(r * 0.24f, r * 0.02f)
        path.lineTo(r * 0.66f, r * 0.02f)
        c.drawPath(path, strokePaint)
    }
}
