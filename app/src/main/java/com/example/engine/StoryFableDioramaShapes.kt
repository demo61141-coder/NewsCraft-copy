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
 * 12 Cinematic 2D Animated Storytelling, Moral Fable, Animal/Bird, Folk Tale & Village Life Dioramas
 * PLUS 4 Full-Screen Animated Storybook Backdrops.
 *
 * Designed specifically for Bengali & English stories (e.g. 4 Youths & Treasure Gold moral fable,
 * Thirsty Crow, Hare & Tortoise, Clever Fox, Honest Woodcutter, Royal Folk Tales, Islamic Moral Stories,
 * and Educational Stories) with real character walking cycles, wing flaps, sparkling treasure,
 * swaying lanterns, creeping greed shadows, symbolic poison vapor, falling autumn leaves, and wisdom scrolls.
 *
 * Pre-allocated Paint/Path/RectF objects guarantee zero GC pauses at 30fps preview & MP4 export.
 */
object StoryFableDioramaShapes {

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

    /**
     * Full-screen animated 2D storybook backdrops (zero newsroom radar grids).
     */
    fun drawStorybookBackdrop(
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
            "BG_STORYBOOK_FOREST_DAWN" -> Triple(Color.rgb(16, 48, 56), Color.rgb(9, 26, 28), 0)
            "BG_STORYBOOK_TWILIGHT_MYSTERY" -> Triple(Color.rgb(22, 18, 52), Color.rgb(8, 10, 24), 1)
            "BG_STORYBOOK_VILLAGE_WARM" -> Triple(Color.rgb(58, 30, 22), Color.rgb(18, 14, 24), 2)
            "BG_STORYBOOK_SKY_MEADOW" -> Triple(Color.rgb(20, 68, 114), Color.rgb(14, 48, 42), 3)
            else -> return StorybookExtraDioramaShapes.drawExtraStorybookBackdrop(c, w, h, themeId, localMs, alpha)
        }

        fill.shader = getGradient(h, aColor(topCol, alpha), aColor(botCol, alpha))
        c.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fill)
        fill.shader = null

        // Soft glowing sun / moon orb
        val orbX = when (mode) {
            0 -> w * 0.76f
            1 -> w * 0.78f
            2 -> w * 0.50f
            else -> w * 0.24f
        }
        val orbY = h * (if (mode == 2) 0.30f else 0.20f)
        val orbColor = when (mode) {
            1 -> Color.rgb(226, 232, 240)
            2 -> Color.rgb(251, 146, 60)
            else -> Color.rgb(253, 224, 71)
        }
        fill.color = aColor(orbColor, alpha, 0.16f + 0.04f * sin(t * 2f))
        c.drawCircle(orbX, orbY, minDim * 0.22f, fill)
        fill.color = aColor(orbColor, alpha, 0.36f)
        c.drawCircle(orbX, orbY, minDim * 0.10f, fill)

        // Drifting storybook clouds
        fill.color = aColor(Color.WHITE, alpha, if (mode == 1) 0.09f else 0.14f)
        for (i in 0..3) {
            val cx = ((w * (0.15f + i * 0.28f) + t * (10f + i * 4f)) % (w * 1.28f)) - w * 0.14f
            val cy = h * (0.14f + (i % 3) * 0.07f)
            val cr = minDim * (0.055f + (i % 2) * 0.018f)
            c.drawCircle(cx, cy, cr, fill)
            c.drawCircle(cx + cr * 0.85f, cy + cr * 0.15f, cr * 0.78f, fill)
            c.drawCircle(cx - cr * 0.75f, cy + cr * 0.18f, cr * 0.68f, fill)
        }

        // Rolling layered distant hills
        val hillY1 = h * 0.70f
        path.reset()
        path.moveTo(0f, h.toFloat())
        path.lineTo(0f, hillY1)
        path.quadTo(w * 0.28f, hillY1 - h * 0.08f, w * 0.56f, hillY1 - h * 0.01f)
        path.quadTo(w * 0.82f, hillY1 + h * 0.05f, w.toFloat(), hillY1 - h * 0.05f)
        path.lineTo(w.toFloat(), h.toFloat())
        path.close()
        fill.color = aColor(
            when (mode) {
                1 -> Color.rgb(18, 22, 46)
                2 -> Color.rgb(36, 22, 24)
                else -> Color.rgb(14, 44, 38)
            },
            alpha,
            0.85f
        )
        c.drawPath(path, fill)

        val hillY2 = h * 0.80f
        path.reset()
        path.moveTo(0f, h.toFloat())
        path.lineTo(0f, hillY2 + h * 0.02f)
        path.quadTo(w * 0.35f, hillY2 - h * 0.05f, w * 0.70f, hillY2 + h * 0.02f)
        path.quadTo(w * 0.90f, hillY2 + h * 0.04f, w.toFloat(), hillY2 - h * 0.02f)
        path.lineTo(w.toFloat(), h.toFloat())
        path.close()
        fill.color = aColor(
            when (mode) {
                1 -> Color.rgb(10, 12, 28)
                2 -> Color.rgb(22, 14, 18)
                else -> Color.rgb(8, 28, 24)
            },
            alpha,
            0.94f
        )
        c.drawPath(path, fill)

        // Swaying storybook tree silhouettes along sides
        val sway = sin(t * 1.6f) * (minDim * 0.012f)
        fill.color = aColor(Color.rgb(6, 16, 18), alpha, 0.72f)
        for (ti in 0..3) {
            val tx = if (ti < 2) w * (0.08f + ti * 0.11f) else w * (0.81f + (ti - 2) * 0.11f)
            val ty = h * 0.77f
            val tr = minDim * (0.048f + (ti % 2) * 0.015f)
            c.drawRect(tx - tr * 0.16f, ty - tr * 1.2f, tx + tr * 0.16f, ty + tr * 0.6f, fill)
            c.drawCircle(tx + sway, ty - tr * 1.3f, tr, fill)
            c.drawCircle(tx - tr * 0.55f + sway * 0.7f, ty - tr * 0.9f, tr * 0.72f, fill)
            c.drawCircle(tx + tr * 0.55f + sway * 0.7f, ty - tr * 0.9f, tr * 0.72f, fill)
        }

        // Twinkling fireflies / golden story motes
        val moteCol = if (mode == 1) Color.rgb(192, 132, 252) else Color.rgb(253, 224, 71)
        for (m in 0..9) {
            val mx = w * ((0.10f + m * 0.09f + 0.03f * sin(t * 0.9f + m)) % 0.94f)
            val my = h * (0.24f + ((m * 0.13f + t * 0.035f) % 0.56f))
            val pulse = 0.45f + 0.55f * abs(sin(t * 2.4f + m * 1.1f))
            fill.color = aColor(moteCol, alpha, 0.45f * pulse)
            c.drawCircle(mx, my, minDim * 0.008f * (0.7f + 0.5f * pulse), fill)
        }
        return true
    }

    fun drawStoryFableDiorama(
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
            AnimatedStickerKind.STORY_FABLE_JOURNEY_QUEST -> {
                drawFableJourneyQuest(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_TREASURE_GOLD_FIND -> {
                drawTreasureGoldFind(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_GREED_SHADOW_THOUGHT -> {
                drawGreedShadowThought(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_MARKET_FOOD_ERRAND -> {
                drawMarketFoodErrand(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_CONSPIRACY_WHISPER_PLOT -> {
                drawConspiracyWhisperPlot(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_POISON_BOWL_BETRAYAL -> {
                drawPoisonBowlBetrayal(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_TRAGIC_END_ABANDONED_GOLD -> {
                drawTragicEndAbandonedGold(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL -> {
                drawMoralLessonScroll(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE -> {
                drawForestAnimalFable(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_BIRD_SKY_FABLE -> {
                drawBirdSkyFable(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE -> {
                drawKingPalaceFolktale(c, r, t, alpha, labelText); return true
            }
            AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE -> {
                drawVillageStoryLife(c, r, t, alpha, labelText); return true
            }
            else -> return StorybookExtraDioramaShapes.drawExtraStoryDiorama(c, kind, r, (t * 1000f).toLong(), alpha, labelText)
        }
    }

    private fun drawStoryFrame(
        c: Canvas,
        r: Float,
        alpha: Int,
        skyRgb: Int,
        borderRgb: Int
    ) {
        rect.set(-r * 0.98f, -r * 0.86f, r * 0.98f, r * 0.86f)
        fill.color = aColor(skyRgb, alpha, 0.95f)
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, fill)
        stroke.color = aColor(borderRgb, alpha, 0.78f)
        stroke.strokeWidth = r * 0.028f
        c.drawRoundRect(rect, r * 0.16f, r * 0.16f, stroke)
    }

    private fun drawWalkingTraveler(
        c: Canvas,
        x: Float,
        feetY: Float,
        scale: Float,
        phase: Float,
        bodyRgb: Int,
        cloakRgb: Int,
        alpha: Int
    ) {
        val bob = abs(sin(phase)) * scale * 0.08f
        val stride = sin(phase) * scale * 0.22f
        val y = feetY - bob

        // Soft ground shadow
        fill.color = aColor(Color.BLACK, alpha, 0.30f)
        c.drawOval(x - scale * 0.24f, feetY - scale * 0.04f, x + scale * 0.24f, feetY + scale * 0.06f, fill)

        // Walking legs
        stroke.color = aColor(bodyRgb, alpha)
        stroke.strokeWidth = scale * 0.11f
        c.drawLine(x - scale * 0.05f, y - scale * 0.34f, x - stride, feetY, stroke)
        c.drawLine(x + scale * 0.05f, y - scale * 0.34f, x + stride, feetY, stroke)

        // Flowing traveler tunic/cloak
        path.reset()
        path.moveTo(x - scale * 0.16f, y - scale * 0.72f)
        path.lineTo(x + scale * 0.16f, y - scale * 0.72f)
        path.lineTo(x + scale * 0.22f, y - scale * 0.28f)
        path.lineTo(x - scale * 0.22f, y - scale * 0.28f)
        path.close()
        fill.color = aColor(cloakRgb, alpha)
        c.drawPath(path, fill)

        // Swinging arms
        stroke.color = aColor(bodyRgb, alpha)
        stroke.strokeWidth = scale * 0.09f
        c.drawLine(x - scale * 0.14f, y - scale * 0.66f, x - scale * 0.24f + stride * 0.5f, y - scale * 0.42f, stroke)
        c.drawLine(x + scale * 0.14f, y - scale * 0.66f, x + scale * 0.24f - stride * 0.5f, y - scale * 0.42f, stroke)

        // Head
        fill.color = aColor(bodyRgb, alpha)
        c.drawCircle(x, y - scale * 0.88f, scale * 0.15f, fill)
    }

    private fun drawGoldBar(c: Canvas, cx: Float, cy: Float, w: Float, h: Float, alpha: Int, shine: Float) {
        path.reset()
        path.moveTo(cx - w * 0.50f, cy + h * 0.45f)
        path.lineTo(cx - w * 0.36f, cy - h * 0.45f)
        path.lineTo(cx + w * 0.36f, cy - h * 0.45f)
        path.lineTo(cx + w * 0.50f, cy + h * 0.45f)
        path.close()
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawPath(path, fill)

        path.reset()
        path.moveTo(cx - w * 0.34f, cy - h * 0.40f)
        path.lineTo(cx + w * 0.34f, cy - h * 0.40f)
        path.lineTo(cx + w * 0.22f, cy - h * 0.06f)
        path.lineTo(cx - w * 0.22f, cy - h * 0.06f)
        path.close()
        fill.color = aColor(Color.rgb(254, 240, 138), alpha, (0.75f + 0.25f * shine).coerceIn(0f, 1f))
        c.drawPath(path, fill)
    }

    private fun drawSparkleStar(c: Canvas, cx: Float, cy: Float, rad: Float, alpha: Int, rgb: Int) {
        fill.color = aColor(rgb, alpha)
        path.reset()
        path.moveTo(cx, cy - rad)
        path.lineTo(cx + rad * 0.24f, cy - rad * 0.24f)
        path.lineTo(cx + rad, cy)
        path.lineTo(cx + rad * 0.24f, cy + rad * 0.24f)
        path.lineTo(cx, cy + rad)
        path.lineTo(cx - rad * 0.24f, cy + rad * 0.24f)
        path.lineTo(cx - rad, cy)
        path.lineTo(cx - rad * 0.24f, cy - rad * 0.24f)
        path.close()
        c.drawPath(path, fill)
    }

    private fun drawBannerPill(c: Canvas, r: Float, alpha: Int, bgRgb: Int, textRgb: Int, labelText: String) {
        val clean = labelText.trim().take(24)
        if (clean.isEmpty()) return
        rect.set(-r * 0.88f, r * 0.52f, r * 0.88f, r * 0.80f)
        fill.color = aColor(bgRgb, alpha, 0.94f)
        c.drawRoundRect(rect, r * 0.11f, r * 0.11f, fill)
        text.color = aColor(textRgb, alpha)
        text.textSize = r * 0.15f
        c.drawText(clean, 0f, r * 0.715f, text)
    }

    /** 1. Four Travelers on Winding Path Seeking Treasure */
    private fun drawFableJourneyQuest(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(18, 42, 68), Color.rgb(251, 191, 36))

        // Glowing golden sunrise + gentle rays
        val sunY = -r * 0.34f
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.22f + 0.06f * sin(t * 2.5f))
        c.drawCircle(r * 0.44f, sunY, r * 0.30f, fill)
        fill.color = aColor(Color.rgb(254, 240, 138), alpha, 0.92f)
        c.drawCircle(r * 0.44f, sunY, r * 0.13f, fill)

        // Drifting cloud
        val cloudX = -r * 0.45f + sin(t * 0.7f) * r * 0.12f
        fill.color = aColor(Color.WHITE, alpha, 0.24f)
        c.drawCircle(cloudX, -r * 0.50f, r * 0.13f, fill)
        c.drawCircle(cloudX + r * 0.12f, -r * 0.48f, r * 0.10f, fill)

        // Rolling wilderness meadow & winding dirt trail
        path.reset()
        path.moveTo(-r * 0.96f, r * 0.50f)
        path.lineTo(-r * 0.96f, r * 0.10f)
        path.quadTo(-r * 0.35f, -r * 0.08f, r * 0.25f, r * 0.08f)
        path.quadTo(r * 0.65f, r * 0.16f, r * 0.96f, r * 0.02f)
        path.lineTo(r * 0.96f, r * 0.50f)
        path.close()
        fill.color = aColor(Color.rgb(21, 94, 74), alpha, 0.92f)
        c.drawPath(path, fill)

        // Golden trail ribbon
        path.reset()
        path.moveTo(-r * 0.88f, r * 0.48f)
        path.quadTo(-r * 0.15f, r * 0.20f, r * 0.88f, r * 0.34f)
        stroke.color = aColor(Color.rgb(217, 179, 120), alpha, 0.75f)
        stroke.strokeWidth = r * 0.13f
        c.drawPath(path, stroke)

        // 4 animated walking youths along the path!
        val cloaks = intArrayOf(
            Color.rgb(56, 189, 248),
            Color.rgb(245, 158, 11),
            Color.rgb(167, 139, 250),
            Color.rgb(52, 211, 153)
        )
        for (i in 0..3) {
            val baseX = -r * 0.56f + i * r * 0.34f + sin(t * 1.1f + i) * r * 0.03f
            val feetY = r * (0.40f - i * 0.02f)
            drawWalkingTraveler(
                c = c,
                x = baseX,
                feetY = feetY,
                scale = r * 0.44f,
                phase = t * 5.2f + i * 1.4f,
                bodyRgb = Color.rgb(254, 243, 199),
                cloakRgb = cloaks[i],
                alpha = alpha
            )
        }

        // Distant treasure sparkle ahead
        val sp = 0.6f + 0.4f * abs(sin(t * 4f))
        drawSparkleStar(c, r * 0.76f, r * 0.14f, r * 0.11f * sp, alpha, Color.rgb(253, 224, 71))

        drawBannerPill(c, r, alpha, Color.rgb(30, 58, 95), Color.rgb(254, 240, 138), labelText.ifBlank { "যাত্রা ও গুপ্তধনের সন্ধান" })
    }

    /** 2. Open Treasure Chest & 4 Gleaming Gold Bars in Wilderness Clearing */
    private fun drawTreasureGoldFind(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(14, 38, 34), Color.rgb(250, 204, 21))

        // Radiating golden light beams from treasure
        val glowPulse = 0.85f + 0.15f * sin(t * 3.5f)
        fill.color = aColor(Color.rgb(250, 204, 21), alpha, 0.22f * glowPulse)
        c.drawCircle(0f, -r * 0.04f, r * 0.58f * glowPulse, fill)
        stroke.color = aColor(Color.rgb(254, 240, 138), alpha, 0.38f)
        stroke.strokeWidth = r * 0.03f
        for (i in 0..7) {
            val ang = (i * 45f + t * 18f) * PI.toFloat() / 180f
            c.drawLine(
                cos(ang) * r * 0.26f, -r * 0.06f + sin(ang) * r * 0.22f,
                cos(ang) * r * 0.62f, -r * 0.06f + sin(ang) * r * 0.46f,
                stroke
            )
        }

        // Quiet forest ground mound
        fill.color = aColor(Color.rgb(12, 62, 46), alpha, 0.90f)
        c.drawOval(-r * 0.85f, r * 0.16f, r * 0.85f, r * 0.54f, fill)

        // Wooden treasure chest base
        rect.set(-r * 0.46f, -r * 0.06f, r * 0.46f, r * 0.34f)
        fill.color = aColor(Color.rgb(120, 53, 15), alpha)
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, fill)
        stroke.color = aColor(Color.rgb(251, 191, 36), alpha)
        stroke.strokeWidth = r * 0.032f
        c.drawRoundRect(rect, r * 0.06f, r * 0.06f, stroke)

        // Open lid tilted up
        path.reset()
        path.moveTo(-r * 0.46f, -r * 0.06f)
        path.lineTo(-r * 0.36f, -r * 0.42f)
        path.lineTo(r * 0.36f, -r * 0.42f)
        path.lineTo(r * 0.46f, -r * 0.06f)
        path.close()
        fill.color = aColor(Color.rgb(92, 40, 12), alpha)
        c.drawPath(path, fill)
        c.drawPath(path, stroke)

        // 4 gleaming gold pieces arranged prominently!
        val shine = abs(sin(t * 4.2f))
        drawGoldBar(c, -r * 0.38f, r * 0.24f, r * 0.34f, r * 0.18f, alpha, shine)
        drawGoldBar(c, -r * 0.12f, r * 0.14f, r * 0.34f, r * 0.18f, alpha, 1f - shine)
        drawGoldBar(c, r * 0.14f, r * 0.14f, r * 0.34f, r * 0.18f, alpha, shine)
        drawGoldBar(c, r * 0.38f, r * 0.24f, r * 0.34f, r * 0.18f, alpha, 1f - shine)

        // Animated diamond sparkles
        drawSparkleStar(c, -r * 0.42f, -r * 0.28f, r * 0.11f * (0.6f + 0.4f * shine), alpha, Color.rgb(254, 249, 195))
        drawSparkleStar(c, r * 0.44f, -r * 0.22f, r * 0.12f * (0.6f + 0.4f * (1f - shine)), alpha, Color.rgb(253, 224, 71))
        drawSparkleStar(c, 0f, -r * 0.46f, r * 0.10f * (0.7f + 0.3f * shine), alpha, Color.WHITE)

        drawBannerPill(c, r, alpha, Color.rgb(120, 53, 15), Color.rgb(254, 240, 138), labelText.ifBlank { "স্বর্ণ ও গুপ্তধন আবিষ্কার" })
    }

    /** 3. Greed & Temptation Shadow Taking Over Mind */
    private fun drawGreedShadowThought(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(34, 16, 44), Color.rgb(245, 158, 11))

        // Hypnotic concentric greed aura rings
        for (i in 0..2) {
            val rad = r * (0.24f + ((t * 0.30f + i * 0.33f) % 1f) * 0.56f)
            val fade = 1f - ((rad - r * 0.24f) / (r * 0.56f)).coerceIn(0f, 1f)
            stroke.color = aColor(Color.rgb(245, 158, 11), alpha, 0.45f * fade)
            stroke.strokeWidth = r * 0.025f
            c.drawCircle(0f, -r * 0.16f, rad, stroke)
        }

        // Character silhouette at lower center
        fill.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawCircle(-r * 0.34f, -r * 0.02f, r * 0.16f, fill)
        path.reset()
        path.moveTo(-r * 0.58f, r * 0.48f)
        path.quadTo(-r * 0.34f, r * 0.06f, -r * 0.10f, r * 0.48f)
        path.close()
        c.drawPath(path, fill)

        // Creeping dark shadow silhouette looming behind
        val sway = sin(t * 2.4f) * r * 0.05f
        fill.color = aColor(Color.rgb(153, 27, 27), alpha, 0.34f)
        c.drawCircle(-r * 0.28f + sway, -r * 0.08f, r * 0.22f, fill)

        // Floating thought cloud filled with glowing gold obsession
        val bob = sin(t * 2.8f) * r * 0.04f
        fill.color = aColor(Color.rgb(30, 41, 59), alpha, 0.94f)
        c.drawCircle(-r * 0.04f, -r * 0.12f, r * 0.05f, fill)
        c.drawCircle(r * 0.08f, -r * 0.20f, r * 0.075f, fill)
        rect.set(r * 0.08f, -r * 0.62f + bob, r * 0.78f, -r * 0.04f + bob)
        c.drawRoundRect(rect, r * 0.22f, r * 0.22f, fill)
        stroke.color = aColor(Color.rgb(251, 191, 36), alpha, 0.85f)
        stroke.strokeWidth = r * 0.028f
        c.drawRoundRect(rect, r * 0.22f, r * 0.22f, stroke)

        // Stacked glowing gold bars inside thought bubble
        val shine = abs(sin(t * 3.8f))
        drawGoldBar(c, r * 0.30f, -r * 0.24f + bob, r * 0.28f, r * 0.14f, alpha, shine)
        drawGoldBar(c, r * 0.56f, -r * 0.24f + bob, r * 0.28f, r * 0.14f, alpha, 1f - shine)
        drawGoldBar(c, r * 0.43f, -r * 0.40f + bob, r * 0.28f, r * 0.14f, alpha, shine)

        drawBannerPill(c, r, alpha, Color.rgb(88, 28, 135), Color.rgb(254, 240, 138), labelText.ifBlank { "লোভ ও অন্ধ মোহ" })
    }

    /** 4. Storybook Village Bazaar & Food Basket Errand */
    private fun drawMarketFoodErrand(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(52, 28, 22), Color.rgb(251, 146, 60))

        // Warm bazaar awning stripes at top
        val stripeW = (r * 1.76f) / 6f
        for (i in 0..5) {
            val sx = -r * 0.88f + i * stripeW
            fill.color = aColor(if (i % 2 == 0) Color.rgb(185, 28, 28) else Color.rgb(254, 243, 199), alpha, 0.90f)
            c.drawRect(sx, -r * 0.72f, sx + stripeW, -r * 0.48f, fill)
            c.drawCircle(sx + stripeW * 0.5f, -r * 0.48f, stripeW * 0.5f, fill)
        }

        // Swaying warm lantern
        val swing = sin(t * 2.6f) * r * 0.06f
        stroke.color = aColor(Color.rgb(251, 191, 36), alpha)
        stroke.strokeWidth = r * 0.022f
        c.drawLine(r * 0.56f, -r * 0.48f, r * 0.56f + swing, -r * 0.26f, stroke)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.28f)
        c.drawCircle(r * 0.56f + swing, -r * 0.18f, r * 0.22f, fill)
        fill.color = aColor(Color.rgb(251, 191, 36), alpha)
        c.drawRoundRect(
            r * 0.49f + swing, -r * 0.26f, r * 0.63f + swing, -r * 0.08f,
            r * 0.05f, r * 0.05f, fill
        )

        // Wooden bazaar counter & steaming food basket
        fill.color = aColor(Color.rgb(120, 53, 15), alpha)
        c.drawRoundRect(-r * 0.74f, r * 0.18f, r * 0.18f, r * 0.48f, r * 0.06f, r * 0.06f, fill)

        // Woven food bowl / basket + rising steam curls
        fill.color = aColor(Color.rgb(217, 119, 6), alpha)
        c.drawArc(-r * 0.54f, -r * 0.08f, r * 0.00f, r * 0.28f, 0f, 180f, true, fill)
        fill.color = aColor(Color.rgb(254, 243, 199), alpha)
        c.drawOval(-r * 0.52f, r * 0.02f, -r * 0.02f, r * 0.14f, fill)
        stroke.color = aColor(Color.WHITE, alpha, 0.55f)
        stroke.strokeWidth = r * 0.025f
        for (s in 0..2) {
            val sx = -r * 0.40f + s * r * 0.13f
            val wave = sin(t * 3.5f + s) * r * 0.04f
            c.drawLine(sx, -r * 0.02f, sx + wave, -r * 0.24f, stroke)
        }

        // Animated youth carrying food parcel back
        drawWalkingTraveler(
            c = c,
            x = r * 0.48f + sin(t * 1.4f) * r * 0.08f,
            feetY = r * 0.46f,
            scale = r * 0.52f,
            phase = t * 4.8f,
            bodyRgb = Color.rgb(254, 243, 199),
            cloakRgb = Color.rgb(16, 185, 129),
            alpha = alpha
        )

        drawBannerPill(c, r, alpha, Color.rgb(146, 64, 14), Color.rgb(254, 243, 199), labelText.ifBlank { "বাজার ও খাবার সংগ্রহ" })
    }

    /** 5. Secret Conspiracy / Whispering Plot Silhouettes */
    private fun drawConspiracyWhisperPlot(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(24, 16, 46), Color.rgb(239, 68, 68))

        // Moody crescent moon & dark intrigue glow
        fill.color = aColor(Color.rgb(239, 68, 68), alpha, 0.16f + 0.08f * abs(sin(t * 3f)))
        c.drawCircle(0f, -r * 0.22f, r * 0.44f, fill)

        // Two leaning silhouettes whispering closely together
        val lean = sin(t * 2.6f) * r * 0.025f
        // Left conspirator
        fill.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawCircle(-r * 0.26f + lean, -r * 0.02f, r * 0.14f, fill)
        path.reset()
        path.moveTo(-r * 0.54f, r * 0.48f)
        path.quadTo(-r * 0.28f + lean, r * 0.08f, -r * 0.04f, r * 0.48f)
        path.close()
        c.drawPath(path, fill)

        // Right conspirator leaning inward
        c.drawCircle(r * 0.26f - lean, -r * 0.02f, r * 0.14f, fill)
        path.reset()
        path.moveTo(r * 0.04f, r * 0.48f)
        path.quadTo(r * 0.28f - lean, r * 0.08f, r * 0.54f, r * 0.48f)
        path.close()
        c.drawPath(path, fill)

        // Glowing rim outlines on silhouettes
        stroke.color = aColor(Color.rgb(248, 113, 113), alpha, 0.72f)
        stroke.strokeWidth = r * 0.022f
        c.drawCircle(-r * 0.26f + lean, -r * 0.02f, r * 0.14f, stroke)
        c.drawCircle(r * 0.26f - lean, -r * 0.02f, r * 0.14f, stroke)

        // Jagged dark thought cloud + intrigue bolt overhead
        fill.color = aColor(Color.rgb(55, 18, 38), alpha, 0.94f)
        c.drawOval(-r * 0.42f, -r * 0.68f, r * 0.42f, -r * 0.24f, fill)
        stroke.color = aColor(Color.rgb(251, 191, 36), alpha, 0.85f)
        stroke.strokeWidth = r * 0.025f
        c.drawOval(-r * 0.42f, -r * 0.68f, r * 0.42f, -r * 0.24f, stroke)

        // Symbolic lightning/warning bolt inside plot cloud
        path.reset()
        path.moveTo(r * 0.04f, -r * 0.60f)
        path.lineTo(-r * 0.10f, -r * 0.44f)
        path.lineTo(r * 0.04f, -r * 0.44f)
        path.lineTo(-r * 0.06f, -r * 0.29f)
        stroke.color = aColor(Color.rgb(253, 224, 71), alpha, 0.75f + 0.25f * abs(sin(t * 5f)))
        stroke.strokeWidth = r * 0.042f
        c.drawPath(path, stroke)

        drawBannerPill(c, r, alpha, Color.rgb(127, 29, 29), Color.rgb(254, 226, 226), labelText.ifBlank { "গোপন ষড়যন্ত্র ও পরিকল্পনা" })
    }

    /** 6. Symbolic Poison Phial Dripping Into Meal Bowl (100% Policy-Safe Fable Metaphor) */
    private fun drawPoisonBowlBetrayal(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(14, 30, 26), Color.rgb(74, 222, 128))

        // Tilted glass poison vial at upper right
        c.save()
        c.translate(r * 0.24f, -r * 0.36f)
        c.rotate(-42f + sin(t * 2.5f) * 5f)
        rect.set(-r * 0.14f, -r * 0.22f, r * 0.14f, r * 0.14f)
        fill.color = aColor(Color.rgb(22, 101, 52), alpha, 0.90f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)
        stroke.color = aColor(Color.rgb(134, 239, 172), alpha)
        stroke.strokeWidth = r * 0.025f
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, stroke)
        // Vial neck
        c.drawRect(-r * 0.06f, -r * 0.34f, r * 0.06f, -r * 0.22f, fill)
        c.restore()

        // Animated falling emerald drop from vial into food bowl
        val dropProg = (t * 1.4f) % 1f
        val dropY = -r * 0.18f + dropProg * r * 0.34f
        fill.color = aColor(Color.rgb(74, 222, 128), alpha, 1f - dropProg * 0.3f)
        c.drawCircle(0f, dropY, r * 0.055f, fill)

        // Covered storybook food bowl at bottom center
        fill.color = aColor(Color.rgb(180, 83, 9), alpha)
        c.drawArc(-r * 0.44f, r * 0.00f, r * 0.44f, r * 0.48f, 0f, 180f, true, fill)
        fill.color = aColor(Color.rgb(254, 243, 199), alpha, 0.90f)
        c.drawOval(-r * 0.42f, r * 0.16f, r * 0.42f, r * 0.28f, fill)

        // Rising eerie green vapor swirls above bowl
        stroke.color = aColor(Color.rgb(74, 222, 128), alpha, 0.65f)
        stroke.strokeWidth = r * 0.032f
        for (v in -1..1) {
            val vx = v * r * 0.18f
            val rise = ((t * 0.7f + (v + 1) * 0.33f) % 1f) * r * 0.28f
            val wave = sin(t * 4f + v) * r * 0.05f
            c.drawLine(vx, r * 0.12f - rise * 0.4f, vx + wave, -r * 0.06f - rise, stroke)
        }

        drawBannerPill(c, r, alpha, Color.rgb(20, 83, 45), Color.rgb(187, 247, 208), labelText.ifBlank { "খাবারে বিষ ও গোপন ফাঁদ" })
    }

    /** 7. Poetic Twilight Ending: Abandoned 4 Gold Pieces & Drifting Autumn Leaves (Zero Gore) */
    private fun drawTragicEndAbandonedGold(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(28, 20, 38), Color.rgb(251, 146, 60))

        // Fading dusk sun at horizon
        fill.color = aColor(Color.rgb(251, 146, 60), alpha, 0.24f)
        c.drawCircle(0f, r * 0.08f, r * 0.42f, fill)
        fill.color = aColor(Color.rgb(253, 186, 116), alpha, 0.58f)
        c.drawCircle(0f, r * 0.10f, r * 0.18f, fill)

        // Quiet empty wilderness horizon
        fill.color = aColor(Color.rgb(17, 24, 39), alpha, 0.92f)
        c.drawRect(-r * 0.95f, r * 0.14f, r * 0.95f, r * 0.50f, fill)

        // 4 untouched gold pieces lying abandoned on empty ground
        val dimShine = 0.45f + 0.35f * abs(sin(t * 2.2f))
        drawGoldBar(c, -r * 0.45f, r * 0.34f, r * 0.26f, r * 0.13f, alpha, dimShine)
        drawGoldBar(c, -r * 0.15f, r * 0.30f, r * 0.26f, r * 0.13f, alpha, 1f - dimShine)
        drawGoldBar(c, r * 0.15f, r * 0.30f, r * 0.26f, r * 0.13f, alpha, dimShine)
        drawGoldBar(c, r * 0.45f, r * 0.34f, r * 0.26f, r * 0.13f, alpha, 1f - dimShine)

        // Falling autumn leaves drifting slowly down
        fill.color = aColor(Color.rgb(251, 146, 60), alpha, 0.80f)
        for (l in 0..5) {
            val lp = (t * 0.28f + l * 0.17f) % 1f
            val lx = -r * 0.65f + l * r * 0.26f + sin(t * 2.4f + l) * r * 0.09f
            val ly = -r * 0.70f + lp * r * 1.05f
            c.save()
            c.translate(lx, ly)
            c.rotate(sin(t * 3f + l) * 35f)
            c.drawOval(-r * 0.055f, -r * 0.025f, r * 0.055f, r * 0.025f, fill)
            c.restore()
        }

        // Subtle hourglass silhouette above symbolizing fleeting time & fate
        stroke.color = aColor(Color.rgb(254, 215, 170), alpha, 0.55f)
        stroke.strokeWidth = r * 0.024f
        c.drawLine(-r * 0.14f, -r * 0.56f, r * 0.14f, -r * 0.56f, stroke)
        c.drawLine(-r * 0.14f, -r * 0.22f, r * 0.14f, -r * 0.22f, stroke)
        c.drawLine(-r * 0.12f, -r * 0.56f, r * 0.12f, -r * 0.22f, stroke)
        c.drawLine(r * 0.12f, -r * 0.56f, -r * 0.12f, -r * 0.22f, stroke)

        drawBannerPill(c, r, alpha, Color.rgb(67, 20, 7), Color.rgb(254, 215, 170), labelText.ifBlank { "শূন্য হাত ও পড়ে থাকা সোনা" })
    }

    /** 8. Illuminated Moral Lesson Scroll & Scales of Conscience */
    private fun drawMoralLessonScroll(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(22, 34, 58), Color.rgb(250, 204, 21))

        // Soft golden halo
        fill.color = aColor(Color.rgb(250, 204, 21), alpha, 0.16f + 0.04f * sin(t * 2.5f))
        c.drawCircle(0f, -r * 0.12f, r * 0.62f, fill)

        // Warm parchment scroll body
        rect.set(-r * 0.64f, -r * 0.56f, r * 0.64f, r * 0.36f)
        fill.color = aColor(Color.rgb(254, 243, 199), alpha, 0.96f)
        c.drawRoundRect(rect, r * 0.08f, r * 0.08f, fill)

        // Top & bottom golden scroll rollers
        fill.color = aColor(Color.rgb(217, 119, 6), alpha)
        c.drawRoundRect(-r * 0.74f, -r * 0.64f, r * 0.74f, -r * 0.50f, r * 0.07f, r * 0.07f, fill)
        c.drawRoundRect(-r * 0.74f, r * 0.30f, r * 0.74f, r * 0.44f, r * 0.07f, r * 0.07f, fill)

        // Animated Scales of Conscience drawn on scroll
        val tilt = sin(t * 2.2f) * 8f
        stroke.color = aColor(Color.rgb(120, 53, 15), alpha)
        stroke.strokeWidth = r * 0.035f
        c.drawLine(0f, -r * 0.34f, 0f, r * 0.18f, stroke)
        c.drawLine(-r * 0.22f, r * 0.18f, r * 0.22f, r * 0.18f, stroke)

        c.save()
        c.translate(0f, -r * 0.28f)
        c.rotate(tilt)
        c.drawLine(-r * 0.36f, 0f, r * 0.36f, 0f, stroke)
        // Left & right balance pans
        fill.color = aColor(Color.rgb(16, 185, 129), alpha)
        c.drawArc(-r * 0.48f, r * 0.10f, -r * 0.24f, r * 0.32f, 0f, 180f, true, fill)
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawArc(r * 0.24f, r * 0.10f, r * 0.48f, r * 0.32f, 0f, 180f, true, fill)
        stroke.strokeWidth = r * 0.02f
        c.drawLine(-r * 0.36f, 0f, -r * 0.44f, r * 0.20f, stroke)
        c.drawLine(-r * 0.36f, 0f, -r * 0.28f, r * 0.20f, stroke)
        c.drawLine(r * 0.36f, 0f, r * 0.28f, r * 0.20f, stroke)
        c.drawLine(r * 0.36f, 0f, r * 0.44f, r * 0.20f, stroke)
        c.restore()

        // Wisdom stars
        val sp = 0.65f + 0.35f * abs(sin(t * 3.5f))
        drawSparkleStar(c, -r * 0.46f, -r * 0.40f, r * 0.08f * sp, alpha, Color.rgb(217, 119, 6))
        drawSparkleStar(c, r * 0.46f, -r * 0.40f, r * 0.08f * (1.3f - sp), alpha, Color.rgb(16, 185, 129))

        drawBannerPill(c, r, alpha, Color.rgb(15, 118, 110), Color.rgb(254, 249, 195), labelText.ifBlank { "গল্পের শিক্ষা ও বিবেক" })
    }

    /** 9. Lively Forest & Animal Fable Scene (Lion / Deer / Rabbit / Fox / Tortoise style) */
    private fun drawForestAnimalFable(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(16, 62, 52), Color.rgb(74, 222, 128))

        // Sunbeams through forest canopy
        fill.color = aColor(Color.rgb(254, 240, 138), alpha, 0.22f)
        c.drawCircle(-r * 0.52f, -r * 0.48f, r * 0.24f, fill)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.85f)
        c.drawCircle(-r * 0.52f, -r * 0.48f, r * 0.10f, fill)

        // Swaying leafy trees on left & right
        val sway = sin(t * 2.1f) * r * 0.035f
        fill.color = aColor(Color.rgb(120, 53, 15), alpha)
        c.drawRect(-r * 0.74f, -r * 0.14f, -r * 0.64f, r * 0.36f, fill)
        c.drawRect(r * 0.64f, -r * 0.16f, r * 0.74f, r * 0.36f, fill)
        fill.color = aColor(Color.rgb(22, 163, 74), alpha, 0.90f)
        c.drawCircle(-r * 0.69f + sway, -r * 0.26f, r * 0.22f, fill)
        c.drawCircle(r * 0.69f - sway, -r * 0.28f, r * 0.24f, fill)

        // Lush grass meadow floor
        fill.color = aColor(Color.rgb(21, 128, 61), alpha)
        c.drawOval(-r * 0.96f, r * 0.16f, r * 0.96f, r * 0.62f, fill)

        // Animated forest lion/fox hero on left
        val heroBob = abs(sin(t * 3.8f)) * r * 0.05f
        val hx = -r * 0.26f + sin(t * 1.4f) * r * 0.05f
        val hy = r * 0.20f - heroBob
        // Mane
        fill.color = aColor(Color.rgb(180, 83, 9), alpha)
        c.drawCircle(hx + r * 0.12f, hy - r * 0.18f, r * 0.18f, fill)
        // Body
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawOval(hx - r * 0.22f, hy - r * 0.12f, hx + r * 0.16f, hy + r * 0.14f, fill)
        // Head
        c.drawCircle(hx + r * 0.12f, hy - r * 0.18f, r * 0.12f, fill)
        // Legs
        stroke.color = aColor(Color.rgb(217, 119, 6), alpha)
        stroke.strokeWidth = r * 0.055f
        c.drawLine(hx - r * 0.12f, hy + r * 0.10f, hx - r * 0.14f, r * 0.34f, stroke)
        c.drawLine(hx + r * 0.06f, hy + r * 0.10f, hx + r * 0.08f, r * 0.34f, stroke)

        // Animated hopping white rabbit / deer companion on right
        val hop = abs(sin(t * 5.2f)) * r * 0.14f
        val rx = r * 0.30f - sin(t * 1.6f) * r * 0.06f
        val ry = r * 0.26f - hop
        fill.color = aColor(Color.rgb(248, 250, 252), alpha)
        c.drawOval(rx - r * 0.12f, ry - r * 0.06f, rx + r * 0.12f, ry + r * 0.10f, fill)
        c.drawCircle(rx - r * 0.08f, ry - r * 0.10f, r * 0.085f, fill)
        // Rabbit long ears
        c.drawOval(rx - r * 0.12f, ry - r * 0.28f, rx - r * 0.06f, ry - r * 0.12f, fill)
        c.drawOval(rx - r * 0.06f, ry - r * 0.26f, rx + r * 0.00f, ry - r * 0.12f, fill)

        drawBannerPill(c, r, alpha, Color.rgb(20, 83, 45), Color.rgb(220, 252, 231), labelText.ifBlank { "বন ও পশুর গল্প" })
    }

    /** 10. Animated Birds & Sky Fable (Flapping Wings, Clouds, Branch & Pitcher/Nest) */
    private fun drawBirdSkyFable(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(14, 72, 128), Color.rgb(125, 211, 252))

        // Bright sun & drifting fluffy clouds
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.90f)
        c.drawCircle(r * 0.56f, -r * 0.48f, r * 0.14f, fill)
        fill.color = aColor(Color.WHITE, alpha, 0.32f)
        val cx1 = -r * 0.42f + sin(t * 0.9f) * r * 0.12f
        c.drawCircle(cx1, -r * 0.44f, r * 0.14f, fill)
        c.drawCircle(cx1 + r * 0.13f, -r * 0.42f, r * 0.11f, fill)

        // Tree branch & cozy nest on lower left
        stroke.color = aColor(Color.rgb(120, 53, 15), alpha)
        stroke.strokeWidth = r * 0.07f
        c.drawLine(-r * 0.94f, r * 0.32f, -r * 0.10f, r * 0.22f, stroke)
        fill.color = aColor(Color.rgb(180, 83, 9), alpha)
        c.drawArc(-r * 0.62f, r * 0.08f, -r * 0.24f, r * 0.34f, 0f, 180f, true, fill)

        // Clay water pitcher on lower right (nod to Thirsty Crow fable!)
        fill.color = aColor(Color.rgb(194, 65, 12), alpha)
        c.drawCircle(r * 0.48f, r * 0.28f, r * 0.17f, fill)
        c.drawRect(r * 0.40f, r * 0.04f, r * 0.56f, r * 0.16f, fill)
        fill.color = aColor(Color.rgb(56, 189, 248), alpha, 0.85f)
        c.drawOval(r * 0.40f, r * 0.04f, r * 0.56f, r * 0.09f, fill)

        // Main animated flying bird with smooth wing-flap cycle!
        val bx = sin(t * 1.5f) * r * 0.22f
        val by = -r * 0.14f + sin(t * 4.5f) * r * 0.06f
        val wingLift = sin(t * 9.5f) * r * 0.22f

        // Wing back
        path.reset()
        path.moveTo(bx - r * 0.04f, by)
        path.quadTo(bx - r * 0.24f, by - r * 0.14f - wingLift, bx - r * 0.42f, by - wingLift)
        path.lineTo(bx - r * 0.12f, by + r * 0.06f)
        path.close()
        fill.color = aColor(Color.rgb(30, 41, 59), alpha)
        c.drawPath(path, fill)

        // Bird body & head
        fill.color = aColor(Color.rgb(51, 65, 85), alpha)
        c.drawOval(bx - r * 0.20f, by - r * 0.09f, bx + r * 0.18f, by + r * 0.12f, fill)
        c.drawCircle(bx + r * 0.18f, by - r * 0.06f, r * 0.095f, fill)
        // Golden beak
        path.reset()
        path.moveTo(bx + r * 0.26f, by - r * 0.08f)
        path.lineTo(bx + r * 0.38f, by - r * 0.04f)
        path.lineTo(bx + r * 0.26f, by)
        path.close()
        fill.color = aColor(Color.rgb(251, 191, 36), alpha)
        c.drawPath(path, fill)
        // Wing front
        path.reset()
        path.moveTo(bx + r * 0.02f, by)
        path.quadTo(bx - r * 0.14f, by - r * 0.22f + wingLift * 0.85f, bx - r * 0.34f, by - r * 0.04f + wingLift)
        path.lineTo(bx - r * 0.06f, by + r * 0.08f)
        path.close()
        fill.color = aColor(Color.rgb(15, 23, 42), alpha)
        c.drawPath(path, fill)

        // Second smaller distant gliding bird
        val b2x = -r * 0.44f + ((t * r * 0.28f) % (r * 0.90f))
        val b2y = -r * 0.44f + sin(t * 5f) * r * 0.04f
        stroke.color = aColor(Color.WHITE, alpha, 0.85f)
        stroke.strokeWidth = r * 0.028f
        val flap2 = sin(t * 8f) * r * 0.05f
        c.drawLine(b2x - r * 0.08f, b2y + flap2, b2x, b2y, stroke)
        c.drawLine(b2x, b2y, b2x + r * 0.08f, b2y + flap2, stroke)

        drawBannerPill(c, r, alpha, Color.rgb(12, 74, 110), Color.rgb(224, 242, 254), labelText.ifBlank { "পাখি ও আকাশের গল্প" })
    }

    /** 11. Enchanting Royal Palace & Folk Tale Diorama */
    private fun drawKingPalaceFolktale(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(30, 22, 68), Color.rgb(250, 204, 21))

        // Twinkling royal night stars
        for (i in 0..4) {
            val sx = -r * 0.68f + i * r * 0.34f
            val sy = -r * 0.56f + (i % 2) * r * 0.12f
            val tw = 0.55f + 0.45f * abs(sin(t * 3.2f + i))
            drawSparkleStar(c, sx, sy, r * 0.065f * tw, alpha, Color.rgb(254, 240, 138))
        }

        // Palace main walls & side minarets
        fill.color = aColor(Color.rgb(76, 29, 149), alpha)
        c.drawRect(-r * 0.62f, -r * 0.04f, r * 0.62f, r * 0.44f, fill)
        c.drawRect(-r * 0.74f, -r * 0.24f, -r * 0.52f, r * 0.44f, fill)
        c.drawRect(r * 0.52f, -r * 0.24f, r * 0.74f, r * 0.44f, fill)

        // Golden central & side domes
        fill.color = aColor(Color.rgb(245, 158, 11), alpha)
        c.drawArc(-r * 0.36f, -r * 0.44f, r * 0.36f, r * 0.12f, 180f, 180f, true, fill)
        c.drawArc(-r * 0.76f, -r * 0.40f, -r * 0.50f, -r * 0.12f, 180f, 180f, true, fill)
        c.drawArc(r * 0.50f, -r * 0.40f, r * 0.76f, -r * 0.12f, 180f, 180f, true, fill)

        // Glowing arched palace gate & windows
        val glow = 0.80f + 0.20f * sin(t * 2.8f)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, glow)
        c.drawArc(-r * 0.18f, r * 0.04f, r * 0.18f, r * 0.44f, 180f, 180f, true, fill)
        c.drawRect(-r * 0.18f, r * 0.24f, r * 0.18f, r * 0.44f, fill)
        c.drawCircle(-r * 0.40f, r * 0.18f, r * 0.07f, fill)
        c.drawCircle(r * 0.40f, r * 0.18f, r * 0.07f, fill)

        // Floating royal golden crown emblem overhead
        val crownBob = sin(t * 3.0f) * r * 0.04f
        path.reset()
        path.moveTo(-r * 0.22f, -r * 0.48f + crownBob)
        path.lineTo(-r * 0.26f, -r * 0.68f + crownBob)
        path.lineTo(-r * 0.10f, -r * 0.58f + crownBob)
        path.lineTo(0f, -r * 0.74f + crownBob)
        path.lineTo(r * 0.10f, -r * 0.58f + crownBob)
        path.lineTo(r * 0.26f, -r * 0.68f + crownBob)
        path.lineTo(r * 0.22f, -r * 0.48f + crownBob)
        path.close()
        fill.color = aColor(Color.rgb(253, 224, 71), alpha)
        c.drawPath(path, fill)

        drawBannerPill(c, r, alpha, Color.rgb(88, 28, 135), Color.rgb(254, 240, 138), labelText.ifBlank { "রাজা-রানী ও লোককথা" })
    }

    /** 12. Warm Golden-Hour Bengal Village, Cottages, River Boat & Farmer Story */
    private fun drawVillageStoryLife(c: Canvas, r: Float, t: Float, alpha: Int, labelText: String) {
        drawStoryFrame(c, r, alpha, Color.rgb(66, 36, 26), Color.rgb(251, 191, 36))

        // Warm sunset sun over green Bengal village
        fill.color = aColor(Color.rgb(251, 146, 60), alpha, 0.30f)
        c.drawCircle(0f, -r * 0.24f, r * 0.36f, fill)
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.92f)
        c.drawCircle(0f, -r * 0.24f, r * 0.16f, fill)

        // Green paddy field bank
        fill.color = aColor(Color.rgb(21, 128, 61), alpha, 0.94f)
        c.drawRect(-r * 0.96f, r * 0.04f, r * 0.96f, r * 0.28f, fill)

        // Thatched village cottage on left
        fill.color = aColor(Color.rgb(217, 179, 120), alpha)
        c.drawRect(-r * 0.72f, -r * 0.06f, -r * 0.28f, r * 0.20f, fill)
        path.reset()
        path.moveTo(-r * 0.80f, -r * 0.04f)
        path.lineTo(-r * 0.50f, -r * 0.30f)
        path.lineTo(-r * 0.20f, -r * 0.04f)
        path.close()
        fill.color = aColor(Color.rgb(146, 64, 14), alpha)
        c.drawPath(path, fill)
        // Warm glowing doorway
        fill.color = aColor(Color.rgb(253, 224, 71), alpha, 0.88f)
        c.drawRect(-r * 0.56f, r * 0.04f, -r * 0.44f, r * 0.20f, fill)

        // Shimmering river band + gently gliding wooden boat
        fill.color = aColor(Color.rgb(14, 116, 144), alpha, 0.92f)
        c.drawRect(-r * 0.96f, r * 0.24f, r * 0.96f, r * 0.50f, fill)
        val boatX = r * 0.24f + sin(t * 1.2f) * r * 0.22f
        val boatY = r * 0.34f + sin(t * 3.2f) * r * 0.02f
        path.reset()
        path.moveTo(boatX - r * 0.26f, boatY)
        path.lineTo(boatX + r * 0.26f, boatY)
        path.lineTo(boatX + r * 0.16f, boatY + r * 0.10f)
        path.lineTo(boatX - r * 0.16f, boatY + r * 0.10f)
        path.close()
        fill.color = aColor(Color.rgb(120, 53, 15), alpha)
        c.drawPath(path, fill)
        // White curved sail
        path.reset()
        path.moveTo(boatX, boatY - r * 0.24f)
        path.quadTo(boatX + r * 0.16f, boatY - r * 0.10f, boatX, boatY)
        path.close()
        fill.color = aColor(Color.rgb(254, 243, 199), alpha)
        c.drawPath(path, fill)

        // Walking village character on bank
        drawWalkingTraveler(
            c = c,
            x = r * 0.56f,
            feetY = r * 0.22f,
            scale = r * 0.40f,
            phase = t * 4.2f,
            bodyRgb = Color.rgb(254, 243, 199),
            cloakRgb = Color.rgb(245, 158, 11),
            alpha = alpha
        )

        drawBannerPill(c, r, alpha, Color.rgb(120, 53, 15), Color.rgb(254, 243, 199), labelText.ifBlank { "গ্রামবাংলার গল্প" })
    }
}
