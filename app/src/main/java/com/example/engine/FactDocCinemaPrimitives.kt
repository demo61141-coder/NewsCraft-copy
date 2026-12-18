package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Shared zero-allocation Canvas drawing primitives for Fact-Doc Cinema mode:
 * - Obsidian radial atmosphere, starfield, subtle grid
 * - 4 HUD corner viewfinder brackets + top-left mint chapter bar (`— 01 শিরোনাম`)
 * - Crisp bordered dark pill labels (`drawFactPill`)
 * - Stylized Bangladesh neon outline + topographic dark satellite relief
 * - Clean minimalist vector silhouettes (person, fighter jet, flag, magnifier, SAM truck)
 */
internal object FactDocCinemaPrimitives {

    // Signature Fact-Doc color palette
    const val MINT_NEON = 0xFF2EF2A7.toInt()
    const val MINT_SOFT = 0xFF10B981.toInt()
    const val CYAN_NEON = 0xFF38BDF8.toInt()
    const val AMBER_GOLD = 0xFFFBBF24.toInt()
    const val CRIMSON_ALERT = 0xFFEF4444.toInt()
    const val CRIMSON_DEEP = 0xFF991B1B.toInt()
    const val OBSIDIAN_BG = 0xFF050A14.toInt()
    const val PILL_DARK = 0xE60B1525.toInt()
    const val TEXT_WHITE = 0xFFF1F5F9.toInt()
    const val TEXT_MUTED = 0xFF94A3B8.toInt()

    val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    val rectF = RectF()
    val path = Path()
    val auxPath = Path()

    fun easeOutCubic(t: Float): Float {
        val c = t.coerceIn(0f, 1f)
        val inv = 1f - c
        return 1f - inv * inv * inv
    }

    fun easeOutBack(t: Float): Float {
        val c = t.coerceIn(0f, 1f)
        val c1 = 1.70158f
        val c3 = c1 + 1f
        val m = c - 1f
        return 1f + c3 * m * m * m + c1 * m * m
    }

    fun argbMul(color: Int, alpha01: Float, masterAlpha: Int): Int {
        val baseA = Color.alpha(color)
        val a = (baseA * alpha01.coerceIn(0f, 1f) * (masterAlpha / 255f)).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }

    /**
     * Draws the signature obsidian dark cinema stage with subtle radial center vignette,
     * faint stars/particles, optional technical grid, 4 corner viewfinder brackets,
     * and the minimal top-left chapter bar (`— 01 অরক্ষিত আকাশ`).
     */
    fun drawFactDocFrameChrome(
        canvas: Canvas,
        w: Int,
        h: Int,
        spec: ParsedFactDocSpec,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface,
        glowColor: Int = Color.rgb(14, 42, 74),
        showBlueprintGrid: Boolean = false,
        showStars: Boolean = true
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()

        // 1. Deep obsidian backdrop + subtle atmospheric radial spotlight
        fillPaint.shader = RadialGradient(
            wf * 0.50f,
            hf * 0.44f,
            maxOf(wf, hf) * 0.68f,
            intArrayOf(
                Color.argb(alpha, Color.red(glowColor), Color.green(glowColor), Color.blue(glowColor)),
                Color.argb(alpha, 5, 10, 20),
                Color.argb(alpha, 2, 5, 11)
            ),
            floatArrayOf(0f, 0.58f, 1f),
            Shader.TileMode.CLAMP
        )
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // 2. Optional subtle technical blueprint grid
        if (showBlueprintGrid) {
            val step = (minOf(wf, hf) * 0.095f).coerceAtLeast(36f)
            strokePaint.color = Color.argb((alpha * 0.12f).toInt(), 56, 189, 248)
            strokePaint.strokeWidth = 1f
            strokePaint.pathEffect = null
            var gx = step
            while (gx < wf) {
                canvas.drawLine(gx, 0f, gx, hf, strokePaint)
                gx += step
            }
            var gy = step
            while (gy < hf) {
                canvas.drawLine(0f, gy, wf, gy, strokePaint)
                gy += step
            }
        }

        // 3. Faint drifting night stars
        if (showStars) {
            val tSec = localMs / 1000f
            for (i in 0 until 26) {
                val sx = ((i * 73 + 19) % 97) / 97f * wf
                val sy = ((i * 41 + 11) % 79) / 79f * hf * 0.78f
                val twinkle = 0.25f + 0.55f * (0.5f + 0.5f * sin(tSec * (1.2f + (i % 4) * 0.45f) + i))
                fillPaint.color = Color.argb((alpha * 0.35f * twinkle).toInt(), 203, 213, 225)
                val r = if (i % 5 == 0) 2.2f else 1.25f
                canvas.drawCircle(sx, sy, r, fillPaint)
            }
        }

        // 4. Four signature subtle HUD viewfinder brackets framing the stage
        val marginX = wf * 0.048f
        val topY = hf * 0.055f
        val botY = hf * 0.755f
        val arm = minOf(wf, hf) * 0.036f
        strokePaint.color = Color.argb((alpha * 0.32f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = (minOf(wf, hf) * 0.0032f).coerceAtLeast(1.8f)
        strokePaint.pathEffect = null
        // Top-left
        canvas.drawLine(marginX, topY, marginX + arm, topY, strokePaint)
        canvas.drawLine(marginX, topY, marginX, topY + arm, strokePaint)
        // Top-right
        canvas.drawLine(wf - marginX, topY, wf - marginX - arm, topY, strokePaint)
        canvas.drawLine(wf - marginX, topY, wf - marginX, topY + arm, strokePaint)
        // Bottom-left
        canvas.drawLine(marginX, botY, marginX + arm, botY, strokePaint)
        canvas.drawLine(marginX, botY, marginX, botY - arm, strokePaint)
        // Bottom-right
        canvas.drawLine(wf - marginX, botY, wf - marginX - arm, botY, strokePaint)
        canvas.drawLine(wf - marginX, botY, wf - marginX, botY - arm, strokePaint)

        // 5. Top-left minimal Fact-Doc chapter indicator (`— 01 অরক্ষিত আকাশ`)
        val headerY = hf * 0.088f
        val dashLeft = wf * 0.072f
        val dashLen = wf * 0.036f
        strokePaint.color = argbMul(MINT_NEON, 0.95f, alpha)
        strokePaint.strokeWidth = (minOf(wf, hf) * 0.0042f).coerceAtLeast(2.4f)
        canvas.drawLine(dashLeft, headerY - 4f, dashLeft + dashLen, headerY - 4f, strokePaint)

        textPaint.typeface = monoFace
        textPaint.textAlign = Paint.Align.LEFT
        textPaint.textSize = (minOf(wf, hf) * 0.025f).coerceIn(13f, 26f)
        textPaint.color = argbMul(MINT_NEON, 0.96f, alpha)
        val numX = dashLeft + dashLen + 8f
        canvas.drawText(spec.chapterNo, numX, headerY, textPaint)

        val numW = textPaint.measureText(spec.chapterNo)
        textPaint.typeface = bengaliFace
        textPaint.color = Color.argb((alpha * 0.88f).toInt(), 226, 232, 240)
        canvas.drawText(spec.chapterTitle.take(22), numX + numW + 8f, headerY, textPaint)

        if (spec.coordTag.isNotBlank()) {
            textPaint.typeface = monoFace
            textPaint.textSize = (minOf(wf, hf) * 0.017f).coerceIn(9.5f, 17f)
            textPaint.color = Color.argb((alpha * 0.56f).toInt(), 148, 163, 184)
            canvas.drawText("• ${spec.coordTag.take(30)}", dashLeft, headerY + textPaint.textSize * 1.42f, textPaint)
        }
        textPaint.textAlign = Paint.Align.CENTER
    }

    /**
     * Draws the signature dark semi-transparent Fact-Doc callout pill with crisp colored outline.
     */
    fun drawFactPill(
        canvas: Canvas,
        text: String,
        cx: Float,
        cy: Float,
        textSize: Float,
        borderColor: Int,
        alpha: Int,
        bengaliFace: Typeface,
        fillColor: Int = PILL_DARK,
        textColor: Int = TEXT_WHITE,
        scale: Float = 1f,
        maxWidth: Float = 0f
    ) {
        if (text.isBlank()) return
        canvas.save()
        canvas.scale(scale, scale, cx, cy)
        textPaint.typeface = bengaliFace
        textPaint.textAlign = Paint.Align.CENTER
        textPaint.textSize = textSize
        var label = text.trim()
        if (maxWidth > 0f && textPaint.measureText(label) > maxWidth) {
            while (label.length > 4 && textPaint.measureText("$label…") > maxWidth) {
                label = label.dropLast(1)
            }
            label = "$label…"
        }
        val tw = textPaint.measureText(label)
        val padX = textSize * 0.85f
        val padY = textSize * 0.52f
        val halfW = tw / 2f + padX
        val halfH = textSize * 0.56f + padY * 0.72f
        rectF.set(cx - halfW, cy - halfH, cx + halfW, cy + halfH)

        // Subtle outer glow halo
        fillPaint.color = argbMul(borderColor, 0.14f, alpha)
        canvas.drawRoundRect(
            rectF.left - 3f, rectF.top - 3f, rectF.right + 3f, rectF.bottom + 3f,
            halfH * 0.58f, halfH * 0.58f, fillPaint
        )

        fillPaint.color = argbMul(fillColor, 0.94f, alpha)
        canvas.drawRoundRect(rectF, halfH * 0.52f, halfH * 0.52f, fillPaint)

        strokePaint.color = argbMul(borderColor, 0.85f, alpha)
        strokePaint.strokeWidth = (textSize * 0.085f).coerceIn(1.5f, 3.2f)
        strokePaint.pathEffect = null
        canvas.drawRoundRect(rectF, halfH * 0.52f, halfH * 0.52f, strokePaint)

        textPaint.color = argbMul(textColor, 0.98f, alpha)
        canvas.drawText(label, cx, cy + textSize * 0.34f, textPaint)
        canvas.restore()
    }

    /**
     * Stylized dark topographic satellite map relief (landmass olive-brown, Bay of Bengal dark abyss,
     * Himalayan snow ridge along top, subtle river veins).
     */
    fun drawDarkSatelliteRelief(
        canvas: Canvas,
        wf: Float,
        hf: Float,
        alpha: Int,
        zoom: Float = 1f,
        panX: Float = 0f,
        panY: Float = 0f
    ) {
        canvas.save()
        canvas.translate(panX, panY)
        canvas.scale(zoom, zoom, wf * 0.5f, hf * 0.45f)

        // Deep Bay of Bengal water base
        fillPaint.shader = LinearGradient(
            0f, 0f, 0f, hf,
            intArrayOf(
                Color.argb(alpha, 16, 26, 18),
                Color.argb(alpha, 14, 24, 15),
                Color.argb(alpha, 5, 11, 14),
                Color.argb(alpha, 3, 6, 10)
            ),
            floatArrayOf(0f, 0.48f, 0.72f, 1f),
            Shader.TileMode.CLAMP
        )
        canvas.drawRect(-wf * 0.2f, -hf * 0.2f, wf * 1.2f, hf * 1.2f, fillPaint)
        fillPaint.shader = null

        // Warm-olive South Asia landmass relief polygon (upper + west + east around Bay of Bengal)
        path.reset()
        path.moveTo(-wf * 0.1f, -hf * 0.05f)
        path.lineTo(wf * 1.1f, -hf * 0.05f)
        path.lineTo(wf * 1.1f, hf * 0.74f)
        path.lineTo(wf * 0.88f, hf * 0.68f)
        path.lineTo(wf * 0.72f, hf * 0.56f)
        path.lineTo(wf * 0.58f, hf * 0.53f)
        path.lineTo(wf * 0.42f, hf * 0.55f)
        path.lineTo(wf * 0.24f, hf * 0.63f)
        path.lineTo(wf * 0.08f, hf * 0.76f)
        path.lineTo(-wf * 0.1f, hf * 0.76f)
        path.close()
        fillPaint.shader = LinearGradient(
            0f, 0f, wf, hf * 0.70f,
            intArrayOf(
                Color.argb(alpha, 44, 50, 29),
                Color.argb(alpha, 28, 46, 26),
                Color.argb(alpha, 34, 42, 24)
            ),
            null,
            Shader.TileMode.CLAMP
        )
        canvas.drawPath(path, fillPaint)
        fillPaint.shader = null

        // Subtle Himalayan mountain snow-ridge contour across upper north
        strokePaint.color = Color.argb((alpha * 0.34f).toInt(), 214, 211, 198)
        strokePaint.strokeWidth = wf * 0.012f
        strokePaint.pathEffect = null
        path.reset()
        path.moveTo(-wf * 0.05f, hf * 0.19f)
        path.quadTo(wf * 0.28f, hf * 0.27f, wf * 0.55f, hf * 0.21f)
        path.quadTo(wf * 0.80f, hf * 0.16f, wf * 1.05f, hf * 0.25f)
        canvas.drawPath(path, strokePaint)

        // Subtle neighboring dashed international borders (white-cyan faint)
        strokePaint.color = Color.argb((alpha * 0.34f).toInt(), 186, 230, 253)
        strokePaint.strokeWidth = 1.6f
        strokePaint.pathEffect = DashPathEffect(floatArrayOf(8f, 6f), 0f)
        canvas.drawLine(wf * 0.05f, hf * 0.24f, wf * 0.35f, hf * 0.34f, strokePaint)
        canvas.drawLine(wf * 0.68f, hf * 0.32f, wf * 0.94f, hf * 0.28f, strokePaint)
        canvas.drawLine(wf * 0.74f, hf * 0.44f, wf * 0.84f, hf * 0.72f, strokePaint)
        strokePaint.pathEffect = null

        // River veins (Padma / Jamuna / Meghna)
        strokePaint.color = Color.argb((alpha * 0.36f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = 2.0f
        path.reset()
        path.moveTo(wf * 0.22f, hf * 0.34f)
        path.quadTo(wf * 0.45f, hf * 0.42f, wf * 0.52f, hf * 0.54f)
        canvas.drawPath(path, strokePaint)
        path.reset()
        path.moveTo(wf * 0.50f, hf * 0.26f)
        path.quadTo(wf * 0.49f, hf * 0.40f, wf * 0.52f, hf * 0.54f)
        canvas.drawPath(path, strokePaint)

        canvas.restore()
    }

    /**
     * Builds a recognizable stylized Bangladesh map silhouette Path centered around (cx, cy)
     * with scale size `s` (roughly height of the map).
     */
    fun buildBangladeshMapPath(out: Path, cx: Float, cy: Float, s: Float) {
        out.reset()
        val pts = floatArrayOf(
            -0.28f, -0.48f, // Panchagarh NW tip
            -0.16f, -0.45f,
            -0.06f, -0.34f, // Kurigram
            0.12f, -0.31f,  // Mymensingh
            0.34f, -0.33f,  // Sylhet NE
            0.40f, -0.22f,
            0.26f, -0.10f,  // Brahmanbaria indent
            0.23f, 0.04f,   // Cumilla
            0.34f, 0.06f,   // Khagrachhari / Rangamati
            0.44f, 0.18f,   // Bandarban
            0.40f, 0.38f,   // Teknaf SE tail
            0.33f, 0.46f,
            0.26f, 0.30f,   // Chattogram coast
            0.18f, 0.16f,   // Noakhali / Feni
            0.09f, 0.28f,   // Bhola delta
            0.00f, 0.34f,   // Barishal coast
            -0.16f, 0.36f,  // Sundarbans SW
            -0.28f, 0.32f,  // Satkhira
            -0.26f, 0.12f,  // Jashore
            -0.34f, -0.02f, // Kushtia / Meherpur
            -0.40f, -0.14f, // Rajshahi / Chapai
            -0.30f, -0.26f, // Dinajpur
            -0.34f, -0.40f
        )
        out.moveTo(cx + pts[0] * s, cy + pts[1] * s)
        var i = 2
        while (i < pts.size) {
            out.lineTo(cx + pts[i] * s, cy + pts[i + 1] * s)
            i += 2
        }
        out.close()
    }

    /**
     * Draws Bangladesh map with double neon emerald glow (outer halo + sharp inner border)
     * plus optional translucent fill.
     */
    fun drawGlowingBangladeshMap(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        size: Float,
        alpha: Int,
        borderColor: Int = MINT_NEON,
        fillAlpha: Float = 0.16f,
        strokeScale: Float = 1f
    ) {
        buildBangladeshMapPath(path, cx, cy, size)
        if (fillAlpha > 0f) {
            fillPaint.color = argbMul(borderColor, fillAlpha, alpha)
            canvas.drawPath(path, fillPaint)
        }
        // Soft outer neon glow
        strokePaint.color = argbMul(borderColor, 0.28f, alpha)
        strokePaint.strokeWidth = (size * 0.026f * strokeScale).coerceAtLeast(5.5f)
        strokePaint.pathEffect = null
        canvas.drawPath(path, strokePaint)
        // Sharp inner bright outline
        strokePaint.color = argbMul(borderColor, 0.96f, alpha)
        strokePaint.strokeWidth = (size * 0.0095f * strokeScale).coerceAtLeast(2.2f)
        canvas.drawPath(path, strokePaint)
    }

    /**
     * Clean minimalist Fact-Doc flat vector person silhouette (round peach head, colored shirt, dark trousers).
     */
    fun drawMinimalCharacter(
        canvas: Canvas,
        cx: Float,
        footY: Float,
        height: Float,
        shirtColor: Int,
        alpha: Int,
        facingRight: Boolean = true,
        holdingBook: Boolean = false,
        holdingRifle: Boolean = false,
        isMaskedMilitant: Boolean = false,
        headTiltDeg: Float = 0f
    ) {
        val u = height / 100f
        canvas.save()
        canvas.translate(cx, footY)

        // Legs
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        rectF.set(-10f * u, -34f * u, -2f * u, 0f)
        canvas.drawRoundRect(rectF, 3f * u, 3f * u, fillPaint)
        rectF.set(2f * u, -34f * u, 10f * u, 0f)
        canvas.drawRoundRect(rectF, 3f * u, 3f * u, fillPaint)

        // Torso
        fillPaint.color = argbMul(shirtColor, 1f, alpha)
        rectF.set(-15f * u, -70f * u, 15f * u, -32f * u)
        canvas.drawRoundRect(rectF, 8f * u, 8f * u, fillPaint)

        // Arms
        strokePaint.color = argbMul(shirtColor, 0.92f, alpha)
        strokePaint.strokeWidth = 6.5f * u
        strokePaint.pathEffect = null
        canvas.drawLine(-14f * u, -63f * u, -21f * u, -40f * u, strokePaint)
        canvas.drawLine(14f * u, -63f * u, if (holdingRifle) 26f * u else 21f * u, if (holdingRifle) -54f * u else -40f * u, strokePaint)

        // Optional book
        if (holdingBook) {
            fillPaint.color = Color.argb(alpha, 248, 250, 252)
            rectF.set(-28f * u, -52f * u, -10f * u, -36f * u)
            canvas.drawRoundRect(rectF, 2f * u, 2f * u, fillPaint)
            strokePaint.color = Color.argb(alpha, 239, 68, 68)
            strokePaint.strokeWidth = 2.5f * u
            canvas.drawRect(rectF, strokePaint)
        }

        // Optional rifle
        if (holdingRifle) {
            val dir = if (facingRight) 1f else -1f
            strokePaint.color = Color.argb(alpha, 15, 23, 42)
            strokePaint.strokeWidth = 4.2f * u
            canvas.drawLine(4f * u * dir, -54f * u, 42f * u * dir, -54f * u, strokePaint)
            strokePaint.strokeWidth = 2.4f * u
            canvas.drawLine(24f * u * dir, -54f * u, 22f * u * dir, -44f * u, strokePaint)
        }

        // Head
        canvas.save()
        canvas.rotate(headTiltDeg, 0f, -84f * u)
        fillPaint.color = if (isMaskedMilitant) Color.argb(alpha, 24, 24, 27) else Color.argb(alpha, 246, 200, 160)
        canvas.drawCircle(0f, -84f * u, 13.5f * u, fillPaint)
        // Hair cap or militant balaclava visor
        if (isMaskedMilitant) {
            fillPaint.color = Color.argb(alpha, 239, 68, 68)
            rectF.set(-8f * u, -88f * u, 8f * u, -82f * u)
            canvas.drawRoundRect(rectF, 2f * u, 2f * u, fillPaint)
        } else {
            fillPaint.color = Color.argb(alpha, 15, 23, 42)
            rectF.set(-14f * u, -98f * u, 14f * u, -85f * u)
            canvas.drawArc(rectF, 180f, 180f, true, fillPaint)
            // Eyes
            canvas.drawCircle(-4.5f * u, -84f * u, 1.8f * u, fillPaint)
            canvas.drawCircle(4.5f * u, -84f * u, 1.8f * u, fillPaint)
        }
        canvas.restore()
        canvas.restore()
    }

    /**
     * Sleek side-profile modern fighter jet vector (used in Runway Spotlight, X-ray Engine,
     * Blueprint Dashed Outline, Flying Afterburner, and Dual-Jet Compare).
     */
    fun drawFighterJetProfile(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        length: Float,
        alpha: Int,
        facingRight: Boolean = true,
        blueprintDashed: Boolean = false,
        showRustPatches: Boolean = false,
        afterburnerPulse: Float = 0f
    ) {
        val s = length / 240f
        canvas.save()
        canvas.translate(cx, cy)
        if (!facingRight) canvas.scale(-1f, 1f)

        // Optional glowing afterburner flame
        if (afterburnerPulse > 0.05f && !blueprintDashed) {
            val flameLen = (34f + 22f * afterburnerPulse) * s
            fillPaint.shader = LinearGradient(
                -115f * s, 0f, -115f * s - flameLen, 0f,
                intArrayOf(
                    Color.argb(alpha, 255, 245, 180),
                    Color.argb(alpha, 249, 115, 22),
                    Color.argb(0, 239, 68, 68)
                ),
                null,
                Shader.TileMode.CLAMP
            )
            path.reset()
            path.moveTo(-114f * s, -7f * s)
            path.lineTo(-114f * s - flameLen, 0f)
            path.lineTo(-114f * s, 7f * s)
            path.close()
            canvas.drawPath(path, fillPaint)
            fillPaint.shader = null
        }

        // Main fuselage + swept vertical tailfin
        path.reset()
        path.moveTo(120f * s, 2f * s)    // nose tip
        path.lineTo(70f * s, -8f * s)
        path.lineTo(42f * s, -12f * s)   // canopy front
        path.lineTo(-42f * s, -11f * s)
        path.lineTo(-76f * s, -54f * s)  // tall tailfin tip
        path.lineTo(-96f * s, -54f * s)
        path.lineTo(-104f * s, -10f * s)
        path.lineTo(-116f * s, -8f * s)  // exhaust nozzle top
        path.lineTo(-116f * s, 9f * s)   // exhaust nozzle bottom
        path.lineTo(-72f * s, 11f * s)
        path.lineTo(68f * s, 10f * s)
        path.close()

        if (blueprintDashed) {
            strokePaint.color = argbMul(CYAN_NEON, 0.92f, alpha)
            strokePaint.strokeWidth = (2.4f * s).coerceAtLeast(1.8f)
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(10f * s, 6f * s), 0f)
            canvas.drawPath(path, strokePaint)
            strokePaint.pathEffect = null
        } else {
            fillPaint.color = Color.argb(alpha, 134, 146, 160)
            canvas.drawPath(path, fillPaint)
            strokePaint.color = Color.argb(alpha, 15, 23, 42)
            strokePaint.strokeWidth = (2.2f * s).coerceAtLeast(1.6f)
            strokePaint.pathEffect = null
            canvas.drawPath(path, strokePaint)

            // Underbelly intake & wing ridge
            fillPaint.color = Color.argb(alpha, 94, 106, 120)
            rectF.set(-48f * s, 2f * s, 46f * s, 12f * s)
            canvas.drawRoundRect(rectF, 3f * s, 3f * s, fillPaint)

            // Cockpit glass canopy
            fillPaint.color = Color.argb(alpha, 56, 189, 248)
            path.reset()
            path.moveTo(32f * s, -11f * s)
            path.quadTo(52f * s, -26f * s, 72f * s, -8f * s)
            path.close()
            canvas.drawPath(path, fillPaint)

            // Optional rust / aging spots for old MiG-29
            if (showRustPatches) {
                fillPaint.color = Color.argb((alpha * 0.72f).toInt(), 180, 83, 9)
                canvas.drawOval(-35f * s, -6f * s, -15f * s, 4f * s, fillPaint)
                canvas.drawOval(14f * s, -4f * s, 32f * s, 5f * s, fillPaint)
                canvas.drawOval(-86f * s, -36f * s, -74f * s, -22f * s, fillPaint)
            }
        }
        canvas.restore()
    }

    /**
     * Waving Bangladesh flag on a sleek pole.
     */
    fun drawWavingBangladeshFlag(
        canvas: Canvas,
        poleX: Float,
        poleBottomY: Float,
        poleHeight: Float,
        localMs: Long,
        alpha: Int
    ) {
        val topY = poleBottomY - poleHeight
        strokePaint.color = Color.argb(alpha, 148, 163, 184)
        strokePaint.strokeWidth = (poleHeight * 0.032f).coerceAtLeast(2.4f)
        strokePaint.pathEffect = null
        canvas.drawLine(poleX, poleBottomY, poleX, topY, strokePaint)

        val flagW = poleHeight * 0.62f
        val flagH = flagW * 0.60f
        val wave = sin(localMs / 240f) * flagH * 0.10f

        path.reset()
        path.moveTo(poleX, topY + 2f)
        path.quadTo(poleX + flagW * 0.5f, topY - wave, poleX + flagW, topY + wave * 0.6f)
        path.lineTo(poleX + flagW, topY + flagH + wave * 0.6f)
        path.quadTo(poleX + flagW * 0.5f, topY + flagH - wave, poleX, topY + flagH + 2f)
        path.close()

        fillPaint.color = Color.argb(alpha, 0, 106, 78)
        canvas.drawPath(path, fillPaint)

        // Crimson sun disc slightly offset toward hoist
        fillPaint.color = Color.argb(alpha, 244, 42, 65)
        canvas.drawCircle(poleX + flagW * 0.45f, topY + flagH * 0.50f, flagH * 0.27f, fillPaint)
    }

    /**
     * Animated neon magnifying glass icon.
     */
    fun drawMagnifyingGlass(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        ringColor: Int,
        alpha: Int
    ) {
        fillPaint.color = argbMul(ringColor, 0.14f, alpha)
        canvas.drawCircle(cx, cy, radius, fillPaint)
        strokePaint.color = argbMul(ringColor, 0.96f, alpha)
        strokePaint.strokeWidth = (radius * 0.15f).coerceAtLeast(3f)
        strokePaint.pathEffect = null
        canvas.drawCircle(cx, cy, radius, strokePaint)
        val angle = (PI * 0.28).toFloat()
        val sx = cx + cos(angle) * radius
        val sy = cy + sin(angle) * radius
        val ex = cx + cos(angle) * (radius * 1.92f)
        val ey = cy + sin(angle) * (radius * 1.92f)
        strokePaint.strokeWidth = (radius * 0.22f).coerceAtLeast(4.5f)
        canvas.drawLine(sx, sy, ex, ey, strokePaint)
    }

    /**
     * Crisp animated Red X (for negated items) or Mint Checkmark.
     */
    fun drawStatusCrossOrCheck(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        size: Float,
        isCross: Boolean,
        revealT: Float,
        alpha: Int
    ) {
        val t = easeOutBack(revealT)
        if (t <= 0.02f) return
        canvas.save()
        canvas.scale(t, t, cx, cy)
        strokePaint.strokeWidth = (size * 0.22f).coerceAtLeast(3.5f)
        strokePaint.pathEffect = null
        if (isCross) {
            strokePaint.color = argbMul(CRIMSON_ALERT, 0.98f, alpha)
            canvas.drawLine(cx - size * 0.5f, cy - size * 0.5f, cx + size * 0.5f, cy + size * 0.5f, strokePaint)
            canvas.drawLine(cx + size * 0.5f, cy - size * 0.5f, cx - size * 0.5f, cy + size * 0.5f, strokePaint)
        } else {
            strokePaint.color = argbMul(MINT_NEON, 0.98f, alpha)
            canvas.drawLine(cx - size * 0.50f, cy + size * 0.05f, cx - size * 0.12f, cy + size * 0.44f, strokePaint)
            canvas.drawLine(cx - size * 0.12f, cy + size * 0.44f, cx + size * 0.56f, cy - size * 0.38f, strokePaint)
        }
        canvas.restore()
    }
}
