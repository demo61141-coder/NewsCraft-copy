package com.example.model

/**
 * 1,306 Reference-Style Sector Elements (Still Missing Granular News Topics):
 * - Maritime Ports, Shipping & River Transport (বন্দর, শিপিং ও নৌ-বাণিজ্য)
 * - Judiciary, Constitution, Bar & Anti-Corruption (আদালত, সংবিধান ও দুদক)
 * - Sports Tournaments, Cricket, Football & Athletics (ক্রীড়া, বিপিএল ও টুর্নামেন্ট)
 * - Education Admissions, BCS, Research & Health Vaccines (ভর্তি পরীক্ষা, বিসিএস ও স্বাস্থ্য)
 */
object StickerCatalogPart37 {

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
        sEntry("p37_hero_port_ctg", "Chattogram Deep Sea Port", "চট্টগ্রাম ও মাতারবাড়ী সমুদ্রবন্দর", StickerCategory.RIVER_BOAT, AnimatedStickerKind.GLOBE_TRADE, "🚢", 0xFF0EA5E9L, 0xFFFACC15L, StickerMotion.FLOAT, "BG_RIVER_PADMA", listOf("চট্টগ্রাম বন্দর", "মাতারবাড়ী", "কনটেইনার জট")),
        sEntry("p37_hero_law_constitution", "Constitution & Bench", "সংবিধান ও আপিল বিভাগ বেঞ্চ", StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "⚖", 0xFFCA8A04L, 0xFF1E3A8AL, StickerMotion.PULSE, "BG_COURT_SLATE", listOf("সংবিধান", "আপিল বিভাগ", "হাইকোর্ট বেঞ্চ")),
        sEntry("p37_hero_acc_probe", "Anti-Corruption Inquiry", "দুদক অনুসন্ধান ও সম্পদ বিবরণী", StickerCategory.GOV_CARD, AnimatedStickerKind.MAGNIFY_INSPECT, "🔎", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.BOUNCE, "BG_JUSTICE_SCALE", listOf("দুদক", "দুর্নীতি দমন", "সম্পদ বাজেয়াপ্ত")),
        sEntry("p37_hero_cricket_tigers", "Tigers World Series", "টাইগার ক্রিকেট ও বিশ্ব সিরিজ", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY, "🏏", 0xFF16A34AL, 0xFFE11D48L, StickerMotion.BOUNCE, "BG_SPORTS_ARENA", listOf("টাইগার্স", "বিপিএল", "টি-টোয়েন্টি", "টেস্ট ম্যাচ")),
        sEntry("p37_hero_football_saaf", "Women & Youth Football", "সাফ চ্যাম্পিয়ন ও ফুটবল লিগ", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "⚽", 0xFF10B981L, 0xFFFACC15L, StickerMotion.POP_SPRING, "BG_SPORTS_ARENA", listOf("সাফ চ্যাম্পিয়ন", "বাফুফে", "ফুটবল লিগ")),
        sEntry("p37_hero_edu_bcs", "BCS & Public Recruitment", "বিসিএস ও পিএসসি নিয়োগ পরীক্ষা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.EDUCATION_BOOK, "🎓", 0xFF3B82F6L, 0xFFFACC15L, StickerMotion.FLOAT, "BG_GLASS_NAVY_RAYS", listOf("পিএসসি", "প্রিলিমিনারি", "লিখিত পরীক্ষা", "ভাইভা")),
        sEntry("p37_hero_edu_stem", "University Admission Test", "গুচ্ছ ও বুয়েট-মেডিকেল ভর্তি", StickerCategory.SPORTS_EDU, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "🏫", 0xFF6366F1L, 0xFF22D3EEL, StickerMotion.PULSE, "BG_SPACE_ORBIT", listOf("গুচ্ছ ভর্তি", "বুয়েট", "মেডিকেল ভর্তি", "ঢাকা বিশ্ববিদ্যালয়")),
        sEntry("p37_hero_health_vaccine", "National Vaccine Campaign", "জাতীয় টিকাদান ও ইপিআই কর্মসূচি", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MEDICINE_PILL, "💉", 0xFF14B8A6L, 0xFFFFFFFFL, StickerMotion.PULSE, "BG_MEDICAL_CLEAN", listOf("টিকাদান", "ইপিআই", "রোগ প্রতিরোধ", "গণটিকা")),
        sEntry("p37_hero_health_icu", "ICU & Emergency Trauma", "আইসিইউ, ট্রমা ও ব্লাড ব্যাংক", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HOSPITAL, "🏥", 0xFFE11D48L, 0xFFFEF08AL, StickerMotion.HEARTBEAT_DOUBLE, "BG_HOSPITAL_PULSE", listOf("আইসিইউ", "ব্লাড ব্যাংক", "জরুরি রক্তদান")),
        sEntry("p37_hero_port_bay", "Payra & Mongla Maritime", "পায়রা, মোংলা ও বে-টার্মিনাল", StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_LAUNCH, "⚓", 0xFF06B6D4L, 0xFFFFFFFFL, StickerMotion.GLIDE_RISE, "BG_WATER_OCEAN", listOf("মোংলা বন্দর", "পায়রা বন্দর", "বে-টার্মিনাল"))
    )

    private val portSeeds = listOf(
        SeedSpec("container_crane", "Gantry Container Crane", "গ্যান্ট্রি ক্রেন ও কনটেইনার খালাস", StickerCategory.RIVER_BOAT, AnimatedStickerKind.GLOBE_TRADE, "🏗", "BG_RIVER_PADMA", listOf("কনটেইনার", "জাহাজ খালাস", "গ্যান্ট্রি ক্রেন")),
        SeedSpec("lighter_vessel", "Outer Anchorage Lighterage", "বহির্নোঙর ও লাইটারেজ জাহাজ", StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_LAUNCH, "🚢", "BG_WATER_OCEAN", listOf("বহির্নোঙর", "লাইটার জাহাজ", "পণ্য খালাস")),
        SeedSpec("land_port_benapole", "Benapole Land Port Trade", "বেনাপোল ও হিলি স্থলবন্দর", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "🚛", "BG_HIGHWAY_CONVOY", listOf("বেনাপোল", "স্থলবন্দর", "ট্রাক জট")),
        SeedSpec("river_dredging", "River Channel Dredging", "নৌপথ ও নদীর নাব্যতা ড্রেজিং", StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_WAVES, "🌊", "BG_RIVER_PADMA", listOf("নাব্যতা সংকট", "নদী ড্রেজিং", "ডুবোচর")),
        SeedSpec("bay_bengal_eez", "Blue Economy Bay of Bengal", "বঙ্গোপসাগর ব্লু-ইকোনমি", StickerCategory.WATER_SKY, AnimatedStickerKind.NAVY_WARSHIP, "🐬", "BG_WATER_OCEAN", listOf("ব্লু ইকোনমি", "সমুদ্রসীমা", "বঙ্গোপসাগর")),
        SeedSpec("trawler_ban", "65-Day Sea Fishing Ban", "সাগরে মাছ ধরা নিষেধাজ্ঞা", StickerCategory.ANIMALS, AnimatedStickerKind.SWIMMING_FISH, "🐟", "BG_WATER_OCEAN", listOf("ইলিশ প্রজনন", "মাছ ধরা বিরতি", "জেলের ভাতা")),
        SeedSpec("coast_guard_ops", "Coast Guard Rescue Ops", "কোস্টগার্ড উদ্ধার ও টহল", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SHIELD_DEFENSE, "🛟", "BG_ARMY_NAVY", listOf("কোস্টগার্ড", "সমুদ্র উদ্ধার", "নৌ টহল")),
        SeedSpec("shipyard_build", "Made-in-BD Shipyard", "দেশীয় জাহাজ নির্মাণ শিল্প", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.FACTORY_INDUSTRY, "⛴", "BG_RIVER_PADMA", listOf("জাহাজ নির্মাণ", "ডকইয়ার্ড", "রপ্তানি জাহাজ")),
        SeedSpec("customs_scanner", "Port X-Ray Bonded Cargo", "বন্দর স্ক্যানার ও বন্ড সুবিধা", StickerCategory.GOV_CARD, AnimatedStickerKind.CCTV_CAMERA, "📡", "BG_COURT_SLATE", listOf("বন্ড সুবিধা", "শুল্ক ফাঁকি", "বন্দর স্ক্যানার")),
        SeedSpec("river_launch_fit", "Kalbaishakhi Launch Safety", "নৌপথে লঞ্চ ফিটনেস ও সতর্কতা", StickerCategory.RIVER_BOAT, AnimatedStickerKind.WOODEN_BOAT, "🚤", "BG_FLOOD_STORM", listOf("লঞ্চ নিরাপত্তা", "লাইফ জ্যাকেট", "নৌ-সতর্কতা")),
        SeedSpec("bridge_clearance", "River Bridge Nav Clearance", "নৌ-চ্যানেল ও সেতুর উচ্চতা", StickerCategory.CITY_ROAD, AnimatedStickerKind.BRIDGE_ARCH, "🌉", "BG_RIVER_PADMA", listOf("নৌ-চ্যানেল", "সেতু উচ্চতা", "জলপথ")),
        SeedSpec("inland_depot", "Pangaon Inland Container", "পানগাঁও আইসিটি নৌ-টার্মিনাল", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "📦", "BG_BUSINESS_TOWER", listOf("পানগাঁও", "নৌ-কনটেইনার", "টার্মিনাল")),
        SeedSpec("teesta_barrage", "Teesta & Cross-Border River", "তিস্তা ব্যারাজ ও অভিন্ন নদী", StickerCategory.WATER_SKY, AnimatedStickerKind.DAM_WATERFALL, "💧", "BG_RIVER_PADMA", listOf("তিস্তা ব্যারাজ", "পানির ন্যায্য হিস্যা", "অভিন্ন নদী")),
        SeedSpec("sand_extraction", "Illegal River Sand Mining", "অবৈধ বালু উত্তোলন ও নদীভাঙন", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.OCCUPATION_FLAG, "⛰", "BG_FLOOD_STORM", listOf("বালু উত্তোলন", "ড্রেজার", "নদীপাড় ভাঙন")),
        SeedSpec("port_tariffs", "Demurrage & Port Tariff", "বন্দর ড্যামারেজ ও শুল্ক চার্জ", StickerCategory.TECH_MONEY, AnimatedStickerKind.INFLATION_TAG, "💲", "BG_STOCK_MATRIX", listOf("ড্যামারেজ", "বন্দর চার্জ", "আমদানি খরচ")),
        SeedSpec("monsoon_signal", "Maritime Port Signal No. 3-10", "সমুদ্রবন্দরে মহাবিপদ সংকেত", StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "🌀", "BG_CYCLONE_EYE", listOf("বিপদ সংকেত", "মহাবিপদ সংকেত", "নৌবন্দর সতর্কতা")),
        SeedSpec("saint_martin", "Coral Island Eco-Tourism", "সেন্টমার্টিন প্রবাল দ্বীপ রক্ষা", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🏝", "BG_WATER_OCEAN", listOf("সেন্টমার্টিন", "প্রবাল দ্বীপ", "ইকো ট্যুরিজম")),
        SeedSpec("padma_rail_link", "Trans-River Rail Corridor", "নদীর ওপর রেল ও সড়ক করিডোর", StickerCategory.CITY_ROAD, AnimatedStickerKind.METRO_TRAIN, "🚄", "BG_HIGHWAY_NIGHT", listOf("পদ্মা রেল", "যমুনা রেলসেতু"))
    )

    private val lawSeeds = listOf(
        SeedSpec("supreme_bench", "Full Appellate Bench", "আপিল বিভাগ পূর্ণাঙ্গ বেঞ্চ", StickerCategory.GOV_CARD, AnimatedStickerKind.COURT_JUSTICE, "🏛", "BG_COURT_SLATE", listOf("সুপ্রিম কোর্ট", "প্রধান বিচারপতি", "আপিল")),
        SeedSpec("writ_petition", "High Court Writ Rule", "হাইকোর্টে রিট আবেদন ও রুল", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "📜", "BG_DOC_ARCHIVE_ROYAL", listOf("রিট আবেদন", "রায়", "হাইকোর্ট রুল")),
        SeedSpec("acc_chargesheet", "ACC Graft Charge-Sheet", "দুর্নীতি মামলায় চার্জশিট", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.DOCUMENT_GAZETTE, "📁", "BG_JUSTICE_SCALE", listOf("চার্জশিট", "দুর্নীতি মামলা", "অর্থপাচার")),
        SeedSpec("money_launder", "Offshore Money Laundering", "বিদেশে অর্থপাচার তদন্ত", StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "💼", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("অর্থপাচার", "পাচারকৃত অর্থ", "সুইস ব্যাংক")),
        SeedSpec("mobile_court", "Executive Magistrate Drive", "ভ্রাম্যমাণ আদালত ও জরিমানা", StickerCategory.GOV_CARD, AnimatedStickerKind.STAMP_REJECT_X, "🔨", "BG_JUSTICE_SCALE", listOf("ভ্রাম্যমাণ আদালত", "নির্বাহী ম্যাজিস্ট্রেট", "সিলগালা")),
        SeedSpec("consumer_rights", "Consumer Protection Raid", "জাতীয় ভোক্তা অধিকার অভিযান", StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "🛍", "BG_PRESS_DESK", listOf("ভোক্তা অধিকার", "মূল্যতালিকা", "অভিযান")),
        SeedSpec("cyber_tribunal", "Cyber Security Tribunal", "সাইবার ট্রাইব্যুনাল ও ডিজিটাল আইন", StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_HACK, "⚖", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("সাইবার ট্রাইব্যুনাল", "ডিজিটাল মামলা")),
        SeedSpec("bar_association", "Lawyers Bar Council Poll", "বার অ্যাসোসিয়েশন ও আইনজীবী", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "👔", "BG_COURT_SLATE", listOf("আইনজীবী সমিতি", "বার কাউন্সিল")),
        SeedSpec("witness_protect", "Witness Safety & Evidence", "সাক্ষী সুরক্ষা ও ফরেনসিক প্রমাণ", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.EVIDENCE_POINTER_SCENE, "🔬", "BG_STORY_EVIDENCE_MACRO", listOf("সাক্ষী সুরক্ষা", "ডিএনএ টেস্ট", "আলামত যাচাই")),
        SeedSpec("bail_hearing", "Remand & Bail Hearing", "রিমান্ড ও জামিন শুনানি", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HANDCUFFS_ARREST, "⛓", "BG_CRIME_SIREN", listOf("রিমান্ড", "জামিন শুনানি", "আদালত প্রাঙ্গণ")),
        SeedSpec("human_rights", "Human Rights Commission", "মানবাধিকার কমিশন ও ন্যায়পাল", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "🕊", "BG_PEOPLE_COMMUNITY", listOf("মানবাধিকার", "ন্যায়পাল", "নাগরিক অধিকার")),
        SeedSpec("election_ec", "Election Commission Gazette", "নির্বাচন কমিশন তফসিল ও আচরণবিধি", StickerCategory.GOV_CARD, AnimatedStickerKind.VOTE_ELECTION, "🗳", "BG_PARLIAMENT_GOLD", listOf("নির্বাচন কমিশন", "তফসিল", "আচরণবিধি")),
        SeedSpec("labor_court", "Labor Rights & Minimum Wage", "শ্রম আদালত ও ন্যূনতম মজুরি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.JUSTICE_SCALE, "⚒", "BG_STORY_PROFESSION_WORK", listOf("শ্রম আদালত", "মজুরি বোর্ড", "বকেয়া বেতন")),
        SeedSpec("land_tribunal", "Land Survey & Mutation", "ভূমি জরিপ ও নামজারি ট্রাইব্যুনাল", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🗺", "BG_STORY_DOCUMENT_LETTER", listOf("ভূমি জরিপ", "নামজারি", "জমি দখল")),
        SeedSpec("tax_tribunal", "NBR Tax & VAT Tribunal", "এনবিআর রাজস্ব ও কর আপিল", StickerCategory.TECH_MONEY, AnimatedStickerKind.INFLATION_TAG, "🧾", "BG_STOCK_MATRIX", listOf("এনবিআর", "আয়কর রিটার্ন", "ভ্যাট চালান")),
        SeedSpec("legal_aid", "Free Govt Legal Aid", "বিনামূল্যে সরকারি আইনি সহায়তা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHARITY_DONATE, "🤝", "BG_PEOPLE_COMMUNITY", listOf("লিগ্যাল এইড", "বিনামূল্যে আইনি সেবা")),
        SeedSpec("jail_reform", "Prison Overcrowding Reform", "কারাগার সংস্কার ও পুনর্বাসন", StickerCategory.GOV_CARD, AnimatedStickerKind.COURT_JUSTICE, "🏢", "BG_COURT_SLATE", listOf("কারা সংস্কার", "বন্দী পুনর্বাসন")),
        SeedSpec("gazette_amend", "Law Reform & Ordinance", "আইন সংশোধন ও নতুন অধ্যাদেশ", StickerCategory.GOV_CARD, AnimatedStickerKind.DOCUMENT_GAZETTE, "📘", "BG_DOC_ARCHIVE_ROYAL", listOf("অধ্যাদেশ", "সংস্কার কমিশন", "বিল পাস"))
    )

    private val sportsEduSeeds = listOf(
        SeedSpec("bpl_cricket", "BPL T20 Stadium Night", "বিপিএল টি-টোয়েন্টি ও গ্যালারি", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY, "🏏", "BG_SPORTS_ARENA", listOf("বিপিএল", "মিরপুর স্টেডিয়াম", "ছক্কা-চার")),
        SeedSpec("women_tigress", "Tigresses Cricket Triumph", "নারী ক্রিকেট দলের ঐতিহাসিক জয়", StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "🏆", "BG_LUXURY_GOLD_OBSIDIAN", listOf("নারী ক্রিকেট", "টাইগ্রেস", "চ্যাম্পিয়ন")),
        SeedSpec("youth_u19", "Under-19 World Champions", "অনূর্ধ্ব-১৯ যুব দল সাফল্য", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "🥇", "BG_SPORTS_ARENA", listOf("অনূর্ধ্ব-১৯", "যুব বিশ্বকাপ")),
        SeedSpec("women_football", "SAFF Women Champions", "সাফ নারী ফুটবল শিরোপা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY, "⚽", "BG_SPORTS_ARENA", listOf("সাফ নারী দল", "সাবিনা খাতুন", "শিরোপা")),
        SeedSpec("archery_gold", "Archery & Shooting Medals", "আর্চারি ও শুটিংয়ে স্বর্ণপদক", StickerCategory.SPORTS_EDU, AnimatedStickerKind.TARGET_SCOPE, "🎯", "BG_SPORTS_ARENA", listOf("আর্চারি", "এসএ গেমস", "স্বর্ণপদক")),
        SeedSpec("athletics_sprint", "National Athletics Track", "অ্যাথলেটিকস ও দ্রুততম মানব", StickerCategory.SPORTS_EDU, AnimatedStickerKind.STOPWATCH_CHRONO, "🏃", "BG_SPORTS_ARENA", listOf("অ্যাথলেটিকস", "সাঁতার", "জাতীয় ক্রীড়া")),
        SeedSpec("chess_grandmaster", "Chess Olympiad Master", "দাবা অলিম্পিয়াড ও গ্র্যান্ডমাস্টার", StickerCategory.SPORTS_EDU, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "♟", "BG_GLASS_NAVY_RAYS", listOf("দাবা", "গ্র্যান্ডমাস্টার", "বুদ্ধির খেলা")),
        SeedSpec("esports_gaming", "National E-Sports Arena", "ই-স্পোর্টস ও গেমিং টুর্নামেন্ট", StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "🎮", "BG_HOLO_CYBER_AURORA", listOf("ই-স্পোর্টস", "গেমিং", "টুর্নামেন্ট")),
        SeedSpec("ssc_hsc_result", "SSC & HSC Board Results", "এসএসসি ও এইচএসসি ফলাফল", StickerCategory.SPORTS_EDU, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "🎓", "BG_GLASS_NAVY_RAYS", listOf("এসএসসি ফল", "এইচএসসি", "জিপিএ-৫")),
        SeedSpec("primary_stipend", "School Stipend & Midday Meal", "প্রাথমিক উপবৃত্তি ও মিড-ডে মিল", StickerCategory.SPORTS_EDU, AnimatedStickerKind.EDUCATION_BOOK, "🎒", "BG_VILLAGE_DAWN", listOf("উপবৃত্তি", "বিনামূল্যে বই", "প্রাথমিক শিক্ষা")),
        SeedSpec("madrasa_modern", "Madrasa STEM & Vocational", "মাদ্রাসা ও কারিগরি শিক্ষা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.LAPTOP_CODE, "💻", "BG_ISLAMIC_NIGHT", listOf("কারিগরি শিক্ষা", "মাদ্রাসা বোর্ড", "দক্ষতা উন্নয়ন")),
        SeedSpec("robotics_olympiad", "Robot & Math Olympiad", "গণিত ও রোবটিক্স অলিম্পিয়াড", StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "🤖", "BG_AI_MATRIX", listOf("গণিত অলিম্পিয়াড", "রোবটিক্স", "বিজ্ঞান মেলা")),
        SeedSpec("campus_hall", "University Campus & Hall", "বিশ্ববিদ্যালয় ক্যাম্পাস ও গবেষণা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.STUDENT_YOUTH, "🏫", "BG_PEOPLE_COMMUNITY", listOf("ক্যাম্পাস", "আবাসিক হল", "গবেষণা অনুদান")),
        SeedSpec("question_leak", "Zero Question-Leak Drive", "প্রশ্নফাঁস রোধ ও পরীক্ষা নিরাপত্তা", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CYBER_LOCK_VAULT, "🔒", "BG_BREAKING_RED", listOf("প্রশ্নফাঁস", "পরীক্ষা কেন্দ্র", "কড়া নিরাপত্তা")),
        SeedSpec("vocational_poly", "Polytechnic Diploma Skill", "পলিটেকনিক ও ডিপ্লোমা ইঞ্জিনিয়ারিং", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "⚙", "BG_STORY_PROFESSION_WORK", listOf("পলিটেকনিক", "ডিপ্লোমা", "ভকেশনাল")),
        SeedSpec("girl_edu", "Girls Higher Education", "নারী শিক্ষা ও বৃত্তি সহায়তা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WOMAN_PERSON, "👩‍🎓", "BG_PEOPLE_COMMUNITY", listOf("নারী শিক্ষা", "ছাত্রী বৃত্তি")),
        SeedSpec("phd_research", "Scientific Journal Patent", "গবেষণাপত্র ও পেটেন্ট উদ্ভাবন", StickerCategory.TECH_MONEY, AnimatedStickerKind.DNA_HELIX_SCIENCE, "🔬", "BG_SPACE_ORBIT", listOf("গবেষণাপত্র", "পেটেন্ট", "উদ্ভাবন")),
        SeedSpec("stadium_floodlight", "Sylhet & Ctg Cricket Venue", "সিলেট ও চট্টগ্রাম আন্তর্জাতিক ভেন্যু", StickerCategory.SPORTS_EDU, AnimatedStickerKind.LIGHT_FLARE, "🏟", "BG_SPORTS_ARENA", listOf("সিলেট স্টেডিয়াম", "জহুর আহমেদ"))
    )

    private val healthSeeds = listOf(
        SeedSpec("epi_vaccine", "Child Immunization Drops", "শিশু টিকাদান ও পোলিও সুরক্ষা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MEDICINE_PILL, "💉", "BG_MEDICAL_CLEAN", listOf("শিশু টিকা", "ইপিআই কেন্দ্র", "হাম-রুবেলা")),
        SeedSpec("dengue_platelet", "Dengue Platelets & NS1 Test", "ডেঙ্গু পরীক্ষা ও প্লাটিলেট সতর্কতা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HOSPITAL, "🩸", "BG_HOSPITAL_PULSE", listOf("এনএস১ টেস্ট", "প্লাটিলেট", "ডেঙ্গু ওয়ার্ড")),
        SeedSpec("telemedicine", "Rural Telemedicine Doctor", "টেলিমেডিসিন ও কমিউনিটি ক্লিনিক", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DOCTOR_NURSE, "🩺", "BG_MEDICAL_CLEAN", listOf("কমিউনিটি ক্লিনিক", "টেলিমেডিসিন", "স্বাস্থ্যসেবা")),
        SeedSpec("blood_donor", "Emergency Blood Donor Drive", "জরুরি রক্তদান ও থ্যালাসেমিয়া", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HEART_DONATE, "❤", "BG_HOSPITAL_PULSE", listOf("রক্তদান", "ব্লাড ডোনার", "থ্যালাসেমিয়া")),
        SeedSpec("fake_medicine", "Counterfeit Drug Crackdown", "নকল ও ভেজাল ওষুধ অভিযান", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "💊", "BG_BREAKING_RED", listOf("নকল ওষুধ", "মেয়াদোত্তীর্ণ", "ওষুধ প্রশাসন")),
        SeedSpec("maternal_care", "Safe Motherhood & Midwife", "মাতৃস্বাস্থ্য ও নিরাপদ প্রসব", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.NURSING_CAP, "🤱", "BG_MEDICAL_CLEAN", listOf("মাতৃস্বাস্থ্য", "নবজাতক", "ধাত্রী সেবা")),
        SeedSpec("heart_stroke", "Cardiac Stent & Bypass Care", "হৃদরোগ, স্ট্রোক ও জরুরি চিকিৎসা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "💓", "BG_HOSPITAL_PULSE", listOf("হৃদরোগ", "স্ট্রোক", "রিং পরানো")),
        SeedSpec("diabetes_check", "Diabetes & Hypertension Diet", "ডায়াবেটিস ও উচ্চ রক্তচাপ সচেতনতা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PIE_STATS_CHART, "🩺", "BG_MEDICAL_CLEAN", listOf("ডায়াবেটিস", "রক্তচাপ", "খাদ্যাভ্যাস")),
        SeedSpec("eye_cataract", "Free Eye Camp & Cataract", "বিনামূল্যে চক্ষু শিবির ও ছানি অপারেশন", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.CHARITY_DONATE, "👁", "BG_MEDICAL_CLEAN", listOf("চক্ষু শিবির", "ছানি অপারেশন", "দৃষ্টিশক্তি")),
        SeedSpec("kidney_dialysis", "Affordable Dialysis Unit", "কিডনি ডায়ালাইসিস ও চিকিৎসা খরচ", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HOSPITAL, "🏥", "BG_HOSPITAL_PULSE", listOf("ডায়ালাইসিস", "কিডনি রোগ", "স্বাস্থ্য বীমা")),
        SeedSpec("snake_antivenom", "Russell's Viper Antivenom", "সর্পদংশন ও এন্টিভেনম মজুত", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.INJURED_MEDICAL, "🐍", "BG_SEARCHLIGHT", listOf("এন্টিভেনম", "সর্পদংশন", "উপজেলা হাসপাতাল")),
        SeedSpec("cancer_screen", "Early Cancer Screening", "ক্যান্সার শনাক্তকরণ ও কেমোথেরাপি", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DNA_HELIX_SCIENCE, "🎗", "BG_MEDICAL_CLEAN", listOf("ক্যান্সার", "প্রাথমিক শনাক্ত")),
        SeedSpec("heatstroke_ors", "Heatstroke & Saline Hydration", "হিটস্ট্রোক সতর্কতা ও স্যালাইন", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.WATER_DROP, "💧", "BG_STORY_CLIMATE_EARTH", listOf("হিটস্ট্রোক", "ওরস্যালাইন", "গরমে সতর্কতা")),
        SeedSpec("antibiotic_resist", "Stop Unprescribed Antibiotics", "অ্যান্টিবায়োটিক রেজিস্ট্যান্স সতর্কতা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MEDICINE_PILL, "⚠", "BG_BREAKING_RED", listOf("অ্যান্টিবায়োটিক", "চিকিৎসকের পরামর্শ")),
        SeedSpec("medical_oxygen", "Hospital Central Oxygen", "হাসপাতালে কেন্দ্রীয় অক্সিজেন প্ল্যান্ট", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.AMBULANCE_RESCUE, "🫁", "BG_MEDICAL_CLEAN", listOf("অক্সিজেন প্ল্যান্ট", "জরুরি ওয়ার্ড")),
        SeedSpec("burn_unit", "Burn & Plastic Surgery Care", "বার্ন ইউনিট ও অগ্নিদগ্ধ চিকিৎসা", StickerCategory.WAR_FIGHT, AnimatedStickerKind.INJURED_MEDICAL, "🚑", "BG_HOSPITAL_PULSE", listOf("বার্ন ইনস্টিটিউট", "দগ্ধ রোগী")),
        SeedSpec("rural_ambulance", "River & Rural Ambulance", "নৌ-অ্যাম্বুলেন্স ও জরুরি পরিবহন", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.AMBULANCE_RESCUE, "🚤", "BG_RIVER_PADMA", listOf("নৌ অ্যাম্বুলেন্স", "উপকূল স্বাস্থ্য")),
        SeedSpec("nutrition_vitamin", "Vitamin-A Plus Campaign", "ভিটামিন এ প্লাস ও শিশু পুষ্টি", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.FOOD_BASKET_RICE, "🍎", "BG_STORY_FOOD_MARKET", listOf("ভিটামিন এ", "শিশু স্বাস্থ্য"))
    )

    private val variants = listOf(
        VariantSpec("s01", "Maritime Blue", "মেরিটাইম নীল", 0xFF0EA5E9L, 0xFFFACC15L, StickerMotion.FLOAT),
        VariantSpec("s02", "Justice Gold", "বিচার গোল্ড", 0xFFCA8A04L, 0xFF0F172AL, StickerMotion.PULSE),
        VariantSpec("s03", "Stadium Green", "স্টেডিয়াম সবুজ", 0xFF16A34AL, 0xFFFFFFFFL, StickerMotion.BOUNCE),
        VariantSpec("s04", "Medical Teal", "মেডিকেল টিল", 0xFF14B8A6L, 0xFFE2E8F0L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("s05", "Crimson Alert", "জরুরি লাল", 0xFFE11D48L, 0xFFFEF08AL, StickerMotion.SHAKE),
        VariantSpec("s06", "Scholar Indigo", "স্কলার ইনডিগো", 0xFF4F46E5L, 0xFFFDE047L, StickerMotion.POP_SPRING),
        VariantSpec("s07", "Ocean Cyan", "সমুদ্র সায়ান", 0xFF06B6D4L, 0xFF0F172AL, StickerMotion.FLY_ACROSS),
        VariantSpec("s08", "Emerald Care", "স্বাস্থ্য সবুজ", 0xFF10B981L, 0xFFFFFFFFL, StickerMotion.GLIDE_RISE),
        VariantSpec("s09", "Amber Verdict", "অ্যাম্বার রায়", 0xFFF59E0BL, 0xFF1E293BL, StickerMotion.SWING_PENDULUM),
        VariantSpec("s10", "Slate Court", "স্লেট আদালত", 0xFF475569L, 0xFF38BDF8L, StickerMotion.FLOAT),
        VariantSpec("s11", "Trophy Gold", "ট্রফি গোল্ড", 0xFFD97706L, 0xFFFEF9C3L, StickerMotion.ZOOM_SLAM),
        VariantSpec("s12", "Ruby Pulse", "রুবি পালস", 0xFFF43F5EL, 0xFFFFFFFFL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("s13", "Cobalt Harbor", "কোবাল্ট বন্দর", 0xFF2563EBL, 0xFFFACC15L, StickerMotion.SPIN_ORBIT),
        VariantSpec("s14", "Mint Relief", "মিন্ট রিলিফ", 0xFF059669L, 0xFFDCFCE7L, StickerMotion.BOUNCE),
        VariantSpec("s15", "Royal Purple", "রয়াল বেগুনি", 0xFF7C3AEDL, 0xFF22D3EEL, StickerMotion.PULSE),
        VariantSpec("s16", "Coral Shield", "কোরাল শিল্ড", 0xFFEA580CL, 0xFFFEF08AL, StickerMotion.POP_SPRING),
        VariantSpec("s17", "Deep Navy", "গভীর নেভি", 0xFF1E3A8AL, 0xFFE2E8F0L, StickerMotion.FLOAT),
        VariantSpec("s18", "Crimson Gold", "লাল সোনালি", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.SHAKE)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        curated +
            expandSeeds("p37_port", portSeeds, variants) +
            expandSeeds("p37_law", lawSeeds, variants) +
            expandSeeds("p37_sedu", sportsEduSeeds, variants) +
            expandSeeds("p37_hlth", healthSeeds, variants)
    }
}
