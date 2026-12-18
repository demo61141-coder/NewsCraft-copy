package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Typeface
import com.example.engine.FactDocCinemaPrimitives.AMBER_GOLD
import com.example.engine.FactDocCinemaPrimitives.CRIMSON_ALERT
import com.example.engine.FactDocCinemaPrimitives.CYAN_NEON
import com.example.engine.FactDocCinemaPrimitives.MINT_NEON
import com.example.engine.FactDocCinemaPrimitives.TEXT_WHITE
import com.example.engine.FactDocCinemaPrimitives.argbMul
import com.example.engine.FactDocCinemaPrimitives.drawFactDocFrameChrome
import com.example.engine.FactDocCinemaPrimitives.drawFactPill
import com.example.engine.FactDocCinemaPrimitives.drawMagnifyingGlass
import com.example.engine.FactDocCinemaPrimitives.drawMinimalCharacter
import com.example.engine.FactDocCinemaPrimitives.easeOutCubic
import com.example.engine.FactDocCinemaPrimitives.fillPaint
import com.example.engine.FactDocCinemaPrimitives.path
import com.example.engine.FactDocCinemaPrimitives.rectF
import com.example.engine.FactDocCinemaPrimitives.strokePaint
import com.example.engine.FactDocCinemaPrimitives.textPaint
import kotlin.math.sin

/**
 * Renders the 3 everyday breaking-news Fact-Doc diagrams (Highway Collision, Fire/Crime/Protest,
 * Economy/Trade/Hospital/Cyber) AND provides the single top-level dispatcher [FactDocCinemaRenderer].
 */
object FactDocCinemaRenderer {

    fun drawFactDocScene(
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
        val spec = FactDocCinemaCodec.decode(specRaw) ?: return false
        val p = progress.coerceIn(0f, 1f)
        when (spec.type) {
            FactDocSceneType.SATELLITE_MAP_RADAR ->
                FactDocCinemaMapScenes.drawSatelliteMapRadar(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.JET_RUNWAY_XRAY_SCAN ->
                FactDocCinemaMapScenes.drawJetRunwayXrayScan(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.QUAD_CAPABILITY_GRID ->
                FactDocCinemaStoryScenes.drawQuadCapabilityGrid(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.MONUMENT_FLAG_SEARCH ->
                FactDocCinemaMapScenes.drawMonumentFlagSearch(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.BLUEPRINT_PUPPET_CUT ->
                FactDocCinemaMapScenes.drawBlueprintPuppetCut(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.TREATY_DOC_SIGN_CHAIN ->
                FactDocCinemaStoryScenes.drawTreatyDocSignChain(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.BARBED_WIRE_COUNT_GRID ->
                FactDocCinemaStoryScenes.drawBarbedWireCountGrid(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.PODIUM_BRIEFING_BUBBLES ->
                FactDocCinemaStoryScenes.drawPodiumBriefingBubbles(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.CAPITOL_BUILDING_STRINGS ->
                FactDocCinemaStoryScenes.drawCapitolBuildingStrings(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.CURTAIN_COVERT_HAND_HUD ->
                FactDocCinemaStoryScenes.drawCurtainCovertHandHud(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.THREE_STEP_STRATEGY_CARDS ->
                FactDocCinemaStoryScenes.drawThreeStepStrategyCards(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.AIR_DEFENSE_INTERCEPT_ARC ->
                FactDocCinemaMapScenes.drawAirDefenseInterceptArc(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.QUOTE_CAUSE_METAPHOR ->
                FactDocCinemaStoryScenes.drawQuoteCauseMetaphor(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.SMALL_VS_GIANT_OPERATIONS ->
                FactDocCinemaStoryScenes.drawSmallVsGiantOperations(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.DUAL_BEAMS_CLASH_ALARM ->
                FactDocCinemaMapScenes.drawDualBeamsClashAlarm(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.HIGHWAY_INCIDENT_DIAGRAM ->
                drawHighwayIncidentDiagram(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
            FactDocSceneType.FIRE_CRIME_PROTEST_DIAGRAM ->
                drawFireCrimeProtestDiagram(canvas, w, h, spec, p, localMs, alpha, bengaliFace, monoFace)
            FactDocSceneType.ECONOMY_PRICE_HOSPITAL_DATA ->
                drawEconomyPriceHospitalData(canvas, w, h, spec, p, localMs, alpha, headlineFace, bengaliFace, monoFace)
        }
        return true
    }

    private fun drawHighwayIncidentDiagram(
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
        drawFactDocFrameChrome(
            canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace,
            glowColor = Color.rgb(54, 14, 22), showBlueprintGrid = true
        )

        val parts = spec.subVariant.split('_')
        val leftV = runCatching { VehicleVariant.valueOf(parts.getOrNull(0) ?: "BUS") }.getOrDefault(VehicleVariant.BUS)
        val rightV = runCatching { VehicleVariant.valueOf(parts.getOrNull(1) ?: "PICKUP") }.getOrDefault(VehicleVariant.PICKUP)

        val roadY = hf * 0.54f
        val impactT = 0.52f
        val approach = (progress / impactT).coerceIn(0f, 1f)
        val post = ((progress - impactT) / (1f - impactT)).coerceIn(0f, 1f)

        // Subtle camera shake right on impact
        val shakeX = if (post in 0.01f..0.28f) sin(post * 68f) * minDim * 0.014f * (1f - post * 3.2f) else 0f
        canvas.save()
        canvas.translate(shakeX, 0f)

        // Dark clean tactical highway strip
        fillPaint.color = Color.argb(alpha, 15, 23, 36)
        canvas.drawRect(wf * 0.04f, roadY - minDim * 0.08f, wf * 0.96f, roadY + minDim * 0.08f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = 3f
        strokePaint.pathEffect = DashPathEffect(floatArrayOf(22f, 16f), 0f)
        canvas.drawLine(wf * 0.06f, roadY, wf * 0.94f, roadY, strokePaint)
        strokePaint.pathEffect = null

        val vehUnit = minDim * 0.145f
        val leftX = wf * (0.14f + 0.25f * easeOutCubic(approach) - 0.025f * post)
        val rightX = wf * (0.86f - 0.25f * easeOutCubic(approach) + 0.035f * post)
        val wheelRot = approach * 420f
        val impactTilt = if (post > 0f) 5f * (1f - post) else 0f

        EventReenactmentDrawHelpers.drawVehicle(
            canvas = canvas,
            variant = leftV,
            cx = leftX,
            cy = roadY + minDim * 0.01f,
            unitSize = vehUnit,
            facingRight = true,
            tiltDeg = -impactTilt,
            wheelAngleDeg = wheelRot,
            headlightOn = true,
            alpha = alpha
        )
        EventReenactmentDrawHelpers.drawVehicle(
            canvas = canvas,
            variant = rightV,
            cx = rightX,
            cy = roadY + minDim * 0.01f,
            unitSize = vehUnit,
            facingRight = false,
            tiltDeg = impactTilt,
            wheelAngleDeg = -wheelRot,
            headlightOn = true,
            alpha = alpha
        )

        // Impact glowing crimson concentric shockwave rings
        if (post > 0f) {
            val ix = (leftX + rightX) * 0.5f
            val ringR = minDim * (0.04f + 0.14f * easeOutCubic(post))
            strokePaint.color = argbMul(CRIMSON_ALERT, (1f - post * 0.65f), alpha)
            strokePaint.strokeWidth = 4f
            canvas.drawCircle(ix, roadY - minDim * 0.04f, ringR, strokePaint)
            EventReenactmentDrawHelpers.drawImpactBurst(canvas, ix, roadY - minDim * 0.05f, minDim * 0.11f, post, alpha)
        }
        canvas.restore()

        if (spec.heroNumber.isNotBlank()) {
            textPaint.typeface = headlineFace
            textPaint.textSize = minDim * 0.072f
            textPaint.color = argbMul(CRIMSON_ALERT, 0.98f, alpha)
            canvas.drawText(spec.heroNumber.take(18), wf * 0.50f, hf * 0.28f, textPaint)
        }
        drawFactPill(canvas, spec.pillPrimary, wf * 0.50f, hf * 0.36f, minDim * 0.032f, AMBER_GOLD, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, wf * 0.50f, hf * 0.69f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
    }

    private fun drawFireCrimeProtestDiagram(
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
        val glow = when (spec.subVariant) {
            "FIRE_BLAZE" -> Color.rgb(74, 24, 12)
            "CRIME_FORENSIC" -> Color.rgb(16, 28, 52)
            else -> Color.rgb(54, 16, 26)
        }
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, glowColor = glow)

        val cx = wf * 0.50f
        val baseY = hf * 0.60f

        when (spec.subVariant) {
            "FIRE_BLAZE" -> {
                // Dark shop/factory skyline + flickering multi-layer flames + animated cyan water stream
                fillPaint.color = Color.argb(alpha, 20, 29, 44)
                rectF.set(cx - minDim * 0.34f, baseY - minDim * 0.22f, cx + minDim * 0.14f, baseY)
                canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
                for (i in 0..3) {
                    val fx = cx - minDim * 0.26f + i * minDim * 0.11f
                    val fh = minDim * (0.14f + 0.05f * sin(localMs / 95f + i * 1.4f))
                    fillPaint.color = argbMul(CRIMSON_ALERT, 0.90f, alpha)
                    canvas.drawOval(fx - 22f, baseY - minDim * 0.22f - fh, fx + 22f, baseY - minDim * 0.18f, fillPaint)
                    fillPaint.color = argbMul(AMBER_GOLD, 0.94f, alpha)
                    canvas.drawOval(fx - 12f, baseY - minDim * 0.22f - fh * 0.65f, fx + 12f, baseY - minDim * 0.18f, fillPaint)
                }
                // Cyan fire-hose jet arcing from right
                strokePaint.color = argbMul(CYAN_NEON, 0.88f, alpha)
                strokePaint.strokeWidth = 5f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(12f, 6f), -localMs / 25f)
                path.reset()
                path.moveTo(wf * 0.86f, baseY - minDim * 0.08f)
                path.quadTo(wf * 0.68f, baseY - minDim * 0.30f, cx - minDim * 0.06f, baseY - minDim * 0.22f)
                canvas.drawPath(path, strokePaint)
                strokePaint.pathEffect = null
            }
            "CRIME_FORENSIC" -> {
                // Diagonal amber caution tape + glowing evidence markers + sweeping mint magnifier
                strokePaint.color = argbMul(AMBER_GOLD, 0.90f, alpha)
                strokePaint.strokeWidth = 14f
                strokePaint.pathEffect = DashPathEffect(floatArrayOf(28f, 18f), 0f)
                canvas.drawLine(wf * 0.06f, hf * 0.36f, wf * 0.94f, hf * 0.44f, strokePaint)
                strokePaint.pathEffect = null

                // Numbered forensic evidence tents (১, ২, ৩)
                listOf(wf * 0.26f, wf * 0.50f, wf * 0.74f).forEachIndexed { idx, ex ->
                    fillPaint.color = argbMul(AMBER_GOLD, 0.95f, alpha)
                    path.reset()
                    path.moveTo(ex - 20f, baseY)
                    path.lineTo(ex, baseY - 38f)
                    path.lineTo(ex + 20f, baseY)
                    path.close()
                    canvas.drawPath(path, fillPaint)
                    textPaint.typeface = bengaliFace
                    textPaint.textSize = 20f
                    textPaint.color = Color.argb(alpha, 15, 23, 42)
                    canvas.drawText(SvgVectorSceneRenderer.toBengaliDigits((idx + 1).toString()), ex, baseY - 8f, textPaint)
                }
                // Sweeping forensic magnifying glass
                val mx = cx + sin(localMs / 460f) * wf * 0.24f
                drawMagnifyingGlass(canvas, mx, baseY - 76f, minDim * 0.085f, CYAN_NEON, alpha)
            }
            else -> {
                // PROTEST_CLASH: Left crowd figures vs right shielded force + arcing teargas smoke rings
                for (i in 0..2) {
                    drawMinimalCharacter(canvas, wf * (0.14f + i * 0.09f), baseY, minDim * 0.20f, Color.rgb(239, 68, 68), alpha)
                }
                for (i in 0..2) {
                    drawMinimalCharacter(canvas, wf * (0.68f + i * 0.09f), baseY, minDim * 0.20f, Color.rgb(37, 99, 235), alpha)
                }
                // Arcing smoke/teargas pulse across center
                val arcX = wf * (0.66f - 0.34f * easeOutCubic(progress))
                val arcY = hf * (0.36f + 0.08f * sin(progress * 3.14f))
                fillPaint.color = Color.argb((alpha * 0.34f).toInt(), 226, 232, 240)
                canvas.drawCircle(arcX, arcY, minDim * (0.04f + 0.07f * progress), fillPaint)
                strokePaint.color = argbMul(AMBER_GOLD, 0.92f, alpha)
                strokePaint.strokeWidth = 3f
                canvas.drawCircle(arcX, arcY, minDim * 0.025f, strokePaint)
            }
        }

        drawFactPill(canvas, spec.pillPrimary, cx, hf * 0.25f, minDim * 0.032f, AMBER_GOLD, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, cx, hf * 0.69f, minDim * 0.032f, CRIMSON_ALERT, alpha, bengaliFace)
    }

    private fun drawEconomyPriceHospitalData(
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
        drawFactDocFrameChrome(canvas, w, h, spec, localMs, alpha, bengaliFace, monoFace, showBlueprintGrid = true)

        val cx = wf * 0.50f
        val cy = hf * 0.48f

        when (spec.subVariant) {
            "UNEQUAL_SCALE" -> {
                // Tilting glowing balance scale ("অসম বাণিজ্য")
                val tiltDeg = -14f * easeOutCubic(progress)
                strokePaint.color = argbMul(CYAN_NEON, 0.94f, alpha)
                strokePaint.strokeWidth = 5f
                canvas.drawLine(cx, cy - 60f, cx, cy + 78f, strokePaint)
                canvas.drawLine(cx - 56f, cy + 78f, cx + 56f, cy + 78f, strokePaint)
                canvas.save()
                canvas.rotate(tiltDeg, cx, cy - 44f)
                canvas.drawLine(cx - minDim * 0.28f, cy - 44f, cx + minDim * 0.28f, cy - 44f, strokePaint)
                // Left heavy amber pan vs right small mint pan
                fillPaint.color = argbMul(AMBER_GOLD, 0.90f, alpha)
                canvas.drawRect(cx - minDim * 0.34f, cy - 8f, cx - minDim * 0.16f, cy + 28f, fillPaint)
                fillPaint.color = argbMul(MINT_NEON, 0.90f, alpha)
                canvas.drawRect(cx + minDim * 0.20f, cy - 4f, cx + minDim * 0.30f, cy + 12f, fillPaint)
                canvas.restore()
            }
            "HOSPITAL_ECG" -> {
                // Animated glowing emerald ECG pulse waveform + red cross badge
                val left = wf * 0.12f
                val right = wf * 0.88f
                strokePaint.color = argbMul(MINT_NEON, 0.95f, alpha)
                strokePaint.strokeWidth = 4.5f
                path.reset()
                val pts = 48
                val maxDraw = (pts * (0.2f + 0.8f * progress)).toInt().coerceIn(2, pts)
                for (i in 0..maxDraw) {
                    val f = i / pts.toFloat()
                    val x = left + (right - left) * f
                    val wave = when {
                        f in 0.36f..0.40f -> -minDim * 0.13f * sin((f - 0.36f) / 0.04f * 3.14f)
                        f in 0.40f..0.44f -> minDim * 0.08f * sin((f - 0.40f) / 0.04f * 3.14f)
                        f in 0.68f..0.72f -> -minDim * 0.11f * sin((f - 0.68f) / 0.04f * 3.14f)
                        else -> sin(f * 20f + localMs / 180f) * 3f
                    }
                    if (i == 0) path.moveTo(x, cy + wave) else path.lineTo(x, cy + wave)
                }
                canvas.drawPath(path, strokePaint)
                // Minimal medical cross above
                fillPaint.color = argbMul(CRIMSON_ALERT, 0.95f, alpha)
                canvas.drawRect(cx - 12f, hf * 0.26f, cx + 12f, hf * 0.26f + 64f, fillPaint)
                canvas.drawRect(cx - 32f, hf * 0.26f + 20f, cx + 32f, hf * 0.26f + 44f, fillPaint)
            }
            "CYBER_MATRIX" -> {
                // Glowing cyan security shield + animated radar lock rings
                val r = minDim * 0.17f
                strokePaint.color = argbMul(CYAN_NEON, 0.92f, alpha)
                strokePaint.strokeWidth = 4.5f
                path.reset()
                path.moveTo(cx, cy - r)
                path.lineTo(cx + r * 0.82f, cy - r * 0.56f)
                path.lineTo(cx + r * 0.72f, cy + r * 0.32f)
                path.lineTo(cx, cy + r)
                path.lineTo(cx - r * 0.72f, cy + r * 0.32f)
                path.lineTo(cx - r * 0.82f, cy - r * 0.56f)
                path.close()
                fillPaint.color = argbMul(CYAN_NEON, 0.16f, alpha)
                canvas.drawPath(path, fillPaint)
                canvas.drawPath(path, strokePaint)
                // Scanning horizontal bar across shield
                val scanY = cy - r * 0.75f + r * 1.5f * ((localMs % 1800L) / 1800f)
                strokePaint.color = argbMul(MINT_NEON, 0.96f, alpha)
                strokePaint.strokeWidth = 3f
                canvas.drawLine(cx - r * 0.65f, scanY, cx + r * 0.65f, scanY, strokePaint)
            }
            else -> {
                // Animated glowing rising/bar economy chart + big neon metric
                val left = wf * 0.14f
                val bot = hf * 0.59f
                val chartW = wf * 0.72f
                val chartH = hf * 0.22f
                val bars = listOf(0.32f, 0.48f, 0.42f, 0.68f, 0.92f)
                val bw = chartW / (bars.size * 1.6f)
                bars.forEachIndexed { idx, frac ->
                    val grow = easeOutCubic(((progress - idx * 0.10f) / 0.38f).coerceIn(0f, 1f))
                    val bh = chartH * frac * grow
                    val bx = left + idx * (chartW / bars.size) + bw * 0.25f
                    fillPaint.color = if (idx == bars.lastIndex) argbMul(MINT_NEON, 0.92f, alpha) else argbMul(CYAN_NEON, 0.68f, alpha)
                    rectF.set(bx, bot - bh, bx + bw, bot)
                    canvas.drawRoundRect(rectF, 8f, 8f, fillPaint)
                }
                strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 148, 163, 184)
                strokePaint.strokeWidth = 2.4f
                canvas.drawLine(left, bot, left + chartW, bot, strokePaint)
            }
        }

        if (spec.heroNumber.isNotBlank()) {
            textPaint.typeface = headlineFace
            textPaint.textSize = minDim * 0.088f
            textPaint.color = argbMul(MINT_NEON, 0.98f, alpha)
            canvas.drawText(spec.heroNumber.take(16), cx, hf * 0.27f, textPaint)
        }
        drawFactPill(canvas, spec.pillPrimary, cx, hf * 0.65f, minDim * 0.032f, CYAN_NEON, alpha, bengaliFace)
        drawFactPill(canvas, spec.pillSecondary, cx, hf * 0.715f, minDim * 0.028f, AMBER_GOLD, alpha, bengaliFace)
    }
}
