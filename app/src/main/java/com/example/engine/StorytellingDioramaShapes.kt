package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Cinema-grade "Show, Don't Tell" procedural 2D/2.5D animated storytelling dioramas.
 * Pure Canvas (0KB offline assets, zero per-frame allocations) delivering animated visual
 * metaphors for news, documentary, economy, diplomacy, fact-checking, transit, and comic explainers.
 */
object StorytellingDioramaShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        textAlign = Paint.Align.CENTER
    }
    private val rect = RectF()
    private val path = Path()
    private val dashEffect = DashPathEffect(floatArrayOf(10f, 8f), 0f)

    fun drawStoryDiorama(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        val tf = typeface ?: Typeface.DEFAULT_BOLD
        return when (kind) {
            AnimatedStickerKind.STORY_BANK_MONEY_FLOW -> {
                drawBankMoneyFlow(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_SOURCE_STAMP_STACK -> {
                drawSourceStampStack(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_MAP_MULTI_PIN -> {
                drawMapMultiPin(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_TIMELINE_CLOCK_SPARK -> {
                drawTimelineClockSpark(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_SUMMIT_DELEGATES -> {
                drawSummitDelegates(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_SHUTTER_CLOSED_LOCK -> {
                drawShutterClosedLock(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_ROAD_BARRICADE_BUS -> {
                drawRoadBarricadeBus(c, r, t, alpha, labelText, tf)
                true
            }
            AnimatedStickerKind.STORY_COMIC_CLASH_BUBBLE -> {
                drawComicClashBubble(c, r, t, alpha, labelText, tf)
                true
            }
            else -> false
        }
    }

    private fun aColor(alpha: Int, rgb: Int, mul: Float = 1f): Int {
        val a = (alpha * mul).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
    }

    private fun drawStagePlate(c: Canvas, r: Float, alpha: Int, bgRgb: Int, borderRgb: Int) {
        rect.set(-r * 1.18f, -r * 0.86f, r * 1.18f, r * 0.86f)
        fillPaint.color = aColor(alpha, bgRgb, 0.92f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.pathEffect = null
        strokePaint.color = aColor(alpha, borderRgb, 0.72f)
        strokePaint.strokeWidth = (r * 0.032f).coerceAtLeast(2f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, strokePaint)
    }

    private fun toBanglaDigits(input: String): String {
        val out = StringBuilder(input.length)
        for (ch in input) {
            out.append(
                when (ch) {
                    in '0'..'9' -> ('০'.code + (ch - '0')).toChar()
                    else -> ch
                }
            )
        }
        return out.toString()
    }

    /**
     * 1. STORY_BANK_MONEY_FLOW:
     * Bank building + citizen wallet + animated currency bills flowing and splitting across curved streams.
     */
    private fun drawBankMoneyFlow(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(11, 23, 38), Color.rgb(34, 197, 94))

        // Left: Citizen + Wallet
        val cxLeft = -r * 0.68f
        fillPaint.color = aColor(alpha, Color.rgb(56, 189, 248))
        c.drawCircle(cxLeft, -r * 0.24f, r * 0.14f, fillPaint)
        rect.set(cxLeft - r * 0.20f, -r * 0.06f, cxLeft + r * 0.20f, r * 0.34f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fillPaint)
        // Wallet badge under citizen
        rect.set(cxLeft - r * 0.22f, r * 0.24f, cxLeft + r * 0.22f, r * 0.50f)
        fillPaint.color = aColor(alpha, Color.rgb(245, 158, 11))
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        c.drawCircle(cxLeft + r * 0.10f, r * 0.37f, r * 0.04f, fillPaint)

        // Right: Classical Bank Building
        val cxRight = r * 0.66f
        // Pediment roof
        path.reset()
        path.moveTo(cxRight - r * 0.34f, -r * 0.22f)
        path.lineTo(cxRight, -r * 0.52f)
        path.lineTo(cxRight + r * 0.34f, -r * 0.22f)
        path.close()
        fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        c.drawPath(path, fillPaint)
        // Columns
        fillPaint.color = aColor(alpha, Color.rgb(226, 232, 240))
        for (i in -1..1) {
            val colX = cxRight + i * r * 0.18f
            rect.set(colX - r * 0.045f, -r * 0.20f, colX + r * 0.045f, r * 0.28f)
            c.drawRoundRect(rect, r * 0.02f, r * 0.02f, fillPaint)
        }
        // Base plinth
        rect.set(cxRight - r * 0.34f, r * 0.28f, cxRight + r * 0.34f, r * 0.42f)
        fillPaint.color = aColor(alpha, Color.rgb(148, 163, 184))
        c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fillPaint)

        // Center: Two curved animated currency flow streams (top green inflow, bottom amber split)
        strokePaint.color = aColor(alpha, Color.rgb(74, 222, 128), 0.70f)
        strokePaint.strokeWidth = (r * 0.035f).coerceAtLeast(2f)
        strokePaint.pathEffect = dashEffect
        path.reset()
        path.moveTo(-r * 0.38f, -r * 0.10f)
        path.quadTo(0f, -r * 0.48f, r * 0.28f, -r * 0.08f)
        c.drawPath(path, strokePaint)

        strokePaint.color = aColor(alpha, Color.rgb(251, 146, 60), 0.72f)
        path.reset()
        path.moveTo(r * 0.28f, r * 0.14f)
        path.quadTo(0f, r * 0.50f, -r * 0.38f, r * 0.22f)
        c.drawPath(path, strokePaint)
        strokePaint.pathEffect = null

        // Moving banknote chips along the streams
        for (i in 0..2) {
            val p = ((t * 0.65f + i * 0.33f) % 1f)
            val x1 = -r * 0.36f + p * r * 0.64f
            val y1 = -r * 0.09f - sin(p * PI.toFloat()) * r * 0.26f
            rect.set(x1 - r * 0.11f, y1 - r * 0.065f, x1 + r * 0.11f, y1 + r * 0.065f)
            fillPaint.color = aColor(alpha, Color.rgb(34, 197, 94))
            c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fillPaint)
            textPaint.typeface = tf
            textPaint.textSize = r * 0.11f
            textPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
            c.drawText("৳", x1, y1 + r * 0.04f, textPaint)

            val p2 = ((t * 0.58f + i * 0.33f + 0.15f) % 1f)
            val x2 = r * 0.28f - p2 * r * 0.64f
            val y2 = r * 0.18f + sin(p2 * PI.toFloat()) * r * 0.22f
            fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21))
            c.drawCircle(x2, y2, r * 0.065f, fillPaint)
        }

        // Bottom caption chip
        val badge = labelText.ifBlank { "ব্যাংক ও টাকার প্রবাহ" }.take(18)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.135f
        textPaint.color = aColor(alpha, Color.rgb(226, 232, 240))
        c.drawText(toBanglaDigits(badge), 0f, r * 0.72f, textPaint)
    }

    /**
     * 2. STORY_SOURCE_STAMP_STACK:
     * 3 stacked dark editorial source verification cards + slamming angled crimson rubber stamp.
     */
    private fun drawSourceStampStack(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(15, 23, 42), Color.rgb(239, 68, 68))

        val cardColors = intArrayOf(Color.rgb(59, 130, 246), Color.rgb(245, 158, 11), Color.rgb(16, 185, 129))
        val cardIcons = arrayOf("✓", "★", "◉")
        for (i in 0..2) {
            val phase = ((t * 1.4f - i * 0.16f).coerceIn(0f, 1f))
            val slideX = (1f - phase) * r * 0.35f
            val yTop = -r * 0.62f + i * r * 0.44f
            rect.set(-r * 0.94f + slideX, yTop, r * 0.94f + slideX, yTop + r * 0.35f)
            fillPaint.color = aColor(alpha, Color.rgb(30, 41, 59), 0.95f)
            c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fillPaint)
            strokePaint.color = aColor(alpha, cardColors[i], 0.85f)
            strokePaint.strokeWidth = (r * 0.024f).coerceAtLeast(1.8f)
            c.drawRoundRect(rect, r * 0.08f, r * 0.08f, strokePaint)

            // Source emblem dot
            val iconCx = -r * 0.70f + slideX
            val iconCy = yTop + r * 0.175f
            fillPaint.color = aColor(alpha, cardColors[i])
            c.drawCircle(iconCx, iconCy, r * 0.11f, fillPaint)
            textPaint.typeface = tf
            textPaint.textSize = r * 0.13f
            textPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
            c.drawText(cardIcons[i], iconCx, iconCy + r * 0.045f, textPaint)

            // Animated redaction/verification bars
            val barFill = 0.55f + 0.35f * abs(sin(t * 1.8f + i))
            fillPaint.color = aColor(alpha, Color.rgb(226, 232, 240), 0.82f)
            rect.set(-r * 0.50f + slideX, yTop + r * 0.08f, -r * 0.50f + slideX + r * 1.25f * barFill, yTop + r * 0.15f)
            c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fillPaint)
            fillPaint.color = aColor(alpha, Color.rgb(148, 163, 184), 0.55f)
            rect.set(-r * 0.50f + slideX, yTop + r * 0.21f, -r * 0.50f + slideX + r * 0.88f, yTop + r * 0.27f)
            c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fillPaint)
        }

        // Angled red rubber stamp slam
        val stampCycle = (t * 0.85f) % 1f
        val slamScale = if (stampCycle < 0.18f) 1.55f - (stampCycle / 0.18f) * 0.55f else 1.0f + 0.03f * sin(t * 5f)
        c.save()
        c.translate(r * 0.22f, r * 0.12f)
        c.rotate(-14f)
        c.scale(slamScale, slamScale)
        rect.set(-r * 0.58f, -r * 0.22f, r * 0.58f, r * 0.22f)
        fillPaint.color = aColor(alpha, Color.rgb(127, 29, 29), 0.86f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(248, 113, 113))
        strokePaint.strokeWidth = (r * 0.045f).coerceAtLeast(3f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, strokePaint)
        val stampLabel = labelText.ifBlank { "নিশ্চিত তথ্য" }.take(12)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.17f
        textPaint.color = aColor(alpha, Color.rgb(254, 226, 226))
        c.drawText(stampLabel, 0f, r * 0.06f, textPaint)
        c.restore()
    }

    /**
     * 3. STORY_MAP_MULTI_PIN:
     * Dark tactical blueprint map grid with pulsing danger epicenter + 4 dropping red location pins + dotted route.
     */
    private fun drawMapMultiPin(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(10, 22, 34), Color.rgb(56, 189, 248))

        // Subtle blueprint grid inside stage
        strokePaint.color = aColor(alpha, Color.rgb(56, 189, 248), 0.18f)
        strokePaint.strokeWidth = 1.5f
        for (i in -3..3) {
            val gx = i * r * 0.34f
            c.drawLine(gx, -r * 0.78f, gx, r * 0.78f, strokePaint)
        }
        for (j in -2..2) {
            val gy = j * r * 0.34f
            c.drawLine(-r * 1.10f, gy, r * 1.10f, gy, strokePaint)
        }

        // Stylized land contour polygon
        path.reset()
        path.moveTo(-r * 0.85f, -r * 0.22f)
        path.lineTo(-r * 0.32f, -r * 0.56f)
        path.lineTo(r * 0.45f, -r * 0.44f)
        path.lineTo(r * 0.86f, r * 0.08f)
        path.lineTo(r * 0.34f, r * 0.48f)
        path.lineTo(-r * 0.55f, r * 0.42f)
        path.close()
        fillPaint.color = aColor(alpha, Color.rgb(30, 58, 95), 0.72f)
        c.drawPath(path, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(56, 189, 248), 0.60f)
        strokePaint.strokeWidth = 2.2f
        c.drawPath(path, strokePaint)

        // Pulsing radar wave at focal point
        val pulseR = ((t * 0.75f) % 1f) * r * 0.58f
        val pulseAlpha = ((1f - (pulseR / (r * 0.58f))) * 0.8f).coerceIn(0f, 1f)
        strokePaint.color = aColor(alpha, Color.rgb(239, 68, 68), pulseAlpha)
        strokePaint.strokeWidth = 3f
        c.drawCircle(r * 0.10f, -r * 0.04f, pulseR, strokePaint)

        val pins = arrayOf(
            floatArrayOf(-r * 0.52f, -r * 0.12f),
            floatArrayOf(-r * 0.12f, -r * 0.34f),
            floatArrayOf(r * 0.12f, -r * 0.02f),
            floatArrayOf(r * 0.54f, r * 0.18f)
        )

        // Dotted tactical route connecting pins
        strokePaint.color = aColor(alpha, Color.rgb(250, 204, 21), 0.85f)
        strokePaint.strokeWidth = (r * 0.026f).coerceAtLeast(2f)
        strokePaint.pathEffect = dashEffect
        path.reset()
        path.moveTo(pins[0][0], pins[0][1])
        for (i in 1 until pins.size) path.lineTo(pins[i][0], pins[i][1])
        c.drawPath(path, strokePaint)
        strokePaint.pathEffect = null

        // Animated bobbing teardrop pins
        for (i in pins.indices) {
            val bob = -abs(sin(t * 3.4f + i * 0.85f)) * r * 0.09f
            val px = pins[i][0]
            val py = pins[i][1] + bob
            // Ground shadow
            fillPaint.color = aColor(alpha, Color.rgb(0, 0, 0), 0.40f)
            c.drawOval(px - r * 0.07f, pins[i][1] - r * 0.02f, px + r * 0.07f, pins[i][1] + r * 0.03f, fillPaint)
            // Pin body
            path.reset()
            path.moveTo(px, py)
            path.cubicTo(px - r * 0.14f, py - r * 0.18f, px - r * 0.12f, py - r * 0.34f, px, py - r * 0.34f)
            path.cubicTo(px + r * 0.12f, py - r * 0.34f, px + r * 0.14f, py - r * 0.18f, px, py)
            path.close()
            fillPaint.color = aColor(alpha, if (i == 2) Color.rgb(239, 68, 68) else Color.rgb(249, 115, 22))
            c.drawPath(path, fillPaint)
            fillPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
            c.drawCircle(px, py - r * 0.22f, r * 0.045f, fillPaint)
        }

        // Label badge
        val locText = labelText.ifBlank { "ঘটনাস্থল মানচিত্র" }.take(16)
        rect.set(-r * 0.72f, r * 0.50f, r * 0.72f, r * 0.76f)
        fillPaint.color = aColor(alpha, Color.rgb(15, 23, 42), 0.92f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fillPaint)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.135f
        textPaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        c.drawText(locText, 0f, r * 0.68f, textPaint)
    }

    /**
     * 4. STORY_TIMELINE_CLOCK_SPARK:
     * Cause box -> animated dashed flow arrow -> rising red sparkline graph + ticking golden clock.
     */
    private fun drawTimelineClockSpark(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(15, 19, 32), Color.rgb(250, 204, 21))

        // Top Cause Header Card
        rect.set(-r * 0.92f, -r * 0.68f, r * 0.92f, -r * 0.28f)
        fillPaint.color = aColor(alpha, Color.rgb(30, 41, 59))
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(250, 204, 21), 0.80f)
        strokePaint.strokeWidth = 2f
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, strokePaint)
        val header = toBanglaDigits(labelText.ifBlank { "সময়ের সাথে বৃদ্ধি" }.take(16))
        textPaint.typeface = tf
        textPaint.textSize = r * 0.145f
        textPaint.color = aColor(alpha, Color.rgb(254, 240, 138))
        c.drawText(header, 0f, -r * 0.43f, textPaint)

        // Animated downward cause->effect arrow
        val arrowDrop = sin(t * 5.0f) * r * 0.03f
        strokePaint.color = aColor(alpha, Color.rgb(248, 113, 113))
        strokePaint.strokeWidth = (r * 0.04f).coerceAtLeast(2.5f)
        c.drawLine(0f, -r * 0.24f, 0f, -r * 0.02f + arrowDrop, strokePaint)
        path.reset()
        path.moveTo(-r * 0.09f, -r * 0.08f + arrowDrop)
        path.lineTo(0f, r * 0.02f + arrowDrop)
        path.lineTo(r * 0.09f, -r * 0.08f + arrowDrop)
        c.drawPath(path, strokePaint)

        // Bottom-Left: Rising red sparkline chart
        rect.set(-r * 0.94f, r * 0.06f, r * 0.16f, r * 0.70f)
        fillPaint.color = aColor(alpha, Color.rgb(23, 30, 46))
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fillPaint)
        val ptsX = floatArrayOf(-r * 0.82f, -r * 0.62f, -r * 0.40f, -r * 0.18f, r * 0.04f)
        val ptsY = floatArrayOf(r * 0.58f, r * 0.50f, r * 0.53f, r * 0.30f, r * 0.16f)
        val drawProgress = ((t * 0.55f) % 1.25f).coerceIn(0.15f, 1f)
        val maxIdx = (drawProgress * (ptsX.size - 1)).toInt().coerceIn(1, ptsX.lastIndex)
        strokePaint.color = aColor(alpha, Color.rgb(239, 68, 68))
        strokePaint.strokeWidth = (r * 0.042f).coerceAtLeast(3f)
        path.reset()
        path.moveTo(ptsX[0], ptsY[0])
        for (i in 1..maxIdx) path.lineTo(ptsX[i], ptsY[i])
        c.drawPath(path, strokePaint)
        val pulseDot = r * (0.065f + 0.02f * sin(t * 7f))
        fillPaint.color = aColor(alpha, Color.rgb(248, 113, 113))
        c.drawCircle(ptsX[maxIdx], ptsY[maxIdx], pulseDot, fillPaint)

        // Bottom-Right: Ticking Golden Clock
        val clkX = r * 0.60f
        val clkY = r * 0.38f
        val clkR = r * 0.30f
        fillPaint.color = aColor(alpha, Color.rgb(30, 41, 59))
        c.drawCircle(clkX, clkY, clkR, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        strokePaint.strokeWidth = (r * 0.036f).coerceAtLeast(2.4f)
        c.drawCircle(clkX, clkY, clkR, strokePaint)
        // Minute & second hands
        val minAngle = (t * 0.65f) - PI.toFloat() / 2f
        val secAngle = (t * 4.5f) - PI.toFloat() / 2f
        strokePaint.color = aColor(alpha, Color.rgb(255, 255, 255))
        strokePaint.strokeWidth = (r * 0.032f).coerceAtLeast(2f)
        c.drawLine(clkX, clkY, clkX + cos(minAngle) * clkR * 0.58f, clkY + sin(minAngle) * clkR * 0.58f, strokePaint)
        strokePaint.color = aColor(alpha, Color.rgb(239, 68, 68))
        strokePaint.strokeWidth = (r * 0.022f).coerceAtLeast(1.5f)
        c.drawLine(clkX, clkY, clkX + cos(secAngle) * clkR * 0.78f, clkY + sin(secAngle) * clkR * 0.78f, strokePaint)
        fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        c.drawCircle(clkX, clkY, r * 0.035f, fillPaint)
    }

    /**
     * 5. STORY_SUMMIT_DELEGATES:
     * Domed parliament/palace + sliding bilateral delegate cards with flags + "বৈঠক" seal.
     */
    private fun drawSummitDelegates(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(12, 26, 46), Color.rgb(250, 204, 21))

        // Golden aura behind dome
        fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21), 0.16f + 0.06f * sin(t * 3f))
        c.drawCircle(0f, -r * 0.28f, r * 0.46f, fillPaint)

        // Domed Parliament / Capitol silhouette
        rect.set(-r * 0.34f, -r * 0.58f, r * 0.34f, -r * 0.02f)
        fillPaint.color = aColor(alpha, Color.rgb(226, 232, 240))
        c.drawArc(rect, 180f, 180f, true, fillPaint)
        // Dome spire
        strokePaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        strokePaint.strokeWidth = 3f
        c.drawLine(0f, -r * 0.58f, 0f, -r * 0.74f, strokePaint)
        // Building body
        rect.set(-r * 0.60f, -r * 0.30f, r * 0.60f, r * 0.02f)
        fillPaint.color = aColor(alpha, Color.rgb(203, 213, 225))
        c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(30, 41, 59))
        for (i in -2..2) {
            val wx = i * r * 0.20f
            rect.set(wx - r * 0.05f, -r * 0.22f, wx + r * 0.05f, -r * 0.04f)
            c.drawRoundRect(rect, r * 0.02f, r * 0.02f, fillPaint)
        }

        // Two sliding bilateral delegate cards
        val slide = min(1f, (t * 0.9f) % 2.4f)
        val offset = (1f - slide) * r * 0.24f
        // Left Card (Emerald flag accent)
        rect.set(-r * 0.98f - offset, r * 0.12f, -r * 0.12f - offset, r * 0.66f)
        fillPaint.color = aColor(alpha, Color.rgb(6, 78, 59))
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(239, 68, 68))
        c.drawCircle(-r * 0.55f - offset, r * 0.39f, r * 0.13f, fillPaint)

        // Right Card (Royal blue/gold flag accent)
        rect.set(r * 0.12f + offset, r * 0.12f, r * 0.98f + offset, r * 0.66f)
        fillPaint.color = aColor(alpha, Color.rgb(30, 58, 138))
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        c.drawCircle(r * 0.55f + offset, r * 0.39f, r * 0.13f, fillPaint)

        // Center golden "বৈঠক" seal pill
        val sealScale = 1f + 0.06f * sin(t * 4.5f)
        c.save()
        c.translate(0f, r * 0.39f)
        c.scale(sealScale, sealScale)
        rect.set(-r * 0.30f, -r * 0.15f, r * 0.30f, r * 0.15f)
        fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21))
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, fillPaint)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.15f
        textPaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        c.drawText(labelText.ifBlank { "শীর্ষ বৈঠক" }.take(8), 0f, r * 0.055f, textPaint)
        c.restore()
    }

    /**
     * 6. STORY_SHUTTER_CLOSED_LOCK:
     * Storefront awning + sliding metal shutters pulling down + padlock + red "বন্ধ" stamp.
     */
    private fun drawShutterClosedLock(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(24, 24, 34), Color.rgb(239, 68, 68))

        // Shop outer frame
        rect.set(-r * 0.84f, -r * 0.56f, r * 0.84f, r * 0.56f)
        fillPaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fillPaint)

        // Striped red-white awning at top
        val stripes = 6
        val stripeW = (r * 1.68f) / stripes
        for (i in 0 until stripes) {
            val sx = -r * 0.84f + i * stripeW
            rect.set(sx, -r * 0.62f, sx + stripeW, -r * 0.34f)
            fillPaint.color = aColor(alpha, if (i % 2 == 0) Color.rgb(220, 38, 38) else Color.rgb(248, 250, 252))
            c.drawRect(rect, fillPaint)
        }

        // Animated metal shutter rolling down
        val shutterProgress = (0.35f + 0.65f * abs(sin(t * 0.9f))).coerceIn(0.45f, 1f)
        val shutterBottom = -r * 0.34f + shutterProgress * r * 0.90f
        rect.set(-r * 0.80f, -r * 0.34f, r * 0.80f, shutterBottom)
        fillPaint.color = aColor(alpha, Color.rgb(100, 116, 139))
        c.drawRect(rect, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(51, 65, 85))
        strokePaint.strokeWidth = 2.5f
        var slatY = -r * 0.22f
        while (slatY < shutterBottom - r * 0.04f) {
            c.drawLine(-r * 0.80f, slatY, r * 0.80f, slatY, strokePaint)
            slatY += r * 0.14f
        }

        // Heavy Golden Padlock at bottom center
        val lockY = r * 0.36f
        strokePaint.color = aColor(alpha, Color.rgb(226, 232, 240))
        strokePaint.strokeWidth = (r * 0.055f).coerceAtLeast(3.5f)
        rect.set(-r * 0.13f, lockY - r * 0.24f, r * 0.13f, lockY + r * 0.02f)
        c.drawArc(rect, 180f, 180f, false, strokePaint)
        rect.set(-r * 0.20f, lockY - r * 0.06f, r * 0.20f, lockY + r * 0.28f)
        fillPaint.color = aColor(alpha, Color.rgb(245, 158, 11))
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        c.drawCircle(0f, lockY + r * 0.10f, r * 0.05f, fillPaint)

        // Pulsing angled crimson "বন্ধ" stamp
        c.save()
        c.translate(0f, -r * 0.02f)
        c.rotate(-10f)
        val sc = 1f + 0.05f * sin(t * 5.2f)
        c.scale(sc, sc)
        rect.set(-r * 0.44f, -r * 0.18f, r * 0.44f, r * 0.18f)
        fillPaint.color = aColor(alpha, Color.rgb(185, 28, 28), 0.90f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(254, 202, 202))
        strokePaint.strokeWidth = 3f
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, strokePaint)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.18f
        textPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
        c.drawText(labelText.ifBlank { "বন্ধ" }.take(10), 0f, r * 0.065f, textPaint)
        c.restore()
    }

    /**
     * 7. STORY_ROAD_BARRICADE_BUS:
     * Halted ambulance with flashing red/blue beacon + striped road barricade + crossed-out bus signpost.
     */
    private fun drawRoadBarricadeBus(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(17, 24, 39), Color.rgb(245, 158, 11))

        // Asphalt road
        rect.set(-r * 1.12f, r * 0.28f, r * 1.12f, r * 0.72f)
        fillPaint.color = aColor(alpha, Color.rgb(31, 41, 55))
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(250, 204, 21), 0.75f)
        for (i in -2..2) {
            rect.set(i * r * 0.40f - r * 0.10f, r * 0.48f, i * r * 0.40f + r * 0.10f, r * 0.53f)
            c.drawRect(rect, fillPaint)
        }

        // Left: Halted Ambulance + flashing siren
        val ambX = -r * 0.56f
        val ambBounce = sin(t * 14f) * r * 0.012f
        rect.set(ambX - r * 0.42f, -r * 0.18f + ambBounce, ambX + r * 0.34f, r * 0.30f + ambBounce)
        fillPaint.color = aColor(alpha, Color.rgb(248, 250, 252))
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fillPaint)
        // Red medical cross
        fillPaint.color = aColor(alpha, Color.rgb(220, 38, 38))
        c.drawRect(ambX - r * 0.22f, -r * 0.02f + ambBounce, ambX - r * 0.02f, r * 0.08f + ambBounce, fillPaint)
        c.drawRect(ambX - r * 0.17f, -r * 0.08f + ambBounce, ambX - r * 0.07f, r * 0.14f + ambBounce, fillPaint)
        // Windshield
        rect.set(ambX + r * 0.08f, -r * 0.12f + ambBounce, ambX + r * 0.30f, r * 0.08f + ambBounce)
        fillPaint.color = aColor(alpha, Color.rgb(56, 189, 248))
        c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fillPaint)
        // Wheels
        fillPaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        c.drawCircle(ambX - r * 0.22f, r * 0.32f, r * 0.10f, fillPaint)
        c.drawCircle(ambX + r * 0.16f, r * 0.32f, r * 0.10f, fillPaint)
        // Flashing beacon
        val isRedFlash = ((t * 6f).toInt() % 2 == 0)
        val beaconColor = if (isRedFlash) Color.rgb(239, 68, 68) else Color.rgb(59, 130, 246)
        fillPaint.color = aColor(alpha, beaconColor, 0.38f)
        c.drawCircle(ambX - r * 0.06f, -r * 0.24f + ambBounce, r * 0.18f, fillPaint)
        fillPaint.color = aColor(alpha, beaconColor)
        c.drawCircle(ambX - r * 0.06f, -r * 0.24f + ambBounce, r * 0.07f, fillPaint)

        // Center: Road Barricade Sawhorse
        val barX = r * 0.18f
        strokePaint.color = aColor(alpha, Color.rgb(148, 163, 184))
        strokePaint.strokeWidth = (r * 0.045f).coerceAtLeast(3f)
        c.drawLine(barX - r * 0.22f, -r * 0.08f, barX - r * 0.28f, r * 0.36f, strokePaint)
        c.drawLine(barX + r * 0.22f, -r * 0.08f, barX + r * 0.28f, r * 0.36f, strokePaint)
        rect.set(barX - r * 0.32f, -r * 0.12f, barX + r * 0.32f, r * 0.08f)
        fillPaint.color = aColor(alpha, Color.rgb(245, 158, 11))
        c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fillPaint)
        fillPaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        for (i in -1..1) {
            c.drawRect(barX + i * r * 0.20f - r * 0.04f, -r * 0.12f, barX + i * r * 0.20f + r * 0.04f, r * 0.08f, fillPaint)
        }

        // Right: Crossed-out Bus Signpost
        val signX = r * 0.78f
        strokePaint.color = aColor(alpha, Color.rgb(203, 213, 225))
        strokePaint.strokeWidth = 3f
        c.drawLine(signX, -r * 0.24f, signX, r * 0.36f, strokePaint)
        fillPaint.color = aColor(alpha, Color.rgb(30, 58, 138))
        c.drawCircle(signX, -r * 0.38f, r * 0.22f, fillPaint)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.14f
        textPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
        c.drawText("বাস", signX, -r * 0.33f, textPaint)
        // Animated red X slash over bus sign
        strokePaint.color = aColor(alpha, Color.rgb(239, 68, 68))
        strokePaint.strokeWidth = (r * 0.055f).coerceAtLeast(3.5f)
        c.drawLine(signX - r * 0.18f, -r * 0.56f, signX + r * 0.18f, -r * 0.20f, strokePaint)
        c.drawLine(signX + r * 0.18f, -r * 0.56f, signX - r * 0.18f, -r * 0.20f, strokePaint)

        // Bottom caption
        textPaint.typeface = tf
        textPaint.textSize = r * 0.135f
        textPaint.color = aColor(alpha, Color.rgb(254, 240, 138))
        c.drawText(labelText.ifBlank { "সড়ক অবরোধ" }.take(16), 0f, -r * 0.62f, textPaint)
    }

    /**
     * 8. STORY_COMIC_CLASH_BUBBLE:
     * Explainer comic character + floating pictogram thought bubble + non-graphic comic dust-cloud whirl.
     */
    private fun drawComicClashBubble(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String, tf: Typeface) {
        drawStagePlate(c, r, alpha, Color.rgb(254, 249, 195), Color.rgb(234, 88, 12))

        // Left: Thick-outlined 2D explainer comic speaker silhouette
        val charX = -r * 0.56f
        val bob = sin(t * 4.2f) * r * 0.03f
        fillPaint.color = aColor(alpha, Color.rgb(30, 41, 59))
        c.drawCircle(charX, -r * 0.08f + bob, r * 0.19f, fillPaint)
        rect.set(charX - r * 0.26f, r * 0.14f + bob, charX + r * 0.26f, r * 0.66f + bob)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fillPaint)
        // Expressive eyes
        fillPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
        c.drawCircle(charX - r * 0.06f, -r * 0.10f + bob, r * 0.035f, fillPaint)
        c.drawCircle(charX + r * 0.06f, -r * 0.10f + bob, r * 0.035f, fillPaint)

        // Floating Thought/Speech Bubble above character
        val bubY = -r * 0.54f + cos(t * 3.8f) * r * 0.03f
        rect.set(-r * 0.96f, bubY - r * 0.22f, -r * 0.10f, bubY + r * 0.18f)
        fillPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        strokePaint.strokeWidth = (r * 0.036f).coerceAtLeast(2.5f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, strokePaint)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.17f
        textPaint.color = aColor(alpha, Color.rgb(220, 38, 38))
        c.drawText("?! ⚡", -r * 0.53f, bubY + r * 0.04f, textPaint)

        // Right: Non-graphic comic dust-cloud whirl + shock starburst
        val cloudX = r * 0.44f
        val cloudY = r * 0.08f
        val spin = t * 120f
        c.save()
        c.translate(cloudX, cloudY)
        c.rotate(spin)
        fillPaint.color = aColor(alpha, Color.rgb(226, 232, 240))
        strokePaint.color = aColor(alpha, Color.rgb(30, 41, 59))
        strokePaint.strokeWidth = (r * 0.032f).coerceAtLeast(2.2f)
        for (i in 0 until 6) {
            val ang = (i * 60.0) * PI / 180.0
            val px = (cos(ang) * r * 0.22f).toFloat()
            val py = (sin(ang) * r * 0.22f).toFloat()
            c.drawCircle(px, py, r * 0.19f, fillPaint)
            c.drawCircle(px, py, r * 0.19f, strokePaint)
        }
        c.restore()

        // Starburst comic impact badge in cloud center
        val burstSc = 1f + 0.10f * abs(sin(t * 7f))
        c.save()
        c.translate(cloudX, cloudY)
        c.scale(burstSc, burstSc)
        path.reset()
        val spikes = 10
        for (i in 0 until spikes * 2) {
            val rad = if (i % 2 == 0) r * 0.34f else r * 0.18f
            val ang = (i * PI / spikes).toFloat()
            val x = cos(ang) * rad
            val y = sin(ang) * rad
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        fillPaint.color = aColor(alpha, Color.rgb(249, 115, 22))
        c.drawPath(path, fillPaint)
        strokePaint.color = aColor(alpha, Color.rgb(15, 23, 42))
        strokePaint.strokeWidth = 2.5f
        c.drawPath(path, strokePaint)
        textPaint.typeface = tf
        textPaint.textSize = r * 0.145f
        textPaint.color = aColor(alpha, Color.rgb(255, 255, 255))
        c.drawText(labelText.ifBlank { "হৈচৈ!" }.take(8), 0f, r * 0.055f, textPaint)
        c.restore()
    }
}
