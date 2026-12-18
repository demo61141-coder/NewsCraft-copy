package com.example.ui

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.LiveTv
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.StudioSettings
import com.example.model.AspectRatioOption
import com.example.model.AutoContentStyle
import com.example.model.AutoVisualMode
import com.example.model.NewsProject
import com.example.model.NewsTemplate
import com.example.model.NewsTemplateCatalog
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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun HomeScreen(
    projects: List<NewsProject>,
    settings: StudioSettings,
    onCreateNewFromMedia: () -> Unit,
    onQuickSampleProject: () -> Unit,
    onAutoDocumentaryProject: () -> Unit,
    onEli5ExplainerProject: () -> Unit,
    onFactDocCinemaProject: () -> Unit = {},
    onCustomElementsOnlyProject: () -> Unit = {},
    onOpenFootagePlanner: () -> Unit = {},
    onOpenTemplateGallery: () -> Unit,
    onSelectTemplate: (NewsTemplate) -> Unit,
    onOpenProject: (NewsProject) -> Unit,
    onDeleteProject: (String) -> Unit,
    onOpenAutoVideoStudio: () -> Unit = {},
    onPickDefaultLogo: () -> Unit = {},
    onOpenSettings: () -> Unit = {}
) {
    val context = LocalContext.current
    val customLogoBitmap by produceState<Bitmap?>(initialValue = null, settings.defaultLogoUri) {
        value = withContext(Dispatchers.IO) {
            val raw = settings.defaultLogoUri ?: return@withContext null
            runCatching {
                val uri = Uri.parse(raw)
                val stream = if (uri.scheme == "file" && uri.path != null) {
                    File(uri.path!!).inputStream()
                } else {
                    context.contentResolver.openInputStream(uri)
                }
                stream?.use { BitmapFactory.decodeStream(it) }
            }.getOrNull()
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(StudioBlack)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Top Studio Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(NewsCrimson),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LiveTv,
                                contentDescription = "NewsCut Studio",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "NEWSCUT STUDIO",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Broadcast News Video Editor",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            color = if (settings.lowRamMode) EmeraldReady.copy(alpha = 0.16f) else StudioSurfaceElevated,
                            shape = RoundedCornerShape(20.dp),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (settings.lowRamMode) EmeraldReady.copy(alpha = 0.45f) else StudioOutline
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Memory,
                                    contentDescription = null,
                                    tint = if (settings.lowRamMode) EmeraldReady else BroadcastCyan,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text(
                                    text = if (settings.lowRamMode) "1-2GB Mode" else "HW Fast",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }
                        }

                        Surface(
                            onClick = onOpenSettings,
                            color = StudioSurfaceElevated,
                            shape = CircleShape,
                            border = BorderStroke(
                                1.dp,
                                if (settings.globalNewsOverlayEnabled) BroadcastCyan.copy(alpha = 0.55f) else StudioOutline
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("open_settings_button")
                        ) {
                            Box(
                                modifier = Modifier.size(40.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Studio Settings",
                                    tint = TextPrimary,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Hero Action Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = StudioSurface)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 232.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_studio_hero),
                            contentDescription = "NewsCut Broadcast Studio",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color.Black.copy(alpha = 0.30f),
                                            StudioBlack.copy(alpha = 0.94f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            // Persistent default channel logo / BGM preview badges
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.End),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (settings.defaultLogoEnabled) {
                                    Row(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color.Black.copy(alpha = 0.70f))
                                            .clickable(onClick = onPickDefaultLogo)
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                            .testTag("home_default_logo_badge"),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        val logoBmp = customLogoBitmap
                                        if (logoBmp != null) {
                                            Image(
                                                bitmap = logoBmp.asImageBitmap(),
                                                contentDescription = "Default Channel Logo",
                                                modifier = Modifier
                                                    .size(18.dp)
                                                    .clip(RoundedCornerShape(4.dp)),
                                                contentScale = ContentScale.Crop
                                            )
                                        } else {
                                            Image(
                                                painter = painterResource(id = R.drawable.img_default_news_logo),
                                                contentDescription = "Default Channel Logo",
                                                modifier = Modifier
                                                    .size(18.dp)
                                                    .clip(RoundedCornerShape(4.dp)),
                                                contentScale = ContentScale.Crop
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(5.dp))
                                        Text(
                                            text = when {
                                                settings.defaultLogoChannelTag.isNotBlank() -> "Logo: ${settings.defaultLogoChannelTag}"
                                                !settings.defaultLogoUri.isNullOrBlank() -> "Logo Saved ✓"
                                                else -> "Set Logo"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (!settings.defaultLogoUri.isNullOrBlank()) EmeraldReady else Color.White,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                                if (settings.defaultBgmEnabled) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color.Black.copy(alpha = 0.65f))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "Auto BGM ON",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BreakingAmber,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "TURN PHOTOS & VOICEOVER INTO NEWS VIDEOS",
                                style = MaterialTheme.typography.headlineMedium,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Auto-animations, no-footage documentary reels & fast MP4 export",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = onCreateNewFromMedia,
                                colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .minimumInteractiveComponentSize()
                                    .testTag("new_news_video_button")
                            ) {
                                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "New Video",
                                    style = MaterialTheme.typography.labelLarge,
                                    maxLines = 1,
                                    softWrap = false
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = onAutoDocumentaryProject,
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.8f)),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("home_doc_reel_button")
                                ) {
                                    Icon(
                                        Icons.Default.AutoAwesome,
                                        contentDescription = null,
                                        tint = BreakingAmber,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "Doc Reel",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = BreakingAmber,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }

                                OutlinedButton(
                                    onClick = onQuickSampleProject,
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                    border = androidx.compose.foundation.BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.7f)),
                                    modifier = Modifier
                                        .weight(1f)
                                        .minimumInteractiveComponentSize()
                                        .testTag("quick_sample_button")
                                ) {
                                    Icon(
                                        Icons.Default.VideoLibrary,
                                        contentDescription = null,
                                        tint = BroadcastCyan,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = "Sample Reel",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = BroadcastCyan,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 1-Tap Offline Auto-Video Studio Launcher (Audio + Script/SRT/JSON -> Full MP4)
            item {
                Surface(
                    onClick = onOpenAutoVideoStudio,
                    color = Color(0xFF0A1C2E),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.3.dp, BroadcastCyan.copy(alpha = 0.78f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("home_auto_video_studio_button")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = BroadcastCyan,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "অটো ভিডিও",
                                        color = StudioBlack,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "Audio + Script/SRT → Full Video",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFFE0F7FA),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "অডিও + স্ক্রিপ্ট (.txt/.srt/.json) দিন—খেলা, ইসলামিক, রোস্ট, ব্যবসা, যুদ্ধ সব ক্যাটাগরিতে অটো মিউজিক ও ডাকিংসহ ভিডিও!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF93C5FD),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(BroadcastCyan.copy(alpha = 0.22f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "Open Auto Video Studio",
                                tint = BroadcastCyan,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                }
            }

            // Dedicated Fact-Doc Dark Cinema Documentary Studio (Zero Stickers — Reference Video Style)
            item {
                Surface(
                    onClick = onFactDocCinemaProject,
                    color = Color(0xFF06131C),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.35.dp, Color(0xFF2EF2A7).copy(alpha = 0.82f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("home_fact_doc_cinema_button")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = Color(0xFF2EF2A7),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "স্টিকার ছাড়া",
                                        color = Color(0xFF050A14),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "ফ্যাক্ট সিনেমা স্টুডিও (Fact-Doc)",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFFECFDF5),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "ম্যাপ, রাডার, যুদ্ধবিমান, চুক্তি, দুর্ঘটনা ও নিউজের হুবহু ডকুমেন্টারি অ্যানিমেশন — কোনো স্টিকার ছাড়া!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF99F6E4),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF2EF2A7).copy(alpha = 0.20f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MovieCreation,
                                contentDescription = "Open Fact-Doc Cinema Studio",
                                tint = Color(0xFF2EF2A7),
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                }
            }

            // Script -> Timestamped Visual Shot-List + In-App Google Search & Photo/GIF Downloader Studio
            item {
                Surface(
                    onClick = onOpenFootagePlanner,
                    color = Color(0xFF071E1C),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.35.dp, EmeraldReady.copy(alpha = 0.85f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("home_footage_planner_button")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = EmeraldReady,
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "ফুটেজ প্ল্যানার",
                                        color = Color(0xFF041411),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "SRT/JSON → ফুটেজ তালিকা ও সার্চ",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFFD1FAE5),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "স্ক্রিপ্ট দিলে টাইমস্ট্যাম্প অনুযায়ী কী ছবি/GIF লাগবে তা দেখাবে — অ্যাপেই খুঁজে ডাউনলোড করে ভল্টে সেভ ও অটো এডিট করুন!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFA7F3D0),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(EmeraldReady.copy(alpha = 0.20f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.MovieCreation,
                                contentDescription = "Open Script Footage Planner",
                                tint = EmeraldReady,
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                }
            }

            // Dedicated "My Uploaded Elements Only" Studio (Strictly user's uploaded PNGs/maps/logos, ZERO built-in packs)
            item {
                Surface(
                    onClick = onCustomElementsOnlyProject,
                    color = Color(0xFF0A1424),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.35.dp, Color(0xFF38BDF8).copy(alpha = 0.82f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("home_custom_elements_only_button")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = Color(0xFF38BDF8),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "নিজস্ব এলিমেন্ট",
                                        color = Color(0xFF050A14),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "শুধু আমার আপলোড এলিমেন্ট স্টুডিও",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFFE0F2FE),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "শুধু আপনার আপলোড করা ম্যাপ, লোগো ও ছবি দিয়েই ভিডিও হবে — কোনো বাইরের ভেক্টর বা স্টিকার যোগ হবে না!",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFBAE6FD),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF38BDF8).copy(alpha = 0.20f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PhotoLibrary,
                                contentDescription = "Open My Uploaded Elements Only Studio",
                                tint = Color(0xFF38BDF8),
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                }
            }

            // Dedicated ELI5 2D Explainer Studio Launcher Feature
            item {
                Surface(
                    onClick = onEli5ExplainerProject,
                    color = Color(0xFF092018),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.2.dp, Color(0xFFF59E0B).copy(alpha = 0.72f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .minimumInteractiveComponentSize()
                        .testTag("home_eli5_studio_button")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    color = Color(0xFFF59E0B),
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = "ELI5 ২ডি",
                                        color = Color(0xFF0D1110),
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "ELI5 ২ডি এক্সপ্লেইনার স্টুডিও",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = Color(0xFFF0FDF4),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "ডার্ক এমারেল্ড বোর্ড, ফ্ল্যাট ভেক্টর অ্যানিমেশন ও অ্যাম্বার বক্স ক্যাপশন তৈরি করুন",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFA7F3D0),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF1E4D3B)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = "Launch ELI5 2D Studio",
                                tint = Color(0xFFF59E0B),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }

            // 12 Default News Templates Carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = 8.dp)
                        ) {
                            Text(
                                text = "NEWS TEMPLATES (${NewsTemplateCatalog.templates.size})",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Pre-styled lower-thirds, tickers & auto-transitions",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        TextButton(
                            onClick = onOpenTemplateGallery,
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("see_all_templates_button")
                        ) {
                            Text(
                                text = "See All ${NewsTemplateCatalog.templates.size}",
                                color = BroadcastCyan,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(NewsTemplateCatalog.templates, key = { it.id }) { template ->
                            TemplatePreviewCard(
                                template = template,
                                onClick = { onSelectTemplate(template) },
                                modifier = Modifier.width(210.dp)
                            )
                        }
                    }
                }
            }

            // Recent Projects Section
            item {
                Text(
                    text = "SAVED NEWS PROJECTS (${projects.size})",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
            }

            if (projects.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = StudioSurface,
                        border = androidx.compose.foundation.BorderStroke(1.dp, StudioOutline)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                imageVector = Icons.Default.MovieCreation,
                                contentDescription = null,
                                tint = TextSecondary,
                                modifier = Modifier.size(36.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "No drafts yet",
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Tap 'New Video' to import photos/videos or 'Sample Reel' to try auto-animations immediately.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }
            } else {
                items(projects, key = { it.id }) { project ->
                    SavedProjectRow(
                        project = project,
                        onOpen = { onOpenProject(project) },
                        onDelete = { onDeleteProject(project.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun TemplatePreviewCard(
    template: NewsTemplate,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val primary = Color(template.primaryColorHex)
    val accent = Color(template.accentColorHex)

    Card(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("template_card_${template.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = StudioSurfaceElevated),
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioOutline)
    ) {
        Column {
            // Miniature live broadcast mockup
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(98.dp)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(StudioBlack, primary.copy(alpha = 0.35f))
                        )
                    )
                    .padding(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(primary)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = template.defaultBadgeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color.Black.copy(alpha = 0.6f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = template.aspectRatio.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextPrimary
                        )
                    }
                }

                // Mini lower third
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(22.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xDD0D121C))
                            .border(1.dp, primary.copy(alpha = 0.7f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = template.sampleHeadline,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(accent)
                    )
                }
            }

            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = template.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = template.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SavedProjectRow(
    project: NewsProject,
    onOpen: () -> Unit,
    onDelete: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onOpen)
            .testTag("saved_project_${project.id}"),
        color = StudioSurface,
        border = androidx.compose.foundation.BorderStroke(1.dp, StudioOutline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(project.primaryColorHex).copy(alpha = 0.25f))
                    .border(1.dp, Color(project.primaryColorHex), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Open project",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "${project.clips.size} clips",
                        style = MaterialTheme.typography.labelSmall,
                        color = BroadcastCyan
                    )
                    Text(
                        text = formatMs(project.totalDurationMs),
                        style = MaterialTheme.typography.labelSmall,
                        color = BreakingAmber
                    )
                    Text(
                        text = project.aspectRatio.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }

            IconButton(
                onClick = onDelete,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete project",
                    tint = TextSecondary
                )
            }
        }
    }
}

@Composable
fun TemplatesScreen(
    onBack: () -> Unit,
    onSelectTemplate: (NewsTemplate) -> Unit
) {
    val categories = remember {
        listOf("All") + NewsTemplateCatalog.templates.map { it.category }.distinct()
    }
    var selectedCategory by remember { mutableStateOf("All") }
    val filtered = remember(selectedCategory) {
        if (selectedCategory == "All") NewsTemplateCatalog.templates
        else NewsTemplateCatalog.templates.filter { it.category == selectedCategory }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StudioBlack)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, modifier = Modifier.minimumInteractiveComponentSize()) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${NewsTemplateCatalog.templates.size} NEWS VIDEO TEMPLATES",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Tap any template to start with auto-motion & graphics",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { cat ->
                FilterChip(
                    selected = cat == selectedCategory,
                    onClick = { selectedCategory = cat },
                    label = { Text(cat) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NewsCrimson,
                        selectedLabelColor = Color.White,
                        containerColor = StudioSurfaceElevated,
                        labelColor = TextSecondary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 180.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filtered, key = { it.id }) { template ->
                TemplatePreviewCard(
                    template = template,
                    onClick = { onSelectTemplate(template) }
                )
            }
        }
    }
}

@Composable
fun AutoVideoStudioDialog(
    settings: StudioSettings,
    audioName: String,
    audioDurationMs: Long,
    bgmName: String = "",
    transcriptName: String,
    userMediaCount: Int = 0,
    overlayVideoName: String = "",
    onPickAudio: () -> Unit,
    onClearAudio: () -> Unit,
    onPickBgm: () -> Unit = {},
    onClearBgm: () -> Unit = {},
    onPickTranscriptFile: () -> Unit,
    onClearTranscriptFile: () -> Unit,
    onPickUserMedia: () -> Unit = {},
    onClearUserMedia: () -> Unit = {},
    onPickOverlayVideo: () -> Unit = {},
    onClearOverlayVideo: () -> Unit = {},
    onDismiss: () -> Unit,
    onGenerate: (
        rawScript: String,
        style: AutoContentStyle,
        visualMode: AutoVisualMode,
        aspectRatio: AspectRatioOption,
        includeBgm: Boolean,
        autoDucking: Boolean,
        sfxOnTransitions: Boolean,
        useDefaultLogo: Boolean,
        overlayVideoFullVfx: Boolean
    ) -> Unit
) {
    var scriptText by remember { mutableStateOf("") }
    var selectedStyle by remember { mutableStateOf(AutoContentStyle.AUTO_DETECT) }
    var selectedVisualMode by remember { mutableStateOf(AutoVisualMode.ANIMATION_2D) }
    var selectedRatio by remember(settings.defaultAspectRatio) { mutableStateOf(settings.defaultAspectRatio) }
    var includeBgm by remember { mutableStateOf(true) }
    var autoDucking by remember { mutableStateOf(true) }
    var sfxOnTransitions by remember { mutableStateOf(true) }
    var useDefaultLogo by remember(settings.defaultLogoEnabled) { mutableStateOf(settings.defaultLogoEnabled) }
    var overlayVideoFullVfx by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = StudioSurface,
            shape = RoundedCornerShape(20.dp),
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
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Offline Auto Video Studio",
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = "Audio + SRT/Script + Own Footage + Overlay Video → MP4",
                            style = MaterialTheme.typography.labelSmall,
                            color = BroadcastCyan
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextSecondary)
                    }
                }

                Spacer(Modifier.height(10.dp))

                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // 1. Voiceover + Transcript + Custom BGM + Own Footage + Overlay Video Pickers
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onPickAudio,
                            colors = ButtonDefaults.buttonColors(containerColor = BroadcastCyan, contentColor = StudioBlack),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("auto_studio_pick_audio")
                        ) {
                            Icon(Icons.Default.MusicNote, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = if (audioName.isBlank()) "Voiceover Audio" else "Change Audio",
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        OutlinedButton(
                            onClick = onPickTranscriptFile,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.75f)),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("auto_studio_pick_script")
                        ) {
                            Icon(Icons.Default.Description, contentDescription = null, tint = BreakingAmber, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = if (transcriptName.isBlank()) ".SRT / .TXT / .JSON" else "Replace File",
                                color = BreakingAmber,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onPickUserMedia,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.75f)),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("auto_studio_pick_user_media")
                        ) {
                            Icon(Icons.Default.MovieCreation, contentDescription = null, tint = BroadcastCyan, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = if (userMediaCount == 0) "ফুটেজ / ফটো" else "$userMediaCount টি ফুটেজ",
                                color = BroadcastCyan,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        OutlinedButton(
                            onClick = onPickOverlayVideo,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, NewsCrimson.copy(alpha = 0.75f)),
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("auto_studio_pick_overlay_video")
                        ) {
                            Icon(Icons.Default.UploadFile, contentDescription = null, tint = NewsCrimson, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(
                                text = if (overlayVideoName.isBlank()) "ওভারলে ভিডিও" else "Change Overlay",
                                color = NewsCrimson,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    OutlinedButton(
                        onClick = onPickBgm,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, EmeraldReady.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .minimumInteractiveComponentSize()
                            .testTag("auto_studio_pick_bgm")
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null, tint = EmeraldReady, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (bgmName.isBlank()) {
                                "Upload Background Music (ব্যাকগ্রাউন্ড মিউজিক আপলোড)"
                            } else {
                                "Change BGM: $bgmName"
                            },
                            color = EmeraldReady,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (audioName.isNotBlank() || bgmName.isNotBlank() || transcriptName.isNotBlank() || userMediaCount > 0 || overlayVideoName.isNotBlank()) {
                        Surface(
                            color = StudioBlack,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, StudioOutline)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (audioName.isNotBlank()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Audio: $audioName (${formatMs(audioDurationMs)})",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BroadcastCyan,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "Clear",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NewsCrimson,
                                            modifier = Modifier
                                                .clickable(onClick = onClearAudio)
                                                .padding(horizontal = 4.dp)
                                        )
                                    }
                                }
                                if (bgmName.isNotBlank()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "BGM: $bgmName",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = EmeraldReady,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "Clear",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NewsCrimson,
                                            modifier = Modifier
                                                .clickable(onClick = onClearBgm)
                                                .padding(horizontal = 4.dp)
                                        )
                                    }
                                }
                                if (transcriptName.isNotBlank()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Script/SRT: $transcriptName",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BreakingAmber,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "Clear",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NewsCrimson,
                                            modifier = Modifier
                                                .clickable(onClick = onClearTranscriptFile)
                                                .padding(horizontal = 4.dp)
                                        )
                                    }
                                }
                                if (userMediaCount > 0) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "নিজের ফুটেজ/ফটো: $userMediaCount টি (অটো-কাট ও ব্লার ফ্রেম হবে)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = BroadcastCyan,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "Clear",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NewsCrimson,
                                            modifier = Modifier
                                                .clickable(onClick = onClearUserMedia)
                                                .padding(horizontal = 4.dp)
                                        )
                                    }
                                }
                                if (overlayVideoName.isNotBlank()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "ওভারলে ভিডিও: $overlayVideoName",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NewsCrimson,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = "Clear",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = NewsCrimson,
                                            modifier = Modifier
                                                .clickable(onClick = onClearOverlayVideo)
                                                .padding(horizontal = 4.dp)
                                        )
                                    }
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Full-Screen VFX Screen Blend (কালো ব্যাকগ্রাউন্ড রিমুভ)",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextSecondary,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Switch(
                                            checked = overlayVideoFullVfx,
                                            onCheckedChange = { overlayVideoFullVfx = it }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // 2. Direct Script Paste / Edit
                    OutlinedTextField(
                        value = scriptText,
                        onValueChange = { scriptText = it },
                        label = { Text("Paste Bengali/English Script (Optional if file picked)") },
                        minLines = 3,
                        maxLines = 5,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("auto_studio_script_input")
                    )

                    // 3. Genre / Category Chips
                    Text("কনটেন্ট ক্যাটাগরি (Category)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(AutoContentStyle.entries) { style ->
                            val isStoryChip = style == AutoContentStyle.STORYBOOK_2D
                            FilterChip(
                                selected = selectedStyle == style,
                                onClick = { selectedStyle = style },
                                label = {
                                    Text(
                                        text = if (isStoryChip) "📖 ${style.bnLabel} (৫ লক্ষ+)" else style.bnLabel,
                                        maxLines = 1
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = if (isStoryChip) BreakingAmber else BroadcastCyan,
                                    selectedLabelColor = StudioBlack
                                )
                            )
                        }
                    }
                    if (selectedStyle == AutoContentStyle.STORYBOOK_2D) {
                        Surface(
                            color = Color(0xFF1F1608),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.65f))
                        ) {
                            Text(
                                text = "গল্প মোড চালু: ৫,৩৭,৬০০+ গল্পের এনিমেটেড ২ডি দৃশ্য (পশু-পাখি, রূপকথা, নৈতিক গল্প, ভুত/রহস্য, নদী-বন, পরিবার ও শিক্ষামূলক) অটো তৈরি হবে।",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFFDE68A),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                            )
                        }
                    }

                    // 4. Visual Style + Aspect Ratio
                    Text("অ্যানিমেশন স্টাইল ও রেশিও", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(AutoVisualMode.entries) { mode ->
                            FilterChip(
                                selected = selectedVisualMode == mode,
                                onClick = { selectedVisualMode = mode },
                                label = { Text(mode.bnLabel, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BreakingAmber,
                                    selectedLabelColor = StudioBlack
                                )
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        AspectRatioOption.entries.forEach { ratio ->
                            FilterChip(
                                selected = selectedRatio == ratio,
                                onClick = { selectedRatio = ratio },
                                label = { Text(ratio.label, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = NewsCrimson,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }

                    // 5. Audio Ducking, SFX & Default Logo Toggles
                    Surface(
                        color = StudioSurfaceElevated,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, StudioOutline)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Auto Background Music (Category Matched)", style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                                Switch(checked = includeBgm, onCheckedChange = { includeBgm = it })
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Voiceover Audio Ducking", style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                                Switch(checked = autoDucking, onCheckedChange = { autoDucking = it })
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Context-Aware SFX (Stamp, Radar, Clock, Whoosh)", style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                                Switch(checked = sfxOnTransitions, onCheckedChange = { sfxOnTransitions = it })
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Apply Saved Default Channel Logo", style = MaterialTheme.typography.bodySmall, color = TextPrimary)
                                Switch(checked = useDefaultLogo, onCheckedChange = { useDefaultLogo = it })
                            }
                        }
                    }
                }

                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(0.42f)
                            .minimumInteractiveComponentSize()
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            onGenerate(
                                scriptText,
                                selectedStyle,
                                selectedVisualMode,
                                selectedRatio,
                                includeBgm,
                                autoDucking,
                                sfxOnTransitions,
                                useDefaultLogo,
                                overlayVideoFullVfx
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(0.58f)
                            .minimumInteractiveComponentSize()
                            .testTag("auto_studio_build_button")
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Build Full Video", maxLines = 1)
                    }
                }
            }
        }
    }
}

fun formatMs(ms: Long): String {
    val totalSec = (ms / 1000L).coerceAtLeast(0L)
    val mins = totalSec / 60L
    val secs = totalSec % 60L
    val tenths = ((ms % 1000L) / 100L).coerceAtLeast(0L)
    return "%02d:%02d.%d".format(mins, secs, tenths)
}
