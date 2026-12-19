package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

data class MapRouteSpec(
    val id: String,
    val bnTitle: String,
    val fromLabelBn: String,
    val toLabelBn: String,
    val fromXNorm: Float,
    val fromYNorm: Float,
    val toXNorm: Float,
    val toYNorm: Float,
    val isAlertRoute: Boolean = false
)

data class CaptionSafeMapPin(
    val labelBn: String,
    val xNorm: Float,
    val yNorm: Float,
    val isPrimary: Boolean = true
)

/**
 * Map Layer Pack extending the 64-district / 8-division [BangladeshGeoAtlas] with:
 * - India–Bangladesh & South Asia border outlines
 * - Separate division/district highlight masks
 * - Pin/arrow markers & animated dashed routes
 * - Caption-safe label coordinates clamped strictly inside [SafeZones9x16.mainVisualStageZone].
 */
object SouthAsiaMapLayerPack {

    // Normalized (0..1) regional border polylines inside the map stage box
    val bangladeshOutlineNorm: List<Pair<Float, Float>> = listOf(
        0.34f to 0.14f, 0.43f to 0.12f, 0.50f to 0.22f, 0.62f to 0.28f,
        0.74f to 0.30f, 0.78f to 0.38f, 0.68f to 0.48f, 0.69f to 0.57f,
        0.77f to 0.68f, 0.80f to 0.84f, 0.74f to 0.88f, 0.66f to 0.72f,
        0.58f to 0.72f, 0.50f to 0.75f, 0.41f to 0.74f, 0.35f to 0.68f,
        0.34f to 0.55f, 0.28f to 0.46f, 0.27f to 0.34f, 0.31f to 0.22f
    )

    // India border arc wrapping West Bengal, Assam, Meghalaya, Tripura & Mizoram
    val indiaBorderArcNorm: List<Pair<Float, Float>> = listOf(
        0.10f to 0.74f, 0.16f to 0.56f, 0.20f to 0.38f, 0.24f to 0.20f,
        0.36f to 0.08f, 0.56f to 0.12f, 0.78f to 0.18f, 0.88f to 0.34f,
        0.84f to 0.54f, 0.86f to 0.70f
    )

    // Myanmar southeastern border strip (Cox's Bazar / Teknaf / Bandarban)
    val myanmarBorderNorm: List<Pair<Float, Float>> = listOf(
        0.86f to 0.70f, 0.89f to 0.82f, 0.84f to 0.92f
    )

    // Predefined dashed editorial routes
    val routes: Map<String, MapRouteSpec> = listOf(
        MapRouteSpec(
            id = "MAP_ROUTE_DHAKA_CTG",
            bnTitle = "ঢাকা–চট্টগ্রাম করিডোর",
            fromLabelBn = "ঢাকা",
            toLabelBn = "চট্টগ্রাম",
            fromXNorm = 0.51f,
            fromYNorm = 0.49f,
            toXNorm = 0.73f,
            toYNorm = 0.68f
        ),
        MapRouteSpec(
            id = "MAP_ROUTE_BENAPOLE",
            bnTitle = "ঢাকা–বেনাপোল–সীমান্ত রুট",
            fromLabelBn = "ঢাকা",
            toLabelBn = "বেনাপোল",
            fromXNorm = 0.51f,
            fromYNorm = 0.49f,
            toXNorm = 0.32f,
            toYNorm = 0.58f,
            isAlertRoute = true
        ),
        MapRouteSpec(
            id = "MAP_ROUTE_RIVER_BASIN",
            bnTitle = "তিস্তা–ফারাক্কা অববাহিকা",
            fromLabelBn = "তিস্তা/ফারাক্কা",
            toLabelBn = "পদ্মা–যমুনা",
            fromXNorm = 0.24f,
            fromYNorm = 0.22f,
            toXNorm = 0.46f,
            toYNorm = 0.48f,
            isAlertRoute = true
        ),
        MapRouteSpec(
            id = "MAP_BD_INDIA_BORDER",
            bnTitle = "ভারত–বাংলাদেশ সীমান্ত সেক্টর",
            fromLabelBn = "পশ্চিমবঙ্গ",
            toLabelBn = "সীমান্ত পিলার",
            fromXNorm = 0.18f,
            fromYNorm = 0.42f,
            toXNorm = 0.34f,
            toYNorm = 0.44f,
            isAlertRoute = true
        ),
        MapRouteSpec(
            id = "MAP_DISTRICT_COXSBAZAR",
            bnTitle = "কক্সবাজার–টেকনাফ সেক্টর",
            fromLabelBn = "কক্সবাজার",
            toLabelBn = "টেকনাফ",
            fromXNorm = 0.75f,
            fromYNorm = 0.78f,
            toXNorm = 0.80f,
            toYNorm = 0.87f,
            isAlertRoute = true
        ),
        MapRouteSpec(
            id = "MAP_ROUTE_PADMA",
            bnTitle = "ঢাকা–পদ্মা সেতু করিডোর",
            fromLabelBn = "ঢাকা",
            toLabelBn = "মাওয়া–জাজিরা",
            fromXNorm = 0.51f,
            fromYNorm = 0.49f,
            toXNorm = 0.47f,
            toYNorm = 0.58f
        ),
        MapRouteSpec(
            id = "MAP_BAY_OF_BENGAL",
            bnTitle = "বঙ্গোপসাগর উপকূলীয় ট্র্যাক",
            fromLabelBn = "বঙ্গোপসাগর",
            toLabelBn = "উপকূল",
            fromXNorm = 0.50f,
            fromYNorm = 0.89f,
            toXNorm = 0.62f,
            toYNorm = 0.73f,
            isAlertRoute = true
        )
    ).associateBy { it.id }

    /**
     * Computes caption-safe normalized label coordinates inside [SafeZones9x16.mainVisualStageZone].
     */
    fun computeCaptionSafePin(
        districtId: String,
        fallbackLabel: String = "বাংলাদেশ"
    ): CaptionSafeMapPin {
        val district = BangladeshGeoAtlas.findById(districtId)
        val rawX = district?.mapX ?: 0.50f
        val rawY = district?.mapY ?: 0.48f
        // Map into SafeZones9x16.mainVisualStageZone vertical range (0.14..0.53)
        val stageTop = SafeZones9x16.mainVisualStageZone.topNorm() + 0.03f
        val stageBot = SafeZones9x16.mainVisualStageZone.bottomNorm() - 0.04f
        val safeX = rawX.coerceIn(0.16f, 0.84f)
        val safeY = (stageTop + rawY.coerceIn(0.10f, 0.90f) * (stageBot - stageTop))
            .coerceIn(stageTop, stageBot)
        return CaptionSafeMapPin(
            labelBn = district?.bnName ?: fallbackLabel,
            xNorm = safeX,
            yNorm = safeY,
            isPrimary = true
        )
    }

    /**
     * Resolves a regional map route or South Asia border overlay for a given map symbol / text.
     */
    fun resolveRouteForSymbol(symbolOrId: String): MapRouteSpec? {
        val upper = symbolOrId.uppercase()
        routes[upper]?.let { return it }
        return when {
            upper.contains("BORDER") || upper.contains("INDIA") -> routes["MAP_BD_INDIA_BORDER"]
            upper.contains("TEESTA") || upper.contains("FARAKKA") || upper.contains("RIVER") -> routes["MAP_ROUTE_RIVER_BASIN"]
            upper.contains("BENAPOLE") -> routes["MAP_ROUTE_BENAPOLE"]
            upper.contains("COXSBAZAR") || upper.contains("TEKNAF") -> routes["MAP_DISTRICT_COXSBAZAR"]
            upper.contains("PADMA") -> routes["MAP_ROUTE_PADMA"]
            upper.contains("BAY_OF_BENGAL") -> routes["MAP_BAY_OF_BENGAL"]
            upper.contains("DHAKA_CTG") -> routes["MAP_ROUTE_DHAKA_CTG"]
            else -> null
        }
    }

    private val fillPaint by lazy { Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL } }
    private val strokePaint by lazy {
        Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
        }
    }
    private val textPaint by lazy { Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER } }
    private val path by lazy { Path() }
    private val rectF by lazy { RectF() }

    /**
     * Draws the style-locked flat-vector Bangladesh (64-district / 8-division) + South Asia border
     * map layer strictly within [SafeZones9x16.mainVisualStageZone] on 9:16 portrait frames.
     */
    fun drawMapLayer(
        canvas: Canvas,
        w: Int,
        h: Int,
        districtId: String,
        routeId: String,
        mapSymbol: String,
        titleBn: String,
        progress: Float,
        localMs: Long,
        alpha: Int,
        bengaliFace: Typeface,
        monoFace: Typeface
    ) {
        val wf = w.toFloat()
        val hf = h.toFloat()
        val minDim = minOf(wf, hf)
        val stageRect = if (h > w) {
            SafeZones9x16.mainVisualStageZone.scaledTo(w, h)
        } else {
            SafeRect(wf * 0.08f, hf * 0.14f, wf * 0.92f, hf * 0.78f)
        }

        // 1. Style-locked dark navy editorial map backdrop + technical lat/lon grid
        fillPaint.color = Color.argb(alpha, 11, 18, 32) // #0B1220
        canvas.drawRect(0f, 0f, wf, hf, fillPaint)

        strokePaint.color = Color.argb((alpha * 0.14f).toInt(), 203, 213, 225)
        strokePaint.strokeWidth = 1.2f
        strokePaint.pathEffect = null
        val gridStep = (minDim * 0.085f).coerceAtLeast(28f)
        var gx = gridStep
        while (gx < wf) {
            canvas.drawLine(gx, 0f, gx, hf, strokePaint)
            gx += gridStep
        }
        var gy = gridStep
        while (gy < hf) {
            canvas.drawLine(0f, gy, wf, gy, strokePaint)
            gy += gridStep
        }

        val mapW = stageRect.width * 0.92f
        val mapH = stageRect.height * 0.88f
        val mapLeft = stageRect.centerX - mapW * 0.5f
        val mapTop = stageRect.centerY - mapH * 0.5f

        fun px(nx: Float): Float = mapLeft + nx * mapW
        fun py(ny: Float): Float = mapTop + ny * mapH

        val showSouthAsiaContext = mapSymbol.contains("BORDER", true) ||
            mapSymbol.contains("SOUTH_ASIA", true) ||
            mapSymbol.contains("BAY_OF_BENGAL", true) ||
            routeId.isNotBlank()

        // 2. Neighboring South Asia / India & Myanmar border outlines
        if (showSouthAsiaContext) {
            path.reset()
            indiaBorderArcNorm.forEachIndexed { idx, (nx, ny) ->
                if (idx == 0) path.moveTo(px(nx), py(ny)) else path.lineTo(px(nx), py(ny))
            }
            strokePaint.color = Color.argb((alpha * 0.65f).toInt(), 232, 165, 72) // Muted Gold
            strokePaint.strokeWidth = (minDim * 0.0055f).coerceIn(2f, 4.5f)
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(14f, 8f), -(localMs * 0.03f) % 22f)
            canvas.drawPath(path, strokePaint)

            path.reset()
            myanmarBorderNorm.forEachIndexed { idx, (nx, ny) ->
                if (idx == 0) path.moveTo(px(nx), py(ny)) else path.lineTo(px(nx), py(ny))
            }
            strokePaint.color = Color.argb((alpha * 0.58f).toInt(), 220, 38, 38) // Alert Red
            canvas.drawPath(path, strokePaint)
            strokePaint.pathEffect = null

            // Subtle regional labels strictly inside stage bounds
            textPaint.typeface = bengaliFace
            textPaint.textSize = (minDim * 0.025f).coerceIn(10f, 24f)
            textPaint.color = Color.argb((alpha * 0.65f).toInt(), 203, 213, 225)
            canvas.drawText("ভারত", px(0.14f), py(0.32f), textPaint)
            canvas.drawText("বঙ্গোপসাগর", px(0.48f), py(0.92f), textPaint)
            canvas.drawText("মিয়ানমার", px(0.87f), py(0.85f), textPaint)
        }

        // 3. Bangladesh silhouette fill & monochrome crisp vector outline
        path.reset()
        bangladeshOutlineNorm.forEachIndexed { idx, (nx, ny) ->
            if (idx == 0) path.moveTo(px(nx), py(ny)) else path.lineTo(px(nx), py(ny))
        }
        path.close()
        fillPaint.color = Color.argb((alpha * 0.88f).toInt(), 22, 33, 52)
        canvas.drawPath(path, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.90f).toInt(), 203, 213, 225) // Mono stroke
        strokePaint.strokeWidth = (minDim * 0.0045f).coerceIn(1.8f, 3.8f)
        strokePaint.pathEffect = null
        canvas.drawPath(path, strokePaint)

        // 4. Separate highlight mask for focus division & district (from 64-district atlas)
        val focusDistrict = BangladeshGeoAtlas.findById(districtId)
        val focusDivision = focusDistrict?.division ?: inferDivisionFromSymbol(mapSymbol)

        if (focusDivision != null) {
            val divDistricts = BangladeshGeoAtlas.districts.filter { it.division == focusDivision }
            if (divDistricts.isNotEmpty()) {
                val avgX = divDistricts.map { it.mapX }.average().toFloat()
                val avgY = divDistricts.map { it.mapY }.average().toFloat()
                val maskR = minOf(mapW, mapH) * 0.17f
                fillPaint.color = Color.argb((alpha * 0.24f).toInt(), 232, 165, 72) // Muted gold mask
                canvas.drawCircle(px(avgX), py(avgY), maskR, fillPaint)
                strokePaint.color = Color.argb((alpha * 0.78f).toInt(), 232, 165, 72)
                strokePaint.strokeWidth = 2.4f
                canvas.drawCircle(px(avgX), py(avgY), maskR, strokePaint)
            }
        }

        // Subtle 64-district dots
        fillPaint.color = Color.argb((alpha * 0.45f).toInt(), 203, 213, 225)
        BangladeshGeoAtlas.districts.forEach { d ->
            canvas.drawCircle(px(d.mapX), py(d.mapY), 2.3f, fillPaint)
        }

        // 5. Animated dashed route & directional arrow
        val route = resolveRouteForSymbol(routeId.ifBlank { mapSymbol })
        if (route != null) {
            val x1 = px(route.fromXNorm)
            val y1 = py(route.fromYNorm)
            val x2 = px(route.toXNorm)
            val y2 = py(route.toYNorm)
            val t = progress.coerceIn(0.18f, 1f)
            val curX = x1 + (x2 - x1) * t
            val curY = y1 + (y2 - y1) * t

            strokePaint.color = if (route.isAlertRoute) {
                Color.argb(alpha, 220, 38, 38)
            } else {
                Color.argb(alpha, 232, 165, 72)
            }
            strokePaint.strokeWidth = (minDim * 0.007f).coerceIn(2.6f, 5.5f)
            strokePaint.pathEffect = DashPathEffect(floatArrayOf(12f, 8f), -(localMs * 0.04f) % 20f)
            canvas.drawLine(x1, y1, curX, curY, strokePaint)
            strokePaint.pathEffect = null

            // Arrowhead
            val angle = atan2((y2 - y1).toDouble(), (x2 - x1).toDouble())
            val headLen = (minDim * 0.026f).coerceIn(10f, 22f)
            val ax1 = curX - headLen * cos(angle - 0.5).toFloat()
            val ay1 = curY - headLen * sin(angle - 0.5).toFloat()
            val ax2 = curX - headLen * cos(angle + 0.5).toFloat()
            val ay2 = curY - headLen * sin(angle + 0.5).toFloat()
            path.reset()
            path.moveTo(curX, curY)
            path.lineTo(ax1, ay1)
            path.lineTo(ax2, ay2)
            path.close()
            fillPaint.color = strokePaint.color
            canvas.drawPath(path, fillPaint)

            drawPinBadge(canvas, x1, y1, route.fromLabelBn, false, minDim, alpha, bengaliFace, stageRect)
            drawPinBadge(canvas, x2, y2, route.toLabelBn, true, minDim, alpha, bengaliFace, stageRect)
        }

        // 6. Focus District / Primary Pin + Radar Pulse (clamped strictly inside stageRect)
        val pinX = px(focusDistrict?.mapX ?: 0.51f)
        val pinY = py(focusDistrict?.mapY ?: 0.49f)
        val pulse = ((localMs % 1500L) / 1500f)
        strokePaint.color = Color.argb(((1f - pulse) * alpha * 0.85f).toInt().coerceIn(0, 255), 220, 38, 38)
        strokePaint.strokeWidth = 2.8f
        canvas.drawCircle(pinX, pinY, minDim * (0.022f + 0.055f * pulse), strokePaint)
        fillPaint.color = Color.argb(alpha, 220, 38, 38)
        canvas.drawCircle(pinX, pinY, (minDim * 0.015f).coerceIn(6f, 14f), fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        canvas.drawCircle(pinX, pinY, (minDim * 0.006f).coerceIn(2.5f, 6f), fillPaint)

        val pinLabel = focusDistrict?.bnName ?: titleBn.ifBlank { "বাংলাদেশ" }
        drawPinBadge(canvas, pinX, pinY, pinLabel, true, minDim, alpha, bengaliFace, stageRect)

        // Subtle coordinate telemetry top-right of map stage (strictly inside stageRect)
        textPaint.typeface = monoFace
        textPaint.textSize = (minDim * 0.020f).coerceIn(9f, 18f)
        textPaint.color = Color.argb((alpha * 0.65f).toInt(), 232, 165, 72)
        textPaint.textAlign = Paint.Align.RIGHT
        val coordText = if (focusDistrict != null) {
            "GEO LOCK • ${focusDistrict.id.uppercase()}"
        } else {
            "MAP LAYER • 23.81°N 90.41°E"
        }
        canvas.drawText(coordText, stageRect.right - minDim * 0.02f, stageRect.top + minDim * 0.032f, textPaint)
        textPaint.textAlign = Paint.Align.CENTER
    }

    private fun drawPinBadge(
        canvas: Canvas,
        x: Float,
        y: Float,
        label: String,
        isAlert: Boolean,
        minDim: Float,
        alpha: Int,
        bengaliFace: Typeface,
        bounds: SafeRect
    ) {
        if (label.isBlank()) return
        textPaint.typeface = bengaliFace
        textPaint.textSize = (minDim * 0.028f).coerceIn(11f, 26f)
        textPaint.textAlign = Paint.Align.CENTER
        val tw = textPaint.measureText(label)
        val bw = (tw + minDim * 0.045f).coerceAtMost(bounds.width * 0.48f)
        val bh = textPaint.textSize * 1.62f
        val cx = x.coerceIn(bounds.left + bw * 0.5f + 6f, bounds.right - bw * 0.5f - 6f)
        val cy = (y - bh * 0.95f).coerceIn(bounds.top + bh * 0.6f, bounds.bottom - bh * 0.6f)

        rectF.set(cx - bw * 0.5f, cy - bh * 0.5f, cx + bw * 0.5f, cy + bh * 0.5f)
        fillPaint.color = Color.argb((alpha * 0.92f).toInt(), 17, 24, 39)
        canvas.drawRoundRect(rectF, bh * 0.28f, bh * 0.28f, fillPaint)
        strokePaint.color = if (isAlert) Color.argb(alpha, 220, 38, 38) else Color.argb(alpha, 232, 165, 72)
        strokePaint.strokeWidth = 2.0f
        canvas.drawRoundRect(rectF, bh * 0.28f, bh * 0.28f, strokePaint)
        textPaint.color = Color.argb(alpha, 248, 250, 252)
        canvas.drawText(label, cx, cy + textPaint.textSize * 0.34f, textPaint)
    }

    private fun inferDivisionFromSymbol(symbol: String): BdDivision? {
        val u = symbol.uppercase()
        return when {
            u.contains("DHAKA") -> BdDivision.DHAKA
            u.contains("CHATTOGRAM") || u.contains("COXSBAZAR") || u.contains("CUMILLA") || u.contains("CHT") -> BdDivision.CHATTOGRAM
            u.contains("SYLHET") -> BdDivision.SYLHET
            u.contains("RAJSHAHI") || u.contains("BOGURA") -> BdDivision.RAJSHAHI
            u.contains("KHULNA") || u.contains("BENAPOLE") -> BdDivision.KHULNA
            u.contains("BARISHAL") -> BdDivision.BARISHAL
            u.contains("RANGPUR") -> BdDivision.RANGPUR
            u.contains("MYMENSINGH") -> BdDivision.MYMENSINGH
            else -> null
        }
    }
}
