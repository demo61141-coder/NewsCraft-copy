package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Dedicated "গল্প" (STORYBOOK_2D) Mega Pack — Part 81:
 * Family & Emotional Stories, Village Bengal & 6 Seasons, Kids/School/Science Stories,
 * and Heartwarming Islamic & Inspirational Life Stories.
 * 32 rich Bengali+English archetypes × 42 studio variants = 1,344 concrete entries
 * (134,400+ addressable zero-RAM storybook resources with STORYBOOK_VIRTUAL_MULTIPLIER).
 */
internal object StickerCatalogPart81 {
    private val seeds: List<SeedSpec> = listOf(
        SeedSpec("sb81_mother_sacrifice", "Mother's Endless Love", "মায়ের ভালোবাসা ও ত্যাগের গল্প", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "MOM", "BG_STORYBOOK_RIVER_SUNSET", listOf("মায়ের ভালোবাসা", "মা", "মায়ের গল্প", "মায়ের দোয়া", "মায়ের ত্যাগ", "mother love story")),
        SeedSpec("sb81_father_struggle", "Father's Silent Sacrifice", "বাবার নীরব সংগ্রাম ও ভালোবাসা", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "DAD", "BG_STORYBOOK_RIVER_SUNSET", listOf("বাবার ভালোবাসা", "বাবা", "বাবার সংগ্রাম", "বাবার ত্যাগ", "father sacrifice")),
        SeedSpec("sb81_sibling_bond", "Brother & Sister Love", "ভাই-বোনের মধুর সম্পর্ক ও স্মৃতি", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "SIB", "BG_STORYBOOK_VILLAGE_WARM", listOf("ভাই বোন", "ছোট বোন", "বড় ভাই", "শৈশবের স্মৃতি", "sibling love")),
        SeedSpec("sb81_old_parents_home", "Caring for Elderly Parents", "বৃদ্ধ মা-বাবার খেদমত ও আবেগ", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "ELDR", "BG_STORYBOOK_RIVER_SUNSET", listOf("বৃদ্ধ মা-বাবা", "বৃদ্ধাশ্রম", "সন্তানের ভালোবাসা", "বাবা-মায়ের খেদমত", "elderly parents")),
        SeedSpec("sb81_village_cottage", "Peaceful Bengal Village Home", "ছোট্ট গ্রাম, মাটির ঘর ও সন্ধ্যা", AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE, "VLG", "BG_STORYBOOK_VILLAGE_WARM", listOf("ছোট্ট গ্রাম", "মাটির ঘর", "গ্রামের সন্ধ্যা", "আঁকাবাঁকা মেঠোপথ", "bengal village")),
        SeedSpec("sb81_golden_harvest", "Golden Paddy & Nobanno", "সোনার ধানক্ষেত ও নবান্ন উৎসব", AnimatedStickerKind.STORY_FARM_HARVEST_SEASON, "PADD", "BG_STORYBOOK_VILLAGE_WARM", listOf("ধানক্ষেত", "সোনার ফসল", "কৃষকের হাসি", "নবান্ন উৎসব", "পাকা ধান", "golden harvest")),
        SeedSpec("sb81_monsoon_rain", "Bengal Monsoon Rain Story", "বর্ষাকাল, বৃষ্টি ও কাগজের নৌকা", AnimatedStickerKind.STORY_FARM_HARVEST_SEASON, "RAIN", "BG_STORYBOOK_RIVER_SUNSET", listOf("বর্ষাকাল", "বৃষ্টির দিন", "কাগজের নৌকা", "কদম ফুল", "টিনের চালে বৃষ্টি", "monsoon story")),
        SeedSpec("sb81_winter_morning", "Winter Fog & Date Juice", "শীতের সকাল, কুয়াশা ও পিঠা উৎসব", AnimatedStickerKind.STORY_FARM_HARVEST_SEASON, "WNTR", "BG_STORYBOOK_FOREST_DAWN", listOf("শীতের সকাল", "খেজুরের রস", "পিঠা পুলি", "ভোরের কুয়াশা", "winter village")),
        SeedSpec("sb81_autumn_kashful", "Autumn Sky & White Kashful", "শরতের নীল আকাশ ও কাশফুল", AnimatedStickerKind.STORY_FARM_HARVEST_SEASON, "AUTM", "BG_STORYBOOK_SKY_MEADOW", listOf("শরৎকাল", "কাশফুল", "সাদা মেঘ", "নদীর চর", "autumn kashful")),
        SeedSpec("sb81_spring_flowers", "Spring Blossoms & Cuckoo", "বসন্তকাল, কোকিল ও ফুলের বাগান", AnimatedStickerKind.STORY_FARM_HARVEST_SEASON, "SPRG", "BG_STORYBOOK_SKY_MEADOW", listOf("বসন্তকাল", "কোকিলের ডাক", "ফুলের বাগান", "পলাশ শিমুল", "spring flowers")),
        SeedSpec("sb81_village_school", "Village School & Childhood", "গ্রামের স্কুল, ঘণ্টা ও ছোটবেলা", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "SCHL", "BG_STORYBOOK_SKY_MEADOW", listOf("স্কুলের গল্প", "ছোটবেলার স্কুল", "টিফিন", "স্কুলের বন্ধু", "school days")),
        SeedSpec("sb81_inspiring_teacher", "Beloved Teacher's Guidance", "প্রিয় শিক্ষক ও জীবনের পথপ্রদর্শক", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "TCHR", "BG_STORYBOOK_VILLAGE_WARM", listOf("প্রিয় শিক্ষক", "গুরুজন", "শিক্ষকের উপদেশ", "ছাত্রজীবন", "inspiring teacher")),
        SeedSpec("sb81_curious_student", "Curious Kid & Book Reading", "কৌতূহলী শিশু ও বই পড়ার আনন্দ", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "BOOK", "BG_STORYBOOK_SKY_MEADOW", listOf("ছোটদের গল্প", "শিশুদের গল্প", "বই পড়া", "শেখার আগ্রহ", "kids learning")),
        SeedSpec("sb81_great_scientist", "Great Scientist & Discovery", "বিজ্ঞানীর গল্প ও অবাক আবিষ্কার", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "SCNT", "BG_STORYBOOK_MAGIC_AURORA", listOf("বিজ্ঞানীর গল্প", "নিউটন", "আইনস্টাইন", "এডিসন", "বাল্ব আবিষ্কার", "scientist story")),
        SeedSpec("sb81_space_kids_tale", "Journey to Moon & Planets", "চাঁদের দেশে ভ্রমণ ও সৌরজগৎ", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "MOON", "BG_STORYBOOK_MAGIC_AURORA", listOf("সৌরজগৎ", "চাঁদের দেশ", "গ্রহ নক্ষত্র", "মহাকাশের গল্প", "space kids story")),
        SeedSpec("sb81_nature_water_cycle", "Raindrop's Water Cycle Tale", "বৃষ্টির ফোঁটা ও জলচক্রের গল্প", AnimatedStickerKind.STORY_FARM_HARVEST_SEASON, "WATR", "BG_STORYBOOK_SKY_MEADOW", listOf("জলচক্র", "পানি চক্র", "বৃষ্টির ফোঁটা", "মেঘ থেকে বৃষ্টি", "water cycle story")),
        SeedSpec("sb81_tree_planting", "Little Boy & Mango Tree", "গাছ লাগানো ও প্রকৃতির ভালোবাসা", AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE, "TREE", "BG_STORYBOOK_FOREST_DAWN", listOf("গাছ লাগানো", "বৃক্ষরোপণ", "ছায়া দেওয়া গাছ", "প্রকৃতির দান", "mango tree story")),
        SeedSpec("sb81_good_habits", "Good Habits & Early Rising", "ভালো অভ্যাস, শৃঙ্খলা ও সময়ের মূল্য", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "HABT", "BG_STORYBOOK_SKY_MEADOW", listOf("ভালো অভ্যাস", "সময়ের মূল্য", "সকালে ওঠা", "পরিষ্কার পরিচ্ছন্নতা", "good habits")),
        SeedSpec("sb81_piggy_bank_saving", "Clay Bank & Smart Saving", "মাটির ব্যাংক ও সঞ্চয়ের গল্প", AnimatedStickerKind.STORY_TREASURE_GOLD_FIND, "SAVE", "BG_STORYBOOK_VILLAGE_WARM", listOf("মাটির ব্যাংক", "সঞ্চয়ের গল্প", "মিতব্যয়িতা", "অপচয় না করা", "saving story")),
        SeedSpec("sb81_never_give_up", "Spider & King Bruce Perseverance", "মাকড়সা ও হাল না ছাড়ার গল্প", AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP, "TRY", "BG_STORYBOOK_FOREST_DAWN", listOf("হাল ছেড়ো না", "ব্যর্থতা থেকে সাফল্য", "মাকড়সার জাল", "অধ্যবসায়", "never give up")),
        SeedSpec("sb81_teamwork_win", "Friendship & Sports Teamwork", "দলবদ্ধ চেষ্টা ও জয়ের আনন্দ", AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID, "TEAM", "BG_STORYBOOK_SKY_MEADOW", listOf("দলবদ্ধতা", "খেলার মাঠ", "একসাথে জেতা", "ভালো বন্ধু", "teamwork story")),
        SeedSpec("sb81_kindness_stranger", "Helping Poor & Kind Heart", "অসহায়কে সাহায্য ও মানবতার গল্প", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "KIND", "BG_STORYBOOK_RIVER_SUNSET", listOf("মানবতার গল্প", "অসহায়কে সাহায্য", "ভালো কাজ", "দয়ালু হৃদয়", "kindness story")),
        SeedSpec("sb81_orphan_smile", "Orphan Child & Compassion", "এতিম শিশুর হাসি ও ভালোবাসা", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "ORPH", "BG_STORYBOOK_VILLAGE_WARM", listOf("এতিম শিশু", "মাথায় হাত রাখা", "সাহায্যের হাত", "ভালোবাসার দান", "orphan care")),
        SeedSpec("sb81_prophet_mercy", "Prophet's Kindness & Seerah", "মহানবীর দয়া ও সীরাতের গল্প", AnimatedStickerKind.HADITH_BOOK_CARD, "SEER", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("নবীর গল্প", "সীরাতের গল্প", "মহানবী", "সাহাবিদের গল্প", "ইসলামিক গল্প", "seerah story")),
        SeedSpec("sb81_caliph_umar_justice", "Caliph Umar's Night Patrol", "খলিফা ওমর ও রাতের প্রহরা", AnimatedStickerKind.STORY_WISE_COURT_JUSTICE, "UMAR", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("খলিফা ওমর", "ন্যায়পরায়ণ শাসক", "প্রজার খোঁজ", "আদর্শ শাসন", "caliph umar")),
        SeedSpec("sb81_sabr_tawakkul", "Patience & Trust in Almighty", "সবর, ধৈর্য ও আল্লাহর ওপর ভরসা", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "SABR", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("সবর", "তাওয়াক্কুল", "আল্লাহর ভরসা", "কঠিন পরীক্ষা", "sabr story")),
        SeedSpec("sb81_amanah_milk_seller", "Honest Milk Seller Girl", "সৎ দুধওয়ালী ও আমানতদারিতা", AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL, "MILK", "BG_STORYBOOK_VILLAGE_WARM", listOf("আমানতদারিতা", "দুধে পানি না মেশানো", "সততার গল্প", "হালাল উপার্জন", "honest milk seller")),
        SeedSpec("sb81_tahajjud_peace", "Midnight Prayer & Peace", "রাতের নীরবতা, দোয়া ও প্রশান্তি", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "DUA", "BG_STORY_FIVE_WAQT_NIGHT", listOf("তাহাজ্জুদ", "রাতের দোয়া", "মনের প্রশান্তি", "সিজদা", "night prayer")),
        SeedSpec("sb81_gratitude_shoes", "No Shoes vs No Feet Story", "শোকরিয়া ও জুতার শিক্ষণীয় গল্প", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "SHKR", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("শোকরিয়া", "কৃতজ্ঞতা", "অল্পে সন্তুষ্টি", "আলহামদুলিল্লাহ", "gratitude shoes")),
        SeedSpec("sb81_ramadan_iftar", "Ramadan Lantern & Sharing", "রমজানের ইফতার ও ভাগাভাগি", AnimatedStickerKind.MOSQUE_ISLAMIC, "RMDN", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("রমজানের গল্প", "ইফতার", "রোজাদার", "ঈদের চাঁদ", "ramadan story")),
        SeedSpec("sb81_village_eid", "Village Eid Festival Joy", "গ্রামের ঈদ, নতুন জামা ও কোলাকুলি", AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE, "EID", "BG_STORYBOOK_VILLAGE_WARM", listOf("গ্রামের ঈদ", "ঈদের আনন্দ", "নতুন জামা", "উৎসবের গল্প", "village eid")),
        SeedSpec("sb81_heart_touching_life", "Life Changing Heartwarming Tale", "হৃদয়ছোঁয়া বাস্তব জীবনের গল্প", AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION, "LIFE", "BG_STORYBOOK_RIVER_SUNSET", listOf("বাস্তব গল্প", "হৃদয়ছোঁয়া গল্প", "জীবনের গল্প", "আবেগঘন গল্প", "অনুপ্রেরণার গল্প", "heartwarming story"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandSeeds("sb81", seeds, StickerCategory.STORYBOOK_2D)
    }
}
