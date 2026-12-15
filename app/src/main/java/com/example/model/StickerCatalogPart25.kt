package com.example.model

/**
 * Part 25 (457 Entries): 12 Curated Premium Vector Primitives, 5 Premium Animated Backdrops,
 * and 440 (55 x 8) Luxury Gold, VIP Broadcast, Studio Clappers & Prestige Overlays.
 */
object StickerCatalogPart25 {
    private data class PremTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val curated = listOf(
            sEntry("prem25_gold_crown", "VIP Gold Crown", "ভিআইপি সোনার মুকুট", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOLD_CROWN_VIP, "VIP", 0xFFFACC15L, 0xFFF59E0BL, StickerMotion.POP_SPRING, "BG_LUXURY_GOLD_OBSIDIAN", listOf("vip crown", "gold crown", "royal premium", "সোনার মুকুট", "ভিআইপি", "সেরা মুকুট")),
            sEntry("prem25_cinema_slate", "Director Cinema Slate", "সিনেমা ক্ল্যাপার স্লেট", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "FILM", 0xFF38BDF8L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM, "BG_CINEMA_NOIR_SPOTLIGHT", listOf("clapperboard", "cinema slate", "film cut", "সিনেমা স্লেট", "ক্ল্যাপার", "শুটিং কাট")),
            sEntry("prem25_live_pulse", "Live Broadcast Pulse", "লাইভ ব্রডকাস্ট পালস", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.LIVE_STREAM_PULSE, "LIVE", 0xFFE11D48L, 0xFFFFFFFFL, StickerMotion.PULSE, "BG_KINETIC_STRIPES_2D", listOf("live stream", "on air live", "live broadcast", "লাইভ স্ট্রিম", "সরাসরি প্রচার", "অন এয়ার")),
            sEntry("prem25_holo_globe", "3D Holo Wire Globe", "থ্রিডি হলোগ্রাম গ্লোব", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "3D", 0xFF06B6D4L, 0xFFFACC15L, StickerMotion.SPIN_ORBIT, "BG_HOLO_CYBER_AURORA", listOf("wireframe globe", "3d world", "hologram earth", "গ্লোব ম্যাপ", "হলোগ্রাম বিশ্ব", "থ্রিডি পৃথিবী")),
            sEntry("prem25_dna_helix", "Science DNA Helix", "বিজ্ঞান ডিএনএ হেলিক্স", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DNA_HELIX_SCIENCE, "DNA", 0xFF8B5CF6L, 0xFF06B6D4L, StickerMotion.FLOAT, "BG_HOLO_CYBER_AURORA", listOf("dna helix", "genetics", "biotech", "ডিএনএ", "জিন বিজ্ঞান", "বায়োটেক")),
            sEntry("prem25_cyber_vault", "Cyber Security Lock", "সাইবার সিকিউরিটি লক", StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "LOCK", 0xFF10B981L, 0xFFFACC15L, StickerMotion.PULSE, "BG_DATA_MATRIX_DARK", listOf("cyber vault", "security padlock", "encryption", "সিকিউরিটি লক", "সাইবার তালা", "এনক্রিপশন")),
            sEntry("prem25_vinyl_spin", "Podcast Vinyl Disc", "পডকাস্ট ভিনাইল ডিস্ক", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.AUDIO_VINYL_SPIN, "DISC", 0xFFE11D48L, 0xFF38BDF8L, StickerMotion.SPIN_ORBIT, "BG_PODCAST_STUDIO_NEON", listOf("vinyl record", "music disc", "turntable", "ভিনাইল ডিস্ক", "মিউজিক রেকর্ড", "অডিও ডিস্ক")),
            sEntry("prem25_podcast_mic", "Pro Studio Condenser Mic", "প্রো স্টুডিও মাইক্রোফোন", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PODCAST_STUDIO_MIC, "MIC", 0xFFEC4899L, 0xFF06B6D4L, StickerMotion.WIGGLE_JELLY, "BG_PODCAST_STUDIO_NEON", listOf("podcast mic", "condenser mic", "studio voice", "পডকাস্ট মাইক", "স্টুডিও মাইক্রোফোন", "ভয়েস রেকর্ডিং")),
            sEntry("prem25_honor_medal", "Prestige Honor Medal", "সম্মাননা গোল্ড মেডেল", StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "GOLD", 0xFFF59E0BL, 0xFFE11D48L, StickerMotion.SWING_PENDULUM, "BG_LUXURY_GOLD_OBSIDIAN", listOf("gold medal", "honor ribbon", "merit badge", "গোল্ড মেডেল", "সম্মাননা পদক", "স্বর্ণ পদক")),
            sEntry("prem25_doppler_radar", "Doppler Weather Cyclone", "ডপলার আবহাওয়া রাডার", StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "WIND", 0xFF06B6D4L, 0xFFEF4444L, StickerMotion.SPIN_ORBIT, "BG_CYCLONE_EYE", listOf("doppler radar", "cyclone track", "weather map", "আবহাওয়া রাডার", "ঘূর্ণিঝড় ট্র্যাক", "ডপলার")),
            sEntry("prem25_diamond_gem", "Luxury Diamond Gem", "হীরার প্রিমিয়াম জেম", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "GEM", 0xFF38BDF8L, 0xFFFFFFFFL, StickerMotion.POP_SPRING, "BG_LUXURY_GOLD_OBSIDIAN", listOf("diamond gem", "luxury jewel", "high value", "হীরা রত্ন", "প্রিমিয়াম জেম", "মূল্যবান হীরা")),
            sEntry("prem25_milestone_arc", "History Milestone Arc", "ইতিহাস মাইলফলক আর্ক", StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "ERA", 0xFFFACC15L, 0xFF38BDF8L, StickerMotion.GLIDE_RISE, "BG_DOC_ARCHIVE_ROYAL", listOf("milestone arc", "history curve", "era timeline", "মাইলফলক", "ইতিহাস রেখা", "সময় অধ্যায়")),

            bgEntry("bgprem25_luxury_gold", "Luxury Gold Obsidian BG", "লাক্সারি গোল্ড ব্যাকগ্রাউন্ড", AnimatedStickerKind.GOLD_CROWN_VIP, "BG_LUXURY_GOLD_OBSIDIAN", 0xFF2A1C0AL, 0xFFFACC15L, listOf("luxury bg", "gold obsidian", "প্রিমিয়াম ব্যাকগ্রাউন্ড")),
            bgEntry("bgprem25_holo_aurora", "Holo Cyber Aurora BG", "হলো সাইবার অরোরা ব্যাকগ্রাউন্ড", AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA", 0xFF240C44L, 0xFF38BDF8L, listOf("holo bg", "cyber aurora", "হলোগ্রাম ব্যাকগ্রাউন্ড")),
            bgEntry("bgprem25_cinema_noir", "Cinema Noir Spotlight BG", "সিনেমা নয়ার স্পটলাইট", AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "BG_CINEMA_NOIR_SPOTLIGHT", 0xFF161822L, 0xFFFACC15L, listOf("cinema bg", "noir spotlight", "সিনেমা ব্যাকগ্রাউন্ড")),
            bgEntry("bgprem25_podcast_neon", "Podcast Studio Neon BG", "পডকাস্ট স্টুডিও নিয়ন", AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_PODCAST_STUDIO_NEON", 0xFF2C0E3EL, 0xFFEC4899L, listOf("podcast bg", "studio neon", "পডকাস্ট ব্যাকগ্রাউন্ড")),
            bgEntry("bgprem25_royal_archive", "Royal Doc Archive BG", "রয়্যাল ডকুমেন্টারি আর্কাইভ", AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL", 0xFF1A142EL, 0xFFF59E0BL, listOf("royal archive bg", "doc gold", "আর্কাইভ ব্যাকগ্রাউন্ড"))
        )

        val themes = listOf(
            PremTheme("ভিআইপি গোল্ড ব্যাজ", "VIP Gold Prestige", listOf("vip prestige", "gold tier", "ভিআইপি গোল্ড", "প্রিমিয়াম ব্যাজ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOLD_CROWN_VIP, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("এক্সক্লুসিভ রয়্যাল শিরোনাম", "Royal Exclusive Title", listOf("royal exclusive", "luxury header", "রয়্যাল শিরোনাম", "এক্সক্লুসিভ কার্ড"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("ডিরেক্টর কাট ক্ল্যাপার", "Director Cut Slate", listOf("director cut", "film take", "ডিরেক্টর কাট", "ফিল্ম শট"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PremTheme("লাইভ প্রাইমটাইম বুলেটিন", "Primetime Live Signal", listOf("primetime live", "breaking studio", "প্রাইমটাইম লাইভ", "সরাসরি বুলেটিন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.LIVE_STREAM_PULSE, "BG_BREAKING_RED"),
            PremTheme("স্বর্ণপদক শ্রেষ্ঠত্ব সম্মাননা", "Excellence Honor Medal", listOf("honor award", "prestige gold", "শ্রেষ্ঠত্ব পদক", "জাতীয় সম্মাননা"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("হীরা রত্ন প্রিমিয়াম সিল", "Luxury Diamond Seal", listOf("diamond seal", "rare gem", "ডায়মন্ড সিল", "প্রিমিয়াম রত্ন"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("হলিউড স্টুডিও প্রিমিয়ার", "Studio Premiere Frame", listOf("movie premiere", "box office", "বক্স অফিস", "প্রিমিয়ার শো"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PremTheme("ইতিহাস মাইলফলক টাইমলাইন", "Century Milestone Arc", listOf("historic era", "decade arc", "শতাব্দী মাইলফলক", "ইতিহাসের বাঁক"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL"),
            PremTheme("পডকাস্ট লাইভ ডিসকাশন", "Podcast Live Roundtable", listOf("talk show", "roundtable", "টকশো পডকাস্ট", "স্টুডিও আড্ডা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_PODCAST_STUDIO_NEON"),
            PremTheme("ভিনাইল রেট্রো অডিও স্পিন", "Retro Vinyl Track", listOf("classic soundtrack", "lofi beat", "ক্লাসিক অডিও", "সাউন্ডট্র্যাক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.AUDIO_VINYL_SPIN, "BG_PODCAST_STUDIO_NEON"),
            PremTheme("আর্কাইভ রাজকীয় উদ্ধৃতি", "Royal Archive Quote", listOf("editorial quote", "classic statement", "রাজকীয় উদ্ধৃতি", "ঐতিহাসিক উক্তি"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DOC_ARCHIVE_ROYAL"),
            PremTheme("গ্র্যান্ড চ্যাম্পিয়ন ট্রফি", "Grand Champion Cup", listOf("grand final", "trophy ceremony", "গ্র্যান্ড ফাইনাল", "শিরোপা উৎসব"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("মার্কেট বিলিয়ন মাইলস্টোন", "Billion Dollar Stat", listOf("unicorn stat", "trillion club", "ইউনিকর্ন", "বিলিয়ন হিসাব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("নিরাপদ ভল্ট গোল্ড সিকিউরিটি", "Gold Bank Vault Lock", listOf("bank vault", "reserve lock", "রিজার্ভ লক", "ব্যাংক ভল্ট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("গ্লোবাল হেডকোয়ার্টার অরবিট", "Global HQ Wireframe", listOf("world summit", "g20 summit", "বিশ্ব সম্মেলন", "গ্লোবাল সামিট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            PremTheme("বৈজ্ঞানিক জিনোম গবেষণা", "Genomic DNA Discovery", listOf("dna breakthrough", "medical research", "জিনোম আবিষ্কার", "চিকিৎসা গবেষণা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DNA_HELIX_SCIENCE, "BG_MEDICAL_CLEAN"),
            PremTheme("সুপার সাইক্লোন ডপলার ট্র্যাক", "Cyclone Doppler Alert", listOf("cyclone eye", "storm warning", "ঘূর্ণিঝড় সতর্কতা", "উপকূলীয় রাডার"), StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "BG_CYCLONE_EYE"),
            PremTheme("সিনেম্যাটিক কাউন্টডাউন ইন্ট্রো", "Cinema 3-2-1 Countdown", listOf("film countdown", "show opener", "ফিল্ম কাউন্টডাউন", "শো ওপেনার"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PremTheme("এক্সপ্রেস ব্রেকিং প্রিজম", "Prism Broadcast Cube", listOf("studio prism", "broadcast box", "ব্রডকাস্ট প্রিজম", "নিউজ কিউব"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_MOTION_PRISM_2D"),
            PremTheme("প্রিমিয়াম স্টার স্পার্কেল", "Gold Sparkle Glint", listOf("luxury sparkle", "gold glitter", "গোল্ড স্পার্কেল", "সোনালি ঝিলিক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("সুবর্ণ জয়ন্তী উদযাপন", "Golden Jubilee Confetti", listOf("golden jubilee", "celebrate gala", "সুবর্ণ জয়ন্তী", "মহোৎসব"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            PremTheme("ভেরিফায়েড প্রিমিয়াম সিল", "Verified Platinum Badge", listOf("platinum seal", "authentic badge", "প্লাটিনাম সিল", "আসল সনদ"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            PremTheme("নিয়ন হলোগ্রাম রিং", "Holo Prism Neon Ring", listOf("prism ring", "holo halo", "হলো রিং", "প্রিজম হ্যালো"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_HOLO_CYBER_AURORA"),
            PremTheme("মাস্টারমাইন্ড ২০০ আইকিউ", "Mastermind Strategy Glow", listOf("mastermind", "chess iq", "মাস্টারমাইন্ড", "কৌশলগত বুদ্ধি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_DOC_ARCHIVE_ROYAL"),
            PremTheme("রকেট স্পেস প্রিমিয়াম লঞ্চ", "Luxury Orbital Ascent", listOf("orbital launch", "apollo climb", "অরবিটাল লঞ্চ", "রকেট উৎক্ষেপণ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            PremTheme("অ্যাওয়ার্ড রেড কার্পেট", "Red Carpet Spotlight", listOf("red carpet", "oscar night", "রেড কার্পেট", "অ্যাওয়ার্ড নাইট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PremTheme("সফল ডিল হ্যান্ডশেক", "Executive Deal Signed", listOf("executive deal", "boardroom", "বোর্ডরুম চুক্তি", "উচ্চপর্যায়ের বৈঠক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HANDSHAKE, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("হাই-ভ্যালু কয়েন স্ট্যাক", "Treasury Coin Reserve", listOf("gold reserve", "treasury fund", "স্বর্ণের রিজার্ভ", "ট্রেজারি তহবিল"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "BG_BUSINESS_TOWER"),
            PremTheme("বিশেষ তদন্ত আতশকাঁচ", "Investigative Gold Lens", listOf("deep probe", "forensic scan", "ফরেনসিক তদন্ত", "গভীর অনুসন্ধান"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_DOC_ARCHIVE_ROYAL"),
            PremTheme("কূটনৈতিক শান্তি স্মারক", "Nobel Peace Diplomacy", listOf("peace treaty", "global accord", "শান্তি চুক্তি", "কূটনৈতিক সমঝোতা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PEACE_DIPLOMACY, "BG_DOC_ARCHIVE_ROYAL"),
            PremTheme("আর্কাইভ পত্রিকা ফার্স্ট পেজ", "Frontpage Archive Clip", listOf("front page", "historic press", "প্রথম পাতা", "ঐতিহাসিক সংবাদপত্র"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_DOC_ARCHIVE_SEPIA"),
            PremTheme("উন্নত প্রতিরক্ষা গম্বুজ", "Iron Dome Security", listOf("defense shield", "airspace dome", "প্রতিরক্ষা গম্বুজ", "নিরাপদ আকাশ"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SECURITY_GAUGE_DOME, "BG_RADAR_OPS_DARK"),
            PremTheme("ফাইনাল জাজমেন্ট দাঁড়িপাল্লা", "Supreme Verdict Scale", listOf("supreme court", "final verdict", "সর্বোচ্চ আদালত", "চূড়ান্ত রায়"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            PremTheme("প্রিমিয়াম ক্রোনো টাইমার", "Precision Chrono Watch", listOf("swiss chrono", "split second", "সুইস ক্রোনো", "নিখুঁত সময়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PremTheme("অডিও স্টুডিও স্পেকট্রাম", "Studio Mastering Bars", listOf("mastering eq", "hi-res audio", "হাই-রেজ অডিও", "স্টুডিও সাউন্ড"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_PODCAST_STUDIO_NEON"),
            PremTheme("ভয়েস অভ দ্য নেশন মেগাফোন", "National Broadcast Horn", listOf("mass broadcast", "urgent bulletin", "জাতীয় ঘোষণা", "জরুরি বার্তা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_KINETIC_STRIPES_2D"),
            PremTheme("সুপ্রিম গ্রোথ চার্ট", "Exponential Growth Line", listOf("record profit", "all time high", "সর্বোচ্চ রেকর্ড", "রেকর্ড মুনাফা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CHART_UP, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("গোপন নথি ফ্যাক্ট চেক", "Classified Fact Stamp", listOf("classified", "top secret", "টপ সিক্রেট", "গোপন ফাইল"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_DOC_ARCHIVE_ROYAL"),
            PremTheme("লাইট বাল্ব ব্রেকথ্রু", "Breakthrough Idea Glow", listOf("innovation", "patent idea", "উদ্ভাবন", "প্যাটেন্ট আইডিয়া"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_HOLO_CYBER_AURORA"),
            PremTheme("হাইলাইট অ্যারো ফোকাস", "Executive Pointer Arrow", listOf("spotlight arrow", "focus pointer", "ফোকাস তীর", "মূল নির্দেশক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_MOTION_PRISM_2D"),
            PremTheme("প্রিমিয়াম চেকমার্ক ডান", "Executive Sign-Off Tick", listOf("approved seal", "gold checkmark", "গোল্ড টিক", "চূড়ান্ত অনুমোদন"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            PremTheme("গ্লোবাল নেটওয়ার্ক লিংক", "Executive Graph Network", listOf("enterprise net", "global link", "গ্লোবাল নেটওয়ার্ক", "করপোরেট সংযোগ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_HOLO_CYBER_AURORA"),
            PremTheme("সুপার কম্পিউটার ক্লাস্টার", "Quantum Rack Stream", listOf("quantum rack", "ai cluster", "কোয়ান্টাম সার্ভার", "এআই ক্লাস্টার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_DATA_MATRIX_DARK"),
            PremTheme("সোলার স্যাটেলাইট প্রিমিয়াম", "Orbital Laser Relay", listOf("laser relay", "deep space link", "লেজার স্যাটেলাইট", "মহাকাশ রিলে"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            PremTheme("রোস্ট গোল্ড এডিশন মাইক", "Savage Roast Gold Mic", listOf("roast special", "gold roast", "রোস্ট স্পেশাল", "ঝাঁঝালো ব্যঙ্গ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            PremTheme("এলিট প্রাইম সাবস্ক্রাইব", "VIP Bell Alert Swing", listOf("vip alert", "bell prime", "ভিআইপি অ্যালার্ট", "বিশেষ ঘণ্টা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("ভাইরাল গোল্ডেন থাম্বস আপ", "Million Likes Gold Pop", listOf("1m likes", "viral applaud", "মিলিয়ন লাইক", "ভাইরাল সমর্থন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "BG_DUOTONE_STUDIO_2D"),
            PremTheme("স্ট্র্যাটেজিক জিপিএস পিন", "Capitol Map Pin Drop", listOf("capitol pin", "target map", "রাজধানী পিন", "গুরুত্বপূর্ণ স্থান"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "BG_MAP_TACTICAL"),
            PremTheme("প্রো লোডার স্ট্যাটাস বার", "Pro Rendering Progress", listOf("rendering bar", "system sync", "রেন্ডারিং বার", "সিস্টেম লোড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_HOLO_CYBER_AURORA"),
            PremTheme("ম্যাগনেটিক অডিয়েন্স হুক", "Audience Retention Hook", listOf("viewer hook", "retention magnet", "দর্শক আকর্ষণ", "ভাইরাল ম্যাগনেট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_PODCAST_STUDIO_NEON"),
            PremTheme("প্রো রিসাইজ থাম্বনেইল ফ্রেম", "Pro Thumbnail Frame", listOf("thumbnail frame", "editor crop", "থাম্বনেইল ফ্রেম", "প্রো ক্রপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PremTheme("পাসপোর্ট গোল্ড ভিআইপি কার্ড", "Diplomatic Gold Card", listOf("diplomatic id", "gold visa", "কূটনৈতিক কার্ড", "গোল্ড পাসপোর্ট"), StickerCategory.GOV_CARD, AnimatedStickerKind.ID_CARD_PASSPORT, "BG_LUXURY_GOLD_OBSIDIAN"),
            PremTheme("সংসদ বিশেষ অধিবেশন", "Parliament Special Session", listOf("special session", "senate vote", "বিশেষ অধিবেশন", "সংসদ প্রস্তাব"), StickerCategory.GOV_CARD, AnimatedStickerKind.GOVERNMENT_PARLIAMENT, "BG_PARLIAMENT_GOLD"),
            PremTheme("আর্মি স্পেশাল ফোর্সেস", "Elite Commando Force", listOf("special forces", "elite unit", "স্পেশাল ফোর্স", "এলিট কমান্ডো"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "BG_PATRIOT_SUMMIT"),
            PremTheme("জাতীয় পতাকা অনার গার্ড", "Honor Guard Flag", listOf("guard of honor", "state salute", "গার্ড অব অনার", "রাষ্ট্রীয় সালাম"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SUMMIT_FLAG, "BG_PATRIOT_SUMMIT")
        ) // 55 themes

        val motions = listOf(
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE,
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY
        ) // 55 * 8 = 440 items

        val palettes = listOf(
            0xFFFACC15L to 0xFFF59E0BL,
            0xFF38BDF8L to 0xFF8B5CF6L,
            0xFFE11D48L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFFEC4899L to 0xFFFDE047L,
            0xFF06B6D4L to 0xFFFFFFFFL,
            0xFFF97316L to 0xFFFACC15L,
            0xFF8B5CF6L to 0xFFEC4899L
        )

        val generated = buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "prem25_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "P$num",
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
        curated + generated // 17 + 440 = 457 entries
    }
}
