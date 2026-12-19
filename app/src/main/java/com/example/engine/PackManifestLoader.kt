package com.example.engine

import android.content.Context
import java.io.File

enum class PackItemKind(val wire: String) {
    MAP("map"),
    CUTOUT("cutout"),
    BACKDROP("backdrop"),
    OVERLAY("overlay");

    companion object {
        fun fromWire(raw: String): PackItemKind =
            entries.firstOrNull { it.wire.equals(raw.trim(), ignoreCase = true) } ?: CUTOUT
    }
}

enum class PackAnchor(val wire: String, val defaultXNorm: Float, val defaultYNorm: Float) {
    CENTER("center", 0.50f, 0.36f),
    LEFT("left", 0.28f, 0.36f),
    RIGHT("right", 0.72f, 0.36f),
    TOP_MAP("top_map", 0.50f, 0.34f);

    companion object {
        fun fromWire(raw: String): PackAnchor =
            entries.firstOrNull { it.wire.equals(raw.trim(), ignoreCase = true) } ?: CENTER
    }
}

enum class PackMood(val wire: String) {
    SERIOUS("serious"),
    URGENT("urgent"),
    NEUTRAL("neutral"),
    ANALYTICAL("analytical"),
    SOMBER("somber"),
    SATIRE_LIGHT("satire_light");

    companion object {
        fun fromWire(raw: String): PackMood =
            entries.firstOrNull { it.wire.equals(raw.trim(), ignoreCase = true) } ?: NEUTRAL
    }
}

/**
 * Style-lock color palette (pure ARGB Long values so JVM unit tests run without android.graphics.Color).
 */
object PackStyleLockPalette {
    const val BACKDROP_NAVY: Long = 0xFF0B1220L
    const val BACKDROP_CHARCOAL: Long = 0xFF111827L
    const val HIGHLIGHT_GOLD: Long = 0xFFE8A548L
    const val ALERT_RED: Long = 0xFFDC2626L
    const val STROKE_MONO: Long = 0xFFCBD5E1L
    const val MUTED_SLATE: Long = 0xFF1E293BL
    const val TEXT_LIGHT: Long = 0xFFF8FAFCL
}

data class PackManifestEntry(
    val id: String,
    val kind: PackItemKind,
    val domains: List<String>,
    val mood: PackMood,
    val safeForNews: Boolean,
    val exactBn: List<String>,
    val synonymsBn: List<String>,
    val anchor: PackAnchor,
    val negatives: List<String>,
    val priority: Int,
    val assetPath: String = "",
    val fallbackSymbol: String = "",
    val bnLabel: String = ""
)

data class PackManifest(
    val version: String,
    val forbidRealPersonCaricature: Boolean = true,
    val items: List<PackManifestEntry>
) {
    val byId: Map<String, PackManifestEntry> by lazy { items.associateBy { it.id } }

    fun findById(id: String): PackManifestEntry? = byId[id]
    fun itemsOfKind(kind: PackItemKind): List<PackManifestEntry> = items.filter { it.kind == kind }
}

/**
 * Resolution result indicating whether a physical asset exists or safe procedural Canvas fallback is used.
 */
data class PackAssetResolution(
    val entry: PackManifestEntry,
    val resolvedAssetPath: String?,
    val useCanvasFallback: Boolean,
    val fallbackSymbol: String
)

/**
 * Zero-dependency pure-Kotlin loader for `assets/pack_manifest.json`.
 * Works identically on Android (via AssetManager) and in pure JVM JUnit tests.
 */
object PackManifestLoader {

    private const val ASSET_FILE_NAME = "pack_manifest.json"

    @Volatile
    private var cachedManifest: PackManifest? = null

    fun load(context: Context? = null): PackManifest {
        cachedManifest?.let { return it }
        val jsonText = readRawJson(context)
        val parsed = if (jsonText.isNullOrBlank()) {
            PackManifest(version = "fallback", items = emptyList())
        } else {
            parseManifestJson(jsonText)
        }
        if (parsed.items.isNotEmpty()) {
            cachedManifest = parsed
        }
        return parsed
    }

    fun clearCache() {
        cachedManifest = null
    }

    fun resolveAssetOrFallback(
        entry: PackManifestEntry,
        context: Context? = null
    ): PackAssetResolution {
        val path = entry.assetPath.trim()
        val exists = path.isNotEmpty() && context != null && runCatching {
            context.assets.open(path).use { true }
        }.getOrDefault(false)

        return PackAssetResolution(
            entry = entry,
            resolvedAssetPath = if (exists) path else null,
            useCanvasFallback = !exists,
            fallbackSymbol = entry.fallbackSymbol.ifBlank { entry.id.uppercase() }
        )
    }

    private fun readRawJson(context: Context?): String? {
        if (context != null) {
            runCatching {
                return context.assets.open(ASSET_FILE_NAME).bufferedReader(Charsets.UTF_8).use { it.readText() }
            }
        }
        val candidates = listOf(
            File("app/src/main/assets/$ASSET_FILE_NAME"),
            File("src/main/assets/$ASSET_FILE_NAME"),
            File("assets/$ASSET_FILE_NAME")
        )
        for (file in candidates) {
            if (file.isFile && file.canRead()) {
                return runCatching { file.readText(Charsets.UTF_8) }.getOrNull()
            }
        }
        return null
    }

    /**
     * Strict pure-Kotlin recursive JSON parser tailored for `pack_manifest.json`.
     */
    fun parseManifestJson(raw: String): PackManifest {
        val root = SimpleJsonParser(raw).parseValue() as? Map<*, *>
            ?: return PackManifest(version = "invalid", items = emptyList())

        val version = (root["version"] as? String).orEmpty().ifBlank { "1.0.0" }
        val styleLock = root["style_lock"] as? Map<*, *>
        val forbidCaricature = (styleLock?.get("forbid_real_person_caricature") as? Boolean) ?: true
        val rawItems = root["items"] as? List<*> ?: emptyList<Any>()

        val parsedItems = rawItems.mapNotNull { elem ->
            val obj = elem as? Map<*, *> ?: return@mapNotNull null
            val id = (obj["id"] as? String)?.trim().orEmpty()
            if (id.isEmpty()) return@mapNotNull null

            PackManifestEntry(
                id = id,
                kind = PackItemKind.fromWire((obj["kind"] as? String).orEmpty()),
                domains = obj.stringList("domains"),
                mood = PackMood.fromWire((obj["mood"] as? String).orEmpty()),
                safeForNews = (obj["safe_for_news"] as? Boolean) ?: true,
                exactBn = obj.stringList("exact_bn"),
                synonymsBn = obj.stringList("synonyms_bn"),
                anchor = PackAnchor.fromWire((obj["anchor"] as? String).orEmpty()),
                negatives = obj.stringList("negatives"),
                priority = ((obj["priority"] as? Number)?.toInt() ?: 50).coerceIn(1, 100),
                assetPath = (obj["asset_path"] as? String).orEmpty(),
                fallbackSymbol = (obj["fallback_symbol"] as? String).orEmpty(),
                bnLabel = (obj["bn_label"] as? String).orEmpty()
            )
        }
        return PackManifest(
            version = version,
            forbidRealPersonCaricature = forbidCaricature,
            items = parsedItems
        )
    }

    private fun Map<*, *>.stringList(key: String): List<String> {
        val raw = this[key] as? List<*> ?: return emptyList()
        return raw.mapNotNull { (it as? String)?.trim()?.takeIf { s -> s.isNotEmpty() } }
    }
}

/**
 * Compact RFC-8259 JSON parser in pure Kotlin (shared by PackManifestLoader and StoryboardJsonCodec).
 */
internal class SimpleJsonParser(private val src: String) {
    private var pos = 0

    fun parseValue(): Any? {
        skipWs()
        if (pos >= src.length) return null
        return when (src[pos]) {
            '{' -> parseObject()
            '[' -> parseArray()
            '"' -> parseString()
            't' -> { pos += 4; true }
            'f' -> { pos += 5; false }
            'n' -> { pos += 4; null }
            else -> parseNumber()
        }
    }

    private fun parseObject(): Map<String, Any?> {
        val map = LinkedHashMap<String, Any?>()
        pos++ // '{'
        skipWs()
        if (pos < src.length && src[pos] == '}') {
            pos++
            return map
        }
        while (pos < src.length) {
            skipWs()
            if (pos >= src.length || src[pos] != '"') break
            val key = parseString()
            skipWs()
            if (pos < src.length && src[pos] == ':') pos++
            val value = parseValue()
            map[key] = value
            skipWs()
            if (pos < src.length && src[pos] == ',') {
                pos++
            } else {
                if (pos < src.length && src[pos] == '}') pos++
                break
            }
        }
        return map
    }

    private fun parseArray(): List<Any?> {
        val list = ArrayList<Any?>()
        pos++ // '['
        skipWs()
        if (pos < src.length && src[pos] == ']') {
            pos++
            return list
        }
        while (pos < src.length) {
            list.add(parseValue())
            skipWs()
            if (pos < src.length && src[pos] == ',') {
                pos++
            } else {
                if (pos < src.length && src[pos] == ']') pos++
                break
            }
        }
        return list
    }

    private fun parseString(): String {
        val sb = StringBuilder()
        pos++ // opening '"'
        while (pos < src.length) {
            val c = src[pos++]
            if (c == '"') break
            if (c == '\\' && pos < src.length) {
                when (val esc = src[pos++]) {
                    '"' -> sb.append('"')
                    '\\' -> sb.append('\\')
                    '/' -> sb.append('/')
                    'b' -> sb.append('\b')
                    'f' -> sb.append('\u000C')
                    'n' -> sb.append('\n')
                    'r' -> sb.append('\r')
                    't' -> sb.append('\t')
                    'u' -> {
                        if (pos + 4 <= src.length) {
                            val hex = src.substring(pos, pos + 4)
                            pos += 4
                            sb.append(hex.toInt(16).toChar())
                        }
                    }
                    else -> sb.append(esc)
                }
            } else {
                sb.append(c)
            }
        }
        return sb.toString()
    }

    private fun parseNumber(): Number {
        val start = pos
        while (pos < src.length && (src[pos].isDigit() || src[pos] in "-+.eE")) {
            pos++
        }
        val token = src.substring(start, pos)
        return if (token.contains('.') || token.contains('e', true)) {
            token.toDoubleOrNull() ?: 0.0
        } else {
            token.toLongOrNull() ?: 0L
        }
    }

    private fun skipWs() {
        while (pos < src.length && src[pos].isWhitespace()) pos++
    }
}
