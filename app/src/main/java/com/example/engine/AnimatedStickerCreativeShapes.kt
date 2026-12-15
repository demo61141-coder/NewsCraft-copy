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
 * 28 crisp animated Canvas shapes for Arrows, Doodles, Censored, Reactions, Symbols,
 * Countdown, Celebration, Glitch, Light, Weird Sound, Comic, Cartoon, Ghost, Nursing, Energy,
 * Huzur, Thief/Terror, Presenter, Army/Navy/Drone Strike, Charity, Announce, Occupation,
 * Calendar Day/Year, Time Machine, and Machine Learning.
 */
object AnimatedStickerCreativeShapes {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val textPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }
    private val path = Path()
    private val rectF = RectF()

    fun drawCreative(c: Canvas, kind: AnimatedStickerKind, r: Float, t: Float, alpha: Int) {
        when (kind) {
            AnimatedStickerKind.ARROW_POINTER -> drawArrowPointer(c, r, t, alpha)
            AnimatedStickerKind.DOODLE_SCRIBBLE -> drawDoodleScribble(c, r, t, alpha)
            AnimatedStickerKind.CENSORED_BAR -> drawCensoredBar(c, r, t, alpha)
            AnimatedStickerKind.REACTION_EMOJI -> drawReactionEmoji(c, r, t, alpha)
            AnimatedStickerKind.SYMBOL_BADGE -> drawSymbolBadge(c, r, t, alpha)
            AnimatedStickerKind.COUNTDOWN_TIMER -> drawCountdownTimer(c, r, t, alpha)
            AnimatedStickerKind.CELEBRATION_CONFETTI -> drawCelebrationConfetti(c, r, t, alpha)
            AnimatedStickerKind.GLITCH_VFX -> drawGlitchVfx(c, r, t, alpha)
            AnimatedStickerKind.LIGHT_FLARE -> drawLightFlare(c, r, t, alpha)
            AnimatedStickerKind.WEIRD_SOUND_SFX -> drawWeirdSoundSfx(c, r, t, alpha)
            AnimatedStickerKind.COMIC_POP_TEXT -> drawComicPopText(c, r, t, alpha)
            AnimatedStickerKind.GHOST_SPOOKY -> drawGhostSpooky(c, r, t, alpha)
            AnimatedStickerKind.CARTOON_HERO -> drawCartoonHero(c, r, t, alpha)
            AnimatedStickerKind.NURSING_CAP -> drawNursingCap(c, r, t, alpha)
            AnimatedStickerKind.ENERGY_BATTERY -> drawEnergyBattery(c, r, t, alpha)
            AnimatedStickerKind.HUZUR_SCHOLAR -> drawHuzurScholar(c, r, t, alpha)
            AnimatedStickerKind.THIEF_MASKED -> drawThiefMasked(c, r, t, alpha)
            AnimatedStickerKind.TERROR_DANGER -> drawTerrorDanger(c, r, t, alpha)
            AnimatedStickerKind.NEWS_PRESENTER -> drawNewsPresenter(c, r, t, alpha)
            AnimatedStickerKind.ARMY_TANK -> drawArmyTank(c, r, t, alpha)
            AnimatedStickerKind.NAVY_WARSHIP -> drawNavyWarship(c, r, t, alpha)
            AnimatedStickerKind.DRONE_STRIKE -> drawDroneStrike(c, r, t, alpha)
            AnimatedStickerKind.CHARITY_DONATE -> drawCharityDonate(c, r, t, alpha)
            AnimatedStickerKind.ANNOUNCEMENT_HORN -> drawAnnouncementHorn(c, r, t, alpha)
            AnimatedStickerKind.OCCUPATION_FLAG -> drawOccupationFlag(c, r, t, alpha)
            AnimatedStickerKind.CALENDAR_YEAR -> drawCalendarYear(c, r, t, alpha)
            AnimatedStickerKind.TIME_MACHINE -> drawTimeMachine(c, r, t, alpha)
            AnimatedStickerKind.ML_NEURAL_NET -> drawMlNeuralNet(c, r, t, alpha)
            else -> AnimatedStickerDocShapes.drawDoc(c, kind, r, t, alpha)
        }
    }

    private fun drawArrowPointer(c: Canvas, r: Float, t: Float, alpha: Int) {
        val slide = sin(t * 5f) * r * 0.14f
        c.save()
        c.translate(slide, 0f)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        path.reset()
        path.moveTo(-r * 0.78f, -r * 0.22f)
        path.lineTo(r * 0.14f, -r * 0.22f)
        path.lineTo(r * 0.14f, -r * 0.56f)
        path.lineTo(r * 0.84f, 0f)
        path.lineTo(r * 0.14f, r * 0.56f)
        path.lineTo(r * 0.14f, r * 0.22f)
        path.lineTo(-r * 0.78f, r * 0.22f)
        path.close()
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.06f
        c.drawPath(path, strokePaint)
        c.restore()
    }

    private fun drawDoodleScribble(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.12f
        val wig = sin(t * 6f) * r * 0.08f
        path.reset()
        path.moveTo(-r * 0.78f, r * 0.22f)
        path.quadTo(-r * 0.40f, -r * 0.58f + wig, 0f, r * 0.12f)
        path.quadTo(r * 0.40f, r * 0.56f - wig, r * 0.78f, -r * 0.28f)
        c.drawPath(path, strokePaint)
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.08f
        rectF.set(-r * 0.62f, -r * 0.54f, r * 0.62f, r * 0.54f)
        c.drawOval(rectF, strokePaint)
    }

    private fun drawCensoredBar(c: Canvas, r: Float, t: Float, alpha: Int) {
        c.save()
        c.rotate(-8f + sin(t * 8f) * 2f)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.92f, -r * 0.34f, r * 0.92f, r * 0.34f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.07f
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, strokePaint)
        textPaint.color = Color.argb(alpha, 239, 68, 68)
        textPaint.textSize = r * 0.36f
        c.drawText("CENSORED", 0f, r * 0.13f, textPaint)
        c.restore()
    }

    private fun drawReactionEmoji(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bounce = 0.94f + 0.08f * abs(sin(t * 5f))
        c.save()
        c.scale(bounce, bounce)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, 0f, r * 0.76f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.26f, -r * 0.18f, r * 0.11f, fillPaint)
        c.drawCircle(r * 0.26f, -r * 0.18f, r * 0.11f, fillPaint)
        // Shocked/wow mouth
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.18f, r * 0.08f, r * 0.18f, r * 0.44f)
        c.drawOval(rectF, fillPaint)
        c.restore()
    }

    private fun drawSymbolBadge(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.92f + 0.10f * sin(t * 5f)
        c.save()
        c.scale(pulse, pulse)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        c.drawCircle(0f, 0f, r * 0.76f, fillPaint)
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.15f
        c.drawLine(-r * 0.36f, 0f, -r * 0.08f, r * 0.30f, strokePaint)
        c.drawLine(-r * 0.08f, r * 0.30f, r * 0.42f, -r * 0.28f, strokePaint)
        c.restore()
    }

    private fun drawCountdownTimer(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        strokePaint.strokeWidth = r * 0.12f
        c.drawCircle(0f, 0f, r * 0.78f, strokePaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, 0f, r * 0.68f, fillPaint)
        val sweep = ((t * 1.4f) % 1f) * 360f
        strokePaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.78f, -r * 0.78f, r * 0.78f, r * 0.78f)
        c.drawArc(rectF, -90f, sweep, false, strokePaint)
        val num = 3 - ((t.toInt()) % 3)
        textPaint.color = Color.argb(alpha, 250, 204, 21)
        textPaint.textSize = r * 0.85f
        c.drawText("$num", 0f, r * 0.30f, textPaint)
    }

    private fun drawCelebrationConfetti(c: Canvas, r: Float, t: Float, alpha: Int) {
        val colors = intArrayOf(
            Color.argb(alpha, 250, 204, 21),
            Color.argb(alpha, 236, 72, 153),
            Color.argb(alpha, 6, 182, 212),
            Color.argb(alpha, 16, 185, 129)
        )
        for (i in 0..7) {
            val ang = i * PI / 4.0 + t * 1.4f
            val dist = r * (0.42f + 0.34f * abs(sin(t * 3f + i)))
            fillPaint.color = colors[i % colors.size]
            c.drawCircle((cos(ang) * dist).toFloat(), (sin(ang) * dist).toFloat(), r * 0.13f, fillPaint)
        }
        // Party cone
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        path.reset()
        path.moveTo(-r * 0.42f, r * 0.64f)
        path.lineTo(-r * 0.04f, -r * 0.16f)
        path.lineTo(r * 0.32f, r * 0.24f)
        path.close()
        c.drawPath(path, fillPaint)
    }

    private fun drawGlitchVfx(c: Canvas, r: Float, t: Float, alpha: Int) {
        val jit = sin(t * 34f) * r * 0.14f
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 0, 242, 234)
        c.drawRect(-r * 0.74f + jit, -r * 0.48f, r * 0.64f + jit, -r * 0.18f, fillPaint)
        fillPaint.color = Color.argb((alpha * 0.85f).toInt(), 255, 0, 80)
        c.drawRect(-r * 0.64f - jit, -r * 0.08f, r * 0.78f - jit, r * 0.22f, fillPaint)
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        c.drawRect(-r * 0.56f, r * 0.30f, r * 0.58f, r * 0.52f, fillPaint)
    }

    private fun drawLightFlare(c: Canvas, r: Float, t: Float, alpha: Int) {
        val glow = 0.85f + 0.18f * abs(sin(t * 5f))
        fillPaint.color = Color.argb((alpha * 0.32f).toInt(), 250, 204, 21)
        c.drawCircle(0f, -r * 0.12f, r * 0.88f * glow, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, -r * 0.16f, r * 0.48f, fillPaint)
        fillPaint.color = Color.argb(alpha, 148, 163, 184)
        rectF.set(-r * 0.22f, r * 0.28f, r * 0.22f, r * 0.64f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
    }

    private fun drawWeirdSoundSfx(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Speaker cone + jagged weird shockwave ripples
        fillPaint.color = Color.argb(alpha, 124, 58, 237)
        path.reset()
        path.moveTo(-r * 0.72f, -r * 0.20f)
        path.lineTo(-r * 0.34f, -r * 0.20f)
        path.lineTo(r * 0.08f, -r * 0.56f)
        path.lineTo(r * 0.08f, r * 0.56f)
        path.lineTo(-r * 0.34f, r * 0.20f)
        path.lineTo(-r * 0.72f, r * 0.20f)
        path.close()
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.09f
        val pulse = 0.8f + 0.3f * abs(sin(t * 11f))
        rectF.set(r * 0.04f, -r * 0.44f * pulse, r * 0.52f, r * 0.44f * pulse)
        c.drawArc(rectF, -55f, 110f, false, strokePaint)
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        rectF.set(r * 0.16f, -r * 0.68f * pulse, r * 0.82f, r * 0.68f * pulse)
        c.drawArc(rectF, -55f, 110f, false, strokePaint)
    }

    private fun drawComicPopText(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pop = 0.92f + 0.10f * abs(sin(t * 7f))
        c.save()
        c.scale(pop, pop)
        path.reset()
        for (i in 0 until 12) {
            val a = i * PI / 6.0
            val rad = if (i % 2 == 0) r * 0.92f else r * 0.56f
            val px = (cos(a) * rad).toFloat()
            val py = (sin(a) * rad).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 225, 29, 72)
        strokePaint.strokeWidth = r * 0.07f
        c.drawPath(path, strokePaint)
        textPaint.color = Color.argb(alpha, 225, 29, 72)
        textPaint.textSize = r * 0.42f
        c.drawText("BOOM!", 0f, r * 0.15f, textPaint)
        c.restore()
    }

    private fun drawGhostSpooky(c: Canvas, r: Float, t: Float, alpha: Int) {
        val hover = sin(t * 4f) * r * 0.08f
        c.save()
        c.translate(0f, hover)
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        path.reset()
        rectF.set(-r * 0.56f, -r * 0.72f, r * 0.56f, r * 0.30f)
        path.arcTo(rectF, 180f, 180f, false)
        path.lineTo(r * 0.56f, r * 0.62f)
        path.lineTo(r * 0.28f, r * 0.40f)
        path.lineTo(0f, r * 0.64f)
        path.lineTo(-r * 0.28f, r * 0.40f)
        path.lineTo(-r * 0.56f, r * 0.62f)
        path.close()
        c.drawPath(path, fillPaint)
        // Spooky glowing cyan eyes
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.20f, -r * 0.16f, r * 0.12f, fillPaint)
        c.drawCircle(r * 0.20f, -r * 0.16f, r * 0.12f, fillPaint)
        c.drawCircle(0f, r * 0.10f, r * 0.10f, fillPaint)
        c.restore()
    }

    private fun drawCartoonHero(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bounce = abs(sin(t * 6f)) * r * 0.08f
        fillPaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawCircle(0f, -bounce, r * 0.68f, fillPaint)
        fillPaint.color = Color.argb(alpha, 255, 255, 255)
        c.drawCircle(-r * 0.24f, -r * 0.12f - bounce, r * 0.18f, fillPaint)
        c.drawCircle(r * 0.24f, -r * 0.12f - bounce, r * 0.18f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.20f, -r * 0.10f - bounce, r * 0.08f, fillPaint)
        c.drawCircle(r * 0.28f, -r * 0.10f - bounce, r * 0.08f, fillPaint)
        strokePaint.color = Color.argb(alpha, 255, 255, 255)
        strokePaint.strokeWidth = r * 0.09f
        rectF.set(-r * 0.30f, -bounce, r * 0.30f, r * 0.42f - bounce)
        c.drawArc(rectF, 15f, 150f, false, strokePaint)
    }

    private fun drawNursingCap(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        path.reset()
        path.moveTo(-r * 0.72f, r * 0.20f)
        path.lineTo(-r * 0.52f, -r * 0.44f)
        path.lineTo(0f, -r * 0.26f)
        path.lineTo(r * 0.52f, -r * 0.44f)
        path.lineTo(r * 0.72f, r * 0.20f)
        path.close()
        c.drawPath(path, fillPaint)
        val p = 0.9f + 0.12f * abs(sin(t * 5f))
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRect(-r * 0.08f * p, -r * 0.20f, r * 0.08f * p, r * 0.14f, fillPaint)
        c.drawRect(-r * 0.18f * p, -r * 0.10f, r * 0.18f * p, r * 0.04f, fillPaint)
    }

    private fun drawEnergyBattery(c: Canvas, r: Float, t: Float, alpha: Int) {
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.09f
        rectF.set(-r * 0.52f, -r * 0.62f, r * 0.52f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, strokePaint)
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        c.drawRect(-r * 0.20f, -r * 0.78f, r * 0.20f, -r * 0.62f, fillPaint)
        val bars = 1 + ((t * 3f).toInt() % 3)
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        for (i in 0 until bars) {
            val y = r * 0.52f - i * r * 0.36f
            c.drawRect(-r * 0.36f, y - r * 0.24f, r * 0.36f, y, fillPaint)
        }
    }

    private fun drawHuzurScholar(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 3f) * r * 0.03f
        // White Tupi cap
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.32f, -r * 0.74f + bob, r * 0.32f, -r * 0.28f + bob)
        c.drawArc(rectF, 180f, 180f, true, fillPaint)
        // Face & beard
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.30f + bob, r * 0.26f, fillPaint)
        fillPaint.color = Color.argb(alpha, 241, 245, 249)
        rectF.set(-r * 0.22f, -r * 0.26f + bob, r * 0.22f, r * 0.04f + bob)
        c.drawArc(rectF, 0f, 180f, true, fillPaint)
        // Panjabi robe
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.52f, r * 0.02f, r * 0.52f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
    }

    private fun drawThiefMasked(c: Canvas, r: Float, t: Float, alpha: Int) {
        val peek = sin(t * 6f) * r * 0.05f
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        c.drawCircle(peek, -r * 0.24f, r * 0.42f, fillPaint)
        // Eye mask slot
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        rectF.set(-r * 0.28f + peek, -r * 0.32f, r * 0.28f + peek, -r * 0.16f)
        c.drawRoundRect(rectF, r * 0.06f, r * 0.06f, fillPaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.12f + peek, -r * 0.24f, r * 0.05f, fillPaint)
        c.drawCircle(r * 0.12f + peek, -r * 0.24f, r * 0.05f, fillPaint)
        // Loot sack
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        c.drawCircle(0f, r * 0.42f, r * 0.34f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawCircle(r * 0.36f, -r * 0.44f, r * 0.12f, fillPaint)
    }

    private fun drawTerrorDanger(c: Canvas, r: Float, t: Float, alpha: Int) {
        val pulse = 0.9f + 0.14f * abs(sin(t * 9f))
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(-r * 0.06f, r * 0.16f, r * 0.52f, fillPaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.08f
        c.drawCircle(-r * 0.06f, r * 0.16f, r * 0.52f, strokePaint)
        // Fuse spark
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawLine(r * 0.18f, -r * 0.28f, r * 0.46f, -r * 0.56f, strokePaint)
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(r * 0.50f, -r * 0.58f, r * 0.18f * pulse, fillPaint)
    }

    private fun drawNewsPresenter(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Anchor silhouette + broadcast curved desk + LIVE tag
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        c.drawCircle(0f, -r * 0.42f, r * 0.24f, fillPaint)
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        rectF.set(-r * 0.44f, -r * 0.14f, r * 0.44f, r * 0.36f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
        // Studio desk
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        rectF.set(-r * 0.84f, r * 0.24f, r * 0.84f, r * 0.72f)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        c.drawRect(-r * 0.74f, r * 0.24f, r * 0.74f, r * 0.38f, fillPaint)
        if ((t * 4f).toInt() % 2 == 0) {
            fillPaint.color = Color.argb(alpha, 250, 204, 21)
            c.drawCircle(r * 0.62f, -r * 0.52f, r * 0.11f, fillPaint)
        }
    }

    private fun drawArmyTank(c: Canvas, r: Float, t: Float, alpha: Int) {
        val rumble = sin(t * 14f) * r * 0.02f
        fillPaint.color = Color.argb(alpha, 22, 101, 52)
        // Turret + cannon
        rectF.set(-r * 0.38f, -r * 0.34f + rumble, r * 0.32f, r * 0.04f + rumble)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        c.drawRect(r * 0.24f, -r * 0.22f + rumble, r * 0.86f, -r * 0.08f + rumble, fillPaint)
        // Hull & treads
        fillPaint.color = Color.argb(alpha, 21, 128, 61)
        rectF.set(-r * 0.72f, 0f, r * 0.68f, r * 0.38f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 30, 41, 59)
        rectF.set(-r * 0.78f, r * 0.34f, r * 0.74f, r * 0.66f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
    }

    private fun drawNavyWarship(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 3.5f) * r * 0.04f
        fillPaint.color = Color.argb(alpha, 100, 116, 139)
        c.drawRect(-r * 0.36f, -r * 0.42f + bob, r * 0.22f, 0f + bob, fillPaint)
        c.drawRect(-r * 0.14f, -r * 0.64f + bob, r * 0.06f, -r * 0.38f + bob, fillPaint)
        // Warship hull
        path.reset()
        path.moveTo(-r * 0.84f, r * 0.02f + bob)
        path.lineTo(r * 0.88f, -r * 0.08f + bob)
        path.lineTo(r * 0.64f, r * 0.44f + bob)
        path.lineTo(-r * 0.70f, r * 0.44f + bob)
        path.close()
        fillPaint.color = Color.argb(alpha, 51, 65, 85)
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(-r * 0.86f, r * 0.56f, r * 0.86f, r * 0.56f, strokePaint)
    }

    private fun drawDroneStrike(c: Canvas, r: Float, t: Float, alpha: Int) {
        // Drone silhouette at top + laser lock + blast below
        fillPaint.color = Color.argb(alpha, 226, 232, 240)
        path.reset()
        path.moveTo(0f, -r * 0.76f)
        path.lineTo(r * 0.56f, -r * 0.38f)
        path.lineTo(0f, -r * 0.48f)
        path.lineTo(-r * 0.56f, -r * 0.38f)
        path.close()
        c.drawPath(path, fillPaint)
        strokePaint.color = Color.argb(alpha, 239, 68, 68)
        strokePaint.strokeWidth = r * 0.07f
        c.drawLine(0f, -r * 0.42f, 0f, r * 0.28f, strokePaint)
        val blast = 0.8f + 0.25f * abs(sin(t * 10f))
        fillPaint.color = Color.argb(alpha, 239, 68, 68)
        c.drawCircle(0f, r * 0.42f, r * 0.34f * blast, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawCircle(0f, r * 0.42f, r * 0.16f * blast, fillPaint)
    }

    private fun drawCharityDonate(c: Canvas, r: Float, t: Float, alpha: Int) {
        val bob = sin(t * 4f) * r * 0.05f
        // Gift box / relief pack
        fillPaint.color = Color.argb(alpha, 16, 185, 129)
        rectF.set(-r * 0.48f, -r * 0.54f + bob, r * 0.48f, r * 0.22f + bob)
        c.drawRoundRect(rectF, r * 0.12f, r * 0.12f, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRect(-r * 0.10f, -r * 0.54f + bob, r * 0.10f, r * 0.22f + bob, fillPaint)
        // Helping hands base
        fillPaint.color = Color.argb(alpha, 253, 186, 116)
        rectF.set(-r * 0.72f, r * 0.32f, r * 0.72f, r * 0.62f)
        c.drawRoundRect(rectF, r * 0.16f, r * 0.16f, fillPaint)
    }

    private fun drawAnnouncementHorn(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 37, 99, 235)
        path.reset()
        path.moveTo(-r * 0.66f, -r * 0.14f)
        path.lineTo(r * 0.28f, -r * 0.58f)
        path.lineTo(r * 0.28f, r * 0.42f)
        path.lineTo(-r * 0.66f, r * 0.08f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 250, 204, 21)
        c.drawRect(-r * 0.42f, r * 0.08f, -r * 0.24f, r * 0.62f, fillPaint)
        val wave = 0.7f + 0.3f * abs(sin(t * 8f))
        strokePaint.color = Color.argb(alpha, 225, 29, 72)
        strokePaint.strokeWidth = r * 0.09f
        rectF.set(r * 0.24f, -r * 0.46f * wave, r * 0.76f, r * 0.32f * wave)
        c.drawArc(rectF, -50f, 100f, false, strokePaint)
    }

    private fun drawOccupationFlag(c: Canvas, r: Float, t: Float, alpha: Int) {
        val sway = sin(t * 5f) * r * 0.06f
        strokePaint.color = Color.argb(alpha, 226, 232, 240)
        strokePaint.strokeWidth = r * 0.10f
        c.drawLine(-r * 0.44f, -r * 0.72f, -r * 0.44f, r * 0.72f, strokePaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        path.reset()
        path.moveTo(-r * 0.40f, -r * 0.68f)
        path.lineTo(r * 0.64f, -r * 0.44f + sway)
        path.lineTo(-r * 0.40f, -r * 0.12f)
        path.close()
        c.drawPath(path, fillPaint)
        fillPaint.color = Color.argb(alpha, 245, 158, 11)
        rectF.set(-r * 0.78f, r * 0.48f, r * 0.78f, r * 0.74f)
        c.drawRoundRect(rectF, r * 0.08f, r * 0.08f, fillPaint)
    }

    private fun drawCalendarYear(c: Canvas, r: Float, t: Float, alpha: Int) {
        fillPaint.color = Color.argb(alpha, 248, 250, 252)
        rectF.set(-r * 0.70f, -r * 0.62f, r * 0.70f, r * 0.70f)
        c.drawRoundRect(rectF, r * 0.14f, r * 0.14f, fillPaint)
        fillPaint.color = Color.argb(alpha, 225, 29, 72)
        rectF.set(-r * 0.70f, -r * 0.62f, r * 0.70f, -r * 0.22f)
        c.drawRoundRect(rectF, r * 0.10f, r * 0.10f, fillPaint)
        textPaint.color = Color.argb(alpha, 15, 23, 42)
        textPaint.textSize = r * 0.56f
        val yr = if ((t / 2f).toInt() % 2 == 0) "365" else "24H"
        c.drawText(yr, 0f, r * 0.36f, textPaint)
    }

    private fun drawTimeMachine(c: Canvas, r: Float, t: Float, alpha: Int) {
        val rot = (t * 95f) % 360f
        strokePaint.color = Color.argb(alpha, 139, 92, 246)
        strokePaint.strokeWidth = r * 0.09f
        c.drawCircle(0f, 0f, r * 0.80f, strokePaint)
        strokePaint.color = Color.argb(alpha, 6, 182, 212)
        c.drawCircle(0f, 0f, r * 0.58f, strokePaint)
        fillPaint.color = Color.argb(alpha, 15, 23, 42)
        c.drawCircle(0f, 0f, r * 0.50f, fillPaint)
        // Spinning time hands
        c.save()
        c.rotate(rot)
        strokePaint.color = Color.argb(alpha, 250, 204, 21)
        strokePaint.strokeWidth = r * 0.09f
        c.drawLine(0f, 0f, 0f, -r * 0.40f, strokePaint)
        c.restore()
        c.save()
        c.rotate(-rot * 0.35f)
        strokePaint.color = Color.argb(alpha, 56, 189, 248)
        c.drawLine(0f, 0f, r * 0.28f, 0f, strokePaint)
        c.restore()
    }

    private fun drawMlNeuralNet(c: Canvas, r: Float, t: Float, alpha: Int) {
        val nodes = listOf(
            -r * 0.58f to -r * 0.40f,
            -r * 0.58f to r * 0.40f,
            0f to -r * 0.55f,
            0f to 0f,
            0f to r * 0.55f,
            r * 0.58f to 0f
        )
        strokePaint.color = Color.argb((alpha * 0.85f).toInt(), 6, 182, 212)
        strokePaint.strokeWidth = r * 0.06f
        for (i in 0..1) {
            for (j in 2..4) {
                c.drawLine(nodes[i].first, nodes[i].second, nodes[j].first, nodes[j].second, strokePaint)
            }
        }
        for (j in 2..4) {
            c.drawLine(nodes[j].first, nodes[j].second, nodes[5].first, nodes[5].second, strokePaint)
        }
        nodes.forEachIndexed { idx, (nx, ny) ->
            val active = (t * 4f).toInt() % nodes.size == idx
            fillPaint.color = if (active) Color.argb(alpha, 250, 204, 21) else Color.argb(alpha, 139, 92, 246)
            c.drawCircle(nx, ny, r * (if (active) 0.18f else 0.14f), fillPaint)
        }
    }
}
