package com.example.model

import android.content.Context
import java.io.File

data class SubstringGuardRule(
    val shortTag: String,
    val blockedInside: List<String>
)

data class NewsSafetyConfig(
    val blockedCategoriesInNews: Set<StickerCategory>,
    val seriousNewsTriggersBn: List<String>,
    val substringGuards: List<SubstringGuardRule>
)

/**
 * Data-driven JSON catalog loader (`assets/news_catalog.json`) with a zero-dependency pure-Kotlin
 * JSON parser so Android runtime, Robolectric, and pure JVM unit tests share the exact same single
 * source of truth for `domain`, `mood`, `safe_for_news`, `negative_tags`, and Bengali anti-conflict guards.
 */
object NewsCatalogJsonLoader {

    private const val ASSET_FILE = "news_catalog.json"

    @Volatile
    private var cachedRawJson: String? = null

    @Volatile
    private var cachedEntries: List<StickerCatalogEntry>? = null

    @Volatile
    private var cachedSafetyConfig: NewsSafetyConfig? = null

    fun initFromContext(context: Context) {
        if (cachedRawJson != null) return
        runCatching {
            context.assets.open(ASSET_FILE).bufferedReader().use { it.readText() }
        }.onSuccess { text ->
            if (text.isNotBlank()) {
                cachedRawJson = text
                cachedEntries = null
                cachedSafetyConfig = null
            }
        }
    }

    private fun resolveRawJson(): String? {
        cachedRawJson?.let { return it }
        val candidatePaths = listOf(
            "src/main/assets/$ASSET_FILE",
            "app/src/main/assets/$ASSET_FILE",
            "../app/src/main/assets/$ASSET_FILE"
        )
        for (p in candidatePaths) {
            val f = File(p)
            if (f.exists() && f.isFile) {
                val txt = runCatching { f.readText() }.getOrNull()
                if (!txt.isNullOrBlank()) {
                    cachedRawJson = txt
                    return txt
                }
            }
        }
        return null
    }

    fun loadCatalogEntries(): List<StickerCatalogEntry> {
        cachedEntries?.let { return it }
        val raw = resolveRawJson() ?: return emptyList()
        val parsed = runCatching {
            val root = SimpleJsonParser(raw).parseValue() as? Map<*, *> ?: return emptyList()
            parseEntries(root)
        }.getOrDefault(emptyList())
        cachedEntries = parsed
        return parsed
    }

    fun loadSafetyConfig(): NewsSafetyConfig {
        cachedSafetyConfig?.let { return it }
        val raw = resolveRawJson()
        val parsed = if (raw != null) {
            runCatching {
                val root = SimpleJsonParser(raw).parseValue() as? Map<*, *>
                if (root != null) parseSafetyConfig(root) else null
            }.getOrNull()
        } else {
            null
        } ?: defaultSafetyConfig()
        cachedSafetyConfig = parsed
        return parsed
    }

    private fun parseEntries(root: Map<*, *>): List<StickerCatalogEntry> {
        val arr = root["entries"] as? List<*> ?: return emptyList()
        val out = ArrayList<StickerCatalogEntry>(arr.size)
        for (item in arr) {
            val obj = item as? Map<*, *> ?: continue
            val id = obj.str("id").trim()
            if (id.isEmpty()) continue
            val category = runCatching { StickerCategory.valueOf(obj.str("category")) }.getOrNull() ?: continue
            val baseKind = runCatching { AnimatedStickerKind.valueOf(obj.str("base_kind")) }.getOrNull() ?: continue
            val tagsBn = obj.strList("tags_bn")
            val tagsEn = obj.strList("tags_en")
            val negTags = obj.strList("negative_tags")
            out.add(
                StickerCatalogEntry(
                    id = id,
                    title = obj.str("title").ifBlank { baseKind.title },
                    bnTitle = obj.str("bn_title").ifBlank { baseKind.bnTitle },
                    category = category,
                    baseKind = baseKind,
                    badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                    emblem = "",
                    primaryArgb = 0xFF06B6D4L,
                    accentArgb = 0xFFF59E0BL,
                    motion = baseKind.defaultMotion,
                    sceneBgTheme = obj.str("scene_bg_theme"),
                    keywords = (tagsBn + tagsEn).distinct(),
                    domain = obj.str("domain"),
                    mood = obj.str("mood").ifBlank { "neutral" },
                    safeForNews = (obj["safe_for_news"] as? Boolean) ?: true,
                    negativeKeywords = negTags
                )
            )
        }
        return out
    }

    private fun parseSafetyConfig(root: Map<*, *>): NewsSafetyConfig {
        val rules = root["news_safety_rules"] as? Map<*, *> ?: return defaultSafetyConfig()
        val blockedCats = rules.strList("blocked_categories_in_news")
            .mapNotNull { name -> runCatching { StickerCategory.valueOf(name) }.getOrNull() }
            .toSet()
        val seriousTriggers = rules.strList("serious_news_triggers_bn")
        val guardsArr = rules["overmatched_substring_guards"] as? List<*>
        val guards = ArrayList<SubstringGuardRule>()
        if (guardsArr != null) {
            for (item in guardsArr) {
                val g = item as? Map<*, *> ?: continue
                val shortTag = g.str("short_tag").trim()
                val blocked = g.strList("blocked_inside")
                if (shortTag.isNotEmpty() && blocked.isNotEmpty()) {
                    guards.add(SubstringGuardRule(shortTag, blocked))
                }
            }
        }
        return NewsSafetyConfig(
            blockedCategoriesInNews = blockedCats.ifEmpty { defaultSafetyConfig().blockedCategoriesInNews },
            seriousNewsTriggersBn = seriousTriggers.ifEmpty { defaultSafetyConfig().seriousNewsTriggersBn },
            substringGuards = guards.ifEmpty { defaultSafetyConfig().substringGuards }
        )
    }

    private fun Map<*, *>.str(key: String): String =
        (this[key] as? String).orEmpty()

    private fun Map<*, *>.strList(key: String): List<String> {
        val list = this[key] as? List<*> ?: return emptyList()
        return list.mapNotNull { (it as? String)?.trim()?.takeIf(String::isNotEmpty) }
    }

    private fun defaultSafetyConfig(): NewsSafetyConfig = NewsSafetyConfig(
        blockedCategoriesInNews = setOf(
            StickerCategory.CARTOON_SPOOKY,
            StickerCategory.STORYBOOK_2D,
            StickerCategory.SOCIAL_BRANDS,
            StickerCategory.DOC_A_TO_Z
        ),
        seriousNewsTriggersBn = listOf(
            "নিহত", "মৃত্যু", "মারা গেছেন", "প্রাণহানি", "লাশ", "শোক", "দুর্ঘটনা", "সংঘর্ষ",
            "গ্রেপ্তার", "আদালত", "হাইকোর্ট", "সুপ্রিম কোর্ট", "মামলা", "রায়", "হামলা",
            "আগুন", "অগ্নিকাণ্ড", "বন্যা", "ঘূর্ণিঝড়", "দুর্নীতি", "নির্বাচন", "সংসদ", "সচিবালয়"
        ),
        substringGuards = listOf(
            SubstringGuardRule("চীন", listOf("প্রাচীন", "অর্বাচীন", "সমীচীন")),
            SubstringGuardRule("চাল", listOf("চালানো", "চালান", "পরিচালনা", "সঞ্চালনা", "চালক")),
            SubstringGuardRule("রায়", listOf("প্রায়", "ট্রায়াঙ্গেল", "ট্রায়াঙ্গল", "নারায়ণগঞ্জ", "নারায়ণ", "পায়রা")),
            SubstringGuardRule("বাস", listOf("আবাসন", "আবাসস্থল", "বাসিন্দা", "প্রবাস", "প্রবাসী", "বাস্তব", "বসবাস")),
            SubstringGuardRule("জেল", listOf("ডিজেল", "জেলা", "উপজেলা"))
        )
    )

    private class SimpleJsonParser(private val src: String) {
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
            pos++ // '{'
            val map = LinkedHashMap<String, Any?>()
            skipWs()
            if (pos < src.length && src[pos] == '}') {
                pos++
                return map
            }
            while (pos < src.length) {
                skipWs()
                val key = parseString()
                skipWs()
                if (pos < src.length && src[pos] == ':') pos++
                map[key] = parseValue()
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
            pos++ // '['
            val list = ArrayList<Any?>()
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
            if (pos < src.length && src[pos] == '"') pos++
            val sb = StringBuilder()
            while (pos < src.length) {
                val ch = src[pos++]
                if (ch == '"') break
                if (ch == '\\' && pos < src.length) {
                    when (val esc = src[pos++]) {
                        '"', '\\', '/' -> sb.append(esc)
                        'n' -> sb.append('\n')
                        'r' -> sb.append('\r')
                        't' -> sb.append('\t')
                        'b' -> sb.append('\b')
                        'f' -> sb.append('\u000C')
                        'u' -> if (pos + 4 <= src.length) {
                            val code = src.substring(pos, pos + 4).toIntOrNull(16)
                            if (code != null) sb.append(code.toChar())
                            pos += 4
                        }
                        else -> sb.append(esc)
                    }
                } else {
                    sb.append(ch)
                }
            }
            return sb.toString()
        }

        private fun parseNumber(): Number {
            val start = pos
            while (pos < src.length && (src[pos].isDigit() || src[pos] in "-+.eE")) pos++
            val token = src.substring(start, pos)
            return token.toLongOrNull() ?: token.toDoubleOrNull() ?: 0
        }

        private fun skipWs() {
            while (pos < src.length && src[pos].isWhitespace()) pos++
        }
    }
}
