package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.text.TextPaint
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Shared zero-allocation Canvas drawing primitives for multi-actor keyframed event reenactments
 * (vehicles, aircraft, sparks, billowing smoke, police tape, sirens, and animated stat callout pills).
 */
internal object EventReenactmentDrawHelpers {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val rectF = RectF()
    private val path = Path()

    fun easeOutCubic(t: Float): Float {
        val u = 1f - t.coerceIn(0f, 1f)
        return 1f - u * u * u
    }

    fun easeInOut(t: Float): Float {
        val c = t.coerceIn(0f, 1f)
        return c * c * (3f - 2f * c)
    }

    fun springOvershoot(t: Float): Float {
        val c = t.coerceIn(0f, 1f)
        return if (c < 0.72f) {
            val u = c / 0.72f
            1.10f * (1f - (1f - u) * (1f - u))
        } else {
            val u = (c - 0.72f) / 0.28f
            1.10f - 0.10f * u
        }
    }

    /**
     * Draws detailed 2D side-profile vehicles facing RIGHT when `facingRight == true` or LEFT when false.
     * Supports Bus, Truck/Lorry, Pickup, Auto-Rickshaw/CNG, Motorbike, and Car with headlights & rotating wheels.
     */
    fun drawVehicle(
        canvas: Canvas,
        variant: VehicleVariant,
        cx: Float,
        cy: Float,
        unitSize: Float,
        facingRight: Boolean,
        tiltDeg: Float,
        wheelAngleDeg: Float,
        headlightOn: Boolean,
        alpha: Int
    ) {
        val a = alpha.coerceIn(0, 255)
        if (a <= 4 || unitSize <= 4f) return

        canvas.save()
        canvas.translate(cx, cy)
        if (tiltDeg != 0f) canvas.rotate(tiltDeg)
        if (!facingRight) canvas.scale(-1f, 1f)

        // Headlight cone before vehicle body
        if (headlightOn) {
            val beamStart = unitSize * 0.48f
            val beamLen = unitSize * 0.85f
            path.reset()
            path.moveTo(beamStart, -unitSize * 0.04f)
            path.lineTo(beamStart + beamLen, -unitSize * 0.24f)
            path.lineTo(beamStart + beamLen, unitSize * 0.18f)
            path.close()
            fillPaint.color = Color.argb((a * 0.20f).toInt(), 254, 240, 138)
            canvas.drawPath(path, fillPaint)
        }

        // Ground shadow
        rectF.set(-unitSize * 0.56f, unitSize * 0.22f, unitSize * 0.56f, unitSize * 0.34f)
        fillPaint.color = Color.argb((a * 0.42f).toInt(), 2, 6, 12)
        canvas.drawOval(rectF, fillPaint)

        when (variant) {
            VehicleVariant.BUS -> {
                val w = unitSize * 1.15f
                val h = unitSize * 0.56f
                rectF.set(-w * 0.5f, -h * 0.65f, w * 0.5f, h * 0.28f)
                fillPaint.color = Color.argb(a, 220, 38, 38)
                canvas.drawRoundRect(rectF, unitSize * 0.10f, unitSize * 0.10f, fillPaint)
                // White lower stripe
                fillPaint.color = Color.argb(a, 248, 250, 252)
                canvas.drawRect(-w * 0.49f, -h * 0.02f, w * 0.49f, h * 0.10f, fillPaint)
                // Windows row
                fillPaint.color = Color.argb(a, 125, 211, 252)
                for (i in 0..3) {
                    val wx = -w * 0.42f + i * (w * 0.21f)
                    rectF.set(wx, -h * 0.50f, wx + w * 0.16f, -h * 0.14f)
                    canvas.drawRoundRect(rectF, unitSize * 0.03f, unitSize * 0.03f, fillPaint)
                }
                // Windshield
                rectF.set(w * 0.38f, -h * 0.52f, w * 0.50f, -h * 0.08f)
                canvas.drawRoundRect(rectF, unitSize * 0.04f, unitSize * 0.04f, fillPaint)
                drawWheel(canvas, -w * 0.30f, h * 0.28f, unitSize * 0.13f, wheelAngleDeg, a)
                drawWheel(canvas, w * 0.30f, h * 0.28f, unitSize * 0.13f, wheelAngleDeg, a)
            }
            VehicleVariant.TRUCK -> {
                val w = unitSize * 1.18f
                val h = unitSize * 0.58f
                // Cargo container
                rectF.set(-w * 0.52f, -h * 0.68f, w * 0.14f, h * 0.18f)
                fillPaint.color = Color.argb(a, 37, 99, 235)
                canvas.drawRoundRect(rectF, unitSize * 0.05f, unitSize * 0.05f, fillPaint)
                // Container ribs
                strokePaint.color = Color.argb((a * 0.45f).toInt(), 191, 219, 254)
                strokePaint.strokeWidth = (unitSize * 0.025f).coerceAtLeast(1.5f)
                for (i in 1..3) {
                    val rx = -w * 0.52f + i * (w * 0.165f)
                    canvas.drawLine(rx, -h * 0.62f, rx, h * 0.12f, strokePaint)
                }
                // Truck cab
                rectF.set(w * 0.17f, -h * 0.50f, w * 0.50f, h * 0.22f)
                fillPaint.color = Color.argb(a, 245, 158, 11)
                canvas.drawRoundRect(rectF, unitSize * 0.07f, unitSize * 0.07f, fillPaint)
                // Cab window
                rectF.set(w * 0.24f, -h * 0.42f, w * 0.47f, -h * 0.16f)
                fillPaint.color = Color.argb(a, 186, 230, 253)
                canvas.drawRoundRect(rectF, unitSize * 0.03f, unitSize * 0.03f, fillPaint)
                // Chassis bar
                fillPaint.color = Color.argb(a, 30, 41, 59)
                canvas.drawRect(-w * 0.50f, h * 0.16f, w * 0.48f, h * 0.26f, fillPaint)
                drawWheel(canvas, -w * 0.34f, h * 0.28f, unitSize * 0.135f, wheelAngleDeg, a)
                drawWheel(canvas, -w * 0.14f, h * 0.28f, unitSize * 0.135f, wheelAngleDeg, a)
                drawWheel(canvas, w * 0.34f, h * 0.28f, unitSize * 0.135f, wheelAngleDeg, a)
            }
            VehicleVariant.PICKUP -> {
                val w = unitSize * 0.96f
                val h = unitSize * 0.46f
                // Rear bed
                rectF.set(-w * 0.48f, -h * 0.18f, w * 0.04f, h * 0.22f)
                fillPaint.color = Color.argb(a, 14, 165, 233)
                canvas.drawRoundRect(rectF, unitSize * 0.04f, unitSize * 0.04f, fillPaint)
                // Cab
                rectF.set(w * 0.02f, -h * 0.56f, w * 0.46f, h * 0.24f)
                fillPaint.color = Color.argb(a, 56, 189, 248)
                canvas.drawRoundRect(rectF, unitSize * 0.07f, unitSize * 0.07f, fillPaint)
                rectF.set(w * 0.12f, -h * 0.46f, w * 0.41f, -h * 0.14f)
                fillPaint.color = Color.argb(a, 224, 242, 254)
                canvas.drawRoundRect(rectF, unitSize * 0.03f, unitSize * 0.03f, fillPaint)
                drawWheel(canvas, -w * 0.28f, h * 0.26f, unitSize * 0.12f, wheelAngleDeg, a)
                drawWheel(canvas, w * 0.28f, h * 0.26f, unitSize * 0.12f, wheelAngleDeg, a)
            }
            VehicleVariant.AUTO_RICKSHAW -> {
                val w = unitSize * 0.72f
                val h = unitSize * 0.48f
                // Canopy body (green CNG / battery auto)
                path.reset()
                path.moveTo(-w * 0.45f, h * 0.20f)
                path.lineTo(-w * 0.42f, -h * 0.48f)
                path.lineTo(w * 0.24f, -h * 0.48f)
                path.lineTo(w * 0.46f, 0f)
                path.lineTo(w * 0.46f, h * 0.20f)
                path.close()
                fillPaint.color = Color.argb(a, 16, 185, 129)
                canvas.drawPath(path, fillPaint)
                // Roof cap
                rectF.set(-w * 0.44f, -h * 0.56f, w * 0.26f, -h * 0.40f)
                fillPaint.color = Color.argb(a, 250, 204, 21)
                canvas.drawRoundRect(rectF, unitSize * 0.04f, unitSize * 0.04f, fillPaint)
                // Passenger cutout
                rectF.set(-w * 0.24f, -h * 0.36f, w * 0.16f, 0f)
                fillPaint.color = Color.argb(a, 15, 23, 42)
                canvas.drawRoundRect(rectF, unitSize * 0.04f, unitSize * 0.04f, fillPaint)
                drawWheel(canvas, -w * 0.26f, h * 0.25f, unitSize * 0.105f, wheelAngleDeg, a)
                drawWheel(canvas, w * 0.28f, h * 0.25f, unitSize * 0.105f, wheelAngleDeg, a)
            }
            VehicleVariant.MOTORBIKE -> {
                val w = unitSize * 0.66f
                val h = unitSize * 0.42f
                drawWheel(canvas, -w * 0.30f, h * 0.22f, unitSize * 0.115f, wheelAngleDeg, a)
                drawWheel(canvas, w * 0.32f, h * 0.22f, unitSize * 0.115f, wheelAngleDeg, a)
                strokePaint.color = Color.argb(a, 249, 115, 22)
                strokePaint.strokeWidth = (unitSize * 0.06f).coerceAtLeast(2.5f)
                canvas.drawLine(-w * 0.28f, h * 0.18f, -w * 0.02f, -h * 0.14f, strokePaint)
                canvas.drawLine(-w * 0.02f, -h * 0.14f, w * 0.28f, h * 0.18f, strokePaint)
                canvas.drawLine(w * 0.14f, -h * 0.32f, w * 0.30f, h * 0.18f, strokePaint)
                // Fuel tank
                rectF.set(-w * 0.08f, -h * 0.30f, w * 0.18f, -h * 0.08f)
                fillPaint.color = Color.argb(a, 239, 68, 68)
                canvas.drawRoundRect(rectF, unitSize * 0.05f, unitSize * 0.05f, fillPaint)
            }
            VehicleVariant.CAR -> {
                val w = unitSize * 0.90f
                val h = unitSize * 0.44f
                rectF.set(-w * 0.48f, -h * 0.12f, w * 0.48f, h * 0.24f)
                fillPaint.color = Color.argb(a, 148, 163, 184)
                canvas.drawRoundRect(rectF, unitSize * 0.08f, unitSize * 0.08f, fillPaint)
                path.reset()
                path.moveTo(-w * 0.32f, -h * 0.10f)
                path.lineTo(-w * 0.18f, -h * 0.48f)
                path.lineTo(w * 0.18f, -h * 0.48f)
                path.lineTo(w * 0.34f, -h * 0.10f)
                path.close()
                fillPaint.color = Color.argb(a, 226, 232, 240)
                canvas.drawPath(path, fillPaint)
                drawWheel(canvas, -w * 0.28f, h * 0.26f, unitSize * 0.11f, wheelAngleDeg, a)
                drawWheel(canvas, w * 0.28f, h * 0.26f, unitSize * 0.11f, wheelAngleDeg, a)
            }
        }
        canvas.restore()
    }

    private fun drawWheel(canvas: Canvas, x: Float, y: Float, r: Float, angleDeg: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        canvas.drawCircle(x, y, r, fillPaint)
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        canvas.drawCircle(x, y, r * 0.54f, fillPaint)
        strokePaint.color = Color.argb(alpha, 30, 41, 59)
        strokePaint.strokeWidth = (r * 0.18f).coerceAtLeast(1.2f)
        val rad = Math.toRadians(angleDeg.toDouble())
        canvas.drawLine(
            x - (cos(rad) * r * 0.46f).toFloat(),
            y - (sin(rad) * r * 0.46f).toFloat(),
            x + (cos(rad) * r * 0.46f).toFloat(),
            y + (sin(rad) * r * 0.46f).toFloat(),
            strokePaint
        )
    }

    fun drawImpactBurst(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        maxRadius: Float,
        localProgress: Float,
        alpha: Int
    ) {
        if (localProgress !in 0.0f..1.0f) return
        val fade = (1f - localProgress).coerceIn(0f, 1f)
        val a = (alpha * fade).toInt().coerceIn(0, 255)
        if (a <= 4) return

        // Expanding shockwave ring
        strokePaint.color = Color.argb(a, 251, 146, 60)
        strokePaint.strokeWidth = (maxRadius * 0.07f * (1f - localProgress * 0.6f)).coerceAtLeast(2f)
        canvas.drawCircle(cx, cy, maxRadius * (0.25f + 0.85f * easeOutCubic(localProgress)), strokePaint)

        // Bright core flash
        fillPaint.color = Color.argb(a, 254, 240, 138)
        canvas.drawCircle(cx, cy, maxRadius * 0.22f * (1f - localProgress * 0.5f), fillPaint)

        // Flying radial sparks
        strokePaint.color = Color.argb(a, 253, 224, 71)
        strokePaint.strokeWidth = (maxRadius * 0.035f).coerceAtLeast(1.5f)
        for (i in 0..9) {
            val ang = (i * 36.0 + 18.0) * PI / 180.0
            val r0 = maxRadius * (0.18f + localProgress * 0.55f)
            val r1 = r0 + maxRadius * 0.28f * (1f - localProgress * 0.5f)
            canvas.drawLine(
                cx + (cos(ang) * r0).toFloat(),
                cy + (sin(ang) * r0).toFloat(),
                cx + (cos(ang) * r1).toFloat(),
                cy + (sin(ang) * r1).toFloat(),
                strokePaint
            )
        }
    }

    fun drawAnimatedStatCallout(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        maxWidth: Float,
        minDim: Float,
        headlineText: String,
        statBadge: String,
        subTag: String,
        accentColor: Int,
        popProgress: Float,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val scale = springOvershoot(popProgress.coerceIn(0f, 1f))
        val a = (alpha * (popProgress / 0.25f).coerceIn(0f, 1f)).toInt().coerceIn(0, 255)
        if (a <= 4) return

        val safeCy = if (canvas.height > canvas.width && canvas.height > 0) {
            val factZone = SafeZones9x16.factCardZone.scaledTo(canvas.width, canvas.height)
            cy.coerceIn(factZone.top + minDim * 0.05f, factZone.bottom - minDim * 0.05f)
        } else {
            cy
        }

        canvas.save()
        canvas.translate(cx, safeCy)
        canvas.scale(scale, scale)

        val badgeFontSize = (minDim * 0.044f).coerceIn(14f, 44f)
        val titleFontSize = (minDim * 0.030f).coerceIn(11f, 30f)

        val primaryDisplay = statBadge.ifBlank { headlineText }
        textPaint.typeface = if (primaryDisplay.any { it in '\u0980'..'\u09FF' }) bengaliFace else headlineFace
        textPaint.textSize = badgeFontSize
        var measured = textPaint.measureText(primaryDisplay)
        val capW = maxWidth * 0.84f
        if (measured > capW && measured > 1f) {
            textPaint.textSize *= (capW / measured)
            measured = capW
        }

        val hasSubLine = statBadge.isNotBlank() && headlineText.isNotBlank() && statBadge != headlineText
        val boxW = maxOf(measured + minDim * 0.09f, minDim * 0.42f).coerceAtMost(maxWidth * 0.94f)
        val boxH = if (hasSubLine) (textPaint.textSize * 2.45f) else (textPaint.textSize * 1.72f)

        // Elevated dark broadcast glass pill with colored accent bar
        rectF.set(-boxW * 0.5f, -boxH * 0.5f, boxW * 0.5f, boxH * 0.5f)
        fillPaint.color = Color.argb((a * 0.92f).toInt(), 11, 16, 26)
        canvas.drawRoundRect(rectF, boxH * 0.24f, boxH * 0.24f, fillPaint)

        strokePaint.color = Color.argb((a * 0.88f).toInt(), Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
        strokePaint.strokeWidth = (minDim * 0.005f).coerceIn(1.8f, 4f)
        canvas.drawRoundRect(rectF, boxH * 0.24f, boxH * 0.24f, strokePaint)

        // Left crimson/accent indicator strip
        fillPaint.color = Color.argb(a, Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
        rectF.set(-boxW * 0.5f, -boxH * 0.5f, -boxW * 0.5f + (minDim * 0.015f).coerceAtLeast(5f), boxH * 0.5f)
        canvas.drawRoundRect(rectF, boxH * 0.14f, boxH * 0.14f, fillPaint)

        // Main stat / casualty line
        textPaint.color = Color.argb(a, 255, 255, 255)
        val mainY = if (hasSubLine) -boxH * 0.07f else (textPaint.textSize * 0.34f)
        canvas.drawText(primaryDisplay, minDim * 0.006f, mainY, textPaint)

        // Secondary headline context line
        if (hasSubLine) {
            textPaint.typeface = if (headlineText.any { it in '\u0980'..'\u09FF' }) bengaliFace else headlineFace
            textPaint.textSize = titleFontSize
            val subW = textPaint.measureText(headlineText)
            if (subW > capW && subW > 1f) textPaint.textSize *= (capW / subW)
            textPaint.color = Color.argb(a, 253, 224, 71)
            canvas.drawText(headlineText, minDim * 0.006f, boxH * 0.33f, textPaint)
        }

        // Top-left micro subTag chip
        if (subTag.isNotBlank()) {
            textPaint.typeface = bengaliFace
            textPaint.textSize = (minDim * 0.020f).coerceIn(9f, 20f)
            val tagW = textPaint.measureText(subTag) + minDim * 0.036f
            val tagH = textPaint.textSize * 1.48f
            rectF.set(-boxW * 0.44f, -boxH * 0.5f - tagH * 0.65f, -boxW * 0.44f + tagW, -boxH * 0.5f + tagH * 0.35f)
            fillPaint.color = Color.argb(a, Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
            canvas.drawRoundRect(rectF, tagH * 0.3f, tagH * 0.3f, fillPaint)
            textPaint.color = Color.argb(a, 255, 255, 255)
            canvas.drawText(subTag, rectF.centerX(), rectF.centerY() + textPaint.textSize * 0.33f, textPaint)
        }

        canvas.restore()
    }

    fun drawSirenBeacon(canvas: Canvas, cx: Float, cy: Float, radius: Float, localMs: Long, alpha: Int) {
        val phase = ((localMs / 240L) % 2L).toInt()
        val col = if (phase == 0) Color.rgb(239, 68, 68) else Color.rgb(59, 130, 246)
        fillPaint.color = Color.argb((alpha * 0.24f).toInt(), Color.red(col), Color.green(col), Color.blue(col))
        canvas.drawCircle(cx, cy, radius * 2.1f, fillPaint)
        fillPaint.color = Color.argb(alpha, Color.red(col), Color.green(col), Color.blue(col))
        canvas.drawCircle(cx, cy, radius * 0.72f, fillPaint)
    }
}
