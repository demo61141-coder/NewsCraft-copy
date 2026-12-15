package com.example.model

/**
 * Part 14 (420 Entries): Newsroom Clippings, Kinetic Headlines, World Nations, Diplomacy & Politics Pack.
 * Modeled after dynamic red-and-dark kinetic documentary & newspaper cutting explainers.
 */
object StickerCatalogPart14 {
    private data class NewsTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            NewsTheme("জাতীয় দৈনিক শিরোনাম", "National Daily Headline", listOf("daily news", "masthead", "জাতীয় দৈনিক", "সংবাদ শিরোনাম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK"),
            NewsTheme("সম্পাদকীয় কলাম কাটিং", "Editorial Column Cutout", listOf("editorial", "column", "সম্পাদকীয়", "কলাম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_PRESS_DESK"),
            NewsTheme("প্রথম পাতার মূল খবর", "Front Page Lead Story", listOf("front page", "lead story", "প্রথম পাতা", "মূল খবর"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK"),
            NewsTheme("সংবাদ সম্মেলন ফুটেজ", "Press Briefing Desk", listOf("press briefing", "conference", "সংবাদ সম্মেলন", "প্রেস ব্রিফিং"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MICROPHONE, "BG_STUDIO_DESK"),
            NewsTheme("লাইভ স্টুডিও ডেস্ক", "Broadcast Anchor Studio", listOf("anchor desk", "live telecast", "সম্প্রচার", "স্টুডিও ডেস্ক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_STUDIO_DESK"),
            NewsTheme("সংসদ ভবন বিতর্ক", "Parliament Floor Debate", listOf("parliament", "debate", "সংসদ", "বিল বিতর্ক"), StickerCategory.GOV_CARD, AnimatedStickerKind.GOVERNMENT_PARLIAMENT, "BG_PARLIAMENT_GOLD"),
            NewsTheme("কূটনৈতিক বৈঠক ও স্বাক্ষর", "Diplomatic Treaty Signing", listOf("treaty", "accord", "চুক্তি স্বাক্ষর", "সমঝোতা স্মারক"), StickerCategory.GOV_CARD, AnimatedStickerKind.HANDSHAKE, "BG_GLASS_NAVY_RAYS"),
            NewsTheme("শান্তি আলোচনা ও সংলাপ", "Peace Summit Dialogue", listOf("peace summit", "ceasefire", "যুদ্ধবিরতি", "শান্তি আলোচনা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_COSMOS_NEBULA"),
            NewsTheme("দক্ষিণ এশীয় কূটনীতি", "South Asian Diplomacy", listOf("saarc", "regional", "আঞ্চলিক", "প্রতিবেশী"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_MAP_TACTICAL"),
            NewsTheme("দুই রাষ্ট্রের সীমান্ত সমীকরণ", "Two-Nation Border Balance", listOf("geopolitics", "border equation", "ভূরাজনৈতিক", "সীমান্ত সমীকরণ"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_NEWS_CLIPPING_DARK"),
            NewsTheme("পশ্চিম ও পূর্ব সীমান্ত তুলনা", "East vs West Border Split", listOf("west east", "border divide", "পূর্ব পশ্চিম", "তুলনামূলক চিত্র"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_RADAR_OPS_DARK"),
            NewsTheme("আন্তর্জাতিক জাতিসংঘ বার্তা", "UN Global Resolution", listOf("united nations", "un resolution", "জাতিসংঘ", "আন্তর্জাতিক মহল"), StickerCategory.GOV_CARD, AnimatedStickerKind.GLOBE_TRADE, "BG_GLASS_NAVY_RAYS"),
            NewsTheme("পার্বত্য অঞ্চল শান্তি চুক্তি", "Hill Tracts Peace Accord", listOf("পার্বত্য চট্টগ্রাম", "রাঙ্গামাটি", "খাগড়াছড়ি", "শান্তিচুক্তি"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_HILLS_MIST"),
            NewsTheme("পাহাড় অশান্তির নেপথ্যে", "Behind Hill Unrest", listOf("পাহাড় অশান্ত", "অশান্তি", "নেপথ্যে"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_NEWS_CLIPPING_DARK"),
            NewsTheme("গোপন তথ্য ফাঁস", "Classified Leak Expose", listOf("expose", "whistleblower", "তথ্য ফাঁস", "নেপথ্য কাহিনী"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_NEWS_CLIPPING_DARK"),
            NewsTheme("ফ্যাক্ট-চেক ও গুজব প্রতিরোধ", "Anti-Rumor Fact Check", listOf("rumor", "hoax", "গুজব", "অপপ্রচার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_GLASS_NAVY_RAYS"),
            NewsTheme("জরুরি প্রশ্নবোধক শিরোনাম", "Urgent Why Headline", listOf("why banner", "সত্য উদঘাটন", "কেন এমন হলো"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_BREAKING_RED"),
            NewsTheme("সন্দেহের অবকাশ ও প্রশ্ন", "Cloud of Suspicion", listOf("suspicion", "mystery", "সন্দেহ", "ধোঁয়াশা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_SUNRISE_HORIZON_VILLAGE"),
            NewsTheme("সরকারি গেজেট প্রজ্ঞাপন", "Official Gazette Order", listOf("gazette", "circular", "প্রজ্ঞাপন", "পরিপত্র"), StickerCategory.GOV_CARD, AnimatedStickerKind.DOCUMENT_GAZETTE, "BG_COURT_SLATE"),
            NewsTheme("বিচার বিভাগীয় তদন্ত কমিশন", "Judicial Inquiry Panel", listOf("judicial", "commission", "তদন্ত কমিশন", "হাইকোর্ট বেঞ্চ"), StickerCategory.GOV_CARD, AnimatedStickerKind.COURT_JUSTICE, "BG_JUSTICE_SCALE"),
            NewsTheme("নির্বাচন ও গণভোট কার্ড", "Election Ballot Forecast", listOf("ballot", "referendum", "নির্বাচন কমিশন", "গণভোট"), StickerCategory.GOV_CARD, AnimatedStickerKind.VOTE_ELECTION, "BG_PARLIAMENT_GOLD"),
            NewsTheme("ট্রেজারি ও রাষ্ট্রীয় অর্থনীতি", "National Treasury Brief", listOf("treasury", "fiscal", "জাতীয় বাজেট", "রাজস্ব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.MONEY_COIN, "BG_STOCK_MATRIX"),
            NewsTheme("বৈদেশিক মুদ্রার রিজার্ভ", "Forex Reserve Chart", listOf("forex", "reserve", "রিজার্ভ", "বৈদেশিক মুদ্রা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CHART_UP, "BG_BUSINESS_TOWER"),
            NewsTheme("মূল্যস্ফীতি ও বাজার দর", "Inflation Price Watch", listOf("inflation", "consumer", "মূল্যস্ফীতি", "ভোক্তা অধিকার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.INFLATION_TAG, "BG_BREAKING_RED"),
            NewsTheme("দুর্নীতি দমন অভিযান", "Anti-Corruption Crackdown", listOf("corruption", "graft", "দুর্নীতি", "অনিয়ম"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HANDCUFFS_ARREST, "BG_CRIME_SIREN"),
            NewsTheme("অবৈধ অর্থপাচার ও ব্যাংক", "Money Laundering Probe", listOf("laundering", "offshore", "অর্থপাচার", "ব্যাংক খাত"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_NEWS_CLIPPING_DARK"),
            NewsTheme("সিসিটিভি ফুটেজ বিশ্লেষণ", "CCTV Evidence Frame", listOf("cctv frame", "footage", "সিসিটিভি ফুটেজ", "ভিডিও প্রমাণ"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.CCTV_CAMERA, "BG_CRIME_SIREN"),
            NewsTheme("রহস্যজনক নিখোঁজ সংবাদ", "Mystery Disappearance", listOf("missing", "disappear", "নিখোঁজ", "হদিস"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_SEARCHLIGHT"),
            NewsTheme("সন্ত্রাসবিরোধী অভিযান", "Counter-Terror Operation", listOf("counter-terror", "raid", "চিরুনি অভিযান", "জঙ্গিবিরোধী"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "BG_AMBUSH_FOREST"),
            NewsTheme("নৌবন্দর ও সামুদ্রিক বাণিজ্য", "Seaport Maritime Trade", listOf("chittagong port", "mongla", "চট্টগ্রাম বন্দর", "মোংলা বন্দর"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.RIVER_LAUNCH, "BG_RIVER_PADMA"),
            NewsTheme("বিমানবন্দর নিরাপত্তা তল্লাশি", "Airport Security Check", listOf("airport", "customs", "শাহজালাল", "কাস্টমস"), StickerCategory.AIR_SKY, AnimatedStickerKind.AIRPLANE, "BG_SKY_DAYLIGHT"),
            NewsTheme("সীমান্ত হাট ও স্থলবন্দর", "Land Port & Border Trade", listOf("benapole", "land port", "বেনাপোল", "স্থলবন্দর"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "BG_HIGHWAY_CONVOY"),
            NewsTheme("প্রবাসী রেমিট্যান্স যোদ্ধা", "Expat Remittance Flow", listOf("remittance", "expat", "প্রবাসী", "রেমিট্যান্স"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GLOBE_TRADE, "BG_COSMOS_NEBULA"),
            NewsTheme("পোশাক শিল্প ও রপ্তানি", "RMG Apparel Export", listOf("rmg", "garments", "পোশাক খাত", "গার্মেন্টস শিল্প"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.FACTORY_INDUSTRY, "BG_BUSINESS_TOWER"),
            NewsTheme("সড়ক মহাসড়ক অবরোধ", "Highway Blockade Alert", listOf("blockade", "gridlock", "মহাসড়ক অবরোধ", "তীব্র যানজট"), StickerCategory.CITY_ROAD, AnimatedStickerKind.HIGHWAY_ROAD, "BG_HIGHWAY_NIGHT"),
            NewsTheme("পদ্মা সেতু ও রেল সংযোগ", "Rail & Bridge Corridor", listOf("padma rail", "expressway", "পদ্মা সেতু", "এক্সপ্রেসওয়ে"), StickerCategory.CITY_ROAD, AnimatedStickerKind.BRIDGE_ARCH, "BG_CITY_SUNSET"),
            NewsTheme("বিদ্যুৎ ও জ্বালানি সংকট", "Energy Grid Crisis", listOf("power crisis", "load shedding", "জ্বালানি সংকট", "লোডশেডিং"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ELECTRIC_POWER, "BG_POWER_GRID"),
            NewsTheme("এলপিজি ও গ্যাস সরবরাহ", "Gas Pipeline Network", listOf("pipeline", "lpg", "গ্যাসলাইন", "এলপিজি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.GAS_CYLINDER, "BG_POWER_GRID"),
            NewsTheme("ধর্মীয় সম্প্রীতি ও উৎসব", "Religious Harmony & Eid", listOf("harmony", "eid festival", "ধর্মীয় সম্প্রীতি", "উৎসবমুখর"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.MOSQUE_ISLAMIC, "BG_ISLAMIC_NIGHT"),
            NewsTheme("উপমহাদেশীয় ইতিহাস অধ্যায়", "Subcontinent History", listOf("1971", "history archive", "মুক্তিযুদ্ধ", "ইতিহাস"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_PATRIOT_SUMMIT"),
            NewsTheme("সময়রেখা ধারাবাহিক ঘটনা", "Chronological Timeline", listOf("chronology", "events", "ঘটনাপ্রবাহ", "ধারাবাহিক"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_TIME_VORTEX"),
            NewsTheme("রাতারাতি পটপরিবর্তন", "Overnight Turning Point", listOf("turning point", "overnight", "পটপরিবর্তন", "নতুন মোড়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "BG_COSMOS_NEBULA"),
            NewsTheme("তিন স্তরের নিরাপত্তা ব্যবস্থা", "3-Tier Security Plan", listOf("3-tier", "protection", "তিন স্তরের", "নিরাপত্তা বলয়"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.CHECKLIST_PILLS, "BG_RADAR_OPS_DARK"),
            NewsTheme("প্রতিরক্ষা বাজেট তুলনা", "Defense Budget Compare", listOf("military budget", "spending", "প্রতিরক্ষা বাজেট", "ব্যয়"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PIE_STATS_CHART, "BG_MILITARY_GRID"),
            NewsTheme("সাইবার প্রতিরক্ষা ও গোপনীয়তা", "Cyber Defense Watch", listOf("cyber security", "firewall", "সাইবার নিরাপত্তা", "তথ্য সুরক্ষা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_HACK, "BG_DATA_MATRIX_DARK"),
            NewsTheme("জনপ্রতিনিধি ও নাগরিক সংলাপ", "Citizen Townhall Voice", listOf("townhall", "citizen voice", "নাগরিক সংলাপ", "জনমত"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CROWD_PEOPLE, "BG_PEOPLE_COMMUNITY"),
            NewsTheme("শিক্ষা ও যুবসমাজের দাবি", "Campus & Youth Voice", listOf("campus", "youth", "ক্যাম্পাস", "তরুণ প্রজন্ম"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.STUDENT_YOUTH, "BG_COSMOS_NEBULA"),
            NewsTheme("জলবায়ু ও ঘূর্ণিঝড় পূর্বাভাস", "Cyclone & Climate Alert", listOf("bay of bengal", "cyclone", "বঙ্গোপসাগর", "লঘুচাপ"), StickerCategory.WATER_SKY, AnimatedStickerKind.STORM_RAIN, "BG_CYCLONE_EYE"),
            NewsTheme("নদীভাঙন ও বাঁধ রক্ষা", "Riverbank Erosion Aid", listOf("erosion", "embankment", "নদীভাঙন", "বেড়িবাঁধ"), StickerCategory.WATER_SKY, AnimatedStickerKind.DAM_WATERFALL, "BG_FLOOD_STORM"),
            NewsTheme("খাদ্য নিরাপত্তা ও কৃষি", "Food Security Harvest", listOf("food security", "bumber", "খাদ্য নিরাপত্তা", "বাম্পার ফলন"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.AGRICULTURE_CROP, "BG_VILLAGE_DAWN"),
            NewsTheme("স্বাস্থ্য ও জরুরি ত্রাণ", "Emergency Relief Drive", listOf("medical camp", "relief team", "মেডিকেল ক্যাম্প", "ত্রাণ তৎপরতা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HEART_DONATE, "BG_MEDICAL_CLEAN"),
            NewsTheme("ক্রিকেট ও আন্তর্জাতিক জয়", "Victory Trophy Highlight", listOf("victory", "champions", "বিজয়", "টাইগার্স"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY, "BG_SPORTS_ARENA"),
            NewsTheme("আকাশসীমা ও স্যাটেলাইট লিংক", "Stratosphere Comms", listOf("stratosphere", "link", "আকাশ যোগাযোগ", "উপগ্রহ"), StickerCategory.AIR_SKY, AnimatedStickerKind.SATELLITE, "BG_SPACE_ORBIT"),
            NewsTheme("ব্রেকিং নিউজ ফ্ল্যাশ কার্ড", "Breaking News Flash", listOf("flash news", "breaking update", "ব্রেকিং ফ্ল্যাশ", "এইমাত্র পাওয়া"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_BREAKING_RED"),
            NewsTheme("নিউজ বুলেটিন সাবস্ক্রাইব", "Bulletin Follow CTA", listOf("bulletin", "follow channel", "বুলেটিন", "সাবস্ক্রাইব"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_SOCIAL_NEON"),
            NewsTheme("মন্তব্য ও জনমত জরিপ", "Opinion Poll Highlight", listOf("poll", "viewer vote", "জনমত জরিপ", "আপনার মতামত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_GLASS_NAVY_RAYS"),
            NewsTheme("তীর চিহ্ন ফোকাস পয়েন্ট", "Kinetic Arrow Callout", listOf("pointer arrow", "focus spot", "দিকনির্দেশক", "ফোকাস পয়েন্ট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_COSMOS_NEBULA"),
            NewsTheme("গ্লিচ ব্রেকিং ট্রানজিশন", "Glitch Signal Cut", listOf("glitch cut", "signal loss", "সিগন্যাল বিঘ্ন", "গ্লিচ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            NewsTheme("তথ্যসূত্র অনুমোদন সিল", "Verified Fact Stamp", listOf("fact verified", "confirmed", "সত্যতা নিশ্চিত", "প্রমাণিত"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_DATA_MATRIX_DARK"),
            NewsTheme("গুরুত্বপূর্ণ ডকুমেন্টারি অধ্যায়", "Documentary Chapter Card", listOf("chapter", "part", "অধ্যায়", "পর্ব"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_NEWS_CLIPPING_DARK")
        ) // 60 themes

        val styles = listOf(
            "Breaking" to "ব্রেকিং",
            "Desk" to "ডেস্ক",
            "Report" to "রিপোর্ট",
            "Story" to "স্টোরি",
            "Reel" to "রিল",
            "Doc" to "ডক",
            "Focus" to "ফোকাস"
        ) // 60 * 7 = 420 items!

        val palettes = listOf(
            0xFFE11D48L to 0xFFFFFFFFL,
            0xFFDC2626L to 0xFFFACC15L,
            0xFF2563EBL to 0xFF38BDF8L,
            0xFF10B981L to 0xFFFACC15L,
            0xFFF59E0BL to 0xFFE11D48L,
            0xFF7C3AEDL to 0xFF38BDF8L,
            0xFF0EA5E9L to 0xFFFFFFFFL
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "news14_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "N$num",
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
