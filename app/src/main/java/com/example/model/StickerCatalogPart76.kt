package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Islamic Stories, Prophets' Wisdom, Sahaba Lessons, Akhlaq & Spiritual Reminder Pack (Part 76).
 * Covers Islamic moral tales, Seerah lessons, charity/zakat, honesty, parents' honor,
 * patience (Sabr), gratitude (Shukr), Tawakkul, Mosque/Quran/Hadith stories, Ramadan & Dua.
 */
internal object StickerCatalogPart76 {
    private val islamicStorySeeds: List<SeedSpec> = listOf(
        SeedSpec("isl76_prophets_seerah", "Prophets & Seerah Stories", "নবী-রাসূল ও সীরাতের শিক্ষণীয় গল্প", AnimatedStickerKind.HADITH_BOOK_CARD, "SEER", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("নবীর গল্প", "নবী-রাসূল", "সীরাত", "মহানবী", "রাসূলুল্লাহ", "সাহাবিদের গল্প", "সাহাবি", "খলিফা ওমর", "হযরত আলী", "ইসলামিক গল্প", "prophets story", "seerah", "sahaba"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_sabr_tawakkul", "Patience (Sabr) & Trust in Allah", "ধৈর্য, সবর ও তাওয়াক্কুল", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "SABR", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("সবর", "ধৈর্য", "তাওয়াক্কুল", "আল্লাহর ওপর ভরসা", "কঠিন পরীক্ষা", "ধৈর্যের ফল", "সান্ত্বনা", "sabr", "patience", "tawakkul"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_honesty_amanah", "Islamic Honesty, Amanah & Justice", "সততা, আমানতদারিতা ও ন্যায়বিচার", AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL, "AMNH", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("আমানত", "আমানতদারিতা", "সত্যবাদিতা", "হালাল উপার্জন", "হালাল রিজিক", "হারাম বর্জন", "ইনসাফ", "আখলাক", "honesty islam", "amanah", "halal rizq"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_charity_sadaqah", "Charity, Zakat & Helping Poor", "দান-সদকা, যাকাত ও এতিমের সেবা", AnimatedStickerKind.CHARITY_DONATE, "SDQH", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("সদকা", "দান", "যাকাত", "এতিম", "অসহায়কে সাহায্য", "ফিতরা", "মানবসেবা", "বরকত", "sadaqah", "zakat", "charity"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_parents_honor", "Respecting Mother & Father", "মা-বাবার খেদমত ও দোয়া", AnimatedStickerKind.FAMILY_GROUP, "PRNT", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("মা-বাবা", "বাবা-মা", "বাবা-মায়ের খেদমত", "মায়ের পায়ের নিচে জান্নাত", "বাবার দোয়া", "পিতামাতার খেদমত", "পরিবারের হক", "সন্তানের দায়িত্ব", "parents respect", "mother heaven"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_salah_tahajjud_dua", "Salah, Tahajjud & Night Dua", "নামাজ, তাহাজ্জুদ ও রাতের মোনাজাত", AnimatedStickerKind.SALAH_SUJOOD_CYCLE, "DUA", "BG_STORY_FIVE_WAQT_NIGHT", listOf("তাহাজ্জুদ", "জায়নামাজ", "পাঁচ ওয়াক্ত নামাজ", "সিজদায় কান্না", "রাতের দোয়া", "কবুল দোয়া", "অজু", "tahajjud", "night prayer", "dua"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_tawbah_forgiveness", "Repentance, Forgiveness & Mercy", "তওবা, ক্ষমা ও আল্লাহর রহমত", AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER, "TWBH", "BG_STORY_SPOTLIGHT_REPENTANCE", listOf("তওবা", "ইস্তেগফার", "ক্ষমা", "রহমত", "মাগফিরাত", "গুনাহ মাফ", "জান্নাত", "আখিরাত", "tawbah", "forgiveness", "mercy"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_ramadan_quran_eid", "Ramadan, Quran & Masjid Noor", "রমজান, কুরআন তেলাওয়াত ও মসজিদ", AnimatedStickerKind.MOSQUE_ISLAMIC, "QURN", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("কুরআন তেলাওয়াত", "কুরআনের গল্প", "রমজানুল মোবারক", "শবে কদর", "ইফতার", "সেহরি", "ঈদের আনন্দ", "মসজিদের নূর", "ramadan", "quran", "masjid"), StickerCategory.ISLAMIC_CULTURE),
        SeedSpec("isl76_greed_envy_warning", "Islamic Warning Against Greed & Envy", "লোভ, হিংসা ও গীবত থেকে বাঁচুন", AnimatedStickerKind.STORY_GREED_SHADOW_THOUGHT, "GIBT", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("গীবত", "পরনিন্দা", "হিংসা বিদ্বেষ", "অহংকার পতন", "দুনিয়ার মোহ", "লোভ লালসা", "শয়তানের ধোঁকা", "envy warning", "backbiting", "dunya greed"), StickerCategory.MORAL_STORY_2D),
        SeedSpec("isl76_shukr_gratitude", "Gratitude (Shukr) & Blessings", "শোকরিয়া, আলহামদুলিল্লাহ ও নেয়ামত", AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM, "SHKR", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", listOf("শোকরিয়া", "আলহামদুলিল্লাহ", "নেয়ামত", "সন্তুষ্টি", "সত্যিকারের সম্পদ", "হৃদয়ের ধনী", "shukr", "gratitude", "blessings"), StickerCategory.MORAL_STORY_2D)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("isl76", islamicStorySeeds, StickerCategory.MORAL_STORY_2D)
    }
}
