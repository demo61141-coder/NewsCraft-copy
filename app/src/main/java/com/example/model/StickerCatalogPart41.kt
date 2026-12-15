package com.example.model

/**
 * 3,200 Fact Explainer 2D Elements (Part B — Scam Expose, Business, Economy, Tech/AI,
 * Psychology, Education, Health Science, Comparisons & Midnight Tahajjud Reflections):
 * - 100 Universal Explainer Seeds × 32 Curated Palette/Motion Variants = 3,200
 */
object StickerCatalogPart41 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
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
        VariantSpec("gold_expose", "Gold Expose", "সোনালি এক্সপোজ", 0xFFFBBF24L, 0xFFEF4444L, StickerMotion.POP_SPRING),
        VariantSpec("red_trap", "Crimson Trap", "লাল ফাঁদ", 0xFFEF4444L, 0xFFFBBF24L, StickerMotion.SWING_PENDULUM),
        VariantSpec("mint_logic", "Mint Logic", "মিন্ট যুক্তি", 0xFF2EF2A7L, 0xFF38BDF8L, StickerMotion.FLOAT),
        VariantSpec("emerald_roi", "Emerald ROI", "এমারেল্ড আয়", 0xFF10B981L, 0xFFFDE68AL, StickerMotion.GLIDE_RISE),
        VariantSpec("cyan_tech", "Cyan Tech", "সায়ান টেক", 0xFF06B6D4L, 0xFFBAE6FDL, StickerMotion.SPIN_ORBIT),
        VariantSpec("sky_data", "Sky Data", "স্কাই ডেটা", 0xFF38BDF8L, 0xFF2EF2A7L, StickerMotion.PULSE),
        VariantSpec("indigo_deep", "Indigo Deep", "গভীর নীল", 0xFF6366F1L, 0xFFE0E7FFL, StickerMotion.GLIDE_RISE),
        VariantSpec("violet_mind", "Violet Mind", "ভায়োলেট মন", 0xFF8B5CF6L, 0xFFFDE68AL, StickerMotion.FLOAT),
        VariantSpec("rose_scam", "Rose Scam Alert", "রোজ সতর্কতা", 0xFFF43F5EL, 0xFFFCA5A5L, StickerMotion.SHAKE),
        VariantSpec("orange_hype", "Orange Hype", "হাইপ কমলা", 0xFFF97316L, 0xFFFEF08AL, StickerMotion.ZOOM_SLAM),
        VariantSpec("amber_clock", "Amber Chrono", "অ্যাম্বার সময়", 0xFFD97706L, 0xFFFDE68AL, StickerMotion.SPIN_ORBIT),
        VariantSpec("teal_growth", "Teal Growth", "টিল প্রবৃদ্ধি", 0xFF14B8A6L, 0xFFA7F3D0L, StickerMotion.BOUNCE),
        VariantSpec("lime_profit", "Lime Profit", "লাইম লাভ", 0xFF84CC16L, 0xFFECFCCBL, StickerMotion.POP_SPRING),
        VariantSpec("blue_model", "Blue Framework", "ব্লু মডেল", 0xFF3B82F6L, 0xFF93C5FDL, StickerMotion.FLOAT),
        VariantSpec("noor_amber", "Midnight Noor", "রাতের নূর", 0xFFFDE68AL, 0xFF93C5FDL, StickerMotion.GLIDE_RISE),
        VariantSpec("moon_silver", "Moonlight Silver", "চাঁদের আলো", 0xFFBFDBFEL, 0xFFFDE68AL, StickerMotion.PULSE),
        VariantSpec("scarlet_ban", "Scarlet Myth", "লাল মিথ্যা", 0xFFDC2626L, 0xFFFECACAL, StickerMotion.SHAKE),
        VariantSpec("brass_coin", "Brass Coin", "মুদ্রা সোনালি", 0xFFCA8A04L, 0xFFFEF9C3L, StickerMotion.BOUNCE),
        VariantSpec("ice_matrix", "Ice Matrix", "আইস গ্রিড", 0xFF67E8F9L, 0xFF38BDF8L, StickerMotion.POP_SPRING),
        VariantSpec("coral_hook", "Coral Bait", "কোরাল টোপ", 0xFFFB7185L, 0xFFFBBF24L, StickerMotion.SWING_PENDULUM),
        VariantSpec("jade_skill", "Jade Skill", "জেড দক্ষতা", 0xFF059669L, 0xFF6EE7B7L, StickerMotion.GLIDE_RISE),
        VariantSpec("purple_algo", "Purple Algo", "অ্যালগরিদম", 0xFFA855F7L, 0xFF38BDF8L, StickerMotion.SPIN_ORBIT),
        VariantSpec("slate_board", "Slate Board", "স্লেট বোর্ড", 0xFF94A3B8L, 0xFFF8FAFCL, StickerMotion.FLOAT),
        VariantSpec("ruby_loss", "Ruby Loss", "রুবি ক্ষতি", 0xFFE11D48L, 0xFFFDA4AFL, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("azure_step", "Azure Step", "অ্যাজিউর ধাপ", 0xFF0EA5E9L, 0xFFE0F2FEL, StickerMotion.FLY_ACROSS),
        VariantSpec("copper_burn", "Copper Burn", "তামা ক্ষয়", 0xFFEA580CL, 0xFFFED7AAL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("yellow_warn", "Yellow Caution", "হলুদ সতর্কতা", 0xFFEAB308L, 0xFFEF4444L, StickerMotion.ZOOM_SLAM),
        VariantSpec("mint_verify", "Mint Verified", "মিন্ট যাচাই", 0xFF34D399L, 0xFFD1FAE5L, StickerMotion.POP_SPRING),
        VariantSpec("fuchsia_ad", "Fuchsia Funnel", "ফানেল পপ", 0xFFD946EFL, 0xFFFDE047L, StickerMotion.WIGGLE_JELLY),
        VariantSpec("olive_ledger", "Olive Ledger", "অলিভ খাতা", 0xFFA3E635L, 0xFFFDE68AL, StickerMotion.FLOAT),
        VariantSpec("star_indigo", "Starlight Indigo", "তারার আকাশ", 0xFF818CF8L, 0xFFFEF3C7L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("silver_split", "Silver Contrast", "সিলভার তুলনা", 0xFFE2E8F0L, 0xFFEF4444L, StickerMotion.FLY_ACROSS)
    )

    private val seeds100: List<SeedSpec> = listOf(
        // Fake Course & Digital Scam Expose (1..25)
        SeedSpec("scam_webinar", "Free Webinar Bait", "ফ্রি ওয়েবিনার টোপ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "FREE", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("webinar bait", "ফ্রি ওয়েবিনার")),
        SeedSpec("scam_course_math", "Course Seller Math", "কোর্স বিক্রির হিসাব", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "৳5K", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("course math", "কোর্স ব্যবসা")),
        SeedSpec("scam_guru_live", "Fake Guru Hype Reel", "গুরুর হাইপ প্রচার", AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN, "GURU", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("fake guru", "কথিত গুরু")),
        SeedSpec("scam_offer_timer", "Fake Countdown Offer", "নকল অফার চাপ", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "90%", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("fake countdown", "সীমিত সিট")),
        SeedSpec("scam_fomo_hook", "FOMO Emotion Hook", "ফোমো মানসিক ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "FOMO", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("fomo trap", "আবেগের ফাঁদ")),
        SeedSpec("scam_lalsalu", "Digital Lalsalu Shrine", "ডিজিটাল লালসালু মঞ্চ", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "CULT", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("digital lalsalu", "ডিজিটাল মজিদ")),
        SeedSpec("scam_screenshot", "Edited Earning Screen", "ভুয়া আয়ের স্ক্রিনশট", AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN, "FAKE", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("edited screenshot", "ভুয়া ড্যাশবোর্ড")),
        SeedSpec("scam_dream_vs_real", "Hype vs Real Skill", "স্বপ্ন বনাম দক্ষতা", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "REAL", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("hype vs skill", "হাইপ বনাম দক্ষতা")),
        SeedSpec("scam_1000_buyers", "1000 Student Funnel", "১০০০ ছাত্রের ফানেল", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "1000", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("student funnel", "ভর্তি বাণিজ্য")),
        SeedSpec("scam_refund_burn", "No-Refund Fine Print", "রিফান্ড না দেওয়ার শর্ত", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "0৳", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("no refund trap", "রিফান্ড প্রতারণা")),
        SeedSpec("scam_mlm_web", "MLM Pyramid Strings", "এমএলএম চেইন ফাঁদ", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "MLM", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("mlm pyramid", "নেটওয়ার্ক প্রতারণা")),
        SeedSpec("scam_ponzi_math", "Ponzi ROI Equation", "পনজি লাভের ফাঁদ", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "200%", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("ponzi scheme", "দ্বিগুণ লাভের লোভ")),
        SeedSpec("scam_bet_app", "Betting App Hook", "জুয়া অ্যাপের ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "BET", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("betting trap", "অনলাইন জুয়া")),
        SeedSpec("scam_loan_app", "Predatory Loan Chain", "লোন অ্যাপ ব্ল্যাকমেইল", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "APR%", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("loan app trap", "অবৈধ লোন অ্যাপ")),
        SeedSpec("scam_crypto_rug", "Crypto Rug Pull", "ক্রিপ্টো রাগ পুল", AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN, "RUG", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("rug pull", "কয়েন প্রতারণা")),
        SeedSpec("scam_drop_myth", "Dropshipping Myth", "ড্রপশিপিং মিথ্যাচার", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "DROP", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("dropship myth", "ড্রপশিপিং ফাঁদ")),
        SeedSpec("scam_cert_paper", "Worthless Certificate", "মূল্যহীন সনদপত্র", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "CERT", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("fake certificate", "ভুয়া সার্টিফিকেট")),
        SeedSpec("scam_mentor_talk", "Empty Motivation Talk", "মোটিভেশন বিক্রি", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "MOTV", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("motivation scam", "মোটিভেশন ব্যবসা")),
        SeedSpec("scam_ad_funnel", "3-Step Ad Trap", "৩ ধাপের অ্যাড ফানেল", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "FUNL", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("ad trap funnel", "মার্কেটিং ফাঁদ")),
        SeedSpec("scam_red_flags", "4 Scam Red Flags", "প্রতারণার ৪ লক্ষণ", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "FLAG", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("scam red flags", "প্রতারণার লক্ষণ")),
        SeedSpec("scam_passive_lie", "Sleep Income Illusion", "ঘুমিয়ে আয়ের গালগল্প", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "ZZZ$", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("passive income myth", "ঘুমিয়ে টাকা")),
        SeedSpec("scam_bot_reviews", "Fake Review Matrix", "ভুয়া রিভিউ আর্মি", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "BOTS", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("fake reviews", "ভুয়া রিভিউ")),
        SeedSpec("scam_phish_eye", "Data Phishing Watch", "ডেটা চুরির চোখ", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "PHSH", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("phishing watch", "তথ্য চুরি")),
        SeedSpec("scam_quick_rich", "Get Rich Quick Span", "রাতারাতি কোটিপতি দাবি", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "7DAY", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("get rich quick", "৭ দিনে আয়")),
        SeedSpec("scam_burn_savings", "Vanished Savings", "পুঁজি হারানোর চিত্র", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "LOST", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("lost savings", "সর্বস্বান্ত")),

        // Business, Finance & Personal Economy (26..50)
        SeedSpec("biz_compound", "Compound Interest", "চক্রবৃদ্ধি হিসাব", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "COMP", "BG_FACT_TACTICAL_GRID_MINT", listOf("compound math", "চক্রবৃদ্ধি সুদ")),
        SeedSpec("biz_inflation", "Inflation Erosion", "মূল্যস্ফীতি ক্ষয়", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "INFL", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("inflation erosion", "টাকার মান কমা")),
        SeedSpec("biz_unit_econ", "Unit Economics Grid", "ইউনিট ইকোনমিক্স", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "UNIT", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("unit economics", "লাভ-ক্ষতির ছক")),
        SeedSpec("biz_supply_chain", "Supply Chain Flow", "সাপ্লাই চেইন ধাপ", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "SUPP", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("supply chain", "সরবরাহ শৃঙ্খল")),
        SeedSpec("biz_hour_value", "Hourly Rate Exchange", "ঘণ্টাপ্রতি মূল্য", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "$/HR", "BG_FACT_TACTICAL_GRID_MINT", listOf("hourly value", "সময়ের আয়")),
        SeedSpec("biz_asset_liab", "Asset vs Liability", "সম্পদ বনাম দায়", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "A|L", "BG_FACT_TACTICAL_GRID_MINT", listOf("asset vs liability", "সম্পদ ও দায়")),
        SeedSpec("biz_startup_3", "3-Phase Startup Plan", "স্টার্টআপের ৩ ধাপ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "MVP", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("startup phases", "ব্যবসার ধাপ")),
        SeedSpec("biz_monopoly", "Monopoly Control", "একচেটিয়া বাজার", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "MONO", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("monopoly grip", "একচেটিয়া নিয়ন্ত্রণ")),
        SeedSpec("biz_gdp_span", "Decade GDP Slider", "দশকের জিডিপি রেখা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "GDP", "BG_FACT_TACTICAL_GRID_MINT", listOf("gdp span", "অর্থনৈতিক প্রবৃদ্ধি")),
        SeedSpec("biz_salary_split", "50-30-20 Budget", "আয় বণ্টন সূত্র", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "50/30", "BG_FACT_TACTICAL_GRID_MINT", listOf("budget formula", "সঞ্চয়ের সূত্র")),
        SeedSpec("biz_margin_calc", "Profit Margin Board", "মুনাফার হার বোর্ড", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "MRGN", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("profit margin", "মুনাফার অঙ্ক")),
        SeedSpec("biz_middleman", "Middleman Markup", "মধ্যস্বত্বভোগী মুনাফা", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "MIDL", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("middleman flow", "মধ্যস্বত্বভোগী")),
        SeedSpec("biz_shrinkflation", "Shrinkflation Split", "পরিমাণ কমানো কৌশল", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "SHRK", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("shrinkflation", "ওজন কমানো")),
        SeedSpec("biz_subscription", "Subscription Drain", "মাসিক চার্জ ক্ষয়", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "SUB$", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("subscription drain", "মাসিক ফি ফাঁদ")),
        SeedSpec("biz_market_share", "Customer Share Grid", "বাজার অংশীদারিত্ব", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "SHRE", "BG_FACT_TACTICAL_GRID_MINT", listOf("market share", "গ্রাহক অনুপাত")),
        SeedSpec("biz_pitch_deck", "Founder Pitch Podium", "ফাউন্ডার পিচ মঞ্চ", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "PTCH", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("founder pitch", "বিনিয়োগ উপস্থাপনা")),
        SeedSpec("biz_contract_trap", "Hidden Clause Lock", "লুকানো চুক্তি শর্ত", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "FINE", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("hidden clause", "গোপন শর্তাবলি")),
        SeedSpec("biz_viral_app", "Mobile Retention Graph", "অ্যাপ গ্রোথ স্ক্রিন", AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN, "APP+", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("app growth screen", "অ্যাপ ব্যবহারকারী")),
        SeedSpec("biz_stock_crash", "Market Bubble Burst", "শেয়ার বাজার ধস", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "BRST", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("bubble burst", "বাজার ধস")),
        SeedSpec("biz_freelance_ok", "Real Skill Roadmap", "সঠিক স্কিল রোডম্যাপ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "SKIL", "BG_FACT_TACTICAL_GRID_MINT", listOf("skill roadmap", "দক্ষতা অর্জনের ধাপ")),
        SeedSpec("biz_save_vs_inv", "Saving vs Investing", "সঞ্চয় বনাম বিনিয়োগ", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "S|I", "BG_FACT_TACTICAL_GRID_MINT", listOf("saving vs investing", "বিনিয়োগ তুলনা")),
        SeedSpec("biz_export_ship", "Garment Export Cargo", "রপ্তানি কার্গো", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "EXPT", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("export shipment", "রপ্তানি প্রবাহ")),
        SeedSpec("biz_dollar_rate", "FX Rate History", "ডলারের দাম রেখা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "USD", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("dollar rate history", "মুদ্রার বিনিময় হার")),
        SeedSpec("biz_job_ratio", "Applicant Ratio Grid", "চাকরিপ্রার্থী অনুপাত", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "JOBS", "BG_FACT_TACTICAL_GRID_MINT", listOf("applicant ratio", "প্রতিযোগিতার হার")),
        SeedSpec("biz_kpi_check", "4 Core KPI Checks", "ব্যবসার ৪ মাপকাঠি", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "KPI", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("kpi checklist", "পারফরম্যান্স যাচাই")),

        // Tech, AI, Algorithms & Social Media (51..75)
        SeedSpec("tech_algo_pull", "Algorithm Puppet", "অ্যালগরিদমের নিয়ন্ত্রণ", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "ALGO", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("algorithm control", "অ্যালগরিদম ফাঁদ")),
        SeedSpec("tech_dopamine", "Dopamine Scroll Hook", "স্ক্রল আসক্তির বড়শি", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "SCOL", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("dopamine hook", "রিলস আসক্তি")),
        SeedSpec("tech_screen_time", "Screen Time Burn", "স্ক্রিন টাইম অপচয়", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "HRS", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("screen time drain", "সময়ের অপচয়")),
        SeedSpec("tech_privacy_eye", "Ad Tracker Eye", "বিজ্ঞাপন ট্র্যাকার", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "TRCK", "BG_FACT_SATELLITE_RADAR_MAP", listOf("ad tracker", "প্রাইভেসি নজরদারি")),
        SeedSpec("tech_ai_vs_human", "AI vs Human Split", "এআই বনাম মানুষ", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "AI|H", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("ai vs human", "প্রযুক্তি বনাম মানুষ")),
        SeedSpec("tech_ai_steps", "3-Layer Neural Flow", "এআই কাজের ৩ ধাপ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "LLM", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("neural layers", "মডেলের ধাপ")),
        SeedSpec("tech_data_pipe", "Cloud Data Pipeline", "ডেটা পাইপলাইন", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "DATA", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("data pipeline", "তথ্য প্রবাহ")),
        SeedSpec("tech_tos_chain", "Terms of Service Lock", "শর্তাবলি ফাঁদ", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "TOS", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("terms lock", "প্রাইভেসি শর্ত")),
        SeedSpec("tech_viral_feed", "Viral Phone Feed", "ভাইরাল ফিড স্ক্রিন", AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN, "FEED", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("viral feed trap", "ভাইরাল ট্রেন্ড")),
        SeedSpec("tech_moore_span", "Chip Era Timeline", "প্রযুক্তি যুগ রেখা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "CHIP", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("chip timeline", "কম্পিউটিং যুগ")),
        SeedSpec("tech_deepfake", "Deepfake Reality Check", "ডিপফেক যাচাই", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "DFKE", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("deepfake check", "ডিপফেক ভিডিও")),
        SeedSpec("tech_breach_grid", "Leaked Accounts Grid", "হ্যাকড অ্যাকাউন্ট", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "LEAK", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("data breach count", "ডেটা ফাঁস")),
        SeedSpec("tech_compute_math", "GPU Cost Equation", "কম্পিউট খরচ", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "GPU$", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("compute math", "সার্ভার খরচ")),
        SeedSpec("tech_security_4", "4 Cyber Hygiene Tips", "নিরাপত্তার ৪ নিয়ম", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "SAFE", "BG_FACT_TACTICAL_GRID_MINT", listOf("cyber hygiene", "ডিজিটাল নিরাপত্তা")),
        SeedSpec("tech_keynote", "Tech Keynote Stage", "টেক কীনোট মঞ্চ", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "DEMO", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("tech keynote", "লঞ্চ ইভেন্ট")),
        SeedSpec("tech_legacy_burn", "Obsolete Tech Burn", "বিলুপ্ত প্রযুক্তি", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "OLD", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("obsolete tech", "হারিয়ে যাওয়া প্রযুক্তি")),
        SeedSpec("tech_attention", "Attention Economy", "মনোযোগের বাজার", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "ATTN", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("attention economy", "মনোযোগ চুরি")),
        SeedSpec("tech_face_scan", "Biometric Scan Eye", "বায়োমেট্রিক স্ক্যান", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "BIO", "BG_FACT_SATELLITE_RADAR_MAP", listOf("biometric scan", "ফেস রিকগনিশন")),
        SeedSpec("tech_lock_in", "Ecosystem Lock-In", "ইকোসিস্টেম বন্দিত্ব", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "ECO", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("ecosystem lock", "প্ল্যাটফর্ম বন্দি")),
        SeedSpec("tech_clickbait", "Clickbait Title Hook", "ক্লিকবেইট ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "CLIK", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("clickbait hook", "ক্লিকবেইট")),
        SeedSpec("tech_ev_grid", "EV vs Fuel Spec", "ইভি বনাম তেল", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "EV", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("ev vs fuel", "ইলেকট্রিক গাড়ি")),
        SeedSpec("tech_semicon", "Chip Supply Route", "সেমিকন্ডাক্টর রুট", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "FAB", "BG_FACT_SATELLITE_RADAR_MAP", listOf("semiconductor supply", "চিপ সরবরাহ")),
        SeedSpec("tech_startup_fail", "9 of 10 Fail Grid", "ব্যর্থতার পরিসংখ্যান", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "9/10", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("failure ratio", "দশে নয় ব্যর্থ")),
        SeedSpec("tech_coding_3", "3-Step Coding Path", "কোডিং শেখার ধাপ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "CODE", "BG_FACT_TACTICAL_GRID_MINT", listOf("coding roadmap", "প্রোগ্রামিং ধাপ")),
        SeedSpec("tech_battery", "Battery Spec Matrix", "ব্যাটারি সক্ষমতা", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "BATT", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("battery specs", "শক্তি সক্ষমতা")),

        // Psychology, Study, Science & Tahajjud Reflections (76..100)
        SeedSpec("psy_habit_loop", "3-Step Habit Loop", "অভ্যাসের ৩ চক্র", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "HABT", "BG_FACT_TACTICAL_GRID_MINT", listOf("habit loop", "অভ্যাসের চক্র")),
        SeedSpec("psy_focus_vs_dist", "Focus vs Distraction", "মনোযোগ বনাম বিক্ষেপ", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "FOCS", "BG_FACT_TACTICAL_GRID_MINT", listOf("focus vs distraction", "একাগ্রতা তুলনা")),
        SeedSpec("psy_bias_strings", "Cognitive Bias Pull", "মানসিক পক্ষপাত", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "BIAS", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("cognitive bias", "মনের ফাঁদ")),
        SeedSpec("psy_comfort_trap", "Comfort Zone Hook", "কমফোর্ট জোন ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "ZONE", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("comfort zone", "আরামপ্রিয়তা")),
        SeedSpec("psy_time_audit", "24-Hour Audit Clock", "২৪ ঘণ্টার হিসাব", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "24H", "BG_FACT_TACTICAL_GRID_MINT", listOf("24 hour audit", "দিনের হিসাব")),
        SeedSpec("psy_procrastinate", "Delay Years Slider", "গড়িমসির বছর", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "LATR", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("procrastination", "দীর্ঘসূত্রতা")),
        SeedSpec("psy_burnout", "Burnout Warning Grid", "বার্নআউট লক্ষণ", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "REST", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("burnout signs", "মানসিক ক্লান্তি")),
        SeedSpec("psy_crowd_effect", "Bystander Crowd Grid", "গণমনস্তত্ত্ব গ্রিড", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "CRWD", "BG_FACT_TACTICAL_GRID_MINT", listOf("crowd psychology", "ভিড়ের প্রভাব")),
        SeedSpec("psy_self_watch", "Mindful Observer Eye", "আত্মসমালোচনার চোখ", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "SELF", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("self reflection", "আত্মজিজ্ঞাসা")),
        SeedSpec("psy_study_math", "1% Daily Multiplier", "প্রতিদিন ১% উন্নতি", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "37X", "BG_FACT_TACTICAL_GRID_MINT", listOf("one percent daily", "১ শতাংশ উন্নতি")),
        SeedSpec("psy_sleep_stages", "Deep Sleep Cycle", "গভীর ঘুমের ধাপ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "REM", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("sleep cycle", "ঘুমের স্তর")),
        SeedSpec("psy_excuse_burn", "Burn Excuse Files", "অজুহাত ঝেড়ে ফেলুন", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "EXEC", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("drop excuses", "অজুহাত বাদ")),
        SeedSpec("psy_sugar_trap", "Sugar Craving Trap", "চিনির আসক্তি ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "SUGR", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("sugar trap", "খাদ্য আসক্তি")),
        SeedSpec("psy_health_split", "Junk vs Real Food", "জাঙ্ক বনাম সুষম", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "DIET", "BG_FACT_TACTICAL_GRID_MINT", listOf("junk vs healthy", "সুস্থ অভ্যাস")),
        SeedSpec("psy_public_speak", "Confidence Stage", "আত্মবিশ্বাসী বক্তব্য", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "SPCH", "BG_FACT_TACTICAL_GRID_MINT", listOf("public speaking", "মঞ্চভীতি জয়")),
        SeedSpec("psy_limit_belief", "Limiting Belief Chain", "ভয়ের শিকল", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "FEAR", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("limiting belief", "মানসিক শিকল")),
        SeedSpec("psy_space_span", "Cosmic Era Slider", "মহাজাগতিক সময়", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "COSM", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("cosmic timeline", "মহাবিশ্বের বয়স")),
        SeedSpec("psy_climate_grid", "4 Climate Indicators", "জলবায়ুর ৪ সূচক", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "CO2", "BG_FACT_TACTICAL_GRID_MINT", listOf("climate indicators", "উষ্ণতা বৃদ্ধি")),
        SeedSpec("psy_tahajjud_3am", "3 AM Quiet Window", "রাত ৩টার নীরবতা", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "3AM", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("3am silence", "শেষ রাতের নীরবতা")),
        SeedSpec("psy_tahajjud_dua", "Rising Midnight Dua", "ঊর্ধ্বমুখী দোয়ার আলো", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "DUA", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("midnight dua", "কবুলের সময়")),
        SeedSpec("psy_tahajjud_ray", "Golden Noor Burst", "সোনালি প্রশান্তি রশ্মি", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "RAY", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("golden noor", "অন্তরের প্রশান্তি")),
        SeedSpec("psy_tahajjud_mat", "Glowing Prayer Mat", "আলোকিত জায়নামাজ", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "MAT", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("glowing prayer mat", "নূরের জায়নামাজ")),
        SeedSpec("psy_tahajjud_tears", "Secret Tears Hope", "গোপন অশ্রুর আশা", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "HOPE", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("secret tears hope", "রাতের কান্না")),
        SeedSpec("psy_tahajjud_sky", "Last Third Sky", "শেষ তৃতীয়াংশ আকাশ", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "SKY", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("last third night", "রাতের শেষ ভাগ")),
        SeedSpec("psy_tahajjud_peace", "Heart Tranquility", "হৃদয়ের সাকিনা", AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR, "CALM", "BG_FACT_MIDNIGHT_WINDOW_MOON", listOf("heart tranquility", "মানসিক সাকিনা"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val out = ArrayList<StickerCatalogEntry>(seeds100.size * variants32.size)
        for (i in seeds100.indices) {
            val s = seeds100[i]
            for (j in variants32.indices) {
                val v = variants32[j]
                out.add(
                    sEntry(
                        id = "p41_fx_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = StickerCategory.FACT_EXPLAINER_2D,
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
