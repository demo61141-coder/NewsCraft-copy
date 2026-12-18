package com.example.model

enum class StickerBadgeStyle {
    CORE_VECTOR,
    SOCIAL_BRAND,
    HUD_EMBLEM,
    SCENE_BACKDROP_TILE
}

data class StickerCatalogEntry(
    val id: String,
    val title: String,
    val bnTitle: String,
    val category: StickerCategory,
    val baseKind: AnimatedStickerKind,
    val badgeStyle: StickerBadgeStyle = StickerBadgeStyle.HUD_EMBLEM,
    val emblem: String = "",
    val primaryArgb: Long = 0xFF06B6D4L,
    val accentArgb: Long = 0xFFE11D48L,
    val motion: StickerMotion = baseKind.defaultMotion,
    val sceneBgTheme: String = "",
    val keywords: List<String> = emptyList(),
    val domain: String = "",
    val mood: String = "neutral",
    val safeForNews: Boolean = category != StickerCategory.CARTOON_SPOOKY && category != StickerCategory.SOCIAL_BRANDS,
    val negativeKeywords: List<String> = emptyList()
)

internal fun sEntry(
    id: String,
    title: String,
    bnTitle: String,
    category: StickerCategory,
    baseKind: AnimatedStickerKind,
    emblem: String = "",
    primaryArgb: Long = 0xFF06B6D4L,
    accentArgb: Long = 0xFFF59E0BL,
    motion: StickerMotion = baseKind.defaultMotion,
    sceneBgTheme: String = "",
    keywords: List<String> = emptyList()
): StickerCatalogEntry = StickerCatalogEntry(
    id = id,
    title = title,
    bnTitle = bnTitle,
    category = category,
    baseKind = baseKind,
    badgeStyle = if (emblem.isEmpty() && primaryArgb == 0xFF06B6D4L && accentArgb == 0xFFF59E0BL) {
        StickerBadgeStyle.CORE_VECTOR
    } else {
        StickerBadgeStyle.HUD_EMBLEM
    },
    emblem = emblem,
    primaryArgb = primaryArgb,
    accentArgb = accentArgb,
    motion = motion,
    sceneBgTheme = sceneBgTheme,
    keywords = keywords
)

internal fun brandEntry(
    id: String,
    title: String,
    bnTitle: String,
    emblem: String,
    primaryArgb: Long,
    accentArgb: Long = 0xFFFFFFFFL,
    motion: StickerMotion = StickerMotion.PULSE,
    keywords: List<String> = emptyList()
): StickerCatalogEntry = StickerCatalogEntry(
    id = id,
    title = title,
    bnTitle = bnTitle,
    category = StickerCategory.SOCIAL_BRANDS,
    baseKind = AnimatedStickerKind.SUBSCRIBE_CTA,
    badgeStyle = StickerBadgeStyle.SOCIAL_BRAND,
    emblem = emblem,
    primaryArgb = primaryArgb,
    accentArgb = accentArgb,
    motion = motion,
    sceneBgTheme = "BG_SOCIAL_NEON",
    keywords = keywords
)

internal fun bgEntry(
    id: String,
    title: String,
    bnTitle: String,
    baseKind: AnimatedStickerKind,
    themeId: String,
    primaryArgb: Long,
    accentArgb: Long,
    keywords: List<String> = emptyList()
): StickerCatalogEntry = StickerCatalogEntry(
    id = id,
    title = title,
    bnTitle = bnTitle,
    category = StickerCategory.BACKGROUNDS,
    baseKind = baseKind,
    badgeStyle = StickerBadgeStyle.SCENE_BACKDROP_TILE,
    emblem = "BG",
    primaryArgb = primaryArgb,
    accentArgb = accentArgb,
    motion = StickerMotion.FLOAT,
    sceneBgTheme = themeId,
    keywords = keywords
)

/**
 * Unified offline registry of 132,000+ animated newsroom stickers, flat-vector 2D explainers,
 * advanced analytical infographics, VFX/doodles, forces/defense, and animated scene backdrops.
 */
object StickerCatalogRegistry {
    val allEntries: List<StickerCatalogEntry> by lazy {
        ArrayList<StickerCatalogEntry>(42_000).apply {
            addAll(NewsCatalogJsonLoader.loadCatalogEntries())
            addAll(StickerCatalogPart1.entries)
            addAll(StickerCatalogPart2.entries)
            addAll(StickerCatalogPart3.entries)
            addAll(StickerCatalogPart4.entries)
            addAll(StickerCatalogPart5.entries)
            addAll(StickerCatalogPart6.entries)
            addAll(StickerCatalogPart7.entries)
            addAll(StickerCatalogPart8.entries)
            addAll(StickerCatalogPart9.entries)
            addAll(StickerCatalogPart10.entries)
            addAll(StickerCatalogPart11.entries)
            addAll(StickerCatalogPart12.entries)
            addAll(StickerCatalogPart13.entries)
            addAll(StickerCatalogPart14.entries)
            addAll(StickerCatalogPart15.entries)
            addAll(StickerCatalogPart16.entries)
            addAll(StickerCatalogPart17.entries)
            addAll(StickerCatalogPart18.entries)
            addAll(StickerCatalogPart19.entries)
            addAll(StickerCatalogPart20.entries)
            addAll(StickerCatalogPart21.entries)
            addAll(StickerCatalogPart22.entries)
            addAll(StickerCatalogPart23.entries)
            addAll(StickerCatalogPart24.entries)
            addAll(StickerCatalogPart25.entries)
            addAll(StickerCatalogPart26.entries)
            addAll(StickerCatalogPart27.entries)
            addAll(StickerCatalogPart28.entries)
            addAll(StickerCatalogPart29.entries)
            addAll(StickerCatalogPart30.entries)
            addAll(StickerCatalogPart31.entries)
            addAll(StickerCatalogPart32.entries)
            addAll(StickerCatalogPart33.entries)
            addAll(StickerCatalogPart34.entries)
            addAll(StickerCatalogPart35.entries)
            addAll(StickerCatalogPart36.entries)
            addAll(StickerCatalogPart37.entries)
            addAll(StickerCatalogPart38.entries)
            addAll(StickerCatalogPart39.entries)
            addAll(StickerCatalogPart40.entries)
            addAll(StickerCatalogPart41.entries)
            addAll(StickerCatalogPart42.entries)
            addAll(StickerCatalogPart43.entries)
            addAll(StickerCatalogPart44.entries)
            addAll(StickerCatalogPart45.entries)
            addAll(StickerCatalogPart46.entries)
            addAll(StickerCatalogPart47.entries)
            addAll(StickerCatalogPart48.entries)
            addAll(StickerCatalogPart49.entries)
            addAll(StickerCatalogPart50.entries)
            addAll(StickerCatalogPart51.entries)
            addAll(StickerCatalogPart52.entries)
            addAll(StickerCatalogPart53.entries)
            addAll(StickerCatalogPart54.entries)
            addAll(StickerCatalogPart55.entries)
            addAll(StickerCatalogPart56.entries)
            addAll(StickerCatalogPart57.entries)
            addAll(StickerCatalogPart58.entries)
            addAll(StickerCatalogPart59.entries)
            addAll(StickerCatalogPart60.entries)
            addAll(StickerCatalogPart61.entries)
            addAll(StickerCatalogPart62.entries)
            addAll(StickerCatalogPart63.entries)
            addAll(StickerCatalogPart64.entries)
            addAll(StickerCatalogPart65.entries)
            addAll(StickerCatalogPart66.entries)
            addAll(StickerCatalogPart67.entries)
            addAll(StickerCatalogPart68.entries)
            addAll(StickerCatalogPart69.entries)
            addAll(StickerCatalogPart70.entries)
            addAll(StickerCatalogPart71.entries)
            addAll(StickerCatalogPart72.entries)
            addAll(StickerCatalogPart73.entries)
            addAll(StickerCatalogPart74.entries)
            addAll(StickerCatalogPart75.entries)
            addAll(StickerCatalogPart76.entries)
            addAll(StickerCatalogPart77.entries)
            addAll(StickerCatalogPart78.entries)
            addAll(StickerCatalogPart79.entries)
            addAll(StickerCatalogPart80.entries)
            addAll(StickerCatalogPart81.entries)
            addAll(StickerCatalogPart82.entries)
            addAll(StickerCatalogPart83.entries)
            addAll(StickerCatalogPart84.entries)
            addAll(StickerCatalogPart85.entries)
            addAll(StickerCatalogPart86.entries)
            addAll(StickerCatalogPart87.entries)
            addAll(StickerCatalogPart88.entries)
            addAll(StickerCatalogPart89.entries)
            addAll(StickerCatalogPart90.entries)
            addAll(StickerCatalogPart91.entries)
            addAll(StickerCatalogPart92.entries)
        }
    }

    /**
     * Zero-RAM Virtual Mega Resource Atlas:
     * - Global catalog entries map onto 10 studio palette/motion presets on demand.
     * - Dedicated "গল্প" (STORYBOOK_2D) category entries (5,376+ concrete story scenes) map onto
     *   100 storybook mood/palette/motion/backdrop presets on demand -> 537,600+ (5 Lakh+)
     *   uniquely addressable Story resources with ZERO extra heap memory allocation!
     */
    const val VIRTUAL_STYLE_MULTIPLIER: Int = 10
    const val STORYBOOK_VIRTUAL_MULTIPLIER: Int = 100

    val storybookVirtualResourceCount: Long
        get() = entriesForCategory(StickerCategory.STORYBOOK_2D).size.toLong() * STORYBOOK_VIRTUAL_MULTIPLIER.toLong()

    val virtualTotalResourceCount: Long
        get() {
            val sbConcrete = entriesForCategory(StickerCategory.STORYBOOK_2D).size.toLong()
            val nonSbConcrete = (allEntries.size.toLong() - sbConcrete).coerceAtLeast(0L)
            return nonSbConcrete * VIRTUAL_STYLE_MULTIPLIER.toLong() +
                sbConcrete * STORYBOOK_VIRTUAL_MULTIPLIER.toLong()
        }

    private val virtualPalettes: Array<Pair<Long, Long>> = arrayOf(
        0xFF06B6D4L to 0xFFF59E0BL,
        0xFFE11D48L to 0xFFFACC15L,
        0xFF10B981L to 0xFF38BDF8L,
        0xFF8B5CF6L to 0xFFF43F5EL,
        0xFFF97316L to 0xFFFEF08AL,
        0xFF2563EBL to 0xFF34D399L,
        0xFFEC4899L to 0xFF67E8F9L,
        0xFF14B8A6L to 0xFFFDE047L,
        0xFFDC2626L to 0xFFA7F3D0L,
        0xFF6366F1L to 0xFFFBBF24L
    )

    private val storybookVirtualBackdrops: Array<String> = arrayOf(
        "BG_STORYBOOK_FOREST_DAWN",
        "BG_STORYBOOK_TWILIGHT_MYSTERY",
        "BG_STORYBOOK_VILLAGE_WARM",
        "BG_STORYBOOK_SKY_MEADOW",
        "BG_STORYBOOK_MAGIC_AURORA",
        "BG_STORYBOOK_RIVER_SUNSET"
    )

    private val virtualMotions: Array<StickerMotion> = arrayOf(
        StickerMotion.POP_SPRING,
        StickerMotion.PULSE,
        StickerMotion.GLIDE_RISE,
        StickerMotion.BOUNCE,
        StickerMotion.FLOAT,
        StickerMotion.ZOOM_SLAM,
        StickerMotion.SWING_PENDULUM,
        StickerMotion.SPIN_ORBIT,
        StickerMotion.HEARTBEAT_DOUBLE,
        StickerMotion.WIGGLE_JELLY
    )

    fun resolveVirtualResource(base: StickerCatalogEntry, slot: Int): StickerCatalogEntry {
        val safeSlot = ((slot % VIRTUAL_STYLE_MULTIPLIER) + VIRTUAL_STYLE_MULTIPLIER) % VIRTUAL_STYLE_MULTIPLIER
        if (safeSlot == 0) return base
        val (pCol, aCol) = virtualPalettes[safeSlot]
        return base.copy(
            id = "${base.id}__v$safeSlot",
            primaryArgb = pCol,
            accentArgb = aCol,
            motion = virtualMotions[safeSlot]
        )
    }

    fun resolveStorybookVirtualResource(base: StickerCatalogEntry, slot: Int): StickerCatalogEntry {
        val safeSlot = ((slot % STORYBOOK_VIRTUAL_MULTIPLIER) + STORYBOOK_VIRTUAL_MULTIPLIER) % STORYBOOK_VIRTUAL_MULTIPLIER
        if (safeSlot == 0) return base
        val paletteIdx = safeSlot % virtualPalettes.size
        val motionIdx = (safeSlot / virtualPalettes.size) % virtualMotions.size
        val bgIdx = (safeSlot / 17) % storybookVirtualBackdrops.size
        val (pCol, aCol) = virtualPalettes[paletteIdx]
        return base.copy(
            id = "${base.id}__sb$safeSlot",
            primaryArgb = pCol,
            accentArgb = aCol,
            motion = virtualMotions[motionIdx],
            sceneBgTheme = if (safeSlot < 20) base.sceneBgTheme else storybookVirtualBackdrops[bgIdx]
        )
    }

    val byCategoryMap: Map<StickerCategory, List<StickerCatalogEntry>> by lazy {
        allEntries.groupBy { it.category }
    }

    fun entriesForCategory(category: StickerCategory): List<StickerCatalogEntry> {
        return if (category == StickerCategory.ALL) {
            allEntries
        } else {
            byCategoryMap[category].orEmpty()
        }
    }

    private fun fastFoldNoTrim(s: String): String {
        val len = s.length
        var needsFold = false
        for (i in 0 until len) {
            val c = s[i]
            if ((c in 'A'..'Z') || c == '\u09DF' || c == '\u09DC' || c == '\u09DD' ||
                c == '\u09C0' || c == '\u09C2' || (c > '\u007F' && Character.isUpperCase(c))
            ) {
                needsFold = true
                break
            }
        }
        if (!needsFold) return s
        val sb = StringBuilder(len + 2)
        for (i in 0 until len) {
            when (val c = s[i]) {
                in 'A'..'Z' -> sb.append((c.code + 32).toChar())
                '\u09DF' -> sb.append("য়")
                '\u09DC' -> sb.append("ড়")
                '\u09DD' -> sb.append("ঢ়")
                '\u09C0' -> sb.append('ি')
                '\u09C2' -> sb.append('ু')
                else -> if (c > '\u007F' && Character.isUpperCase(c)) {
                    sb.append(c.lowercaseChar())
                } else {
                    sb.append(c)
                }
            }
        }
        return sb.toString()
    }

    internal fun foldBengaliChars(s: String): String = fastFoldNoTrim(s.trim())

    private fun matchesPreFoldedTokens(entry: StickerCatalogEntry, foldedTokens: Array<String>): Boolean {
        val foldedTitle = fastFoldNoTrim(entry.title)
        val foldedBnTitle = fastFoldNoTrim(entry.bnTitle)
        for (i in foldedTokens.indices) {
            val tok = foldedTokens[i]
            if (foldedTitle.contains(tok) || foldedBnTitle.contains(tok)) continue
            if (entry.emblem.isNotEmpty() && fastFoldNoTrim(entry.emblem).contains(tok)) continue
            var kwHit = false
            val kws = entry.keywords
            for (k in kws.indices) {
                if (fastFoldNoTrim(kws[k]).contains(tok)) {
                    kwHit = true
                    break
                }
            }
            if (!kwHit) return false
        }
        return true
    }

    /** Fast low-allocation search matcher across title, bnTitle, emblem, and keywords. */
    fun matchesSearchTokens(entry: StickerCatalogEntry, tokens: List<String>): Boolean {
        if (tokens.isEmpty()) return true
        val folded = Array(tokens.size) { foldBengaliChars(tokens[it]) }
        return matchesPreFoldedTokens(entry, folded)
    }

    /** Batch-optimized search & favorite filter for large 79,000+ element lists off the main thread. */
    fun searchEntries(
        baseList: List<StickerCatalogEntry>,
        tokens: List<String>,
        favoriteIds: Set<String> = emptySet(),
        favoritesOnly: Boolean = false
    ): List<StickerCatalogEntry> {
        if (tokens.isEmpty() && !favoritesOnly) return baseList
        val folded = if (tokens.isEmpty()) emptyArray() else Array(tokens.size) { foldBengaliChars(tokens[it]) }
        val result = ArrayList<StickerCatalogEntry>(minOf(baseList.size, 512))
        for (i in baseList.indices) {
            val entry = baseList[i]
            if (favoritesOnly && entry.id !in favoriteIds) continue
            if (folded.isNotEmpty() && !matchesPreFoldedTokens(entry, folded)) continue
            result.add(entry)
        }
        return result
    }

    private val byIdMap: Map<String, StickerCatalogEntry> by lazy {
        HashMap<String, StickerCatalogEntry>(allEntries.size * 4 / 3 + 16).apply {
            for (e in allEntries) put(e.id, e)
        }
    }

    private fun stripBnSuffix(s: String): String {
        val len = s.length
        return when {
            len > 5 && s.endsWith("গুলোর") -> s.substring(0, len - 5)
            len > 5 && s.endsWith("গুলোয়") -> s.substring(0, len - 5)
            len > 5 && s.endsWith("দেরকে") -> s.substring(0, len - 5)
            len > 4 && s.endsWith("গুলি") -> s.substring(0, len - 4)
            len > 4 && s.endsWith("গুলো") -> s.substring(0, len - 4)
            len > 4 && s.endsWith("টিতে") -> s.substring(0, len - 4)
            len > 4 && s.endsWith("টিকে") -> s.substring(0, len - 4)
            len > 3 && s.endsWith("দের") -> s.substring(0, len - 3)
            len > 3 && s.endsWith("টির") -> s.substring(0, len - 3)
            len > 2 && s.endsWith("তে") -> s.substring(0, len - 2)
            len > 2 && s.endsWith("কে") -> s.substring(0, len - 2)
            len > 2 && s.endsWith("ের") -> s.substring(0, len - 2)
            len > 1 && (s.endsWith("য়") || s.endsWith("র")) -> s.substring(0, len - 1)
            else -> s
        }
    }

    private val splitPhraseSkipTokens: Set<String> by lazy {
        listOf(
            "এবং", "বনাম", "থেকে", "হতে", "নিয়ে", "দিয়ে", "জন্য", "জন্যে", "সাথে", "সঙ্গে",
            "পর্যন্ত", "শুরু", "শুরুর", "তথ্যমতে", "অনুযায়ী", "সাবেক", "বয়সী", "প্রাণ", "দলের",
            "হয়ে", "হচ্ছে", "হয়েছে", "করছে", "করেছে", "হন", "ছিলেন", "থাকেন", "সদস্য", "হাজার",
            "প্রক্রিয়া", "রূপান্তর", "ব্যবস্থা", "পদ্ধতি", "বিষয়", "অবস্থা", "কার্যক্রম", "ক্ষেত্রে",
            "পরিবর্তন", "ধাপ", "কার্ড", "ভেক্টর", "অ্যানিমেশন", "২ডি",
            "ঘটনা", "ব্যাপার", "জিনিস", "একটি", "অনেক", "সবাই", "এখন", "তখন", "কারণ", "ফলে",
            "কিভাবে", "কীভাবে", "কেন", "উপায়", "তথ্য", "নতুন", "পুরোনো", "ভালো", "খারাপ",
            "আসল", "সঠিক", "সময়", "কাজ", "মানুষ", "মানুষের", "দেশ", "দেশের", "বিশ্ব", "বিশ্বের",
            "বাংলাদেশ", "বাংলাদেশের", "বড়", "ছোট", "সবচেয়ে", "আপনি", "জানেন", "নিয়ম", "গল্প",
            "and", "for", "with", "from", "the", "flat", "vector", "2d", "how", "why", "what",
            "tips", "guide", "world", "new", "top", "best", "facts", "story", "life", "system"
        ).flatMap { raw ->
            val f = foldBengaliChars(raw)
            val step1 = stripBnSuffix(f)
            val n = if (step1.length >= 4 && step1.endsWith("ে")) step1.dropLast(1) else step1
            listOf(raw, f, n)
        }.toSet()
    }

    internal fun normalizeForIndex(raw: String): String {
        val cleaned = foldBengaliChars(raw)
        val step1 = stripBnSuffix(cleaned)
        return if (step1.length >= 4 && step1.endsWith("ে")) {
            step1.substring(0, step1.length - 1)
        } else {
            step1
        }
    }

    /**
     * Inverted keyword -> entries index built lazily once for O(1) storyboard matching across 132,000+ items.
     * Caps identical shared-keyword palette clones at 2 variants per seed via O(1) IdentityHashMap so
     * every distinct concept is 100% indexed while heap footprint and scoring speed stay ultra-fast on 1-2GB RAM devices.
     */
    val keywordIndex: Map<String, List<StickerCatalogEntry>> by lazy {
        val map = HashMap<String, ArrayList<StickerCatalogEntry>>(32_768)
        val seenKeysForEntry = HashSet<String>(24)
        val seedKwRefCounts = java.util.IdentityHashMap<List<String>, Int>(4_096)
        for (entry in allEntries) {
            if (entry.baseKind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD ||
                entry.badgeStyle == StickerBadgeStyle.SCENE_BACKDROP_TILE
            ) continue
            val kws = entry.keywords
            if (kws.isEmpty()) continue
            val sharedCount = seedKwRefCounts[kws] ?: 0
            if (sharedCount >= 2) continue
            seedKwRefCounts[kws] = sharedCount + 1
            seenKeysForEntry.clear()
            for (kw in kws) {
                val lower = foldBengaliChars(kw)
                if (lower.isEmpty()) continue
                seenKeysForEntry.add(lower)
                val step1 = stripBnSuffix(lower)
                val norm = if (step1.length >= 4 && step1.endsWith("ে")) {
                    step1.substring(0, step1.length - 1)
                } else {
                    step1
                }
                if (norm.length >= 2 && norm != lower) {
                    seenKeysForEntry.add(norm)
                }
                var start = 0
                val len = lower.length
                if (lower.indexOf(' ') >= 0) {
                    while (start < len) {
                        val sp = lower.indexOf(' ', start)
                        val end = if (sp < 0) len else sp
                        if (end > start) {
                            val part = lower.substring(start, end)
                            val pStep1 = stripBnSuffix(part)
                            val p = if (pStep1.length >= 4 && pStep1.endsWith("ে")) {
                                pStep1.substring(0, pStep1.length - 1)
                            } else {
                                pStep1
                            }
                            if (p.length >= 3 && p !in splitPhraseSkipTokens && part !in splitPhraseSkipTokens) {
                                seenKeysForEntry.add(p)
                            }
                        }
                        if (sp < 0) break
                        start = sp + 1
                    }
                }
            }
            for (key in seenKeysForEntry) {
                map.getOrPut(key) { ArrayList(4) }.add(entry)
            }
        }
        map
    }

    /**
     * Canonical multi-character (>= 5 chars) fallback index capped to max 1 per (baseKind, firstKeyword)
     * and max 16 per AnimatedStickerKind (~1,800 canonical entries instead of 79,000+ variants).
     */
    val compoundFallbackEntries: List<StickerCatalogEntry> by lazy {
        val seenSeedKeys = HashSet<Pair<AnimatedStickerKind, String>>(2_400)
        val perKindCounts = HashMap<AnimatedStickerKind, Int>(256)
        val result = ArrayList<StickerCatalogEntry>(2_200)
        for (entry in allEntries) {
            if (entry.baseKind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD ||
                entry.badgeStyle == StickerBadgeStyle.SCENE_BACKDROP_TILE ||
                entry.keywords.none { it.length >= 5 }
            ) continue
            val kindCount = perKindCounts[entry.baseKind] ?: 0
            if (kindCount >= 10) continue
            val firstKw = foldBengaliChars(entry.keywords.firstOrNull().orEmpty())
            if (seenSeedKeys.add(entry.baseKind to firstKw)) {
                perKindCounts[entry.baseKind] = kindCount + 1
                result.add(entry)
            }
        }
        result
    }

    fun findById(id: String): StickerCatalogEntry? {
        byIdMap[id]?.let { return it }
        val sbIdx = id.lastIndexOf("__sb")
        if (sbIdx > 0) {
            val baseId = id.substring(0, sbIdx)
            val slot = id.substring(sbIdx + 4).toIntOrNull() ?: return null
            val base = byIdMap[baseId] ?: return null
            return resolveStorybookVirtualResource(base, slot)
        }
        val vIdx = id.lastIndexOf("__v")
        if (vIdx > 0) {
            val baseId = id.substring(0, vIdx)
            val slot = id.substring(vIdx + 3).toIntOrNull() ?: return null
            val base = byIdMap[baseId] ?: return null
            return resolveVirtualResource(base, slot)
        }
        return null
    }

    fun defaultForKind(kind: AnimatedStickerKind): StickerCatalogEntry {
        return allEntries.firstOrNull { it.baseKind == kind }
            ?: StickerCatalogEntry(
                id = "kind_${kind.name.lowercase()}",
                title = kind.title,
                bnTitle = kind.bnTitle,
                category = kind.category,
                baseKind = kind,
                badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                keywords = kind.keywords
            )
    }
}
