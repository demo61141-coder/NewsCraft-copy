package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import android.text.TextPaint
import com.example.model.AnimatedStickerItem
import com.example.model.MotionCardStyle
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

/**
 * Zero-Allocation Canvas Motion Graphics Photo Card Renderer.
 * Wraps animated vector elements / GIFs in high-retention editorial Photo Cards,
 * Glass Viewfinder frames, Tactical HUD cards, and Spotlight cards with crisp enter/exit motion.
 */
object MotionCardRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val rectF = RectF()
    private val innerRectF = RectF()
    private val clipPath = Path()
    private val gradientCache = HashMap<Long, LinearGradient>(32)
    private val radialGlowCache = HashMap<Long, RadialGradient>(24)

    private fun getCachedGradient(topCol: Int, botCol: Int, y0: Float, y1: Float): LinearGradient {
        val key = (topCol.toLong() shl 32) xor (botCol.toLong() and 0xFFFFFFFFL) xor ((y1 - y0).toLong() shl 12)
        return gradientCache[key] ?: LinearGradient(
            0f, y0, 0f, y1,
            topCol,
            botCol,
            Shader.TileMode.CLAMP
        ).also {
            if (gradientCache.size >= 40) gradientCache.clear()
            gradientCache[key] = it
        }
    }

    private fun drawVolumetricRadialGlow(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        radius: Float,
        colorRgb: Int,
        centerAlpha: Int
    ) {
        if (centerAlpha <= 4 || radius <= 4f) return
        val rSafe = radius.coerceAtLeast(6f)
        val core = Color.argb(centerAlpha.coerceIn(0, 255), Color.red(colorRgb), Color.green(colorRgb), Color.blue(colorRgb))
        val mid = Color.argb((centerAlpha * 0.36f).toInt(), Color.red(colorRgb), Color.green(colorRgb), Color.blue(colorRgb))
        val key = ((cx.toInt().toLong() and 0xFFF) shl 44) xor
            ((cy.toInt().toLong() and 0xFFF) shl 32) xor
            ((rSafe.toInt().toLong() and 0xFFF) shl 20) xor
            (core.toLong() and 0xFFFFFL)
        val shader = radialGlowCache[key] ?: RadialGradient(
            cx, cy, rSafe,
            intArrayOf(core, mid, Color.TRANSPARENT),
            floatArrayOf(0f, 0.48f, 1f),
            Shader.TileMode.CLAMP
        ).also {
            if (radialGlowCache.size >= 24) radialGlowCache.clear()
            radialGlowCache[key] = it
        }
        fillPaint.shader = shader
        canvas.drawCircle(cx, cy, rSafe, fillPaint)
        fillPaint.shader = null
    }

    fun drawMotionPhotoCard(
        canvas: Canvas,
        w: Int,
        h: Int,
        item: AnimatedStickerItem,
        positionMs: Long,
        primaryColor: Int,
        accentColor: Int,
        headlineFace: Typeface,
        monoFace: Typeface,
        drawInnerVisual: (cx: Float, cy: Float, visualSize: Float, localMs: Long, alpha: Int) -> Unit
    ) {
        val minDim = minOf(w, h).toFloat()
        val totalDur = (item.endMs - item.startMs).coerceAtLeast(600L).toFloat()
        val localMs = (positionMs - item.startMs).coerceAtLeast(0L)
        val remainingMs = (item.endMs - positionMs).coerceAtLeast(0L)
        val t = localMs / 1000f

        // Smooth punch-in spring (first 240ms) + clean snappy exit (last 130ms)
        val enterP = (localMs / 240f).coerceIn(0f, 1f)
        val exitP = (remainingMs / 130f).coerceIn(0f, 1f)
        val easedEnter = if (enterP < 0.72f) {
            val u = enterP / 0.72f
            0.78f + 0.28f * (1f - (1f - u) * (1f - u))
        } else {
            val u = (enterP - 0.72f) / 0.28f
            1.06f - 0.06f * u
        }
        val animScale = easedEnter * (0.88f + 0.12f * exitP)
        val animAlpha = (255 * (enterP / 0.45f).coerceIn(0f, 1f) * exitP).toInt().coerceIn(0, 255)
        val enterSlideY = (1f - enterP) * minDim * 0.045f

        val isLandscape = w > (h * 1.15f)
        val baseScale = item.scale.coerceIn(0.35f, 3.60f) * if (isLandscape) 0.92f else 1.0f
        val floatY = sin(t * 2.7f) * minDim * 0.010f
        val cx = w * item.xNorm.coerceIn(0.16f, 0.84f)
        val targetYNorm = if (isLandscape) (item.yNorm * 0.90f).coerceIn(0.24f, 0.50f) else item.yNorm.coerceIn(0.18f, 0.72f)
        val cy = h * targetYNorm + enterSlideY + floatY

        if (item.motionCardStyle == MotionCardStyle.VECTOR_STAGE || item.motionCardStyle == MotionCardStyle.SVG_STAGE) {
            val isSvg = item.motionCardStyle == MotionCardStyle.SVG_STAGE
            val visualSize = (minDim * (if (isSvg) 0.58f else 0.55f) * baseScale).coerceIn(minDim * 0.34f, minDim * 0.72f)
            val stageAccent = when {
                item.isNegated -> Color.rgb(239, 68, 68)
                isSvg -> Color.rgb(56, 189, 248)
                else -> Color.rgb(16, 185, 129)
            }
            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)

            if (isSvg) {
                val glow = 0.85f + 0.15f * abs(sin(t * 2.5f))
                fillPaint.color = applyColorAlpha(stageAccent, (animAlpha * 0.14f * glow).toInt())
                canvas.drawCircle(cx, cy, visualSize * 0.58f, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.24f).toInt(), 56, 189, 248)
                strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.4f)
                canvas.drawCircle(cx, cy, visualSize * 0.50f, strokePaint)
            } else {
                fillPaint.color = applyColorAlpha(stageAccent, (animAlpha * 0.12f).toInt())
                canvas.drawCircle(cx, cy, visualSize * 0.56f, fillPaint)
            }

            drawInnerVisual(cx, cy, visualSize, localMs, animAlpha)

            val rawMetric = item.calloutBadge.ifBlank { item.label }.trim()
            if (item.showLabelOnVideo && SvgVectorSceneRenderer.containsAnyDigit(rawMetric)) {
                val animatedMetric = SvgVectorSceneRenderer.animateMetricCounterText(rawMetric, localMs)
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.038f).coerceIn(13f, 40f)
                val maxW = w * 0.72f
                val m = textPaint.measureText(animatedMetric)
                if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
                val padH = textPaint.textSize * 0.96f
                val padV = textPaint.textSize * 0.38f
                val pillW = textPaint.measureText(animatedMetric) + padH * 2f
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.56f).coerceAtMost(h * 0.695f)
                val rad = pillH * 0.50f

                innerRectF.set(cx - pillW / 2f, pillCy - pillH / 2f + 4f, cx + pillW / 2f, pillCy + pillH / 2f + 4f)
                fillPaint.color = Color.argb((animAlpha * 0.30f).toInt(), 0, 0, 0)
                canvas.drawRoundRect(innerRectF, rad, rad, fillPaint)

                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = if (isSvg) {
                    Color.argb((animAlpha * 0.94f).toInt(), 10, 22, 40)
                } else {
                    Color.argb((animAlpha * 0.94f).toInt(), 8, 28, 22)
                }
                canvas.drawRoundRect(rectF, rad, rad, fillPaint)
                strokePaint.color = applyColorAlpha(stageAccent, (animAlpha * 0.90f).toInt())
                strokePaint.strokeWidth = (minDim * 0.0038f).coerceAtLeast(1.8f)
                canvas.drawRoundRect(rectF, rad, rad, strokePaint)
                textPaint.color = if (isSvg) {
                    Color.argb(animAlpha, 224, 242, 254)
                } else {
                    Color.argb(animAlpha, 209, 250, 229)
                }
                canvas.drawText(animatedMetric, cx, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.44f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.42f).coerceAtLeast(minDim * 0.07f)
                val badgeR = (visualSize * 0.14f).coerceIn(12f, minDim * 0.055f)
                fillPaint.color = Color.argb(animAlpha, 185, 28, 28)
                canvas.drawCircle(rx, ry, badgeR, fillPaint)
                strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
                strokePaint.strokeWidth = (badgeR * 0.24f).coerceAtLeast(2f)
                val arm = badgeR * 0.45f
                canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
            }
            canvas.restore()
            return
        }

        if (item.motionCardStyle == MotionCardStyle.SOFT_MATTE_STAGE) {
            val visualSize = (minDim * 0.50f * baseScale).coerceIn(minDim * 0.30f, minDim * 0.66f)
            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)

            // Soft diffused outer halo + gentle frosted matte card without harsh neon boxes
            val glow = 0.88f + 0.12f * abs(sin(t * 2.1f))
            fillPaint.color = Color.argb((animAlpha * 0.14f * glow).toInt(), 94, 234, 212)
            canvas.drawCircle(cx, cy, visualSize * 0.60f, fillPaint)
            rectF.set(cx - visualSize * 0.54f, cy - visualSize * 0.52f, cx + visualSize * 0.54f, cy + visualSize * 0.52f)
            fillPaint.color = Color.argb((animAlpha * 0.24f).toInt(), 18, 30, 42)
            canvas.drawRoundRect(rectF, visualSize * 0.14f, visualSize * 0.14f, fillPaint)

            drawInnerVisual(cx, cy, visualSize * 0.94f, localMs, animAlpha)

            val rawFooter = if (item.showLabelOnVideo) item.calloutBadge.ifBlank { item.label }.trim() else ""
            val footerText = if (SvgVectorSceneRenderer.containsAnyDigit(rawFooter)) {
                SvgVectorSceneRenderer.animateMetricCounterText(rawFooter, localMs)
            } else {
                rawFooter
            }
            if (footerText.isNotBlank()) {
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.031f).coerceIn(11f, 32f)
                val maxW = w * 0.72f
                val m = textPaint.measureText(footerText)
                if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
                val padH = textPaint.textSize * 0.82f
                val padV = textPaint.textSize * 0.34f
                val pillW = textPaint.measureText(footerText) + padH * 2f
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.58f).coerceAtMost(h * 0.71f)
                val rad = pillH * 0.50f
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.90f).toInt(), 20, 32, 44)
                canvas.drawRoundRect(rectF, rad, rad, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.45f).toInt(), 94, 234, 212)
                strokePaint.strokeWidth = (minDim * 0.0028f).coerceAtLeast(1.3f)
                canvas.drawRoundRect(rectF, rad, rad, strokePaint)
                textPaint.color = Color.argb(animAlpha, 240, 253, 250)
                canvas.drawText(footerText, cx, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.44f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.44f).coerceAtLeast(minDim * 0.07f)
                val badgeR = (visualSize * 0.14f).coerceIn(12f, minDim * 0.055f)
                fillPaint.color = Color.argb(animAlpha, 220, 38, 38)
                canvas.drawCircle(rx, ry, badgeR, fillPaint)
                strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
                strokePaint.strokeWidth = (badgeR * 0.24f).coerceAtLeast(2f)
                val arm = badgeR * 0.45f
                canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
            }
            canvas.restore()
            return
        }

        if (item.motionCardStyle == MotionCardStyle.DOC_EDITORIAL_CLEAN) {
            val visualSize = (minDim * 0.46f * baseScale).coerceIn(minDim * 0.28f, minDim * 0.62f)
            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)
            // Soft subtle backdrop aura so 2D vector motion graphic reads crisply on any dark/editorial scene
            fillPaint.color = Color.argb((animAlpha * 0.16f).toInt(), Color.red(accentColor), Color.green(accentColor), Color.blue(accentColor))
            canvas.drawCircle(cx, cy, visualSize * 0.58f, fillPaint)

            drawInnerVisual(cx, cy, visualSize, localMs, animAlpha)

            val rawFooterText = if (item.showLabelOnVideo) item.calloutBadge.ifBlank { item.label }.trim() else ""
            val footerText = if (SvgVectorSceneRenderer.containsAnyDigit(rawFooterText)) {
                SvgVectorSceneRenderer.animateMetricCounterText(rawFooterText, localMs)
            } else {
                rawFooterText
            }
            if (footerText.isNotBlank()) {
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.032f).coerceIn(11f, 34f)
                val maxW = w * 0.68f
                val m = textPaint.measureText(footerText)
                if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
                val padH = textPaint.textSize * 0.68f
                val padV = textPaint.textSize * 0.32f
                val pillW = textPaint.measureText(footerText) + padH * 2f
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.62f).coerceAtMost(h * 0.72f)
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.92f).toInt(), 16, 26, 25)
                canvas.drawRoundRect(rectF, pillH * 0.22f, pillH * 0.22f, fillPaint)
                fillPaint.color = Color.argb(animAlpha, 232, 165, 72)
                canvas.drawRect(rectF.left, rectF.top, rectF.left + (minDim * 0.012f).coerceAtLeast(4f), rectF.bottom, fillPaint)
                textPaint.color = Color.argb(animAlpha, 241, 236, 224)
                canvas.drawText(footerText, cx + minDim * 0.004f, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.44f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.44f).coerceAtLeast(minDim * 0.07f)
                val badgeR = (visualSize * 0.18f).coerceIn(12f, minDim * 0.065f)
                fillPaint.color = Color.argb(animAlpha, 179, 38, 30)
                canvas.drawCircle(rx, ry, badgeR, fillPaint)
                strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
                strokePaint.strokeWidth = (badgeR * 0.24f).coerceAtLeast(2f)
                val arm = badgeR * 0.45f
                canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
            }
            canvas.restore()
            return
        }

        if (item.motionCardStyle == MotionCardStyle.CREAM_STORY_CARD) {
            val visualSize = (minDim * 0.36f * baseScale).coerceIn(minDim * 0.24f, minDim * 0.52f)
            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)

            // Centered dark espresso topic pill at the top (e.g. "✦ পাঁচ ওয়াক্ত" / "✦ ইসলামিক গল্প")
            val topTag = item.cardSubtext.ifBlank { "ইসলামিক গল্প" }.trim()
            if (topTag.isNotBlank()) {
                val displayTag = "✦ $topTag"
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.028f).coerceIn(11f, 30f)
                val maxTagW = w * 0.56f
                val measured = textPaint.measureText(displayTag)
                if (measured > maxTagW && measured > 1f) textPaint.textSize *= (maxTagW / measured)
                val padH = textPaint.textSize * 0.85f
                val padV = textPaint.textSize * 0.42f
                val tagW = textPaint.measureText(displayTag) + padH * 2f
                val tagH = textPaint.textSize + padV * 2f
                val tagCy = (cy - visualSize * 0.68f).coerceAtLeast(h * 0.09f)
                innerRectF.set(cx - tagW / 2f, tagCy - tagH / 2f + 4f, cx + tagW / 2f, tagCy + tagH / 2f + 4f)
                fillPaint.color = Color.argb((animAlpha * 0.28f).toInt(), 0, 0, 0)
                canvas.drawRoundRect(innerRectF, tagH * 0.5f, tagH * 0.5f, fillPaint)
                rectF.set(cx - tagW / 2f, tagCy - tagH / 2f, cx + tagW / 2f, tagCy + tagH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.93f).toInt(), 58, 34, 24)
                canvas.drawRoundRect(rectF, tagH * 0.5f, tagH * 0.5f, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.55f).toInt(), 217, 179, 118)
                strokePaint.strokeWidth = (minDim * 0.003f).coerceAtLeast(1.4f)
                canvas.drawRoundRect(rectF, tagH * 0.5f, tagH * 0.5f, strokePaint)
                textPaint.color = Color.argb(animAlpha, 248, 232, 206)
                canvas.drawText(displayTag, cx, tagCy + textPaint.textSize * 0.34f, textPaint)
            }

            // Soft luminous halo behind unboxed 2D vector so full-frame diorama stays visible
            fillPaint.color = Color.argb((animAlpha * 0.20f).toInt(), 255, 245, 218)
            canvas.drawCircle(cx, cy, visualSize * 0.56f, fillPaint)
            drawInnerVisual(cx, cy, visualSize * 0.96f, localMs, animAlpha)

            // Warm cream rounded caption pill underneath
            val rawFooterText = if (item.showLabelOnVideo) item.calloutBadge.ifBlank { item.label }.trim() else ""
            val footerText = if (SvgVectorSceneRenderer.containsAnyDigit(rawFooterText)) {
                SvgVectorSceneRenderer.animateMetricCounterText(rawFooterText, localMs)
            } else {
                rawFooterText
            }
            if (footerText.isNotBlank()) {
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.032f).coerceIn(12f, 34f)
                val maxW = w * 0.72f
                val m = textPaint.measureText(footerText)
                if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
                val padH = textPaint.textSize * 0.88f
                val padV = textPaint.textSize * 0.42f
                val pillW = textPaint.measureText(footerText) + padH * 2f
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.60f).coerceAtMost(h * 0.69f)
                val rad = pillH * 0.38f
                innerRectF.set(cx - pillW / 2f, pillCy - pillH / 2f + 5f, cx + pillW / 2f, pillCy + pillH / 2f + 5f)
                fillPaint.color = Color.argb((animAlpha * 0.24f).toInt(), 15, 12, 8)
                canvas.drawRoundRect(innerRectF, rad, rad, fillPaint)
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.96f).toInt(), 246, 243, 235)
                canvas.drawRoundRect(rectF, rad, rad, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.90f).toInt(), 216, 206, 184)
                strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.5f)
                canvas.drawRoundRect(rectF, rad, rad, strokePaint)
                textPaint.color = if (item.isNegated) {
                    Color.argb(animAlpha, 185, 28, 28)
                } else {
                    Color.argb(animAlpha, 31, 26, 23)
                }
                canvas.drawText(footerText, cx, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.46f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.40f).coerceAtLeast(minDim * 0.07f)
                val badgeR = (visualSize * 0.16f).coerceIn(12f, minDim * 0.060f)
                fillPaint.color = Color.argb(animAlpha, 185, 28, 28)
                canvas.drawCircle(rx, ry, badgeR, fillPaint)
                strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
                strokePaint.strokeWidth = (badgeR * 0.24f).coerceAtLeast(2f)
                val arm = badgeR * 0.45f
                canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
            }
            canvas.restore()
            return
        }

        if (item.motionCardStyle == MotionCardStyle.FACT_HUD_CARD) {
            val visualSize = (minDim * 0.40f * baseScale).coerceIn(minDim * 0.26f, minDim * 0.56f)
            val hudAccent = if (item.isNegated) Color.rgb(239, 68, 68) else Color.rgb(46, 242, 167)
            val chapterTag = item.cardSubtext.trim()

            // Fixed top-left documentary chapter telemetry line ("— 01  অধ্যায়")
            if (chapterTag.isNotBlank()) {
                val tx = w * 0.068f
                val ty = h * 0.088f
                fillPaint.color = Color.argb(animAlpha, Color.red(hudAccent), Color.green(hudAccent), Color.blue(hudAccent))
                val barW = (minDim * 0.036f).coerceAtLeast(14f)
                rectF.set(tx, ty - 2f, tx + barW, ty + 2f)
                canvas.drawRoundRect(rectF, 2f, 2f, fillPaint)

                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.LEFT
                textPaint.textSize = (minDim * 0.024f).coerceIn(10f, 25f)
                textPaint.color = Color.argb((animAlpha * 0.88f).toInt(), 218, 232, 242)
                canvas.drawText(chapterTag.take(28), tx + barW + minDim * 0.014f, ty + textPaint.textSize * 0.34f, textPaint)
                textPaint.textAlign = Paint.Align.CENTER
            }

            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)

            // Soft subtle ambient radial halo behind unboxed 2D flat-vector primitive
            fillPaint.color = Color.argb((animAlpha * 0.14f).toInt(), Color.red(hudAccent), Color.green(hudAccent), Color.blue(hudAccent))
            canvas.drawCircle(cx, cy, visualSize * 0.58f, fillPaint)

            drawInnerVisual(cx, cy, visualSize * 0.96f, localMs, animAlpha)

            // Crisp floating dark translucent outline caption pill underneath
            val rawFooterText = if (item.showLabelOnVideo) item.calloutBadge.ifBlank { item.label }.trim() else ""
            val footerText = if (SvgVectorSceneRenderer.containsAnyDigit(rawFooterText)) {
                SvgVectorSceneRenderer.animateMetricCounterText(rawFooterText, localMs)
            } else {
                rawFooterText
            }
            if (footerText.isNotBlank()) {
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.030f).coerceIn(11f, 32f)
                val maxW = w * 0.72f
                val measured = textPaint.measureText(footerText)
                if (measured > maxW && measured > 1f) textPaint.textSize *= (maxW / measured)
                val padH = textPaint.textSize * 0.92f
                val padV = textPaint.textSize * 0.38f
                val pillW = textPaint.measureText(footerText) + padH * 2f
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.60f).coerceAtMost(h * 0.695f)
                val rad = pillH * 0.50f
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.88f).toInt(), 10, 16, 24)
                canvas.drawRoundRect(rectF, rad, rad, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.86f).toInt(), Color.red(hudAccent), Color.green(hudAccent), Color.blue(hudAccent))
                strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.5f)
                canvas.drawRoundRect(rectF, rad, rad, strokePaint)
                textPaint.color = if (item.isNegated) {
                    Color.argb(animAlpha, 252, 165, 165)
                } else {
                    Color.argb(animAlpha, 224, 248, 238)
                }
                canvas.drawText(footerText, cx, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.44f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.42f).coerceAtLeast(h * 0.13f)
                val arm = (visualSize * 0.095f).coerceIn(9f, 26f)
                strokePaint.color = Color.argb(animAlpha, 239, 68, 68)
                strokePaint.strokeWidth = (arm * 0.36f).coerceAtLeast(2.8f)
                canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
            }
            canvas.restore()
            return
        }

        if (item.motionCardStyle == MotionCardStyle.ELI5_CLEAN_VECTOR) {
            val visualSize = (minDim * 0.45f * baseScale).coerceIn(minDim * 0.28f, minDim * 0.60f)
            val topicText = item.cardSubtext.trim().ifBlank { "সহজ ব্যাখ্যা" }.take(28)
            val badgeAccent = if (item.isNegated) Color.rgb(239, 68, 68) else Color.rgb(245, 158, 11)

            // Optional floating top chapter/topic pill with clean forest-emerald & amber rim
            textPaint.typeface = headlineFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = (minDim * 0.028f).coerceIn(11f, 28f)
            val tPadH = textPaint.textSize * 1.15f
            val tPadV = textPaint.textSize * 0.36f
            val tW = (textPaint.measureText(topicText) + tPadH * 2f).coerceIn(w * 0.30f, w * 0.78f)
            val tH = textPaint.textSize + tPadV * 2f
            val tCy = h * 0.068f
            val tRad = tH * 0.5f
            rectF.set(w * 0.5f - tW * 0.5f, tCy - tH * 0.5f, w * 0.5f + tW * 0.5f, tCy + tH * 0.5f)
            fillPaint.color = Color.argb((animAlpha * 0.90f).toInt(), 12, 34, 26)
            canvas.drawRoundRect(rectF, tRad, tRad, fillPaint)
            strokePaint.color = Color.argb((animAlpha * 0.85f).toInt(), Color.red(badgeAccent), Color.green(badgeAccent), Color.blue(badgeAccent))
            strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.6f)
            canvas.drawRoundRect(rectF, tRad, tRad, strokePaint)
            textPaint.color = Color.argb(animAlpha, 240, 253, 244)
            canvas.drawText(topicText, w * 0.5f, tCy + textPaint.textSize * 0.34f, textPaint)

            // Horizon accent strip right beneath the vector stage subject
            val horizonY = (cy + visualSize * 0.52f).coerceAtMost(h * 0.65f)
            strokePaint.color = Color.argb((animAlpha * 0.72f).toInt(), 52, 211, 153)
            strokePaint.strokeWidth = (minDim * 0.0045f).coerceAtLeast(2.2f)
            canvas.drawLine(w * 0.14f, horizonY, w * 0.86f, horizonY, strokePaint)

            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)
            drawInnerVisual(cx, cy, visualSize, localMs, animAlpha)

            val rawMetric = item.calloutBadge.ifBlank { item.label }.trim()
            if (item.showLabelOnVideo && SvgVectorSceneRenderer.containsAnyDigit(rawMetric)) {
                val animatedMetric = SvgVectorSceneRenderer.animateMetricCounterText(rawMetric, localMs)
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.032f).coerceIn(12f, 34f)
                val padH = textPaint.textSize * 0.90f
                val padV = textPaint.textSize * 0.36f
                val pillW = (textPaint.measureText(animatedMetric) + padH * 2f).coerceAtMost(w * 0.72f)
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.56f).coerceAtMost(h * 0.695f)
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.92f).toInt(), 12, 34, 26)
                canvas.drawRoundRect(rectF, pillH * 0.5f, pillH * 0.5f, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.85f).toInt(), Color.red(badgeAccent), Color.green(badgeAccent), Color.blue(badgeAccent))
                strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.6f)
                canvas.drawRoundRect(rectF, pillH * 0.5f, pillH * 0.5f, strokePaint)
                textPaint.color = Color.argb(animAlpha, 240, 253, 244)
                canvas.drawText(animatedMetric, cx, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.42f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.38f).coerceAtLeast(h * 0.14f)
                val arm = (visualSize * 0.095f).coerceIn(10f, 26f)
                fillPaint.color = Color.argb(animAlpha, 220, 38, 38)
                canvas.drawCircle(rx, ry, arm * 1.45f, fillPaint)
                strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
                strokePaint.strokeWidth = (arm * 0.34f).coerceAtLeast(2.6f)
                canvas.drawLine(rx - arm * 0.68f, ry - arm * 0.68f, rx + arm * 0.68f, ry + arm * 0.68f, strokePaint)
                canvas.drawLine(rx + arm * 0.68f, ry - arm * 0.68f, rx - arm * 0.68f, ry + arm * 0.68f, strokePaint)
            }
            canvas.restore()
            return
        }

        if (item.motionCardStyle == MotionCardStyle.POLITICAL_EDITORIAL_CARD) {
            val visualSize = (minDim * 0.44f * baseScale).coerceIn(minDim * 0.28f, minDim * 0.60f)
            val rawMeta = item.cardSubtext.trim()
            val topicText = rawMeta.substringBefore("||").ifBlank { "আজকের প্রসঙ্গ" }.take(24)
            val speakerPart = if ("||" in rawMeta) rawMeta.substringAfter("||").trim() else ""
            val topicBg = when {
                item.isNegated -> Color.rgb(225, 29, 72)
                topicText.contains("নির্বাচন") || topicText.contains("সতর্ক") || topicText.contains("দখল") -> Color.rgb(234, 88, 12)
                topicText.contains("ইতিহাস") || topicText.contains("সফর") || topicText.contains("কূটনীতি") -> Color.rgb(99, 102, 241)
                topicText.contains("বার্তা") || topicText.contains("ঐক্য") || topicText.contains("স্বাধীন") || topicText.contains("প্রতিরক্ষা") -> Color.rgb(22, 163, 74)
                else -> Color.rgb(37, 99, 235)
            }

            // Signature centered floating vivid topic pill at top edge (above stage card)
            textPaint.typeface = headlineFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = (minDim * 0.030f).coerceIn(11f, 30f)
            val tPadH = textPaint.textSize * 1.45f
            val tPadV = textPaint.textSize * 0.42f
            val tW = (textPaint.measureText(topicText) + tPadH * 2f).coerceIn(w * 0.36f, w * 0.72f)
            val tH = textPaint.textSize + tPadV * 2f
            val tCy = h * 0.056f
            val tRad = tH * 0.5f
            rectF.set(w * 0.5f - tW * 0.5f, tCy - tH * 0.5f + 4f, w * 0.5f + tW * 0.5f, tCy + tH * 0.5f + 5f)
            fillPaint.color = Color.argb((animAlpha * 0.20f).toInt(), 15, 23, 42)
            canvas.drawRoundRect(rectF, tRad, tRad, fillPaint)
            rectF.set(w * 0.5f - tW * 0.5f, tCy - tH * 0.5f, w * 0.5f + tW * 0.5f, tCy + tH * 0.5f)
            fillPaint.color = Color.argb(animAlpha, Color.red(topicBg), Color.green(topicBg), Color.blue(topicBg))
            canvas.drawRoundRect(rectF, tRad, tRad, fillPaint)
            textPaint.color = Color.argb(animAlpha, 255, 255, 255)
            canvas.drawText(topicText, w * 0.5f, tCy + textPaint.textSize * 0.34f, textPaint)

            // Signature top-left white speaker avatar pill when narrator quotes a named speaker
            if (speakerPart.isNotBlank()) {
                val spName = speakerPart.substringBefore("|").trim().take(20)
                val spRole = speakerPart.substringAfter("|", "").trim().take(22).ifBlank { "রাজনৈতিক বিশ্লেষণ" }
                val cardL = w * 0.068f
                val cardT = h * 0.118f
                val cardHSp = (minDim * 0.095f).coerceIn(40f, 92f)
                textPaint.textSize = cardHSp * 0.30f
                val nameW = textPaint.measureText(spName)
                val cardWSp = (cardHSp + nameW + cardHSp * 0.72f).coerceIn(w * 0.38f, w * 0.66f)
                val spRad = cardHSp * 0.42f
                rectF.set(cardL, cardT + 4f, cardL + cardWSp, cardT + cardHSp + 6f)
                fillPaint.color = Color.argb((animAlpha * 0.14f).toInt(), 15, 23, 42)
                canvas.drawRoundRect(rectF, spRad, spRad, fillPaint)
                rectF.set(cardL, cardT, cardL + cardWSp, cardT + cardHSp)
                fillPaint.color = Color.argb((animAlpha * 0.96f).toInt(), 255, 255, 255)
                canvas.drawRoundRect(rectF, spRad, spRad, fillPaint)
                // Mini circular avatar icon
                val avCx = cardL + cardHSp * 0.52f
                val avCy = cardT + cardHSp * 0.50f
                val avR = cardHSp * 0.34f
                fillPaint.color = Color.argb(animAlpha, 224, 242, 254)
                canvas.drawCircle(avCx, avCy, avR, fillPaint)
                fillPaint.color = Color.argb(animAlpha, Color.red(topicBg), Color.green(topicBg), Color.blue(topicBg))
                canvas.drawCircle(avCx, avCy - avR * 0.18f, avR * 0.36f, fillPaint)
                canvas.drawArc(avCx - avR * 0.58f, avCy + avR * 0.14f, avCx + avR * 0.58f, avCy + avR * 0.96f, 180f, 180f, true, fillPaint)

                textPaint.textAlign = Paint.Align.LEFT
                textPaint.color = Color.argb(animAlpha, 15, 23, 42)
                canvas.drawText(spName, cardL + cardHSp * 0.98f, cardT + cardHSp * 0.48f, textPaint)
                textPaint.textSize = cardHSp * 0.21f
                textPaint.color = Color.argb((animAlpha * 0.68f).toInt(), 71, 85, 105)
                canvas.drawText(spRole, cardL + cardHSp * 0.98f, cardT + cardHSp * 0.76f, textPaint)
                textPaint.textAlign = Paint.Align.CENTER
            }

            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)
            drawInnerVisual(cx, cy, visualSize, localMs, animAlpha)

            val rawMetric = item.calloutBadge.ifBlank { item.label }.trim()
            if (item.showLabelOnVideo && SvgVectorSceneRenderer.containsAnyDigit(rawMetric)) {
                val animatedMetric = SvgVectorSceneRenderer.animateMetricCounterText(rawMetric, localMs)
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.032f).coerceIn(12f, 34f)
                val padH = textPaint.textSize * 0.90f
                val padV = textPaint.textSize * 0.36f
                val pillW = (textPaint.measureText(animatedMetric) + padH * 2f).coerceAtMost(w * 0.72f)
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.56f).coerceAtMost(h * 0.695f)
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.94f).toInt(), 255, 255, 255)
                canvas.drawRoundRect(rectF, pillH * 0.5f, pillH * 0.5f, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.85f).toInt(), Color.red(topicBg), Color.green(topicBg), Color.blue(topicBg))
                strokePaint.strokeWidth = (minDim * 0.0032f).coerceAtLeast(1.6f)
                canvas.drawRoundRect(rectF, pillH * 0.5f, pillH * 0.5f, strokePaint)
                textPaint.color = Color.argb(animAlpha, 15, 23, 42)
                canvas.drawText(animatedMetric, cx, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val stampText = "প্রত্যাখ্যান"
                canvas.save()
                canvas.translate(cx, cy)
                canvas.rotate(-11f)
                textPaint.typeface = headlineFace
                textPaint.textSize = (minDim * 0.042f).coerceIn(14f, 44f)
                val sw = textPaint.measureText(stampText) + textPaint.textSize * 1.1f
                val sh = textPaint.textSize * 1.65f
                rectF.set(-sw * 0.5f, -sh * 0.5f, sw * 0.5f, sh * 0.5f)
                fillPaint.color = Color.argb((animAlpha * 0.16f).toInt(), 220, 38, 38)
                canvas.drawRoundRect(rectF, 10f, 10f, fillPaint)
                strokePaint.color = Color.argb((animAlpha * 0.92f).toInt(), 220, 38, 38)
                strokePaint.strokeWidth = (minDim * 0.0055f).coerceAtLeast(2.4f)
                canvas.drawRoundRect(rectF, 10f, 10f, strokePaint)
                textPaint.color = Color.argb((animAlpha * 0.95f).toInt(), 220, 38, 38)
                canvas.drawText(stampText, 0f, textPaint.textSize * 0.34f, textPaint)
                canvas.restore()
            }
            canvas.restore()
            return
        }

        val isCustomMedia = !item.customImageUri.isNullOrBlank() || !item.customGifUri.isNullOrBlank()
        val keepFramedCard = isCustomMedia ||
            item.motionCardStyle == MotionCardStyle.ROAST_MEME_CARD ||
            item.motionCardStyle == MotionCardStyle.COMIC_POP_CARD ||
            item.motionCardStyle == MotionCardStyle.LUXURY_GOLD_CARD ||
            item.motionCardStyle == MotionCardStyle.DEFENSE_RADAR_HUD

        if (!keepFramedCard) {
            // Open-stage borderless 2D vector motion graphics (replaces cramped sticker boxes)
            val visualSize = (minDim * 0.46f * baseScale).coerceIn(minDim * 0.28f, minDim * 0.62f)
            val stageRim = when (item.motionCardStyle) {
                MotionCardStyle.EDITORIAL_FRAME -> if (item.isNegated) Color.rgb(239, 68, 68) else accentColor
                MotionCardStyle.TACTICAL_HUD_CARD -> Color.rgb(16, 185, 129)
                MotionCardStyle.DOC_CHRONICLE_CARD -> Color.rgb(245, 158, 11)
                MotionCardStyle.CYBER_KINETIC_CARD -> Color.rgb(6, 182, 212)
                MotionCardStyle.NEON_GLASS_HOLO -> Color.rgb(236, 72, 153)
                MotionCardStyle.SPLIT_SPOTLIGHT_CARD -> primaryColor
                else -> Color.rgb(56, 189, 248)
            }
            canvas.save()
            canvas.scale(animScale, animScale, cx, cy)
            val glow = 0.80f + 0.20f * abs(sin(t * 2.6f))
            drawVolumetricRadialGlow(canvas, cx, cy, visualSize * 0.72f, stageRim, (animAlpha * 0.34f * glow).toInt())
            drawVolumetricRadialGlow(canvas, cx, cy, visualSize * 0.44f, Color.WHITE, (animAlpha * 0.16f).toInt())

            // Subtle orbital motion arc framing the open-stage vector
            val arcRectR = visualSize * 0.54f
            innerRectF.set(cx - arcRectR, cy - arcRectR, cx + arcRectR, cy + arcRectR)
            val rotDeg = (t * 48f) % 360f
            strokePaint.color = applyColorAlpha(stageRim, (animAlpha * 0.36f).toInt())
            strokePaint.strokeWidth = (minDim * 0.0034f).coerceIn(1.2f, 3.0f)
            canvas.drawArc(innerRectF, rotDeg, 78f, false, strokePaint)
            canvas.drawArc(innerRectF, rotDeg + 180f, 64f, false, strokePaint)

            // Crisp broadcast HUD viewfinder corner reticles around focal stage
            val halfStage = visualSize * 0.56f
            val bracketLen = visualSize * 0.13f
            strokePaint.color = applyColorAlpha(stageRim, (animAlpha * (0.40f + 0.18f * glow)).toInt())
            strokePaint.strokeWidth = (minDim * 0.0042f).coerceIn(1.5f, 3.6f)
            canvas.drawLine(cx - halfStage, cy - halfStage + bracketLen, cx - halfStage, cy - halfStage, strokePaint)
            canvas.drawLine(cx - halfStage, cy - halfStage, cx - halfStage + bracketLen, cy - halfStage, strokePaint)
            canvas.drawLine(cx + halfStage - bracketLen, cy - halfStage, cx + halfStage, cy - halfStage, strokePaint)
            canvas.drawLine(cx + halfStage, cy - halfStage, cx + halfStage, cy - halfStage + bracketLen, strokePaint)
            canvas.drawLine(cx - halfStage, cy + halfStage - bracketLen, cx - halfStage, cy + halfStage, strokePaint)
            canvas.drawLine(cx - halfStage, cy + halfStage, cx - halfStage + bracketLen, cy + halfStage, strokePaint)
            canvas.drawLine(cx + halfStage - bracketLen, cy + halfStage, cx + halfStage, cy + halfStage, strokePaint)
            canvas.drawLine(cx + halfStage, cy + halfStage - bracketLen, cx + halfStage, cy + halfStage, strokePaint)

            drawInnerVisual(cx, cy, visualSize, localMs, animAlpha)

            // Sleek minimal accent rule + animated progress line + caption pill below open-stage vector
            val rawFooterText = if (item.showLabelOnVideo) item.calloutBadge.ifBlank { item.label }.trim() else ""
            val footerText = if (SvgVectorSceneRenderer.containsAnyDigit(rawFooterText)) {
                SvgVectorSceneRenderer.animateMetricCounterText(rawFooterText, localMs)
            } else {
                rawFooterText
            }
            if (footerText.isNotBlank()) {
                textPaint.typeface = headlineFace
                textPaint.textAlign = Paint.Align.CENTER
                textPaint.textSize = (minDim * 0.030f).coerceIn(11f, 32f)
                val maxW = w * 0.72f
                val m = textPaint.measureText(footerText)
                if (m > maxW && m > 1f) textPaint.textSize *= (maxW / m)
                val padH = textPaint.textSize * 0.85f
                val padV = textPaint.textSize * 0.34f
                val pillW = textPaint.measureText(footerText) + padH * 2f
                val pillH = textPaint.textSize + padV * 2f
                val pillCy = (cy + visualSize * 0.58f).coerceAtMost(h * 0.70f)
                rectF.set(cx - pillW / 2f, pillCy - pillH / 2f, cx + pillW / 2f, pillCy + pillH / 2f)
                fillPaint.color = Color.argb((animAlpha * 0.90f).toInt(), 12, 18, 28)
                canvas.drawRoundRect(rectF, pillH * 0.32f, pillH * 0.32f, fillPaint)
                strokePaint.color = applyColorAlpha(stageRim, (animAlpha * 0.36f).toInt())
                strokePaint.strokeWidth = (minDim * 0.0025f).coerceIn(1f, 2f)
                canvas.drawRoundRect(rectF, pillH * 0.32f, pillH * 0.32f, strokePaint)
                fillPaint.color = applyColorAlpha(if (item.isNegated) Color.rgb(239, 68, 68) else stageRim, animAlpha)
                canvas.drawRect(rectF.left, rectF.top, rectF.left + (minDim * 0.010f).coerceAtLeast(3.5f), rectF.bottom, fillPaint)
                val beatProg = (localMs / totalDur).coerceIn(0f, 1f)
                canvas.drawRect(rectF.left, rectF.bottom - (minDim * 0.004f).coerceAtLeast(1.8f), rectF.left + pillW * beatProg, rectF.bottom, fillPaint)
                textPaint.color = Color.argb(animAlpha, 241, 245, 249)
                canvas.drawText(footerText, cx + minDim * 0.003f, pillCy + textPaint.textSize * 0.34f, textPaint)
            }

            if (item.isNegated) {
                val rx = (cx + visualSize * 0.44f).coerceAtMost(w - minDim * 0.07f)
                val ry = (cy - visualSize * 0.42f).coerceAtLeast(minDim * 0.07f)
                val badgeR = (visualSize * 0.14f).coerceIn(12f, minDim * 0.055f)
                fillPaint.color = Color.argb(animAlpha, 185, 28, 28)
                canvas.drawCircle(rx, ry, badgeR, fillPaint)
                strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
                strokePaint.strokeWidth = (badgeR * 0.24f).coerceAtLeast(2f)
                val arm = badgeR * 0.45f
                canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
                canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
            }
            canvas.restore()
            return
        }

        val cardW = (minDim * 0.62f * baseScale).coerceIn(minDim * 0.36f, w * 0.86f)
        val cardH = (cardW * 0.82f).coerceIn(minDim * 0.30f, h * 0.56f)

        canvas.save()
        canvas.scale(animScale, animScale, cx, cy)

        val left = cx - cardW / 2f
        val top = cy - cardH / 2f
        val right = cx + cardW / 2f
        val bottom = cy + cardH / 2f
        val radius = cardW * 0.08f
        rectF.set(left, top, right, bottom)

        // Drop shadow glow behind the card
        fillPaint.color = Color.argb((animAlpha * 0.42f).toInt(), 2, 6, 14)
        innerRectF.set(left - 4f, top + 6f, right + 4f, bottom + 12f)
        canvas.drawRoundRect(innerRectF, radius * 1.1f, radius * 1.1f, fillPaint)

        // Card Surface Backdrop based on MotionCardStyle
        val (cardTop, cardBot, rimColor) = when (item.motionCardStyle) {
            MotionCardStyle.GLASS_PHOTO_CARD -> Triple(
                Color.argb((animAlpha * 0.90f).toInt(), 16, 26, 46),
                Color.argb((animAlpha * 0.94f).toInt(), 9, 14, 26),
                Color.rgb(56, 189, 248)
            )
            MotionCardStyle.EDITORIAL_FRAME -> Triple(
                Color.argb((animAlpha * 0.93f).toInt(), 22, 16, 28),
                Color.argb((animAlpha * 0.96f).toInt(), 10, 12, 20),
                if (item.isNegated) Color.rgb(239, 68, 68) else accentColor
            )
            MotionCardStyle.TACTICAL_HUD_CARD -> Triple(
                Color.argb((animAlpha * 0.92f).toInt(), 10, 28, 30),
                Color.argb((animAlpha * 0.95f).toInt(), 6, 14, 18),
                Color.rgb(16, 185, 129)
            )
            MotionCardStyle.SPLIT_SPOTLIGHT_CARD -> Triple(
                Color.argb((animAlpha * 0.90f).toInt(), 24, 20, 48),
                Color.argb((animAlpha * 0.95f).toInt(), 10, 11, 24),
                primaryColor
            )
            MotionCardStyle.ROAST_MEME_CARD -> Triple(
                Color.argb((animAlpha * 0.94f).toInt(), 48, 12, 20),
                Color.argb((animAlpha * 0.97f).toInt(), 18, 6, 12),
                Color.rgb(249, 115, 22)
            )
            MotionCardStyle.COMIC_POP_CARD -> Triple(
                Color.argb((animAlpha * 0.93f).toInt(), 54, 20, 74),
                Color.argb((animAlpha * 0.96f).toInt(), 20, 10, 38),
                Color.rgb(250, 204, 21)
            )
            MotionCardStyle.DOC_CHRONICLE_CARD -> Triple(
                Color.argb((animAlpha * 0.93f).toInt(), 36, 26, 18),
                Color.argb((animAlpha * 0.96f).toInt(), 14, 12, 10),
                Color.rgb(245, 158, 11)
            )
            MotionCardStyle.CYBER_KINETIC_CARD -> Triple(
                Color.argb((animAlpha * 0.92f).toInt(), 10, 28, 52),
                Color.argb((animAlpha * 0.96f).toInt(), 6, 12, 26),
                Color.rgb(6, 182, 212)
            )
            MotionCardStyle.LUXURY_GOLD_CARD -> Triple(
                Color.argb((animAlpha * 0.95f).toInt(), 38, 28, 12),
                Color.argb((animAlpha * 0.98f).toInt(), 12, 10, 8),
                Color.rgb(250, 204, 21)
            )
            MotionCardStyle.NEON_GLASS_HOLO -> Triple(
                Color.argb((animAlpha * 0.91f).toInt(), 34, 16, 62),
                Color.argb((animAlpha * 0.95f).toInt(), 8, 22, 46),
                Color.rgb(236, 72, 153)
            )
            MotionCardStyle.DEFENSE_RADAR_HUD -> Triple(
                Color.argb((animAlpha * 0.94f).toInt(), 8, 24, 42),
                Color.argb((animAlpha * 0.97f).toInt(), 4, 11, 20),
                if (item.isNegated) Color.rgb(239, 68, 68) else Color.rgb(34, 211, 238)
            )
            MotionCardStyle.CREAM_STORY_CARD,
            MotionCardStyle.FACT_HUD_CARD,
            MotionCardStyle.POLITICAL_EDITORIAL_CARD,
            MotionCardStyle.ELI5_CLEAN_VECTOR,
            MotionCardStyle.VECTOR_STAGE,
            MotionCardStyle.SVG_STAGE,
            MotionCardStyle.SOFT_MATTE_STAGE,
            MotionCardStyle.NONE -> Triple(
                Color.argb(animAlpha, 14, 18, 28),
                Color.argb(animAlpha, 8, 12, 20),
                Color.rgb(56, 189, 248)
            )
        }

        fillPaint.shader = getCachedGradient(cardTop, cardBot, top, bottom)
        canvas.drawRoundRect(rectF, radius, radius, fillPaint)
        fillPaint.shader = null

        // Subtle inner grid + diagonal shimmer sweep clipped inside the photo card
        canvas.save()
        clipPath.reset()
        clipPath.addRoundRect(rectF, radius, radius, Path.Direction.CW)
        canvas.clipPath(clipPath)

        // Internal animated shimmer highlight streak
        val shimmerCycle = ((localMs % 1900L) / 1900f)
        val shimmerX = left - cardW * 0.35f + (cardW * 1.7f) * shimmerCycle
        strokePaint.color = Color.argb((animAlpha * 0.14f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = cardW * 0.12f
        canvas.drawLine(shimmerX, top - 10f, shimmerX - cardW * 0.28f, bottom + 10f, strokePaint)

        // Style-specific interior polish
        when (item.motionCardStyle) {
            MotionCardStyle.EDITORIAL_FRAME -> {
                // Bold Crimson/Amber editorial accent stripe on left edge + top highlight bar
                fillPaint.color = applyColorAlpha(if (item.isNegated) Color.rgb(220, 38, 38) else primaryColor, animAlpha)
                canvas.drawRect(left, top, left + cardW * 0.038f, bottom, fillPaint)
            }
            MotionCardStyle.TACTICAL_HUD_CARD -> {
                // Animated horizontal scanner beam
                val scanY = top + ((t * 0.55f) % 1f) * cardH
                strokePaint.color = Color.argb((animAlpha * 0.36f).toInt(), 52, 211, 153)
                strokePaint.strokeWidth = (cardH * 0.015f).coerceAtLeast(2f)
                canvas.drawLine(left, scanY, right, scanY, strokePaint)
            }
            MotionCardStyle.SPLIT_SPOTLIGHT_CARD -> {
                // Dual glowing spotlight disc behind the center subject
                val glow = 0.78f + 0.22f * abs(sin(t * 3.8f))
                fillPaint.color = applyColorAlpha(rimColor, (animAlpha * 0.22f * glow).toInt())
                canvas.drawCircle(cx, cy - cardH * 0.06f, cardW * 0.33f, fillPaint)
                fillPaint.color = Color.argb((animAlpha * 0.14f).toInt(), 255, 255, 255)
                canvas.drawCircle(cx, cy - cardH * 0.06f, cardW * 0.22f, fillPaint)
            }
            MotionCardStyle.ROAST_MEME_CARD -> {
                // Bold fiery top/bottom danger bars + crimson flame halo
                fillPaint.color = Color.argb((animAlpha * 0.24f).toInt(), 239, 68, 68)
                canvas.drawCircle(cx, cy - cardH * 0.04f, cardW * 0.34f, fillPaint)
                fillPaint.color = Color.argb(animAlpha, 225, 29, 72)
                canvas.drawRect(left, top, right, top + cardH * 0.025f, fillPaint)
            }
            MotionCardStyle.COMIC_POP_CARD -> {
                // Vibrant yellow comic halftone glow
                val popR = cardW * (0.28f + 0.04f * abs(sin(t * 5f)))
                fillPaint.color = Color.argb((animAlpha * 0.22f).toInt(), 250, 204, 21)
                canvas.drawCircle(cx, cy - cardH * 0.05f, popR, fillPaint)
            }
            MotionCardStyle.DOC_CHRONICLE_CARD -> {
                // Archival side-rule timeline bar
                fillPaint.color = Color.argb((animAlpha * 0.85f).toInt(), 245, 158, 11)
                canvas.drawRect(right - cardW * 0.028f, top, right, bottom, fillPaint)
                fillPaint.color = Color.argb((animAlpha * 0.14f).toInt(), 251, 191, 36)
                canvas.drawCircle(cx, cy - cardH * 0.05f, cardW * 0.32f, fillPaint)
            }
            MotionCardStyle.CYBER_KINETIC_CARD -> {
                // Neon cyan dual corner halo
                fillPaint.color = Color.argb((animAlpha * 0.18f).toInt(), 6, 182, 212)
                canvas.drawCircle(cx, cy - cardH * 0.05f, cardW * 0.34f, fillPaint)
            }
            MotionCardStyle.LUXURY_GOLD_CARD -> {
                // Brushed gold aura + dual metallic side rules
                fillPaint.color = Color.argb((animAlpha * 0.22f).toInt(), 250, 204, 21)
                canvas.drawCircle(cx, cy - cardH * 0.05f, cardW * 0.34f, fillPaint)
                fillPaint.color = Color.argb((animAlpha * 0.90f).toInt(), 245, 158, 11)
                canvas.drawRect(left, top, left + cardW * 0.025f, bottom, fillPaint)
                canvas.drawRect(right - cardW * 0.025f, top, right, bottom, fillPaint)
            }
            MotionCardStyle.NEON_GLASS_HOLO -> {
                // Iridescent dual holo discs + sweeping prismatic scan line
                fillPaint.color = Color.argb((animAlpha * 0.20f).toInt(), 236, 72, 153)
                canvas.drawCircle(cx - cardW * 0.12f, cy - cardH * 0.08f, cardW * 0.28f, fillPaint)
                fillPaint.color = Color.argb((animAlpha * 0.18f).toInt(), 6, 182, 212)
                canvas.drawCircle(cx + cardW * 0.12f, cy + cardH * 0.02f, cardW * 0.28f, fillPaint)
                val scanY = top + ((t * 0.72f) % 1f) * cardH
                strokePaint.color = Color.argb((animAlpha * 0.42f).toInt(), 56, 189, 248)
                strokePaint.strokeWidth = 2.5f
                canvas.drawLine(left, scanY, right, scanY, strokePaint)
            }
            MotionCardStyle.DEFENSE_RADAR_HUD -> {
                // Tactical airspace concentric radar rings + sweep arc inside card
                strokePaint.color = Color.argb((animAlpha * 0.28f).toInt(), 34, 211, 238)
                strokePaint.strokeWidth = 1.6f
                canvas.drawCircle(cx, cy, cardW * 0.36f, strokePaint)
                canvas.drawCircle(cx, cy, cardW * 0.20f, strokePaint)
                val deg = (t * 95f) % 360f
                innerRectF.set(cx - cardW * 0.36f, cy - cardW * 0.36f, cx + cardW * 0.36f, cy + cardW * 0.36f)
                fillPaint.color = Color.argb((animAlpha * 0.16f).toInt(), 34, 211, 238)
                canvas.drawArc(innerRectF, deg - 36f, 36f, true, fillPaint)
            }
            else -> {
                // Soft upper radial highlight behind photo-card subject
                fillPaint.color = Color.argb((animAlpha * 0.14f).toInt(), 56, 189, 248)
                canvas.drawCircle(cx, cy - cardH * 0.07f, cardW * 0.30f, fillPaint)
            }
        }

        // Top mini editorial status header pill inside card
        val headerH = cardH * 0.145f
        val tagText = when {
            item.isNegated -> "FACT CHECK • FALSE / NO"
            item.cardSubtext.isNotBlank() -> item.cardSubtext.uppercase()
            item.motionCardStyle == MotionCardStyle.TACTICAL_HUD_CARD -> "INTEL VISUAL • LIVE"
            item.motionCardStyle == MotionCardStyle.DEFENSE_RADAR_HUD -> "AIRSPACE • RADAR"
            item.motionCardStyle == MotionCardStyle.EDITORIAL_FRAME -> "NEWS DESK • VISUAL"
            item.motionCardStyle == MotionCardStyle.ROAST_MEME_CARD -> "ROAST DESK • HOT TAKE"
            item.motionCardStyle == MotionCardStyle.COMIC_POP_CARD -> "COMEDY & MEME • POP"
            item.motionCardStyle == MotionCardStyle.DOC_CHRONICLE_CARD -> "DOC ARCHIVE • STORY"
            item.motionCardStyle == MotionCardStyle.CYBER_KINETIC_CARD -> "INFOGRAPHIC • DATA"
            item.motionCardStyle == MotionCardStyle.LUXURY_GOLD_CARD -> "PREMIUM EDITION • VIP"
            item.motionCardStyle == MotionCardStyle.NEON_GLASS_HOLO -> "HOLO PRISM • PRO"
            else -> "AUTO MOTION CARD"
        }
        fillPaint.color = Color.argb((animAlpha * 0.52f).toInt(), 6, 10, 18)
        canvas.drawRect(left, top, right, top + headerH, fillPaint)

        // Pulsing status dot on header left
        val dotPulse = 0.55f + 0.45f * abs(sin(t * 5.2f))
        fillPaint.color = applyColorAlpha(
            if (item.isNegated) Color.rgb(239, 68, 68) else rimColor,
            (animAlpha * dotPulse).toInt()
        )
        canvas.drawCircle(left + cardW * 0.085f, top + headerH * 0.52f, headerH * 0.22f, fillPaint)

        textPaint.typeface = monoFace
        textPaint.textSize = (headerH * 0.50f).coerceIn(9f, 24f)
        textPaint.textAlign = Paint.Align.LEFT
        textPaint.color = Color.argb((animAlpha * 0.88f).toInt(), 226, 232, 240)
        canvas.drawText(
            tagText.take(26),
            left + cardW * 0.14f,
            top + headerH * 0.68f,
            textPaint
        )

        // Animated progress thin line at bottom of header showing beat progress
        val beatProg = (localMs / totalDur).coerceIn(0f, 1f)
        fillPaint.color = applyColorAlpha(rimColor, animAlpha)
        canvas.drawRect(left, top + headerH - 2.5f, left + cardW * beatProg, top + headerH, fillPaint)

        // Footer caption band inside card
        val footerText = if (item.showLabelOnVideo) item.calloutBadge.ifBlank { item.label }.trim() else ""
        val hasFooter = footerText.isNotBlank()
        val footerH = if (hasFooter) cardH * 0.21f else 0f
        if (hasFooter) {
            fillPaint.color = Color.argb((animAlpha * 0.84f).toInt(), 8, 12, 22)
            canvas.drawRect(left, bottom - footerH, right, bottom, fillPaint)

            textPaint.typeface = headlineFace
            textPaint.textAlign = Paint.Align.CENTER
            textPaint.textSize = (footerH * 0.46f).coerceIn(11f, 34f)
            val maxTxtW = cardW * 0.86f
            val measured = textPaint.measureText(footerText)
            if (measured > maxTxtW && measured > 1f) {
                textPaint.textSize *= (maxTxtW / measured)
            }
            textPaint.color = Color.argb(animAlpha, 255, 255, 255)
            canvas.drawText(footerText, cx, bottom - footerH * 0.34f, textPaint)
        }

        // Center animated subject visual (vector sticker or custom GIF)
        val visualAreaCenterY = top + headerH + ((cardH - headerH - footerH) * 0.50f)
        val visualSize = minOf(cardW * 0.56f, (cardH - headerH - footerH) * 0.84f)
        drawInnerVisual(cx, visualAreaCenterY, visualSize, localMs, animAlpha)

        canvas.restore()

        // Outer luminous rim border + top specular glass bevel highlight
        strokePaint.color = applyColorAlpha(rimColor, (animAlpha * 0.72f).toInt())
        strokePaint.strokeWidth = (cardW * 0.011f).coerceIn(1.6f, 4f)
        canvas.drawRoundRect(rectF, radius, radius, strokePaint)

        strokePaint.color = Color.argb((animAlpha * 0.36f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = (cardW * 0.005f).coerceIn(1.0f, 2.0f)
        canvas.drawLine(left + radius, top + 1.5f, right - radius, top + 1.5f, strokePaint)

        // Viewfinder / Photo-Frame corner brackets for GLASS_PHOTO_CARD, TACTICAL_HUD_CARD, CYBER_KINETIC_CARD, DOC_CHRONICLE_CARD, LUXURY_GOLD_CARD, NEON_GLASS_HOLO & DEFENSE_RADAR_HUD
        if (item.motionCardStyle == MotionCardStyle.GLASS_PHOTO_CARD ||
            item.motionCardStyle == MotionCardStyle.TACTICAL_HUD_CARD ||
            item.motionCardStyle == MotionCardStyle.CYBER_KINETIC_CARD ||
            item.motionCardStyle == MotionCardStyle.DOC_CHRONICLE_CARD ||
            item.motionCardStyle == MotionCardStyle.LUXURY_GOLD_CARD ||
            item.motionCardStyle == MotionCardStyle.NEON_GLASS_HOLO ||
            item.motionCardStyle == MotionCardStyle.DEFENSE_RADAR_HUD
        ) {
            val brLen = cardW * 0.085f
            val inset = cardW * 0.03f
            strokePaint.color = applyColorAlpha(
                if (item.isNegated) Color.rgb(239, 68, 68) else Color.rgb(250, 204, 21),
                animAlpha
            )
            strokePaint.strokeWidth = (cardW * 0.014f).coerceIn(2f, 4.5f)
            // Top-left bracket
            canvas.drawLine(left - inset, top + brLen, left - inset, top - inset, strokePaint)
            canvas.drawLine(left - inset, top - inset, left + brLen, top - inset, strokePaint)
            // Top-right bracket
            canvas.drawLine(right - brLen, top - inset, right + inset, top - inset, strokePaint)
            canvas.drawLine(right + inset, top - inset, right + inset, top + brLen, strokePaint)
            // Bottom-left bracket
            canvas.drawLine(left - inset, bottom - brLen, left - inset, bottom + inset, strokePaint)
            canvas.drawLine(left - inset, bottom + inset, left + brLen, bottom + inset, strokePaint)
            // Bottom-right bracket
            canvas.drawLine(right - brLen, bottom + inset, right + inset, bottom + inset, strokePaint)
            canvas.drawLine(right + inset, bottom - brLen, right + inset, bottom + inset, strokePaint)
        }

        // Semantic Negation Red X Stamp on top-right corner of the card when negated
        if (item.isNegated) {
            val rx = (right - cardW * 0.06f).coerceAtMost(w - minDim * 0.06f)
            val ry = (top + headerH + cardH * 0.07f).coerceAtLeast(minDim * 0.08f)
            val badgeR = (cardW * 0.095f).coerceIn(13f, minDim * 0.075f)
            fillPaint.color = Color.argb((animAlpha * 0.35f).toInt(), 239, 68, 68)
            canvas.drawCircle(rx, ry, badgeR * 1.35f, fillPaint)
            fillPaint.color = Color.argb(animAlpha, 220, 38, 38)
            canvas.drawCircle(rx, ry, badgeR, fillPaint)
            strokePaint.color = Color.argb(animAlpha, 255, 255, 255)
            strokePaint.strokeWidth = (badgeR * 0.24f).coerceAtLeast(2f)
            val arm = badgeR * 0.45f
            canvas.drawLine(rx - arm, ry - arm, rx + arm, ry + arm, strokePaint)
            canvas.drawLine(rx + arm, ry - arm, rx - arm, ry + arm, strokePaint)
        }

        canvas.restore()
    }

    private fun applyColorAlpha(color: Int, alpha: Int): Int {
        val a = (Color.alpha(color) * (alpha / 255f)).toInt().coerceIn(0, 255)
        return Color.argb(a, Color.red(color), Color.green(color), Color.blue(color))
    }
}
