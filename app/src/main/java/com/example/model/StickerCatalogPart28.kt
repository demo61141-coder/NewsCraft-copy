package com.example.model

/**
 * Part 28 (448 Entries): 56 x 8 Podcast Studio, Condenser Mics, Vinyl Discs,
 * Creator Broadcast Badges, Livestream Overlays & Audio Production Elements.
 */
object StickerCatalogPart28 {
    private data class PodTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            PodTheme("পডকাস্ট স্টুডিও কনডেনসার মাইক", "Podcast Studio Mic", listOf("podcast show", "condenser mic", "পডকাস্ট শো", "স্টুডিও মাইক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.PODCAST_STUDIO_MIC, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("ভিনাইল মিউজিক টার্নটেবল", "Spinning Vinyl Disc", listOf("vinyl spin", "music podcast", "ভিনাইল রেকর্ড", "মিউজিক ডিস্ক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.AUDIO_VINYL_SPIN, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("অন এয়ার লাইভ স্ট্রিমিং", "On Air Live Stream", listOf("on air", "live podcast", "অন এয়ার", "লাইভ শো"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.LIVE_STREAM_PULSE, "BG_BREAKING_RED"),
            PodTheme("ভয়েস অডিও ওয়েভ ইকুয়ালাইজার", "Vocal Equalizer Bars", listOf("vocal eq", "mic wave", "ভোকাল ওয়েভ", "সাউন্ড বিট"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_WAVE_GRADIENT_2D"),
            PodTheme("ইন্টারভিউ গেস্ট মাইক্রোফোন", "Interview Desk Mic", listOf("guest interview", "q&a show", "অতিথি সাক্ষাৎকার", "টকশো মাইক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MICROPHONE, "BG_PRESS_DESK"),
            PodTheme("অডিও সাউন্ডবোর্ড ইফেক্ট", "Studio Audio Effect", listOf("audio sfx", "voice track", "ভয়েস ট্র্যাক", "সাউন্ড বোর্ড"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MUSIC_AUDIO, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("স্পেকট্রাম অদ্ভুত সাউন্ড ক্লিপ", "Meme Sound Effect Cue", listOf("sound cue", "funny sfx", "সাউন্ড ইফেক্ট", "মজার শব্দ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_FUNNY_COMIC_POP"),
            PodTheme("গেস্ট কোট হাইলাইট কার্ড", "Podcast Quote Card", listOf("podcast quote", "best clip", "পডকাস্ট উক্তি", "সেরা মন্তব্য"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DUOTONE_STUDIO_2D"),
            PodTheme("চ্যানেল সাবস্ক্রাইব পিল", "Subscribe Channel CTA", listOf("join channel", "hit subscribe", "চ্যানেল সাবস্ক্রাইব", "চ্যানেল জয়েন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_CTA, "BG_SOCIAL_NEON"),
            PodTheme("রিং বেল নোটিফিকেশন", "Turn On Bell Alert", listOf("bell icon", "notify me", "ঘণ্টা বাজান", "নোটিফাই করুন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_KINETIC_STRIPES_2D"),
            PodTheme("ভিডিও লাইক থাম্বস আপ", "Smash Like Thumbs Up", listOf("like video", "upvote", "লাইক দিন", "ভিডিও পছন্দ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "BG_DUOTONE_STUDIO_2D"),
            PodTheme("সেভ ও বুকমার্ক অ্যাকশন", "Save Episode Bookmark", listOf("save episode", "bookmark reel", "সেভ রাখুন", "পর্ব বুকমার্ক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_SOCIAL_NEON"),
            PodTheme("দর্শক কমেন্ট সেকশন", "Viewer Comment Prompt", listOf("drop comment", "audience poll", "কমেন্ট করুন", "দর্শকের মতামত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_PEOPLE_COMMUNITY"),
            PodTheme("ক্রিয়েটর ক্যামেরা রোল", "Behind The Scenes Cam", listOf("bts camera", "studio shoot", "ক্যামেরা শট", "বিটিএস শুটিং"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CAMERA_MEDIA, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PodTheme("টপ ক্রিয়েটর ক্রাউন ব্যাজ", "Top Creator Gold Crown", listOf("creator vip", "top host", "সেরা ক্রিয়েটর", "হোস্ট মুকুট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GOLD_CROWN_VIP, "BG_LUXURY_GOLD_OBSIDIAN"),
            PodTheme("স্পটলাইট স্টুডিও শো", "Late Night Stage Lights", listOf("late night show", "stage intro", "নাইট শো", "স্টেজ লাইট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("মেগাফোন লাইভ অ্যানাউন্সমেন্ট", "Podcast Premiere Horn", listOf("new episode", "premiere horn", "নতুন পর্ব ঘোষণা", "প্রিমিয়ার মাইক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_KINETIC_STRIPES_2D"),
            PodTheme("অপিনিয়ন হট টেক রোস্ট", "Hot Take Roast Mic", listOf("hot take", "unpopular opinion", "হট টেক", "ঝাঁঝালো আলোচনা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            PodTheme("কমেডি পডকাস্ট হাহা", "Comedy Show Laugh", listOf("comedy podcast", "funny moment", "কমেডি আড্ডা", "হাসির মুহূর্ত"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            PodTheme("হাঁ হয়ে যাওয়া রিয়্যাকশন", "Shocked Host Reaction", listOf("jaw drop", "host shock", "অবাক উপস্থাপক", "বিস্ময় রিয়্যাক্ট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_MEME_NEON_GRID"),
            PodTheme("পডকাস্ট এপিসোড কাউন্টডাউন", "Premiere Countdown 3-2-1", listOf("premiere timer", "live soon", "শুরু হচ্ছে", "প্রিমিয়ার টাইমার"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_TIME_VORTEX"),
            PodTheme("১০০কে সাবস্ক্রাইবার সেলিব্রেশন", "100K Milestone Party", listOf("100k milestone", "subscriber party", "সাবস্ক্রাইবার উৎসব", "মাইলফলক পার্টি"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            PodTheme("স্পনসর ভেরিফায়েড ব্যাজ", "Sponsored & Verified", listOf("verified partner", "sponsor check", "স্পন্সরড", "ভেরিফায়েড পার্টনার"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            PodTheme("এপিসোড চ্যাপ্টার নম্বর", "Episode Part Number", listOf("episode 1", "part number", "পর্ব নম্বর", "অধ্যায় ব্যাজ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("পডকাস্ট শোনোটস চেকলিস্ট", "Show Notes Takeaways", listOf("key takeaways", "show notes", "মূল আলোচ্য", "শো নোটস"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_INFO_CLEAN_SLATE"),
            PodTheme("ভাইরাল পডকাস্ট শেয়ার গ্রাফ", "Viral Clip Share Web", listOf("share network", "clip viral", "ভাইরাল শেয়ার", "ক্লিপ নেটওয়ার্ক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_MOTION_PRISM_2D"),
            PodTheme("রেপিড ফায়ার স্টপওয়াচ", "Rapid Fire Round Timer", listOf("rapid fire", "60 sec round", "র‍্যাপিড ফায়ার", "দ্রুত প্রশ্নোত্তর"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX"),
            PodTheme("র‍্যাপিড ফ্যাক্ট বা ক্যাপ", "Cap Detector Segment", listOf("truth check", "cap segment", "সত্য মিথ্যা পর্ব", "ক্যাপ ডিটেক্টর"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_ROAST_FIRE_DARK"),
            PodTheme("শিল্প ও মিডিয়া নিউজ প্রেজেন্টার", "Media Studio Host", listOf("studio host", "broadcast anchor", "স্টুডিও হোস্ট", "অনুষ্ঠান সঞ্চালক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_PRESS_DESK"),
            PodTheme("রহস্য পডকাস্ট হরর", "Mystery Horror Episode", listOf("true crime", "spooky story", "ভৌতিক গল্প", "রহস্য কাহিনী"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED"),
            PodTheme("ইমোজি এক্সপ্রেশন পপ", "Live Chat Emoji Pop", listOf("live chat emoji", "audience react", "লাইভ চ্যাট", "ইমোজি পপ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI, "BG_FUNNY_COMIC_POP"),
            PodTheme("বিপ সাউন্ড সেন্সর বার", "Bleep Censored Audio", listOf("bleep censor", "audio mute", "বিপ সেন্সর", "অডিও মিউট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_GLITCH_VHS"),
            PodTheme("সিনেম্যাটিক ক্ল্যাপার ইন্ট্রো", "Studio Tape Rolling", listOf("camera rolling", "take one", "টেক ওয়ান", "রেকর্ডিং শুরু"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "BG_CINEMA_NOIR_SPOTLIGHT"),
            PodTheme("ডাউনলোড অডিও ফাইল", "MP3 Audio Download", listOf("podcast mp3", "audio link", "অডিও ডাউনলোড", "পডকাস্ট লিংক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_INFO_CLEAN_SLATE"),
            PodTheme("লিসেন অন স্ক্যান কিউআর", "Scan To Listen QR", listOf("spotify qr", "listen qr", "শুনতে স্ক্যান", "অডিও কিউআর"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("পডকাস্ট ওয়েবসাইট লিংক", "Channel Website Link", listOf("podcast site", "link in bio", "লিংক ইন বায়ো", "চ্যানেল ওয়েব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_INFO_CLEAN_SLATE"),
            PodTheme("অডিও প্লেয়ার প্রোগ্রেস", "Audio Track Progress", listOf("track progress", "listen bar", "অডিও বার", "প্লেব্যাক মিটার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("নিয়ন পডকাস্ট রিং", "Glowing Studio Ring", listOf("ring light", "neon halo", "রিং লাইট", "স্টুডিও হ্যালো"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_MOTION_PRISM_2D"),
            PodTheme("ঝিলিক স্টার পপ", "Star Guest Intro Glint", listOf("star guest", "vip glint", "তারকা অতিথি", "ঝিলিক ইন্ট্রো"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_PARTICLE_STARFIELD_2D"),
            PodTheme("গোল্ড মেডেল টপ পডকাস্ট", "Best Podcast Award", listOf("podcast award", "chart topper", "সেরা পডকাস্ট", "অ্যাওয়ার্ড জয়"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.MEDAL_RIBBON_HONOR, "BG_LUXURY_GOLD_OBSIDIAN"),
            PodTheme("মিলিয়ন ভিউ স্ট্যাট পপ", "Million Streams Stat", listOf("million streams", "total listens", "মিলিয়ন ভিউ", "শ্রোতা সংখ্যা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_DUOTONE_STUDIO_2D"),
            PodTheme("স্মার্ট ডিপ আইকিউ আলোচনা", "Deep Thought Podcast", listOf("science pod", "smart talk", "গভীর আলোচনা", "বিজ্ঞান আড্ডা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_COSMOS_NEBULA"),
            PodTheme("স্পেস রোবট টেক টক", "Tech & AI Podcast", listOf("tech pod", "ai future talk", "টেক পডকাস্ট", "ভবিষ্যৎ আড্ডা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "BG_AI_MATRIX"),
            PodTheme("অ্যানিমেটেড মেগা পাঞ্চলাইন", "Clip Hook Mega Text", listOf("clip hook", "viral caption", "ক্লিপ হুক", "মেগা ক্যাপশন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_KINETIC_STRIPES_2D"),
            PodTheme("ফোকাস অ্যারো পয়েন্টার", "Highlight Guest Arrow", listOf("speaker arrow", "point out", "বক্তা নির্দেশ", "হাইলাইট তীর"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_DUOTONE_STUDIO_2D"),
            PodTheme("ব্রিলিয়ান্ট আইডিয়া বাল্ব", "Creator Idea Spark", listOf("podcast idea", "brainstorm", "আইডিয়া স্পার্ক", "ব্রেইনস্টর্ম"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("লাইক শেয়ার ডুডল রিং", "Creator Highlight Doodle", listOf("circle note", "chalk underline", "চক হাইলাইট", "বৃত্ত দাগ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_FUNNY_COMIC_POP"),
            PodTheme("ক্রিয়েটর গ্রোথ কয়েন", "Monetization Revenue", listOf("ad revenue", "creator fund", "মনিটাইজেশন", "চ্যানেল আয়"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "BG_BUSINESS_TOWER"),
            PodTheme("সফল স্পন্সর ডিল", "Brand Sponsor Deal", listOf("brand deal", "sponsorship", "ব্র্যান্ড ডিল", "স্পন্সর চুক্তি"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HANDSHAKE, "BG_LUXURY_GOLD_OBSIDIAN"),
            PodTheme("গ্লোবাল লিসেনার্স ম্যাপ", "Worldwide Listeners", listOf("global audience", "world fans", "বিশ্বজুড়ে শ্রোতা", "গ্লোবাল ফ্যান"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            PodTheme("সাপ্তাহিক রিলিজ ক্যালেন্ডার", "Weekly Drop Schedule", listOf("every friday", "weekly show", "সাপ্তাহিক শো", "প্রচার সময়সূচি"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_TIME_VORTEX"),
            PodTheme("পডকাস্ট মাইলস্টোন আর্ক", "Season Arc Progress", listOf("season finale", "series arc", "সিজন সমাপ্তি", "সিরিজ মাইলফলক"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_DOC_ARCHIVE_ROYAL"),
            PodTheme("সতর্কতা বিতর্কিত অধ্যায়", "Controversial Take Alert", listOf("controversy", "debate alert", "বিতর্কিত প্রসঙ্গ", "উত্তপ্ত বিতর্ক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_BREAKING_RED"),
            PodTheme("ভালো বনাম খারাপ তুলনা", "Pros Cons Review Row", listOf("review pros cons", "honest review", "রিভিউ তুলনা", "ভালো মন্দ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_INFO_CLEAN_SLATE"),
            PodTheme("থাম্বনেইল ফটো এডিট", "Podcast Cover Frame", listOf("cover art", "episode thumb", "কভার আর্ট", "পর্ব থাম্বনেইল"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_PODCAST_STUDIO_NEON"),
            PodTheme("অডিও গ্লিচ ট্রানজিশন", "Static Cut Glitch", listOf("audio static", "glitch transition", "স্ট্যাটিক কাট", "গ্লিচ ইফেক্ট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS")
        ) // 56 themes

        val motions = listOf(
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Bounce" to "বাউন্স" to StickerMotion.BOUNCE,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE,
            "Float" to "ফ্লোট" to StickerMotion.FLOAT
        ) // 56 * 8 = 448 items

        val palettes = listOf(
            0xFFEC4899L to 0xFF06B6D4L,
            0xFFFACC15L to 0xFFE11D48L,
            0xFF8B5CF6L to 0xFF38BDF8L,
            0xFFE11D48L to 0xFFFFFFFFL,
            0xFF06B6D4L to 0xFFFACC15L,
            0xFF10B981L to 0xFFEC4899L,
            0xFFF97316L to 0xFF8B5CF6L,
            0xFF38BDF8L to 0xFFFDE047L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "pod28_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "A$num",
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
