package com.example.model

/**
 * Part 26 (448 Entries): 56 x 8 Investigative Documentary, Historical Dossiers,
 * Archival Timelines, Geopolitical Briefings & Cinema Chronicle Elements.
 */
object StickerCatalogPart26 {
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
            DocTheme("ঐতিহাসিক মাইলফলক আর্ক", "Historic Milestone Arc", listOf("historic event", "century mark", "ঐতিহাসিক মাইলফলক", "যুগান্তকারী অধ্যায়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL"),
            DocTheme("পুরোনো সংবাদপত্র আর্কাইভ", "Archival Press Clipping", listOf("old newspaper", "press archive", "পুরনো পত্রিকা", "সংবাদ আর্কাইভ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("রহস্যময় অপরাধ তদন্ত", "Criminal Case Investigation", listOf("cold case", "crime probe", "অপরাধ তদন্ত", "রহস্য উদঘাটন"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_CINEMA_NOIR_SPOTLIGHT"),
            DocTheme("গোপন নথি ডিক্লাসিফাইড", "Declassified Intelligence", listOf("declassified", "intel dossier", "গোপন নথি", "গোয়েন্দা ডসিয়ার"), StickerCategory.GOV_CARD, AnimatedStickerKind.DOCUMENT_GAZETTE, "BG_DOC_ARCHIVE_ROYAL"),
            DocTheme("সীমান্ত ভূ-রাজনৈতিক ম্যাপ", "Geopolitical Border Brief", listOf("geopolitics", "borderline map", "ভূরাজনীতি", "সীমান্ত মানচিত্র"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_MAP_TACTICAL"),
            DocTheme("সমরাস্ত্র ও আকাশসীমা টহল", "Airspace Patrol Track", listOf("air patrol", "border sortie", "আকাশ টহল", "সীমান্ত নজরদারি"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_NIGHT_BORDER_PATROL"),
            DocTheme("দ্বিপাক্ষিক সীমান্ত সমীকরণ", "Bilateral Faceoff Split", listOf("diplomatic standoff", "nations split", "দ্বিপাক্ষিক সমীকরণ", "সীমান্ত মুখোমুখি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_BORDER_RADAR"),
            DocTheme("গভীর রাতের সীমান্ত অ্যামবুশ", "Midnight Ambush Alert", listOf("midnight ambush", "covert raid", "রাতের অ্যামবুশ", "অতর্কিত অভিযান"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBUSH_RADAR, "BG_AMBUSH_FOREST"),
            DocTheme("শহীদ স্মরণে মোমবাতি", "Martyr Candle Vigil", listOf("candle vigil", "solemn tribute", "মোমবাতি প্রজ্বলন", "বীর শহীদ স্মরণ"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "BG_MEMORIAL_GOLD"),
            DocTheme("ভোর থেকে সন্ধ্যা টাইমলাইন", "Dawn to Dusk Chronicle", listOf("daylong event", "sun progression", "সকাল থেকে সন্ধ্যা", "দিনের ঘটনাপ্রবাহ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            DocTheme("সুপ্রিম কোর্ট বিচারালয়", "High Court Verdict", listOf("court verdict", "judicial bench", "হাইকোর্ট রায়", "বিচারিক প্যানেল"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            DocTheme("ডকুমেন্টারি বর্ণনাকারী ভয়েস", "Narrator Desk Voice", listOf("doc narrator", "story voiceover", "বর্ণনাকারী কণ্ঠ", "ডকুমেন্টারি ভয়েস"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_CINEMA_NOIR_SPOTLIGHT"),
            DocTheme("সিনেমা শুটিং ক্ল্যাপার", "Documentary Scene Take", listOf("doc scene", "film take", "ডকু সিন", "দৃশ্য গ্রহণ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "BG_CINEMA_NOIR_SPOTLIGHT"),
            DocTheme("প্রত্নতত্ত্ব ও সময়ের বালি", "Archaeology Sand Glass", listOf("ancient era", "time passage", "প্রাচীন যুগ", "সময় প্রবাহ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("যুদ্ধের টাইম মেশিন রিওয়াইন্ড", "Historical Rewind Portal", listOf("flashback", "history rewind", "ফ্ল্যাশব্যাক", "অতীত ফিরে দেখা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "BG_TIME_VORTEX"),
            DocTheme("বিশ্লেষকের গভীর প্রশ্ন", "Investigative Why Bubble", listOf("unanswered why", "deep question", "অমীমাংসিত প্রশ্ন", "বিশ্লেষক ভাবনা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_NEWS_CLIPPING_DARK"),
            DocTheme("অফিশিয়াল ফ্যাক্ট-চেক সিল", "Verified Fact Table", listOf("fact verification", "desk report", "তথ্য যাচাই", "অফিশিয়াল প্রতিবেদন"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_DOC_ARCHIVE_ROYAL"),
            DocTheme("অস্বীকৃতি ও বাতিল সিল", "Official Denial Stamp", listOf("denied claim", "rejected rumor", "অস্বীকৃত দাবি", "বাতিল ঘোষণা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "BG_BREAKING_RED"),
            DocTheme("অবকাঠামো মেগা প্রজেক্ট", "Megaproject Construction", listOf("bridge highway", "mega work", "মেগা প্রকল্প", "সড়ক অবকাঠামো"), StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAD_EXCAVATOR, "BG_CONSTRUCTION"),
            DocTheme("কূটনৈতিক শান্তি দৌত্য", "Diplomatic Peace Envoy", listOf("peace envoy", "summit talks", "শান্তি দূত", "বৈঠক সংলাপ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_GLASS_NAVY_RAYS"),
            DocTheme("রাষ্ট্রীয় পতাকা শ্রদ্ধা", "State Honor Flag", listOf("state ceremony", "national anthem", "রাষ্ট্রীয় অনুষ্ঠান", "জাতীয় পতাকা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SUMMIT_FLAG, "BG_PATRIOT_SUMMIT"),
            DocTheme("পাহাড়ি সীমান্ত রুট পিন", "Mountain Route GPS", listOf("hill tracks", "route gps", "পার্বত্য পথ", "রুট লোকেশন"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "BG_HILLS_MIST"),
            DocTheme("সাইবার ফরেনসিক সিসিটিভি", "Forensic CCTV Replay", listOf("cctv evidence", "camera footage", "সিসিটিভি প্রমাণ", "ভিডিও ফুটেজ"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.CCTV_CAMERA, "BG_CRIME_SIREN"),
            DocTheme("অপরাধী গ্রেপ্তার পরোয়ানা", "Arrest Warrant Executed", listOf("detained suspect", "police custody", "গ্রেপ্তার অভিযান", "পুলিশ হেফাজত"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HANDCUFFS_ARREST, "BG_CRIME_SIREN"),
            DocTheme("উদ্ধারকারী হেলিকপ্টার", "Search & Rescue Chopper", listOf("airlift rescue", "emergency heli", "এয়ারলিফট উদ্ধার", "জরুরি হেলিকপ্টার"), StickerCategory.AIR_SKY, AnimatedStickerKind.HELICOPTER, "BG_SEARCHLIGHT"),
            DocTheme("সশস্ত্র কমান্ডো কলাম", "Tactical Troop Patrol", listOf("armed convoy", "border patrol", "সশস্ত্র কনভয়", "সীমান্ত পাহারা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "BG_MILITARY_GRID"),
            DocTheme("যুদ্ধজাহাজ সমুদ্র প্রহরা", "Maritime Defense Fleet", listOf("naval fleet", "sea patrol", "নৌবহর প্রহরা", "সমুদ্রসীমা রক্ষা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.NAVY_WARSHIP, "BG_ARMY_NAVY"),
            DocTheme("ট্যাংক ও সাঁজোয়া বহর", "Armored Division Move", listOf("armored tank", "ground force", "সাঁজোয়া বহর", "স্থলবাহিনী"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.ARMY_TANK, "BG_MILITARY_GRID"),
            DocTheme("আকাশ প্রতিরক্ষা রাডার স্ক্যান", "360 Defense Radar Lock", listOf("radar intercept", "air shield", "রাডার ইন্টারসেপ্ট", "আকাশ সুরক্ষা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK"),
            DocTheme("সার্বভৌমত্ব জরুরি ব্যানার", "National Sovereignty Alert", listOf("sovereign border", "red line", "জাতীয় সার্বভৌমত্ব", "সীমানা রক্ষা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_BREAKING_RED"),
            DocTheme("চূড়ান্ত নিরাপত্তা বলয়", "Security Shield Dome", listOf("security perimeter", "safe zone", "নিরাপত্তা বলয়", "সুরক্ষিত অঞ্চল"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_MILITARY_GRID"),
            DocTheme("বিশেষ উক্তি হাইলাইট", "Archival Witness Quote", listOf("eyewitness quote", "testimony", "প্রত্যক্ষদর্শী উক্তি", "সাক্ষ্য কার্ড"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("শোকাহত পরিবারের চিত্র", "Bereaved Family Story", listOf("family grief", "human story", "মানবিক গল্প", "স্বজনদের আহাজারি"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.FAMILY_GROUP, "BG_MEMORIAL_GOLD"),
            DocTheme("অসহায় জনগণের ভিড়", "Public Gathering Crowd", listOf("civic march", "crowd gathering", "নাগরিক সমাবেশ", "জনসাধারণ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CROWD_PEOPLE, "BG_PEOPLE_COMMUNITY"),
            DocTheme("অগ্নিকাণ্ড ও ভস্মীভূত দৃশ্য", "Inferno Fire Incident", listOf("factory fire", "blaze scene", "ভয়াবহ অগ্নিকাণ্ড", "আগুনের ঘটনা"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.FIRE_FLAME, "BG_ROAST_FIRE_DARK"),
            DocTheme("বিস্ফোরণ আঘাত শকওয়েভ", "Blast Impact Shockwave", listOf("bomb shockwave", "detonation", "বোমা বিস্ফোরণ", "বিস্ফোরণ আঘাত"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.EXPLOSION, "BG_AMBUSH_FOREST"),
            DocTheme("মহাসড়ক দুর্ঘটনা রিপোর্ট", "Highway Collision Report", listOf("road mishap", "fatal crash", "সড়ক দুর্ঘটনা", "মহাসড়কে সংঘর্ষ"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.ACCIDENT_CRASH, "BG_HIGHWAY_NIGHT"),
            DocTheme("জরুরি অ্যাম্বুলেন্স সাইরেন", "Emergency Medical Transport", listOf("ambulance siren", "icu transfer", "অ্যাম্বুলেন্স সেবা", "জরুরি স্থানান্তর"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBULANCE_RESCUE, "BG_HOSPITAL_PULSE"),
            DocTheme("হাসপাতাল ইনটেনসিভ কেয়ার", "Hospital Emergency Ward", listOf("emergency ward", "trauma unit", "জরুরি ওয়ার্ড", "হাসপাতাল চিকিৎসা"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOSPITAL, "BG_MEDICAL_CLEAN"),
            DocTheme("মেডিকেল চিকিৎসক টিম", "Field Medical Team", listOf("rescue doctor", "relief medic", "চিকিৎসক দল", "স্বাস্থ্য সেবা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DOCTOR_NURSE, "BG_MEDICAL_CLEAN"),
            DocTheme("বন্যা ও নদীভাঙন পরিস্থিতি", "River Erosion & Flood", listOf("riverbank erosion", "monsoon flood", "নদীভাঙন", "বর্ষার প্লাবন"), StickerCategory.WATER_SKY, AnimatedStickerKind.FLOOD_SUBMERGE, "BG_FLOOD_STORM"),
            DocTheme("পদ্মা সেতু ও যোগাযোগ", "National Bridge Span", listOf("rail bridge", "mega bridge", "রেল সেতু", "বৃহৎ সেতু"), StickerCategory.CITY_ROAD, AnimatedStickerKind.BRIDGE_ARCH, "BG_RIVER_PADMA"),
            DocTheme("রাতের ঘূর্ণিঝড় ও বজ্রপাত", "Night Cyclone & Thunder", listOf("super cyclone", "lightning storm", "কালবৈশাখী ঝড়", "বজ্রপাত সতর্কতা"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.STORM_RAIN, "BG_CYCLONE_EYE"),
            DocTheme("ডপলার ঝড়ের গতিপথ", "Storm Path Doppler", listOf("storm eye", "coastal track", "ঝড়ের গতিপথ", "উপকূলীয় সতর্কতা"), StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "BG_CYCLONE_EYE"),
            DocTheme("বৈশ্বিক ৩ডি মানচিত্র", "Global Briefing Globe", listOf("world briefing", "global crisis", "বিশ্ব পরিস্থিতি", "আন্তর্জাতিক চিত্র"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            DocTheme("হৃদয়বিদারক বিচ্ছেদ ও টুইস্ট", "Tragic Plot Twist", listOf("tragic twist", "shocking turn", "মর্মান্তিক মোড়", "নাটকীয় পরিবর্তন"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_DOC_ARCHIVE_SEPIA"),
            DocTheme("জনমত ও নাগরিক প্রতিক্রিয়া", "Citizen Debate Comment", listOf("public voice", "civic debate", "নাগরিক মতামত", "জনপ্রতিক্রিয়া"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_PEOPLE_COMMUNITY"),
            DocTheme("উপস্থাপক বিশেষ প্রতিবেদন", "Special Anchor Desk", listOf("special report", "anchor desk", "বিশেষ প্রতিবেদন", "সংবাদ উপস্থাপনা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_PRESS_DESK"),
            DocTheme("বাস্তবতা বনাম গুজব তুলনা", "Rumors vs Reality Card", listOf("myth vs truth", "fact check", "গুজব বনাম সত্য", "তথ্য তুলনা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_INFO_CLEAN_SLATE"),
            DocTheme("বর্ষপঞ্জি ও তারিখ ঘোষণা", "Historic Date Stamp", listOf("date stamp", "anniversary day", "ঐতিহাসিক তারিখ", "ঘটনার দিন"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_DOC_ARCHIVE_ROYAL"),
            DocTheme("অধ্যায় ১-২-৩ ডকুমেন্টারি", "Documentary Chapter Pill", listOf("chapter badge", "episode step", "অধ্যায় নম্বর", "পর্ব ধাপ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_DOC_ARCHIVE_ROYAL"),
            DocTheme("ব্রেকিং নিউজ ক্রাইম সিন", "Crime Scene Siren", listOf("crime scene", "red alert", "অপরাধ ঘটনাস্থল", "রেড অ্যালার্ট"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_CRIME_SIREN"),
            DocTheme("অস্ত্র ও ছিনতাই ঘটনা", "Armed Robbery Scene", listOf("street mugging", "armed threat", "সশস্ত্র ছিনতাই", "ধারালো অস্ত্র"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.KNIFE_DAGGER, "BG_BRAWL_IMPACT"),
            DocTheme("সন্ত্রাসী ও চাঁদাবাজি চক্র", "Syndicate Extortion Ring", listOf("crime syndicate", "extortion gang", "অপরাধ সিন্ডিকেট", "চাঁদাবাজ চক্র"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER, "BG_BREAKING_RED"),
            DocTheme("গোপন মুখোশধারী চোর", "Masked Intruder Alert", listOf("masked burglar", "night heist", "মুখোশধারী ডাকাত", "রাতের চুরি"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.THIEF_MASKED, "BG_CRIME_SIREN"),
            DocTheme("রাষ্ট্রীয় সম্মাননা পদক", "National Bravery Medal", listOf("bravery medal", "state award", "বীরত্ব পদক", "সাহসিকতা পুরস্কার"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "BG_MEMORIAL_GOLD")
        ) // 56 themes

        val motions = listOf(
            "Float" to "ফ্লোট" to StickerMotion.FLOAT,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Shake" to "শেক" to StickerMotion.SHAKE
        ) // 56 * 8 = 448 items

        val palettes = listOf(
            0xFFF59E0BL to 0xFFE11D48L,
            0xFF38BDF8L to 0xFFFACC15L,
            0xFF10B981L to 0xFFF59E0BL,
            0xFFE11D48L to 0xFFFFFFFFL,
            0xFFFACC15L to 0xFF38BDF8L,
            0xFF8B5CF6L to 0xFFF59E0BL,
            0xFF06B6D4L to 0xFF10B981L,
            0xFFF97316L to 0xFFFFFFFFL
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "doc26_$num",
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
