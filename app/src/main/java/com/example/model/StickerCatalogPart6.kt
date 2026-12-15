package com.example.model

/**
 * Part 6 (210 Entries): Water, Rivers, Flood, Ocean, Sky, Clouds, Weather, Night & Space.
 */
object StickerCatalogPart6 {
    val entries: List<StickerCatalogEntry> by lazy {
        val raw = listOf(
            sEntry("wsky_pure_water", "Clean Drinking Water", "বিশুদ্ধ পানি", StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "H2O", 0xFF0EA5E9, 0xFFBAE6FD, sceneBgTheme = "BG_WATER_OCEAN", keywords = listOf("water", "drinking water", "পানি", "জল", "বিশুদ্ধ পানি", "পানীয়")),
            sEntry("wsky_flood_alert", "Flash Flood Alert", "বন্যা সতর্কতা", StickerCategory.WATER_SKY, AnimatedStickerKind.FLOOD_SUBMERGE, "FLOOD", 0xFF0284C7, 0xFFEF4444, sceneBgTheme = "BG_FLOOD_STORM", keywords = listOf("flood", "flash flood", "বন্যা", "প্লাবন", "পানিবন্দি", "পানি")),
            sEntry("wsky_waterlog", "Urban Waterlogging", "জলাবদ্ধতা", StickerCategory.WATER_SKY, AnimatedStickerKind.FLOOD_SUBMERGE, "LOG", 0xFF0369A1, 0xFFFACC15, sceneBgTheme = "BG_FLOOD_STORM", keywords = listOf("waterlogging", "drainage", "জলাবদ্ধতা", "পানি জমা", "বৃষ্টির পানি")),
            sEntry("wsky_dam_gate", "Dam Sluice Gate", "বাঁধ ও স্লুইসগেট", StickerCategory.WATER_SKY, AnimatedStickerKind.DAM_WATERFALL, "DAM", 0xFF06B6D4, 0xFF38BDF8, sceneBgTheme = "BG_WATER_OCEAN", keywords = listOf("dam", "sluice", "waterfall", "বাঁধ", "জলপ্রপাত", "খাল", "নদী")),
            sEntry("wsky_wasa", "Water Supply Tanker", "ওয়াসা ও পানির লাইন", StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "WASA", 0xFF0EA5E9, 0xFFFACC15, sceneBgTheme = "BG_WATER_OCEAN", keywords = listOf("wasa", "tap water", "পানির সংকট", "ওয়াসা", "পাইপলাইন", "ট্যাংকার")),
            sEntry("wsky_blue_sky", "Clear Blue Sky", "নীল আকাশ ও মেঘ", StickerCategory.WATER_SKY, AnimatedStickerKind.SKY_CLOUDS, "SKY", 0xFF38BDF8, 0xFFFACC15, sceneBgTheme = "BG_SKY_DAYLIGHT", keywords = listOf("sky", "blue sky", "clouds", "আকাশ", "নীল আকাশ", "মেঘ", "বাতাস")),
            sEntry("wsky_night_moon", "Night Sky & Stars", "রাতের আকাশ ও চাঁদ", StickerCategory.WATER_SKY, AnimatedStickerKind.MOON_STARS, "NIGHT", 0xFF1E3A8A, 0xFFFACC15, sceneBgTheme = "BG_SKY_AURORA", keywords = listOf("night sky", "stars", "moon", "রাতের আকাশ", "চাঁদ", "তারা", "নক্ষত্র")),
            sEntry("wsky_rainbow", "Rainbow Horizon", "রংধনু আকাশ", StickerCategory.WATER_SKY, AnimatedStickerKind.RAINBOW_SKY, "ARC", 0xFFEC4899, 0xFF38BDF8, sceneBgTheme = "BG_SKY_DAYLIGHT", keywords = listOf("rainbow", "sky", "রংধনু", "আকাশ", "রোদ")),
            sEntry("wsky_rocket", "Space Orbit Rocket", "মহাকাশ অভিযান", StickerCategory.WATER_SKY, AnimatedStickerKind.ROCKET_SPACE, "SPACE", 0xFF2563EB, 0xFFE11D48, sceneBgTheme = "BG_SKY_AURORA", keywords = listOf("space", "sky", "rocket", "মহাকাশ", "আকাশ", "রকেট")),
            sEntry("wsky_monsoon", "Heavy Monsoon Rain", "মুষলধারে বৃষ্টি", StickerCategory.WATER_SKY, AnimatedStickerKind.STORM_RAIN, "RAIN", 0xFF0284C7, 0xFFCBD5E1, sceneBgTheme = "BG_FLOOD_STORM", keywords = listOf("rain", "monsoon", "বৃষ্টি", "বর্ষা", "আবহাওয়া", "মেঘ"))
        )

        val themes = listOf(
            Triple("নদীর পানি বৃদ্ধি", "River Water Rise", listOf("water", "river", "পানি", "নদী", "বিপৎসীমা")),
            Triple("সাগরের উত্তাল ঢেউ", "Ocean Rough Waves", listOf("ocean", "sea", "wave", "সাগর", "সমুদ্র", "ঢেউ")),
            Triple("নদীভাঙন আতঙ্ক", "River Erosion", listOf("erosion", "bank", "নদীভাঙন", "ভাঙন", "পানি")),
            Triple("পানীয় জলের সংকট", "Water Crisis", listOf("water crisis", "পানির সংকট", "খরা", "টিউবওয়েল")),
            Triple("লঞ্চ ও নৌযান", "River Vessel", listOf("launch", "ferry", "লঞ্চ", "নৌযান", "নদী")),
            Triple("জেলে ও ট্রলার", "Fishing Trawler", listOf("fisherman", "trawler", "জেলে", "মাছ", "নদী")),
            Triple("বন্যার্তদের ত্রাণ", "Flood Relief", listOf("flood relief", "বন্যার্ত", "ত্রাণ", "পানি")),
            Triple("জোয়ার-ভাটার চাপ", "High Tide Surge", listOf("tide", "surge", "জোয়ার", "জলোচ্ছ্বাস", "পানি")),
            Triple("হাওর ও বিল", "Haor Wetland", listOf("haor", "wetland", "হাওর", "বিল", "জলাশয়")),
            Triple("সেচ ও খাল খনন", "Canal Irrigation", listOf("canal", "irrigation", "খাল", "সেচ", "পানি")),
            Triple("বৃষ্টি ও বজ্রপাত", "Thunderstorm", listOf("thunder", "lightning", "বজ্রপাত", "বৃষ্টি", "আকাশ")),
            Triple("কালবৈশাখী ঝড়", "Nor'wester Storm", listOf("kalboishakhi", "storm", "কালবৈশাখী", "ঝড়", "বাতাস")),
            Triple("ঘূর্ণিঝড় সংকেত", "Cyclone Signal", listOf("cyclone", "signal", "ঘূর্ণিঝড়", "সংকেত", "সাগর")),
            Triple("কুয়াশা ও শীত", "Winter Mist Sky", listOf("fog", "mist", "winter", "কুয়াশা", "শীত", "আকাশ")),
            Triple("তীব্র তাপপ্রবাহ", "Heatwave Sky", listOf("heatwave", "sun", "তাপপ্রবাহ", "রোদ", "সূর্য")),
            Triple("মেঘাচ্ছন্ন আকাশ", "Cloudy Forecast", listOf("cloudy", "sky", "মেঘলা", "আকাশ", "আবহাওয়া")),
            Triple("সূর্যোদয় সকাল", "Morning Sunrise", listOf("sunrise", "dawn", "সূর্যোদয়", "ভোর", "আকাশ")),
            Triple("সূর্যাস্ত সন্ধ্যা", "Evening Sunset", listOf("sunset", "dusk", "সূর্যাস্ত", "সন্ধ্যা", "আকাশ")),
            Triple("চাঁদ ও জোছনা", "Moonlit Sky", listOf("moon", "sky", "চাঁদ", "আকাশ", "রাত")),
            Triple("তারাভরা আকাশ", "Starry Cosmos", listOf("stars", "galaxy", "তারা", "নক্ষত্র", "আকাশ")),
            Triple("শিলাবৃষ্টি তাণ্ডব", "Hailstorm Weather", listOf("hail", "storm", "শিলাবৃষ্টি", "বৃষ্টি")),
            Triple("পাহাড়ি ঢল", "Hill Flash Flood", listOf("hill flood", "পাহাড়ি ঢল", "বন্যা", "পানি")),
            Triple("পানি দূষণ রোধ", "Water Pollution", listOf("pollution", "পানি দূষণ", "নদী রক্ষা")),
            Triple("বায়ু দূষণ সূচক", "Air Quality Sky", listOf("aqi", "air quality", "বায়ু দূষণ", "ধোঁয়া")),
            Triple("পানির ট্যাংক সরবরাহ", "Water Tanker", listOf("tanker", "পানির গাড়ি", "জল")),
            Triple("বৃষ্টির পানি সংরক্ষণ", "Rain Harvest", listOf("rainwater", "বৃষ্টির পানি", "সংরক্ষণ")),
            Triple("উপকূলীয় বাঁধ", "Coastal Embankment", listOf("coastal", "উপকূল", "বেড়িবাঁধ", "সাগর")),
            Triple("জলবায়ু পরিবর্তন", "Climate Change", listOf("climate", "জলবায়ু", "পৃথিবী", "আবহাওয়া")),
            Triple("রংধনু ও স্বচ্ছতা", "Clear Rainbow", listOf("rainbow", "clear", "রংধনু", "আকাশ")),
            Triple("অরোরা ও নক্ষত্র", "Aurora Night", listOf("aurora", "cosmos", "মহাকাশ", "আকাশ")),
            Triple("জলবিদ্যুৎ কেন্দ্র", "Hydro Power", listOf("hydro", "জলবিদ্যুৎ", "পানি", "কাপ্তাই")),
            Triple("ঝরনা ও প্রকৃতি", "Mountain Waterfall", listOf("waterfall", "ঝরনা", "পাহাড়", "পানি")),
            Triple("নৌ-বন্দর কার্যক্রম", "River Port", listOf("river port", "নৌবন্দর", "ঘাট", "লঞ্চ")),
            Triple("ডুবুরি উদ্ধার দল", "Diver Rescue", listOf("diver", "ডুবুরি", "নদী", "উদ্ধার")),
            Triple("বন্যার পূর্বাভাস", "Flood Forecast", listOf("forecast", "পূর্বাভাস", "পানি উন্নয়ন")),
            Triple("খরা ও ফসল ক্ষতি", "Drought Alert", listOf("drought", "খরা", "পানি সংকট")),
            Triple("আকাশপথ ও বিমান", "Airspace Sky", listOf("airspace", "sky", "আকাশপথ", "বিমান")),
            Triple("ড্রোন আবহাওয়া", "Weather Drone", listOf("weather drone", "আবহাওয়া", "আকাশ")),
            Triple("গভীর নলকূপ", "Tube Well Water", listOf("tubewell", "নলকূপ", "পানি", "আর্সেনিক")),
            Triple("আকাশগঙ্গা মহাকাশ", "Deep Space Sky", listOf("universe", "space", "আকাশগঙ্গা", "মহাকাশ"))
        )
        val kinds = listOf(
            AnimatedStickerKind.WATER_DROP,
            AnimatedStickerKind.FLOOD_SUBMERGE,
            AnimatedStickerKind.DAM_WATERFALL,
            AnimatedStickerKind.RIVER_WAVES,
            AnimatedStickerKind.SKY_CLOUDS,
            AnimatedStickerKind.MOON_STARS,
            AnimatedStickerKind.RAINBOW_SKY,
            AnimatedStickerKind.STORM_RAIN,
            AnimatedStickerKind.SUN_SHINE,
            AnimatedStickerKind.ROCKET_SPACE
        )
        val palettes = listOf(
            0xFF0EA5E9L to 0xFFBAE6FDL,
            0xFF0284C7L to 0xFF38BDF8L,
            0xFF2563EBL to 0xFFFACC15L,
            0xFF06B6D4L to 0xFF10B981L,
            0xFF1E3A8AL to 0xFF38BDF8L
        )
        val tags = listOf("Live" to "লাইভ", "Alert" to "সংবাদ", "Report" to "রিপোর্ট", "Zone" to "অঞ্চল", "Watch" to "পর্যবেক্ষণ")

        val extra = buildList {
            themes.forEachIndexed { i, (bn, en, kws) ->
                tags.forEachIndexed { tIdx, (tEn, tBn) ->
                    val num = i * 5 + tIdx + 1
                    val pal = palettes[(i + tIdx) % palettes.size]
                    val kind = kinds[(i + tIdx) % kinds.size]
                    val isSky = kind == AnimatedStickerKind.SKY_CLOUDS ||
                        kind == AnimatedStickerKind.MOON_STARS ||
                        kind == AnimatedStickerKind.RAINBOW_SKY ||
                        kind == AnimatedStickerKind.SUN_SHINE ||
                        kind == AnimatedStickerKind.ROCKET_SPACE
                    add(
                        sEntry(
                            id = "wsky_x_$num",
                            title = "$en $tEn",
                            bnTitle = "$bn $tBn",
                            category = StickerCategory.WATER_SKY,
                            baseKind = kind,
                            emblem = if (isSky) "SKY-$num" else "H2O-$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = when {
                                isSky && tIdx % 2 == 0 -> "BG_SKY_DAYLIGHT"
                                isSky -> "BG_SKY_AURORA"
                                tIdx % 2 == 0 -> "BG_WATER_OCEAN"
                                else -> "BG_FLOOD_STORM"
                            },
                            keywords = kws + listOf(if (isSky) "sky" else "water", if (isSky) "আকাশ" else "পানি")
                        )
                    )
                }
            }
        }
        raw + extra // 10 + 200 = 210 entries
    }
}
