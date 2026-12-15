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
 * Zero-Allocation 2D Flat-Vector Characters, Salah Postures, Counter Grids & Hadith Cards
 * for the Islamic & Moral 2D Story category (`ISLAMIC_MORAL_STORY`).
 */
object AnimatedStickerIslamicMoralShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        isFakeBoldText = true
    }
    private val path = Path()
    private val rectF = RectF()

    private val SKIN = Color.rgb(194, 134, 88)
    private val SKIN_DARK = Color.rgb(162, 106, 66)
    private val EMERALD = Color.rgb(15, 122, 77)
    private val GOLD = Color.rgb(236, 184, 68)
    private val CREAM = Color.rgb(246, 240, 224)
    private val INK = Color.rgb(28, 24, 22)
    private val CRIMSON = Color.rgb(198, 46, 42)
    private val MAROON = Color.rgb(106, 24, 34)

    private fun a(base: Int, alpha: Int): Int {
        return Color.argb(alpha.coerceIn(0, 255), Color.red(base), Color.green(base), Color.blue(base))
    }

    private fun toBengaliDigits(num: Int): String {
        val bn = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
        val s = num.toString()
        val sb = StringBuilder(s.length)
        for (ch in s) {
            if (ch in '0'..'9') sb.append(bn[ch - '0']) else sb.append(ch)
        }
        return sb.toString()
    }

    fun drawIslamicMoral(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        when (kind) {
            AnimatedStickerKind.MORAL_CHARACTER_WALK -> drawMoralCharacterWalk(c, r, t, alpha)
            AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER -> drawDuaHandsCharacter(c, r, t, alpha)
            AnimatedStickerKind.SALAH_SUJOOD_CYCLE -> drawSalahSujoodCycle(c, r, t, alpha)
            AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER -> drawFiveWaqtCounter(c, r, t, alpha, typeface)
            AnimatedStickerKind.MISSED_SUJOOD_GRID_96 -> drawSujoodGrid96(c, r, t, alpha, typeface)
            AnimatedStickerKind.HADITH_BOOK_CARD -> drawHadithBookCard(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.MORAL_EXAM_CHECK_CARD -> drawExamCheckCard(c, r, t, alpha, typeface)
            AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM -> drawEmeraldWealthGem(c, r, t, alpha, typeface)
            AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE -> drawVillageDialogue(c, r, t, alpha)
            AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD -> drawSplitContrastCard(c, r, t, alpha)
            else -> drawEmeraldWealthGem(c, r, t, alpha, typeface)
        }
    }

    // 1. 2D Flat-Vector Character Walking with Floating Raincloud & Realization
    private fun drawMoralCharacterWalk(c: Canvas, r: Float, t: Float, alpha: Int) {
        val stride = sin(t * 4.8f) * r * 0.14f
        val bob = abs(cos(t * 4.8f)) * r * 0.04f

        // Ground shadow
        fillPaint.color = Color.argb((alpha * 0.25f).toInt(), 20, 18, 16)
        rectF.set(-r * 0.34f, r * 0.72f, r * 0.34f, r * 0.84f)
        c.drawOval(rectF, fillPaint)

        // Legs (walking cycle)
        strokePaint.color = a(Color.rgb(66, 86, 112), alpha)
        strokePaint.strokeWidth = (r * 0.14f).coerceAtLeast(4f)
        c.drawLine(-r * 0.08f, r * 0.28f - bob, -r * 0.10f - stride, r * 0.74f, strokePaint)
        c.drawLine(r * 0.08f, r * 0.28f - bob, r * 0.10f + stride, r * 0.74f, strokePaint)

        // Bare feet
        fillPaint.color = a(SKIN, alpha)
        c.drawCircle(-r * 0.06f - stride, r * 0.76f, r * 0.065f, fillPaint)
        c.drawCircle(r * 0.14f + stride, r * 0.76f, r * 0.065f, fillPaint)

        // Blue kurta torso
        fillPaint.color = a(Color.rgb(42, 118, 182), alpha)
        rectF.set(-r * 0.22f, -r * 0.18f - bob, r * 0.22f, r * 0.34f - bob)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)

        // Swinging arm
        strokePaint.color = a(SKIN, alpha)
        strokePaint.strokeWidth = (r * 0.10f).coerceAtLeast(3f)
        c.drawLine(0f, -r * 0.08f - bob, stride * 0.9f, r * 0.26f - bob, strokePaint)

        // Head
        val hy = -r * 0.38f - bob
        fillPaint.color = a(SKIN, alpha)
        c.drawCircle(0f, hy, r * 0.19f, fillPaint)
        // Dark hair cap
        fillPaint.color = a(INK, alpha)
        c.drawArc(-r * 0.20f, hy - r * 0.21f, r * 0.20f, hy + r * 0.05f, 180f, 180f, true, fillPaint)
        // Eyes
        fillPaint.color = a(Color.WHITE, alpha)
        c.drawCircle(-r * 0.06f, hy - r * 0.02f, r * 0.036f, fillPaint)
        c.drawCircle(r * 0.07f, hy - r * 0.02f, r * 0.036f, fillPaint)
        fillPaint.color = a(INK, alpha)
        c.drawCircle(-r * 0.05f, hy - r * 0.01f, r * 0.019f, fillPaint)
        c.drawCircle(r * 0.08f, hy - r * 0.01f, r * 0.019f, fillPaint)
        // Sad mouth arc
        strokePaint.color = a(INK, alpha)
        strokePaint.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        rectF.set(-r * 0.06f, hy + r * 0.06f, r * 0.08f, hy + r * 0.15f)
        c.drawArc(rectF, 200f, 140f, false, strokePaint)

        // Floating small dark grey cloud with animated raindrops above head
        val cy = -r * 0.76f + sin(t * 2.8f) * r * 0.03f
        fillPaint.color = a(Color.rgb(74, 84, 96), alpha)
        c.drawCircle(-r * 0.18f, cy, r * 0.13f, fillPaint)
        c.drawCircle(0f, cy - r * 0.06f, r * 0.16f, fillPaint)
        c.drawCircle(r * 0.19f, cy, r * 0.13f, fillPaint)
        strokePaint.color = a(Color.rgb(104, 184, 242), alpha)
        strokePaint.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        for (i in -1..1) {
            val dropY = cy + r * 0.14f + ((t * r * 0.42f + (i + 1) * r * 0.09f) % (r * 0.22f))
            c.drawLine(i * r * 0.12f, dropY, i * r * 0.12f, dropY + r * 0.07f, strokePaint)
        }
    }

    // 2. 2D Character Raising Both Hands in Dua / Gratitude with Golden Sparkles
    private fun drawDuaHandsCharacter(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 1f + 0.07f * sin(t * 3.0f)
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 252, 218, 112)
        c.drawCircle(0f, -r * 0.10f, r * 0.72f * pulse, fillPaint)

        // Panjabi body
        fillPaint.color = a(Color.rgb(242, 244, 248), alpha)
        rectF.set(-r * 0.28f, -r * 0.06f, r * 0.28f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        // Emerald vest accent stripes
        fillPaint.color = a(EMERALD, alpha)
        c.drawRect(-r * 0.24f, -r * 0.02f, -r * 0.06f, r * 0.56f, fillPaint)
        c.drawRect(r * 0.06f, -r * 0.02f, r * 0.24f, r * 0.56f, fillPaint)

        // Raised arms in Dua
        val lift = sin(t * 2.6f) * r * 0.04f
        strokePaint.color = a(Color.rgb(242, 244, 248), alpha)
        strokePaint.strokeWidth = (r * 0.12f).coerceAtLeast(4f)
        c.drawLine(-r * 0.22f, r * 0.08f, -r * 0.36f, -r * 0.10f - lift, strokePaint)
        c.drawLine(r * 0.22f, r * 0.08f, r * 0.36f, -r * 0.10f - lift, strokePaint)
        // Open cupped palms
        fillPaint.color = a(SKIN, alpha)
        c.drawCircle(-r * 0.34f, -r * 0.18f - lift, r * 0.085f, fillPaint)
        c.drawCircle(r * 0.34f, -r * 0.18f - lift, r * 0.085f, fillPaint)

        // Head + white prayer cap (tupi) + peaceful smile
        val hy = -r * 0.34f
        fillPaint.color = a(SKIN, alpha)
        c.drawCircle(0f, hy, r * 0.21f, fillPaint)
        fillPaint.color = a(Color.WHITE, alpha)
        c.drawArc(-r * 0.21f, hy - r * 0.27f, r * 0.21f, hy + r * 0.02f, 180f, 180f, true, fillPaint)
        strokePaint.color = a(GOLD, alpha)
        strokePaint.strokeWidth = (r * 0.025f).coerceAtLeast(1.4f)
        c.drawLine(-r * 0.19f, hy - r * 0.12f, r * 0.19f, hy - r * 0.12f, strokePaint)
        // Closed happy eyes & gentle smile
        strokePaint.color = a(INK, alpha)
        strokePaint.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        rectF.set(-r * 0.11f, hy - r * 0.06f, -r * 0.02f, hy + r * 0.01f)
        c.drawArc(rectF, 190f, 160f, false, strokePaint)
        rectF.set(r * 0.02f, hy - r * 0.06f, r * 0.11f, hy + r * 0.01f)
        c.drawArc(rectF, 190f, 160f, false, strokePaint)
        rectF.set(-r * 0.08f, hy + r * 0.02f, r * 0.08f, hy + r * 0.12f)
        c.drawArc(rectF, 15f, 150f, false, strokePaint)

        // Floating golden sparkle stars above hands
        fillPaint.color = a(GOLD, alpha)
        for (i in 0 until 5) {
            val ang = (-150f + i * 37.5f) * PI.toFloat() / 180f
            val dist = r * (0.64f + 0.08f * sin(t * 3.5f + i))
            val sx = cos(ang) * dist
            val sy = -r * 0.15f + sin(ang) * dist
            c.drawCircle(sx, sy, r * (0.042f + (i % 2) * 0.018f), fillPaint)
        }
    }

    // 3. Smooth Animated Salah Cycle: Jalsa (Sitting) <-> Sujood (Prostration) on Prayer Mat (Video 2 & 3)
    private fun drawSalahSujoodCycle(c: Canvas, r: Float, t: Float, alpha: Int) {
        val matY = r * 0.56f
        // Terracotta & gold prayer rug base
        rectF.set(-r * 0.86f, matY, r * 0.86f, matY + r * 0.22f)
        fillPaint.color = a(Color.rgb(142, 66, 36), alpha)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        strokePaint.color = a(GOLD, alpha)
        strokePaint.strokeWidth = (r * 0.026f).coerceAtLeast(1.5f)
        rectF.inset(r * 0.07f, r * 0.05f)
        c.drawRect(rectF, strokePaint)

        // Smooth interpolation 0f = sitting in Jalsa, 1f = full Sujood
        val raw = (sin(t * 1.45f) + 1f) * 0.5f
        val bend = raw * raw * (3f - 2f * raw)

        val hipX = -r * 0.28f
        val hipY = matY - r * (0.16f + bend * 0.16f)
        val kneeX = r * 0.06f
        val kneeY = matY - r * 0.06f
        val footX = -r * 0.54f
        val footY = matY - r * 0.05f

        val shoulderX = hipX + r * (0.04f + bend * 0.62f)
        val shoulderY = hipY - r * (0.48f - bend * 0.34f)
        val headX = shoulderX + r * (0.04f + bend * 0.22f)
        val headY = shoulderY - r * (0.24f - bend * 0.30f)

        // Folded legs
        strokePaint.color = a(Color.rgb(232, 236, 240), alpha)
        strokePaint.strokeWidth = (r * 0.18f).coerceAtLeast(5f)
        c.drawLine(footX, footY, kneeX, kneeY, strokePaint)
        c.drawLine(kneeX, kneeY, hipX, hipY, strokePaint)

        // White Panjabi torso curving smoothly into Sujood
        strokePaint.color = a(Color.WHITE, alpha)
        strokePaint.strokeWidth = (r * 0.25f).coerceAtLeast(7f)
        c.drawLine(hipX, hipY, shoulderX, shoulderY, strokePaint)

        // Resting arm (thigh during Jalsa -> prayer mat beside head during Sujood)
        val handX = kneeX + bend * (headX - kneeX - r * 0.04f)
        val handY = kneeY - (1f - bend) * r * 0.08f
        strokePaint.color = a(Color.rgb(236, 240, 245), alpha)
        strokePaint.strokeWidth = (r * 0.12f).coerceAtLeast(3.5f)
        c.drawLine(shoulderX, shoulderY + r * 0.06f, handX, handY, strokePaint)

        // Head + beard + white tupi
        val hr = r * 0.17f
        fillPaint.color = a(SKIN, alpha)
        c.drawCircle(headX, headY, hr, fillPaint)
        fillPaint.color = a(INK, alpha)
        c.drawArc(headX - hr * 0.7f, headY, headX + hr, headY + hr * 1.05f, -10f, 130f, true, fillPaint)
        fillPaint.color = a(Color.WHITE, alpha)
        c.drawArc(headX - hr * 1.05f, headY - hr * 1.15f, headX + hr * 0.95f, headY + hr * 0.1f, 185f, 165f, true, fillPaint)

        // Small serene golden halo above worshiper
        fillPaint.color = Color.argb((alpha * (0.18f + 0.14f * bend)).toInt(), 248, 206, 98)
        c.drawCircle(headX, headY, hr * 1.65f, fillPaint)
    }

    // 4. Five Waqt Wall Clocks + Animated 48 Rakat Counter Card (Video 3)
    private fun drawFiveWaqtCounter(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        // 5 mini clocks along top
        val clockY = -r * 0.56f
        val cr = r * 0.145f
        for (i in 0 until 5) {
            val cx = -r * 0.68f + i * r * 0.34f
            fillPaint.color = a(CREAM, alpha)
            c.drawCircle(cx, clockY, cr, fillPaint)
            strokePaint.color = a(Color.rgb(104, 78, 52), alpha)
            strokePaint.strokeWidth = (cr * 0.14f).coerceAtLeast(1.6f)
            c.drawCircle(cx, clockY, cr, strokePaint)
            val ang = (-90f + i * 62f + t * 28f) * PI.toFloat() / 180f
            c.drawLine(cx, clockY, cx + cos(ang) * cr * 0.65f, clockY + sin(ang) * cr * 0.65f, strokePaint)
        }

        // Cream counter pill card
        rectF.set(-r * 0.80f, -r * 0.24f, r * 0.80f, r * 0.62f)
        fillPaint.color = a(CREAM, alpha)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.color = a(Color.rgb(212, 198, 170), alpha)
        strokePaint.strokeWidth = (r * 0.03f).coerceAtLeast(1.8f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, strokePaint)

        val progress = ((t / 2.2f).coerceIn(0f, 1f))
        val rakat = (1 + (47 * progress).toInt()).coerceIn(1, 48)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = a(EMERALD, alpha)
        textPaint.textSize = (r * 0.52f).coerceAtLeast(14f)
        c.drawText(toBengaliDigits(rakat), -r * 0.22f, r * 0.32f, textPaint)

        textPaint.color = a(INK, alpha)
        textPaint.textSize = (r * 0.24f).coerceAtLeast(10f)
        c.drawText("রাকাত", r * 0.42f, r * 0.27f, textPaint)
    }

    // 5. Mini 96-Sujood Matrix Counter Card (Video 3)
    private fun drawSujoodGrid96(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        rectF.set(-r * 0.86f, -r * 0.68f, r * 0.86f, r * 0.72f)
        fillPaint.color = a(CREAM, alpha)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        strokePaint.color = a(Color.rgb(186, 170, 142), alpha)
        strokePaint.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, strokePaint)

        // Top dark header strip
        rectF.set(-r * 0.62f, -r * 0.56f, r * 0.62f, -r * 0.30f)
        fillPaint.color = a(Color.rgb(42, 26, 20), alpha)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = a(GOLD, alpha)
        textPaint.textSize = (r * 0.155f).coerceAtLeast(8f)
        c.drawText("৪৮ × ২ সেজদা", 0f, -r * 0.38f, textPaint)

        val p = ((t / 2.5f).coerceIn(0.12f, 1f))
        val count = (96 * p).toInt().coerceIn(1, 96)
        val cols = 12
        val rows = 8
        val gx = -r * 0.72f
        val gy = -r * 0.20f
        val cw = (r * 1.44f) / cols
        val ch = (r * 0.54f) / rows
        var idx = 0
        for (row in 0 until rows) {
            for (col in 0 until cols) {
                fillPaint.color = if (idx < count) a(EMERALD, alpha) else Color.argb((alpha * 0.28f).toInt(), 120, 110, 96)
                val cx = gx + col * cw + cw * 0.5f
                val cy = gy + row * ch + ch * 0.5f
                c.drawCircle(cx, cy, minOf(cw, ch) * 0.32f, fillPaint)
                idx++
            }
        }

        textPaint.color = a(EMERALD, alpha)
        textPaint.textSize = (r * 0.28f).coerceAtLeast(11f)
        c.drawText("${toBengaliDigits(count)} সেজদা", 0f, r * 0.60f, textPaint)
    }

    // 6. Maroon Leather-Bound Hadith Book Card ("সহীহ বুখারী", Video 4)
    private fun drawHadithBookCard(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, typeface: Typeface?) {
        val tilt = sin(t * 2.0f) * 4.5f
        c.save()
        c.rotate(tilt)

        // Drop shadow
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 16, 12, 10)
        rectF.set(-r * 0.50f, -r * 0.64f, r * 0.60f, r * 0.74f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        // Cream page edge peeking on bottom
        fillPaint.color = a(CREAM, alpha)
        rectF.set(-r * 0.54f, -r * 0.68f, r * 0.54f, r * 0.70f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        // Maroon cover
        fillPaint.color = a(MAROON, alpha)
        rectF.set(-r * 0.54f, -r * 0.72f, r * 0.52f, r * 0.64f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        // Darker spine bar
        fillPaint.color = a(Color.rgb(74, 14, 22), alpha)
        c.drawRect(-r * 0.54f, -r * 0.70f, -r * 0.38f, r * 0.62f, fillPaint)

        // Ornate gold border
        strokePaint.color = a(GOLD, alpha)
        strokePaint.strokeWidth = (r * 0.028f).coerceAtLeast(1.6f)
        rectF.set(-r * 0.32f, -r * 0.60f, r * 0.42f, r * 0.52f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, strokePaint)

        // Crescent emblem on cover
        val mx = r * 0.05f
        val my = -r * 0.28f
        fillPaint.color = a(GOLD, alpha)
        c.drawCircle(mx, my, r * 0.13f, fillPaint)
        fillPaint.color = a(MAROON, alpha)
        c.drawCircle(mx + r * 0.055f, my - r * 0.02f, r * 0.112f, fillPaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = a(GOLD, alpha)
        textPaint.textSize = (r * 0.19f).coerceAtLeast(9f)
        val coverTitle = if (labelText.contains("কুরআন")) "আল-কুরআন" else "সহীহ"
        val coverSub = if (labelText.contains("কুরআন")) "কারীম" else "বুখারী"
        c.drawText(coverTitle, mx, r * 0.10f, textPaint)
        c.drawText(coverSub, mx, r * 0.32f, textPaint)

        c.restore()
    }

    // 7. Floating Cream "পরীক্ষা" Card with Animated Checkmark (Video 4)
    private fun drawExamCheckCard(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        val tilt = sin(t * 1.9f) * 3.2f
        c.save()
        c.rotate(tilt)

        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 20, 18, 16)
        rectF.set(-r * 0.56f, -r * 0.64f, r * 0.64f, r * 0.74f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)

        fillPaint.color = a(CREAM, alpha)
        rectF.set(-r * 0.60f, -r * 0.70f, r * 0.60f, r * 0.70f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)

        // Maroon top ribbon ("পরীক্ষা")
        fillPaint.color = a(MAROON, alpha)
        rectF.set(-r * 0.42f, -r * 0.58f, r * 0.42f, -r * 0.36f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = a(CREAM, alpha)
        textPaint.textSize = (r * 0.15f).coerceAtLeast(8f)
        c.drawText("পরীক্ষা", 0f, -r * 0.42f, textPaint)

        // 3 paper text lines
        strokePaint.color = Color.argb((alpha * 0.35f).toInt(), 146, 138, 126)
        strokePaint.strokeWidth = (r * 0.04f).coerceAtLeast(2f)
        c.drawLine(-r * 0.40f, -r * 0.20f, r * 0.40f, -r * 0.20f, strokePaint)
        c.drawLine(-r * 0.40f, -r * 0.06f, r * 0.32f, -r * 0.06f, strokePaint)
        c.drawLine(-r * 0.40f, r * 0.08f, r * 0.20f, r * 0.08f, strokePaint)

        val showCheck = (t % 3.2f) >= 1.0f
        if (showCheck) {
            fillPaint.color = Color.argb((alpha * 0.25f).toInt(), 16, 185, 129)
            c.drawCircle(0f, r * 0.38f, r * 0.23f, fillPaint)
            strokePaint.color = a(EMERALD, alpha)
            strokePaint.strokeWidth = (r * 0.075f).coerceAtLeast(3f)
            path.reset()
            path.moveTo(-r * 0.12f, r * 0.38f)
            path.lineTo(-r * 0.02f, r * 0.48f)
            path.lineTo(r * 0.14f, r * 0.28f)
            c.drawPath(path, strokePaint)
        } else {
            textPaint.color = a(CRIMSON, alpha)
            textPaint.textSize = (r * 0.42f).coerceAtLeast(14f)
            c.drawText("?", 0f, r * 0.52f, textPaint)
        }

        c.restore()
    }

    // 8. Glowing Faceted Emerald Gem ("সন্তুষ্টি", Video 4)
    private fun drawEmeraldWealthGem(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        val pulse = 1f + 0.06f * sin(t * 3.1f)
        val gy = -r * 0.12f + sin(t * 2.5f) * r * 0.05f

        fillPaint.color = Color.argb((alpha * 0.26f).toInt(), 52, 211, 153)
        c.drawCircle(0f, gy, r * 0.66f * pulse, fillPaint)

        // Left bright facet
        val gw = r * 0.44f
        val gh = r * 0.56f
        fillPaint.color = a(Color.rgb(52, 211, 153), alpha)
        path.reset()
        path.moveTo(0f, gy - gh)
        path.lineTo(-gw, gy)
        path.lineTo(0f, gy + gh)
        path.close()
        c.drawPath(path, fillPaint)

        // Right deeper emerald facet
        fillPaint.color = a(EMERALD, alpha)
        path.reset()
        path.moveTo(0f, gy - gh)
        path.lineTo(gw, gy)
        path.lineTo(0f, gy + gh)
        path.close()
        c.drawPath(path, fillPaint)

        // Center inner highlight kite
        fillPaint.color = a(Color.rgb(110, 231, 183), alpha)
        path.reset()
        path.moveTo(0f, gy - gh * 0.62f)
        path.lineTo(-gw * 0.40f, gy)
        path.lineTo(0f, gy + gh * 0.38f)
        path.lineTo(gw * 0.28f, gy)
        path.close()
        c.drawPath(path, fillPaint)

        // Twinkling 4 sparkles
        fillPaint.color = a(Color.WHITE, alpha)
        for (i in 0 until 4) {
            val ang = (45f + i * 90f) * PI.toFloat() / 180f + t * 0.5f
            val sx = cos(ang) * r * 0.62f
            val sy = gy + sin(ang) * r * 0.52f
            val sr = r * (0.045f + 0.025f * abs(sin(t * 4f + i)))
            c.drawCircle(sx, sy, sr, fillPaint)
        }

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.color = a(GOLD, alpha)
        textPaint.textSize = (r * 0.24f).coerceAtLeast(10f)
        c.drawText("সন্তুষ্টি", 0f, r * 0.72f, textPaint)
    }

    // 9. Two 2D Bangladeshi Characters in Moral Conversation + Floating Heart/Spark (Video 1 & 4)
    private fun drawVillageDialogue(c: Canvas, r: Float, t: Float, alpha: Int) {
        val gesture = sin(t * 5.2f) * r * 0.08f
        // Left villager (light blue shirt + checkered lungi)
        drawMiniCharacter(c, -r * 0.42f, r * 0.08f, r * 0.72f, Color.rgb(122, 184, 214), Color.rgb(124, 82, 54), hasVest = false, hasCap = false, armLift = gesture, alpha = alpha)
        // Right elder/leader (white panjabi + black waistcoat + cap)
        drawMiniCharacter(c, r * 0.42f, r * 0.08f, r * 0.72f, Color.WHITE, Color.rgb(236, 238, 242), hasVest = true, hasCap = true, armLift = -gesture, alpha = alpha)

        // Pulsing warm coral heart / empathy indicator between speakers
        val hy = -r * 0.46f + sin(t * 3.0f) * r * 0.05f
        val hs = r * (0.14f + 0.02f * sin(t * 5.0f))
        fillPaint.color = a(Color.rgb(228, 72, 68), alpha)
        c.drawCircle(-hs * 0.48f, hy, hs * 0.58f, fillPaint)
        c.drawCircle(hs * 0.48f, hy, hs * 0.58f, fillPaint)
        path.reset()
        path.moveTo(-hs * 1.02f, hy + hs * 0.16f)
        path.lineTo(0f, hy + hs * 1.24f)
        path.lineTo(hs * 1.02f, hy + hs * 0.16f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawMiniCharacter(
        c: Canvas,
        cx: Float,
        cy: Float,
        h: Float,
        topCol: Int,
        botCol: Int,
        hasVest: Boolean,
        hasCap: Boolean,
        armLift: Float,
        alpha: Int
    ) {
        fillPaint.color = a(botCol, alpha)
        rectF.set(cx - h * 0.22f, cy + h * 0.18f, cx + h * 0.22f, cy + h * 0.80f)
        c.drawRoundRect(rectF, h * 0.06f, h * 0.06f, fillPaint)
        fillPaint.color = a(topCol, alpha)
        rectF.set(cx - h * 0.26f, cy - h * 0.34f, cx + h * 0.26f, cy + h * 0.26f)
        c.drawRoundRect(rectF, h * 0.10f, h * 0.10f, fillPaint)
        if (hasVest) {
            fillPaint.color = a(Color.rgb(28, 30, 36), alpha)
            c.drawRect(cx - h * 0.24f, cy - h * 0.30f, cx - h * 0.05f, cy + h * 0.18f, fillPaint)
            c.drawRect(cx + h * 0.05f, cy - h * 0.30f, cx + h * 0.24f, cy + h * 0.18f, fillPaint)
        }
        strokePaint.color = a(if (cx < 0f) SKIN_DARK else SKIN, alpha)
        strokePaint.strokeWidth = (h * 0.11f).coerceAtLeast(3f)
        val dir = if (cx < 0f) 1f else -1f
        c.drawLine(cx + dir * h * 0.20f, cy - h * 0.14f, cx + dir * h * 0.38f, cy - h * 0.28f + armLift, strokePaint)

        val headY = cy - h * 0.58f
        fillPaint.color = a(if (cx < 0f) SKIN_DARK else SKIN, alpha)
        c.drawCircle(cx, headY, h * 0.21f, fillPaint)
        fillPaint.color = a(if (hasCap) Color.WHITE else INK, alpha)
        c.drawArc(cx - h * 0.22f, headY - h * 0.25f, cx + h * 0.22f, headY + h * 0.02f, 180f, 180f, true, fillPaint)
    }

    // 10. Split-Screen Moral Comparison: Book/Education (Emerald) vs Conflict (Crimson) (Video 1)
    private fun drawSplitContrastCard(c: Canvas, r: Float, t: Float, alpha: Int) {
        val gap = r * 0.05f
        // Left emerald panel (Book / Good path)
        rectF.set(-r * 0.86f, -r * 0.64f, -gap, r * 0.64f)
        fillPaint.color = a(Color.rgb(20, 86, 62), alpha)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        // Book icon on left
        val lx = -r * 0.45f
        val lift = sin(t * 2.8f) * r * 0.03f
        fillPaint.color = a(Color.rgb(220, 58, 52), alpha)
        rectF.set(lx - r * 0.20f, -r * 0.28f + lift, lx + r * 0.20f, r * 0.22f + lift)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        fillPaint.color = a(CREAM, alpha)
        c.drawRect(lx - r * 0.14f, -r * 0.16f + lift, lx + r * 0.14f, -r * 0.08f + lift, fillPaint)
        // Green check dot
        fillPaint.color = a(Color.rgb(52, 211, 153), alpha)
        c.drawCircle(lx, r * 0.42f, r * 0.12f, fillPaint)

        // Right crimson panel (Crossed conflict / Wrong path)
        rectF.set(gap, -r * 0.64f, r * 0.86f, r * 0.64f)
        fillPaint.color = a(Color.rgb(98, 28, 30), alpha)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        val rx = r * 0.45f
        strokePaint.color = a(Color.rgb(224, 186, 118), alpha)
        strokePaint.strokeWidth = (r * 0.08f).coerceAtLeast(3f)
        c.drawLine(rx - r * 0.14f, r * 0.22f - lift, rx + r * 0.14f, -r * 0.28f - lift, strokePaint)
        // Red prohibition circle
        strokePaint.color = a(CRIMSON, alpha)
        strokePaint.strokeWidth = (r * 0.055f).coerceAtLeast(2.4f)
        c.drawCircle(rx, r * 0.42f, r * 0.12f, strokePaint)
        c.drawLine(rx - r * 0.08f, r * 0.34f, rx + r * 0.08f, r * 0.50f, strokePaint)

        // Center crisp white divider
        fillPaint.color = a(Color.WHITE, alpha)
        c.drawRect(-r * 0.022f, -r * 0.66f, r * 0.022f, r * 0.66f, fillPaint)
    }
}
