package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.text.TextPaint
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * Extended procedural Canvas draw shapes for the 27 expanded newsroom stickers
 * plus the Dynamic Random Keyword Kinetic Card.
 */
object AnimatedStickerExtraShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val labelPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawExtra(
        c: Canvas,
        kind: AnimatedStickerKind,
        r: Float,
        t: Float,
        alpha: Int,
        labelText: String,
        typeface: Typeface?
    ) {
        when (kind) {
            AnimatedStickerKind.ACCIDENT_CRASH -> drawAccidentCrash(c, r, t, alpha)
            AnimatedStickerKind.INJURED_MEDICAL -> drawInjuredMedical(c, r, t, alpha)
            AnimatedStickerKind.CASUALTY_TRIBUTE -> drawCasualtyTribute(c, r, t, alpha)
            AnimatedStickerKind.AMBULANCE_RESCUE -> drawAmbulance(c, r, t, alpha)
            AnimatedStickerKind.RIOT_PROTEST -> drawRiotProtest(c, r, t, alpha)
            AnimatedStickerKind.EARTHQUAKE -> drawEarthquake(c, r, t, alpha)
            AnimatedStickerKind.GOVERNMENT_PARLIAMENT -> drawParliament(c, r, alpha)
            AnimatedStickerKind.ID_CARD_PASSPORT -> drawIdCard(c, r, t, alpha)
            AnimatedStickerKind.VOTE_ELECTION -> drawVoteBox(c, r, t, alpha)
            AnimatedStickerKind.COURT_JUSTICE -> drawCourtJustice(c, r, t, alpha)
            AnimatedStickerKind.DOCUMENT_GAZETTE -> drawDocumentGazette(c, r, t, alpha)
            AnimatedStickerKind.ELECTRIC_POWER -> drawElectricPower(c, r, t, alpha)
            AnimatedStickerKind.GAS_CYLINDER -> drawGasCylinder(c, r, t, alpha)
            AnimatedStickerKind.FACTORY_INDUSTRY -> drawFactory(c, r, t, alpha)
            AnimatedStickerKind.SOLAR_ENERGY -> drawSolarEnergy(c, r, t, alpha)
            AnimatedStickerKind.GOODS_MARKET -> drawGoodsMarket(c, r, t, alpha)
            AnimatedStickerKind.PRICE_DROP_CHART -> drawPriceDropChart(c, r, t, alpha)
            AnimatedStickerKind.PIE_STATS_CHART -> drawPieStatsChart(c, r, t, alpha)
            AnimatedStickerKind.INFLATION_TAG -> drawInflationTag(c, r, t, alpha)
            AnimatedStickerKind.CYBER_HACK -> drawCyberHack(c, r, t, alpha)
            AnimatedStickerKind.MOSQUE_ISLAMIC -> drawMosque(c, r, t, alpha)
            AnimatedStickerKind.CRESCENT_RAMADAN -> drawCrescentRamadan(c, r, t, alpha)
            AnimatedStickerKind.AGRICULTURE_CROP -> drawAgricultureCrop(c, r, t, alpha)
            AnimatedStickerKind.JOB_CAREER -> drawJobCareer(c, r, alpha)
            AnimatedStickerKind.HEART_DONATE -> drawHeartDonate(c, r, t, alpha)
            AnimatedStickerKind.EDUCATION_BOOK -> drawEducationBook(c, r, t, alpha)
            AnimatedStickerKind.SPORTS_TROPHY -> drawSportsTrophy(c, r, t, alpha)
            AnimatedStickerKind.DYNAMIC_KEYWORD_CARD -> drawDynamicKeywordCard(c, r, t, labelText, typeface, alpha)
            else -> AnimatedStickerWorldShapes.drawWorld(c, kind, r, t, alpha)
        }
    }

    private fun drawAccidentCrash(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Two angled vehicles + red impact star
        c.save()
        c.rotate(-16f)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(-r * 0.82f, -r * 0.05f, -r * 0.08f, r * 0.38f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        c.restore()

        c.save()
        c.rotate(18f)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(r * 0.05f, -r * 0.05f, r * 0.80f, r * 0.38f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        c.restore()

        val spark = 0.8f + 0.25f * abs(sin(t * 10f))
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        path.reset()
        for (i in 0 until 10) {
            val a = i * PI / 5.0
            val rad = if (i % 2 == 0) r * 0.42f * spark else r * 0.18f
            val px = (cos(a) * rad).toFloat()
            val py = -r * 0.24f + (sin(a) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawInjuredMedical(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Bandage + pulsing red medical heart/cross
        c.save()
        c.rotate(-28f)
        fillPaint.color = Color.argb(alpha, 254, 243, 199)
        rectF.set(-r * 0.80f, -r * 0.24f, r * 0.80f, r * 0.24f)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.26f, -r * 0.20f, r * 0.26f, r * 0.20f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        c.restore()

        val pulse = 0.9f + 0.14f * abs(sin(t * 6f))
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.36f, -r * 0.36f, r * 0.28f * pulse, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawRect(r * 0.31f, -r * 0.50f, r * 0.41f, -r * 0.22f, fillPaint)
        c.drawRect(r * 0.22f, -r * 0.41f, r * 0.50f, -r * 0.31f, fillPaint)
    }

    private fun drawCasualtyTribute(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Memorial candle & glowing flame
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.24f, -r * 0.12f, r * 0.24f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        rectF.set(-r * 0.48f, r * 0.62f, r * 0.48f, r * 0.78f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        val flicker = 0.88f + 0.14f * sin(t * 9f)
        fillPaint.color = Color.argb((alpha * 0.35f).toInt(), 251, 191, 36)
        c.drawCircle(0f, -r * 0.42f, r * 0.42f * flicker, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(0f, -r * 0.74f)
        path.quadTo(r * 0.24f, -r * 0.34f, 0f, -r * 0.16f)
        path.quadTo(-r * 0.24f, -r * 0.34f, 0f, -r * 0.74f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawAmbulance(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.80f, -r * 0.36f, r * 0.62f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        rectF.set(r * 0.36f, -r * 0.16f, r * 0.84f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        // Red cross
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRect(-r * 0.28f, -r * 0.22f, -r * 0.12f, r * 0.18f, fillPaint)
        c.drawRect(-r * 0.40f, -r * 0.10f, 0f, r * 0.06f, fillPaint)
        // Flashing siren on roof
        val flashOn = (t * 8f).toInt() % 2 == 0
        fillPaint.color = if (flashOn) Color.argb(alpha, 239, 68, 68) else Color.argb(alpha, 56, 189, 248)
        c.drawCircle(-r * 0.06f, -r * 0.44f, r * 0.14f, fillPaint)
        // Wheels
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.44f, r * 0.42f, r * 0.18f, fillPaint)
        c.drawCircle(r * 0.46f, r * 0.42f, r * 0.18f, fillPaint)
    }

    private fun drawRiotProtest(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Raised megaphone + protest placard
        val bob = sin(t * 7f) * r * 0.05f
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.68f, -r * 0.64f + bob, r * 0.26f, -r * 0.04f + bob)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        fillPaint.color = Color.argb(alpha, 120, 53, 15)
        c.drawRect(-r * 0.26f, -r * 0.04f + bob, -r * 0.16f, r * 0.72f, fillPaint)
        // Megaphone cone
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(r * 0.10f, r * 0.18f)
        path.lineTo(r * 0.76f, -r * 0.10f)
        path.lineTo(r * 0.76f, r * 0.50f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawEarthquake(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Seismograph waveform + cracked building
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.11f
        path.reset()
        path.moveTo(-r * 0.85f, 0f)
        path.lineTo(-r * 0.52f, 0f)
        path.lineTo(-r * 0.34f, -r * 0.58f * (0.8f + 0.2f * sin(t * 16f)))
        path.lineTo(-r * 0.10f, r * 0.65f)
        path.lineTo(r * 0.16f, -r * 0.72f)
        path.lineTo(r * 0.40f, r * 0.42f)
        path.lineTo(r * 0.58f, 0f)
        path.lineTo(r * 0.85f, 0f)
        c.drawPath(path, strokePaint)
    }

    private fun drawParliament(c: Canvas, r: Float, alpha: Int) {
        // Classical dome + pillars
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.46f, -r * 0.76f, r * 0.46f, -r * 0.05f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        c.drawRect(-r * 0.04f, -r * 0.88f, r * 0.04f, -r * 0.68f, fillPaint)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        c.drawRect(-r * 0.74f, -r * 0.38f, r * 0.74f, -r * 0.24f, fillPaint)
        for (i in -2..2) {
            val px = i * r * 0.28f
            c.drawRect(px - r * 0.07f, -r * 0.24f, px + r * 0.07f, r * 0.54f, fillPaint)
        }
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawRect(-r * 0.84f, r * 0.54f, r * 0.84f, r * 0.74f, fillPaint)
    }

    private fun drawIdCard(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Smart Card / NID / Passport
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.84f, -r * 0.52f, r * 0.84f, r * 0.52f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawRect(-r * 0.84f, -r * 0.52f, r * 0.84f, -r * 0.26f, fillPaint)
        // Avatar photo + gold chip
        fillPaint.color = Color.argb(alpha, 30, 58, 138)
        rectF.set(-r * 0.68f, -r * 0.12f, -r * 0.26f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(r * 0.34f, -r * 0.12f, r * 0.66f, r * 0.12f)
        c.drawRoundRect(rectF, r * 0.05f, r * 0.05f, fillPaint)
        // Scan shimmer line
        val scanY = -r * 0.45f + ((t * 0.7f) % 1f) * r * 0.90f
        fillPaint.color = Color.argb((alpha * 0.6f).toInt(), 6, 182, 212)
        c.drawRect(-r * 0.84f, scanY, r * 0.84f, scanY + r * 0.05f, fillPaint)
    }

    private fun drawVoteBox(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        rectF.set(-r * 0.66f, -r * 0.06f, r * 0.66f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        // Ballot dropping in
        val drop = abs(sin(t * 3f)) * r * 0.18f
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.28f, -r * 0.72f + drop, r * 0.28f, -r * 0.06f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, r * 0.34f, r * 0.20f, fillPaint)
    }

    private fun drawCourtJustice(c: Canvas, r: Float, t: Float, alpha: Int) {
        val tilt = sin(t * 3f) * 8f
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(0f, -r * 0.70f, 0f, r * 0.65f, strokePaint)
        c.drawLine(-r * 0.38f, r * 0.65f, r * 0.38f, r * 0.65f, strokePaint)

        c.save()
        c.rotate(tilt, 0f, -r * 0.55f)
        c.drawLine(-r * 0.68f, -r * 0.55f, r * 0.68f, -r * 0.55f, strokePaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.88f, -r * 0.24f, -r * 0.44f, r * 0.18f)
        c.drawArc(rectF, 0f, 180f, true, fillPaint)
        rectF.set(r * 0.44f, -r * 0.24f, r * 0.88f, r * 0.18f)
        c.drawArc(rectF, 0f, 180f, true, fillPaint)
        c.restore()
    }

    private fun drawDocumentGazette(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.56f, -r * 0.76f, r * 0.56f, r * 0.76f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        fillPaint.color = Color.argb(alpha, 100, 116, 139)
        for (i in 0..2) {
            val y = -r * 0.46f + i * r * 0.26f
            c.drawRect(-r * 0.36f, y, r * 0.36f, y + r * 0.10f, fillPaint)
        }
        val stamp = 0.9f + 0.12f * abs(sin(t * 4f))
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.22f, r * 0.40f, r * 0.22f * stamp, fillPaint)
    }

    private fun drawElectricPower(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.88f + 0.14f * abs(sin(t * 10f))
        fillPaint.color = Color.argb((alpha * 0.30f).toInt(), 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.85f * pulse, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        path.reset()
        path.moveTo(r * 0.18f, -r * 0.84f)
        path.lineTo(-r * 0.44f, r * 0.08f)
        path.lineTo(r * 0.04f, r * 0.08f)
        path.lineTo(-r * 0.20f, r * 0.84f)
        path.lineTo(r * 0.48f, -r * 0.08f)
        path.lineTo(0f, -r * 0.08f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawGasCylinder(c: Canvas, r: Float, t: Float, alpha: Int) {
        // LPG gas cylinder + blue-orange flame
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.46f, -r * 0.26f, r * 0.46f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.26f, r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 203, 213, 225)
        c.drawRect(-r * 0.18f, -r * 0.46f, r * 0.18f, -r * 0.24f, fillPaint)
        // Gas flame on top
        val flicker = 0.85f + 0.16f * sin(t * 11f)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, -r * 0.64f, r * 0.22f * flicker, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, -r * 0.58f, r * 0.11f, fillPaint)
    }

    private fun drawFactory(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 71, 85, 105)
        c.drawRect(-r * 0.45f, -r * 0.68f, -r * 0.18f, r * 0.10f, fillPaint)
        c.drawRect(r * 0.15f, -r * 0.56f, r * 0.40f, r * 0.10f, fillPaint)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        path.reset()
        path.moveTo(-r * 0.80f, r * 0.72f)
        path.lineTo(-r * 0.80f, r * 0.05f)
        path.lineTo(-r * 0.28f, -r * 0.20f)
        path.lineTo(-r * 0.28f, r * 0.05f)
        path.lineTo(r * 0.26f, -r * 0.20f)
        path.lineTo(r * 0.26f, r * 0.05f)
        path.lineTo(r * 0.80f, -r * 0.20f)
        path.lineTo(r * 0.80f, r * 0.72f)
        path.close()
        c.drawPath(path, fillPaint)
        // Smoke puff
        val drift = (t * r * 0.25f) % (r * 0.30f)
        fillPaint.color = Color.argb((alpha * 0.75f).toInt(), 203, 213, 225)
        c.drawCircle(-r * 0.30f + drift, -r * 0.82f, r * 0.14f, fillPaint)
    }

    private fun drawSolarEnergy(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(-r * 0.48f, -r * 0.48f, r * (0.24f + 0.04f * sin(t * 5f)), fillPaint)
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        path.reset()
        path.moveTo(-r * 0.42f, -r * 0.10f)
        path.lineTo(r * 0.74f, -r * 0.10f)
        path.lineTo(r * 0.56f, r * 0.66f)
        path.lineTo(-r * 0.68f, r * 0.66f)
        path.close()
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 186, 230, 253)
        strokePaint.strokeWidth = r * 0.05f
        c.drawLine(-r * 0.54f, r * 0.28f, r * 0.64f, r * 0.28f, strokePaint)
        c.drawLine(r * 0.06f, -r * 0.10f, -r * 0.06f, r * 0.66f, strokePaint)
    }

    private fun drawGoodsMarket(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Shopping basket with essential goods
        val bounce = sin(t * 5f) * r * 0.04f
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(-r * 0.24f, -r * 0.22f + bounce, r * 0.24f, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(r * 0.22f, -r * 0.18f + bounce, r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(-r * 0.78f, r * 0.02f)
        path.lineTo(r * 0.78f, r * 0.02f)
        path.lineTo(r * 0.58f, r * 0.70f)
        path.lineTo(-r * 0.58f, r * 0.70f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawPriceDropChart(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        val drop = 0.75f + 0.25f * abs(sin(t * 3f))
        c.drawRect(-r * 0.68f, -r * 0.55f, -r * 0.36f, r * 0.72f, fillPaint)
        c.drawRect(-r * 0.16f, -r * 0.10f, r * 0.16f, r * 0.72f, fillPaint)
        c.drawRect(r * 0.36f, r * 0.35f * drop, r * 0.68f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(-r * 0.70f, -r * 0.72f, 0f, -r * 0.24f, strokePaint)
        c.drawLine(0f, -r * 0.24f, r * 0.70f, r * 0.22f, strokePaint)
    }

    private fun drawPieStatsChart(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sweep = 110f + 40f * sin(t * 2.5f)
        rectF.set(-r * 0.74f, -r * 0.74f, r * 0.74f, r * 0.74f)
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawArc(rectF, 0f, sweep, true, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawArc(rectF, sweep, 130f, true, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawArc(rectF, sweep + 130f, 360f - (sweep + 130f), true, fillPaint)
    }

    private fun drawInflationTag(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.92f + 0.08f * sin(t * 6f)
        c.save()
        c.scale(pulse, pulse)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.70f, -r * 0.42f)
        path.lineTo(r * 0.24f, -r * 0.42f)
        path.lineTo(r * 0.78f, 0f)
        path.lineTo(r * 0.24f, r * 0.42f)
        path.lineTo(-r * 0.70f, r * 0.42f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.34f, 0f, r * 0.14f, fillPaint)
        c.restore()
    }

    private fun drawCyberHack(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.66f, -r * 0.24f, r * 0.66f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.11f
        rectF.set(-r * 0.36f, -r * 0.74f, r * 0.36f, 0f)
        c.drawArc(rectF, 180f, 180f, false, strokePaint)
        val blink = (t * 6f).toInt() % 2 == 0
        fillPaint.color = if (blink) Color.argb(alpha, 239, 68, 68) else Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.20f, r * 0.18f, fillPaint)
    }

    private fun drawMosque(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Golden dome + minarets + crescent finial
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawRect(-r * 0.78f, -r * 0.48f, -r * 0.58f, r * 0.68f, fillPaint)
        c.drawRect(r * 0.58f, -r * 0.48f, r * 0.78f, r * 0.68f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.54f, r * 0.04f, r * 0.54f, r * 0.68f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.48f, -r * 0.64f, r * 0.48f, r * 0.12f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        val glow = 0.85f + 0.15f * sin(t * 4f)
        c.drawCircle(0f, -r * 0.76f, r * 0.10f * glow, fillPaint)
        // Arch door
        fillPaint.color = Color.argb(alpha, 15, 118, 110)
        rectF.set(-r * 0.18f, r * 0.24f, r * 0.18f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
    }

    private fun drawCrescentRamadan(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Glowing crescent + star
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(-r * 0.08f, 0f, r * 0.64f, fillPaint)
        fillPaint.color = Color.argb(alpha, 14, 19, 32)
        c.drawCircle(r * 0.22f, -r * 0.12f, r * 0.56f, fillPaint)

        val twinkle = 0.75f + 0.25f * abs(sin(t * 6f))
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(r * 0.44f, -r * 0.34f, r * 0.16f * twinkle, fillPaint)
    }

    private fun drawAgricultureCrop(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sway = sin(t * 3.5f) * r * 0.10f
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        strokePaint.strokeWidth = r * 0.11f
        c.drawLine(0f, r * 0.74f, sway, -r * 0.54f, strokePaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        for (i in -1..1) {
            val y = -r * 0.42f + (i + 1) * r * 0.28f
            c.drawCircle(-r * 0.24f + sway * 0.7f, y, r * 0.15f, fillPaint)
            c.drawCircle(r * 0.24f + sway * 0.7f, y, r * 0.15f, fillPaint)
        }
    }

    private fun drawJobCareer(c: Canvas, r: Float, alpha: Int) {
        // Briefcase + cyan check badge
        strokePaint.color = Color.argb(alpha, 203, 213, 225)
        strokePaint.strokeWidth = r * 0.10f
        c.drawRect(-r * 0.28f, -r * 0.56f, r * 0.28f, -r * 0.26f, strokePaint)
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        rectF.set(-r * 0.76f, -r * 0.30f, r * 0.76f, r * 0.62f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRect(-r * 0.14f, -r * 0.04f, r * 0.14f, r * 0.16f, fillPaint)
    }

    private fun drawHeartDonate(c: Canvas, r: Float, t: Float, alpha: Int) {
        val beat = 0.92f + 0.12f * abs(sin(t * 5f))
        c.save()
        c.scale(beat, beat)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(-r * 0.28f, -r * 0.16f, r * 0.34f, fillPaint)
        c.drawCircle(r * 0.28f, -r * 0.16f, r * 0.34f, fillPaint)
        path.reset()
        path.moveTo(-r * 0.60f, -r * 0.04f)
        path.lineTo(0f, r * 0.68f)
        path.lineTo(r * 0.60f, -r * 0.04f)
        path.close()
        c.drawPath(path, fillPaint)
        c.restore()
    }

    private fun drawEducationBook(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Open book + graduation cap accent
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(-r * 0.78f, -r * 0.10f, -r * 0.04f, r * 0.62f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        rectF.set(r * 0.04f, -r * 0.10f, r * 0.78f, r * 0.62f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)

        val hover = sin(t * 4f) * r * 0.05f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        path.reset()
        path.moveTo(0f, -r * 0.76f + hover)
        path.lineTo(r * 0.68f, -r * 0.48f + hover)
        path.lineTo(0f, -r * 0.22f + hover)
        path.lineTo(-r * 0.68f, -r * 0.48f + hover)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawSportsTrophy(c: Canvas, r: Float, t: Float, alpha: Int) {
        val shine = 0.92f + 0.08f * sin(t * 5f)
        c.save()
        c.scale(shine, shine)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        path.reset()
        path.moveTo(-r * 0.56f, -r * 0.64f)
        path.lineTo(r * 0.56f, -r * 0.64f)
        path.quadTo(r * 0.48f, r * 0.18f, 0f, r * 0.26f)
        path.quadTo(-r * 0.48f, r * 0.18f, -r * 0.56f, -r * 0.64f)
        path.close()
        c.drawPath(path, fillPaint)
        c.drawRect(-r * 0.12f, r * 0.22f, r * 0.12f, r * 0.56f, fillPaint)
        c.drawRect(-r * 0.44f, r * 0.56f, r * 0.44f, r * 0.74f, fillPaint)
        c.restore()
    }

    /**
     * Kinetic broadcast badge used for ANY random / unknown script keyword offline.
     */
    private fun drawDynamicKeywordCard(
        c: Canvas,
        r: Float,
        t: Float,
        labelText: String,
        typeface: Typeface?,
        alpha: Int
    ) {
        val display = labelText.trim().ifBlank { "BREAKING" }.take(24)
        val pulse = 0.96f + 0.05f * sin(t * 5f)
        c.save()
        c.scale(pulse, pulse)

        // Outer neon shadow glow
        fillPaint.color = Color.argb((alpha * 0.28f).toInt(), 6, 182, 212)
        rectF.set(-r * 1.18f, -r * 0.54f, r * 1.18f, r * 0.54f)
        c.drawRoundRect(rectF, r * 0.22f, r * 0.22f, fillPaint)

        // Core dark studio card
        fillPaint.color = Color.argb((alpha * 0.94f).toInt(), 12, 18, 30)
        rectF.set(-r * 1.08f, -r * 0.44f, r * 1.08f, r * 0.44f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)

        // Top crimson broadcast accent strip + border
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.06f
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, strokePaint)

        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.88f, -r * 0.44f, r * 0.88f, -r * 0.28f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)

        // Auto-fit text inside card width
        labelPaint.typeface = typeface ?: Typeface.DEFAULT_BOLD
        labelPaint.color = Color.argb(alpha, 255, 255, 255)
        var textSz = r * 0.36f
        labelPaint.textSize = textSz
        val maxW = r * 1.85f
        val measured = labelPaint.measureText(display)
        if (measured > maxW && measured > 0f) {
            textSz *= (maxW / measured).coerceIn(0.45f, 1.0f)
            labelPaint.textSize = textSz
        }
        c.drawText(display, 0f, textSz * 0.45f, labelPaint)
        c.restore()
    }
}
