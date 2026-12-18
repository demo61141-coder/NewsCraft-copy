package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * High-craft procedural Documentary A-Z Graphics & Animated Scene Backdrops Renderer (Part A: A-M + Editorial Materials + 12 Backdrops).
 * Draws editorial Vox / NatGeo / Cinema Documentary illustrations at infinite 1080p vector sharpness.
 */
object DocumentaryAtoZRenderer {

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
    private val path = Path()
    private val rect = RectF()

    val DOC_BACKDROP_THEMES: Set<String> = setOf(
        "BG_DOC_ARCHIVE_SEPIA",
        "BG_DOC_COSMOS_DEEP",
        "BG_DOC_OCEAN_SONAR",
        "BG_DOC_BLUEPRINT_TECH",
        "BG_DOC_CRIME_EVIDENCE",
        "BG_DOC_ANCIENT_PARCHMENT",
        "BG_DOC_SCIENCE_LAB",
        "BG_DOC_CLIMATE_EARTH",
        "BG_DOC_ECON_TERMINAL",
        "BG_DOC_WAR_STRATEGIC",
        "BG_DOC_MYSTERY_NOIR",
        "BG_DOC_NATURE_BIOME"
    )

    fun drawDocAtoZBackdrop(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        if (themeId !in DOC_BACKDROP_THEMES) return false
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minD = minOf(wf, hf)
        val t = localMs / 1000f

        val (topCol, botCol, accentCol) = when (themeId) {
            "BG_DOC_ARCHIVE_SEPIA" -> Triple(Color.rgb(42, 31, 21), Color.rgb(16, 11, 8), Color.rgb(217, 173, 115))
            "BG_DOC_COSMOS_DEEP" -> Triple(Color.rgb(7, 10, 28), Color.rgb(3, 5, 14), Color.rgb(99, 179, 237))
            "BG_DOC_OCEAN_SONAR" -> Triple(Color.rgb(5, 29, 46), Color.rgb(2, 12, 22), Color.rgb(34, 211, 238))
            "BG_DOC_BLUEPRINT_TECH" -> Triple(Color.rgb(10, 34, 68), Color.rgb(6, 18, 40), Color.rgb(96, 165, 250))
            "BG_DOC_CRIME_EVIDENCE" -> Triple(Color.rgb(32, 18, 22), Color.rgb(11, 8, 12), Color.rgb(244, 63, 94))
            "BG_DOC_ANCIENT_PARCHMENT" -> Triple(Color.rgb(54, 41, 24), Color.rgb(24, 17, 10), Color.rgb(245, 194, 107))
            "BG_DOC_SCIENCE_LAB" -> Triple(Color.rgb(8, 34, 38), Color.rgb(4, 14, 18), Color.rgb(45, 212, 191))
            "BG_DOC_CLIMATE_EARTH" -> Triple(Color.rgb(12, 38, 30), Color.rgb(6, 16, 14), Color.rgb(52, 211, 153))
            "BG_DOC_ECON_TERMINAL" -> Triple(Color.rgb(12, 20, 34), Color.rgb(5, 9, 16), Color.rgb(250, 204, 21))
            "BG_DOC_WAR_STRATEGIC" -> Triple(Color.rgb(34, 22, 16), Color.rgb(12, 10, 10), Color.rgb(251, 146, 60))
            "BG_DOC_MYSTERY_NOIR" -> Triple(Color.rgb(20, 14, 36), Color.rgb(7, 6, 14), Color.rgb(192, 132, 252))
            else -> Triple(Color.rgb(14, 36, 24), Color.rgb(6, 16, 12), Color.rgb(134, 239, 172))
        }

        fill.shader = LinearGradient(
            0f, 0f, 0f, hf,
            withAlpha(topCol, alpha),
            withAlpha(botCol, alpha),
            Shader.TileMode.CLAMP
        )
        canvas.drawRect(0f, 0f, wf, hf, fill)
        fill.shader = null

        // Editorial documentary coordinate grid / film border motif
        stroke.color = withAlpha(accentCol, (alpha * 0.14f).toInt())
        stroke.strokeWidth = 1.4f
        val step = minD * 0.11f
        val drift = (t * 14f) % step
        var x = -step + drift
        while (x < wf + step) {
            canvas.drawLine(x, 0f, x, hf, stroke)
            x += step
        }
        var y = step * 0.5f
        while (y < hf) {
            canvas.drawLine(0f, y, wf, y, stroke)
            y += step
        }

        when (themeId) {
            "BG_DOC_ARCHIVE_SEPIA", "BG_DOC_ANCIENT_PARCHMENT" -> {
                // 16mm film sprocket holes on left/right edges + subtle archival vignette lines
                fill.color = withAlpha(accentCol, (alpha * 0.18f).toInt())
                val sprockH = minD * 0.036f
                val sprockW = minD * 0.024f
                val gap = minD * 0.072f
                val scrollY = (t * 38f) % gap
                var sy = -gap + scrollY
                while (sy < hf + gap) {
                    rect.set(minD * 0.022f, sy, minD * 0.022f + sprockW, sy + sprockH)
                    canvas.drawRoundRect(rect, 3f, 3f, fill)
                    rect.set(wf - minD * 0.022f - sprockW, sy, wf - minD * 0.022f, sy + sprockH)
                    canvas.drawRoundRect(rect, 3f, 3f, fill)
                    sy += gap
                }
            }
            "BG_DOC_COSMOS_DEEP", "BG_DOC_MYSTERY_NOIR" -> {
                // Twinkling starfield + sweeping orbital arc
                for (i in 0 until 28) {
                    val px = ((i * 197 + 43) % 100) / 100f * wf
                    val py = ((i * 131 + 19) % 100) / 100f * hf
                    val tw = 0.35f + 0.65f * ((sin(t * 2.4f + i * 1.1f) + 1f) * 0.5f)
                    fill.color = withAlpha(accentCol, (alpha * 0.55f * tw).toInt())
                    canvas.drawCircle(px, py, 1.8f + (i % 3) * 0.9f, fill)
                }
                stroke.color = withAlpha(accentCol, (alpha * 0.22f).toInt())
                stroke.strokeWidth = 2f
                canvas.drawCircle(wf * 0.5f, hf * 0.45f, minD * 0.42f, stroke)
            }
            "BG_DOC_OCEAN_SONAR", "BG_DOC_WAR_STRATEGIC" -> {
                // Concentric depth/tactical sonar rings + sweeping beam
                val cx = wf * 0.5f
                val cy = hf * 0.46f
                stroke.color = withAlpha(accentCol, (alpha * 0.24f).toInt())
                stroke.strokeWidth = 2f
                for (ring in 1..4) {
                    val rr = minD * (0.12f * ring + ((t * 0.08f) % 0.12f))
                    canvas.drawCircle(cx, cy, rr, stroke)
                }
                val rad = Math.toRadians(((t * 68f) % 360f).toDouble())
                canvas.drawLine(cx, cy, cx + cos(rad).toFloat() * minD * 0.46f, cy + sin(rad).toFloat() * minD * 0.46f, stroke)
            }
            "BG_DOC_ECON_TERMINAL", "BG_DOC_SCIENCE_LAB" -> {
                // Live animated ticker/telemetry waveform near lower third
                path.reset()
                val baseY = hf * 0.64f
                for (i in 0..24) {
                    val px = wf * i / 24f
                    val py = baseY + sin(i * 0.55f + t * 2.6f) * minD * 0.04f + cos(i * 1.2f - t * 1.5f) * minD * 0.02f
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                stroke.color = withAlpha(accentCol, (alpha * 0.34f).toInt())
                stroke.strokeWidth = 3f
                canvas.drawPath(path, stroke)
            }
            "BG_DOC_CRIME_EVIDENCE" -> {
                // Red investigation evidence strings connecting corkboard pins
                val pts = arrayOf(
                    wf * 0.16f to hf * 0.22f,
                    wf * 0.78f to hf * 0.28f,
                    wf * 0.28f to hf * 0.56f,
                    wf * 0.82f to hf * 0.62f
                )
                stroke.color = withAlpha(accentCol, (alpha * 0.32f).toInt())
                stroke.strokeWidth = 2.4f
                for (i in 0 until pts.size - 1) {
                    canvas.drawLine(pts[i].first, pts[i].second, pts[i + 1].first, pts[i + 1].second, stroke)
                }
                fill.color = withAlpha(accentCol, (alpha * 0.55f).toInt())
                pts.forEach { (px, py) -> canvas.drawCircle(px, py, 5f, fill) }
            }
            else -> {
                // Atmospheric horizon light beam
                fill.color = withAlpha(accentCol, (alpha * 0.11f).toInt())
                canvas.drawCircle(wf * (0.35f + 0.3f * sin(t * 0.4f)), hf * 0.34f, minD * 0.46f, fill)
            }
        }
        return true
    }

    fun drawDocumentaryShape(
        canvas: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ): Boolean {
        val tf = typeface ?: Typeface.DEFAULT_BOLD
        return when (kind) {
            AnimatedStickerKind.DOC_AZ_ARCHAEOLOGY -> { drawArchaeology(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_BIOGRAPHY -> { drawBiography(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_CLIMATE_WILDLIFE -> { drawClimateWildlife(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_DEEP_OCEAN -> { drawDeepOcean(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_ECONOMY_TRADE -> { drawEconomyTrade(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_FOOD_AGRI -> { drawFoodAgri(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_GEOPOLITICS_MAP -> { drawGeopoliticsMap(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_HISTORY_TIMELINE -> { drawHistoryTimeline(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_INVENTION_BLUEPRINT -> { drawInventionBlueprint(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_JUSTICE_LAW -> { drawJusticeLaw(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_KNOWLEDGE_PHILOSOPHY -> { drawKnowledgePhilosophy(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_LANGUAGE_HERITAGE -> { drawLanguageHeritage(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_MEDICINE_ANATOMY -> { drawMedicineAnatomy(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_MAT_CHAPTER_SLATE -> { drawChapterSlate(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_MAT_REDACTED_FILE -> { drawRedactedFile(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_MAT_NEWSPAPER_CLIP -> { drawNewspaperClip(canvas, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_MAT_TIMELINE_STAMP -> { drawTimelineStamp(canvas, r, t, alpha, labelText, tf); true }
            else -> DocumentaryAtoZRendererB.drawDocumentaryShapeB(canvas, kind, r, t, alpha, labelText, tf)
        }
    }

    internal fun drawDocCardFrame(
        c: Canvas,
        r: Float,
        alpha: Int,
        bgColor: Int,
        borderColor: Int,
        letterBadge: String,
        footerText: String,
        tf: Typeface
    ) {
        rect.set(-r * 1.10f, -r * 0.92f, r * 1.10f, r * 0.92f)
        fill.color = withAlpha(bgColor, (alpha * 0.94f).toInt())
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fill)

        stroke.color = withAlpha(borderColor, (alpha * 0.85f).toInt())
        stroke.strokeWidth = (r * 0.032f).coerceAtLeast(2f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, stroke)

        // Top-left documentary letter/material pill badge
        rect.set(-r * 1.00f, -r * 0.82f, -r * 0.56f, -r * 0.54f)
        fill.color = withAlpha(borderColor, alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)

        text.typeface = tf
        text.color = withAlpha(Color.rgb(10, 14, 22), alpha)
        text.textSize = (r * 0.17f).coerceAtLeast(10f)
        c.drawText(letterBadge, -r * 0.78f, -r * 0.62f, text)

        // Bottom caption ribbon inside frame
        if (footerText.isNotBlank()) {
            val clean = footerText.take(22)
            rect.set(-r * 0.98f, r * 0.58f, r * 0.98f, r * 0.84f)
            fill.color = withAlpha(Color.rgb(7, 10, 18), (alpha * 0.82f).toInt())
            c.drawRoundRect(rect, r * 0.07f, r * 0.07f, fill)
            text.color = withAlpha(Color.rgb(241, 245, 249), alpha)
            text.textSize = (r * 0.145f).coerceAtLeast(9.5f)
            c.drawText(clean, 0f, r * 0.76f, text)
        }
    }

    // A: Archaeology — Pyramids + excavation soil strata + glowing relic sun
    private fun drawArchaeology(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(34, 24, 15), Color.rgb(245, 185, 92), "A • DOC", label.ifBlank { "ARCHAEOLOGY" }, tf)
        // Excavation strata bars
        val strataCols = intArrayOf(Color.rgb(120, 74, 38), Color.rgb(92, 54, 28), Color.rgb(66, 38, 22))
        strataCols.forEachIndexed { idx, col ->
            fill.color = withAlpha(col, alpha)
            val top = r * (0.20f + idx * 0.11f)
            c.drawRect(-r * 0.94f, top, r * 0.94f, top + r * 0.105f, fill)
        }
        // Golden Sun
        fill.color = withAlpha(Color.rgb(251, 191, 36), (alpha * (0.78f + 0.18f * sin(t * 2f))).toInt())
        c.drawCircle(r * 0.52f, -r * 0.34f, r * 0.18f, fill)
        // Great Pyramid + shadow face
        path.reset()
        path.moveTo(-r * 0.65f, r * 0.22f)
        path.lineTo(-r * 0.08f, -r * 0.44f)
        path.lineTo(r * 0.48f, r * 0.22f)
        path.close()
        fill.color = withAlpha(Color.rgb(217, 155, 67), alpha)
        c.drawPath(path, fill)
        path.reset()
        path.moveTo(-r * 0.08f, -r * 0.44f)
        path.lineTo(r * 0.48f, r * 0.22f)
        path.lineTo(r * 0.06f, r * 0.22f)
        path.close()
        fill.color = withAlpha(Color.rgb(161, 102, 34), alpha)
        c.drawPath(path, fill)
        // Magnifier scan ring moving across strata
        val lx = sin(t * 1.4f) * r * 0.36f
        stroke.color = withAlpha(Color.rgb(254, 240, 138), alpha)
        stroke.strokeWidth = r * 0.04f
        c.drawCircle(lx, r * 0.06f, r * 0.20f, stroke)
        c.drawLine(lx + r * 0.14f, r * 0.20f, lx + r * 0.30f, r * 0.36f, stroke)
    }

    // B: Biography — Archival portrait oval + gold laurel frame + lifespan bar
    private fun drawBiography(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(28, 22, 20), Color.rgb(226, 177, 109), "B • BIO", label.ifBlank { "BIOGRAPHY" }, tf)
        // Portrait frame
        rect.set(-r * 0.34f, -r * 0.56f, r * 0.34f, r * 0.20f)
        fill.color = withAlpha(Color.rgb(49, 39, 34), alpha)
        c.drawOval(rect, fill)
        stroke.color = withAlpha(Color.rgb(234, 190, 126), alpha)
        stroke.strokeWidth = r * 0.036f
        c.drawOval(rect, stroke)
        // Bust silhouette
        fill.color = withAlpha(Color.rgb(245, 224, 190), alpha)
        c.drawCircle(0f, -r * 0.28f, r * 0.14f, fill)
        rect.set(-r * 0.22f, -r * 0.10f, r * 0.22f, r * 0.18f)
        c.drawArc(rect, 180f, 180f, true, fill)
        // Lifespan progress bar
        stroke.color = withAlpha(Color.rgb(148, 122, 92), alpha)
        stroke.strokeWidth = r * 0.035f
        c.drawLine(-r * 0.72f, r * 0.38f, r * 0.72f, r * 0.38f, stroke)
        val progX = -r * 0.72f + r * 1.44f * ((sin(t * 1.2f) + 1f) * 0.5f)
        fill.color = withAlpha(Color.rgb(250, 204, 21), alpha)
        c.drawCircle(progX, r * 0.38f, r * 0.07f, fill)
    }

    // C: Climate & Wildlife — Rising temperature anomaly curve + melting glacier & leaf
    private fun drawClimateWildlife(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(12, 34, 28), Color.rgb(52, 211, 153), "C • ECO", label.ifBlank { "CLIMATE" }, tf)
        // Earth semicircle
        fill.color = withAlpha(Color.rgb(16, 120, 108), alpha)
        c.drawCircle(-r * 0.34f, -r * 0.04f, r * 0.36f, fill)
        fill.color = withAlpha(Color.rgb(52, 211, 153), alpha)
        c.drawCircle(-r * 0.44f, -r * 0.14f, r * 0.16f, fill)
        c.drawCircle(-r * 0.22f, r * 0.06f, r * 0.14f, fill)
        // Rising temperature anomaly chart on right
        path.reset()
        path.moveTo(r * 0.06f, r * 0.34f)
        path.lineTo(r * 0.28f, r * 0.18f)
        path.lineTo(r * 0.50f, r * 0.02f)
        path.lineTo(r * 0.74f, -r * 0.34f + sin(t * 3f) * r * 0.05f)
        stroke.color = withAlpha(Color.rgb(249, 115, 22), alpha)
        stroke.strokeWidth = r * 0.05f
        c.drawPath(path, stroke)
        fill.color = withAlpha(Color.rgb(239, 68, 68), alpha)
        c.drawCircle(r * 0.74f, -r * 0.34f + sin(t * 3f) * r * 0.05f, r * 0.08f, fill)
    }

    // D: Deep Ocean — Bathymetry depth sonar + submarine silhouette + searchlight
    private fun drawDeepOcean(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(6, 24, 42), Color.rgb(34, 211, 238), "D • SEA", label.ifBlank { "DEEP OCEAN" }, tf)
        // Depth sonar rings
        stroke.color = withAlpha(Color.rgb(34, 211, 238), (alpha * 0.40f).toInt())
        stroke.strokeWidth = r * 0.025f
        val pulseR = r * (0.22f + ((t * 0.45f) % 0.55f))
        c.drawCircle(0f, -r * 0.02f, pulseR, stroke)
        c.drawCircle(0f, -r * 0.02f, r * 0.52f, stroke)
        // Submarine hull
        val bobY = sin(t * 2.2f) * r * 0.05f
        rect.set(-r * 0.44f, -r * 0.16f + bobY, r * 0.34f, r * 0.16f + bobY)
        fill.color = withAlpha(Color.rgb(250, 204, 21), alpha)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fill)
        // Conning tower
        rect.set(-r * 0.14f, -r * 0.34f + bobY, r * 0.08f, -r * 0.12f + bobY)
        c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
        // Porthole
        fill.color = withAlpha(Color.rgb(14, 165, 233), alpha)
        c.drawCircle(r * 0.12f, bobY, r * 0.08f, fill)
        // Searchlight beam cone
        path.reset()
        path.moveTo(r * 0.34f, bobY)
        path.lineTo(r * 0.92f, -r * 0.24f + bobY)
        path.lineTo(r * 0.92f, r * 0.28f + bobY)
        path.close()
        fill.color = withAlpha(Color.rgb(186, 230, 253), (alpha * 0.28f).toInt())
        c.drawPath(path, fill)
    }

    // E: Economy & Global Trade — Animated GDP bars + trend arrow + gold bar stack
    private fun drawEconomyTrade(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(14, 22, 36), Color.rgb(250, 204, 21), "E • ECO", label.ifBlank { "ECONOMY" }, tf)
        val heights = floatArrayOf(0.28f, 0.48f, 0.38f, 0.68f, 0.82f)
        heights.forEachIndexed { idx, hNorm ->
            val animH = hNorm * (0.85f + 0.15f * sin(t * 2.4f + idx))
            val left = -r * 0.72f + idx * r * 0.30f
            val top = r * 0.42f - r * 0.85f * animH
            rect.set(left, top, left + r * 0.20f, r * 0.42f)
            fill.color = withAlpha(if (idx == 4) Color.rgb(250, 204, 21) else Color.rgb(56, 189, 248), alpha)
            c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
        }
        stroke.color = withAlpha(Color.rgb(52, 211, 153), alpha)
        stroke.strokeWidth = r * 0.045f
        c.drawLine(-r * 0.70f, r * 0.24f, r * 0.68f, -r * 0.40f, stroke)
    }

    // F: Food & Agriculture — Golden wheat stalk + grain yield curve
    private fun drawFoodAgri(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(26, 32, 16), Color.rgb(163, 230, 53), "F • AGRI", label.ifBlank { "AGRICULTURE" }, tf)
        val sway = sin(t * 2f) * r * 0.06f
        stroke.color = withAlpha(Color.rgb(250, 204, 21), alpha)
        stroke.strokeWidth = r * 0.045f
        c.drawLine(-r * 0.25f, r * 0.42f, -r * 0.25f + sway, -r * 0.42f, stroke)
        fill.color = withAlpha(Color.rgb(253, 224, 71), alpha)
        for (i in 0..4) {
            val gy = r * 0.20f - i * r * 0.14f
            c.drawCircle(-r * 0.38f + sway * (i / 4f), gy, r * 0.075f, fill)
            c.drawCircle(-r * 0.12f + sway * (i / 4f), gy - r * 0.04f, r * 0.075f, fill)
        }
        // Silo / harvest yield dial on right
        rect.set(r * 0.16f, -r * 0.30f, r * 0.76f, r * 0.30f)
        stroke.color = withAlpha(Color.rgb(163, 230, 53), alpha)
        stroke.strokeWidth = r * 0.06f
        c.drawArc(rect, -90f, 255f + 25f * sin(t * 2f), false, stroke)
    }

    // G: Geopolitics & Diplomacy — World grid + strategic route arc + target nodes
    private fun drawGeopoliticsMap(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(14, 24, 40), Color.rgb(248, 113, 113), "G • GEO", label.ifBlank { "GEOPOLITICS" }, tf)
        stroke.color = withAlpha(Color.rgb(96, 165, 250), (alpha * 0.55f).toInt())
        stroke.strokeWidth = r * 0.028f
        c.drawCircle(0f, -r * 0.04f, r * 0.50f, stroke)
        rect.set(-r * 0.26f, -r * 0.54f, r * 0.26f, r * 0.46f)
        c.drawOval(rect, stroke)
        c.drawLine(-r * 0.50f, -r * 0.04f, r * 0.50f, -r * 0.04f, stroke)
        // Animated geopolitical trajectory arc
        path.reset()
        path.moveTo(-r * 0.46f, r * 0.12f)
        path.quadTo(0f, -r * 0.62f, r * 0.46f, -r * 0.12f)
        stroke.color = withAlpha(Color.rgb(248, 113, 113), alpha)
        stroke.strokeWidth = r * 0.045f
        c.drawPath(path, stroke)
        val dotP = ((t * 0.55f) % 1f)
        val dx = -r * 0.46f + r * 0.92f * dotP
        val dy = r * 0.12f - sin(dotP * PI).toFloat() * r * 0.48f
        fill.color = withAlpha(Color.rgb(254, 202, 202), alpha)
        c.drawCircle(dx, dy, r * 0.075f, fill)
    }

    // H: History & Empires — Chronological timeline reel with glowing era milestones
    private fun drawHistoryTimeline(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(36, 24, 18), Color.rgb(245, 158, 11), "H • HIST", label.ifBlank { "HISTORY" }, tf)
        stroke.color = withAlpha(Color.rgb(245, 158, 11), alpha)
        stroke.strokeWidth = r * 0.045f
        c.drawLine(-r * 0.80f, 0f, r * 0.80f, 0f, stroke)
        val activeIdx = ((t * 1.1f).toInt()) % 4
        for (i in 0..3) {
            val nx = -r * 0.60f + i * r * 0.40f
            val active = i == activeIdx
            fill.color = withAlpha(if (active) Color.rgb(254, 240, 138) else Color.rgb(180, 115, 42), alpha)
            c.drawCircle(nx, 0f, if (active) r * 0.11f else r * 0.07f, fill)
            rect.set(nx - r * 0.14f, if (i % 2 == 0) -r * 0.40f else r * 0.14f, nx + r * 0.14f, if (i % 2 == 0) -r * 0.14f else r * 0.40f)
            fill.color = withAlpha(Color.rgb(66, 46, 28), alpha)
            c.drawRoundRect(rect, r * 0.05f, r * 0.05f, fill)
            stroke.color = withAlpha(Color.rgb(245, 158, 11), alpha)
            stroke.strokeWidth = r * 0.02f
            c.drawRoundRect(rect, r * 0.05f, r * 0.05f, stroke)
        }
    }

    // I: Inventions & Engineering — Blueprint technical schematic + spinning precision gear
    private fun drawInventionBlueprint(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(10, 32, 66), Color.rgb(96, 165, 250), "I • TECH", label.ifBlank { "INVENTION" }, tf)
        c.save()
        c.translate(-r * 0.24f, -r * 0.04f)
        c.rotate(t * 42f)
        stroke.color = withAlpha(Color.rgb(147, 197, 253), alpha)
        stroke.strokeWidth = r * 0.05f
        c.drawCircle(0f, 0f, r * 0.28f, stroke)
        for (i in 0 until 8) {
            val ang = i * (PI / 4.0)
            c.drawLine(
                (cos(ang) * r * 0.28f).toFloat(),
                (sin(ang) * r * 0.28f).toFloat(),
                (cos(ang) * r * 0.40f).toFloat(),
                (sin(ang) * r * 0.40f).toFloat(),
                stroke
            )
        }
        c.restore()
        // Glowing lightbulb schematic on right
        fill.color = withAlpha(Color.rgb(250, 204, 21), (alpha * (0.75f + 0.25f * sin(t * 3.5f))).toInt())
        c.drawCircle(r * 0.44f, -r * 0.14f, r * 0.22f, fill)
        rect.set(r * 0.34f, r * 0.08f, r * 0.54f, r * 0.26f)
        fill.color = withAlpha(Color.rgb(191, 219, 254), alpha)
        c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
    }

    // J: Justice & International Law — Balanced golden scales + constitution pillar
    private fun drawJusticeLaw(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(18, 26, 44), Color.rgb(251, 191, 36), "J • LAW", label.ifBlank { "JUSTICE" }, tf)
        val tilt = sin(t * 1.8f) * r * 0.08f
        stroke.color = withAlpha(Color.rgb(251, 191, 36), alpha)
        stroke.strokeWidth = r * 0.045f
        c.drawLine(0f, -r * 0.40f, 0f, r * 0.36f, stroke)
        c.drawLine(-r * 0.36f, r * 0.36f, r * 0.36f, r * 0.36f, stroke)
        c.drawLine(-r * 0.56f, -r * 0.24f + tilt, r * 0.56f, -r * 0.24f - tilt, stroke)
        // Left & right pans
        fill.color = withAlpha(Color.rgb(245, 158, 11), alpha)
        rect.set(-r * 0.72f, -r * 0.02f + tilt, -r * 0.40f, r * 0.18f + tilt)
        c.drawArc(rect, 0f, 180f, true, fill)
        rect.set(r * 0.40f, -r * 0.02f - tilt, r * 0.72f, r * 0.18f - tilt)
        c.drawArc(rect, 0f, 180f, true, fill)
    }

    // K: Knowledge & Philosophy — Illuminated open ancient folio + rising light rays
    private fun drawKnowledgePhilosophy(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(30, 22, 42), Color.rgb(196, 181, 253), "K • PHIL", label.ifBlank { "KNOWLEDGE" }, tf)
        // Open book pages
        fill.color = withAlpha(Color.rgb(248, 250, 252), alpha)
        rect.set(-r * 0.68f, -r * 0.12f, -r * 0.03f, r * 0.38f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        rect.set(r * 0.03f, -r * 0.12f, r * 0.68f, r * 0.38f)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        // Rising wisdom orb
        val glow = 0.7f + 0.3f * sin(t * 2.5f)
        fill.color = withAlpha(Color.rgb(250, 204, 21), (alpha * glow).toInt())
        c.drawCircle(0f, -r * 0.32f, r * 0.18f, fill)
    }

    // L: Language & Heritage — Stone Rosetta tablet with animated script lines + monument arch
    private fun drawLanguageHeritage(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(34, 26, 22), Color.rgb(251, 146, 60), "L • LANG", label.ifBlank { "HERITAGE" }, tf)
        rect.set(-r * 0.50f, -r * 0.48f, r * 0.50f, r * 0.40f)
        fill.color = withAlpha(Color.rgb(78, 64, 52), alpha)
        c.drawRoundRect(rect, r * 0.12f, r * 0.12f, fill)
        stroke.color = withAlpha(Color.rgb(253, 186, 116), alpha)
        stroke.strokeWidth = r * 0.036f
        for (row in 0..3) {
            val y = -r * 0.30f + row * r * 0.18f
            val reveal = ((t * 0.9f - row * 0.18f).coerceIn(0.25f, 1f))
            c.drawLine(-r * 0.34f, y, -r * 0.34f + r * 0.68f * reveal, y, stroke)
        }
    }

    // M: Medicine & DNA — Animated twisting DNA double helix
    private fun drawMedicineAnatomy(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(8, 30, 38), Color.rgb(45, 212, 191), "M • MED", label.ifBlank { "MEDICINE" }, tf)
        for (i in 0..8) {
            val y = -r * 0.44f + i * r * 0.105f
            val phase = i * 0.75f + t * 3.0f
            val x1 = sin(phase) * r * 0.44f
            val x2 = -x1
            stroke.color = withAlpha(Color.rgb(148, 163, 184), (alpha * 0.7f).toInt())
            stroke.strokeWidth = r * 0.025f
            c.drawLine(x1, y, x2, y, stroke)
            fill.color = withAlpha(Color.rgb(45, 212, 191), alpha)
            c.drawCircle(x1, y, r * 0.055f, fill)
            fill.color = withAlpha(Color.rgb(244, 63, 94), alpha)
            c.drawCircle(x2, y, r * 0.055f, fill)
        }
    }

    // Editorial Material 1: Chapter Slate
    private fun drawChapterSlate(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(12, 16, 26), Color.rgb(248, 250, 252), "ACT • 01", label.ifBlank { "CHAPTER ONE" }, tf)
        // Cinema clapper top stripe
        fill.color = withAlpha(Color.rgb(250, 204, 21), alpha)
        for (i in 0..4) {
            val sx = -r * 0.88f + i * r * 0.38f
            c.drawRect(sx, -r * 0.44f, sx + r * 0.20f, -r * 0.28f, fill)
        }
        val sweepW = r * 1.48f * ((sin(t * 1.6f) + 1f) * 0.35f + 0.30f)
        fill.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        c.drawRect(-r * 0.74f, r * 0.02f, -r * 0.74f + sweepW, r * 0.12f, fill)
        text.typeface = tf
        text.color = withAlpha(Color.WHITE, alpha)
        text.textSize = (r * 0.24f).coerceAtLeast(12f)
        c.drawText("CHAPTER", 0f, -r * 0.04f, text)
    }

    // Editorial Material 2: Declassified Redacted Document Strip
    private fun drawRedactedFile(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(236, 228, 212), Color.rgb(220, 38, 38), "SECRET", label.ifBlank { "DECLASSIFIED" }, tf)
        // Document text lines + animated black redaction bars
        for (i in 0..4) {
            val y = -r * 0.40f + i * r * 0.18f
            fill.color = withAlpha(Color.rgb(100, 92, 82), alpha)
            c.drawRect(-r * 0.82f, y, r * 0.82f, y + r * 0.05f, fill)
            if (i == 1 || i == 3) {
                val barW = r * 1.10f * ((t * 0.8f).coerceAtMost(1f))
                fill.color = withAlpha(Color.rgb(15, 18, 24), alpha)
                c.drawRect(-r * 0.56f, y - r * 0.03f, -r * 0.56f + barW, y + r * 0.09f, fill)
            }
        }
        // Angled crimson stamp
        c.save()
        c.rotate(-14f)
        stroke.color = withAlpha(Color.rgb(220, 38, 38), alpha)
        stroke.strokeWidth = r * 0.04f
        rect.set(-r * 0.62f, -r * 0.16f, r * 0.62f, r * 0.16f)
        c.drawRect(rect, stroke)
        text.typeface = tf
        text.color = withAlpha(Color.rgb(220, 38, 38), alpha)
        text.textSize = (r * 0.18f).coerceAtLeast(10f)
        c.drawText("TOP SECRET", 0f, r * 0.06f, text)
        c.restore()
    }

    // Editorial Material 3: Archival Newspaper Cutout with Animated Yellow Highlighter
    private fun drawNewspaperClip(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(242, 236, 222), Color.rgb(234, 179, 8), "ARCHIVE", label.ifBlank { "PRESS CLIPPING" }, tf)
        // Newspaper header rule
        fill.color = withAlpha(Color.rgb(30, 32, 38), alpha)
        c.drawRect(-r * 0.86f, -r * 0.42f, r * 0.86f, -r * 0.34f, fill)
        // Animated yellow highlighter sweep over headline
        val hlW = r * 1.62f * (((t * 0.65f) % 1.2f).coerceIn(0.15f, 1f))
        fill.color = withAlpha(Color.rgb(250, 204, 21), (alpha * 0.82f).toInt())
        c.drawRect(-r * 0.82f, -r * 0.24f, -r * 0.82f + hlW, -r * 0.02f, fill)
        // Headline & column lines
        fill.color = withAlpha(Color.rgb(24, 24, 27), alpha)
        c.drawRect(-r * 0.78f, -r * 0.18f, r * 0.68f, -r * 0.08f, fill)
        for (row in 0..2) {
            val y = r * 0.08f + row * r * 0.14f
            c.drawRect(-r * 0.82f, y, -r * 0.06f, y + r * 0.05f, fill)
            c.drawRect(r * 0.06f, y, r * 0.82f, y + r * 0.05f, fill)
        }
    }

    // Editorial Material 4: Era Year & Coordinate Timeline Stamp
    private fun drawTimelineStamp(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        drawDocCardFrame(c, r, alpha, Color.rgb(14, 20, 32), Color.rgb(56, 189, 248), "ERA • GPS", label.ifBlank { "HISTORICAL ERA" }, tf)
        // Film-code corner brackets + animated year counter readout
        val displayYear = 1900 + ((t * 18f).toInt() % 126)
        text.typeface = tf
        text.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        text.textSize = (r * 0.42f).coerceAtLeast(16f)
        c.drawText(displayYear.toString(), 0f, r * 0.08f, text)
        stroke.color = withAlpha(Color.rgb(148, 163, 184), alpha)
        stroke.strokeWidth = r * 0.03f
        c.drawLine(-r * 0.74f, r * 0.28f, r * 0.74f, r * 0.28f, stroke)
        val tickX = -r * 0.74f + r * 1.48f * ((t * 0.35f) % 1f)
        fill.color = withAlpha(Color.rgb(244, 63, 94), alpha)
        c.drawCircle(tickX, r * 0.28f, r * 0.07f, fill)
    }

    internal fun withAlpha(color: Int, alpha: Int): Int {
        val a = ((Color.alpha(color) * alpha) / 255).coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }
}
