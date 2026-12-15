package com.example.model

/**
 * Part 8 (200 Entries): New Animated Scene Backdrops, Food/Kitchen, Health/Medicine,
 * Sports/Tourism/Culture, Transport & Creator Studio Elements.
 */
object StickerCatalogPart8 {
    val entries: List<StickerCatalogEntry> by lazy {
        // 1. 20 Fresh Animated Scene Backdrops (BG_*)
        val newBgs = listOf(
            bgEntry("bgx_biz_tower", "Business Tower BG", "বিজনেস টাওয়ার সিন", AnimatedStickerKind.BUSINESS_OFFICE, "BG_BUSINESS_TOWER", 0xFF0A302C, 0xFF10B981, listOf("business", "ব্যবসা", "অফিস")),
            bgEntry("bgx_tech_circuit", "Tech Circuit BG", "টেক সার্কিট ব্যাকগ্রাউন্ড", AnimatedStickerKind.LAPTOP_CODE, "BG_TECH_CIRCUIT", 0xFF081E3E, 0xFF06B6D4, listOf("tech", "technology", "প্রযুক্তি")),
            bgEntry("bgx_ai_matrix", "AI Neural Matrix BG", "এআই ম্যাট্রিক্স সিন", AnimatedStickerKind.AI_ROBOT, "BG_AI_MATRIX", 0xFF280E48, 0xFF8B5CF6, listOf("ai", "এআই", "রোবট")),
            bgEntry("bgx_water_ocean", "Ocean Wave BG", "নদী ও সাগর ঢেউ সিন", AnimatedStickerKind.WATER_DROP, "BG_WATER_OCEAN", 0xFF083C5C, 0xFF0EA5E9, listOf("water", "ocean", "পানি", "নদী", "সাগর")),
            bgEntry("bgx_flood_storm", "Flood Storm BG", "বন্যা ও ঝড় ব্যাকগ্রাউন্ড", AnimatedStickerKind.FLOOD_SUBMERGE, "BG_FLOOD_STORM", 0xFF122030, 0xFF38BDF8, listOf("flood", "বন্যা", "বৃষ্টি")),
            bgEntry("bgx_sky_day", "Daylight Sky BG", "নীল আকাশ ও মেঘ সিন", AnimatedStickerKind.SKY_CLOUDS, "BG_SKY_DAYLIGHT", 0xFF0E4C88, 0xFF38BDF8, listOf("sky", "আকাশ", "মেঘ")),
            bgEntry("bgx_sky_aurora", "Night Aurora Sky BG", "রাতের আকাশ ও তারা সিন", AnimatedStickerKind.MOON_STARS, "BG_SKY_AURORA", 0xFF0A1636, 0xFF6366F1, listOf("night", "stars", "রাত", "আকাশ")),
            bgEntry("bgx_crime_siren", "Crime Siren BG", "পুলিশ সাইরেন ক্রাইম সিন", AnimatedStickerKind.KNIFE_DAGGER, "BG_CRIME_SIREN", 0xFF3A0A18, 0xFFEF4444, listOf("crime", "siren", "চাকু", "পুলিশ")),
            bgEntry("bgx_brawl_impact", "Conflict Impact BG", "সংঘর্ষ ও মারামারি সিন", AnimatedStickerKind.PUNCH_BRAWL, "BG_BRAWL_IMPACT", 0xFF421010, 0xFFF59E0B, listOf("brawl", "মারামারি", "সংঘর্ষ")),
            bgEntry("bgx_people_net", "Community People BG", "মানুষ ও সমাজ সিন", AnimatedStickerKind.FAMILY_GROUP, "BG_PEOPLE_COMMUNITY", 0xFF181C44, 0xFF3B82F6, listOf("people", "মানুষ", "পরিবার")),
            bgEntry("bgx_medical_ecg", "Hospital ECG BG", "হাসপাতাল ইসিজি সিন", AnimatedStickerKind.DOCTOR_NURSE, "BG_MEDICAL_CLEAN", 0xFF0A3634, 0xFF10B981, listOf("medical", "হাসপাতাল", "ডাক্তার")),
            bgEntry("bgx_sports_turf", "Stadium Arena BG", "স্টেডিয়াম খেলা সিন", AnimatedStickerKind.SPORTS_TROPHY, "BG_SPORTS_ARENA", 0xFF0C3A22, 0xFF22C55E, listOf("sports", "খেলা", "ক্রিকেট")),
            bgEntry("bgx_biz_gold", "Gold Market Matrix", "গোল্ড মার্কেট সিন", AnimatedStickerKind.MONEY_COIN, "BG_STOCK_MATRIX", 0xFF062C24, 0xFFFACC15, listOf("gold", "বাজার", "টাকা")),
            bgEntry("bgx_tech_glow", "Cyber Neon Glow", "সাইবার নিয়ন সিন", AnimatedStickerKind.WIFI_5G, "BG_CYBER_BLUE", 0xFF0A2A4A, 0xFF06B6D4, listOf("5g", "ইন্টারনেট")),
            bgEntry("bgx_sky_rainbow", "Rainbow Horizon BG", "রংধনু আকাশ সিন", AnimatedStickerKind.RAINBOW_SKY, "BG_SKY_DAYLIGHT", 0xFF1D4ED8, 0xFFEC4899, listOf("rainbow", "রংধনু")),
            bgEntry("bgx_space_orbit", "Cosmos Orbit BG", "মহাকাশ অরবিট সিন", AnimatedStickerKind.ROCKET_SPACE, "BG_SKY_AURORA", 0xFF0F172A, 0xFF38BDF8, listOf("rocket", "মহাকাশ")),
            bgEntry("bgx_food_warm", "Food Studio Warm", "খাবার ও বাজার সিন", AnimatedStickerKind.FOOD_PLATE, "BG_POWER_GRID", 0xFF341E08, 0xFFF59E0B, listOf("food", "খাবার")),
            bgEntry("bgx_media_cam", "Studio Camera BG", "মিডিয়া স্টুডিও সিন", AnimatedStickerKind.CAMERA_MEDIA, "BG_PRESS_DESK", 0xFF122244, 0xFF06B6D4, listOf("camera", "মিডিয়া")),
            bgEntry("bgx_audio_wave", "Podcast Wave BG", "অডিও ও মিউজিক সিন", AnimatedStickerKind.MUSIC_AUDIO, "BG_SOCIAL_NEON", 0xFF4E1058, 0xFF06B6D4, listOf("audio", "ভয়েস", "মিউজিক")),
            bgEntry("bgx_village_sun", "Sunrise Village BG", "ভোরের গ্রাম সিন", AnimatedStickerKind.VILLAGE_HUT, "BG_VILLAGE_DAWN", 0xFF123822, 0xFFF59E0B, listOf("village", "গ্রাম"))
        )

        // 2. 180 Diverse Fresh News, Health, Food, Creator, Transport & Global Elements
        val topics = listOf(
            // Food & Kitchen (9 * 5 = 45)
            Triple("খাবার ও পুষ্টি", "Healthy Meal", listOf("food", "meal", "খাবার", "পুষ্টি")),
            Triple("চাল ও গমের বাজার", "Rice & Grain", listOf("rice", "wheat", "চাল", "গম", "ভাত")),
            Triple("ভোজ্যতেল ও চিনি", "Cooking Oil Sugar", listOf("oil", "sugar", "তেল", "চিনি", "সয়াবিন")),
            Triple("মাছ-মাংস ও ডিম", "Protein Market", listOf("meat", "egg", "মাংস", "ডিম", "গরু", "মুরগি")),
            Triple("সবজি ও আলু-পেঁয়াজ", "Fresh Vegetables", listOf("vegetable", "onion", "সবজি", "আলু", "পেঁয়াজ", "কাঁচামরিচ")),
            Triple("হোটেল ও রেস্তোরাঁ", "Restaurant Food", listOf("restaurant", "hotel", "রেস্তোরাঁ", "হোটেল", "বিরিয়ানি")),
            Triple("চা ও কফি আড্ডা", "Tea & Coffee", listOf("tea", "coffee", "চা", "কফি", "বাগান")),
            Triple("ভেজাল বিরোধী অভিযান", "Food Safety Raid", listOf("adulteration", "ভেজাল", "খাদ্য নিরাপত্তা", "অভিযান")),
            Triple("ইফতার ও উৎসব খাবার", "Festival Feast", listOf("feast", "iftar", "ইফতার", "দাওয়াত", "খাবার")),

            // Health & Medicine (9 * 5 = 45)
            Triple("ওষুধ ও ফার্মেসি", "Medicine Store", listOf("medicine", "pharmacy", "ওষুধ", "ফার্মেসি", "ট্যাবলেট")),
            Triple("ডেঙ্গু ও মশা সতর্কতা", "Dengue Health Alert", listOf("dengue", "ডেঙ্গু", "জ্বর", "মশা", "হাসপাতাল")),
            Triple("টিকা ও ভ্যাকসিন", "Vaccine Drive", listOf("vaccine", "টিকা", "ভ্যাকসিন", "স্বাস্থ্য")),
            Triple("আইসিইউ জরুরি সেবা", "ICU Critical Care", listOf("icu", "আইসিইউ", "জরুরি চিকিৎসা", "রোগী")),
            Triple("রক্তদান জীবনদান", "Blood Donation", listOf("blood", "রক্তদান", "ব্লাড ব্যাংক", "সাহায্য")),
            Triple("চক্ষু ও হৃদরোগ সেবা", "Heart & Health", listOf("heart", "হৃদরোগ", "স্বাস্থ্য পরীক্ষা")),
            Triple("সার্জারি ও অপারেশন", "Medical Surgery", listOf("surgery", "অপারেশন", "চিকিৎসা")),
            Triple("মানসিক স্বাস্থ্য", "Mental Wellness", listOf("mental", "মানসিক স্বাস্থ্য", "কাউন্সেলিং")),
            Triple("স্বাস্থ্য বীমা কার্ড", "Health Card", listOf("health card", "স্বাস্থ্য কার্ড", "হাসপাতাল")),

            // Media, Audio, Sports, Travel & Global (9 * 5 = 45)
            Triple("সাংবাদিক ক্যামেরা", "Press Camera", listOf("camera", "press", "ক্যামেরা", "সাংবাদিক", "ছবি")),
            Triple("অডিও ও ভয়েস ওভার", "Voice Audio", listOf("audio", "voice", "অডিও", "ভয়েস", "সাউন্ড")),
            Triple("পডকাস্ট ও স্টুডিও", "Podcast Mic", listOf("podcast", "studio", "পডকাস্ট", "স্টুডিও", "মাইক")),
            Triple("টি-২০ ক্রিকেট ম্যাচ", "T20 Cricket", listOf("t20", "cricket", "ক্রিকেট", "ব্যাট", "বল", "বিশ্বকাপ")),
            Triple("ফুটবল গোল", "Football Match", listOf("football", "goal", "ফুটবল", "গোল", "মেসি")),
            Triple("পর্যটন ও কক্সবাজার", "Beach Tourism", listOf("tourism", "coxsbazar", "পর্যটন", "কক্সবাজার", "সৈকত")),
            Triple("সুন্দরবন ও ঐতিহ্য", "Heritage Nature", listOf("sundarbans", "heritage", "সুন্দরবন", "ঐতিহ্য")),
            Triple("জাতিসংঘ ও কূটনীতি", "Global Diplomacy", listOf("un", "diplomacy", "জাতিসংঘ", "দূতাবাস", "বিশ্ব")),
            Triple("ভিসা ও প্রবাস যাত্রা", "Visa Travel Flight", listOf("visa", "travel", "ভিসা", "পাসপোর্ট", "বিমান")),

            // Transport, Creator & Extra Daily Items (9 * 5 = 45)
            Triple("বাইক ও মোটরসাইকেল", "Motorbike Ride", listOf("bike", "motorcycle", "বাইক", "মোটরসাইকেল", "হেলমেট")),
            Triple("মেট্রোরেল ও স্টেশন", "Metro Rail Pass", listOf("metro", "মেট্রোরেল", "স্টেশন", "এমআরটি")),
            Triple("এলিভেটেড এক্সপ্রেস", "Expressway Road", listOf("expressway", "এক্সপ্রেসওয়ে", "ফ্লাইওভার")),
            Triple("ইমার্জেন্সি ব্রেকিং", "Flash Breaking", listOf("breaking", "flash", "ব্রেকিং", "তাৎক্ষণিক")),
            Triple("লাইভ রিপোর্ট", "Live Coverage", listOf("live", "লাইভ", "সরাসরি", "প্রতিবেদন")),
            Triple("ফলো ও শেয়ার করুন", "Follow & Share", listOf("share", "follow", "শেয়ার", "ফলো", "লাইক")),
            Triple("সতর্ক বার্তা", "Public Warning", listOf("warning", "সতর্ক", "হুঁশিয়ারি", "বিজ্ঞপ্তি")),
            Triple("সঠিক তথ্য যাচাই", "Fact Check", listOf("fact check", "সত্য", "গুজব", "যাচাই")),
            Triple("সংস্কৃতি ও বইমেলা", "Culture & Book Fair", listOf("culture", "book fair", "বইমেলা", "সংস্কৃতি", "বাংলা"))
        )
        val kinds = listOf(
            AnimatedStickerKind.FOOD_PLATE,
            AnimatedStickerKind.MEDICINE_PILL,
            AnimatedStickerKind.DOCTOR_NURSE,
            AnimatedStickerKind.CAMERA_MEDIA,
            AnimatedStickerKind.MUSIC_AUDIO,
            AnimatedStickerKind.SPORTS_TROPHY,
            AnimatedStickerKind.AIRPLANE,
            AnimatedStickerKind.METRO_TRAIN,
            AnimatedStickerKind.BREAKING_SIREN,
            AnimatedStickerKind.SUBSCRIBE_CTA
        )
        val cats = listOf(
            StickerCategory.TECH_MONEY,
            StickerCategory.HEALTH_RESCUE,
            StickerCategory.PEOPLE_NEWS,
            StickerCategory.SPORTS_EDU,
            StickerCategory.CITY_ROAD,
            StickerCategory.ALERT_SOCIAL
        )
        val palettes = listOf(
            0xFFF59E0BL to 0xFFE11D48L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFF06B6D4L to 0xFFFACC15L,
            0xFFEC4899L to 0xFF38BDF8L,
            0xFF2563EBL to 0xFF10B981L
        )
        val tags = listOf("Now" to "এখন", "Plus" to "প্লাস", "Live" to "লাইভ", "Spot" to "স্পট", "Info" to "তথ্য")

        val extra = buildList {
            topics.forEachIndexed { i, (bn, en, kws) ->
                val kind = when {
                    i < 9 -> AnimatedStickerKind.FOOD_PLATE
                    i < 18 -> if (i % 2 == 0) AnimatedStickerKind.MEDICINE_PILL else AnimatedStickerKind.DOCTOR_NURSE
                    i < 21 -> if (i == 18) AnimatedStickerKind.CAMERA_MEDIA else AnimatedStickerKind.MUSIC_AUDIO
                    i < 23 -> AnimatedStickerKind.SPORTS_TROPHY
                    i < 27 -> if (i % 2 == 0) AnimatedStickerKind.GLOBE_TRADE else AnimatedStickerKind.AIRPLANE
                    i < 30 -> AnimatedStickerKind.METRO_TRAIN
                    else -> kinds[i % kinds.size]
                }
                val cat = when {
                    i < 9 -> StickerCategory.TECH_MONEY
                    i < 18 -> StickerCategory.HEALTH_RESCUE
                    i < 21 -> StickerCategory.PEOPLE_NEWS
                    i < 23 -> StickerCategory.SPORTS_EDU
                    i < 27 -> StickerCategory.CITY_ROAD
                    i < 30 -> StickerCategory.CITY_ROAD
                    else -> cats[i % cats.size]
                }
                tags.forEachIndexed { tIdx, (tEn, tBn) ->
                    val num = i * 5 + tIdx + 1
                    val pal = palettes[(i + tIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "newx_x_$num",
                            title = "$en $tEn",
                            bnTitle = "$bn $tBn",
                            category = cat,
                            baseKind = kind,
                            emblem = "NEW-$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = if (cat == StickerCategory.HEALTH_RESCUE) "BG_MEDICAL_CLEAN" else "BG_PRESS_DESK",
                            keywords = kws + listOf(en.lowercase())
                        )
                    )
                }
            }
        }
        newBgs + extra // 20 + 180 = 200 entries
    }
}
