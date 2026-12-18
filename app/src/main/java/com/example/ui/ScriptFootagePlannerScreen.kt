package com.example.ui

import android.graphics.Bitmap
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.engine.BitmapLoader
import com.example.engine.ScriptFootageAnalyzer
import com.example.engine.ScriptFootageShot
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.ui.theme.BreakingAmber
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.EmeraldReady
import com.example.ui.theme.NewsCrimson
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioOutline
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private enum class ShotFilterMode(val bnLabel: String) {
    ALL("সব শট"),
    PENDING("ফুটেজ বাকি"),
    FILLED("রেডি আছে"),
    VAULT_MATCHED("ভল্ট ম্যাচ")
}

@Composable
private fun rememberShotThumb(
    bitmapLoader: BitmapLoader,
    uriStr: String?,
    maxDim: Int = 220
): Bitmap? {
    val bmp by produceState<Bitmap?>(initialValue = null, uriStr, maxDim) {
        if (uriStr.isNullOrBlank()) {
            value = null
            return@produceState
        }
        value = withContext(Dispatchers.IO) {
            bitmapLoader.loadBitmap(uriStr, targetMaxDim = maxDim)
        }
    }
    return bmp
}

/**
 * Dedicated full-screen Script-to-Footage Shot-List & Web Search Studio:
 * 1) Upload SRT / JSON / TXT script or paste text (or analyze current project script)
 * 2) View exact timestamped shot-list showing WHAT visual is needed + ready-to-copy Google search keywords
 * 3) Search & download photos/GIFs right inside the built-in browser, or pick from gallery/reusable Vault
 * 4) Auto-saves downloaded/picked media into the Reusable Vault with keywords so future videos reuse them automatically
 * 5) 1-tap auto-edit into a full Ken Burns animated timeline with exact timestamps & subtitles
 */
@Composable
fun ScriptFootagePlannerScreen(
    shots: List<ScriptFootageShot>,
    sourceName: String,
    customAssets: List<CustomTaggedAsset>,
    isDownloadingWebMedia: Boolean,
    bitmapLoader: BitmapLoader,
    onBack: () -> Unit,
    onImportScriptFile: (Uri) -> Unit,
    onAnalyzeCurrentProject: () -> Unit,
    onAnalyzePastedText: (String) -> Unit,
    onLoadSampleScript: () -> Unit,
    onDownloadWebMediaForShot: (
        shotId: String,
        imageUrl: String,
        refererUrl: String?,
        saveToVault: Boolean,
        role: CustomAssetRole,
        onDone: (Boolean, String) -> Unit
    ) -> Unit,
    onAssignLocalMediaToShot: (
        shotId: String,
        uri: Uri,
        isVideo: Boolean,
        saveToVault: Boolean,
        role: CustomAssetRole,
        onDone: (Boolean) -> Unit
    ) -> Unit,
    onAssignVaultAssetToShot: (shotId: String, asset: CustomTaggedAsset) -> Unit,
    onUpdateShotRole: (shotId: String, role: CustomAssetRole) -> Unit,
    onClearShotMedia: (shotId: String) -> Unit,
    onBuildVideoFromShots: (includeTextMotionFx: Boolean) -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    var filterMode by remember { mutableStateOf(ShotFilterMode.ALL) }
    var activeBrowserShot by remember { mutableStateOf<ScriptFootageShot?>(null) }
    var activeVaultPickerShot by remember { mutableStateOf<ScriptFootageShot?>(null) }
    var pendingLocalPickShotId by remember { mutableStateOf<String?>(null) }
    var showPasteScriptDialog by remember { mutableStateOf(false) }
    var pasteScriptDraft by remember { mutableStateOf("") }
    var includeTextMotionFx by remember { mutableStateOf(true) }

    val scriptFilePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let(onImportScriptFile)
    }

    val localMediaPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        val shotId = pendingLocalPickShotId
        pendingLocalPickShotId = null
        if (uri != null && shotId != null) {
            val mime = (context.contentResolver.getType(uri) ?: "").lowercase()
            val raw = uri.toString().lowercase()
            val isVideo = mime.startsWith("video/") || raw.endsWith(".mp4") || raw.endsWith(".mov") || raw.endsWith(".mkv")
            val targetShot = shots.firstOrNull { it.id == shotId }
            onAssignLocalMediaToShot(
                shotId,
                uri,
                isVideo,
                !isVideo,
                targetShot?.assignedRole ?: CustomAssetRole.BACKGROUND_SCENE
            ) { ok ->
                val msg = if (ok) {
                    if (isVideo) "ভিডিও ক্লিপ শটে যোগ হয়েছে!" else "ফটো/GIF শটে যোগ ও ভল্টে সেভ হয়েছে!"
                } else {
                    "ফাইলটি পড়া যায়নি। ছবি, GIF বা MP4 বাছাই করুন।"
                }
                Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    val filledCount = remember(shots) { shots.count { it.isFilled } }
    val vaultMatchedCount = remember(shots) { shots.count { it.isAutoMatchedFromVault } }
    val visibleShots = remember(shots, filterMode) {
        when (filterMode) {
            ShotFilterMode.ALL -> shots
            ShotFilterMode.PENDING -> shots.filter { !it.isFilled }
            ShotFilterMode.FILLED -> shots.filter { it.isFilled }
            ShotFilterMode.VAULT_MATCHED -> shots.filter { it.isAutoMatchedFromVault }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StudioBlack)
            .windowInsetsPadding(WindowInsets.statusBars)
            .testTag("script_footage_planner_screen"),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            // Top Studio Bar
            Surface(
                color = StudioSurface,
                border = BorderStroke(0.8.dp, StudioOutline.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("footage_planner_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "স্ক্রিপ্ট ফুটেজ প্ল্যানার",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = if (sourceName.isNotBlank()) sourceName else "SRT / JSON / টেক্সট → টাইমস্ট্যাম্প ফুটেজ তালিকা",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (shots.isNotEmpty()) {
                        Surface(
                            color = if (filledCount == shots.size) EmeraldReady.copy(alpha = 0.2f) else BroadcastCyan.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(
                                1.dp,
                                if (filledCount == shots.size) EmeraldReady else BroadcastCyan
                            )
                        ) {
                            Text(
                                text = "$filledCount/${shots.size} রেডি",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (filledCount == shots.size) EmeraldReady else BroadcastCyan,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            // Main Scrollable Content
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Script Input Control Card
                item {
                    Surface(
                        color = StudioSurfaceElevated,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.45f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .background(
                                    Brush.linearGradient(
                                        listOf(
                                            BroadcastCyan.copy(alpha = 0.08f),
                                            StudioSurfaceElevated,
                                            BreakingAmber.copy(alpha = 0.06f)
                                        )
                                    )
                                )
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = "১. স্ক্রিপ্ট দিন → ২. কিওয়ার্ড কপি/সার্চ করে ফটো-GIF যোগ করুন → ৩. অটো অ্যানিমেশন ভিডিও বানান",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextPrimary
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = { scriptFilePicker.launch(arrayOf("*/*")) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = BroadcastCyan,
                                        contentColor = StudioBlack
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("footage_planner_upload_script_button")
                                ) {
                                    Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(5.dp))
                                    Text("SRT / JSON / TXT", fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                                OutlinedButton(
                                    onClick = { showPasteScriptDialog = true },
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.75f)),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("footage_planner_paste_script_button")
                                ) {
                                    Icon(Icons.Default.Description, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(5.dp))
                                    Text("স্ক্রিপ্ট পেস্ট", color = BreakingAmber, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onAnalyzeCurrentProject,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, StudioOutline),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("footage_planner_use_project_button")
                                ) {
                                    Text("বর্তমান প্রজেক্ট", color = TextPrimary, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                                }
                                OutlinedButton(
                                    onClick = onLoadSampleScript,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, EmeraldReady.copy(alpha = 0.65f)),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("footage_planner_demo_script_button")
                                ) {
                                    Text("ডেমো SRT লোড", color = EmeraldReady, style = MaterialTheme.typography.labelMedium, maxLines = 1)
                                }
                            }
                        }
                    }
                }

                // Filter Strip
                if (shots.isNotEmpty()) {
                    item {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(ShotFilterMode.entries) { mode ->
                                val count = when (mode) {
                                    ShotFilterMode.ALL -> shots.size
                                    ShotFilterMode.PENDING -> shots.size - filledCount
                                    ShotFilterMode.FILLED -> filledCount
                                    ShotFilterMode.VAULT_MATCHED -> vaultMatchedCount
                                }
                                FilterChip(
                                    selected = filterMode == mode,
                                    onClick = { filterMode = mode },
                                    label = { Text("${mode.bnLabel} ($count)") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BroadcastCyan,
                                        selectedLabelColor = StudioBlack
                                    )
                                )
                            }
                        }
                    }
                }

                // Empty State
                if (shots.isEmpty()) {
                    item {
                        Surface(
                            color = StudioSurface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, StudioOutline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MovieCreation,
                                    contentDescription = null,
                                    tint = BroadcastCyan,
                                    modifier = Modifier.size(44.dp)
                                )
                                Text(
                                    text = "আপনার SRT, JSON বা টেক্সট স্ক্রিপ্ট দিন",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "অ্যাপ অটো অ্যানালাইসিস করে প্রতিটি টাইমস্ট্যাম্পে কী ছবি বা GIF দরকার এবং গুগলে কী লিখে খুঁজবেন তা লিস্ট আকারে দেখিয়ে দেবে। একবার যোগ করলে ভল্টে সেভ থাকবে এবং পরের ভিডিওতে অটো ব্যবহার হবে।",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                } else {
                    items(visibleShots, key = { it.id }) { shot ->
                        ScriptFootageShotCard(
                            shot = shot,
                            bitmapLoader = bitmapLoader,
                            vaultCount = customAssets.size,
                            onCopyKeyword = { kw ->
                                clipboard.setText(AnnotatedString(kw))
                                Toast.makeText(context, "কপি হয়েছে: $kw", Toast.LENGTH_SHORT).show()
                            },
                            onOpenInAppSearch = { activeBrowserShot = shot },
                            onPickFromGallery = {
                                pendingLocalPickShotId = shot.id
                                localMediaPicker.launch(arrayOf("image/*", "image/gif", "video/*"))
                            },
                            onPickFromVault = { activeVaultPickerShot = shot },
                            onChangeRole = { newRole -> onUpdateShotRole(shot.id, newRole) },
                            onClearMedia = { onClearShotMedia(shot.id) }
                        )
                    }
                }
            }

            // Sticky Bottom CTA Bar
            if (shots.isNotEmpty()) {
                Surface(
                    color = StudioSurface,
                    border = BorderStroke(0.8.dp, StudioOutline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .windowInsetsPadding(WindowInsets.navigationBars)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "ফটো/GIF-এ অটো জুম-প্যান + টেক্সট মোশন FX",
                                style = MaterialTheme.typography.labelMedium,
                                color = TextSecondary,
                                modifier = Modifier.weight(1f)
                            )
                            Switch(
                                checked = includeTextMotionFx,
                                onCheckedChange = { includeTextMotionFx = it },
                                colors = SwitchDefaults.colors(checkedTrackColor = BroadcastCyan, checkedThumbColor = StudioBlack)
                            )
                        }
                        Button(
                            onClick = { onBuildVideoFromShots(includeTextMotionFx) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = NewsCrimson,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(vertical = 13.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("build_video_from_shots_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "অটো অ্যানিমেশন ও মোশন ভিডিও বানান ($filledCount/${shots.size})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }

    // Built-in In-App Web Search & Download Browser
    val browserShot = activeBrowserShot
    if (browserShot != null) {
        InAppMediaSearchBrowserSheet(
            shot = browserShot,
            isDownloading = isDownloadingWebMedia,
            onDismiss = { activeBrowserShot = null },
            onDownloadAndAttach = { imageUrl, refererUrl, saveToVault, role ->
                onDownloadWebMediaForShot(browserShot.id, imageUrl, refererUrl, saveToVault, role) { ok, message ->
                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                    if (ok) {
                        activeBrowserShot = null
                    }
                }
            }
        )
    }

    // Quick Vault Picker Dialog (Reuse previously saved photos/GIFs in 1 tap)
    val vaultShot = activeVaultPickerShot
    if (vaultShot != null) {
        QuickVaultPickerDialog(
            shot = vaultShot,
            customAssets = customAssets,
            bitmapLoader = bitmapLoader,
            onDismiss = { activeVaultPickerShot = null },
            onSelectAsset = { asset ->
                onAssignVaultAssetToShot(vaultShot.id, asset)
                activeVaultPickerShot = null
                Toast.makeText(context, "\"${asset.name}\" শট #${vaultShot.index + 1}-এ যোগ হয়েছে!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    // Paste Script Dialog
    if (showPasteScriptDialog) {
        Dialog(
            onDismissRequest = { showPasteScriptDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                color = StudioSurface,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, StudioOutline),
                modifier = Modifier
                    .fillMaxWidth(0.94f)
                    .heightIn(max = 560.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "স্ক্রিপ্ট / SRT / JSON পেস্ট করুন",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        IconButton(onClick = { showPasteScriptDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = TextPrimary)
                        }
                    }
                    OutlinedTextField(
                        value = pasteScriptDraft,
                        onValueChange = { pasteScriptDraft = it },
                        placeholder = { Text("এখানে বাংলা বা ইংরেজি স্ক্রিপ্ট, SRT অথবা JSON পেস্ট করুন...") },
                        minLines = 6,
                        maxLines = 10,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("footage_planner_paste_input")
                    )
                    Button(
                        onClick = {
                            if (pasteScriptDraft.isNotBlank()) {
                                onAnalyzePastedText(pasteScriptDraft)
                                showPasteScriptDialog = false
                            }
                        },
                        enabled = pasteScriptDraft.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("footage_planner_analyze_pasted_button")
                    ) {
                        Text("শট-লিস্ট ও কিওয়ার্ড তৈরি করুন", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ScriptFootageShotCard(
    shot: ScriptFootageShot,
    bitmapLoader: BitmapLoader,
    vaultCount: Int,
    onCopyKeyword: (String) -> Unit,
    onOpenInAppSearch: () -> Unit,
    onPickFromGallery: () -> Unit,
    onPickFromVault: () -> Unit,
    onChangeRole: (CustomAssetRole) -> Unit,
    onClearMedia: () -> Unit
) {
    val thumb = rememberShotThumb(bitmapLoader, shot.assignedMediaUri, maxDim = 220)
    val borderColor = when {
        shot.isAutoMatchedFromVault -> EmeraldReady.copy(alpha = 0.7f)
        shot.isFilled -> BroadcastCyan.copy(alpha = 0.7f)
        else -> StudioOutline
    }

    Surface(
        color = StudioSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.1.dp, borderColor),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("footage_shot_card_${shot.index}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            // Top Row: Shot Index + Exact Timestamp + Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        color = BroadcastCyan.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = "#${shot.index + 1}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = BroadcastCyan,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        color = StudioSurfaceElevated,
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(Icons.Default.Schedule, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(13.dp))
                            Text(
                                text = "${ScriptFootageAnalyzer.formatTimestamp(shot.startMs)} → ${ScriptFootageAnalyzer.formatTimestamp(shot.endMs)} (${String.format("%.1fs", shot.durationMs / 1000f)})",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextPrimary
                            )
                        }
                    }
                }

                Surface(
                    color = when {
                        shot.isAutoMatchedFromVault -> EmeraldReady.copy(alpha = 0.18f)
                        shot.isFilled -> BroadcastCyan.copy(alpha = 0.18f)
                        else -> BreakingAmber.copy(alpha = 0.16f)
                    },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (shot.isFilled) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = if (shot.isAutoMatchedFromVault) EmeraldReady else BroadcastCyan,
                                modifier = Modifier.size(13.dp)
                            )
                        }
                        Text(
                            text = when {
                                shot.isAutoMatchedFromVault -> "ভল্ট ম্যাচ"
                                shot.isFilled -> "যুক্ত হয়েছে"
                                else -> "ফুটেজ বাকি"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                shot.isAutoMatchedFromVault -> EmeraldReady
                                shot.isFilled -> BroadcastCyan
                                else -> BreakingAmber
                            }
                        )
                    }
                }
            }

            // Script Dialogue Text
            Text(
                text = "“${shot.scriptText}”",
                style = MaterialTheme.typography.bodyMedium,
                color = TextPrimary
            )

            // Visual Need Suggestion Box
            Surface(
                color = Color(0xFF0E1B2B),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(0.8.dp, BroadcastCyan.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "দরকারি ফুটেজ: ${shot.visualNeedTitle}",
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFF7DD3FC),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            color = BreakingAmber.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = shot.recommendedType.bnLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = BreakingAmber,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }

                    // Copyable English Google Search Keyword Row
                    Surface(
                        color = StudioBlack.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 10.dp, end = 4.dp, top = 2.dp, bottom = 2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Google কিওয়ার্ড (EN): ${shot.searchQueryEn}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "বাংলা: ${shot.searchQueryBn}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(
                                onClick = { onCopyKeyword(shot.searchQueryEn) },
                                modifier = Modifier.testTag("copy_shot_keyword_${shot.index}")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCopy,
                                    contentDescription = "Copy search keyword",
                                    tint = BreakingAmber,
                                    modifier = Modifier.size(19.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Assigned Media Preview (if user already added or Vault auto-matched)
            if (shot.isFilled) {
                Surface(
                    color = StudioSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, EmeraldReady.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(62.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(StudioBlack),
                            contentAlignment = Alignment.Center
                        ) {
                            if (thumb != null && !thumb.isRecycled) {
                                Image(
                                    bitmap = thumb.asImageBitmap(),
                                    contentDescription = shot.assignedAssetName ?: shot.visualNeedTitle,
                                    contentScale = if (shot.assignedRole == CustomAssetRole.LOGO_BADGE) ContentScale.Fit else ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else {
                                Icon(Icons.Default.MovieCreation, contentDescription = null, tint = BroadcastCyan)
                            }
                            val mediaTag = when {
                                shot.assignedIsVideo -> "VIDEO"
                                shot.assignedIsGif -> "GIF"
                                else -> "PHOTO"
                            }
                            Surface(
                                color = if (shot.assignedIsGif) BreakingAmber else BroadcastCyan,
                                shape = RoundedCornerShape(4.dp),
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(3.dp)
                            ) {
                                Text(
                                    text = mediaTag,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StudioBlack,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = shot.assignedAssetName ?: "যুক্ত ফুটেজ",
                                style = MaterialTheme.typography.labelLarge,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (!shot.assignedIsVideo) {
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    CustomAssetRole.entries.forEach { role ->
                                        val active = shot.assignedRole == role
                                        Surface(
                                            onClick = { onChangeRole(role) },
                                            color = if (active) BroadcastCyan else StudioBlack,
                                            shape = RoundedCornerShape(6.dp),
                                            modifier = Modifier.minimumInteractiveComponentSize()
                                        ) {
                                            Text(
                                                text = role.bnLabel,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (active) StudioBlack else TextSecondary,
                                                fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        IconButton(onClick = onClearMedia) {
                            Icon(Icons.Default.Close, contentDescription = "Remove shot media", tint = NewsCrimson)
                        }
                    }
                }
            }

            // Action Buttons: Search & Download In-App | Pick from Gallery | Reuse from Vault
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Button(
                    onClick = onOpenInAppSearch,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BroadcastCyan,
                        contentColor = StudioBlack
                    ),
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1.25f)
                        .minimumInteractiveComponentSize()
                        .testTag("search_shot_web_${shot.index}")
                ) {
                    Icon(Icons.Default.Public, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(5.dp))
                    Text("অ্যাপেই খুঁজুন", fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }

                OutlinedButton(
                    onClick = onPickFromGallery,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.7f)),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("pick_shot_gallery_${shot.index}")
                ) {
                    Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("গ্যালারি", color = BreakingAmber, maxLines = 1)
                }

                OutlinedButton(
                    onClick = onPickFromVault,
                    enabled = vaultCount > 0,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, EmeraldReady.copy(alpha = 0.65f)),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(0.95f)
                        .minimumInteractiveComponentSize()
                        .testTag("pick_shot_vault_${shot.index}")
                ) {
                    Icon(Icons.Default.Badge, contentDescription = null, tint = EmeraldReady, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("ভল্ট ($vaultCount)", color = EmeraldReady, maxLines = 1)
                }
            }
        }
    }
}

@Composable
private fun QuickVaultPickerDialog(
    shot: ScriptFootageShot,
    customAssets: List<CustomTaggedAsset>,
    bitmapLoader: BitmapLoader,
    onDismiss: () -> Unit,
    onSelectAsset: (CustomTaggedAsset) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(customAssets, query) {
        val q = query.trim()
        if (q.isEmpty()) customAssets else customAssets.filter { asset ->
            asset.name.contains(q, ignoreCase = true) ||
                asset.tags.any { it.contains(q, ignoreCase = true) }
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = StudioSurface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, StudioOutline),
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .heightIn(max = 580.dp)
        ) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "সেভ করা ভল্ট থেকে বাছুন",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = "শট #${shot.index + 1}: ${shot.visualNeedTitle}",
                            style = MaterialTheme.typography.labelSmall,
                            color = BroadcastCyan,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextPrimary)
                    }
                }

                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("ভল্টে খুঁজুন...") },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                if (filtered.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("ভল্টে কোনো মিডিয়া পাওয়া যায়নি", color = TextSecondary)
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        items(filtered, key = { it.id }) { asset ->
                            val thumb = rememberShotThumb(bitmapLoader, asset.imageUri, maxDim = 160)
                            Surface(
                                color = StudioSurfaceElevated,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, StudioOutline),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSelectAsset(asset) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(54.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(StudioBlack),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (thumb != null && !thumb.isRecycled) {
                                            Image(
                                                bitmap = thumb.asImageBitmap(),
                                                contentDescription = asset.name,
                                                contentScale = ContentScale.Crop,
                                                modifier = Modifier.fillMaxSize()
                                            )
                                        }
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = asset.name,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = asset.tags.take(4).joinToString(", "),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextSecondary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    TextButton(onClick = { onSelectAsset(asset) }) {
                                        Text("বাছুন", color = BroadcastCyan, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
