package com.example.engine

import android.graphics.Canvas
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * First 8 zero-allocation flat-vector animated 2D graphics for the "নিউজ রাজনীতি"
 * (News Politics 2D) editorial explainer style:
 *  1. POL_RALLY_PODIUM_CROWD
 *  2. POL_MAP_SOVEREIGNTY_BLOCK
 *  3. POL_SIGNPOST_TARGET_CUT
 *  4. POL_DIPLOMACY_PLANE_SHIP
 *  5. POL_BORDER_DRONE_FACEOFF
 *  6. POL_ELECTION_FACTION_STANDOFF
 *  7. POL_TWO_PATH_V_FORK
 *  8. POL_UNITY_LINEUP_BANNER
 */
internal object AnimatedStickerPoliticalShapesA {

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
    private val dashEffect = DashPathEffect(floatArrayOf(10f, 7f), 0f)

    internal fun drawFlatPerson(
        canvas: Canvas,
        cx: Float,
        feetY: Float,
        h: Float,
        coatColor: Int,
        pantsColor: Int = 0xFF334155.toInt(),
        skinColor: Int = 0xFFF2C6A0.toInt(),
        hairColor: Int = 0xFF1E293B.toInt(),
        glasses: Boolean = false,
        capColor: Int? = null,
        raiseRightArm: Boolean = false,
        pointRight: Boolean = false
    ) {
        val headR = h * 0.145f
        val torsoH = h * 0.36f
        val torsoW = h * 0.25f
        val legH = h * 0.35f
        val legW = h * 0.085f
        val hipY = feetY - legH
        val shoulderY = hipY - torsoH
        val headCy = shoulderY - headR * 1.12f

        // Legs & shoes
        fill.color = pantsColor
        rect.set(cx - legW * 1.18f, hipY, cx - legW * 0.12f, feetY - h * 0.03f)
        canvas.drawRoundRect(rect, legW * 0.35f, legW * 0.35f, fill)
        rect.set(cx + legW * 0.12f, hipY, cx + legW * 1.18f, feetY - h * 0.03f)
        canvas.drawRoundRect(rect, legW * 0.35f, legW * 0.35f, fill)
        fill.color = 0xFF0F172A.toInt()
        canvas.drawRoundRect(cx - legW * 1.35f, feetY - h * 0.045f, cx - legW * 0.05f, feetY, 4f, 4f, fill)
        canvas.drawRoundRect(cx + legW * 0.05f, feetY - h * 0.045f, cx + legW * 1.35f, feetY, 4f, 4f, fill)

        // Arms
        stroke.color = coatColor
        stroke.strokeWidth = h * 0.075f
        canvas.drawLine(cx - torsoW * 0.52f, shoulderY + h * 0.04f, cx - torsoW * 0.78f, hipY + h * 0.02f, stroke)
        when {
            raiseRightArm -> canvas.drawLine(cx + torsoW * 0.52f, shoulderY + h * 0.04f, cx + torsoW * 0.88f, headCy - headR * 0.65f, stroke)
            pointRight -> canvas.drawLine(cx + torsoW * 0.52f, shoulderY + h * 0.06f, cx + torsoW * 1.38f, shoulderY - h * 0.04f, stroke)
            else -> canvas.drawLine(cx + torsoW * 0.52f, shoulderY + h * 0.04f, cx + torsoW * 0.78f, hipY + h * 0.02f, stroke)
        }

        // Coat / tunic
        fill.color = coatColor
        rect.set(cx - torsoW * 0.54f, shoulderY, cx + torsoW * 0.54f, hipY + h * 0.03f)
        canvas.drawRoundRect(rect, torsoW * 0.24f, torsoW * 0.24f, fill)
        // Center placket / tie highlight
        fill.color = 0x33FFFFFF
        canvas.drawRect(cx - torsoW * 0.07f, shoulderY + h * 0.02f, cx + torsoW * 0.07f, hipY, fill)

        // Head
        fill.color = skinColor
        canvas.drawCircle(cx, headCy, headR, fill)
        // Hair arc or uniform cap
        if (capColor != null) {
            fill.color = capColor
            rect.set(cx - headR * 1.12f, headCy - headR * 1.2f, cx + headR * 1.12f, headCy - headR * 0.18f)
            canvas.drawArc(rect, 180f, 180f, true, fill)
            canvas.drawRoundRect(cx - headR * 1.25f, headCy - headR * 0.36f, cx + headR * 1.25f, headCy - headR * 0.14f, 4f, 4f, fill)
        } else {
            fill.color = hairColor
            rect.set(cx - headR * 1.02f, headCy - headR * 1.04f, cx + headR * 1.02f, headCy - headR * 0.08f)
            canvas.drawArc(rect, 185f, 170f, true, fill)
        }
        // Eyes
        fill.color = 0xFF0F172A.toInt()
        val eyeR = headR * 0.13f
        canvas.drawCircle(cx - headR * 0.34f, headCy + headR * 0.04f, eyeR, fill)
        canvas.drawCircle(cx + headR * 0.34f, headCy + headR * 0.04f, eyeR, fill)
        if (glasses) {
            stroke.color = 0xFF0F172A.toInt()
            stroke.strokeWidth = maxOf(1.4f, headR * 0.12f)
            canvas.drawCircle(cx - headR * 0.34f, headCy + headR * 0.04f, headR * 0.28f, stroke)
            canvas.drawCircle(cx + headR * 0.34f, headCy + headR * 0.04f, headR * 0.28f, stroke)
            canvas.drawLine(cx - headR * 0.06f, headCy + headR * 0.04f, cx + headR * 0.06f, headCy + headR * 0.04f, stroke)
        }
        // Small mouth
        fill.color = 0xFF7F1D1D.toInt()
        canvas.drawOval(cx - headR * 0.18f, headCy + headR * 0.42f, cx + headR * 0.18f, headCy + headR * 0.58f, fill)
    }

    internal fun drawGreenFlag(canvas: Canvas, poleX: Float, poleBotY: Float, poleTopY: Float, flagW: Float, flagH: Float, t: Float, greenColor: Int = 0xFF0F8A4B.toInt(), dotColor: Int = 0xFFDC2626.toInt()) {
        stroke.color = 0xFF475569.toInt()
        stroke.strokeWidth = maxOf(2f, flagH * 0.09f)
        canvas.drawLine(poleX, poleBotY, poleX, poleTopY, stroke)
        val wave = sin(t * 5.2f) * flagH * 0.08f
        path.reset()
        path.moveTo(poleX, poleTopY)
        path.quadTo(poleX + flagW * 0.5f, poleTopY + wave, poleX + flagW, poleTopY - wave * 0.6f)
        path.lineTo(poleX + flagW, poleTopY + flagH - wave * 0.6f)
        path.quadTo(poleX + flagW * 0.5f, poleTopY + flagH + wave, poleX, poleTopY + flagH)
        path.close()
        fill.color = greenColor
        canvas.drawPath(path, fill)
        fill.color = dotColor
        canvas.drawCircle(poleX + flagW * 0.46f, poleTopY + flagH * 0.5f + wave * 0.3f, flagH * 0.27f, fill)
    }

    internal fun drawStylizedMap(canvas: Canvas, cx: Float, cy: Float, r: Float, fillColor: Int = 0xFF6EE7B7.toInt(), borderColor: Int = 0xFF0F766E.toInt()) {
        path.reset()
        path.moveTo(cx - r * 0.36f, cy - r * 0.88f)
        path.lineTo(cx + r * 0.05f, cy - r * 0.72f)
        path.lineTo(cx + r * 0.52f, cy - r * 0.54f)
        path.lineTo(cx + r * 0.38f, cy - r * 0.14f)
        path.lineTo(cx + r * 0.58f, cy + r * 0.16f)
        path.lineTo(cx + r * 0.48f, cy + r * 0.86f)
        path.lineTo(cx + r * 0.28f, cy + r * 0.62f)
        path.lineTo(cx + r * 0.18f, cy + r * 0.36f)
        path.lineTo(cx - r * 0.04f, cy + r * 0.52f)
        path.lineTo(cx - r * 0.36f, cy + r * 0.44f)
        path.lineTo(cx - r * 0.48f, cy + r * 0.02f)
        path.lineTo(cx - r * 0.30f, cy - r * 0.30f)
        path.lineTo(cx - r * 0.54f, cy - r * 0.64f)
        path.close()
        fill.color = fillColor
        canvas.drawPath(path, fill)
        stroke.color = borderColor
        stroke.strokeWidth = maxOf(2f, r * 0.045f)
        canvas.drawPath(path, stroke)
        fill.color = 0xFFEF4444.toInt()
        canvas.drawCircle(cx + r * 0.02f, cy - r * 0.04f, r * 0.22f, fill)
    }

    internal fun drawCrowdRow(canvas: Canvas, cx: Float, baseY: Float, totalW: Float, t: Float) {
        val colors = intArrayOf(
            0xFF60A5FA.toInt(), 0xFFA78BFA.toInt(), 0xFF34D399.toInt(),
            0xFFFBBF24.toInt(), 0xFFFB7185.toInt(), 0xFF38BDF8.toInt(),
            0xFF2DD4BF.toInt(), 0xFF818CF8.toInt(), 0xFFF59E0B.toInt()
        )
        val count = 9
        val step = totalW / count
        val startX = cx - totalW * 0.5f + step * 0.5f
        for (i in 0 until count) {
            val px = startX + i * step
            val bob = abs(sin(t * 4.2f + i * 0.7f)) * step * 0.18f
            val py = baseY - bob
            if (i == 1 || i == 4 || i == 7) {
                drawGreenFlag(canvas, px + step * 0.28f, py - step * 0.2f, py - step * 1.32f, step * 0.58f, step * 0.36f, t + i)
            }
            fill.color = colors[i % colors.size]
            rect.set(px - step * 0.42f, py - step * 0.58f, px + step * 0.42f, py + step * 0.34f)
            canvas.drawRoundRect(rect, step * 0.32f, step * 0.32f, fill)
            fill.color = if (i % 2 == 0) 0xFFF3C6A5.toInt() else 0xFFE5B18A.toInt()
            canvas.drawCircle(px, py - step * 0.74f, step * 0.27f, fill)
            fill.color = 0xFF1E293B.toInt()
            canvas.drawArc(px - step * 0.27f, py - step * 1.02f, px + step * 0.27f, py - step * 0.68f, 180f, 180f, true, fill)
        }
    }

    internal fun drawPillTag(canvas: Canvas, cx: Float, cy: Float, label: String, textSize: Float, bgColor: Int, borderColor: Int, txtColor: Int) {
        text.textSize = textSize
        val safe = label.take(18)
        val padX = textSize * 0.9f
        val padY = textSize * 0.52f
        val tw = text.measureText(safe)
        rect.set(cx - tw * 0.5f - padX, cy - padY - textSize * 0.32f, cx + tw * 0.5f + padX, cy + padY)
        fill.color = 0x1A0F172A
        canvas.drawRoundRect(rect.left, rect.top + 3f, rect.right, rect.bottom + 3f, rect.height() * 0.5f, rect.height() * 0.5f, fill)
        fill.color = bgColor
        canvas.drawRoundRect(rect, rect.height() * 0.5f, rect.height() * 0.5f, fill)
        if (borderColor != 0) {
            stroke.color = borderColor
            stroke.strokeWidth = maxOf(1.6f, textSize * 0.11f)
            canvas.drawRoundRect(rect, rect.height() * 0.5f, rect.height() * 0.5f, stroke)
        }
        text.color = txtColor
        canvas.drawText(safe, cx, cy + textSize * 0.14f, text)
    }

    fun drawRallyPodiumCrowd(canvas: Canvas, r: Float, t: Float, label: String) {
        val speakBob = sin(t * 4.5f) * r * 0.025f
        // Speaker raising arm behind lectern
        drawFlatPerson(canvas, -r * 0.34f, r * 0.42f + speakBob, r * 1.02f, 0xFF38BDF8.toInt(), glasses = true, raiseRightArm = true)
        // Wooden podium
        fill.color = 0xFFB0845A.toInt()
        rect.set(-r * 0.56f, -r * 0.04f, -r * 0.12f, r * 0.46f)
        canvas.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        fill.color = 0xFF8C6239.toInt()
        canvas.drawRoundRect(-r * 0.60f, -r * 0.09f, -r * 0.08f, r * 0.01f, r * 0.03f, r * 0.03f, fill)
        // Floating contrast mini cards (chain vs flag)
        val popA = 0.92f + 0.08f * sin(t * 3.4f)
        canvas.save()
        canvas.translate(-r * 0.68f, -r * 0.36f)
        canvas.scale(popA, popA)
        rect.set(-r * 0.24f, -r * 0.18f, r * 0.24f, r * 0.18f)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        stroke.color = 0xFFEF4444.toInt()
        stroke.strokeWidth = r * 0.028f
        canvas.drawCircle(-r * 0.06f, -r * 0.02f, r * 0.055f, stroke)
        canvas.drawCircle(r * 0.06f, -r * 0.02f, r * 0.055f, stroke)
        canvas.restore()

        val popB = 0.92f + 0.08f * sin(t * 3.4f + 1.1f)
        canvas.save()
        canvas.translate(r * 0.24f, -r * 0.40f)
        canvas.scale(popB, popB)
        rect.set(-r * 0.26f, -r * 0.20f, r * 0.26f, r * 0.20f)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        drawGreenFlag(canvas, -r * 0.08f, r * 0.12f, -r * 0.12f, r * 0.20f, r * 0.13f, t)
        canvas.restore()

        // Mini framed speech badge on right
        rect.set(r * 0.42f, -r * 0.32f, r * 0.96f, r * 0.24f)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRoundRect(rect, r * 0.09f, r * 0.09f, fill)
        stroke.color = 0xFF16A34A.toInt()
        stroke.strokeWidth = r * 0.022f
        canvas.drawRoundRect(rect, r * 0.09f, r * 0.09f, stroke)
        drawGreenFlag(canvas, r * 0.56f, r * 0.14f, -r * 0.22f, r * 0.28f, r * 0.18f, t)

        // Waving multi-colored crowd foreground
        drawCrowdRow(canvas, 0f, r * 0.72f, r * 2.02f, t)
        if (label.isNotBlank()) {
            drawPillTag(canvas, 0f, -r * 0.74f, label, r * 0.13f, 0xFFFFFFFF.toInt(), 0xFF16A34A.toInt(), 0xFF065F46.toInt())
        }
    }

    fun drawMapSovereigntyBlock(canvas: Canvas, r: Float, t: Float, label: String) {
        drawFlatPerson(canvas, -r * 0.52f, r * 0.62f, r * 1.12f, 0xFF2563EB.toInt(), glasses = true, pointRight = true)
        drawStylizedMap(canvas, r * 0.40f, r * 0.06f, r * 0.62f)
        // Animated encroaching red grip arm from right
        val push = sin(t * 3.8f) * r * 0.06f
        stroke.color = 0xFFDC2626.toInt()
        stroke.strokeWidth = r * 0.065f
        rect.set(r * 0.14f + push, -r * 0.14f, r * 0.78f + push, r * 0.22f)
        canvas.drawRoundRect(rect, r * 0.11f, r * 0.11f, stroke)
        for (i in 0..2) {
            val fy = -r * 0.05f + i * r * 0.095f
            canvas.drawLine(r * 0.14f + push, fy, r * 0.46f + push, fy, stroke)
        }
        // Bold pulsing red no-entry stop symbol
        val pulse = 0.92f + 0.10f * abs(sin(t * 4.4f))
        canvas.save()
        canvas.translate(-r * 0.06f, -r * 0.44f)
        canvas.scale(pulse, pulse)
        fill.color = 0x22EF4444
        canvas.drawCircle(0f, 0f, r * 0.24f, fill)
        stroke.color = 0xFFDC2626.toInt()
        stroke.strokeWidth = r * 0.055f
        canvas.drawCircle(0f, 0f, r * 0.24f, stroke)
        canvas.drawLine(-r * 0.16f, -r * 0.16f, r * 0.16f, r * 0.16f, stroke)
        canvas.restore()
        drawPillTag(canvas, r * 0.40f, r * 0.66f, label.ifBlank { "সার্বভৌমত্ব" }, r * 0.125f, 0xFFFFFFFF.toInt(), 0xFF16A34A.toInt(), 0xFF065F46.toInt())
    }

    fun drawSignpostTargetCut(canvas: Canvas, r: Float, t: Float, label: String) {
        // Left signpost crossed out
        stroke.color = 0xFF78350F.toInt()
        stroke.strokeWidth = r * 0.045f
        canvas.drawLine(-r * 0.62f, r * 0.56f, -r * 0.62f, -r * 0.20f, stroke)
        drawPillTag(canvas, -r * 0.62f, -r * 0.26f, "তাবেদারি", r * 0.11f, 0xFFFFFFFF.toInt(), 0xFF64748B.toInt(), 0xFF334155.toInt())
        stroke.color = 0xFFEF4444.toInt()
        stroke.strokeWidth = r * 0.042f
        canvas.drawLine(-r * 0.80f, -r * 0.44f, -r * 0.44f, -r * 0.08f, stroke)
        canvas.drawLine(-r * 0.44f, -r * 0.44f, -r * 0.80f, -r * 0.08f, stroke)

        // Right signpost with pulsing bullseye target
        stroke.color = 0xFF78350F.toInt()
        stroke.strokeWidth = r * 0.045f
        canvas.drawLine(r * 0.58f, r * 0.56f, r * 0.58f, -r * 0.30f, stroke)
        val ringScale = 0.88f + 0.12f * sin(t * 5f)
        canvas.save()
        canvas.translate(r * 0.58f, -r * 0.60f)
        canvas.scale(ringScale, ringScale)
        stroke.color = 0xFFDC2626.toInt()
        stroke.strokeWidth = r * 0.036f
        canvas.drawCircle(0f, 0f, r * 0.19f, stroke)
        canvas.drawCircle(0f, 0f, r * 0.11f, stroke)
        fill.color = 0xFFDC2626.toInt()
        canvas.drawCircle(0f, 0f, r * 0.045f, fill)
        canvas.restore()
        drawPillTag(canvas, r * 0.58f, -r * 0.30f, "টার্গেট", r * 0.11f, 0xFFFFFFFF.toInt(), 0xFFDC2626.toInt(), 0xFF991B1B.toInt())

        // Three standing leaders in front center
        drawFlatPerson(canvas, -r * 0.24f, r * 0.66f, r * 0.88f, 0xFF16A34A.toInt())
        drawFlatPerson(canvas, r * 0.02f, r * 0.66f, r * 0.92f, 0xFF0D9488.toInt())
        drawFlatPerson(canvas, r * 0.28f, r * 0.66f, r * 0.88f, 0xFF2563EB.toInt(), glasses = true)

        // Animated scissors snipping line at bottom-right
        val snip = abs(sin(t * 6.2f)) * 22f
        canvas.save()
        canvas.translate(0f, -r * 0.58f)
        stroke.color = 0xFF7C3AED.toInt()
        stroke.strokeWidth = r * 0.032f
        canvas.save(); canvas.rotate(-12f - snip); canvas.drawLine(0f, 0f, 0f, -r * 0.18f, stroke); canvas.restore()
        canvas.save(); canvas.rotate(12f + snip); canvas.drawLine(0f, 0f, 0f, -r * 0.18f, stroke); canvas.restore()
        canvas.drawCircle(-r * 0.07f, r * 0.07f, r * 0.06f, stroke)
        canvas.drawCircle(r * 0.07f, r * 0.07f, r * 0.06f, stroke)
        canvas.restore()
        if (label.isNotBlank()) {
            drawPillTag(canvas, 0f, -r * 0.04f, label, r * 0.115f, 0xFFFFFFFF.toInt(), 0xFF16A34A.toInt(), 0xFF065F46.toInt())
        }
    }

    fun drawDiplomacyPlaneShip(canvas: Canvas, r: Float, t: Float, label: String) {
        // Envoy figure on left with briefcase
        drawFlatPerson(canvas, -r * 0.64f, r * 0.42f, r * 0.88f, 0xFF4D7C52.toInt(), capColor = 0xFF3F6243.toInt())
        fill.color = 0xFF92400E.toInt()
        rect.set(-r * 0.48f, r * 0.06f, -r * 0.28f, r * 0.22f)
        canvas.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)

        // Rising sleek airplane flying toward upper right
        val fly = ((t * 0.35f) % 1f)
        val px = -r * 0.16f + fly * r * 0.72f
        val py = -r * 0.28f - fly * r * 0.30f
        canvas.save()
        canvas.translate(px, py)
        canvas.rotate(-14f)
        fill.color = 0xFFE2E8F0.toInt()
        rect.set(-r * 0.32f, -r * 0.08f, r * 0.32f, r * 0.08f)
        canvas.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = 0xFF475569.toInt()
        stroke.strokeWidth = r * 0.018f
        canvas.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)
        fill.color = 0xFF60A5FA.toInt()
        path.reset(); path.moveTo(-r * 0.06f, 0f); path.lineTo(-r * 0.20f, -r * 0.20f); path.lineTo(r * 0.08f, 0f); path.close()
        canvas.drawPath(path, fill)
        canvas.drawCircle(r * 0.12f, 0f, r * 0.025f, fill)
        canvas.drawCircle(r * 0.02f, 0f, r * 0.025f, fill)
        canvas.restore()

        // Sky-blue sea band with gently rocking cargo ship & crates
        fill.color = 0xFF38BDF8.toInt()
        rect.set(-r * 0.96f, r * 0.42f, r * 0.96f, r * 0.78f)
        canvas.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        val shipX = r * 0.16f + sin(t * 2.2f) * r * 0.10f
        fill.color = 0xFFDC2626.toInt()
        path.reset()
        path.moveTo(shipX - r * 0.42f, r * 0.34f)
        path.lineTo(shipX + r * 0.42f, r * 0.34f)
        path.lineTo(shipX + r * 0.32f, r * 0.52f)
        path.lineTo(shipX - r * 0.32f, r * 0.52f)
        path.close()
        canvas.drawPath(path, fill)
        fill.color = 0xFFFDE68A.toInt()
        canvas.drawRect(shipX - r * 0.26f, r * 0.18f, shipX - r * 0.08f, r * 0.34f, fill)
        canvas.drawRect(shipX - r * 0.06f, r * 0.14f, shipX + r * 0.12f, r * 0.34f, fill)
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRect(shipX + r * 0.14f, r * 0.12f, shipX + r * 0.30f, r * 0.34f, fill)

        drawPillTag(canvas, 0f, -r * 0.68f, label.ifBlank { "কূটনৈতিক চুক্তি" }, r * 0.12f, 0xFFFFFFFF.toInt(), 0xFF6366F1.toInt(), 0xFF3730A3.toInt())
    }

    fun drawBorderDroneFaceoff(canvas: Canvas, r: Float, t: Float, label: String) {
        drawStylizedMap(canvas, 0f, r * 0.20f, r * 0.66f, fillColor = 0xFF15803D.toInt(), borderColor = 0xFF14532D.toInt())
        // Red dashed arc perimeter
        stroke.color = 0xFFDC2626.toInt()
        stroke.strokeWidth = r * 0.026f
        stroke.pathEffect = dashEffect
        rect.set(-r * 0.78f, -r * 0.58f, r * 0.78f, r * 0.44f)
        canvas.drawArc(rect, 195f, 150f, false, stroke)
        stroke.pathEffect = null

        // Hovering mini quadcopter drones
        for (i in 0 until 5) {
            val angle = (PI * (1.14 + i * 0.18)).toFloat()
            val dx = cos(angle) * r * 0.68f + sin(t * 3.6f + i) * r * 0.04f
            val dy = -r * 0.14f + sin(angle) * r * 0.46f + cos(t * 4.5f + i * 1.2f) * r * 0.03f
            fill.color = 0xFF1E293B.toInt()
            canvas.drawRoundRect(dx - r * 0.11f, dy - r * 0.028f, dx + r * 0.11f, dy + r * 0.028f, 4f, 4f, fill)
            stroke.color = 0xFF475569.toInt()
            stroke.strokeWidth = r * 0.02f
            canvas.drawLine(dx - r * 0.15f, dy - r * 0.05f, dx - r * 0.05f, dy - r * 0.05f, stroke)
            canvas.drawLine(dx + r * 0.05f, dy - r * 0.05f, dx + r * 0.15f, dy - r * 0.05f, stroke)
            fill.color = 0xFFEF4444.toInt()
            canvas.drawCircle(dx, dy + r * 0.03f, r * 0.018f, fill)
        }
        drawPillTag(canvas, 0f, -r * 0.76f, label.ifBlank { "আকাশসীমায় সতর্কতা" }, r * 0.12f, 0xFFFEF2F2.toInt(), 0xFFDC2626.toInt(), 0xFF991B1B.toInt())
    }

    fun drawElectionFactionStandoff(canvas: Canvas, r: Float, t: Float, label: String) {
        // Ballot box icon at top center
        stroke.color = 0xFFEA580C.toInt()
        stroke.strokeWidth = r * 0.035f
        fill.color = 0xFFFFF7ED.toInt()
        rect.set(-r * 0.18f, -r * 0.72f, r * 0.18f, -r * 0.42f)
        canvas.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
        canvas.drawRoundRect(rect, r * 0.04f, r * 0.04f, stroke)
        val drop = abs(sin(t * 3.5f)) * r * 0.08f
        fill.color = 0xFFFFFFFF.toInt()
        canvas.drawRect(-r * 0.08f, -r * 0.86f + drop, r * 0.08f, -r * 0.66f + drop, fill)
        canvas.drawRect(-r * 0.08f, -r * 0.86f + drop, r * 0.08f, -r * 0.66f + drop, stroke)

        // Two facing flag-bearing pairs
        drawFlatPerson(canvas, -r * 0.66f, r * 0.64f, r * 0.88f, 0xFFF59E0B.toInt(), capColor = 0xFFD97706.toInt())
        drawFlatPerson(canvas, -r * 0.40f, r * 0.64f, r * 0.82f, 0xFFFB923C.toInt(), capColor = 0xFFEA580C.toInt())
        drawGreenFlag(canvas, -r * 0.27f, r * 0.56f, -r * 0.10f, -r * 0.24f, r * 0.16f, t, greenColor = 0xFFF59E0B.toInt(), dotColor = 0xFFFFFFFF.toInt())

        drawFlatPerson(canvas, r * 0.40f, r * 0.64f, r * 0.82f, 0xFF15803D.toInt(), capColor = 0xFF166534.toInt())
        drawFlatPerson(canvas, r * 0.66f, r * 0.64f, r * 0.88f, 0xFF16A34A.toInt(), capColor = 0xFF14532D.toInt())
        drawGreenFlag(canvas, r * 0.27f, r * 0.56f, -r * 0.10f, r * 0.24f, r * 0.16f, t)

        // Jagged pulsing conflict burst in middle
        val burstScale = 0.85f + 0.18f * abs(sin(t * 5.2f))
        canvas.save()
        canvas.translate(0f, r * 0.28f)
        canvas.scale(burstScale, burstScale)
        path.reset()
        for (i in 0 until 12) {
            val a = (i * PI / 6.0).toFloat()
            val rad = if (i % 2 == 0) r * 0.24f else r * 0.11f
            val bx = cos(a) * rad
            val by = sin(a) * rad
            if (i == 0) path.moveTo(bx, by) else path.lineTo(bx, by)
        }
        path.close()
        fill.color = 0xFFE11D48.toInt()
        canvas.drawPath(path, fill)
        canvas.restore()

        drawPillTag(canvas, 0f, -r * 0.26f, label.ifBlank { "সামনের নির্বাচন" }, r * 0.12f, 0xFFFFFFFF.toInt(), 0xFFEA580C.toInt(), 0xFF9A3412.toInt())
    }

    fun drawTwoPathVFork(canvas: Canvas, r: Float, t: Float, label: String) {
        // Bold giant two-tone "V" split
        path.reset()
        path.moveTo(-r * 0.12f, r * 0.52f)
        path.lineTo(-r * 0.66f, -r * 0.46f)
        path.lineTo(-r * 0.34f, -r * 0.46f)
        path.lineTo(r * 0.04f, r * 0.26f)
        path.close()
        fill.color = 0xFFCBD5E1.toInt()
        canvas.drawPath(path, fill)

        path.reset()
        path.moveTo(r * 0.12f, r * 0.52f)
        path.lineTo(r * 0.66f, -r * 0.46f)
        path.lineTo(r * 0.34f, -r * 0.46f)
        path.lineTo(-r * 0.04f, r * 0.26f)
        path.close()
        fill.color = 0xFF86EFAC.toInt()
        canvas.drawPath(path, fill)

        // Large Bengali "২" above center
        val pop = 0.94f + 0.06f * sin(t * 3.8f)
        text.textSize = r * 0.40f * pop
        text.color = 0xFF2563EB.toInt()
        canvas.drawText("২", 0f, -r * 0.46f, text)

        // Left & right choice tags
        drawPillTag(canvas, -r * 0.58f, r * 0.04f, "দালালির পথ", r * 0.105f, 0xFFFFFFFF.toInt(), 0xFFDC2626.toInt(), 0xFF991B1B.toInt())
        drawPillTag(canvas, r * 0.58f, r * 0.04f, "লড়াইয়ের পথ", r * 0.105f, 0xFFFFFFFF.toInt(), 0xFF16A34A.toInt(), 0xFF065F46.toInt())

        // Standing citizen at vertex
        drawFlatPerson(canvas, 0f, r * 0.72f, r * 0.72f, 0xFF0F766E.toInt())
        if (label.isNotBlank()) {
            drawPillTag(canvas, 0f, -r * 0.80f, label, r * 0.11f, 0xFFEFF6FF.toInt(), 0xFF2563EB.toInt(), 0xFF1E3A8A.toInt())
        }
    }

    fun drawUnityLineupBanner(canvas: Canvas, r: Float, t: Float, label: String) {
        val coats = intArrayOf(
            0xFF2563EB.toInt(), 0xFF7C3AED.toInt(), 0xFF16A34A.toInt(),
            0xFF0D9488.toInt(), 0xFF0284C7.toInt()
        )
        for (i in 0 until 5) {
            val px = -r * 0.72f + i * r * 0.36f
            val bob = abs(sin(t * 3.8f + i * 0.4f)) * r * 0.03f
            drawFlatPerson(canvas, px, r * 0.66f - bob, r * 0.90f, coats[i], glasses = i % 2 == 0, raiseRightArm = true)
            if (i < 4) {
                // Green link indicator between people
                fill.color = 0xFF16A34A.toInt()
                canvas.drawCircle(px + r * 0.18f, r * 0.24f, r * 0.045f, fill)
                stroke.color = 0xFFFFFFFF.toInt()
                stroke.strokeWidth = r * 0.016f
                canvas.drawLine(px + r * 0.155f, r * 0.24f, px + r * 0.205f, r * 0.24f, stroke)
            }
        }
        val bannerText = if (label.isNotBlank()) "✓  $label" else "✓  মেসেজ ক্লিয়ার"
        drawPillTag(canvas, 0f, -r * 0.44f, bannerText, r * 0.135f, 0xFF16A34A.toInt(), 0xFFFFFFFF.toInt(), 0xFFFFFFFF.toInt())
    }
}
