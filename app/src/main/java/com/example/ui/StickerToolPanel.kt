package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.LongState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import android.net.Uri
import com.example.data.StudioSettings
import com.example.engine.AnimatedStickerCanvasRenderer
import com.example.engine.BitmapLoader
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AutoContentStyle
import com.example.model.AutoSfxKind
import com.example.model.AutoVisualMode
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.MotionCardStyle
import com.example.model.NewsProject
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LayerBlurMode
import com.example.model.PathAnchorPoint
import com.example.model.StickerBadgeStyle
import com.example.model.StickerCatalogEntry
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import com.example.model.StickerMotion
import com.example.model.VectorMorphShape
import com.example.model.VectorPathPreset
import com.example.ui.theme.BreakingAmber
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.NewsCrimson
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioOutline
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun StickerToolPanel(
    project: NewsProject,
    studioSettings: StudioSettings,
    customAssets: List<CustomTaggedAsset>,
    bitmapLoader: BitmapLoader,
    onSaveCustomAsset: (
        existingId: String?,
        pickedSourceUri: Uri?,
        existingImageUri: String?,
        name: String,
        subtitle: String,
        role: CustomAssetRole,
        rawTags: String,
        motion: StickerMotion,
        enabled: Boolean,
        defaultScale: Float,
        onResult: (Boolean) -> Unit
    ) -> Unit,
    onToggleCustomAssetEnabled: (CustomTaggedAsset) -> Unit,
    onDeleteCustomAsset: (CustomTaggedAsset) -> Unit,
    onInsertCustomAsset: (CustomTaggedAsset) -> Unit,
    onToggleAutoMatchCustom: (Boolean) -> Unit = {},
    onAddSticker: (AnimatedStickerKind) -> Unit,
    onAddMorphSticker: () -> Unit = {},
    onAddPenMotionSticker: () -> Unit = {},
    onAddCatalogSticker: (StickerCatalogEntry) -> Unit,
    onAddCatalogAsScene: (StickerCatalogEntry) -> Unit = {},
    onToggleFavorite: (String) -> Unit,
    onImportCustomGifSticker: () -> Unit,
    onSelectContentStyle: (AutoContentStyle) -> Unit,
    onSelectVisualMode: (AutoVisualMode) -> Unit = {},
    onAutoGenerateScenes: () -> Unit,
    onAutoDocumentaryReel: () -> Unit,
    onAutoMatchStickersOnly: () -> Unit,
    onToggleTextMotionFx: () -> Unit = {},
    onUpdateSticker: (String, Boolean, (AnimatedStickerItem) -> AnimatedStickerItem) -> Unit,
    onApplyStickerScaleToMatching: (String) -> Unit = {},
    onDuplicateSticker: (String) -> Unit,
    onShuffleCardStyles: () -> Unit,
    onRemoveSticker: (String) -> Unit,
    onClearAllStickers: () -> Unit,
    onSeekTo: (Long) -> Unit
) {
    val hasRealFootage = project.clips.any {
        it.type == com.example.model.ClipType.PHOTO || it.type == com.example.model.ClipType.VIDEO
    }
    var selectedCategory by remember { mutableStateOf(StickerCategory.ALL) }
    var docLetterFilter by remember { mutableStateOf("ALL") }
    var showFavoritesOnly by remember { mutableStateOf(false) }
    var insertAsNewScene by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var showVaultManager by remember { mutableStateOf(false) }
    var showAssetEditor by remember { mutableStateOf(false) }
    var editingAsset by remember { mutableStateOf<CustomTaggedAsset?>(null) }
    var selectedStickerId by remember(project.animatedStickers.size) {
        mutableStateOf(project.animatedStickers.lastOrNull()?.id)
    }
    val listState = rememberLazyListState()

    // Draw-phase-only ~14fps preview clock State (read inside Canvas only -> zero Compose recomposition!)
    val previewClockState = remember { mutableLongStateOf(0L) }
    LaunchedEffect(listState) {
        val start = System.currentTimeMillis()
        while (isActive) {
            if (!listState.isScrollInProgress) {
                previewClockState.longValue = System.currentTimeMillis() - start
            }
            delay(72L)
        }
    }

    val allCatalog by produceState<List<StickerCatalogEntry>>(initialValue = emptyList()) {
        value = withContext(Dispatchers.Default) { StickerCatalogRegistry.allEntries }
    }
    val recentEntries by produceState<List<StickerCatalogEntry>>(
        initialValue = emptyList(),
        studioSettings.recentCatalogIds
    ) {
        value = withContext(Dispatchers.Default) {
            studioSettings.recentCatalogIds.mapNotNull { StickerCatalogRegistry.findById(it) }
        }
    }
    val favFilterKey = if (showFavoritesOnly) studioSettings.favoriteCatalogIds else emptySet<String>()
    val filteredEntries by produceState<List<StickerCatalogEntry>>(
        initialValue = emptyList(),
        selectedCategory,
        docLetterFilter,
        showFavoritesOnly,
        favFilterKey,
        searchQuery
    ) {
        val trimmed = searchQuery.trim()
        if (trimmed.isNotEmpty()) delay(65L)
        value = withContext(Dispatchers.Default) {
            val rawCategoryList = StickerCatalogRegistry.entriesForCategory(selectedCategory)
            val baseList = if (selectedCategory == StickerCategory.DOC_A_TO_Z && docLetterFilter != "ALL") {
                val prefix = "$docLetterFilter • "
                rawCategoryList.filter { it.title.startsWith(prefix) }
            } else {
                rawCategoryList
            }
            if (trimmed.isEmpty() && !showFavoritesOnly) {
                baseList
            } else {
                val tokens = if (trimmed.isEmpty()) {
                    emptyList()
                } else {
                    trimmed.split(Regex("""\s+""")).filter { it.isNotEmpty() }
                }
                StickerCatalogRegistry.searchEntries(
                    baseList = baseList,
                    tokens = tokens,
                    favoriteIds = favFilterKey,
                    favoritesOnly = showFavoritesOnly
                )
            }
        }
    }
    val rowCount = (filteredEntries.size + 1) / 2

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // 1. Offline Auto-Storyboard & Documentary Explainer Hero Card
        item(key = "hero_storyboard") {
            Surface(
                color = StudioSurfaceElevated,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = BroadcastCyan,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        val totalVirtual = StickerCatalogRegistry.virtualTotalResourceCount
                        val storyVirtual = StickerCatalogRegistry.storybookVirtualResourceCount
                        val catalogBadgeCount = if (allCatalog.isNotEmpty()) {
                            "${totalVirtual / 1000}K+ (গল্প ${storyVirtual / 1000}K+)"
                        } else {
                            "1,400K+"
                        }
                        Text(
                            "Offline Auto Visuals ($catalogBadgeCount)",
                            style = MaterialTheme.typography.titleSmall,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = "সংবাদে ফুটেজ না থাকলে অটোমেটিক ঘটনার কি-ফ্রেম অ্যানিমেশন (সংঘর্ষ, আগুন, তদন্ত, বিক্ষোভ) ও সঠিক টেক্সট মোশন কাট তৈরি হবে — অপ্রাসঙ্গিক র‍্যান্ডম স্টিকার বসবে না।",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(AutoContentStyle.entries) { style ->
                            FilterChip(
                                selected = project.contentStyle == style,
                                onClick = { onSelectContentStyle(style) },
                                label = { Text("${style.bnLabel} (${style.label})", maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BroadcastCyan,
                                    selectedLabelColor = StudioBlack
                                ),
                                modifier = Modifier.testTag("sticker_style_${style.name.lowercase()}")
                            )
                        }
                    }
                    VisualModeSwitcherSection(
                        selectedMode = project.visualMode,
                        onSelectMode = onSelectVisualMode
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onAutoDocumentaryReel,
                            colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("auto_doc_reel_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Doc Reel", maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = onAutoGenerateScenes,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.7f)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("auto_generate_scenes_button")
                        ) {
                            Icon(Icons.Default.MovieCreation, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Auto Scenes", color = BreakingAmber, maxLines = 1)
                        }
                    }
                    if (hasRealFootage) {
                        Surface(
                            color = StudioBlack,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.55f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "আপনার ফটো/ভিডিও ফুটেজ আপলোড থাকায় অটো মোশন ওভারলে বন্ধ আছে। স্থির ফটোতে অটো জুম-ইন/জুম-আউট নিউজ এডিট চলছে — চাইলে নিচের বাটন থেকে টেক্সট মোশন গ্রাফিক্স চালু করতে পারেন বা নিচ থেকে ম্যানুয়াল মোশন গ্রাফিক্স যোগ করতে পারেন।",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BreakingAmber
                                )
                                val stickerTextFxOn = project.textMotionOnFootageEnabled
                                OutlinedButton(
                                    onClick = onToggleTextMotionFx,
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (stickerTextFxOn) BreakingAmber else BroadcastCyan.copy(alpha = 0.65f)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .minimumInteractiveComponentSize()
                                        .testTag("sticker_text_motion_fx_button")
                                ) {
                                    Icon(
                                        Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = if (stickerTextFxOn) BreakingAmber else BroadcastCyan,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(
                                        text = if (stickerTextFxOn) {
                                            "টেক্সট মোশন গ্রাফিক্স: চালু (${project.textOverlays.size}টি) • বন্ধ করুন"
                                        } else {
                                            "টেক্সট মোশন গ্রাফিক্স (Text Motion FX) — চালু করুন"
                                        },
                                        color = if (stickerTextFxOn) BreakingAmber else BroadcastCyan,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    } else {
                        OutlinedButton(
                            onClick = onAutoMatchStickersOnly,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.6f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .testTag("auto_match_stickers_button")
                        ) {
                            Text("Auto Motion Match (Keep Current Clips)", color = BroadcastCyan, maxLines = 1)
                        }
                    }
                }
            }
        }

        // 1b. Offline Custom Tagged Photos & Logos Vault (priority auto-matching)
        item(key = "custom_asset_vault") {
            CustomAssetVaultStrip(
                customAssets = customAssets,
                bitmapLoader = bitmapLoader,
                autoMatchCustomOnFootage = studioSettings.autoMatchCustomAssetsOnFootage,
                onToggleAutoMatchCustom = onToggleAutoMatchCustom,
                onAddClick = {
                    editingAsset = null
                    showAssetEditor = true
                },
                onManageAllClick = { showVaultManager = true },
                onInsertAsset = onInsertCustomAsset,
                onEditAsset = { asset ->
                    editingAsset = asset
                    showAssetEditor = true
                },
                onGenerateCustomOnlyClick = {
                    onSelectVisualMode(AutoVisualMode.CUSTOM_ELEMENTS_ONLY)
                }
            )
        }

        // 2. Active Stickers Placed on Timeline
        if (project.animatedStickers.isNotEmpty()) {
            item(key = "active_stickers_header") {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Active Motion FX (${project.animatedStickers.size})",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                            TextButton(
                                onClick = onShuffleCardStyles,
                                modifier = Modifier.testTag("shuffle_card_styles_button")
                            ) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(14.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Pro Motion Cards", color = BreakingAmber)
                            }
                            TextButton(onClick = onClearAllStickers) {
                                Text("Clear All", color = NewsCrimson)
                            }
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(project.animatedStickers, key = { it.id }) { st ->
                            val isSel = st.id == selectedStickerId
                            FilterChip(
                                selected = isSel,
                                onClick = {
                                    selectedStickerId = st.id
                                    onSeekTo(st.startMs + 80L)
                                },
                                label = { Text("${st.label} (${formatMs(st.startMs)})", maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = NewsCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    val selectedSticker = project.animatedStickers.firstOrNull { it.id == selectedStickerId }
                    if (selectedSticker != null) {
                        Surface(
                            color = StudioSurfaceElevated,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, StudioOutline)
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
                                        "${selectedSticker.label} • ${formatMs(selectedSticker.startMs)} - ${formatMs(selectedSticker.endMs)}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = BroadcastCyan,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                        IconButton(
                                            onClick = { onDuplicateSticker(selectedSticker.id) },
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .testTag("duplicate_sticker_button")
                                        ) {
                                            Icon(Icons.Default.ContentCopy, contentDescription = "Duplicate motion FX", tint = BreakingAmber, modifier = Modifier.size(18.dp))
                                        }
                                        IconButton(
                                            onClick = { onRemoveSticker(selectedSticker.id) },
                                            modifier = Modifier.minimumInteractiveComponentSize()
                                        ) {
                                            Icon(Icons.Default.Delete, contentDescription = "Remove motion FX", tint = NewsCrimson, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }

                                // Immediate Size & Position Controls (Top of card for instant resizing of uploaded maps/logos/elements)
                                Surface(
                                    color = StudioBlack.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.42f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "সাইজ বড় / ছোট করুন: ${(selectedSticker.scale * 100).toInt()}%",
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = BroadcastCyan
                                            )
                                            TextButton(
                                                onClick = { onApplyStickerScaleToMatching(selectedSticker.id) },
                                                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp),
                                                modifier = Modifier
                                                    .minimumInteractiveComponentSize()
                                                    .testTag("sticker_apply_size_all_button")
                                            ) {
                                                Text(
                                                    text = "সব জায়গায় দিন",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = BreakingAmber
                                                )
                                            }
                                        }
                                        Slider(
                                            value = selectedSticker.scale.coerceIn(0.35f, 3.50f),
                                            onValueChange = { s -> onUpdateSticker(selectedSticker.id, false) { it.copy(scale = s) } },
                                            valueRange = 0.35f..3.50f,
                                            colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan),
                                            modifier = Modifier.testTag("sticker_size_slider")
                                        )
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            listOf(
                                                0.75f to "ছোট",
                                                1.40f to "মাঝারি",
                                                2.10f to "বড়",
                                                2.85f to "ফুল"
                                            ).forEach { (presetScale, presetTitle) ->
                                                val active = kotlin.math.abs(selectedSticker.scale - presetScale) < 0.14f
                                                FilterChip(
                                                    selected = active,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) { it.copy(scale = presetScale) }
                                                    },
                                                    label = { Text(presetTitle, maxLines = 1) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = BroadcastCyan,
                                                        selectedLabelColor = StudioBlack
                                                    ),
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                        }
                                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("অবস্থান X", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                                Slider(
                                                    value = selectedSticker.xNorm.coerceIn(0.08f, 0.92f),
                                                    onValueChange = { x -> onUpdateSticker(selectedSticker.id, false) { it.copy(xNorm = x) } },
                                                    valueRange = 0.08f..0.92f
                                                )
                                            }
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text("অবস্থান Y", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                                Slider(
                                                    value = selectedSticker.yNorm.coerceIn(0.10f, 0.85f),
                                                    onValueChange = { y -> onUpdateSticker(selectedSticker.id, false) { it.copy(yNorm = y) } },
                                                    valueRange = 0.10f..0.85f
                                                )
                                            }
                                        }
                                    }
                                }

                                if (selectedSticker.customGifUri == null) {
                                    if (selectedSticker.kind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD) {
                                        OutlinedTextField(
                                            value = selectedSticker.label,
                                            onValueChange = { txt ->
                                                onUpdateSticker(selectedSticker.id, false) { it.copy(label = txt.take(28)) }
                                            },
                                            label = { Text("Keyword Card Text") },
                                            singleLine = true,
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        OutlinedTextField(
                                            value = selectedSticker.calloutBadge,
                                            onValueChange = { txt ->
                                                onUpdateSticker(selectedSticker.id, false) { it.copy(calloutBadge = txt.take(26)) }
                                            },
                                            label = { Text("Floating Pill Badge") },
                                            singleLine = true,
                                            modifier = Modifier.weight(1f)
                                        )
                                        FilterChip(
                                            selected = selectedSticker.isNegated,
                                            onClick = {
                                                onUpdateSticker(selectedSticker.id, true) { it.copy(isNegated = !it.isNegated) }
                                            },
                                            leadingIcon = {
                                                Icon(Icons.Default.Block, contentDescription = null, modifier = Modifier.size(15.dp))
                                            },
                                            label = { Text("Red ✕") },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = NewsCrimson,
                                                selectedLabelColor = Color.White
                                            )
                                        )
                                    }
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(MotionCardStyle.entries) { style ->
                                            FilterChip(
                                                selected = selectedSticker.motionCardStyle == style,
                                                onClick = {
                                                    onUpdateSticker(selectedSticker.id, true) { it.copy(motionCardStyle = style) }
                                                },
                                                label = { Text(style.label, maxLines = 1) },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = BreakingAmber,
                                                    selectedLabelColor = StudioBlack
                                                )
                                            )
                                        }
                                    }
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(StickerMotion.entries) { m ->
                                            FilterChip(
                                                selected = selectedSticker.motion == m,
                                                onClick = {
                                                    onUpdateSticker(selectedSticker.id, true) { it.copy(motion = m) }
                                                },
                                                label = { Text(m.label, maxLines = 1) }
                                            )
                                        }
                                    }
                                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        items(AutoSfxKind.entries) { sfx ->
                                            FilterChip(
                                                selected = selectedSticker.sfxKind == sfx,
                                                onClick = {
                                                    onUpdateSticker(selectedSticker.id, true) { it.copy(sfxKind = sfx) }
                                                },
                                                label = { Text("SFX: ${sfx.label}", maxLines = 1) },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = BroadcastCyan,
                                                    selectedLabelColor = StudioBlack
                                                )
                                            )
                                        }
                                    }
                                }

                                // Pro Motion Section: Curved Pen Path, Shape Morphing, Gradients, Blur, Blend Modes
                                Surface(
                                    color = Color(0xFF141923),
                                    shape = RoundedCornerShape(10.dp),
                                    border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.35f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.Default.Timeline, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(15.dp))
                                                Spacer(Modifier.width(4.dp))
                                                Text("Motion Path (Pen Tool & Presets)", style = MaterialTheme.typography.labelMedium, color = BreakingAmber)
                                            }
                                            if (selectedSticker.penPathPoints.isNotEmpty()) {
                                                TextButton(
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(penPathPoints = emptyList(), motionPathPreset = VectorPathPreset.NONE)
                                                        }
                                                    },
                                                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                                                ) {
                                                    Text("Clear Pts (${selectedSticker.penPathPoints.size})", color = NewsCrimson, style = MaterialTheme.typography.labelSmall)
                                                }
                                            }
                                        }

                                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            items(VectorPathPreset.entries) { preset ->
                                                FilterChip(
                                                    selected = selectedSticker.motionPathPreset == preset,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(motionPathPreset = preset)
                                                        }
                                                    },
                                                    label = { Text(preset.label, maxLines = 1) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = BreakingAmber,
                                                        selectedLabelColor = StudioBlack
                                                    )
                                                )
                                            }
                                        }

                                        if (selectedSticker.motionPathPreset != VectorPathPreset.NONE) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text("Orient Along Path Tangent", style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                                                Switch(
                                                    checked = selectedSticker.orientAlongPath,
                                                    onCheckedChange = { orient ->
                                                        onUpdateSticker(selectedSticker.id, true) { it.copy(orientAlongPath = orient) }
                                                    }
                                                )
                                            }
                                        }

                                        // Morphing Shapes
                                        Text("2D Shape Morphing (${selectedSticker.morphFromShape.label} → ${selectedSticker.morphToShape.label})", style = MaterialTheme.typography.labelSmall, color = BroadcastCyan)
                                        Text("Morph From:", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                        LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                            items(VectorMorphShape.entries) { sh ->
                                                FilterChip(
                                                    selected = selectedSticker.morphFromShape == sh,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(morphFromShape = sh, kind = AnimatedStickerKind.VECTOR_MORPH_SHAPE)
                                                        }
                                                    },
                                                    label = { Text(sh.label, maxLines = 1) }
                                                )
                                            }
                                        }
                                        Text("Morph To:", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                        LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                            items(VectorMorphShape.entries) { sh ->
                                                FilterChip(
                                                    selected = selectedSticker.morphToShape == sh,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(morphToShape = sh, kind = AnimatedStickerKind.VECTOR_MORPH_SHAPE)
                                                        }
                                                    },
                                                    label = { Text(sh.label, maxLines = 1) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = BroadcastCyan,
                                                        selectedLabelColor = StudioBlack
                                                    )
                                                )
                                            }
                                        }

                                        // Animated Multi-Stop Gradients
                                        Text("Animated Multi-Stop Gradient", style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                                        LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                            items(GradientPreset.entries) { gp ->
                                                FilterChip(
                                                    selected = selectedSticker.gradient.preset == gp,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(gradient = it.gradient.copy(preset = gp))
                                                        }
                                                    },
                                                    label = { Text(gp.label, maxLines = 1) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = BreakingAmber,
                                                        selectedLabelColor = StudioBlack
                                                    )
                                                )
                                            }
                                        }

                                        if (selectedSticker.gradient.preset != GradientPreset.NONE) {
                                            LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                                items(GradientAnimMode.entries) { gm ->
                                                    FilterChip(
                                                        selected = selectedSticker.gradient.animMode == gm,
                                                        onClick = {
                                                            onUpdateSticker(selectedSticker.id, true) {
                                                                it.copy(gradient = it.gradient.copy(animMode = gm))
                                                            }
                                                        },
                                                        label = { Text(gm.label, maxLines = 1) }
                                                    )
                                                }
                                            }
                                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                                FilterChip(
                                                    selected = selectedSticker.gradient.applyToFill,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(gradient = it.gradient.copy(applyToFill = !it.gradient.applyToFill))
                                                        }
                                                    },
                                                    label = { Text("Fill") }
                                                )
                                                FilterChip(
                                                    selected = selectedSticker.gradient.applyToStroke,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) {
                                                            it.copy(gradient = it.gradient.copy(applyToStroke = !it.gradient.applyToStroke))
                                                        }
                                                    },
                                                    label = { Text("Stroke") }
                                                )
                                            }
                                        }

                                        // Layer Blur
                                        Text("Layer Blur: ${(selectedSticker.blurRadius * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                        Slider(
                                            value = selectedSticker.blurRadius,
                                            onValueChange = { b -> onUpdateSticker(selectedSticker.id, false) { it.copy(blurRadius = b) } },
                                            valueRange = 0f..1f,
                                            colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan)
                                        )
                                        LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                            items(LayerBlurMode.entries) { bm ->
                                                FilterChip(
                                                    selected = selectedSticker.blurMode == bm,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) { it.copy(blurMode = bm) }
                                                    },
                                                    label = { Text(bm.label, maxLines = 1) }
                                                )
                                            }
                                        }

                                        // Blend Modes
                                        Text("Blend Mode", style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                                        LazyRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                                            items(LayerBlendMode.entries) { bm ->
                                                FilterChip(
                                                    selected = selectedSticker.blendMode == bm,
                                                    onClick = {
                                                        onUpdateSticker(selectedSticker.id, true) { it.copy(blendMode = bm) }
                                                    },
                                                    label = { Text(bm.label, maxLines = 1) },
                                                    colors = FilterChipDefaults.filterChipColors(
                                                        selectedContainerColor = NewsCrimson,
                                                        selectedLabelColor = Color.White
                                                    )
                                                )
                                            }
                                        }
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "ভিডিওতে নাম দেখাও (Show Name)",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextPrimary
                                    )
                                    Switch(
                                        checked = selectedSticker.showLabelOnVideo,
                                        onCheckedChange = { show ->
                                            onUpdateSticker(selectedSticker.id, true) { it.copy(showLabelOnVideo = show) }
                                        },
                                        modifier = Modifier.testTag("sticker_show_label_switch")
                                    )
                                }

                                Text("Timing Trim (${formatMs(selectedSticker.startMs)} - ${formatMs(selectedSticker.endMs)})", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                val projDur = project.totalDurationMs.coerceAtLeast(selectedSticker.endMs).coerceAtLeast(2000L).toFloat()
                                RangeSlider(
                                    value = selectedSticker.startMs.toFloat().coerceIn(0f, projDur - 400f)..selectedSticker.endMs.toFloat().coerceIn(400f, projDur),
                                    onValueChange = { range ->
                                        val s = range.start.toLong().coerceAtLeast(0L)
                                        val e = range.endInclusive.toLong().coerceAtLeast(s + 400L)
                                        onUpdateSticker(selectedSticker.id, false) { it.copy(startMs = s, endMs = e) }
                                    },
                                    valueRange = 0f..projDur,
                                    colors = SliderDefaults.colors(thumbColor = BreakingAmber, activeTrackColor = BreakingAmber)
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = {
                                            onUpdateSticker(selectedSticker.id, true) {
                                                it.copy(endMs = (it.endMs + 2000L).coerceAtMost(projDur.toLong()))
                                            }
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                        modifier = Modifier.testTag("sticker_plus_2s_button")
                                    ) {
                                        Text("+2s", style = MaterialTheme.typography.labelSmall)
                                    }
                                    OutlinedButton(
                                        onClick = {
                                            onUpdateSticker(selectedSticker.id, true) {
                                                it.copy(startMs = 0L, endMs = projDur.toLong())
                                            }
                                        },
                                        shape = RoundedCornerShape(8.dp),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                        modifier = Modifier.testTag("sticker_full_duration_button")
                                    ) {
                                        Text("Full Video", style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. Browser Header + Search + Category Filter Pills
        item(key = "catalog_controls") {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val packHeaderLabel = when (selectedCategory) {
                        StickerCategory.STORYBOOK_2D -> {
                            val storyCount = StickerCatalogRegistry.storybookVirtualResourceCount
                            "গল্প মোশন প্যাক (${filteredEntries.size} বেস / ${storyCount / 1000}K+ ভ্যারিয়েন্ট)"
                        }
                        StickerCategory.DOC_A_TO_Z -> {
                            "ডকুমেন্টারি A-Z ম্যাটেরিয়াল (${filteredEntries.size} রিসোর্স)"
                        }
                        else -> "Pro Motion Graphics Pack (${filteredEntries.size}/${allCatalog.size})"
                    }
                    Text(
                        packHeaderLabel,
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        OutlinedButton(
                            onClick = onAddMorphSticker,
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("add_morph_shape_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("+ Morph", style = MaterialTheme.typography.labelSmall, color = BroadcastCyan)
                        }
                        OutlinedButton(
                            onClick = onAddPenMotionSticker,
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                            modifier = Modifier.testTag("add_pen_path_button")
                        ) {
                            Icon(Icons.Default.Timeline, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("+ Pen", style = MaterialTheme.typography.labelSmall, color = BreakingAmber)
                        }
                        OutlinedButton(
                            onClick = onImportCustomGifSticker,
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(3.dp))
                            Text("GIF", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = !insertAsNewScene,
                        onClick = { insertAsNewScene = false },
                        label = { Text("ওভারলে হিসেবে", maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NewsCrimson,
                            selectedLabelColor = Color.White
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("pack_insert_mode_overlay")
                    )
                    FilterChip(
                        selected = insertAsNewScene,
                        onClick = { insertAsNewScene = true },
                        label = { Text("নতুন সিন (টাইমলাইন)", maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BroadcastCyan,
                            selectedLabelColor = StudioBlack
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("pack_insert_mode_scene")
                    )
                }
                if (insertAsNewScene) {
                    Text(
                        text = "যেকোনো রিসোর্সে ট্যাপ করলে আপলোড করা ফটো/ভিডিওর সাথে নতুন সিন হিসেবে যুক্ত হবে — লং-প্রেস করে ড্রাগ করে সাজাতে পারবেন।",
                        style = MaterialTheme.typography.labelSmall,
                        color = BroadcastCyan
                    )
                }

                // Pro Broadcast Motion Graphics Pack Banner + 1-Tap Pro FX Kits
                Surface(
                    color = StudioSurfaceElevated,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.45f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pro_motion_pack_banner")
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
                                text = "Cinema Motion Graphics Pack (Lottie + 2D)",
                                style = MaterialTheme.typography.labelLarge,
                                color = BreakingAmber,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Surface(
                                color = BroadcastCyan.copy(alpha = 0.16f),
                                shape = RoundedCornerShape(6.dp)
                            ) {
                                Text(
                                    text = "LOTTIE + 1080P",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BroadcastCyan,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = "বান্ডেল করা Lottie মোশন প্যাক, ভলিউমেট্রিক লাইটিং, 3D গ্রিড, পার্টিকেল ও হাই-ডিটেইল ২ডি অ্যানিমেশনে 1080p-তে ফুল কোয়ালিটি আউটপুট রেন্ডার হয়।",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        val motionKits = remember {
                            listOf(
                                "ডকুমেন্টারি A-Z" to StickerCategory.DOC_A_TO_Z,
                                "HUD & Radar" to StickerCategory.DEFENSE_AVIATION_2D,
                                "2D Morph & Neon" to StickerCategory.ADVANCED_2D,
                                "Fact & Charts" to StickerCategory.FACT_EXPLAINER_2D,
                                "Soft 2D" to StickerCategory.SOFT_EXPLAINER_2D,
                                "SVG Vectors" to StickerCategory.SVG_VECTOR,
                                "News Politics" to StickerCategory.POLITICAL_EXPLAINER_2D
                            )
                        }
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(motionKits) { (kitTitle, kitCat) ->
                                val isKitSel = selectedCategory == kitCat && searchQuery.isBlank()
                                FilterChip(
                                    selected = isKitSel,
                                    onClick = {
                                        searchQuery = ""
                                        selectedCategory = if (isKitSel) StickerCategory.ALL else kitCat
                                    },
                                    label = { Text(kitTitle, maxLines = 1) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BreakingAmber,
                                        selectedLabelColor = StudioBlack
                                    ),
                                    modifier = Modifier.testTag("motion_kit_${kitCat.name.lowercase()}")
                                )
                            }
                        }
                    }
                }

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    placeholder = { Text("Search (Arrow, Glitch, চোর, হুজুর, সেনাবাহিনী, ভুত, টাইম মেশিন...)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                val quickTopics = remember {
                    listOf(
                        "গল্প", "স্বর্ণ", "চতুর শিয়াল", "রূপকথা", "নদী ও নৌকা", "ভুত", "জাদু", "রাজা", "পরিবার",
                        "ফ্ল্যাট ২ডি", "অ্যাডভান্স ২ডি", "Funnel", "KPI", "Domino", "Timeline", "Before", "Risk", "AI",
                        "ELI5", "দিবাস্বপ্ন", "পডিয়াম", "সিনেমা", "চায়ের দোকান",
                        "পেশা", "খাদ্য", "পত্র", "বস্ত্র", "আবাসস্থান", "যানজট", "জলবায়ু", "বইমেলা", "রেমিট্যান্স", "প্রতারণা",
                        "Traffic", "Climate", "Culture", "Remittance", "Civic", "Scam", "Agro", "Mindset",
                        "Roast", "Funny", "Meme", "Kinetic", "Stat", "Fact", "VIP", "Crown", "Live", "Podcast",
                        "Holo", "DNA", "Lock", "Radar", "2D Motion", "Ring", "Bell", "Pin", "Equalizer",
                        "Airspace", "Peace", "QR", "Website", "Space", "Compare", "PDF",
                        "Arrow", "Doodle", "Glitch", "Ghost", "Army", "চোর", "হুজুর", "Time", "ML", "BG"
                    )
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(quickTopics) { topic ->
                        val active = searchQuery.equals(topic, ignoreCase = true)
                        FilterChip(
                            selected = active,
                            onClick = { searchQuery = if (active) "" else topic },
                            label = { Text(topic, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BroadcastCyan,
                                selectedLabelColor = StudioBlack
                            )
                        )
                    }
                }

                if (recentEntries.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            "Recent Used (${recentEntries.size})",
                            style = MaterialTheme.typography.labelMedium,
                            color = BroadcastCyan
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(recentEntries, key = { "recent_${it.id}" }) { rec ->
                                FilterChip(
                                    selected = false,
                                    onClick = {
                                        if (insertAsNewScene) onAddCatalogAsScene(rec) else onAddCatalogSticker(rec)
                                    },
                                    label = { Text(rec.bnTitle, maxLines = 1) }
                                )
                            }
                        }
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item(key = "favorites_filter") {
                        FilterChip(
                            selected = showFavoritesOnly,
                            onClick = { showFavoritesOnly = !showFavoritesOnly },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (showFavoritesOnly) Icons.Default.Star else Icons.Default.StarBorder,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text("Favorites (${studioSettings.favoriteCatalogIds.size})", maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BreakingAmber,
                                selectedLabelColor = StudioBlack
                            ),
                            modifier = Modifier.testTag("favorites_filter_chip")
                        )
                    }
                    items(StickerCategory.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = {
                                selectedCategory = cat
                                if (cat != StickerCategory.DOC_A_TO_Z) docLetterFilter = "ALL"
                            },
                            label = { Text(cat.label, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color.White,
                                selectedLabelColor = StudioBlack
                            )
                        )
                    }
                }

                if (selectedCategory == StickerCategory.DOC_A_TO_Z) {
                    val azBuckets = remember {
                        listOf("ALL" to "সব A-Z", "MAT" to "Materials") +
                            ('A'..'Z').map { ch -> ch.toString() to ch.toString() }
                    }
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.testTag("doc_az_letter_bar")
                    ) {
                        items(azBuckets, key = { "doc_az_${it.first}" }) { (code, label) ->
                            FilterChip(
                                selected = docLetterFilter == code,
                                onClick = { docLetterFilter = code },
                                label = { Text(label, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BreakingAmber,
                                    selectedLabelColor = StudioBlack
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("doc_az_chip_${code.lowercase()}")
                            )
                        }
                    }
                }
            }
        }

        // 4. Virtualized 2-column Animated Pack Grid (zero pair-list allocations + draw-phase clock -> 60fps for 18,000+ items!)
        items(
            count = rowCount,
            key = { rowIdx ->
                val leftIdx = rowIdx * 2
                if (leftIdx < filteredEntries.size) filteredEntries[leftIdx].id else "row_$rowIdx"
            }
        ) { rowIdx ->
            val leftIdx = rowIdx * 2
            val rightIdx = leftIdx + 1
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (leftIdx < filteredEntries.size) {
                    val left = filteredEntries[leftIdx]
                    CatalogStickerPackCard(
                        entry = left,
                        isFavorite = left.id in studioSettings.favoriteCatalogIds,
                        insertAsScene = insertAsNewScene,
                        clockState = previewClockState,
                        onToggleFavorite = { onToggleFavorite(left.id) },
                        onUse = {
                            if (insertAsNewScene) {
                                onAddCatalogAsScene(left)
                            } else if (left.id == "ui_dynamic_keyword") {
                                onAddSticker(AnimatedStickerKind.DYNAMIC_KEYWORD_CARD)
                            } else {
                                onAddCatalogSticker(left)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                if (rightIdx < filteredEntries.size) {
                    val right = filteredEntries[rightIdx]
                    CatalogStickerPackCard(
                        entry = right,
                        isFavorite = right.id in studioSettings.favoriteCatalogIds,
                        insertAsScene = insertAsNewScene,
                        clockState = previewClockState,
                        onToggleFavorite = { onToggleFavorite(right.id) },
                        onUse = {
                            if (insertAsNewScene) {
                                onAddCatalogAsScene(right)
                            } else if (right.id == "ui_dynamic_keyword") {
                                onAddSticker(AnimatedStickerKind.DYNAMIC_KEYWORD_CARD)
                            } else {
                                onAddCatalogSticker(right)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }

    if (showVaultManager) {
        CustomAssetVaultManagerDialog(
            customAssets = customAssets,
            bitmapLoader = bitmapLoader,
            onDismiss = { showVaultManager = false },
            onAddClick = {
                editingAsset = null
                showAssetEditor = true
            },
            onEditAsset = { asset ->
                editingAsset = asset
                showAssetEditor = true
            },
            onToggleEnabled = onToggleCustomAssetEnabled,
            onDeleteAsset = onDeleteCustomAsset,
            onInsertAsset = onInsertCustomAsset
        )
    }

    if (showAssetEditor) {
        CustomAssetEditorDialog(
            initialAsset = editingAsset,
            bitmapLoader = bitmapLoader,
            onDismiss = {
                showAssetEditor = false
                editingAsset = null
            },
            onSave = onSaveCustomAsset,
            onDelete = if (editingAsset != null) onDeleteCustomAsset else null
        )
    }
}

@Composable
private fun CatalogStickerPackCard(
    entry: StickerCatalogEntry,
    isFavorite: Boolean,
    insertAsScene: Boolean = false,
    clockState: LongState,
    onToggleFavorite: () -> Unit,
    onUse: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Color(0xFF161B26),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, if (isFavorite) BreakingAmber.copy(alpha = 0.65f) else StudioOutline),
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onUse)
            .testTag("sticker_card_${entry.id}")
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(74.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFF0E131D)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(62.dp)) {
                    val clockMs = clockState.longValue
                    drawIntoCanvas { canvas ->
                        AnimatedStickerCanvasRenderer.drawSticker(
                            canvas = canvas.nativeCanvas,
                            kind = entry.baseKind,
                            centerX = size.width / 2f,
                            centerY = size.height / 2f,
                            sizePx = size.minDimension * 0.78f,
                            timeMs = clockMs,
                            motion = entry.motion,
                            alpha = 255,
                            applyMotion = true,
                            labelText = if (entry.baseKind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD) "KEYWORD" else entry.bnTitle,
                            catalogId = entry.id
                        )
                    }
                }

                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .minimumInteractiveComponentSize()
                        .testTag("fav_toggle_${entry.id}")
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                        contentDescription = if (isFavorite) "Remove ${entry.title} from favorites" else "Save ${entry.title} to favorites",
                        tint = if (isFavorite) BreakingAmber else TextSecondary.copy(alpha = 0.65f),
                        modifier = Modifier.size(18.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(4.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            when {
                                insertAsScene -> BreakingAmber
                                entry.badgeStyle == StickerBadgeStyle.SCENE_BACKDROP_TILE -> BroadcastCyan
                                else -> Color.White
                            }
                        )
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = when {
                            insertAsScene -> "+ SCENE"
                            entry.badgeStyle == StickerBadgeStyle.SCENE_BACKDROP_TILE -> "BG"
                            else -> "USE"
                        },
                        color = StudioBlack,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                text = entry.bnTitle,
                style = MaterialTheme.typography.labelLarge,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = entry.title,
                style = MaterialTheme.typography.labelSmall,
                color = BreakingAmber,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
