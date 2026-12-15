package com.example.model

/**
 * Part 30 (448 Entries = 56 x 8): Doppler Weather, DNA/Science, Health, Sports Prestige & World Capitals.
 */
object StickerCatalogPart30 {
    private data class SciTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            SciTheme("ঘূর্ণিঝড় ডপলার রাডার", "Cyclone Doppler Eye", listOf("cyclone eye", "doppler storm", "ঘূর্ণিঝড়", "আবহাওয়া রাডার"), StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "BG_CYCLONE_EYE"),
            SciTheme("ডিএনএ জিনোম গবেষণা", "Genomic DNA Strand", listOf("dna strand", "genome lab", "ডিএনএ", "জিন গবেষণা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DNA_HELIX_SCIENCE, "BG_HOLO_CYBER_AURORA"),
            SciTheme("অলিম্পিক স্বর্ণপদক জয়", "Olympic Gold Medal", listOf("olympic gold", "champion medal", "স্বর্ণপদক", "অলিম্পিক জয়"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "BG_LUXURY_GOLD_OBSIDIAN"),
            SciTheme("বিশ্বকাপ চ্যাম্পিয়ন ট্রফি", "World Cup Champion", listOf("world cup", "finals trophy", "বিশ্বকাপ ট্রফি", "চ্যাম্পিয়ন দল"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_SPORTS_ARENA"),
            SciTheme("থ্রিডি পৃথিবী জলবায়ু", "Global Climate Wireframe", listOf("climate globe", "earth map", "জলবায়ু পরিবর্তন", "বিশ্ব মানচিত্র"), StickerCategory.WATER_SKY, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            SciTheme("জরুরি চিকিৎসা অ্যাম্বুলেন্স", "Emergency Rescue Alert", listOf("icu unit", "emergency ward", "জরুরি বিভাগ", "মেডিকেল সেবা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.INJURED_MEDICAL, "BG_MEDICAL_CLEAN"),
            SciTheme("অতিবৃষ্টি ও নদ-নদী বিপদসীমা", "River Flood Danger Level", listOf("danger level", "flash flood", "বিপদসীমা", "বন্যা সতর্কতা"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.FLOOD_SUBMERGE, "BG_FLOOD_STORM"),
            SciTheme("তাপপ্রবাহ সূর্য সতর্কতা", "Extreme Heatwave Sky", listOf("heatwave", "solar index", "তাপপ্রবাহ", "সূর্যের তাপ"), StickerCategory.WATER_SKY, AnimatedStickerKind.SKY_CLOUDS, "BG_SKY_DAYLIGHT"),
            SciTheme("ভূমিকম্প রিখটার স্কেল", "Seismic Quake Alert", listOf("richter scale", "tremor quake", "ভূমিকম্প", "রিখটার স্কেল"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.EARTHQUAKE, "BG_CRIME_SIREN"),
            SciTheme("রকেট মহাকাশ টেলিস্কোপ", "Deep Space Observatory", listOf("james webb", "nasa orbit", "মহাকাশ গবেষণা", "টেলিস্কোপ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            SciTheme("মঙ্গল গ্রহ অভিযান লঞ্চ", "Mars Mission Launch", listOf("mars rocket", "space mission", "মঙ্গল অভিযান", "স্পেস লঞ্চ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            SciTheme("নিউরাল বিজ্ঞান ও মগজ", "Neuroscience Brain Lab", listOf("neuroscience", "cognitive iq", "স্নায়ুবিজ্ঞান", "মস্তিষ্ক গবেষণা"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_ML_NEURAL"),
            SciTheme("বিশ্ববিদ্যালয় ভর্তি পরীক্ষা", "University Merit Badge", listOf("admission test", "merit rank", "ভর্তি পরীক্ষা", "মেধাতালিকা"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            SciTheme("ক্রিকেট ও ফুটবল স্কোরকার্ড", "Stadium Match Stat", listOf("match score", "goal stat", "ম্যাচ স্কোর", "গোল পরিসংখ্যান"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.NUMBER_STAT_POP, "BG_SPORTS_ARENA"),
            SciTheme("জাতীয় দলের বিজয় উৎসব", "Victory Parade Confetti", listOf("victory parade", "fans cheer", "বিজয় উৎসব", "সমর্থক আনন্দ"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            SciTheme("ইতিহাস মাইলফলক ক্রনিকল", "Science Era Timeline", listOf("scientific era", "historic year", "বিজ্ঞানের যুগ", "ইতিহাস ক্রম"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL"),
            SciTheme("সাগর ও সমুদ্রসৈকত আবহাওয়া", "Coastal Tide Bulletin", listOf("coastal wind", "bay tide", "সমুদ্র উপকূল", "জোয়ার ভাটা"), StickerCategory.WATER_SKY, AnimatedStickerKind.RIVER_WAVES, "BG_WATER_OCEAN"),
            SciTheme("পরিষ্কার পানীয় জল মিশন", "Clean Water Source", listOf("pure water", "drinking drop", "বিশুদ্ধ জল", "পানির উৎস"), StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "BG_WATER_OCEAN"),
            SciTheme("রাতের মহাকাশ ও তারা", "Night Sky Constellation", listOf("meteor shower", "night galaxy", "উল্কাবৃষ্টি", "রাতের আকাশ"), StickerCategory.AIR_SKY, AnimatedStickerKind.MOON_STARS, "BG_PARTICLE_STARFIELD_2D"),
            SciTheme("পাহাড়ি বন ও বন্যপ্রাণী", "Sundarbans Wildlife", listOf("wildlife sanctuary", "forest nature", "বন্যপ্রাণী", "সুন্দরবন"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL, "BG_HILLS_MIST"),
            SciTheme("সবুজ বৃক্ষরোপণ কর্মসূচি", "Green Forest Drive", listOf("tree plantation", "green earth", "বৃক্ষরোপণ", "সবুজ বনায়ন"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.GREEN_TREE, "BG_SUNRISE_HORIZON_VILLAGE"),
            SciTheme("ডাক্তার ও ভ্যাকসিন ক্লিনিক", "Vaccination Lab Check", listOf("vaccine dose", "clinical trial", "ভ্যাকসিন", "টিকা কর্মসূচি"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_MEDICAL_CLEAN"),
            SciTheme("রক্তদান ও মানবতা সেবা", "Blood Donor Care", listOf("blood drive", "humanity aid", "রক্তদান", "মানবসেবা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.CHARITY_DONATE, "BG_MEDICAL_CLEAN"),
            SciTheme("দুর্যোগ উদ্ধার হেলিকপ্টার", "Rescue Airlift Team", listOf("air rescue", "flood relief", "উদ্ধার হেলিকপ্টার", "ত্রাণ তৎপরতা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HELICOPTER, "BG_FLOOD_STORM"),
            SciTheme("বড় শহর বায়ুদূষণ মিটার", "Air Quality Index", listOf("aqi index", "air pollution", "বায়ুদূষণ", "একিউআই মিটার"), StickerCategory.CITY_ROAD, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_CITY_SUNSET"),
            SciTheme("মেট্রোরেল ও হাইওয়ে ট্রাফিক", "Metro Transit Route", listOf("metro line", "rapid transit", "মেট্রোরেল", "দ্রুতযান রুট"), StickerCategory.CITY_ROAD, AnimatedStickerKind.MAP_PIN_ROUTE, "BG_HIGHWAY_NIGHT"),
            SciTheme("আন্তর্জাতিক বিমানবন্দর ফ্লাইট", "Global Flight Radar", listOf("flight radar", "airport hub", "বিমানবন্দর", "ফ্লাইট রাডার"), StickerCategory.AIR_SKY, AnimatedStickerKind.AIRPLANE, "BG_NIGHT_BORDER_PATROL"),
            SciTheme("নৌযান ও স্টিমার যাত্রা", "River Launch Safety", listOf("ferry route", "river boat", "লঞ্চ যাত্রা", "নৌপথ নিরাপত্তা"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_LAUNCH, "BG_RIVER_PADMA"),
            SciTheme("বৈজ্ঞানিক ল্যাব মাইক্রোস্কোপ", "Microscope Lab Inspect", listOf("lab microscope", "cell inspect", "ল্যাব পরীক্ষা", "অণুবীক্ষণ যন্ত্র"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_MEDICAL_CLEAN"),
            SciTheme("বিশ্ব আবহাওয়া লাইভ স্যাটেলাইট", "Live Weather Satellite", listOf("live forecast", "storm live", "আবহাওয়া লাইভ", "ঝড়ের পূর্বাভাস"), StickerCategory.WATER_SKY, AnimatedStickerKind.LIVE_STREAM_PULSE, "BG_CYCLONE_EYE"),
            SciTheme("বয়স ও বছর টাইম ক্যালেন্ডার", "Annual Climate Record", listOf("annual record", "year chart", "বার্ষিক রেকর্ড", "শতাব্দী তাপ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_TIME_VORTEX"),
            SciTheme("বিজ্ঞানী ও গবেষক উক্তি", "Scientist Statement", listOf("research quote", "scholar note", "বিজ্ঞানীর উক্তি", "গবেষণা মন্তব্য"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DOC_ARCHIVE_ROYAL"),
            SciTheme("শ্রেষ্ঠ খেলোয়াড় ভিআইপি ব্যাজ", "MVP Gold Crown", listOf("mvp crown", "player of match", "সেরা খেলোয়াড়", "এমভিপি মুকুট"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.GOLD_CROWN_VIP, "BG_SPORTS_ARENA"),
            SciTheme("স্পোর্টস প্রিমিয়াম স্পটলাইট", "Stadium Floodlight", listOf("night match", "stadium light", "ফ্লাডলাইট", "নাইট ম্যাচ"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_CINEMA_NOIR_SPOTLIGHT"),
            SciTheme("ম্যারাথন ও রেস স্টপওয়াচ", "Sprint Timing Watch", listOf("world record", "lap timer", "বিশ্বরেকর্ড সময়", "স্প্রিন্ট টাইমার"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_SPORTS_ARENA"),
            SciTheme("স্বাস্থ্য সুরক্ষা চেকলিস্ট", "Medical Safety Guide", listOf("health tips", "doctor checklist", "স্বাস্থ্য টিপস", "চিকিৎসা তালিকা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.CHECKLIST_PILLS, "BG_MEDICAL_CLEAN"),
            SciTheme("গবেষণা ডাটা টেবিল", "Clinical Data Table", listOf("study table", "health stats", "গবেষণা সারণি", "স্বাস্থ্য তথ্য"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_INFO_CLEAN_SLATE"),
            SciTheme("রিসার্চ তুলনা চার্ট", "Before After Science", listOf("trial compare", "placebo test", "পরীক্ষা তুলনা", "ফলাফল পার্থক্য"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_GLASS_NAVY_RAYS"),
            SciTheme("বিশ্ব স্বাস্থ্য সতর্কতা ঘণ্টা", "Health Advisory Bell", listOf("health alert", "who warning", "স্বাস্থ্য সতর্কতা", "জরুরি বিজ্ঞপ্তি"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_BREAKING_RED"),
            SciTheme("ডাটাবেস জিন সিকোয়েন্স", "Genomic Server Cluster", listOf("gene server", "bio data", "জিন ডাটাবেস", "বায়ো সার্ভার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_DATA_MATRIX_DARK"),
            SciTheme("ল্যাব ডাউনলোড রিপোর্ট", "Test Report Progress", listOf("lab result", "scan progress", "টেস্ট রিপোর্ট", "স্ক্যান প্রোগ্রেস"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_MEDICAL_CLEAN"),
            SciTheme("মাদক ও ধূমপান নিষিদ্ধ সিল", "Banned Substance X", listOf("banned drug", "doping fail", "নিষিদ্ধ দ্রব্য", "ডোপিং ব্যান"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.STAMP_REJECT_X, "BG_BREAKING_RED"),
            SciTheme("অ্যান্টিবায়োটিক সতর্কতা", "Medical Caution Symbol", listOf("rx caution", "health warning", "ওষুধ সতর্কতা", "চিকিৎসা চিহ্ন"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.SYMBOL_BADGE, "BG_MEDICAL_CLEAN"),
            SciTheme("গুগল সার্চ স্বাস্থ্য তথ্য", "Medical Fact Browser", listOf("health wiki", "symptom search", "তথ্য অনুসন্ধান", "মেডিকেল সার্চ"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_INFO_CLEAN_SLATE"),
            SciTheme("উপগ্রহ আবহাওয়া ধাপ", "Storm Tracking Phase", listOf("storm phase", "cyclone step", "ঝড়ের ধাপ", "সতর্ক সংকেত"), StickerCategory.WATER_SKY, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_CYCLONE_EYE"),
            SciTheme("সুনামি ও জলোচ্ছ্বাস রিং", "Tsunami Wave Pulse", listOf("tidal surge", "ocean pulse", "জলোচ্ছ্বাস", "সাগরের ঢেউ"), StickerCategory.WATER_SKY, AnimatedStickerKind.NEON_RING_PULSE, "BG_WATER_OCEAN"),
            SciTheme("পডকাস্ট ডক্টর টক", "Doctor Podcast Talk", listOf("medical talk", "health podcast", "স্বাস্থ্য আড্ডা", "ডক্টর পডকাস্ট"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_PODCAST_STUDIO_NEON"),
            SciTheme("পরিবেশ ও নদী বাঁচাও", "Save Rivers Diplomacy", listOf("save rivers", "clean earth", "নদী বাঁচাও", "পরিবেশ রক্ষা"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_WATER_OCEAN"),
            SciTheme("ভোরের আবহাওয়া সূর্যোদয়", "Morning Weather Arc", listOf("sunrise forecast", "morning mist", "ভোরের আবহাওয়া", "সকালের কুয়াশা"), StickerCategory.WATER_SKY, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            SciTheme("বৈজ্ঞানিক প্রশ্নবোধক রহস্য", "Science Mystery Why", listOf("mystery why", "unsolved riddle", "বিজ্ঞান রহস্য", "অজানা প্রশ্ন"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_COSMOS_NEBULA"),
            SciTheme("ব্রেকিং ঘূর্ণিঝড় কিউব", "Weather Desk Cube", listOf("weather desk", "storm studio", "আবহাওয়া ডেস্ক", "ঝড় বুলেটিন"), StickerCategory.WATER_SKY, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_FLOOD_STORM"),
            SciTheme("ইতিহাস ঐতিহ্য স্মৃতিস্তম্ভ", "National Heritage Tribute", listOf("monument", "history tribute", "স্মৃতিসৌধ", "জাতীয় ঐতিহ্য"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "BG_MEMORIAL_GOLD"),
            SciTheme("মহাকাশ তারকা ঝিলিক", "Cosmic Star Sparkle", listOf("supernova", "starlight", "সুপারনোভা", "নক্ষত্র আলো"), StickerCategory.AIR_SKY, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_PARTICLE_STARFIELD_2D"),
            SciTheme("সড়ক ও সেতু অবকাঠামো", "Bridge Construction Tech", listOf("mega bridge", "road project", "মেগা সেতু", "সড়ক অবকাঠামো"), StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAD_EXCAVATOR, "BG_CONSTRUCTION"),
            SciTheme("উৎসবের রঙধনু আকাশ", "Rainbow Clear Sky", listOf("clear sky", "rainbow arc", "রংধনু আকাশ", "সোনালি রোদ"), StickerCategory.WATER_SKY, AnimatedStickerKind.RAINBOW_SKY, "BG_SKY_DAYLIGHT"),
            SciTheme("বিশ্ব রাজধানী মানচিত্র পিন", "World Capital Pin", listOf("capital city", "embassy pin", "বিশ্ব রাজধানী", "মানচিত্র পিন"), StickerCategory.GOV_CARD, AnimatedStickerKind.PIN_DROP_MAP, "BG_MAP_TACTICAL")
        ) // 56 themes

        val motions = listOf(
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Float" to "ফ্লোট" to StickerMotion.FLOAT,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Drift" to "ড্রিফট" to StickerMotion.WIGGLE_JELLY,
            "Bounce" to "বাউন্স" to StickerMotion.BOUNCE
        ) // 56 * 8 = 448

        val palettes = listOf(
            0xFF06B6D4L to 0xFF8B5CF6L,
            0xFF38BDF8L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFFF59E0BL to 0xFFE11D48L,
            0xFF8B5CF6L to 0xFFEC4899L,
            0xFF22D3EEL to 0xFFFFFFFFL,
            0xFFFACC15L to 0xFF10B981L,
            0xFFEF4444L to 0xFFFACC15L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "wth30_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "W$num",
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
