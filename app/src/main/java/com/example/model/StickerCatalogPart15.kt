package com.example.model

/**
 * Part 15 (420 Entries): Informative Economy, Civic Infrastructure, AI/Tech, Nature & Explainer Infographics Pack.
 * Broadens keyword coverage for random documentary/news scripts without overlapping core triggers.
 */
object StickerCatalogPart15 {
    private data class CivicTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            CivicTheme("মাস্টারপ্ল্যান নগর উন্নয়ন", "Urban Masterplan", listOf("masterplan", "urban", "নগর উন্নয়ন", "মাস্টারপ্ল্যান"), StickerCategory.CITY_ROAD, AnimatedStickerKind.CITY_SKYLINE, "BG_CITY_SUNSET"),
            CivicTheme("মেট্রোরেল ও এলিভেটেড", "Elevated Metro Transit", listOf("elevated", "express", "এলিভেটেড", "দ্রুতগতির ট্রেন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.METRO_TRAIN, "BG_HIGHWAY_NIGHT"),
            CivicTheme("ই-পাসপোর্ট ও ইমিগ্রেশন", "E-Passport & Immigration", listOf("e-passport", "immigration", "ই-পাসপোর্ট", "ইমিগ্রেশন"), StickerCategory.GOV_CARD, AnimatedStickerKind.ID_CARD_PASSPORT, "BG_GLASS_NAVY_RAYS"),
            CivicTheme("স্মার্ট ভূমি নিবন্ধন", "Digital Land Registry", listOf("land registry", "deed", "ভূমি সেবা", "দলিল"), StickerCategory.GOV_CARD, AnimatedStickerKind.DOCUMENT_GAZETTE, "BG_PARLIAMENT_GOLD"),
            CivicTheme("কেন্দ্রীয় ব্যাংক নীতি", "Central Bank Policy", listOf("central bank", "monetary", "বাংলাদেশ ব্যাংক", "মুদ্রানীতি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.MONEY_COIN, "BG_BUSINESS_TOWER"),
            CivicTheme("শেয়ার বাজার সূচক", "Stock Index Ticker", listOf("dse", "index", "পুঁজিবাজার", "সূচক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CHART_UP, "BG_STOCK_MATRIX"),
            CivicTheme("বিনিয়োগ ও অর্থনৈতিক অঞ্চল", "Economic Zone Investment", listOf("epz", "investment", "অর্থনৈতিক অঞ্চল", "বিনিয়োগকারী"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "BG_BUSINESS_TOWER"),
            CivicTheme("সোলার মিনি-গ্রিড", "Rural Solar Mini-Grid", listOf("mini-grid", "clean power", "সোলার গ্রিড", "সবুজ শক্তি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.SOLAR_ENERGY, "BG_POWER_GRID"),
            CivicTheme("ব্যাটারি স্টোরেজ প্রযুক্তি", "Grid Battery Storage", listOf("lithium", "power bank", "ব্যাটারি সংরক্ষণ", "পাওয়ার প্ল্যান্ট"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "BG_DATA_MATRIX_DARK"),
            CivicTheme("গভীর সমুদ্র গবেষণা", "Deep Sea Exploration", listOf("oceanography", "blue economy", "ব্লু ইকোনমি", "সমুদ্র অর্থনীতি"), StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "BG_WATER_OCEAN"),
            CivicTheme("মিঠা পানির মৎস্য চাষ", "Inland Aquaculture", listOf("aquaculture", "hatchery", "মৎস্য চাষ", "হ্যাচারি"), StickerCategory.ANIMALS, AnimatedStickerKind.SWIMMING_FISH, "BG_RIVER_PADMA"),
            CivicTheme("সুন্দরবন জীববৈচিত্র্য", "Mangrove Biodiversity", listOf("mangrove", "biodiversity", "ম্যানগ্রোভ", "জীববৈচিত্র্য"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL, "BG_HILLS_MIST"),
            CivicTheme("অতিথি পাখি ও প্রকৃতি", "Migratory Bird Sanctuary", listOf("migratory", "sanctuary", "অতিথি পাখি", "অভয়ারণ্য"), StickerCategory.ANIMALS, AnimatedStickerKind.FLYING_BIRDS, "BG_SKY_DAYLIGHT"),
            CivicTheme("রংধনু দিগন্ত আবহাওয়া", "Clear Horizon Forecast", listOf("clear sky", "rainbow", "ঝলমলে আকাশ", "আবহাওয়ার বার্তা"), StickerCategory.WATER_SKY, AnimatedStickerKind.RAINBOW_SKY, "BG_SKY_AURORA"),
            CivicTheme("রাতের মহাকাশ পর্যবেক্ষণ", "Night Astronomy View", listOf("astronomy", "telescope", "টেলিস্কোপ", "মহাকাশ পর্যবেক্ষণ"), StickerCategory.WATER_SKY, AnimatedStickerKind.MOON_STARS, "BG_SPACE_ORBIT"),
            CivicTheme("দূষণ ও বায়ুমান সূচক", "Air Quality Index AQI", listOf("aqi", "pollution", "বায়ুদূষণ", "ধোঁয়াশা"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.SKY_CLOUDS, "BG_FLOOD_STORM"),
            CivicTheme("তাপপ্রবাহ ও সতর্কতা", "Heatwave Advisory", listOf("heatwave", "celsius", "তীব্র গরম", "ডিগ্রি সেলসিয়াস"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.SUN_SHINE, "BG_BREAKING_RED"),
            CivicTheme("রক্তদান ও মানবসেবা", "Blood Bank & Aid", listOf("blood bank", "donor", "রক্তদান", "স্বেচ্ছাসেবী"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HEART_DONATE, "BG_HOSPITAL_PULSE"),
            CivicTheme("টিকা ও প্রতিরোধ ব্যবস্থা", "Immunization Drive", listOf("immunization", "booster", "টিকাদান", "প্রতিষেধক"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MEDICINE_PILL, "BG_MEDICAL_CLEAN"),
            CivicTheme("জরুরি নার্সিং ইউনিট", "ICU & Nursing Care", listOf("icu", "ward", "আইসিইউ", "চিকিৎসা সেবা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.NURSING_CAP, "BG_HOSPITAL_PULSE"),
            CivicTheme("হৃদরোগ ও জরুরি চিকিৎসা", "Cardiology Response", listOf("emergency ward", "surgeon", "বিশেষজ্ঞ চিকিৎসক", "অস্ত্রোপচার"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DOCTOR_NURSE, "BG_MEDICAL_CLEAN"),
            CivicTheme("খাদ্যপণ্য ও ভেজালবিরোধী", "Food Safety Inspection", listOf("adulteration", "pure food", "ভেজালবিরোধী", "নিরাপদ খাদ্য"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_PLATE, "BG_BUSINESS_TOWER"),
            CivicTheme("ভ্রাম্যমাণ আদালত অভিযান", "Mobile Court Drive", listOf("mobile court", "magistrate", "ভ্রাম্যমাণ আদালত", "জরিমানা"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            CivicTheme("অডিট ও হিসাব নিরীক্ষা", "Financial Audit Check", listOf("audit", "compliance", "অডিট", "হিসাব নিকাশ"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_DATA_MATRIX_DARK"),
            CivicTheme("ই-লার্নিং ও দক্ষতা", "Online Skill Academy", listOf("e-learning", "skill", "দক্ষতা উন্নয়ন", "অনলাইন কোর্স"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.EDUCATION_BOOK, "BG_COSMOS_NEBULA"),
            CivicTheme("প্রোগ্রামিং ও সফটওয়্যার", "Software Engineering", listOf("programmer", "app dev", "প্রোগ্রামিং", "অ্যাপ তৈরি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LAPTOP_CODE, "BG_TECH_CIRCUIT"),
            CivicTheme("রোবোটিক্স অলিম্পিয়াড", "Robotics & Automation", listOf("olympiad", "robotics", "রোবোটিক্স", "স্বয়ংক্রিয়"), StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "BG_AI_MATRIX"),
            CivicTheme("নিউরাল মডেল প্রশিক্ষণ", "Deep Neural Training", listOf("training data", "llm", "ডিপ লার্নিং", "মডেল"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "BG_ML_NEURAL"),
            CivicTheme("ফাইবার অপটিক নেটওয়ার্ক", "Submarine Cable & 5G", listOf("submarine cable", "fiber", "সাবমেরিন কেবল", "ফাইবার অপটিক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "BG_GLASS_NAVY_RAYS"),
            CivicTheme("মেঘ সার্ভার ও ব্যাকআপ", "Cloud Backup Cluster", listOf("cloud backup", "redundancy", "ডেটা ব্যাকআপ", "ক্লাউড স্টোরেজ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CLOUD_SERVER, "BG_DATA_MATRIX_DARK"),
            CivicTheme("ফটোকার্ড ইনফোগ্রাফিক", "Motion Photo-Card", listOf("photocard", "graphic", "ফটোকার্ড", "ইনফোগ্রাফিক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_COSMOS_NEBULA"),
            CivicTheme("ডুডল আন্ডারলাইন হাইলাইট", "Hand-Drawn Scribble", listOf("scribble", "marker", "হাইলাইটার", "আন্ডারলাইন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_COMIC_BURST"),
            CivicTheme("স্পটলাইট ফোকাস রশ্মি", "Stage Spotlight Glow", listOf("spotlight", "beam", "স্পটলাইট", "আলোকপাত"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_SEARCHLIGHT"),
            CivicTheme("কমিক সাউন্ড পপ", "Comic Action Burst", listOf("comic burst", "pop", "পপ বাবল", "কমিক স্টাইল"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT, "BG_COMIC_BURST"),
            CivicTheme("ভৌতিক রহস্য অধ্যায়", "Supernatural Mystery", listOf("paranormal", "folklore", "ভৌতিক গল্প", "রহস্য উন্মোচন"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED"),
            CivicTheme("অদ্ভুত সাউন্ড এফেক্ট", "Eerie Audio Wave", listOf("eerie", "echo", "প্রতিধ্বনি", "সাউন্ড ওয়েভ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_SPOOKY_HAUNTED"),
            CivicTheme("পডকাস্ট ও ভয়েস ওভার", "Broadcast Voice Track", listOf("voiceover", "podcast", "ভয়েসওভার", "পডকাস্ট"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MUSIC_AUDIO, "BG_PRESS_DESK"),
            CivicTheme("ফটোসাংবাদিকতা গ্যালারি", "Photojournalist Lens", listOf("photojournalism", "lens", "ফটোসাংবাদিক", "ক্যামেরার চোখ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CAMERA_MEDIA, "BG_STUDIO_DESK"),
            CivicTheme("নারী উদ্যোক্তা সাফল্য", "Women Entrepreneur Story", listOf("women entrepreneur", "empower", "নারী উদ্যোক্তা", "নারী ক্ষমতায়ন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WOMAN_PERSON, "BG_PEOPLE_COMMUNITY"),
            CivicTheme("শিশু ও পারিবারিক সুরক্ষা", "Child & Family Welfare", listOf("child welfare", "orphan", "শিশু সুরক্ষা", "পারিবারিক বন্ধন"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.FAMILY_GROUP, "BG_MEMORIAL_GOLD"),
            CivicTheme("কারখানা শ্রমিক অধিকার", "Labor Rights & Wage", listOf("minimum wage", "labor", "ন্যূনতম মজুরি", "শ্রম আইন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORKER_HELMET, "BG_CONSTRUCTION"),
            CivicTheme("অনলাইন শপিং ও কুরিয়ার", "Digital Commerce Flow", listOf("online store", "checkout", "অনলাইন অর্ডার", "কুরিয়ার সেবা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ECOMMERCE_CART, "BG_SOCIAL_NEON"),
            CivicTheme("কার্গো ফ্লাইট ও লজিস্টিকস", "Global Air Freight", listOf("freight", "shipping", "কার্গো", "পণ্য খালাস"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "BG_HIGHWAY_CONVOY"),
            CivicTheme("সার্ভে ও পরিসংখ্যান", "National Survey Data", listOf("census", "bbs", "আদমশুমারি", "পরিসংখ্যান ব্যুরো"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PIE_STATS_CHART, "BG_DATA_MATRIX_DARK"),
            CivicTheme("দরপতন ও বাজার ধস", "Market Slump Alert", listOf("slump", "downturn", "বাজার ধস", "ব্যাপক লোকসান"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PRICE_DROP_CHART, "BG_BREAKING_RED"),
            CivicTheme("ফায়ার সার্ভিস উদ্ধার", "Firefighter Rescue Squad", listOf("fire brigade", "ladder", "ফায়ার ব্রিগেড", "উদ্ধার তৎপরতা"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBULANCE_RESCUE, "BG_SEARCHLIGHT"),
            CivicTheme("ভূমিকম্প ও দুর্যোগ প্রস্তুতি", "Seismic Safety Alert", listOf("seismic", "richter", "রিখটার স্কেল", "ভূকম্পন"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.EARTHQUAKE, "BG_BORDER_RADAR"),
            CivicTheme("মাদকবিরোধী বিশেষ অভিযান", "Anti-Narcotics Bust", listOf("narcotics", "raid", "মাদকবিরোধী", "র‍্যাব অভিযান"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.SHIELD_DEFENSE, "BG_CRIME_SIREN"),
            CivicTheme("দখলমুক্ত নদী ও খাল", "River Reclamation Drive", listOf("reclaim", "canal", "খাল উদ্ধার", "নদী রক্ষা"), StickerCategory.CITY_ROAD, AnimatedStickerKind.OCCUPATION_FLAG, "BG_RIVER_PADMA"),
            CivicTheme("যানজট নিরসন ট্রাফিক", "Smart Traffic Control", listOf("traffic signal", "flyover", "ট্রাফিক নিয়ন্ত্রণ", "যানজট নিরসন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.CITY_BUS, "BG_HIGHWAY_NIGHT"),
            CivicTheme("বজ্রপাত ও কালবৈশাখী", "Norwester Storm Warning", listOf("norwester", "thunderbolt", "কালবৈশাখী", "বজ্রপাত সতর্কতা"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.GREEN_TREE, "BG_FLOOD_STORM"),
            CivicTheme("সেবা ও হেল্পলাইন ৯৯৯", "National Helpline 999", listOf("999", "helpline", "জাতীয় জরুরি সেবা", "হেল্পলাইন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SYMBOL_BADGE, "BG_GLASS_NAVY_RAYS"),
            CivicTheme("৩-২-১ কাউন্টডাউন শুরু", "Rapid Launch Countdown", listOf("t-minus", "launch timer", "কাউন্টডাউন", "অল্প সময়ের"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_TIME_VORTEX"),
            CivicTheme("বর্ষপূর্তি ও সুবর্ণজয়ন্তী", "Anniversary Celebration", listOf("jubilee", "festival", "জয়ন্তী", "বর্ষপূর্তি"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            CivicTheme("মহাকাশ স্টেশন ও কক্ষপথ", "Orbital Space Station", listOf("iss", "rocket launch", "স্পেস স্টেশন", "উৎক্ষেপণ মঞ্চ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_SPACE, "BG_SPACE_ORBIT"),
            CivicTheme("জনসচেতনতা বিজ্ঞাপন", "Public Awareness Tag", listOf("awareness", "campaign", "জনসচেতনতা", "প্রচারণা"), StickerCategory.GOV_CARD, AnimatedStickerKind.ANNOUNCEMENT_HORN, "BG_PEOPLE_COMMUNITY"),
            CivicTheme("সেন্সরড ও প্রাইভেসি ব্লার", "Privacy Redact Bar", listOf("privacy", "classified blur", "তথ্য গোপন", "ব্লার অংশ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_GLITCH_VHS"),
            CivicTheme("রিয়্যাকশন ও জনতার আবেগ", "Audience Reaction Meter", listOf("viral reaction", "emotion", "ভাইরাল রিয়্যাকশন", "দর্শক প্রতিক্রিয়া"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI, "BG_SOCIAL_NEON"),
            CivicTheme("কার্টুন ব্যাখ্যা চরিত্র", "Animated Guide Host", listOf("mascot", "explainer host", "গাইড চরিত্র", "অ্যানিমেটেড হোস্ট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CARTOON_HERO, "BG_COSMOS_NEBULA"),
            CivicTheme("অনিশ্চিত সময়ের অপেক্ষা", "Waiting Period Hourglass", listOf("waiting time", "duration", "সময়সীমা", "অপেক্ষমাণ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "BG_TIME_VORTEX")
        ) // 60 themes

        val styles = listOf(
            "Civic" to "সিভিক",
            "Info" to "ইনফো",
            "Data" to "ডেটা",
            "Plus" to "প্লাস",
            "Card" to "কার্ড",
            "Motion" to "মোশন",
            "Studio" to "স্টুডিও"
        ) // 60 * 7 = 420 items!

        val palettes = listOf(
            0xFF06B6D4L to 0xFFFACC15L,
            0xFF10B981L to 0xFFFFFFFFL,
            0xFF3B82F6L to 0xFF38BDF8L,
            0xFFF59E0BL to 0xFFEF4444L,
            0xFF8B5CF6L to 0xFFEC4899L,
            0xFF14B8A6L to 0xFFF59E0BL,
            0xFFE11D48L to 0xFF38BDF8L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "civic15_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "C$num",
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
