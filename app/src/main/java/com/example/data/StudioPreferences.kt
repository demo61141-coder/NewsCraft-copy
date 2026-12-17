package com.example.data

import android.app.ActivityManager
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AspectRatioOption
import com.example.model.AudioConfig
import com.example.model.ExportResolution
import com.example.model.LogoConfig
import com.example.model.LogoPosition
import com.example.model.LowerThirdStyle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studioDataStore: DataStore<Preferences> by preferencesDataStore(name = "newscut_prefs")

data class StudioSettings(
    val defaultLogoEnabled: Boolean = true,
    val defaultLogoUri: String? = null,
    val defaultLogoChannelTag: String = "",
    val defaultLogoPosition: LogoPosition = LogoPosition.TOP_RIGHT,
    val defaultLogoSize: Float = 0.13f,
    val defaultLogoOpacity: Float = 0.92f,
    val defaultLogoPulse: Boolean = true,
    val defaultBgmEnabled: Boolean = false,
    val defaultBgmUri: String? = null,
    val defaultBgmName: String = "",
    val defaultBgmPresetId: String? = null,
    val defaultBgmVolume: Float = 0.28f,
    val defaultResolution: ExportResolution = ExportResolution.HD_720P,
    val defaultAspectRatio: AspectRatioOption = AspectRatioOption.RATIO_9_16,
    val lowRamMode: Boolean = false,
    val favoriteCatalogIds: Set<String> = emptySet(),
    val recentCatalogIds: List<String> = emptyList(),
    val globalNewsOverlayEnabled: Boolean = true,
    val globalHeadlineBoxEnabled: Boolean = true,
    val globalBreakingBoxEnabled: Boolean = true,
    val globalTickerEnabled: Boolean = true,
    val globalLowerThirdStyle: LowerThirdStyle = LowerThirdStyle.BREAKING_BAR,
    val globalApplyStyleToAll: Boolean = false,
    val globalBreakingBadgeText: String = "",
    val globalHeadlineText: String = "",
    val globalTickerText: String = "",
    val autoMatchCustomAssetsOnFootage: Boolean = true
) {
    fun toLogoConfig(): LogoConfig = LogoConfig(
        enabled = defaultLogoEnabled,
        customUri = defaultLogoUri,
        channelTag = defaultLogoChannelTag,
        position = defaultLogoPosition,
        sizePercent = defaultLogoSize,
        opacity = defaultLogoOpacity,
        animatedPulse = defaultLogoPulse
    )

    fun toAudioConfig(templateDefaultPresetId: String): AudioConfig {
        return if (defaultBgmEnabled) {
            when {
                !defaultBgmUri.isNullOrBlank() -> AudioConfig(
                    bgmUri = defaultBgmUri,
                    bgmName = defaultBgmName.ifBlank { "Saved Default BGM" },
                    bgmPresetId = null,
                    bgmVolume = defaultBgmVolume
                )
                defaultBgmPresetId != null -> AudioConfig(
                    bgmUri = null,
                    bgmName = defaultBgmName.ifBlank { "Preset Bed" },
                    bgmPresetId = defaultBgmPresetId,
                    bgmVolume = defaultBgmVolume
                )
                else -> AudioConfig(
                    bgmPresetId = templateDefaultPresetId,
                    bgmName = "Preset Bed",
                    bgmVolume = defaultBgmVolume
                )
            }
        } else {
            AudioConfig(bgmPresetId = templateDefaultPresetId, bgmName = "Preset Bed")
        }
    }
}

class StudioPreferences(private val context: Context) {

    private object Keys {
        val LOGO_ENABLED = booleanPreferencesKey("default_logo_enabled")
        val LOGO_URI = stringPreferencesKey("default_logo_uri")
        val LOGO_TAG = stringPreferencesKey("default_logo_tag")
        val LOGO_POSITION = stringPreferencesKey("default_logo_position")
        val LOGO_SIZE = floatPreferencesKey("default_logo_size")
        val LOGO_OPACITY = floatPreferencesKey("default_logo_opacity")
        val LOGO_PULSE = booleanPreferencesKey("default_logo_pulse")
        val BGM_ENABLED = booleanPreferencesKey("default_bgm_enabled")
        val BGM_URI = stringPreferencesKey("default_bgm_uri")
        val BGM_NAME = stringPreferencesKey("default_bgm_name")
        val BGM_PRESET_ID = stringPreferencesKey("default_bgm_preset_id")
        val BGM_VOLUME = floatPreferencesKey("default_bgm_volume")
        val EXPORT_RES = stringPreferencesKey("default_export_res")
        val ASPECT_RATIO = stringPreferencesKey("default_aspect_ratio")
        val FAVORITE_STICKER_IDS = stringPreferencesKey("favorite_sticker_ids")
        val RECENT_STICKER_IDS = stringPreferencesKey("recent_sticker_ids")
        val GLOBAL_NEWS_OVERLAY_ENABLED = booleanPreferencesKey("global_news_overlay_enabled")
        val GLOBAL_HEADLINE_BOX_ENABLED = booleanPreferencesKey("global_headline_box_enabled")
        val GLOBAL_BREAKING_BOX_ENABLED = booleanPreferencesKey("global_breaking_box_enabled")
        val GLOBAL_TICKER_ENABLED = booleanPreferencesKey("global_ticker_enabled")
        val GLOBAL_LOWER_THIRD_STYLE = stringPreferencesKey("global_lower_third_style")
        val GLOBAL_APPLY_STYLE_TO_ALL = booleanPreferencesKey("global_apply_style_to_all")
        val GLOBAL_BREAKING_BADGE_TEXT = stringPreferencesKey("global_breaking_badge_text")
        val GLOBAL_HEADLINE_TEXT = stringPreferencesKey("global_headline_text")
        val GLOBAL_TICKER_TEXT = stringPreferencesKey("global_ticker_text")
        val AUTO_MATCH_CUSTOM_ASSETS_ON_FOOTAGE = booleanPreferencesKey("auto_match_custom_assets_on_footage")
    }

    private val isDeviceLowRam: Boolean by lazy {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        am?.getMemoryInfo(memInfo)
        val totalMb = memInfo.totalMem / (1024L * 1024L)
        am?.isLowRamDevice == true || totalMb in 1..2300
    }

    val settings: Flow<StudioSettings> = context.studioDataStore.data.map { prefs ->
        val defaultRes = if (isDeviceLowRam) ExportResolution.FAST_480P else ExportResolution.HD_720P
        val resName = prefs[Keys.EXPORT_RES]
        val ratioName = prefs[Keys.ASPECT_RATIO]
        val posName = prefs[Keys.LOGO_POSITION]

        val favRaw = prefs[Keys.FAVORITE_STICKER_IDS].orEmpty()
        val recRaw = prefs[Keys.RECENT_STICKER_IDS].orEmpty()
        val l3StyleName = prefs[Keys.GLOBAL_LOWER_THIRD_STYLE]

        StudioSettings(
            defaultLogoEnabled = prefs[Keys.LOGO_ENABLED] ?: true,
            defaultLogoUri = prefs[Keys.LOGO_URI]?.ifBlank { null },
            defaultLogoChannelTag = prefs[Keys.LOGO_TAG] ?: "",
            defaultLogoPosition = posName?.let { runCatching { LogoPosition.valueOf(it) }.getOrNull() }
                ?: LogoPosition.TOP_RIGHT,
            defaultLogoSize = prefs[Keys.LOGO_SIZE] ?: 0.13f,
            defaultLogoOpacity = prefs[Keys.LOGO_OPACITY] ?: 0.92f,
            defaultLogoPulse = prefs[Keys.LOGO_PULSE] ?: true,
            defaultBgmEnabled = prefs[Keys.BGM_ENABLED] ?: false,
            defaultBgmUri = prefs[Keys.BGM_URI]?.ifBlank { null },
            defaultBgmName = prefs[Keys.BGM_NAME] ?: "",
            defaultBgmPresetId = prefs[Keys.BGM_PRESET_ID]?.ifBlank { null },
            defaultBgmVolume = prefs[Keys.BGM_VOLUME] ?: 0.28f,
            defaultResolution = resName?.let { runCatching { ExportResolution.valueOf(it) }.getOrNull() }
                ?: defaultRes,
            defaultAspectRatio = ratioName?.let { runCatching { AspectRatioOption.valueOf(it) }.getOrNull() }
                ?: AspectRatioOption.RATIO_9_16,
            lowRamMode = isDeviceLowRam,
            favoriteCatalogIds = favRaw.split('|').filter { it.isNotBlank() }.toSet(),
            recentCatalogIds = recRaw.split('|').filter { it.isNotBlank() }.take(16),
            globalNewsOverlayEnabled = prefs[Keys.GLOBAL_NEWS_OVERLAY_ENABLED] ?: true,
            globalHeadlineBoxEnabled = prefs[Keys.GLOBAL_HEADLINE_BOX_ENABLED] ?: true,
            globalBreakingBoxEnabled = prefs[Keys.GLOBAL_BREAKING_BOX_ENABLED] ?: true,
            globalTickerEnabled = prefs[Keys.GLOBAL_TICKER_ENABLED] ?: true,
            globalLowerThirdStyle = l3StyleName?.let { runCatching { LowerThirdStyle.valueOf(it) }.getOrNull() }
                ?: LowerThirdStyle.BREAKING_BAR,
            globalApplyStyleToAll = prefs[Keys.GLOBAL_APPLY_STYLE_TO_ALL] ?: false,
            globalBreakingBadgeText = prefs[Keys.GLOBAL_BREAKING_BADGE_TEXT] ?: "",
            globalHeadlineText = prefs[Keys.GLOBAL_HEADLINE_TEXT] ?: "",
            globalTickerText = prefs[Keys.GLOBAL_TICKER_TEXT] ?: "",
            autoMatchCustomAssetsOnFootage = prefs[Keys.AUTO_MATCH_CUSTOM_ASSETS_ON_FOOTAGE] ?: true
        )
    }

    suspend fun saveDefaultLogo(config: LogoConfig) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.LOGO_ENABLED] = config.enabled
            prefs[Keys.LOGO_URI] = config.customUri ?: ""
            prefs[Keys.LOGO_TAG] = config.channelTag
            prefs[Keys.LOGO_POSITION] = config.position.name
            prefs[Keys.LOGO_SIZE] = config.sizePercent
            prefs[Keys.LOGO_OPACITY] = config.opacity
            prefs[Keys.LOGO_PULSE] = config.animatedPulse
        }
    }

    suspend fun clearDefaultLogo() {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.LOGO_ENABLED] = true
            prefs[Keys.LOGO_URI] = ""
            prefs[Keys.LOGO_TAG] = ""
            prefs[Keys.LOGO_POSITION] = LogoPosition.TOP_RIGHT.name
            prefs[Keys.LOGO_SIZE] = 0.13f
            prefs[Keys.LOGO_OPACITY] = 0.92f
            prefs[Keys.LOGO_PULSE] = true
        }
    }

    suspend fun saveDefaultBgm(audio: AudioConfig, enabled: Boolean) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.BGM_ENABLED] = enabled
            prefs[Keys.BGM_URI] = audio.bgmUri ?: ""
            prefs[Keys.BGM_NAME] = audio.bgmName
            prefs[Keys.BGM_PRESET_ID] = audio.bgmPresetId ?: ""
            prefs[Keys.BGM_VOLUME] = audio.bgmVolume
        }
    }

    suspend fun setDefaultBgmEnabled(enabled: Boolean) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.BGM_ENABLED] = enabled
        }
    }

    suspend fun clearDefaultBgm() {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.BGM_ENABLED] = false
            prefs[Keys.BGM_URI] = ""
            prefs[Keys.BGM_NAME] = ""
            prefs[Keys.BGM_PRESET_ID] = ""
            prefs[Keys.BGM_VOLUME] = 0.28f
        }
    }

    suspend fun saveDefaultResolution(resolution: ExportResolution) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.EXPORT_RES] = resolution.name
        }
    }

    suspend fun saveDefaultAspectRatio(ratio: AspectRatioOption) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.ASPECT_RATIO] = ratio.name
        }
    }

    suspend fun toggleFavoriteCatalogId(id: String) {
        if (id.isBlank()) return
        context.studioDataStore.edit { prefs ->
            val current = prefs[Keys.FAVORITE_STICKER_IDS]
                .orEmpty()
                .split('|')
                .filter { it.isNotBlank() }
                .toMutableSet()
            if (!current.add(id)) {
                current.remove(id)
            }
            prefs[Keys.FAVORITE_STICKER_IDS] = current.joinToString("|")
        }
    }

    suspend fun recordRecentCatalogId(id: String) {
        if (id.isBlank()) return
        context.studioDataStore.edit { prefs ->
            val updated = buildList {
                add(id)
                prefs[Keys.RECENT_STICKER_IDS]
                    .orEmpty()
                    .split('|')
                    .filter { it.isNotBlank() && it != id }
                    .take(15)
                    .forEach { add(it) }
            }
            prefs[Keys.RECENT_STICKER_IDS] = updated.joinToString("|")
        }
    }

    suspend fun saveGlobalNewsOverlaySettings(
        masterEnabled: Boolean,
        headlineBoxEnabled: Boolean,
        breakingBoxEnabled: Boolean,
        tickerEnabled: Boolean,
        lowerThirdStyle: LowerThirdStyle,
        applyStyleToAll: Boolean
    ) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.GLOBAL_NEWS_OVERLAY_ENABLED] = masterEnabled
            prefs[Keys.GLOBAL_HEADLINE_BOX_ENABLED] = headlineBoxEnabled
            prefs[Keys.GLOBAL_BREAKING_BOX_ENABLED] = breakingBoxEnabled
            prefs[Keys.GLOBAL_TICKER_ENABLED] = tickerEnabled
            prefs[Keys.GLOBAL_LOWER_THIRD_STYLE] = lowerThirdStyle.name
            prefs[Keys.GLOBAL_APPLY_STYLE_TO_ALL] = applyStyleToAll
        }
    }

    suspend fun saveGlobalNewsOverlayTexts(
        breakingBadgeText: String,
        headlineText: String,
        tickerText: String
    ) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.GLOBAL_BREAKING_BADGE_TEXT] = breakingBadgeText
            prefs[Keys.GLOBAL_HEADLINE_TEXT] = headlineText
            prefs[Keys.GLOBAL_TICKER_TEXT] = tickerText
        }
    }

    suspend fun saveAutoMatchCustomAssetsOnFootage(enabled: Boolean) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.AUTO_MATCH_CUSTOM_ASSETS_ON_FOOTAGE] = enabled
        }
    }
}
