package com.example.engine

import android.content.Context
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import com.example.model.CameraPreset
import com.example.model.SceneSlotConfig
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Style-locked flat-vector Canvas fallback renderer for `assets/pack_manifest.json` items.
 *
 * Palette lock:
 * - Dark Navy (#0B1220) / Charcoal (#111827) backdrops
 * - Muted Gold/Amber (#E8A548) highlights
 * - Alert Red (#DC2626) accents
 * - Crisp Monochrome (#CBD5E1) flat-vector strokes
 * - Symbolic / institutional cutouts only (never caricatures of real individuals)
 */
object PackCanvasFallbackRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val layoutTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)
    private val rectF = RectF()
    private val path = Path()

    private val NAVY_DARK = Color.rgb(11, 18, 32)
    private val CHARCOAL = Color.rgb(17, 24, 39)
    private val SLATE_CARD = Color.rgb(24, 34, 52)
    private val GOLD_MUTED = Color.rgb(232, 165, 72)
    private val ALERT_RED = Color.rgb(220, 38, 38)
    private val MONO_STROKE = Color.rgb(203, 213, 225)
    private val TEXT_LIGHT = Color.rgb(248, 250, 252)

    /**
     * Renders a complete 3-slot style-locked scene:
     * Slot 1: Background (Map Layer Pack or Dark Navy/Charcoal Documentary Grid)
     * Slot 2: Hero Subject (1 Symbolic/Institutional Cutout, Split/VS Panel, or Editorial KPI Card)
     * Overlay: Documentary Gold Frame / Alert Border (strictly respecting [SafeZones9x16])
     */
    fun drawSceneSlots(
        context: Context?,
        canvas: Canvas,
        w: Int,
        h: Int,
        slots: SceneSlotConfig,
        clipTitle: String,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface,
        monoFace: Typeface
    ) {
        val manifest = PackManifestLoader.load(context)
        val bgEntry = manifest.findById(slots.backgroundSlotId)
        val heroEntry = manifest.findById(slots.heroSubjectSlotId)
        val overlayEntry = manifest.findById(slots.overlaySlotId)
        val p = progress.coerceIn(0f, 1f)
        val a = alpha.coerceIn(0, 255)
        if (a <= 2) return

        val stageRect = if (h > w) {
            SafeZones9x16.mainVisualStageZone.scaledTo(w, h)
        } else {
            SafeRect(w * 0.08f, h * 0.14f, w * 0.92f, h * 0.78f)
        }

        // Camera Preset transform applied smoothly around the stage center
        val camScale: Float
        val camTx: Float
        val camTy: Float
        when (slots.cameraPreset) {
            CameraPreset.SLOW_ZOOM_IN -> {
                camScale = 1.0f + 0.075f * easeInOut(p)
                camTx = 0f
                camTy = 0f
            }
            CameraPreset.PAN_LEFT_TO_RIGHT -> {
                camScale = 1.05f
                camTx = w * (-0.022f + 0.044f * easeInOut(p))
                camTy = 0f
            }
            CameraPreset.FOCUS_PULSE -> {
                val pulse = sin(p * PI.toFloat()).coerceIn(0f, 1f)
                camScale = 1.0f + 0.055f * pulse
                camTx = 0f
                camTy = 0f
            }
            CameraPreset.HOLD_ZOOM -> {
                // Strictly bounded <= 1.06x per RenderGuard contract
                camScale = (1.0f + 0.06f * easeOut(p)).coerceIn(1.0f, RenderGuard.MAX_HOLD_ZOOM)
                camTx = 0f
                camTy = 0f
            }
            CameraPreset.SPLIT_VS_COMPOSER -> {
                camScale = 1.0f + 0.025f * easeOut(p)
                camTx = 0f
                camTy = 0f
            }
        }

        canvas.save()
        canvas.translate(camTx, camTy)
        canvas.scale(camScale, camScale, stageRect.centerX, stageRect.centerY)

        // -----------------------------------------------------------------
        // SLOT 1: Background (Map Layer Pack OR Dark Navy/Charcoal Grid)
        // -----------------------------------------------------------------
        val isMapBg = bgEntry?.kind == PackItemKind.MAP ||
            slots.mapDistrictId.isNotBlank() ||
            slots.mapRouteId.isNotBlank() ||
            slots.backgroundSlotId.startsWith("map_")

        if (isMapBg) {
            SouthAsiaMapLayerPack.drawMapLayer(
                canvas = canvas,
                w = w,
                h = h,
                districtId = slots.mapDistrictId,
                routeId = slots.mapRouteId,
                mapSymbol = bgEntry?.fallbackSymbol ?: slots.backgroundSlotId,
                titleBn = bgEntry?.bnLabel.orEmpty().ifBlank { clipTitle },
                progress = p,
                localMs = localMs,
                alpha = a,
                bengaliFace = bengaliFace,
                monoFace = monoFace
            )
        } else {
            drawStyleLockedBackdrop(
                canvas = canvas,
                w = w,
                h = h,
                symbol = bgEntry?.fallbackSymbol ?: "BG_NAVY_GRID",
                localMs = localMs,
                alpha = a
            )
        }

        // -----------------------------------------------------------------
        // SLOT 2: Hero Subject (1 Cutout / Split-VS Composer / Clean Editorial Card)
        // -----------------------------------------------------------------
        if (slots.cameraPreset == CameraPreset.SPLIT_VS_COMPOSER) {
            drawSplitVsComposer(
                canvas = canvas,
                stageRect = stageRect,
                leftLabel = slots.splitLeftLabel.ifBlank { "পক্ষ ক" },
                rightLabel = slots.splitRightLabel.ifBlank { "পক্ষ খ" },
                progress = p,
                alpha = a,
                bengaliFace = bengaliFace,
                headlineFace = headlineFace
            )
        } else if (heroEntry != null && heroEntry.kind == PackItemKind.CUTOUT) {
            val res = PackManifestLoader.resolveAssetOrFallback(heroEntry, context)
            val drawnBitmap = if (!res.useCanvasFallback && res.resolvedAssetPath != null && context != null) {
                tryDrawAssetBitmap(context, res.resolvedAssetPath, canvas, stageRect, heroEntry.anchor, a)
            } else {
                false
            }
            if (!drawnBitmap) {
                drawInstitutionalCutoutFallback(
                    canvas = canvas,
                    stageRect = stageRect,
                    entry = heroEntry,
                    isOverMap = isMapBg,
                    progress = p,
                    localMs = localMs,
                    alpha = a,
                    bengaliFace = bengaliFace,
                    monoFace = monoFace
                )
            }
        } else if (!isMapBg && (slots.usedEditorialFallback || slots.heroSubjectSlotId == "editorial_card")) {
            drawCleanEditorialCard(
                canvas = canvas,
                stageRect = stageRect,
                headlineText = clipTitle.ifBlank { "বিশেষ প্রতিবেদন" },
                progress = p,
                alpha = a,
                bengaliFace = bengaliFace,
                headlineFace = headlineFace,
                monoFace = monoFace
            )
        }

        canvas.restore()

        // -----------------------------------------------------------------
        // Documentary Frame / Alert Overlay (non-intrusive border inside stage)
        // -----------------------------------------------------------------
        if (overlayEntry != null && !isMapBg) {
            drawDocumentaryFrameOverlay(
                canvas = canvas,
                stageRect = stageRect,
                symbol = overlayEntry.fallbackSymbol,
                alpha = a
            )
        }
    }

    private fun tryDrawAssetBitmap(
        context: Context,
        assetPath: String,
        canvas: Canvas,
        stageRect: SafeRect,
        anchor: PackAnchor,
        alpha: Int
    ): Boolean {
        return runCatching {
            context.assets.open(assetPath).use { stream ->
                val bmp = BitmapFactory.decodeStream(stream) ?: return false
                val cx = when (anchor) {
                    PackAnchor.LEFT -> stageRect.left + stageRect.width * 0.28f
                    PackAnchor.RIGHT -> stageRect.left + stageRect.width * 0.72f
                    else -> stageRect.centerX
                }
                val cy = stageRect.centerY
                val box = minOf(stageRect.width, stageRect.height) * 0.56f
                rectF.set(cx - box * 0.5f, cy - box * 0.5f, cx + box * 0.5f, cy + box * 0.5f)
                fillPaint.alpha = alpha
                canvas.drawBitmap(bmp, null, rectF, fillPaint)
                bmp.recycle()
                true
            }
        }.getOrDefault(false)
    }

    private fun drawStyleLockedBackdrop(
        canvas: Canvas,
        w: Int,
        h: Int,
        symbol: String,
        localMs: Long,
        alpha: Int
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val topColor = when {
            symbol.contains("CRIMSON") || symbol.contains("ALERT") -> Color.rgb(34, 14, 22)
            symbol.contains("CHARCOAL") || symbol.contains("COURT") || symbol.contains("SOMBER") -> CHARCOAL
            symbol.contains("AMBER") || symbol.contains("ARCHIVE") -> Color.rgb(24, 22, 20)
            else -> NAVY_DARK
        }
        fillPaint.shader = LinearGradient(0f, 0f, wf, hf, topColor, NAVY_DARK, Shader.TileMode.CLAMP)
        fillPaint.alpha = alpha
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)
        fillPaint.shader = null

        // Subtle monochrome architectural/editorial grid
        val step = (minOf(wf, hf) * 0.08f).coerceAtLeast(32f)
        strokePaint.color = Color.argb((alpha * 0.12f).toInt(), 203, 213, 225)
        strokePaint.strokeWidth = 1.2f
        strokePaint.pathEffect = null
        var x = step
        while (x < wf) {
            canvas.drawLine(x, 0f, x, hf, strokePaint)
            x += step
        }
        var y = step
        while (y < hf) {
            canvas.drawLine(0f, y, wf, y, strokePaint)
            y += step
        }

        // Subtle radar/archive ring accent
        if (symbol.contains("RADAR") || symbol.contains("MARITIME") || symbol.contains("CYBER")) {
            val cx = wf * 0.5f
            val cy = hf * 0.36f
            val maxR = minOf(wf, hf) * 0.36f
            strokePaint.color = Color.argb((alpha * 0.18f).toInt(), 232, 165, 72)
            strokePaint.strokeWidth = 1.6f
            canvas.drawCircle(cx, cy, maxR * 0.55f, strokePaint)
            canvas.drawCircle(cx, cy, maxR, strokePaint)
            val deg = ((localMs % 4000L) / 4000f) * 360f
            val rad = Math.toRadians(deg.toDouble()).toFloat()
            canvas.drawLine(cx, cy, cx + cos(rad) * maxR, cy + sin(rad) * maxR, strokePaint)
        }
    }

    private fun drawInstitutionalCutoutFallback(
        canvas: Canvas,
        stageRect: SafeRect,
        entry: PackManifestEntry,
        isOverMap: Boolean,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val enter = easeOut((progress / 0.25f).coerceIn(0f, 1f))
        val cx = when {
            isOverMap -> stageRect.right - stageRect.width * 0.22f
            entry.anchor == PackAnchor.LEFT -> stageRect.left + stageRect.width * 0.30f
            entry.anchor == PackAnchor.RIGHT -> stageRect.left + stageRect.width * 0.70f
            else -> stageRect.centerX
        }
        val cy = if (isOverMap) {
            stageRect.top + stageRect.height * 0.24f
        } else {
            stageRect.centerY
        }
        val cardSize = if (isOverMap) {
            minOf(stageRect.width, stageRect.height) * 0.34f
        } else {
            minOf(stageRect.width, stageRect.height) * 0.62f
        }
        val accent = when (entry.mood) {
            PackMood.URGENT, PackMood.SOMBER -> ALERT_RED
            else -> GOLD_MUTED
        }

        canvas.save()
        canvas.translate(cx, cy)
        val scale = 0.90f + 0.10f * enter
        canvas.scale(scale, scale)

        // Flat-vector institutional slate card with crisp monochrome stroke
        val halfW = cardSize * 0.56f
        val halfH = cardSize * 0.46f
        rectF.set(-halfW, -halfH, halfW, halfH)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), Color.red(SLATE_CARD), Color.green(SLATE_CARD), Color.blue(SLATE_CARD))
        canvas.drawRoundRect(rectF, cardSize * 0.08f, cardSize * 0.08f, fillPaint)

        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent))
        strokePaint.strokeWidth = (cardSize * 0.014f).coerceIn(2f, 4.5f)
        strokePaint.pathEffect = null
        canvas.drawRoundRect(rectF, cardSize * 0.08f, cardSize * 0.08f, strokePaint)

        // Draw symbolic monochrome/gold institutional glyph
        val sym = entry.fallbackSymbol.uppercase()
        val glyphR = cardSize * 0.21f
        val glyphCy = -halfH * 0.16f
        drawSymbolicVectorGlyph(canvas, sym, 0f, glyphCy, glyphR, accent, alpha, localMs)

        // Crisp Bengali institutional label inside card
        val label = entry.bnLabel.ifBlank { entry.exactBn.firstOrNull().orEmpty() }
        if (label.isNotBlank()) {
            textPaint.typeface = bengaliFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = (cardSize * 0.115f).coerceIn(13f, 34f)
            val tw = textPaint.measureText(label)
            if (tw > halfW * 1.72f && tw > 1f) {
                textPaint.textSize *= (halfW * 1.72f / tw)
            }
            textPaint.color = Color.argb(alpha, Color.red(TEXT_LIGHT), Color.green(TEXT_LIGHT), Color.blue(TEXT_LIGHT))
            canvas.drawText(label, 0f, halfH * 0.62f, textPaint)
        }

        // Subtle domain tag top-left
        val domainTag = entry.domains.firstOrNull()?.uppercase().orEmpty()
        if (domainTag.isNotBlank() && !isOverMap) {
            textPaint.typeface = monoFace
            textPaint.textSize = (cardSize * 0.062f).coerceIn(9f, 18f)
            textPaint.color = Color.argb((alpha * 0.85f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent))
            canvas.drawText("■ $domainTag", 0f, -halfH * 0.72f, textPaint)
        }

        canvas.restore()
    }

    private fun drawSymbolicVectorGlyph(
        canvas: Canvas,
        sym: String,
        cx: Float,
        cy: Float,
        r: Float,
        accent: Int,
        alpha: Int,
        localMs: Long
    ) {
        strokePaint.color = Color.argb(alpha, Color.red(MONO_STROKE), Color.green(MONO_STROKE), Color.blue(MONO_STROKE))
        strokePaint.strokeWidth = (r * 0.085f).coerceIn(2.2f, 5.5f)
        strokePaint.pathEffect = null
        fillPaint.color = Color.argb((alpha * 0.22f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent))

        when {
            sym.contains("COURT") || sym.contains("PARLIAMENT") || sym.contains("GOV") || sym.contains("CAMPUS") -> {
                // Pediment / dome + 4 institutional pillars + base steps
                path.reset()
                path.moveTo(cx - r * 1.05f, cy - r * 0.35f)
                path.lineTo(cx, cy - r * 0.95f)
                path.lineTo(cx + r * 1.05f, cy - r * 0.35f)
                path.close()
                canvas.drawPath(path, fillPaint)
                canvas.drawPath(path, strokePaint)
                for (i in 0..3) {
                    val px = cx - r * 0.72f + i * (r * 0.48f)
                    canvas.drawLine(px, cy - r * 0.32f, px, cy + r * 0.62f, strokePaint)
                }
                canvas.drawLine(cx - r * 1.05f, cy + r * 0.66f, cx + r * 1.05f, cy + r * 0.66f, strokePaint)
            }
            sym.contains("DOSSIER") || sym.contains("FILE") || sym.contains("TREATY") || sym.contains("NOTICE") -> {
                // Documentary file folder + sealed horizontal rules + gold stamp circle
                rectF.set(cx - r * 0.78f, cy - r * 0.85f, cx + r * 0.78f, cy + r * 0.85f)
                canvas.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
                canvas.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)
                for (row in 0..2) {
                    val ry = cy - r * 0.38f + row * r * 0.32f
                    canvas.drawLine(cx - r * 0.48f, ry, cx + r * 0.48f, ry, strokePaint)
                }
                strokePaint.color = Color.argb(alpha, Color.red(accent), Color.green(accent), Color.blue(accent))
                canvas.drawCircle(cx + r * 0.36f, cy + r * 0.45f, r * 0.22f, strokePaint)
            }
            sym.contains("POLICE") || sym.contains("SHIELD") || sym.contains("AUDIT") || sym.contains("SEAL") -> {
                // Institutional shield / official seal
                path.reset()
                path.moveTo(cx, cy - r * 0.95f)
                path.lineTo(cx + r * 0.82f, cy - r * 0.55f)
                path.lineTo(cx + r * 0.68f, cy + r * 0.32f)
                path.lineTo(cx, cy + r * 0.95f)
                path.lineTo(cx - r * 0.68f, cy + r * 0.32f)
                path.lineTo(cx - r * 0.82f, cy - r * 0.55f)
                path.close()
                canvas.drawPath(path, fillPaint)
                canvas.drawPath(path, strokePaint)
                strokePaint.color = Color.argb(alpha, Color.red(accent), Color.green(accent), Color.blue(accent))
                canvas.drawCircle(cx, cy - r * 0.05f, r * 0.28f, strokePaint)
            }
            sym.contains("STAT") || sym.contains("MARKET") || sym.contains("BANK") || sym.contains("CURRENCY") -> {
                // Ascending flat-vector KPI bar chart + trend arrow
                val bars = floatArrayOf(0.45f, 0.72f, 0.58f, 1.0f)
                val bw = r * 0.32f
                bars.forEachIndexed { idx, bh ->
                    val bx = cx - r * 0.85f + idx * r * 0.46f
                    val top = cy + r * 0.68f - r * 1.25f * bh
                    rectF.set(bx, top, bx + bw, cy + r * 0.68f)
                    fillPaint.color = if (idx == bars.lastIndex) {
                        Color.argb((alpha * 0.85f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent))
                    } else {
                        Color.argb((alpha * 0.30f).toInt(), Color.red(MONO_STROKE), Color.green(MONO_STROKE), Color.blue(MONO_STROKE))
                    }
                    canvas.drawRoundRect(rectF, 4f, 4f, fillPaint)
                    canvas.drawRoundRect(rectF, 4f, 4f, strokePaint)
                }
                canvas.drawLine(cx - r * 0.95f, cy + r * 0.70f, cx + r * 0.95f, cy + r * 0.70f, strokePaint)
            }
            sym.contains("BORDER") || sym.contains("PORT") || sym.contains("RADAR") || sym.contains("CYCLONE") -> {
                // Concentric tactical radar / port scan rings + sweep line
                canvas.drawCircle(cx, cy, r * 0.90f, fillPaint)
                canvas.drawCircle(cx, cy, r * 0.90f, strokePaint)
                canvas.drawCircle(cx, cy, r * 0.48f, strokePaint)
                canvas.drawLine(cx - r * 0.95f, cy, cx + r * 0.95f, cy, strokePaint)
                canvas.drawLine(cx, cy - r * 0.95f, cx, cy + r * 0.95f, strokePaint)
                val deg = ((localMs % 2800L) / 2800f) * 360f
                val rad = Math.toRadians(deg.toDouble()).toFloat()
                strokePaint.color = Color.argb(alpha, Color.red(accent), Color.green(accent), Color.blue(accent))
                canvas.drawLine(cx, cy, cx + cos(rad) * r * 0.88f, cy + sin(rad) * r * 0.88f, strokePaint)
            }
            sym.contains("ACCIDENT") || sym.contains("FIRE") || sym.contains("ALERT") || sym.contains("PROTEST") -> {
                // Clean flat-vector warning triangle + exclamation indicator
                path.reset()
                path.moveTo(cx, cy - r * 0.92f)
                path.lineTo(cx + r * 0.92f, cy + r * 0.72f)
                path.lineTo(cx - r * 0.92f, cy + r * 0.72f)
                path.close()
                canvas.drawPath(path, fillPaint)
                strokePaint.color = Color.argb(alpha, Color.red(accent), Color.green(accent), Color.blue(accent))
                canvas.drawPath(path, strokePaint)
                canvas.drawLine(cx, cy - r * 0.30f, cx, cy + r * 0.25f, strokePaint)
                fillPaint.color = Color.argb(alpha, Color.red(TEXT_LIGHT), Color.green(TEXT_LIGHT), Color.blue(TEXT_LIGHT))
                canvas.drawCircle(cx, cy + r * 0.48f, r * 0.08f, fillPaint)
            }
            else -> {
                // Documentary institutional crest / timeline seal
                canvas.drawCircle(cx, cy, r * 0.85f, fillPaint)
                canvas.drawCircle(cx, cy, r * 0.85f, strokePaint)
                strokePaint.color = Color.argb(alpha, Color.red(accent), Color.green(accent), Color.blue(accent))
                canvas.drawCircle(cx, cy, r * 0.52f, strokePaint)
                canvas.drawLine(cx - r * 0.32f, cy, cx + r * 0.32f, cy, strokePaint)
                canvas.drawLine(cx, cy - r * 0.32f, cx, cy + r * 0.32f, strokePaint)
            }
        }
    }

    private fun drawSplitVsComposer(
        canvas: Canvas,
        stageRect: SafeRect,
        leftLabel: String,
        rightLabel: String,
        progress: Float,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface
    ) {
        val enter = easeOut((progress / 0.30f).coerceIn(0f, 1f))
        val panelW = stageRect.width * 0.44f
        val panelH = stageRect.height * 0.56f
        val cy = stageRect.centerY
        val slideOffset = (1f - enter) * stageRect.width * 0.08f

        // Left Slate Panel (Muted Gold Accent)
        rectF.set(
            stageRect.centerX - panelW - stageRect.width * 0.02f - slideOffset,
            cy - panelH * 0.5f,
            stageRect.centerX - stageRect.width * 0.02f - slideOffset,
            cy + panelH * 0.5f
        )
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 20, 30, 48)
        canvas.drawRoundRect(rectF, 18f, 18f, fillPaint)
        strokePaint.color = Color.argb(alpha, Color.red(GOLD_MUTED), Color.green(GOLD_MUTED), Color.blue(GOLD_MUTED))
        strokePaint.strokeWidth = 3f
        canvas.drawRoundRect(rectF, 18f, 18f, strokePaint)
        textPaint.typeface = bengaliFace
        textPaint.textSize = (stageRect.width * 0.052f).coerceIn(16f, 44f)
        textPaint.color = Color.argb(alpha, Color.red(TEXT_LIGHT), Color.green(TEXT_LIGHT), Color.blue(TEXT_LIGHT))
        canvas.drawText(leftLabel.take(16), rectF.centerX(), rectF.centerY() + textPaint.textSize * 0.34f, textPaint)

        // Right Slate Panel (Alert Red Accent)
        rectF.set(
            stageRect.centerX + stageRect.width * 0.02f + slideOffset,
            cy - panelH * 0.5f,
            stageRect.centerX + panelW + stageRect.width * 0.02f + slideOffset,
            cy + panelH * 0.5f
        )
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 32, 18, 26)
        canvas.drawRoundRect(rectF, 18f, 18f, fillPaint)
        strokePaint.color = Color.argb(alpha, Color.red(ALERT_RED), Color.green(ALERT_RED), Color.blue(ALERT_RED))
        canvas.drawRoundRect(rectF, 18f, 18f, strokePaint)
        canvas.drawText(rightLabel.take(16), rectF.centerX(), rectF.centerY() + textPaint.textSize * 0.34f, textPaint)

        // Center VS Medallion
        val vsR = (stageRect.width * 0.075f).coerceIn(22f, 64f)
        fillPaint.color = Color.argb(alpha, Color.red(GOLD_MUTED), Color.green(GOLD_MUTED), Color.blue(GOLD_MUTED))
        canvas.drawCircle(stageRect.centerX, cy, vsR, fillPaint)
        textPaint.typeface = headlineFace
        textPaint.textSize = vsR * 0.92f
        textPaint.color = Color.argb(alpha, 11, 18, 32)
        canvas.drawText("VS", stageRect.centerX, cy + textPaint.textSize * 0.34f, textPaint)
    }

    private fun drawCleanEditorialCard(
        canvas: Canvas,
        stageRect: SafeRect,
        headlineText: String,
        progress: Float,
        alpha: Int,
        bengaliFace: Typeface,
        headlineFace: Typeface,
        monoFace: Typeface
    ) {
        val enter = easeOut((progress / 0.25f).coerceIn(0f, 1f))
        val cardW = stageRect.width * 0.90f
        val cardH = stageRect.height * 0.54f
        val cx = stageRect.centerX
        val cy = stageRect.centerY

        rectF.set(cx - cardW * 0.5f, cy - cardH * 0.5f, cx + cardW * 0.5f, cy + cardH * 0.5f)
        fillPaint.color = Color.argb((alpha * 0.94f).toInt(), Color.red(CHARCOAL), Color.green(CHARCOAL), Color.blue(CHARCOAL))
        canvas.drawRoundRect(rectF, 22f, 22f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.78f).toInt(), Color.red(GOLD_MUTED), Color.green(GOLD_MUTED), Color.blue(GOLD_MUTED))
        strokePaint.strokeWidth = 2.6f
        canvas.drawRoundRect(rectF, 22f, 22f, strokePaint)

        // Animated gold top rule
        fillPaint.color = Color.argb(alpha, Color.red(GOLD_MUTED), Color.green(GOLD_MUTED), Color.blue(GOLD_MUTED))
        val barW = (cardW - 56f) * enter
        canvas.drawRect(rectF.left + 28f, rectF.top + 26f, rectF.left + 28f + barW, rectF.top + 34f, fillPaint)

        textPaint.typeface = monoFace
        textPaint.textSize = (cardW * 0.032f).coerceIn(11f, 24f)
        textPaint.color = Color.argb(alpha, Color.red(GOLD_MUTED), Color.green(GOLD_MUTED), Color.blue(GOLD_MUTED))
        canvas.drawText("EDITORIAL BRIEF • DOCUMENTARY", cx, rectF.top + 68f, textPaint)

        val phrase = headlineText.trim().ifBlank { "বিশেষ প্রতিবেদন" }
        layoutTextPaint.typeface = if (phrase.any { it in '\u0980'..'\u09FF' }) bengaliFace else headlineFace
        layoutTextPaint.color = Color.argb(alpha, Color.red(TEXT_LIGHT), Color.green(TEXT_LIGHT), Color.blue(TEXT_LIGHT))
        layoutTextPaint.textSize = (cardW * 0.062f).coerceIn(18f, 46f)
        val maxTextW = (cardW * 0.84f).toInt().coerceAtLeast(64)
        val layout = StaticLayout.Builder
            .obtain(phrase, 0, phrase.length, layoutTextPaint, maxTextW)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(0f, 1.2f)
            .setMaxLines(3)
            .build()
        canvas.save()
        canvas.translate(cx - maxTextW * 0.5f, cy + 12f - layout.height * 0.5f)
        layout.draw(canvas)
        canvas.restore()
    }

    private fun drawDocumentaryFrameOverlay(
        canvas: Canvas,
        stageRect: SafeRect,
        symbol: String,
        alpha: Int
    ) {
        val color = if (symbol.contains("ALERT")) ALERT_RED else GOLD_MUTED
        strokePaint.color = Color.argb((alpha * 0.55f).toInt(), Color.red(color), Color.green(color), Color.blue(color))
        strokePaint.strokeWidth = 2.2f
        strokePaint.pathEffect = null

        val pad = 10f
        val corner = 26f
        val l = stageRect.left + pad
        val t = stageRect.top + pad
        val r = stageRect.right - pad
        val b = stageRect.bottom - pad

        // Crisp documentary viewfinder L-brackets (zero visual obstruction)
        canvas.drawLine(l, t, l + corner, t, strokePaint)
        canvas.drawLine(l, t, l, t + corner, strokePaint)
        canvas.drawLine(r - corner, t, r, t, strokePaint)
        canvas.drawLine(r, t, r, t + corner, strokePaint)
        canvas.drawLine(l, b - corner, l, b, strokePaint)
        canvas.drawLine(l, b, l + corner, b, strokePaint)
        canvas.drawLine(r - corner, b, r, b, strokePaint)
        canvas.drawLine(r, b - corner, r, b, strokePaint)
    }

    private fun easeOut(t: Float): Float {
        val inv = 1f - t.coerceIn(0f, 1f)
        return 1f - inv * inv * inv
    }

    private fun easeInOut(t: Float): Float {
        val x = t.coerceIn(0f, 1f)
        return x * x * (3f - 2f * x)
    }
}
