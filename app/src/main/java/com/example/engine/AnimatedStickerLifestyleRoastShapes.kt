package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.text.TextPaint
import com.example.model.AnimatedStickerKind
import kotlin.math.abs
import kotlin.math.sin

/**
 * Zero-Allocation Canvas Renderer for Lifestyle & Roasting Sticker Primitives:
 * - WORK_TOOLS_PROFESSION (পেশা ও কর্মক্ষেত্র)
 * - FOOD_BASKET_RICE (খাদ্য, চাল ও বাজার)
 * - LETTER_NEWSPAPER_SEAL (পত্র, চিঠি ও দলিল)
 * - CLOTHING_TEXTILE_GARMENT (বস্ত্র, পোশাক ও তাঁত)
 * - HOUSING_HOME_BLUEPRINT (আবাসস্থান ও গৃহায়ণ)
 * - ROAST_MIC_SPOTLIGHT (রোস্টিং স্টেজ ও স্যাটায়ার)
 */
object AnimatedStickerLifestyleRoastShapes {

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

    fun drawLifestyleOrRoast(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String = kind.bnTitle,
        typeface: Typeface? = null
    ): Boolean {
        return when (kind) {
            AnimatedStickerKind.WORK_TOOLS_PROFESSION -> {
                drawWorkProfession(c, r, t, alpha)
                true
            }
            AnimatedStickerKind.FOOD_BASKET_RICE -> {
                drawFoodBasketRice(c, r, t, alpha)
                true
            }
            AnimatedStickerKind.LETTER_NEWSPAPER_SEAL -> {
                drawLetterSeal(c, r, t, alpha)
                true
            }
            AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT -> {
                drawClothingTextile(c, r, t, alpha)
                true
            }
            AnimatedStickerKind.HOUSING_HOME_BLUEPRINT -> {
                drawHousingBlueprint(c, r, t, alpha)
                true
            }
            AnimatedStickerKind.ROAST_MIC_SPOTLIGHT -> {
                drawRoastMicSpotlight(c, r, t, alpha, labelText, typeface)
                true
            }
            else -> false
        }
    }

    private fun drawWorkProfession(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Spinning precision gear behind briefcase
        c.save()
        c.translate(r * 0.36f, -r * 0.34f)
        c.rotate(t * 50f)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, 0f, r * 0.28f, fillPaint)
        for (i in 0..7) {
            c.save()
            c.rotate(i * 45f)
            c.drawRect(-r * 0.06f, -r * 0.38f, r * 0.06f, -r * 0.22f, fillPaint)
            c.restore()
        }
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, 0f, r * 0.11f, fillPaint)
        c.restore()

        // Leather briefcase body
        rectF.set(-r * 0.62f, -r * 0.26f, r * 0.56f, r * 0.48f)
        fillPaint.color = Color.argb(alpha, 180, 105, 42)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)

        // Handle
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.08f
        c.drawArc(-r * 0.24f, -r * 0.46f, r * 0.18f, -r * 0.16f, 180f, 180f, false, strokePaint)

        // Clasp & lid line
        c.drawLine(-r * 0.60f, r * 0.04f, r * 0.54f, r * 0.04f, strokePaint)
        rectF.set(-r * 0.10f, -r * 0.02f, r * 0.04f, r * 0.14f)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
    }

    private fun drawFoodBasketRice(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 4f) * r * 0.03f
        // Warm glow
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 245, 158, 11)
        c.drawCircle(0f, 0f, r * 0.80f, fillPaint)

        // Steaming rice bowl & grain basket
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawArc(-r * 0.58f, -r * 0.66f + bob, r * 0.58f, r * 0.18f + bob, 180f, 180f, true, fillPaint)

        // Woven amber/terracotta bowl base
        path.reset()
        path.moveTo(-r * 0.66f, -r * 0.14f + bob)
        path.lineTo(r * 0.66f, -r * 0.14f + bob)
        path.quadTo(r * 0.54f, r * 0.52f + bob, 0f, r * 0.56f + bob)
        path.quadTo(-r * 0.54f, r * 0.52f + bob, -r * 0.66f, -r * 0.14f + bob)
        path.close()
        fillPaint.color = Color.argb(alpha, 217, 119, 6)
        c.drawPath(path, fillPaint)

        // Golden wheat leaf accent on side
        strokePaint.color = Color.argb(alpha, 253, 224, 71)
        strokePaint.strokeWidth = r * 0.06f
        c.drawLine(-r * 0.34f, r * 0.12f + bob, r * 0.34f, r * 0.12f + bob, strokePaint)

        // Rising animated steam waves
        for (i in -1..1) {
            val sx = i * r * 0.24f
            val wave = sin(t * 5f + i) * r * 0.06f
            strokePaint.strokeWidth = r * 0.05f
            strokePaint.color = Color.argb((alpha * 0.75f).toInt(), 255, 255, 255)
            c.drawLine(sx, -r * 0.56f + bob, sx + wave, -r * 0.80f + bob, strokePaint)
        }
    }

    private fun drawLetterSeal(c: Canvas, r: Float, t: Float, alpha: Int) {
        val tilt = sin(t * 2.6f) * 4f
        c.save()
        c.rotate(tilt)
        // Parchment envelope
        rectF.set(-r * 0.68f, -r * 0.44f, r * 0.68f, r * 0.44f)
        fillPaint.color = Color.argb(alpha, 245, 236, 214)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        strokePaint.color = Color.argb(alpha, 161, 128, 88)
        strokePaint.strokeWidth = r * 0.055f
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, strokePaint)

        // Envelope V-flap
        path.reset()
        path.moveTo(-r * 0.66f, -r * 0.42f)
        path.lineTo(0f, r * 0.08f)
        path.lineTo(r * 0.66f, -r * 0.42f)
        c.drawPath(path, strokePaint)

        // Pulsing crimson wax seal
        val pulse = 1f + 0.10f * abs(sin(t * 4f))
        fillPaint.color = Color.argb(alpha, 190, 24, 36)
        c.drawCircle(0f, r * 0.08f, r * 0.22f * pulse, fillPaint)
        strokePaint.color = Color.argb(alpha, 253, 224, 71)
        strokePaint.strokeWidth = r * 0.04f
        c.drawCircle(0f, r * 0.08f, r * 0.14f * pulse, strokePaint)
        c.restore()
    }

    private fun drawClothingTextile(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sway = sin(t * 3.2f) * 5f
        c.save()
        c.rotate(sway)

        // Wooden hanger hook & triangle
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.07f
        c.drawArc(-r * 0.10f, -r * 0.80f, r * 0.10f, -r * 0.56f, 180f, 220f, false, strokePaint)

        // Tailored shirt / garment silhouette
        path.reset()
        path.moveTo(-r * 0.24f, -r * 0.50f)
        path.lineTo(-r * 0.66f, -r * 0.24f)
        path.lineTo(-r * 0.48f, r * 0.02f)
        path.lineTo(-r * 0.34f, -r * 0.10f)
        path.lineTo(-r * 0.34f, r * 0.58f)
        path.lineTo(r * 0.34f, r * 0.58f)
        path.lineTo(r * 0.34f, -r * 0.10f)
        path.lineTo(r * 0.48f, r * 0.02f)
        path.lineTo(r * 0.66f, -r * 0.24f)
        path.lineTo(r * 0.24f, -r * 0.50f)
        path.quadTo(0f, -r * 0.36f, -r * 0.24f, -r * 0.50f)
        path.close()
        fillPaint.color = Color.argb(alpha, 236, 72, 153)
        c.drawPath(path, fillPaint)

        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.05f
        c.drawPath(path, strokePaint)

        // Woven stripe pattern on chest
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRect(-r * 0.34f, r * 0.08f, r * 0.34f, r * 0.18f, fillPaint)
        c.restore()
    }

    private fun drawHousingBlueprint(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.96f + 0.04f * sin(t * 3.5f)
        // Blueprint cyan glow
        fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 56, 189, 248)
        c.drawCircle(0f, 0f, r * 0.82f, fillPaint)

        // House wall
        rectF.set(-r * 0.48f * pulse, -r * 0.06f, r * 0.48f * pulse, r * 0.58f)
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)

        // Warm terracotta roof
        path.reset()
        path.moveTo(-r * 0.68f * pulse, 0f)
        path.lineTo(0f, -r * 0.62f * pulse)
        path.lineTo(r * 0.68f * pulse, 0f)
        path.close()
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawPath(path, fillPaint)

        // Door & glowing windows
        rectF.set(-r * 0.14f, r * 0.16f, r * 0.14f, r * 0.58f)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)

        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRect(-r * 0.36f, r * 0.12f, -r * 0.20f, r * 0.28f, fillPaint)
        c.drawRect(r * 0.20f, r * 0.12f, r * 0.36f, r * 0.28f, fillPaint)
    }

    private fun drawRoastMicSpotlight(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val shake = sin(t * 14f) * r * 0.03f
        // Spotlight cone
        path.reset()
        path.moveTo(0f, -r * 0.84f)
        path.lineTo(-r * 0.74f, r * 0.68f)
        path.lineTo(r * 0.74f, r * 0.68f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 250, 204, 21)
        c.drawPath(path, fillPaint)

        // Fiery roast halo
        fillPaint.color = Color.argb((alpha * 0.32f).toInt(), 244, 63, 94)
        c.drawCircle(shake, 0f, r * 0.52f, fillPaint)

        // Stage mic head + stem
        rectF.set(-r * 0.18f + shake, -r * 0.44f, r * 0.18f + shake, r * 0.04f)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)

        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.07f
        c.drawLine(shake, r * 0.04f, shake, r * 0.46f, strokePaint)
        c.drawLine(-r * 0.24f + shake, r * 0.46f, r * 0.24f + shake, r * 0.46f, strokePaint)

        // Roast pill banner
        val tag = labelText.ifBlank { "ROAST" }.take(12)
        rectF.set(-r * 0.62f, r * 0.34f, r * 0.62f, r * 0.70f)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = r * 0.22f
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(tag, 0f, r * 0.59f, textPaint)
    }
}
