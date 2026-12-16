package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Educational Stories, Science Discovery, Student Habits, History, Space & Logic Pack (Part 77).
 * Covers school/kids educational stories, science experiments, nature cycles, space planets,
 * math/logic puzzles, healthy habits, great inventors/biographies, and motivational learning tales.
 */
internal object StickerCatalogPart77 {
    private val eduStorySeeds: List<SeedSpec> = listOf(
        SeedSpec("edu77_school_lesson_story", "Classroom & Learning Story", "স্কুল, শিক্ষক ও শিক্ষামূলক গল্প", AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP, "EDU", "BG_STORYBOOK_SKY_MEADOW", listOf("শিক্ষামূলক গল্প", "স্কুলের গল্প", "শিক্ষক ও ছাত্র", "পাঠশালা", "বই পড়া", "জ্ঞান অর্জন", "শেখার আনন্দ", "educational story", "classroom", "teacher student"), StickerCategory.SPORTS_EDU),
        SeedSpec("edu77_science_discovery", "Science Experiment & Invention", "বিজ্ঞান আবিষ্কার ও পরীক্ষাগার", AnimatedStickerKind.FLAT_IDEA_BULB, "SCI", "BG_CYBER_BLUE", listOf("বিজ্ঞানের গল্প", "বিজ্ঞানীর গল্প", "আবিষ্কার", "বিজ্ঞানী", "নিউটন", "আইনস্টাইন", "এডিসন", "বৈদ্যুতিক বাতি", "মাধ্যাকর্ষণ", "পরীক্ষাগার", "science story", "inventor", "experiment"), StickerCategory.SPORTS_EDU),
        SeedSpec("edu77_space_solar_planets", "Solar System, Planets & Stars", "সৌরজগৎ, গ্রহ-নক্ষত্র ও মহাকাশ", AnimatedStickerKind.ROCKET_ORBIT_LOOP, "SPCE", "BG_SPACE_ORBIT", listOf("সৌরজগৎ", "পৃথিবী ও চাঁদ", "সূর্য", "মঙ্গল গ্রহ", "বৃহস্পতি", "শনি গ্রহ", "মহাকাশ ভ্রমণ", "নভোচারী", "নক্ষত্র", "solar system", "planets", "astronaut"), StickerCategory.AIR_SKY),
        SeedSpec("edu77_nature_water_cycle", "Water Cycle, Trees & Earth Care", "পানি চক্র, বৃক্ষরোপণ ও প্রকৃতি পাঠ", AnimatedStickerKind.GREEN_TREE, "NATR", "BG_STORYBOOK_FOREST_DAWN", listOf("পানি চক্র", "জলচক্র", "গাছের জীবন", "বৃক্ষরোপণ", "অক্সিজেন", "সালোকসংশ্লেষণ", "প্রকৃতির শিক্ষা", "পরিবেশ রক্ষা", "water cycle", "plant life", "save earth"), StickerCategory.HOUSE_NATURE),
        SeedSpec("edu77_math_logic_puzzle", "Math Tricks & Brain Teasers", "গণিতের মজা, ধাঁধা ও যুক্তি", AnimatedStickerKind.BRAIN_GENIUS_GLOW, "MATH", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("গণিতের গল্প", "অঙ্কের মজা", "বুদ্ধির ধাঁধা", "যুক্তি", "জ্যামিতি", "সংখ্যা", "ব্রেন গেম", "math puzzle", "logic riddle", "brain teaser"), StickerCategory.SPORTS_EDU),
        SeedSpec("edu77_good_habits_kids", "Good Habits, Discipline & Time", "ভালো অভ্যাস, সময়ানুবর্তিতা ও শৃঙ্খলা", AnimatedStickerKind.CHECKLIST_PILLS, "HABT", "BG_STORYBOOK_SKY_MEADOW", listOf("ভালো অভ্যাস", "সময়ের মূল্য", "সকালে ঘুম থেকে ওঠা", "পরিষ্কার পরিচ্ছন্নতা", "সত্য বলা", "বড়দের সম্মান", "নিয়মানুবর্তিতা", "good habits", "time management", "discipline"), StickerCategory.SPORTS_EDU),
        SeedSpec("edu77_health_nutrition_edu", "Healthy Food, Body & Hygiene", "পুষ্টিকর খাবার, ব্যায়াম ও সুস্থ জীবন", AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY, "HLTH", "BG_MEDICAL_CLEAN", listOf("পুষ্টিকর খাবার", "ফলমূল ও শাকসবজি", "হাত ধোয়া", "দাঁত ব্রাশ", "শরীরচর্চা", "ঘুমের গুরুত্ব", "সুস্থ দেহ", "healthy habits", "nutrition education"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("edu77_hardwork_success", "Hard Work, Failure to Success", "কঠোর পরিশ্রম, ব্যর্থতা থেকে সাফল্য", AnimatedStickerKind.SPOTLIGHT_TROPHY, "SUCC", "BG_STORYBOOK_VILLAGE_WARM", listOf("ব্যর্থতা থেকে সাফল্য", "কঠোর পরিশ্রম", "অধ্যবসায়", "চেষ্টা", "লক্ষ্য অর্জন", "হাল ছেড়ো না", "অনুপ্রেরণার গল্প", "never give up", "success story", "motivation"), StickerCategory.SPORTS_EDU),
        SeedSpec("edu77_history_great_leaders", "World History & Great Biographies", "ইতিহাসের গল্প ও মনীষীদের জীবনী", AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "HIST", "BG_DOC_ARCHIVE_SEPIA", listOf("মনীষীদের জীবনী", "ইতিহাসের শিক্ষা", "প্রাচীন সভ্যতা", "মুক্তিযুদ্ধের গল্প", "ভাষা আন্দোলন", "সাহিত্যিক", "কবি নজরুল", "রবীন্দ্রনাথ", "biography", "history lesson"), StickerCategory.TIME_EVENT),
        SeedSpec("edu77_saving_money_kids", "Smart Saving & Financial Literacy", "সঞ্চয়, মিতব্যয়িতা ও বুদ্ধিমান খরচ", AnimatedStickerKind.COIN_STACK_GROW, "SAVE", "BG_STORYBOOK_VILLAGE_WARM", listOf("সঞ্চয়", "মাটির ব্যাংক", "মিতব্যয়িতা", "টাকার মূল্য", "অপচয় রোধ", "বাজেট শেখা", "saving money", "piggy bank", "financial literacy"), StickerCategory.BUSINESS_CORP)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("edu77", eduStorySeeds, StickerCategory.SPORTS_EDU)
    }
}
