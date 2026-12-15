package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Editorial HTML-parity visual primitives & domain-accurate keywords
 * across Sports, Motivational, Business, Accident/Crime, War/Diplomacy, and Education.
 */
internal object StickerCatalogPart51 {

    private val seeds: List<SeedSpec> = listOf(
        // 1. 2x2 Animated Stat Grid
        SeedSpec(
            "html_stat_quad_bn",
            "2x2 Stat Grid",
            "২×২ পরিসংখ্যান গ্রিড",
            AnimatedStickerKind.STAT_QUADRANT_2X2,
            "STATS",
            "BG_DATA_MATRIX_DARK",
            listOf("পরিসংখ্যান", "সমীক্ষা", "জরিপ", "৪ দফা", "সূচক", "প্রবৃদ্ধি", "জিডিপি", "statistics", "quadrant", "breakdown")
        ),
        SeedSpec(
            "html_stat_quad_edu",
            "2x2 Study Metrics",
            "৪ ধাপের তথ্য গ্রিড",
            AnimatedStickerKind.STAT_QUADRANT_2X2,
            "DATA",
            "BG_FACT_TACTICAL_GRID_MINT",
            listOf("গবেষণা ফলাফল", "তুলনামূলক হিসাব", "র‍্যাংকিং", "analysis grid", "study metrics")
        ),

        // 2. Date Range Calendar
        SeedSpec(
            "html_cal_span_event",
            "Date Range Calendar",
            "তারিখ রেঞ্জ ক্যালেন্ডার",
            AnimatedStickerKind.CALENDAR_DATE_SPAN,
            "DATE",
            "BG_DOC_ARCHIVE_ROYAL",
            listOf("তারিখ", "সপ্তাহ", "সময়সীমা", "কর্মসূচি", "পরীক্ষার রুটিন", "schedule", "calendar", "deadline")
        ),
        SeedSpec(
            "html_cal_span_cricket",
            "Match Schedule Grid",
            "ম্যাচ ও সিরিজ সূচি",
            AnimatedStickerKind.CALENDAR_DATE_SPAN,
            "FIX",
            "BG_SPORTS_ARENA",
            listOf("সিরিজ সূচি", "টুর্নামেন্ট সূচি", "বিশ্বকাপ ফিক্সচার", "fixture", "match schedule")
        ),

        // 3. Multi-Flag Diplomacy Bridge
        SeedSpec(
            "html_diplomacy_bridge",
            "Multi-Flag Diplomacy",
            "কূটনৈতিক সম্পর্ক সেতু",
            AnimatedStickerKind.DIPLOMACY_MULTI_FLAG,
            "DIPLO",
            "BG_POL_LAVENDER_HISTORY_STAGE",
            listOf("কূটনীতি", "দ্বিপাক্ষিক", "বৈদেশিক", "দূতাবাস", "জাতিসংঘ", "যুদ্ধবিরতি", "শান্তি চুক্তি", "মৈত্রী", "diplomacy", "ceasefire", "treaty")
        ),
        SeedSpec(
            "html_diplomacy_talks",
            "International Peace Talks",
            "আন্তর্জাতিক সংলাপ ও চুক্তি",
            AnimatedStickerKind.DIPLOMACY_MULTI_FLAG,
            "TALKS",
            "BG_MAP_TACTICAL",
            listOf("শান্তি আলোচনা", "আন্তর্জাতিক সংলাপ", "কূটনৈতিক বৈঠক", "নিষেধাজ্ঞা", "sanctions", "peace talks", "truce")
        ),

        // 4. Trade Ship, Gear & Scholar
        SeedSpec(
            "html_ship_gear_trade",
            "Trade Ship & Industry",
            "বাণিজ্য জাহাজ ও শিল্প",
            AnimatedStickerKind.SHIP_GEAR_SCHOLAR,
            "TRADE",
            "BG_BUSINESS_TOWER",
            listOf("আমদানি", "রপ্তানি", "সমুদ্র বন্দর", "জাহাজ বাণিজ্য", "শিল্প উৎপাদন", "international trade", "export", "import")
        ),
        SeedSpec(
            "html_ship_scholar_edu",
            "Global Scholar & Industry",
            "উচ্চশিক্ষা ও দক্ষতা মিশন",
            AnimatedStickerKind.SHIP_GEAR_SCHOLAR,
            "EDU",
            "BG_STORY_EDU_MOTIVATION",
            listOf("বৃত্তি", "উচ্চশিক্ষা", "স্কলারশিপ", "অধ্যবসায়", "দক্ষতা উন্নয়ন", "scholarship", "higher education")
        )
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandSeeds(
            prefix = "hx51",
            seeds = seeds,
            category = StickerCategory.ADVANCED_2D
        )
    }
}
