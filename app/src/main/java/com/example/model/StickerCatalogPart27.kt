package com.example.model

/**
 * Part 27 (448 Entries): 56 x 8 Holographic 3D Tech, Cyber Security Vaults,
 * Quantum AI, Futuristic HUDs, Space Probes & Software Engineering Visuals.
 */
object StickerCatalogPart27 {
    private data class HoloTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val themes = listOf(
            HoloTheme("হলোগ্রাম ৩ডি ওয়ার্ল্ড গ্লোব", "Hologram 3D World Globe", listOf("holo globe", "cyber earth", "হলোগ্রাম গ্লোব", "থ্রিডি মানচিত্র"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOLO_GLOBE_WIRE, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("সাইবার সিকিউরিটি এনক্রিপ্টেড ভল্ট", "Encrypted Security Vault", listOf("zero trust", "vault lock", "এনক্রিপ্ট ভল্ট", "ডিজিটাল তালা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_LOCK_VAULT, "BG_DATA_MATRIX_DARK"),
            HoloTheme("কোয়ান্টাম এআই চিপ প্রসেসর", "Quantum Silicon Core", listOf("quantum cpu", "neural chip", "কোয়ান্টাম চিপ", "প্রসেসর কোর"), StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "BG_TECH_CIRCUIT"),
            HoloTheme("ডিপ লার্নিং সিন্যাপ্স গ্রাফ", "Deep Learning Neural Mesh", listOf("llm model", "transformer net", "নিউরাল মেশ", "ডিপ লার্নিং"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "BG_ML_NEURAL"),
            HoloTheme("সাইবার রোবটিক্স অ্যাসিস্ট্যান্ট", "Autonomous AI Bot", listOf("ai assistant", "autonomous bot", "অটোনোমাস রোবট", "এআই বট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "BG_AI_MATRIX"),
            HoloTheme("হাইপারস্কেল ক্লাউড সার্ভার", "Hyperscale Cloud Cluster", listOf("cloud native", "kubernetes node", "ক্লাউড ক্লাস্টার", "ডাটা সার্ভার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_DATA_MATRIX_DARK"),
            HoloTheme("এন্ড-টু-এন্ড ক্লাউড হোস্টিং", "Distributed Edge Cloud", listOf("edge cloud", "cdn node", "এজ ক্লাউড", "ক্লাউড নেটওয়ার্ক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CLOUD_SERVER, "BG_CYBER_BLUE"),
            HoloTheme("অপটিক্যাল ফাইবার ৫জি লিংক", "Gigabit 5G Wave Link", listOf("5g tower", "fiber optic", "ফাইবার অপটিক", "হাইস্পিড ৫জি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "BG_TECH_CIRCUIT"),
            HoloTheme("কোড ডেভেলপার টার্মিনাল", "Fullstack Code Terminal", listOf("source code", "dev build", "সোর্স কোড", "সফটওয়্যার বিল্ড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LAPTOP_CODE, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("হ্যাকিং অ্যালার্ট ফায়ারওয়াল", "Firewall Breach Alert", listOf("ransomware", "data breach", "র‍্যানসমওয়্যার", "ফায়ারওয়াল অ্যালার্ট"), StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_HACK, "BG_CRIME_SIREN"),
            HoloTheme("জিপিইউ কম্পিউট ম্যাট্রিক্স", "GPU Tensor Matrix", listOf("tensor core", "cuda grid", "টেনসর কোর", "জিপিইউ গ্রিড"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            HoloTheme("ডিএনএ বায়ো-কম্পিউটিং", "Bioinformatics DNA Code", listOf("bioinformatics", "synthetic dna", "বায়োইনফরমেটিক্স", "জিন কোড"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.DNA_HELIX_SCIENCE, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("অরবিটাল সোলার স্টেশন", "Orbital Solar Array", listOf("space station", "solar relay", "স্পেস স্টেশন", "সৌর উপগ্রহ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            HoloTheme("ইন্টেলিজেন্ট রকেট লঞ্চপ্যাড", "Reusable Rocket Ascent", listOf("heavy booster", "spaceflight", "রকেট বুস্টার", "মহাকাশযান"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_ORBIT_LOOP, "BG_PARTICLE_STARFIELD_2D"),
            HoloTheme("জিওস্টেশনারি স্যাটেলাইট", "Telemetry Satellite Dish", listOf("telemetry link", "satcom beam", "টেলিমেট্রি", "স্যাটকম বিম"), StickerCategory.AIR_SKY, AnimatedStickerKind.SATELLITE, "BG_SPACE_ORBIT"),
            HoloTheme("অটোনোমাস টেক ড্রোন", "Autonomous Delivery UAV", listOf("smart drone", "lidar drone", "স্মার্ট ড্রোন", "লিডার স্ক্যান"), StickerCategory.TECH_MONEY, AnimatedStickerKind.DRONE_TECH, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("ওয়েব ব্রাউজার এআই সার্চ", "AI Search Engine Bar", listOf("web query", "ai search", "ওয়েব সার্চ", "সার্চ ইঞ্জিন"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_INFO_CLEAN_SLATE"),
            HoloTheme("এনএফসি স্মার্ট কিউআর কার্ড", "Smart NFC QR Card", listOf("nfc tap", "qr verify", "এনএফসি কার্ড", "ডিজিটাল কিউআর"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_CYBER_BLUE"),
            HoloTheme("ওয়ারলেস এয়ারড্রপ ফাইল", "P2P Wireless Transfer", listOf("p2p sync", "instant drop", "ফাইল সিঙ্ক", "দ্রুত ট্রান্সফার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_MOTION_PRISM_2D"),
            HoloTheme("নিয়ন সাইবার হ্যালো রিং", "Cyberpunk Ring Portal", listOf("neon portal", "cyber ring", "সাইবার পোর্টাল", "নিয়ন বৃত্ত"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.NEON_RING_PULSE, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("গ্লিচ সিস্টেম এরর", "Digital Signal Glitch", listOf("matrix glitch", "frame tear", "ডিজিটাল গ্লিচ", "সিগন্যাল ত্রুটি"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS"),
            HoloTheme("হলোগ্রাফিক প্রিজম কিউব", "Rotating Cyber Prism", listOf("holo cube", "3d wireframe", "হলো কিউব", "থ্রিডি প্রিজম"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.BREAKING_TICKER_CUBE, "BG_MOTION_PRISM_2D"),
            HoloTheme("সোশ্যাল গ্রাফ নোড নেটওয়ার্ক", "Social Graph Nodes", listOf("graph api", "node mesh", "গ্রাফ নেটওয়ার্ক", "সংযোগ ম্যাপ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SOCIAL_SHARE_NETWORK, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("ড্যাশবোর্ড আপডেট লোডার", "Firmware Update Bar", listOf("firmware flash", "install bar", "ফার্মওয়্যার আপডেট", "সিস্টেম বার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LOADING_PROGRESS_BAR, "BG_DATA_MATRIX_DARK"),
            HoloTheme("বায়োমেট্রিক ভেরিফাইড টিক", "Biometric Auth Pass", listOf("face id pass", "biometric ok", "বায়োমেট্রিক পাস", "নিরাপদ লগইন"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW, "BG_INFO_CLEAN_SLATE"),
            HoloTheme("ডিজিটাল স্মার্ট এনআইডি", "Smart Bio Passport", listOf("e-passport", "digital id", "ই-পাসপোর্ট", "ডিজিটাল এনআইডি"), StickerCategory.GOV_CARD, AnimatedStickerKind.ID_CARD_PASSPORT, "BG_GLASS_NAVY_RAYS"),
            HoloTheme("ডিজিটাল স্পেকট্রাম বিট", "Synth Audio Equalizer", listOf("digital synth", "freq wave", "ডিজিটাল ওয়েভ", "সাউন্ড গ্রাফ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.WAVE_EQUALIZER_3D, "BG_PODCAST_STUDIO_NEON"),
            HoloTheme("মিলিসেকেন্ড বেঞ্চমার্ক", "Latency Chrono Timer", listOf("ping ms", "benchmark clock", "ল্যাটেন্সি টাইমার", "স্পিড টেস্ট"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STOPWATCH_CHRONO, "BG_TIME_VORTEX"),
            HoloTheme("ভবিষ্যতের টাইম পোর্টাল", "Sci-Fi Warp Portal", listOf("wormhole", "warp gate", "ওয়ার্মহোল", "ভবিষ্যৎ গেট"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "BG_TIME_VORTEX"),
            HoloTheme("ভবিষ্যৎ প্রজেকশন স্ট্যাট", "AI Forecast Number", listOf("ai forecast", "projection stat", "এআই পূর্বাভাস", "ভবিষ্যৎ হিসাব"), StickerCategory.TECH_MONEY, AnimatedStickerKind.NUMBER_STAT_POP, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("সুপার আইকিউ নিউরাল ব্রেইন", "AGI Singularity Brain", listOf("agi brain", "superintelligence", "সুপার এআই", "বুদ্ধিবৃত্তিক মগজ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BRAIN_GENIUS_GLOW, "BG_AI_MATRIX"),
            HoloTheme("স্মার্ট গ্রিড পাওয়ার মিটার", "Smart Grid Load Gauge", listOf("smart meter", "grid telemetry", "স্মার্ট গ্রিড", "পাওয়ার মিটার"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ELECTRIC_POWER, "BG_POWER_GRID"),
            HoloTheme("ক্লিন সোলার মাইক্রোগ্রিড", "Solar Microgrid Hub", listOf("clean grid", "solar inverter", "সোলার হাব", "সবুজ শক্তি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.SOLAR_ENERGY, "BG_INFO_CLEAN_SLATE"),
            HoloTheme("ইলেকট্রিক ব্যাটারি সুপারচার্জ", "Lithium Supercharge", listOf("fast charge", "ev battery", "ফাস্ট চার্জ", "ব্যাটারি বুস্ট"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY, "BG_TECH_CIRCUIT"),
            HoloTheme("ইউআই রিসাইজ ভেক্টর টুল", "Vector Canvas Crop", listOf("vector crop", "figma tool", "ভেক্টর টুল", "ক্যানভাস ক্রপ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_MOTION_PRISM_2D"),
            HoloTheme("ডুডল সাইবার সার্কিট", "Neon Blueprint Sketch", listOf("blueprint sketch", "wireframe draw", "ব্লুপ্রিন্ট", "স্কেচ ডিজাইন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.DOODLE_SCRIBBLE, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("অপটিক্যাল ফ্লেয়ার লেন্স", "Cyber Lens Flare", listOf("optical flare", "laser glint", "লেন্স ফ্লেয়ার", "লেজার আলো"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.LIGHT_FLARE, "BG_PARTICLE_STARFIELD_2D"),
            HoloTheme("স্পার্কেল হলোগ্রাম পার্টিকেল", "Holo Particle Sparkle", listOf("holo dust", "sparkle mesh", "হলো স্পার্কেল", "উজ্জ্বল কণা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGIC_SPARKLE_STAR, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("ভেক্টর ডিরেকশন পয়েন্টার", "HUD Target Arrow", listOf("hud arrow", "vector guide", "হাড অ্যারো", "নির্দেশক তীর"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.ARROW_POINTER, "BG_MOTION_PRISM_2D"),
            HoloTheme("রিড্যাক্ট সেন্সর সিকিউরিটি", "Masked Privacy Bar", listOf("privacy blur", "pii redact", "প্রাইভেসি ব্লার", "তথ্য গোপন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.CENSORED_BAR, "BG_GLITCH_VHS"),
            HoloTheme("সাইবার সার্চ ম্যাগনিফায়ার", "Deep Scan Magnifier", listOf("code audit", "bug inspect", "কোড অডিট", "ডিপ স্ক্যান"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MAGNIFY_INSPECT, "BG_DATA_MATRIX_DARK"),
            HoloTheme("এফসিসি অনুমোদিত টেক", "Hardware FCC Approved", listOf("fcc seal", "ce certified", "হার্ডওয়্যার সনদ", "অনুমোদিত ডিভাইস"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_INFO_CLEAN_SLATE"),
            HoloTheme("টেক বনাম লিগ্যাসি তুলনা", "AI vs Legacy Compare", listOf("tech versus", "speed compare", "আধুনিক বনাম পুরাতন", "টেক তুলনা"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("সাইবার ম্যাগনেট অ্যালগরিদম", "Algorithm Pull Magnet", listOf("algo reach", "feed magnet", "অ্যালগরিদম টান", "রিচ ম্যাগনেট"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.MAGNET_VIRAL_PULL, "BG_MOTION_PRISM_2D"),
            HoloTheme("ক্রিপ্টো ডায়মন্ড টোকেন", "Web3 Diamond Asset", listOf("web3 gem", "digital asset", "ওয়েব৩ রত্ন", "ডিজিটাল সম্পদ"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CRYPTO_DIAMOND_GEM, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("ডপলার স্যাটেলাইট রাডার", "Weather Satellite Radar", listOf("noaa radar", "cloud doppler", "স্যাটেলাইট রাডার", "ঘূর্ণিঝড় ট্র্যাকার"), StickerCategory.WATER_SKY, AnimatedStickerKind.WEATHER_RADAR_DOPPLER, "BG_CYBER_BLUE"),
            HoloTheme("কাইনেটিক টেক হেডলাইন", "Cyber Headline Slam", listOf("tech headline", "launch keynote", "কিনোট শিরোনাম", "টেক ঘোষণা"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.MEGA_TEXT_SLAM, "BG_KINETIC_STRIPES_2D"),
            HoloTheme("ডেভেলপার ফিচার চেকলিস্ট", "Release Notes Checklist", listOf("changelog", "feature list", "রিলিজ নোটস", "ফিচার তালিকা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_INFO_CLEAN_SLATE"),
            HoloTheme("স্প্রিন্ট স্টেপ ব্যাজ", "Dev Sprint Step Badge", listOf("sprint step", "agile phase", "স্প্রিন্ট ধাপ", "প্রজেক্ট ফেজ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_DATA_MATRIX_DARK"),
            HoloTheme("লাইভ প্রোডাক্ট লঞ্চ", "Keynote Live Stream", listOf("product keynote", "live unveil", "লাইভ উন্মোচন", "ইভেন্ট স্ট্রিম"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.LIVE_STREAM_PULSE, "BG_KINETIC_STRIPES_2D"),
            HoloTheme("টেক প্রজেক্ট মাইলস্টোন", "Roadmap Milestone Arc", listOf("tech roadmap", "q4 milestone", "রোডম্যাপ", "প্রজেক্ট মাইলফলক"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIMELINE_MILESTONE_ARC, "BG_HOLO_CYBER_AURORA"),
            HoloTheme("সিস্টেম টার্গেট প্রিসিশন", "Precision Lock Reticle", listOf("optical lock", "auto track", "অটো ট্র্যাক", "প্রিসিশন লক"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.TARGET_SCOPE, "BG_RADAR_OPS_DARK"),
            HoloTheme("এয়ার ডিফেন্স সোনার", "Tactical Sensor Sweep", listOf("lidar sweep", "sensor array", "সেন্সর সুইপ", "রাডার ট্র্যাক"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DEFENSE_SWEEP_RADAR, "BG_RADAR_OPS_DARK"),
            HoloTheme("সাইবার ফ্ল্যাগ ও নিরাপত্তা", "Digital Border Shield", listOf("cyber border", "net defense", "সাইবার প্রতিরক্ষা", "নেটওয়ার্ক ঢাল"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SHIELD_DEFENSE, "BG_CYBER_BLUE"),
            HoloTheme("রকেট মহাকাশ ট্রেইল", "Deep Space Trajectory", listOf("mars mission", "deep space", "মঙ্গল অভিযান", "গভীর মহাকাশ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ROCKET_SPACE, "BG_SPACE_ORBIT"),
            HoloTheme("ডিজিটাল সিম্বল আইকন", "UI Vector Badge Icon", listOf("ui badge", "system icon", "ইউআই ব্যাজ", "সিস্টেম আইকন"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.SYMBOL_BADGE, "BG_MOTION_PRISM_2D")
        ) // 56 themes

        val motions = listOf(
            "Orbit" to "অরবিট" to StickerMotion.SPIN_ORBIT,
            "Spring" to "স্প্রিং" to StickerMotion.POP_SPRING,
            "Pulse" to "পালস" to StickerMotion.PULSE,
            "Slam" to "স্ল্যাম" to StickerMotion.ZOOM_SLAM,
            "Float" to "ফ্লোট" to StickerMotion.FLOAT,
            "Rise" to "রাইজ" to StickerMotion.GLIDE_RISE,
            "Jelly" to "জেলি" to StickerMotion.WIGGLE_JELLY,
            "Beat" to "বিট" to StickerMotion.HEARTBEAT_DOUBLE
        ) // 56 * 8 = 448 items

        val palettes = listOf(
            0xFF06B6D4L to 0xFF8B5CF6L,
            0xFF38BDF8L to 0xFF10B981L,
            0xFFEC4899L to 0xFF06B6D4L,
            0xFF8B5CF6L to 0xFFFACC15L,
            0xFF10B981L to 0xFFFFFFFFL,
            0xFF2563EBL to 0xFF38BDF8L,
            0xFFFACC15L to 0xFF06B6D4L,
            0xFF06B6D4L to 0xFFE11D48L
        )

        buildList {
            themes.forEachIndexed { tIdx, th ->
                motions.forEachIndexed { mIdx, (names, motionMode) ->
                    val (mEn, mBn) = names
                    val num = tIdx * motions.size + mIdx + 1
                    val pal = palettes[(tIdx + mIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "holo27_$num",
                            title = "${th.enTitle} $mEn",
                            bnTitle = "${th.bnTitle} $mBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "H$num",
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
