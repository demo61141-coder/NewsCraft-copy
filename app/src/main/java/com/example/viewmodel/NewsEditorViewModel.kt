package com.example.viewmodel

import android.app.Application
import android.content.Intent
import android.net.Uri
import android.provider.OpenableColumns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CustomTaggedAssetRepository
import com.example.data.NewsCutDatabase
import com.example.data.NewsProjectRepository
import com.example.data.StudioPreferences
import com.example.data.StudioSettings
import com.example.engine.BitmapLoader
import com.example.engine.ExportProgress
import com.example.engine.ExportResult
import com.example.engine.Mp4VideoExporter
import com.example.engine.NewsFrameRenderer
import com.example.engine.NewsMatchSafetyEngine
import com.example.engine.OfflineStoryboardEngine
import com.example.engine.PreviewAudioController
import com.example.engine.ScriptFootageAnalyzer
import com.example.engine.ScriptFootageShot
import com.example.engine.SrtParser
import com.example.engine.VoiceoverRecorder
import com.example.engine.WebMediaDownloader
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AspectRatioOption
import com.example.model.AudioConfig
import com.example.model.AutoContentStyle
import com.example.model.AutoEditMode
import com.example.model.AutoVisualMode
import com.example.model.CameraPreset
import com.example.model.ClipType
import com.example.model.SceneSlotConfig
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.ExportResolution
import com.example.model.FitMode
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LayerBlurMode
import com.example.model.PathAnchorPoint
import com.example.model.StickerMotion
import com.example.model.VectorMorphShape
import com.example.model.VectorPathPreset
import com.example.model.parseCustomAssetTags
import com.example.model.LogoConfig
import com.example.model.LowerThirdStyle
import com.example.model.MediaClip
import com.example.model.MotionCardStyle
import com.example.model.NewsFilter
import com.example.model.NewsProject
import com.example.model.NewsTemplate
import com.example.model.NewsTemplateCatalog
import com.example.model.NewsTransition
import com.example.model.OverlayStyle
import com.example.model.OverlayVideoItem
import com.example.model.NewsCatalogJsonLoader
import com.example.model.PhotoMotionPreset
import com.example.model.QuickSceneOverride
import com.example.model.StickerBadgeStyle
import com.example.model.StickerCatalogEntry
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import com.example.model.SubtitleAnimation
import com.example.model.SubtitleCue
import com.example.model.SubtitleLineMode
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import com.example.model.TextOverlayItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID

sealed interface ExportUiState {
    data object Idle : ExportUiState
    data class Running(val progress: ExportProgress) : ExportUiState
    data class Success(val result: ExportResult) : ExportUiState
    data class Error(val message: String) : ExportUiState
}

data class PendingVideoImport(
    val uri: Uri,
    val title: String,
    val durationMs: Long,
    val width: Int,
    val height: Int
)

data class ConfiguredVideoImport(
    val uri: Uri,
    val title: String,
    val sourceDurationMs: Long,
    val trimStartMs: Long,
    val trimEndMs: Long,
    val cropLeft: Float,
    val cropTop: Float,
    val cropRight: Float,
    val cropBottom: Float
)

enum class EditorToolTab(val label: String) {
    MEDIA("Clips"),
    AUDIO("Audio"),
    SUBTITLES("SRT"),
    STICKERS("Motion FX"),
    TEXT("Text"),
    TEMPLATES("Style"),
    LOGO("Logo"),
    FILTER("Filter")
}

class NewsEditorViewModel(application: Application) : AndroidViewModel(application) {

    private val context = application.applicationContext
    private val db = NewsCutDatabase.getInstance(context)
    private val repository = NewsProjectRepository(db.projectDao())
    private val customAssetRepository = CustomTaggedAssetRepository(db.customAssetDao(), context)
    private val prefs = StudioPreferences(context)

    val bitmapLoader = BitmapLoader(context)
    val frameRenderer = NewsFrameRenderer(context, bitmapLoader)
    private val exporter = Mp4VideoExporter(context, bitmapLoader, frameRenderer)
    private val previewAudio = PreviewAudioController(context)
    private val voiceRecorder = VoiceoverRecorder(context)

    val savedProjects: StateFlow<List<NewsProject>> = repository.projects
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customAssets: StateFlow<List<CustomTaggedAsset>> = customAssetRepository.assets
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val studioSettings: StateFlow<StudioSettings> = prefs.settings
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Eagerly, StudioSettings())

    private val _currentProject = MutableStateFlow(createDefaultProject(NewsTemplateCatalog.templates.first()))
    val currentProject: StateFlow<NewsProject> = _currentProject.asStateFlow()

    private val _selectedClipId = MutableStateFlow<String?>(null)
    val selectedClipId: StateFlow<String?> = _selectedClipId.asStateFlow()

    private val _activeToolTab = MutableStateFlow(EditorToolTab.MEDIA)
    val activeToolTab: StateFlow<EditorToolTab> = _activeToolTab.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _playheadMs = MutableStateFlow(0L)
    val playheadMs: StateFlow<Long> = _playheadMs.asStateFlow()

    private val _isRecordingVoiceover = MutableStateFlow(false)
    val isRecordingVoiceover: StateFlow<Boolean> = _isRecordingVoiceover.asStateFlow()

    private val _recordingSeconds = MutableStateFlow(0)
    val recordingSeconds: StateFlow<Int> = _recordingSeconds.asStateFlow()

    private val _isGeneratingScenes = MutableStateFlow(false)
    val isGeneratingScenes: StateFlow<Boolean> = _isGeneratingScenes.asStateFlow()

    private val _exportState = MutableStateFlow<ExportUiState>(ExportUiState.Idle)
    val exportState: StateFlow<ExportUiState> = _exportState.asStateFlow()

    // Undo / Redo Stacks (bounded to 20 snapshots for 1GB-2GB RAM safety)
    private val undoStack = ArrayDeque<NewsProject>()
    private val redoStack = ArrayDeque<NewsProject>()
    private val _canUndo = MutableStateFlow(false)
    val canUndo: StateFlow<Boolean> = _canUndo.asStateFlow()
    private val _canRedo = MutableStateFlow(false)
    val canRedo: StateFlow<Boolean> = _canRedo.asStateFlow()

    private val _scriptFootageShots = MutableStateFlow<List<ScriptFootageShot>>(emptyList())
    val scriptFootageShots: StateFlow<List<ScriptFootageShot>> = _scriptFootageShots.asStateFlow()

    private val _scriptFootageSourceName = MutableStateFlow("")
    val scriptFootageSourceName: StateFlow<String> = _scriptFootageSourceName.asStateFlow()

    private val _isDownloadingWebMedia = MutableStateFlow(false)
    val isDownloadingWebMedia: StateFlow<Boolean> = _isDownloadingWebMedia.asStateFlow()

    private var scriptFootageCuesCache: List<SubtitleCue> = emptyList()

    private var playbackJob: Job? = null
    private var recordingTimerJob: Job? = null
    private var exportJob: Job? = null
    private var autoSaveJob: Job? = null
    private var catalogWarmJob: Job? = null
    private var hasUserEdited = false

    init {
        NewsCatalogJsonLoader.initFromContext(context)
        viewModelScope.launch {
            var initialized = false
            prefs.settings.collect { saved ->
                frameRenderer.globalOverlaySettings = saved
                if (!initialized) {
                    initialized = true
                    if (!hasUserEdited && _currentProject.value.clips.isEmpty()) {
                        val tpl = NewsTemplateCatalog.getById(_currentProject.value.templateId)
                        _currentProject.value = _currentProject.value.copy(
                            aspectRatio = saved.defaultAspectRatio,
                            logo = saved.toLogoConfig(),
                            audio = saved.toAudioConfig(tpl.defaultBgmPresetId),
                            showLiveBadge = saved.globalNewsOverlayEnabled && saved.globalBreakingBoxEnabled,
                            showLowerThird = saved.globalNewsOverlayEnabled && saved.globalHeadlineBoxEnabled,
                            showTicker = saved.globalNewsOverlayEnabled && saved.globalTickerEnabled,
                            lowerThirdStyle = if (saved.globalApplyStyleToAll) saved.globalLowerThirdStyle else _currentProject.value.lowerThirdStyle
                        )
                    }
                }
            }
        }
    }

    fun warmUpCatalogInBackground() {
        if (catalogWarmJob != null) return
        catalogWarmJob = viewModelScope.launch(Dispatchers.Default) {
            StickerCatalogRegistry.allEntries.size
        }
    }

    private fun hasRealFootage(clips: List<MediaClip>): Boolean =
        clips.any { it.type == ClipType.PHOTO || it.type == ClipType.VIDEO }

    private fun applyNewsMotionToPhotoClips(
        clips: List<MediaClip>,
        mode: AutoEditMode = _currentProject.value.autoEditMode
    ): List<MediaClip> {
        val motionCycle = mode.motionCycle.ifEmpty {
            listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_LEFT
            )
        }
        val transitionCycle = mode.transitionCycle.ifEmpty {
            listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT,
                NewsTransition.FLASH_WHITE,
                NewsTransition.WIPE_BAR
            )
        }
        return clips.mapIndexed { idx, clip ->
            when (clip.type) {
                ClipType.PHOTO -> clip.copy(
                    motionPreset = motionCycle[idx % motionCycle.size],
                    transitionOut = transitionCycle[idx % transitionCycle.size]
                )
                ClipType.VIDEO -> clip.copy(
                    motionPreset = PhotoMotionPreset.STATIC,
                    transitionOut = transitionCycle[idx % transitionCycle.size]
                )
                ClipType.ANIMATED_SCENE -> clip.copy(
                    motionPreset = motionCycle[idx % motionCycle.size],
                    transitionOut = transitionCycle[idx % transitionCycle.size]
                )
            }
        }
    }

    /**
     * When real photo/video footage is uploaded, built-in auto-stickers remain OFF.
     * However, if the user turned ON [autoMatchCustomAssetsOnFootage], their own tagged logos/portraits
     * from [CustomTaggedAsset] auto-place at timestamps where script/SRT/headline keywords match.
     */
    private fun syncCustomAssetAutoOverlaysForProject(
        project: NewsProject,
        customAssetsList: List<CustomTaggedAsset>,
        autoMatchEnabled: Boolean,
        preserveExistingStickers: Boolean = true
    ): NewsProject {
        val hasReal = hasRealFootage(project.clips)
        if (!hasReal) return project

        val manualStickers = if (preserveExistingStickers) {
            project.animatedStickers.filterNot { it.catalogId.startsWith("custom_auto_") }
        } else {
            emptyList()
        }

        val activeAssets = customAssetsList.filter { it.enabled && it.imageUri.isNotBlank() }
        if (!autoMatchEnabled || activeAssets.isEmpty()) {
            return if (manualStickers.size == project.animatedStickers.size) {
                project
            } else {
                project.copy(animatedStickers = manualStickers)
            }
        }

        val totalDur = project.totalDurationMs.coerceAtLeast(4000L)
        data class MatchWindow(val startMs: Long, val endMs: Long, val text: String)

        val windows: List<MatchWindow> = when {
            project.subtitles.cues.isNotEmpty() -> {
                project.subtitles.cues.map { cue ->
                    MatchWindow(
                        startMs = cue.startMs.coerceAtLeast(0L),
                        endMs = cue.endMs.coerceAtLeast(cue.startMs + 800L),
                        text = cue.text
                    )
                }
            }
            project.scriptText.isNotBlank() -> {
                OfflineStoryboardEngine.parseScriptToTimedCues(project.scriptText, totalDur).map { cue ->
                    MatchWindow(
                        startMs = cue.startMs.coerceAtLeast(0L),
                        endMs = cue.endMs.coerceAtLeast(cue.startMs + 800L),
                        text = cue.text
                    )
                }
            }
            project.clips.isNotEmpty() -> {
                var cursorMs = 0L
                project.clips.map { clip ->
                    val dur = (clip.durationMs / clip.speed.coerceAtLeast(0.25f)).toLong().coerceAtLeast(800L)
                    val w = MatchWindow(
                        startMs = cursorMs,
                        endMs = cursorMs + dur,
                        text = "${clip.title} ${project.headlineText}".trim()
                    )
                    cursorMs += dur
                    w
                }
            }
            else -> emptyList()
        }

        if (windows.isEmpty()) {
            return project.copy(animatedStickers = manualStickers)
        }

        // Track merged time spans per custom asset id so matching cues don't flicker
        val spansByAsset = LinkedHashMap<String, Pair<CustomTaggedAsset, MutableList<Pair<Long, Long>>>>()
        for (win in windows) {
            val matched = OfflineStoryboardEngine.matchCustomAssetsForText(
                text = win.text,
                customAssets = activeAssets,
                maxResults = 2
            )
            for (asset in matched) {
                val entry = spansByAsset.getOrPut(asset.id) { asset to mutableListOf() }
                val spans = entry.second
                val last = spans.lastOrNull()
                if (last != null && win.startMs <= last.second + 350L) {
                    spans[spans.lastIndex] = last.first to maxOf(last.second, win.endMs)
                } else {
                    spans.add(win.startMs to win.endMs)
                }
            }
        }

        if (spansByAsset.isEmpty()) {
            return project.copy(animatedStickers = manualStickers)
        }

        val generatedCustomOverlays = mutableListOf<AnimatedStickerItem>()
        var slotIndex = 0
        spansByAsset.values.forEach { (asset, spans) ->
            val isPortrait = asset.role == CustomAssetRole.PERSON_PORTRAIT
            val isLogoBadge = asset.role == CustomAssetRole.LOGO_BADGE
            val isGif = asset.imageUri.endsWith(".gif", ignoreCase = true)
            val cornerSlots = listOf(0.80f to 0.21f, 0.20f to 0.21f, 0.80f to 0.34f)
            val (xPos, yPos) = cornerSlots[slotIndex % cornerSlots.size]
            slotIndex++

            spans.forEach { (sMs, eMs) ->
                generatedCustomOverlays.add(
                    AnimatedStickerItem(
                        kind = if (isPortrait) AnimatedStickerKind.DYNAMIC_KEYWORD_CARD else AnimatedStickerKind.BREAKING_SIREN,
                        catalogId = "custom_auto_${asset.id}",
                        customGifUri = if (isGif) asset.imageUri else null,
                        customImageUri = if (isGif) null else asset.imageUri,
                        customImageIsPortrait = isPortrait,
                        label = asset.name,
                        showLabelOnVideo = isPortrait,
                        calloutBadge = if (isPortrait) asset.name else "",
                        cardSubtext = if (isPortrait) asset.subtitle else "",
                        motionCardStyle = if (isPortrait) MotionCardStyle.GLASS_PHOTO_CARD else MotionCardStyle.NONE,
                        startMs = sMs,
                        endMs = eMs.coerceAtLeast(sMs + 1000L),
                        xNorm = xPos,
                        yNorm = yPos,
                        scale = asset.defaultScale.coerceIn(0.35f, 3.50f),
                        motion = asset.preferredMotion
                    )
                )
            }
        }

        return project.copy(animatedStickers = manualStickers + generatedCustomOverlays)
    }

    fun setAutoMatchCustomAssetsOnFootage(enabled: Boolean) {
        val cachedAssets = customAssets.value
        if (!enabled || cachedAssets.isNotEmpty()) {
            val curr = _currentProject.value
            val immediate = syncCustomAssetAutoOverlaysForProject(
                project = curr,
                customAssetsList = cachedAssets,
                autoMatchEnabled = enabled,
                preserveExistingStickers = true
            )
            if (immediate != curr) {
                updateProject(immediate, recordUndo = false)
            }
        }
        viewModelScope.launch {
            prefs.saveAutoMatchCustomAssetsOnFootage(enabled)
            val latestAssets = customAssetRepository.assets.first()
            val curr = _currentProject.value
            val synced = syncCustomAssetAutoOverlaysForProject(
                project = curr,
                customAssetsList = latestAssets,
                autoMatchEnabled = enabled,
                preserveExistingStickers = true
            )
            if (synced != curr) {
                updateProject(synced, recordUndo = false)
            }
        }
    }

    private fun createDefaultProject(template: NewsTemplate): NewsProject {
        val settings = studioSettings.value
        val isEli5 = template.id == "eli5_explainer_2d"
        val isStorybook = template.id == "storybook_2d"
        val baseSub = when {
            isEli5 -> SubtitleStyleConfig(
                enabled = true,
                preset = SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX,
                animation = SubtitleAnimation.WORD_HIGHLIGHT,
                lineMode = SubtitleLineMode.MULTILINE,
                yNorm = 0.82f,
                textColorArgb = SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX.defaultTextArgb,
                highlightColorArgb = SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX.defaultHighlightArgb,
                strokeColorArgb = SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX.defaultStrokeArgb
            )
            isStorybook -> SubtitleStyleConfig(
                enabled = true,
                preset = SubtitlePresetStyle.CREAM_STORY_PILL,
                animation = SubtitleAnimation.WORD_HIGHLIGHT,
                lineMode = SubtitleLineMode.MULTILINE,
                yNorm = 0.80f,
                textColorArgb = SubtitlePresetStyle.CREAM_STORY_PILL.defaultTextArgb,
                highlightColorArgb = SubtitlePresetStyle.CREAM_STORY_PILL.defaultHighlightArgb,
                strokeColorArgb = SubtitlePresetStyle.CREAM_STORY_PILL.defaultStrokeArgb
            )
            else -> SubtitleStyleConfig()
        }
        return NewsProject(
            title = template.name,
            templateId = template.id,
            aspectRatio = if (template.id == "breaking_24") settings.defaultAspectRatio else template.aspectRatio,
            primaryColorHex = template.primaryColorHex,
            accentColorHex = template.accentColorHex,
            lowerThirdStyle = if (settings.globalApplyStyleToAll) settings.globalLowerThirdStyle else template.lowerThirdStyle,
            liveBadgeLabel = settings.globalBreakingBadgeText.trim().ifBlank { template.defaultBadgeLabel },
            headlineText = settings.globalHeadlineText.trim().ifBlank { template.sampleHeadline },
            tickerText = settings.globalTickerText.trim().ifBlank { template.sampleTicker },
            contentStyle = when {
                isStorybook -> AutoContentStyle.STORYBOOK_2D
                isEli5 -> AutoContentStyle.ELI5_EXPLAINER_2D
                else -> AutoContentStyle.AUTO_DETECT
            },
            showLiveBadge = if (isStorybook) false else (settings.globalNewsOverlayEnabled && settings.globalBreakingBoxEnabled),
            showLowerThird = if (isStorybook) false else (settings.globalNewsOverlayEnabled && settings.globalHeadlineBoxEnabled),
            showTicker = if (isStorybook) false else (settings.globalNewsOverlayEnabled && settings.globalTickerEnabled),
            showProgressBar = true,
            subtitles = baseSub,
            audio = settings.toAudioConfig(template.defaultBgmPresetId),
            logo = settings.toLogoConfig()
        )
    }

    fun startNewProjectFromTemplate(template: NewsTemplate, includeSampleMedia: Boolean = false) {
        pause()
        clearHistory()
        val base = createDefaultProject(template)
        val clips = if (includeSampleMedia) buildSampleClips(template) else emptyList()
        val updated = base.copy(clips = clips)
        _currentProject.value = updated
        _selectedClipId.value = clips.firstOrNull()?.id
        _playheadMs.value = 0L
        _activeToolTab.value = EditorToolTab.MEDIA
        scheduleAutoSave(updated)
    }

    fun createQuickSampleNewsProject() {
        val template = NewsTemplateCatalog.getById("breaking_24")
        startNewProjectFromTemplate(template, includeSampleMedia = true)
    }

    fun createEli5ExplainerProject(): Int {
        val template = NewsTemplateCatalog.getById("eli5_explainer_2d")
        startNewProjectFromTemplate(template, includeSampleMedia = false)
        return generateAutoEli5Reel(replaceClips = true)
    }

    fun createEli5ExplainerProjectAsync(onDone: (Int) -> Unit = {}) {
        val template = NewsTemplateCatalog.getById("eli5_explainer_2d")
        startNewProjectFromTemplate(template, includeSampleMedia = false)
        generateAutoEli5ReelAsync(replaceClips = true, onDone = onDone)
    }

    fun createFactDocCinemaProject(): Int {
        val sampleScript = buildFactDocStarterScript()
        val template = NewsTemplateCatalog.getById("fact_explainer_2d")
        val cues = OfflineStoryboardEngine.parseScriptToTimedCues(sampleScript, 0L)
        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.DIP_BLACK,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT
            ),
            documentaryMode = true,
            contentStyle = AutoContentStyle.DEFENSE_GEO_2D,
            customAssets = customAssets.value,
            visualMode = AutoVisualMode.FACT_DOC_CINEMA,
            includeEndCard = false
        )
        val project = buildFactDocProjectFromGenerated(sampleScript, template, generated)
        _currentProject.value = project
        _selectedClipId.value = project.clips.firstOrNull()?.id
        _playheadMs.value = 0L
        _activeToolTab.value = EditorToolTab.SUBTITLES
        scheduleAutoSave(project)
        return project.clips.size
    }

    fun createFactDocCinemaProjectAsync(onDone: (Int) -> Unit = {}) {
        pause()
        clearHistory()
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val sampleScript = buildFactDocStarterScript()
                val template = NewsTemplateCatalog.getById("fact_explainer_2d")
                val assetsSnapshot = customAssets.value
                val generated = withContext(Dispatchers.Default) {
                    val cues = OfflineStoryboardEngine.parseScriptToTimedCues(sampleScript, 0L)
                    OfflineStoryboardEngine.generateStoryboard(
                        cues = cues,
                        transitionCycle = listOf(
                            NewsTransition.CROSSFADE,
                            NewsTransition.DIP_BLACK,
                            NewsTransition.ZOOM_CUT,
                            NewsTransition.SLIDE_LEFT
                        ),
                        documentaryMode = true,
                        contentStyle = AutoContentStyle.DEFENSE_GEO_2D,
                        customAssets = assetsSnapshot,
                        visualMode = AutoVisualMode.FACT_DOC_CINEMA,
                        includeEndCard = false
                    )
                }
                val project = buildFactDocProjectFromGenerated(sampleScript, template, generated)
                _currentProject.value = project
                _selectedClipId.value = project.clips.firstOrNull()?.id
                _playheadMs.value = 0L
                _activeToolTab.value = EditorToolTab.SUBTITLES
                scheduleAutoSave(project)
                onDone(project.clips.size)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun createCustomElementsOnlyProject(): Int {
        val assetsSnapshot = customAssets.value
        val sampleScript = buildCustomElementsOnlyStarterScript(assetsSnapshot)
        val template = NewsTemplateCatalog.getById("fact_explainer_2d")
        val cues = OfflineStoryboardEngine.parseScriptToTimedCues(sampleScript, 0L)
        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT
            ),
            documentaryMode = true,
            contentStyle = AutoContentStyle.AUTO_DETECT,
            customAssets = assetsSnapshot,
            visualMode = AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
            includeEndCard = false
        )
        val project = buildCustomElementsOnlyProjectFromGenerated(sampleScript, template, generated)
        _currentProject.value = project
        _selectedClipId.value = project.clips.firstOrNull()?.id
        _playheadMs.value = 0L
        _activeToolTab.value = EditorToolTab.STICKERS
        scheduleAutoSave(project)
        return project.clips.size
    }

    fun createCustomElementsOnlyProjectAsync(onDone: (Int) -> Unit = {}) {
        pause()
        clearHistory()
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val assetsSnapshot = customAssets.value
                val sampleScript = buildCustomElementsOnlyStarterScript(assetsSnapshot)
                val template = NewsTemplateCatalog.getById("fact_explainer_2d")
                val generated = withContext(Dispatchers.Default) {
                    val cues = OfflineStoryboardEngine.parseScriptToTimedCues(sampleScript, 0L)
                    OfflineStoryboardEngine.generateStoryboard(
                        cues = cues,
                        transitionCycle = listOf(
                            NewsTransition.CROSSFADE,
                            NewsTransition.ZOOM_CUT,
                            NewsTransition.SLIDE_LEFT
                        ),
                        documentaryMode = true,
                        contentStyle = AutoContentStyle.AUTO_DETECT,
                        customAssets = assetsSnapshot,
                        visualMode = AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
                        includeEndCard = false
                    )
                }
                val project = buildCustomElementsOnlyProjectFromGenerated(sampleScript, template, generated)
                _currentProject.value = project
                _selectedClipId.value = project.clips.firstOrNull()?.id
                _playheadMs.value = 0L
                _activeToolTab.value = EditorToolTab.STICKERS
                scheduleAutoSave(project)
                onDone(project.clips.size)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    private fun buildCustomElementsOnlyStarterScript(assets: List<CustomTaggedAsset>): String {
        val enabled = assets.filter { it.enabled && it.imageUri.isNotBlank() }
        if (enabled.isEmpty()) {
            return """
                00:00 - 00:04 এখানে শুধু আপনার আপলোড করা এলিমেন্ট দিয়েই ভিডিও তৈরি হবে।
                00:04 - 00:08 নিচের নিজস্ব রিসোর্স ভল্ট থেকে ম্যাপ, লোগো বা ছবি আপলোড করে ট্যাগ দিন।
                00:08 - 00:12 আপনার স্ক্রিপ্টের সাথে ট্যাগ মিললেই শুধু আপনার এলিমেন্ট বড় ও পরিষ্কারভাবে বসবে।
                00:12 - 00:16 বাইরে থেকে কোনো ভেক্টর বা স্টিকার অটো যোগ হবে না।
            """.trimIndent()
        }
        return enabled.take(6).mapIndexed { idx, asset ->
            val startSec = idx * 4
            val endSec = startSec + 4
            val tagHint = asset.tags.firstOrNull().orEmpty().ifBlank { asset.name }
            val sStr = "%02d:%02d".format(startSec / 60, startSec % 60)
            val eStr = "%02d:%02d".format(endSec / 60, endSec % 60)
            "$sStr - $eStr $tagHint নিয়ে আজকের বিশেষ প্রতিবেদন — ${asset.name} এখন পর্দায়।"
        }.joinToString("\n")
    }

    private fun buildCustomElementsOnlyProjectFromGenerated(
        script: String,
        template: NewsTemplate,
        generated: com.example.engine.GeneratedStoryboardResult
    ): NewsProject {
        val g = studioSettings.value
        val mintPreset = SubtitlePresetStyle.FACT_MINT_PILL
        return NewsProject(
            title = "আমার আপলোড এলিমেন্ট ভিডিও",
            templateId = template.id,
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF38BDF8L,
            accentColorHex = 0xFF2EF2A7L,
            lowerThirdStyle = template.lowerThirdStyle,
            liveBadgeLabel = "",
            headlineText = "নিজস্ব এলিমেন্ট প্রতিবেদন",
            tickerText = "",
            scriptText = script,
            contentStyle = AutoContentStyle.AUTO_DETECT,
            visualMode = AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
            showLiveBadge = false,
            showLowerThird = false,
            showTicker = false,
            showProgressBar = true,
            clips = generated.sceneClips,
            animatedStickers = generated.stickers,
            textOverlays = emptyList(),
            subtitles = SubtitleStyleConfig(
                enabled = true,
                fileName = "Custom_Elements_Only.srt",
                preset = mintPreset,
                animation = SubtitleAnimation.WORD_HIGHLIGHT,
                lineMode = SubtitleLineMode.MULTILINE,
                yNorm = 0.84f,
                textColorArgb = mintPreset.defaultTextArgb,
                highlightColorArgb = mintPreset.defaultHighlightArgb,
                strokeColorArgb = mintPreset.defaultStrokeArgb,
                cues = generated.cues
            ),
            audio = AudioConfig(
                bgmPresetId = "studio_ambient",
                bgmName = "studio_ambient",
                bgmVolume = g.defaultBgmVolume.coerceIn(0.16f, 0.30f),
                autoDucking = true,
                voiceBoost = true,
                sfxOnTransitions = false
            ),
            logo = g.toLogoConfig()
        )
    }

    private fun buildFactDocStarterScript(): String = """
        00:00 - 00:04 বাংলাদেশের আকাশসীমা কি আজ সত্যিই সুরক্ষিত নাকি রাডার নজরদারির বাইরে অরক্ষিত?
        00:04 - 00:08 আমাদের হাতে থাকা মিগ-২৯ যুদ্ধবিমানের ইঞ্জিন আজ পুরনো, নেই আধুনিক রাডার ও মিসাইল।
        00:08 - 00:12 ১৯৭১ সালে শহীদ মিনারের চেতনা আর রক্তের বিনিময়ে অর্জিত হয়েছিল আমাদের স্বাধীনতা।
        00:12 - 00:16 ১৯৭২ সালের ২৫ বছর মেয়াদী মৈত্রী চুক্তি ছিল এক অদৃশ্য শিকল ও কৌশলগত চাপ।
        00:16 - 00:20 সীমান্তের কাঁটাতারের কাছে গত এক বছরে প্রাণ হারিয়েছেন ৩৪ জন সাধারণ মানুষ।
        00:20 - 00:24 ২৫০ কিলোমিটার পাল্লার এইচকিউ-৯ এয়ার ডিফেন্স মিসাইল শত্রু বিমান আকাশেই ধ্বংস করবে।
        00:24 - 00:28 অর্থনৈতিক প্রবৃদ্ধি, মহাসড়ক নিরাপত্তা ও আধুনিক প্রযুক্তিতে স্বনির্ভরতার নতুন সময় এখন।
        00:28 - 00:32 নিজস্ব শক্তিতে বলীয়ান হয়ে স্বাধীন ও সার্বভৌম সিদ্ধান্ত নেওয়ার সময় এসেছে আজ।
    """.trimIndent()

    private fun buildFactDocProjectFromGenerated(
        script: String,
        template: NewsTemplate,
        generated: com.example.engine.GeneratedStoryboardResult
    ): NewsProject {
        val g = studioSettings.value
        val mintPreset = SubtitlePresetStyle.FACT_MINT_PILL
        return NewsProject(
            title = "ফ্যাক্ট সিনেমা প্রতিবেদন",
            templateId = template.id,
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF2EF2A7L,
            accentColorHex = 0xFF00E5FFL,
            lowerThirdStyle = template.lowerThirdStyle,
            liveBadgeLabel = "",
            headlineText = "বিশেষ অনুসন্ধানী প্রতিবেদন",
            tickerText = "",
            scriptText = script,
            contentStyle = AutoContentStyle.DEFENSE_GEO_2D,
            visualMode = AutoVisualMode.FACT_DOC_CINEMA,
            showLiveBadge = false,
            showLowerThird = false,
            showTicker = false,
            showProgressBar = true,
            clips = generated.sceneClips,
            animatedStickers = emptyList(),
            textOverlays = emptyList(),
            subtitles = SubtitleStyleConfig(
                enabled = true,
                fileName = "Auto_FactDoc_Cinema.srt",
                preset = mintPreset,
                animation = SubtitleAnimation.WORD_HIGHLIGHT,
                lineMode = SubtitleLineMode.MULTILINE,
                yNorm = 0.84f,
                textColorArgb = mintPreset.defaultTextArgb,
                highlightColorArgb = mintPreset.defaultHighlightArgb,
                strokeColorArgb = mintPreset.defaultStrokeArgb,
                cues = generated.cues
            ),
            audio = AudioConfig(
                bgmPresetId = "doc_suspense_drone",
                bgmName = "doc_suspense_drone",
                bgmVolume = g.defaultBgmVolume.coerceIn(0.18f, 0.34f),
                autoDucking = true,
                voiceBoost = true,
                sfxOnTransitions = false
            ),
            logo = if (g.defaultLogoEnabled && !g.defaultLogoUri.isNullOrBlank()) {
                g.toLogoConfig()
            } else {
                LogoConfig(enabled = false)
            }
        )
    }

    fun openProject(project: NewsProject) {
        pause()
        clearHistory()
        val g = studioSettings.value
        frameRenderer.globalOverlaySettings = g
        val synced = project.copy(
            showLiveBadge = g.globalNewsOverlayEnabled && g.globalBreakingBoxEnabled,
            showLowerThird = g.globalNewsOverlayEnabled && g.globalHeadlineBoxEnabled,
            showTicker = g.globalNewsOverlayEnabled && g.globalTickerEnabled,
            lowerThirdStyle = if (g.globalApplyStyleToAll) g.globalLowerThirdStyle else project.lowerThirdStyle
        )
        _currentProject.value = synced
        _selectedClipId.value = synced.clips.firstOrNull()?.id
        _playheadMs.value = 0L
        warmUpCatalogInBackground()
    }

    fun deleteProject(projectId: String) {
        viewModelScope.launch {
            repository.deleteProject(projectId)
        }
    }

    fun setActiveToolTab(tab: EditorToolTab) {
        _activeToolTab.value = tab
    }

    fun selectClip(clipId: String?) {
        _selectedClipId.value = clipId
    }

    fun undo() {
        if (undoStack.isEmpty()) return
        val prev = undoStack.removeLast()
        redoStack.addLast(_currentProject.value)
        _currentProject.value = prev
        syncHistoryFlags()
        scheduleAutoSave(prev)
    }

    fun redo() {
        if (redoStack.isEmpty()) return
        val next = redoStack.removeLast()
        undoStack.addLast(_currentProject.value)
        _currentProject.value = next
        syncHistoryFlags()
        scheduleAutoSave(next)
    }

    private fun clearHistory() {
        undoStack.clear()
        redoStack.clear()
        syncHistoryFlags()
    }

    private fun syncHistoryFlags() {
        _canUndo.value = undoStack.isNotEmpty()
        _canRedo.value = redoStack.isNotEmpty()
    }

    private fun buildSampleClips(template: NewsTemplate): List<MediaClip> {
        val uris = listOf(
            "drawable://img_sample_news_city" to "Capital Skyline",
            "drawable://img_sample_news_tech" to "Financial District",
            "drawable://img_studio_hero" to "Broadcast Desk"
        )
        return uris.mapIndexed { idx, (uri, title) ->
            MediaClip(
                uri = uri,
                type = ClipType.PHOTO,
                title = title,
                durationMs = template.defaultClipDurationMs,
                motionPreset = template.defaultMotionCycle[idx % template.defaultMotionCycle.size],
                transitionOut = template.defaultTransitionCycle[idx % template.defaultTransitionCycle.size],
                filter = template.defaultFilter
            )
        }
    }

    fun addVisualMediaUris(uris: List<Uri>) {
        if (uris.isEmpty()) return
        viewModelScope.launch {
            val project = _currentProject.value
            val template = NewsTemplateCatalog.getById(project.templateId)
            val startIndex = project.clips.size

            val newClips = withContext(Dispatchers.IO) {
                uris.mapIndexed { offset, uri ->
                    runCatching {
                        context.contentResolver.takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                        )
                    }
                    val mime = context.contentResolver.getType(uri) ?: ""
                    val isVideo = mime.startsWith("video/")
                    val dur = if (isVideo) {
                        bitmapLoader.probeVideoDurationMs(uri).coerceIn(1500L, 60_000L)
                    } else {
                        template.defaultClipDurationMs
                    }
                    val idx = startIndex + offset
                    MediaClip(
                        uri = uri.toString(),
                        type = if (isVideo) ClipType.VIDEO else ClipType.PHOTO,
                        title = queryDisplayName(uri) ?: if (isVideo) "Video ${idx + 1}" else "Photo ${idx + 1}",
                        durationMs = dur,
                        sourceDurationMs = dur,
                        trimStartMs = 0L,
                        trimEndMs = dur,
                        motionPreset = if (isVideo) {
                            PhotoMotionPreset.STATIC
                        } else {
                            template.defaultMotionCycle[idx % template.defaultMotionCycle.size]
                        },
                        transitionOut = template.defaultTransitionCycle[idx % template.defaultTransitionCycle.size],
                        filter = template.defaultFilter
                    )
                }
            }

            val latest = _currentProject.value
            val hadRealBefore = hasRealFootage(latest.clips)
            val keptExisting = latest.clips.filter {
                it.type != ClipType.ANIMATED_SCENE || it.pinnedKind != null || it.pinnedCatalogId.isNotBlank() || hadRealBefore
            }
            val combined = applyNewsMotionToPhotoClips(keptExisting + newClips, latest.autoEditMode)
            val syncedClips = if (keptExisting.isEmpty() &&
                (latest.audio.voiceoverDurationMs > 1000L || latest.subtitles.cues.isNotEmpty())
            ) {
                val targetDur = maxOf(
                    latest.audio.voiceoverDurationMs,
                    latest.subtitles.cues.maxOfOrNull { it.endMs } ?: 0L
                )
                if (targetDur > 1000L) OfflineStoryboardEngine.syncClipsToExactDuration(combined, targetDur) else combined
            } else {
                combined
            }
            val withMedia = latest.copy(
                clips = syncedClips,
                animatedStickers = if (hadRealBefore) latest.animatedStickers else emptyList(),
                textOverlays = if (latest.textMotionOnFootageEnabled) latest.textOverlays else emptyList()
            )
            val finalProject = syncCustomAssetAutoOverlaysForProject(
                project = withMedia,
                customAssetsList = customAssets.value,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = hadRealBefore
            )
            updateProject(finalProject)
            if (_selectedClipId.value == null || !hadRealBefore) {
                _selectedClipId.value = syncedClips.firstOrNull()?.id
            }
        }
    }

    suspend fun inspectPickedMediaUris(uris: List<Uri>): Pair<List<Uri>, List<PendingVideoImport>> = withContext(Dispatchers.IO) {
        val photos = mutableListOf<Uri>()
        val videos = mutableListOf<PendingVideoImport>()
        uris.forEachIndexed { idx, uri ->
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            val mime = context.contentResolver.getType(uri) ?: ""
            if (mime.startsWith("video/")) {
                val meta = bitmapLoader.probeVideoMetadata(uri)
                val dur = meta.durationMs.coerceIn(1500L, 180_000L)
                videos.add(
                    PendingVideoImport(
                        uri = uri,
                        title = queryDisplayName(uri) ?: "Video ${idx + 1}",
                        durationMs = dur,
                        width = meta.width,
                        height = meta.height
                    )
                )
            } else {
                photos.add(uri)
            }
        }
        photos to videos
    }

    fun addConfiguredVideoClips(configs: List<ConfiguredVideoImport>) {
        if (configs.isEmpty()) return
        val project = _currentProject.value
        val template = NewsTemplateCatalog.getById(project.templateId)
        val hadRealBefore = hasRealFootage(project.clips)
        val keptExisting = project.clips.filter {
            it.type != ClipType.ANIMATED_SCENE || it.pinnedKind != null || it.pinnedCatalogId.isNotBlank() || hadRealBefore
        }
        val startIndex = keptExisting.size
        val newClips = configs.mapIndexed { offset, cfg ->
            val safeEnd = cfg.trimEndMs.coerceIn(800L, cfg.sourceDurationMs.coerceAtLeast(1500L))
            val safeStart = cfg.trimStartMs.coerceIn(0L, (safeEnd - 800L).coerceAtLeast(0L))
            val trimmedDur = (safeEnd - safeStart).coerceAtLeast(800L)
            val idx = startIndex + offset
            MediaClip(
                uri = cfg.uri.toString(),
                type = ClipType.VIDEO,
                title = cfg.title,
                durationMs = trimmedDur,
                sourceDurationMs = cfg.sourceDurationMs.coerceAtLeast(safeEnd),
                trimStartMs = safeStart,
                trimEndMs = safeEnd,
                cropLeft = cfg.cropLeft.coerceIn(0f, 0.85f),
                cropTop = cfg.cropTop.coerceIn(0f, 0.85f),
                cropRight = cfg.cropRight.coerceIn(cfg.cropLeft + 0.15f, 1f),
                cropBottom = cfg.cropBottom.coerceIn(cfg.cropTop + 0.15f, 1f),
                motionPreset = PhotoMotionPreset.STATIC,
                transitionOut = project.autoEditMode.transitionCycle[idx % project.autoEditMode.transitionCycle.size],
                filter = template.defaultFilter
            )
        }
        val updatedClips = applyNewsMotionToPhotoClips(keptExisting + newClips, project.autoEditMode)
        val withMedia = project.copy(
            clips = updatedClips,
            animatedStickers = if (hadRealBefore) project.animatedStickers else emptyList(),
            textOverlays = if (project.textMotionOnFootageEnabled) project.textOverlays else emptyList()
        )
        updateProject(
            syncCustomAssetAutoOverlaysForProject(
                project = withMedia,
                customAssetsList = customAssets.value,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = hadRealBefore
            )
        )
        if (_selectedClipId.value == null || newClips.isNotEmpty()) {
            _selectedClipId.value = newClips.firstOrNull()?.id ?: _selectedClipId.value
        }
    }

    fun applyClipTrimAndCrop(
        clipId: String,
        trimStartMs: Long,
        trimEndMs: Long,
        cropLeft: Float,
        cropTop: Float,
        cropRight: Float,
        cropBottom: Float
    ) {
        updateClip(clipId, recordUndo = true) { clip ->
            val maxSource = clip.sourceDurationMs.coerceAtLeast(clip.durationMs).coerceAtLeast(1500L)
            val safeEnd = if (clip.type == ClipType.VIDEO) trimEndMs.coerceIn(800L, maxSource) else clip.trimEndMs
            val safeStart = if (clip.type == ClipType.VIDEO) trimStartMs.coerceIn(0L, (safeEnd - 800L).coerceAtLeast(0L)) else clip.trimStartMs
            val nextDur = if (clip.type == ClipType.VIDEO) (safeEnd - safeStart).coerceAtLeast(800L) else clip.durationMs
            val cl = cropLeft.coerceIn(0f, 0.85f)
            val ct = cropTop.coerceIn(0f, 0.85f)
            val cr = cropRight.coerceIn(cl + 0.15f, 1f)
            val cb = cropBottom.coerceIn(ct + 0.15f, 1f)
            clip.copy(
                durationMs = nextDur,
                trimStartMs = safeStart,
                trimEndMs = safeEnd,
                cropLeft = cl,
                cropTop = ct,
                cropRight = cr,
                cropBottom = cb
            )
        }
    }

    fun addSamplePhotosToCurrentProject() {
        val project = _currentProject.value
        val template = NewsTemplateCatalog.getById(project.templateId)
        val samples = buildSampleClips(template)
        updateProject(project.copy(clips = project.clips + samples))
        if (_selectedClipId.value == null) {
            _selectedClipId.value = samples.firstOrNull()?.id
        }
    }

    fun moveClip(fromIndex: Int, toIndex: Int) {
        val list = _currentProject.value.clips.toMutableList()
        if (fromIndex !in list.indices || toIndex !in list.indices || fromIndex == toIndex) return
        val item = list.removeAt(fromIndex)
        list.add(toIndex, item)
        updateProject(_currentProject.value.copy(clips = list))
    }

    fun updateClip(clipId: String, recordUndo: Boolean = true, transform: (MediaClip) -> MediaClip) {
        val updated = _currentProject.value.clips.map { if (it.id == clipId) transform(it) else it }
        updateProject(_currentProject.value.copy(clips = updated), recordUndo = recordUndo)
    }

    /**
     * Returns merged 2.2s-6.5s visual beats for the current project without modifying the
     * underlying word-by-word [SubtitleCue] list.
     */
    fun getMergedVisualBeats(): List<com.example.engine.VisualBeat> {
        val proj = _currentProject.value
        return if (proj.subtitles.cues.isNotEmpty()) {
            com.example.engine.CueMerger.mergeCuesIntoBeats(proj.subtitles.cues)
        } else {
            com.example.engine.CueMerger.buildBeatsFromClips(proj.clips, emptyList())
        }
    }

    /**
     * 1-tap Draft Override per clip (`Map`, `Quote`, `Stat`, `Custom`, `Clean`):
     * switches the selected clip cleanly using all merged SRT cues across the beat,
     * removes overlapping built-in stickers, and suppresses overlapping "মূল তথ্য" fact cards
     * when `MAP` or `CUSTOM` is active so live preview and MP4 export stay 100% identical.
     * Returns `false` only when `CUSTOM` is tapped while the user's custom vault is empty.
     */
    fun applyQuickSceneOverride(clipId: String, override: QuickSceneOverride): Boolean {
        val proj = _currentProject.value
        val idx = proj.clips.indexOfFirst { it.id == clipId }
        if (idx < 0) return false

        var clipStartMs = 0L
        for (i in 0 until idx) {
            clipStartMs += proj.clips[i].durationMs
        }
        val targetClip = proj.clips[idx]
        val clipEndMs = clipStartMs + targetClip.durationMs

        // Combine all overlapping cues belonging to this merged visual beat (never mutating proj.subtitles.cues)
        val overlappingCues = proj.subtitles.cues.filter { cue ->
            cue.startMs < clipEndMs && cue.endMs > clipStartMs
        }
        val cueText = overlappingCues.joinToString(" ") { it.text.replace('\n', ' ').trim() }
            .trim()
            .ifBlank { targetClip.title }

        val (newClip, applied) = NewsMatchSafetyEngine.applyQuickOverrideToClip(
            clip = targetClip,
            override = override,
            cueText = cueText,
            customVault = customAssets.value,
            clipIndex = idx
        )
        if (!applied) return false

        val updatedClips = proj.clips.toMutableList().apply {
            this[idx] = newClip
        }
        // Clear overlapping stickers on this clip's time range so the overridden scene stays 100% clean
        val cleanedStickers = proj.animatedStickers.filterNot { st ->
            st.startMs < clipEndMs && st.endMs > clipStartMs
        }
        // Suppress overlapping "মূল তথ্য" / fact-card text overlays when MAP or CUSTOM override is active
        val hideFactCards = !com.example.engine.RenderGuard.shouldShowFactCard(override = override)
        val cleanedOverlays = if (hideFactCards) {
            proj.textOverlays.filterNot { ov ->
                ov.startMs < clipEndMs &&
                    ov.endMs > clipStartMs &&
                    com.example.engine.RenderGuard.isFactCardOverlay(ov)
            }
        } else {
            proj.textOverlays
        }
        updateProject(
            proj.copy(
                clips = updatedClips,
                animatedStickers = cleanedStickers,
                textOverlays = cleanedOverlays
            ),
            recordUndo = true
        )
        _playheadMs.value = (clipStartMs + 120L).coerceAtMost((clipEndMs - 1L).coerceAtLeast(clipStartMs))
        return true
    }

    /**
     * Runs the 3-Layer Auto-Resolver (`PackSceneResolver` + `assets/pack_manifest.json`) across
     * merged 2.2s-6.5s beats and assigns 3 locked slots (Background + Hero Subject + Caption)
     * plus Camera Presets to the project's clips while preserving untouched word-by-word cues
     * and Custom Vault / channel watermark priority.
     */
    fun applyAutoPackSceneSlots(): Int {
        val proj = _currentProject.value
        val beats = getMergedVisualBeats()
        if (beats.isEmpty()) return 0

        val manifest = com.example.engine.PackManifestLoader.load(getApplication())
        val resolvedScenes = com.example.engine.PackSceneResolver.resolveBeats(
            beats = beats,
            manifest = manifest,
            customAssets = customAssets.value,
            strictNewsSafety = true
        )

        val newClips = resolvedScenes.mapIndexed { idx, scene ->
            val durMs = scene.beat.durationMs.coerceAtLeast(2200L)
            val customAsset = scene.matchedCustomAsset
            val slots = scene.toSceneSlotConfig()
            if (customAsset != null) {
                MediaClip(
                    uri = customAsset.imageUri,
                    type = ClipType.PHOTO,
                    title = customAsset.name.ifBlank { scene.beat.mergedText.take(28) },
                    durationMs = durMs,
                    sourceDurationMs = durMs,
                    trimEndMs = durMs,
                    motionPreset = when (scene.cameraPreset) {
                        CameraPreset.PAN_LEFT_TO_RIGHT -> PhotoMotionPreset.PAN_RIGHT
                        CameraPreset.FOCUS_PULSE -> PhotoMotionPreset.POP_PUNCH
                        else -> PhotoMotionPreset.ZOOM_IN
                    },
                    transitionOut = NewsTransition.CROSSFADE,
                    sceneThemeId = slots.backgroundSlotId,
                    sceneSlots = slots
                )
            } else {
                MediaClip(
                    uri = "",
                    type = ClipType.ANIMATED_SCENE,
                    title = scene.heroEntry?.bnLabel?.ifBlank { scene.backgroundEntry.bnLabel }
                        ?: scene.backgroundEntry.bnLabel.ifBlank { "Beat ${idx + 1}" },
                    durationMs = durMs,
                    sourceDurationMs = durMs,
                    trimEndMs = durMs,
                    motionPreset = PhotoMotionPreset.ZOOM_IN,
                    transitionOut = NewsTransition.CROSSFADE,
                    sceneThemeId = slots.backgroundSlotId,
                    sceneSlots = slots
                )
            }
        }

        // Remove overlapping built-in stickers so the 3-slot flat-vector editorial layout stays spotless
        updateProject(
            proj.copy(
                clips = newClips,
                animatedStickers = emptyList()
            ),
            recordUndo = true
        )
        _selectedClipId.value = newClips.firstOrNull()?.id
        _playheadMs.value = 0L
        return newClips.size
    }

    fun updateClipCameraPreset(clipId: String, preset: CameraPreset) {
        updateClip(clipId, recordUndo = true) { clip ->
            val currentSlots = clip.sceneSlots ?: SceneSlotConfig(
                backgroundSlotId = clip.sceneThemeId.ifBlank { "backdrop_navy_editorial_grid" },
                heroSubjectSlotId = "editorial_card",
                captionLocked = true
            )
            val updatedSlots = if (preset == CameraPreset.SPLIT_VS_COMPOSER && currentSlots.splitLeftLabel.isBlank()) {
                currentSlots.copy(
                    cameraPreset = preset,
                    splitLeftLabel = "পক্ষ ক",
                    splitRightLabel = "পক্ষ খ"
                )
            } else {
                currentSlots.copy(cameraPreset = preset)
            }
            clip.copy(
                motionPreset = when (preset) {
                    CameraPreset.SLOW_ZOOM_IN, CameraPreset.HOLD_ZOOM -> PhotoMotionPreset.ZOOM_IN
                    CameraPreset.PAN_LEFT_TO_RIGHT -> PhotoMotionPreset.PAN_RIGHT
                    CameraPreset.FOCUS_PULSE -> PhotoMotionPreset.POP_PUNCH
                    CameraPreset.SPLIT_VS_COMPOSER -> PhotoMotionPreset.STATIC
                },
                sceneSlots = updatedSlots
            )
        }
    }

    fun cycleClipSceneSlot(clipId: String, slotKind: com.example.engine.PackItemKind) {
        val manifest = com.example.engine.PackManifestLoader.load(getApplication())
        val pool = when (slotKind) {
            com.example.engine.PackItemKind.MAP -> manifest.itemsOfKind(com.example.engine.PackItemKind.MAP)
            com.example.engine.PackItemKind.BACKDROP -> manifest.itemsOfKind(com.example.engine.PackItemKind.BACKDROP)
            com.example.engine.PackItemKind.CUTOUT -> manifest.itemsOfKind(com.example.engine.PackItemKind.CUTOUT).filter { it.safeForNews }
            com.example.engine.PackItemKind.OVERLAY -> manifest.itemsOfKind(com.example.engine.PackItemKind.OVERLAY).filter { it.safeForNews }
        }
        if (pool.isEmpty()) return

        updateClip(clipId, recordUndo = true) { clip ->
            val cur = clip.sceneSlots ?: SceneSlotConfig(
                backgroundSlotId = clip.sceneThemeId.ifBlank { "backdrop_navy_editorial_grid" },
                heroSubjectSlotId = "editorial_card"
            )
            when (slotKind) {
                com.example.engine.PackItemKind.MAP, com.example.engine.PackItemKind.BACKDROP -> {
                    val curIdx = pool.indexOfFirst { it.id == cur.backgroundSlotId }
                    val next = pool[(curIdx + 1) % pool.size]
                    clip.copy(
                        type = if (clip.type == ClipType.PHOTO) clip.type else ClipType.ANIMATED_SCENE,
                        title = next.bnLabel.ifBlank { clip.title },
                        sceneThemeId = next.id,
                        sceneSlots = cur.copy(
                            backgroundSlotId = next.id,
                            mapRouteId = if (next.kind == com.example.engine.PackItemKind.MAP) {
                                com.example.engine.SouthAsiaMapLayerPack.resolveRouteForSymbol(next.fallbackSymbol)?.id.orEmpty()
                            } else {
                                ""
                            },
                            usedEditorialFallback = false
                        )
                    )
                }
                com.example.engine.PackItemKind.CUTOUT -> {
                    val curIdx = pool.indexOfFirst { it.id == cur.heroSubjectSlotId }
                    val next = pool[(curIdx + 1) % pool.size]
                    clip.copy(
                        type = if (clip.type == ClipType.PHOTO) clip.type else ClipType.ANIMATED_SCENE,
                        title = next.bnLabel.ifBlank { clip.title },
                        sceneSlots = cur.copy(
                            backgroundSlotId = cur.backgroundSlotId.ifBlank { "backdrop_navy_editorial_grid" },
                            heroSubjectSlotId = next.id,
                            usedEditorialFallback = false
                        )
                    )
                }
                com.example.engine.PackItemKind.OVERLAY -> {
                    val curIdx = pool.indexOfFirst { it.id == cur.overlaySlotId }
                    val next = pool[(curIdx + 1) % pool.size]
                    clip.copy(
                        sceneSlots = cur.copy(
                            backgroundSlotId = cur.backgroundSlotId.ifBlank { "backdrop_navy_editorial_grid" },
                            overlaySlotId = next.id
                        )
                    )
                }
            }
        }
    }

    fun exportStoryboardJsonToUri(uri: Uri, onDone: (Boolean) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val ok = runCatching {
                val json = com.example.engine.StoryboardJsonCodec.exportStoryboardJson(
                    project = _currentProject.value,
                    beats = getMergedVisualBeats()
                )
                getApplication<Application>().contentResolver.openOutputStream(uri)?.use { out ->
                    out.write(json.toByteArray(Charsets.UTF_8))
                } ?: return@runCatching false
                true
            }.getOrDefault(false)
            withContext(Dispatchers.Main) { onDone(ok) }
        }
    }

    fun importStoryboardJsonString(rawJson: String): Boolean {
        val parsed = com.example.engine.StoryboardJsonCodec.importStoryboardJson(rawJson) ?: return false
        val proj = _currentProject.value
        val updated = proj.copy(
            title = parsed.title,
            aspectRatio = parsed.aspectRatio,
            headlineText = parsed.headlineText.ifBlank { proj.headlineText },
            tickerText = parsed.tickerText.ifBlank { proj.tickerText },
            clips = parsed.clips.ifEmpty { proj.clips },
            subtitles = proj.subtitles.copy(
                font = parsed.subtitleFont,
                cues = parsed.cues.ifEmpty { proj.subtitles.cues }
            )
        )
        updateProject(updated, recordUndo = true)
        _selectedClipId.value = updated.clips.firstOrNull()?.id
        _playheadMs.value = 0L
        return true
    }

    fun importStoryboardJsonFromUri(uri: Uri, onDone: (Boolean) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val raw = runCatching {
                getApplication<Application>().contentResolver.openInputStream(uri)
                    ?.bufferedReader(Charsets.UTF_8)
                    ?.use { it.readText() }
            }.getOrNull()
            val ok = if (!raw.isNullOrBlank()) {
                withContext(Dispatchers.Main) { importStoryboardJsonString(raw) }
            } else {
                false
            }
            withContext(Dispatchers.Main) { onDone(ok) }
        }
    }

    fun duplicateClip(clipId: String) {
        val list = _currentProject.value.clips.toMutableList()
        val idx = list.indexOfFirst { it.id == clipId }
        if (idx < 0) return
        val copy = list[idx].copy(id = UUID.randomUUID().toString(), title = "${list[idx].title} (Copy)")
        list.add(idx + 1, copy)
        updateProject(_currentProject.value.copy(clips = list))
        _selectedClipId.value = copy.id
    }

    fun splitClipAtPlayhead(clipId: String) {
        val list = _currentProject.value.clips.toMutableList()
        val idx = list.indexOfFirst { it.id == clipId }
        if (idx < 0) return
        val target = list[idx]
        if (target.durationMs < 2000L) return
        val half = target.durationMs / 2L
        val first = target.copy(
            durationMs = half,
            trimEndMs = target.trimStartMs + half
        )
        val second = target.copy(
            id = UUID.randomUUID().toString(),
            title = "${target.title} B",
            durationMs = target.durationMs - half,
            trimStartMs = target.trimStartMs + half
        )
        list[idx] = first
        list.add(idx + 1, second)
        updateProject(_currentProject.value.copy(clips = list))
    }

    fun removeClip(clipId: String) {
        val updated = _currentProject.value.clips.filterNot { it.id == clipId }
        updateProject(_currentProject.value.copy(clips = updated))
        if (_selectedClipId.value == clipId) {
            _selectedClipId.value = updated.firstOrNull()?.id
        }
    }

    fun autoAnimateAllClips() {
        val updated = applyNewsMotionToPhotoClips(_currentProject.value.clips)
        updateProject(_currentProject.value.copy(clips = updated))
    }

    fun applyFitModeToAll(mode: FitMode) {
        val updated = _currentProject.value.clips.map { it.copy(fitMode = mode) }
        updateProject(_currentProject.value.copy(clips = updated))
    }

    fun applyFilterToAll(filter: NewsFilter) {
        val updated = _currentProject.value.clips.map { it.copy(filter = filter) }
        updateProject(_currentProject.value.copy(clips = updated))
    }

    fun fitClipDurationsToVoiceover() {
        val project = _currentProject.value
        val voDur = project.audio.voiceoverDurationMs
        if (voDur <= 1500L || project.clips.isEmpty()) return
        val perClip = (voDur / project.clips.size).coerceIn(1500L, 15000L)
        val updated = project.clips.map { clip ->
            if (clip.type == ClipType.PHOTO) clip.copy(durationMs = perClip) else clip
        }
        updateProject(project.copy(clips = updated))
    }

    fun applyAutoEditMode(mode: AutoEditMode, adjustPhotoDuration: Boolean = true) {
        val p = _currentProject.value
        val hasTimedLock = p.audio.voiceoverUri != null || p.subtitles.cues.isNotEmpty()
        val updatedClips = p.clips.mapIndexed { idx, clip ->
            val nextDur = if (adjustPhotoDuration && !hasTimedLock && clip.type != ClipType.VIDEO) {
                mode.defaultClipDurationMs
            } else {
                clip.durationMs
            }
            clip.copy(
                durationMs = nextDur,
                trimEndMs = if (clip.type == ClipType.VIDEO) clip.trimEndMs else nextDur,
                motionPreset = if (clip.type == ClipType.VIDEO) {
                    PhotoMotionPreset.STATIC
                } else {
                    mode.motionCycle[idx % mode.motionCycle.size]
                },
                transitionOut = mode.transitionCycle[idx % mode.transitionCycle.size],
                filter = mode.defaultFilter
            )
        }
        updateProject(
            p.copy(
                autoEditMode = mode,
                lowerThirdStyle = if (studioSettings.value.globalApplyStyleToAll) p.lowerThirdStyle else mode.lowerThirdStyle,
                clips = updatedClips
            )
        )
    }

    fun applyTemplateToCurrentProject(template: NewsTemplate) {
        val p = _currentProject.value
        val updatedClips = p.clips.mapIndexed { idx, clip ->
            clip.copy(
                motionPreset = if (clip.type != ClipType.VIDEO) {
                    template.defaultMotionCycle[idx % template.defaultMotionCycle.size]
                } else {
                    PhotoMotionPreset.STATIC
                },
                transitionOut = template.defaultTransitionCycle[idx % template.defaultTransitionCycle.size],
                filter = template.defaultFilter
            )
        }
        updateProject(
            p.copy(
                templateId = template.id,
                aspectRatio = template.aspectRatio,
                primaryColorHex = template.primaryColorHex,
                accentColorHex = template.accentColorHex,
                lowerThirdStyle = if (studioSettings.value.globalApplyStyleToAll) p.lowerThirdStyle else template.lowerThirdStyle,
                liveBadgeLabel = template.defaultBadgeLabel,
                clips = updatedClips,
                audio = if (p.audio.bgmUri == null) {
                    p.audio.copy(bgmPresetId = template.defaultBgmPresetId)
                } else {
                    p.audio
                }
            )
        )
    }

    fun updateAspectRatio(ratio: AspectRatioOption) {
        updateProject(_currentProject.value.copy(aspectRatio = ratio))
    }

    fun saveAspectRatioAsDefault(ratio: AspectRatioOption) {
        updateProject(_currentProject.value.copy(aspectRatio = ratio))
        viewModelScope.launch {
            prefs.saveDefaultAspectRatio(ratio)
        }
    }

    fun saveDefaultResolution(resolution: ExportResolution) {
        viewModelScope.launch {
            prefs.saveDefaultResolution(resolution)
        }
    }

    fun updateGlobalNewsOverlaySettings(
        masterEnabled: Boolean = studioSettings.value.globalNewsOverlayEnabled,
        headlineBoxEnabled: Boolean = studioSettings.value.globalHeadlineBoxEnabled,
        breakingBoxEnabled: Boolean = studioSettings.value.globalBreakingBoxEnabled,
        tickerEnabled: Boolean = studioSettings.value.globalTickerEnabled,
        lowerThirdStyle: LowerThirdStyle = studioSettings.value.globalLowerThirdStyle,
        applyStyleToAll: Boolean = studioSettings.value.globalApplyStyleToAll
    ) {
        val updatedSettings = studioSettings.value.copy(
            globalNewsOverlayEnabled = masterEnabled,
            globalHeadlineBoxEnabled = headlineBoxEnabled,
            globalBreakingBoxEnabled = breakingBoxEnabled,
            globalTickerEnabled = tickerEnabled,
            globalLowerThirdStyle = lowerThirdStyle,
            globalApplyStyleToAll = applyStyleToAll
        )
        frameRenderer.globalOverlaySettings = updatedSettings
        viewModelScope.launch {
            prefs.saveGlobalNewsOverlaySettings(
                masterEnabled = masterEnabled,
                headlineBoxEnabled = headlineBoxEnabled,
                breakingBoxEnabled = breakingBoxEnabled,
                tickerEnabled = tickerEnabled,
                lowerThirdStyle = lowerThirdStyle,
                applyStyleToAll = applyStyleToAll
            )
        }
        val curr = _currentProject.value
        updateProject(
            curr.copy(
                showLiveBadge = masterEnabled && breakingBoxEnabled,
                showLowerThird = masterEnabled && headlineBoxEnabled,
                showTicker = masterEnabled && tickerEnabled,
                lowerThirdStyle = if (applyStyleToAll) lowerThirdStyle else curr.lowerThirdStyle
            ),
            recordUndo = false
        )
    }

    fun updateGlobalNewsOverlayTexts(
        breakingBadgeText: String = studioSettings.value.globalBreakingBadgeText,
        headlineText: String = studioSettings.value.globalHeadlineText,
        tickerText: String = studioSettings.value.globalTickerText
    ) {
        val updatedSettings = studioSettings.value.copy(
            globalBreakingBadgeText = breakingBadgeText,
            globalHeadlineText = headlineText,
            globalTickerText = tickerText
        )
        frameRenderer.globalOverlaySettings = updatedSettings
        viewModelScope.launch {
            prefs.saveGlobalNewsOverlayTexts(
                breakingBadgeText = breakingBadgeText,
                headlineText = headlineText,
                tickerText = tickerText
            )
        }
        val curr = _currentProject.value
        updateProject(
            curr.copy(
                liveBadgeLabel = breakingBadgeText.trim().ifBlank { curr.liveBadgeLabel },
                headlineText = headlineText.trim().ifBlank { curr.headlineText },
                tickerText = tickerText.trim().ifBlank { curr.tickerText }
            ),
            recordUndo = false
        )
    }

    fun updateNewsText(
        title: String = _currentProject.value.title,
        headline: String = _currentProject.value.headlineText,
        subHeadline: String = _currentProject.value.subHeadlineText,
        ticker: String = _currentProject.value.tickerText,
        sourceCredit: String = _currentProject.value.sourceCredit,
        liveBadgeLabel: String = _currentProject.value.liveBadgeLabel,
        showLiveBadge: Boolean = _currentProject.value.showLiveBadge,
        showLowerThird: Boolean = _currentProject.value.showLowerThird,
        showTicker: Boolean = _currentProject.value.showTicker,
        lowerThirdStyle: LowerThirdStyle = _currentProject.value.lowerThirdStyle
    ) {
        val styleChanged = lowerThirdStyle != _currentProject.value.lowerThirdStyle
        if (styleChanged && studioSettings.value.globalApplyStyleToAll) {
            val s = studioSettings.value.copy(globalLowerThirdStyle = lowerThirdStyle)
            frameRenderer.globalOverlaySettings = s
            viewModelScope.launch {
                prefs.saveGlobalNewsOverlaySettings(
                    masterEnabled = s.globalNewsOverlayEnabled,
                    headlineBoxEnabled = s.globalHeadlineBoxEnabled,
                    breakingBoxEnabled = s.globalBreakingBoxEnabled,
                    tickerEnabled = s.globalTickerEnabled,
                    lowerThirdStyle = lowerThirdStyle,
                    applyStyleToAll = true
                )
            }
        }
        updateProject(
            _currentProject.value.copy(
                title = title,
                headlineText = headline,
                subHeadlineText = subHeadline,
                tickerText = ticker,
                sourceCredit = sourceCredit,
                liveBadgeLabel = liveBadgeLabel,
                showLiveBadge = showLiveBadge,
                showLowerThird = showLowerThird,
                showTicker = showTicker,
                lowerThirdStyle = lowerThirdStyle
            ),
            recordUndo = false
        )
    }

    fun updateScriptText(script: String) {
        updateProject(_currentProject.value.copy(scriptText = script), recordUndo = false)
    }

    fun updateContentStyle(style: AutoContentStyle) {
        updateProject(_currentProject.value.copy(contentStyle = style))
    }

    fun toggleProgressBar(enabled: Boolean) {
        updateProject(_currentProject.value.copy(showProgressBar = enabled))
    }

    fun sendScriptToTickerAndHeadline() {
        val proj = _currentProject.value
        val raw = proj.scriptText.trim().ifBlank {
            proj.subtitles.cues.joinToString(" ") { it.text }.trim()
        }
        if (raw.isBlank()) return
        val firstSentence = raw.split(Regex("[.।!?\\n]")).firstOrNull { it.isNotBlank() }?.trim() ?: raw
        val tickerStr = raw.replace('\n', ' ').trim() + " • "
        updateProject(
            proj.copy(
                headlineText = firstSentence.take(90),
                tickerText = tickerStr,
                showLowerThird = true,
                showTicker = true
            )
        )
    }

    fun addTextOverlay(
        text: String,
        style: OverlayStyle,
        yNorm: Float = 0.25f,
        gradient: GradientConfig = GradientConfig(),
        blendMode: LayerBlendMode = LayerBlendMode.NORMAL
    ) {
        if (text.isBlank()) return
        val total = _currentProject.value.totalDurationMs.coerceAtLeast(5000L)
        val item = TextOverlayItem(
            text = text.trim(),
            startMs = _playheadMs.value.coerceAtMost(total - 1000L),
            endMs = (_playheadMs.value + 4000L).coerceAtMost(total),
            yNorm = yNorm,
            style = style,
            gradient = gradient,
            blendMode = blendMode
        )
        updateProject(_currentProject.value.copy(textOverlays = _currentProject.value.textOverlays + item))
    }

    fun updateTextOverlay(
        id: String,
        recordUndo: Boolean = true,
        transform: (TextOverlayItem) -> TextOverlayItem
    ) {
        val updated = _currentProject.value.textOverlays.map {
            if (it.id == id) transform(it) else it
        }
        updateProject(_currentProject.value.copy(textOverlays = updated), recordUndo = recordUndo)
    }

    fun removeTextOverlay(id: String) {
        updateProject(
            _currentProject.value.copy(
                textOverlays = _currentProject.value.textOverlays.filterNot { it.id == id }
            )
        )
    }

    fun addOverlayVideoUri(uri: Uri, asFullScreenVfx: Boolean = false) {
        viewModelScope.launch {
            val (title, srcDurMs) = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.takePersistableUriPermission(
                        uri,
                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                    )
                }
                val disp = queryDisplayName(uri) ?: "Overlay Video"
                val dur = bitmapLoader.probeVideoDurationMs(uri).coerceIn(1000L, 300_000L)
                disp to dur
            }
            val proj = _currentProject.value
            val totalDur = proj.totalDurationMs.coerceAtLeast(srcDurMs).coerceAtLeast(5000L)
            val start = if (asFullScreenVfx) 0L else _playheadMs.value.coerceIn(0L, (totalDur - 1000L).coerceAtLeast(0L))
            val end = if (asFullScreenVfx) totalDur else (start + srcDurMs.coerceAtLeast(4000L)).coerceAtMost(totalDur)
            val item = OverlayVideoItem(
                uri = uri.toString(),
                title = title,
                startMs = start,
                endMs = end.coerceAtLeast(start + 1000L),
                sourceDurationMs = srcDurMs,
                xNorm = 0.50f,
                yNorm = if (asFullScreenVfx) 0.50f else 0.30f,
                scale = if (asFullScreenVfx) 1.0f else 0.56f,
                opacity = if (asFullScreenVfx) 0.78f else 0.96f,
                blendMode = if (asFullScreenVfx) LayerBlendMode.SCREEN else LayerBlendMode.NORMAL,
                showFrameBorder = !asFullScreenVfx,
                loopPlayback = true
            )
            updateProject(proj.copy(overlayVideos = proj.overlayVideos + item))
        }
    }

    fun updateOverlayVideo(
        id: String,
        recordUndo: Boolean = true,
        transform: (OverlayVideoItem) -> OverlayVideoItem
    ) {
        val updated = _currentProject.value.overlayVideos.map {
            if (it.id == id) transform(it) else it
        }
        updateProject(_currentProject.value.copy(overlayVideos = updated), recordUndo = recordUndo)
    }

    fun removeOverlayVideo(id: String) {
        updateProject(
            _currentProject.value.copy(
                overlayVideos = _currentProject.value.overlayVideos.filterNot { it.id == id }
            )
        )
    }

    suspend fun probeOverlayVideoSummary(uri: Uri): String = withContext(Dispatchers.IO) {
        runCatching {
            context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        queryDisplayName(uri) ?: "Overlay Video"
    }

    fun updateProjectBackdropBlur(
        blur: Float,
        mode: LayerBlurMode,
        recordUndo: Boolean = false
    ) {
        updateProject(
            _currentProject.value.copy(
                globalBackdropBlur = blur.coerceIn(0f, 1f),
                backdropBlurMode = mode
            ),
            recordUndo = recordUndo
        )
    }

    fun importSrtUri(
        uri: Uri,
        autoAnalyzeFootage: Boolean = true,
        onResult: (Int) -> Unit = {}
    ) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val (name, parsed) = withContext(Dispatchers.IO) {
                    val fileName = queryDisplayName(uri) ?: "transcript.srt"
                    val parsedResult = runCatching {
                        context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { reader ->
                            SrtParser.parseTranscript(reader.readText(), fileName)
                        }
                    }.getOrNull()
                    fileName to parsedResult
                }

                val cues = parsed?.cues.orEmpty()
                if (cues.isEmpty()) {
                    onResult(0)
                    return@launch
                }

                applyImportedTranscriptCuesAsync(
                    fileName = name,
                    cues = cues,
                    autoAnalyzeFootage = autoAnalyzeFootage
                )
                onResult(cues.size)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun importScriptTextUri(
        uri: Uri,
        autoAnalyzeFootage: Boolean = true,
        onResult: (Int) -> Unit = {}
    ) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val voDurMs = _currentProject.value.audio.voiceoverDurationMs
                val (fileName, rawText, cues) = withContext(Dispatchers.IO) {
                    val dispName = queryDisplayName(uri) ?: "script.txt"
                    val content = runCatching {
                        context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                    }.getOrNull().orEmpty()
                    val parsed = if (dispName.endsWith(".srt", true) || dispName.endsWith(".vtt", true) || dispName.endsWith(".json", true)) {
                        SrtParser.parseTranscript(content, dispName).cues
                    } else {
                        OfflineStoryboardEngine.parseScriptToTimedCues(content, voDurMs)
                    }
                    Triple(dispName, content, parsed)
                }
                if (cues.isEmpty()) {
                    onResult(0)
                    return@launch
                }
                val srtName = fileName.replace(Regex("""\.(txt|md)$""", RegexOption.IGNORE_CASE), ".srt")
                if (rawText.isNotBlank()) {
                    updateProject(_currentProject.value.copy(scriptText = rawText), recordUndo = false)
                }
                applyImportedTranscriptCuesAsync(
                    fileName = srtName,
                    cues = cues,
                    autoAnalyzeFootage = autoAnalyzeFootage
                )
                onResult(cues.size)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun generateSrtFromCurrentScript(
        autoAnalyzeFootage: Boolean = true,
        onResult: (Int) -> Unit = {}
    ) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val proj = _currentProject.value
                val raw = proj.scriptText.trim().ifBlank {
                    "${proj.headlineText}. ${proj.subHeadlineText}".trim()
                }
                val voDur = proj.audio.voiceoverDurationMs
                val cues = withContext(Dispatchers.Default) {
                    OfflineStoryboardEngine.parseScriptToTimedCues(raw, voDur)
                }
                if (cues.isEmpty()) {
                    onResult(0)
                    return@launch
                }
                applyImportedTranscriptCuesAsync(
                    fileName = "Generated_Subtitles.srt",
                    cues = cues,
                    autoAnalyzeFootage = autoAnalyzeFootage
                )
                onResult(cues.size)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun exportSrtToUri(uri: Uri, onResult: (Boolean) -> Unit = {}) {
        viewModelScope.launch {
            val proj = _currentProject.value
            val ok = withContext(Dispatchers.IO) {
                runCatching {
                    val cuesToExport = proj.subtitles.cues.ifEmpty {
                        OfflineStoryboardEngine.parseScriptToTimedCues(
                            proj.scriptText.ifBlank { proj.headlineText },
                            proj.audio.voiceoverDurationMs
                        )
                    }
                    val srtText = OfflineStoryboardEngine.formatCuesAsSrt(cuesToExport)
                    if (srtText.isBlank()) return@withContext false
                    context.contentResolver.openOutputStream(uri)?.bufferedWriter(Charsets.UTF_8)?.use { writer ->
                        writer.write(srtText)
                    } ?: return@withContext false
                    true
                }.getOrDefault(false)
            }
            onResult(ok)
        }
    }

    suspend fun probeAudioSummary(uri: Uri): Pair<String, Long> = withContext(Dispatchers.IO) {
        runCatching {
            context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val name = queryDisplayName(uri) ?: "Voiceover Audio"
        val dur = bitmapLoader.probeAudioDurationMs(uri)
        name to dur
    }

    suspend fun readTranscriptDisplayName(uri: Uri): String = withContext(Dispatchers.IO) {
        queryDisplayName(uri) ?: "script.txt"
    }

    fun buildAutoVideoProjectAsync(
        voiceoverUri: Uri?,
        rawScriptText: String,
        importedTranscriptUri: Uri?,
        contentStyle: AutoContentStyle,
        visualMode: AutoVisualMode,
        aspectRatio: AspectRatioOption,
        includeBgm: Boolean,
        customBgmUri: Uri? = null,
        userMediaUris: List<Uri> = emptyList(),
        overlayVideoUri: Uri? = null,
        overlayVideoFullVfx: Boolean = false,
        autoDucking: Boolean,
        sfxOnTransitions: Boolean,
        useDefaultLogo: Boolean,
        onDone: (Int) -> Unit = {}
    ) {
        pause()
        clearHistory()
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val settingsSnapshot = studioSettings.value
                val assetsSnapshot = customAssets.value

                val customBgmName = if (customBgmUri != null) {
                    withContext(Dispatchers.IO) {
                        runCatching {
                            context.contentResolver.takePersistableUriPermission(
                                customBgmUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION
                            )
                        }
                        queryDisplayName(customBgmUri) ?: "Uploaded BGM"
                    }
                } else {
                    ""
                }

                val probedUserMedia = if (userMediaUris.isNotEmpty()) {
                    withContext(Dispatchers.IO) {
                        userMediaUris.mapIndexed { idx, uri ->
                            runCatching {
                                context.contentResolver.takePersistableUriPermission(
                                    uri,
                                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                                )
                            }
                            val mime = context.contentResolver.getType(uri) ?: ""
                            val isVideo = mime.startsWith("video/")
                            val dur = if (isVideo) {
                                bitmapLoader.probeVideoDurationMs(uri).coerceIn(1500L, 600_000L)
                            } else {
                                4000L
                            }
                            val title = queryDisplayName(uri) ?: if (isVideo) "Footage ${idx + 1}" else "Photo ${idx + 1}"
                            ProbedUserMedia(uri = uri.toString(), title = title, isVideo = isVideo, sourceDurationMs = dur)
                        }
                    }
                } else {
                    emptyList()
                }

                val probedOverlayVideo = if (overlayVideoUri != null) {
                    withContext(Dispatchers.IO) {
                        runCatching {
                            context.contentResolver.takePersistableUriPermission(
                                overlayVideoUri,
                                Intent.FLAG_GRANT_READ_URI_PERMISSION
                            )
                        }
                        val title = queryDisplayName(overlayVideoUri) ?: "Overlay Video"
                        val dur = bitmapLoader.probeVideoDurationMs(overlayVideoUri).coerceIn(1000L, 300_000L)
                        Triple(overlayVideoUri.toString(), title, dur)
                    }
                } else {
                    null
                }

                val (voName, voDurMs, scriptBody, importedName, parsedCues) = withContext(Dispatchers.IO) {
                    val vName = voiceoverUri?.let {
                        runCatching {
                            context.contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        }
                        queryDisplayName(it) ?: "Voiceover Audio"
                    }.orEmpty()
                    val vDur = voiceoverUri?.let { bitmapLoader.probeAudioDurationMs(it) } ?: 0L

                    var fileDispName = "Auto_Script.srt"
                    var fileText = ""
                    var importedCues: List<SubtitleCue> = emptyList()
                    if (importedTranscriptUri != null) {
                        fileDispName = queryDisplayName(importedTranscriptUri) ?: "transcript.txt"
                        fileText = runCatching {
                            context.contentResolver.openInputStream(importedTranscriptUri)
                                ?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                        }.getOrNull().orEmpty()
                        if (fileText.isNotBlank()) {
                            importedCues = if (fileDispName.endsWith(".srt", true) ||
                                fileDispName.endsWith(".vtt", true) ||
                                fileDispName.endsWith(".json", true)
                            ) {
                                SrtParser.parseTranscript(fileText, fileDispName).cues
                            } else {
                                OfflineStoryboardEngine.parseScriptToTimedCues(fileText, vDur)
                            }
                        }
                    }

                    val effectiveText = rawScriptText.trim().ifBlank { fileText.trim() }.ifBlank {
                        importedCues.joinToString("\n") { it.text.replace('\n', ' ').trim() }
                    }.ifBlank {
                        starterScriptForStyle(contentStyle)
                    }

                    val finalCues = if (importedCues.isNotEmpty() && rawScriptText.isBlank()) {
                        importedCues
                    } else {
                        OfflineStoryboardEngine.parseScriptToTimedCues(effectiveText, vDur)
                    }
                    AutoVideoInputData(vName, vDur, effectiveText, fileDispName, finalCues)
                }

                if (parsedCues.isEmpty()) {
                    onDone(0)
                    return@launch
                }

                val cueMaxEndMs = parsedCues.maxOfOrNull { it.endMs } ?: 0L
                val exactTargetDurMs = when {
                    voDurMs > 1000L && cueMaxEndMs > 1000L -> maxOf(voDurMs, cueMaxEndMs)
                    voDurMs > 1000L -> voDurMs
                    cueMaxEndMs > 1000L -> cueMaxEndMs
                    else -> 0L
                }
                val hasUploadedAudioOrTimedFile = voiceoverUri != null || importedTranscriptUri != null

                val template = NewsTemplateCatalog.getById(templateIdForStyle(contentStyle))
                val generated = withContext(Dispatchers.Default) {
                    val useDoc = contentStyle == AutoContentStyle.DOCUMENTARY ||
                        contentStyle == AutoContentStyle.SOCIAL_LIFESTYLE
                    OfflineStoryboardEngine.generateStoryboard(
                        cues = parsedCues,
                        transitionCycle = template.defaultTransitionCycle,
                        documentaryMode = useDoc,
                        contentStyle = contentStyle,
                        customAssets = assetsSnapshot,
                        visualMode = visualMode,
                        includeEndCard = !hasUploadedAudioOrTimedFile,
                        targetTotalDurationMs = exactTargetDurMs
                    )
                }

                val hasUserFootage = probedUserMedia.isNotEmpty()
                val autoEditedClips: List<MediaClip> = if (hasUserFootage) {
                    val motionCycle = listOf(
                        PhotoMotionPreset.ZOOM_IN,
                        PhotoMotionPreset.ZOOM_OUT,
                        PhotoMotionPreset.PAN_RIGHT,
                        PhotoMotionPreset.ZOOM_IN,
                        PhotoMotionPreset.ZOOM_OUT,
                        PhotoMotionPreset.PAN_LEFT,
                        PhotoMotionPreset.DIAG_SWEEP
                    )
                    val transCycle = template.defaultTransitionCycle.ifEmpty {
                        listOf(NewsTransition.CROSSFADE, NewsTransition.SLIDE_LEFT, NewsTransition.ZOOM_CUT, NewsTransition.FLASH_WHITE)
                    }
                    val rawUserClips = generated.sceneClips.mapIndexed { idx, beatClip ->
                        val media = probedUserMedia[idx % probedUserMedia.size]
                        val beatDur = beatClip.durationMs.coerceIn(250L, 12_000L)
                        if (media.isVideo) {
                            val cycleNum = idx / probedUserMedia.size
                            val maxStart = (media.sourceDurationMs - beatDur).coerceAtLeast(0L)
                            val sliceStart = if (maxStart > 0L) {
                                (cycleNum.toLong() * beatDur) % (maxStart + 1L)
                            } else {
                                0L
                            }
                            val sliceEnd = (sliceStart + beatDur).coerceAtMost(media.sourceDurationMs)
                            val actualDur = (sliceEnd - sliceStart).coerceAtLeast(250L)
                            MediaClip(
                                uri = media.uri,
                                type = ClipType.VIDEO,
                                title = media.title,
                                durationMs = actualDur,
                                sourceDurationMs = media.sourceDurationMs,
                                trimStartMs = sliceStart,
                                trimEndMs = sliceEnd,
                                fitMode = FitMode.BLUR_FIT,
                                motionPreset = PhotoMotionPreset.STATIC,
                                transitionOut = transCycle[idx % transCycle.size],
                                filter = template.defaultFilter,
                                volume = if (voiceoverUri != null) 0.12f else 0.75f
                            )
                        } else {
                            MediaClip(
                                uri = media.uri,
                                type = ClipType.PHOTO,
                                title = media.title,
                                durationMs = beatDur,
                                sourceDurationMs = beatDur,
                                trimStartMs = 0L,
                                trimEndMs = beatDur,
                                fitMode = FitMode.BLUR_FIT,
                                motionPreset = motionCycle[idx % motionCycle.size],
                                transitionOut = transCycle[idx % transCycle.size],
                                filter = template.defaultFilter
                            )
                        }
                    }
                    val synced = if (exactTargetDurMs > 0L) {
                        OfflineStoryboardEngine.syncClipsToExactDuration(rawUserClips, exactTargetDurMs)
                    } else {
                        rawUserClips
                    }
                    applyNewsMotionToPhotoClips(synced)
                } else {
                    generated.sceneClips
                }

                // Built-in generic auto-stickers stay OFF on uploaded footage; custom tagged assets auto-place if toggle is ON.
                val finalStickers = if (hasUserFootage) emptyList() else generated.stickers
                val finalBuiltTextOverlays = if (hasUserFootage) emptyList() else generated.textOverlays

                val targetPreset = generated.recommendedSubPreset
                val resolvedAudio = if (!includeBgm && customBgmUri == null) {
                    AudioConfig(
                        voiceoverUri = voiceoverUri?.toString(),
                        voiceoverName = voName,
                        voiceoverDurationMs = voDurMs,
                        bgmUri = null,
                        bgmName = "",
                        bgmPresetId = null,
                        bgmVolume = 0f,
                        autoDucking = autoDucking,
                        voiceBoost = true,
                        sfxOnTransitions = sfxOnTransitions
                    )
                } else if (customBgmUri != null) {
                    AudioConfig(
                        voiceoverUri = voiceoverUri?.toString(),
                        voiceoverName = voName,
                        voiceoverDurationMs = voDurMs,
                        bgmUri = customBgmUri.toString(),
                        bgmName = customBgmName.ifBlank { "Uploaded BGM" },
                        bgmPresetId = null,
                        bgmVolume = settingsSnapshot.defaultBgmVolume.coerceIn(0.18f, 0.40f),
                        autoDucking = autoDucking,
                        voiceBoost = true,
                        sfxOnTransitions = sfxOnTransitions
                    )
                } else {
                    val useSavedCustomBgm = settingsSnapshot.defaultBgmEnabled && !settingsSnapshot.defaultBgmUri.isNullOrBlank()
                    val presetId = if (useSavedCustomBgm) null else generated.recommendedBgmPresetId
                    AudioConfig(
                        voiceoverUri = voiceoverUri?.toString(),
                        voiceoverName = voName,
                        voiceoverDurationMs = voDurMs,
                        bgmUri = if (useSavedCustomBgm) settingsSnapshot.defaultBgmUri else null,
                        bgmName = if (useSavedCustomBgm) settingsSnapshot.defaultBgmName else (presetId ?: "Auto BGM"),
                        bgmPresetId = presetId,
                        bgmVolume = settingsSnapshot.defaultBgmVolume.coerceIn(0.18f, 0.35f),
                        autoDucking = autoDucking,
                        voiceBoost = true,
                        sfxOnTransitions = sfxOnTransitions
                    )
                }

                val totalBuiltDurMs = autoEditedClips.sumOf { (it.durationMs / it.speed).toLong().coerceAtLeast(800L) }
                    .coerceAtLeast(5000L)
                val initialOverlayVideos = if (probedOverlayVideo != null) {
                    val (ovUri, ovTitle, ovDur) = probedOverlayVideo
                    listOf(
                        OverlayVideoItem(
                            uri = ovUri,
                            title = ovTitle,
                            startMs = 0L,
                            endMs = totalBuiltDurMs,
                            sourceDurationMs = ovDur,
                            xNorm = 0.50f,
                            yNorm = if (overlayVideoFullVfx) 0.50f else 0.28f,
                            scale = if (overlayVideoFullVfx) 1.0f else 0.54f,
                            opacity = if (overlayVideoFullVfx) 0.75f else 0.96f,
                            blendMode = if (overlayVideoFullVfx) LayerBlendMode.SCREEN else LayerBlendMode.NORMAL,
                            showFrameBorder = !overlayVideoFullVfx,
                            loopPlayback = true
                        )
                    )
                } else {
                    emptyList()
                }

                val firstHeadline = parsedCues.firstOrNull()?.text
                    ?.replace('\n', ' ')
                    ?.trim()
                    ?.take(64)
                    ?: generated.detectedStyle.label

                val isCleanStorybook = generated.detectedStyle == AutoContentStyle.STORYBOOK_2D ||
                    generated.detectedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY ||
                    visualMode == AutoVisualMode.FACT_DOC_CINEMA ||
                    visualMode == AutoVisualMode.CUSTOM_ELEMENTS_ONLY
                val builtProject = NewsProject(
                    title = firstHeadline.take(30).ifBlank { generated.detectedStyle.label },
                    templateId = template.id,
                    aspectRatio = aspectRatio,
                    primaryColorHex = template.primaryColorHex,
                    accentColorHex = template.accentColorHex,
                    lowerThirdStyle = if (settingsSnapshot.globalApplyStyleToAll) {
                        settingsSnapshot.globalLowerThirdStyle
                    } else {
                        template.lowerThirdStyle
                    },
                    liveBadgeLabel = template.defaultBadgeLabel,
                    headlineText = firstHeadline,
                    tickerText = scriptBody.replace('\n', ' ').trim().take(240),
                    scriptText = scriptBody,
                    contentStyle = generated.detectedStyle,
                    visualMode = visualMode,
                    showLiveBadge = if (isCleanStorybook) false else (settingsSnapshot.globalNewsOverlayEnabled && settingsSnapshot.globalBreakingBoxEnabled),
                    showLowerThird = if (isCleanStorybook) false else (settingsSnapshot.globalNewsOverlayEnabled && settingsSnapshot.globalHeadlineBoxEnabled),
                    showTicker = if (isCleanStorybook) false else (settingsSnapshot.globalNewsOverlayEnabled && settingsSnapshot.globalTickerEnabled),
                    showProgressBar = true,
                    clips = autoEditedClips,
                    animatedStickers = finalStickers,
                    textOverlays = finalBuiltTextOverlays,
                    overlayVideos = initialOverlayVideos,
                    subtitles = SubtitleStyleConfig(
                        enabled = true,
                        fileName = importedName,
                        preset = targetPreset,
                        animation = generated.recommendedSubAnim,
                        lineMode = if (targetPreset == SubtitlePresetStyle.DOC_YELLOW_STROKE) {
                            SubtitleLineMode.MONOLINE
                        } else if (targetPreset.isMultilinePreferred) {
                            SubtitleLineMode.MULTILINE
                        } else {
                            SubtitleLineMode.ALL
                        },
                        yNorm = when {
                            visualMode == AutoVisualMode.FACT_DOC_CINEMA ||
                                visualMode == AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> 0.84f
                            targetPreset == SubtitlePresetStyle.DOC_YELLOW_STROKE -> 0.85f
                            else -> 0.80f
                        },
                        textColorArgb = targetPreset.defaultTextArgb,
                        highlightColorArgb = targetPreset.defaultHighlightArgb,
                        strokeColorArgb = targetPreset.defaultStrokeArgb,
                        cues = generated.cues
                    ),
                    audio = resolvedAudio,
                    logo = if (useDefaultLogo) settingsSnapshot.toLogoConfig() else LogoConfig(enabled = false)
                )
                val finalBuiltProject = if (hasUserFootage) {
                    syncCustomAssetAutoOverlaysForProject(
                        project = builtProject,
                        customAssetsList = assetsSnapshot,
                        autoMatchEnabled = settingsSnapshot.autoMatchCustomAssetsOnFootage,
                        preserveExistingStickers = false
                    )
                } else {
                    builtProject
                }

                prefs.saveDefaultAspectRatio(aspectRatio)
                _currentProject.value = finalBuiltProject
                _selectedClipId.value = finalBuiltProject.clips.firstOrNull()?.id
                _playheadMs.value = 0L
                _activeToolTab.value = if (hasUserFootage || initialOverlayVideos.isNotEmpty()) {
                    EditorToolTab.MEDIA
                } else {
                    EditorToolTab.AUDIO
                }
                scheduleAutoSave(finalBuiltProject)
                onDone(finalBuiltProject.clips.size)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    private data class ProbedUserMedia(
        val uri: String,
        val title: String,
        val isVideo: Boolean,
        val sourceDurationMs: Long
    )

    private data class AutoVideoInputData(
        val voName: String,
        val voDurMs: Long,
        val scriptBody: String,
        val importedName: String,
        val cues: List<SubtitleCue>
    )

    private fun templateIdForStyle(style: AutoContentStyle): String = when (style) {
        AutoContentStyle.STORYBOOK_2D -> "storybook_2d"
        AutoContentStyle.SPORTS -> "sports_highlight"
        AutoContentStyle.MOTIVATIONAL -> "motivation_story"
        AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH -> "business_market"
        AutoContentStyle.WAR_CONFLICT, AutoContentStyle.DEFENSE_GEO_2D -> "war_conflict_brief"
        AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER, AutoContentStyle.CRIME_INVESTIGATION -> "accident_crime_alert"
        AutoContentStyle.POLITICS_DIPLOMACY -> "breaking_24"
        AutoContentStyle.EDUCATION -> "education_explainer"
        AutoContentStyle.ROASTING_NEWS -> "roast_expose_desk"
        AutoContentStyle.FUNNY_MEME -> "funny_viral_meme"
        AutoContentStyle.ISLAMIC_MORAL_STORY -> "islamic_moral_story"
        AutoContentStyle.ELI5_EXPLAINER_2D -> "eli5_explainer_2d"
        AutoContentStyle.DOCUMENTARY -> "doc_archive"
        else -> "breaking_24"
    }

    private fun starterScriptForStyle(style: AutoContentStyle): String = when (style) {
        AutoContentStyle.STORYBOOK_2D -> "অনেক দিন আগের কথা। চারজন যুবক একদিন গুপ্তধনের সন্ধানে গহীন বনে যাত্রা শুরু করে। পথের শেষে তারা চারটি সোনার টুকরো খুঁজে পায়, কিন্তু লোভ তাদের বন্ধুত্ব নষ্ট করে দেয়। গল্পের শিক্ষা হলো—লোভ নয়, সততা ও বিশ্বাসই প্রকৃত সম্পদ।"
        AutoContentStyle.SPORTS -> "মাঠে দুর্দান্ত খেলায় শেষ মুহূর্তে গোল ও চ্যাম্পিয়ন শিরোপা জয়। গ্যালারি জুড়ে দর্শকদের উল্লাস ও নতুন রেকর্ড অর্জন।"
        AutoContentStyle.MOTIVATIONAL -> "সফলতা একদিনে আসে না, ধৈর্য ও অধ্যবসায় ধরে এগিয়ে চলুন। আজকের ছোট পদক্ষেপই আগামী দিনের বড় স্বপ্ন পূরণ করবে।"
        AutoContentStyle.BUSINESS -> "নতুন স্টার্টআপ ও ব্যবসায় বিনিয়োগের আগে বাজার বিশ্লেষণ জরুরি। সঠিক পরিকল্পনা ও অর্থনৈতিক কৌশলে মুনাফা দ্বিগুণ হয়।"
        AutoContentStyle.ECONOMY_TECH -> "সঞ্চয়পত্রের নতুন নিবন্ধন মাশুল এবং জেমিনাই টাইটানিয়াম এআই সাইবার নিরাপত্তা ব্যবস্থা নিয়ে নতুন প্রতিবেদন। ডিজিটাল সুরক্ষা ও বাজার পরিসংখ্যান বিশ্লেষণ।"
        AutoContentStyle.WAR_CONFLICT -> "সীমান্ত অঞ্চলে উত্তেজনা বৃদ্ধির পর কূটনৈতিক আলোচনা ও যুদ্ধবিরতির উদ্যোগ। আন্তর্জাতিক পর্যবেক্ষকরা পরিস্থিতি নিবিড়ভাবে পর্যবেক্ষণ করছেন।"
        AutoContentStyle.ACCIDENT_CRIME -> "মহাসড়কে দুর্ঘটনা ও অনিয়ম রোধে প্রশাসনের জরুরি অভিযান শুরু। তদন্ত শেষে দোষীদের বিরুদ্ধে কঠোর ব্যবস্থা নেওয়া হবে।"
        AutoContentStyle.ACCIDENT_DISASTER -> "মহাসড়কে বাস ও পিকআপ সংঘর্ষ, আহত ২ জন। ফায়ার সার্ভিস ঘটনাস্থলে পৌঁছে উদ্ধার কার্যক্রম শুরু করেছে।"
        AutoContentStyle.CRIME_INVESTIGATION -> "ছুরিকাঘাত ও হত্যার ঘটনায় পিবিআই তদন্তে মূল আসামি গ্রেপ্তার। ঘটনাস্থল থেকে গুরুত্বপূর্ণ আলামত উদ্ধার করা হয়েছে।"
        AutoContentStyle.POLITICS_DIPLOMACY -> "দুই পক্ষের বিক্ষোভ ও ধাওয়া-পাল্টা ধাওয়ার পর এলাকায় অতিরিক্ত পুলিশ মোতায়েন। গঙ্গার পানিবণ্টন চুক্তি ও সীমান্ত কূটনীতি নিয়ে আলোচনা চলছে।"
        AutoContentStyle.EDUCATION -> "সহজ ধাপে বিজ্ঞান ও প্রযুক্তির মূল ধারণা আজ জেনে নিন। পড়াশোনা ও ক্যারিয়ারে এগিয়ে থাকতে নিয়মিত চর্চা জরুরি।"
        AutoContentStyle.ISLAMIC_MORAL_STORY -> "নামাজ ও শোকরিয়ার মাধ্যমে জীবনে শান্তি ও বরকত নেমে আসে। সৎ আচরণ ও ধৈর্যের প্রতিদান দুনিয়া ও আখিরাতে উজ্জ্বল।"
        AutoContentStyle.ROASTING_NEWS -> "চাপাবাজি আর ভুয়া দাবির মুখোশ আজ তথ্যপ্রমাণসহ উন্মোচন করা হলো। আসল হিসাব দেখলে সবাই অবাক হয়ে যাবেন।"
        AutoContentStyle.FUNNY_MEME -> "ভাইরাল এই মজার ঘটনা দেখে দর্শকরা হাসিতে লুটোপুটি খাচ্ছে। শেষের টুইস্টটা দেখলে আপনার চোখ কপালে উঠবে।"
        else -> "আজকের গুরুত্বপূর্ণ সংবাদ বিশ্লেষণ ও মূল তথ্যগুলো সংক্ষেপে জেনে নিন। প্রতিটি ঘটনার পেছনের কারণ সহজে উপস্থাপন করা হলো।"
    }

    private suspend fun applyImportedTranscriptCuesAsync(
        fileName: String,
        cues: List<SubtitleCue>,
        autoAnalyzeFootage: Boolean
    ) {
        val current = _currentProject.value
        val synthesizedScript = cues.joinToString("\n") { it.text.replace('\n', ' ').trim() }
        val hasRealUserMedia = current.clips.any {
            it.type == ClipType.PHOTO || it.type == ClipType.VIDEO
        }

        val withTranscript = current.copy(
            scriptText = synthesizedScript,
            subtitles = current.subtitles.copy(
                enabled = true,
                fileName = fileName,
                cues = cues
            )
        )
        updateProject(withTranscript)

        val exactTargetDurMs = maxOf(
            current.audio.voiceoverDurationMs,
            cues.maxOfOrNull { it.endMs } ?: 0L
        )

        if (autoAnalyzeFootage) {
            val effectiveStyle = withTranscript.contentStyle
            val useDocMode = effectiveStyle == AutoContentStyle.DOCUMENTARY ||
                effectiveStyle == AutoContentStyle.SOCIAL_LIFESTYLE
            val template = NewsTemplateCatalog.getById(withTranscript.templateId)
            val assetsSnapshot = customAssets.value
            val generated = withContext(Dispatchers.Default) {
                OfflineStoryboardEngine.generateStoryboard(
                    cues = cues,
                    transitionCycle = template.defaultTransitionCycle,
                    documentaryMode = useDocMode,
                    contentStyle = effectiveStyle,
                    customAssets = assetsSnapshot,
                    visualMode = withTranscript.visualMode,
                    includeEndCard = false,
                    targetTotalDurationMs = exactTargetDurMs
                )
            }
            val rawFootageClips = if (!hasRealUserMedia) {
                generated.sceneClips
            } else if (exactTargetDurMs > 1000L) {
                OfflineStoryboardEngine.syncClipsToExactDuration(withTranscript.clips, exactTargetDurMs)
            } else {
                withTranscript.clips
            }
            val finalClips = if (hasRealUserMedia) applyNewsMotionToPhotoClips(rawFootageClips) else rawFootageClips
            val finalStickers = if (hasRealUserMedia) emptyList() else generated.stickers
            val finalOverlays = when {
                !hasRealUserMedia -> if (withTranscript.textOverlays.isEmpty()) generated.textOverlays else withTranscript.textOverlays
                withTranscript.textMotionOnFootageEnabled -> generated.textOverlays
                else -> emptyList()
            }
            val targetPreset = generated.recommendedSubPreset
            val isCleanExplainer = generated.detectedStyle in setOf(
                AutoContentStyle.STORYBOOK_2D,
                AutoContentStyle.DOCUMENTARY,
                AutoContentStyle.FACT_EXPLAINER_2D,
                AutoContentStyle.POLITICAL_EXPLAINER_2D,
                AutoContentStyle.POLITICS_DIPLOMACY,
                AutoContentStyle.CRIME_INVESTIGATION,
                AutoContentStyle.ECONOMY_TECH,
                AutoContentStyle.ELI5_EXPLAINER_2D,
                AutoContentStyle.ISLAMIC_MORAL_STORY,
                AutoContentStyle.SOCIAL_LIFESTYLE,
                AutoContentStyle.DEFENSE_GEO_2D,
                AutoContentStyle.INFORMATIVE
            )
            val finalCues = if (isCleanExplainer) generated.cues else cues
            val resolvedLineMode = when {
                targetPreset == SubtitlePresetStyle.DOC_YELLOW_STROKE -> SubtitleLineMode.MONOLINE
                targetPreset.isMultilinePreferred -> SubtitleLineMode.MULTILINE
                else -> withTranscript.subtitles.lineMode
            }
            val resolvedYNorm = if (targetPreset == SubtitlePresetStyle.DOC_YELLOW_STROKE) {
                0.84f
            } else {
                withTranscript.subtitles.yNorm
            }
            val updatedAudio = if (withTranscript.audio.bgmUri.isNullOrBlank() && !studioSettings.value.defaultBgmEnabled) {
                withTranscript.audio.copy(
                    bgmPresetId = generated.recommendedBgmPresetId,
                    bgmName = generated.recommendedBgmPresetId
                )
            } else {
                withTranscript.audio
            }
            val nextProj = withTranscript.copy(
                contentStyle = generated.detectedStyle,
                showLowerThird = if (!hasRealUserMedia && isCleanExplainer) false else withTranscript.showLowerThird,
                showTicker = if (!hasRealUserMedia && isCleanExplainer) false else withTranscript.showTicker,
                showLiveBadge = if (!hasRealUserMedia && isCleanExplainer) false else withTranscript.showLiveBadge,
                showProgressBar = if (!hasRealUserMedia && isCleanExplainer) true else withTranscript.showProgressBar,
                clips = finalClips,
                animatedStickers = finalStickers,
                textOverlays = finalOverlays,
                audio = updatedAudio,
                subtitles = withTranscript.subtitles.copy(
                    enabled = true,
                    fileName = fileName,
                    preset = targetPreset,
                    animation = generated.recommendedSubAnim,
                    lineMode = resolvedLineMode,
                    yNorm = resolvedYNorm,
                    textColorArgb = targetPreset.defaultTextArgb,
                    highlightColorArgb = targetPreset.defaultHighlightArgb,
                    strokeColorArgb = targetPreset.defaultStrokeArgb,
                    cues = finalCues
                )
            )
            val finalSyncedProj = if (hasRealUserMedia) {
                syncCustomAssetAutoOverlaysForProject(
                    project = nextProj,
                    customAssetsList = assetsSnapshot,
                    autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                    preserveExistingStickers = true
                )
            } else {
                nextProj
            }
            updateProject(finalSyncedProj)
            _selectedClipId.value = finalClips.firstOrNull()?.id
        }
        seekTo(cues.firstOrNull()?.startMs ?: 0L)
    }

    fun loadSampleJsonTranscript() {
        val sampleJson = """
            {
              "segments": [
                {"start": 0.0, "end": 3.4, "text": "পেশা ও কর্মসংস্থান বাড়াতে ডিজিটাল ফ্রিল্যান্সিং প্রশিক্ষণ শুরু"},
                {"start": 3.4, "end": 6.8, "text": "নিত্যপণ্যের বাজারে চাল ডাল ও খাদ্য নিরাপত্তা নিশ্চিতে নতুন উদ্যোগ"},
                {"start": 6.8, "end": 10.2, "text": "বস্ত্র ও পোশাকশিল্প রপ্তানিতে তাঁতিদের জন্য সরকারি অনুদান পত্র প্রকাশ"},
                {"start": 10.2, "end": 13.8, "text": "নিরাপদ আবাসস্থান ও গৃহায়ণ প্রকল্পে স্বল্প আয়ের পরিবারের নতুন বসতবাড়ি"}
              ]
            }
        """.trimIndent()
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val parsed = withContext(Dispatchers.Default) {
                    SrtParser.parseTranscript(sampleJson, "Sample_Lifestyle_Needs.json")
                }
                if (parsed.cues.isNotEmpty()) {
                    applyImportedTranscriptCuesAsync(
                        fileName = "Sample_Lifestyle_Needs.json",
                        cues = parsed.cues,
                        autoAnalyzeFootage = true
                    )
                }
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun loadSampleBengaliSrt() {
        val sampleCues = listOf(
            SubtitleCue(
                index = 1,
                startMs = 0L,
                endMs = 3000L,
                text = "ঢাকার শাহজালাল আন্তর্জাতিক বিমানবন্দরে"
            ),
            SubtitleCue(
                index = 2,
                startMs = 3000L,
                endMs = 6000L,
                text = "নতুন ডিজিটাল ব্রডকাস্ট সিস্টেম চালু হয়েছে"
            ),
            SubtitleCue(
                index = 3,
                startMs = 6000L,
                endMs = 9500L,
                text = "বিস্তারিত দেখুন আমাদের বিশেষ প্রতিবেদনে"
            )
        )
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                applyImportedTranscriptCuesAsync(
                    fileName = "Sample_Bangla_News.srt",
                    cues = sampleCues,
                    autoAnalyzeFootage = true
                )
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun updateSubtitleConfig(recordUndo: Boolean = true, transform: (SubtitleStyleConfig) -> SubtitleStyleConfig) {
        val updated = transform(_currentProject.value.subtitles)
        updateProject(_currentProject.value.copy(subtitles = updated), recordUndo = recordUndo)
    }

    fun applySubtitlePreset(preset: SubtitlePresetStyle) {
        updateSubtitleConfig { sub ->
            sub.copy(
                enabled = true,
                preset = preset,
                textColorArgb = preset.defaultTextArgb,
                highlightColorArgb = preset.defaultHighlightArgb,
                strokeColorArgb = preset.defaultStrokeArgb
            )
        }
    }

    fun clearSubtitles() {
        updateSubtitleConfig { sub ->
            sub.copy(fileName = "", cues = emptyList())
        }
    }

    fun addAnimatedSticker(kind: AnimatedStickerKind) {
        val project = _currentProject.value
        val start = _playheadMs.value.coerceAtLeast(0L)
        val total = project.totalDurationMs.coerceAtLeast(4000L)
        val end = (start + 3500L).coerceAtLeast(start + 1200L).coerceAtMost(maxOf(total, start + 3500L))
        val item = AnimatedStickerItem(
            kind = kind,
            label = kind.bnTitle,
            calloutBadge = kind.bnTitle,
            motionCardStyle = if (kind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD) {
                MotionCardStyle.CYBER_KINETIC_CARD
            } else {
                MotionCardStyle.EDITORIAL_FRAME
            },
            startMs = start,
            endMs = end,
            motion = kind.defaultMotion
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + item))
    }

    fun addMorphShapeSticker(
        from: VectorMorphShape = VectorMorphShape.CIRCLE,
        to: VectorMorphShape = VectorMorphShape.STAR,
        gradientPreset: GradientPreset = GradientPreset.CYBER_NEON_3
    ): AnimatedStickerItem {
        val project = _currentProject.value
        val start = _playheadMs.value.coerceAtLeast(0L)
        val total = project.totalDurationMs.coerceAtLeast(4000L)
        val end = (start + 4000L).coerceAtLeast(start + 1500L).coerceAtMost(maxOf(total, start + 4000L))
        val item = AnimatedStickerItem(
            kind = AnimatedStickerKind.VECTOR_MORPH_SHAPE,
            label = "${from.label} → ${to.label}",
            showLabelOnVideo = false,
            startMs = start,
            endMs = end,
            scale = 1.25f,
            motion = StickerMotion.PULSE,
            morphFromShape = from,
            morphToShape = to,
            morphSpeed = 1.0f,
            gradient = GradientConfig(
                preset = gradientPreset,
                animMode = GradientAnimMode.FLOW_SLIDE,
                applyToFill = true,
                applyToStroke = true
            )
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + item))
        return item
    }

    fun addPenPathMotionSticker(): AnimatedStickerItem {
        val project = _currentProject.value
        val start = _playheadMs.value.coerceAtLeast(0L)
        val total = project.totalDurationMs.coerceAtLeast(4000L)
        val end = (start + 4500L).coerceAtLeast(start + 1800L).coerceAtMost(maxOf(total, start + 4500L))
        val item = AnimatedStickerItem(
            kind = AnimatedStickerKind.PEN_MOTION_PATH,
            label = "Pen Motion Path",
            showLabelOnVideo = false,
            startMs = start,
            endMs = end,
            scale = 1.15f,
            motion = StickerMotion.FLOAT,
            motionPathPreset = VectorPathPreset.PEN_CUSTOM,
            penPathPoints = listOf(
                PathAnchorPoint(0.20f, 0.56f),
                PathAnchorPoint(0.50f, 0.28f),
                PathAnchorPoint(0.80f, 0.52f)
            ),
            orientAlongPath = true,
            morphFromShape = VectorMorphShape.ARROW_RIGHT,
            morphToShape = VectorMorphShape.ARROW_RIGHT,
            gradient = GradientConfig(
                preset = GradientPreset.GOLD_ROYAL_4,
                animMode = GradientAnimMode.FLOW_SLIDE,
                applyToFill = true,
                applyToStroke = true
            )
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + item))
        return item
    }

    fun addCatalogSticker(entry: StickerCatalogEntry) {
        val project = _currentProject.value
        if (entry.category == StickerCategory.BACKGROUNDS &&
            entry.badgeStyle == StickerBadgeStyle.SCENE_BACKDROP_TILE &&
            entry.sceneBgTheme.isNotBlank()
        ) {
            val selId = _selectedClipId.value
            val selClip = project.clips.firstOrNull { it.id == selId }
            if (selClip != null && selClip.type == ClipType.ANIMATED_SCENE) {
                val updated = project.clips.map {
                    if (it.id == selClip.id) {
                        it.copy(
                            uri = "scene://${entry.sceneBgTheme}",
                            title = entry.bnTitle,
                            sceneThemeId = entry.sceneBgTheme
                        )
                    } else {
                        it
                    }
                }
                updateProject(project.copy(clips = updated))
                return
            }
            val sceneClip = MediaClip(
                uri = "scene://${entry.sceneBgTheme}",
                type = ClipType.ANIMATED_SCENE,
                title = entry.bnTitle,
                durationMs = 3500L,
                sourceDurationMs = 3500L,
                trimStartMs = 0L,
                trimEndMs = 3500L,
                motionPreset = PhotoMotionPreset.ZOOM_IN,
                transitionOut = NewsTransition.FLASH_WHITE,
                filter = NewsFilter.BROADCAST_CRISP,
                sceneThemeId = entry.sceneBgTheme
            )
            updateProject(project.copy(clips = project.clips + sceneClip))
            _selectedClipId.value = sceneClip.id
            return
        }

        val start = _playheadMs.value.coerceAtLeast(0L)
        val total = project.totalDurationMs.coerceAtLeast(4000L)
        val end = (start + 3500L).coerceAtLeast(start + 1200L).coerceAtMost(maxOf(total, start + 3500L))
        val cardStyle = when (entry.category) {
            StickerCategory.WAR_FIGHT, StickerCategory.MILITARY_BORDER, StickerCategory.DEFENSE_AVIATION_2D -> MotionCardStyle.TACTICAL_HUD_CARD
            StickerCategory.FACT_EXPLAINER_2D, StickerCategory.TECH_MONEY, StickerCategory.ADVANCED_2D -> MotionCardStyle.CYBER_KINETIC_CARD
            StickerCategory.STORYBOOK_2D, StickerCategory.MORAL_STORY_2D -> MotionCardStyle.DOC_CHRONICLE_CARD
            StickerCategory.SOFT_EXPLAINER_2D, StickerCategory.FLAT_VECTOR_2D -> MotionCardStyle.SOFT_MATTE_STAGE
            StickerCategory.POLITICAL_EXPLAINER_2D, StickerCategory.GOV_CARD -> MotionCardStyle.EDITORIAL_FRAME
            else -> MotionCardStyle.EDITORIAL_FRAME
        }
        val item = AnimatedStickerItem(
            kind = entry.baseKind,
            catalogId = entry.id,
            label = entry.bnTitle,
            calloutBadge = entry.bnTitle,
            motionCardStyle = cardStyle,
            startMs = start,
            endMs = end,
            motion = entry.motion
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + item))
        viewModelScope.launch {
            prefs.recordRecentCatalogId(entry.id)
        }
    }

    /**
     * Inserts a searched Resource Pack entry directly into the video timeline as an editable
     * [ClipType.ANIMATED_SCENE] clip right after the currently selected clip so users can
     * mix library scenes with uploaded photos/videos and drag them freely.
     */
    fun addCatalogSceneClip(entry: StickerCatalogEntry) {
        val project = _currentProject.value
        val bgTheme = OfflineStoryboardEngine.defaultBgThemeForCategory(entry.category, entry.sceneBgTheme)
        val isPureBackdrop = entry.category == StickerCategory.BACKGROUNDS &&
            entry.badgeStyle == StickerBadgeStyle.SCENE_BACKDROP_TILE &&
            entry.sceneBgTheme.isNotBlank()
        val mode = project.autoEditMode
        val list = project.clips.toMutableList()
        val selectedIdx = _selectedClipId.value?.let { sel -> list.indexOfFirst { it.id == sel } } ?: -1
        val insertIdx = if (selectedIdx in list.indices) selectedIdx + 1 else list.size
        val trans = mode.transitionCycle[insertIdx % mode.transitionCycle.size]
        val motion = mode.motionCycle[insertIdx % mode.motionCycle.size]
        val sceneDur = mode.defaultClipDurationMs.coerceIn(2200L, 4500L)

        val sceneClip = MediaClip(
            uri = "scene://$bgTheme",
            type = ClipType.ANIMATED_SCENE,
            title = entry.bnTitle,
            durationMs = sceneDur,
            sourceDurationMs = sceneDur,
            trimStartMs = 0L,
            trimEndMs = sceneDur,
            motionPreset = motion,
            transitionOut = trans,
            filter = mode.defaultFilter,
            sceneThemeId = bgTheme,
            pinnedKind = if (isPureBackdrop) null else entry.baseKind,
            pinnedCatalogId = if (isPureBackdrop) "" else entry.id,
            pinnedLabel = if (isPureBackdrop) "" else entry.bnTitle,
            pinnedMotion = entry.motion
        )

        list.add(insertIdx, sceneClip)
        val newClipStartMs = list.take(insertIdx).sumOf { (it.durationMs / it.speed).toLong().coerceAtLeast(800L) }
        updateProject(project.copy(clips = list))
        _selectedClipId.value = sceneClip.id
        seekTo(newClipStartMs + 120L)
        viewModelScope.launch {
            prefs.recordRecentCatalogId(entry.id)
        }
    }

    fun addCustomGifSticker(uri: Uri) {
        runCatching {
            context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        val project = _currentProject.value
        val start = _playheadMs.value.coerceAtLeast(0L)
        val name = queryDisplayName(uri) ?: "GIF Motion FX"
        val item = AnimatedStickerItem(
            kind = AnimatedStickerKind.BREAKING_SIREN,
            customGifUri = uri.toString(),
            label = name,
            motionCardStyle = MotionCardStyle.GLASS_PHOTO_CARD,
            startMs = start,
            endMs = start + 4000L
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + item))
    }

    fun saveCustomTaggedAsset(
        existingId: String?,
        pickedSourceUri: Uri?,
        existingImageUri: String?,
        name: String,
        subtitle: String,
        role: CustomAssetRole,
        rawTags: String,
        motion: StickerMotion,
        enabled: Boolean,
        defaultScale: Float = 1.45f,
        onResult: (Boolean) -> Unit = {}
    ) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) {
            onResult(false)
            return
        }
        val clampedScale = defaultScale.coerceIn(0.35f, 3.50f)
        val parsedTags = parseCustomAssetTags(rawTags).ifEmpty { listOf(cleanName) }
        viewModelScope.launch {
            val resolvedUri = if (pickedSourceUri != null) {
                customAssetRepository.importImageToVault(pickedSourceUri)
            } else {
                existingImageUri
            }
            if (resolvedUri.isNullOrBlank()) {
                onResult(false)
                return@launch
            }
            val asset = CustomTaggedAsset(
                id = existingId ?: UUID.randomUUID().toString(),
                name = cleanName,
                subtitle = subtitle.trim(),
                imageUri = resolvedUri,
                role = role,
                tags = parsedTags,
                preferredMotion = motion,
                enabled = enabled,
                defaultScale = clampedScale
            )
            customAssetRepository.saveAsset(asset)
            if (pickedSourceUri != null && !existingImageUri.isNullOrBlank() && existingImageUri != resolvedUri) {
                customAssetRepository.deleteManagedFileIfOwned(existingImageUri)
            }
            val latestAssets = customAssetRepository.assets.first()
            val withLiveScale = _currentProject.value.let { proj ->
                val updatedStickers = proj.animatedStickers.map { st ->
                    val matchesAsset = st.catalogId == "custom_${asset.id}" ||
                        st.catalogId == "custom_auto_${asset.id}" ||
                        st.customImageUri == asset.imageUri ||
                        st.customGifUri == asset.imageUri
                    if (matchesAsset) {
                        st.copy(scale = clampedScale, motion = motion, label = cleanName)
                    } else {
                        st
                    }
                }
                proj.copy(animatedStickers = updatedStickers)
            }
            val refreshed = syncCustomAssetAutoOverlaysForProject(
                project = withLiveScale,
                customAssetsList = latestAssets,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = true
            )
            if (refreshed != _currentProject.value) {
                updateProject(refreshed, recordUndo = false)
            }
            onResult(true)
        }
    }

    fun toggleCustomAssetEnabled(asset: CustomTaggedAsset) {
        viewModelScope.launch {
            customAssetRepository.saveAsset(asset.copy(enabled = !asset.enabled))
            val latestAssets = customAssetRepository.assets.first()
            val refreshed = syncCustomAssetAutoOverlaysForProject(
                project = _currentProject.value,
                customAssetsList = latestAssets,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = true
            )
            if (refreshed != _currentProject.value) {
                updateProject(refreshed, recordUndo = false)
            }
        }
    }

    fun deleteCustomTaggedAsset(asset: CustomTaggedAsset) {
        viewModelScope.launch {
            customAssetRepository.deleteAsset(asset)
            val latestAssets = customAssetRepository.assets.first()
            val refreshed = syncCustomAssetAutoOverlaysForProject(
                project = _currentProject.value,
                customAssetsList = latestAssets,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = true
            )
            if (refreshed != _currentProject.value) {
                updateProject(refreshed, recordUndo = false)
            }
        }
    }

    fun insertCustomAssetAtPlayhead(asset: CustomTaggedAsset) {
        val project = _currentProject.value
        val start = _playheadMs.value.coerceAtLeast(0L)
        if (asset.role == CustomAssetRole.BACKGROUND_SCENE) {
            val clip = MediaClip(
                id = UUID.randomUUID().toString(),
                uri = asset.imageUri,
                type = ClipType.PHOTO,
                title = asset.name,
                durationMs = 4000L,
                sourceDurationMs = 4000L,
                trimStartMs = 0L,
                trimEndMs = 4000L,
                motionPreset = PhotoMotionPreset.ZOOM_IN,
                transitionOut = NewsTransition.CROSSFADE
            )
            updateProject(project.copy(clips = project.clips + clip))
            _selectedClipId.value = clip.id
            return
        }
        val isPortrait = asset.role == CustomAssetRole.PERSON_PORTRAIT
        val isLogoBadge = asset.role == CustomAssetRole.LOGO_BADGE
        val isGif = asset.imageUri.endsWith(".gif", ignoreCase = true)
        val item = AnimatedStickerItem(
            kind = if (isPortrait) AnimatedStickerKind.DYNAMIC_KEYWORD_CARD else AnimatedStickerKind.BREAKING_SIREN,
            catalogId = "custom_${asset.id}",
            customGifUri = if (isGif) asset.imageUri else null,
            customImageUri = if (isGif) null else asset.imageUri,
            customImageIsPortrait = isPortrait,
            label = asset.name,
            showLabelOnVideo = !isLogoBadge,
            calloutBadge = if (isPortrait) asset.name else "",
            cardSubtext = if (isPortrait) asset.subtitle else "",
            motionCardStyle = when {
                isPortrait -> MotionCardStyle.GLASS_PHOTO_CARD
                isLogoBadge -> MotionCardStyle.NONE
                else -> MotionCardStyle.EDITORIAL_FRAME
            },
            startMs = start,
            endMs = start + 4000L,
            xNorm = if (isPortrait || isLogoBadge) 0.50f else 0.72f,
            yNorm = when {
                isPortrait -> 0.42f
                isLogoBadge -> 0.39f
                else -> 0.28f
            },
            scale = asset.defaultScale.coerceIn(0.35f, 3.50f),
            motion = asset.preferredMotion
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + item))
    }

    fun applyStickerScaleToMatching(stickerId: String): Int {
        val proj = _currentProject.value
        val source = proj.animatedStickers.firstOrNull { it.id == stickerId } ?: return 0
        var updatedCount = 0
        val updatedList = proj.animatedStickers.map { item ->
            val isSameAsset = when {
                !source.customImageUri.isNullOrBlank() && source.customImageUri == item.customImageUri -> true
                !source.customGifUri.isNullOrBlank() && source.customGifUri == item.customGifUri -> true
                source.catalogId.isNotBlank() && source.catalogId == item.catalogId -> true
                else -> false
            }
            if (isSameAsset) {
                updatedCount++
                item.copy(scale = source.scale, xNorm = source.xNorm, yNorm = source.yNorm)
            } else {
                item
            }
        }
        if (updatedCount > 0) {
            updateProject(proj.copy(animatedStickers = updatedList))
        }
        return updatedCount
    }

    fun updateAnimatedSticker(
        stickerId: String,
        recordUndo: Boolean = true,
        transform: (AnimatedStickerItem) -> AnimatedStickerItem
    ) {
        val updated = _currentProject.value.animatedStickers.map {
            if (it.id == stickerId) transform(it) else it
        }
        updateProject(_currentProject.value.copy(animatedStickers = updated), recordUndo = recordUndo)
    }

    fun removeAnimatedSticker(stickerId: String) {
        updateProject(
            _currentProject.value.copy(
                animatedStickers = _currentProject.value.animatedStickers.filterNot { it.id == stickerId }
            )
        )
    }

    fun clearAllAnimatedStickers() {
        updateProject(_currentProject.value.copy(animatedStickers = emptyList()))
    }

    fun duplicateAnimatedSticker(stickerId: String) {
        val project = _currentProject.value
        val src = project.animatedStickers.firstOrNull { it.id == stickerId } ?: return
        val copy = src.copy(
            id = UUID.randomUUID().toString(),
            xNorm = (src.xNorm + 0.06f).coerceIn(0.14f, 0.86f),
            yNorm = (src.yNorm + 0.05f).coerceIn(0.16f, 0.78f)
        )
        updateProject(project.copy(animatedStickers = project.animatedStickers + copy))
    }

    fun shuffleAllStickerCardStyles() {
        val project = _currentProject.value
        if (project.animatedStickers.isEmpty()) return
        val premiumCycle = listOf(
            MotionCardStyle.LUXURY_GOLD_CARD,
            MotionCardStyle.NEON_GLASS_HOLO,
            MotionCardStyle.GLASS_PHOTO_CARD,
            MotionCardStyle.CYBER_KINETIC_CARD,
            MotionCardStyle.DOC_CHRONICLE_CARD,
            MotionCardStyle.EDITORIAL_FRAME
        )
        val updated = project.animatedStickers.mapIndexed { idx, st ->
            if (st.customGifUri == null) {
                st.copy(motionCardStyle = premiumCycle[idx % premiumCycle.size])
            } else {
                st
            }
        }
        updateProject(project.copy(animatedStickers = updated))
    }

    fun toggleFavoriteCatalogItem(catalogId: String) {
        viewModelScope.launch {
            prefs.toggleFavoriteCatalogId(catalogId)
        }
    }

    private data class ComputedStoryboardResult(
        val updatedProject: NewsProject?,
        val selectedClipId: String? = null,
        val seekTargetMs: Long = 300L,
        val stickerCount: Int = 0
    )

    private fun applyComputedStoryboard(result: ComputedStoryboardResult): Int {
        val updated = result.updatedProject ?: return 0
        updateProject(updated)
        if (result.selectedClipId != null) {
            _selectedClipId.value = result.selectedClipId
        }
        seekTo(result.seekTargetMs)
        return result.stickerCount
    }

    fun generateAutoStoryboardAsync(
        replaceClips: Boolean,
        useSampleIfEmpty: Boolean = false,
        onDone: (Int) -> Unit = {}
    ) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val projectSnapshot = _currentProject.value
                val assetsSnapshot = customAssets.value
                val computed = withContext(Dispatchers.Default) {
                    computeAutoStoryboard(
                        project = projectSnapshot,
                        assetsSnapshot = assetsSnapshot,
                        replaceClips = replaceClips,
                        useSampleIfEmpty = useSampleIfEmpty
                    )
                }
                val count = applyComputedStoryboard(computed)
                onDone(count)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun generateAutoStoryboard(replaceClips: Boolean, useSampleIfEmpty: Boolean = false): Int {
        val computed = computeAutoStoryboard(
            project = _currentProject.value,
            assetsSnapshot = customAssets.value,
            replaceClips = replaceClips,
            useSampleIfEmpty = useSampleIfEmpty
        )
        return applyComputedStoryboard(computed)
    }

    private fun computeAutoStoryboard(
        project: NewsProject,
        assetsSnapshot: List<CustomTaggedAsset>,
        replaceClips: Boolean,
        useSampleIfEmpty: Boolean
    ): ComputedStoryboardResult {
        val template = NewsTemplateCatalog.getById(project.templateId)

        val workingProject = if (
            useSampleIfEmpty &&
            project.subtitles.cues.isEmpty() &&
            project.scriptText.isBlank()
        ) {
            val sampleScript = if (project.contentStyle == AutoContentStyle.STORYBOOK_2D || project.templateId == "storybook_2d") {
                """
                    00:00 - 00:03 অনেক দিন আগের কথা, চারজন যুবক গুপ্তধনের সন্ধানে বের হলো
                    00:03 - 00:06 গহীন বনের নির্জন পথ পেরিয়ে তারা চারটি সোনার টুকরো খুঁজে পেল
                    00:06 - 00:09 খাবারের লোভে বন্ধুদের মনে ষড়যন্ত্র ও অবিশ্বাস জন্ম নিল
                    00:09 - 00:12 নদীর তীরে চতুর শেয়াল ও খরগোশের গল্প সবাইকে অবাক করল
                    00:12 - 00:15 গল্পের শিক্ষা হলো লোভ নয়, সততা ও বন্ধুত্বই প্রকৃত সম্পদ
                """.trimIndent()
            } else {
                """
                    00:00 - 00:03 মহাসড়কে সড়ক দুর্ঘটনায় আহত ও নিহতের ঘটনায় শোক
                    00:03 - 00:06 বিদ্যুৎ ও গ্যাস সরবরাহ স্বাভাবিক করতে সরকারের নতুন নির্দেশ
                    00:06 - 00:09 বাজারে নিত্যপণ্য ও শেয়ারের চার্ট নিয়ে নতুন প্রতিবেদন
                    00:09 - 00:12 সরকারি চাকরি নিয়োগ ও স্মার্ট এনআইডি কার্ড বিতরণ শুরু
                    00:12 - 00:15 ইসলামিক ফাউন্ডেশন ও মসজিদে বিশেষ দোয়া মাহফিল
                    00:15 - 00:18 স্থানীয় পর্যায়ক্রমিক সমীক্ষার বিশেষ অধ্যায় উন্মোচন
                """.trimIndent()
            }
            project.copy(scriptText = sampleScript)
        } else {
            project
        }

        val isAutoOrEmptySubs = workingProject.subtitles.cues.isEmpty() ||
            workingProject.subtitles.fileName.startsWith("Auto_")
        val cues = if (workingProject.scriptText.isNotBlank() && isAutoOrEmptySubs) {
            OfflineStoryboardEngine.buildCuesFromProject(
                workingProject.copy(subtitles = workingProject.subtitles.copy(cues = emptyList()))
            )
        } else {
            OfflineStoryboardEngine.buildCuesFromProject(workingProject)
        }
        if (cues.isEmpty()) return ComputedStoryboardResult(updatedProject = null, stickerCount = 0)

        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = template.defaultTransitionCycle,
            documentaryMode = false,
            contentStyle = workingProject.contentStyle,
            customAssets = assetsSnapshot,
            visualMode = workingProject.visualMode
        )

        val hasRealPre = hasRealFootage(workingProject.clips)
        val finalClips = when {
            hasRealPre -> applyNewsMotionToPhotoClips(workingProject.clips)
            replaceClips || workingProject.clips.isEmpty() -> generated.sceneClips
            else -> workingProject.clips
        }
        val hasRealFinalMedia = hasRealFootage(finalClips)
        val finalStickers = if (hasRealFinalMedia) emptyList() else generated.stickers

        val finalOverlays = when {
            hasRealFinalMedia && !workingProject.textMotionOnFootageEnabled -> emptyList()
            hasRealFinalMedia && workingProject.textMotionOnFootageEnabled -> generated.textOverlays
            replaceClips || workingProject.textOverlays.isEmpty() -> generated.textOverlays
            else -> workingProject.textOverlays
        }

        val updatedSubtitles = if (isAutoOrEmptySubs) {
            workingProject.subtitles.copy(
                enabled = true,
                fileName = "Auto_Script_Captions",
                preset = generated.recommendedSubPreset,
                animation = generated.recommendedSubAnim,
                textColorArgb = generated.recommendedSubPreset.defaultTextArgb,
                highlightColorArgb = generated.recommendedSubPreset.defaultHighlightArgb,
                strokeColorArgb = generated.recommendedSubPreset.defaultStrokeArgb,
                cues = generated.cues
            )
        } else {
            workingProject.subtitles
        }

        val updatedAudio = if (workingProject.audio.bgmUri.isNullOrBlank() && !studioSettings.value.defaultBgmEnabled) {
            workingProject.audio.copy(
                bgmPresetId = generated.recommendedBgmPresetId,
                bgmName = generated.recommendedBgmPresetId
            )
        } else {
            workingProject.audio
        }

        val baseUpdated = workingProject.copy(
            clips = finalClips,
            animatedStickers = finalStickers,
            textOverlays = finalOverlays,
            audio = updatedAudio,
            subtitles = updatedSubtitles
        )
        val syncedUpdated = if (hasRealFinalMedia) {
            syncCustomAssetAutoOverlaysForProject(
                project = baseUpdated,
                customAssetsList = assetsSnapshot,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = false
            )
        } else {
            baseUpdated
        }

        return ComputedStoryboardResult(
            updatedProject = syncedUpdated,
            selectedClipId = finalClips.firstOrNull()?.id,
            seekTargetMs = 300L,
            stickerCount = syncedUpdated.animatedStickers.size
        )
    }

    fun generateAutoDocumentaryReelAsync(replaceClips: Boolean = true, onDone: (Int) -> Unit = {}) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val projectSnapshot = _currentProject.value
                val assetsSnapshot = customAssets.value
                val computed = withContext(Dispatchers.Default) {
                    computeAutoDocumentaryReel(
                        project = projectSnapshot,
                        assetsSnapshot = assetsSnapshot,
                        replaceClips = replaceClips
                    )
                }
                val count = applyComputedStoryboard(computed)
                onDone(count)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun generateAutoDocumentaryReel(replaceClips: Boolean = true): Int {
        val computed = computeAutoDocumentaryReel(
            project = _currentProject.value,
            assetsSnapshot = customAssets.value,
            replaceClips = replaceClips
        )
        return applyComputedStoryboard(computed)
    }

    private fun computeAutoDocumentaryReel(
        project: NewsProject,
        assetsSnapshot: List<CustomTaggedAsset>,
        replaceClips: Boolean
    ): ComputedStoryboardResult {
        val template = NewsTemplateCatalog.getById(project.templateId)

        val workingProject = if (project.subtitles.cues.isEmpty() && project.scriptText.isBlank()) {
            val docScript = if (project.contentStyle == AutoContentStyle.STORYBOOK_2D || project.templateId == "storybook_2d") {
                """
                    00:00 - 00:03 অনেক দিন আগের কথা, দূর গ্রামে চারজন যুবক গুপ্তধনের খোঁজে বের হলো
                    00:03 - 00:06 গহীন জঙ্গল ও পাহাড়ের বাঁকে তারা চারটি উজ্জ্বল স্বর্ণের টুকরো পেল
                    00:06 - 00:09 নদীর পাড়ে তাঁবু খাটিয়ে রাতে লোভ ও ষড়যন্ত্রের বীজ বপন হলো
                    00:09 - 00:12 রাজদরবারে সত্যের বিচারে শেষ পর্যন্ত ভালো মানুষেরই জয় হলো
                    00:12 - 00:15 গল্পের মূল শিক্ষা—অর্থ নয়, মানবিকতা ও সততাই চিরস্থায়ী সম্পদ
                """.trimIndent()
            } else {
                """
                    00:00 - 00:03 বান্দরবানের সীমান্তে সশস্ত্র গোষ্ঠীর সঙ্গে গোলাগুলি ও ম্যাপ রুট বিশ্লেষণ
                    00:03 - 00:06 হেলিকপ্টারে মরদেহ গ্রামে পৌঁছানোর পর স্বজনদের আহাজারি ও শোক
                    00:06 - 00:09 সীমান্ত সড়ক নির্মাণ প্রকল্পে অতর্কিত হামলা পূর্বপরিকল্পিত ছিল
                    00:09 - 00:12 হামলাকারীর পরিচয় এখনো জানা যায়নি তবে সেনাবাহিনী ও বিজিবি টহল চলছে
                    00:12 - 00:15 দেশের সার্বভৌমত্ব ও ন্যায়বিচারের দাবিতে রাষ্ট্রীয় মর্যাদায় শ্রদ্ধাঞ্জলি
                """.trimIndent()
            }
            project.copy(scriptText = docScript)
        } else {
            project
        }

        val isAutoOrEmptySubs = workingProject.subtitles.cues.isEmpty() ||
            workingProject.subtitles.fileName.startsWith("Auto_")
        val cues = if (workingProject.scriptText.isNotBlank() && isAutoOrEmptySubs) {
            OfflineStoryboardEngine.buildCuesFromProject(
                workingProject.copy(subtitles = workingProject.subtitles.copy(cues = emptyList()))
            )
        } else {
            OfflineStoryboardEngine.buildCuesFromProject(workingProject)
        }
        if (cues.isEmpty()) return ComputedStoryboardResult(updatedProject = null, stickerCount = 0)

        val effectiveStyle = if (workingProject.contentStyle == AutoContentStyle.AUTO_DETECT) {
            AutoContentStyle.DOCUMENTARY
        } else {
            workingProject.contentStyle
        }
        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = template.defaultTransitionCycle,
            documentaryMode = true,
            contentStyle = effectiveStyle,
            customAssets = assetsSnapshot,
            visualMode = workingProject.visualMode,
            includeEndCard = true
        )

        val hasRealPre = hasRealFootage(workingProject.clips)
        val finalClips = when {
            hasRealPre -> applyNewsMotionToPhotoClips(workingProject.clips)
            replaceClips || workingProject.clips.isEmpty() -> generated.sceneClips
            else -> workingProject.clips
        }
        val hasRealFinalMedia = hasRealFootage(finalClips)
        val finalStickers = if (hasRealFinalMedia) emptyList() else generated.stickers

        val finalOverlays = when {
            hasRealFinalMedia && !workingProject.textMotionOnFootageEnabled -> emptyList()
            hasRealFinalMedia && workingProject.textMotionOnFootageEnabled -> generated.textOverlays
            replaceClips || workingProject.textOverlays.isEmpty() -> generated.textOverlays
            else -> workingProject.textOverlays
        }

        val targetPreset = generated.recommendedSubPreset
        val docSub = workingProject.subtitles.copy(
            enabled = true,
            fileName = workingProject.subtitles.fileName.ifBlank { "Auto_Doc_Captions" },
            preset = targetPreset,
            animation = generated.recommendedSubAnim,
            lineMode = if (targetPreset == SubtitlePresetStyle.DOC_YELLOW_STROKE) {
                SubtitleLineMode.MONOLINE
            } else if (targetPreset.isMultilinePreferred) {
                SubtitleLineMode.MULTILINE
            } else {
                workingProject.subtitles.lineMode
            },
            yNorm = if (targetPreset == SubtitlePresetStyle.DOC_YELLOW_STROKE) 0.85f else 0.78f,
            textColorArgb = targetPreset.defaultTextArgb,
            highlightColorArgb = targetPreset.defaultHighlightArgb,
            strokeColorArgb = targetPreset.defaultStrokeArgb,
            cues = if (isAutoOrEmptySubs) generated.cues else workingProject.subtitles.cues
        )

        val targetAspectRatio = if (workingProject.clips.isEmpty()) {
            AspectRatioOption.RATIO_9_16
        } else {
            workingProject.aspectRatio
        }

        val baseUpdated = workingProject.copy(
            aspectRatio = targetAspectRatio,
            showLowerThird = false,
            showTicker = false,
            showLiveBadge = false,
            showProgressBar = true,
            clips = finalClips,
            animatedStickers = finalStickers,
            textOverlays = finalOverlays,
            subtitles = docSub
        )
        val syncedUpdated = if (hasRealFinalMedia) {
            syncCustomAssetAutoOverlaysForProject(
                project = baseUpdated,
                customAssetsList = assetsSnapshot,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = false
            )
        } else {
            baseUpdated
        }

        return ComputedStoryboardResult(
            updatedProject = syncedUpdated,
            selectedClipId = finalClips.firstOrNull()?.id,
            seekTargetMs = 300L,
            stickerCount = syncedUpdated.animatedStickers.size
        )
    }

    fun generateAutoEli5ReelAsync(replaceClips: Boolean = true, onDone: (Int) -> Unit = {}) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val projectSnapshot = _currentProject.value
                val assetsSnapshot = customAssets.value
                val computed = withContext(Dispatchers.Default) {
                    computeAutoEli5Reel(
                        project = projectSnapshot,
                        assetsSnapshot = assetsSnapshot,
                        replaceClips = replaceClips
                    )
                }
                val count = applyComputedStoryboard(computed)
                onDone(count)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun generateAutoEli5Reel(replaceClips: Boolean = true): Int {
        val computed = computeAutoEli5Reel(
            project = _currentProject.value,
            assetsSnapshot = customAssets.value,
            replaceClips = replaceClips
        )
        return applyComputedStoryboard(computed)
    }

    private fun computeAutoEli5Reel(
        project: NewsProject,
        assetsSnapshot: List<CustomTaggedAsset>,
        replaceClips: Boolean
    ): ComputedStoryboardResult {
        val template = NewsTemplateCatalog.getById("eli5_explainer_2d")
        val eli5SampleScript = """
            00:00 - 00:03 সহজ ভাষায় আজকের জটিল বিষয়টি একদম পরিষ্কারভাবে বুঝে নেওয়া যাক
            00:03 - 00:06 ২০১৯, ২০২০ আর ২০২৫ এই তিন অধ্যায়ের সময়রেখায় আসল বদল ঘটেছে
            00:06 - 00:09 ক্যাপিটল বনাম চায়ের দোকানের আলাপেই লুকিয়ে আছে সাধারণ মানুষের প্রশ্ন
            00:09 - 00:12 সীমান্তের ফাঁকা জমিতে লাউডস্পিকারে গান আর প্রচারণার আসল ঘটনা কী
            00:12 - 00:15 সিনেমা বনাম বাস্তবতায় কল্পকাহিনী আর মিথ্যা দিবাস্বপ্ন এবার বাতিল
            00:15 - 00:18 নাগরিক ঐক্য আর সত্য তথ্যেই তৈরি হবে সবার জন্য পরিষ্কার উত্তর
        """.trimIndent()

        val workingProject = if (project.subtitles.cues.isEmpty() && project.scriptText.isBlank()) {
            project.copy(scriptText = eli5SampleScript)
        } else {
            project
        }

        val isAutoOrEmptySubs = workingProject.subtitles.cues.isEmpty() ||
            workingProject.subtitles.fileName.startsWith("Auto_")
        val cues = if (workingProject.scriptText.isNotBlank() && isAutoOrEmptySubs) {
            OfflineStoryboardEngine.buildCuesFromProject(
                workingProject.copy(subtitles = workingProject.subtitles.copy(cues = emptyList()))
            )
        } else {
            OfflineStoryboardEngine.buildCuesFromProject(workingProject)
        }
        if (cues.isEmpty()) return ComputedStoryboardResult(updatedProject = null, stickerCount = 0)

        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = template.defaultTransitionCycle,
            documentaryMode = false,
            contentStyle = AutoContentStyle.ELI5_EXPLAINER_2D,
            customAssets = assetsSnapshot
        )

        val hasRealPre = hasRealFootage(workingProject.clips)
        val finalClips = when {
            hasRealPre -> applyNewsMotionToPhotoClips(workingProject.clips)
            replaceClips || workingProject.clips.isEmpty() -> generated.sceneClips
            else -> workingProject.clips
        }
        val hasRealFinalMedia = hasRealFootage(finalClips)
        val finalStickers = if (hasRealFinalMedia) emptyList() else generated.stickers
        val finalOverlays = when {
            hasRealFinalMedia && !workingProject.textMotionOnFootageEnabled -> emptyList()
            hasRealFinalMedia && workingProject.textMotionOnFootageEnabled -> generated.textOverlays
            replaceClips || workingProject.textOverlays.isEmpty() -> generated.textOverlays
            else -> workingProject.textOverlays
        }

        val eli5Preset = SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX
        val eli5Sub = workingProject.subtitles.copy(
            enabled = true,
            fileName = workingProject.subtitles.fileName.ifBlank { "Auto_ELI5_Captions" },
            preset = eli5Preset,
            animation = SubtitleAnimation.WORD_HIGHLIGHT,
            lineMode = SubtitleLineMode.MULTILINE,
            yNorm = 0.82f,
            textColorArgb = eli5Preset.defaultTextArgb,
            highlightColorArgb = eli5Preset.defaultHighlightArgb,
            strokeColorArgb = eli5Preset.defaultStrokeArgb,
            cues = if (isAutoOrEmptySubs) generated.cues else workingProject.subtitles.cues
        )

        val baseUpdated = workingProject.copy(
            templateId = template.id,
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = template.primaryColorHex,
            accentColorHex = template.accentColorHex,
            contentStyle = AutoContentStyle.ELI5_EXPLAINER_2D,
            showLowerThird = false,
            showTicker = false,
            showLiveBadge = false,
            showProgressBar = true,
            clips = finalClips,
            animatedStickers = finalStickers,
            textOverlays = finalOverlays,
            subtitles = eli5Sub
        )
        val syncedUpdated = if (hasRealFinalMedia) {
            syncCustomAssetAutoOverlaysForProject(
                project = baseUpdated,
                customAssetsList = assetsSnapshot,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = false
            )
        } else {
            baseUpdated
        }

        return ComputedStoryboardResult(
            updatedProject = syncedUpdated,
            selectedClipId = finalClips.firstOrNull()?.id,
            seekTargetMs = 300L,
            stickerCount = syncedUpdated.animatedStickers.size
        )
    }

    /**
     * Switches the auto-visual generation mode (Sticker+Text / Pure Vector / 2D Animation / SVG)
     * and replaces previously auto-generated scenes, stickers, and overlays cleanly in-place.
     */
    fun selectVisualModeAndGenerateAsync(mode: AutoVisualMode, onDone: (Int) -> Unit = {}) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val projectSnapshot = _currentProject.value
                val assetsSnapshot = customAssets.value
                val computed = withContext(Dispatchers.Default) {
                    computeVisualModeUpdate(
                        project = projectSnapshot,
                        assetsSnapshot = assetsSnapshot,
                        mode = mode
                    )
                }
                val count = applyComputedStoryboard(computed)
                onDone(count)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun selectVisualModeAndGenerate(mode: AutoVisualMode): Int {
        val computed = computeVisualModeUpdate(
            project = _currentProject.value,
            assetsSnapshot = customAssets.value,
            mode = mode
        )
        return applyComputedStoryboard(computed)
    }

    private fun computeVisualModeUpdate(
        project: NewsProject,
        assetsSnapshot: List<CustomTaggedAsset>,
        mode: AutoVisualMode
    ): ComputedStoryboardResult {
        val template = NewsTemplateCatalog.getById(project.templateId)
        val hasRealUserMedia = hasRealFootage(project.clips)

        val baseProject = if (project.subtitles.cues.isEmpty() && project.scriptText.isBlank()) {
            val sampleScript = """
                00:00 - 00:04 মহাসড়কে নিরাপত্তা ও উদ্ধার তৎপরতায় নতুন ১০০টি ইউনিট যুক্ত হয়েছে
                00:04 - 00:08 বিদ্যুৎ ও গ্যাস খাতে পাঁচশো কোটি টাকার নতুন বাজেট অনুমোদন
                00:08 - 00:12 বাংলাদেশের আকাশসীমায় বিমান বাহিনীর ২২,০০০ ফুট উচ্চতায় বিশেষ মহড়া
                00:12 - 00:16 অর্থনীতি ও প্রযুক্তিতে ২৫ শতাংশ প্রবৃদ্ধি নিয়ে বিশেষ বিশ্লেষণ
            """.trimIndent()
            project.copy(scriptText = sampleScript, visualMode = mode)
        } else {
            project.copy(visualMode = mode)
        }

        val isAutoOrEmptySubs = baseProject.subtitles.cues.isEmpty() ||
            baseProject.subtitles.fileName.startsWith("Auto_")
        val cues = if (baseProject.scriptText.isNotBlank() && isAutoOrEmptySubs) {
            OfflineStoryboardEngine.buildCuesFromProject(
                baseProject.copy(subtitles = baseProject.subtitles.copy(cues = emptyList()))
            )
        } else {
            OfflineStoryboardEngine.buildCuesFromProject(baseProject)
        }
        if (cues.isEmpty()) {
            return ComputedStoryboardResult(updatedProject = baseProject, stickerCount = 0)
        }

        val targetDurMs = when {
            baseProject.audio.voiceoverDurationMs > 1_500L -> baseProject.audio.voiceoverDurationMs
            !isAutoOrEmptySubs -> cues.maxOfOrNull { it.endMs } ?: 0L
            project.clips.isNotEmpty() && project.totalDurationMs > 1_500L -> project.totalDurationMs
            else -> 0L
        }

        val useDocMode = baseProject.contentStyle == AutoContentStyle.DOCUMENTARY ||
            baseProject.contentStyle == AutoContentStyle.SOCIAL_LIFESTYLE
        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = template.defaultTransitionCycle,
            documentaryMode = useDocMode,
            contentStyle = baseProject.contentStyle,
            customAssets = assetsSnapshot,
            visualMode = mode,
            targetTotalDurationMs = targetDurMs
        )

        val finalClips = if (!hasRealUserMedia) {
            generated.sceneClips
        } else {
            applyNewsMotionToPhotoClips(baseProject.clips)
        }
        val finalStickers = if (hasRealUserMedia) emptyList() else generated.stickers
        val finalOverlays = when {
            !hasRealUserMedia -> generated.textOverlays
            baseProject.textMotionOnFootageEnabled -> generated.textOverlays
            else -> emptyList()
        }
        val isCleanStageMode = mode == AutoVisualMode.FACT_DOC_CINEMA || mode == AutoVisualMode.CUSTOM_ELEMENTS_ONLY
        val updatedSubtitles = when {
            isAutoOrEmptySubs -> baseProject.subtitles.copy(
                enabled = true,
                fileName = baseProject.subtitles.fileName.ifBlank { "Auto_Script_Captions" },
                preset = generated.recommendedSubPreset,
                animation = generated.recommendedSubAnim,
                yNorm = if (isCleanStageMode) 0.84f else baseProject.subtitles.yNorm,
                textColorArgb = generated.recommendedSubPreset.defaultTextArgb,
                highlightColorArgb = generated.recommendedSubPreset.defaultHighlightArgb,
                strokeColorArgb = generated.recommendedSubPreset.defaultStrokeArgb,
                cues = generated.cues
            )
            isCleanStageMode -> baseProject.subtitles.copy(
                enabled = true,
                preset = SubtitlePresetStyle.FACT_MINT_PILL,
                animation = SubtitleAnimation.WORD_HIGHLIGHT,
                yNorm = 0.84f,
                textColorArgb = SubtitlePresetStyle.FACT_MINT_PILL.defaultTextArgb,
                highlightColorArgb = SubtitlePresetStyle.FACT_MINT_PILL.defaultHighlightArgb,
                strokeColorArgb = SubtitlePresetStyle.FACT_MINT_PILL.defaultStrokeArgb
            )
            else -> baseProject.subtitles
        }

        val baseUpdated = baseProject.copy(
            visualMode = mode,
            showLiveBadge = if (isCleanStageMode) false else baseProject.showLiveBadge,
            showLowerThird = if (isCleanStageMode) false else baseProject.showLowerThird,
            showTicker = if (isCleanStageMode) false else baseProject.showTicker,
            clips = finalClips,
            animatedStickers = finalStickers,
            textOverlays = finalOverlays,
            subtitles = updatedSubtitles
        )
        val syncedUpdated = if (hasRealUserMedia) {
            syncCustomAssetAutoOverlaysForProject(
                project = baseUpdated,
                customAssetsList = assetsSnapshot,
                autoMatchEnabled = studioSettings.value.autoMatchCustomAssetsOnFootage,
                preserveExistingStickers = true
            )
        } else {
            baseUpdated
        }

        return ComputedStoryboardResult(
            updatedProject = syncedUpdated,
            selectedClipId = finalClips.firstOrNull()?.id,
            seekTargetMs = 300L,
            stickerCount = syncedUpdated.animatedStickers.size
        )
    }

    /**
     * Separate Text Motion Graphics toggle for photo/video footage and storyboards:
     * generates kinetic text overlays without placing auto-stickers over user footage, or clears them when turned OFF.
     */
    fun toggleOrGenerateTextMotionGraphicsAsync(onDone: (Boolean, Int) -> Unit = { _, _ -> }) {
        viewModelScope.launch {
            _isGeneratingScenes.value = true
            try {
                val snapshot = _currentProject.value
                val assetsSnapshot = customAssets.value
                val (updated, enabled, count) = withContext(Dispatchers.Default) {
                    computeTextMotionToggle(snapshot, assetsSnapshot)
                }
                updateProject(updated)
                onDone(enabled, count)
            } finally {
                _isGeneratingScenes.value = false
            }
        }
    }

    fun toggleOrGenerateTextMotionGraphics(): Pair<Boolean, Int> {
        val (updated, enabled, count) = computeTextMotionToggle(_currentProject.value, customAssets.value)
        updateProject(updated)
        return enabled to count
    }

    private fun computeTextMotionToggle(
        project: NewsProject,
        assetsSnapshot: List<CustomTaggedAsset>
    ): Triple<NewsProject, Boolean, Int> {
        val enable = !project.textMotionOnFootageEnabled
        val hasReal = hasRealFootage(project.clips)
        if (!enable) {
            val clearedStickers = if (hasReal) {
                project.animatedStickers.filter { it.catalogId.startsWith("custom_") }
            } else {
                project.animatedStickers
            }
            return Triple(
                project.copy(
                    textMotionOnFootageEnabled = false,
                    textOverlays = emptyList(),
                    animatedStickers = clearedStickers
                ),
                false,
                0
            )
        }

        val template = NewsTemplateCatalog.getById(project.templateId)
        val totalDur = project.totalDurationMs.coerceAtLeast(project.audio.voiceoverDurationMs).coerceAtLeast(6000L)
        val cues = when {
            project.subtitles.cues.isNotEmpty() -> project.subtitles.cues
            project.scriptText.isNotBlank() -> OfflineStoryboardEngine.parseScriptToTimedCues(project.scriptText, totalDur)
            else -> emptyList()
        }

        val overlays: List<TextOverlayItem> = if (cues.isNotEmpty()) {
            val generated = OfflineStoryboardEngine.generateStoryboard(
                cues = cues,
                transitionCycle = template.defaultTransitionCycle,
                documentaryMode = project.contentStyle == AutoContentStyle.DOCUMENTARY,
                contentStyle = project.contentStyle,
                customAssets = assetsSnapshot,
                visualMode = AutoVisualMode.STICKER_TEXT,
                includeEndCard = false,
                targetTotalDurationMs = totalDur
            )
            generated.textOverlays.ifEmpty {
                buildKineticClipTextOverlays(project)
            }
        } else {
            buildKineticClipTextOverlays(project)
        }

        val updated = project.copy(
            textMotionOnFootageEnabled = true,
            textOverlays = overlays,
            animatedStickers = if (hasReal) project.animatedStickers.filter { it.catalogId.startsWith("custom_") } else project.animatedStickers
        )
        return Triple(updated, true, overlays.size)
    }

    private fun buildKineticClipTextOverlays(project: NewsProject): List<TextOverlayItem> {
        val styles = listOf(
            OverlayStyle.RED_PILL,
            OverlayStyle.AMBER_TAG,
            OverlayStyle.DARK_BOX,
            OverlayStyle.NEON_SLAM
        )
        val gradients = listOf(
            GradientPreset.ROAST_CRIMSON_FLAME,
            GradientPreset.CYBER_NEON_3,
            GradientPreset.SUNSET_FIRE_3,
            GradientPreset.ARCTIC_CYAN_BLUE
        )
        val yPositions = listOf(0.18f, 0.24f, 0.20f)
        val headlineWords = project.headlineText
            .split(Regex("""[,।|•\-–\n]+"""))
            .map { it.trim() }
            .filter { it.length >= 4 }

        if (project.clips.isEmpty()) {
            val label = headlineWords.firstOrNull() ?: project.title.ifBlank { "BREAKING NEWS" }
            return listOf(
                TextOverlayItem(
                    text = label.take(36),
                    startMs = 0L,
                    endMs = 4500L,
                    xNorm = 0.50f,
                    yNorm = 0.20f,
                    style = OverlayStyle.RED_PILL,
                    gradient = GradientConfig(preset = GradientPreset.ROAST_CRIMSON_FLAME, animMode = GradientAnimMode.FLOW_SLIDE)
                )
            )
        }

        var cursorMs = 0L
        return project.clips.mapIndexed { idx, clip ->
            val dur = (clip.durationMs / clip.speed).toLong().coerceAtLeast(800L)
            val start = cursorMs
            val end = cursorMs + dur
            cursorMs = end
            val cleanTitle = clip.title
                .substringBeforeLast('.')
                .replace(Regex("""^(Photo|Video|Clip|IMG|VID|Screenshot)[_\-\s]*""", RegexOption.IGNORE_CASE), "")
                .trim()
            val text = when {
                headlineWords.isNotEmpty() -> headlineWords[idx % headlineWords.size]
                cleanTitle.length >= 4 -> cleanTitle
                project.subHeadlineText.isNotBlank() -> project.subHeadlineText
                else -> "সংবাদ প্রতিবেদন • দৃশ্য ${idx + 1}"
            }.take(34)
            TextOverlayItem(
                text = text,
                startMs = start,
                endMs = end,
                xNorm = 0.50f,
                yNorm = yPositions[idx % yPositions.size],
                style = styles[idx % styles.size],
                gradient = GradientConfig(
                    preset = gradients[idx % gradients.size],
                    animMode = GradientAnimMode.FLOW_SLIDE
                )
            )
        }
    }

    fun setVoiceoverUri(uri: Uri) {
        viewModelScope.launch {
            val (dur, name) = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                val d = bitmapLoader.probeAudioDurationMs(uri)
                val n = queryDisplayName(uri) ?: "Voiceover Audio"
                d to n
            }
            val p = _currentProject.value
            val cueMaxEnd = p.subtitles.cues.maxOfOrNull { it.endMs } ?: 0L
            val targetDur = if (dur > 1000L) maxOf(dur, cueMaxEnd) else 0L
            val syncedClips = if (targetDur > 1000L) {
                OfflineStoryboardEngine.syncClipsToExactDuration(p.clips, targetDur)
            } else {
                p.clips
            }
            updateProject(
                p.copy(
                    clips = syncedClips,
                    audio = p.audio.copy(
                        voiceoverUri = uri.toString(),
                        voiceoverName = name,
                        voiceoverDurationMs = dur
                    )
                )
            )
        }
    }

    fun clearVoiceover() {
        val p = _currentProject.value
        updateProject(
            p.copy(
                audio = p.audio.copy(voiceoverUri = null, voiceoverName = "", voiceoverDurationMs = 0L)
            )
        )
    }

    fun setBgmUri(uri: Uri) {
        viewModelScope.launch {
            val name = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                queryDisplayName(uri) ?: "Background Music"
            }
            val p = _currentProject.value
            updateProject(
                p.copy(
                    audio = p.audio.copy(
                        bgmUri = uri.toString(),
                        bgmName = name,
                        bgmPresetId = null
                    )
                )
            )
        }
    }

    fun selectBgmPreset(presetId: String?) {
        val p = _currentProject.value
        updateProject(
            p.copy(
                audio = p.audio.copy(
                    bgmUri = null,
                    bgmName = presetId ?: "",
                    bgmPresetId = presetId
                )
            )
        )
    }

    fun updateAudioOptions(
        voiceoverVolume: Float = _currentProject.value.audio.voiceoverVolume,
        bgmVolume: Float = _currentProject.value.audio.bgmVolume,
        autoDucking: Boolean = _currentProject.value.audio.autoDucking,
        voiceBoost: Boolean = _currentProject.value.audio.voiceBoost,
        sfxOnTransitions: Boolean = _currentProject.value.audio.sfxOnTransitions
    ) {
        val p = _currentProject.value
        updateProject(
            p.copy(
                audio = p.audio.copy(
                    voiceoverVolume = voiceoverVolume,
                    bgmVolume = bgmVolume,
                    autoDucking = autoDucking,
                    voiceBoost = voiceBoost,
                    sfxOnTransitions = sfxOnTransitions
                )
            ),
            recordUndo = false
        )
    }

    fun startVoiceoverRecording() {
        pause()
        val started = voiceRecorder.startRecording()
        if (started != null) {
            _isRecordingVoiceover.value = true
            _recordingSeconds.value = 0
            recordingTimerJob?.cancel()
            recordingTimerJob = viewModelScope.launch {
                while (isActive && _isRecordingVoiceover.value) {
                    delay(1000L)
                    _recordingSeconds.value += 1
                }
            }
        }
    }

    fun stopVoiceoverRecording() {
        recordingTimerJob?.cancel()
        _isRecordingVoiceover.value = false
        val file = voiceRecorder.stopRecording() ?: return
        val uri = Uri.fromFile(file)
        val dur = bitmapLoader.probeAudioDurationMs(uri).coerceAtLeast(_recordingSeconds.value * 1000L)
        val p = _currentProject.value
        val cueMaxEnd = p.subtitles.cues.maxOfOrNull { it.endMs } ?: 0L
        val targetDur = if (dur > 1000L) maxOf(dur, cueMaxEnd) else 0L
        val syncedClips = if (targetDur > 1000L) {
            OfflineStoryboardEngine.syncClipsToExactDuration(p.clips, targetDur)
        } else {
            p.clips
        }
        updateProject(
            p.copy(
                clips = syncedClips,
                audio = p.audio.copy(
                    voiceoverUri = uri.toString(),
                    voiceoverName = "Recorded Script (${_recordingSeconds.value}s)",
                    voiceoverDurationMs = dur
                )
            )
        )
    }

    fun saveBgmAsDefault() {
        viewModelScope.launch {
            val audio = _currentProject.value.audio
            val persistedUri = audio.bgmUri?.let { raw ->
                if (raw.startsWith("content://")) {
                    persistAssetToDefaults(Uri.parse(raw), "default_bgm", "mp3") ?: raw
                } else {
                    raw
                }
            }
            val savedAudio = audio.copy(bgmUri = persistedUri)
            if (persistedUri != audio.bgmUri) {
                updateProject(_currentProject.value.copy(audio = savedAudio), recordUndo = false)
            }
            prefs.saveDefaultBgm(savedAudio, enabled = true)
        }
    }

    fun toggleDefaultBgmEnabled(enabled: Boolean) {
        viewModelScope.launch {
            prefs.setDefaultBgmEnabled(enabled)
        }
    }

    fun clearDefaultBgm() {
        viewModelScope.launch {
            deleteDefaultFilesWithPrefix("default_bgm")
            prefs.clearDefaultBgm()
        }
    }

    fun updateLogoConfig(recordUndo: Boolean = true, transform: (LogoConfig) -> LogoConfig) {
        val updatedLogo = transform(_currentProject.value.logo)
        updateProject(_currentProject.value.copy(logo = updatedLogo), recordUndo = recordUndo)
    }

    fun setCustomLogoUri(uri: Uri) {
        viewModelScope.launch {
            runCatching {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val mime = context.contentResolver.getType(uri) ?: ""
            val ext = if (mime.contains("gif", ignoreCase = true)) "gif" else "png"
            val stableUri = copyUriToInternalDir(uri, "logos", "project_logo", ext) ?: uri.toString()
            updateLogoConfig { it.copy(enabled = true, customUri = stableUri) }
        }
    }

    fun setAndSaveDefaultLogoUri(uri: Uri, onSaved: () -> Unit = {}) {
        viewModelScope.launch {
            runCatching {
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val mime = context.contentResolver.getType(uri) ?: ""
            val ext = if (mime.contains("gif", ignoreCase = true)) "gif" else "png"
            val persistedUri = persistAssetToDefaults(uri, "default_logo", ext) ?: uri.toString()
            val updatedLogo = _currentProject.value.logo.copy(enabled = true, customUri = persistedUri)
            updateProject(_currentProject.value.copy(logo = updatedLogo), recordUndo = false)
            prefs.saveDefaultLogo(updatedLogo)
            onSaved()
        }
    }

    fun saveLogoAsDefault() {
        viewModelScope.launch {
            val logo = _currentProject.value.logo
            val persistedUri = logo.customUri?.let { raw ->
                val uri = Uri.parse(raw)
                val mime = context.contentResolver.getType(uri) ?: ""
                val ext = if (mime.contains("gif", ignoreCase = true) || raw.endsWith(".gif", true)) "gif" else "png"
                if (raw.startsWith("content://") || raw.startsWith("file://")) {
                    persistAssetToDefaults(uri, "default_logo", ext) ?: raw
                } else {
                    raw
                }
            }
            val finalLogo = logo.copy(customUri = persistedUri)
            if (persistedUri != logo.customUri) {
                updateProject(_currentProject.value.copy(logo = finalLogo), recordUndo = false)
            }
            prefs.saveDefaultLogo(finalLogo)
        }
    }

    fun clearDefaultLogo() {
        viewModelScope.launch {
            deleteDefaultFilesWithPrefix("default_logo")
            prefs.clearDefaultLogo()
            updateLogoConfig {
                it.copy(
                    enabled = true,
                    customUri = null,
                    channelTag = "",
                    position = com.example.model.LogoPosition.TOP_RIGHT,
                    sizePercent = 0.13f,
                    opacity = 0.92f,
                    animatedPulse = true
                )
            }
        }
    }

    private suspend fun persistAssetToDefaults(uri: Uri, prefix: String, fallbackExt: String): String? =
        withContext(Dispatchers.IO) {
            runCatching {
                val dir = File(context.filesDir, "defaults").apply { mkdirs() }
                deleteDefaultFilesWithPrefix(prefix)
                val dispName = queryDisplayName(uri) ?: ""
                val ext = dispName.substringAfterLast('.', "").lowercase()
                    .takeIf { it.length in 2..5 && it.all { ch -> ch.isLetterOrDigit() } }
                    ?: fallbackExt
                val dest = File(dir, "${prefix}_${System.currentTimeMillis()}.$ext")
                val inputStream = if (uri.scheme == "file" && uri.path != null) {
                    File(uri.path!!).inputStream()
                } else {
                    context.contentResolver.openInputStream(uri)
                }
                inputStream?.use { input ->
                    dest.outputStream().use { output ->
                        input.copyTo(output, bufferSize = 16 * 1024)
                    }
                } ?: return@withContext null
                Uri.fromFile(dest).toString()
            }.getOrNull()
        }

    private suspend fun copyUriToInternalDir(uri: Uri, folderName: String, prefix: String, fallbackExt: String): String? =
        withContext(Dispatchers.IO) {
            runCatching {
                val dir = File(context.filesDir, folderName).apply { mkdirs() }
                val dispName = queryDisplayName(uri) ?: ""
                val ext = dispName.substringAfterLast('.', "").lowercase()
                    .takeIf { it.length in 2..5 && it.all { ch -> ch.isLetterOrDigit() } }
                    ?: fallbackExt
                val dest = File(dir, "${prefix}_${System.currentTimeMillis()}.$ext")
                context.contentResolver.openInputStream(uri)?.use { input ->
                    dest.outputStream().use { output ->
                        input.copyTo(output, bufferSize = 16 * 1024)
                    }
                } ?: return@withContext null
                Uri.fromFile(dest).toString()
            }.getOrNull()
        }

    private fun deleteDefaultFilesWithPrefix(prefix: String) {
        val dir = File(context.filesDir, "defaults")
        if (dir.exists()) {
            dir.listFiles()?.forEach { f ->
                if (f.name.startsWith(prefix)) {
                    f.delete()
                }
            }
        }
    }

    fun setDefaultResolution(res: ExportResolution) {
        viewModelScope.launch {
            prefs.saveDefaultResolution(res)
        }
    }

    fun togglePlayPause() {
        if (_isPlaying.value) pause() else play()
    }

    fun play() {
        val total = _currentProject.value.totalDurationMs.coerceAtLeast(1000L)
        if (_playheadMs.value >= total - 50L) {
            _playheadMs.value = 0L
        }
        _isPlaying.value = true
        playbackJob?.cancel()
        playbackJob = viewModelScope.launch {
            var lastTick = System.currentTimeMillis()
            while (isActive && _isPlaying.value) {
                val now = System.currentTimeMillis()
                val dt = (now - lastTick).coerceIn(1L, 80L)
                lastTick = now
                val next = _playheadMs.value + dt
                val maxDur = _currentProject.value.totalDurationMs.coerceAtLeast(1000L)
                if (next >= maxDur) {
                    _playheadMs.value = 0L
                    pause()
                    break
                } else {
                    _playheadMs.value = next
                    previewAudio.syncAndPlay(_currentProject.value, next)
                }
                delay(33L)
            }
        }
    }

    fun pause() {
        _isPlaying.value = false
        playbackJob?.cancel()
        previewAudio.pause()
    }

    fun seekTo(ms: Long) {
        val maxDur = _currentProject.value.totalDurationMs.coerceAtLeast(1000L)
        _playheadMs.value = ms.coerceIn(0L, maxDur)
        if (_isPlaying.value) {
            previewAudio.syncAndPlay(_currentProject.value, _playheadMs.value, forceSync = true)
        }
    }

    fun startExport(resolution: ExportResolution) {
        pause()
        exportJob?.cancel()
        exportJob = viewModelScope.launch {
            _exportState.value = ExportUiState.Running(ExportProgress(0.01f, "Preparing export..."))
            try {
                val result = exporter.export(_currentProject.value, resolution) { prog ->
                    _exportState.value = ExportUiState.Running(prog)
                }
                _exportState.value = ExportUiState.Success(result)
            } catch (t: Throwable) {
                _exportState.value = ExportUiState.Error(t.message ?: "Export failed")
            }
        }
    }

    fun cancelExport() {
        exportJob?.cancel()
        _exportState.value = ExportUiState.Idle
    }

    fun dismissExportDialog() {
        _exportState.value = ExportUiState.Idle
    }

    private fun updateProject(updated: NewsProject, recordUndo: Boolean = true) {
        hasUserEdited = true
        if (recordUndo && updated != _currentProject.value) {
            undoStack.addLast(_currentProject.value)
            if (undoStack.size > 8) undoStack.removeFirst()
            redoStack.clear()
            syncHistoryFlags()
        }
        _currentProject.value = updated
        scheduleAutoSave(updated)
    }

    private fun scheduleAutoSave(project: NewsProject) {
        autoSaveJob?.cancel()
        autoSaveJob = viewModelScope.launch {
            delay(650L)
            withContext(Dispatchers.IO) {
                repository.saveProject(project)
            }
        }
    }

    private fun queryDisplayName(uri: Uri): String? {
        return runCatching {
            context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
                ?.use { cursor ->
                    if (cursor.moveToFirst()) cursor.getString(0) else null
                }
        }.getOrNull()
    }

    // =========================================================================
    // Script Footage Shot-List Planner + In-App Web Download + Vault Auto-Reuse
    // =========================================================================

    fun analyzeCurrentProjectForFootageShots(): Int {
        val proj = _currentProject.value
        val vault = customAssets.value
        return when {
            proj.subtitles.cues.isNotEmpty() -> {
                scriptFootageCuesCache = proj.subtitles.cues
                val shots = ScriptFootageAnalyzer.analyzeCues(proj.subtitles.cues, vault)
                _scriptFootageShots.value = shots
                _scriptFootageSourceName.value = proj.subtitles.fileName.ifBlank { proj.title }
                shots.size
            }
            proj.scriptText.isNotBlank() -> {
                analyzeRawScriptTextForFootageShots(proj.scriptText, proj.title)
            }
            else -> {
                loadSampleScriptForFootageShots()
            }
        }
    }

    fun loadSampleScriptForFootageShots(): Int {
        return analyzeRawScriptTextForFootageShots(
            rawText = ScriptFootageAnalyzer.sampleBengaliShotListSrt,
            sourceTitle = "ডেমো বাংলা নিউজ SRT"
        )
    }

    fun analyzeRawScriptTextForFootageShots(
        rawText: String,
        sourceTitle: String = "পেস্ট করা স্ক্রিপ্ট"
    ): Int {
        val (cues, shots) = ScriptFootageAnalyzer.analyzeRawScript(
            rawText = rawText,
            fileName = sourceTitle,
            existingVault = customAssets.value
        )
        scriptFootageCuesCache = cues
        _scriptFootageShots.value = shots
        _scriptFootageSourceName.value = sourceTitle
        return shots.size
    }

    fun importScriptFileForFootageShots(uri: Uri, onDone: (Int) -> Unit = {}) {
        viewModelScope.launch {
            val dispName = queryDisplayName(uri) ?: "Script.srt"
            val text = withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.bufferedReader(Charsets.UTF_8)?.use { it.readText() }
                }.getOrNull()
            }
            if (text.isNullOrBlank()) {
                onDone(0)
                return@launch
            }
            val vault = customAssets.value.ifEmpty { customAssetRepository.assets.first() }
            val (cues, shots) = withContext(Dispatchers.Default) {
                ScriptFootageAnalyzer.analyzeRawScript(text, dispName, vault)
            }
            scriptFootageCuesCache = cues
            _scriptFootageShots.value = shots
            _scriptFootageSourceName.value = dispName
            onDone(shots.size)
        }
    }

    fun downloadWebMediaForShot(
        shotId: String,
        imageUrl: String,
        refererUrl: String?,
        saveToVault: Boolean,
        role: CustomAssetRole,
        onResult: (Boolean, String) -> Unit
    ) {
        if (_isDownloadingWebMedia.value) return
        val targetShot = _scriptFootageShots.value.firstOrNull { it.id == shotId } ?: run {
            onResult(false, "শট খুঁজে পাওয়া যায়নি")
            return
        }
        viewModelScope.launch {
            _isDownloadingWebMedia.value = true
            try {
                val dl = WebMediaDownloader.downloadImageOrGifToVault(
                    context = context,
                    rawUrl = imageUrl,
                    refererUrl = refererUrl
                )
                if (dl.fileUri.isBlank()) {
                    onResult(false, dl.errorMessage ?: "ছবি/GIF ডাউনলোড করা যায়নি")
                    return@launch
                }

                val assetName = targetShot.visualNeedTitle.take(36).ifBlank { "ওয়েব ফুটেজ" }
                var savedAsset: CustomTaggedAsset? = null
                if (saveToVault) {
                    val tags = (targetShot.autoTags + targetShot.searchQueryBn.split(" ").filter { it.length >= 2 })
                        .distinct()
                        .take(10)
                    val newAsset = CustomTaggedAsset(
                        id = UUID.randomUUID().toString(),
                        name = assetName,
                        subtitle = "",
                        imageUri = dl.fileUri,
                        role = role,
                        tags = tags.ifEmpty { listOf(assetName) },
                        preferredMotion = StickerMotion.POP_SPRING,
                        defaultScale = 1.45f,
                        enabled = true
                    )
                    customAssetRepository.saveAsset(newAsset)
                    savedAsset = newAsset
                }

                attachMediaToShotAndAutoReuse(
                    shotId = shotId,
                    mediaUri = dl.fileUri,
                    assetId = savedAsset?.id,
                    assetName = assetName,
                    isVideo = false,
                    isGif = dl.isGif,
                    role = role,
                    savedAssetForReuse = savedAsset
                )

                val msg = if (saveToVault) {
                    if (dl.isGif) "GIF ডাউনলোড হয়ে শটে বসেছে ও ভল্টে সেভ হয়েছে!"
                    else "ফটো ডাউনলোড হয়ে শটে বসেছে ও ভল্টে সেভ হয়েছে!"
                } else {
                    "ফুটেজ ডাউনলোড হয়ে শটে যুক্ত হয়েছে!"
                }
                onResult(true, msg)
            } finally {
                _isDownloadingWebMedia.value = false
            }
        }
    }

    fun assignLocalMediaToShot(
        shotId: String,
        sourceUri: Uri,
        isVideo: Boolean,
        saveToVault: Boolean,
        role: CustomAssetRole,
        onResult: (Boolean) -> Unit
    ) {
        val targetShot = _scriptFootageShots.value.firstOrNull { it.id == shotId } ?: run {
            onResult(false)
            return
        }
        viewModelScope.launch {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    sourceUri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            val dispName = queryDisplayName(sourceUri) ?: targetShot.visualNeedTitle.take(32)
            if (isVideo) {
                attachMediaToShotAndAutoReuse(
                    shotId = shotId,
                    mediaUri = sourceUri.toString(),
                    assetId = null,
                    assetName = dispName,
                    isVideo = true,
                    isGif = false,
                    role = CustomAssetRole.BACKGROUND_SCENE,
                    savedAssetForReuse = null
                )
                onResult(true)
                return@launch
            }

            val savedUri = customAssetRepository.importImageToVault(sourceUri)
            if (savedUri.isNullOrBlank()) {
                onResult(false)
                return@launch
            }
            val isGif = savedUri.endsWith(".gif", ignoreCase = true)
            var savedAsset: CustomTaggedAsset? = null
            if (saveToVault) {
                val assetName = targetShot.visualNeedTitle.take(36).ifBlank { dispName }
                val tags = (targetShot.autoTags + dispName.substringBeforeLast('.')).distinct().take(10)
                val newAsset = CustomTaggedAsset(
                    id = UUID.randomUUID().toString(),
                    name = assetName,
                    subtitle = "",
                    imageUri = savedUri,
                    role = role,
                    tags = tags.ifEmpty { listOf(assetName) },
                    preferredMotion = StickerMotion.POP_SPRING,
                    defaultScale = 1.45f,
                    enabled = true
                )
                customAssetRepository.saveAsset(newAsset)
                savedAsset = newAsset
            }
            attachMediaToShotAndAutoReuse(
                shotId = shotId,
                mediaUri = savedUri,
                assetId = savedAsset?.id,
                assetName = savedAsset?.name ?: dispName,
                isVideo = false,
                isGif = isGif,
                role = role,
                savedAssetForReuse = savedAsset
            )
            onResult(true)
        }
    }

    fun assignVaultAssetToShot(shotId: String, asset: CustomTaggedAsset) {
        val isGif = asset.imageUri.endsWith(".gif", ignoreCase = true)
        attachMediaToShotAndAutoReuse(
            shotId = shotId,
            mediaUri = asset.imageUri,
            assetId = asset.id,
            assetName = asset.name,
            isVideo = false,
            isGif = isGif,
            role = asset.role,
            savedAssetForReuse = null
        )
    }

    fun updateFootageShotRole(shotId: String, newRole: CustomAssetRole) {
        _scriptFootageShots.value = _scriptFootageShots.value.map { s ->
            if (s.id == shotId) s.copy(assignedRole = newRole) else s
        }
    }

    fun clearFootageShotMedia(shotId: String) {
        _scriptFootageShots.value = _scriptFootageShots.value.map { s ->
            if (s.id == shotId) {
                s.copy(
                    assignedMediaUri = null,
                    assignedAssetId = null,
                    assignedAssetName = null,
                    assignedIsVideo = false,
                    assignedIsGif = false,
                    isAutoMatchedFromVault = false
                )
            } else {
                s
            }
        }
    }

    private fun attachMediaToShotAndAutoReuse(
        shotId: String,
        mediaUri: String,
        assetId: String?,
        assetName: String,
        isVideo: Boolean,
        isGif: Boolean,
        role: CustomAssetRole,
        savedAssetForReuse: CustomTaggedAsset?
    ) {
        _scriptFootageShots.value = _scriptFootageShots.value.map { shot ->
            when {
                shot.id == shotId -> shot.copy(
                    assignedMediaUri = mediaUri,
                    assignedAssetId = assetId,
                    assignedAssetName = assetName,
                    assignedIsVideo = isVideo,
                    assignedIsGif = isGif,
                    assignedRole = role,
                    isAutoMatchedFromVault = false
                )
                !shot.isFilled && savedAssetForReuse != null &&
                    OfflineStoryboardEngine.matchCustomAssetsForText(shot.scriptText, listOf(savedAssetForReuse), maxResults = 1).isNotEmpty() -> {
                    shot.copy(
                        assignedMediaUri = mediaUri,
                        assignedAssetId = savedAssetForReuse.id,
                        assignedAssetName = savedAssetForReuse.name,
                        assignedIsVideo = false,
                        assignedIsGif = isGif,
                        assignedRole = role,
                        isAutoMatchedFromVault = true
                    )
                }
                else -> shot
            }
        }
    }

    fun buildAutoEditedVideoFromFootageShots(
        includeTextMotionFx: Boolean = true,
        onDone: (Int) -> Unit = {}
    ) {
        val shots = _scriptFootageShots.value
        if (shots.isEmpty()) {
            onDone(0)
            return
        }
        pause()
        viewModelScope.launch {
            val motionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.POP_PUNCH
            )
            val transitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT,
                NewsTransition.WIPE_BAR,
                NewsTransition.FLASH_WHITE
            )

            val builtClips = ArrayList<MediaClip>(shots.size)
            val builtStickers = ArrayList<AnimatedStickerItem>()
            var cursorMs = 0L

            withContext(Dispatchers.Default) {
                shots.forEachIndexed { idx, shot ->
                    val durMs = shot.durationMs.coerceIn(1000L, 15000L)
                    val motion = motionCycle[idx % motionCycle.size]
                    val trans = transitionCycle[idx % transitionCycle.size]
                    val uri = shot.assignedMediaUri

                    when {
                        !uri.isNullOrBlank() && shot.assignedIsVideo -> {
                            val probe = runCatching { bitmapLoader.probeVideoMetadata(Uri.parse(uri)) }.getOrNull()
                            val srcDur = (probe?.durationMs ?: durMs).coerceAtLeast(durMs)
                            builtClips.add(
                                MediaClip(
                                    uri = uri,
                                    type = ClipType.VIDEO,
                                    title = shot.assignedAssetName ?: "Video #${idx + 1}",
                                    durationMs = durMs,
                                    sourceDurationMs = srcDur,
                                    trimStartMs = 0L,
                                    trimEndMs = durMs.coerceAtMost(srcDur),
                                    fitMode = FitMode.AUTO_FIT,
                                    transitionOut = trans
                                )
                            )
                        }
                        !uri.isNullOrBlank() && shot.assignedRole == CustomAssetRole.BACKGROUND_SCENE -> {
                            builtClips.add(
                                MediaClip(
                                    uri = uri,
                                    type = ClipType.PHOTO,
                                    title = shot.assignedAssetName ?: shot.visualNeedTitle.take(24),
                                    durationMs = durMs,
                                    fitMode = FitMode.AUTO_FIT,
                                    motionPreset = motion,
                                    transitionOut = trans
                                )
                            )
                        }
                        !uri.isNullOrBlank() -> {
                            // Logo or Person portrait overlay on clean dark studio backdrop
                            builtClips.add(
                                MediaClip(
                                    uri = "scene://BG_CUSTOM_CLEAN_STAGE/$idx",
                                    type = ClipType.ANIMATED_SCENE,
                                    title = shot.assignedAssetName ?: "শট #${idx + 1}",
                                    durationMs = durMs,
                                    motionPreset = PhotoMotionPreset.STATIC,
                                    transitionOut = trans,
                                    sceneThemeId = "BG_CUSTOM_CLEAN_STAGE"
                                )
                            )
                            val isPerson = shot.assignedRole == CustomAssetRole.PERSON_PORTRAIT
                            builtStickers.add(
                                AnimatedStickerItem(
                                    kind = AnimatedStickerKind.BREAKING_SIREN,
                                    motion = StickerMotion.POP_SPRING,
                                    xNorm = 0.50f,
                                    yNorm = 0.42f,
                                    scale = if (isPerson) 1.55f else 1.45f,
                                    startMs = cursorMs,
                                    endMs = cursorMs + durMs,
                                    label = shot.assignedAssetName ?: shot.visualNeedTitle.take(28),
                                    catalogId = shot.assignedAssetId?.let { "custom_$it" } ?: "shot_custom_$idx",
                                    customImageUri = if (shot.assignedIsGif) null else uri,
                                    customGifUri = if (shot.assignedIsGif) uri else null,
                                    motionCardStyle = if (isPerson) MotionCardStyle.GLASS_PHOTO_CARD else MotionCardStyle.NONE,
                                    calloutBadge = if (isPerson) (shot.assignedAssetName ?: "") else "",
                                    cardSubtext = ""
                                )
                            )
                        }
                        else -> {
                            builtClips.add(
                                MediaClip(
                                    uri = "scene://BG_CUSTOM_CLEAN_STAGE/$idx",
                                    type = ClipType.ANIMATED_SCENE,
                                    title = shot.visualNeedTitle.take(24),
                                    durationMs = durMs,
                                    motionPreset = PhotoMotionPreset.STATIC,
                                    transitionOut = trans,
                                    sceneThemeId = "BG_CUSTOM_CLEAN_STAGE"
                                )
                            )
                        }
                    }

                    // Optional kinetic text motion callout overlay on key beats
                    if (includeTextMotionFx && idx % 2 == 0) {
                        val badgePhrase = OfflineStoryboardEngine.extractCalloutBadge(shot.scriptText, shot.visualNeedTitle)
                        if (badgePhrase.isNotBlank()) {
                            builtStickers.add(
                                AnimatedStickerItem(
                                    kind = AnimatedStickerKind.QUOTE_CALLOUT_BOX,
                                    motion = StickerMotion.POP_SPRING,
                                    xNorm = 0.50f,
                                    yNorm = 0.22f,
                                    scale = 1.0f,
                                    startMs = cursorMs + 160L,
                                    endMs = (cursorMs + durMs - 140L).coerceAtLeast(cursorMs + 700L),
                                    label = badgePhrase,
                                    catalogId = "text_motion_fx_shot_$idx",
                                    motionCardStyle = MotionCardStyle.NONE,
                                    calloutBadge = badgePhrase
                                )
                            )
                        }
                    }

                    cursorMs += durMs
                }
            }

            // Re-time cues strictly to exact built clips
            val finalCues = if (scriptFootageCuesCache.isNotEmpty()) {
                scriptFootageCuesCache
            } else {
                var c = 0L
                shots.map { s ->
                    val d = s.durationMs.coerceIn(1000L, 15000L)
                    SubtitleCue(startMs = c, endMs = c + d, text = s.scriptText).also { c += d }
                }
            }

            val current = _currentProject.value
            val updated = current.copy(
                title = _scriptFootageSourceName.value.substringBeforeLast('.').ifBlank { "ফুটেজ প্ল্যানার ভিডিও" },
                clips = builtClips,
                animatedStickers = builtStickers,
                visualMode = AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
                scriptText = shots.joinToString("\n") { it.scriptText },
                subtitles = current.subtitles.copy(
                    enabled = true,
                    fileName = _scriptFootageSourceName.value.ifBlank { "Script.srt" },
                    cues = finalCues
                )
            )
            updateProject(updated)
            _selectedClipId.value = builtClips.firstOrNull()?.id
            _playheadMs.value = 0L
            onDone(builtClips.size)
        }
    }

    fun onLowMemoryTrim(aggressive: Boolean) {
        bitmapLoader.trimMemory(aggressive)
    }

    override fun onCleared() {
        super.onCleared()
        playbackJob?.cancel()
        recordingTimerJob?.cancel()
        previewAudio.release()
        voiceRecorder.stopRecording()
        frameRenderer.release()
        bitmapLoader.clearCache()
    }
}
