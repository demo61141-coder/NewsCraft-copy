package com.example.model

/**
 * Part 20 (421 Entries): 16 Core 2D Motion & Sticker Primitives, 5 2D Motion Backdrops,
 * and 400 (50 x 8) 2D Geometric Loops, Cyber HUD Rings, Kinetic Transitions & Studio Motion Elements.
 */
object StickerCatalogPart20 {
    private data class MotionTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val curated = listOf(
            sEntry("core2d_neon_ring", "2D Neon Ring Pulse", "২ডি নিয়ন রিং পালস", StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "RING", 0xFF06B6D4L, 0xFFEC4899L, StickerMotion.SPIN_ORBIT, "BG_MOTION_PRISM_2D", listOf("neon ring", "2d motion", "glowing ring", "cyber circle", "নিয়ন রিং", "২ডি মোশন", "ঘূর্ণায়মান বৃত্ত")),
            sEntry("core2d_progress_bar", "2D Progress Loader Bar", "২ডি প্রোগ্রেস লোডার বার", StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "LOAD", 0xFF10B981L, 0xFFFACC15L, StickerMotion.POP_SPRING, "BG_DATA_MATRIX_DARK", listOf("progress bar", "loading meter", "percent bar", "status bar", "প্রোগ্রেস বার", "লোডিং বার", "শতাংশ মিটার")),
            sEntry("core2d_bell_swing", "2D Ringing Alert Bell", "২ডি বেল নোটিফিকেশন", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BELL", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.SWING_PENDULUM, "BG_KINETIC_STRIPES_2D", listOf("ringing bell", "notification bell", "bell swing", "ঘণ্টা বাজানো", "নোটিফিকেশন বেল", "অ্যালার্ট বেল")),
            sEntry("core2d_thumbs_up", "2D Thumbs Up Pop", "২ডি লাইক থাম্বস আপ", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.THUMBS_UP_POP, "LIKE", 0xFF2563EBL, 0xFFFACC15L, StickerMotion.WIGGLE_JELLY, "BG_DUOTONE_STUDIO_2D", listOf("thumbs up", "like button", "approve hand", "লাইক বাটন", "থাম্বস আপ", "সমর্থন")),
            sEntry("core2d_pin_drop", "2D Map Pin Drop", "২ডি লোকেশন পিন ড্রপ", StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "PIN", 0xFFE11D48L, 0xFF38BDF8L, StickerMotion.BOUNCE, "BG_MAP_TACTICAL", listOf("pin drop", "gps marker", "location drop", "পিন ড্রপ", "জিপিএস পিন", "অবস্থান চিহ্ন")),
            sEntry("core2d_magnet_pull", "2D Viral Magnet Pull", "২ডি ভাইরাল ম্যাগনেট", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "PULL", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.PULSE, "BG_DUOTONE_STUDIO_2D", listOf("magnet", "viral pull", "attraction", "lead magnet", "ম্যাগনেট", "চুম্বক আকর্ষণ", "ভাইরাল টান")),
            sEntry("core2d_ticker_cube", "2D Broadcast Cube", "২ডি ব্রডকাস্ট থ্রিডি কিউব", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.BREAKING_TICKER_CUBE, "CUBE", 0xFF06B6D4L, 0xFFE11D48L, StickerMotion.SPIN_ORBIT, "BG_MOTION_PRISM_2D", listOf("news cube", "rotating prism", "3d cube", "নিউজ কিউব", "ঘূর্ণায়মান কিউব", "স্টুডিও বক্স")),
            sEntry("core2d_stopwatch", "2D Chrono Stopwatch", "২ডি স্টপওয়াচ টাইমার", StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "TIME", 0xFF38BDF8L, 0xFFFACC15L, StickerMotion.HEARTBEAT_DOUBLE, "BG_TIME_VORTEX", listOf("stopwatch", "chrono timer", "speed clock", "স্টপওয়াচ", "দ্রুত টাইমার", "সময়ের হিসাব")),
            sEntry("core2d_wave_eq", "2D Sound Equalizer", "২ডি সাউন্ড ইকুয়ালাইজার", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BEAT", 0xFFEC4899L, 0xFF06B6D4L, StickerMotion.WIGGLE_JELLY, "BG_WAVE_GRADIENT_2D", listOf("equalizer", "spectrum bars", "sound wave", "audio meter", "ইকুয়ালাইজার", "অডিও বিট", "সাউন্ড ওয়েভ")),
            sEntry("core2d_rocket_orbit", "2D Rocket Orbit Loop", "২ডি রকেট কক্ষপথ লুপ", StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "ORBIT", 0xFF2563EBL, 0xFFF97316L, StickerMotion.SPIN_ORBIT, "BG_PARTICLE_STARFIELD_2D", listOf("rocket orbit", "space loop", "launch trajectory", "রকেট অরবিট", "কক্ষপথ ভ্রমণ", "মহাকাশ লুপ")),
            sEntry("core2d_sparkle_star", "2D Sparkle Stars", "২ডি স্পার্কেল তারা ঝিলিক", StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "STAR", 0xFFFACC15L, 0xFFEC4899L, StickerMotion.POP_SPRING, "BG_PARTICLE_STARFIELD_2D", listOf("sparkle", "twinkle star", "magic dust", "glitter", "স্পার্কেল", "ঝিলিক", "তারকা আলো")),
            sEntry("core2d_check_draw", "2D Checkmark Success", "২ডি সফল টিক চিহ্ন", StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "DONE", 0xFF10B981L, 0xFFFFFFFFL, StickerMotion.ZOOM_SLAM, "BG_INFO_CLEAN_SLATE", listOf("checkmark", "done tick", "success check", "completed", "টিক চিহ্ন", "সফল যাচাই", "সম্পন্ন")),
            sEntry("core2d_megaphone", "2D Megaphone Blast", "২ডি মেগাফোন ঘোষণা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "HORN", 0xFFE11D48L, 0xFF38BDF8L, StickerMotion.SHAKE, "BG_KINETIC_STRIPES_2D", listOf("megaphone", "loudspeaker", "broadcast horn", "হ্যান্ডমাইক", "মেগাফোন", "প্রচার")),
            sEntry("core2d_coin_stack", "2D Coin Stack Growth", "২ডি মুদ্রা ও অর্থ বৃদ্ধি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.COIN_STACK_GROW, "GROW", 0xFFF59E0BL, 0xFF10B981L, StickerMotion.GLIDE_RISE, "BG_BUSINESS_TOWER", listOf("coin stack", "profit bars", "wealth grow", "টাকার স্তূপ", "মুদ্রা বৃদ্ধি", "আয় উন্নতি")),
            sEntry("core2d_spotlight_beam", "2D Stage Spotlights", "২ডি স্টেজ স্পটলাইট রশ্মি", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "SHOW", 0xFFFACC15L, 0xFF38BDF8L, StickerMotion.SWING_PENDULUM, "BG_DUOTONE_STUDIO_2D", listOf("stage lights", "spotlight beams", "concert glow", "স্টেজ লাইট", "স্পটলাইট রশ্মি", "মঞ্চ আলো")),
            sEntry("core2d_share_network", "2D Share Network Nodes", "২ডি নেটওয়ার্ক শেয়ার নোড", StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "NET", 0xFF06B6D4L, 0xFF8B5CF6L, StickerMotion.SPIN_ORBIT, "BG_MOTION_PRISM_2D", listOf("network nodes", "share graph", "viral web", "নেটওয়ার্ক নোড", "শেয়ার জাল", "সংযোগ গ্রাফ")),

            bgEntry("bg2d_motion_prism", "2D Motion Prism BG", "২ডি প্রিজম মোশন ব্যাকগ্রাউন্ড", AnimatedStickerKind.NEON_RING_PULSE, "BG_MOTION_PRISM_2D", 0xFF0E1844L, 0xFF38BDF8L, listOf("2d bg", "prism motion", "প্রিজম ব্যাকগ্রাউন্ড")),
            bgEntry("bg2d_wave_gradient", "2D Wave Gradient BG", "২ডি ওয়েভ গ্র্যাডিয়েন্ট", AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_WAVE_GRADIENT_2D", 0xFF3A1052L, 0xFFEC4899L, listOf("wave bg", "gradient waves", "তরঙ্গ ব্যাকগ্রাউন্ড")),
            bgEntry("bg2d_kinetic_stripes", "2D Kinetic Stripes BG", "২ডি কাইনেটিক স্ট্রাইপস", AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_KINETIC_STRIPES_2D", 0xFF2C0E1CL, 0xFFFACC15L, listOf("kinetic stripes", "studio lines", "স্ট্রাইপ ব্যাকগ্রাউন্ড")),
            bgEntry("bg2d_starfield", "2D Starfield Warp BG", "২ডি তারার মহাকাশ ওয়ার্প", AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D", 0xFF060E26L, 0xFF38BDF8L, listOf("starfield bg", "warp stars", "তারার ব্যাকগ্রাউন্ড")),
            bgEntry("bg2d_duotone_studio", "2D Duotone Studio BG", "২ডি ডুওটোন স্টুডিও বৃত্ত", AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_DUOTONE_STUDIO_2D", 0xFF0A2E3EL, 0xFFEC4899L, listOf("duotone bg", "studio glow", "ডুওটোন ব্যাকগ্রাউন্ড"))
        )

        val themes = listOf(
            MotionTheme("ঘূর্ণায়মান নিয়ন রিং", "Spinning Neon Halo", listOf("halo ring", "neon loop", "ঘূর্ণন রিং", "হ্যালো বৃত্ত"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_MOTION_PRISM_2D"),
            MotionTheme("সাইবার অরবিট বৃত্ত", "Cyber Orbit Ring", listOf("cyber loop", "hud orbit", "সাইবার রিং", "অরবিট লুপ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NEON_RING_PULSE, "BG_TECH_CIRCUIT"),
            MotionTheme("স্প্রিং পপ ইন্ট্রো", "Spring Pop Intro", listOf("spring pop", "intro loop", "স্প্রিং পপ", "ইন্ট্রো মোশন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_DUOTONE_STUDIO_2D"),
            MotionTheme("হাই-স্পিড স্ল্যাম রিং", "High-Speed Slam Circle", listOf("slam circle", "zoom punch", "স্ল্যাম বৃত্ত", "জুম পাঞ্চ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_KINETIC_STRIPES_2D"),
            MotionTheme("ডুয়াল অরবিট জাইরো", "Dual Gyro Ring", listOf("gyro ring", "twin spin", "জাইরো রিং", "ডুয়াল ঘূর্ণন"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            MotionTheme("জ্যামিতিক প্রিজম ঘূর্ণন", "Geometric Prism Spin", listOf("prism spin", "triangle loop", "প্রিজম ঘূর্ণন", "জ্যামিতিক মোশন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_MOTION_PRISM_2D"),
            MotionTheme("গ্লোয়িং স্টার্স বিস্ফোরণ", "Glowing Star Burst", listOf("starburst", "sparkle burst", "তারার বিস্ফোরণ", "ঝিলিক মোশন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_PARTICLE_STARFIELD_2D"),
            MotionTheme("ভেক্টর অ্যারো সোয়াইপ", "Vector Arrow Swipe", listOf("arrow swipe", "direction flow", "অ্যারো সোয়াইপ", "গতিশীল তীর"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_KINETIC_STRIPES_2D"),
            MotionTheme("স্কেচ লাইন অ্যানিমেশন", "Hand-Drawn Sketch Motion", listOf("hand drawn", "chalk loop", "স্কেচ মোশন", "চক অ্যানিমেশন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_FUNNY_COMIC_POP"),
            MotionTheme("ইলাস্টিক বাউন্স লুপ", "Elastic Bounce Loop", listOf("elastic bounce", "squash stretch", "বাউন্স লুপ", "ইলাস্টিক মোশন"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT, "BG_DUOTONE_STUDIO_2D"),
            MotionTheme("ডাবল হার্টবিট পালস", "Double Heartbeat Ring", listOf("double beat", "heart pulse", "হার্টবিট পালস", "স্পন্দন লুপ"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.HOSPITAL, "BG_WAVE_GRADIENT_2D"),
            MotionTheme("ভিএইচএস আরজিবি শিফট", "RGB Chromatic Shift", listOf("chromatic", "rgb split", "আরজিবি গ্লিচ", "কালার শিফট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            MotionTheme("স্টুডিও স্পটলাইট ট্র্যাক", "Studio Spotlight Sweep", listOf("beam sweep", "studio stage", "বিম সুইপ", "স্টুডিও আলো"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM, "BG_DUOTONE_STUDIO_2D"),
            MotionTheme("ড্যাশবোর্ড লোডিং মিটার", "Dashboard Load Meter", listOf("dash loader", "gauge fill", "ড্যাশবোর্ড লোডার", "মিটার পূর্ণ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_DATA_MATRIX_DARK"),
            MotionTheme("কাইনেটিক টাইম পোর্টাল", "Kinetic Time Portal", listOf("time portal", "vortex spin", "টাইম পোর্টাল", "ঘূর্ণি মোশন"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "BG_TIME_VORTEX"),
            MotionTheme("পেন্ডুলাম দুলুনি ট্যাগ", "Pendulum Swing Badge", listOf("pendulum", "hanging tag", "পেন্ডুলাম", "ঝুলন্ত ব্যাজ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.SUBSCRIBE_BELL_SWING, "BG_WAVE_GRADIENT_2D"),
            MotionTheme("সফল টিক অ্যানিমেশন", "Animated Success Tick", listOf("tick draw", "verified stroke", "সফল টিক", "অনুমোদন চিহ্ন"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            MotionTheme("ভয়েস স্পেকট্রাম ওয়েভ", "Voice Spectrum Bars", listOf("voice meter", "music equalizer", "ভয়েস মিটার", "স্পেকট্রাম বার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_WAVE_GRADIENT_2D"),
            MotionTheme("র‍্যাপিড ফ্ল্যাশ ট্রানজিশন", "Rapid Flash Marker", listOf("flash cue", "beat marker", "ফ্ল্যাশ কিউ", "বিট মার্কার"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_KINETIC_STRIPES_2D"),
            MotionTheme("পার্টি কনফেটি ওভারলে", "2D Confetti Shower", listOf("confetti loop", "party shower", "কনফেটি বৃষ্টি", "পার্টি মোশন"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY"),
            MotionTheme("ক্রোনো স্টপওয়াচ টিক", "Chrono Stopwatch Tick", listOf("chrono tick", "timer loop", "ক্রোনো ঘড়ি", "সেকেন্ড কাঁটা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX"),
            MotionTheme("ম্যাগনেটিক পুল ভেক্টর", "Magnetic Force Pull", listOf("force field", "magnetic wave", "ফোর্স ফিল্ড", "আকর্ষণ তরঙ্গ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_MOTION_PRISM_2D"),
            MotionTheme("ডাটা প্যাকেট ফ্লো", "Packet Transfer Pulse", listOf("packet flow", "data stream", "প্যাকেট ফ্লো", "ডেটা প্রবাহ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_DATA_MATRIX_DARK"),
            MotionTheme("গ্লাইড আপ মোশন কার্ড", "Glide Up Motion Title", listOf("glide rise", "slide up badge", "গ্লাইড আপ", "উপরে ওঠা কার্ড"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_DUOTONE_STUDIO_2D"),
            MotionTheme("ট্রিপল স্টার ঝিলিক", "Triple Twinkle Glow", listOf("twinkle glow", "dreamy stars", "ট্রিপল তারা", "উজ্জ্বল ঝিলিক"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_PARTICLE_STARFIELD_2D"),
            MotionTheme("রাডার সুইপ ব্লিঙ্ক", "Radar Sweep Pulse", listOf("radar blink", "sonar ping", "সোনার পিং", "রাডার ব্লিঙ্ক"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK"),
            MotionTheme("থ্রিডি ব্রডকাস্ট ডায়মন্ড", "Broadcast Diamond Spin", listOf("diamond spin", "news prism", "ডায়মন্ড স্পিন", "সংবাদ প্রিজম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_STUDIO_DESK"),
            MotionTheme("সেন্সরড শেক বার", "Glitch Redact Shake", listOf("redact shake", "blur pulse", "সেন্সর শেক", "গোপন ব্লার"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_GLITCH_VHS"),
            MotionTheme("টার্গেট লক অ্যানিমেশন", "Target Lock Reticle", listOf("reticle lock", "aim loop", "টার্গেট লক", "ফোকাস ক্রসহেয়ার"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.TARGET_SCOPE, "BG_MOTION_PRISM_2D"),
            MotionTheme("ম্যাট্রিক্স লেড গ্রিড", "LED Grid Wave", listOf("led matrix", "pixel pulse", "লেড গ্রিড", "পিক্সেল পালস"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            MotionTheme("সার্চ লেন্স জুম", "Lens Zoom Inspect", listOf("lens zoom", "magnifier loop", "লেন্স জুম", "খুঁটিয়ে খোঁজা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_INFO_CLEAN_SLATE"),
            MotionTheme("কপ্টার রোটার স্পিন", "Rotor Blade Motion", listOf("rotor spin", "chopper fly", "রোটার স্পিন", "হেলিকপ্টার উড্ডয়ন"), StickerCategory.AIR_SKY, AnimatedStickerKind.HELICOPTER, "BG_SKY_DAYLIGHT"),
            MotionTheme("বিদ্যুৎ স্পার্ক আর্ক", "Electric Spark Arc", listOf("electric arc", "voltage zap", "বিদ্যুৎ স্পার্ক", "ভোল্টেজ ঝলক"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ELECTRIC_POWER, "BG_POWER_GRID"),
            MotionTheme("সৌর রশ্মি কক্ষপথ", "Solar Ray Halo", listOf("solar halo", "sunbeams", "সৌর রশ্মি", "সূর্য বৃত্ত"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.SOLAR_ENERGY, "BG_SUNRISE_HORIZON_VILLAGE"),
            MotionTheme("অগ্নিশিখা ফ্লেম লুপ", "Flame Flicker Loop", listOf("flame loop", "fire flicker", "অগ্নিশিখা লুপ", "আগুন দোলন"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.FIRE_FLAME, "BG_ROAST_FIRE_DARK"),
            MotionTheme("জলতরঙ্গ সাইন ওয়েভ", "Aqua Sine Ripple", listOf("aqua wave", "water ripple", "জলতরঙ্গ", "পানির ঢেউ"), StickerCategory.WATER_SKY, AnimatedStickerKind.WATER_DROP, "BG_WAVE_GRADIENT_2D"),
            MotionTheme("গ্লোব রোটেশন অরবিট", "Globe Spin Loop", listOf("globe spin", "world loop", "বিশ্ব ঘূর্ণন", "গ্লোব অরবিট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.GLOBE_TRADE, "BG_PARTICLE_STARFIELD_2D"),
            MotionTheme("চাকা ও গিয়ার ঘূর্ণন", "Gear Rotation Cycle", listOf("gear cycle", "mech loop", "গিয়ার ঘূর্ণন", "যান্ত্রিক চক্র"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.TECH_CHIP, "BG_MOTION_PRISM_2D"),
            MotionTheme("কমিক বিস্ফোরণ স্টার", "Comic Burst Star", listOf("comic burst", "action pop", "কমিক বিস্ফোরণ", "অ্যাকশন স্টার"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.EXPLOSION, "BG_KINETIC_STRIPES_2D"),
            MotionTheme("মেগাফোন ওয়েভ পালস", "Broadcast Horn Waves", listOf("horn waves", "audio burst", "হর্ন ওয়েভ", "ঘোষণা তরঙ্গ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MEGAPHONE_BLAST_WAVES, "BG_DUOTONE_STUDIO_2D"),
            MotionTheme("ব্রাউজার কার্সার ক্লিক", "Cursor Click Pop", listOf("cursor click", "ui tap", "কার্সার ক্লিক", "ওয়েব ট্যাপ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_INFO_CLEAN_SLATE"),
            MotionTheme("কাপ স্কেল টিল্ট", "Scale Balance Sway", listOf("scale tilt", "balance swing", "দাঁড়িপাল্লা দোল", "নিরপেক্ষ মাপ"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_DOC_ARCHIVE_SEPIA"),
            MotionTheme("স্যান্ড বালিঘড়ি ড্রিপ", "Hourglass Sand Flow", listOf("sand flow", "time drip", "বালি প্রবাহ", "সময় বয়ে চলা"), StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "BG_TIME_VORTEX"),
            MotionTheme("হাইপারস্পিড স্ট্রাইপস", "Hyperspeed Line Zoom", listOf("speed lines", "anime zoom", "স্পিড লাইন", "গতির রেখা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_KINETIC_STRIPES_2D"),
            MotionTheme("অ্যাকুয়া বুদবুদ রাইজ", "Rising Bubble Float", listOf("bubble rise", "float loop", "বুদবুদ ওঠা", "ভাসমান বৃত্ত"), StickerCategory.WATER_SKY, AnimatedStickerKind.RIVER_WAVES, "BG_WAVE_GRADIENT_2D"),
            MotionTheme("ইন্টারনাল সিন্যাপ্স স্পার্ক", "Synapse Glow Flow", listOf("synapse glow", "neural pulse", "সিন্যাপ্স পালস", "ব্রেইন স্পার্ক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "BG_PARTICLE_STARFIELD_2D"),
            MotionTheme("পিন লোকেশন ড্রপ", "Location Pin Bounce", listOf("map bounce", "drop pin", "পিন বাউন্স", "ম্যাপ চিহ্ন"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.PIN_DROP_MAP, "BG_MAP_TACTICAL"),
            MotionTheme("জেলি স্টিকার স্কুইজ", "Jelly Squash Motion", listOf("jelly wiggle", "soft bounce", "জেলি মোশন", "মজার দোল"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.LAUGH_LOL_BURST, "BG_FUNNY_COMIC_POP"),
            MotionTheme("সুরক্ষা বলয় শিল্ড", "Shield Barrier Halo", listOf("barrier halo", "guard glow", "সুরক্ষা বলয়", "রক্ষাকবচ"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SHIELD_DEFENSE, "BG_RADAR_OPS_DARK"),
            MotionTheme("কাউন্টার থ্রি-টু-ওয়ান", "3-2-1 Beat Drop", listOf("beat drop", "3 2 1 pop", "বিট ড্রপ", "৩-২-১ পপ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.COUNTDOWN_TIMER, "BG_KINETIC_STRIPES_2D")
        ) // 50 themes

        val motions = listOf(
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Swing" to "সুইং" to StickerMotion.SWING_PENDULUM,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE,
            "Pulse" to "পালস" to StickerMotion.PULSE
        ) // 50 * 8 = 400 items

        val palettes = listOf(
            0xFF06B6D4L to 0xFFEC4899L,
            0xFFFACC15L to 0xFFE11D48L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFF8B5CF6L to 0xFFFACC15L,
            0xFF2563EBL to 0xFF10B981L,
            0xFFF97316L to 0xFFFFFFFFL,
            0xFFEC4899L to 0xFF38BDF8L,
            0xFFE11D48L to 0xFFFDE047L
        )

        val generated = buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "m2d20_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "2D$num",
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
        curated + generated // 21 + 400 = 421 entries
    }
}
