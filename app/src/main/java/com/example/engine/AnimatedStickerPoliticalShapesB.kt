package com.example.engine

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Second 8 zero-allocation flat-vector animated 2D graphics for the "নিউজ রাজনীতি"
 * (News Politics 2D) editorial explainer style:
 *   9. POL_CALENDAR_DATE_SUNRISE
 *  10. POL_MEMORIAL_TRIBUTE_CANDLES
 *  11. POL_WATCHING_EYES_DOME
 *  12. POL_HISTORY_3CARDS_STAMP
 *  13. POL_TIGER_ROAR_VICTORY
 *  14. POL_FACTORY_RIBBON_LAUNCH
 *  15. POL_BORDER_GATE_BLOCKED
 *  16. POL_ROAD_BARRIER_STEPS
 */
internal object AnimatedStickerPoliticalShapesB {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
    }
    private val rect = RectF()
    private val path = Path()

    fun drawCalendarDateSunrise(canvas: Canvas, r: Float, t: Float, label: String) {
        // Rising golden sun with rotating rays
        val sunCy = r * 0.34f
        fill.color = 0x55FDE047
        canvas.drawCircle(0f, sunCy, r * 0.56f, fill)
        stroke.color = 0xFFFACC15.toInt()
        stroke.strokeWidth = r * 0.032f
        for (i in 0 until 12) {
            val a = (i * PI / 6.0).toFloat() + t * 0.35f
            canvas.drawLine(cos(a) * r * 0.38f, sunCy + sin(a) * r * 0.38f, cos(a) * r * 0.72f, sunCy + sin(a) * r * 0.72f, stroke)
        }
        fill.color = 0xFFFDE047.toInt()
        canvas.drawCircle(0f, sunCy, r * 0.34f, fill)

        // Rounded calendar card
        val pop = 0.95f + 0.05f * sin(t * 3.6f)
        canvas.save()
        canvas.translate(0f, -r * 0.14f)
        canvas.scale(pop, pop)
        rect.set(-r * 0.44f, -r * 0.46f, r * 0.44f, r * 0.38f)
        fill.color = 0x220F172A
        canvas.drawRoundRect(rect.left, rect.top + 6f, rect.right, rect.bottom + 6f, r * 0.09f, r * 0.09f, fill)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRoundRect(rect, r * 0.09f, r * 0.09f, fill)
        fill.color = 0xFFE11D48.toInt()
        path.reset()
        path.addRoundRect(
            -r * 0.44f, -r * 0.46f, r * 0.44f, -r * 0.16f,
            floatArrayOf(r * 0.09f, r * 0.09f, r * 0.09f, r * 0.09f, 0f, 0f, 0f, 0f),
            Path.Direction.CW
        )
        canvas.drawPath(path, fill)
        text.color = 0xFFFFFFFF.toInt()
        text.textSize = r * 0.14f
        canvas.drawText(label.ifBlank { "আগস্ট" }.take(12), 0f, -r * 0.26f, text)

        // Extract digits for hero day number
        val digits = label.filter { it in '0'..'9' || it in '০'..'৯' }.take(4).ifBlank { "৫" }
        text.color = 0xFFDC2626.toInt()
        text.textSize = if (digits.length <= 2) r * 0.42f else r * 0.24f
        canvas.drawText(digits, 0f, r * 0.24f, text)
        canvas.restore()

        AnimatedStickerPoliticalShapesA.drawCrowdRow(canvas, 0f, r * 0.72f, r * 2.0f, t)
    }

    fun drawMemorialTributeCandles(canvas: Canvas, r: Float, t: Float, label: String) {
        // Vertical portrait frame with corner black mourning sash
        rect.set(-r * 0.44f, -r * 0.72f, r * 0.44f, r * 0.26f)
        fill.color = 0x200F172A
        canvas.drawRoundRect(rect.left, rect.top + 6f, rect.right, rect.bottom + 6f, r * 0.07f, r * 0.07f, fill)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        stroke.color = 0xFF1E293B.toInt()
        stroke.strokeWidth = r * 0.025f
        canvas.drawRoundRect(rect, r * 0.07f, r * 0.07f, stroke)

        // Black diagonal mourning ribbon at top-left
        fill.color = 0xFF0F172A.toInt()
        path.reset()
        path.moveTo(-r * 0.44f, -r * 0.42f)
        path.lineTo(-r * 0.14f, -r * 0.72f)
        path.lineTo(-r * 0.02f, -r * 0.72f)
        path.lineTo(-r * 0.44f, -r * 0.30f)
        path.close()
        canvas.drawPath(path, fill)

        // Circular warm tribute silhouette
        fill.color = 0xFFFEF3C7.toInt()
        canvas.drawCircle(0f, -r * 0.30f, r * 0.25f, fill)
        stroke.color = 0xFFD97706.toInt()
        stroke.strokeWidth = r * 0.024f
        canvas.drawCircle(0f, -r * 0.30f, r * 0.25f, stroke)
        fill.color = 0xFFF3C6A5.toInt()
        canvas.drawCircle(0f, -r * 0.35f, r * 0.11f, fill)
        fill.color = 0xFF475569.toInt()
        canvas.drawArc(-r * 0.17f, -r * 0.24f, r * 0.17f, r * 0.02f, 180f, 180f, true, fill)

        text.color = 0xFF0F172A.toInt()
        text.textSize = r * 0.115f
        canvas.drawText(label.ifBlank { "শ্রদ্ধাঞ্জলি" }.take(15), 0f, r * 0.12f, text)

        // 5 glowing flickering candles underneath
        for (i in 0 until 5) {
            val cx = -r * 0.68f + i * r * 0.34f
            fill.color = 0xFFFBBF24.toInt()
            canvas.drawRoundRect(cx - r * 0.06f, r * 0.46f, cx + r * 0.06f, r * 0.74f, 5f, 5f, fill)
            val flick = sin(t * 9f + i * 1.3f) * r * 0.018f
            fill.color = 0x55FDE047
            canvas.drawCircle(cx + flick, r * 0.39f, r * 0.09f, fill)
            fill.color = 0xFFF97316.toInt()
            canvas.drawOval(cx - r * 0.042f + flick, r * 0.31f, cx + r * 0.042f + flick, r * 0.45f, fill)
            fill.color = 0xFFFEF08A.toInt()
            canvas.drawOval(cx - r * 0.022f + flick, r * 0.35f, cx + r * 0.022f + flick, r * 0.44f, fill)
        }
    }

    fun drawWatchingEyesDome(canvas: Canvas, r: Float, t: Float, label: String) {
        // Giant expressive glaring eyes above
        val pupilShift = sin(t * 2.4f) * r * 0.06f
        for (side in intArrayOf(-1, 1)) {
            val ex = side * r * 0.34f
            val ey = -r * 0.42f
            fill.color = 0xFFFFFFFF.toInt()
            canvas.drawOval(ex - r * 0.25f, ey - r * 0.18f, ex + r * 0.25f, ey + r * 0.18f, fill)
            stroke.color = 0xFF1E293B.toInt()
            stroke.strokeWidth = r * 0.028f
            canvas.drawOval(ex - r * 0.25f, ey - r * 0.18f, ex + r * 0.25f, ey + r * 0.18f, stroke)
            fill.color = 0xFFDC2626.toInt()
            canvas.drawCircle(ex + pupilShift, ey + r * 0.02f, r * 0.105f, fill)
            fill.color = 0xFF0F172A.toInt()
            canvas.drawCircle(ex + pupilShift, ey + r * 0.02f, r * 0.055f, fill)
            // Furrowed angry eyebrow
            stroke.color = 0xFF0F172A.toInt()
            stroke.strokeWidth = r * 0.045f
            canvas.drawLine(ex - side * r * 0.26f, ey - r * 0.10f, ex + side * r * 0.28f, ey - r * 0.26f, stroke)
        }

        // Translucent glowing protective teal shield dome over homeland house
        val domeAlpha = (0x34 + (0x18 * abs(sin(t * 3.5f))).toInt()) shl 24
        fill.color = domeAlpha or 0x0014B8A6
        rect.set(-r * 0.64f, -r * 0.06f, r * 0.64f, r * 1.18f)
        canvas.drawArc(rect, 180f, 180f, true, fill)
        stroke.color = 0xFF0D9488.toInt()
        stroke.strokeWidth = r * 0.036f
        canvas.drawArc(rect, 180f, 180f, false, stroke)

        // Cozy red-roofed homeland house
        fill.color = 0xFFFEF3C7.toInt()
        canvas.drawRect(-r * 0.28f, r * 0.26f, r * 0.28f, r * 0.60f, fill)
        fill.color = 0xFFDC2626.toInt()
        path.reset()
        path.moveTo(-r * 0.36f, r * 0.26f)
        path.lineTo(0f, r * 0.02f)
        path.lineTo(r * 0.36f, r * 0.26f)
        path.close()
        canvas.drawPath(path, fill)
        fill.color = 0xFF15803D.toInt()
        canvas.drawRect(-r * 0.07f, r * 0.40f, r * 0.07f, r * 0.60f, fill)
        fill.color = 0xFF38BDF8.toInt()
        canvas.drawRect(-r * 0.22f, r * 0.35f, -r * 0.12f, r * 0.45f, fill)
        canvas.drawRect(r * 0.12f, r * 0.35f, r * 0.22f, r * 0.45f, fill)

        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, 0f, -r * 0.06f, label.ifBlank { "সুরক্ষা বলয়" }, r * 0.115f, 0xFFFFFFFF.toInt(), 0xFFDC2626.toInt(), 0xFF991B1B.toInt())
    }

    fun drawHistory3CardsStamp(canvas: Canvas, r: Float, t: Float, label: String) {
        val titles = arrayOf("অঞ্চল ১", "অঞ্চল ২", "অঞ্চল ৩")
        val cardW = r * 0.56f
        val cardH = r * 0.78f
        val phase = (t * 0.9f) % 3.6f
        for (i in 0 until 3) {
            val cx = -r * 0.64f + i * r * 0.64f
            rect.set(cx - cardW * 0.5f, -cardH * 0.46f, cx + cardW * 0.5f, cardH * 0.54f)
            fill.color = 0xFFFFFFFF.toInt()
            canvas.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
            stroke.color = 0xFF334155.toInt()
            stroke.strokeWidth = r * 0.022f
            canvas.drawRoundRect(rect, r * 0.06f, r * 0.06f, stroke)

            // Icon graphic per card (mountain, palace, valley)
            when (i) {
                0, 2 -> {
                    fill.color = if (i == 0) 0xFF93C5FD.toInt() else 0xFFA5F3FC.toInt()
                    path.reset()
                    path.moveTo(cx - cardW * 0.38f, r * 0.08f)
                    path.lineTo(cx - cardW * 0.10f, -r * 0.24f)
                    path.lineTo(cx + cardW * 0.14f, r * 0.08f)
                    path.close()
                    canvas.drawPath(path, fill)
                    path.reset()
                    path.moveTo(cx - cardW * 0.04f, r * 0.08f)
                    path.lineTo(cx + cardW * 0.20f, -r * 0.18f)
                    path.lineTo(cx + cardW * 0.38f, r * 0.08f)
                    path.close()
                    canvas.drawPath(path, fill)
                }
                else -> {
                    fill.color = 0xFFFDE68A.toInt()
                    canvas.drawRect(cx - cardW * 0.28f, -r * 0.14f, cx + cardW * 0.28f, r * 0.08f, fill)
                    fill.color = 0xFFD97706.toInt()
                    path.reset()
                    path.moveTo(cx - cardW * 0.34f, -r * 0.14f)
                    path.lineTo(cx, -r * 0.30f)
                    path.lineTo(cx + cardW * 0.34f, -r * 0.14f)
                    path.close()
                    canvas.drawPath(path, fill)
                }
            }

            text.color = 0xFF1E293B.toInt()
            text.textSize = r * 0.10f
            canvas.drawText(titles[i], cx, r * 0.30f, text)

            // Sequential red stamp slam
            if (phase >= i * 0.85f) {
                canvas.save()
                canvas.translate(cx, -r * 0.04f)
                canvas.rotate(-10f)
                stroke.color = 0xFFDC2626.toInt()
                stroke.strokeWidth = r * 0.026f
                fill.color = 0x22DC2626
                canvas.drawRect(-cardW * 0.38f, -r * 0.11f, cardW * 0.38f, r * 0.11f, fill)
                canvas.drawRect(-cardW * 0.38f, -r * 0.11f, cardW * 0.38f, r * 0.11f, stroke)
                text.color = 0xFFDC2626.toInt()
                text.textSize = r * 0.105f
                canvas.drawText("সতর্কতা", 0f, r * 0.035f, text)
                canvas.restore()
            }
        }
        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, 0f, -r * 0.64f, label.ifBlank { "ইতিহাসের শিক্ষা" }, r * 0.12f, 0xFFFEF2F2.toInt(), 0xFFDC2626.toInt(), 0xFF991B1B.toInt())
    }

    fun drawTigerRoarVictory(canvas: Canvas, r: Float, t: Float, label: String) {
        val bounce = abs(sin(t * 5.2f)) * r * 0.045f
        val tx = -r * 0.24f
        val ty = r * 0.18f - bounce
        // Curved tail
        stroke.color = 0xFFEA580C.toInt()
        stroke.strokeWidth = r * 0.06f
        path.reset()
        path.moveTo(tx - r * 0.40f, ty - r * 0.06f)
        path.quadTo(tx - r * 0.68f, ty - r * 0.20f, tx - r * 0.56f, ty - r * 0.44f)
        canvas.drawPath(path, stroke)
        // Legs
        fill.color = 0xFFF97316.toInt()
        for (lx in floatArrayOf(-0.32f, -0.14f, 0.12f, 0.28f)) {
            canvas.drawRoundRect(tx + r * lx - r * 0.05f, ty + r * 0.10f, tx + r * lx + r * 0.05f, r * 0.58f, 6f, 6f, fill)
        }
        // Body
        rect.set(tx - r * 0.42f, ty - r * 0.22f, tx + r * 0.38f, ty + r * 0.20f)
        canvas.drawRoundRect(rect, r * 0.16f, r * 0.16f, fill)
        // Stripes
        stroke.color = 0xFF1E293B.toInt()
        stroke.strokeWidth = r * 0.028f
        for (sx in floatArrayOf(-0.24f, -0.06f, 0.12f)) {
            canvas.drawLine(tx + r * sx, ty - r * 0.20f, tx + r * sx, ty + r * 0.02f, stroke)
        }
        // Head & muzzle
        val hx = tx + r * 0.44f
        val hy = ty - r * 0.18f
        fill.color = 0xFFF97316.toInt()
        canvas.drawCircle(hx - r * 0.14f, hy - r * 0.18f, r * 0.08f, fill)
        canvas.drawCircle(hx + r * 0.10f, hy - r * 0.18f, r * 0.08f, fill)
        canvas.drawCircle(hx, hy, r * 0.22f, fill)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawOval(hx - r * 0.02f, hy - r * 0.02f, hx + r * 0.22f, hy + r * 0.14f, fill)
        fill.color = 0xFF0F172A.toInt()
        canvas.drawCircle(hx + r * 0.04f, hy - r * 0.08f, r * 0.032f, fill)

        // Pulsing roar shockwave arc
        val wave = 0.85f + 0.22f * abs(sin(t * 7f))
        fill.color = 0xFFDC2626.toInt()
        path.reset()
        path.moveTo(hx + r * 0.18f, hy + r * 0.04f)
        path.lineTo(hx + r * 0.42f * wave, hy - r * 0.10f)
        path.lineTo(hx + r * 0.42f * wave, hy + r * 0.18f)
        path.close()
        canvas.drawPath(path, fill)
        stroke.color = 0xFFEF4444.toInt()
        stroke.strokeWidth = r * 0.026f
        canvas.drawArc(hx + r * 0.22f, hy - r * 0.22f, hx + r * 0.68f, hy + r * 0.28f, -38f, 76f, false, stroke)
        canvas.drawArc(hx + r * 0.34f, hy - r * 0.32f, hx + r * 0.86f, hy + r * 0.38f, -38f, 76f, false, stroke)

        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, 0f, -r * 0.64f, label.ifBlank { "বাংলার বাঘ" }, r * 0.125f, 0xFFFFF7ED.toInt(), 0xFFEA580C.toInt(), 0xFF9A3412.toInt())
    }

    fun drawFactoryRibbonLaunch(canvas: Canvas, r: Float, t: Float, label: String) {
        // Leader cutting ribbon on left
        AnimatedStickerPoliticalShapesA.drawFlatPerson(canvas, -r * 0.66f, r * 0.62f, r * 0.96f, 0xFFF1F5F9.toInt(), capColor = 0xFF1E293B.toInt(), pointRight = true)

        // Sawtooth-roof modern factory on right
        fill.color = 0xFFDBEAFE.toInt()
        path.reset()
        path.moveTo(-r * 0.02f, r * 0.62f)
        path.lineTo(-r * 0.02f, -r * 0.16f)
        path.lineTo(r * 0.28f, -r * 0.38f)
        path.lineTo(r * 0.28f, -r * 0.16f)
        path.lineTo(r * 0.58f, -r * 0.38f)
        path.lineTo(r * 0.58f, -r * 0.16f)
        path.lineTo(r * 0.86f, -r * 0.38f)
        path.lineTo(r * 0.86f, r * 0.62f)
        path.close()
        canvas.drawPath(path, fill)
        stroke.color = 0xFF334155.toInt()
        stroke.strokeWidth = r * 0.024f
        canvas.drawPath(path, stroke)

        // Glowing golden windows & teal gate
        fill.color = 0xFFFDE68A.toInt()
        for (i in 0..2) {
            val wx = r * 0.08f + i * r * 0.25f
            canvas.drawRect(wx, -r * 0.06f, wx + r * 0.16f, r * 0.12f, fill)
            canvas.drawRect(wx, -r * 0.06f, wx + r * 0.16f, r * 0.12f, stroke)
        }
        fill.color = 0xFF0F766E.toInt()
        canvas.drawRect(r * 0.30f, r * 0.30f, r * 0.56f, r * 0.62f, fill)

        // Animated cutting red inauguration ribbon + hovering prototype drone
        val cutGap = abs(sin(t * 2.8f)) * r * 0.12f
        stroke.color = 0xFFDC2626.toInt()
        stroke.strokeWidth = r * 0.034f
        canvas.drawLine(-r * 0.44f, r * 0.18f, -r * 0.24f - cutGap * 0.4f, r * 0.18f + cutGap, stroke)
        canvas.drawLine(-r * 0.02f, r * 0.18f, -r * 0.22f + cutGap * 0.4f, r * 0.18f + cutGap, stroke)
        val droneY = r * 0.24f - sin(t * 5f) * r * 0.04f
        fill.color = 0xFF334155.toInt()
        canvas.drawRoundRect(-r * 0.36f, droneY, -r * 0.12f, droneY + r * 0.06f, 4f, 4f, fill)

        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, 0f, -r * 0.64f, label.ifBlank { "কারখানা উদ্বোধন" }, r * 0.12f, 0xFFECFDF5.toInt(), 0xFF15803D.toInt(), 0xFF14532D.toInt())
    }

    fun drawBorderGateBlocked(canvas: Canvas, r: Float, t: Float, label: String) {
        val pulse = 0.90f + 0.10f * abs(sin(t * 4.5f))
        for (side in intArrayOf(-1, 1)) {
            val gx = side * r * 0.56f
            // Metal fence bars
            stroke.color = 0xFF64748B.toInt()
            stroke.strokeWidth = r * 0.026f
            canvas.drawRect(gx - r * 0.28f, -r * 0.02f, gx + r * 0.28f, r * 0.58f, stroke)
            for (b in -1..1) {
                canvas.drawLine(gx + b * r * 0.14f, -r * 0.02f, gx + b * r * 0.14f, r * 0.58f, stroke)
            }
            // Overhead sign
            AnimatedStickerPoliticalShapesA.drawPillTag(
                canvas, gx, -r * 0.30f,
                if (side < 0) "সীমান্ত ক" else "সীমান্ত খ",
                r * 0.10f, 0xFFFFFFFF.toInt(),
                if (side < 0) 0xFFDC2626.toInt() else 0xFFD97706.toInt(),
                0xFF1E293B.toInt()
            )
            // Pulsing cross over gate
            canvas.save()
            canvas.translate(gx, r * 0.24f)
            canvas.scale(pulse, pulse)
            stroke.color = 0xFFDC2626.toInt()
            stroke.strokeWidth = r * 0.048f
            canvas.drawLine(-r * 0.16f, -r * 0.16f, r * 0.16f, r * 0.16f, stroke)
            canvas.drawLine(r * 0.16f, -r * 0.16f, -r * 0.16f, r * 0.16f, stroke)
            canvas.restore()
        }
        // Resolute standing figure in center
        AnimatedStickerPoliticalShapesA.drawFlatPerson(canvas, 0f, r * 0.66f, r * 0.94f, 0xFF0F766E.toInt())
        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, 0f, -r * 0.66f, label.ifBlank { "সীমান্ত বন্ধ" }, r * 0.12f, 0xFFFFFFFF.toInt(), 0xFF475569.toInt(), 0xFF0F172A.toInt())
    }

    fun drawRoadBarrierSteps(canvas: Canvas, r: Float, t: Float, label: String) {
        // Perspective grey road
        fill.color = 0xFF64748B.toInt()
        path.reset()
        path.moveTo(-r * 0.20f, -r * 0.42f)
        path.lineTo(r * 0.20f, -r * 0.42f)
        path.lineTo(r * 0.44f, r * 0.64f)
        path.lineTo(-r * 0.44f, r * 0.64f)
        path.close()
        canvas.drawPath(path, fill)
        // Red-white striped boom barrier
        val shake = sin(t * 5.2f) * r * 0.015f
        rect.set(-r * 0.50f, r * 0.06f + shake, r * 0.50f, r * 0.22f + shake)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRoundRect(rect, 6f, 6f, fill)
        fill.color = 0xFFDC2626.toInt()
        for (i in 0..4) {
            val sx = -r * 0.46f + i * r * 0.20f
            canvas.drawRect(sx, r * 0.06f + shake, sx + r * 0.10f, r * 0.22f + shake, fill)
        }
        stroke.color = 0xFF1E293B.toInt()
        stroke.strokeWidth = r * 0.022f
        canvas.drawRoundRect(rect, 6f, 6f, stroke)

        // Flanking civilian and uniformed soldier
        AnimatedStickerPoliticalShapesA.drawFlatPerson(canvas, -r * 0.68f, r * 0.64f, r * 0.84f, 0xFFEAB308.toInt())
        AnimatedStickerPoliticalShapesA.drawFlatPerson(canvas, r * 0.68f, r * 0.64f, r * 0.84f, 0xFF15803D.toInt(), capColor = 0xFF14532D.toInt())

        // Sleek 2-step badge chips floating above
        val s1 = "১  প্রস্তুতি"
        val s2 = "২  ঐক্য"
        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, -r * 0.40f, -r * 0.34f, s1, r * 0.10f, 0xFFFFFFFF.toInt(), 0xFF15803D.toInt(), 0xFF14532D.toInt())
        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, r * 0.40f, -r * 0.34f, s2, r * 0.10f, 0xFFFFFFFF.toInt(), 0xFF0D9488.toInt(), 0xFF115E59.toInt())
        AnimatedStickerPoliticalShapesA.drawPillTag(canvas, 0f, -r * 0.68f, label.ifBlank { "করণীয় ধাপ" }, r * 0.12f, 0xFFFEF2F2.toInt(), 0xFFDC2626.toInt(), 0xFF991B1B.toInt())
    }
}
