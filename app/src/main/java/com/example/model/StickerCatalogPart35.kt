package com.example.model

/**
 * 1,310 Reference-Style Missing Domain Elements:
 * - 4 New Full-Frame Story Diorama Scenes (`BG_STORY_*`)
 * - Traffic Congestion, Metro & Highway Toll (যানজট, মেট্রো ও সড়ক)
 * - Climate, AQI Air Pollution & Green Energy (জলবায়ু ও পরিবেশ দূষণ)
 * - Culture, Book Fair, Shaheed Minar & Heritage (সংস্কৃতি, বইমেলা ও ঐতিহ্য)
 * - Passport, Visa Queue & NRB Remittance (পাসপোর্ট, ভিসা ও রেমিট্যান্স)
 */
object StickerCatalogPart35 {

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
        // 4 New Full-Frame Procedural Story Dioramas
        bgEntry(
            id = "bg_story_traffic_metro",
            title = "Traffic Gridlock & Metro Diorama",
            bnTitle = "যানজট, ফ্লাইওভার ও মেট্রো দৃশ্য",
            baseKind = AnimatedStickerKind.TRAFFIC_CONGESTION_JAM,
            themeId = "BG_STORY_TRAFFIC_METRO",
            primaryArgb = 0xFF10162CL,
            accentArgb = 0xFFEF4444L,
            keywords = listOf("traffic diorama", "metro flyover", "gridlock bg", "যানজট দৃশ্য", "মেট্রো ফ্লাইওভার")
        ),
        bgEntry(
            id = "bg_story_climate_earth",
            title = "Climate AQI & Earth Diorama",
            bnTitle = "জলবায়ু, বায়ুদূষণ ও পৃথিবী দৃশ্য",
            baseKind = AnimatedStickerKind.CLIMATE_ENVIRONMENT,
            themeId = "BG_STORY_CLIMATE_EARTH",
            primaryArgb = 0xFF0C2E38L,
            accentArgb = 0xFF10B981L,
            keywords = listOf("climate diorama", "earth aqi bg", "জলবায়ু দৃশ্য", "পরিবেশ দৃশ্য")
        ),
        bgEntry(
            id = "bg_story_airport_transit",
            title = "Airport Runway & Transit Diorama",
            bnTitle = "বিমানবন্দর রানওয়ে ও প্রবাস দৃশ্য",
            baseKind = AnimatedStickerKind.PASSPORT_REMITTANCE,
            themeId = "BG_STORY_AIRPORT_TRANSIT",
            primaryArgb = 0xFF0C1A3EL,
            accentArgb = 0xFFFACC15L,
            keywords = listOf("airport diorama", "runway bg", "বিমানবন্দর দৃশ্য", "ইমিগ্রেশন দৃশ্য")
        ),
        bgEntry(
            id = "bg_story_digital_fraud_lab",
            title = "Cyber Scam & Phishing Lab Diorama",
            bnTitle = "সাইবার প্রতারণা ও ফিশিং ল্যাব দৃশ্য",
            baseKind = AnimatedStickerKind.SCAM_CYBER_AWARENESS,
            themeId = "BG_STORY_DIGITAL_FRAUD_LAB",
            primaryArgb = 0xFF1C0A20L,
            accentArgb = 0xFFF43F5EL,
            keywords = listOf("cyber fraud bg", "phishing lab", "ফিশিং ল্যাব", "সাইবার সতর্কতা দৃশ্য")
        ),

        // 10 Curated Hero Badges
        sEntry("p35_hero_traffic_jam", "City Traffic Gridlock", "নগর যানজট ও সিগন্যাল", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚦", 0xFFEF4444L, 0xFFFACC15L, StickerMotion.SHAKE, "BG_STORY_TRAFFIC_METRO", listOf("traffic jam", "gridlock", "যানজট", "জট", "মহানগর", "ট্রাফিক জ্যাম", "সিগন্যাল")),
        sEntry("p35_hero_metro_elevated", "Elevated Express Toll", "এলিভেটেড এক্সপ্রেসওয়ে টোল", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🛣", 0xFF06B6D4L, 0xFFF59E0BL, StickerMotion.FLY_ACROSS, "BG_STORY_TRAFFIC_METRO", listOf("expressway", "toll plaza", "টোল", "প্লাজা", "জট", "এলিভেটেড এক্সপ্রেসওয়ে", "টোল প্লাজা")),
        sEntry("p35_hero_climate_aqi", "Dhaka AQI Air Alert", "বায়ুদূষণ ও একিউআই সূচক", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌫", 0xFF10B981L, 0xFFFACC15L, StickerMotion.FLOAT, "BG_STORY_CLIMATE_EARTH", listOf("aqi", "air quality", "বায়ুদূষণ", "জলবায়ু", "দূষণ", "একিউআই", "ধোঁয়াশা")),
        sEntry("p35_hero_climate_heat", "Heatwave & Carbon Risk", "তাপপ্রবাহ ও জলবায়ু ঝুঁকি", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌍", 0xFFEA580CL, 0xFF38BDF8L, StickerMotion.PULSE, "BG_STORY_CLIMATE_EARTH", listOf("climate crisis", "global warming", "জলবায়ু", "পরিবর্তন", "জলবায়ু পরিবর্তন", "উষ্ণায়ন")),
        sEntry("p35_hero_culture_boimela", "Ekushey Book Fair", "অমর একুশে বইমেলা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "📚", 0xFFE11D48L, 0xFFFEF08AL, StickerMotion.BOUNCE, "BG_STORY_HOUSING_SHELTER", listOf("ekushey book fair", "বইমেলা", "একুশে", "সংস্কৃতি", "লোকসংস্কৃতি", "শহীদ মিনার")),
        sEntry("p35_hero_culture_boishakh", "Pohela Boishakh Heritage", "পহেলা বৈশাখ ও লোকসংস্কৃতি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🎭", 0xFFF59E0BL, 0xFFE11D48L, StickerMotion.FLOAT, "BG_STORY_VILLAGE_MORNING", listOf("pohela boishakh", "লোকসংস্কৃতি", "বৈশাখ", "পহেলা", "পহেলা বৈশাখ", "মঙ্গল শোভাযাত্রা")),
        sEntry("p35_hero_remit_nrb", "NRB Remittance Flow", "প্রবাসী রেমিট্যান্স প্রবাহ", StickerCategory.TECH_MONEY, AnimatedStickerKind.PASSPORT_REMITTANCE, "✈", 0xFF16A34AL, 0xFFFACC15L, StickerMotion.GLIDE_RISE, "BG_STORY_AIRPORT_TRANSIT", listOf("remittance", "expat income", "রেমিট্যান্স", "প্রবাসী", "পাসপোর্ট", "ইমিগ্রেশন", "বৈধ পথ")),
        sEntry("p35_hero_passport_visa", "E-Passport & Visa Queue", "ই-পাসপোর্ট ও ভিসা জট", StickerCategory.AIR_SKY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🛂", 0xFF0EA5E9L, 0xFFFEF08AL, StickerMotion.PULSE, "BG_STORY_AIRPORT_TRANSIT", listOf("e-passport", "visa delay", "ই-পাসপোর্ট", "পাসপোর্ট", "ইমিগ্রেশন", "ভিসা জট", "দূতাবাস")),
        sEntry("p35_hero_plastic_ban", "Plastic & River Waste", "প্লাস্টিক বর্জ্য ও নদী দূষণ", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "♻", 0xFF14B8A6L, 0xFFFACC15L, StickerMotion.SPIN_ORBIT, "BG_STORY_CLIMATE_EARTH", listOf("plastic ban", "recycling", "প্লাস্টিক বর্জ্য", "পরিবেশ", "দূষণ", "পলিথিন বন্ধ", "নদী রক্ষা")),
        sEntry("p35_hero_rail_commute", "Commuter Rail Delay", "কমিউটার ট্রেন ও সিডিউল", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚆", 0xFF3B82F6L, 0xFFFACC15L, StickerMotion.FLY_ACROSS, "BG_STORY_TRAFFIC_METRO", listOf("rail delay", "commuter", "ট্রেন সিডিউল", "রেল জট"))
    )

    private val trafficSeeds = listOf(
        SeedSpec("dhaka_jam", "Mega City Gridlock", "ঢাকা মহানগর যানজট", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚦", "BG_STORY_TRAFFIC_METRO", listOf("যানজট", "মেগাসিটি জট", "রাস্তা বন্ধ")),
        SeedSpec("bridge_toll", "Bridge Toll Queue", "সেতু টোল প্লাজা জট", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🛣", "BG_STORY_TRAFFIC_METRO", listOf("টোল প্লাজা", "টোল আদায়", "সেতু যানজট")),
        SeedSpec("footpath_hawker", "Footpath Congestion", "ফুটপাত দখল ও জট", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚶", "BG_STORY_TRAFFIC_METRO", listOf("ফুটপাত", "পথচারী জট", "হকার উচ্ছেদ")),
        SeedSpec("wrong_way_drive", "Wrong-Way Lane Violation", "উল্টো পথে গাড়ি চালানো", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "⛔", "BG_STORY_TRAFFIC_METRO", listOf("উল্টো পথ", "ট্রাফিক আইন", "জরিমানা")),
        SeedSpec("rail_crossing", "Level Crossing Jam", "রেলগেট ক্রসিং যানজট", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚧", "BG_STORY_TRAFFIC_METRO", listOf("রেলগেট", "ক্রসিং জট", "গেট ব্যারিয়ার")),
        SeedSpec("illegal_parking", "Roadside Illegal Parking", "সড়কে অবৈধ পার্কিং", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🅿", "BG_STORY_TRAFFIC_METRO", listOf("অবৈধ পার্কিং", "বাস স্ট্যান্ড", "রেকার")),
        SeedSpec("highway_tailback", "Eid Highway Tailback", "মহাসড়কে দীর্ঘ যানজট", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚌", "BG_STORY_TRAFFIC_METRO", listOf("মহাসড়ক জট", "ঈদযাত্রা জট", "টাঙ্গাইল মহাসড়ক")),
        SeedSpec("ferry_ghat_wait", "Ferry Terminal Queue", "ফেরিঘাট পারাপার জট", StickerCategory.RIVER_BOAT, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "⛴", "BG_STORY_TRAFFIC_METRO", listOf("ফেরিঘাট জট", "পাটুরিয়া", "পারাপার অপেক্ষা")),
        SeedSpec("fitness_expired", "Unfit Vehicle Drive", "ফিটনেসবিহীন যানবাহন", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚐", "BG_STORY_TRAFFIC_METRO", listOf("ফিটনেসবিহীন", "লক্কড়ঝক্কড় বাস", "বিআরটিএ")),
        SeedSpec("speed_camera", "Highway Speed Trap", "মহাসড়কে স্পিড গান", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "📷", "BG_STORY_TRAFFIC_METRO", listOf("স্পিড গান", "গতিসীমা", "হাইওয়ে পুলিশ")),
        SeedSpec("rickshaw_lane", "Battery Rickshaw Surge", "অটোরিকশা ও মূল সড়ক", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🛺", "BG_STORY_TRAFFIC_METRO", listOf("অটোরিকশা", "ব্যাটারিচালিত", "সিএনজি")),
        SeedSpec("metro_crowd", "Metro Station Rush", "মেট্রো স্টেশন ভিড়", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚇", "BG_STORY_TRAFFIC_METRO", listOf("মেট্রোরেল ভিড়", "র‍্যাপিড পাস", "এমআরটি পাস")),
        SeedSpec("bus_counter", "Bus Terminal Chaos", "টার্মিনাল ও কাউন্টার ভিড়", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🎫", "BG_STORY_TRAFFIC_METRO", listOf("বাস টার্মিনাল", "টিকিট কালোবাজারি", "ভাড়া নৈরাজ্য")),
        SeedSpec("fuel_queue", "CNG & Fuel Station Line", "ফুয়েল পাম্পে দীর্ঘ সারি", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "⛽", "BG_STORY_TRAFFIC_METRO", listOf("পেট্রোল পাম্প", "সিএনজি স্টেশন", "তেল সংকট")),
        SeedSpec("smart_signal", "AI Smart Traffic Signal", "স্মার্ট ট্রাফিক সিগন্যাল", StickerCategory.TECH_MONEY, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🟢", "BG_STORY_TRAFFIC_METRO", listOf("ডিজিটাল সিগন্যাল", "ট্রাফিক ব্যবস্থাপনা")),
        SeedSpec("flyover_loop", "Flyover Ramp Bottleneck", "ফ্লাইওভার র‍্যাম্প জট", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🌉", "BG_STORY_TRAFFIC_METRO", listOf("ফ্লাইওভার জট", "ইউটার্ন", "র‍্যাম্প")),
        SeedSpec("ambulance_corridor", "Emergency Lane Block", "যানজটে অ্যাম্বুলেন্স আটক", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🚑", "BG_STORY_TRAFFIC_METRO", listOf("অ্যাম্বুলেন্স পথ", "জরুরি লেন", "সিগন্যাল ছাড়")),
        SeedSpec("waterlog_street", "Monsoon Street Gridlock", "বৃষ্টিতে সড়কে জলজট", StickerCategory.WATER_SKY, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "🌧", "BG_STORY_TRAFFIC_METRO", listOf("জলজট", "জলাবদ্ধ সড়ক", "বর্ষা যানজট"))
    )

    private val climateSeeds = listOf(
        SeedSpec("aqi_hazard", "Hazardous Air Index", "দূষিত বায়ুর ঝুঁকি সূচক", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "😷", "BG_STORY_CLIMATE_EARTH", listOf("বায়ুদূষণ", "একিউআই", "ধূলিকণা")),
        SeedSpec("brick_kiln_smog", "Illegal Brick Kiln Smoke", "ইটভাটার কালো ধোঁয়া", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🏭", "BG_STORY_CLIMATE_EARTH", listOf("ইটভাটা", "কালো ধোঁয়া", "শিল্প দূষণ")),
        SeedSpec("river_toxic", "Industrial River Effluents", "নদীতে কারখানার বর্জ্য", StickerCategory.RIVER_BOAT, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🧪", "BG_STORY_CLIMATE_EARTH", listOf("নদী দূষণ", "বুড়িগঙ্গা", "শিল্প বর্জ্য")),
        SeedSpec("plastic_ocean", "Single-Use Plastic Ban", "পলিথিন ও প্লাস্টিক বর্জ্য", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🛍", "BG_STORY_CLIMATE_EARTH", listOf("প্লাস্টিক", "পলিথিন", "বর্জ্য ব্যবস্থাপনা")),
        SeedSpec("salinity_coast", "Coastal Salinity Rise", "উপকূলে লবণাক্ততা বৃদ্ধি", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌊", "BG_STORY_CLIMATE_EARTH", listOf("লবণাক্ততা", "উপকূলীয় অঞ্চল", "সমুদ্রপৃষ্ঠ")),
        SeedSpec("sundarban_shield", "Sundarbans Mangrove Shield", "সুন্দরবন ও ম্যানগ্রোভ সুরক্ষা", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌿", "BG_STORY_CLIMATE_EARTH", listOf("সুন্দরবন", "ম্যানগ্রোভ", "জীববৈচিত্র্য")),
        SeedSpec("heat_island", "Urban Heat Island", "নগর তাপপ্রবাহ ও উষ্ণতা", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌡", "BG_STORY_CLIMATE_EARTH", listOf("তাপপ্রবাহ", "হিটওয়েভ", "নগর তাপমাত্রা")),
        SeedSpec("tree_drive", "Million Tree Plantation", "বৃক্ষরোপণ ও সবুজায়ন", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌳", "BG_STORY_CLIMATE_EARTH", listOf("বৃক্ষরোপণ", "সবুজায়ন", "বনায়ন")),
        SeedSpec("sound_pollution", "Hydraulic Horn Decibel", "শব্দদূষণ ও হাইড্রোলিক হর্ন", StickerCategory.CITY_ROAD, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "📢", "BG_STORY_CLIMATE_EARTH", listOf("শব্দদূষণ", "হাইড্রোলিক হর্ন", "ডেসিবেল")),
        SeedSpec("green_hydrogen", "Clean Wind & Solar Grid", "সবুজ জ্বালানি ও বায়ুশক্তি", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "💨", "BG_STORY_CLIMATE_EARTH", listOf("বায়ুবিদ্যুৎ", "সবুজ শক্তি", "নবায়নযোগ্য")),
        SeedSpec("hill_cutting", "Hill Cutting Landslide", "পাহাড় কাটা ও ভূমিধস", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "⛰", "BG_STORY_CLIMATE_EARTH", listOf("পাহাড় কাটা", "ভূমিধস", "টিলা ধ্বংস")),
        SeedSpec("groundwater_drop", "Groundwater Table Drop", "ভূগর্ভস্থ পানির স্তর হ্রাস", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "💧", "BG_STORY_CLIMATE_EARTH", listOf("ভূগর্ভস্থ পানি", "খরা", "পানির স্তর")),
        SeedSpec("climate_refugee", "Climate Displacement", "জলবায়ু উদ্বাস্তু সংকট", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "⛺", "BG_STORY_CLIMATE_EARTH", listOf("জলবায়ু উদ্বাস্তু", "নদীভাঙন ক্ষতিগ্রস্ত")),
        SeedSpec("cop_summit", "Global Climate Fund", "জলবায়ু তহবিল ও সম্মেলন", StickerCategory.GOV_CARD, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🌐", "BG_STORY_CLIMATE_EARTH", listOf("কপ সম্মেলন", "জলবায়ু তহবিল", "কার্বন ক্রেডিট")),
        SeedSpec("ewaste_dump", "E-Waste Toxic Hazard", "ই-বর্জ্য ও ব্যাটারি দূষণ", StickerCategory.TECH_MONEY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🔋", "BG_STORY_CLIMATE_EARTH", listOf("ই-বর্জ্য", "ব্যাটারি রিসাইক্লিং", "বিষাক্ত বর্জ্য")),
        SeedSpec("wetland_fill", "Wetland & Haor Grab", "জলাভূমি ও বিল ভরাট", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "🦆", "BG_STORY_CLIMATE_EARTH", listOf("জলাভূমি", "খাল-বিল ভরাট", "হাওর রক্ষা")),
        SeedSpec("ozone_recover", "Ozone & Clean Air Pact", "ওজোন স্তর ও নির্মল বায়ু", StickerCategory.AIR_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "☀", "BG_STORY_CLIMATE_EARTH", listOf("ওজোন স্তর", "নির্মল বায়ু", "সবুজ নীতি")),
        SeedSpec("flash_flood_haor", "Early Flash Flood Warning", "আগাম পাহাড়ি ঢল সতর্কতা", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "⛈", "BG_STORY_CLIMATE_EARTH", listOf("পাহাড়ি ঢল", "আগাম বন্যা", "আবহাওয়া পূর্বাভাস"))
    )

    private val cultureSeeds = listOf(
        SeedSpec("ekushey_feb", "Mother Language Tribute", "একুশে ফেব্রুয়ারি ভাষা শহীদ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🏛", "BG_STORY_PATRIOT_SUMMIT", listOf("ভাষা দিবস", "একুশে ফেব্রুয়ারি", "শহীদ মিনার")),
        SeedSpec("boimela_stall", "Bangla Academy Book Fair", "বাংলা একাডেমি বইমেলা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "📖", "BG_STORY_DOC_ARCHIVE_ROYAL", listOf("বইমেলা", "নতুন বই", "প্রকাশনা")),
        SeedSpec("boishakh_fair", "Baishakhi Cultural Fair", "বৈশাখী মেলা ও শোভাযাত্রা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🎨", "BG_STORY_VILLAGE_MORNING", listOf("পহেলা বৈশাখ", "বৈশাখী মেলা", "নববর্ষ")),
        SeedSpec("baul_folk", "Baul & Lalon Folk Music", "বাউল গান ও লালন মেলা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🪕", "BG_STORY_VILLAGE_DUSK", listOf("বাউল গান", "লালন", "লোকগীতি", "একতারা")),
        SeedSpec("cinema_hall", "National Film Festival", "চলচ্চিত্র ও নাট্য উৎসব", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🎬", "BG_STORY_CINEMA_NOIR_SPOTLIGHT", listOf("চলচ্চিত্র", "সিনেমা", "মঞ্চনাটক")),
        SeedSpec("museum_relic", "Archaeological Heritage", "প্রত্নতত্ত্ব ও জাদুঘর", StickerCategory.GOV_CARD, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🏺", "BG_STORY_DOC_ARCHIVE_ROYAL", listOf("জাদুঘর", "মহাস্থানগড়", "পাহাড়পুর", "প্রত্নতত্ত্ব")),
        SeedSpec("pitha_utshab", "Winter Pitha Festival", "নবান্ন ও শীতকালীন পিঠা উৎসব", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🥞", "BG_STORY_VILLAGE_MORNING", listOf("নবান্ন", "পিঠা উৎসব", "গ্রামবাংলা")),
        SeedSpec("rickshaw_art", "UNESCO Rickshaw Art", "ইউনেস্কো স্বীকৃত রিকশাচিত্র", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🖼", "BG_STORY_CLOTHING_TEXTILE", listOf("রিকশাচিত্র", "ইউনেস্কো ঐতিহ্য", "শিল্পকলা")),
        SeedSpec("pottery_craft", "Dhamrai Brass & Pottery", "মৃৎশিল্প ও কাঁসা-পিতল", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🫖", "BG_STORY_PROFESSION_WORK", listOf("মৃৎশিল্প", "কাঁসা শিল্প", "শীতলপাটি")),
        SeedSpec("theatre_stage", "Shilpakala Stage Drama", "শিল্পকলা ও পথনাটক", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🎭", "BG_STORY_ROAST_STAGE", listOf("শিল্পকলা", "নাট্যমঞ্চ", "আবৃত্তি")),
        SeedSpec("poetry_meet", "Literary & Poetry Meet", "কবিতা উৎসব ও সাহিত্য সভা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "✒", "BG_STORY_DOCUMENT_LETTER", listOf("কবিতা", "সাহিত্য", "লেখক সম্মেলন")),
        SeedSpec("victory_parade", "Independence Heritage Day", "স্বাধীনতা ও বিজয় উৎসব", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🇧🇩", "BG_STORY_PATRIOT_SUMMIT", listOf("বিজয় দিবস", "স্বাধীনতা দিবস", "স্মৃতিসৌধ")),
        SeedSpec("classical_dance", "Folk & Classical Dance", "নৃত্যকলা ও সংস্কৃতি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "💃", "BG_STORY_CELEBRATION_PARTY", listOf("নৃত্য", "সাংস্কৃতিক অনুষ্ঠান")),
        SeedSpec("tribal_festival", "Hill Tracts Ethnic Fest", "পাহাড়ি বৈসাবি ও আদিবাসী উৎসব", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🎊", "BG_STORY_HILLS_MIST", listOf("বৈসাবি", "পাহাড়ি উৎসব", "বৈচিত্র্য")),
        SeedSpec("library_movement", "Public Library Revival", "গণগ্রন্থাগার ও পাঠাভ্যাস", StickerCategory.SPORTS_EDU, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "📚", "BG_STORY_DOC_ARCHIVE_ROYAL", listOf("গণগ্রন্থাগার", "পাঠাগার", "বই পড়া")),
        SeedSpec("boat_race", "Gram Bangla Nouka Baich", "ঐতিহ্যবাহী নৌকা বাইচ", StickerCategory.RIVER_BOAT, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🚣", "BG_STORY_RIVER_PADMA", listOf("নৌকা বাইচ", "নদী উৎসব")),
        SeedSpec("kite_sakrain", "Old Dhaka Sakrain Kite", "সাকরাইন ও ঘুড়ি উৎসব", StickerCategory.CITY_ROAD, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🪁", "BG_STORY_CITY_SUNSET", listOf("সাকরাইন", "ঘুড়ি উৎসব", "পুরান ঢাকা")),
        SeedSpec("puppet_show", "Traditional Puppet Theatre", "পুতুল নাচ ও লোককথা", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "🎎", "BG_STORY_VILLAGE_DUSK", listOf("পুতুল নাচ", "লোককাহিনী", "যাত্রাপালা"))
    )

    private val passportSeeds = listOf(
        SeedSpec("nrb_remittance", "Official Banking Remittance", "ব্যাংকিং চ্যানেলে রেমিট্যান্স", StickerCategory.TECH_MONEY, AnimatedStickerKind.PASSPORT_REMITTANCE, "💵", "BG_STORY_AIRPORT_TRANSIT", listOf("রেমিট্যান্স", "প্রবাসী আয়", "বৈধ চ্যানেল")),
        SeedSpec("middle_east_worker", "Gulf Expat Workforce", "মধ্যপ্রাচ্য প্রবাসী শ্রমবাজার", StickerCategory.AIR_SKY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🏗", "BG_STORY_AIRPORT_TRANSIT", listOf("সৌদি আরব", "দুবাই প্রবাসী", "মালয়েশিয়া")),
        SeedSpec("epassport_gate", "Airport E-Gate Immigration", "বিমানবন্দর ই-গেট ও ইমিগ্রেশন", StickerCategory.AIR_SKY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🛂", "BG_STORY_AIRPORT_TRANSIT", listOf("ইমিগ্রেশন", "ই-গেট", "বোর্ডিং পাস")),
        SeedSpec("visa_syndicate", "Visa Broker Fraud Alert", "ভিসা দালাল ও প্রতারণা চক্র", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.PASSPORT_REMITTANCE, "🚨", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ভিসা দালাল", "আদম পাচার", "ভুয়া ভিসা")),
        SeedSpec("student_abroad", "Global Scholarship Visa", "উচ্চশিক্ষা ও স্টুডেন্ট ভিসা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.PASSPORT_REMITTANCE, "🎓", "BG_STORY_AIRPORT_TRANSIT", listOf("স্টুডেন্ট ভিসা", "স্কলারশিপ", "বিদেশ যাত্রা")),
        SeedSpec("cargo_terminal", "Airport Cargo & Baggage", "কার্গো ও লাগেজ ব্যবস্থাপনা", StickerCategory.AIR_SKY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🧳", "BG_STORY_AIRPORT_TRANSIT", listOf("লাগেজ", "কার্গো ভিলেজ", "ব্যাগ হ্যান্ডলিং")),
        SeedSpec("embassy_queue", "Embassy Visa Appointment", "দূতাবাস ও ভিসা সাক্ষাৎকার", StickerCategory.GOV_CARD, AnimatedStickerKind.PASSPORT_REMITTANCE, "🏢", "BG_STORY_AIRPORT_TRANSIT", listOf("দূতাবাস", "এম্বাসি", "ভিসা ফি")),
        SeedSpec("incentive_bonus", "2.5% Remittance Incentive", "রেমিট্যান্সে নগদ প্রণোদনা", StickerCategory.TECH_MONEY, AnimatedStickerKind.PASSPORT_REMITTANCE, "📈", "BG_STORY_AIRPORT_TRANSIT", listOf("প্রণোদনা", "বৈদেশিক মুদ্রা রিজার্ভ")),
        SeedSpec("bmet_training", "BMET Skill Certificate", "বিএমইটি প্রশিক্ষণ ও স্মার্ট কার্ড", StickerCategory.GOV_CARD, AnimatedStickerKind.PASSPORT_REMITTANCE, "🪪", "BG_STORY_PROFESSION_WORK", listOf("বিএমইটি", "জনশক্তি কার্ড", "দক্ষ শ্রমিক")),
        SeedSpec("customs_gold", "Airport Customs Seizure", "বিমানবন্দর কাস্টমস ও শুল্ক", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.PASSPORT_REMITTANCE, "🛃", "BG_STORY_AIRPORT_TRANSIT", listOf("কাস্টমস", "শুল্ক গোয়েন্দা", "গ্রিন চ্যানেল")),
        SeedSpec("air_ticket_hike", "Airfare & Ticket Syndicate", "বিমান টিকিটের চড়া দাম", StickerCategory.AIR_SKY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🎫", "BG_STORY_AIRPORT_TRANSIT", listOf("বিমান ভাড়া", "টিকিট সিন্ডিকেট", "এয়ারলাইন্স")),
        SeedSpec("medical_gamca", "GAMCA Medical Clearance", "বিদেশগামী মেডিকেল পরীক্ষা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PASSPORT_REMITTANCE, "🩺", "BG_STORY_AIRPORT_TRANSIT", listOf("গামকা", "মেডিকেল ফিটনেস")),
        SeedSpec("seafarer_visa", "Merchant Mariner Sign-On", "মেরিন নাবিক ও শিপ ক্রু", StickerCategory.RIVER_BOAT, AnimatedStickerKind.PASSPORT_REMITTANCE, "⚓", "BG_STORY_AIRPORT_TRANSIT", listOf("মেরিন অফিসার", "নাবিক")),
        SeedSpec("dual_citizenship", "Diaspora Dual Passport", "দ্বৈত নাগরিকত্ব ও প্রবাসী ভোট", StickerCategory.GOV_CARD, AnimatedStickerKind.PASSPORT_REMITTANCE, "📘", "BG_STORY_AIRPORT_TRANSIT", listOf("দ্বৈত নাগরিকত্ব", "প্রবাসী অধিকার")),
        SeedSpec("euro_skill", "Europe Skilled Migration", "ইউরোপ ও পূর্ব এশিয়া শ্রমবাজার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.PASSPORT_REMITTANCE, "🌍", "BG_STORY_AIRPORT_TRANSIT", listOf("ইউরোপ ভিসা", "জাপান কর্মী", "কোরিয়া ইপিএস")),
        SeedSpec("repat_rescue", "Stranded Expat Repatriation", "আটকে পড়া প্রবাসী উদ্ধার", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PASSPORT_REMITTANCE, "🤝", "BG_STORY_AIRPORT_TRANSIT", listOf("প্রবাসী উদ্ধার", "সাহায্য ডেস্ক")),
        SeedSpec("forex_hundi", "Anti-Hundi Awareness", "হুন্ডি প্রতিরোধ ও বৈধ ব্যাংক", StickerCategory.TECH_MONEY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🏦", "BG_STORY_AIRPORT_TRANSIT", listOf("হুন্ডি", "মানি এক্সচেঞ্জ", "ডলার রেট")),
        SeedSpec("third_terminal", "Terminal-3 Aviation Hub", "থার্ড টার্মিনাল ও আধুনিক বিমানবন্দর", StickerCategory.AIR_SKY, AnimatedStickerKind.PASSPORT_REMITTANCE, "🛫", "BG_STORY_AIRPORT_TRANSIT", listOf("থার্ড টার্মিনাল", "হযরত শাহজালাল"))
    )

    private val variants = listOf(
        VariantSpec("p01", "Transit Cyan", "ট্রানজিট সায়ান", 0xFF06B6D4L, 0xFFFACC15L, StickerMotion.FLY_ACROSS),
        VariantSpec("p02", "Signal Crimson", "সিগন্যাল লাল", 0xFFE11D48L, 0xFFFFFFFFL, StickerMotion.SHAKE),
        VariantSpec("p03", "Eco Emerald", "ইকো সবুজ", 0xFF10B981L, 0xFFFEF08AL, StickerMotion.FLOAT),
        VariantSpec("p04", "Heritage Amber", "ঐতিহ্য অ্যাম্বার", 0xFFF59E0BL, 0xFF101A19L, StickerMotion.BOUNCE),
        VariantSpec("p05", "Aviation Navy", "অ্যাভিয়েশন নেভি", 0xFF1E3A8AL, 0xFF38BDF8L, StickerMotion.PULSE),
        VariantSpec("p06", "Alert Coral", "অ্যালার্ট কোরাল", 0xFFF43F5EL, 0xFFFEF08AL, StickerMotion.ZOOM_SLAM),
        VariantSpec("p07", "Teal Horizon", "টিল হরাইজন", 0xFF14B8A6L, 0xFFFFFFFFL, StickerMotion.GLIDE_RISE),
        VariantSpec("p08", "Royal Gold", "রয়াল গোল্ড", 0xFFCA8A04L, 0xFF0F172AL, StickerMotion.POP_SPRING),
        VariantSpec("p09", "Indigo Night", "ইনডিগো রাত", 0xFF6366F1L, 0xFFFDE047L, StickerMotion.SPIN_ORBIT),
        VariantSpec("p10", "Slate Steel", "স্লেট স্টিল", 0xFF475569L, 0xFF38BDF8L, StickerMotion.FLOAT),
        VariantSpec("p11", "Saffron Dusk", "জাফরান গোধূলি", 0xFFEA580CL, 0xFFFDE68AL, StickerMotion.SWING_PENDULUM),
        VariantSpec("p12", "Mint Fresh", "মিন্ট ফ্রেশ", 0xFF059669L, 0xFFDCFCE7L, StickerMotion.BOUNCE),
        VariantSpec("p13", "Violet Neon", "ভায়োলেট নিয়ন", 0xFF7C3AEDL, 0xFF22D3EEL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("p14", "Forest Moss", "ফরেস্ট মস", 0xFF16A34AL, 0xFFFACC15L, StickerMotion.PULSE),
        VariantSpec("p15", "Sky Azure", "আকাশ অ্যাজুর", 0xFF0EA5E9L, 0xFFE2E8F0L, StickerMotion.FLY_ACROSS),
        VariantSpec("p16", "Crimson Gold", "লাল সোনালি", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("p17", "Cobalt Glow", "কোবাল্ট গ্লো", 0xFF3B82F6L, 0xFFFFFFFFL, StickerMotion.POP_SPRING),
        VariantSpec("p18", "Obsidian Rim", "অবসিডিয়ান রিম", 0xFF1E293BL, 0xFFF59E0BL, StickerMotion.FLOAT)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        curated +
            expandSeeds("p35_traf", trafficSeeds, variants) +
            expandSeeds("p35_clim", climateSeeds, variants) +
            expandSeeds("p35_cult", cultureSeeds, variants) +
            expandSeeds("p35_pass", passportSeeds, variants)
    }
}
