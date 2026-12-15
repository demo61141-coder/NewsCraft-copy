package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Zero-Allocation Procedural 2D Flat-Vector Backdrop Renderer for the
 * Islamic & Moral Story category (`ISLAMIC_MORAL_STORY`).
 * Inspired by 2D Bengali moral parables, mosque-lantern dua guides,
 * 5-waqt night clock reminders, 96-sujood parchment notebook grids,
 * dramatic spotlight repentance scenes, and golden sunrise gratitude villages.
 */
object IslamicMoralDioramaRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rectF = RectF()
    private val linearCache = HashMap<Long, LinearGradient>(24)
    private val radialCache = HashMap<Long, RadialGradient>(12)

    private fun cachedLinear(w: Int, h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 41) xor (w.toLong() shl 28) xor (topCol.toLong() shl 13) xor botCol.toLong()
        return linearCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (linearCache.size >= 32) linearCache.clear()
            linearCache[key] = it
        }
    }

    private fun cachedSunGlow(cx: Float, cy: Float, r: Float, innerCol: Int, outerCol: Int): RadialGradient {
        val key = (cx.toInt().toLong() shl 36) xor (cy.toInt().toLong() shl 22) xor innerCol.toLong()
        val safeR = r.coerceAtLeast(32f)
        return radialCache[key] ?: RadialGradient(
            cx, cy, safeR, innerCol, outerCol, Shader.TileMode.CLAMP
        ).also {
            if (radialCache.size >= 16) radialCache.clear()
            radialCache[key] = it
        }
    }

    private fun aCol(a: Int, r: Int, g: Int, b: Int): Int = Color.argb(a.coerceIn(0, 255), r, g, b)

    fun drawIslamicMoralDiorama(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        t: Float,
        alpha: Int
    ): Boolean {
        when (themeId) {
            "BG_STORY_MORAL_BAZAAR" -> drawMoralBazaar(canvas, w, h, progress, t, alpha)
            "BG_STORY_MOSQUE_LANTERNS_DUSK" -> drawMosqueLanternsDusk(canvas, w, h, t, alpha)
            "BG_STORY_FIVE_WAQT_NIGHT" -> drawFiveWaqtNight(canvas, w, h, t, alpha)
            "BG_STORY_NOTEBOOK_PARCHMENT_GRID" -> drawNotebookParchmentGrid(canvas, w, h, progress, t, alpha)
            "BG_STORY_SPOTLIGHT_REPENTANCE" -> drawSpotlightRepentance(canvas, w, h, t, alpha)
            "BG_STORY_SUNRISE_GRATITUDE_VILLAGE" -> drawSunriseGratitudeVillage(canvas, w, h, progress, t, alpha)
            else -> return false
        }
        return true
    }

    // 1. 2D Bengali Village Bazaar (Warm sky, hills, palms, striped stalls, road, parked car)
    private fun drawMoralBazaar(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val horizonY = hf * 0.56f

        fillPaint.shader = cachedLinear(
            w, h,
            aCol(alpha, 118, 178, 198),
            aCol(alpha, 238, 224, 184)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // Drifting fluffy clouds
        drawCloud(canvas, ((wf * 0.22f + t * wf * 0.018f) % (wf * 1.25f)) - wf * 0.12f, hf * 0.16f, minDim * 0.14f, alpha)
        drawCloud(canvas, ((wf * 0.78f + t * wf * 0.012f) % (wf * 1.28f)) - wf * 0.14f, hf * 0.12f, minDim * 0.17f, alpha)

        // Subtle flying birds
        strokePaint.color = aCol((alpha * 0.55f).toInt(), 58, 72, 70)
        strokePaint.strokeWidth = (minDim * 0.003f).coerceAtLeast(1.4f)
        for (i in 0 until 4) {
            val bx = ((wf * (0.15f + i * 0.19f) + t * wf * 0.03f) % (wf * 1.1f)) - wf * 0.05f
            val by = hf * (0.20f + (i % 2) * 0.05f) + sin(t * 4.5f + i) * 4f
            val wing = minDim * 0.014f
            val flap = sin(t * 7.5f + i * 1.3f) * wing * 0.45f
            canvas.drawLine(bx - wing, by - flap, bx, by, strokePaint)
            canvas.drawLine(bx, by, bx + wing, by - flap, strokePaint)
        }

        // Far green hills
        fillPaint.color = aCol(alpha, 78, 128, 76)
        path.reset()
        path.moveTo(0f, horizonY)
        path.quadTo(wf * 0.18f, horizonY - hf * 0.11f, wf * 0.40f, horizonY - hf * 0.03f)
        path.quadTo(wf * 0.66f, horizonY - hf * 0.13f, wf * 0.88f, horizonY - hf * 0.05f)
        path.quadTo(wf * 0.96f, horizonY - hf * 0.08f, wf, horizonY - hf * 0.04f)
        path.lineTo(wf, horizonY + 8f)
        path.lineTo(0f, horizonY + 8f)
        path.close()
        canvas.drawPath(path, fillPaint)

        // Swaying palm trees on horizon
        drawPalmTree(canvas, wf * 0.12f, horizonY - hf * 0.02f, hf * 0.16f, t, alpha)
        drawPalmTree(canvas, wf * 0.36f, horizonY - hf * 0.01f, hf * 0.13f, t + 1.1f, alpha)
        drawPalmTree(canvas, wf * 0.62f, horizonY - hf * 0.02f, hf * 0.15f, t + 2.0f, alpha)
        drawPalmTree(canvas, wf * 0.90f, horizonY - hf * 0.01f, hf * 0.18f, t + 0.6f, alpha)

        // Grass meadow strip
        fillPaint.color = aCol(alpha, 122, 168, 84)
        canvas.drawRect(0f, horizonY, wf, hf * 0.69f, fillPaint)

        // Two striped bazaar stalls
        val panShift = (p - 0.5f) * wf * 0.04f
        drawBazaarStall(canvas, wf * 0.25f - panShift, hf * 0.67f, minDim * 0.34f, minDim * 0.19f, aCol(alpha, 208, 48, 42), alpha)
        drawBazaarStall(canvas, wf * 0.72f - panShift, hf * 0.67f, minDim * 0.30f, minDim * 0.17f, aCol(alpha, 34, 114, 186), alpha)

        // Dusty warm village road
        fillPaint.color = aCol(alpha, 166, 128, 82)
        canvas.drawRect(0f, hf * 0.68f, wf, hf, fillPaint)
        fillPaint.color = aCol(alpha, 146, 108, 66)
        canvas.drawRect(0f, hf * 0.80f, wf, hf, fillPaint)

        // Soft parked black car silhouette on right edge
        val carW = minDim * 0.28f
        val carH = carW * 0.36f
        val carX = wf * 0.83f - panShift * 1.4f
        val carY = hf * 0.71f
        fillPaint.color = aCol(alpha, 24, 28, 34)
        rectF.set(carX - carW * 0.5f, carY - carH, carX + carW * 0.5f, carY)
        canvas.drawRoundRect(rectF, carH * 0.24f, carH * 0.24f, fillPaint)
        rectF.set(carX - carW * 0.28f, carY - carH * 1.58f, carX + carW * 0.32f, carY - carH * 0.72f)
        canvas.drawRoundRect(rectF, carH * 0.28f, carH * 0.28f, fillPaint)
        fillPaint.color = aCol((alpha * 0.65f).toInt(), 96, 134, 152)
        rectF.set(carX - carW * 0.22f, carY - carH * 1.44f, carX + carW * 0.04f, carY - carH * 0.92f)
        canvas.drawRoundRect(rectF, carH * 0.12f, carH * 0.12f, fillPaint)
        fillPaint.color = aCol(alpha, 16, 18, 22)
        canvas.drawCircle(carX - carW * 0.27f, carY, carH * 0.34f, fillPaint)
        canvas.drawCircle(carX + carW * 0.27f, carY, carH * 0.34f, fillPaint)
        fillPaint.color = aCol(alpha, 186, 194, 204)
        canvas.drawCircle(carX - carW * 0.27f, carY, carH * 0.14f, fillPaint)
        canvas.drawCircle(carX + carW * 0.27f, carY, carH * 0.14f, fillPaint)
    }

    private fun drawBazaarStall(canvas: Canvas, cx: Float, baseY: Float, w: Float, h: Float, stripeCol: Int, alpha: Int) {
        val left = cx - w * 0.5f
        val roofTop = baseY - h
        val roofBot = baseY - h * 0.68f
        val counterY = baseY - h * 0.28f
        // Wooden poles
        strokePaint.color = aCol(alpha, 102, 64, 34)
        strokePaint.strokeWidth = (w * 0.032f).coerceAtLeast(2.2f)
        canvas.drawLine(left + w * 0.08f, roofBot, left + w * 0.08f, baseY, strokePaint)
        canvas.drawLine(left + w * 0.92f, roofBot, left + w * 0.92f, baseY, strokePaint)
        // Colorful produce mounds
        val cols = intArrayOf(
            aCol(alpha, 238, 148, 36),
            aCol(alpha, 72, 178, 68),
            aCol(alpha, 232, 66, 62),
            aCol(alpha, 152, 92, 196)
        )
        val moundR = w * 0.095f
        for (i in 0 until 4) {
            fillPaint.color = cols[i]
            val mx = left + w * (0.20f + i * 0.20f)
            canvas.drawCircle(mx, counterY - moundR * 0.15f, moundR, fillPaint)
        }
        // Table counter
        fillPaint.color = aCol(alpha, 128, 82, 42)
        canvas.drawRect(left + w * 0.04f, counterY, left + w * 0.96f, counterY + h * 0.11f, fillPaint)
        // Striped awning roof
        val stripes = 8
        val sw = w / stripes
        for (i in 0 until stripes) {
            fillPaint.color = if (i % 2 == 0) stripeCol else aCol(alpha, 246, 244, 238)
            canvas.drawRect(left + i * sw, roofTop, left + (i + 1) * sw + 0.5f, roofBot, fillPaint)
        }
    }

    // 2. Twilight Mosque with Hanging Golden Lanterns & Geometric Prayer-Mat Floor (Video 2)
    private fun drawMosqueLanternsDusk(canvas: Canvas, w: Int, h: Int, t: Float, alpha: Int) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)

        fillPaint.shader = cachedLinear(
            w, h,
            aCol(alpha, 44, 28, 92),
            aCol(alpha, 118, 72, 158)
        )
        canvas.drawRect(0f, 0f, wf, hf * 0.62f, fillPaint)
        fillPaint.shader = null

        drawStars(canvas, wf, hf * 0.45f, 22, t, alpha)
        drawCrescentMoon(canvas, wf * 0.16f, hf * 0.24f, minDim * 0.068f, aCol(alpha, 252, 226, 132), aCol(alpha, 62, 40, 114))

        // Pastel teal-green illustrated mosque silhouette
        val baseY = hf * 0.56f
        val mx = wf * 0.5f
        val domeR = minDim * 0.18f

        // Twin side minarets
        val minOffset = minDim * 0.36f
        val minW = minDim * 0.065f
        val minH = hf * 0.27f
        for (dir in intArrayOf(-1, 1)) {
            val tx = mx + dir * minOffset
            fillPaint.color = aCol(alpha, 214, 240, 224)
            canvas.drawRect(tx - minW * 0.5f, baseY - minH, tx + minW * 0.5f, baseY, fillPaint)
            fillPaint.color = aCol(alpha, 38, 168, 114)
            canvas.drawArc(tx - minW * 0.62f, baseY - minH - minW * 0.72f, tx + minW * 0.62f, baseY - minH + minW * 0.52f, 180f, 180f, true, fillPaint)
            fillPaint.color = aCol(alpha, 246, 198, 74)
            canvas.drawRect(tx - minW * 0.70f, baseY - minH * 0.68f, tx + minW * 0.70f, baseY - minH * 0.62f, fillPaint)
        }

        // Main dome
        fillPaint.color = aCol(alpha, 34, 172, 114)
        canvas.drawCircle(mx, baseY - domeR * 0.78f, domeR, fillPaint)
        fillPaint.color = aCol(alpha, 248, 202, 76)
        canvas.drawRect(mx - domeR * 0.04f, baseY - domeR * 2.02f, mx + domeR * 0.04f, baseY - domeR * 1.72f, fillPaint)
        canvas.drawCircle(mx, baseY - domeR * 2.06f, domeR * 0.09f, fillPaint)

        // Mosque facade body
        val bodyW = minDim * 0.62f
        val bodyH = domeR * 0.96f
        fillPaint.color = aCol(alpha, 226, 246, 232)
        canvas.drawRect(mx - bodyW * 0.5f, baseY - bodyH, mx + bodyW * 0.5f, baseY, fillPaint)

        // Glowing arched windows
        fillPaint.color = aCol(alpha, 250, 216, 108)
        for (i in -2..2) {
            val wx = mx + i * (bodyW * 0.17f)
            val ww = bodyW * 0.095f
            val wh = bodyH * 0.52f
            rectF.set(wx - ww * 0.5f, baseY - wh - bodyH * 0.16f, wx + ww * 0.5f, baseY - bodyH * 0.16f)
            canvas.drawRoundRect(rectF, ww * 0.48f, ww * 0.48f, fillPaint)
        }

        // Emerald geometric prayer-mat carpet floor
        fillPaint.color = aCol(alpha, 62, 146, 68)
        canvas.drawRect(0f, baseY, wf, hf, fillPaint)
        val tile = (minDim * 0.11f).coerceAtLeast(24f)
        strokePaint.strokeWidth = (minDim * 0.003f).coerceAtLeast(1.2f)
        var row = 0
        var y = baseY + tile * 0.35f
        while (y < hf + tile) {
            var x = if (row % 2 == 0) 0f else tile * 0.5f
            while (x < wf + tile) {
                path.reset()
                path.moveTo(x, y - tile * 0.26f)
                path.lineTo(x + tile * 0.32f, y)
                path.lineTo(x, y + tile * 0.26f)
                path.lineTo(x - tile * 0.32f, y)
                path.close()
                strokePaint.color = aCol((alpha * 0.46f).toInt(), 246, 220, 128)
                canvas.drawPath(path, strokePaint)
                fillPaint.color = aCol((alpha * 0.34f).toInt(), 36, 98, 134)
                canvas.drawCircle(x, y, tile * 0.10f, fillPaint)
                x += tile
            }
            y += tile * 0.62f
            row++
        }

        // Swaying golden hanging lanterns at top edge
        val lanternXs = floatArrayOf(0.10f, 0.24f, 0.76f, 0.90f)
        val lanternLens = floatArrayOf(0.14f, 0.09f, 0.09f, 0.14f)
        for (i in lanternXs.indices) {
            val anchorX = wf * lanternXs[i]
            val cordLen = hf * lanternLens[i]
            val sway = sin(t * 1.9f + i * 1.2f) * (minDim * 0.02f)
            val lx = anchorX + sway
            val ly = cordLen
            strokePaint.color = aCol(alpha, 246, 206, 102)
            strokePaint.strokeWidth = (minDim * 0.004f).coerceAtLeast(1.5f)
            canvas.drawLine(anchorX, 0f, lx, ly, strokePaint)
            val lr = minDim * 0.032f
            fillPaint.color = aCol((alpha * 0.26f).toInt(), 255, 222, 116)
            canvas.drawCircle(lx, ly + lr * 0.9f, lr * 1.9f, fillPaint)
            fillPaint.color = aCol(alpha, 248, 198, 72)
            rectF.set(lx - lr * 0.58f, ly, lx + lr * 0.58f, ly + lr * 1.65f)
            canvas.drawRoundRect(rectF, lr * 0.35f, lr * 0.35f, fillPaint)
            fillPaint.color = aCol(alpha, 255, 246, 194)
            canvas.drawCircle(lx, ly + lr * 0.85f, lr * 0.32f, fillPaint)
        }
    }

    // 3. Midnight Navy 5-Waqt Mosque & 5 Hanging Clocks (Video 3)
    private fun drawFiveWaqtNight(canvas: Canvas, w: Int, h: Int, t: Float, alpha: Int) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)

        fillPaint.shader = cachedLinear(
            w, h,
            aCol(alpha, 10, 18, 36),
            aCol(alpha, 24, 38, 66)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        drawStars(canvas, wf, hf * 0.55f, 28, t, alpha)

        // Glowing golden crescent moon on right
        val moonX = wf * 0.80f
        val moonY = hf * 0.37f
        val moonR = minDim * 0.075f
        fillPaint.color = aCol((alpha * 0.16f).toInt(), 250, 214, 120)
        canvas.drawCircle(moonX, moonY, moonR * 2.1f, fillPaint)
        drawCrescentMoon(canvas, moonX, moonY, moonR, aCol(alpha, 252, 220, 126), aCol(alpha, 18, 30, 54))

        // 5 mini wall clocks spaced across upper strip (Fajr, Dhuhr, Asr, Maghrib, Isha)
        val clockHours = floatArrayOf(5f, 13f, 16.5f, 18f, 20f)
        val clockY = hf * 0.16f
        val clockR = (minDim * 0.056f).coerceIn(14f, 44f)
        for (i in 0 until 5) {
            val cx = wf * (0.14f + i * 0.18f)
            fillPaint.color = aCol((alpha * 0.88f).toInt(), 224, 216, 198)
            canvas.drawCircle(cx, clockY, clockR, fillPaint)
            strokePaint.color = aCol(alpha, 92, 74, 56)
            strokePaint.strokeWidth = (clockR * 0.12f).coerceAtLeast(1.8f)
            canvas.drawCircle(cx, clockY, clockR, strokePaint)
            val hrAngle = ((clockHours[i] % 12f) / 12f) * 2f * PI.toFloat() - PI.toFloat() / 2f
            val minAngle = (t * 0.35f + i) - PI.toFloat() / 2f
            strokePaint.color = aCol(alpha, 34, 28, 24)
            strokePaint.strokeWidth = (clockR * 0.11f).coerceAtLeast(1.5f)
            canvas.drawLine(cx, clockY, cx + cos(hrAngle) * clockR * 0.50f, clockY + sin(hrAngle) * clockR * 0.50f, strokePaint)
            strokePaint.strokeWidth = (clockR * 0.07f).coerceAtLeast(1.2f)
            canvas.drawLine(cx, clockY, cx + cos(minAngle) * clockR * 0.72f, clockY + sin(minAngle) * clockR * 0.72f, strokePaint)
        }

        // Deep dark mosque silhouette centered
        val floorY = hf * 0.65f
        val mx = wf * 0.5f
        val domeR = minDim * 0.16f
        fillPaint.color = aCol(alpha, 8, 14, 28)
        canvas.drawCircle(mx, floorY - domeR * 0.72f, domeR, fillPaint)
        canvas.drawRect(mx - minDim * 0.28f, floorY - domeR * 0.90f, mx + minDim * 0.28f, floorY, fillPaint)
        val mw = minDim * 0.052f
        val mh = hf * 0.21f
        canvas.drawRect(mx - minDim * 0.34f - mw * 0.5f, floorY - mh, mx - minDim * 0.34f + mw * 0.5f, floorY, fillPaint)
        canvas.drawRect(mx + minDim * 0.34f - mw * 0.5f, floorY - mh, mx + minDim * 0.34f + mw * 0.5f, floorY, fillPaint)

        // Warm lit arched mosque windows
        fillPaint.color = aCol((alpha * 0.85f).toInt(), 248, 206, 110)
        for (i in -2..2) {
            val wx = mx + i * (minDim * 0.098f)
            val ww = minDim * 0.036f
            val wh = minDim * 0.068f
            rectF.set(wx - ww * 0.5f, floorY - wh - minDim * 0.025f, wx + ww * 0.5f, floorY - minDim * 0.025f)
            canvas.drawRoundRect(rectF, ww * 0.45f, ww * 0.45f, fillPaint)
        }

        // Ground strip + ornate terracotta prayer mat
        fillPaint.color = aCol(alpha, 12, 20, 38)
        canvas.drawRect(0f, floorY, wf, hf, fillPaint)
        drawPrayerRug(canvas, mx, floorY + minDim * 0.03f, minDim * 0.42f, minDim * 0.085f, alpha)
    }

    // 4. Warm Ruled Notebook Parchment with Animated 96-Sujood Matrix (Video 3)
    private fun drawNotebookParchmentGrid(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)

        fillPaint.shader = cachedLinear(
            w, h,
            aCol(alpha, 246, 238, 218),
            aCol(alpha, 232, 220, 192)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // Horizontal subtle notebook lines
        strokePaint.color = aCol((alpha * 0.24f).toInt(), 174, 152, 118)
        strokePaint.strokeWidth = 1.5f
        val lineGap = (hf / 26f).coerceAtLeast(18f)
        var y = lineGap
        while (y < hf) {
            canvas.drawLine(0f, y, wf, y, strokePaint)
            y += lineGap
        }

        // Vertical margin line
        val marginX = wf * 0.11f
        strokePaint.color = aCol((alpha * 0.52f).toInt(), 182, 102, 74)
        strokePaint.strokeWidth = (minDim * 0.005f).coerceAtLeast(2f)
        canvas.drawLine(marginX, 0f, marginX, hf, strokePaint)

        // Animated 12x8 = 96 minimalist sujood silhouettes sweeping emerald green
        val cols = 12
        val rows = 8
        val gridW = wf * 0.74f
        val gridH = hf * 0.34f
        val startX = wf * 0.15f
        val startY = hf * 0.25f
        val cellW = gridW / cols
        val cellH = gridH / rows
        val litCount = (((p * 0.85f + (t * 0.18f) % 0.35f).coerceIn(0.08f, 1f)) * (cols * rows)).toInt()

        strokePaint.strokeWidth = (cellW * 0.12f).coerceIn(1.6f, 4f)
        var idx = 0
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                val cx = startX + c * cellW + cellW * 0.5f
                val cy = startY + r * cellH + cellH * 0.55f
                val isLit = idx < litCount
                val col = if (isLit) aCol((alpha * 0.82f).toInt(), 15, 122, 77) else aCol((alpha * 0.36f).toInt(), 158, 146, 124)
                strokePaint.color = col
                fillPaint.color = col
                val s = cellW * 0.34f
                // Tiny folded sujood silhouette arc + head dot
                path.reset()
                path.moveTo(cx - s, cy + s * 0.25f)
                path.quadTo(cx - s * 0.15f, cy - s * 0.55f, cx + s * 0.55f, cy + s * 0.15f)
                canvas.drawPath(path, strokePaint)
                canvas.drawCircle(cx + s * 0.76f, cy + s * 0.22f, s * 0.22f, fillPaint)
                idx++
            }
        }
    }

    // 5. Dramatic Dark Spotlight Beam on Prayer Mat & Crescent Aura (Video 3)
    private fun drawSpotlightRepentance(canvas: Canvas, w: Int, h: Int, t: Float, alpha: Int) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)

        fillPaint.shader = cachedLinear(
            w, h,
            aCol(alpha, 10, 8, 8),
            aCol(alpha, 32, 20, 16)
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        val sway = sin(t * 0.9f) * wf * 0.03f
        // Volumetric diagonal warm spotlight beam
        path.reset()
        path.moveTo(wf * 0.36f + sway, 0f)
        path.lineTo(wf * 0.64f + sway, 0f)
        path.lineTo(wf * 0.88f + sway * 0.4f, hf)
        path.lineTo(wf * 0.12f + sway * 0.4f, hf)
        path.close()
        fillPaint.color = aCol((alpha * 0.14f).toInt(), 248, 212, 148)
        canvas.drawPath(path, fillPaint)

        // Tighter inner beam
        path.reset()
        path.moveTo(wf * 0.43f + sway, 0f)
        path.lineTo(wf * 0.57f + sway, 0f)
        path.lineTo(wf * 0.72f + sway * 0.4f, hf * 0.84f)
        path.lineTo(wf * 0.28f + sway * 0.4f, hf * 0.84f)
        path.close()
        fillPaint.color = aCol((alpha * 0.12f).toInt(), 255, 226, 164)
        canvas.drawPath(path, fillPaint)

        // Soft glowing golden crescent high in the beam
        val pulse = 1f + 0.06f * sin(t * 2.2f)
        val moonR = minDim * 0.085f * pulse
        drawCrescentMoon(canvas, wf * 0.5f + sway * 0.5f, hf * 0.21f, moonR, aCol((alpha * 0.92f).toInt(), 246, 206, 114), aCol(alpha, 28, 22, 18))

        // Rising soft light motes
        for (i in 0 until 14) {
            val seed = i * 1.73f
            val mx = wf * (0.30f + ((sin(seed * 2.3f) + 1f) * 0.20f)) + sin(t + seed) * 10f
            val my = hf * (1f - ((t * 0.08f + i * 0.071f) % 0.85f))
            val mr = (minDim * (0.004f + (i % 3) * 0.002f)).coerceAtLeast(1.8f)
            fillPaint.color = aCol((alpha * 0.42f).toInt(), 255, 232, 168)
            canvas.drawCircle(mx, my, mr, fillPaint)
        }

        // Illuminated prayer mat resting below center
        drawPrayerRug(canvas, wf * 0.5f, hf * 0.67f, minDim * 0.48f, minDim * 0.095f, alpha)
    }

    // 6. Radiant Golden Sunrise Gratitude Village (Video 4)
    private fun drawSunriseGratitudeVillage(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val horizonY = hf * 0.56f

        fillPaint.shader = cachedLinear(
            w, h,
            aCol(alpha, 166, 198, 178),
            aCol(alpha, 250, 228, 164)
        )
        canvas.drawRect(0f, 0f, wf, horizonY + 12f, fillPaint)
        fillPaint.shader = null

        // Concentric glowing golden rising sun
        val sunX = wf * 0.66f
        val sunY = horizonY - hf * (0.14f + p * 0.05f)
        val sunR = minDim * 0.13f
        val pulse = 1f + 0.05f * sin(t * 2.5f)
        fillPaint.shader = cachedSunGlow(
            sunX, sunY, sunR * 3.1f,
            aCol((alpha * 0.44f).toInt(), 255, 240, 166),
            aCol(0, 255, 240, 166)
        )
        canvas.drawCircle(sunX, sunY, sunR * 3.1f * pulse, fillPaint)
        fillPaint.shader = null
        fillPaint.color = aCol((alpha * 0.42f).toInt(), 255, 238, 162)
        canvas.drawCircle(sunX, sunY, sunR * 1.45f * pulse, fillPaint)
        fillPaint.color = aCol(alpha, 255, 245, 192)
        canvas.drawCircle(sunX, sunY, sunR, fillPaint)

        drawCloud(canvas, ((wf * 0.20f + t * wf * 0.016f) % (wf * 1.25f)) - wf * 0.12f, hf * 0.16f, minDim * 0.16f, alpha)
        drawCloud(canvas, ((wf * 0.72f + t * wf * 0.011f) % (wf * 1.26f)) - wf * 0.13f, hf * 0.21f, minDim * 0.13f, alpha)

        // Far hill strip
        fillPaint.color = aCol(alpha, 126, 164, 114)
        path.reset()
        path.moveTo(0f, horizonY)
        path.quadTo(wf * 0.28f, horizonY - hf * 0.08f, wf * 0.56f, horizonY - hf * 0.02f)
        path.quadTo(wf * 0.82f, horizonY - hf * 0.07f, wf, horizonY - hf * 0.01f)
        path.lineTo(wf, horizonY + 10f)
        path.lineTo(0f, horizonY + 10f)
        path.close()
        canvas.drawPath(path, fillPaint)

        // Flat-vector cozy village cottage on left
        val houseW = minDim * 0.25f
        val houseH = houseW * 0.66f
        val hx = wf * 0.26f
        val hy = horizonY + hf * 0.01f
        fillPaint.color = aCol(alpha, 244, 234, 214)
        canvas.drawRect(hx - houseW * 0.5f, hy - houseH, hx + houseW * 0.5f, hy, fillPaint)
        fillPaint.color = aCol(alpha, 194, 78, 52)
        path.reset()
        path.moveTo(hx - houseW * 0.62f, hy - houseH)
        path.lineTo(hx, hy - houseH * 1.62f)
        path.lineTo(hx + houseW * 0.62f, hy - houseH)
        path.close()
        canvas.drawPath(path, fillPaint)
        fillPaint.color = aCol(alpha, 124, 74, 46)
        canvas.drawRect(hx - houseW * 0.12f, hy - houseH * 0.52f, hx + houseW * 0.12f, hy, fillPaint)

        // Stylized lollipop flat-vector green trees swaying gently
        drawLollipopTree(canvas, wf * 0.10f, hy, hf * 0.17f, aCol(alpha, 46, 128, 92), t, alpha)
        drawLollipopTree(canvas, wf * 0.45f, hy, hf * 0.14f, aCol(alpha, 68, 152, 98), t + 0.8f, alpha)
        drawLollipopTree(canvas, wf * 0.78f, hy, hf * 0.18f, aCol(alpha, 42, 118, 86), t + 1.6f, alpha)
        drawLollipopTree(canvas, wf * 0.91f, hy, hf * 0.14f, aCol(alpha, 78, 158, 102), t + 2.3f, alpha)

        // Soft sage lawn + warm ochre dirt path
        fillPaint.color = aCol(alpha, 142, 184, 96)
        canvas.drawRect(0f, horizonY, wf, hf * 0.63f, fillPaint)
        fillPaint.color = aCol(alpha, 214, 180, 124)
        canvas.drawRect(0f, hf * 0.63f, wf, hf, fillPaint)

        // Decorative pebbles on path
        fillPaint.color = aCol((alpha * 0.42f).toInt(), 156, 122, 74)
        for (i in 0 until 10) {
            val px = wf * (0.08f + i * 0.092f)
            val py = hf * (0.69f + (i % 3) * 0.075f)
            rectF.set(px - 8f, py - 3f, px + 8f, py + 3f)
            canvas.drawOval(rectF, fillPaint)
        }
    }

    private fun drawCloud(canvas: Canvas, cx: Float, cy: Float, w: Float, alpha: Int) {
        fillPaint.color = aCol((alpha * 0.78f).toInt(), 250, 248, 242)
        val r = w * 0.24f
        canvas.drawCircle(cx - r * 1.1f, cy + r * 0.2f, r * 0.82f, fillPaint)
        canvas.drawCircle(cx, cy - r * 0.1f, r * 1.08f, fillPaint)
        canvas.drawCircle(cx + r * 1.15f, cy + r * 0.2f, r * 0.85f, fillPaint)
        canvas.drawRect(cx - r * 1.1f, cy + r * 0.1f, cx + r * 1.15f, cy + r * 1.02f, fillPaint)
    }

    private fun drawPalmTree(canvas: Canvas, baseX: Float, baseY: Float, h: Float, t: Float, alpha: Int) {
        val sway = sin(t * 1.6f) * h * 0.05f
        val topX = baseX + sway
        val topY = baseY - h
        strokePaint.color = aCol(alpha, 78, 62, 44)
        strokePaint.strokeWidth = (h * 0.055f).coerceAtLeast(2.2f)
        path.reset()
        path.moveTo(baseX, baseY)
        path.quadTo(baseX + sway * 0.4f, baseY - h * 0.5f, topX, topY)
        canvas.drawPath(path, strokePaint)

        strokePaint.color = aCol(alpha, 56, 108, 58)
        strokePaint.strokeWidth = (h * 0.048f).coerceAtLeast(2f)
        val frond = h * 0.34f
        for (angDeg in intArrayOf(-155, -120, -60, -25, 10, 170)) {
            val rad = angDeg * PI.toFloat() / 180f
            val ex = topX + cos(rad) * frond
            val ey = topY + sin(rad) * frond + frond * 0.22f
            canvas.drawLine(topX, topY, ex, ey, strokePaint)
        }
    }

    private fun drawLollipopTree(canvas: Canvas, baseX: Float, baseY: Float, h: Float, crownCol: Int, t: Float, alpha: Int) {
        val sway = sin(t * 1.5f) * h * 0.035f
        fillPaint.color = aCol(alpha, 114, 76, 48)
        val tw = (h * 0.09f).coerceAtLeast(4f)
        canvas.drawRect(baseX - tw * 0.5f, baseY - h * 0.58f, baseX + tw * 0.5f, baseY, fillPaint)
        fillPaint.color = crownCol
        val r = h * 0.34f
        canvas.drawCircle(baseX + sway, baseY - h * 0.68f, r, fillPaint)
    }

    private fun drawStars(canvas: Canvas, maxW: Float, maxH: Float, count: Int, t: Float, alpha: Int) {
        for (i in 0 until count) {
            val sx = ((i * 73.13f) % 96f + 2f) / 100f * maxW
            val sy = ((i * 41.71f) % 92f + 4f) / 100f * maxH
            val tw = 0.45f + 0.55f * ((sin(t * 2.4f + i * 1.7f) + 1f) * 0.5f)
            fillPaint.color = aCol((alpha * tw * 0.85f).toInt(), 255, 246, 212)
            canvas.drawCircle(sx, sy, if (i % 4 == 0) 2.8f else 1.7f, fillPaint)
        }
    }

    private fun drawCrescentMoon(canvas: Canvas, cx: Float, cy: Float, r: Float, moonCol: Int, maskCol: Int) {
        fillPaint.color = moonCol
        canvas.drawCircle(cx, cy, r, fillPaint)
        fillPaint.color = maskCol
        canvas.drawCircle(cx + r * 0.42f, cy - r * 0.16f, r * 0.88f, fillPaint)
    }

    private fun drawPrayerRug(canvas: Canvas, cx: Float, cy: Float, w: Float, h: Float, alpha: Int) {
        rectF.set(cx - w * 0.5f, cy - h * 0.5f, cx + w * 0.5f, cy + h * 0.5f)
        fillPaint.color = aCol(alpha, 134, 64, 34)
        canvas.drawRoundRect(rectF, h * 0.14f, h * 0.14f, fillPaint)
        strokePaint.color = aCol(alpha, 232, 184, 98)
        strokePaint.strokeWidth = (h * 0.09f).coerceAtLeast(1.8f)
        rectF.inset(w * 0.04f, h * 0.18f)
        canvas.drawRect(rectF, strokePaint)
        val count = 6
        val step = rectF.width() / count
        val dr = h * 0.16f
        for (i in 0 until count) {
            val dx = rectF.left + step * (i + 0.5f)
            path.reset()
            path.moveTo(dx, cy - dr)
            path.lineTo(dx + dr, cy)
            path.lineTo(dx, cy + dr)
            path.lineTo(dx - dr, cy)
            path.close()
            canvas.drawPath(path, strokePaint)
        }
    }
}
