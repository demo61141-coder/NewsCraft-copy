package com.example.model

/**
 * Part 21 (424 Entries): 53 x 8 Animated Creator Reactions, Social CTAs, Emojis, Sound Equalizers,
 * Bell Alerts & Viral Community Motion Stickers.
 */
object StickerCatalogPart21 {
    private data class SocialTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            SocialTheme("বেল বাটন সুইং অ্যালার্ট", "Ringing Bell Swing", listOf("bell icon", "turn on bell", "বেল বাজান", "সাবস্ক্রাইব বেল"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("লাইক থাম্বস আপ পপ", "Thumbs Up Like Pop", listOf("hit like", "smash like", "লাইক দিন", "থাম্বস পপ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "BG_DUOTONE_STUDIO_2D"),
            SocialTheme("ফলো ও বুকমার্ক ট্যাগ", "Follow & Save Badge", listOf("bookmark post", "follow page", "পেজ ফলো", "পোস্ট সেভ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_SOCIAL_NEON"),
            SocialTheme("শেয়ার নেটওয়ার্ক লিংক", "Share Viral Network", listOf("share link", "repost now", "শেয়ার করুন", "ভাইরাল নেটওয়ার্ক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_MOTION_PRISM_2D"),
            SocialTheme("ইকুয়ালাইজার ভয়েস বিট", "Equalizer Voice Beat", listOf("audio visualizer", "podcast bars", "ভয়েস বিট", "অডিও মিটার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("ম্যাগনেট ফলোয়ার গ্রোথ", "Follower Magnet Pull", listOf("audience magnet", "grow channel", "দর্শক টান", "চ্যানেল গ্রোথ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_DUOTONE_STUDIO_2D"),
            SocialTheme("দর্শক কমেন্ট বাবল", "Viewer Comment Pop", listOf("comment below", "opinion drop", "কমেন্ট করুন", "মতামত দিন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_MEME_NEON_GRID"),
            SocialTheme("সাবস্ক্রাইব অ্যারো পয়েন্ট", "Pointer to Subscribe", listOf("subscribe arrow", "cta arrow", "নিচে সাবস্ক্রাইব", "তীর চিহ্ন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.ARROW_POINTER, "BG_KINETIC_STRIPES_2D"),
            SocialTheme("হাহা কমেডি রিয়্যাকশন", "Comic Laugh Pop", listOf("lol react", "comedy burst", "হাহা ইমোজি", "হাসির পপ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            SocialTheme("শকড মিম রিয়্যাক্ট", "Shocked Reaction Pop", listOf("omg react", "jawdrop", "অবাক মুখ", "ওএমজি শক"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_MEME_NEON_GRID"),
            SocialTheme("ভেরিফায়েড ব্লু টিক", "Verified Checkmark", listOf("verified account", "blue badge", "ভেরিফায়েড ব্যাজ", "সঠিক টিক"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            SocialTheme("মাইক্রোফোন পডকাস্ট হুক", "Podcast Studio Hook", listOf("podcast hook", "creator mic", "পডকাস্ট ক্লিপ", "ক্রিয়েটর মাইক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MICROPHONE, "BG_PRESS_DESK"),
            SocialTheme("লাইভ ব্রডকাস্ট স্টুডিও", "Live Stream Spotlight", listOf("live stream", "on air studio", "লাইভ স্ট্রিম", "অন এয়ার"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_KINETIC_STRIPES_2D"),
            SocialTheme("ক্যামেরা বিহাইন্ড সিনস", "Creator Camera Shoot", listOf("vlog camera", "behind scenes", "ভ্লগ শুটিং", "ক্যামেরা রেকর্ড"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CAMERA_MEDIA, "BG_DUOTONE_STUDIO_2D"),
            SocialTheme("ভাইরাল স্পার্কেল গ্লো", "Viral Sparkle Badge", listOf("aesthetic sparkle", "glowing post", "ঝিলমিল পোস্ট", "ভাইরাল গ্লো"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_PARTICLE_STARFIELD_2D"),
            SocialTheme("মেগাফোন ট্রেন্ড ঘোষণা", "Trend Alert Megaphone", listOf("trend alert", "big update", "ট্রেন্ড ঘোষণা", "বড় আপডেট"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_KINETIC_STRIPES_2D"),
            SocialTheme("কাইনেটিক ভাইরাল ক্যাপশন", "Kinetic Viral Caption", listOf("viral caption", "reel title", "ভাইরাল টাইটেল", "রিলস ক্যাপশন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("কোটেশন উক্তি স্লাইড", "Creator Quote Slide", listOf("creator quote", "reel quote", "উক্তি স্লাইড", "সংলাপ কার্ড"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_INFO_CLEAN_SLATE"),
            SocialTheme("পপ-আপ ইমোজি ক্লাস্টার", "Pop Emoji Burst", listOf("emoji burst", "sticker reaction", "ইমোজি ঝড়", "রিয়্যাকশন বুস্ট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI, "BG_FUNNY_COMIC_POP"),
            SocialTheme("রোস্ট ফায়ার কমেন্ট", "Spicy Roast Fire", listOf("spicy comment", "roast fire", "গরম রোস্ট", "আগুন কমেন্ট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            SocialTheme("ক্লাউন মিম এক্সপোজ", "Meme Clown Reveal", listOf("meme clown", "funny expose", "মিম ক্লাউন", "ফানি এক্সপোজ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "BG_ROAST_FIRE_DARK"),
            SocialTheme("স্যাটায়ার স্লো ক্ল্যাপ", "Ironic Slow Clap", listOf("ironic clap", "sarcastic meme", "মিম তালি", "ব্যঙ্গ রিয়্যাক্ট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "BG_FUNNY_COMIC_POP"),
            SocialTheme("লাই ডিটেক্টর মিম পপ", "Cap Or Fact Meter", listOf("no cap", "cap meter", "নো ক্যাপ", "সত্য-মিথ্যা মিম"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_MEME_NEON_GRID"),
            SocialTheme("সাউন্ড ওয়েভ মিউজিক", "Beat Music Loop", listOf("bgm beat", "audio sync", "মিউজিক লুপ", "তাল মিলানো"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MUSIC_AUDIO, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("অদ্ভুত সাউন্ড মিম", "Meme Sound Effect", listOf("meme sfx", "funny boing", "মিম সাউন্ড", "ফানি শব্দ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_FUNNY_COMIC_POP"),
            SocialTheme("হৃদয় দান ও ভালোবাসা", "Community Love Heart", listOf("community love", "fans heart", "দর্শকের ভালোবাসা", "হার্ট পপ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HEART_DONATE, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("ব্রোকেন হার্ট ইমোশনাল", "Emotional Story Heart", listOf("sad edit", "emotional twist", "স্যাড এডিট", "ইমোশনাল কার্ড"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_DUOTONE_STUDIO_2D"),
            SocialTheme("ট্রেন্ডিং ডায়মন্ড কিউব", "Trending Story Cube", listOf("story cube", "reel highlight", "স্টোরি কিউব", "হাইলাইট বক্স"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_MOTION_PRISM_2D"),
            SocialTheme("স্টেজ অ্যাওয়ার্ড ট্রফি", "Creator Award Trophy", listOf("creator award", "silver play", "অ্যাওয়ার্ড ট্রফি", "সেরা ক্রিয়েটর"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_CELEBRATION_PARTY"),
            SocialTheme("১ মিলিয়ন সাবস্ক্রাইবার", "Milestone Stat Pop", listOf("1m milestone", "subscriber count", "মাইলফলক সংখ্যা", "সাবস্ক্রাইবার পপ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_COSMOS_NEBULA"),
            SocialTheme("ওয়েবসাইট লিংক বায়ো", "Link In Bio Bar", listOf("link in bio", "website visit", "বায়ো লিংক", "ওয়েবসাইট ভিজিট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_INFO_CLEAN_SLATE"),
            SocialTheme("স্ক্যান কিউআর ফলো", "Scan QR To Follow", listOf("qr follow", "channel qr", "কিউআর ফলো", "চ্যানেল স্ক্যান"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_DUOTONE_STUDIO_2D"),
            SocialTheme("চেকলিস্ট টপ টিপস", "Creator Checklist Bars", listOf("creator tips", "top rules", "ক্রিয়েটর টিপস", "সেরা নিয়ম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_INFO_CLEAN_SLATE"),
            SocialTheme("নাম্বার ওয়ান র‍্যাংকিং", "Rank #1 Step Badge", listOf("number one", "top rank", "এক নম্বর", "র‍্যাংকিং ব্যাজ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_KINETIC_STRIPES_2D"),
            SocialTheme("পজিটিভ গ্রোথ কয়েন", "Monetization Coin Stack", listOf("monetize", "ad revenue", "মনিটাইজেশন", "চ্যানেল আয়"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "BG_BUSINESS_TOWER"),
            SocialTheme("সেভ ফর লেটার পিন", "Bookmark Pin Marker", listOf("pin post", "save note", "পিন করে রাখুন", "বুকমার্ক"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("রিপোস্ট গ্রাফ কানেক্ট", "Viral Reach Graph", listOf("viral reach", "algorithm boost", "অ্যালগরিদম বুস্ট", "রিচ গ্রাফ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_MOTION_PRISM_2D"),
            SocialTheme("টাইমার ৩-২-১ শর্টস", "Shorts Timer Pop", listOf("shorts timer", "hook countdown", "শর্টস টাইমার", "হুক কাউন্ট"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_KINETIC_STRIPES_2D"),
            SocialTheme("রকেট বুস্ট চ্যানেল", "Channel Rocket Boost", listOf("channel boost", "viral orbit", "চ্যানেল বুস্ট", "রকেট গ্রোথ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            SocialTheme("টপ সিক্রেট রিভিল", "Secret Reveal Glow", listOf("secret tip", "pro trick", "গোপন টিপস", "প্রো ট্রিক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_DUOTONE_STUDIO_2D"),
            SocialTheme("পোল জরিপ তুলনা", "Audience Poll Compare", listOf("poll vote", "which better", "পোল ভোট", "কোনটা সেরা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_MEME_NEON_GRID"),
            SocialTheme("সিলমোহর প্রো অনুমোদন", "Creator Verified Seal", listOf("authentic clip", "original content", "আসল কন্টেন্ট", "অরিজিনাল সিল"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            SocialTheme("ডিজাইন ফ্রেম রেশিও", "Reels Frame Crop", listOf("aspect ratio", "canvas frame", "ফ্রেম রেশিও", "রিলস সাইজ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("ওয়্যারলেস এয়ারড্রপ শেয়ার", "Quick AirShare Clip", listOf("airdrop clip", "fast send", "দ্রুত শেয়ার", "ফাইল ট্রান্সফার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_MOTION_PRISM_2D"),
            SocialTheme("জিনিয়াস ২ডি আইডিয়া", "Smart Creator Idea", listOf("smart idea", "200 iq edit", "স্মার্ট আইডিয়া", "দারুণ বুদ্ধি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_COSMOS_NEBULA"),
            SocialTheme("স্পুকি প্র্যাঙ্ক রিল", "Spooky Prank Sticker", listOf("ghost prank", "halloween reel", "ভূত প্র্যাঙ্ক", "ভৌতিক রিল"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED"),
            SocialTheme("হিরো কার্টুন এন্ট্রি", "Cartoon Hero Pop", listOf("toon character", "avatar entry", "কার্টুন এন্ট্রি", "হিরো অ্যাভাটার"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CARTOON_HERO, "BG_FUNNY_COMIC_POP"),
            SocialTheme("কমিক ডুডল ফ্লেয়ার", "Neon Doodle Flare", listOf("neon doodle", "glow pen", "নিয়ন ডুডল", "আলো পেন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_WAVE_GRADIENT_2D"),
            SocialTheme("লোডিং স্টোরি প্রোগ্রেস", "Story Progress Bar", listOf("story bar", "watch till end", "শেষ পর্যন্ত দেখুন", "স্টোরি লোডার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_KINETIC_STRIPES_2D"),
            SocialTheme("হাইপ কনফেটি উইন", "Win Celebration Pop", listOf("giveaway win", "winner party", "গিভঅ্যাওয়ে জয়", "উইনার পার্টি"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            SocialTheme("গ্লিচ জাম্প কাট", "Glitch Jump Cut", listOf("jump cut fx", "vhs buzz", "জাম্প কাট গ্লিচ", "ভিডিও জাম্প"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            SocialTheme("ব্লার গোপন অংশ", "Blur Mystery Strip", listOf("spoiler block", "blur strip", "স্পয়লার ব্লার", "গোপন অংশ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_ROAST_FIRE_DARK"),
            SocialTheme("স্পটলাইট গেস্ট ইন্ট্রো", "Guest Spotlight Glow", listOf("guest star", "special guest", "বিশেষ অতিথি", "গেস্ট ইন্ট্রো"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_DUOTONE_STUDIO_2D")
        ) // 53 themes

        val motions = listOf(
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Bounce" to "বাউন্স" to StickerMotion.BOUNCE,
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE
        ) // 53 * 8 = 424 items

        val palettes = listOf(
            0xFFEC4899L to 0xFFFACC15L,
            0xFF2563EBL to 0xFF38BDF8L,
            0xFFE11D48L to 0xFFFFFFFFL,
            0xFF06B6D4L to 0xFFFACC15L,
            0xFF8B5CF6L to 0xFFEC4899L,
            0xFF10B981L to 0xFFFDE047L,
            0xFFF97316L to 0xFFFFFFFFL,
            0xFF0EA5E9L to 0xFF10B981L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "soc21_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "S$num",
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
