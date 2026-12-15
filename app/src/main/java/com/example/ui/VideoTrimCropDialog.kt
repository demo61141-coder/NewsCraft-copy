package com.example.ui

import android.graphics.Bitmap
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Crop
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.engine.BitmapLoader
import com.example.ui.theme.BreakingAmber
import com.example.ui.theme.BroadcastCyan
import com.example.ui.theme.NewsCrimson
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioOutline
import com.example.ui.theme.StudioSurface
import com.example.ui.theme.StudioSurfaceElevated
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import kotlin.math.abs

private enum class CropDragHandle {
    NONE, MOVE, TOP_LEFT, TOP_RIGHT, BOTTOM_LEFT, BOTTOM_RIGHT
}

private enum class CropAspectPreset(val label: String, val ratio: Float?) {
    FREE("Free", null),
    PORTRAIT_9_16("9:16", 9f / 16f),
    LANDSCAPE_16_9("16:9", 16f / 9f),
    SQUARE_1_1("1:1", 1f),
    SOCIAL_4_5("4:5", 4f / 5f)
}

@Composable
fun VideoTrimCropDialog(
    mediaUri: String,
    title: String,
    isVideo: Boolean,
    sourceDurationMs: Long,
    sourceWidth: Int,
    sourceHeight: Int,
    initialTrimStartMs: Long,
    initialTrimEndMs: Long,
    initialCropLeft: Float,
    initialCropTop: Float,
    initialCropRight: Float,
    initialCropBottom: Float,
    queueIndex: Int = 0,
    queueTotal: Int = 1,
    bitmapLoader: BitmapLoader,
    onConfirm: (
        trimStartMs: Long,
        trimEndMs: Long,
        cropLeft: Float,
        cropTop: Float,
        cropRight: Float,
        cropBottom: Float
    ) -> Unit,
    onSkipAll: (() -> Unit)? = null,
    onCancel: () -> Unit
) {
    val safeSourceDur = sourceDurationMs.coerceAtLeast(1500L)
    val safeEndInit = initialTrimEndMs.coerceIn(800L, safeSourceDur)
    val safeStartInit = initialTrimStartMs.coerceIn(0L, (safeEndInit - 800L).coerceAtLeast(0L))

    var trimStartMs by remember(mediaUri, initialTrimStartMs) { mutableLongStateOf(safeStartInit) }
    var trimEndMs by remember(mediaUri, initialTrimEndMs) { mutableLongStateOf(safeEndInit) }
    var cropLeft by remember(mediaUri, initialCropLeft) { mutableFloatStateOf(initialCropLeft.coerceIn(0f, 0.85f)) }
    var cropTop by remember(mediaUri, initialCropTop) { mutableFloatStateOf(initialCropTop.coerceIn(0f, 0.85f)) }
    var cropRight by remember(mediaUri, initialCropRight) { mutableFloatStateOf(initialCropRight.coerceIn(0.15f, 1f)) }
    var cropBottom by remember(mediaUri, initialCropBottom) { mutableFloatStateOf(initialCropBottom.coerceIn(0.15f, 1f)) }
    var activeAspect by remember { mutableStateOf(CropAspectPreset.FREE) }

    var previewPlayMs by remember(mediaUri) { mutableLongStateOf(safeStartInit) }
    var isPreviewPlaying by remember(mediaUri) { mutableStateOf(false) }

    LaunchedEffect(isPreviewPlaying, trimStartMs, trimEndMs, isVideo) {
        if (!isVideo || !isPreviewPlaying) return@LaunchedEffect
        val minT = trimStartMs
        val maxT = trimEndMs.coerceAtLeast(minT + 800L)
        if (previewPlayMs !in minT..maxT) previewPlayMs = minT
        while (isActive && isPreviewPlaying) {
            delay(180L)
            val next = previewPlayMs + 180L
            previewPlayMs = if (next >= maxT) minT else next
        }
    }

    // Load filmstrip thumbnails once per video off main thread
    val filmstripFrames by produceState<List<Bitmap>>(initialValue = emptyList(), key1 = mediaUri, key2 = isVideo) {
        if (!isVideo) {
            value = emptyList()
        } else {
            value = withContext(Dispatchers.IO) {
                val count = 6
                val list = ArrayList<Bitmap>(count)
                for (i in 0 until count) {
                    val sampleMs = (safeSourceDur * i) / count.coerceAtLeast(1)
                    bitmapLoader.decodeVideoPreviewFrame(
                        uriStr = mediaUri,
                        targetMaxDim = 180,
                        timeMs = sampleMs
                    )?.let { list.add(it) }
                }
                list
            }
        }
    }

    // Decode live preview frame when scrubbing or opening
    val snappedSampleMs = (previewPlayMs / 150L) * 150L
    val previewBitmap by produceState<Bitmap?>(initialValue = null, key1 = mediaUri, key2 = snappedSampleMs, key3 = isVideo) {
        value = withContext(Dispatchers.IO) {
            if (isVideo) {
                bitmapLoader.decodeVideoPreviewFrame(
                    uriStr = mediaUri,
                    targetMaxDim = 540,
                    timeMs = snappedSampleMs
                )
            } else {
                bitmapLoader.loadBitmap(mediaUri, targetMaxDim = 540)
            }
        }
    }

    val mediaRatio = remember(sourceWidth, sourceHeight, previewBitmap) {
        val bw = previewBitmap?.width ?: sourceWidth
        val bh = previewBitmap?.height ?: sourceHeight
        if (bw > 0 && bh > 0) (bw.toFloat() / bh.toFloat()).coerceIn(0.45f, 2.2f) else 16f / 9f
    }

    Dialog(
        onDismissRequest = onCancel,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = StudioSurface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, StudioOutline),
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(vertical = 12.dp)
                .testTag("trim_crop_dialog")
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Header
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
                            imageVector = Icons.Default.Crop,
                            contentDescription = null,
                            tint = BroadcastCyan,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(
                                text = if (queueTotal > 1) {
                                    "Trim & Crop (${queueIndex + 1}/$queueTotal)"
                                } else {
                                    if (isVideo) "Video Trim & Crop" else "Photo Crop"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    if (onSkipAll != null && queueTotal > 1) {
                        TextButton(onClick = onSkipAll) {
                            Text("Skip All", color = BreakingAmber)
                        }
                    }
                    IconButton(
                        onClick = onCancel,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close Trim & Crop", tint = TextSecondary)
                    }
                }

                // Aspect-accurate stage with interactive Crop Box
                BoxWithConstraints(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(StudioBlack)
                        .border(1.dp, StudioOutline, RoundedCornerShape(12.dp))
                        .padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val containerRatio = if (maxHeight.value > 0f) maxWidth.value / maxHeight.value else 16f / 9f
                    val stageRatioModifier = if (containerRatio > mediaRatio) {
                        Modifier
                            .fillMaxHeight()
                            .aspectRatio(mediaRatio)
                    } else {
                        Modifier
                            .fillMaxWidth()
                            .aspectRatio(mediaRatio)
                    }

                    var stagePx by remember { mutableStateOf(IntSize(1, 1)) }
                    var activeHandle by remember { mutableStateOf(CropDragHandle.NONE) }

                    Box(
                        modifier = stageRatioModifier
                            .onSizeChanged { stagePx = it }
                            .pointerInput(mediaUri) {
                                detectDragGestures(
                                    onDragStart = { pos ->
                                        val w = stagePx.width.coerceAtLeast(1).toFloat()
                                        val h = stagePx.height.coerceAtLeast(1).toFloat()
                                        val nx = pos.x / w
                                        val ny = pos.y / h
                                        val th = 0.085f
                                        activeHandle = when {
                                            abs(nx - cropLeft) < th && abs(ny - cropTop) < th -> CropDragHandle.TOP_LEFT
                                            abs(nx - cropRight) < th && abs(ny - cropTop) < th -> CropDragHandle.TOP_RIGHT
                                            abs(nx - cropLeft) < th && abs(ny - cropBottom) < th -> CropDragHandle.BOTTOM_LEFT
                                            abs(nx - cropRight) < th && abs(ny - cropBottom) < th -> CropDragHandle.BOTTOM_RIGHT
                                            nx in cropLeft..cropRight && ny in cropTop..cropBottom -> CropDragHandle.MOVE
                                            else -> CropDragHandle.NONE
                                        }
                                    },
                                    onDrag = { change, drag ->
                                        if (activeHandle == CropDragHandle.NONE) return@detectDragGestures
                                        change.consume()
                                        val w = stagePx.width.coerceAtLeast(1).toFloat()
                                        val h = stagePx.height.coerceAtLeast(1).toFloat()
                                        val dx = drag.x / w
                                        val dy = drag.y / h
                                        val minSpan = 0.16f
                                        when (activeHandle) {
                                            CropDragHandle.MOVE -> {
                                                val bw = cropRight - cropLeft
                                                val bh = cropBottom - cropTop
                                                val nl = (cropLeft + dx).coerceIn(0f, 1f - bw)
                                                val nt = (cropTop + dy).coerceIn(0f, 1f - bh)
                                                cropLeft = nl
                                                cropRight = nl + bw
                                                cropTop = nt
                                                cropBottom = nt + bh
                                            }
                                            CropDragHandle.TOP_LEFT -> {
                                                cropLeft = (cropLeft + dx).coerceIn(0f, cropRight - minSpan)
                                                cropTop = (cropTop + dy).coerceIn(0f, cropBottom - minSpan)
                                                activeAspect = CropAspectPreset.FREE
                                            }
                                            CropDragHandle.TOP_RIGHT -> {
                                                cropRight = (cropRight + dx).coerceIn(cropLeft + minSpan, 1f)
                                                cropTop = (cropTop + dy).coerceIn(0f, cropBottom - minSpan)
                                                activeAspect = CropAspectPreset.FREE
                                            }
                                            CropDragHandle.BOTTOM_LEFT -> {
                                                cropLeft = (cropLeft + dx).coerceIn(0f, cropRight - minSpan)
                                                cropBottom = (cropBottom + dy).coerceIn(cropTop + minSpan, 1f)
                                                activeAspect = CropAspectPreset.FREE
                                            }
                                            CropDragHandle.BOTTOM_RIGHT -> {
                                                cropRight = (cropRight + dx).coerceIn(cropLeft + minSpan, 1f)
                                                cropBottom = (cropBottom + dy).coerceIn(cropTop + minSpan, 1f)
                                                activeAspect = CropAspectPreset.FREE
                                            }
                                            CropDragHandle.NONE -> Unit
                                        }
                                    },
                                    onDragEnd = { activeHandle = CropDragHandle.NONE },
                                    onDragCancel = { activeHandle = CropDragHandle.NONE }
                                )
                            }
                    ) {
                        val bmp = previewBitmap
                        if (bmp != null) {
                            Image(
                                bitmap = bmp.asImageBitmap(),
                                contentDescription = "Crop and trim preview",
                                contentScale = ContentScale.FillBounds,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color(0xFF121826)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("Loading preview...", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                            }
                        }

                        // Dimmed mask + interactive crop frame + handles
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val l = cropLeft * size.width
                            val t = cropTop * size.height
                            val r = cropRight * size.width
                            val b = cropBottom * size.height
                            val dimColor = Color.Black.copy(alpha = 0.56f)

                            if (t > 0f) drawRect(dimColor, Offset.Zero, Size(size.width, t))
                            if (b < size.height) drawRect(dimColor, Offset(0f, b), Size(size.width, size.height - b))
                            if (l > 0f) drawRect(dimColor, Offset(0f, t), Size(l, b - t))
                            if (r < size.width) drawRect(dimColor, Offset(r, t), Size(size.width - r, b - t))

                            // Rule-of-thirds grid inside crop window
                            val bw = r - l
                            val bh = b - t
                            val gridColor = Color.White.copy(alpha = 0.28f)
                            drawLine(gridColor, Offset(l + bw / 3f, t), Offset(l + bw / 3f, b), strokeWidth = 1f)
                            drawLine(gridColor, Offset(l + 2f * bw / 3f, t), Offset(l + 2f * bw / 3f, b), strokeWidth = 1f)
                            drawLine(gridColor, Offset(l, t + bh / 3f), Offset(r, t + bh / 3f), strokeWidth = 1f)
                            drawLine(gridColor, Offset(l, t + 2f * bh / 3f), Offset(r, t + 2f * bh / 3f), strokeWidth = 1f)

                            drawRect(
                                color = BroadcastCyan,
                                topLeft = Offset(l, t),
                                size = Size(bw, bh),
                                style = Stroke(width = 3f)
                            )

                            val cornerR = 9f
                            drawCircle(BreakingAmber, cornerR, Offset(l, t))
                            drawCircle(BreakingAmber, cornerR, Offset(r, t))
                            drawCircle(BreakingAmber, cornerR, Offset(l, b))
                            drawCircle(BreakingAmber, cornerR, Offset(r, b))
                        }
                    }
                }

                // Crop Aspect Preset Chips + Reset Crop
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Crop Frame (Drag corners)", style = MaterialTheme.typography.labelLarge, color = TextPrimary)
                    TextButton(
                        onClick = {
                            cropLeft = 0f
                            cropTop = 0f
                            cropRight = 1f
                            cropBottom = 1f
                            activeAspect = CropAspectPreset.FREE
                        },
                        modifier = Modifier.testTag("trim_crop_reset_button")
                    ) {
                        Icon(Icons.Default.RestartAlt, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Reset Crop", color = BroadcastCyan)
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(CropAspectPreset.entries) { preset ->
                        FilterChip(
                            selected = activeAspect == preset,
                            onClick = {
                                activeAspect = preset
                                val targetRatio = preset.ratio
                                if (targetRatio == null) {
                                    cropLeft = 0f
                                    cropTop = 0f
                                    cropRight = 1f
                                    cropBottom = 1f
                                } else {
                                    // Compute largest centered crop matching targetRatio in normalized source coordinates
                                    val normalizedRatio = targetRatio / mediaRatio
                                    val wNorm: Float
                                    val hNorm: Float
                                    if (normalizedRatio >= 1f) {
                                        wNorm = 1f
                                        hNorm = (1f / normalizedRatio).coerceIn(0.20f, 1f)
                                    } else {
                                        wNorm = normalizedRatio.coerceIn(0.20f, 1f)
                                        hNorm = 1f
                                    }
                                    cropLeft = ((1f - wNorm) / 2f).coerceIn(0f, 0.8f)
                                    cropRight = (cropLeft + wNorm).coerceIn(cropLeft + 0.16f, 1f)
                                    cropTop = ((1f - hNorm) / 2f).coerceIn(0f, 0.8f)
                                    cropBottom = (cropTop + hNorm).coerceIn(cropTop + 0.16f, 1f)
                                }
                            },
                            label = { Text(preset.label, maxLines = 1) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BroadcastCyan,
                                selectedLabelColor = StudioBlack
                            ),
                            modifier = Modifier.testTag("trim_crop_aspect_${preset.name.lowercase()}")
                        )
                    }
                }

                // Video Trim Filmstrip + RangeSlider
                if (isVideo) {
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
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = { isPreviewPlaying = !isPreviewPlaying },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Icon(
                                            imageVector = if (isPreviewPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                            contentDescription = if (isPreviewPlaying) "Pause clip preview" else "Play clip preview",
                                            tint = BroadcastCyan
                                        )
                                    }
                                    Text(
                                        text = "Trim: ${formatMs(trimStartMs)} - ${formatMs(trimEndMs)}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = TextPrimary
                                    )
                                }
                                Text(
                                    text = "Length: ${formatMs((trimEndMs - trimStartMs).coerceAtLeast(800L))}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = BreakingAmber,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            if (filmstripFrames.isNotEmpty()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(42.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .border(1.dp, StudioOutline, RoundedCornerShape(8.dp))
                                ) {
                                    filmstripFrames.forEachIndexed { idx, frame ->
                                        Image(
                                            bitmap = frame.asImageBitmap(),
                                            contentDescription = "Filmstrip frame $idx",
                                            contentScale = ContentScale.Crop,
                                            modifier = Modifier
                                                .weight(1f)
                                                .fillMaxHeight()
                                        )
                                    }
                                }
                            }

                            RangeSlider(
                                value = trimStartMs.toFloat()..trimEndMs.toFloat(),
                                onValueChange = { range ->
                                    isPreviewPlaying = false
                                    val s = range.start.toLong().coerceIn(0L, (safeSourceDur - 800L).coerceAtLeast(0L))
                                    val e = range.endInclusive.toLong().coerceIn((s + 800L).coerceAtMost(safeSourceDur), safeSourceDur)
                                    val oldS = trimStartMs
                                    trimStartMs = s
                                    trimEndMs = e
                                    previewPlayMs = if (abs(s - oldS) > 40L) s else e
                                },
                                valueRange = 0f..safeSourceDur.toFloat(),
                                colors = SliderDefaults.colors(
                                    thumbColor = NewsCrimson,
                                    activeTrackColor = NewsCrimson
                                ),
                                modifier = Modifier.testTag("video_trim_range_slider")
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        trimEndMs = (trimStartMs + 5000L).coerceAtMost(safeSourceDur)
                                        previewPlayMs = trimStartMs
                                    },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("5s", style = MaterialTheme.typography.labelSmall)
                                }
                                OutlinedButton(
                                    onClick = {
                                        trimEndMs = (trimStartMs + 10_000L).coerceAtMost(safeSourceDur)
                                        previewPlayMs = trimStartMs
                                    },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("10s", style = MaterialTheme.typography.labelSmall)
                                }
                                OutlinedButton(
                                    onClick = {
                                        trimStartMs = 0L
                                        trimEndMs = safeSourceDur
                                        previewPlayMs = 0L
                                    },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text("Full Clip", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }

                // Bottom Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onCancel,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("trim_crop_cancel_button")
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            onConfirm(
                                trimStartMs,
                                trimEndMs.coerceAtLeast(trimStartMs + 800L),
                                cropLeft.coerceIn(0f, 0.85f),
                                cropTop.coerceIn(0f, 0.85f),
                                cropRight.coerceIn(cropLeft + 0.15f, 1f),
                                cropBottom.coerceIn(cropTop + 0.15f, 1f)
                            )
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = NewsCrimson),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1.4f)
                            .minimumInteractiveComponentSize()
                            .testTag("trim_crop_confirm_button")
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(if (queueTotal > 1 && queueIndex < queueTotal - 1) "Apply & Next" else "Apply & Add")
                    }
                }
            }
        }
    }
}
