package com.example.model

/**
 * 1,042 Islamic Reminder & Bengali Moral 2D Flat-Vector Story Elements:
 * - 6 Animated 2D Diorama Backdrops (village bazaar parable, dusk mosque with lanterns,
 *   5-waqt night clocks, 96-sujood parchment notebook, spotlight repentance, sunrise village)
 * - 12 Curated Hero 2D Character, Prayer, Counter, Hadith, Exam & Moral Contrast Stickers
 * - 64 Domain Seeds × 16 Curated Story Palette & Motion Variants = 1,024 Expanded Elements
 */
object StickerCatalogPart39 {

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

    private fun expandSeeds(
        prefix: String,
        seeds: List<SeedSpec>,
        variants: List<VariantSpec>
    ): List<StickerCatalogEntry> {
        val out = ArrayList<StickerCatalogEntry>(seeds.size * variants.size)
        for (i in seeds.indices) {
            val s = seeds[i]
            for (j in variants.indices) {
                val v = variants[j]
                out.add(
                    sEntry(
                        id = "${prefix}_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = StickerCategory.MORAL_STORY_2D,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + listOf(v.key)
                    )
                )
            }
        }
        return out
    }

    private val storyVariants = listOf(
        VariantSpec("emerald", "Emerald Noor", "সবুজ নূর", 0xFF0F7A4DL, 0xFFF59E0BL, StickerMotion.FLOAT),
        VariantSpec("gold", "Golden Crescent", "সোনালি চাঁদ", 0xFFD97706L, 0xFFFEF3C7L, StickerMotion.PULSE),
        VariantSpec("cream", "Warm Cream", "ক্রিম কার্ড", 0xFF78350FL, 0xFFF6F3EBL, StickerMotion.POP_SPRING),
        VariantSpec("dusk", "Twilight Indigo", "সন্ধ্যার আকাশ", 0xFF4338CAL, 0xFFFBBF24L, StickerMotion.SWING_PENDULUM),
        VariantSpec("midnight", "Tahajjud Navy", "তাহাজ্জুদ রাত", 0xFF1E3A8AL, 0xFF38BDF8L, StickerMotion.FLOAT),
        VariantSpec("maroon", "Bukhari Maroon", "বুখারী মেরুন", 0xFF7F1D1DL, 0xFFF59E0BL, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("sunrise", "Fajr Sunrise", "ফজরের আলো", 0xFFEA580CL, 0xFFFDE047L, StickerMotion.BOUNCE),
        VariantSpec("teal", "Mosque Teal", "মসজিদ টিল", 0xFF0D9488L, 0xFFFCD34DL, StickerMotion.FLOAT),
        VariantSpec("olive", "Madinah Olive", "জয়তুন পাতা", 0xFF3F6212L, 0xFFD9F99DL, StickerMotion.SWING_PENDULUM),
        VariantSpec("parchment", "Notebook Sepia", "খাতার পাতা", 0xFF57534EL, 0xFFD6D3D1L, StickerMotion.GLIDE_RISE),
        VariantSpec("crimson", "Warning Crimson", "সতর্ক লাল", 0xFFB91C1CL, 0xFFFCA5A5L, StickerMotion.SHAKE),
        VariantSpec("violet", "Lantern Violet", "ফানুস বেগুনি", 0xFF6D28D9L, 0xFFFDE68AL, StickerMotion.SWING_PENDULUM),
        VariantSpec("sand", "Desert Sand", "মরু সোনালি", 0xFFA16207L, 0xFFFEF08AL, StickerMotion.GLIDE_RISE),
        VariantSpec("forest", "Village Green", "গ্রাম্য সবুজ", 0xFF15803DL, 0xFF86EFACL, StickerMotion.BOUNCE),
        VariantSpec("espresso", "Warm Espresso", "গাঢ় কফি", 0xFF3A2218L, 0xFFD9B376L, StickerMotion.PULSE),
        VariantSpec("pearl", "Soft Pearl", "মুক্তা সাদা", 0xFF334155L, 0xFFF8FAFCL, StickerMotion.FLOAT)
    )

    private val backgroundEntries = listOf(
        bgEntry(
            id = "p39_bg_moral_bazaar",
            title = "2D Village Bazaar Parable",
            bnTitle = "গ্রামীণ বাজার ২ডি গল্প",
            baseKind = AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE,
            themeId = "BG_STORY_MORAL_BAZAAR",
            primaryArgb = 0xFFD97706L,
            accentArgb = 0xFF16A34AL,
            keywords = listOf("দেশপ্রেম", "গ্রামের বাজার", "বাজারে আলাপ", "নৈতিক গল্প", "কাল্পনিক গল্প", "village bazaar", "moral parable")
        ),
        bgEntry(
            id = "p39_bg_mosque_lanterns_dusk",
            title = "2D Mosque & Lanterns Dusk",
            bnTitle = "মসজিদ ও ফানুস সন্ধ্যার আকাশ",
            baseKind = AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            themeId = "BG_STORY_MOSQUE_LANTERNS_DUSK",
            primaryArgb = 0xFF4338CAL,
            accentArgb = 0xFFFBBF24L,
            keywords = listOf("মসজিদ", "ফানুস", "জায়নামাজ", "দুই সিজদা", "দোয়া", "রমজান", "mosque lanterns", "ramadan dusk")
        ),
        bgEntry(
            id = "p39_bg_five_waqt_night",
            title = "2D Five Waqt Night Sky",
            bnTitle = "পাঁচ ওয়াক্ত রাতের মসজিদ",
            baseKind = AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER,
            themeId = "BG_STORY_FIVE_WAQT_NIGHT",
            primaryArgb = 0xFF1E3A8AL,
            accentArgb = 0xFFF59E0BL,
            keywords = listOf("পাঁচ ওয়াক্ত", "নামাজ", "রাকাত", "ফজর", "যোহর", "আসর", "মাগরিব", "এশা", "five waqt", "salah night")
        ),
        bgEntry(
            id = "p39_bg_notebook_parchment_grid",
            title = "2D Parchment 96-Sujood Grid",
            bnTitle = "৯৬ সেজদা হিসাবের খাতা",
            baseKind = AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            themeId = "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
            primaryArgb = 0xFF0F7A4DL,
            accentArgb = 0xFFF6F3EBL,
            keywords = listOf("৯৬ সেজদা", "৯৬ সিজদা", "৪৮ রাকাত", "খাতার হিসাব", "আমলনামা", "sujood grid", "parchment notebook")
        ),
        bgEntry(
            id = "p39_bg_spotlight_repentance",
            title = "2D Spotlight Repentance Mat",
            bnTitle = "তওবা ও স্পটলাইট জায়নামাজ",
            baseKind = AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            themeId = "BG_STORY_SPOTLIGHT_REPENTANCE",
            primaryArgb = 0xFF3A2218L,
            accentArgb = 0xFFF59E0BL,
            keywords = listOf("তওবা", "ইবলিশ", "শয়তান", "অনুতাপ", "ক্ষমা", "আত্মশুদ্ধি", "repentance spotlight", "taubah")
        ),
        bgEntry(
            id = "p39_bg_sunrise_gratitude_village",
            title = "2D Sunrise Gratitude Village",
            bnTitle = "সূর্যোদয় ও শোকরিয়া গ্রাম",
            baseKind = AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER,
            themeId = "BG_STORY_SUNRISE_GRATITUDE_VILLAGE",
            primaryArgb = 0xFFEA580CL,
            accentArgb = 0xFF15803DL,
            keywords = listOf("আলহামদুলিল্লাহ", "শোকরিয়া", "সন্তুষ্টি", "সূর্যোদয়", "কৃতজ্ঞতা", "sunrise village", "gratitude")
        )
    )

    private val curatedHeroEntries = listOf(
        sEntry(
            id = "p39_hero_salah_sujood",
            title = "Salah Jalsa to Sujood 2D",
            bnTitle = "নামাজে সিজদা ও জলসা",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            emblem = "",
            primaryArgb = 0xFF0F7A4DL,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.FLOAT,
            sceneBgTheme = "BG_STORY_MOSQUE_LANTERNS_DUSK",
            keywords = listOf("সিজদা", "সেজদা", "জলসা", "জায়নামাজ", "দুই সিজদা", "নামাজ", "আল্লাহু আকবার", "রাব্বিগফিরলি", "sujood", "salah")
        ),
        sEntry(
            id = "p39_hero_five_waqt_clocks",
            title = "Five Waqt 48 Rakat Clocks",
            bnTitle = "পাঁচ ওয়াক্ত ৪৮ রাকাত",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER,
            emblem = "",
            primaryArgb = 0xFF1E3A8AL,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_STORY_FIVE_WAQT_NIGHT",
            keywords = listOf("পাঁচ ওয়াক্ত", "৪৮ রাকাত", "রাকাত", "ফজর", "যোহর", "আসর", "মাগরিব", "এশা", "নামাজের সময়", "five waqt", "rakat")
        ),
        sEntry(
            id = "p39_hero_sujood_grid_96",
            title = "96 Sujood Matrix Counter",
            bnTitle = "৯৬টি সেজদা হিসাব বোর্ড",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            emblem = "",
            primaryArgb = 0xFF0F7A4DL,
            accentArgb = 0xFFB91C1CL,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
            keywords = listOf("৯৬ সেজদা", "৯৬ সিজদা", "হারানো সেজদা", "বাকি সেজদা", "কাজা নামাজ", "একদিন নামাজ", "আমলনামা", "sujood grid", "missed prayer")
        ),
        sEntry(
            id = "p39_hero_dua_hands",
            title = "Dua Raised Hands 2D",
            bnTitle = "মোনাজাত ও আলহামদুলিল্লাহ",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER,
            emblem = "",
            primaryArgb = 0xFF0D9488L,
            accentArgb = 0xFFFBBF24L,
            motion = StickerMotion.FLOAT,
            sceneBgTheme = "BG_STORY_SUNRISE_GRATITUDE_VILLAGE",
            keywords = listOf("দোয়া", "মোনাজাত", "আলহামদুলিল্লাহ", "সুবহানাল্লাহ", "শোকরিয়া", "কৃতজ্ঞতা", "ক্ষমা", "তওবা", "রহমত", "dua", "alhamdulillah")
        ),
        sEntry(
            id = "p39_hero_character_walk",
            title = "Sad Villager Raincloud Walk",
            bnTitle = "চিন্তিত পথিক ও বৃষ্টিমেঘ",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MORAL_CHARACTER_WALK,
            emblem = "",
            primaryArgb = 0xFF475569L,
            accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.GLIDE_RISE,
            sceneBgTheme = "BG_STORY_SUNRISE_GRATITUDE_VILLAGE",
            keywords = listOf("দুঃখ", "হতাশা", "অভাব", "দারিদ্র্য", "জুতো", "পথিক", "হাঁটা", "কষ্ট", "দুশ্চিন্তা", "sad walk", "raincloud")
        ),
        sEntry(
            id = "p39_hero_hadith_book",
            title = "Sahih Bukhari Hadith Book",
            bnTitle = "সহীহ বুখারী ও হাদিস",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.HADITH_BOOK_CARD,
            emblem = "",
            primaryArgb = 0xFF7F1D1DL,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.HEARTBEAT_DOUBLE,
            sceneBgTheme = "BG_STORY_MOSQUE_LANTERNS_DUSK",
            keywords = listOf("হাদিস", "বুখারী", "সহীহ বুখারী", "সহীহ মুসলিম", "কুরআন", "আল-কুরআন", "আয়াত", "সুন্নাহ", "নবীজি", "রাসূল", "hadith", "bukhari")
        ),
        sEntry(
            id = "p39_hero_exam_check",
            title = "Life Exam Question to Check",
            bnTitle = "জীবনের পরীক্ষা ও ধৈর্য",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MORAL_EXAM_CHECK_CARD,
            emblem = "",
            primaryArgb = 0xFF0F7A4DL,
            accentArgb = 0xFFD97706L,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
            keywords = listOf("পরীক্ষা", "সবর", "ধৈর্য", "উত্তীর্ণ", "সফল", "উপলব্ধি", "শিক্ষা", "নৈতিকতা", "life test", "sabr")
        ),
        sEntry(
            id = "p39_hero_emerald_gem",
            title = "True Wealth Emerald Gem",
            bnTitle = "সত্যিকারের সম্পদ সন্তুষ্টি",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM,
            emblem = "",
            primaryArgb = 0xFF0F7A4DL,
            accentArgb = 0xFF6EE7B7L,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_STORY_SUNRISE_GRATITUDE_VILLAGE",
            keywords = listOf("সন্তুষ্টি", "সম্পদ", "মনের শান্তি", "প্রশান্তি", "তৃপ্তি", "অন্তরের ধন", "রিযিক", "রিজিক", "contentment", "true wealth")
        ),
        sEntry(
            id = "p39_hero_village_dialogue",
            title = "Village Moral Dialogue 2D",
            bnTitle = "গ্রামে দুইজনের নৈতিক আলাপ",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE,
            emblem = "",
            primaryArgb = 0xFFD97706L,
            accentArgb = 0xFF0F7A4DL,
            motion = StickerMotion.FLOAT,
            sceneBgTheme = "BG_STORY_MORAL_BAZAAR",
            keywords = listOf("দেশপ্রেম", "কথোপকথন", "আলাপ", "পরামর্শ", "প্রতিবেশী", "মা-বাবা", "উপদেশ", "ভালোবাসা", "গল্প", "moral dialogue", "parable")
        ),
        sEntry(
            id = "p39_hero_split_contrast",
            title = "Moral Split Contrast Book vs Stick",
            bnTitle = "ভালো বনাম মন্দ তুলনা",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD,
            emblem = "",
            primaryArgb = 0xFF0F7A4DL,
            accentArgb = 0xFFB91C1CL,
            motion = StickerMotion.GLIDE_RISE,
            sceneBgTheme = "BG_STORY_MORAL_BAZAAR",
            keywords = listOf("সত্য বনাম মিথ্যা", "ভালো বনাম মন্দ", "বই বনাম লাঠি", "পার্থক্য", "ন্যায় বনাম অন্যায়", "অহংকার", "বিনয়", "moral contrast")
        ),
        sEntry(
            id = "p39_hero_iblis_warning",
            title = "Single Sujood Repentance Warning",
            bnTitle = "ইবলিশ ও একটি সেজদার শিক্ষা",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            emblem = "⚠",
            primaryArgb = 0xFFB91C1CL,
            accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.SHAKE,
            sceneBgTheme = "BG_STORY_SPOTLIGHT_REPENTANCE",
            keywords = listOf("ইবলিশ", "শয়তান", "অহংকার", "গুনাহ", "পাপ", "জাহান্নাম", "ভয়", "হুশিয়ারি", "iblis", "shaitan")
        ),
        sEntry(
            id = "p39_hero_istighfar_forgiveness",
            title = "Istighfar Between Two Sujood",
            bnTitle = "ইস্তেগফার ও হেদায়াত দোয়া",
            category = StickerCategory.MORAL_STORY_2D,
            baseKind = AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER,
            emblem = "☽",
            primaryArgb = 0xFF4338CAL,
            accentArgb = 0xFFFDE047L,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_STORY_MOSQUE_LANTERNS_DUSK",
            keywords = listOf("ইস্তেগফার", "আস্তাগফিরুল্লাহ", "হেদায়াত", "মাগফিরাত", "সুস্থতা", "আফিয়াত", "istighfar", "hidayah")
        )
    )

    private val seeds = listOf(
        // Salah & Worship (16 seeds)
        SeedSpec("fajr_prayer", "Fajr Salah Dawn", "ফজরের নামাজ", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "ফজর", "BG_STORY_FIVE_WAQT_NIGHT", listOf("ফজর", "ভোরের নামাজ", "fajr")),
        SeedSpec("dhuhr_prayer", "Dhuhr Salah Noon", "যোহরের নামাজ", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "যোহর", "BG_STORY_FIVE_WAQT_NIGHT", listOf("যোহর", "দুপুরের নামাজ", "dhuhr")),
        SeedSpec("asr_prayer", "Asr Salah Afternoon", "আসরের নামাজ", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "আসর", "BG_STORY_FIVE_WAQT_NIGHT", listOf("আসর", "বিকেলের নামাজ", "asr")),
        SeedSpec("maghrib_prayer", "Maghrib Salah Dusk", "মাগরিবের নামাজ", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "মাগরিব", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("মাগরিব", "সন্ধ্যার নামাজ", "maghrib")),
        SeedSpec("isha_prayer", "Isha Salah Night", "এশার নামাজ", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "এশা", "BG_STORY_FIVE_WAQT_NIGHT", listOf("এশা", "রাতের নামাজ", "isha")),
        SeedSpec("tahajjud_mat", "Tahajjud Night Prayer", "তাহাজ্জুদ নামাজ", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "তাহাজ্জুদ", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("তাহাজ্জুদ", "গভীর রাত", "tahajjud")),
        SeedSpec("jummah_blessing", "Jummah Mubarak Day", "জুমার নামাজ", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "জুমা", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("জুমা", "জুমাবার", "খুতবা", "jummah")),
        SeedSpec("taraweeh_night", "Taraweeh Ramadan", "তারাবীহ নামাজ", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "তারাবীহ", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("তারাবীহ", "রমজান", "taraweeh")),
        SeedSpec("sujood_humility", "Sujood Humility", "বিনীত সিজদা", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "সিজদা", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("বিনীত সিজদা", "সিজদায় দোয়া", "humble sujood")),
        SeedSpec("jalsa_pause", "Jalsa Sitting Dua", "জলসায় দোয়া", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "জলসা", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("জলসা", "বৈঠক", "তাশাহহুদ", "jalsa")),
        SeedSpec("wudu_purity", "Wudu Purity Glow", "ওজুর পবিত্রতা", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "ওজু", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("ওজু", "অজু", "পবিত্রতা", "wudu")),
        SeedSpec("adhan_call", "Adhan Prayer Call", "আজানের ধ্বনি", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "আজান", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("আজান", "আযান", "ইকামত", "adhan")),
        SeedSpec("jamaat_row", "Mosque Jamaat Row", "জামাতে নামাজ", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "জামাত", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("জামাত", "ইমাম", "মুক্তাদি", "jamaat")),
        SeedSpec("qaza_reminder", "Qaza Prayer Alert", "কাজা নামাজ", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "কাজা", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("কাজা", "নামাজ ছাড়া", "qaza")),
        SeedSpec("sunnah_rakat", "Sunnah Rakat Count", "সুন্নত রাকাত", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "সুন্নত", "BG_STORY_FIVE_WAQT_NIGHT", listOf("সুন্নত রাকাত", "নফল", "ফরজ", "sunnah rakat")),
        SeedSpec("witr_qunoot", "Witr Qunoot Dua", "বিতর ও কুনূত", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "বিতর", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("বিতর", "দোয়া কুনূত", "witr")),

        // Sujood Math & Reflection Counters (10 seeds)
        SeedSpec("daily_48_rakat", "Daily 48 Rakat Card", "দৈনিক ৪৮ রাকাত", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "৪৮", "BG_STORY_FIVE_WAQT_NIGHT", listOf("৪৮ রাকাত", "দৈনিক রাকাত", "48 rakat")),
        SeedSpec("daily_96_sujood", "Daily 96 Sujood Grid", "দৈনিক ৯৬ সেজদা", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "৯৬", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("৯৬ সেজদা", "৯৬ সিজদা", "96 sujood")),
        SeedSpec("weekly_672_sujood", "Weekly 672 Sujood", "সাপ্তাহিক ৬৭২ সেজদা", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "৬৭২", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("৬৭২ সেজদা", "সাপ্তাহিক আমল", "weekly sujood")),
        SeedSpec("monthly_2880_sujood", "Monthly 2880 Sujood", "মাসিক ২৮৮০ সেজদা", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "২৮৮০", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("২৮৮০ সেজদা", "মাসিক হিসাব", "monthly sujood")),
        SeedSpec("yearly_sujood", "Yearly Sujood Ledger", "বাৎসরিক সেজদা", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "৩৬৫", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("৩৬৫ দিন", "বছরের হিসাব", "yearly sujood")),
        SeedSpec("amalnama_book", "Book of Deeds Ledger", "আমলনামার খাতা", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "আমল", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("আমলনামা", "নেকি", "হিসাব নিকাশ", "deeds ledger")),
        SeedSpec("one_day_missed", "One Day Missed Cross", "একদিন নামাজ মিস", AnimatedStickerKind.MISSED_SUJOOD_GRID_96, "১ দিন", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("একদিন নামাজ", "হারানো দিন", "one day missed")),
        SeedSpec("life_countdown", "Life Days Passing", "দিনের পর দিন", AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER, "দিন", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("দিনের পর দিন", "আয়ু", "ক্ষণস্থায়ী", "life passing")),
        SeedSpec("qiyamah_account", "Qiyamah Accountability", "কিয়ামতের হিসাব", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "হিসাব", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("কিয়ামত", "আখিরাত", "কবর", "পরকাল", "akhirah")),
        SeedSpec("single_sujood_test", "Single Sujood Test", "একটি সেজদার পরীক্ষা", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "১ সেজদা", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("একটি সেজদা", "এক সেজদা", "single sujood")),

        // Dua, Dhikr & Spiritual Texts (14 seeds)
        SeedSpec("sahih_bukhari", "Sahih Bukhari Ref", "সহীহ বুখারী শরীফ", AnimatedStickerKind.HADITH_BOOK_CARD, "বুখারী", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("বুখারী", "সহীহ বুখারী", "bukhari")),
        SeedSpec("sahih_muslim", "Sahih Muslim Ref", "সহীহ মুসলিম শরীফ", AnimatedStickerKind.HADITH_BOOK_CARD, "মুসলিম", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("সহীহ মুসলিম", "হাদিস শরীফ", "sahih muslim")),
        SeedSpec("quran_recite", "Quran Tilawat Card", "কুরআন তিলাওয়াত", AnimatedStickerKind.HADITH_BOOK_CARD, "কুরআন", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("তিলাওয়াত", "সূরা", "কুরআন মাজীদ", "quran tilawat")),
        SeedSpec("tirmidhi_hadith", "Jami Tirmidhi Card", "তিরমিযী শরীফ", AnimatedStickerKind.HADITH_BOOK_CARD, "তিরমিযী", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("তিরমিযী", "আবু দাউদ", "tirmidhi")),
        SeedSpec("alhamdulillah_dhikr", "Alhamdulillah Praise", "আলহামদুলিল্লাহ জিকির", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "শোকর", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("আলহামদুলিল্লাহ", "প্রশংসা", "alhamdulillah")),
        SeedSpec("subhanallah_dhikr", "Subhanallah Glory", "সুবহানাল্লাহ জিকির", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "তাসবীহ", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("সুবহানাল্লাহ", "তাসবীহ", "subhanallah")),
        SeedSpec("astaghfirullah_dhikr", "Astaghfirullah Mercy", "আস্তাগফিরুল্লাহ তওবা", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "তওবা", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("আস্তাগফিরুল্লাহ", "তওবা", "astaghfirullah")),
        SeedSpec("durood_sharif", "Durood Sharif Card", "দরূদ শরীফ", AnimatedStickerKind.HADITH_BOOK_CARD, "দরূদ", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("দরূদ", "দরূদ শরীফ", "durood")),
        SeedSpec("tawakkul_trust", "Tawakkul Trust Allah", "তাওয়াক্কুল ও ভরসা", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "ভরসা", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("তাওয়াক্কুল", "ভরসা", "tawakkul")),
        SeedSpec("sadaqah_charity", "Sadaqah & Zakat", "সদকা ও দান", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "সদকা", "BG_STORY_MORAL_BAZAAR", listOf("সদকা", "দান", "যাকাত", "এতিম", "sadaqah", "zakat")),
        SeedSpec("ramadan_fast", "Ramadan Roza Card", "রোজা ও ইফতার", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "রোজা", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("রোজা", "ইফতার", "সেহরি", "সিয়াম", "roza")),
        SeedSpec("laylatul_qadr", "Laylatul Qadr Night", "শবে কদর রাত", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "কদর", "BG_STORY_FIVE_WAQT_NIGHT", listOf("শবে কদর", "লাইলাতুল কদর", "qadr")),
        SeedSpec("jannah_reward", "Jannah Peace Reward", "জান্নাতের পুরস্কার", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "জান্নাত", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("জান্নাত", "বেহেশত", "সাওয়াব", "jannah")),
        SeedSpec("rizq_barakah", "Rizq & Barakah Glow", "রিজিক ও বরকত", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "বরকত", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("বরকত", "রিজিক", "হালাল উপার্জন", "barakah")),

        // Gratitude, Inner Wealth & Life Tests (12 seeds)
        SeedSpec("qanaat_gem", "Qanaat Contentment", "কানাআত ও সন্তুষ্টি", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "সন্তুষ্টি", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("কানাআত", "সন্তুষ্টি", "অল্পে তুষ্ট", "qanaat")),
        SeedSpec("heart_peace", "Tranquil Heart Noor", "অন্তরের প্রশান্তি", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "শান্তি", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("অন্তরের শান্তি", "সকীনা", "প্রশান্তি", "heart peace")),
        SeedSpec("sabr_check", "Sabr Patience Pass", "সবরের পুরস্কার", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "সবর", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("সবর", "ধৈর্যধারণ", "sabr")),
        SeedSpec("shukr_check", "Shukr Gratitude Pass", "শোকরিয়ার শিক্ষা", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "শোকর", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("শোকর", "কৃতজ্ঞ", "অকৃতজ্ঞ", "shukr")),
        SeedSpec("niamat_blessing", "Count Your Blessings", "আল্লাহর নেয়ামত", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "নেয়ামত", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("নেয়ামত", "নিয়ামত", "অনুগ্রহ", "blessings")),
        SeedSpec("shoes_parable", "No Shoes Parable", "জুতো না থাকার গল্প", AnimatedStickerKind.MORAL_CHARACTER_WALK, "উপলব্ধি", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("জুতো", "পা নেই", "খালি পা", "shoes parable")),
        SeedSpec("rain_sadness", "Overcoming Hardship", "দুঃখের মেঘ কাটা", AnimatedStickerKind.MORAL_CHARACTER_WALK, "কষ্ট", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("বিপদ", "মুসিবত", "হতাশা", "hardship")),
        SeedSpec("hope_sunrise", "Hope After Hardship", "কষ্টের পর স্বস্তি", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "স্বস্তি", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("স্বস্তি", "আশার আলো", "ease after hardship")),
        SeedSpec("sincere_niyyah", "Pure Intention Check", "বিশুদ্ধ নিয়ত", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "নিয়ত", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("নিয়ত", "ইখলাস", "আন্তরিকতা", "niyyah")),
        SeedSpec("ikhlas_jewel", "Ikhlas Sincerity Gem", "ইখলাসের রত্ন", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "ইখলাস", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("ইখলাস", "নিষ্ঠা", "ikhlas")),
        SeedSpec("greed_trap", "Greed vs Sufficiency", "লোভ বনাম তৃপ্তি", AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD, "লোভ", "BG_STORY_MORAL_BAZAAR", listOf("লোভ", "লালসা", "অহমিকা", "greed")),
        SeedSpec("envy_cure", "Hasad Envy Remedy", "হিংসা থেকে মুক্তি", AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD, "উদারতা", "BG_STORY_MORAL_BAZAAR", listOf("হিংসা", "বিদ্বেষ", "ক্ষমাশীলতা", "envy cure")),

        // Bengali Moral Parables & Character Dialogues (12 seeds)
        SeedSpec("patriotism_talk", "True Patriotism Talk", "সত্যিকারের দেশপ্রেম", AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE, "দেশপ্রেম", "BG_STORY_MORAL_BAZAAR", listOf("দেশপ্রেম", "দেশের ভালোবাসা", "সচেতন নাগরিক", "patriotism talk")),
        SeedSpec("book_vs_stick", "Book vs Stick Lesson", "কলম বনাম লাঠি", AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD, "শিক্ষা", "BG_STORY_MORAL_BAZAAR", listOf("বই বনাম লাঠি", "জ্ঞান বনাম বল", "শিক্ষার আলো", "book vs stick")),
        SeedSpec("parents_respect", "Respecting Parents", "মা-বাবার খেদমত", AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE, "মা-বাবা", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("মা-বাবা", "পিতা-মাতা", "বৃদ্ধ মা", "বাবার দোয়া", "parents respect")),
        SeedSpec("neighbor_rights", "Neighbor Kindness", "প্রতিবেশীর হক", AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE, "হক", "BG_STORY_MORAL_BAZAAR", listOf("প্রতিবেশী", "আত্মীয়তা", "সম্প্রীতি", "neighbor rights")),
        SeedSpec("honesty_trade", "Honest Shopkeeper", "সৎ ব্যবসায়ী", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "সততা", "BG_STORY_MORAL_BAZAAR", listOf("সততা", "আমানত", "ওজনে কম", "honest trade")),
        SeedSpec("truth_vs_lie", "Truth vs Falsehood", "সত্য ও মিথ্যার পার্থক্য", AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD, "সত্য", "BG_STORY_MORAL_BAZAAR", listOf("সত্যবাদিতা", "মিথ্যা পরিহার", "truth vs lie")),
        SeedSpec("humility_vs_ego", "Humility vs Arrogance", "বিনয় বনাম অহংকার", AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD, "বিনয়", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("বিনয়", "নম্রতা", "অহংকার পতন", "humility")),
        SeedSpec("good_character", "Noble Akhlaq Moral", "উত্তম আখলাক", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "আখলাক", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("আখলাক", "চরিত্র", "সদাচরণ", "akhlaq")),
        SeedSpec("elder_wisdom", "Elder Village Advice", "মুরুব্বির উপদেশ", AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE, "উপদেশ", "BG_STORY_MORAL_BAZAAR", listOf("মুরুব্বি", "উপদেশ", "প্রজ্ঞা", "elder advice")),
        SeedSpec("help_poor", "Helping the Needy", "গরিবের পাশে দাঁড়ানো", AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE, "সহায়তা", "BG_STORY_MORAL_BAZAAR", listOf("গরিব", "অসহায়", "মানবতা", "সহানুভূতি", "help needy")),
        SeedSpec("anger_control", "Controlling Anger", "রাগ নিয়ন্ত্রণ", AnimatedStickerKind.MORAL_EXAM_CHECK_CARD, "সংযম", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("রাগ", "ক্রোধ", "সংযম", "anger control")),
        SeedSpec("backbiting_stop", "Avoid Backbiting", "গীবত বর্জন", AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD, "গীবত", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("গীবত", "পরনিন্দা", "সংযত ভাষা", "backbiting"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        backgroundEntries + curatedHeroEntries + expandSeeds("p39_moral2d", seeds, storyVariants)
    }
}
