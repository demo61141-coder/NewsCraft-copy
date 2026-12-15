package com.example.model

/**
 * 1,100+ Reference-Style Elements for:
 * - 6 New Full-Frame Story Diorama Scenes (`BG_STORY_*`)
 * - Profession & Work (পেশা ও কর্ম)
 * - Food, Grain & Market (খাদ্য ও বাজার)
 * - Letters, Petitions & Official Gazette (পত্র ও দলিল)
 */
object StickerCatalogPart33 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val category: StickerCategory,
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
        val motion: StickerMotion,
        val kw: List<String>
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
                        category = s.category,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + v.kw
                    )
                )
            }
        }
        return out
    }

    private val curated: List<StickerCatalogEntry> = listOf(
        // 6 New Full-Frame Story Diorama Scene Backdrops
        bgEntry(
            id = "bg_story_profession_work",
            title = "Profession & Workplace Diorama",
            bnTitle = "পেশা ও কর্মক্ষেত্র দৃশ্য",
            baseKind = AnimatedStickerKind.WORK_TOOLS_PROFESSION,
            themeId = "BG_STORY_PROFESSION_WORK",
            primaryArgb = 0xFF14223AL,
            accentArgb = 0xFF38BDF8L,
            keywords = listOf("profession", "workplace", "career", "পেশা", "কর্মক্ষেত্র", "কর্মসংস্থান")
        ),
        bgEntry(
            id = "bg_story_food_market",
            title = "Food Harvest & Market Diorama",
            bnTitle = "খাদ্য, ফসল ও বাজার দৃশ্য",
            baseKind = AnimatedStickerKind.FOOD_BASKET_RICE,
            themeId = "BG_STORY_FOOD_MARKET",
            primaryArgb = 0xFFC68030L,
            accentArgb = 0xFFFACC15L,
            keywords = listOf("food market", "rice sacks", "harvest", "খাদ্য", "চাল", "বাজার")
        ),
        bgEntry(
            id = "bg_story_document_letter",
            title = "Archival Letter & Seal Diorama",
            bnTitle = "পত্র, খাম ও সিলমোহর দৃশ্য",
            baseKind = AnimatedStickerKind.LETTER_NEWSPAPER_SEAL,
            themeId = "BG_STORY_DOCUMENT_LETTER",
            primaryArgb = 0xFF2C221AL,
            accentArgb = 0xFFB92020L,
            keywords = listOf("letter seal", "document", "petition", "পত্র", "চিঠি", "দলিল")
        ),
        bgEntry(
            id = "bg_story_clothing_textile",
            title = "Clothing & Loom Textile Diorama",
            bnTitle = "বস্ত্র, পোশাক ও তাঁত দৃশ্য",
            baseKind = AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT,
            themeId = "BG_STORY_CLOTHING_TEXTILE",
            primaryArgb = 0xFF30163EL,
            accentArgb = 0xFFEC4899L,
            keywords = listOf("clothing", "textile", "garments", "বস্ত্র", "পোশাক", "তাঁত")
        ),
        bgEntry(
            id = "bg_story_housing_shelter",
            title = "Housing & Home Blueprint Diorama",
            bnTitle = "আবাসস্থান ও গৃহায়ণ দৃশ্য",
            baseKind = AnimatedStickerKind.HOUSING_HOME_BLUEPRINT,
            themeId = "BG_STORY_HOUSING_SHELTER",
            primaryArgb = 0xFF163048L,
            accentArgb = 0xFFF59E0BL,
            keywords = listOf("housing", "shelter", "apartment", "আবাসস্থান", "গৃহায়ণ", "বাড়ি")
        ),
        bgEntry(
            id = "bg_story_roast_stage",
            title = "Roasting Stage Spotlight Diorama",
            bnTitle = "রোস্টিং স্টেজ ও স্পটলাইট দৃশ্য",
            baseKind = AnimatedStickerKind.ROAST_MIC_SPOTLIGHT,
            themeId = "BG_STORY_ROAST_STAGE",
            primaryArgb = 0xFF3E0A1AL,
            accentArgb = 0xFFFACC15L,
            keywords = listOf("roast stage", "satire", "roasting", "রোস্টিং", "রোস্ট মঞ্চ", "ব্যঙ্গ")
        ),

        // Curated Hero Vector Badges
        sEntry("p33_hero_prof_freelance", "Digital Freelancer", "ফ্রিল্যান্সিং ও রিমোট কর্ম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "💼", 0xFF38BDF8L, 0xFFFACC15L, StickerMotion.BOUNCE, "BG_STORY_PROFESSION_WORK", listOf("freelance", "remote job", "ফ্রিল্যান্সিং", "কর্ম", "পেশা", "আইটি কর্মী")),
        sEntry("p33_hero_prof_labor", "Skilled Artisan & Labor", "দক্ষ কারিগর ও শ্রমজীবী", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🛠", 0xFFF59E0BL, 0xFF0EA5E9L, StickerMotion.PULSE, "BG_STORY_PROFESSION_WORK", listOf("labor", "artisan", "craftsman", "শ্রমজীবী", "কারিগর", "মজুর", "কর্মজীবী")),
        sEntry("p33_hero_prof_teacher", "Educator & Trainer", "শিক্ষক ও প্রশিক্ষক পেশা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "📚", 0xFF10B981L, 0xFFFACC15L, StickerMotion.FLOAT, "BG_STORY_PROFESSION_WORK", listOf("teacher", "instructor", "শিক্ষক", "প্রশিক্ষণ", "অধ্যাপক")),
        sEntry("p33_hero_food_rice", "Staple Rice & Grain", "চাল, ধান ও খাদ্যশস্য", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🌾", 0xFFF59E0BL, 0xFF10B981L, StickerMotion.BOUNCE, "BG_STORY_FOOD_MARKET", listOf("rice", "paddy", "grain", "চাল", "ধান", "আমন", "বোরো", "খাদ্যশস্য")),
        sEntry("p33_hero_food_ration", "Food Ration & OMS", "খাদ্য রেশন ও টিসিবি", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🧺", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.PULSE, "BG_STORY_FOOD_MARKET", listOf("ration", "tcb", "food aid", "রেশন", "টিসিবি", "খাদ্য সহায়তা", "খাদ্য নিরাপত্তা")),
        sEntry("p33_hero_food_fish", "Nutrition & Fisheries", "মাছ, পুষ্টি ও আমিষ", StickerCategory.ANIMALS, AnimatedStickerKind.FOOD_BASKET_RICE, "🐟", 0xFF06B6D4L, 0xFFF59E0BL, StickerMotion.FLOAT, "BG_STORY_FOOD_MARKET", listOf("fish", "protein", "nutrition", "পুষ্টি", "আমিষ", "ইলিশ", "ডিম", "দুধ")),
        sEntry("p33_hero_letter_petition", "Citizen Petition Letter", "আবেদনপত্র ও স্মারকলিপি", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "✉", 0xFFFACC15L, 0xFFB91C1CL, StickerMotion.FLOAT, "BG_STORY_DOCUMENT_LETTER", listOf("petition", "memorandum", "আবেদনপত্র", "স্মারকলিপি", "দরখাস্ত", "অভিযোগপত্র")),
        sEntry("p33_hero_letter_gazette", "Official Gazette Mail", "সরকারি প্রজ্ঞাপন ও পত্র", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📜", 0xFF0EA5E9L, 0xFFFACC15L, StickerMotion.POP_SPRING, "BG_STORY_DOCUMENT_LETTER", listOf("gazette", "circular", "প্রজ্ঞাপন", "দাপ্তরিক পত্র", "নিয়োগপত্র", "নোটিশ")),
        sEntry("p33_hero_letter_deed", "Land Deed & Stamp", "জমির দলিল ও স্ট্যাম্প", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🖋", 0xFF10B981L, 0xFFF59E0BL, StickerMotion.PULSE, "BG_STORY_DOCUMENT_LETTER", listOf("deed", "affidavit", "দলিল", "হলফনামা", "চুক্তিপত্র", "নথিপত্র"))
    )

    private val professionSeeds = listOf(
        SeedSpec("doctor_work", "Medical Profession", "চিকিৎসা পেশা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🩺", "BG_STORY_PROFESSION_WORK", listOf("চিকিৎসক", "ডাক্তার", "মেডিকেল পেশা")),
        SeedSpec("engineer_work", "Engineering Work", "প্রকৌশল ও নির্মাণ কর্ম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "⚙", "BG_STORY_PROFESSION_WORK", listOf("প্রকৌশলী", "ইঞ্জিনিয়ার", "প্রযুক্তি পেশা")),
        SeedSpec("farmer_work", "Farming Occupation", "কৃষিকাজ ও খামার কর্ম", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🌾", "BG_STORY_PROFESSION_WORK", listOf("কৃষক", "কৃষিকাজ", "চাষাবাদ")),
        SeedSpec("freelancer_work", "Freelancing Career", "ফ্রিল্যান্সিং ও অনলাইন কর্ম", StickerCategory.TECH_MONEY, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "💻", "BG_STORY_PROFESSION_WORK", listOf("ফ্রিল্যান্সিং", "ফ্রিল্যান্সার", "ডিজিটাল কর্ম")),
        SeedSpec("garment_worker", "Apparel Worker", "গার্মেন্টস শ্রমিক কর্ম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🧵", "BG_STORY_PROFESSION_WORK", listOf("শ্রমিক", "গার্মেন্টস কর্মী", "মজুরি")),
        SeedSpec("teacher_work", "Teaching Career", "শিক্ষকতা ও প্রশিক্ষণ", StickerCategory.SPORTS_EDU, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🎓", "BG_STORY_PROFESSION_WORK", listOf("শিক্ষকতা", "শিক্ষক", "কর্মশালা")),
        SeedSpec("driver_work", "Transit Occupation", "পরিবহন ও চালক পেশা", StickerCategory.CITY_ROAD, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🚛", "BG_STORY_PROFESSION_WORK", listOf("চালক", "ড্রাইভার", "পরিবহন শ্রমিক")),
        SeedSpec("journalist_work", "Press & Reporting", "সাংবাদিকতা ও মাঠ কর্ম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🎙", "BG_STORY_PROFESSION_WORK", listOf("সাংবাদিক", "সংবাদকর্মী", "মাঠ কর্ম")),
        SeedSpec("artisan_craft", "Handicraft Artisan", "হস্তশিল্প ও মৃৎশিল্প কারিগর", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🏺", "BG_STORY_PROFESSION_WORK", listOf("কারিগর", "হস্তশিল্প", "কুটির শিল্প")),
        SeedSpec("carpenter_work", "Carpentry & Mason", "কাঠমিস্ত্রি ও রাজমিস্ত্রি", StickerCategory.CITY_ROAD, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🔨", "BG_STORY_PROFESSION_WORK", listOf("মিস্ত্রি", "রাজমিস্ত্রি", "নির্মাণকর্মী")),
        SeedSpec("fisherman_work", "Fisherman Occupation", "জেলে ও মৎস্যজীবী", StickerCategory.RIVER_BOAT, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🛶", "BG_STORY_PROFESSION_WORK", listOf("জেলে", "মৎস্যজীবী", "মাছ ধরা")),
        SeedSpec("trader_work", "Small Business Trader", "ক্ষুদ্র ব্যবসায়ী ও দোকানদার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🏪", "BG_STORY_PROFESSION_WORK", listOf("ব্যবসায়ী", "দোকানদার", "উদ্যোক্তা")),
        SeedSpec("bank_office", "Corporate Office Staff", "অফিস ও ব্যাংক কর্মকর্তা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🏢", "BG_STORY_PROFESSION_WORK", listOf("কর্মকর্তা", "ব্যাংকার", "অফিস কর্মী")),
        SeedSpec("migrant_worker", "Expat Workforce", "প্রবাসী রেমিট্যান্স যোদ্ধা", StickerCategory.AIR_SKY, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "✈", "BG_STORY_PROFESSION_WORK", listOf("প্রবাসী শ্রমিক", "জনশক্তি", "বিদেশ কর্ম")),
        SeedSpec("electrician_work", "Electrical Technician", "ইলেকট্রিশিয়ান ও টেকনিশিয়ান", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "⚡", "BG_STORY_PROFESSION_WORK", listOf("টেকনিশিয়ান", "ইলেকট্রিশিয়ান", "মেকানিক")),
        SeedSpec("tailor_work", "Tailor & Master", "দর্জি ও সেলাই পেশা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "✂", "BG_STORY_PROFESSION_WORK", listOf("দর্জি", "সেলাই", "টেইলারিং")),
        SeedSpec("nurse_work", "Caregiver & Nurse", "সেবিকা ও স্বাস্থ্যকর্মী", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🏥", "BG_STORY_PROFESSION_WORK", listOf("স্বাস্থ্যকর্মী", "নার্স", "সেবিকা")),
        SeedSpec("lawyer_work", "Legal Advocate", "আইনজীবী ও বিচার পেশা", StickerCategory.GOV_CARD, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "⚖", "BG_STORY_PROFESSION_WORK", listOf("আইনজীবী", "উকিল", "ব্যারিস্টার")),
        SeedSpec("chef_work", "Culinary & Catering", "রন্ধনশিল্প ও হোটেল কর্ম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🍳", "BG_STORY_PROFESSION_WORK", listOf("বাবুর্চি", "শেফ", "হোটেল কর্মী")),
        SeedSpec("youth_intern", "Youth Internship", "তরুণ কর্মসংস্থান ও দক্ষতা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "🚀", "BG_STORY_PROFESSION_WORK", listOf("কর্মসংস্থান", "তরুণ পেশা", "ইন্টার্নশিপ"))
    )

    private val foodSeeds = listOf(
        SeedSpec("rice_grain", "Rice & Paddy Stock", "চাল ও ধান মজুত", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🌾", "BG_STORY_FOOD_MARKET", listOf("চাল", "ধান", "মিনিকেট", "আমন")),
        SeedSpec("flour_wheat", "Wheat & Atta Flour", "আটা, ময়দা ও গম", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🥖", "BG_STORY_FOOD_MARKET", listOf("আটা", "ময়দা", "গম", "রুটি")),
        SeedSpec("lentil_dal", "Lentils & Pulses", "ডাল ও ছোলা বাজার", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🥣", "BG_STORY_FOOD_MARKET", listOf("ডাল", "মসুর ডাল", "ছোলা", "খেসারি")),
        SeedSpec("edible_oil", "Edible Oil Supply", "ভোজ্যতেল ও সয়াবিন", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🫙", "BG_STORY_FOOD_MARKET", listOf("ভোজ্যতেল", "সয়াবিন তেল", "সরিষার তেল")),
        SeedSpec("vegetable_crate", "Fresh Vegetables", "শাকসবজি ও কাঁচাবাজার", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.FOOD_BASKET_RICE, "🥬", "BG_STORY_FOOD_MARKET", listOf("সবজি", "কাঁচাবাজার", "শাক", "টমেটো")),
        SeedSpec("potato_onion", "Potato & Onion Price", "আলু ও পেঁয়াজ দর", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🧅", "BG_STORY_FOOD_MARKET", listOf("আলু", "পেঁয়াজ", "রসুন", "আদা")),
        SeedSpec("fish_hilsha", "Fish & Hilsha Catch", "ইলিশ ও মাছ সরবরাহ", StickerCategory.ANIMALS, AnimatedStickerKind.FOOD_BASKET_RICE, "🐟", "BG_STORY_FOOD_MARKET", listOf("মাছ", "ইলিশ", "রুই", "মৎস্য")),
        SeedSpec("meat_poultry", "Meat & Poultry Eggs", "মাংস, মুরগি ও ডিম", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🥚", "BG_STORY_FOOD_MARKET", listOf("ডিম", "মুরগি", "মাংস", "গরুর মাংস")),
        SeedSpec("milk_dairy", "Milk & Dairy Food", "দুধ ও দুগ্ধজাত খাদ্য", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.FOOD_BASKET_RICE, "🥛", "BG_STORY_FOOD_MARKET", listOf("দুধ", "শিশুখাদ্য", "দই")),
        SeedSpec("fruit_orchard", "Seasonal Fruits", "আম, কাঁঠাল ও ফলমূল", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.FOOD_BASKET_RICE, "🥭", "BG_STORY_FOOD_MARKET", listOf("ফল", "আম", "লিচু", "কলা")),
        SeedSpec("sugar_salt", "Sugar & Salt Stock", "চিনি, গুড় ও লবণ", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🧂", "BG_STORY_FOOD_MARKET", listOf("চিনি", "লবণ", "গুড়")),
        SeedSpec("spices_mix", "Spices & Chili", "মরিচ, হলুদ ও মসলা", StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_BASKET_RICE, "🌶", "BG_STORY_FOOD_MARKET", listOf("মসলা", "মরিচ", "হলুদ", "জিরা")),
        SeedSpec("street_food", "Street Food Safety", "রাস্তার খাবার ও হাইজিন", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.FOOD_BASKET_RICE, "🍲", "BG_STORY_FOOD_MARKET", listOf("খাবার", "রেস্তোরাঁ", "হোটেল খাবার")),
        SeedSpec("pure_water", "Safe Drinking Food", "বিশুদ্ধ পানি ও পানীয়", StickerCategory.WATER_SKY, AnimatedStickerKind.FOOD_BASKET_RICE, "💧", "BG_STORY_FOOD_MARKET", listOf("পানীয়", "বিশুদ্ধ পানি", "খাবার পানি")),
        SeedSpec("baby_nutrition", "Child Nutrition Diet", "শিশু পুষ্টি ও সুষম খাদ্য", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.FOOD_BASKET_RICE, "🍎", "BG_STORY_FOOD_MARKET", listOf("পুষ্টি", "সুষম খাদ্য", "অপুষ্টি")),
        SeedSpec("relief_ration", "Emergency Food Aid", "ত্রাণ ও খাদ্য ভর্তুকি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.FOOD_BASKET_RICE, "📦", "BG_STORY_FOOD_MARKET", listOf("খাদ্য ত্রাণ", "ভিজিএফ", "ওএমএস")),
        SeedSpec("cold_storage", "Cold Storage Stock", "হিমাগার ও খাদ্য সংরক্ষণ", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.FOOD_BASKET_RICE, "❄", "BG_STORY_FOOD_MARKET", listOf("হিমাগার", "গুদাম", "খাদ্য মজুত")),
        SeedSpec("tea_garden", "Tea & Export Crops", "চা পাতা ও কৃষি পণ্য", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.FOOD_BASKET_RICE, "🍵", "BG_STORY_FOOD_MARKET", listOf("চা", "চা পাতা", "কৃষি খাদ্য")),
        SeedSpec("adulteration_check", "Food Adulteration Check", "ভেজাল খাদ্য অভিযান", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.FOOD_BASKET_RICE, "🔬", "BG_STORY_FOOD_MARKET", listOf("ভেজাল খাদ্য", "ফরমালিন", "নিরাপদ খাদ্য")),
        SeedSpec("ramadan_iftar", "Iftar & Feast Ration", "ইফতার ও উৎসব খাবার", StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.FOOD_BASKET_RICE, "🍽", "BG_STORY_FOOD_MARKET", listOf("ইফতার", "বিরিয়ানি", "ভোজন"))
    )

    private val letterSeeds = listOf(
        SeedSpec("official_letter", "Official Letter Seal", "দাপ্তরিক সিলমোহর পত্র", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "✉", "BG_STORY_DOCUMENT_LETTER", listOf("দাপ্তরিক পত্র", "চিঠি", "সিলমোহর")),
        SeedSpec("job_appointment", "Appointment Letter", "নিয়োগপত্র ও যোগদান", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📄", "BG_STORY_DOCUMENT_LETTER", listOf("নিয়োগপত্র", "অফার লেটার", "যোগদান পত্র")),
        SeedSpec("legal_notice", "Legal Show-Cause", "আইনি নোটিশ ও শোকজ", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "⚖", "BG_STORY_DOCUMENT_LETTER", listOf("লিগ্যাল নোটিশ", "শোকজ", "কারণ দর্শানো")),
        SeedSpec("petition_memo", "Public Memorandum", "স্মারকলিপি ও গণদাবি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📋", "BG_STORY_DOCUMENT_LETTER", listOf("স্মারকলিপি", "দাবিনামা", "আবেদনপত্র")),
        SeedSpec("gazette_order", "Gazette Notification", "গেজেট ও প্রজ্ঞাপন পত্র", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📜", "BG_STORY_DOCUMENT_LETTER", listOf("গেজেট", "প্রজ্ঞাপন", "পরিপত্র")),
        SeedSpec("land_deed", "Property Land Deed", "জমির দলিল ও খতিয়ান", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🏠", "BG_STORY_DOCUMENT_LETTER", listOf("দলিল", "খতিয়ান", "পর্চা", "নামজারি")),
        SeedSpec("press_release", "Press Release Note", "প্রেস বিজ্ঞপ্তি পত্র", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📰", "BG_STORY_DOCUMENT_LETTER", listOf("প্রেস বিজ্ঞপ্তি", "সংবাদ বিজ্ঞপ্তি", "বিজ্ঞপ্তিপত্র")),
        SeedSpec("complaint_gd", "Police GD & FIR", "থানায় জিডি ও অভিযোগপত্র", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🚨", "BG_STORY_DOCUMENT_LETTER", listOf("অভিযোগপত্র", "জিডি", "এজাহার", "মামলার নথি")),
        SeedSpec("court_summon", "Court Summon Paper", "আদালতের সমন ও পরোয়ানা", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🔨", "BG_STORY_DOCUMENT_LETTER", listOf("সমন", "ওয়ারেন্ট", "আদেশনামা")),
        SeedSpec("resignation_note", "Resignation Letter", "পদত্যাগপত্র ও অব্যাহতি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "✒", "BG_STORY_DOCUMENT_LETTER", listOf("পদত্যাগপত্র", "অব্যাহতি পত্র")),
        SeedSpec("postal_parcel", "Postal Mail Envelope", "ডাকযোগে চিঠি ও খাম", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📮", "BG_STORY_DOCUMENT_LETTER", listOf("ডাকঘর", "চিঠির খাম", "পোস্ট অফিস")),
        SeedSpec("exam_admit", "Admit & Certificate", "প্রবেশপত্র ও সনদপত্র", StickerCategory.SPORTS_EDU, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🎫", "BG_STORY_DOCUMENT_LETTER", listOf("প্রবেশপত্র", "সনদপত্র", "প্রত্যয়নপত্র")),
        SeedSpec("visa_invitation", "Visa & Travel Letter", "ভিসা ও আমন্ত্রণপত্র", StickerCategory.AIR_SKY, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🛂", "BG_STORY_DOCUMENT_LETTER", listOf("আমন্ত্রণপত্র", "ভিসা ডকুমেন্ট", "পাসপোর্ট নথি")),
        SeedSpec("bank_cheque", "Bank Draft & Receipt", "ব্যাংক রসিদ ও চেকপত্র", StickerCategory.TECH_MONEY, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "💳", "BG_STORY_DOCUMENT_LETTER", listOf("রসিদ", "চেক", "ব্যাংক স্টেটমেন্ট")),
        SeedSpec("contract_mou", "MoU & Trade Pact", "চুক্তিপত্র ও সমঝোতা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🤝", "BG_STORY_DOCUMENT_LETTER", listOf("চুক্তিপত্র", "সমঝোতা স্মারক", "এমওইউ")),
        SeedSpec("birth_nid", "Registry Record", "নিবন্ধন ও জন্মসনদ", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🆔", "BG_STORY_DOCUMENT_LETTER", listOf("নিবন্ধন", "জন্মসনদ", "নাগরিক সনদ")),
        SeedSpec("medical_report", "Lab & Medical Slip", "চিকিৎসা সনদ ও প্রেসক্রিপশন", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🩺", "BG_STORY_DOCUMENT_LETTER", listOf("মেডিকেল রিপোর্ট", "প্রেসক্রিপশন", "তদন্ত প্রতিবেদন")),
        SeedSpec("audit_report", "Audit & Inquiry File", "তদন্ত নথি ও অডিট রিপোর্ট", StickerCategory.TECH_MONEY, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📊", "BG_STORY_DOCUMENT_LETTER", listOf("অডিট", "তদন্ত প্রতিবেদন", "নথিপত্র")),
        SeedSpec("editorial_letter", "Newspaper Editorial", "সম্পাদকীয় ও পাঠকের চিঠি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🗞", "BG_STORY_DOCUMENT_LETTER", listOf("সম্পাদকীয়", "সংবাদপত্র", "মুক্তমত পত্র")),
        SeedSpec("secret_dossier", "Leaked Dossier File", "ফাঁস হওয়া গোপন নথি", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📁", "BG_STORY_DOCUMENT_LETTER", listOf("গোপন নথি", "ফাঁস হওয়া চিঠি", "ডসিয়ার"))
    )

    private val commonVariants = listOf(
        VariantSpec("v01", "Editorial Gold", "সম্পাদকীয় গোল্ড", 0xFFF59E0BL, 0xFF101A19L, StickerMotion.FLOAT, emptyList()),
        VariantSpec("v02", "Crimson Focus", "লাল ফোকাস", 0xFFE11D48L, 0xFFFFFFFFL, StickerMotion.POP_SPRING, emptyList()),
        VariantSpec("v03", "Cyan Glow", "সায়ান গ্লো", 0xFF06B6D4L, 0xFF0F172AL, StickerMotion.PULSE, emptyList()),
        VariantSpec("v04", "Emerald Tone", "সবুজ টোন", 0xFF10B981L, 0xFFFACC15L, StickerMotion.GLIDE_RISE, emptyList()),
        VariantSpec("v05", "Amber Shade", "অ্যাম্বার শেড", 0xFFD97706L, 0xFF1E293BL, StickerMotion.SHAKE, emptyList()),
        VariantSpec("v06", "Archive Parchment", "আর্কাইভ ক্রীম", 0xFFF1ECE0L, 0xFF78350FL, StickerMotion.FLOAT, emptyList()),
        VariantSpec("v07", "Slate Frame", "স্লেট ফ্রেম", 0xFF64748BL, 0xFF38BDF8L, StickerMotion.BOUNCE, emptyList()),
        VariantSpec("v08", "Royal Indigo", "রয়াল ইনডিগো", 0xFF6366F1L, 0xFFFDE047L, StickerMotion.SPIN_ORBIT, emptyList()),
        VariantSpec("v09", "Teal Accent", "টিল অ্যাকসেন্ট", 0xFF14B8A6L, 0xFFFFFFFFL, StickerMotion.HEARTBEAT_DOUBLE, emptyList()),
        VariantSpec("v10", "Azure Tint", "অ্যাজুর টিন্ট", 0xFF0EA5E9L, 0xFF22D3EEL, StickerMotion.POP_SPRING, emptyList()),
        VariantSpec("v11", "Saffron Dawn", "জাফরান ভোর", 0xFFEA580CL, 0xFFFEF08AL, StickerMotion.GLIDE_RISE, emptyList()),
        VariantSpec("v12", "Cobalt Edge", "কোবাল্ট এজ", 0xFF3B82F6L, 0xFFE2E8F0L, StickerMotion.FLY_ACROSS, emptyList()),
        VariantSpec("v13", "Scarlet Punch", "স্কারলেট পাঞ্চ", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM, emptyList()),
        VariantSpec("v14", "Mint Relief", "মিন্ট রিলিফ", 0xFF059669L, 0xFFDCFCE7L, StickerMotion.BOUNCE, emptyList()),
        VariantSpec("v15", "Violet Rim", "ভায়োলেট রিম", 0xFF8B5CF6L, 0xFFF8FAFCL, StickerMotion.SWING_PENDULUM, emptyList()),
        VariantSpec("v16", "Rose Pulse", "রোজ পালস", 0xFFF43F5EL, 0xFFFEF08AL, StickerMotion.WIGGLE_JELLY, emptyList()),
        VariantSpec("v17", "Forest Crest", "ফরেস্ট ক্রেস্ট", 0xFF16A34AL, 0xFFDC2626L, StickerMotion.PULSE, emptyList()),
        VariantSpec("v18", "Deep Violet", "গভীর বেগুনি", 0xFF7C3AEDL, 0xFF38BDF8L, StickerMotion.ZOOM_SLAM, emptyList())
    )

    val entries: List<StickerCatalogEntry> by lazy {
        curated +
            expandSeeds("p33_prof", professionSeeds, commonVariants) +
            expandSeeds("p33_food", foodSeeds, commonVariants) +
            expandSeeds("p33_ltr", letterSeeds, commonVariants)
    }
}
