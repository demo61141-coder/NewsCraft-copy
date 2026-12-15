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
import kotlin.math.cos
import kotlin.math.sin

/**
 * Zero-Allocation Canvas Vector Shapes (Part B: 8 universal Fact Explainer & Midnight Silhouette 2D primitives):
 * fishing hook bait trap, live course hype phone, split truth-vs-myth divider, clock-coin exchange,
 * year timeline slider, cargo logistics border flow, burning archive files, midnight Tahajjud moon noor.
 */
object AnimatedStickerFactExplainerShapesB {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val text = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val rect = RectF()
    private val path = Path()
    private val dash = DashPathEffect(floatArrayOf(9f, 7f), 0f)

    private fun aColor(rgb: Int, alpha: Int, factor: Float = 1f): Int =
        Color.argb((alpha * factor).toInt().coerceIn(0, 255), Color.red(rgb), Color.green(rgb), Color.blue(rgb))

    fun drawFactShapeB(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface
    ): Boolean {
        stroke.pathEffect = null
        when (kind) {
            AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP -> drawHookBaitTrap(c, r, t, alpha)
            AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN -> drawLivePhoneHype(c, r, t, alpha, typeface)
            AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER -> drawSplitProCon(c, r, t, alpha, typeface)
            AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE -> drawClockCoinExchange(c, r, t, alpha)
            AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER -> drawYearTimeline(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW -> drawCargoFlow(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES -> drawBurningFiles(c, r, t, alpha, typeface)
            AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR -> drawTahajjudMoonNoor(c, r, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawHookBaitTrap(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 2.3f) * r * 0.08f
        // Dangling fishing line & curved steel hook with shiny gold bait coin
        stroke.color = aColor(Color.rgb(203, 213, 225), alpha, 0.9f)
        stroke.strokeWidth = (r * 0.025f).coerceAtLeast(1.5f)
        c.drawLine(0f, -r * 0.90f, 0f, -r * 0.24f + bob, stroke)
        rect.set(-r * 0.14f, -r * 0.36f + bob, r * 0.14f, -r * 0.08f + bob)
        c.drawArc(rect, 0f, 195f, false, stroke)
        fill.color = aColor(Color.rgb(250, 204, 21), alpha)
        c.drawCircle(r * 0.12f, -r * 0.18f + bob, r * 0.095f, fill)

        // Minimalist flat 2D standing person underneath looking up
        fill.color = aColor(Color.rgb(222, 174, 134), alpha)
        c.drawCircle(0f, r * 0.14f, r * 0.20f, fill)
        fill.color = aColor(Color.rgb(18, 24, 34), alpha)
        c.drawCircle(-r * 0.065f, r * 0.11f, r * 0.026f, fill)
        c.drawCircle(r * 0.065f, r * 0.11f, r * 0.026f, fill)
        fill.color = aColor(Color.rgb(59, 130, 246), alpha)
        rect.set(-r * 0.24f, r * 0.34f, r * 0.24f, r * 0.72f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
        fill.color = aColor(Color.rgb(30, 41, 59), alpha)
        rect.set(-r * 0.16f, r * 0.70f, -r * 0.03f, r * 0.90f)
        c.drawRect(rect, fill)
        rect.set(r * 0.03f, r * 0.70f, r * 0.16f, r * 0.90f)
        c.drawRect(rect, fill)
    }

    private fun drawLivePhoneHype(c: Canvas, r: Float, t: Float, alpha: Int, tf: Typeface) {
        val red = Color.rgb(239, 68, 68)
        val mint = Color.rgb(46, 242, 167)
        val pw = r * 1.06f
        val ph = r * 1.62f

        rect.set(-pw / 2f, -ph / 2f, pw / 2f, ph / 2f)
        fill.color = aColor(Color.rgb(15, 20, 30), alpha, 0.98f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fill)
        stroke.color = aColor(Color.rgb(100, 116, 139), alpha)
        stroke.strokeWidth = (r * 0.036f).coerceAtLeast(2f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, stroke)

        // Pulsing red LIVE badge inside phone top-left
        val blink = 0.65f + 0.35f * sin(t * 6.5f)
        rect.set(-pw * 0.38f, -ph * 0.38f, pw * 0.06f, -ph * 0.24f)
        fill.color = aColor(red, alpha, blink)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        text.typeface = tf
        text.textSize = (r * 0.13f).coerceAtLeast(8f)
        text.color = aColor(Color.WHITE, alpha)
        c.drawText("● LIVE", -pw * 0.16f, -ph * 0.275f, text)

        // Rising neon green hype chart card floating in top-right
        rect.set(pw * 0.04f, -ph * 0.18f, pw * 0.66f, ph * 0.14f)
        fill.color = aColor(Color.rgb(236, 253, 245), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        for (i in 0 until 4) {
            val bh = r * (0.10f + i * 0.075f) * (0.85f + 0.15f * sin(t * 3f + i))
            val bx = pw * 0.14f + i * pw * 0.12f
            fill.color = aColor(mint, alpha)
            c.drawRect(bx, ph * 0.09f - bh, bx + pw * 0.08f, ph * 0.09f, fill)
        }

        // Speaker with sunglasses inside frame
        fill.color = aColor(Color.rgb(222, 174, 134), alpha)
        c.drawCircle(-pw * 0.10f, ph * 0.02f, r * 0.18f, fill)
        fill.color = aColor(Color.rgb(10, 10, 14), alpha)
        rect.set(-pw * 0.24f, -r * 0.02f, pw * 0.04f, r * 0.07f)
        c.drawRoundRect(rect, 4f, 4f, fill)
        fill.color = aColor(Color.rgb(109, 40, 217), alpha)
        rect.set(-pw * 0.34f, ph * 0.16f, pw * 0.14f, ph * 0.42f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)

        // Red tilted offer banner at bottom
        c.save(); c.rotate(-4f)
        rect.set(-pw * 0.46f, ph * 0.22f, pw * 0.46f, ph * 0.40f)
        fill.color = aColor(red, alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        text.textSize = (r * 0.14f).coerceAtLeast(8f)
        text.color = aColor(Color.WHITE, alpha)
        c.drawText("OFFER!", 0f, ph * 0.345f, text)
        c.restore()
    }

    private fun drawSplitProCon(c: Canvas, r: Float, t: Float, alpha: Int, tf: Typeface) {
        val mint = Color.rgb(46, 242, 167)
        val red = Color.rgb(239, 68, 68)
        // Center dashed split divider
        stroke.pathEffect = dash
        stroke.color = aColor(Color.rgb(148, 163, 184), alpha, 0.55f)
        stroke.strokeWidth = (r * 0.024f).coerceAtLeast(1.4f)
        c.drawLine(0f, -r * 0.80f, 0f, r * 0.80f, stroke)
        stroke.pathEffect = null

        val pulseL = 1f + 0.04f * sin(t * 2.8f)
        val pulseR = 1f - 0.04f * sin(t * 2.8f)

        // Left: REAL / TRUTH green card
        c.save(); c.scale(pulseL, pulseL, -r * 0.48f, 0f)
        rect.set(-r * 0.88f, -r * 0.56f, -r * 0.10f, r * 0.56f)
        fill.color = aColor(Color.rgb(10, 34, 26), alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, fill)
        stroke.color = aColor(mint, alpha)
        stroke.strokeWidth = (r * 0.034f).coerceAtLeast(2f)
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, stroke)
        c.drawCircle(-r * 0.49f, -r * 0.10f, r * 0.22f, stroke)
        path.reset()
        path.moveTo(-r * 0.60f, -r * 0.10f)
        path.lineTo(-r * 0.51f, 0f)
        path.lineTo(-r * 0.37f, -r * 0.20f)
        c.drawPath(path, stroke)
        text.typeface = tf; text.textSize = (r * 0.17f).coerceAtLeast(9f)
        text.color = aColor(mint, alpha)
        c.drawText("সঠিক", -r * 0.49f, r * 0.34f, text)
        c.restore()

        // Right: MYTH / FAKE red card
        c.save(); c.scale(pulseR, pulseR, r * 0.48f, 0f)
        rect.set(r * 0.10f, -r * 0.56f, r * 0.88f, r * 0.56f)
        fill.color = aColor(Color.rgb(38, 12, 16), alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, fill)
        stroke.color = aColor(red, alpha)
        stroke.strokeWidth = (r * 0.034f).coerceAtLeast(2f)
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, stroke)
        c.drawCircle(r * 0.49f, -r * 0.10f, r * 0.22f, stroke)
        val arm = r * 0.11f
        c.drawLine(r * 0.49f - arm, -r * 0.10f - arm, r * 0.49f + arm, -r * 0.10f + arm, stroke)
        c.drawLine(r * 0.49f + arm, -r * 0.10f - arm, r * 0.49f - arm, -r * 0.10f + arm, stroke)
        text.color = aColor(Color.rgb(252, 165, 165), alpha)
        c.drawText("ভুল", r * 0.49f, r * 0.34f, text)
        c.restore()
    }

    private fun drawClockCoinExchange(c: Canvas, r: Float, t: Float, alpha: Int) {
        val cyan = Color.rgb(56, 189, 248)
        val gold = Color.rgb(250, 204, 21)
        val cy = -r * 0.34f
        val cr = r * 0.44f

        fill.color = aColor(Color.rgb(15, 23, 42), alpha, 0.96f)
        c.drawCircle(0f, cy, cr, fill)
        stroke.color = aColor(cyan, alpha)
        stroke.strokeWidth = (r * 0.048f).coerceAtLeast(2.4f)
        c.drawCircle(0f, cy, cr, stroke)

        val minAng = t * 4.5f
        val hrAng = t * 0.6f
        stroke.color = aColor(Color.WHITE, alpha)
        stroke.strokeWidth = (r * 0.035f).coerceAtLeast(2f)
        c.drawLine(0f, cy, cos(minAng) * cr * 0.68f, cy + sin(minAng) * cr * 0.68f, stroke)
        stroke.color = aColor(gold, alpha)
        c.drawLine(0f, cy, cos(hrAng) * cr * 0.44f, cy + sin(hrAng) * cr * 0.44f, stroke)

        // Falling gold coins
        for (i in 0 until 3) {
            val u = (t * 1.5f + i * 0.33f) % 1f
            val coinY = cy + cr + u * r * 0.56f
            fill.color = aColor(gold, alpha, 1f - u * 0.25f)
            c.drawCircle(sin(u * 4f + i) * r * 0.08f, coinY, r * 0.075f, fill)
        }

        // Growing stacked coin pillars at bottom
        for (stack in 0..1) {
            val sx = if (stack == 0) -r * 0.18f else r * 0.18f
            val count = if (stack == 0) 4 else 6
            for (k in 0 until count) {
                val sy = r * 0.80f - k * r * 0.085f
                rect.set(sx - r * 0.15f, sy - r * 0.04f, sx + r * 0.15f, sy + r * 0.04f)
                fill.color = aColor(if (k % 2 == 0) gold else Color.rgb(217, 119, 6), alpha)
                c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
            }
        }
    }

    private fun drawYearTimeline(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        val amber = Color.rgb(251, 191, 36)
        val p = ((t * 0.42f) % 1.2f).coerceAtMost(1f)
        val x0 = -r * 0.86f
        val x1 = r * 0.86f
        val trackY = 0f

        // Background track
        stroke.color = aColor(Color.rgb(71, 85, 105), alpha, 0.7f)
        stroke.strokeWidth = (r * 0.065f).coerceAtLeast(4f)
        c.drawLine(x0, trackY, x1, trackY, stroke)

        // Active glowing golden fill bar
        val curX = x0 + (x1 - x0) * p
        stroke.color = aColor(amber, alpha)
        c.drawLine(x0, trackY, curX, trackY, stroke)

        // Pulsing node knob
        fill.color = aColor(amber, alpha, 0.28f)
        c.drawCircle(curX, trackY, r * 0.17f, fill)
        fill.color = aColor(amber, alpha)
        c.drawCircle(curX, trackY, r * 0.095f, fill)

        // Floating milestone pill card above knob
        rect.set(-r * 0.48f, -r * 0.62f, r * 0.48f, -r * 0.24f)
        fill.color = aColor(Color.rgb(20, 22, 16), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
        stroke.strokeWidth = (r * 0.03f).coerceAtLeast(1.8f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, stroke)

        text.typeface = tf
        text.textSize = (r * 0.22f).coerceAtLeast(11f)
        text.color = aColor(amber, alpha)
        val tag = labelText.take(12).ifBlank { "৫০ বছর" }
        c.drawText(tag, 0f, -r * 0.36f, text)
    }

    private fun drawCargoFlow(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        val red = Color.rgb(239, 68, 68)
        val amber = Color.rgb(251, 191, 36)
        val shift = ((t * 0.65f) % 1f) * r * 0.64f

        // Moving freight rail cars crossing dashed red border line
        for (i in -1..2) {
            val wx = -r * 0.72f + i * r * 0.64f + shift
            if (wx < -r * 1.15f || wx > r * 1.15f) continue
            rect.set(wx - r * 0.26f, -r * 0.06f, wx + r * 0.26f, r * 0.28f)
            fill.color = aColor(Color.rgb(92, 68, 48), alpha)
            c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
            stroke.color = aColor(amber, alpha, 0.72f)
            stroke.strokeWidth = (r * 0.022f).coerceAtLeast(1.4f)
            c.drawRoundRect(rect, r * 0.04f, r * 0.04f, stroke)
            fill.color = aColor(Color.rgb(30, 41, 59), alpha)
            c.drawCircle(wx - r * 0.14f, r * 0.32f, r * 0.065f, fill)
            c.drawCircle(wx + r * 0.14f, r * 0.32f, r * 0.065f, fill)
        }

        // Rail base line
        stroke.color = aColor(Color.rgb(148, 163, 184), alpha, 0.75f)
        stroke.strokeWidth = (r * 0.03f).coerceAtLeast(1.8f)
        c.drawLine(-r * 0.92f, r * 0.40f, r * 0.92f, r * 0.40f, stroke)

        // Vertical dashed red border barrier
        stroke.pathEffect = dash
        stroke.color = aColor(red, alpha, 0.92f)
        stroke.strokeWidth = (r * 0.035f).coerceAtLeast(2f)
        c.drawLine(r * 0.34f, -r * 0.68f, r * 0.34f, r * 0.56f, stroke)
        stroke.pathEffect = null

        // Counter badge above train
        rect.set(-r * 0.56f, -r * 0.66f, r * 0.24f, -r * 0.28f)
        fill.color = aColor(Color.rgb(20, 22, 18), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, fill)
        stroke.color = aColor(amber, alpha)
        stroke.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, stroke)
        text.typeface = tf; text.textSize = (r * 0.19f).coerceAtLeast(10f)
        text.color = aColor(amber, alpha)
        c.drawText(labelText.take(12).ifBlank { "২০০ বগি" }, -r * 0.16f, -r * 0.41f, text)
    }

    private fun drawBurningFiles(c: Canvas, r: Float, t: Float, alpha: Int, tf: Typeface) {
        // 3 staggered archive dossier folders
        val xs = floatArrayOf(-r * 0.46f, 0f, r * 0.46f)
        for (i in xs.indices) {
            val fx = xs[i]
            val fy = if (i == 1) -r * 0.08f else 0f
            rect.set(fx - r * 0.26f, fy - r * 0.28f, fx + r * 0.26f, fy + r * 0.24f)
            fill.color = aColor(Color.rgb(235, 228, 208), alpha, 0.94f)
            c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
            fill.color = aColor(Color.rgb(180, 170, 148), alpha)
            c.drawRect(fx - r * 0.16f, fy - r * 0.10f, fx + r * 0.16f, fy - r * 0.05f, fill)
            c.drawRect(fx - r * 0.16f, fy + r * 0.02f, fx + r * 0.12f, fy + r * 0.07f, fill)

            // Flickering layered cartoon flame over bottom edge
            val flick = r * 0.08f * sin(t * 9f + i * 2.1f)
            path.reset()
            path.moveTo(fx - r * 0.19f, r * 0.46f)
            path.quadTo(fx - r * 0.22f, r * 0.10f, fx, -r * 0.04f - flick)
            path.quadTo(fx + r * 0.22f, r * 0.10f, fx + r * 0.19f, r * 0.46f)
            path.close()
            fill.color = aColor(Color.rgb(234, 88, 12), alpha, 0.94f)
            c.drawPath(path, fill)

            path.reset()
            path.moveTo(fx - r * 0.10f, r * 0.46f)
            path.quadTo(fx, r * 0.12f - flick * 0.6f, fx + r * 0.10f, r * 0.46f)
            path.close()
            fill.color = aColor(Color.rgb(253, 224, 71), alpha)
            c.drawPath(path, fill)
        }

        // Red tilted warning stamp above
        c.save(); c.rotate(-6f)
        rect.set(-r * 0.44f, -r * 0.72f, r * 0.44f, -r * 0.42f)
        fill.color = aColor(Color.rgb(48, 10, 12), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha)
        stroke.strokeWidth = (r * 0.03f).coerceAtLeast(1.8f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, stroke)
        text.typeface = tf; text.textSize = (r * 0.17f).coerceAtLeast(9f)
        text.color = aColor(Color.rgb(252, 165, 165), alpha)
        c.drawText("ধ্বংস!", 0f, -r * 0.51f, text)
        c.restore()
    }

    private fun drawTahajjudMoonNoor(c: Canvas, r: Float, t: Float, alpha: Int) {
        val gold = Color.rgb(253, 224, 71)
        val amber = Color.rgb(245, 158, 11)

        // Radiant rotating golden god-rays burst behind silhouette
        val rayCount = 12
        for (i in 0 until rayCount) {
            val ang = (i * (2f * PI.toFloat() / rayCount)) + t * 0.18f
            val spread = 0.11f
            path.reset()
            path.moveTo(0f, -r * 0.34f)
            path.lineTo(cos(ang - spread) * r * 0.92f, -r * 0.34f + sin(ang - spread) * r * 0.92f)
            path.lineTo(cos(ang + spread) * r * 0.92f, -r * 0.34f + sin(ang + spread) * r * 0.92f)
            path.close()
            fill.color = aColor(gold, alpha, 0.16f)
            c.drawPath(path, fill)
        }

        // Luminous warm orb of peace
        val pulse = 1f + 0.08f * sin(t * 2.2f)
        fill.color = aColor(gold, alpha, 0.30f)
        c.drawCircle(0f, -r * 0.34f, r * 0.30f * pulse, fill)
        fill.color = aColor(Color.rgb(255, 251, 235), alpha, 0.94f)
        c.drawCircle(0f, -r * 0.34f, r * 0.14f, fill)

        // Glowing golden prayer mat floor plane
        fill.color = aColor(amber, alpha, 0.95f)
        rect.set(-r * 0.62f, r * 0.56f, r * 0.62f, r * 0.66f)
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)

        // Minimalist kneeling silhouette raising hands in dua
        fill.color = aColor(Color.rgb(10, 14, 22), alpha)
        c.drawCircle(-r * 0.16f, r * 0.06f, r * 0.13f, fill)
        rect.set(-r * 0.28f, r * 0.18f, -r * 0.04f, r * 0.54f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = aColor(Color.rgb(10, 14, 22), alpha)
        stroke.strokeWidth = (r * 0.085f).coerceAtLeast(4f)
        c.drawLine(-r * 0.08f, r * 0.28f, r * 0.18f, r * 0.18f, stroke)

        // Floating rising golden light particles (prayers ascending)
        for (i in 0 until 7) {
            val u = (t * 0.55f + i * 0.14f) % 1f
            val px = r * 0.18f + sin(u * 5f + i * 1.7f) * r * 0.14f
            val py = r * 0.18f - u * r * 0.86f
            fill.color = aColor(gold, alpha, (1f - u) * 0.92f)
            c.drawCircle(px, py, r * (0.042f * (1f - u * 0.45f)), fill)
        }
    }
}
