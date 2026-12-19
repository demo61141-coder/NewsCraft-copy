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
import android.text.TextPaint
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * 2D Cartoon / Story-style animated event reenactment renderer.
 * Draws articulated cartoon characters, vehicles, weather, props, and kinetic story arcs
 * (start -> climax -> outcome badge) at 60fps on Android Canvas.
 */
object CartoonStorySceneRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val rectF = RectF()
    private val path = Path()

    private enum class ActorMood { SERIOUS, SHOCKED, ANGRY, HAPPY, DETERMINED }
    private enum class ActorRole { POLICE, SUSPECT, JUDGE, CITIZEN, OFFICIAL, DOCTOR, RESCUER, SHOPKEEPER }

    fun drawCartoonStoryScene(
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
    ): Boolean {
        return when (spec.type) {
            ReenactmentType.BD_DISTRICT_MAP_SPOTLIGHT -> {
                drawBdDistrictMapSpotlight(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.POLICE_ARREST_CHASE -> {
                drawPoliceArrestChaseScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.COURT_VERDICT_SCENE -> {
                drawCourtVerdictScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.ROBBERY_CRIME_ACTION -> {
                drawRobberyCrimeActionScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.BD_ADMIN_BRIEFING_SCENE -> {
                drawBdAdminBriefingScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.MARKET_PRICE_SHOCK_SCENE -> {
                drawMarketPriceShockScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace, monoFace)
                true
            }
            ReenactmentType.HOSPITAL_AMBULANCE_RESCUE -> {
                drawHospitalAmbulanceScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.FLOOD_STORM_RESCUE_SCENE -> {
                drawFloodStormRescueScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.CORRUPTION_ACC_RAID_SCENE -> {
                drawCorruptionAccRaidScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            ReenactmentType.SOCIAL_STORY_DIALOGUE -> {
                drawSocialStoryDialogueScene(canvas, w, h, minDim, stageCy, spec, p, localMs, alpha, bengaliFace, headlineFace)
                true
            }
            else -> false
        }
    }

    // -------------------------------------------------------------------------
    // Reusable Articulated 2D Cartoon Character
    // -------------------------------------------------------------------------
    private fun drawCartoonActor(
        canvas: Canvas,
        cx: Float,
        feetY: Float,
        height: Float,
        role: ActorRole,
        mood: ActorMood,
        facingRight: Boolean,
        walkCycle: Float,
        armRaise: Float,
        alpha: Int,
        handcuffed: Boolean = false
    ) {
        val dir = if (facingRight) 1f else -1f
        val headR = height * 0.165f
        val bodyH = height * 0.34f
        val legH = height * 0.32f
        val shoulderY = feetY - legH - bodyH
        val hipY = feetY - legH
        val headCy = shoulderY - headR * 1.08f
        val bob = abs(sin(walkCycle)) * height * 0.025f

        val (shirtCol, pantCol, skinCol) = when (role) {
            ActorRole.POLICE -> Triple(Color.rgb(29, 78, 216), Color.rgb(15, 23, 42), Color.rgb(241, 194, 155))
            ActorRole.SUSPECT -> Triple(Color.rgb(55, 65, 81), Color.rgb(17, 24, 39), Color.rgb(229, 179, 141))
            ActorRole.JUDGE -> Triple(Color.rgb(24, 24, 32), Color.rgb(15, 15, 22), Color.rgb(240, 196, 160))
            ActorRole.OFFICIAL -> Triple(Color.rgb(241, 245, 249), Color.rgb(30, 41, 59), Color.rgb(242, 198, 162))
            ActorRole.DOCTOR -> Triple(Color.rgb(248, 250, 252), Color.rgb(14, 116, 144), Color.rgb(245, 202, 168))
            ActorRole.RESCUER -> Triple(Color.rgb(234, 88, 12), Color.rgb(30, 41, 59), Color.rgb(236, 188, 148))
            ActorRole.SHOPKEEPER -> Triple(Color.rgb(16, 125, 92), Color.rgb(51, 65, 85), Color.rgb(235, 185, 145))
            ActorRole.CITIZEN -> Triple(Color.rgb(14, 165, 233), Color.rgb(30, 58, 138), Color.rgb(242, 196, 158))
        }

        canvas.save()
        canvas.translate(0f, -bob)

        // Ground shadow
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 0, 0, 0)
        canvas.drawOval(cx - height * 0.16f, feetY - height * 0.03f, cx + height * 0.16f, feetY + height * 0.03f, fillPaint)

        // Legs (animated stride)
        val stride = sin(walkCycle) * height * 0.14f
        strokePaint.color = applyAlpha(pantCol, alpha)
        strokePaint.strokeWidth = height * 0.075f
        canvas.drawLine(cx - height * 0.04f, hipY, cx - height * 0.04f + stride, feetY - height * 0.02f, strokePaint)
        canvas.drawLine(cx + height * 0.04f, hipY, cx + height * 0.04f - stride, feetY - height * 0.02f, strokePaint)

        // Shoes
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        canvas.drawOval(cx - height * 0.08f + stride, feetY - height * 0.045f, cx + height * 0.03f + stride, feetY + height * 0.01f, fillPaint)
        canvas.drawOval(cx - height * 0.01f - stride, feetY - height * 0.045f, cx + height * 0.10f - stride, feetY + height * 0.01f, fillPaint)

        // Torso rounded coat/shirt
        val bodyW = height * 0.22f
        rectF.set(cx - bodyW * 0.5f, shoulderY, cx + bodyW * 0.5f, hipY + height * 0.04f)
        fillPaint.color = applyAlpha(shirtCol, alpha)
        canvas.drawRoundRect(rectF, bodyW * 0.36f, bodyW * 0.36f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 15, 23, 42)
        strokePaint.strokeWidth = (height * 0.016f).coerceAtLeast(1.4f)
        canvas.drawRoundRect(rectF, bodyW * 0.36f, bodyW * 0.36f, strokePaint)

        // Role chest accent (tie / police badge / stethoscope / judge jabot)
        when (role) {
            ActorRole.POLICE -> {
                fillPaint.color = Color.argb(alpha, 250, 204, 21)
                canvas.drawCircle(cx + dir * bodyW * 0.18f, shoulderY + bodyH * 0.30f, height * 0.026f, fillPaint)
                fillPaint.color = Color.argb(alpha, 220, 38, 38)
                canvas.drawRect(cx - bodyW * 0.45f, shoulderY + bodyH * 0.05f, cx - bodyW * 0.12f, shoulderY + bodyH * 0.15f, fillPaint)
            }
            ActorRole.OFFICIAL -> {
                fillPaint.color = Color.argb(alpha, 220, 38, 38)
                path.reset()
                path.moveTo(cx, shoulderY + bodyH * 0.08f)
                path.lineTo(cx - bodyW * 0.10f, shoulderY + bodyH * 0.65f)
                path.lineTo(cx, shoulderY + bodyH * 0.80f)
                path.lineTo(cx + bodyW * 0.10f, shoulderY + bodyH * 0.65f)
                path.close()
                canvas.drawPath(path, fillPaint)
            }
            ActorRole.JUDGE -> {
                fillPaint.color = Color.argb(alpha, 248, 250, 252)
                canvas.drawRect(cx - bodyW * 0.12f, shoulderY + bodyH * 0.04f, cx + bodyW * 0.12f, shoulderY + bodyH * 0.44f, fillPaint)
            }
            ActorRole.DOCTOR -> {
                strokePaint.color = Color.argb(alpha, 220, 38, 38)
                strokePaint.strokeWidth = height * 0.024f
                val rx = cx + dir * bodyW * 0.18f
                val ry = shoulderY + bodyH * 0.32f
                canvas.drawLine(rx - height * 0.03f, ry, rx + height * 0.03f, ry, strokePaint)
                canvas.drawLine(rx, ry - height * 0.03f, rx, ry + height * 0.03f, strokePaint)
            }
            ActorRole.RESCUER -> {
                fillPaint.color = Color.argb(alpha, 250, 204, 21)
                canvas.drawRect(cx - bodyW * 0.48f, shoulderY + bodyH * 0.50f, cx + bodyW * 0.48f, shoulderY + bodyH * 0.64f, fillPaint)
            }
            else -> Unit
        }

        // Arms
        strokePaint.color = applyAlpha(shirtCol, alpha)
        strokePaint.strokeWidth = height * 0.062f
        val armSwing = sin(walkCycle + PI.toFloat()) * height * 0.10f
        if (handcuffed) {
            val handX = cx + dir * bodyW * 0.56f
            val handY = shoulderY + bodyH * 0.52f
            canvas.drawLine(cx + dir * bodyW * 0.35f, shoulderY + bodyH * 0.18f, handX, handY, strokePaint)
            canvas.drawLine(cx - dir * bodyW * 0.15f, shoulderY + bodyH * 0.24f, handX, handY, strokePaint)
            // Silver handcuffs
            strokePaint.color = Color.argb(alpha, 203, 213, 225)
            strokePaint.strokeWidth = height * 0.022f
            canvas.drawCircle(handX - height * 0.025f, handY, height * 0.032f, strokePaint)
            canvas.drawCircle(handX + height * 0.025f, handY, height * 0.032f, strokePaint)
        } else {
            val frontHandX = cx + dir * (bodyW * 0.45f + armRaise * height * 0.16f) + armSwing * 0.5f
            val frontHandY = shoulderY + bodyH * (0.62f - armRaise * 0.58f)
            val backHandX = cx - dir * bodyW * 0.48f - armSwing * 0.6f
            val backHandY = shoulderY + bodyH * (0.66f - armRaise * 0.18f)
            canvas.drawLine(cx + dir * bodyW * 0.36f, shoulderY + bodyH * 0.18f, frontHandX, frontHandY, strokePaint)
            canvas.drawLine(cx - dir * bodyW * 0.36f, shoulderY + bodyH * 0.18f, backHandX, backHandY, strokePaint)
            fillPaint.color = applyAlpha(skinCol, alpha)
            canvas.drawCircle(frontHandX, frontHandY, height * 0.034f, fillPaint)
            canvas.drawCircle(backHandX, backHandY, height * 0.032f, fillPaint)
        }

        // Head
        fillPaint.color = applyAlpha(skinCol, alpha)
        canvas.drawCircle(cx, headCy, headR, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 120, 72, 42)
        strokePaint.strokeWidth = (height * 0.015f).coerceAtLeast(1.2f)
        canvas.drawCircle(cx, headCy, headR, strokePaint)

        // Headgear / Hair
        when (role) {
            ActorRole.POLICE -> {
                fillPaint.color = Color.argb(alpha, 15, 23, 42)
                rectF.set(cx - headR * 1.05f, headCy - headR * 1.25f, cx + headR * 1.05f, headCy - headR * 0.42f)
                canvas.drawRoundRect(rectF, headR * 0.3f, headR * 0.3f, fillPaint)
                fillPaint.color = Color.argb(alpha, 30, 58, 138)
                canvas.drawRect(cx - headR * 0.95f, headCy - headR * 0.56f, cx + headR * 1.25f * dir.coerceAtLeast(0.8f), headCy - headR * 0.36f, fillPaint)
                fillPaint.color = Color.argb(alpha, 250, 204, 21)
                canvas.drawCircle(cx + dir * headR * 0.18f, headCy - headR * 0.84f, headR * 0.16f, fillPaint)
            }
            ActorRole.SUSPECT -> {
                // Dark ski mask / cap
                fillPaint.color = Color.argb(alpha, 17, 24, 39)
                canvas.drawArc(cx - headR * 1.04f, headCy - headR * 1.06f, cx + headR * 1.04f, headCy + headR * 0.65f, 180f, 180f, true, fillPaint)
                fillPaint.color = Color.argb(alpha, 17, 24, 39)
                canvas.drawRect(cx - headR * 0.96f, headCy - headR * 0.24f, cx + headR * 0.96f, headCy + headR * 0.10f, fillPaint)
            }
            ActorRole.JUDGE -> {
                fillPaint.color = Color.argb(alpha, 226, 232, 240)
                canvas.drawCircle(cx - headR * 0.85f, headCy - headR * 0.35f, headR * 0.46f, fillPaint)
                canvas.drawCircle(cx + headR * 0.85f, headCy - headR * 0.35f, headR * 0.46f, fillPaint)
                canvas.drawArc(cx - headR * 1.08f, headCy - headR * 1.18f, cx + headR * 1.08f, headCy + headR * 0.10f, 180f, 180f, true, fillPaint)
            }
            ActorRole.RESCUER -> {
                fillPaint.color = Color.argb(alpha, 250, 204, 21)
                canvas.drawArc(cx - headR * 1.08f, headCy - headR * 1.15f, cx + headR * 1.08f, headCy + headR * 0.20f, 180f, 180f, true, fillPaint)
            }
            else -> {
                fillPaint.color = Color.argb(alpha, 24, 24, 34)
                canvas.drawArc(cx - headR * 1.02f, headCy - headR * 1.08f, cx + headR * 1.02f, headCy + headR * 0.25f, 185f, 170f, true, fillPaint)
            }
        }

        // Expressive cartoon eyes & mouth
        val eyeX1 = cx + dir * headR * 0.18f
        val eyeX2 = cx + dir * headR * 0.56f
        val eyeY = headCy - headR * 0.05f
        val eyeR = headR * 0.13f
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        canvas.drawCircle(eyeX1, eyeY, eyeR * 1.25f, fillPaint)
        canvas.drawCircle(eyeX2, eyeY, eyeR * 1.25f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        canvas.drawCircle(eyeX1 + dir * eyeR * 0.25f, eyeY, eyeR * 0.72f, fillPaint)
        canvas.drawCircle(eyeX2 + dir * eyeR * 0.25f, eyeY, eyeR * 0.72f, fillPaint)

        // Eyebrows & mouth by mood
        strokePaint.color = Color.argb(alpha, 30, 41, 59)
        strokePaint.strokeWidth = (headR * 0.12f).coerceAtLeast(1.6f)
        val mouthX = cx + dir * headR * 0.36f
        val mouthY = headCy + headR * 0.42f
        when (mood) {
            ActorMood.SHOCKED -> {
                fillPaint.color = Color.argb(alpha, 185, 28, 28)
                canvas.drawOval(mouthX - headR * 0.18f, mouthY - headR * 0.18f, mouthX + headR * 0.18f, mouthY + headR * 0.22f, fillPaint)
            }
            ActorMood.ANGRY, ActorMood.DETERMINED -> {
                canvas.drawLine(eyeX1 - headR * 0.15f, eyeY - headR * 0.32f, eyeX2 + headR * 0.15f, eyeY - headR * 0.18f, strokePaint)
                canvas.drawLine(mouthX - headR * 0.20f, mouthY + headR * 0.05f, mouthX + headR * 0.20f, mouthY - headR * 0.04f, strokePaint)
            }
            ActorMood.HAPPY -> {
                rectF.set(mouthX - headR * 0.24f, mouthY - headR * 0.16f, mouthX + headR * 0.24f, mouthY + headR * 0.16f)
                canvas.drawArc(rectF, 15f, 150f, false, strokePaint)
            }
            ActorMood.SERIOUS -> {
                canvas.drawLine(mouthX - headR * 0.20f, mouthY, mouthX + headR * 0.20f, mouthY, strokePaint)
            }
        }

        canvas.restore()
    }

    private fun drawSpeechBubble(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        text: String,
        accentColor: Int,
        minDim: Float,
        scale: Float,
        alpha: Int,
        typeface: Typeface
    ) {
        if (scale <= 0.05f || text.isBlank()) return
        canvas.save()
        canvas.scale(scale, scale, cx, cy)
        textPaint.typeface = typeface
        textPaint.textSize = (minDim * 0.030f).coerceIn(11f, 30f)
        val tw = textPaint.measureText(text)
        val bw = (tw + minDim * 0.07f).coerceIn(minDim * 0.22f, minDim * 0.56f)
        val bh = textPaint.textSize * 1.95f
        rectF.set(cx - bw * 0.5f, cy - bh * 0.5f, cx + bw * 0.5f, cy + bh * 0.5f)
        fillPaint.color = Color.argb((alpha * 0.95f).toInt(), 248, 250, 252)
        canvas.drawRoundRect(rectF, bh * 0.38f, bh * 0.38f, fillPaint)
        strokePaint.color = applyAlpha(accentColor, alpha)
        strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2f)
        canvas.drawRoundRect(rectF, bh * 0.38f, bh * 0.38f, strokePaint)

        // Tail triangle
        path.reset()
        path.moveTo(cx - bh * 0.16f, rectF.bottom - 1f)
        path.lineTo(cx, rectF.bottom + bh * 0.24f)
        path.lineTo(cx + bh * 0.16f, rectF.bottom - 1f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.95f).toInt(), 248, 250, 252)
        canvas.drawPath(path, fillPaint)

        textPaint.color = Color.argb(alpha, 15, 23, 42)
        canvas.drawText(text.take(20), cx, cy + textPaint.textSize * 0.34f, textPaint)
        canvas.restore()
    }

    // -------------------------------------------------------------------------
    // 1. Bangladesh 64-District & 8-Division Interactive Vector Map Spotlight
    // -------------------------------------------------------------------------
    private fun drawBdDistrictMapSpotlight(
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
        val ids = buildList {
            if (spec.leftActor.isNotBlank()) add(spec.leftActor)
            if (spec.rightActor.isNotBlank()) addAll(spec.rightActor.split(',').map { it.trim() })
        }
        val districts = ids.mapNotNull { BangladeshGeoAtlas.findById(it) }
        val division = ids.firstOrNull { it.startsWith("DIV_") }?.let { raw ->
            runCatching { BdDivision.valueOf(raw.removePrefix("DIV_")) }.getOrNull()
        } ?: districts.firstOrNull()?.division

        BangladeshMapRenderer.drawBangladeshMapGraphic(
            canvas = canvas,
            cx = w * 0.50f,
            cy = stageCy - minDim * 0.03f,
            stageSize = minDim * 0.86f,
            focusDistrict = districts.firstOrNull(),
            focusDivision = division,
            extraDistricts = districts.drop(1),
            progress = p,
            localMs = localMs,
            alpha = alpha,
            headlineFace = headlineFace,
            bengaliFace = bengaliFace,
            monoFace = Typeface.MONOSPACE,
            compactStickerMode = false
        )

        val calloutT = ((p - 0.15f) / 0.25f).coerceIn(0f, 1f)
        if (calloutT > 0f && RenderGuard.shouldShowFactCard(isMapVisual = true, reenactmentSpec = spec.type.name)) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas = canvas,
                cx = w * 0.50f,
                cy = stageCy + minDim * 0.39f,
                maxWidth = w * 0.88f,
                minDim = minDim,
                headlineText = spec.headlinePhrase,
                statBadge = spec.statBadge,
                subTag = spec.subTag,
                accentColor = Color.rgb(46, 242, 167),
                popProgress = calloutT,
                alpha = alpha,
                bengaliFace = bengaliFace,
                headlineFace = headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 2. Police Chase & Arrest Story Scene
    // -------------------------------------------------------------------------
    private fun drawPoliceArrestChaseScene(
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
        // Night street backdrop + city silhouettes
        fillPaint.color = Color.argb((alpha * 0.88f).toInt(), 15, 23, 42)
        canvas.drawRect(0f, groundY, w.toFloat(), groundY + minDim * 0.12f, fillPaint)
        fillPaint.color = Color.argb((alpha * 0.32f).toInt(), 30, 41, 59)
        for (i in 0..5) {
            val bx = w * (0.04f + i * 0.17f)
            val bh = minDim * (0.16f + (i % 3) * 0.07f)
            canvas.drawRect(bx, groundY - bh, bx + w * 0.12f, groundY, fillPaint)
        }

        // Police patrol car sliding in from left
        val carT = EventReenactmentDrawHelpers.easeOutCubic((p / 0.36f).coerceIn(0f, 1f))
        val carX = w * (-0.15f + 0.35f * carT)
        EventReenactmentDrawHelpers.drawVehicle(
            canvas, VehicleVariant.CAR, carX, groundY - minDim * 0.01f,
            minDim * 0.22f, true, 0f, if (p < 0.36f) localMs * 0.5f else 0f, p < 0.36f, alpha
        )
        // Flashing red/blue siren on car roof
        EventReenactmentDrawHelpers.drawSirenBeacon(canvas, carX, groundY - minDim * 0.14f, minDim * 0.026f, localMs, alpha)

        // Chase phase (0..0.55) -> Arrest handcuff phase (0.55..1.0)
        val catchP = 0.55f
        val caught = p >= catchP
        val actorH = minDim * 0.30f
        val policeX = if (!caught) {
            w * (0.28f + 0.24f * EventReenactmentDrawHelpers.easeInOut(p / catchP))
        } else {
            w * 0.52f
        }
        val suspectX = if (!caught) {
            w * (0.56f + 0.16f * EventReenactmentDrawHelpers.easeOutCubic(p / catchP))
        } else {
            w * 0.72f
        }
        val runCycle = if (!caught) (localMs / 85f) else 0f

        drawCartoonActor(
            canvas, policeX, groundY, actorH, ActorRole.POLICE, ActorMood.DETERMINED,
            facingRight = true, walkCycle = runCycle, armRaise = if (caught) 0.55f else 0.25f, alpha = alpha
        )
        drawCartoonActor(
            canvas, suspectX, groundY, actorH * 0.96f, ActorRole.SUSPECT,
            if (caught) ActorMood.SHOCKED else ActorMood.SERIOUS,
            facingRight = !caught, walkCycle = runCycle * 1.1f, armRaise = if (caught) 0f else 0.35f,
            alpha = alpha, handcuffed = caught
        )

        if (caught) {
            val stampT = ((p - catchP) / 0.18f).coerceIn(0f, 1f)
            drawSpeechBubble(canvas, suspectX, groundY - actorH * 1.12f, "আটক!", Color.rgb(239, 68, 68), minDim, stampT, alpha, bengaliFace)
        } else {
            drawSpeechBubble(canvas, policeX, groundY - actorH * 1.12f, "থামো!", Color.rgb(59, 130, 246), minDim, (p / 0.2f).coerceIn(0f, 1f), alpha, bengaliFace)
        }

        val calloutT = ((p - 0.38f) / 0.22f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(59, 130, 246), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 3. Court Verdict & Gavel Slam Scene
    // -------------------------------------------------------------------------
    private fun drawCourtVerdictScene(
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
        val benchY = stageCy + minDim * 0.06f
        val actorH = minDim * 0.30f

        // Scales of Justice backdrop silhouette
        strokePaint.color = Color.argb((alpha * 0.28f).toInt(), 250, 204, 21)
        strokePaint.strokeWidth = 3f
        val scaleY = stageCy - minDim * 0.22f
        canvas.drawLine(w * 0.50f, scaleY - minDim * 0.08f, w * 0.50f, scaleY + minDim * 0.10f, strokePaint)
        canvas.drawLine(w * 0.32f, scaleY - minDim * 0.02f, w * 0.68f, scaleY - minDim * 0.02f, strokePaint)
        canvas.drawCircle(w * 0.32f, scaleY + minDim * 0.05f, minDim * 0.045f, strokePaint)
        canvas.drawCircle(w * 0.68f, scaleY + minDim * 0.05f, minDim * 0.045f, strokePaint)

        // Cartoon Judge behind bench
        val slamPhase = ((localMs % 900L) / 900f)
        val gavelLift = if (slamPhase < 0.45f) slamPhase / 0.45f else (1f - (slamPhase - 0.45f) / 0.55f).coerceAtLeast(0f)
        drawCartoonActor(
            canvas, w * 0.46f, benchY + minDim * 0.10f, actorH, ActorRole.JUDGE, ActorMood.SERIOUS,
            facingRight = true, walkCycle = 0f, armRaise = 0.25f + gavelLift * 0.65f, alpha = alpha
        )

        // Wooden Mahogany Judge Bench
        rectF.set(w * 0.16f, benchY, w * 0.84f, benchY + minDim * 0.15f)
        fillPaint.color = Color.argb(alpha, 120, 53, 15)
        canvas.drawRoundRect(rectF, 12f, 12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 217, 119, 6)
        strokePaint.strokeWidth = 3f
        canvas.drawRoundRect(rectF, 12f, 12f, strokePaint)

        // Animated Gavel slamming on bench
        val gx = w * 0.64f
        val gy = benchY - minDim * 0.02f
        val gavelAngle = -48f * gavelLift + 6f
        canvas.save()
        canvas.translate(gx, gy)
        canvas.rotate(gavelAngle)
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        canvas.drawRoundRect(-minDim * 0.09f, -minDim * 0.015f, minDim * 0.02f, minDim * 0.015f, 4f, 4f, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        canvas.drawRoundRect(-minDim * 0.13f, -minDim * 0.055f, -minDim * 0.07f, minDim * 0.055f, 6f, 6f, fillPaint)
        canvas.restore()

        // Golden impact shockwave when gavel hits
        if (slamPhase in 0.72f..0.98f) {
            val waveP = (slamPhase - 0.72f) / 0.26f
            strokePaint.color = Color.argb((alpha * (1f - waveP)).toInt(), 250, 204, 21)
            strokePaint.strokeWidth = 3.5f
            canvas.drawCircle(gx - minDim * 0.09f, benchY, minDim * (0.04f + 0.11f * waveP), strokePaint)
        }

        drawSpeechBubble(canvas, w * 0.66f, stageCy - minDim * 0.20f, "আদালতের আদেশ", Color.rgb(245, 158, 11), minDim, (p / 0.25f).coerceIn(0f, 1f), alpha, bengaliFace)

        val calloutT = ((p - 0.25f) / 0.25f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(245, 158, 11), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 4. Robbery / Snatching / Crime Action Scene
    // -------------------------------------------------------------------------
    private fun drawRobberyCrimeActionScene(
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
        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 15, 23, 42)
        canvas.drawRect(0f, groundY, w.toFloat(), groundY + minDim * 0.12f, fillPaint)

        // Streetlamp cone of light
        val lampX = w * 0.26f
        val lampTop = stageCy - minDim * 0.24f
        strokePaint.color = Color.argb(alpha, 100, 116, 139)
        strokePaint.strokeWidth = 4f
        canvas.drawLine(lampX, groundY, lampX, lampTop, strokePaint)
        canvas.drawLine(lampX, lampTop, lampX + minDim * 0.08f, lampTop, strokePaint)
        path.reset()
        path.moveTo(lampX + minDim * 0.07f, lampTop + 4f)
        path.lineTo(lampX - minDim * 0.10f, groundY)
        path.lineTo(lampX + minDim * 0.24f, groundY)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.16f).toInt(), 253, 224, 71)
        canvas.drawPath(path, fillPaint)

        val actorH = minDim * 0.29f
        // Shocked victim on left
        drawCartoonActor(
            canvas, w * 0.30f, groundY, actorH, ActorRole.CITIZEN, ActorMood.SHOCKED,
            facingRight = true, walkCycle = 0f, armRaise = 0.78f, alpha = alpha
        )
        drawSpeechBubble(canvas, w * 0.30f, groundY - actorH * 1.12f, "বাঁচাও!", Color.rgb(239, 68, 68), minDim, (p / 0.25f).coerceIn(0f, 1f), alpha, bengaliFace)

        // Masked snatcher sprinting to right with loot bag
        val thiefX = w * (0.48f + 0.30f * EventReenactmentDrawHelpers.easeOutCubic(p))
        drawCartoonActor(
            canvas, thiefX, groundY, actorH * 0.98f, ActorRole.SUSPECT, ActorMood.ANGRY,
            facingRight = true, walkCycle = localMs / 75f, armRaise = 0.40f, alpha = alpha
        )
        // Snatched money/loot bag
        fillPaint.color = Color.argb(alpha, 217, 119, 6)
        canvas.drawCircle(thiefX + actorH * 0.22f, groundY - actorH * 0.45f, actorH * 0.10f, fillPaint)

        // Sweeping crimson alert siren in top right
        EventReenactmentDrawHelpers.drawSirenBeacon(canvas, w * 0.84f, stageCy - minDim * 0.22f, minDim * 0.030f, localMs, alpha)

        val calloutT = ((p - 0.30f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(239, 68, 68), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 5. Bangladesh Administration / Government Press Briefing Scene
    // -------------------------------------------------------------------------
    private fun drawBdAdminBriefingScene(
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
        val podiumY = stageCy + minDim * 0.04f
        val actorH = minDim * 0.30f

        // Waving Bangladesh flag on left backdrop
        val flagW = minDim * 0.26f
        val flagH = flagW * 0.60f
        val fx = w * 0.14f
        val fy = stageCy - minDim * 0.24f
        val wave = sin(localMs / 240f) * 4f
        fillPaint.color = Color.argb(alpha, 0, 106, 78)
        rectF.set(fx, fy + wave * 0.3f, fx + flagW, fy + flagH + wave * 0.3f)
        canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
        fillPaint.color = Color.argb(alpha, 244, 42, 65)
        canvas.drawCircle(fx + flagW * 0.45f, fy + flagH * 0.50f + wave * 0.3f, flagH * 0.30f, fillPaint)

        // Official gesturing at podium
        val gesture = 0.32f + 0.22f * abs(sin(localMs / 320f))
        drawCartoonActor(
            canvas, w * 0.52f, podiumY + minDim * 0.14f, actorH, ActorRole.OFFICIAL, ActorMood.SERIOUS,
            facingRight = true, walkCycle = 0f, armRaise = gesture, alpha = alpha
        )

        // Official Podium + Press Microphones
        rectF.set(w * 0.34f, podiumY, w * 0.70f, podiumY + minDim * 0.18f)
        fillPaint.color = Color.argb(alpha, 15, 68, 56)
        canvas.drawRoundRect(rectF, 10f, 10f, fillPaint)
        strokePaint.color = Color.argb(alpha, 46, 242, 167)
        strokePaint.strokeWidth = 2.5f
        canvas.drawRoundRect(rectF, 10f, 10f, strokePaint)

        // Microphones
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = 3f
        canvas.drawLine(w * 0.44f, podiumY, w * 0.47f, podiumY - minDim * 0.06f, strokePaint)
        canvas.drawLine(w * 0.60f, podiumY, w * 0.57f, podiumY - minDim * 0.06f, strokePaint)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        canvas.drawCircle(w * 0.47f, podiumY - minDim * 0.065f, 6f, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        canvas.drawCircle(w * 0.57f, podiumY - minDim * 0.065f, 6f, fillPaint)

        // Periodic press camera flashes
        val flashPhase = ((localMs % 1100L) / 1100f)
        if (flashPhase < 0.14f) {
            fillPaint.color = Color.argb((alpha * 0.42f * (1f - flashPhase / 0.14f)).toInt(), 255, 255, 255)
            canvas.drawCircle(w * 0.80f, stageCy - minDim * 0.10f, minDim * 0.14f, fillPaint)
        }

        val calloutT = ((p - 0.22f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(16, 185, 129), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 6. Market Price Shock & Inflation Cartoon Scene
    // -------------------------------------------------------------------------
    private fun drawMarketPriceShockScene(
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
        val groundY = stageCy + minDim * 0.16f
        val actorH = minDim * 0.28f

        // Bazaar stall + grain/onion sacks
        rectF.set(w * 0.14f, groundY - minDim * 0.10f, w * 0.48f, groundY)
        fillPaint.color = Color.argb(alpha, 146, 64, 14)
        canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
        // Grain sacks
        fillPaint.color = Color.argb(alpha, 217, 179, 130)
        canvas.drawOval(w * 0.17f, groundY - minDim * 0.16f, w * 0.29f, groundY - minDim * 0.06f, fillPaint)
        canvas.drawOval(w * 0.30f, groundY - minDim * 0.15f, w * 0.43f, groundY - minDim * 0.06f, fillPaint)

        // Shopkeeper & shocked customer
        drawCartoonActor(canvas, w * 0.30f, groundY - minDim * 0.04f, actorH * 0.92f, ActorRole.SHOPKEEPER, ActorMood.SERIOUS, true, 0f, 0.32f, alpha)
        drawCartoonActor(canvas, w * 0.68f, groundY, actorH, ActorRole.CITIZEN, ActorMood.SHOCKED, false, 0f, 0.72f, alpha)

        // Rising red price-hike arrow shooting skyward
        val arrowP = EventReenactmentDrawHelpers.easeOutCubic((p * 1.25f).coerceIn(0f, 1f))
        val startX = w * 0.20f
        val startY = stageCy - minDim * 0.04f
        val endX = startX + w * 0.56f * arrowP
        val endY = startY - minDim * 0.22f * arrowP
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = (minDim * 0.015f).coerceAtLeast(4f)
        canvas.drawLine(startX, startY, endX, endY, strokePaint)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        canvas.drawCircle(endX, endY, minDim * 0.022f, fillPaint)

        // Floating Taka badge
        textPaint.typeface = monoFace
        textPaint.textSize = minDim * 0.065f
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        canvas.drawText("৳↑", endX, endY - minDim * 0.03f, textPaint)

        drawSpeechBubble(canvas, w * 0.72f, groundY - actorH * 1.12f, "দাম এত বেশি!", Color.rgb(239, 68, 68), minDim, (p / 0.30f).coerceIn(0f, 1f), alpha, bengaliFace)

        val calloutT = ((p - 0.28f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(249, 115, 22), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 7. Hospital & Ambulance Emergency Rescue Scene
    // -------------------------------------------------------------------------
    private fun drawHospitalAmbulanceScene(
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
        fillPaint.color = Color.argb((alpha * 0.86f).toInt(), 20, 30, 48)
        canvas.drawRect(0f, groundY, w.toFloat(), groundY + minDim * 0.10f, fillPaint)

        // Hospital building facade on right
        rectF.set(w * 0.58f, stageCy - minDim * 0.18f, w * 0.92f, groundY)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        canvas.drawRoundRect(rectF, 10f, 10f, fillPaint)
        // Red medical cross on facade
        val cxCross = w * 0.75f
        val cyCross = stageCy - minDim * 0.08f
        fillPaint.color = Color.argb(alpha, 220, 38, 38)
        canvas.drawRect(cxCross - minDim * 0.045f, cyCross - minDim * 0.014f, cxCross + minDim * 0.045f, cyCross + minDim * 0.014f, fillPaint)
        canvas.drawRect(cxCross - minDim * 0.014f, cyCross - minDim * 0.045f, cxCross + minDim * 0.014f, cyCross + minDim * 0.045f, fillPaint)

        // Speeding ambulance arriving from left
        val ambT = EventReenactmentDrawHelpers.easeOutCubic((p / 0.52f).coerceIn(0f, 1f))
        val ambX = w * (-0.12f + 0.44f * ambT)
        val ambW = minDim * 0.30f
        val ambH = minDim * 0.16f
        rectF.set(ambX - ambW * 0.5f, groundY - ambH, ambX + ambW * 0.5f, groundY - minDim * 0.02f)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        canvas.drawRoundRect(rectF, 10f, 10f, fillPaint)
        fillPaint.color = Color.argb(alpha, 220, 38, 38)
        canvas.drawRect(rectF.left, rectF.centerY() - 4f, rectF.right, rectF.centerY() + 4f, fillPaint)
        // Wheels
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        canvas.drawCircle(ambX - ambW * 0.28f, groundY - minDim * 0.02f, minDim * 0.028f, fillPaint)
        canvas.drawCircle(ambX + ambW * 0.28f, groundY - minDim * 0.02f, minDim * 0.028f, fillPaint)
        EventReenactmentDrawHelpers.drawSirenBeacon(canvas, ambX, groundY - ambH - minDim * 0.02f, minDim * 0.024f, localMs, alpha)

        // Cartoon doctor greeting ambulance
        drawCartoonActor(canvas, w * 0.54f, groundY, minDim * 0.27f, ActorRole.DOCTOR, ActorMood.DETERMINED, false, if (p < 0.52f) localMs / 110f else 0f, 0.35f, alpha)

        // Animated green ECG heartbeat pulse across top
        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 34, 197, 94)
        strokePaint.strokeWidth = 3f
        val ecgY = stageCy - minDim * 0.25f
        path.reset()
        val shift = ((localMs / 18f) % 120f)
        var ex = w * 0.10f
        path.moveTo(ex, ecgY)
        while (ex < w * 0.90f) {
            val phase = ((ex + shift) % 120f) / 120f
            val dy = when {
                phase in 0.42f..0.48f -> -minDim * 0.055f
                phase in 0.48f..0.54f -> minDim * 0.035f
                else -> 0f
            }
            path.lineTo(ex, ecgY + dy)
            ex += 8f
        }
        canvas.drawPath(path, strokePaint)

        val calloutT = ((p - 0.28f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(239, 68, 68), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 8. Flood, Cyclone & Boat Rescue Story Scene
    // -------------------------------------------------------------------------
    private fun drawFloodStormRescueScene(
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
        val waterY = stageCy + minDim * 0.06f
        val t = localMs / 1000f

        // Animated diagonal storm rain streaks
        strokePaint.color = Color.argb((alpha * 0.38f).toInt(), 147, 197, 253)
        strokePaint.strokeWidth = 2f
        for (i in 0..17) {
            val rx = ((i * 67f + t * 220f) % (w * 1.1f)) - w * 0.05f
            val ry = ((i * 53f + t * 440f) % (stageCy + minDim * 0.16f))
            canvas.drawLine(rx, ry, rx - 14f, ry + 26f, strokePaint)
        }

        // Half-submerged tin-roof village house on right
        val hx = w * 0.72f
        fillPaint.color = Color.argb(alpha, 71, 85, 105)
        canvas.drawRect(hx - minDim * 0.12f, waterY - minDim * 0.08f, hx + minDim * 0.12f, waterY + minDim * 0.06f, fillPaint)
        path.reset()
        path.moveTo(hx - minDim * 0.15f, waterY - minDim * 0.08f)
        path.lineTo(hx, waterY - minDim * 0.19f)
        path.lineTo(hx + minDim * 0.15f, waterY - minDim * 0.08f)
        path.close()
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        canvas.drawPath(path, fillPaint)

        // Rescue boat gliding across waves toward submerged village
        val boatX = w * (0.20f + 0.32f * EventReenactmentDrawHelpers.easeInOut(p))
        val boatBob = sin(t * 4.5f) * 6f
        val boatY = waterY + boatBob
        drawCartoonActor(canvas, boatX - minDim * 0.03f, boatY + minDim * 0.02f, minDim * 0.22f, ActorRole.RESCUER, ActorMood.DETERMINED, true, 0f, 0.38f, alpha)

        // Boat hull
        path.reset()
        path.moveTo(boatX - minDim * 0.16f, boatY - minDim * 0.02f)
        path.lineTo(boatX + minDim * 0.18f, boatY - minDim * 0.02f)
        path.lineTo(boatX + minDim * 0.11f, boatY + minDim * 0.06f)
        path.lineTo(boatX - minDim * 0.11f, boatY + minDim * 0.06f)
        path.close()
        fillPaint.color = Color.argb(alpha, 234, 88, 12)
        canvas.drawPath(path, fillPaint)

        // Rolling animated flood water waves
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 14, 116, 144)
        canvas.drawRect(0f, waterY + minDim * 0.02f, w.toFloat(), waterY + minDim * 0.18f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.80f).toInt(), 125, 211, 252)
        strokePaint.strokeWidth = 3.5f
        path.reset()
        var wx = 0f
        path.moveTo(0f, waterY + minDim * 0.02f)
        while (wx <= w + 24f) {
            path.lineTo(wx, waterY + minDim * 0.02f + sin(wx * 0.045f + t * 5.2f) * 7f)
            wx += 18f
        }
        canvas.drawPath(path, strokePaint)

        val calloutT = ((p - 0.24f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(56, 189, 248), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 9. Corruption & ACC Raid Spotlight Scene
    // -------------------------------------------------------------------------
    private fun drawCorruptionAccRaidScene(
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
        val deskY = stageCy + minDim * 0.08f
        val actorH = minDim * 0.28f

        // Two characters across office table
        val raidTime = 0.48f
        val busted = p >= raidTime
        drawCartoonActor(
            canvas, w * 0.28f, deskY + minDim * 0.08f, actorH, ActorRole.OFFICIAL,
            if (busted) ActorMood.SHOCKED else ActorMood.HAPPY,
            true, 0f, if (busted) 0.72f else 0.30f, alpha
        )
        drawCartoonActor(
            canvas, w * 0.72f, deskY + minDim * 0.08f, actorH * 0.96f, ActorRole.SUSPECT,
            if (busted) ActorMood.SHOCKED else ActorMood.SERIOUS,
            false, 0f, if (busted) 0.72f else 0.30f, alpha
        )

        // Desk
        rectF.set(w * 0.16f, deskY, w * 0.84f, deskY + minDim * 0.11f)
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)

        // Sliding cash briefcase on table
        val caseX = w * (0.62f - 0.24f * EventReenactmentDrawHelpers.easeInOut((p / raidTime).coerceIn(0f, 1f)))
        rectF.set(caseX - minDim * 0.07f, deskY - minDim * 0.075f, caseX + minDim * 0.07f, deskY)
        fillPaint.color = Color.argb(alpha, 21, 128, 61)
        canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
        textPaint.typeface = headlineFace
        textPaint.textSize = minDim * 0.040f
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        canvas.drawText("৳", caseX, deskY - minDim * 0.022f, textPaint)

        // Sudden Crimson ACC Raid Spotlight & Stamp!
        if (busted) {
            val slamT = EventReenactmentDrawHelpers.easeOutCubic(((p - raidTime) / 0.22f).coerceIn(0f, 1f))
            path.reset()
            path.moveTo(w * 0.50f, stageCy - minDim * 0.32f)
            path.lineTo(w * 0.18f, deskY + minDim * 0.12f)
            path.lineTo(w * 0.82f, deskY + minDim * 0.12f)
            path.close()
            fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 239, 68, 68)
            canvas.drawPath(path, fillPaint)

            canvas.save()
            canvas.translate(w * 0.50f, stageCy - minDim * 0.12f)
            canvas.rotate(-12f)
            canvas.scale(slamT, slamT)
            rectF.set(-minDim * 0.24f, -minDim * 0.055f, minDim * 0.24f, minDim * 0.055f)
            fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 185, 28, 28)
            canvas.drawRoundRect(rectF, 10f, 10f, fillPaint)
            strokePaint.color = Color.argb(alpha, 254, 202, 202)
            strokePaint.strokeWidth = 3f
            canvas.drawRoundRect(rectF, 10f, 10f, strokePaint)
            textPaint.typeface = bengaliFace
            textPaint.textSize = minDim * 0.038f
            textPaint.color = Color.argb(alpha, 255, 255, 255)
            canvas.drawText("দুদক অভিযান!", 0f, textPaint.textSize * 0.35f, textPaint)
            canvas.restore()
        }

        val calloutT = ((p - 0.30f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(239, 68, 68), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    // -------------------------------------------------------------------------
    // 10. Social Story / Narrative Cartoon Dialogue Scene
    // -------------------------------------------------------------------------
    private fun drawSocialStoryDialogueScene(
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
        val actorH = minDim * 0.30f

        // Warm editorial storybook floor & soft arch glow
        fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 56, 189, 248)
        canvas.drawCircle(w * 0.50f, stageCy - minDim * 0.02f, minDim * 0.34f, fillPaint)
        fillPaint.color = Color.argb((alpha * 0.82f).toInt(), 30, 41, 59)
        canvas.drawOval(w * 0.10f, groundY - minDim * 0.04f, w * 0.90f, groundY + minDim * 0.08f, fillPaint)

        val speakLeft = ((localMs / 1200L) % 2L) == 0L
        val leftArm = if (speakLeft) 0.45f + 0.18f * abs(sin(localMs / 220f)) else 0.12f
        val rightArm = if (!speakLeft) 0.45f + 0.18f * abs(sin(localMs / 220f)) else 0.12f

        drawCartoonActor(
            canvas, w * 0.31f, groundY, actorH, ActorRole.CITIZEN,
            if (speakLeft) ActorMood.DETERMINED else ActorMood.SERIOUS,
            true, 0f, leftArm, alpha
        )
        drawCartoonActor(
            canvas, w * 0.69f, groundY, actorH * 0.98f, ActorRole.SHOPKEEPER,
            if (!speakLeft) ActorMood.SHOCKED else ActorMood.SERIOUS,
            false, 0f, rightArm, alpha
        )

        val leftBubbleText = spec.leftActor.ifBlank { "ঘটনা কী?" }
        val rightBubbleText = spec.rightActor.ifBlank { "বিস্তারিত..." }
        drawSpeechBubble(
            canvas, w * 0.32f, groundY - actorH * 1.12f, leftBubbleText,
            Color.rgb(56, 189, 248), minDim, if (speakLeft) 1.0f else 0.72f, alpha, bengaliFace
        )
        drawSpeechBubble(
            canvas, w * 0.68f, groundY - actorH * 1.12f, rightBubbleText,
            Color.rgb(46, 242, 167), minDim, if (!speakLeft) 1.0f else 0.72f, alpha, bengaliFace
        )

        val calloutT = ((p - 0.22f) / 0.24f).coerceIn(0f, 1f)
        if (calloutT > 0f) {
            EventReenactmentDrawHelpers.drawAnimatedStatCallout(
                canvas, w * 0.50f, stageCy + minDim * 0.37f, w * 0.88f, minDim,
                spec.headlinePhrase, spec.statBadge, spec.subTag,
                Color.rgb(56, 189, 248), calloutT, alpha, bengaliFace, headlineFace
            )
        }
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val a = ((Color.alpha(argb) * alpha) / 255).coerceIn(0, 255)
        return Color.argb(a, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
