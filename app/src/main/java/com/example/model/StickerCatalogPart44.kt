package com.example.model

/**
 * 2,624 High-Impact Viral Motion Graphics, Newsroom HUD, Economy, Infrastructure,
 * Aviation, Tech, Education & Broadcast Elements (Catalog Part 44).
 * 82 Domain Seeds x 32 Broadcast Palette & Motion Variants = 2,624 unique entries.
 */
object StickerCatalogPart44 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val category: StickerCategory,
        val baseKind: AnimatedStickerKind,
        val emblem: String,
        val bg: String,
        val kw: List<String>
    )

    private data class VariantSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val pColor: Long,
        val aColor: Long,
        val motion: StickerMotion
    )

    private val variants32: List<VariantSpec> = listOf(
        VariantSpec("m44_cyan", "Broadcast Cyan", "সায়ান", 0xFF06B6D4L, 0xFF38BDF8L, StickerMotion.POP_SPRING),
        VariantSpec("m44_crimson", "Breaking Red", "লাল", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM),
        VariantSpec("m44_amber", "News Amber", "অ্যাম্বার", 0xFFF59E0BL, 0xFFFEF08AL, StickerMotion.BOUNCE),
        VariantSpec("m44_emerald", "Growth Emerald", "সবুজ", 0xFF10B981L, 0xFF34D399L, StickerMotion.GLIDE_RISE),
        VariantSpec("m44_cobalt", "Studio Cobalt", "নীল", 0xFF2563EBL, 0xFF60A5FAL, StickerMotion.PULSE),
        VariantSpec("m44_gold", "Royal Gold", "সোনালি", 0xFFD97706L, 0xFFFDE68AL, StickerMotion.FLOAT),
        VariantSpec("m44_violet", "Tech Violet", "বেগুনি", 0xFF7C3AEDL, 0xFFC4B5FDL, StickerMotion.SPIN_ORBIT),
        VariantSpec("m44_teal", "Clean Teal", "টিল", 0xFF0D9488L, 0xFF22D3EEL, StickerMotion.POP_SPRING),
        VariantSpec("m44_orange", "Flame Orange", "কমলা", 0xFFF97316L, 0xFFFACC15L, StickerMotion.FLY_ACROSS),
        VariantSpec("m44_rose", "Alert Rose", "রোজ", 0xFFF43F5EL, 0xFFFDA4AFL, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("m44_indigo", "Deep Indigo", "ইন্ডিগো", 0xFF4F46E5L, 0xFF38BDF8L, StickerMotion.FLOAT),
        VariantSpec("m44_lime", "Kinetic Lime", "লাইম", 0xFF84CC16L, 0xFF22D3EEL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("m44_sky", "Air Sky", "আকাশি", 0xFF38BDF8L, 0xFFE0F2FEL, StickerMotion.FLY_ACROSS),
        VariantSpec("m44_slate", "Editorial Slate", "স্লেট", 0xFF475569L, 0xFFF59E0BL, StickerMotion.SWING_PENDULUM),
        VariantSpec("m44_ruby", "Urgent Ruby", "রুবি", 0xFFBE123CL, 0xFFFB7185L, StickerMotion.SHAKE),
        VariantSpec("m44_mint", "Neon Mint", "মিন্ট", 0xFF2EF2A7L, 0xFF06B6D4L, StickerMotion.PULSE),
        VariantSpec("m44_navy", "Archive Navy", "নেভি", 0xFF1E3A8AL, 0xFFFACC15L, StickerMotion.FLOAT),
        VariantSpec("m44_coral", "Spotlight Coral", "কোরাল", 0xFFFB7185L, 0xFFFDE047L, StickerMotion.BOUNCE),
        VariantSpec("m44_jade", "Civic Jade", "জেড", 0xFF059669L, 0xFF6EE7B7L, StickerMotion.GLIDE_RISE),
        VariantSpec("m44_purple", "Cyber Purple", "পার্পল", 0xFF9333EAL, 0xFF22D3EEL, StickerMotion.SPIN_ORBIT),
        VariantSpec("m44_ochre", "Doc Ochre", "গেরুয়া", 0xFFB45309L, 0xFFFDE68AL, StickerMotion.POP_SPRING),
        VariantSpec("m44_azure", "Headline Azure", "অ্যাজিউর", 0xFF0284C7L, 0xFFA5F3FCL, StickerMotion.PULSE),
        VariantSpec("m44_scarlet", "Siren Scarlet", "স্কারলেট", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM),
        VariantSpec("m44_bronze", "Bronze Ink", "ব্রোঞ্জ", 0xFF92400EL, 0xFFFBBF24L, StickerMotion.FLOAT),
        VariantSpec("m44_silver", "Titanium Silver", "সিলভার", 0xFF94A3B8L, 0xFF38BDF8L, StickerMotion.FLY_ACROSS),
        VariantSpec("m44_magenta", "Highlighter Pink", "ম্যাজেন্টা", 0xFFD946EFL, 0xFFFACC15L, StickerMotion.WIGGLE_JELLY),
        VariantSpec("m44_olive", "Field Olive", "অলিভ", 0xFF4D7C0FL, 0xFFA3E635L, StickerMotion.GLIDE_RISE),
        VariantSpec("m44_ice", "Frost Ice", "বরফ নীল", 0xFF7DD3FCL, 0xFF0EA5E9L, StickerMotion.FLOAT),
        VariantSpec("m44_plum", "Studio Plum", "প্লাম", 0xFF86198FL, 0xFFF472B6L, StickerMotion.POP_SPRING),
        VariantSpec("m44_sun", "Solar Yellow", "সূর্য হলুদ", 0xFFEAB308L, 0xFFF97316L, StickerMotion.BOUNCE),
        VariantSpec("m44_pine", "Forest Pine", "গাঢ় সবুজ", 0xFF15803DL, 0xFF34D399L, StickerMotion.PULSE),
        VariantSpec("m44_pearl", "Crystal Pearl", "সাদা", 0xFFF1F5F9L, 0xFF38BDF8L, StickerMotion.GLIDE_RISE)
    )

    private val seeds82: List<SeedSpec> = listOf(
        // Breaking Newsroom & Broadcast Graphics (1..20)
        SeedSpec("live_anchor_desk", "Live Newsroom Desk", "সরাসরি সংবাদ কক্ষ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "LIVE", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("লাইভ নিউজ", "সংবাদ কক্ষ", "live studio")),
        SeedSpec("breaking_ticker_box", "3D Breaking Cube", "ব্রেকিং নিউজ কিউব", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BRK", "BG_BREAKING_RED", listOf("ব্রেকিং নিউজ", "তাৎক্ষণিক সংবাদ", "breaking cube")),
        SeedSpec("headline_slam", "Kinetic Mega Headline", "বড় শিরোনাম স্ল্যাম", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MEGA_TEXT_SLAM, "HEAD", "BG_KINETIC_STRIPES_2D", listOf("শিরোনাম", "বড় খবর", "mega headline")),
        SeedSpec("press_clipping_doc", "Newspaper Archive Cut", "পত্রিকার কাটিং প্রমাণ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "NEWS", "BG_NEWS_CLIPPING_DARK", listOf("পত্রিকার কাটিং", "সংবাদপত্র", "newspaper cut")),
        SeedSpec("verify_badge_true", "Fact-Checked Verified", "যাচাইকৃত সত্য তথ্য", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "TRUE", "BG_INFO_CLEAN_SLATE", listOf("যাচাইকৃত", "সত্য তথ্য", "fact checked")),
        SeedSpec("fake_claim_stamp", "Fake Claim Rejected", "ভুয়া খবর বাতিল স্ট্যাম্প", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "FAKE", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("ভুয়া খবর", "গুজব বাতিল", "fake news")),
        SeedSpec("urgent_alert_horn", "Official Alert Siren", "জরুরি সরকারি বিজ্ঞপ্তি", StickerCategory.GOV_CARD, AnimatedStickerKind.ANNOUNCEMENT_HORN, "ALRT", "BG_BREAKING_RED", listOf("জরুরি বিজ্ঞপ্তি", "সরকারি ঘোষণা", "official alert")),
        SeedSpec("deep_search_glass", "Investigative Zoom", "গভীর অনুসন্ধান জুম", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.MAGNIFY_INSPECT, "FIND", "BG_SEARCHLIGHT", listOf("অনুসন্ধান", "গভীর তদন্ত", "investigative zoom")),
        SeedSpec("viral_live_tag", "On Air Live Pulse", "অন এয়ার লাইভ স্ট্রিম", StickerCategory.SOCIAL_BRANDS, AnimatedStickerKind.LIVE_STREAM_PULSE, "AIR", "BG_PODCAST_STUDIO_NEON", listOf("অন এয়ার", "লাইভ স্ট্রিম", "on air")),
        SeedSpec("podcast_mic_talk", "Studio Debate Mic", "টকশো স্টুডিও মাইক", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PODCAST_STUDIO_MIC, "TALK", "BG_PODCAST_STUDIO_NEON", listOf("টকশো", "স্টুডিও আলোচনা", "podcast talk")),
        SeedSpec("viral_bell_cta", "Subscribe Alert Bell", "বেল আইকন সাবস্ক্রাইব", StickerCategory.SOCIAL_BRANDS, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BELL", "BG_SOCIAL_NEON", listOf("সাবস্ক্রাইব", "বেল বাটন", "subscribe bell")),
        SeedSpec("bookmark_follow", "Follow & Save Pill", "ফলো ও শেয়ার পিল", StickerCategory.SOCIAL_BRANDS, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "SAVE", "BG_SOCIAL_NEON", listOf("ফলো করুন", "শেয়ার করুন", "follow pill")),
        SeedSpec("thumbs_support", "Public Support Pop", "জনসমর্থন লাইক বাটন", StickerCategory.SOCIAL_BRANDS, AnimatedStickerKind.THUMBS_UP_POP, "LIKE", "BG_MOTION_PRISM_2D", listOf("লাইক", "সমর্থন", "thumbs up")),
        SeedSpec("quote_viral_card", "Editorial Quote Box", "গুরুত্বপূর্ণ উক্তি কার্ড", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "QTE", "BG_DOC_ARCHIVE_ROYAL", listOf("গুরুত্বপূর্ণ উক্তি", "বক্তব্য কার্ড", "quote box")),
        SeedSpec("evidence_macro_pin", "Forensic Evidence Pointer", "গুরুত্বপূর্ণ আলামত চিহ্ন", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.EVIDENCE_POINTER_SCENE, "EVD", "BG_STORY_EVIDENCE_MACRO", listOf("আলামত", "প্রমাণ", "evidence pointer")),
        SeedSpec("spotlight_stage", "Center Stage Spotlight", "মঞ্চের স্পটলাইট আলো", StickerCategory.DOODLE_VFX, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "SPOT", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("স্পটলাইট", "মঞ্চ আলো", "stage spotlight")),
        SeedSpec("cinema_slate_cut", "Doc Film Clapper Cut", "ডকুমেন্টারি কাট স্লেট", StickerCategory.DOODLE_VFX, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "CUT", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("ডকুমেন্টারি", "ফিল্ম স্লেট", "cinema cut")),
        SeedSpec("audio_eq_bars", "Voiceover Waveform EQ", "ভয়েস সাউন্ড ওয়েভ", StickerCategory.DOODLE_VFX, AnimatedStickerKind.WAVE_EQUALIZER_3D, "EQ", "BG_PODCAST_STUDIO_NEON", listOf("অডিও ওয়েভ", "সাউন্ড বিট", "equalizer")),
        SeedSpec("arrow_kinetic_dir", "Kinetic Callout Arrow", "গতিশীল তীর চিহ্ন", StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "ARR", "BG_MOTION_PRISM_2D", listOf("তীর চিহ্ন", "পয়েন্টার", "callout arrow")),
        SeedSpec("neon_ring_focus", "Target Focus Ring", "নিয়ন ফোকাস বৃত্ত", StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "RNG", "BG_HOLO_CYBER_AURORA", listOf("ফোকাস বৃত্ত", "নিয়ন রিং", "focus ring")),

        // Economy, Currency, Inflation, Remittance & Tech (21..45)
        SeedSpec("inflation_chart", "Market Inflation Spike", "বাজারদর ও মূল্যস্ফীতি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CHART_UP, "INF", "BG_STOCK_MATRIX", listOf("মূল্যস্ফীতি", "বাজারদর", "দাম বৃদ্ধি", "inflation chart")),
        SeedSpec("price_crash_drop", "Stock & Price Dip", "দাম ও সূচক পতন", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.PRICE_DROP_CHART, "DIP", "BG_STOCK_MATRIX", listOf("সূচক পতন", "মূল্যহ্রাস", "price dip")),
        SeedSpec("budget_pie_split", "National Budget Split", "জাতীয় বাজেট বরাদ্দ", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.PIE_STATS_CHART, "BDG", "BG_BUSINESS_TOWER", listOf("বাজেট", "আয় ব্যয়", "অর্থনীতি", "budget pie")),
        SeedSpec("remittance_coins", "Foreign Remittance Flow", "রেমিট্যান্স ও রিজার্ভ", StickerCategory.TECH_MONEY, AnimatedStickerKind.COIN_STACK_GROW, "RMT", "BG_LUXURY_GOLD_OBSIDIAN", listOf("রেমিট্যান্স", "বৈদেশিক মুদ্রা", "রিজার্ভ", "remittance")),
        SeedSpec("billion_stat_pop", "Mega Crore Counter", "হাজার কোটি টাকার হিসাব", StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "CR+", "BG_LUXURY_GOLD_OBSIDIAN", listOf("কোটি টাকা", "পরিসংখ্যান", "অর্থনৈতিক হিসাব")),
        SeedSpec("passport_visa_fly", "E-Passport & Visa Queue", "ই-পাসপোর্ট ও ভিসা", StickerCategory.CITY_ROAD, AnimatedStickerKind.PASSPORT_REMITTANCE, "PSP", "BG_STORY_AIRPORT_TRANSIT", listOf("পাসপোর্ট", "ভিসা", "ইমিগ্রেশন", "passport")),
        SeedSpec("migration_flight_arc", "Overseas Worker Route", "প্রবাসীদের বিমান যাত্রা", StickerCategory.AIR_SKY, AnimatedStickerKind.MIGRATION_TRAVEL_ARC, "FLY", "BG_STORY_TRAVEL_ARC", listOf("প্রবাসী", "বিদেশ যাত্রা", "বিমান রুট", "migration route")),
        SeedSpec("ai_neural_core", "AI & Tech Transformation", "কৃত্রিম বুদ্ধিমত্তা ও এআই", StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "AI+", "BG_AI_MATRIX", listOf("এআই", "কৃত্রিম বুদ্ধিমত্তা", "প্রযুক্তি", "ai neural")),
        SeedSpec("cyber_vault_lock", "Digital Data Security", "ডিজিটাল নিরাপত্তা ভল্ট", StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "SEC", "BG_DATA_MATRIX_DARK", listOf("ডিজিটাল নিরাপত্তা", "সাইবার ভল্ট", "cyber lock")),
        SeedSpec("otp_scam_warning", "Cyber Phishing Alert", "ওটিপি ও সাইবার প্রতারণা", StickerCategory.TECH_MONEY, AnimatedStickerKind.SCAM_CYBER_AWARENESS, "OTP", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("ওটিপি প্রতারণা", "ফিশিং", "অনলাইন প্রতারণা", "otp scam")),
        SeedSpec("server_data_hub", "Cloud & Telecom Center", "ডেটা সেন্টার ও সার্ভার", StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "SRV", "BG_TECH_CIRCUIT", listOf("ডেটা সেন্টার", "সার্ভার", "টেলিকম", "server rack")),
        SeedSpec("qr_digital_pay", "Cashless QR Payment", "কিউআর ডিজিটাল লেনদেন", StickerCategory.TECH_MONEY, AnimatedStickerKind.QR_SCAN_CARD, "QR", "BG_TECH_CIRCUIT", listOf("ডিজিটাল পেমেন্ট", "কিউআর কোড", "qr pay")),
        SeedSpec("holo_global_trade", "Global Supply Network", "বৈশ্বিক বাণিজ্য ও রপ্তানি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "TRD", "BG_COSMOS_NEBULA", listOf("রপ্তানি", "বৈশ্বিক বাণিজ্য", "আন্তর্জাতিক", "global trade")),
        SeedSpec("gem_vip_crown", "Premium Luxury Index", "প্রিমিয়াম ও ভিআইপি র‍্যাংক", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOLD_CROWN_VIP, "VIP", "BG_LUXURY_GOLD_OBSIDIAN", listOf("ভিআইপি", "শীর্ষ স্থান", "vip crown")),
        SeedSpec("diamond_asset", "High-Value Reserve", "মূল্যবান সম্পদ ও রিজার্ভ", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "GEM", "BG_LUXURY_GOLD_OBSIDIAN", listOf("সম্পদ", "রিজার্ভ", "স্বর্ণ ও হীরা", "reserve gem")),
        SeedSpec("dna_science_lab", "Medical & Biotech Research", "বিজ্ঞান ও চিকিৎসা গবেষণা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.DNA_HELIX_SCIENCE, "DNA", "BG_MEDICAL_CLEAN", listOf("বিজ্ঞান", "গবেষণা", "মেডিকেল", "dna lab")),
        SeedSpec("brain_iq_insight", "200 IQ Deep Insight", "বুদ্ধিমত্তা ও মূল বিশ্লেষণ", StickerCategory.SPORTS_EDU, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "IQ+", "BG_HOLO_CYBER_AURORA", listOf("বিশ্লেষণ", "বুদ্ধিমত্তা", "আইকিউ", "deep insight")),
        SeedSpec("web_search_query", "Online Archive Search", "অনলাইন অনুসন্ধান বার", StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "WEB", "BG_INFO_CLEAN_SLATE", listOf("ওয়েব সার্চ", "অনলাইন তথ্য", "web search")),
        SeedSpec("progress_meter_hud", "Percentage Progress Meter", "শতাংশ মিটার সূচক", StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "%", "BG_DATA_MATRIX_DARK", listOf("শতাংশ", "অগ্রগতি মিটার", "progress bar")),
        SeedSpec("gpu_matrix_grid", "Compute Grid Matrix", "ডিজিটাল ম্যাট্রিক্স কাউন্টার", StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "GPU", "BG_DATA_MATRIX_DARK", listOf("গণনা গ্রিড", "ম্যাট্রিক্স", "compute matrix")),
        SeedSpec("power_grid_energy", "National Power & Grid", "বিদ্যুৎ ও জাতীয় গ্রিড", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ELECTRIC_POWER, "PWR", "BG_POWER_GRID", listOf("বিদ্যুৎ", "পাওয়ার গ্রিড", "লোডশেডিং", "power grid")),
        SeedSpec("gas_fuel_supply", "Fuel & Gas Supply", "জ্বালানি ও গ্যাস সরবরাহ", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.GAS_CYLINDER, "GAS", "BG_POWER_GRID", listOf("গ্যাস", "জ্বালানি তেল", "সিলিন্ডার", "fuel gas")),
        SeedSpec("garment_export", "RMG Textile Export", "গার্মেন্টস ও বস্ত্র রপ্তানি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "RMG", "BG_STORY_CLOTHING_TEXTILE", listOf("গার্মেন্টস", "বস্ত্র শিল্প", "পোশাক রপ্তানি", "textile")),
        SeedSpec("rice_food_market", "Food Grain Supply", "খাদ্যশস্য ও চালের বাজার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.FOOD_BASKET_RICE, "FOD", "BG_STORY_FOOD_MARKET", listOf("খাদ্যশস্য", "চাল ডাল", "বাজার মনিটরিং", "food supply")),
        SeedSpec("agro_farmer_crop", "Agriculture & Harvest", "কৃষি উৎপাদন ও সার", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN, "AGR", "BG_VILLAGE_DAWN", listOf("কৃষি", "ফসল", "কৃষক", "agriculture")),

        // Society, Transport, Climate, Justice, Diplomacy & Entertainment (46..82)
        SeedSpec("metro_traffic_jam", "Dhaka Gridlock & Metro", "শহরের যানজট ও মেট্রোরেল", StickerCategory.CITY_ROAD, AnimatedStickerKind.TRAFFIC_CONGESTION_JAM, "TRF", "BG_STORY_TRAFFIC_METRO", listOf("যানজট", "মেট্রোরেল", "মহাসড়ক", "traffic jam")),
        SeedSpec("housing_project", "Urban Housing Blueprint", "আবাসন ও গৃহায়ণ প্রকল্প", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "HSE", "BG_STORY_HOUSING_SHELTER", listOf("আবাসন", "গৃহায়ণ", "বাড়িভাড়া", "housing")),
        SeedSpec("work_career_skill", "Youth Jobs & Freelancing", "কর্মসংস্থান ও কারিগর দক্ষতা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WORK_TOOLS_PROFESSION, "JOB", "BG_STORY_PROFESSION_WORK", listOf("কর্মসংস্থান", "ফ্রিল্যান্সিং", "পেশা", "career")),
        SeedSpec("climate_aqi_alert", "Climate & Heatwave AQI", "জলবায়ু ও বায়ুদূষণ", StickerCategory.WATER_SKY, AnimatedStickerKind.CLIMATE_ENVIRONMENT, "AQI", "BG_STORY_CLIMATE_EARTH", listOf("জলবায়ু", "বায়ুদূষণ", "তাপপ্রবাহ", "climate")),
        SeedSpec("cyclone_doppler", "Storm Doppler Track", "ঘূর্ণিঝড় ও আবহাওয়া রাডার", StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "STM", "BG_CYCLONE_EYE", listOf("ঘূর্ণিঝড়", "আবহাওয়া", "বৃষ্টি", "cyclone radar")),
        SeedSpec("flood_river_watch", "River Erosion & Flood", "নদী ভাঙন ও বন্যা সতর্কতা", StickerCategory.RIVER_BOAT, AnimatedStickerKind.FLOOD_SUBMERGE, "FLD", "BG_FLOOD_STORM", listOf("বন্যা", "নদী ভাঙন", "বন্যার্ত", "flood watch")),
        SeedSpec("civic_drainage", "City Civic Service", "পৌর ও নাগরিক সেবা", StickerCategory.CITY_ROAD, AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC, "CVC", "BG_STORY_CROWD_INQUIRY", listOf("নাগরিক সেবা", "সিটি কর্পোরেশন", "ডেঙ্গু", "civic")),
        SeedSpec("justice_highcourt", "High Court Verdict", "আদালত ও ন্যায়বিচার", StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "LAW", "BG_JUSTICE_SCALE", listOf("আদালত", "বিচার", "মামলা", "ন্যায়বিচার", "court verdict")),
        SeedSpec("parliament_bill", "Parliament Legislation", "জাতীয় সংসদ ও আইন", StickerCategory.GOV_CARD, AnimatedStickerKind.GOVERNMENT_PARLIAMENT, "PAR", "BG_PARLIAMENT_GOLD", listOf("জাতীয় সংসদ", "নতুন আইন", "মন্ত্রিসভা", "parliament")),
        SeedSpec("gazette_letter", "Official Gazette Order", "সরকারি প্রজ্ঞাপন ও চিঠি", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "GAZ", "BG_STORY_DOCUMENT_LETTER", listOf("প্রজ্ঞাপন", "গেজেট", "আবেদনপত্র", "gazette")),
        SeedSpec("border_map_pin", "District Map Location", "জেলা ও মানচিত্র পিন", StickerCategory.TIME_EVENT, AnimatedStickerKind.PIN_DROP_MAP, "MAP", "BG_STORY_SCHEMATIC_MAP", listOf("মানচিত্র", "লোকেশন", "জেলা", "map pin")),
        SeedSpec("era_timeline_arc", "Historical Era Curve", "ইতিহাসের সময়রেখা", StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "ERA", "BG_DOC_ARCHIVE_ROYAL", listOf("ইতিহাস", "সময়রেখা", "দশক", "timeline arc")),
        SeedSpec("stopwatch_urgency", "Breaking Seconds Timer", "জরুরি সময় গণনা", StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "CLK", "BG_TIME_VORTEX", listOf("সময়", "ঘণ্টা", "কাউন্টডাউন", "stopwatch")),
        SeedSpec("sand_hourglass", "Long Investigation Wait", "দীর্ঘ অপেক্ষা ও বালিঘড়ি", StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "HRG", "BG_DOC_ARCHIVE_SEPIA", listOf("অপেক্ষা", "দীর্ঘ সময়", "বালিঘড়ি", "hourglass")),
        SeedSpec("culture_boishakh", "Heritage & Book Fair", "সংস্কৃতি ও বইমেলা উৎসব", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.CULTURE_HERITAGE_FEST, "CST", "BG_CELEBRATION_PARTY", listOf("বইমেলা", "পহেলা বৈশাখ", "সংস্কৃতি", "heritage")),
        SeedSpec("mindset_mental_care", "Mental Wellness & Youth", "মানসিক স্বাস্থ্য ও সচেতনতা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY, "MND", "BG_PEOPLE_COMMUNITY", listOf("মানসিক স্বাস্থ্য", "অবসাদ", "তরুণ সমাজ", "mindset")),
        SeedSpec("medal_gold_honor", "Gallantry & Sports Gold", "স্বর্ণপদক ও বিজয় সম্মাননা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "GLD", "BG_SPORTS_ARENA", listOf("স্বর্ণপদক", "পুরস্কার", "চ্যাম্পিয়ন", "gold medal")),
        SeedSpec("trophy_champion", "Victory Spotlight Cup", "বিজয় ট্রফি ও চ্যাম্পিয়ন", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "WIN", "BG_SPORTS_ARENA", listOf("ক্রিকেট", "ফুটবল", "জয়", "ট্রফি", "champion")),
        SeedSpec("roast_satire_mic", "Satire Roast Spotlight", "ব্যঙ্গ ও রোস্টিং স্টেজ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "RST", "BG_STORY_ROAST_STAGE", listOf("রোস্ট", "ব্যঙ্গ", "স্যাটায়ার", "roast mic")),
        SeedSpec("meme_lol_reaction", "Viral Comedy Burst", "ভাইরাল হাসি ও মিম", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "LOL", "BG_FUNNY_COMIC_POP", listOf("ফানি", "মিম", "হাসি", "comedy lol")),
        SeedSpec("clown_expose_card", "Hypocrisy Expose Badge", "ভণ্ডামি ও মুখোশ উন্মোচন", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "EXP", "BG_ROAST_FIRE_DARK", listOf("ভণ্ডামি", "মুখোশ উন্মোচন", "এক্সপোজ", "expose")),
        SeedSpec("lie_detector_cap", "Fact vs Bluff Detector", "মিথ্যাচার ও চাপাবাজি", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CAP_LIE_DETECTOR, "CAP", "BG_MEME_NEON_GRID", listOf("চাপাবাজি", "মিথ্যাচার", "ভুয়া দাবি", "lie detector")),
        SeedSpec("shock_eyes_meme", "Mind-Blown Reaction", "অবাক ও চমকে যাওয়া", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "OMG", "BG_COMIC_BURST", listOf("অবাক", "শকড", "আশ্চর্য", "shock meme")),
        SeedSpec("drama_heartbreak", "Emotional Plot Twist", "নাটকীয় মোড় ও আক্ষেপ", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "DRMA", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("আক্ষেপ", "বিশ্বাসঘাতকতা", "মন ভাঙা", "plot twist")),
        SeedSpec("sarcasm_applause", "Sarcastic Slow Clap", "তাচ্ছিল্য ও কটাক্ষ তালি", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "CLAP", "BG_DUOTONE_STUDIO_2D", listOf("কটাক্ষ", "তাচ্ছিল্য", "সার্কাজম", "sarcasm")),
        SeedSpec("orbit_rocket_loop", "SpaceTech Rocket Loop", "মহাকাশ প্রযুক্তি ও রকেট", StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "SPC", "BG_SPACE_ORBIT", listOf("মহাকাশ", "রকেট", "স্পেসএক্স", "space orbit")),
        SeedSpec("road_highway_crash", "Highway Safety Alert", "মহাসড়ক ও দুর্ঘটনা সতর্কতা", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.ACCIDENT_CRASH, "ACCD", "BG_HIGHWAY_NIGHT", listOf("দুর্ঘটনা", "মহাসড়ক", "সড়ক নিরাপত্তা", "highway alert")),
        SeedSpec("medical_hospital_care", "Hospital Emergency Care", "হাসপাতাল ও জরুরি চিকিৎসা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.INJURED_MEDICAL, "MED", "BG_HOSPITAL_PULSE", listOf("হাসপাতাল", "আহত", "চিকিৎসা", "medical care")),
        SeedSpec("charity_relief_aid", "Humanitarian Relief Aid", "ত্রাণ ও মানবিক সহায়তা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.CHARITY_DONATE, "AID", "BG_PEOPLE_COMMUNITY", listOf("ত্রাণ", "মানবিক সহায়তা", "দান", "relief aid")),
        SeedSpec("peace_diplomacy_dove", "Global Peace Diplomacy", "শান্তি ও আন্তর্জাতিক কূটনীতি", StickerCategory.GOV_CARD, AnimatedStickerKind.PEACE_DIPLOMACY, "PCE", "BG_GLASS_NAVY_RAYS", listOf("শান্তি", "কূটনীতি", "সমঝোতা", "peace diplomacy")),
        SeedSpec("step_checklist_tip", "Numbered Step Guide", "ধাপে ধাপে নির্দেশনা", StickerCategory.SPORTS_EDU, AnimatedStickerKind.STEP_NUMBER_BADGE, "01", "BG_INFO_CLEAN_SLATE", listOf("প্রথম ধাপ", "টিপস", "নির্দেশনা", "step guide")),
        SeedSpec("pros_cons_split", "Truth vs Myth Compare", "তুলনা ও পার্থক্য কার্ড", StickerCategory.SPORTS_EDU, AnimatedStickerKind.PROS_COMPARISON_ROW, "VS", "BG_INFO_CLEAN_SLATE", listOf("তুলনা", "সত্য বনাম মিথ্যা", "পার্থক্য", "compare")),
        SeedSpec("viral_magnet_hook", "Audience Attention Hook", "ভাইরাল দর্শক আকর্ষণ", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNET_VIRAL_PULL, "HOOK", "BG_MOTION_PRISM_2D", listOf("ভাইরাল", "দর্শক আকর্ষণ", "viral hook")),
        SeedSpec("share_network_nodes", "Social Network Spread", "সামাজিক মাধ্যমে ছড়িয়ে পড়া", StickerCategory.SOCIAL_BRANDS, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "NET", "BG_SOCIAL_NEON", listOf("নেটওয়ার্ক", "ভাইরাল শেয়ার", "share nodes")),
        SeedSpec("glitch_broadcast_fx", "Signal Glitch Transition", "ডিজিটাল গ্লিচ ইফেক্ট", StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "GLCH", "BG_GLITCH_VHS", listOf("গ্লিচ", "ইফেক্ট", "ভিজ্যুয়াল", "glitch vfx")),
        SeedSpec("sparkle_highlight", "Magic Key Highlight", "উজ্জ্বল হাইলাইট তারকা", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "STAR", "BG_PARTICLE_STARFIELD_2D", listOf("উজ্জ্বল", "তারকা", "হাইলাইট", "sparkle")),
        SeedSpec("music_vinyl_bgm", "Studio Vinyl Soundtrack", "সংবাদ ব্যাকগ্রাউন্ড সাউন্ড", StickerCategory.DOODLE_VFX, AnimatedStickerKind.AUDIO_VINYL_SPIN, "BGM", "BG_STUDIO_DESK", listOf("মিউজিক", "সাউন্ড", "অডিও", "vinyl bgm"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val out = ArrayList<StickerCatalogEntry>(seeds82.size * variants32.size)
        for (i in seeds82.indices) {
            val s = seeds82[i]
            for (j in variants32.indices) {
                val v = variants32[j]
                out.add(
                    sEntry(
                        id = "p44_pro_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = s.category,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + listOf(v.key)
                    )
                )
            }
        }
        out
    }
}
