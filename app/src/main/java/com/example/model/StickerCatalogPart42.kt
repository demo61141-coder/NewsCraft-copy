package com.example.model

/**
 * 3,222 "নিউজ রাজনীতি" (News Politics 2D) Pastel Flat-Vector Editorial Elements:
 * - 6 Light Pastel Animated Stage Backdrops (framed rounded card & warm cream editorial modes)
 * - 16 Curated Hero Political 2D Vector Animations
 * - 100 Politics, Rally, Election, Sovereignty, Diplomacy, Border, Parliament & History Seeds
 *   × 32 Curated Editorial Palette & Motion Variants = 3,200
 */
object StickerCatalogPart42 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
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

    internal val heroBackdrops: List<StickerCatalogEntry> = listOf(
        bgEntry(
            id = "p42_bg_pol_pastel_sky_stage",
            title = "Pastel Sky Political Stage",
            bnTitle = "প্যাস্টেল আকাশ রাজনৈতিক স্টেজ",
            baseKind = AnimatedStickerKind.POL_RALLY_PODIUM_CROWD,
            themeId = "BG_POL_PASTEL_SKY_STAGE",
            primaryArgb = 0xFFDCEBFFL,
            accentArgb = 0xFF16A34AL,
            keywords = listOf("pastel sky stage", "political backdrop", "রাজনীতি স্টেজ", "প্যাস্টেল ব্যাকগ্রাউন্ড")
        ),
        bgEntry(
            id = "p42_bg_pol_cream_editorial_stage",
            title = "Cream Flat Editorial Stage",
            bnTitle = "ক্রিম এডিটোরিয়াল স্টেজ",
            baseKind = AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF,
            themeId = "BG_POL_CREAM_EDITORIAL_STAGE",
            primaryArgb = 0xFFFDFBF5L,
            accentArgb = 0xFF0F766EL,
            keywords = listOf("cream editorial stage", "flat vector bg", "ক্রিম স্টেজ", "সংবাদ বিশ্লেষণ স্টেজ")
        ),
        bgEntry(
            id = "p42_bg_pol_rose_alert_stage",
            title = "Rose Alert Political Stage",
            bnTitle = "রোজ সতর্কতা স্টেজ",
            baseKind = AnimatedStickerKind.POL_WATCHING_EYES_DOME,
            themeId = "BG_POL_ROSE_ALERT_STAGE",
            primaryArgb = 0xFFFEE2E5L,
            accentArgb = 0xFFE11D48L,
            keywords = listOf("rose alert stage", "political warning bg", "সতর্কতা স্টেজ", "রোজ প্যাস্টেল")
        ),
        bgEntry(
            id = "p42_bg_pol_amber_summit_stage",
            title = "Amber Dais Summit Stage",
            bnTitle = "অ্যাম্বার সম্মেলন স্টেজ",
            baseKind = AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF,
            themeId = "BG_POL_AMBER_SUMMIT_STAGE",
            primaryArgb = 0xFFFEEDD6L,
            accentArgb = 0xFFEA580CL,
            keywords = listOf("amber dais stage", "summit backdrop", "সম্মেলন স্টেজ", "অ্যাম্বার প্যাস্টেল")
        ),
        bgEntry(
            id = "p42_bg_pol_lavender_history_stage",
            title = "Lavender History Stage",
            bnTitle = "ল্যাভেন্ডার ইতিহাস স্টেজ",
            baseKind = AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP,
            themeId = "BG_POL_LAVENDER_HISTORY_STAGE",
            primaryArgb = 0xFFE5DFFFL,
            accentArgb = 0xFF6366F1L,
            keywords = listOf("lavender history stage", "diplomacy bg", "ল্যাভেন্ডার স্টেজ", "কূটনীতি স্টেজ")
        ),
        bgEntry(
            id = "p42_bg_pol_mint_unity_stage",
            title = "Mint Unity Flag Stage",
            bnTitle = "মিন্ট ঐক্য স্টেজ",
            baseKind = AnimatedStickerKind.POL_UNITY_LINEUP_BANNER,
            themeId = "BG_POL_MINT_UNITY_STAGE",
            primaryArgb = 0xFFD8F7E8L,
            accentArgb = 0xFF16A34AL,
            keywords = listOf("mint unity stage", "sovereignty bg", "ঐক্য স্টেজ", "মিন্ট প্যাস্টেল")
        )
    )

    internal val heroStickers: List<StickerCatalogEntry> = listOf(
        sEntry("p42_hero_rally_podium", "Political Rally Podium", "জনসভা মঞ্চ ও পতাকা মিছিল", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "RALLY", 0xFF16A34AL, 0xFF2563EBL, StickerMotion.BOUNCE, "BG_POL_PASTEL_SKY_STAGE", listOf("জনসভা", "মহাসমাবেশ", "দলের বার্তা", "রাজনৈতিক সমাবেশ", "rally podium")),
        sEntry("p42_hero_map_block", "Sovereignty Map Block", "মানচিত্র ও হস্তক্ষেপ প্রতিরোধ", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK, "STOP", 0xFF16A34AL, 0xFFDC2626L, StickerMotion.PULSE, "BG_POL_MINT_UNITY_STAGE", listOf("অভ্যন্তরীণ ইস্যু", "নাক গলানো", "হস্তক্ষেপ বন্ধ", "sovereignty block")),
        sEntry("p42_hero_signpost_cut", "Signpost Target & Cut", "সাইনপোস্ট টার্গেট ও বিচ্ছেদ", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT, "CUT", 0xFF2563EBL, 0xFFDC2626L, StickerMotion.POP_SPRING, "BG_POL_PASTEL_SKY_STAGE", listOf("তাবেদারি", "সরাসরি টার্গেট", "সম্পর্ক ছিন্ন", "signpost target")),
        sEntry("p42_hero_diplomacy_ship", "Diplomatic Envoy & Ship", "কূটনৈতিক সফর ও চুক্তি জাহাজ", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "TRIP", 0xFF6366F1L, 0xFF38BDF8L, StickerMotion.FLY_ACROSS, "BG_POL_LAVENDER_HISTORY_STAGE", listOf("কূটনৈতিক সফর", "অ্যাসাইনমেন্ট সফর", "খাদ্য নিরাপত্তা চুক্তি", "diplomatic visit")),
        sEntry("p42_hero_border_drone", "Border Drone Swarm", "সীমান্তে ড্রোন ও সতর্কতা", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF, "UAV", 0xFF15803DL, 0xFFDC2626L, StickerMotion.FLY_ACROSS, "BG_POL_CREAM_EDITORIAL_STAGE", listOf("সামরিক হুমকি", "সীমান্ত মহড়া", "অনুপ্রবেশ ড্রোন", "border drone swarm")),
        sEntry("p42_hero_election_faceoff", "Election Faction Faceoff", "নির্বাচনী মুখোমুখি ও ব্যালট", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "VOTE", 0xFFEA580CL, 0xFF16A34AL, StickerMotion.SHAKE, "BG_POL_AMBER_SUMMIT_STAGE", listOf("সামনের নির্বাচন", "রাজনৈতিক মেরুকরণ", "দুই শিবির", "election standoff")),
        sEntry("p42_hero_two_path_v", "Two-Path Political Fork", "দুই ধারার রাজনীতি ভি-চক্র", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_TWO_PATH_V_FORK, "2WAY", 0xFF2563EBL, 0xFF16A34AL, StickerMotion.POP_SPRING, "BG_POL_PASTEL_SKY_STAGE", listOf("রাজনীতি দুইটা", "দুই ধারা", "দালালির রাজনীতি", "লড়াইয়ের রাজনীতি")),
        sEntry("p42_hero_unity_lineup", "National Unity Lineup", "বিরোধী ঐক্য ও মেসেজ ক্লিয়ার", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "UNIT", 0xFF16A34AL, 0xFF0D9488L, StickerMotion.GLIDE_RISE, "BG_POL_MINT_UNITY_STAGE", listOf("বিরোধী দলগুলো", "জাতীয় ঐক্য", "মেসেজ ক্লিয়ার", "ঐক্যবদ্ধ অবস্থান")),
        sEntry("p42_hero_calendar_sunrise", "Historic Date Sunrise", "ঐতিহাসিক তারিখ ও সূর্যোদয়", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE, "DATE", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.POP_SPRING, "BG_POL_ROSE_ALERT_STAGE", listOf("৫ আগস্ট", "ঐতিহাসিক দিন", "নতুন অধ্যায়", "গণঅভ্যুত্থান তারিখ")),
        sEntry("p42_hero_memorial_candles", "Martyr Tribute Candles", "শহীদ স্মরণে মোমবাতি শ্রদ্ধা", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES, "MEMO", 0xFFD97706L, 0xFFFDE68AL, StickerMotion.FLOAT, "BG_POL_ROSE_ALERT_STAGE", listOf("শহীদ স্মরণ", "রক্তাক্ত পথ", "শ্রদ্ধাঞ্জলি ফ্রেম", "martyr tribute")),
        sEntry("p42_hero_watching_eyes", "Defiant Shield Dome", "চোখ রাঙানি ও সুরক্ষা বলয়", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_WATCHING_EYES_DOME, "DOME", 0xFF0D9488L, 0xFFDC2626L, StickerMotion.PULSE, "BG_POL_ROSE_ALERT_STAGE", listOf("চোখ রাঙানি", "ভয়ভীতি উপেক্ষা", "দেশরক্ষা ঢাল", "defiant dome")),
        sEntry("p42_hero_history_3cards", "3-Region History Stamp", "ইতিহাসের শিক্ষা দখল স্ট্যাম্প", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP, "HIST", 0xFFDC2626L, 0xFF334155L, StickerMotion.ZOOM_SLAM, "BG_POL_CREAM_EDITORIAL_STAGE", listOf("ইতিহাসের শিক্ষা", "দখল স্ট্যাম্প", "আঞ্চলিক ইতিহাস", "history lesson cards")),
        sEntry("p42_hero_tiger_roar", "Bengal Tiger Roar", "বাংলার বাঘ ও প্রতিরোধ গর্জন", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_TIGER_ROAR_VICTORY, "ROAR", 0xFFF97316L, 0xFFDC2626L, StickerMotion.BOUNCE, "BG_POL_CREAM_EDITORIAL_STAGE", listOf("বাঙাল বাঘ", "বাংলার বাঘ", "পাল্টা প্রতিরোধ", "bengal tiger roar")),
        sEntry("p42_hero_factory_launch", "Defense Factory Launch", "কারখানা উদ্বোধন ও ফিতা কাটা", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH, "OPEN", 0xFF15803DL, 0xFF3B82F6L, StickerMotion.POP_SPRING, "BG_POL_CREAM_EDITORIAL_STAGE", listOf("কারখানা উদ্বোধন", "ফিতা কাটা", "ড্রোন কারখানা", "factory launch")),
        sEntry("p42_hero_border_gates", "Blocked Border Gates", "দুই সীমান্ত গেট বন্ধ", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_BORDER_GATE_BLOCKED, "GATE", 0xFF475569L, 0xFFDC2626L, StickerMotion.SHAKE, "BG_POL_ROSE_ALERT_STAGE", listOf("সীমান্ত গেট বন্ধ", "পালানোর জায়গা নেই", "এই দেশেই থাকবো", "blocked border gate")),
        sEntry("p42_hero_road_barrier", "Road Barrier & 2 Steps", "রাস্তা বন্ধ ও ২ করণীয় ধাপ", StickerCategory.POLITICAL_EXPLAINER_2D, AnimatedStickerKind.POL_ROAD_BARRIER_STEPS, "STEP", 0xFF15803DL, 0xFFDC2626L, StickerMotion.GLIDE_RISE, "BG_POL_CREAM_EDITORIAL_STAGE", listOf("দুটো কাজ", "করণীয় ধাপ", "কোন রাস্তা খোলা নেই", "road barrier steps"))
    )

    private val variants32: List<VariantSpec> = listOf(
        VariantSpec("pol_sky", "Pastel Sky", "আকাশি", 0xFF2563EBL, 0xFF16A34AL, StickerMotion.POP_SPRING),
        VariantSpec("pol_emerald", "Civic Emerald", "সবুজ", 0xFF16A34AL, 0xFF0D9488L, StickerMotion.FLOAT),
        VariantSpec("pol_cream", "Editorial Cream", "ক্রিম", 0xFF0F766EL, 0xFFD97706L, StickerMotion.PULSE),
        VariantSpec("pol_crimson", "Alert Crimson", "লাল", 0xFFE11D48L, 0xFFF97316L, StickerMotion.SHAKE),
        VariantSpec("pol_amber", "Summit Amber", "কমলা", 0xFFEA580CL, 0xFFF59E0BL, StickerMotion.BOUNCE),
        VariantSpec("pol_indigo", "Diplomat Indigo", "নীল", 0xFF4F46E5L, 0xFF38BDF8L, StickerMotion.GLIDE_RISE),
        VariantSpec("pol_teal", "Sovereign Teal", "টিল", 0xFF0D9488L, 0xFF16A34AL, StickerMotion.POP_SPRING),
        VariantSpec("pol_slate", "Briefing Slate", "স্লেট", 0xFF334155L, 0xFF2563EBL, StickerMotion.FLOAT),
        VariantSpec("pol_gold", "Tribute Gold", "সোনালি", 0xFFD97706L, 0xFFFDE68AL, StickerMotion.GLIDE_RISE),
        VariantSpec("pol_rose", "Blush Rose", "রোজ", 0xFFF43F5EL, 0xFFE11D48L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("pol_cobalt", "Ballot Cobalt", "কোবাল্ট", 0xFF1D4ED8L, 0xFF60A5FAL, StickerMotion.ZOOM_SLAM),
        VariantSpec("pol_forest", "Defense Forest", "গাঢ় সবুজ", 0xFF15803DL, 0xFFDC2626L, StickerMotion.FLY_ACROSS),
        VariantSpec("pol_violet", "History Violet", "বেগুনি", 0xFF7C3AEDL, 0xFFA78BFAL, StickerMotion.SWING_PENDULUM),
        VariantSpec("pol_coral", "Debate Coral", "কোরাল", 0xFFFB7185L, 0xFFF59E0BL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("pol_azure", "Press Azure", "অ্যাজিউর", 0xFF0284C7L, 0xFF34D399L, StickerMotion.PULSE),
        VariantSpec("pol_olive", "Guard Olive", "অলিভ", 0xFF4D7C0FL, 0xFFFBBF24L, StickerMotion.FLOAT),
        VariantSpec("pol_ruby", "Veto Ruby", "রুবি", 0xFFBE123CL, 0xFFFDA4AFL, StickerMotion.ZOOM_SLAM),
        VariantSpec("pol_jade", "Unity Jade", "জেড", 0xFF059669L, 0xFF6EE7B7L, StickerMotion.BOUNCE),
        VariantSpec("pol_ochre", "Archive Ochre", "গেরুয়া", 0xFFB45309L, 0xFFFDE68AL, StickerMotion.POP_SPRING),
        VariantSpec("pol_cyan", "Maritime Cyan", "সায়ান", 0xFF0891B2L, 0xFF38BDF8L, StickerMotion.FLY_ACROSS),
        VariantSpec("pol_purple", "Envoy Purple", "পার্পল", 0xFF6D28D9L, 0xFFC4B5FDL, StickerMotion.FLOAT),
        VariantSpec("pol_scarlet", "Stamp Scarlet", "স্কারলেট", 0xFFDC2626L, 0xFFFEF08AL, StickerMotion.SHAKE),
        VariantSpec("pol_mint", "Dawn Mint", "মিন্ট", 0xFF10B981L, 0xFF93C5FDL, StickerMotion.GLIDE_RISE),
        VariantSpec("pol_navy", "State Navy", "নেভি", 0xFF1E3A8AL, 0xFF22C55EL, StickerMotion.PULSE),
        VariantSpec("pol_bronze", "Podium Bronze", "ব্রোঞ্জ", 0xFF92400EL, 0xFFF59E0BL, StickerMotion.SWING_PENDULUM),
        VariantSpec("pol_lime", "Youth Lime", "লাইম", 0xFF65A30DL, 0xFF16A34AL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("pol_plum", "Senate Plum", "প্লাম", 0xFF86198FL, 0xFFF472B6L, StickerMotion.POP_SPRING),
        VariantSpec("pol_steel", "Border Steel", "স্টিল", 0xFF475569L, 0xFFEF4444L, StickerMotion.SPIN_ORBIT),
        VariantSpec("pol_sun", "Sunrise Yellow", "সূর্যোদয়", 0xFFEAB308L, 0xFFF97316L, StickerMotion.BOUNCE),
        VariantSpec("pol_ink", "Editorial Ink", "কালি", 0xFF0F172AL, 0xFF16A34AL, StickerMotion.FLOAT),
        VariantSpec("pol_orange", "Tiger Orange", "বাঘা কমলা", 0xFFF97316L, 0xFFDC2626L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("pol_lagoon", "Policy Lagoon", "লেগুন", 0xFF0F766EL, 0xFF38BDF8L, StickerMotion.SPIN_ORBIT)
    )

    private val seeds100: List<SeedSpec> = listOf(
        // Rallies, Speeches & Leadership (1..20)
        SeedSpec("rally_stage", "Grand Rally Stage", "মহাসমাবেশ মঞ্চ", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "RAL", "BG_POL_PASTEL_SKY_STAGE", listOf("grand rally stage", "রাজনৈতিক জনসভা")),
        SeedSpec("leader_msg", "Party Message Pill", "দলের প্রধান বার্তা", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "MSG", "BG_POL_MINT_UNITY_STAGE", listOf("party message", "দলের অবস্থান")),
        SeedSpec("youth_wing", "Student Wing March", "ছাত্র সংগঠন মিছিল", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "YTH", "BG_POL_PASTEL_SKY_STAGE", listOf("student wing", "ছাত্র সমাবেশ")),
        SeedSpec("public_mandate", "Public Mandate Crowd", "জনসমর্থন ঢল", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "PPL", "BG_POL_MINT_UNITY_STAGE", listOf("public mandate", "জনতার ঢল")),
        SeedSpec("press_note_pol", "Party Press Note", "দলীয় সংবাদ বিবৃতি", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "PRS", "BG_POL_PASTEL_SKY_STAGE", listOf("party statement", "দলীয় বিবৃতি")),
        SeedSpec("counter_speech", "Counter Rhetoric", "পাল্টা রাজনৈতিক জবাব", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "RPL", "BG_POL_AMBER_SUMMIT_STAGE", listOf("counter speech", "পাল্টা জবাব")),
        SeedSpec("grassroots", "District Unit Rally", "জেলা পর্যায়ের সভা", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "DST", "BG_POL_PASTEL_SKY_STAGE", listOf("district rally", "জেলা সমাবেশ")),
        SeedSpec("policy_address", "National Policy Talk", "জাতীয় নীতিনির্ধারণ", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "PLC", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("policy address", "নীতি ভাষণ")),
        SeedSpec("women_rally", "Citizens Rights March", "নাগরিক অধিকার মিছিল", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "RGT", "BG_POL_MINT_UNITY_STAGE", listOf("rights march", "অধিকার মিছিল")),
        SeedSpec("chair_quote", "Leadership Quote Card", "শীর্ষ নেতার বক্তব্য", AnimatedStickerKind.POL_RALLY_PODIUM_CROWD, "QTE", "BG_POL_PASTEL_SKY_STAGE", listOf("leader quote", "নেতার উক্তি")),
        SeedSpec("unity_podium", "Joint Coalition Stage", "যৌথ জোট মঞ্চ", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "JNT", "BG_POL_MINT_UNITY_STAGE", listOf("joint coalition", "যৌথ জোট")),
        SeedSpec("opp_confidence", "Opposition Consensus", "বিরোধী দলীয় ঐকমত্য", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "CNS", "BG_POL_MINT_UNITY_STAGE", listOf("opposition unity", "ঐকমত্য")),
        SeedSpec("clear_signal", "Clear Verdict Banner", "স্পষ্ট রাজনৈতিক সংকেত", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "CLR", "BG_POL_MINT_UNITY_STAGE", listOf("clear message", "স্পষ্ট বার্তা")),
        SeedSpec("all_party_meet", "All-Party Dialogue", "সর্বদলীয় সংলাপ", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "DLG", "BG_POL_AMBER_SUMMIT_STAGE", listOf("all party talk", "সর্বদলীয় সংলাপ")),
        SeedSpec("youth_pledge", "Youth Unity Oath", "তরুণদের ঐক্য শপথ", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "OTH", "BG_POL_MINT_UNITY_STAGE", listOf("youth pledge", "ঐক্যের শপথ")),
        SeedSpec("peace_citizens", "Peaceful Citizens", "শান্তিপ্রিয় জনগণ", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "PCE", "BG_POL_PASTEL_SKY_STAGE", listOf("peaceful citizens", "শান্তিপ্রিয় মানুষ")),
        SeedSpec("protest_stand", "Civic Protest Stand", "নাগরিক প্রতিবাদ", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "PRT", "BG_POL_ROSE_ALERT_STAGE", listOf("civic protest", "প্রতিবাদ অবস্থান")),
        SeedSpec("flag_bearers", "Flag Bearers Row", "পতাকাবাহী ঐক্য", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "FLG", "BG_POL_MINT_UNITY_STAGE", listOf("flag bearers", "স্বাধীনতার পতাকা")),
        SeedSpec("coalition_link", "Alliance Chain Link", "জোটের সেতুবন্ধন", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "LNK", "BG_POL_MINT_UNITY_STAGE", listOf("alliance link", "রাজনৈতিক জোট")),
        SeedSpec("national_call", "Call For Solidarity", "সংহতির আহ্বান", AnimatedStickerKind.POL_UNITY_LINEUP_BANNER, "SLD", "BG_POL_MINT_UNITY_STAGE", listOf("national solidarity", "জাতীয় সংহতি")),

        // Sovereignty, Maps & Diplomacy (21..45)
        SeedSpec("internal_affair", "Internal Affairs Line", "অভ্যন্তরীণ বিষয়", AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK, "INT", "BG_POL_MINT_UNITY_STAGE", listOf("internal affairs", "দেশের ভেতরের বিষয়")),
        SeedSpec("no_meddling", "No Meddling Symbol", "অনধিকার হস্তক্ষেপ বন্ধ", AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK, "NO!", "BG_POL_ROSE_ALERT_STAGE", listOf("stop meddling", "হস্তক্ষেপ মানবো না")),
        SeedSpec("plot_foiled", "Conspiracy Blocked", "ষড়যন্ত্র নস্যাৎ", AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK, "BLK", "BG_POL_ROSE_ALERT_STAGE", listOf("plot foiled", "ষড়যন্ত্র রুখে")),
        SeedSpec("border_integrity", "Territorial Integrity", "ভৌগোলিক অখণ্ডতা", AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK, "MAP", "BG_POL_MINT_UNITY_STAGE", listOf("territorial integrity", "ভৌগোলিক অখণ্ডতা")),
        SeedSpec("red_line_map", "Diplomatic Red Line", "কূটনৈতিক রেড লাইন", AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK, "RED", "BG_POL_ROSE_ALERT_STAGE", listOf("diplomatic redline", "সীমা লঙ্ঘন")),
        SeedSpec("target_shift", "Strategic Focus Shift", "কৌশলগত লক্ষ্য বদল", AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT, "TGT", "BG_POL_PASTEL_SKY_STAGE", listOf("focus shift", "লক্ষ্য পরিবর্তন")),
        SeedSpec("cut_servitude", "End Dependency Cut", "নির্ভরশীলতা ত্যাগ", AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT, "END", "BG_POL_PASTEL_SKY_STAGE", listOf("end servitude", "গোলামির জিঞ্জির")),
        SeedSpec("reject_proxy", "Reject Proxy Politics", "প্রক্সি রাজনীতি বর্জন", AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT, "PRX", "BG_POL_ROSE_ALERT_STAGE", listOf("proxy politics", "প্রক্সি রাজনীতি")),
        SeedSpec("sign_crossroad", "Policy Crossroads", "নীতির মোড় পরিবর্তন", AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT, "XRD", "BG_POL_PASTEL_SKY_STAGE", listOf("policy crossroad", "রাজনৈতিক মোড়")),
        SeedSpec("new_doctrine", "Independent Foreign Line", "স্বাধীন পররাষ্ট্রনীতি", AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT, "FPN", "BG_POL_MINT_UNITY_STAGE", listOf("foreign policy", "স্বাধীন পররাষ্ট্রনীতি")),
        SeedSpec("envoy_flight", "Special Envoy Flight", "বিশেষ দূতের সফর", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "FLY", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("envoy flight", "বিশেষ সফর")),
        SeedSpec("food_pact", "Food Security Pact", "খাদ্য নিরাপত্তা সমঝোতা", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "FOD", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("food security pact", "খাদ্য চুক্তি")),
        SeedSpec("sea_link", "Direct Maritime Link", "সরাসরি সমুদ্র যোগাযোগ", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "SEA", "BG_POL_PASTEL_SKY_STAGE", listOf("maritime link", "জাহাজ চলাচল")),
        SeedSpec("briefcase_deal", "Strategic Assignment", "কৌশলগত অ্যাসাইনমেন্ট", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "ASN", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("strategic assignment", "বিশেষ মিশন")),
        SeedSpec("south_asia_tie", "South Asia Outreach", "দক্ষিণ এশিয়া সংযোগ", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "SAS", "BG_POL_AMBER_SUMMIT_STAGE", listOf("south asia friends", "দক্ষিণ এশিয়ার বন্ধু")),
        SeedSpec("global_allies", "Global Friends Handshake", "আন্তর্জাতিক মিত্রতা", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "GLB", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("global allies", "সারা পৃথিবীর বন্ধু")),
        SeedSpec("trade_stamp", "Bilateral Trade Stamp", "দ্বিপাক্ষিক বাণিজ্য চুক্তি", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "TRD", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("bilateral trade pact", "বাণিজ্য সমঝোতা")),
        SeedSpec("port_arrival", "Cargo Port Arrival", "বন্দরে পণ্য আগমন", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "PRT", "BG_POL_PASTEL_SKY_STAGE", listOf("port arrival", "সমুদ্রবন্দর চুক্তি")),
        SeedSpec("counter_move", "Diplomatic Counter", "কূটনৈতিক পাল্টা চাল", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "CNT", "BG_POL_AMBER_SUMMIT_STAGE", listOf("diplomatic counter", "কূটনৈতিক চাল")),
        SeedSpec("embassy_talk", "Embassy Level Talk", "দূতাবাস পর্যায়ের বৈঠক", AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP, "EMB", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("embassy talk", "উচ্চপর্যায়ের বৈঠক")),
        SeedSpec("homeland_dome", "Homeland Shield Dome", "স্বদেশ সুরক্ষা ঢাল", AnimatedStickerKind.POL_WATCHING_EYES_DOME, "SHD", "BG_POL_MINT_UNITY_STAGE", listOf("homeland shield", "দেশের সুরক্ষা")),
        SeedSpec("defy_glare", "Defying Hostile Glare", "হুমকি উপেক্ষা", AnimatedStickerKind.POL_WATCHING_EYES_DOME, "DFY", "BG_POL_ROSE_ALERT_STAGE", listOf("hostile glare", "চোখ রাঙানো")),
        SeedSpec("stay_strong", "Stand Firm At Home", "অবিচল অবস্থান", AnimatedStickerKind.POL_WATCHING_EYES_DOME, "FRM", "BG_POL_MINT_UNITY_STAGE", listOf("stand firm", "মাথা নত নয়")),
        SeedSpec("fear_tactic", "Intimidation Rejected", "ভীতি প্রদর্শন ব্যর্থ", AnimatedStickerKind.POL_WATCHING_EYES_DOME, "NOF", "BG_POL_ROSE_ALERT_STAGE", listOf("fear tactic", "ভয় দেখানো")),
        SeedSpec("civic_shelter", "Protecting Communities", "জনপদের নিরাপত্তা", AnimatedStickerKind.POL_WATCHING_EYES_DOME, "HME", "BG_POL_PASTEL_SKY_STAGE", listOf("protect homeland", "নিরাপদ স্বদেশ")),

        // Defense, Borders & Security (46..70)
        SeedSpec("air_intrusion", "Airspace Alert Arc", "আকাশসীমা সতর্কতা", AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF, "AIR", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("airspace intrusion", "আকাশসীমা লঙ্ঘন")),
        SeedSpec("drone_count", "Multi-Drone Track", "একাধিক ড্রোন শনাক্ত", AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF, "9DR", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("drone track", "ড্রোন শনাক্ত")),
        SeedSpec("border_drill", "Frontier Drill Watch", "সীমান্ত মহড়া পর্যবেক্ষণ", AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF, "DRL", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("border drill", "সীমান্তে মহড়া")),
        SeedSpec("hill_tension", "Hill Tract Alert", "পাহাড়ি অঞ্চলে উত্তেজনা", AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF, "HIL", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("hill tension", "পাহাড়ে অস্থিরতা")),
        SeedSpec("north_sector", "Northern Sector Line", "উত্তর সীমান্ত রেখা", AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF, "NTH", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("northern sector", "উত্তর সীমান্ত")),
        SeedSpec("factory_open", "Drone Plant Launch", "নতুন ড্রোন কারখানা", AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH, "FAC", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("drone plant", "প্রতিরক্ষা কারখানা")),
        SeedSpec("ribbon_cut", "Ribbon Cut Ceremony", "আনুষ্ঠানিক উদ্বোধন", AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH, "CUT", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("ribbon ceremony", "উদ্বোধনী অনুষ্ঠান")),
        SeedSpec("tech_transfer", "Defense Tech Transfer", "প্রযুক্তি হস্তান্তর", AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH, "TCH", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("tech transfer", "প্রতিরক্ষা প্রযুক্তি")),
        SeedSpec("local_uav", "Local UAV Assembly", "দেশীয় ইউএভি উৎপাদন", AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH, "UAV", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("local uav", "দেশীয় উৎপাদন")),
        SeedSpec("industrial_push", "Strategic Industry", "কৌশলগত শিল্পায়ন", AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH, "IND", "BG_POL_PASTEL_SKY_STAGE", listOf("strategic industry", "নতুন শিল্প")),
        SeedSpec("gate_west_east", "Dual Closed Borders", "দুই দিকের সীমান্ত বন্ধ", AnimatedStickerKind.POL_BORDER_GATE_BLOCKED, "2GT", "BG_POL_ROSE_ALERT_STAGE", listOf("closed borders", "সীমান্ত বন্ধ")),
        SeedSpec("no_exit_land", "No Escape Reality", "বিকল্প ঠিকানা নেই", AnimatedStickerKind.POL_BORDER_GATE_BLOCKED, "HOM", "BG_POL_ROSE_ALERT_STAGE", listOf("no escape", "কোথাও যাওয়ার নেই")),
        SeedSpec("fence_standoff", "Border Fence Alert", "কাঁটাতার ফটক সতর্কতা", AnimatedStickerKind.POL_BORDER_GATE_BLOCKED, "FNC", "BG_POL_ROSE_ALERT_STAGE", listOf("fence alert", "ফটক বন্ধ")),
        SeedSpec("exile_fear", "Exile Narrative", "দেশত্যাগ বিতর্ক", AnimatedStickerKind.POL_BORDER_GATE_BLOCKED, "EXL", "BG_POL_ROSE_ALERT_STAGE", listOf("exile debate", "ভয়ভীতি রাজনীতি")),
        SeedSpec("stay_root", "Rooted In Homeland", "মাটির টানে অবস্থান", AnimatedStickerKind.POL_BORDER_GATE_BLOCKED, "ROT", "BG_POL_MINT_UNITY_STAGE", listOf("rooted homeland", "নিজের দেশ")),
        SeedSpec("road_closed", "No Other Road Open", "বিকল্প রাস্তা বন্ধ", AnimatedStickerKind.POL_ROAD_BARRIER_STEPS, "BLK", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("no other road", "রাস্তা খোলা নেই")),
        SeedSpec("two_priorities", "Two Urgent Priorities", "দুটি জরুরি কাজ", AnimatedStickerKind.POL_ROAD_BARRIER_STEPS, "1-2", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("two urgent tasks", "দুটি প্রধান কাজ")),
        SeedSpec("youth_training", "Youth Preparedness", "তরুণদের প্রশিক্ষণ", AnimatedStickerKind.POL_ROAD_BARRIER_STEPS, "TRN", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("youth training", "তরুণদের ট্রেনিং")),
        SeedSpec("self_ready", "Self-Reliance Plan", "আত্মনির্ভর প্রস্তুতি", AnimatedStickerKind.POL_ROAD_BARRIER_STEPS, "RDY", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("self reliance", "নিজেদের প্রস্তুত")),
        SeedSpec("checkpoint_bar", "Security Boom Gate", "নিরাপত্তা ব্যারিয়ার", AnimatedStickerKind.POL_ROAD_BARRIER_STEPS, "CHK", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("boom barrier", "চেকপয়েন্ট ব্যারিয়ার")),
        SeedSpec("tiger_stand", "Bengal Tiger Courage", "বাংলার বাঘের সাহস", AnimatedStickerKind.POL_TIGER_ROAR_VICTORY, "TGR", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("tiger courage", "সাহসী প্রতিরোধ")),
        SeedSpec("tiger_history", "Historic Resistance", "ঐতিহাসিক প্রতিরোধ", AnimatedStickerKind.POL_TIGER_ROAR_VICTORY, "RES", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("historic resistance", "প্রতিরোধের ইতিহাস")),
        SeedSpec("roar_warning", "Deterrent Roar", "প্রতিরোধ গর্জন", AnimatedStickerKind.POL_TIGER_ROAR_VICTORY, "WRN", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("deterrent roar", "কড়া হুঁশিয়ারি")),
        SeedSpec("dhaka_defense", "Defending The Capital", "রাজধানী রক্ষা", AnimatedStickerKind.POL_TIGER_ROAR_VICTORY, "DHK", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("capital defense", "ঢাকা রক্ষা")),
        SeedSpec("fierce_spirit", "Unbroken Spirit", "অদম্য মনোবল", AnimatedStickerKind.POL_TIGER_ROAR_VICTORY, "SPR", "BG_POL_AMBER_SUMMIT_STAGE", listOf("unbroken spirit", "অদম্য সাহস")),

        // Elections, Polarization & Two-Path Choices (71..85)
        SeedSpec("upcoming_poll", "Upcoming Election", "আসন্ন জাতীয় নির্বাচন", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "ELC", "BG_POL_AMBER_SUMMIT_STAGE", listOf("upcoming election", "আসন্ন নির্বাচন")),
        SeedSpec("ballot_politics", "Ballot Box Strategy", "ভোটের মাঠের হিসাব", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "BLT", "BG_POL_AMBER_SUMMIT_STAGE", listOf("ballot strategy", "ভোটের রাজনীতি")),
        SeedSpec("ruling_vs_opp", "Two Factions Clash", "দুই পক্ষের টানাপোড়েন", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "VS", "BG_POL_AMBER_SUMMIT_STAGE", listOf("factions clash", "রাজনৈতিক উত্তেজনা")),
        SeedSpec("war_rhetoric", "Election Rhetoric", "নির্বাচনী উত্তাপ", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "HOT", "BG_POL_ROSE_ALERT_STAGE", listOf("election rhetoric", "নির্বাচনী প্রচারণা")),
        SeedSpec("cabinet_talk", "Ministerial Remarks", "মন্ত্রীদের মন্তব্য", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "MIN", "BG_POL_AMBER_SUMMIT_STAGE", listOf("minister remarks", "দখলের আলাপ")),
        SeedSpec("poll_card", "Constituency Battle", "আসনভিত্তিক লড়াই", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "SET", "BG_POL_AMBER_SUMMIT_STAGE", listOf("seat battle", "আসনের লড়াই")),
        SeedSpec("manifesto_clash", "Agenda Faceoff", "ইশতেহার বিতর্ক", AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF, "AGD", "BG_POL_PASTEL_SKY_STAGE", listOf("agenda faceoff", "নীতির লড়াই")),
        SeedSpec("two_camps", "Binary Politics V", "দ্বিমেরু রাজনীতি", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "2CP", "BG_POL_PASTEL_SKY_STAGE", listOf("binary politics", "দ্বিমেরু ধারা")),
        SeedSpec("chain_or_flag", "Chain vs Flag Choice", "শিকল বনাম পতাকা", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "C|F", "BG_POL_MINT_UNITY_STAGE", listOf("chain or flag", "জিঞ্জির বনাম পতাকা")),
        SeedSpec("voter_choice", "Decisive Fork Road", "সিদ্ধান্তের সন্ধিক্ষণ", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "FRK", "BG_POL_PASTEL_SKY_STAGE", listOf("decisive fork", "সিদ্ধান্তের সময়")),
        SeedSpec("ideology_split", "Ideological Divide", "আদর্শিক বিভাজন", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "IDL", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("ideology divide", "আদর্শের পার্থক্য")),
        SeedSpec("history_question", "Which Side Question", "ইতিহাসের প্রশ্ন", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "WHY", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("which side history", "ইতিহাস মনে রাখবে")),
        SeedSpec("path_freedom", "Sovereign Path", "স্বাধীনতার পথ", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "FRD", "BG_POL_MINT_UNITY_STAGE", listOf("sovereign path", "মুক্তির পথ")),
        SeedSpec("path_reform", "Reform vs Status Quo", "সংস্কার বনাম স্থিতাবস্থা", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "RFM", "BG_POL_PASTEL_SKY_STAGE", listOf("reform vs old", "সংস্কারের ধারা")),
        SeedSpec("party_compare", "Political Contrast", "রাজনৈতিক তুলনা", AnimatedStickerKind.POL_TWO_PATH_V_FORK, "CMP", "BG_POL_PASTEL_SKY_STAGE", listOf("political contrast", "ধারার তুলনা")),

        // Historic Dates, Memorials & Case Studies (86..100)
        SeedSpec("date_aug5", "August 5 Milestone", "৫ আগস্ট মাইলফলক", AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE, "AUG5", "BG_POL_ROSE_ALERT_STAGE", listOf("august 5 milestone", "আগস্ট অভ্যুত্থান")),
        SeedSpec("date_new_dawn", "New Political Dawn", "নতুন ভোরের সূর্যোদয়", AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE, "DAWN", "BG_POL_AMBER_SUMMIT_STAGE", listOf("new political dawn", "নতুন সকাল")),
        SeedSpec("date_anniv", "Historic Anniversary", "ঐতিহাসিক বার্ষিকী", AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE, "ANNV", "BG_POL_ROSE_ALERT_STAGE", listOf("historic anniversary", "স্মরণীয় তারিখ")),
        SeedSpec("date_dec16", "Victory Day Calendar", "বিজয় দিবসের তারিখ", AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE, "DEC", "BG_POL_MINT_UNITY_STAGE", listOf("victory calendar", "বিজয় দিবস")),
        SeedSpec("date_feb21", "Language Day Mark", "ভাষা দিবসের স্মরণ", AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE, "FEB", "BG_POL_ROSE_ALERT_STAGE", listOf("language day mark", "একুশে ফেব্রুয়ারি")),
        SeedSpec("mem_frame", "Portrait Tribute Box", "প্রতিকৃতি শ্রদ্ধা ফ্রেম", AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES, "TRB", "BG_POL_ROSE_ALERT_STAGE", listOf("portrait tribute", "শ্রদ্ধাঞ্জলি")),
        SeedSpec("mem_vigil", "Candlelight Vigil", "মোমবাতি প্রজ্বালন", AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES, "VGL", "BG_POL_ROSE_ALERT_STAGE", listOf("candlelight vigil", "মোমবাতি মিছিল")),
        SeedSpec("mem_sacrifice", "Blood & Sacrifice", "আত্মত্যাগের ইতিহাস", AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES, "SAC", "BG_POL_ROSE_ALERT_STAGE", listOf("supreme sacrifice", "রক্তের ঋণ")),
        SeedSpec("mem_heroes", "Remembering Heroes", "বীর সন্তানদের স্মরণ", AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES, "HRO", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("remember heroes", "শহীদদের স্মরণ")),
        SeedSpec("mem_ribbon", "Mourning Sash Card", "কালো ব্যাজ শোক কার্ড", AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES, "MRN", "BG_POL_ROSE_ALERT_STAGE", listOf("mourning badge", "শোক দিবস")),
        SeedSpec("hist_3case", "3 Regional Lessons", "আঞ্চলিক ৩ শিক্ষা", AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP, "3CS", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("regional lessons", "ইতিহাসের তিন অধ্যায়")),
        SeedSpec("hist_trust", "Broken Trust Lesson", "অবিশ্বাসের ইতিহাস", AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP, "TRS", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("broken trust", "বিশ্বাসের শিক্ষা")),
        SeedSpec("hist_stamp_red", "Case Study Stamped", "কেস স্টাডি স্ট্যাম্প", AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP, "STM", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("case study stamp", "ঐতিহাসিক প্রমাণ")),
        SeedSpec("hist_bengal", "Chronicles Of Bengal", "বাংলার ইতিহাস পাতা", AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP, "BNG", "BG_POL_CREAM_EDITORIAL_STAGE", listOf("bengal history", "বাংলার ইতিহাস")),
        SeedSpec("hist_ancestors", "Ancestors Legacy", "পূর্বপুরুষের উত্তরাধিকার", AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP, "LGC", "BG_POL_LAVENDER_HISTORY_STAGE", listOf("ancestors legacy", "পূর্বপুরুষের লড়াই"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val out = ArrayList<StickerCatalogEntry>(heroBackdrops.size + heroStickers.size + seeds100.size * variants32.size)
        out.addAll(heroBackdrops)
        out.addAll(heroStickers)
        for (i in seeds100.indices) {
            val s = seeds100[i]
            for (j in variants32.indices) {
                val v = variants32[j]
                out.add(
                    sEntry(
                        id = "p42_pol_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = StickerCategory.POLITICAL_EXPLAINER_2D,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + listOf(v.key)
                    )
                )
            }
        }
        out
    }
}
