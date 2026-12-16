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
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * 8 Additional Cinematic 2D Animated Storybook Dioramas + 2 Extra Full-Screen Animated Backdrops
 * for the dedicated "গল্প" (STORYBOOK_2D) category:
 *  13. STORY_MAGIC_FOREST_FANTASY  - Enchanted forest, golden magic lamp, swirling fairy sparkles
 *  14. STORY_OCEAN_RIVER_VOYAGE    - Gliding sailboat, animated waves, jumping fish, glowing lighthouse
 *  15. STORY_HORROR_MYSTERY_NIGHT  - Moonlit old zamindar mansion silhouette, drifting mist, fluttering bats
 *  16. STORY_FAMILY_LOVE_EMOTION   - Warm home hearth, family silhouettes, pulsing golden heart aura
 *  17. STORY_SCHOOL_SCIENCE_KID    - Storybook classroom chalkboard, orbiting atoms/planets & lightbulb
 *  18. STORY_FARM_HARVEST_SEASON   - Swaying golden paddy field, monsoon rain/sun rays & farmer
 *  19. STORY_ADVENTURE_MOUNTAIN_CAMP - Starlit mountain peaks, tent & crackling animated campfire
 *  20. STORY_WISE_COURT_JUSTICE    - Royal wit archway, glowing idea orb & balanced scales of wisdom
 *
 * Pre-allocated Paint/Path/RectF objects guarantee zero GC pauses at 30fps preview & MP4 export.
 */
object StorybookExtraDioramaShapes {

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
    private val bgShaderCache = HashMap<Long, LinearGradient>(8)

    private fun aColor(rgb: Int, alpha: Int, factor: Float = 1f): Int {
        val a = (alpha * factor).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(rgb), Color.green(rgb), Color.blue(rgb))
    }

    private fun getGradient(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 44) xor (topCol.toLong() shl 22) xor botCol.toLong()
        return bgShaderCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(), topCol, botCol, Shader.TileMode.CLAMP
        ).also {
            if (bgShaderCache.size >= 16) bgShaderCache.clear()
            bgShaderCache[key] = it
        }
    }

    fun drawExtraStorybookBackdrop(
        c: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        localMs: Long,
        alpha: Int
    ): Boolean {
        val t = localMs / 1000f
        val minDim = minOf(w, h).toFloat()
        return when (themeId) {
            "BG_STORYBOOK_MAGIC_AURORA" -> {
                fill.shader = getGradient(h, aColor(Color.rgb(26, 16, 62), alpha), aColor(Color.rgb(8, 12, 32), alpha))
                c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fill)
                fill.shader = null
                // Flowing aurora ribbons
                for (band in 0..2) {
                    val baseY = h * (0.24f + band * 0.11f)
                    val col = when (band) {
                        0 -> Color.rgb(167, 139, 250)
                        1 -> Color.rgb(45, 212, 191)
                        else -> Color.rgb(251, 191, 36)
                    }
                    stroke.color = aColor(col, alpha, 0.22f)
                    stroke.strokeWidth = minDim * 0.08f
                    path.reset()
                    path.moveTo(-w * 0.05f, baseY)
                    path.cubicTo(
                        w * 0.30f, baseY + sin(t * 1.1f + band) * h * 0.06f,
                        w * 0.70f, baseY - cos(t * 0.9f + band) * h * 0.06f,
                        w * 1.05f, baseY + sin(t * 0.8f) * h * 0.03f
                    )
                    c.drawPath(path, stroke)
                }
                // Twinkling fairy fireflies
                for (i in 0..16) {
                    val fx = ((w * ((i * 61) % 97) / 97f) + sin(t * 0.8f + i) * minDim * 0.04f)
                    val fy = h * (0.12f + ((i * 37) % 72) / 100f) + cos(t * 1.2f + i) * minDim * 0.03f
                    val glow = 0.3f + 0.7f * abs(sin(t * 2.2f + i * 0.9f))
                    fill.color = aColor(Color.rgb(253, 224, 71), alpha, glow * 0.7f)
                    c.drawCircle(fx, fy, minDim * 0.008f, fill)
                }
                true
            }
            "BG_STORYBOOK_RIVER_SUNSET" -> {
                fill.shader = getGradient(h, aColor(Color.rgb(124, 45, 18), alpha), aColor(Color.rgb(28, 25, 48), alpha))
                c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fill)
                fill.shader = null
                // Setting golden sun over river horizon
                val sunY = h * 0.54f
                fill.color = aColor(Color.rgb(253, 186, 116), alpha, 0.22f)
                c.drawCircle(w * 0.5f, sunY, minDim * 0.28f, fill)
                fill.color = aColor(Color.rgb(251, 146, 60), alpha, 0.75f)
                c.drawCircle(w * 0.5f, sunY, minDim * 0.13f, fill)
                // Shimmering river water band
                fill.color = aColor(Color.rgb(30, 41, 72), alpha, 0.92f)
                c.drawRect(0f, h * 0.62f, w.toFloat(), h.toFloat(), fill)
                stroke.color = aColor(Color.rgb(253, 224, 71), alpha, 0.38f)
                stroke.strokeWidth = minDim * 0.007f
                for (r in 0..7) {
                    val ry = h * (0.66f + r * 0.042f)
                    val rw = minDim * (0.28f - r * 0.022f).coerceAtLeast(0.06f)
                    val drift = sin(t * 2.4f + r) * minDim * 0.025f
                    c.drawLine(w * 0.5f - rw + drift, ry, w * 0.5f + rw + drift, ry, stroke)
                }
                true
            }
            else -> false
        }
    }

    fun drawExtraStoryDiorama(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        localMs: Long,
        alpha: Int,
        labelText: String
    ): Boolean {
        val t = localMs / 1000f
        when (kind) {
            AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY -> {
                drawMagicForestFantasy(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE -> {
                drawOceanRiverVoyage(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT -> {
                drawHorrorMysteryNight(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION -> {
                drawFamilyLoveEmotion(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID -> {
                drawSchoolScienceKid(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_FARM_HARVEST_SEASON -> {
                drawFarmHarvestSeason(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP -> {
                drawAdventureMountainCamp(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_WISE_COURT_JUSTICE -> {
                drawWiseCourtJustice(c, r, t, alpha, labelText); return true
            }
            else -> return false
        }
    }

    private fun drawFrame(c: Canvas, r: Float, alpha: Int, bgRgb: Int, borderRgb: Int) {
        rect.set(-r * 0.98f, -r * 0.86f, r * 0.98f, r * 0.86f)
        fill.color = aColor(bgRgb, alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fill)
        stroke.color = aColor(borderRgb, alpha, 0.80f)
        stroke.strokeWidth = r * 0.028f
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, stroke)
    }

    private fun drawBanner(c: Canvas, r: Float, alpha: Int, bgRgb: Int, txtRgb: Int, title: String) {
        rect.set(-r * 0.86f, r * 0.56f, r * 0.86f, r * 0.81f)
        fill.color = aColor(bgRgb, alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.11f, r * 0.11f, fill)
        text.color = aColor(txtRgb, alpha)
        text.textSize = (r * 0.145f).coerceIn(14f, 44f)
        val clean = if (title.length > 22) title.take(21) + "…" else title
        c.drawText(clean, 0f, r * 0.73f, text)
    }

    /** 13. Enchanted Magic Forest, Fairy Sparkles & Golden Lamp */
    private fun drawMagicForestFantasy(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(28, 18, 66), Color.rgb(192, 132, 252))
        // Swirling golden magic mist rising from lamp
        for (i in 0..5) {
            val angle = t * 2.2f + i * (PI.toFloat() / 3f)
            val px = cos(angle) * r * (0.28f + i * 0.05f)
            val py = -r * 0.22f - i * r * 0.07f + sin(t * 3f + i) * r * 0.04f
            fill.color = aColor(if (i % 2 == 0) Color.rgb(253, 224, 71) else Color.rgb(216, 180, 254), alpha, 0.75f)
            c.drawCircle(px, py, r * 0.045f, fill)
        }
        // Enchanted glowing golden lamp at bottom center
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawOval(-r * 0.34f, r * 0.12f, r * 0.28f, r * 0.42f, fill)
        path.reset()
        path.moveTo(r * 0.22f, r * 0.22f)
        path.lineTo(r * 0.56f, r * 0.04f)
        path.lineTo(r * 0.44f, r * 0.28f)
        path.close()
        c.drawPath(path, fill)
        // Lamp dome & glowing star orb
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(-r * 0.03f, r * 0.12f, r * 0.10f, fill)
        // Glowing fairy wings silhouette orbiting above
        val wingFlap = abs(sin(t * 7f)) * r * 0.18f
        val fy = -r * 0.34f + sin(t * 2.5f) * r * 0.06f
        fill.color = aColor(Color.rgb(244, 114, 182), alpha, 0.80f)
        c.drawOval(-r * 0.22f - wingFlap * 0.4f, fy - r * 0.10f, 0f, fy + r * 0.06f, fill)
        c.drawOval(0f, fy - r * 0.10f, r * 0.22f + wingFlap * 0.4f, fy + r * 0.06f, fill)
        fill.color = aColor(Color.rgb(254, 249, 195), alpha)
        c.drawCircle(0f, fy, r * 0.075f, fill)
        drawBanner(c, r, alpha, Color.rgb(88, 28, 135), Color.rgb(254, 240, 138), labelText.ifBlank { "রূপকথা ও জাদুর গল্প" })
    }

    /** 14. River Boat & Ocean Voyage Adventure */
    private fun drawOceanRiverVoyage(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(14, 48, 86), Color.rgb(56, 189, 248))
        // Warm sunset sun & distant island
        fill.color = aColor(Color.rgb(251, 191, 36), alpha, 0.85f)
        c.drawCircle(r * 0.52f, -r * 0.42f, r * 0.17f, fill)
        // Rocking wooden Bengali sailboat
        val bob = sin(t * 2.8f) * r * 0.04f
        val tilt = sin(t * 2.2f) * 5f
        c.save()
        c.translate(sin(t * 0.9f) * r * 0.12f, bob)
        c.rotate(tilt)
        // Boat hull
        path.reset()
        path.moveTo(-r * 0.46f, r * 0.14f)
        path.quadTo(0f, r * 0.44f, r * 0.48f, r * 0.10f)
        path.lineTo(r * 0.34f, r * 0.28f)
        path.lineTo(-r * 0.32f, r * 0.28f)
        path.close()
        fill.color = aColor(Color.rgb(146, 64, 14), alpha)
        c.drawPath(path, fill)
        // Mast & billowing white-gold sail
        stroke.color = aColor(Color.rgb(254, 243, 199), alpha)
        stroke.strokeWidth = r * 0.03f
        c.drawLine(0f, r * 0.16f, 0f, -r * 0.44f, stroke)
        path.reset()
        path.moveTo(0f, -r * 0.42f)
        path.quadTo(r * 0.36f, -r * 0.16f, r * 0.02f, r * 0.08f)
        path.close()
        fill.color = aColor(Color.rgb(254, 249, 195), alpha, 0.95f)
        c.drawPath(path, fill)
        c.restore()
        // Animated ocean/river wave crests
        stroke.color = aColor(Color.rgb(125, 211, 252), alpha, 0.85f)
        stroke.strokeWidth = r * 0.035f
        for (row in 0..1) {
            val wy = r * (0.30f + row * 0.12f)
            path.reset()
            path.moveTo(-r * 0.86f, wy)
            for (seg in 0..5) {
                val x1 = -r * 0.86f + seg * r * 0.29f + sin(t * 3f + row) * r * 0.05f
                path.quadTo(x1 + r * 0.14f, wy - r * 0.06f, x1 + r * 0.29f, wy)
            }
            c.drawPath(path, stroke)
        }
        drawBanner(c, r, alpha, Color.rgb(12, 74, 110), Color.rgb(224, 242, 254), labelText.ifBlank { "নদী ও সমুদ্র যাত্রা" })
    }

    /** 15. Atmospheric Moonlit Mystery Mansion & Night Tale (Zero Gore) */
    private fun drawHorrorMysteryNight(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(15, 16, 36), Color.rgb(148, 163, 184))
        // Large luminous full moon
        fill.color = aColor(Color.rgb(226, 232, 240), alpha, 0.20f)
        c.drawCircle(-r * 0.42f, -r * 0.36f, r * 0.30f, fill)
        fill.color = aColor(Color.rgb(241, 245, 249), alpha, 0.90f)
        c.drawCircle(-r * 0.42f, -r * 0.36f, r * 0.18f, fill)
        // Old mysterious zamindar house silhouette
        fill.color = aColor(Color.rgb(10, 12, 24), alpha)
        c.drawRect(-r * 0.38f, -r * 0.12f, r * 0.48f, r * 0.48f, fill)
        // Pointed Gothic roof & tower
        path.reset()
        path.moveTo(-r * 0.46f, -r * 0.12f)
        path.lineTo(r * 0.05f, -r * 0.50f)
        path.lineTo(r * 0.56f, -r * 0.12f)
        path.close()
        c.drawPath(path, fill)
        // Flickering lantern window glow
        val flicker = 0.55f + 0.45f * abs(sin(t * 5.2f))
        fill.color = aColor(Color.rgb(251, 191, 36), alpha, flicker)
        c.drawRoundRect(-r * 0.22f, r * 0.02f, -r * 0.04f, r * 0.22f, r * 0.03f, r * 0.03f, fill)
        c.drawRoundRect(r * 0.16f, r * 0.02f, r * 0.34f, r * 0.22f, r * 0.03f, r * 0.03f, fill)
        // Flying night bats across moon
        stroke.color = aColor(Color.rgb(30, 41, 59), alpha)
        stroke.strokeWidth = r * 0.03f
        for (b in 0..2) {
            val bx = -r * 0.62f + ((t * r * 0.35f + b * r * 0.42f) % (r * 1.3f))
            val by = -r * 0.48f + b * r * 0.12f + sin(t * 6f + b) * r * 0.04f
            val flap = sin(t * 10f + b) * r * 0.05f
            c.drawLine(bx - r * 0.09f, by + flap, bx, by, stroke)
            c.drawLine(bx, by, bx + r * 0.09f, by + flap, stroke)
        }
        drawBanner(c, r, alpha, Color.rgb(30, 41, 59), Color.rgb(226, 232, 240), labelText.ifBlank { "রহস্য ও রাতের গল্প" })
    }

    /** 16. Family Warmth, Mother-Father Love & Heartwarming Story */
    private fun drawFamilyLoveEmotion(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(58, 22, 36), Color.rgb(251, 113, 133))
        // Pulsing warm heart aura behind family
        val pulse = 1f + 0.08f * sin(t * 3.4f)
        fill.color = aColor(Color.rgb(244, 63, 94), alpha, 0.26f)
        c.drawCircle(0f, -r * 0.14f, r * 0.46f * pulse, fill)
        // Glowing stylized heart overhead
        c.save()
        c.translate(0f, -r * 0.34f)
        c.scale(pulse, pulse)
        fill.color = aColor(Color.rgb(251, 113, 133), alpha)
        c.drawCircle(-r * 0.10f, -r * 0.04f, r * 0.12f, fill)
        c.drawCircle(r * 0.10f, -r * 0.04f, r * 0.12f, fill)
        path.reset()
        path.moveTo(-r * 0.21f, r * 0.01f)
        path.lineTo(0f, r * 0.24f)
        path.lineTo(r * 0.21f, r * 0.01f)
        path.close()
        c.drawPath(path, fill)
        c.restore()
        // Parent & child silhouettes standing warmly together
        fill.color = aColor(Color.rgb(254, 243, 199), alpha)
        // Parent left
        c.drawCircle(-r * 0.26f, r * 0.02f, r * 0.11f, fill)
        c.drawRoundRect(-r * 0.38f, r * 0.14f, -r * 0.14f, r * 0.48f, r * 0.08f, r * 0.08f, fill)
        // Parent right
        c.drawCircle(r * 0.26f, r * 0.02f, r * 0.11f, fill)
        c.drawRoundRect(r * 0.14f, r * 0.14f, r * 0.38f, r * 0.48f, r * 0.08f, r * 0.08f, fill)
        // Child center
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(0f, r * 0.14f, r * 0.085f, fill)
        c.drawRoundRect(-r * 0.10f, r * 0.23f, r * 0.10f, r * 0.48f, r * 0.06f, r * 0.06f, fill)
        drawBanner(c, r, alpha, Color.rgb(136, 19, 55), Color.rgb(255, 228, 230), labelText.ifBlank { "পরিবার ও ভালোবাসার গল্প" })
    }

    /** 17. Kids Educational, Classroom & Science Story */
    private fun drawSchoolScienceKid(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(16, 48, 62), Color.rgb(52, 211, 153))
        // Green storybook blackboard with wooden frame
        rect.set(-r * 0.76f, -r * 0.64f, r * 0.76f, r * 0.28f)
        fill.color = aColor(Color.rgb(15, 68, 48), alpha)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = aColor(Color.rgb(217, 119, 6), alpha)
        stroke.strokeWidth = r * 0.036f
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)
        // Orbiting planet/atom rings & glowing idea star inside blackboard
        val orbitX = cos(t * 2.6f) * r * 0.32f
        val orbitY = -r * 0.18f + sin(t * 2.6f) * r * 0.14f
        stroke.color = aColor(Color.rgb(167, 243, 208), alpha, 0.65f)
        stroke.strokeWidth = r * 0.022f
        c.drawOval(-r * 0.38f, -r * 0.36f, r * 0.38f, 0f, stroke)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(0f, -r * 0.18f, r * 0.11f, fill)
        fill.color = aColor(Color.rgb(56, 189, 248), alpha)
        c.drawCircle(orbitX, orbitY, r * 0.06f, fill)
        // Open glowing storybook at base
        fill.color = aColor(Color.rgb(254, 249, 195), alpha)
        c.drawRoundRect(-r * 0.44f, r * 0.26f, -r * 0.02f, r * 0.48f, r * 0.04f, r * 0.04f, fill)
        c.drawRoundRect(r * 0.02f, r * 0.26f, r * 0.44f, r * 0.48f, r * 0.04f, r * 0.04f, fill)
        drawBanner(c, r, alpha, Color.rgb(6, 78, 59), Color.rgb(209, 250, 229), labelText.ifBlank { "শিক্ষা ও বিজ্ঞানের গল্প" })
    }

    /** 18. Golden Paddy Field, Harvest & Bengal Seasons */
    private fun drawFarmHarvestSeason(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(34, 62, 54), Color.rgb(250, 204, 21))
        // Warm morning sun
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.85f)
        c.drawCircle(-r * 0.50f, -r * 0.44f, r * 0.16f, fill)
        // Swaying golden paddy stalks across field
        stroke.strokeWidth = r * 0.032f
        for (i in 0..8) {
            val baseX = -r * 0.72f + i * r * 0.18f
            val sway = sin(t * 2.4f + i * 0.5f) * r * 0.08f
            stroke.color = aColor(Color.rgb(234, 179, 8), alpha)
            c.drawLine(baseX, r * 0.48f, baseX + sway, -r * 0.04f, stroke)
            fill.color = aColor(Color.rgb(253, 224, 71), alpha)
            c.drawOval(baseX + sway - r * 0.05f, -r * 0.14f, baseX + sway + r * 0.07f, r * 0.02f, fill)
        }
        // Flying white cranes in sky
        stroke.color = aColor(Color.WHITE, alpha, 0.85f)
        stroke.strokeWidth = r * 0.024f
        for (b in 0..2) {
            val bx = r * (0.05f + b * 0.24f) + sin(t * 1.5f + b) * r * 0.06f
            val by = -r * (0.42f - b * 0.07f)
            val wing = sin(t * 6f + b) * r * 0.04f
            c.drawLine(bx - r * 0.08f, by + wing, bx, by, stroke)
            c.drawLine(bx, by, bx + r * 0.08f, by + wing, stroke)
        }
        drawBanner(c, r, alpha, Color.rgb(113, 63, 18), Color.rgb(254, 249, 195), labelText.ifBlank { "বাংলার ঋতু ও ফসল" })
    }

    /** 19. Mountain Adventure, Tent & Crackling Campfire */
    private fun drawAdventureMountainCamp(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(15, 28, 52), Color.rgb(251, 146, 60))
        // Twin mountain peaks
        path.reset()
        path.moveTo(-r * 0.88f, r * 0.36f)
        path.lineTo(-r * 0.30f, -r * 0.48f)
        path.lineTo(r * 0.22f, r * 0.36f)
        path.close()
        fill.color = aColor(Color.rgb(30, 58, 92), alpha)
        c.drawPath(path, fill)
        path.reset()
        path.moveTo(-r * 0.10f, r * 0.36f)
        path.lineTo(r * 0.42f, -r * 0.38f)
        path.lineTo(r * 0.88f, r * 0.36f)
        path.close()
        fill.color = aColor(Color.rgb(51, 65, 85), alpha)
        c.drawPath(path, fill)
        // Adventure tent on left
        path.reset()
        path.moveTo(-r * 0.64f, r * 0.46f)
        path.lineTo(-r * 0.36f, r * 0.02f)
        path.lineTo(-r * 0.08f, r * 0.46f)
        path.close()
        fill.color = aColor(Color.rgb(16, 185, 129), alpha)
        c.drawPath(path, fill)
        // Flickering campfire on right
        val flameH = r * (0.28f + 0.08f * abs(sin(t * 7.5f)))
        fill.color = aColor(Color.rgb(249, 115, 22), alpha, 0.30f)
        c.drawCircle(r * 0.36f, r * 0.26f, r * 0.26f, fill)
        path.reset()
        path.moveTo(r * 0.22f, r * 0.44f)
        path.quadTo(r * 0.36f, r * 0.44f - flameH, r * 0.50f, r * 0.44f)
        path.close()
        fill.color = aColor(Color.rgb(249, 115, 22), alpha)
        c.drawPath(path, fill)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(r * 0.36f, r * 0.36f, r * 0.08f, fill)
        drawBanner(c, r, alpha, Color.rgb(124, 45, 18), Color.rgb(255, 237, 213), labelText.ifBlank { "অভিযান ও পাহাড়ের গল্প" })
    }

    /** 20. Wise Judge, Birbal/Gopal Bhar Wit & Scales of Wisdom */
    private fun drawWiseCourtJustice(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawFrame(c, r, alpha, Color.rgb(42, 26, 18), Color.rgb(251, 191, 36))
        // Royal archway frame
        stroke.color = aColor(Color.rgb(245, 158, 11), alpha, 0.65f)
        stroke.strokeWidth = r * 0.032f
        c.drawArc(-r * 0.68f, -r * 0.66f, r * 0.68f, r * 0.32f, 180f, 180f, false, stroke)
        // Glowing wisdom bulb at apex
        val glow = 0.7f + 0.3f * abs(sin(t * 3.5f))
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.28f * glow)
        c.drawCircle(0f, -r * 0.34f, r * 0.24f, fill)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawCircle(0f, -r * 0.34f, r * 0.12f, fill)
        // Balanced animated wisdom scales below
        val tilt = sin(t * 2.0f) * r * 0.05f
        stroke.color = aColor(Color.rgb(254, 243, 199), alpha)
        stroke.strokeWidth = r * 0.034f
        c.drawLine(0f, -r * 0.10f, 0f, r * 0.44f, stroke)
        c.drawLine(-r * 0.44f, r * 0.04f + tilt, r * 0.44f, r * 0.04f - tilt, stroke)
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawArc(-r * 0.58f, r * 0.12f + tilt, -r * 0.30f, r * 0.32f + tilt, 0f, 180f, true, fill)
        c.drawArc(r * 0.30f, r * 0.12f - tilt, r * 0.58f, r * 0.32f - tilt, 0f, 180f, true, fill)
        drawBanner(c, r, alpha, Color.rgb(120, 53, 15), Color.rgb(254, 243, 199), labelText.ifBlank { "বুদ্ধি ও ন্যায়বিচারের গল্প" })
    }
}
