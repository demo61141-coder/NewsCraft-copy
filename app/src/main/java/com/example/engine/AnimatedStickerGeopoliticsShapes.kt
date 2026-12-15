package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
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
 * 12 Zero-Allocation Geopolitics, Airspace Defense, Diplomatic & Newsroom Motion Graphics Shapes
 * crafted directly from animated Bangladesh airspace/border explainer & kinetic newsreel references.
 */
object AnimatedStickerGeopoliticsShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val dashEffect = DashPathEffect(floatArrayOf(10f, 8f), 0f)
    private val path = Path()
    private val rectF = RectF()

    fun drawGeopolitics(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        when (kind) {
            AnimatedStickerKind.DRONE_BORDER_FLEET -> drawDroneBorderFleet(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.BORDER_COUNTRY_MAP -> drawBorderCountryMap(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.DEFENSE_SWEEP_RADAR -> drawDefenseSweepRadar(c, r, t, alpha)
            AnimatedStickerKind.DAWN_TO_NOON_ARC -> drawDawnToNoonArc(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.THOUGHT_QUESTION_MAN -> drawThoughtQuestionMan(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.MAGNIFY_INSPECT -> drawMagnifyInspect(c, r, t, alpha)
            AnimatedStickerKind.INFO_STAMP_TABLE -> drawInfoStampTable(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.SECURITY_GAUGE_DOME -> drawSecurityGaugeDome(c, r, t, alpha)
            AnimatedStickerKind.PEACE_DIPLOMACY -> drawPeaceDiplomacy(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.URGENT_QUESTION_BANNER -> drawUrgentQuestionBanner(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.NEWS_CLIPPING_3D -> drawNewsClipping3D(c, r, t, alpha, labelText, typeface)
            AnimatedStickerKind.SPLIT_BORDER_FACEOFF -> drawSplitBorderFaceoff(c, r, t, alpha, labelText, typeface)
            else -> Unit
        }
    }

    private fun drawDroneBorderFleet(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Vertical glowing cyan dashed border fence + formation of 3 flying delta UAV drones + target lock corners
        strokePaint.pathEffect = dashEffect
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.055f
        c.drawLine(0f, -r * 0.85f, 0f, r * 0.85f, strokePaint)
        strokePaint.pathEffect = null

        val drift = ((t * 0.55f) % 1f)
        val fleetX = -r * 0.65f + drift * r * 1.15f
        val positions = arrayOf(
            -r * 0.42f to -r * 0.34f,
            r * 0.05f to 0f,
            -r * 0.36f to r * 0.34f
        )
        for (i in positions.indices) {
            val dx = (fleetX + positions[i].first * 0.45f).coerceIn(-r * 0.72f, r * 0.72f)
            val dy = positions[i].second + sin(t * 5f + i) * r * 0.04f
            val sc = if (i == 1) 1.0f else 0.78f
            c.save()
            c.translate(dx, dy)
            c.scale(sc, sc)
            // Drone delta wing silhouette + red nose beacon
            fillPaint.color = Color.argb(alpha, 226, 232, 240)
            path.reset()
            path.moveTo(r * 0.28f, 0f)
            path.lineTo(-r * 0.20f, -r * 0.22f)
            path.lineTo(-r * 0.10f, 0f)
            path.lineTo(-r * 0.20f, r * 0.22f)
            path.close()
            c.drawPath(path, fillPaint)
            fillPaint.color = Color.argb(alpha, 239, 68, 68)
            c.drawCircle(r * 0.22f, 0f, r * 0.055f, fillPaint)
            c.restore()
        }

        // Red "UAV" top badge
        rectF.set(r * 0.22f, -r * 0.80f, r * 0.86f, -r * 0.50f)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.17f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        val badge = labelText.take(8).ifBlank { "DRONE" }
        c.drawText(badge, r * 0.54f, -r * 0.60f, textPaint)
    }

    private fun drawBorderCountryMap(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Stylized emerald/slate Bangladesh-inspired polygonal map silhouette with glowing border & blinking red pins
        path.reset()
        path.moveTo(-r * 0.34f, -r * 0.78f)
        path.lineTo(r * 0.14f, -r * 0.68f)
        path.lineTo(r * 0.42f, -r * 0.36f)
        path.lineTo(r * 0.32f, 0f)
        path.lineTo(r * 0.58f, r * 0.36f)
        path.lineTo(r * 0.42f, r * 0.78f)
        path.lineTo(r * 0.14f, r * 0.54f)
        path.lineTo(-r * 0.18f, r * 0.66f)
        path.lineTo(-r * 0.52f, r * 0.30f)
        path.lineTo(-r * 0.48f, -r * 0.18f)
        path.lineTo(-r * 0.60f, -r * 0.52f)
        path.close()

        fillPaint.color = Color.argb((alpha * 0.90f).toInt(), 16, 125, 88)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.05f
        c.drawPath(path, strokePaint)

        // Glowing western border threat line + pulsing red target pings
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.07f
        c.drawLine(-r * 0.58f, -r * 0.48f, -r * 0.46f, r * 0.24f, strokePaint)

        val pulse = 0.6f + 0.55f * abs(sin(t * 5.5f))
        val pings = arrayOf(-r * 0.44f to -r * 0.32f, -r * 0.40f to r * 0.12f, r * 0.34f to r * 0.42f)
        for (p in pings) {
            fillPaint.color = Color.argb((alpha * 0.36f).toInt(), 239, 68, 68)
            c.drawCircle(p.first, p.second, r * 0.17f * pulse, fillPaint)
            fillPaint.color = Color.argb(alpha, 248, 113, 113)
            c.drawCircle(p.first, p.second, r * 0.075f, fillPaint)
        }

        // Crisp map label banner at bottom
        rectF.set(-r * 0.68f, r * 0.62f, r * 0.68f, r * 0.90f)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.17f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText(labelText.take(14).ifBlank { "BORDER MAP" }, 0f, r * 0.81f, textPaint)
    }

    private fun drawDefenseSweepRadar(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Dark emerald tactical polar scope + rotating 360 radar beam + blinking red dots
        fillPaint.color = Color.argb((alpha * 0.95f).toInt(), 6, 30, 24)
        c.drawCircle(0f, 0f, r * 0.88f, fillPaint)

        strokePaint.color = Color.argb((alpha * 0.50f).toInt(), 16, 185, 129)
        strokePaint.strokeWidth = r * 0.03f
        c.drawCircle(0f, 0f, r * 0.86f, strokePaint)
        c.drawCircle(0f, 0f, r * 0.58f, strokePaint)
        c.drawCircle(0f, 0f, r * 0.30f, strokePaint)
        c.drawLine(-r * 0.86f, 0f, r * 0.86f, 0f, strokePaint)
        c.drawLine(0f, -r * 0.86f, 0f, r * 0.86f, strokePaint)

        val sweepAngle = (t * 140f) % 360f
        rectF.set(-r * 0.84f, -r * 0.84f, r * 0.84f, r * 0.84f)
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 34, 197, 94)
        c.drawArc(rectF, sweepAngle - 48f, 48f, true, fillPaint)

        val rad = Math.toRadians(sweepAngle.toDouble())
        strokePaint.color = Color.argb(alpha, 74, 222, 128)
        strokePaint.strokeWidth = r * 0.055f
        c.drawLine(0f, 0f, (cos(rad) * r * 0.84f).toFloat(), (sin(rad) * r * 0.84f).toFloat(), strokePaint)

        // Blinking bogeys
        val blipAlpha = (alpha * (0.45f + 0.55f * abs(sin(t * 6f)))).toInt()
        fillPaint.color = Color.argb(blipAlpha, 239, 68, 68)
        c.drawCircle(r * 0.38f, -r * 0.28f, r * 0.08f, fillPaint)
        c.drawCircle(-r * 0.44f, r * 0.30f, r * 0.07f, fillPaint)
    }

    private fun drawDawnToNoonArc(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Warm horizon line + dashed sunrise-to-noon arc + animated glowing sun moving across sky
        strokePaint.color = Color.argb((alpha * 0.70f).toInt(), 251, 146, 60)
        strokePaint.strokeWidth = r * 0.05f
        c.drawLine(-r * 0.88f, r * 0.36f, r * 0.88f, r * 0.36f, strokePaint)

        strokePaint.pathEffect = dashEffect
        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 253, 224, 71)
        strokePaint.strokeWidth = r * 0.045f
        rectF.set(-r * 0.74f, -r * 0.52f, r * 0.74f, r * 0.86f)
        c.drawArc(rectF, 185f, 170f, false, strokePaint)
        strokePaint.pathEffect = null

        val phase = 0.5f + 0.42f * sin(t * 1.4f - PI.toFloat() * 0.5f)
        val ang = Math.toRadians((190f + phase * 160f).toDouble())
        val sx = (cos(ang) * r * 0.74f).toFloat()
        val sy = r * 0.17f + (sin(ang) * r * 0.69f).toFloat()

        fillPaint.color = Color.argb((alpha * 0.30f).toInt(), 251, 191, 36)
        c.drawCircle(sx, sy, r * 0.25f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(sx, sy, r * 0.15f, fillPaint)

        // Dawn -> Noon badges
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.18f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(14).ifBlank { "DAWN -> NOON" }, 0f, r * 0.64f, textPaint)
    }

    private fun drawThoughtQuestionMan(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Stylized explainer silhouette on left + white floating thought cloud containing red "?" on right
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(-r * 0.46f, -r * 0.08f, r * 0.19f, fillPaint) // Head
        rectF.set(-r * 0.68f, r * 0.14f, -r * 0.24f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint) // Torso

        // Raised thinking arm
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.11f
        c.drawLine(-r * 0.30f, r * 0.26f, -r * 0.14f, -r * 0.02f, strokePaint)

        // Thought trail circles
        val bob = sin(t * 4f) * r * 0.04f
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(-r * 0.12f, -r * 0.22f + bob * 0.4f, r * 0.06f, fillPaint)
        c.drawCircle(r * 0.02f, -r * 0.34f + bob * 0.7f, r * 0.09f, fillPaint)

        // Main cloud thought bubble
        c.drawCircle(r * 0.32f, -r * 0.36f + bob, r * 0.34f, fillPaint)
        c.drawCircle(r * 0.56f, -r * 0.26f + bob, r * 0.24f, fillPaint)
        c.drawCircle(r * 0.12f, -r * 0.24f + bob, r * 0.24f, fillPaint)

        // Bold crimson "?" inside bubble
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.54f).coerceAtLeast(16f)
        textPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawText("?", r * 0.34f, -r * 0.18f + bob, textPaint)

        // Bottom query pill
        rectF.set(-r * 0.76f, r * 0.64f, r * 0.76f, r * 0.88f)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.11f, r * 0.11f, fillPaint)
        textPaint.textSize = (r * 0.16f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawText(labelText.take(15).ifBlank { "কেন?" }, 0f, r * 0.81f, textPaint)
    }

    private fun drawMagnifyInspect(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Document sheet + sweeping cyan magnifying lens + green verify highlight
        rectF.set(-r * 0.66f, -r * 0.72f, r * 0.56f, r * 0.72f)
        fillPaint.color = Color.argb((alpha * 0.94f).toInt(), 241, 245, 249)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)

        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        for (i in 0..3) {
            val ly = -r * 0.42f + i * r * 0.26f
            rectF.set(-r * 0.48f, ly, r * 0.38f, ly + r * 0.10f)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        }

        // Orbiting magnifying lens
        val lx = sin(t * 2.6f) * r * 0.24f
        val ly = cos(t * 2.0f) * r * 0.18f
        fillPaint.color = Color.argb((alpha * 0.30f).toInt(), 56, 189, 248)
        c.drawCircle(lx, ly, r * 0.38f, fillPaint)
        strokePaint.color = Color.argb(alpha, 14, 165, 233)
        strokePaint.strokeWidth = r * 0.09f
        c.drawCircle(lx, ly, r * 0.38f, strokePaint)
        c.drawLine(lx + r * 0.27f, ly + r * 0.27f, lx + r * 0.58f, ly + r * 0.58f, strokePaint)
    }

    private fun drawInfoStampTable(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Off-white official briefing report card with dark crimson header, gold seal, and bold angled stamp
        rectF.set(-r * 0.84f, -r * 0.74f, r * 0.84f, r * 0.74f)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)

        // Header strip
        rectF.set(-r * 0.84f, -r * 0.74f, r * 0.84f, -r * 0.40f)
        fillPaint.color = Color.argb(alpha, 30, 58, 138)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        c.drawRect(-r * 0.84f, -r * 0.55f, r * 0.84f, -r * 0.40f, fillPaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.18f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(15).ifBlank { "REPORT BRIEF" }, 0f, -r * 0.50f, textPaint)

        // Structured table lines + [?] indicator boxes
        fillPaint.color = Color.argb(alpha, 203, 213, 225)
        for (row in 0..2) {
            val ry = -r * 0.22f + row * r * 0.28f
            c.drawRect(-r * 0.68f, ry, r * 0.26f, ry + r * 0.11f, fillPaint)
            rectF.set(r * 0.36f, ry - r * 0.02f, r * 0.68f, ry + r * 0.14f)
            fillPaint.color = Color.argb(alpha, 254, 226, 226)
            c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
            fillPaint.color = Color.argb(alpha, 203, 213, 225)
        }

        // Circular gold seal at bottom-right
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(r * 0.54f, r * 0.52f, r * 0.14f, fillPaint)

        // Angled crimson stamp ("UNCONFIRMED")
        val stampScale = 0.96f + 0.05f * abs(sin(t * 5f))
        c.save()
        c.translate(-r * 0.06f, r * 0.14f)
        c.rotate(-14f)
        c.scale(stampScale, stampScale)
        rectF.set(-r * 0.62f, -r * 0.17f, r * 0.62f, r * 0.17f)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 255, 255, 255)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        strokePaint.color = Color.argb(alpha, 220, 38, 38)
        strokePaint.strokeWidth = r * 0.055f
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, strokePaint)
        textPaint.textSize = (r * 0.18f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 220, 38, 38)
        c.drawText("জানা যায়নি", 0f, r * 0.06f, textPaint)
        c.restore()
    }

    private fun drawSecurityGaugeDome(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Semi-circular Red -> Amber -> Emerald tactical gauge with moving needle + shield dome emblem
        rectF.set(-r * 0.80f, -r * 0.48f, r * 0.80f, r * 1.12f)
        strokePaint.strokeWidth = r * 0.18f

        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawArc(rectF, 180f, 55f, false, strokePaint)
        strokePaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawArc(rectF, 240f, 55f, false, strokePaint)
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawArc(rectF, 300f, 60f, false, strokePaint)

        // Needle oscillation
        val deg = 230f + 85f * (0.5f + 0.5f * sin(t * 2.5f))
        val rad = Math.toRadians(deg.toDouble())
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.07f
        c.drawLine(0f, r * 0.32f, (cos(rad) * r * 0.64f).toFloat(), r * 0.32f + (sin(rad) * r * 0.64f).toFloat(), strokePaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.32f, r * 0.11f, fillPaint)

        // Translucent green dome shield aura
        fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 16, 185, 129)
        rectF.set(-r * 0.88f, -r * 0.62f, r * 0.88f, r * 1.10f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
    }

    private fun drawPeaceDiplomacy(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val wingFlap = sin(t * 7.5f) * r * 0.12f
        // White peace dove silhouette carrying emerald olive branch
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        path.reset()
        path.moveTo(-r * 0.55f, r * 0.08f)
        path.quadTo(-r * 0.12f, -r * 0.55f - wingFlap, r * 0.18f, -r * 0.12f)
        path.quadTo(r * 0.44f, -r * 0.32f, r * 0.54f, -r * 0.14f)
        path.quadTo(r * 0.32f, r * 0.24f, -r * 0.28f, r * 0.26f)
        path.close()
        c.drawPath(path, fillPaint)

        // Olive leaf
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        strokePaint.strokeWidth = r * 0.055f
        c.drawLine(r * 0.50f, -r * 0.14f, r * 0.72f, -r * 0.28f, strokePaint)
        fillPaint.color = Color.argb(alpha, 34, 197, 94)
        c.drawCircle(r * 0.68f, -r * 0.26f, r * 0.06f, fillPaint)

        // Bottom peace pill
        rectF.set(-r * 0.72f, r * 0.48f, r * 0.72f, r * 0.80f)
        fillPaint.color = Color.argb(alpha, 6, 95, 70)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.18f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(14).ifBlank { "শান্তি ও কূটনীতি" }, 0f, r * 0.70f, textPaint)
    }

    private fun drawUrgentQuestionBanner(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val pulse = 0.96f + 0.05f * abs(sin(t * 7f))
        c.save()
        c.rotate(-6f)
        c.scale(pulse, pulse)

        // Deep crimson heavy ribbon banner with yellow outer warning border
        rectF.set(-r * 0.88f, -r * 0.34f, r * 0.88f, r * 0.34f)
        fillPaint.color = Color.argb(alpha, 190, 18, 60)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.24f).coerceAtLeast(10f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(15).ifBlank { "কোনো আপস নয়" }, 0f, r * 0.09f, textPaint)
        c.restore()
    }

    private fun drawNewsClipping3D(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        val tilt = sin(t * 2.2f) * 3.5f - 5f
        c.save()
        c.rotate(tilt)

        // Drop shadow + crisp off-white newspaper cutout
        rectF.set(-r * 0.78f, -r * 0.64f, r * 0.86f, r * 0.76f)
        fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 0, 0, 0)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        rectF.set(-r * 0.82f, -r * 0.70f, r * 0.82f, r * 0.70f)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        // Bold crimson masthead banner across newspaper cutout
        rectF.set(-r * 0.74f, -r * 0.62f, r * 0.74f, -r * 0.24f)
        fillPaint.color = Color.argb(alpha, 220, 38, 38)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)

        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.19f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(15).ifBlank { "পাহাড় অশান্ত কেন?" }, 0f, -r * 0.36f, textPaint)

        // Left photo cutout + right article text columns
        rectF.set(-r * 0.72f, -r * 0.14f, -r * 0.06f, r * 0.56f)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawRoundRect(rectF, r * 0.04f, r * 0.04f, fillPaint)
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        for (i in 0..4) {
            val ly = -r * 0.12f + i * r * 0.14f
            c.drawRect(r * 0.04f, ly, r * 0.72f, ly + r * 0.07f, fillPaint)
        }
        c.restore()
    }

    private fun drawSplitBorderFaceoff(
        c: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        // Left emerald side vs Right crimson/indigo side + glowing center VS spark
        rectF.set(-r * 0.86f, -r * 0.64f, -r * 0.04f, r * 0.64f)
        fillPaint.color = Color.argb(alpha, 6, 95, 70)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)

        rectF.set(r * 0.04f, -r * 0.64f, r * 0.86f, r * 0.64f)
        fillPaint.color = Color.argb(alpha, 153, 27, 27)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)

        // Left circular emblem & Right crescent emblem
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(-r * 0.45f, -r * 0.08f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(r * 0.45f, -r * 0.08f, r * 0.22f, fillPaint)

        val pulse = 0.92f + 0.10f * abs(sin(t * 6f))
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, -r * 0.04f, r * 0.24f * pulse, fillPaint)
        textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        textPaint.textSize = (r * 0.22f).coerceAtLeast(10f)
        textPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawText("VS", 0f, r * 0.04f, textPaint)

        // Footer label
        rectF.set(-r * 0.72f, r * 0.46f, r * 0.72f, r * 0.74f)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        textPaint.textSize = (r * 0.16f).coerceAtLeast(8f)
        textPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawText(labelText.take(15).ifBlank { "BORDER VS" }, 0f, r * 0.66f, textPaint)
    }
}
