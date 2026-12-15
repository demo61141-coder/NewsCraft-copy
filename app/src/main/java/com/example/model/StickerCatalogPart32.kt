package com.example.model

/**
 * Curated pack of 8 Full-Frame Animated Documentary Diorama Scene Backdrops (`BG_STORY_*`)
 * and Narrative Vector Storytelling Primitives for script-to-scene editorial reels.
 */
object StickerCatalogPart32 {
    val entries: List<StickerCatalogEntry> = listOf(
        bgEntry(
            id = "bg_story_schematic_map",
            title = "Story Geo Radar Map",
            bnTitle = "মানচিত্র ও এলাকা রাডার দৃশ্য",
            baseKind = AnimatedStickerKind.BORDER_COUNTRY_MAP,
            themeId = "BG_STORY_SCHEMATIC_MAP",
            primaryArgb = 0xFF1D3A4AL,
            accentArgb = 0xFFE8A548L,
            keywords = listOf("district map", "schematic map", "radar region", "মানচিত্র", "উপজেলা", "জেলা", "গাজীপুর", "শ্রীপুর")
        ),
        bgEntry(
            id = "bg_story_village_dusk",
            title = "Village Gate & House Dusk",
            bnTitle = "গ্রামের বাড়ি ও ফটক গোধূলি দৃশ্য",
            baseKind = AnimatedStickerKind.VILLAGE_HUT,
            themeId = "BG_STORY_VILLAGE_DUSK",
            primaryArgb = 0xFF26303DL,
            accentArgb = 0xFFA98260L,
            keywords = listOf("village gate", "house gate", "dusk", "গ্রামের বাড়ি", "ফটক", "গেট", "গোধূলি")
        ),
        bgEntry(
            id = "bg_story_village_morning",
            title = "Morning Witness & Rising Sun",
            bnTitle = "সকালের গ্রাম ও প্রত্যক্ষদর্শী দৃশ্য",
            baseKind = AnimatedStickerKind.TALKING_CITIZEN_FIG,
            themeId = "BG_STORY_VILLAGE_MORNING",
            primaryArgb = 0xFFF0A868L,
            accentArgb = 0xFFF8DCAEL,
            keywords = listOf("morning village", "witness", "sunrise", "সকাল", "প্রত্যক্ষদর্শী", "রোববার", "গ্রাম")
        ),
        bgEntry(
            id = "bg_story_evidence_macro",
            title = "Crime Evidence Macro Circle",
            bnTitle = "আলামত ও প্রমাণ ক্লোজ-আপ দৃশ্য",
            baseKind = AnimatedStickerKind.EVIDENCE_POINTER_SCENE,
            themeId = "BG_STORY_EVIDENCE_MACRO",
            primaryArgb = 0xFF2B241BL,
            accentArgb = 0xFFE8A548L,
            keywords = listOf("evidence macro", "clue ground", "straw doll", "আলামত", "খড়ের পুতুল", "বেলকাঁটা", "কাফন")
        ),
        bgEntry(
            id = "bg_story_travel_arc",
            title = "Migration & Travel Route Arc",
            bnTitle = "প্রবাস ও যাত্রাপথ আর্ক দৃশ্য",
            baseKind = AnimatedStickerKind.MIGRATION_TRAVEL_ARC,
            themeId = "BG_STORY_TRAVEL_ARC",
            primaryArgb = 0xFF1F4B49L,
            accentArgb = 0xFFE8A548L,
            keywords = listOf("travel arc", "migration", "abroad", "প্রবাস", "সৌদি", "দশ বছর")
        ),
        bgEntry(
            id = "bg_story_crowd_inquiry",
            title = "Community Crowd & Mystery ?",
            bnTitle = "জনতা ও রহস্য প্রশ্নবোধক দৃশ্য",
            baseKind = AnimatedStickerKind.CROWD_PEOPLE,
            themeId = "BG_STORY_CROWD_INQUIRY",
            primaryArgb = 0xFF41525BL,
            accentArgb = 0xFFE8A548L,
            keywords = listOf("crowd inquiry", "locals mystery", "জনতা", "বাসিন্দা", "রহস্য", "উদঘাটন")
        ),
        bgEntry(
            id = "bg_story_police_patrol",
            title = "Police Station & Siren Patrol Van",
            bnTitle = "থানা ও সাইরেন পুলিশ ভ্যান দৃশ্য",
            baseKind = AnimatedStickerKind.SHIELD_DEFENSE,
            themeId = "BG_STORY_POLICE_PATROL",
            primaryArgb = 0xFF6C8AA0L,
            accentArgb = 0xFF1F5FA8L,
            keywords = listOf("police van", "police station", "patrol", "থানা", "পুলিশ", "ঘটনাস্থল", "তদন্ত")
        ),
        bgEntry(
            id = "bg_story_night_searchlight",
            title = "Night Investigation Searchlight",
            bnTitle = "রাতের তদন্ত ও আতশকাঁচ দৃশ্য",
            baseKind = AnimatedStickerKind.MAGNIFY_INSPECT,
            themeId = "BG_STORY_NIGHT_SEARCHLIGHT",
            primaryArgb = 0xFF1A2540L,
            accentArgb = 0xFFE8A548L,
            keywords = listOf("night searchlight", "investigation", "magnifying", "খতিয়ে দেখা", "তদন্ত", "জড়িত")
        ),

        // Core Narrative Documentary Vector Entries
        sEntry(
            id = "doc_starburst_panic",
            title = "Ochre Starburst Panic",
            bnTitle = "আতংক ও সতর্কতা স্টারবার্স্ট",
            category = StickerCategory.ALERT_SOCIAL,
            baseKind = AnimatedStickerKind.STARBURST_CALLOUT,
            emblem = "★",
            primaryArgb = 0xFFE8A548L,
            accentArgb = 0xFF101A19L,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_STORY_VILLAGE_DUSK",
            keywords = listOf("আতংক", "ভীতিকর", "রহস্যজনক", "আতঙ্ক", "panic", "fear", "starburst")
        ),
        sEntry(
            id = "doc_evidence_macro_lab",
            title = "Evidence Macro Pointer",
            bnTitle = "খড়ের পুতুল ও বেলকাঁটা আলামত",
            category = StickerCategory.CRIME_CONFLICT,
            baseKind = AnimatedStickerKind.EVIDENCE_POINTER_SCENE,
            emblem = "🔍",
            primaryArgb = 0xFFF1ECE0L,
            accentArgb = 0xFFB3261EL,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_STORY_EVIDENCE_MACRO",
            keywords = listOf("খড়ের পুতুল", "বেলকাঁটা", "কাফন", "আটা", "ময়দা", "লাল রং", "গোলাপ জল", "আগরবাতি", "পুতুল")
        ),
        sEntry(
            id = "doc_talking_citizen",
            title = "Talking Citizen Witness",
            bnTitle = "বক্তব্যরত নাগরিক ও বাসিন্দা",
            category = StickerCategory.PEOPLE_NEWS,
            baseKind = AnimatedStickerKind.TALKING_CITIZEN_FIG,
            emblem = "🗣",
            primaryArgb = 0xFF6FB3A5L,
            accentArgb = 0xFFF1ECE0L,
            motion = StickerMotion.FLOAT,
            sceneBgTheme = "BG_STORY_VILLAGE_MORNING",
            keywords = listOf("বাসিন্দা", "সমর্থক", "ফোরাম", "সম্পাদক", "প্রত্যক্ষদর্শী", "গ্রামে")
        ),
        sEntry(
            id = "doc_migration_arc",
            title = "Overseas Migration Arc",
            bnTitle = "সৌদি প্রবাস ও যাত্রা রুট",
            category = StickerCategory.TIME_EVENT,
            baseKind = AnimatedStickerKind.MIGRATION_TRAVEL_ARC,
            emblem = "✈",
            primaryArgb = 0xFFE8A548L,
            accentArgb = 0xFFF1ECE0L,
            motion = StickerMotion.GLIDE_RISE,
            sceneBgTheme = "BG_STORY_TRAVEL_ARC",
            keywords = listOf("প্রবাস", "সৌদি", "দশ বছর", "বিদেশ", "প্রবাসে")
        )
    )
}
