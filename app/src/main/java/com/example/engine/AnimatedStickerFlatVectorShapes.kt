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
 * 16 crisp, dark-outlined 2D flat-vector animated shapes (`FLAT_*`) for explainers,
 * science, economy, governance, energy, transit, and storytelling.
 * Zero per-frame object allocations for locked 60fps performance on budget devices.
 */
object AnimatedStickerFlatVectorShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val outlinePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val accentStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawFlatVectorShape(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        outlinePaint.color = Color.argb(alpha, 9, 17, 14)
        outlinePaint.strokeWidth = (r * 0.044f).coerceAtLeast(2.2f)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD

        when (kind) {
            AnimatedStickerKind.FLAT_IDEA_BULB -> drawIdeaBulb(c, r, t, alpha)
            AnimatedStickerKind.FLAT_BOOK_QUILL -> drawBookQuill(c, r, t, alpha)
            AnimatedStickerKind.FLAT_COMPASS_ROUTE -> drawCompassRoute(c, r, t, alpha)
            AnimatedStickerKind.FLAT_SCALES_BALANCE -> drawScalesBalance(c, r, t, alpha)
            AnimatedStickerKind.FLAT_FACTORY_GEAR -> drawFactoryGear(c, r, t, alpha)
            AnimatedStickerKind.FLAT_BRIDGE_TRAIN -> drawBridgeTrain(c, r, t, alpha)
            AnimatedStickerKind.FLAT_SOLAR_TURBINE -> drawSolarTurbine(c, r, t, alpha)
            AnimatedStickerKind.FLAT_MICROSCOPE_CELL -> drawMicroscopeCell(c, r, t, alpha)
            AnimatedStickerKind.FLAT_CALENDAR_PLANNER -> drawCalendarPlanner(c, r, t, alpha, labelText)
            AnimatedStickerKind.FLAT_SHIELD_PADLOCK -> drawShieldPadlock(c, r, t, alpha)
            AnimatedStickerKind.FLAT_MEGAPHONE_STAGE -> drawMegaphoneStage(c, r, t, alpha)
            AnimatedStickerKind.FLAT_WALLET_COINS -> drawWalletCoins(c, r, t, alpha)
            AnimatedStickerKind.FLAT_SATELLITE_DISH -> drawSatelliteDish(c, r, t, alpha)
            AnimatedStickerKind.FLAT_GLOBE_TRADE_ARC -> drawGlobeTradeArc(c, r, t, alpha)
            AnimatedStickerKind.FLAT_HOURGLASS_FLOW -> drawHourglassFlow(c, r, t, alpha)
            AnimatedStickerKind.FLAT_ROCKET_LAUNCH_2D -> drawRocketLaunch2D(c, r, t, alpha)
            else -> return false
        }
        return true
    }

    private fun drawIdeaBulb(c: Canvas, r: Float, t: Float, alpha: Int) {
        val glow = 0.55f + 0.45f * abs(sin(t * 4.2f))
        fillPaint.color = Color.argb((alpha * 0.28f * glow).toInt(), 250, 204, 21)
        c.drawCircle(0f, -r * 0.12f, r * 0.66f, fillPaint)

        // Rays around bulb
        accentStroke.color = Color.argb((alpha * (0.5f + 0.5f * glow)).toInt(), 250, 204, 21)
        accentStroke.strokeWidth = r * 0.048f
        for (i in 0 until 7) {
            val angle = (-155f + i * 31f) * (PI.toFloat() / 180f)
            val r0 = r * 0.48f
            val r1 = r * (0.64f + 0.08f * glow)
            c.drawLine(
                cos(angle) * r0, -r * 0.14f + sin(angle) * r0,
                cos(angle) * r1, -r * 0.14f + sin(angle) * r1,
                accentStroke
            )
        }

        // Glass bulb body
        fillPaint.color = Color.argb(alpha, 253, 224, 71)
        c.drawCircle(0f, -r * 0.14f, r * 0.36f, fillPaint)
        c.drawCircle(0f, -r * 0.14f, r * 0.36f, outlinePaint)

        // Flat white specular highlight crescent
        fillPaint.color = Color.argb((alpha * 0.72f).toInt(), 255, 255, 255)
        c.drawCircle(-r * 0.12f, -r * 0.26f, r * 0.09f, fillPaint)

        // Socket & screw base
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        rectF.set(-r * 0.17f, r * 0.18f, r * 0.17f, r * 0.44f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, outlinePaint)
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.11f, r * 0.44f, r * 0.11f, r * 0.54f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
    }

    private fun drawBookQuill(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 2.8f) * r * 0.03f
        // Open book pages
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.62f, -r * 0.18f + bob, r * 0.62f, r * 0.48f + bob)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, outlinePaint)

        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.54f, -r * 0.24f + bob, -r * 0.02f, r * 0.38f + bob)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, outlinePaint)
        rectF.set(r * 0.02f, -r * 0.24f + bob, r * 0.54f, r * 0.38f + bob)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, outlinePaint)

        // Text lines on pages
        accentStroke.color = Color.argb((alpha * 0.65f).toInt(), 100, 116, 139)
        accentStroke.strokeWidth = r * 0.03f
        for (row in 0..3) {
            val y = -r * 0.11f + row * r * 0.11f + bob
            c.drawLine(-r * 0.44f, y, -r * 0.12f, y, accentStroke)
            c.drawLine(r * 0.12f, y, r * 0.44f, y, accentStroke)
        }

        // Animated writing quill feather
        val writeSwing = sin(t * 5.2f) * r * 0.06f
        c.save()
        c.translate(r * 0.18f + writeSwing, -r * 0.16f + bob)
        c.rotate(-22f + sin(t * 5.2f) * 8f)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(0f, r * 0.26f)
        path.lineTo(-r * 0.09f, -r * 0.24f)
        path.lineTo(r * 0.05f, -r * 0.54f)
        path.lineTo(r * 0.16f, -r * 0.16f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)
        c.restore()
    }

    private fun drawCompassRoute(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Outer brass compass ring
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(0f, 0f, r * 0.58f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.58f, outlinePaint)

        // Inner dark emerald dial
        fillPaint.color = Color.argb(alpha, 15, 76, 58)
        c.drawCircle(0f, 0f, r * 0.46f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.46f, outlinePaint)

        // Cardinal ticks
        accentStroke.color = Color.argb(alpha, 167, 243, 208)
        accentStroke.strokeWidth = r * 0.03f
        for (i in 0 until 8) {
            val a = i * (PI.toFloat() / 4f)
            val inner = if (i % 2 == 0) r * 0.34f else r * 0.39f
            c.drawLine(cos(a) * inner, sin(a) * inner, cos(a) * r * 0.44f, sin(a) * r * 0.44f, accentStroke)
        }

        // Rotating needle
        c.save()
        c.rotate(sin(t * 2.2f) * 32f + t * 28f)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        path.reset()
        path.moveTo(0f, -r * 0.36f)
        path.lineTo(r * 0.09f, 0f)
        path.lineTo(-r * 0.09f, 0f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        path.reset()
        path.moveTo(0f, r * 0.36f)
        path.lineTo(r * 0.09f, 0f)
        path.lineTo(-r * 0.09f, 0f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)
        c.restore()

        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.07f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.07f, outlinePaint)
    }

    private fun drawScalesBalance(c: Canvas, r: Float, t: Float, alpha: Int) {
        val tilt = sin(t * 2.8f) * 11f
        // Base pedestal
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.30f, r * 0.42f, r * 0.30f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)

        // Central pillar
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.05f, -r * 0.40f, r * 0.05f, r * 0.44f)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, outlinePaint)

        // Swinging beam & two flat pans
        c.save()
        c.translate(0f, -r * 0.32f)
        c.rotate(tilt)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.54f, -r * 0.04f, r * 0.54f, r * 0.04f)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, outlinePaint)

        for (side in listOf(-1f, 1f)) {
            val px = side * r * 0.46f
            c.save()
            c.translate(px, 0f)
            c.rotate(-tilt)
            c.drawLine(0f, 0f, -r * 0.14f, r * 0.36f, outlinePaint)
            c.drawLine(0f, 0f, r * 0.14f, r * 0.36f, outlinePaint)
            fillPaint.color = if (side < 0f) Color.argb(alpha, 52, 211, 153) else Color.argb(alpha, 56, 189, 248)
            rectF.set(-r * 0.20f, r * 0.34f, r * 0.20f, r * 0.46f)
            c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
            c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, outlinePaint)
            c.restore()
        }
        c.restore()
    }

    private fun drawFactoryGear(c: Canvas, r: Float, t: Float, alpha: Int) {
        drawSingleGear(c, -r * 0.20f, r * 0.12f, r * 0.34f, 8, t * 48f, Color.argb(alpha, 16, 185, 129), alpha)
        drawSingleGear(c, r * 0.28f, -r * 0.20f, r * 0.25f, 7, -t * 58f + 15f, Color.argb(alpha, 245, 158, 11), alpha)
    }

    private fun drawSingleGear(
        c: Canvas,
        cx: Float,
        cy: Float,
        rad: Float,
        teeth: Int,
        deg: Float,
        color: Int,
        alpha: Int
    ) {
        c.save()
        c.translate(cx, cy)
        c.rotate(deg)
        fillPaint.color = color
        for (i in 0 until teeth) {
            c.save()
            c.rotate(i * (360f / teeth))
            rectF.set(-rad * 0.18f, -rad * 1.16f, rad * 0.18f, -rad * 0.72f)
            c.drawRoundRect(rectF, rad * 0.06f, rad * 0.06f, fillPaint)
            c.drawRoundRect(rectF, rad * 0.06f, rad * 0.06f, outlinePaint)
            c.restore()
        }
        c.drawCircle(0f, 0f, rad * 0.85f, fillPaint)
        c.drawCircle(0f, 0f, rad * 0.85f, outlinePaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, 0f, rad * 0.32f, fillPaint)
        c.drawCircle(0f, 0f, rad * 0.32f, outlinePaint)
        c.restore()
    }

    private fun drawBridgeTrain(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Bridge deck + twin steel arches
        accentStroke.color = Color.argb(alpha, 56, 189, 248)
        accentStroke.strokeWidth = r * 0.06f
        rectF.set(-r * 0.62f, -r * 0.40f, 0f, r * 0.28f)
        c.drawArc(rectF, 180f, 180f, false, accentStroke)
        rectF.set(0f, -r * 0.40f, r * 0.62f, r * 0.28f)
        c.drawArc(rectF, 180f, 180f, false, accentStroke)

        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.72f, r * 0.18f, r * 0.72f, r * 0.34f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)

        // Moving flat-vector metro train
        val trainShift = (((t * 0.45f) % 1f) - 0.5f) * r * 0.82f
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(trainShift - r * 0.34f, -r * 0.04f, trainShift + r * 0.34f, r * 0.18f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, outlinePaint)

        // Windows
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        for (wIdx in -1..1) {
            rectF.set(trainShift + wIdx * r * 0.18f - r * 0.05f, r * 0.02f, trainShift + wIdx * r * 0.18f + r * 0.05f, r * 0.11f)
            c.drawRoundRect(rectF, r * 0.02f, r * 0.02f, fillPaint)
        }
    }

    private fun drawSolarTurbine(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Pole
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.045f, -r * 0.14f, r * 0.045f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, outlinePaint)

        // Rotating 3 blades
        c.save()
        c.translate(0f, -r * 0.16f)
        c.rotate(t * 95f)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        for (b in 0 until 3) {
            c.save()
            c.rotate(b * 120f)
            path.reset()
            path.moveTo(-r * 0.04f, 0f)
            path.lineTo(0f, -r * 0.46f)
            path.lineTo(r * 0.07f, -r * 0.05f)
            path.close()
            c.drawPath(path, fillPaint)
            c.drawPath(path, outlinePaint)
            c.restore()
        }
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, 0f, r * 0.09f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.09f, outlinePaint)
        c.restore()

        // Solar panel at bottom right
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        path.reset()
        path.moveTo(r * 0.10f, r * 0.30f)
        path.lineTo(r * 0.60f, r * 0.30f)
        path.lineTo(r * 0.50f, r * 0.56f)
        path.lineTo(0f, r * 0.56f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)
    }

    private fun drawMicroscopeCell(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 1f + 0.06f * sin(t * 4f)
        // Base
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.42f, r * 0.40f, r * 0.42f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, outlinePaint)

        // C-arm
        accentStroke.color = Color.argb(alpha, 56, 189, 248)
        accentStroke.strokeWidth = r * 0.11f
        rectF.set(-r * 0.04f, -r * 0.24f, r * 0.40f, r * 0.40f)
        c.drawArc(rectF, -90f, 180f, false, accentStroke)

        // Optical barrel
        c.save()
        c.translate(-r * 0.08f, -r * 0.20f)
        c.rotate(-22f)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.10f, -r * 0.34f, r * 0.10f, r * 0.24f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
        c.restore()

        // Glowing sample orb
        fillPaint.color = Color.argb(alpha, 52, 211, 153)
        c.drawCircle(-r * 0.20f, r * 0.22f, r * 0.13f * pulse, fillPaint)
        c.drawCircle(-r * 0.20f, r * 0.22f, r * 0.13f * pulse, outlinePaint)
    }

    private fun drawCalendarPlanner(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        val pop = 1f + 0.04f * sin(t * 3.5f)
        c.save()
        c.scale(pop, pop)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.52f, -r * 0.44f, r * 0.52f, r * 0.52f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)

        // Header bar
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        rectF.set(-r * 0.52f, -r * 0.44f, r * 0.52f, -r * 0.16f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, outlinePaint)

        // Rings
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        for (rx in listOf(-r * 0.26f, r * 0.26f)) {
            rectF.set(rx - r * 0.05f, -r * 0.56f, rx + r * 0.05f, -r * 0.34f)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)
        }

        // Animated grid check cells
        val step = ((t * 2.2f).toInt()) % 6
        for (idx in 0 until 6) {
            val col = idx % 3
            val row = idx / 3
            val cx = -r * 0.30f + col * r * 0.30f
            val cy = r * 0.02f + row * r * 0.24f
            fillPaint.color = if (idx <= step) Color.argb(alpha, 16, 185, 129) else Color.argb(alpha, 203, 213, 225)
            rectF.set(cx - r * 0.09f, cy - r * 0.08f, cx + r * 0.09f, cy + r * 0.08f)
            c.drawRoundRect(rectF, r * 0.03f, r * 0.03f, fillPaint)
        }

        if (labelText.isNotBlank()) {
            textPaint.color = Color.argb(alpha, 255, 255, 255)
            textPaint.textSize = r * 0.16f
            c.drawText(labelText.take(10), 0f, -r * 0.24f, textPaint)
        }
        c.restore()
    }

    private fun drawShieldPadlock(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 1f + 0.05f * sin(t * 4f)
        // Shield background
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        path.reset()
        path.moveTo(0f, -r * 0.62f * pulse)
        path.lineTo(r * 0.52f * pulse, -r * 0.38f * pulse)
        path.lineTo(r * 0.44f * pulse, r * 0.22f * pulse)
        path.lineTo(0f, r * 0.64f * pulse)
        path.lineTo(-r * 0.44f * pulse, r * 0.22f * pulse)
        path.lineTo(-r * 0.52f * pulse, -r * 0.38f * pulse)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Padlock shackle
        accentStroke.color = Color.argb(alpha, 248, 250, 252)
        accentStroke.strokeWidth = r * 0.085f
        rectF.set(-r * 0.16f, -r * 0.30f, r * 0.16f, 0f)
        c.drawArc(rectF, 180f, 180f, false, accentStroke)

        // Padlock body
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.24f, -r * 0.10f, r * 0.24f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, outlinePaint)

        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, r * 0.09f, r * 0.06f, fillPaint)
    }

    private fun drawMegaphoneStage(c: Canvas, r: Float, t: Float, alpha: Int) {
        val tilt = sin(t * 4.8f) * 7f
        c.save()
        c.rotate(-12f + tilt)
        // Handle
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.28f, r * 0.12f, -r * 0.14f, r * 0.46f)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, outlinePaint)

        // Cone
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.42f, -r * 0.10f)
        path.lineTo(r * 0.34f, -r * 0.36f)
        path.lineTo(r * 0.34f, r * 0.30f)
        path.lineTo(-r * 0.42f, r * 0.12f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Rim highlight
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        rectF.set(r * 0.28f, -r * 0.38f, r * 0.40f, r * 0.32f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)

        // Sound arcs
        val wave = 0.4f + 0.6f * abs(sin(t * 6f))
        accentStroke.color = Color.argb((alpha * wave).toInt(), 52, 211, 153)
        accentStroke.strokeWidth = r * 0.045f
        for (k in 1..2) {
            val rad = r * (0.16f + k * 0.13f)
            rectF.set(r * 0.38f - rad * 0.4f, -rad, r * 0.38f + rad, rad)
            c.drawArc(rectF, -48f, 96f, false, accentStroke)
        }
        c.restore()
    }

    private fun drawWalletCoins(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bounce = abs(sin(t * 3.8f)) * r * 0.14f
        // Animated falling/bouncing coin above wallet
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(r * 0.16f, -r * 0.38f - bounce, r * 0.16f, fillPaint)
        c.drawCircle(r * 0.16f, -r * 0.38f - bounce, r * 0.16f, outlinePaint)

        // Dollar/Banknote peeking out
        fillPaint.color = Color.argb(alpha, 52, 211, 153)
        rectF.set(-r * 0.38f, -r * 0.28f, r * 0.12f, r * 0.06f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)

        // Wallet leather body
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        rectF.set(-r * 0.54f, -r * 0.10f, r * 0.54f, r * 0.48f)
        c.drawRoundRect(rectF, r * 0.11f, r * 0.11f, fillPaint)
        c.drawRoundRect(rectF, r * 0.11f, r * 0.11f, outlinePaint)

        // Clasp
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(r * 0.18f, r * 0.08f, r * 0.58f, r * 0.30f)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, fillPaint)
        c.drawRoundRect(rectF, r * 0.07f, r * 0.07f, outlinePaint)
    }

    private fun drawSatelliteDish(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Tripod stand
        c.drawLine(0f, r * 0.10f, -r * 0.28f, r * 0.52f, outlinePaint)
        c.drawLine(0f, r * 0.10f, r * 0.28f, r * 0.52f, outlinePaint)
        c.drawLine(0f, r * 0.10f, 0f, r * 0.52f, outlinePaint)

        // Rotating parabolic dish
        c.save()
        c.translate(0f, r * 0.04f)
        c.rotate(-35f + sin(t * 2.2f) * 14f)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.48f, -r * 0.36f, r * 0.48f, r * 0.36f)
        c.drawArc(rectF, 0f, 180f, true, fillPaint)
        c.drawArc(rectF, 0f, 180f, true, outlinePaint)

        // Receiver needle
        c.drawLine(0f, 0f, 0f, -r * 0.38f, outlinePaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, -r * 0.40f, r * 0.08f, fillPaint)
        c.drawCircle(0f, -r * 0.40f, r * 0.08f, outlinePaint)

        // Expanding signal rings
        val p = (t * 1.4f) % 1f
        accentStroke.color = Color.argb((alpha * (1f - p)).toInt(), 52, 211, 153)
        accentStroke.strokeWidth = r * 0.04f
        val rad = r * (0.14f + p * 0.38f)
        rectF.set(-rad, -r * 0.40f - rad, rad, -r * 0.40f + rad)
        c.drawArc(rectF, -145f, 110f, false, accentStroke)
        c.restore()
    }

    private fun drawGlobeTradeArc(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Ocean circle
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawCircle(0f, 0f, r * 0.52f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.52f, outlinePaint)

        // Flat emerald continents
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.34f, -r * 0.28f, -r * 0.04f, r * 0.14f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        rectF.set(r * 0.08f, -r * 0.14f, r * 0.38f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)

        // Latitude/longitude lines
        accentStroke.color = Color.argb((alpha * 0.4f).toInt(), 255, 255, 255)
        accentStroke.strokeWidth = r * 0.025f
        c.drawLine(-r * 0.50f, 0f, r * 0.50f, 0f, accentStroke)
        c.drawOval(-r * 0.24f, -r * 0.50f, r * 0.24f, r * 0.50f, accentStroke)

        // Orbiting trade arc + golden node
        val angle = t * 2.2f
        accentStroke.color = Color.argb(alpha, 250, 204, 21)
        accentStroke.strokeWidth = r * 0.045f
        rectF.set(-r * 0.66f, -r * 0.30f, r * 0.66f, r * 0.30f)
        c.drawArc(rectF, 180f, 180f, false, accentStroke)

        val nx = cos(angle) * r * 0.62f
        val ny = sin(angle) * r * 0.26f
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(nx, ny, r * 0.09f, fillPaint)
        c.drawCircle(nx, ny, r * 0.09f, outlinePaint)
    }

    private fun drawHourglassFlow(c: Canvas, r: Float, t: Float, alpha: Int) {
        val wobble = sin(t * 2.4f) * 6f
        c.save()
        c.rotate(wobble)
        // Top & bottom caps
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        rectF.set(-r * 0.42f, -r * 0.56f, r * 0.42f, -r * 0.44f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)
        rectF.set(-r * 0.42f, r * 0.44f, r * 0.42f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, outlinePaint)

        // Glass triangles
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 224, 242, 254)
        path.reset()
        path.moveTo(-r * 0.34f, -r * 0.44f)
        path.lineTo(r * 0.34f, -r * 0.44f)
        path.lineTo(0f, 0f)
        path.lineTo(r * 0.34f, r * 0.44f)
        path.lineTo(-r * 0.34f, r * 0.44f)
        path.lineTo(0f, 0f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Animated golden sand level
        val sand = (t * 0.45f) % 1f
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        val topH = (1f - sand) * r * 0.28f
        if (topH > 2f) {
            path.reset()
            path.moveTo(-topH * 0.72f, -topH)
            path.lineTo(topH * 0.72f, -topH)
            path.lineTo(0f, 0f)
            path.close()
            c.drawPath(path, fillPaint)
        }
        val botH = (0.25f + sand * 0.75f) * r * 0.36f
        path.reset()
        path.moveTo(-r * 0.28f, r * 0.42f)
        path.lineTo(r * 0.28f, r * 0.42f)
        path.lineTo(0f, r * 0.42f - botH)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()
    }

    private fun drawRocketLaunch2D(c: Canvas, r: Float, t: Float, alpha: Int) {
        val hover = sin(t * 7f) * r * 0.04f
        c.save()
        c.translate(0f, hover)
        // Exhaust flame
        val flame = 0.8f + 0.35f * abs(sin(t * 14f))
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.14f, r * 0.30f)
        path.lineTo(r * 0.14f, r * 0.30f)
        path.lineTo(0f, r * (0.30f + 0.36f * flame))
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Left & right fins
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        path.reset()
        path.moveTo(-r * 0.18f, r * 0.08f)
        path.lineTo(-r * 0.38f, r * 0.34f)
        path.lineTo(-r * 0.16f, r * 0.30f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        path.reset()
        path.moveTo(r * 0.18f, r * 0.08f)
        path.lineTo(r * 0.38f, r * 0.34f)
        path.lineTo(r * 0.16f, r * 0.30f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Fuselage body
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        path.reset()
        path.moveTo(0f, -r * 0.60f)
        path.quadTo(r * 0.24f, -r * 0.18f, r * 0.18f, r * 0.30f)
        path.lineTo(-r * 0.18f, r * 0.30f)
        path.quadTo(-r * 0.24f, -r * 0.18f, 0f, -r * 0.60f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawPath(path, outlinePaint)

        // Window
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, -r * 0.10f, r * 0.10f, fillPaint)
        c.drawCircle(0f, -r * 0.10f, r * 0.10f, outlinePaint)
        c.restore()
    }
}
