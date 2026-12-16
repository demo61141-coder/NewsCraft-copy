package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Infrastructure, Bridges, Railways, Internet, Office/Boss, Seasons, Tourism & Tech Pack (Part 72):
 * Directly covers: "সেতু", "রেল", "ইন্টারনেট", "অফিস বস", "মৌসুম", "পর্যটন কেন্দ্র", "প্রযুক্তি রিলেটেড".
 */
internal object StickerCatalogPart72 {
    private val infraTechLifeTourismSeeds: List<SeedSpec> = listOf(
        // Bridges & Railways ("সেতু ও রেল")
        SeedSpec("inf_padma_jamuna_bridge", "Padma & Mega Bridges", "পদ্মা সেতু ও মেগা সেতু প্রকল্প", AnimatedStickerKind.FLAT_BRIDGE_TRAIN, "BRDG", "BG_CITY_NIGHT", listOf("সেতু", "পদ্মা সেতু", "যমুনা সেতু", "বঙ্গবন্ধু সেতু", "মেঘনা সেতু", "সেতু উদ্বোধন", "সেতু ভাঙা", "বেইলি ব্রিজ", "ঝুলন্ত সেতু", "bridge", "padma bridge"), StickerCategory.CITY_ROAD),
        SeedSpec("inf_railway_station_track", "Railway Network & Stations", "রেলওয়ে, রেললাইন ও নতুন ট্রেন", AnimatedStickerKind.FLAT_BRIDGE_TRAIN, "RAIL", "BG_CITY_NIGHT", listOf("রেল", "রেলওয়ে", "রেললাইন", "রেলস্টেশন", "কমলাপুর স্টেশন", "রেলের টিকিট", "রেল সেতু", "রেল যোগাযোগ", "নতুন ট্রেন", "কক্সবাজার রেল", "railway", "train station"), StickerCategory.CITY_ROAD),
        SeedSpec("inf_metro_tunnel_airport", "Metro Rail, Tunnel & Airport", "মেট্রোরেল, টানেল ও থার্ড টার্মিনাল", AnimatedStickerKind.CITY_SKYLINE, "MTR", "BG_CITY_NIGHT", listOf("মেট্রোরেল", "কর্ণফুলী টানেল", "এলিভেটেড এক্সপ্রেসওয়ে", "থার্ড টার্মিনাল", "বিমানবন্দর", "বন্দর সম্প্রসারণ", "metro rail", "tunnel"), StickerCategory.CITY_ROAD),
        // Internet, Telecom & Technology ("ইন্টারনেট ও প্রযুক্তি রিলেটেড")
        SeedSpec("tech_internet_5g_cable", "Internet, 5G & Submarine Cable", "ইন্টারনেট, ৫জি ও সাবমেরিন ক্যাবল", AnimatedStickerKind.WIFI_5G, "NET", "BG_CYBER_BLUE", listOf("ইন্টারনেট", "ইন্টারনেট গতি", "ইন্টারনেট বন্ধ", "ব্রডব্যান্ড", "ওয়াইফাই", "৫জি নেটওয়ার্ক", "সাবমেরিন ক্যাবল", "স্টারলিংক", "স্যাটেলাইট ইন্টারনেট", "মোবাইল ডেটা", "বিটিআরসি", "internet", "5g", "starlink", "wifi"), StickerCategory.TECH_MONEY),
        SeedSpec("tech_ai_robot_quantum", "AI, Robotics & Quantum Tech", "কৃত্রিম বুদ্ধিমত্তা, এআই ও রোবট", AnimatedStickerKind.AI_ROBOT, "AI", "BG_ML_NEURAL", listOf("প্রযুক্তি", "নতুন প্রযুক্তি", "কৃত্রিম বুদ্ধিমত্তা", "এআই", "চ্যাটজিপিটি", "রোবট", "রোবোটিক্স", "কোয়ান্টাম কম্পিউটার", "সেমিকন্ডাক্টর চিপ", "অটোমেশন", "technology", "artificial intelligence", "robotics"), StickerCategory.TECH_MONEY),
        SeedSpec("tech_smartphone_app_dev", "Smartphones, Apps & Gadgets", "স্মার্টফোন, অ্যাপ ও গ্যাজেট রিভিউ", AnimatedStickerKind.TECH_CHIP, "APP", "BG_CYBER_BLUE", listOf("স্মার্টফোন", "আইফোন", "অ্যান্ড্রয়েড", "মোবাইল অ্যাপ", "ল্যাপটপ", "কম্পিউটার", "সফটওয়্যার", "কোডিং", "গ্যাজেট", "স্মার্টওয়াচ", "smartphone", "gadget", "software"), StickerCategory.TECH_MONEY),
        SeedSpec("tech_cyber_cloud_space", "Cybersecurity, Cloud & Satellites", "সাইবার নিরাপত্তা, সার্ভার ও স্যাটেলাইট", AnimatedStickerKind.SERVER_RACK_STREAM, "CYBR", "BG_TECH_CIRCUIT", listOf("সাইবার সিকিউরিটি", "ক্লাউড সার্ভার", "ডেটা সেন্টার", "বঙ্গবন্ধু স্যাটেলাইট", "স্পেসএক্স", "ব্লকচেইন", "ডিজিটাল পেমেন্ট", "cybersecurity", "satellite"), StickerCategory.TECH_MONEY),
        // Office, Boss, Workplace & Corporate Culture ("অফিস বস")
        SeedSpec("work_office_boss_meeting", "Office, Boss & Corporate Desk", "অফিস, বস, মিটিং ও কর্পোরেট জীবন", AnimatedStickerKind.BUSINESS_OFFICE, "BOSS", "BG_BUSINESS_TOWER", listOf("অফিস", "বস", "অফিস বস", "বসের চাপ", "কর্পোরেট অফিস", "অফিস মিটিং", "চাকরি", "বেতন বোনাস", "প্রমোশন", "ওভারটাইম", "রিমোট জব", "ওয়ার্ক ফ্রম হোম", "চাকরিচ্যুতি", "office", "boss", "workplace", "corporate"), StickerCategory.BUSINESS_CORP),
        SeedSpec("work_interview_freelance", "Job Interview & Freelancing", "চাকরির ইন্টারভিউ ও ফ্রিল্যান্সিং", AnimatedStickerKind.JOB_CAREER, "JOB", "BG_BUSINESS_TOWER", listOf("চাকরির ইন্টারভিউ", "সিভি", "ফ্রিল্যান্সিং", "অনলাইন ইনকাম", "বেকারত্ব", "উদ্যোক্তা", "স্টার্টআপ", "job interview", "freelance"), StickerCategory.BUSINESS_CORP),
        // Six Seasons, Weather & Monsoon ("মৌসুম / ঋতু")
        SeedSpec("seas_summer_heatwave", "Summer Season & Heatwave", "গ্রীষ্ম মৌসুম ও তীব্র তাপপ্রবাহ", AnimatedStickerKind.SUN_SHINE, "SUM", "BG_ENERGY_INDUSTRY", listOf("মৌসুম", "গ্রীষ্ম মৌসুম", "গ্রীষ্মকাল", "তীব্র গরম", "তাপপ্রবাহ", "হিট অ্যালার্ট", "আম মৌসুম", "লিচু মৌসুম", "summer season", "heatwave"), StickerCategory.WATER_SKY),
        SeedSpec("seas_monsoon_rain", "Monsoon & Rainy Season", "বর্ষা মৌসুম, বৃষ্টি ও ইলিশ", AnimatedStickerKind.STORM_RAIN, "RAIN", "BG_FLOOD_STORM", listOf("বর্ষা মৌসুম", "বর্ষাকাল", "টানা বৃষ্টি", "মৌসুমি বায়ু", "বৃষ্টিপাত", "জলাবদ্ধতা", "ইলিশ মৌসুম", "আমন মৌসুম", "monsoon", "rainy season"), StickerCategory.WATER_SKY),
        SeedSpec("seas_winter_fog_cold", "Winter Season, Fog & Cold Wave", "শীত মৌসুম, কুয়াশা ও শৈত্যপ্রবাহ", AnimatedStickerKind.SKY_CLOUDS, "WINT", "BG_HILLS_MIST", listOf("শীত মৌসুম", "শীতকাল", "শৈত্যপ্রবাহ", "তীব্র শীত", "ঘন কুয়াশা", "খেজুরের রস", "শীতের পিঠা", "winter season", "cold wave"), StickerCategory.WATER_SKY),
        SeedSpec("seas_autumn_spring", "Autumn & Spring Seasons", "শরৎ, হেমন্ত ও বসন্ত মৌসুম", AnimatedStickerKind.RAINBOW_SKY, "SPRG", "BG_HILLS_MIST", listOf("শরৎকাল", "কাশফুল", "হেমন্তকাল", "নবান্ন উৎসব", "বসন্তকাল", "পহেলা ফাল্গুন", "ষড়ঋতু", "বোরো মৌসুম", "spring autumn"), StickerCategory.WATER_SKY),
        // Tourism Spots & World Landmarks ("পর্যটন কেন্দ্র")
        SeedSpec("tour_bd_beach_hills", "Bangladesh Tourism Spots", "বাংলাদেশের পর্যটন কেন্দ্র ও ভ্রমণ", AnimatedStickerKind.FLAT_COMPASS_ROUTE, "TOUR", "BG_HILLS_MIST", listOf("পর্যটন কেন্দ্র", "পর্যটন", "পর্যটক", "কক্সবাজার সমুদ্রসৈকত", "সাজেক ভ্যালি", "সেন্টমার্টিন দ্বীপ", "সুন্দরবন ভ্রমণ", "কুয়াকাটা", "জাফলং", "রাঙামাটি", "নীলগিরি", "ট্যুরিজম", "tourism", "tourist spot", "beach resort"), StickerCategory.CITY_ROAD),
        SeedSpec("tour_world_wonders", "World Famous Tourist Landmarks", "বিশ্বের বিখ্যাত পর্যটন কেন্দ্র", AnimatedStickerKind.HOLO_GLOBE_WIRE, "WNDR", "BG_DOC_ARCHIVE_SEPIA", listOf("বিশ্বের পর্যটন", "তাজমহল", "আইফেল টাওয়ার", "বুর্জ খলিফা", "স্ট্যাচু অব লিবার্টি", "চীনের মহাপ্রাচীর", "কলোসিয়াম", "মাচু পিচু", "নাইয়াগ্রা জলপ্রপাত", "ভ্রমণ গাইড", "হোটেল রিসোর্ট", "world tourism", "landmarks"), StickerCategory.CITY_ROAD)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("inf72", infraTechLifeTourismSeeds, StickerCategory.TECH_MONEY)
    }
}
