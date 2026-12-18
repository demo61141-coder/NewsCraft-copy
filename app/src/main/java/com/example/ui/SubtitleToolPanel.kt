package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Animation
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FontDownload
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AutoVisualMode
import com.example.model.GradientAnimMode
import com.example.model.GradientPreset
import com.example.model.SubtitleAnimation
import com.example.model.SubtitleFontOption
import com.example.model.SubtitleLineMode
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.BreakingAmber
import com.example.ui.theme.NewsCrimson
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioOutline
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.StudioSurfaceHighest
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private enum class SubtitleSubTab(val label: String, val icon: ImageVector) {
    PRESETS("Presets", Icons.Default.Style),
    COLOR("Color", Icons.Default.ColorLens),
    FONT("Font", Icons.Default.FontDownload),
    STYLE("Style", Icons.Default.Tune),
    ANIMATION("Animation", Icons.Default.Animation)
}

private val textSwatches = listOf(
    0xFFFFFFFFL,
    0xFFFACC15L,
    0xFF06B6D4L,
    0xFFE11D48L,
    0xFF10B981L,
    0xFF0A0D14L
)

private val highlightSwatches = listOf(
    0xFFB81D9EL, // Signature Magenta/Purple Highlighter Pen
    0xFFE11D48L, // News Crimson
    0xFF7C3AEDL, // Violet Chat Bubble
    0xFFF59E0BL, // Breaking Amber
    0xFF06B6D4L, // Broadcast Cyan
    0xFF10B981L, // Emerald
    0xFF141820L  // Ghosted Charcoal
)

@Composable
fun SubtitleToolPanel(
    subtitles: SubtitleStyleConfig,
    visualMode: AutoVisualMode = AutoVisualMode.STICKER_TEXT,
    onUploadSrt: () -> Unit,
    onLoadSampleSrt: () -> Unit,
    onLoadSampleJson: () -> Unit = {},
    onClearSubtitles: () -> Unit,
    onSeekToCue: (Long) -> Unit,
    onSelectPreset: (SubtitlePresetStyle) -> Unit,
    onUpdateConfig: (Boolean, (SubtitleStyleConfig) -> SubtitleStyleConfig) -> Unit,
    onAutoMotionReel: () -> Unit = {},
    onSelectVisualMode: (AutoVisualMode) -> Unit = {},
    onImportTxtScript: () -> Unit = {},
    onGenerateSrtFromScript: () -> Unit = {},
    onExportSrt: () -> Unit = {},
    onOpenFootagePlanner: () -> Unit = {}
) {
    var activeSubTab by remember { mutableStateOf(SubtitleSubTab.PRESETS) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Upload .SRT + Enable Toggle Card
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, StudioOutline)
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.Subtitles,
                            contentDescription = null,
                            tint = BroadcastCyan,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Column {
                            Text(
                                text = if (subtitles.cues.isEmpty()) "SRT / JSON Timed Captions" else subtitles.fileName,
                                style = MaterialTheme.typography.titleSmall,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (subtitles.cues.isEmpty()) {
                                    "Upload .srt or .json file for styled Bengali/English captions & auto footage"
                                } else {
                                    "${subtitles.cues.size} cues active • ${subtitles.preset.label}"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = if (subtitles.cues.isEmpty()) TextSecondary else BroadcastCyan
                            )
                        }
                    }

                    if (subtitles.cues.isNotEmpty()) {
                        IconButton(onClick = onClearSubtitles, modifier = Modifier.size(32.dp)) {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Clear SRT/JSON",
                                tint = NewsCrimson,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                    Switch(
                        checked = subtitles.enabled,
                        onCheckedChange = { enabled ->
                            onUpdateConfig(true) { it.copy(enabled = enabled) }
                        }
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = onUploadSrt,
                        colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("upload_srt_button")
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (subtitles.cues.isEmpty()) "Upload .SRT / .JSON" else "Replace File", maxLines = 1)
                    }
                    if (subtitles.cues.isEmpty()) {
                        OutlinedButton(
                            onClick = onLoadSampleJson,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.6f)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("load_sample_srt_button")
                        ) {
                            Text("Sample .JSON", color = BroadcastCyan, maxLines = 1)
                        }
                    } else {
                        OutlinedButton(
                            onClick = onAutoMotionReel,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.75f)),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("srt_auto_motion_button")
                        ) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(15.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Auto Motion", color = BreakingAmber, maxLines = 1)
                        }
                    }
                }

                OutlinedButton(
                    onClick = onOpenFootagePlanner,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.1.dp, BroadcastCyan.copy(alpha = 0.8f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("subtitle_open_footage_planner_button")
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "স্ক্রিপ্ট ফুটেজ শট-লিস্ট ও ওয়েব সার্চ খুলুন",
                        color = BroadcastCyan,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onImportTxtScript,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.65f)),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("import_txt_to_srt_button")
                    ) {
                        Icon(Icons.Default.Description, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Import .TXT → SRT", color = BroadcastCyan, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                    OutlinedButton(
                        onClick = if (subtitles.cues.isEmpty()) onGenerateSrtFromScript else onExportSrt,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("export_srt_button")
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = if (subtitles.cues.isEmpty()) "Script → .SRT" else "Export .SRT",
                            color = BreakingAmber,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        VisualModeSwitcherSection(
            selectedMode = visualMode,
            onSelectMode = onSelectVisualMode
        )

        // Always-visible Quick Controls for Subtitle Size (বড়-ছোট) & Vertical Position (উপর-নিচ)
        Surface(
            color = StudioSurfaceElevated,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.35f))
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "সাইজ (বড়-ছোট): ${(subtitles.fontSizeScale * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf(
                            "S" to 0.70f,
                            "M" to 1.00f,
                            "L" to 1.35f,
                            "XL" to 1.75f
                        ).forEach { (tag, scaleVal) ->
                            val selected = kotlin.math.abs(subtitles.fontSizeScale - scaleVal) < 0.08f
                            FilterChip(
                                selected = selected,
                                onClick = { onUpdateConfig(true) { it.copy(fontSizeScale = scaleVal) } },
                                label = { Text(tag, style = MaterialTheme.typography.labelSmall, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BroadcastCyan,
                                    selectedLabelColor = StudioBlack
                                ),
                                modifier = Modifier.testTag("sub_size_quick_${tag.lowercase()}")
                            )
                        }
                    }
                }
                Slider(
                    value = subtitles.fontSizeScale.coerceIn(0.50f, 2.30f),
                    onValueChange = { s -> onUpdateConfig(false) { it.copy(fontSizeScale = s) } },
                    valueRange = 0.50f..2.30f,
                    colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan),
                    modifier = Modifier.testTag("sub_size_quick_slider")
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "উপর-নিচ পজিশন: ${(subtitles.yNorm * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf(
                            "উপরে" to 0.20f,
                            "মাঝে" to 0.50f,
                            "নিচে" to 0.78f
                        ).forEach { (label, yVal) ->
                            val selected = kotlin.math.abs(subtitles.yNorm - yVal) < 0.07f
                            FilterChip(
                                selected = selected,
                                onClick = { onUpdateConfig(true) { it.copy(yNorm = yVal) } },
                                label = { Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BreakingAmber,
                                    selectedLabelColor = StudioBlack
                                ),
                                modifier = Modifier.testTag("sub_pos_quick_${label}")
                            )
                        }
                    }
                }
                Slider(
                    value = subtitles.yNorm.coerceIn(0.08f, 0.92f),
                    onValueChange = { y -> onUpdateConfig(false) { it.copy(yNorm = y) } },
                    valueRange = 0.08f..0.92f,
                    colors = SliderDefaults.colors(thumbColor = BreakingAmber, activeTrackColor = BreakingAmber),
                    modifier = Modifier.testTag("sub_pos_quick_slider")
                )
            }
        }

        // Screenshot-style Sub-Navigation Bar: Presets | Color | Font | Style | Animation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(StudioBlack)
                .border(1.dp, StudioOutline, RoundedCornerShape(12.dp))
                .padding(vertical = 4.dp, horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SubtitleSubTab.entries.forEach { tab ->
                val selected = activeSubTab == tab
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (selected) StudioSurfaceHighest else Color.Transparent)
                        .clickable { activeSubTab = tab }
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                        .testTag("srt_subtab_${tab.name.lowercase()}"),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = tab.icon,
                        contentDescription = tab.label,
                        tint = if (selected) BroadcastCyan else TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (selected) TextPrimary else TextSecondary,
                        maxLines = 1
                    )
                }
            }
        }

        when (activeSubTab) {
            SubtitleSubTab.PRESETS -> {
                // Filter pills matching screenshot: All | Monoline | Multiline
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(SubtitleLineMode.entries) { mode ->
                        FilterChip(
                            selected = subtitles.lineMode == mode,
                            onClick = { onUpdateConfig(true) { it.copy(lineMode = mode) } },
                            label = { Text(mode.label, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color.White,
                                selectedLabelColor = StudioBlack
                            )
                        )
                    }
                }

                // 2-column preset cards matching screenshot
                val filteredPresets = when (subtitles.lineMode) {
                    SubtitleLineMode.ALL -> SubtitlePresetStyle.entries
                    SubtitleLineMode.MONOLINE -> SubtitlePresetStyle.entries.filter { !it.isMultilinePreferred }
                    SubtitleLineMode.MULTILINE -> SubtitlePresetStyle.entries.filter { it.isMultilinePreferred }
                }.ifEmpty { SubtitlePresetStyle.entries }

                filteredPresets.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEach { preset ->
                            SubtitlePresetCard(
                                preset = preset,
                                isSelected = subtitles.preset == preset,
                                onClick = { onSelectPreset(preset) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }

            SubtitleSubTab.COLOR -> {
                Text("Text Color", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                ColorSwatchRow(
                    colors = textSwatches,
                    selectedArgb = subtitles.textColorArgb,
                    onSelect = { argb -> onUpdateConfig(true) { it.copy(textColorArgb = argb) } }
                )

                Text("Highlighter / Bubble Color", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                ColorSwatchRow(
                    colors = highlightSwatches,
                    selectedArgb = subtitles.highlightColorArgb,
                    onSelect = { argb -> onUpdateConfig(true) { it.copy(highlightColorArgb = argb) } }
                )

                Text("Outline Stroke Color", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                ColorSwatchRow(
                    colors = listOf(0xFF05070BL, 0xFFFFFFFFL, 0xFFE11D48L, 0xFF1E3A8AL),
                    selectedArgb = subtitles.strokeColorArgb,
                    onSelect = { argb -> onUpdateConfig(true) { it.copy(strokeColorArgb = argb) } }
                )

                Text("Animated Text Gradient", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(GradientPreset.entries) { preset ->
                        FilterChip(
                            selected = subtitles.gradient.preset == preset,
                            onClick = {
                                onUpdateConfig(true) {
                                    it.copy(
                                        gradient = it.gradient.copy(
                                            preset = preset,
                                            applyToText = true
                                        )
                                    )
                                }
                            },
                            label = { Text(preset.label) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BroadcastCyan,
                                selectedLabelColor = StudioBlack
                            )
                        )
                    }
                }

                if (subtitles.gradient.preset != GradientPreset.NONE) {
                    Text("Gradient Animation Mode", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        GradientAnimMode.entries.forEach { anim ->
                            FilterChip(
                                selected = subtitles.gradient.animMode == anim,
                                onClick = {
                                    onUpdateConfig(true) {
                                        it.copy(gradient = it.gradient.copy(animMode = anim))
                                    }
                                },
                                label = { Text(anim.name.lowercase().replace('_', ' ')) }
                            )
                        }
                    }
                }
            }

            SubtitleSubTab.FONT -> {
                Text("Caption Font Family", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                SubtitleFontOption.entries.forEach { fontOpt ->
                    val selected = subtitles.font == fontOpt
                    Surface(
                        color = if (selected) BroadcastCyan.copy(alpha = 0.14f) else StudioSurfaceElevated,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, if (selected) BroadcastCyan else StudioOutline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onUpdateConfig(true) { it.copy(font = fontOpt) } }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(fontOpt.label, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            if (selected) {
                                Icon(Icons.Default.Check, contentDescription = "Selected", tint = BroadcastCyan, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }

            SubtitleSubTab.STYLE -> {
                Text("Text Size: ${(subtitles.fontSizeScale * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Slider(
                    value = subtitles.fontSizeScale.coerceIn(0.50f, 2.30f),
                    onValueChange = { s -> onUpdateConfig(false) { it.copy(fontSizeScale = s) } },
                    valueRange = 0.50f..2.30f,
                    colors = SliderDefaults.colors(thumbColor = BroadcastCyan, activeTrackColor = BroadcastCyan)
                )

                Text("Vertical Position: ${(subtitles.yNorm * 100).toInt()}%", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                Slider(
                    value = subtitles.yNorm.coerceIn(0.08f, 0.92f),
                    onValueChange = { y -> onUpdateConfig(false) { it.copy(yNorm = y) } },
                    valueRange = 0.08f..0.92f,
                    colors = SliderDefaults.colors(thumbColor = NewsCrimson, activeTrackColor = NewsCrimson)
                )

                Text("Line Wrapping Mode", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SubtitleLineMode.entries.forEach { mode ->
                        FilterChip(
                            selected = subtitles.lineMode == mode,
                            onClick = { onUpdateConfig(true) { it.copy(lineMode = mode) } },
                            label = { Text(mode.label) }
                        )
                    }
                }

                if (subtitles.cues.isNotEmpty()) {
                    Text("SRT Cue Timeline (Tap to Preview)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    subtitles.cues.take(40).forEach { cue ->
                        Surface(
                            color = StudioSurfaceElevated,
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, StudioOutline),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { onSeekToCue(cue.startMs + 80L) }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = formatMs(cue.startMs),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BreakingAmber
                                )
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
                    }
                }
            }

            SubtitleSubTab.ANIMATION -> {
                Text("Subtitle Entrance & Word Effects", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                SubtitleAnimation.entries.chunked(2).forEach { pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        pair.forEach { anim ->
                            val selected = subtitles.animation == anim
                            Surface(
                                color = if (selected) NewsCrimson.copy(alpha = 0.18f) else StudioSurfaceElevated,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, if (selected) NewsCrimson else StudioOutline),
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onUpdateConfig(true) { it.copy(animation = anim) } }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(anim.label, style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                                    if (selected) {
                                        Icon(Icons.Default.Check, contentDescription = null, tint = NewsCrimson, modifier = Modifier.size(16.dp))
                                    }
                                }
                            }
                        }
                        if (pair.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun SubtitlePresetCard(
    preset: SubtitlePresetStyle,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Surface(
            color = Color(0xFF181B22),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) Color.White else StudioOutline),
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onClick)
                .testTag("srt_preset_${preset.name.lowercase()}")
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                when (preset) {
                    SubtitlePresetStyle.POLITICS_WHITE_PILL -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(Color.White)
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text("নিউজ ", color = Color(0xFF0F172A), fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                            Text("রাজনীতি", color = Color(0xFF16A34A), fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                        }
                    }
                    SubtitlePresetStyle.FACT_MINT_PILL -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(9.dp))
                                .background(Color(0xFF0F141C))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("তথ্য ", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(5.dp))
                                    .background(Color(0xFF2EF2A7))
                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                            ) {
                                Text("পিল", color = Color(0xFF07130E), fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                            }
                        }
                    }
                    SubtitlePresetStyle.FACT_AMBER_PILL -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(9.dp))
                                .background(Color(0xFF141711))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("ইতিহাস ", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(5.dp))
                                    .background(Color(0xFFFBBF24))
                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                            ) {
                                Text("৭১", color = Color(0xFF141008), fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            }
                        }
                    }
                    SubtitlePresetStyle.CREAM_STORY_PILL -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFF6F3EB))
                                .padding(horizontal = 11.dp, vertical = 5.dp)
                        ) {
                            Text(
                                "গল্প কার্ড",
                                color = Color(0xFF0F7A4D),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp
                            )
                        }
                    }
                    SubtitlePresetStyle.HIGHLIGHTER_PEN -> {
                        Box(
                            modifier = Modifier
                                .rotate(-1.5f)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(preset.defaultHighlightArgb))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                "Pick a style",
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                    SubtitlePresetStyle.RANDOM_SCALE -> {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("PICK", color = Color.White, fontWeight = FontWeight.Black, fontSize = 15.sp, lineHeight = 15.sp)
                            Text("A STYLE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 10.sp, lineHeight = 11.sp)
                        }
                    }
                    SubtitlePresetStyle.CHAT_BUBBLES -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .background(Color(preset.defaultHighlightArgb))
                                .padding(horizontal = 12.dp, vertical = 5.dp)
                        ) {
                            Text("Pick a style", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                        }
                    }
                    SubtitlePresetStyle.GHOSTED -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.Black.copy(alpha = 0.85f))
                                .padding(horizontal = 10.dp, vertical = 5.dp)
                        ) {
                            Text("Pick a style", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                    SubtitlePresetStyle.CLASSIC_REVEAL -> {
                        Text(
                            "Pick a style",
                            style = TextStyle(
                                color = Color(0xFFFACC15),
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 14.sp,
                                shadow = Shadow(Color.Black, Offset(2f, 2f), 2f)
                            )
                        )
                    }
                    SubtitlePresetStyle.QUIET_HEADLINE -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFF0A0D12))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("Pick a style", color = Color.White, fontWeight = FontWeight.Medium, fontSize = 13.sp)
                        }
                    }
                    SubtitlePresetStyle.HEAVY -> {
                        Box {
                            Text(
                                "Pick a style",
                                style = TextStyle(
                                    color = Color.Black,
                                    fontWeight = FontWeight.Black,
                                    fontSize = 14.sp,
                                    drawStyle = Stroke(width = 5f, join = StrokeJoin.Round)
                                )
                            )
                            Text(
                                "Pick a style",
                                style = TextStyle(
                                    color = Color(0xFFFACC15),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 14.sp
                                )
                            )
                        }
                    }
                    SubtitlePresetStyle.MINIMAL -> {
                        Box {
                            Text(
                                "Pick a style",
                                style = TextStyle(
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    drawStyle = Stroke(width = 3.5f, join = StrokeJoin.Round)
                                )
                            )
                            Text(
                                "Pick a style",
                                style = TextStyle(
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            )
                        }
                    }
                    SubtitlePresetStyle.DOC_WORD_BOX -> {
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF0C101A))
                                .border(1.dp, BroadcastCyan.copy(alpha = 0.55f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("Pick", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFFFACC15))
                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                            ) {
                                Text("style", color = Color(0xFF0A0D14), fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                            }
                        }
                    }
                    SubtitlePresetStyle.KINETIC_NEON -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF081421))
                                .border(1.5.dp, Color(0xFF06B6D4), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("Kinetic", color = Color(0xFF38BDF8), fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }
                    }
                    SubtitlePresetStyle.MEME_IMPACT -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFFACC15))
                                .border(1.5.dp, Color.Black, RoundedCornerShape(6.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text("MEME!", color = Color(0xFF0A0D14), fontWeight = FontWeight.Black, fontSize = 13.sp)
                        }
                    }
                    SubtitlePresetStyle.ROAST_CRIMSON -> {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color(0xFFE11D48))
                                .border(1.dp, Color(0xFFFACC15), RoundedCornerShape(6.dp))
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text("ROAST", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                        }
                    }
                    SubtitlePresetStyle.DOC_YELLOW_STROKE -> {
                        Box {
                            Text(
                                "Story",
                                style = TextStyle(
                                    color = Color(preset.defaultStrokeArgb),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 15.sp,
                                    drawStyle = Stroke(width = 5.5f, join = StrokeJoin.Round)
                                )
                            )
                            Text(
                                "Story",
                                style = TextStyle(
                                    color = Color(preset.defaultTextArgb),
                                    fontWeight = FontWeight.Black,
                                    fontSize = 15.sp
                                )
                            )
                        }
                    }
                    SubtitlePresetStyle.DEFENSE_TACTICAL_BAR -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFF0A1424))
                                .border(1.dp, Color(0xFFEF4444).copy(alpha = 0.85f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("প্রতিরক্ষা ", color = Color(0xFFF8FAFC), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFFEF4444))
                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                            ) {
                                Text("এলার্ট", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            }
                        }
                    }
                    SubtitlePresetStyle.EDITORIAL_GLASS_SPLIT -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF0E1729))
                                .border(1.dp, Color(0xFF38BDF8).copy(alpha = 0.7f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("বিশ্লেষণ ", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFF38BDF8))
                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                            ) {
                                Text("২ডি", color = Color(0xFF07111F), fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            }
                        }
                    }
                    SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFF141E1C))
                                .border(1.dp, Color(0xFF334741), RoundedCornerShape(10.dp))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text("সহজ ", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(Color(0xFFF59E0B))
                                    .padding(horizontal = 5.dp, vertical = 1.dp)
                            ) {
                                Text("ব্যাখ্যা", color = Color(0xFF0D1110), fontWeight = FontWeight.ExtraBold, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }
        Text(
            text = preset.label,
            style = MaterialTheme.typography.labelMedium,
            color = if (isSelected) TextPrimary else TextSecondary,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun ColorSwatchRow(
    colors: List<Long>,
    selectedArgb: Long,
    onSelect: (Long) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(colors) { argb ->
            val selected = selectedArgb == argb
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color(argb))
                    .border(
                        width = if (selected) 3.dp else 1.dp,
                        color = if (selected) BroadcastCyan else StudioOutline,
                        shape = CircleShape
                    )
                    .clickable { onSelect(argb) },
                contentAlignment = Alignment.Center
            ) {
                if (selected) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Selected color",
                        tint = if (argb == 0xFFFFFFFFL || argb == 0xFFFACC15L) StudioBlack else Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}
