package com.example.model

object NewsTemplateCatalog {

    val templates: List<NewsTemplate> = listOf(
        NewsTemplate(
            id = "breaking_24",
            name = "Breaking News 24",
            category = "Breaking",
            description = "High-urgency crimson lower-third, flashing cuts & live ticker.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFFE11D48L,
            accentColorHex = 0xFFF59E0BL,
            lowerThirdStyle = LowerThirdStyle.BREAKING_BAR,
            defaultBadgeLabel = "BREAKING",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.FLASH_WHITE,
                NewsTransition.WIPE_BAR,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT
            ),
            defaultClipDurationMs = 3800L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "BREAKING: MAJOR POLICY ANNOUNCEMENT SPARKS NATIONWIDE RESPONSE",
            sampleTicker = "LIVE UPDATES FROM THE CAPITAL • OFFICIAL BRIEFING UNDERWAY • FULL REPORT COMING UP • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "prime_time",
            name = "Prime Time Desk",
            category = "Bulletin",
            description = "Authoritative navy & gold studio layout with Ken Burns motion.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFF1D4ED8L,
            accentColorHex = 0xFFFBBF24L,
            lowerThirdStyle = LowerThirdStyle.DUAL_DECK,
            defaultBadgeLabel = "PRIME TIME",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.CROSSFADE,
                NewsTransition.WIPE_BAR
            ),
            defaultClipDurationMs = 4500L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "PRIME REPORT: KEY TAKEAWAYS FROM TODAY'S ECONOMIC SUMMIT",
            sampleTicker = "EVENING BULLETIN • EXPERTS ANALYZE NEW INFRASTRUCTURE ROADMAP • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "reels_flash",
            name = "Reels Flash News",
            category = "Vertical 9:16",
            description = "Fast vertical news reel for YouTube Shorts, Reels & TikTok.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFDC2626L,
            accentColorHex = 0xFFFFFFFFL,
            lowerThirdStyle = LowerThirdStyle.BOLD_BANNER,
            defaultBadgeLabel = "NEWS REEL",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.HEARTBEAT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.ZOOM_CUT,
                NewsTransition.FLASH_WHITE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.GLITCH_SCAN
            ),
            defaultClipDurationMs = 3000L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "60-SECOND UPDATE: WHAT CHANGED OVERNIGHT?",
            sampleTicker = "SWIPE FOR MORE HEADLINES • DAILY VERTICAL NEWS BRIEF • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "morning_express",
            name = "Morning Express",
            category = "Bulletin",
            description = "Clean amber & slate morning briefing with smooth pans.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFFD97706L,
            accentColorHex = 0xFF38BDF8L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "MORNING",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.PAN_LEFT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_RIGHT,
                NewsTransition.CROSSFADE,
                NewsTransition.WIPE_BAR
            ),
            defaultClipDurationMs = 4200L,
            defaultFilter = NewsFilter.NONE,
            sampleHeadline = "MORNING BRIEFING: TOP 5 STORIES YOU NEED TODAY",
            sampleTicker = "GOOD MORNING • TRAFFIC, MARKET & WEATHER UPDATES • ",
            defaultBgmPresetId = "morning_synth"
        ),
        NewsTemplate(
            id = "tech_economy",
            name = "Tech & Economy",
            category = "Business",
            description = "Electric cyan & obsidian desk built for markets and startups.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFF0891B2L,
            accentColorHex = 0xFF22D3EEL,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "MARKETS",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.TILT_DRIFT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.WIPE_BAR,
                NewsTransition.GLITCH_SCAN,
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT
            ),
            defaultClipDurationMs = 4000L,
            defaultFilter = NewsFilter.COOL_TECH,
            sampleHeadline = "MARKET WATCH: TECH SECTOR SURGES ON NEW AI HARDWARE ROLLOUT",
            sampleTicker = "INDEX UP +2.4% • DIGITAL INFRASTRUCTURE INVESTMENT REPORT • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "investigative_doc",
            name = "Investigative Doc",
            category = "Documentary",
            description = "Cinematic deep slate look with slow zoom & dip-to-black cuts.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFF334155L,
            accentColorHex = 0xFFF59E0BL,
            lowerThirdStyle = LowerThirdStyle.DOCUMENTARY_SLATE,
            defaultBadgeLabel = "EXCLUSIVE",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.PAN_RIGHT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.DIP_BLACK,
                NewsTransition.CROSSFADE,
                NewsTransition.DIP_BLACK,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 5200L,
            defaultFilter = NewsFilter.CINEMA_DRAMA,
            sampleHeadline = "SPECIAL INVESTIGATION: INSIDE THE SUPPLY CHAIN AUDIT",
            sampleTicker = "DOCUMENTARY DESK • FIELD VERIFIED FOOTAGE & DOCUMENTS • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "shorts_daily",
            name = "Shorts Daily Brief",
            category = "Vertical 9:16",
            description = "Crisp vertical slate with punchy cyan headlines & ticker.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF0284C7L,
            accentColorHex = 0xFFFACC15L,
            lowerThirdStyle = LowerThirdStyle.DUAL_DECK,
            defaultBadgeLabel = "DAILY BRIEF",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.PAN_LEFT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT,
                NewsTransition.FLASH_WHITE,
                NewsTransition.WIPE_BAR
            ),
            defaultClipDurationMs = 3200L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "KEY FACTS EXPLAINED IN UNDER ONE MINUTE",
            sampleTicker = "QUICK EXPLAINER • VERIFIED DATA & VISUAL SUMMARY • ",
            defaultBgmPresetId = "morning_synth"
        ),
        NewsTemplate(
            id = "sports_desk",
            name = "Sports Desk Live",
            category = "Sports",
            description = "High-energy emerald & charcoal with shutter transitions.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFF059669L,
            accentColorHex = 0xFFA3E635L,
            lowerThirdStyle = LowerThirdStyle.BOLD_BANNER,
            defaultBadgeLabel = "SPORTS",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.HEARTBEAT,
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.PAN_RIGHT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.SHUTTER_BLIND,
                NewsTransition.ZOOM_CUT,
                NewsTransition.FLASH_WHITE,
                NewsTransition.SLIDE_LEFT
            ),
            defaultClipDurationMs = 3400L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "MATCHDAY REPORT: DRAMATIC FINAL QUARTER SEALS VICTORY",
            sampleTicker = "POST-MATCH ANALYSIS • PLAYER STATS & HIGHLIGHTS • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "global_square",
            name = "Global Headlines",
            category = "Square 1:1",
            description = "Social feed 1:1 square frame with bold crimson world ticker.",
            aspectRatio = AspectRatioOption.RATIO_1_1,
            primaryColorHex = 0xFFB91C1CL,
            accentColorHex = 0xFF38BDF8L,
            lowerThirdStyle = LowerThirdStyle.BREAKING_BAR,
            defaultBadgeLabel = "WORLD",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.DIAG_SWEEP
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.WIPE_BAR,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.FLASH_WHITE
            ),
            defaultClipDurationMs = 4000L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "WORLD DESK: REGIONAL LEADERS MEET FOR CLIMATE ACCORD",
            sampleTicker = "INTERNATIONAL BUREAU • JOINT STATEMENT EXPECTED TODAY • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "civic_alert",
            name = "Civic & Weather Alert",
            category = "Alert",
            description = "High-contrast amber warning deck for weather & civic notices.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFFD97706L,
            accentColorHex = 0xFFEF4444L,
            lowerThirdStyle = LowerThirdStyle.BOLD_BANNER,
            defaultBadgeLabel = "ALERT",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.HEARTBEAT,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.FLASH_WHITE,
                NewsTransition.WIPE_BAR,
                NewsTransition.SHUTTER_BLIND,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 3600L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "WEATHER ADVISORY: COASTAL DISTRICTS PREPARE FOR HEAVY RAIN",
            sampleTicker = "CIVIC SAFETY BULLETIN • FOLLOW LOCAL TRANSIT ADVISORIES • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "viral_news_cut",
            name = "Viral News Cut",
            category = "Vertical 9:16",
            description = "Fast kinetic vertical cut with signal glitch & bold caption bar.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFE11D48L,
            accentColorHex = 0xFF22D3EEL,
            lowerThirdStyle = LowerThirdStyle.TICKER_ONLY,
            defaultBadgeLabel = "TRENDING",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.HEARTBEAT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.GLITCH_SCAN,
                NewsTransition.ZOOM_CUT,
                NewsTransition.FLASH_WHITE,
                NewsTransition.SHUTTER_BLIND
            ),
            defaultClipDurationMs = 2800L,
            defaultFilter = NewsFilter.CINEMA_DRAMA,
            sampleHeadline = "VIRAL UPDATE: WHY EVERYONE IS TALKING ABOUT THIS PHOTO",
            sampleTicker = "TRENDING NOW • VERIFIED CONTEXT & TIMELINE • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "editorial_archive",
            name = "Editorial Archive",
            category = "Square 1:1",
            description = "Warm documentary square frame for newspaper deep-dives.",
            aspectRatio = AspectRatioOption.RATIO_1_1,
            primaryColorHex = 0xFF7C2D12L,
            accentColorHex = 0xFFFBBF24L,
            lowerThirdStyle = LowerThirdStyle.DOCUMENTARY_SLATE,
            defaultBadgeLabel = "EDITORIAL",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.DIP_BLACK,
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_RIGHT
            ),
            defaultClipDurationMs = 4600L,
            defaultFilter = NewsFilter.WARM_ARCHIVE,
            sampleHeadline = "EDITORIAL FEATURE: FROM PRINT HEADLINES TO SCREEN",
            sampleTicker = "WEEKEND EDITION • LONGFORM VISUAL JOURNALISM • ",
            defaultBgmPresetId = "morning_synth"
        ),
        NewsTemplate(
            id = "storybook_2d",
            name = "গল্প (Storybook 2D)",
            category = "গল্প",
            description = "Dedicated animated 2D storybook video mode for Bengali moral fables, animal tales, folk tales, mystery, adventure & family stories with 500,000+ story visuals.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFD97706L,
            accentColorHex = 0xFF10B981L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "গল্প",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.DIP_BLACK,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 2800L,
            defaultFilter = NewsFilter.NONE,
            sampleHeadline = "চার যুবক ও স্বর্ণের টুকরো — নৈতিক গল্প",
            sampleTicker = "গল্পের আসর • এনিমেটেড স্টোরি ভিডিও ও সুন্দর শিক্ষা • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "islamic_moral_story",
            name = "Islamic & Moral 2D",
            category = "Moral 2D",
            description = "Flat-vector 2D Islamic reminders & Bengali moral parables with warm cream pill captions.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF0F7A4DL,
            accentColorHex = 0xFFD97706L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "গল্প",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.DIP_BLACK,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 2800L,
            defaultFilter = NewsFilter.NONE,
            sampleHeadline = "পাঁচ ওয়াক্ত নামাজে ৪৮ রাকাত ও ৯৬টি সেজদা",
            sampleTicker = "ইসলামিক ও নৈতিক গল্প • সুন্দর শিক্ষা ও দৈনন্দিন আমল • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "fact_explainer_2d",
            name = "Fact Explainer 2D",
            category = "Explainer 2D",
            description = "Dark dotted-grid 2D analysis with HUD viewfinder, radar maps & glowing mint word-pill captions.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF2EF2A7L,
            accentColorHex = 0xFFFBBF24L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "FACT 2D",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.DIP_BLACK
            ),
            defaultClipDurationMs = 2400L,
            defaultFilter = NewsFilter.NONE,
            sampleHeadline = "৫০ বছরের বিশ্লেষণ: অজানা তথ্য ও মানচিত্র",
            sampleTicker = "ফ্যাক্ট এক্সপ্লেইনার ২ডি • তথ্যভিত্তিক বিশ্লেষণ ও ভিজ্যুয়াল রিপোর্ট • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "political_explainer_2d",
            name = "নিউজ রাজনীতি ২ডি",
            category = "News Politics 2D",
            description = "Clean pastel flat-vector vertical political explainer with top topic pill, speaker badge & floating white captions.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF16A34AL,
            accentColorHex = 0xFF2563EBL,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "রাজনীতি ২ডি",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.STATIC,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 2500L,
            defaultFilter = NewsFilter.NONE,
            sampleHeadline = "আজকের প্রসঙ্গ: রাজনৈতিক বিশ্লেষণ ও ঐক্যের বার্তা",
            sampleTicker = "নিউজ রাজনীতি ২ডি • সমসাময়িক রাজনৈতিক ও কূটনৈতিক বিশ্লেষণ • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "defense_airspace_2d",
            name = "ডিফেন্স ও বিশ্ব ২ডি",
            category = "Defense 2D",
            description = "Tactical radar sweep, fighter jet intercept & maritime patrol 2D visuals with DEFENCE tactical captions.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF0EA5E9L,
            accentColorHex = 0xFFEF4444L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "DEFENSE",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.WIPE_BAR,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 2400L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "আকাশসীমার অখণ্ডতা ও সশস্ত্র বাহিনীর সতর্ক প্রহরা",
            sampleTicker = "ডিফেন্স ও বিশ্ব ২ডি • রাডার নজরদারি ও প্রতিরক্ষা বিশ্লেষণ • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "eli5_explainer_2d",
            name = "ELI5 ২ডি স্টুডিও",
            category = "ELI5 2D",
            description = "Dark emerald chalkboard stage with clean outlined 2D flat-vector explainer scenes, timeline pills & amber word-highlight captions.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF0F4C3AL,
            accentColorHex = 0xFFF59E0BL,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "ELI5 ২ডি",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.STATIC,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 2400L,
            defaultFilter = NewsFilter.NONE,
            sampleHeadline = "জটিল বিষয় সহজ ভাষায়: ২ডি ভিজ্যুয়াল এক্সপ্লেইনার",
            sampleTicker = "ELI5 ২ডি • সহজ ও পরিষ্কার অ্যানিমেটেড ব্যাখ্যা • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "roast_expose_desk",
            name = "Roast & Satire Desk",
            category = "Roast 9:16",
            description = "High-contrast crimson roast & satire reel with RGB split glitch cuts & trap beat.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFE11D48L,
            accentColorHex = 0xFFFACC15L,
            lowerThirdStyle = LowerThirdStyle.BOLD_BANNER,
            defaultBadgeLabel = "ROAST",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.HEARTBEAT,
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.ZOOM_IN
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.RGB_SPLIT_GLITCH,
                NewsTransition.ZOOM_CUT,
                NewsTransition.GLITCH_SCAN,
                NewsTransition.BOUNCE_ZOOM_POP
            ),
            defaultClipDurationMs = 2400L,
            defaultFilter = NewsFilter.ROAST_HIGH_CONTRAST,
            sampleHeadline = "ভাইরাল রোস্ট: আসল সত্য আর ফাঁকা বুলি এক্সপোজ",
            sampleTicker = "রোস্টিং ও স্যাটায়ার ডেস্ক • প্রমাণসহ মজার বিশ্লেষণ • ",
            defaultBgmPresetId = "roast_trap_beat"
        ),
        NewsTemplate(
            id = "funny_viral_meme",
            name = "Funny & Viral Meme",
            category = "Comedy 9:16",
            description = "Vibrant comedy & viral pop cuts with spring bounce transitions & quirky upbeat rhythm.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFF59E0BL,
            accentColorHex = 0xFF22D3EEL,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "FUNNY",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.HEARTBEAT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.BOUNCE_ZOOM_POP,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.FLASH_WHITE
            ),
            defaultClipDurationMs = 2200L,
            defaultFilter = NewsFilter.COMEDY_POP,
            sampleHeadline = "হাসতে হাসতে শেষ! আজকের সবচেয়ে মজার ভাইরাল ক্লিপ",
            sampleTicker = "ফানি ও কমেডি রিল • বিনোদন ও ভাইরাল রিয়্যাকশন • ",
            defaultBgmPresetId = "comedy_quirky_bounce"
        ),
        NewsTemplate(
            id = "field_reporting_live",
            name = "Field Reporting Live",
            category = "Reporting",
            description = "Raw on-the-ground journalism frame with live sweep wipes, stinger audio & reporter deck.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFFDC2626L,
            accentColorHex = 0xFF38BDF8L,
            lowerThirdStyle = LowerThirdStyle.DUAL_DECK,
            defaultBadgeLabel = "LIVE REPORT",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.PAN_LEFT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.WIPE_BAR,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.FLASH_WHITE
            ),
            defaultClipDurationMs = 3600L,
            defaultFilter = NewsFilter.FIELD_REPORT_RAW,
            sampleHeadline = "সরাসরি মাঠ থেকে: সর্বশেষ পরিস্থিতি ও প্রত্যক্ষদর্শীর বিবরণ",
            sampleTicker = "ফিল্ড রিপোর্টিং • গ্রাউন্ড জিরো থেকে সরাসরি সংবাদ • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "pro_motion_morph",
            name = "Pro Motion & Morph",
            category = "Motion 9:16",
            description = "Curved pen paths, shape morphing, animated gradients & glowing depth blur stage.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF06B6D4L,
            accentColorHex = 0xFFEC4899L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "PRO 2D",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.TILT_DRIFT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.IRIS_CIRCLE,
                NewsTransition.FLASH_GOLD_GLOW,
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 3000L,
            defaultFilter = NewsFilter.VIRAL_PUNCH,
            sampleHeadline = "আধুনিক ২ডি মোশন গ্রাফিক্স ও ভেক্টর অ্যানিমেশন স্টুডিও",
            sampleTicker = "প্রো মোশন স্টুডিও • কার্ভ পাথ, মর্ফিং ও গ্রেডিয়েন্ট • ",
            defaultBgmPresetId = "viral_synth_drop"
        ),
        NewsTemplate(
            id = "sports_highlight",
            name = "Sports Highlight Reel",
            category = "Sports",
            description = "Fast scoreboard energy for cricket, football, match highlights & athlete stories.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF16A34AL,
            accentColorHex = 0xFFFACC15L,
            lowerThirdStyle = LowerThirdStyle.DUAL_DECK,
            defaultBadgeLabel = "SPORTS",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.FLASH_PULSE
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.FLASH_WHITE,
                NewsTransition.BOUNCE_ZOOM_POP
            ),
            defaultClipDurationMs = 2400L,
            defaultFilter = NewsFilter.VIRAL_PUNCH,
            sampleHeadline = "ম্যাচের রোমাঞ্চকর মুহূর্ত ও বিজয়ের নেপথ্য গল্প",
            sampleTicker = "খেলাধুলা আপডেট • ক্রিকেট ও ফুটবল বিশেষ বিশ্লেষণ • ",
            defaultBgmPresetId = "sports_stadium_drive"
        ),
        NewsTemplate(
            id = "motivation_story",
            name = "Motivational Story",
            category = "Motivation",
            description = "Uplifting golden-hour focus with smooth swells, clean captions & life-lesson beats.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFF59E0BL,
            accentColorHex = 0xFF38BDF8L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "INSPIRE",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.DIAG_SWEEP
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.FLASH_GOLD_GLOW,
                NewsTransition.CROSSFADE,
                NewsTransition.IRIS_CIRCLE,
                NewsTransition.DIP_BLACK
            ),
            defaultClipDurationMs = 3400L,
            defaultFilter = NewsFilter.ISLAMIC_WARM_GOLD,
            sampleHeadline = "সাফল্যের মূলমন্ত্র: ধৈর্য, পরিশ্রম ও অটুট আত্মবিশ্বাস",
            sampleTicker = "মোটিভেশনাল • নিজের লক্ষ্য জয়ের অনুপ্রেরণামূলক গল্প • ",
            defaultBgmPresetId = "motivation_inspire"
        ),
        NewsTemplate(
            id = "business_market",
            name = "Business & Economy",
            category = "Business",
            description = "Crisp market charts, corporate slate, startup trends & global trade insights.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFF0EA5E9L,
            accentColorHex = 0xFF10B981L,
            lowerThirdStyle = LowerThirdStyle.DUAL_DECK,
            defaultBadgeLabel = "ECONOMY",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.WIPE_BAR,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.CROSSFADE,
                NewsTransition.NEWS_SWEEP_WIPE
            ),
            defaultClipDurationMs = 3200L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "বাজার বিশ্লেষণ: বিনিয়োগ, রপ্তানি ও অর্থনীতির নতুন গতিপথ",
            sampleTicker = "ব্যবসা ও অর্থনীতি • শেয়ার বাজার, রেমিট্যান্স ও স্টার্টআপ • ",
            defaultBgmPresetId = "business_corporate_pulse"
        ),
        NewsTemplate(
            id = "war_conflict_brief",
            name = "War & Geopolitics",
            category = "Conflict",
            description = "Tactical radar grade, diplomacy maps, border timelines & dramatic sound cues.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFFB91C1CL,
            accentColorHex = 0xFFF59E0BL,
            lowerThirdStyle = LowerThirdStyle.BOLD_BANNER,
            defaultBadgeLabel = "CONFLICT",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.DIP_BLACK,
                NewsTransition.ZOOM_CUT,
                NewsTransition.IRIS_CIRCLE
            ),
            defaultClipDurationMs = 3500L,
            defaultFilter = NewsFilter.FIELD_REPORT_RAW,
            sampleHeadline = "সীমান্ত ও আন্তর্জাতিক সংঘাত: কৌশলগত বিশ্লেষণ ও প্রভাব",
            sampleTicker = "যুদ্ধ ও ভূরাজনীতি • প্রতিরক্ষা বিশ্লেষণ ও কূটনৈতিক আপডেট • ",
            defaultBgmPresetId = "war_tactical_tension"
        ),
        NewsTemplate(
            id = "accident_crime_alert",
            name = "Accident & Crime Desk",
            category = "Crime Alert",
            description = "High-urgency siren palette for road accidents, fire rescue & investigative alerts.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFFE11D48L,
            accentColorHex = 0xFFFACC15L,
            lowerThirdStyle = LowerThirdStyle.BREAKING_BAR,
            defaultBadgeLabel = "ALERT",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.FLASH_WHITE,
                NewsTransition.RGB_SPLIT_GLITCH,
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.ZOOM_CUT
            ),
            defaultClipDurationMs = 2500L,
            defaultFilter = NewsFilter.ROAST_HIGH_CONTRAST,
            sampleHeadline = "জরুরি সংবাদ: ঘটনাস্থল থেকে উদ্ধার ও তদন্তের সর্বশেষ তথ্য",
            sampleTicker = "দুর্ঘটনা ও অপরাধ • জরুরি উদ্ধার অভিযান ও তদন্ত আপডেট • ",
            defaultBgmPresetId = "urgent_pulse"
        ),
        NewsTemplate(
            id = "education_explainer",
            name = "Educational Explainer",
            category = "Education",
            description = "Clean studio slate with checklist grids, clear Bangla captions & study metrics.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF06B6D4L,
            accentColorHex = 0xFFA855F7L,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "LEARN",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_LEFT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.WIPE_BAR,
                NewsTransition.ZOOM_CUT
            ),
            defaultClipDurationMs = 3100L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "সহজ ও বৈজ্ঞানিক ব্যাখ্যায় জেনে নিন পুরো বিষয়টি",
            sampleTicker = "শিক্ষামূলক এক্সপ্লেইনার • তথ্যবহুল গবেষণা ও ধাপে ধাপে বিশ্লেষণ • ",
            defaultBgmPresetId = "studio_ambient"
        ),
        NewsTemplate(
            id = "pro_motion_broadcast",
            name = "Pro Motion Broadcast 2D",
            category = "Motion Graphics",
            description = "Broadcast kinetic cards, HUD corner reticles, 60fps vector scenes & crisp transitions.",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            primaryColorHex = 0xFF06B6D4L,
            accentColorHex = 0xFFF59E0BL,
            lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS,
            defaultBadgeLabel = "MOTION FX",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.WIPE_BAR,
                NewsTransition.IRIS_CIRCLE,
                NewsTransition.CROSSFADE
            ),
            defaultClipDurationMs = 3000L,
            defaultFilter = NewsFilter.BROADCAST_CRISP,
            sampleHeadline = "প্রো মোশন গ্রাফিক্স: আধুনিক ব্রডকাস্ট স্টাইলে অটো এডিটিং",
            sampleTicker = "PRO MOTION GRAPHICS PACK • 60FPS VECTOR ENGINE • ",
            defaultBgmPresetId = "corporate_pulse"
        ),
        NewsTemplate(
            id = "hud_data_motion",
            name = "HUD Tactical Data Reel",
            category = "Motion Graphics",
            description = "Telemetry radar reticles, animated number counters & sleek tactical stage frames.",
            aspectRatio = AspectRatioOption.RATIO_16_9,
            primaryColorHex = 0xFF10B981L,
            accentColorHex = 0xFF38BDF8L,
            lowerThirdStyle = LowerThirdStyle.DUAL_DECK,
            defaultBadgeLabel = "HUD LIVE",
            defaultMotionCycle = listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.ZOOM_OUT
            ),
            defaultTransitionCycle = listOf(
                NewsTransition.WIPE_BAR,
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT
            ),
            defaultClipDurationMs = 3200L,
            defaultFilter = NewsFilter.COOL_TECH,
            sampleHeadline = "বিশেষ ডেটা ও রাডার বিশ্লেষণ: লাইভ গ্রাফিক্স প্রতিবেদন",
            sampleTicker = "TACTICAL HUD • REAL-TIME VECTOR COUNTERS & MAPS • ",
            defaultBgmPresetId = "war_tactical_tension"
        )
    )

    fun getById(id: String): NewsTemplate =
        templates.firstOrNull { it.id == id } ?: templates.first()
}
