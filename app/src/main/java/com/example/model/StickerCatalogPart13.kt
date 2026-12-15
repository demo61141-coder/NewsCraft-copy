package com.example.model

/**
 * Part 13 (436 Entries): Geopolitics, Airspace, Drone Incursion, Border Radar & Defense Motion Pack.
 * Inspired by animated airspace & defense explainer reels + 4 new motion backdrops.
 */
object StickerCatalogPart13 {
    private data class GeoTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val curated = listOf(
            sEntry("geo13_drone_fleet", "Airspace Drone Fleet", "আকাশসীমায় ড্রোন বহর", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_BORDER_FLEET, "UAV", 0xFF38BDF8, 0xFFEF4444, sceneBgTheme = "BG_NIGHT_BORDER_PATROL", keywords = listOf("drone fleet", "airspace drone", "uav", "আকাশসীমা", "আকাশসীমায়", "ড্রোন বহর", "চালকবিহীন")),
            sEntry("geo13_border_map", "Country Border Map", "বাংলাদেশ সীমান্ত মানচিত্র", StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "MAP", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_NIGHT_BORDER_PATROL", keywords = listOf("country map", "bangladesh", "west border", "borderline", "বাংলাদেশ", "পশ্চিম", "সীমানা", "বর্ডারলাইন", "বাংলাদেশ মানচিত্র")),
            sEntry("geo13_defense_radar", "Air Defense Sweep Radar", "এয়ার ডিফেন্স রাডার", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "RADAR", 0xFF10B981, 0xFFEF4444, sceneBgTheme = "BG_RADAR_OPS_DARK", keywords = listOf("air defense", "radar sweep", "রাডার", "রাডারে", "এয়ার ডিফেন্স রাডার", "বিমান প্রতিরক্ষা", "নজরদারি রাডার")),
            sEntry("geo13_dawn_noon", "Dawn to Noon Timeline", "ভোর থেকে দুপুর সময়রেখা", StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "SUN", 0xFFF59E0B, 0xFFFACC15, sceneBgTheme = "BG_SUNRISE_HORIZON_VILLAGE", keywords = listOf("dawn", "noon", "morning to noon", "সকাল থেকে", "ভোর থেকে", "দুপুর পর্যন্ত")),
            sEntry("geo13_thought_why", "Analyst Question Bubble", "চিন্তা ও প্রশ্নবোধক", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "WHY?", 0xFF38BDF8, 0xFFE11D48, sceneBgTheme = "BG_SUNRISE_HORIZON_VILLAGE", keywords = listOf("why question", "thought bubble", "কেন প্রশ্ন", "চিন্তা", "প্রশ্নবোধক")),
            sEntry("geo13_magnify_probe", "Magnifying Lens Search", "আতশকাঁচ ও অনুসন্ধান", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "FIND", 0xFF0EA5E9, 0xFFFACC15, sceneBgTheme = "BG_RADAR_OPS_DARK", keywords = listOf("magnifying", "inspect", "আতশকাঁচ", "খুঁজছে", "অনুসন্ধান")),
            sEntry("geo13_info_stamp", "ISPR Official Stamp Card", "আইএসপিআর তথ্য ও সিল", StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "ISPR", 0xFF1E3A8A, 0xFFEF4444, sceneBgTheme = "BG_GLASS_NAVY_RAYS", keywords = listOf("ispr", "official report", "unconfirmed", "আইএসপিআর", "তথ্যকার্ড", "জানা যায়নি")),
            sEntry("geo13_security_gauge", "Security Defense Dome", "নিরাপত্তা মিটার ও ঢাল", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "SHIELD", 0xFF10B981, 0xFFF59E0B, sceneBgTheme = "BG_RADAR_OPS_DARK", keywords = listOf("security gauge", "defense dome", "নিরাপত্তা মিটার", "আকাশ প্রতিরক্ষা", "সুরক্ষা বলয়")),
            sEntry("geo13_peace_dove", "Peace Dove Diplomacy", "শান্তির পায়রা ও কূটনীতি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "PEACE", 0xFF10B981, 0xFFFFFFFF, sceneBgTheme = "BG_COSMOS_NEBULA", keywords = listOf("peace", "dove", "diplomacy", "শান্তি", "পায়রা", "কূটনীতি", "বন্ধুত্ব", "সংঘাত নয়")),
            sEntry("geo13_urgent_sovereign", "No Compromise Banner", "কোনো আপস নয় ব্যানার", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "ALERT", 0xFFE11D48, 0xFFFACC15, sceneBgTheme = "BG_NEWS_CLIPPING_DARK", keywords = listOf("sovereignty", "no compromise", "সার্বভৌমত্ব", "কোনো আপস", "আপস নয়")),
            sEntry("geo13_news_clipping", "3D News Clipping Card", "পত্রিকার পাতা ও শিরোনাম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "PRESS", 0xFFEF4444, 0xFFFFFFFF, sceneBgTheme = "BG_NEWS_CLIPPING_DARK", keywords = listOf("newspaper", "clipping", "পাহাড় অশান্ত", "সংবাদপত্র", "কাটিং", "পত্রিকার পাতা")),
            sEntry("geo13_split_faceoff", "Two Nations Split Faceoff", "দুই দেশের ভূরাজনীতি", StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "GEO", 0xFF065F46, 0xFFDC2626, sceneBgTheme = "BG_NEWS_CLIPPING_DARK", keywords = listOf("faceoff", "geopolitics", "bilateral", "মুখোমুখি", "ভূরাজনীতি", "দ্বিপাক্ষিক")),

            bgEntry("bgg_night_border", "Night Border Patrol BG", "রাতের সীমান্ত আকাশ", AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_NIGHT_BORDER_PATROL", 0xFF08101E, 0xFFFACC15, listOf("night border", "crescent moon", "রাতের সীমান্ত", "চাঁদ")),
            bgEntry("bgg_sunrise_village", "Dawn Horizon Village BG", "ভোরের দিগন্ত ব্যাকগ্রাউন্ড", AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE", 0xFF481C24, 0xFFF59E0B, listOf("sunrise", "dawn horizon", "সূর্যোদয়", "ভোর")),
            bgEntry("bgg_radar_ops", "Tactical Radar Ops BG", "রাডার কন্ট্রোল রুম", AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK", 0xFF051814, 0xFF22C55E, listOf("radar ops", "air defense bg", "রাডার রুম")),
            bgEntry("bgg_news_clip", "Dark Newsreel Clipping BG", "ডার্ক নিউজরিল ব্যাকগ্রাউন্ড", AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK", 0xFF220810, 0xFFE11D48, listOf("newsreel bg", "crimson dark", "নিউজরিল"))
        )

        val themes = listOf(
            GeoTheme("আকাশসীমা লঙ্ঘন", "Airspace Violation", listOf("airspace", "violation", "আকাশসীমা", "লঙ্ঘন"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("নজরদারি ড্রোন বহর", "Surveillance UAV Swarm", listOf("uav", "swarm", "ড্রোন", "নজরদারি"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_RADAR_OPS_DARK"),
            GeoTheme("চালকবিহীন বিমান", "Unmanned Aircraft", listOf("unmanned", "pilotless", "চালকবিহীন", "পাইলট"), StickerCategory.AIR_SKY, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("খুলনা-সাতক্ষীরা সীমান্ত", "Southwest Border Zone", listOf("satkhira", "khulna", "jessore", "সাতক্ষীরা", "যশোর", "খুলনা"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("রাজশাহী-চাঁপাইনবাবগঞ্জ", "Northwest River Border", listOf("rajshahi", "chapai", "রাজশাহী", "চাঁপাইনবাবগঞ্জ"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_MAP_TACTICAL"),
            GeoTheme("সিলেট-তামাবিল সীমান্ত", "Northeast Hill Border", listOf("sylhet", "tamabil", "সিলেট", "তামাবিল", "সুনামগঞ্জ"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_HILLS_MIST"),
            GeoTheme("টেকনাফ-মিয়ানমার সীমানা", "Southeast Coast Border", listOf("teknaf", "naikhongchhari", "টেকনাফ", "নাইক্ষ্যংছড়ি", "মিয়ানমার"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_AMBUSH_FOREST"),
            GeoTheme("বর্ডার চেকপোস্ট অ্যালার্ট", "Border Checkpoint Alert", listOf("checkpoint", "outpost", "চেকপোস্ট", "ফাঁড়ি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_MILITARY_GRID"),
            GeoTheme("রাডার স্ক্যানিং সিস্টেম", "Polar Radar Scanning", listOf("radar", "scanning", "রাডার", "স্ক্যানিং"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK"),
            GeoTheme("টার্গেট ট্র্যাকিং লক", "Target Track Lock", listOf("tracking", "target lock", "ট্র্যাকিং", "চিহ্নিত"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_BORDER_RADAR"),
            GeoTheme("এয়ার ডিফেন্স মিসাইল", "Air Defense Battery", listOf("air defense", "interceptor", "প্রতিরক্ষা ব্যবস্থা", "ইন্টারসেপ্টর"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_RADAR_OPS_DARK"),
            GeoTheme("সুরক্ষা বলয় ঢাল", "Airspace Dome Shield", listOf("airshield", "dome", "সুরক্ষা বলয়", "ঢাল"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_MILITARY_GRID"),
            GeoTheme("নিরাপত্তা ঝুঁকি মিটার", "Security Threat Gauge", listOf("threat level", "risk meter", "ঝুঁকি মিটার", "নিরাপত্তা স্তর"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_RADAR_OPS_DARK"),
            GeoTheme("ভোর থেকে দুপুর গতিপথ", "Dawn to Noon Flight", listOf("dawn", "morning", "ভোর", "সকাল", "দুপুর"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            GeoTheme("রাতের টহল কালপঞ্জি", "Night Patrol Hours", listOf("midnight", "night patrol", "মাঝরাত", "রাতের প্রহর"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("সন্ধ্যা থেকে ভোর", "Dusk Till Dawn Watch", listOf("dusk", "overnight", "সন্ধ্যা", "সারারাত"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            GeoTheme("আইএসপিআর বিবৃতি", "ISPR Official Briefing", listOf("ispr", "press release", "আইএসপিআর", "সংবাদ বিজ্ঞপ্তি"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_GLASS_NAVY_RAYS"),
            GeoTheme("অনিশ্চিত প্রতিবেদন", "Unconfirmed Inquiry Stamp", listOf("unconfirmed", "pending", "জানা যায়নি", "অনিশ্চিত"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_COURT_SLATE"),
            GeoTheme("গোপন ফাইল নথি", "Classified Dossier", listOf("classified", "dossier", "গোপন নথি", "ফাইল"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("তথ্য যাচাই প্রতিবেদন", "Fact Verification Table", listOf("verification", "fact check", "তথ্য যাচাই", "প্রতিবেদন"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_DATA_MATRIX_DARK"),
            GeoTheme("আতশকাঁচ অনুসন্ধান", "Forensic Lens Probe", listOf("forensic", "probe", "অনুসন্ধান", "আতশকাঁচ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_RADAR_OPS_DARK"),
            GeoTheme("প্রমাণ খোঁজা হচ্ছে", "Searching For Clues", listOf("clues", "evidence", "আলামত", "খোঁজ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_SEARCHLIGHT"),
            GeoTheme("বিশ্লেষকের প্রশ্ন", "Analyst Wonder Bubble", listOf("wonder", "doubt", "বিশ্লেষক", "সংশয়"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_SUNRISE_HORIZON_VILLAGE"),
            GeoTheme("জনমনে প্রশ্ন কেন?", "Public Why Question", listOf("public question", "why happened", "জনমনে প্রশ্ন", "কেন এমন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_PEOPLE_COMMUNITY"),
            GeoTheme("শান্তির পায়রা বার্তা", "Peace Envoy Dove", listOf("peace", "envoy", "শান্তি", "পায়রা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_SKY_DAYLIGHT"),
            GeoTheme("সংঘাত নয় সমঝোতা", "Dialogue Over Conflict", listOf("dialogue", "harmony", "সমঝোতা", "সংঘাত নয়"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_COSMOS_NEBULA"),
            GeoTheme("সার্বভৌমত্বের অঙ্গীকার", "Sovereignty Pledge", listOf("sovereignty", "integrity", "সার্বভৌমত্ব", "অখণ্ডতা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("কোনো আপস নয় সতর্কতা", "Zero Compromise Alert", listOf("no compromise", "firm stand", "কোনো আপস", "আপস নয়"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_BREAKING_RED"),
            GeoTheme("সংবাদপত্রের অস্থির পাতা", "Newsroom Clipping Reel", listOf("newspaper", "clipping", "সংবাদপত্র", "পত্রিকার কাটিং"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("পাহাড়ের পরিস্থিতি রিপোর্ট", "Hill Tracts Report Card", listOf("পাহাড় অশান্ত", "পার্বত্য", "পাহাড়ি", "hill tracts"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_HILLS_MIST"),
            GeoTheme("দ্বিপাক্ষিক মুখোমুখি", "Bilateral Faceoff Split", listOf("bilateral", "faceoff", "দ্বিপাক্ষিক", "মুখোমুখি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("দক্ষিণ এশিয়া ভূরাজনীতি", "South Asia Geopolitics", listOf("south asia", "geopolitics", "দক্ষিণ এশিয়া", "ভূরাজনীতি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_MAP_TACTICAL"),
            GeoTheme("রাতে গ্রামের আলো", "Night Village Watch", listOf("village night", "rural border", "রাতের গ্রাম", "সীমান্ত গ্রাম"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.VILLAGE_HUT, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("রাডার এন্টেনা টাওয়ার", "Border Telecom Tower", listOf("antenna", "tower", "টাওয়ার", "সিগন্যাল"), StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "BG_RADAR_OPS_DARK"),
            GeoTheme("জিপিএস কোঅর্ডিনেট", "GPS Waypoint Lock", listOf("coordinate", "latitude", "জিপিএস", "অবস্থান"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "BG_MAP_TACTICAL"),
            GeoTheme("হেলিকপ্টার আকাশ টহল", "Chopper Air Patrol", listOf("air patrol", "chopper", "হেলিকপ্টার টহল", "আকাশ টহল"), StickerCategory.AIR_SKY, AnimatedStickerKind.HELICOPTER, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("সীমান্ত প্রহরী জওয়ান", "Border Sentinel Squad", listOf("sentinel", "border guard", "সীমান্ত প্রহরী", "টহল দল"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "BG_MILITARY_GRID"),
            GeoTheme("নৌ-সীমানা নজরদারি", "Maritime Border Watch", listOf("maritime", "coast guard", "নৌ-সীমানা", "কোস্টগার্ড"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.NAVY_WARSHIP, "BG_WATER_OCEAN"),
            GeoTheme("জরুরি রেড অ্যালার্ট", "High Alert Beacon", listOf("red alert", "high alert", "রেড অ্যালার্ট", "সর্বোচ্চ সতর্কতা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_BREAKING_RED"),
            GeoTheme("আকাশসীমা প্রতিরক্ষা শিল্ড", "National Air Shield", listOf("airshield", "defense", "প্রতিরক্ষা শিল্ড", "সুরক্ষা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SHIELD_DEFENSE, "BG_RADAR_OPS_DARK"),
            GeoTheme("সন্দেহজনক উড্ডয়ন", "Unidentified Flight Track", listOf("unidentified", "flight path", "অজ্ঞাত উড়ান", "সন্দেহজনক"), StickerCategory.AIR_SKY, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("স্যাটেলাইট ইমেজরি", "Orbital Spy Satellite", listOf("imagery", "recon", "স্যাটেলাইট ছবি", "উপগ্রহ নজরদারি"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            GeoTheme("গোয়েন্দা বিশ্লেষণ", "Intelligence Assessment", listOf("intelligence", "intel", "গোয়েন্দা", "মূল্যায়ন"), StickerCategory.GOV_CARD, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_GLASS_NAVY_RAYS"),
            GeoTheme("কৌশলগত প্রতিরক্ষা কক্ষ", "Command Ops Room", listOf("ops room", "command", "কমান্ড রুম", "অপারেশন কক্ষ"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK"),
            GeoTheme("অ্যান্টি-ড্রোন জ্যামার", "Counter-UAV Jammer", listOf("jammer", "anti-drone", "জ্যামার", "ড্রোন প্রতিরোধ"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_BORDER_FLEET, "BG_RADAR_OPS_DARK"),
            GeoTheme("ফ্রন্টিয়ার বর্ডার পিলার", "Border Pillar Marker", listOf("pillar", "boundary", "পিলার", "সীমান্ত খুঁটি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_NIGHT_BORDER_PATROL"),
            GeoTheme("সংবাদ উৎস যাচাই সিল", "Press Source Seal", listOf("source seal", "press brief", "সূত্র", "সিলমোহর"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_PRESS_DESK"),
            GeoTheme("জরুরি জাতীয় প্রশ্ন", "Urgent National Question", listOf("national question", "উত্তর খোঁজা", "জাতীয় প্রশ্ন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_COSMOS_NEBULA"),
            GeoTheme("পররাষ্ট্র কূটনৈতিক চ্যানেল", "Foreign Ministry Desk", listOf("diplomatic", "embassy", "পররাষ্ট্র", "দূতাবাস"), StickerCategory.GOV_CARD, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_GLASS_NAVY_RAYS"),
            GeoTheme("কয়টা সীমানা সামলাবে?", "Multi-Front Pressure", listOf("multi-front", "কয়টা জায়গা", "চারদিকে চাপ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("আর্কাইভ পেপার কাটিং", "Archive Press Clipping", listOf("archive", "backpage", "আর্কাইভ", "পুরনো পাতা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("তুলনামূলক শক্তি মানচিত্র", "Force Comparison Map", listOf("force compare", "তুলনা", "শক্তি সামর্থ্য"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_MAP_TACTICAL"),
            GeoTheme("রাত পোহানোর অপেক্ষা", "Awaiting Morning Dawn", listOf("await dawn", "সকালের আলো", "নতুন ভোর"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            GeoTheme("সুরক্ষিত আকাশ করিডোর", "Protected Air Corridor", listOf("corridor", "safe flight", "আকাশ করিডোর", "নিরাপদ পথ"), StickerCategory.AIR_SKY, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_SKY_DAYLIGHT"),
            GeoTheme("ডিজিটাল লগ ও রেকর্ড", "Digital Flight Log", listOf("flight log", "radar log", "লগ বুক", "নথিভুক্ত"), StickerCategory.TECH_MONEY, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_DATA_MATRIX_DARK"),
            GeoTheme("অভ্যন্তরীণ নিরাপত্তা ঢাল", "Homeland Defense Shield", listOf("homeland", "অভ্যন্তরীণ নিরাপত্তা", "প্রতিরক্ষা বলয়"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_PATRIOT_SUMMIT"),
            GeoTheme("আন্তঃসীমান্ত সংলাপ", "Cross-Border Talks", listOf("cross-border", "talks", "সংলাপ", "বৈঠক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_STUDIO_DESK"),
            GeoTheme("ব্রেকিং প্রশ্ন কার্ড", "Kinetic Question Card", listOf("headline banner", "ব্রেকিং প্রশ্ন", "শিরোনাম ব্যানার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_BREAKING_RED"),
            GeoTheme("বিশেষ গোয়েন্দা তদন্ত", "Special Probe Magnifier", listOf("special probe", "বিশেষ তদন্ত", "খতিয়ে দেখা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_NEWS_CLIPPING_DARK"),
            GeoTheme("মানচিত্র ভিত্তিক বিশ্লেষণ", "Geo-Strategic Breakdown", listOf("strategic", "কৌশলগত", "মানচিত্র বিশ্লেষণ"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_MAP_TACTICAL")
        ) // 60 themes

        val styles = listOf(
            "Ops" to "অপস",
            "Radar" to "রাডার",
            "Brief" to "ব্রিফ",
            "Intel" to "ইন্টেল",
            "Live" to "লাইভ",
            "Reel" to "রিল",
            "HD" to "এইচডি"
        ) // 60 * 7 = 420 variants -> 16 + 420 = 436 items!

        val palettes = listOf(
            0xFF38BDF8L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFFE11D48L to 0xFFFACC15L,
            0xFF2563EBL to 0xFFFFFFFFL,
            0xFFF59E0BL to 0xFFEF4444L,
            0xFF14B8A6L to 0xFF6366F1L,
            0xFFDC2626L to 0xFF38BDF8L
        )

        val variants = buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "geo13_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "G$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = th.bg,
                            keywords = th.keywords
                        )
                    )
                }
            }
        }

        curated + variants
    }
}
