package com.example.model

/**
 * Part 23 (424 Entries): 53 x 8 Finance, Coin Stack Growth, Loading Progress Bars, Tech Matrix,
 * AI Neural Graphs, Business Strategy & Crypto/Startup 2D Motion Graphics.
 */
object StickerCatalogPart23 {
    private data class TechFinTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            TechFinTheme("লভ্যাংশ ও মুদ্রা স্তূপ", "Profit Coin Stack", listOf("profit grow", "passive income", "লভ্যাংশ বৃদ্ধি", "অর্থ উপার্জন"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "BG_BUSINESS_TOWER"),
            TechFinTheme("ডেটা লোডিং প্রোগ্রেস", "System Loading Meter", listOf("system loading", "download progress", "ডেটা লোডিং", "লোডিং চলমান"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_DATA_MATRIX_DARK"),
            TechFinTheme("ক্লাউড নেটওয়ার্ক গ্রাফ", "Cloud Node Network", listOf("mesh network", "api graph", "ক্লাউড নেটওয়ার্ক", "নোড সংযোগ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_MOTION_PRISM_2D"),
            TechFinTheme("কাস্টমার আকর্ষণ ম্যাগনেট", "Lead Magnet Strategy", listOf("customer pull", "marketing hook", "ক্রেতা আকর্ষণ", "মার্কেটিং হুক"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_DUOTONE_STUDIO_2D"),
            TechFinTheme("শেয়ার বাজার ঊর্ধ্বগতি", "Bull Market Chart", listOf("bull run", "stock surge", "শেয়ার উত্থান", "বাজার সূচক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CHART_UP, "BG_STOCK_MATRIX"),
            TechFinTheme("দরপতন ও ক্ষতি সতর্ক", "Bear Drop Warning", listOf("market dip", "share loss", "দরপতন", "বাজার ধস"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PRICE_DROP_CHART, "BG_CRIME_SIREN"),
            TechFinTheme("বাজেট পাই শতাংশ", "Revenue Pie Chart", listOf("budget split", "market share", "বাজেট বিভাজন", "শতাংশ গ্রাফ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PIE_STATS_CHART, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("এআই রোবোটিক অটোমেশন", "AI Automation Loop", listOf("ai workflow", "robot tech", "অটোমেশন", "রোবটিক্স"), StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "BG_AI_MATRIX"),
            TechFinTheme("মেশিন লার্নিং স্নায়ু", "Neural Net Layer", listOf("neural model", "llm weights", "ডিপ লার্নিং", "এআই মডেল"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "BG_ML_NEURAL"),
            TechFinTheme("জিপিইউ ক্লাস্টার কাউন্ট", "GPU Compute Matrix", listOf("gpu cluster", "chip power", "জিপিইউ শক্তি", "প্রসেসর গ্রিড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            TechFinTheme("হাই-স্পিড সার্ভার র‍্যাক", "Data Center Server", listOf("cloud hosting", "server uptime", "সার্ভার আপটাইম", "ডেটা সেন্টার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_TECH_CIRCUIT"),
            TechFinTheme("স্যাটেলাইট সোলার লিংক", "Starlink Orbit Beam", listOf("satellite internet", "space link", "স্যাটেলাইট নেট", "অরবিট লিংক"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            TechFinTheme("ওয়াইফাই ও ৫জি সিগন্যাল", "5G Ultra Signal", listOf("5g speed", "fiber net", "৫জি গতি", "দ্রুত ইন্টারনেট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "BG_CYBER_BLUE"),
            TechFinTheme("কোডিং ল্যাপটপ অ্যাপ", "Software Code Build", listOf("app dev", "web coding", "অ্যাপ তৈরি", "কোডিং প্রজেক্ট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LAPTOP_CODE, "BG_TECH_CIRCUIT"),
            TechFinTheme("সাইবার ফিশিং সতর্কতা", "Cyber Threat Radar", listOf("phishing alert", "data breach", "তথ্য চুরি", "সাইবার নিরাপত্তা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_HACK, "BG_CRIME_SIREN"),
            TechFinTheme("ই-কমার্স অনলাইন অর্ডার", "E-Commerce Cart Boost", listOf("online sales", "checkout boom", "অনলাইন বিক্রি", "শপিং কার্ট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ECOMMERCE_CART, "BG_BUSINESS_TOWER"),
            TechFinTheme("পার্সেল কুরিয়ার ট্র্যাক", "Courier Logistics", listOf("fast shipping", "supply chain", "দ্রুত ডেলিভারি", "সাপ্লাই চেইন"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.DELIVERY_PARCEL, "BG_HIGHWAY_CONVOY"),
            TechFinTheme("বৈশ্বিক রপ্তানি বাণিজ্য", "Global Export Hub", listOf("forex reserve", "global market", "বৈদেশিক মুদ্রা", "রপ্তানি আয়"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GLOBE_TRADE, "BG_SPACE_ORBIT"),
            TechFinTheme("কর্পোরেট স্টার্টআপ অফিস", "Startup Growth Hub", listOf("tech startup", "unicorn firm", "স্টার্টআপ ব্যবসা", "উদ্যোক্তা হাব"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "BG_BUSINESS_TOWER"),
            TechFinTheme("ডিজিটাল পেমেন্ট কার্ড", "Fintech Card Pay", listOf("cashless pay", "fintech card", "ক্যাশলেস পেমেন্ট", "ডিজিটাল ব্যাংকিং"), StickerCategory.GOV_CARD, AnimatedStickerKind.ID_CARD_PASSPORT, "BG_GLASS_NAVY_RAYS"),
            TechFinTheme("কিউআর পেমেন্ট স্ক্যান", "QR Pay Instant", listOf("scan to pay", "merchant qr", "কিউআর পে", "তাৎক্ষণিক পেমেন্ট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("ফাইল সিঙ্ক এয়ারড্রপ", "P2P File Sync", listOf("file sync", "cloud share", "ফাইল সিঙ্ক", "ড্রপ শেয়ার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_MOTION_PRISM_2D"),
            TechFinTheme("ওয়েবসাইট এসইও সার্চ", "Web Search Ranking", listOf("seo rank", "google search", "সার্চ র‍্যাংকিং", "ওয়েব ট্রাফিক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("মুদ্রাস্ফীতি ও কর ট্যাগ", "Inflation Tax Meter", listOf("inflation rate", "tax hike", "মূল্যস্ফীতি", "ভ্যাট বৃদ্ধি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.INFLATION_TAG, "BG_POWER_GRID"),
            TechFinTheme("ব্যাংক ও রেমিট্যান্স কয়েন", "Remittance Cash Flow", listOf("remittance", "bank reserve", "রেমিট্যান্স প্রবাহ", "ব্যাংক রিজার্ভ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.MONEY_COIN, "BG_STOCK_MATRIX"),
            TechFinTheme("সবুজ এনার্জি ব্যাটারি", "EV Battery Charge", listOf("ev charge", "lithium battery", "ব্যাটারি চার্জ", "ইভি শক্তি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "BG_POWER_GRID"),
            TechFinTheme("মাইক্রোচিপ সেমিকন্ডাক্টর", "Semiconductor Silicon", listOf("semiconductor", "silicon chip", "সেমিকন্ডাক্টর", "মাইক্রোচিপ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "BG_TECH_CIRCUIT"),
            TechFinTheme("বড় অর্থনৈতিক সংখ্যা", "Trillion Stat Card", listOf("gdp growth", "revenue stat", "জিডিপি প্রবৃদ্ধি", "রাজস্ব হিসাব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_BUSINESS_TOWER"),
            TechFinTheme("পেমেন্ট সফল টিক", "Transaction Success", listOf("payment done", "verified transfer", "লেনদেন সফল", "ভেরিফায়েড পে"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("ক্রোনো টাইম মার্কেট", "Market Speed Timer", listOf("high frequency", "trading clock", "ট্রেডিং সময়", "দ্রুত লেনদেন"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX"),
            TechFinTheme("২০০ আইকিউ বিজনেস", "Smart Finance IQ", listOf("investing iq", "money rule", "বিনিয়োগ বুদ্ধি", "অর্থনীতি সূত্র"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_COSMOS_NEBULA"),
            TechFinTheme("নিয়ন রিং সাইবার লুপ", "Fintech Neon Ring", listOf("fintech halo", "digital ring", "ডিজিটাল রিং", "ফিনটেক লুপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_MOTION_PRISM_2D"),
            TechFinTheme("গার্মেন্টস ও শিল্প কারখানা", "Export Factory Plant", listOf("rmg sector", "industrial hub", "পোশাক শিল্প", "রপ্তানি কারখানা"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.FACTORY_INDUSTRY, "BG_CONSTRUCTION"),
            TechFinTheme("নিত্যপণ্য বাজার দর", "Commodity Price Watch", listOf("grocery rate", "market price", "নিত্যপণ্যের দাম", "বাজার দর"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GOODS_MARKET, "BG_POWER_GRID"),
            TechFinTheme("চাকরি ও টেক ক্যারিয়ার", "Tech Career Hiring", listOf("remote job", "it hiring", "আইটি চাকরি", "ক্যারিয়ার নিয়োগ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.JOB_CAREER, "BG_GLASS_NAVY_RAYS"),
            TechFinTheme("বিনিয়োগ চুক্তি হ্যান্ডশেক", "Merger & Deal Sign", listOf("partnership", "mou signed", "বাণিজ্য চুক্তি", "বিনিয়োগ সমঝোতা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HANDSHAKE, "BG_BUSINESS_TOWER"),
            TechFinTheme("তুলনা প্রো বনাম ফ্রি", "Free vs Pro Matrix", listOf("pricing tier", "plan compare", "প্ল্যান তুলনা", "ফ্রি বনাম প্রো"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("ধাপ ১-২-৩ স্টার্টআপ", "Startup Launch Steps", listOf("business plan", "startup step", "ব্যবসার ধাপ", "উদ্যোক্তা গাইড"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_COSMOS_NEBULA"),
            TechFinTheme("বিজনেস চেকলিস্ট টিপস", "Finance Checklist", listOf("audit checklist", "tax rules", "হিসাব চেকলিস্ট", "আয়কর নিয়ম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("মেগা টাইটেল বিজনেস", "Business Headline Slam", listOf("finance hook", "market alert", "বিজনেস টাইটেল", "বাজার শিরোনাম"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_KINETIC_STRIPES_2D"),
            TechFinTheme("উদ্যোক্তা উক্তি কার্ড", "Founder Quote Box", listOf("founder quote", "ceo insight", "সিইও উক্তি", "উদ্যোক্তার কথা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DOC_ARCHIVE_SEPIA"),
            TechFinTheme("স্টার্টআপ রকেট অরবিট", "Startup Rocket Launch", listOf("startup launch", "moonshot", "স্টার্টআপ রকেট", "দ্রুত উত্থান"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            TechFinTheme("ডিজাইন টুল ক্রপ ফ্রেম", "UI Layout Resize Frame", listOf("ui layout", "figma frame", "ডিজাইন ফ্রেম", "ইউআই লেআউট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_MOTION_PRISM_2D"),
            TechFinTheme("সার্ভার ডকুমেন্ট অডিট", "Financial Audit File", listOf("audit report", "balance sheet", "অডিট রিপোর্ট", "হিসাব নথি"), StickerCategory.GOV_CARD, AnimatedStickerKind.DOCUMENT_GAZETTE, "BG_GLASS_NAVY_RAYS"),
            TechFinTheme("অ্যাওয়ার্ড সেরা কোম্পানি", "Best Brand Trophy", listOf("top company", "brand award", "সেরা ব্র্যান্ড", "বাণিজ্য পুরস্কার"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_CELEBRATION_PARTY"),
            TechFinTheme("মেগাফোন সেলস ক্যাম্পেইন", "Flash Sale Megaphone", listOf("flash sale", "discount promo", "মেগা সেল", "অফার ঘোষণা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_KINETIC_STRIPES_2D"),
            TechFinTheme("গ্লিচ প্রাইস অ্যালার্ট", "Crypto Glitch Alert", listOf("crypto volatility", "bitcoin swing", "ক্রিপ্টো পরিবর্তন", "বিটকয়েন আপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            TechFinTheme("ড্রোন টেক ইনোভেশন", "Delivery Drone Tech", listOf("cargo drone", "tech uav", "ডেলিভারি ড্রোন", "প্রযুক্তি ড্রোন"), StickerCategory.TECH_MONEY, AnimatedStickerKind.DRONE_TECH, "BG_SPACE_ORBIT"),
            TechFinTheme("ডাটা ক্লাউড সার্ভার", "Enterprise Cloud Host", listOf("saas cloud", "hybrid server", "সাস ক্লাউড", "হোস্টিং সার্ভার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CLOUD_SERVER, "BG_AI_MATRIX"),
            TechFinTheme("গ্যাস ও জ্বালানি বাজার", "Energy Fuel Market", listOf("oil price", "lpg supply", "জ্বালানি দর", "গ্যাস বাজার"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.GAS_CYLINDER, "BG_POWER_GRID"),
            TechFinTheme("সিকিউর প্রাইভেসি সিল", "ISO Certified Stamp", listOf("iso certified", "data safe", "আইএসও সনদ", "নিরাপদ ডেটা"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            TechFinTheme("স্পার্কেল প্রিমিয়াম ব্যাজ", "Premium Sparkle Gold", listOf("premium tier", "vip badge", "প্রিমিয়াম ব্যাজ", "ভিআইপি কার্ড"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_DUOTONE_STUDIO_2D"),
            TechFinTheme("পিন ব্রাঞ্চ লোকেশন", "Store Branch Pin", listOf("store locator", "office branch", "শাখা ঠিকানা", "অফিস লোকেশন"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "BG_MAP_TACTICAL")
        ) // 53 themes

        val motions = listOf(
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Float" to "ফ্লোট" to StickerMotion.FLOAT,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE,
            "Bounce" to "বাউন্স" to StickerMotion.BOUNCE
        ) // 53 * 8 = 424 items

        val palettes = listOf(
            0xFF10B981L to 0xFFFACC15L,
            0xFF06B6D4L to 0xFF38BDF8L,
            0xFFF59E0BL to 0xFFFFFFFFL,
            0xFF2563EBL to 0xFF10B981L,
            0xFF8B5CF6L to 0xFF06B6D4L,
            0xFF0EA5E9L to 0xFFFDE047L,
            0xFFE11D48L to 0xFFFACC15L,
            0xFF14B8A6L to 0xFFFFFFFFL
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "tech23_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "T$num",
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
