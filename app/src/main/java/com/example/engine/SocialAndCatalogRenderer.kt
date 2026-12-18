package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.TextPaint
import com.example.model.StickerBadgeStyle
import com.example.model.StickerCatalogEntry
import com.example.model.StickerCatalogRegistry
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Renders the 610+ expanded sticker catalog (Social Media Brand Logos, Tactical/News HUD Emblems,
 * and rich thematic animated Scene Backdrops) at 60fps on Android Canvas.
 */
object SocialAndCatalogRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val path = Path()
    private val rectF = RectF()
    private val shaderCache = HashMap<String, LinearGradient>(48)

    private fun cachedGradient(key: String, x0: Float, y0: Float, x1: Float, y1: Float, c0: Int, c1: Int): LinearGradient {
        return shaderCache[key] ?: LinearGradient(x0, y0, x1, y1, c0, c1, Shader.TileMode.CLAMP).also {
            if (shaderCache.size >= 48) shaderCache.clear()
            shaderCache[key] = it
        }
    }

    fun drawRichSceneBackdrop(
        canvas: Canvas,
        w: Int,
        h: Int,
        themeId: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ): Boolean {
        if (!themeId.startsWith("BG_")) return false
        if (DocumentaryDioramaRenderer.drawStoryDiorama(canvas, w, h, themeId, progress, localMs, alpha)) {
            return true
        }
        if (DefenseAeroDioramaRenderer.drawDefenseBackdrop(canvas, w, h, themeId, progress, localMs, alpha)) {
            return true
        }
        if (Eli5DioramaRenderer.drawEli5Backdrop(canvas, w, h, themeId, progress, localMs, alpha)) {
            return true
        }
        if (StoryFableDioramaShapes.drawStorybookBackdrop(canvas, w, h, themeId, progress, localMs, alpha)) {
            return true
        }
        if (FactNewsDioramaShapes.drawFactNewsBackdrop(canvas, w, h, themeId, progress, localMs, alpha)) {
            return true
        }
        if (SoftExplainerDioramaShapes.drawSoftBackdrop(canvas, w, h, themeId, progress, localMs, alpha)) {
            return true
        }
        val t = localMs / 1000f
        val minDim = minOf(w, h).toFloat()

        val (topColor, botColor) = when (themeId) {
            "BG_BREAKING_RED" -> Color.rgb(72, 12, 22) to Color.rgb(18, 6, 10)
            "BG_CYBER_BLUE" -> Color.rgb(10, 42, 74) to Color.rgb(5, 14, 28)
            "BG_HILLS_MIST" -> Color.rgb(12, 58, 44) to Color.rgb(6, 22, 18)
            "BG_BORDER_RADAR" -> Color.rgb(48, 12, 18) to Color.rgb(12, 8, 12)
            "BG_SEARCHLIGHT" -> Color.rgb(12, 24, 46) to Color.rgb(6, 10, 20)
            "BG_MEMORIAL_GOLD" -> Color.rgb(34, 24, 18) to Color.rgb(12, 10, 12)
            "BG_MILITARY_GRID" -> Color.rgb(18, 46, 26) to Color.rgb(8, 18, 12)
            "BG_HIGHWAY_NIGHT" -> Color.rgb(20, 24, 54) to Color.rgb(8, 10, 20)
            "BG_CONSTRUCTION" -> Color.rgb(18, 44, 88) to Color.rgb(10, 18, 36)
            "BG_PRESS_DESK" -> Color.rgb(18, 34, 68) to Color.rgb(8, 14, 28)
            "BG_ISLAMIC_NIGHT" -> Color.rgb(8, 52, 42) to Color.rgb(5, 18, 22)
            "BG_PARLIAMENT_GOLD" -> Color.rgb(24, 34, 66) to Color.rgb(12, 16, 30)
            "BG_STOCK_MATRIX" -> Color.rgb(6, 44, 36) to Color.rgb(6, 16, 22)
            "BG_POWER_GRID" -> Color.rgb(52, 30, 8) to Color.rgb(16, 12, 14)
            "BG_CYCLONE_EYE" -> Color.rgb(12, 38, 68) to Color.rgb(8, 14, 28)
            "BG_RIVER_PADMA" -> Color.rgb(10, 52, 82) to Color.rgb(6, 20, 38)
            "BG_CITY_SUNSET" -> Color.rgb(62, 24, 86) to Color.rgb(14, 12, 28)
            "BG_HOSPITAL_PULSE" -> Color.rgb(58, 10, 26) to Color.rgb(16, 8, 14)
            "BG_COURT_SLATE" -> Color.rgb(28, 32, 42) to Color.rgb(12, 14, 20)
            "BG_VILLAGE_DAWN" -> Color.rgb(18, 56, 34) to Color.rgb(10, 22, 16)
            "BG_SOCIAL_NEON" -> Color.rgb(78, 16, 88) to Color.rgb(12, 18, 44)
            "BG_BUSINESS_TOWER" -> Color.rgb(10, 48, 44) to Color.rgb(6, 18, 26)
            "BG_TECH_CIRCUIT" -> Color.rgb(8, 30, 62) to Color.rgb(5, 12, 26)
            "BG_AI_MATRIX" -> Color.rgb(40, 14, 72) to Color.rgb(8, 12, 30)
            "BG_WATER_OCEAN" -> Color.rgb(8, 60, 92) to Color.rgb(4, 22, 44)
            "BG_FLOOD_STORM" -> Color.rgb(18, 32, 48) to Color.rgb(8, 14, 22)
            "BG_SKY_DAYLIGHT" -> Color.rgb(14, 76, 136) to Color.rgb(12, 34, 68)
            "BG_SKY_AURORA" -> Color.rgb(10, 22, 54) to Color.rgb(6, 10, 24)
            "BG_CRIME_SIREN" -> Color.rgb(58, 10, 24) to Color.rgb(12, 14, 34)
            "BG_BRAWL_IMPACT" -> Color.rgb(66, 16, 16) to Color.rgb(18, 10, 12)
            "BG_PEOPLE_COMMUNITY" -> Color.rgb(24, 28, 68) to Color.rgb(10, 14, 32)
            "BG_MEDICAL_CLEAN" -> Color.rgb(10, 54, 52) to Color.rgb(6, 18, 22)
            "BG_SPORTS_ARENA" -> Color.rgb(12, 58, 34) to Color.rgb(6, 20, 18)
            "BG_GLITCH_VHS" -> Color.rgb(18, 12, 34) to Color.rgb(6, 10, 20)
            "BG_TIME_VORTEX" -> Color.rgb(36, 12, 74) to Color.rgb(6, 16, 42)
            "BG_SPOOKY_HAUNTED" -> Color.rgb(24, 10, 44) to Color.rgb(8, 6, 16)
            "BG_CELEBRATION_PARTY" -> Color.rgb(64, 16, 62) to Color.rgb(18, 12, 36)
            "BG_ARMY_NAVY" -> Color.rgb(14, 42, 32) to Color.rgb(6, 16, 24)
            "BG_COMIC_BURST" -> Color.rgb(66, 24, 14) to Color.rgb(20, 12, 24)
            "BG_STUDIO_DESK" -> Color.rgb(14, 34, 76) to Color.rgb(8, 14, 30)
            "BG_ML_NEURAL" -> Color.rgb(16, 24, 68) to Color.rgb(6, 12, 28)
            "BG_MAP_TACTICAL" -> Color.rgb(12, 34, 48) to Color.rgb(6, 14, 24)
            "BG_MOUNTAIN_NIGHT" -> Color.rgb(10, 32, 36) to Color.rgb(5, 12, 18)
            "BG_HIGHWAY_CONVOY" -> Color.rgb(22, 28, 48) to Color.rgb(8, 12, 22)
            "BG_JUSTICE_SCALE" -> Color.rgb(32, 28, 18) to Color.rgb(10, 12, 18)
            "BG_PATRIOT_SUMMIT" -> Color.rgb(8, 46, 32) to Color.rgb(6, 16, 16)
            "BG_AMBUSH_FOREST" -> Color.rgb(44, 14, 18) to Color.rgb(10, 10, 14)
            "BG_COSMOS_NEBULA" -> Color.rgb(34, 16, 78) to Color.rgb(10, 12, 32)
            "BG_SPACE_ORBIT" -> Color.rgb(5, 9, 22) to Color.rgb(10, 22, 46)
            "BG_GLASS_NAVY_RAYS" -> Color.rgb(9, 24, 59) to Color.rgb(6, 12, 30)
            "BG_DATA_MATRIX_DARK" -> Color.rgb(6, 14, 24) to Color.rgb(4, 10, 16)
            "BG_NIGHT_BORDER_PATROL" -> Color.rgb(8, 16, 30) to Color.rgb(14, 28, 48)
            "BG_SUNRISE_HORIZON_VILLAGE" -> Color.rgb(72, 28, 36) to Color.rgb(22, 16, 34)
            "BG_RADAR_OPS_DARK" -> Color.rgb(5, 24, 20) to Color.rgb(4, 12, 14)
            "BG_NEWS_CLIPPING_DARK" -> Color.rgb(34, 8, 16) to Color.rgb(9, 11, 18)
            "BG_ROAST_FIRE_DARK" -> Color.rgb(68, 10, 20) to Color.rgb(14, 5, 10)
            "BG_FUNNY_COMIC_POP" -> Color.rgb(74, 24, 92) to Color.rgb(20, 12, 46)
            "BG_MEME_NEON_GRID" -> Color.rgb(12, 24, 64) to Color.rgb(18, 8, 38)
            "BG_INFO_CLEAN_SLATE" -> Color.rgb(12, 34, 62) to Color.rgb(7, 15, 28)
            "BG_DOC_ARCHIVE_SEPIA" -> Color.rgb(42, 30, 20) to Color.rgb(14, 11, 10)
            "BG_MOTION_PRISM_2D" -> Color.rgb(14, 24, 68) to Color.rgb(6, 12, 30)
            "BG_WAVE_GRADIENT_2D" -> Color.rgb(58, 16, 82) to Color.rgb(10, 22, 52)
            "BG_KINETIC_STRIPES_2D" -> Color.rgb(44, 14, 28) to Color.rgb(12, 16, 36)
            "BG_PARTICLE_STARFIELD_2D" -> Color.rgb(6, 14, 38) to Color.rgb(4, 8, 18)
            "BG_DUOTONE_STUDIO_2D" -> Color.rgb(10, 46, 62) to Color.rgb(18, 14, 38)
            "BG_LUXURY_GOLD_OBSIDIAN" -> Color.rgb(42, 28, 10) to Color.rgb(10, 8, 8)
            "BG_HOLO_CYBER_AURORA" -> Color.rgb(36, 12, 68) to Color.rgb(6, 22, 46)
            "BG_CINEMA_NOIR_SPOTLIGHT" -> Color.rgb(22, 24, 34) to Color.rgb(5, 6, 10)
            "BG_PODCAST_STUDIO_NEON" -> Color.rgb(44, 14, 62) to Color.rgb(8, 14, 28)
            "BG_DOC_ARCHIVE_ROYAL" -> Color.rgb(26, 20, 46) to Color.rgb(12, 10, 14)
            else -> Color.rgb(20, 24, 48) to Color.rgb(8, 12, 22)
        }

        val tc = applyAlpha(topColor, alpha)
        val bc = applyAlpha(botColor, alpha)
        fillPaint.shader = cachedGradient("bg_${h}_${tc}_${bc}", 0f, 0f, 0f, h.toFloat(), tc, bc)
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        // Moving subtle grid lines
        strokePaint.color = Color.argb((alpha * 0.09f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = 1.5f
        val step = minDim * 0.14f
        val shift = (t * 20f) % step
        var gx = -step + shift
        while (gx < w + step) {
            canvas.drawLine(gx, 0f, gx, h.toFloat(), strokePaint)
            gx += step
        }

        when (themeId) {
            "BG_HILLS_MIST", "BG_VILLAGE_DAWN" -> {
                // Layered Bandarban hill ridges + drifting valley mist
                for (layer in 0..2) {
                    val baseY = h * (0.50f + layer * 0.10f)
                    path.reset()
                    path.moveTo(0f, h.toFloat())
                    path.lineTo(0f, baseY)
                    for (i in 0..6) {
                        val px = (w * i) / 6f
                        val py = baseY - sin(i * 1.15f + layer * 1.3f + t * 0.25f) * (h * 0.08f)
                        path.lineTo(px, py)
                    }
                    path.lineTo(w.toFloat(), h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * (0.28f + layer * 0.14f)).toInt(), 16, 185, 129)
                    canvas.drawPath(path, fillPaint)
                }
            }
            "BG_MEMORIAL_GOLD" -> {
                // Gently rising golden memorial embers
                for (i in 0..7) {
                    val px = w * ((0.12f + i * 0.11f + sin(t + i) * 0.03f) % 1f)
                    val py = h * (0.85f - ((t * 0.14f + i * 0.13f) % 0.72f))
                    fillPaint.color = Color.argb((alpha * 0.45f).toInt(), 251, 191, 36)
                    canvas.drawCircle(px, py, minDim * 0.015f, fillPaint)
                }
            }
            "BG_SEARCHLIGHT" -> {
                // Sweeping rescue searchlight cones
                val sweep = sin(t * 1.8f) * w * 0.26f
                path.reset()
                path.moveTo(w * 0.2f, h * 0.9f)
                path.lineTo(w * 0.35f + sweep, h * 0.1f)
                path.lineTo(w * 0.62f + sweep, h * 0.1f)
                path.close()
                fillPaint.color = Color.argb((alpha * 0.16f).toInt(), 56, 189, 248)
                canvas.drawPath(path, fillPaint)
            }
            "BG_BORDER_RADAR", "BG_MILITARY_GRID", "BG_CYCLONE_EYE" -> {
                val cx = w * 0.5f
                val cy = h * 0.42f
                val radMax = minDim * 0.38f
                strokePaint.color = Color.argb((alpha * 0.28f).toInt(), 239, 68, 68)
                strokePaint.strokeWidth = 2f
                canvas.drawCircle(cx, cy, radMax * 0.48f, strokePaint)
                canvas.drawCircle(cx, cy, radMax, strokePaint)
                val ang = Math.toRadians(((t * 105f) % 360f).toDouble())
                canvas.drawLine(cx, cy, cx + (cos(ang) * radMax).toFloat(), cy + (sin(ang) * radMax).toFloat(), strokePaint)
            }
            "BG_PRESS_DESK" -> {
                // Animated audio equalizer bars in background
                val barCount = 12
                val barW = w / (barCount * 1.8f)
                fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 6, 182, 212)
                for (b in 0 until barCount) {
                    val bh = h * (0.06f + 0.10f * abs(sin(t * 4f + b * 0.7f)))
                    val bx = w * 0.10f + b * (barW * 1.45f)
                    canvas.drawRect(bx, h * 0.56f - bh, bx + barW, h * 0.56f, fillPaint)
                }
            }
            "BG_SOCIAL_NEON" -> {
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 6, 182, 212)
                canvas.drawCircle(w * (0.3f + 0.2f * sin(t)), h * 0.35f, minDim * 0.28f, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 236, 72, 153)
                canvas.drawCircle(w * (0.7f - 0.2f * cos(t)), h * 0.55f, minDim * 0.25f, fillPaint)
            }
            "BG_BUSINESS_TOWER", "BG_STOCK_MATRIX" -> {
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 16, 185, 129)
                for (i in 0..5) {
                    val bw = w * 0.11f
                    val bh = h * (0.18f + 0.14f * abs(sin(t * 1.4f + i * 0.9f)))
                    val bx = w * (0.08f + i * 0.15f)
                    canvas.drawRect(bx, h * 0.72f - bh, bx + bw, h * 0.72f, fillPaint)
                }
            }
            "BG_TECH_CIRCUIT", "BG_AI_MATRIX" -> {
                strokePaint.color = Color.argb((alpha * 0.30f).toInt(), 6, 182, 212)
                strokePaint.strokeWidth = 2.5f
                for (i in 0..4) {
                    val y = h * (0.20f + i * 0.13f)
                    canvas.drawLine(0f, y, w.toFloat(), y, strokePaint)
                    val nodeX = ((w * (0.2f * i) + t * w * 0.22f) % w)
                    fillPaint.color = Color.argb((alpha * 0.45f).toInt(), 56, 189, 248)
                    canvas.drawCircle(nodeX, y, minDim * 0.016f, fillPaint)
                }
            }
            "BG_WATER_OCEAN", "BG_RIVER_PADMA", "BG_FLOOD_STORM" -> {
                for (layer in 0..2) {
                    val baseY = h * (0.54f + layer * 0.09f)
                    path.reset()
                    path.moveTo(0f, h.toFloat())
                    path.lineTo(0f, baseY)
                    for (i in 0..8) {
                        val px = (w * i) / 8f
                        val py = baseY + sin(i * 0.9f + t * (2.6f + layer * 0.5f)) * (minDim * 0.025f)
                        path.lineTo(px, py)
                    }
                    path.lineTo(w.toFloat(), h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * (0.22f + layer * 0.10f)).toInt(), 14, 165, 233)
                    canvas.drawPath(path, fillPaint)
                }
            }
            "BG_SKY_DAYLIGHT", "BG_SKY_AURORA" -> {
                fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 255, 255, 255)
                for (c in 0..3) {
                    val cx = ((w * (0.15f + c * 0.26f) + t * (14f + c * 6f)) % (w * 1.25f)) - w * 0.12f
                    val cy = h * (0.18f + (c % 2) * 0.10f)
                    canvas.drawCircle(cx, cy, minDim * 0.08f, fillPaint)
                    canvas.drawCircle(cx + minDim * 0.06f, cy + minDim * 0.01f, minDim * 0.06f, fillPaint)
                }
            }
            "BG_CRIME_SIREN", "BG_BRAWL_IMPACT" -> {
                val redPhase = (t * 3.5f).toInt() % 2 == 0
                fillPaint.color = Color.argb((alpha * 0.24f).toInt(), if (redPhase) 239 else 37, if (redPhase) 68 else 99, if (redPhase) 68 else 235)
                canvas.drawCircle(w * 0.28f, h * 0.34f, minDim * 0.30f, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.24f).toInt(), if (redPhase) 37 else 239, if (redPhase) 99 else 68, if (redPhase) 235 else 68)
                canvas.drawCircle(w * 0.72f, h * 0.34f, minDim * 0.30f, fillPaint)
            }
            "BG_MEDICAL_CLEAN" -> {
                strokePaint.color = Color.argb((alpha * 0.38f).toInt(), 16, 185, 129)
                strokePaint.strokeWidth = 3f
                val midY = h * 0.45f
                path.reset()
                path.moveTo(0f, midY)
                path.lineTo(w * 0.32f, midY)
                path.lineTo(w * 0.42f, midY - h * 0.10f)
                path.lineTo(w * 0.50f, midY + h * 0.12f)
                path.lineTo(w * 0.58f, midY - h * 0.08f)
                path.lineTo(w * 0.68f, midY)
                path.lineTo(w.toFloat(), midY)
                canvas.drawPath(path, strokePaint)
            }
            "BG_GLITCH_VHS" -> {
                for (i in 0..4) {
                    val gy = ((h * (0.15f + i * 0.17f) + t * 80f) % h)
                    fillPaint.color = Color.argb((alpha * 0.25f).toInt(), if (i % 2 == 0) 0 else 255, if (i % 2 == 0) 242 else 0, if (i % 2 == 0) 234 else 80)
                    canvas.drawRect(0f, gy, w.toFloat(), gy + h * 0.015f, fillPaint)
                }
            }
            "BG_TIME_VORTEX", "BG_ML_NEURAL" -> {
                strokePaint.color = Color.argb((alpha * 0.28f).toInt(), 139, 92, 246)
                strokePaint.strokeWidth = 2.5f
                for (ring in 1..3) {
                    val rad = minDim * (0.14f * ring + 0.03f * sin(t * 3f + ring))
                    canvas.drawCircle(w * 0.5f, h * 0.42f, rad, strokePaint)
                }
            }
            "BG_CELEBRATION_PARTY" -> {
                for (i in 0..8) {
                    val cx = w * ((0.10f + i * 0.10f) % 1f)
                    val cy = h * ((0.12f + t * 0.25f + i * 0.13f) % 0.88f)
                    fillPaint.color = Color.argb((alpha * 0.45f).toInt(), if (i % 2 == 0) 250 else 236, if (i % 2 == 0) 204 else 72, if (i % 2 == 0) 21 else 153)
                    canvas.drawCircle(cx, cy, minDim * 0.018f, fillPaint)
                }
            }
            "BG_SPOOKY_HAUNTED" -> {
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 167, 139, 250)
                for (i in 0..3) {
                    val ox = w * (0.20f + i * 0.22f)
                    val oy = h * (0.35f + 0.08f * sin(t * 2f + i))
                    canvas.drawCircle(ox, oy, minDim * 0.12f, fillPaint)
                }
            }
            "BG_MAP_TACTICAL" -> {
                // Tactical GPS route contour lines + pulsing coordinate crosshairs
                strokePaint.color = Color.argb((alpha * 0.26f).toInt(), 6, 182, 212)
                strokePaint.strokeWidth = 2f
                for (ring in 1..3) {
                    val rad = minDim * (0.16f * ring)
                    canvas.drawCircle(w * 0.5f, h * 0.42f, rad, strokePaint)
                }
                strokePaint.color = Color.argb((alpha * 0.55f).toInt(), 250, 204, 21)
                strokePaint.strokeWidth = 3f
                path.reset()
                path.moveTo(w * 0.16f, h * 0.58f)
                path.quadTo(w * 0.48f, h * 0.26f, w * 0.84f, h * 0.36f)
                canvas.drawPath(path, strokePaint)
            }
            "BG_MOUNTAIN_NIGHT", "BG_AMBUSH_FOREST" -> {
                val rTint = if (themeId == "BG_AMBUSH_FOREST") 239 else 56
                val gTint = if (themeId == "BG_AMBUSH_FOREST") 68 else 189
                val bTint = if (themeId == "BG_AMBUSH_FOREST") 68 else 248
                for (layer in 0..2) {
                    val baseY = h * (0.48f + layer * 0.11f)
                    path.reset()
                    path.moveTo(0f, h.toFloat())
                    path.lineTo(0f, baseY)
                    for (i in 0..5) {
                        val px = (w * i) / 5f
                        val py = baseY - abs(sin(i * 1.4f + layer * 0.9f)) * (h * 0.10f)
                        path.lineTo(px, py)
                    }
                    path.lineTo(w.toFloat(), h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * (0.20f + layer * 0.12f)).toInt(), rTint, gTint, bTint)
                    canvas.drawPath(path, fillPaint)
                }
            }
            "BG_HIGHWAY_CONVOY" -> {
                fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 250, 204, 21)
                val dashShift = ((t * 60f) % (w * 0.25f))
                var dx = -w * 0.25f + dashShift
                while (dx < w * 1.1f) {
                    canvas.drawRect(dx, h * 0.62f, dx + w * 0.12f, h * 0.635f, fillPaint)
                    dx += w * 0.25f
                }
            }
            "BG_JUSTICE_SCALE" -> {
                strokePaint.color = Color.argb((alpha * 0.24f).toInt(), 250, 204, 21)
                strokePaint.strokeWidth = 2.5f
                canvas.drawLine(w * 0.18f, h * 0.30f, w * 0.82f, h * 0.30f, strokePaint)
                canvas.drawLine(w * 0.50f, h * 0.18f, w * 0.50f, h * 0.68f, strokePaint)
            }
            "BG_PATRIOT_SUMMIT" -> {
                fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 225, 29, 72)
                canvas.drawCircle(w * 0.5f, h * 0.40f, minDim * 0.26f, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 16, 185, 129)
                canvas.drawRect(0f, h * 0.64f, w.toFloat(), h * 0.72f, fillPaint)
            }
            "BG_COSMOS_NEBULA" -> {
                // Soft drifting cyan + magenta nebula glows + twinkling explainer stars
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 56, 189, 248)
                canvas.drawCircle(w * (0.26f + 0.08f * sin(t * 0.9f)), h * 0.30f, minDim * 0.34f, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 236, 72, 153)
                canvas.drawCircle(w * (0.76f - 0.08f * cos(t * 0.8f)), h * 0.56f, minDim * 0.30f, fillPaint)
                for (i in 0..9) {
                    val sx = w * ((0.09f + i * 0.095f) % 1f)
                    val sy = h * ((0.12f + (i * 0.17f) % 0.68f))
                    val tw = 0.35f + 0.65f * abs(sin(t * 2.5f + i * 0.9f))
                    fillPaint.color = Color.argb((alpha * 0.65f * tw).toInt(), 255, 255, 255)
                    canvas.drawCircle(sx, sy, minDim * (0.005f + 0.004f * (i % 2)), fillPaint)
                }
            }
            "BG_SPACE_ORBIT" -> {
                // Deep starfield + curved lower planetary horizon orbital arcs
                for (i in 0..11) {
                    val sx = w * ((0.06f + i * 0.083f) % 1f)
                    val sy = h * ((0.08f + (i * 0.23f) % 0.62f))
                    val tw = 0.35f + 0.65f * abs(sin(t * 2.1f + i))
                    fillPaint.color = Color.argb((alpha * 0.70f * tw).toInt(), 186, 230, 253)
                    canvas.drawCircle(sx, sy, minDim * 0.006f, fillPaint)
                }
                strokePaint.color = Color.argb((alpha * 0.35f).toInt(), 56, 189, 248)
                strokePaint.strokeWidth = 3f
                rectF.set(-w * 0.35f, h * 0.62f, w * 1.35f, h * 1.48f)
                canvas.drawArc(rectF, 195f, 150f, false, strokePaint)
                strokePaint.color = Color.argb((alpha * 0.20f).toInt(), 250, 204, 21)
                strokePaint.strokeWidth = 2f
                rectF.set(-w * 0.20f, h * 0.72f, w * 1.20f, h * 1.56f)
                canvas.drawArc(rectF, 200f, 140f, false, strokePaint)
            }
            "BG_GLASS_NAVY_RAYS" -> {
                // Sleek royal-navy diagonal studio light beams sweeping across backdrop
                for (b in 0..2) {
                    val shift = sin(t * 0.8f + b * 1.4f) * w * 0.10f
                    path.reset()
                    val bx = w * (0.14f + b * 0.32f) + shift
                    path.moveTo(bx, 0f)
                    path.lineTo(bx + w * 0.16f, 0f)
                    path.lineTo(bx - w * 0.08f, h.toFloat())
                    path.lineTo(bx - w * 0.24f, h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * (0.11f + b * 0.03f)).toInt(), 56, 189, 248)
                    canvas.drawPath(path, fillPaint)
                }
            }
            "BG_DATA_MATRIX_DARK" -> {
                // Dark emerald & cyan compute LED dots pulsing across rows
                val cols = 8
                val rows = 6
                val dx = w / (cols + 1f)
                val dy = (h * 0.72f) / (rows + 1f)
                for (rIdx in 1..rows) {
                    for (cIdx in 1..cols) {
                        val lit = ((rIdx + cIdx + (t * 4f).toInt()) % 4 == 0)
                        fillPaint.color = if (lit) {
                            Color.argb((alpha * 0.36f).toInt(), 16, 185, 129)
                        } else {
                            Color.argb((alpha * 0.10f).toInt(), 56, 189, 248)
                        }
                        canvas.drawCircle(cIdx * dx, h * 0.08f + rIdx * dy, minDim * 0.008f, fillPaint)
                    }
                }
            }
            "BG_NIGHT_BORDER_PATROL" -> {
                // Starry border night sky, crescent moon glow & silhouette horizon houses
                fillPaint.color = Color.argb((alpha * 0.72f).toInt(), 250, 204, 21)
                canvas.drawCircle(w * 0.84f, h * 0.16f, minDim * 0.048f, fillPaint)
                fillPaint.color = applyAlpha(topColor, alpha)
                canvas.drawCircle(w * 0.86f, h * 0.145f, minDim * 0.042f, fillPaint)
                for (i in 0..8) {
                    val tw = 0.4f + 0.6f * abs(sin(t * 2.2f + i))
                    fillPaint.color = Color.argb((alpha * 0.55f * tw).toInt(), 226, 232, 240)
                    canvas.drawCircle(w * ((0.08f + i * 0.10f) % 1f), h * ((0.10f + (i * 0.19f) % 0.35f)), minDim * 0.005f, fillPaint)
                }
                fillPaint.color = Color.argb((alpha * 0.50f).toInt(), 6, 12, 22)
                canvas.drawRect(0f, h * 0.68f, w.toFloat(), h.toFloat(), fillPaint)
                fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 251, 191, 36)
                canvas.drawRect(w * 0.16f, h * 0.62f, w * 0.19f, h * 0.65f, fillPaint)
                canvas.drawRect(w * 0.72f, h * 0.63f, w * 0.75f, h * 0.66f, fillPaint)
            }
            "BG_SUNRISE_HORIZON_VILLAGE" -> {
                // Warm solar halo cresting horizon line
                fillPaint.color = Color.argb((alpha * 0.25f).toInt(), 251, 146, 60)
                canvas.drawCircle(w * 0.5f, h * 0.64f, minDim * 0.32f, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.36f).toInt(), 253, 224, 71)
                canvas.drawCircle(w * 0.5f, h * 0.64f, minDim * 0.16f, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.45f).toInt(), 18, 22, 26)
                canvas.drawRect(0f, h * 0.64f, w.toFloat(), h.toFloat(), fillPaint)
            }
            "BG_RADAR_OPS_DARK" -> {
                val cx = w * 0.5f
                val cy = h * 0.44f
                val maxR = minDim * 0.42f
                strokePaint.color = Color.argb((alpha * 0.24f).toInt(), 16, 185, 129)
                strokePaint.strokeWidth = 2f
                canvas.drawCircle(cx, cy, maxR * 0.4f, strokePaint)
                canvas.drawCircle(cx, cy, maxR * 0.72f, strokePaint)
                canvas.drawCircle(cx, cy, maxR, strokePaint)
                val rad = Math.toRadians(((t * 115f) % 360f).toDouble())
                strokePaint.color = Color.argb((alpha * 0.45f).toInt(), 74, 222, 128)
                canvas.drawLine(cx, cy, cx + (cos(rad) * maxR).toFloat(), cy + (sin(rad) * maxR).toFloat(), strokePaint)
            }
            "BG_NEWS_CLIPPING_DARK" -> {
                // Crimson newsroom kinetic light bars
                for (i in 0..3) {
                    val y = h * (0.18f + i * 0.18f)
                    val xOff = ((t * 48f * (if (i % 2 == 0) 1f else -1f)) % w)
                    fillPaint.color = Color.argb((alpha * 0.12f).toInt(), 225, 29, 72)
                    canvas.drawRect((xOff + w) % w - w * 0.3f, y, (xOff + w) % w + w * 0.3f, y + h * 0.018f, fillPaint)
                }
            }
            "BG_ROAST_FIRE_DARK" -> {
                // Rising ember sparks + blazing crimson/orange floor glow
                fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 225, 29, 72)
                canvas.drawCircle(w * 0.5f, h * 0.78f, minDim * 0.42f, fillPaint)
                for (i in 0..8) {
                    val px = w * ((0.08f + i * 0.11f + sin(t * 2f + i) * 0.04f) % 1f)
                    val py = h * (0.90f - ((t * 0.24f + i * 0.11f) % 0.78f))
                    fillPaint.color = Color.argb((alpha * 0.65f).toInt(), if (i % 2 == 0) 251 else 250, if (i % 2 == 0) 146 else 204, if (i % 2 == 0) 60 else 21)
                    canvas.drawCircle(px, py, minDim * (0.008f + 0.005f * (i % 2)), fillPaint)
                }
            }
            "BG_FUNNY_COMIC_POP" -> {
                // Pop-art halftone polka dots + sunburst rings
                val cols = 6
                val rows = 5
                val dx = w / (cols + 1f)
                val dy = h / (rows + 1f)
                for (rIdx in 1..rows) {
                    for (cIdx in 1..cols) {
                        val pop = 0.7f + 0.3f * abs(sin(t * 3f + rIdx + cIdx))
                        fillPaint.color = Color.argb((alpha * 0.16f).toInt(), if ((rIdx + cIdx) % 2 == 0) 250 else 236, if ((rIdx + cIdx) % 2 == 0) 204 else 72, if ((rIdx + cIdx) % 2 == 0) 21 else 153)
                        canvas.drawCircle(cIdx * dx, rIdx * dy, minDim * 0.022f * pop, fillPaint)
                    }
                }
            }
            "BG_MEME_NEON_GRID" -> {
                // Synthwave neon horizon + cyan/magenta speed rings
                strokePaint.color = Color.argb((alpha * 0.26f).toInt(), 6, 182, 212)
                strokePaint.strokeWidth = 2f
                val hy = h * 0.66f
                canvas.drawLine(0f, hy, w.toFloat(), hy, strokePaint)
                for (i in 0..5) {
                    val y = hy + (h - hy) * ((i / 5f + (t * 0.35f) % 0.2f).coerceIn(0f, 1f))
                    canvas.drawLine(0f, y, w.toFloat(), y, strokePaint)
                }
                fillPaint.color = Color.argb((alpha * 0.20f).toInt(), 236, 72, 153)
                canvas.drawCircle(w * 0.5f, h * 0.36f, minDim * 0.26f, fillPaint)
            }
            "BG_INFO_CLEAN_SLATE" -> {
                // Minimal modern explainer radial node sweep
                strokePaint.color = Color.argb((alpha * 0.22f).toInt(), 56, 189, 248)
                strokePaint.strokeWidth = 2f
                canvas.drawCircle(w * 0.5f, h * 0.40f, minDim * (0.28f + 0.03f * sin(t * 2.2f)), strokePaint)
                fillPaint.color = Color.argb((alpha * 0.12f).toInt(), 16, 185, 129)
                canvas.drawCircle(w * 0.22f, h * 0.24f, minDim * 0.18f, fillPaint)
                canvas.drawCircle(w * 0.80f, h * 0.58f, minDim * 0.20f, fillPaint)
            }
            "BG_DOC_ARCHIVE_SEPIA" -> {
                // Vintage film grain scanlines + warm archival spotlight
                fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 217, 119, 6)
                canvas.drawCircle(w * 0.5f, h * 0.42f, minDim * 0.34f, fillPaint)
                strokePaint.color = Color.argb((alpha * 0.14f).toInt(), 245, 158, 11)
                strokePaint.strokeWidth = 1.5f
                val filmOffset = (t * 40f) % (h * 0.14f)
                var fy = filmOffset
                while (fy < h) {
                    canvas.drawLine(0f, fy, w.toFloat(), fy, strokePaint)
                    fy += h * 0.14f
                }
            }
            "BG_MOTION_PRISM_2D" -> {
                strokePaint.color = Color.argb((alpha * 0.30f).toInt(), 56, 189, 248)
                strokePaint.strokeWidth = 2.5f
                for (i in 0..4) {
                    val cx = w * ((0.18f + i * 0.18f + 0.04f * sin(t + i)) % 1f)
                    val cy = h * ((0.20f + (i * 0.15f) + 0.04f * cos(t * 1.2f + i)) % 0.80f)
                    val rad = minDim * (0.07f + 0.02f * (i % 2))
                    path.reset()
                    for (k in 0..2) {
                        val a = t * 1.1f + i + k * (2.0 * PI / 3.0)
                        val px = cx + (cos(a) * rad).toFloat()
                        val py = cy + (sin(a) * rad).toFloat()
                        if (k == 0) path.moveTo(px, py) else path.lineTo(px, py)
                    }
                    path.close()
                    canvas.drawPath(path, strokePaint)
                }
            }
            "BG_WAVE_GRADIENT_2D" -> {
                for (layer in 0..3) {
                    val baseY = h * (0.36f + layer * 0.12f)
                    path.reset()
                    path.moveTo(0f, h.toFloat())
                    path.lineTo(0f, baseY)
                    for (i in 0..10) {
                        val px = (w * i) / 10f
                        val py = baseY + sin(i * 0.8f + t * (1.8f + layer * 0.4f)) * (minDim * 0.04f)
                        path.lineTo(px, py)
                    }
                    path.lineTo(w.toFloat(), h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * (0.14f + layer * 0.04f)).toInt(), if (layer % 2 == 0) 236 else 56, if (layer % 2 == 0) 72 else 189, if (layer % 2 == 0) 153 else 248)
                    canvas.drawPath(path, fillPaint)
                }
            }
            "BG_KINETIC_STRIPES_2D" -> {
                val band = w * 0.22f
                val off = (t * w * 0.18f) % band
                for (i in -2..6) {
                    val bx = i * band + off
                    path.reset()
                    path.moveTo(bx, 0f)
                    path.lineTo(bx + band * 0.42f, 0f)
                    path.lineTo(bx - w * 0.18f + band * 0.42f, h.toFloat())
                    path.lineTo(bx - w * 0.18f, h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * 0.11f).toInt(), 250, 204, 21)
                    canvas.drawPath(path, fillPaint)
                }
            }
            "BG_PARTICLE_STARFIELD_2D" -> {
                val cx = w * 0.5f
                val cy = h * 0.44f
                for (i in 0..15) {
                    val ang = i * (2.0 * PI / 16.0) + t * 0.15
                    val frac = ((t * 0.45f + i * 0.0625f) % 1f)
                    val dist = frac * minDim * 0.62f
                    fillPaint.color = Color.argb((alpha * (0.35f + 0.6f * frac)).toInt(), if (i % 2 == 0) 56 else 250, if (i % 2 == 0) 189 else 204, if (i % 2 == 0) 248 else 21)
                    canvas.drawCircle(cx + (cos(ang) * dist).toFloat(), cy + (sin(ang) * dist).toFloat(), minDim * (0.005f + 0.010f * frac), fillPaint)
                }
            }
            "BG_DUOTONE_STUDIO_2D" -> {
                val rad1 = minDim * (0.30f + 0.04f * sin(t * 2.5f))
                fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 6, 182, 212)
                canvas.drawCircle(w * 0.30f, h * 0.36f, rad1, fillPaint)
                fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 236, 72, 153)
                canvas.drawCircle(w * 0.70f, h * 0.50f, rad1 * 0.9f, fillPaint)
            }
            "BG_LUXURY_GOLD_OBSIDIAN" -> {
                fillPaint.color = Color.argb((alpha * 0.18f).toInt(), 245, 158, 11)
                canvas.drawCircle(w * 0.5f, h * 0.38f, minDim * 0.34f, fillPaint)
                for (i in 0..7) {
                    val bx = w * ((0.10f + i * 0.12f + 0.03f * sin(t * 1.3f + i)) % 1f)
                    val by = h * (0.85f - ((t * 0.16f + i * 0.12f) % 0.72f))
                    fillPaint.color = Color.argb((alpha * 0.45f).toInt(), 253, 224, 71)
                    canvas.drawCircle(bx, by, minDim * (0.010f + 0.008f * (i % 3)), fillPaint)
                }
            }
            "BG_HOLO_CYBER_AURORA" -> {
                for (layer in 0..2) {
                    val baseY = h * (0.28f + layer * 0.14f)
                    path.reset()
                    path.moveTo(0f, baseY)
                    for (i in 0..8) {
                        val px = (w * i) / 8f
                        val py = baseY + sin(i * 0.9f + t * (1.5f + layer * 0.4f)) * (h * 0.07f)
                        path.lineTo(px, py)
                    }
                    strokePaint.color = Color.argb((alpha * 0.30f).toInt(), if (layer % 2 == 0) 56 else 236, if (layer % 2 == 0) 189 else 72, if (layer % 2 == 0) 248 else 153)
                    strokePaint.strokeWidth = minDim * 0.025f
                    canvas.drawPath(path, strokePaint)
                }
            }
            "BG_CINEMA_NOIR_SPOTLIGHT" -> {
                val sway = sin(t * 1.1f) * w * 0.14f
                path.reset()
                path.moveTo(w * 0.12f, 0f)
                path.lineTo(w * 0.38f + sway, h.toFloat())
                path.lineTo(w * 0.62f + sway, h.toFloat())
                path.close()
                fillPaint.color = Color.argb((alpha * 0.15f).toInt(), 255, 255, 255)
                canvas.drawPath(path, fillPaint)
                strokePaint.color = Color.argb((alpha * 0.22f).toInt(), 250, 204, 21)
                strokePaint.strokeWidth = 2f
                canvas.drawCircle(w * 0.5f, h * 0.42f, minDim * 0.30f, strokePaint)
            }
            "BG_PODCAST_STUDIO_NEON" -> {
                val bars = 14
                val bw = w / (bars * 1.7f)
                fillPaint.color = Color.argb((alpha * 0.22f).toInt(), 236, 72, 153)
                for (b in 0 until bars) {
                    val bh = h * (0.05f + 0.11f * abs(sin(t * 4.5f + b * 0.65f)))
                    val bx = w * 0.08f + b * (bw * 1.48f)
                    canvas.drawRoundRect(bx, h * 0.56f - bh, bx + bw, h * 0.56f + bh * 0.35f, bw * 0.4f, bw * 0.4f, fillPaint)
                }
            }
            "BG_DOC_ARCHIVE_ROYAL" -> {
                strokePaint.color = Color.argb((alpha * 0.28f).toInt(), 250, 204, 21)
                strokePaint.strokeWidth = 2f
                val cx = w * 0.5f
                val cy = h * 0.42f
                canvas.drawCircle(cx, cy, minDim * 0.34f, strokePaint)
                canvas.drawCircle(cx, cy, minDim * 0.22f, strokePaint)
                val rot = t * 0.5f
                canvas.drawLine(cx - cos(rot) * minDim * 0.36f, cy - sin(rot) * minDim * 0.36f, cx + cos(rot) * minDim * 0.36f, cy + sin(rot) * minDim * 0.36f, strokePaint)
            }
            else -> {
                val pulse = 0.10f + 0.05f * sin(progress * PI).toFloat()
                fillPaint.color = Color.argb((alpha * pulse).toInt(), 255, 255, 255)
                canvas.drawCircle(w * 0.5f, h * 0.42f, minDim * 0.28f, fillPaint)
            }
        }
        return true
    }

    fun drawCatalogEntry(
        canvas: Canvas,
        entry: StickerCatalogEntry,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?,
        entityCount: Int = 0
    ) {
        when (entry.badgeStyle) {
            StickerBadgeStyle.SOCIAL_BRAND -> drawSocialBrandSticker(canvas, entry, r, t, alpha, typeface)
            StickerBadgeStyle.SCENE_BACKDROP_TILE -> drawSceneTileSticker(canvas, entry, r, t, alpha, typeface)
            StickerBadgeStyle.CORE_VECTOR -> {
                AnimatedStickerCanvasRenderer.drawStickerCoreOnly(
                    canvas = canvas,
                    kind = entry.baseKind,
                    r = r,
                    t = t,
                    alpha = alpha,
                    labelText = labelText,
                    typeface = typeface,
                    entityCount = entityCount,
                    catalogId = entry.id
                )
            }
            StickerBadgeStyle.HUD_EMBLEM -> {
                val primary = entry.primaryArgb.toInt()
                // Subtle soft ambient stage glow so dark outlines pop on any background without boxy sticker rings or tag pills
                fillPaint.color = applyAlpha(primary, (alpha * 0.14f).toInt())
                canvas.drawCircle(0f, 0f, r * 0.88f, fillPaint)

                // Draw underlying multi-part 2D vector animation crisp and large (borderless)
                canvas.save()
                canvas.scale(0.98f, 0.98f)
                AnimatedStickerCanvasRenderer.drawStickerCoreOnly(
                    canvas = canvas,
                    kind = entry.baseKind,
                    r = r,
                    t = t,
                    alpha = alpha,
                    labelText = labelText,
                    typeface = typeface,
                    entityCount = entityCount,
                    catalogId = entry.id
                )
                canvas.restore()
            }
        }
    }

    private fun drawSceneTileSticker(
        c: Canvas,
        entry: StickerCatalogEntry,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?
    ) {
        val pColor = applyAlpha(entry.primaryArgb.toInt(), alpha)
        val aColor = applyAlpha(entry.accentArgb.toInt(), alpha)
        rectF.set(-r * 0.94f, -r * 0.72f, r * 0.94f, r * 0.72f)
        fillPaint.shader = cachedGradient("tile_${r.toInt()}_${pColor}_${aColor}", -r, -r * 0.7f, r, r * 0.7f, pColor, aColor)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)
        fillPaint.shader = null

        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = r * 0.05f
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, strokePaint)

        c.save()
        c.scale(0.58f, 0.58f)
        AnimatedStickerCanvasRenderer.drawStickerCoreOnly(c, entry.baseKind, r, t, alpha, entry.bnTitle, typeface, catalogId = entry.id)
        c.restore()
    }

    private fun drawSocialBrandSticker(
        c: Canvas,
        entry: StickerCatalogEntry,
        r: Float,
        t: Float,
        alpha: Int,
        typeface: Typeface?
    ) {
        val primary = entry.primaryArgb.toInt()
        val accent = entry.accentArgb.toInt()
        val pulse = 0.95f + 0.06f * sin(t * 5f)
        c.save()
        c.scale(pulse, pulse)

        // Outer neon pulse halo
        fillPaint.color = applyAlpha(primary, (alpha * 0.26f).toInt())
        c.drawCircle(0f, 0f, r * 0.96f, fillPaint)

        // Rounded brand plate
        rectF.set(-r * 0.78f, -r * 0.78f, r * 0.78f, r * 0.78f)
        if (entry.id == "brand_instagram") {
            val c0 = Color.argb(alpha, 245, 133, 41)
            val c1 = Color.argb(alpha, 129, 52, 175)
            fillPaint.shader = cachedGradient("ig_${r.toInt()}_${alpha}", -r * 0.7f, r * 0.7f, r * 0.7f, -r * 0.7f, c0, c1)
            c.drawRoundRect(rectF, r * 0.34f, r * 0.34f, fillPaint)
            fillPaint.shader = null
        } else {
            fillPaint.color = applyAlpha(primary, alpha)
            c.drawRoundRect(rectF, r * 0.34f, r * 0.34f, fillPaint)
        }

        // Crisp border
        strokePaint.color = applyAlpha(accent, (alpha * 0.75f).toInt())
        strokePaint.strokeWidth = r * 0.05f
        c.drawRoundRect(rectF, r * 0.34f, r * 0.34f, strokePaint)

        // Dedicated crisp vector logo marks for major social platforms
        when (entry.id) {
            "brand_facebook" -> {
                textPaint.typeface = Typeface.DEFAULT_BOLD
                textPaint.color = Color.argb(alpha, 255, 255, 255)
                textPaint.textSize = r * 1.15f
                c.drawText("f", r * 0.06f, r * 0.46f, textPaint)
            }
            "brand_youtube", "brand_watch_time" -> {
                fillPaint.color = Color.argb(alpha, 255, 255, 255)
                path.reset()
                path.moveTo(-r * 0.24f, -r * 0.32f)
                path.lineTo(r * 0.38f, 0f)
                path.lineTo(-r * 0.24f, r * 0.32f)
                path.close()
                c.drawPath(path, fillPaint)
            }
            "brand_instagram" -> {
                strokePaint.color = Color.argb(alpha, 255, 255, 255)
                strokePaint.strokeWidth = r * 0.09f
                rectF.set(-r * 0.44f, -r * 0.44f, r * 0.44f, r * 0.44f)
                c.drawRoundRect(rectF, r * 0.20f, r * 0.20f, strokePaint)
                c.drawCircle(0f, 0f, r * 0.20f, strokePaint)
                fillPaint.color = Color.argb(alpha, 255, 255, 255)
                c.drawCircle(r * 0.28f, -r * 0.28f, r * 0.06f, fillPaint)
            }
            "brand_tiktok" -> {
                // Dual-offset cyan & pink music note
                strokePaint.strokeWidth = r * 0.13f
                strokePaint.color = Color.argb(alpha, 0, 242, 234)
                c.drawLine(r * 0.06f, -r * 0.40f, r * 0.06f, r * 0.28f, strokePaint)
                c.drawCircle(-r * 0.12f, r * 0.28f, r * 0.18f, strokePaint)
                strokePaint.color = Color.argb(alpha, 255, 0, 80)
                c.drawLine(r * 0.12f, -r * 0.36f, r * 0.12f, r * 0.32f, strokePaint)
                c.drawCircle(-r * 0.06f, r * 0.32f, r * 0.18f, strokePaint)
                c.drawLine(r * 0.10f, -r * 0.38f, r * 0.38f, -r * 0.22f, strokePaint)
            }
            "brand_x" -> {
                strokePaint.color = Color.argb(alpha, 255, 255, 255)
                strokePaint.strokeWidth = r * 0.13f
                c.drawLine(-r * 0.38f, -r * 0.38f, r * 0.38f, r * 0.38f, strokePaint)
                c.drawLine(r * 0.38f, -r * 0.38f, -r * 0.38f, r * 0.38f, strokePaint)
            }
            "brand_telegram" -> {
                fillPaint.color = Color.argb(alpha, 255, 255, 255)
                path.reset()
                path.moveTo(-r * 0.42f, r * 0.04f)
                path.lineTo(r * 0.44f, -r * 0.34f)
                path.lineTo(r * 0.20f, r * 0.40f)
                path.lineTo(-r * 0.05f, r * 0.14f)
                path.close()
                c.drawPath(path, fillPaint)
            }
            "brand_whatsapp" -> {
                strokePaint.color = Color.argb(alpha, 255, 255, 255)
                strokePaint.strokeWidth = r * 0.09f
                c.drawCircle(0f, -r * 0.04f, r * 0.42f, strokePaint)
                rectF.set(-r * 0.22f, -r * 0.24f, r * 0.22f, r * 0.20f)
                c.drawArc(rectF, 20f, 150f, false, strokePaint)
            }
            "brand_messenger" -> {
                fillPaint.color = Color.argb(alpha, 255, 255, 255)
                c.drawCircle(0f, -r * 0.04f, r * 0.44f, fillPaint)
                fillPaint.color = applyAlpha(primary, alpha)
                path.reset()
                path.moveTo(-r * 0.24f, r * 0.10f)
                path.lineTo(0f, -r * 0.20f)
                path.lineTo(r * 0.06f, -r * 0.02f)
                path.lineTo(r * 0.26f, -r * 0.16f)
                path.lineTo(0f, r * 0.16f)
                path.lineTo(-r * 0.06f, -r * 0.02f)
                path.close()
                c.drawPath(path, fillPaint)
            }
            "brand_bell" -> {
                fillPaint.color = Color.argb(alpha, 255, 255, 255)
                rectF.set(-r * 0.34f, -r * 0.38f, r * 0.34f, r * 0.32f)
                c.drawArc(rectF, 180f, 180f, true, fillPaint)
                c.drawRect(-r * 0.42f, r * 0.16f, r * 0.42f, r * 0.30f, fillPaint)
                c.drawCircle(0f, r * 0.40f, r * 0.10f, fillPaint)
            }
            "brand_verified" -> {
                fillPaint.color = Color.argb(alpha, 255, 255, 255)
                c.drawCircle(0f, 0f, r * 0.44f, fillPaint)
                strokePaint.color = applyAlpha(primary, alpha)
                strokePaint.strokeWidth = r * 0.11f
                c.drawLine(-r * 0.22f, 0f, -r * 0.04f, r * 0.18f, strokePaint)
                c.drawLine(-r * 0.04f, r * 0.18f, r * 0.24f, -r * 0.18f, strokePaint)
            }
            else -> {
                // Crisp brand typography emblem (IN, bK, NG, VISA, POD, LIVE, etc.)
                textPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
                textPaint.color = applyAlpha(accent, alpha)
                val sym = entry.emblem.ifBlank { entry.title.take(3) }
                textPaint.textSize = when {
                    sym.length <= 2 -> r * 0.64f
                    sym.length <= 3 -> r * 0.46f
                    else -> r * 0.34f
                }
                c.drawText(sym, 0f, textPaint.textSize * 0.36f, textPaint)
            }
        }
        c.restore()
    }

    fun resolveEntry(catalogId: String): StickerCatalogEntry? {
        return if (catalogId.isNotBlank()) StickerCatalogRegistry.findById(catalogId) else null
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val combined = (Color.alpha(argb) * alpha) / 255
        return Color.argb(combined, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
