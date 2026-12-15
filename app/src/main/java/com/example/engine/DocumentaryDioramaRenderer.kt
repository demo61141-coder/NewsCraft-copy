package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PathMeasure
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

/**
 * Zero-Allocation Procedural Vector Diorama Scene Renderer (`BG_STORY_*`).
 * Builds full-frame multi-layered animated documentary scenes (maps, village homes & gates,
 * patrol vehicles with flashing sirens, evidence close-ups, travel arcs, crowds, & searchlights)
 * whenever live video footage is unavailable.
 */
object DocumentaryDioramaRenderer {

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
    private val subPath = Path()
    private val pathMeasure = PathMeasure()
    private val rectF = RectF()
    private val dashEffect = DashPathEffect(floatArrayOf(28f, 20f), 0f)

    private val linearCache = HashMap<Long, LinearGradient>(24)
    private val radialCache = HashMap<Long, RadialGradient>(12)

    private val INK = Color.rgb(16, 26, 25)
    private val OCHRE = Color.rgb(232, 165, 72)
    private val FLOUR = Color.rgb(241, 236, 224)
    private val BLOOD = Color.rgb(179, 38, 30)

    private fun cachedLinear(w: Int, h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 42) xor (w.toLong() shl 30) xor (topCol.toLong() shl 15) xor botCol.toLong()
        return linearCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (linearCache.size >= 36) linearCache.clear()
            linearCache[key] = it
        }
    }

    private fun cachedRadial(w: Int, h: Int, innerCol: Int, outerCol: Int): RadialGradient {
        val key = (w.toLong() shl 40) xor (h.toLong() shl 24) xor innerCol.toLong()
        val r = (maxOf(w, h) * 0.65f).coerceAtLeast(100f)
        return radialCache[key] ?: RadialGradient(
            w * 0.5f, h * 0.5f, r,
            innerCol, outerCol, Shader.TileMode.CLAMP
        ).also {
            if (radialCache.size >= 16) radialCache.clear()
            radialCache[key] = it
        }
    }

    fun drawStoryDiorama(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        if (!themeId.startsWith("BG_STORY_")) return false
        val t = localMs / 1000f
        val p = progress.coerceIn(0f, 1f)

        when (themeId) {
            "BG_STORY_SCHEMATIC_MAP" -> drawSchematicMap(canvas, w, h, p, t, alpha)
            "BG_STORY_VILLAGE_DUSK" -> drawVillageScene(
                canvas, w, h, p, t, alpha,
                skyTop = Color.rgb(38, 48, 61),
                skyBot = Color.rgb(169, 130, 96),
                litWindow = false,
                showSun = false,
                showWitness = false,
                showEvidenceRing = true,
                showMagnifier = false
            )
            "BG_STORY_VILLAGE_MORNING" -> drawVillageScene(
                canvas, w, h, p, t, alpha,
                skyTop = Color.rgb(240, 168, 104),
                skyBot = Color.rgb(248, 220, 174),
                litWindow = false,
                showSun = true,
                showWitness = true,
                showEvidenceRing = false,
                showMagnifier = false
            )
            "BG_STORY_EVIDENCE_MACRO" -> drawEvidenceMacro(canvas, w, h, p, t, alpha)
            "BG_STORY_TRAVEL_ARC" -> drawTravelArc(canvas, w, h, p, t, alpha)
            "BG_STORY_CROWD_INQUIRY" -> drawCrowdInquiry(canvas, w, h, p, t, alpha)
            "BG_STORY_POLICE_PATROL" -> drawPolicePatrol(canvas, w, h, p, t, alpha)
            "BG_STORY_NIGHT_SEARCHLIGHT" -> drawVillageScene(
                canvas, w, h, p, t, alpha,
                skyTop = Color.rgb(26, 37, 64),
                skyBot = Color.rgb(106, 74, 88),
                litWindow = true,
                showSun = false,
                showWitness = false,
                showEvidenceRing = true,
                showMagnifier = true
            )
            else -> return PoliticalExplainerDioramaRenderer.drawPoliticalDiorama(canvas, themeId, w.toFloat(), h.toFloat(), t) ||
                FactExplainerDioramaRenderer.drawFactExplainerDiorama(canvas, w, h, themeId, p, t, alpha) ||
                IslamicMoralDioramaRenderer.drawIslamicMoralDiorama(canvas, w, h, themeId, p, t, alpha) ||
                DocumentaryDioramaExtras.drawExtendedDiorama(canvas, w, h, themeId, p, t, alpha)
        }
        return true
    }

    private fun drawSchematicMap(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        fillPaint.shader = cachedRadial(
            w, h,
            applyAlpha(Color.rgb(29, 58, 74), alpha),
            applyAlpha(Color.rgb(10, 20, 24), alpha)
        )
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Blueprint grid
        strokePaint.pathEffect = null
        strokePaint.color = Color.argb((alpha * 0.36f).toInt(), 47, 85, 102)
        strokePaint.strokeWidth = (minDim * 0.0025f).coerceAtLeast(1.2f)
        val step = minDim * 0.10f
        var x = step * 0.5f
        while (x < w) {
            canvas.drawLine(x, 0f, x, h.toFloat(), strokePaint)
            x += step
        }
        var y = step * 0.5f
        while (y < h) {
            canvas.drawLine(0f, y, w.toFloat(), y, strokePaint)
            y += step
        }

        val cx = w * 0.5f
        val cy = h * 0.50f
        val mapScale = minDim * 0.90f

        // Outer regional map polygon
        path.reset()
        path.moveTo(cx - mapScale * 0.34f, cy - mapScale * 0.17f)
        path.lineTo(cx - mapScale * 0.08f, cy - mapScale * 0.30f)
        path.lineTo(cx + mapScale * 0.22f, cy - mapScale * 0.25f)
        path.lineTo(cx + mapScale * 0.36f, cy - mapScale * 0.05f)
        path.lineTo(cx + mapScale * 0.24f, cy + mapScale * 0.22f)
        path.lineTo(cx - mapScale * 0.08f, cy + mapScale * 0.31f)
        path.lineTo(cx - mapScale * 0.30f, cy + mapScale * 0.14f)
        path.close()
        fillPaint.color = applyAlpha(Color.rgb(23, 49, 61), alpha)
        canvas.drawPath(path, fillPaint)
        strokePaint.color = applyAlpha(Color.rgb(90, 160, 184), alpha)
        strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2f)
        canvas.drawPath(path, strokePaint)

        // Highlighted target zone polygon
        path.reset()
        path.moveTo(cx - mapScale * 0.03f, cy - mapScale * 0.08f)
        path.lineTo(cx + mapScale * 0.12f, cy - mapScale * 0.10f)
        path.lineTo(cx + mapScale * 0.18f, cy + mapScale * 0.03f)
        path.lineTo(cx + mapScale * 0.07f, cy + mapScale * 0.12f)
        path.lineTo(cx - mapScale * 0.05f, cy + mapScale * 0.05f)
        path.close()
        fillPaint.color = applyAlpha(Color.rgb(36, 75, 92), alpha)
        canvas.drawPath(path, fillPaint)
        strokePaint.color = applyAlpha(OCHRE, alpha)
        strokePaint.strokeWidth = (minDim * 0.0055f).coerceAtLeast(2.4f)
        canvas.drawPath(path, strokePaint)

        // Secondary regional hub node + dashed link
        val hubX = cx - mapScale * 0.17f
        val hubY = cy - mapScale * 0.16f
        val targetX = cx + mapScale * 0.07f
        val targetY = cy + mapScale * 0.01f

        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 90, 160, 184)
        strokePaint.strokeWidth = (minDim * 0.0035f).coerceAtLeast(1.6f)
        strokePaint.pathEffect = dashEffect
        canvas.drawLine(hubX, hubY, targetX, targetY, strokePaint)
        strokePaint.pathEffect = null

        fillPaint.color = applyAlpha(FLOUR, alpha)
        canvas.drawCircle(hubX, hubY, minDim * 0.014f, fillPaint)

        // Pulsing sonar rings at target
        val pulsePhase = (t * 0.65f) % 1f
        val pulseR = minDim * (0.018f + pulsePhase * 0.085f)
        fillPaint.color = Color.argb((alpha * (1f - pulsePhase) * 0.72f).toInt(), 232, 165, 72)
        canvas.drawCircle(targetX, targetY, pulseR, fillPaint)

        val pulsePhase2 = ((t * 0.65f + 0.48f) % 1f)
        val pulseR2 = minDim * (0.018f + pulsePhase2 * 0.085f)
        fillPaint.color = Color.argb((alpha * (1f - pulsePhase2) * 0.60f).toInt(), 232, 165, 72)
        canvas.drawCircle(targetX, targetY, pulseR2, fillPaint)

        fillPaint.color = applyAlpha(OCHRE, alpha)
        canvas.drawCircle(targetX, targetY, minDim * 0.020f, fillPaint)
    }

    private fun drawVillageScene(
        canvas: Canvas,
        w: Int,
        h: Int,
        p: Float,
        t: Float,
        alpha: Int,
        skyTop: Int,
        skyBot: Int,
        litWindow: Boolean,
        showSun: Boolean,
        showWitness: Boolean,
        showEvidenceRing: Boolean,
        showMagnifier: Boolean
    ) {
        val minDim = minOf(w, h).toFloat()
        val horizonY = h * 0.62f

        fillPaint.shader = cachedLinear(w, h, applyAlpha(skyTop, alpha), applyAlpha(skyBot, alpha))
        canvas.drawRect(0f, 0f, w.toFloat(), horizonY + 4f, fillPaint)
        fillPaint.shader = null

        // Rising golden sun if morning
        if (showSun) {
            val sunX = w * 0.78f
            val sunY = horizonY - h * 0.16f - p * h * 0.06f
            fillPaint.color = Color.argb((alpha * 0.25f).toInt(), 255, 210, 122)
            canvas.drawCircle(sunX, sunY, minDim * 0.13f, fillPaint)
            fillPaint.color = applyAlpha(Color.rgb(255, 210, 122), alpha)
            canvas.drawCircle(sunX, sunY, minDim * 0.072f, fillPaint)
        }

        // Distant parallax ridge
        val hillShift = -p * w * 0.03f
        path.reset()
        path.moveTo(-w * 0.1f + hillShift, horizonY)
        path.quadTo(w * 0.22f + hillShift, horizonY - h * 0.085f, w * 0.52f + hillShift, horizonY - h * 0.02f)
        path.quadTo(w * 0.80f + hillShift, horizonY - h * 0.075f, w * 1.1f + hillShift, horizonY)
        path.lineTo(w * 1.1f, horizonY + 8f)
        path.lineTo(-w * 0.1f, horizonY + 8f)
        path.close()
        fillPaint.color = Color.argb((alpha * 0.80f).toInt(), 29, 48, 40)
        canvas.drawPath(path, fillPaint)

        // Foreground grass band
        fillPaint.color = applyAlpha(Color.rgb(43, 50, 38), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), h.toFloat(), fillPaint)

        // Midground subtle shift
        val midShift = -p * w * 0.045f
        canvas.save()
        canvas.translate(midShift, 0f)

        // Back trees
        drawStylizedTree(canvas, w * 0.06f, horizonY, minDim * 0.22f, t, alpha)
        drawStylizedTree(canvas, w * 0.94f, horizonY, minDim * 0.20f, t + 1.2f, alpha)

        // Stone wall on left
        fillPaint.color = applyAlpha(Color.rgb(141, 133, 117), alpha)
        canvas.drawRect(-w * 0.06f, horizonY - minDim * 0.10f, w * 0.29f, horizonY, fillPaint)

        // Village house on right-center
        val houseL = w * 0.55f
        val houseW = minDim * 0.36f
        val houseH = minDim * 0.22f
        val houseTop = horizonY - houseH
        fillPaint.color = applyAlpha(Color.rgb(185, 169, 140), alpha)
        canvas.drawRect(houseL, houseTop, houseL + houseW, horizonY, fillPaint)

        // Pitched slate roof
        path.reset()
        path.moveTo(houseL - houseW * 0.06f, houseTop)
        path.lineTo(houseL + houseW * 0.50f, houseTop - houseH * 0.42f)
        path.lineTo(houseL + houseW * 1.06f, houseTop)
        path.close()
        fillPaint.color = applyAlpha(Color.rgb(93, 107, 110), alpha)
        canvas.drawPath(path, fillPaint)

        // Window (dark or lit amber)
        fillPaint.color = applyAlpha(if (litWindow) Color.rgb(242, 196, 107) else Color.rgb(44, 58, 61), alpha)
        canvas.drawRect(
            houseL + houseW * 0.13f,
            houseTop + houseH * 0.28f,
            houseL + houseW * 0.35f,
            houseTop + houseH * 0.66f,
            fillPaint
        )
        // Timber door
        fillPaint.color = applyAlpha(Color.rgb(90, 59, 40), alpha)
        canvas.drawRect(
            houseL + houseW * 0.58f,
            houseTop + houseH * 0.30f,
            houseL + houseW * 0.82f,
            horizonY,
            fillPaint
        )

        // Iron gate beside house
        val gateL = w * 0.30f
        val gateW = (houseL - gateL - minDim * 0.02f).coerceAtLeast(minDim * 0.16f)
        val gateH = minDim * 0.19f
        fillPaint.color = applyAlpha(Color.rgb(125, 117, 102), alpha)
        canvas.drawRect(gateL - minDim * 0.022f, horizonY - gateH, gateL + minDim * 0.008f, horizonY, fillPaint)
        canvas.drawRect(gateL + gateW - minDim * 0.008f, horizonY - gateH, gateL + gateW + minDim * 0.022f, horizonY, fillPaint)

        strokePaint.color = applyAlpha(Color.rgb(43, 47, 51), alpha)
        strokePaint.strokeWidth = (minDim * 0.006f).coerceAtLeast(2.2f)
        val bars = 8
        for (b in 1 until bars) {
            val bx = gateL + (gateW * b) / bars
            canvas.drawLine(bx, horizonY - gateH * 0.86f, bx, horizonY, strokePaint)
        }
        fillPaint.color = applyAlpha(Color.rgb(43, 47, 51), alpha)
        canvas.drawRect(gateL, horizonY - gateH * 0.78f, gateL + gateW, horizonY - gateH * 0.72f, fillPaint)
        canvas.drawRect(gateL, horizonY - gateH * 0.24f, gateL + gateW, horizonY - gateH * 0.18f, fillPaint)

        // Foreground ground clue ring (ritual marker)
        if (showEvidenceRing) {
            val ringCx = w * 0.44f
            val ringCy = horizonY + h * 0.065f
            rectF.set(ringCx - minDim * 0.14f, ringCy - minDim * 0.028f, ringCx + minDim * 0.14f, ringCy + minDim * 0.028f)
            fillPaint.color = applyAlpha(FLOUR, alpha)
            canvas.drawOval(rectF, fillPaint)
            rectF.set(ringCx - minDim * 0.085f, ringCy - minDim * 0.013f, ringCx + minDim * 0.065f, ringCy + minDim * 0.013f)
            fillPaint.color = applyAlpha(Color.rgb(251, 248, 240), alpha)
            canvas.drawRoundRect(rectF, minDim * 0.01f, minDim * 0.01f, fillPaint)
            fillPaint.color = applyAlpha(Color.rgb(201, 162, 79), alpha)
            canvas.drawCircle(ringCx - minDim * 0.098f, ringCy, minDim * 0.012f, fillPaint)
            fillPaint.color = Color.argb((alpha * 0.82f).toInt(), 179, 38, 30)
            canvas.drawCircle(ringCx - minDim * 0.028f, ringCy, minDim * 0.008f, fillPaint)
        }

        // Right-edge foreground tree
        drawStylizedTree(canvas, houseL + houseW + minDim * 0.03f, horizonY, minDim * 0.19f, t + 2.3f, alpha)

        // Talking witness citizen silhouette
        if (showWitness) {
            drawPersonFigure(
                canvas = canvas,
                cx = w * 0.28f,
                footY = horizonY + h * 0.055f,
                scaleH = minDim * 0.22f,
                fillCol = Color.rgb(16, 32, 29),
                strokeCol = Color.TRANSPARENT,
                talking = true,
                t = t,
                alpha = alpha
            )
        }

        // Sweeping searchlight magnifying glass
        if (showMagnifier) {
            val magX = w * (0.28f + p * 0.34f)
            val magY = horizonY + h * 0.055f
            val magR = minDim * 0.082f

            // Flashlight spotlight glow on ground under lens
            fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 255, 225, 77)
            canvas.drawCircle(magX, magY, magR * 1.45f, fillPaint)

            // Glass handle
            strokePaint.color = applyAlpha(OCHRE, alpha)
            strokePaint.strokeWidth = (magR * 0.24f).coerceAtLeast(5f)
            canvas.drawLine(
                magX + magR * 0.68f, magY + magR * 0.68f,
                magX + magR * 1.65f, magY + magR * 1.65f,
                strokePaint
            )
            // Lens glass + rim
            fillPaint.color = Color.argb((alpha * 0.14f).toInt(), 255, 255, 255)
            canvas.drawCircle(magX, magY, magR, fillPaint)
            strokePaint.strokeWidth = (magR * 0.16f).coerceAtLeast(4f)
            canvas.drawCircle(magX, magY, magR, strokePaint)
        }

        canvas.restore()
    }

    private fun drawEvidenceMacro(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(43, 36, 27), alpha),
            applyAlpha(Color.rgb(32, 26, 19), alpha)
        )
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Earthy ground stones
        fillPaint.color = applyAlpha(Color.rgb(58, 48, 36), alpha)
        val stones = floatArrayOf(0.14f, 0.20f, 0.86f, 0.26f, 0.16f, 0.76f, 0.83f, 0.74f, 0.50f, 0.85f)
        for (i in stones.indices step 2) {
            val sx = w * stones[i]
            val sy = h * stones[i + 1]
            rectF.set(sx - minDim * 0.035f, sy - minDim * 0.016f, sx + minDim * 0.035f, sy + minDim * 0.016f)
            canvas.drawOval(rectF, fillPaint)
        }

        val cx = w * 0.50f
        val cy = h * 0.48f
        val rx = minDim * 0.34f
        val ry = minDim * 0.25f

        // Flour/chalk outer ring + dark inner core
        rectF.set(cx - rx, cy - ry, cx + rx, cy + ry)
        fillPaint.color = applyAlpha(FLOUR, alpha)
        canvas.drawOval(rectF, fillPaint)

        rectF.set(cx - rx * 0.88f, cy - ry * 0.85f, cx + rx * 0.88f, cy + ry * 0.85f)
        fillPaint.color = applyAlpha(Color.rgb(43, 36, 27), alpha)
        canvas.drawOval(rectF, fillPaint)

        // Crimson ground stains revealed progressively
        val dropOffsets = floatArrayOf(
            -0.55f, -0.35f, -0.22f, -0.52f, 0.20f, -0.45f, 0.52f, -0.25f,
            -0.46f, 0.42f, 0.14f, 0.54f, 0.44f, 0.38f, -0.04f, 0.46f
        )
        for (j in dropOffsets.indices step 2) {
            val showP = ((p - (j / 16f) * 0.55f) * 5f).coerceIn(0f, 1f)
            if (showP > 0.02f) {
                fillPaint.color = Color.argb((alpha * 0.82f * showP).toInt(), 179, 38, 30)
                canvas.drawCircle(cx + rx * dropOffsets[j], cy + ry * dropOffsets[j + 1], minDim * (0.011f + (j % 3) * 0.004f), fillPaint)
            }
        }

        // Wrapped straw bundle body
        val bw = rx * 0.96f
        val bh = ry * 0.50f
        fillPaint.color = applyAlpha(Color.rgb(201, 162, 79), alpha)
        canvas.drawCircle(cx - bw * 0.64f, cy, bh * 0.36f, fillPaint)
        rectF.set(cx + bw * 0.48f, cy - bh * 0.30f, cx + bw * 0.72f, cy + bh * 0.30f)
        canvas.drawRoundRect(rectF, minDim * 0.015f, minDim * 0.015f, fillPaint)

        rectF.set(cx - bw * 0.50f, cy - bh * 0.52f, cx + bw * 0.52f, cy + bh * 0.52f)
        fillPaint.color = applyAlpha(Color.rgb(247, 243, 234), alpha)
        canvas.drawRoundRect(rectF, bh * 0.40f, bh * 0.40f, fillPaint)
        strokePaint.color = applyAlpha(Color.rgb(207, 199, 180), alpha)
        strokePaint.strokeWidth = (minDim * 0.005f).coerceAtLeast(2f)
        canvas.drawRoundRect(rectF, bh * 0.40f, bh * 0.40f, strokePaint)

        // Bindings & red core splash
        fillPaint.color = applyAlpha(Color.rgb(122, 90, 48), alpha)
        canvas.drawRect(cx - bw * 0.32f, cy - bh * 0.56f, cx - bw * 0.27f, cy + bh * 0.56f, fillPaint)
        canvas.drawRect(cx + bw * 0.48f, cy - bh * 0.36f, cx + bw * 0.53f, cy + bh * 0.36f, fillPaint)

        rectF.set(cx - bw * 0.26f, cy - bh * 0.38f, cx + bw * 0.08f, cy + bh * 0.38f)
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 179, 38, 30)
        canvas.drawOval(rectF, fillPaint)

        // Sequential golden thorn pins
        strokePaint.color = applyAlpha(Color.rgb(216, 198, 144), alpha)
        strokePaint.strokeWidth = (minDim * 0.0055f).coerceAtLeast(2.2f)
        for (k in 0 until 15) {
            val pinAppear = ((p - k * 0.035f) * 6f).coerceIn(0f, 1f)
            if (pinAppear > 0.05f) {
                val px = cx - bw * 0.24f + (k % 5) * (bw * 0.11f)
                val py = cy - bh * 0.22f + (k / 5) * (bh * 0.28f) - (1f - pinAppear) * minDim * 0.04f
                canvas.drawLine(px, py, px + minDim * 0.01f, py - minDim * 0.036f, strokePaint)
            }
        }

        // Rose-water vial (right) + ash & incense sticks (left)
        val vialFade = ((p - 0.35f) * 4f).coerceIn(0f, 1f)
        if (vialFade > 0.05f) {
            val vx = cx + rx * 0.56f
            val vy = cy + ry * 0.48f
            rectF.set(vx - minDim * 0.022f, vy - minDim * 0.01f, vx + minDim * 0.022f, vy + minDim * 0.055f)
            fillPaint.color = Color.argb((alpha * vialFade).toInt(), 232, 180, 196)
            canvas.drawRoundRect(rectF, minDim * 0.01f, minDim * 0.01f, fillPaint)
            rectF.set(vx - minDim * 0.01f, vy - minDim * 0.032f, vx + minDim * 0.01f, vy - minDim * 0.005f)
            fillPaint.color = Color.argb((alpha * vialFade).toInt(), 217, 160, 179)
            canvas.drawRect(rectF, fillPaint)
        }

        val ashFade = ((p - 0.50f) * 4f).coerceIn(0f, 1f)
        if (ashFade > 0.05f) {
            val ax = cx - rx * 0.56f
            val ay = cy + ry * 0.52f
            rectF.set(ax - minDim * 0.052f, ay - minDim * 0.02f, ax + minDim * 0.052f, ay + minDim * 0.02f)
            fillPaint.color = Color.argb((alpha * ashFade).toInt(), 141, 141, 136)
            canvas.drawOval(rectF, fillPaint)
            strokePaint.color = Color.argb((alpha * ashFade).toInt(), 107, 74, 43)
            strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(1.8f)
            canvas.drawLine(ax - minDim * 0.016f, ay - minDim * 0.005f, ax - minDim * 0.025f, ay - minDim * 0.068f, strokePaint)
            canvas.drawLine(ax, ay - minDim * 0.005f, ax, ay - minDim * 0.072f, strokePaint)
            canvas.drawLine(ax + minDim * 0.016f, ay - minDim * 0.005f, ax + minDim * 0.025f, ay - minDim * 0.064f, strokePaint)
        }
    }

    private fun drawTravelArc(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(31, 75, 73), alpha),
            applyAlpha(Color.rgb(15, 37, 36), alpha)
        )
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val x1 = w * 0.21f
        val y1 = h * 0.34f
        val x2 = w * 0.79f
        val y2 = h * 0.34f
        val ctrlY = h * 0.14f

        // Subtle base guide track
        path.reset()
        path.moveTo(x1, y1)
        path.quadTo(w * 0.50f, ctrlY, x2, y2)
        strokePaint.color = Color.argb((alpha * 0.22f).toInt(), 241, 236, 224)
        strokePaint.strokeWidth = (minDim * 0.006f).coerceAtLeast(2.5f)
        canvas.drawPath(path, strokePaint)

        // Progressive glowing golden travel arc
        pathMeasure.setPath(path, false)
        subPath.reset()
        val arcFrac = (p * 1.45f).coerceIn(0.05f, 1f)
        pathMeasure.getSegment(0f, pathMeasure.length * arcFrac, subPath, true)
        strokePaint.color = applyAlpha(OCHRE, alpha)
        strokePaint.strokeWidth = (minDim * 0.010f).coerceAtLeast(4f)
        canvas.drawPath(subPath, strokePaint)

        // Origin & Destination Pins
        val pinR = minDim * 0.036f
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 232, 165, 72)
        canvas.drawCircle(x1, y1, pinR * (1.35f + 0.18f * abs(sin(t * 3.2f))), fillPaint)
        fillPaint.color = applyAlpha(OCHRE, alpha)
        canvas.drawCircle(x1, y1, pinR, fillPaint)

        fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 241, 236, 224)
        canvas.drawCircle(x2, y2, pinR * 1.35f, fillPaint)
        fillPaint.color = applyAlpha(FLOUR, alpha)
        canvas.drawCircle(x2, y2, pinR, fillPaint)

        // Large foreground talking citizen bust
        drawPersonFigure(
            canvas = canvas,
            cx = w * 0.50f,
            footY = h * 0.78f,
            scaleH = minDim * 0.42f,
            fillCol = Color.rgb(11, 21, 20),
            strokeCol = Color.rgb(111, 179, 165),
            talking = true,
            t = t,
            alpha = alpha
        )
    }

    private fun drawCrowdInquiry(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        val horizonY = h * 0.62f

        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(65, 82, 91), alpha),
            applyAlpha(Color.rgb(195, 183, 156), alpha)
        )
        canvas.drawRect(0f, 0f, w.toFloat(), horizonY + 4f, fillPaint)
        fillPaint.shader = null

        fillPaint.color = applyAlpha(Color.rgb(43, 50, 38), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), h.toFloat(), fillPaint)

        // Distant village backdrop
        drawStylizedTree(canvas, w * 0.14f, horizonY, minDim * 0.18f, t, alpha)
        drawStylizedTree(canvas, w * 0.86f, horizonY, minDim * 0.18f, t + 0.8f, alpha)

        // 5 animated citizen silhouettes
        val xFracs = floatArrayOf(0.15f, 0.30f, 0.47f, 0.64f, 0.80f)
        val yOffsets = floatArrayOf(0.08f, 0.07f, 0.10f, 0.075f, 0.09f)
        val sizes = floatArrayOf(0.24f, 0.25f, 0.29f, 0.25f, 0.27f)
        val colors = intArrayOf(
            Color.rgb(20, 32, 30),
            Color.rgb(28, 43, 42),
            Color.rgb(42, 58, 58),
            Color.rgb(20, 32, 30),
            Color.rgb(51, 64, 63)
        )
        for (i in xFracs.indices) {
            drawPersonFigure(
                canvas = canvas,
                cx = w * xFracs[i],
                footY = horizonY + h * yOffsets[i],
                scaleH = minDim * sizes[i],
                fillCol = colors[i],
                strokeCol = Color.TRANSPARENT,
                talking = i == 2,
                t = t + i * 0.45f,
                alpha = alpha
            )
        }

        // Giant popping ochre question mark
        val qScale = (0.85f + 0.18f * abs(sin(t * 2.8f))).coerceAtMost(1.06f)
        val qx = w * 0.50f
        val qy = h * 0.41f
        textPaint.textSize = minDim * 0.26f * qScale
        textPaint.style = Paint.Style.STROKE
        textPaint.strokeWidth = minDim * 0.022f
        textPaint.strokeJoin = Paint.Join.ROUND
        textPaint.color = applyAlpha(INK, alpha)
        canvas.drawText("?", qx, qy, textPaint)

        textPaint.style = Paint.Style.FILL
        textPaint.color = applyAlpha(OCHRE, alpha)
        canvas.drawText("?", qx, qy, textPaint)
    }

    private fun drawPolicePatrol(canvas: Canvas, w: Int, h: Int, p: Float, t: Float, alpha: Int) {
        val minDim = minOf(w, h).toFloat()
        val horizonY = h * 0.62f
        val roadH = h * 0.13f

        fillPaint.shader = cachedLinear(
            w, h,
            applyAlpha(Color.rgb(108, 138, 160), alpha),
            applyAlpha(Color.rgb(217, 210, 189), alpha)
        )
        canvas.drawRect(0f, 0f, w.toFloat(), horizonY + 4f, fillPaint)
        fillPaint.shader = null

        fillPaint.color = applyAlpha(Color.rgb(61, 74, 58), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), h.toFloat(), fillPaint)

        // Road surface + dashed center line
        fillPaint.color = applyAlpha(Color.rgb(42, 45, 48), alpha)
        canvas.drawRect(0f, horizonY, w.toFloat(), horizonY + roadH, fillPaint)

        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 221, 221, 221)
        strokePaint.strokeWidth = (minDim * 0.008f).coerceAtLeast(3f)
        strokePaint.pathEffect = dashEffect
        canvas.drawLine(0f, horizonY + roadH * 0.5f, w.toFloat(), horizonY + roadH * 0.5f, strokePaint)
        strokePaint.pathEffect = null

        // Tree + Police Station Building on right
        drawStylizedTree(canvas, w * 0.14f, horizonY, minDim * 0.22f, t, alpha)

        val stL = w * 0.60f
        val stW = minDim * 0.34f
        val stH = minDim * 0.23f
        val stTop = horizonY - stH
        fillPaint.color = applyAlpha(Color.rgb(201, 191, 168), alpha)
        canvas.drawRect(stL, stTop, stL + stW, horizonY, fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(107, 91, 74), alpha)
        canvas.drawRect(stL - stW * 0.04f, stTop - stH * 0.12f, stL + stW * 1.04f, stTop, fillPaint)
        // Blue station signboard
        fillPaint.color = applyAlpha(Color.rgb(31, 95, 168), alpha)
        canvas.drawRect(stL + stW * 0.14f, stTop + stH * 0.14f, stL + stW * 0.86f, stTop + stH * 0.40f, fillPaint)
        // Station door
        fillPaint.color = applyAlpha(Color.rgb(90, 59, 40), alpha)
        canvas.drawRect(stL + stW * 0.39f, stTop + stH * 0.54f, stL + stW * 0.61f, horizonY, fillPaint)

        // Driving Police Van with flashing red/blue beacon
        val vanW = minDim * 0.32f
        val vanH = vanW * 0.35f
        val vanX = -vanW * 0.35f + p * (w * 0.72f)
        val vanBaseY = horizonY + roadH * 0.62f

        // Van main cabin
        rectF.set(vanX, vanBaseY - vanH * 1.28f, vanX + vanW, vanBaseY - vanH * 0.24f)
        fillPaint.color = applyAlpha(Color.rgb(242, 242, 238), alpha)
        canvas.drawRoundRect(rectF, vanH * 0.16f, vanH * 0.16f, fillPaint)

        // Van cab upper roof
        rectF.set(vanX + vanW * 0.64f, vanBaseY - vanH * 1.62f, vanX + vanW, vanBaseY - vanH * 0.90f)
        canvas.drawRoundRect(rectF, vanH * 0.12f, vanH * 0.12f, fillPaint)

        // Blue police stripe + windshield
        fillPaint.color = applyAlpha(Color.rgb(31, 95, 168), alpha)
        canvas.drawRect(vanX, vanBaseY - vanH * 0.84f, vanX + vanW, vanBaseY - vanH * 0.68f, fillPaint)
        fillPaint.color = applyAlpha(Color.rgb(143, 196, 232), alpha)
        canvas.drawRect(vanX + vanW * 0.72f, vanBaseY - vanH * 1.50f, vanX + vanW * 0.94f, vanBaseY - vanH * 1.08f, fillPaint)

        // Alternating flashing siren light
        val isRedFlash = ((t * 4f).toInt() % 2 == 0)
        val sirenColor = if (isRedFlash) Color.rgb(221, 51, 51) else Color.rgb(51, 119, 221)
        fillPaint.color = Color.argb((alpha * 0.32f).toInt(), Color.red(sirenColor), Color.green(sirenColor), Color.blue(sirenColor))
        canvas.drawCircle(vanX + vanW * 0.82f, vanBaseY - vanH * 1.72f, vanH * 0.55f, fillPaint)
        rectF.set(vanX + vanW * 0.72f, vanBaseY - vanH * 1.80f, vanX + vanW * 0.92f, vanBaseY - vanH * 1.64f)
        fillPaint.color = applyAlpha(sirenColor, alpha)
        canvas.drawRoundRect(rectF, vanH * 0.05f, vanH * 0.05f, fillPaint)

        // Wheels
        fillPaint.color = applyAlpha(Color.rgb(17, 17, 17), alpha)
        canvas.drawCircle(vanX + vanW * 0.22f, vanBaseY - vanH * 0.24f, vanH * 0.28f, fillPaint)
        canvas.drawCircle(vanX + vanW * 0.79f, vanBaseY - vanH * 0.24f, vanH * 0.28f, fillPaint)
    }

    private fun drawStylizedTree(canvas: Canvas, cx: Float, groundY: Float, heightPx: Float, t: Float, alpha: Int) {
        val sway = sin(t * 1.8f) * heightPx * 0.02f
        fillPaint.color = applyAlpha(Color.rgb(59, 47, 34), alpha)
        canvas.drawRect(cx - heightPx * 0.032f, groundY - heightPx * 0.84f, cx + heightPx * 0.032f, groundY, fillPaint)

        fillPaint.color = applyAlpha(Color.rgb(42, 94, 67), alpha)
        rectF.set(cx - heightPx * 0.42f + sway, groundY - heightPx * 0.96f, cx + heightPx * 0.06f + sway, groundY - heightPx * 0.64f)
        canvas.drawOval(rectF, fillPaint)

        fillPaint.color = applyAlpha(Color.rgb(23, 64, 45), alpha)
        rectF.set(cx - heightPx * 0.06f + sway, groundY - heightPx * 0.99f, cx + heightPx * 0.44f + sway, groundY - heightPx * 0.67f)
        canvas.drawOval(rectF, fillPaint)

        fillPaint.color = applyAlpha(Color.rgb(31, 74, 53), alpha)
        rectF.set(cx - heightPx * 0.36f + sway, groundY - heightPx * 1.18f, cx + heightPx * 0.36f + sway, groundY - heightPx * 0.72f)
        canvas.drawOval(rectF, fillPaint)
    }

    private fun drawPersonFigure(
        canvas: Canvas,
        cx: Float,
        footY: Float,
        scaleH: Float,
        fillCol: Int,
        strokeCol: Int,
        talking: Boolean,
        t: Float,
        alpha: Int
    ) {
        val bobY = sin(t * 2.8f) * scaleH * 0.02f
        val py = footY + bobY
        val headR = scaleH * 0.125f
        val headCy = py - scaleH * 0.84f

        fillPaint.color = applyAlpha(fillCol, alpha)
        // Legs
        canvas.drawRect(cx - scaleH * 0.14f, py - scaleH * 0.25f, cx - scaleH * 0.03f, py, fillPaint)
        canvas.drawRect(cx + scaleH * 0.03f, py - scaleH * 0.25f, cx + scaleH * 0.14f, py, fillPaint)

        // Torso coat trapezoid
        path.reset()
        path.moveTo(cx - scaleH * 0.18f, py - scaleH * 0.68f)
        path.quadTo(cx, py - scaleH * 0.75f, cx + scaleH * 0.18f, py - scaleH * 0.68f)
        path.lineTo(cx + scaleH * 0.21f, py - scaleH * 0.24f)
        path.lineTo(cx - scaleH * 0.21f, py - scaleH * 0.24f)
        path.close()
        canvas.drawPath(path, fillPaint)
        canvas.drawCircle(cx, headCy, headR, fillPaint)

        if (strokeCol != Color.TRANSPARENT) {
            strokePaint.color = applyAlpha(strokeCol, alpha)
            strokePaint.strokeWidth = (scaleH * 0.018f).coerceAtLeast(2f)
            canvas.drawPath(path, strokePaint)
            canvas.drawCircle(cx, headCy, headR, strokePaint)
        }

        // Eyes & talking mouth
        fillPaint.color = applyAlpha(FLOUR, alpha)
        canvas.drawCircle(cx - headR * 0.34f, headCy - headR * 0.22f, headR * 0.13f, fillPaint)
        canvas.drawCircle(cx + headR * 0.34f, headCy - headR * 0.22f, headR * 0.13f, fillPaint)

        val mouthH = if (talking) headR * (0.14f + 0.16f * abs(sin(t * 9.5f))) else headR * 0.14f
        rectF.set(cx - headR * 0.26f, headCy + headR * 0.22f - mouthH * 0.5f, cx + headR * 0.26f, headCy + headR * 0.22f + mouthH * 0.5f)
        canvas.drawRoundRect(rectF, mouthH * 0.4f, mouthH * 0.4f, fillPaint)
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val combined = (Color.alpha(argb) * alpha) / 255
        return Color.argb(combined, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
