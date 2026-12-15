package com.example.model

/**
 * Part 24 (424 Entries): 53 x 8 Action VFX, Sparkle Stars, Kinetic Arrows, Rocket Orbits,
 * Sports Wins, Education, Gaming & Dynamic Motion Overlays.
 */
object StickerCatalogPart24 {
    private data class VfxTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            VfxTheme("রকেট মহাকাশ অরবিট", "Rocket Orbit Loop", listOf("space mission", "rocket loop", "রকেট যাত্রা", "মহাকাশ অভিযান"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            VfxTheme("ঝিলিক স্পার্কেল স্টার", "Twinkle Sparkle Burst", listOf("magic glow", "sparkle fx", "ম্যাজিক ঝিলিক", "তারকা স্পার্কেল"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_PARTICLE_STARFIELD_2D"),
            VfxTheme("নিয়ন স্পটলাইট শো", "Stage Spotlight Beams", listOf("concert stage", "show intro", "কনসার্ট স্টেজ", "মঞ্চ প্রদর্শনী"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_DUOTONE_STUDIO_2D"),
            VfxTheme("খেলার ট্রফি বিজয়ী", "Sports Victory Trophy", listOf("world cup", "champion cup", "বিশ্বকাপ জয়", "চ্যাম্পিয়ন কাপ"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_SPORTS_ARENA"),
            VfxTheme("ক্রিকেট গোল ও উৎসব", "Cricket Match Win", listOf("match win", "sixer cheer", "ম্যাচ জয়", "ছক্কা উল্লাস"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY, "BG_SPORTS_ARENA"),
            VfxTheme("পরীক্ষা ও শিক্ষা সাফল্য", "Exam Success Card", listOf("board exam", "scholarship", "বৃত্তি ফলাফল", "পরীক্ষা সাফল্য"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.EDUCATION_BOOK, "BG_INFO_CLEAN_SLATE"),
            VfxTheme("তরুণ ও ছাত্রশক্তি", "Youth Campus Motion", listOf("campus fest", "youth club", "ক্যাম্পাস উৎসব", "তরুণ প্রজন্ম"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.STUDENT_YOUTH, "BG_PEOPLE_COMMUNITY"),
            VfxTheme("ডাক্টর ও নার্সিং কেয়ার", "Medical Hero Care", listOf("medical team", "health hero", "চিকিৎসা সেবা", "ডাক্তার দল"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DOCTOR_NURSE, "BG_MEDICAL_CLEAN"),
            VfxTheme("নার্সিং স্বাস্থ্য সুরক্ষা", "Nursing Care Badge", listOf("patient care", "first aid", "প্রাথমিক চিকিৎসা", "রোগীর সেবা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.NURSING_CAP, "BG_MEDICAL_CLEAN"),
            VfxTheme("শ্রমিক ও নির্মাণ হিরো", "Worker Helmet Pride", listOf("builder crew", "engineer team", "কারিগর দল", "প্রকৌশলী"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORKER_HELMET, "BG_CONSTRUCTION"),
            VfxTheme("নারী ক্ষমতা ও সাফল্য", "Women Empowerment", listOf("women lead", "female pioneer", "নারী নেতৃত্ব", "অগ্রগামী নারী"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WOMAN_PERSON, "BG_WAVE_GRADIENT_2D"),
            VfxTheme("পরিবার ও শিশুর হাসি", "Happy Family Motion", listOf("family time", "childhood", "সুখী পরিবার", "শিশুর হাসি"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.FAMILY_GROUP, "BG_VILLAGE_DAWN"),
            VfxTheme("সুন্দরবনের বাঘ ও প্রকৃতি", "Wildlife Tiger Spirit", listOf("royal bengal", "forest wildlife", "রয়েল বেঙ্গল", "বন্যপ্রাণী"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL, "BG_HILLS_MIST"),
            VfxTheme("আকাশের পাখি ও মুক্তি", "Freedom Flock Birds", listOf("freedom flight", "peace flock", "পাখির ঝাঁক", "মুক্ত আকাশ"), StickerCategory.ANIMALS, AnimatedStickerKind.FLYING_BIRDS, "BG_SKY_DAYLIGHT"),
            VfxTheme("নদীর ইলিশ ও মৎস্য", "River Hilsha Splash", listOf("hilsha festival", "fishery", "ইলিশ উৎসব", "মৎস্য সম্পদ"), StickerCategory.ANIMALS, AnimatedStickerKind.SWIMMING_FISH, "BG_RIVER_PADMA"),
            VfxTheme("সবুজ প্রকৃতি ও বন", "Eco Green Forest", listOf("climate green", "plant tree", "বৃক্ষরোপণ", "সবুজ পৃথিবী"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.GREEN_TREE, "BG_VILLAGE_DAWN"),
            VfxTheme("রৌদ্রোজ্জ্বল প্রখর সূর্য", "Summer Heatwave Sun", listOf("heatwave", "solar noon", "তীব্র রোদ", "গ্রীষ্মের সূর্য"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.SUN_SHINE, "BG_SUNRISE_HORIZON_VILLAGE"),
            VfxTheme("আকাশে মেঘ ও বাতাস", "Breezy Sky Clouds", listOf("monsoon clouds", "clear breeze", "বর্ষার মেঘ", "স্বচ্ছ বাতাস"), StickerCategory.WATER_SKY, AnimatedStickerKind.SKY_CLOUDS, "BG_SKY_DAYLIGHT"),
            VfxTheme("রাতের তারা ও অরোরা", "Aurora Night Sky", listOf("aurora borealis", "starry night", "অরোরা আকাশ", "তারাভরা রাত"), StickerCategory.WATER_SKY, AnimatedStickerKind.MOON_STARS, "BG_SKY_AURORA"),
            VfxTheme("রংধনু আশার আলো", "Rainbow Hope Arc", listOf("rainbow arc", "fresh dawn", "রংধনু আলো", "নতুন ভোর"), StickerCategory.WATER_SKY, AnimatedStickerKind.RAINBOW_SKY, "BG_WAVE_GRADIENT_2D"),
            VfxTheme("বাঁধ ও ঝরনার ধারা", "Waterfall Cascade", listOf("scenic falls", "hill stream", "পাহাড়ি ঝরনা", "জলধারা"), StickerCategory.WATER_SKY, AnimatedStickerKind.DAM_WATERFALL, "BG_WATER_OCEAN"),
            VfxTheme("স্বচ্ছ পানির ফোঁটা", "Pure Water Splash", listOf("clean water", "water splash", "বিশুদ্ধ জল", "পানির ফোঁটা"), StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "BG_WATER_OCEAN"),
            VfxTheme("রাতের কুঁড়েঘর ও গ্রাম", "Countryside Village", listOf("rural charm", "village dawn", "শান্ত গ্রাম", "পল্লী বাংলা"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.VILLAGE_HUT, "BG_VILLAGE_DAWN"),
            VfxTheme("আধুনিক স্মার্ট বাড়ি", "Smart Modern Home", listOf("smart home", "real estate", "আধুনিক আবাসন", "রিয়েল এস্টেট"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSE_HOME, "BG_CITY_SUNSET"),
            VfxTheme("মেগা সিটি স্কাইলাইন", "Metro Skyline Glow", listOf("city lights", "skyscrapers", "মেগাসিটি আলো", "শহুরে ভবন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.CITY_SKYLINE, "BG_CITY_SUNSET"),
            VfxTheme("মহাসড়কে স্পোর্টস কার", "Speed Car Drift", listOf("sports car", "highway drift", "দ্রুতগতির গাড়ি", "মহাসড়ক যাত্রা"), StickerCategory.CITY_ROAD, AnimatedStickerKind.SPEED_CAR, "BG_HIGHWAY_NIGHT"),
            VfxTheme("আন্তঃনগর বাস সার্ভিস", "Highway Bus Transit", listOf("express bus", "commute route", "এক্সপ্রেস বাস", "যাত্রী পরিবহন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.CITY_BUS, "BG_HIGHWAY_CONVOY"),
            VfxTheme("সেতু ও ফ্লাইওভার আর্চ", "Mega Bridge Arch", listOf("suspension bridge", "river crossing", "নদীর সেতু", "ফ্লাইওভার"), StickerCategory.CITY_ROAD, AnimatedStickerKind.BRIDGE_ARCH, "BG_RIVER_PADMA"),
            VfxTheme("কাঠের ডিঙি নৌকা", "Traditional Wooden Boat", listOf("wooden boat", "river cruise", "ডিঙি নৌকা", "নদী ভ্রমণ"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.WOODEN_BOAT, "BG_RIVER_PADMA"),
            VfxTheme("খাবার ও রেস্তোরাঁ ডিশ", "Culinary Food Pop", listOf("foodie reel", "biryani special", "ফুড ভ্লগ", "রেস্তোরাঁ খাবার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_PLATE, "BG_FUNNY_COMIC_POP"),
            VfxTheme("কাইনেটিক মেগা অ্যাকশন", "Kinetic Action Word", listOf("action slam", "impact word", "অ্যাকশন টেক্সট", "ইমপ্যাক্ট শব্দ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_KINETIC_STRIPES_2D"),
            VfxTheme("অ্যারো ফ্লো ডিরেকশন", "Double Arrow Glide", listOf("next step arrow", "flow pointer", "গতিশীল অ্যারো", "দিকনির্দেশ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_MOTION_PRISM_2D"),
            VfxTheme("চক ডুডল স্ট্রোক", "Dynamic Scribble Ring", listOf("circle doodle", "underline stroke", "ডুডল বৃত্ত", "দাগ টানা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_FUNNY_COMIC_POP"),
            VfxTheme("লাইট বাল্ব জিনিয়াস", "Lightbulb Idea Pop", listOf("eureka", "bright idea", "বাল্ব আইডিয়া", "নতুন চিন্তা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_DUOTONE_STUDIO_2D"),
            VfxTheme("সিম্বল আইকন পালস", "Vector Symbol Glow", listOf("badge symbol", "emblem icon", "প্রতীক চিহ্ন", "আইকন পালস"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.SYMBOL_BADGE, "BG_MOTION_PRISM_2D"),
            VfxTheme("এক্সপ্লোশন বুম পাঞ্চ", "Comic Boom Blast", listOf("boom blast", "action explosion", "বুম বিস্ফোরণ", "অ্যাকশন ব্লাস্ট"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.EXPLOSION, "BG_COMIC_BURST"),
            VfxTheme("চাকু ও থ্রিলার শট", "Thriller Action Cut", listOf("action thriller", "sharp cut", "থ্রিলার শট", "অ্যাকশন কাট"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.KNIFE_DAGGER, "BG_BRAWL_IMPACT"),
            VfxTheme("মারামারি ও অ্যাকশন পাঞ্চ", "Action Brawl Impact", listOf("ko punch", "action clash", "অ্যাকশন পাঞ্চ", "নকআউট ধাক্কা"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.PUNCH_BRAWL, "BG_BRAWL_IMPACT"),
            VfxTheme("হুজুর ও ওয়াজ মাহফিল", "Islamic Speech Stage", listOf("islamic waz", "sermon clip", "ওয়াজ ক্লিপ", "ইসলামিক বক্তব্য"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.HUZUR_SCHOLAR, "BG_ISLAMIC_NIGHT"),
            VfxTheme("চোর ডাকাত কমিক দৃশ্য", "Heist Action Scene", listOf("heist scene", "chase clip", "ধাওয়া দৃশ্য", "রহস্য চুরি"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.THIEF_MASKED, "BG_CRIME_SIREN"),
            VfxTheme("অপরাধ ও চাঁদাবাজি কার্ড", "Crime Expose Alert", listOf("mafia expose", "extortion alert", "সিন্ডিকেট ফাঁস", "অপরাধ অ্যালার্ট"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER, "BG_BREAKING_RED"),
            VfxTheme("অবৈধ দখল উচ্ছেদ", "Eviction Drive Action", listOf("land recovery", "drive action", "উচ্ছেদ অভিযান", "দখলমুক্ত"), StickerCategory.CITY_ROAD, AnimatedStickerKind.OCCUPATION_FLAG, "BG_CONSTRUCTION"),
            VfxTheme("ক্যালেন্ডার ও বর্ষপূর্তি", "Anniversary Date Flip", listOf("anniversary", "new year", "বর্ষপূর্তি", "নতুন বছর"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_CELEBRATION_PARTY"),
            VfxTheme("ড্রোন স্ট্রাইক ইফেক্ট", "Aerial Strike VFX", listOf("airstrike vfx", "tactical boom", "আকাশ হামলা", "স্ট্রাইক ইফেক্ট"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_STRIKE, "BG_AMBUSH_FOREST"),
            VfxTheme("রকেট স্পেস শাটল", "Space Shuttle Climb", listOf("shuttle climb", "space ascent", "রকেট উৎক্ষেপণ", "অভিযাত্রা"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_SPACE, "BG_PARTICLE_STARFIELD_2D"),
            VfxTheme("মিসাইল ট্রেল রশ্মি", "Rocket Trail Streak", listOf("streak trail", "supersonic", "সুপারসনিক", "গতিপথ রেখা"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.MISSILE_ROCKET, "BG_KINETIC_STRIPES_2D"),
            VfxTheme("নিয়ন সাইবার রিং", "Neon Ring Vortex", listOf("portal vortex", "ring pulse", "পোর্টাল রিং", "নিয়ন ঘূর্ণি"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_WAVE_GRADIENT_2D"),
            VfxTheme("থাম্বস আপ গেমিং জি-জি", "GG Victory Thumbs Up", listOf("gaming gg", "win reaction", "গেমিং জিজি", "দারুণ খেলা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "BG_DUOTONE_STUDIO_2D"),
            VfxTheme("ইকুয়ালাইজার ডিজে পার্টি", "DJ Party Equalizer", listOf("dj beat", "party drop", "ডিজে বিট", "মিউজিক ড্রপ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_CELEBRATION_PARTY"),
            VfxTheme("বেল গেম নোটিফিকেশন", "Quest Alert Bell", listOf("quest alert", "ringing cue", "কোয়েস্ট অ্যালার্ট", "নোটিফিকেশন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_MEME_NEON_GRID"),
            VfxTheme("প্রোগ্রেস লেভেল আপ বার", "Level Up Progress Bar", listOf("level up", "xp bar", "লেভেল আপ", "এক্সপি বার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_DATA_MATRIX_DARK"),
            VfxTheme("সফল মিশন টিক চিহ্ন", "Mission Clear Tick", listOf("mission clear", "quest done", "মিশন সম্পন্ন", "টার্গেট পূর্ণ"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            VfxTheme("স্টপওয়াচ স্পিড রান", "Speedrun Chrono Watch", listOf("speedrun", "record time", "স্পিডরান", "রেকর্ড সময়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX")
        ) // 53 themes

        val motions = listOf(
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Fly" to "ফ্লাই" to StickerMotion.FLY_ACROSS,
            "Shake" to "শেক" to StickerMotion.SHAKE
        ) // 53 * 8 = 424 items

        val palettes = listOf(
            0xFFFACC15L to 0xFFE11D48L,
            0xFF38BDF8L to 0xFF8B5CF6L,
            0xFFEC4899L to 0xFFFACC15L,
            0xFF10B981L to 0xFFFFFFFFL,
            0xFFF97316L to 0xFF06B6D4L,
            0xFF2563EBL to 0xFFFDE047L,
            0xFFE11D48L to 0xFF38BDF8L,
            0xFF8B5CF6L to 0xFF10B981L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "vfx24_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "V$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            motion = motionMode,
                            sceneBgTheme = th.bg,
                            keywords = th.keywords
                        )
                    )
                }
            }
        }
    }
}
