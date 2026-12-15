package com.example.model

/**
 * 2,736 "ডিফেন্স ও বিশ্ব ২ডি" (Defense, Air Force, Radar, Intercept & Geopolitics 2D) Elements:
 * - 4 Animated Tactical Diorama Backdrops (`BG_DEF_*`)
 * - 12 Curated Hero Defense & Aviation 2D Vector Animations (`DEF_*`)
 * - 85 Bangladesh Air Force, Aerial Intercept, Radar Lock, Navy, Army, BGB, Satellite & Defense Diplomacy Seeds
 *   x 32 Tactical Palette & Motion Variants = 2,720
 */
object StickerCatalogPart43 {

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
            id = "p43_bg_def_airspace_radar",
            title = "Airspace Radar Command",
            bnTitle = "আকাশসীমা রাডার কমান্ড",
            baseKind = AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
            themeId = "BG_DEF_AIRSPACE_RADAR",
            primaryArgb = 0xFF061B29L,
            accentArgb = 0xFF22D3EEL,
            keywords = listOf("airspace radar", "radar backdrop", "আকাশসীমা রাডার", "বিমান বাহিনী স্টেজ")
        ),
        bgEntry(
            id = "p43_bg_def_night_intercept",
            title = "Night Intercept Horizon",
            bnTitle = "রাতের ইন্টারসেপ্ট আকাশ",
            baseKind = AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT,
            themeId = "BG_DEF_NIGHT_INTERCEPT",
            primaryArgb = 0xFF0A1426L,
            accentArgb = 0xFFFB7185L,
            keywords = listOf("night intercept", "fighter sky bg", "যুদ্ধবিমান রাতের আকাশ", "ভূপাতিত দৃশ্য")
        ),
        bgEntry(
            id = "p43_bg_def_maritime_fleet",
            title = "Bay Maritime Radar",
            bnTitle = "সমুদ্র টহল ও ফ্রিগেট",
            baseKind = AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL,
            themeId = "BG_DEF_MARITIME_FLEET",
            primaryArgb = 0xFF05202BL,
            accentArgb = 0xFF38BDF8L,
            keywords = listOf("maritime fleet bg", "navy sea radar", "নৌবাহিনী সমুদ্র টহল")
        ),
        bgEntry(
            id = "p43_bg_def_command_bunker",
            title = "HQ Tactical Command",
            bnTitle = "সশস্ত্র বাহিনী কমান্ড ডেস্ক",
            baseKind = AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP,
            themeId = "BG_DEF_COMMAND_BUNKER",
            primaryArgb = 0xFF101826L,
            accentArgb = 0xFFFACC15L,
            keywords = listOf("command bunker", "hq ops bg", "সদর দপ্তর কমান্ড ডেস্ক")
        )
    )

    internal val heroStickers: List<StickerCatalogEntry> = listOf(
        sEntry("p43_hero_fighter_intercept", "Fighter Jet Intercept", "যুদ্ধবিমান ইন্টারসেপ্ট", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "JET", 0xFF38BDF8L, 0xFFEF4444L, StickerMotion.FLY_ACROSS, "BG_DEF_NIGHT_INTERCEPT", listOf("বিমান বাহিনী", "বাংলাদেশ বিমান বাহিনী", "যুদ্ধবিমান", "ফাইটার জেট", "fighter jet", "air force")),
        sEntry("p43_hero_radar_ufo_lock", "Radar UFO Target Lock", "রাডারে অজ্ঞাত বস্তু শনাক্ত", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "UFO", 0xFF22D3EEL, 0xFFEF4444L, StickerMotion.PULSE, "BG_DEF_AIRSPACE_RADAR", listOf("অজ্ঞাত উড়ন্ত", "অজ্ঞাত উড়ন্ত বস্তু", "রাডার লক", "শনাক্ত", "ufo radar", "target lock")),
        sEntry("p43_hero_air_defense_battery", "SAM Air Defense Battery", "আকাশ প্রতিরক্ষা ব্যাটারি", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "SAM", 0xFF10B981L, 0xFFF97316L, StickerMotion.POP_SPRING, "BG_DEF_NIGHT_INTERCEPT", listOf("ভূপাতিত", "আকাশ প্রতিরক্ষা", "এয়ার ডিফেন্স", "ভূপাতিত করেছে", "air defense", "shoot down")),
        sEntry("p43_hero_missile_arc", "Interceptor Missile Arc", "ইন্টারসেপ্টর মিসাইল আঘাত", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "MSL", 0xFFF97316L, 0xFFEF4444L, StickerMotion.FLY_ACROSS, "BG_DEF_NIGHT_INTERCEPT", listOf("মিসাইল", "ক্ষেপণাস্ত্র", "রকেট", "ভূপাতিত", "missile arc")),
        sEntry("p43_hero_naval_frigate", "Naval Frigate Patrol", "নৌবাহিনী ফ্রিগেট টহল", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "NAVY", 0xFF0EA5E9L, 0xFF22D3EEL, StickerMotion.GLIDE_RISE, "BG_DEF_MARITIME_FLEET", listOf("নৌবাহিনী", "যুদ্ধজাহাজ", "বঙ্গোপসাগর", "ফ্রিগেট", "naval frigate")),
        sEntry("p43_hero_satellite_orbit", "Recon Satellite Scan", "স্যাটেলাইট ও উচ্চতা স্ক্যান", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT, "SAT", 0xFF38BDF8L, 0xFFFACC15L, StickerMotion.SPIN_ORBIT, "BG_DEF_AIRSPACE_RADAR", listOf("বাইশ হাজার ফুট", "২২ হাজার ফুট", "উচ্চতায়", "উপগ্রহ", "স্যাটেলাইট", "altitude scan")),
        sEntry("p43_hero_cyber_shield", "Airspace Cyber Shield", "সার্বভৌমত্ব ও সুরক্ষা বলয়", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "SHLD", 0xFF10B981L, 0xFF22D3EEL, StickerMotion.PULSE, "BG_DEF_AIRSPACE_RADAR", listOf("সার্বভৌমত্ব", "আকাশসীমা রক্ষা", "সশস্ত্র বাহিনী", "সতর্কাবস্থায়", "airspace shield")),
        sEntry("p43_hero_tactical_map", "Tactical Operations Map", "কৌশলগত মানচিত্র ও লক্ষ্য", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "OPS", 0xFF22D3EEL, 0xFFFACC15L, StickerMotion.POP_SPRING, "BG_DEF_COMMAND_BUNKER", listOf("কৌশলগত মানচিত্র", "অপারেশন ম্যাপ", "প্রতিরক্ষা বিশ্লেষণ", "tactical map")),
        sEntry("p43_hero_heli_rescue", "Air Force Heli Patrol", "হেলিকপ্টার আকাশ টহল", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_HELI_RESCUE_HOVER, "HELI", 0xFF22C55EL, 0xFFFACC15L, StickerMotion.FLOAT, "BG_DEF_NIGHT_INTERCEPT", listOf("হেলিকপ্টার", "উদ্ধার অভিযান", "আকাশ টহল", "helicopter patrol")),
        sEntry("p43_hero_sonar_ping", "Naval Sonar Ping Wave", "সাবমেরিন ও সোনার তরঙ্গ", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_SONAR_PING_WAVE, "SONR", 0xFF06B6D4L, 0xFF10B981L, StickerMotion.PULSE, "BG_DEF_MARITIME_FLEET", listOf("সাবমেরিন", "সোনার তরঙ্গ", "গভীর সমুদ্র", "sonar ping")),
        sEntry("p43_hero_border_gate", "Border Checkpost Gate", "সীমান্ত চেকপোস্ট ও বিজিবি", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE, "BGB", 0xFF84CC16L, 0xFFEF4444L, StickerMotion.SHAKE, "BG_DEF_COMMAND_BUNKER", listOf("সীমান্ত প্রহরা", "বিজিবি চেকপোস্ট", "অনুপ্রবেশ রোধ", "border post")),
        sEntry("p43_hero_flag_honor", "National Defense Honor", "সশস্ত্র বাহিনী রাষ্ট্রীয় সম্মান", StickerCategory.DEFENSE_AVIATION_2D, AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "HONR", 0xFF16A34AL, 0xFFDC2626L, StickerMotion.BOUNCE, "BG_DEF_COMMAND_BUNKER", listOf("রাষ্ট্রীয় মর্যাদা", "প্রতিরোধমূলক ব্যবস্থা", "জাতীয় পতাকা", "defense salute"))
    )

    private val variants32: List<VariantSpec> = listOf(
        VariantSpec("def_cyan", "Radar Cyan", "রাডার সায়ান", 0xFF22D3EEL, 0xFF0EA5E9L, StickerMotion.PULSE),
        VariantSpec("def_crimson", "Intercept Red", "অ্যালার্ট লাল", 0xFFEF4444L, 0xFFF97316L, StickerMotion.ZOOM_SLAM),
        VariantSpec("def_emerald", "BAF Emerald", "সবুজ কমান্ড", 0xFF10B981L, 0xFF22D3EEL, StickerMotion.POP_SPRING),
        VariantSpec("def_amber", "Tactical Amber", "সতর্ক অ্যাম্বার", 0xFFF59E0BL, 0xFFFACC15L, StickerMotion.BOUNCE),
        VariantSpec("def_cobalt", "Sky Cobalt", "আকাশ নীল", 0xFF3B82F6L, 0xFF38BDF8L, StickerMotion.FLY_ACROSS),
        VariantSpec("def_olive", "Army Olive", "অলিভ গ্রিন", 0xFF84CC16L, 0xFF22C55EL, StickerMotion.GLIDE_RISE),
        VariantSpec("def_navy", "Fleet Navy", "নেভি ব্লু", 0xFF1D4ED8L, 0xFF06B6D4L, StickerMotion.FLOAT),
        VariantSpec("def_gold", "Command Gold", "সোনালি র‍্যাংক", 0xFFD97706L, 0xFFFDE047L, StickerMotion.PULSE),
        VariantSpec("def_rose", "Threat Rose", "থ্রেট রোজ", 0xFFF43F5EL, 0xFFFB7185L, StickerMotion.SHAKE),
        VariantSpec("def_teal", "Recon Teal", "রিকন টিল", 0xFF14B8A6L, 0xFF38BDF8L, StickerMotion.SPIN_ORBIT),
        VariantSpec("def_violet", "Stealth Violet", "স্টেলথ ভায়োলেট", 0xFF8B5CF6L, 0xFF22D3EEL, StickerMotion.FLOAT),
        VariantSpec("def_lime", "HUD Phosphor", "হুড গ্রিন", 0xFF4ADE80L, 0xFF06B6D4L, StickerMotion.POP_SPRING),
        VariantSpec("def_orange", "Missile Orange", "মিসাইল কমলা", 0xFFF97316L, 0xFFEF4444L, StickerMotion.FLY_ACROSS),
        VariantSpec("def_slate", "Stealth Slate", "স্টেলথ স্লেট", 0xFF64748BL, 0xFF38BDF8L, StickerMotion.SWING_PENDULUM),
        VariantSpec("def_sky", "Stratosphere Sky", "উচ্চ আকাশ", 0xFF38BDF8L, 0xFFE0F2FEL, StickerMotion.FLY_ACROSS),
        VariantSpec("def_ruby", "Siren Ruby", "সাইরেন রুবি", 0xFFDC2626L, 0xFFFACC15L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("def_jade", "Border Jade", "সীমান্ত জেড", 0xFF059669L, 0xFF34D399L, StickerMotion.GLIDE_RISE),
        VariantSpec("def_indigo", "Night Ops Indigo", "নাইট অপস", 0xFF4F46E5L, 0xFF22D3EEL, StickerMotion.SPIN_ORBIT),
        VariantSpec("def_yellow", "Caution Yellow", "সতর্কতা হলুদ", 0xFFFACC15L, 0xFFEF4444L, StickerMotion.WIGGLE_JELLY),
        VariantSpec("def_aqua", "Sonar Aqua", "সোনার অ্যাকুয়া", 0xFF06B6D4L, 0xFFA5F3FCL, StickerMotion.PULSE),
        VariantSpec("def_coral", "Strike Coral", "স্ট্রাইক কোরাল", 0xFFFB7185L, 0xFFF59E0BL, StickerMotion.ZOOM_SLAM),
        VariantSpec("def_bronze", "Bunker Bronze", "বাংকার ব্রোঞ্জ", 0xFFB45309L, 0xFFFBBF24L, StickerMotion.FLOAT),
        VariantSpec("def_mint", "Drone Mint", "ড্রোন মিন্ট", 0xFF34D399L, 0xFF22D3EEL, StickerMotion.POP_SPRING),
        VariantSpec("def_steel", "Armor Steel", "আর্মার স্টিল", 0xFF475569L, 0xFFEF4444L, StickerMotion.BOUNCE),
        VariantSpec("def_azure", "AWACS Azure", "অ্যাওয়াক্স নীল", 0xFF0284C7L, 0xFF38BDF8L, StickerMotion.SPIN_ORBIT),
        VariantSpec("def_scarlet", "Lock Scarlet", "লক স্কারলেট", 0xFFB91C1CL, 0xFFFB923CL, StickerMotion.SHAKE),
        VariantSpec("def_ice", "Altitude Ice", "হাই অল্টিটিউড", 0xFF7DD3FCL, 0xFF0284C7L, StickerMotion.FLOAT),
        VariantSpec("def_sage", "Patrol Sage", "টহল সেজ", 0xFF65A30DL, 0xFFFACC15L, StickerMotion.GLIDE_RISE),
        VariantSpec("def_magenta", "EW Jammer Pink", "ইলেকট্রনিক ওয়ার", 0xFFD946EFL, 0xFF22D3EEL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("def_pine", "Jungle Patrol", "পাহাড়ি টহল", 0xFF15803DL, 0xFFEF4444L, StickerMotion.POP_SPRING),
        VariantSpec("def_silver", "Titanium Gray", "টাইটানিয়াম", 0xFF94A3B8L, 0xFF38BDF8L, StickerMotion.FLY_ACROSS),
        VariantSpec("def_pearl", "HQ White HUD", "হোয়াইট হুড", 0xFFE2E8F0L, 0xFF22D3EEL, StickerMotion.PULSE)
    )

    private val seeds85: List<SeedSpec> = listOf(
        // Aerial Intercept, BAF & Unknown Flying Object (1..25)
        SeedSpec("baf_scramble", "Air Force Jet Scramble", "বিমান বাহিনীর জরুরি উড্ডয়ন", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "SCR", "BG_DEF_NIGHT_INTERCEPT", listOf("বিমান বাহিনী", "জরুরি উড্ডয়ন", "যুদ্ধবিমান", "jet scramble")),
        SeedSpec("high_alt_22k", "22,000 Ft Intercept", "২২ হাজার ফুট উচ্চতায় ধাওয়া", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "22K", "BG_DEF_AIRSPACE_RADAR", listOf("বাইশ হাজার ফুট", "২২ হাজার ফুট", "উচ্চতায়", "high altitude")),
        SeedSpec("mig_squadron", "Supersonic Interceptor", "সুপারসনিক ইন্টারসেপ্টর", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "SUP", "BG_DEF_NIGHT_INTERCEPT", listOf("সুপারসনিক", "ফাইটার জেট", "যুদ্ধবিমান", "supersonic")),
        SeedSpec("night_sortie", "Night Combat Sortie", "রাতের আকাশ অভিযান", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "NGT", "BG_DEF_NIGHT_INTERCEPT", listOf("রাতের অভিযান", "বিমান টহল", "night sortie")),
        SeedSpec("airspace_patrol", "Sovereign Sky Patrol", "আকাশসীমা টহল মহড়া", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "PAT", "BG_DEF_AIRSPACE_RADAR", listOf("আকাশসীমা", "আকাশ টহল", "airspace patrol")),
        SeedSpec("escort_wing", "Twin Fighter Wing", "যুগ্ম যুদ্ধবিমান ফরমেশন", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "WNG", "BG_DEF_NIGHT_INTERCEPT", listOf("ফাইটার উইং", "বিমান মহড়া", "twin wing")),
        SeedSpec("ufo_detect", "Unidentified Craft Ping", "অজ্ঞাত উড়ন্ত বস্তু শনাক্ত", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "UFO", "BG_DEF_AIRSPACE_RADAR", listOf("অজ্ঞাত উড়ন্ত", "অজ্ঞাত উড়ন্ত বস্তু", "শনাক্ত", "ufo detected")),
        SeedSpec("rogue_drone_lock", "Rogue Drone Target Lock", "সন্দেহভাজন ড্রোন লক", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "LCK", "BG_DEF_AIRSPACE_RADAR", listOf("ড্রোন লক", "সন্দেহভাজন বস্তু", "target lock")),
        SeedSpec("radar_sweep_360", "360 Air Defense Radar", "৩৬০ ডিগ্রি রাডার স্ক্যান", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "360", "BG_DEF_AIRSPACE_RADAR", listOf("রাডার স্ক্যান", "৩৬০ ডিগ্রি রাডার", "360 radar")),
        SeedSpec("blip_alarm", "Hostile Blip Alarm", "শত্রু সংকেত অ্যালার্ম", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "ALM", "BG_DEF_NIGHT_INTERCEPT", listOf("শত্রু সংকেত", "রাডার অ্যালার্ম", "hostile blip")),
        SeedSpec("iff_no_reply", "IFF No Transponder", "ট্রান্সপন্ডার বিহীন বস্তু", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "IFF", "BG_DEF_AIRSPACE_RADAR", listOf("অজ্ঞাত সংকেত", "শনাক্তকরণ", "transponder")),
        SeedSpec("object_shot_down", "Aerial Target Neutralized", "উড়ন্ত বস্তু ভূপাতিত", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "HIT", "BG_DEF_NIGHT_INTERCEPT", listOf("ভূপাতিত", "ভূপাতিত করেছে", "ধ্বংস", "shot down")),
        SeedSpec("sam_launcher", "Surface-to-Air Battery", "ভূমি থেকে আকাশ প্রতিরক্ষা", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "SAM", "BG_DEF_NIGHT_INTERCEPT", listOf("আকাশ প্রতিরক্ষা", "ব্যাটারি", "sam battery")),
        SeedSpec("preventive_fire", "Preventive Defense Action", "প্রতিরোধমূলক ব্যবস্থা গ্রহণ", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "DEF", "BG_DEF_COMMAND_BUNKER", listOf("প্রতিরোধমূলক ব্যবস্থা", "পাল্টা জবাব", "preventive action")),
        SeedSpec("aa_turret", "Anti-Aircraft Grid", "অ্যান্টি-এয়ারক্রাফট গ্রিড", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "AAD", "BG_DEF_AIRSPACE_RADAR", listOf("অ্যান্টি-এয়ারক্রাফট", "আকাশ নিরাপত্তা", "aa grid")),
        SeedSpec("alert_standby", "Highest Combat Readiness", "সর্বোচ্চ সতর্কাবস্থা", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "RDY", "BG_DEF_COMMAND_BUNKER", listOf("সর্বোচ্চ সতর্কাবস্থায়", "প্রস্তুত বাহিনী", "combat ready")),
        SeedSpec("missile_intercept", "Mid-Air Missile Intercept", "মাঝ-আকাশে মিসাইল আঘাত", AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "INT", "BG_DEF_NIGHT_INTERCEPT", listOf("ইন্টারসেপ্ট", "মিসাইল", "ভূপাতিত", "missile intercept")),
        SeedSpec("ballistic_track", "Ballistic Flight Path", "ক্ষেপণাস্ত্র গতিপথ ট্র্যাক", AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "TRJ", "BG_DEF_AIRSPACE_RADAR", listOf("ক্ষেপণাস্ত্র", "গতিপথ", "trajectory")),
        SeedSpec("heat_seeker", "Heat-Seeking Lock", "হিট-সিকিং মিসাইল লক", AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "IR!", "BG_DEF_NIGHT_INTERCEPT", listOf("মিসাইল লক", "লক্ষ্যভেদ", "heat seeker")),
        SeedSpec("threat_countered", "Aerial Threat Countered", "যেকোনো হুমকি প্রতিহত", AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "CTR", "BG_DEF_NIGHT_INTERCEPT", listOf("হুমকি প্রতিহত", "সম্পূর্ণ প্রস্তুত", "threat countered")),
        SeedSpec("spy_balloon", "High Altitude Spy Craft", "উচ্চতায় গোয়েন্দা বস্তু", AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT, "SPY", "BG_DEF_AIRSPACE_RADAR", listOf("গোয়েন্দা বস্তু", "উচ্চতায় উড়ন্ত", "spy craft")),
        SeedSpec("sat_altitude", "Orbital Altitude Telemetry", "উপগ্রহ উচ্চতা পরিমাপ", AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT, "ALT", "BG_DEF_AIRSPACE_RADAR", listOf("উপগ্রহ পর্যবেক্ষণ", "উচ্চতা পরিমাপ", "telemetry")),
        SeedSpec("space_recon", "Defense Satellite Link", "প্রতিরক্ষা স্যাটেলাইট লিংক", AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT, "SAT", "BG_DEF_AIRSPACE_RADAR", listOf("স্যাটেলাইট", "গোয়েন্দা তথ্য", "recon satellite")),
        SeedSpec("awacs_relay", "AWACS Sky Surveillance", "আকাশ নজরদারি নেটওয়ার্ক", AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT, "AWC", "BG_DEF_AIRSPACE_RADAR", listOf("আকাশ নজরদারি", "রাডার নেটওয়ার্ক", "awacs")),
        SeedSpec("telemetry_feed", "Live Flight Telemetry", "ফ্লাইট গতিবিধি বিশ্লেষণ", AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT, "TLM", "BG_DEF_COMMAND_BUNKER", listOf("গতিবিধি", "ফ্লাইট ট্র্যাক", "flight telemetry")),

        // Sovereignty, Cyber Shield & Tactical Maps (26..50)
        SeedSpec("sovereignty_dome", "National Sovereignty Shield", "দেশের সার্বভৌমত্ব রক্ষা", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "SOV", "BG_DEF_AIRSPACE_RADAR", listOf("সার্বভৌমত্ব", "অখণ্ডতা রক্ষা", "sovereignty shield")),
        SeedSpec("sky_integrity", "Airspace Integrity Lock", "আকাশসীমার অখণ্ডতা", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "SKY", "BG_DEF_AIRSPACE_RADAR", listOf("আকাশসীমার অখণ্ডতা", "নিরাপত্তা বলয়", "sky integrity")),
        SeedSpec("armed_forces_guard", "Armed Forces High Alert", "সশস্ত্র বাহিনীর সতর্ক প্রহরা", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "AFD", "BG_DEF_COMMAND_BUNKER", listOf("সশস্ত্র বাহিনী", "সতর্কাবস্থায়", "armed forces")),
        SeedSpec("ew_defense", "Electronic Warfare Shield", "ইলেকট্রনিক প্রতিরক্ষা জাল", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "EW", "BG_DEF_AIRSPACE_RADAR", listOf("ইলেকট্রনিক প্রতিরক্ষা", "সাইবার সুরক্ষা", "ew shield")),
        SeedSpec("zero_compromise", "No Compromise On Borders", "সার্বভৌমত্বে আপসহীন", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "100", "BG_DEF_COMMAND_BUNKER", listOf("আপস নয়", "সার্বভৌমত্ব", "zero compromise")),
        SeedSpec("cyber_radar_wall", "Radar Firewall Matrix", "ডিজিটাল প্রতিরক্ষা দেয়াল", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "FWL", "BG_DEF_AIRSPACE_RADAR", listOf("ডিজিটাল নিরাপত্তা", "কমান্ড সুরক্ষা", "firewall")),
        SeedSpec("sector_map_bd", "Sector Airspace Map", "সেক্টর আকাশসীমা মানচিত্র", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "SEC", "BG_DEF_COMMAND_BUNKER", listOf("সেক্টর মানচিত্র", "বাংলাদেশের আকাশ", "sector map")),
        SeedSpec("corridor_route", "Flight Corridor Track", "বিমান প্রবেশ রুট ম্যাপ", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "RTE", "BG_DEF_AIRSPACE_RADAR", listOf("প্রবেশ পথ", "ফ্লাইট রুট", "corridor")),
        SeedSpec("impact_zone", "Debris & Impact Zone", "ভূপাতিত স্থান মানচিত্র", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "ZN!", "BG_DEF_COMMAND_BUNKER", listOf("ভূপাতিত স্থান", "ঘটনাস্থল ম্যাপ", "impact zone")),
        SeedSpec("hq_briefing", "ISPR Tactical Briefing", "আইএসপিআর প্রতিবেদন", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "ISPR", "BG_DEF_COMMAND_BUNKER", listOf("আইএসপিআর", "সামরিক বিবৃতি", "প্রতিরক্ষা তথ্য")),
        SeedSpec("geo_tension", "Geopolitical Hotspot", "ভূরাজনৈতিক উত্তেজনা অঞ্চল", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "GEO", "BG_DEF_COMMAND_BUNKER", listOf("ভূরাজনীতি", "উত্তেজনা", "geopolitics")),
        SeedSpec("joint_command", "Joint Defense Command", "যৌথ কমান্ড অপারেশন", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "JOC", "BG_DEF_COMMAND_BUNKER", listOf("যৌথ কমান্ড", "অপারেশন কক্ষ", "joint ops")),
        SeedSpec("airbase_dhaka", "Airbase Command Node", "বিমান ঘাঁটি কমান্ড", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "AFB", "BG_DEF_AIRSPACE_RADAR", listOf("বিমান ঘাঁটি", "এয়ার বেস", "airbase")),
        SeedSpec("chattogram_radar", "Coastal Radar Station", "উপকূলীয় রাডার স্টেশন", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "CST", "BG_DEF_MARITIME_FLEET", listOf("উপকূলীয় রাডার", "চট্টগ্রাম অঞ্চল", "coastal radar")),
        SeedSpec("border_corridor", "Eastern Border Sector", "সীমান্ত আকাশপথ বিশ্লেষণ", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "BRD", "BG_DEF_COMMAND_BUNKER", listOf("সীমান্ত অঞ্চল", "আকাশপথ", "border sector")),
        SeedSpec("tactical_pin", "Precision Target Pin", "সুনির্দিষ্ট টার্গেট পয়েন্ট", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "PIN", "BG_DEF_AIRSPACE_RADAR", listOf("লক্ষ্যবস্তু", "টার্গেট পিন", "precision pin")),
        SeedSpec("red_zone_alert", "Restricted No-Fly Zone", "নিষিদ্ধ নো-ফ্লাই জোন", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "NFZ", "BG_DEF_NIGHT_INTERCEPT", listOf("নো-ফ্লাই জোন", "নিষিদ্ধ এলাকা", "no fly zone")),
        SeedSpec("command_clock", "Response Time Log", "দ্রুত প্রতিক্রিয়া সময়", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "SEC", "BG_DEF_COMMAND_BUNKER", listOf("দ্রুত পদক্ষেপ", "প্রতিক্রিয়া সময়", "response time")),
        SeedSpec("intel_dossier", "Classified Intel File", "গোপন সামরিক নথি", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "INT", "BG_DEF_COMMAND_BUNKER", listOf("গোয়েন্দা প্রতিবেদন", "সামরিক নথি", "intel file")),
        SeedSpec("drill_exercise", "Annual Defense Drill", "বার্ষিক সামরিক মহড়া", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "DRL", "BG_DEF_AIRSPACE_RADAR", listOf("সামরিক মহড়া", "যুদ্ধ অনুশীলন", "defense drill")),
        SeedSpec("air_corridor", "Commercial Air Diversion", "বেসামরিক বিমান সতর্কতা", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "CIV", "BG_DEF_AIRSPACE_RADAR", listOf("বিমানবন্দর সতর্কতা", "ফ্লাইট নিরাপত্তা", "air diversion")),
        SeedSpec("recon_grid", "Grid Coordinate Search", "গ্রিড অনুসন্ধান অভিযান", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "GRD", "BG_DEF_COMMAND_BUNKER", listOf("তল্লাশি অভিযান", "গ্রিড ম্যাপ", "grid search")),
        SeedSpec("peace_shield", "Deterrence For Peace", "শান্তি ও প্রতিরোধ ক্ষমতা", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "DTR", "BG_DEF_AIRSPACE_RADAR", listOf("প্রতিরোধ ক্ষমতা", "শান্তি রক্ষা", "deterrence")),
        SeedSpec("strategic_hub", "National Security Council", "জাতীয় নিরাপত্তা বৈঠক", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "NSC", "BG_DEF_COMMAND_BUNKER", listOf("জাতীয় নিরাপত্তা", "জরুরি বৈঠক", "security council")),
        SeedSpec("horizon_watch", "24/7 Radar Vigilance", "সার্বক্ষণিক আকাশ প্রহরা", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "24H", "BG_DEF_AIRSPACE_RADAR", listOf("সার্বক্ষণিক টহল", "সতর্ক প্রহরা", "24/7 watch")),

        // Navy, Maritime, Helicopter, Border & National Honor (51..85)
        SeedSpec("bay_bengal_ship", "Bay Of Bengal Destroyer", "বঙ্গোপসাগরে যুদ্ধজাহাজ", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "FRG", "BG_DEF_MARITIME_FLEET", listOf("বঙ্গোপসাগর", "নৌবাহিনী", "যুদ্ধজাহাজ", "bay of bengal")),
        SeedSpec("coast_guard_patrol", "Coast Guard Cutter", "কোস্টগার্ড উপকূল টহল", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "CGD", "BG_DEF_MARITIME_FLEET", listOf("কোস্টগার্ড", "উপকূল টহল", "coast guard")),
        SeedSpec("missile_corvette", "Guided Missile Corvette", "ক্ষেপণাস্ত্রবাহী কর্ভেট", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "CRV", "BG_DEF_MARITIME_FLEET", listOf("নৌযান", "কর্ভেট", "missile ship")),
        SeedSpec("maritime_blockade", "Sea Lane Security", "সমুদ্রপথ নিরাপত্তা", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "SEA", "BG_DEF_MARITIME_FLEET", listOf("সমুদ্রসীমা", "জাহাজ চলাচল", "sea security")),
        SeedSpec("island_guard", "Coastal Island Defense", "দ্বীপ অঞ্চল প্রতিরক্ষা", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "ISL", "BG_DEF_MARITIME_FLEET", listOf("দ্বীপ প্রতিরক্ষা", "সমুদ্র সীমান্ত", "island guard")),
        SeedSpec("chattogram_fleet", "Naval Fleet Readiness", "নৌবহরের প্রস্তুতি", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "FLT", "BG_DEF_MARITIME_FLEET", listOf("নৌবহর", "সমুদ্র মহড়া", "naval fleet")),
        SeedSpec("port_defense", "Deep Sea Port Guard", "গভীর সমুদ্রবন্দর রক্ষা", AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL, "PRT", "BG_DEF_MARITIME_FLEET", listOf("বন্দর নিরাপত্তা", "সমুদ্রবন্দর", "port guard")),
        SeedSpec("sub_sonar_hunt", "Submarine Sonar Sweep", "সাবমেরিন সোনার অনুসন্ধান", AnimatedStickerKind.DEF_SONAR_PING_WAVE, "SUB", "BG_DEF_MARITIME_FLEET", listOf("সাবমেরিন", "ডুবোজাহাজ", "submarine sonar")),
        SeedSpec("deep_ping_alert", "Underwater Threat Ping", "গভীর সমুদ্রে রাডার সংকেত", AnimatedStickerKind.DEF_SONAR_PING_WAVE, "PNG", "BG_DEF_MARITIME_FLEET", listOf("সোনার সংকেত", "গভীর সমুদ্র", "sonar alert")),
        SeedSpec("sea_mine_scan", "Maritime Mine Sweep", "সমুদ্র তলদেশ স্ক্যান", AnimatedStickerKind.DEF_SONAR_PING_WAVE, "SWP", "BG_DEF_MARITIME_FLEET", listOf("সমুদ্র তলদেশ", "নৌ প্রযুক্তি", "mine sweep")),
        SeedSpec("hydro_survey", "Naval Hydrography Radar", "নৌ জরিপ তরঙ্গ", AnimatedStickerKind.DEF_SONAR_PING_WAVE, "HYD", "BG_DEF_MARITIME_FLEET", listOf("নৌ জরিপ", "তরঙ্গ বিশ্লেষণ", "hydro radar")),
        SeedSpec("heli_search_ops", "Search & Rescue Chopper", "হেলিকপ্টার উদ্ধার অভিযান", AnimatedStickerKind.DEF_HELI_RESCUE_HOVER, "SAR", "BG_DEF_NIGHT_INTERCEPT", listOf("হেলিকপ্টার", "উদ্ধার অভিযান", "rescue heli")),
        SeedSpec("debris_recovery", "Crash Site Heli Team", "ভূপাতিত স্থলে উদ্ধারকারী দল", AnimatedStickerKind.DEF_HELI_RESCUE_HOVER, "REC", "BG_DEF_COMMAND_BUNKER", listOf("ধ্বংসাবশেষ উদ্ধার", "উদ্ধার দল", "recovery chopper")),
        SeedSpec("hill_airlift", "Hill Tract Air Support", "পাহাড়ি অঞ্চলে আকাশ সহায়তা", AnimatedStickerKind.DEF_HELI_RESCUE_HOVER, "HIL", "BG_DEF_AIRSPACE_RADAR", listOf("পাহাড়ি অঞ্চল", "বিমান সহায়তা", "hill airlift")),
        SeedSpec("night_gunship", "Armed Patrol Gunship", "সশস্ত্র হেলিকপ্টার টহল", AnimatedStickerKind.DEF_HELI_RESCUE_HOVER, "GNS", "BG_DEF_NIGHT_INTERCEPT", listOf("টহল হেলিকপ্টার", "কমান্ডো", "gunship")),
        SeedSpec("medevac_flight", "Emergency Medevac Heli", "জরুরি অ্যারো-মেডিকেল ফ্লাইট", AnimatedStickerKind.DEF_HELI_RESCUE_HOVER, "MED", "BG_DEF_COMMAND_BUNKER", listOf("জরুরি চিকিৎসা", "এয়ার অ্যাম্বুলেন্স", "medevac")),
        SeedSpec("bgb_outpost", "Border Guard Outpost", "বিজিবি সীমান্ত ফাঁড়ি", AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE, "BGB", "BG_DEF_COMMAND_BUNKER", listOf("বিজিবি", "সীমান্ত ফাঁড়ি", "border outpost")),
        SeedSpec("frontier_lock", "High-Security Checkpost", "সীমান্ত চেকপোস্ট বন্ধ", AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE, "CHK", "BG_DEF_COMMAND_BUNKER", listOf("চেকপোস্ট", "সীমান্ত নিরাপত্তা", "checkpost")),
        SeedSpec("smuggle_halt", "Anti-Intrusion Barrier", "অনুপ্রবেশ প্রতিরোধ ফটক", AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE, "HALT", "BG_DEF_COMMAND_BUNKER", listOf("অনুপ্রবেশ রোধ", "সীমান্ত প্রহরা", "intrusion halt")),
        SeedSpec("landport_watch", "Land Port Security Gate", "স্থলবন্দর কঠোর নজরদারি", AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE, "PRT", "BG_DEF_COMMAND_BUNKER", listOf("স্থলবন্দর", "সতর্কতা ফটক", "landport")),
        SeedSpec("border_curfew", "Restricted Frontier Gate", "জরুরি সীমান্ত ব্যারিয়ার", AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE, "GATE", "BG_DEF_NIGHT_INTERCEPT", listOf("জরুরি ব্যারিয়ার", "সীমান্ত গেট", "frontier gate")),
        SeedSpec("honor_salute", "Flag Salute Of Valor", "বীরত্বের রাষ্ট্রীয় সালাম", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "SLM", "BG_DEF_COMMAND_BUNKER", listOf("রাষ্ট্রীয় সালাম", "বীরত্ব", "flag salute")),
        SeedSpec("baf_emblem_flag", "National Air Sovereignty", "জাতীয় আকাশ সার্বভৌমত্ব", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "BAF", "BG_DEF_AIRSPACE_RADAR", listOf("জাতীয় পতাকা", "বিমান বাহিনী", "air sovereignty")),
        SeedSpec("martyr_valor", "Defense Martyr Tribute", "বীর সেনা ও পাইলট স্মরণ", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "MRT", "BG_DEF_COMMAND_BUNKER", listOf("পাইলট", "বীর সেনা", "শ্রদ্ধাঞ্জলি")),
        SeedSpec("unity_anthem", "Stand With Armed Forces", "বাহিনীর পাশে জনগণ", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "UNT", "BG_DEF_COMMAND_BUNKER", listOf("দেশপ্রেম", "সশস্ত্র বাহিনী", "unity salute")),
        SeedSpec("parade_march", "Victory Day Air Parade", "বিজয় দিবসের প্যারেড", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "PRD", "BG_DEF_AIRSPACE_RADAR", listOf("প্যারেড", "ফ্লাইপাস্ট", "air parade")),
        SeedSpec("drone_hunter", "Counter-UAV Electronic Beam", "অ্যান্টি-ড্রোন সিস্টেম", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "CUAV", "BG_DEF_AIRSPACE_RADAR", listOf("অ্যান্টি-ড্রোন", "ড্রোন ভূপাতিত", "counter uav")),
        SeedSpec("blackbox_check", "Wreckage Forensics Lab", "ধ্বংসাবশেষ ফরেনসিক পরীক্ষা", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "LAB", "BG_DEF_COMMAND_BUNKER", listOf("তদন্ত", "ফরেনসিক", "ধ্বংসাবশেষ পরীক্ষা")),
        SeedSpec("pilot_brief", "Squadron Commander Brief", "স্কোয়াড্রন পাইলট ব্রিফিং", AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT, "SQN", "BG_DEF_COMMAND_BUNKER", listOf("পাইলট", "স্কোয়াড্রন", "pilot brief")),
        SeedSpec("air_warning", "Civil Air Siren Alert", "আকাশ সতর্কতা সাইরেন", AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY, "SRN", "BG_DEF_NIGHT_INTERCEPT", listOf("আকাশ সতর্কতা", "সাইরেন সংকেত", "air warning")),
        SeedSpec("radar_network", "Integrated Air Grid", "সমন্বিত রাডার নেটওয়ার্ক", AnimatedStickerKind.DEF_CYBER_SHIELD_DOME, "NET", "BG_DEF_AIRSPACE_RADAR", listOf("রাডার নেটওয়ার্ক", "আকাশ সুরক্ষা", "integrated radar")),
        SeedSpec("patriot_star", "Air Force Gallantry Star", "বিমান বাহিনীর বীরত্ব পদক", AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE, "STR", "BG_DEF_COMMAND_BUNKER", listOf("বীরত্ব পদক", "সম্মাননা", "gallantry star")),
        SeedSpec("diplomatic_note", "Airspace Protest Note", "আকাশসীমা লঙ্ঘনে প্রতিবাদ", AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP, "NOTE", "BG_DEF_COMMAND_BUNKER", listOf("কূটনৈতিক প্রতিবাদ", "আকাশসীমা লঙ্ঘন", "protest note")),
        SeedSpec("supersonic_boom", "Sonic Boom Intercept Wave", "সনিক বুম ও দ্রুতগতি", AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC, "SONC", "BG_DEF_NIGHT_INTERCEPT", listOf("দ্রুতগতি", "সনিক বুম", "sonic boom")),
        SeedSpec("border_radar_eye", "Forward Radar Eye", "সীমান্তের প্রহরী রাডার", AnimatedStickerKind.DEF_RADAR_UFO_LOCK, "EYE", "BG_DEF_AIRSPACE_RADAR", listOf("সীমান্ত রাডার", "তীব্র নজরদারি", "forward radar"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val out = ArrayList<StickerCatalogEntry>(heroBackdrops.size + heroStickers.size + seeds85.size * variants32.size)
        out.addAll(heroBackdrops)
        out.addAll(heroStickers)
        for (i in seeds85.indices) {
            val s = seeds85[i]
            for (j in variants32.indices) {
                val v = variants32[j]
                out.add(
                    sEntry(
                        id = "p43_def_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = StickerCategory.DEFENSE_AVIATION_2D,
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
