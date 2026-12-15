package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Zero-Allocation Procedural Vector Diorama Scenes for:
 * - Profession & Work (`BG_STORY_PROFESSION_WORK`)
 * - Food & Grain Market (`BG_STORY_FOOD_MARKET`)
 * - Letters, Gazette & Official Documents (`BG_STORY_DOCUMENT_LETTER`)
 * - Clothing, Loom & Garment Textiles (`BG_STORY_CLOTHING_TEXTILE`)
 * - Housing, Homes & Shelter (`BG_STORY_HOUSING_SHELTER`)
 * - Roasting & Satire Theater Stage (`BG_STORY_ROAST_STAGE`)
 */
object DocumentaryDioramaExtras {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rectF = RectF()
    private val linearCache = HashMap<Long, LinearGradient>(16)

    private fun cachedLinear(w: Int, h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 42) xor (w.toLong() shl 30) xor (topCol.toLong() shl 15) xor botCol.toLong()
        return linearCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (linearCache.size >= 24) linearCache.clear()
            linearCache[key] = it
        }
    }

    fun drawExtendedDiorama(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        p: Float,
        t: Float,
        alpha: Int
    ): Boolean {
        return when (themeId) {
            "BG_STORY_PROFESSION_WORK" -> {
                drawProfessionWork(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_FOOD_MARKET" -> {
                drawFoodMarket(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_DOCUMENT_LETTER" -> {
                drawDocumentLetter(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_CLOTHING_TEXTILE" -> {
                drawClothingTextile(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_HOUSING_SHELTER" -> {
                drawHousingShelter(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_ROAST_STAGE" -> {
                drawRoastStage(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_TRAFFIC_METRO" -> {
                drawTrafficMetro(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_CLIMATE_EARTH" -> {
                drawClimateEarth(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_AIRPORT_TRANSIT" -> {
                drawAirportTransit(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_DIGITAL_FRAUD_LAB" -> {
                drawDigitalFraudLab(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_TRANSIT_BLOCKADE" -> {
                drawTransitBlockade(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_MARKET_LOCKDOWN" -> {
                drawMarketLockdown(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_EDU_MOTIVATION" -> {
                drawEduMotivation(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_WAR_HISTORY" -> {
                drawWarHistory(canvas, w, h, p, t, alpha)
                true
            }
            "BG_STORY_END_CARD" -> {
                drawEditorialEndCard(canvas, w, h, p, t, alpha)
                true
            }
            else -> false
        }
    }

    private fun drawProfessionWork(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(20, 34, 58), alpha), applyAlpha(Color.rgb(12, 18, 30), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        val horizonY = h * 0.68f

        // Rotating giant workshop gears in background
        drawGear(canvas, w * 0.24f, h * 0.34f, minDim * 0.16f, t * 28f, Color.argb((alpha * 0.25f).toInt(), 56, 189, 248))
        drawGear(canvas, w * 0.44f, h * 0.42f, minDim * 0.11f, -t * 40f, Color.argb((alpha * 0.22f).toInt(), 245, 158, 11))

        // Office & workshop desk horizon
        fillPaint.color = applyAlpha(Color.rgb(32, 45, 68), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(56, 189, 248), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), horizonY + minDim * 0.008f, fillPaint)

        // Glowing monitor / laptop workstation on left-center
        val monW = minDim * 0.34f
        val monH = monW * 0.64f
        val monX = w * 0.56f
        val monY = horizonY - monH * 1.15f
        rectF.set(monX, monY, monX + monW, monY + monH)
        fillPaint.color = applyAlpha(Color.rgb(15, 23, 42), alpha)
        canvas.drawRoundRect(rectF, minDim * 0.02f, minDim * 0.02f, fillPaint)
        strokePaint.color = applyAlpha(Color.rgb(56, 189, 248), alpha)
        strokePaint.strokeWidth = minDim * 0.01f
        canvas.drawRoundRect(rectF, minDim * 0.02f, minDim * 0.02f, strokePaint)

        // Animated productivity bar chart inside screen
        for (i in 0..3) {
            val barH = monH * (0.28f + 0.14f * ((i + 1)) * (0.75f + 0.25f * sin(t * 3f + i)))
            val bx = monX + monW * (0.14f + i * 0.20f)
            fillPaint.color = applyAlpha(if (i % 2 == 0) Color.rgb(34, 211, 238) else Color.rgb(250, 204, 21), alpha)
            canvas.drawRect(bx, monY + monH * 0.85f - barH, bx + monW * 0.12f, monY + monH * 0.85f, fillPaint)
        }

        // Briefcase & hard-hat silhouette on desk
        val caseX = w * (0.20f + p * 0.06f)
        rectF.set(caseX, horizonY - minDim * 0.14f, caseX + minDim * 0.20f, horizonY)
        fillPaint.color = applyAlpha(Color.rgb(180, 110, 48), alpha)
        canvas.drawRoundRect(rectF, minDim * 0.02f, minDim * 0.02f, fillPaint)
        strokePaint.color = applyAlpha(Color.rgb(245, 195, 96), alpha)
        strokePaint.strokeWidth = minDim * 0.012f
        canvas.drawArc(caseX + minDim * 0.06f, horizonY - minDim * 0.18f, caseX + minDim * 0.14f, horizonY - minDim * 0.12f, 180f, 180f, false, strokePaint)
    }

    private fun drawFoodMarket(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(198, 128, 48), alpha), applyAlpha(Color.rgb(66, 40, 20), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        val horizonY = h * 0.62f

        // Golden harvest paddy field rolling hills
        path.reset()
        path.moveTo(0f, horizonY)
        path.quadTo(w * 0.28f, horizonY - minDim * 0.14f, w * 0.56f, horizonY)
        path.quadTo(w * 0.80f, horizonY - minDim * 0.10f, w.toFloat(), horizonY)
        path.lineTo(w.toFloat(), h.toFloat())
        path.lineTo(0f, h.toFloat())
        path.close()
        fillPaint.color = applyAlpha(Color.rgb(138, 108, 36), alpha)
        canvas.drawPath(path, fillPaint)

        // Swaying golden paddy stalks
        strokePaint.color = applyAlpha(Color.rgb(245, 204, 84), alpha)
        strokePaint.strokeWidth = minDim * 0.008f
        for (i in 0..8) {
            val sx = w * (0.08f + i * 0.105f)
            val sway = sin(t * 2.5f + i) * minDim * 0.025f
            canvas.drawLine(sx, horizonY + minDim * 0.04f, sx + sway, horizonY - minDim * 0.08f, strokePaint)
        }

        // Market stall wooden awning stripes on top
        val stripeW = w / 8f
        for (i in 0..7) {
            fillPaint.color = applyAlpha(
                if (i % 2 == 0) Color.rgb(185, 38, 34) else Color.rgb(245, 232, 206),
                (alpha * 0.88f).toInt()
            )
            canvas.drawRect(i * stripeW, 0f, (i + 1) * stripeW, h * 0.11f, fillPaint)
        }

        // Overflowing rice & grain burlap sacks on wooden counter
        fillPaint.color = applyAlpha(Color.rgb(92, 58, 32), alpha)
        canvas.drawRect(0f, horizonY + minDim * 0.12f, w.toFloat(), h.toFloat(), fillPaint)

        val sackScale = 1f + 0.03f * sin(t * 3f + p * 3f)
        for (s in 0..2) {
            val cx = w * (0.26f + s * 0.24f)
            val cy = horizonY + minDim * 0.07f
            rectF.set(cx - minDim * 0.10f * sackScale, cy - minDim * 0.12f * sackScale, cx + minDim * 0.10f * sackScale, cy + minDim * 0.08f)
            fillPaint.color = applyAlpha(Color.rgb(196, 154, 96), alpha)
            canvas.drawRoundRect(rectF, minDim * 0.05f, minDim * 0.05f, fillPaint)
            // White/golden rice mound peeking at top of sack
            fillPaint.color = applyAlpha(Color.rgb(248, 244, 224), alpha)
            canvas.drawCircle(cx, cy - minDim * 0.11f, minDim * 0.06f, fillPaint)
        }
    }

    private fun drawDocumentLetter(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(44, 34, 26), alpha), applyAlpha(Color.rgb(20, 16, 14), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        val cx = w * 0.5f
        val cy = h * 0.48f

        // Background archival ruled parchment sheet floating subtly
        val driftY = sin(t * 2f) * minDim * 0.015f
        canvas.save()
        canvas.translate(cx, cy + driftY)
        canvas.rotate(-5f + p * 6f)

        val docW = minDim * 0.62f
        val docH = minDim * 0.44f
        rectF.set(-docW * 0.5f, -docH * 0.5f, docW * 0.5f, docH * 0.5f)
        fillPaint.color = applyAlpha(Color.rgb(241, 232, 210), alpha)
        canvas.drawRoundRect(rectF, minDim * 0.02f, minDim * 0.02f, fillPaint)

        // Envelope V-flap
        strokePaint.color = applyAlpha(Color.rgb(158, 126, 86), alpha)
        strokePaint.strokeWidth = minDim * 0.01f
        path.reset()
        path.moveTo(-docW * 0.5f, -docH * 0.5f)
        path.lineTo(0f, docH * 0.06f)
        path.lineTo(docW * 0.5f, -docH * 0.5f)
        canvas.drawPath(path, strokePaint)

        // Text lines on letter
        fillPaint.color = applyAlpha(Color.rgb(80, 68, 56), (alpha * 0.55f).toInt())
        for (l in 0..3) {
            val ly = docH * (0.12f + l * 0.08f)
            canvas.drawRect(-docW * 0.36f, ly, docW * (0.32f - l * 0.06f), ly + minDim * 0.012f, fillPaint)
        }

        // Crimson official wax seal pulsing
        val sealR = minDim * (0.075f + 0.008f * sin(t * 4f))
        fillPaint.color = applyAlpha(Color.rgb(185, 32, 32), alpha)
        canvas.drawCircle(0f, docH * 0.06f, sealR, fillPaint)
        strokePaint.color = applyAlpha(Color.rgb(245, 195, 92), alpha)
        strokePaint.strokeWidth = minDim * 0.008f
        canvas.drawCircle(0f, docH * 0.06f, sealR * 0.72f, strokePaint)
        canvas.restore()

        // Magnifying scan beam sweeping across
        val beamX = w * (0.20f + ((t * 0.35f) % 1f) * 0.60f)
        fillPaint.color = Color.argb((alpha * 0.14f).toInt(), 250, 204, 21)
        canvas.drawCircle(beamX, cy, minDim * 0.22f, fillPaint)
    }

    private fun drawClothingTextile(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(48, 22, 62), alpha), applyAlpha(Color.rgb(16, 14, 30), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()

        // Woven textile threads crisscrossing softly in background
        strokePaint.color = Color.argb((alpha * 0.18f).toInt(), 236, 72, 153)
        strokePaint.strokeWidth = minDim * 0.006f
        val step = minDim * 0.09f
        val shift = (t * 24f) % step
        var x = -step + shift
        while (x < w + step) {
            canvas.drawLine(x, 0f, x, h.toFloat(), strokePaint)
            x += step
        }
        strokePaint.color = Color.argb((alpha * 0.14f).toInt(), 245, 158, 11)
        var y = 0f
        while (y < h) {
            canvas.drawLine(0f, y, w.toFloat(), y, strokePaint)
            y += step
        }

        // Hanging apparel/garment rack bar
        val rackY = h * 0.32f
        strokePaint.color = applyAlpha(Color.rgb(203, 213, 225), alpha)
        strokePaint.strokeWidth = minDim * 0.018f
        canvas.drawLine(w * 0.12f, rackY, w * 0.88f, rackY, strokePaint)

        // 3 stylized hanging garments swaying gently
        val shirtColors = intArrayOf(Color.rgb(244, 63, 94), Color.rgb(6, 182, 212), Color.rgb(245, 158, 11))
        for (i in 0..2) {
            val gx = w * (0.28f + i * 0.22f)
            val sway = sin(t * 2.4f + i * 1.1f + p * 2f) * 4f
            canvas.save()
            canvas.translate(gx, rackY)
            canvas.rotate(sway)

            // Hanger hook
            strokePaint.color = applyAlpha(Color.rgb(226, 232, 240), alpha)
            strokePaint.strokeWidth = minDim * 0.01f
            canvas.drawLine(0f, 0f, 0f, minDim * 0.05f, strokePaint)

            // Shirt body
            path.reset()
            path.moveTo(-minDim * 0.06f, minDim * 0.05f)
            path.lineTo(-minDim * 0.12f, minDim * 0.12f)
            path.lineTo(-minDim * 0.08f, minDim * 0.15f)
            path.lineTo(-minDim * 0.06f, minDim * 0.12f)
            path.lineTo(-minDim * 0.06f, minDim * 0.28f)
            path.lineTo(minDim * 0.06f, minDim * 0.28f)
            path.lineTo(minDim * 0.06f, minDim * 0.12f)
            path.lineTo(minDim * 0.08f, minDim * 0.15f)
            path.lineTo(minDim * 0.12f, minDim * 0.12f)
            path.lineTo(minDim * 0.06f, minDim * 0.05f)
            path.close()
            fillPaint.color = applyAlpha(shirtColors[i], alpha)
            canvas.drawPath(path, fillPaint)
            canvas.restore()
        }
    }

    private fun drawHousingShelter(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(22, 48, 72), alpha), applyAlpha(Color.rgb(14, 24, 38), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        val groundY = h * 0.72f

        // Architectural blueprint grid
        strokePaint.color = Color.argb((alpha * 0.12f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = 1.5f
        val grid = minDim * 0.08f
        var gx = 0f
        while (gx < w) {
            canvas.drawLine(gx, 0f, gx, groundY, strokePaint)
            gx += grid
        }

        // Ground lawn
        fillPaint.color = applyAlpha(Color.rgb(24, 66, 52), alpha)
        canvas.drawRect(0f, groundY, w.toFloat(), h.toFloat(), fillPaint)

        // Apartment tower on left
        val aptW = minDim * 0.24f
        val aptH = minDim * 0.42f
        val aptX = w * 0.16f
        fillPaint.color = applyAlpha(Color.rgb(42, 62, 92), alpha)
        canvas.drawRect(aptX, groundY - aptH, aptX + aptW, groundY, fillPaint)
        for (row in 0..3) {
            for (col in 0..1) {
                val lit = ((row + col + (t * 0.8f).toInt()) % 3 != 0)
                fillPaint.color = applyAlpha(if (lit) Color.rgb(252, 211, 77) else Color.rgb(22, 34, 52), alpha)
                canvas.drawRect(
                    aptX + aptW * (0.18f + col * 0.40f),
                    groundY - aptH * (0.85f - row * 0.20f),
                    aptX + aptW * (0.42f + col * 0.40f),
                    groundY - aptH * (0.72f - row * 0.20f),
                    fillPaint
                )
            }
        }

        // Center Hero Family Home rising softly
        val lift = (1f - (p * 1.4f).coerceAtMost(1f)) * minDim * 0.04f
        val hx = w * 0.56f
        val hw = minDim * 0.34f
        val hh = minDim * 0.24f
        val hy = groundY - hh + lift

        fillPaint.color = applyAlpha(Color.rgb(236, 224, 200), alpha)
        canvas.drawRect(hx - hw * 0.5f, hy, hx + hw * 0.5f, groundY, fillPaint)
        // Pitched terracotta roof
        path.reset()
        path.moveTo(hx - hw * 0.60f, hy)
        path.lineTo(hx, hy - hh * 0.55f)
        path.lineTo(hx + hw * 0.60f, hy)
        path.close()
        fillPaint.color = applyAlpha(Color.rgb(204, 72, 46), alpha)
        canvas.drawPath(path, fillPaint)

        // Warm glowing front door & window
        fillPaint.color = applyAlpha(Color.rgb(92, 54, 34), alpha)
        canvas.drawRect(hx - hw * 0.12f, groundY - hh * 0.54f, hx + hw * 0.12f, groundY, fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(250, 204, 21), alpha)
        canvas.drawRect(hx - hw * 0.36f, hy + hh * 0.25f, hx - hw * 0.20f, hy + hh * 0.52f, fillPaint)
        canvas.drawRect(hx + hw * 0.20f, hy + hh * 0.25f, hx + hw * 0.36f, hy + hh * 0.52f, fillPaint)
    }

    private fun drawRoastStage(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(62, 10, 26), alpha), applyAlpha(Color.rgb(12, 5, 14), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()

        // Sweeping crimson & amber roast stage spotlight cones from top corners
        val sweepA = sin(t * 2.6f) * w * 0.14f
        path.reset()
        path.moveTo(w * 0.12f, 0f)
        path.lineTo(w * 0.36f + sweepA, h.toFloat())
        path.lineTo(w * 0.68f + sweepA, h.toFloat())
        path.close()
        fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 250, 204, 21)
        canvas.drawPath(path, fillPaint)

        val sweepB = -sin(t * 2.2f) * w * 0.14f
        path.reset()
        path.moveTo(w * 0.88f, 0f)
        path.lineTo(w * 0.32f + sweepB, h.toFloat())
        path.lineTo(w * 0.64f + sweepB, h.toFloat())
        path.close()
        fillPaint.color = Color.argb((alpha * 0.16f).toInt(), 244, 63, 94)
        canvas.drawPath(path, fillPaint)

        // Stage brick wall backdrop accents
        strokePaint.color = Color.argb((alpha * 0.14f).toInt(), 244, 63, 94)
        strokePaint.strokeWidth = 2f
        val rowH = minDim * 0.10f
        var ry = rowH
        while (ry < h * 0.72f) {
            canvas.drawLine(0f, ry, w.toFloat(), ry, strokePaint)
            ry += rowH
        }

        // Curved spotlight stage floor
        val floorY = h * 0.72f
        fillPaint.color = applyAlpha(Color.rgb(28, 12, 28), alpha)
        canvas.drawRect(0f, floorY, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.color = Color.argb((alpha * 0.32f).toInt(), 245, 158, 11)
        rectF.set(w * 0.25f, floorY - minDim * 0.04f, w * 0.75f, floorY + minDim * 0.06f)
        canvas.drawOval(rectF, fillPaint)

        // Floating animated roast flame sparks
        for (i in 0..7) {
            val phase = (t * 0.65f + i * 0.19f + p * 0.4f) % 1f
            val fx = w * (0.12f + i * 0.11f) + sin(t * 4f + i) * minDim * 0.02f
            val fy = h * (0.82f - phase * 0.72f)
            fillPaint.color = Color.argb((alpha * (1f - phase) * 0.75f).toInt(), 251, 146, 60)
            canvas.drawCircle(fx, fy, minDim * 0.015f, fillPaint)
        }
    }

    private fun drawTrafficMetro(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(16, 22, 44), alpha), applyAlpha(Color.rgb(8, 12, 24), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        // City skyline silhouettes
        fillPaint.color = applyAlpha(Color.rgb(24, 34, 62), alpha)
        for (i in 0..8) {
            val bx = i * (w / 8.5f)
            val bh = h * (0.20f + ((i * 37) % 19) / 100f)
            canvas.drawRect(bx, h * 0.54f - bh, bx + w * 0.105f, h * 0.54f, fillPaint)
        }

        // Elevated metro flyover deck + moving metro train lights
        val deckY = h * 0.46f
        fillPaint.color = applyAlpha(Color.rgb(40, 52, 82), alpha)
        canvas.drawRect(0f, deckY, w.toFloat(), deckY + minDim * 0.045f, fillPaint)
        val trainX = ((t * w * 0.32f + p * w * 0.4f) % (w * 1.4f)) - w * 0.35f
        fillPaint.color = applyAlpha(Color.rgb(16, 185, 129), alpha)
        rectF.set(trainX, deckY - minDim * 0.05f, trainX + w * 0.28f, deckY)
        canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, fillPaint)

        // Highway asphalt + glowing red tail-light traffic stream
        fillPaint.color = applyAlpha(Color.rgb(15, 23, 42), alpha)
        canvas.drawRect(0f, h * 0.60f, w.toFloat(), h.toFloat(), fillPaint)
        for (lane in 0..1) {
            val ly = h * (0.68f + lane * 0.14f)
            for (cIdx in 0..5) {
                val cx = ((w * (cIdx * 0.19f) + (if (lane == 0) t else -t) * w * 0.05f + w) % w)
                fillPaint.color = Color.argb((alpha * 0.80f).toInt(), if (lane == 0) 239 else 250, if (lane == 0) 68 else 204, if (lane == 0) 68 else 21)
                canvas.drawCircle(cx, ly, minDim * 0.016f, fillPaint)
                canvas.drawCircle(cx + minDim * 0.04f, ly, minDim * 0.016f, fillPaint)
            }
        }
    }

    private fun drawClimateEarth(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(12, 46, 56), alpha), applyAlpha(Color.rgb(6, 18, 28), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        // Curved planet horizon glow
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 56, 189, 248)
        canvas.drawCircle(w * 0.5f, h * 1.18f, h * 0.66f, fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(14, 78, 62), alpha)
        canvas.drawCircle(w * 0.5f, h * 1.22f, h * 0.62f, fillPaint)

        // Two rotating wind turbines on horizon
        val hubs = floatArrayOf(w * 0.22f, w * 0.78f)
        for (idx in hubs.indices) {
            val hx = hubs[idx]
            val hy = h * 0.48f
            strokePaint.color = applyAlpha(Color.rgb(226, 232, 240), alpha)
            strokePaint.strokeWidth = minDim * 0.014f
            canvas.drawLine(hx, hy, hx, h * 0.72f, strokePaint)
            val baseAng = t * 85f + idx * 40f + p * 60f
            for (b in 0..2) {
                val rad = Math.toRadians((baseAng + b * 120f).toDouble())
                canvas.drawLine(hx, hy, hx + (cos(rad) * minDim * 0.14f).toFloat(), hy + (sin(rad) * minDim * 0.14f).toFloat(), strokePaint)
            }
        }

        // Drifting AQI haze / floating pollen particles
        for (i in 0..6) {
            val px = ((w * (0.10f + i * 0.14f) + t * 22f) % (w * 1.1f)) - w * 0.05f
            val py = h * (0.20f + (i % 3) * 0.11f) + sin(t * 2f + i) * minDim * 0.02f
            fillPaint.color = Color.argb((alpha * 0.26f).toInt(), 250, 204, 21)
            canvas.drawCircle(px, py, minDim * 0.024f, fillPaint)
        }
    }

    private fun drawAirportTransit(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(12, 26, 62), alpha), applyAlpha(Color.rgb(6, 12, 26), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        // Radar arc rings centered behind flight path
        strokePaint.color = Color.argb((alpha * 0.20f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = 2f
        canvas.drawCircle(w * 0.5f, h * 0.54f, minDim * 0.28f, strokePaint)
        canvas.drawCircle(w * 0.5f, h * 0.54f, minDim * 0.45f, strokePaint)

        // Perspective runway strips at bottom
        val horizon = h * 0.66f
        fillPaint.color = applyAlpha(Color.rgb(18, 28, 48), alpha)
        canvas.drawRect(0f, horizon, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.color = Color.argb((alpha * 0.70f).toInt(), 250, 204, 21)
        for (i in 0..5) {
            val bx = w * 0.5f + (i - 2.5f) * w * 0.15f
            val by = horizon + minDim * 0.06f + ((t * 45f + i * 20f) % (h * 0.25f))
            canvas.drawCircle(bx, by, minDim * 0.012f, fillPaint)
        }

        // Gliding aircraft arc trajectory
        val planeProgress = (t * 0.18f + p * 0.6f) % 1f
        val px = w * (0.12f + planeProgress * 0.76f)
        val py = h * (0.48f - sin(planeProgress * PI).toFloat() * 0.24f)
        fillPaint.color = applyAlpha(Color.rgb(248, 250, 252), alpha)
        path.reset()
        path.moveTo(px + minDim * 0.08f, py)
        path.lineTo(px - minDim * 0.05f, py - minDim * 0.04f)
        path.lineTo(px - minDim * 0.02f, py)
        path.lineTo(px - minDim * 0.05f, py + minDim * 0.04f)
        path.close()
        canvas.drawPath(path, fillPaint)
    }

    private fun drawDigitalFraudLab(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(28, 10, 32), alpha), applyAlpha(Color.rgb(8, 12, 24), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()
        // Cyber grid lines + scanning crimson sweep bar
        strokePaint.color = Color.argb((alpha * 0.16f).toInt(), 34, 211, 238)
        strokePaint.strokeWidth = 1.5f
        val cell = minDim * 0.12f
        var gx = 0f
        while (gx < w) {
            canvas.drawLine(gx, 0f, gx, h.toFloat(), strokePaint)
            gx += cell
        }
        var gy = 0f
        while (gy < h) {
            canvas.drawLine(0f, gy, w.toFloat(), gy, strokePaint)
            gy += cell
        }

        val scanY = ((t * 0.35f + p * 0.5f) % 1f) * h
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 244, 63, 94)
        canvas.drawRect(0f, scanY - minDim * 0.03f, w.toFloat(), scanY + minDim * 0.03f, fillPaint)

        // Pulsing alert cyber nodes
        for (i in 0..3) {
            val nx = w * (0.20f + i * 0.20f)
            val ny = h * (0.34f + (i % 2) * 0.22f)
            val rNode = minDim * (0.04f + 0.02f * abs(sin(t * 4f + i)))
            strokePaint.color = Color.argb((alpha * 0.70f).toInt(), 244, 63, 94)
            strokePaint.strokeWidth = minDim * 0.008f
            canvas.drawCircle(nx, ny, rNode, strokePaint)
        }
    }

    private fun drawTransitBlockade(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        val horizonY = h * 0.62f

        // Warm crisis twilight sky
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(66, 36, 34), alpha), applyAlpha(Color.rgb(218, 134, 86), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), horizonY + 4f, fillPaint)
        fillPaint.shader = null

        // Distant city silhouettes
        fillPaint.color = applyAlpha(Color.rgb(42, 32, 38), alpha)
        for (i in 0..7) {
            val bx = i * (w / 7.2f)
            val bh = minDim * (0.14f + ((i * 29) % 15) / 100f)
            canvas.drawRect(bx, horizonY - bh, bx + w * 0.12f, horizonY, fillPaint)
        }

        // Asphalt street & yellow dashed centerline
        fillPaint.color = applyAlpha(Color.rgb(36, 40, 46), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(232, 165, 72), alpha)
        val dashW = w * 0.08f
        for (i in 0..6) {
            val dx = i * (w * 0.16f) + w * 0.02f
            canvas.drawRect(dx, horizonY + (h - horizonY) * 0.35f, dx + dashW, horizonY + (h - horizonY) * 0.39f, fillPaint)
        }

        // Bus stand shelter sign post on right
        val signX = w * 0.78f
        strokePaint.color = applyAlpha(Color.rgb(16, 26, 25), alpha)
        strokePaint.strokeWidth = minDim * 0.012f
        canvas.drawLine(signX, horizonY + minDim * 0.04f, signX, horizonY - minDim * 0.28f, strokePaint)
        rectF.set(signX - minDim * 0.09f, horizonY - minDim * 0.38f, signX + minDim * 0.09f, horizonY - minDim * 0.24f)
        fillPaint.color = applyAlpha(Color.rgb(241, 236, 224), alpha)
        canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, fillPaint)
        strokePaint.strokeWidth = minDim * 0.006f
        canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, strokePaint)
        // Red diagonal cross over bus stop sign
        strokePaint.color = applyAlpha(Color.rgb(179, 38, 30), alpha)
        strokePaint.strokeWidth = minDim * 0.010f
        canvas.drawLine(rectF.left + minDim * 0.02f, rectF.top + minDim * 0.02f, rectF.right - minDim * 0.02f, rectF.bottom - minDim * 0.02f, strokePaint)

        // Striped roadblock barricade in middle-left
        val barL = w * 0.14f
        val barR = w * 0.56f
        val barTop = horizonY + (h - horizonY) * 0.12f
        val barH = minDim * 0.055f
        rectF.set(barL, barTop, barR, barTop + barH)
        fillPaint.color = applyAlpha(Color.rgb(241, 236, 224), alpha)
        canvas.drawRoundRect(rectF, minDim * 0.01f, minDim * 0.01f, fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(179, 38, 30), alpha)
        for (s in 0..4) {
            val sx = barL + s * ((barR - barL) / 5f)
            canvas.drawRect(sx, barTop, sx + ((barR - barL) / 10f), barTop + barH, fillPaint)
        }
        strokePaint.color = applyAlpha(Color.rgb(16, 26, 25), alpha)
        strokePaint.strokeWidth = minDim * 0.006f
        canvas.drawRoundRect(rectF, minDim * 0.01f, minDim * 0.01f, strokePaint)

        // Flashing amber/red emergency beacon halo
        val flash = ((t * 4f).toInt() % 2 == 0)
        fillPaint.color = Color.argb((alpha * 0.34f).toInt(), if (flash) 239 else 56, if (flash) 68 else 189, if (flash) 68 else 248)
        canvas.drawCircle(w * 0.35f, barTop - minDim * 0.02f, minDim * (0.08f + 0.02f * sin(t * 8f)), fillPaint)
    }

    private fun drawMarketLockdown(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(42, 34, 30), alpha), applyAlpha(Color.rgb(18, 22, 24), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val deckY = h * 0.68f
        // Concrete sidewalk
        fillPaint.color = applyAlpha(Color.rgb(68, 66, 60), alpha)
        canvas.drawRect(0f, deckY, w.toFloat(), h.toFloat(), fillPaint)

        // Two shop bays with corrugated rolling shutters
        val bayW = minDim * 0.38f
        val bayH = minDim * 0.40f
        val bayGap = minDim * 0.05f
        val startX = w * 0.5f - bayW - bayGap * 0.5f
        val topY = deckY - bayH

        for (b in 0..1) {
            val bx = startX + b * (bayW + bayGap)
            // Shop outer wall frame
            rectF.set(bx, topY, bx + bayW, deckY)
            fillPaint.color = applyAlpha(Color.rgb(142, 148, 144), alpha)
            canvas.drawRect(rectF, fillPaint)

            // Corrugated shutter horizontal slats
            strokePaint.color = applyAlpha(Color.rgb(72, 78, 76), alpha)
            strokePaint.strokeWidth = minDim * 0.005f
            var sy = topY + minDim * 0.04f
            while (sy < deckY - minDim * 0.03f) {
                canvas.drawLine(bx + 4f, sy, bx + bayW - 4f, sy, strokePaint)
                sy += minDim * 0.034f
            }

            // Ink outline + Ochre shop signboard above shutter
            strokePaint.color = applyAlpha(Color.rgb(16, 26, 25), alpha)
            strokePaint.strokeWidth = minDim * 0.007f
            canvas.drawRect(rectF, strokePaint)

            rectF.set(bx - minDim * 0.01f, topY - minDim * 0.08f, bx + bayW + minDim * 0.01f, topY)
            fillPaint.color = applyAlpha(if (b == 0) Color.rgb(232, 165, 72) else Color.rgb(241, 236, 224), alpha)
            canvas.drawRoundRect(rectF, minDim * 0.01f, minDim * 0.01f, fillPaint)
            canvas.drawRoundRect(rectF, minDim * 0.01f, minDim * 0.01f, strokePaint)

            // Heavy padlock at bottom center of shutter
            val lockCx = bx + bayW * 0.5f
            val lockCy = deckY - minDim * 0.035f
            val bounce = abs(sin(t * 2.5f + b)) * minDim * 0.006f
            strokePaint.color = applyAlpha(Color.rgb(232, 165, 72), alpha)
            strokePaint.strokeWidth = minDim * 0.008f
            canvas.drawCircle(lockCx, lockCy - minDim * 0.022f - bounce, minDim * 0.022f, strokePaint)
            rectF.set(lockCx - minDim * 0.028f, lockCy - minDim * 0.012f - bounce, lockCx + minDim * 0.028f, lockCy + minDim * 0.032f - bounce)
            fillPaint.color = applyAlpha(Color.rgb(179, 38, 30), alpha)
            canvas.drawRoundRect(rectF, minDim * 0.008f, minDim * 0.008f, fillPaint)
        }
    }

    private fun drawEduMotivation(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        // Warm sage-teal academic stage with sunlit radial glow
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(18, 62, 54), alpha), applyAlpha(Color.rgb(10, 28, 28), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val glowR = minDim * (0.34f + 0.03f * sin(t * 2.2f))
        fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 232, 165, 72)
        canvas.drawCircle(w * 0.5f, h * 0.42f, glowR, fillPaint)

        // Subtle notebook / grid horizon lines
        strokePaint.color = Color.argb((alpha * 0.14f).toInt(), 241, 236, 224)
        strokePaint.strokeWidth = 1.5f
        val step = minDim * 0.12f
        var y = step
        while (y < h) {
            canvas.drawLine(0f, y, w.toFloat(), y, strokePaint)
            y += step
        }

        // Ascending 4-step milestone staircase at lower-middle
        val baseLineY = h * 0.72f
        val startX = w * 0.16f
        val stepW = (w * 0.68f) / 4f
        for (i in 0..3) {
            val stepH = minDim * (0.07f + i * 0.055f)
            val sx = startX + i * stepW
            rectF.set(sx + 4f, baseLineY - stepH, sx + stepW - 4f, baseLineY)
            fillPaint.color = applyAlpha(if (i == 3) Color.rgb(232, 165, 72) else Color.rgb(34, 96, 84), alpha)
            canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, fillPaint)
            strokePaint.color = applyAlpha(Color.rgb(16, 26, 25), alpha)
            strokePaint.strokeWidth = minDim * 0.005f
            canvas.drawRoundRect(rectF, minDim * 0.012f, minDim * 0.012f, strokePaint)
        }
    }

    private fun drawWarHistory(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        // Archival olive-charcoal sky & radial historical sunburst
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(36, 34, 26), alpha), applyAlpha(Color.rgb(16, 18, 16), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val cx = w * 0.5f
        val cy = h * 0.44f
        // Alternating warm ochre sunburst rays
        fillPaint.color = Color.argb((alpha * 0.12f).toInt(), 232, 165, 72)
        val rays = 12
        for (i in 0 until rays) {
            val a1 = Math.toRadians((i * (360.0 / rays) + t * 8.0))
            val a2 = Math.toRadians((i * (360.0 / rays) + 12.0 + t * 8.0))
            val rad = maxOf(w, h).toFloat()
            path.reset()
            path.moveTo(cx, cy)
            path.lineTo(cx + (cos(a1) * rad).toFloat(), cy + (sin(a1) * rad).toFloat())
            path.lineTo(cx + (cos(a2) * rad).toFloat(), cy + (sin(a2) * rad).toFloat())
            path.close()
            canvas.drawPath(path, fillPaint)
        }

        // Ruined/historical skyline silhouette on bottom horizon
        val hor = h * 0.68f
        fillPaint.color = applyAlpha(Color.rgb(22, 24, 22), alpha)
        canvas.drawRect(0f, hor, w.toFloat(), h.toFloat(), fillPaint)
        for (i in 0..8) {
            val bx = i * (w / 8.5f)
            val bh = minDim * (0.08f + ((i * 23) % 14) / 100f)
            canvas.drawRect(bx, hor - bh, bx + w * 0.10f, hor, fillPaint)
        }
    }

    private fun drawEditorialEndCard(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        fillPaint.shader = cachedLinear(w, h, applyAlpha(Color.rgb(16, 26, 25), alpha), applyAlpha(Color.rgb(10, 16, 16), alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Subtle warm ochre border frame
        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 232, 165, 72)
        strokePaint.strokeWidth = minDim * 0.008f
        val pad = minDim * 0.055f
        rectF.set(pad, pad, w - pad, h - pad)
        canvas.drawRoundRect(rectF, minDim * 0.025f, minDim * 0.025f, strokePaint)

        // Concentric soft accent ring in center
        strokePaint.color = Color.argb((alpha * 0.22f).toInt(), 241, 236, 224)
        strokePaint.strokeWidth = minDim * 0.004f
        canvas.drawCircle(w * 0.5f, h * 0.46f, minDim * (0.28f + 0.02f * sin(t * 2f)), strokePaint)
    }

    private fun drawGear(canvas: Canvas, cx: Float, cy: Float, radius: Float, angleDeg: Float, col: Int) {
        canvas.save()
        canvas.translate(cx, cy)
        canvas.rotate(angleDeg)
        fillPaint.color = col
        canvas.drawCircle(0f, 0f, radius * 0.76f, fillPaint)
        val teeth = 8
        for (i in 0 until teeth) {
            canvas.save()
            canvas.rotate(i * (360f / teeth))
            rectF.set(-radius * 0.16f, -radius, radius * 0.16f, -radius * 0.68f)
            canvas.drawRoundRect(rectF, radius * 0.04f, radius * 0.04f, fillPaint)
            canvas.restore()
        }
        fillPaint.color = Color.argb((Color.alpha(col) * 0.6f).toInt(), 12, 18, 30)
        canvas.drawCircle(0f, 0f, radius * 0.30f, fillPaint)
        canvas.restore()
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val combined = (Color.alpha(argb) * alpha) / 255
        return Color.argb(combined, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
