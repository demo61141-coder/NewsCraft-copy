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
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin

/**
 * 14 Tactical Fact-News 2D Animated Dioramas + 4 Full-Screen Newsroom Backdrops
 * inspired by crisp broadcast explainer animations (Reference "Fact ফোড়ন" visual grammar):
 *  - Dynamic spoke-count rendering (`entityCount`: 1 shows 1, 5 shows 5, 10 shows 10..20)
 *  - Border clashes, BGB/Army bunkers, tactical border maps & attack arrows
 *  - Helicopter medevac arc, radar pin clusters, night searchlight watchtower & drone
 *  - Bangladesh sovereignty map + ruler ("১ ইঞ্চি") + no-compromise X
 *  - Underground terror/corruption root uprooting & hospital green ECG heartbeat monitor
 *  - Kidnapping rescue, policy-safe child protection shield, food crisis inspection, robbery/crime
 *
 * Pre-allocated Paint/Path/RectF objects ensure zero GC pauses at 30fps preview & MP4 export.
 */
object FactNewsDioramaShapes {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val dashStroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        pathEffect = DashPathEffect(floatArrayOf(12f, 9f), 0f)
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }
    private val rect = RectF()
    private val path = Path()
    private val bgShaderCache = HashMap<Long, LinearGradient>(16)

    private fun aColor(rgb: Int, alpha: Int, factor: Float = 1f): Int {
        val a = (alpha * factor).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
    }

    private fun getGradient(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 44) xor (topCol.toLong() shl 22) xor botCol.toLong()
        return bgShaderCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(), topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (bgShaderCache.size >= 24) bgShaderCache.clear()
            bgShaderCache[key] = it
        }
    }

    internal fun toBnNum(n: Int): String = OfflineStoryboardEngine.toBnNum(n)

    /**
     * Full-screen animated Tactical Fact-News 2D Backdrops (`BG_NEWS_TAC_*`).
     */
    fun drawFactNewsBackdrop(
        c: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        val t = localMs / 1000f
        val minDim = minOf(w, h).toFloat()
        val (topCol, botCol, mode) = when (themeId) {
            "BG_NEWS_TAC_NIGHT_WATCH" -> Triple(Color.rgb(9, 19, 34), Color.rgb(4, 9, 18), 0)
            "BG_NEWS_TAC_CRIMSON_SPOTLIGHT" -> Triple(Color.rgb(52, 8, 18), Color.rgb(12, 4, 9), 1)
            "BG_NEWS_TAC_BD_MAP_DARK" -> Triple(Color.rgb(8, 28, 34), Color.rgb(5, 13, 19), 2)
            "BG_NEWS_TAC_HOSPITAL_PULSE" -> Triple(Color.rgb(10, 26, 36), Color.rgb(6, 15, 22), 3)
            else -> return false
        }

        fill.shader = getGradient(h, aColor(topCol, alpha), aColor(botCol, alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fill)
        fill.shader = null

        when (mode) {
            0 -> {
                // Night border hills + sweeping dual searchlights + faint grid
                stroke.color = aColor(Color.rgb(56, 189, 248), alpha, 0.08f)
                stroke.strokeWidth = 1.5f
                val step = minDim * 0.10f
                var gx = 0f
                while (gx < w) {
                    c.drawLine(gx, 0f, gx, h.toFloat(), stroke)
                    gx += step
                }
                var gy = 0f
                while (gy < h) {
                    c.drawLine(0f, gy, w.toFloat(), gy, stroke)
                    gy += step
                }
                // Sweeping spotlight cone from watchtower corner
                val sweepAngle = -0.35f + 0.55f * sin(t * 1.15f)
                val sx = w * 0.12f
                val sy = h * 0.25f
                val ex = sx + cos(sweepAngle) * w * 0.95f
                val ey = sy + sin(sweepAngle) * h * 0.65f + h * 0.28f
                path.reset()
                path.moveTo(sx, sy)
                path.lineTo(ex - minDim * 0.16f, ey)
                path.lineTo(ex + minDim * 0.16f, ey)
                path.close()
                fill.color = aColor(Color.rgb(250, 204, 21), alpha, 0.11f)
                c.drawPath(path, fill)

                // Dark silhouette mountain ridges
                path.reset()
                path.moveTo(0f, h.toFloat())
                path.lineTo(0f, h * 0.72f)
                path.lineTo(w * 0.22f, h * 0.61f)
                path.lineTo(w * 0.48f, h * 0.69f)
                path.lineTo(w * 0.75f, h * 0.57f)
                path.lineTo(w.toFloat(), h * 0.67f)
                path.lineTo(w.toFloat(), h.toFloat())
                path.close()
                fill.color = aColor(Color.rgb(4, 8, 15), alpha, 0.85f)
                c.drawPath(path, fill)
            }
            1 -> {
                // Dark crimson interrogation / suspect lineup stage spotlights
                for (i in 0..2) {
                    val ox = w * (0.22f + i * 0.28f) + sin(t * 0.9f + i) * w * 0.03f
                    path.reset()
                    path.moveTo(ox - minDim * 0.03f, 0f)
                    path.lineTo(ox + minDim * 0.03f, 0f)
                    path.lineTo(ox + minDim * 0.22f, h * 0.88f)
                    path.lineTo(ox - minDim * 0.22f, h * 0.88f)
                    path.close()
                    fill.color = aColor(Color.rgb(248, 113, 113), alpha, 0.09f)
                    c.drawPath(path, fill)
                }
                // Subtle tactical scanline bars
                stroke.color = aColor(Color.rgb(239, 68, 68), alpha, 0.10f)
                stroke.strokeWidth = 2f
                val scanY = ((t * 0.22f + progress * 0.5f) % 1f) * h
                c.drawLine(0f, scanY, w.toFloat(), scanY, stroke)
            }
            2 -> {
                // Dark tactical BD border contour grid + radar pulse rings
                stroke.color = aColor(Color.rgb(34, 211, 238), alpha, 0.09f)
                stroke.strokeWidth = 1.4f
                val cx = w * 0.5f
                val cy = h * 0.46f
                for (ring in 1..4) {
                    c.drawCircle(cx, cy, minDim * 0.13f * ring, stroke)
                }
                val pulseR = ((t * 0.45f) % 1f) * minDim * 0.55f
                stroke.color = aColor(Color.rgb(239, 68, 68), alpha, 0.22f * (1f - pulseR / (minDim * 0.55f)))
                stroke.strokeWidth = 2.6f
                c.drawCircle(cx, cy, pulseR, stroke)
            }
            else -> {
                // Hospital monitor dark teal grid + subtle horizontal ECG baseline glow
                stroke.color = aColor(Color.rgb(16, 185, 129), alpha, 0.09f)
                stroke.strokeWidth = 1.4f
                val cell = minDim * 0.09f
                var gx = 0f
                while (gx < w) {
                    c.drawLine(gx, 0f, gx, h.toFloat(), stroke)
                    gx += cell
                }
                var gy = 0f
                while (gy < h) {
                    c.drawLine(0f, gy, w.toFloat(), gy, stroke)
                    gy += cell
                }
                val pulse = 0.09f + 0.05f * abs(sin(t * 3.1f))
                fill.color = aColor(Color.rgb(16, 185, 129), alpha, pulse)
                c.drawCircle(w * 0.5f, h * 0.44f, minDim * 0.34f, fill)
            }
        }
        return true
    }

    /**
     * Draws 14 Tactical Fact-News 2D Animated Dioramas.
     * Supports dynamic spoke/entity count (`entityCount` = 1..20, 0 = smart default).
     */
    fun drawFactNewsDiorama(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?,
        entityCount: Int = 0
    ): Boolean {
        when (kind) {
            AnimatedStickerKind.NEWS_BORDER_CLASH_BUNKER -> drawBorderClashBunker(c, r, t, alpha, entityCount)
            AnimatedStickerKind.NEWS_NUMBERED_SUSPECT_LINEUP -> drawNumberedSuspectLineup(c, r, t, alpha, typeface, entityCount)
            AnimatedStickerKind.NEWS_WOUNDED_TARGET_HUD -> drawWoundedTargetHud(c, r, t, alpha, typeface)
            AnimatedStickerKind.NEWS_MAP_ATTACK_ROUTE -> drawMapAttackRoute(c, r, t, alpha)
            AnimatedStickerKind.NEWS_MAP_HELI_EVAC -> drawMapHeliEvac(c, r, t, alpha, typeface)
            AnimatedStickerKind.NEWS_RADAR_PIN_CLUSTER -> drawRadarPinCluster(c, r, t, alpha, typeface, entityCount)
            AnimatedStickerKind.NEWS_NIGHT_DRONE_SEARCHLIGHT -> drawNightDroneSearchlight(c, r, t, alpha, entityCount)
            AnimatedStickerKind.NEWS_MAP_RULER_NO_COMPROMISE -> drawMapRulerNoCompromise(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.NEWS_UNDERGROUND_ROOT_UPROOT -> drawUndergroundRootUproot(c, r, t, alpha)
            AnimatedStickerKind.NEWS_HOSPITAL_ECG_RECOVERY -> drawHospitalEcgRecovery(c, r, t, alpha)
            AnimatedStickerKind.NEWS_KIDNAPPING_RESCUE_ALERT -> drawKidnappingRescueAlert(c, r, t, alpha, entityCount)
            AnimatedStickerKind.NEWS_CHILD_PROTECTION_ABUSE -> drawChildProtectionAbuse(c, r, t, alpha, typeface, entityCount)
            AnimatedStickerKind.NEWS_FOOD_CRISIS_INSPECTION -> drawFoodCrisisInspection(c, r, t, alpha)
            AnimatedStickerKind.NEWS_ROBBERY_TERROR_CRIME -> drawRobberyTerrorCrime(c, r, t, alpha, typeface, entityCount)
            else -> return false
        }
        return true
    }

    // ---------- Shared Reusable Tactical Figures & Number Badges ----------

    private fun drawBdFlag(c: Canvas, x: Float, y: Float, w: Float, h: Float, t: Float, alpha: Int) {
        val wave = sin(t * 4.5f) * (h * 0.08f)
        // Flagpole
        stroke.color = aColor(Color.rgb(226, 232, 240), alpha)
        stroke.strokeWidth = max(2f, w * 0.08f)
        c.drawLine(x, y, x, y + h * 1.95f, stroke)

        // Green cloth
        path.reset()
        path.moveTo(x, y)
        path.quadTo(x + w * 0.5f, y + wave, x + w, y - wave * 0.5f)
        path.lineTo(x + w, y + h - wave * 0.5f)
        path.quadTo(x + w * 0.5f, y + h + wave, x, y + h)
        path.close()
        fill.color = aColor(Color.rgb(0, 106, 78), alpha)
        c.drawPath(path, fill)

        // Red sun disc
        fill.color = aColor(Color.rgb(244, 42, 65), alpha)
        c.drawCircle(x + w * 0.45f, y + h * 0.50f + wave * 0.35f, h * 0.27f, fill)
    }

    private fun drawTacticalPerson(
        c: Canvas,
        cx: Float,
        cy: Float,
        figH: Float,
        bodyColor: Int,
        accentColor: Int,
        alpha: Int,
        helmetOrHood: Int = 0, // 0 = bare/suspect, 1 = helmeted soldier, 2 = hooded militant, 3 = child
        handcuffed: Boolean = false
    ) {
        val headR = figH * 0.16f
        val torsoW = figH * 0.34f
        val torsoH = figH * 0.38f

        // Legs
        stroke.color = aColor(bodyColor, alpha, 0.92f)
        stroke.strokeWidth = max(2.2f, figH * 0.11f)
        c.drawLine(cx - torsoW * 0.22f, cy + torsoH * 0.38f, cx - torsoW * 0.24f, cy + figH * 0.48f, stroke)
        c.drawLine(cx + torsoW * 0.22f, cy + torsoH * 0.38f, cx + torsoW * 0.24f, cy + figH * 0.48f, stroke)

        // Torso
        rect.set(cx - torsoW * 0.5f, cy - torsoH * 0.35f, cx + torsoW * 0.5f, cy + torsoH * 0.42f)
        fill.color = aColor(bodyColor, alpha)
        c.drawRoundRect(rect, torsoW * 0.28f, torsoW * 0.28f, fill)

        // Tactical vest / collar accent
        rect.set(cx - torsoW * 0.36f, cy - torsoH * 0.22f, cx + torsoW * 0.36f, cy + torsoH * 0.18f)
        fill.color = aColor(accentColor, alpha, 0.85f)
        c.drawRoundRect(rect, torsoW * 0.14f, torsoW * 0.14f, fill)

        // Head
        val headY = cy - torsoH * 0.35f - headR * 1.08f
        fill.color = aColor(if (helmetOrHood == 2) Color.rgb(30, 41, 59) else Color.rgb(241, 194, 155), alpha)
        c.drawCircle(cx, headY, headR, fill)

        when (helmetOrHood) {
            1 -> {
                // Olive soldier helmet dome
                rect.set(cx - headR * 1.15f, headY - headR * 1.15f, cx + headR * 1.15f, headY + headR * 0.35f)
                fill.color = aColor(Color.rgb(54, 83, 50), alpha)
                c.drawArc(rect, 180f, 180f, true, fill)
            }
            2 -> {
                // Masked militant balaclava + red headband
                fill.color = aColor(Color.rgb(220, 38, 38), alpha)
                c.drawRect(cx - headR * 0.92f, headY - headR * 0.38f, cx + headR * 0.92f, headY - headR * 0.08f, fill)
            }
            3 -> {
                // Child warm hair cap
                rect.set(cx - headR * 1.02f, headY - headR * 1.05f, cx + headR * 1.02f, headY + headR * 0.10f)
                fill.color = aColor(Color.rgb(51, 40, 34), alpha)
                c.drawArc(rect, 180f, 180f, true, fill)
            }
        }

        if (handcuffed) {
            stroke.color = aColor(Color.rgb(203, 213, 225), alpha)
            stroke.strokeWidth = max(1.6f, figH * 0.045f)
            c.drawCircle(cx - torsoW * 0.14f, cy + torsoH * 0.24f, headR * 0.42f, stroke)
            c.drawCircle(cx + torsoW * 0.14f, cy + torsoH * 0.24f, headR * 0.42f, stroke)
            c.drawLine(cx - torsoW * 0.06f, cy + torsoH * 0.24f, cx + torsoW * 0.06f, cy + torsoH * 0.24f, stroke)
        }
    }

    private fun drawCountNumberPill(
        c: Canvas,
        cx: Float,
        cy: Float,
        pillR: Float,
        number: Int,
        bgColor: Int,
        alpha: Int,
        typeface: Typeface?
    ) {
        fill.color = aColor(bgColor, alpha)
        c.drawCircle(cx, cy, pillR, fill)
        stroke.color = aColor(Color.WHITE, alpha, 0.85f)
        stroke.strokeWidth = max(1.2f, pillR * 0.14f)
        c.drawCircle(cx, cy, pillR, stroke)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = pillR * 1.25f
        textPaint.color = aColor(Color.WHITE, alpha)
        val fm = textPaint.fontMetrics
        val baseline = cy - (fm.ascent + fm.descent) * 0.5f
        c.drawText(toBnNum(number), cx, baseline, textPaint)
    }

    // ---------- 1. Border Bunker & Forces Clash ----------
    private fun drawBorderClashBunker(c: Canvas, r: Float, t: Float, alpha: Int, entityCount: Int) {
        // Dusk hillside ground
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(14, 24, 38), alpha, 0.92f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Hill ridges
        path.reset()
        path.moveTo(-r * 0.94f, r * 0.72f)
        path.lineTo(-r * 0.94f, r * 0.18f)
        path.lineTo(-r * 0.35f, r * 0.04f)
        path.lineTo(r * 0.08f, r * 0.26f)
        path.lineTo(r * 0.62f, r * 0.02f)
        path.lineTo(r * 0.94f, r * 0.16f)
        path.lineTo(r * 0.94f, r * 0.72f)
        path.close()
        fill.color = aColor(Color.rgb(22, 46, 36), alpha)
        c.drawPath(path, fill)

        // Left: Bangladesh Flag & Sandbag Bunker
        drawBdFlag(c, -r * 0.78f, -r * 0.50f, r * 0.34f, r * 0.20f, t, alpha)

        // Sandbag stack on left
        val bagColor = Color.rgb(168, 134, 88)
        for (row in 0..1) {
            for (col in 0..(2 - row)) {
                val bx = -r * 0.76f + col * r * 0.19f + row * r * 0.09f
                val by = r * 0.34f - row * r * 0.11f
                rect.set(bx, by, bx + r * 0.17f, by + r * 0.095f)
                fill.color = aColor(bagColor, alpha)
                c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
                stroke.color = aColor(Color.rgb(92, 68, 38), alpha)
                stroke.strokeWidth = 1.6f
                c.drawRoundRect(rect, r * 0.04f, r * 0.04f, stroke)
            }
        }

        // Defenders on left (dynamic count up to 3 on left bunker if entityCount > 0)
        val defenderCount = if (entityCount in 1..4) entityCount else 2
        for (i in 0 until defenderCount) {
            val sx = -r * 0.58f + i * r * 0.17f
            drawTacticalPerson(
                c = c,
                cx = sx,
                cy = r * 0.16f,
                figH = r * 0.42f,
                bodyColor = Color.rgb(55, 88, 52),
                accentColor = Color.rgb(132, 169, 102),
                alpha = alpha,
                helmetOrHood = 1
            )
        }

        // Right: Border militants behind dark ridge
        val enemyCount = if (entityCount in 2..6) min(entityCount, 3) else 2
        for (i in 0 until enemyCount) {
            val ex = r * 0.45f + i * r * 0.18f
            drawTacticalPerson(
                c = c,
                cx = ex,
                cy = r * 0.14f,
                figH = r * 0.40f,
                bodyColor = Color.rgb(51, 65, 85),
                accentColor = Color.rgb(220, 38, 38),
                alpha = alpha,
                helmetOrHood = 2
            )
        }

        // Center border pillar divider + animated red tracer streaks
        rect.set(-r * 0.04f, r * 0.08f, r * 0.04f, r * 0.54f)
        fill.color = aColor(Color.rgb(226, 232, 240), alpha)
        c.drawRect(rect, fill)

        for (b in 0..2) {
            val phase = (t * 2.2f + b * 0.33f) % 1f
            val bx0 = -r * 0.28f + phase * r * 0.68f
            val by0 = -r * 0.02f + sin(b * 1.7f) * r * 0.10f
            stroke.color = aColor(Color.rgb(248, 113, 113), alpha)
            stroke.strokeWidth = max(2.2f, r * 0.024f)
            c.drawLine(bx0, by0, bx0 + r * 0.13f, by0 - r * 0.02f, stroke)
        }

        // Muzzle flash burst
        val flashScale = abs(sin(t * 14f))
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.75f * flashScale)
        c.drawCircle(-r * 0.28f, r * 0.06f, r * 0.07f * flashScale, fill)
    }

    // ---------- 2. Numbered Suspect & Force Lineup (Exact Spoken Count 1..20) ----------
    private fun drawNumberedSuspectLineup(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?,
        entityCount: Int
    ) {
        val count = if (entityCount > 0) entityCount.coerceIn(1, 20) else 5

        // Dark crimson/slate stage box
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(20, 10, 18), alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Overhead spotlight cones
        val beamCount = min(count, 5)
        for (i in 0 until beamCount) {
            val bx = if (beamCount == 1) 0f else -r * 0.62f + (i.toFloat() / (beamCount - 1)) * r * 1.24f
            path.reset()
            path.moveTo(bx - r * 0.04f, -r * 0.72f)
            path.lineTo(bx + r * 0.04f, -r * 0.72f)
            path.lineTo(bx + r * 0.22f, r * 0.56f)
            path.lineTo(bx - r * 0.22f, r * 0.56f)
            path.close()
            fill.color = aColor(Color.rgb(239, 68, 68), alpha, 0.14f)
            c.drawPath(path, fill)
        }

        // Layout exact N figures (`1` big center, `2..5` 1 row, `6..12` 2 rows, `13..20` 3 rows)
        val rows = when {
            count <= 5 -> 1
            count <= 12 -> 2
            else -> 3
        }
        val figH = when {
            count == 1 -> r * 0.86f
            count <= 3 -> r * 0.64f
            count <= 5 -> r * 0.52f
            count <= 12 -> r * 0.38f
            else -> r * 0.28f
        }
        val pillR = (figH * 0.17f).coerceIn(r * 0.055f, r * 0.12f)

        var idx = 0
        for (row in 0 until rows) {
            val remaining = count - idx
            val rowsLeft = rows - row
            val inThisRow = (remaining + rowsLeft - 1) / rowsLeft
            val rowY = when (rows) {
                1 -> r * 0.12f
                2 -> if (row == 0) -r * 0.12f else r * 0.30f
                else -> -r * 0.26f + row * r * 0.34f
            }
            val spanX = min(r * 1.52f, inThisRow * figH * 0.72f)
            for (col in 0 until inThisRow) {
                val num = idx + 1
                val fx = if (inThisRow == 1) 0f else -spanX * 0.5f + (col.toFloat() / (inThisRow - 1)) * spanX
                val revealPulse = if ((t * 2.5f) >= idx * 0.22f) 1f else 0.45f
                val figAlpha = (alpha * revealPulse).toInt()
                drawTacticalPerson(
                    c = c,
                    cx = fx,
                    cy = rowY,
                    figH = figH,
                    bodyColor = Color.rgb(51, 65, 85),
                    accentColor = Color.rgb(220, 38, 38),
                    alpha = figAlpha,
                    helmetOrHood = 0,
                    handcuffed = true
                )
                drawCountNumberPill(
                    c = c,
                    cx = fx,
                    cy = rowY - figH * 0.56f,
                    pillR = pillR,
                    number = num,
                    bgColor = Color.rgb(220, 38, 38),
                    alpha = figAlpha,
                    typeface = typeface
                )
                idx++
            }
        }

        // Top-right dynamic count badge e.g. "৫ জন"
        val badgeW = r * 0.56f
        val badgeH = r * 0.20f
        rect.set(r * 0.32f, -r * 0.65f, r * 0.32f + badgeW, -r * 0.65f + badgeH)
        fill.color = aColor(Color.rgb(220, 38, 38), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = r * 0.12f
        textPaint.color = aColor(Color.WHITE, alpha)
        c.drawText("${toBnNum(count)} জন", rect.centerX(), rect.centerY() + r * 0.042f, textPaint)
    }

    // ---------- 3. Wounded Soldier & Target HUD (Reference 0:06 & 0:23) ----------
    private fun drawWoundedTargetHud(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?
    ) {
        rect.set(-r * 0.88f, -r * 0.72f, r * 0.88f, r * 0.72f)
        fill.color = aColor(Color.rgb(12, 22, 34), alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Centered uniformed soldier figure
        drawTacticalPerson(
            c = c,
            cx = 0f,
            cy = r * 0.08f,
            figH = r * 0.90f,
            bodyColor = Color.rgb(55, 88, 52),
            accentColor = Color.rgb(132, 169, 102),
            alpha = alpha,
            helmetOrHood = 1
        )

        // Pulsing red gunshot target on shoulder
        val tx = r * 0.14f
        val ty = -r * 0.08f
        val pulse = 1f + 0.35f * abs(sin(t * 5.2f))
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha, 0.85f)
        stroke.strokeWidth = max(2.2f, r * 0.028f)
        c.drawCircle(tx, ty, r * 0.14f * pulse, stroke)
        c.drawCircle(tx, ty, r * 0.08f, stroke)
        fill.color = aColor(Color.rgb(239, 68, 68), alpha)
        c.drawCircle(tx, ty, r * 0.038f, fill)

        // Cornered HUD viewfinder brackets
        stroke.color = aColor(Color.rgb(250, 204, 21), alpha, 0.92f)
        stroke.strokeWidth = max(2.4f, r * 0.032f)
        val br = r * 0.62f
        val arm = r * 0.18f
        // Top-left
        c.drawLine(-br, -br * 0.82f, -br + arm, -br * 0.82f, stroke)
        c.drawLine(-br, -br * 0.82f, -br, -br * 0.82f + arm, stroke)
        // Top-right
        c.drawLine(br, -br * 0.82f, br - arm, -br * 0.82f, stroke)
        c.drawLine(br, -br * 0.82f, br, -br * 0.82f + arm, stroke)
        // Bottom-left
        c.drawLine(-br, br * 0.82f, -br + arm, br * 0.82f, stroke)
        c.drawLine(-br, br * 0.82f, -br, br * 0.82f - arm, stroke)
        // Bottom-right
        c.drawLine(br, br * 0.82f, br - arm, br * 0.82f, stroke)
        c.drawLine(br, br * 0.82f, br, br * 0.82f - arm, stroke)

        // Subtle medical cross badge top-left
        fill.color = aColor(Color.rgb(220, 38, 38), alpha)
        c.drawCircle(-r * 0.62f, -r * 0.48f, r * 0.11f, fill)
        fill.color = aColor(Color.WHITE, alpha)
        c.drawRect(-r * 0.645f, -r * 0.54f, -r * 0.595f, -r * 0.42f, fill)
        c.drawRect(-r * 0.68f, -r * 0.505f, -r * 0.56f, -r * 0.455f, fill)
    }

    // ---------- 4. Tactical Border Map & Curved Attack Arrows (Reference 0:09–0:14) ----------
    private fun drawMapAttackRoute(c: Canvas, r: Float, t: Float, alpha: Int) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(10, 26, 36), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Stylized terrain contour of BD CHT / border belt
        path.reset()
        path.moveTo(-r * 0.72f, -r * 0.55f)
        path.lineTo(-r * 0.18f, -r * 0.58f)
        path.lineTo(r * 0.12f, -r * 0.25f)
        path.lineTo(r * 0.24f, r * 0.48f)
        path.lineTo(-r * 0.15f, r * 0.60f)
        path.lineTo(-r * 0.64f, r * 0.34f)
        path.close()
        fill.color = aColor(Color.rgb(20, 62, 56), alpha, 0.90f)
        c.drawPath(path, fill)

        // Glowing crimson international border line
        path.reset()
        path.moveTo(-r * 0.10f, -r * 0.56f)
        path.quadTo(r * 0.18f, -r * 0.10f, r * 0.30f, r * 0.52f)
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha)
        stroke.strokeWidth = max(3f, r * 0.036f)
        c.drawPath(path, stroke)

        // Location pins + expanding ripples
        val pins = arrayOf(-r * 0.32f to -r * 0.22f, -r * 0.02f to r * 0.05f, r * 0.18f to r * 0.24f)
        val ripplePhase = (t * 1.4f) % 1f
        for ((idx, pt) in pins.withIndex()) {
            val (px, py) = pt
            val rp = ((ripplePhase + idx * 0.3f) % 1f) * r * 0.18f
            stroke.color = aColor(Color.rgb(250, 204, 21), alpha, 1f - rp / (r * 0.18f))
            stroke.strokeWidth = 2f
            c.drawCircle(px, py, rp, stroke)
            fill.color = aColor(Color.rgb(239, 68, 68), alpha)
            c.drawCircle(px, py, r * 0.055f, fill)
            fill.color = aColor(Color.WHITE, alpha)
            c.drawCircle(px, py, r * 0.024f, fill)
        }

        // Animated curved red attack arrow from across border
        val arrowProg = 0.25f + 0.75f * ((t * 0.85f) % 1f)
        val ax0 = r * 0.68f
        val ay0 = -r * 0.28f
        val ctrlX = r * 0.34f
        val ctrlY = -r * 0.44f
        val ax1 = -r * 0.02f
        val ay1 = r * 0.04f

        path.reset()
        path.moveTo(ax0, ay0)
        val curX = (1 - arrowProg) * (1 - arrowProg) * ax0 + 2 * (1 - arrowProg) * arrowProg * ctrlX + arrowProg * arrowProg * ax1
        val curY = (1 - arrowProg) * (1 - arrowProg) * ay0 + 2 * (1 - arrowProg) * arrowProg * ctrlY + arrowProg * arrowProg * ay1
        path.quadTo((ax0 + curX) * 0.5f, ctrlY, curX, curY)
        stroke.color = aColor(Color.rgb(248, 113, 113), alpha)
        stroke.strokeWidth = max(3f, r * 0.042f)
        c.drawPath(path, stroke)

        fill.color = aColor(Color.rgb(254, 202, 202), alpha)
        c.drawCircle(curX, curY, r * 0.055f, fill)
    }

    // ---------- 5. Medical Helicopter Evacuation Arc on Map (Reference 0:26) ----------
    private fun drawMapHeliEvac(c: Canvas, r: Float, t: Float, alpha: Int, typeface: Typeface?) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(10, 26, 38), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        val sx = r * 0.56f
        val sy = r * 0.26f
        val ex = -r * 0.54f
        val ey = -r * 0.16f
        val cxCtrl = 0f
        val cyCtrl = -r * 0.56f

        // Dashed trajectory arc
        path.reset()
        path.moveTo(sx, sy)
        path.quadTo(cxCtrl, cyCtrl, ex, ey)
        dashStroke.color = aColor(Color.rgb(52, 211, 153), alpha, 0.85f)
        dashStroke.strokeWidth = max(2.4f, r * 0.03f)
        c.drawPath(path, dashStroke)

        // Start origin pin (red) & destination Hospital pin (emerald H)
        fill.color = aColor(Color.rgb(239, 68, 68), alpha)
        c.drawCircle(sx, sy, r * 0.07f, fill)
        fill.color = aColor(Color.rgb(16, 185, 129), alpha)
        c.drawCircle(ex, ey, r * 0.13f, fill)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = r * 0.14f
        textPaint.color = aColor(Color.WHITE, alpha)
        c.drawText("H", ex, ey + r * 0.05f, textPaint)

        // Flying helicopter moving smoothly along arc
        val u = (t * 0.55f) % 1f
        val hx = (1 - u) * (1 - u) * sx + 2 * (1 - u) * u * cxCtrl + u * u * ex
        val hy = (1 - u) * (1 - u) * sy + 2 * (1 - u) * u * cyCtrl + u * u * ey

        c.save()
        c.translate(hx, hy)
        // Rotor blades blur
        val rotorW = r * (0.24f + 0.06f * sin(t * 36f))
        stroke.color = aColor(Color.rgb(226, 232, 240), alpha, 0.90f)
        stroke.strokeWidth = max(2f, r * 0.025f)
        c.drawLine(-rotorW, -r * 0.11f, rotorW, -r * 0.11f, stroke)
        // Tail boom
        c.drawLine(r * 0.10f, 0f, r * 0.25f, -r * 0.04f, stroke)
        // Fuselage
        rect.set(-r * 0.14f, -r * 0.07f, r * 0.12f, r * 0.08f)
        fill.color = aColor(Color.rgb(248, 250, 252), alpha)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        // Medical red stripe/cross
        fill.color = aColor(Color.rgb(220, 38, 38), alpha)
        c.drawRect(-r * 0.04f, -r * 0.04f, r * 0.04f, r * 0.05f, fill)
        c.restore()
    }

    // ---------- 6. Radar Sweep & Numbered Alert Pins (Reference 0:30) ----------
    private fun drawRadarPinCluster(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?,
        entityCount: Int
    ) {
        val pinCount = if (entityCount > 0) entityCount.coerceIn(1, 15) else 5

        // Radar circles
        fill.color = aColor(Color.rgb(6, 28, 30), alpha, 0.95f)
        c.drawCircle(0f, 0f, r * 0.78f, fill)
        stroke.color = aColor(Color.rgb(16, 185, 129), alpha, 0.45f)
        stroke.strokeWidth = max(1.8f, r * 0.02f)
        c.drawCircle(0f, 0f, r * 0.78f, stroke)
        c.drawCircle(0f, 0f, r * 0.52f, stroke)
        c.drawCircle(0f, 0f, r * 0.26f, stroke)
        c.drawLine(-r * 0.78f, 0f, r * 0.78f, 0f, stroke)
        c.drawLine(0f, -r * 0.78f, 0f, r * 0.78f, stroke)

        // Rotating radar beam
        val deg = (t * 95f) % 360f
        rect.set(-r * 0.76f, -r * 0.76f, r * 0.76f, r * 0.76f)
        fill.color = aColor(Color.rgb(52, 211, 153), alpha, 0.24f)
        c.drawArc(rect, deg, 48f, true, fill)

        // Exact numbered pins inside radar
        val pinR = (r * (if (pinCount <= 5) 0.115f else 0.088f))
        for (i in 0 until pinCount) {
            val angle = (i.toFloat() / pinCount) * (2f * PI.toFloat()) - 0.6f
            val dist = r * (0.28f + ((i * 37) % 10) * 0.038f)
            val px = if (pinCount == 1) 0f else cos(angle) * dist
            val py = if (pinCount == 1) 0f else sin(angle) * dist
            drawCountNumberPill(
                c = c,
                cx = px,
                cy = py,
                pillR = pinR,
                number = i + 1,
                bgColor = Color.rgb(220, 38, 38),
                alpha = alpha,
                typeface = typeface
            )
        }
    }

    // ---------- 7. Night Watchtower, Searchlight & Quadcopter Drone (Reference 0:31–0:36) ----------
    private fun drawNightDroneSearchlight(c: Canvas, r: Float, t: Float, alpha: Int, entityCount: Int) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(8, 16, 30), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Watchtower on left
        stroke.color = aColor(Color.rgb(100, 116, 139), alpha)
        stroke.strokeWidth = max(2.2f, r * 0.028f)
        c.drawLine(-r * 0.68f, r * 0.62f, -r * 0.56f, -r * 0.24f, stroke)
        c.drawLine(-r * 0.40f, r * 0.62f, -r * 0.48f, -r * 0.24f, stroke)
        rect.set(-r * 0.62f, -r * 0.40f, -r * 0.42f, -r * 0.22f)
        fill.color = aColor(Color.rgb(51, 65, 85), alpha)
        c.drawRect(rect, fill)

        // Sweeping searchlight beam
        val sweep = sin(t * 1.4f) * r * 0.22f
        path.reset()
        path.moveTo(-r * 0.42f, -r * 0.30f)
        path.lineTo(r * 0.72f, r * 0.18f + sweep)
        path.lineTo(r * 0.45f, r * 0.65f + sweep * 0.5f)
        path.close()
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.22f)
        c.drawPath(path, fill)

        // Quadcopter surveillance drone hovering top-right
        val dx = r * 0.28f + sin(t * 2.1f) * r * 0.12f
        val dy = -r * 0.36f + cos(t * 2.6f) * r * 0.05f
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha)
        stroke.strokeWidth = max(2f, r * 0.028f)
        c.drawLine(dx - r * 0.22f, dy, dx + r * 0.22f, dy, stroke)
        fill.color = aColor(Color.rgb(226, 232, 240), alpha)
        c.drawCircle(dx, dy, r * 0.075f, fill)
        // Rotors + downward scan cone
        val rw = r * (0.09f + 0.03f * sin(t * 32f))
        c.drawLine(dx - r * 0.22f - rw, dy - r * 0.05f, dx - r * 0.22f + rw, dy - r * 0.05f, stroke)
        c.drawLine(dx + r * 0.22f - rw, dy - r * 0.05f, dx + r * 0.22f + rw, dy - r * 0.05f, stroke)
        path.reset()
        path.moveTo(dx, dy + r * 0.05f)
        path.lineTo(dx - r * 0.22f, r * 0.48f)
        path.lineTo(dx + r * 0.22f, r * 0.48f)
        path.close()
        fill.color = aColor(Color.rgb(56, 189, 248), alpha, 0.14f)
        c.drawPath(path, fill)

        // Joint Forces patrol soldiers in foreground (dynamic count up to 5, default 3)
        val patrolCount = if (entityCount in 1..6) entityCount else 3
        for (i in 0 until patrolCount) {
            val sx = -r * 0.08f + i * r * 0.26f - (patrolCount - 3) * r * 0.10f
            drawTacticalPerson(
                c = c,
                cx = sx,
                cy = r * 0.34f,
                figH = r * 0.44f,
                bodyColor = Color.rgb(45, 78, 52),
                accentColor = Color.rgb(163, 230, 53),
                alpha = alpha,
                helmetOrHood = 1
            )
        }
    }

    // ---------- 8. BD Map + Yellow Ruler ("১ ইঞ্চি মাটি") + No Compromise X (Reference 0:37–0:46) ----------
    private fun drawMapRulerNoCompromise(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(12, 24, 34), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Stylized BD silhouette centered
        path.reset()
        path.moveTo(-r * 0.26f, -r * 0.56f)
        path.lineTo(r * 0.06f, -r * 0.50f)
        path.lineTo(r * 0.24f, -r * 0.26f)
        path.lineTo(r * 0.16f, -r * 0.04f)
        path.lineTo(r * 0.34f, r * 0.24f)
        path.lineTo(r * 0.22f, r * 0.50f)
        path.lineTo(-r * 0.04f, r * 0.42f)
        path.lineTo(-r * 0.28f, r * 0.46f)
        path.lineTo(-r * 0.34f, r * 0.02f)
        path.close()
        fill.color = aColor(Color.rgb(16, 185, 129), alpha, 0.88f)
        c.drawPath(path, fill)
        stroke.color = aColor(Color.rgb(250, 204, 21), alpha, 0.85f)
        stroke.strokeWidth = max(2f, r * 0.026f)
        c.drawPath(path, stroke)

        val isCompromiseDeny = labelText.contains("আপস") || labelText.contains("compromise", ignoreCase = true)
        if (isCompromiseDeny) {
            // Bold red X stamped over map/pact
            val slam = 0.88f + 0.12f * abs(sin(t * 4f))
            stroke.color = aColor(Color.rgb(239, 68, 68), alpha)
            stroke.strokeWidth = max(4f, r * 0.09f)
            c.drawLine(-r * 0.34f * slam, -r * 0.34f * slam, r * 0.34f * slam, r * 0.34f * slam, stroke)
            c.drawLine(r * 0.34f * slam, -r * 0.34f * slam, -r * 0.34f * slam, r * 0.34f * slam, stroke)
        } else {
            // Animated yellow measuring ruler next to map
            val rx = r * 0.48f
            val slideY = sin(t * 2.2f) * r * 0.06f
            rect.set(rx - r * 0.09f, -r * 0.44f + slideY, rx + r * 0.09f, r * 0.44f + slideY)
            fill.color = aColor(Color.rgb(250, 204, 21), alpha)
            c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
            stroke.color = aColor(Color.rgb(15, 23, 42), alpha)
            stroke.strokeWidth = 2f
            for (tick in 0..7) {
                val ty = rect.top + r * 0.08f + tick * r * 0.10f
                val tw = if (tick % 2 == 0) r * 0.09f else r * 0.05f
                c.drawLine(rect.left, ty, rect.left + tw, ty, stroke)
            }
            // "১\"" callout pill
            rect.set(-r * 0.78f, -r * 0.14f, -r * 0.40f, r * 0.10f)
            fill.color = aColor(Color.rgb(250, 204, 21), alpha)
            c.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
            textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
            textPaint.textSize = r * 0.12f
            textPaint.color = aColor(Color.rgb(15, 23, 42), alpha)
            c.drawText("১ ইঞ্চি", rect.centerX(), rect.centerY() + r * 0.04f, textPaint)
        }
    }

    // ---------- 9. Underground Roots Uprooting (Reference 0:47–0:50) ----------
    private fun drawUndergroundRootUproot(c: Canvas, r: Float, t: Float, alpha: Int) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(15, 23, 36), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Underground dark soil lower half
        rect.set(-r * 0.94f, -r * 0.05f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(42, 24, 16), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)

        // Surface green grass strip
        fill.color = aColor(Color.rgb(22, 163, 74), alpha)
        c.drawRect(-r * 0.94f, -r * 0.10f, r * 0.94f, -r * 0.02f, fill)

        // Pulsing uprooted red roots pulling upward
        val lift = abs(sin(t * 2.0f)) * r * 0.16f
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha)
        stroke.strokeWidth = max(2.6f, r * 0.036f)
        val rootAngles = floatArrayOf(-0.48f, -0.22f, 0f, 0.24f, 0.50f)
        for (a in rootAngles) {
            path.reset()
            path.moveTo(0f, -r * 0.18f - lift)
            val mx = sin(a) * r * 0.34f
            val my = r * 0.22f - lift * 0.6f
            val ex = sin(a * 1.45f) * r * 0.62f
            val ey = r * 0.56f - lift * 0.4f
            path.quadTo(mx, my, ex, ey)
            c.drawPath(path, stroke)
        }
        // Upward extraction arrow
        stroke.color = aColor(Color.rgb(250, 204, 21), alpha)
        stroke.strokeWidth = max(3f, r * 0.045f)
        c.drawLine(0f, -r * 0.18f - lift, 0f, -r * 0.56f - lift * 0.3f, stroke)
        c.drawLine(-r * 0.12f, -r * 0.42f - lift * 0.3f, 0f, -r * 0.56f - lift * 0.3f, stroke)
        c.drawLine(r * 0.12f, -r * 0.42f - lift * 0.3f, 0f, -r * 0.56f - lift * 0.3f, stroke)
    }

    // ---------- 10. Night Hospital & Green ECG Heartbeat Monitor (Reference 0:56–1:00) ----------
    private fun drawHospitalEcgRecovery(c: Canvas, r: Float, t: Float, alpha: Int) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(10, 24, 34), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Hospital silhouette top/background
        rect.set(-r * 0.44f, -r * 0.56f, r * 0.44f, r * 0.12f)
        fill.color = aColor(Color.rgb(30, 41, 59), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        // Lit hospital windows
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.85f)
        for (wx in -1..1) {
            if (wx == 0) continue
            c.drawRect(wx * r * 0.25f - r * 0.06f, -r * 0.38f, wx * r * 0.25f + r * 0.06f, -r * 0.24f, fill)
            c.drawRect(wx * r * 0.25f - r * 0.06f, -r * 0.16f, wx * r * 0.25f + r * 0.06f, -r * 0.02f, fill)
        }
        // Glowing red cross sign
        fill.color = aColor(Color.rgb(220, 38, 38), alpha)
        c.drawCircle(0f, -r * 0.48f, r * 0.14f, fill)
        fill.color = aColor(Color.WHITE, alpha)
        c.drawRect(-r * 0.03f, -r * 0.56f, r * 0.03f, -r * 0.40f, fill)
        c.drawRect(-r * 0.08f, -r * 0.51f, r * 0.08f, -r * 0.45f, fill)

        // Animated green ECG PQRST heartbeat waveform across bottom half
        val baseY = r * 0.42f
        val shift = (t * 0.55f) % 1f
        path.reset()
        val steps = 36
        for (i in 0..steps) {
            val u = i.toFloat() / steps
            val x = -r * 0.84f + u * r * 1.68f
            val phase = (u + shift) % 1f
            val spike = when {
                phase in 0.42f..0.46f -> -r * 0.06f
                phase in 0.47f..0.52f -> r * 0.08f
                phase in 0.52f..0.58f -> -r * 0.34f
                phase in 0.58f..0.64f -> r * 0.14f
                phase in 0.65f..0.72f -> -r * 0.08f
                else -> 0f
            }
            val y = baseY + spike
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        stroke.color = aColor(Color.rgb(34, 197, 94), alpha)
        stroke.strokeWidth = max(2.8f, r * 0.038f)
        c.drawPath(path, stroke)

        // Pulsing heart icon right side
        val beat = 1f + 0.18f * abs(sin(t * 4.5f))
        fill.color = aColor(Color.rgb(244, 63, 94), alpha)
        c.drawCircle(r * 0.68f - r * 0.04f * beat, -r * 0.38f, r * 0.06f * beat, fill)
        c.drawCircle(r * 0.68f + r * 0.04f * beat, -r * 0.38f, r * 0.06f * beat, fill)
    }

    // ---------- 11. Kidnapping Alert & Search Rescue ----------
    private fun drawKidnappingRescueAlert(c: Canvas, r: Float, t: Float, alpha: Int, entityCount: Int) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(18, 16, 36), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Police siren glow top
        val sirenSwap = sin(t * 10f) > 0f
        fill.color = aColor(if (sirenSwap) Color.rgb(239, 68, 68) else Color.rgb(59, 130, 246), alpha, 0.25f)
        c.drawCircle(0f, -r * 0.42f, r * 0.46f, fill)

        // Van silhouette + headlights
        val vx = sin(t * 2.4f) * r * 0.10f
        rect.set(-r * 0.68f + vx, -r * 0.06f, -r * 0.06f + vx, r * 0.38f)
        fill.color = aColor(Color.rgb(51, 65, 85), alpha)
        c.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        fill.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawCircle(-r * 0.54f + vx, r * 0.42f, r * 0.09f, fill)
        c.drawCircle(-r * 0.20f + vx, r * 0.42f, r * 0.09f, fill)

        // Distress alert circle around victim figure(s) on right
        val count = if (entityCount in 1..4) entityCount else 1
        for (i in 0 until count) {
            val px = r * 0.38f + (i - (count - 1) * 0.5f) * r * 0.24f
            drawTacticalPerson(
                c = c,
                cx = px,
                cy = r * 0.16f,
                figH = r * 0.50f,
                bodyColor = Color.rgb(245, 158, 11),
                accentColor = Color.rgb(254, 240, 138),
                alpha = alpha,
                helmetOrHood = 0
            )
        }
        val ringPulse = 1f + 0.18f * abs(sin(t * 4.2f))
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha, 0.85f)
        stroke.strokeWidth = max(2.2f, r * 0.03f)
        c.drawCircle(r * 0.38f, r * 0.12f, r * 0.30f * ringPulse, stroke)
    }

    // ---------- 12. Child Protection & Anti-Abuse Shield (Policy-Safe, Zero Graphic Harm) ----------
    private fun drawChildProtectionAbuse(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?,
        entityCount: Int
    ) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(14, 26, 44), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Bright protective shield dome
        val shieldPulse = 1f + 0.06f * sin(t * 3.5f)
        path.reset()
        path.moveTo(0f, -r * 0.54f * shieldPulse)
        path.lineTo(r * 0.54f * shieldPulse, -r * 0.32f * shieldPulse)
        path.quadTo(r * 0.52f * shieldPulse, r * 0.32f * shieldPulse, 0f, r * 0.58f * shieldPulse)
        path.quadTo(-r * 0.52f * shieldPulse, r * 0.32f * shieldPulse, -r * 0.54f * shieldPulse, -r * 0.32f * shieldPulse)
        path.close()
        fill.color = aColor(Color.rgb(16, 185, 129), alpha, 0.24f)
        c.drawPath(path, fill)
        stroke.color = aColor(Color.rgb(52, 211, 153), alpha, 0.95f)
        stroke.strokeWidth = max(2.6f, r * 0.034f)
        c.drawPath(path, stroke)

        // Sheltered child figures inside shield
        val count = if (entityCount in 1..4) entityCount else 1
        for (i in 0 until count) {
            val cx = (i - (count - 1) * 0.5f) * r * 0.26f
            drawTacticalPerson(
                c = c,
                cx = cx,
                cy = r * 0.10f,
                figH = if (count == 1) r * 0.58f else r * 0.44f,
                bodyColor = Color.rgb(56, 189, 248),
                accentColor = Color.rgb(253, 224, 71),
                alpha = alpha,
                helmetOrHood = 3
            )
        }

        // Helpline pill "১০৯৮" at top corner
        rect.set(r * 0.24f, -r * 0.62f, r * 0.84f, -r * 0.40f)
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = r * 0.115f
        textPaint.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawText("১০৯৮ সুরক্ষা", rect.centerX(), rect.centerY() + r * 0.04f, textPaint)
    }

    // ---------- 13. Food Crisis, Ration & Adulteration Check ----------
    private fun drawFoodCrisisInspection(c: Canvas, r: Float, t: Float, alpha: Int) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(24, 28, 22), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Grain sack on left
        rect.set(-r * 0.70f, -r * 0.18f, -r * 0.12f, r * 0.50f)
        fill.color = aColor(Color.rgb(180, 138, 84), alpha)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)
        fill.color = aColor(Color.rgb(16, 185, 129), alpha)
        c.drawRect(-r * 0.62f, r * 0.06f, -r * 0.20f, r * 0.22f, fill)

        // Food ration plate/bowl right
        rect.set(r * 0.06f, r * 0.08f, r * 0.72f, r * 0.48f)
        fill.color = aColor(Color.rgb(226, 232, 240), alpha)
        c.drawArc(rect, 0f, 180f, true, fill)
        fill.color = aColor(Color.rgb(250, 204, 21), alpha, 0.9f)
        c.drawCircle(r * 0.39f, r * 0.14f, r * 0.18f, fill)

        // Sweeping magnifying glass inspection ring
        val mx = r * 0.10f + sin(t * 2.3f) * r * 0.26f
        val my = -r * 0.12f + cos(t * 1.8f) * r * 0.10f
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha)
        stroke.strokeWidth = max(3f, r * 0.045f)
        c.drawCircle(mx, my, r * 0.24f, stroke)
        c.drawLine(mx + r * 0.17f, my + r * 0.17f, mx + r * 0.34f, my + r * 0.34f, stroke)
    }

    // ---------- 14. Robbery, Terror & Homicide Crime Investigation ----------
    private fun drawRobberyTerrorCrime(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?,
        entityCount: Int
    ) {
        rect.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fill.color = aColor(Color.rgb(26, 12, 18), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Flashing patrol siren aura
        val flash = sin(t * 9f) > 0f
        fill.color = aColor(if (flash) Color.rgb(239, 68, 68) else Color.rgb(59, 130, 246), alpha, 0.22f)
        c.drawCircle(0f, -r * 0.30f, r * 0.44f, fill)

        // Caution diagonal police tape across mid-scene
        fill.color = aColor(Color.rgb(250, 204, 21), alpha, 0.90f)
        c.save()
        c.rotate(-7f)
        c.drawRect(-r * 0.96f, r * 0.28f, r * 0.96f, r * 0.42f, fill)
        c.restore()

        // Suspects or broken vault lock
        if (entityCount > 0) {
            val count = entityCount.coerceIn(1, 10)
            val span = min(r * 1.40f, count * r * 0.28f)
            for (i in 0 until count) {
                val fx = if (count == 1) 0f else -span * 0.5f + (i.toFloat() / (count - 1)) * span
                drawTacticalPerson(
                    c = c,
                    cx = fx,
                    cy = r * 0.02f,
                    figH = if (count <= 3) r * 0.56f else r * 0.40f,
                    bodyColor = Color.rgb(71, 85, 105),
                    accentColor = Color.rgb(239, 68, 68),
                    alpha = alpha,
                    helmetOrHood = 2,
                    handcuffed = true
                )
                drawCountNumberPill(
                    c = c,
                    cx = fx,
                    cy = -r * 0.36f,
                    pillR = r * 0.08f,
                    number = i + 1,
                    bgColor = Color.rgb(220, 38, 38),
                    alpha = alpha,
                    typeface = typeface
                )
            }
        } else {
            // Broken security vault + red danger alert triangle
            rect.set(-r * 0.34f, -r * 0.26f, r * 0.34f, r * 0.24f)
            fill.color = aColor(Color.rgb(51, 65, 85), alpha)
            c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
            stroke.color = aColor(Color.rgb(239, 68, 68), alpha)
            stroke.strokeWidth = max(2.4f, r * 0.036f)
            c.drawCircle(0f, -r * 0.01f, r * 0.15f, stroke)
            c.drawLine(-r * 0.14f, -r * 0.14f, r * 0.14f, r * 0.14f, stroke)
        }
    }
}
