package com.example.model

/**
 * Part 5 (220 Entries): Technology, Tech, AI, Robotics, Coding, Telecom, Cloud & Cyber.
 */
object StickerCatalogPart5 {
    val entries: List<StickerCatalogEntry> by lazy {
        val raw = listOf(
            sEntry("tech_ai_brain", "AI Core Engine", "এআই প্রযুক্তি", StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "AI", 0xFF8B5CF6, 0xFF06B6D4, sceneBgTheme = "BG_AI_MATRIX", keywords = listOf("ai", "tech", "technology", "এআই", "কৃত্রিম বুদ্ধিমত্তা", "প্রযুক্তি", "টেক")),
            sEntry("tech_laptop", "Laptop Coding", "ল্যাপটপ ও কোডিং", StickerCategory.TECH_MONEY, AnimatedStickerKind.LAPTOP_CODE, "CODE", 0xFF06B6D4, 0xFF10B981, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("laptop", "code", "software", "ল্যাপটপ", "কোডিং", "সফটওয়্যার", "টেকনোলজি")),
            sEntry("tech_cloud", "Cloud Server", "ক্লাউড সার্ভার", StickerCategory.TECH_MONEY, AnimatedStickerKind.CLOUD_SERVER, "CLOUD", 0xFF38BDF8, 0xFFFACC15, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("cloud", "server", "data", "ক্লাউড", "সার্ভার", "ডেটা সেন্টার")),
            sEntry("tech_drone", "Tech Drone Cam", "ড্রোন ক্যামেরা", StickerCategory.TECH_MONEY, AnimatedStickerKind.DRONE_TECH, "DRONE", 0xFF0EA5E9, 0xFFE11D48, sceneBgTheme = "BG_CYBER_BLUE", keywords = listOf("drone", "camera", "uav", "ড্রোন", "টেক", "ক্যামেরা")),
            sEntry("tech_5g", "5G Ultra Signal", "৫জি নেটওয়ার্ক", StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "5G", 0xFF06B6D4, 0xFFFACC15, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("5g", "wifi", "internet", "৫জি", "ওয়াইফাই", "ইন্টারনেট", "নেটওয়ার্ক")),
            sEntry("tech_robot_arm", "Smart Robotics", "রোবটিক্স প্রযুক্তি", StickerCategory.TECH_MONEY, AnimatedStickerKind.AI_ROBOT, "BOT", 0xFF2563EB, 0xFF06B6D4, sceneBgTheme = "BG_AI_MATRIX", keywords = listOf("robot", "robotics", "রোবট", "অটোমেশন", "প্রযুক্তি")),
            sEntry("tech_chipset", "Silicon Processor", "মাইক্রোচিপ প্রসেসর", StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "CPU", 0xFF06B6D4, 0xFFF59E0B, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("chip", "cpu", "processor", "চিপ", "প্রসেসর", "সেমিকন্ডাক্টর")),
            sEntry("tech_cyber", "Cyber Shield", "সাইবার নিরাপত্তা", StickerCategory.TECH_MONEY, AnimatedStickerKind.CYBER_HACK, "SEC", 0xFFEF4444, 0xFF06B6D4, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("cyber", "security", "hack", "সাইবার", "হ্যাকিং", "নিরাপত্তা")),
            sEntry("tech_sat", "Satellite Link", "স্যাটেলাইট প্রযুক্তি", StickerCategory.TECH_MONEY, AnimatedStickerKind.SATELLITE, "SAT", 0xFF0284C7, 0xFFFACC15, sceneBgTheme = "BG_SKY_AURORA", keywords = listOf("satellite", "starlink", "স্যাটেলাইট", "ইন্টারনেট", "বঙ্গবন্ধু স্যাটেলাইট")),
            sEntry("tech_cctv", "Smart CCTV AI", "স্মার্ট সিসিটিভি", StickerCategory.TECH_MONEY, AnimatedStickerKind.CCTV_CAMERA, "CAM", 0xFF334155, 0xFFEF4444, sceneBgTheme = "BG_CYBER_BLUE", keywords = listOf("cctv", "ai camera", "সিসিটিভি", "ক্যামেরা", "নজরদারি")),
            sEntry("tech_app", "Mobile App Dev", "মোবাইল অ্যাপস", StickerCategory.TECH_MONEY, AnimatedStickerKind.LAPTOP_CODE, "APP", 0xFF10B981, 0xFF38BDF8, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("app", "android", "mobile", "অ্যাপ", "অ্যাপস", "স্মার্টফোন")),
            sEntry("tech_vr", "Metaverse & VR", "ভার্চুয়াল রিয়েলিটি", StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "VR", 0xFF9333EA, 0xFF06B6D4, sceneBgTheme = "BG_AI_MATRIX", keywords = listOf("vr", "ar", "metaverse", "ভিআর", "ভার্চুয়াল", "প্রযুক্তি")),
            sEntry("tech_ev", "Electric Vehicle", "ইলেকট্রিক গাড়ি টেক", StickerCategory.TECH_MONEY, AnimatedStickerKind.SPEED_CAR, "EV", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("ev", "electric car", "বৈদ্যুতিক গাড়ি", "ইভি", "অটোমোবাইল")),
            sEntry("tech_solar", "Smart Solar Grid", "স্মার্ট সৌর প্রযুক্তি", StickerCategory.TECH_MONEY, AnimatedStickerKind.SOLAR_ENERGY, "SOLAR", 0xFF0284C7, 0xFFFACC15, sceneBgTheme = "BG_POWER_GRID", keywords = listOf("solar tech", "সৌর প্রযুক্তি", "নবায়নযোগ্য", "সোলার")),
            sEntry("tech_rocket", "Space Tech Rocket", "মহাকাশ প্রযুক্তি", StickerCategory.TECH_MONEY, AnimatedStickerKind.ROCKET_SPACE, "SPACE", 0xFF1D4ED8, 0xFFE11D48, sceneBgTheme = "BG_SKY_AURORA", keywords = listOf("space", "rocket", "মহাকাশ", "রকেট", "নাসা", "বিজ্ঞান")),
            sEntry("tech_biometric", "Biometric Scan", "বায়োমেট্রিক স্ক্যান", StickerCategory.TECH_MONEY, AnimatedStickerKind.ID_CARD_PASSPORT, "BIO", 0xFF0EA5E9, 0xFF10B981, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("biometric", "fingerprint", "face id", "বায়োমেট্রিক", "আঙুলের ছাপ")),
            sEntry("tech_fiber", "Submarine Fiber", "সাবমেরিন ক্যাবল", StickerCategory.TECH_MONEY, AnimatedStickerKind.WIFI_5G, "FIBER", 0xFF06B6D4, 0xFF2563EB, sceneBgTheme = "BG_WATER_OCEAN", keywords = listOf("fiber", "submarine cable", "সাবমেরিন", "অপটিক্যাল ফাইবার", "ব্যান্ডউইথ")),
            sEntry("tech_blockchain", "Blockchain Ledger", "ব্লকচেইন টেক", StickerCategory.TECH_MONEY, AnimatedStickerKind.TECH_CHIP, "CHAIN", 0xFF7C3AED, 0xFFFACC15, sceneBgTheme = "BG_AI_MATRIX", keywords = listOf("blockchain", "web3", "ব্লকচেইন", "ডিজিটাল", "প্রযুক্তি")),
            sEntry("tech_iot", "Smart Home IoT", "স্মার্ট হোম আইওটি", StickerCategory.TECH_MONEY, AnimatedStickerKind.HOUSE_HOME, "IoT", 0xFF06B6D4, 0xFF10B981, sceneBgTheme = "BG_TECH_CIRCUIT", keywords = listOf("iot", "smart home", "স্মার্ট হোম", "আইওটি", "ডিভাইস")),
            sEntry("tech_quantum", "Quantum Compute", "কোয়ান্টাম কম্পিউটিং", StickerCategory.TECH_MONEY, AnimatedStickerKind.CLOUD_SERVER, "QBIT", 0xFF9333EA, 0xFF38BDF8, sceneBgTheme = "BG_AI_MATRIX", keywords = listOf("quantum", "supercomputer", "কোয়ান্টাম", "কম্পিউটার", "প্রযুক্তি"))
        )

        val topics = listOf(
            Triple("এআই চ্যাটবট", "AI Assistant", listOf("ai", "chatbot", "llm", "এআই", "চ্যাটবট")),
            Triple("মেশিন লার্নিং", "Machine Learning", listOf("ml", "machine learning", "মেশিন লার্নিং", "ডেটা")),
            Triple("স্মার্টফোন আপডেট", "Smartphone Tech", listOf("smartphone", "phone", "স্মার্টফোন", "মোবাইল")),
            Triple("ওয়েব ডেভেলপমেন্ট", "Web Platform", listOf("web", "website", "ওয়েবসাইট", "পোর্টাল")),
            Triple("ডেটা প্রাইভেসি", "Data Privacy", listOf("privacy", "data", "তথ্য", "নিরাপত্তা")),
            Triple("ডিজিটাল পেমেন্ট", "Digital Wallet", listOf("wallet", "qr", "ডিজিটাল", "পেমেন্ট")),
            Triple("ই-গভর্নেন্স", "E-Governance", listOf("egov", "smart bangladesh", "স্মার্ট বাংলাদেশ", "ডিজিটাল")),
            Triple("গেমিং টেক", "Gaming Tech", listOf("gaming", "esports", "গেমিং", "গেম")),
            Triple("অ্যান্টিভাইরাস গার্ড", "Malware Defense", listOf("virus", "malware", "ভাইরাস", "সাইবার")),
            Triple("ফিশিং সতর্কতা", "Phishing Alert", listOf("phishing", "scam", "ফিশিং", "প্রতারণা")),
            Triple("জিপিএস ট্র্যাকার", "GPS Location", listOf("gps", "map", "লোকেশন", "জিপিএস")),
            Triple("অটোমেশন প্ল্যান্ট", "Automation Hub", listOf("automation", "অটোমেশন", "কারখানা")),
            Triple("থ্রিডি প্রিন্টিং", "3D Print Tech", listOf("3d", "printer", "থ্রিডি", "প্রিন্টার")),
            Triple("টেলিকম টাওয়ার", "Telecom Tower", listOf("telecom", "tower", "টেলিকম", "টাওয়ার")),
            Triple("ভয়েস রিকগনিশন", "Voice AI", listOf("voice", "speech", "ভয়েস", "অডিও")),
            Triple("ভিডিও এডিটিং", "Video Tech", listOf("video", "render", "ভিডিও", "এডিটিং")),
            Triple("ক্যামেরা সেন্সর", "Optical Sensor", listOf("sensor", "camera", "ক্যামেরা", "সেন্সর")),
            Triple("গ্রাফিক্স জিপিইউ", "GPU Accelerator", listOf("gpu", "graphics", "গ্রাফিক্স", "চিপ")),
            Triple("ব্যাটারি প্রযুক্তি", "Lithium Battery", listOf("battery", "charging", "ব্যাটারি", "চার্জিং")),
            Triple("স্মার্ট ক্লাসরুম", "EdTech Lab", listOf("edtech", "online class", "এডটেক", "অনলাইন ক্লাস")),
            Triple("টেলিমেডিসিন", "Telemedicine App", listOf("telemedicine", "টেলিমেডিসিন", "চিকিৎসা")),
            Triple("এগ্রি-টেক ড্রোন", "AgriTech Drone", listOf("agritech", "কৃষি প্রযুক্তি", "ড্রোন")),
            Triple("ডিপফেক সতর্কতা", "Deepfake Alert", listOf("deepfake", "fake", "ডিপফেক", "ভুয়া")),
            Triple("সোশ্যাল অ্যালগরিদম", "Feed Algorithm", listOf("algorithm", "viral", "অ্যালগরিদম", "ভাইরাল")),
            Triple("ক্লাউড ব্যাকআপ", "Cloud Backup", listOf("backup", "storage", "ব্যাকআপ", "স্টোরেজ")),
            Triple("এনক্রিপশন লক", "Encryption Key", listOf("encrypt", "password", "পাসওয়ার্ড", "সুরক্ষা")),
            Triple("কোডিং বুটক্যাম্প", "Coding Skills", listOf("programming", "coding", "প্রোগ্রামিং", "কোড")),
            Triple("রোবট ডেলিভারি", "Bot Delivery", listOf("bot", "delivery", "রোবট", "ডেলিভারি")),
            Triple("সার্ভার ডাউন", "Server Outage", listOf("outage", "down", "সার্ভার ডাউন", "বন্ধ")),
            Triple("হাইস্পিড ব্রডব্যান্ড", "Broadband Net", listOf("broadband", "ইন্টারনেট", "ব্রডব্যান্ড")),
            Triple("স্মার্ট ট্রাফিক", "Smart Traffic AI", listOf("smart traffic", "যানজট", "সিগন্যাল")),
            Triple("সায়েন্স ল্যাব", "Science Research", listOf("science", "lab", "বিজ্ঞান", "গবেষণা")),
            Triple("ইলেকট্রনিক ভোট", "EVM Tech", listOf("evm", "ইভিএম", "ভোট")),
            Triple("ডিজিটাল স্বাক্ষর", "E-Signature", listOf("esign", "ডিজিটাল স্বাক্ষর", "নথি")),
            Triple("অপটিক্যাল স্ক্যানার", "QR & Barcode", listOf("qr", "scan", "স্ক্যান", "কোড")),
            Triple("ডাটা অ্যানালিটিক্স", "Big Data Stats", listOf("big data", "analytics", "ডেটা", "পরিসংখ্যান")),
            Triple("সফটওয়্যার আপডেট", "System Update", listOf("update", "patch", "আপডেট", "সফটওয়্যার")),
            Triple("র‍্যাম ও মেমোরি", "RAM Memory", listOf("ram", "memory", "র‍্যাম", "মেমোরি")),
            Triple("মাদারবোর্ড সার্কিট", "Circuit Board", listOf("circuit", "hardware", "সার্কিট", "হার্ডওয়্যার")),
            Triple("টেক স্টার্টআপ", "Tech Venture", listOf("tech startup", "টেক", "technology", "প্রযুক্তি"))
        )
        val kinds = listOf(
            AnimatedStickerKind.TECH_CHIP,
            AnimatedStickerKind.LAPTOP_CODE,
            AnimatedStickerKind.AI_ROBOT,
            AnimatedStickerKind.CLOUD_SERVER,
            AnimatedStickerKind.DRONE_TECH,
            AnimatedStickerKind.WIFI_5G,
            AnimatedStickerKind.CYBER_HACK,
            AnimatedStickerKind.SATELLITE
        )
        val palettes = listOf(
            0xFF06B6D4L to 0xFF38BDF8L,
            0xFF8B5CF6L to 0xFF06B6D4L,
            0xFF2563EBL to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFFE11D48L to 0xFF06B6D4L
        )
        val modes = listOf("Core" to "কোর", "Pro" to "প্রো", "Lab" to "ল্যাব", "Alert" to "অ্যালার্ট", "Pulse" to "পালস")

        val extra = buildList {
            topics.forEachIndexed { i, (bn, en, kws) ->
                modes.forEachIndexed { m, (mEn, mBn) ->
                    val num = i * 5 + m + 1
                    val pal = palettes[(i + m) % palettes.size]
                    val kind = kinds[(i + m) % kinds.size]
                    add(
                        sEntry(
                            id = "tech_x_$num",
                            title = "$en $mEn",
                            bnTitle = "$bn $mBn",
                            category = StickerCategory.TECH_MONEY,
                            baseKind = kind,
                            emblem = "TECH-$num",
                            primaryArgb = pal.first,
                            accentArgb = pal.second,
                            sceneBgTheme = if (m % 2 == 0) "BG_TECH_CIRCUIT" else "BG_AI_MATRIX",
                            keywords = kws + listOf("tech", "technology", "প্রযুক্তি", "টেক", en.lowercase())
                        )
                    )
                }
            }
        }
        raw + extra // 20 + 200 = 220 entries
    }
}
