package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Renders multi-actor keyframed news event reenactments & clean Kinetic Typography Cuts (`TEXT_MOTION_CUT`)
 * at 60fps on Android Canvas with zero per-frame allocations in tight loops.
 */
object EventReenactmentRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val dashPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        pathEffect = DashPathEffect(floatArrayOf(18f, 12f), 0f)
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val layoutTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)
    private val rectF = RectF()
    private val path = Path()
    private val gradientCache = HashMap<Long, LinearGradient>(16)

    private fun getVerticalBg(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 42) xor (topCol.toLong() shl 20) xor botCol.toLong()
        return gradientCache[key] ?: LinearGradient(0f, 0f, 0f, h.toFloat(), topCol, botCol, Shader.TileMode.CLAMP).also {
            if (gradientCache.size >= 24) gradientCache.clear()
            gradientCache[key] = it
        }
    }

    fun drawEventReenactment(
        canvas: Canvas,
        w: Int,
        h: Int,
        specRaw: String,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ): Boolean {
        val spec = EventReenactmentCodec.decode(specRaw) ?: return false
        val p = progress.coerceIn(0f, 1f)
        val a = alpha.coerceIn(0, 255)
        if (a <= 2) return true

        val minDim = minOf(w, h).toFloat()
        val stageCy = if (h > w) h * SafeZones9x16.mainVisualStageZone.centerYNorm() else h * 0.42f

        when (spec.type) {
            ReenactmentType.COLLISION_CRASH -> drawCollisionScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            ReenactmentType.FIRE_ARSON_BLAST -> drawFireArsonScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            ReenactmentType.CRIME_FORENSICS -> drawCrimeForensicsScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            ReenactmentType.PROTEST_CLASH -> drawProtestClashScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            ReenactmentType.BORDER_RIVER_DRONE -> drawBorderRiverScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            ReenactmentType.AIR_WATER_DISASTER -> drawAirWaterDisasterScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            ReenactmentType.CYBER_AI_SHIELD -> drawCyberAiScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace, monoFace)
            ReenactmentType.WEALTH_MARKET_STAT -> drawWealthMarketScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace, monoFace)
            ReenactmentType.TEXT_MOTION_CUT -> drawKineticTextCutScene(canvas, w, h, minDim, stageCy, spec, p, localMs, a, bengaliFace, headlineFace)
            else -> CartoonStorySceneRenderer.drawCartoonStoryScene(
                canvas = canvas,
                w = w,
                h = h,
                minDim = minDim,
                stageCy = stageCy,
                spec = spec,
                p = p,
                localMs = localMs,
                alpha = a,
                bengaliFace = bengaliFace,
                headlineFace = headlineFace,
                monoFace = monoFace
            )
        }
        return true
    }

    private fun drawCollisionScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val leftV = runCatching { VehicleVariant.valueOf(spec.leftActor) }.getOrDefault(VehicleVariant.BUS)
        val rightV = runCatching { VehicleVariant.valueOf(spec.rightActor) }.getOrDefault(VehicleVariant.PICKUP)

        val impactT = 0.38f
        val shakeAmp = if (p in impactT..(impactT + 0.16f)) {
            val decay = 1f - ((p - impactT) / 0.16f)
            minDim * 0.018f * decay
        } else {
            0f
        }
        val shakeX = if (shakeAmp > 0f) sin(localMs * 0.14f) * shakeAmp else 0f
        val shakeY = if (shakeAmp > 0f) cos(localMs * 0.19f) * shakeAmp else 0f

        canvas.save()
        canvas.translate(shakeX, shakeY)

        // Asphalt highway band + animated lane markings
        val roadTop = stageCy + minDim * 0.02f
        val roadBot = stageCy + minDim * 0.22f
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 24, 30, 44)
        canvas.drawRect(0f, roadTop, w.toFloat(), roadBot, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        canvas.drawRect(0f, roadTop, w.toFloat(), roadTop + 3.5f, fillPaint)

        val dashShift = if (p < impactT) (localMs * 0.16f) % 60f else (impactT * 380f) % 60f
        dashPaint.color = Color.argb((alpha * 0.72f).toInt(), 226, 232, 240)
        dashPaint.strokeWidth = (minDim * 0.006f).coerceAtLeast(2.5f)
        canvas.drawLine(-dashShift, (roadTop + roadBot) * 0.5f, w.toFloat(), (roadTop + roadBot) * 0.5f, dashPaint)

        // Keyframed vehicle positions: approach -> impact -> recoil
        val approachT = (p / impactT).coerceIn(0f, 1f)
        val postT = ((p - impactT) / 0.25f).coerceIn(0f, 1f)
        val leftX = if (p < impactT) {
            w * (-0.12f + 0.51f * EventReenactmentDrawHelpers.easeInOut(approachT))
        } else {
            w * (0.39f - 0.04f * EventReenactmentDrawHelpers.easeOutCubic(postT))
        }
        val rightX = if (p < impactT) {
            w * (1.12f - 0.51f * EventReenactmentDrawHelpers.easeInOut(approachT))
        } else {
            w * (0.61f + 0.04f * EventReenactmentDrawHelpers.easeOutCubic(postT))
        }
        val leftTilt = if (p >= impactT) -7.5f * EventReenactmentDrawHelpers.easeOutCubic(postT) else 0f
        val rightTilt = if (p >= impactT) 8.5f * EventReenactmentDrawHelpers.easeOutCubic(postT) else 0f
        val wheelSpin = if (p < impactT) localMs * 0.55f else 0f
        val unit = minDim * 0.24f
        val vehicleY = roadTop - unit * 0.06f

        EventReenactmentDrawHelpers.drawVehicle(canvas, leftV, leftX, vehicleY, unit, true, leftTilt, wheelSpin, p < impactT, alpha)
        EventReenactmentDrawHelpers.drawVehicle(canvas, rightV, rightX, vehicleY, unit, false, rightTilt, -wheelSpin, p < impactT, alpha)

        if (p >= impactT) {
            EventReenactmentDrawHelpers.drawImpactBurst(
                canvas = canvas,
                cx = w * 0.50f,
                cy = vehicleY - unit * 0.10f,
                maxRadius = minDim * 0.24f,
                localProgress = ((p - impactT) / 0.34f).coerceIn(0f, 1f),
                alpha = alpha
            )
            EventReenactmentDrawHelpers.drawSirenBeacon(canvas, w * 0.84f, stageCy - minDim * 0.22f, minDim * 0.030f, localMs, alpha)
        }
        canvas.restore()

        val calloutT = ((p - 0.42f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas = canvas,
                cx = w * 0.50f,
                cy = stageCy + minDim * 0.36f,
                maxWidth = w * 0.88f,
                minDim = minDim,
                headlineText = spec.headlinePhrase,
                statBadge = spec.statBadge,
                subTag = spec.subTag,
                accentColor = Color.rgb(239, 68, 68),
                popProgress = calloutT,
                alpha = alpha,
                bengaliFace = bengaliFace,
                headlineFace = headlineFace
            )
        }
    }

    private fun drawFireArsonScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val baseY = stageCy + minDim * 0.16f
        val shopW = minDim * 0.21f
        val shopH = minDim * 0.22f
        val startX = w * 0.50f - shopW * 1.6f

        // 3 market shops / residential facade blocks
        for (i in 0..2) {
            val sx = startX + i * (shopW * 1.08f)
            rectF.set(sx, baseY - shopH, sx + shopW, baseY)
            fillPaint.color = Color.argb(alpha, 30, 41, 59)
            canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, fillPaint)
            // Corrugated shutter bars
            strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 148, 163, 184)
            strokePaint.strokeWidth = 2f
            for (r in 1..4) {
                val ry = baseY - shopH * (r * 0.18f)
                canvas.drawLine(sx + 6f, ry, sx + shopW - 6f, ry, strokePaint)
            }
        }

        // Electric pole + short-circuit spark arc on left (keyframes 0.0..0.45)
        val poleX = startX - minDim * 0.08f
        strokePaint.color = Color.argb(alpha, 100, 116, 139)
        strokePaint.strokeWidth = (minDim * 0.014f).coerceAtLeast(3f)
        canvas.drawLine(poleX, baseY, poleX, baseY - shopH * 1.45f, strokePaint)
        if (p < 0.55f && ((localMs / 90L) % 2L == 0L)) {
            strokePaint.color = Color.argb(alpha, 56, 189, 248)
            strokePaint.strokeWidth = 3f
            val sx = poleX + minDim * 0.04f
            val sy = baseY - shopH * 1.2f
            canvas.drawLine(poleX, sy, sx, sy + 16f, strokePaint)
            canvas.drawLine(sx, sy + 16f, sx + 14f, sy + 6f, strokePaint)
        }

        // Expanding fire plumes & billowing smoke
        val fireGrow = EventReenactmentDrawHelpers.easeOutCubic((p / 0.45f).coerceIn(0f, 1f))
        val hoseActive = ((p - 0.62f) / 0.38f).coerceIn(0f, 1f)
        val flameScale = (fireGrow * (1f - hoseActive * 0.38f)).coerceAtLeast(0.15f)
        val flicker = 0.90f + 0.12f * sin(localMs * 0.025f)
        for (i in 0..4) {
            val fx = w * (0.34f + i * 0.08f)
            val fRad = minDim * (0.07f + (i % 2) * 0.03f) * flameScale * flicker
            // Smoke puff above flame
            val smokeLift = ((localMs * 0.04f + i * 45f) % (minDim * 0.28f))
            fillPaint.color = Color.argb((alpha * 0.38f * (1f - smokeLift / (minDim * 0.30f))).toInt().coerceIn(0, 255), 100, 116, 139)
            canvas.drawCircle(fx + sin(smokeLift * 0.04f) * 10f, baseY - shopH - smokeLift, fRad * 0.95f, fillPaint)
            // Outer crimson flame
            fillPaint.color = Color.argb((alpha * 0.88f).toInt(), 239, 68, 68)
            canvas.drawCircle(fx, baseY - shopH * 0.85f, fRad, fillPaint)
            // Inner bright amber core
            fillPaint.color = Color.argb(alpha, 251, 191, 36)
            canvas.drawCircle(fx, baseY - shopH * 0.82f, fRad * 0.56f, fillPaint)
        }

        // Fire-hose water arc sweep from right after p > 0.62
        if (hoseActive > 0f) {
            strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 125, 211, 252)
            strokePaint.strokeWidth = (minDim * 0.015f).coerceAtLeast(3f)
            path.reset()
            path.moveTo(w * 0.88f, baseY - shopH * 0.25f)
            path.quadTo(w * 0.64f, baseY - shopH * 1.45f, w * (0.64f - 0.24f * hoseActive), baseY - shopH * 0.85f)
            canvas.drawPath(path, strokePaint)
        }

        val calloutT = ((p - 0.25f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(249, 115, 22), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawCrimeForensicsScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        // Sweeping forensic spotlight cone
        val sweepAngle = sin(p * PI.toFloat() * 2f) * 26f
        canvas.save()
        canvas.translate(w * 0.50f, stageCy - minDim * 0.34f)
        canvas.rotate(sweepAngle)
        path.reset()
        path.moveTo(0f, 0f)
        path.lineTo(-minDim * 0.34f, minDim * 0.58f)
        path.lineTo(minDim * 0.34f, minDim * 0.58f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.16f).toInt(), 56, 189, 248)
        canvas.drawPath(path, fillPaint)
        canvas.restore()

        // Unrolling diagonal POLICE LINE tape
        val tapeProg = EventReenactmentDrawHelpers.easeOutCubic((p / 0.36f).coerceIn(0f, 1f))
        canvas.save()
        canvas.translate(w * 0.50f, stageCy - minDim * 0.04f)
        canvas.rotate(-10f)
        val tapeHalfW = w * 0.58f * tapeProg
        val tapeH = minDim * 0.068f
        rectF.set(-tapeHalfW, -tapeH * 0.5f, tapeHalfW, tapeH * 0.5f)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        canvas.drawRect(rectF, fillPaint)
        if (tapeProg > 0.35f) {
            textPaint.typeface = headlineFace
            textPaint.textSize = tapeH * 0.56f
            textPaint.color = Color.argb(alpha, 15, 23, 42)
            canvas.drawText("CRIME SCENE  •  DO NOT CROSS  •  INVESTIGATION", 0f, textPaint.textSize * 0.35f, textPaint)
        }
        canvas.restore()

        // Magnifying lens + clue reticle locking on right/center
        val magX = w * (0.36f + 0.18f * EventReenactmentDrawHelpers.easeInOut(p))
        val magY = stageCy + minDim * 0.12f
        val magR = minDim * 0.095f
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 56, 189, 248)
        canvas.drawCircle(magX, magY, magR, fillPaint)
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = (minDim * 0.014f).coerceAtLeast(3f)
        canvas.drawCircle(magX, magY, magR, strokePaint)
        canvas.drawLine(magX + magR * 0.7f, magY + magR * 0.7f, magX + magR * 1.45f, magY + magR * 1.45f, strokePaint)

        EventReenactmentDrawHelpers.drawSirenBeacon(canvas, w * 0.20f, stageCy - minDim * 0.25f, minDim * 0.028f, localMs, alpha)
        EventReenactmentDrawHelpers.drawSirenBeacon(canvas, w * 0.80f, stageCy - minDim * 0.25f, minDim * 0.028f, localMs + 240L, alpha)

        val calloutT = ((p - 0.30f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(225, 29, 72), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawProtestClashScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val groundY = stageCy + minDim * 0.16f
        val surge = EventReenactmentDrawHelpers.easeInOut((p / 0.45f).coerceIn(0f, 1f))

        // Left opposing protest placards moving inward
        for (i in 0..3) {
            val px = w * (0.12f + i * 0.06f + surge * 0.12f)
            val bob = sin(localMs * 0.012f + i) * minDim * 0.018f
            fillPaint.color = Color.argb(alpha, 226, 232, 240)
            canvas.drawCircle(px, groundY - minDim * 0.11f + bob, minDim * 0.028f, fillPaint)
            rectF.set(px - minDim * 0.032f, groundY - minDim * 0.075f, px + minDim * 0.032f, groundY)
            fillPaint.color = Color.argb(alpha, 225, 29, 72)
            canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
        }

        // Right riot shield / opposing crowd
        for (i in 0..2) {
            val rx = w * (0.86f - i * 0.06f - surge * 0.10f)
            rectF.set(rx - minDim * 0.03f, groundY - minDim * 0.15f, rx + minDim * 0.03f, groundY)
            fillPaint.color = Color.argb(alpha, 37, 99, 235)
            canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
            strokePaint.color = Color.argb(alpha, 191, 219, 254)
            strokePaint.strokeWidth = 2.5f
            canvas.drawRoundRect(rectF, 8f, 8f, strokePaint)
        }

        // Arcing canister / cocktail burst + teargas cloud in center
        val arcT = ((p - 0.25f) / 0.35f).coerceIn(0f, 1f)
        if (arcT > 0f && arcT < 1f) {
            val bx = w * (0.28f + 0.22f * arcT)
            val by = groundY - minDim * 0.28f * sin(arcT * PI.toFloat()) - minDim * 0.05f
            fillPaint.color = Color.argb(alpha, 251, 146, 60)
            canvas.drawCircle(bx, by, minDim * 0.022f, fillPaint)
        }
        if (p >= 0.42f) {
            val cloudP = ((p - 0.42f) / 0.40f).coerceIn(0f, 1f)
            EventReenactmentDrawHelpers.drawImpactBurst(canvas, w * 0.50f, groundY - minDim * 0.10f, minDim * 0.20f, cloudP, alpha)
            fillPaint.color = Color.argb((alpha * 0.34f * (1f - cloudP * 0.3f)).toInt(), 226, 232, 240)
            canvas.drawCircle(w * 0.46f, groundY - minDim * 0.12f - cloudP * 24f, minDim * (0.08f + 0.08f * cloudP), fillPaint)
            canvas.drawCircle(w * 0.54f, groundY - minDim * 0.15f - cloudP * 28f, minDim * (0.07f + 0.09f * cloudP), fillPaint)
        }

        val calloutT = ((p - 0.34f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(245, 158, 11), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawBorderRiverScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val isWater = spec.leftActor == "RIVER_BARRAGE"
        if (isWater) {
            // Animated river dam / barrage gates + rising/falling water flow waves
            val waterTop = stageCy - minDim * 0.02f + minDim * 0.06f * sin(p * PI.toFloat())
            fillPaint.color = Color.argb((alpha * 0.78f).toInt(), 14, 116, 144)
            canvas.drawRect(w * 0.08f, waterTop, w * 0.92f, stageCy + minDim * 0.18f, fillPaint)
            // Dam pillars
            fillPaint.color = Color.argb(alpha, 100, 116, 139)
            for (i in 0..3) {
                val px = w * (0.18f + i * 0.20f)
                canvas.drawRect(px - minDim * 0.025f, stageCy - minDim * 0.14f, px + minDim * 0.025f, stageCy + minDim * 0.18f, fillPaint)
            }
            // Flowing wave crest
            strokePaint.color = Color.argb(alpha, 125, 211, 252)
            strokePaint.strokeWidth = 3f
            path.reset()
            for (i in 0..16) {
                val wx = w * 0.08f + (w * 0.84f) * (i / 16f)
                val wy = waterTop + sin(i * 0.9f + localMs * 0.008f) * (minDim * 0.015f)
                if (i == 0) path.moveTo(wx, wy) else path.lineTo(wx, wy)
            }
            canvas.drawPath(path, strokePaint)
        } else {
            // Border dashed fence line + flying tactical drone with sweeping scan cone
            dashPaint.color = Color.argb(alpha, 239, 68, 68)
            dashPaint.strokeWidth = (minDim * 0.008f).coerceAtLeast(3f)
            canvas.drawLine(w * 0.10f, stageCy + minDim * 0.08f, w * 0.90f, stageCy + minDim * 0.02f, dashPaint)

            val droneX = w * (0.18f + 0.64f * EventReenactmentDrawHelpers.easeInOut(p))
            val droneY = stageCy - minDim * 0.16f + sin(localMs * 0.006f) * minDim * 0.02f
            // Drone scanner cone
            path.reset()
            path.moveTo(droneX, droneY)
            path.lineTo(droneX - minDim * 0.14f, stageCy + minDim * 0.14f)
            path.lineTo(droneX + minDim * 0.14f, stageCy + minDim * 0.14f)
            path.close()
            fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 239, 68, 68)
            canvas.drawPath(path, fillPaint)
            // Drone body
            fillPaint.color = Color.argb(alpha, 226, 232, 240)
            canvas.drawRoundRect(RectF(droneX - minDim * 0.06f, droneY - minDim * 0.015f, droneX + minDim * 0.06f, droneY + minDim * 0.015f), 6f, 6f, fillPaint)
        }

        val calloutT = ((p - 0.22f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(6, 182, 212), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawAirWaterDisasterScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val isWater = spec.leftActor == "BOAT"
        val baseY = stageCy + minDim * 0.16f

        if (!isWater) {
            // Jagged mountain peaks
            path.reset()
            path.moveTo(w * 0.05f, baseY)
            path.lineTo(w * 0.28f, stageCy - minDim * 0.10f)
            path.lineTo(w * 0.50f, stageCy + minDim * 0.02f)
            path.lineTo(w * 0.72f, stageCy - minDim * 0.16f)
            path.lineTo(w * 0.95f, baseY)
            path.close()
            fillPaint.color = Color.argb((alpha * 0.82f).toInt(), 51, 65, 85)
            canvas.drawPath(path, fillPaint)

            // Descending aircraft path
            val flyT = (p / 0.58f).coerceIn(0f, 1f)
            val px = w * (0.14f + 0.42f * flyT)
            val py = stageCy - minDim * 0.22f + minDim * 0.24f * flyT
            dashPaint.color = Color.argb((alpha * 0.65f).toInt(), 248, 113, 113)
            dashPaint.strokeWidth = 2.5f
            canvas.drawLine(w * 0.14f, stageCy - minDim * 0.22f, px, py, dashPaint)

            canvas.save()
            canvas.translate(px, py)
            canvas.rotate(24f * flyT)
            fillPaint.color = Color.argb(alpha, 248, 250, 252)
            canvas.drawOval(RectF(-minDim * 0.07f, -minDim * 0.02f, minDim * 0.07f, minDim * 0.02f), fillPaint)
            canvas.restore()

            if (p >= 0.55f) {
                EventReenactmentDrawHelpers.drawImpactBurst(canvas, px, py, minDim * 0.16f, ((p - 0.55f) / 0.35f).coerceIn(0f, 1f), alpha)
            }
        } else {
            // Stormy water waves + tilting launch silhouette
            fillPaint.color = Color.argb((alpha * 0.78f).toInt(), 12, 74, 110)
            canvas.drawRect(0f, stageCy + minDim * 0.04f, w.toFloat(), baseY + minDim * 0.06f, fillPaint)
            val tilt = -22f * EventReenactmentDrawHelpers.easeInOut((p / 0.7f).coerceIn(0f, 1f))
            canvas.save()
            canvas.translate(w * 0.46f, stageCy + minDim * 0.05f)
            canvas.rotate(tilt)
            fillPaint.color = Color.argb(alpha, 226, 232, 240)
            canvas.drawRect(-minDim * 0.14f, -minDim * 0.06f, minDim * 0.14f, minDim * 0.03f, fillPaint)
            canvas.restore()
        }

        val calloutT = ((p - 0.34f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(239, 68, 68), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawCyberAiScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface,
        monoFace: Typeface
    ) {
        // Code matrix lines + scanning laser bar
        val boxL = w * 0.18f
        val boxR = w * 0.82f
        val boxT = stageCy - minDim * 0.22f
        val boxB = stageCy + minDim * 0.12f
        rectF.set(boxL, boxT, boxR, boxB)
        fillPaint.color = Color.argb((alpha * 0.75f).toInt(), 9, 18, 32)
        canvas.drawRoundRect(rectF, minDim * 0.03f, minDim * 0.03f, fillPaint)

        for (r in 0..4) {
            val ly = boxT + minDim * (0.06f + r * 0.055f)
            val lw = (boxR - boxL) * (0.45f + 0.35f * sin(r * 1.7f + 0.4f).let { abs(it) })
            fillPaint.color = if (r == 2 && p < 0.65f) {
                Color.argb(alpha, 239, 68, 68)
            } else {
                Color.argb((alpha * 0.65f).toInt(), 56, 189, 248)
            }
            canvas.drawRoundRect(RectF(boxL + 22f, ly, boxL + 22f + lw, ly + 8f), 4f, 4f, fillPaint)
        }

        // Laser scan bar sweeping vertically
        val scanY = boxT + (boxB - boxT) * ((sin(p * PI.toFloat() * 2f) * 0.5f) + 0.5f)
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        strokePaint.strokeWidth = 4f
        canvas.drawLine(boxL + 10f, scanY, boxR - 10f, scanY, strokePaint)

        // Shield core pop
        val shieldT = EventReenactmentDrawHelpers.springOvershoot(((p - 0.35f) / 0.28f).coerceIn(0f, 1f))
        if (shieldT > 0.05f) {
            fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 16, 185, 129)
            canvas.drawCircle(w * 0.74f, stageCy - minDim * 0.05f, minDim * 0.08f * shieldT, fillPaint)
            textPaint.typeface = monoFace
            textPaint.textSize = minDim * 0.030f
            textPaint.color = Color.argb(alpha, 255, 255, 255)
            canvas.drawText("AI", w * 0.74f, stageCy - minDim * 0.04f, textPaint)
        }

        val calloutT = ((p - 0.25f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(16, 185, 129), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawWealthMarketScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface,
        monoFace: Typeface
    ) {
        val chartL = w * 0.16f
        val chartR = w * 0.84f
        val chartBase = stageCy + minDim * 0.14f
        val grow = EventReenactmentDrawHelpers.easeOutCubic((p / 0.55f).coerceIn(0f, 1f))

        // Animated ascending bars + trend line
        val heights = floatArrayOf(0.24f, 0.42f, 0.58f, 0.78f, 0.96f)
        val barW = (chartR - chartL) / 7f
        for (i in heights.indices) {
            val bx = chartL + barW * (0.4f + i * 1.32f)
            val bh = minDim * 0.28f * heights[i] * grow
            fillPaint.color = if (i == heights.lastIndex) {
                Color.argb(alpha, 250, 204, 21)
            } else {
                Color.argb((alpha * 0.78f).toInt(), 56, 189, 248)
            }
            rectF.set(bx, chartBase - bh, bx + barW * 0.85f, chartBase)
            canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
        }
        strokePaint.color = Color.argb((alpha * 0.65f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = 2.5f
        canvas.drawLine(chartL, chartBase, chartR, chartBase, strokePaint)

        val calloutT = ((p - 0.28f) / 0.24f).coerceIn(0f, 1f)
        EventReenactmentDrawHelpers.drawAnimatedStatCallout(
            canvas, w * 0.50f, stageCy + minDim * 0.34f, w * 0.88f, minDim,
            spec.headlinePhrase, spec.statBadge, spec.subTag,
            Color.rgb(245, 158, 11), calloutT, alpha, bengaliFace, headlineFace
        )
    }

    private fun drawKineticTextCutScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        minDim: Float,
        stageCy: Float,
        spec: ParsedReenactmentSpec,
        p: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val enterT = EventReenactmentDrawHelpers.easeOutCubic((p / 0.28f).coerceIn(0f, 1f))
        val a = (alpha * enterT).toInt().coerceIn(0, 255)
        if (a <= 4) return

        // Sleek dark editorial typography panel kept inside SafeZones9x16.mainVisualStageZone
        val cardW = w * 0.86f
        val cardH = minOf(minDim * 0.40f, if (h > w) h * 0.25f else minDim * 0.44f)
        val cx = w * 0.50f
        val cy = stageCy
        val slideOffset = (1f - enterT) * minDim * 0.05f

        canvas.save()
        canvas.translate(0f, slideOffset)

        rectF.set(cx - cardW * 0.5f, cy - cardH * 0.5f, cx + cardW * 0.5f, cy + cardH * 0.5f)
        fillPaint.shader = getVerticalBg(
            h,
            Color.argb((a * 0.88f).toInt(), 16, 24, 39),
            Color.argb((a * 0.94f).toInt(), 9, 13, 22)
        )
        canvas.drawRoundRect(rectF, minDim * 0.045f, minDim * 0.045f, fillPaint)
        fillPaint.shader = null

        strokePaint.color = Color.argb((a * 0.55f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = (minDim * 0.004f).coerceIn(1.5f, 3.5f)
        canvas.drawRoundRect(rectF, minDim * 0.045f, minDim * 0.045f, strokePaint)

        // Animated top accent rule expanding left-to-right
        val barProg = EventReenactmentDrawHelpers.easeInOut((p / 0.45f).coerceIn(0f, 1f))
        val barLeft = rectF.left + minDim * 0.06f
        val barFullW = cardW - minDim * 0.12f
        fillPaint.color = Color.argb(a, 56, 189, 248)
        canvas.drawRoundRect(
            RectF(barLeft, rectF.top + minDim * 0.055f, barLeft + barFullW * barProg, rectF.top + minDim * 0.070f),
            4f, 4f, fillPaint
        )

        // Top badge pill (metric or speaker or topic)
        val badgeText = spec.statBadge.ifBlank { spec.subTag }
        if (badgeText.isNotBlank()) {
            textPaint.typeface = if (badgeText.any { it in '\u0980'..'\u09FF' }) bengaliFace else headlineFace
            textPaint.textSize = (minDim * 0.028f).coerceIn(11f, 28f)
            val bw = (textPaint.measureText(badgeText) + minDim * 0.06f).coerceAtMost(cardW * 0.78f)
            val bh = textPaint.textSize * 1.65f
            val pillRect = RectF(cx - bw * 0.5f, rectF.top + minDim * 0.10f, cx + bw * 0.5f, rectF.top + minDim * 0.10f + bh)
            fillPaint.color = Color.argb(a, 225, 29, 72)
            canvas.drawRoundRect(pillRect, bh * 0.32f, bh * 0.32f, fillPaint)
            textPaint.color = Color.argb(a, 255, 255, 255)
            canvas.drawText(badgeText, cx, pillRect.centerY() + textPaint.textSize * 0.34f, textPaint)
        }

        // Main wrapped kinetic phrase centered inside card
        val phrase = spec.headlinePhrase.ifBlank { "সংবাদ বিশ্লেষণ" }
        layoutTextPaint.typeface = if (phrase.any { it in '\u0980'..'\u09FF' }) bengaliFace else headlineFace
        layoutTextPaint.color = Color.argb(a, 248, 250, 252)
        layoutTextPaint.textSize = (minDim * 0.048f).coerceIn(16f, 44f)
        val textMaxW = (cardW * 0.84f).toInt().coerceAtLeast(64)
        val layout = StaticLayout.Builder
            .obtain(phrase, 0, phrase.length, layoutTextPaint, textMaxW)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(0f, 1.18f)
            .setMaxLines(3)
            .build()
        canvas.save()
        canvas.translate(cx - textMaxW * 0.5f, cy + minDim * 0.05f - layout.height * 0.5f)
        layout.draw(canvas)
        canvas.restore()

        canvas.restore()
    }
}
