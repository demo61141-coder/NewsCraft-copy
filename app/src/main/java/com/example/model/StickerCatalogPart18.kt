package com.example.model

/**
 * Part 18 (406 Entries): Informative Explainer, Science, History, Biography, Health, Economy & Documentary Archive Pack.
 */
object StickerCatalogPart18 {
    private data class InfoTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            InfoTheme("বিশ্ব ইতিহাস আর্কাইভ", "World History Archive", listOf("history", "civilization", "ইতিহাস", "সভ্যতা", "প্রাচীন"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("জীবনী ও মহাপুরুষ", "Biography Spotlight", listOf("biography", "founder", "জীবনী", "অবদান", "ব্যক্তিত্ব"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("বিজ্ঞান ও আবিষ্কার", "Science Discovery Fact", listOf("science", "discovery", "laboratory", "বিজ্ঞান", "আবিষ্কার", "গবেষণাগার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_INFO_CLEAN_SLATE"),
            InfoTheme("কোয়ান্টাম কম্পিউটিং", "Quantum Computing Lab", listOf("quantum", "qubit", "কোয়ান্টাম", "সুপারকম্পিউটিং"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            InfoTheme("মহাশূন্য ও ব্ল্যাকহোল", "Cosmos & Black Hole", listOf("black hole", "galaxy", "নক্ষত্র", "ছায়াপথ", "ব্ল্যাকহোল"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            InfoTheme("রকেট ও মঙ্গল অভিযান", "Mars Rover Mission", listOf("mars", "rover", "মঙ্গল গ্রহ", "মহাকাশযান"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_SPACE, "BG_SPACE_ORBIT"),
            InfoTheme("মানব মস্তিষ্ক ও মনোবিজ্ঞান", "Psychology & Mind", listOf("psychology", "human brain", "মনোবিজ্ঞান", "মানসিক স্বাস্থ্য"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_COSMOS_NEBULA"),
            InfoTheme("চিকিৎসা বিজ্ঞান অগ্রগতি", "Medical Breakthrough", listOf("biotech", "dna", "ডিএনএ", "চিকিৎসা গবেষণা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MEDICINE_PILL, "BG_MEDICAL_CLEAN"),
            InfoTheme("পুষ্টি ও সুস্থ জীবন", "Nutrition & Fitness", listOf("nutrition", "diet", "পুষ্টি", "সুষম খাদ্য"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DOCTOR_NURSE, "BG_MEDICAL_CLEAN"),
            InfoTheme("হৃদপিণ্ড ও জরুরি সেবা", "Emergency Life Support", listOf("lifesaver", "first aid", "প্রাথমিক চিকিৎসা", "জীবনরক্ষা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HOSPITAL, "BG_HOSPITAL_PULSE"),
            InfoTheme("আর্থিক স্বাধীনতা ও সঞ্চয়", "Personal Finance Guide", listOf("savings", "compound interest", "সঞ্চয়", "বিনিয়োগ কৌশল"), StickerCategory.TECH_MONEY, AnimatedStickerKind.MONEY_COIN, "BG_BUSINESS_TOWER"),
            InfoTheme("মুদ্রাস্ফীতি বিশ্লেষণ", "Inflation Analysis", listOf("cpi", "purchasing power", "মুদ্রাস্ফীতি", "ক্রয়ক্ষমতা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.INFLATION_TAG, "BG_STOCK_MATRIX"),
            InfoTheme("বৈশ্বিক অর্থনৈতিক মন্দা", "Global Recession Watch", listOf("recession", "downturn", "অর্থনৈতিক মন্দা", "মন্দা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PRICE_DROP_CHART, "BG_BREAKING_RED"),
            InfoTheme("স্টার্টআপ ও ব্যবসা মডেল", "Startup Business Model", listOf("business model", "saas", "বিজনেস মডেল", "স্টার্টআপ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "BG_INFO_CLEAN_SLATE"),
            InfoTheme("রপ্তানি ও বৈদেশিক মুদ্রা", "Foreign Reserve & Trade", listOf("forex", "reserve", "বৈদেশিক মুদ্রা", "রিজার্ভ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GLOBE_TRADE, "BG_BUSINESS_TOWER"),
            InfoTheme("ই-কমার্স সাপ্লাই চেইন", "Supply Chain Logistics", listOf("supply chain", "warehouse", "সাপ্লাই চেইন", "গুদাম"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "BG_HIGHWAY_CONVOY"),
            InfoTheme("জলবায়ু পরিবর্তন প্রভাব", "Climate Change Impact", listOf("climate change", "global warming", "জলবায়ু পরিবর্তন", "বৈশ্বিক উষ্ণায়ন"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.SUN_SHINE, "BG_FLOOD_STORM"),
            InfoTheme("সবুজ অরণ্য ও বাস্তুতন্ত্র", "Forest Ecosystem Facts", listOf("ecosystem", "oxygen", "বাস্তুতন্ত্র", "বনাঞ্চল"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.GREEN_TREE, "BG_HILLS_MIST"),
            InfoTheme("সমুদ্র স্রোত ও জলবায়ু", "Ocean Current Study", listOf("ocean current", "glacier", "হিমবাহ", "সমুদ্রপৃষ্ঠ"), StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "BG_WATER_OCEAN"),
            InfoTheme("মেগা ড্যাম ও জলবিদ্যুৎ", "Hydroelectric Megadam", listOf("hydroelectric", "turbine", "জলবিদ্যুৎ", "টারবাইন"), StickerCategory.WATER_SKY, AnimatedStickerKind.DAM_WATERFALL, "BG_RIVER_PADMA"),
            InfoTheme("স্মার্ট কৃষি ও ড্রোন", "AgriTech Innovation", listOf("agritech", "yield", "আধুনিক কৃষি", "ফলন বৃদ্ধি"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_CROP, "BG_VILLAGE_DAWN"),
            InfoTheme("বিশ্ববিদ্যালয় ও গবেষণা", "Academic Research Paper", listOf("university", "thesis", "গবেষণাপত্র", "উচ্চশিক্ষা"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.EDUCATION_BOOK, "BG_INFO_CLEAN_SLATE"),
            InfoTheme("শিক্ষাবৃত্তি ও ক্যারিয়ার", "Scholarship & Career", listOf("scholarship", "ielts", "শিক্ষাবৃত্তি", "উচ্চশিক্ষা সুযোগ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.JOB_CAREER, "BG_COSMOS_NEBULA"),
            InfoTheme("স্থাপত্য ও মেগা প্রজেক্ট", "Mega Infrastructure", listOf("megaproject", "tunnel", "টানেল", "মেগা প্রকল্প"), StickerCategory.CITY_ROAD, AnimatedStickerKind.BRIDGE_ARCH, "BG_CONSTRUCTION"),
            InfoTheme("নবায়নযোগ্য সৌর শক্তি", "Clean Solar Grid", listOf("photovoltaic", "clean grid", "নবায়নযোগ্য জ্বালানি", "সোলার প্যানেল"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.SOLAR_ENERGY, "BG_POWER_GRID"),
            InfoTheme("বৈদ্যুতিক গাড়ি ও ব্যাটারি", "EV & Battery Tech", listOf("electric vehicle", "ev", "ইলেকট্রিক গাড়ি", "ব্যাটারি প্রযুক্তি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "BG_TECH_CIRCUIT"),
            InfoTheme("আন্তর্জাতিক চুক্তি ও সনদ", "International Treaty", listOf("treaty", "united nations", "জাতিসংঘ", "আন্তর্জাতিক চুক্তি"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HANDSHAKE, "BG_GLASS_NAVY_RAYS"),
            InfoTheme("সাংবিধানিক আইন ও ধারা", "Constitutional Law Article", listOf("constitution", "article", "সংবিধান", "আইনি ধারা"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            InfoTheme("ঐতিহাসিক সংবাদপত্র আর্কাইভ", "Historic Newspaper Reel", listOf("historic press", "archive news", "ঐতিহাসিক সংবাদ", "পুরনো পত্রিকা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("রহস্যময় প্রাচীন নিদর্শন", "Ancient Mystery Artifact", listOf("archaeology", "pyramid", "প্রত্নতত্ত্ব", "প্রাচীন নিদর্শন"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("গোপন অপারেশন ডকুমেন্টারি", "Declassified Ops File", listOf("declassified", "secret mission", "গোপন অভিযান", "ডকুমেন্টারি ফাইল"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_NEWS_CLIPPING_DARK"),
            InfoTheme("যুদ্ধবিরতি ও শান্তি আলোচনা", "Ceasefire & Diplomacy", listOf("ceasefire", "mediation", "যুদ্ধবিরতি", "শান্তি চুক্তি"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_COSMOS_NEBULA"),
            InfoTheme("ভূরাজনৈতিক মানচিত্র", "Geopolitical Corridor", listOf("geopolitics", "strait", "প্রণালী", "করিডোর"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "BG_MAP_TACTICAL"),
            InfoTheme("বিমান চলাচল রুট", "Global Aviation Network", listOf("aviation", "air route", "বিমান রুট", "এভিয়েশন"), StickerCategory.AIR_SKY, AnimatedStickerKind.AIRPLANE, "BG_SKY_DAYLIGHT"),
            InfoTheme("বন্দর ও সামুদ্রিক বাণিজ্য", "Maritime Port Trade", listOf("seaport", "maritime", "সমুদ্রবন্দর", "বাণিজ্য জাহাজ"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_LAUNCH, "BG_WATER_OCEAN"),
            InfoTheme("রেলওয়ে ও যোগাযোগ বিপ্লব", "High-Speed Rail Era", listOf("bullet train", "railway", "বুলেট ট্রেন", "রেল যোগাযোগ"), StickerCategory.CITY_ROAD, AnimatedStickerKind.METRO_TRAIN, "BG_HIGHWAY_NIGHT"),
            InfoTheme("সফটওয়্যার ও অ্যালগরিদম", "Algorithm Explainer", listOf("algorithm", "code logic", "অ্যালগরিদম", "সফটওয়্যার তত্ত্ব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LAPTOP_CODE, "BG_TECH_CIRCUIT"),
            InfoTheme("কৃত্রিম বুদ্ধিমত্তা ভবিষ্যৎ", "Future of AI Models", listOf("generative ai", "future tech", "জেনারেটিভ এআই", "ভবিষ্যৎ প্রযুক্তি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "BG_AI_MATRIX"),
            InfoTheme("ডেটা সেন্টার ক্লাউড শক্তি", "Hyperscale Data Center", listOf("hyperscale", "cloud compute", "হাইপারস্কেল", "ক্লাউড কম্পিউটিং"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_DATA_MATRIX_DARK"),
            InfoTheme("সাইবার সিকিউরিটি ফায়ারওয়াল", "Cyber Security Defense", listOf("firewall", "encryption", "এনক্রিপশন", "সাইবার নিরাপত্তা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_HACK, "BG_TECH_CIRCUIT"),
            InfoTheme("বিশ্ব জনসংখ্যা পরিসংখ্যান", "Global Population Stat", listOf("demographics", "population", "জনসংখ্যা", "ডেমোগ্রাফিক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PIE_STATS_CHART, "BG_INFO_CLEAN_SLATE"),
            InfoTheme("শিল্প বিপ্লব ৪.০", "Industry 4.0 Automation", listOf("industry 4.0", "robotics plant", "চতুর্থ শিল্পবিপ্লব", "স্মার্ট কারখানা"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.FACTORY_INDUSTRY, "BG_CONSTRUCTION"),
            InfoTheme("উপকূলীয় বাঁধ ও ঘূর্ণিঝড়", "Coastal Cyclone Shield", listOf("cyclone shelter", "coastal", "উপকূলীয় সুরক্ষা", "ঘূর্ণিঝড় আশ্রয়"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.STORM_RAIN, "BG_CYCLONE_EYE"),
            InfoTheme("বন্যপ্রাণী সংরক্ষণ তথ্য", "Wildlife Conservation", listOf("endangered", "wildlife", "বিলুপ্তপ্রায়", "বন্যপ্রাণী রক্ষা"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL, "BG_HILLS_MIST"),
            InfoTheme("সামুদ্রিক মৎস্য সম্পদ", "Marine Ecosystem Fact", listOf("marine life", "coral", "সামুদ্রিক প্রাণী", "প্রবাল"), StickerCategory.ANIMALS, AnimatedStickerKind.SWIMMING_FISH, "BG_WATER_OCEAN"),
            InfoTheme("পাখির পরিযায়ী যাত্রা", "Bird Migration Map", listOf("bird migration", "flock", "পরিযায়ী পাখি", "পাখির যাত্রা"), StickerCategory.ANIMALS, AnimatedStickerKind.FLYING_BIRDS, "BG_SKY_DAYLIGHT"),
            InfoTheme("বিশ্বসংস্কৃতি ও ঐতিহ্য", "Heritage & Culture", listOf("heritage", "museum", "ঐতিহ্য", "জাদুঘর"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.MOSQUE_ISLAMIC, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("বিখ্যাত বিজ্ঞানীর উক্তি", "Famous Scientist Quote", listOf("einstein", "scholar quote", "বিজ্ঞানীর উক্তি", "মহান বাণী"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_INFO_CLEAN_SLATE"),
            InfoTheme("সংঘাতের মানবিক দিক", "Humanitarian Impact", listOf("humanitarian", "refugee", "মানবিক বিপর্যয়", "ত্রাণ কার্যক্রম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HEART_DONATE, "BG_MEMORIAL_GOLD"),
            InfoTheme("জাতীয় স্মৃতি ও শ্রদ্ধা", "Historical Tribute", listOf("liberation", "martyrs", "মুক্তিযুদ্ধ", "ঐতিহাসিক স্মৃতি"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("অপরাধ অনুসন্ধান কেস স্টাডি", "Crime Case Documentary", listOf("true crime", "detective", "ক্রাইম স্টোরি", "রহস্য উদঘাটন"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.CCTV_CAMERA, "BG_NEWS_CLIPPING_DARK"),
            InfoTheme("সংবাদ পরিবেশনা বিশ্লেষণ", "Documentary Narrator", listOf("narrator", "doc host", "ধারাভাষ্যকার", "তথ্যচিত্র উপস্থাপনা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_STUDIO_DESK"),
            InfoTheme("শহুরে জীবন ও নগরায়ণ", "Urbanization Trends", listOf("urbanization", "megacity", "নগরায়ণ", "মেগাসিটি"), StickerCategory.CITY_ROAD, AnimatedStickerKind.CITY_SKYLINE, "BG_CITY_SUNSET"),
            InfoTheme("রাতের আকাশ ও গ্যালাক্সি", "Deep Space Milky Way", listOf("milky way", "constellation", "মিল্কিওয়ে", "জ্যোতির্বিজ্ঞান"), StickerCategory.WATER_SKY, AnimatedStickerKind.MOON_STARS, "BG_SPACE_ORBIT"),
            InfoTheme("সময়রেখা ও সাল গণনা", "Timeline Chronology", listOf("chronology", "era", "কালক্রম", "যুগ বিভাগ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_DOC_ARCHIVE_SEPIA"),
            InfoTheme("কঠিন পরিশ্রমের সাফল্য", "Inspiring Achievement", listOf("achievement", "breakthrough", "অর্জন", "সাফল্যের গল্প"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_CELEBRATION_PARTY"),
            InfoTheme("তথ্য ও উপাত্ত বিশ্লেষণ", "Verified Data Breakdown", listOf("dataset", "breakdown", "তথ্য বিশ্লেষণ", "বিস্তারিত উপাত্ত"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_INFO_CLEAN_SLATE"),
            InfoTheme("দুঃখজনক ঐতিহাসিক মোড়", "Turning Point Tragedy", listOf("turning point", "tragedy", "ইতিহাসের মোড়", "বেদনার অধ্যায়"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_DOC_ARCHIVE_SEPIA")
        ) // 58 themes

        val styles = listOf(
            "Doc" to "ডক",
            "Fact" to "ফ্যাক্ট",
            "Reel" to "রিল",
            "Data" to "ডেটা",
            "Deep" to "ডিপ",
            "Note" to "নোট",
            "HD" to "এইচডি"
        ) // 58 * 7 = 406 items

        val palettes = listOf(
            0xFFF59E0BL to 0xFF38BDF8L,
            0xFF0EA5E9L to 0xFF10B981L,
            0xFF6366F1L to 0xFFFACC15L,
            0xFF14B8A6L to 0xFFFFFFFFL,
            0xFFD97706L to 0xFFFDE68AL,
            0xFF2563EBL to 0xFF06B6D4L,
            0xFF10B981L to 0xFFEC4899L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "info18_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "D$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = th.bg,
                            keywords = th.keywords
                        )
                    )
                }
            }
        }
    }
}
