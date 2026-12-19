package com.example.engine

import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.ClipType
import com.example.model.MediaClip
import com.example.model.OverlayStyle
import com.example.model.QuickSceneOverride
import com.example.model.TextOverlayItem
import kotlin.math.PI
import kotlin.math.sin

/**
 * Pure-Kotlin rectangle representation for safe-zone layout math so both Android Canvas
 * rendering and pure JVM JUnit tests share identical pixel geometry.
 */
data class SafeRect(
    val left: Float,
    val top: Float,
    val right: Float,
    val bottom: Float
) {
    val width: Float get() = (right - left).coerceAtLeast(0f)
    val height: Float get() = (bottom - top).coerceAtLeast(0f)
    val centerX: Float get() = (left + right) * 0.5f
    val centerY: Float get() = (top + bottom) * 0.5f

    fun overlaps(other: SafeRect): Boolean {
        return left < other.right && right > other.left && top < other.bottom && bottom > other.top
    }

    fun scaledTo(
        targetWidth: Int,
        targetHeight: Int,
        refWidth: Float = SafeZones9x16.REF_WIDTH,
        refHeight: Float = SafeZones9x16.REF_HEIGHT
    ): SafeRect {
        val sx = targetWidth.toFloat() / refWidth
        val sy = targetHeight.toFloat() / refHeight
        return SafeRect(
            left = left * sx,
            top = top * sy,
            right = right * sx,
            bottom = bottom * sy
        )
    }

    fun topNorm(refHeight: Float = SafeZones9x16.REF_HEIGHT): Float = top / refHeight
    fun bottomNorm(refHeight: Float = SafeZones9x16.REF_HEIGHT): Float = bottom / refHeight
    fun centerYNorm(refHeight: Float = SafeZones9x16.REF_HEIGHT): Float = centerY / refHeight
}

/**
 * Non-overlapping broadcast safe zones for 9:16 (1080x1920) vertical news frames.
 * Guarantees separation between top chrome, main map/graphic stage, "মূল তথ্য" fact card,
 * bottom subtitle caption pill, headline lower-third, and scrolling ticker.
 */
object SafeZones9x16 {
    const val REF_WIDTH = 1080f
    const val REF_HEIGHT = 1920f

    /** Top live/breaking badge, channel logo, and progress rail. */
    val topChromeZone = SafeRect(32f, 56f, 1048f, 224f)

    /** Primary visual stage for maps, photos, vectors, and animated news graphics. */
    val mainVisualStageZone = SafeRect(48f, 244f, 1032f, 1068f)

    /** Dedicated "মূল তথ্য" / stat callout card zone (strictly below stage, above captions). */
    val factCardZone = SafeRect(64f, 1092f, 1016f, 1288f)

    /** Bottom caption pill safe zone (strictly below factCardZone, strictly above lower-third). */
    val subtitleCaptionZone = SafeRect(54f, 1316f, 1026f, 1500f)

    /** Broadcast headline lower-third box. */
    val lowerThirdZone = SafeRect(36f, 1536f, 1044f, 1796f)

    /** Bottom scrolling ticker strip. */
    val tickerZone = SafeRect(0f, 1812f, 1080f, 1920f)

    /**
     * Resolves a collision-free normalized Y anchor (`0..1`) for the subtitle pill based on
     * active chrome and whether a fact card or map/graphic is occupying the mid-frame.
     */
    fun resolveSubtitleAnchorYNorm(
        requestedYNorm: Float,
        showHeadline: Boolean,
        showTicker: Boolean,
        showFactCard: Boolean,
        isPortrait9x16: Boolean = true
    ): Float {
        if (!isPortrait9x16) {
            val landscapeMax = when {
                showHeadline && showTicker -> 0.72f
                showHeadline -> 0.76f
                showTicker -> 0.84f
                else -> 0.90f
            }
            val landscapeMin = if (showFactCard) 0.64f else 0.14f
            return requestedYNorm.coerceIn(landscapeMin.coerceAtMost(landscapeMax), landscapeMax)
        }

        val minY = if (showFactCard) {
            // Strictly below factCardZone (bottom = 1288 / 1920 = 0.6708)
            subtitleCaptionZone.topNorm() + 0.022f // ~0.707f
        } else {
            // Strictly below mainVisualStageZone (bottom = 1068 / 1920 = 0.556)
            mainVisualStageZone.bottomNorm() + 0.068f // ~0.624f
        }
        val maxY = when {
            showHeadline && showTicker -> subtitleCaptionZone.bottomNorm() - 0.020f // ~0.761f
            showHeadline -> 0.785f
            showTicker -> 0.855f
            else -> 0.895f
        }
        val clampedMin = minY.coerceAtMost(maxY)
        return requestedYNorm.coerceIn(clampedMin, maxY)
    }

    /**
     * Clamps a draggable/floating overlay Y anchor (`0..1`) inside the safe stage+fact-card band
     * so custom overlays and stickers never bleed into the top badge or bottom caption pill.
     */
    fun clampOverlayYNorm(yNorm: Float, isFactCard: Boolean): Float {
        return if (isFactCard) {
            yNorm.coerceIn(factCardZone.topNorm() + 0.015f, factCardZone.bottomNorm() - 0.015f)
        } else {
            yNorm.coerceIn(mainVisualStageZone.topNorm() + 0.04f, mainVisualStageZone.bottomNorm() - 0.03f)
        }
    }
}

/**
 * Per-frame render guard state computed identically for live preview and MP4 export.
 */
data class FrameGuardState(
    val activeBeatIndex: Int,
    val activeBeat: VisualBeat?,
    val isHolding: Boolean,
    val holdZoom: Float,
    val holdElapsedMs: Long,
    val showFactCard: Boolean,
    val activeOverride: QuickSceneOverride?,
    val safeStageCenterYNorm: Float,
    val safeFactCardCenterYNorm: Float,
    val safeSubtitleMinYNorm: Float,
    val safeSubtitleMaxYNorm: Float
)

/**
 * Resolved sticker entry with optional inter-beat / end-of-timeline hold timing.
 */
data class ResolvedStickerFrame(
    val sticker: AnimatedStickerItem,
    val renderPositionMs: Long,
    val isHolding: Boolean,
    val holdZoom: Float
)

/**
 * Eliminates blank/dark inter-beat & end frames via bounded hold-zoom bridging (<= 1.06x),
 * suppresses conflicting "মূল তথ্য" fact cards on MAP/CUSTOM visuals, and enforces
 * non-overlapping 9:16 safe zones across preview and MP4 export.
 */
object RenderGuard {

    const val DEFAULT_BRIDGE_GAP_MS = 1200L
    const val MAX_HOLD_ZOOM = 1.06f

    private val MAP_TOKENS = listOf(
        "BD_DISTRICT_MAP_SPOTLIGHT",
        "SATELLITE_MAP_RADAR",
        "BD_DISTRICT_MAP_PIN",
        "MAP_PIN_ROUTE",
        "BG_BD_MAP",
        "MAP_STAGE",
        "MAP_RADAR"
    )

    private val FACT_CARD_KEYWORDS = listOf(
        "মূল তথ্য",
        "মূল তথ্যসূচক",
        "KEY FACT",
        "FACT CHECK"
    )

    /**
     * Returns `false` whenever a `MAP` or `CUSTOM` visual/override is active so the
     * "মূল তথ্য" fact card never covers map geography or user-uploaded custom imagery.
     */
    fun shouldShowFactCard(
        override: QuickSceneOverride? = null,
        isMapVisual: Boolean = false,
        isCustomAsset: Boolean = false,
        sceneThemeId: String = "",
        reenactmentSpec: String = "",
        factDocSpec: String = ""
    ): Boolean {
        if (override == QuickSceneOverride.MAP || override == QuickSceneOverride.CUSTOM) return false
        if (isMapVisual || isCustomAsset) return false

        val combined = "$sceneThemeId $reenactmentSpec $factDocSpec".uppercase()
        if (MAP_TOKENS.any { combined.contains(it) }) return false
        if (combined.contains("CUSTOM_CLEAN_STAGE")) return false
        return true
    }

    /**
     * Detects the effective [QuickSceneOverride] / visual category of a [MediaClip].
     */
    fun detectClipOverride(clip: MediaClip?): QuickSceneOverride? {
        if (clip == null) return null
        if (clip.type == ClipType.PHOTO && clip.uri.isNotBlank()) {
            return QuickSceneOverride.CUSTOM
        }
        val slots = clip.sceneSlots
        if (slots != null && (slots.backgroundSlotId.startsWith("map_") || slots.mapDistrictId.isNotBlank())) {
            return QuickSceneOverride.MAP
        }
        val combined = "${clip.sceneThemeId} ${clip.reenactmentSpec} ${clip.factDocSpec}".uppercase()
        if (MAP_TOKENS.any { combined.contains(it) } ||
            clip.pinnedKind == AnimatedStickerKind.BD_DISTRICT_MAP_PIN ||
            clip.pinnedKind == AnimatedStickerKind.MAP_PIN_ROUTE
        ) {
            return QuickSceneOverride.MAP
        }
        if (combined.contains("QUOTE_CAUSE_METAPHOR")) {
            return QuickSceneOverride.QUOTE
        }
        if (combined.contains("WEALTH_MARKET_STAT") || combined.contains("ECONOMY_PRICE_HOSPITAL_DATA")) {
            return QuickSceneOverride.STAT
        }
        if (combined.contains("TEXT_MOTION_CUT") || combined.contains("BG_CUSTOM_CLEAN_STAGE")) {
            return QuickSceneOverride.CLEAN
        }
        return null
    }

    /**
     * Identifies text overlays that act as "মূল তথ্য" / editorial fact cards.
     */
    fun isFactCardOverlay(item: TextOverlayItem): Boolean {
        if (item.style == OverlayStyle.DOC_FACT_CHIP || item.style == OverlayStyle.DOC_HEADLINE_OCHRE) {
            return true
        }
        val upper = item.text.uppercase()
        return FACT_CARD_KEYWORDS.any { upper.contains(it.uppercase()) }
    }

    /**
     * Resolves which [VisualBeat] owns [positionMs], smoothly holding the previous (or nearest)
     * beat across inter-beat gaps and after the final beat so blank/dark frames never occur.
     *
     * Hold zoom is strictly bounded in `1.0f..maxHoldZoom` (default `1.06f`).
     */
    fun resolveBeatWithHold(
        beats: List<VisualBeat>,
        positionMs: Long,
        bridgeGapMs: Long = DEFAULT_BRIDGE_GAP_MS,
        maxHoldZoom: Float = MAX_HOLD_ZOOM,
        activeOverride: QuickSceneOverride? = null,
        isMapOrCustomClip: Boolean = false
    ): FrameGuardState {
        val safeMaxZoom = maxHoldZoom.coerceIn(1.0f, MAX_HOLD_ZOOM)
        val safeBridge = bridgeGapMs.coerceAtLeast(1L)

        if (beats.isEmpty()) {
            val allowFact = shouldShowFactCard(
                override = activeOverride,
                isMapVisual = isMapOrCustomClip && activeOverride == QuickSceneOverride.MAP,
                isCustomAsset = isMapOrCustomClip && activeOverride != QuickSceneOverride.MAP
            )
            return FrameGuardState(
                activeBeatIndex = -1,
                activeBeat = null,
                isHolding = false,
                holdZoom = 1.0f,
                holdElapsedMs = 0L,
                showFactCard = allowFact,
                activeOverride = activeOverride,
                safeStageCenterYNorm = SafeZones9x16.mainVisualStageZone.centerYNorm(),
                safeFactCardCenterYNorm = SafeZones9x16.factCardZone.centerYNorm(),
                safeSubtitleMinYNorm = SafeZones9x16.subtitleCaptionZone.topNorm(),
                safeSubtitleMaxYNorm = SafeZones9x16.subtitleCaptionZone.bottomNorm()
            )
        }

        // 1. Direct hit inside a beat
        val directIdx = beats.indexOfFirst { positionMs in it.startMs..it.endMs }
        if (directIdx >= 0) {
            val beat = beats[directIdx]
            val resolvedOverride = activeOverride ?: beat.overrideType
            val allowFact = shouldShowFactCard(
                override = resolvedOverride,
                isMapVisual = isMapOrCustomClip && resolvedOverride == QuickSceneOverride.MAP,
                isCustomAsset = isMapOrCustomClip && resolvedOverride != QuickSceneOverride.MAP
            )
            return FrameGuardState(
                activeBeatIndex = directIdx,
                activeBeat = beat,
                isHolding = false,
                holdZoom = 1.0f,
                holdElapsedMs = 0L,
                showFactCard = allowFact,
                activeOverride = resolvedOverride,
                safeStageCenterYNorm = SafeZones9x16.mainVisualStageZone.centerYNorm(),
                safeFactCardCenterYNorm = SafeZones9x16.factCardZone.centerYNorm(),
                safeSubtitleMinYNorm = SafeZones9x16.subtitleCaptionZone.topNorm(),
                safeSubtitleMaxYNorm = SafeZones9x16.subtitleCaptionZone.bottomNorm()
            )
        }

        // 2. Leading gap before first beat -> hold first beat smoothly
        if (positionMs < beats.first().startMs) {
            val leadElapsed = (beats.first().startMs - positionMs).coerceAtLeast(0L)
            val zoom = computeBoundedHoldZoom(leadElapsed, safeBridge, safeMaxZoom)
            val beat = beats.first()
            val resolvedOverride = activeOverride ?: beat.overrideType
            val allowFact = shouldShowFactCard(
                override = resolvedOverride,
                isMapVisual = isMapOrCustomClip && resolvedOverride == QuickSceneOverride.MAP,
                isCustomAsset = isMapOrCustomClip && resolvedOverride != QuickSceneOverride.MAP
            )
            return FrameGuardState(
                activeBeatIndex = 0,
                activeBeat = beat,
                isHolding = true,
                holdZoom = zoom,
                holdElapsedMs = leadElapsed,
                showFactCard = allowFact,
                activeOverride = resolvedOverride,
                safeStageCenterYNorm = SafeZones9x16.mainVisualStageZone.centerYNorm(),
                safeFactCardCenterYNorm = SafeZones9x16.factCardZone.centerYNorm(),
                safeSubtitleMinYNorm = SafeZones9x16.subtitleCaptionZone.topNorm(),
                safeSubtitleMaxYNorm = SafeZones9x16.subtitleCaptionZone.bottomNorm()
            )
        }

        // 3. Inter-beat gap or post-final tail -> hold previous beat smoothly with bounded zoom <= 1.06x
        val prevIdx = beats.indexOfLast { it.endMs < positionMs }.coerceAtLeast(0)
        val prevBeat = beats[prevIdx]
        val holdElapsed = (positionMs - prevBeat.endMs).coerceAtLeast(0L)
        val zoom = computeBoundedHoldZoom(holdElapsed, safeBridge, safeMaxZoom)
        val resolvedOverride = activeOverride ?: prevBeat.overrideType
        val allowFact = shouldShowFactCard(
            override = resolvedOverride,
            isMapVisual = isMapOrCustomClip && resolvedOverride == QuickSceneOverride.MAP,
            isCustomAsset = isMapOrCustomClip && resolvedOverride != QuickSceneOverride.MAP
        )
        return FrameGuardState(
            activeBeatIndex = prevIdx,
            activeBeat = prevBeat,
            isHolding = true,
            holdZoom = zoom,
            holdElapsedMs = holdElapsed,
            showFactCard = allowFact,
            activeOverride = resolvedOverride,
            safeStageCenterYNorm = SafeZones9x16.mainVisualStageZone.centerYNorm(),
            safeFactCardCenterYNorm = SafeZones9x16.factCardZone.centerYNorm(),
            safeSubtitleMinYNorm = SafeZones9x16.subtitleCaptionZone.topNorm(),
            safeSubtitleMaxYNorm = SafeZones9x16.subtitleCaptionZone.bottomNorm()
        )
    }

    /**
     * Bridges inter-beat and end-of-timeline gaps for animated stickers so foreground visuals
     * hold smoothly at `<= 1.06x` zoom instead of vanishing into empty dark frames.
     */
    fun resolveStickersWithHold(
        stickers: List<AnimatedStickerItem>,
        positionMs: Long,
        bridgeGapMs: Long = DEFAULT_BRIDGE_GAP_MS,
        maxHoldZoom: Float = MAX_HOLD_ZOOM
    ): List<ResolvedStickerFrame> {
        if (stickers.isEmpty()) return emptyList()

        val activeNow = stickers.filter { positionMs in it.startMs..it.endMs }
        if (activeNow.isNotEmpty()) {
            return activeNow.map {
                ResolvedStickerFrame(
                    sticker = it,
                    renderPositionMs = positionMs,
                    isHolding = false,
                    holdZoom = 1.0f
                )
            }
        }

        val safeMaxZoom = maxHoldZoom.coerceIn(1.0f, MAX_HOLD_ZOOM)
        val safeBridge = bridgeGapMs.coerceAtLeast(1L)

        // Hold the most recently finished sticker(s) from the preceding beat across any gap/tail.
        val endedBefore = stickers.filter { it.endMs < positionMs }
        if (endedBefore.isNotEmpty()) {
            val latestEndMs = endedBefore.maxOf { it.endMs }
            val holdElapsed = (positionMs - latestEndMs).coerceAtLeast(0L)
            // Always hold across inter-beat gaps (<= bridgeGapMs) AND at end-of-timeline tail
            // (when no later sticker exists) so there are zero dark/empty frames at the end.
            val hasUpcoming = stickers.any { it.startMs > positionMs }
            val nextStart = stickers.filter { it.startMs > positionMs }.minOfOrNull { it.startMs }
            val totalGap = if (nextStart != null) (nextStart - latestEndMs).coerceAtLeast(0L) else Long.MAX_VALUE
            val shouldHoldPrev = !hasUpcoming || holdElapsed <= safeBridge || totalGap <= safeBridge * 3L

            if (shouldHoldPrev) {
                val zoom = computeBoundedHoldZoom(holdElapsed, safeBridge, safeMaxZoom)
                return endedBefore
                    .filter { latestEndMs - it.endMs <= 200L }
                    .map { st ->
                        val freezePos = (st.endMs - 16L).coerceAtLeast(st.startMs)
                        ResolvedStickerFrame(
                            sticker = st,
                            renderPositionMs = freezePos,
                            isHolding = true,
                            holdZoom = zoom
                        )
                    }
            }
        }

        // Leading gap before the very first sticker -> hold the first sticker cleanly
        val earliestStart = stickers.minOf { it.startMs }
        val leadGap = (earliestStart - positionMs).coerceAtLeast(0L)
        if (leadGap <= safeBridge * 3L) {
            val zoom = computeBoundedHoldZoom(leadGap, safeBridge, safeMaxZoom)
            return stickers
                .filter { it.startMs - earliestStart <= 200L }
                .map { st ->
                    ResolvedStickerFrame(
                        sticker = st,
                        renderPositionMs = st.startMs,
                        isHolding = true,
                        holdZoom = zoom
                    )
                }
        }

        return emptyList()
    }

    private fun computeBoundedHoldZoom(
        holdElapsedMs: Long,
        bridgeGapMs: Long,
        maxHoldZoom: Float
    ): Float {
        val frac = (holdElapsedMs.toFloat() / bridgeGapMs.toFloat()).coerceIn(0f, 1f)
        val eased = sin(frac * (PI * 0.5)).toFloat().coerceIn(0f, 1f)
        val delta = (maxHoldZoom - 1.0f).coerceIn(0f, MAX_HOLD_ZOOM - 1.0f)
        return (1.0f + delta * eased).coerceIn(1.0f, MAX_HOLD_ZOOM)
    }
}
