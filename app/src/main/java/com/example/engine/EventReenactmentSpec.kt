package com.example.engine

import com.example.model.AutoContentStyle
import com.example.model.StickerCatalogRegistry

enum class ReenactmentType(val bnTitle: String) {
    COLLISION_CRASH("মুখোমুখি সংঘর্ষ"),
    FIRE_ARSON_BLAST("অগ্নিকাণ্ড ও বিস্ফোরণ"),
    CRIME_FORENSICS("ক্রাইম সিন ও তদন্ত"),
    PROTEST_CLASH("বিক্ষোভ ও ধাওয়া-পাল্টা ধাওয়া"),
    BORDER_RIVER_DRONE("সীমান্ত, নদী ও ড্রোন"),
    AIR_WATER_DISASTER("উদ্ধার ও দুর্যোগ"),
    CYBER_AI_SHIELD("সাইবার ও এআই সুরক্ষা"),
    WEALTH_MARKET_STAT("অর্থনীতি ও পরিসংখ্যান"),
    TEXT_MOTION_CUT("কাইনেটিক টেক্সট কাট"),
    BD_DISTRICT_MAP_SPOTLIGHT("বাংলাদেশ জেলা ম্যাপ"),
    POLICE_ARREST_CHASE("পুলিশ অভিযান ও গ্রেপ্তার"),
    COURT_VERDICT_SCENE("আদালত, বিচার ও রায়"),
    ROBBERY_CRIME_ACTION("ছিনতাই, ডাকাতি ও অপরাধ"),
    BD_ADMIN_BRIEFING_SCENE("প্রশাসন ও সরকারি ঘোষণা"),
    MARKET_PRICE_SHOCK_SCENE("বাজার দর ও মূল্যবৃদ্ধি"),
    HOSPITAL_AMBULANCE_RESCUE("হাসপাতাল ও অ্যাম্বুলেন্স"),
    FLOOD_STORM_RESCUE_SCENE("বন্যা, ঘূর্ণিঝড় ও উদ্ধার"),
    CORRUPTION_ACC_RAID_SCENE("দুর্নীতি ও দুদক অভিযান"),
    SOCIAL_STORY_DIALOGUE("কার্টুন গল্প ও সংবাদ চিত্র")
}

enum class VehicleVariant(val bnLabel: String) {
    BUS("বাস"),
    TRUCK("ট্রাক / লরি"),
    PICKUP("পিকআপ"),
    AUTO_RICKSHAW("অটোরিকশা / সিএনজি"),
    MOTORBIKE("মোটরসাইকেল"),
    CAR("গাড়ি")
}

data class ParsedReenactmentSpec(
    val type: ReenactmentType,
    val leftActor: String,
    val rightActor: String,
    val statBadge: String,
    val headlinePhrase: String,
    val subTag: String
)

object EventReenactmentCodec {
    private const val PREFIX = "REENACT|"

    fun encode(spec: ParsedReenactmentSpec): String {
        fun clean(s: String): String = s.replace('|', ' ').replace('\n', ' ').trim()
        return buildString(96) {
            append(PREFIX)
            append(spec.type.name).append('|')
            append(clean(spec.leftActor)).append('|')
            append(clean(spec.rightActor)).append('|')
            append(clean(spec.statBadge)).append('|')
            append(clean(spec.headlinePhrase)).append('|')
            append(clean(spec.subTag))
        }
    }

    fun decode(raw: String): ParsedReenactmentSpec? {
        if (!raw.startsWith(PREFIX)) return null
        val parts = raw.split('|')
        if (parts.size < 7) return null
        val type = runCatching { ReenactmentType.valueOf(parts[1]) }.getOrNull() ?: return null
        return ParsedReenactmentSpec(
            type = type,
            leftActor = parts[2],
            rightActor = parts[3],
            statBadge = parts[4],
            headlinePhrase = parts[5],
            subTag = parts[6]
        )
    }
}

/**
 * Matches real daily Bengali & English news beats to multi-actor keyframed event reenactments
 * and extracts exact script numbers (dead, injured, arrested, shops burned, fees, etc.).
 */
object EventReenactmentMatcher {

    private val newsEligibleStyles = setOf(
        AutoContentStyle.AUTO_DETECT,
        AutoContentStyle.BREAKING_NEWS,
        AutoContentStyle.DOCUMENTARY,
        AutoContentStyle.ACCIDENT_CRIME,
        AutoContentStyle.ACCIDENT_DISASTER,
        AutoContentStyle.CRIME_INVESTIGATION,
        AutoContentStyle.POLITICS_DIPLOMACY,
        AutoContentStyle.ECONOMY_TECH,
        AutoContentStyle.WAR_CONFLICT,
        AutoContentStyle.DEFENSE_GEO_2D,
        AutoContentStyle.POLITICAL_EXPLAINER_2D,
        AutoContentStyle.FACT_EXPLAINER_2D,
        AutoContentStyle.BUSINESS,
        AutoContentStyle.INFORMATIVE,
        AutoContentStyle.SOCIAL_LIFESTYLE,
        AutoContentStyle.SPORTS
    )

    private fun fold(raw: String): String = StickerCatalogRegistry.foldBengaliChars(raw)

    private fun toBnDigits(s: String): String = SvgVectorSceneRenderer.toBengaliDigits(s)

    private val bnSmallNums = mapOf(
        "এক" to "১", "দুই" to "২", "দু" to "২", "দই" to "২", "তিন" to "৩",
        "চার" to "৪", "পাঁচ" to "৫", "ছয়" to "৬", "ছয়" to "৬",
        "সাত" to "৭", "আট" to "৮", "নয়" to "৯", "নয়" to "৯", "দশ" to "১০",
        "অর্ধকোটি" to "৫০ লাখ", "কোটি" to "কোটি"
    ).mapKeys { (k, _) -> fold(k) }

    private val pat1UnitsFolded: String by lazy {
        listOf("জন", "টি", "টা", "যাত্রী", "দোকান", "গাড়ি", "গাড়ি", "চিহ্ন", "আঘাত", "বছর", "সদস্য", "ব্যক্তি", "শিশু")
            .joinToString("|") { Regex.escape(fold(it)) }
    }
    private val pat2VerbsFolded: String by lazy {
        listOf("হয়েছেন", "হয়েছে", "হয়েছেন", "হয়েছে", "হয়", "হন", "আরও", "অন্তত", "প্রায়", "মোট")
            .joinToString("|") { Regex.escape(fold(it)) }
    }
    private val smallUnitsFolded: String by lazy {
        listOf("জন", "টি", "টা", "যাত্রী", "দোকান").joinToString("|") { Regex.escape(fold(it)) }
    }

    private fun extractCountBeforeOrAfter(text: String, keywords: List<String>): String? {
        val folded = fold(text)
        for (kw in keywords) {
            val fk = Regex.escape(fold(kw))
            // "<num> <optional word> <kw>" or "<kw> <optional word> <num>"
            val pat1 = Regex("""([\d০-৯]+)\s*(?:$pat1UnitsFolded)?\s*$fk""")
            val m1 = pat1.find(folded)
            if (m1 != null) return toBnDigits(m1.groupValues[1])

            val pat2 = Regex("""$fk(?:\s+(?:$pat2VerbsFolded))?\s+([\d০-৯]+)""")
            val m2 = pat2.find(folded)
            if (m2 != null) return toBnDigits(m2.groupValues[1])

            for ((word, bnDigit) in bnSmallNums) {
                val fw = Regex.escape(word)
                if (Regex("""$fw\s*(?:$smallUnitsFolded)?\s*$fk""").containsMatchIn(folded) ||
                    Regex("""$fk\s*(?:$pat2VerbsFolded)?\s*$fw""").containsMatchIn(folded)
                ) {
                    return bnDigit
                }
            }
        }
        return null
    }

    internal fun extractCasualtyOrStatBadge(beatText: String, parentText: String): String {
        val combined = "$beatText $parentText"
        val dead = extractCountBeforeOrAfter(combined, listOf("নিহত", "প্রাণহানি", "মৃত্যু", "killed", "dead"))
        val injured = extractCountBeforeOrAfter(combined, listOf("আহত", "জখম", "injured", "wounded"))
        val alive = extractCountBeforeOrAfter(combined, listOf("জীবিত", "উদ্ধার", "বেঁচে", "alive", "survived"))
        val arrested = extractCountBeforeOrAfter(combined, listOf("গ্রেপ্তার", "গ্রেফতার", "আটক", "arrested"))

        val parts = mutableListOf<String>()
        if (dead != null) parts.add("নিহত $dead")
        if (injured != null) parts.add("আহত $injured")
        if (alive != null && dead != null) parts.add("জীবিত $alive")
        if (arrested != null) parts.add("গ্রেপ্তার $arrested")
        if (parts.isNotEmpty()) return parts.take(2).joinToString(" • ")

        val shopCount = extractCountBeforeOrAfter(combined, listOf("দোকান", "ঘর", "বাড়ি", "shops"))
        if (shopCount != null) return "$shopCount দোকান ক্ষতি"

        val stabCount = extractCountBeforeOrAfter(combined, listOf("ছুরিকাঘাত", "আঘাত", "চিহ্ন", "stab"))
        if (stabCount != null) return "$stabCount আঘাতের চিহ্ন"

        val carCount = extractCountBeforeOrAfter(combined, listOf("গাড়ি", "গাড়ি", "অটোরিকশা", "যানবাহন"))
        if (carCount != null && fold(combined).let { it.contains("ভাঙচুর") || it.contains("জব্দ") }) {
            return "$carCount গাড়ি ভাঙচুর"
        }

        val metric = OfflineStoryboardEngine.extractDynamicMetric(beatText)
            ?: OfflineStoryboardEngine.extractDynamicMetric(parentText)
        if (!metric.isNullOrBlank()) return metric
        return ""
    }

    internal fun detectVehiclePair(text: String): Pair<VehicleVariant, VehicleVariant> {
        val f = fold(text)
        val found = mutableListOf<VehicleVariant>()
        fun check(v: VehicleVariant, vararg kws: String) {
            if (kws.any { f.contains(fold(it)) } && v !in found) found.add(v)
        }
        check(VehicleVariant.TRUCK, "ট্রাক", "লরি", "কাভার্ড ভ্যান", "ডাম্পার", "truck", "lorry")
        check(VehicleVariant.BUS, "বাস", "মিনিবাস", "কোচ", "bus")
        check(VehicleVariant.PICKUP, "পিকআপ", "পিক আপ", "ভ্যান", "pickup")
        check(VehicleVariant.AUTO_RICKSHAW, "অটোরিকশা", "অটো", "সিএনজি", "ইজিবাইক", "রিকশা", "auto", "cng")
        check(VehicleVariant.MOTORBIKE, "মোটরসাইকেল", "বাইক", "স্কুটি", "bike", "motorcycle")
        check(VehicleVariant.CAR, "প্রাইভেটকার", "মাইক্রোবাস", "কার", "গাড়ি", "car")

        return when {
            found.size >= 2 -> found[0] to found[1]
            found.size == 1 -> {
                val second = when (found[0]) {
                    VehicleVariant.TRUCK -> VehicleVariant.AUTO_RICKSHAW
                    VehicleVariant.BUS -> VehicleVariant.PICKUP
                    VehicleVariant.PICKUP -> VehicleVariant.BUS
                    VehicleVariant.AUTO_RICKSHAW -> VehicleVariant.TRUCK
                    VehicleVariant.MOTORBIKE -> VehicleVariant.BUS
                    VehicleVariant.CAR -> VehicleVariant.TRUCK
                }
                found[0] to second
            }
            else -> VehicleVariant.BUS to VehicleVariant.PICKUP
        }
    }

    fun matchEventForBeat(
        beatText: String,
        parentCueText: String,
        style: AutoContentStyle
    ): String? {
        if (style !in newsEligibleStyles) return null

        val fBeat = fold(beatText)
        val fParent = fold(parentCueText)
        val fBoth = "$fBeat $fParent"

        // 1. Road Vehicle Collision (Bus + Pickup, Truck/Lorry + Auto-rickshaw, Bike + Bus, etc.)
        val collisionSignals = listOf(
            "সংঘর্ষ", "চাপায়", "চাপা", "ধাক্কা", "মুখোমুখি", "সড়ক দুর্ঘটনা", "মহাসড়কে দুর্ঘটনা",
            "উল্টে", "বাস পিকআপ", "ট্রাক পিকআপ", "collision", "crash", "crushed", "highway accident"
        )
        val vehicleWords = listOf("বাস", "ট্রাক", "লরি", "পিকআপ", "অটোরিকশা", "সিএনজি", "মোটরসাইকেল", "প্রাইভেটকার", "bus", "truck", "pickup")
        val hasCollision = collisionSignals.any { fBeat.contains(fold(it)) } ||
            (collisionSignals.any { fParent.contains(fold(it)) } && vehicleWords.any { fBeat.contains(fold(it)) })
        if (hasCollision) {
            val (vA, vB) = detectVehiclePair(fBoth)
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "সড়ক সংঘর্ষ" }
            val phrase = "${vA.bnLabel} – ${vB.bnLabel} সংঘর্ষ"
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.COLLISION_CRASH,
                    leftActor = vA.name,
                    rightActor = vB.name,
                    statBadge = stat,
                    headlinePhrase = phrase,
                    subTag = "দুর্ঘটনা পুনর্নির্মাণ"
                )
            )
        }

        // 2. Arson, Short-circuit Fire & Market Blaze
        val fireSignals = listOf(
            "অগ্নিকাণ্ড", "আগুন", "শর্টসার্কিট", "পুড়ে", "পেট্রোল", "দাহ্য", "ফায়ার সার্ভিস",
            "বিস্ফোরণ", "সিলিন্ডার", "arson", "short circuit", "fire", "blaze", "burned"
        )
        val isProtestExplosive = fBoth.contains(fold("ককটেল")) || fBoth.contains(fold("টিয়ারশেল")) || fBoth.contains(fold("বিক্ষোভ"))
        if (!isProtestExplosive && fireSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "অগ্নিকাণ্ড ও ক্ষতি" }
            val isArson = fBoth.contains(fold("পেট্রোল")) || fBoth.contains(fold("নাশকতা")) || fBoth.contains(fold("আগুন দে"))
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.FIRE_ARSON_BLAST,
                    leftActor = if (isArson) "ARSON" else "SHORT_CIRCUIT",
                    rightActor = "FIRE_TRUCK",
                    statBadge = stat,
                    headlinePhrase = if (isArson) "নাশকতা ও অগ্নিসংযোগ" else "শর্টসার্কিট ও অগ্নিকাণ্ড",
                    subTag = "ঘটনার অ্যানিমেশন"
                )
            )
        }

        // 3. Aviation or Launch/Water Disaster
        val airWaterDisasterSignals = listOf(
            "উড়োজাহাজ বিধ্বস্ত", "বিমান বিধ্বস্ত", "হেলিকপ্টার বিধ্বস্ত", "পাহাড়ে আটকা",
            "লঞ্চ ডুবি", "লঞ্চডুবি", "ফেরি ডুবি", "নৌকা ডুবি", "plane crash", "aircraft down", "ferry capsize"
        )
        if (airWaterDisasterSignals.any { fBeat.contains(fold(it)) } ||
            (fBeat.contains(fold("বিধ্বস্ত")) && fBoth.let { it.contains(fold("উড়োজাহাজ")) || it.contains(fold("বিমান")) || it.contains(fold("পাহাড়")) })
        ) {
            val isWater = fBoth.contains(fold("লঞ্চ")) || fBoth.contains(fold("নৌকা")) || fBoth.contains(fold("ফেরি"))
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "জরুরি উদ্ধার অভিযান" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.AIR_WATER_DISASTER,
                    leftActor = if (isWater) "BOAT" else "PLANE",
                    rightActor = "HELI_RESCUE",
                    statBadge = stat,
                    headlinePhrase = if (isWater) "নৌ-দুর্ঘটনা ও উদ্ধার" else "বিমান দুর্ঘটনা ও উদ্ধার",
                    subTag = "ডকুমেন্টারি দৃশ্য"
                )
            )
        }

        // 4. Protest, Political Clash, Cocktail Blast & Teargas
        val protestClashSignals = listOf(
            "ধাওয়া পাল্টা ধাওয়া", "ধাওয়া-পাল্টা", "ককটেল", "টিয়ারশেল", "কাঁদানে গ্যাস",
            "ভাঙচুর", "হাতাহাতি", "মিছিল", "সংঘর্ষে", "ইটপাটকেল", "আন্দোলন", "অবরোধ",
            "teargas", "vandalism", "protest clash", "cocktail"
        )
        if (protestClashSignals.any { fBeat.contains(fold(it)) } &&
            !fBoth.contains(fold("বাস")) && !fBoth.contains(fold("ট্রাক"))
        ) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "রাজনৈতিক উত্তেজনা" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.PROTEST_CLASH,
                    leftActor = "CROWD_A",
                    rightActor = "POLICE_RIOT",
                    statBadge = stat,
                    headlinePhrase = "সড়কে বিক্ষোভ ও সংঘর্ষ",
                    subTag = "মাঠপর্যায়ের দৃশ্য"
                )
            )
        }

        // 5. Crime Forensics, Murder, Stabbing, Autopsy
        val isTacticalLineupOrUproot = fBoth.contains(fold("সদস্যের")) ||
            fBoth.contains(fold("চিহ্নিত করে আটক")) ||
            fBoth.contains(fold("শিকড় উপড়ে"))
        val crimeForensicsSignals = listOf(
            "ছুরিকাঘাত", "মরদেহ উদ্ধার", "লাশ উদ্ধার", "ময়নাতদন্ত", "সুরতহাল", "হাতুড়ি", "রশি",
            "নির্যাতন", "গলা কেটে", "গলা কাটার", "হত্যাকাণ্ড", "খুন",
            "আত্মহত্যা বলে", "forensic", "autopsy", "murder", "stabbing"
        )
        if (!isTacticalLineupOrUproot && crimeForensicsSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "তদন্ত ও অভিযান" }
            val hasWeaponClue = fBoth.let { it.contains(fold("ছুরি")) || it.contains(fold("হাতুড়ি")) || it.contains(fold("রশি")) }
            val hasArrest = fBoth.let { it.contains(fold("গ্রেপ্তার")) || it.contains(fold("গ্রেফতার")) || it.contains(fold("আটক")) || it.contains(fold("পিবিআই")) }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.CRIME_FORENSICS,
                    leftActor = if (hasWeaponClue) "CLUE_EVIDENCE" else "CRIME_TAPE",
                    rightActor = if (hasArrest) "HANDCUFFS" else "SPOTLIGHT_SEARCH",
                    statBadge = stat,
                    headlinePhrase = if (hasArrest) "পুলিশি তদন্ত ও গ্রেপ্তার" else "ক্রাইম সিন ও আলামত",
                    subTag = "অপরাধ ও তদন্ত"
                )
            )
        }

        // 5b. Police Chase & Arrest Cartoon Action
        val policeArrestSignals = listOf(
            "গ্রেপ্তার", "গ্রেফতার", "আটক", "হাতকড়া", "পুলিশ অভিযান", "পুলিশি অভিযান",
            "র‍্যাব অভিযান", "র্যাব অভিযান", "ডিবি অভিযান", "পিবিআই", "আসামি", "ধরা পড়েছে",
            "প্রিজন ভ্যান", "যৌথ বাহিনী", "arrested", "police raid", "detained"
        )
        if (!isTacticalLineupOrUproot && policeArrestSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "অভিযান ও গ্রেপ্তার" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.POLICE_ARREST_CHASE,
                    leftActor = "POLICE",
                    rightActor = "SUSPECT",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "পুলিশ অভিযান ও গ্রেপ্তার"),
                    subTag = "আইন-শৃঙ্খলা অভিযান"
                )
            )
        }

        // 5c. Robbery, Snatching & Kidnapping Cartoon Action
        val robberySignals = listOf(
            "ছিনতাই", "ডাকাতি", "ডাকাত", "চুরি", "লুট", "অপহরণ", "জিম্মি", "চাঁদাবাজি",
            "robbery", "snatching", "kidnap", "abduction", "theft"
        )
        if (robberySignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "অপরাধ ও সতর্কতা" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.ROBBERY_CRIME_ACTION,
                    leftActor = "CITIZEN",
                    rightActor = "THIEF",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "ছিনতাই ও অপরাধ চিত্র"),
                    subTag = "ঘটনার অ্যানিমেশন"
                )
            )
        }

        // 5d. Court, Judge, Verdict & Remand Cartoon Scene
        val courtSignals = listOf(
            "আদালত", "হাইকোর্ট", "সুপ্রিম কোর্ট", "বিচারক", "বিচারপতি", "রায়", "জামিন",
            "রিমান্ড", "মামলা", "চার্জশিট", "দণ্ড", "কারাদণ্ড", "মৃত্যুদণ্ড",
            "court", "verdict", "judge", "bail", "remand"
        )
        if (courtSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "আদালতের আদেশ" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.COURT_VERDICT_SCENE,
                    leftActor = "JUDGE",
                    rightActor = "GAVEL",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "আদালত ও বিচার"),
                    subTag = "আইন ও আদালত"
                )
            )
        }

        // 5e. Corruption, Bribery & ACC Raid Cartoon Scene
        val corruptionSignals = listOf(
            "দুদক", "দুর্নীতি", "ঘুষ", "অর্থপাচার", "টাকা পাচার", "জালিয়াতি", "অবৈধ সম্পদ",
            "আত্মসাৎ", "কেলেঙ্কারি", "corruption", "bribe", "acc raid", "money laundering"
        )
        if (corruptionSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "দুদক অভিযান" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.CORRUPTION_ACC_RAID_SCENE,
                    leftActor = "OFFICIAL",
                    rightActor = "CASH_CASE",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "দুর্নীতি ও দুদক অভিযান"),
                    subTag = "অনুসন্ধান ও অভিযান"
                )
            )
        }

        // 6. Border, Ganges Water Treaty, Drone Intrusion
        val borderRiverSignals = listOf(
            "গঙ্গার পানি", "পানিবণ্টন চুক্তি", "পানিবণ্টন", "ফারাক্কা", "অভিন্ন নদী", "শুষ্ক মৌসুমে",
            "সীমান্তে ড্রোন", "ভারতীয় ড্রোন", "ড্রোন অনুপ্রবেশ", "সীমান্ত হত্যা", "বিএসএফ", "কাঁটাতার",
            "মানচিত্র বিতর্ক", "water treaty", "border drone"
        )
        if (borderRiverSignals.any { fBeat.contains(fold(it)) }) {
            val isWater = fBoth.let { it.contains(fold("গঙ্গা")) || it.contains(fold("পানি")) || it.contains(fold("নদী")) }
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank {
                if (isWater) "পানিবণ্টন সংকট" else "সীমান্ত নজরদারি"
            }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.BORDER_RIVER_DRONE,
                    leftActor = if (isWater) "RIVER_BARRAGE" else "BORDER_FENCE",
                    rightActor = if (isWater) "FLOW_METER" else "PATROL_DRONE",
                    statBadge = stat,
                    headlinePhrase = if (isWater) "গঙ্গা চুক্তি ও নদী প্রবাহ" else "সীমান্ত নিরাপত্তা ও ড্রোন",
                    subTag = "কূটনীতি ও সীমান্ত"
                )
            )
        }

        // 7. Cyber AI & Digital Security
        val cyberAiSignals = listOf(
            "জেমিনাই টাইটানিয়াম", "সাইবার নিরাপত্তা", "সাইবার হামলা", "ম্যালওয়্যার", "জিরো-ডে",
            "পেনিট্রেশন", "কোড বিশ্লেষণ", "হ্যাকার", "ডিপফেক", "ফিশিং", "ওটিপি",
            "cybersecurity", "malware", "zero-day", "gemini titanium"
        )
        if (cyberAiSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "AI সাইবার প্রতিরক্ষা" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.CYBER_AI_SHIELD,
                    leftActor = "CODE_MATRIX",
                    rightActor = "AI_SHIELD",
                    statBadge = stat,
                    headlinePhrase = "এআই কোড স্ক্যান ও সাইবার সুরক্ষা",
                    subTag = "প্রযুক্তি বিশ্লেষণ"
                )
            )
        }

        // 8. Economy, Wealth Bar Race, Fee/Auction/Price Hike
        val econStatSignals = listOf(
            "সঞ্চয়পত্র", "নিবন্ধন মাশুল", "মাশুল", "বিলিয়নিয়ার", "ইলন মাস্ক", "সম্পদের পরিমাণ",
            "নিলামে", "কোটি রুপি", "টাকার ক্ষতি", "অর্থদণ্ড",
            "billionaire", "net worth", "auction"
        )
        if (econStatSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "অর্থনৈতিক সূচক" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.WEALTH_MARKET_STAT,
                    leftActor = "TREND_CHART",
                    rightActor = "COIN_VAULT",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "অর্থনীতি ও বাজার"),
                    subTag = "ডেটা ও অর্থনীতি"
                )
            )
        }

        // 9. Flood, Cyclone, Storm & Boat Rescue Cartoon Scene
        val floodStormSignals = listOf(
            "বন্যা", "ঘূর্ণিঝড়", "জলোচ্ছ্বাস", "নদীভাঙন", "প্লাবিত", "পানিবন্দি",
            "বজ্রপাত", "টানা বৃষ্টি", "জলাবদ্ধতা", "flood", "cyclone", "storm"
        )
        if (floodStormSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "দুর্যোগ ও উদ্ধার" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.FLOOD_STORM_RESCUE_SCENE,
                    leftActor = "RESCUE_BOAT",
                    rightActor = "VILLAGE",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "বন্যা ও উদ্ধার অভিযান"),
                    subTag = "দুর্যোগ প্রতিবেদন"
                )
            )
        }

        // 10. Hospital, Ambulance & Emergency Medical Rescue
        val hospitalSignals = listOf(
            "হাসপাতাল", "অ্যাম্বুলেন্স", "চিকিৎসাধীন", "ডাক্তার", "চিকিৎসক", "জরুরি বিভাগ",
            "ভর্তি করা হয়েছে", "ডেঙ্গু", "আইসিইউ", "hospital", "ambulance", "medical", "dengue"
        )
        if (hospitalSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "জরুরি চিকিৎসা" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.HOSPITAL_AMBULANCE_RESCUE,
                    leftActor = "AMBULANCE",
                    rightActor = "DOCTOR",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "হাসপাতাল ও চিকিৎসা"),
                    subTag = "স্বাস্থ্য ও উদ্ধার"
                )
            )
        }

        // 11. Market Price Hike & Bazaar Cartoon Scene
        val marketPriceSignals = listOf(
            "বাজার দর", "বাজারদর", "দ্রব্যমূল্য", "দাম বেড়েছে", "মূল্যস্ফীতি", "কাঁচাবাজার",
            "পেঁয়াজ", "চাল", "সয়াবিন তেল", "সিন্ডিকেট", "নিত্যপণ্যের মূল্যবৃদ্ধি", "price hike", "market price"
        )
        if (marketPriceSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "বাজার দর ঊর্ধ্বমুখী" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.MARKET_PRICE_SHOCK_SCENE,
                    leftActor = "SHOPKEEPER",
                    rightActor = "BUYER",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "বাজার দর ও মূল্যবৃদ্ধি"),
                    subTag = "অর্থনীতি ও বাজার"
                )
            )
        }

        // 12. Bangladesh Administration, Secretariat & Government Briefing
        val bdAdminSignals = listOf(
            "প্রশাসন", "জেলা প্রশাসক", "ডিসি", "ইউএনও", "সচিবালয়", "মন্ত্রণালয়",
            "সংবাদ সম্মেলন", "প্রেস ব্রিফিং", "ব্রিফিং", "উপদেষ্টা", "প্রজ্ঞাপন",
            "নির্বাচন কমিশন", "জাতীয় সংসদ", "সরকারের সিদ্ধান্ত", "secretariat", "briefing"
        )
        if (bdAdminSignals.any { fBeat.contains(fold(it)) }) {
            val stat = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "প্রশাসনিক ঘোষণা" }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.BD_ADMIN_BRIEFING_SCENE,
                    leftActor = "OFFICIAL",
                    rightActor = "PODIUM",
                    statBadge = stat,
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "প্রশাসন ও সরকারি ঘোষণা"),
                    subTag = "বাংলাদেশ প্রশাসন"
                )
            )
        }

        // 13. Bangladesh 64-District & 8-Division Interactive Map Spotlight
        val bdGeoMatch = BangladeshGeoAtlas.findMentionedLocations(beatText)
        if (bdGeoMatch.districts.isNotEmpty() || bdGeoMatch.division != null) {
            val primaryDist = bdGeoMatch.districts.firstOrNull()
            val extraIds = bdGeoMatch.districts.drop(1).joinToString(",") { it.id }
            val label = when {
                bdGeoMatch.districts.size >= 2 -> bdGeoMatch.districts.take(2).joinToString(" • ") { it.bnName }
                primaryDist != null -> "${primaryDist.bnName} জেলা (${primaryDist.division.bnName})"
                bdGeoMatch.division != null -> bdGeoMatch.division.bnName
                else -> "বাংলাদেশ মানচিত্র"
            }
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.BD_DISTRICT_MAP_SPOTLIGHT,
                    leftActor = primaryDist?.id ?: ("DIV_" + (bdGeoMatch.division?.name ?: "DHAKA")),
                    rightActor = extraIds,
                    statBadge = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { label },
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, label),
                    subTag = "বাংলাদেশ ৬৪ জেলা ম্যাপ"
                )
            )
        }

        // 14. Cartoon Story / Narrative Dialogue Scene (explicit story/conflict/victim lines only)
        val storyDialogueSignals = listOf(
            "গল্প", "ঘটনাটি ঘটে", "প্রতিবেশী", "পরিবারের সদস্যরা", "স্বজনদের আহাজারি",
            "কান্নায় ভেঙে", "তর্কাতর্কি", "ঝগড়া", "ভুক্তভোগী", "অভিযোগ করেন",
            "দাবি জানান", "সাক্ষাৎকার", "গ্রামের মানুষ", "শিক্ষক ও ছাত্র",
            "story", "dialogue", "victim", "interview"
        )
        if (storyDialogueSignals.any { fBeat.contains(fold(it)) }) {
            return EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.SOCIAL_STORY_DIALOGUE,
                    leftActor = "কী ঘটেছে?",
                    rightActor = "প্রত্যক্ষদর্শী",
                    statBadge = extractCasualtyOrStatBadge(beatText, parentCueText).ifBlank { "ঘটনার বিবরণ" },
                    headlinePhrase = OfflineStoryboardEngine.extractCalloutBadge(beatText, "ঘটনার গল্প ও বিবরণ"),
                    subTag = "কার্টুন গল্প চিত্র"
                )
            )
        }

        return null
    }

    fun buildTextMotionCutSpec(
        beatText: String,
        parentCueText: String,
        metric: String?
    ): String {
        val cleaned = beatText.replace(Regex("""\s+"""), " ").trim()
        val phrase = if (cleaned.length <= 42) {
            cleaned
        } else {
            val words = cleaned.split(' ').filter { it.isNotBlank() }
            words.take(6).joinToString(" ").take(44)
        }.ifBlank {
            OfflineStoryboardEngine.extractCalloutBadge(parentCueText, "সংবাদ বিশ্লেষণ")
        }
        val speaker = OfflineStoryboardEngine.extractSpeakerNameHint(parentCueText)
        val badge = metric?.takeIf { it.isNotBlank() }
            ?: speaker
            ?: "মূল তথ্য"
        return EventReenactmentCodec.encode(
            ParsedReenactmentSpec(
                type = ReenactmentType.TEXT_MOTION_CUT,
                leftActor = "TYPOGRAPHY",
                rightActor = "ACCENT_RULE",
                statBadge = badge.take(24),
                headlinePhrase = phrase,
                subTag = "স্ক্রিপ্ট ফোকাস"
            )
        )
    }
}
