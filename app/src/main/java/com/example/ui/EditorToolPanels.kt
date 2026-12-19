package com.example.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Animation
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Crop
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.StudioSettings
import com.example.engine.BgmPresetCatalog
import com.example.model.AspectRatioOption
import com.example.model.AutoContentStyle
import com.example.model.AutoEditMode
import com.example.model.AutoVisualMode
import com.example.model.CameraPreset
import com.example.model.ClipType
import com.example.model.ExportResolution
import com.example.model.FitMode
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LayerBlurMode
import com.example.model.LogoPosition
import com.example.model.LowerThirdStyle
import com.example.model.MediaClip
import com.example.model.NewsFilter
import com.example.model.NewsProject
import com.example.model.NewsTemplate
import com.example.model.NewsTemplateCatalog
import com.example.model.NewsTransition
import com.example.model.OverlayStyle
import com.example.model.OverlayVideoItem
import com.example.model.PhotoMotionPreset
import com.example.model.QuickSceneOverride
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.BreakingAmber
import com.example.ui.theme.EmeraldReady
import com.example.ui.theme.NewsCrimson
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioOutline
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.StudioSurfaceHighest
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.ExportUiState

@Composable
fun ClipsToolPanel(
    project: NewsProject,
    selectedClip: MediaClip?,
    selectedIndex: Int,
    onAddMedia: () -> Unit,
    onAddSampleMedia: () -> Unit,
    onAutoDocumentaryReel: () -> Unit,
    onAutoAnimateAll: () -> Unit,
    onApplyAutoEditMode: (AutoEditMode) -> Unit = {},
    onApplyTemplate: (NewsTemplate) -> Unit = {},
    onToggleTextMotionFx: () -> Unit = {},
    onMoveClip: (Int, Int) -> Unit,
    onUpdateClip: (String, Boolean, (MediaClip) -> MediaClip) -> Unit,
    onQuickSceneOverride: (String, QuickSceneOverride) -> Unit = { _, _ -> },
    onAutoPackSceneSlots: () -> Unit = {},
    onUpdateCameraPreset: (String, CameraPreset) -> Unit = { _, _ -> },
    onCycleSceneSlot: (String, com.example.engine.PackItemKind) -> Unit = { _, _ -> },
    onExportStoryboardJson: () -> Unit = {},
    onImportStoryboardJson: () -> Unit = {},
    onOpenTrimCrop: (MediaClip) -> Unit,
    onApplyFitModeAll: (FitMode) -> Unit,
    onSplitClip: (String) -> Unit,
    onDuplicateClip: (String) -> Unit,
    onDeleteClip: (String) -> Unit,
    onUploadOverlayVideo: (Boolean) -> Unit = {},
    onUpdateOverlayVideo: (String, Boolean, (OverlayVideoItem) -> OverlayVideoItem) -> Unit = { _, _, _ -> },
    onRemoveOverlayVideo: (String) -> Unit = {}
) {
    val hasRealFootage = project.clips.any { it.type == ClipType.PHOTO || it.type == ClipType.VIDEO }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onAddMedia,
                colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("add_media_clips_button")
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Photos / Video", maxLines = 1)
            }

            OutlinedButton(
                onClick = onAutoAnimateAll,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.6f)),
                modifier = Modifier
                    .weight(1f)
                    .minimumInteractiveComponentSize()
                    .testTag("auto_animate_all_button")
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Auto Zoom/Edit", color = BroadcastCyan, maxLines = 1)
            }
        }

        // Dedicated separate button for Text Motion Graphics (OFF by default on uploaded photo/video footage)
        val textFxActive = project.textMotionOnFootageEnabled
        OutlinedButton(
            onClick = onToggleTextMotionFx,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = if (textFxActive) BreakingAmber.copy(alpha = 0.16f) else StudioSurfaceElevated
            ),
            border = BorderStroke(
                1.dp,
                if (textFxActive) BreakingAmber else BroadcastCyan.copy(alpha = 0.55f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("text_motion_fx_button")
        ) {
            Icon(
                Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = if (textFxActive) BreakingAmber else BroadcastCyan,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (textFxActive) {
                    "টেক্সট মোশন গ্রাফিক্স: চালু (${project.textOverlays.size}টি) • বন্ধ করুন"
                } else {
                    "টেক্সট মোশন গ্রাফিক্স (Text Motion FX) — চালু করুন"
                },
                color = if (textFxActive) BreakingAmber else TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (hasRealFootage) {
            Surface(
                color = StudioSurfaceElevated,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, EmeraldReady.copy(alpha = 0.45f))
            ) {
                Text(
                    text = "ফুটেজ মোড সক্রিয়: অটো মোশন ওভারলে বন্ধ রাখা হয়েছে • স্থির ফটোতে অটো জুম-ইন / জুম-আউট নিউজ এডিট চলছে",
                    style = MaterialTheme.typography.labelSmall,
                    color = EmeraldReady,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }

        // Auto-Edit Modes (Automatic Transitions, Animations, Filters & Pacing) + Ready-Made Templates
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.40f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(Icons.Default.AutoFixHigh, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = "অটো এডিট মোড (ট্রানজিশন ও এনিমেশন)",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Surface(
                        color = BroadcastCyan.copy(alpha = 0.16f),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text(
                            text = project.autoEditMode.bnTitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = BroadcastCyan,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Text(
                    text = project.autoEditMode.subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(AutoEditMode.entries) { mode ->
                        val selected = project.autoEditMode == mode
                        FilterChip(
                            selected = selected,
                            onClick = { onApplyAutoEditMode(mode) },
                            label = { Text("${mode.bnTitle} (${mode.title})", maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BroadcastCyan,
                                selectedLabelColor = StudioBlack
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("auto_edit_mode_${mode.name.lowercase()}")
                        )
                    }
                }

                Text(
                    text = "রেডিমেড টেমপ্লেট (Ready-Made Templates)",
                    style = MaterialTheme.typography.labelMedium,
                    color = BreakingAmber
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(NewsTemplateCatalog.templates, key = { it.id }) { tpl ->
                        val isTplSelected = project.templateId == tpl.id
                        Surface(
                            onClick = { onApplyTemplate(tpl) },
                            color = if (isTplSelected) NewsCrimson.copy(alpha = 0.22f) else StudioBlack,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(
                                width = if (isTplSelected) 1.5.dp else 1.dp,
                                color = if (isTplSelected) NewsCrimson else StudioOutline
                            ),
                            modifier = Modifier
                                .width(148.dp)
                                .minimumInteractiveComponentSize()
                                .testTag("clips_template_${tpl.id}")
                        ) {
                            Column(
                                modifier = Modifier.padding(8.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = tpl.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BreakingAmber,
                                    maxLines = 1
                                )
                                Text(
                                    text = tpl.name,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${tpl.defaultFilter.label} • ${tpl.lowerThirdStyle.label}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        if (project.clips.isEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onAutoDocumentaryReel,
                    colors = ButtonDefaults.buttonColors(containerColor = BreakingAmber, contentColor = StudioBlack),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("clips_doc_reel_button")
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Doc Reel (No Footage)", maxLines = 1)
                }
                OutlinedButton(
                    onClick = onAddSampleMedia,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Image, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("3 Sample Photos", maxLines = 1)
                }
            }
        }

        if (selectedClip != null) {
            // 1-Tap Draft Scene Override (Map / Quote / Stat / Custom / Clean) for fast human-in-the-loop polish
            val activeOverride: QuickSceneOverride? = when {
                selectedClip.type == ClipType.PHOTO -> QuickSceneOverride.CUSTOM
                selectedClip.reenactmentSpec.contains("BD_DISTRICT_MAP_SPOTLIGHT") ||
                    selectedClip.reenactmentSpec.contains("SATELLITE_MAP_RADAR") -> QuickSceneOverride.MAP
                selectedClip.reenactmentSpec.contains("QUOTE_CARD") -> QuickSceneOverride.QUOTE
                selectedClip.reenactmentSpec.contains("STAT_CARD") -> QuickSceneOverride.STAT
                selectedClip.reenactmentSpec.contains("TEXT_MOTION_CUT") ||
                    selectedClip.sceneThemeId == "BG_CUSTOM_CLEAN_STAGE" -> QuickSceneOverride.CLEAN
                else -> null
            }
            Surface(
                color = StudioSurfaceElevated,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "১-ট্যাপ সিন সুইচ (Draft Override)",
                            style = MaterialTheme.typography.labelLarge,
                            color = BreakingAmber,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = selectedClip.title.take(18),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(QuickSceneOverride.entries) { override ->
                            val isSelected = activeOverride == override
                            FilterChip(
                                selected = isSelected,
                                onClick = { onQuickSceneOverride(selectedClip.id, override) },
                                label = { Text("${override.bnLabel} (${override.enLabel})", maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BreakingAmber,
                                    selectedLabelColor = StudioBlack
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("quick_override_${override.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Scene-Slot Editor (3 Locked Slots + 5 Camera Presets + 3-Layer Pack Auto-Match + storyboard.json)
            val slots = selectedClip.sceneSlots
            Surface(
                color = StudioSurfaceElevated,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "সিন-স্লট (Background + Hero + Caption)",
                            style = MaterialTheme.typography.labelLarge,
                            color = BroadcastCyan,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedButton(
                            onClick = onAutoPackSceneSlots,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.7f)),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("auto_pack_scene_slots_button")
                        ) {
                            Text("অটো ৩-লেয়ার", color = BreakingAmber, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onCycleSceneSlot(selectedClip.id, com.example.engine.PackItemKind.MAP) },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("slot_bg_map_button")
                        ) {
                            Text(
                                text = "ম্যাপ BG",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextPrimary,
                                maxLines = 1
                            )
                        }
                        OutlinedButton(
                            onClick = { onCycleSceneSlot(selectedClip.id, com.example.engine.PackItemKind.BACKDROP) },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("slot_bg_grid_button")
                        ) {
                            Text(
                                text = "গ্রিড BG",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextPrimary,
                                maxLines = 1
                            )
                        }
                        OutlinedButton(
                            onClick = { onCycleSceneSlot(selectedClip.id, com.example.engine.PackItemKind.CUTOUT) },
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("slot_hero_cutout_button")
                        ) {
                            Text(
                                text = "হিরো কাটআউট",
                                style = MaterialTheme.typography.labelSmall,
                                color = BreakingAmber,
                                maxLines = 1
                            )
                        }
                    }

                    Text(
                        text = "ক্যামেরা প্রিসেট (Camera Presets)",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(CameraPreset.entries) { preset ->
                            val isSelected = (slots?.cameraPreset ?: CameraPreset.SLOW_ZOOM_IN) == preset
                            FilterChip(
                                selected = isSelected,
                                onClick = { onUpdateCameraPreset(selectedClip.id, preset) },
                                label = { Text(preset.bnLabel, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BroadcastCyan,
                                    selectedLabelColor = StudioBlack
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("camera_preset_${preset.name.lowercase()}")
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onExportStoryboardJson,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, EmeraldReady.copy(alpha = 0.65f)),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("export_storyboard_json_button")
                        ) {
                            Text("Export storyboard.json", color = EmeraldReady, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                        }
                        OutlinedButton(
                            onClick = onImportStoryboardJson,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.65f)),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("import_storyboard_json_button")
                        ) {
                            Text("Import JSON", color = BroadcastCyan, style = MaterialTheme.typography.labelSmall, maxLines = 1)
                        }
                    }
                }
            }

            Surface(
                color = StudioSurfaceElevated,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, StudioOutline)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { if (selectedIndex > 0) onMoveClip(selectedIndex, selectedIndex - 1) },
                        enabled = selectedIndex > 0
                    ) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowLeft, contentDescription = "Move clip left")
                    }
                    IconButton(
                        onClick = { if (selectedIndex < project.clips.lastIndex) onMoveClip(selectedIndex, selectedIndex + 1) },
                        enabled = selectedIndex < project.clips.lastIndex
                    ) {
                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Move clip right")
                    }
                    IconButton(onClick = { onSplitClip(selectedClip.id) }) {
                        Icon(Icons.Default.ContentCut, contentDescription = "Split clip")
                    }
                    IconButton(onClick = { onDuplicateClip(selectedClip.id) }) {
                        Icon(Icons.Default.ContentCopy, contentDescription = "Duplicate clip")
                    }
                    IconButton(onClick = { onDeleteClip(selectedClip.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete clip", tint = NewsCrimson)
                    }
                }
            }

            if (selectedClip.type != ClipType.ANIMATED_SCENE) {
                OutlinedButton(
                    onClick = { onOpenTrimCrop(selectedClip) },
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.7f)),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("clip_trim_crop_button")
                ) {
                    Icon(Icons.Default.Crop, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (selectedClip.type == ClipType.VIDEO) "Trim & Crop Video" else "Crop Frame",
                        color = BroadcastCyan,
                        maxLines = 1
                    )
                }
            }

            // Frame Fit Mode: Smart Auto-Fit prevents cropping when switching to 9:16 or 1:1
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Frame Fit (No-Crop)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                TextButton(onClick = { onApplyFitModeAll(selectedClip.fitMode) }) {
                    Text("Apply All", color = BroadcastCyan)
                }
            }
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(FitMode.entries) { mode ->
                    FilterChip(
                        selected = selectedClip.fitMode == mode,
                        onClick = { onUpdateClip(selectedClip.id, true) { it.copy(fitMode = mode) } },
                        label = { Text(mode.label, maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BroadcastCyan,
                            selectedLabelColor = StudioBlack
                        )
                    )
                }
            }

            // Duration slider
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Clip Duration", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                Text(
                    text = String.format("%.1fs", selectedClip.durationMs / 1000f),
                    style = MaterialTheme.typography.labelMedium,
                    color = BroadcastCyan
                )
            }
            Slider(
                value = selectedClip.durationMs.toFloat().coerceIn(1500f, 15000f),
                onValueChange = { ms ->
                    onUpdateClip(selectedClip.id, false) { it.copy(durationMs = ms.toLong()) }
                },
                valueRange = 1500f..15000f,
                colors = SliderDefaults.colors(thumbColor = NewsCrimson, activeTrackColor = NewsCrimson)
            )

            if (selectedClip.type == ClipType.PHOTO) {
                Text("Auto Photo Animation (10 Presets)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(PhotoMotionPreset.entries) { motion ->
                        FilterChip(
                            selected = selectedClip.motionPreset == motion,
                            onClick = { onUpdateClip(selectedClip.id, true) { it.copy(motionPreset = motion) } },
                            label = { Text(motion.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BroadcastCyan,
                                selectedLabelColor = StudioBlack
                            )
                        )
                    }
                }
            } else {
                Text("Video Speed", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(0.5f, 1.0f, 1.5f, 2.0f).forEach { spd ->
                        FilterChip(
                            selected = selectedClip.speed == spd,
                            onClick = { onUpdateClip(selectedClip.id, true) { it.copy(speed = spd) } },
                            label = { Text("${spd}x") }
                        )
                    }
                }
            }

            Text("Transition to Next Clip (10 Presets)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(NewsTransition.entries) { trans ->
                    FilterChip(
                        selected = selectedClip.transitionOut == trans,
                        onClick = { onUpdateClip(selectedClip.id, true) { it.copy(transitionOut = trans) } },
                        label = { Text(trans.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NewsCrimson,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }
        }

        // Overlay Video Upload & Live PiP / VFX Blend Controls
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, if (project.overlayVideos.isNotEmpty()) BroadcastCyan.copy(alpha = 0.55f) else StudioOutline)
        ) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MovieCreation, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Column {
                            Text("Overlay Video (ওভারলে ভিডিও)", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text(
                                text = "PiP কার্ড বা VFX ব্লেন্ড ভিডিও যোগ করুন",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onUploadOverlayVideo(false) },
                        colors = ButtonDefaults.buttonColors(containerColor = BreakingAmber, contentColor = StudioBlack),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("upload_overlay_video_pip_button")
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("+ PiP ওভারলে", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { onUploadOverlayVideo(true) },
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("upload_overlay_video_vfx_button")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("+ VFX ব্লেন্ড", color = BroadcastCyan, maxLines = 1)
                    }
                }

                project.overlayVideos.forEach { ov ->
                    Surface(
                        color = StudioBlack,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, StudioOutline)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = ov.title,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = BroadcastCyan,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = { onRemoveOverlayVideo(ov.id) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Remove overlay video", tint = NewsCrimson, modifier = Modifier.size(18.dp))
                                }
                            }

                            // Quick Position & Mode Chips
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                item {
                                    FilterChip(
                                        selected = ov.scale < 0.95f && ov.yNorm < 0.4f,
                                        onClick = {
                                            onUpdateOverlayVideo(ov.id, true) {
                                                it.copy(xNorm = 0.50f, yNorm = 0.28f, scale = 0.56f, blendMode = LayerBlendMode.NORMAL, showFrameBorder = true)
                                            }
                                        },
                                        label = { Text("Top Card") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = ov.scale < 0.95f && ov.xNorm > 0.65f,
                                        onClick = {
                                            onUpdateOverlayVideo(ov.id, true) {
                                                it.copy(xNorm = 0.74f, yNorm = 0.26f, scale = 0.40f, blendMode = LayerBlendMode.NORMAL, showFrameBorder = true)
                                            }
                                        },
                                        label = { Text("Corner PiP") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = ov.blendMode == LayerBlendMode.SCREEN && ov.scale >= 0.96f,
                                        onClick = {
                                            onUpdateOverlayVideo(ov.id, true) {
                                                it.copy(xNorm = 0.50f, yNorm = 0.50f, scale = 1.0f, opacity = 0.78f, blendMode = LayerBlendMode.SCREEN, showFrameBorder = false)
                                            }
                                        },
                                        label = { Text("Full Screen VFX") }
                                    )
                                }
                                item {
                                    FilterChip(
                                        selected = ov.blendMode == LayerBlendMode.ADD,
                                        onClick = {
                                            onUpdateOverlayVideo(ov.id, true) {
                                                it.copy(blendMode = LayerBlendMode.ADD, showFrameBorder = false)
                                            }
                                        },
                                        label = { Text("Add Glow") }
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Size: ${(ov.scale * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                Text("Opacity: ${(ov.opacity * 100).toInt()}%", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                            }
                            Slider(
                                value = ov.scale,
                                onValueChange = { v -> onUpdateOverlayVideo(ov.id, false) { it.copy(scale = v) } },
                                valueRange = 0.22f..1.0f,
                                colors = SliderDefaults.colors(thumbColor = BreakingAmber, activeTrackColor = BreakingAmber)
                            )
                            Slider(
                                value = ov.opacity,
                                onValueChange = { v -> onUpdateOverlayVideo(ov.id, false) { it.copy(opacity = v) } },
                                valueRange = 0.15f..1.0f,
                                colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AudioToolPanel(
    project: NewsProject,
    studioSettings: StudioSettings,
    isRecording: Boolean,
    recordingSeconds: Int,
    onUploadVoiceover: () -> Unit,
    onToggleRecordVoiceover: () -> Unit,
    onClearVoiceover: () -> Unit,
    onFitClipsToVoiceover: () -> Unit,
    onUploadTranscript: () -> Unit,
    onLoadSampleJson: () -> Unit,
    onLoadSampleSrt: () -> Unit,
    onClearTranscript: () -> Unit,
    onSeekTo: (Long) -> Unit,
    onSelectContentStyle: (AutoContentStyle) -> Unit,
    onSelectVisualMode: (AutoVisualMode) -> Unit,
    onSendScriptToTicker: () -> Unit,
    onAutoGenerateScenes: () -> Unit,
    onAutoDocumentaryReel: () -> Unit,
    onToggleTextMotionFx: () -> Unit = {},
    onUploadBgm: () -> Unit,
    onSelectBgmPreset: (String?) -> Unit,
    onUpdateAudioOptions: (Float, Float, Boolean, Boolean, Boolean) -> Unit,
    onSaveBgmAsDefault: () -> Unit,
    onToggleDefaultBgmEnabled: (Boolean) -> Unit,
    onClearDefaultBgm: () -> Unit,
    onImportScriptTxt: () -> Unit = {},
    onExportSrt: () -> Unit = {}
) {
    val cues = project.subtitles.cues
    val isJsonFile = project.subtitles.fileName.endsWith(".json", ignoreCase = true)
    val formatTag = if (isJsonFile) "JSON" else "SRT"

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Audio Timed Transcript (.SRT / .JSON) Import & Exact-Timestamp Analyzer
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, if (cues.isNotEmpty()) BroadcastCyan.copy(alpha = 0.55f) else StudioOutline)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Icon(
                            Icons.Default.Subtitles,
                            contentDescription = null,
                            tint = BroadcastCyan,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Column {
                            Text(
                                text = "Audio Transcript (.SRT / .JSON)",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = if (cues.isEmpty()) {
                                    "Import audio .srt or .json file for exact-timestamp footage analysis"
                                } else {
                                    "$formatTag • ${cues.size} timed cues • ${formatMs(cues.last().endMs)} (${project.subtitles.fileName})"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (cues.isEmpty()) TextSecondary else BroadcastCyan,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    if (cues.isNotEmpty()) {
                        IconButton(
                            onClick = onClearTranscript,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("clear_transcript_button")
                        ) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Clear imported transcript",
                                tint = NewsCrimson,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onUploadTranscript,
                        colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1.25f)
                            .minimumInteractiveComponentSize()
                            .testTag("import_transcript_button")
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (cues.isEmpty()) "Import .SRT / .JSON" else "Replace File", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onLoadSampleJson,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .weight(0.9f)
                            .minimumInteractiveComponentSize()
                            .testTag("sample_json_transcript_button")
                    ) {
                        Text("Sample .JSON", color = BreakingAmber, maxLines = 1)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onImportScriptTxt,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("audio_import_txt_button")
                    ) {
                        Text("Script .TXT → SRT", color = BroadcastCyan, maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onExportSrt,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("audio_export_srt_button")
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Save .SRT", color = BreakingAmber, maxLines = 1)
                    }
                }

                if (cues.isNotEmpty()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(StudioBlack)
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        cues.take(6).forEach { cue ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(6.dp))
                                    .clickable { onSeekTo(cue.startMs) }
                                    .padding(horizontal = 6.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = StudioSurfaceHighest,
                                    shape = RoundedCornerShape(5.dp)
                                ) {
                                    Text(
                                        text = "${formatMs(cue.startMs)}→${formatMs(cue.endMs)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BreakingAmber,
                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = cue.text.replace('\n', ' '),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                        if (cues.size > 6) {
                            Text(
                                text = "+${cues.size - 6} more timed cues synced on timeline",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary,
                                modifier = Modifier.padding(start = 6.dp)
                            )
                        }
                    }
                } else {
                    OutlinedButton(
                        onClick = onLoadSampleSrt,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, StudioOutline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("sample_srt_transcript_button")
                    ) {
                        Text("Load Sample বাংলা .SRT Transcript", color = TextPrimary, maxLines = 1)
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(AutoContentStyle.entries) { style ->
                        FilterChip(
                            selected = project.contentStyle == style,
                            onClick = { onSelectContentStyle(style) },
                            label = { Text(style.bnLabel, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BroadcastCyan,
                                selectedLabelColor = StudioBlack
                            ),
                            modifier = Modifier.testTag("audio_style_${style.name.lowercase()}")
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
                        onClick = onAutoGenerateScenes,
                        colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("script_auto_motion_button")
                    ) {
                        Icon(Icons.Default.MovieCreation, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Analyze & Build", maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = onAutoDocumentaryReel,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.75f)),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("script_doc_reel_button")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Doc Diorama", color = BreakingAmber, maxLines = 1)
                    }
                }

                if (cues.isNotEmpty() || project.scriptText.isNotBlank()) {
                    OutlinedButton(
                        onClick = onSendScriptToTicker,
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text("Send Transcript to Headline & Ticker", color = BroadcastCyan)
                    }
                }

                val audioTextFxOn = project.textMotionOnFootageEnabled
                OutlinedButton(
                    onClick = onToggleTextMotionFx,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, if (audioTextFxOn) BreakingAmber else BroadcastCyan.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("audio_text_motion_fx_button")
                ) {
                    Icon(
                        Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = if (audioTextFxOn) BreakingAmber else BroadcastCyan,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (audioTextFxOn) {
                            "টেক্সট মোশন গ্রাফিক্স: চালু (${project.textOverlays.size}টি) • বন্ধ করুন"
                        } else {
                            "টেক্সট মোশন গ্রাফিক্স (Text Motion FX) — চালু করুন"
                        },
                        color = if (audioTextFxOn) BreakingAmber else TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        // Voiceover Section
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, StudioOutline)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Mic, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("News Voiceover", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                    }
                    if (!project.audio.voiceoverUri.isNullOrBlank()) {
                        IconButton(onClick = onClearVoiceover, modifier = Modifier.size(28.dp)) {
                            Icon(Icons.Default.Close, contentDescription = "Remove voiceover", tint = TextSecondary, modifier = Modifier.size(16.dp))
                        }
                    }
                }

                if (!project.audio.voiceoverUri.isNullOrBlank()) {
                    Text(
                        text = "${project.audio.voiceoverName} (${formatMs(project.audio.voiceoverDurationMs)})",
                        style = MaterialTheme.typography.bodyMedium,
                        color = BroadcastCyan,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onUploadVoiceover,
                        colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("upload_voiceover_button")
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Upload Audio", maxLines = 1)
                    }

                    Button(
                        onClick = onToggleRecordVoiceover,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isRecording) NewsCrimson else StudioSurface,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("record_voiceover_button")
                    ) {
                        Icon(
                            if (isRecording) Icons.Default.Stop else Icons.Default.Mic,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(if (isRecording) "Stop (${recordingSeconds}s)" else "Record Mic", maxLines = 1)
                    }
                }

                if (!project.audio.voiceoverUri.isNullOrBlank() && project.clips.isNotEmpty()) {
                    OutlinedButton(
                        onClick = onFitClipsToVoiceover,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.5f))
                    ) {
                        Icon(Icons.Default.GraphicEq, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Auto-Fit Photos to Voiceover Length", color = BroadcastCyan)
                    }
                }

                Text("Voiceover Volume: ${(project.audio.voiceoverVolume * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Slider(
                    value = project.audio.voiceoverVolume,
                    onValueChange = {
                        onUpdateAudioOptions(
                            it, project.audio.bgmVolume, project.audio.autoDucking,
                            project.audio.voiceBoost, project.audio.sfxOnTransitions
                        )
                    },
                    valueRange = 0f..1.5f,
                    colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Voice Clarity Boost (Broadcast EQ)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    Switch(
                        checked = project.audio.voiceBoost,
                        onCheckedChange = {
                            onUpdateAudioOptions(
                                project.audio.voiceoverVolume, project.audio.bgmVolume, project.audio.autoDucking,
                                it, project.audio.sfxOnTransitions
                            )
                        }
                    )
                }
            }
        }

        // Background Music & Transition SFX Section
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, StudioOutline)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.MusicNote, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Background Music & SFX", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                }

                Button(
                    onClick = onUploadBgm,
                    colors = ButtonDefaults.buttonColors(containerColor = BreakingAmber, contentColor = StudioBlack),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("upload_bgm_button")
                ) {
                    Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (!project.audio.bgmUri.isNullOrBlank()) "BGM: ${project.audio.bgmName}" else "Upload Custom Music File",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Text("Or Built-In News Music Beds", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = project.audio.bgmUri == null && project.audio.bgmPresetId == null,
                            onClick = { onSelectBgmPreset(null) },
                            label = { Text("Mute BGM") }
                        )
                    }
                    items(BgmPresetCatalog.presets) { preset ->
                        FilterChip(
                            selected = project.audio.bgmUri == null && project.audio.bgmPresetId == preset.id,
                            onClick = { onSelectBgmPreset(preset.id) },
                            label = { Text(preset.title) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BreakingAmber,
                                selectedLabelColor = StudioBlack
                            )
                        )
                    }
                }

                Text("BGM Volume: ${(project.audio.bgmVolume * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Slider(
                    value = project.audio.bgmVolume,
                    onValueChange = {
                        onUpdateAudioOptions(
                            project.audio.voiceoverVolume, it, project.audio.autoDucking,
                            project.audio.voiceBoost, project.audio.sfxOnTransitions
                        )
                    },
                    valueRange = 0f..1f,
                    colors = SliderDefaults.colors(thumbColor = BreakingAmber, activeTrackColor = BreakingAmber)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Auto-Duck BGM on Voiceover", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                        Text("Lowers music while anchor speaks", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    }
                    Switch(
                        checked = project.audio.autoDucking,
                        onCheckedChange = {
                            onUpdateAudioOptions(
                                project.audio.voiceoverVolume, project.audio.bgmVolume, it,
                                project.audio.voiceBoost, project.audio.sfxOnTransitions
                            )
                        }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Auto Sound Effects (Whoosh, Pop, Chime, Alert)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                        Text("Synced automatically with visuals, cuts & cards", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    }
                    Switch(
                        checked = project.audio.sfxOnTransitions,
                        onCheckedChange = {
                            onUpdateAudioOptions(
                                project.audio.voiceoverVolume, project.audio.bgmVolume, project.audio.autoDucking,
                                project.audio.voiceBoost, it
                            )
                        }
                    )
                }
            }
        }

        // Optional Persistent Default Background Music Card
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.35f))
        ) {
            var bgmSavedBanner by remember { mutableStateOf(false) }
            val savedSummary = when {
                !studioSettings.defaultBgmUri.isNullOrBlank() -> "Saved: ${studioSettings.defaultBgmName.ifBlank { "Custom BGM" }}"
                studioSettings.defaultBgmPresetId != null -> "Saved Preset: ${studioSettings.defaultBgmPresetId}"
                else -> "Optional: save your current BGM for new videos"
            }

            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Auto-Load Saved Default BGM", style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                        Text(savedSummary, style = MaterialTheme.typography.labelSmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    Switch(
                        checked = studioSettings.defaultBgmEnabled,
                        onCheckedChange = onToggleDefaultBgmEnabled
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            onSaveBgmAsDefault()
                            bgmSavedBanner = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("save_default_bgm_button")
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (bgmSavedBanner) "Default Saved!" else "Save as Default BGM", maxLines = 1)
                    }
                    if (studioSettings.defaultBgmEnabled || !studioSettings.defaultBgmUri.isNullOrBlank() || studioSettings.defaultBgmPresetId != null) {
                        OutlinedButton(
                            onClick = {
                                onClearDefaultBgm()
                                bgmSavedBanner = false
                            },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, NewsCrimson.copy(alpha = 0.6f))
                        ) {
                            Text("Clear", color = NewsCrimson, maxLines = 1)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TextToolPanel(
    project: NewsProject,
    studioSettings: StudioSettings = StudioSettings(),
    onUpdateNewsText: (
        headline: String,
        subHeadline: String,
        ticker: String,
        sourceCredit: String,
        badgeLabel: String,
        showLiveBadge: Boolean,
        showLowerThird: Boolean,
        showTicker: Boolean,
        style: LowerThirdStyle
    ) -> Unit,
    onUpdateGlobalNewsOverlaySettings: (
        Boolean, Boolean, Boolean, Boolean, LowerThirdStyle, Boolean
    ) -> Unit = { _, _, _, _, _, _ -> },
    onOpenSettings: () -> Unit = {},
    onAddOverlay: (String, OverlayStyle, GradientConfig, LayerBlendMode) -> Unit,
    onRemoveOverlay: (String) -> Unit,
    onToggleProgressBar: (Boolean) -> Unit,
    onToggleTextMotionFx: () -> Unit = {}
) {
    var showAddOverlayDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Global Settings Banner (Master ON/OFF across all projects)
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(
                1.dp,
                if (studioSettings.globalNewsOverlayEnabled) EmeraldReady.copy(alpha = 0.55f) else NewsCrimson.copy(alpha = 0.5f)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                    Text(
                        text = if (studioSettings.globalNewsOverlayEnabled) {
                            "নিউজ বক্স ও টিকার: সব প্রজেক্টে ON"
                        } else {
                            "নিউজ বক্স ও টিকার: সব প্রজেক্টে OFF"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = if (studioSettings.globalNewsOverlayEnabled) EmeraldReady else BreakingAmber
                    )
                    Text(
                        text = "সেটিংস থেকে অফ করলে সব প্রজেক্টে বন্ধ থাকবে, অন করলে চালু হবে",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
                IconButton(
                    onClick = onOpenSettings,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(Icons.Default.Settings, contentDescription = "Open Studio Settings", tint = BroadcastCyan)
                }
                Switch(
                    checked = studioSettings.globalNewsOverlayEnabled,
                    onCheckedChange = { enabled ->
                        onUpdateGlobalNewsOverlaySettings(
                            enabled,
                            studioSettings.globalHeadlineBoxEnabled,
                            studioSettings.globalBreakingBoxEnabled,
                            studioSettings.globalTickerEnabled,
                            studioSettings.globalLowerThirdStyle,
                            studioSettings.globalApplyStyleToAll
                        )
                    },
                    modifier = Modifier.testTag("text_tab_global_overlay_switch")
                )
            }
        }

        OutlinedTextField(
            value = project.headlineText,
            onValueChange = {
                onUpdateNewsText(
                    it, project.subHeadlineText, project.tickerText, project.sourceCredit,
                    project.liveBadgeLabel, project.showLiveBadge, project.showLowerThird,
                    project.showTicker, project.lowerThirdStyle
                )
            },
            label = { Text("Main News Headline (হেডলাইন বক্স • English / বাংলা)") },
            maxLines = 2,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("headline_input")
        )

        OutlinedTextField(
            value = project.subHeadlineText,
            onValueChange = {
                onUpdateNewsText(
                    project.headlineText, it, project.tickerText, project.sourceCredit,
                    project.liveBadgeLabel, project.showLiveBadge, project.showLowerThird,
                    project.showTicker, project.lowerThirdStyle
                )
            },
            label = { Text("Sub-Headline / Reporter Desk (সাব-হেডলাইন)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = project.tickerText,
            onValueChange = {
                onUpdateNewsText(
                    project.headlineText, project.subHeadlineText, it, project.sourceCredit,
                    project.liveBadgeLabel, project.showLiveBadge, project.showLowerThird,
                    project.showTicker, project.lowerThirdStyle
                )
            },
            label = { Text("Scrolling Bottom Ticker (স্ক্রলিং ব্রেকিং নিউজ)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = project.sourceCredit,
            onValueChange = {
                onUpdateNewsText(
                    project.headlineText, project.subHeadlineText, project.tickerText, it,
                    project.liveBadgeLabel, project.showLiveBadge, project.showLowerThird,
                    project.showTicker, project.lowerThirdStyle
                )
            },
            label = { Text("Photo/Video Source Credit (e.g. সূত্র: সংবাদ ডেস্ক)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Breaking News Box Tag (ব্রেকিং বক্স লেবেল)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("ব্রেকিং নিউজ", "বিশেষ সংবাদ", "BREAKING", "LIVE", "EXCLUSIVE", "সরাসরি")) { tag ->
                FilterChip(
                    selected = project.liveBadgeLabel == tag,
                    onClick = {
                        onUpdateNewsText(
                            project.headlineText, project.subHeadlineText, project.tickerText, project.sourceCredit,
                            tag, true, project.showLowerThird, project.showTicker, project.lowerThirdStyle
                        )
                    },
                    label = { Text(tag) }
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Headline Box (হেডলাইন / নিউজপেপার বক্স)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Switch(
                checked = studioSettings.globalNewsOverlayEnabled && studioSettings.globalHeadlineBoxEnabled,
                enabled = studioSettings.globalNewsOverlayEnabled,
                onCheckedChange = { on ->
                    onUpdateGlobalNewsOverlaySettings(
                        studioSettings.globalNewsOverlayEnabled,
                        on,
                        studioSettings.globalBreakingBoxEnabled,
                        studioSettings.globalTickerEnabled,
                        studioSettings.globalLowerThirdStyle,
                        studioSettings.globalApplyStyleToAll
                    )
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Breaking News Box (ব্রেকিং নিউজ ব্যাজ)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Switch(
                checked = studioSettings.globalNewsOverlayEnabled && studioSettings.globalBreakingBoxEnabled,
                enabled = studioSettings.globalNewsOverlayEnabled,
                onCheckedChange = { on ->
                    onUpdateGlobalNewsOverlaySettings(
                        studioSettings.globalNewsOverlayEnabled,
                        studioSettings.globalHeadlineBoxEnabled,
                        on,
                        studioSettings.globalTickerEnabled,
                        studioSettings.globalLowerThirdStyle,
                        studioSettings.globalApplyStyleToAll
                    )
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Scrolling Ticker (স্ক্রলিং টিকার)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Switch(
                checked = studioSettings.globalNewsOverlayEnabled && studioSettings.globalTickerEnabled,
                enabled = studioSettings.globalNewsOverlayEnabled,
                onCheckedChange = { on ->
                    onUpdateGlobalNewsOverlaySettings(
                        studioSettings.globalNewsOverlayEnabled,
                        studioSettings.globalHeadlineBoxEnabled,
                        studioSettings.globalBreakingBoxEnabled,
                        on,
                        studioSettings.globalLowerThirdStyle,
                        studioSettings.globalApplyStyleToAll
                    )
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Top Story Progress Bar", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Switch(
                checked = project.showProgressBar,
                onCheckedChange = onToggleProgressBar,
                modifier = Modifier.testTag("progress_bar_switch")
            )
        }

        Text("Headline Box Style (নিউজপেপার / টিভি স্টাইল)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(LowerThirdStyle.entries) { style ->
                val activeStyle = if (studioSettings.globalApplyStyleToAll) studioSettings.globalLowerThirdStyle else project.lowerThirdStyle
                val displayLabel = if (style == LowerThirdStyle.NEWSPAPER_CUTOUT) "Newspaper Card (নিউজপেপার)" else style.label
                FilterChip(
                    selected = activeStyle == style,
                    onClick = {
                        onUpdateNewsText(
                            project.headlineText, project.subHeadlineText, project.tickerText, project.sourceCredit,
                            project.liveBadgeLabel, project.showLiveBadge, project.showLowerThird, project.showTicker, style
                        )
                    },
                    label = { Text(displayLabel) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = if (style == LowerThirdStyle.NEWSPAPER_CUTOUT) BreakingAmber else BroadcastCyan,
                        selectedLabelColor = StudioBlack
                    )
                )
            }
        }

        val textPanelFxOn = project.textMotionOnFootageEnabled
        OutlinedButton(
            onClick = onToggleTextMotionFx,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = if (textPanelFxOn) BreakingAmber.copy(alpha = 0.16f) else StudioSurfaceElevated
            ),
            border = BorderStroke(1.dp, if (textPanelFxOn) BreakingAmber else BroadcastCyan.copy(alpha = 0.6f)),
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("text_panel_motion_fx_button")
        ) {
            Icon(
                Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = if (textPanelFxOn) BreakingAmber else BroadcastCyan,
                modifier = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = if (textPanelFxOn) {
                    "টেক্সট মোশন গ্রাফিক্স: চালু (${project.textOverlays.size}টি) • বন্ধ করুন"
                } else {
                    "অটো টেক্সট মোশন গ্রাফিক্স — চালু করুন"
                },
                color = if (textPanelFxOn) BreakingAmber else TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Button(
            onClick = { showAddOverlayDialog = true },
            colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("add_text_overlay_button")
        ) {
            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text("Add Floating Text Overlay")
        }

        if (project.textOverlays.isNotEmpty()) {
            project.textOverlays.forEach { item ->
                Surface(
                    color = StudioSurfaceElevated,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.text, color = TextPrimary, style = MaterialTheme.typography.bodyMedium, maxLines = 1)
                            Text("${formatMs(item.startMs)} - ${formatMs(item.endMs)}", color = TextSecondary, style = MaterialTheme.typography.labelSmall)
                        }
                        IconButton(onClick = { onRemoveOverlay(item.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete overlay", tint = NewsCrimson)
                        }
                    }
                }
            }
        }
    }

    if (showAddOverlayDialog) {
        var overlayText by remember { mutableStateOf("") }
        var overlayStyle by remember { mutableStateOf(OverlayStyle.RED_PILL) }
        var overlayGradientPreset by remember { mutableStateOf(GradientPreset.NONE) }
        var overlayBlendMode by remember { mutableStateOf(LayerBlendMode.NORMAL) }
        AlertDialog(
            onDismissRequest = { showAddOverlayDialog = false },
            title = { Text("Add Text Overlay") },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = overlayText,
                        onValueChange = { overlayText = it },
                        label = { Text("Overlay Caption (e.g. Dhaka Bureau / ঢাকা)") },
                        singleLine = true
                    )
                    Text("Badge Style", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(OverlayStyle.entries) { s ->
                            FilterChip(
                                selected = overlayStyle == s,
                                onClick = { overlayStyle = s },
                                label = { Text(s.label) }
                            )
                        }
                    }
                    Text("Animated Gradient", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(GradientPreset.entries) { grad ->
                            FilterChip(
                                selected = overlayGradientPreset == grad,
                                onClick = { overlayGradientPreset = grad },
                                label = { Text(grad.label) }
                            )
                        }
                    }
                    Text("Blend Mode", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(LayerBlendMode.entries) { blend ->
                            FilterChip(
                                selected = overlayBlendMode == blend,
                                onClick = { overlayBlendMode = blend },
                                label = { Text(blend.label) }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    onAddOverlay(
                        overlayText,
                        overlayStyle,
                        GradientConfig(preset = overlayGradientPreset, applyToText = true),
                        overlayBlendMode
                    )
                    showAddOverlayDialog = false
                }) {
                    Text("Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddOverlayDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
fun TemplatesToolPanel(
    project: NewsProject,
    onApplyAutoEditMode: (AutoEditMode) -> Unit = {},
    onApplyTemplate: (NewsTemplate) -> Unit,
    onChangeAspectRatio: (AspectRatioOption) -> Unit,
    onSaveDefaultAspectRatio: (AspectRatioOption) -> Unit = {}
) {
    var ratioSavedBanner by remember(project.aspectRatio) { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("অটো এডিট মোড (Auto Transitions & Animations)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(AutoEditMode.entries) { mode ->
                FilterChip(
                    selected = project.autoEditMode == mode,
                    onClick = { onApplyAutoEditMode(mode) },
                    label = { Text("${mode.bnTitle} (${mode.title})", maxLines = 1) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BroadcastCyan,
                        selectedLabelColor = StudioBlack
                    ),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("style_auto_edit_${mode.name.lowercase()}")
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Video Aspect Ratio", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            OutlinedButton(
                onClick = {
                    onSaveDefaultAspectRatio(project.aspectRatio)
                    ratioSavedBanner = true
                },
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.6f))
            ) {
                Icon(Icons.Default.Save, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text(
                    text = if (ratioSavedBanner) "Saved ${project.aspectRatio.label}" else "Set ${project.aspectRatio.label} Default",
                    style = MaterialTheme.typography.labelSmall,
                    color = BroadcastCyan
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AspectRatioOption.entries.forEach { ratio ->
                FilterChip(
                    selected = project.aspectRatio == ratio,
                    onClick = { onChangeAspectRatio(ratio) },
                    label = { Text(ratio.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BroadcastCyan,
                        selectedLabelColor = StudioBlack
                    )
                )
            }
        }

        Text("${NewsTemplateCatalog.templates.size} Studio Templates (Instant Style Switch)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            items(NewsTemplateCatalog.templates, key = { it.id }) { tpl ->
                TemplatePreviewCard(
                    template = tpl,
                    onClick = { onApplyTemplate(tpl) },
                    modifier = Modifier.width(185.dp)
                )
            }
        }
    }
}

@Composable
fun LogoGifToolPanel(
    project: NewsProject,
    studioSettings: StudioSettings,
    onToggleLogo: (Boolean) -> Unit,
    onPickCustomLogoOrGif: () -> Unit,
    onResetDefaultLogo: () -> Unit,
    onSetChannelTag: (String) -> Unit,
    onSetPosition: (LogoPosition) -> Unit,
    onSetSize: (Float) -> Unit,
    onSetOpacity: (Float) -> Unit,
    onTogglePulse: (Boolean) -> Unit,
    onSaveAsDefault: () -> Unit,
    onClearDefaultLogo: () -> Unit
) {
    val logo = project.logo
    var savedBanner by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Default Channel Logo / GIF", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                Text("Automatically overlays on every news video", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            }
            Switch(checked = logo.enabled, onCheckedChange = onToggleLogo)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = onPickCustomLogoOrGif,
                colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("pick_custom_logo_button")
            ) {
                Text("Pick PNG / GIF", maxLines = 1)
            }
            OutlinedButton(
                onClick = onResetDefaultLogo,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text("Use Default Logo", maxLines = 1)
            }
        }

        OutlinedTextField(
            value = logo.channelTag,
            onValueChange = onSetChannelTag,
            label = { Text("Channel Name Tag (Optional, e.g. 24 NEWS)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Corner Position", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(LogoPosition.entries) { pos ->
                FilterChip(
                    selected = logo.position == pos,
                    onClick = { onSetPosition(pos) },
                    label = { Text(pos.label) }
                )
            }
        }

        Text("Logo Size: ${(logo.sizePercent * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Slider(
            value = logo.sizePercent.coerceIn(0.07f, 0.48f),
            onValueChange = onSetSize,
            valueRange = 0.07f..0.48f
        )

        Text("Opacity: ${(logo.opacity * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Slider(
            value = logo.opacity,
            onValueChange = onSetOpacity,
            valueRange = 0.3f..1.0f
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Subtle Broadcast Pulse", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
            Switch(checked = logo.animatedPulse, onCheckedChange = onTogglePulse)
        }

        val hasCustomDefault = !studioSettings.defaultLogoUri.isNullOrBlank() || studioSettings.defaultLogoChannelTag.isNotBlank()
        if (hasCustomDefault) {
            Text(
                text = "Saved default logo & tag auto-apply on new videos",
                style = MaterialTheme.typography.labelSmall,
                color = EmeraldReady
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    onSaveAsDefault()
                    savedBanner = true
                },
                colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("save_default_logo_button")
            ) {
                Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(6.dp))
                Text(if (savedBanner) "Saved Default!" else "Set Default Logo", maxLines = 1)
            }
            if (hasCustomDefault) {
                OutlinedButton(
                    onClick = {
                        onClearDefaultLogo()
                        savedBanner = false
                    },
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, NewsCrimson.copy(alpha = 0.6f))
                ) {
                    Text("Clear", color = NewsCrimson, maxLines = 1)
                }
            }
        }
    }
}

@Composable
fun FilterToolPanel(
    selectedClip: MediaClip?,
    globalBackdropBlur: Float = 0f,
    backdropBlurMode: LayerBlurMode = LayerBlurMode.STATIC,
    onSelectFilterForClip: (NewsFilter) -> Unit,
    onUpdateTone: (brightness: Float, contrast: Float) -> Unit,
    onUpdateClipBackdropBlur: (Float) -> Unit = {},
    onUpdateGlobalBackdropBlur: (Float, LayerBlurMode) -> Unit = { _, _ -> },
    onApplyFilterToAll: (NewsFilter) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Broadcast Color Grade", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(NewsFilter.entries) { filter ->
                FilterChip(
                    selected = selectedClip?.filter == filter,
                    onClick = { onSelectFilterForClip(filter) },
                    label = { Text(filter.label) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = BroadcastCyan,
                        selectedLabelColor = StudioBlack
                    )
                )
            }
        }
        if (selectedClip != null) {
            Text("Brightness: ${(selectedClip.brightness * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Slider(
                value = selectedClip.brightness,
                onValueChange = { onUpdateTone(it, selectedClip.contrast) },
                valueRange = -0.5f..0.5f
            )
            Text("Contrast: ${(selectedClip.contrast * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Slider(
                value = selectedClip.contrast,
                onValueChange = { onUpdateTone(selectedClip.brightness, it) },
                valueRange = 0.7f..1.4f
            )

            Text("Selected Clip Backdrop Blur: ${selectedClip.backdropBlur.toInt()} dp", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
            Slider(
                value = selectedClip.backdropBlur,
                onValueChange = onUpdateClipBackdropBlur,
                valueRange = 0f..25f,
                steps = 25,
                colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan)
            )

            OutlinedButton(
                onClick = { onApplyFilterToAll(selectedClip.filter) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Apply '${selectedClip.filter.label}' to All Clips")
            }
        }

        Spacer(Modifier.height(4.dp))
        Text("Global Scene Depth & Backdrop Blur", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
        Text("Global Backdrop Blur: ${globalBackdropBlur.toInt()} dp", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
        Slider(
            value = globalBackdropBlur,
            onValueChange = { onUpdateGlobalBackdropBlur(it, backdropBlurMode) },
            valueRange = 0f..30f,
            steps = 30,
            colors = SliderDefaults.colors(thumbColor = BreakingAmber, activeTrackColor = BreakingAmber)
        )

        Text("Backdrop Blur Animation Mode", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            items(LayerBlurMode.entries) { mode ->
                FilterChip(
                    selected = backdropBlurMode == mode,
                    onClick = { onUpdateGlobalBackdropBlur(globalBackdropBlur, mode) },
                    label = { Text(mode.name.lowercase().replace('_', ' ')) }
                )
            }
        }
    }
}

@Composable
fun ExportModalDialog(
    exportState: ExportUiState,
    defaultResolution: ExportResolution,
    onStartExport: (ExportResolution) -> Unit,
    onCancelExport: () -> Unit,
    onDismiss: () -> Unit,
    onPlayVideo: (android.net.Uri?, java.io.File) -> Unit,
    onShareVideo: (android.net.Uri?, java.io.File) -> Unit
) {
    var chosenResolution by remember(defaultResolution) { mutableStateOf(defaultResolution) }

    AlertDialog(
        onDismissRequest = {
            if (exportState !is ExportUiState.Running) onDismiss()
        },
        containerColor = StudioSurface,
        title = {
            Text(
                text = when (exportState) {
                    is ExportUiState.Idle -> "Fast News MP4 Export"
                    is ExportUiState.Running -> "Rendering News Video..."
                    is ExportUiState.Success -> "Video Saved to Gallery!"
                    is ExportUiState.Error -> "Export Issue"
                },
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
        },
        text = {
            when (exportState) {
                is ExportUiState.Idle -> {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Hardware GPU accelerated export. 480p Turbo & 720p HD save ultra-fast on 1GB-2GB RAM phones.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        ExportResolution.entries.forEach { res ->
                            val selected = chosenResolution == res
                            Surface(
                                color = if (selected) NewsCrimson.copy(alpha = 0.16f) else StudioSurfaceElevated,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (selected) NewsCrimson else StudioOutline),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { chosenResolution = res }
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(res.label, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                        Text("${res.fps} fps • Hardware H.264 + AAC", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(if (selected) NewsCrimson else StudioBlack)
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(res.badge, style = MaterialTheme.typography.labelSmall, color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
                is ExportUiState.Running -> {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        LinearProgressIndicator(
                            progress = { exportState.progress.progress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = NewsCrimson,
                            trackColor = StudioSurfaceElevated
                        )
                        Text(
                            text = exportState.progress.stage,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BroadcastCyan
                        )
                    }
                }
                is ExportUiState.Success -> {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = EmeraldReady)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Rendered in ${String.format("%.1f", exportState.result.elapsedMs / 1000f)}s",
                                style = MaterialTheme.typography.titleMedium,
                                color = EmeraldReady
                            )
                        }
                        Text(
                            text = "Saved as Movies/NewsCut/${exportState.result.fileName}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        OutlinedButton(
                            onClick = { onPlayVideo(exportState.result.galleryUri, exportState.result.cacheFile) },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Play Exported Video")
                        }
                    }
                }
                is ExportUiState.Error -> {
                    Text(exportState.message, color = NewsCrimson, style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        confirmButton = {
            when (exportState) {
                is ExportUiState.Idle -> {
                    Button(
                        onClick = { onStartExport(chosenResolution) },
                        colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                        modifier = Modifier.testTag("confirm_export_button")
                    ) {
                        Text("Render MP4")
                    }
                }
                is ExportUiState.Running -> {
                    TextButton(onClick = onCancelExport) { Text("Cancel", color = NewsCrimson) }
                }
                is ExportUiState.Success -> {
                    Button(
                        onClick = { onShareVideo(exportState.result.galleryUri, exportState.result.cacheFile) },
                        colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Share Video")
                    }
                }
                is ExportUiState.Error -> {
                    Button(onClick = onDismiss) { Text("Close") }
                }
            }
        },
        dismissButton = {
            if (exportState is ExportUiState.Idle || exportState is ExportUiState.Success) {
                TextButton(onClick = onDismiss) { Text("Done") }
            }
        }
    )
}

@Composable
fun VisualModeSwitcherSection(
    selectedMode: AutoVisualMode,
    onSelectMode: (AutoVisualMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = StudioSurface,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.40f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(
                        imageVector = Icons.Default.Style,
                        contentDescription = null,
                        tint = BroadcastCyan,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "দৃশ্য মোড (এক ট্যাপে রিপ্লেস)",
                        style = MaterialTheme.typography.titleSmall,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Surface(
                    color = BroadcastCyan.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text(
                        text = selectedMode.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = BroadcastCyan,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Text(
                text = "যেকোনো মোডে ট্যাপ করলে আগের দৃশ্য বদলে সেই মোডে অটো তৈরি হবে (সংখ্যা স্ক্রিপ্টের মতোই দেখাবে)",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )

            val rows = AutoVisualMode.entries.chunked(2)
            rows.forEach { pair ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    pair.forEach { mode ->
                        val isSelected = selectedMode == mode
                        val accentColor = when (mode) {
                            AutoVisualMode.STICKER_TEXT -> NewsCrimson
                            AutoVisualMode.PURE_VECTOR -> EmeraldReady
                            AutoVisualMode.ANIMATION_2D -> BreakingAmber
                            AutoVisualMode.SVG_SCENE -> BroadcastCyan
                            AutoVisualMode.VECTOR_STICKER_TEXT -> MaterialTheme.colorScheme.tertiary
                            AutoVisualMode.SMART_ALL_MIX -> MaterialTheme.colorScheme.primary
                            AutoVisualMode.FACT_DOC_CINEMA -> Color(0xFF2EF2A7)
                            AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> Color(0xFF38BDF8)
                        }
                        val subLabel = when (mode) {
                            AutoVisualMode.STICKER_TEXT -> "কার্ড ও টেক্সট"
                            AutoVisualMode.PURE_VECTOR -> "শুধু ২ডি ভেক্টর"
                            AutoVisualMode.ANIMATION_2D -> "২ডি মোশন দৃশ্য"
                            AutoVisualMode.SVG_SCENE -> "স্কেলেবল SVG পাথ"
                            AutoVisualMode.VECTOR_STICKER_TEXT -> "ভেক্টর+কার্ড+টেক্সট"
                            AutoVisualMode.SMART_ALL_MIX -> "অটো ২ডি+ভেক্টর+SVG"
                            AutoVisualMode.FACT_DOC_CINEMA -> "ডকুমেন্টারি • স্টিকার ছাড়া"
                            AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> "শুধু নিজস্ব ছবি/PNG"
                        }
                        val icon = when (mode) {
                            AutoVisualMode.STICKER_TEXT -> Icons.Default.Subtitles
                            AutoVisualMode.PURE_VECTOR -> Icons.Default.Tune
                            AutoVisualMode.ANIMATION_2D -> Icons.Default.Animation
                            AutoVisualMode.SVG_SCENE -> Icons.Default.AutoAwesome
                            AutoVisualMode.VECTOR_STICKER_TEXT -> Icons.Default.Layers
                            AutoVisualMode.SMART_ALL_MIX -> Icons.Default.AutoFixHigh
                            AutoVisualMode.FACT_DOC_CINEMA -> Icons.Default.MovieCreation
                            AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> Icons.Default.Image
                        }
                        Surface(
                            onClick = { onSelectMode(mode) },
                            color = if (isSelected) accentColor.copy(alpha = 0.18f) else StudioSurfaceElevated,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) accentColor else StudioOutline
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("visual_mode_${mode.name.lowercase()}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = mode.bnLabel,
                                    tint = if (isSelected) accentColor else TextSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = mode.bnLabel,
                                        style = MaterialTheme.typography.labelMedium.copy(
                                            fontSize = 11.5.sp,
                                            lineHeight = 14.sp
                                        ),
                                        color = if (isSelected) TextPrimary else TextPrimary.copy(alpha = 0.9f),
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = subLabel,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 10.sp,
                                            lineHeight = 12.sp
                                        ),
                                        color = if (isSelected) accentColor else TextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Selected",
                                        tint = accentColor,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                        }
                    }
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

