package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Show-Don't-Tell Cinema Storytelling Diorama Pack (Part 53):
 * High-impact visual action scenes inspired by editorial news animations,
 * documentary explainers, financial flow diagrams, fact-check stamps,
 * tactical pin-drop maps, diplomatic summits, market closures, road barricades,
 * and comic explainer storytelling.
 */
internal object StickerCatalogPart53 {

    private val seeds: List<SeedSpec> = listOf(
        SeedSpec(
            "story_bank_flow_split",
            "Bank & Currency Split Flow",
            "ব্যাংক ও টাকার প্রবাহ",
            AnimatedStickerKind.STORY_BANK_MONEY_FLOW,
            "৳",
            "BG_FINANCE_DARK_GRID",
            listOf(
                "ব্যাংক", "টাকা", "সুদ", "কিস্তি", "গ্রাহক", "মানিব্যাগ", "পকেট খালি", "আয়", "ব্যয়",
                "লেনদেন", "হিসাব", "মুনাফা", "ক্ষতি", "ঋণ", "বিনিয়োগ", "আমানত", "টাকার প্রবাহ",
                "bank", "money flow", "interest", "wallet", "customer", "deposit", "loan", "split", "taka"
            )
        ),
        SeedSpec(
            "story_source_stamp_verify",
            "Verified Source Stack & Stamp",
            "তথ্যসূত্র ও সিলমোহর",
            AnimatedStickerKind.STORY_SOURCE_STAMP_STACK,
            "✓",
            "BG_DOC_ARCHIVE_ROYAL",
            listOf(
                "তথ্যসূত্র", "বাংলাফ্যাক্ট", "ফ্যাক্টচেক", "নিশ্চিত", "যাচাই", "সিলমোহর", "গুজব", "ভুয়া",
                "প্রমাণিত", "প্রতিবেদন", "রিপোর্ট", "তদন্ত", "বাতিল", "নাকচ", "তালিকা", "নথি",
                "fact check", "verified", "source", "stamp", "confirmed", "denied", "false", "report", "audit"
            )
        ),
        SeedSpec(
            "story_tactical_map_pins",
            "Tactical Blueprint Multi-Pin Map",
            "মানচিত্র ও লোকেশন পিন",
            AnimatedStickerKind.STORY_MAP_MULTI_PIN,
            "MAP",
            "BG_DEFENSE_RADAR_GRID",
            listOf(
                "মানচিত্র", "ম্যাপ", "ম্যাপ লোকেশন", "অঞ্চল ম্যাপ", "জেলা ম্যাপ", "উপজেলা ম্যাপ", "সীমান্ত ম্যাপ", "অবস্থান",
                "চিহ্নিত", "বিস্তৃত", "ছড়িয়ে পড়েছে", "রুট ম্যাপ", "কেন্দ্রস্থল",
                "map", "location pins", "multi pin", "border map", "hotspot", "epicenter", "geo zone"
            )
        ),
        SeedSpec(
            "story_cause_sparkline_clock",
            "Cause -> Rising Sparkline & Clock",
            "কারণ-ফলাফল ও সময় গ্রাফ",
            AnimatedStickerKind.STORY_TIMELINE_CLOCK_SPARK,
            "↗",
            "BG_DATA_MATRIX_DARK",
            listOf(
                "সময়ের সাথে", "তীব্রতা", "বেড়েছে", "বৃদ্ধি", "ঊর্ধ্বমুখী", "গ্রাফ", "চার্ট", "ঘড়ি",
                "সময়সীমা", "ডেডলাইন", "কারণ", "ফলাফল", "পরিণতি", "হার বেড়েছে", "রেকর্ড", "প্রবণতা",
                "sparkline", "trend", "rising", "clock", "deadline", "cause and effect", "timeline", "surge"
            )
        ),
        SeedSpec(
            "story_parliament_summit",
            "Parliament & Bilateral Summit",
            "সংসদ ও শীর্ষ বৈঠক",
            AnimatedStickerKind.STORY_SUMMIT_DELEGATES,
            "GOV",
            "BG_DOC_ARCHIVE_ROYAL",
            listOf(
                "বৈঠক", "শীর্ষ বৈঠক", "কূটনীতি", "প্রতিনিধি", "সংসদ", "পার্লামেন্ট", "মন্ত্রণালয়", "সমঝোতা",
                "দ্বিপাক্ষিক", "ত্রিপাক্ষিক", "চুক্তি", "আলোচনা", "সম্মেলন", "রাষ্ট্রদূত", "সফর", "সরকার",
                "summit", "parliament", "delegates", "diplomacy", "bilateral", "trilateral", "talks", "treaty"
            )
        ),
        SeedSpec(
            "story_market_shutter_closed",
            "Shuttered Market & Padlock Stamp",
            "দোকান-বাজার বন্ধ ও তালা",
            AnimatedStickerKind.STORY_SHUTTER_CLOSED_LOCK,
            "বন্ধ",
            "BG_BREAKING_RED_DARK",
            listOf(
                "দোকান বন্ধ", "বাজার বন্ধ", "শাটার", "তালা", "তালাবদ্ধ", "কারখানা বন্ধ", "ধর্মঘট", "হরতাল",
                "অনির্দিষ্টকাল", "স্থগিত", "ব্যবসা বন্ধ", "মার্কেট বন্ধ", "সিলগালা", "বন্ধ ঘোষণা",
                "closed", "shutter", "padlock", "lockdown", "market closed", "shop closed", "sealed", "shutdown"
            )
        ),
        SeedSpec(
            "story_road_barricade_ambulance",
            "Road Barricade, No-Bus & Ambulance",
            "সড়ক অবরোধ ও অ্যাম্বুলেন্স",
            AnimatedStickerKind.STORY_ROAD_BARRICADE_BUS,
            "STOP",
            "BG_BREAKING_RED_DARK",
            listOf(
                "সড়ক অবরোধ", "রাস্তা বন্ধ", "ব্যারিকেড", "বাস বন্ধ", "বাস চলাচল", "যানবাহন বন্ধ", "যানজট",
                "অ্যাম্বুলেন্স", "মহাসড়ক", "অবরোধ", "দুর্ঘটনা", "রোগী আটকা", "পরিবহন ধর্মঘট",
                "barricade", "roadblock", "bus stopped", "ambulance", "traffic jam", "highway blocked", "blockade"
            )
        ),
        SeedSpec(
            "story_comic_clash_bubble",
            "Comic Speaker Thought & Dust Clash",
            "কমিক ভাবনা ও হৈচৈ দৃশ্য",
            AnimatedStickerKind.STORY_COMIC_CLASH_BUBBLE,
            "POW",
            "BG_ROAST_FIRE_DARK",
            listOf(
                "ধস্তাধস্তি", "হৈচৈ", "হাতাহাতি", "তর্কাতর্কি", "রোস্ট", "মজা", "হাস্যকর", "কমিক",
                "কার্টুন", "ভাবনা", "চিন্তা", "আশ্চর্য", "কাণ্ড", "বিতর্ক", "চায়ের দোকান", "গল্প",
                "comic", "roast", "funny", "clash", "scuffle", "thought bubble", "meme", "drama", "argument"
            )
        )
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandSeeds(
            prefix = "s53",
            seeds = seeds,
            category = StickerCategory.ADVANCED_2D
        )
    }
}
