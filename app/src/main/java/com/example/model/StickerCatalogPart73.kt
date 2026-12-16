package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega "Jana-Ojana" (জানা-অজানা) World Mysteries, Rare Facts, Space, Nature & History Pack (Part 73):
 * Covers endless documentary/explainer/trivia scripts that jump between unexpected topics!
 */
internal object StickerCatalogPart73 {
    private val janaOjanaSeeds: List<SeedSpec> = listOf(
        SeedSpec("jo_bermuda_atlantis", "Bermuda Triangle & Atlantis", "বারমুডা ট্রায়াঙ্গল ও অ্যাটলান্টিস", AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT, "MYST", "BG_COSMOS_NEBULA", listOf("বারমুডা ট্রায়াঙ্গল", "অ্যাটলান্টিস", "অজানা রহস্য", "নিখোঁজ জাহাজ", "bermuda triangle", "atlantis"), StickerCategory.CARTOON_SPOOKY),
        SeedSpec("jo_pyramid_pharaoh", "Pyramids & Pharaoh Secrets", "পিরামিড ও ফারাওদের অজানা রহস্য", AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT, "PYRM", "BG_DOC_ARCHIVE_SEPIA", listOf("মিশরের পিরামিড", "ফারাও", "মমি রহস্য", "প্রাচীন সভ্যতা", "মেসোপটেমিয়া", "সিন্ধু সভ্যতা", "pyramid mystery"), StickerCategory.CARTOON_SPOOKY),
        SeedSpec("jo_blackhole_space", "Black Hole & Deep Universe", "ব্ল্যাক হোল, মহাকাশ ও এলিয়েন", AnimatedStickerKind.ROCKET_SPACE, "SPCE", "BG_SPACE_ORBIT", listOf("ব্ল্যাক হোল", "কৃষ্ণগহ্বর", "মঙ্গল গ্রহ", "সৌরজগৎ", "ছায়াপথ", "মহাবিশ্ব", "ভিনগ্রহী", "এলিয়েন", "ইউএফও", "নাসা", "জেমস ওয়েব", "black hole", "universe", "nasa"), StickerCategory.AIR_SKY),
        SeedSpec("jo_mariana_deepsea", "Mariana Trench & Deep Ocean", "মারিয়ানা ট্রেঞ্চ ও গভীর সমুদ্র", AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT, "DEEP", "BG_DEF_MARITIME_FLEET", listOf("মারিয়ানা ট্রেঞ্চ", "গভীর সমুদ্র", "সমুদ্রের তলদেশ", "টাইটানিক ধ্বংসাবশেষ", "অদ্ভুত সামুদ্রিক প্রাণী", "mariana trench", "deep sea"), StickerCategory.WATER_SKY),
        SeedSpec("jo_weird_nature_phenom", "Rare Nature & Aurora Mystery", "অদ্ভুত প্রকৃতি, অরোরা ও আগ্নেয়গিরি", AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT, "NATR", "BG_COSMOS_NEBULA", listOf("অরোরা বোরিয়ালিস", "ম্যাগনেটিক হিল", "রক্তবৃষ্টি", "আগ্নেয়গিরি", "লাভা", "অ্যামাজন বন", "সাহারা মরুভূমি", "বরফের মহাদেশ", "aurora", "volcano", "amazon forest"), StickerCategory.WATER_SKY),
        SeedSpec("jo_human_body_facts", "Amazing Human Body Facts", "মানবদেহের অবাক করা অজানা তথ্য", AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY, "BODY", "BG_MEDICAL_CLEAN", listOf("মানবদেহের রহস্য", "মস্তিষ্কের ক্ষমতা", "স্বপ্ন কেন দেখি", "চোখের রহস্য", "হৃৎপিণ্ডের তথ্য", "মানুষের ডিএনএ", "human body facts"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("jo_animal_kingdom_rare", "Extraordinary Animals & Wildlife", "অদ্ভুত প্রাণী ও বন্যপ্রাণী তথ্য", AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT, "WILD", "BG_HILLS_MIST", listOf("রয়েল বেঙ্গল টাইগার", "নীল তিমি", "অক্টোপাস", "হাঙর", "কুমির", "ঈগল", "ডাইনোসর", "বিলুপ্ত প্রাণী", "অজানা প্রাণী", "wildlife facts"), StickerCategory.ANIMALS),
        SeedSpec("jo_world_records_firsts", "World Records & Strangest Facts", "বিশ্বরেকর্ড ও অবিশ্বাস্য তথ্য", AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT, "REC", "BG_LUXURY_GOLD_OBSIDIAN", listOf("গিনেস রেকর্ড", "বিশ্বের সবচেয়ে বড়", "বিশ্বের সবচেয়ে ছোট", "বিশ্বের সবচেয়ে ধনী", "সবচেয়ে দ্রুতগামী", "সবচেয়ে উঁচু ভবন", "জানা অজানা", "অবাক তথ্য", "world records", "did you know"), StickerCategory.CARTOON_SPOOKY),
        SeedSpec("jo_ancient_wars_empires", "Ancient Empires & Untold History", "প্রাচীন সাম্রাজ্য ও অজানা ইতিহাস", AnimatedStickerKind.FLAT_BOOK_QUILL, "HIST", "BG_DOC_ARCHIVE_SEPIA", listOf("মুঘল সাম্রাজ্য", "অটোমান সাম্রাজ্য", "রোমান সাম্রাজ্য", "দ্বিতীয় বিশ্বযুদ্ধ", "বাংলার ইতিহাস", "১৯৭১ মুক্তিযুদ্ধ", "১৯৫২ ভাষা আন্দোলন", "ancient history"), StickerCategory.GOV_CARD),
        SeedSpec("jo_money_gold_treasure", "Hidden Treasure & Global Gold", "গুপ্তধন, স্বর্ণ ও বিশ্ব অর্থনীতি", AnimatedStickerKind.FLAT_WALLET_COINS, "GOLD", "BG_LUXURY_GOLD_OBSIDIAN", listOf("গুপ্তধন", "স্বর্ণের খনি", "হীরার খনি", "তেলের খনি", "বৈদেশিক মুদ্রা", "ডলার সংকট", "বিলিয়নিয়ার", "hidden treasure", "gold mine"), StickerCategory.TECH_MONEY),
        SeedSpec("jo_psychology_mind", "Human Psychology & Mind Tricks", "মনোবিজ্ঞান ও মানুষের আচরণ", AnimatedStickerKind.BRAIN_GENIUS_GLOW, "PSYC", "BG_GLASS_NAVY_RAYS", listOf("মনোবিজ্ঞান", "সাইকোলজি", "মানসিক চাপ", "ডিপ্রেশন", "ঘুমের রহস্য", "স্মৃতিশক্তি", "অভ্যাস গঠন", "psychology facts"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("jo_food_secret_science", "Food Secrets & Kitchen Science", "খাবারের অজানা তথ্য ও ভেজাল", AnimatedStickerKind.FOOD_PLATE, "FOOD", "BG_STORY_FOOD_MARKET", listOf("খাবারের অজানা তথ্য", "ভেজাল খাবার", "ফরমালিন", "মধু পরীক্ষা", "চা কফি ইতিহাস", "মসলার ইতিহাস", "food facts"), StickerCategory.TECH_MONEY)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("jo73", janaOjanaSeeds, StickerCategory.CARTOON_SPOOKY)
    }
}
