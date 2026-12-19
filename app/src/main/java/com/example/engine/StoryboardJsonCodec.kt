package com.example.engine

import com.example.model.AspectRatioOption
import com.example.model.CameraPreset
import com.example.model.ClipType
import com.example.model.MediaClip
import com.example.model.NewsProject
import com.example.model.SceneSlotConfig
import com.example.model.SubtitleCue
import com.example.model.SubtitleFontOption

data class StoryboardImportResult(
    val title: String,
    val aspectRatio: AspectRatioOption,
    val subtitleFont: SubtitleFontOption,
    val headlineText: String,
    val tickerText: String,
    val clips: List<MediaClip>,
    val cues: List<SubtitleCue>,
    val beats: List<VisualBeat>
)

/**
 * Pure-Kotlin `storyboard.json` exporter & importer supporting full round-trip of:
 * - Project framing (aspectRatio, Bengali font, headline, ticker)
 * - Untouched word-by-word [SubtitleCue] list
 * - Merged [VisualBeat]s & 3 locked [SceneSlotConfig] slots + [CameraPreset]s.
 */
object StoryboardJsonCodec {

    fun exportStoryboardJson(
        project: NewsProject,
        beats: List<VisualBeat> = if (project.subtitles.cues.isNotEmpty()) {
            CueMerger.mergeCuesIntoBeats(project.subtitles.cues)
        } else {
            CueMerger.buildBeatsFromClips(project.clips, emptyList())
        }
    ): String {
        val sb = StringBuilder(2048)
        sb.append("{\n")
        sb.append("  \"schema\": \"newscut.storyboard.v2\",\n")
        sb.append("  \"title\": ").append(q(project.title)).append(",\n")
        sb.append("  \"aspectRatio\": ").append(q(project.aspectRatio.name)).append(",\n")
        sb.append("  \"subtitleFont\": ").append(q(project.subtitles.font.name)).append(",\n")
        sb.append("  \"headlineText\": ").append(q(project.headlineText)).append(",\n")
        sb.append("  \"tickerText\": ").append(q(project.tickerText)).append(",\n")

        // Untouched word-by-word cues
        sb.append("  \"cues\": [\n")
        project.subtitles.cues.forEachIndexed { idx, cue ->
            sb.append("    {\"index\": ").append(cue.index)
                .append(", \"startMs\": ").append(cue.startMs)
                .append(", \"endMs\": ").append(cue.endMs)
                .append(", \"text\": ").append(q(cue.text))
                .append("}")
            if (idx < project.subtitles.cues.lastIndex) sb.append(",")
            sb.append("\n")
        }
        sb.append("  ],\n")

        // Clips / visual beats with 3 locked slots & camera preset
        sb.append("  \"beats\": [\n")
        var cursorMs = 0L
        project.clips.forEachIndexed { idx, clip ->
            val startMs = beats.getOrNull(idx)?.startMs ?: cursorMs
            val durMs = clip.durationMs.coerceAtLeast(800L)
            val endMs = beats.getOrNull(idx)?.endMs ?: (startMs + durMs)
            cursorMs = endMs
            val slots = clip.sceneSlots ?: SceneSlotConfig(
                backgroundSlotId = clip.sceneThemeId.ifBlank { "backdrop_navy_editorial_grid" },
                heroSubjectSlotId = clip.pinnedCatalogId.ifBlank { "editorial_card" }
            )
            val caption = beats.getOrNull(idx)?.mergedText ?: clip.title
            sb.append("    {\n")
            sb.append("      \"index\": ").append(idx).append(",\n")
            sb.append("      \"title\": ").append(q(clip.title)).append(",\n")
            sb.append("      \"type\": ").append(q(clip.type.name)).append(",\n")
            sb.append("      \"uri\": ").append(q(clip.uri)).append(",\n")
            sb.append("      \"startMs\": ").append(startMs).append(",\n")
            sb.append("      \"endMs\": ").append(endMs).append(",\n")
            sb.append("      \"durationMs\": ").append(durMs).append(",\n")
            sb.append("      \"caption\": ").append(q(caption)).append(",\n")
            sb.append("      \"slots\": {\n")
            sb.append("        \"backgroundSlotId\": ").append(q(slots.backgroundSlotId)).append(",\n")
            sb.append("        \"heroSubjectSlotId\": ").append(q(slots.heroSubjectSlotId)).append(",\n")
            sb.append("        \"overlaySlotId\": ").append(q(slots.overlaySlotId)).append(",\n")
            sb.append("        \"captionLocked\": ").append(slots.captionLocked).append(",\n")
            sb.append("        \"cameraPreset\": ").append(q(slots.cameraPreset.name)).append(",\n")
            sb.append("        \"splitLeftLabel\": ").append(q(slots.splitLeftLabel)).append(",\n")
            sb.append("        \"splitRightLabel\": ").append(q(slots.splitRightLabel)).append(",\n")
            sb.append("        \"mapDistrictId\": ").append(q(slots.mapDistrictId)).append(",\n")
            sb.append("        \"mapRouteId\": ").append(q(slots.mapRouteId)).append(",\n")
            sb.append("        \"lockedEntityKey\": ").append(q(slots.lockedEntityKey)).append(",\n")
            sb.append("        \"usedEditorialFallback\": ").append(slots.usedEditorialFallback).append("\n")
            sb.append("      }\n")
            sb.append("    }")
            if (idx < project.clips.lastIndex) sb.append(",")
            sb.append("\n")
        }
        sb.append("  ]\n")
        sb.append("}\n")
        return sb.toString()
    }

    fun importStoryboardJson(rawJson: String): StoryboardImportResult? {
        val root = SimpleJsonParser(rawJson).parseValue() as? Map<*, *> ?: return null
        val title = (root["title"] as? String).orEmpty().ifBlank { "Imported Storyboard" }
        val aspectRatio = runCatching {
            AspectRatioOption.valueOf((root["aspectRatio"] as? String).orEmpty())
        }.getOrDefault(AspectRatioOption.RATIO_9_16)
        val subtitleFont = runCatching {
            SubtitleFontOption.valueOf((root["subtitleFont"] as? String).orEmpty())
        }.getOrDefault(SubtitleFontOption.NOTO_SANS_BENGALI)
        val headlineText = (root["headlineText"] as? String).orEmpty()
        val tickerText = (root["tickerText"] as? String).orEmpty()

        val rawCues = root["cues"] as? List<*> ?: emptyList<Any>()
        val parsedCues = rawCues.mapIndexedNotNull { i, item ->
            val obj = item as? Map<*, *> ?: return@mapIndexedNotNull null
            val startMs = (obj["startMs"] as? Number)?.toLong() ?: return@mapIndexedNotNull null
            val endMs = (obj["endMs"] as? Number)?.toLong() ?: return@mapIndexedNotNull null
            val text = (obj["text"] as? String).orEmpty()
            if (endMs <= startMs || text.isBlank()) return@mapIndexedNotNull null
            SubtitleCue(
                index = (obj["index"] as? Number)?.toInt() ?: (i + 1),
                startMs = startMs,
                endMs = endMs,
                text = text
            )
        }

        val rawBeats = root["beats"] as? List<*> ?: emptyList<Any>()
        val clips = mutableListOf<MediaClip>()
        val beats = mutableListOf<VisualBeat>()

        rawBeats.forEachIndexed { idx, item ->
            val obj = item as? Map<*, *> ?: return@forEachIndexed
            val clipTitle = (obj["title"] as? String).orEmpty().ifBlank { "Beat ${idx + 1}" }
            val clipType = runCatching {
                ClipType.valueOf((obj["type"] as? String).orEmpty())
            }.getOrDefault(ClipType.ANIMATED_SCENE)
            val uri = (obj["uri"] as? String).orEmpty()
            val startMs = (obj["startMs"] as? Number)?.toLong() ?: 0L
            val durMs = ((obj["durationMs"] as? Number)?.toLong() ?: 3000L).coerceAtLeast(800L)
            val endMs = ((obj["endMs"] as? Number)?.toLong() ?: (startMs + durMs)).coerceAtLeast(startMs + 800L)
            val caption = (obj["caption"] as? String).orEmpty().ifBlank { clipTitle }

            val slotsMap = obj["slots"] as? Map<*, *>
            val cameraPreset = runCatching {
                CameraPreset.valueOf((slotsMap?.get("cameraPreset") as? String).orEmpty())
            }.getOrDefault(CameraPreset.SLOW_ZOOM_IN)

            val slots = SceneSlotConfig(
                backgroundSlotId = (slotsMap?.get("backgroundSlotId") as? String).orEmpty(),
                heroSubjectSlotId = (slotsMap?.get("heroSubjectSlotId") as? String).orEmpty(),
                overlaySlotId = (slotsMap?.get("overlaySlotId") as? String).orEmpty(),
                captionLocked = (slotsMap?.get("captionLocked") as? Boolean) ?: true,
                cameraPreset = cameraPreset,
                splitLeftLabel = (slotsMap?.get("splitLeftLabel") as? String).orEmpty(),
                splitRightLabel = (slotsMap?.get("splitRightLabel") as? String).orEmpty(),
                mapDistrictId = (slotsMap?.get("mapDistrictId") as? String).orEmpty(),
                mapRouteId = (slotsMap?.get("mapRouteId") as? String).orEmpty(),
                lockedEntityKey = (slotsMap?.get("lockedEntityKey") as? String).orEmpty(),
                usedEditorialFallback = (slotsMap?.get("usedEditorialFallback") as? Boolean) ?: false
            )

            clips.add(
                MediaClip(
                    uri = uri,
                    type = clipType,
                    title = clipTitle,
                    durationMs = durMs,
                    sourceDurationMs = durMs,
                    trimEndMs = durMs,
                    sceneThemeId = slots.backgroundSlotId,
                    sceneSlots = slots
                )
            )
            val beatCues = parsedCues.filter { it.startMs < endMs && it.endMs > startMs }
            beats.add(
                VisualBeat(
                    index = idx,
                    startMs = startMs,
                    endMs = endMs,
                    mergedText = caption,
                    cues = beatCues
                )
            )
        }

        return StoryboardImportResult(
            title = title,
            aspectRatio = aspectRatio,
            subtitleFont = subtitleFont,
            headlineText = headlineText,
            tickerText = tickerText,
            clips = clips,
            cues = parsedCues,
            beats = beats
        )
    }

    private fun q(s: String): String {
        val escaped = buildString(s.length + 8) {
            append('"')
            for (c in s) {
                when (c) {
                    '"' -> append("\\\"")
                    '\\' -> append("\\\\")
                    '\n' -> append("\\n")
                    '\r' -> append("\\r")
                    '\t' -> append("\\t")
                    else -> append(c)
                }
            }
            append('"')
        }
        return escaped
    }
}
