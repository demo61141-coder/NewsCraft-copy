package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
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
 * 10 Zero-Allocation Documentary & Broadcast Canvas Vector Animations for Auto-Storytelling mode.
 */
object AnimatedStickerDocShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val dashEffect = DashPathEffect(floatArrayOf(10f, 8f), 0f)
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawDoc(c: Canvas, kind: AnimatedStickerKind, r: Float, t: Float, alpha: Int) {
        when (kind) {
            AnimatedStickerKind.MAP_PIN_ROUTE -> drawMapPinRoute(c, r, t, alpha)
            AnimatedStickerKind.HOURGLASS_SAND -> drawHourglassSand(c, r, t, alpha)
            AnimatedStickerKind.JUSTICE_SCALE -> drawJusticeScale(c, r, t, alpha)
            AnimatedStickerKind.STAMP_REJECT_X -> drawStampRejectX(c, r, t, alpha)
            AnimatedStickerKind.ROAD_EXCAVATOR -> drawRoadExcavator(c, r, t, alpha)
            AnimatedStickerKind.SUMMIT_FLAG -> drawSummitFlag(c, r, t, alpha)
            AnimatedStickerKind.SOLDIER_PATROL -> drawSoldierPatrol(c, r, t, alpha)
            AnimatedStickerKind.AMBUSH_RADAR -> drawAmbushRadar(c, r, t, alpha)
            AnimatedStickerKind.MEMORIAL_STARS -> drawMemorialStars(c, r, t, alpha)
            AnimatedStickerKind.COMMENT_ENGAGE -> drawCommentEngage(c, r, t, alpha)
            else -> Unit
        }
    }

    private fun drawMapPinRoute(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Stylized folded map tile + dotted animated route + pulsing red/cyan target pin
        rectF.set(-r * 0.78f, -r * 0.56f, r * 0.78f, r * 0.58f)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 15, 29, 52)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.05f
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, strokePaint)

        // Contour line
        strokePaint.color = Color.argb((alpha * 0.35f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = r * 0.03f
        c.drawLine(-r * 0.65f, 0f, r * 0.65f, -r * 0.16f, strokePaint)
        c.drawLine(-r * 0.25f, -r * 0.50f, r * 0.15f, r * 0.52f, strokePaint)

        // Route path
        path.reset()
        path.moveTo(-r * 0.52f, r * 0.30f)
        path.quadTo(-r * 0.08f, -r * 0.25f, r * 0.36f, -r * 0.08f)
        strokePaint.pathEffect = dashEffect
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        c.drawPath(path, strokePaint)
        strokePaint.pathEffect = null

        // Radar ring around destination pin
        val pulse = (t * 1.4f) % 1f
        strokePaint.color = Color.argb(((1f - pulse) * alpha * 0.8f).toInt(), 239, 68, 68)
        strokePaint.strokeWidth = r * 0.05f
        c.drawCircle(r * 0.36f, -r * 0.08f, r * (0.12f + pulse * 0.32f), strokePaint)

        // Map pin teardrop
        val bob = sin(t * 5f) * r * 0.05f
        val px = r * 0.36f
        val py = -r * 0.24f + bob
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(px, py, r * 0.20f, fillPaint)
        path.reset()
        path.moveTo(px - r * 0.17f, py + r * 0.08f)
        path.lineTo(px + r * 0.17f, py + r * 0.08f)
        path.lineTo(px, py + r * 0.32f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(px, py, r * 0.08f, fillPaint)
    }

    private fun drawHourglassSand(c: Canvas, r: Float, t: Float, alpha: Int) {
        val tilt = sin(t * 2.1f) * 6f
        c.save()
        c.rotate(tilt)

        // Wooden/gold top and bottom frames
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.56f, -r * 0.78f, r * 0.56f, -r * 0.64f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        rectF.set(-r * 0.56f, r * 0.64f, r * 0.56f, r * 0.78f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)

        // Glass bulbs outline
        path.reset()
        path.moveTo(-r * 0.44f, -r * 0.64f)
        path.lineTo(r * 0.44f, -r * 0.64f)
        path.lineTo(r * 0.07f, 0f)
        path.lineTo(r * 0.44f, r * 0.64f)
        path.lineTo(-r * 0.44f, r * 0.64f)
        path.lineTo(-r * 0.07f, 0f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 56, 189, 248)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.06f
        c.drawPath(path, strokePaint)

        // Falling sand progress
        val cycle = (t * 0.45f) % 1f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        val topH = (1f - cycle) * r * 0.44f
        if (topH > 2f) {
            path.reset()
            path.moveTo(-topH * 0.75f, -topH - r * 0.10f)
            path.lineTo(topH * 0.75f, -topH - r * 0.10f)
            path.lineTo(0f, -r * 0.05f)
            path.close()
            c.drawPath(path, fillPaint)
        }
        // Bottom sand pile
        val botH = cycle * r * 0.46f + r * 0.12f
        path.reset()
        path.moveTo(-r * 0.36f, r * 0.62f)
        path.lineTo(r * 0.36f, r * 0.62f)
        path.lineTo(0f, r * 0.62f - botH)
        path.close()
        c.drawPath(path, fillPaint)

        // Falling sand stream
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.045f
        c.drawLine(0f, -r * 0.05f, 0f, r * 0.56f, strokePaint)

        c.restore()
    }

    private fun drawJusticeScale(c: Canvas, r: Float, t: Float, alpha: Int) {
        val swing = sin(t * 2.5f) * 11f
        // Center pillar & base
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.46f, r * 0.58f, r * 0.46f, r * 0.74f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        rectF.set(-r * 0.06f, -r * 0.56f, r * 0.06f, r * 0.60f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)

        // Crossbar
        c.save()
        c.translate(0f, -r * 0.48f)
        c.rotate(swing)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.08f
        c.drawLine(-r * 0.62f, 0f, r * 0.62f, 0f, strokePaint)

        // Left & right pans
        drawScalePan(c, -r * 0.58f, r, alpha)
        drawScalePan(c, r * 0.58f, r, alpha)
        c.restore()

        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, -r * 0.54f, r * 0.11f, fillPaint)
    }

    private fun drawScalePan(c: Canvas, x: Float, r: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.035f
        c.drawLine(x, 0f, x - r * 0.20f, r * 0.44f, strokePaint)
        c.drawLine(x, 0f, x + r * 0.20f, r * 0.44f, strokePaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(x - r * 0.24f, r * 0.44f, x + r * 0.24f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
    }

    private fun drawStampRejectX(c: Canvas, r: Float, t: Float, alpha: Int) {
        val slam = 1f + abs(sin(t * 4.5f)) * 0.12f
        c.save()
        c.scale(slam, slam)
        c.rotate(-10f)

        fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 220, 38, 38)
        c.drawCircle(0f, 0f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.11f
        c.drawCircle(0f, 0f, r * 0.68f, strokePaint)

        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.14f
        val d = r * 0.36f
        c.drawLine(-d, -d, d, d, strokePaint)
        c.drawLine(d, -d, -d, d, strokePaint)
        c.restore()
    }

    private fun drawRoadExcavator(c: Canvas, r: Float, t: Float, alpha: Int) {
        val dig = sin(t * 3.5f) * 14f
        // Tracks
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        rectF.set(-r * 0.68f, r * 0.28f, r * 0.22f, r * 0.62f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.color = Color.argb(alpha, 148, 163, 184)
        strokePaint.strokeWidth = r * 0.05f
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, strokePaint)

        // Cab body (Amber-Yellow construction)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.60f, -r * 0.26f, r * 0.14f, r * 0.32f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        // Cab window
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(-r * 0.24f, -r * 0.18f, r * 0.08f, r * 0.08f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)

        // Articulated Boom Arm
        c.save()
        c.translate(r * 0.08f, 0f)
        c.rotate(dig)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.12f
        c.drawLine(0f, 0f, r * 0.38f, -r * 0.44f, strokePaint)
        c.drawLine(r * 0.38f, -r * 0.44f, r * 0.62f, r * 0.06f, strokePaint)
        // Bucket
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        path.reset()
        path.moveTo(r * 0.50f, r * 0.04f)
        path.lineTo(r * 0.78f, r * 0.10f)
        path.lineTo(r * 0.64f, r * 0.36f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()
    }

    private fun drawSummitFlag(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Pole
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.08f
        c.drawLine(-r * 0.54f, -r * 0.72f, -r * 0.54f, r * 0.74f, strokePaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(-r * 0.54f, -r * 0.76f, r * 0.09f, fillPaint)

        // Waving green banner + crimson emblem disc
        val w1 = sin(t * 5f) * r * 0.08f
        val w2 = cos(t * 5f) * r * 0.08f
        path.reset()
        path.moveTo(-r * 0.48f, -r * 0.64f)
        path.cubicTo(-r * 0.08f, -r * 0.74f + w1, r * 0.28f, -r * 0.54f + w2, r * 0.68f, -r * 0.62f + w1)
        path.lineTo(r * 0.68f, r * 0.10f + w1)
        path.cubicTo(r * 0.28f, r * 0.18f + w2, -r * 0.08f, -r * 0.02f + w1, -r * 0.48f, r * 0.08f)
        path.close()
        fillPaint.color = Color.argb(alpha, 0, 118, 82)
        c.drawPath(path, fillPaint)

        fillPaint.color = Color.argb(alpha, 232, 34, 64)
        c.drawCircle(r * 0.04f, -r * 0.28f + w1 * 0.5f, r * 0.20f, fillPaint)
    }

    private fun drawSoldierPatrol(c: Canvas, r: Float, t: Float, alpha: Int) {
        val step = sin(t * 6f) * r * 0.06f
        // Shield/chevron tactical backing
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 22, 66, 38)
        c.drawCircle(0f, 0f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 74, 222, 128)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, 0f, r * 0.72f, strokePaint)

        // Helmeted soldier silhouette
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        // Helmet dome
        c.drawCircle(0f, -r * 0.26f + step * 0.5f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 34, 197, 94)
        rectF.set(-r * 0.24f, -r * 0.46f + step * 0.5f, r * 0.24f, -r * 0.24f + step * 0.5f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)

        // Torso & shoulders
        fillPaint.color = Color.argb(alpha, 15, 118, 110)
        rectF.set(-r * 0.36f, -r * 0.02f, r * 0.36f, r * 0.54f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)

        // Rifle silhouette across chest
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(-r * 0.44f, r * 0.28f + step, r * 0.50f, -r * 0.08f + step, strokePaint)
    }

    private fun drawAmbushRadar(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb((alpha * 0.9f).toInt(), 12, 18, 30)
        c.drawCircle(0f, 0f, r * 0.74f, fillPaint)

        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.05f
        c.drawCircle(0f, 0f, r * 0.72f, strokePaint)
        strokePaint.color = Color.argb((alpha * 0.5f).toInt(), 248, 113, 113)
        c.drawCircle(0f, 0f, r * 0.46f, strokePaint)
        c.drawLine(-r * 0.70f, 0f, r * 0.70f, 0f, strokePaint)
        c.drawLine(0f, -r * 0.70f, 0f, r * 0.70f, strokePaint)

        // Sweep beam
        val rad = (t * 2.8f).toDouble()
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.07f
        c.drawLine(0f, 0f, (cos(rad) * r * 0.68f).toFloat(), (sin(rad) * r * 0.68f).toFloat(), strokePaint)

        // Blinking ambush threat dots
        val blink = (0.4f + 0.6f * abs(sin(t * 7f)))
        fillPaint.color = Color.argb((alpha * blink).toInt(), 239, 68, 68)
        c.drawCircle(r * 0.34f, -r * 0.28f, r * 0.11f, fillPaint)
        c.drawCircle(-r * 0.30f, r * 0.26f, r * 0.09f, fillPaint)
    }

    private fun drawMemorialStars(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Warm golden halo + rising memorial glow + candle flame
        val glow = 0.72f + 0.28f * sin(t * 4f)
        fillPaint.color = Color.argb((alpha * 0.25f * glow).toInt(), 250, 204, 21)
        c.drawCircle(0f, -r * 0.18f, r * 0.68f, fillPaint)

        // Candle stick
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.16f, -r * 0.04f, r * 0.16f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)

        // Flickering flame
        val sway = sin(t * 8f) * r * 0.05f
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(0f, -r * 0.06f)
        path.cubicTo(-r * 0.22f, -r * 0.18f, -r * 0.12f, -r * 0.48f, sway, -r * 0.64f)
        path.cubicTo(r * 0.12f, -r * 0.48f, r * 0.22f, -r * 0.18f, 0f, -r * 0.06f)
        path.close()
        c.drawPath(path, fillPaint)

        fillPaint.color = Color.argb(alpha, 254, 240, 138)
        c.drawCircle(sway * 0.4f, -r * 0.22f, r * 0.08f, fillPaint)

        // Two twinkling tribute stars
        fillPaint.color = Color.argb((alpha * glow).toInt(), 250, 204, 21)
        c.drawCircle(-r * 0.48f, -r * 0.34f, r * 0.07f, fillPaint)
        c.drawCircle(r * 0.48f, -r * 0.28f, r * 0.07f, fillPaint)
    }

    private fun drawCommentEngage(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 4f) * r * 0.05f
        c.save()
        c.translate(0f, bob)

        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        rectF.set(-r * 0.72f, -r * 0.48f, r * 0.72f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)

        // Bubble pointer tail
        path.reset()
        path.moveTo(-r * 0.32f, r * 0.24f)
        path.lineTo(-r * 0.52f, r * 0.54f)
        path.lineTo(-r * 0.08f, r * 0.24f)
        path.close()
        c.drawPath(path, fillPaint)

        // Animated typing dots inside comment bubble
        for (i in 0..2) {
            val dotPulse = 0.5f + 0.5f * sin(t * 7f - i * 1.1f)
            fillPaint.color = Color.argb((alpha * (0.5f + 0.5f * dotPulse)).toInt(), 250, 204, 21)
            c.drawCircle(-r * 0.30f + i * r * 0.30f, -r * 0.10f, r * (0.07f + dotPulse * 0.04f), fillPaint)
        }
        c.restore()
    }
}
