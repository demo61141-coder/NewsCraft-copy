package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Defense Ministry, Military Hardware, Weapons & Border Clash Pack (Part 70):
 * Covers: "প্রতিরক্ষামন্ত্রী", "যুদ্ধ সরঞ্জাম", "অস্ত্র সরঞ্জাম",
 * "সীমান্তে দুই দেশের গোলাগুলি বাংলাদেশ বিএসএফ আহত", tanks, missiles, fighter jets,
 * warships, submarines, drones, radar, air defense, military drills & border patrols.
 */
internal object StickerCatalogPart70 {
    private val defenseBorderSeeds: List<SeedSpec> = listOf(
        // Border BGB-BSF & Two-Nation Firing Alerts
        SeedSpec("def_border_bgb_bsf_fire", "BGB-BSF Border Firing Alert", "সীমান্তে বিজিবি-বিএসএফ গোলাগুলি", AnimatedStickerKind.STORY_BORDER_CLASH_ALERT, "BDR", "BG_BREAKING_RED_DARK", listOf("সীমান্তে গোলাগুলি", "সীমান্তে গুলাগুলি", "দুই দেশের গোলাগুলি", "দুই দেশের গুলাগুলি", "বাংলাদেশ বিএসএফ", "বিএসএফ গুলি", "বিএসএফ আহত", "বিজিবি বিএসএফ", "বিজিবি সতর্কতা", "কাঁটাতার সীমান্ত", "border firing bgb bsf"), StickerCategory.MILITARY_BORDER),
        SeedSpec("def_border_flag_meeting", "Border Flag Meeting Talks", "সীমান্তে পতাকা বৈঠক ও প্রতিবাদ", AnimatedStickerKind.STORY_BORDER_CLASH_ALERT, "FLG", "BG_DEF_COMMAND_BUNKER", listOf("পতাকা বৈঠক", "কড়া প্রতিবাদ", "সীমান্ত চুক্তি", "সীমান্তে উত্তেজনা", "পুশ-ইন", "সীমান্ত অনুপ্রবেশ", "border flag meeting"), StickerCategory.MILITARY_BORDER),
        SeedSpec("def_myanmar_border_ops", "Arakan & Naf River Border", "নাফ নদী ও মিয়ানমার সীমান্ত", AnimatedStickerKind.STORY_BORDER_CLASH_ALERT, "NAF", "BG_DEF_COMMAND_BUNKER", listOf("নাফ নদী", "টেকনাফ সীমান্ত", "তুমব্রু সীমান্ত", "বান্দরবান সীমান্ত", "মিয়ানমার গোলাগুলি", "মর্টার শেল", "myanmar border clash"), StickerCategory.MILITARY_BORDER),
        // Defense Minister, Generals & Strategic Command
        SeedSpec("def_minister_briefing", "Defense Minister Briefing", "প্রতিরক্ষামন্ত্রী ও সামরিক বৈঠক", AnimatedStickerKind.STORY_SUMMIT_DELEGATES, "MOD", "BG_DEF_COMMAND_BUNKER", listOf("প্রতিরক্ষামন্ত্রী", "প্রতিরক্ষা মন্ত্রী", "প্রতিরক্ষা মন্ত্রণালয়", "সেনাপ্রধান", "বিমান বাহিনী প্রধান", "নৌবাহিনী প্রধান", "পেন্টাগন", "defense minister", "pentagon"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_military_budget", "Defense Budget & Purchase", "প্রতিরক্ষা বাজেট ও সমরাস্ত্র ক্রয়", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "BDG", "BG_DEF_COMMAND_BUNKER", listOf("প্রতিরক্ষা বাজেট", "সমরাস্ত্র ক্রয়", "যুদ্ধ সরঞ্জাম", "অস্ত্র সরঞ্জাম", "সামরিক চুক্তি", "অস্ত্র আমদানি", "military equipment", "weapons deal"), StickerCategory.DEFENSE_AVIATION_2D),
        // Heavy Military Hardware & Weapons ("যুদ্ধ সরঞ্জাম ও অস্ত্র সরঞ্জাম")
        SeedSpec("def_weapons_arsenal", "Military Weapons & Arsenal", "অস্ত্র সরঞ্জাম ও গোলাবারুদ", AnimatedStickerKind.ARMY_TANK, "WPN", "BG_DEF_COMMAND_BUNKER", listOf("অস্ত্র সরঞ্জাম", "অস্ত্র", "আগ্নেয়াস্ত্র", "গোলাবারুদ", "রাইফেল", "মেশিনগান", "স্নাাইপার", "অস্ত্র ভান্ডার", "weapons arsenal", "ammunition"), StickerCategory.FORCES_DEFENSE),
        SeedSpec("def_main_battle_tank", "Battle Tank & Armored APC", "যুদ্ধট্যাংক ও সাঁজোয়া যান", AnimatedStickerKind.ARMY_TANK, "TANK", "BG_DEF_COMMAND_BUNKER", listOf("ট্যাংক", "যুদ্ধট্যাংক", "সাঁজোয়া যান", "আর্টিলারি", "কামান", "হুইটজার", "রকেট লঞ্চার", "battle tank", "artillery"), StickerCategory.FORCES_DEFENSE),
        SeedSpec("def_ballistic_missile", "Ballistic & Hypersonic Missile", "ব্যালিস্টিক ও হাইপারসনিক মিসাইল", AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "MSL", "BG_DEF_NIGHT_INTERCEPT", listOf("মিসাইল", "ক্ষেপণাস্ত্র", "ব্যালিস্টিক মিসাইল", "হাইপারসনিক মিসাইল", "ক্রুজ মিসাইল", "রকেট হামলা", "ক্ষেপণাস্ত্র পরীক্ষা", "ballistic missile"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_air_defense_dome", "Air Defense S400 & Dome", "এয়ার ডিফেন্স ও আকাশ প্রতিরক্ষা", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "SAM", "BG_DEF_AIRSPACE_RADAR", listOf("এয়ার ডিফেন্স", "আয়রন ডোম", "এস-৪০০", "প্যাট্রিয়ট মিসাইল", "আকাশ প্রতিরক্ষা", "ইন্টারসেপ্টর", "air defense", "iron dome"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_stealth_fighter_jet", "Stealth Fighter Jet F35 J10", "স্টেলথ যুদ্ধবিমান ও ফাইটার জেট", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "F35", "BG_DEF_AIRSPACE_RADAR", listOf("যুদ্ধবিমান", "ফাইটার জেট", "স্টেলথ বিমান", "রাফাল", "এফ-৩৫", "এফ-১৬", "সুখোই", "জে-১০", "ইউরোফাইটার", "বোমারু বিমান", "fighter jet", "stealth bomber"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_combat_drone_uav", "Combat Drone Bayraktar UAV", "যুদ্ধ ড্রোন ও কামিকাজে ড্রোন", AnimatedStickerKind.DRONE_STRIKE, "UAV", "BG_DEF_NIGHT_INTERCEPT", listOf("যুদ্ধ ড্রোন", "বাইরাকতার", "কামিকাজে ড্রোন", "ড্রোন হামলা", "চালকবিহীন বিমান", "combat drone", "bayraktar"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_naval_warship_carrier", "Aircraft Carrier & Frigate", "বিমানবাহী রণতরী ও যুদ্ধজাহাজ", AnimatedStickerKind.NAVY_WARSHIP, "NAVY", "BG_DEF_MARITIME_FLEET", listOf("বিমানবাহী রণতরী", "রণতরী", "যুদ্ধজাহাজ", "ডেস্ট্রয়ার", "ফ্রিগেট", "কর্ভেট", "নৌবহর", "aircraft carrier", "warship"), StickerCategory.FORCES_DEFENSE),
        SeedSpec("def_nuclear_submarine", "Submarine & Deep Sea Fleet", "সাবমেরিন ও ডুবোজাহাজ", AnimatedStickerKind.NAVY_WARSHIP, "SUB", "BG_DEF_MARITIME_FLEET", listOf("সাবমেরিন", "ডুবোজাহাজ", "পারমাণবিক সাবমেরিন", "নৌঘাঁটি", "টর্পেডো", "submarine"), StickerCategory.FORCES_DEFENSE),
        SeedSpec("def_radar_command_sat", "Military Radar & Recon Sat", "সামরিক রাডার ও গোয়েন্দা স্যাটেলাইট", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "RDR", "BG_DEF_AIRSPACE_RADAR", listOf("সামরিক রাডার", "রাডার স্টেশন", "গোয়েন্দা স্যাটেলাইট", "ইলেকট্রনিক ওয়ারফেয়ার", "অ্যান্টি-ড্রোন সিস্টেম", "military radar"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_nuclear_deterrence", "Nuclear Deterrence & Alert", "পারমাণবিক অস্ত্র ও যুদ্ধ সতর্কতা", AnimatedStickerKind.STORY_GEO_WAR_BRIEFING, "NUK", "BG_BREAKING_RED_DARK", listOf("পারমাণবিক অস্ত্র", "পারমাণবিক বোমা", "নিউক্লিয়ার ওয়ারহেড", "তৃতীয় বিশ্বযুদ্ধ", "nuclear weapon"), StickerCategory.DEFENSE_AVIATION_2D),
        SeedSpec("def_joint_military_drill", "Joint Military Exercise", "যৌথ সামরিক মহড়া ও কমান্ডো", AnimatedStickerKind.SOLDIER_PATROL, "DRIL", "BG_DEF_COMMAND_BUNKER", listOf("সামরিক মহড়া", "যৌথ মহড়া", "প্যারা কমান্ডো", "ন্যাটো জোট", "জাতিসংঘ শান্তিরক্ষী", "military drill", "nato"), StickerCategory.FORCES_DEFENSE)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("def70", defenseBorderSeeds, StickerCategory.DEFENSE_AVIATION_2D)
    }
}
