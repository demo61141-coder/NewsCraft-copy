package com.example.model

/**
 * Part 12 (156 Entries): Informative Explainer, Tech/AI, Tutorial, Comparison & Documentary Motion Pack.
 * Designed after modern Canva/Space-AI/3-Website explainer reels with 4 dedicated motion backdrops.
 */
object StickerCatalogPart12 {
    private data class ExpTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bg: String
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val curated = listOf(
            // 12 Hero Explainer Primitives
            sEntry("exp_browser_search", "Browser Search Bar", "ওয়েবসাইট ও সার্চ বার", StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "WEB", 0xFF38BDF8, 0xFF2563EB, sceneBgTheme = "BG_GLASS_NAVY_RAYS", keywords = listOf("website", "browser", "search", "canva", "google", "url", "ওয়েবসাইট", "ব্রাউজার", "সার্চ", "লিংক", "ক্যানভা")),
            sEntry("exp_qr_card", "QR Digital Card", "কিউআর ডিজিটাল কার্ড", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "QR", 0xFF10B981, 0xFF38BDF8, sceneBgTheme = "BG_COSMOS_NEBULA", keywords = listOf("qr", "scan", "digital card", "business card", "কিউআর", "স্ক্যান", "ডিজিটাল কার্ড", "ভিজিটিং কার্ড")),
            sEntry("exp_checklist_pills", "Feature Checklist Bars", "বৈশিষ্ট্য ও চেকলিস্ট", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "LIST", 0xFF10B981, 0xFFF59E0B, sceneBgTheme = "BG_COSMOS_NEBULA", keywords = listOf("checklist", "features", "tips", "rules", "তালিকা", "চেকলিস্ট", "বৈশিষ্ট্য", "টিপস", "সুবিধা")),
            sEntry("exp_step_badge", "Step Number Counter", "ধাপ নম্বর ব্যাজ", StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "STEP", 0xFF2563EB, 0xFFFACC15, sceneBgTheme = "BG_GLASS_NAVY_RAYS", keywords = listOf("step", "number", "first", "second", "third", "ধাপ", "নম্বর", "পয়েন্ট", "প্রথম", "দ্বিতীয়")),
            sEntry("exp_matrix_counter", "LED Compute Matrix", "ডেটা ম্যাট্রিক্স কাউন্টার", StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "DATA", 0xFF10B981, 0xFF38BDF8, sceneBgTheme = "BG_DATA_MATRIX_DARK", keywords = listOf("gpu", "cpu", "matrix", "counter", "compute", "ম্যাট্রিক্স", "কাউন্টার", "সংখ্যা", "গ্রিড", "চিপ")),
            sEntry("exp_orbit_beam", "Orbit Solar Satellite", "স্পেস কক্ষপথ স্যাটেলাইট", StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "ORBIT", 0xFF38BDF8, 0xFFFACC15, sceneBgTheme = "BG_SPACE_ORBIT", keywords = listOf("orbit", "spacex", "nvidia", "space ai", "solar beam", "কক্ষপথ", "স্পেসএক্স", "এনভিডিয়া", "উপগ্রহ")),
            sEntry("exp_server_stream", "Data Center Rack", "সার্ভার ও ডেটা স্ট্রিম", StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "SERVER", 0xFF06B6D4, 0xFF22C55E, sceneBgTheme = "BG_DATA_MATRIX_DARK", keywords = listOf("server", "data center", "supercomputer", "processing", "সার্ভার", "ডেটা সেন্টার", "সুপারকম্পিউটার")),
            sEntry("exp_file_transfer", "Wireless File Share", "ফাইল ট্রান্সফার লিংক", StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "SHARE", 0xFF38BDF8, 0xFF10B981, sceneBgTheme = "BG_GLASS_NAVY_RAYS", keywords = listOf("transfer", "pairdrop", "airdrop", "upload", "download", "ট্রান্সফার", "ফাইল", "শেয়ার", "আপলোড")),
            sEntry("exp_image_resize", "Design Crop & Resize", "ডিজাইন ক্রপ ও রিসাইজ", StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "EDIT", 0xFFFACC15, 0xFF38BDF8, sceneBgTheme = "BG_COSMOS_NEBULA", keywords = listOf("resize", "crop", "edit", "iloveimg", "design", "template", "রিসাইজ", "ক্রপ", "ডিজাইন", "ফটো এডিট")),
            sEntry("exp_verify_stamp", "Verified & PDF Stamp", "ভেরিফায়েড ও পিডিএফ", StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "OK", 0xFF10B981, 0xFFFFFFFF, sceneBgTheme = "BG_GLASS_NAVY_RAYS", keywords = listOf("verified", "approved", "fcc", "pdf", "free", "safe", "ভেরিফায়েড", "অনুমোদিত", "পিডিএফ", "সঠিক", "ফ্রি")),
            sEntry("exp_compare_vs", "Myth vs Fact Compare", "সত্য বনাম মিথ্যা তুলনা", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "VS", 0xFFEF4444, 0xFF10B981, sceneBgTheme = "BG_SPACE_ORBIT", keywords = listOf("compare", "versus", "vs", "myth", "reality", "তুলনা", "পার্থক্য", "ভুল বনাম সঠিক", "সত্য", "মিথ্যা")),
            sEntry("exp_follow_pill", "Save & Follow CTA", "সেভ ও ফলো বাটন", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "SAVE", 0xFFE11D48, 0xFFFACC15, sceneBgTheme = "BG_COSMOS_NEBULA", keywords = listOf("save", "bookmark", "follow", "like", "share", "সেভ", "বুকমার্ক", "ফলো", "লাইক")),

            // 4 New Explainer Motion Backdrops
            bgEntry("bgd_cosmos_nebula", "Cosmos Nebula Glow BG", "কসমস নেবুলা ব্যাকগ্রাউন্ড", AnimatedStickerKind.CHECKLIST_PILLS, "BG_COSMOS_NEBULA", 0xFF1B1040, 0xFF06B6D4, listOf("nebula", "cosmos", "tutorial", "canva", "এক্সপ্লেইনার", "নেবুলা")),
            bgEntry("bgd_space_orbit", "Space Horizon Orbit BG", "মহাকাশ কক্ষপথ ব্যাকগ্রাউন্ড", AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT", 0xFF070C18, 0xFF38BDF8, listOf("space", "orbit", "stars", "মহাকাশ", "কক্ষপথ")),
            bgEntry("bgd_glass_navy_rays", "Glass Navy Studio Rays BG", "গ্লাস নেভি স্টুডিও ব্যাকগ্রাউন্ড", AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_GLASS_NAVY_RAYS", 0xFF09183B, 0xFF38BDF8, listOf("studio", "navy", "website", "স্টুডিও", "ওয়েবসাইট")),
            bgEntry("bgd_data_matrix_dark", "Dark Compute Matrix BG", "ডার্ক ডেটা ম্যাট্রিক্স ব্যাকগ্রাউন্ড", AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK", 0xFF050B14, 0xFF10B981, listOf("matrix", "server", "gpu", "ডেটা", "সার্ভার"))
        ) // 16 curated items

        val themes = listOf(
            ExpTheme("ওয়েব টুল সার্চ", "Web Tool Search", listOf("website", "tool", "google", "ওয়েবসাইট", "টুল", "লিংক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("ডিজিটাল মার্কেটিং কার্ড", "Digital Promo Card", listOf("digital", "card", "qr", "promo", "ডিজিটাল", "কার্ড", "কিউআর"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_COSMOS_NEBULA"),
            ExpTheme("স্মার্ট কন্টাক্ট স্ক্যান", "Smart Contact Scan", listOf("scan", "contact", "portfolio", "স্ক্যান", "যোগাযোগ", "তথ্য"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.QR_SCAN_CARD, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("গুরুত্বপূর্ণ বৈশিষ্ট্য", "Key Benefits List", listOf("benefits", "features", "points", "সুবিধা", "বৈশিষ্ট্য", "তালিকা"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_COSMOS_NEBULA"),
            ExpTheme("গাইডলাইন ও নিয়ম", "Step Rules Guide", listOf("guide", "rules", "method", "নিয়ম", "পদ্ধতি", "নির্দেশনা"), StickerCategory.GOV_CARD, AnimatedStickerKind.CHECKLIST_PILLS, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("ধাপ ১: শুরু করুন", "Step 01 Kickoff", listOf("step 1", "kickoff", "ধাপ ১", "প্রথম ধাপ", "শুরু করুন"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("ধাপ ২: বিস্তারিত", "Step 02 Breakdown", listOf("step 2", "breakdown", "ধাপ ২", "দ্বিতীয় ধাপ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_COSMOS_NEBULA"),
            ExpTheme("ধাপ ৩: ফলাফল", "Step 03 Result", listOf("step 3", "final result", "ধাপ ৩", "তৃতীয় ধাপ"), StickerCategory.TIME_EVENT, AnimatedStickerKind.STEP_NUMBER_BADGE, "BG_DATA_MATRIX_DARK"),
            ExpTheme("এআই কম্পিউট গ্রিড", "AI Compute Grid", listOf("ai", "gpu", "compute", "chip", "এআই", "চিপ", "প্রযুক্তি"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_DATA_MATRIX_DARK"),
            ExpTheme("পরিসংখ্যান ব্লক", "Stat Node Matrix", listOf("stats", "percent", "number", "পরিসংখ্যান", "সংখ্যা", "ডেটা"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("মহাকাশে এআই উপগ্রহ", "Orbital AI Node", listOf("space", "satellite", "orbit", "মহাকাশ", "উপগ্রহ", "কক্ষপথ"), StickerCategory.AIR_SKY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            ExpTheme("সৌরশক্তি সংযোগ", "Solar Power Beam", listOf("solar", "energy", "sun", "সৌর", "বিদ্যুৎ", "শক্তি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ORBIT_SATELLITE_BEAM, "BG_SPACE_ORBIT"),
            ExpTheme("ক্লাউড ডেটা সেন্টার", "Cloud Data Center", listOf("cloud", "data center", "server", "ক্লাউড", "ডেটা", "সার্ভার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_DATA_MATRIX_DARK"),
            ExpTheme("সুপারকম্পিউটার র‍্যাক", "Supercomputer Cluster", listOf("supercomputer", "processing", "prorack", "প্রসেসর", "সুপারকম্পিউটার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.SERVER_RACK_STREAM, "BG_SPACE_ORBIT"),
            ExpTheme("ডিভাইস ফাইল শেয়ার", "Device File Transfer", listOf("share", "transfer", "device", "শেয়ার", "ট্রান্সফার", "মোবাইল"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("ওয়্যারলেস আপলোড", "Wireless Cloud Sync", listOf("upload", "download", "sync", "আপলোড", "ডাউনলোড", "সংযোগ"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FILE_TRANSFER_LINK, "BG_COSMOS_NEBULA"),
            ExpTheme("গ্রাফিক্স ডিজাইন ফ্রেম", "Graphic Design Crop", listOf("design", "canva", "template", "ডিজাইন", "ক্যানভা", "টেমপ্লেট"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_COSMOS_NEBULA"),
            ExpTheme("ছবি রিসাইজ ও এডিট", "Image Resize Editor", listOf("photo", "crop", "resize", "ছবি", "এডিট", "রিসাইজ"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("অফিশিয়াল অনুমোদন", "Official Approval Seal", listOf("approved", "official", "license", "অনুমোদন", "ভেরিফায়েড"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("ফ্রি পিডিএফ ও ডকুমেন্ট", "Free PDF Verify", listOf("pdf", "document", "free", "পিডিএফ", "নথি", "ফ্রি", "বিনামূল্যে"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_DATA_MATRIX_DARK"),
            ExpTheme("ভ্রান্ত ধারণা বনাম সত্য", "Myth vs Reality Check", listOf("myth", "truth", "fact check", "সত্য", "মিথ্যা", "তুলনা", "গুজব"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_SPACE_ORBIT"),
            ExpTheme("সুবিধা ও অসুবিধা তুলনা", "Pros & Cons Compare", listOf("pros", "cons", "compare", "পার্থক্য", "ভালো বনাম মন্দ"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.PROS_COMPARISON_ROW, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("তথ্যচিত্র ব্রেকডাউন", "Doc Reel Summary", listOf("documentary", "explainer", "summary", "ডকুমেন্টারি", "ব্যাখ্যা", "উদাহরণ"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHECKLIST_PILLS, "BG_COSMOS_NEBULA"),
            ExpTheme("সংবাদ উৎস যাচাই", "Fact Verification Badge", listOf("fact", "evidence", "proof", "প্রমাণ", "যাচাই", "সঠিক"), StickerCategory.GOV_CARD, AnimatedStickerKind.VERIFY_APPROVAL_STAMP, "BG_DATA_MATRIX_DARK"),
            ExpTheme("ভিডিও সেভ ও ফলো", "Save & Follow Prompt", listOf("save", "follow", "subscribe", "সেভ", "ফলো", "সাবস্ক্রাইব"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL, "BG_COSMOS_NEBULA"),
            ExpTheme("ওয়েব রিসোর্স লিংক", "Useful Website Link", listOf("useful", "resource", "web", "ওয়েব", "রিসোর্স", "লিংক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.BROWSER_SEARCH_BAR, "BG_GLASS_NAVY_RAYS"),
            ExpTheme("প্রযুক্তি বিশ্লেষণ", "Tech Trend Explainer", listOf("trend", "innovation", "future", "উদ্ভাবন", "ভবিষ্যৎ", "আধুনিক"), StickerCategory.TECH_MONEY, AnimatedStickerKind.GRID_MATRIX_COUNTER, "BG_SPACE_ORBIT"),
            ExpTheme("ব্যাবসায়িক উপস্থাপনা", "Corporate Deck Slide", listOf("presentation", "slide", "pitch", "উপস্থাপনা", "স্লাইড", "ব্যবসা"), StickerCategory.BUSINESS_CORP, AnimatedStickerKind.IMAGE_RESIZE_FRAME, "BG_GLASS_NAVY_RAYS")
        ) // 28 themes * 5 styles = 140 variants -> 16 + 140 = 156 total entries!

        val styles = listOf("Explain" to "ব্যাখ্যা", "Pro" to "প্রো", "Infographic" to "গ্রাফিক্স", "Motion" to "মোশন", "Reel" to "রিল")
        val palettes = listOf(
            0xFF38BDF8L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFF8B5CF6L to 0xFFEC4899L,
            0xFF2563EBL to 0xFFFFFFFFL,
            0xFFF59E0BL to 0xFFEF4444L
        )

        val variants = buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    val num = tIdx * 5 + sIdx + 1
                    val pal = palettes[(tIdx + sIdx) % palettes.size]
                    add(
                        sEntry(
                            id = "exp_v_$num",
                            title = "${th.enTitle} $sEn",
                            bnTitle = "${th.bnTitle} $sBn",
                            category = th.cat,
                            baseKind = th.kind,
                            emblem = "EX-$num",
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
