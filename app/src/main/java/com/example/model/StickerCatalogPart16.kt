package com.example.model

/**
 * Part 16 (409 Entries): Funny, Meme, Roasting News, Satire, Expose, Drama & 5 New Thematic Backdrops.
 */
object StickerCatalogPart16 {
    private data class RoastTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val curated = listOf(
            sEntry("roast16_fire_mic", "Roast Fire Mic", "রোস্ট ফায়ার মাইক", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "ROAST", 0xFFE11D48, 0xFFF97316, sceneBgTheme = "BG_ROAST_FIRE_DARK", keywords = listOf("roast", "roasting", "burn mic", "savage", "রোস্ট", "রোস্টিং", "খোঁচা", "কটাক্ষ", "পচানো", "ব্যঙ্গ")),
            sEntry("roast16_meme_shock", "Meme Shock Eyes", "মিম অবাক চোখ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "WTF?", 0xFFFACC15, 0xFFEF4444, sceneBgTheme = "BG_MEME_NEON_GRID", keywords = listOf("meme shock", "wtf", "bruh", "mind blown", "শকড", "ভ্যাবাচ্যাকা", "হাঁ হয়ে", "কী দেখলাম")),
            sEntry("roast16_laugh_lol", "Funny Haha LOL", "হাহা ফানি রিয়্যাকশন", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "HAHA", 0xFFEC4899, 0xFFFACC15, sceneBgTheme = "BG_FUNNY_COMIC_POP", keywords = listOf("funny", "comedy", "laugh", "haha", "lol", "hilarious", "joke", "ফানি", "হাসি", "হাহা", "কমেডি", "মজা", "মজার", "কৌতুক")),
            sEntry("roast16_clown_expose", "Clown Expose Badge", "জোকার ও মুখোশ উন্মোচন", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "EXPOSE", 0xFFDC2626, 0xFFFACC15, sceneBgTheme = "BG_ROAST_FIRE_DARK", keywords = listOf("clown", "expose", "hypocrisy", "joker", "ভণ্ডামি", "ভাওতাবাজি", "জোকার", "নাটকীয়তা", "এক্সপোজ", "মুখোশ উন্মোচন")),
            sEntry("roast16_sarcasm_roll", "Sarcasm Eye Roll", "সাবাস স্যাটায়ার তালি", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "WOW", 0xFF9333EA, 0xFFFDE047, sceneBgTheme = "BG_FUNNY_COMIC_POP", keywords = listOf("sarcasm", "slow clap", "eyeroll", "irony", "সাবাস", "বাহবা", "ব্যঙ্গাত্মক", "তাচ্ছিল্য", "তালি", "সার্কাজম", "আইরোল")),
            sEntry("roast16_cap_lie", "Lie Detector Meter", "ভুয়া দাবি ও মিথ্যাচার", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "CAP", 0xFFB91C1C, 0xFFFACC15, sceneBgTheme = "BG_ROAST_FIRE_DARK", keywords = listOf("cap", "lie detector", "fake claim", "bluff", "মিথ্যাচার", "মিথ্যা", "ভুয়া দাবি", "চাপাবাজি", "গুজব", "ধাপ্পাবাজি")),
            sEntry("ktext16_mega_slam", "Kinetic Mega Slam", "কাইনেটিক মেগা টেক্সট", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "SLAM", 0xFF06B6D4, 0xFFFACC15, sceneBgTheme = "BG_MEME_NEON_GRID", keywords = listOf("kinetic text", "mega title", "punchline", "slam text", "কাইনেটিক", "মেগা টেক্সট", "মেগা", "স্ল্যাম", "পাঞ্চলাইন", "শিরোনাম পপ")),
            sEntry("ktext16_quote_box", "Quote Speech Box", "উক্তি ও বক্তব্য কার্ড", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "QUOTE", 0xFF2563EB, 0xFFFACC15, sceneBgTheme = "BG_INFO_CLEAN_SLATE", keywords = listOf("quote", "statement card", "viral quote", "উক্তি", "মন্তব্য কার্ড", "উদ্ধৃতি", "ভাইরাল উক্তি")),
            sEntry("info16_stat_pop", "Big Number Stat Pop", "বড় পরিসংখ্যান কার্ড", StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "STAT", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_INFO_CLEAN_SLATE", keywords = listOf("stat pop", "big number", "million count", "billion stat", "কোটি পরিসংখ্যান", "শতাংশ পপ", "হিসাব কার্ড")),
            sEntry("info16_spotlight", "Spotlight Trophy Hero", "সেরা সম্মাননা স্পটলাইট", StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "GOAT", 0xFFF59E0B, 0xFFFFFFFF, sceneBgTheme = "BG_DOC_ARCHIVE_SEPIA", keywords = listOf("winner", "goat", "champion", "masterpiece", "legend", "সেরা", "চ্যাম্পিয়ন", "স্বর্ণপদক", "বীরত্ব", "সাফল্যগাথা")),
            sEntry("drama16_broken_heart", "Heartbreak Plot Twist", "নাটকীয় প্লট টুইস্ট", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "TWIST", 0xFFE11D48, 0xFFF43F5E, sceneBgTheme = "BG_DOC_ARCHIVE_SEPIA", keywords = listOf("heartbreak", "betrayal", "plot twist", "dramatic", "প্লট টুইস্ট", "বিশ্বাসঘাতকতা", "মন ভাঙা", "আক্ষেপ")),
            sEntry("info16_brain_iq", "200 IQ Genius Fact", "২০০ আইকিউ মগজ তথ্য", StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "200IQ", 0xFF06B6D4, 0xFFEC4899, sceneBgTheme = "BG_INFO_CLEAN_SLATE", keywords = listOf("genius", "200 iq", "brain fact", "mindset", "২০০ আইকিউ", "বুদ্ধিমত্তা", "জানা অজানা", "মগজ", "অবাক তথ্য")),

            bgEntry("bgg_roast_fire", "Roast Fire Dark BG", "রোস্ট ফায়ার ব্যাকগ্রাউন্ড", AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK", 0xFF440A14, 0xFFF97316, listOf("roast bg", "fire studio", "রোস্ট ব্যাকগ্রাউন্ড")),
            bgEntry("bgg_funny_comic", "Funny Comic Pop BG", "ফানি কমিক পপ ব্যাকগ্রাউন্ড", AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP", 0xFF4A185C, 0xFFFACC15, listOf("funny bg", "comic halftone", "ফানি ব্যাকগ্রাউন্ড")),
            bgEntry("bgg_meme_neon", "Meme Neon Grid BG", "মিম নিয়ন গ্রিড ব্যাকগ্রাউন্ড", AnimatedStickerKind.MEME_SHOCK_EYES, "BG_MEME_NEON_GRID", 0xFF0C1840, 0xFFEC4899, listOf("meme bg", "synthwave grid", "মিম ব্যাকগ্রাউন্ড")),
            bgEntry("bgg_info_slate", "Info Clean Slate BG", "তথ্যবহুল স্লেট ব্যাকগ্রাউন্ড", AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_INFO_CLEAN_SLATE", 0xFF0C223E, 0xFF10B981, listOf("informative bg", "explainer slate", "তথ্যবহুল ব্যাকগ্রাউন্ড")),
            bgEntry("bgg_doc_sepia", "Doc Archive Sepia BG", "ডকুমেন্টারি আর্কাইভ সেপিয়া", AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_DOC_ARCHIVE_SEPIA", 0xFF2A1E14, 0xFFF59E0B, listOf("archive sepia", "documentary film", "আর্কাইভ ব্যাকগ্রাউন্ড"))
        )

        val themes = listOf(
            RoastTheme("ভাইরাল মিম রিয়্যাক্ট", "Viral Meme React", listOf("viral meme", "meme template", "ভাইরাল মিম", "মিম"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_MEME_NEON_GRID"),
            RoastTheme("রোস্টিং হট টেক", "Roasting Hot Take", listOf("hot take", "spicy roast", "গরম কটাক্ষ", "রোস্ট শট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            RoastTheme("হাস্যরস ও কমেডি ক্লিপ", "Comedy Laugh Track", listOf("standup", "sitcom", "কমেডি ক্লিপ", "হাস্যরস"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            RoastTheme("ভণ্ডামি মুখোশ উন্মোচন", "Hypocrisy Exposed", listOf("double standard", "exposed", "দুই মুখোশ", "ভণ্ডামি ফাঁস"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "BG_ROAST_FIRE_DARK"),
            RoastTheme("ব্যঙ্গাত্মক তালি", "Sarcastic Slow Clap", listOf("clapback", "troll", "ট্রল", "খোঁচা মারা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "BG_FUNNY_COMIC_POP"),
            RoastTheme("চাপাবাজি ও গুজব মিটার", "Bluff & Rumor Meter", listOf("rumor mill", "tall tale", "চাপাবাজ", "গুজববাজি"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_ROAST_FIRE_DARK"),
            RoastTheme("অবাক কাণ্ড ডাবল টেক", "Double Take Shock", listOf("astonished", "jaw drop", "চমকে ওঠা", "হতবাক"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_FUNNY_COMIC_POP"),
            RoastTheme("ইন্টারনেট ট্রল জবাব", "Internet Troll Comeback", listOf("comeback", "counter roast", "পল্টা জবাব", "সাইবার ট্রল"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_MEME_NEON_GRID"),
            RoastTheme("ড্রামা ও গসিপ ব্রেক", "Gossip Drama Alert", listOf("gossip", "controversy", "গুঞ্জন", "বিতর্ক"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_ROAST_FIRE_DARK"),
            RoastTheme("কমিক ধামাকা পপ", "Comic Boom Slam", listOf("slapstick", "pun", "রসিকতা", "কৌতুকপূর্ণ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT, "BG_FUNNY_COMIC_POP"),
            RoastTheme("ফ্যাক্ট বনাম গুজব", "Fact vs Hoax Check", listOf("hoax", "debunked", "গুজব যাচাই", "সত্যতা যাচাই"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_INFO_CLEAN_SLATE"),
            RoastTheme("টপ স্ক্রিপ্ট পাঞ্চলাইন", "Script Punchline Drop", listOf("punchline", "mic drop", "মাইক ড্রপ", "চরম সংলাপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_ROAST_FIRE_DARK"),
            RoastTheme("রিয়্যাকশন ফেস জুম", "Reaction Zoom Cut", listOf("awkward", "cringe", "ক্রিঞ্জ", "অস্বস্তিকর"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_FUNNY_COMIC_POP"),
            RoastTheme("বোল্ড স্যাটায়ার নিউজ", "Bold Satire Desk", listOf("satire news", "parody", "প্যারোডি", "রম্য সংবাদ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_NEWS_CLIPPING_DARK"),
            RoastTheme("হাসির তুফান ইমোজি", "Laughter Riot Burst", listOf("giggle", "chuckling", "খিলখিল হাসি", "প্রাণখোলা হাসি"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_CELEBRATION_PARTY"),
            RoastTheme("জোকার সার্কাস পার্টি", "Clown Circus Logic", listOf("absurd logic", "nonsense", "আজগুবি যুক্তি", "হাস্যকর দাবি"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "BG_COMIC_BURST"),
            RoastTheme("তাচ্ছিল্য ভরা প্রশংসা", "Sarcastic Praise", listOf("bravo", "ironic clap", "হায়রে কপাল", "বাহ বেশ"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "BG_FUNNY_COMIC_POP"),
            RoastTheme("ফেসবুক কমেন্ট রোস্ট", "Comment Section Roast", listOf("comment roast", "netizens", "নেটিজেন", "কমেন্ট ঝড়"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_SOCIAL_NEON"),
            RoastTheme("স্ক্রিনশট প্রমাণ কার্ড", "Receipt & Screenshot", listOf("receipts", "screenshot proof", "স্ক্রিনশট", "হাতে-নাতে"), StickerCategory.GOV_CARD, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_ROAST_FIRE_DARK"),
            RoastTheme("ফানি এডিট স্পটলাইট", "Comedy Edit Spotlight", listOf("blooper", "fail", "ব্লুপার", "ফানি ফেল"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_MEME_NEON_GRID"),
            RoastTheme("ব্রেকিং গ্লিচ শক", "Glitch Shock Transition", listOf("record scratch", "freeze frame", "গ্লিচ শক", "পজ ইফেক্ট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            RoastTheme("অদ্ভুত কান্ডকারখানা", "Bizarre Viral Story", listOf("bizarre", "strange tale", "তাজ্জব কাণ্ড", "বিচিত্র ঘটনা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_SPOOKY_HAUNTED"),
            RoastTheme("কান ফাটানো অ্যালার্ম মিম", "Meme Alarm Red Alert", listOf("meme siren", "chaos", "হুলস্থুল", "তুমুল কাণ্ড"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_BREAKING_RED"),
            RoastTheme("২০০ আইকিউ চাল", "Big Brain Move", listOf("smart move", "outsmarted", "বুদ্ধির চাল", "চালাকি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_MEME_NEON_GRID"),
            RoastTheme("প্লট টুইস্ট মোড়", "Sudden Plot Twist", listOf("unexpected turn", "twist", "অপ্রত্যাশিত মোড়", "নাটকীয় মোড়"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_NEWS_CLIPPING_DARK"),
            RoastTheme("কার্টুন দৌড় ও তাড়া", "Cartoon Chase Loop", listOf("tom jerry", "chase", "দৌড়ঝাঁপ", "কার্টুন ধাওয়া"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CARTOON_HERO, "BG_FUNNY_COMIC_POP"),
            RoastTheme("সেন্সরড বিপ শট", "Censored Bleep Bar", listOf("bleep", "censored joke", "বিপ সাউন্ড", "গোপন কথা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_ROAST_FIRE_DARK"),
            RoastTheme("ট্রিগার্ড ফ্লেম এফেক্ট", "Triggered Flame Glow", listOf("triggered", "furious roast", "রাগান্বিত", "ট্রিগার্ড"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.FIRE_FLAME, "BG_ROAST_FIRE_DARK"),
            RoastTheme("রিভার্স ইউ-টার্ন মিম", "U-Turn Flip Claim", listOf("flip flop", "u-turn", "ইউ-টার্ন", "ডিগবাজি"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_MEME_NEON_GRID"),
            RoastTheme("দর্শকের মাথা ঘোরানো", "Mind-Bending Stat", listOf("mind blown", "crazy stat", "মাথা ঘোরানো", "বিস্ময়কর হিসাব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_COSMOS_NEBULA"),
            RoastTheme("ভাইরাল উক্তি বক্স", "Viral Dialogue Box", listOf("dialogue", "catchphrase", "ভাইরাল ডায়ালগ", "সংলাপ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_FUNNY_COMIC_POP"),
            RoastTheme("ট্রল অ্যারো নির্দেশ", "Red Meme Arrow", listOf("red arrow", "look here", "লাল তীর", "এদিকে দেখুন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_MEME_NEON_GRID"),
            RoastTheme("রংতামাশা ডুডল স্কেচ", "Playful Doodle Ink", listOf("doodle comedy", "sketch pen", "মজার স্কেচ", "ডুডল আর্ট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_FUNNY_COMIC_POP"),
            RoastTheme("পকেট খালি ফানি কার্ড", "Broke Wallet Meme", listOf("broke", "empty pocket", "পকেট খালি", "মানিব্যাগ ফাঁকা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.PRICE_DROP_CHART, "BG_COMIC_BURST"),
            RoastTheme("হতাশার শূন্য ব্যালেন্স", "Zero Credibility Stamp", listOf("zero trust", "no proof", "ভিত্তিহীন", "শূন্য প্রমাণ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "BG_ROAST_FIRE_DARK"),
            RoastTheme("রোস্ট কাউন্টার ৩-২-১", "Roast Drop Countdown", listOf("roast timer", "wait for it", "এখনই দেখুন", "অপেক্ষার পালা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_MEME_NEON_GRID"),
            RoastTheme("সেরা মিম ট্রফি", "Meme King Trophy", listOf("meme king", "top roast", "সেরা মিম", "শ্রেষ্ঠ কৌতুক"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_CELEBRATION_PARTY"),
            RoastTheme("গোপন তথ্য ফাঁস", "Spill The Tea Reveal", listOf("spill tea", "secret leak", "গোপন ফাঁস", "ফাঁস হওয়া অডিও"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_ROAST_FIRE_DARK"),
            RoastTheme("ভৌতিক ফানি প্র্যাঙ্ক", "Spooky Comedy Prank", listOf("prank", "spooky joke", "প্র্যাঙ্ক", "মজার ভুত"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED"),
            RoastTheme("রিপোর্টারের অবাক প্রশ্ন", "Confused Reporter Look", listOf("confused", "what happened", "ভ্যাবাচ্যাকা", "কী হলো"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_FUNNY_COMIC_POP"),
            RoastTheme("কুইক জুম রিঅ্যাকশন", "Quick Reaction Pop", listOf("reaction clip", "wtf face", "মুখভঙ্গি", "তাৎক্ষণিক রিয়্যাক্ট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI, "BG_MEME_NEON_GRID"),
            RoastTheme("টিভি স্টুডিও প্যারোডি", "Late Night Parody Desk", listOf("late night", "talk show", "টক শো", "রসিকতা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_STUDIO_DESK"),
            RoastTheme("সোশ্যাল মিডিয়া ঝড়", "Social Storm Trending", listOf("trending", "social storm", "ট্রেন্ডিং", "ভাইরাল ঝড়"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_CTA, "BG_SOCIAL_NEON"),
            RoastTheme("নকল বনাম আসল মিম", "Expectation vs Reality", listOf("expectation", "reality check", "বাস্তবতা বনাম কল্পনা", "আসল রূপ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_FUNNY_COMIC_POP"),
            RoastTheme("টিকটক রিল ট্রেন্ড", "Short Reel Viral Hook", listOf("reels hook", "fyp", "শর্টস হুক", "রিলস ট্রেন্ড"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_MEME_NEON_GRID"),
            RoastTheme("লাখ টাকার মজার ধাঁধা", "Tricky Riddle Question", listOf("riddle", "brainteaser", "ধাঁধা", "বুদ্ধির খেলা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_INFO_CLEAN_SLATE"),
            RoastTheme("কড়া সমালোচনা শট", "Sharp Critique Card", listOf("critique", "editorial roast", "কড়া সমালোচনা", "চাবুক"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_NEWS_CLIPPING_DARK"),
            RoastTheme("অযৌক্তিক মন্তব্য ফাঁস", "Wild Statement Quote", listOf("absurd quote", "statement", "উদ্ভট মন্তব্য", "বেফাঁস কথা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_ROAST_FIRE_DARK"),
            RoastTheme("চিয়ার্স ও সেলিব্রেশন", "Comedy Win Confetti", listOf("victory meme", "confetti", "আনন্দ উল্লাস", "ফুর্তি"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            RoastTheme("অদ্ভুত যুক্তির সার্কাস", "Circus Logic Meter", listOf("illogical", "circus", "খামখেয়ালী", "সার্কাস"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "BG_FUNNY_COMIC_POP"),
            RoastTheme("সন্দেহজনক দাবি পিন", "Suspicious Claim Radar", listOf("sus", "suspicious", "সন্দেহজনক", "গোলমেলে"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_MEME_NEON_GRID"),
            RoastTheme("রাতারাতি তারকা বনে যাওয়া", "Overnight Viral Fame", listOf("overnight fame", "viral star", "রাতারাতি ভাইরাল", "তারকাখ্যাতি"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_SOCIAL_NEON"),
            RoastTheme("বন্ধুত্ব ও ঠাট্টা-মশকরা", "Friendly Banter Badge", listOf("banter", "friends joke", "ঠাট্টা", "আড্ডা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            RoastTheme("ব্রেকআপ ও বিশ্বাসঘাতকতা", "Drama Breakup Twist", listOf("breakup", "betrayal", "সম্পর্ক বিচ্ছেদ", "প্রতারিত"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "BG_ROAST_FIRE_DARK"),
            RoastTheme("হঠাৎ ঘুম ভাঙা শক", "Sudden Wakeup Meme", listOf("woke up", "panik", "চমকে ওঠা", "ধড়ফড়"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "BG_GLITCH_VHS"),
            RoastTheme("সাউন্ড এফেক্ট ওহ-নো", "Oh-No Sound Meme", listOf("oh no", "bruh sound", "ওহ নো", "মিম সাউন্ড"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "BG_FUNNY_COMIC_POP")
        ) // 56 themes

        val styles = listOf(
            "Meme" to "মিম",
            "Roast" to "রোস্ট",
            "Pop" to "পপ",
            "Cut" to "কাট",
            "Viral" to "ভাইরাল",
            "SFX" to "সাউন্ড",
            "4K" to "৪কে"
        ) // 56 * 7 = 392 + 17 = 409 items

        val palettes = listOf(
            0xFFE11D48L to 0xFFFACC15L,
            0xFFEC4899L to 0xFF06B6D4L,
            0xFFF97316L to 0xFFFDE047L,
            0xFF8B5CF6L to 0xFFFACC15L,
            0xFF06B6D4L to 0xFFEC4899L,
            0xFFDC2626L to 0xFFFFFFFFL,
            0xFFF59E0BL to 0xFF7C3AEDL
        )

        val variants = buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "roast16_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "R$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = th.bg,
                            keywords = th.keywords
                        )
                    )
                }
            }
        }

        curated + variants
    }
}
