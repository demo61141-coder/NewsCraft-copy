package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * 4,704 Scalable SVG Vector Elements (`StickerCategory.SVG_VECTOR`) across 16 `SVG_*` primitives
 * (112 topic-rich news/explainer/sports/defense/politics/economy/tech/health/memorial seeds x 42 variants).
 */
internal object StickerCatalogPart50 {

    private val seeds: List<SeedSpec> = listOf(
        // 1. SVG_GLOBE_GEO (7 seeds)
        SeedSpec("svg_geo_gaza", "SVG Gaza Map", "গাজা ও ফিলিস্তিন মানচিত্র SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "MAP", "BG_DEF_AIRSPACE_RADAR", listOf("গাজা", "ফিলিস্তিন", "মাগাজি", "শরণার্থীশিবির", "মধ্য গাজা", "gaza", "palestine", "rafah")),
        SeedSpec("svg_geo_border", "SVG Border Pin", "সীমান্ত অবস্থান পিন SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "PIN", "BG_FACT_SATELLITE_RADAR_MAP", listOf("সীমান্ত", "মানচিত্র", "ম্যাপ", "উপজেলা", "জেলা", "border", "map", "location")),
        SeedSpec("svg_geo_world", "SVG Global Crisis", "বিশ্ব ভূরাজনীতি মানচিত্র SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "GEO", "BG_COSMOS_NEBULA", listOf("বিশ্ব", "আন্তর্জাতিক", "ভূরাজনীতি", "মধ্যপ্রাচ্য", "ইউরোপ", "global", "world", "geopolitics")),
        SeedSpec("svg_geo_capital", "SVG Capital City", "রাজধানী শহর অবস্থান SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "CITY", "BG_GLASS_NAVY_RAYS", listOf("রাজধানী", "বেলগ্রেড", "ঢাকা", "শহর", "এলাকা", "আবাসিক এলাকা", "capital", "city")),
        SeedSpec("svg_geo_ukraine", "SVG Conflict Zone", "সংঘাত অঞ্চল মানচিত্র SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "ZONE", "BG_MAP_TACTICAL", listOf("অঞ্চল", "এলাকা", "উপকূল", "পাহাড়", "পার্বত্য", "region", "zone", "territory")),
        SeedSpec("svg_geo_diplomacy", "SVG UN World Map", "জাতিসংঘ ও কূটনীতি মানচিত্র SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "UN", "BG_DOC_ARCHIVE_ROYAL", listOf("জাতিসংঘ", "দূতাবাস", "দ্বিপাক্ষিক", "বৈদেশিক", "un", "diplomacy", "embassy")),
        SeedSpec("svg_geo_route", "SVG Route Corridor", "মানবিক করিডোর রুট SVG", AnimatedStickerKind.SVG_GLOBE_GEO, "NAV", "BG_TECH_CIRCUIT", listOf("করিডোর", "রুট", "নিরাপদ স্থান", "সরিয়ে", "রাস্তা", "corridor", "route")),

        // 2. SVG_FIGHTER_AIRSPACE (7 seeds)
        SeedSpec("svg_air_strike", "SVG Airstrike Jet", "বিমান হামলা জেট SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "JET", "BG_DEF_NIGHT_INTERCEPT", listOf("বিমান হামলা", "বিমান", "হামলা", "ইসরায়েলি বিমান", "airstrike", "jet", "fighter")),
        SeedSpec("svg_air_baf", "SVG Air Force Radar", "বিমান বাহিনী আকাশসীমা SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "AIR", "BG_DEF_AIRSPACE_RADAR", listOf("বিমান বাহিনী", "বাংলাদেশ বিমান বাহিনী", "আকাশসীমা", "ভূপাতিত", "রাডার", "air force", "airspace")),
        SeedSpec("svg_air_ufo", "SVG Unidentified Object", "অজ্ঞাত উড়ন্ত বস্তু SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "UFO", "BG_DEF_COMMAND_BUNKER", listOf("অজ্ঞাত উড়ন্ত", "উড়ন্ত বস্তু", "শনাক্ত", "আকাশযান", "ufo", "radar")),
        SeedSpec("svg_air_drone", "SVG Drone Patrol", "ড্রোন নজরদারি আকাশ SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "UAV", "BG_RADAR_OPS_DARK", listOf("ড্রোন", "চালকবিহীন", "উড্ডয়ন", "drone", "uav", "surveillance")),
        SeedSpec("svg_air_intercept", "SVG Air Defense", "আকাশ প্রতিরক্ষা ইন্টারসেপ্ট SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "DEF", "BG_MILITARY_GRID", listOf("আকাশ প্রতিরক্ষা", "এয়ার ডিফেন্স", "ইন্টারসেপ্ট", "প্রতিরোধমূলক", "intercept", "defense")),
        SeedSpec("svg_air_flight", "SVG Civil Aviation", "যাত্রীবাহী বিমান ও ফ্লাইট SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "FLY", "BG_SKY_DAYLIGHT", listOf("ফ্লাইট", "বিমানবন্দর", "প্লেন", "এভিয়েশন", "flight", "airport")),
        SeedSpec("svg_air_missile", "SVG Sky Missile Track", "ক্ষেপণাস্ত্র আকাশ পথ SVG", AnimatedStickerKind.SVG_FIGHTER_AIRSPACE, "MSL", "BG_BORDER_RADAR", listOf("ক্ষেপণাস্ত্র", "রকেট", "মিসাইল", "আকাশপথ", "missile", "rocket")),

        // 3. SVG_ATHLETE_SPORTS (7 seeds)
        SeedSpec("svg_sport_bball", "SVG Basketball Player", "বাস্কেটবল খেলোয়াড় SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "PRO", "BG_SPORTS_ARENA", listOf("বাস্কেটবল", "খেলোয়াড়", "অধিনায়ক", "ক্লাব", "জাতীয় দল", "basketball", "player", "captain")),
        SeedSpec("svg_sport_olympic", "SVG Olympic Youth", "অলিম্পিক ক্রীড়া ও যুব SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "OLY", "BG_LUXURY_GOLD_OBSIDIAN", listOf("অলিম্পিক", "ক্রীড়া", "ক্রীড়া ও যুব", "ক্রীড়াবিদ", "olympic", "sports", "athlete")),
        SeedSpec("svg_sport_cricket", "SVG Cricket Trophy", "ক্রিকেট ও বিজয় ট্রফি SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "WIN", "BG_SPORTS_ARENA", listOf("ক্রিকেট", "ম্যাচ", "টুর্নামেন্ট", "বাংলাদেশ দল", "cricket", "trophy")),
        SeedSpec("svg_sport_football", "SVG Football Match", "ফুটবল গোল ও ক্লাব SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "GOAL", "BG_ELI5_EMERALD_STAGE", listOf("ফুটবল", "গোল", "লিগ", "ফাইনাল", "football", "soccer")),
        SeedSpec("svg_sport_medal", "SVG Champion Medal", "চ্যাম্পিয়ন পদক ও সম্মাননা SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "GOLD", "BG_MEMORIAL_GOLD", listOf("চ্যাম্পিয়ন", "স্বর্ণপদক", "সাফল্য", "রেকর্ড", "champion", "medal")),
        SeedSpec("svg_sport_stadium", "SVG Stadium Crowd", "স্টেডিয়াম ও ক্রীড়া আসর SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "CUP", "BG_GLASS_NAVY_RAYS", listOf("স্টেডিয়াম", "কাপ", "দল", "অলিম্পিক কমিটি", "stadium", "committee")),
        SeedSpec("svg_sport_coach", "SVG Team Captain", "দলীয় অধিনায়ক ও ক্রীড়াসংঘ SVG", AnimatedStickerKind.SVG_ATHLETE_SPORTS, "CAP", "BG_COSMOS_NEBULA", listOf("অধিনায়ক", "কোচ", "ফেডারেশন", "ক্লাবের", "captain", "team")),

        // 4. SVG_PARLIAMENT_CIVIC (7 seeds)
        SeedSpec("svg_gov_ministry", "SVG Ministry Interior", "স্বরাষ্ট্র ও প্রতিরক্ষা মন্ত্রণালয় SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "GOV", "BG_PARLIAMENT_GOLD", listOf("মন্ত্রণালয়", "স্বরাষ্ট্র মন্ত্রণালয়", "প্রতিরক্ষামন্ত্রী", "সরকার", "সরকারি", "ministry", "government")),
        SeedSpec("svg_gov_parliament", "SVG Parliament House", "জাতীয় সংসদ ও আইন SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "LAW", "BG_GLASS_NAVY_RAYS", listOf("সংসদ", "আইন", "বিল", "উপদেষ্টা", "প্রধানমন্ত্রী", "parliament", "law")),
        SeedSpec("svg_gov_election", "SVG Vote & Election", "নির্বাচন ও ভোটকেন্দ্র SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "VOTE", "BG_POL_AMBER_SUMMIT_STAGE", listOf("নির্বাচন", "ভোট", "আসন", "প্রার্থী", "ব্যালট", "election", "vote")),
        SeedSpec("svg_gov_court", "SVG High Court Order", "আদালত ও বিচার বিভাগ SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "JDG", "BG_JUSTICE_SCALE", listOf("আদালত", "বিচার", "হাইকোর্ট", "রায়", "মামলা", "court", "verdict")),
        SeedSpec("svg_gov_policy", "SVG State Gazette", "রাষ্ট্রীয় প্রজ্ঞাপন ও নীতি SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "DOC", "BG_DOC_ARCHIVE_ROYAL", listOf("প্রজ্ঞাপন", "নির্দেশ", "নীতি", "সিদ্ধান্ত", "বাজেট", "gazette", "policy")),
        SeedSpec("svg_gov_diplomat", "SVG Diplomatic Summit", "কূটনৈতিক বৈঠক ও চুক্তি SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "SUM", "BG_POL_PASTEL_SKY_STAGE", listOf("বৈঠক", "সম্মেলন", "চুক্তি", "কূটনীতি", "summit", "treaty")),
        SeedSpec("svg_gov_civic", "SVG Municipal Civic", "সিটি কর্পোরেশন ও প্রশাসন SVG", AnimatedStickerKind.SVG_PARLIAMENT_CIVIC, "ADM", "BG_STUDIO_DESK", listOf("প্রশাসন", "উপজেলা", "জেলা", "কমিটি", "সংস্থা", "administration", "civic")),

        // 5. SVG_FINANCE_CHART (7 seeds)
        SeedSpec("svg_fin_number", "SVG Exact Stat Chart", "সঠিক সংখ্যা ও পরিসংখ্যান SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "100", "BG_DATA_MATRIX_DARK", listOf("১০০", "১০০%", "একশো", "শতাংশ", "সংখ্যা", "পরিসংখ্যান", "হিসাব", "percent", "stats", "data")),
        SeedSpec("svg_fin_billion", "SVG Budget & Crores", "কোটি টাকা ও বাজেট চার্ট SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "BDT", "BG_LUXURY_GOLD_OBSIDIAN", listOf("টাকা", "কোটি", "লাখ", "হাজার", "বাজেট", "ডলার", "money", "crore", "budget")),
        SeedSpec("svg_fin_market", "SVG Market Price", "বাজার ও নিত্যপণ্য দাম SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "MKT", "BG_STOCK_MATRIX", listOf("বাজার", "দাম", "মূল্যবৃদ্ধি", "শেয়ার", "অর্থনীতি", "market", "price", "economy")),
        SeedSpec("svg_fin_growth", "SVG GDP Growth", "প্রবৃদ্ধি ও আয় রেখা SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "GDP", "BG_FACT_TACTICAL_GRID_MINT", listOf("প্রবৃদ্ধি", "জিডিপি", "আয়", "রেমিট্যান্স", "রপ্তানি", "growth", "gdp")),
        SeedSpec("svg_fin_survey", "SVG Poll & Survey", "জরিপ ও তথ্য বিশ্লেষণ SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "DAT", "BG_HOLO_CYBER_AURORA", listOf("জরিপ", "তথ্যমতে", "রিপোর্ট", "গবেষণা", "তালিকা", "survey", "report")),
        SeedSpec("svg_fin_loss", "SVG Deficit & Damage", "ক্ষয়ক্ষতি ও লোকসান চার্ট SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "DEF", "BG_CRIME_SIREN", listOf("ক্ষয়ক্ষতি", "ক্ষতিগ্রস্ত", "ক্ষতি", "লোকসান", "ঘাটতি", "damage", "loss")),
        SeedSpec("svg_fin_bank", "SVG Banking Reserve", "ব্যাংক ও রিজার্ভ সূচক SVG", AnimatedStickerKind.SVG_FINANCE_CHART, "BNK", "BG_GLASS_NAVY_RAYS", listOf("ব্যাংক", "ঋণ", "রিজার্ভ", "বিনিয়োগ", "ট্যাক্স", "bank", "investment")),

        // 6. SVG_PEOPLE_CROWD (7 seeds)
        SeedSpec("svg_ppl_toll", "SVG Casualties Count", "জনসংখ্যা ও প্রাণহানি সংখ্যা SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "PPL", "BG_PEOPLE_COMMUNITY", listOf("জন", "মানুষ", "সদস্য", "নাগরিক", "জনতা", "people", "members")),
        SeedSpec("svg_ppl_youth", "SVG Youth Movement", "যুব সমাজ ও তরুণ SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "YTH", "BG_ELI5_EMERALD_STAGE", listOf("যুব", "তরুণ", "আন্দোলন", "ছাত্র", "শিক্ষার্থী", "youth", "students")),
        SeedSpec("svg_ppl_refugee", "SVG Displaced Residents", "শরণার্থী ও বাসিন্দা SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "RES", "BG_STORY_CROWD_INQUIRY", listOf("শরণার্থী", "বাসিন্দা", "বাস্তুচ্যুত", "আশ্রয়", "পরিবার", "refugee", "residents")),
        SeedSpec("svg_ppl_workers", "SVG Factory Workers", "শ্রমিক ও কর্মজীবী SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "WRK", "BG_STORY_PROFESSION_WORK", listOf("শ্রমিক", "কর্মী", "কর্মসংস্থান", "চাকরি", "বেতন", "worker", "labor")),
        SeedSpec("svg_ppl_voters", "SVG Citizens Rally", "নাগরিক সমাবেশ ও ঐক্য SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "CIT", "BG_POL_MINT_UNITY_STAGE", listOf("সমাবেশ", "মিছিল", "জনসভা", "ঐক্য", "জনগণ", "rally", "citizens")),
        SeedSpec("svg_ppl_family", "SVG Family & Kids", "পরিবার ও শিশু SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "FAM", "BG_VILLAGE_DAWN", listOf("পরিবার", "শিশু", "সন্তান", "স্বজন", "নারী", "family", "children")),
        SeedSpec("svg_ppl_survivors", "SVG Trapped & Evac", "আটকা পড়া ও সরিয়ে নেওয়া SVG", AnimatedStickerKind.SVG_PEOPLE_CROWD, "EVAC", "BG_SEARCHLIGHT", listOf("আটকা", "আটক", "সরিয়ে", "খোঁজ", "নিখোঁজ", "evacuate", "trapped")),

        // 7. SVG_NEWS_MIC_PRESS (7 seeds)
        SeedSpec("svg_mic_brief", "SVG Press Briefing", "সংবাদ সম্মেলন ও ব্রিফিং SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "MIC", "BG_PRESS_DESK", listOf("ব্রিফিং", "সংবাদমাধ্যম", "সংবাদ", "সাংবাদিক", "বক্তব্য", "press", "briefing")),
        SeedSpec("svg_mic_quote", "SVG Official Statement", "সরকারি বিবৃতি ও নিশ্চিত SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "SAY", "BG_STUDIO_DESK", listOf("জানিয়েছেন", "নিশ্চিত করেছেন", "বলেছেন", "জানান", "তথ্য", "statement", "confirmed")),
        SeedSpec("svg_mic_desk", "SVG Desk Report", "ডেস্ক রিপোর্ট ও ব্রেকিং SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "DESK", "BG_NEWS_CLIPPING_DARK", listOf("ডেস্ক রিপোর্ট", "প্রতিবেদন", "প্রতিবেদক", "বিস্তারিত", "রিপোর্ট", "desk", "report")),
        SeedSpec("svg_mic_announce", "SVG Public Alert Mic", "ঘোষণা ও জনসচেতনতা মাইক SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "ANN", "BG_PODCAST_STUDIO_NEON", listOf("ঘোষণা", "মাইকিং", "সতর্ক", "বার্তা", "সাক্ষাৎকার", "announce", "interview")),
        SeedSpec("svg_mic_ispr", "SVG Defense Press", "আন্তঃবাহিনী সংবাদ বিজ্ঞপ্তি SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "ISPR", "BG_DEF_COMMAND_BUNKER", listOf("আন্তঃবাহিনী", "আইএসপিআর", "সংবাদ বিজ্ঞপ্তি", "জনসংযোগ", "ispr", "release")),
        SeedSpec("svg_mic_social", "SVG Channel Broadcast", "চ্যানেল ও সম্প্রচার SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "LIVE", "BG_BREAKING_RED", listOf("চ্যানেল", "সম্প্রচার", "লাইভ", "অনলাইন", "সাবস্ক্রাইব", "broadcast", "channel")),
        SeedSpec("svg_mic_roast", "SVG Satire Commentary", "বক্তব্য বিশ্লেষণ ও মন্তব্য SVG", AnimatedStickerKind.SVG_NEWS_MIC_PRESS, "CMT", "BG_MOTION_PRISM_2D", listOf("মন্তব্য", "বক্তা", "উপস্থাপক", "আলোচনা", "প্রশ্ন", "commentary", "speaker")),

        // 8. SVG_CRISIS_SHIELD (7 seeds)
        SeedSpec("svg_cri_blast", "SVG Explosion Warning", "বিস্ফোরণ ও বিপদ সতর্কতা SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "BLST", "BG_CRIME_SIREN", listOf("বিস্ফোরণ", "বিস্ফোরক", "বোমা", "আগুন", "অগ্নিকাণ্ড", "explosion", "blast")),
        SeedSpec("svg_cri_sabotage", "SVG Sabotage & Probe", "নাশকতা ও তদন্ত বর্ম SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "INV", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("নাশকতা", "তদন্ত", "খতিয়ে", "আশঙ্কা", "নিরাপত্তা ব্যবস্থা", "sabotage", "investigation")),
        SeedSpec("svg_cri_war", "SVG War & Conflict", "যুদ্ধ ও সংঘর্ষ সতর্কতা SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "WAR", "BG_AMBUSH_FOREST", listOf("যুদ্ধ", "সংঘর্ষ", "গোলাগুলি", "হামলা", "আক্রমণ", "war", "attack")),
        SeedSpec("svg_cri_security", "SVG Security Shield", "নিরাপত্তা ও সুরক্ষা বর্ম SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "SEC", "BG_DEF_AIRSPACE_RADAR", listOf("নিরাপত্তা", "সুরক্ষা", "জানমাল", "সতর্কাবস্থায়", "প্রতিরক্ষা", "security", "safety")),
        SeedSpec("svg_cri_crime", "SVG Police & Arrest", "পুলিশ ও অপরাধ দমন SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "POL", "BG_STORY_POLICE_PATROL", listOf("পুলিশ", "গ্রেপ্তার", "মামলা", "অপরাধ", "ছিনতাই", "police", "crime")),
        SeedSpec("svg_cri_cyber", "SVG Cyber Threat Shield", "সাইবার হামলা ও জালিয়াতি SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "CYB", "BG_STORY_DIGITAL_FRAUD_LAB", listOf("সাইবার", "হ্যাকিং", "প্রতারণা", "জালিয়াতি", "ফাঁদ", "cyber", "scam")),
        SeedSpec("svg_cri_urgent", "SVG Emergency Concern", "গভীর উদ্বেগ ও জরুরি SVG", AnimatedStickerKind.SVG_CRISIS_SHIELD, "URG", "BG_BREAKING_RED", listOf("উদ্বেগ", "ভয়াবহ", "হুঁশিয়ারি", "জরুরি", "বিপদ", "urgent", "concern")),

        // 9. SVG_MEDICAL_AID (7 seeds)
        SeedSpec("svg_med_injured", "SVG Injured Aid", "আহত ও জরুরি চিকিৎসা SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "AID", "BG_MEDICAL_CLEAN", listOf("আহত", "জরুরি বিভাগ", "চিকিৎসা", "রোগী", "হাসপাতাল", "injured", "hospital")),
        SeedSpec("svg_med_rescue", "SVG Rescue Workers", "উদ্ধারকর্মী ও তল্লাশি SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "RESC", "BG_HOSPITAL_PULSE", listOf("উদ্ধারকর্মী", "উদ্ধার", "তল্লাশি", "ফায়ার সার্ভিস", "অ্যাম্বুলেন্স", "rescue", "paramedic")),
        SeedSpec("svg_med_relief", "SVG Humanitarian Relief", "ত্রাণ ও মানবিক সহায়তা SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "HELP", "BG_PEOPLE_COMMUNITY", listOf("ত্রাণ", "সাহায্য", "সহায়তা", "মানবিক", "দান", "relief", "humanitarian")),
        SeedSpec("svg_med_doctor", "SVG Medical Team", "ডাক্তার ও স্বাস্থ্যকর্মী SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "DOC", "BG_MEDICAL_CLEAN", listOf("ডাক্তার", "চিকিৎসক", "নার্স", "স্বাস্থ্য", "মেডিকেল", "doctor", "medical")),
        SeedSpec("svg_med_pharma", "SVG Medicine & Vaccine", "ওষুধ ও টিকা SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "RX", "BG_FACT_TACTICAL_GRID_MINT", listOf("ওষুধ", "ভ্যাকসিন", "টিকা", "ফার্মেসি", "medicine", "vaccine")),
        SeedSpec("svg_med_burn", "SVG Burn & Trauma", "দগ্ধ ও ট্রমা কেয়ার SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "ICU", "BG_CRIME_SIREN", listOf("দগ্ধ", "জখম", "অসুস্থ", "আইসিইউ", "trauma", "burn")),
        SeedSpec("svg_med_control", "SVG Crisis Control", "পরিস্থিতি নিয়ন্ত্রণ ও সেবা SVG", AnimatedStickerKind.SVG_MEDICAL_AID, "CTRL", "BG_GLASS_NAVY_RAYS", listOf("পরিস্থিতি", "নিয়ন্ত্রণ", "অভিযান", "সেবা", "control", "response")),

        // 10. SVG_AI_BRAIN_NET (7 seeds)
        SeedSpec("svg_ai_core", "SVG AI Intelligence", "এআই ও কৃত্রিম বুদ্ধিমত্তা SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "AI", "BG_AI_MATRIX", listOf("এআই", "কৃত্রিম বুদ্ধিমত্তা", "অ্যালগরিদম", "প্রযুক্তি", "স্মার্ট", "ai", "neural")),
        SeedSpec("svg_ai_digital", "SVG Digital System", "ডিজিটাল ও সফটওয়্যার সিস্টেম SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "DIG", "BG_TECH_CIRCUIT", listOf("ডিজিটাল", "সফটওয়্যার", "কম্পিউটার", "অ্যাপ", "ওয়েবসাইট", "digital", "software")),
        SeedSpec("svg_ai_net", "SVG 5G Telecom Net", "নেটওয়ার্ক ও স্যাটেলাইট SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "NET", "BG_HOLO_CYBER_AURORA", listOf("নেটওয়ার্ক", "ইন্টারনেট", "৫জি", "স্যাটেলাইট", "সংযোগ", "network", "internet")),
        SeedSpec("svg_ai_data", "SVG Server & Cloud", "ডেটা সার্ভার ও ক্লাউড SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "DATA", "BG_DATA_MATRIX_DARK", listOf("সার্ভার", "ডেটা", "ক্লাউড", "তথ্যপ্রযুক্তি", "server", "cloud")),
        SeedSpec("svg_ai_science", "SVG Science & Lab", "বিজ্ঞান ও গবেষণা প্রযুক্তি SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "SCI", "BG_SPACE_ORBIT", listOf("বিজ্ঞান", "গবেষণা", "প্রযুক্তিগত", "আধুনিকায়ন", "science", "research")),
        SeedSpec("svg_ai_media", "SVG Camera & Studio", "মিডিয়া ও ডিজিটাল স্টুডিও SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "CAM", "BG_PODCAST_STUDIO_NEON", listOf("ক্যামেরা", "ভিডিও", "ফুটেজ", "সিসিটিভি", "মিডিয়া", "camera", "video")),
        SeedSpec("svg_ai_mobile", "SVG Smartphone & OTP", "মোবাইল ও অনলাইন সেবা SVG", AnimatedStickerKind.SVG_AI_BRAIN_NET, "APP", "BG_MOTION_PRISM_2D", listOf("মোবাইল", "ফোন", "অনলাইন", "ওটিপি", "mobile", "phone")),

        // 11. SVG_FACTORY_POWER (7 seeds)
        SeedSpec("svg_fac_plant", "SVG Explosive Factory", "সামরিক ও শিল্প কারখানা SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "FAC", "BG_POWER_GRID", listOf("কারখানা", "সামরিক কারখানা", "প্রাভা ইস্করা", "মিল", "শিল্প", "factory", "plant")),
        SeedSpec("svg_fac_garment", "SVG Garments Export", "গার্মেন্টস ও উৎপাদন SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "EXP", "BG_STORY_CLOTHING_TEXTILE", listOf("গার্মেন্টস", "পোশাক", "বস্ত্র", "উৎপাদন", "রপ্তানি", "garments", "industry")),
        SeedSpec("svg_fac_power", "SVG Power Grid", "বিদ্যুৎ ও লোডশেডিং SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "PWR", "BG_POWER_GRID", listOf("বিদ্যুৎ", "বিদ্যুত", "লোডশেডিং", "গ্রিড", "ট্রান্সফরমার", "power", "electricity")),
        SeedSpec("svg_fac_fuel", "SVG Gas & Fuel", "গ্যাস ও জ্বালানি তেল SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "GAS", "BG_ENERGY_INDUSTRY", listOf("গ্যাস", "জ্বালানি", "তেল", "ডিজেল", "সিলিন্ডার", "gas", "fuel")),
        SeedSpec("svg_fac_solar", "SVG Solar Energy", "সৌর ও নবায়নযোগ্য শক্তি SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "SOL", "BG_ELI5_EMERALD_STAGE", listOf("সৌর", "নবায়নযোগ্য", "শক্তি", "এনার্জি", "solar", "energy")),
        SeedSpec("svg_fac_infra", "SVG Construction Site", "নির্মাণ প্রকল্প ও অবকাঠামো SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "INF", "BG_CONSTRUCTION", listOf("নির্মাণ", "প্রকল্প", "অবকাঠামো", "ভবন", "কারখানাটির", "construction", "project")),
        SeedSpec("svg_fac_supply", "SVG Supply & Goods", "পণ্য উৎপাদন ও সরবরাহ SVG", AnimatedStickerKind.SVG_FACTORY_POWER, "SUP", "BG_BUSINESS_TOWER", listOf("পণ্য", "সরবরাহ", "নিত্যপণ্য", "মালামাল", "supply", "goods")),

        // 12. SVG_EDUCATION_BOOK (7 seeds)
        SeedSpec("svg_edu_school", "SVG School & Exam", "শিক্ষা ও পরীক্ষা SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "EDU", "BG_DOC_ARCHIVE_SEPIA", listOf("শিক্ষা", "স্কুল", "কলেজ", "বিশ্ববিদ্যালয়", "পরীক্ষা", "ফলাফল", "education", "exam")),
        SeedSpec("svg_edu_history", "SVG Archive Files", "ইতিহাস ও নথি আর্কাইভ SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "ARC", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("ইতিহাস", "নথি", "আর্কাইভ", "দলিল", "বই", "history", "archive")),
        SeedSpec("svg_edu_explain", "SVG ELI5 Guide", "সহজ ব্যাখ্যা ও গাইড SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "ELI5", "BG_ELI5_EMERALD_STAGE", listOf("সহজ ভাষায়", "ব্যাখ্যা", "টিপস", "কিভাবে", "অধ্যায়", "guide", "explain")),
        SeedSpec("svg_edu_islamic", "SVG Hadith & Faith", "হাদিস কুরআন ও ধর্মীয় বই SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "DEEN", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("হাদিস", "কুরআন", "মাদ্রাসা", "ইসলামিক", "মসজিদ", "নামাজ", "quran", "hadith")),
        SeedSpec("svg_edu_journal", "SVG Fact Notebook", "তথ্য খাতা ও সমীক্ষা SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "NOTE", "BG_STORY_NOTEBOOK_PARCHMENT_GRID", listOf("খাতা", "তালিকা", "নোট", "সমীক্ষা", "তথ্য", "notebook", "study")),
        SeedSpec("svg_edu_truth", "SVG Fact Check Book", "সত্য ও তথ্য যাচাই SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "FACT", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("সত্য", "যাচাই", "ফ্যাক্ট", "উদঘাটন", "জবানবন্দি", "fact", "verify")),
        SeedSpec("svg_edu_letter", "SVG Petition & Order", "চিঠি ও আবেদনপত্র SVG", AnimatedStickerKind.SVG_EDUCATION_BOOK, "LTR", "BG_STORY_DOCUMENT_LETTER", listOf("চিঠি", "পত্র", "আবেদন", "স্মারকলিপি", "letter", "petition")),

        // 13. SVG_CARGO_TRANSIT (7 seeds)
        SeedSpec("svg_tr_port", "SVG Port & Ship", "বন্দর ও জাহাজ বাণিজ্য SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "PORT", "BG_WATER_OCEAN", listOf("বন্দর", "জাহাজ", "লঞ্চ", "ফেরি", "আমদানি", "রপ্তানি", "port", "ship")),
        SeedSpec("svg_tr_navy", "SVG Naval Patrol", "নৌবাহিনী ও সমুদ্র টহল SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "NAVY", "BG_DEF_MARITIME_FLEET", listOf("নৌবাহিনী", "যুদ্ধজাহাজ", "ফ্রিগেট", "সাবমেরিন", "সাগর", "navy", "maritime")),
        SeedSpec("svg_tr_metro", "SVG Metro & Rail", "মেট্রোরেল ও ট্রেন SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "RAIL", "BG_STORY_TRAFFIC_METRO", listOf("রেল", "মেট্রোরেল", "ট্রেন", "স্টেশন", "বগি", "train", "metro")),
        SeedSpec("svg_tr_highway", "SVG Highway & Crash", "সড়ক পরিবহন ও দুর্ঘটনা SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "ROAD", "BG_HIGHWAY_NIGHT", listOf("সড়ক", "মহাসড়ক", "বাস", "গাড়ি", "যানবাহন", "দুর্ঘটনা", "road", "traffic")),
        SeedSpec("svg_tr_bridge", "SVG Bridge & Flyover", "সেতু ও ফ্লাইওভার SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "BRDG", "BG_RIVER_PADMA", listOf("সেতু", "ব্রিজ", "ফ্লাইওভার", "যোগাযোগ", "bridge", "flyover")),
        SeedSpec("svg_tr_cargo", "SVG Cargo Logistics", "পণ্য পরিবহন ও ডেলিভারি SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "CRGO", "BG_HIGHWAY_CONVOY", listOf("পরিবহন", "ডেলিভারি", "কার্গো", "যাত্রী", "cargo", "logistics")),
        SeedSpec("svg_tr_travel", "SVG Migration & Visa", "প্রবাস ও বিদেশ যাত্রা SVG", AnimatedStickerKind.SVG_CARGO_TRANSIT, "VISA", "BG_STORY_TRAVEL_ARC", listOf("প্রবাস", "বিদেশ", "সৌদি", "পাসপোর্ট", "ভিসা", "abroad", "visa")),

        // 14. SVG_CLIMATE_NATURE (7 seeds)
        SeedSpec("svg_clm_climate", "SVG Climate & Earth", "জলবায়ু ও পরিবেশ SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "ECO", "BG_STORY_CLIMATE_EARTH", listOf("জলবায়ু", "পরিবেশ", "প্রকৃতি", "দূষণ", "সবুজ", "climate", "environment")),
        SeedSpec("svg_clm_flood", "SVG Flood & River", "বন্যা ও নদী ভাঙন SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "FLD", "BG_FLOOD_STORM", listOf("বন্যা", "নদী", "পানি", "প্লাবন", "জলাবদ্ধতা", "flood", "river")),
        SeedSpec("svg_clm_storm", "SVG Cyclone & Rain", "ঝড় বৃষ্টি ও ঘূর্ণিঝড় SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "STRM", "BG_CYCLONE_EYE", listOf("ঝড়", "ঘূর্ণিঝড়", "বৃষ্টি", "বজ্রপাত", "আবহাওয়া", "storm", "cyclone")),
        SeedSpec("svg_clm_agri", "SVG Crops & Farmer", "কৃষি ফসল ও খাদ্য SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "FARM", "BG_STORY_FOOD_MARKET", listOf("কৃষি", "কৃষক", "ফসল", "ধান", "চাল", "খাদ্য", "agriculture", "crop")),
        SeedSpec("svg_clm_heat", "SVG Heatwave Sun", "তাপপ্রবাহ ও রোদ SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "HEAT", "BG_SUNRISE_HORIZON_VILLAGE", listOf("তাপপ্রবাহ", "তাপমাত্রা", "গ্রীষ্ম", "সূর্য", "heatwave", "temperature")),
        SeedSpec("svg_clm_forest", "SVG Forest & Wildlife", "সুন্দরবন ও বন্যপ্রাণী SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "WILD", "BG_HILLS_MIST", listOf("সুন্দরবন", "গাছ", "বন", "পাহাড়", "বাঘ", "forest", "wildlife")),
        SeedSpec("svg_clm_village", "SVG Village Home", "গ্রাম ও বসতবাড়ি SVG", AnimatedStickerKind.SVG_CLIMATE_NATURE, "HOME", "BG_STORY_VILLAGE_MORNING", listOf("গ্রাম", "বাড়ি", "ঘরবাড়ি", "আবাসন", "বসতি", "village", "housing")),

        // 15. SVG_TIMELINE_CLOCK (7 seeds)
        SeedSpec("svg_tim_year", "SVG Age & Years", "বছর ও বয়স সময়রেখা SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "YR", "BG_ELI5_TIMELINE_DARK", listOf("বছর", "বয়সী", "সাল", "সময়রেখা", "দশক", "year", "timeline")),
        SeedSpec("svg_tim_dawn", "SVG Morning Explosion", "ভোর ও সকালের সময় SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "AM", "BG_STORY_VILLAGE_MORNING", listOf("ভোরে", "সকালে", "শনিবার", "রোববার", "শুক্রবার", "বৃহস্পতিবার", "morning", "saturday")),
        SeedSpec("svg_tim_night", "SVG Midnight Event", "রাত ও অন্ধকার সময় SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "PM", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("রাত", "রাতে", "মধ্যরাত", "সন্ধ্যা", "night", "midnight")),
        SeedSpec("svg_tim_history", "SVG Era & Decade", "ঐতিহাসিক দিন ও তারিখ SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "DATE", "BG_TIME_VORTEX", listOf("১৯৭১", "২০২৪", "২০২৫", "৫ আগস্ট", "ডিসেম্বর", "মার্চ", "history", "date")),
        SeedSpec("svg_tim_waqt", "SVG Prayer Schedule", "পাঁচ ওয়াক্ত ও সময় SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "WAQT", "BG_STORY_FIVE_WAQT_NIGHT", listOf("পাঁচ ওয়াক্ত", "ফজর", "যোহর", "আসর", "মাগরিব", "এশা", "রমজান")),
        SeedSpec("svg_tim_countdown", "SVG Urgent Timer", "ঘণ্টা মিনিট ও জরুরি সময় SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "TIME", "BG_DATA_MATRIX_DARK", listOf("ঘণ্টা", "মিনিট", "সেকেন্ড", "দিন", "সপ্তাহ", "মাস", "hour", "time")),
        SeedSpec("svg_tim_since", "SVG Ongoing Duration", "এ পর্যন্ত ও ধারাবাহিক SVG", AnimatedStickerKind.SVG_TIMELINE_CLOCK, "SPAN", "BG_FACT_TACTICAL_GRID_MINT", listOf("এ পর্যন্ত", "শুরুর পর", "পর্যন্ত", "দীর্ঘ", "ধারাবাহিক", "since", "duration")),

        // 16. SVG_MEMORIAL_TRIBUTE (7 seeds)
        SeedSpec("svg_mem_killed", "SVG Killed Tribute", "নিহত ও প্রাণহানি শোক SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "RIP", "BG_MEMORIAL_GOLD", listOf("নিহত", "প্রাণহানি", "প্রাণ হারিয়েছেন", "মৃত্যু", "মারা", "শোক", "killed", "died")),
        SeedSpec("svg_mem_martyr", "SVG Martyr Honor", "শহীদ ও রাষ্ট্রীয় মর্যাদা SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "HON", "BG_PATRIOT_SUMMIT", listOf("শহীদ", "আত্মত্যাগ", "শ্রদ্ধা", "রাষ্ট্রীয় মর্যাদা", "শোক", "martyr", "tribute")),
        SeedSpec("svg_mem_athlete", "SVG Fallen Hero", "সাবেক খেলোয়াড় ও স্মরণ SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "MEM", "BG_MEMORIAL_GOLD", listOf("সাবেক", "মরদেহ", "লাশ", "দাফন", "দাহ", "স্মরণ", "memorial", "fallen")),
        SeedSpec("svg_mem_family", "SVG Grieving Family", "স্বজনদের কান্না ও শোক SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "GRF", "BG_VILLAGE_DAWN", listOf("স্বজন", "কান্না", "শোকাহত", "অনিশ্চয়তা", "আহাজারি", "grief", "family")),
        SeedSpec("svg_mem_candle", "SVG Vigil Candles", "মোমবাতি প্রজ্বলন ও দোয়া SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "VGL", "BG_STORY_MOSQUE_LANTERNS_DUSK", listOf("দোয়া", "মোনাজাত", "মাগফিরাত", "মোমবাতি", "candle", "prayer")),
        SeedSpec("svg_mem_justice", "SVG Justice for Victims", "ন্যায়বিচার ও শোক স্মরণ SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "JST", "BG_JUSTICE_SCALE", listOf("ন্যায়বিচার", "বিচার", "দাবি", "প্রতিবাদ", "স্মরণে", "justice", "victims")),
        SeedSpec("svg_mem_toll", "SVG Tragedy Counter", "মর্মান্তিক ঘটনা ও প্রাণক্ষয় SVG", AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE, "TOLL", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("মর্মান্তিক", "ট্র্যাজেডি", "শোকাবহ", "বিয়োগান্তক", "tragedy", "toll"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandSeeds(
            prefix = "svg50",
            seeds = seeds,
            category = StickerCategory.SVG_VECTOR
        )
    }
}
