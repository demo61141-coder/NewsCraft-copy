package com.example.engine

import com.example.model.QuickSceneOverride
import com.example.model.SubtitleCue

/**
 * A merged visual scene beat spanning one or more consecutive [SubtitleCue]s.
 *
 * The original [cues] list is preserved verbatim inside each beat so word-by-word
 * subtitle rendering and audio-SRT sync never drift when short 1-2 word SRT lines
 * are grouped into smoother visual cuts.
 */
data class VisualBeat(
    val index: Int,
    val startMs: Long,
    val endMs: Long,
    val mergedText: String,
    val cues: List<SubtitleCue>,
    val overrideType: QuickSceneOverride? = null
) {
    val durationMs: Long
        get() = (endMs - startMs).coerceAtLeast(0L)

    val wordCount: Int
        get() = CueMerger.countWords(mergedText)
}

/**
 * Merges rapid 1-2 word / short-duration SRT cues into stable visual beats (default 2.2s-6.5s)
 * while leaving the input [SubtitleCue] list untouched for exact word-by-word caption timing.
 */
object CueMerger {

    const val DEFAULT_MIN_BEAT_MS = 2200L
    const val DEFAULT_MAX_BEAT_MS = 6500L
    const val DEFAULT_MAX_BRIDGE_GAP_MS = 1200L
    const val SHORT_CUE_MAX_WORDS = 2

    private val WHITESPACE_REGEX = Regex("""\s+""")

    fun countWords(text: String): Int {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return 0
        return trimmed.split(WHITESPACE_REGEX).count { it.isNotBlank() }
    }

    /**
     * Merges consecutive short [SubtitleCue]s into visual beats targeting [minBeatMs]..[maxBeatMs]
     * without mutating or dropping any original [SubtitleCue].
     */
    fun mergeCuesIntoBeats(
        cues: List<SubtitleCue>,
        minBeatMs: Long = DEFAULT_MIN_BEAT_MS,
        maxBeatMs: Long = DEFAULT_MAX_BEAT_MS,
        maxBridgeGapMs: Long = DEFAULT_MAX_BRIDGE_GAP_MS,
        shortCueMaxWords: Int = SHORT_CUE_MAX_WORDS
    ): List<VisualBeat> {
        val validCues = cues
            .filter { it.endMs > it.startMs && it.text.isNotBlank() }
            .sortedBy { it.startMs }

        if (validCues.isEmpty()) return emptyList()

        val safeMinMs = minBeatMs.coerceAtLeast(800L)
        val safeMaxMs = maxBeatMs.coerceAtLeast(safeMinMs)
        val safeBridgeMs = maxBridgeGapMs.coerceAtLeast(0L)

        val groups = mutableListOf<MutableList<SubtitleCue>>()
        var currentGroup = mutableListOf(validCues.first())
        var groupStart = validCues.first().startMs
        var groupEnd = validCues.first().endMs

        for (i in 1 until validCues.size) {
            val next = validCues[i]
            val gapMs = (next.startMs - groupEnd).coerceAtLeast(0L)
            val currentDur = (groupEnd - groupStart).coerceAtLeast(0L)
            val currentWords = currentGroup.sumOf { countWords(it.text) }
            val nextDur = (next.endMs - next.startMs).coerceAtLeast(0L)
            val nextWords = countWords(next.text)
            val combinedEnd = maxOf(groupEnd, next.endMs)
            val combinedDur = combinedEnd - groupStart

            val currentTooShort = currentDur < safeMinMs || currentWords <= shortCueMaxWords
            val nextIsMicroCue = nextWords <= shortCueMaxWords && nextDur < safeMinMs

            val canMergeWithinBounds = gapMs <= safeBridgeMs && combinedDur <= safeMaxMs
            val shouldAbsorbNextMicro = nextIsMicroCue &&
                currentDur < (safeMinMs + 1400L) &&
                combinedDur <= safeMaxMs

            if (canMergeWithinBounds && (currentTooShort || shouldAbsorbNextMicro)) {
                currentGroup.add(next)
                groupEnd = combinedEnd
            } else {
                groups.add(currentGroup)
                currentGroup = mutableListOf(next)
                groupStart = next.startMs
                groupEnd = next.endMs
            }
        }
        groups.add(currentGroup)

        // Trailing orphan guard: fold a tiny final beat into the previous beat if within maxBeatMs.
        if (groups.size >= 2) {
            val lastGroup = groups.last()
            val prevGroup = groups[groups.size - 2]
            val lastStart = lastGroup.first().startMs
            val lastEnd = lastGroup.maxOf { it.endMs }
            val lastDur = lastEnd - lastStart
            val lastWords = lastGroup.sumOf { countWords(it.text) }
            val prevStart = prevGroup.first().startMs
            val prevEnd = prevGroup.maxOf { it.endMs }
            val gapToLast = (lastStart - prevEnd).coerceAtLeast(0L)
            val combinedSpan = maxOf(prevEnd, lastEnd) - prevStart

            if ((lastDur < safeMinMs || lastWords <= shortCueMaxWords) &&
                gapToLast <= safeBridgeMs &&
                combinedSpan <= safeMaxMs
            ) {
                prevGroup.addAll(lastGroup)
                groups.removeAt(groups.lastIndex)
            }
        }

        return groups.mapIndexed { idx, group ->
            val start = group.first().startMs
            val end = group.maxOf { it.endMs }
            val merged = group.joinToString(" ") { cue ->
                cue.text.replace('\n', ' ').trim()
            }.replace(WHITESPACE_REGEX, " ").trim()
            VisualBeat(
                index = idx,
                startMs = start,
                endMs = end,
                mergedText = merged,
                cues = group.toList()
            )
        }
    }

    /**
     * Builds visual beats directly from clip ranges and original cues, so preview/export
     * hold-guard logic can operate on existing projects as well as freshly generated drafts.
     */
    fun buildBeatsFromClips(
        clips: List<com.example.model.MediaClip>,
        cues: List<SubtitleCue>
    ): List<VisualBeat> {
        if (clips.isEmpty()) return mergeCuesIntoBeats(cues)
        var cursorMs = 0L
        return clips.mapIndexed { idx, clip ->
            val dur = (clip.durationMs / clip.speed.coerceAtLeast(0.25f)).toLong().coerceAtLeast(800L)
            val start = cursorMs
            val end = cursorMs + dur
            cursorMs = end
            val overlappingCues = cues.filter { it.startMs < end && it.endMs > start }
            val mergedText = overlappingCues.joinToString(" ") { it.text.replace('\n', ' ').trim() }
                .ifBlank { clip.title }
            VisualBeat(
                index = idx,
                startMs = start,
                endMs = end,
                mergedText = mergedText,
                cues = overlappingCues,
                overrideType = RenderGuard.detectClipOverride(clip)
            )
        }
    }
}
