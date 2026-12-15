package com.example.engine

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.MediaCodec
import android.media.MediaCodecInfo
import android.media.MediaExtractor
import android.media.MediaFormat
import android.media.MediaMuxer
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.media.SoundPool
import android.net.Uri
import android.os.Build
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AudioConfig
import com.example.model.AutoSfxKind
import com.example.model.NewsProject
import com.example.model.StickerCategory
import java.io.BufferedInputStream
import java.io.BufferedOutputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.nio.ByteOrder
import java.util.EnumMap
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.sin
import kotlin.math.tanh

data class BgmPreset(
    val id: String,
    val title: String,
    val subtitle: String
)

object BgmPresetCatalog {
    val presets = listOf(
        BgmPreset("urgent_pulse", "Breaking Pulse", "120 BPM urgent newsroom synth bed"),
        BgmPreset("studio_ambient", "Prime Desk Ambient", "Warm authoritative broadcast pad"),
        BgmPreset("morning_synth", "Morning Brief", "Bright clean editorial chord bed"),
        BgmPreset("islamic_nasheed_pad", "Islamic Serenity", "Warm harmonic modal pad & gentle chime"),
        BgmPreset("roast_trap_beat", "Roast Punch Beat", "Snappy 808 sub pulse & sharp hi-hat groove"),
        BgmPreset("comedy_quirky_bounce", "Comedy Bounce", "Playful pizzicato plucks for funny reels"),
        BgmPreset("viral_synth_drop", "Viral Motion Drop", "Energetic sidechained synth for explainers"),
        BgmPreset("doc_suspense_drone", "Doc Suspense Bed", "Deep investigative documentary tension drone"),
        BgmPreset("motivation_inspire", "Inspire Horizon", "Warm uplifting chord swell for motivation & stories"),
        BgmPreset("sports_stadium_drive", "Stadium Drive", "128 BPM punchy sports & highlight groove"),
        BgmPreset("business_corporate_pulse", "Market Pulse", "Crisp editorial marimba & economy groove"),
        BgmPreset("war_tactical_tension", "Tactical Conflict", "Sub-bass tension bed with subtle radar pings")
    )

    fun getTitle(id: String?): String =
        presets.firstOrNull { it.id == id }?.title ?: "None"
}

/**
 * Generates clean looping 44.1kHz 16-bit mono PCM news beds & broadcast transition SFX.
 */
object ProceduralBgmSynth {
    const val SAMPLE_RATE = 44100
    private const val LOOP_SECONDS = 4
    private const val TOTAL_SAMPLES = SAMPLE_RATE * LOOP_SECONDS

    fun generateLoopPcm(presetId: String): ShortArray {
        val out = ShortArray(TOTAL_SAMPLES)
        when (presetId) {
            "urgent_pulse" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val beatPhase = (t * 2.0) % 1.0
                    val pulseEnv = if (beatPhase < 0.18) 1.0 - (beatPhase / 0.18) else 0.15
                    val kick = sin(2.0 * PI * 72.0 * t) * (if (beatPhase < 0.12) (1.0 - beatPhase / 0.12) else 0.0) * 0.42
                    val pad = (
                        sin(2.0 * PI * 220.0 * t) * 0.22 +
                        sin(2.0 * PI * 261.63 * t) * 0.18 +
                        sin(2.0 * PI * 329.63 * t) * 0.16 +
                        sin(2.0 * PI * 440.0 * t) * 0.10 * pulseEnv
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((kick + pad) * 9500.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "morning_synth" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val bar = if (t < 2.0) 0 else 1
                    val f1 = if (bar == 0) 261.63 else 196.00
                    val f2 = if (bar == 0) 329.63 else 246.94
                    val f3 = if (bar == 0) 392.00 else 293.66
                    val f4 = if (bar == 0) 493.88 else 329.63
                    val shimmer = 0.7 + 0.3 * sin(2.0 * PI * 1.5 * t)
                    val sample = (
                        sin(2.0 * PI * f1 * t) * 0.26 +
                        sin(2.0 * PI * f2 * t) * 0.22 +
                        sin(2.0 * PI * f3 * t) * 0.20 +
                        sin(2.0 * PI * f4 * t) * 0.14 * shimmer
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = (sample * 8500.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "islamic_nasheed_pad" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val sway = 0.72 + 0.28 * sin(2.0 * PI * 0.35 * t)
                    val chimePhase = (t * 0.5) % 1.0
                    val chime = sin(2.0 * PI * 587.33 * t) * exp(-4.5 * chimePhase) * 0.16
                    val pad = (
                        sin(2.0 * PI * 196.00 * t) * 0.30 +
                        sin(2.0 * PI * 246.94 * t) * 0.22 +
                        sin(2.0 * PI * 293.66 * t) * 0.22 * sway +
                        sin(2.0 * PI * 392.00 * t) * 0.12
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((pad + chime) * 8600.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "roast_trap_beat" -> {
                var seed = 7331
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val beat = (t * 2.2) % 1.0
                    val sub = sin(2.0 * PI * (58.0 - 18.0 * beat) * t) * exp(-5.0 * beat) * 0.55
                    val hatBeat = (t * 8.8) % 1.0
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val noise = ((seed / 1073741824.0) - 1.0)
                    val hat = noise * exp(-18.0 * hatBeat) * 0.18
                    val brass = sin(2.0 * PI * 174.61 * t) * 0.18 + sin(2.0 * PI * 207.65 * t) * 0.14
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((sub + hat + brass) * 9800.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "comedy_quirky_bounce" -> {
                val notes = doubleArrayOf(392.00, 493.88, 523.25, 440.00, 392.00, 587.33, 523.25, 493.88)
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val stepF = t * 4.0
                    val idxNote = stepF.toInt() % notes.size
                    val phase = stepF % 1.0
                    val pluck = sin(2.0 * PI * notes[idxNote] * t) * exp(-6.2 * phase) * 0.52
                    val bass = sin(2.0 * PI * 130.81 * t) * 0.24
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((pluck + bass) * 9200.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "viral_synth_drop" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val sidechain = (t * 2.5) % 1.0
                    val duck = minOf(1.0, sidechain * 2.2)
                    val synth = (
                        sin(2.0 * PI * 146.83 * t) * 0.34 +
                        sin(2.0 * PI * 220.00 * t) * 0.25 +
                        sin(2.0 * PI * 329.63 * t) * 0.22 +
                        sin(2.0 * PI * 440.00 * t) * 0.14
                    ) * duck
                    val kick = sin(2.0 * PI * 64.0 * t) * exp(-8.0 * sidechain) * 0.36
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((synth + kick) * 9400.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "doc_suspense_drone" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val pulse = 0.62 + 0.38 * sin(2.0 * PI * 0.75 * t)
                    val tickPhase = (t * 2.0) % 1.0
                    val tick = sin(2.0 * PI * 980.0 * t) * exp(-22.0 * tickPhase) * 0.12
                    val drone = (
                        sin(2.0 * PI * 98.00 * t) * 0.40 +
                        sin(2.0 * PI * 146.83 * t) * 0.24 * pulse +
                        sin(2.0 * PI * 155.56 * t) * 0.15 * pulse
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((drone + tick) * 9000.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "motivation_inspire" -> {
                val roots = doubleArrayOf(261.63, 196.00, 220.00, 174.61)
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val chordIdx = t.toInt().coerceIn(0, 3)
                    val root = roots[chordIdx]
                    val swell = 0.72 + 0.28 * sin(2.0 * PI * 0.5 * t)
                    val bellPhase = (t * 2.0) % 1.0
                    val bell = sin(2.0 * PI * root * 2.0 * t) * exp(-4.8 * bellPhase) * 0.22
                    val pad = (
                        sin(2.0 * PI * root * t) * 0.30 +
                        sin(2.0 * PI * root * 1.25 * t) * 0.22 +
                        sin(2.0 * PI * root * 1.5 * t) * 0.20 * swell
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((pad + bell) * 8900.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "sports_stadium_drive" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val beat = (t * 2.133) % 1.0
                    val kick = sin(2.0 * PI * (80.0 - 25.0 * beat) * t) * exp(-7.0 * beat) * 0.48
                    val synth = (
                        sin(2.0 * PI * 196.00 * t) * 0.28 +
                        sin(2.0 * PI * 293.66 * t) * 0.22 +
                        sin(2.0 * PI * 392.00 * t) * 0.16 * (if (beat < 0.25) 1.0 else 0.4)
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((kick + synth) * 9500.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "business_corporate_pulse" -> {
                val arp = doubleArrayOf(261.63, 329.63, 392.00, 523.25)
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val step = t * 4.0
                    val note = arp[step.toInt() % arp.size]
                    val env = exp(-6.5 * (step % 1.0))
                    val pluck = sin(2.0 * PI * note * t) * env * 0.34
                    val bass = sin(2.0 * PI * 130.81 * t) * 0.26 + sin(2.0 * PI * 196.00 * t) * 0.16
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((pluck + bass) * 8800.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            "war_tactical_tension" -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val pingPhase = (t * 0.5) % 1.0
                    val ping = sin(2.0 * PI * 1120.0 * t) * exp(-10.0 * pingPhase) * 0.18
                    val sub = sin(2.0 * PI * 65.41 * t) * 0.42 + sin(2.0 * PI * 98.00 * t) * 0.24
                    val throb = 0.65 + 0.35 * sin(2.0 * PI * 1.2 * t)
                    val tension = sin(2.0 * PI * 155.56 * t) * 0.18 * throb
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = ((sub + tension + ping) * 9100.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            else -> {
                for (i in 0 until TOTAL_SAMPLES) {
                    val t = i.toDouble() / SAMPLE_RATE
                    val swell = 0.75 + 0.25 * sin(2.0 * PI * 0.5 * t)
                    val sample = (
                        sin(2.0 * PI * 146.83 * t) * 0.32 +
                        sin(2.0 * PI * 220.00 * t) * 0.24 +
                        sin(2.0 * PI * 293.66 * t) * 0.18 * swell +
                        sin(2.0 * PI * 349.23 * t) * 0.12
                    )
                    val fadeEdge = edgeEnvelope(i, TOTAL_SAMPLES)
                    out[i] = (sample * 8800.0 * fadeEdge).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
        }
        return out
    }

    /**
     * Generates a crisp 260ms broadcast news whoosh/chime transition SFX buffer.
     */
    fun generateTransitionSfxPcm(): ShortArray = generateSfxPcm(AutoSfxKind.WHOOSH_SWIPE)

    /**
     * Generates distinct zero-dependency 44.1kHz 16-bit mono PCM motion-graphics SFX buffers.
     */
    fun generateSfxPcm(kind: AutoSfxKind): ShortArray {
        return when (kind) {
            AutoSfxKind.NONE -> ShortArray(0)
            AutoSfxKind.AUTO, AutoSfxKind.POP_BUBBLE -> {
                val len = (SAMPLE_RATE * 0.13).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val freq = 260.0 + 480.0 * t
                    val env = sin(PI * t) * exp(-4.5 * t)
                    (sin(2.0 * PI * freq * sec) * env * 13500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.TECH_CHIME -> {
                val len = (SAMPLE_RATE * 0.24).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val env = minOf(1.0, t * 14.0) * exp(-4.2 * t)
                    val s = sin(2.0 * PI * 880.0 * sec) * 0.55 + sin(2.0 * PI * 1318.51 * sec) * 0.45
                    (s * env * 10500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.ALERT_BUZZ -> {
                val len = (SAMPLE_RATE * 0.22).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val env = minOf(1.0, t * 16.0) * exp(-3.5 * t)
                    val s = sin(2.0 * PI * 310.0 * sec) * 0.55 + sin(2.0 * PI * 155.0 * sec) * 0.45
                    (s * env * 12500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.DATA_TICK -> {
                val len = (SAMPLE_RATE * 0.09).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val env = minOf(1.0, t * 20.0) * exp(-6.5 * t)
                    val s = sin(2.0 * PI * 1420.0 * sec) * 0.65 + sin(2.0 * PI * 2840.0 * sec) * 0.35
                    (s * env * 11500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.IMPACT_BOOM -> {
                val len = (SAMPLE_RATE * 0.34).toInt()
                var seed = 4099
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val white = ((seed / 1073741824.0) - 1.0)
                    val freq = 115.0 - 72.0 * t
                    val env = minOf(1.0, t * 24.0) * exp(-3.6 * t)
                    val hit = sin(2.0 * PI * freq * sec) * 0.78 + white * exp(-12.0 * t) * 0.28
                    (hit * env * 16000.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.WHOOSH_SWIPE -> {
                val len = (SAMPLE_RATE * 0.26).toInt()
                val out = ShortArray(len)
                var noiseSeed = 1337
                for (i in 0 until len) {
                    val t = i.toDouble() / len
                    noiseSeed = (noiseSeed * 1103515245 + 12345) and 0x7fffffff
                    val white = ((noiseSeed / 1073741824.0) - 1.0)
                    val env = sin(PI * t) * exp(-2.8 * t)
                    val tone = sin(2.0 * PI * (680.0 - 380.0 * t) * (i.toDouble() / SAMPLE_RATE)) * 0.35
                    val swoosh = white * 0.28 + tone
                    out[i] = (swoosh * env * 11000.0).toInt().coerceIn(-32767, 32767).toShort()
                }
                out
            }
            AutoSfxKind.LAUGH_BOING -> {
                val len = (SAMPLE_RATE * 0.26).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val wobble = sin(2.0 * PI * 11.0 * sec) * 95.0
                    val freq = 320.0 + 340.0 * t + wobble
                    val env = sin(PI * t) * exp(-2.5 * t)
                    (sin(2.0 * PI * freq * sec) * env * 13500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.RECORD_SCRATCH -> {
                val len = (SAMPLE_RATE * 0.22).toInt()
                var seed = 8891
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val grit = ((seed / 1073741824.0) - 1.0) * 0.35
                    val freq = 720.0 * (1.0 - 0.72 * t) + sin(2.0 * PI * 18.0 * sec) * 180.0
                    val env = minOf(1.0, t * 20.0) * (1.0 - t)
                    val s = tanh(sin(2.0 * PI * freq * sec) * 2.2) * 0.65 + grit
                    (s * env * 13000.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.ISLAMIC_CHIME -> {
                val len = (SAMPLE_RATE * 0.36).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val env = minOf(1.0, t * 18.0) * exp(-3.4 * t)
                    val s = sin(2.0 * PI * 523.25 * sec) * 0.45 +
                        sin(2.0 * PI * 659.25 * sec) * 0.35 +
                        sin(2.0 * PI * 783.99 * sec) * 0.30
                    (s * env * 11200.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.NEWS_STINGER -> {
                val len = (SAMPLE_RATE * 0.28).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val freq = if (t < 0.45) 587.33 else 880.0
                    val env = minOf(1.0, t * 18.0) * exp(-2.9 * t)
                    val s = sin(2.0 * PI * freq * sec) * 0.60 + sin(2.0 * PI * (freq * 1.5) * sec) * 0.35
                    (s * env * 12500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.VIRAL_RISER -> {
                val len = (SAMPLE_RATE * 0.30).toInt()
                var seed = 5150
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val air = ((seed / 1073741824.0) - 1.0) * 0.25
                    val freq = 220.0 + 980.0 * t * t
                    val env = sin(PI * t)
                    val s = sin(2.0 * PI * freq * sec) * 0.72 + air
                    (s * env * 13000.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.DRAMATIC_HIT -> {
                val len = (SAMPLE_RATE * 0.32).toInt()
                var seed = 9191
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val snap = ((seed / 1073741824.0) - 1.0) * exp(-15.0 * t) * 0.32
                    val low = sin(2.0 * PI * (92.0 - 52.0 * t) * sec) * 0.75
                    val metal = sin(2.0 * PI * 310.0 * sec) * exp(-5.0 * t) * 0.25
                    val env = minOf(1.0, t * 28.0) * exp(-3.4 * t)
                    ((low + metal + snap) * env * 15500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.PAPER_SLIDE -> {
                val len = (SAMPLE_RATE * 0.18).toInt()
                var seed = 3371
                var prevNoise = 0.0
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val raw = (seed / 1073741824.0) - 1.0
                    val hp = raw - prevNoise * 0.72
                    prevNoise = raw
                    val env = sin(PI * t) * exp(-1.6 * t)
                    (hp * env * 8200.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.STAMP_THUD -> {
                val len = (SAMPLE_RATE * 0.24).toInt()
                var seed = 4423
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val click = ((seed / 1073741824.0) - 1.0) * exp(-22.0 * t) * 0.48
                    val thud = sin(2.0 * PI * (96.0 - 58.0 * t) * sec) * 0.85
                    val body = sin(2.0 * PI * 190.0 * sec) * exp(-10.0 * t) * 0.30
                    val env = minOf(1.0, t * 45.0) * exp(-4.8 * t)
                    ((thud + body + click) * env * 15800.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.RADAR_PING -> {
                val len = (SAMPLE_RATE * 0.30).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val env = minOf(1.0, t * 55.0) * exp(-5.2 * t)
                    val s = sin(2.0 * PI * 987.77 * sec) * 0.76 +
                        sin(2.0 * PI * 1975.53 * sec) * 0.24 * exp(-3.0 * t)
                    (s * env * 11400.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.CLOCK_TICK -> {
                val len = (SAMPLE_RATE * 0.11).toInt()
                var seed = 8123
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    seed = (seed * 1103515245 + 12345) and 0x7fffffff
                    val impulse = ((seed / 1073741824.0) - 1.0) * exp(-34.0 * t) * 0.35
                    val tick = sin(2.0 * PI * 1850.0 * sec) * exp(-26.0 * t) * 0.65 +
                        sin(2.0 * PI * 3420.0 * sec) * exp(-32.0 * t) * 0.35
                    ((tick + impulse) * 12400.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.TENSION_PULSE -> {
                val len = (SAMPLE_RATE * 0.42).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val pulse1 = if (t < 0.42) {
                        val p = t / 0.42
                        sin(2.0 * PI * (72.0 - 18.0 * p) * sec) * minOf(1.0, p * 22.0) * exp(-5.5 * p)
                    } else 0.0
                    val pulse2 = if (t >= 0.38) {
                        val p = (t - 0.38) / 0.62
                        sin(2.0 * PI * (60.0 - 16.0 * p) * sec) * minOf(1.0, p * 20.0) * exp(-4.8 * p) * 0.85
                    } else 0.0
                    ((pulse1 + pulse2) * 14500.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
            AutoSfxKind.MONEY_COUNT -> {
                val len = (SAMPLE_RATE * 0.22).toInt()
                ShortArray(len) { i ->
                    val t = i.toDouble() / len
                    val sec = i.toDouble() / SAMPLE_RATE
                    val freq = if (t < 0.42) 1567.98 else 2093.0
                    val localT = if (t < 0.42) t / 0.42 else (t - 0.42) / 0.58
                    val env = minOf(1.0, localT * 38.0) * exp(-6.2 * localT)
                    val s = sin(2.0 * PI * freq * sec) * 0.72 + sin(2.0 * PI * freq * 2.0 * sec) * 0.22
                    (s * env * 11200.0).toInt().coerceIn(-32767, 32767).toShort()
                }
            }
        }
    }

    private fun edgeEnvelope(idx: Int, total: Int): Double {
        val ramp = 400
        return when {
            idx < ramp -> idx.toDouble() / ramp
            idx > total - ramp -> (total - idx).toDouble() / ramp
            else -> 1.0
        }
    }
}

class VoiceoverRecorder(private val context: Context) {
    private var recorder: MediaRecorder? = null
    private var currentFile: File? = null

    fun startRecording(): File? {
        stopRecording()
        val dir = File(context.filesDir, "voiceovers").apply { mkdirs() }
        val file = File(dir, "vo_${System.currentTimeMillis()}.m4a")
        return try {
            @Suppress("DEPRECATION")
            val r = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                MediaRecorder()
            }
            r.setAudioSource(MediaRecorder.AudioSource.MIC)
            r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            r.setAudioEncodingBitRate(128_000)
            r.setAudioSamplingRate(44_100)
            r.setOutputFile(file.absolutePath)
            r.prepare()
            r.start()
            recorder = r
            currentFile = file
            file
        } catch (_: Throwable) {
            runCatching { file.delete() }
            null
        }
    }

    fun stopRecording(): File? {
        val r = recorder ?: return null
        val file = currentFile
        recorder = null
        currentFile = null
        return try {
            r.stop()
            r.release()
            file
        } catch (_: Throwable) {
            runCatching { r.release() }
            null
        }
    }
}

class PreviewAudioController(private val context: Context) {
    private var voicePlayer: MediaPlayer? = null
    private var bgmPlayer: MediaPlayer? = null
    private var synthTrack: AudioTrack? = null
    private var loadedVoiceUri: String? = null
    private var loadedBgmUri: String? = null
    private var loadedPresetId: String? = null
    private var cachedVoiceDurMs: Int = 1
    private var cachedBgmDurMs: Int = 1
    private var lastSyncCheckWallMs: Long = 0L
    private var lastAppliedVoiceVol: Float = -1f
    private var lastAppliedBgmVol: Float = -1f

    private var soundPool: SoundPool? = null
    private val sfxLoadedIds = EnumMap<AutoSfxKind, Int>(AutoSfxKind::class.java)
    private val sfxInitStarted = AtomicBoolean(false)
    @Volatile
    private var sfxReady = false
    private var lastSfxPlayheadMs: Long = -1L

    private fun ensureSfxPoolLoaded() {
        if (!sfxInitStarted.compareAndSet(false, true)) return
        Thread {
            runCatching {
                val pool = SoundPool.Builder()
                    .setMaxStreams(4)
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .build()
                soundPool = pool
                val dir = File(context.cacheDir, "sfx_cache").apply { mkdirs() }
                val kinds = AutoSfxKind.entries.filter { it != AutoSfxKind.AUTO && it != AutoSfxKind.NONE }
                for (k in kinds) {
                    val wavFile = File(dir, "sfx_${k.name.lowercase()}.wav")
                    if (!wavFile.exists() || wavFile.length() < 100L) {
                        writeMonoWav(wavFile, ProceduralBgmSynth.generateSfxPcm(k))
                    }
                    val id = pool.load(wavFile.absolutePath, 1)
                    sfxLoadedIds[k] = id
                }
                sfxReady = true
            }
        }.start()
    }

    private fun writeMonoWav(file: File, pcm: ShortArray) {
        val dataBytes = pcm.size * 2
        DataOutputStream(BufferedOutputStream(FileOutputStream(file))).use { dos ->
            dos.writeBytes("RIFF")
            dos.writeInt(Integer.reverseBytes(36 + dataBytes))
            dos.writeBytes("WAVEfmt ")
            dos.writeInt(Integer.reverseBytes(16))
            dos.writeShort(java.lang.Short.reverseBytes(1.toShort()).toInt())
            dos.writeShort(java.lang.Short.reverseBytes(1.toShort()).toInt())
            dos.writeInt(Integer.reverseBytes(ProceduralBgmSynth.SAMPLE_RATE))
            dos.writeInt(Integer.reverseBytes(ProceduralBgmSynth.SAMPLE_RATE * 2))
            dos.writeShort(java.lang.Short.reverseBytes(2.toShort()).toInt())
            dos.writeShort(java.lang.Short.reverseBytes(16.toShort()).toInt())
            dos.writeBytes("data")
            dos.writeInt(Integer.reverseBytes(dataBytes))
            for (s in pcm) {
                dos.writeShort(java.lang.Short.reverseBytes(s).toInt())
            }
        }
    }

    fun syncAndPlay(project: NewsProject, positionMs: Long, forceSync: Boolean = false) {
        syncAndPlay(project.audio, positionMs, forceSync)
        if (!project.audio.sfxOnTransitions) {
            lastSfxPlayheadMs = positionMs
            return
        }
        ensureSfxPoolLoaded()
        if (!sfxReady) {
            lastSfxPlayheadMs = positionMs
            return
        }

        val prev = lastSfxPlayheadMs
        lastSfxPlayheadMs = positionMs
        if (forceSync) return

        // Handle start-from-zero beat or normal monotonic forward advance
        val windowStart = if (prev < 0L && positionMs <= 300L) 0L else if (prev >= 0L && positionMs > prev && (positionMs - prev) <= 450L) prev + 1L else return

        var playedContextual = false
        for (st in project.animatedStickers) {
            if (st.startMs in windowStart..positionMs) {
                val resolved = AudioMixEncoder.resolveEffectiveSfxKind(st)
                if (resolved != AutoSfxKind.NONE) {
                    playSfx(resolved, 0.58f)
                    playedContextual = true
                    break
                }
            }
        }
        if (!playedContextual && project.clips.size > 1) {
            var cursorMs = 0L
            for (i in 0 until project.clips.lastIndex) {
                val c = project.clips[i]
                cursorMs += (c.durationMs / c.speed.coerceAtLeast(0.25f)).toLong().coerceAtLeast(800L)
                if (cursorMs in windowStart..positionMs) {
                    playSfx(AutoSfxKind.WHOOSH_SWIPE, 0.42f)
                    break
                }
            }
        }
    }

    private fun playSfx(kind: AutoSfxKind, gain: Float) {
        val pool = soundPool ?: return
        val id = sfxLoadedIds[kind] ?: return
        pool.play(id, gain, gain, 1, 0, 1.0f)
    }

    fun syncAndPlay(config: AudioConfig, positionMs: Long, forceSync: Boolean = false) {
        val nowWall = System.currentTimeMillis()
        val shouldCheckPosition = forceSync || (nowWall - lastSyncCheckWallMs) >= 250L
        if (shouldCheckPosition) {
            lastSyncCheckWallMs = nowWall
        }

        val effectiveBgmVol = if (config.autoDucking && !config.voiceoverUri.isNullOrBlank()) {
            (config.bgmVolume * 0.35f).coerceIn(0f, 1f)
        } else {
            config.bgmVolume.coerceIn(0f, 1f)
        }

        if (!config.voiceoverUri.isNullOrBlank()) {
            val newlyCreated = loadedVoiceUri != config.voiceoverUri || voicePlayer == null
            if (newlyCreated) {
                releaseVoice()
                voicePlayer = createMediaPlayer(config.voiceoverUri)
                cachedVoiceDurMs = voicePlayer?.duration?.coerceAtLeast(1) ?: 1
                loadedVoiceUri = config.voiceoverUri
                lastAppliedVoiceVol = -1f
            }
            voicePlayer?.let { vp ->
                val v = config.voiceoverVolume.coerceIn(0f, 1f)
                if (kotlin.math.abs(v - lastAppliedVoiceVol) > 0.01f) {
                    vp.setVolume(v, v)
                    lastAppliedVoiceVol = v
                }
                if (newlyCreated || shouldCheckPosition) {
                    if (positionMs < cachedVoiceDurMs) {
                        if (abs(vp.currentPosition - positionMs) > 350) {
                            vp.seekTo(positionMs.toInt())
                        }
                        if (!vp.isPlaying) vp.start()
                    } else if (vp.isPlaying) {
                        vp.pause()
                    }
                }
            }
        } else {
            releaseVoice()
        }

        if (!config.bgmUri.isNullOrBlank()) {
            stopSynthTrack()
            val newlyCreated = loadedBgmUri != config.bgmUri || bgmPlayer == null
            if (newlyCreated) {
                releaseBgm()
                bgmPlayer = createMediaPlayer(config.bgmUri)?.apply { isLooping = true }
                cachedBgmDurMs = bgmPlayer?.duration?.coerceAtLeast(1) ?: 1
                loadedBgmUri = config.bgmUri
                lastAppliedBgmVol = -1f
            }
            bgmPlayer?.let { bp ->
                if (kotlin.math.abs(effectiveBgmVol - lastAppliedBgmVol) > 0.01f) {
                    bp.setVolume(effectiveBgmVol, effectiveBgmVol)
                    lastAppliedBgmVol = effectiveBgmVol
                }
                if (newlyCreated || shouldCheckPosition) {
                    val target = (positionMs % cachedBgmDurMs).toInt()
                    if (abs(bp.currentPosition - target) > 450) {
                        bp.seekTo(target)
                    }
                    if (!bp.isPlaying) bp.start()
                }
            }
        } else if (!config.bgmPresetId.isNullOrBlank()) {
            releaseBgm()
            if (loadedPresetId != config.bgmPresetId || synthTrack == null) {
                stopSynthTrack()
                startSynthTrack(config.bgmPresetId, effectiveBgmVol)
                loadedPresetId = config.bgmPresetId
                lastAppliedBgmVol = effectiveBgmVol
            } else {
                if (kotlin.math.abs(effectiveBgmVol - lastAppliedBgmVol) > 0.01f) {
                    synthTrack?.setVolume(effectiveBgmVol)
                    lastAppliedBgmVol = effectiveBgmVol
                }
                if (shouldCheckPosition && synthTrack?.playState != AudioTrack.PLAYSTATE_PLAYING) {
                    synthTrack?.play()
                }
            }
        } else {
            releaseBgm()
            stopSynthTrack()
        }
    }

    fun pause() {
        lastSyncCheckWallMs = 0L
        lastSfxPlayheadMs = -1L
        runCatching { if (voicePlayer?.isPlaying == true) voicePlayer?.pause() }
        runCatching { if (bgmPlayer?.isPlaying == true) bgmPlayer?.pause() }
        runCatching { if (synthTrack?.playState == AudioTrack.PLAYSTATE_PLAYING) synthTrack?.pause() }
    }

    fun release() {
        releaseVoice()
        releaseBgm()
        stopSynthTrack()
        runCatching { soundPool?.release() }
        soundPool = null
        sfxLoadedIds.clear()
        sfxReady = false
    }

    private fun createMediaPlayer(uriStr: String): MediaPlayer? {
        return runCatching {
            MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                setDataSource(context, Uri.parse(uriStr))
                prepare()
            }
        }.getOrNull()
    }

    private fun startSynthTrack(presetId: String, volume: Float) {
        runCatching {
            val pcm = ProceduralBgmSynth.generateLoopPcm(presetId)
            val byteLen = pcm.size * 2
            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(ProceduralBgmSynth.SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(byteLen)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()
            track.write(pcm, 0, pcm.size)
            track.setLoopPoints(0, pcm.size, -1)
            track.setVolume(volume)
            track.play()
            synthTrack = track
        }
    }

    private fun releaseVoice() {
        runCatching { voicePlayer?.release() }
        voicePlayer = null
        loadedVoiceUri = null
    }

    private fun releaseBgm() {
        runCatching { bgmPlayer?.release() }
        bgmPlayer = null
        loadedBgmUri = null
    }

    private fun stopSynthTrack() {
        runCatching { synthTrack?.stop(); synthTrack?.release() }
        synthTrack = null
        loadedPresetId = null
    }
}

object AudioMixEncoder {

    private const val TARGET_SAMPLE_RATE = 44100
    private const val TARGET_CHANNELS = 1
    private const val AAC_BITRATE = 128_000

    data class SfxEvent(
        val sampleIndex: Long,
        val kind: AutoSfxKind,
        val gain: Float
    )

    fun hasAnyAudio(project: NewsProject): Boolean {
        val cfg = project.audio
        return !cfg.voiceoverUri.isNullOrBlank() ||
            !cfg.bgmUri.isNullOrBlank() ||
            !cfg.bgmPresetId.isNullOrBlank() ||
            (cfg.sfxOnTransitions && (project.clips.size > 1 || project.animatedStickers.any { it.sfxKind != AutoSfxKind.NONE }))
    }

    fun computeTransitionSampleIndices(project: NewsProject): List<Long> {
        if (!project.audio.sfxOnTransitions || project.clips.size <= 1) return emptyList()
        val points = mutableListOf<Long>()
        var cursorMs = 0L
        for (i in 0 until project.clips.lastIndex) {
            val c = project.clips[i]
            val dur = (c.durationMs / c.speed.coerceAtLeast(0.25f)).toLong().coerceAtLeast(800L)
            cursorMs += dur
            points += (cursorMs * TARGET_SAMPLE_RATE) / 1000L
        }
        return points
    }

    private val solemnSfxGuardTerms = listOf(
        "শোক", "নিহত", "মৃত্যু", "শহীদ", "জানাজা", "মরদেহ", "লাশ", "প্রাণহানি",
        "মর্মান্তিক", "দুঃখজনক", "মানবিক", "শরণার্থী", "শ্রদ্ধা", "mourning",
        "killed", "death", "tragedy", "martyr", "memorial", "refugee"
    )

    fun isSolemnLabel(text: String): Boolean {
        if (text.isBlank()) return false
        val low = text.lowercase()
        return solemnSfxGuardTerms.any { low.contains(it) }
    }

    fun resolveEffectiveSfxKind(sticker: AnimatedStickerItem, isFirstBeat: Boolean = false): AutoSfxKind {
        if (sticker.sfxKind != AutoSfxKind.AUTO) return sticker.sfxKind
        if (isSolemnLabel("${sticker.label} ${sticker.calloutBadge}") ||
            sticker.kind == AnimatedStickerKind.CASUALTY_TRIBUTE ||
            sticker.kind == AnimatedStickerKind.MEMORIAL_STARS ||
            sticker.kind == AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE ||
            sticker.kind == AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES
        ) {
            return AutoSfxKind.NONE
        }
        if (sticker.isNegated || sticker.kind == AnimatedStickerKind.STAMP_REJECT_X ||
            sticker.kind == AnimatedStickerKind.STORY_SOURCE_STAMP_STACK ||
            sticker.kind == AnimatedStickerKind.STORY_SHUTTER_CLOSED_LOCK
        ) {
            return AutoSfxKind.STAMP_THUD
        }
        if (sticker.kind == AnimatedStickerKind.PROS_COMPARISON_ROW) {
            return AutoSfxKind.ALERT_BUZZ
        }
        if (isFirstBeat && (sticker.kind.category == StickerCategory.WAR_FIGHT ||
                sticker.kind.category == StickerCategory.MILITARY_BORDER ||
                sticker.kind.category == StickerCategory.FORCES_DEFENSE ||
                sticker.kind.category == StickerCategory.DEFENSE_AVIATION_2D)
        ) {
            return AutoSfxKind.TENSION_PULSE
        }
        return when (sticker.kind) {
            AnimatedStickerKind.STORY_BANK_MONEY_FLOW,
            AnimatedStickerKind.MONEY_COIN,
            AnimatedStickerKind.COIN_STACK_GROW,
            AnimatedStickerKind.FLAT_WALLET_COINS -> AutoSfxKind.MONEY_COUNT

            AnimatedStickerKind.STORY_MAP_MULTI_PIN,
            AnimatedStickerKind.STORY_GEO_WAR_BRIEFING,
            AnimatedStickerKind.MAP_PIN_ROUTE,
            AnimatedStickerKind.ADV_GEO_PIN_RADAR,
            AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
            AnimatedStickerKind.DEF_SONAR_PING_WAVE -> AutoSfxKind.RADAR_PING

            AnimatedStickerKind.STORY_TIMELINE_CLOCK_SPARK,
            AnimatedStickerKind.TIME_MACHINE,
            AnimatedStickerKind.HOURGLASS_SAND,
            AnimatedStickerKind.STOPWATCH_CHRONO,
            AnimatedStickerKind.SVG_TIMELINE_CLOCK -> AutoSfxKind.CLOCK_TICK

            AnimatedStickerKind.STORY_SUMMIT_DELEGATES,
            AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP,
            AnimatedStickerKind.DOCUMENT_GAZETTE,
            AnimatedStickerKind.LETTER_NEWSPAPER_SEAL -> AutoSfxKind.PAPER_SLIDE

            AnimatedStickerKind.STORY_ROAD_BARRICADE_BUS,
            AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE,
            AnimatedStickerKind.STORY_CRIME_CLASH_ALERT,
            AnimatedStickerKind.FIGHT_CLASH,
            AnimatedStickerKind.ACCIDENT_CRASH -> AutoSfxKind.TENSION_PULSE

            AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY,
            AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.STORY_COMIC_CLASH_BUBBLE -> AutoSfxKind.LAUGH_BOING

            AnimatedStickerKind.EXPLOSION,
            AnimatedStickerKind.MISSILE_ROCKET,
            AnimatedStickerKind.AMBUSH_RADAR,
            AnimatedStickerKind.ROCKET_SPACE,
            AnimatedStickerKind.EARTHQUAKE,
            AnimatedStickerKind.SPLIT_BORDER_FACEOFF,
            AnimatedStickerKind.NEWS_CLIPPING_3D,
            AnimatedStickerKind.MEGA_TEXT_SLAM,
            AnimatedStickerKind.SPOTLIGHT_TROPHY,
            AnimatedStickerKind.MEGAPHONE_BLAST_WAVES,
            AnimatedStickerKind.ROCKET_ORBIT_LOOP,
            AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM,
            AnimatedStickerKind.CINEMA_CLAPPER_SLATE,
            AnimatedStickerKind.GOLD_CROWN_VIP,
            AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY,
            AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC,
            AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS,
            AnimatedStickerKind.ELI5_BORDER_DOGFIGHT,
            AnimatedStickerKind.FLAT_ROCKET_LAUNCH_2D,
            AnimatedStickerKind.ADV_CAUSE_EFFECT_DOMINO -> AutoSfxKind.IMPACT_BOOM

            AnimatedStickerKind.GRID_MATRIX_COUNTER,
            AnimatedStickerKind.STEP_NUMBER_BADGE,
            AnimatedStickerKind.COUNTDOWN_TIMER,
            AnimatedStickerKind.CHART_UP,
            AnimatedStickerKind.PRICE_DROP_CHART,
            AnimatedStickerKind.PIE_STATS_CHART,
            AnimatedStickerKind.BROWSER_SEARCH_BAR,
            AnimatedStickerKind.INFO_STAMP_TABLE,
            AnimatedStickerKind.SECURITY_GAUGE_DOME,
            AnimatedStickerKind.NUMBER_STAT_POP,
            AnimatedStickerKind.BRAIN_GENIUS_GLOW,
            AnimatedStickerKind.LOADING_PROGRESS_BAR,
            AnimatedStickerKind.STOPWATCH_CHRONO,
            AnimatedStickerKind.COIN_STACK_GROW,
            AnimatedStickerKind.WAVE_EQUALIZER_3D,
            AnimatedStickerKind.DNA_HELIX_SCIENCE,
            AnimatedStickerKind.TIMELINE_MILESTONE_ARC,
            AnimatedStickerKind.WEATHER_RADAR_DOPPLER,
            AnimatedStickerKind.ELI5_CHECKLIST_QUESTION,
            AnimatedStickerKind.ELI5_CINEMA_VS_REALITY,
            AnimatedStickerKind.FLAT_SCALES_BALANCE,
            AnimatedStickerKind.FLAT_CALENDAR_PLANNER,
            AnimatedStickerKind.FLAT_WALLET_COINS,
            AnimatedStickerKind.FLAT_HOURGLASS_FLOW,
            AnimatedStickerKind.ADV_FUNNEL_CONVERSION,
            AnimatedStickerKind.ADV_FLOWCHART_DECISION,
            AnimatedStickerKind.ADV_KPI_SPEEDOMETER,
            AnimatedStickerKind.ADV_VENN_OVERLAP_2D,
            AnimatedStickerKind.ADV_BAR_RACE_COMPARE,
            AnimatedStickerKind.ADV_PIPELINE_STAGES,
            AnimatedStickerKind.ADV_PYRAMID_HIERARCHY,
            AnimatedStickerKind.ADV_TIMELINE_MILESTONES_4,
            AnimatedStickerKind.SVG_FINANCE_CHART,
            AnimatedStickerKind.SVG_TIMELINE_CLOCK,
            AnimatedStickerKind.SVG_PEOPLE_CROWD,
            AnimatedStickerKind.STAT_QUADRANT_2X2,
            AnimatedStickerKind.CALENDAR_DATE_SPAN -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.ORBIT_SATELLITE_BEAM,
            AnimatedStickerKind.SERVER_RACK_STREAM,
            AnimatedStickerKind.QR_SCAN_CARD,
            AnimatedStickerKind.FILE_TRANSFER_LINK,
            AnimatedStickerKind.VERIFY_APPROVAL_STAMP,
            AnimatedStickerKind.TECH_CHIP,
            AnimatedStickerKind.AI_ROBOT,
            AnimatedStickerKind.ML_NEURAL_NET,
            AnimatedStickerKind.MAGNIFY_INSPECT,
            AnimatedStickerKind.BORDER_COUNTRY_MAP,
            AnimatedStickerKind.NEON_RING_PULSE,
            AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW,
            AnimatedStickerKind.SOCIAL_SHARE_NETWORK,
            AnimatedStickerKind.BREAKING_TICKER_CUBE,
            AnimatedStickerKind.MAGIC_SPARKLE_STAR,
            AnimatedStickerKind.HOLO_GLOBE_WIRE,
            AnimatedStickerKind.CYBER_LOCK_VAULT,
            AnimatedStickerKind.CRYPTO_DIAMOND_GEM,
            AnimatedStickerKind.MEDAL_RIBBON_HONOR,
            AnimatedStickerKind.AUDIO_VINYL_SPIN,
            AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
            AnimatedStickerKind.DEF_CYBER_SHIELD_DOME,
            AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT,
            AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP,
            AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL,
            AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY,
            AnimatedStickerKind.FLAT_IDEA_BULB,
            AnimatedStickerKind.FLAT_BOOK_QUILL,
            AnimatedStickerKind.FLAT_COMPASS_ROUTE,
            AnimatedStickerKind.FLAT_FACTORY_GEAR,
            AnimatedStickerKind.FLAT_SOLAR_TURBINE,
            AnimatedStickerKind.FLAT_MICROSCOPE_CELL,
            AnimatedStickerKind.FLAT_SHIELD_PADLOCK,
            AnimatedStickerKind.FLAT_SATELLITE_DISH,
            AnimatedStickerKind.ADV_GEO_PIN_RADAR,
            AnimatedStickerKind.ADV_SUPPLY_CHAIN_NODES,
            AnimatedStickerKind.ADV_AI_CORE_SYNAPSE,
            AnimatedStickerKind.SVG_GLOBE_GEO,
            AnimatedStickerKind.SVG_PARLIAMENT_CIVIC,
            AnimatedStickerKind.SVG_MEDICAL_AID,
            AnimatedStickerKind.SVG_AI_BRAIN_NET,
            AnimatedStickerKind.SVG_FACTORY_POWER,
            AnimatedStickerKind.SVG_EDUCATION_BOOK,
            AnimatedStickerKind.SVG_CLIMATE_NATURE,
            AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE,
            AnimatedStickerKind.DIPLOMACY_MULTI_FLAG -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.BREAKING_SIREN,
            AnimatedStickerKind.FIGHT_CLASH,
            AnimatedStickerKind.ACCIDENT_CRASH,
            AnimatedStickerKind.KNIFE_DAGGER,
            AnimatedStickerKind.PUNCH_BRAWL,
            AnimatedStickerKind.URGENT_QUESTION_BANNER,
            AnimatedStickerKind.DRONE_BORDER_FLEET,
            AnimatedStickerKind.DEFENSE_SWEEP_RADAR,
            AnimatedStickerKind.ROAST_FIRE_MIC,
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            AnimatedStickerKind.CAP_LIE_DETECTOR,
            AnimatedStickerKind.BROKEN_HEART_DRAMA,
            AnimatedStickerKind.SUBSCRIBE_BELL_SWING,
            AnimatedStickerKind.MAGNET_VIRAL_PULL,
            AnimatedStickerKind.LIVE_STREAM_PULSE,
            AnimatedStickerKind.PODCAST_STUDIO_MIC,
            AnimatedStickerKind.DEF_SONAR_PING_WAVE,
            AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE,
            AnimatedStickerKind.ELI5_FENCE_SIGNPOST,
            AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION,
            AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED,
            AnimatedStickerKind.FLAT_MEGAPHONE_STAGE,
            AnimatedStickerKind.ADV_RISK_MATRIX_GRID,
            AnimatedStickerKind.ADV_ALERT_BROADCAST_HUB,
            AnimatedStickerKind.SVG_CRISIS_SHIELD,
            AnimatedStickerKind.SVG_NEWS_MIC_PRESS -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT,
            AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL,
            AnimatedStickerKind.DEF_HELI_RESCUE_HOVER,
            AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE,
            AnimatedStickerKind.FLAT_BRIDGE_TRAIN,
            AnimatedStickerKind.FLAT_GLOBE_TRADE_ARC,
            AnimatedStickerKind.ADV_PERSONA_QUOTE_SPLIT,
            AnimatedStickerKind.ADV_BEFORE_AFTER_SLIDER,
            AnimatedStickerKind.SVG_FIGHTER_AIRSPACE,
            AnimatedStickerKind.SVG_ATHLETE_SPORTS,
            AnimatedStickerKind.SVG_CARGO_TRANSIT,
            AnimatedStickerKind.SHIP_GEAR_SCHOLAR -> AutoSfxKind.WHOOSH_SWIPE

            AnimatedStickerKind.LAUGH_LOL_BURST,
            AnimatedStickerKind.MEME_SHOCK_EYES,
            AnimatedStickerKind.COMIC_POP_TEXT,
            AnimatedStickerKind.REACTION_EMOJI -> AutoSfxKind.LAUGH_BOING

            AnimatedStickerKind.ROAST_FIRE_MIC,
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            AnimatedStickerKind.CAP_LIE_DETECTOR,
            AnimatedStickerKind.ROAST_MIC_SPOTLIGHT,
            AnimatedStickerKind.SARCASM_EYEROLL -> AutoSfxKind.RECORD_SCRATCH

            AnimatedStickerKind.MOSQUE_ISLAMIC,
            AnimatedStickerKind.CRESCENT_RAMADAN,
            AnimatedStickerKind.HUZUR_SCHOLAR,
            AnimatedStickerKind.MORAL_CHARACTER_WALK,
            AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER,
            AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER,
            AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            AnimatedStickerKind.HADITH_BOOK_CARD,
            AnimatedStickerKind.MORAL_EXAM_CHECK_CARD,
            AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM,
            AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE,
            AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD,
            AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR -> AutoSfxKind.ISLAMIC_CHIME

            AnimatedStickerKind.BREAKING_SIREN,
            AnimatedStickerKind.NEWS_PRESENTER,
            AnimatedStickerKind.MICROPHONE,
            AnimatedStickerKind.ANNOUNCEMENT_HORN -> AutoSfxKind.NEWS_STINGER

            AnimatedStickerKind.VECTOR_MORPH_SHAPE,
            AnimatedStickerKind.PEN_MOTION_PATH,
            AnimatedStickerKind.MAGNET_VIRAL_PULL -> AutoSfxKind.VIRAL_RISER

            else -> AutoSfxKind.POP_BUBBLE
        }
    }

    fun computeContextualSfxEvents(project: NewsProject): List<SfxEvent> {
        if (!project.audio.sfxOnTransitions) return emptyList()
        val events = mutableListOf<SfxEvent>()

        val stickerSampleWindows = mutableListOf<Long>()
        project.animatedStickers.forEachIndexed { idx, st ->
            val kind = resolveEffectiveSfxKind(st, isFirstBeat = idx == 0)
            if (kind != AutoSfxKind.NONE) {
                val sampleIdx = (st.startMs.coerceAtLeast(0L) * TARGET_SAMPLE_RATE) / 1000L
                events.add(SfxEvent(sampleIdx, kind, 0.62f))
                stickerSampleWindows.add(sampleIdx)
            }
        }

        val cutOffsets = computeTransitionSampleIndices(project)
        val overlapSamples = (120L * TARGET_SAMPLE_RATE) / 1000L
        for (cutSample in cutOffsets) {
            val hasNearbySticker = stickerSampleWindows.any { kotlin.math.abs(it - cutSample) <= overlapSamples }
            events.add(
                SfxEvent(
                    sampleIndex = cutSample,
                    kind = AutoSfxKind.WHOOSH_SWIPE,
                    gain = if (hasNearbySticker) 0.28f else 0.50f
                )
            )
        }
        return events.sortedBy { it.sampleIndex }
    }

    fun exportMixedAudioMp4(
        context: Context,
        project: NewsProject,
        durationMs: Long,
        outputAudioMp4: File,
        workDir: File
    ): Boolean {
        val config = project.audio
        if (!hasAnyAudio(project) || durationMs <= 0L) return false

        val voPcmFile = File(workDir, "vo_mix.pcm")
        val bgmPcmFile = File(workDir, "bgm_mix.pcm")

        return try {
            val hasVo = !config.voiceoverUri.isNullOrBlank() &&
                decodeAudioUriToMono44kPcm(context, Uri.parse(config.voiceoverUri), voPcmFile, durationMs)

            val hasBgmFile = !config.bgmUri.isNullOrBlank() &&
                decodeAudioUriToMono44kPcm(context, Uri.parse(config.bgmUri), bgmPcmFile, durationMs)

            val synthBgm = if (!hasBgmFile && !config.bgmPresetId.isNullOrBlank()) {
                ProceduralBgmSynth.generateLoopPcm(config.bgmPresetId)
            } else {
                null
            }

            val sfxEvents = computeContextualSfxEvents(project)
            val sfxBuffers = EnumMap<AutoSfxKind, ShortArray>(AutoSfxKind::class.java)
            for (ev in sfxEvents) {
                if (ev.kind !in sfxBuffers && ev.kind != AutoSfxKind.NONE) {
                    sfxBuffers[ev.kind] = ProceduralBgmSynth.generateSfxPcm(ev.kind)
                }
            }

            if (!hasVo && !hasBgmFile && synthBgm == null && sfxEvents.isEmpty()) {
                return false
            }

            mixAndEncodeAac(
                voPcmFile = if (hasVo) voPcmFile else null,
                bgmPcmFile = if (hasBgmFile) bgmPcmFile else null,
                synthBgm = synthBgm,
                sfxEvents = sfxEvents,
                sfxBuffers = sfxBuffers,
                config = config,
                durationMs = durationMs,
                outputAudioMp4 = outputAudioMp4
            )
        } catch (_: Throwable) {
            false
        } finally {
            runCatching { voPcmFile.delete() }
            runCatching { bgmPcmFile.delete() }
        }
    }

    private fun decodeAudioUriToMono44kPcm(
        context: Context,
        uri: Uri,
        outPcmFile: File,
        maxDurationMs: Long
    ): Boolean {
        val extractor = MediaExtractor()
        var decoder: MediaCodec? = null
        return try {
            extractor.setDataSource(context, uri, null)
            var audioTrackIndex = -1
            var inputFormat: MediaFormat? = null
            for (i in 0 until extractor.trackCount) {
                val fmt = extractor.getTrackFormat(i)
                val mime = fmt.getString(MediaFormat.KEY_MIME) ?: ""
                if (mime.startsWith("audio/")) {
                    audioTrackIndex = i
                    inputFormat = fmt
                    break
                }
            }
            if (audioTrackIndex < 0 || inputFormat == null) return false

            extractor.selectTrack(audioTrackIndex)
            val mime = inputFormat.getString(MediaFormat.KEY_MIME) ?: return false
            val srcRate = inputFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE)
            val srcChannels = inputFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT).coerceAtLeast(1)

            decoder = MediaCodec.createDecoderByType(mime).apply {
                configure(inputFormat, null, null, 0)
                start()
            }

            val outStream = DataOutputStream(BufferedOutputStream(FileOutputStream(outPcmFile), 16384))
            val info = MediaCodec.BufferInfo()
            var sawInputEos = false
            var sawOutputEos = false
            var writtenSamples = 0L
            val maxSamples = (maxDurationMs * TARGET_SAMPLE_RATE) / 1000L
            var phaseAccumulator = 0.0
            val rateStep = srcRate.toDouble() / TARGET_SAMPLE_RATE.toDouble()

            outStream.use { dos ->
                while (!sawOutputEos && writtenSamples < maxSamples) {
                    if (!sawInputEos) {
                        val inIdx = decoder.dequeueInputBuffer(5000)
                        if (inIdx >= 0) {
                            val inBuf = decoder.getInputBuffer(inIdx)
                            val sampleSize = if (inBuf != null) extractor.readSampleData(inBuf, 0) else -1
                            if (sampleSize < 0) {
                                decoder.queueInputBuffer(inIdx, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM)
                                sawInputEos = true
                            } else {
                                decoder.queueInputBuffer(inIdx, 0, sampleSize, extractor.sampleTime, 0)
                                extractor.advance()
                            }
                        }
                    }

                    val outIdx = decoder.dequeueOutputBuffer(info, 5000)
                    if (outIdx >= 0) {
                        val outBuf = decoder.getOutputBuffer(outIdx)
                        if (outBuf != null && info.size > 0) {
                            outBuf.position(info.offset)
                            outBuf.limit(info.offset + info.size)
                            val shortBuf = outBuf.order(ByteOrder.LITTLE_ENDIAN).asShortBuffer()
                            val frameCount = shortBuf.remaining() / srcChannels
                            val monoSrc = ShortArray(frameCount)
                            for (f in 0 until frameCount) {
                                var sum = 0
                                for (c in 0 until srcChannels) {
                                    sum += shortBuf.get().toInt()
                                }
                                monoSrc[f] = (sum / srcChannels).toShort()
                            }

                            while (phaseAccumulator < frameCount && writtenSamples < maxSamples) {
                                val idx0 = phaseAccumulator.toInt()
                                val sample = monoSrc[idx0]
                                dos.writeShort(java.lang.Short.reverseBytes(sample).toInt())
                                writtenSamples++
                                phaseAccumulator += rateStep
                            }
                            phaseAccumulator -= frameCount
                        }
                        decoder.releaseOutputBuffer(outIdx, false)
                        if ((info.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
                            sawOutputEos = true
                        }
                    }
                }
            }
            writtenSamples > 0
        } catch (_: Throwable) {
            false
        } finally {
            runCatching { decoder?.stop(); decoder?.release() }
            runCatching { extractor.release() }
        }
    }

    private fun mixAndEncodeAac(
        voPcmFile: File?,
        bgmPcmFile: File?,
        synthBgm: ShortArray?,
        sfxEvents: List<SfxEvent>,
        sfxBuffers: Map<AutoSfxKind, ShortArray>,
        config: AudioConfig,
        durationMs: Long,
        outputAudioMp4: File
    ): Boolean {
        val totalSamples = (durationMs * TARGET_SAMPLE_RATE) / 1000L
        val format = MediaFormat.createAudioFormat(
            MediaFormat.MIMETYPE_AUDIO_AAC,
            TARGET_SAMPLE_RATE,
            TARGET_CHANNELS
        ).apply {
            setInteger(MediaFormat.KEY_AAC_PROFILE, MediaCodecInfo.CodecProfileLevel.AACObjectLC)
            setInteger(MediaFormat.KEY_BIT_RATE, AAC_BITRATE)
            setInteger(MediaFormat.KEY_MAX_INPUT_SIZE, 16384)
        }

        val encoder = MediaCodec.createEncoderByType(MediaFormat.MIMETYPE_AUDIO_AAC)
        encoder.configure(format, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE)
        encoder.start()

        val muxer = MediaMuxer(outputAudioMp4.absolutePath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4)
        var muxerTrack = -1
        var muxerStarted = false

        val voStream = voPcmFile?.let { BufferedInputStream(FileInputStream(it), 32768) }
        var bgmStream = bgmPcmFile?.let { BufferedInputStream(FileInputStream(it), 32768) }
        val voChunkBytes = ByteArray(2048)
        val bgmChunkBytes = ByteArray(2048)
        val outChunkBytes = ByteArray(2048)

        try {
            val chunkSamples = 1024
            var sampleCursor = 0L
            var synthCursor = 0
            var duckEnvelope = 1.0f
            var voiceActivityEnv = 0f
            var nextEventIdx = 0
            val activeEvents = ArrayList<SfxEvent>(6)
            val bufInfo = MediaCodec.BufferInfo()
            var inputDone = false
            var outputDone = false

            while (!outputDone) {
                if (!inputDone) {
                    val inIdx = encoder.dequeueInputBuffer(5000)
                    if (inIdx >= 0) {
                        val inBuf = encoder.getInputBuffer(inIdx)!!
                        inBuf.clear()
                        if (sampleCursor >= totalSamples) {
                            encoder.queueInputBuffer(
                                inIdx, 0, 0,
                                (sampleCursor * 1_000_000L) / TARGET_SAMPLE_RATE,
                                MediaCodec.BUFFER_FLAG_END_OF_STREAM
                            )
                            inputDone = true
                        } else {
                            val count = minOf(chunkSamples.toLong(), totalSamples - sampleCursor).toInt()
                            val byteLen = count * 2

                            val voRead = if (voStream != null) readFullyOrZero(voStream, voChunkBytes, byteLen) else 0
                            if (bgmStream != null && bgmPcmFile != null) {
                                fillLoopingBgmBytes(bgmStream, bgmPcmFile, bgmChunkBytes, byteLen)?.let { reopened ->
                                    bgmStream = reopened
                                }
                            }

                            val chunkEndSample = sampleCursor + count
                            while (nextEventIdx < sfxEvents.size && sfxEvents[nextEventIdx].sampleIndex < chunkEndSample) {
                                activeEvents.add(sfxEvents[nextEventIdx])
                                nextEventIdx++
                            }
                            activeEvents.removeAll { ev ->
                                val len = sfxBuffers[ev.kind]?.size ?: 0
                                sampleCursor >= ev.sampleIndex + len
                            }

                            for (i in 0 until count) {
                                val currentGlobalSample = sampleCursor + i
                                val bOff = i * 2
                                val voRaw: Int = if (voStream != null && bOff + 1 < voRead) {
                                    ((voChunkBytes[bOff + 1].toInt() shl 8) or (voChunkBytes[bOff].toInt() and 0xFF)).toShort().toInt()
                                } else {
                                    0
                                }

                                val voShaped = if (config.voiceBoost && voRaw != 0) {
                                    (tanh(voRaw / 22000.0 * 1.45) * 28000.0).toInt()
                                } else {
                                    voRaw
                                }

                                val bgmRaw: Int = when {
                                    bgmStream != null -> {
                                        ((bgmChunkBytes[bOff + 1].toInt() shl 8) or (bgmChunkBytes[bOff].toInt() and 0xFF)).toShort().toInt()
                                    }
                                    synthBgm != null -> {
                                        val v = synthBgm[synthCursor % synthBgm.size].toInt()
                                        synthCursor++
                                        v
                                    }
                                    else -> 0
                                }

                                var sfxSample = 0f
                                for (aIdx in 0 until activeEvents.size) {
                                    val ev = activeEvents[aIdx]
                                    val buf = sfxBuffers[ev.kind] ?: continue
                                    val delta = (currentGlobalSample - ev.sampleIndex).toInt()
                                    if (delta in buf.indices) {
                                        sfxSample += buf[delta].toFloat() * ev.gain
                                    }
                                }

                                val absVo = abs(voRaw).toFloat()
                                voiceActivityEnv = if (absVo > voiceActivityEnv) {
                                    voiceActivityEnv + (absVo - voiceActivityEnv) * 0.045f
                                } else {
                                    voiceActivityEnv * 0.9992f
                                }
                                val targetDuck = if (config.autoDucking && voStream != null && voiceActivityEnv > 340f) {
                                    0.26f
                                } else {
                                    1.0f
                                }
                                val envRate = if (targetDuck < duckEnvelope) 0.008f else 0.00045f
                                duckEnvelope += (targetDuck - duckEnvelope) * envRate

                                val mixed = (voShaped * config.voiceoverVolume + bgmRaw * config.bgmVolume * duckEnvelope + sfxSample)
                                    .toInt()
                                    .coerceIn(-32767, 32767)
                                outChunkBytes[bOff] = (mixed and 0xFF).toByte()
                                outChunkBytes[bOff + 1] = ((mixed shr 8) and 0xFF).toByte()
                            }

                            inBuf.put(outChunkBytes, 0, byteLen)
                            val ptsUs = (sampleCursor * 1_000_000L) / TARGET_SAMPLE_RATE
                            encoder.queueInputBuffer(inIdx, 0, byteLen, ptsUs, 0)
                            sampleCursor += count
                        }
                    }
                }

                val outIdx = encoder.dequeueOutputBuffer(bufInfo, 5000)
                when {
                    outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED -> {
                        muxerTrack = muxer.addTrack(encoder.outputFormat)
                        muxer.start()
                        muxerStarted = true
                    }
                    outIdx >= 0 -> {
                        val outBuf = encoder.getOutputBuffer(outIdx)
                        if ((bufInfo.flags and MediaCodec.BUFFER_FLAG_CODEC_CONFIG) != 0) {
                            bufInfo.size = 0
                        }
                        if (bufInfo.size > 0 && muxerStarted && outBuf != null) {
                            outBuf.position(bufInfo.offset)
                            outBuf.limit(bufInfo.offset + bufInfo.size)
                            muxer.writeSampleData(muxerTrack, outBuf, bufInfo)
                        }
                        encoder.releaseOutputBuffer(outIdx, false)
                        if ((bufInfo.flags and MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) {
                            outputDone = true
                        }
                    }
                }
            }
            return true
        } finally {
            runCatching { voStream?.close() }
            runCatching { bgmStream?.close() }
            runCatching { encoder.stop(); encoder.release() }
            runCatching { if (muxerStarted) muxer.stop(); muxer.release() }
        }
    }

    private fun readFullyOrZero(stream: BufferedInputStream, dest: ByteArray, length: Int): Int {
        var total = 0
        while (total < length) {
            val r = stream.read(dest, total, length - total)
            if (r <= 0) break
            total += r
        }
        return total
    }

    private fun fillLoopingBgmBytes(
        stream: BufferedInputStream,
        bgmPcmFile: File,
        dest: ByteArray,
        length: Int
    ): BufferedInputStream? {
        var total = 0
        var active = stream
        var loopedThisChunk = false
        while (total < length) {
            val r = active.read(dest, total, length - total)
            if (r <= 0) {
                if (!loopedThisChunk && bgmPcmFile.length() > 0L) {
                    loopedThisChunk = true
                    runCatching { active.close() }
                    active = BufferedInputStream(FileInputStream(bgmPcmFile), 32768)
                    continue
                }
                dest.fill(0, total, length)
                break
            }
            total += r
        }
        return if (active !== stream) active else null
    }
}
