package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.graphics.Typeface
import com.example.engine.FactDocCinemaPrimitives.AMBER_GOLD
import com.example.engine.FactDocCinemaPrimitives.CRIMSON_ALERT
import com.example.engine.FactDocCinemaPrimitives.CYAN_NEON
import com.example.engine.FactDocCinemaPrimitives.MINT_NEON
import com.example.engine.FactDocCinemaPrimitives.TEXT_WHITE
import com.example.engine.FactDocCinemaPrimitives.argbMul
import com.example.engine.FactDocCinemaPrimitives.drawFactDocFrameChrome
import com.example.engine.FactDocCinemaPrimitives.drawFactPill
import com.example.engine.FactDocCinemaPrimitives.drawGlowingBangladeshMap
import com.example.engine.FactDocCinemaPrimitives.drawMinimalCharacter
import com.example.engine.FactDocCinemaPrimitives.drawStatusCrossOrCheck
import com.example.engine.FactDocCinemaPrimitives.easeOutBack
import com.example.engine.FactDocCinemaPrimitives.easeOutCubic
import com.example.engine.FactDocCinemaPrimitives.fillPaint
import com.example.engine.FactDocCinemaPrimitives.path
import com.example.engine.FactDocCinemaPrimitives.rectF
import com.example.engine.FactDocCinemaPrimitives.strokePaint
import com.example.engine.FactDocCinemaPrimitives.textPaint
import kotlin.math.cos
import kotlin.math.sin

/**
 * Renders the 9 investigative, editorial, and strategic documentary scenes
 * of Fact-Doc Cinema mode (Quad Checklist Grid, Treaty Chains, Barbed-Wire Counter,
 * Briefing Bubbles, Capitol Strings, Covert Curtain HUD, 3-Step Cards, Quotes, David-vs-Goliath).
 */
internal object FactDocCinemaStoryScenes {

    fun drawQuadCapabilityGrid(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace)

        val isDefense = spec.subVariant == "DEFENSE_NEGATED"
        val items = if (isDefense) {
            listOf("এয়ার ডিফেন্স", "সামরিক স্যাটেলাইট", "পারমাণবিক অস্ত্র", "সামরিক জোট")
        } else {
            listOf("প্রথম সীমাবদ্ধতা", "দ্বিতীয় সংকট", "তৃতীয় ঝুঁকি", "চতুর্থ চ্যালেঞ্জ")
        }

        val cardW = wf * 0.40f
        val cardH = hf * 0.21f
        val gapX = wf * 0.05f
        val gapY = hf * 0.032f
        val startX = (wf - (cardW * 2 + gapX)) / 2f
        val startY = hf * 0.22f

        items.forEachIndexed { idx, label ->
            val col = idx % 2
            val row = idx / 2
            val reveal = ((progress - idx * 0.16f) / 0.22f).coerceIn(0f, 1f)
            if (reveal <= 0.02f) return@forEachIndexed

            val crossedOut = progress > (idx * 0.16f + 0.18f)
            val cx = startX + col * (cardW + gapX) + cardW / 2f
            val cy = startY + row * (cardH + gapY) + cardH / 2f
            val s = easeOutBack(reveal)

            canvas.save()
            canvas.scale(s, s, cx, cy)
            rectF.set(cx - cardW / 2f, cy - cardH / 2f, cx + cardW / 2f, cy + cardH / 2f)
            fillPaint.color = Color.argb((alpha * 0.88f).toInt(), 9, 17, 30)
            canvas.drawRoundRect(rectF, 18f, 18f, fillPaint)
            strokePaint.color = argbMul(if (crossedOut) CRIMSON_ALERT else CYAN_NEON, 0.88f, alpha)
            strokePaint.strokeWidth = 2.6f
            strokePaint.pathEffect = null
            canvas.drawRoundRect(rectF, 18f, 18f, strokePaint)

            // Minimal crisp vector icon in upper 62% of card
            val iconCy = cy - cardH * 0.12f
            val iconAlpha = if (crossedOut) (alpha * 0.42f).toInt() else alpha
            when (idx) {
                0 -> {
                    // SAM launcher truck icon
                    fillPaint.color = Color.argb(iconAlpha, 77, 107, 62)
                    rectF.set(cx - cardW * 0.26f, iconCy - 6f, cx + cardW * 0.26f, iconCy + 16f)
                    canvas.drawRoundRect(rectF, 5f, 5f, fillPaint)
                    canvas.save()
                    canvas.rotate(-32f, cx - cardW * 0.18f, iconCy - 4f)
                    rectF.set(cx - cardW * 0.22f, iconCy - 26f, cx + cardW * 0.08f, iconCy - 4f)
                    canvas.drawRoundRect(rectF, 4f, 4f, fillPaint)
                    canvas.restore()
                }
                1 -> {
                    // Military satellite icon
                    fillPaint.color = Color.argb(iconAlpha, 37, 99, 235)
                    canvas.drawRect(cx - cardW * 0.34f, iconCy - 12f, cx - cardW * 0.09f, iconCy + 12f, fillPaint)
                    canvas.drawRect(cx + cardW * 0.09f, iconCy - 12f, cx + cardW * 0.34f, iconCy + 12f, fillPaint)
                    fillPaint.color = Color.argb(iconAlpha, 148, 163, 184)
                    canvas.drawRect(cx - cardW * 0.07f, iconCy - 16f, cx + cardW * 0.07f, iconCy + 16f, fillPaint)
                }
                2 -> {
                    // Glowing amber nuclear atom icon
                    val r = cardW * 0.22f
                    strokePaint.color = argbMul(AMBER_GOLD, 0.95f, iconAlpha)
                    strokePaint.strokeWidth = 3.2f
                    for (deg in listOf(0f, 60f, 120f)) {
                        canvas.save()
                        canvas.rotate(deg, cx, iconCy)
                        canvas.drawOval(cx - r, iconCy - r * 0.42f, cx + r, iconCy + r * 0.42f, strokePaint)
                        canvas.restore()
                    }
                    fillPaint.color = argbMul(AMBER_GOLD, 1f, iconAlpha)
                    canvas.drawCircle(cx, iconCy, 6f, fillPaint)
                }
                else -> {
                    // Neon blue chain-link alliance rings
                    val r = cardW * 0.14f
                    strokePaint.color = argbMul(CYAN_NEON, 0.96f, iconAlpha)
                    strokePaint.strokeWidth = 6f
                    canvas.drawRoundRect(cx - r * 1.9f, iconCy - r * 0.72f, cx + r * 0.25f, iconCy + r * 0.72f, r * 0.72f, r * 0.72f, strokePaint)
                    canvas.drawRoundRect(cx - r * 0.25f, iconCy - r * 0.72f, cx + r * 1.9f, iconCy + r * 0.72f, r * 0.72f, r * 0.72f, strokePaint)
                }
            }

            // Label at card bottom
            textPaint.typeface = bengaliFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = minDim * 0.028f
            textPaint.color = if (crossedOut) argbMul(CRIMSON_ALERT, 0.94f, alpha) else argbMul(TEXT_WHITE, 0.96f, alpha)
            canvas.drawText(label, cx, cy + cardH * 0.34f, textPaint)

            // Crisp animated Red X in top-right corner of card
            if (crossedOut) {
                val xT = ((progress - (idx * 0.16f + 0.18f)) / 0.16f).coerceIn(0f, 1f)
                drawStatusCrossOrCheck(canvas, cx + cardW * 0.34f, cy - cardH * 0.32f, minDim * 0.052f, true, xT, alpha)
            }
            canvas.restore()
        }

        drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.71f, minDim * 0.030f, CRIMSON_ALERT, alpha, bengaliFace)
    }

    fun drawTreatyDocSignChain(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = Color.rgb(16, 28, 38))

        val docCx = wf * 0.50f
        val docCy = hf * 0.46f
        val docW = minDim * 0.44f
        val docH = docW * 1.28f

        if (spec.subVariant == "SOVEREIGN_DECISION") {
            drawGlowingBangladeshMap(canvas, docCx, docCy, minDim * 0.62f, alpha, MINT_NEON, fillAlpha = 0.12f)
        } else if (spec.subVariant == "SURRENDER_TABLE") {
            // Dark green surrender table + white surrender flag on left
            fillPaint.color = Color.argb(alpha, 14, 72, 46)
            rectF.set(wf * 0.14f, hf * 0.56f, wf * 0.86f, hf * 0.62f)
            canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
            strokePaint.color = Color.argb(alpha, 146, 98, 52)
            strokePaint.strokeWidth = 6f
            canvas.drawLine(wf * 0.18f, hf * 0.62f, wf * 0.18f, hf * 0.71f, strokePaint)
            canvas.drawLine(wf * 0.82f, hf * 0.62f, wf * 0.82f, hf * 0.71f, strokePaint)
            // White surrender flag
            strokePaint.color = Color.argb(alpha, 148, 163, 184)
            strokePaint.strokeWidth = 3f
            canvas.drawLine(wf * 0.24f, hf * 0.56f, wf * 0.24f, hf * 0.40f, strokePaint)
            fillPaint.color = Color.argb(alpha, 248, 250, 252)
            canvas.drawRect(wf * 0.24f, hf * 0.40f, wf * 0.36f, hf * 0.48f, fillPaint)
        }

        // Cream official document sheet popping in
        val popS = easeOutBack((progress * 2.8f).coerceIn(0f, 1f))
        canvas.save()
        canvas.scale(popS, popS, docCx, docCy)
        rectF.set(docCx - docW / 2f, docCy - docH / 2f, docCx + docW / 2f, docCy + docH / 2f)
        fillPaint.color = Color.argb(alpha, 246, 241, 228)
        canvas.drawRoundRect(rectF, 12f, 12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 203, 195, 178)
        strokePaint.strokeWidth = 2.4f
        canvas.drawRoundRect(rectF, 12f, 12f, strokePaint)

        // Title + Big Year inside sheet
        textPaint.typeface = bengaliFace
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.textSize = minDim * 0.036f
        textPaint.color = Color.argb(alpha, 20, 26, 36)
        canvas.drawText(spec.pillPrimary.take(18), docCx, docCy - docH * 0.26f, textPaint)

        if (spec.subVariant == "TREATY_CHAIN") {
            textPaint.typeface = headlineFace
            textPaint.textSize = minDim * 0.088f
            textPaint.color = Color.argb(alpha, 15, 23, 42)
            canvas.drawText(spec.heroNumber.ifBlank { "১৯৭২" }, docCx, docCy - docH * 0.04f, textPaint)
        }

        // Clean horizontal document text lines
        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 148, 138, 122)
        strokePaint.strokeWidth = 4f
        strokePaint.pathEffect = null
        for (i in 0..2) {
            val ly = docCy + docH * (0.08f + i * 0.085f)
            canvas.drawLine(docCx - docW * 0.34f, ly, docCx + docW * (if (i == 2) 0.16f else 0.34f), ly, strokePaint)
        }

        // Animated blue ink signature wave drawing itself from left to right
        val sigT = ((progress - 0.18f) / 0.38f).coerceIn(0f, 1f)
        if (sigT > 0.02f) {
            strokePaint.color = Color.argb(alpha, 37, 99, 235)
            strokePaint.strokeWidth = 4.2f
            path.reset()
            val sigStartX = docCx - docW * 0.30f
            val sigWidth = docW * 0.60f * sigT
            val sigY = docCy + docH * 0.36f
            path.moveTo(sigStartX, sigY)
            val steps = 16
            for (k in 1..steps) {
                val f = k / steps.toFloat()
                val px = sigStartX + sigWidth * f
                val py = sigY + sin(f * 16f) * (docH * 0.035f)
                path.lineTo(px, py)
            }
            canvas.drawPath(path, strokePaint)
        }
        canvas.restore()

        // Contextual Chain Lock X ("গোলামির চুক্তি")
        if (spec.subVariant == "TREATY_CHAIN" && progress > 0.52f) {
            val chT = easeOutCubic(((progress - 0.52f) / 0.25f).coerceIn(0f, 1f))
            strokePaint.color = Color.argb((alpha * chT).toInt(), 148, 163, 184)
            strokePaint.strokeWidth = 10f
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(18f, 10f), 0f)
            canvas.drawLine(docCx - docW * 0.64f, docCy - docH * 0.54f, docCx + docW * 0.64f, docCy + docH * 0.54f, strokePaint)
            canvas.drawLine(docCx + docW * 0.64f, docCy - docH * 0.54f, docCx - docW * 0.64f, docCy + docH * 0.54f, strokePaint)
            strokePaint.pathEffect = null
        }

        val stampBorder = if (spec.subVariant == "SOVEREIGN_DECISION") MINT_NEON else CRIMSON_ALERT
        drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.69f, minDim * 0.034f, stampBorder, alpha, bengaliFace)
    }

    fun drawBarbedWireCountGrid(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = Color.rgb(42, 12, 18))

        // Horizontal barbed-wire fence lines across mid-stage
        if (spec.subVariant == "BORDER_FENCE") {
            strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 148, 163, 184)
            strokePaint.strokeWidth = 2.2f
            strokePaint.pathEffect = null
            for (row in 0..3) {
                val y = hf * (0.42f + row * 0.052f)
                canvas.drawLine(wf * 0.05f, y, wf * 0.95f, y, strokePaint)
                var bx = wf * 0.10f
                while (bx < wf * 0.92f) {
                    canvas.drawLine(bx - 5f, y - 5f, bx + 5f, y + 5f, strokePaint)
                    canvas.drawLine(bx + 5f, y - 5f, bx - 5f, y + 5f, strokePaint)
                    bx += wf * 0.075f
                }
            }
        }

        // Exact dynamic grid of human figures lighting up one by one into vibrant crimson!
        val totalTargets = spec.countValue.coerceIn(6, 40)
        val cols = if (totalTargets <= 12) 6 else 7
        val rows = (totalTargets + cols - 1) / cols
        val cellW = (wf * 0.78f) / cols
        val cellH = (hf * 0.30f) / rows.coerceAtLeast(1)
        val startX = wf * 0.11f + cellW * 0.5f
        val startY = hf * 0.27f

        val litNow = (totalTargets * easeOutCubic((progress * 1.25f).coerceIn(0f, 1f))).toInt().coerceIn(0, totalTargets)
        for (i in 0 until totalTargets) {
            val r = i / cols
            val c = i % cols
            val px = startX + c * cellW
            val py = startY + r * cellH
            val isLit = i < litNow
            val figR = minOf(cellW, cellH) * 0.18f
            if (isLit) {
                fillPaint.color = argbMul(CRIMSON_ALERT, 0.96f, alpha)
                canvas.drawCircle(px, py - figR * 1.1f, figR * 0.75f, fillPaint)
                rectF.set(px - figR * 1.05f, py - figR * 0.15f, px + figR * 1.05f, py + figR * 1.45f)
                canvas.drawRoundRect(rectF, figR * 0.5f, figR * 0.5f, fillPaint)
            } else {
                strokePaint.color = Color.argb((alpha * 0.42f).toInt(), 148, 163, 184)
                strokePaint.strokeWidth = 2f
                canvas.drawCircle(px, py - figR * 1.1f, figR * 0.72f, strokePaint)
                rectF.set(px - figR, py - figR * 0.15f, px + figR, py + figR * 1.4f)
                canvas.drawRoundRect(rectF, figR * 0.45f, figR * 0.45f, strokePaint)
            }
        }

        // Flickering memorial candle at lower center
        val canX = wf * 0.50f
        val canY = hf * 0.62f
        val flicker = sin(localMs / 85f) * 3f
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        canvas.drawRect(canX - 6f, canY - 24f, canX + 6f, canY + 4f, fillPaint)
        fillPaint.color = argbMul(AMBER_GOLD, 0.96f, alpha)
        canvas.drawOval(canX - 7f, canY - 46f + flicker, canX + 7f, canY - 24f, fillPaint)

        // Live big crimson counter ("৩৪ জন বাংলাদেশি")
        val liveCountBn = SvgVectorSceneRenderer.toBengaliDigits(litNow.coerceAtLeast(1).toString())
        textPaint.typeface = headlineFace
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.textSize = minDim * 0.115f
        textPaint.color = argbMul(CRIMSON_ALERT, 0.98f, alpha)
        canvas.drawText(liveCountBn, wf * 0.34f, hf * 0.70f, textPaint)
        textPaint.typeface = bengaliFace
        textPaint.textSize = minDim * 0.044f
        textPaint.color = argbMul(TEXT_WHITE, 0.95f, alpha)
        val suffix = if (spec.subVariant == "BORDER_FENCE") "জন বাংলাদেশি" else "জন ক্ষতিগ্রস্ত"
        canvas.drawText(suffix, wf * 0.60f, hf * 0.695f, textPaint)

        drawFactPill(canvas, spec.pillPrimary, wf * 0.30f, hf * 0.19f, minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, wf * 0.70f, hf * 0.19f, minDim * 0.028f, CRIMSON_ALERT, alpha, bengaliFace)
    }

    fun drawPodiumBriefingBubbles(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace)

        val isWait = spec.subVariant == "HOURGLASS_WAIT"
        val cx = wf * 0.50f

        if (isWait) {
            // Big "৫০ বছর অপেক্ষা" + glowing hourglass above lone citizen + megaphone bubbles
            textPaint.typeface = bengaliFace
            textPaint.textSize = minDim * 0.068f
            textPaint.color = argbMul(MINT_NEON, 0.96f, alpha)
            canvas.drawText(spec.pillPrimary, cx, hf * 0.22f, textPaint)

            // Animated sand hourglass
            val hgY = hf * 0.34f
            val hgH = minDim * 0.14f
            val hgW = hgH * 0.66f
            strokePaint.color = argbMul(AMBER_GOLD, 0.90f, alpha)
            strokePaint.strokeWidth = 3.5f
            canvas.drawLine(cx - hgW * 0.6f, hgY - hgH * 0.5f, cx + hgW * 0.6f, hgY - hgH * 0.5f, strokePaint)
            canvas.drawLine(cx - hgW * 0.6f, hgY + hgH * 0.5f, cx + hgW * 0.6f, hgY + hgH * 0.5f, strokePaint)
            path.reset()
            path.moveTo(cx - hgW * 0.5f, hgY - hgH * 0.5f)
            path.lineTo(cx + hgW * 0.5f, hgY - hgH * 0.5f)
            path.lineTo(cx, hgY)
            path.lineTo(cx + hgW * 0.5f, hgY + hgH * 0.5f)
            path.lineTo(cx - hgW * 0.5f, hgY + hgH * 0.5f)
            path.lineTo(cx, hgY)
            path.close()
            canvas.drawPath(path, strokePaint)
            // Flowing sand triangle at bottom
            val sandH = hgH * 0.42f * progress
            fillPaint.color = argbMul(AMBER_GOLD, 0.85f, alpha)
            path.reset()
            path.moveTo(cx - hgW * 0.40f, hgY + hgH * 0.48f)
            path.lineTo(cx + hgW * 0.40f, hgY + hgH * 0.48f)
            path.lineTo(cx, hgY + hgH * 0.48f - sandH)
            path.close()
            canvas.drawPath(path, fillPaint)

            val tilt = if (progress > 0.65f) 14f else 0f
            drawMinimalCharacter(canvas, cx, hf * 0.66f, minDim * 0.25f, Color.rgb(37, 99, 235), alpha, headTiltDeg = tilt)

            // Speech bubbles: "ঘোষণা..." (left) & "আশ্বাস..." (right)
            if (progress > 0.22f) {
                drawFactPill(canvas, "ঘোষণা...", wf * 0.25f, hf * 0.47f, minDim * 0.028f, TEXT_WHITE, alpha, bengaliFace, fillColor = Color.WHITE, textColor = Color.rgb(15, 23, 42))
            }
            if (progress > 0.48f) {
                drawFactPill(canvas, "আশ্বাস...", wf * 0.75f, hf * 0.52f, minDim * 0.028f, TEXT_WHITE, alpha, bengaliFace, fillColor = Color.WHITE, textColor = Color.rgb(15, 23, 42))
            }
        } else {
            // Speaker behind podium with dual mics + popping white speech callouts
            drawMinimalCharacter(canvas, cx, hf * 0.58f, minDim * 0.22f, Color.rgb(30, 58, 138), alpha)
            // Podium box
            fillPaint.color = Color.argb(alpha, 38, 48, 62)
            rectF.set(cx - minDim * 0.16f, hf * 0.49f, cx + minDim * 0.16f, hf * 0.63f)
            canvas.drawRoundRect(rectF, 10f, 10f, fillPaint)
            strokePaint.color = Color.argb(alpha, 71, 85, 105)
            strokePaint.strokeWidth = 2.5f
            canvas.drawRoundRect(rectF, 10f, 10f, strokePaint)

            val bubbles = listOf(
                Triple("বাংলাদেশ...", wf * 0.24f, hf * 0.36f),
                Triple("নতুন মন্তব্য...", wf * 0.74f, hf * 0.34f),
                Triple("!", wf * 0.24f, hf * 0.48f),
                Triple("?!", wf * 0.76f, hf * 0.48f)
            )
            bubbles.forEachIndexed { idx, (txt, bx, by) ->
                val pop = easeOutBack(((progress - idx * 0.16f) / 0.22f).coerceIn(0f, 1f))
                if (pop > 0.02f) {
                    drawFactPill(
                        canvas, txt, bx, by, minDim * 0.028f, TEXT_WHITE, alpha, bengaliFace,
                        fillColor = Color.rgb(248, 250, 252), textColor = Color.rgb(15, 23, 42), scale = pop
                    )
                }
            }
        }
        drawFactPill(canvas, spec.pillSecondary, cx, hf * 0.70f, minDim * 0.030f, AMBER_GOLD, alpha, bengaliFace)
    }

    fun drawCapitolBuildingStrings(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = Color.rgb(12, 34, 42))

        val cx = wf * 0.50f
        val baseY = hf * 0.65f
        val bldW = wf * 0.72f
        val bldH = hf * 0.20f

        // Sleek architectural Capitol / Secretariat facade
        fillPaint.color = Color.argb(alpha, 16, 42, 46)
        canvas.drawRect(cx - bldW * 0.46f, baseY - bldH, cx + bldW * 0.46f, baseY, fillPaint)
        // Roof pediment
        path.reset()
        path.moveTo(cx - bldW * 0.50f, baseY - bldH)
        path.lineTo(cx, baseY - bldH - minDim * 0.09f)
        path.lineTo(cx + bldW * 0.50f, baseY - bldH)
        path.close()
        fillPaint.color = Color.argb(alpha, 24, 58, 62)
        canvas.drawPath(path, fillPaint)
        // 5 vertical columns
        fillPaint.color = Color.argb(alpha, 56, 94, 96)
        for (i in 0..4) {
            val colX = cx - bldW * 0.36f + i * (bldW * 0.18f)
            canvas.drawRect(colX - 8f, baseY - bldH + 8f, colX + 8f, baseY - 8f, fillPaint)
        }

        // Control dashed crimson string descending from top when CONTROL_STRING
        if (spec.subVariant == "CONTROL_STRING") {
            val dropY = hf * (0.14f + 0.32f * easeOutCubic(progress))
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.90f, alpha)
            strokePaint.strokeWidth = 3f
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(10f, 6f), 0f)
            canvas.drawLine(cx, hf * 0.14f, cx, dropY, strokePaint)
            strokePaint.pathEffect = null
            drawStatusCrossOrCheck(canvas, wf * 0.80f, hf * 0.31f, minDim * 0.055f, true, progress * 2f, alpha)
        }

        drawFactPill(canvas, spec.pillPrimary, cx, hf * 0.31f, minDim * 0.030f, MINT_NEON, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, cx, hf * 0.69f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
    }

    fun drawCurtainCovertHandHud(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = Color.rgb(46, 12, 18))

        val slide = easeOutCubic((progress * 1.8f).coerceIn(0f, 1f))
        if (spec.subVariant == "BLOCKING_HAND") {
            // Green reaching hand from left blocked by crimson descending hand above while jet waits on right
            val leftHandX = wf * (0.12f + 0.24f * slide)
            val handY = hf * 0.45f
            fillPaint.color = argbMul(MINT_NEON, 0.85f, alpha)
            rectF.set(0f, handY - 18f, leftHandX, handY + 18f)
            canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
            // Blocking crimson hand dropping from top
            val dropY = hf * (0.20f + 0.22f * easeOutCubic(((progress - 0.25f) / 0.45f).coerceIn(0f, 1f)))
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.96f, alpha)
            strokePaint.strokeWidth = 5f
            rectF.set(leftHandX - 24f, dropY - 34f, leftHandX + 26f, dropY + 34f)
            canvas.drawRoundRect(rectF, 14f, 14f, strokePaint)
            FactDocCinemaPrimitives.drawFighterJetProfile(canvas, wf * 0.72f, handY, minDim * 0.34f, alpha)
        } else {
            // Dark draped curtain on right + glowing crimson covert hand handing secret envelope + green HUD lock box
            val curtLeft = wf * 0.58f
            fillPaint.color = Color.argb(alpha, 12, 16, 26)
            canvas.drawRect(curtLeft, hf * 0.16f, wf * 0.92f, hf * 0.56f, fillPaint)
            strokePaint.color = Color.argb((alpha * 0.25f).toInt(), 100, 116, 139)
            strokePaint.strokeWidth = 2f
            for (i in 0..5) {
                val fx = curtLeft + i * (wf * 0.058f)
                canvas.drawLine(fx, hf * 0.16f, fx, hf * 0.56f, strokePaint)
            }
            // Covert glowing crimson hand emerging from behind curtain
            val handX = curtLeft - wf * 0.14f * slide
            val handY = hf * 0.42f
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.96f, alpha)
            strokePaint.strokeWidth = 4.5f
            rectF.set(handX - 42f, handY - 20f, handX + 18f, handY + 20f)
            canvas.drawRoundRect(rectF, 14f, 14f, strokePaint)
            // Secret amber envelope
            fillPaint.color = Color.argb(alpha, 120, 86, 46)
            rectF.set(handX + 8f, handY - 36f, handX + 58f, handY - 6f)
            canvas.drawRoundRect(rectF, 4f, 4f, fillPaint)
            strokePaint.color = argbMul(AMBER_GOLD, 0.92f, alpha)
            strokePaint.strokeWidth = 2f
            canvas.drawRect(rectF, strokePaint)

            // Green HUD target lock brackets snapping around covert hand
            if (progress > 0.45f) {
                val lockR = minDim * 0.14f
                strokePaint.color = argbMul(MINT_NEON, 0.96f, alpha)
                strokePaint.strokeWidth = 3.8f
                val lx = handX + 10f
                val ly = handY - 6f
                canvas.drawLine(lx - lockR, ly - lockR, lx - lockR + 24f, ly - lockR, strokePaint)
                canvas.drawLine(lx - lockR, ly - lockR, lx - lockR, ly - lockR + 24f, strokePaint)
                canvas.drawLine(lx + lockR, ly + lockR, lx + lockR - 24f, ly + lockR, strokePaint)
                canvas.drawLine(lx + lockR, ly + lockR, lx + lockR, ly + lockR - 24f, strokePaint)
            }

            // Two observer characters below ("নিরাপত্তা বিশ্লেষক")
            drawMinimalCharacter(canvas, wf * 0.22f, hf * 0.69f, minDim * 0.18f, Color.rgb(59, 130, 246), alpha)
            drawMinimalCharacter(canvas, wf * 0.78f, hf * 0.69f, minDim * 0.18f, Color.rgb(16, 185, 129), alpha)
        }

        drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.24f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.64f, minDim * 0.028f, MINT_NEON, alpha, bengaliFace)
    }

    fun drawThreeStepStrategyCards(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace)

        val steps = if (spec.subVariant == "HILL_3STEP") {
            listOf(
                Triple("১", "পাহাড় অস্থির রাখো", CRIMSON_ALERT),
                Triple("২", "সেনাবাহিনীকে ব্যস্ত রাখো", AMBER_GOLD),
                Triple("৩", "তারপর বিচ্ছিন্ন করো", CYAN_NEON)
            )
        } else {
            listOf(
                Triple("১", spec.pillPrimary.take(24), CRIMSON_ALERT),
                Triple("২", spec.headlineText.take(24), AMBER_GOLD),
                Triple("৩", spec.pillSecondary.take(24), MINT_NEON)
            )
        }

        val cardW = wf * 0.84f
        val cardH = hf * 0.145f
        val leftX = (wf - cardW) / 2f
        val startY = hf * 0.22f
        val gap = hf * 0.028f

        steps.forEachIndexed { idx, (numBn, title, accent) ->
            val rev = easeOutCubic(((progress - idx * 0.22f) / 0.26f).coerceIn(0f, 1f))
            if (rev <= 0.02f) return@forEachIndexed
            val slideX = (1f - rev) * wf * 0.18f
            val topY = startY + idx * (cardH + gap)
            val cy = topY + cardH * 0.5f

            rectF.set(leftX + slideX, topY, leftX + slideX + cardW, topY + cardH)
            fillPaint.color = Color.argb((alpha * 0.90f * rev).toInt(), 9, 17, 30)
            canvas.drawRoundRect(rectF, 16f, 16f, fillPaint)
            strokePaint.color = argbMul(accent, 0.86f * rev, alpha)
            strokePaint.strokeWidth = 2.4f
            canvas.drawRoundRect(rectF, 16f, 16f, strokePaint)

            // Number circle badge top-left
            val badgeX = rectF.left + 26f
            val badgeY = rectF.top + 26f
            fillPaint.color = argbMul(accent, 0.96f * rev, alpha)
            canvas.drawCircle(badgeX, badgeY, 15f, fillPaint)
            textPaint.typeface = bengaliFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = 18f
            textPaint.color = Color.argb(alpha, 5, 10, 20)
            canvas.drawText(numBn, badgeX, badgeY + 6f, textPaint)

            // Mini thematic graphic on left side of card
            val iconCx = rectF.left + cardW * 0.22f
            when (idx) {
                0 -> {
                    // Burning hills silhouette
                    fillPaint.color = Color.argb((alpha * rev).toInt(), 20, 42, 46)
                    path.reset()
                    path.moveTo(iconCx - 44f, cy + 28f)
                    path.lineTo(iconCx - 14f, cy - 16f)
                    path.lineTo(iconCx + 12f, cy + 10f)
                    path.lineTo(iconCx + 36f, cy - 12f)
                    path.lineTo(iconCx + 52f, cy + 28f)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                    fillPaint.color = argbMul(AMBER_GOLD, 0.92f * rev, alpha)
                    canvas.drawCircle(iconCx - 12f, cy - 10f, 10f, fillPaint)
                    fillPaint.color = argbMul(CRIMSON_ALERT, 0.92f * rev, alpha)
                    canvas.drawCircle(iconCx + 28f, cy - 8f, 9f, fillPaint)
                }
                1 -> {
                    // 3 green uniformed soldiers
                    for (s in -1..1) {
                        drawMinimalCharacter(canvas, iconCx + s * 22f, cy + 32f, cardH * 0.62f, Color.rgb(77, 107, 62), (alpha * rev).toInt())
                    }
                }
                else -> {
                    drawGlowingBangladeshMap(canvas, iconCx, cy, cardH * 0.72f, (alpha * rev).toInt(), MINT_NEON, fillAlpha = 0.16f)
                }
            }

            // Crisp Bengali step title on right side of card
            textPaint.typeface = bengaliFace
            textPaint.textAlign = Paint.Align.LEFT
            textPaint.textSize = minDim * 0.038f
            textPaint.color = argbMul(TEXT_WHITE, 0.96f * rev, alpha)
            canvas.drawText(title, rectF.left + cardW * 0.42f, cy + 10f, textPaint)
            textPaint.textAlign = Paint.Align.CENTER
        }
    }

    fun drawQuoteCauseMetaphor(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val borderCol = if (spec.subVariant == "GRASS_TO_ATOM") AMBER_GOLD else MINT_NEON
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = Color.rgb(18, 30, 38))

        val cx = wf * 0.50f

        if (spec.subVariant == "BOLD_QUESTION") {
            // Dramatic cinematic large centered Bengali question over glowing dark horizon
            val s = easeOutBack((progress * 2.4f).coerceIn(0f, 1f))
            canvas.save()
            canvas.scale(s, s, cx, hf * 0.44f)
            textPaint.typeface = bengaliFace
            textPaint.textSize = minDim * 0.072f
            textPaint.color = argbMul(TEXT_WHITE, 0.98f, alpha)
            canvas.drawText(spec.headlineText.take(26), cx, hf * 0.45f, textPaint)
            canvas.restore()
            drawFactPill(canvas, spec.pillSecondary, cx, hf * 0.58f, minDim * 0.030f, CRIMSON_ALERT, alpha, bengaliFace)
            return
        }

        // Top Gold/Mint Bordered Editorial Quote Box
        val qBoxW = wf * 0.84f
        val qBoxH = hf * 0.16f
        val qTop = hf * 0.19f
        rectF.set(cx - qBoxW / 2f, qTop, cx + qBoxW / 2f, qTop + qBoxH)
        fillPaint.color = Color.argb((alpha * 0.88f).toInt(), 9, 17, 28)
        canvas.drawRoundRect(rectF, 14f, 14f, fillPaint)
        strokePaint.color = argbMul(borderCol, 0.72f, alpha)
        strokePaint.strokeWidth = 2.2f
        canvas.drawRoundRect(rectF, 14f, 14f, strokePaint)

        // Quote text & attribution inside box
        textPaint.typeface = bengaliFace
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.textSize = minDim * 0.036f
        textPaint.color = argbMul(TEXT_WHITE, 0.96f, alpha)
        canvas.drawText("“${spec.headlineText.take(30)}”", cx, qTop + qBoxH * 0.46f, textPaint)
        textPaint.textSize = minDim * 0.028f
        textPaint.color = argbMul(borderCol, 0.92f, alpha)
        canvas.drawText(spec.pillPrimary, cx, qTop + qBoxH * 0.78f, textPaint)

        // Visual Metaphor Stage below quote box
        val stageY = hf * 0.54f
        when (spec.subVariant) {
            "GRASS_TO_ATOM" -> {
                // Left: Green grass blades -> Animated arrow -> Right: Glowing amber nuclear atom
                val lx = wf * 0.25f
                val rx = wf * 0.75f
                strokePaint.color = argbMul(MINT_NEON, 0.92f, alpha)
                strokePaint.strokeWidth = 5f
                for (i in -3..3) {
                    canvas.drawLine(lx + i * 9f, stageY + 34f, lx + i * 13f, stageY - 26f - (i % 2) * 14f, strokePaint)
                }
                // Arrow connecting left to right
                val arrowT = easeOutCubic(((progress - 0.18f) / 0.35f).coerceIn(0f, 1f))
                strokePaint.color = argbMul(TEXT_WHITE, 0.88f, alpha)
                strokePaint.strokeWidth = 4f
                val endX = wf * 0.40f + (wf * 0.20f) * arrowT
                canvas.drawLine(wf * 0.40f, stageY, endX, stageY, strokePaint)
                // Glowing nuclear atom on right
                val r = minDim * 0.11f
                strokePaint.color = argbMul(AMBER_GOLD, 0.96f, alpha)
                strokePaint.strokeWidth = 3.8f
                for (deg in listOf(0f, 60f, 120f)) {
                    canvas.save()
                    canvas.rotate(deg + (localMs / 40f), rx, stageY)
                    canvas.drawOval(rx - r, stageY - r * 0.40f, rx + r, stageY + r * 0.40f, strokePaint)
                    canvas.restore()
                }
                fillPaint.color = argbMul(AMBER_GOLD, 1f, alpha)
                canvas.drawCircle(rx, stageY, 8f, fillPaint)
                drawFactPill(canvas, "ঘাস খেয়ে", lx, stageY + 72f, minDim * 0.028f, MINT_NEON, alpha, bengaliFace)
                drawFactPill(canvas, "তবু বোমা", rx, stageY + 72f, minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace)
            }
            "SWORD_SUN_MOON" -> {
                // Shining upright sword in mountain silhouette + Sun (left) transitioning to Crescent Moon (right)
                fillPaint.color = Color.argb(alpha, 12, 20, 32)
                path.reset()
                path.moveTo(0f, hf * 0.68f)
                path.lineTo(wf * 0.30f, hf * 0.58f)
                path.lineTo(wf * 0.52f, hf * 0.63f)
                path.lineTo(wf * 0.78f, hf * 0.56f)
                path.lineTo(wf, hf * 0.65f)
                path.lineTo(wf, hf * 0.75f)
                path.lineTo(0f, hf * 0.75f)
                path.close()
                canvas.drawPath(path, fillPaint)

                // Upright glowing silver sword
                fillPaint.color = Color.argb(alpha, 226, 232, 240)
                canvas.drawRect(cx - 8f, stageY - 76f, cx + 8f, stageY + 40f, fillPaint)
                fillPaint.color = argbMul(AMBER_GOLD, 0.96f, alpha)
                rectF.set(cx - 32f, stageY + 34f, cx + 32f, stageY + 46f)
                canvas.drawRoundRect(rectF, 5f, 5f, fillPaint)

                // Left Golden Sun ("দিনে") & Right Crescent Moon ("রাতে")
                val sunAlpha = ((1f - (progress - 0.55f).coerceAtLeast(0f) * 1.4f) * alpha).toInt().coerceIn(80, 255)
                fillPaint.color = Color.argb(sunAlpha, 253, 224, 71)
                canvas.drawCircle(wf * 0.22f, stageY - 34f, minDim * 0.068f, fillPaint)
                drawFactPill(canvas, "দিনে", wf * 0.22f, stageY + 46f, minDim * 0.026f, AMBER_GOLD, alpha, bengaliFace)

                if (progress > 0.35f) {
                    fillPaint.color = Color.argb(alpha, 254, 240, 138)
                    canvas.drawCircle(wf * 0.78f, stageY - 34f, minDim * 0.064f, fillPaint)
                    fillPaint.color = Color.argb(alpha, 5, 10, 20)
                    canvas.drawCircle(wf * 0.805f, stageY - 40f, minDim * 0.056f, fillPaint)
                    drawFactPill(canvas, "রাতে", wf * 0.78f, stageY + 46f, minDim * 0.026f, CYAN_NEON, alpha, bengaliFace)
                }
            }
            else -> {
                // Flowing golden sand hourglass centered below quote
                val hgH = minDim * 0.22f
                val hgW = hgH * 0.65f
                strokePaint.color = argbMul(AMBER_GOLD, 0.95f, alpha)
                strokePaint.strokeWidth = 4.5f
                canvas.drawLine(cx - hgW * 0.6f, stageY - hgH * 0.5f, cx + hgW * 0.6f, stageY - hgH * 0.5f, strokePaint)
                canvas.drawLine(cx - hgW * 0.6f, stageY + hgH * 0.5f, cx + hgW * 0.6f, stageY + hgH * 0.5f, strokePaint)
                path.reset()
                path.moveTo(cx - hgW * 0.5f, stageY - hgH * 0.5f)
                path.lineTo(cx + hgW * 0.5f, stageY - hgH * 0.5f)
                path.lineTo(cx, stageY)
                path.lineTo(cx + hgW * 0.5f, stageY + hgH * 0.5f)
                path.lineTo(cx - hgW * 0.5f, stageY + hgH * 0.5f)
                path.lineTo(cx, stageY)
                path.close()
                canvas.drawPath(path, strokePaint)
                fillPaint.color = argbMul(AMBER_GOLD, 0.88f, alpha)
                val fillFrac = 0.25f + 0.65f * progress
                path.reset()
                path.moveTo(cx - hgW * 0.42f * fillFrac, stageY + hgH * 0.48f)
                path.lineTo(cx + hgW * 0.42f * fillFrac, stageY + hgH * 0.48f)
                path.lineTo(cx, stageY + hgH * (0.48f - 0.42f * fillFrac))
                path.close()
                canvas.drawPath(path, fillPaint)
            }
        }
    }

    fun drawSmallVsGiantOperations(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(
            canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace,
            glowColor = if (spec.subVariant == "HILL_OPERATION") Color.rgb(16, 36, 40) else Color.rgb(52, 12, 18)
        )

        when (spec.subVariant) {
            "HILL_OPERATION" -> {
                // Misty mountain layers
                fillPaint.color = Color.argb(alpha, 16, 28, 32)
                path.reset()
                path.moveTo(0f, hf * 0.56f)
                path.lineTo(wf * 0.28f, hf * 0.44f)
                path.lineTo(wf * 0.58f, hf * 0.52f)
                path.lineTo(wf * 0.86f, hf * 0.42f)
                path.lineTo(wf, hf * 0.50f)
                path.lineTo(wf, hf * 0.74f)
                path.lineTo(0f, hf * 0.74f)
                path.close()
                canvas.drawPath(path, fillPaint)

                // Hovering green helicopter (top-left) + surveillance drone (top-right)
                val heliX = wf * (0.24f + 0.10f * easeOutCubic(progress))
                val heliY = hf * 0.34f + sin(localMs / 180f) * 5f
                fillPaint.color = Color.argb(alpha, 101, 134, 72)
                canvas.drawOval(heliX - 38f, heliY - 16f, heliX + 36f, heliY + 16f, fillPaint)
                strokePaint.color = Color.argb(alpha, 203, 213, 225)
                strokePaint.strokeWidth = 3f
                val rotorSpan = 48f * (0.4f + 0.6f * kotlin.math.abs(sin(localMs / 35f)))
                canvas.drawLine(heliX - rotorSpan, heliY - 22f, heliX + rotorSpan, heliY - 22f, strokePaint)
                canvas.drawLine(heliX - 38f, heliY, heliX - 66f, heliY - 6f, strokePaint)

                val droneX = wf * (0.78f - 0.08f * easeOutCubic(progress))
                val droneY = hf * 0.35f + cos(localMs / 210f) * 4f
                fillPaint.color = Color.argb(alpha, 148, 163, 184)
                rectF.set(droneX - 24f, droneY - 8f, droneX + 24f, droneY + 8f)
                canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
                strokePaint.color = argbMul(CYAN_NEON, 0.85f, alpha)
                strokePaint.strokeWidth = 2.5f
                canvas.drawLine(droneX - 42f, droneY - 10f, droneX + 42f, droneY - 10f, strokePaint)

                // Left: 4 uniformed soldiers advancing -> Right: 3 masked militants fading/retreating
                val advance = easeOutCubic(progress) * wf * 0.08f
                for (i in 0..3) {
                    drawMinimalCharacter(
                        canvas, wf * 0.08f + i * wf * 0.082f + advance, hf * 0.68f, minDim * 0.21f,
                        Color.rgb(77, 107, 62), alpha, holdingRifle = (i == 3)
                    )
                }
                val retreatAlpha = ((1f - (progress - 0.55f).coerceAtLeast(0f) * 1.4f) * alpha).toInt().coerceIn(55, 255)
                for (i in 0..2) {
                    drawMinimalCharacter(
                        canvas, wf * 0.72f + i * wf * 0.085f + advance * 0.5f, hf * 0.68f, minDim * 0.20f,
                        Color.rgb(30, 30, 36), retreatAlpha, isMaskedMilitant = true
                    )
                }
                drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.23f, minDim * 0.032f, MINT_NEON, alpha, bengaliFace)
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.72f, minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace)
            }
            "QUESTION_MARKS" -> {
                // Lone citizen center surrounded by floating animated "?" marks + white speech prompt
                val cx = wf * 0.50f
                drawMinimalCharacter(canvas, cx, hf * 0.63f, minDim * 0.24f, Color.rgb(16, 185, 129), alpha)
                val qCoords = listOf(
                    0.22f to 0.42f, 0.32f to 0.54f, 0.76f to 0.40f, 0.68f to 0.55f, 0.28f to 0.34f, 0.72f to 0.33f
                )
                qCoords.forEachIndexed { idx, (qx, qy) ->
                    val bob = sin(localMs / 320f + idx) * 7f
                    textPaint.typeface = bengaliFace
                    textPaint.textSize = minDim * (0.048f + (idx % 3) * 0.015f)
                    textPaint.color = if (idx % 2 == 0) argbMul(CRIMSON_ALERT, 0.78f, alpha) else Color.argb((alpha * 0.45f).toInt(), 148, 163, 184)
                    canvas.drawText("?", wf * qx, hf * qy + bob, textPaint)
                }
                drawFactPill(canvas, spec.pillPrimary, cx, hf * 0.30f, minDim * 0.036f, TEXT_WHITE, alpha, bengaliFace, fillColor = Color.WHITE, textColor = Color.rgb(15, 23, 42))
            }
            else -> {
                // DAVID_GIANT: Small brave green-shirt citizen facing towering shadowed giant in crimson aura
                val groundY = hf * 0.65f
                strokePaint.color = Color.argb((alpha * 0.28f).toInt(), 148, 163, 184)
                strokePaint.strokeWidth = 2f
                canvas.drawLine(wf * 0.08f, groundY, wf * 0.92f, groundY, strokePaint)

                // Giant crimson halo behind right figure
                val gx = wf * 0.72f
                fillPaint.shader = RadialGradient(
                    gx, groundY - minDim * 0.28f, minDim * 0.32f,
                    intArrayOf(Color.argb((alpha * 0.42f).toInt(), 220, 38, 38), Color.argb(0, 5, 10, 20)),
                    null,
                    Shader.TileMode.CLAMP
                )
                canvas.drawCircle(gx, groundY - minDim * 0.28f, minDim * 0.32f, fillPaint)
                fillPaint.shader = null

                // Towering shadowed giant + small upright citizen
                drawMinimalCharacter(canvas, gx, groundY, minDim * 0.56f, Color.rgb(24, 29, 44), alpha)
                drawMinimalCharacter(canvas, wf * 0.24f, groundY, minDim * 0.20f, Color.rgb(16, 185, 129), alpha)

                drawFactPill(canvas, spec.pillPrimary, wf * 0.36f, hf * 0.44f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.71f, minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace)
            }
        }
    }
}
