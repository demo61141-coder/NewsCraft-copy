package com.example.model

/**
 * Part 22 (424 Entries): 53 x 8 Documentary, Newsroom Cube, Map Pin Drop, Chrono Timer,
 * Geopolitics, Weather, Investigation & Civic Motion Graphics Elements.
 */
object StickerCatalogPart22 {
    private data class DocTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            DocTheme("জিপিএস পিন ড্রপ এলাকা", "GPS Pin Drop Scene", listOf("spot location", "pinpoint area", "ঘটনাস্থল পিন", "এলাকা চিহ্ন"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "BG_MAP_TACTICAL"),
            DocTheme("ব্রডকাস্ট নিউজ কিউব", "Broadcast Ticker Cube", listOf("news desk cube", "studio rotation", "স্টুডিও কিউব", "নিউজ ব্রডকাস্ট"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_STUDIO_DESK"),
            DocTheme("ক্রোমো স্টপওয়াচ সময়", "Chrono Investigation Timer", listOf("response time", "minute by minute", "মিনিটে মিনিটে", "ঘটনার সময়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX"),
            DocTheme("মেগাফোন গণঘোষণা", "Public Alert Megaphone", listOf("public notice", "evacuation call", "মাইকিং ঘোষণা", "জরুরি সতর্ক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_KINETIC_STRIPES_2D"),
            DocTheme("সফল তদন্ত অনুমোদন", "Verified Probe Complete", listOf("probe complete", "report verified", "তদন্ত সম্পন্ন", "সত্য প্রমাণিত"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("সীমান্ত মানচিত্র রুট", "Border Territory Map", listOf("border territory", "checkpoint route", "সীমান্ত রুট", "চেকপোস্ট"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_NIGHT_BORDER_PATROL"),
            DocTheme("এয়ার ডিফেন্স রাডার", "Air Defense Scan", listOf("air defense", "radar lock", "বিমান প্রতিরক্ষা", "রাডার স্ক্যান"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK"),
            DocTheme("ড্রোন আকাশ টহল", "Drone Air Patrol", listOf("border uav", "surveillance drone", "নজরদারি ড্রোন", "আকাশ টহল"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_RADAR_OPS_DARK"),
            DocTheme("সংবাদপত্র কাটিং নথি", "Press Archive Clipping", listOf("press archive", "headline proof", "পত্রিকার কাটিং", "ঐতিহাসিক খবর"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("দ্বিপাক্ষিক মুখোমুখি ম্যাপ", "Bilateral Faceoff Card", listOf("diplomatic standoff", "border tension", "সীমান্ত উত্তেজনা", "কূটনৈতিক মুখোমুখি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_NEWS_CLIPPING_DARK"),
            DocTheme("ন্যায়বিচার ও আদালত", "Justice Court Verdict", listOf("supreme court", "tribunal verdict", "হাইকোর্ট রায়", "ন্যায়বিচার"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            DocTheme("আতশকাঁচ গোপন ক্লু", "Forensic Clue Search", listOf("forensic clue", "evidence inspect", "প্রমাণ অনুসন্ধান", "তথ্য উদঘাটন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("ভোর থেকে রাত টাইমলাইন", "Timeline Day Progression", listOf("chronology", "morning to evening", "সময়রেখা", "দিনের ঘটনাপ্রবাহ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            DocTheme("অফিশিয়াল তথ্য সিল", "Official Gazette Stamp", listOf("official dossier", "press release", "সরকারি বিজ্ঞপ্তি", "অফিশিয়াল তথ্য"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_GLASS_NAVY_RAYS"),
            DocTheme("শান্তি কূটনীতি পায়রা", "Peace Treaty Dove", listOf("ceasefire", "peace talks", "যুদ্ধবিরতি", "শান্তি আলোচনা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_SKY_AURORA"),
            DocTheme("জাতীয় পতাকা সম্মাননা", "State Honor Flag", listOf("national pride", "state ceremony", "জাতীয় সম্মান", "পতাকা সালাম"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SUMMIT_FLAG, "BG_PATRIOT_SUMMIT"),
            DocTheme("সেনা ও নিরাপত্তা টহল", "Armed Patrol Unit", listOf("joint patrol", "special force", "যৌথ বাহিনী", "টহল অভিযান"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "BG_MILITARY_GRID"),
            DocTheme("অতর্কিত হামলা সতর্কতা", "Ambush Threat Signal", listOf("ambush threat", "terror alert", "অতর্কিত হামলা", "নিরাপত্তা ঝুঁকি"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBUSH_RADAR, "BG_AMBUSH_FOREST"),
            DocTheme("শহীদ স্মরণে শ্রদ্ধা", "Memorial Candlelight", listOf("tribute memorial", "martyrs honor", "শ্রদ্ধাঞ্জলি", "শহীদ স্মরণ"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "BG_MEMORIAL_GOLD"),
            DocTheme("সড়ক ও সেতু প্রকল্প", "Infrastructure Bridge Work", listOf("highway project", "mega bridge", "সড়ক প্রকল্প", "উন্নয়ন নির্মাণ"), StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAD_EXCAVATOR, "BG_CONSTRUCTION"),
            DocTheme("জরুরি প্রশ্নবোধক ব্যানার", "Urgent Query Banner", listOf("big question", "public demand", "বড় প্রশ্ন", "জনতার দাবি"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_BREAKING_RED"),
            DocTheme("সুরক্ষা গম্বুজ মিটার", "Defense Shield Dome", listOf("air shield", "safety dome", "নিরাপত্তা বলয়", "প্রতিরক্ষা ঢাল"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_CYBER_BLUE"),
            DocTheme("নাকচ ও বাতিল ফাইল", "Denied & Closed Stamp", listOf("claim denied", "case closed", "আবেদন নাকচ", "তথ্য অজ্ঞাত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "BG_ROAST_FIRE_DARK"),
            DocTheme("দীর্ঘ অপেক্ষা বালিঘড়ি", "Pending Wait Hourglass", listOf("delay justice", "years waiting", "দীর্ঘ অপেক্ষা", "বিচার বিলম্ব"), StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "BG_TIME_VORTEX"),
            DocTheme("ঘূর্ণিঝড় ও দুর্যোগ রাডার", "Cyclone Storm Alert", listOf("cyclone track", "storm signal", "ঘূর্ণিঝড় সংকেত", "দুর্যোগ সতর্কতা"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.STORM_RAIN, "BG_CYCLONE_EYE"),
            DocTheme("বন্যা প্লাবন পরিস্থিতি", "Flood Disaster Map", listOf("flood relief", "river surge", "বন্যা পরিস্থিতি", "পানি বৃদ্ধি"), StickerCategory.WATER_SKY, AnimatedStickerKind.FLOOD_SUBMERGE, "BG_FLOOD_STORM"),
            DocTheme("অগ্নিকাণ্ড ও ফায়ার", "Fire Incident Alert", listOf("factory fire", "blaze report", "ভয়াবহ আগুন", "দমকল উদ্ধার"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.FIRE_FLAME, "BG_BREAKING_RED"),
            DocTheme("চিকিৎসা ও অ্যাম্বুলেন্স", "Emergency Rescue Squad", listOf("medical rescue", "critical care", "জরুরি উদ্ধার", "মেডিকেল টিম"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBULANCE_RESCUE, "BG_HOSPITAL_PULSE"),
            DocTheme("সিসিটিভি প্রমাণ ফুটেজ", "CCTV Evidence Video", listOf("cctv clip", "camera evidence", "সিসিটিভি ফুটেজ", "প্রমাণ ভিডিও"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.CCTV_CAMERA, "BG_CRIME_SIREN"),
            DocTheme("গ্রেপ্তার ও আইন প্রয়োগ", "Arrest Operation Stamp", listOf("police raid", "suspect arrest", "অভিযান গ্রেপ্তার", "আটক অভিযান"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HANDCUFFS_ARREST, "BG_COURT_SLATE"),
            DocTheme("সংবাদ উপস্থাপক ব্রিফিং", "News Anchor Briefing", listOf("studio anchor", "live bulletin", "সংবাদ বুলেটিন", "স্টুডিও রিপোর্ট"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_PRESS_DESK"),
            DocTheme("রিপোর্টারের মাঠ প্রতিবেদন", "Field Reporter Dispatch", listOf("field dispatch", "correspondent", "মাঠ প্রতিবেদন", "সংবাদদাতা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MAN_ANCHOR, "BG_STUDIO_DESK"),
            DocTheme("সংসদ ও নীতিমালা বিল", "Parliament Policy Bill", listOf("cabinet decision", "new act", "মন্ত্রিসভা সিদ্ধান্ত", "সংসদ বিল"), StickerCategory.GOV_CARD, AnimatedStickerKind.GOVERNMENT_PARLIAMENT, "BG_PARLIAMENT_GOLD"),
            DocTheme("নির্বাচন ভোট ও কেন্দ্র", "Election Ballot Count", listOf("election result", "vote count", "ভোট গণনা", "নির্বাচনী কেন্দ্র"), StickerCategory.GOV_CARD, AnimatedStickerKind.VOTE_ELECTION, "BG_GLASS_NAVY_RAYS"),
            DocTheme("ডকুমেন্টারি কোট বক্স", "Historical Quote Box", listOf("historical quote", "witness quote", "সাক্ষীর বক্তব্য", "ঐতিহাসিক উক্তি"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("পরিসংখ্যান ও জরিপ পপ", "Documentary Data Pop", listOf("census data", "death toll", "জনশুমারি তথ্য", "সরকারি হিসাব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_INFO_CLEAN_SLATE"),
            DocTheme("স্পটলাইট মঞ্চ সম্মাননা", "Documentary Spotlight", listOf("hero documentary", "unsung hero", "বীরত্বের গল্প", "স্বীকৃতি স্পটলাইট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("বিস্ময়কর বৈজ্ঞানিক সত্য", "Scientific Fact Brain", listOf("scientific discovery", "brain study", "বৈজ্ঞানিক তথ্য", "গবেষণা সত্য"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_INFO_CLEAN_SLATE"),
            DocTheme("জাতীয় বিমানবন্দর ফ্লাইট", "Aviation Flight Path", listOf("airport corridor", "flight radar", "বিমান চলাচল", "আকাশ রুট"), StickerCategory.AIR_SKY, AnimatedStickerKind.AIRPLANE, "BG_SKY_DAYLIGHT"),
            DocTheme("মেট্রো ও রেলওয়ে সংযোগ", "Metro Rail Network", listOf("rail corridor", "metro route", "রেল সংযোগ", "মেট্রো স্টেশন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.METRO_TRAIN, "BG_HIGHWAY_NIGHT"),
            DocTheme("পদ্মা ও নদী বন্দর", "River Port Terminal", listOf("ferry ghat", "river cargo", "নদী বন্দর", "নৌপথ চলাচল"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_LAUNCH, "BG_RIVER_PADMA"),
            DocTheme("বিদ্যুৎ গ্রিড সাবস্টেশন", "National Grid Power", listOf("power station", "grid supply", "বিদ্যুৎ উৎপাদন", "জাতীয় গ্রিড"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ELECTRIC_POWER, "BG_POWER_GRID"),
            DocTheme("কৃষি ও খাদ্য নিরাপত্তা", "Food Security Crop", listOf("harvest yield", "food supply", "খাদ্য নিরাপত্তা", "কৃষি ফলন"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_CROP, "BG_VILLAGE_DAWN"),
            DocTheme("ধর্মীয় ও সাংস্কৃতিক ঐক্য", "Cultural Heritage Dome", listOf("heritage mosque", "cultural unity", "ঐতিহ্যবাহী মসজিদ", "ধর্মীয় সম্প্রীতি"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.MOSQUE_ISLAMIC, "BG_ISLAMIC_NIGHT"),
            DocTheme("রামাদান ও চাঁদ দেখা", "Crescent Moon Sighting", listOf("moon sighting", "festival date", "চাঁদ দেখা", "উৎসব ঘোষণা"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.CRESCENT_RAMADAN, "BG_ISLAMIC_NIGHT"),
            DocTheme("বিশ্লেষকের ভাবনা চিন্তা", "Analyst Deep Thought", listOf("analyst view", "critical angle", "বিশ্লেষকের মত", "গভীর ভাবনা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_GLASS_NAVY_RAYS"),
            DocTheme("অধ্যায় ও ধাপ টাইটেল", "Documentary Chapter Step", listOf("chapter title", "timeline phase", "অধ্যায় শিরোনাম", "ঘটনা পর্যায়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("নৌবাহিনী সমুদ্র পাহারা", "Naval Sea Watch", listOf("maritime patrol", "bay of bengal", "বঙ্গোপসাগর টহল", "নৌ নিরাপত্তা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.NAVY_WARSHIP, "BG_WATER_OCEAN"),
            DocTheme("ভূমিকম্প ও ফাটল", "Seismic Quake Monitor", listOf("richter scale", "seismic wave", "রিখটার স্কেল", "ভূকম্পন মাত্রা"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.EARTHQUAKE, "BG_CRIME_SIREN"),
            DocTheme("সৌর ও সবুজ জ্বালানি", "Clean Energy Shift", listOf("green energy", "solar farm", "পরিবেশবান্ধব শক্তি", "সৌর প্রকল্প"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.SOLAR_ENERGY, "BG_SKY_DAYLIGHT"),
            DocTheme("জনসমাবেশ ও মতবিনিময়", "Civic Public Rally", listOf("civic rally", "citizen voice", "নাগরিক সমাবেশ", "জনমত গঠন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CROWD_PEOPLE, "BG_PEOPLE_COMMUNITY"),
            DocTheme("স্বাস্থ্য ও টিকাদান", "Public Health Drive", listOf("vaccine campaign", "health awareness", "টিকাদান কর্মসূচি", "স্বাস্থ্য সচেতনতা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MEDICINE_PILL, "BG_MEDICAL_CLEAN"),
            DocTheme("ত্রাণ ও মানবিক সহায়তা", "Humanitarian Aid Drop", listOf("humanitarian", "disaster aid", "মানবিক ত্রাণ", "দুর্যোগ সহায়তা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHARITY_DONATE, "BG_MEMORIAL_GOLD")
        ) // 53 themes

        val motions = listOf(
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Float" to "ফ্লোট" to StickerMotion.FLOAT,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE
        ) // 53 * 8 = 424 items

        val palettes = listOf(
            0xFF38BDF8L to 0xFFFACC15L,
            0xFFE11D48L to 0xFFFFFFFFL,
            0xFFF59E0BL to 0xFF0EA5E9L,
            0xFF10B981L to 0xFFFACC15L,
            0xFF1D4ED8L to 0xFF38BDF8L,
            0xFFD97706L to 0xFFFFFFFFL,
            0xFF06B6D4L to 0xFF10B981L,
            0xFFB91C1CL to 0xFFFDE047L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "doc22_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "D$num",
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
