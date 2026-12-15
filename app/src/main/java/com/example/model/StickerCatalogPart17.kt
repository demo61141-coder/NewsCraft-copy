package com.example.model

/**
 * Part 17 (406 Entries): Kinetic Typography, Headline Slams, Quote Callouts, Big Stat Cards & Creator Stickers.
 */
object StickerCatalogPart17 {
    private data class KineticTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            KineticTheme("মেগা টাইটেল স্ল্যাম", "Mega Title Slam", listOf("title slam", "kinetic title", "টাইটেল স্ল্যাম", "মেগা শিরোনাম"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_MEME_NEON_GRID"),
            KineticTheme("ব্রেকিং কোট কার্ড", "Breaking Quote Card", listOf("quote card", "citation", "কোট কার্ড", "গুরুত্বপূর্ণ উক্তি"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("বড় সংখ্যা ও পরিসংখ্যান", "Big Number Reveal", listOf("big figure", "data stat", "বড় সংখ্যা", "সংখ্যা প্রকাশ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_DATA_MATRIX_DARK"),
            KineticTheme("শতকরা হার জরিপ", "Percentage Stat Pop", listOf("percentage", "ratio", "শতকরা হার", "অনুপাত"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("টপ ৫ তালিকা ব্যাজ", "Top 5 Ranked Badge", listOf("top 5", "ranking", "টপ ৫", "তালিকা র‍্যাংক"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_COSMOS_NEBULA"),
            KineticTheme("ধাপ ১-২-৩ গাইড", "Step By Step Guide", listOf("step guide", "how to", "ধাপে ধাপে", "পদ্ধতি গাইড"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("গুরুত্বপূর্ণ চেকলিস্ট", "Key Takeaways List", listOf("takeaways", "summary list", "মূল পয়েন্ট", "সারসংক্ষেপ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_GLASS_NAVY_RAYS"),
            KineticTheme("সত্য বনাম মিথ্যা কার্ড", "Truth vs Myth Card", listOf("truth vs myth", "fact vs fiction", "সত্য বনাম মিথ্যা", "গুজব বনাম সত্য"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("আগে বনাম পরে তুলনা", "Before After Split", listOf("before after", "transformation", "আগে বনাম পরে", "পরিবর্তন"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_COSMOS_NEBULA"),
            KineticTheme("মূল প্রশ্নবোধক টাইটেল", "Hook Question Slam", listOf("hook question", "curiosity", "কেন এমন হলো", "প্রশ্নবোধক"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.URGENT_QUESTION_BANNER, "BG_ROAST_FIRE_DARK"),
            KineticTheme("দৃষ্টি আকর্ষণ হাইলাইট", "Neon Focus Highlighter", listOf("text highlight", "underline fx", "হাইলাইট টেক্সট", "নজর কাড়া"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_MEME_NEON_GRID"),
            KineticTheme("বাঁকা অ্যারো পয়েন্টার", "Curved Kinetic Arrow", listOf("curved arrow", "pointer fx", "বাঁকা তীর", "নির্দেশক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("ফোকাস স্পটলাইট আলোক", "Spotlight Focus Glow", listOf("focus glow", "radial light", "ফোকাস লাইট", "উজ্জ্বল বৃত্ত"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("সাইবার গ্লিচ টেক্সট", "Cyber Glitch Text", listOf("glitch text", "cyber pop", "গ্লিচ টেক্সট", "সিগন্যাল কাট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            KineticTheme("দ্রুত কাউন্টার টিকার", "Fast Counter Matrix", listOf("counter fx", "rolling number", "কাউন্টার", "সংখ্যা গণনা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            KineticTheme("ফোল্ডার ও তথ্য ফাইল", "Dossier File Callout", listOf("dossier callout", "case file", "কেস ফাইল", "দলিলপত্র"), StickerCategory.GOV_CARD, AnimatedStickerKind.DOCUMENT_GAZETTE, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("পত্রিকা হেডলাইন কাটিং", "Press Headline Cutout", listOf("headline cutout", "newspaper crop", "পত্রিকার কাটিং", "হেডলাইন বক্স"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_NEWS_CLIPPING_DARK"),
            KineticTheme("অনুমোদিত সিলমোহর", "Approved Stamp Box", listOf("stamp box", "official seal", "সিলমোহর", "স্বীকৃতি"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("নাকচ ক্রস স্ট্যাম্প", "Rejected Stamp Mark", listOf("rejected stamp", "invalid", "বাতিল সিল", "ভুল প্রমাণ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "BG_ROAST_FIRE_DARK"),
            KineticTheme("অনুসন্ধানী আতশকাঁচ", "Investigative Zoom", listOf("zoom inspect", "detail lens", "জুম ইনস্পেক্ট", "খুঁটিয়ে দেখা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("ভিডিও ফ্রেম ক্রপ কার্ড", "Editorial Crop Card", listOf("frame card", "canvas box", "ফ্রেম কার্ড", "গ্রাফিক বক্স"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_COSMOS_NEBULA"),
            KineticTheme("লাইভ পিন লোকেশন", "Location Pin Tag", listOf("geo pin", "city tag", "লোকেশন পিন", "স্থান ট্যাগ"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.BORDER_COUNTRY_MAP, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("কালপঞ্জি সাল ও তারিখ", "Year Milestone Badge", listOf("milestone", "year tag", "সাল তারিখ", "ঐতিহাসিক সাল"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("টাইমল্যাপস ঘড়ি পপ", "Clock Speed Pop", listOf("fast forward", "elapsed", "সময়ের গতি", "ঘড়ির কাঁটা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "BG_TIME_VORTEX"),
            KineticTheme("শক্তি মিটার বার", "Power Progress Bar", listOf("progress bar", "meter", "প্রোগ্রেস বার", "দক্ষতা মিটার"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("ওয়েবসাইট ইউআরএল বার", "Browser Link Bar", listOf("url bar", "web source", "ওয়েব সোর্স", "লিংক বার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_GLASS_NAVY_RAYS"),
            KineticTheme("ফলো ও বেল রিমাইন্ডার", "Follow Bell Callout", listOf("bell reminder", "creator cta", "বেল আইকন", "ফলো রিমাইন্ডার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_SOCIAL_NEON"),
            KineticTheme("কমেন্ট পিন স্টিকার", "Pinned Comment Card", listOf("pinned comment", "viewer note", "পিনড কমেন্ট", "দর্শক মত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_MEME_NEON_GRID"),
            KineticTheme("চমকপ্রদ পাঞ্চ ওয়ার্ড", "Shock Word Pop", listOf("power word", "emphasis", "জোরালো শব্দ", "হাইলাইট শব্দ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_ROAST_FIRE_DARK"),
            KineticTheme("মজার ক্যাপশন বাবল", "Comic Caption Bubble", listOf("speech bubble", "dialogue box", "কথার বাবল", "কমিক টেক্সট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT, "BG_FUNNY_COMIC_POP"),
            KineticTheme("তথ্যসূত্র সাইটেশন", "Source Citation Pill", listOf("citation", "reference link", "তথ্যসূত্র", "রেফারেন্স"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("অধ্যায় ১ ইন্ট্রো কার্ড", "Chapter Intro Card", listOf("chapter intro", "part 1", "অধ্যায় ১", "শুরুর কার্ড"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("অধ্যায় ২ গভীর বিশ্লেষণ", "Chapter 2 Deep Dive", listOf("deep dive", "part 2", "গভীর বিশ্লেষণ", "দ্বিতীয় অধ্যায়"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("উপসংহার ও ফলাফল", "Final Verdict Summary", listOf("conclusion", "final takeaway", "উপসংহার", "মূল ফলাফল"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("কোটি টাকার বাজেট পপ", "Billion Dollar Pop", listOf("billion", "trillion", "হাজার কোটি", "বাজেট অংক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_BUSINESS_TOWER"),
            KineticTheme("শেয়ার ও সাবস্ক্রাইব অ্যারো", "Subscribe Pointer Arrow", listOf("point down", "click subscribe", "নিচে ক্লিক", "সাবস্ক্রাইব তীর"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_CTA, "BG_SOCIAL_NEON"),
            KineticTheme("অডিও ওয়েভ ফোকাস", "Voiceover Sound Bar", listOf("voice wave", "audio bar", "ভয়েস ওয়েভ", "সাউন্ড বার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.MUSIC_AUDIO, "BG_PRESS_DESK"),
            KineticTheme("রহস্যময় প্রশ্ন বক্স", "Mystery Question Box", listOf("mystery box", "secret question", "রহস্য বক্স", "অজানা প্রশ্ন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "BG_SPOOKY_HAUNTED"),
            KineticTheme("মাস্টারপিস অ্যাওয়ার্ড পিন", "Gold Award Tag", listOf("award tag", "top pick", "সেরা সম্মাননা", "স্বর্ণপদক"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPOTLIGHT_TROPHY, "BG_CELEBRATION_PARTY"),
            KineticTheme("দুই পক্ষের বক্তব্য কার্ড", "Two Sides Quote Split", listOf("both sides", "debate quote", "উভয় পক্ষ", "বিতর্ক কার্ড"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.SPLIT_BORDER_FACEOFF, "BG_NEWS_CLIPPING_DARK"),
            KineticTheme("গোপনীয় ফাইল সেন্সর", "Classified Redact Text", listOf("top secret", "blacked out", "অতি গোপন", "ব্লার টেক্সট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_ROAST_FIRE_DARK"),
            KineticTheme("বিস্ময়কর ফ্যাক্ট কলআউট", "Mind Fact Callout", listOf("did you know", "fun fact", "জানেন কি", "মজার তথ্য"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("স্পেশাল রিপোর্ট স্ট্যাম্প", "Special Report Seal", listOf("special report", "exclusive", "বিশেষ প্রতিবেদন", "এক্সক্লুসিভ"), StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "BG_BREAKING_RED"),
            KineticTheme("মজার পাঞ্চ টেক্সট", "Comedy Punch Text", listOf("punch text", "funny caption", "মজার ক্যাপশন", "পাঞ্চ টেক্সট"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            KineticTheme("হুঁশিয়ারি সাইন বোর্ড", "Warning Sign Board", listOf("caution sign", "red alert", "সতর্কবার্তা", "লাল সংকেত"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_SIREN, "BG_BREAKING_RED"),
            KineticTheme("সরাসরি উক্তি হাইলাইট", "Direct Quote Highlight", listOf("exact words", "said by", "সরাসরি উক্তি", "মন্তব্য হাইলাইট"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "BG_DOC_ARCHIVE_SEPIA"),
            KineticTheme("সময়সীমা কাউন্টডাউন", "Timer Slam 3-2-1", listOf("timer slam", "clock tick", "সময়ের কাউন্টার", "দ্রুত গণনা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_TIME_VORTEX"),
            KineticTheme("ভুল ধরার লাল বৃত্ত", "Error Circle Doodle", listOf("red circle", "mistake", "লাল দাগ", "ভুল চিহ্ন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_ROAST_FIRE_DARK"),
            KineticTheme("লাইভ কিউআর লিংক", "QR Quick Link Box", listOf("qr link", "scan code", "কিউআর লিংক", "স্ক্যান বক্স"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("ফাইল শেয়ার পপআপ", "Quick File Share", listOf("quick share", "send data", "ফাইল পাঠানো", "ডেটা শেয়ার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_MEME_NEON_GRID"),
            KineticTheme("রোস্ট সাইরেন ব্যানার", "Roast Siren Banner", listOf("roast banner", "callout tag", "রোস্ট ব্যানার", "তীব্র খোঁচা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "BG_ROAST_FIRE_DARK"),
            KineticTheme("ইনফোগ্রাফিক গ্রাফ পিন", "Trend Line Callout", listOf("trend line", "analytics", "ট্রেন্ড গ্রাফ", "বিশ্লেষণ রেখা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CHART_UP, "BG_INFO_CLEAN_SLATE"),
            KineticTheme("মিথ্যা দাবি অ্যালার্ম", "Fake News Stamp", listOf("fake news", "fact alert", "ভুয়া সংবাদ", "মিথ্যা তথ্য"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.CAP_LIE_DETECTOR, "BG_ROAST_FIRE_DARK"),
            KineticTheme("সফলতা ও প্রবৃদ্ধি", "Success Growth Card", listOf("growth stat", "milestone", "সাফল্যের হার", "উন্নতি কার্ড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_BUSINESS_TOWER"),
            KineticTheme("ভোর থেকে রাত টাইমলাইন", "Day Cycle Graphic", listOf("day cycle", "24 hours", "সারা দিন", "২৪ ঘণ্টা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "BG_SUNRISE_HORIZON_VILLAGE"),
            KineticTheme("ব্যঙ্গাত্মক প্রশ্ন কার্ড", "Sarcastic Query Tag", listOf("really?", "seriously?", "তাই নাকি", "সত্যি নাকি"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "BG_FUNNY_COMIC_POP"),
            KineticTheme("হাই-ইমপ্যাক্ট ওয়ার্ড বক্স", "Impact Kinetic Box", listOf("impact box", "bold subtitle", "বোল্ড বক্স", "ইমপ্যাক্ট টেক্সট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_COSMOS_NEBULA"),
            KineticTheme("আর্কাইভ ডকুমেন্ট স্লিপ", "Archive Slip Callout", listOf("archive slip", "old record", "পুরনো নথি", "আর্কাইভ কার্ড"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "BG_DOC_ARCHIVE_SEPIA")
        ) // 58 themes

        val styles = listOf(
            "Slam" to "স্ল্যাম",
            "Glow" to "গ্লো",
            "Bold" to "বোল্ড",
            "Card" to "কার্ড",
            "Tag" to "ট্যাগ",
            "FX" to "এফএক্স",
            "Pro" to "প্রো"
        ) // 58 * 7 = 406 items

        val palettes = listOf(
            0xFF06B6D4L to 0xFFFACC15L,
            0xFFE11D48L to 0xFFFFFFFFL,
            0xFFF59E0BL to 0xFF0EA5E9L,
            0xFF10B981L to 0xFFFDE047L,
            0xFF8B5CF6L to 0xFF38BDF8L,
            0xFFEC4899L to 0xFFFACC15L,
            0xFF2563EBL to 0xFF10B981L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * styles.size + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "ktext17_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "K$num",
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
