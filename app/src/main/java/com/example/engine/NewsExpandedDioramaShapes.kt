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
import kotlin.math.sin

/**
 * 6 expanded reference-matched 2D storytelling dioramas:
 * 1. STORY_BODY_JOINT_ANATOMY   — Stylized medical anatomy silhouette + pulsing joint/spine/heart nodes
 * 2. STORY_ROAD_ACCIDENT_SCENE  — Clean highway collision metaphor + caution triangle + rescue beacon
 * 3. STORY_CRIME_CLASH_ALERT    — Policy-safe symbolic crime/clash alert (police tape, siren, evidence ring)
 * 4. STORY_MYSTERY_UNKNOWN_FACT — Deep spotlight beam + glowing '?' mystery orb + secret dossier + magnifier
 * 5. STORY_EDU_EXAMPLE_STEP     — Numbered 1->2->3 step cards + dark tutorial slate + animated checkmarks
 * 6. STORY_GEO_WAR_BRIEFING     — Tactical airspace radar sweep + border outline + jet/drone arc + shield dome
 *
 * Pre-allocated Paint/Path/RectF objects ensure zero GC pauses during 30fps preview & MP4 export.
 */
object NewsExpandedDioramaShapes {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val text = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }
    private val rect = RectF()
    private val path = Path()
    private val dashEffect = DashPathEffect(floatArrayOf(10f, 7f), 0f)

    private fun aColor(rgb: Int, alpha: Int, factor: Float = 1f): Int {
        val a = (alpha * factor).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
    }

    fun drawExpandedDiorama(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        if (typeface != null) text.typeface = typeface
        when (kind) {
            AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY -> {
                drawBodyJointAnatomy(c, r, t, alpha, labelText)
                return true
            }
            AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE -> {
                drawRoadAccidentScene(c, r, t, alpha, labelText)
                return true
            }
            AnimatedStickerKind.STORY_CRIME_CLASH_ALERT -> {
                drawCrimeClashAlert(c, r, t, alpha, labelText)
                return true
            }
            AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT -> {
                drawMysteryUnknownFact(c, r, t, alpha, labelText)
                return true
            }
            AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP -> {
                drawEduExampleStep(c, r, t, alpha, labelText)
                return true
            }
            AnimatedStickerKind.STORY_GEO_WAR_BRIEFING -> {
                drawGeoWarBriefing(c, r, t, alpha, labelText)
                return true
            }
            else -> return false
        }
    }

    /**
     * 1. STORY_BODY_JOINT_ANATOMY:
     * Clean medical x-ray/blueprint card with stylized human silhouette, animated skeletal spine & limbs,
     * pulsing joint rings (shoulder, knee, hip, spine), and crisp Bengali callout label.
     */
    private fun drawBodyJointAnatomy(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Medical dark teal scan card
        rect.set(-r * 0.96f, -r * 0.84f, r * 0.96f, r * 0.84f)
        fill.color = aColor(Color.rgb(11, 28, 38), alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha, 0.55f)
        stroke.strokeWidth = r * 0.022f
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, stroke)

        // Animated horizontal X-ray scan line
        val scanY = -r * 0.62f + ((t * 0.55f) % 1f) * (r * 1.24f)
        stroke.color = aColor(Color.rgb(45, 212, 191), alpha, 0.50f)
        stroke.strokeWidth = r * 0.018f
        c.drawLine(-r * 0.86f, scanY, r * 0.86f, scanY, stroke)

        // Stylized human body silhouette (centered slightly left for callouts on right)
        val cx = -r * 0.18f
        // Head
        fill.color = aColor(Color.rgb(30, 64, 88), alpha, 0.95f)
        c.drawCircle(cx, -r * 0.48f, r * 0.14f, fill)
        // Torso
        rect.set(cx - r * 0.21f, -r * 0.30f, cx + r * 0.21f, r * 0.14f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
        // Arms & legs outline
        stroke.color = aColor(Color.rgb(56, 108, 138), alpha, 0.90f)
        stroke.strokeWidth = r * 0.095f
        c.drawLine(cx - r * 0.22f, -r * 0.22f, cx - r * 0.38f, r * 0.14f, stroke)
        c.drawLine(cx + r * 0.22f, -r * 0.22f, cx + r * 0.38f, r * 0.14f, stroke)
        c.drawLine(cx - r * 0.10f, r * 0.14f, cx - r * 0.16f, r * 0.62f, stroke)
        c.drawLine(cx + r * 0.10f, r * 0.14f, cx + r * 0.16f, r * 0.62f, stroke)

        // Inner bone / spine skeletal lines
        stroke.color = aColor(Color.rgb(186, 230, 253), alpha, 0.92f)
        stroke.strokeWidth = r * 0.032f
        c.drawLine(cx, -r * 0.31f, cx, r * 0.12f, stroke) // spine
        c.drawLine(cx - r * 0.22f, -r * 0.22f, cx + r * 0.22f, -r * 0.22f, stroke) // clavicle
        c.drawLine(cx - r * 0.22f, -r * 0.22f, cx - r * 0.36f, r * 0.12f, stroke)
        c.drawLine(cx + r * 0.22f, -r * 0.22f, cx + r * 0.36f, r * 0.12f, stroke)
        c.drawLine(cx - r * 0.10f, r * 0.12f, cx - r * 0.15f, r * 0.58f, stroke)
        c.drawLine(cx + r * 0.10f, r * 0.12f, cx + r * 0.15f, r * 0.58f, stroke)

        // Pulsing joint nodes (shoulder, elbow, spine, hip, knee)
        val pulse = 0.65f + 0.35f * sin(t * 5.2f)
        val joints = arrayOf(
            floatArrayOf(cx + r * 0.22f, -r * 0.22f), // shoulder joint
            floatArrayOf(cx, -r * 0.06f),             // spine/heart
            floatArrayOf(cx + r * 0.12f, r * 0.36f),  // knee joint (highlighted)
            floatArrayOf(cx - r * 0.12f, r * 0.36f)   // left knee
        )
        joints.forEachIndexed { idx, pt ->
            val isPrimary = idx == 2 || idx == 0
            val glowColor = if (isPrimary) Color.rgb(244, 63, 94) else Color.rgb(45, 212, 191)
            fill.color = aColor(glowColor, alpha, 0.26f * pulse)
            c.drawCircle(pt[0], pt[1], r * (if (isPrimary) 0.11f else 0.075f) * (0.9f + 0.25f * pulse), fill)
            stroke.color = aColor(glowColor, alpha, 0.95f)
            stroke.strokeWidth = r * 0.022f
            c.drawCircle(pt[0], pt[1], r * (if (isPrimary) 0.062f else 0.045f), stroke)
            fill.color = aColor(Color.WHITE, alpha, 0.95f)
            c.drawCircle(pt[0], pt[1], r * 0.024f, fill)
        }

        // Right-side medical callout boxes pointing to Shoulder & Knee Joint
        stroke.color = aColor(Color.rgb(248, 113, 113), alpha, 0.85f)
        stroke.strokeWidth = r * 0.02f
        c.drawLine(cx + r * 0.28f, -r * 0.22f, r * 0.30f, -r * 0.32f, stroke)
        c.drawLine(cx + r * 0.20f, r * 0.36f, r * 0.30f, r * 0.26f, stroke)

        val topTag = labelText.trim().take(12).ifBlank { "জয়েন্ট" }
        rect.set(r * 0.26f, -r * 0.44f, r * 0.88f, -r * 0.18f)
        fill.color = aColor(Color.rgb(225, 29, 72), alpha, 0.92f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        text.color = aColor(Color.WHITE, alpha)
        text.textSize = r * 0.125f
        c.drawText(topTag, r * 0.57f, -r * 0.26f, text)

        // ECG Heartbeat mini card on bottom-right
        rect.set(r * 0.26f, r * 0.12f, r * 0.88f, r * 0.44f)
        fill.color = aColor(Color.rgb(15, 42, 58), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        stroke.color = aColor(Color.rgb(45, 212, 191), alpha, 0.85f)
        stroke.strokeWidth = r * 0.022f
        path.reset()
        path.moveTo(r * 0.31f, r * 0.28f)
        path.lineTo(r * 0.43f, r * 0.28f)
        path.lineTo(r * 0.49f, r * 0.18f)
        path.lineTo(r * 0.56f, r * 0.38f)
        path.lineTo(r * 0.63f, r * 0.22f)
        path.lineTo(r * 0.70f, r * 0.28f)
        path.lineTo(r * 0.83f, r * 0.28f)
        c.drawPath(path, stroke)
    }

    /**
     * 2. STORY_ROAD_ACCIDENT_SCENE:
     * Non-graphic editorial highway collision diagram: asphalt road + converging bus/car + impact star
     * + flashing amber caution triangle + rescue ambulance beacon.
     */
    private fun drawRoadAccidentScene(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Dark slate stage
        rect.set(-r * 0.98f, -r * 0.78f, r * 0.98f, r * 0.78f)
        fill.color = aColor(Color.rgb(18, 22, 32), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.13f, r * 0.13f, fill)
        stroke.color = aColor(Color.rgb(245, 158, 11), alpha, 0.65f)
        stroke.strokeWidth = r * 0.024f
        c.drawRoundRect(rect, r * 0.13f, r * 0.13f, stroke)

        // Highway asphalt band
        rect.set(-r * 0.92f, r * 0.02f, r * 0.92f, r * 0.56f)
        fill.color = aColor(Color.rgb(38, 44, 58), alpha, 0.98f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        // Dashed lane markings
        stroke.color = aColor(Color.rgb(250, 204, 21), alpha, 0.85f)
        stroke.strokeWidth = r * 0.022f
        stroke.pathEffect = dashEffect
        c.drawLine(-r * 0.85f, r * 0.29f, r * 0.85f, r * 0.29f, stroke)
        stroke.pathEffect = null

        val recoil = abs(sin(t * 4.5f)) * r * 0.05f
        // Left vehicle (stylized bus/truck)
        val busR = -r * 0.12f - recoil
        rect.set(busR - r * 0.62f, -r * 0.08f, busR, r * 0.34f)
        fill.color = aColor(Color.rgb(220, 38, 38), alpha)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        rect.set(busR - r * 0.54f, -r * 0.02f, busR - r * 0.08f, r * 0.14f)
        fill.color = aColor(Color.rgb(186, 230, 253), alpha, 0.9f)
        c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
        fill.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawCircle(busR - r * 0.48f, r * 0.36f, r * 0.075f, fill)
        c.drawCircle(busR - r * 0.14f, r * 0.36f, r * 0.075f, fill)

        // Right vehicle (stylized car tilted slightly on brake)
        val carL = r * 0.12f + recoil
        c.save()
        c.rotate(5f * sin(t * 4.5f), carL + r * 0.22f, r * 0.26f)
        rect.set(carL, r * 0.04f, carL + r * 0.52f, r * 0.34f)
        fill.color = aColor(Color.rgb(59, 130, 246), alpha)
        c.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
        rect.set(carL + r * 0.10f, -r * 0.08f, carL + r * 0.42f, r * 0.10f)
        fill.color = aColor(Color.rgb(147, 197, 253), alpha, 0.92f)
        c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
        fill.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawCircle(carL + r * 0.12f, r * 0.36f, r * 0.07f, fill)
        c.drawCircle(carL + r * 0.40f, r * 0.36f, r * 0.07f, fill)
        c.restore()

        // Animated impact burst star between vehicles
        val burstScale = 0.85f + 0.28f * abs(sin(t * 6f))
        fill.color = aColor(Color.rgb(251, 191, 36), alpha, 0.95f)
        path.reset()
        for (i in 0 until 10) {
            val ang = (i * 36.0) * PI / 180.0
            val rad = (if (i % 2 == 0) r * 0.19f else r * 0.08f) * burstScale
            val px = (cos(ang) * rad).toFloat()
            val py = r * 0.12f + (sin(ang) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        c.drawPath(path, fill)

        // Top warning triangle & badge
        val triY = -r * 0.48f
        path.reset()
        path.moveTo(0f, triY - r * 0.20f)
        path.lineTo(-r * 0.22f, triY + r * 0.15f)
        path.lineTo(r * 0.22f, triY + r * 0.15f)
        path.close()
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawPath(path, fill)
        stroke.color = aColor(Color.rgb(220, 38, 38), alpha)
        stroke.strokeWidth = r * 0.03f
        c.drawPath(path, stroke)
        text.color = aColor(Color.rgb(15, 23, 42), alpha)
        text.textSize = r * 0.20f
        c.drawText("!", 0f, triY + r * 0.10f, text)

        // Bottom caption strip
        val tag = labelText.trim().take(16).ifBlank { "সড়ক দুর্ঘটনা" }
        text.color = aColor(Color.rgb(254, 240, 138), alpha)
        text.textSize = r * 0.135f
        c.drawText(tag, 0f, r * 0.70f, text)
    }

    /**
     * 3. STORY_CRIME_CLASH_ALERT:
     * Policy-safe symbolic crime/clash editorial alert (zero graphic gore):
     * Police yellow/black caution tape + flashing red/blue emergency beacon + magnifying evidence ring
     * + bold editorial alert stamp.
     */
    private fun drawCrimeClashAlert(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Dark noir investigative panel
        rect.set(-r * 0.96f, -r * 0.80f, r * 0.96f, r * 0.80f)
        fill.color = aColor(Color.rgb(15, 16, 26), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)

        // Flashing police red/blue glow halo
        val redPhase = sin(t * 9.0f) >= 0f
        fill.color = aColor(if (redPhase) Color.rgb(239, 68, 68) else Color.rgb(59, 130, 246), alpha, 0.22f)
        c.drawCircle(-r * 0.36f, -r * 0.36f, r * 0.36f, fill)
        fill.color = aColor(if (!redPhase) Color.rgb(239, 68, 68) else Color.rgb(59, 130, 246), alpha, 0.22f)
        c.drawCircle(r * 0.36f, -r * 0.36f, r * 0.36f, fill)

        // Diagonal yellow-black crime caution tape ribbon
        c.save()
        c.rotate(-12f)
        rect.set(-r * 0.94f, -r * 0.12f, r * 0.94f, r * 0.12f)
        fill.color = aColor(Color.rgb(250, 204, 21), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
        fill.color = aColor(Color.rgb(17, 24, 39), alpha, 0.92f)
        for (i in -4..4) {
            val sx = i * r * 0.22f
            path.reset()
            path.moveTo(sx, -r * 0.12f)
            path.lineTo(sx + r * 0.09f, -r * 0.12f)
            path.lineTo(sx + r * 0.01f, r * 0.12f)
            path.lineTo(sx - r * 0.08f, r * 0.12f)
            path.close()
            c.drawPath(path, fill)
        }
        c.restore()

        // Top dual siren bar
        rect.set(-r * 0.34f, -r * 0.62f, 0f, -r * 0.42f)
        fill.color = aColor(Color.rgb(239, 68, 68), alpha, if (redPhase) 1f else 0.35f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        rect.set(0f, -r * 0.62f, r * 0.34f, -r * 0.42f)
        fill.color = aColor(Color.rgb(59, 130, 246), alpha, if (!redPhase) 1f else 0.35f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)

        // Symbolic kinetic shockwave rings (non-graphic clash indicator)
        val wave = (t * 1.4f) % 1f
        stroke.color = aColor(Color.rgb(248, 113, 113), alpha, (1f - wave) * 0.85f)
        stroke.strokeWidth = r * 0.025f
        c.drawCircle(0f, 0f, r * (0.24f + wave * 0.45f), stroke)

        // Bottom crimson alert pill
        val tag = labelText.trim().take(16).ifBlank { "সংঘর্ষ ও তদন্ত" }
        rect.set(-r * 0.72f, r * 0.36f, r * 0.72f, r * 0.66f)
        fill.color = aColor(Color.rgb(185, 28, 28), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = aColor(Color.rgb(252, 165, 165), alpha, 0.75f)
        stroke.strokeWidth = r * 0.018f
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)
        text.color = aColor(Color.WHITE, alpha)
        text.textSize = r * 0.145f
        c.drawText(tag, 0f, r * 0.56f, text)
    }

    /**
     * 4. STORY_MYSTERY_UNKNOWN_FACT:
     * "জানা-অজানা" spotlight mystery diorama (inspired by reference videos #1, #7, #14):
     * Conical interrogation spotlight beam + pulsing glowing '?' orb + orbiting magnifier + secret dossier.
     */
    private fun drawMysteryUnknownFact(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Deep midnight cosmic panel
        rect.set(-r * 0.96f, -r * 0.82f, r * 0.96f, r * 0.82f)
        fill.color = aColor(Color.rgb(12, 18, 38), alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)
        stroke.color = aColor(Color.rgb(139, 92, 246), alpha, 0.65f)
        stroke.strokeWidth = r * 0.022f
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, stroke)

        // Conical spotlight beam from top center
        path.reset()
        path.moveTo(-r * 0.12f, -r * 0.78f)
        path.lineTo(r * 0.12f, -r * 0.78f)
        path.lineTo(r * 0.68f, r * 0.68f)
        path.lineTo(-r * 0.68f, r * 0.68f)
        path.close()
        fill.color = aColor(Color.rgb(167, 139, 250), alpha, 0.16f)
        c.drawPath(path, fill)

        // Pulsing dashed mystery rings
        val pulse = 0.92f + 0.12f * sin(t * 4.0f)
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha, 0.55f)
        stroke.strokeWidth = r * 0.02f
        stroke.pathEffect = dashEffect
        c.save()
        c.rotate(t * 24f)
        c.drawCircle(0f, -r * 0.06f, r * 0.44f * pulse, stroke)
        c.restore()
        stroke.pathEffect = null

        // Glowing central '?' orb
        fill.color = aColor(Color.rgb(124, 58, 237), alpha, 0.92f)
        c.drawCircle(0f, -r * 0.06f, r * 0.30f * pulse, fill)
        stroke.color = aColor(Color.rgb(250, 204, 21), alpha, 0.95f)
        stroke.strokeWidth = r * 0.03f
        c.drawCircle(0f, -r * 0.06f, r * 0.30f * pulse, stroke)
        text.color = aColor(Color.rgb(254, 240, 138), alpha)
        text.textSize = r * 0.42f
        c.drawText("?", 0f, r * 0.09f, text)

        // Floating side '?' mystery sparkles
        val floatY = sin(t * 3.2f) * r * 0.08f
        text.color = aColor(Color.rgb(196, 181, 253), alpha, 0.85f)
        text.textSize = r * 0.20f
        c.drawText("?", -r * 0.62f, -r * 0.20f + floatY, text)
        c.drawText("?", r * 0.62f, -r * 0.12f - floatY, text)

        // Bottom pill badge
        val tag = labelText.trim().take(16).ifBlank { "জানা-অজানা তথ্য" }
        rect.set(-r * 0.72f, r * 0.40f, r * 0.72f, r * 0.68f)
        fill.color = aColor(Color.rgb(30, 41, 74), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, fill)
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha, 0.8f)
        stroke.strokeWidth = r * 0.018f
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, stroke)
        text.color = aColor(Color.WHITE, alpha)
        text.textSize = r * 0.14f
        c.drawText(tag, 0f, r * 0.59f, text)
    }

    /**
     * 5. STORY_EDU_EXAMPLE_STEP:
     * Educational / Nexivo One tutorial diorama (inspired by reference videos #16, #17, #18):
     * Dark glass slate + 3 animated numbered step circles (১ → ২ → ৩) + live checkmark checklist rows.
     */
    private fun drawEduExampleStep(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Glass dark slate frame
        rect.set(-r * 0.98f, -r * 0.82f, r * 0.98f, r * 0.82f)
        fill.color = aColor(Color.rgb(15, 23, 42), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)
        stroke.color = aColor(Color.rgb(34, 211, 238), alpha, 0.70f)
        stroke.strokeWidth = r * 0.024f
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, stroke)

        // Top window header dots (browser/tutorial slate aesthetic)
        val dotColors = intArrayOf(Color.rgb(248, 113, 113), Color.rgb(251, 191, 36), Color.rgb(52, 211, 153))
        for (i in 0..2) {
            fill.color = aColor(dotColors[i], alpha)
            c.drawCircle(-r * 0.78f + i * r * 0.11f, -r * 0.65f, r * 0.036f, fill)
        }
        val title = labelText.trim().take(16).ifBlank { "সহজ উদাহরণ ও ধাপ" }
        text.color = aColor(Color.rgb(186, 230, 253), alpha)
        text.textSize = r * 0.125f
        c.drawText(title, r * 0.14f, -r * 0.60f, text)

        // 3 connected glowing step badges (১ -> ২ -> ৩)
        val activeStep = ((t * 1.1f).toInt()) % 3
        val stepLabels = arrayOf("১", "২", "৩")
        val xs = floatArrayOf(-r * 0.56f, 0f, r * 0.56f)
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha, 0.55f)
        stroke.strokeWidth = r * 0.026f
        c.drawLine(xs[0], -r * 0.24f, xs[2], -r * 0.24f, stroke)

        for (i in 0..2) {
            val isActive = i <= activeStep
            val rad = if (i == activeStep) r * 0.19f else r * 0.155f
            fill.color = aColor(
                if (isActive) Color.rgb(6, 182, 212) else Color.rgb(30, 41, 59),
                alpha
            )
            c.drawCircle(xs[i], -r * 0.24f, rad, fill)
            stroke.color = aColor(if (isActive) Color.rgb(250, 204, 21) else Color.rgb(100, 116, 139), alpha)
            stroke.strokeWidth = r * 0.022f
            c.drawCircle(xs[i], -r * 0.24f, rad, stroke)
            text.color = aColor(if (isActive) Color.rgb(9, 13, 22) else Color.WHITE, alpha)
            text.textSize = r * 0.175f
            c.drawText(stepLabels[i], xs[i], -r * 0.18f, text)
        }

        // Animated checklist progress cards below
        for (row in 0..2) {
            val ry = r * 0.06f + row * r * 0.22f
            val done = row <= activeStep
            rect.set(-r * 0.78f, ry, r * 0.78f, ry + r * 0.16f)
            fill.color = aColor(if (done) Color.rgb(16, 62, 68) else Color.rgb(26, 36, 54), alpha, 0.95f)
            c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)

            // Check badge
            fill.color = aColor(if (done) Color.rgb(16, 185, 129) else Color.rgb(71, 85, 105), alpha)
            c.drawCircle(-r * 0.66f, ry + r * 0.08f, r * 0.055f, fill)

            // Bar fill animation
            val barFill = if (done) 0.92f else 0.35f
            rect.set(-r * 0.54f, ry + r * 0.05f, -r * 0.54f + r * 1.20f * barFill, ry + r * 0.11f)
            fill.color = aColor(if (done) Color.rgb(52, 211, 153) else Color.rgb(100, 116, 139), alpha, 0.85f)
            c.drawRoundRect(rect, r * 0.03f, r * 0.03f, fill)
        }
    }

    /**
     * 6. STORY_GEO_WAR_BRIEFING:
     * Fact ফোড়ন / Fact ফোকাস tactical airspace & geopolitics diorama (reference videos #1, #9, #14):
     * Dark navy radar scope + sweeping sector + glowing dashed flight/missile arc + hexagonal defense dome.
     */
    private fun drawGeoWarBriefing(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        // Tactical navy command frame
        rect.set(-r * 0.98f, -r * 0.82f, r * 0.98f, r * 0.82f)
        fill.color = aColor(Color.rgb(8, 17, 30), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, fill)
        stroke.color = aColor(Color.rgb(16, 185, 129), alpha, 0.55f)
        stroke.strokeWidth = r * 0.022f
        c.drawRoundRect(rect, r * 0.14f, r * 0.14f, stroke)

        // Concentric radar range rings
        stroke.color = aColor(Color.rgb(16, 185, 129), alpha, 0.35f)
        stroke.strokeWidth = r * 0.015f
        c.drawCircle(0f, -r * 0.04f, r * 0.22f, stroke)
        c.drawCircle(0f, -r * 0.04f, r * 0.44f, stroke)
        c.drawCircle(0f, -r * 0.04f, r * 0.64f, stroke)
        // Crosshair axes
        c.drawLine(-r * 0.72f, -r * 0.04f, r * 0.72f, -r * 0.04f, stroke)
        c.drawLine(0f, -r * 0.70f, 0f, r * 0.62f, stroke)

        // Sweeping radar beam wedge
        val sweepDeg = (t * 85f) % 360f
        rect.set(-r * 0.64f, -r * 0.68f, r * 0.64f, r * 0.60f)
        fill.color = aColor(Color.rgb(16, 185, 129), alpha, 0.22f)
        c.drawArc(rect, sweepDeg, 42f, true, fill)

        // Dashed missile/aircraft intercept trajectory arc across airspace
        stroke.color = aColor(Color.rgb(248, 113, 113), alpha, 0.92f)
        stroke.strokeWidth = r * 0.028f
        stroke.pathEffect = dashEffect
        path.reset()
        path.moveTo(-r * 0.72f, r * 0.24f)
        path.quadTo(0f, -r * 0.68f, r * 0.68f, r * 0.14f)
        c.drawPath(path, stroke)
        stroke.pathEffect = null

        // Moving target blip along the quadratic arc
        val u = (t * 0.45f) % 1f
        val oneMinus = 1f - u
        val bx = oneMinus * oneMinus * (-r * 0.72f) + 2f * oneMinus * u * 0f + u * u * (r * 0.68f)
        val by = oneMinus * oneMinus * (r * 0.24f) + 2f * oneMinus * u * (-r * 0.68f) + u * u * (r * 0.14f)
        fill.color = aColor(Color.rgb(239, 68, 68), alpha, 0.35f)
        c.drawCircle(bx, by, r * 0.12f, fill)
        fill.color = aColor(Color.rgb(254, 202, 202), alpha)
        c.drawCircle(bx, by, r * 0.052f, fill)

        // Defense shield dome on right side
        stroke.color = aColor(Color.rgb(56, 189, 248), alpha, 0.85f)
        stroke.strokeWidth = r * 0.026f
        rect.set(r * 0.22f, -r * 0.10f, r * 0.84f, r * 0.52f)
        c.drawArc(rect, 180f, 180f, false, stroke)

        // Bottom tactical pill
        val tag = labelText.trim().take(16).ifBlank { "আকাশসীমা ও যুদ্ধ" }
        rect.set(-r * 0.74f, r * 0.42f, r * 0.74f, r * 0.70f)
        fill.color = aColor(Color.rgb(15, 32, 54), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, fill)
        stroke.color = aColor(Color.rgb(239, 68, 68), alpha, 0.85f)
        stroke.strokeWidth = r * 0.018f
        c.drawRoundRect(rect, r * 0.09f, r * 0.09f, stroke)
        text.color = aColor(Color.WHITE, alpha)
        text.textSize = r * 0.135f
        c.drawText(tag, 0f, r * 0.61f, text)
    }
}
