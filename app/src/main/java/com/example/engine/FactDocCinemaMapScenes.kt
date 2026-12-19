package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.graphics.Typeface
import com.example.engine.FactDocCinemaPrimitives.AMBER_GOLD
import com.example.engine.FactDocCinemaPrimitives.CRIMSON_ALERT
import com.example.engine.FactDocCinemaPrimitives.CYAN_NEON
import com.example.engine.FactDocCinemaPrimitives.MINT_NEON
import com.example.engine.FactDocCinemaPrimitives.TEXT_WHITE
import com.example.engine.FactDocCinemaPrimitives.argbMul
import com.example.engine.FactDocCinemaPrimitives.auxPath
import com.example.engine.FactDocCinemaPrimitives.drawDarkSatelliteRelief
import com.example.engine.FactDocCinemaPrimitives.drawFactDocFrameChrome
import com.example.engine.FactDocCinemaPrimitives.drawFactPill
import com.example.engine.FactDocCinemaPrimitives.drawFighterJetProfile
import com.example.engine.FactDocCinemaPrimitives.drawGlowingBangladeshMap
import com.example.engine.FactDocCinemaPrimitives.drawMagnifyingGlass
import com.example.engine.FactDocCinemaPrimitives.drawMinimalCharacter
import com.example.engine.FactDocCinemaPrimitives.drawStatusCrossOrCheck
import com.example.engine.FactDocCinemaPrimitives.drawWavingBangladeshFlag
import com.example.engine.FactDocCinemaPrimitives.easeOutBack
import com.example.engine.FactDocCinemaPrimitives.easeOutCubic
import com.example.engine.FactDocCinemaPrimitives.fillPaint
import com.example.engine.FactDocCinemaPrimitives.path
import com.example.engine.FactDocCinemaPrimitives.rectF
import com.example.engine.FactDocCinemaPrimitives.strokePaint
import com.example.engine.FactDocCinemaPrimitives.textPaint
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Renders the 6 geographic, defense, aviation, blueprint, and monument scenes
 * of Fact-Doc Cinema mode with zero sticker clutter.
 */
internal object FactDocCinemaMapScenes {

    fun drawSatelliteMapRadar(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val mapCx = wf * 0.50f
        val mapCy = hf * 0.45f
        val mapSize = minDim * 0.64f
        val slowZoom = 1.0f + 0.08f * easeOutCubic(progress)

        drawDarkSatelliteRelief(canvas, wf, hf, alpha, zoom = slowZoom)

        // Variant-specific geographic overlays on top of satellite relief
        when (spec.subVariant) {
            "COVERAGE_RINGS" -> {
                drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize, alpha, MINT_NEON, fillAlpha = 0.10f)
                val sites = listOf(
                    Triple("ঢাকা", 0.00f, -0.02f),
                    Triple("চট্টগ্রাম", 0.25f, 0.20f),
                    Triple("সিলেট", 0.26f, -0.22f),
                    Triple("যশোর", -0.18f, 0.08f),
                    Triple("বগুড়া", -0.14f, -0.20f)
                )
                val ringMaxR = mapSize * 0.34f
                sites.forEachIndexed { i, (city, dx, dy) ->
                    val reveal = ((progress - i * 0.11f) / 0.28f).coerceIn(0f, 1f)
                    if (reveal > 0.02f) {
                        val sx = mapCx + dx * mapSize
                        val sy = mapCy + dy * mapSize
                        val r = ringMaxR * easeOutCubic(reveal)
                        fillPaint.color = argbMul(MINT_NEON, 0.14f * reveal, alpha)
                        canvas.drawCircle(sx, sy, r, fillPaint)
                        strokePaint.color = argbMul(MINT_NEON, 0.72f * reveal, alpha)
                        strokePaint.strokeWidth = 2f
                        strokePaint.pathEffect = null
                        canvas.drawCircle(sx, sy, r, strokePaint)
                        fillPaint.color = argbMul(MINT_NEON, 1f, alpha)
                        canvas.drawCircle(sx, sy, 5f, fillPaint)
                        drawFactPill(canvas, city, sx, sy + 20f, minDim * 0.026f, MINT_NEON, alpha, bengaliFace)
                    }
                }
            }
            "CHINA_WATCH_EYE" -> {
                drawGlowingBangladeshMap(canvas, mapCx, mapCy + hf * 0.06f, mapSize * 0.85f, alpha, MINT_NEON, fillAlpha = 0.10f)
                val eyeCx = wf * 0.52f
                val eyeCy = hf * 0.30f
                val eyeW = minDim * 0.18f
                val eyeH = eyeW * 0.48f
                val scanProgress = easeOutCubic((progress * 1.4f).coerceIn(0f, 1f))
                // Crimson surveillance laser cone down to Bay of Bengal & Chattogram
                val targetX = wf * 0.50f
                val targetY = hf * (0.45f + 0.18f * scanProgress)
                strokePaint.color = argbMul(CRIMSON_ALERT, 0.78f, alpha)
                strokePaint.strokeWidth = 2.6f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(10f, 6f), -localMs / 40f)
                canvas.drawLine(eyeCx, eyeCy + eyeH * 0.4f, targetX, targetY, strokePaint)
                canvas.drawLine(eyeCx, eyeCy + eyeH * 0.4f, wf * 0.36f, hf * 0.39f, strokePaint)
                canvas.drawLine(eyeCx, eyeCy + eyeH * 0.4f, wf * 0.68f, hf * 0.40f, strokePaint)
                strokePaint.pathEffect = null

                // Glowing crimson eye silhouette
                path.reset()
                path.moveTo(eyeCx - eyeW, eyeCy)
                path.quadTo(eyeCx, eyeCy - eyeH * 1.35f, eyeCx + eyeW, eyeCy)
                path.quadTo(eyeCx, eyeCy + eyeH * 1.35f, eyeCx - eyeW, eyeCy)
                path.close()
                fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 30, 10, 14)
                canvas.drawPath(path, fillPaint)
                strokePaint.color = argbMul(CRIMSON_ALERT, 0.96f, alpha)
                strokePaint.strokeWidth = 3.5f
                canvas.drawPath(path, strokePaint)
                fillPaint.color = argbMul(CRIMSON_ALERT, 0.95f, alpha)
                canvas.drawCircle(eyeCx, eyeCy, eyeH * 0.48f, fillPaint)
                fillPaint.color = Color.argb(alpha, 10, 10, 14)
                canvas.drawCircle(eyeCx, eyeCy, eyeH * 0.22f, fillPaint)

                drawFactPill(canvas, "চীন", eyeCx, eyeCy - eyeH * 1.35f, minDim * 0.030f, CRIMSON_ALERT, alpha, bengaliFace)
                drawFactPill(canvas, "বঙ্গোপসাগর", targetX, targetY + 26f, minDim * 0.028f, CYAN_NEON, alpha, bengaliFace)
            }
            "POPULATION_18CR" -> {
                drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize * 1.05f, alpha, MINT_NEON, fillAlpha = 0.08f)
                // Crowd grid of glowing mint mini-figures inside map center
                val cols = 9
                val rows = 8
                val step = mapSize * 0.068f
                val startX = mapCx - (cols - 1) * step * 0.5f
                val startY = mapCy - (rows - 1) * step * 0.45f
                val litCount = ((progress * 1.35f).coerceIn(0f, 1f) * (cols * rows)).toInt()
                for (r in 0 until rows) {
                    for (c in 0 until cols) {
                        val idx = r * cols + c
                        if (idx <= litCount && ((r + c) % 7 != 0)) {
                            val px = startX + c * step
                            val py = startY + r * step
                            fillPaint.color = argbMul(MINT_NEON, 0.85f, alpha)
                            canvas.drawCircle(px, py - step * 0.24f, step * 0.16f, fillPaint)
                            rectF.set(px - step * 0.20f, py - step * 0.04f, px + step * 0.20f, py + step * 0.34f)
                            canvas.drawRoundRect(rectF, 3f, 3f, fillPaint)
                        }
                    }
                }
                // Hero "১৮ কোটি মানুষ" bottom display
                textPaint.typeface = headlineFace
                textPaint.textSize = minDim * 0.11f
                textPaint.color = argbMul(MINT_NEON, 0.98f, alpha)
                canvas.drawText("১৮", wf * 0.34f, hf * 0.69f, textPaint)
                textPaint.typeface = bengaliFace
                textPaint.textSize = minDim * 0.052f
                textPaint.color = argbMul(TEXT_WHITE, 0.96f, alpha)
                canvas.drawText("কোটি মানুষ", wf * 0.58f, hf * 0.685f, textPaint)
            }
            "ARMS_ROUTE", "PORT_TARGET" -> {
                drawGlowingBangladeshMap(canvas, mapCx - wf * 0.05f, mapCy, mapSize * 1.02f, alpha, MINT_NEON, fillAlpha = 0.10f)
                val targetX = mapCx + mapSize * 0.24f
                val targetY = mapCy + mapSize * 0.18f
                // Pulsing red target reticle on CHT / Chattogram port
                val pulseR = mapSize * (0.14f + 0.05f * sin(localMs / 210f))
                strokePaint.color = argbMul(CRIMSON_ALERT, 0.86f, alpha)
                strokePaint.strokeWidth = 3f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(12f, 8f), 0f)
                canvas.drawCircle(targetX, targetY, pulseR, strokePaint)
                strokePaint.pathEffect = null
                fillPaint.color = argbMul(AMBER_GOLD, 0.95f, alpha)
                canvas.drawCircle(targetX, targetY, 7f, fillPaint)

                // Curved dashed supply / corridor arcs from east/south-east
                strokePaint.color = argbMul(CRIMSON_ALERT, 0.92f, alpha)
                strokePaint.strokeWidth = 3.5f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(12f, 7f), -localMs / 25f)
                path.reset()
                path.moveTo(wf * 0.80f, hf * 0.38f)
                path.quadTo(wf * 0.72f, hf * 0.44f, targetX + 8f, targetY - 6f)
                canvas.drawPath(path, strokePaint)
                path.reset()
                path.moveTo(wf * 0.76f, hf * 0.66f)
                path.quadTo(wf * 0.70f, hf * 0.59f, targetX + 4f, targetY + 10f)
                canvas.drawPath(path, strokePaint)
                strokePaint.pathEffect = null

                val tagLabel = if (spec.subVariant == "PORT_TARGET") "চট্টগ্রাম বন্দর" else "পার্বত্য চট্টগ্রাম"
                drawFactPill(canvas, tagLabel, targetX - wf * 0.08f, targetY - pulseR - 18f, minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace)
            }
            "TWO_FRONT_1971" -> {
                drawGlowingBangladeshMap(canvas, wf * 0.68f, hf * 0.46f, mapSize * 0.56f, alpha, CRIMSON_ALERT, fillAlpha = 0.24f)
                // Western flank highlighted red
                fillPaint.color = argbMul(CRIMSON_ALERT, 0.26f, alpha)
                canvas.drawOval(wf * 0.14f, hf * 0.31f, wf * 0.36f, hf * 0.50f, fillPaint)
                strokePaint.color = argbMul(CRIMSON_ALERT, 0.90f, alpha)
                strokePaint.strokeWidth = 2.5f
                canvas.drawOval(wf * 0.14f, hf * 0.31f, wf * 0.36f, hf * 0.50f, strokePaint)
                // Curved dual front arrows pointing inward
                strokePaint.color = argbMul(CRIMSON_ALERT, 0.95f, alpha)
                strokePaint.strokeWidth = 4f
                path.reset()
                path.moveTo(wf * 0.32f, hf * 0.44f)
                path.quadTo(wf * 0.40f, hf * 0.47f, wf * 0.45f, hf * 0.48f)
                canvas.drawPath(path, strokePaint)
                path.reset()
                path.moveTo(wf * 0.65f, hf * 0.46f)
                path.quadTo(wf * 0.58f, hf * 0.47f, wf * 0.53f, hf * 0.48f)
                canvas.drawPath(path, strokePaint)
                drawFactPill(canvas, "পশ্চিম", wf * 0.25f, hf * 0.41f, minDim * 0.028f, CRIMSON_ALERT, alpha, bengaliFace)
                drawFactPill(canvas, "পূর্ব", wf * 0.68f, hf * 0.46f, minDim * 0.028f, CRIMSON_ALERT, alpha, bengaliFace)
            }
            "RIVER_BARRAGE" -> {
                drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize * 0.96f, alpha, MINT_NEON, fillAlpha = 0.10f)
                val damX = wf * 0.44f
                val damY = hf * 0.46f
                // Red barrage wall blocking glowing cyan water dots
                fillPaint.color = argbMul(CRIMSON_ALERT, 0.90f, alpha)
                rectF.set(damX - 42f, damY - 9f, damX + 42f, damY + 9f)
                canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
                for (i in 0 until 6) {
                    val bx = damX - 30f + i * 12f
                    val by = damY - 22f - (sin(localMs / 240f + i) * 5f)
                    fillPaint.color = argbMul(CYAN_NEON, 0.92f, alpha)
                    canvas.drawCircle(bx, by, 4.5f, fillPaint)
                }
                // Orange curved transit arc
                strokePaint.color = argbMul(AMBER_GOLD, 0.92f, alpha)
                strokePaint.strokeWidth = 3.8f
                path.reset()
                path.moveTo(wf * 0.30f, hf * 0.54f)
                path.quadTo(wf * 0.50f, hf * 0.46f, wf * 0.72f, hf * 0.49f)
                canvas.drawPath(path, strokePaint)
                drawFactPill(canvas, "ফারাক্কা ও তিস্তা", damX, damY - 46f, minDim * 0.028f, CRIMSON_ALERT, alpha, bengaliFace)
            }
            "SOVEREIGN_FLAG_MAP" -> {
                drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize * 1.05f, alpha, MINT_NEON, fillAlpha = 0.18f)
                drawWavingBangladeshFlag(canvas, wf * 0.74f, hf * 0.36f, minDim * 0.18f, localMs, alpha)
            }
            else -> {
                val geoMatch = BangladeshGeoAtlas.findMentionedLocations(
                    "${spec.headlineText} ${spec.pillPrimary} ${spec.chapterTitle}"
                )
                if (geoMatch.districts.isNotEmpty() || geoMatch.division != null) {
                    BangladeshMapRenderer.drawBangladeshMapGraphic(
                        canvas = canvas,
                        cx = mapCx,
                        cy = mapCy,
                        stageSize = mapSize * 1.15f,
                        focusDistrict = geoMatch.districts.firstOrNull(),
                        focusDivision = geoMatch.division,
                        extraDistricts = geoMatch.districts.drop(1),
                        progress = progress,
                        localMs = localMs,
                        alpha = alpha,
                        headlineFace = headlineFace,
                        bengaliFace = bengaliFace,
                        monoFace = Typeface.MONOSPACE,
                        compactStickerMode = false
                    )
                } else {
                    // Signature RADAR_SWEEP over glowing Bangladesh map
                    drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize, alpha, MINT_NEON, fillAlpha = 0.14f)
                }
                val radarR = mapSize * 0.56f
                // Concentric dashed radar rings
                strokePaint.color = argbMul(MINT_NEON, 0.36f, alpha)
                strokePaint.strokeWidth = 1.8f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(8f, 8f), 0f)
                canvas.drawCircle(mapCx, mapCy, radarR * 0.48f, strokePaint)
                canvas.drawCircle(mapCx, mapCy, radarR, strokePaint)
                strokePaint.pathEffect = null

                // Rotating radar sweep beam
                val sweepDeg = ((localMs % 3200L) / 3200f) * 360f
                val rad = Math.toRadians(sweepDeg.toDouble()).toFloat()
                strokePaint.color = argbMul(MINT_NEON, 0.95f, alpha)
                strokePaint.strokeWidth = 3.2f
                canvas.drawLine(mapCx, mapCy, mapCx + cos(rad) * radarR, mapCy + sin(rad) * radarR, strokePaint)

                // Radar sweep wedge glow
                fillPaint.color = argbMul(MINT_NEON, 0.14f, alpha)
                rectF.set(mapCx - radarR, mapCy - radarR, mapCx + radarR, mapCy + radarR)
                canvas.drawArc(rectF, sweepDeg - 36f, 36f, true, fillPaint)

                // Dashed intruding jet track arrow across upper airspace
                if (progress > 0.25f) {
                    val tFly = ((progress - 0.25f) / 0.75f).coerceIn(0f, 1f)
                    val flyX = wf * (0.20f + 0.58f * tFly)
                    drawFighterJetProfile(
                        canvas = canvas,
                        cx = flyX,
                        cy = mapCy - mapSize * 0.18f,
                        length = minDim * 0.32f,
                        alpha = (alpha * 0.85f).toInt(),
                        blueprintDashed = true
                    )
                }
            }
        }

        // Top HUD chrome (kept sharp over satellite relief)
        drawFactDocFrameChrome(
            canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace,
            glowColor = Color.rgb(6, 20, 18), showStars = false
        )

        // Hero big mint stat number (e.g., "৫০ বছর")
        if (spec.heroNumber.isNotBlank() && spec.subVariant != "POPULATION_18CR") {
            val scaleIn = easeOutBack((progress * 3.5f).coerceIn(0f, 1f))
            canvas.save()
            canvas.scale(scaleIn, scaleIn, wf * 0.5f, hf * 0.23f)
            textPaint.typeface = headlineFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = minDim * 0.115f
            textPaint.color = argbMul(MINT_NEON, 0.98f, alpha)
            canvas.drawText(spec.heroNumber.take(14), wf * 0.5f, hf * 0.25f, textPaint)
            canvas.restore()
        }

        // Suppress "মূল তথ্য" / lower fact pills on MAP scenes so map graphics and caption pill never overlap
        if (RenderGuard.shouldShowFactCard(isMapVisual = true, factDocSpec = spec.type.name)) {
            if (spec.pillPrimary.isNotBlank()) {
                val border = if (spec.subVariant in listOf("CHINA_WATCH_EYE", "ARMS_ROUTE", "TWO_FRONT_1971", "RIVER_BARRAGE", "SHADOW_DOMINANCE")) {
                    CRIMSON_ALERT
                } else {
                    MINT_NEON
                }
                drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * SafeZones9x16.factCardZone.centerYNorm(), minDim * 0.032f, border, alpha, bengaliFace, maxWidth = wf * 0.78f)
            }
            if (spec.pillSecondary.isNotBlank() && spec.pillSecondary != spec.pillPrimary) {
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * (SafeZones9x16.factCardZone.bottomNorm() - 0.02f), minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace, maxWidth = wf * 0.78f)
            }
        }
    }

    fun drawJetRunwayXrayScan(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace)

        when (spec.subVariant) {
            "JET_XRAY" -> {
                val jetCy = hf * 0.30f
                drawFighterJetProfile(canvas, wf * 0.50f, jetCy, minDim * 0.78f, alpha, showRustPatches = true)
                // Magnified circular X-ray engine zoom below
                val lensCx = wf * 0.50f
                val lensCy = hf * 0.53f
                val lensR = minDim * 0.20f
                val isBrokenPhase = progress > 0.42f
                val ringCol = if (isBrokenPhase) CRIMSON_ALERT else CYAN_NEON

                // Connector stem from jet engine bay to zoom circle
                strokePaint.color = argbMul(ringCol, 0.85f, alpha)
                strokePaint.strokeWidth = 2.4f
                canvas.drawCircle(wf * 0.34f, jetCy + 6f, 18f, strokePaint)
                canvas.drawLine(wf * 0.36f, jetCy + 22f, lensCx - lensR * 0.45f, lensCy - lensR * 0.85f, strokePaint)

                // Dark zoom circle with turbine blades + cracking engine core
                fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 8, 16, 28)
                canvas.drawCircle(lensCx, lensCy, lensR, fillPaint)
                strokePaint.color = argbMul(ringCol, 0.96f, alpha)
                strokePaint.strokeWidth = 3.6f
                canvas.drawCircle(lensCx, lensCy, lensR, strokePaint)

                // Engine housing inside lens
                strokePaint.color = Color.argb(alpha, 148, 163, 184)
                strokePaint.strokeWidth = 2.6f
                rectF.set(lensCx - lensR * 0.68f, lensCy - lensR * 0.34f, lensCx + lensR * 0.62f, lensCy + lensR * 0.34f)
                canvas.drawRoundRect(rectF, 10f, 10f, strokePaint)
                // Spinning turbine ovals
                for (i in 0..2) {
                    val tx = lensCx - lensR * 0.44f + i * (lensR * 0.16f)
                    val spinH = lensR * (0.20f + 0.08f * sin(localMs / 90f + i))
                    canvas.drawOval(tx - 6f, lensCy - spinH, tx + 6f, lensCy + spinH, strokePaint)
                }
                // Faulty core block + red lightning crack
                strokePaint.color = argbMul(if (isBrokenPhase) CRIMSON_ALERT else CYAN_NEON, 0.96f, alpha)
                rectF.set(lensCx + lensR * 0.06f, lensCy - lensR * 0.22f, lensCx + lensR * 0.48f, lensCy + lensR * 0.22f)
                canvas.drawRoundRect(rectF, 6f, 6f, strokePaint)
                if (isBrokenPhase) {
                    strokePaint.color = argbMul(CRIMSON_ALERT, 1f, alpha)
                    strokePaint.strokeWidth = 4f
                    path.reset()
                    path.moveTo(lensCx + lensR * 0.24f, lensCy - lensR * 0.18f)
                    path.lineTo(lensCx + lensR * 0.16f, lensCy)
                    path.lineTo(lensCx + lensR * 0.32f, lensCy + lensR * 0.04f)
                    path.lineTo(lensCx + lensR * 0.22f, lensCy + lensR * 0.20f)
                    canvas.drawPath(path, strokePaint)
                }
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.70f, minDim * 0.032f, ringCol, alpha, bengaliFace)
            }
            "JET_BLUEPRINT" -> {
                drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.20f, minDim * 0.030f, CYAN_NEON, alpha, bengaliFace)
                drawFighterJetProfile(canvas, wf * 0.50f, hf * 0.30f, minDim * 0.62f, alpha, blueprintDashed = true)
                // Announcement megaphone + two official documents below ("আগ্রহপত্র" & "চুক্তি")
                val docY = hf * 0.56f
                val docW = minDim * 0.21f
                val docH = docW * 1.32f
                listOf(Triple("আগ্রহপত্র", wf * 0.30f, CYAN_NEON), Triple("চুক্তি", wf * 0.70f, AMBER_GOLD)).forEachIndexed { i, (label, dx, col) ->
                    val rev = easeOutBack(((progress - i * 0.22f) / 0.35f).coerceIn(0f, 1f))
                    if (rev > 0.02f) {
                        canvas.save()
                        canvas.scale(rev, rev, dx, docY)
                        fillPaint.color = Color.argb(alpha, 248, 245, 236)
                        rectF.set(dx - docW / 2f, docY - docH / 2f, dx + docW / 2f, docY + docH / 2f)
                        canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
                        textPaint.typeface = bengaliFace
                        textPaint.textSize = minDim * 0.028f
                        textPaint.color = Color.argb(alpha, 15, 23, 42)
                        canvas.drawText(label, dx, docY - docH * 0.22f, textPaint)
                        strokePaint.color = Color.argb(alpha, 148, 163, 184)
                        strokePaint.strokeWidth = 3f
                        for (l in 0..2) {
                            val ly = docY - docH * 0.02f + l * 14f
                            canvas.drawLine(dx - docW * 0.32f, ly, dx + docW * 0.32f, ly, strokePaint)
                        }
                        canvas.restore()
                    }
                }
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.71f, minDim * 0.030f, AMBER_GOLD, alpha, bengaliFace)
            }
            "JET_GAUGE" -> {
                // 3 ascending vertical jet silhouettes + glowing mint power speedometer gauge
                val lift = easeOutCubic(progress) * hf * 0.10f
                val positions = listOf(wf * 0.24f to hf * 0.36f, wf * 0.50f to hf * 0.27f, wf * 0.76f to hf * 0.36f)
                positions.forEachIndexed { idx, (jx, jy) ->
                    val curY = jy - lift * (if (idx == 1) 1.25f else 0.9f)
                    // Exhaust trail
                    strokePaint.color = argbMul(MINT_NEON, 0.45f, alpha)
                    strokePaint.strokeWidth = 2.6f
                    canvas.drawLine(jx, curY + 26f, jx, curY + 92f, strokePaint)
                    canvas.save()
                    canvas.rotate(-90f, jx, curY)
                    drawFighterJetProfile(canvas, jx, curY, minDim * 0.24f, alpha)
                    canvas.restore()
                }
                // Semi-circular glowing speedometer gauge
                val gCx = wf * 0.50f
                val gCy = hf * 0.62f
                val gR = minDim * 0.16f
                rectF.set(gCx - gR, gCy - gR, gCx + gR, gCy + gR)
                strokePaint.color = Color.argb((alpha * 0.25f).toInt(), 148, 163, 184)
                strokePaint.strokeWidth = 12f
                canvas.drawArc(rectF, 180f, 180f, false, strokePaint)
                strokePaint.color = argbMul(MINT_NEON, 0.95f, alpha)
                val sweep = 180f * (0.25f + 0.68f * easeOutCubic(progress))
                canvas.drawArc(rectF, 180f, sweep, false, strokePaint)
                val needleRad = Math.toRadians((180f + sweep).toDouble()).toFloat()
                strokePaint.color = argbMul(TEXT_WHITE, 1f, alpha)
                strokePaint.strokeWidth = 4.5f
                canvas.drawLine(gCx, gCy, gCx + cos(needleRad) * (gR * 0.78f), gCy + sin(needleRad) * (gR * 0.78f), strokePaint)
                fillPaint.color = argbMul(TEXT_WHITE, 1f, alpha)
                canvas.drawCircle(gCx, gCy, 7f, fillPaint)
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.70f, minDim * 0.030f, MINT_NEON, alpha, bengaliFace)
            }
            "JET_DUAL_COMPARE" -> {
                val shift = (progress - 0.5f) * wf * 0.12f
                drawFighterJetProfile(canvas, wf * 0.46f + shift, hf * 0.34f, minDim * 0.68f, alpha, afterburnerPulse = 0.8f)
                drawFactPill(canvas, "ইউরোফাইটার টাইফুন", wf * 0.50f, hf * 0.24f, minDim * 0.028f, CYAN_NEON, alpha, bengaliFace)
                drawFighterJetProfile(canvas, wf * 0.54f - shift, hf * 0.54f, minDim * 0.68f, alpha, facingRight = false, afterburnerPulse = 0.8f)
                drawFactPill(canvas, "জে-১০সি", wf * 0.50f, hf * 0.65f, minDim * 0.030f, MINT_NEON, alpha, bengaliFace)
            }
            "JET_FLYING_ALERT" -> {
                val drift = ((localMs % 4000L) / 4000f) * wf
                // Moving dark cloud bands
                fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 148, 163, 184)
                for (i in 0..3) {
                    val cx = ((wf * 1.2f - (drift + i * wf * 0.35f) % (wf * 1.3f)))
                    val cy = hf * (0.28f + i * 0.11f)
                    canvas.drawOval(cx - 90f, cy - 16f, cx + 90f, cy + 16f, fillPaint)
                }
                val hover = sin(localMs / 280f) * 8f
                drawFighterJetProfile(canvas, wf * 0.48f, hf * 0.44f + hover, minDim * 0.74f, alpha, afterburnerPulse = 0.7f + 0.3f * sin(localMs / 80f))
                // Dashed sky dome arc below
                strokePaint.color = argbMul(CYAN_NEON, 0.52f, alpha)
                strokePaint.strokeWidth = 2.4f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(10f, 8f), 0f)
                rectF.set(wf * 0.12f, hf * 0.56f, wf * 0.88f, hf * 0.92f)
                canvas.drawArc(rectF, 195f, 150f, false, strokePaint)
                strokePaint.pathEffect = null
                drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.58f, minDim * 0.032f, CYAN_NEON, alpha, bengaliFace)
                drawFactPill(canvas, spec.pillSecondary, wf * 0.72f, hf * 0.28f, minDim * 0.026f, AMBER_GOLD, alpha, bengaliFace)
            }
            else -> {
                // Signature JET_SPOTLIGHT on night runway with overhead triangular spotlight beam + retired silhouettes
                val runwayY = hf * 0.58f
                // Overhead spotlight triangle
                fillPaint.shader = LinearGradient(
                    wf * 0.5f, hf * 0.18f, wf * 0.5f, runwayY,
                    intArrayOf(
                        Color.argb((alpha * 0.28f).toInt(), 56, 189, 248),
                        Color.argb((alpha * 0.03f).toInt(), 56, 189, 248)
                    ),
                    null,
                    Shader.TileMode.CLAMP
                )
                path.reset()
                path.moveTo(wf * 0.48f, hf * 0.18f)
                path.lineTo(wf * 0.52f, hf * 0.18f)
                path.lineTo(wf * 0.86f, runwayY)
                path.lineTo(wf * 0.14f, runwayY)
                path.close()
                canvas.drawPath(path, fillPaint)
                fillPaint.shader = null

                // Runway pavement + dashed center line
                fillPaint.color = Color.argb(alpha, 15, 23, 36)
                canvas.drawRect(0f, runwayY, wf, runwayY + hf * 0.055f, fillPaint)
                strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 203, 213, 225)
                strokePaint.strokeWidth = 3f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(24f, 16f), 0f)
                canvas.drawLine(0f, runwayY + hf * 0.026f, wf, runwayY + hf * 0.026f, strokePaint)
                strokePaint.pathEffect = null

                // 3 small retired jets above
                if (progress > 0.35f) {
                    val rev = easeOutCubic(((progress - 0.35f) / 0.35f).coerceIn(0f, 1f))
                    val miniA = (alpha * 0.65f * rev).toInt()
                    drawFighterJetProfile(canvas, wf * 0.24f, hf * 0.29f, minDim * 0.22f, miniA)
                    drawFighterJetProfile(canvas, wf * 0.50f, hf * 0.29f, minDim * 0.22f, miniA)
                    drawFighterJetProfile(canvas, wf * 0.76f, hf * 0.29f, minDim * 0.22f, miniA)
                }

                // Hero jet sliding onto runway
                val slideX = wf * (0.38f + 0.12f * easeOutCubic((progress * 2.2f).coerceIn(0f, 1f)))
                drawFighterJetProfile(canvas, slideX, runwayY - minDim * 0.08f, minDim * 0.78f, alpha, showRustPatches = true)

                drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.40f, minDim * 0.032f, CYAN_NEON, alpha, bengaliFace)
                if (progress > 0.48f) {
                    drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.67f, minDim * 0.030f, AMBER_GOLD, alpha, bengaliFace)
                }
            }
        }
    }

    fun drawMonumentFlagSearch(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val glow = when (spec.subVariant) {
            "SUNRISE_PRIDE" -> Color.rgb(120, 72, 34)
            else -> Color.rgb(66, 16, 22)
        }
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = glow)

        when (spec.subVariant) {
            "HEROES_1971" -> {
                // Dark mountain horizon
                fillPaint.color = Color.argb(alpha, 12, 24, 20)
                path.reset()
                path.moveTo(0f, hf * 0.68f)
                path.lineTo(wf * 0.25f, hf * 0.56f)
                path.lineTo(wf * 0.55f, hf * 0.61f)
                path.lineTo(wf * 0.82f, hf * 0.55f)
                path.lineTo(wf, hf * 0.63f)
                path.lineTo(wf, hf * 0.76f)
                path.lineTo(0f, hf * 0.76f)
                path.close()
                canvas.drawPath(path, fillPaint)

                // Top "১৯৭১" badge + crossed-out modern rifle
                drawFactPill(canvas, "১৯৭১", wf * 0.50f, hf * 0.21f, minDim * 0.034f, MINT_NEON, alpha, bengaliFace)
                // Crossed rifle graphic
                strokePaint.color = Color.argb((alpha * 0.70f).toInt(), 148, 163, 184)
                strokePaint.strokeWidth = 6f
                canvas.drawLine(wf * 0.36f, hf * 0.33f, wf * 0.64f, hf * 0.33f, strokePaint)
                drawStatusCrossOrCheck(canvas, wf * 0.50f, hf * 0.33f, minDim * 0.11f, true, progress * 2.2f, alpha)
                drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.42f, minDim * 0.028f, CRIMSON_ALERT, alpha, bengaliFace)

                // Central waving Bangladesh flag + Farmer (left) + Student with book (right)
                drawWavingBangladeshFlag(canvas, wf * 0.49f, hf * 0.67f, minDim * 0.34f, localMs, alpha)
                val rise = easeOutCubic((progress * 2f).coerceIn(0f, 1f))
                drawMinimalCharacter(canvas, wf * 0.27f, hf * (0.76f - 0.06f * rise), minDim * 0.25f, Color.rgb(226, 232, 240), alpha)
                drawMinimalCharacter(canvas, wf * 0.72f, hf * (0.76f - 0.06f * rise), minDim * 0.25f, Color.rgb(37, 99, 235), alpha, holdingBook = true)
            }
            "SUNRISE_PRIDE" -> {
                // Warm golden dawn horizon glow
                fillPaint.shader = RadialGradient(
                    wf * 0.5f, hf * 0.64f, wf * 0.72f,
                    intArrayOf(
                        Color.argb((alpha * 0.62f).toInt(), 217, 119, 6),
                        Color.argb((alpha * 0.18f).toInt(), 120, 53, 15),
                        Color.argb(0, 5, 10, 20)
                    ),
                    null,
                    Shader.TileMode.CLAMP
                )
                canvas.drawRect(0f, hf * 0.25f, wf, hf * 0.74f, fillPaint)
                fillPaint.shader = null

                // Hill ridge silhouette
                fillPaint.color = Color.argb(alpha, 10, 24, 20)
                path.reset()
                path.moveTo(0f, hf * 0.70f)
                path.lineTo(wf * 0.18f, hf * 0.61f)
                path.lineTo(wf * 0.42f, hf * 0.67f)
                path.lineTo(wf * 0.72f, hf * 0.59f)
                path.lineTo(wf, hf * 0.68f)
                path.lineTo(wf, hf * 0.76f)
                path.lineTo(0f, hf * 0.76f)
                path.close()
                canvas.drawPath(path, fillPaint)

                // Citizen gazing up along dotted sky ray + waving flag on hill
                drawMinimalCharacter(canvas, wf * 0.26f, hf * 0.70f, minDim * 0.22f, Color.rgb(16, 185, 129), alpha)
                strokePaint.color = argbMul(MINT_NEON, 0.55f, alpha)
                strokePaint.strokeWidth = 2.4f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(6f, 6f), 0f)
                canvas.drawLine(wf * 0.29f, hf * 0.55f, wf * 0.46f, hf * 0.28f, strokePaint)
                strokePaint.pathEffect = null

                drawWavingBangladeshFlag(canvas, wf * 0.74f, hf * 0.68f, minDim * 0.28f, localMs, alpha)

                // Big editorial sky declaration
                textPaint.typeface = bengaliFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = minDim * 0.068f
                textPaint.color = argbMul(TEXT_WHITE, 0.96f, alpha)
                canvas.drawText(spec.pillPrimary, wf * 0.50f, hf * 0.31f, textPaint)
                drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.40f, minDim * 0.032f, MINT_NEON, alpha, bengaliFace)
            }
            else -> {
                // Iconic Shaheed Minar + Crimson Sun + Waving Flag + Animated Magnifying Glass scan
                val baseY = hf * 0.61f
                val cx = wf * 0.50f
                val sunR = minDim * 0.145f
                fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 220, 38, 38)
                canvas.drawCircle(cx, baseY - minDim * 0.19f, sunR, fillPaint)

                // Stepped platform
                fillPaint.color = Color.argb(alpha, 51, 65, 85)
                rectF.set(cx - minDim * 0.36f, baseY, cx + minDim * 0.36f, baseY + 14f)
                canvas.drawRect(rectF, fillPaint)
                fillPaint.color = Color.argb(alpha, 30, 41, 59)
                rectF.set(cx - minDim * 0.41f, baseY + 14f, cx + minDim * 0.41f, baseY + 28f)
                canvas.drawRect(rectF, fillPaint)

                // 5 White Shaheed Minar pillars
                fillPaint.color = Color.argb(alpha, 241, 245, 249)
                val pw = minDim * 0.022f
                // Center tall frame
                canvas.drawRect(cx - minDim * 0.09f, baseY - minDim * 0.32f, cx - minDim * 0.09f + pw, baseY, fillPaint)
                canvas.drawRect(cx + minDim * 0.09f - pw, baseY - minDim * 0.32f, cx + minDim * 0.09f, baseY, fillPaint)
                // Slanted top arch of center pillar
                strokePaint.color = Color.argb(alpha, 241, 245, 249)
                strokePaint.strokeWidth = pw * 1.15f
                canvas.drawLine(cx - minDim * 0.08f, baseY - minDim * 0.31f, cx, baseY - minDim * 0.38f, strokePaint)
                canvas.drawLine(cx, baseY - minDim * 0.38f, cx + minDim * 0.08f, baseY - minDim * 0.31f, strokePaint)
                // Side pillars
                canvas.drawRect(cx - minDim * 0.17f, baseY - minDim * 0.25f, cx - minDim * 0.17f + pw, baseY, fillPaint)
                canvas.drawRect(cx + minDim * 0.17f - pw, baseY - minDim * 0.25f, cx + minDim * 0.17f, baseY, fillPaint)
                canvas.drawRect(cx - minDim * 0.24f, baseY - minDim * 0.19f, cx - minDim * 0.24f + pw, baseY, fillPaint)
                canvas.drawRect(cx + minDim * 0.24f - pw, baseY - minDim * 0.19f, cx + minDim * 0.24f, baseY, fillPaint)

                drawWavingBangladeshFlag(canvas, cx - minDim * 0.36f, baseY + 8f, minDim * 0.22f, localMs, alpha)

                // Animated neon green magnifying glass sweeping across top-right
                val sweepX = cx + minDim * (0.08f + 0.14f * sin(localMs / 550f))
                val sweepY = baseY - minDim * 0.26f
                drawMagnifyingGlass(canvas, sweepX, sweepY, minDim * 0.068f, MINT_NEON, alpha)

                drawFactPill(canvas, spec.pillPrimary, cx, hf * 0.23f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
                drawFactPill(canvas, spec.pillSecondary, cx, hf * 0.69f, minDim * 0.028f, MINT_NEON, alpha, bengaliFace)
            }
        }
    }

    fun drawBlueprintPuppetCut(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(
            canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace,
            glowColor = Color.rgb(10, 32, 54), showBlueprintGrid = true
        )

        val mapCx = wf * 0.50f
        val mapCy = hf * 0.49f
        val mapSize = minDim * 0.56f
        val isCut = spec.subVariant == "SCISSORS_CUT"
        val mapBorderCol = if (isCut) MINT_NEON else CYAN_NEON

        drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize, alpha, mapBorderCol, fillAlpha = 0.08f)

        // Puppet control wooden crossbar + red hand silhouette above
        val sway = if (isCut && progress > 0.55f) 0f else sin(localMs / 360f) * 14f
        val barY = hf * 0.29f
        strokePaint.color = Color.argb(alpha, 180, 118, 64)
        strokePaint.strokeWidth = 7f
        strokePaint.pathEffect = null
        canvas.drawLine(mapCx - minDim * 0.22f, barY + sway * 0.25f, mapCx + minDim * 0.22f, barY - sway * 0.25f, strokePaint)

        // Glowing crimson hand gripping crossbar
        strokePaint.color = argbMul(CRIMSON_ALERT, 0.94f, alpha)
        strokePaint.strokeWidth = 4f
        rectF.set(mapCx - 26f + sway * 0.3f, barY - 46f, mapCx + 18f + sway * 0.3f, barY - 4f)
        canvas.drawRoundRect(rectF, 12f, 12f, strokePaint)

        // 3 vertical puppet strings descending onto the map
        val stringXs = listOf(mapCx - minDim * 0.14f, mapCx, mapCx + minDim * 0.14f)
        val cutDone = isCut && progress > 0.58f
        strokePaint.color = Color.argb((alpha * 0.62f).toInt(), 226, 232, 240)
        strokePaint.strokeWidth = 2.2f
        stringXs.forEach { sx ->
            if (!cutDone) {
                canvas.drawLine(sx, barY, sx, mapCy - mapSize * 0.06f, strokePaint)
            } else {
                // Snapped strings recoiling up & down
                canvas.drawLine(sx, barY, sx, barY + 26f, strokePaint)
                canvas.drawLine(sx, mapCy - mapSize * 0.18f, sx, mapCy - mapSize * 0.06f, strokePaint)
            }
        }

        // Animated glowing mint scissors cutting across strings when SCISSORS_CUT
        if (isCut) {
            val scX = wf * (0.88f - 0.52f * easeOutCubic(progress))
            val scY = (barY + mapCy - mapSize * 0.12f) * 0.5f
            val openDeg = if (progress > 0.55f) 4f else 22f
            canvas.save()
            canvas.translate(scX, scY)
            strokePaint.color = argbMul(MINT_NEON, 0.98f, alpha)
            strokePaint.strokeWidth = 4.5f
            canvas.drawCircle(22f, -14f, 12f, strokePaint)
            canvas.drawCircle(22f, 14f, 12f, strokePaint)
            canvas.save()
            canvas.rotate(openDeg)
            canvas.drawLine(8f, 0f, -54f, -6f, strokePaint)
            canvas.restore()
            canvas.save()
            canvas.rotate(-openDeg)
            canvas.drawLine(8f, 0f, -54f, 6f, strokePaint)
            canvas.restore()
            canvas.restore()
        }

        drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.66f, minDim * 0.030f, CRIMSON_ALERT, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.72f, minDim * 0.028f, mapBorderCol, alpha, bengaliFace)
    }

    fun drawAirDefenseInterceptArc(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = Color.rgb(12, 36, 52))

        val groundY = hf * 0.67f
        // Ground horizon line
        strokePaint.color = Color.argb((alpha * 0.40f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = 2.4f
        canvas.drawLine(wf * 0.06f, groundY, wf * 0.94f, groundY, strokePaint)

        // Top animated distance ruler ("২৫০+ কিলোমিটার")
        val distY = hf * 0.22f
        val countDisplay = if (spec.countValue >= 50) {
            "${SvgVectorSceneRenderer.toBengaliDigits((spec.countValue * easeOutCubic((progress * 1.8f).coerceIn(0f, 1f))).toInt().toString())}+ কিলোমিটার"
        } else {
            spec.heroNumber.ifBlank { "২৫০+ কিলোমিটার" }
        }
        textPaint.typeface = bengaliFace
        textPaint.textSize = minDim * 0.048f
        textPaint.color = argbMul(CYAN_NEON, 0.96f, alpha)
        canvas.drawText(countDisplay, wf * 0.50f, distY - 12f, textPaint)
        strokePaint.color = argbMul(MINT_NEON, 0.78f, alpha)
        strokePaint.strokeWidth = 2.4f
        canvas.drawLine(wf * 0.08f, distY + 6f, wf * 0.92f, distY + 6f, strokePaint)

        // Left: Mobile SAM Launcher Truck with elevated missile tubes
        val truckX = wf * 0.28f
        val truckW = minDim * 0.42f
        val truckH = minDim * 0.09f
        fillPaint.color = Color.argb(alpha, 54, 83, 47)
        rectF.set(truckX - truckW * 0.42f, groundY - truckH, truckX + truckW * 0.48f, groundY - truckH * 0.25f)
        canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
        // Cab
        rectF.set(truckX + truckW * 0.26f, groundY - truckH * 1.45f, truckX + truckW * 0.50f, groundY - truckH * 0.25f)
        canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
        // Wheels
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        for (i in 0..3) {
            val wx = truckX - truckW * 0.30f + i * truckW * 0.24f
            canvas.drawCircle(wx, groundY - truckH * 0.22f, truckH * 0.28f, fillPaint)
            strokePaint.color = Color.argb(alpha, 100, 116, 139)
            strokePaint.strokeWidth = 2.5f
            canvas.drawCircle(wx, groundY - truckH * 0.22f, truckH * 0.28f, strokePaint)
        }
        // Elevating missile canister tubes
        val elevDeg = -76f * easeOutCubic((progress * 2.5f).coerceIn(0f, 1f))
        canvas.save()
        canvas.translate(truckX - truckW * 0.28f, groundY - truckH * 0.95f)
        canvas.rotate(elevDeg)
        fillPaint.color = Color.argb(alpha, 77, 107, 62)
        rectF.set(0f, -truckH * 0.52f, truckW * 0.54f, truckH * 0.08f)
        canvas.drawRoundRect(rectF, 6f, 6f, fillPaint)
        strokePaint.color = Color.argb(alpha, 20, 34, 22)
        strokePaint.strokeWidth = 2f
        canvas.drawRoundRect(rectF, 6f, 6f, strokePaint)
        canvas.restore()

        // Right: Phased-array Radar Truck
        val radX = wf * 0.78f
        fillPaint.color = Color.argb(alpha, 54, 83, 47)
        rectF.set(radX - 38f, groundY - 34f, radX + 42f, groundY - 10f)
        canvas.drawRoundRect(rectF, 5f, 5f, fillPaint)
        // Glowing blue radar panel
        fillPaint.color = argbMul(CYAN_NEON, 0.36f, alpha)
        rectF.set(radX - 32f, groundY - 82f, radX + 12f, groundY - 38f)
        canvas.drawRect(rectF, fillPaint)
        strokePaint.color = argbMul(CYAN_NEON, 0.90f, alpha)
        strokePaint.strokeWidth = 2f
        canvas.drawRect(rectF, strokePaint)

        // Curved Interceptor Missile Trajectory & Mid-Air Destruction Shockwave
        val launchX = truckX - truckW * 0.16f
        val launchY = groundY - truckH * 2.2f
        val impactX = wf * 0.64f
        val impactY = hf * 0.34f
        val flyT = ((progress - 0.18f) / 0.52f).coerceIn(0f, 1f)

        // Incoming target jet from right
        val enemyX = wf * (0.94f - 0.30f * flyT)
        if (progress < 0.74f) {
            drawFighterJetProfile(canvas, enemyX, impactY, minDim * 0.24f, alpha, facingRight = false, afterburnerPulse = 0.6f)
        }
        // Curved dashed intercept arc
        if (flyT > 0.02f) {
            strokePaint.color = argbMul(TEXT_WHITE, 0.85f, alpha)
            strokePaint.strokeWidth = 3.2f
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(10f, 6f), 0f)
            path.reset()
            path.moveTo(launchX, launchY)
            val ctrlX = wf * 0.26f
            val ctrlY = hf * 0.30f
            val curX = (1 - flyT) * (1 - flyT) * launchX + 2 * (1 - flyT) * flyT * ctrlX + flyT * flyT * impactX
            val curY = (1 - flyT) * (1 - flyT) * launchY + 2 * (1 - flyT) * flyT * ctrlY + flyT * flyT * impactY
            path.quadTo(ctrlX, ctrlY, curX, curY)
            canvas.drawPath(path, strokePaint)
            strokePaint.pathEffect = null

            // Bright interceptor warhead dot
            fillPaint.color = argbMul(AMBER_GOLD, 1f, alpha)
            canvas.drawCircle(curX, curY, 6f, fillPaint)
        }

        // Mid-air shockwave explosion at impact
        if (progress >= 0.68f) {
            val blastT = ((progress - 0.68f) / 0.32f).coerceIn(0f, 1f)
            val blastR = minDim * (0.04f + 0.15f * easeOutCubic(blastT))
            fillPaint.shader = RadialGradient(
                impactX, impactY, blastR,
                intArrayOf(
                    Color.argb(((1f - blastT * 0.7f) * alpha).toInt(), 255, 250, 200),
                    Color.argb(((1f - blastT * 0.85f) * alpha).toInt(), 249, 115, 22),
                    Color.argb(0, 239, 68, 68)
                ),
                null,
                Shader.TileMode.CLAMP
            )
            canvas.drawCircle(impactX, impactY, blastR, fillPaint)
            fillPaint.shader = null
            drawFactPill(canvas, spec.pillSecondary, impactX, impactY + blastR * 0.8f + 22f, minDim * 0.030f, MINT_NEON, alpha, bengaliFace)
        }

        drawFactPill(canvas, spec.pillPrimary, wf * 0.44f, hf * 0.50f, minDim * 0.030f, MINT_NEON, alpha, bengaliFace)
    }

    fun drawDualBeamsClashAlarm(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val isAlarm = spec.subVariant == "CLOCK_CALENDAR_ALERT"
        drawFactDocFrameChrome(
            canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace,
            glowColor = if (isAlarm) Color.rgb(68, 14, 22) else Color.rgb(12, 24, 38)
        )

        val mapCx = wf * 0.50f
        val mapCy = hf * 0.46f
        val mapSize = minDim * 0.62f
        drawGlowingBangladeshMap(canvas, mapCx, mapCy, mapSize, alpha, MINT_NEON, fillAlpha = 0.12f)

        if (isAlarm) {
            // Pulsing red radar wave + red alarm clock + calendar sheet ("যেকোনো দিন • যেকোনো মুহূর্তে")
            val pulseR = mapSize * (0.28f + 0.34f * ((localMs % 1500L) / 1500f))
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.72f, alpha)
            strokePaint.strokeWidth = 2.6f
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(8f, 6f), 0f)
            canvas.drawCircle(mapCx, mapCy, pulseR, strokePaint)
            strokePaint.pathEffect = null

            // Ticking red alarm clock top-left
            val clkX = wf * 0.22f
            val clkY = hf * 0.31f
            val clkR = minDim * 0.072f
            fillPaint.color = Color.argb(alpha, 15, 23, 36)
            canvas.drawCircle(clkX, clkY, clkR, fillPaint)
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.96f, alpha)
            strokePaint.strokeWidth = 4.5f
            canvas.drawCircle(clkX, clkY, clkR, strokePaint)
            val handAngle = (localMs / 180f)
            strokePaint.color = argbMul(TEXT_WHITE, 0.96f, alpha)
            strokePaint.strokeWidth = 3f
            canvas.drawLine(clkX, clkY, clkX + cos(handAngle) * clkR * 0.65f, clkY + sin(handAngle) * clkR * 0.65f, strokePaint)

            // Calendar card below clock ("যেকোনো দিন")
            val calX = wf * 0.22f
            val calY = hf * 0.44f
            fillPaint.color = Color.argb(alpha, 248, 250, 252)
            rectF.set(calX - 38f, calY - 40f, calX + 38f, calY + 34f)
            canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
            fillPaint.color = argbMul(CRIMSON_ALERT, 0.96f, alpha)
            rectF.set(calX - 38f, calY - 40f, calX + 38f, calY - 18f)
            canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
            textPaint.typeface = bengaliFace
            textPaint.textSize = minDim * 0.036f
            textPaint.color = Color.argb(alpha, 15, 23, 42)
            canvas.drawText("দিন", calX, calY + 14f, textPaint)
        } else {
            // Two opposing amber (left) & crimson (right) energy beams colliding on the map center
            val beamT = easeOutCubic((progress * 1.9f).coerceIn(0f, 1f))
            val hitX = mapCx
            val hitY = mapCy - mapSize * 0.04f

            strokePaint.strokeWidth = minDim * 0.024f
            strokePaint.pathEffect = null
            // Left amber beam
            strokePaint.color = argbMul(AMBER_GOLD, 0.94f, alpha)
            canvas.drawLine(
                wf * 0.04f, hf * 0.20f,
                wf * 0.04f + (hitX - wf * 0.04f) * beamT,
                hf * 0.20f + (hitY - hf * 0.20f) * beamT,
                strokePaint
            )
            // Right crimson beam
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.94f, alpha)
            canvas.drawLine(
                wf * 0.96f, hf * 0.20f,
                wf * 0.96f + (hitX - wf * 0.96f) * beamT,
                hf * 0.20f + (hitY - hf * 0.20f) * beamT,
                strokePaint
            )
            if (beamT > 0.85f) {
                fillPaint.color = argbMul(AMBER_GOLD, 0.45f, alpha)
                canvas.drawCircle(hitX, hitY, minDim * 0.08f, fillPaint)
            }
        }

        drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.65f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.715f, minDim * 0.028f, MINT_NEON, alpha, bengaliFace)
    }
}
