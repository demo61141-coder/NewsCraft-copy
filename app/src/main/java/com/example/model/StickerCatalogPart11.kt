package com.example.model

/**
 * Part 11 (110 Entries): Documentary Storytelling & Auto-Explainer Visual Pack
 * Adds tactical map routes, hourglass wait/delay cues, justice/investigation scales,
 * rejection/unidentified stamps, road/infrastructure construction, patriot flag salutes,
 * patrol & ambush radars, memorial tributes, viewer comment cards, and 6 Documentary Scene BGs.
 */
object StickerCatalogPart11 {
    val entries: List<StickerCatalogEntry> by lazy {
        val curated = listOf(
            // 10 Primary Documentary Hero Visuals
            sEntry("doc_map_route", "Border Route Map", "সীমান্ত ম্যাপ ও রুট", StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "MAP", 0xFF38BDF8, 0xFFE11D48, sceneBgTheme = "BG_MAP_TACTICAL", keywords = listOf("map", "route", "border", "location", "ম্যাপ", "মানচিত্র", "সীমান্ত", "এলাকা", "বান্দরবান", "রুমা")),
            sEntry("doc_hourglass_wait", "Hourglass Waiting Time", "সময় অপেক্ষা / বালিঘড়ি", StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "WAIT", 0xFFF59E0B, 0xFF38BDF8, sceneBgTheme = "BG_MOUNTAIN_NIGHT", keywords = listOf("hourglass", "waiting", "delay", "বালিঘড়ি", "অপেক্ষা", "দীর্ঘ সময়", "এখনো")),
            sEntry("doc_justice_scale", "Justice & Investigation", "ন্যায়বিচার ও তদন্ত", StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "JUSTICE", 0xFFFACC15, 0xFF38BDF8, sceneBgTheme = "BG_JUSTICE_SCALE", keywords = listOf("justice", "scale", "truth", "বিচার", "ন্যায়বিচার", "তদন্ত", "অধিকার", "সত্য")),
            sEntry("doc_reject_stamp", "Unresolved / Denied Mark", "জানা যায়নি / নাকচ", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "NO", 0xFFEF4444, 0xFFFFFFFF, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("denied", "unknown", "reject", "জানা যায়নি", "নাকচ", "বাতিল", "অজ্ঞাত", "বন্ধ")),
            sEntry("doc_road_excavator", "Road Construction Work", "সড়ক নির্মাণ প্রকল্প", StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAD_EXCAVATOR, "WORK", 0xFFF59E0B, 0xFF38BDF8, sceneBgTheme = "BG_HIGHWAY_CONVOY", keywords = listOf("excavator", "construction", "road work", "সড়ক নির্মাণ", "নির্মাণ", "প্রকল্প", "খনন")),
            sEntry("doc_summit_flag", "State Honor & Flag", "রাষ্ট্রীয় মর্যাদা ও পতাকা", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SUMMIT_FLAG, "HONOR", 0xFF10B981, 0xFFE11D48, sceneBgTheme = "BG_PATRIOT_SUMMIT", keywords = listOf("flag", "honor", "patriot", "পতাকা", "রাষ্ট্রীয় মর্যাদা", "শহীদ", "জাতীয় পতাকা")),
            sEntry("doc_soldier_patrol", "Tactical Patrol Force", "সশস্ত্র টহল ও অভিযান", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "PATROL", 0xFF22C55E, 0xFFFACC15, sceneBgTheme = "BG_AMBUSH_FOREST", keywords = listOf("patrol", "guard", "commandos", "টহল", "অভিযান", "সৈনিক", "কমান্ডো")),
            sEntry("doc_ambush_radar", "Ambush & Conflict Radar", "অতর্কিত হামলা ও রাডার", StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBUSH_RADAR, "RADAR", 0xFFEF4444, 0xFFFACC15, sceneBgTheme = "BG_AMBUSH_FOREST", keywords = listOf("ambush", "trap", "preplanned", "অতর্কিত", "পূর্বপরিকল্পিত", "ফাঁদ", "গোলাগুলি")),
            sEntry("doc_memorial_stars", "Martyr Tribute Memorial", "শ্রদ্ধা ও স্মরণ", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "TRIBUTE", 0xFFFACC15, 0xFFF59E0B, sceneBgTheme = "BG_MEMORIAL_GOLD", keywords = listOf("memorial", "tribute", "sacrifice", "আত্মত্যাগ", "শ্রদ্ধা", "স্মরণ", "মোমবাতি")),
            sEntry("doc_comment_engage", "Viewer Comment & Debate", "মতামত ও মন্তব্য", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "OPINION", 0xFF2563EB, 0xFFFACC15, sceneBgTheme = "BG_STUDIO_DESK", keywords = listOf("comment", "opinion", "question", "মতামত", "মন্তব্য", "প্রশ্ন", "জনমত")),

            // 6 New Documentary Scene Backdrops
            bgEntry("bgd_map_tactical", "Tactical Contour Map BG", "ট্যাকটিক্যাল ম্যাপ সিন", AnimatedStickerKind.MAP_PIN_ROUTE, "BG_MAP_TACTICAL", 0xFF0A1628, 0xFF38BDF8, listOf("map", "border", "সীমান্ত", "মানচিত্র")),
            bgEntry("bgd_mountain_night", "Hills Silhouette Dusk BG", "পাহাড়ি রাত সিন", AnimatedStickerKind.AMBUSH_RADAR, "BG_MOUNTAIN_NIGHT", 0xFF141838, 0xFF818CF8, listOf("hill", "mountain", "পাহাড়", "পার্বত্য")),
            bgEntry("bgd_highway_convoy", "Highway & Infra Sweep BG", "মহাসড়ক কনভয় সিন", AnimatedStickerKind.ROAD_EXCAVATOR, "BG_HIGHWAY_CONVOY", 0xFF161E34, 0xFFFACC15, listOf("highway", "convoy", "সড়ক", "মহাসড়ক")),
            bgEntry("bgd_justice_scale", "Law & Truth Stage BG", "আইন ও ন্যায়বিচার সিন", AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE", 0xFF142442, 0xFFFACC15, listOf("justice", "court", "বিচার", "আদালত")),
            bgEntry("bgd_patriot_summit", "Flag & Honor Dawn BG", "পতাকা ও সম্মান সিন", AnimatedStickerKind.SUMMIT_FLAG, "BG_PATRIOT_SUMMIT", 0xFF082E26, 0xFFE11D48, listOf("flag", "honor", "পতাকা", "রাষ্ট্রীয়")),
            bgEntry("bgd_ambush_forest", "Forest Patrol Alert BG", "বনাঞ্চল টহল সিন", AnimatedStickerKind.SOLDIER_PATROL, "BG_AMBUSH_FOREST", 0xFF0A2218, 0xFFEF4444, listOf("forest", "ambush", "বনাঞ্চল", "টহল"))
        ) // 16 curated items

        // 19 Documentary Sub-Themes x 5 Visual Styles = 95 -> we emit 94 to get exact 110 entries (16 + 94 = 110)
        val themes = listOf(
            DocTheme("সীমান্ত পাহারা", "Border Checkpoint", listOf("border", "checkpoint", "সীমান্ত", "চেকপোস্ট"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "BG_MAP_TACTICAL"),
            DocTheme("পাহাড়ি এলাকা", "Hill Tracts Zone", listOf("hills", "bandarban", "পাহাড়", "বান্দরবান", "উপজেলা"), StickerCategory.MILITARY_BORDER, AnimatedStickerKind.MAP_PIN_ROUTE, "BG_MOUNTAIN_NIGHT"),
            DocTheme("অপারেশন ও উদ্ধার", "Rescue Search Op", listOf("missing", "search", "নিখোঁজ", "সন্ধান", "উদ্ধার"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.SOLDIER_PATROL, "BG_AMBUSH_FOREST"),
            DocTheme("দীর্ঘ অপেক্ষা", "Long Delay Timer", listOf("delay", "waiting", "অপেক্ষা", "সময়", "বিলম্ব"), StickerCategory.TIME_EVENT, AnimatedStickerKind.HOURGLASS_SAND, "BG_TIME_VORTEX"),
            DocTheme("অমীমাংসিত রহস্য", "Mystery Unresolved", listOf("mystery", "unsolved", "রহস্য", "জানা যায়নি"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "BG_CRIME_SIREN"),
            DocTheme("অস্বীকার ও প্রতিবাদ", "Official Denial", listOf("deny", "rejected", "নাকচ", "বন্ধ", "অস্বীকার"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.STAMP_REJECT_X, "BG_CRIME_SIREN"),
            DocTheme("তদন্ত কমিটি", "Probe Commission", listOf("probe", "inquiry", "তদন্ত", "কমিটি", "রিপোর্ট"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            DocTheme("বিচার ও শাস্তি", "Court Verdict", listOf("verdict", "trial", "বিচার", "শাস্তি", "আইন"), StickerCategory.GOV_CARD, AnimatedStickerKind.JUSTICE_SCALE, "BG_JUSTICE_SCALE"),
            DocTheme("সড়ক উন্নয়ন", "Road Development", listOf("highway", "road project", "সড়ক নির্মাণ", "উন্নয়ন"), StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAD_EXCAVATOR, "BG_HIGHWAY_CONVOY"),
            DocTheme("সেতু ও অবকাঠামো", "Bridge Infrastructure", listOf("infra", "bridge", "অবকাঠামো", "নির্মাণ"), StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAD_EXCAVATOR, "BG_HIGHWAY_CONVOY"),
            DocTheme("রাষ্ট্রীয় সালাম", "State Tribute", listOf("salute", "honor", "রাষ্ট্রীয় মর্যাদা", "স্যালুট"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SUMMIT_FLAG, "BG_PATRIOT_SUMMIT"),
            DocTheme("মাতৃভূমি রক্ষা", "Homeland Defense", listOf("homeland", "patriot", "দেশ", "মাতৃভূমি", "পতাকা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SUMMIT_FLAG, "BG_PATRIOT_SUMMIT"),
            DocTheme("বিশেষ টহল দল", "Special Patrol Squad", listOf("squad", "patrol", "টহল", "অভিযান"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.SOLDIER_PATROL, "BG_AMBUSH_FOREST"),
            DocTheme("সশস্ত্র সতর্কতা", "Armed Ambush Alert", listOf("ambush", "firefight", "গোলাগুলি", "হামলা"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBUSH_RADAR, "BG_AMBUSH_FOREST"),
            DocTheme("অতর্কিত ফাঁদ", "Sudden Ambush Trap", listOf("trap", "attack", "অতর্কিত", "পূর্বপরিকল্পিত"), StickerCategory.WAR_FIGHT, AnimatedStickerKind.AMBUSH_RADAR, "BG_MOUNTAIN_NIGHT"),
            DocTheme("শোক ও শ্রদ্ধা", "Condolence Candle", listOf("condolence", "mourning", "শোক", "শ্রদ্ধা", "কান্না"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "BG_MEMORIAL_GOLD"),
            DocTheme("পরিবারের আহাজারি", "Family Grief Tribute", listOf("family grief", "স্বজন", "স্ত্রী", "সন্তান", "শোক"), StickerCategory.FAMILY_LIFE, AnimatedStickerKind.MEMORIAL_STARS, "BG_MEMORIAL_GOLD"),
            DocTheme("দর্শক মতামত", "Public Poll Question", listOf("poll", "question", "প্রশ্ন", "জনমত", "কমেন্ট"), StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.COMMENT_ENGAGE, "BG_STUDIO_DESK"),
            DocTheme("বিশ্লেষণ ডেস্ক", "Documentary Analysis", listOf("analysis", "explainer", "বিশ্লেষণ", "প্রতিবেদন"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "BG_STUDIO_DESK")
        )

        val styles = listOf("Doc" to "ডক", "Focus" to "ফোকাস", "Vector" to "ভেক্টর", "Reel" to "রিল", "Story" to "স্টোরি")
        val palettes = listOf(
            0xFF38BDF8L to 0xFFE11D48L,
            0xFFFACC15L to 0xFF38BDF8L,
            0xFF10B981L to 0xFFF59E0BL,
            0xFFEF4444L to 0xFFFFFFFFL,
            0xFF8B5CF6L to 0xFFFACC15L
        )

        val variants = buildList {
            themes.forEachIndexed { tIdx, th ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    if (size < 94) {
                        val num = tIdx * 5 + sIdx + 1
                        val pal = palettes[(tIdx + sIdx) % palettes.size]
                        add(
                            sEntry(
                                id = "doc_v_$num",
                                title = "${th.enTitle} $sEn",
                                bnTitle = "${th.bnTitle} $sBn",
                                category = th.cat,
                                baseKind = th.kind,
                                emblem = "DOC-$num",
                                primaryArgb = pal.first,
                                accentArgb = pal.second,
                                sceneBgTheme = th.bgTheme,
                                keywords = th.keywords
                            )
                        )
                    }
                }
            }
        }
        curated + variants // 16 + 94 = 110 entries -> total 2,330+
    }

    private data class DocTheme(
        val bnTitle: String,
        val enTitle: String,
        val keywords: List<String>,
        val cat: StickerCategory,
        val kind: AnimatedStickerKind,
        val bgTheme: String
    )
}
