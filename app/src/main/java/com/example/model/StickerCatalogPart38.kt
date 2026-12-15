package com.example.model

/**
 * 1,306 Reference-Style Studio Motion, Storytelling, Chapter & Infographic Elements:
 * - Kinetic Chapter Markers, Intro/Outro & Section Transitions (অধ্যায়, পার্ট ও কাইনেটিক টাইটেল)
 * - Documentary Timeline, Archive Quote & Evidence Callouts (ডকুমেন্টারি টাইমলাইন, উক্তি ও আলামত)
 * - Roasting, Satire, Meme Clapback & Fact-Check Reactions (রোস্টিং, স্যাটায়ার ও ফ্যাক্টচেক)
 * - 2D Studio HUD Rings, Progress Gauges & A/B Comparison Cards (২ডি মোশন হাড, রিং ও তুলনা কার্ড)
 */
object StickerCatalogPart38 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val category: StickerCategory,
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

    private fun expandSeeds(
        prefix: String,
        seeds: List<SeedSpec>,
        variants: List<VariantSpec>
    ): List<StickerCatalogEntry> {
        val out = ArrayList<StickerCatalogEntry>(seeds.size * variants.size)
        for (i in seeds.indices) {
            val s = seeds[i]
            for (j in variants.indices) {
                val v = variants[j]
                out.add(
                    sEntry(
                        id = "${prefix}_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = s.category,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw
                    )
                )
            }
        }
        return out
    }

    private val curated: List<StickerCatalogEntry> = listOf(
        sEntry("p38_hero_chap_1", "Chapter 01: Background", "অধ্যায় ১: ঘটনার পটভূমি", StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "01", 0xFF06B6D4L, 0xFFFACC15L, StickerMotion.POP_SPRING, "BG_GLASS_NAVY_RAYS", listOf("অধ্যায় ১", "পটভূমি", "পর্ব ১")),
        sEntry("p38_hero_chap_twist", "Plot Twist Transition", "নাটকীয় মোড় ও টুইস্ট", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "⚡", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM, "BG_CINEMA_NOIR_SPOTLIGHT", listOf("প্লট টুইস্ট", "হঠাৎ মোড়", "বিস্ময়কর মোড়")),
        sEntry("p38_hero_doc_archive", "Declassified Archive Note", "আর্কাইভ থেকে সংগৃহীত দলিল", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "📰", 0xFFCA8A04L, 0xFF101A19L, StickerMotion.FLOAT, "BG_DOC_ARCHIVE_ROYAL", listOf("আর্কাইভ নথি", "পুরোনো প্রতিবেদন")),
        sEntry("p38_hero_doc_chrono", "Chronological Timeline", "ঘটনার ধারাবাহিক সময়রেখা", StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "⏳", 0xFF38BDF8L, 0xFFF59E0BL, StickerMotion.GLIDE_RISE, "BG_TIME_VORTEX", listOf("সময়রেখা", "ধারাবাহিকতা", "ঘটনাপ্রবাহ")),
        sEntry("p38_hero_roast_clap", "Savage Reality Check", "বাস্তবতার কড়া রোস্ট জবাব", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🔥", 0xFFF43F5EL, 0xFFFACC15L, StickerMotion.SHAKE, "BG_STORY_ROAST_STAGE", listOf("রিয়্যালিটি চেক", "কড়া জবাব", "সত্য রোস্ট")),
        sEntry("p38_hero_roast_receipt", "Video Clip Receipt", "পুরোনো কথার ভিডিও প্রমাণ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CAP_LIE_DETECTOR, "📼", 0xFF9333EAL, 0xFF22D3EEL, StickerMotion.WIGGLE_JELLY, "BG_STORY_ROAST_STAGE", listOf("ভিডিও রিসিপ্ট", "উল্টো কথা", "ভণ্ডামি প্রমাণ")),
        sEntry("p38_hero_m2d_ab", "Before vs After Split", "আগে বনাম পরে তুলনা কার্ড", StickerCategory.TECH_MONEY, AnimatedStickerKind.PROS_COMPARISON_ROW, "⇄", 0xFF10B981L, 0xFFFACC15L, StickerMotion.PULSE, "BG_MOTION_PRISM_2D", listOf("আগে ও পরে", "পার্থক্য কার্ড", "তুলনামূলক চিত্র")),
        sEntry("p38_hero_m2d_pct", "Animated Donut & Meter", "অ্যানিমেটেড শতাংশ মিটার", StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "%", 0xFF0EA5E9L, 0xFFFEF08AL, StickerMotion.POP_SPRING, "BG_DATA_MATRIX_DARK", listOf("শতাংশ গ্রাফ", "ডেটা মিটার", "অগ্রগতি")),
        sEntry("p38_hero_doc_witness", "Eyewitness Statement Card", "প্রত্যক্ষদর্শীর বক্তব্য কার্ড", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "💬", 0xFFF59E0BL, 0xFF0F172AL, StickerMotion.FLOAT, "BG_STORY_CROWD_INQUIRY", listOf("প্রত্যক্ষদর্শীর বিবরণ", "বক্তব্য উদ্ধৃতি")),
        sEntry("p38_hero_m2d_outro", "Watch Next & Bell Outro", "ভিডিও শেষে সাবস্ক্রাইব আউট্রো", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "🔔", 0xFFE11D48L, 0xFFFFFFFFL, StickerMotion.BOUNCE, "BG_PODCAST_STUDIO_NEON", listOf("পরবর্তী পর্ব", "আউট্রো কার্ড", "চ্যানেল বেল"))
    )

    private val chapterSeeds = listOf(
        SeedSpec("chap_intro_hook", "3-Second Hook Opener", "প্রথম ৩ সেকেন্ডের আকর্ষণ হুক", StickerCategory.TIME_EVENT, AnimatedStickerKind.MEGA_TEXT_SLAM, "⚡", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("হুক টাইটেল", "শুরুতেই চমক", "ইন্ট্রো কার্ড")),
        SeedSpec("chap_part_one", "Part 01 Section Title", "প্রথম পর্ব অধ্যায় শিরোনাম", StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "01", "BG_GLASS_NAVY_RAYS", listOf("প্রথম পর্ব", "অধ্যায় এক", "পার্ট ১")),
        SeedSpec("chap_part_two", "Part 02 Deep Dive", "দ্বিতীয় পর্ব গভীর বিশ্লেষণ", StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "02", "BG_GLASS_NAVY_RAYS", listOf("দ্বিতীয় পর্ব", "অধ্যায় দুই", "পার্ট ২")),
        SeedSpec("chap_part_three", "Part 03 Climax Point", "তৃতীয় পর্ব মূল ক্লাইম্যাক্স", StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "03", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("তৃতীয় পর্ব", "ক্লাইম্যাক্স", "পার্ট ৩")),
        SeedSpec("chap_part_four", "Part 04 Conclusion", "চতুর্থ পর্ব চূড়ান্ত উপসংহার", StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "04", "BG_DOC_ARCHIVE_ROYAL", listOf("উপসংহার", "শেষ কথা", "পার্ট ৪")),
        SeedSpec("chap_flashback", "Flashback Rewind Cut", "ফ্ল্যাশব্যাক অতীতের দৃশ্য", StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "⏪", "BG_TIME_VORTEX", listOf("ফ্ল্যাশব্যাক", "রিওয়াইন্ড", "অতীত ফিরে দেখা")),
        SeedSpec("chap_fast_forward", "Fast-Forward Future Cut", "ভবিষ্যৎ প্রেক্ষাপট ফরোয়ার্ড", StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "⏩", "BG_TIME_VORTEX", listOf("ভবিষ্যৎ দৃশ্য", "ফাস্ট ফরোয়ার্ড")),
        SeedSpec("chap_breaking_cut", "Mid-Story Flash Bulletin", "গল্পের মাঝে জরুরি বুলেটিন", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.BREAKING_TICKER_CUBE, "🟥", "BG_BREAKING_RED", listOf("বুলেটিন কাট", "বিশেষ সংযোজন")),
        SeedSpec("chap_summary_recap", "Quick 3-Point Recap", "সংক্ষিপ্ত সারসংক্ষেপ কার্ড", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "📝", "BG_PRESS_DESK", listOf("সারসংক্ষেপ", "মূল পয়েন্ট", "রি-ক্যাপ")),
        SeedSpec("chap_next_episode", "To Be Continued Teaser", "চলবে... পরবর্তী পর্বের টিজার", StickerCategory.TIME_EVENT, AnimatedStickerKind.CINEMA_CLAPPER_SLATE, "🎬", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("চলবে", "পরবর্তী পর্ব", "টিজার")),
        SeedSpec("chap_myth_title", "Common Myth Opener", "প্রচলিত ভুল ধারণা শিরোনাম", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "❓", "BG_DUOTONE_STUDIO_2D", listOf("ভুল ধারণা", "মিথ ব্রেকার")),
        SeedSpec("chap_secret_reveal", "Hidden Reason Title", "আসল কারণ উন্মোচন কার্ড", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "🗝", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("আসল কারণ", "গোপন রহস্য", "উন্মোচন")),
        SeedSpec("chap_question_hook", "Big Audience Question", "দর্শকের জন্য বড় প্রশ্ন কার্ড", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.THOUGHT_QUESTION_MAN, "❔", "BG_PODCAST_STUDIO_NEON", listOf("দর্শক প্রশ্ন", "আপনার মতামত")),
        SeedSpec("chap_case_study", "Case Study Spotlight", "কেস স্টাডি ও বাস্তব উদাহরণ", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.INFO_STAMP_TABLE, "📂", "BG_DOC_ARCHIVE_ROYAL", listOf("কেস স্টাডি", "বাস্তব উদাহরণ")),
        SeedSpec("chap_verdict_end", "Final Editorial Verdict", "চূড়ান্ত পর্যবেক্ষণ ও মতামত", StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "✔", "BG_JUSTICE_SCALE", listOf("চূড়ান্ত মত", "পর্যবেক্ষণ")),
        SeedSpec("chap_credits_end", "Script & Source Credit", "তথ্যসূত্র ও গবেষণা ক্রেডিট", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.QUOTE_CALLOUT_BOX, "📚", "BG_DOC_ARCHIVE_ROYAL", listOf("তথ্যসূত্র", "ক্রেডিট কার্ড")),
        SeedSpec("chap_subscribe_end", "Bell & Share Endscreen", "লাইক ও শেয়ার সমাপনী কার্ড", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "🔔", "BG_SOCIAL_NEON", listOf("শেয়ার করুন", "সমাপনী কার্ড")),
        SeedSpec("chap_warning_note", "Viewer Discretion Slate", "সতর্কতামূলক ডিসক্লেইমার স্লেট", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STARBURST_CALLOUT, "⚠", "BG_NEWS_CLIPPING_DARK", listOf("ডিসক্লেইমার", "সতর্কীকরণ"))
    )

    private val docSeeds = listOf(
        SeedSpec("doc_geo_pin", "District Spot Locator", "জেলা ও ঘটনাস্থল পিন মার্কার", StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "📍", "BG_STORY_SCHEMATIC_MAP", listOf("ঘটনাস্থল পিন", "জেলা ম্যাপ", "অবস্থান")),
        SeedSpec("doc_archive_ink", "Declassified Ink Stamp", "সংরক্ষিত নথি ও সিলমোহর", StickerCategory.GOV_CARD, AnimatedStickerKind.LETTER_NEWSPAPER_SEAL, "🔏", "BG_STORY_DOCUMENT_LETTER", listOf("আর্কাইভ সিল", "পুরোনো নথি")),
        SeedSpec("doc_magnifying_clue", "Forensic Clue Zoom", "ফরেনসিক ক্লু ও জুম ইন", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.EVIDENCE_POINTER_SCENE, "🔎", "BG_STORY_EVIDENCE_MACRO", listOf("ফরেনসিক ক্লু", "তদন্ত প্রমাণ")),
        SeedSpec("doc_paper_cut", "Aged Paper Headline Clip", "পুরোনো পত্রিকার শিরোনাম", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_CLIPPING_3D, "🗞", "BG_NEWS_CLIPPING_DARK", listOf("পত্রিকার কাটিং", "পুরোনো খবর")),
        SeedSpec("doc_era_curve", "Decade History Curve", "দশকের পর দশক ইতিহাস রেখা", StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "🕰", "BG_DOC_ARCHIVE_ROYAL", listOf("দশকের ইতিহাস", "ইতিহাস পরিক্রমা")),
        SeedSpec("doc_witness_shadow", "Anonymous Insider Silhouette", "নাম প্রকাশে অনিচ্ছুক সূত্র", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.TALKING_CITIZEN_FIG, "🕵", "BG_STORY_NIGHT_SEARCHLIGHT", listOf("গোপন সূত্র", "প্রত্যক্ষদর্শী সূত্র")),
        SeedSpec("doc_red_string", "Investigation Link Board", "তদন্ত বোর্ড ও যোগসূত্র", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "🕸", "BG_STORY_EVIDENCE_MACRO", listOf("যোগসূত্র", "তদন্ত বোর্ড", "চক্র")),
        SeedSpec("doc_unsolved_stamp", "Unanswered Mystery Seal", "অমীমাংসিত রহস্যের সিল", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "❌", "BG_STORY_NIGHT_SEARCHLIGHT", listOf("অমীমাংসিত", "রহস্যময় প্রশ্ন")),
        SeedSpec("doc_voice_wave", "Leaked Audio Waveform", "অডিও রেকর্ডিং ওয়েভফর্ম", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "🎙", "BG_PODCAST_STUDIO_NEON", listOf("অডিও ক্লিপ", "ভয়েস রেকর্ড", "কল রেকর্ড")),
        SeedSpec("doc_night_vigil", "Candlelight Vigil Tribute", "মোমবাতি প্রজ্বালন ও স্মরণ", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "🕯", "BG_MEMORIAL_GOLD", listOf("মোমবাতি প্রজ্বালন", "শোক শ্রদ্ধা")),
        SeedSpec("doc_flight_track", "Cross-Border Flight Arc", "আন্তর্জাতিক ফ্লাইট রুট ট্র্যাক", StickerCategory.AIR_SKY, AnimatedStickerKind.MIGRATION_TRAVEL_ARC, "✈", "BG_STORY_AIRPORT_TRANSIT", listOf("ফ্লাইট ট্র্যাক", "বিমান রুট")),
        SeedSpec("doc_sat_imagery", "Satellite Earth View Tag", "স্যাটেলাইট মানচিত্র বিশ্লেষণ", StickerCategory.AIR_SKY, AnimatedStickerKind.HOLO_GLOBE_WIRE, "🛰", "BG_SPACE_ORBIT", listOf("স্যাটেলাইট ছবি", "জিও-লোকেশন")),
        SeedSpec("doc_dawn_shift", "Morning to Dusk Clock", "সকাল থেকে রাত সময় পরিবর্তন", StickerCategory.TIME_EVENT, AnimatedStickerKind.DAWN_TO_NOON_ARC, "🌅", "BG_STORY_VILLAGE_MORNING", listOf("সকাল থেকে সন্ধ্যা", "সময়কাল")),
        SeedSpec("doc_scale_truth", "Evidence Weight Scale", "প্রমাণ ও ন্যায়ের পাল্লা", StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "⚖", "BG_JUSTICE_SCALE", listOf("ন্যায়ের পাল্লা", "তদন্ত সত্য")),
        SeedSpec("doc_quote_bar", "Highlighted Document Line", "দলিলের হাইলাইট করা অংশ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.DOODLE_SCRIBBLE, "🖍", "BG_DOC_ARCHIVE_ROYAL", listOf("হাইলাইট লাইন", "গুরুত্বপূর্ণ অনুচ্ছেদ")),
        SeedSpec("doc_callout_arrow", "Red Circle Focus Pointer", "লাল বৃত্ত ও তীর নির্দেশনা", StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "⭕", "BG_STORY_EVIDENCE_MACRO", listOf("লাল দাগ", "ফোকাস তীর")),
        SeedSpec("doc_hourglass_wait", "Years of Justice Delay", "দীর্ঘদিনের অপেক্ষা বালিঘড়ি", StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "⏳", "BG_TIME_VORTEX", listOf("দীর্ঘ অপেক্ষা", "বছরের পর বছর")),
        SeedSpec("doc_dossier_file", "Classified Dossier Stamp", "গোপনীয় নথি ও ফোল্ডার", StickerCategory.GOV_CARD, AnimatedStickerKind.INFO_STAMP_TABLE, "🗂", "BG_CINEMA_NOIR_SPOTLIGHT", listOf("ডসিয়ার ফাইল", "তদন্ত রিপোর্ট কার্ড"))
    )

    private val roastSeeds = listOf(
        SeedSpec("roast_cap_alert", "100% Cap Lie Meter", "শতভাগ চাপাবাজি মিটার", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CAP_LIE_DETECTOR, "🧢", "BG_STORY_ROAST_STAGE", listOf("চাপাবাজি মিটার", "ডাহা মিথ্যা", "ক্যাপ")),
        SeedSpec("roast_clown_mask", "Hypocrisy Mask Peel", "ভণ্ডামির মুখোশ খুলে ফেলা", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CLOWN_EXPOSE_BADGE, "🎭", "BG_STORY_ROAST_STAGE", listOf("মুখোশ খোলা", "দ্বিচারিতা রোস্ট")),
        SeedSpec("roast_slow_clap", "Sarcastic Bravo Clap", "ব্যঙ্গাত্মক হাততালি সাবাস", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SARCASM_EYEROLL, "👏", "BG_STORY_ROAST_STAGE", listOf("ব্যঙ্গ তালি", "বাহবা রোস্ট")),
        SeedSpec("roast_brain_zero", "Zero Logic Alert Bell", "যুক্তিহীন কথার অ্যালার্ম", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.MEME_SHOCK_EYES, "🤯", "BG_FUNNY_COMIC_POP", listOf("লজিক ফেইল", "ভ্যাবাচ্যাকা")),
        SeedSpec("roast_laugh_riot", "Meme Laugh Explosion", "অট্টহাসি মিম বিস্ফোরণ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "😂", "BG_FUNNY_COMIC_POP", listOf("মিম হাসি", "কমেডি পাঞ্চ")),
        SeedSpec("roast_fire_burn", "Roasted Beyond Repair", "কড়া রোস্ট আগুনে পুড়ে ছাই", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_FIRE_MIC, "🔥", "BG_ROAST_FIRE_DARK", listOf("রোস্ট বার্ন", "ঝাঁঝালো জবাব")),
        SeedSpec("roast_mic_drop_stage", "Standup Mic-Drop Slam", "মঞ্চ কাঁপানো মাইক ড্রপ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🎤", "BG_STORY_ROAST_STAGE", listOf("স্ট্যান্ডআপ রোস্ট", "মাইক ড্রপ পাঞ্চ")),
        SeedSpec("roast_drama_tear", "Fake Tears Drama Card", "মায়াকান্না ও নাটকীয়তা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.BROKEN_HEART_DRAMA, "🎭", "BG_MEME_NEON_GRID", listOf("মায়াকান্না", "অভিনয় রোস্ট")),
        SeedSpec("roast_200iq_sarcasm", "200 IQ Sarcastic Genius", "২০০ আইকিউ ব্যঙ্গ প্রশংসা", StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "🧠", "BG_FUNNY_COMIC_POP", listOf("অতি বুদ্ধিমান", "ব্যঙ্গ প্রশংসা")),
        SeedSpec("roast_glitch_fail", "Brain Buffer Glitch", "মাথা হ্যাং ও বাফার গ্লিচ", StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "📺", "BG_GLITCH_VHS", listOf("বাফার গ্লিচ", "সিস্টেম হ্যাং")),
        SeedSpec("roast_comic_boom", "Satire Punch Bubble", "কমিক বুম পাঞ্চ বাবল", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT, "💥", "BG_COMIC_BURST", listOf("কমিক পাঞ্চ", "ধুমধাড়াক্কা")),
        SeedSpec("roast_spotlight_fail", "Hall of Shame Spotlight", "স্পটলাইটে ধরা পড়া অজুহাত", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "🔦", "BG_STORY_ROAST_STAGE", listOf("স্পটলাইট রোস্ট", "ধরা খাওয়া")),
        SeedSpec("roast_megaphone_troll", "Loudmouth Troll Horn", "চিল্লাফাল্লা মেগাফোন রোস্ট", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "📣", "BG_ROAST_FIRE_DARK", listOf("চিল্লাপাল্লা", "বড় গলা রোস্ট")),
        SeedSpec("roast_check_bust", "Busted Fact-Check X", "মিথ্যা তথ্য হাতেনাতে ধরা", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "🚫", "BG_ROAST_FIRE_DARK", listOf("হাতেনাতে ধরা", "ভুয়া তথ্য বাতিল")),
        SeedSpec("roast_censor_beep", "Censored Comedy Bleep", "সেন্সরড বিপ ফানি বার", StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "🤬", "BG_MEME_NEON_GRID", listOf("বিপ সেন্সর", "ফানি সেন্সর")),
        SeedSpec("roast_viral_clout", "Clout Chaser Magnet", "ভিউ ব্যবসার চুম্বক রোস্ট", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "🧲", "BG_PODCAST_STUDIO_NEON", listOf("ভিউ ব্যবসা", "ভাইরাল লোভ")),
        SeedSpec("roast_crown_cringe", "King of Cringe Crown", "ক্রিঞ্জ সম্রাট ব্যাজ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GOLD_CROWN_VIP, "👑", "BG_STORY_ROAST_STAGE", listOf("ক্রিঞ্জ কিং", "ব্যঙ্গ মুকুট")),
        SeedSpec("roast_weird_sound_fx", "Comedy Boing Reaction", "কমেডি সাউন্ড ইফেক্ট কার্ড", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI, "🤪", "BG_FUNNY_COMIC_POP", listOf("কমেডি রিয়্যাকশন", "মজার ভঙ্গি"))
    )

    private val motion2dSeeds = listOf(
        SeedSpec("m2d_hud_ring", "Orbital Cyber Ring 2D", "অরবিটাল সাইবার রিং", StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "⭕", "BG_MOTION_PRISM_2D", listOf("সাইবার রিং", "গ্লো রিং")),
        SeedSpec("m2d_progress_kpi", "KPI Completion Meter", "কেপিআই অগ্রগতি বার", StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "📊", "BG_DATA_MATRIX_DARK", listOf("অগ্রগতি মিটার", "শতাংশ বার")),
        SeedSpec("m2d_big_stat", "Million Counter Pop", "মিলিয়ন কাউন্টার সংখ্যা পপ", StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "🔢", "BG_DATA_MATRIX_DARK", listOf("সংখ্যা কাউন্টার", "ডেটা কার্ড")),
        SeedSpec("m2d_ab_compare", "Side-by-Side Split Row", "পাশাপাশি তুলনামূলক সারি", StickerCategory.TECH_MONEY, AnimatedStickerKind.PROS_COMPARISON_ROW, "⚖", "BG_DUOTONE_STUDIO_2D", listOf("তুলনা সারি", "পার্থক্য দেখুন")),
        SeedSpec("m2d_qr_callout", "Scan QR Source Card", "তথ্যসূত্র কিউআর স্ক্যান কার্ড", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "📱", "BG_GLASS_NAVY_RAYS", listOf("কিউআর স্ক্যান", "লিংক কার্ড")),
        SeedSpec("m2d_browser_url", "Verified Website Citation", "ভেরিফায়েড ওয়েবসাইট বার", StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "🌐", "BG_TECH_CIRCUIT", listOf("ওয়েবসাইট লিংক", "সার্চ কার্ড")),
        SeedSpec("m2d_matrix_led", "LED Counter Grid 2D", "এলইডি কাউন্টার ম্যাট্রিক্স", StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "🟩", "BG_DATA_MATRIX_DARK", listOf("এলইডি গ্রিড", "সংখ্যা বোর্ড")),
        SeedSpec("m2d_server_flow", "Real-Time Data Pipeline", "রিয়েল-টাইম ডেটা প্রবাহ", StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "🖥", "BG_AI_MATRIX", listOf("ডেটা প্রবাহ", "সার্ভার লাইন")),
        SeedSpec("m2d_file_beam", "Instant Cloud Sync Beam", "ক্লাউড ফাইল ট্রান্সফার বিম", StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "☁", "BG_HOLO_CYBER_AURORA", listOf("ফাইল বিম", "সিংক কার্ড")),
        SeedSpec("m2d_crop_studio", "Aspect Ratio Resize Frame", "ভিডিও রেশিও ফ্রেম মার্ক", StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "📐", "BG_MOTION_PRISM_2D", listOf("রেশিও ফ্রেম", "ডিজাইন মার্ক")),
        SeedSpec("m2d_sparkle_magic", "Gold Sparkle Burst 2D", "সোনালি তারকা স্পার্কেল", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "✨", "BG_COSMOS_NEBULA", listOf("তারকা ঝিলিক", "ম্যাজিক আলো")),
        SeedSpec("m2d_coin_growth", "Revenue Stack Tower", "রাজস্ব ও আয় বৃদ্ধি টাওয়ার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "🪙", "BG_LUXURY_GOLD_OBSIDIAN", listOf("আয় বৃদ্ধি", "রাজস্ব স্তূপ")),
        SeedSpec("m2d_pin_bounce", "Bouncing Map Drop Pin", "বাউন্সিং ম্যাপ লোকেশন পিন", StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "📍", "BG_MAP_TACTICAL", listOf("লোকেশন পিন", "ম্যাপ মার্কার")),
        SeedSpec("m2d_thumbs_react", "Support Thumbs-Up Pop", "সমর্থন থাম্বস-আপ অ্যানিমেশন", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "👍", "BG_SOCIAL_NEON", listOf("সমর্থন চিহ্ন", "লাইক পপ")),
        SeedSpec("m2d_diamond_tier", "Diamond Grade Quality", "ডায়মন্ড গ্রেড প্রিমিয়াম ব্যাজ", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "💎", "BG_LUXURY_GOLD_OBSIDIAN", listOf("ডায়মন্ড ব্যাজ", "সেরা মান")),
        SeedSpec("m2d_vinyl_beat", "Lo-Fi Beat Vinyl Loop", "লো-ফাই মিউজিক ভিনাইল লুপ", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.AUDIO_VINYL_SPIN, "💿", "BG_PODCAST_STUDIO_NEON", listOf("মিউজিক লুপ", "পডকাস্ট বিট")),
        SeedSpec("m2d_rocket_arc", "Startup Growth Trajectory", "দ্রুত প্রবৃদ্ধি রকেট কক্ষপথ", StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "🚀", "BG_SPACE_ORBIT", listOf("প্রবৃদ্ধি গতি", "উৎক্ষেপণ পথ")),
        SeedSpec("m2d_solar_beam", "Space Solar Beam Node", "মহাকাশ সোলার সিগন্যাল বিম", StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "🛰", "BG_SPACE_ORBIT", listOf("সিগন্যাল বিম", "উপগ্রহ রশ্মি"))
    )

    private val variants = listOf(
        VariantSpec("k01", "Neon Cyan", "নিয়ন সায়ান", 0xFF06B6D4L, 0xFF0F172AL, StickerMotion.POP_SPRING),
        VariantSpec("k02", "Crimson Slam", "লাল স্ল্যাম", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.ZOOM_SLAM),
        VariantSpec("k03", "Gold Chronicle", "সোনালি ক্রনিকল", 0xFFF59E0BL, 0xFF101A19L, StickerMotion.FLOAT),
        VariantSpec("k04", "Violet Holo", "ভায়োলেট হলো", 0xFF7C3AEDL, 0xFF22D3EEL, StickerMotion.SPIN_ORBIT),
        VariantSpec("k05", "Emerald Data", "সবুজ ডেটা", 0xFF10B981L, 0xFFFFFFFFL, StickerMotion.GLIDE_RISE),
        VariantSpec("k06", "Hot Rose", "হট রোজ", 0xFFF43F5EL, 0xFFFEF08AL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("k07", "Amber Parchment", "অ্যাম্বার দলিল", 0xFFD97706L, 0xFFFEF9C3L, StickerMotion.FLOAT),
        VariantSpec("k08", "Cobalt Frame", "কোবাল্ট ফ্রেম", 0xFF3B82F6L, 0xFFE2E8F0L, StickerMotion.PULSE),
        VariantSpec("k09", "Obsidian Gold", "অবসিডিয়ান গোল্ড", 0xFFCA8A04L, 0xFF0F172AL, StickerMotion.BOUNCE),
        VariantSpec("k10", "Electric Indigo", "ইলেকট্রিক ইনডিগো", 0xFF6366F1L, 0xFFFDE047L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("k11", "Teal Studio", "টিল স্টুডিও", 0xFF14B8A6L, 0xFFFFFFFFL, StickerMotion.PULSE),
        VariantSpec("k12", "Saffron Punch", "জাফরান পাঞ্চ", 0xFFEA580CL, 0xFFFEF08AL, StickerMotion.SHAKE),
        VariantSpec("k13", "Sky Azure", "আকাশ অ্যাজুর", 0xFF0EA5E9L, 0xFF0F172AL, StickerMotion.FLY_ACROSS),
        VariantSpec("k14", "Mint Crisp", "মিন্ট ক্রিস্প", 0xFF059669L, 0xFFDCFCE7L, StickerMotion.BOUNCE),
        VariantSpec("k15", "Scarlet Flash", "স্কারলেট ফ্ল্যাশ", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.SHAKE),
        VariantSpec("k16", "Slate Noir", "স্লেট নোয়ার", 0xFF475569L, 0xFF38BDF8L, StickerMotion.SWING_PENDULUM),
        VariantSpec("k17", "Forest Heritage", "সবুজ ঐতিহ্য", 0xFF16A34AL, 0xFFFACC15L, StickerMotion.FLOAT),
        VariantSpec("k18", "Deep Royal", "গভীর রয়াল", 0xFF1E3A8AL, 0xFFE8A548L, StickerMotion.POP_SPRING)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        curated +
            expandSeeds("p38_chap", chapterSeeds, variants) +
            expandSeeds("p38_doc", docSeeds, variants) +
            expandSeeds("p38_rost", roastSeeds, variants) +
            expandSeeds("p38_m2d", motion2dSeeds, variants)
    }
}
