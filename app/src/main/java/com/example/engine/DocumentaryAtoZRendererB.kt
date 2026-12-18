package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * High-craft procedural Documentary A-Z Graphics Renderer (Part B: N-Z Subjects).
 */
object DocumentaryAtoZRendererB {

    private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val stroke = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rect = RectF()

    fun drawDocumentaryShapeB(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        tf: Typeface
    ): Boolean {
        return when (kind) {
            AnimatedStickerKind.DOC_AZ_NATURE_VOLCANO -> { drawVolcanoGeology(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_OUTER_SPACE -> { drawOuterSpace(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_PSYCHOLOGY_BRAIN -> { drawPsychologyBrain(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_QUANTUM_PHYSICS -> { drawQuantumPhysics(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_RELIGION_TRADITION -> { drawReligionTradition(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_SPYCRAFT_DOSSIER -> { drawSpycraftDossier(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_TECH_AI_CYBER -> { drawTechAiCyber(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_URBAN_MEGACITY -> { drawUrbanMegacity(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_VOYAGE_EXPLORATION -> { drawVoyageExploration(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_WATER_ENERGY -> { drawWaterEnergy(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_XFILES_MYSTERY -> { drawXfilesMystery(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_YOUTH_DEMOGRAPHICS -> { drawYouthDemographics(c, r, t, alpha, labelText, tf); true }
            AnimatedStickerKind.DOC_AZ_ZOOLOGY_EVOLUTION -> { drawZoologyEvolution(c, r, t, alpha, labelText, tf); true }
            else -> false
        }
    }

    private fun wa(col: Int, alpha: Int): Int = DocumentaryAtoZRenderer.withAlpha(col, alpha)

    // N: Nature & Volcanoes — Volcano magma chamber cross-section + eruption sparks + seismograph
    private fun drawVolcanoGeology(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(34, 16, 14), Color.rgb(251, 146, 60), "N • GEO", label.ifBlank { "VOLCANO" }, tf)
        path.reset()
        path.moveTo(-r * 0.78f, r * 0.42f)
        path.lineTo(-r * 0.22f, -r * 0.28f)
        path.lineTo(r * 0.22f, -r * 0.28f)
        path.lineTo(r * 0.78f, r * 0.42f)
        path.close()
        fill.color = withAlpha(Color.rgb(74, 52, 46), alpha)
        c.drawPath(path, fill)
        // Glowing magma conduit
        fill.color = withAlpha(Color.rgb(249, 115, 22), alpha)
        c.drawRect(-r * 0.08f, -r * 0.28f, r * 0.08f, r * 0.42f, fill)
        // Rising lava sparks
        for (i in 0..4) {
            val lift = ((t * 0.9f + i * 0.22f) % 1f)
            val sx = (i - 2) * r * 0.14f * (0.6f + lift)
            val sy = -r * 0.28f - lift * r * 0.30f
            fill.color = withAlpha(Color.rgb(253, 224, 71), (alpha * (1f - lift)).toInt())
            c.drawCircle(sx, sy, r * 0.055f, fill)
        }
    }

    // O: Outer Space & Cosmos — Black hole accretion disk + orbiting planet & satellite
    private fun drawOuterSpace(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(8, 12, 30), Color.rgb(96, 165, 250), "O • SPACE", label.ifBlank { "COSMOS" }, tf)
        // Accretion disk glow
        c.save()
        c.rotate(-18f)
        stroke.color = withAlpha(Color.rgb(251, 146, 60), alpha)
        stroke.strokeWidth = r * 0.08f
        rect.set(-r * 0.72f, -r * 0.18f, r * 0.72f, r * 0.18f)
        c.drawOval(rect, stroke)
        c.restore()
        // Event horizon core
        fill.color = withAlpha(Color.rgb(4, 6, 14), alpha)
        c.drawCircle(0f, 0f, r * 0.26f, fill)
        stroke.color = withAlpha(Color.rgb(254, 215, 170), alpha)
        stroke.strokeWidth = r * 0.03f
        c.drawCircle(0f, 0f, r * 0.27f, stroke)
        // Orbiting probe
        val ang = t * 1.9f
        fill.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        c.drawCircle(cos(ang) * r * 0.56f, sin(ang) * r * 0.36f, r * 0.075f, fill)
    }

    // P: Psychology & Brain — Dual brain hemispheres + firing synaptic impulses
    private fun drawPsychologyBrain(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(26, 14, 38), Color.rgb(232, 121, 249), "P • MIND", label.ifBlank { "PSYCHOLOGY" }, tf)
        fill.color = withAlpha(Color.rgb(126, 34, 206), (alpha * 0.55f).toInt())
        c.drawCircle(-r * 0.22f, -r * 0.06f, r * 0.32f, fill)
        c.drawCircle(r * 0.22f, -r * 0.06f, r * 0.32f, fill)
        val nodes = arrayOf(
            -r * 0.34f to -r * 0.20f,
            -r * 0.16f to r * 0.10f,
            r * 0.18f to -r * 0.18f,
            r * 0.34f to r * 0.12f,
            0f to -r * 0.04f
        )
        stroke.color = withAlpha(Color.rgb(240, 171, 252), alpha)
        stroke.strokeWidth = r * 0.028f
        for (i in 0 until nodes.size - 1) {
            c.drawLine(nodes[i].first, nodes[i].second, nodes[i + 1].first, nodes[i + 1].second, stroke)
        }
        val activeNode = (t * 3f).toInt() % nodes.size
        nodes.forEachIndexed { idx, (nx, ny) ->
            fill.color = withAlpha(if (idx == activeNode) Color.rgb(250, 204, 21) else Color.rgb(232, 121, 249), alpha)
            c.drawCircle(nx, ny, if (idx == activeNode) r * 0.085f else r * 0.055f, fill)
        }
    }

    // Q: Quantum Physics — 3-axis Bohr/Quantum orbital rings + electron wave packets
    private fun drawQuantumPhysics(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(8, 22, 36), Color.rgb(34, 211, 238), "Q • ATOM", label.ifBlank { "QUANTUM" }, tf)
        stroke.color = withAlpha(Color.rgb(34, 211, 238), (alpha * 0.78f).toInt())
        stroke.strokeWidth = r * 0.03f
        for (i in 0..2) {
            c.save()
            c.rotate(i * 60f + t * 18f)
            rect.set(-r * 0.56f, -r * 0.22f, r * 0.56f, r * 0.22f)
            c.drawOval(rect, stroke)
            val ex = cos(t * 3.2f + i * 2f) * r * 0.56f
            val ey = sin(t * 3.2f + i * 2f) * r * 0.22f
            fill.color = withAlpha(Color.rgb(250, 204, 21), alpha)
            c.drawCircle(ex, ey, r * 0.06f, fill)
            c.restore()
        }
        fill.color = withAlpha(Color.rgb(244, 63, 94), alpha)
        c.drawCircle(0f, 0f, r * 0.13f, fill)
    }

    // R: World Religions & Sacred Heritage — Arch dome silhouette + crescent + radiant lantern
    private fun drawReligionTradition(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(10, 36, 32), Color.rgb(251, 191, 36), "R • FAITH", label.ifBlank { "HERITAGE" }, tf)
        fill.color = withAlpha(Color.rgb(251, 191, 36), alpha)
        rect.set(-r * 0.42f, -r * 0.28f, r * 0.42f, r * 0.42f)
        c.drawArc(rect, 180f, 180f, true, fill)
        c.drawRect(-r * 0.54f, r * 0.06f, r * 0.54f, r * 0.42f, fill)
        // Minarets
        c.drawRect(-r * 0.72f, -r * 0.34f, -r * 0.58f, r * 0.42f, fill)
        c.drawRect(r * 0.58f, -r * 0.34f, r * 0.72f, r * 0.42f, fill)
        // Glowing crescent moon
        val glow = 0.75f + 0.25f * sin(t * 2.2f)
        fill.color = withAlpha(Color.rgb(254, 240, 138), (alpha * glow).toInt())
        c.drawCircle(0f, -r * 0.42f, r * 0.11f, fill)
    }

    // S: Spycraft & Intelligence — Red-string evidence board + spyglass reticle
    private fun drawSpycraftDossier(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(24, 14, 18), Color.rgb(244, 63, 94), "S • INTEL", label.ifBlank { "SPYCRAFT" }, tf)
        // Evidence cards connected by red string
        val cards = arrayOf(-r * 0.56f to -r * 0.16f, r * 0.46f to -r * 0.22f, 0f to r * 0.18f)
        stroke.color = withAlpha(Color.rgb(244, 63, 94), alpha)
        stroke.strokeWidth = r * 0.034f
        c.drawLine(cards[0].first, cards[0].second, cards[1].first, cards[1].second, stroke)
        c.drawLine(cards[1].first, cards[1].second, cards[2].first, cards[2].second, stroke)
        c.drawLine(cards[0].first, cards[0].second, cards[2].first, cards[2].second, stroke)
        cards.forEach { (cx, cy) ->
            rect.set(cx - r * 0.22f, cy - r * 0.16f, cx + r * 0.22f, cy + r * 0.16f)
            fill.color = withAlpha(Color.rgb(226, 232, 240), alpha)
            c.drawRoundRect(rect, r * 0.04f, r * 0.04f, fill)
            fill.color = withAlpha(Color.rgb(225, 29, 72), alpha)
            c.drawCircle(cx, cy - r * 0.12f, r * 0.05f, fill)
        }
        // Scanning target ring
        val rx = sin(t * 1.7f) * r * 0.34f
        stroke.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        stroke.strokeWidth = r * 0.03f
        c.drawCircle(rx, 0f, r * 0.24f, stroke)
    }

    // T: Tech, AI & Microchips — Silicon die with pulsing circuit traces
    private fun drawTechAiCyber(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(10, 18, 34), Color.rgb(56, 189, 248), "T • AI", label.ifBlank { "AI & TECH" }, tf)
        rect.set(-r * 0.36f, -r * 0.36f, r * 0.36f, r * 0.36f)
        fill.color = withAlpha(Color.rgb(30, 41, 59), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        stroke.strokeWidth = r * 0.04f
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)
        // Pins on 4 sides
        for (i in -1..1) {
            val offset = i * r * 0.20f
            c.drawLine(offset, -r * 0.36f, offset, -r * 0.54f, stroke)
            c.drawLine(offset, r * 0.36f, offset, r * 0.54f, stroke)
            c.drawLine(-r * 0.36f, offset, -r * 0.54f, offset, stroke)
            c.drawLine(r * 0.36f, offset, r * 0.54f, offset, stroke)
        }
        val coreGlow = 0.55f + 0.45f * sin(t * 3.6f)
        fill.color = withAlpha(Color.rgb(34, 211, 238), (alpha * coreGlow).toInt())
        c.drawCircle(0f, 0f, r * 0.18f, fill)
    }

    // U: Urbanization & Megacities — Rising animated skyscraper skyline + transit pulse
    private fun drawUrbanMegacity(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(14, 22, 38), Color.rgb(129, 140, 248), "U • CITY", label.ifBlank { "MEGACITY" }, tf)
        val specs = arrayOf(
            Triple(-0.76f, 0.26f, 0.48f),
            Triple(-0.46f, 0.28f, 0.72f),
            Triple(-0.14f, 0.30f, 0.92f),
            Triple(0.20f, 0.26f, 0.64f),
            Triple(0.50f, 0.26f, 0.50f)
        )
        specs.forEachIndexed { idx, (leftN, wN, hN) ->
            val topY = r * 0.44f - r * 0.90f * hN
            fill.color = withAlpha(if (idx == 2) Color.rgb(99, 102, 241) else Color.rgb(51, 65, 85), alpha)
            c.drawRect(r * leftN, topY, r * (leftN + wN), r * 0.44f, fill)
        }
        // Moving metro light bar
        val mx = -r * 0.78f + r * 1.40f * ((t * 0.5f) % 1f)
        fill.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        c.drawRect(mx, r * 0.36f, mx + r * 0.22f, r * 0.43f, fill)
    }

    // V: Voyages & Exploration — Rotating nautical compass rose + expedition flight/sea arc
    private fun drawVoyageExploration(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(28, 22, 16), Color.rgb(251, 191, 36), "V • EXP", label.ifBlank { "VOYAGES" }, tf)
        stroke.color = withAlpha(Color.rgb(251, 191, 36), alpha)
        stroke.strokeWidth = r * 0.036f
        c.drawCircle(0f, -r * 0.02f, r * 0.46f, stroke)
        c.save()
        c.translate(0f, -r * 0.02f)
        c.rotate(sin(t * 1.3f) * 32f)
        // North red needle
        path.reset()
        path.moveTo(0f, -r * 0.38f)
        path.lineTo(r * 0.11f, 0f)
        path.lineTo(-r * 0.11f, 0f)
        path.close()
        fill.color = withAlpha(Color.rgb(239, 68, 68), alpha)
        c.drawPath(path, fill)
        // South white needle
        path.reset()
        path.moveTo(0f, r * 0.38f)
        path.lineTo(r * 0.11f, 0f)
        path.lineTo(-r * 0.11f, 0f)
        path.close()
        fill.color = withAlpha(Color.rgb(226, 232, 240), alpha)
        c.drawPath(path, fill)
        c.restore()
    }

    // W: Water, Rivers & Energy — Hydroelectric dam + animated flowing waves + lightning bolt
    private fun drawWaterEnergy(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(10, 30, 44), Color.rgb(56, 189, 248), "W • PWR", label.ifBlank { "WATER & ENERGY" }, tf)
        // Dam wall trapezoid
        path.reset()
        path.moveTo(-r * 0.56f, r * 0.40f)
        path.lineTo(-r * 0.32f, -r * 0.32f)
        path.lineTo(r * 0.14f, -r * 0.32f)
        path.lineTo(r * 0.36f, r * 0.40f)
        path.close()
        fill.color = withAlpha(Color.rgb(100, 116, 139), alpha)
        c.drawPath(path, fill)
        // Animated spillway water
        val splash = sin(t * 4f) * r * 0.04f
        fill.color = withAlpha(Color.rgb(56, 189, 248), alpha)
        c.drawRect(-r * 0.16f, -r * 0.22f, r * 0.02f, r * 0.40f, fill)
        c.drawCircle(-r * 0.07f, r * 0.36f + splash, r * 0.12f, fill)
        // Energy bolt
        path.reset()
        path.moveTo(r * 0.56f, -r * 0.36f)
        path.lineTo(r * 0.36f, -r * 0.02f)
        path.lineTo(r * 0.54f, -r * 0.02f)
        path.lineTo(r * 0.38f, r * 0.34f)
        path.lineTo(r * 0.72f, -r * 0.10f)
        path.lineTo(r * 0.54f, -r * 0.10f)
        path.close()
        fill.color = withAlpha(Color.rgb(250, 204, 21), alpha)
        c.drawPath(path, fill)
    }

    // X: X-Files & Unsolved Mysteries — Glowing Bermuda triangle anomaly + pulsing radar
    private fun drawXfilesMystery(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(18, 12, 34), Color.rgb(192, 132, 252), "X • MYST", label.ifBlank { "MYSTERY" }, tf)
        path.reset()
        path.moveTo(0f, -r * 0.46f)
        path.lineTo(r * 0.58f, r * 0.34f)
        path.lineTo(-r * 0.58f, r * 0.34f)
        path.close()
        stroke.color = withAlpha(Color.rgb(192, 132, 252), alpha)
        stroke.strokeWidth = r * 0.05f
        c.drawPath(path, stroke)
        // Eye / anomaly radar inside triangle
        val pulse = 0.7f + 0.3f * sin(t * 3.2f)
        fill.color = withAlpha(Color.rgb(56, 189, 248), (alpha * pulse).toInt())
        c.drawCircle(0f, r * 0.06f, r * 0.15f, fill)
        fill.color = withAlpha(Color.rgb(15, 23, 42), alpha)
        c.drawCircle(0f, r * 0.06f, r * 0.06f, fill)
    }

    // Y: Youth & Demographics — Animated population pyramid bars
    private fun drawYouthDemographics(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(14, 26, 38), Color.rgb(52, 211, 153), "Y • POP", label.ifBlank { "DEMOGRAPHICS" }, tf)
        val widths = floatArrayOf(0.18f, 0.34f, 0.52f, 0.68f, 0.78f)
        widths.forEachIndexed { idx, wN ->
            val y = -r * 0.38f + idx * r * 0.16f
            val anim = 0.88f + 0.12f * sin(t * 2f + idx)
            val halfW = r * wN * anim
            fill.color = withAlpha(Color.rgb(56, 189, 248), alpha)
            c.drawRect(-halfW, y, -r * 0.02f, y + r * 0.11f, fill)
            fill.color = withAlpha(Color.rgb(244, 114, 182), alpha)
            c.drawRect(r * 0.02f, y, halfW, y + r * 0.11f, fill)
        }
    }

    // Z: Zoology & Evolution — Evolutionary cladogram tree + prehistoric ammonite fossil spiral
    private fun drawZoologyEvolution(c: Canvas, r: Float, t: Float, alpha: Int, label: String, tf: Typeface) {
        DocumentaryAtoZRenderer.drawDocCardFrame(c, r, alpha, Color.rgb(18, 32, 22), Color.rgb(134, 239, 172), "Z • ZOO", label.ifBlank { "EVOLUTION" }, tf)
        // Cladogram branching lines
        stroke.color = withAlpha(Color.rgb(134, 239, 172), alpha)
        stroke.strokeWidth = r * 0.04f
        c.drawLine(-r * 0.72f, r * 0.32f, -r * 0.24f, 0f, stroke)
        c.drawLine(-r * 0.24f, 0f, r * 0.14f, -r * 0.32f, stroke)
        c.drawLine(-r * 0.24f, 0f, r * 0.14f, r * 0.28f, stroke)
        // Golden ammonite fossil spiral on right
        c.save()
        c.translate(r * 0.42f, -r * 0.02f)
        c.rotate(t * 20f)
        stroke.color = withAlpha(Color.rgb(250, 204, 21), alpha)
        stroke.strokeWidth = r * 0.04f
        path.reset()
        for (i in 0..28) {
            val a = i * 0.38
            val rad = r * 0.012f * i
            val px = (cos(a) * rad).toFloat()
            val py = (sin(a) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        c.drawPath(path, stroke)
        c.restore()
    }

    private fun withAlpha(col: Int, alpha: Int): Int = wa(col, alpha)
}
