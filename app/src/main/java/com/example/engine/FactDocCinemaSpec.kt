package com.example.engine

import com.example.model.AutoContentStyle
import com.example.model.StickerCatalogRegistry

/**
 * 18 sticker-free dark cinematic documentary motion-graphics archetypes
 * inspired by broadcast investigative explainers ("Fact-Doc Cinema").
 */
enum class FactDocSceneType(val bnLabel: String) {
    SATELLITE_MAP_RADAR("স্যাটেলাইট ম্যাপ ও রাডার"),
    JET_RUNWAY_XRAY_SCAN("যুদ্ধবিমান ও এক্স-রে বিশ্লেষণ"),
    QUAD_CAPABILITY_GRID("৪-পয়েন্ট তুলনা গ্রিড"),
    MONUMENT_FLAG_SEARCH("জাতীয় স্মৃতিস্তম্ভ ও পতাকা"),
    BLUEPRINT_PUPPET_CUT("নীলনকশা ও নিয়ন্ত্রণ"),
    TREATY_DOC_SIGN_CHAIN("চুক্তিপত্র ও নথি"),
    BARBED_WIRE_COUNT_GRID("সীমান্ত ও মানবসংখ্যা গ্রিড"),
    PODIUM_BRIEFING_BUBBLES("ব্রিফিং ও মন্তব্য বুদ্বুদ"),
    CAPITOL_BUILDING_STRINGS("ভবন ও ক্ষমতার সুতা"),
    CURTAIN_COVERT_HAND_HUD("পর্দার আড়ালের খেলা"),
    THREE_STEP_STRATEGY_CARDS("৩-ধাপের কৌশল কার্ড"),
    AIR_DEFENSE_INTERCEPT_ARC("এয়ার ডিফেন্স ইন্টারসেপ্ট"),
    QUOTE_CAUSE_METAPHOR("উক্তি ও প্রতীকী রূপান্তর"),
    SMALL_VS_GIANT_OPERATIONS("শক্তি তুলনা ও অভিযান"),
    DUAL_BEAMS_CLASH_ALARM("সংঘাত ও সতর্কবার্তা ম্যাপ"),
    HIGHWAY_INCIDENT_DIAGRAM("সড়ক দুর্ঘটনা ডায়াগ্রাম"),
    FIRE_CRIME_PROTEST_DIAGRAM("আগুন, অপরাধ ও বিক্ষোভ"),
    ECONOMY_PRICE_HOSPITAL_DATA("অর্থনীতি, স্বাস্থ্য ও প্রযুক্তি")
}

data class ParsedFactDocSpec(
    val type: FactDocSceneType,
    val subVariant: String,
    val chapterNo: String,
    val chapterTitle: String,
    val heroNumber: String,
    val pillPrimary: String,
    val pillSecondary: String,
    val headlineText: String,
    val coordTag: String,
    val countValue: Int
)

object FactDocCinemaCodec {
    const val PREFIX = "FDOC|"

    fun isFactDocSpec(raw: String): Boolean = raw.startsWith(PREFIX)

    fun encode(spec: ParsedFactDocSpec): String {
        fun clean(s: String): String = s.replace('|', ' ').replace('\n', ' ').trim()
        return buildString(160) {
            append(PREFIX)
            append(spec.type.name).append('|')
            append(clean(spec.subVariant)).append('|')
            append(clean(spec.chapterNo)).append('|')
            append(clean(spec.chapterTitle)).append('|')
            append(clean(spec.heroNumber)).append('|')
            append(clean(spec.pillPrimary)).append('|')
            append(clean(spec.pillSecondary)).append('|')
            append(clean(spec.headlineText)).append('|')
            append(clean(spec.coordTag)).append('|')
            append(spec.countValue.coerceIn(0, 999))
        }
    }

    fun decode(raw: String): ParsedFactDocSpec? {
        if (!raw.startsWith(PREFIX)) return null
        val p = raw.split('|')
        if (p.size < 11) return null
        val type = runCatching { FactDocSceneType.valueOf(p[1]) }.getOrNull() ?: return null
        return ParsedFactDocSpec(
            type = type,
            subVariant = p[2],
            chapterNo = p[3],
            chapterTitle = p[4],
            heroNumber = p[5],
            pillPrimary = p[6],
            pillSecondary = p[7],
            headlineText = p[8],
            coordTag = p[9],
            countValue = p[10].toIntOrNull() ?: 0
        )
    }
}

/**
 * Semantic scene planner for Fact-Doc Cinema mode (ZERO stickers):
 * - Auto-assigns numbered chapter headers (`01`, `02`, `03`...)
 * - Extracts exact script numbers, dates, locations, quotes & speakers
 * - Matches every beat of defense, geopolitics, crime, accident, fire,
 *   economy, politics, health, or tech news to an animated documentary scene
 * - Prevents consecutive duplicate scene-variant repeats
 */
object FactDocCinemaPlanner {

    private fun fold(raw: String): String = StickerCatalogRegistry.foldBengaliChars(raw)

    private fun toBnDigits(s: String): String = SvgVectorSceneRenderer.toBengaliDigits(s)

    private val numberUnitRegex = Regex(
        """([\d০-৯]+(?:\.[\d০-৯]+)?\+?)\s*(বছর|সাল|সালে|কিলোমিটার|কিমি|কোটি|লাখ|লক্ষ|হাজার|জন|শতাংশ|%|টাকা|ডলার|দোকান|টি|টা)?"""
    )

    private fun parseAsciiInt(rawDigits: String): Int {
        val sb = StringBuilder(rawDigits.length)
        for (ch in rawDigits) {
            when (ch) {
                in '0'..'9' -> sb.append(ch)
                in '০'..'৯' -> sb.append(('0'.code + (ch.code - '০'.code)).toChar())
            }
        }
        return sb.toString().toIntOrNull() ?: 0
    }

    private fun extractHeroNumberAndInt(beatText: String, parentText: String): Pair<String, Int> {
        val sources = listOf(beatText, parentText)
        for (src in sources) {
            val m = numberUnitRegex.find(src)
            if (m != null) {
                val num = m.groupValues[1]
                val unit = m.groupValues[2].trim()
                val intVal = parseAsciiInt(num)
                if (intVal > 0) {
                    val bnNum = toBnDigits(num)
                    val display = if (unit.isNotEmpty()) "$bnNum $unit" else bnNum
                    return display to intVal
                }
            }
        }
        val bnWords = mapOf(
            "পঞ্চাশ" to ("৫০" to 50),
            "আঠারো" to ("১৮" to 18),
            "চৌত্রিশ" to ("৩৪" to 34),
            "পঁচিশ" to ("২৫" to 25),
            "আড়াইশো" to ("২৫০+" to 250),
            "একাত্তর" to ("১৯৭১" to 1971),
            "বিশ" to ("২০" to 20),
            "দশ" to ("১০" to 10),
            "পাঁচ" to ("৫" to 5),
            "চার" to ("৪" to 4),
            "তিন" to ("৩" to 3),
            "দুই" to ("২" to 2)
        )
        val fBeat = fold(beatText)
        for ((w, pair) in bnWords) {
            if (fBeat.contains(fold(w))) return pair
        }
        return "" to 0
    }

    private fun extractShortPhrase(text: String, fallback: String, maxChars: Int = 34): String {
        val cleaned = text.replace(Regex("""\s+"""), " ").trim()
        if (cleaned.isEmpty()) return fallback
        if (cleaned.length <= maxChars) return cleaned
        val words = cleaned.split(' ').filter { it.isNotBlank() }
        val sb = StringBuilder()
        for (w in words) {
            if (sb.length + w.length + 1 > maxChars) break
            if (sb.isNotEmpty()) sb.append(' ')
            sb.append(w)
        }
        return sb.toString().ifBlank { cleaned.take(maxChars) }
    }

    private fun inferCoordTag(fBoth: String): String = when {
        fBoth.contains(fold("উত্তরা")) || fBoth.contains(fold("মাইলস্টোন")) -> "DHAKA • 23.875° N 90.391° E"
        fBoth.contains(fold("চট্টগ্রাম")) || fBoth.contains(fold("বন্দর")) -> "CHATTOGRAM • 22.330° N 91.812° E"
        fBoth.contains(fold("পার্বত্য")) || fBoth.contains(fold("পাহাড়")) || fBoth.contains(fold("মিজোরাম")) -> "CHT BORDER • 22.632° N 92.507° E"
        fBoth.contains(fold("ফারাক্কা")) || fBoth.contains(fold("পদ্মা")) || fBoth.contains(fold("তিস্তা")) -> "GANGES-PADMA • 24.805° N 87.934° E"
        fBoth.contains(fold("আফগানিস্তান")) -> "AFGHANISTAN • 33.939° N 67.709° E"
        fBoth.contains(fold("পাকিস্তান")) -> "SOUTH ASIA • 27.924° N 72.818° E"
        fBoth.contains(fold("চীন")) || fBoth.contains(fold("সিকিম")) || fBoth.contains(fold("অরুণাচল")) -> "HIMALAYA-BAY • 26.824° N 91.214° E"
        fBoth.contains(fold("সিলেট")) -> "SYLHET • 24.894° N 91.868° E"
        fBoth.contains(fold("সীমান্ত")) -> "BORDER SAT • 24.410° N 88.912° E"
        else -> "BANGLADESH • 23.810° N 90.412° E"
    }

    private fun inferChapterTheme(fText: String, style: AutoContentStyle): String = when {
        listOf("অরক্ষিত আকাশ", "আকাশ পাহারা", "মিগ-২৯", "এয়ার ডিফেন্স নেই").any { fText.contains(fold(it)) } -> "অরক্ষিত আকাশ"
        listOf("সাহায্যের হিসাব", "একাত্তর", "মৈত্রী চুক্তি", "ফারাক্কা", "তিস্তা", "ট্রানজিট").any { fText.contains(fold(it)) } -> "সাহায্যের হিসাব"
        listOf("কাঁটাতার", "বিএসএফ", "ব্রিফিং রুম", "মাতব্বরি", "প্রাদেশিক").any { fText.contains(fold(it)) } -> "সীমান্ত ও মাতব্বরি"
        listOf("পাহাড়", "পার্বত্য", "মিজোরাম", "আরাকান", "চট্টগ্রাম", "চীন", "সিকিম").any { fText.contains(fold(it)) } -> "পাহাড়ের খেলা"
        listOf("ঘোষণা আসে", "আগ্রহপত্র", "খসড়া", "ইঞ্জিন", "এফ-৭", "জে-১০সি").any { fText.contains(fold(it)) } -> "ঘোষণা আছে, বিমান নেই"
        listOf("ভুট্টো", "ঘাস খেয়ে", "সার্বভৌমত্ব", "যেকোনো মুহূর্তে").any { fText.contains(fold(it)) } -> "ঘাস খেয়ে বোমা"
        listOf("এইচকিউ-৯", "hq-9", "ইউরোফাইটার", "টাইফুন", "২৫০", "আড়াইশো").any { fText.contains(fold(it)) } -> "আকাশের ঢাল"
        listOf("আফগানিস্তান", "ভয়", "খালিদ", "আত্মসমর্পণ", "প্রতিপক্ষ").any { fText.contains(fold(it)) } -> "ভয় কিসের?"
        listOf("স্বাধীন সার্বভৌম", "১৮ কোটি", "সর্বাত্মক অভিযান", "এই আকাশ আমাদের").any { fText.contains(fold(it)) } -> "সার্বভৌম বাংলাদেশ"
        listOf("সংঘর্ষ", "দুর্ঘটনা", "বাস", "ট্রাক", "পিকআপ", "লরি").any { fText.contains(fold(it)) } -> "দুর্ঘটনার বিবরণ"
        listOf("অগ্নিকাণ্ড", "আগুন", "শর্টসার্কিট", "বিস্ফোরণ").any { fText.contains(fold(it)) } -> "অগ্নিকাণ্ড ও ক্ষতি"
        listOf("হত্যা", "খুন", "পিবিআই", "গ্রেপ্তার", "মামলা", "তদন্ত").any { fText.contains(fold(it)) } -> "অপরাধ ও তদন্ত"
        listOf("বিক্ষোভ", "টিয়ারশেল", "ককটেল", "নির্বাচন", "সংসদ").any { fText.contains(fold(it)) } -> "মাঠের রাজনীতি"
        listOf("দাম", "বাজার", "অর্থনীতি", "ব্যাংক", "শেয়ার", "মাশুল", "টাকা").any { fText.contains(fold(it)) } -> "অর্থনীতি বিশ্লেষণ"
        listOf("হাসপাতাল", "রোগী", "চিকিৎসা", "ডেঙ্গু", "ডাক্তার").any { fText.contains(fold(it)) } -> "স্বাস্থ্য ও চিকিৎসা"
        listOf("সাইবার", "এআই", "হ্যাক", "ডিজিটাল", "প্রযুক্তি").any { fText.contains(fold(it)) } -> "প্রযুক্তি ও নিরাপত্তা"
        else -> when (style) {
            AutoContentStyle.ACCIDENT_DISASTER -> "দুর্ঘটনা ও উদ্ধার"
            AutoContentStyle.CRIME_INVESTIGATION -> "অপরাধ ও তদন্ত"
            AutoContentStyle.POLITICS_DIPLOMACY -> "রাজনীতি ও কূটনীতি"
            AutoContentStyle.ECONOMY_TECH -> "অর্থনীতি ও প্রযুক্তি"
            AutoContentStyle.DEFENSE_GEO_2D, AutoContentStyle.WAR_CONFLICT -> "প্রতিরক্ষা বিশ্লেষণ"
            else -> "তথ্যভিত্তিক বিশ্লেষণ"
        }
    }

    /**
     * Plans a complete sequence of non-repeating Fact-Doc Cinema scenes for all beats.
     */
    fun planScenesForBeats(
        beats: List<Pair<String, String>>, // (beatText, parentCueText)
        style: AutoContentStyle
    ): List<String> {
        if (beats.isEmpty()) return emptyList()
        val result = ArrayList<String>(beats.size)
        var lastTypeKey = ""
        var currentChapterIdx = 1
        var currentChapterTitle = ""

        beats.forEachIndexed { idx, (beatText, parentText) ->
            val fBeat = fold(beatText)
            val fParent = fold(parentText)
            val fBoth = "$fBeat $fParent"

            val detectedTheme = inferChapterTheme(fBoth, style)
            if (idx == 0) {
                currentChapterTitle = detectedTheme
            } else if (detectedTheme != currentChapterTitle && idx % 2 == 0) {
                currentChapterIdx = (currentChapterIdx + 1).coerceAtMost(12)
                currentChapterTitle = detectedTheme
            }
            val chapterNoStr = currentChapterIdx.toString().padStart(2, '0')
            val rawSpec = matchSingleBeat(
                beatText = beatText,
                parentText = parentText,
                fBeat = fBeat,
                fParent = fParent,
                fBoth = fBoth,
                chapterNo = chapterNoStr,
                chapterTitle = currentChapterTitle,
                beatIndex = idx,
                lastTypeKey = lastTypeKey
            )
            val spec = diversifyConsecutiveVariant(rawSpec, lastTypeKey, idx)
            lastTypeKey = "${spec.type.name}:${spec.subVariant}"
            result.add(FactDocCinemaCodec.encode(spec))
        }
        return result
    }

    private fun diversifyConsecutiveVariant(
        spec: ParsedFactDocSpec,
        lastTypeKey: String,
        beatIndex: Int
    ): ParsedFactDocSpec {
        val currentKey = "${spec.type.name}:${spec.subVariant}"
        if (currentKey != lastTypeKey) return spec
        val alternates = when (spec.type) {
            FactDocSceneType.SATELLITE_MAP_RADAR -> listOf("BD_RADAR_SWEEP", "RANGE_250KM", "WATCH_EYE", "POPULATION_18CR", "ARMS_ROUTE")
            FactDocSceneType.JET_RUNWAY_XRAY_SCAN -> listOf("JET_RUNWAY_SPOTLIGHT", "JET_XRAY", "JET_BLUEPRINT", "JET_FORMATION_GAUGE")
            FactDocSceneType.QUAD_CAPABILITY_GRID -> listOf("DEFENSE_NEGATED", "NEWS_CHECKLIST", "CAPABILITY_MATRIX")
            FactDocSceneType.MONUMENT_FLAG_SEARCH -> listOf("SHAHEED_MINAR_SCAN", "HEROES_1971", "SUNRISE_PRIDE")
            FactDocSceneType.BLUEPRINT_PUPPET_CUT -> listOf("PUPPET_STRINGS", "SCISSORS_CUT")
            FactDocSceneType.TREATY_DOC_SIGN_CHAIN -> listOf("TREATY_CHAIN", "SURRENDER_TABLE", "SOVEREIGN_DECISION")
            FactDocSceneType.BARBED_WIRE_COUNT_GRID -> listOf("BORDER_FENCE", "VICTIM_GRID")
            FactDocSceneType.PODIUM_BRIEFING_BUBBLES -> listOf("BRIEFING_PODIUM", "HOURGLASS_WAIT")
            FactDocSceneType.CAPITOL_BUILDING_STRINGS -> listOf("CONTROL_STRING", "INSTITUTION_CLEAN")
            FactDocSceneType.CURTAIN_COVERT_HAND_HUD -> listOf("COVERT_HAND_LOCK", "SHADOW_BLOCK")
            FactDocSceneType.THREE_STEP_STRATEGY_CARDS -> listOf("HILL_3STEP", "GENERAL_3STEP")
            FactDocSceneType.AIR_DEFENSE_INTERCEPT_ARC -> listOf("SAM_INTERCEPT", "RADAR_RANGE_LOCK")
            FactDocSceneType.QUOTE_CAUSE_METAPHOR -> listOf("GRASS_TO_ATOM", "SWORD_SUN_MOON", "SAND_HOURGLASS", "BOLD_QUESTION")
            FactDocSceneType.SMALL_VS_GIANT_OPERATIONS -> listOf("DAVID_GIANT", "QUESTION_MARKS", "HILL_OPERATION")
            FactDocSceneType.DUAL_BEAMS_CLASH_ALARM -> listOf("DUAL_BEAMS_MAP", "CLOCK_CALENDAR_ALERT")
            FactDocSceneType.HIGHWAY_INCIDENT_DIAGRAM -> listOf("${spec.subVariant}_CLOSEUP", "${spec.subVariant}_WIDE")
            FactDocSceneType.FIRE_CRIME_PROTEST_DIAGRAM -> listOf("FIRE_BLAZE", "CRIME_FORENSIC", "PROTEST_CLASH")
            FactDocSceneType.ECONOMY_PRICE_HOSPITAL_DATA -> listOf("TRADE_SCALE", "HOSPITAL_ECG", "CYBER_SHIELD", "MARKET_TREND")
        }
        val nextVariant = alternates.firstOrNull { it != spec.subVariant }
            ?: "${spec.subVariant}_ALT_${beatIndex % 3}"
        return spec.copy(subVariant = nextVariant)
    }

    fun matchSingleBeatForTest(
        beatText: String,
        parentCueText: String = beatText,
        style: AutoContentStyle = AutoContentStyle.DEFENSE_GEO_2D
    ): ParsedFactDocSpec {
        val fBeat = fold(beatText)
        val fParent = fold(parentCueText)
        val fBoth = "$fBeat $fParent"
        return matchSingleBeat(
            beatText = beatText,
            parentText = parentCueText,
            fBeat = fBeat,
            fParent = fParent,
            fBoth = fBoth,
            chapterNo = "01",
            chapterTitle = inferChapterTheme(fBoth, style),
            beatIndex = 0,
            lastTypeKey = ""
        )
    }

    private fun matchSingleBeat(
        beatText: String,
        parentText: String,
        fBeat: String,
        fParent: String,
        fBoth: String,
        chapterNo: String,
        chapterTitle: String,
        beatIndex: Int,
        lastTypeKey: String
    ): ParsedFactDocSpec {
        val (heroNum, intVal) = extractHeroNumberAndInt(beatText, parentText)
        val coord = inferCoordTag(fBoth)
        val shortHeadline = extractShortPhrase(beatText, chapterTitle, maxChars = 36)
        val casualtyStat = EventReenactmentMatcher.extractCasualtyOrStatBadge(beatText, parentText)

        fun hasAny(src: String, vararg kws: String): Boolean = kws.any { src.contains(fold(it)) }

        // 1. AIR DEFENSE / SAM INTERCEPT (HQ-9, 250km, air defense firing)
        if (hasAny(fBoth, "hq-9", "এইচকিউ", "দূরপাল্লার এয়ার ডিফেন্স", "আকাশেই ধ্বংস", "শত্রুর বিমান", "ক্ষেপণাস্ত্র প্রতিরক্ষা", "air defense missile") &&
            !hasAny(fBeat, "এয়ার ডিফেন্স নেই", "কৌশলগত জায়গায়")
        ) {
            val rangeStr = if (heroNum.isNotBlank()) heroNum else "২৫০+ কিলোমিটার"
            return ParsedFactDocSpec(
                type = FactDocSceneType.AIR_DEFENSE_INTERCEPT_ARC,
                subVariant = "SAM_INTERCEPT",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = rangeStr,
                pillPrimary = if (hasAny(fBoth, "hq-9", "এইচকিউ")) "চীনের তৈরি HQ-9" else "দূরপাল্লার এয়ার ডিফেন্স",
                pillSecondary = "আকাশেই ধ্বংস",
                headlineText = shortHeadline,
                coordTag = coord,
                countValue = if (intVal > 0) intVal else 250
            )
        }

        // 2. QUAD 2x2 CAPABILITY / COMPARISON CHECKLIST GRID ("নেই... নেই... নেই..." or 4-factor checklist)
        val repeatedNegHits = Regex("নেই|নাই|অভাব|ছাড়া|বন্ধ|সংকট").findAll(fBeat).count()
        if (hasAny(fBoth, "এয়ার ডিফেন্স নেই", "সামরিক স্যাটেলাইট", "পারমাণবিক অস্ত্র", "সামরিক জোট", "চারটি খাত", "৪টি কারণ", "অস্ত্র নেই") ||
            (repeatedNegHits >= 2 && hasAny(fBoth, "ফাইটার", "মিসাইল", "রাডার", "সিস্টেম", "স্যাটেলাইট", "পারমাণবিক", "জোট", "ডিফেন্স", "ব্যবস্থা", "সুবিধা"))
        ) {
            val isDefense = hasAny(fBoth, "এয়ার ডিফেন্স", "স্যাটেলাইট", "পারমাণবিক", "সামরিক", "ফাইটার", "মিসাইল", "রাডার")
            return ParsedFactDocSpec(
                type = FactDocSceneType.QUAD_CAPABILITY_GRID,
                subVariant = if (isDefense) "DEFENSE_NEGATED" else "NEWS_CHECKLIST",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = if (isDefense) "শক্তিশালী ব্যবস্থা নেই" else "মূল সীমাবদ্ধতা",
                pillSecondary = if (isDefense) "৪টি প্রতিরক্ষা ঘাটতি" else "তুলনামূলক চিত্র",
                headlineText = shortHeadline,
                coordTag = coord,
                countValue = 4
            )
        }

        // 3. BARBED WIRE + HUMAN COUNT GRID (border killings, 34 Bangladeshis, casualty/victim count grid)
        if (hasAny(fBoth, "কাঁটাতার", "ফেলানি", "বিএসএফ", "সীমান্ত হত্যা", "প্রাণ গেছে", "জন বাংলাদেশি") ||
            (hasAny(fBeat, "নিহত", "প্রাণ", "আটক", "গ্রেপ্তার", "ভুক্তভোগী", "আক্রান্ত") && intVal in 6..80 && !hasAny(fBoth, "বাস", "ট্রাক", "পিকআপ", "উড়োজাহাজ"))
        ) {
            val cnt = when {
                intVal in 1..60 -> intVal
                hasAny(fBoth, "৩৪") -> 34
                else -> 24
            }
            val isBorder = hasAny(fBoth, "কাঁটাতার", "ফেলানি", "বিএসএফ", "সীমান্ত")
            return ParsedFactDocSpec(
                type = FactDocSceneType.BARBED_WIRE_COUNT_GRID,
                subVariant = if (isBorder) "BORDER_FENCE" else "VICTIM_GRID",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = toBnDigits(cnt.toString()),
                pillPrimary = if (isBorder) "কাঁটাতার ও সীমান্ত" else (casualtyStat.ifBlank { "ক্ষতিগ্রস্ত সংখ্যা" }),
                pillSecondary = if (isBorder) "বিএসএফের হাতে প্রাণ" else shortHeadline.take(22),
                headlineText = if (isBorder) "${toBnDigits(cnt.toString())} জন বাংলাদেশি" else "${toBnDigits(cnt.toString())} জন",
                coordTag = coord,
                countValue = cnt
            )
        }

        // 4. ROAD VEHICLE COLLISION DIAGRAM (Bus, Pickup, Truck/Lorry, Auto, Bike crash)
        if (hasAny(fBoth, "সংঘর্ষ", "সড়ক দুর্ঘটনা", "চাপায়", "ধাক্কা", "উল্টে", "বাস ও পিকআপ", "ট্রাক পিকআপ", "collision", "highway crash") &&
            hasAny(fBoth, "বাস", "ট্রাক", "লরি", "পিকআপ", "অটোরিকশা", "সিএনজি", "মোটরসাইকেল", "গাড়ি", "bus", "truck", "pickup")
        ) {
            val (vA, vB) = EventReenactmentMatcher.detectVehiclePair(fBoth)
            return ParsedFactDocSpec(
                type = FactDocSceneType.HIGHWAY_INCIDENT_DIAGRAM,
                subVariant = "${vA.name}_${vB.name}",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = casualtyStat.ifBlank { heroNum },
                pillPrimary = "${vA.bnLabel} বনাম ${vB.bnLabel}",
                pillSecondary = casualtyStat.ifBlank { "সড়ক দুর্ঘটনা" },
                headlineText = shortHeadline,
                coordTag = "HIGHWAY INCIDENT • LIVE DIAGRAM",
                countValue = intVal
            )
        }

        // 5. FIRE, CRIME FORENSICS, PROTEST CLASH (Non-military everyday breaking events)
        if (hasAny(fBeat, "অগ্নিকাণ্ড", "আগুন", "শর্টসার্কিট", "পুড়ে", "পেট্রোল", "ফায়ার সার্ভিস", "দগ্ধ") &&
            !hasAny(fBoth, "পাহাড় অস্থির", "কৌশল")
        ) {
            return ParsedFactDocSpec(
                type = FactDocSceneType.FIRE_CRIME_PROTEST_DIAGRAM,
                subVariant = "FIRE_BLAZE",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = casualtyStat.ifBlank { heroNum },
                pillPrimary = "শর্টসার্কিট ও অগ্নিকাণ্ড",
                pillSecondary = casualtyStat.ifBlank { "ফায়ার সার্ভিস উদ্ধার" },
                headlineText = shortHeadline,
                coordTag = "FIRE INCIDENT • THERMAL SCAN",
                countValue = intVal
            )
        }
        if (hasAny(fBeat, "ছুরিকাঘাত", "হত্যাকাণ্ড", "খুন", "ময়নাতদন্ত", "পিবিআই", "ডাকাতি", "ছিনতাই", "অপহরণ", "লাশ উদ্ধার", "মরদেহ", "গ্রেপ্তার", "আসামি") &&
            !hasAny(fBoth, "বিএসএফ", "সশস্ত্র গোষ্ঠী")
        ) {
            return ParsedFactDocSpec(
                type = FactDocSceneType.FIRE_CRIME_PROTEST_DIAGRAM,
                subVariant = "CRIME_FORENSIC",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = casualtyStat.ifBlank { heroNum },
                pillPrimary = "ক্রাইম সিন ও তদন্ত",
                pillSecondary = casualtyStat.ifBlank { "আলামত ও গ্রেপ্তার" },
                headlineText = shortHeadline,
                coordTag = "INVESTIGATION • EVIDENCE HUD",
                countValue = intVal
            )
        }
        if (hasAny(fBeat, "ককটেল", "টিয়ারশেল", "ধাওয়া-পাল্টা", "বিক্ষোভ", "মিছিল", "অবরোধ", "হরতাল", "ভাঙচুর", "ইটপাটকেল")) {
            return ParsedFactDocSpec(
                type = FactDocSceneType.FIRE_CRIME_PROTEST_DIAGRAM,
                subVariant = "PROTEST_CLASH",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = casualtyStat.ifBlank { heroNum },
                pillPrimary = "সড়কে বিক্ষোভ ও সংঘর্ষ",
                pillSecondary = casualtyStat.ifBlank { "টিয়ারশেল ও ধাওয়া-পাল্টা" },
                headlineText = shortHeadline,
                coordTag = "FIELD REPORT • CROWD ALERT",
                countValue = intVal
            )
        }

        // 6. JET / AIRCRAFT RUNWAY, X-RAY ENGINE, BLUEPRINT, FORMATION + GAUGE
        if (hasAny(fBoth, "মিগ-২৯", "মিগ", "যুদ্ধবিমান", "জে-১০সি", "ইউরোফাইটার", "টাইফুন", "এফ-৭", "আকাশপথের শক্তি", "অত্যাধুনিক যুদ্ধবিমান", "বিমান বিধ্বস্ত", "উড়োজাহাজ") &&
            !hasAny(fBeat, "মাইলস্টোন", "আফগানিস্তান")
        ) {
            val variant = when {
                hasAny(fBoth, "ইঞ্জিন", "অচল", "ত্রুটি", "মেরামত") -> "JET_XRAY"
                hasAny(fBoth, "ঘোষণা আসে", "কেনা হবে", "আকাশে ওড়ে না", "আগ্রহপত্র") -> "JET_BLUEPRINT"
                hasAny(fBoth, "আকাশপথের শক্তি", "বাড়াতে হবে", "স্কোয়াড্রন") -> "JET_GAUGE"
                hasAny(fBoth, "ইউরোফাইটার", "টাইফুন") -> "JET_DUAL_COMPARE"
                hasAny(fBoth, "জে-১০সি", "উদ্বিগ্ন") -> "JET_FLYING_ALERT"
                else -> "JET_SPOTLIGHT"
            }
            val pill1 = when {
                hasAny(fBoth, "মিগ") -> "মান্ধাতা আমলের মিগ-২৯"
                hasAny(fBoth, "জে-১০সি") -> "চীনের জে-১০সি"
                hasAny(fBoth, "ইউরোফাইটার", "টাইফুন") -> "ইউরোফাইটার ও জে-১০সি"
                else -> "অত্যাধুনিক যুদ্ধবিমান"
            }
            val pill2 = when (variant) {
                "JET_XRAY" -> "ইঞ্জিনের বড় অংশ অচল"
                "JET_BLUEPRINT" -> "ঘোষণা আছে, বিমান নেই"
                "JET_GAUGE" -> "আকাশপথে শক্তি বাড়াতে হবে"
                "JET_FLYING_ALERT" -> "উদ্বিগ্ন প্রতিবেশী"
                else -> "অবসরে যাচ্ছে"
            }
            return ParsedFactDocSpec(
                type = FactDocSceneType.JET_RUNWAY_XRAY_SCAN,
                subVariant = variant,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = pill1,
                pillSecondary = pill2,
                headlineText = shortHeadline,
                coordTag = "AIRSPACE • FLEET ANALYSIS",
                countValue = intVal
            )
        }

        // 7. BLUEPRINT PUPPET STRINGS / SCISSORS CUT ("নীলনকশা", "কলকাঠি", "সুতো টানছে", "খেলার দিন শেষ")
        if (hasAny(fBoth, "নীলনকশা", "কলকাঠি", "সুতো টানছে", "সুতা টানছে", "খেলার দিন শেষ", "পুতুল", "ইশারায়")) {
            val isCut = hasAny(fBoth, "দিন শেষ", "কেটে", "মুক্ত", "ইশারায় না")
            return ParsedFactDocSpec(
                type = FactDocSceneType.BLUEPRINT_PUPPET_CUT,
                subVariant = if (isCut) "SCISSORS_CUT" else "PUPPET_STRINGS",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = if (isCut) "সীমান্তের ওপারের সুতা" else "কলকাঠি নিজেদের হাতে",
                pillSecondary = if (isCut) "খেলার দিন শেষ" else "নীলনকশা",
                headlineText = shortHeadline,
                coordTag = "STRATEGIC BLUEPRINT",
                countValue = intVal
            )
        }

        // 8. DOCUMENT / TREATY / SIGNING / CHAINS / SURRENDER TABLE / SOVEREIGN DECISION
        if (hasAny(fBoth, "মৈত্রী চুক্তি", "গোলামির চুক্তি", "আগ্রহপত্র", "খসড়া চুক্তি", "আত্মসমর্পণ", "প্রতিটা সিদ্ধান্ত", "রায়ে", "আদালতের রায়", "দলিল", "প্রজ্ঞাপন", "বাজেট পাস")) {
            val variant = when {
                hasAny(fBoth, "আত্মসমর্পণ", "লজ্জা", "অন্যায়ের মাসুল") -> "SURRENDER_TABLE"
                hasAny(fBoth, "গোলামির", "মৈত্রী", "১৯৭২", "শিকল") -> "TREATY_CHAIN"
                hasAny(fBoth, "খসড়া", "আগ্রহপত্র") -> "DUAL_DOCS"
                else -> "SOVEREIGN_DECISION"
            }
            val titleDoc = when (variant) {
                "SURRENDER_TABLE" -> "আত্মসমর্পণ"
                "TREATY_CHAIN" -> "মৈত্রী চুক্তি ১৯৭২"
                "DUAL_DOCS" -> "আগ্রহপত্র ও চুক্তি"
                else -> "সিদ্ধান্ত"
            }
            val stampPill = when (variant) {
                "SURRENDER_TABLE" -> "আত্মসমর্পণের লজ্জা!"
                "TREATY_CHAIN" -> "“গোলামির চুক্তি”"
                "DUAL_DOCS" -> "খসড়া চুক্তি সই"
                else -> "এই মাটিতে বসেই"
            }
            return ParsedFactDocSpec(
                type = FactDocSceneType.TREATY_DOC_SIGN_CHAIN,
                subVariant = variant,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = if (heroNum.isNotBlank()) heroNum else "১৯৭২",
                pillPrimary = titleDoc,
                pillSecondary = stampPill,
                headlineText = shortHeadline,
                coordTag = "ARCHIVE DOCUMENT",
                countValue = intVal
            )
        }

        // 9. SHADOW CURTAIN COVERT HAND HUD ("গোপন আনুকূল্য", "অদৃশ্য শক্তি", "আটকে দেয়", "পর্দার আড়ালে")
        if (hasAny(fBoth, "গোপন আনুকূল্য", "অদৃশ্য শক্তি", "বারবার আটকে", "পর্দার আড়ালে", "ষড়যন্ত্র", "ছবিটা পরিষ্কার", "সিন্ডিকেটের হাত", "গোপন হাত")) {
            val isBlocking = hasAny(fBoth, "অদৃশ্য শক্তি", "বারবার আটকে", "হাত")
            return ParsedFactDocSpec(
                type = FactDocSceneType.CURTAIN_COVERT_HAND_HUD,
                subVariant = if (isBlocking) "BLOCKING_HAND" else "CURTAIN_ENVELOPE",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = if (isBlocking) "অদৃশ্য শক্তি?" else "গোপন আনুকূল্য?",
                pillSecondary = if (isBlocking) "আটকে দেওয়া হচ্ছে" else "ছবিটা পরিষ্কার",
                headlineText = shortHeadline,
                coordTag = "INTEL BRIEFING",
                countValue = intVal
            )
        }

        // 10. THREE-STEP STRATEGY CARDS ("পাহাড়কে অস্থির রাখো", "সেনাবাহিনীকে ব্যস্ত", "বিচ্ছিন্ন করো", or numbered steps)
        if (hasAny(fBoth, "অস্থির রাখো", "ব্যস্ত রাখো", "তারপর বিচ্ছিন্ন", "তিন ধাপে", "৩টি ধাপ", "তিনটি কারণ", "প্রথমত", "কৌশলগত ধাপ")) {
            return ParsedFactDocSpec(
                type = FactDocSceneType.THREE_STEP_STRATEGY_CARDS,
                subVariant = if (hasAny(fBoth, "পাহাড়", "সেনা", "বিচ্ছিন্ন")) "HILL_3STEP" else "GENERAL_3STEP",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = "৩",
                pillPrimary = if (hasAny(fBoth, "পাহাড়")) "পাহাড় অস্থির রাখো" else "ধাপ ১ • প্রেক্ষাপট",
                pillSecondary = if (hasAny(fBoth, "পাহাড়")) "সেনাবাহিনী ব্যস্ত • বিচ্ছিন্ন" else "ধাপ ২ ও ৩ • ফলাফল",
                headlineText = shortHeadline,
                coordTag = "3-PHASE ANALYSIS",
                countValue = 3
            )
        }

        // 11. PODIUM BRIEFING / ANNOUNCEMENT SPEECH BUBBLES ("ব্রিফিং", "মাতব্বরি", "অপেক্ষা করেছি", "সংবাদ সম্মেলন")
        if (hasAny(fBoth, "ব্রিফিং", "ব্রিফিং রুম", "মাতব্বরি", "ভেসে আসে", "অপেক্ষা করেছি", "আশ্বাস শুনেছি", "মাথা নিচু", "সংবাদ সম্মেলন", "প্রেস ব্রিফিং")) {
            val isWaitHourglass = hasAny(fBoth, "অপেক্ষা", "আশ্বাস", "মাথা নিচু")
            return ParsedFactDocSpec(
                type = FactDocSceneType.PODIUM_BRIEFING_BUBBLES,
                subVariant = if (isWaitHourglass) "HOURGLASS_WAIT" else "BRIEFING_PODIUM",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = if (heroNum.isNotBlank()) heroNum else if (isWaitHourglass) "৫০ বছর" else "",
                pillPrimary = if (isWaitHourglass) "৫০ বছর অপেক্ষা" else "ব্রিফিং রুম",
                pillSecondary = if (isWaitHourglass) "ঘোষণা... আশ্বাস..." else "বাংলাদেশ নিয়ে মন্তব্য",
                headlineText = shortHeadline,
                coordTag = "PRESS & BRIEFING",
                countValue = intVal
            )
        }

        // 12. CAPITOL / SECRETARIAT / INSTITUTION BUILDING WITH STRINGS ("রাজধানী", "প্রাদেশিক দপ্তর", "সচিবালয়", "সংসদ", "ক্যাপিটল")
        if (hasAny(fBoth, "স্বাধীন দেশের রাজধানী", "প্রাদেশিক দপ্তর", "দিল্লির সুতা", "সচিবালয়", "সংসদ ভবন", "মন্ত্রণালয়", "হাইকোর্ট ভবন", "ক্যাপিটল")) {
            return ParsedFactDocSpec(
                type = FactDocSceneType.CAPITOL_BUILDING_STRINGS,
                subVariant = if (hasAny(fBoth, "প্রাদেশিক", "সুতা", "দিল্লি", "বিদেশি")) "CONTROL_STRING" else "INSTITUTION_CLEAN",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = if (hasAny(fBoth, "ঢাকা", "রাজধানী")) "স্বাধীন দেশের রাজধানী" else "রাষ্ট্রীয় প্রতিষ্ঠান",
                pillSecondary = if (hasAny(fBoth, "প্রাদেশিক")) "প্রাদেশিক দপ্তর?" else shortHeadline.take(22),
                headlineText = shortHeadline,
                coordTag = coord,
                countValue = intVal
            )
        }

        // 13. MONUMENT / SHAHEED MINAR / 1971 HEROES / SUNRISE FLAG ("লাখো শহীদের", "স্বাধীনতা এসেছে", "লুঙ্গি পরা কৃষক", "আকাশের দিকে তাকিয়ে")
        if (hasAny(fBoth, "শহীদের রক্ত", "শহীদ মিনার", "প্রকাশ্য সত্য", "লুঙ্গি পরা কৃষক", "ছাত্রের সাহসে", "এই আকাশ আমাদের", "এই পাহাড় আমাদের", "স্বাধীনতা এসেছে")) {
            val variant = when {
                hasAny(fBoth, "কৃষক", "ছাত্রের সাহস", "আধুনিক অস্ত্র ছাড়াই") -> "HEROES_1971"
                hasAny(fBoth, "এই আকাশ আমাদের", "এবার সময় এসেছে", "আকাশের দিকে") -> "SUNRISE_PRIDE"
                else -> "SHAHEED_MINAR_SCAN"
            }
            return ParsedFactDocSpec(
                type = FactDocSceneType.MONUMENT_FLAG_SEARCH,
                subVariant = variant,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = if (variant == "HEROES_1971") "১৯৭১" else heroNum,
                pillPrimary = when (variant) {
                    "HEROES_1971" -> "আধুনিক অস্ত্র ছাড়াই"
                    "SUNRISE_PRIDE" -> "এই আকাশ আমাদের"
                    else -> "লাখো শহীদের রক্তে"
                },
                pillSecondary = when (variant) {
                    "HEROES_1971" -> "কৃষক ও ছাত্রের সাহস"
                    "SUNRISE_PRIDE" -> "এই পাহাড় আমাদের"
                    else -> "প্রকাশ্য সত্য"
                },
                headlineText = shortHeadline,
                coordTag = "NATIONAL ARCHIVE",
                countValue = intVal
            )
        }

        // 14. QUOTE CARD + VISUAL METAPHOR ("ভুট্টো বলেছিলেন", "ঘাস খেয়ে", "খালিদ বিন ওয়ালিদ", "দিনে কিংবা রাতে", "মৃত্যু একমাত্র")
        if (hasAny(fBoth, "ভুট্টো", "ঘাস খেয়ে", "খালিদ বিন", "যুদ্ধক্ষেত্রে", "দিনে কিংবা রাতে", "নির্ধারিত সময়েই", "তাহলে এত ভয়")) {
            val variant = when {
                hasAny(fBoth, "ভুট্টো", "ঘাস খেয়ে") -> "GRASS_TO_ATOM"
                hasAny(fBoth, "দিনে কিংবা রাতে", "মৃত্যুকে খুঁজেছি", "খালিদ") -> "SWORD_SUN_MOON"
                hasAny(fBoth, "নির্ধারিত সময়", "আল্লাহ তাআলা") -> "SAND_HOURGLASS"
                else -> "BOLD_QUESTION"
            }
            val speaker = when {
                hasAny(fBoth, "ভুট্টো") -> "— ভুট্টো"
                hasAny(fBoth, "খালিদ") -> "— খালিদ বিন ওয়ালিদ (রা.)"
                else -> "— ঐতিহাসিক উক্তি"
            }
            return ParsedFactDocSpec(
                type = FactDocSceneType.QUOTE_CAUSE_METAPHOR,
                subVariant = variant,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = speaker,
                pillSecondary = if (variant == "GRASS_TO_ATOM") "ঘাস খেয়ে → তবু বোমা" else if (variant == "SWORD_SUN_MOON") "দিনে • রাতে" else "সাহস ও দৃঢ়তা",
                headlineText = shortHeadline,
                coordTag = "EDITORIAL QUOTE",
                countValue = intVal
            )
        }

        // 15. DAVID VS GOLIATH / FEAR QUESTION / HILL OPERATION ("প্রতিপক্ষ অনেক বড়", "ডেভিড", "গোলিয়াথ", "ভয় পাই কিনা", "সর্বাত্মক অভিযান")
        if (hasAny(fBoth, "প্রতিপক্ষ অনেক বড়", "ডেভিড", "গোলিয়াথ", "ছোট বনাম বড়", "অসম লড়াই", "ভয় পাই কিনা", "ভয় পাই", "সর্বাত্মক অভিযান", "সশস্ত্র গোষ্ঠীগুলো", "মাথা উঁচু করে")) {
            val variant = when {
                hasAny(fBoth, "সর্বাত্মক অভিযান", "সশস্ত্র গোষ্ঠী", "মাথা উঁচু") -> "HILL_OPERATION"
                hasAny(fBoth, "ভয় পাই") -> "QUESTION_MARKS"
                else -> "DAVID_GIANT"
            }
            return ParsedFactDocSpec(
                type = FactDocSceneType.SMALL_VS_GIANT_OPERATIONS,
                subVariant = variant,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = when (variant) {
                    "HILL_OPERATION" -> "পাহাড়ে সর্বাত্মক অভিযান"
                    "QUESTION_MARKS" -> "আমরা কি ভয় পাই?"
                    else -> "প্রতিপক্ষ অনেক বড়?"
                },
                pillSecondary = when (variant) {
                    "HILL_OPERATION" -> "আর মাথা উঁচু নয়"
                    "QUESTION_MARKS" -> "সাহসের জবাব"
                    else -> "আত্মবিশ্বাস বনাম শক্তি"
                },
                headlineText = shortHeadline,
                coordTag = "TACTICAL SCENE",
                countValue = intVal
            )
        }

        // 16. DUAL BEAMS CLASH / SOVEREIGNTY ALARM ("অন্যের যুদ্ধের ময়দান", "যেকোনো দিন যেকোনো মুহূর্তে", "সার্বভৌমত্বে আঘাত", "মুখোমুখি সংঘাত", "অ্যালার্ম")
        if (hasAny(fBoth, "অন্যের যুদ্ধের ময়দান", "যুদ্ধের ময়দান", "সার্বভৌমত্বে আঘাত", "যেকোনো দিন", "যেকোনো মুহূর্তে", "হাড়ে হাড়ে টের", "মুখোমুখি সংঘাত", "পরাশক্তি", "অ্যালার্ম", "বিপদঘণ্টা")) {
            val isAlarm = hasAny(fBoth, "সার্বভৌমত্বে আঘাত", "যেকোনো দিন", "মুহূর্তে", "অ্যালার্ম", "বিপদঘণ্টা")
            return ParsedFactDocSpec(
                type = FactDocSceneType.DUAL_BEAMS_CLASH_ALARM,
                subVariant = if (isAlarm) "CLOCK_CALENDAR_ALERT" else "DUAL_BEAMS_MAP",
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = if (isAlarm) "সার্বভৌমত্বে আঘাত" else "অন্যের যুদ্ধের ময়দান?",
                pillSecondary = if (isAlarm) "যেকোনো দিন • যেকোনো মুহূর্তে" else "আমাদের মাটি",
                headlineText = shortHeadline,
                coordTag = "ALERT • STRATEGIC MAP",
                countValue = intVal
            )
        }

        // 17. ECONOMY / MARKET / UNEQUAL TRADE / HOSPITAL / CYBER AI
        if (hasAny(fBoth, "অসম বাণিজ্য", "বাজার", "মূল্যস্ফীতি", "দাম বেড়েছে", "টাকা", "ডলার", "কোটি", "বিলিয়নিয়ার", "সঞ্চয়পত্র", "মাশুল", "শেয়ার", "বাজেট") ||
            hasAny(fBoth, "হাসপাতাল", "রোগী", "চিকিৎসা", "ডেঙ্গু", "আইসিইউ", "অ্যাম্বুলেন্স") ||
            hasAny(fBoth, "সাইবার", "এআই", "জেমিনাই", "ম্যালওয়্যার", "হ্যাকার", "ডিজিটাল")
        ) {
            val variant = when {
                hasAny(fBoth, "অসম বাণিজ্য", "ট্রানজিট") -> "UNEQUAL_SCALE"
                hasAny(fBoth, "হাসপাতাল", "রোগী", "চিকিৎসা", "ডেঙ্গু", "আইসিইউ") -> "HOSPITAL_ECG"
                hasAny(fBoth, "সাইবার", "এআই", "জেমিনাই", "ম্যালওয়্যার", "হ্যাকার") -> "CYBER_MATRIX"
                else -> "ECONOMY_CHART"
            }
            val p1 = when (variant) {
                "UNEQUAL_SCALE" -> "অসম বাণিজ্য"
                "HOSPITAL_ECG" -> "জরুরি স্বাস্থ্যসেবা"
                "CYBER_MATRIX" -> "AI সাইবার প্রতিরক্ষা"
                else -> "অর্থনীতি ও বাজার সূচক"
            }
            return ParsedFactDocSpec(
                type = FactDocSceneType.ECONOMY_PRICE_HOSPITAL_DATA,
                subVariant = variant,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = p1,
                pillSecondary = casualtyStat.ifBlank { heroNum.ifBlank { shortHeadline.take(20) } },
                headlineText = shortHeadline,
                coordTag = "DATA & TELEMETRY",
                countValue = intVal
            )
        }

        // 18. SATELLITE MAP & RADAR (Default high-impact visual for geography, borders, airspace, rivers, ports, China eye, 18 crore, Afghanistan, 1971 two-front)
        val mapVariant = when {
            hasAny(fBoth, "১৮ কোটি", "চোখ তুলে", "চুপ করে") -> "POPULATION_18CR"
            hasAny(fBoth, "চীন", "সিকিম", "অরুণাচল", "নজর") -> "CHINA_WATCH_EYE"
            hasAny(fBoth, "চার-পাঁচটা", "কৌশলগত", "ঢাকা", "চট্টগ্রাম", "সিলেট", "যশোর") -> "COVERAGE_RINGS"
            hasAny(fBoth, "চট্টগ্রাম", "বন্দর", "বঙ্গোপসাগর", "শেষ লক্ষ্য") -> "PORT_TARGET"
            hasAny(fBoth, "মিজোরাম", "আরাকান", "অস্ত্রের পথ", "বিচ্ছিন্নতাবাদী", "পার্বত্য") -> "ARMS_ROUTE"
            hasAny(fBoth, "ফারাক্কা", "পদ্মা", "তিস্তা", "পানিবণ্টন", "ট্রানজিট") -> "RIVER_BARRAGE"
            hasAny(fBoth, "দুই ফ্রন্ট", "পূর্ব আর পশ্চিম", "পশ্চিম", "পূর্ব") -> "TWO_FRONT_1971"
            hasAny(fBoth, "আফগানিস্তান", "আমেরিকা", "বোমারু") -> "AFGHAN_STRIKE"
            hasAny(fBoth, "মাইলস্টোন", "উত্তরা", "ভেঙে পড়েছিল") -> "CRASH_PIN_MAP"
            hasAny(fBoth, "আধিপত্যের ছায়া", "প্রতিবেশী") -> "SHADOW_DOMINANCE"
            hasAny(fBoth, "স্বাধীন সার্বভৌম", "কারো ছায়ায়") -> "SOVEREIGN_FLAG_MAP"
            else -> "RADAR_SWEEP"
        }

        // Avoid repeating the exact same scene+variant twice in a row on general conversational lines
        val candidateKey = "${FactDocSceneType.SATELLITE_MAP_RADAR.name}:$mapVariant"
        if (candidateKey == lastTypeKey && !hasAny(fBeat, "মানচিত্র", "সীমান্ত", "আকাশ", "ম্যাপ", "বাংলাদেশ", "ভারত", "পাকিস্তান", "চীন")) {
            val alternatePool = listOf(
                FactDocSceneType.QUOTE_CAUSE_METAPHOR to "BOLD_QUESTION",
                FactDocSceneType.THREE_STEP_STRATEGY_CARDS to "GENERAL_3STEP",
                FactDocSceneType.PODIUM_BRIEFING_BUBBLES to "BRIEFING_PODIUM",
                FactDocSceneType.ECONOMY_PRICE_HOSPITAL_DATA to "ECONOMY_CHART",
                FactDocSceneType.DUAL_BEAMS_CLASH_ALARM to "DUAL_BEAMS_MAP"
            )
            val (altType, altVar) = alternatePool[beatIndex % alternatePool.size]
            return ParsedFactDocSpec(
                type = altType,
                subVariant = altVar,
                chapterNo = chapterNo,
                chapterTitle = chapterTitle,
                heroNumber = heroNum,
                pillPrimary = chapterTitle,
                pillSecondary = heroNum.ifBlank { "মূল তথ্য" },
                headlineText = shortHeadline,
                coordTag = coord,
                countValue = intVal
            )
        }

        val mapPill1 = when (mapVariant) {
            "POPULATION_18CR" -> "কেউ চোখ তুলে তাকালে"
            "CHINA_WATCH_EYE" -> "চীনের চোখ"
            "COVERAGE_RINGS" -> "৪-৫টি কৌশলগত জায়গা"
            "PORT_TARGET" -> "শেষ লক্ষ্য • বন্দর"
            "ARMS_ROUTE" -> "অস্ত্রের পথ • মিজোরাম-আরাকান"
            "RIVER_BARRAGE" -> "ফারাক্কা ও তিস্তা"
            "TWO_FRONT_1971" -> "দুই দিকেই পাকিস্তান"
            "AFGHAN_STRIKE" -> "আফগানিস্তানে ২০ বছর যুদ্ধ"
            "CRASH_PIN_MAP" -> "মাইলস্টোন স্কুল • উত্তরা"
            "SHADOW_DOMINANCE" -> "আধিপত্যের ছায়া"
            "SOVEREIGN_FLAG_MAP" -> "স্বাধীন সার্বভৌম রাষ্ট্র"
            else -> if (heroNum.isNotBlank()) heroNum else "আকাশ পাহারা"
        }
        val mapPill2 = when (mapVariant) {
            "POPULATION_18CR" -> "১৮ কোটি মানুষ"
            "CHINA_WATCH_EYE" -> "নজর কি নামবে বঙ্গোপসাগরে?"
            "COVERAGE_RINGS" -> "প্রায় পুরো বাংলাদেশের আকাশ"
            "PORT_TARGET" -> "বঙ্গোপসাগর ও চট্টগ্রাম"
            "ARMS_ROUTE" -> "সশস্ত্র বিচ্ছিন্নতাবাদী গোষ্ঠী"
            "RIVER_BARRAGE" -> "পদ্মার পানি আটকে"
            "TWO_FRONT_1971" -> "দুই ফ্রন্টে সামর্থ্য নেই"
            "AFGHAN_STRIKE" -> "তবু টিকতে পারেনি"
            "CRASH_PIN_MAP" -> "ক্লাস চলার সময়"
            "SHADOW_DOMINANCE" -> "বাংলাদেশ ও প্রতিবেশী"
            "SOVEREIGN_FLAG_MAP" -> "কারো ছায়ায় না"
            else -> "আকাশ পাহারা"
        }
        return ParsedFactDocSpec(
            type = FactDocSceneType.SATELLITE_MAP_RADAR,
            subVariant = mapVariant,
            chapterNo = chapterNo,
            chapterTitle = chapterTitle,
            heroNumber = heroNum,
            pillPrimary = mapPill1,
            pillSecondary = mapPill2,
            headlineText = shortHeadline,
            coordTag = coord,
            countValue = intVal
        )
    }
}
