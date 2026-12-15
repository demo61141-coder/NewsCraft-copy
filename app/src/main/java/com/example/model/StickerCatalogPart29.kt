package com.example.model

/**
 * Part 29 (448 Entries = 56 x 8): Executive Finance, Gold Markets, Crypto Gems & Corporate Briefings.
 */
object StickerCatalogPart29 {
    private data class BizTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            BizTheme("স্বর্ণের বাজারদর রেকর্ড", "Gold Bullion Surge", listOf("gold market", "bullion price", "স্বর্ণের দাম", "গোল্ড মার্কেট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOLD_CROWN_VIP, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("ক্রিপ্টো ডায়মন্ড হোল্ড", "Crypto Diamond Vault", listOf("crypto gem", "bitcoin vault", "ক্রিপ্টো জেম", "ডায়মন্ড হোল্ড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("বৈদেশিক মুদ্রার রিজার্ভ", "Forex Reserve Lock", listOf("forex reserve", "central bank", "রিজার্ভ তহবিল", "কেন্দ্রীয় ব্যাংক"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CYBER_LOCK_VAULT, "BG_BUSINESS_TOWER"),
            BizTheme("শেয়ার সূচক গ্রোথ পিক", "Stock Index Rally", listOf("bull market", "nasdaq rally", "শেয়ার সূচক", "বাজার তেজি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CHART_UP, "BG_STOCK_MATRIX"),
            BizTheme("ব্যাংক ঋণ সুদের হার", "Bank Interest Rate", listOf("interest rate", "fiscal policy", "সুদের হার", "ব্যাংক ঋণ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.NUMBER_STAT_POP, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("কর্পোরেট মার্জার চুক্তি", "Corporate Merger Deal", listOf("merger deal", "acquisition", "কর্পোরেট চুক্তি", "মার্জার"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HANDSHAKE, "BG_BUSINESS_TOWER"),
            BizTheme("মুদ্রাস্ফীতি মূল্য পতন", "Inflation Drop Alert", listOf("market dip", "inflation slide", "দরপতন", "মুদ্রাস্ফীতি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PRICE_DROP_CHART, "BG_BREAKING_RED"),
            BizTheme("মেগা বাজেট বরাদ্দ", "National Budget Allocation", listOf("national budget", "treasury bill", "জাতীয় বাজেট", "অর্থ বরাদ্দ"), StickerCategory.GOV_CARD, AnimatedStickerKind.GOVERNMENT_PARLIAMENT, "BG_PARLIAMENT_GOLD"),
            BizTheme("বিনিয়োগ রিটার্ন কয়েন", "ROI Coin Growth", listOf("roi growth", "dividend yield", "বিনিয়োগ লাভ", "ডিভিডেন্ড"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("বিশ্ব বাণিজ্য সংযোগ", "Global Export Corridor", listOf("export corridor", "world trade", "রপ্তানি বাণিজ্য", "বিশ্ব বাজার"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            BizTheme("ইউনিকর্ন স্টার্টআপ তহবিল", "Unicorn Funding Round", listOf("seed round", "venture capital", "ভেঞ্চার ক্যাপিটাল", "স্টার্টআপ ফান্ড"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("রেমিট্যান্স প্রবাহ বৃদ্ধি", "Remittance Inflow", listOf("remittance flow", "foreign wage", "রেমিট্যান্স", "প্রবাসী আয়"), StickerCategory.TECH_MONEY, AnimatedStickerKind.MONEY_COIN, "BG_BUSINESS_TOWER"),
            BizTheme("ট্যাক্স ও ভ্যাট কমপ্লায়েন্স", "Tax & Audit Stamp", listOf("tax audit", "revenue seal", "কর নিরীক্ষা", "রাজস্ব বোর্ড"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            BizTheme("বন্দর কনটেইনার কার্গো", "Maritime Cargo Port", listOf("cargo ship", "sea port", "সমুদ্র বন্দর", "পণ্য খালাস"), StickerCategory.RIVER_BOAT, AnimatedStickerKind.GLOBE_TRADE, "BG_WATER_OCEAN"),
            BizTheme("পাই চার্ট সেক্টর শেয়ার", "Sector Market Share", listOf("market share", "pie breakdown", "বাজার হিস্যা", "সেক্টর বিশ্লেষণ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PIE_STATS_CHART, "BG_GLASS_NAVY_RAYS"),
            BizTheme("আর্থিক অডিট স্ক্যানার", "Forensic Audit Lens", listOf("balance sheet", "audit probe", "অর্থ অডিট", "ব্যালেন্স শিট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_DOC_ARCHIVE_ROYAL"),
            BizTheme("এক্সক্লুসিভ ইকোনমি হেডলাইন", "Economy Desk Headline", listOf("economy desk", "financial times", "অর্থনীতি ডেস্ক", "বাণিজ্য শিরোনাম"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK"),
            BizTheme("আন্তর্জাতিক ক্রেডিট রেটিং", "Sovereign Credit Medal", listOf("credit rating", "aaa tier", "ক্রেডিট রেটিং", "অর্থনৈতিক মান"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("ব্লকচেইন লেজার ভল্ট", "Blockchain Vault Security", listOf("blockchain node", "smart contract", "ব্লকচেইন", "স্মার্ট চুক্তি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "BG_DATA_MATRIX_DARK"),
            BizTheme("বিজনেস লিডার উক্তি", "CEO Keynote Quote", listOf("ceo quote", "founder note", "সিইও বক্তব্য", "উদ্যোক্তা উক্তি"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("ই-কমার্স চেকআউট গ্রোথ", "E-Commerce Checkout", listOf("online shop", "digital cart", "অনলাইন ব্যবসা", "ই-কমার্স"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_MOTION_PRISM_2D"),
            BizTheme("পেমেন্ট কিউআর স্ক্যানার", "Merchant QR Payment", listOf("qr payment", "cashless pay", "কিউআর পেমেন্ট", "ডিজিটাল লেনদেন"), StickerCategory.TECH_MONEY, AnimatedStickerKind.QR_SCAN_CARD, "BG_HOLO_CYBER_AURORA"),
            BizTheme("শিল্পকারখানা বিদ্যুৎ গ্রিড", "Industrial Power Grid", listOf("factory power", "heavy industry", "শিল্প উৎপাদন", "বিদ্যুৎ গ্রিড"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ELECTRIC_POWER, "BG_POWER_GRID"),
            BizTheme("অর্থনৈতিক মাইলফলক ২০৩০", "Fiscal Milestone Arc", listOf("vision 2030", "gdp milestone", "জিডিপি লক্ষ্য", "অর্থনৈতিক যুগ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL"),
            BizTheme("পণ্য সরবরাহ চেইন", "Supply Chain Link", listOf("supply chain", "logistics hub", "সাপ্লাই চেইন", "লজিস্টিকস"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_HIGHWAY_CONVOY"),
            BizTheme("এক্সিকিউটিভ কনফারেন্স মাইক", "Investor Summit Mic", listOf("earnings call", "investor brief", "বিনিয়োগ সম্মেলন", "বার্ষিক সভা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_PODCAST_STUDIO_NEON"),
            BizTheme("গোল্ডেন স্টার সার্ভিস", "Five Star Enterprise", listOf("five star", "top brand", "সেরা ব্র্যান্ড", "মানসম্মত সেবা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("আর্থিক লক্ষ্য টাইমার", "Fiscal Quarter Clock", listOf("quarter end", "fiscal deadline", "ত্রৈমাসিক হিসাব", "আর্থিক সময়সীমা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_CINEMA_NOIR_SPOTLIGHT"),
            BizTheme("ভোক্তা চাহিদা ম্যাগনেট", "Consumer Demand Pull", listOf("brand loyalty", "buyer magnet", "ক্রেতা আকর্ষণ", "বাজার চাহিদা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_DUOTONE_STUDIO_2D"),
            BizTheme("জ্বালানি ও গ্যাস আমদানি", "LNG & Energy Reserve", listOf("lng terminal", "fuel price", "জ্বালানি তেল", "গ্যাস আমদানি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.GAS_CYLINDER, "BG_POWER_GRID"),
            BizTheme("কর্পোরেট হেডকোয়ার্টার টাওয়ার", "Financial District Tower", listOf("skyline tower", "corporate hq", "বাণিজ্য ভবন", "কর্পোরেট অফিস"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BUSINESS_OFFICE, "BG_BUSINESS_TOWER"),
            BizTheme("কর্মসংস্থান ও কর্পোরেট নিয়োগ", "Executive Talent Hire", listOf("talent hire", "corporate jobs", "নিয়োগ বিজ্ঞপ্তি", "চাকরি বাজার"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.JOB_CAREER, "BG_PEOPLE_COMMUNITY"),
            BizTheme("রপ্তানি পোশাক খাত", "Apparel Export Surge", listOf("garment export", "textile hub", "পোশাক খাত", "তৈরি পোশাক"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOODS_MARKET, "BG_BUSINESS_TOWER"),
            BizTheme("ডলার বনাম টাকা তুলনা", "Currency Exchange Compare", listOf("dollar rate", "fx compare", "ডলারের দাম", "মুদ্রা বিনিময়"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_STOCK_MATRIX"),
            BizTheme("আর্থিক প্রতিবেদন টেবিল", "Quarterly Ledger Table", listOf("annual report", "fiscal table", "বার্ষিক হিসাব", "আর্থিক প্রতিবেদন"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_DOC_ARCHIVE_ROYAL"),
            BizTheme("কর্পোরেট লাইভ টিকার", "Stock Ticker Live", listOf("wall street", "market ticker", "মার্কেট লাইভ", "স্টক টিকার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("ইনোভেশন আইডিয়া পেটেন্ট", "Startup Patent Spark", listOf("business idea", "patent filed", "ব্যবসায়িক আইডিয়া", "নতুন উদ্যোগ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_HOLO_CYBER_AURORA"),
            BizTheme("অবৈধ অর্থ পাচার প্রতিরোধ", "Anti-Money Laundering", listOf("aml alert", "fraud block", "অর্থপাচার", "দুর্নীতি রোধ"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.STAMP_REJECT_X, "BG_BREAKING_RED"),
            BizTheme("স্মার্ট এনআইডি ব্যাংকিং", "eKYC Digital ID", listOf("ekyc verify", "bank id", "ব্যাংক অ্যাকাউন্ট", "ই-কেওয়াইসি"), StickerCategory.GOV_CARD, AnimatedStickerKind.ID_CARD_PASSPORT, "BG_INFO_CLEAN_SLATE"),
            BizTheme("বিপণন কৌশল ধাপ", "Growth Strategy Step", listOf("growth step", "funnel phase", "ব্যবসা ধাপ", "মার্কেটিং প্ল্যান"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_MOTION_PRISM_2D"),
            BizTheme("ব্যবসায়িক চেকলিস্ট", "Launch Checklist", listOf("launch plan", "audit list", "চেকলিস্ট", "পরিকল্পনা তালিকা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CHECKLIST_PILLS, "BG_INFO_CLEAN_SLATE"),
            BizTheme("বিগ ডাটা গ্রিড অ্যানালিটিক্স", "Big Data Revenue Grid", listOf("revenue grid", "kpi counter", "আয় গণনা", "কেপিআই গ্রিড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            BizTheme("ক্লাউড ফিনটেক সার্ভার", "Fintech Core Server", listOf("fintech cloud", "payment rail", "ফিনটেক সার্ভার", "অনলাইন ব্যাংক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_TECH_CIRCUIT"),
            BizTheme("লক্ষ্যমাত্রা ফোকাস অ্যারো", "Revenue Target Arrow", listOf("kpi arrow", "upward aim", "লক্ষ্য নির্দেশ", "উর্ধ্বমুখী তীর"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.ARROW_POINTER, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("কর্পোরেট সাকসেস টিক", "Audit Passed Check", listOf("audit pass", "compliance ok", "নিরীক্ষা সফল", "অনুমোদিত"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            BizTheme("মার্কেট পতন সতর্কতা ঘন্টা", "Market Bell Ring", listOf("opening bell", "closing bell", "মার্কেট ঘণ্টা", "ট্রেডিং শুরু"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("ব্যবসায়িক পার্টনার নেটওয়ার্ক", "B2B Partner Graph", listOf("b2b network", "partner mesh", "বিটুবি সংযোগ", "পার্টনার নেটওয়ার্ক"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_HOLO_CYBER_AURORA"),
            BizTheme("সঞ্চয়পত্র ও বন্ড প্রিমিয়াম", "Treasury Bond Yield", listOf("savings bond", "treasury yield", "সঞ্চয়পত্র", "বন্ড মুনাফা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("বোর্ডরুম লাইভ ব্রিফিং", "Boardroom Live Stream", listOf("board live", "press earnings", "বোর্ড লাইভ", "প্রেস ব্রিফিং"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.LIVE_STREAM_PULSE, "BG_CINEMA_NOIR_SPOTLIGHT"),
            BizTheme("অ্যাওয়ার্ড নাইট ব্র্যান্ড গালা", "Brand Award Spotlight", listOf("brand award", "corporate gala", "ব্র্যান্ড অ্যাওয়ার্ড", "সেরা কোম্পানি"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_CINEMA_NOIR_SPOTLIGHT"),
            BizTheme("মেগা বিজনেস ঘোষণা", "Mega Merger Slam", listOf("mega launch", "ipo debut", "আইপিও ঘোষণা", "বৃহৎ ঘোষণা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_LUXURY_GOLD_OBSIDIAN"),
            BizTheme("বিজনেস সাউন্ড সিগন্যাল", "Market Pulse Audio", listOf("market pulse", "trade chime", "ট্রেড অডিও", "বাজার সাউন্ড"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_PODCAST_STUDIO_NEON"),
            BizTheme("ক্রেডিট লোডিং অনুমোদন", "Loan Approval Meter", listOf("loan meter", "fund progress", "ঋণ অনুমোদন", "ফান্ড প্রোগ্রেস"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_GLASS_NAVY_RAYS"),
            BizTheme("রিয়েল এস্টেট হাউজিং প্রজেক্ট", "Luxury Real Estate", listOf("real estate", "housing tower", "আবাসন প্রকল্প", "রিয়েল এস্টেট"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSE_HOME, "BG_CITY_SUNSET"),
            BizTheme("সৌর ও নবায়নযোগ্য বিনিয়োগ", "Green Energy Capital", listOf("green bond", "solar fund", "সবুজ বিনিয়োগ", "সৌর তহবিল"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            BizTheme("সেরা উদ্যোক্তা গোল্ড ব্যাজ", "Founder Gold Crown", listOf("top founder", "business vip", "সেরা উদ্যোক্তা", "বাণিজ্য মুকুট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOLD_CROWN_VIP, "BG_LUXURY_GOLD_OBSIDIAN")
        ) // 56 themes

        val motions = listOf(
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Float" to "ফ্লোট" to StickerMotion.FLOAT,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE
        ) // 56 * 8 = 448

        val palettes = listOf(
            0xFFFACC15L to 0xFFF59E0BL,
            0xFF10B981L to 0xFFFACC15L,
            0xFF38BDF8L to 0xFFFACC15L,
            0xFFF59E0BL to 0xFFFFFFFFL,
            0xFF8B5CF6L to 0xFF06B6D4L,
            0xFFE11D48L to 0xFFFACC15L,
            0xFF22D3EEL to 0xFF10B981L,
            0xFFFDE047L to 0xFFF97316L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "biz29_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "B$num",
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
