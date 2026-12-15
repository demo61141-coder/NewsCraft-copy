package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import com.example.model.AnimatedStickerKind
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

/**
 * 29 dedicated procedural Canvas vector shapes for Business, Tech/AI, Water, Sky,
 * People (মানুষ), Knife/Crime (চাকু), Fighting/Brawl (মারামারি), Medicine, Food, Media & Audio.
 */
object AnimatedStickerWorldShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawWorld(c: Canvas, kind: AnimatedStickerKind, r: Float, t: Float, alpha: Int) {
        when (kind) {
            AnimatedStickerKind.KNIFE_DAGGER -> drawKnifeDagger(c, r, t, alpha)
            AnimatedStickerKind.PUNCH_BRAWL -> drawPunchBrawl(c, r, t, alpha)
            AnimatedStickerKind.HANDCUFFS_ARREST -> drawHandcuffs(c, r, t, alpha)
            AnimatedStickerKind.CCTV_CAMERA -> drawCctvCamera(c, r, t, alpha)
            AnimatedStickerKind.BUSINESS_OFFICE -> drawBusinessOffice(c, r, t, alpha)
            AnimatedStickerKind.ECOMMERCE_CART -> drawEcommerceCart(c, r, t, alpha)
            AnimatedStickerKind.GLOBE_TRADE -> drawGlobeTrade(c, r, t, alpha)
            AnimatedStickerKind.DELIVERY_PARCEL -> drawDeliveryParcel(c, r, t, alpha)
            AnimatedStickerKind.LAPTOP_CODE -> drawLaptopCode(c, r, t, alpha)
            AnimatedStickerKind.AI_ROBOT -> drawAiRobot(c, r, t, alpha)
            AnimatedStickerKind.CLOUD_SERVER -> drawCloudServer(c, r, t, alpha)
            AnimatedStickerKind.DRONE_TECH -> drawDroneTech(c, r, t, alpha)
            AnimatedStickerKind.WIFI_5G -> drawWifi5g(c, r, t, alpha)
            AnimatedStickerKind.WATER_DROP -> drawWaterDrop(c, r, t, alpha)
            AnimatedStickerKind.FLOOD_SUBMERGE -> drawFloodSubmerge(c, r, t, alpha)
            AnimatedStickerKind.DAM_WATERFALL -> drawDamWaterfall(c, r, t, alpha)
            AnimatedStickerKind.SKY_CLOUDS -> drawSkyClouds(c, r, t, alpha)
            AnimatedStickerKind.MOON_STARS -> drawMoonStars(c, r, t, alpha)
            AnimatedStickerKind.RAINBOW_SKY -> drawRainbowSky(c, r, t, alpha)
            AnimatedStickerKind.ROCKET_SPACE -> drawRocketSpace(c, r, t, alpha)
            AnimatedStickerKind.WOMAN_PERSON -> drawWomanPerson(c, r, t, alpha)
            AnimatedStickerKind.FAMILY_GROUP -> drawFamilyGroup(c, r, t, alpha)
            AnimatedStickerKind.WORKER_HELMET -> drawWorkerHelmet(c, r, t, alpha)
            AnimatedStickerKind.DOCTOR_NURSE -> drawDoctorNurse(c, r, t, alpha)
            AnimatedStickerKind.STUDENT_YOUTH -> drawStudentYouth(c, r, t, alpha)
            AnimatedStickerKind.MEDICINE_PILL -> drawMedicinePill(c, r, t, alpha)
            AnimatedStickerKind.FOOD_PLATE -> drawFoodPlate(c, r, t, alpha)
            AnimatedStickerKind.CAMERA_MEDIA -> drawCameraMedia(c, r, t, alpha)
            AnimatedStickerKind.MUSIC_AUDIO -> drawMusicAudio(c, r, t, alpha)
            else -> AnimatedStickerCreativeShapes.drawCreative(c, kind, r, t, alpha)
        }
    }

    private fun drawKnifeDagger(c: Canvas, r: Float, t: Float, alpha: Int) {
        val slash = sin(t * 7f) * 8f
        c.save()
        c.rotate(-38f + slash)
        // Gleaming steel blade
        path.reset()
        path.moveTo(-r * 0.14f, -r * 0.12f)
        path.lineTo(r * 0.86f, -r * 0.04f)
        path.lineTo(r * 0.12f, r * 0.22f)
        path.lineTo(-r * 0.14f, r * 0.18f)
        path.close()
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        c.drawPath(path, fillPaint)
        // Blade shine edge
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.04f
        c.drawLine(-r * 0.08f, -r * 0.08f, r * 0.78f, -r * 0.03f, strokePaint)
        // Guard & crimson/dark grip handle
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawRect(-r * 0.22f, -r * 0.28f, -r * 0.10f, r * 0.30f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.76f, -r * 0.14f, -r * 0.20f, r * 0.14f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        c.restore()
        // Urgent alert spark near tip
        val glint = 0.6f + 0.4f * abs(sin(t * 9f))
        fillPaint.color = Color.argb((alpha * glint).toInt(), 239, 68, 68)
        c.drawCircle(r * 0.56f, -r * 0.48f, r * 0.16f, fillPaint)
    }

    private fun drawPunchBrawl(c: Canvas, r: Float, t: Float, alpha: Int) {
        val clash = abs(sin(t * 8f)) * r * 0.14f
        // Left fist
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.84f + clash, -r * 0.22f, -r * 0.24f + clash, r * 0.24f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        // Right fist
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        rectF.set(r * 0.24f - clash, -r * 0.22f, r * 0.84f - clash, r * 0.24f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        // Central jagged impact burst
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        path.reset()
        for (i in 0 until 10) {
            val ang = i * PI / 5.0
            val rad = if (i % 2 == 0) r * 0.42f else r * 0.18f
            val px = (cos(ang) * rad).toFloat()
            val py = (sin(ang) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.16f, fillPaint)
    }

    private fun drawHandcuffs(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sway = sin(t * 4f) * 6f
        c.save()
        c.rotate(sway)
        strokePaint.color = Color.argb(alpha, 203, 213, 225)
        strokePaint.strokeWidth = r * 0.13f
        c.drawCircle(-r * 0.42f, r * 0.12f, r * 0.34f, strokePaint)
        c.drawCircle(r * 0.42f, r * 0.12f, r * 0.34f, strokePaint)
        // Connecting chain links
        strokePaint.color = Color.argb(alpha, 245, 158, 11)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(-r * 0.20f, -r * 0.20f, r * 0.20f, -r * 0.20f, strokePaint)
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawCircle(0f, -r * 0.36f, r * 0.12f, fillPaint)
        c.restore()
    }

    private fun drawCctvCamera(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pan = sin(t * 2.5f) * 14f
        strokePaint.color = Color.argb(alpha, 148, 163, 184)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(-r * 0.72f, -r * 0.56f, -r * 0.72f, r * 0.20f, strokePaint)
        c.drawLine(-r * 0.72f, -r * 0.16f, -r * 0.22f, -r * 0.16f, strokePaint)

        c.save()
        c.rotate(pan, -r * 0.20f, -r * 0.16f)
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.34f, -r * 0.40f, r * 0.52f, r * 0.08f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawRect(r * 0.46f, -r * 0.34f, r * 0.66f, r * 0.02f, fillPaint)
        // Blinking REC dot
        if ((t * 4f).toInt() % 2 == 0) {
            fillPaint.color = Color.argb(alpha, 239, 68, 68)
            c.drawCircle(-r * 0.12f, -r * 0.24f, r * 0.09f, fillPaint)
        }
        c.restore()
    }

    private fun drawBusinessOffice(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 30, 58, 138)
        rectF.set(-r * 0.54f, -r * 0.78f, r * 0.22f, r * 0.74f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(r * 0.12f, -r * 0.42f, r * 0.66f, r * 0.74f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        // Animated illuminated floor bars
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        for (row in 0..3) {
            val y = -r * 0.56f + row * r * 0.28f
            val on = ((t * 2f).toInt() + row) % 2 == 0
            fillPaint.color = if (on) Color.argb(alpha, 250, 204, 21) else Color.argb(alpha, 125, 211, 252)
            c.drawRect(-r * 0.38f, y, r * 0.06f, y + r * 0.12f, fillPaint)
        }
    }

    private fun drawEcommerceCart(c: Canvas, r: Float, t: Float, alpha: Int) {
        val roll = sin(t * 4f) * r * 0.05f
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.11f
        path.reset()
        path.moveTo(-r * 0.80f + roll, -r * 0.44f)
        path.lineTo(-r * 0.54f + roll, -r * 0.44f)
        path.lineTo(-r * 0.34f + roll, r * 0.26f)
        path.lineTo(r * 0.58f + roll, r * 0.26f)
        path.lineTo(r * 0.76f + roll, -r * 0.20f)
        path.lineTo(-r * 0.44f + roll, -r * 0.20f)
        c.drawPath(path, strokePaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawRect(-r * 0.18f + roll, -r * 0.54f, r * 0.32f + roll, -r * 0.16f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(-r * 0.24f + roll, r * 0.48f, r * 0.15f, fillPaint)
        c.drawCircle(r * 0.46f + roll, r * 0.48f, r * 0.15f, fillPaint)
    }

    private fun drawGlobeTrade(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawCircle(0f, 0f, r * 0.72f, fillPaint)
        strokePaint.color = Color.argb(alpha, 16, 185, 129)
        strokePaint.strokeWidth = r * 0.07f
        val rx = r * (0.24f + 0.18f * abs(sin(t * 2f)))
        rectF.set(-rx, -r * 0.72f, rx, r * 0.72f)
        c.drawOval(rectF, strokePaint)
        c.drawLine(-r * 0.70f, 0f, r * 0.70f, 0f, strokePaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.90f, -r * 0.46f, r * 0.90f, r * 0.46f)
        c.drawArc(rectF, 200f, 140f, false, strokePaint)
    }

    private fun drawDeliveryParcel(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 6f) * r * 0.06f
        fillPaint.color = Color.argb(alpha, 217, 119, 6)
        rectF.set(-r * 0.56f, -r * 0.48f + bob, r * 0.62f, r * 0.54f + bob)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 254, 243, 199)
        c.drawRect(-r * 0.12f, -r * 0.48f + bob, r * 0.18f, -r * 0.04f + bob, fillPaint)
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.08f
        c.drawLine(-r * 0.88f, -r * 0.14f, -r * 0.64f, -r * 0.14f, strokePaint)
        c.drawLine(-r * 0.84f, r * 0.16f, -r * 0.64f, r * 0.16f, strokePaint)
    }

    private fun drawLaptopCode(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        rectF.set(-r * 0.68f, -r * 0.58f, r * 0.68f, r * 0.32f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.06f
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, strokePaint)
        // Animated code lines
        val shift = ((t * 3f).toInt() % 3) * r * 0.10f
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawRect(-r * 0.48f, -r * 0.36f, r * 0.22f + shift * 0.4f, -r * 0.24f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRect(-r * 0.48f, -r * 0.12f, r * 0.40f - shift * 0.3f, 0f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.86f, r * 0.32f, r * 0.86f, r * 0.54f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
    }

    private fun drawAiRobot(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Antenna
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(0f, -r * 0.82f, 0f, -r * 0.48f, strokePaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, -r * 0.82f, r * (0.10f + 0.04f * abs(sin(t * 7f))), fillPaint)
        // Head
        fillPaint.color = Color.argb(alpha, 30, 58, 138)
        rectF.set(-r * 0.68f, -r * 0.48f, r * 0.68f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.24f, r * 0.24f, fillPaint)
        // Glowing AI visor eyes
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawCircle(-r * 0.26f, -r * 0.04f, r * 0.16f, fillPaint)
        c.drawCircle(r * 0.26f, -r * 0.04f, r * 0.16f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.32f, r * 0.26f, r * 0.32f, r * 0.38f, fillPaint)
    }

    private fun drawCloudServer(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(-r * 0.32f, -r * 0.22f, r * 0.32f, fillPaint)
        c.drawCircle(r * 0.32f, -r * 0.20f, r * 0.28f, fillPaint)
        c.drawCircle(0f, -r * 0.38f, r * 0.38f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.64f, r * 0.06f, r * 0.64f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        val blink = (t * 5f).toInt() % 2 == 0
        fillPaint.color = if (blink) Color.argb(alpha, 16, 185, 129) else Color.argb(alpha, 250, 204, 21)
        c.drawCircle(-r * 0.38f, r * 0.38f, r * 0.10f, fillPaint)
        c.drawCircle(-r * 0.10f, r * 0.38f, r * 0.10f, fillPaint)
    }

    private fun drawDroneTech(c: Canvas, r: Float, t: Float, alpha: Int) {
        val prop = r * (0.20f + 0.22f * abs(cos(t * 24f)))
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.08f
        c.drawLine(-r * 0.66f, -r * 0.24f, r * 0.66f, -r * 0.24f, strokePaint)
        c.drawLine(-r * 0.66f - prop, -r * 0.42f, -r * 0.66f + prop, -r * 0.42f, strokePaint)
        c.drawLine(r * 0.66f - prop, -r * 0.42f, r * 0.66f + prop, -r * 0.42f, strokePaint)
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        rectF.set(-r * 0.34f, -r * 0.30f, r * 0.34f, r * 0.12f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(0f, r * 0.28f, r * 0.20f, fillPaint)
    }

    private fun drawWifi5g(c: Canvas, r: Float, t: Float, alpha: Int) {
        val step = (t * 3f).toInt() % 3
        strokePaint.strokeWidth = r * 0.12f
        for (ring in 0..2) {
            strokePaint.color = if (ring <= step) Color.argb(alpha, 6, 182, 212) else Color.argb((alpha * 0.35f).toInt(), 148, 163, 184)
            val rad = r * (0.34f + ring * 0.24f)
            rectF.set(-rad, -rad + r * 0.25f, rad, rad + r * 0.25f)
            c.drawArc(rectF, 220f, 100f, false, strokePaint)
        }
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.42f, r * 0.14f, fillPaint)
    }

    private fun drawWaterDrop(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.94f + 0.08f * sin(t * 4f)
        path.reset()
        path.moveTo(0f, -r * 0.80f * pulse)
        path.quadTo(r * 0.70f, r * 0.10f, 0f, r * 0.64f)
        path.quadTo(-r * 0.70f, r * 0.10f, 0f, -r * 0.80f * pulse)
        path.close()
        fillPaint.color = Color.argb(alpha, 14, 165, 233)
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 186, 230, 253)
        c.drawCircle(-r * 0.16f, r * 0.08f, r * 0.14f, fillPaint)
        strokePaint.color = Color.argb((alpha * 0.6f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = r * 0.06f
        rectF.set(-r * 0.76f, r * 0.56f, r * 0.76f, r * 0.80f)
        c.drawOval(rectF, strokePaint)
    }

    private fun drawFloodSubmerge(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Half-submerged house + rising water waves
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.56f, r * 0.06f)
        path.lineTo(0f, -r * 0.68f)
        path.lineTo(r * 0.56f, r * 0.06f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.42f, r * 0.06f, r * 0.42f, r * 0.44f, fillPaint)
        val waveOff = sin(t * 4.5f) * r * 0.08f
        fillPaint.color = Color.argb(alpha, 14, 165, 233)
        rectF.set(-r * 0.86f, r * 0.24f + waveOff, r * 0.86f, r * 0.78f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
    }

    private fun drawDamWaterfall(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 71, 85, 105)
        c.drawRect(-r * 0.82f, -r * 0.38f, -r * 0.36f, r * 0.62f, fillPaint)
        c.drawRect(r * 0.36f, -r * 0.38f, r * 0.82f, r * 0.62f, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        val flow = ((t * 1.4f) % 1f) * r * 0.18f
        c.drawRect(-r * 0.36f, -r * 0.32f, r * 0.36f, r * 0.56f, fillPaint)
        fillPaint.color = Color.argb(alpha, 224, 242, 254)
        c.drawCircle(-r * 0.14f, r * 0.34f + flow, r * 0.16f, fillPaint)
        c.drawCircle(r * 0.16f, r * 0.28f + flow, r * 0.18f, fillPaint)
    }

    private fun drawSkyClouds(c: Canvas, r: Float, t: Float, alpha: Int) {
        val drift = sin(t * 2f) * r * 0.08f
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(r * 0.34f, -r * 0.30f, r * 0.30f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(-r * 0.28f + drift, r * 0.10f, r * 0.36f, fillPaint)
        c.drawCircle(r * 0.12f + drift, -r * 0.02f, r * 0.40f, fillPaint)
        c.drawCircle(r * 0.44f + drift, r * 0.16f, r * 0.28f, fillPaint)
    }

    private fun drawMoonStars(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(-r * 0.14f, 0f, r * 0.54f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(r * 0.14f, -r * 0.12f, r * 0.46f, fillPaint)
        val twinkle = 0.6f + 0.4f * abs(sin(t * 5f))
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawCircle(r * 0.50f, -r * 0.44f, r * 0.12f * twinkle, fillPaint)
        c.drawCircle(r * 0.62f, r * 0.12f, r * 0.09f * twinkle, fillPaint)
        c.drawCircle(-r * 0.58f, -r * 0.52f, r * 0.10f * twinkle, fillPaint)
    }

    private fun drawRainbowSky(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bands = intArrayOf(
            Color.rgb(239, 68, 68),
            Color.rgb(245, 158, 11),
            Color.rgb(16, 185, 129),
            Color.rgb(56, 189, 248)
        )
        strokePaint.strokeWidth = r * 0.13f
        val pulse = 0.96f + 0.04f * sin(t * 3f)
        bands.forEachIndexed { idx, col ->
            strokePaint.color = Color.argb(alpha, Color.red(col), Color.green(col), Color.blue(col))
            val rad = (r * 0.78f - idx * r * 0.14f) * pulse
            rectF.set(-rad, -rad + r * 0.26f, rad, rad + r * 0.26f)
            c.drawArc(rectF, 180f, 180f, false, strokePaint)
        }
    }

    private fun drawRocketSpace(c: Canvas, r: Float, t: Float, alpha: Int) {
        val thrust = 0.8f + 0.25f * abs(sin(t * 14f))
        c.save()
        c.rotate(35f)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(0f, r * 0.66f, r * 0.22f * thrust, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.24f, -r * 0.42f, r * 0.24f, r * 0.48f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(-r * 0.24f, -r * 0.34f)
        path.lineTo(0f, -r * 0.84f)
        path.lineTo(r * 0.24f, -r * 0.34f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, -r * 0.08f, r * 0.12f, fillPaint)
        c.restore()
    }

    private fun drawWomanPerson(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 3.5f) * r * 0.03f
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawCircle(0f, -r * 0.40f + bob, r * 0.34f, fillPaint)
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.36f + bob, r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(-r * 0.56f, r * 0.72f)
        path.quadTo(-r * 0.46f, -r * 0.04f, 0f, -r * 0.04f)
        path.quadTo(r * 0.46f, -r * 0.04f, r * 0.56f, r * 0.72f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawFamilyGroup(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 3f) * r * 0.03f
        // Adult left
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        c.drawCircle(-r * 0.38f, -r * 0.34f + bob, r * 0.20f, fillPaint)
        rectF.set(-r * 0.62f, -r * 0.08f, -r * 0.14f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        // Adult right
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.38f, -r * 0.32f + bob, r * 0.20f, fillPaint)
        rectF.set(r * 0.14f, -r * 0.06f, r * 0.62f, r * 0.68f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        // Child center
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.04f + bob, r * 0.16f, fillPaint)
        rectF.set(-r * 0.18f, r * 0.24f, r * 0.18f, r * 0.70f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
    }

    private fun drawWorkerHelmet(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 4f) * r * 0.04f
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.26f + bob, r * 0.28f, fillPaint)
        // Bright yellow safety helmet
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        rectF.set(-r * 0.38f, -r * 0.66f + bob, r * 0.38f, -r * 0.14f + bob)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        c.drawRect(-r * 0.44f, -r * 0.42f + bob, r * 0.44f, -r * 0.32f + bob, fillPaint)
        // Safety vest
        fillPaint.color = Color.argb(alpha, 249, 115, 22)
        rectF.set(-r * 0.50f, r * 0.08f, r * 0.50f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
    }

    private fun drawDoctorNurse(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.36f, r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.54f, -r * 0.04f, r * 0.54f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.18f, r * 0.18f, fillPaint)
        // Medical badge pulse
        val pulse = 0.9f + 0.12f * abs(sin(t * 5f))
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawRect(-r * 0.08f * pulse, r * 0.14f, r * 0.08f * pulse, r * 0.54f, fillPaint)
        c.drawRect(-r * 0.20f * pulse, r * 0.26f, r * 0.20f * pulse, r * 0.42f, fillPaint)
    }

    private fun drawStudentYouth(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 4f) * r * 0.04f
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.24f + bob, r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        path.reset()
        path.moveTo(0f, -r * 0.76f + bob)
        path.lineTo(r * 0.58f, -r * 0.52f + bob)
        path.lineTo(0f, -r * 0.30f + bob)
        path.lineTo(-r * 0.58f, -r * 0.52f + bob)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 6, 182, 212)
        rectF.set(-r * 0.48f, r * 0.08f, r * 0.48f, r * 0.70f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
    }

    private fun drawMedicinePill(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        c.rotate(-35f + sin(t * 3f) * 8f)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.72f, -r * 0.28f, r * 0.10f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.28f, r * 0.28f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.06f, -r * 0.28f, r * 0.72f, r * 0.28f)
        c.drawRoundRect(rectF, r * 0.28f, r * 0.28f, fillPaint)
        c.restore()
    }

    private fun drawFoodPlate(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.74f, -r * 0.04f, r * 0.74f, r * 0.74f)
        c.drawArc(rectF, 0f, 180f, true, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.58f, -r * 0.34f, r * 0.58f, r * 0.34f)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        // Rising steam
        strokePaint.color = Color.argb((alpha * 0.8f).toInt(), 203, 213, 225)
        strokePaint.strokeWidth = r * 0.08f
        val sway = sin(t * 5f) * r * 0.08f
        c.drawLine(-r * 0.22f, -r * 0.44f, -r * 0.22f + sway, -r * 0.74f, strokePaint)
        c.drawLine(r * 0.18f, -r * 0.44f, r * 0.18f - sway, -r * 0.74f, strokePaint)
    }

    private fun drawCameraMedia(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        rectF.set(-r * 0.76f, -r * 0.42f, r * 0.76f, r * 0.56f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        c.drawRect(-r * 0.28f, -r * 0.62f, r * 0.28f, -r * 0.40f, fillPaint)
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, r * 0.08f, r * (0.30f + 0.04f * abs(sin(t * 5f))), fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.52f, -r * 0.22f, r * 0.09f, fillPaint)
    }

    private fun drawMusicAudio(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bars = intArrayOf(-2, -1, 0, 1, 2)
        bars.forEachIndexed { idx, b ->
            val bh = r * (0.32f + 0.38f * abs(sin(t * 7f + idx * 0.9f)))
            fillPaint.color = if (idx % 2 == 0) Color.argb(alpha, 6, 182, 212) else Color.argb(alpha, 236, 72, 153)
            val x = b * r * 0.30f
            rectF.set(x - r * 0.09f, -bh, x + r * 0.09f, bh)
            c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
        }
    }
}
