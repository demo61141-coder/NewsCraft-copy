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
 * Zero-Allocation Canvas Vector Shapes (Part A: 8 universal Fact Explainer 2D primitives):
 * 2x2 capability grid, puppet strings control, chained treaty seal, surveillance eye scan,
 * 6x6 people stat matrix, podium press briefing bubbles, 3-step strategy stack, equation multiplier board.
 */
object AnimatedStickerFactExplainerShapesA {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val text = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val rect = RectF()
    private val path = Path()
    private val dash = DashPathEffect(floatArrayOf(8f, 6f), 0f)

    private fun aColor(rgb: Int, alpha: Int, factor: Float = 1f): Int =
        Color.argb((alpha * factor).toInt().coerceIn(0, 255), Color.red(rgb), Color.green(rgb), Color.blue(rgb))

    fun drawFactShapeA(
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
            AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID -> drawChecklist2x2(c, r, t, alpha, typeface)
            AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL -> drawPuppetStrings(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL -> drawChainedDocument(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN -> drawSurveillanceEye(c, r, t, alpha)
            AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT -> drawPeopleMatrix(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES -> drawPodiumBubbles(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK -> drawStrategy3Step(c, r, t, alpha, typeface)
            AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD -> drawEquationBoard(c, r, t, alpha, labelText, typeface)
            else -> return false
        }
        return true
    }

    private fun drawChecklist2x2(c: Canvas, r: Float, t: Float, alpha: Int, tf: Typeface) {
        val gap = r * 0.12f
        val cw = r * 0.86f
        val ch = r * 0.68f
        val labels = arrayOf("এয়ার ডিফেন্স", "স্যাটেলাইট", "প্রতিরক্ষা", "জোট")
        val red = Color.rgb(239, 68, 68)
        val mint = Color.rgb(46, 242, 167)
        val phase = ((t * 0.85f) % 4.6f)

        for (idx in 0 until 4) {
            val col = idx % 2
            val row = idx / 2
            val left = if (col == 0) -gap / 2f - cw else gap / 2f
            val top = if (row == 0) -gap / 2f - ch else gap / 2f
            val isCrossed = phase > idx + 0.35f
            val borderRgb = if (isCrossed) red else mint
            rect.set(left, top, left + cw, top + ch)
            fill.color = aColor(Color.rgb(12, 18, 26), alpha, 0.94f)
            c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
            stroke.color = aColor(borderRgb, alpha, if (isCrossed) 0.92f else 0.72f)
            stroke.strokeWidth = (r * 0.028f).coerceAtLeast(1.8f)
            c.drawRoundRect(rect, r * 0.10f, r * 0.10f, stroke)

            // Minimal central glyph dimmed when crossed
            val gx = left + cw * 0.50f
            val gy = top + ch * 0.42f
            val glyphAlpha = if (isCrossed) 0.35f else 0.95f
            fill.color = aColor(if (idx == 2) Color.rgb(251, 191, 36) else Color.rgb(148, 197, 255), alpha, glyphAlpha)
            when (idx) {
                0 -> {
                    rect.set(gx - cw * 0.24f, gy - ch * 0.04f, gx + cw * 0.24f, gy + ch * 0.16f)
                    c.drawRoundRect(rect, 4f, 4f, fill)
                    c.save(); c.rotate(-26f, gx, gy)
                    rect.set(gx - cw * 0.22f, gy - ch * 0.24f, gx + cw * 0.12f, gy - ch * 0.02f)
                    c.drawRect(rect, fill); c.restore()
                }
                1 -> {
                    rect.set(gx - cw * 0.30f, gy - ch * 0.12f, gx + cw * 0.30f, gy + ch * 0.12f)
                    c.drawRect(rect, fill)
                    fill.color = aColor(Color.rgb(226, 232, 240), alpha, glyphAlpha)
                    c.drawCircle(gx, gy, ch * 0.14f, fill)
                }
                2 -> {
                    stroke.color = aColor(Color.rgb(251, 191, 36), alpha, glyphAlpha)
                    stroke.strokeWidth = (r * 0.026f).coerceAtLeast(1.6f)
                    c.drawCircle(gx, gy, ch * 0.22f, stroke)
                    c.drawCircle(gx, gy, ch * 0.08f, fill)
                }
                else -> {
                    stroke.color = aColor(Color.rgb(56, 189, 248), alpha, glyphAlpha)
                    stroke.strokeWidth = (r * 0.036f).coerceAtLeast(2f)
                    rect.set(gx - cw * 0.24f, gy - ch * 0.14f, gx + cw * 0.04f, gy + ch * 0.14f)
                    c.drawRoundRect(rect, ch * 0.14f, ch * 0.14f, stroke)
                    rect.set(gx - cw * 0.04f, gy - ch * 0.14f, gx + cw * 0.24f, gy + ch * 0.14f)
                    c.drawRoundRect(rect, ch * 0.14f, ch * 0.14f, stroke)
                }
            }

            if (isCrossed) {
                val xr = cw * 0.12f
                val xcx = left + cw - xr * 1.45f
                val xcy = top + xr * 1.45f
                stroke.color = aColor(red, alpha)
                stroke.strokeWidth = (r * 0.042f).coerceAtLeast(2.2f)
                c.drawLine(xcx - xr, xcy - xr, xcx + xr, xcy + xr, stroke)
                c.drawLine(xcx + xr, xcy - xr, xcx - xr, xcy + xr, stroke)
            }

            text.typeface = tf
            text.textSize = (r * 0.135f).coerceAtLeast(8f)
            text.color = aColor(if (isCrossed) Color.rgb(252, 165, 165) else Color.rgb(226, 240, 248), alpha)
            c.drawText(labels[idx], gx, top + ch * 0.84f, text)
        }
    }

    private fun drawPuppetStrings(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        val sway = sin(t * 2.4f) * 7f
        val barY = -r * 0.62f
        val red = Color.rgb(239, 68, 68)
        val mint = Color.rgb(46, 242, 167)

        // Glowing red controlling hand silhouette above cross-bar
        fill.color = aColor(Color.rgb(90, 18, 22), alpha, 0.92f)
        rect.set(-r * 0.20f, barY - r * 0.32f, r * 0.20f, barY - r * 0.06f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = aColor(red, alpha)
        stroke.strokeWidth = (r * 0.032f).coerceAtLeast(2f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)

        // Tilting wooden puppet control bar
        c.save()
        c.rotate(sway, 0f, barY)
        fill.color = aColor(Color.rgb(146, 98, 54), alpha)
        rect.set(-r * 0.56f, barY - r * 0.045f, r * 0.56f, barY + r * 0.045f)
        c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
        c.restore()

        val snip = ((t * 0.7f) % 1f)
        val isCut = snip > 0.68f

        // 3 tension strings descending to glowing neon emblem
        stroke.color = aColor(Color.rgb(235, 210, 175), alpha, if (isCut) 0.45f else 0.88f)
        stroke.strokeWidth = (r * 0.022f).coerceAtLeast(1.4f)
        val xs = floatArrayOf(-r * 0.36f, 0f, r * 0.36f)
        for (x in xs) {
            if (isCut) {
                c.drawLine(x, barY + r * 0.04f, x - r * 0.03f, -r * 0.16f, stroke)
                c.drawLine(x + r * 0.03f, r * 0.02f, x * 0.72f, r * 0.24f, stroke)
            } else {
                c.drawLine(x, barY + r * 0.04f, x * 0.72f, r * 0.24f, stroke)
            }
        }

        // Glowing neon diamond-shield map node controlled underneath
        c.save()
        c.translate(sin(t * 2.4f) * r * 0.05f, r * 0.40f)
        path.reset()
        path.moveTo(0f, -r * 0.34f)
        path.lineTo(r * 0.36f, -r * 0.08f)
        path.lineTo(r * 0.24f, r * 0.34f)
        path.lineTo(-r * 0.24f, r * 0.34f)
        path.lineTo(-r * 0.36f, -r * 0.08f)
        path.close()
        fill.color = aColor(mint, alpha, 0.18f)
        c.drawPath(path, fill)
        stroke.color = aColor(mint, alpha)
        stroke.strokeWidth = (r * 0.038f).coerceAtLeast(2.2f)
        c.drawPath(path, stroke)
        // Crosshair ring inside
        stroke.strokeWidth = (r * 0.018f).coerceAtLeast(1.2f)
        c.drawCircle(0f, r * 0.02f, r * 0.14f, stroke)
        text.typeface = tf
        text.textSize = (r * 0.15f).coerceAtLeast(9f)
        text.color = aColor(Color.WHITE, alpha)
        val tag = labelText.take(10).ifBlank { "নিয়ন্ত্রণ" }
        c.drawText(tag, 0f, r * 0.07f, text)
        c.restore()

        // Animated mint scissors sweeping across from right to snip strings
        val scX = r * (0.85f - snip * 0.92f)
        val scY = -r * 0.08f
        val bladeAngle = if (isCut) 6f else 22f
        stroke.color = aColor(mint, alpha, 0.95f)
        stroke.strokeWidth = (r * 0.032f).coerceAtLeast(2f)
        c.drawLine(scX, scY, scX - r * 0.26f, scY - bladeAngle * r * 0.0045f, stroke)
        c.drawLine(scX, scY, scX - r * 0.26f, scY + bladeAngle * r * 0.0045f, stroke)
        c.drawCircle(scX + r * 0.09f, scY - r * 0.08f, r * 0.07f, stroke)
        c.drawCircle(scX + r * 0.09f, scY + r * 0.08f, r * 0.07f, stroke)
    }

    private fun drawChainedDocument(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        val docW = r * 1.12f
        val docH = r * 1.38f
        rect.set(-docW / 2f, -docH / 2f, docW / 2f, docH / 2f)
        fill.color = aColor(Color.rgb(245, 240, 225), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = aColor(Color.rgb(200, 188, 162), alpha)
        stroke.strokeWidth = (r * 0.025f).coerceAtLeast(1.5f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)

        text.typeface = tf
        text.textSize = (r * 0.21f).coerceAtLeast(10f)
        text.color = aColor(Color.rgb(24, 24, 28), alpha)
        val header = labelText.take(12).ifBlank { "চুক্তি" }
        c.drawText(header, 0f, -docH * 0.22f, text)

        // Document body lines
        fill.color = aColor(Color.rgb(175, 164, 146), alpha)
        for (i in 0 until 4) {
            val ly = -docH * 0.05f + i * r * 0.14f
            val lw = if (i == 3) docW * 0.44f else docW * 0.68f
            rect.set(-docW * 0.34f, ly, -docW * 0.34f + lw, ly + r * 0.048f)
            c.drawRoundRect(rect, 3f, 3f, fill)
        }

        // Animated live blue ink signature wave
        val sigP = ((t * 0.9f) % 1.4f).coerceAtMost(1f)
        path.reset()
        val startX = -docW * 0.28f
        val sigY = docH * 0.36f
        path.moveTo(startX, sigY)
        val segs = 14
        for (i in 1..segs) {
            val u = i / segs.toFloat()
            if (u > sigP) break
            path.lineTo(startX + u * docW * 0.56f, sigY + sin(u * 4.5f * PI.toFloat()) * r * 0.065f)
        }
        stroke.color = aColor(Color.rgb(37, 99, 235), alpha)
        stroke.strokeWidth = (r * 0.032f).coerceAtLeast(2f)
        c.drawPath(path, stroke)

        // Crossed metallic dashed chains over the document
        stroke.pathEffect = dash
        stroke.color = aColor(Color.rgb(148, 163, 184), alpha, 0.92f)
        stroke.strokeWidth = (r * 0.075f).coerceAtLeast(4f)
        c.drawLine(-docW * 0.56f, -docH * 0.46f, docW * 0.56f, docH * 0.46f, stroke)
        c.drawLine(docW * 0.56f, -docH * 0.46f, -docW * 0.56f, docH * 0.46f, stroke)
        stroke.pathEffect = null

        // Tilted crimson glowing stamp
        c.save()
        c.rotate(-7f)
        rect.set(-r * 0.58f, docH * 0.18f, r * 0.58f, docH * 0.44f)
        fill.color = aColor(Color.rgb(52, 10, 14), alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha)
        stroke.strokeWidth = (r * 0.03f).coerceAtLeast(1.8f)
        c.drawRoundRect(rect, r * 0.07f, r * 0.07f, stroke)
        text.textSize = (r * 0.16f).coerceAtLeast(9f)
        text.color = aColor(Color.rgb(252, 165, 165), alpha)
        c.drawText("সিলমোহর", 0f, docH * 0.36f, text)
        c.restore()
    }

    private fun drawSurveillanceEye(c: Canvas, r: Float, t: Float, alpha: Int) {
        val red = Color.rgb(239, 68, 68)
        val lookX = sin(t * 1.5f) * r * 0.16f
        val blink = if ((t % 3.6f) > 3.42f) 0.15f else 1f

        // Sweeping crimson scan cone descending below eye
        path.reset()
        path.moveTo(lookX * 0.5f, 0f)
        path.lineTo(lookX * 1.8f - r * 0.62f, r * 0.92f)
        path.lineTo(lookX * 1.8f + r * 0.62f, r * 0.92f)
        path.close()
        fill.color = aColor(red, alpha, 0.22f)
        c.drawPath(path, fill)

        // Pulsing target ring at beam base
        val p = (t * 1.2f) % 1f
        stroke.color = aColor(red, alpha, (1f - p) * 0.85f)
        stroke.strokeWidth = (r * 0.028f).coerceAtLeast(1.5f)
        c.drawCircle(lookX * 1.4f, r * 0.72f, r * (0.10f + 0.20f * p), stroke)
        fill.color = aColor(red, alpha)
        c.drawCircle(lookX * 1.4f, r * 0.72f, r * 0.06f, fill)

        // Stylized sharp eye outline
        val eh = r * 0.42f * blink
        path.reset()
        path.moveTo(-r * 0.82f, -r * 0.12f)
        path.quadTo(0f, -r * 0.12f - eh * 1.35f, r * 0.82f, -r * 0.12f)
        path.quadTo(0f, -r * 0.12f + eh * 1.35f, -r * 0.82f, -r * 0.12f)
        path.close()
        fill.color = aColor(Color.rgb(22, 12, 16), alpha, 0.96f)
        c.drawPath(path, fill)
        stroke.color = aColor(red, alpha)
        stroke.strokeWidth = (r * 0.048f).coerceAtLeast(2.6f)
        c.drawPath(path, stroke)

        if (blink > 0.3f) {
            fill.color = aColor(red, alpha, 0.95f)
            c.drawCircle(lookX, -r * 0.12f, r * 0.24f, fill)
            fill.color = aColor(Color.rgb(12, 8, 10), alpha)
            c.drawCircle(lookX, -r * 0.12f, r * 0.11f, fill)
            fill.color = aColor(Color.WHITE, alpha, 0.88f)
            c.drawCircle(lookX - r * 0.05f, -r * 0.17f, r * 0.045f, fill)
        }
    }

    private fun drawPeopleMatrix(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        val cols = 6
        val rows = 5
        val total = cols * rows
        val litCount = (((t * 10f) % (total + 8)).toInt()).coerceIn(1, total)
        val cellW = (r * 1.72f) / cols
        val cellH = (r * 1.24f) / rows
        val startX = -r * 0.86f + cellW * 0.5f
        val startY = -r * 0.78f + cellH * 0.5f

        for (i in 0 until total) {
            val col = i % cols
            val row = i / cols
            val px = startX + col * cellW
            val py = startY + row * cellH
            val isLit = i < litCount
            fill.color = aColor(
                if (isLit) Color.rgb(239, 68, 68) else Color.rgb(71, 85, 105),
                alpha,
                if (isLit) 0.96f else 0.42f
            )
            c.drawCircle(px, py - cellH * 0.22f, cellH * 0.19f, fill)
            rect.set(px - cellW * 0.26f, py - cellH * 0.02f, px + cellW * 0.26f, py + cellH * 0.34f)
            c.drawRoundRect(rect, cellW * 0.14f, cellW * 0.14f, fill)
        }

        // Big animated counter readout beneath grid
        text.typeface = tf
        text.textSize = (r * 0.30f).coerceAtLeast(14f)
        text.color = aColor(Color.rgb(248, 113, 113), alpha)
        val readout = labelText.take(14).ifBlank { "$litCount জন" }
        c.drawText(readout, 0f, r * 0.82f, text)
    }

    private fun drawPodiumBubbles(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        // Minimalist flat 2D speaker behind dark briefing podium
        val headY = -r * 0.16f
        fill.color = aColor(Color.rgb(218, 168, 128), alpha)
        c.drawCircle(0f, headY, r * 0.20f, fill)
        fill.color = aColor(Color.rgb(28, 36, 52), alpha)
        rect.set(-r * 0.28f, headY + r * 0.16f, r * 0.28f, r * 0.32f)
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, fill)

        // Podium lectern + dual mics
        fill.color = aColor(Color.rgb(42, 34, 30), alpha)
        rect.set(-r * 0.42f, r * 0.22f, r * 0.42f, r * 0.78f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        stroke.color = aColor(Color.rgb(251, 191, 36), alpha, 0.55f)
        stroke.strokeWidth = (r * 0.024f).coerceAtLeast(1.4f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, stroke)

        // 3 staggered popping white speech bubbles
        val bubbles = arrayOf(
            Triple(-r * 0.52f, -r * 0.56f, labelText.take(8).ifBlank { "মন্তব্য..." }),
            Triple(r * 0.48f, -r * 0.48f, "?!"),
            Triple(0f, -r * 0.76f, "...")
        )
        for (i in bubbles.indices) {
            val pulse = 0.86f + 0.14f * sin(t * 3.6f - i * 1.1f)
            val (bx, by, bText) = bubbles[i]
            val bw = if (i == 0) r * 0.66f else r * 0.32f
            val bh = r * 0.26f
            c.save()
            c.scale(pulse, pulse, bx, by)
            rect.set(bx - bw / 2f, by - bh / 2f, bx + bw / 2f, by + bh / 2f)
            fill.color = aColor(Color.rgb(244, 246, 250), alpha, 0.96f)
            c.drawRoundRect(rect, bh * 0.36f, bh * 0.36f, fill)
            text.typeface = tf
            text.textSize = (r * 0.14f).coerceAtLeast(8f)
            text.color = aColor(Color.rgb(15, 23, 42), alpha)
            c.drawText(bText, bx, by + text.textSize * 0.34f, text)
            c.restore()
        }
    }

    private fun drawStrategy3Step(c: Canvas, r: Float, t: Float, alpha: Int, tf: Typeface) {
        val activeIdx = ((t * 0.9f).toInt()) % 3
        val colors = intArrayOf(Color.rgb(239, 68, 68), Color.rgb(251, 191, 36), Color.rgb(46, 242, 167))
        val nums = arrayOf("১", "২", "৩")
        val titles = arrayOf("প্রথম ধাপ", "দ্বিতীয় ধাপ", "চূড়ান্ত লক্ষ্য")
        val cardW = r * 1.72f
        val cardH = r * 0.46f
        val gap = r * 0.12f

        for (i in 0 until 3) {
            val isHot = i == activeIdx
            val top = -r * 0.82f + i * (cardH + gap)
            rect.set(-cardW / 2f, top, cardW / 2f, top + cardH)
            fill.color = aColor(Color.rgb(12, 18, 28), alpha, if (isHot) 0.98f else 0.72f)
            c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
            stroke.color = aColor(colors[i], alpha, if (isHot) 1f else 0.38f)
            stroke.strokeWidth = (if (isHot) r * 0.036f else r * 0.02f).coerceAtLeast(1.4f)
            c.drawRoundRect(rect, r * 0.10f, r * 0.10f, stroke)

            val badgeCx = -cardW / 2f + r * 0.24f
            val cy = top + cardH / 2f
            fill.color = aColor(colors[i], alpha, if (isHot) 1f else 0.55f)
            c.drawCircle(badgeCx, cy, r * 0.13f, fill)
            text.typeface = tf
            text.textSize = (r * 0.16f).coerceAtLeast(9f)
            text.color = aColor(Color.rgb(10, 14, 20), alpha)
            c.drawText(nums[i], badgeCx, cy + text.textSize * 0.34f, text)

            text.textAlign = Paint.Align.LEFT
            text.textSize = (r * 0.19f).coerceAtLeast(10f)
            text.color = aColor(Color.WHITE, alpha, if (isHot) 1f else 0.65f)
            c.drawText(titles[i], badgeCx + r * 0.24f, cy + text.textSize * 0.34f, text)
            text.textAlign = Paint.Align.CENTER
        }
    }

    private fun drawEquationBoard(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        val amber = Color.rgb(251, 191, 36)
        val mint = Color.rgb(46, 242, 167)

        // Gold-outlined dark equation box at top
        rect.set(-r * 0.90f, -r * 0.78f, r * 0.90f, -r * 0.22f)
        fill.color = aColor(Color.rgb(14, 18, 26), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
        stroke.color = aColor(amber, alpha, 0.90f)
        stroke.strokeWidth = (r * 0.03f).coerceAtLeast(1.8f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, stroke)

        text.typeface = tf
        text.textSize = (r * 0.20f).coerceAtLeast(10f)
        text.color = aColor(mint, alpha)
        val eq = labelText.take(16).ifBlank { "৳ × জন = কোটি" }
        c.drawText(eq, 0f, -r * 0.43f, text)

        // Mini blue crowd grid on bottom-left streaming golden coins to money bag on right
        fill.color = aColor(Color.rgb(56, 189, 248), alpha, 0.85f)
        for (row in 0 until 3) {
            for (col in 0 until 4) {
                val px = -r * 0.74f + col * r * 0.20f
                val py = r * 0.08f + row * r * 0.24f
                c.drawCircle(px, py, r * 0.055f, fill)
                rect.set(px - r * 0.055f, py + r * 0.055f, px + r * 0.055f, py + r * 0.15f)
                c.drawRoundRect(rect, 3f, 3f, fill)
            }
        }

        // Animated flying coins along arc into sack
        for (i in 0 until 4) {
            val u = (t * 1.15f + i * 0.25f) % 1f
            val cx = -r * 0.06f + u * r * 0.56f
            val cy = r * 0.28f - sin(u * PI.toFloat()) * r * 0.34f
            fill.color = aColor(amber, alpha)
            c.drawCircle(cx, cy, r * 0.07f, fill)
        }

        // Golden-brown money sack on bottom-right
        fill.color = aColor(Color.rgb(120, 92, 46), alpha)
        c.drawCircle(r * 0.56f, r * 0.46f, r * 0.28f, fill)
        stroke.color = aColor(amber, alpha, 0.85f)
        stroke.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        c.drawCircle(r * 0.56f, r * 0.46f, r * 0.28f, stroke)
        text.textSize = (r * 0.26f).coerceAtLeast(12f)
        text.color = aColor(amber, alpha)
        c.drawText("৳", r * 0.56f, r * 0.55f, text)
    }
}
