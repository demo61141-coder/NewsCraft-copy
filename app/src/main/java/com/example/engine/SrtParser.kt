package com.example.engine

import com.example.model.SubtitleCue
import java.util.UUID
import kotlin.math.roundToLong

data class TranscriptParseResult(
    val cues: List<SubtitleCue>,
    val formatLabel: String,
    val totalDurationMs: Long
)

/**
 * Forgiving UTF-8 SubRip (.srt) & JSON timed transcript parser.
 * Supports:
 * - Standard .srt (`HH:MM:SS,mmm --> HH:MM:SS,mmm`, dot ms, MM:SS,mmm, BOM, tag strip)
 * - Whisper / Deepgram / CapCut / HuggingFace / Google STT / custom JSON transcripts
 *   (both seconds and milliseconds, top-level arrays or `{ segments / cues / subtitles / items / chunks / results / words }`).
 * Zero external JSON library dependencies so it runs identically on Android and pure JVM unit tests.
 */
object SrtParser {

    private val timeLineRegex = Regex(
        """^\s*(?:(\d{1,2}):)?(\d{1,2}):(\d{2})[,.](\d{1,3})\s*-->\s*(?:(\d{1,2}):)?(\d{1,2}):(\d{2})[,.](\d{1,3})"""
    )
    private val hmsStringRegex = Regex(
        """^\s*(?:(\d{1,2}):)?(\d{1,2}):(\d{2})(?:[,.](\d{1,3}))?\s*$"""
    )
    private val mmSsStringRegex = Regex(
        """^\s*(\d{1,3}):(\d{2})(?:[,.](\d{1,3}))?\s*$"""
    )
    private val tagRegex = Regex("""<[^>]+>|\{\\[^}]+\}""")

    fun parseTranscript(rawContent: String, fileNameHint: String = ""): TranscriptParseResult {
        val cleaned = rawContent.removePrefix("\uFEFF").trim()
        if (cleaned.isEmpty()) {
            return TranscriptParseResult(emptyList(), "Empty", 0L)
        }
        val looksJson = fileNameHint.endsWith(".json", ignoreCase = true) ||
            cleaned.startsWith("{") ||
            cleaned.startsWith("[")
        if (looksJson) {
            val jsonCues = parseJson(cleaned)
            if (jsonCues.isNotEmpty()) {
                val total = jsonCues.maxOfOrNull { it.endMs } ?: 0L
                return TranscriptParseResult(jsonCues, "JSON", total)
            }
        }
        val srtCues = parse(cleaned)
        if (srtCues.isNotEmpty()) {
            val total = srtCues.maxOfOrNull { it.endMs } ?: 0L
            return TranscriptParseResult(srtCues, "SRT", total)
        }
        return TranscriptParseResult(emptyList(), if (looksJson) "JSON" else "SRT", 0L)
    }

    fun parse(rawContent: String): List<SubtitleCue> {
        val normalized = rawContent
            .removePrefix("\uFEFF")
            .replace("\r\n", "\n")
            .replace('\r', '\n')
            .trim()

        if (normalized.isEmpty()) return emptyList()

        val blocks = normalized.split(Regex("""\n{2,}"""))
        val result = ArrayList<SubtitleCue>(blocks.size)

        for (block in blocks) {
            val lines = block.lines().map { it.trimEnd() }.filter { it.isNotBlank() }
            if (lines.isEmpty()) continue

            var timeLineIdx = -1
            var match: MatchResult? = null
            for (i in lines.indices) {
                val m = timeLineRegex.find(lines[i])
                if (m != null) {
                    timeLineIdx = i
                    match = m
                    break
                }
            }
            if (timeLineIdx < 0 || match == null) continue

            val startMs = parseTimestampMs(
                h = match.groupValues[1],
                m = match.groupValues[2],
                s = match.groupValues[3],
                ms = match.groupValues[4]
            )
            val endMs = parseTimestampMs(
                h = match.groupValues[5],
                m = match.groupValues[6],
                s = match.groupValues[7],
                ms = match.groupValues[8]
            ).coerceAtLeast(startMs + 400L)

            val indexNum = if (timeLineIdx > 0) {
                lines[timeLineIdx - 1].trim().toIntOrNull() ?: (result.size + 1)
            } else {
                result.size + 1
            }

            val text = lines.drop(timeLineIdx + 1)
                .joinToString("\n") { it.replace(tagRegex, "").trim() }
                .trim()

            if (text.isNotEmpty()) {
                result.add(
                    SubtitleCue(
                        id = UUID.randomUUID().toString(),
                        index = indexNum,
                        startMs = startMs,
                        endMs = endMs,
                        text = text
                    )
                )
            }
        }

        return result.sortedBy { it.startMs }
    }

    fun parseJson(rawJson: String): List<SubtitleCue> {
        val cleaned = rawJson.removePrefix("\uFEFF").trim()
        if (cleaned.isEmpty()) return emptyList()
        val parsed = runCatching { MiniJsonParser(cleaned).parseValue() }.getOrNull() ?: return emptyList()

        // Support ElevenLabs / TTS character-level alignment JSON (`characters` + `character_start_times_seconds` / `_ms`)
        val charLevelCues = parseCharacterLevelAlignment(parsed)
        if (charLevelCues.isNotEmpty()) {
            return groupWordCuesIntoPhrases(charLevelCues)
        }

        val rawItems = extractSegmentObjects(parsed)
        if (rawItems.isEmpty()) return emptyList()

        val extracted = rawItems.mapNotNull { extractRawSegment(it) }
        if (extracted.isEmpty()) return emptyList()

        // Decide whether generic numeric timestamps (like start/end) are in seconds or milliseconds
        val genericDurations = extracted.mapNotNull { seg ->
            if (!seg.startIsExplicitMs && !seg.endIsExplicitMs && seg.rawStart != null && seg.rawEnd != null) {
                (seg.rawEnd - seg.rawStart).takeIf { it > 0.0 }
            } else {
                null
            }
        }
        val hasFractional = extracted.any {
            (!it.startIsExplicitMs && it.rawStart != null && (it.rawStart % 1.0) != 0.0) ||
                (!it.endIsExplicitMs && it.rawEnd != null && (it.rawEnd % 1.0) != 0.0)
        }
        val medianDelta = if (genericDurations.isNotEmpty()) {
            val sortedD = genericDurations.sorted()
            sortedD[sortedD.size / 2]
        } else {
            0.0
        }
        val genericIsMilliseconds = !hasFractional && medianDelta >= 150.0

        val rawCues = ArrayList<SubtitleCue>(extracted.size)
        for (i in extracted.indices) {
            val seg = extracted[i]
            val startMs = when {
                seg.startStrMs != null -> seg.startStrMs
                seg.rawStart != null -> {
                    if (seg.startIsExplicitMs || genericIsMilliseconds) {
                        seg.rawStart.roundToLong().coerceAtLeast(0L)
                    } else {
                        (seg.rawStart * 1000.0).roundToLong().coerceAtLeast(0L)
                    }
                }
                else -> rawCues.lastOrNull()?.endMs ?: 0L
            }

            val nextStartHint = extracted.getOrNull(i + 1)?.let { nxt ->
                nxt.startStrMs ?: nxt.rawStart?.let {
                    if (nxt.startIsExplicitMs || genericIsMilliseconds) it.roundToLong() else (it * 1000.0).roundToLong()
                }
            }

            val endMs = when {
                seg.endStrMs != null -> seg.endStrMs
                seg.rawEnd != null -> {
                    if (seg.endIsExplicitMs || genericIsMilliseconds) {
                        seg.rawEnd.roundToLong()
                    } else {
                        (seg.rawEnd * 1000.0).roundToLong()
                    }
                }
                seg.rawDuration != null -> {
                    val durMs = if (seg.durationIsExplicitMs || genericIsMilliseconds) {
                        seg.rawDuration.roundToLong()
                    } else {
                        (seg.rawDuration * 1000.0).roundToLong()
                    }
                    startMs + durMs.coerceAtLeast(250L)
                }
                nextStartHint != null && nextStartHint > startMs -> nextStartHint
                else -> startMs + 2500L
            }.coerceAtLeast(startMs + 200L)

            val cleanText = seg.text.replace(tagRegex, "").trim()
            if (cleanText.isNotEmpty()) {
                rawCues.add(
                    SubtitleCue(
                        id = UUID.randomUUID().toString(),
                        index = rawCues.size + 1,
                        startMs = startMs,
                        endMs = endMs,
                        text = cleanText
                    )
                )
            }
        }

        val sorted = rawCues.sortedBy { it.startMs }
        if (sorted.isEmpty()) return emptyList()

        // If the JSON only contained single-word tokens (e.g., word-level STT timestamps), group smoothly into natural phrases
        val avgWordCount = sorted.map { it.text.split(Regex("""\s+""")).size }.average()
        val avgDurMs = sorted.map { it.endMs - it.startMs }.average()
        if (sorted.size >= 8 && avgWordCount <= 1.35 && avgDurMs < 1100.0) {
            return groupWordCuesIntoPhrases(sorted)
        }
        return sorted.mapIndexed { idx, cue -> cue.copy(index = idx + 1) }
    }

    private fun groupWordCuesIntoPhrases(wordCues: List<SubtitleCue>): List<SubtitleCue> {
        val grouped = mutableListOf<SubtitleCue>()
        var bufStart = wordCues.first().startMs
        var bufEnd = wordCues.first().endMs
        val words = mutableListOf<String>()

        fun flush() {
            if (words.isEmpty()) return
            grouped.add(
                SubtitleCue(
                    id = UUID.randomUUID().toString(),
                    index = grouped.size + 1,
                    startMs = bufStart,
                    endMs = bufEnd.coerceAtLeast(bufStart + 350L),
                    text = words.joinToString(" ")
                )
            )
            words.clear()
        }

        for (cue in wordCues) {
            val w = cue.text.trim()
            if (w.isEmpty()) continue
            val pauseGap = cue.startMs - bufEnd
            if (words.isNotEmpty() && (pauseGap > 650L || words.size >= 6 || (cue.endMs - bufStart) > 3200L)) {
                flush()
                bufStart = cue.startMs
            } else if (words.isEmpty()) {
                bufStart = cue.startMs
            }
            words.add(w)
            bufEnd = cue.endMs
            if (w.endsWith("।") || w.endsWith(".") || w.endsWith("?") || w.endsWith("!")) {
                flush()
            }
        }
        flush()
        return grouped
    }

    @Suppress("UNCHECKED_CAST")
    private fun parseCharacterLevelAlignment(root: Any?): List<SubtitleCue> {
        val rootMap = root as? Map<String, Any?> ?: return emptyList()
        val alignObj = (rootMap["alignment"] as? Map<String, Any?>)
            ?: (rootMap["normalized_alignment"] as? Map<String, Any?>)
            ?: rootMap

        val charsRaw = alignObj["characters"] as? List<*> ?: return emptyList()
        val startKeysSec = listOf("character_start_times_seconds", "char_start_times_seconds", "start_times_seconds", "character_start_times")
        val startKeysMs = listOf("character_start_times_ms", "char_start_times_ms", "start_times_ms")
        val endKeysSec = listOf("character_end_times_seconds", "char_end_times_seconds", "end_times_seconds", "character_end_times")
        val endKeysMs = listOf("character_end_times_ms", "char_end_times_ms", "end_times_ms")

        var startsIsMs = false
        val startsRaw: List<*> = startKeysMs.firstNotNullOfOrNull { k ->
            (alignObj[k] as? List<*>)?.also { startsIsMs = true }
        } ?: startKeysSec.firstNotNullOfOrNull { k -> alignObj[k] as? List<*> }
            ?: return emptyList()

        var endsIsMs = false
        val endsRaw: List<*>? = endKeysMs.firstNotNullOfOrNull { k ->
            (alignObj[k] as? List<*>)?.also { endsIsMs = true }
        } ?: endKeysSec.firstNotNullOfOrNull { k -> alignObj[k] as? List<*> }

        val n = minOf(charsRaw.size, startsRaw.size)
        if (n == 0) return emptyList()

        val startNums = ArrayList<Double>(n)
        val endNums = ArrayList<Double>(n)
        for (i in 0 until n) {
            val sVal = (startsRaw[i] as? Number)?.toDouble() ?: (startNums.lastOrNull() ?: 0.0)
            val eVal = (endsRaw?.getOrNull(i) as? Number)?.toDouble() ?: (sVal + 0.06)
            startNums.add(sVal)
            endNums.add(eVal)
        }
        val hasFractional = startNums.any { (it % 1.0) != 0.0 } || endNums.any { (it % 1.0) != 0.0 }
        val maxEnd = endNums.maxOrNull() ?: 0.0
        val unitIsMs = startsIsMs || endsIsMs || (!hasFractional && maxEnd >= 150.0)

        fun toMs(v: Double, isMsFlag: Boolean): Long {
            return if (isMsFlag || unitIsMs) v.roundToLong().coerceAtLeast(0L)
            else (v * 1000.0).roundToLong().coerceAtLeast(0L)
        }

        val wordCues = mutableListOf<SubtitleCue>()
        val wordBuf = StringBuilder()
        var wordStartMs = -1L
        var wordEndMs = 0L

        fun flushWord() {
            if (wordBuf.isEmpty()) return
            val w = wordBuf.toString()
            wordBuf.clear()
            if (w.isNotBlank() && wordStartMs >= 0L) {
                wordCues.add(
                    SubtitleCue(
                        id = UUID.randomUUID().toString(),
                        index = wordCues.size + 1,
                        startMs = wordStartMs,
                        endMs = wordEndMs.coerceAtLeast(wordStartMs + 80L),
                        text = w
                    )
                )
            }
            wordStartMs = -1L
        }

        for (i in 0 until n) {
            val chStr = charsRaw[i]?.toString() ?: ""
            if (chStr.isEmpty()) continue
            val sMs = toMs(startNums[i], startsIsMs)
            val eMs = toMs(endNums[i], endsIsMs)
            if (chStr.all { it.isWhitespace() }) {
                flushWord()
            } else {
                if (wordStartMs < 0L) wordStartMs = sMs
                wordEndMs = maxOf(wordEndMs, eMs)
                wordBuf.append(chStr)
            }
        }
        flushWord()
        return wordCues
    }

    @Suppress("UNCHECKED_CAST")
    private fun extractSegmentObjects(root: Any?): List<Map<String, Any?>> {
        return when (root) {
            is List<*> -> root.mapNotNull { it as? Map<String, Any?> }
            is Map<*, *> -> {
                val obj = root as Map<String, Any?>
                val priorityKeys = listOf(
                    "segments", "cues", "subtitles", "items", "chunks",
                    "captions", "entries", "utterances", "sentences"
                )
                for (key in priorityKeys) {
                    val found = obj[key] as? List<*>
                    val maps = found?.mapNotNull { it as? Map<String, Any?> }.orEmpty()
                    if (maps.isNotEmpty()) return maps
                }
                // Google STT / Deepgram style `results`
                val results = obj["results"] as? List<*>
                if (!results.isNullOrEmpty()) {
                    val resultMaps = results.mapNotNull { it as? Map<String, Any?> }
                    // Check if results items directly have start/end/text
                    if (resultMaps.any { it.containsKey("text") || it.containsKey("transcript") }) {
                        return resultMaps
                    }
                    // Otherwise inspect alternatives[0].words or alternatives[0]
                    val altList = mutableListOf<Map<String, Any?>>()
                    for (r in resultMaps) {
                        val alts = r["alternatives"] as? List<*> ?: continue
                        val firstAlt = alts.firstOrNull() as? Map<String, Any?> ?: continue
                        val words = (firstAlt["words"] as? List<*>)?.mapNotNull { it as? Map<String, Any?> }
                        if (!words.isNullOrEmpty()) {
                            altList.addAll(words)
                        } else if (firstAlt.containsKey("transcript")) {
                            altList.add(firstAlt)
                        }
                    }
                    if (altList.isNotEmpty()) return altList
                }
                val words = (obj["words"] as? List<*>)?.mapNotNull { it as? Map<String, Any?> }
                if (!words.isNullOrEmpty()) return words

                val transcriptArr = obj["transcript"] as? List<*>
                transcriptArr?.mapNotNull { it as? Map<String, Any?> }.orEmpty()
            }
            else -> emptyList()
        }
    }

    private data class RawJsonSegment(
        val text: String,
        val rawStart: Double?,
        val rawEnd: Double?,
        val rawDuration: Double?,
        val startStrMs: Long?,
        val endStrMs: Long?,
        val startIsExplicitMs: Boolean,
        val endIsExplicitMs: Boolean,
        val durationIsExplicitMs: Boolean
    )

    private fun extractRawSegment(map: Map<String, Any?>): RawJsonSegment? {
        val textKeys = listOf("text", "word", "transcript", "content", "caption", "line", "utterance", "label")
        val text = textKeys.firstNotNullOfOrNull { k ->
            (map[k] as? String)?.trim()?.takeIf { it.isNotEmpty() }
        } ?: return null

        val msStartKeys = listOf("startMs", "start_ms", "startMillis", "start_millis", "fromMs", "offsetMs", "beginMs")
        val secOrGenStartKeys = listOf("start", "startTime", "start_time", "from", "begin", "beginTime", "offset")

        var rawStart: Double? = null
        var startStrMs: Long? = null
        var startIsMs = false

        for (k in msStartKeys) {
            if (map.containsKey(k)) {
                val v = map[k]
                if (v is Number) {
                    rawStart = v.toDouble()
                    startIsMs = true
                    break
                } else if (v is String) {
                    startStrMs = parseFlexibleTimeStringMs(v, defaultToMs = true)
                    if (startStrMs != null) break
                }
            }
        }
        if (rawStart == null && startStrMs == null) {
            for (k in secOrGenStartKeys) {
                if (map.containsKey(k)) {
                    val v = map[k]
                    if (v is Number) {
                        rawStart = v.toDouble()
                        break
                    } else if (v is String) {
                        startStrMs = parseFlexibleTimeStringMs(v, defaultToMs = false)
                        if (startStrMs != null) break
                    }
                }
            }
        }

        val msEndKeys = listOf("endMs", "end_ms", "endMillis", "end_millis", "toMs")
        val secOrGenEndKeys = listOf("end", "endTime", "end_time", "to", "finish", "stop")

        var rawEnd: Double? = null
        var endStrMs: Long? = null
        var endIsMs = false

        for (k in msEndKeys) {
            if (map.containsKey(k)) {
                val v = map[k]
                if (v is Number) {
                    rawEnd = v.toDouble()
                    endIsMs = true
                    break
                } else if (v is String) {
                    endStrMs = parseFlexibleTimeStringMs(v, defaultToMs = true)
                    if (endStrMs != null) break
                }
            }
        }
        if (rawEnd == null && endStrMs == null) {
            for (k in secOrGenEndKeys) {
                if (map.containsKey(k)) {
                    val v = map[k]
                    if (v is Number) {
                        rawEnd = v.toDouble()
                        break
                    } else if (v is String) {
                        endStrMs = parseFlexibleTimeStringMs(v, defaultToMs = false)
                        if (endStrMs != null) break
                    }
                }
            }
        }

        // HuggingFace Whisper `timestamp: [0.0, 3.5]`
        if (rawStart == null && rawEnd == null && startStrMs == null && endStrMs == null) {
            val ts = map["timestamp"] as? List<*>
            if (ts != null && ts.size >= 2) {
                rawStart = (ts[0] as? Number)?.toDouble()
                rawEnd = (ts[1] as? Number)?.toDouble()
            }
        }

        val msDurKeys = listOf("durationMs", "duration_ms", "durMs")
        val secOrGenDurKeys = listOf("duration", "dur")
        var rawDur: Double? = null
        var durIsMs = false
        for (k in msDurKeys) {
            val v = map[k] as? Number
            if (v != null) {
                rawDur = v.toDouble()
                durIsMs = true
                break
            }
        }
        if (rawDur == null) {
            for (k in secOrGenDurKeys) {
                val v = map[k] as? Number
                if (v != null) {
                    rawDur = v.toDouble()
                    break
                }
            }
        }

        return RawJsonSegment(
            text = text,
            rawStart = rawStart,
            rawEnd = rawEnd,
            rawDuration = rawDur,
            startStrMs = startStrMs,
            endStrMs = endStrMs,
            startIsExplicitMs = startIsMs,
            endIsExplicitMs = endIsMs,
            durationIsExplicitMs = durIsMs
        )
    }

    private fun parseFlexibleTimeStringMs(raw: String, defaultToMs: Boolean): Long? {
        val s = raw.trim()
        if (s.isEmpty()) return null
        hmsStringRegex.find(s)?.let { m ->
            return parseTimestampMs(m.groupValues[1], m.groupValues[2], m.groupValues[3], m.groupValues[4])
        }
        mmSsStringRegex.find(s)?.let { m ->
            return parseTimestampMs("", m.groupValues[1], m.groupValues[2], m.groupValues[3])
        }
        if (s.endsWith("ms", ignoreCase = true)) {
            return s.dropLast(2).trim().toDoubleOrNull()?.roundToLong()
        }
        if (s.endsWith("s", ignoreCase = true)) {
            return s.dropLast(1).trim().toDoubleOrNull()?.let { (it * 1000.0).roundToLong() }
        }
        val num = s.toDoubleOrNull() ?: return null
        return if (defaultToMs) num.roundToLong() else (num * 1000.0).roundToLong()
    }

    private fun parseTimestampMs(h: String, m: String, s: String, ms: String): Long {
        val hours = h.toLongOrNull() ?: 0L
        val mins = m.toLongOrNull() ?: 0L
        val secs = s.toLongOrNull() ?: 0L
        val millis = ms.padEnd(3, '0').take(3).toLongOrNull() ?: 0L
        return ((hours * 3600L) + (mins * 60L) + secs) * 1000L + millis
    }

    private class MiniJsonParser(private val src: String) {
        private var pos = 0

        fun parseValue(): Any? {
            skipWhitespace()
            if (pos >= src.length) return null
            return when (src[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't', 'f' -> parseBoolean()
                'n' -> parseNull()
                else -> parseNumber()
            }
        }

        private fun parseObject(): Map<String, Any?> {
            pos++ // '{'
            val map = LinkedHashMap<String, Any?>()
            skipWhitespace()
            if (pos < src.length && src[pos] == '}') {
                pos++
                return map
            }
            while (pos < src.length) {
                skipWhitespace()
                if (pos >= src.length || src[pos] != '"') break
                val key = parseString()
                skipWhitespace()
                if (pos < src.length && src[pos] == ':') pos++
                val value = parseValue()
                map[key] = value
                skipWhitespace()
                if (pos < src.length && src[pos] == ',') {
                    pos++
                } else if (pos < src.length && src[pos] == '}') {
                    pos++
                    break
                } else {
                    break
                }
            }
            return map
        }

        private fun parseArray(): List<Any?> {
            pos++ // '['
            val list = ArrayList<Any?>()
            skipWhitespace()
            if (pos < src.length && src[pos] == ']') {
                pos++
                return list
            }
            while (pos < src.length) {
                list.add(parseValue())
                skipWhitespace()
                if (pos < src.length && src[pos] == ',') {
                    pos++
                } else if (pos < src.length && src[pos] == ']') {
                    pos++
                    break
                } else {
                    break
                }
            }
            return list
        }

        private fun parseString(): String {
            pos++ // '"'
            val sb = StringBuilder()
            while (pos < src.length) {
                val c = src[pos++]
                when (c) {
                    '"' -> return sb.toString()
                    '\\' -> {
                        if (pos >= src.length) break
                        when (val esc = src[pos++]) {
                            '"', '\\', '/' -> sb.append(esc)
                            'b' -> sb.append('\b')
                            'f' -> sb.append('\u000C')
                            'n' -> sb.append('\n')
                            'r' -> sb.append('\r')
                            't' -> sb.append('\t')
                            'u' -> {
                                if (pos + 4 <= src.length) {
                                    val hex = src.substring(pos, pos + 4)
                                    hex.toIntOrNull(16)?.let { sb.append(it.toChar()) }
                                    pos += 4
                                }
                            }
                            else -> sb.append(esc)
                        }
                    }
                    else -> sb.append(c)
                }
            }
            return sb.toString()
        }

        private fun parseNumber(): Number {
            val start = pos
            while (pos < src.length) {
                val c = src[pos]
                if (c.isDigit() || c == '-' || c == '+' || c == '.' || c == 'e' || c == 'E') {
                    pos++
                } else {
                    break
                }
            }
            val token = src.substring(start, pos)
            return token.toLongOrNull() ?: token.toDoubleOrNull() ?: 0.0
        }

        private fun parseBoolean(): Boolean {
            return if (src.startsWith("true", pos)) {
                pos += 4
                true
            } else {
                pos += 5
                false
            }
        }

        private fun parseNull(): Any? {
            if (src.startsWith("null", pos)) pos += 4
            return null
        }

        private fun skipWhitespace() {
            while (pos < src.length && src[pos].isWhitespace()) {
                pos++
            }
        }
    }
}
