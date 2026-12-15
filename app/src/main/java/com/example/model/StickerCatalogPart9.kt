package com.example.model

/**
 * Part 9 (260 Entries): Arrow, Doodle, Censored, Reaction, Symbol, Countdown, Celebration,
 * Heart, Fire, Glitch, Light, Audio & Weird Sound SFX.
 */
object StickerCatalogPart9 {
    val entries: List<StickerCatalogEntry> by lazy {
        val raw = listOf(
            sEntry("vfx_arrow_red", "Red Pointer Arrow", "লাল নির্দেশক অ্যারো", StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "ARROW", 0xFFEF4444, 0xFFFACC15, sceneBgTheme = "BG_BREAKING_RED", keywords = listOf("arrow", "pointer", "তীর", "অ্যারো", "নির্দেশ")),
            sEntry("vfx_doodle_circle", "Doodle Highlight", "ডুডল হাইলাইট", StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "DOODLE", 0xFFFACC15, 0xFF06B6D4, sceneBgTheme = "BG_COMIC_BURST", keywords = listOf("doodle", "scribble", "ডুডল", "দাগ", "হাইলাইট")),
            sEntry("vfx_censored", "Censored Redact", "সেন্সরড / গোপন", StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "18+", 0xFF0F172A, 0xFFEF4444, sceneBgTheme = "BG_GLITCH_VHS", keywords = listOf("censored", "blur", "সেন্সরড", "গোপন", "ব্লার")),
            sEntry("vfx_reaction_wow", "Shocked Reaction", "অবাক রিয়্যাকশন", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI, "WOW!", 0xFFFACC15, 0xFFE11D48, sceneBgTheme = "BG_COMIC_BURST", keywords = listOf("reaction", "wow", "shock", "রিয়্যাকশন", "অবাক", "ইমোজি")),
            sEntry("vfx_symbol_check", "Verified Symbol", "সিম্বল ও টিক চিহ্ন", StickerCategory.DOODLE_VFX, AnimatedStickerKind.SYMBOL_BADGE, "SYM", 0xFF10B981, 0xFFFFFFFF, sceneBgTheme = "BG_PRESS_DESK", keywords = listOf("symbol", "icon", "sign", "সিম্বল", "প্রতীক", "চিহ্ন")),
            sEntry("vfx_countdown", "Countdown 3-2-1", "কাউন্টডাউন ৩-২-১", StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "3-2-1", 0xFF06B6D4, 0xFFE11D48, sceneBgTheme = "BG_TIME_VORTEX", keywords = listOf("countdown", "timer", "কাউন্টডাউন", "টাইমার")),
            sEntry("vfx_celebration", "Party Celebration", "সেলিব্রেশন ও উৎসব", StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "PARTY", 0xFFEC4899, 0xFFFACC15, sceneBgTheme = "BG_CELEBRATION_PARTY", keywords = listOf("celebration", "party", "confetti", "সেলিব্রেশন", "উদযাপন", "উৎসব")),
            sEntry("vfx_heart_beat", "Glowing Heart", "হার্ট ও ভালোবাসা", StickerCategory.DOODLE_VFX, AnimatedStickerKind.HEART_DONATE, "HEART", 0xFFE11D48, 0xFFFACC15, sceneBgTheme = "BG_CELEBRATION_PARTY", keywords = listOf("heart", "love", "হার্ট", "ভালোবাসা", "হৃদয়")),
            sEntry("vfx_fire_flame", "Raging Fire Flame", "ফায়ার / দাউদাউ আগুন", StickerCategory.DOODLE_VFX, AnimatedStickerKind.FIRE_FLAME, "FIRE", 0xFFEF4444, 0xFFFACC15, sceneBgTheme = "BG_BREAKING_RED", keywords = listOf("fire", "flame", "ফায়ার", "আগুন", "অগ্নিকাণ্ড")),
            sEntry("vfx_glitch_rgb", "RGB Cyber Glitch", "গ্লিচ ইফেক্ট", StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "GLITCH", 0xFF06B6D4, 0xFFE11D48, sceneBgTheme = "BG_GLITCH_VHS", keywords = listOf("glitch", "vhs", "static", "গ্লিচ", "সিগন্যাল")),
            sEntry("vfx_light_idea", "Spotlight & Bulb", "লাইট ও আলোর ঝলক", StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "LIGHT", 0xFFF59E0B, 0xFFFACC15, sceneBgTheme = "BG_PRESS_DESK", keywords = listOf("light", "bulb", "spotlight", "লাইট", "আলো", "বাল্ব")),
            sEntry("vfx_audio_sfx", "Audio Soundwave", "অডিও ও সাউন্ড ওয়েভ", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MUSIC_AUDIO, "AUDIO", 0xFF06B6D4, 0xFFEC4899, sceneBgTheme = "BG_SOCIAL_NEON", keywords = listOf("audio", "sound", "অডিও", "শব্দ", "ভয়েস")),
            sEntry("vfx_weird_sfx", "Weird Sound Effect", "অদ্ভুত শব্দ ও ইফেক্ট", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX, "WEIRD!", 0xFF7C3AED, 0xFFFACC15, sceneBgTheme = "BG_SPOOKY_HAUNTED", keywords = listOf("weird sound", "weird", "অদ্ভুত শব্দ", "অদ্ভুত", "সাউন্ড")),
            sEntry("vfx_nursing", "Nursing Care Badge", "নার্সিং ও প্রাথমিক সেবা", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.NURSING_CAP, "NURSE", 0xFF10B981, 0xFFE11D48, sceneBgTheme = "BG_MEDICAL_CLEAN", keywords = listOf("nursing", "nurse", "নার্সিং", "নার্স", "স্বাস্থ্যসেবা")),
            sEntry("vfx_energy", "Turbo Energy Cell", "এনার্জি ও পাওয়ার", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "ENERGY", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_POWER_GRID", keywords = listOf("energy", "power", "এনার্জি", "শক্তি", "ব্যাটারি"))
        )

        val groups = listOf(
            Triple("ডান দিকের অ্যারো", "Arrow Right", listOf("arrow", "অ্যারো", "তীর", "নির্দেশ")),
            Triple("বৃত্ত ও হাইলাইট অ্যারো", "Focus Arrow", listOf("arrow", "pointer", "অ্যারো", "ফোকাস")),
            Triple("হাতে আঁকা ডুডল", "Hand Doodle", listOf("doodle", "sketch", "ডুডল", "আঁকা")),
            Triple("আন্ডারলাইন ডুডল", "Underline Doodle", listOf("doodle", "underline", "ডুডল", "দাগ")),
            Triple("সেন্সরড ব্লার বার", "Censored Bar", listOf("censored", "blur", "সেন্সরড", "গোপন")),
            Triple("গোপন ফাইল সেন্সর", "Classified Redact", listOf("censored", "secret", "সেন্সরড", "ফাঁস")),
            Triple("অবাক ও শকড রিয়্যাকশন", "Shocked Reaction", listOf("reaction", "shock", "রিয়্যাকশন", "অবাক")),
            Triple("রাগ ও হাসি রিয়্যাকশন", "Emotion Reaction", listOf("reaction", "emoji", "রিয়্যাকশন", "ইমোজি")),
            Triple("চেক ও ক্রস সিম্বল", "Check Cross Symbol", listOf("symbol", "check", "সিম্বল", "চিহ্ন")),
            Triple("তারা ও টার্গেট সিম্বল", "Star Target Symbol", listOf("symbol", "star", "সিম্বল", "প্রতীক")),
            Triple("ব্রেকিং কাউন্টডাউন", "Breaking Countdown", listOf("countdown", "timer", "কাউন্টডাউন", "সময়")),
            Triple("লাইভ শুরু কাউন্টার", "Start Timer", listOf("countdown", "start", "কাউন্টডাউন", "কাউন্টডাউন শুরু")),
            Triple("কনফেত্তি সেলিব্রেশন", "Confetti Celebrate", listOf("celebration", "confetti", "সেলিব্রেশন", "উৎসব")),
            Triple("বিজয় ও বেলুন উদযাপন", "Victory Fireworks", listOf("celebration", "fireworks", "উদযাপন", "বিজয়")),
            Triple("বিটিং হার্ট ইফেক্ট", "Beating Heart", listOf("heart", "love", "হার্ট", "ভালোবাসা")),
            Triple("আগুন ও তাপ শিখা", "Blazing Fire", listOf("fire", "flame", "ফায়ার", "আগুন")),
            Triple("নীল ও সোনালি আগুন", "Neon Fire Burst", listOf("fire", "burn", "ফায়ার", "অগ্নি")),
            Triple("গ্লিচ ও ভিএইচএস এরর", "VHS Glitch Cut", listOf("glitch", "vhs", "গ্লিচ", "এরর")),
            Triple("ডিজিটাল সিগন্যাল গ্লিচ", "Cyber Glitch", listOf("glitch", "cyber", "গ্লিচ", "সিগন্যাল")),
            Triple("হলুদ লাইট ও আইডিয়া", "Idea Bulb Light", listOf("light", "bulb", "লাইট", "আইডিয়া")),
            Triple("স্টুডিও স্পটলাইট", "Spotlight Flare", listOf("light", "spotlight", "লাইট", "আলো")),
            Triple("অডিও ওয়েভ ও বিট", "Audio Pulse", listOf("audio", "wave", "অডিও", "সাউন্ড")),
            Triple("ভয়েস ইকো ও মাইক", "Voice Audio Mic", listOf("audio", "voice", "অডিও", "ভয়েস")),
            Triple("অদ্ভুত সাউন্ড বার্স্ট", "Weird SFX Pop", listOf("weird sound", "sfx", "অদ্ভুত শব্দ", "শব্দ")),
            Triple("প্রকৃতি ও সবুজ গাছ", "Natural Green Tree", listOf("natural", "tree", "গাছ", "প্রকৃতি")),
            Triple("অরণ্য পাতা ও ফুল", "Forest Leaf Natural", listOf("natural", "tree", "leaf", "গাছপালা", "প্রকৃতি")),
            Triple("নার্সিং ইনজেকশন সেবা", "Nursing Medical", listOf("nursing", "nurse", "নার্সিং", "চিকিৎসা")),
            Triple("গ্রিন এনার্জি বুস্ট", "Green Energy", listOf("energy", "power", "এনার্জি", "শক্তি")),
            Triple("সৌর ও বিদ্যুৎ এনার্জি", "Turbo Energy", listOf("energy", "volt", "এনার্জি", "বিদ্যুৎ")),
            Triple("ফোকাস রিং সিম্বল", "Focus Ring Mark", listOf("symbol", "ring", "সিম্বল", "ফোকাস")),
            Triple("হুঁশিয়ারি তীর চিহ্ন", "Warning Arrow", listOf("arrow", "warning", "অ্যারো", "সতর্ক")),
            Triple("হাইলাইটার স্ক্রিবল", "Neon Scribble", listOf("doodle", "neon", "ডুডল", "হাইলাইট")),
            Triple("হাহা ও লাভ রিয়্যাকশন", "Laugh Love React", listOf("reaction", "love", "রিয়্যাকশন", "ভালোবাসা")),
            Triple("ঘড়ি কাউন্টডাউন ১০-০", "Ten Sec Countdown", listOf("countdown", "কাউন্টডাউন", "অপেক্ষা")),
            Triple("পার্টি বেলুন ও আতশবাজি", "Party Poppers", listOf("celebration", "party", "সেলিব্রেশন", "পার্টি"))
        )
        val kinds = listOf(
            AnimatedStickerKind.ARROW_POINTER,
            AnimatedStickerKind.DOODLE_SCRIBBLE,
            AnimatedStickerKind.CENSORED_BAR,
            AnimatedStickerKind.REACTION_EMOJI,
            AnimatedStickerKind.SYMBOL_BADGE,
            AnimatedStickerKind.COUNTDOWN_TIMER,
            AnimatedStickerKind.CELEBRATION_CONFETTI,
            AnimatedStickerKind.HEART_DONATE,
            AnimatedStickerKind.FIRE_FLAME,
            AnimatedStickerKind.GLITCH_VFX,
            AnimatedStickerKind.LIGHT_FLARE,
            AnimatedStickerKind.MUSIC_AUDIO,
            AnimatedStickerKind.WEIRD_SOUND_SFX,
            AnimatedStickerKind.GREEN_TREE,
            AnimatedStickerKind.NURSING_CAP,
            AnimatedStickerKind.ENERGY_BATTERY
        )
        val palettes = listOf(
            0xFFEF4444L to 0xFFFACC15L,
            0xFF06B6D4L to 0xFFEC4899L,
            0xFF8B5CF6L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFFF59E0BL to 0xFFE11D48L
        )
        val styles = listOf("FX" to "ইফেক্ট", "Neon" to "নিয়ন", "Glow" to "গ্লো", "Pop" to "পপ", "Pro" to "প্রো", "Cut" to "কাট", "Live" to "লাইভ")

        val extra = buildList {
            groups.forEachIndexed { gIdx, (bn, en, kws) ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = gIdx * 7 + sIdx + 1
                    val kind = when {
                        gIdx in 0..1 || gIdx == 30 -> AnimatedStickerKind.ARROW_POINTER
                        gIdx in 2..3 || gIdx == 31 -> AnimatedStickerKind.DOODLE_SCRIBBLE
                        gIdx in 4..5 -> AnimatedStickerKind.CENSORED_BAR
                        gIdx in 6..7 || gIdx == 32 -> AnimatedStickerKind.REACTION_EMOJI
                        gIdx in 8..9 || gIdx == 29 -> AnimatedStickerKind.SYMBOL_BADGE
                        gIdx in 10..11 || gIdx == 33 -> AnimatedStickerKind.COUNTDOWN_TIMER
                        gIdx in 12..13 || gIdx == 34 -> AnimatedStickerKind.CELEBRATION_CONFETTI
                        gIdx == 14 -> AnimatedStickerKind.HEART_DONATE
                        gIdx in 15..16 -> AnimatedStickerKind.FIRE_FLAME
                        gIdx in 17..18 -> AnimatedStickerKind.GLITCH_VFX
                        gIdx in 19..20 -> AnimatedStickerKind.LIGHT_FLARE
                        gIdx in 21..22 -> AnimatedStickerKind.MUSIC_AUDIO
                        gIdx == 23 -> AnimatedStickerKind.WEIRD_SOUND_SFX
                        gIdx in 24..25 -> AnimatedStickerKind.GREEN_TREE
                        gIdx == 26 -> AnimatedStickerKind.NURSING_CAP
                        gIdx in 27..28 -> AnimatedStickerKind.ENERGY_BATTERY
                        else -> kinds[(gIdx + sIdx) % kinds.size]
                    }
                    val pal = palettes[(gIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "vfx_x_$num",
                            title = "$en $sEn",
                            bnTitle = "$bn $sBn",
                            category = StickerCategory.DOODLE_VFX,
                            baseKind = kind,
                            emblem = "VFX-$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = if (gIdx in 17..18) "BG_GLITCH_VHS" else if (gIdx in 12..13) "BG_CELEBRATION_PARTY" else "BG_COMIC_BURST",
                            keywords = kws
                        )
                    )
                }
            }
        }
        raw + extra // 15 + 245 = 260 entries
    }
}
