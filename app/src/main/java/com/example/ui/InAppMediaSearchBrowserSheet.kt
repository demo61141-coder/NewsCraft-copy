package com.example.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.ImageSearch
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.OpenInBrowser
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.engine.ScriptFootageAnalyzer
import com.example.engine.ScriptFootageShot
import com.example.model.CustomAssetRole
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
import org.json.JSONArray

private enum class SearchSourceTab(val bnLabel: String) {
    GOOGLE_IMAGES("Google ছবি"),
    GOOGLE_GIFS("Google GIF"),
    GOOGLE_BN("বাংলা ছবি"),
    WIKIMEDIA("Wikimedia ফ্রি"),
    PEXELS("Pexels ফ্রি")
}

private fun buildSearchUrl(source: SearchSourceTab, queryEn: String, queryBn: String): String {
    val activeQuery = when (source) {
        SearchSourceTab.GOOGLE_BN -> queryBn.ifBlank { queryEn }
        else -> queryEn.ifBlank { queryBn }
    }.trim()
    val encoded = Uri.encode(activeQuery)
    return when (source) {
        SearchSourceTab.GOOGLE_IMAGES -> "https://www.google.com/search?tbm=isch&q=$encoded"
        SearchSourceTab.GOOGLE_GIFS -> "https://www.google.com/search?tbm=isch&tbs=itp:animated&q=${Uri.encode("$activeQuery gif")}"
        SearchSourceTab.GOOGLE_BN -> "https://www.google.com/search?tbm=isch&q=$encoded"
        SearchSourceTab.WIKIMEDIA -> "https://commons.wikimedia.org/w/index.php?search=$encoded&title=Special:MediaSearch&type=image"
        SearchSourceTab.PEXELS -> "https://www.pexels.com/search/$encoded/"
    }
}

private const val JS_SCAN_PAGE_IMAGES = """
(function() {
  var results = [];
  var seen = {};
  var imgs = document.querySelectorAll('img');
  for (var i = 0; i < imgs.length; i++) {
    var img = imgs[i];
    var src = img.currentSrc || img.src || img.getAttribute('data-src') || img.getAttribute('data-iurl') || '';
    if (!src) continue;
    var w = img.naturalWidth || img.width || 0;
    var h = img.naturalHeight || img.height || 0;
    if ((w < 70 || h < 50) && !src.startsWith('data:image/')) continue;
    if (src.startsWith('data:image/svg')) continue;
    if (seen[src]) continue;
    seen[src] = true;
    results.push(src);
    if (results.length >= 24) break;
  }
  return JSON.stringify(results);
})();
"""

/**
 * Full-screen built-in in-app WebView search & direct Photo/GIF downloader for a timestamped script shot.
 * Supports:
 * - Google Images, Google Animated GIFs, Bengali Image Search, Wikimedia Commons, and Pexels
 * - 1-tap "পেজের ছবি ধরুন" (Scan visible images/GIFs on page and tap once to download)
 * - Long-press any image/GIF inside the WebView to capture & download
 * - WebView DownloadListener auto-capture + direct image/GIF URL paste fallback
 * - Auto-saves downloaded media permanently to the reusable Vault with script keywords
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
fun InAppMediaSearchBrowserSheet(
    shot: ScriptFootageShot,
    isDownloading: Boolean,
    onDismiss: () -> Unit,
    onDownloadAndAttach: (
        imageUrl: String,
        refererUrl: String?,
        saveToVault: Boolean,
        role: CustomAssetRole
    ) -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    var selectedSource by remember(shot.id) { mutableStateOf(SearchSourceTab.GOOGLE_IMAGES) }
    var searchQuery by remember(shot.id) { mutableStateOf(shot.searchQueryEn.ifBlank { shot.searchQueryBn }) }
    var currentUrl by remember(shot.id) {
        mutableStateOf(buildSearchUrl(SearchSourceTab.GOOGLE_IMAGES, shot.searchQueryEn, shot.searchQueryBn))
    }
    var loadProgress by remember { mutableIntStateOf(0) }
    var capturedUrl by remember { mutableStateOf<String?>(null) }
    var scannedImageUrls by remember { mutableStateOf<List<String>>(emptyList()) }
    var showScannedStrip by remember { mutableStateOf(false) }
    var showPasteUrlBar by remember { mutableStateOf(false) }
    var pastedUrlText by remember { mutableStateOf("") }
    var saveToVault by remember(shot.id) { mutableStateOf(true) }
    var selectedRole by remember(shot.id) { mutableStateOf(shot.assignedRole) }
    var webViewRef by remember { mutableStateOf<WebView?>(null) }

    fun loadSource(source: SearchSourceTab, queryOverride: String? = null) {
        selectedSource = source
        val q = (queryOverride ?: searchQuery).trim()
        val target = buildSearchUrl(
            source = source,
            queryEn = if (source == SearchSourceTab.GOOGLE_BN) shot.searchQueryEn else q,
            queryBn = if (source == SearchSourceTab.GOOGLE_BN) (queryOverride ?: shot.searchQueryBn) else shot.searchQueryBn
        )
        currentUrl = target
        scannedImageUrls = emptyList()
        showScannedStrip = false
        webViewRef?.loadUrl(target)
    }

    fun scanVisiblePageImages() {
        val wv = webViewRef ?: return
        wv.evaluateJavascript(JS_SCAN_PAGE_IMAGES) { rawJson ->
            val parsed = runCatching {
                val unquoted = if (rawJson != null && rawJson.startsWith("\"") && rawJson.endsWith("\"")) {
                    org.json.JSONTokener(rawJson).nextValue() as? String ?: "[]"
                } else {
                    rawJson ?: "[]"
                }
                val arr = JSONArray(unquoted)
                buildList {
                    for (i in 0 until arr.length()) {
                        val s = arr.optString(i).trim()
                        if (s.startsWith("http://") || s.startsWith("https://") || s.startsWith("data:image/")) {
                            add(s)
                        }
                    }
                }
            }.getOrDefault(emptyList())
            if (parsed.isEmpty()) {
                Toast.makeText(
                    context,
                    "পেজটি পুরো লোড হলে আবার চাপুন অথবা যেকোনো ছবির উপর চেপে ধরুন",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                scannedImageUrls = parsed
                showScannedStrip = true
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            runCatching {
                webViewRef?.stopLoading()
                webViewRef?.destroy()
                webViewRef = null
            }
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false
        )
    ) {
        BackHandler {
            val wv = webViewRef
            if (wv != null && wv.canGoBack()) {
                wv.goBack()
            } else {
                onDismiss()
            }
        }

        Surface(
            color = StudioBlack,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.statusBars)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .testTag("in_app_media_search_browser")
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header Bar
                Surface(
                    color = StudioSurface,
                    border = BorderStroke(0.8.dp, StudioOutline.copy(alpha = 0.7f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            IconButton(
                                onClick = {
                                    val wv = webViewRef
                                    if (wv != null && wv.canGoBack()) wv.goBack() else onDismiss()
                                },
                                modifier = Modifier.testTag("browser_back_button")
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "শট #${shot.index + 1} • ${ScriptFootageAnalyzer.formatTimestamp(shot.startMs)} – ${ScriptFootageAnalyzer.formatTimestamp(shot.endMs)}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = BroadcastCyan,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = shot.visualNeedTitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(
                                onClick = {
                                    runCatching {
                                        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(currentUrl)))
                                    }
                                },
                                modifier = Modifier.testTag("browser_open_external_button")
                            ) {
                                Icon(Icons.Default.OpenInBrowser, contentDescription = "Open external browser", tint = TextSecondary)
                            }
                            IconButton(
                                onClick = onDismiss,
                                modifier = Modifier.testTag("browser_close_button")
                            ) {
                                Icon(Icons.Default.Close, contentDescription = "Close browser", tint = TextPrimary)
                            }
                        }

                        // Search Query Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                singleLine = true,
                                placeholder = { Text("ফুটেজ বা GIF খুঁজুন...") },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("browser_search_input")
                            )
                            IconButton(
                                onClick = {
                                    clipboard.setText(AnnotatedString(searchQuery))
                                    Toast.makeText(context, "কিওয়ার্ড কপি হয়েছে!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier.testTag("browser_copy_query_button")
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy keyword", tint = BreakingAmber)
                            }
                            Button(
                                onClick = { loadSource(selectedSource, searchQuery) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BroadcastCyan,
                                    contentColor = StudioBlack
                                ),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("browser_go_search_button")
                            ) {
                                Icon(Icons.Default.Search, contentDescription = "Search", modifier = Modifier.size(18.dp))
                            }
                        }

                        // Quick Source Switch Chips
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(SearchSourceTab.entries) { tab ->
                                val isSelected = selectedSource == tab
                                FilterChip(
                                    selected = isSelected,
                                    onClick = {
                                        if (tab == SearchSourceTab.GOOGLE_BN) {
                                            searchQuery = shot.searchQueryBn.ifBlank { shot.searchQueryEn }
                                            loadSource(tab, searchQuery)
                                        } else {
                                            if (selectedSource == SearchSourceTab.GOOGLE_BN) {
                                                searchQuery = shot.searchQueryEn.ifBlank { shot.searchQueryBn }
                                            }
                                            loadSource(tab, searchQuery)
                                        }
                                    },
                                    label = { Text(tab.bnLabel, maxLines = 1) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = BroadcastCyan,
                                        selectedLabelColor = StudioBlack
                                    ),
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                )
                            }
                        }
                    }
                }

                if (loadProgress in 1..99 || isDownloading) {
                    LinearProgressIndicator(
                        progress = { if (isDownloading) 0.7f else (loadProgress / 100f) },
                        color = if (isDownloading) BreakingAmber else BroadcastCyan,
                        trackColor = StudioSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                    )
                }

                // Helpful tip strip
                Surface(
                    color = Color(0xFF0A1E2C),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "টিপস: নিচের 'পেজের ছবি ধরুন' বাটনে ট্যাপ করুন অথবা যেকোনো ছবি/GIF-এর উপর চেপে ধরুন (Long Press) — এক ট্যাপেই ডাউনলোড হয়ে শটে বসবে।",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFBAE6FD),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }

                // Live WebView Container
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    AndroidView(
                        modifier = Modifier.fillMaxSize(),
                        factory = { ctx ->
                            WebView(ctx).apply {
                                settings.javaScriptEnabled = true
                                settings.domStorageEnabled = true
                                settings.loadWithOverviewMode = true
                                settings.useWideViewPort = true
                                settings.builtInZoomControls = true
                                settings.displayZoomControls = false
                                settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE

                                webViewClient = object : WebViewClient() {
                                    override fun shouldOverrideUrlLoading(
                                        view: WebView?,
                                        request: WebResourceRequest?
                                    ): Boolean {
                                        val nextUrl = request?.url?.toString() ?: return false
                                        if (nextUrl.startsWith("http://") || nextUrl.startsWith("https://")) {
                                            currentUrl = nextUrl
                                            return false
                                        }
                                        return true
                                    }

                                    override fun onPageFinished(view: WebView?, url: String?) {
                                        if (!url.isNullOrBlank()) currentUrl = url
                                    }
                                }
                                webChromeClient = object : WebChromeClient() {
                                    override fun onProgressChanged(view: WebView?, newProgress: Int) {
                                        loadProgress = newProgress
                                    }
                                }
                                setDownloadListener { url, _, _, _, _ ->
                                    if (!url.isNullOrBlank()) {
                                        capturedUrl = url
                                        onDownloadAndAttach(url, currentUrl, saveToVault, selectedRole)
                                    }
                                }
                                setOnLongClickListener { view ->
                                    val result = (view as? WebView)?.hitTestResult
                                    val extra = result?.extra
                                    if (result != null &&
                                        (result.type == WebView.HitTestResult.IMAGE_TYPE ||
                                            result.type == WebView.HitTestResult.SRC_IMAGE_ANCHOR_TYPE) &&
                                        !extra.isNullOrBlank()
                                    ) {
                                        capturedUrl = extra
                                        Toast.makeText(
                                            ctx,
                                            "ছবি ধরা হয়েছে! নিচে 'ডাউনলোড ও যোগ করুন' চাপুন",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        true
                                    } else {
                                        false
                                    }
                                }
                                loadUrl(currentUrl)
                                webViewRef = this
                            }
                        }
                    )

                    if (isDownloading) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.55f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Surface(
                                color = StudioSurfaceElevated,
                                shape = RoundedCornerShape(16.dp),
                                border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.6f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    CircularProgressIndicator(
                                        color = BroadcastCyan,
                                        strokeWidth = 3.dp,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = "ছবি/GIF ডাউনলোড ও ভল্টে সেভ হচ্ছে...",
                                        color = TextPrimary,
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                }
                            }
                        }
                    }
                }

                // Captured Long-Press Image Action Bar
                AnimatedVisibility(visible = !capturedUrl.isNullOrBlank()) {
                    val activeCap = capturedUrl.orEmpty()
                    Surface(
                        color = Color(0xFF0A2A22),
                        border = BorderStroke(1.2.dp, EmeraldReady.copy(alpha = 0.7f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ScannedWebImageThumb(
                                imageUrl = activeCap,
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(8.dp))
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "ছবি/GIF সিলেক্ট হয়েছে",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = EmeraldReady,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (activeCap.startsWith("data:image/")) "Google Image Preview" else activeCap,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Button(
                                onClick = {
                                    onDownloadAndAttach(activeCap, currentUrl, saveToVault, selectedRole)
                                },
                                enabled = !isDownloading,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = EmeraldReady,
                                    contentColor = StudioBlack
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("browser_download_captured_button")
                            ) {
                                Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(5.dp))
                                Text("ডাউনলোড ও যোগ", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Scanned Page Images Horizontal Picker Strip (1-tap download any image/GIF on the page!)
                AnimatedVisibility(visible = showScannedStrip && scannedImageUrls.isNotEmpty()) {
                    Surface(
                        color = StudioSurfaceElevated,
                        border = BorderStroke(1.dp, BroadcastCyan.copy(alpha = 0.55f)),
                        modifier = Modifier.fillMaxWidth()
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
                                    text = "পেজে পাওয়া ছবি/GIF (${scannedImageUrls.size}) — যেকোনোটিতে ট্যাপ করে যোগ করুন",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = BroadcastCyan,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = { showScannedStrip = false }) {
                                    Icon(Icons.Default.Close, contentDescription = "Close scanned strip", tint = TextSecondary)
                                }
                            }
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(scannedImageUrls, key = { it.hashCode().toString() + it.take(24) }) { imgUrl ->
                                    val isGifHint = imgUrl.contains(".gif", ignoreCase = true) ||
                                        imgUrl.startsWith("data:image/gif", ignoreCase = true)
                                    Surface(
                                        color = StudioBlack,
                                        shape = RoundedCornerShape(10.dp),
                                        border = BorderStroke(1.dp, StudioOutline),
                                        modifier = Modifier
                                            .size(86.dp)
                                            .clickable(enabled = !isDownloading) {
                                                onDownloadAndAttach(imgUrl, currentUrl, saveToVault, selectedRole)
                                            }
                                    ) {
                                        Box(modifier = Modifier.fillMaxSize()) {
                                            ScannedWebImageThumb(
                                                imageUrl = imgUrl,
                                                modifier = Modifier.fillMaxSize()
                                            )
                                            if (isGifHint) {
                                                Surface(
                                                    color = BreakingAmber,
                                                    shape = RoundedCornerShape(4.dp),
                                                    modifier = Modifier
                                                        .align(Alignment.TopStart)
                                                        .padding(4.dp)
                                                ) {
                                                    Text(
                                                        text = "GIF",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = StudioBlack,
                                                        fontWeight = FontWeight.ExtraBold,
                                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                                    )
                                                }
                                            }
                                            Surface(
                                                color = StudioBlack.copy(alpha = 0.78f),
                                                shape = RoundedCornerShape(topStart = 8.dp),
                                                modifier = Modifier.align(Alignment.BottomEnd)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Download,
                                                    contentDescription = "Download image",
                                                    tint = EmeraldReady,
                                                    modifier = Modifier
                                                        .padding(4.dp)
                                                        .size(16.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Paste Direct Image/GIF URL Bar
                AnimatedVisibility(visible = showPasteUrlBar) {
                    Surface(
                        color = StudioSurfaceElevated,
                        border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = pastedUrlText,
                                onValueChange = { pastedUrlText = it },
                                singleLine = true,
                                placeholder = { Text("https://... ছবি বা GIF লিংক পেস্ট করুন") },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("browser_paste_url_input")
                            )
                            Button(
                                onClick = {
                                    if (pastedUrlText.isNotBlank()) {
                                        onDownloadAndAttach(pastedUrlText.trim(), currentUrl, saveToVault, selectedRole)
                                    }
                                },
                                enabled = pastedUrlText.isNotBlank() && !isDownloading,
                                colors = ButtonDefaults.buttonColors(containerColor = BreakingAmber, contentColor = StudioBlack),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("browser_paste_download_button")
                            ) {
                                Text("ডাউনলোড", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Bottom Control Bar: Role + Save-to-Vault + Scan Page Images + Paste URL
                Surface(
                    color = StudioSurface,
                    border = BorderStroke(0.8.dp, StudioOutline.copy(alpha = 0.8f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CustomAssetRole.entries.forEach { role ->
                                    FilterChip(
                                        selected = selectedRole == role,
                                        onClick = { selectedRole = role },
                                        label = { Text(role.bnLabel, maxLines = 1) },
                                        colors = FilterChipDefaults.filterChipColors(
                                            selectedContainerColor = if (role == CustomAssetRole.BACKGROUND_SCENE) NewsCrimson else BroadcastCyan,
                                            selectedLabelColor = if (role == CustomAssetRole.BACKGROUND_SCENE) Color.White else StudioBlack
                                        )
                                    )
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("ভল্টে সেভ", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                                Spacer(Modifier.width(4.dp))
                                Switch(
                                    checked = saveToVault,
                                    onCheckedChange = { saveToVault = it },
                                    colors = SwitchDefaults.colors(checkedTrackColor = EmeraldReady, checkedThumbColor = StudioBlack)
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = { scanVisiblePageImages() },
                                enabled = !isDownloading,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = BroadcastCyan,
                                    contentColor = StudioBlack
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .minimumInteractiveComponentSize()
                                    .testTag("browser_scan_page_images_button")
                            ) {
                                Icon(Icons.Default.ImageSearch, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("পেজের ছবি/GIF ধরুন", fontWeight = FontWeight.Bold, maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = { showPasteUrlBar = !showPasteUrlBar },
                                shape = RoundedCornerShape(10.dp),
                                border = BorderStroke(1.dp, BreakingAmber.copy(alpha = 0.7f)),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("browser_toggle_paste_url_button")
                            ) {
                                Icon(Icons.Default.Link, contentDescription = "Paste URL", tint = BreakingAmber, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("লিংক", color = BreakingAmber)
                            }
                            IconButton(
                                onClick = { webViewRef?.reload() },
                                modifier = Modifier.testTag("browser_reload_button")
                            ) {
                                Icon(Icons.Default.Refresh, contentDescription = "Reload page", tint = TextPrimary)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScannedWebImageThumb(
    imageUrl: String,
    modifier: Modifier = Modifier
) {
    if (imageUrl.startsWith("data:image/", ignoreCase = true)) {
        val decoded by produceState<Bitmap?>(initialValue = null, imageUrl) {
            value = withContext(Dispatchers.IO) {
                runCatching {
                    val comma = imageUrl.indexOf(',')
                    if (comma <= 0) return@runCatching null
                    val bytes = Base64.decode(imageUrl.substring(comma + 1), Base64.DEFAULT)
                    BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                }.getOrNull()
            }
        }
        if (decoded != null && !decoded!!.isRecycled) {
            Image(
                bitmap = decoded!!.asImageBitmap(),
                contentDescription = "Web image preview",
                contentScale = ContentScale.Crop,
                modifier = modifier
            )
        } else {
            Box(modifier = modifier.background(StudioSurface))
        }
    } else {
        AsyncImage(
            model = imageUrl,
            contentDescription = "Web image preview",
            contentScale = ContentScale.Crop,
            modifier = modifier
        )
    }
}
