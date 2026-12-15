package com.example.model

/**
 * Part 19 (406 Entries): Creator Viral Hooks, Social Engagement, AI/Business Infographics, Sports & Breaking News Elements.
 */
object StickerCatalogPart19 {
    private data class ViralTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            ViralTheme("৩ সেকেন্ডের ভাইরাল হুক", "3-Second Viral Hook", listOf("viral hook", "watch till end", "শেষ পর্যন্ত দেখুন", "ভাইরাল হুক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_MEME_NEON_GRID"),
            ViralTheme("অবিশ্বাস্য তথ্য উন্মোচন", "Unbelievable Reveal", listOf("unbelievable", "shocking truth", "অবিশ্বাস্য", "চমকে দেওয়া তথ্য"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_ROAST_FIRE_DARK"),
            ViralTheme("১০০% নিশ্চিত প্রমাণ", "100% Verified Proof", listOf("confirmed proof", "verified claim", "শতভাগ প্রমাণ", "নিশ্চিত তথ্য"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("আপনি কি জানতেন?", "Did You Know Badge", listOf("unknown fact", "curious", "অজানা তথ্য", "আশ্চর্য তথ্য"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_COSMOS_NEBULA"),
            ViralTheme("শর্টস ও রিলস স্টিকার", "Shorts & Reels Stamp", listOf("youtube shorts", "fb reels", "ইউটিউব শর্টস", "ফেসবুক রিলস"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_SOCIAL_NEON"),
            ViralTheme("ভিডিও সেভ করে রাখুন", "Save For Later Tag", listOf("save post", "bookmark tip", "সেভ করে রাখুন", "ভবিষ্যতের জন্য"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("কমেন্টে মতামত দিন", "Drop Comment Callout", listOf("comment below", "your opinion", "কমেন্টে জানান", "আপনার মতামত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_SOCIAL_NEON"),
            ViralTheme("লাইভ ব্রেকিং ফ্ল্যাশ", "Live Breaking Flash", listOf("live flash", "breaking update", "সরাসরি ব্রেকিং", "তাৎক্ষণিক খবর"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_BREAKING_RED"),
            ViralTheme("ডিজিটাল মার্কেটিং গ্রোথ", "Digital Marketing Growth", listOf("digital marketing", "seo", "ডিজিটাল মার্কেটিং", "এসইও গ্রোথ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CHART_UP, "BG_BUSINESS_TOWER"),
            ViralTheme("কনটেন্ট ক্রিয়েটর স্টুডিও", "Creator Studio Mic", listOf("youtuber", "content creator", "কনটেন্ট ক্রিয়েটর", "ইউটিউবার"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MICROPHONE, "BG_STUDIO_DESK"),
            ViralTheme("ভিডিও এডিটিং টিপস", "Pro Editing Tips", listOf("video editing", "color grade", "ভিডিও এডিটিং", "কালার গ্রেডিং"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_MEME_NEON_GRID"),
            ViralTheme("ভয়েসওভার ও সাউন্ড ডিজাইন", "Audio Mastering SFX", listOf("sound design", "audio mix", "সাউন্ড ডিজাইন", "অডিও মিক্স"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MUSIC_AUDIO, "BG_PRESS_DESK"),
            ViralTheme("চমৎকার ক্যামেরা শট", "Cinematic Camera Angle", listOf("cinematography", "b-roll", "সিনেমাটোগ্রাফি", "ক্যামেরা শট"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CAMERA_MEDIA, "BG_STUDIO_DESK"),
            ViralTheme("ক্রিপ্টো ও ডিজিটাল মুদ্রা", "Blockchain & Fintech", listOf("fintech", "blockchain", "ফিনটেক", "ব্লকচেইন"), StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "BG_DATA_MATRIX_DARK"),
            ViralTheme("মেশিন লার্নিং ডেটা গ্রাফ", "AI Neural Analytics", listOf("ai analytics", "smart model", "স্মার্ট ডেটা", "নিউরাল গ্রাফ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "BG_ML_NEURAL"),
            ViralTheme("গোপন রহস্য উন্মোচন", "Hidden Secret Probe", listOf("hidden truth", "secret story", "গোপন রহস্য", "আড়ালের গল্প"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_SPOOKY_HAUNTED"),
            ViralTheme("ক্রিকেট ও ওয়ার্ল্ড কাপ", "Cricket World Cup Pop", listOf("world cup", "sixer", "বিশ্বকাপ", "ছক্কা", "উইকেট"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY, "BG_SPORTS_ARENA"),
            ViralTheme("ফুটবল ও চ্যাম্পিয়নশিপ", "Football Match Highlight", listOf("championship", "penalty", "পেনাল্টি", "ফাইনাল ম্যাচ"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_SPORTS_ARENA"),
            ViralTheme("অনলাইন আয় ও ফ্রিল্যান্সিং", "Freelancing Success", listOf("freelancing", "remote work", "ফ্রিল্যান্সিং", "অনলাইন আয়"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.LAPTOP_CODE, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("হট ডিল ও প্রাইস ড্রপ", "Flash Sale Price Drop", listOf("discount", "flash sale", "মূল্যছাড়", "বিশেষ অফার"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ECOMMERCE_CART, "BG_SOCIAL_NEON"),
            ViralTheme("লাইফ হ্যাকস ও স্মার্ট টিপস", "Smart Life Hacks", listOf("life hack", "productivity", "লাইফ হ্যাক", "স্মার্ট টিপস"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("ভ্রমণ ও পাহাড়ি অ্যাডভেঞ্চার", "Travel & Mountain Vlog", listOf("travel vlog", "adventure", "ভ্রমণ", "পাহাড়ি সফর"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.SKY_CLOUDS, "BG_HILLS_MIST"),
            ViralTheme("খাদ্য রিভিউ ও স্ট্রিট ফুড", "Food Review Stamp", listOf("food vlog", "street food", "ফুড রিভিউ", "স্ট্রিট ফুড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_PLATE, "BG_COMIC_BURST"),
            ViralTheme("হঠাৎ বিপদ ও সচেতনতা", "Public Safety Warning", listOf("safety tip", "scam alert", "সচেতনতা", "প্রতারক চক্র"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.CYBER_HACK, "BG_CRIME_SIREN"),
            ViralTheme("অপরাধী ধরা পড়ার গল্প", "Culprit Caught Red-Handed", listOf("caught", "bust", "হাতে-নাতে ধরা", "অপরাধী আটক"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HANDCUFFS_ARREST, "BG_CRIME_SIREN"),
            ViralTheme("রাতের রহস্যময় রোমাঞ্চ", "Late Night Mystery", listOf("thriller", "unsolved", "রহস্য রোমাঞ্চ", "অমীমাংসিত"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED"),
            ViralTheme("রোস্ট ও ফানি মিম বক্স", "Roast Comedy Split", listOf("roast clip", "funny edit", "রোস্ট এডিট", "মজার ক্লিপ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            ViralTheme("সাবাস ও বাহবা তালি", "Sarcastic Bravo Stamp", listOf("bravo clap", "funny praise", "সাবাস ভাই", "অসাধারণ নাটক"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "BG_FUNNY_COMIC_POP"),
            ViralTheme("মিথ্যা কথা ধরা মিটার", "Cap Detector Alert", listOf("lying", "false boast", "মিথ্যা বলা", "বড়াই করা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_ROAST_FIRE_DARK"),
            ViralTheme("ভণ্ড ও জোকার এক্সপোজ", "Fake Guru Exposed", listOf("fake guru", "scammer expose", "ভণ্ড গুরু", "জোকারগিরি"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "BG_ROAST_FIRE_DARK"),
            ViralTheme("হাহা লোল পপ বাবল", "LOL Comedy Burst", listOf("lmfao", "rofl", "হাসতে হাসতে", "দমফাটা হাসি"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            ViralTheme("চমকে যাওয়া চোখ মিম", "Wide Eyes Meme React", listOf("shook", "no way", "সত্যি নাকি", "অবাক কাণ্ড"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_MEME_NEON_GRID"),
            ViralTheme("তীব্র ড্রামা প্লট টুইস্ট", "Viral Plot Twist Heart", listOf("betrayed", "shock twist", "চরম টুইস্ট", "ভাঙা হৃদয়"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_DOC_ARCHIVE_SEPIA"),
            ViralTheme("টপ ৫ চমকপ্রদ পরিসংখ্যান", "Top Stat Counter", listOf("ranking stat", "top data", "শীর্ষ তথ্য", "সংখ্যা তালিকা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_DATA_MATRIX_DARK"),
            ViralTheme("সরাসরি সাক্ষাৎকার উক্তি", "Exclusive Interview Quote", listOf("exclusive quote", "interview highlight", "সাক্ষাৎকার উক্তি", "প্রধান বক্তব্য"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_STUDIO_DESK"),
            ViralTheme("বোল্ড কিওয়ার্ড স্ল্যাম", "Kinetic Keyword Pop", listOf("key phrase", "headline pop", "মূল শব্দ", "আকর্ষণীয় শিরোনাম"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_COSMOS_NEBULA"),
            ViralTheme("আলো ঝলমলে ফ্লেয়ার", "Studio Light Burst", listOf("light burst", "glint", "আলোর ঝলক", "গ্লিটার"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_CELEBRATION_PARTY"),
            ViralTheme("গোল্ডেন উৎসব কনফেটি", "Milestone Party Pop", listOf("100k", "1m subs", "১ লাখ", "মাইলফলক উৎসব"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            ViralTheme("৫জি হাই-স্পিড স্ট্রিম", "5G Ultra Stream", listOf("streaming", "5g speed", "লাইভ স্ট্রিম", "দ্রুতগতি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "BG_TECH_CIRCUIT"),
            ViralTheme("ফাইল ট্রান্সফার এয়ারড্রপ", "Instant Share Transfer", listOf("instant share", "wireless", "তাৎক্ষণিক শেয়ার", "ওয়্যারলেস"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("ক্লাউড এআই সার্ভার", "Cloud AI Engine", listOf("cloud engine", "server hub", "ক্লাউড ইঞ্জিন", "ডেটা হাব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_DATA_MATRIX_DARK"),
            ViralTheme("হেলিকপ্টার এয়ার ভিউ", "Aerial Drone Coverage", listOf("aerial view", "chopper cam", "আকাশ দৃশ্য", "এরিয়াল ভিউ"), StickerCategory.AIR_SKY, AnimatedStickerKind.HELICOPTER, "BG_SKY_DAYLIGHT"),
            ViralTheme("উন্নত মেট্রো শহরের গতি", "Smart City Future", listOf("smart city", "skyscrapers", "স্মার্ট শহর", "আধুনিক নগর"), StickerCategory.CITY_ROAD, AnimatedStickerKind.CITY_SKYLINE, "BG_CITY_SUNSET"),
            ViralTheme("সোনালী সকাল ও নতুন দিন", "Fresh Morning Brief", listOf("morning news", "new dawn", "সকালের খবর", "নতুন সকাল"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            ViralTheme("বৃষ্টি ও রোমান্টিক আবহ", "Monsoon Story Mood", listOf("monsoon", "rainy mood", "বর্ষাকাল", "বৃষ্টির দিন"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.STORM_RAIN, "BG_FLOOD_STORM"),
            ViralTheme("সফল নারী নেতৃত্ব", "Women Leadership Story", listOf("women leader", "pioneer", "নারী নেতৃত্ব", "অগ্রদূত"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WOMAN_PERSON, "BG_PEOPLE_COMMUNITY"),
            ViralTheme("তরুণ প্রজন্মের জাগরণ", "Youth Movement Energy", listOf("youth power", "campus story", "তারুণ্যের শক্তি", "যুবসমাজ"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.STUDENT_YOUTH, "BG_COSMOS_NEBULA"),
            ViralTheme("অসহায় মানুষের পাশে", "Kindness & Charity", listOf("kindness", "helping hand", "সহানুভূতি", "মানবতা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHARITY_DONATE, "BG_MEMORIAL_GOLD"),
            ViralTheme("সরকারি প্রজ্ঞাপন ও গাইড", "Official Guideline Note", listOf("guideline", "circular", "নির্দেশিকা", "নীতিমালা"), StickerCategory.GOV_CARD, AnimatedStickerKind.ANNOUNCEMENT_HORN, "BG_PARLIAMENT_GOLD"),
            ViralTheme("আইনি অধিকার ও পরামর্শ", "Legal Rights Guide", listOf("legal rights", "advocate", "আইনি অধিকার", "আইনজীবী"), StickerCategory.GOV_CARD, AnimatedStickerKind.COURT_JUSTICE, "BG_JUSTICE_SCALE"),
            ViralTheme("শান্তি ও সম্প্রীতি বার্তা", "Peace & Harmony Tag", listOf("harmony", "unity", "সম্প্রীতি", "ঐক্য"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("ভোরবেলার আবহাওয়া আপডেট", "Morning Weather Flash", listOf("forecast", "sunrise temp", "আবহাওয়া পূর্বাভাস", "রৌদ্রোজ্জ্বল"), StickerCategory.WATER_SKY, AnimatedStickerKind.RAINBOW_SKY, "BG_SKY_AURORA"),
            ViralTheme("বিদ্যুৎ সাশ্রয় ও টিপস", "Power Saving Tip", listOf("save energy", "power tip", "বিদ্যুৎ সাশ্রয়", "শক্তি সঞ্চয়"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "BG_POWER_GRID"),
            ViralTheme("নদী ও নৌ-ভ্রমণ ব্লগ", "River Cruise & Heritage", listOf("river cruise", "ferry trip", "নৌভ্রমণ", "নদীর পাড়"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.WOODEN_BOAT, "BG_RIVER_PADMA"),
            ViralTheme("তুলনামূলক সুবিধা-অসুবিধা", "Pros & Cons Table", listOf("pros cons", "advantages", "সুবিধা অসুবিধা", "ভালো ও খারাপ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_INFO_CLEAN_SLATE"),
            ViralTheme("টাইমার শেষ মুহূর্ত", "Final Countdown Rush", listOf("last chance", "countdown", "শেষ মুহূর্ত", "সময় ফুরিয়ে"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_TIME_VORTEX"),
            ViralTheme("ম্যাগনিফায়ার ডিটেইল জুম", "Detail Zoom Spotlight", listOf("close up", "clue zoom", "সূক্ষ্ম বিশ্লেষণ", "ক্লোজআপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_RADAR_OPS_DARK"),
            ViralTheme("মজার সাউন্ড পপ কার্ড", "Funny SFX Burst Card", listOf("comic sfx", "boing", "ফানি সাউন্ড", "মজার আওয়াজ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_FUNNY_COMIC_POP")
        ) // 58 themes

        val styles = listOf(
            "Hook" to "হুক",
            "Reel" to "রিল",
            "Flash" to "ফ্ল্যাশ",
            "Zoom" to "জুম",
            "Pop" to "পপ",
            "Vibe" to "ভাইব",
            "Pro" to "প্রো"
        ) // 58 * 7 = 406 items

        val palettes = listOf(
            0xFFEC4899L to 0xFF06B6D4L,
            0xFF06B6D4L to 0xFFFACC15L,
            0xFFE11D48L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFF8B5CF6L to 0xFFEC4899L,
            0xFFF59E0BL to 0xFFFFFFFFL,
            0xFF2563EBL to 0xFFFACC15L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "viral19_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "V$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = th.bg,
                            keywords = th.keywords
                        )
                    )
                }
            }
        }
    }
}
