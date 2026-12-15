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
 * 12 Zero-Allocation Canvas Motion Graphics Primitives for:
 * - Comedy / Funny Reactions (LAUGH_LOL_BURST, MEME_SHOCK_EYES)
 * - Roasting News / Satire / Expose (ROAST_FIRE_MIC, CLOWN_EXPOSE_BADGE, SARCASM_EYEROLL, CAP_LIE_DETECTOR)
 * - Kinetic Text & Data Callouts (MEGA_TEXT_SLAM, QUOTE_CALLOUT_BOX, NUMBER_STAT_POP)
 * - Informative & Documentary Drama (SPOTLIGHT_TROPHY, BROKEN_HEART_DRAMA, BRAIN_GENIUS_GLOW)
 */
object AnimatedStickerComedyRoastShapes {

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

    fun drawComedyRoastKinetic(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        when (kind) {
            AnimatedStickerKind.ROAST_FIRE_MIC -> drawRoastFireMic(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.MEME_SHOCK_EYES -> drawMemeShockEyes(c, r, t, alpha)
            AnimatedStickerKind.LAUGH_LOL_BURST -> drawLaughLolBurst(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE -> drawClownExposeBadge(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.SARCASM_EYEROLL -> drawSarcasmEyeroll(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.CAP_LIE_DETECTOR -> drawCapLieDetector(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.MEGA_TEXT_SLAM -> drawMegaTextSlam(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.QUOTE_CALLOUT_BOX -> drawQuoteCalloutBox(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.NUMBER_STAT_POP -> drawNumberStatPop(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.SPOTLIGHT_TROPHY -> drawSpotlightTrophy(c, r, t, alpha)
            AnimatedStickerKind.BROKEN_HEART_DRAMA -> drawBrokenHeartDrama(c, r, t, alpha)
            AnimatedStickerKind.BRAIN_GENIUS_GLOW -> drawBrainGeniusGlow(c, r, t, alpha, typeface)
            else -> Unit
        }
    }

    private fun drawRoastFireMic(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val flicker = 0.88f + 0.14f * abs(sin(t * 9f))
        // Blazing crimson-amber outer flame
        path.reset()
        path.moveTo(0f, -r * 0.96f * flicker)
        path.quadTo(r * 0.72f, -r * 0.25f, r * 0.56f, r * 0.48f)
        path.quadTo(0f, r * 0.88f, -r * 0.56f, r * 0.48f)
        path.quadTo(-r * 0.72f, -r * 0.25f, 0f, -r * 0.96f * flicker)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 225, 29, 72)
        c.drawPath(path, fillPaint)

        // Inner orange flame
        path.reset()
        path.moveTo(0f, -r * 0.65f * flicker)
        path.quadTo(r * 0.42f, -r * 0.08f, r * 0.34f, r * 0.44f)
        path.quadTo(0f, r * 0.68f, -r * 0.34f, r * 0.44f)
        path.quadTo(-r * 0.42f, -r * 0.08f, 0f, -r * 0.65f * flicker)
        path.close()
        fillPaint.color = Color.argb(alpha, 251, 146, 60)
        c.drawPath(path, fillPaint)

        // Studio mic head + handle
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        c.drawCircle(0f, -r * 0.16f, r * 0.24f, fillPaint)
        strokePaint.color = Color.argb(alpha, 15, 23, 42)
        strokePaint.strokeWidth = r * 0.045f
        c.drawLine(-r * 0.22f, -r * 0.16f, r * 0.22f, -r * 0.16f, strokePaint)

        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.09f, r * 0.02f, r * 0.09f, r * 0.55f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)

        // Bottom kinetic badge
        rectF.set(-r * 0.68f, r * 0.48f, r * 0.68f, r * 0.84f)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.04f
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, strokePaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.22f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText(labelText.take(10).ifBlank { "ROAST" }, 0f, r * 0.72f, textPaint)
    }

    private fun drawMemeShockEyes(c: Canvas, r: Float, t: Float, alpha: Int) {
        val jitterX = sin(t * 20f) * r * 0.03f
        val pop = 0.94f + 0.08f * abs(sin(t * 7f))
        // Shock sunburst backdrop
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.88f * pop, fillPaint)

        // Wide left & right eyeballs
        val eyeY = -r * 0.10f
        for (dir in listOf(-1f, 1f)) {
            val ex = dir * r * 0.36f
            fillPaint.color = Color.argb(alpha, 255, 255, 255)
            c.drawCircle(ex, eyeY, r * 0.30f, fillPaint)
            strokePaint.color = Color.argb(alpha, 15, 23, 42)
            strokePaint.strokeWidth = r * 0.06f
            c.drawCircle(ex, eyeY, r * 0.30f, strokePaint)

            // Tiny darting pupil
            fillPaint.color = Color.argb(alpha, 15, 23, 42)
            c.drawCircle(ex + jitterX, eyeY, r * 0.11f, fillPaint)
            fillPaint.color = Color.argb(alpha, 255, 255, 255)
            c.drawCircle(ex + jitterX - r * 0.04f, eyeY - r * 0.04f, r * 0.04f, fillPaint)
        }

        // Raised shocked eyebrows + exclamation marks
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.08f
        c.drawLine(-r * 0.56f, -r * 0.56f, -r * 0.18f, -r * 0.66f, strokePaint)
        c.drawLine(r * 0.18f, -r * 0.66f, r * 0.56f, -r * 0.56f, strokePaint)

        // Shocked "O" mouth
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.16f, r * 0.30f, r * 0.16f, r * 0.68f)
        c.drawOval(rectF, fillPaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.05f
        c.drawOval(rectF, strokePaint)
    }

    private fun drawLaughLolBurst(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val bounce = 0.92f + 0.10f * abs(sin(t * 8f))
        c.save()
        c.scale(bounce, bounce)

        // Bright golden comedy face
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 245, 158, 11)
        strokePaint.strokeWidth = r * 0.06f
        c.drawCircle(0f, 0f, r * 0.72f, strokePaint)

        // Happy "> <" eyes
        strokePaint.color = Color.argb(alpha, 15, 23, 42)
        strokePaint.strokeWidth = r * 0.075f
        c.drawLine(-r * 0.38f, -r * 0.24f, -r * 0.16f, -r * 0.14f, strokePaint)
        c.drawLine(-r * 0.16f, -r * 0.14f, -r * 0.38f, -r * 0.04f, strokePaint)
        c.drawLine(r * 0.38f, -r * 0.24f, r * 0.16f, -r * 0.14f, strokePaint)
        c.drawLine(r * 0.16f, -r * 0.14f, r * 0.38f, -r * 0.04f, strokePaint)

        // Tears of joy droplets
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(-r * 0.56f, r * 0.02f, r * 0.11f, fillPaint)
        c.drawCircle(r * 0.56f, r * 0.02f, r * 0.11f, fillPaint)

        // Wide laughing mouth
        path.reset()
        rectF.set(-r * 0.38f, r * 0.06f, r * 0.38f, r * 0.52f)
        path.addArc(rectF, 0f, 180f)
        path.close()
        fillPaint.color = Color.argb(alpha, 127, 29, 29)
        c.drawPath(path, fillPaint)

        // Bottom "HAHA" pill
        rectF.set(-r * 0.54f, r * 0.54f, r * 0.54f, r * 0.88f)
        fillPaint.color = Color.argb(alpha, 236, 72, 153)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.22f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        val badge = labelText.take(8).ifBlank { "HAHA" }
        c.drawText(badge, 0f, r * 0.78f, textPaint)
        c.restore()
    }

    private fun drawClownExposeBadge(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val tilt = sin(t * 7f) * 6f
        c.save()
        c.rotate(tilt)
        // Circus / Expose polygon badge
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(0f, -r * 0.06f, r * 0.64f, fillPaint)
        // Rainbow hair puffs on left & right
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(-r * 0.62f, -r * 0.26f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(r * 0.62f, -r * 0.26f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(-r * 0.52f, -r * 0.50f, r * 0.17f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(r * 0.52f, -r * 0.50f, r * 0.17f, fillPaint)

        // Eyes & big red nose
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.22f, -r * 0.20f, r * 0.08f, fillPaint)
        c.drawCircle(r * 0.22f, -r * 0.20f, r * 0.08f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(0f, -r * 0.02f, r * 0.18f, fillPaint)

        // Big smile arc
        strokePaint.color = Color.argb(alpha, 225, 29, 72)
        strokePaint.strokeWidth = r * 0.08f
        rectF.set(-r * 0.34f, -r * 0.02f, r * 0.34f, r * 0.36f)
        c.drawArc(rectF, 15f, 150f, false, strokePaint)

        // EXPOSE banner stamp
        rectF.set(-r * 0.72f, r * 0.48f, r * 0.72f, r * 0.84f)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.21f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(10).ifBlank { "EXPOSED" }, 0f, r * 0.72f, textPaint)
        c.restore()
    }

    private fun drawSarcasmEyeroll(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val pulse = 0.95f + 0.06f * sin(t * 5f)
        fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 168, 85, 247)
        c.drawCircle(0f, 0f, r * 0.86f * pulse, fillPaint)

        // Sarcasm face circle
        fillPaint.color = Color.argb(alpha, 253, 224, 71)
        c.drawCircle(0f, -r * 0.06f, r * 0.58f, fillPaint)

        // Half-lidded eye-roll eyes
        val rollX = sin(t * 2.5f) * r * 0.04f
        for (dir in listOf(-1f, 1f)) {
            val ex = dir * r * 0.22f
            fillPaint.color = Color.argb(alpha, 255, 255, 255)
            c.drawCircle(ex, -r * 0.16f, r * 0.13f, fillPaint)
            fillPaint.color = Color.argb(alpha, 15, 23, 42)
            c.drawCircle(ex + rollX, -r * 0.22f, r * 0.065f, fillPaint)
            // Flat skeptical eyelid
            strokePaint.color = Color.argb(alpha, 15, 23, 42)
            strokePaint.strokeWidth = r * 0.05f
            c.drawLine(ex - r * 0.14f, -r * 0.26f, ex + r * 0.14f, -r * 0.26f, strokePaint)
        }
        // Smirk mouth
        strokePaint.color = Color.argb(alpha, 15, 23, 42)
        strokePaint.strokeWidth = r * 0.065f
        c.drawLine(-r * 0.20f, r * 0.18f, r * 0.22f, r * 0.10f, strokePaint)

        // Bottom satire pill
        rectF.set(-r * 0.68f, r * 0.48f, r * 0.68f, r * 0.82f)
        fillPaint.color = Color.argb(alpha, 126, 34, 206)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.21f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(10).ifBlank { "SARCASM" }, 0f, r * 0.71f, textPaint)
    }

    private fun drawCapLieDetector(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Semi-circle lie detector gauge + oscillating red needle + "FAKE / CAP" banner
        rectF.set(-r * 0.78f, -r * 0.62f, r * 0.78f, r * 0.90f)
        strokePaint.strokeWidth = r * 0.16f
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawArc(rectF, 180f, 55f, false, strokePaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawArc(rectF, 235f, 55f, false, strokePaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawArc(rectF, 290f, 70f, false, strokePaint)

        // Swinging needle slamming into RED zone
        val needleDeg = 295.0 + sin(t * 9.0) * 32.0
        val rad = Math.toRadians(needleDeg)
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.07f
        c.drawLine(0f, r * 0.14f, (cos(rad) * r * 0.62f).toFloat(), r * 0.14f + (sin(rad) * r * 0.62f).toFloat(), strokePaint)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, r * 0.14f, r * 0.11f, fillPaint)

        // Stamp box
        rectF.set(-r * 0.74f, r * 0.38f, r * 0.74f, r * 0.78f)
        fillPaint.color = Color.argb(alpha, 185, 28, 28)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.04f
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.22f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(10).ifBlank { "FAKE / CAP" }, 0f, r * 0.64f, textPaint)
    }

    private fun drawMegaTextSlam(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val pulse = 0.93f + 0.09f * abs(sin(t * 6f))
        c.save()
        c.scale(pulse, pulse)
        c.rotate(-4f)

        // Kinetic neon offset layers
        rectF.set(-r * 0.88f, -r * 0.42f, r * 0.88f, r * 0.42f)
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 6, 182, 212)
        c.drawRoundRect(
            rectF.left + r * 0.07f,
            rectF.top + r * 0.07f,
            rectF.right + r * 0.07f,
            rectF.bottom + r * 0.07f,
            r * 0.16f,
            r * 0.16f,
            fillPaint
        )
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, strokePaint)

        val word = labelText.ifBlank { "BOOM!" }.take(14)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.34f).coerceAtLeast(10f)
        val mw = textPaint.measureText(word)
        if (mw > r * 1.48f && mw > 1f) {
            textPaint.textSize *= (r * 1.48f / mw)
        }
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText(word, 0f, textPaint.textSize * 0.34f, textPaint)
        c.restore()
    }

    private fun drawQuoteCalloutBox(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val hover = sin(t * 3.2f) * r * 0.04f
        c.save()
        c.translate(0f, hover)

        rectF.set(-r * 0.86f, -r * 0.56f, r * 0.86f, r * 0.44f)
        fillPaint.color = Color.argb((alpha * 0.94f).toInt(), 24, 34, 58)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.055f
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, strokePaint)

        // Speech tail
        path.reset()
        path.moveTo(-r * 0.30f, r * 0.44f)
        path.lineTo(-r * 0.45f, r * 0.72f)
        path.lineTo(-r * 0.05f, r * 0.44f)
        path.close()
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawPath(path, fillPaint)

        // Big opening quote glyph
        textPaint.typeface = Typeface.SERIF
        textPaint.textSize = r * 0.56f
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText("“", -r * 0.58f, -r * 0.08f, textPaint)

        val quoteStr = labelText.ifBlank { "OFFICIAL QUOTE" }.take(15)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.24f).coerceAtLeast(9f)
        val mw = textPaint.measureText(quoteStr)
        if (mw > r * 1.44f && mw > 1f) {
            textPaint.textSize *= (r * 1.44f / mw)
        }
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(quoteStr, r * 0.04f, r * 0.08f, textPaint)
        c.restore()
    }

    private fun drawNumberStatPop(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val pulse = 0.94f + 0.07f * abs(sin(t * 4.5f))
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 16, 185, 129)
        c.drawCircle(0f, 0f, r * 0.90f * pulse, fillPaint)

        rectF.set(-r * 0.78f, -r * 0.56f, r * 0.78f, r * 0.56f)
        fillPaint.color = Color.argb(alpha, 9, 24, 44)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        strokePaint.strokeWidth = r * 0.06f
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, strokePaint)

        // Upward mini bar sparkline at bottom
        fillPaint.color = Color.argb(alpha, 52, 211, 153)
        for (i in 0..4) {
            val bx = -r * 0.44f + i * r * 0.22f
            val bh = r * (0.12f + i * 0.05f + 0.04f * abs(sin(t * 4f + i)))
            c.drawRect(bx - r * 0.05f, r * 0.40f - bh, bx + r * 0.05f, r * 0.40f, fillPaint)
        }

        val numStr = labelText.ifBlank { "100%" }.take(12)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.34f).coerceAtLeast(10f)
        val mw = textPaint.measureText(numStr)
        if (mw > r * 1.32f && mw > 1f) {
            textPaint.textSize *= (r * 1.32f / mw)
        }
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText(numStr, 0f, -r * 0.06f, textPaint)
    }

    private fun drawSpotlightTrophy(c: Canvas, r: Float, t: Float, alpha: Int) {
        val shimmer = 0.85f + 0.15f * sin(t * 5f)
        // Spotlight rays
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 250, 204, 21)
        c.drawCircle(0f, -r * 0.08f, r * 0.84f * shimmer, fillPaint)

        // Trophy cup
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        path.reset()
        path.moveTo(-r * 0.42f, -r * 0.56f)
        path.lineTo(r * 0.42f, -r * 0.56f)
        path.quadTo(r * 0.36f, r * 0.12f, 0f, r * 0.24f)
        path.quadTo(-r * 0.36f, r * 0.12f, -r * 0.42f, -r * 0.56f)
        path.close()
        c.drawPath(path, fillPaint)

        // Handles
        strokePaint.color = Color.argb(alpha, 245, 158, 11)
        strokePaint.strokeWidth = r * 0.08f
        rectF.set(-r * 0.62f, -r * 0.46f, -r * 0.30f, -r * 0.06f)
        c.drawArc(rectF, 90f, 180f, false, strokePaint)
        rectF.set(r * 0.30f, -r * 0.46f, r * 0.62f, -r * 0.06f)
        c.drawArc(rectF, 270f, 180f, false, strokePaint)

        // Stem & pedestal
        c.drawRect(-r * 0.08f, r * 0.20f, r * 0.08f, r * 0.52f, fillPaint)
        fillPaint.color = Color.argb(alpha, 217, 119, 6)
        c.drawRoundRect(RectF(-r * 0.38f, r * 0.50f, r * 0.38f, r * 0.72f), r * 0.06f, r * 0.06f, fillPaint)
    }

    private fun drawBrokenHeartDrama(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sep = abs(sin(t * 4.5f)) * r * 0.09f
        // Left half of cracked crimson heart
        c.save()
        c.translate(-sep, 0f)
        c.rotate(-4f)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(0f, -r * 0.28f)
        path.cubicTo(-r * 0.42f, -r * 0.78f, -r * 0.92f, -r * 0.12f, 0f, r * 0.68f)
        path.lineTo(-r * 0.10f, r * 0.22f)
        path.lineTo(r * 0.08f, 0f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()

        // Right half
        c.save()
        c.translate(sep, 0f)
        c.rotate(4f)
        fillPaint.color = Color.argb(alpha, 190, 18, 60)
        path.reset()
        path.moveTo(0f, -r * 0.28f)
        path.cubicTo(r * 0.42f, -r * 0.78f, r * 0.92f, -r * 0.12f, 0f, r * 0.68f)
        path.lineTo(-r * 0.08f, r * 0.22f)
        path.lineTo(r * 0.10f, 0f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()
    }

    private fun drawBrainGeniusGlow(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        val aura = 0.92f + 0.10f * sin(t * 5f)
        // Cyan/violet IQ aura
        fillPaint.color = Color.argb((alpha * 0.26f).toInt(), 56, 189, 248)
        c.drawCircle(0f, -r * 0.08f, r * 0.86f * aura, fillPaint)

        // Stylized dual-hemisphere brain
        fillPaint.color = Color.argb(alpha, 244, 114, 182)
        c.drawCircle(-r * 0.22f, -r * 0.12f, r * 0.34f, fillPaint)
        c.drawCircle(r * 0.22f, -r * 0.12f, r * 0.34f, fillPaint)
        c.drawCircle(-r * 0.14f, -r * 0.34f, r * 0.24f, fillPaint)
        c.drawCircle(r * 0.14f, -r * 0.34f, r * 0.24f, fillPaint)

        // Neural spark lines
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.055f
        for (i in 0..4) {
            val ang = Math.toRadians(-150.0 + i * 35.0)
            val x1 = (cos(ang) * r * 0.58f).toFloat()
            val y1 = -r * 0.16f + (sin(ang) * r * 0.58f).toFloat()
            val x2 = (cos(ang) * r * 0.80f).toFloat()
            val y2 = -r * 0.16f + (sin(ang) * r * 0.80f).toFloat()
            c.drawLine(x1, y1, x2, y2, strokePaint)
        }

        // Bottom "200 IQ" pill
        rectF.set(-r * 0.56f, r * 0.44f, r * 0.56f, r * 0.78f)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.04f
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, strokePaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.22f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawText("200 IQ", 0f, r * 0.67f, textPaint)
    }
}
