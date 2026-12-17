package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.StudioSettings
import com.example.model.AspectRatioOption
import com.example.model.ExportResolution
import com.example.model.LowerThirdStyle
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

@Composable
fun StudioSettingsDialog(
    settings: StudioSettings,
    onUpdateGlobalNewsOverlay: (
        masterEnabled: Boolean,
        headlineBoxEnabled: Boolean,
        breakingBoxEnabled: Boolean,
        tickerEnabled: Boolean,
        lowerThirdStyle: LowerThirdStyle,
        applyStyleToAll: Boolean
    ) -> Unit,
    onUpdateGlobalNewsTexts: (
        breakingBadgeText: String,
        headlineText: String,
        tickerText: String
    ) -> Unit = { _, _, _ -> },
    onSelectDefaultAspectRatio: (AspectRatioOption) -> Unit,
    onSelectDefaultResolution: (ExportResolution) -> Unit,
    onPickDefaultLogo: () -> Unit,
    onToggleAutoMatchCustomAssets: (Boolean) -> Unit = {},
    onDismiss: () -> Unit
) {
    var breakingDraft by remember(settings.globalBreakingBadgeText) {
        mutableStateOf(settings.globalBreakingBadgeText)
    }
    var headlineDraft by remember(settings.globalHeadlineText) {
        mutableStateOf(settings.globalHeadlineText)
    }
    var tickerDraft by remember(settings.globalTickerText) {
        mutableStateOf(settings.globalTickerText)
    }
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = StudioSurface,
            shape = RoundedCornerShape(22.dp),
            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.45f)),
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .widthIn(max = 560.dp)
                .heightIn(max = 760.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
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
                            imageVector = Icons.Default.Settings,
                            contentDescription = null,
                            tint = BroadcastCyan,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Studio Settings • সেটিংস",
                                style = MaterialTheme.typography.titleLarge,
                                color = TextPrimary
                            )
                            Text(
                                text = "Global controls applied to ALL projects",
                                style = MaterialTheme.typography.labelSmall,
                                color = BroadcastCyan
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close Settings", tint = TextSecondary)
                    }
                }

                Spacer(Modifier.height(10.dp))

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // 1. Global News Overlays Master Card
                    Surface(
                        color = StudioSurfaceElevated,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            1.dp,
                            if (settings.globalNewsOverlayEnabled) EmeraldReady.copy(alpha = 0.55f) else NewsCrimson.copy(alpha = 0.45f)
                        )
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
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Newspaper,
                                        contentDescription = null,
                                        tint = if (settings.globalNewsOverlayEnabled) EmeraldReady else TextSecondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Column {
                                        Text(
                                            text = "নিউজ হেডলাইন ও ব্রেকিং বক্স (সব প্রজেক্ট)",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = TextPrimary
                                        )
                                        Text(
                                            text = if (settings.globalNewsOverlayEnabled) {
                                                "ON • সব প্রজেক্টে চালু আছে (টেক্সট লিখলে স্ক্রল ও ব্রেকিং দেখাবে)"
                                            } else {
                                                "OFF • সব প্রজেক্টে বন্ধ আছে (কোনো প্রজেক্টে দেখাবে না)"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (settings.globalNewsOverlayEnabled) EmeraldReady else BreakingAmber
                                        )
                                    }
                                }
                                Switch(
                                    checked = settings.globalNewsOverlayEnabled,
                                    onCheckedChange = { enabled ->
                                        onUpdateGlobalNewsOverlay(
                                            enabled,
                                            settings.globalHeadlineBoxEnabled,
                                            settings.globalBreakingBoxEnabled,
                                            settings.globalTickerEnabled,
                                            settings.globalLowerThirdStyle,
                                            settings.globalApplyStyleToAll
                                        )
                                    },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = StudioBlack,
                                        checkedTrackColor = EmeraldReady
                                    ),
                                    modifier = Modifier.testTag("settings_global_news_overlay_switch")
                                )
                            }

                            HorizontalDivider(color = StudioOutline.copy(alpha = 0.6f))

                            // Individual Global Sub-Toggles
                            GlobalSettingSwitchRow(
                                title = "হেডলাইন বক্স (Headline Box)",
                                subtitle = "ভিডিওর নিচে মূল সংবাদের হেডলাইন বা নিউজপেপার কার্ড",
                                checked = settings.globalHeadlineBoxEnabled,
                                enabled = settings.globalNewsOverlayEnabled,
                                testTagName = "settings_headline_box_switch",
                                onCheckedChange = { on ->
                                    onUpdateGlobalNewsOverlay(
                                        settings.globalNewsOverlayEnabled,
                                        on,
                                        settings.globalBreakingBoxEnabled,
                                        settings.globalTickerEnabled,
                                        settings.globalLowerThirdStyle,
                                        settings.globalApplyStyleToAll
                                    )
                                }
                            )

                            GlobalSettingSwitchRow(
                                title = "ব্রেকিং নিউজ বক্স (Breaking News Box)",
                                subtitle = "স্ক্রিনের সামনে পালসিং লাইভ / ব্রেকিং ব্যাজ বক্স",
                                checked = settings.globalBreakingBoxEnabled,
                                enabled = settings.globalNewsOverlayEnabled,
                                testTagName = "settings_breaking_box_switch",
                                onCheckedChange = { on ->
                                    onUpdateGlobalNewsOverlay(
                                        settings.globalNewsOverlayEnabled,
                                        settings.globalHeadlineBoxEnabled,
                                        on,
                                        settings.globalTickerEnabled,
                                        settings.globalLowerThirdStyle,
                                        settings.globalApplyStyleToAll
                                    )
                                }
                            )

                            GlobalSettingSwitchRow(
                                title = "স্ক্রলিং নিউজ টিকার (Scrolling Ticker)",
                                subtitle = "নিচে একটানা স্ক্রল হতে থাকা ব্রেকিং নিউজ পট্টি",
                                checked = settings.globalTickerEnabled,
                                enabled = settings.globalNewsOverlayEnabled,
                                testTagName = "settings_ticker_switch",
                                onCheckedChange = { on ->
                                    onUpdateGlobalNewsOverlay(
                                        settings.globalNewsOverlayEnabled,
                                        settings.globalHeadlineBoxEnabled,
                                        settings.globalBreakingBoxEnabled,
                                        on,
                                        settings.globalLowerThirdStyle,
                                        settings.globalApplyStyleToAll
                                    )
                                }
                            )

                            HorizontalDivider(color = StudioOutline.copy(alpha = 0.6f))

                            Text(
                                text = "হেডলাইন বক্স ডিজাইন (TV / নিউজপেপার স্টাইল)",
                                style = MaterialTheme.typography.labelLarge,
                                color = TextPrimary
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                LowerThirdStyle.entries.forEach { style ->
                                    val label = if (style == LowerThirdStyle.NEWSPAPER_CUTOUT) {
                                        "নিউজপেপার কার্ড"
                                    } else {
                                        style.label
                                    }
                                    FilterChip(
                                        selected = settings.globalLowerThirdStyle == style,
                                        enabled = settings.globalNewsOverlayEnabled,
                                        onClick = {
                                            onUpdateGlobalNewsOverlay(
                                                settings.globalNewsOverlayEnabled,
                                                settings.globalHeadlineBoxEnabled,
                                                settings.globalBreakingBoxEnabled,
                                                settings.globalTickerEnabled,
                                                style,
                                                true
                                            )
                                        },
                                        label = { Text(label, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = if (style == LowerThirdStyle.NEWSPAPER_CUTOUT) BreakingAmber else BroadcastCyan,
                                            selectedLabelColor = StudioBlack
                                        ),
                                        modifier = Modifier.testTag("settings_style_${style.name.lowercase()}")
                                    )
                                }
                            }

                            GlobalSettingSwitchRow(
                                title = "সব প্রজেক্টে এই বক্স ডিজাইন ব্যবহার করুন",
                                subtitle = "অন থাকলে পুরোনো ও নতুন সব প্রজেক্টে নির্বাচিত ডিজাইন দেখাবে",
                                checked = settings.globalApplyStyleToAll,
                                enabled = settings.globalNewsOverlayEnabled,
                                testTagName = "settings_apply_style_all_switch",
                                onCheckedChange = { applyAll ->
                                    onUpdateGlobalNewsOverlay(
                                        settings.globalNewsOverlayEnabled,
                                        settings.globalHeadlineBoxEnabled,
                                        settings.globalBreakingBoxEnabled,
                                        settings.globalTickerEnabled,
                                        settings.globalLowerThirdStyle,
                                        applyAll
                                    )
                                }
                            )

                            if (settings.globalNewsOverlayEnabled) {
                                HorizontalDivider(color = StudioOutline.copy(alpha = 0.6f))
                                Text(
                                    text = "কাস্টম নিউজ টেক্সট (লিখলে সব প্রজেক্টে দেখাবে / স্ক্রল হবে)",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = BroadcastCyan
                                )
                                OutlinedTextField(
                                    value = breakingDraft,
                                    onValueChange = {
                                        breakingDraft = it
                                        onUpdateGlobalNewsTexts(it, headlineDraft, tickerDraft)
                                    },
                                    label = { Text("ব্রেকিং নিউজ ব্যাজ (যেমন: ব্রেকিং নিউজ / LIVE)") },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("settings_global_breaking_text")
                                )
                                OutlinedTextField(
                                    value = headlineDraft,
                                    onValueChange = {
                                        headlineDraft = it
                                        onUpdateGlobalNewsTexts(breakingDraft, it, tickerDraft)
                                    },
                                    label = { Text("হেডলাইন / নিউজপেপার টেক্সট (খালি রাখলে অটো)") },
                                    maxLines = 2,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("settings_global_headline_text")
                                )
                                OutlinedTextField(
                                    value = tickerDraft,
                                    onValueChange = {
                                        tickerDraft = it
                                        onUpdateGlobalNewsTexts(breakingDraft, headlineDraft, it)
                                    },
                                    label = { Text("স্ক্রলিং ব্রেকিং টিকার টেক্সট (নিচে স্ক্রল হবে)") },
                                    maxLines = 2,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("settings_global_ticker_text")
                                )
                            }
                        }
                    }

                    // 2. Default Video Ratio, Resolution & Channel Branding
                    Surface(
                        color = StudioSurfaceElevated,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, StudioOutline)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Tune,
                                    contentDescription = null,
                                    tint = BreakingAmber,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(Modifier.width(6.dp))
                                Text(
                                    text = "ডিফল্ট ভিডিও ও ব্র্যান্ডিং সেটিংস",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary
                                )
                            }

                            Text("Default Aspect Ratio", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                AspectRatioOption.entries.forEach { ratio ->
                                    FilterChip(
                                        selected = settings.defaultAspectRatio == ratio,
                                        onClick = { onSelectDefaultAspectRatio(ratio) },
                                        label = { Text(ratio.label, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = NewsCrimson,
                                            selectedLabelColor = Color.White
                                        )
                                    )
                                }
                            }

                            Text("Default Export Resolution", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ExportResolution.entries.forEach { res ->
                                    FilterChip(
                                        selected = settings.defaultResolution == res,
                                        onClick = { onSelectDefaultResolution(res) },
                                        label = { Text(res.label, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BroadcastCyan,
                                            selectedLabelColor = StudioBlack
                                        )
                                    )
                                }
                            }

                            OutlinedButton(
                                onClick = onPickDefaultLogo,
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.6f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                            ) {
                                Text(
                                    text = if (!settings.defaultLogoUri.isNullOrBlank()) {
                                        "Change Saved Default Channel Logo"
                                    } else {
                                        "Upload Default Channel Logo (All Projects)"
                                    },
                                    color = BroadcastCyan
                                )
                            }

                            HorizontalDivider(color = StudioOutline.copy(alpha = 0.6f))

                            GlobalSettingSwitchRow(
                                title = "ফুটেজে নিজস্ব ট্যাগ-মিল এলিমেন্ট অটো বসান",
                                subtitle = "চালু থাকলে আপলোড করা ফটো/ভিডিও ফুটেজের ওপর ট্যাগ মিললে আপনার লোগো/ছবি অটো বসবে",
                                checked = settings.autoMatchCustomAssetsOnFootage,
                                enabled = true,
                                testTagName = "settings_auto_match_custom_switch",
                                onCheckedChange = onToggleAutoMatchCustomAssets
                            )
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("settings_done_button")
                ) {
                    Text("Done • সেভ ও বন্ধ করুন", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun GlobalSettingSwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    enabled: Boolean,
    testTagName: String,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(end = 10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = if (enabled) TextPrimary else TextSecondary.copy(alpha = 0.55f)
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = if (enabled) TextSecondary else TextSecondary.copy(alpha = 0.45f)
            )
        }
        Switch(
            checked = checked,
            enabled = enabled,
            onCheckedChange = onCheckedChange,
            modifier = Modifier.testTag(testTagName)
        )
    }
}
