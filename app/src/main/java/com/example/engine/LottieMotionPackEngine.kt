package com.example.engine

import android.content.Context
import android.graphics.Canvas
import android.graphics.Rect
import com.airbnb.lottie.LottieComposition
import com.airbnb.lottie.LottieCompositionFactory
import com.airbnb.lottie.LottieDrawable
import com.airbnb.lottie.RenderMode
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.MotionCardStyle
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import java.util.concurrent.ConcurrentHashMap

/**
 * Deterministic Thread-Safe Lottie Motion Graphics Pack Engine.
 * Loads bundled After-Effects JSON vector packs from `assets/motion_pack/` and renders them
 * onto Android Canvas identically in real-time Preview, Robolectric, and 1080p MP4 Export.
 */
object LottieMotionPackEngine {

    const val ASSET_HUD_RADAR = "hud_radar_sweep.json"
    const val ASSET_KINETIC_RINGS = "kinetic_accent_rings.json"
    const val ASSET_BREAKING_SHOCKWAVE = "breaking_shockwave.json"
    const val ASSET_CINEMA_PARTICLES = "cinema_light_particles.json"
    const val ASSET_DATA_WAVEFORM = "data_waveform_bars.json"
    const val ASSET_SPOTLIGHT_FLARE = "spotlight_lens_flare.json"

    val bundledAssetFiles: List<String> = listOf(
        ASSET_HUD_RADAR,
        ASSET_KINETIC_RINGS,
        ASSET_BREAKING_SHOCKWAVE,
        ASSET_CINEMA_PARTICLES,
        ASSET_DATA_WAVEFORM,
        ASSET_SPOTLIGHT_FLARE
    )

    private val compositionCache = ConcurrentHashMap<String, LottieComposition>()
    private val failedAssets = ConcurrentHashMap.newKeySet<String>()
    private val threadDrawables = ThreadLocal<HashMap<String, LottieDrawable>>()
    private val boundsRect = ThreadLocal<Rect>()

    fun getOrLoadComposition(context: Context, assetFileName: String): LottieComposition? {
        compositionCache[assetFileName]?.let { return it }
        if (failedAssets.contains(assetFileName)) return null
        val appContext = context.applicationContext ?: context
        val loaded = runCatching {
            LottieCompositionFactory.fromAssetSync(appContext, "motion_pack/$assetFileName").value
        }.getOrNull()
        if (loaded != null) {
            compositionCache[assetFileName] = loaded
        } else {
            failedAssets.add(assetFileName)
        }
        return loaded
    }

    fun pickBackdropAsset(sceneThemeId: String): String {
        val upper = sceneThemeId.uppercase()
        return when {
            upper.contains("DEF") || upper.contains("RADAR") || upper.contains("WAR") || upper.contains("CYBER") ->
                ASSET_HUD_RADAR
            upper.contains("BREAKING") || upper.contains("CRIME") || upper.contains("ALERT") || upper.contains("PROTEST") ->
                ASSET_BREAKING_SHOCKWAVE
            upper.contains("MARKET") || upper.contains("ECON") || upper.contains("FACT") || upper.contains("ELI5") ->
                ASSET_DATA_WAVEFORM
            upper.contains("POL") || upper.contains("VIP") || upper.contains("GOLD") ->
                ASSET_SPOTLIGHT_FLARE
            else -> ASSET_CINEMA_PARTICLES
        }
    }

    fun pickFocalAssetForSticker(
        kind: AnimatedStickerKind,
        catalogId: String = "",
        cardStyle: MotionCardStyle = MotionCardStyle.NONE,
        isNegated: Boolean = false
    ): String {
        val catEntry = if (catalogId.isNotBlank()) StickerCatalogRegistry.findById(catalogId) else null
        val cat = catEntry?.category
        return when {
            isNegated -> ASSET_BREAKING_SHOCKWAVE
            cardStyle == MotionCardStyle.DEFENSE_RADAR_HUD ||
                cardStyle == MotionCardStyle.TACTICAL_HUD_CARD ||
                cat == StickerCategory.DEFENSE_AVIATION_2D ||
                cat == StickerCategory.MILITARY_BORDER ||
                cat == StickerCategory.FORCES_DEFENSE ||
                kind == AnimatedStickerKind.TARGET_SCOPE ||
                kind == AnimatedStickerKind.DEFENSE_SWEEP_RADAR ||
                kind == AnimatedStickerKind.AMBUSH_RADAR ||
                kind == AnimatedStickerKind.DEF_RADAR_UFO_LOCK ||
                kind == AnimatedStickerKind.NEWS_RADAR_PIN_CLUSTER -> ASSET_HUD_RADAR
            kind == AnimatedStickerKind.BREAKING_SIREN ||
                kind == AnimatedStickerKind.EXPLOSION ||
                kind == AnimatedStickerKind.SHIELD_DEFENSE ||
                kind == AnimatedStickerKind.FIRE_FLAME ||
                cat == StickerCategory.ALERT_SOCIAL ||
                cat == StickerCategory.CRIME_CONFLICT -> ASSET_BREAKING_SHOCKWAVE
            kind == AnimatedStickerKind.CHART_UP ||
                kind == AnimatedStickerKind.PRICE_DROP_CHART ||
                kind == AnimatedStickerKind.PIE_STATS_CHART ||
                cat == StickerCategory.FACT_EXPLAINER_2D ||
                cat == StickerCategory.TECH_MONEY ||
                cat == StickerCategory.BUSINESS_CORP -> ASSET_DATA_WAVEFORM
            cardStyle == MotionCardStyle.LUXURY_GOLD_CARD ||
                cardStyle == MotionCardStyle.SPLIT_SPOTLIGHT_CARD ||
                kind == AnimatedStickerKind.GOLD_CROWN_VIP -> ASSET_SPOTLIGHT_FLARE
            cat == StickerCategory.STORYBOOK_2D ||
                cat == StickerCategory.ISLAMIC_CULTURE ||
                cat == StickerCategory.MORAL_STORY_2D ||
                cat == StickerCategory.FAMILY_LIFE ||
                cardStyle == MotionCardStyle.CREAM_STORY_CARD -> ASSET_CINEMA_PARTICLES
            else -> ASSET_KINETIC_RINGS
        }
    }

    fun drawBackdropLottie(
        context: Context,
        canvas: Canvas,
        w: Int,
        h: Int,
        sceneThemeId: String,
        localMs: Long,
        alpha: Int
    ) {
        if (alpha <= 4 || w <= 8 || h <= 8) return
        val primaryAsset = pickBackdropAsset(sceneThemeId)
        val minDim = minOf(w, h).toFloat()

        // Atmospheric particle pass across every stage for living cinema depth
        drawAssetCentered(
            context = context,
            canvas = canvas,
            assetFileName = ASSET_CINEMA_PARTICLES,
            cx = w * 0.5f,
            cy = h * 0.45f,
            sizePx = maxOf(w, h).toFloat() * 0.92f,
            localMs = localMs,
            loopDurationMs = 5000L,
            alpha = (alpha * 0.36f).toInt().coerceIn(0, 255)
        )

        if (primaryAsset != ASSET_CINEMA_PARTICLES) {
            val anchorY = if (primaryAsset == ASSET_DATA_WAVEFORM) h * 0.62f else h * 0.42f
            val layerSize = if (primaryAsset == ASSET_DATA_WAVEFORM) minDim * 0.88f else minDim * 0.78f
            drawAssetCentered(
                context = context,
                canvas = canvas,
                assetFileName = primaryAsset,
                cx = w * 0.5f,
                cy = anchorY,
                sizePx = layerSize,
                localMs = localMs,
                loopDurationMs = 4000L,
                alpha = (alpha * 0.34f).toInt().coerceIn(0, 255)
            )
        }
    }

    fun drawOverlayLottieAccent(
        context: Context,
        canvas: Canvas,
        item: AnimatedStickerItem,
        cx: Float,
        cy: Float,
        sizePx: Float,
        localMs: Long,
        alpha: Int
    ) {
        if (alpha <= 6 || sizePx <= 8f) return
        val asset = pickFocalAssetForSticker(
            kind = item.kind,
            catalogId = item.catalogId,
            cardStyle = item.motionCardStyle,
            isNegated = item.isNegated
        )
        drawAssetCentered(
            context = context,
            canvas = canvas,
            assetFileName = asset,
            cx = cx,
            cy = cy,
            sizePx = sizePx * 1.24f,
            localMs = localMs,
            loopDurationMs = if (asset == ASSET_BREAKING_SHOCKWAVE) 2400L else 3600L,
            alpha = (alpha * 0.46f).toInt().coerceIn(0, 255)
        )
    }

    fun drawAssetCentered(
        context: Context,
        canvas: Canvas,
        assetFileName: String,
        cx: Float,
        cy: Float,
        sizePx: Float,
        localMs: Long,
        loopDurationMs: Long = 3800L,
        alpha: Int = 255
    ): Boolean {
        val clampedAlpha = alpha.coerceIn(0, 255)
        if (clampedAlpha <= 2 || sizePx <= 4f) return false
        val comp = getOrLoadComposition(context, assetFileName) ?: return false

        val drawableMap = threadDrawables.get() ?: HashMap<String, LottieDrawable>(8).also {
            threadDrawables.set(it)
        }
        val drawable = drawableMap.getOrPut(assetFileName) {
            LottieDrawable().apply {
                composition = comp
                setRenderMode(RenderMode.SOFTWARE)
                setIgnoreDisabledSystemAnimations(true)
            }
        }
        if (drawable.composition !== comp) {
            drawable.composition = comp
        }

        val half = (sizePx * 0.5f).toInt().coerceAtLeast(2)
        val rect = boundsRect.get() ?: Rect().also { boundsRect.set(it) }
        rect.set(
            (cx - half).toInt(),
            (cy - half).toInt(),
            (cx + half).toInt(),
            (cy + half).toInt()
        )
        val period = loopDurationMs.coerceAtLeast(800L)
        val progress = ((localMs % period).toFloat() / period.toFloat()).coerceIn(0f, 0.999f)

        return runCatching {
            drawable.bounds = rect
            drawable.progress = progress
            drawable.alpha = clampedAlpha
            drawable.draw(canvas)
            true
        }.getOrDefault(false)
    }
}
