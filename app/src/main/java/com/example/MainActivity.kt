package com.example

import android.Manifest
import android.content.ComponentCallbacks2
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.model.AutoVisualMode
import com.example.model.ClipType
import com.example.model.MediaClip
import com.example.model.NewsTemplateCatalog
import com.example.ui.AutoVideoStudioDialog
import com.example.ui.EditorScreen
import com.example.ui.HomeScreen
import com.example.ui.ScriptFootagePlannerScreen
import com.example.ui.StudioSettingsDialog
import com.example.ui.TemplatesScreen
import com.example.ui.VideoTrimCropDialog
import com.example.ui.theme.NewsCutTheme
import com.example.viewmodel.ConfiguredVideoImport
import com.example.viewmodel.NewsEditorViewModel
import com.example.viewmodel.PendingVideoImport
import kotlinx.coroutines.launch
import java.io.File

private const val ROUTE_HOME = "home"
private const val ROUTE_TEMPLATES = "templates"
private const val ROUTE_EDITOR = "editor"
private const val ROUTE_FOOTAGE_PLANNER = "footage_planner"

class MainActivity : ComponentActivity() {
    private var editorViewModel: NewsEditorViewModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val vm = ViewModelProvider(this)[NewsEditorViewModel::class.java]
        editorViewModel = vm
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            NewsCutTheme {
                NewsCutApp(vm = vm)
            }
        }
    }

    @Suppress("DEPRECATION")
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_LOW ||
            level == ComponentCallbacks2.TRIM_MEMORY_UI_HIDDEN
        ) {
            editorViewModel?.onLowMemoryTrim(
                aggressive = level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL ||
                    level >= ComponentCallbacks2.TRIM_MEMORY_BACKGROUND
            )
        }
    }
}

@Composable
fun NewsCutApp(vm: NewsEditorViewModel = viewModel()) {
    val context = LocalContext.current
    val navController = rememberNavController()

    val savedProjects by vm.savedProjects.collectAsStateWithLifecycle()
    val customAssets by vm.customAssets.collectAsStateWithLifecycle()
    val settings by vm.studioSettings.collectAsStateWithLifecycle()
    val currentProject by vm.currentProject.collectAsStateWithLifecycle()
    val selectedClipId by vm.selectedClipId.collectAsStateWithLifecycle()
    val activeTab by vm.activeToolTab.collectAsStateWithLifecycle()
    val isPlaying by vm.isPlaying.collectAsStateWithLifecycle()
    val canUndo by vm.canUndo.collectAsStateWithLifecycle()
    val canRedo by vm.canRedo.collectAsStateWithLifecycle()
    val isRecording by vm.isRecordingVoiceover.collectAsStateWithLifecycle()
    val recordingSec by vm.recordingSeconds.collectAsStateWithLifecycle()
    val isGeneratingScenes by vm.isGeneratingScenes.collectAsStateWithLifecycle()
    val exportState by vm.exportState.collectAsStateWithLifecycle()
    val scriptFootageShots by vm.scriptFootageShots.collectAsStateWithLifecycle()
    val scriptFootageSourceName by vm.scriptFootageSourceName.collectAsStateWithLifecycle()
    val isDownloadingWebMedia by vm.isDownloadingWebMedia.collectAsStateWithLifecycle()
    val coroutineScope = rememberCoroutineScope()

    var pendingVideoQueue by remember { mutableStateOf<List<PendingVideoImport>>(emptyList()) }
    var configuredVideosBuffer by remember { mutableStateOf<List<ConfiguredVideoImport>>(emptyList()) }
    var editingTrimCropClip by remember { mutableStateOf<MediaClip?>(null) }

    var showStudioSettings by remember { mutableStateOf(false) }
    var showAutoVideoStudio by remember { mutableStateOf(false) }
    var autoStudioAudioUri by remember { mutableStateOf<Uri?>(null) }
    var autoStudioAudioName by remember { mutableStateOf("") }
    var autoStudioAudioDurMs by remember { mutableStateOf(0L) }
    var autoStudioBgmUri by remember { mutableStateOf<Uri?>(null) }
    var autoStudioBgmName by remember { mutableStateOf("") }
    var autoStudioTranscriptUri by remember { mutableStateOf<Uri?>(null) }
    var autoStudioTranscriptName by remember { mutableStateOf("") }
    var autoStudioUserMediaUris by remember { mutableStateOf<List<Uri>>(emptyList()) }
    var autoStudioOverlayVideoUri by remember { mutableStateOf<Uri?>(null) }
    var autoStudioOverlayVideoName by remember { mutableStateOf("") }
    var pendingOverlayVideoAsVfx by remember { mutableStateOf(false) }

    val mediaPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia(maxItems = 30)
    ) { uris ->
        if (uris.isNotEmpty()) {
            coroutineScope.launch {
                val (photos, videos) = vm.inspectPickedMediaUris(uris)
                if (photos.isNotEmpty()) {
                    vm.addVisualMediaUris(photos)
                }
                if (navController.currentDestination?.route != ROUTE_EDITOR) {
                    navController.navigate(ROUTE_EDITOR)
                }
                if (videos.isNotEmpty()) {
                    vm.pause()
                    configuredVideosBuffer = emptyList()
                    pendingVideoQueue = videos
                }
            }
        }
    }

    val voiceoverPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { vm.setVoiceoverUri(it) }
    }

    val bgmPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { vm.setBgmUri(it) }
    }

    val logoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { vm.setCustomLogoUri(it) }
    }

    val srtPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            vm.importSrtUri(it) { count ->
                val msg = if (count > 0) {
                    "$count timed SRT/JSON cues imported & footage synced!"
                } else {
                    "Could not read .srt or .json timestamps. Please pick a valid UTF-8 .srt or .json file."
                }
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val gifStickerPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { vm.addCustomGifSticker(it) }
    }

    val scriptTxtPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            vm.importScriptTextUri(it) { count ->
                val msg = if (count > 0) {
                    "স্ক্রিপ্ট থেকে $count টি SRT ক্যাপশন ও দৃশ্য তৈরি হয়েছে!"
                } else {
                    "Could not read script text. Pick a UTF-8 .txt / .srt / .json file."
                }
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val srtExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/x-subrip")
    ) { uri ->
        uri?.let {
            vm.exportSrtToUri(it) { ok ->
                val msg = if (ok) "SRT সাবটাইটেল ফাইল সেভ হয়েছে!" else "Failed to export .srt (add script or cues first)"
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val storyboardExportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        uri?.let {
            vm.exportStoryboardJsonToUri(it) { ok ->
                val msg = if (ok) "storyboard.json সেভ হয়েছে!" else "storyboard.json এক্সপোর্ট ব্যর্থ হয়েছে"
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val storyboardImportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            vm.importStoryboardJsonFromUri(it) { ok ->
                val msg = if (ok) "storyboard.json ইমপোর্ট সম্পন্ন!" else "সঠিক storyboard.json ফাইল নির্বাচন করুন"
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val quickDefaultLogoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            vm.setAndSaveDefaultLogoUri(it) {
                Toast.makeText(context, "Default Channel Logo saved permanently!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val autoStudioAudioPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { picked ->
            autoStudioAudioUri = picked
            coroutineScope.launch {
                val (name, dur) = vm.probeAudioSummary(picked)
                autoStudioAudioName = name
                autoStudioAudioDurMs = dur
            }
        }
    }

    val autoStudioBgmPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { picked ->
            autoStudioBgmUri = picked
            coroutineScope.launch {
                val (name, _) = vm.probeAudioSummary(picked)
                autoStudioBgmName = name
            }
        }
    }

    val autoStudioTranscriptPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { picked ->
            autoStudioTranscriptUri = picked
            coroutineScope.launch {
                autoStudioTranscriptName = vm.readTranscriptDisplayName(picked)
            }
        }
    }

    val autoStudioUserMediaPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia(maxItems = 30)
    ) { uris ->
        if (uris.isNotEmpty()) {
            autoStudioUserMediaUris = uris
        }
    }

    val autoStudioOverlayVideoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { picked ->
            autoStudioOverlayVideoUri = picked
            coroutineScope.launch {
                autoStudioOverlayVideoName = vm.probeOverlayVideoSummary(picked)
            }
        }
    }

    val editorOverlayVideoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let { picked ->
            vm.addOverlayVideoUri(picked, asFullScreenVfx = pendingOverlayVideoAsVfx)
            Toast.makeText(context, "ওভারলে ভিডিও যোগ হয়েছে!", Toast.LENGTH_SHORT).show()
        }
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            vm.startVoiceoverRecording()
        } else {
            Toast.makeText(
                context,
                "Microphone permission needed to record voiceover. You can still upload audio files.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    fun launchMediaPicker() {
        mediaPickerLauncher.launch(
            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageAndVideo)
        )
    }

    fun resolveVideoUri(galleryUri: Uri?, cacheFile: File): Uri {
        return galleryUri ?: FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            cacheFile
        )
    }

    fun playExportedVideo(galleryUri: Uri?, cacheFile: File) {
        val uri = resolveVideoUri(galleryUri, cacheFile)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "video/mp4")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        runCatching {
            context.startActivity(intent)
        }.onFailure {
            Toast.makeText(context, "Saved in Gallery: Movies/NewsCut", Toast.LENGTH_SHORT).show()
        }
    }

    fun shareExportedVideo(galleryUri: Uri?, cacheFile: File) {
        val shareUri = resolveVideoUri(galleryUri, cacheFile)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "video/mp4"
            putExtra(Intent.EXTRA_STREAM, shareUri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share News Video"))
    }

    NavHost(
        navController = navController,
        startDestination = ROUTE_HOME
    ) {
        composable(ROUTE_HOME) {
            HomeScreen(
                projects = savedProjects,
                settings = settings,
                onCreateNewFromMedia = {
                    vm.startNewProjectFromTemplate(NewsTemplateCatalog.templates.first(), includeSampleMedia = false)
                    navController.navigate(ROUTE_EDITOR)
                    launchMediaPicker()
                },
                onQuickSampleProject = {
                    vm.createQuickSampleNewsProject()
                    navController.navigate(ROUTE_EDITOR)
                },
                onAutoDocumentaryProject = {
                    vm.startNewProjectFromTemplate(NewsTemplateCatalog.getById("breaking_24"), includeSampleMedia = false)
                    navController.navigate(ROUTE_EDITOR)
                    vm.generateAutoDocumentaryReelAsync(replaceClips = true) { count ->
                        Toast.makeText(context, "$count documentary visuals generated offline!", Toast.LENGTH_SHORT).show()
                    }
                },
                onEli5ExplainerProject = {
                    navController.navigate(ROUTE_EDITOR)
                    vm.createEli5ExplainerProjectAsync { count ->
                        Toast.makeText(context, "ELI5 2D স্টুডিও প্রস্তুত ($count অ্যানিমেশন)!", Toast.LENGTH_SHORT).show()
                    }
                },
                onFactDocCinemaProject = {
                    navController.navigate(ROUTE_EDITOR)
                    vm.createFactDocCinemaProjectAsync { count ->
                        Toast.makeText(context, "ফ্যাক্ট সিনেমা স্টুডিও প্রস্তুত ($count দৃশ্য • স্টিকার ছাড়া)!", Toast.LENGTH_SHORT).show()
                    }
                },
                onCustomElementsOnlyProject = {
                    navController.navigate(ROUTE_EDITOR)
                    vm.createCustomElementsOnlyProjectAsync { count ->
                        Toast.makeText(context, "নিজস্ব এলিমেন্ট স্টুডিও প্রস্তুত ($count দৃশ্য • শুধু আপনার এলিমেন্ট)!", Toast.LENGTH_SHORT).show()
                    }
                },
                onOpenFootagePlanner = {
                    if (scriptFootageShots.isEmpty()) {
                        vm.analyzeCurrentProjectForFootageShots()
                    }
                    navController.navigate(ROUTE_FOOTAGE_PLANNER)
                },
                onOpenTemplateGallery = {
                    navController.navigate(ROUTE_TEMPLATES)
                },
                onSelectTemplate = { template ->
                    vm.startNewProjectFromTemplate(template, includeSampleMedia = true)
                    navController.navigate(ROUTE_EDITOR)
                },
                onOpenProject = { project ->
                    vm.openProject(project)
                    navController.navigate(ROUTE_EDITOR)
                },
                onDeleteProject = { id ->
                    vm.deleteProject(id)
                },
                onOpenAutoVideoStudio = {
                    showAutoVideoStudio = true
                },
                onPickDefaultLogo = {
                    quickDefaultLogoPicker.launch(arrayOf("image/*"))
                },
                onOpenSettings = {
                    showStudioSettings = true
                }
            )
        }

        composable(ROUTE_TEMPLATES) {
            TemplatesScreen(
                onBack = { navController.popBackStack() },
                onSelectTemplate = { template ->
                    vm.startNewProjectFromTemplate(template, includeSampleMedia = true)
                    navController.navigate(ROUTE_EDITOR) {
                        popUpTo(ROUTE_HOME)
                    }
                }
            )
        }

        composable(ROUTE_EDITOR) {
            LaunchedEffect(Unit) {
                vm.warmUpCatalogInBackground()
            }
            EditorScreen(
                project = currentProject,
                selectedClipId = selectedClipId,
                activeTab = activeTab,
                isPlaying = isPlaying,
                playheadFlow = vm.playheadMs,
                canUndo = canUndo,
                canRedo = canRedo,
                isRecordingVoiceover = isRecording,
                recordingSeconds = recordingSec,
                isGeneratingScenes = isGeneratingScenes,
                exportState = exportState,
                studioSettings = settings,
                customAssets = customAssets,
                bitmapLoader = vm.bitmapLoader,
                frameRenderer = vm.frameRenderer,
                onBack = {
                    vm.pause()
                    navController.popBackStack()
                },
                onUndo = vm::undo,
                onRedo = vm::redo,
                onSelectTab = vm::setActiveToolTab,
                onSelectClip = vm::selectClip,
                onTogglePlayPause = vm::togglePlayPause,
                onSeekTo = vm::seekTo,
                onPickMedia = { launchMediaPicker() },
                onAddSampleMedia = vm::addSamplePhotosToCurrentProject,
                onAutoDocumentaryReel = {
                    vm.generateAutoDocumentaryReelAsync(replaceClips = true) { count ->
                        Toast.makeText(context, "$count documentary animated visuals ready!", Toast.LENGTH_SHORT).show()
                    }
                },
                onAutoAnimateAll = vm::autoAnimateAllClips,
                onMoveClip = vm::moveClip,
                onUpdateClip = vm::updateClip,
                onQuickSceneOverride = { clipId, override ->
                    val ok = vm.applyQuickSceneOverride(clipId, override)
                    if (ok) {
                        Toast.makeText(context, "ক্লিপটি '${override.bnLabel}' দৃশ্যে পরিবর্তন হয়েছে!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "নিজস্ব ছবি নির্বাচন করুন — গ্যালারি খোলা হচ্ছে", Toast.LENGTH_SHORT).show()
                        launchMediaPicker()
                    }
                },
                onAutoPackSceneSlots = {
                    val count = vm.applyAutoPackSceneSlots()
                    val msg = if (count > 0) "$count টি বিটে ৩-লেয়ার প্যাক স্লট সেট হয়েছে!" else "আগে স্ক্রিপ্ট বা SRT যুক্ত করুন"
                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                },
                onUpdateCameraPreset = vm::updateClipCameraPreset,
                onCycleSceneSlot = vm::cycleClipSceneSlot,
                onExportStoryboardJson = {
                    storyboardExportLauncher.launch("storyboard.json")
                },
                onImportStoryboardJson = {
                    storyboardImportLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
                },
                onOpenTrimCropForClip = { clip ->
                    vm.pause()
                    editingTrimCropClip = clip
                },
                onApplyFitModeAll = vm::applyFitModeToAll,
                onSplitClip = vm::splitClipAtPlayhead,
                onDuplicateClip = vm::duplicateClip,
                onDeleteClip = vm::removeClip,
                onUploadOverlayVideo = { asVfx ->
                    pendingOverlayVideoAsVfx = asVfx
                    editorOverlayVideoPicker.launch(arrayOf("video/*"))
                },
                onUpdateOverlayVideo = vm::updateOverlayVideo,
                onRemoveOverlayVideo = vm::removeOverlayVideo,
                onUploadVoiceover = {
                    voiceoverPicker.launch(arrayOf("audio/*"))
                },
                onToggleRecordVoiceover = {
                    if (isRecording) {
                        vm.stopVoiceoverRecording()
                    } else {
                        val hasPerm = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.RECORD_AUDIO
                        ) == PackageManager.PERMISSION_GRANTED
                        if (hasPerm) {
                            vm.startVoiceoverRecording()
                        } else {
                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                },
                onClearVoiceover = vm::clearVoiceover,
                onFitClipsToVoiceover = vm::fitClipDurationsToVoiceover,
                onUpdateScript = vm::updateScriptText,
                onSelectContentStyle = vm::updateContentStyle,
                onSelectVisualMode = { mode ->
                    vm.selectVisualModeAndGenerateAsync(mode) { count ->
                        Toast.makeText(
                            context,
                            "${mode.bnLabel} মোডে ${count}টি দৃশ্য তৈরি হয়েছে",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                onSendScriptToTicker = vm::sendScriptToTickerAndHeadline,
                onUploadBgm = {
                    bgmPicker.launch(arrayOf("audio/*"))
                },
                onSelectBgmPreset = vm::selectBgmPreset,
                onUpdateAudioOptions = vm::updateAudioOptions,
                onSaveBgmAsDefault = vm::saveBgmAsDefault,
                onToggleDefaultBgmEnabled = vm::toggleDefaultBgmEnabled,
                onClearDefaultBgm = vm::clearDefaultBgm,
                onUpdateNewsText = { headline, subHeadline, ticker, sourceCredit, badgeLabel, showLiveBadge, showLowerThird, showTicker, style ->
                    vm.updateNewsText(
                        headline = headline,
                        subHeadline = subHeadline,
                        ticker = ticker,
                        sourceCredit = sourceCredit,
                        liveBadgeLabel = badgeLabel,
                        showLiveBadge = showLiveBadge,
                        showLowerThird = showLowerThird,
                        showTicker = showTicker,
                        lowerThirdStyle = style
                    )
                },
                onAddOverlay = { text, style, grad, blend ->
                    vm.addTextOverlay(text, style, gradient = grad, blendMode = blend)
                },
                onRemoveOverlay = vm::removeTextOverlay,
                onToggleProgressBar = vm::toggleProgressBar,
                onUploadSrt = {
                    srtPicker.launch(arrayOf("*/*"))
                },
                onLoadSampleSrt = vm::loadSampleBengaliSrt,
                onLoadSampleJson = vm::loadSampleJsonTranscript,
                onClearSubtitles = vm::clearSubtitles,
                onSelectSubtitlePreset = vm::applySubtitlePreset,
                onUpdateSubtitleConfig = vm::updateSubtitleConfig,
                onImportScriptTxt = {
                    scriptTxtPicker.launch(arrayOf("text/*", "*/*"))
                },
                onGenerateSrtFromScript = {
                    vm.generateSrtFromCurrentScript { count ->
                        val msg = if (count > 0) {
                            "স্ক্রিপ্ট থেকে $count টি SRT টাইমিং তৈরি হয়েছে!"
                        } else {
                            "আগে Script/Teleprompter এ টেক্সট লিখুন"
                        }
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    }
                },
                onExportSrt = {
                    val safeTitle = currentProject.title.replace(Regex("""[^\w\-]+"""), "_").take(24).ifBlank { "subtitles" }
                    srtExportLauncher.launch("${safeTitle}.srt")
                },
                onAddSticker = vm::addAnimatedSticker,
                onAddMorphSticker = {
                    val item = vm.addMorphShapeSticker()
                    Toast.makeText(context, "Vector Morph Shape added", Toast.LENGTH_SHORT).show()
                },
                onAddPenMotionSticker = {
                    val item = vm.addPenPathMotionSticker()
                    Toast.makeText(context, "Pen Curve Path layer added", Toast.LENGTH_SHORT).show()
                },
                onUpdateProjectBackdropBlur = vm::updateProjectBackdropBlur,
                onAddCatalogSticker = vm::addCatalogSticker,
                onToggleFavoriteCatalogItem = vm::toggleFavoriteCatalogItem,
                onSaveCustomAsset = vm::saveCustomTaggedAsset,
                onToggleCustomAssetEnabled = vm::toggleCustomAssetEnabled,
                onDeleteCustomAsset = vm::deleteCustomTaggedAsset,
                onInsertCustomAsset = { asset ->
                    vm.insertCustomAssetAtPlayhead(asset)
                    Toast.makeText(context, "\"${asset.name}\" টাইমলাইনে যোগ হয়েছে", Toast.LENGTH_SHORT).show()
                },
                onImportCustomGifSticker = {
                    gifStickerPicker.launch(arrayOf("image/gif", "image/*"))
                },
                onAutoGenerateScenes = {
                    vm.generateAutoStoryboardAsync(replaceClips = true, useSampleIfEmpty = true) { count ->
                        Toast.makeText(context, "$count animated scenes & stickers generated offline!", Toast.LENGTH_SHORT).show()
                    }
                },
                onAutoMatchStickersOnly = {
                    vm.generateAutoStoryboardAsync(replaceClips = false, useSampleIfEmpty = true) { count ->
                        Toast.makeText(context, "$count keyword-matched stickers added!", Toast.LENGTH_SHORT).show()
                    }
                },
                onUpdateSticker = vm::updateAnimatedSticker,
                onApplyStickerScaleToMatching = { id ->
                    val updated = vm.applyStickerScaleToMatching(id)
                    Toast.makeText(context, "$updated টি জায়গায় একই সাইজ ও অবস্থান সেট হয়েছে!", Toast.LENGTH_SHORT).show()
                },
                onDuplicateSticker = vm::duplicateAnimatedSticker,
                onShuffleCardStyles = vm::shuffleAllStickerCardStyles,
                onRemoveSticker = vm::removeAnimatedSticker,
                onClearAllStickers = vm::clearAllAnimatedStickers,
                onApplyTemplate = vm::applyTemplateToCurrentProject,
                onChangeAspectRatio = vm::updateAspectRatio,
                onSaveDefaultAspectRatio = { ratio ->
                    vm.saveAspectRatioAsDefault(ratio)
                    Toast.makeText(context, "${ratio.label} saved as default ratio", Toast.LENGTH_SHORT).show()
                },
                onToggleLogo = { enabled -> vm.updateLogoConfig { it.copy(enabled = enabled) } },
                onPickCustomLogoOrGif = {
                    logoPicker.launch(arrayOf("image/*"))
                },
                onResetDefaultLogo = {
                    vm.updateLogoConfig { it.copy(enabled = true, customUri = null) }
                },
                onSetChannelTag = { tag ->
                    vm.updateLogoConfig(recordUndo = false) { it.copy(channelTag = tag) }
                },
                onSetLogoPosition = { pos -> vm.updateLogoConfig { it.copy(position = pos) } },
                onSetLogoSize = { size -> vm.updateLogoConfig(recordUndo = false) { it.copy(sizePercent = size) } },
                onSetLogoOpacity = { op -> vm.updateLogoConfig(recordUndo = false) { it.copy(opacity = op) } },
                onToggleLogoPulse = { pulse -> vm.updateLogoConfig { it.copy(animatedPulse = pulse) } },
                onSaveLogoAsDefault = vm::saveLogoAsDefault,
                onClearDefaultLogo = vm::clearDefaultLogo,
                onApplyFilterToAll = vm::applyFilterToAll,
                onOpenExportDialog = { vm.pause() },
                onStartExport = vm::startExport,
                onCancelExport = vm::cancelExport,
                onDismissExport = vm::dismissExportDialog,
                onPlayVideo = ::playExportedVideo,
                onShareVideo = ::shareExportedVideo,
                onOpenSettings = { showStudioSettings = true },
                onUpdateGlobalNewsOverlaySettings = { master, headline, breaking, ticker, style, applyAll ->
                    vm.updateGlobalNewsOverlaySettings(
                        masterEnabled = master,
                        headlineBoxEnabled = headline,
                        breakingBoxEnabled = breaking,
                        tickerEnabled = ticker,
                        lowerThirdStyle = style,
                        applyStyleToAll = applyAll
                    )
                },
                onToggleTextMotionFx = {
                    vm.toggleOrGenerateTextMotionGraphicsAsync { enabled, count ->
                        val msg = if (enabled) {
                            "টেক্সট মোশন গ্রাফিক্স চালু (${count}টি কাইনেটিক টেক্সট)!"
                        } else {
                            "টেক্সট মোশন গ্রাফিক্স বন্ধ করা হয়েছে"
                        }
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    }
                },
                onToggleAutoMatchCustomAssets = { enabled ->
                    vm.setAutoMatchCustomAssetsOnFootage(enabled)
                    val msg = if (enabled) {
                        "ফুটেজে ট্যাগ-মিল নিজস্ব এলিমেন্ট অটো বসানো চালু হয়েছে"
                    } else {
                        "ফুটেজে নিজস্ব এলিমেন্ট অটো বসানো বন্ধ করা হয়েছে"
                    }
                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                },
                onAddCatalogAsScene = { entry ->
                    vm.addCatalogSceneClip(entry)
                    Toast.makeText(context, "\"${entry.bnTitle}\" নতুন সিন হিসেবে টাইমলাইনে যুক্ত হয়েছে", Toast.LENGTH_SHORT).show()
                },
                onApplyAutoEditMode = { mode ->
                    vm.applyAutoEditMode(mode)
                    Toast.makeText(context, "অটো এডিট: ${mode.bnTitle} চালু", Toast.LENGTH_SHORT).show()
                },
                onOpenFootagePlanner = {
                    vm.analyzeCurrentProjectForFootageShots()
                    navController.navigate(ROUTE_FOOTAGE_PLANNER)
                }
            )
        }

        composable(ROUTE_FOOTAGE_PLANNER) {
            ScriptFootagePlannerScreen(
                shots = scriptFootageShots,
                sourceName = scriptFootageSourceName,
                customAssets = customAssets,
                isDownloadingWebMedia = isDownloadingWebMedia,
                bitmapLoader = vm.bitmapLoader,
                onBack = { navController.popBackStack() },
                onImportScriptFile = { uri ->
                    vm.importScriptFileForFootageShots(uri) { count ->
                        val msg = if (count > 0) {
                            "$count টি টাইমস্ট্যাম্প ফুটেজ শট তৈরি হয়েছে!"
                        } else {
                            "ফাইলটি পড়া যায়নি। UTF-8 .srt, .json বা .txt ফাইল দিন।"
                        }
                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                    }
                },
                onAnalyzeCurrentProject = {
                    val count = vm.analyzeCurrentProjectForFootageShots()
                    Toast.makeText(context, "বর্তমান প্রজেক্ট থেকে $count টি শট বিশ্লেষণ হয়েছে!", Toast.LENGTH_SHORT).show()
                },
                onAnalyzePastedText = { rawText ->
                    val count = vm.analyzeRawScriptTextForFootageShots(rawText, "পেস্ট করা স্ক্রিপ্ট")
                    Toast.makeText(context, "$count টি টাইমস্ট্যাম্প ফুটেজ শট তৈরি হয়েছে!", Toast.LENGTH_SHORT).show()
                },
                onLoadSampleScript = {
                    val count = vm.loadSampleScriptForFootageShots()
                    Toast.makeText(context, "ডেমো বাংলা নিউজ থেকে $count টি শট লোড হয়েছে!", Toast.LENGTH_SHORT).show()
                },
                onDownloadWebMediaForShot = vm::downloadWebMediaForShot,
                onAssignLocalMediaToShot = vm::assignLocalMediaToShot,
                onAssignVaultAssetToShot = vm::assignVaultAssetToShot,
                onUpdateShotRole = vm::updateFootageShotRole,
                onClearShotMedia = vm::clearFootageShotMedia,
                onBuildVideoFromShots = { includeTextFx ->
                    vm.buildAutoEditedVideoFromFootageShots(includeTextMotionFx = includeTextFx) { count ->
                        if (count > 0) {
                            Toast.makeText(context, "$count টি শট থেকে অটো-মোশন ভিডিও প্রস্তুত!", Toast.LENGTH_SHORT).show()
                            navController.navigate(ROUTE_EDITOR) {
                                launchSingleTop = true
                            }
                        }
                    }
                }
            )
        }
    }

    val activePendingVideo = pendingVideoQueue.firstOrNull()
    if (activePendingVideo != null) {
        val totalQueue = configuredVideosBuffer.size + pendingVideoQueue.size
        val currentIdx = configuredVideosBuffer.size
        VideoTrimCropDialog(
            mediaUri = activePendingVideo.uri.toString(),
            title = activePendingVideo.title,
            isVideo = true,
            sourceDurationMs = activePendingVideo.durationMs,
            sourceWidth = activePendingVideo.width,
            sourceHeight = activePendingVideo.height,
            initialTrimStartMs = 0L,
            initialTrimEndMs = activePendingVideo.durationMs,
            initialCropLeft = 0f,
            initialCropTop = 0f,
            initialCropRight = 1f,
            initialCropBottom = 1f,
            queueIndex = currentIdx,
            queueTotal = totalQueue,
            bitmapLoader = vm.bitmapLoader,
            onConfirm = { trimStart, trimEnd, cLeft, cTop, cRight, cBottom ->
                val configured = ConfiguredVideoImport(
                    uri = activePendingVideo.uri,
                    title = activePendingVideo.title,
                    sourceDurationMs = activePendingVideo.durationMs,
                    trimStartMs = trimStart,
                    trimEndMs = trimEnd,
                    cropLeft = cLeft,
                    cropTop = cTop,
                    cropRight = cRight,
                    cropBottom = cBottom
                )
                val updatedConfigured = configuredVideosBuffer + configured
                val remaining = pendingVideoQueue.drop(1)
                if (remaining.isEmpty()) {
                    vm.addConfiguredVideoClips(updatedConfigured)
                    configuredVideosBuffer = emptyList()
                    pendingVideoQueue = emptyList()
                } else {
                    configuredVideosBuffer = updatedConfigured
                    pendingVideoQueue = remaining
                }
            },
            onSkipAll = {
                val defaults = pendingVideoQueue.map { v ->
                    ConfiguredVideoImport(
                        uri = v.uri,
                        title = v.title,
                        sourceDurationMs = v.durationMs,
                        trimStartMs = 0L,
                        trimEndMs = v.durationMs,
                        cropLeft = 0f,
                        cropTop = 0f,
                        cropRight = 1f,
                        cropBottom = 1f
                    )
                }
                vm.addConfiguredVideoClips(configuredVideosBuffer + defaults)
                configuredVideosBuffer = emptyList()
                pendingVideoQueue = emptyList()
            },
            onCancel = {
                if (configuredVideosBuffer.isNotEmpty()) {
                    vm.addConfiguredVideoClips(configuredVideosBuffer)
                }
                configuredVideosBuffer = emptyList()
                pendingVideoQueue = emptyList()
            }
        )
    } else {
        val editClip = editingTrimCropClip
        if (editClip != null) {
            val isVid = editClip.type == ClipType.VIDEO
            val srcDur = editClip.sourceDurationMs.coerceAtLeast(editClip.durationMs).coerceAtLeast(1500L)
            VideoTrimCropDialog(
                mediaUri = editClip.uri,
                title = editClip.title,
                isVideo = isVid,
                sourceDurationMs = srcDur,
                sourceWidth = 16,
                sourceHeight = 9,
                initialTrimStartMs = editClip.trimStartMs,
                initialTrimEndMs = editClip.trimEndMs.coerceIn(800L, srcDur),
                initialCropLeft = editClip.cropLeft,
                initialCropTop = editClip.cropTop,
                initialCropRight = editClip.cropRight,
                initialCropBottom = editClip.cropBottom,
                bitmapLoader = vm.bitmapLoader,
                onConfirm = { trimStart, trimEnd, cLeft, cTop, cRight, cBottom ->
                    vm.applyClipTrimAndCrop(
                        clipId = editClip.id,
                        trimStartMs = trimStart,
                        trimEndMs = trimEnd,
                        cropLeft = cLeft,
                        cropTop = cTop,
                        cropRight = cRight,
                        cropBottom = cBottom
                    )
                    editingTrimCropClip = null
                },
                onCancel = { editingTrimCropClip = null }
            )
        }
    }

    if (showAutoVideoStudio) {
        AutoVideoStudioDialog(
            settings = settings,
            audioName = autoStudioAudioName,
            audioDurationMs = autoStudioAudioDurMs,
            bgmName = autoStudioBgmName,
            transcriptName = autoStudioTranscriptName,
            userMediaCount = autoStudioUserMediaUris.size,
            overlayVideoName = autoStudioOverlayVideoName,
            onPickAudio = { autoStudioAudioPicker.launch(arrayOf("audio/*")) },
            onClearAudio = {
                autoStudioAudioUri = null
                autoStudioAudioName = ""
                autoStudioAudioDurMs = 0L
            },
            onPickBgm = { autoStudioBgmPicker.launch(arrayOf("audio/*")) },
            onClearBgm = {
                autoStudioBgmUri = null
                autoStudioBgmName = ""
            },
            onPickTranscriptFile = { autoStudioTranscriptPicker.launch(arrayOf("text/*", "*/*")) },
            onClearTranscriptFile = {
                autoStudioTranscriptUri = null
                autoStudioTranscriptName = ""
            },
            onPickUserMedia = {
                autoStudioUserMediaPicker.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageAndVideo)
                )
            },
            onClearUserMedia = { autoStudioUserMediaUris = emptyList() },
            onPickOverlayVideo = { autoStudioOverlayVideoPicker.launch(arrayOf("video/*")) },
            onClearOverlayVideo = {
                autoStudioOverlayVideoUri = null
                autoStudioOverlayVideoName = ""
            },
            onDismiss = { showAutoVideoStudio = false },
            onGenerate = { rawScript, style, visualMode, ratio, includeBgm, autoDucking, sfxOnTransitions, useDefaultLogo, overlayFullVfx ->
                val audioUri = autoStudioAudioUri
                val bgmUri = autoStudioBgmUri
                val transcriptUri = autoStudioTranscriptUri
                val pickedMedia = autoStudioUserMediaUris
                val pickedOverlay = autoStudioOverlayVideoUri
                showAutoVideoStudio = false
                if (navController.currentDestination?.route != ROUTE_EDITOR) {
                    navController.navigate(ROUTE_EDITOR)
                }
                vm.buildAutoVideoProjectAsync(
                    voiceoverUri = audioUri,
                    rawScriptText = rawScript,
                    importedTranscriptUri = transcriptUri,
                    contentStyle = style,
                    visualMode = visualMode,
                    aspectRatio = ratio,
                    includeBgm = includeBgm,
                    customBgmUri = bgmUri,
                    userMediaUris = pickedMedia,
                    overlayVideoUri = pickedOverlay,
                    overlayVideoFullVfx = overlayFullVfx,
                    autoDucking = autoDucking,
                    sfxOnTransitions = sfxOnTransitions,
                    useDefaultLogo = useDefaultLogo
                ) { count ->
                    Toast.makeText(context, "অটো ভিডিও প্রস্তুত ($count টি দৃশ্য + মিউজিক)!", Toast.LENGTH_SHORT).show()
                }
            }
        )
    }

    if (showStudioSettings) {
        StudioSettingsDialog(
            settings = settings,
            onUpdateGlobalNewsOverlay = { master, headline, breaking, ticker, style, applyAll ->
                vm.updateGlobalNewsOverlaySettings(
                    masterEnabled = master,
                    headlineBoxEnabled = headline,
                    breakingBoxEnabled = breaking,
                    tickerEnabled = ticker,
                    lowerThirdStyle = style,
                    applyStyleToAll = applyAll
                )
            },
            onUpdateGlobalNewsTexts = { breakingText, headlineText, tickerText ->
                vm.updateGlobalNewsOverlayTexts(
                    breakingBadgeText = breakingText,
                    headlineText = headlineText,
                    tickerText = tickerText
                )
            },
            onSelectDefaultAspectRatio = { ratio ->
                vm.saveAspectRatioAsDefault(ratio)
                Toast.makeText(context, "Default ratio: ${ratio.label}", Toast.LENGTH_SHORT).show()
            },
            onSelectDefaultResolution = { res ->
                vm.saveDefaultResolution(res)
                Toast.makeText(context, "Default export: ${res.label}", Toast.LENGTH_SHORT).show()
            },
            onPickDefaultLogo = {
                quickDefaultLogoPicker.launch(arrayOf("image/*"))
            },
            onToggleAutoMatchCustomAssets = { enabled ->
                vm.setAutoMatchCustomAssetsOnFootage(enabled)
                val msg = if (enabled) {
                    "ট্যাগ মিললে ফুটেজে নিজস্ব এলিমেন্ট অটো বসবে"
                } else {
                    "ফুটেজে নিজস্ব এলিমেন্ট অটো বসানো বন্ধ করা হয়েছে"
                }
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            },
            onDismiss = { showStudioSettings = false }
        )
    }
}
