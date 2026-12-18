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
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.StickerCategory
import com.example.model.StickerMotion
import com.example.model.VectorMorphShape
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Pure Canvas 60fps procedural vector animation renderer for 36 A-Z newsroom stickers
 * and animated scene backdrops (0KB offline assets, infinitely sharp at 480p/720p/1080p).
 */
object AnimatedStickerCanvasRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rectF = RectF()
    private val backdropShaderCache = HashMap<Long, LinearGradient>(32)

    private fun getBackdropGradient(h: Int, topCol: Int, botCol: Int): LinearGradient {
        val key = (h.toLong() shl 44) xor (topCol.toLong() shl 22) xor botCol.toLong()
        return backdropShaderCache[key] ?: LinearGradient(
            0f, 0f, 0f, h.toFloat(),
            topCol,
            botCol,
            Shader.TileMode.CLAMP
        ).also {
            if (backdropShaderCache.size >= 48) backdropShaderCache.clear()
            backdropShaderCache[key] = it
        }
    }

    fun drawAnimatedSceneBackdrop(
        canvas: Canvas,
        w: Int,
        h: Int,
        categoryName: String,
        progress: Float,
        localMs: Long,
        alpha: Int
    ) {
        if (categoryName == "BG_CUSTOM_CLEAN_STAGE") {
            fillPaint.shader = getBackdropGradient(
                h = h,
                topCol = applyAlpha(Color.rgb(10, 17, 29), alpha),
                botCol = applyAlpha(Color.rgb(5, 9, 18), alpha)
            )
            canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
            fillPaint.shader = null
            val minD = minOf(w, h).toFloat()
            fillPaint.color = Color.argb((alpha * 0.09f).toInt(), 56, 189, 248)
            canvas.drawCircle(w * 0.5f, h * 0.44f, minD * 0.48f, fillPaint)
            return
        }

        if (DocumentaryAtoZRenderer.drawDocAtoZBackdrop(canvas, w, h, categoryName, progress, localMs, alpha)) {
            return
        }

        if (SocialAndCatalogRenderer.drawRichSceneBackdrop(canvas, w, h, categoryName, progress, localMs, alpha)) {
            return
        }

        val cat = runCatching { StickerCategory.valueOf(categoryName) }.getOrDefault(StickerCategory.PEOPLE_NEWS)
        val t = (localMs / 1000f)

        val (topColor, botColor) = when (cat) {
            StickerCategory.WAR_FIGHT, StickerCategory.CRIME_CONFLICT -> Color.rgb(38, 10, 14) to Color.rgb(12, 8, 12)
            StickerCategory.MILITARY_BORDER -> Color.rgb(18, 46, 26) to Color.rgb(8, 16, 12)
            StickerCategory.HEALTH_RESCUE -> Color.rgb(12, 26, 48) to Color.rgb(8, 12, 24)
            StickerCategory.FAMILY_LIFE -> Color.rgb(34, 24, 18) to Color.rgb(12, 10, 14)
            StickerCategory.SOCIAL_BRANDS, StickerCategory.BACKGROUNDS -> Color.rgb(48, 16, 68) to Color.rgb(12, 16, 36)
            StickerCategory.GOV_CARD -> Color.rgb(16, 30, 64) to Color.rgb(8, 14, 28)
            StickerCategory.ENERGY_INDUSTRY -> Color.rgb(42, 24, 10) to Color.rgb(14, 14, 22)
            StickerCategory.BUSINESS_CORP -> Color.rgb(10, 44, 42) to Color.rgb(8, 18, 28)
            StickerCategory.ISLAMIC_CULTURE -> Color.rgb(8, 48, 40) to Color.rgb(6, 20, 22)
            StickerCategory.MORAL_STORY_2D -> Color.rgb(22, 34, 62) to Color.rgb(12, 46, 38)
            StickerCategory.STORYBOOK_2D -> Color.rgb(26, 28, 56) to Color.rgb(14, 42, 34)
            StickerCategory.FACT_EXPLAINER_2D -> Color.rgb(8, 18, 28) to Color.rgb(4, 9, 14)
            StickerCategory.POLITICAL_EXPLAINER_2D -> Color.rgb(220, 235, 255) to Color.rgb(206, 236, 216)
            StickerCategory.DEFENSE_AVIATION_2D -> Color.rgb(7, 22, 38) to Color.rgb(4, 11, 20)
            StickerCategory.ELI5_EXPLAINER_2D -> Color.rgb(9, 32, 24) to Color.rgb(3, 10, 8)
            StickerCategory.FLAT_VECTOR_2D -> Color.rgb(10, 30, 26) to Color.rgb(4, 12, 12)
            StickerCategory.ADVANCED_2D -> Color.rgb(10, 24, 42) to Color.rgb(4, 10, 18)
            StickerCategory.SVG_VECTOR -> Color.rgb(12, 24, 38) to Color.rgb(5, 11, 20)
            StickerCategory.SOFT_EXPLAINER_2D -> Color.rgb(16, 46, 52) to Color.rgb(8, 22, 26)
            StickerCategory.CIVIC_LAW_SECURITY -> Color.rgb(20, 32, 54) to Color.rgb(10, 16, 28)
            StickerCategory.WORLD_GEO_DIPLOMACY -> Color.rgb(18, 38, 60) to Color.rgb(9, 18, 30)
            StickerCategory.BD_MAP_ADMIN_NEWS -> Color.rgb(8, 36, 44) to Color.rgb(4, 14, 22)
            StickerCategory.DOC_A_TO_Z -> Color.rgb(22, 18, 14) to Color.rgb(8, 10, 18)
            StickerCategory.ECON_SOCIETY_FOOD -> Color.rgb(28, 44, 38) to Color.rgb(12, 20, 18)
            StickerCategory.FORCES_DEFENSE -> Color.rgb(16, 48, 28) to Color.rgb(8, 18, 22)
            StickerCategory.DOODLE_VFX -> Color.rgb(42, 16, 74) to Color.rgb(8, 12, 26)
            StickerCategory.CARTOON_SPOOKY -> Color.rgb(36, 14, 58) to Color.rgb(10, 8, 22)
            StickerCategory.TIME_EVENT -> Color.rgb(28, 20, 72) to Color.rgb(8, 14, 34)
            StickerCategory.SPORTS_EDU -> Color.rgb(14, 38, 72) to Color.rgb(8, 16, 34)
            StickerCategory.AIR_SKY, StickerCategory.WATER_SKY -> Color.rgb(14, 52, 98) to Color.rgb(7, 20, 44)
            StickerCategory.RIVER_BOAT -> Color.rgb(10, 46, 74) to Color.rgb(6, 22, 40)
            StickerCategory.CITY_ROAD -> Color.rgb(18, 26, 48) to Color.rgb(9, 12, 22)
            StickerCategory.HOUSE_NATURE -> Color.rgb(16, 54, 42) to Color.rgb(8, 22, 18)
            StickerCategory.ANIMALS -> Color.rgb(18, 48, 32) to Color.rgb(8, 20, 14)
            StickerCategory.TECH_MONEY -> Color.rgb(10, 28, 52) to Color.rgb(7, 13, 26)
            StickerCategory.PEOPLE_NEWS, StickerCategory.ALERT_SOCIAL, StickerCategory.ALL ->
                Color.rgb(24, 18, 48) to Color.rgb(10, 12, 24)
        }

        fillPaint.shader = getBackdropGradient(
            h = h,
            topCol = applyAlpha(topColor, alpha),
            botCol = applyAlpha(botColor, alpha)
        )
        canvas.drawRect(0f, 0f, w.toFloat(), h.toFloat(), fillPaint)
        fillPaint.shader = null

        val minDim = minOf(w, h).toFloat()

        // Subtle broadcast coordinate micro-grid & depth beam
        strokePaint.color = Color.argb((alpha * 0.08f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = 1.25f
        val step = minDim * 0.14f
        val shift = (t * 18f) % step
        var gx = -step + shift
        while (gx < w + step) {
            canvas.drawLine(gx, 0f, gx, h.toFloat(), strokePaint)
            gx += step
        }
        var gy = step * 0.5f
        strokePaint.color = Color.argb((alpha * 0.05f).toInt(), 255, 255, 255)
        while (gy < h) {
            canvas.drawLine(0f, gy, w.toFloat(), gy, strokePaint)
            gy += step
        }
        // Subtle diagonal broadcast key-light sweep
        val sweepOffset = ((t * 0.16f) % 1.4f - 0.2f) * w
        strokePaint.color = Color.argb((alpha * 0.06f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = minDim * 0.18f
        canvas.drawLine(sweepOffset, 0f, sweepOffset - minDim * 0.45f, h.toFloat(), strokePaint)

        when (cat) {
            StickerCategory.WAR_FIGHT -> {
                // Tactical sweeping radar ring
                val cx = w * 0.5f
                val cy = h * 0.44f
                val maxR = minDim * 0.36f
                strokePaint.color = Color.argb((alpha * 0.25f).toInt(), 239, 68, 68)
                strokePaint.strokeWidth = 2f
                canvas.drawCircle(cx, cy, maxR * 0.55f, strokePaint)
                canvas.drawCircle(cx, cy, maxR, strokePaint)
                val angle = (t * 95f) % 360f
                val rad = Math.toRadians(angle.toDouble())
                canvas.drawLine(cx, cy, cx + (cos(rad) * maxR).toFloat(), cy + (sin(rad) * maxR).toFloat(), strokePaint)
            }
            StickerCategory.RIVER_BOAT -> {
                // Rolling river wave bands
                for (waveIdx in 0..2) {
                    val baseY = h * (0.52f + waveIdx * 0.08f)
                    path.reset()
                    path.moveTo(0f, h.toFloat())
                    path.lineTo(0f, baseY)
                    val segs = 12
                    for (i in 0..segs) {
                        val px = (w * i) / segs.toFloat()
                        val py = baseY + sin(i * 0.9f + t * (2.2f + waveIdx * 0.6f)) * (minDim * 0.022f)
                        path.lineTo(px, py)
                    }
                    path.lineTo(w.toFloat(), h.toFloat())
                    path.close()
                    fillPaint.color = Color.argb((alpha * (0.18f + waveIdx * 0.08f)).toInt(), 56, 189, 248)
                    canvas.drawPath(path, fillPaint)
                }
            }
            StickerCategory.CITY_ROAD -> {
                // Distant city skyline blocks + scrolling road dashes
                fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 6, 10, 18)
                val bWidths = floatArrayOf(0.11f, 0.08f, 0.14f, 0.09f, 0.13f, 0.10f, 0.12f, 0.11f, 0.12f)
                val bHeights = floatArrayOf(0.24f, 0.34f, 0.28f, 0.42f, 0.22f, 0.38f, 0.26f, 0.31f, 0.20f)
                var curX = 0f
                val horizon = h * 0.68f
                for (i in bWidths.indices) {
                    val bw = w * bWidths[i]
                    val bh = h * bHeights[i] * 0.55f
                    canvas.drawRect(curX, horizon - bh, curX + bw - 2f, horizon, fillPaint)
                    curX += bw
                }
                // Moving highway stripes
                fillPaint.color = Color.argb((alpha * 0.40f).toInt(), 250, 204, 21)
                val dashW = w * 0.09f
                val dashGap = w * 0.16f
                var dx = -dashGap + ((t * w * 0.28f) % dashGap)
                while (dx < w) {
                    canvas.drawRect(dx, horizon + h * 0.04f, dx + dashW, horizon + h * 0.055f, fillPaint)
                    dx += dashGap
                }
            }
            StickerCategory.AIR_SKY, StickerCategory.HOUSE_NATURE, StickerCategory.ANIMALS -> {
                // Soft drifting clouds / rolling ground hills
                fillPaint.color = Color.argb((alpha * 0.16f).toInt(), 255, 255, 255)
                for (c in 0..2) {
                    val cx = ((w * (0.2f + c * 0.38f) + t * (16f + c * 8f)) % (w * 1.3f)) - w * 0.15f
                    val cy = h * (0.18f + c * 0.09f)
                    canvas.drawCircle(cx, cy, minDim * 0.07f, fillPaint)
                    canvas.drawCircle(cx + minDim * 0.055f, cy + minDim * 0.01f, minDim * 0.055f, fillPaint)
                }
            }
            StickerCategory.ISLAMIC_CULTURE -> {
                // Soft golden crescent glow + twinkling night stars
                fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 250, 204, 21)
                for (s in 0..4) {
                    val sx = w * (0.14f + s * 0.18f)
                    val sy = h * (0.16f + (s % 2) * 0.10f)
                    val twinkle = 0.6f + 0.4f * abs(sin(t * 2.5f + s))
                    canvas.drawCircle(sx, sy, minDim * 0.012f * twinkle, fillPaint)
                }
            }
            StickerCategory.GOV_CARD, StickerCategory.ENERGY_INDUSTRY -> {
                // Pulsing golden/amber policy & power horizon rings
                val pulseR = minDim * (0.28f + 0.04f * sin(t * 3f))
                strokePaint.color = Color.argb((alpha * 0.22f).toInt(), 245, 158, 11)
                strokePaint.strokeWidth = 2.5f
                canvas.drawCircle(w * 0.5f, h * 0.42f, pulseR, strokePaint)
            }
            else -> {
                // Dynamic radial studio glow sweep
                val beamX = w * (0.3f + 0.4f * (0.5f + 0.5f * sin(t * 1.4f)))
                fillPaint.color = Color.argb((alpha * 0.14f).toInt(), 6, 182, 212)
                canvas.drawCircle(beamX, h * 0.38f, minDim * 0.34f, fillPaint)
            }
        }

        // Subtle zoom energy spotlight & upper/lower broadcast vignette framing
        val pulse = 0.09f + 0.04f * sin(progress * PI).toFloat()
        fillPaint.color = Color.argb((alpha * pulse).toInt(), 255, 255, 255)
        canvas.drawCircle(w * 0.5f, h * 0.40f, minDim * 0.28f, fillPaint)
        fillPaint.color = Color.argb((alpha * 0.26f).toInt(), 2, 4, 10)
        canvas.drawRect(0f, h * 0.86f, w.toFloat(), h.toFloat(), fillPaint)
    }

    fun drawSticker(
        canvas: Canvas,
        kind: AnimatedStickerKind,
        centerX: Float,
        centerY: Float,
        sizePx: Float,
        timeMs: Long,
        motion: StickerMotion,
        alpha: Int = 255,
        applyMotion: Boolean = true,
        labelText: String = kind.bnTitle,
        typeface: Typeface? = null,
        catalogId: String = "",
        entityCount: Int = 0
    ) {
        val t = (timeMs % 60_000L) / 1000f
        var offX = 0f
        var offY = 0f
        var scaleX = 1f
        var scaleY = 1f
        var rotDeg = 0f

        if (applyMotion) {
            when (motion) {
                StickerMotion.FLOAT -> {
                    offY = sin(t * 3.1f) * (sizePx * 0.08f)
                    rotDeg = sin(t * 2.0f) * 3.5f
                }
                StickerMotion.BOUNCE -> {
                    offY = -abs(sin(t * 4.2f)) * (sizePx * 0.12f)
                    val s = 1f + 0.06f * abs(sin(t * 4.2f))
                    scaleX = s
                    scaleY = s
                }
                StickerMotion.PULSE -> {
                    val s = 1f + 0.11f * sin(t * 5.0f)
                    scaleX = s
                    scaleY = s
                }
                StickerMotion.FLY_ACROSS -> {
                    val phase = ((t * 0.42f) % 1f)
                    offX = (-0.28f + 0.56f * phase) * sizePx
                    offY = sin(t * 4.5f) * (sizePx * 0.05f)
                }
                StickerMotion.SHAKE -> {
                    offX = sin(t * 28f) * (sizePx * 0.04f)
                    offY = cos(t * 23f) * (sizePx * 0.03f)
                    rotDeg = sin(t * 19f) * 4.5f
                }
                StickerMotion.POP_SPRING -> {
                    val cycle = (t * 0.85f) % 1f
                    val spring = if (cycle < 0.25f) {
                        val p = cycle / 0.25f
                        0.72f + 0.42f * sin(p * PI.toFloat() * 0.85f)
                    } else {
                        1.0f + 0.04f * sin(t * 5.2f)
                    }
                    scaleX = spring
                    scaleY = spring
                }
                StickerMotion.SPIN_ORBIT -> {
                    offX = cos(t * 3.0f) * (sizePx * 0.045f)
                    offY = sin(t * 3.0f) * (sizePx * 0.045f)
                    rotDeg = sin(t * 2.4f) * 12f
                }
                StickerMotion.SWING_PENDULUM -> {
                    rotDeg = sin(t * 4.4f) * 13f
                    offX = sin(t * 4.4f) * (sizePx * 0.04f)
                }
                StickerMotion.ZOOM_SLAM -> {
                    val phase = (t * 0.65f) % 1f
                    val s = if (phase < 0.18f) 1.24f - (phase / 0.18f) * 0.24f else 1.0f + 0.03f * sin(t * 4f)
                    scaleX = s
                    scaleY = s
                }
                StickerMotion.HEARTBEAT_DOUBLE -> {
                    val beat = (t * 1.4f) % 1f
                    val bump = when {
                        beat < 0.14f -> sin((beat / 0.14f) * PI.toFloat()) * 0.16f
                        beat in 0.20f..0.34f -> sin(((beat - 0.20f) / 0.14f) * PI.toFloat()) * 0.11f
                        else -> 0f
                    }
                    scaleX = 1f + bump
                    scaleY = 1f + bump
                }
                StickerMotion.GLIDE_RISE -> {
                    val p = ((t * 0.55f) % 1f)
                    offY = (1f - p) * (sizePx * 0.10f) - (sizePx * 0.05f)
                    rotDeg = cos(t * 2.5f) * 2.5f
                }
                StickerMotion.WIGGLE_JELLY -> {
                    val sq = sin(t * 6.5f) * 0.10f
                    scaleX = 1f + sq
                    scaleY = 1f - sq * 0.85f
                    rotDeg = cos(t * 6.5f) * 5f
                }
            }
        }

        // Smooth cubic/overshoot entrance settle for clean Motion Graphics cadence (keeps t=0 visible)
        val enterP = if (applyMotion && timeMs in 1L..240L) {
            val p = timeMs / 240f
            val inv = 1f - p
            1f - inv * inv * inv
        } else {
            1f
        }
        val enterScale = 0.88f + 0.12f * enterP
        val effectiveAlpha = (alpha * (0.72f + 0.28f * enterP)).toInt().coerceIn(0, 255)

        val r = sizePx * 0.5f
        canvas.save()
        canvas.translate(centerX + offX, centerY + offY)
        canvas.scale(scaleX * enterScale, scaleY * enterScale)
        if (rotDeg != 0f) canvas.rotate(rotDeg)

        // Subtle studio depth halo so unframed elements read as integrated motion graphics
        if (applyMotion && effectiveAlpha > 20) {
            fillPaint.color = Color.argb((effectiveAlpha * 0.08f).toInt(), 56, 189, 248)
            canvas.drawCircle(0f, 0f, r * 1.12f, fillPaint)
        }

        val catalogEntry = SocialAndCatalogRenderer.resolveEntry(catalogId)
        if (catalogEntry != null) {
            SocialAndCatalogRenderer.drawCatalogEntry(
                canvas = canvas,
                entry = catalogEntry,
                r = r,
                t = t,
                alpha = effectiveAlpha,
                labelText = labelText,
                typeface = typeface,
                entityCount = entityCount
            )
        } else {
            drawStickerCoreOnly(canvas, kind, r, t, effectiveAlpha, labelText, typeface, entityCount, catalogId)
        }

        canvas.restore()
    }

    fun drawStickerCoreOnly(
        canvas: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String = kind.bnTitle,
        typeface: Typeface? = null,
        entityCount: Int = 0,
        catalogId: String = ""
    ) {
        when (kind) {
            AnimatedStickerKind.EXPLOSION -> drawExplosion(canvas, r, t, alpha)
            AnimatedStickerKind.FIGHT_CLASH -> drawFightClash(canvas, r, t, alpha)
            AnimatedStickerKind.TARGET_SCOPE -> drawTargetScope(canvas, r, t, alpha)
            AnimatedStickerKind.MISSILE_ROCKET -> drawMissile(canvas, r, t, alpha)
            AnimatedStickerKind.FIRE_FLAME -> drawFire(canvas, r, t, alpha)
            AnimatedStickerKind.SHIELD_DEFENSE -> drawShield(canvas, r, alpha)
            AnimatedStickerKind.AIRPLANE -> drawAirplane(canvas, r, alpha)
            AnimatedStickerKind.HELICOPTER -> drawHelicopter(canvas, r, t, alpha)
            AnimatedStickerKind.SATELLITE -> drawSatellite(canvas, r, t, alpha)
            AnimatedStickerKind.RIVER_LAUNCH -> drawLaunchFerry(canvas, r, t, alpha)
            AnimatedStickerKind.WOODEN_BOAT -> drawWoodenBoat(canvas, r, t, alpha)
            AnimatedStickerKind.RIVER_WAVES -> drawRiverWaves(canvas, r, t, alpha)
            AnimatedStickerKind.CITY_SKYLINE -> drawCitySkyline(canvas, r, t, alpha)
            AnimatedStickerKind.SPEED_CAR -> drawCar(canvas, r, t, alpha)
            AnimatedStickerKind.CITY_BUS -> drawBus(canvas, r, alpha)
            AnimatedStickerKind.METRO_TRAIN -> drawTrain(canvas, r, alpha)
            AnimatedStickerKind.HIGHWAY_ROAD -> drawHighway(canvas, r, t, alpha)
            AnimatedStickerKind.BRIDGE_ARCH -> drawBridge(canvas, r, alpha)
            AnimatedStickerKind.HOUSE_HOME -> drawModernHouse(canvas, r, alpha)
            AnimatedStickerKind.VILLAGE_HUT -> drawVillageHut(canvas, r, alpha)
            AnimatedStickerKind.HOSPITAL -> drawHospital(canvas, r, t, alpha)
            AnimatedStickerKind.GREEN_TREE -> drawTrees(canvas, r, t, alpha)
            AnimatedStickerKind.SUN_SHINE -> drawSun(canvas, r, t, alpha)
            AnimatedStickerKind.STORM_RAIN -> drawStormRain(canvas, r, t, alpha)
            AnimatedStickerKind.MAN_ANCHOR -> drawReporterMan(canvas, r, t, alpha)
            AnimatedStickerKind.CROWD_PEOPLE -> drawCrowd(canvas, r, t, alpha)
            AnimatedStickerKind.MICROPHONE -> drawMicrophone(canvas, r, t, alpha)
            AnimatedStickerKind.HANDSHAKE -> drawHandshake(canvas, r, alpha)
            AnimatedStickerKind.FLYING_BIRDS -> drawBirds(canvas, r, t, alpha)
            AnimatedStickerKind.SWIMMING_FISH -> drawFish(canvas, r, t, alpha)
            AnimatedStickerKind.WILD_ANIMAL -> drawWildTigerBadge(canvas, r, alpha)
            AnimatedStickerKind.CHART_UP -> drawChartUp(canvas, r, t, alpha)
            AnimatedStickerKind.MONEY_COIN -> drawMoneyCoins(canvas, r, t, alpha)
            AnimatedStickerKind.TECH_CHIP -> drawTechChip(canvas, r, t, alpha)
            AnimatedStickerKind.BREAKING_SIREN -> drawSirenAlert(canvas, r, t, alpha)
            AnimatedStickerKind.SUBSCRIBE_CTA -> drawSubscribeCta(canvas, r, t, alpha)
            AnimatedStickerKind.BROWSER_SEARCH_BAR,
            AnimatedStickerKind.QR_SCAN_CARD,
            AnimatedStickerKind.CHECKLIST_PILLS,
            AnimatedStickerKind.STEP_NUMBER_BADGE,
            AnimatedStickerKind.GRID_MATRIX_COUNTER,
            AnimatedStickerKind.ORBIT_SATELLITE_BEAM,
            AnimatedStickerKind.SERVER_RACK_STREAM,
            AnimatedStickerKind.FILE_TRANSFER_LINK,
            AnimatedStickerKind.IMAGE_RESIZE_FRAME,
            AnimatedStickerKind.VERIFY_APPROVAL_STAMP,
            AnimatedStickerKind.PROS_COMPARISON_ROW,
            AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL,
            AnimatedStickerKind.STAT_QUADRANT_2X2,
            AnimatedStickerKind.CALENDAR_DATE_SPAN,
            AnimatedStickerKind.DIPLOMACY_MULTI_FLAG,
            AnimatedStickerKind.SHIP_GEAR_SCHOLAR -> AnimatedStickerExplainerShapes.drawExplainer(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.DRONE_BORDER_FLEET,
            AnimatedStickerKind.BORDER_COUNTRY_MAP,
            AnimatedStickerKind.DEFENSE_SWEEP_RADAR,
            AnimatedStickerKind.DAWN_TO_NOON_ARC,
            AnimatedStickerKind.THOUGHT_QUESTION_MAN,
            AnimatedStickerKind.MAGNIFY_INSPECT,
            AnimatedStickerKind.INFO_STAMP_TABLE,
            AnimatedStickerKind.SECURITY_GAUGE_DOME,
            AnimatedStickerKind.PEACE_DIPLOMACY,
            AnimatedStickerKind.URGENT_QUESTION_BANNER,
            AnimatedStickerKind.NEWS_CLIPPING_3D,
            AnimatedStickerKind.SPLIT_BORDER_FACEOFF -> AnimatedStickerGeopoliticsShapes.drawGeopolitics(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.ROAST_FIRE_MIC,
            AnimatedStickerKind.MEME_SHOCK_EYES,
            AnimatedStickerKind.LAUGH_LOL_BURST,
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            AnimatedStickerKind.SARCASM_EYEROLL,
            AnimatedStickerKind.CAP_LIE_DETECTOR,
            AnimatedStickerKind.MEGA_TEXT_SLAM,
            AnimatedStickerKind.QUOTE_CALLOUT_BOX,
            AnimatedStickerKind.NUMBER_STAT_POP,
            AnimatedStickerKind.SPOTLIGHT_TROPHY,
            AnimatedStickerKind.BROKEN_HEART_DRAMA,
            AnimatedStickerKind.BRAIN_GENIUS_GLOW -> AnimatedStickerComedyRoastShapes.drawComedyRoastKinetic(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.NEON_RING_PULSE,
            AnimatedStickerKind.LOADING_PROGRESS_BAR,
            AnimatedStickerKind.SUBSCRIBE_BELL_SWING,
            AnimatedStickerKind.THUMBS_UP_POP,
            AnimatedStickerKind.PIN_DROP_MAP,
            AnimatedStickerKind.MAGNET_VIRAL_PULL,
            AnimatedStickerKind.BREAKING_TICKER_CUBE,
            AnimatedStickerKind.STOPWATCH_CHRONO,
            AnimatedStickerKind.WAVE_EQUALIZER_3D,
            AnimatedStickerKind.ROCKET_ORBIT_LOOP,
            AnimatedStickerKind.MAGIC_SPARKLE_STAR,
            AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW,
            AnimatedStickerKind.MEGAPHONE_BLAST_WAVES,
            AnimatedStickerKind.COIN_STACK_GROW,
            AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM,
            AnimatedStickerKind.SOCIAL_SHARE_NETWORK -> AnimatedStickerMotion2DShapes.drawMotion2D(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.GOLD_CROWN_VIP,
            AnimatedStickerKind.CINEMA_CLAPPER_SLATE,
            AnimatedStickerKind.LIVE_STREAM_PULSE,
            AnimatedStickerKind.HOLO_GLOBE_WIRE,
            AnimatedStickerKind.DNA_HELIX_SCIENCE,
            AnimatedStickerKind.CYBER_LOCK_VAULT,
            AnimatedStickerKind.AUDIO_VINYL_SPIN,
            AnimatedStickerKind.PODCAST_STUDIO_MIC,
            AnimatedStickerKind.MEDAL_RIBBON_HONOR,
            AnimatedStickerKind.WEATHER_RADAR_DOPPLER,
            AnimatedStickerKind.CRYPTO_DIAMOND_GEM,
            AnimatedStickerKind.TIMELINE_MILESTONE_ARC,
            AnimatedStickerKind.STARBURST_CALLOUT,
            AnimatedStickerKind.EVIDENCE_POINTER_SCENE,
            AnimatedStickerKind.TALKING_CITIZEN_FIG,
            AnimatedStickerKind.MIGRATION_TRAVEL_ARC -> AnimatedStickerPremiumShapes.drawPremium(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.WORK_TOOLS_PROFESSION,
            AnimatedStickerKind.FOOD_BASKET_RICE,
            AnimatedStickerKind.LETTER_NEWSPAPER_SEAL,
            AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT,
            AnimatedStickerKind.HOUSING_HOME_BLUEPRINT,
            AnimatedStickerKind.ROAST_MIC_SPOTLIGHT -> AnimatedStickerLifestyleRoastShapes.drawLifestyleOrRoast(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.TRAFFIC_CONGESTION_JAM,
            AnimatedStickerKind.CLIMATE_ENVIRONMENT,
            AnimatedStickerKind.CULTURE_HERITAGE_FEST,
            AnimatedStickerKind.PASSPORT_REMITTANCE,
            AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC,
            AnimatedStickerKind.SCAM_CYBER_AWARENESS,
            AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN,
            AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY -> AnimatedStickerDomainExtrasShapes.drawDomainExtra(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.MORAL_CHARACTER_WALK,
            AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER,
            AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER,
            AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            AnimatedStickerKind.HADITH_BOOK_CARD,
            AnimatedStickerKind.MORAL_EXAM_CHECK_CARD,
            AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM,
            AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE,
            AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD -> AnimatedStickerIslamicMoralShapes.drawIslamicMoral(
                c = canvas,
                kind = kind,
                r = r,
                t = t,
                alpha = alpha,
                labelText = labelText,
                typeface = typeface
            )
            AnimatedStickerKind.POL_RALLY_PODIUM_CROWD -> AnimatedStickerPoliticalShapesA.drawRallyPodiumCrowd(canvas, r, t, labelText)
            AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK -> AnimatedStickerPoliticalShapesA.drawMapSovereigntyBlock(canvas, r, t, labelText)
            AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT -> AnimatedStickerPoliticalShapesA.drawSignpostTargetCut(canvas, r, t, labelText)
            AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP -> AnimatedStickerPoliticalShapesA.drawDiplomacyPlaneShip(canvas, r, t, labelText)
            AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF -> AnimatedStickerPoliticalShapesA.drawBorderDroneFaceoff(canvas, r, t, labelText)
            AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF -> AnimatedStickerPoliticalShapesA.drawElectionFactionStandoff(canvas, r, t, labelText)
            AnimatedStickerKind.POL_TWO_PATH_V_FORK -> AnimatedStickerPoliticalShapesA.drawTwoPathVFork(canvas, r, t, labelText)
            AnimatedStickerKind.POL_UNITY_LINEUP_BANNER -> AnimatedStickerPoliticalShapesA.drawUnityLineupBanner(canvas, r, t, labelText)
            AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE -> AnimatedStickerPoliticalShapesB.drawCalendarDateSunrise(canvas, r, t, labelText)
            AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES -> AnimatedStickerPoliticalShapesB.drawMemorialTributeCandles(canvas, r, t, labelText)
            AnimatedStickerKind.POL_WATCHING_EYES_DOME -> AnimatedStickerPoliticalShapesB.drawWatchingEyesDome(canvas, r, t, labelText)
            AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP -> AnimatedStickerPoliticalShapesB.drawHistory3CardsStamp(canvas, r, t, labelText)
            AnimatedStickerKind.POL_TIGER_ROAR_VICTORY -> AnimatedStickerPoliticalShapesB.drawTigerRoarVictory(canvas, r, t, labelText)
            AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH -> AnimatedStickerPoliticalShapesB.drawFactoryRibbonLaunch(canvas, r, t, labelText)
            AnimatedStickerKind.POL_BORDER_GATE_BLOCKED -> AnimatedStickerPoliticalShapesB.drawBorderGateBlocked(canvas, r, t, labelText)
            AnimatedStickerKind.POL_ROAD_BARRIER_STEPS -> AnimatedStickerPoliticalShapesB.drawRoadBarrierSteps(canvas, r, t, labelText)
            AnimatedStickerKind.VECTOR_MORPH_SHAPE -> drawVectorMorphShape(
                canvas = canvas,
                r = r,
                t = t,
                alpha = alpha,
                morphFrom = VectorMorphShape.CIRCLE,
                morphTo = VectorMorphShape.STAR,
                morphSpeed = 1.0f,
                gradient = GradientConfig(preset = GradientPreset.CYBER_NEON_3, animMode = GradientAnimMode.FLOW_SLIDE)
            )
            AnimatedStickerKind.PEN_MOTION_PATH -> drawPenMotionBadge(canvas, r, t, alpha)
            AnimatedStickerKind.BD_DISTRICT_MAP_PIN -> {
                val distById = if (catalogId.isNotBlank()) BangladeshGeoAtlas.findById(catalogId) else null
                val divById = if (catalogId.startsWith("bd_div_")) {
                    val divKey = catalogId.removePrefix("bd_div_").uppercase()
                    BdDivision.entries.firstOrNull { it.name == divKey }
                } else null
                val textMatch = if (distById == null && divById == null) {
                    BangladeshGeoAtlas.findMentionedLocations(labelText)
                } else null
                val targetDistricts = when {
                    distById != null -> listOf(distById)
                    textMatch != null && textMatch.districts.isNotEmpty() -> textMatch.districts
                    else -> emptyList()
                }
                val targetDiv = divById ?: distById?.division ?: textMatch?.division
                val mapBoxSize = r * 2.18f
                BangladeshMapRenderer.drawBangladeshMapGraphic(
                    canvas = canvas,
                    cx = 0f,
                    cy = 0f,
                    stageSize = mapBoxSize,
                    focusDistrict = targetDistricts.firstOrNull(),
                    focusDivision = targetDiv,
                    extraDistricts = targetDistricts.drop(1),
                    progress = ((t * 0.35f) % 1f).coerceIn(0.15f, 1f),
                    localMs = (t * 1000f).toLong(),
                    alpha = alpha,
                    headlineFace = typeface ?: Typeface.DEFAULT_BOLD,
                    bengaliFace = typeface ?: Typeface.DEFAULT_BOLD,
                    monoFace = Typeface.MONOSPACE,
                    compactStickerMode = true
                )
            }
            AnimatedStickerKind.BD_ADMIN_NEWS_EMOJI -> {
                BangladeshMapRenderer.drawBdAdminNewsBadge(
                    canvas = canvas,
                    cx = 0f,
                    cy = 0f,
                    sizePx = r * 2.12f,
                    catalogId = catalogId,
                    labelText = labelText,
                    timeMs = (t * 1000f).toLong(),
                    alpha = alpha,
                    typeface = typeface ?: Typeface.DEFAULT_BOLD
                )
            }
            else -> {
                if (!DocumentaryAtoZRenderer.drawDocumentaryShape(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !FactNewsDioramaShapes.drawFactNewsDiorama(canvas, kind, r, t, alpha, labelText, typeface, entityCount) &&
                    !SoftExplainerDioramaShapes.drawSoftDiorama(canvas, kind, r, t, alpha, labelText, typeface, entityCount) &&
                    !StorytellingDioramaShapes.drawStoryDiorama(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !NewsExpandedDioramaShapes.drawExpandedDiorama(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !StoryFableDioramaShapes.drawStoryFableDiorama(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !AnimatedStickerDefenseShapes.drawDefenseShape(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !AnimatedStickerEli5Shapes.drawEli5Shape(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !AnimatedStickerFactExplainerShapesA.drawFactShapeA(canvas, kind, r, t, alpha, labelText, typeface ?: Typeface.DEFAULT_BOLD) &&
                    !AnimatedStickerFactExplainerShapesB.drawFactShapeB(canvas, kind, r, t, alpha, labelText, typeface ?: Typeface.DEFAULT_BOLD) &&
                    !AnimatedStickerFlatVectorShapes.drawFlatVectorShape(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !AnimatedStickerAdvancedShapes.drawAdvancedShape(canvas, kind, r, t, alpha, labelText, typeface) &&
                    !SvgVectorSceneRenderer.drawSvgSceneShape(canvas, kind, r, t, alpha, labelText, typeface)
                ) {
                    AnimatedStickerExtraShapes.drawExtra(
                        c = canvas,
                        kind = kind,
                        r = r,
                        t = t,
                        alpha = alpha,
                        labelText = labelText,
                        typeface = typeface
                    )
                }
            }
        }
    }

    fun drawVectorMorphShape(
        canvas: Canvas,
        r: Float,
        t: Float,
        alpha: Int,
        morphFrom: VectorMorphShape,
        morphTo: VectorMorphShape,
        morphSpeed: Float,
        gradient: GradientConfig,
        fallbackPrimary: Int = Color.rgb(6, 182, 212),
        fallbackAccent: Int = Color.rgb(236, 72, 153)
    ) {
        val spd = morphSpeed.coerceIn(0.25f, 3.0f)
        val pingPong = 0.5f - 0.5f * cos(t * spd * 2.4f)
        val contour = VectorMotionEngine.interpolateMorphContour(morphFrom, morphTo, pingPong)
        VectorMotionEngine.buildMorphAndroidPath(contour, r * 0.90f, path)

        val effGradient = if (gradient.preset == GradientPreset.NONE) {
            GradientConfig(preset = GradientPreset.CYBER_NEON_3, animMode = GradientAnimMode.FLOW_SLIDE)
        } else {
            gradient
        }
        val shader = VectorMotionEngine.createAnimatedShader(
            config = effGradient,
            left = -r,
            top = -r,
            right = r,
            bottom = r,
            timeSec = t,
            alpha = alpha
        )

        // Subtle outer glow halo
        fillPaint.shader = null
        fillPaint.color = applyAlpha(fallbackPrimary, (alpha * 0.18f).toInt())
        canvas.drawCircle(0f, 0f, r * 0.95f, fillPaint)

        if (gradient.preset == GradientPreset.NONE || gradient.applyToFill) {
            fillPaint.shader = shader
            fillPaint.color = applyAlpha(fallbackPrimary, alpha)
            canvas.drawPath(path, fillPaint)
            fillPaint.shader = null
        }

        if (gradient.applyToStroke || !gradient.applyToFill) {
            strokePaint.shader = shader
            strokePaint.color = applyAlpha(fallbackAccent, alpha)
            strokePaint.strokeWidth = (r * 0.11f).coerceAtLeast(3f)
            canvas.drawPath(path, strokePaint)
            strokePaint.shader = null
        } else {
            strokePaint.shader = null
            strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 255, 255, 255)
            strokePaint.strokeWidth = (r * 0.055f).coerceAtLeast(1.8f)
            canvas.drawPath(path, strokePaint)
        }
    }

    private fun drawPenMotionBadge(c: Canvas, r: Float, t: Float, alpha: Int) {
        path.reset()
        path.moveTo(-r * 0.78f, r * 0.42f)
        path.cubicTo(-r * 0.35f, -r * 0.78f, r * 0.32f, r * 0.75f, r * 0.76f, -r * 0.36f)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = (r * 0.11f).coerceAtLeast(2.5f)
        c.drawPath(path, strokePaint)

        // Tangent control handles & animated traveling pen node
        strokePaint.color = Color.argb((alpha * 0.65f).toInt(), 250, 204, 21)
        strokePaint.strokeWidth = (r * 0.045f).coerceAtLeast(1.4f)
        c.drawLine(-r * 0.78f, r * 0.42f, -r * 0.35f, -r * 0.78f, strokePaint)
        c.drawLine(r * 0.76f, -r * 0.36f, r * 0.32f, r * 0.75f, strokePaint)

        val p = 0.5f - 0.5f * cos(t * 2.6f)
        val bx = -r * 0.78f + p * (r * 1.54f)
        val by = r * 0.42f * (1f - p) - r * 0.36f * p - sin(p * PI.toFloat()) * r * 0.25f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(bx, by, r * 0.16f, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(-r * 0.78f, r * 0.42f, r * 0.10f, fillPaint)
        c.drawCircle(r * 0.76f, -r * 0.36f, r * 0.10f, fillPaint)
    }

    private fun drawExplosion(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.88f + 0.14f * abs(sin(t * 7f))
        path.reset()
        val pts = 14
        for (i in 0 until pts) {
            val ang = (i * 2.0 * PI / pts)
            val rad = if (i % 2 == 0) r * 0.95f * pulse else r * 0.45f
            val px = (cos(ang) * rad).toFloat()
            val py = (sin(ang) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.36f * pulse, fillPaint)
    }

    private fun drawFightClash(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.strokeWidth = r * 0.16f
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        c.drawLine(-r * 0.65f, r * 0.55f, r * 0.60f, -r * 0.65f, strokePaint)
        c.drawLine(r * 0.65f, r * 0.55f, -r * 0.60f, -r * 0.65f, strokePaint)
        strokePaint.color = Color.argb(alpha, 245, 158, 11)
        strokePaint.strokeWidth = r * 0.12f
        c.drawLine(-r * 0.45f, r * 0.15f, -r * 0.15f, r * 0.45f, strokePaint)
        c.drawLine(r * 0.45f, r * 0.15f, r * 0.15f, r * 0.45f, strokePaint)
        val spark = 0.7f + 0.35f * abs(sin(t * 9f))
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, -r * 0.08f, r * 0.24f * spark, fillPaint)
    }

    private fun drawTargetScope(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.9f + 0.12f * sin(t * 6f)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.09f
        c.drawCircle(0f, 0f, r * 0.72f * pulse, strokePaint)
        c.drawCircle(0f, 0f, r * 0.36f, strokePaint)
        c.drawLine(-r * 0.9f, 0f, -r * 0.25f, 0f, strokePaint)
        c.drawLine(r * 0.25f, 0f, r * 0.9f, 0f, strokePaint)
        c.drawLine(0f, -r * 0.9f, 0f, -r * 0.25f, strokePaint)
        c.drawLine(0f, r * 0.25f, 0f, r * 0.9f, strokePaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.11f, fillPaint)
    }

    private fun drawMissile(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        c.rotate(-35f)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(-r * 0.65f, 0f, r * (0.20f + 0.08f * abs(sin(t * 14f))), fillPaint)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.50f, -r * 0.18f, r * 0.45f, r * 0.18f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(r * 0.42f, -r * 0.18f)
        path.lineTo(r * 0.85f, 0f)
        path.lineTo(r * 0.42f, r * 0.18f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()
    }

    private fun drawFire(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sway = sin(t * 9f) * r * 0.08f
        path.reset()
        path.moveTo(0f, -r * 0.9f)
        path.quadTo(r * 0.78f + sway, -r * 0.15f, r * 0.55f, r * 0.65f)
        path.quadTo(0f, r * 0.95f, -r * 0.55f, r * 0.65f)
        path.quadTo(-r * 0.78f + sway, -r * 0.15f, 0f, -r * 0.9f)
        path.close()
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.25f, r * 0.34f, fillPaint)
    }

    private fun drawShield(c: Canvas, r: Float, alpha: Int) {
        path.reset()
        path.moveTo(0f, -r * 0.85f)
        path.lineTo(r * 0.72f, -r * 0.55f)
        path.quadTo(r * 0.68f, r * 0.45f, 0f, r * 0.88f)
        path.quadTo(-r * 0.68f, r * 0.45f, -r * 0.72f, -r * 0.55f)
        path.close()
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.10f
        c.drawPath(path, strokePaint)
    }

    private fun drawAirplane(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.78f, -r * 0.14f, r * 0.72f, r * 0.14f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        // Nose & wings
        path.reset()
        path.moveTo(r * 0.60f, -r * 0.14f)
        path.lineTo(r * 0.92f, 0f)
        path.lineTo(r * 0.60f, r * 0.14f)
        path.close()
        c.drawPath(path, fillPaint)

        path.reset()
        path.moveTo(-r * 0.05f, -r * 0.10f)
        path.lineTo(-r * 0.35f, -r * 0.75f)
        path.lineTo(r * 0.18f, -r * 0.10f)
        path.close()
        c.drawPath(path, fillPaint)

        path.reset()
        path.moveTo(-r * 0.05f, r * 0.10f)
        path.lineTo(-r * 0.35f, r * 0.75f)
        path.lineTo(r * 0.18f, r * 0.10f)
        path.close()
        c.drawPath(path, fillPaint)

        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawCircle(r * 0.42f, -r * 0.02f, r * 0.07f, fillPaint)
    }

    private fun drawHelicopter(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Spinning top rotor
        val rotorSpan = r * (0.35f + 0.55f * abs(cos(t * 26f)))
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.08f
        c.drawLine(-rotorSpan, -r * 0.45f, rotorSpan, -r * 0.45f, strokePaint)
        c.drawLine(0f, -r * 0.45f, 0f, -r * 0.22f, strokePaint)
        // Cabin
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.38f, -r * 0.24f, r * 0.45f, r * 0.26f)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)
        // Tail
        c.drawRect(-r * 0.88f, -r * 0.08f, -r * 0.34f, r * 0.06f, fillPaint)
        // Skids
        c.drawLine(-r * 0.30f, r * 0.44f, r * 0.42f, r * 0.44f, strokePaint)
    }

    private fun drawSatellite(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawRect(-r * 0.85f, -r * 0.22f, -r * 0.30f, r * 0.22f, fillPaint)
        c.drawRect(r * 0.30f, -r * 0.22f, r * 0.85f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        c.drawRect(-r * 0.22f, -r * 0.30f, r * 0.22f, r * 0.30f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.07f
        val pulse = 0.6f + 0.4f * abs(sin(t * 5f))
        rectF.set(-r * 0.4f, r * 0.2f, r * 0.4f, r * 0.85f * pulse)
        c.drawArc(rectF, 25f, 130f, false, strokePaint)
    }

    private fun drawLaunchFerry(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Double-decker river launch + wave
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.56f, -r * 0.34f, r * 0.48f, r * 0.06f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRect(-r * 0.42f, -r * 0.58f, r * 0.34f, -r * 0.34f, fillPaint)
        // Hull
        path.reset()
        path.moveTo(-r * 0.78f, r * 0.06f)
        path.lineTo(r * 0.82f, r * 0.06f)
        path.lineTo(r * 0.62f, r * 0.45f)
        path.lineTo(-r * 0.66f, r * 0.45f)
        path.close()
        fillPaint.color = Color.argb(alpha, 30, 58, 138)
        c.drawPath(path, fillPaint)
        // Water wave
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.10f
        val wOff = sin(t * 4f) * r * 0.08f
        c.drawLine(-r * 0.85f + wOff, r * 0.58f, r * 0.85f + wOff, r * 0.58f, strokePaint)
    }

    private fun drawWoodenBoat(c: Canvas, r: Float, t: Float, alpha: Int) {
        path.reset()
        path.moveTo(-r * 0.82f, r * 0.12f)
        path.quadTo(0f, r * 0.78f, r * 0.82f, r * 0.12f)
        path.close()
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.35f, -r * 0.25f, r * 0.35f, r * 0.12f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(-r * 0.7f, r * 0.62f + sin(t * 4f) * r * 0.06f, r * 0.7f, r * 0.62f, strokePaint)
    }

    private fun drawRiverWaves(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.strokeWidth = r * 0.13f
        for (i in -1..1) {
            strokePaint.color = if (i == 0) Color.argb(alpha, 6, 182, 212) else Color.argb(alpha, 56, 189, 248)
            path.reset()
            val yBase = i * r * 0.36f
            path.moveTo(-r * 0.85f, yBase)
            path.quadTo(-r * 0.35f, yBase - r * 0.22f * sin(t * 4f + i), 0f, yBase)
            path.quadTo(r * 0.35f, yBase + r * 0.22f * sin(t * 4f + i), r * 0.85f, yBase)
            c.drawPath(path, strokePaint)
        }
    }

    private fun drawCitySkyline(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        c.drawRect(-r * 0.80f, -r * 0.25f, -r * 0.35f, r * 0.72f, fillPaint)
        c.drawRect(r * 0.32f, -r * 0.42f, r * 0.80f, r * 0.72f, fillPaint)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawRect(-r * 0.28f, -r * 0.78f, r * 0.26f, r * 0.72f, fillPaint)
        // Lit windows
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        for (wy in -2..2) {
            if (((wy + (t * 2).toInt()) % 2) == 0) {
                c.drawRect(-r * 0.16f, wy * r * 0.22f, -r * 0.04f, wy * r * 0.22f + r * 0.12f, fillPaint)
                c.drawRect(r * 0.04f, wy * r * 0.22f, r * 0.16f, wy * r * 0.22f + r * 0.12f, fillPaint)
            }
        }
    }

    private fun drawCar(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.80f, -r * 0.08f, r * 0.80f, r * 0.38f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        rectF.set(-r * 0.45f, -r * 0.42f, r * 0.42f, -r * 0.02f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.46f, r * 0.42f, r * 0.22f, fillPaint)
        c.drawCircle(r * 0.46f, r * 0.42f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        if ((t * 4).toInt() % 2 == 0) c.drawCircle(r * 0.74f, r * 0.12f, r * 0.08f, fillPaint)
    }

    private fun drawBus(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.82f, -r * 0.44f, r * 0.82f, r * 0.38f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 224, 242, 254)
        for (i in 0..2) {
            val wx = -r * 0.64f + i * r * 0.46f
            c.drawRect(wx, -r * 0.28f, wx + r * 0.34f, 0f, fillPaint)
        }
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.48f, r * 0.44f, r * 0.20f, fillPaint)
        c.drawCircle(r * 0.48f, r * 0.44f, r * 0.20f, fillPaint)
    }

    private fun drawTrain(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.85f, -r * 0.38f, r * 0.85f, r * 0.35f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.85f, 0f, r * 0.85f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRect(-r * 0.62f, -r * 0.24f, -r * 0.14f, -r * 0.04f, fillPaint)
        c.drawRect(r * 0.14f, -r * 0.24f, r * 0.62f, -r * 0.04f, fillPaint)
    }

    private fun drawHighway(c: Canvas, r: Float, t: Float, alpha: Int) {
        path.reset()
        path.moveTo(-r * 0.32f, -r * 0.72f)
        path.lineTo(r * 0.32f, -r * 0.72f)
        path.lineTo(r * 0.88f, r * 0.72f)
        path.lineTo(-r * 0.88f, r * 0.72f)
        path.close()
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        val off = ((t * 1.8f) % 1f) * r * 0.4f
        c.drawRect(-r * 0.06f, -r * 0.55f + off, r * 0.06f, -r * 0.20f + off, fillPaint)
        c.drawRect(-r * 0.08f, r * 0.10f + off * 0.5f, r * 0.08f, r * 0.52f, fillPaint)
    }

    private fun drawBridge(c: Canvas, r: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.12f
        c.drawLine(-r * 0.88f, r * 0.12f, r * 0.88f, r * 0.12f, strokePaint)
        c.drawLine(-r * 0.44f, -r * 0.62f, -r * 0.44f, r * 0.64f, strokePaint)
        c.drawLine(r * 0.44f, -r * 0.62f, r * 0.44f, r * 0.64f, strokePaint)
        strokePaint.strokeWidth = r * 0.07f
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        rectF.set(-r * 0.44f, -r * 0.45f, r * 0.44f, r * 0.20f)
        c.drawArc(rectF, 0f, 180f, false, strokePaint)
    }

    private fun drawModernHouse(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.60f, -r * 0.05f, r * 0.60f, r * 0.72f, fillPaint)
        path.reset()
        path.moveTo(-r * 0.82f, 0f)
        path.lineTo(0f, -r * 0.76f)
        path.lineTo(r * 0.82f, 0f)
        path.close()
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawRect(-r * 0.40f, r * 0.15f, -r * 0.12f, r * 0.42f, fillPaint)
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        c.drawRect(r * 0.08f, r * 0.18f, r * 0.38f, r * 0.72f, fillPaint)
    }

    private fun drawVillageHut(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 254, 243, 199)
        c.drawRect(-r * 0.56f, 0f, r * 0.56f, r * 0.68f, fillPaint)
        path.reset()
        path.moveTo(-r * 0.82f, r * 0.05f)
        path.lineTo(0f, -r * 0.68f)
        path.lineTo(r * 0.82f, r * 0.05f)
        path.close()
        fillPaint.color = Color.argb(alpha, 217, 119, 6)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 120, 53, 15)
        c.drawRect(-r * 0.18f, r * 0.22f, r * 0.18f, r * 0.68f, fillPaint)
    }

    private fun drawHospital(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.72f, -r * 0.72f, r * 0.72f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.24f, r * 0.24f, fillPaint)
        val pulse = 0.9f + 0.12f * abs(sin(t * 4f))
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRect(-r * 0.16f * pulse, -r * 0.46f * pulse, r * 0.16f * pulse, r * 0.46f * pulse, fillPaint)
        c.drawRect(-r * 0.46f * pulse, -r * 0.16f * pulse, r * 0.46f * pulse, r * 0.16f * pulse, fillPaint)
    }

    private fun drawTrees(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sway = sin(t * 2.6f) * r * 0.06f
        fillPaint.color = Color.argb(alpha, 120, 53, 15)
        c.drawRect(-r * 0.12f, r * 0.10f, r * 0.12f, r * 0.78f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(sway, -r * 0.24f, r * 0.52f, fillPaint)
        fillPaint.color = Color.argb(alpha, 5, 150, 105)
        c.drawCircle(-r * 0.34f + sway * 0.6f, r * 0.02f, r * 0.34f, fillPaint)
        c.drawCircle(r * 0.34f + sway * 0.6f, r * 0.02f, r * 0.34f, fillPaint)
    }

    private fun drawSun(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.88f + 0.12f * sin(t * 4f)
        fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 251, 191, 36)
        c.drawCircle(0f, 0f, r * 0.86f * pulse, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.54f, fillPaint)
    }

    private fun drawStormRain(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        c.drawCircle(-r * 0.32f, -r * 0.22f, r * 0.34f, fillPaint)
        c.drawCircle(r * 0.26f, -r * 0.18f, r * 0.30f, fillPaint)
        c.drawCircle(0f, -r * 0.38f, r * 0.38f, fillPaint)
        // Lightning flash + rain drops
        if ((t * 5).toInt() % 3 == 0) {
            fillPaint.color = Color.argb(alpha, 250, 204, 21)
            path.reset()
            path.moveTo(0f, -r * 0.05f)
            path.lineTo(-r * 0.16f, r * 0.30f)
            path.lineTo(r * 0.06f, r * 0.30f)
            path.lineTo(-r * 0.10f, r * 0.72f)
            path.lineTo(r * 0.22f, r * 0.18f)
            path.lineTo(0f, r * 0.18f)
            path.close()
            c.drawPath(path, fillPaint)
        }
    }

    private fun drawReporterMan(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.42f, r * 0.32f, fillPaint)
        fillPaint.color = Color.argb(alpha, 30, 64, 175)
        path.reset()
        path.moveTo(-r * 0.62f, r * 0.72f)
        path.quadTo(-r * 0.56f, 0f, 0f, 0f)
        path.quadTo(r * 0.56f, 0f, r * 0.62f, r * 0.72f)
        path.close()
        c.drawPath(path, fillPaint)
        // Tie + animated mic
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRect(-r * 0.08f, r * 0.02f, r * 0.08f, r * 0.55f, fillPaint)
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawCircle(r * 0.38f, r * 0.18f + sin(t * 6f) * r * 0.05f, r * 0.14f, fillPaint)
    }

    private fun drawCrowd(c: Canvas, r: Float, t: Float, alpha: Int) {
        val offsets = floatArrayOf(-0.48f, 0f, 0.48f)
        offsets.forEachIndexed { idx, ox ->
            val bob = sin(t * 5f + idx) * r * 0.05f
            fillPaint.color = if (idx == 1) Color.argb(alpha, 6, 182, 212) else Color.argb(alpha, 148, 163, 184)
            c.drawCircle(r * ox, -r * 0.25f + bob, r * 0.22f, fillPaint)
            rectF.set(r * (ox - 0.24f), r * 0.02f + bob, r * (ox + 0.24f), r * 0.68f)
            c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        }
    }

    private fun drawMicrophone(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        rectF.set(-r * 0.24f, -r * 0.68f, r * 0.24f, r * 0.14f)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.10f
        rectF.set(-r * 0.42f, -r * 0.30f, r * 0.42f, r * 0.34f)
        c.drawArc(rectF, 0f, 180f, false, strokePaint)
        c.drawLine(0f, r * 0.34f, 0f, r * 0.74f, strokePaint)
        c.drawLine(-r * 0.32f, r * 0.74f, r * 0.32f, r * 0.74f, strokePaint)
        // Voice wave pulse
        val wave = 0.5f + 0.5f * abs(sin(t * 8f))
        strokePaint.color = Color.argb((alpha * wave).toInt(), 225, 29, 72)
        c.drawCircle(0f, -r * 0.28f, r * (0.48f + 0.22f * wave), strokePaint)
    }

    private fun drawHandshake(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, 0f, r * 0.76f, fillPaint)
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.14f
        c.drawLine(-r * 0.45f, 0f, -r * 0.08f, r * 0.24f, strokePaint)
        c.drawLine(-r * 0.08f, r * 0.24f, r * 0.48f, -r * 0.28f, strokePaint)
    }

    private fun drawBirds(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 248, 250, 252)
        strokePaint.strokeWidth = r * 0.10f
        val flap = sin(t * 9f) * r * 0.16f
        for (b in 0..1) {
            val bx = (b - 0.5f) * r * 0.70f
            val by = (b - 0.5f) * r * 0.28f
            c.drawLine(bx - r * 0.32f, by - flap, bx, by + r * 0.08f, strokePaint)
            c.drawLine(bx, by + r * 0.08f, bx + r * 0.32f, by - flap, strokePaint)
        }
    }

    private fun drawFish(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(-r * 0.42f, -r * 0.36f, r * 0.65f, r * 0.36f)
        c.drawOval(rectF, fillPaint)
        val tailWag = sin(t * 8f) * r * 0.12f
        path.reset()
        path.moveTo(-r * 0.36f, 0f)
        path.lineTo(-r * 0.85f, -r * 0.38f + tailWag)
        path.lineTo(-r * 0.85f, r * 0.38f + tailWag)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(r * 0.34f, -r * 0.08f, r * 0.08f, fillPaint)
    }

    private fun drawWildTigerBadge(c: Canvas, r: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(-r * 0.42f, -r * 0.42f, r * 0.22f, fillPaint)
        c.drawCircle(r * 0.42f, -r * 0.42f, r * 0.22f, fillPaint)
        c.drawCircle(0f, 0f, r * 0.62f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.22f, -r * 0.10f, r * 0.09f, fillPaint)
        c.drawCircle(r * 0.22f, -r * 0.10f, r * 0.09f, fillPaint)
        c.drawRect(-r * 0.08f, -r * 0.48f, r * 0.08f, -r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(0f, r * 0.15f, r * 0.12f, fillPaint)
    }

    private fun drawChartUp(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        val grow = 0.7f + 0.3f * abs(sin(t * 2.5f))
        c.drawRect(-r * 0.68f, r * 0.18f, -r * 0.36f, r * 0.72f, fillPaint)
        c.drawRect(-r * 0.16f, -r * 0.15f, r * 0.16f, r * 0.72f, fillPaint)
        c.drawRect(r * 0.36f, -r * 0.58f * grow, r * 0.68f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(-r * 0.72f, r * 0.05f, 0f, -r * 0.32f, strokePaint)
        c.drawLine(0f, -r * 0.32f, r * 0.70f, -r * 0.76f, strokePaint)
    }

    private fun drawMoneyCoins(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(-r * 0.15f, r * 0.12f, r * 0.56f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(r * 0.16f, -r * 0.10f + sin(t * 4f) * r * 0.05f, r * 0.52f, fillPaint)
        fillPaint.color = Color.argb(alpha, 180, 83, 9)
        c.drawRect(r * 0.08f, -r * 0.36f, r * 0.24f, r * 0.18f, fillPaint)
    }

    private fun drawTechChip(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.09f
        for (i in -1..1) {
            c.drawLine(-r * 0.85f, i * r * 0.30f, r * 0.85f, i * r * 0.30f, strokePaint)
            c.drawLine(i * r * 0.30f, -r * 0.85f, i * r * 0.30f, r * 0.85f, strokePaint)
        }
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.52f, -r * 0.52f, r * 0.52f, r * 0.52f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawCircle(0f, 0f, r * (0.20f + 0.06f * sin(t * 7f)), fillPaint)
    }

    private fun drawSirenAlert(c: Canvas, r: Float, t: Float, alpha: Int) {
        val glow = 0.65f + 0.35f * abs(sin(t * 10f))
        fillPaint.color = Color.argb((alpha * glow * 0.4f).toInt(), 239, 68, 68)
        c.drawCircle(0f, 0f, r * 0.92f, fillPaint)
        path.reset()
        path.moveTo(0f, -r * 0.72f)
        path.lineTo(r * 0.70f, r * 0.58f)
        path.lineTo(-r * 0.70f, r * 0.58f)
        path.close()
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawRect(-r * 0.08f, -r * 0.30f, r * 0.08f, r * 0.18f, fillPaint)
        c.drawCircle(0f, r * 0.36f, r * 0.09f, fillPaint)
    }

    private fun drawSubscribeCta(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.86f, -r * 0.36f, r * 0.86f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.20f, r * 0.20f, fillPaint)
        // Play triangle inside
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        path.reset()
        path.moveTo(-r * 0.22f, -r * 0.18f)
        path.lineTo(r * 0.24f, 0f)
        path.lineTo(-r * 0.22f, r * 0.18f)
        path.close()
        c.drawPath(path, fillPaint)
        // Animated cursor tap
        val tap = abs(sin(t * 4f)) * r * 0.10f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(r * 0.52f, r * 0.34f - tap, r * 0.18f, fillPaint)
    }

    private fun applyAlpha(argb: Int, alpha: Int): Int {
        val combined = (Color.alpha(argb) * alpha) / 255
        return Color.argb(combined, Color.red(argb), Color.green(argb), Color.blue(argb))
    }
}
