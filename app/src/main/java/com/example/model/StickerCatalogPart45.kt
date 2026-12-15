package com.example.model

/**
 * 2,212 Offline ELI5 2D Explainer Elements & Stage Backdrops (Catalog Part 45).
 * 4 Dark Forest-Emerald Stage Backdrops (`BG_ELI5_*`) +
 * 69 ELI5 Explainer Seeds x 32 Clean 2D Palette & Motion Variants = 2,212 unique entries.
 * All keywords are scoped to ELI5 explainer storytelling so they never shadow existing news/defense tests.
 */
object StickerCatalogPart45 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val baseKind: AnimatedStickerKind,
        val emblem: String,
        val bg: String,
        val kw: List<String>
    )

    private data class VariantSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val pColor: Long,
        val aColor: Long,
        val motion: StickerMotion
    )

    val sceneBackgroundEntries: List<StickerCatalogEntry> = listOf(
        sEntry(
            id = "bg_eli5_emerald_stage",
            title = "ELI5 Forest Emerald Stage",
            bnTitle = "ELI5 ফরেস্ট এমারেল্ড স্টেজ",
            category = StickerCategory.ELI5_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.ELI5_PODIUM_SPEECH,
            emblem = "ELI5",
            primaryArgb = 0xFF0F4C3AL,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.FLOAT,
            sceneBgTheme = "BG_ELI5_EMERALD_STAGE",
            keywords = listOf("eli5 stage", "সহজ ভাষায় স্টেজ", "এক্সপ্লেইনার ব্যাকগ্রাউন্ড")
        ),
        sEntry(
            id = "bg_eli5_timeline_dark",
            title = "ELI5 Timeline Dark Board",
            bnTitle = "ELI5 টাইমলাইন ডার্ক বোর্ড",
            category = StickerCategory.ELI5_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS,
            emblem = "TIME",
            primaryArgb = 0xFF10B981L,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_ELI5_TIMELINE_DARK",
            keywords = listOf("eli5 timeline", "সময়রেখা ডার্ক", "তিন অধ্যায়")
        ),
        sEntry(
            id = "bg_eli5_border_horizon",
            title = "ELI5 Border Horizon Line",
            bnTitle = "ELI5 সীমান্ত হরাইজন",
            category = StickerCategory.ELI5_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER,
            emblem = "LINE",
            primaryArgb = 0xFF1E4D3BL,
            accentArgb = 0xFF34D399L,
            motion = StickerMotion.GLIDE_RISE,
            sceneBgTheme = "BG_ELI5_BORDER_HORIZON",
            keywords = listOf("eli5 horizon", "সীমান্ত লাইন", "বর্ডার হরাইজন")
        ),
        sEntry(
            id = "bg_eli5_theater_dark",
            title = "ELI5 Theater Spotlight Stage",
            bnTitle = "ELI5 থিয়েটার স্পটলাইট",
            category = StickerCategory.ELI5_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.ELI5_CINEMA_VS_REALITY,
            emblem = "SHOW",
            primaryArgb = 0xFF092018L,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_ELI5_THEATER_DARK",
            keywords = listOf("eli5 theater", "সিনেমা বনাম বাস্তব স্টেজ", "থিয়েটার ডার্ক")
        )
    )

    private val variants32: List<VariantSpec> = listOf(
        VariantSpec("v01_emerald", "Emerald Mint", "এমারেল্ড", 0xFF10B981L, 0xFFF59E0BL, StickerMotion.POP_SPRING),
        VariantSpec("v02_amber", "Golden Amber", "অ্যাম্বার", 0xFFF59E0BL, 0xFF34D399L, StickerMotion.PULSE),
        VariantSpec("v03_forest", "Deep Forest", "ফরেস্ট", 0xFF1E4D3BL, 0xFFFBBF24L, StickerMotion.GLIDE_RISE),
        VariantSpec("v04_mint", "Bright Mint", "মিন্ট", 0xFF34D399L, 0xFF0F4C3AL, StickerMotion.BOUNCE),
        VariantSpec("v05_coral", "Alert Coral", "কোরাল", 0xFFEF4444L, 0xFFF59E0BL, StickerMotion.ZOOM_SLAM),
        VariantSpec("v06_sky", "Clean Sky", "আকাশি", 0xFF38BDF8L, 0xFF34D399L, StickerMotion.FLOAT),
        VariantSpec("v07_ochre", "Warm Ochre", "গেরুয়া", 0xFFD97706L, 0xFFFEF3C7L, StickerMotion.POP_SPRING),
        VariantSpec("v08_teal", "Chalk Teal", "টিল", 0xFF14B8A6L, 0xFFF59E0BL, StickerMotion.GLIDE_RISE),
        VariantSpec("v09_sage", "Sage Olive", "সেজ", 0xFF84CC16L, 0xFF1E4D3BL, StickerMotion.PULSE),
        VariantSpec("v10_gold", "Highlight Gold", "সোনালি", 0xFFFACC15L, 0xFF10B981L, StickerMotion.BOUNCE),
        VariantSpec("v11_slate", "Slate Ink", "স্লেট", 0xFF64748BL, 0xFFF59E0BL, StickerMotion.SWING_PENDULUM),
        VariantSpec("v12_cyan", "Vector Cyan", "সায়ান", 0xFF06B6D4L, 0xFFFACC15L, StickerMotion.FLY_ACROSS),
        VariantSpec("v13_jade", "Jade Leaf", "জেড", 0xFF059669L, 0xFFA7F3D0L, StickerMotion.FLOAT),
        VariantSpec("v14_crimson", "Stamp Red", "লাল", 0xFFDC2626L, 0xFFFDE047L, StickerMotion.SHAKE),
        VariantSpec("v15_sun", "Solar Yellow", "হলুদ", 0xFFEAB308L, 0xFF0F4C3AL, StickerMotion.POP_SPRING),
        VariantSpec("v16_ice", "Crisp Ice", "সাদা নীল", 0xFF7DD3FCL, 0xFF10B981L, StickerMotion.FLOAT),
        VariantSpec("v17_pine", "Pine Dark", "পাইন", 0xFF15803DL, 0xFFF59E0BL, StickerMotion.GLIDE_RISE),
        VariantSpec("v18_orange", "Signal Orange", "কমলা", 0xFFF97316L, 0xFFFEF08AL, StickerMotion.BOUNCE),
        VariantSpec("v19_pearl", "Chalk White", "সাদা", 0xFFF8FAFCL, 0xFFF59E0BL, StickerMotion.PULSE),
        VariantSpec("v20_indigo", "Night Indigo", "ইন্ডিগো", 0xFF6366F1L, 0xFF34D399L, StickerMotion.SPIN_ORBIT),
        VariantSpec("v21_rose", "Fact Rose", "রোজ", 0xFFF43F5EL, 0xFFFDE68AL, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("v22_lime", "Electric Lime", "লাইম", 0xFFA3E635L, 0xFF141E1CL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("v23_bronze", "Bronze Tone", "ব্রোঞ্জ", 0xFFB45309L, 0xFF34D399L, StickerMotion.FLOAT),
        VariantSpec("v24_azure", "Clarity Blue", "অ্যাজিউর", 0xFF0EA5E9L, 0xFFF59E0BL, StickerMotion.POP_SPRING),
        VariantSpec("v25_moss", "Moss Green", "মস", 0xFF4D7C0FL, 0xFFFACC15L, StickerMotion.GLIDE_RISE),
        VariantSpec("v26_aqua", "Vector Aqua", "অ্যাকুয়া", 0xFF2DD4BFL, 0xFF092018L, StickerMotion.PULSE),
        VariantSpec("v27_ruby", "Deny Ruby", "রুবি", 0xFFBE123CL, 0xFFFBBF24L, StickerMotion.ZOOM_SLAM),
        VariantSpec("v28_sand", "Warm Sand", "বালি", 0xFFFDE68AL, 0xFF10B981L, StickerMotion.FLOAT),
        VariantSpec("v29_violet", "Studio Violet", "বেগুনি", 0xFF8B5CF6L, 0xFFF59E0BL, StickerMotion.POP_SPRING),
        VariantSpec("v30_silver", "Clean Silver", "সিলভার", 0xFFCBD5E1L, 0xFF34D399L, StickerMotion.FLY_ACROSS),
        VariantSpec("v31_olive", "Terrain Olive", "অলিভ", 0xFF65A30DL, 0xFFFDE047L, StickerMotion.GLIDE_RISE),
        VariantSpec("v32_neon", "Stage Neon", "নিয়ন", 0xFF2EF2A7L, 0xFFF59E0BL, StickerMotion.PULSE)
    )

    private val seeds69: List<SeedSpec> = listOf(
        // 1..12 Core ELI5 Narrative Primitives
        SeedSpec("podium_brief", "ELI5 Podium Briefing", "পডিয়াম বক্তব্য ব্যাখ্যা", AnimatedStickerKind.ELI5_PODIUM_SPEECH, "TALK", "BG_ELI5_EMERALD_STAGE", listOf("eli5 পডিয়াম", "সহজ ভাষায় বক্তব্য", "podium speech", "লিডার বক্তব্য")),
        SeedSpec("fence_border", "ELI5 Fence & Signpost", "ফাঁকা জমি ও সাইনপোস্ট", AnimatedStickerKind.ELI5_FENCE_SIGNPOST, "SIGN", "BG_ELI5_BORDER_HORIZON", listOf("ফাঁকা জমি", "সাইনপোস্ট", "বেড়া ও সীমানা", "fence signpost")),
        SeedSpec("news_claim", "ELI5 Newspaper Claim", "পত্রিকার দাবি যাচাই", AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM, "NEWS", "BG_ELI5_EMERALD_STAGE", listOf("পত্রিকার দাবি", "খবরের কাগজ ব্যাখ্যা", "newspaper claim", "মিডিয়া দাবি")),
        SeedSpec("check_list", "ELI5 Checklist Question", "তালিকা ও প্রশ্নচিহ্ন", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "LIST", "BG_ELI5_EMERALD_STAGE", listOf("তালিকা ব্যাখ্যা", "প্রশ্নবোধক চিহ্ন", "checklist eli5", "সহজ প্রশ্ন")),
        SeedSpec("tea_capitol", "Capitol vs Tea Stall", "পার্লামেন্ট বনাম চায়ের দোকান", AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL, "TEA", "BG_ELI5_EMERALD_STAGE", listOf("চায়ের দোকান", "ক্যাপিটল বনাম চা", "tea stall", "টং দোকান")),
        SeedSpec("chapter_arc", "ELI5 Chapter Timeline", "তিন অধ্যায়ের সময়রেখা", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "ERAS", "BG_ELI5_TIMELINE_DARK", listOf("তিন অধ্যায়", "সময়রেখা ব্যাখ্যা", "timeline chapters", "২০১৯ ২০২০ ২০২৫")),
        SeedSpec("sky_dogfight", "ELI5 Border Dogfight", "আকাশসীমা ডগফাইট", AnimatedStickerKind.ELI5_BORDER_DOGFIGHT, "JET", "BG_ELI5_BORDER_HORIZON", listOf("ডগফাইট", "আকাশসীমা মহড়া", "border dogfight", "যুদ্ধবিমান তুলনা")),
        SeedSpec("mtn_detain", "Mountain Border Post", "পাহাড়ি সীমান্ত ঘাঁটি", AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION, "PEAK", "BG_ELI5_BORDER_HORIZON", listOf("লাদাখ", "পাহাড়ি ঘাঁটি", "আটক বর্ডার", "mountain post")),
        SeedSpec("loud_speaker", "Border Loudspeaker", "লাউডস্পিকারে গান ও বার্তা", AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER, "ECHO", "BG_ELI5_BORDER_HORIZON", listOf("লাউডস্পিকারে গান", "লাউডস্পিকার", "মাইকে ঘোষণা", "loudspeaker")),
        SeedSpec("cinema_real", "Cinema vs Reality", "সিনেমা বনাম বাস্তবতা", AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, "REAL", "BG_ELI5_THEATER_DARK", listOf("সিনেমা বনাম বাস্তব", "ফিল্ম বনাম সত্য", "cinema vs reality", "পর্দার গল্প")),
        SeedSpec("citizen_all", "Citizens Solidarity", "সাধারণ নাগরিকদের ঐক্য", AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY, "WE", "BG_ELI5_EMERALD_STAGE", listOf("নাগরিক ঐক্য", "জনগণের পাশে", "কোনো আপস নয়", "solidarity")),
        SeedSpec("myth_denied", "Myth Bubble Denied", "দিবাস্বপ্ন ও গুজব বাতিল", AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED, "NO!", "BG_ELI5_THEATER_DARK", listOf("দিবাস্বপ্ন", "মিথ্যা প্রচারণা", "মিথ বাতিল", "myth denied")),

        // 13..35 Explainer Storytelling Concepts
        SeedSpec("eli5_intro", "ELI5 Simple Intro", "সহজ ভাষায় শুরু", AnimatedStickerKind.ELI5_PODIUM_SPEECH, "ELI5", "BG_ELI5_EMERALD_STAGE", listOf("সহজ ভাষায়", "eli5", "আজকের ব্যাখ্যা", "সহজ গল্প")),
        SeedSpec("eli5_hook", "ELI5 Viral Hook", "দর্শক প্রশ্ন হুক", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "WHY?", "BG_ELI5_EMERALD_STAGE", listOf("কেন এমন হলো", "আসল কারণ", "কী ঘটেছিল")),
        SeedSpec("eli5_step1", "Chapter One Marker", "প্রথম ধাপের ঘটনা", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "CH-1", "BG_ELI5_TIMELINE_DARK", listOf("প্রথম অধ্যায়", "গল্পের শুরু", "২০১৯ সাল")),
        SeedSpec("eli5_step2", "Chapter Two Escalation", "দ্বিতীয় ধাপের মোড়", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "CH-2", "BG_ELI5_TIMELINE_DARK", listOf("দ্বিতীয় অধ্যায়", "২০২০ সাল", "টানাপোড়েন")),
        SeedSpec("eli5_step3", "Chapter Three Present", "বর্তমান পরিস্থিতি", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "NOW", "BG_ELI5_TIMELINE_DARK", listOf("তৃতীয় অধ্যায়", "২০২৫ সাল", "আজকের অবস্থা")),
        SeedSpec("eli5_map_claim", "Unclaimed Land Claim", "দখল ও সীমান্ত দাবি", AnimatedStickerKind.ELI5_FENCE_SIGNPOST, "ZONE", "BG_ELI5_BORDER_HORIZON", listOf("সীমানা চিহ্ন", "দাবিকৃত এলাকা", "নো ম্যানস ল্যান্ড")),
        SeedSpec("eli5_headline_check", "Headline Verification", "সংবাদ শিরোনাম পরীক্ষা", AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM, "FACT", "BG_ELI5_EMERALD_STAGE", listOf("শিরোনামের সত্যতা", "প্রচার বনাম তথ্য")),
        SeedSpec("eli5_rumor_burst", "Propaganda Myth Burst", "ভুল ধারণা ভাঙা", AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED, "MYTH", "BG_ELI5_THEATER_DARK", listOf("ভুল ধারণা", "কল্পনা বনাম সত্য")),
        SeedSpec("eli5_tea_debate", "Street vs Capitol Talk", "জনমত বনাম সংসদ", AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL, "TALK", "BG_ELI5_EMERALD_STAGE", listOf("জনমত আলোচনা", "বাস্তব আলাপ")),
        SeedSpec("eli5_movie_trope", "Movie Dramatic Trope", "সিনেমার কল্পনা", AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, "FILM", "BG_ELI5_THEATER_DARK", listOf("সিনেমার দৃশ্য", "নাটকীয় গল্প")),
        SeedSpec("eli5_truth_lens", "Objective Reality Lens", "বাস্তব চিত্র বিশ্লেষণ", AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, "TRTH", "BG_ELI5_THEATER_DARK", listOf("বাস্তব চিত্র", "সত্য বিশ্লেষণ")),
        SeedSpec("eli5_echo_blast", "Soundwave Propaganda", "শব্দ ও প্রচার তরঙ্গ", AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER, "WAVE", "BG_ELI5_BORDER_HORIZON", listOf("প্রচার তরঙ্গ", "বার্তা ছড়ানো")),
        SeedSpec("eli5_mountain_stand", "High Altitude Watch", "পাহাড়ি নজরদারি", AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION, "HILLS", "BG_ELI5_BORDER_HORIZON", listOf("দুর্গম পাহাড়", "পাহাড়ি অঞ্চল")),
        SeedSpec("eli5_air_clash", "High Sky Encounter", "আকাশের মুখোমুখি", AnimatedStickerKind.ELI5_BORDER_DOGFIGHT, "SKY", "BG_ELI5_BORDER_HORIZON", listOf("আকাশে মুখোমুখি", "যুদ্ধকৌশল")),
        SeedSpec("eli5_unity_stand", "Public Unity Stand", "জনসাধারণের অবস্থান", AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY, "UNIT", "BG_ELI5_EMERALD_STAGE", listOf("সকলের ঐক্য", "সম্মিলিত অবস্থান")),
        SeedSpec("eli5_why_matters", "Why This Matters Card", "কেন এটি গুরুত্বপূর্ণ", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "KEY", "BG_ELI5_EMERALD_STAGE", listOf("কেন গুরুত্বপূর্ণ", "মূল পয়েন্ট")),
        SeedSpec("eli5_break_down", "Simple Step Breakdown", "সহজ ধাপ বিশ্লেষণ", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "STEP", "BG_ELI5_TIMELINE_DARK", listOf("সহজ ধাপ", "তিনটি কারণ")),
        SeedSpec("eli5_speech_quote", "Leader Podium Quote", "বক্তৃতার মূল অংশ", AnimatedStickerKind.ELI5_PODIUM_SPEECH, "SAY", "BG_ELI5_EMERALD_STAGE", listOf("বক্তার বক্তব্য", "মঞ্চের ঘোষণা")),
        SeedSpec("eli5_border_sign", "Border Marker Warning", "সীমান্ত সতর্কবার্তা", AnimatedStickerKind.ELI5_FENCE_SIGNPOST, "WARN", "BG_ELI5_BORDER_HORIZON", listOf("সীমান্ত পিলার", "প্রবেশ নিষেধ")),
        SeedSpec("eli5_archive_print", "Old Archive Print", "পুরোনো পত্রিকা দলিল", AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM, "DOCS", "BG_ELI5_TIMELINE_DARK", listOf("পুরোনো সংবাদ", "পত্রিকার দলিল")),
        SeedSpec("eli5_daydream_x", "Daydream Illusion Cross", "অলীক কল্পনা বাতিল", AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED, "NOPE", "BG_ELI5_THEATER_DARK", listOf("অলীক স্বপ্ন", "কল্পকাহিনী")),
        SeedSpec("eli5_local_voice", "Local Voice Contrast", "সাধারণ মানুষের কথা", AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL, "VOX", "BG_ELI5_EMERALD_STAGE", listOf("তৃণমূলের কথা", "সাধারণ মানুষ")),
        SeedSpec("eli5_decade_shift", "Decade Shift Graph", "সময়ের পরিবর্তন", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "YEAR", "BG_ELI5_TIMELINE_DARK", listOf("কয়েক বছরের বদল", "সময় পেরিয়ে")),

        // 36..69 Additional Explainer Metaphors & Conceptual Icons (reusing clean ELI5 shapes + distinct seeds)
        SeedSpec("eli5_policy_brief", "Policy Simplified", "নীতিমালা সহজ ব্যাখ্যা", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "POL", "BG_ELI5_EMERALD_STAGE", listOf("নীতিমালা", "আইন সহজভাবে")),
        SeedSpec("eli5_diplomacy_talk", "Diplomatic Tone Wave", "কূটনৈতিক বার্তা", AnimatedStickerKind.ELI5_PODIUM_SPEECH, "DIPL", "BG_ELI5_EMERALD_STAGE", listOf("কূটনৈতিক ভাষ্য", "আনুষ্ঠানিক বিবৃতি")),
        SeedSpec("eli5_media_spin", "Media Spin vs Fact", "মিডিয়া প্রচার বনাম সত্য", AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM, "SPIN", "BG_ELI5_THEATER_DARK", listOf("মিডিয়া প্রচার", "বাস্তব তথ্য")),
        SeedSpec("eli5_reel_magic", "Film Magic Illusion", "সিনেমার অতিরঞ্জন", AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, "FX", "BG_ELI5_THEATER_DARK", listOf("অতিরঞ্জন", "নাটকীয়তা")),
        SeedSpec("eli5_crowd_power", "Collective Citizen Power", "সম্মিলিত শক্তি", AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY, "ALL", "BG_ELI5_EMERALD_STAGE", listOf("জনশক্তি", "ঐক্যবদ্ধ কণ্ঠ")),
        SeedSpec("eli5_checkpost_echo", "Checkpost Horn Signal", "চেকপোস্ট সাইরেন", AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER, "POST", "BG_ELI5_BORDER_HORIZON", listOf("চেকপোস্ট বার্তা", "সীমান্ত ঘোষণা")),
        SeedSpec("eli5_snow_pass", "High Mountain Pass", "গিরিপথ ও পাহাড়", AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION, "PASS", "BG_ELI5_BORDER_HORIZON", listOf("গিরিপথ", "পাহাড়ি সীমান্ত")),
        SeedSpec("eli5_patrol_arc", "Airspace Arc Compare", "আকাশ টহল তুলনা", AnimatedStickerKind.ELI5_BORDER_DOGFIGHT, "ARC", "BG_ELI5_BORDER_HORIZON", listOf("আকাশ টহল", "রুট তুলনা")),
        SeedSpec("eli5_land_fence", "Fenced Territory", "কাঁটাতার ও সীমানা", AnimatedStickerKind.ELI5_FENCE_SIGNPOST, "LINE", "BG_ELI5_BORDER_HORIZON", listOf("কাঁটাতার", "সীমান্ত বেড়া")),
        SeedSpec("eli5_false_claim", "False Narrative Cross", "ভুল বয়ান বাতিল", AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED, "STOP", "BG_ELI5_THEATER_DARK", listOf("ভুল বয়ান", "মিথ্যা ন্যারেটিভ")),
        SeedSpec("eli5_townhall", "Townhall Q&A", "সরাসরি প্রশ্নোত্তর", AnimatedStickerKind.ELI5_PODIUM_SPEECH, "Q&A", "BG_ELI5_EMERALD_STAGE", listOf("প্রশ্নোত্তর", "ব্যাখ্যামূলক বক্তব্য")),
        SeedSpec("eli5_cafe_gossip", "Cafe Gossip vs Parliament", "চায়ের আড্ডা বনাম নীতি", AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL, "CHAI", "BG_ELI5_EMERALD_STAGE", listOf("চায়ের আড্ডা", "গালগল্প")),
        SeedSpec("eli5_milestone_123", "Three Phase Timeline", "তিন ধাপের ইতিহাস", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "1-2-3", "BG_ELI5_TIMELINE_DARK", listOf("তিনটি ধাপ", "ধারাবাহিকতা")),
        SeedSpec("eli5_agenda_notes", "Bullet Summary Card", "সারাংশ তালিকা", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "SUM", "BG_ELI5_EMERALD_STAGE", listOf("সংক্ষিপ্ত তালিকা", "মূল সারমর্ম")),
        SeedSpec("eli5_column_report", "Columnist Analysis", "কলামিস্ট বিশ্লেষণ", AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM, "COL", "BG_ELI5_TIMELINE_DARK", listOf("সম্পাদকীয় কলাম", "বিশ্লেষণ প্রতিবেদন")),
        SeedSpec("eli5_curtain_drop", "Illusion Curtain Drop", "পর্দা সরিয়ে সত্য", AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, "OPEN", "BG_ELI5_THEATER_DARK", listOf("পর্দার আড়াল", "আসল রূপ")),
        SeedSpec("eli5_megaphone_echo", "Propaganda Megaphone", "প্রচার মাইক তরঙ্গ", AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER, "CAST", "BG_ELI5_BORDER_HORIZON", listOf("প্রচারযন্ত্র", "মাইকিং")),
        SeedSpec("eli5_ridge_alert", "Border Ridge Watch", "সীমান্ত চূড়া সতর্কতা", AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION, "BASE", "BG_ELI5_BORDER_HORIZON", listOf("চূড়া ঘাঁটি", "সীমান্ত পাহারা")),
        SeedSpec("eli5_wing_clash", "Dual Jet Faceoff", "যুগল বিমান তুলনা", AnimatedStickerKind.ELI5_BORDER_DOGFIGHT, "DUEL", "BG_ELI5_BORDER_HORIZON", listOf("আকাশ সংঘাত", "ফ্লাইট তুলনা")),
        SeedSpec("eli5_people_wall", "Citizen Shield Wall", "নাগরিক প্রতিরোধ", AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY, "SHLD", "BG_ELI5_EMERALD_STAGE", listOf("নাগরিক ঐক্যবদ্ধ", "জনতার অবস্থান")),
        SeedSpec("eli5_sign_pivot", "Crossroad Direction", "দিকনির্দেশনা বোর্ড", AnimatedStickerKind.ELI5_FENCE_SIGNPOST, "DIR", "BG_ELI5_EMERALD_STAGE", listOf("দিকনির্দেশনা", "পথে বাঁক")),
        SeedSpec("eli5_bubble_pop", "Rumor Bubble Popped", "গুজবের বেলুন ফাটা", AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED, "POP!", "BG_ELI5_THEATER_DARK", listOf("গুজব বেলুন", "ভুয়া কল্পনা")),
        SeedSpec("eli5_press_brief", "Clear Press Briefing", "পরিষ্কার ব্যাখ্যা", AnimatedStickerKind.ELI5_PODIUM_SPEECH, "BRF", "BG_ELI5_EMERALD_STAGE", listOf("প্রেস ব্রিফ", "সরাসরি কথা")),
        SeedSpec("eli5_teacup_reality", "Everyday Reality Check", "বাস্তব জীবনের হিসাব", AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL, "LIFE", "BG_ELI5_EMERALD_STAGE", listOf("দৈনন্দিন বাস্তবতা", "সহজ তুলনা")),
        SeedSpec("eli5_year_marker", "Key Year Milestone", "গুরুত্বপূর্ণ সাল", AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS, "DATE", "BG_ELI5_TIMELINE_DARK", listOf("গুরুত্বপূর্ণ সাল", "সময়ের মাইলফলক")),
        SeedSpec("eli5_quiz_board", "Explainer Quiz Prompt", "সহজ প্রশ্নবোর্ড", AnimatedStickerKind.ELI5_CHECKLIST_QUESTION, "ASK", "BG_ELI5_EMERALD_STAGE", listOf("সহজ জিজ্ঞাসা", "চিন্তার বিষয়")),
        SeedSpec("eli5_front_page", "Front Page Claim", "প্রথম পাতার দাবি", AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM, "PAGE", "BG_ELI5_EMERALD_STAGE", listOf("প্রথম পাতা", "ভিন্ন দাবি")),
        SeedSpec("eli5_script_vs_fact", "Script vs Reality", "গল্প বনাম বাস্তব", AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, "VS", "BG_ELI5_THEATER_DARK", listOf("স্ক্রিপ্ট বনাম বাস্তব", "কল্পনা ও সত্য")),
        SeedSpec("eli5_tower_beacon", "Ridge Beacon Signal", "ঘাঁটির বাতি সংকেত", AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION, "BEAC", "BG_ELI5_BORDER_HORIZON", listOf("পাহাড়ি বাতি", "রাতের নজরদারি")),
        SeedSpec("eli5_sonic_reply", "Acoustic Border Reply", "শব্দে জবাব", AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER, "SND", "BG_ELI5_BORDER_HORIZON", listOf("উচ্চৈঃস্বর", "গানের জবাব")),
        SeedSpec("eli5_squadron_trace", "Jet Trail Diagram", "বিমানের গতিপথ", AnimatedStickerKind.ELI5_BORDER_DOGFIGHT, "TRAC", "BG_ELI5_BORDER_HORIZON", listOf("বিমানের পথ", "সীমান্ত আকাশ")),
        SeedSpec("eli5_civic_bond", "Shared Civic Bond", "নাগরিক বন্ধন", AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY, "BOND", "BG_ELI5_EMERALD_STAGE", listOf("সম্প্রীতি", "সহযোগিতা")),
        SeedSpec("eli5_border_arrow", "Territory Signpost", "এলাকা নির্দেশক", AnimatedStickerKind.ELI5_FENCE_SIGNPOST, "AREA", "BG_ELI5_BORDER_HORIZON", listOf("এলাকা চিহ্ন", "সীমানা ফলক")),
        SeedSpec("eli5_reality_x", "Zero Illusion Cross", "কোনো বিভ্রম নয়", AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED, "ZERO", "BG_ELI5_THEATER_DARK", listOf("বিভ্রমমুক্ত", "বাস্তববাদী"))
    )

    val entries: List<StickerCatalogEntry> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        val list = ArrayList<StickerCatalogEntry>(sceneBackgroundEntries.size + seeds69.size * variants32.size)
        list.addAll(sceneBackgroundEntries)
        for (s in seeds69) {
            for (v in variants32) {
                list.add(
                    sEntry(
                        id = "eli5_${s.key}_${v.key}",
                        title = "${s.title} (${v.title})",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = StickerCategory.ELI5_EXPLAINER_2D,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + v.bnTitle
                    )
                )
            }
        }
        list
    }
}
