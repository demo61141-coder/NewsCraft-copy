package com.example.ui

import android.graphics.Bitmap
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.engine.BitmapLoader
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.StickerMotion
import com.example.model.parseCustomAssetTags
import com.example.ui.theme.BreakingAmber
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.NewsCrimson
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioOutline
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.StudioSurfaceHighest
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
private fun rememberVaultThumbnail(
    bitmapLoader: BitmapLoader,
    uriStr: String?,
    maxDim: Int = 200
): Bitmap? {
    val state by produceState<Bitmap?>(initialValue = null, uriStr, maxDim) {
        if (uriStr.isNullOrBlank()) {
            value = null
            return@produceState
        }
        value = withContext(Dispatchers.IO) {
            bitmapLoader.loadBitmap(uriStr, targetMaxDim = maxDim)
        }
    }
    return state
}

@Composable
private fun roleAccentColor(role: CustomAssetRole): Color = when (role) {
    CustomAssetRole.LOGO_BADGE -> BroadcastCyan
    CustomAssetRole.PERSON_PORTRAIT -> BreakingAmber
    CustomAssetRole.BACKGROUND_SCENE -> NewsCrimson
}

@Composable
private fun roleIcon(role: CustomAssetRole) = when (role) {
    CustomAssetRole.LOGO_BADGE -> Icons.Default.Verified
    CustomAssetRole.PERSON_PORTRAIT -> Icons.Default.Person
    CustomAssetRole.BACKGROUND_SCENE -> Icons.Default.Image
}

/**
 * Compact offline "My Tagged Photos & Logos" vault card shown directly in the Stickers tool tab.
 * Tapping an item inserts it at the playhead; adding tags makes it auto-appear during SRT/JSON edits.
 */
@Composable
fun CustomAssetVaultStrip(
    customAssets: List<CustomTaggedAsset>,
    bitmapLoader: BitmapLoader,
    autoMatchCustomOnFootage: Boolean = true,
    onToggleAutoMatchCustom: (Boolean) -> Unit = {},
    onAddClick: () -> Unit,
    onManageAllClick: () -> Unit,
    onInsertAsset: (CustomTaggedAsset) -> Unit,
    onEditAsset: (CustomTaggedAsset) -> Unit,
    onGenerateCustomOnlyClick: (() -> Unit)? = null
) {
    Surface(
        color = StudioSurfaceElevated,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.45f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("custom_asset_vault_card")
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        listOf(
                            BreakingAmber.copy(alpha = 0.08f),
                            StudioSurfaceElevated,
                            BroadcastCyan.copy(alpha = 0.05f)
                        )
                    )
                )
                .padding(12.dp),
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
                        imageVector = Icons.Default.Badge,
                        contentDescription = null,
                        tint = BreakingAmber,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "নিজস্ব ছবি ও লোগো (${customAssets.size})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (customAssets.isNotEmpty()) {
                    TextButton(
                        onClick = onManageAllClick,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.testTag("open_custom_vault_button")
                    ) {
                        Text("সব ম্যানেজ", color = BroadcastCyan, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }

            Text(
                text = "দল, প্রতিষ্ঠান বা ব্যক্তির ছবি যোগ করে ট্যাগ দিন — অফলাইনে ফোনে সেভ থাকবে এবং ট্যাগ মিললেই ভিডিওতে বসবে।",
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )

            Surface(
                color = StudioSurface.copy(alpha = 0.85f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(
                    1.dp,
                    if (autoMatchCustomOnFootage) BroadcastCyan.copy(alpha = 0.55f) else StudioOutline.copy(alpha = 0.5f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    ) {
                        Text(
                            text = "ট্যাগ মিললে ফুটেজে অটো বসবে",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = if (autoMatchCustomOnFootage) {
                                "ON • ফটো/ভিডিও ফুটেজে ট্যাগ মিললে নিজস্ব লোগো/ছবি অটো বসবে"
                            } else {
                                "OFF • ফুটেজে অটো বসবে না (শুধু ট্যাপ করে ম্যানুয়ালি যোগ করা যাবে)"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (autoMatchCustomOnFootage) BroadcastCyan else TextSecondary
                        )
                    }
                    Switch(
                        checked = autoMatchCustomOnFootage,
                        onCheckedChange = onToggleAutoMatchCustom,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = StudioBlack,
                            checkedTrackColor = BroadcastCyan
                        ),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("vault_auto_match_custom_switch")
                    )
                }
            }

            if (customAssets.isEmpty()) {
                Surface(
                    color = StudioSurface.copy(alpha = 0.72f),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, StudioOutline.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(BreakingAmber.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.AddPhotoAlternate,
                                contentDescription = null,
                                tint = BreakingAmber,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(
                            text = "উদাহরণ: লোগো আপলোড করে ট্যাগ দিন \"বিএনপি, বিএমপি, BNP\" অথবা ব্যক্তির নাম ও পদবি।",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            } else {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(customAssets.take(16), key = { it.id }) { asset ->
                        CustomAssetMiniCard(
                            asset = asset,
                            bitmapLoader = bitmapLoader,
                            onInsert = { onInsertAsset(asset) },
                            onEdit = { onEditAsset(asset) }
                        )
                    }
                }
            }

            Button(
                onClick = onAddClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = BreakingAmber,
                    contentColor = StudioBlack
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("add_custom_asset_button")
            ) {
                Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "+ নতুন ছবি / লোগো ট্যাগ করুন",
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }

            if (customAssets.isNotEmpty() && onGenerateCustomOnlyClick != null) {
                OutlinedButton(
                    onClick = onGenerateCustomOnlyClick,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.2.dp, BroadcastCyan.copy(alpha = 0.78f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("vault_generate_custom_only_button")
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "শুধু আমার আপলোড এলিমেন্ট দিয়ে ভিডিও বানান",
                        color = BroadcastCyan,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun CustomAssetMiniCard(
    asset: CustomTaggedAsset,
    bitmapLoader: BitmapLoader,
    onInsert: () -> Unit,
    onEdit: () -> Unit
) {
    val thumb = rememberVaultThumbnail(bitmapLoader, asset.imageUri, maxDim = 180)
    val accent = roleAccentColor(asset.role)
    Surface(
        color = StudioSurface,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(
            width = 1.dp,
            color = if (asset.enabled) accent.copy(alpha = 0.55f) else StudioOutline.copy(alpha = 0.4f)
        ),
        modifier = Modifier
            .width(108.dp)
            .alpha(if (asset.enabled) 1f else 0.55f)
            .clickable(onClick = onInsert)
            .testTag("custom_asset_card_${asset.id}")
    ) {
        Column(modifier = Modifier.padding(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(68.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(StudioBlack),
                contentAlignment = Alignment.Center
            ) {
                if (thumb != null && !thumb.isRecycled) {
                    Image(
                        bitmap = thumb.asImageBitmap(),
                        contentDescription = asset.name,
                        contentScale = if (asset.role == CustomAssetRole.LOGO_BADGE) {
                            ContentScale.Fit
                        } else {
                            ContentScale.Crop
                        },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(if (asset.role == CustomAssetRole.LOGO_BADGE) 4.dp else 0.dp)
                    )
                } else {
                    Icon(
                        imageVector = roleIcon(asset.role),
                        contentDescription = asset.name,
                        tint = accent.copy(alpha = 0.7f),
                        modifier = Modifier.size(26.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(3.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(accent.copy(alpha = 0.9f))
                        .padding(horizontal = 4.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = asset.role.bnLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (asset.role == CustomAssetRole.BACKGROUND_SCENE) Color.White else StudioBlack,
                        maxLines = 1
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(3.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(StudioBlack.copy(alpha = 0.78f))
                        .padding(horizontal = 4.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = "${(asset.defaultScale * 100).toInt()}%",
                        style = MaterialTheme.typography.labelSmall,
                        color = BroadcastCyan,
                        maxLines = 1
                    )
                }
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(2.dp)
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(StudioBlack.copy(alpha = 0.72f))
                        .clickable(onClick = onEdit),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit ${asset.name}",
                        tint = TextPrimary,
                        modifier = Modifier.size(13.dp)
                    )
                }
            }
            Text(
                text = asset.name,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = asset.tags.take(3).joinToString(", "),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Full searchable manager dialog for all offline tagged logos, person portraits, and backdrop photos.
 */
@Composable
fun CustomAssetVaultManagerDialog(
    customAssets: List<CustomTaggedAsset>,
    bitmapLoader: BitmapLoader,
    onDismiss: () -> Unit,
    onAddClick: () -> Unit,
    onEditAsset: (CustomTaggedAsset) -> Unit,
    onToggleEnabled: (CustomTaggedAsset) -> Unit,
    onDeleteAsset: (CustomTaggedAsset) -> Unit,
    onInsertAsset: (CustomTaggedAsset) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var roleFilter by remember { mutableStateOf<CustomAssetRole?>(null) }

    val visibleAssets = remember(customAssets, query, roleFilter) {
        val q = query.trim()
        customAssets.filter { asset ->
            val roleOk = roleFilter == null || asset.role == roleFilter
            val queryOk = q.isEmpty() ||
                asset.name.contains(q, ignoreCase = true) ||
                asset.subtitle.contains(q, ignoreCase = true) ||
                asset.tags.any { it.contains(q, ignoreCase = true) }
            roleOk && queryOk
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
                .fillMaxWidth(0.95f)
                .heightIn(max = 640.dp)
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
                            text = "নিজস্ব অ্যাসেট ভল্ট (${customAssets.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = "অফলাইনে ফোনেই সেভ — ট্যাপ করে টাইমলাইনে বসান",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextPrimary)
                    }
                }

                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("নাম বা ট্যাগ খুঁজুন (যেমন: বিএনপি, BNP)") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_vault_search_input")
                )

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item {
                        FilterChip(
                            selected = roleFilter == null,
                            onClick = { roleFilter = null },
                            label = { Text("সব (${customAssets.size})") }
                        )
                    }
                    items(CustomAssetRole.entries) { role ->
                        val count = customAssets.count { it.role == role }
                        val accent = roleAccentColor(role)
                        FilterChip(
                            selected = roleFilter == role,
                            onClick = { roleFilter = if (roleFilter == role) null else role },
                            label = { Text("${role.bnLabel} ($count)") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = accent,
                                selectedLabelColor = if (role == CustomAssetRole.BACKGROUND_SCENE) Color.White else StudioBlack
                            )
                        )
                    }
                }

                if (visibleAssets.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false)
                            .height(140.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "কোনো ট্যাগ করা ছবি পাওয়া যায়নি। নিচে থেকে নতুন যোগ করুন।",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f, fill = false)
                    ) {
                        items(visibleAssets, key = { it.id }) { asset ->
                            val thumb = rememberVaultThumbnail(bitmapLoader, asset.imageUri, maxDim = 180)
                            val accent = roleAccentColor(asset.role)
                            Surface(
                                color = StudioSurfaceElevated,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, if (asset.enabled) accent.copy(alpha = 0.4f) else StudioOutline.copy(alpha = 0.35f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onInsertAsset(asset)
                                        onDismiss()
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(58.dp)
                                            .clip(RoundedCornerShape(9.dp))
                                            .background(StudioBlack),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (thumb != null && !thumb.isRecycled) {
                                            Image(
                                                bitmap = thumb.asImageBitmap(),
                                                contentDescription = asset.name,
                                                contentScale = if (asset.role == CustomAssetRole.LOGO_BADGE) ContentScale.Fit else ContentScale.Crop,
                                                modifier = Modifier
                                                    .fillMaxSize()
                                                    .padding(if (asset.role == CustomAssetRole.LOGO_BADGE) 4.dp else 0.dp)
                                            )
                                        } else {
                                            Icon(roleIcon(asset.role), contentDescription = null, tint = accent)
                                        }
                                    }
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.spacedBy(2.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = asset.name,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f, fill = false)
                                            )
                                            Surface(
                                                color = accent.copy(alpha = 0.18f),
                                                shape = RoundedCornerShape(4.dp)
                                            ) {
                                                Text(
                                                    text = asset.role.bnLabel,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = accent,
                                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                                )
                                            }
                                        }
                                        if (asset.subtitle.isNotBlank()) {
                                            Text(
                                                text = asset.subtitle,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = BreakingAmber,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Text(
                                            text = "ট্যাগ: ${asset.tags.joinToString(", ")}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextSecondary,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Switch(
                                            checked = asset.enabled,
                                            onCheckedChange = { onToggleEnabled(asset) },
                                            colors = SwitchDefaults.colors(checkedTrackColor = BroadcastCyan)
                                        )
                                        Row {
                                            IconButton(
                                                onClick = { onEditAsset(asset) },
                                                modifier = Modifier.size(36.dp)
                                            ) {
                                                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = TextPrimary, modifier = Modifier.size(18.dp))
                                            }
                                            IconButton(
                                                onClick = { onDeleteAsset(asset) },
                                                modifier = Modifier.size(36.dp)
                                            ) {
                                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = NewsCrimson, modifier = Modifier.size(18.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Button(
                    onClick = onAddClick,
                    colors = ButtonDefaults.buttonColors(containerColor = BreakingAmber, contentColor = StudioBlack),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.AddPhotoAlternate, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("+ নতুন ছবি / লোগো যোগ করুন", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

private val selectableCustomMotions = listOf(
    StickerMotion.POP_SPRING to "পপ স্প্রিং",
    StickerMotion.PULSE to "পালস",
    StickerMotion.FLOAT to "ফ্লোট",
    StickerMotion.ZOOM_SLAM to "জুম স্ল্যাম",
    StickerMotion.BOUNCE to "বাউন্স",
    StickerMotion.FLY_ACROSS to "স্লাইড ইন",
    StickerMotion.GLIDE_RISE to "রাইজ আপ"
)

/**
 * Add or edit a tagged photo/logo using the zero-permission Android Photo Picker.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CustomAssetEditorDialog(
    initialAsset: CustomTaggedAsset?,
    bitmapLoader: BitmapLoader,
    onDismiss: () -> Unit,
    onSave: (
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
    onDelete: ((CustomTaggedAsset) -> Unit)? = null
) {
    val context = LocalContext.current
    var pickedUri by remember(initialAsset?.id) { mutableStateOf<Uri?>(null) }
    var name by remember(initialAsset?.id) { mutableStateOf(initialAsset?.name ?: "") }
    var subtitle by remember(initialAsset?.id) { mutableStateOf(initialAsset?.subtitle ?: "") }
    var role by remember(initialAsset?.id) { mutableStateOf(initialAsset?.role ?: CustomAssetRole.LOGO_BADGE) }
    var rawTags by remember(initialAsset?.id) { mutableStateOf(initialAsset?.tags?.joinToString(", ") ?: "") }
    var motion by remember(initialAsset?.id) { mutableStateOf(initialAsset?.preferredMotion ?: StickerMotion.POP_SPRING) }
    var enabled by remember(initialAsset?.id) { mutableStateOf(initialAsset?.enabled ?: true) }
    var defaultScale by remember(initialAsset?.id) {
        mutableFloatStateOf((initialAsset?.defaultScale ?: 1.45f).coerceIn(0.40f, 3.20f))
    }
    var isSaving by remember { mutableStateOf(false) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            pickedUri = uri
        }
    }

    val previewUriStr = pickedUri?.toString() ?: initialAsset?.imageUri
    val previewBitmap = rememberVaultThumbnail(bitmapLoader, previewUriStr, maxDim = 360)
    val parsedTags = remember(rawTags) { parseCustomAssetTags(rawTags) }
    val canSave = !isSaving && !previewUriStr.isNullOrBlank() && name.trim().length >= 2

    Dialog(
        onDismissRequest = { if (!isSaving) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = StudioSurface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, StudioOutline),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .heightIn(max = 680.dp)
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (initialAsset == null) "নতুন ছবি / লোগো যোগ করুন" else "অ্যাসেট এডিট করুন",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    IconButton(onClick = { if (!isSaving) onDismiss() }) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextPrimary)
                    }
                }

                // Image Picker Preview Box
                Surface(
                    color = StudioBlack,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.5.dp, roleAccentColor(role).copy(alpha = 0.65f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(148.dp)
                        .clickable {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                            )
                        }
                        .testTag("pick_custom_asset_image_box")
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        if (previewBitmap != null && !previewBitmap.isRecycled) {
                            Image(
                                bitmap = previewBitmap.asImageBitmap(),
                                contentDescription = name.ifBlank { "Selected image" },
                                contentScale = if (role == CustomAssetRole.LOGO_BADGE) ContentScale.Fit else ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(if (role == CustomAssetRole.LOGO_BADGE) 10.dp else 0.dp)
                            )
                            Surface(
                                color = StudioBlack.copy(alpha = 0.72f),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = "ছবি বদলান",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        } else {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AddPhotoAlternate,
                                    contentDescription = "Pick image",
                                    tint = BreakingAmber,
                                    modifier = Modifier.size(36.dp)
                                )
                                Text(
                                    text = "গ্যালারি থেকে ছবি বা PNG লোগো বাছাই করুন",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "কোনো স্টোরেজ পারমিশন লাগবে না",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                }

                // Role Selector
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "ভিডিওতে কীভাবে দেখাবে?",
                        style = MaterialTheme.typography.labelLarge,
                        color = TextPrimary
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CustomAssetRole.entries.forEach { option ->
                            val selected = role == option
                            val accent = roleAccentColor(option)
                            FilterChip(
                                selected = selected,
                                onClick = { role = option },
                                label = { Text(option.bnLabel, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = accent,
                                    selectedLabelColor = if (option == CustomAssetRole.BACKGROUND_SCENE) Color.White else StudioBlack
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("custom_asset_role_${option.name.lowercase()}")
                            )
                        }
                    }
                    Text(
                        text = role.bnHint,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }

                // Name Input
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("নাম *") },
                    placeholder = {
                        Text(
                            when (role) {
                                CustomAssetRole.LOGO_BADGE -> "যেমন: বিএনপি / বাংলাদেশ সরকার"
                                CustomAssetRole.PERSON_PORTRAIT -> "যেমন: তারেক রহমান / ড. শফিকুর রহমান"
                                CustomAssetRole.BACKGROUND_SCENE -> "যেমন: জাতীয় সংসদ ভবন"
                            }
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("custom_asset_name_input")
                )

                // Optional Subtitle / Designation
                if (role != CustomAssetRole.BACKGROUND_SCENE) {
                    OutlinedTextField(
                        value = subtitle,
                        onValueChange = { subtitle = it },
                        label = { Text("পদবি / ক্যাপশন (ঐচ্ছিক)") },
                        placeholder = { Text("যেমন: চেয়ারম্যান, বিএনপি") },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_asset_subtitle_input")
                    )
                }

                // Trigger Tags Input
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    OutlinedTextField(
                        value = rawTags,
                        onValueChange = { rawTags = it },
                        label = { Text("কীওয়ার্ড ট্যাগ (কমা দিয়ে আলাদা করুন)") },
                        placeholder = { Text("যেমন: বিএনপি, বিএমপি, BNP, ধানের শীষ") },
                        supportingText = {
                            Text("ভয়েস-টু-টেক্সটের সম্ভাব্য বানানসহ লিখুন — যেকোনো একটি মিললেই অটো বসবে।")
                        },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_asset_tags_input")
                    )
                    if (parsedTags.isNotEmpty()) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            parsedTags.forEach { tag ->
                                Surface(
                                    color = StudioSurfaceHighest,
                                    shape = RoundedCornerShape(16.dp),
                                    border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.45f))
                                ) {
                                    Text(
                                        text = "# $tag",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = BroadcastCyan,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Display Size Control (for Logo & Person)
                if (role != CustomAssetRole.BACKGROUND_SCENE) {
                    Surface(
                        color = StudioSurfaceElevated,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.45f)),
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
                                    text = "ভিডিওতে সাইজ (বড় / ছোট করুন)",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "${(defaultScale * 100).toInt()}%",
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = BroadcastCyan
                                )
                            }
                            Slider(
                                value = defaultScale,
                                onValueChange = { defaultScale = it },
                                valueRange = 0.40f..3.20f,
                                colors = SliderDefaults.colors(
                                    thumbColor = BroadcastCyan,
                                    activeTrackColor = BroadcastCyan
                                ),
                                modifier = Modifier.testTag("custom_asset_scale_slider")
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                listOf(
                                    0.80f to "ছোট",
                                    1.45f to "মাঝারি",
                                    2.05f to "বড়",
                                    2.75f to "ফুল"
                                ).forEach { (presetVal, presetLabel) ->
                                    val isNear = kotlin.math.abs(defaultScale - presetVal) < 0.12f
                                    FilterChip(
                                        selected = isNear,
                                        onClick = { defaultScale = presetVal },
                                        label = { Text(presetLabel, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = BroadcastCyan,
                                            selectedLabelColor = StudioBlack
                                        ),
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "অ্যানিমেশন স্টাইল",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextPrimary
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(selectableCustomMotions) { (m, label) ->
                                FilterChip(
                                    selected = motion == m,
                                    onClick = { motion = m },
                                    label = { Text(label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BroadcastCyan,
                                        selectedLabelColor = StudioBlack
                                    )
                                )
                            }
                        }
                    }
                }

                // Enable auto-detect switch
                Surface(
                    color = StudioSurfaceElevated,
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "অটো-এডিটে স্বয়ংক্রিয় ব্যবহার",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "চালু থাকলে ট্যাগ মিললেই অটো মোশন গ্রাফিক্সের আগে বসবে",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                        Switch(
                            checked = enabled,
                            onCheckedChange = { enabled = it },
                            colors = SwitchDefaults.colors(checkedTrackColor = BroadcastCyan)
                        )
                    }
                }

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (initialAsset != null && onDelete != null) {
                        OutlinedButton(
                            onClick = {
                                onDelete(initialAsset)
                                onDismiss()
                            },
                            border = BorderStroke(1.dp, NewsCrimson),
                            shape = RoundedCornerShape(10.dp),
                            enabled = !isSaving
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = NewsCrimson, modifier = Modifier.size(18.dp))
                        }
                    }
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(10.dp),
                        enabled = !isSaving,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("বাতিল")
                    }
                    Button(
                        onClick = {
                            isSaving = true
                            onSave(
                                initialAsset?.id,
                                pickedUri,
                                initialAsset?.imageUri,
                                name,
                                subtitle,
                                role,
                                rawTags,
                                motion,
                                enabled,
                                defaultScale
                            ) { ok ->
                                isSaving = false
                                if (ok) {
                                    Toast.makeText(context, "\"${name.trim()}\" অফলাইনে সেভ হয়েছে!", Toast.LENGTH_SHORT).show()
                                    onDismiss()
                                } else {
                                    Toast.makeText(context, "ছবি সেভ করা যায়নি। আবার চেষ্টা করুন।", Toast.LENGTH_SHORT).show()
                                }
                            }
                        },
                        enabled = canSave,
                        colors = ButtonDefaults.buttonColors(containerColor = BreakingAmber, contentColor = StudioBlack),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1.4f)
                            .testTag("save_custom_asset_button")
                    ) {
                        Text(if (isSaving) "সেভ হচ্ছে..." else "সেভ করুন", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
