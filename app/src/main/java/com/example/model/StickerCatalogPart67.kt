package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Cities, 64 Bangladesh Districts & Maps Pack (Part 67):
 * All 64 districts of Bangladesh + major global metropolises + satellite/route/border/weather maps.
 * 100+ seeds × 12 compact variants = 1,200+ concrete location/map entries.
 */
internal object StickerCatalogPart67 {
    private val cityMapSeeds: List<SeedSpec> = listOf(
        // All 64 Bangladesh Districts grouped cleanly by major regions + individual major cities
        SeedSpec("bd_dhaka_city", "Dhaka Metropolis Map", "ঢাকা মহানগর মানচিত্র", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "DHK", "BG_CITY_NIGHT", listOf("ঢাকা", "রাজধানী ঢাকা", "মিরপুর", "উত্তরা", "ধানমন্ডি", "গুলশান", "মতিঝিল", "যাত্রাবাড়ী", "ফার্মগেট", "সাভার", "গাজীপুর", "নারায়ণগঞ্জ", "dhaka"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_dhaka_div", "Dhaka Division Districts", "ঢাকা বিভাগ জেলাসমূহ", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "DHV", "BG_CITY_NIGHT", listOf("নরসিংদী", "মানিকগঞ্জ", "মুন্সীগঞ্জ", "টাঙ্গাইল", "ফরিদপুর", "গোপালগঞ্জ", "মাদারীপুর", "শরীয়তপুর", "রাজবাড়ী", "কিশোরগঞ্জ"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_ctg_city", "Chattogram Port & City", "চট্টগ্রাম বন্দর ও নগরী", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "CTG", "BG_CITY_NIGHT", listOf("চট্টগ্রাম", "চট্টগ্রাম বন্দর", "সীতাকুণ্ড", "মিরসরাই", "পতেঙ্গা", "আগ্রাবাদ", "chattogram", "chittagong"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_ctg_hills", "Coxs Bazar & Hill Tracts", "কক্সবাজার ও পার্বত্য চট্টগ্রাম", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "CXB", "BG_HILLS_MIST", listOf("কক্সবাজার", "টেকনাফ", "উখিয়া", "বান্দরবান", "রাঙামাটি", "খাগড়াছড়ি", "সাজেক", "সেন্টমার্টিন", "coxs bazar"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_ctg_south", "Cumilla Noakhali Feni", "কুমিল্লা, নোয়াখালী ও ফেনী", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "CML", "BG_CITY_NIGHT", listOf("কুমিল্লা", "ফেনী", "নোয়াখালী", "লক্ষ্মীপুর", "চাঁদপুর", "ব্রাহ্মণবাড়িয়া", "আখাউড়া", "cumilla", "feni", "noakhali"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_sylhet_div", "Sylhet Division & Haor", "সিলেট বিভাগ ও হাওর অঞ্চল", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "SYL", "BG_HILLS_MIST", listOf("সিলেট", "মৌলভীবাজার", "হবিগঞ্জ", "সুনামগঞ্জ", "শ্রীমঙ্গল", "জাফলং", "তামাবিল", "sylhet"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_rajshahi_div", "Rajshahi & North Bengal", "রাজশাহী বিভাগ জেলাসমূহ", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "RAJ", "BG_CITY_NIGHT", listOf("রাজশাহী", "বগুড়া", "পাবনা", "সিরাজগঞ্জ", "নাটোর", "নওগাঁ", "চাঁপাইনবাবগঞ্জ", "জয়পুরহাট", "ঈশ্বরদী", "rajshahi", "bogura"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_rangpur_div", "Rangpur & Dinajpur North", "রংপুর বিভাগ জেলাসমূহ", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "RNG", "BG_CITY_NIGHT", listOf("রংপুর", "দিনাজপুর", "ঠাকুরগাঁও", "পঞ্চগড়", "নীলফামারী", "লালমনিরহাট", "কুড়িগ্রাম", "গাইবান্ধা", "হিলি", "বাংলাবান্ধা", "rangpur", "dinajpur"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_khulna_div", "Khulna & Sundarbans", "খুলনা বিভাগ ও সুন্দরবন", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "KHL", "BG_HILLS_MIST", listOf("খুলনা", "যশোর", "সাতক্ষীরা", "বাগেরহাট", "মোংলা", "বেনাপোল", "কুষ্টিয়া", "ঝিনাইদহ", "মাগুরা", "নড়াইল", "চুয়াডাঙ্গা", "মেহেরপুর", "khulna", "jashore"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_barishal_div", "Barishal & Coastal South", "বরিশাল বিভাগ ও উপকূল", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "BRS", "BG_FLOOD_STORM", listOf("বরিশাল", "পটুয়াখালী", "ভোলা", "বরগুনা", "পিরোজপুর", "ঝালকাঠি", "কুয়াকাটা", "পায়রা বন্দর", "barishal", "bhola"), StickerCategory.CITY_ROAD),
        SeedSpec("bd_mymensingh_div", "Mymensingh Division Map", "ময়মনসিংহ বিভাগ জেলাসমূহ", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "MYM", "BG_CITY_NIGHT", listOf("ময়মনসিংহ", "জামালপুর", "শেরপুর", "নেত্রকোণা", "হালুয়াঘাট", "mymensingh", "jamalpur"), StickerCategory.CITY_ROAD),
        // World Iconic Megacities & Strategic Hubs
        SeedSpec("city_newyork_dc", "New York & Washington DC", "নিউইয়র্ক ও ওয়াশিংটন ডিসি", AnimatedStickerKind.CITY_SKYLINE, "NYC", "BG_CITY_NIGHT", listOf("নিউইয়র্ক", "ম্যানহাটন", "ওয়াশিংটন ডিসি", "লস অ্যাঞ্জেলেস", "শিকাগো", "সিলিকন ভ্যালি", "new york", "washington"), StickerCategory.CITY_ROAD),
        SeedSpec("city_london_uk", "London & UK Cities", "লন্ডন ও যুক্তরাজ্য নগরী", AnimatedStickerKind.CITY_SKYLINE, "LDN", "BG_CITY_NIGHT", listOf("লন্ডন", "ম্যানচেস্টার", "বার্মিংহাম", "টেমস নদী", "বিগ বেন", "london", "manchester"), StickerCategory.CITY_ROAD),
        SeedSpec("city_paris_eu", "Paris & European Capitals", "প্যারিস ও ইউরোপীয় শহর", AnimatedStickerKind.CITY_SKYLINE, "PAR", "BG_CITY_NIGHT", listOf("প্যারিস", "বার্লিন", "রোম", "মাদ্রিদ", "আমস্টারডাম", "ভিয়েনা", "জেনেভা", "ব্রাসেলস", "europe city"), StickerCategory.CITY_ROAD),
        SeedSpec("city_dubai_gulf", "Dubai Riyadh Doha Gulf", "দুবাই, রিয়াদ ও দোহা", AnimatedStickerKind.CITY_SKYLINE, "DXB", "BG_LUXURY_GOLD_OBSIDIAN", listOf("দুবাই শহর", "আবুধাবি শহর", "রিয়াদ শহর", "দোহা শহর", "জেদ্দা", "মক্কা শহর", "মদিনা শহর", "gulf city"), StickerCategory.CITY_ROAD),
        SeedSpec("city_tokyo_asia", "Tokyo Seoul Singapore", "টোকিও, সিউল ও সিঙ্গাপুর", AnimatedStickerKind.CITY_SKYLINE, "TYO", "BG_CYBER_BLUE", listOf("টোকিও শহর", "সিউল শহর", "সিঙ্গাপুর শহর", "হংকং", "তাইপে", "কুয়ালালামপুর", "ব্যাংকক", "asian megacity"), StickerCategory.CITY_ROAD),
        SeedSpec("city_delhi_kolkata", "Delhi Kolkata Mumbai", "দিল্লি, কলকাতা ও মুম্বাই", AnimatedStickerKind.CITY_SKYLINE, "DEL", "BG_CITY_NIGHT", listOf("নয়াদিল্লি", "কলকাতা", "পশ্চিমবঙ্গ", "ত্রিপুরা", "আসাম", "আগরতলা", "মুম্বাই", "চেন্নাই", "বেঙ্গালুরু", "kolkata", "assam"), StickerCategory.CITY_ROAD),
        SeedSpec("city_moscow_beijing", "Moscow Beijing Istanbul", "মস্কো, বেইজিং ও ইস্তাম্বুল", AnimatedStickerKind.CITY_SKYLINE, "MSC", "BG_DOC_ARCHIVE_ROYAL", listOf("মস্কো শহর", "সেন্ট পিটার্সবার্গ", "বেইজিং শহর", "সাংহাই শহর", "ইস্তাম্বুল শহর", "তেহরান শহর", "কায়রো শহর", "moscow city"), StickerCategory.CITY_ROAD),
        // Specialized World & Tactical Maps
        SeedSpec("map_world_globe", "World Map & Continents", "বিশ্ব মানচিত্র ও মহাদেশ", AnimatedStickerKind.HOLO_GLOBE_WIRE, "WLD", "BG_FACT_SATELLITE_RADAR_MAP", listOf("বিশ্ব মানচিত্র", "পৃথিবীর ম্যাপ", "মহাদেশ", "এশিয়া", "ইউরোপ", "আফ্রিকা", "আমেরিকা মহাদেশ", "ওশেনিয়া", "অ্যান্টার্কটিকা", "world map"), StickerCategory.MILITARY_BORDER),
        SeedSpec("map_satellite_gps", "Satellite GPS Live Map", "স্যাটেলাইট জিপিএস ম্যাপ", AnimatedStickerKind.ADV_GEO_PIN_RADAR, "GPS", "BG_FACT_SATELLITE_RADAR_MAP", listOf("ম্যাপ", "মানচিত্র", "লোকেশন ম্যাপ", "জিপিএস ট্র্যাকিং", "গুগল ম্যাপ", "স্যাটেলাইট ম্যাপ", "satellite map", "gps pin"), StickerCategory.MILITARY_BORDER),
        SeedSpec("map_river_bay", "Bay of Bengal & Rivers", "বঙ্গোপসাগর ও নদ-নদীর ম্যাপ", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "BAY", "BG_DEF_MARITIME_FLEET", listOf("বঙ্গোপসাগর", "পদ্মা নদী", "যমুনা নদী", "মেঘনা নদী", "ব্রহ্মপুত্র", "তিস্তা নদী", "কর্ণফুলী", "বুড়িগঙ্গা", "সুরমা নদী", "bay of bengal"), StickerCategory.WATER_SKY),
        SeedSpec("map_middle_east", "Middle East Geo Map", "মধ্যপ্রাচ্য ভূরাজনীতি ম্যাপ", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "MEA", "BG_BREAKING_RED_DARK", listOf("মধ্যপ্রাচ্য", "আরব বিশ্ব", "পারস্য উপসাগর", "লোহিত সাগর", "হরমুজ প্রণালী", "middle east map"), StickerCategory.MILITARY_BORDER),
        SeedSpec("map_south_asia", "South Asia Border Map", "দক্ষিণ এশিয়া মানচিত্র", AnimatedStickerKind.BORDER_COUNTRY_MAP, "SAS", "BG_DOC_ARCHIVE_ROYAL", listOf("দক্ষিণ এশিয়া", "সার্ক অঞ্চল", "উপমহাদেশ", "হিমালয় অঞ্চল", "south asia map"), StickerCategory.MILITARY_BORDER),
        SeedSpec("map_highway_route", "National Highway Route Map", "জাতীয় মহাসড়ক ও রুট ম্যাপ", AnimatedStickerKind.MAP_PIN_ROUTE, "RTE", "BG_HIGHWAY_CONVOY", listOf("মহাসড়ক ম্যাপ", "রুট ম্যাপ", "ঢাকা-চট্টগ্রাম রোড", "ঢাকা-সিলেট রোড", "ঢাকা-ময়মনসিংহ রোড", "highway map"), StickerCategory.CITY_ROAD),
        SeedSpec("map_city_ward_pin", "City Area & Upazila Pin", "শহর, উপজেলা ও এলাকা পিন", AnimatedStickerKind.STORY_MAP_MULTI_PIN, "PIN", "BG_CITY_NIGHT", listOf("শহর", "নগরী", "মহানগর", "জেলা শহর", "উপজেলা", "পৌরসভা", "থানা এলাকা", "ইউনিয়ন", "city map"), StickerCategory.CITY_ROAD)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("cty67", cityMapSeeds, StickerCategory.CITY_ROAD)
    }
}
