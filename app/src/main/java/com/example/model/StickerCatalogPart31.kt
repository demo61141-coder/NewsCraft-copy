package com.example.model

/**
 * Part 31 (448 Entries = 56 x 8): Viral Shorts Hooks, Roast & Meme Gold Editions, Kinetic Stingers & Transitions.
 */
object StickerCatalogPart31 {
    private data class VirTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            VirTheme("ভাইরাল রিলস ওপেনিং হুক", "Viral Shorts Hook", listOf("shorts hook", "reels intro", "ভাইরাল হুক", "রিলস ইন্ট্রো"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "BG_CINEMA_NOIR_SPOTLIGHT"),
            VirTheme("সরাসরি লাইভ প্রাইমটাইম", "Live Now Beacon", listOf("live beacon", "stream badge", "সরাসরি লাইভ", "স্ট্রিমিং ব্যাজ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.LIVE_STREAM_PULSE, "BG_BREAKING_RED"),
            VirTheme("পডকাস্ট রোস্ট স্টুডিও", "Roast Podcast Mic", listOf("roast podcast", "hot take mic", "রোস্ট পডকাস্ট", "স্টুডিও মাইক"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_PODCAST_STUDIO_NEON"),
            VirTheme("রেট্রো ভিনাইল রোস্ট ড্রপ", "Vinyl Beat Drop", listOf("beat drop", "scratch disc", "বিট ড্রপ", "ডিস্ক স্পিন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.AUDIO_VINYL_SPIN, "BG_PODCAST_STUDIO_NEON"),
            VirTheme("সিনেমা বক্স অফিস হিট", "Blockbuster Slam", listOf("blockbuster", "viral slam", "সুপারহিট", "মেগা পাঞ্চলাইন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_CINEMA_NOIR_SPOTLIGHT"),
            VirTheme("ভিআইপি মেম্বারশিপ ক্রাউন", "VIP Channel Crown", listOf("vip member", "channel king", "চ্যানেল ভিআইপি", "রয়্যাল ফ্যান"), StickerCategory.SOCIAL_BRANDS, AnimatedStickerKind.GOLD_CROWN_VIP, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("সাবস্ক্রাইব গোল্ডেন ঘণ্টা", "Gold Subscribe Bell", listOf("gold bell", "turn on bell", "সাবস্ক্রাইব বেল", "নোটিফিকেশন অন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("১ মিলিয়ন লাইক পপ", "Million Likes Pop", listOf("million likes", "thumbs pop", "লক্ষ লাইক", "সুপার লাইক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "BG_DUOTONE_STUDIO_2D"),
            VirTheme("ক্লাউন মেম রোস্ট ব্যাজ", "Clown Logic Roast", listOf("clown logic", "comedy roast", "ক্লাউন রোস্ট", "ভণ্ডামি ব্যঙ্গ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "BG_ROAST_FIRE_DARK"),
            VirTheme("মিথ্যাচার লাই ডিটেক্টর", "Cap Detector Red", listOf("big cap", "busted lie", "ভুয়া চাপাবাজি", "মিথ্যা ধরা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_ROAST_FIRE_DARK"),
            VirTheme("অট্টহাসি কমেডি বার্স্ট", "Comedy Laugh Burst", listOf("laugh track", "meme burst", "হাসির বার্স্ট", "কমেডি মিম"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            VirTheme("আরে বাবা সার্কাজম চোখ", "Sarcasm Slow Clap", listOf("sarcasm clap", "eye roll", "তাচ্ছিল্য তালি", "সার্কাজম"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "BG_COMIC_BURST"),
            VirTheme("চমকে যাওয়া শক আইজ", "OMG Shock Eyes", listOf("omg shock", "jaw drop", "চমকে যাওয়া", "শকড ফেস"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_MEME_NEON_GRID"),
            VirTheme("আগুন রোস্টিং স্পেশাল", "Savage Roast Flame", listOf("savage burn", "roast flame", "তীব্র রোস্ট", "ঝাঁঝালো মন্তব্য"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            VirTheme("কেন এমন হলো মিস্ট্রি", "Plot Twist Why", listOf("plot twist", "drama twist", "প্লট টুইস্ট", "অবাক মোড়"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_GLITCH_VHS"),
            VirTheme("হাইলাইট তীর নির্দেশক", "Shorts Focus Arrow", listOf("pointer arrow", "zoom arrow", "পয়েন্টার তীর", "মনোযোগ তীর"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_KINETIC_STRIPES_2D"),
            VirTheme("হাতে আঁকা ডুডল সার্কেল", "Doodle Highlight Ink", listOf("hand doodle", "ink circle", "ডুডল দাগ", "স্কেচ বৃত্ত"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_FUNNY_COMIC_POP"),
            VirTheme("সেন্সরড ব্লার বক্স", "Censored Beep Bar", listOf("censored beep", "mosaic blur", "সেন্সর বক্স", "গোপন ব্লার"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_GLITCH_VHS"),
            VirTheme("ভিএইচএস গ্লিচ ফ্ল্যাশ", "VHS Glitch Stinger", listOf("vhs glitch", "rgb distortion", "গ্লিচ ইফেক্ট", "ভিডিও গ্লিচ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            VirTheme("রহস্যময় সাউন্ড এফএক্স", "Spooky Weird Audio", listOf("weird sfx", "mystery tone", "অদ্ভুত সাউন্ড", "ভৌতিক শব্দ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_SPOOKY_HAUNTED"),
            VirTheme("ভূতুড়ে কমেডি প্র্যাঙ্ক", "Spooky Ghost Prank", listOf("ghost prank", "spooky joke", "ভুতের প্র্যাঙ্ক", "ভূতুড়ে মজা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED"),
            VirTheme("কাউন্টডাউন ৩-২-১ শর্টস", "Shorts 3-2-1 Opener", listOf("3 2 1", "timer opener", "কাউন্টডাউন", "শুরু টাইমার"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_CINEMA_NOIR_SPOTLIGHT"),
            VirTheme("চূড়ান্ত ফলো ও শেয়ার পিল", "Follow & Share Outro", listOf("follow outro", "share cta", "ফলো করুন", "শেয়ার পিল"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_SOCIAL_NEON"),
            VirTheme("কমেন্ট বক্স দর্শক মত", "Pinned Comment Pop", listOf("pinned comment", "viewer reply", "পিনড কমেন্ট", "দর্শকের মতামত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_SOCIAL_NEON"),
            VirTheme("ভাইরাল ম্যাগনেট ভিউ হুক", "Retention Hook Magnet", listOf("watch till end", "view magnet", "শেষ পর্যন্ত দেখুন", "দর্শক হুক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_PODCAST_STUDIO_NEON"),
            VirTheme("এনার্জি বিট ইকুয়ালাইজার", "Drop Beat Equalizer", listOf("bass wave", "hype beat", "বেস ওয়েভ", "সাউন্ড বার"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_PODCAST_STUDIO_NEON"),
            VirTheme("স্টেজ ফ্লাশ স্পটলাইট", "Encore Stage Beam", listOf("stage flash", "spotlight hit", "স্টেজ লাইট", "আলো ফ্ল্যাশ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_CINEMA_NOIR_SPOTLIGHT"),
            VirTheme("হীরা প্রিমিয়াম রিয়েক্ট", "Diamond Tier React", listOf("diamond tier", "goat badge", "ডায়মন্ড টিয়ার", "সেরা কনটেন্ট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("ক্রেজি রিয়েকশন হার্ট", "Hype Reaction Pop", listOf("hype react", "love emoji", "রিয়েকশন লাভ", "হার্ট পপ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.REACTION_EMOJI, "BG_CELEBRATION_PARTY"),
            VirTheme("নিয়ন সাইবার রিং ট্রানজিশন", "Cyber Ring Stinger", listOf("neon ring", "ring loop", "নিয়ন রিং", "লুপ বৃত্ত"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_HOLO_CYBER_AURORA"),
            VirTheme("২০০ আইকিউ জিনিয়াস মিম", "200 IQ Genius Meme", listOf("big brain", "200 iq", "বড় বুদ্ধি", "মাস্টারপ্ল্যান"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_MEME_NEON_GRID"),
            VirTheme("ভাইরাল মেগাফোন অ্যানাউন্স", "Hype Megaphone Shout", listOf("big shoutout", "loud horn", "বড় ঘোষণা", "হাইপ মাইক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_KINETIC_STRIPES_2D"),
            VirTheme("রিজেক্ট ও ফেইল স্ট্যাম্প", "Epic Fail Red X", listOf("epic fail", "red x", "ফেইল স্ট্যাম্প", "ভুল প্রমাণ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.STAMP_REJECT_X, "BG_ROAST_FIRE_DARK"),
            VirTheme("উত্তেজিত দর্শক করতালি", "Crowd Hype Reaction", listOf("viral crowd", "public hype", "দর্শক উল্লাস", "জনতার প্রতিক্রিয়া"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CROWD_PEOPLE, "BG_PEOPLE_COMMUNITY"),
            VirTheme("নিউজ প্রেজেন্টার স্যাটায়ার", "Satire Anchor Desk", listOf("comedy anchor", "satire desk", "ব্যঙ্গ সংবাদ", "মজার উপস্থাপক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_STUDIO_DESK"),
            VirTheme("ভয়ানক বিস্ফোরণ মিম কাট", "Vine Boom Explosion", listOf("vine boom", "dramatic boom", "বিস্ফোরণ কাট", "হঠাৎ ধাক্কা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.EXPLOSION, "BG_ROAST_FIRE_DARK"),
            VirTheme("পয়েন্ট ১-২-৩ ফ্যাক্ট চেক", "Top 3 Hook Badge", listOf("top 3", "point one", "সেরা ৩টি", "ধাপ নম্বর"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_INFO_CLEAN_SLATE"),
            VirTheme("ভাইরাল সার্চ ট্রেন্ড বার", "Trending Search Bar", listOf("google trend", "viral search", "ট্রেন্ডিং সার্চ", "ভাইরাল টপিক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_MOTION_PRISM_2D"),
            VirTheme("সত্য বনাম গুঞ্জন কার্ড", "Fact vs Rumor Card", listOf("fact vs rumor", "myth buster", "সত্য বনাম গুজব", "ফ্যাক্ট চেক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_DUOTONE_STUDIO_2D"),
            VirTheme("থাম্বনেইল প্রো ফ্রেম ক্রপ", "Creator Crop Frame", listOf("reel frame", "creator edit", "ক্রিয়েটর ফ্রেম", "রিলস ক্রপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_CINEMA_NOIR_SPOTLIGHT"),
            VirTheme("অ্যানিমেটেড স্পার্কেল শাইন", "Glitter Shine Pop", listOf("glitter pop", "bling shine", "ঝিলমিল আলো", "গ্লিটার পপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("সময় ঘড়ি ফাস্ট মোশন", "Fast Forward Watch", listOf("speed run", "quick cut", "ফাস্ট কাট", "দ্রুত সময়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX"),
            VirTheme("লোডিং মিম পাঞ্চলাইন", "Buffering Meme Bar", listOf("loading meme", "brain freeze", "বাফারিং মিম", "লোডিং বার"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_MEME_NEON_GRID"),
            VirTheme("সতর্কতা ব্রেকিং সাইরেন", "Meme Siren Alert", listOf("meme siren", "chaos alert", "মিম সাইরেন", "হুলস্থুল অ্যালার্ট"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_BREAKING_RED"),
            VirTheme("টপ সিক্রেট ফোল্ডার লক", "Unlocked Secret Vault", listOf("secret leaked", "vault open", "গোপন ফাঁস", "সিক্রেট ভল্ট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "BG_CINEMA_NOIR_SPOTLIGHT"),
            VirTheme("ইতিহাসের সেরা মুহূর্ত আর্ক", "Best Era Highlight", listOf("hall of fame", "legend era", "সেরা অধ্যায়", "কিংবদন্তি যুগ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL"),
            VirTheme("গ্লোবাল মিম ট্রেন্ড ম্যাপ", "Global Viral Trend", listOf("worldwide viral", "global meme", "বিশ্বজুড়ে ভাইরাল", "গ্লোবাল ট্রেন্ড"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            VirTheme("শহরের ভাইরাল গলি পিন", "Viral Spot Checkin", listOf("viral spot", "trending place", "ভাইরাল স্পট", "চেকইন পিন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.PIN_DROP_MAP, "BG_CITY_SUNSET"),
            VirTheme("ফান ফেয়ার সেলিব্রেশন", "Party Confetti Drop", listOf("confetti drop", "milestone party", "উদযাপন পপ", "মাইলফলক পার্টি"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            VirTheme("ফাইন্যাল উইনার পদক", "Roast Battle Winner", listOf("roast winner", "gold ribbon", "বিজয়ী পদক", "সেরা উত্তর"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("টাকা ওড়ানো মিম কয়েন", "Make It Rain Coins", listOf("cash splash", "superchat", "সুপারচ্যাট", "কয়েন বৃষ্টি"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("শেয়ার নেটওয়ার্ক ভাইরাল", "Share Chain Explosion", listOf("share chain", "repost loop", "রিপোস্ট চেইন", "শেয়ার ঝড়"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_SOCIAL_NEON"),
            VirTheme("পান্চলাইন প্রো চেকমার্ক", "Facts Only Verified", listOf("facts only", "certified true", "শতভাগ সত্য", "ফ্যাক্টস টিক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            VirTheme("রকেট টু দ্য মুন মিম", "To The Moon Rocket", listOf("to the moon", "hype rocket", "হাইপ রকেট", "দ্রুত উত্থান"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_SPACE_ORBIT"),
            VirTheme("ভাইরাল উক্তি গোল্ড ফ্রেম", "Iconic Viral Quote", listOf("iconic quote", "legend said", "ভাইরাল উক্তি", "বিখ্যাত ডায়ালগ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_LUXURY_GOLD_OBSIDIAN"),
            VirTheme("হাই ভোল্টেজ সিম্বল ফ্ল্যাশ", "Shock Bolt Symbol", listOf("shock bolt", "high voltage", "হাই ভোল্টেজ", "শক সিম্বল"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.SYMBOL_BADGE, "BG_MEME_NEON_GRID")
        ) // 56 themes

        val motions = listOf(
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Glitch" to "গ্লিচ" to StickerMotion.SHAKE,
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Bounce" to "বাউন্স" to StickerMotion.BOUNCE,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM
        ) // 56 * 8 = 448

        val palettes = listOf(
            0xFFE11D48L to 0xFFFACC15L,
            0xFFEC4899L to 0xFF38BDF8L,
            0xFFFACC15L to 0xFFF97316L,
            0xFF8B5CF6L to 0xFF06B6D4L,
            0xFF10B981L to 0xFFFACC15L,
            0xFF38BDF8L to 0xFFFFFFFFL,
            0xFFF97316L to 0xFFE11D48L,
            0xFF06B6D4L to 0xFFEC4899L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "vir31_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "V$num",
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
