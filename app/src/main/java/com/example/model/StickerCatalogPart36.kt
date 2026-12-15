package com.example.model

/**
 * 1,306 Reference-Style Missing Domain Elements:
 * - Municipal Civic Utilities, Drainage & Dengue Control (পৌরসভা, ড্রেনেজ ও নাগরিক সেবা)
 * - Cyber Scam, OTP Phishing & Deepfake Awareness (সাইবার প্রতারণা, ওটিপি ও ডিপফেক)
 * - Agriculture Supply Chain, Fertilizer & Syndicate (কৃষি সাপ্লাই চেইন, সার ও আড়ত)
 * - Mental Health, Youth Stress & Psychology Stories (মানসিক স্বাস্থ্য, স্ট্রেস ও মনস্তত্ত্ব)
 */
object StickerCatalogPart36 {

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
                        category = s.category,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw
                    )
                )
            }
        }
        return out
    }

    private val curated: List<StickerCatalogEntry> = listOf(
        sEntry("p36_hero_civic_wasa", "City Water & Drainage", "পৌর পানি ও ড্রেনেজ সেবা", StickerCategory.GOV_CARD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🚰", 0xFF06B6D4L, 0xFFFACC15L, StickerMotion.PULSE, "BG_STORY_HOUSING_SHELTER", listOf("city corporation", "drainage", "wasa", "সিটি কর্পোরেশন", "কর্পোরেশন", "পৌরসভা", "ড্রেনেজ", "পয়ঃনিষ্কাশন")),
        sEntry("p36_hero_civic_dengue", "Dengue & Larva Drive", "ডেঙ্গু প্রতিরোধ ও মশক নিধন", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🦟", 0xFFE11D48L, 0xFF10B981L, StickerMotion.SHAKE, "BG_MEDICAL_CLEAN", listOf("dengue drive", "mosquito fogging", "ডেঙ্গু", "মশক", "নিধন", "মশক নিধন", "এডিস মশা")),
        sEntry("p36_hero_scam_otp", "OTP & Mobile Wallet Scam", "ওটিপি ও মোবাইল ব্যাংকিং প্রতারণা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🎣", 0xFFF43F5EL, 0xFFFACC15L, StickerMotion.SHAKE, "BG_STORY_DIGITAL_FRAUD_LAB", listOf("otp scam", "phishing", "ওটিপি", "ফিশিং", "প্রতারণা", "লিংক", "সতর্কতা")),
        sEntry("p36_hero_scam_deepfake", "Deepfake AI Warning", "ডিপফেক ও ভুয়া ভিডিও সতর্কতা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🕵", 0xFF7C3AEDL, 0xFF22D3EEL, StickerMotion.PULSE, "BG_STORY_DIGITAL_FRAUD_LAB", listOf("deepfake", "ai voice clone", "ডিপফেক", "ফিশিং", "সতর্কতা", "ভুয়া ক্লিপ", "ফ্যাক্ট যাচাই")),
        sEntry("p36_hero_agro_fert", "Fertilizer & Seed Quota", "সার, বীজ ও কৃষি সরবরাহ", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🌾", 0xFF10B981L, 0xFFF59E0BL, StickerMotion.GLIDE_RISE, "BG_STORY_FOOD_MARKET", listOf("fertilizer", "urea", "agro seed", "সার", "সেচ", "কৃষি", "সার সংকট", "ইউরিয়া")),
        sEntry("p36_hero_agro_mandi", "Wholesale Market Chain", "আড়ত, ফড়িয়া ও সাপ্লাই চেইন", StickerCategory.TECH_MONEY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🧺", 0xFFEA580CL, 0xFFFEF08AL, StickerMotion.BOUNCE, "BG_STORY_FOOD_MARKET", listOf("mandi", "middleman", "agro chain", "আড়তদার", "সিন্ডিকেট", "কৃষি", "পাম্প", "সাপ্লাই চেইন")),
        sEntry("p36_hero_mind_stress", "Mental Health & Burnout", "মানসিক চাপ ও অবসাদ সচেতনতা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🧠", 0xFF8B5CF6L, 0xFF38BDF8L, StickerMotion.HEARTBEAT_DOUBLE, "BG_STORY_HOUSING_SHELTER", listOf("mental health", "burnout", "stress", "মানসিক", "স্বাস্থ্য", "মানসিক স্বাস্থ্য", "অবসাদ", "বার্নআউট")),
        sEntry("p36_hero_mind_screen", "Youth Screen Detox", "কিশোর মোবাইল আসক্তি ও সমাধান", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "📵", 0xFF0EA5E9L, 0xFFFACC15L, StickerMotion.FLOAT, "BG_STORY_PROFESSION_WORK", listOf("screen addiction", "digital detox", "মোবাইল", "আসক্তি", "মানসিক", "মোবাইল আসক্তি", "প্যারেন্টিং")),
        sEntry("p36_hero_civic_waste", "Solid Waste & Clean City", "বর্জ্য অপসারণ ও পরিচ্ছন্ন নগর", StickerCategory.CITY_ROAD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "♻", 0xFF16A34AL, 0xFFFFFFFFL, StickerMotion.BOUNCE, "BG_STORY_CLIMATE_EARTH", listOf("waste collection", "clean city", "বর্জ্য অপসারণ", "পরিচ্ছন্নতা কর্মী")),
        sEntry("p36_hero_scam_ponzi", "Fake MLM & Loan App", "ভুয়া বিনিয়োগ ও লোন অ্যাপ", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "⚠", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM, "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ponzi scam", "mlm fraud", "এমএলএম প্রতারণা", "ভুয়া লোন অ্যাপ"))
    )

    private val civicSeeds = listOf(
        SeedSpec("city_corp_ward", "Ward Councilor Desk", "ওয়ার্ড কাউন্সিলর ও নাগরিক সেবা", StickerCategory.GOV_CARD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🏛", "BG_STORY_DOCUMENT_LETTER", listOf("ওয়ার্ড অফিস", "সিটি কর্পোরেশন", "পৌর সেবা")),
        SeedSpec("union_parishad", "Union Digital Center", "ইউনিয়ন ডিজিটাল সেন্টার", StickerCategory.GOV_CARD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🏠", "BG_STORY_VILLAGE_MORNING", listOf("ইউনিয়ন পরিষদ", "গ্রাম আদালত", "ডিজিটাল কেন্দ্র")),
        SeedSpec("drain_clean", "Storm Drain Dredging", "ড্রেন ও খাল পরিষ্কার অভিযান", StickerCategory.CITY_ROAD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🛠", "BG_STORY_TRAFFIC_METRO", listOf("ড্রেন পরিষ্কার", "পানি নিষ্কাশন", "খাল উদ্ধার")),
        SeedSpec("street_lamp", "LED Streetlight Repair", "সড়কবাতি ও রাতের নিরাপত্তা", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "💡", "BG_HIGHWAY_NIGHT", listOf("সড়কবাতি", "এলইডি লাইট", "রাতের রাস্তা")),
        SeedSpec("dengue_fog", "Aedes Mosquito Fogging", "ফগার মেশিন ও মশক নিধন", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🌫", "BG_MEDICAL_CLEAN", listOf("ফগার মেশিন", "এডিস লার্ভা", "ডেঙ্গু নিয়ন্ত্রণ")),
        SeedSpec("water_pipeline", "Safe Water Pipe Leak", "পানির লাইন ও লিকেজ মেরামত", StickerCategory.WATER_SKY, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🔧", "BG_WATER_OCEAN", listOf("পানির লাইন", "ওয়াসা", "নিরাপদ পানি")),
        SeedSpec("gas_pressure", "Low Gas Pressure Crisis", "গ্যাস সংকট ও লাইন লিকেজ", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🔥", "BG_POWER_GRID", listOf("গ্যাস চাপ কম", "তিতাস গ্যাস", "চুলা জ্বলছে না")),
        SeedSpec("prepaid_meter", "Utility Prepaid Billing", "প্রিপেইড মিটার ও বিদ্যুৎ বিল", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "📟", "BG_POWER_GRID", listOf("প্রিপেইড মিটার", "বিদ্যুৎ বিল", "ডেসকো")),
        SeedSpec("manhole_cover", "Open Manhole Hazard", "খোলা ম্যানহোল ও সড়ক ঝুঁকি", StickerCategory.CITY_ROAD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "⚠", "BG_STORY_TRAFFIC_METRO", listOf("ম্যানহোল", "ঢাকনাবিহীন", "পথচারী ঝুঁকি")),
        SeedSpec("public_toilet", "Modern Civic Sanitation", "পাবলিক টয়লেট ও স্যানিটেশন", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🧼", "BG_MEDICAL_CLEAN", listOf("স্যানিটেশন", "পরিচ্ছন্নতা", "স্বাস্থ্যবিধি")),
        SeedSpec("birth_cert_server", "Civic Birth & Death Reg", "জন্ম-মৃত্যু নিবন্ধন সার্ভার", StickerCategory.GOV_CARD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "📋", "BG_STORY_DOCUMENT_LETTER", listOf("জন্ম নিবন্ধন", "নাগরিকত্ব সনদ")),
        SeedSpec("holding_tax", "Municipal Holding Tax", "হোল্ডিং ট্যাক্স ও পৌর কর", StickerCategory.TECH_MONEY, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🧾", "BG_STORY_HOUSING_SHELTER", listOf("হোল্ডিং ট্যাক্স", "পৌর কর", "ভূমি কর")),
        SeedSpec("park_playground", "Public Park & Green Space", "শিশুপার্ক ও খেলার মাঠ উদ্ধার", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🌳", "BG_HILLS_MIST", listOf("খেলার মাঠ", "সিটি পার্ক", "উন্মুক্ত স্থান")),
        SeedSpec("rabies_stray", "City Animal Welfare Drive", "বেওয়ারিশ প্রাণী টিকাদান", StickerCategory.ANIMALS, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🐾", "BG_VILLAGE_DAWN", listOf("টিকা কর্মসূচি", "পৌর পশুসেবা")),
        SeedSpec("fire_hydrant", "Bazar Fire Hydrant Check", "বাজার ও বস্তিতে ফায়ার হাইড্রেন্ট", StickerCategory.WAR_FIGHT, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🚒", "BG_BREAKING_RED", listOf("ফায়ার হাইড্রেন্ট", "অগ্নি মহড়া")),
        SeedSpec("footbridge_repair", "Foot Overbridge Safety", "ফুটওভার ব্রিজ ও জেব্রা ক্রসিং", StickerCategory.CITY_ROAD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🌉", "BG_STORY_TRAFFIC_METRO", listOf("ফুটওভার ব্রিজ", "জেব্রা ক্রসিং")),
        SeedSpec("rural_road_culvert", "Village Bridge & Culvert", "গ্রামীণ কালভার্ট ও কাঁচা রাস্তা", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "🧱", "BG_STORY_VILLAGE_MORNING", listOf("কালভার্ট", "গ্রামীণ সড়ক", "এলজিইডি")),
        SeedSpec("smart_grievance", "Citizen Hotline 333 / 999", "নাগরিক হটলাইন ও অভিযোগ সেবা", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "☎", "BG_GLASS_NAVY_RAYS", listOf("হটলাইন", "জরুরি সেবা", "অভিযোগ কেন্দ্র"))
    )

    private val scamSeeds = listOf(
        SeedSpec("otp_pin_trap", "OTP & PIN Theft Call", "ভুয়া কাস্টমার কেয়ার ওটিপি ফাঁদ", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "📲", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ওটিপি কোড", "পিন হ্যাক", "ভুয়া কল")),
        SeedSpec("phishing_sms", "Smishing Prize Link", "পুরস্কারের নামে ফিশিং লিংক", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🔗", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ফিশিং লিংক", "ভুয়া এসএমএস", "ম্যালওয়্যার")),
        SeedSpec("deepfake_face", "AI Voice & Face Clone", "এআই ভয়েস ক্লোন প্রতারণা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🤖", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভয়েস ক্লোন", "ডিপফেক ভিডিও", "ভুয়া চেহারা")),
        SeedSpec("fake_ecommerce", "Ghost Online Shop Scam", "ভুয়া অনলাইন শপ ও অগ্রিম টাকা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🛒", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া পেজ", "অগ্রিম পেমেন্ট", "অনলাইন ঠকবাজি")),
        SeedSpec("crypto_ponzi", "Fake Crypto & Trading App", "ভুয়া ক্রিপ্টো ও ট্রেডিং প্রতারণা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "📉", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া ট্রেডিং", "বেটিং অ্যাপ", "জুয়া সাইট")),
        SeedSpec("sim_swap", "SIM Clone & Hijack", "সিম ক্লোনিং ও অ্যাকাউন্ট দখল", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "💳", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("সিম ক্লোন", "হ্যাকড আইডি", "টু-ফ্যাক্টর")),
        SeedSpec("loan_app_blackmail", "Predatory Loan App Trap", "অনলাইন লোন অ্যাপ ব্ল্যাকমেইল", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🔒", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া ঋণ অ্যাপ", "ব্ল্যাকমেইল", "ডিজিটাল জালিয়াতি")),
        SeedSpec("fake_job_fee", "Online Job Registration Scam", "ঘরে বসে চাকরির ভুয়া বিজ্ঞাপন", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "💼", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া চাকরি", "রেজিস্ট্রেশন ফি", "কাজ দেয়ার প্রতারণা")),
        SeedSpec("social_id_hack", "Hacked Profile Ransom", "ফেসবুক আইডি হ্যাক ও চাঁদা দাবি", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🛡", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("আইডি হ্যাক", "পাসওয়ার্ড সুরক্ষা")),
        SeedSpec("fake_charity_link", "Fake Relief Donation Link", "ভুয়া ত্রাণ ফান্ড ও প্রতারণা", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "💔", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া অনুদান", "রিলিফ প্রতারণা")),
        SeedSpec("fact_check_rumor", "Viral Rumor Fact-Check", "গুজব শনাক্ত ও ফ্যাক্টচেক", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🔍", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("গুজব যাচাই", "অপতথ্য", "ভুয়া ছবি")),
        SeedSpec("qr_payment_fraud", "Tampered QR Merchant Fraud", "ভুয়া কিউআর পেমেন্ট স্ক্যাম", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "📷", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া কিউআর", "মার্চেন্ট প্রতারণা")),
        SeedSpec("tech_support_scam", "Remote Access Spyware", "স্ক্রিন শেয়ারিং রিমোট প্রতারণা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🖥", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("স্পাইওয়্যার", "স্ক্রিন শেয়ার", "ডাটা চুরি")),
        SeedSpec("lottery_email", "Foreign Lottery Email Trap", "লটারি জেতার ভুয়া ইমেইল", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "📧", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভুয়া লটারি", "স্প্যাম মেইল")),
        SeedSpec("cyber_forensic", "Cyber Police Digital Trace", "সাইবার ক্রাইম ডিজিটাল ট্রেস", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🚓", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("সাইবার ইউনিট", "ডিজিটাল ফরেনসিক")),
        SeedSpec("child_online_safe", "Kids Safe Internet Shield", "শিশু-কিশোর অনলাইন নিরাপত্তা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🔐", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("সাইবার বুলিং", "অনলাইন নিরাপত্তা")),
        SeedSpec("bank_card_skim", "ATM Card Skimmer Alert", "এটিএম কার্ড স্কিমিং সতর্কতা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "🏧", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("এটিএম কার্ড", "কার্ড জালিয়াতি")),
        SeedSpec("ai_watermarks", "Media Source Verification", "মিডিয়া ওয়াটারমার্ক ও সত্যতা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "✅", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("মিডিয়া যাচাই", "মেটাডেটা"))
    )

    private val agroSeeds = listOf(
        SeedSpec("urea_depot", "Fertilizer Dealer Queue", "সার ডিলার ও বরাদ্দ সংকট", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🚜", "BG_STORY_FOOD_MARKET", listOf("সার সংকট", "ইউরিয়া সার", "কৃষি ভর্তুকি")),
        SeedSpec("diesel_pump", "Irrigation Pump Fuel Cost", "সেচ পাম্প ও ডিজেল খরচ", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "💧", "BG_STORY_FOOD_MARKET", listOf("সেচ প্রকল্প", "গভীর নলকূপ", "সেচ খরচ")),
        SeedSpec("cold_store_potato", "Cold Storage Syndicate", "হিমাগার ভাড়া ও আলু মজুত", StickerCategory.TECH_MONEY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "❄", "BG_STORY_FOOD_MARKET", listOf("কোল্ড স্টোরেজ", "আলু সিন্ডিকেট", "মজুতদারি")),
        SeedSpec("farm_to_city", "Farmer vs Wholesale Price", "কৃষকের দাম বনাম খুচরা বাজার", StickerCategory.TECH_MONEY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "⚖", "BG_STORY_FOOD_MARKET", listOf("কৃষকের ন্যায্যমূল্য", "মধ্যস্বত্বভোগী", "আড়ত")),
        SeedSpec("hybrid_seed", "High-Yield Seed Research", "উচ্চফলনশীল ধান ও বীজ গবেষণা", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🌱", "BG_STORY_FOOD_MARKET", listOf("ব্রি ধান", "উচ্চফলনশীল বীজ", "কৃষি গবেষণা")),
        SeedSpec("mango_logistics", "Seasonal Fruit Supply Chain", "আম-লিচু পরিবহন ও ম্যাঙ্গো ট্রেন", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🥭", "BG_STORY_FOOD_MARKET", listOf("ম্যাঙ্গো স্পেশাল", "ফল পরিবহন", "বাগান")),
        SeedSpec("poultry_feed", "Poultry & Dairy Feed Cost", "পোল্ট্রি ও গো-খাদ্যের দাম", StickerCategory.ANIMALS, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🐔", "BG_STORY_FOOD_MARKET", listOf("পোল্ট্রি ফিড", "খামারি সংকট", "গো-খাদ্য")),
        SeedSpec("hatchery_fish", "Fisheries Hatchery & Feed", "মৎস্য হ্যাচারি ও মাছ চাষ", StickerCategory.ANIMALS, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🐟", "BG_STORY_RIVER_PADMA", listOf("মৎস্য চাষ", "পোনা উৎপাদন", "হ্যাচারি")),
        SeedSpec("jute_golden", "Golden Jute Mill Revival", "সোনালি আঁশ পাট ও পাটকল", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🧵", "BG_STORY_PROFESSION_WORK", listOf("পাট চাষ", "পাটকল", "সোনালি আঁশ")),
        SeedSpec("dairy_chilling", "Village Milk Chilling Hub", "দুধ সংগ্রহ ও চিলিং সেন্টার", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🥛", "BG_STORY_FOOD_MARKET", listOf("দুগ্ধ খামার", "দুধ সংরক্ষণ")),
        SeedSpec("drone_spray", "Smart Drone Crop Spray", "ড্রোন প্রযুক্তি ও স্মার্ট কৃষি", StickerCategory.TECH_MONEY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🛸", "BG_STORY_FOOD_MARKET", listOf("স্মার্ট কৃষি", "ড্রোন স্প্রে", "আধুনিক চাষ")),
        SeedSpec("agro_credit", "Low-Interest Farmer Loan", "কৃষি ঋণ ও শস্য বীমা", StickerCategory.TECH_MONEY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🏦", "BG_STORY_FOOD_MARKET", listOf("কৃষি ঋণ", "শস্য বীমা", "সুদমুক্ত ঋণ")),
        SeedSpec("spice_import", "Spice Import vs Harvest", "মসলা আমদানি ও দেশীয় উৎপাদন", StickerCategory.TECH_MONEY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🧅", "BG_STORY_FOOD_MARKET", listOf("পেঁয়াজ উৎপাদন", "রসুন চাষ", "আদাবাজার")),
        SeedSpec("tea_auction", "Tea Estate & Auction Floor", "চা বাগান ও নিলাম বাজার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🍵", "BG_STORY_HILLS_MIST", listOf("চা নিলাম", "সিলেট চা", "চা শ্রমিক")),
        SeedSpec("sugarcane_mill", "Sugar Mill & Cane Farmers", "চিনিকল ও আখচাষী বকেয়া", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🎋", "BG_STORY_FOOD_MARKET", listOf("আখ চাষ", "চিনিকল")),
        SeedSpec("organic_compost", "Organic Bio-Fertilizer", "জৈব সার ও নিরাপদ সবজি", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🥬", "BG_STORY_CLIMATE_EARTH", listOf("জৈব সার", "বিষমুক্ত সবজি", "ছাদ কৃষি")),
        SeedSpec("grain_silo", "National Food Silo Stock", "সরকারি খাদ্যগুদাম ও সাইলো", StickerCategory.GOV_CARD, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "🏭", "BG_STORY_FOOD_MARKET", listOf("খাদ্যগুদাম", "ধান-চাল সংগ্রহ")),
        SeedSpec("agro_export_pack", "Export-Grade Agro Packing", "কৃষিপণ্য রপ্তানি ও প্যাকেজিং", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "📦", "BG_STORY_AIRPORT_TRANSIT", listOf("সবজি রপ্তানি", "কোয়ালিটি কন্ট্রোল"))
    )

    private val mindsetSeeds = listOf(
        SeedSpec("burnout_work", "Office Burnout & Fatigue", "কর্মক্ষেত্রের চাপ ও বার্নআউট", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "😮‍💨", "BG_STORY_PROFESSION_WORK", listOf("বার্নআউট", "কর্মচাপ", "মানসিক ক্লান্তি")),
        SeedSpec("exam_anxiety", "Student Exam Pressure", "পরীক্ষার চাপ ও উদ্বেগ", StickerCategory.SPORTS_EDU, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "📝", "BG_STORY_HOUSING_SHELTER", listOf("পরীক্ষার চাপ", "ভর্তি দুশ্চিন্তা", "ছাত্র মনস্তত্ত্ব")),
        SeedSpec("phone_dopamine", "Doomscroll Screen Trap", "রিলস আসক্তি ও ডোপামিন ফাঁদ", StickerCategory.TECH_MONEY, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "📱", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ডোপামিন ডিটক্স", "স্ক্রিন টাইম", "অতিরিক্ত মোবাইল")),
        SeedSpec("sleep_insomnia", "Sleepless Night & Stress", "অনিদ্রা ও মানসিক অস্থিরতা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🌙", "BG_SKY_AURORA", listOf("অনিদ্রা", "ঘুমের অভাব", "দুশ্চিন্তা")),
        SeedSpec("cyber_bully_hurt", "Online Harassment Impact", "অনলাইন ট্রল ও মানসিক আঘাত", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "💬", "BG_STORY_ROAST_STAGE", listOf("সাইবার বুলিং", "মানসিক চাপ", "অনলাইন হয়রানি")),
        SeedSpec("family_bond", "Parent-Child Listening", "সন্তানের সাথে বন্ধুত্বপূর্ণ সম্পর্ক", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "👨‍👩‍👧", "BG_STORY_HOUSING_SHELTER", listOf("প্যারেন্টিং", "পারিবারিক বন্ধন", "সহমর্মিতা")),
        SeedSpec("counseling_help", "Mental Wellness Helpline", "মনোরোগ পরামর্শ ও কাউন্সিলিং", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "💚", "BG_MEDICAL_CLEAN", listOf("কাউন্সিলিং", "মনোচিকিৎসক", "মানসিক সেবা")),
        SeedSpec("focus_habits", "Deep Focus & Atomic Habits", "মনোযোগ বৃদ্ধি ও ভালো অভ্যাস", StickerCategory.SPORTS_EDU, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🎯", "BG_GLASS_NAVY_RAYS", listOf("মনোযোগ", "অভ্যাস গঠন", "আত্মউন্নয়ন")),
        SeedSpec("loneliness_urban", "Urban Loneliness Story", "শহুরে একাকীত্ব ও বিচ্ছিন্নতা", StickerCategory.CITY_ROAD, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🏙", "BG_CITY_SUNSET", listOf("একাকীত্ব", "নগর জীবন", "সম্পর্কের দূরত্ব")),
        SeedSpec("imposter_syndrome", "Self-Doubt & Confidence", "আত্মবিশ্বাস ও ভয় জয়", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🦁", "BG_LUXURY_GOLD_OBSIDIAN", listOf("আত্মবিশ্বাস", "ব্যর্থতার ভয়", "সাফল্যের মানসিকতা")),
        SeedSpec("grief_healing", "Trauma & Grief Recovery", "শোক কাটিয়ে ওঠা ও সুস্থতা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🕊", "BG_MEMORIAL_GOLD", listOf("ট্রমা", "শোক", "মানসিক প্রশান্তি")),
        SeedSpec("meditation_breath", "Mindful Breathing Pause", "মেডিটেশন ও প্রশান্তির চর্চা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🧘", "BG_STORY_CLIMATE_EARTH", listOf("মেডিটেশন", "মাইন্ডফুলনেস", "মানসিক শান্তি")),
        SeedSpec("teen_career_confusion", "Youth Career Direction", "তরুণদের ভবিষ্যৎ ও সিদ্ধান্তহীনতা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🧭", "BG_STORY_PROFESSION_WORK", listOf("ক্যারিয়ার চিন্তা", "ভবিষ্যৎ পরিকল্পনা")),
        SeedSpec("financial_worry", "Inflation Stress & Budget", "সংসার খরচ ও অর্থনৈতিক দুশ্চিন্তা", StickerCategory.TECH_MONEY, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "💸", "BG_STORY_FOOD_MARKET", listOf("সংসার চিন্তা", "মানসিক চাপ")),
        SeedSpec("elder_loneliness", "Senior Citizen Care", "প্রবীণদের মানসিক সঙ্গ ও যত্ন", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "🤍", "BG_STORY_HOUSING_SHELTER", listOf("প্রবীণ যত্ন", "একাকী জীবন")),
        SeedSpec("creativity_flow", "Creative Mindset Spark", "সৃজনশীল চিন্তা ও অনুপ্রেরণা", StickerCategory.DOODLE_VFX, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "✨", "BG_COSMOS_NEBULA", listOf("সৃজনশীলতা", "অনুপ্রেরণা", "নতুন ভাবনা")),
        SeedSpec("anger_control", "Emotional Intelligence", "রাগ নিয়ন্ত্রণ ও আবেগ বুদ্ধিমত্তা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "⚖", "BG_GLASS_NAVY_RAYS", listOf("ইমোশনাল ইন্টেলিজেন্স", "রাগ নিয়ন্ত্রণ")),
        SeedSpec("digital_balance", "Healthy Work-Life Balance", "কাজ ও ব্যক্তিগত জীবনের ভারসাম্য", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "⏳", "BG_STORY_VILLAGE_MORNING", listOf("ওয়ার্ক-লাইফ ব্যালেন্স", "সুস্থ জীবনযাপন"))
    )

    private val variants = listOf(
        VariantSpec("m01", "Civic Cyan", "নাগরিক সায়ান", 0xFF06B6D4L, 0xFF0F172AL, StickerMotion.PULSE),
        VariantSpec("m02", "Warning Crimson", "সতর্কতা লাল", 0xFFE11D48L, 0xFFFFFFFFL, StickerMotion.SHAKE),
        VariantSpec("m03", "Mindful Violet", "প্রশান্ত বেগুনি", 0xFF8B5CF6L, 0xFFE2E8F0L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("m04", "Agro Emerald", "কৃষি সবুজ", 0xFF10B981L, 0xFFFACC15L, StickerMotion.GLIDE_RISE),
        VariantSpec("m05", "Amber Focus", "অ্যাম্বার ফোকাস", 0xFFF59E0BL, 0xFF101A19L, StickerMotion.BOUNCE),
        VariantSpec("m06", "Cyber Neon", "সাইবার নিয়ন", 0xFF7C3AEDL, 0xFF22D3EEL, StickerMotion.POP_SPRING),
        VariantSpec("m07", "Teal Shield", "টিল শিল্ড", 0xFF14B8A6L, 0xFFFFFFFFL, StickerMotion.FLOAT),
        VariantSpec("m08", "Rust Harvest", "সোনালি ফসল", 0xFFEA580CL, 0xFFFEF08AL, StickerMotion.BOUNCE),
        VariantSpec("m09", "Deep Navy", "গভীর নেভি", 0xFF1E3A8AL, 0xFF38BDF8L, StickerMotion.PULSE),
        VariantSpec("m10", "Rose Alert", "রোজ অ্যালার্ট", 0xFFF43F5EL, 0xFFFEF08AL, StickerMotion.ZOOM_SLAM),
        VariantSpec("m11", "Mint Calm", "মিন্ট শান্ত", 0xFF059669L, 0xFFDCFCE7L, StickerMotion.FLOAT),
        VariantSpec("m12", "Slate Frame", "স্লেট ফ্রেম", 0xFF475569L, 0xFFFACC15L, StickerMotion.SWING_PENDULUM),
        VariantSpec("m13", "Cobalt Tech", "কোবাল্ট টেক", 0xFF3B82F6L, 0xFFFFFFFFL, StickerMotion.SPIN_ORBIT),
        VariantSpec("m14", "Forest Green", "সবুজ বনায়ন", 0xFF16A34AL, 0xFFFEF9C3L, StickerMotion.GLIDE_RISE),
        VariantSpec("m15", "Gold Crest", "সোনালি ক্রেস্ট", 0xFFCA8A04L, 0xFF0F172AL, StickerMotion.POP_SPRING),
        VariantSpec("m16", "Scarlet Strike", "স্কারলেট ধাক্কা", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.SHAKE),
        VariantSpec("m17", "Azure Sky", "আকাশ নীল", 0xFF0EA5E9L, 0xFFF8FAFCL, StickerMotion.FLY_ACROSS),
        VariantSpec("m18", "Indigo Glow", "ইনডিগো গ্লো", 0xFF6366F1L, 0xFFFDE047L, StickerMotion.WIGGLE_JELLY)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        curated +
            expandSeeds("p36_civc", civicSeeds, variants) +
            expandSeeds("p36_scam", scamSeeds, variants) +
            expandSeeds("p36_agro", agroSeeds, variants) +
            expandSeeds("p36_mind", mindsetSeeds, variants)
    }
}
