package com.example.model

import java.util.UUID

enum class AspectRatioOption(
    val label: String,
    val ratio: Float,
    val width720: Int,
    val height720: Int,
    val width480: Int,
    val height480: Int,
    val width1080: Int,
    val height1080: Int
) {
    RATIO_16_9("16:9", 16f / 9f, 1280, 720, 854, 480, 1920, 1080),
    RATIO_9_16("9:16", 9f / 16f, 720, 1280, 480, 854, 1080, 1920),
    RATIO_1_1("1:1", 1f, 720, 720, 480, 480, 1080, 1080),
    RATIO_4_5("4:5", 4f / 5f, 720, 900, 480, 600, 1080, 1350)
}

enum class ExportResolution(val label: String, val badge: String, val fps: Int, val bitrate: Int) {
    FAST_480P("480p Turbo", "Fastest • 1-2GB RAM", 24, 2_000_000),
    HD_720P("720p HD", "Fast • Balanced", 24, 3_800_000),
    FULL_1080P("1080p Full HD", "Broadcast 30fps", 30, 7_500_000)
}

enum class ClipType {
    PHOTO,
    VIDEO,
    ANIMATED_SCENE
}

enum class FitMode(val label: String) {
    AUTO_FIT("Smart Fit"),
    BLUR_FIT("Blur BG"),
    CROP_FILL("Fill Crop")
}

/**
 * 10 automatic photo motion animations designed to keep news viewers engaged.
 */
enum class PhotoMotionPreset(val label: String, val shortTag: String) {
    ZOOM_IN("Zoom In", "Zoom+"),
    ZOOM_OUT("Zoom Out", "Zoom-"),
    PAN_LEFT("Pan Left", "Pan L"),
    PAN_RIGHT("Pan Right", "Pan R"),
    DIAG_SWEEP("Ken Burns Sweep", "Sweep"),
    FLASH_PULSE("Flash + Zoom", "Flash"),
    HEARTBEAT("Urgent Pulse", "Pulse"),
    TILT_DRIFT("Editorial Tilt", "Tilt"),
    POP_PUNCH("Punch Focus", "Punch"),
    STATIC("Still Frame", "Still")
}

/**
 * 10 automatic newsroom transitions between clips.
 */
enum class NewsTransition(val label: String, val durationMs: Long) {
    CROSSFADE("Crossfade", 450L),
    FLASH_WHITE("News Flash", 320L),
    SLIDE_LEFT("Slide Left", 420L),
    SLIDE_RIGHT("Slide Right", 420L),
    WIPE_BAR("Accent Wipe", 480L),
    ZOOM_CUT("Zoom Cut", 360L),
    SHUTTER_BLIND("Shutter", 440L),
    GLITCH_SCAN("Signal Cut", 300L),
    DIP_BLACK("Dip Black", 500L),
    IRIS_CIRCLE("Iris Circle", 480L),
    RGB_SPLIT_GLITCH("RGB Roast Glitch", 340L),
    FLASH_GOLD_GLOW("Islamic Gold Glow", 480L),
    BOUNCE_ZOOM_POP("Comedy Bounce Pop", 360L),
    NEWS_SWEEP_WIPE("Live Report Wipe", 440L),
    HARD_CUT("Hard Cut", 0L)
}

enum class NewsFilter(val label: String) {
    NONE("Original"),
    BROADCAST_CRISP("Broadcast"),
    CINEMA_DRAMA("Drama"),
    COOL_TECH("Tech Blue"),
    WARM_ARCHIVE("Archive"),
    NOIR_DOC("Noir Doc"),
    VIRAL_PUNCH("Viral Punch"),
    ISLAMIC_WARM_GOLD("Islamic Gold"),
    ROAST_HIGH_CONTRAST("Roast Crimson"),
    COMEDY_POP("Comedy Pop"),
    FIELD_REPORT_RAW("Field Report")
}

enum class LowerThirdStyle(val label: String) {
    BREAKING_BAR("Breaking Deck"),
    NEWSPAPER_CUTOUT("Newspaper Card"),
    MINIMAL_GLASS("Glass Slate"),
    BOLD_BANNER("Bold Banner"),
    TICKER_ONLY("Clean Ticker"),
    DUAL_DECK("Dual Broadcast"),
    DOCUMENTARY_SLATE("Doc Slate")
}

enum class LogoPosition(val label: String, val xNorm: Float, val yNorm: Float) {
    TOP_RIGHT("Top Right", 0.86f, 0.10f),
    TOP_LEFT("Top Left", 0.14f, 0.10f),
    BOTTOM_RIGHT("Bottom Right", 0.86f, 0.74f),
    BOTTOM_LEFT("Bottom Left", 0.14f, 0.74f)
}

enum class OverlayStyle(val label: String) {
    RED_PILL("Breaking Pill"),
    DARK_BOX("Studio Box"),
    CLEAN_SHADOW("Clean White"),
    AMBER_TAG("Alert Tag"),
    NEON_SLAM("Neon Slam"),
    ROAST_STAMP("Roast Stamp"),
    DOC_HEADLINE_OCHRE("Doc Headline"),
    DOC_FACT_CHIP("Fact Chip"),
    DOC_SPEAKER_CARD("Speaker Lower-3rd"),
    DOC_QUOTE_CREAM("Quote Parchment"),
    DOC_LEADER_CALLOUT("Leader Callout"),
    DOC_STARBURST_BADGE("Comic Starburst"),
    DOC_RUBBER_STAMP("Rubber Stamp")
}

enum class AutoContentStyle(val label: String, val bnLabel: String) {
    AUTO_DETECT("Auto Detect", "অটো ডিটেক্ট"),
    STORYBOOK_2D("Storybook 2D", "গল্প"),
    DOCUMENTARY("Documentary", "ডকুমেন্টারি"),
    INFORMATIVE("Informative", "তথ্যবহুল"),
    SOCIAL_LIFESTYLE("Society & Basic Needs", "পেশা খাদ্য বস্ত্র আবাস"),
    ISLAMIC_MORAL_STORY("Islamic & Moral 2D", "ইসলামিক ও নৈতিক গল্প"),
    FACT_EXPLAINER_2D("Fact Explainer 2D", "ফ্যাক্ট এক্সপ্লেইনার ২ডি"),
    POLITICAL_EXPLAINER_2D("News Politics 2D", "নিউজ রাজনীতি"),
    DEFENSE_GEO_2D("Defense & Aviation 2D", "ডিফেন্স ও বিশ্ব ২ডি"),
    ELI5_EXPLAINER_2D("ELI5 2D", "ELI5 এক্সপ্লেইনার"),
    FUNNY_MEME("Funny / Meme", "ফানি ও মিম"),
    ROASTING_NEWS("Roasting News", "রোস্টিং নিউজ"),
    SPORTS("Sports", "খেলাধুলা"),
    MOTIVATIONAL("Motivational", "মোটিভেশনাল"),
    BUSINESS("Business & Economy", "ব্যবসা ও অর্থনীতি"),
    ACCIDENT_CRIME("Accident & Crime", "দুর্ঘটনা ও অপরাধ"),
    ACCIDENT_DISASTER("Accident & Fire", "দুর্ঘটনা ও আগুন"),
    CRIME_INVESTIGATION("Crime & Forensics", "অপরাধ ও তদন্ত"),
    POLITICS_DIPLOMACY("Politics & Border", "রাজনীতি ও কূটনীতি"),
    ECONOMY_TECH("Economy & Tech", "অর্থনীতি ও প্রযুক্তি"),
    WAR_CONFLICT("War & Conflict", "যুদ্ধ ও সংঘাত"),
    EDUCATION("Educational Explainer", "শিক্ষামূলক ব্যাখ্যা"),
    BREAKING_NEWS("Breaking News", "ব্রেকিং নিউজ")
}

enum class AutoVisualMode(val label: String, val bnLabel: String, val badge: String) {
    STICKER_TEXT("Motion Card + Text", "১. মোশন কার্ড ও টেক্সট", "MOTION"),
    PURE_VECTOR("Pure Vector", "২. শুধু ভেক্টর", "VECTOR"),
    ANIMATION_2D("2D Animation", "৩. ২ডি অ্যানিমেশন", "2D ANIM"),
    SVG_SCENE("SVG Vector", "৪. SVG দৃশ্য", "SVG"),
    VECTOR_STICKER_TEXT("Vector + Motion + Text", "৫. ভেক্টর+মোশন+টেক্সট", "V+M+T"),
    SMART_ALL_MIX("Smart All-in-One", "৬. অল মিক্স (সফট ২ডি)", "ALL MIX"),
    FACT_DOC_CINEMA("Fact-Doc Cinema (No Stickers)", "৭. ফ্যাক্ট সিনেমা (স্টিকার ছাড়া)", "FACT DOC"),
    CUSTOM_ELEMENTS_ONLY("My Uploaded Elements Only", "৮. শুধু আমার আপলোড এলিমেন্ট", "MY ASSETS")
}

enum class QuickSceneOverride(val bnLabel: String, val enLabel: String) {
    MAP("ম্যাপ", "Map"),
    QUOTE("উক্তি", "Quote"),
    STAT("সংখ্যা", "Stat"),
    CUSTOM("নিজস্ব ছবি", "Custom"),
    CLEAN("ক্লিন প্যানেল", "Clean")
}

enum class CameraPreset(val label: String, val bnLabel: String) {
    SLOW_ZOOM_IN("Slow Zoom In", "ধীর জুম-ইন"),
    PAN_LEFT_TO_RIGHT("Pan L→R", "প্যান বাম→ডান"),
    FOCUS_PULSE("Focus Pulse", "ফোকাস পালস"),
    HOLD_ZOOM("Hold-Zoom ≤1.06x", "হোল্ড-জুম ১.০৬x"),
    SPLIT_VS_COMPOSER("Split / VS", "স্প্লিট / VS")
}

data class SceneSlotConfig(
    val backgroundSlotId: String = "",
    val heroSubjectSlotId: String = "",
    val overlaySlotId: String = "",
    val captionLocked: Boolean = true,
    val cameraPreset: CameraPreset = CameraPreset.SLOW_ZOOM_IN,
    val splitLeftLabel: String = "",
    val splitRightLabel: String = "",
    val mapDistrictId: String = "",
    val mapRouteId: String = "",
    val lockedEntityKey: String = "",
    val usedEditorialFallback: Boolean = false
)

enum class SubtitleLineMode(val label: String) {
    ALL("All"),
    MONOLINE("Monoline"),
    MULTILINE("Multiline")
}

enum class SubtitlePresetStyle(
    val label: String,
    val isMultilinePreferred: Boolean,
    val defaultTextArgb: Long,
    val defaultHighlightArgb: Long,
    val defaultStrokeArgb: Long
) {
    HIGHLIGHTER_PEN("Highlighter Pen", true, 0xFFFFFFFFL, 0xFFB81D9EL, 0xFF0A0D14L),
    RANDOM_SCALE("Random Scale", true, 0xFFFFFFFFL, 0xFFE11D48L, 0xFF0A0D14L),
    CHAT_BUBBLES("Chat Bubbles", false, 0xFFFFFFFFL, 0xFF7C3AEDL, 0xFF0A0D14L),
    GHOSTED("Ghosted", false, 0xFFFFFFFFL, 0xFF0F131AL, 0xFF0A0D14L),
    CLASSIC_REVEAL("Classic Reveal", true, 0xFFFACC15L, 0xFF000000L, 0xFF000000L),
    QUIET_HEADLINE("Quiet Headline", false, 0xFFFFFFFFL, 0xFF141820L, 0xFF000000L),
    HEAVY("Heavy", false, 0xFFFACC15L, 0xFF000000L, 0xFF05070BL),
    MINIMAL("Minimal", false, 0xFFFFFFFFL, 0xFF000000L, 0xFF05070BL),
    DOC_WORD_BOX("Doc Word Box", false, 0xFFFFFFFFL, 0xFFFACC15L, 0xFF0A0D14L),
    KINETIC_NEON("Kinetic Neon", true, 0xFFFFFFFFL, 0xFF06B6D4L, 0xFF05070BL),
    MEME_IMPACT("Meme Impact", false, 0xFFFFFFFFL, 0xFFFACC15L, 0xFF000000L),
    ROAST_CRIMSON("Roast Crimson", true, 0xFFFFFFFFL, 0xFFE11D48L, 0xFF09050AL),
    DOC_YELLOW_STROKE("Doc Yellow Stroke", false, 0xFFFFE14DL, 0xFFE8A548L, 0xFF101A19L),
    CREAM_STORY_PILL("Cream Story Pill", true, 0xFF1F1A17L, 0xFF0F7A4DL, 0x00000000L),
    FACT_MINT_PILL("Fact Mint Pill", false, 0xFFE6EEF6L, 0xFF2EF2A7L, 0x00000000L),
    FACT_AMBER_PILL("Fact Amber Pill", false, 0xFFF4EFE4L, 0xFFFBBF24L, 0x00000000L),
    POLITICS_WHITE_PILL("Politics White Pill", false, 0xFF0F172AL, 0xFF16A34AL, 0x00000000L),
    DEFENSE_TACTICAL_BAR("Defense Tactical", true, 0xFFF8FAFCL, 0xFFEF4444L, 0xFF0A0D14L),
    EDITORIAL_GLASS_SPLIT("Editorial Glass", true, 0xFFFFFFFFL, 0xFF38BDF8L, 0xFF090D16L),
    ELI5_HIGHLIGHT_BOX("ELI5 Amber Box", false, 0xFFFFFFFFL, 0xFFF59E0BL, 0xFF141E1CL)
}

enum class SubtitleFontOption(val label: String) {
    HIND_SILIGURI("Hind Siliguri"),
    NOTO_SANS_BENGALI("Noto Sans Bengali"),
    KALPURUSH_SERIF("Kalpurush / Serif BN"),
    BARLOW_CONDENSED("News Condensed"),
    PLUS_JAKARTA("Clean Sans"),
    JETBRAINS_MONO("Broadcast Mono")
}

enum class SubtitleAnimation(val label: String) {
    NONE("Static"),
    POP_IN("Pop In"),
    WORD_HIGHLIGHT("Word Pulse"),
    TYPEWRITER("Typewriter"),
    SLIDE_UP("Slide Up"),
    FADE("Smooth Fade"),
    GLITCH_FLICKER("Glitch Pulse"),
    BOUNCE_WORD("Kinetic Bounce")
}

data class SubtitleCue(
    val id: String = UUID.randomUUID().toString(),
    val index: Int = 1,
    val startMs: Long,
    val endMs: Long,
    val text: String
)

data class SubtitleStyleConfig(
    val enabled: Boolean = true,
    val fileName: String = "",
    val preset: SubtitlePresetStyle = SubtitlePresetStyle.HIGHLIGHTER_PEN,
    val lineMode: SubtitleLineMode = SubtitleLineMode.MULTILINE,
    val font: SubtitleFontOption = SubtitleFontOption.HIND_SILIGURI,
    val animation: SubtitleAnimation = SubtitleAnimation.POP_IN,
    val textColorArgb: Long = 0xFFFFFFFFL,
    val highlightColorArgb: Long = 0xFFB81D9EL,
    val strokeColorArgb: Long = 0xFF0A0D14L,
    val fontSizeScale: Float = 1.0f,
    val yNorm: Float = 0.67f,
    val cues: List<SubtitleCue> = emptyList(),
    val gradient: GradientConfig = GradientConfig()
)

enum class StickerCategory(val label: String) {
    ALL("All"),
    STORYBOOK_2D("গল্প (৫ লক্ষ+)"),
    SOCIAL_BRANDS("Social & Brands"),
    BACKGROUNDS("Scene BGs"),
    MILITARY_BORDER("Border & Force"),
    WAR_FIGHT("War & Crash"),
    HEALTH_RESCUE("Rescue & Aid"),
    FAMILY_LIFE("Family & Grief"),
    GOV_CARD("Gov & Card"),
    ENERGY_INDUSTRY("Power & Gas"),
    BUSINESS_CORP("Business & Trade"),
    TECH_MONEY("Market & Tech"),
    CITY_ROAD("City & Infra"),
    WATER_SKY("Water & Sky"),
    HOUSE_NATURE("Hills & Nature"),
    RIVER_BOAT("River & Sea"),
    AIR_SKY("Air & Space"),
    PEOPLE_NEWS("People & Press"),
    CRIME_CONFLICT("Crime & Brawl"),
    ISLAMIC_CULTURE("Islamic & Faith"),
    MORAL_STORY_2D("Islamic & Moral 2D"),
    FACT_EXPLAINER_2D("Fact Explainer 2D"),
    POLITICAL_EXPLAINER_2D("নিউজ রাজনীতি"),
    DEFENSE_AVIATION_2D("Defense & Aero 2D"),
    ELI5_EXPLAINER_2D("ELI5 ২ডি"),
    FLAT_VECTOR_2D("ফ্ল্যাট ২ডি"),
    ADVANCED_2D("অ্যাডভান্স ২ডি"),
    SVG_VECTOR("SVG ২ডি"),
    FORCES_DEFENSE("Army & Navy"),
    DOODLE_VFX("Arrows & VFX"),
    CARTOON_SPOOKY("Satire & VFX"),
    TIME_EVENT("Time & Events"),
    ANIMALS("Animals"),
    SPORTS_EDU("Sports & Edu"),
    ALERT_SOCIAL("Broadcast & UI"),
    SOFT_EXPLAINER_2D("সফট এক্সপ্লেইনার ২ডি"),
    CIVIC_LAW_SECURITY("আইন, নিরাপত্তা ও সমাজ"),
    WORLD_GEO_DIPLOMACY("বিশ্ব ভূরাজনীতি ও ম্যাপ"),
    ECON_SOCIETY_FOOD("অর্থনীতি, সমাজ ও খাদ্য"),
    BD_MAP_ADMIN_NEWS("বাংলাদেশ ৬৪ জেলা ও প্রশাসন"),
    DOC_A_TO_Z("ডকুমেন্টারি A-Z")
}

enum class StickerMotion(val label: String) {
    FLOAT("Float"),
    BOUNCE("Bounce"),
    PULSE("Pulse"),
    FLY_ACROSS("Fly Across"),
    SHAKE("Urgent Shake"),
    POP_SPRING("Pop Spring"),
    SPIN_ORBIT("Spin Orbit"),
    SWING_PENDULUM("Swing"),
    ZOOM_SLAM("Zoom Slam"),
    HEARTBEAT_DOUBLE("Double Beat"),
    GLIDE_RISE("Glide Rise"),
    WIGGLE_JELLY("Jelly Wiggle")
}

enum class MotionCardStyle(val label: String) {
    NONE("Open Motion FX"),
    GLASS_PHOTO_CARD("Photo Card"),
    EDITORIAL_FRAME("Editorial Frame"),
    TACTICAL_HUD_CARD("Tactical HUD"),
    SPLIT_SPOTLIGHT_CARD("Spotlight Card"),
    ROAST_MEME_CARD("Roast Frame"),
    COMIC_POP_CARD("Comic Pop Card"),
    DOC_CHRONICLE_CARD("Doc Chronicle"),
    CYBER_KINETIC_CARD("Cyber Kinetic"),
    LUXURY_GOLD_CARD("Luxury Gold"),
    NEON_GLASS_HOLO("Holo Prism"),
    DOC_EDITORIAL_CLEAN("Doc Clean Scene"),
    CREAM_STORY_CARD("Cream Story Card"),
    FACT_HUD_CARD("Fact Explainer HUD"),
    POLITICAL_EDITORIAL_CARD("Politics Pastel Card"),
    DEFENSE_RADAR_HUD("Defense Radar HUD"),
    ELI5_CLEAN_VECTOR("ELI5 Flat Vector"),
    VECTOR_STAGE("Pure Vector Stage"),
    SVG_STAGE("SVG Vector Stage"),
    SOFT_MATTE_STAGE("Soft Matte Stage")
}

enum class AutoSfxKind(val label: String) {
    AUTO("Auto"),
    NONE("None"),
    WHOOSH_SWIPE("Whoosh Swipe"),
    POP_BUBBLE("Bubble Pop"),
    TECH_CHIME("Tech Chime"),
    ALERT_BUZZ("Alert / Cross"),
    DATA_TICK("Counter Tick"),
    IMPACT_BOOM("Doc Impact"),
    LAUGH_BOING("Comedy Boing"),
    RECORD_SCRATCH("Roast Scratch"),
    ISLAMIC_CHIME("Islamic Chime"),
    NEWS_STINGER("News Stinger"),
    VIRAL_RISER("Viral Riser"),
    DRAMATIC_HIT("Dramatic Hit"),
    PAPER_SLIDE("Paper Slide"),
    STAMP_THUD("Stamp Thud"),
    RADAR_PING("Radar Ping"),
    CLOCK_TICK("Clock Tick"),
    TENSION_PULSE("Tension Pulse"),
    MONEY_COUNT("Currency Tick")
}

enum class LayerBlendMode(val label: String) {
    NORMAL("Normal"),
    SCREEN("Screen"),
    ADD("Add Glow"),
    MULTIPLY("Multiply"),
    OVERLAY("Overlay"),
    DARKEN("Darken"),
    LIGHTEN("Lighten"),
    SOFT_LIGHT("Soft Light")
}

enum class VectorMorphShape(val label: String) {
    CIRCLE("Circle"),
    STAR("Star"),
    SHIELD("Shield"),
    CRESCENT("Crescent"),
    ARROW_RIGHT("Arrow"),
    DIAMOND("Diamond"),
    HEART("Heart"),
    HEXAGON("Hexagon"),
    SPEECH_BUBBLE("Bubble"),
    WAVE_BLOB("Blob")
}

enum class VectorPathPreset(val label: String) {
    NONE("No Curve Path"),
    PEN_CUSTOM("Custom Pen"),
    ARC_UP("Arc Up"),
    S_CURVE("S-Curve"),
    ORBIT_LOOP("Orbit Loop"),
    FIGURE_8("Figure-8"),
    BOUNCE_HOP("Bounce Hop")
}

data class PathAnchorPoint(
    val xNorm: Float,
    val yNorm: Float
)

enum class LayerBlurMode(val label: String) {
    STATIC("Fixed Blur"),
    RACK_FOCUS("Rack Focus"),
    BREATHE_PULSE("Breathe Pulse"),
    EXIT_FADE_BLUR("Fade Out Blur")
}

enum class GradientPreset(val label: String) {
    NONE("Solid Color"),
    CYBER_NEON_3("Cyber Neon"),
    GOLD_ROYAL_4("Royal Gold"),
    SUNSET_FIRE_3("Sunset Fire"),
    ISLAMIC_EMERALD_GOLD("Emerald Gold"),
    ROAST_CRIMSON_FLAME("Roast Flame"),
    VIRAL_PRISM_4("Viral Prism"),
    ARCTIC_CYAN_BLUE("Arctic Cyan")
}

enum class GradientAnimMode(val label: String) {
    STATIC("Static"),
    FLOW_SLIDE("Flow Slide"),
    ROTATE_SWEEP("Sweep Spin"),
    PULSE_RADIAL("Radial Pulse")
}

data class GradientConfig(
    val preset: GradientPreset = GradientPreset.NONE,
    val animMode: GradientAnimMode = GradientAnimMode.FLOW_SLIDE,
    val speed: Float = 1.0f,
    val angleDeg: Float = 35f,
    val applyToFill: Boolean = true,
    val applyToStroke: Boolean = false,
    val applyToText: Boolean = true
)

enum class AnimatedStickerKind(
    val title: String,
    val bnTitle: String,
    val category: StickerCategory,
    val defaultMotion: StickerMotion,
    val keywords: List<String>
) {
    // War, Clash, Accident, Injured, Killed
    EXPLOSION("Explosion Blast", "বিস্ফোরণ", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("blast", "explosion", "bomb", "বিস্ফোরণ", "বোমা", "হামলা", "আক্রমণ", "attack")),
    FIGHT_CLASH("Fight Clash", "সংঘর্ষ / লড়াই", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("fight", "clash", "war", "combat", "যুদ্ধ", "লড়াই", "সংঘর্ষ", "মারামারি", "সংঘাত", "ধস্তাধস্তি", "দাঙ্গা")),
    ACCIDENT_CRASH("Accident / Crash", "দুর্ঘটনা / এক্সিডেন্ট", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("accident", "crash", "collision", "wreck", "দুর্ঘটনা", "এক্সিডেন্ট", "অ্যাক্সিডেন্ট", "চাপা", "উল্টে", "ধাক্কা")),
    INJURED_MEDICAL("Injured / Wound", "আহত / চিকিৎসা", StickerCategory.WAR_FIGHT, StickerMotion.PULSE, listOf("injured", "wound", "hurt", "trauma", "আহত", "জখম", "দগ্ধ", "অসুস্থ", "জরুরি বিভাগ", "রক্তাক্ত")),
    CASUALTY_TRIBUTE("Killed / Mourning", "নিহত / শোক", StickerCategory.WAR_FIGHT, StickerMotion.FLOAT, listOf("killed", "dead", "death", "casualty", "martyr", "নিহত", "মৃত্যু", "মারা", "লাশ", "মরদেহ", "শোক", "প্রাণহানি", "শহীদ")),
    AMBULANCE_RESCUE("Ambulance Rescue", "অ্যাম্বুলেন্স / উদ্ধার", StickerCategory.WAR_FIGHT, StickerMotion.FLY_ACROSS, listOf("ambulance", "rescue", "paramedic", "অ্যাম্বুলেন্স", "উদ্ধার", "ফায়ার সার্ভিস")),
    RIOT_PROTEST("Protest / Rally", "বিক্ষোভ / ধর্মঘট", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("protest", "strike", "hartal", "boycott", "বিক্ষোভ", "ধর্মঘট", "অবরোধ", "হরতাল", "প্রতিবাদ")),
    TARGET_SCOPE("Crosshair Target", "গুলি / টার্গেট", StickerCategory.WAR_FIGHT, StickerMotion.PULSE, listOf("gun", "bullet", "shoot", "sniper", "target", "গুলি", "বন্দুক", "টার্গেট", "সেনা", "army", "military", "বিজিবি")),
    MISSILE_ROCKET("Missile Strike", "ক্ষেপণাস্ত্র", StickerCategory.WAR_FIGHT, StickerMotion.FLY_ACROSS, listOf("missile", "rocket", "strike", "ক্ষেপণাস্ত্র", "রকেট", "মিসাইল", "ড্রোন", "drone")),
    FIRE_FLAME("Raging Fire", "আগুন / অগ্নিকাণ্ড", StickerCategory.WAR_FIGHT, StickerMotion.PULSE, listOf("fire", "flame", "burn", "আগুন", "অগ্নিকাণ্ড", "দাবানল", "পুড়ে", "ভস্মীভূত")),
    SHIELD_DEFENSE("Police & Defense", "পুলিশ / নিরাপত্তা", StickerCategory.WAR_FIGHT, StickerMotion.BOUNCE, listOf("defense", "security", "police", "shield", "পুলিশ", "নিরাপত্তা", "প্রতিরক্ষা", "র‍্যাব", "আইনশৃঙ্খলা", "গ্রেপ্তার", "আটক")),
    EARTHQUAKE("Earthquake Tremor", "ভূমিকম্প", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("earthquake", "tremor", "quake", "ভূমিকম্প", "কম্পন", "ধস")),

    // Government, Parliament, Cards, Law
    GOVERNMENT_PARLIAMENT("Government / Parliament", "সরকার / সংসদ", StickerCategory.GOV_CARD, StickerMotion.PULSE, listOf("government", "parliament", "ministry", "minister", "cabinet", "সরকার", "সরকারি", "সংসদ", "মন্ত্রণালয়", "মন্ত্রী", "প্রধানমন্ত্রী", "উপদেষ্টা", "প্রজ্ঞাপন")),
    ID_CARD_PASSPORT("NID / Smart Card", "কার্ড / এনআইডি", StickerCategory.GOV_CARD, StickerMotion.BOUNCE, listOf("card", "nid", "passport", "smartcard", "visa", "ration", "atm", "কার্ড", "স্মার্টকার্ড", "এনআইডি", "ভাতা", "রেশন", "পাসপোর্ট", "ভিসা", "আইডি")),
    VOTE_ELECTION("Election / Vote", "নির্বাচন / ভোট", StickerCategory.GOV_CARD, StickerMotion.BOUNCE, listOf("vote", "election", "ballot", "poll", "ভোট", "নির্বাচন", "ব্যালট", "প্রার্থী", "কেন্দ্র")),
    COURT_JUSTICE("Court & Law", "আদালত / আইন", StickerCategory.GOV_CARD, StickerMotion.PULSE, listOf("court", "law", "judge", "verdict", "case", "আদালত", "আইন", "মামলা", "বিচার", "হাইকোর্ট", "রায়", "জামিন")),
    DOCUMENT_GAZETTE("Official Notice / Order", "নোটিশ / প্রজ্ঞাপন", StickerCategory.GOV_CARD, StickerMotion.FLOAT, listOf("notice", "order", "document", "report", "নোটিশ", "আদেশ", "তালিকা", "নথি", "বাজেট", "চুক্তিপত্র")),

    // Power, Electricity, Gas, Fuel, Industry
    ELECTRIC_POWER("Electricity / Power", "বিদ্যুৎ / লোডশেডিং", StickerCategory.ENERGY_INDUSTRY, StickerMotion.SHAKE, listOf("electric", "electricity", "power", "grid", "outage", "বিদ্যুৎ", "বিদ্যুত", "লোডশেডিং", "গ্রিড", "ট্রান্সফরমার", "সাবস্টেশন", "মিটার")),
    GAS_CYLINDER("Gas / Cylinder / Fuel", "গ্যাস / জ্বালানি", StickerCategory.ENERGY_INDUSTRY, StickerMotion.PULSE, listOf("gas", "lpg", "cylinder", "fuel", "oil", "petrol", "diesel", "গ্যাস", "সিলিন্ডার", "জ্বালানি", "তেল", "ডিজেল", "পেট্রোল", "পাইপলাইন")),
    FACTORY_INDUSTRY("Factory / Garments", "কারখানা / শিল্প", StickerCategory.ENERGY_INDUSTRY, StickerMotion.FLOAT, listOf("factory", "garments", "industry", "export", "worker", "কারখানা", "গার্মেন্টস", "শিল্প", "রপ্তানি", "পোশাক", "মিল")),
    SOLAR_ENERGY("Solar / Renewable", "সৌরবিদ্যুৎ / শক্তি", StickerCategory.ENERGY_INDUSTRY, StickerMotion.PULSE, listOf("solar", "renewable", "energy", "সৌর", "নবায়নযোগ্য", "শক্তি")),

    // Market, Goods, Charts, Money, Tech
    GOODS_MARKET("Goods / Commodities", "পণ্য / নিত্যপণ্য", StickerCategory.TECH_MONEY, StickerMotion.BOUNCE, listOf("goods", "product", "grocery", "rice", "onion", "commodity", "পণ্য", "দ্রব্য", "দ্রব্যমূল্য", "নিত্যপণ্য", "চাল", "ডাল", "পেঁয়াজ", "সবজি", "মালামাল")),
    CHART_UP("Rising Chart", "ঊর্ধ্বমুখী চার্ট", StickerCategory.TECH_MONEY, StickerMotion.BOUNCE, listOf("chart", "market", "economy", "price", "stock", "growth", "rise", "চার্ট", "বাজার", "দাম", "অর্থনীতি", "শেয়ার", "ব্যবসা", "প্রবৃদ্ধি", "রেকর্ড")),
    PRICE_DROP_CHART("Falling Chart / Loss", "দরপতন / ক্ষতি চার্ট", StickerCategory.TECH_MONEY, StickerMotion.SHAKE, listOf("loss", "drop", "fall", "crash", "deficit", "কমেছে", "দরপতন", "ক্ষতি", "লোকসান", "হ্রাস", "ঘাটতি")),
    PIE_STATS_CHART("Survey / Data Stats", "জরিপ / পরিসংখ্যান", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("survey", "data", "percent", "stats", "statistics", "জরিপ", "পরিসংখ্যান", "শতাংশ", "গবেষণা", "রিপোর্ট")),
    INFLATION_TAG("Price Hike Tag", "মূল্যবৃদ্ধি / ট্যাক্স", StickerCategory.TECH_MONEY, StickerMotion.BOUNCE, listOf("tax", "vat", "inflation", "cost", "fee", "মূল্যবৃদ্ধি", "ভ্যাট", "কর", "ট্যাক্স", "ভাড়া", "বেড়েছে")),
    MONEY_COIN("Taka / Bank / Finance", "টাকা / ব্যাংক", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("money", "bank", "taka", "dollar", "loan", "remittance", "টাকা", "ব্যাংক", "কোটি", "অর্থ", "ডলার", "ঋণ", "রেমিট্যান্স")),
    TECH_CHIP("AI & Tech", "প্রযুক্তি / মোবাইল", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("tech", "ai", "digital", "phone", "internet", "প্রযুক্তি", "ডিজিটাল", "মোবাইল", "ইন্টারনেট", "কম্পিউটার", "অ্যাপ")),
    CYBER_HACK("Cyber / Scam Alert", "সাইবার / প্রতারণা", StickerCategory.TECH_MONEY, StickerMotion.SHAKE, listOf("cyber", "hack", "scam", "fraud", "hacking", "সাইবার", "হ্যাক", "হ্যাকিং", "প্রতারণা", "জালিয়াতি")),

    // Islamic & Culture
    MOSQUE_ISLAMIC("Mosque / Islamic", "ইসলামিক / মসজিদ", StickerCategory.ISLAMIC_CULTURE, StickerMotion.FLOAT, listOf("islamic", "islam", "mosque", "masjid", "namaz", "waz", "muslim", "ইসলাম", "ইসলামিক", "ইসলামী", "মসজিদ", "নামাজ", "জুম্মা", "ওয়াজ", "মাদ্রাসা", "ধর্ম")),
    CRESCENT_RAMADAN("Crescent / Eid / Hajj", "চাঁদ / ঈদ / রমজান", StickerCategory.ISLAMIC_CULTURE, StickerMotion.PULSE, listOf("eid", "ramadan", "hajj", "moon", "crescent", "iftar", "ঈদ", "রমজান", "রোজা", "ইফতার", "হজ্ব", "হজ", "চাঁদ", "কুরবানি")),

    // Air & Sky
    AIRPLANE("Jet Airplane", "বিমান / প্লেন", StickerCategory.AIR_SKY, StickerMotion.FLY_ACROSS, listOf("plane", "airplane", "flight", "airport", "jet", "বিমান", "প্লেন", "ফ্লাইট", "বিমানবন্দর", "শাহজালাল", "আকাশ")),
    HELICOPTER("Chopper Helicopter", "হেলিকপ্টার", StickerCategory.AIR_SKY, StickerMotion.FLOAT, listOf("helicopter", "chopper", "হেলিকপ্টার")),
    SATELLITE("News Satellite", "স্যাটেলাইট", StickerCategory.AIR_SKY, StickerMotion.FLOAT, listOf("satellite", "signal", "broadcast", "স্যাটেলাইট", "সংযোগ", "নেটওয়ার্ক")),

    // River & Boat
    RIVER_LAUNCH("River Launch", "লঞ্চ / ফেরি", StickerCategory.RIVER_BOAT, StickerMotion.FLOAT, listOf("launch", "ferry", "ship", "steamer", "port", "লঞ্চ", "ফেরি", "জাহাজ", "টার্মিনাল", "সদরঘাট", "বন্দর")),
    WOODEN_BOAT("River Boat", "নৌকা", StickerCategory.RIVER_BOAT, StickerMotion.FLOAT, listOf("boat", "fishing", "নৌকা", "ট্রলার", "মাঝি")),
    RIVER_WAVES("River / Flood", "নদী / বন্যা", StickerCategory.RIVER_BOAT, StickerMotion.FLOAT, listOf("river", "flood", "water", "sea", "padma", "meghna", "jamuna", "নদী", "বন্যা", "পানি", "পদ্মা", "মেঘনা", "যমুনা", "সাগর")),

    // City & Road
    CITY_SKYLINE("City Skyline", "শহর / ঢাকা", StickerCategory.CITY_ROAD, StickerMotion.PULSE, listOf("city", "dhaka", "urban", "capital", "metro", "শহর", "ঢাকা", "রাজধানী", "নগর", "চট্টগ্রাম", "সিলেট")),
    SPEED_CAR("Car / Private Vehicle", "গাড়ি", StickerCategory.CITY_ROAD, StickerMotion.FLY_ACROSS, listOf("car", "auto", "vehicle", "truck", "গাড়ি", "প্রাইভেটকার", "ট্রাক", "মোটরসাইকেল", "যানবাহন")),
    CITY_BUS("City Bus", "বাস", StickerCategory.CITY_ROAD, StickerMotion.FLY_ACROSS, listOf("bus", "transport", "বাস", "পরিবহন", "যাত্রী")),
    METRO_TRAIN("Metro / Train", "রেল / মেট্রোরেল", StickerCategory.CITY_ROAD, StickerMotion.FLY_ACROSS, listOf("train", "metro", "rail", "স্টেশন", "ট্রেন", "রেল", "মেট্রোরেল")),
    HIGHWAY_ROAD("Highway Road", "রাস্তা / সড়ক", StickerCategory.CITY_ROAD, StickerMotion.FLOAT, listOf("road", "street", "highway", "traffic", "রাস্তা", "সড়ক", "মহাসড়ক", "যানজট", "ফুটপাত")),
    BRIDGE_ARCH("Padma Bridge", "সেতু / ব্রিজ", StickerCategory.CITY_ROAD, StickerMotion.FLOAT, listOf("bridge", "flyover", "সেতু", "ব্রিজ", "ফ্লাইওভার")),

    // House & Nature
    HOUSE_HOME("Modern House", "বাড়ি / ভবন", StickerCategory.HOUSE_NATURE, StickerMotion.BOUNCE, listOf("house", "home", "building", "apartment", "বাড়ি", "ঘর", "ঘরবাড়ি", "ভবন", "বাসা", "ফ্ল্যাট")),
    VILLAGE_HUT("Village Home", "গ্রাম / ঘরবাড়ি", StickerCategory.HOUSE_NATURE, StickerMotion.FLOAT, listOf("village", "rural", "গ্রাম", "কুঁড়েঘর", "বসতি", "উপজেলা", "জেলা")),
    HOSPITAL("Hospital Care", "হাসপাতাল", StickerCategory.HOUSE_NATURE, StickerMotion.PULSE, listOf("hospital", "clinic", "patient", "doctor", "হাসপাতাল", "রোগী", "চিকিৎসা", "স্বাস্থ্য", "মেডিকেল")),
    GREEN_TREE("Green Trees", "গাছপালা / বন", StickerCategory.HOUSE_NATURE, StickerMotion.FLOAT, listOf("tree", "forest", "green", "nature", "plant", "গাছ", "গাছপালা", "বন", "প্রকৃতি", "পরিবেশ", "বাগান")),
    AGRICULTURE_CROP("Agriculture / Rice", "কৃষি / ফসল", StickerCategory.HOUSE_NATURE, StickerMotion.FLOAT, listOf("farm", "farmer", "crop", "rice", "harvest", "কৃষি", "কৃষক", "ফসল", "ধান", "চাষ", "খেত")),
    SUN_SHINE("Bright Sun / Heat", "সূর্য / তাপপ্রবাহ", StickerCategory.HOUSE_NATURE, StickerMotion.PULSE, listOf("sun", "heat", "summer", "weather", "সূর্য", "রোদ", "তাপমাত্রা", "তাপপ্রবাহ", "গ্রীষ্ম", "আবহাওয়া")),
    STORM_RAIN("Rain & Storm", "বৃষ্টি / ঝড়", StickerCategory.HOUSE_NATURE, StickerMotion.SHAKE, listOf("rain", "storm", "cyclone", "lightning", "বৃষ্টি", "ঝড়", "ঘূর্ণিঝড়", "বজ্রপাত", "কালবৈশাখী")),

    // People, Jobs & News
    JOB_CAREER("Job / Recruitment", "চাকরি / নিয়োগ", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("job", "career", "vacancy", "salary", "office", "employ", "চাকরি", "চাকরী", "নিয়োগ", "বেতন", "কর্মসংস্থান", "অফিস", "বিসিএস", "আবেদন")),
    MAN_ANCHOR("Man / Reporter", "মানুষ / রিপোর্টার", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("man", "person", "reporter", "anchor", "speaker", "মানুষ", "লোক", "ব্যক্তি", "রিপোর্টার", "বক্তা")),
    CROWD_PEOPLE("People Crowd", "জনতা / মিছিল", StickerCategory.PEOPLE_NEWS, StickerMotion.PULSE, listOf("crowd", "people", "public", "rally", "জনতা", "মানুষজন", "সমাবেশ", "মিছিল", "জনগণ", "নাগরিক")),
    MICROPHONE("News Mic", "বক্তব্য / সংবাদ", StickerCategory.PEOPLE_NEWS, StickerMotion.PULSE, listOf("speech", "interview", "press", "mic", "বক্তব্য", "সংবাদ", "ব্রিফিং", "সাক্ষাৎকার", "মাইক")),
    HANDSHAKE("Agreement Deal", "চুক্তি / বৈঠক", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("deal", "meeting", "summit", "চুক্তি", "বৈঠক", "সম্মেলন", "আলোচনা")),
    HEART_DONATE("Relief / Aid / Help", "সাহায্য / ত্রাণ", StickerCategory.PEOPLE_NEWS, StickerMotion.PULSE, listOf("relief", "aid", "help", "donate", "ত্রাণ", "সাহায্য", "সহায়তা", "অনুদান", "মানবিক")),

    // Sports & Education
    EDUCATION_BOOK("Education / Exam", "শিক্ষা / পরীক্ষা", StickerCategory.SPORTS_EDU, StickerMotion.BOUNCE, listOf("school", "college", "university", "exam", "student", "শিক্ষা", "স্কুল", "কলেজ", "বিশ্ববিদ্যালয়", "পরীক্ষা", "ফলাফল", "ছাত্র", "শিক্ষার্থী")),
    SPORTS_TROPHY("Sports / Cricket", "খেলা / ক্রিকেট", StickerCategory.SPORTS_EDU, StickerMotion.BOUNCE, listOf("cricket", "football", "match", "win", "goal", "trophy", "খেলা", "ক্রিকেট", "ফুটবল", "ম্যাচ", "গোল", "টুর্নামেন্ট", "বাংলাদেশ দল")),

    // Animals
    FLYING_BIRDS("Flying Birds", "পাখি", StickerCategory.ANIMALS, StickerMotion.FLY_ACROSS, listOf("bird", "eagle", "flock", "পাখি", "কবুতর", "বক")),
    SWIMMING_FISH("River Fish", "মাছ / ইলিশ", StickerCategory.ANIMALS, StickerMotion.FLOAT, listOf("fish", "hilsha", "মাছ", "ইলিশ", "মৎস্য")),
    WILD_ANIMAL("Tiger / Animal", "পশু / বাঘ", StickerCategory.ANIMALS, StickerMotion.BOUNCE, listOf("animal", "tiger", "lion", "wildlife", "sundarbans", "পশু", "প্রাণী", "বাঘ", "হরিণ", "সুন্দরবন", "গরু")),

    // Alert, Social & Random Keyword Kinetic Card
    BREAKING_SIREN("Breaking Siren", "জরুরি সতর্কতা", StickerCategory.ALERT_SOCIAL, StickerMotion.SHAKE, listOf("alert", "warning", "breaking", "emergency", "সতর্কতা", "জরুরি", "বিপদ", "হুঁশিয়ারি", "ব্রেকিং")),
    SUBSCRIBE_CTA("Subscribe Bell", "সাবস্ক্রাইব", StickerCategory.ALERT_SOCIAL, StickerMotion.BOUNCE, listOf("subscribe", "follow", "like", "channel", "সাবস্ক্রাইব", "শেয়ার", "ফলো", "চ্যানেল")),

    // Crime, Knife (চাকু) & Brawl (মারামারি)
    KNIFE_DAGGER("Knife / Weapon", "চাকু / ছুরি", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("knife", "dagger", "blade", "stab", "weapon", "চাকু", "ছুরি", "চাপাতি", "ধারালো", "কোপ", "ছিনতাই", "দেশীয় অস্ত্র")),
    PUNCH_BRAWL("Fight / Brawl", "মারামারি / হাতাহাতি", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("brawl", "punch", "beat", "fighting", "scuffle", "মারামারি", "হাতাহাতি", "ঘুষি", "লাঠিসোটা", "ধাওয়া", "গণপিটুনি", "ভাঙচুর")),
    HANDCUFFS_ARREST("Arrest / Handcuffs", "গ্রেপ্তার / হাতকড়া", StickerCategory.CRIME_CONFLICT, StickerMotion.PULSE, listOf("arrest", "handcuffs", "jail", "prison", "crime", "গ্রেপ্তার", "হাতকড়া", "কারাগার", "অপরাধ", "আটক", "ডাকাতি", "চুরি")),
    CCTV_CAMERA("CCTV / Surveillance", "সিসিটিভি / নজরদারি", StickerCategory.CRIME_CONFLICT, StickerMotion.FLOAT, listOf("cctv", "surveillance", "camera", "monitor", "সিসিটিভি", "নজরদারি", "ফুটেজ", "তদন্ত")),

    // Business & Corporate Trade
    BUSINESS_OFFICE("Business / Corporate", "ব্যবসা / অফিস", StickerCategory.BUSINESS_CORP, StickerMotion.BOUNCE, listOf("business", "corporate", "company", "office", "startup", "ব্যবসা", "কোম্পানি", "বাণিজ্য", "প্রতিষ্ঠান", "অফিস", "উদ্যোক্তা", "বিনিয়োগ")),
    ECOMMERCE_CART("E-Commerce / Retail", "ই-কমার্স / শপিং", StickerCategory.BUSINESS_CORP, StickerMotion.FLY_ACROSS, listOf("ecommerce", "shop", "store", "retail", "buy", "order", "ই-কমার্স", "কেনাকাটা", "অনলাইন শপ", "দোকান", "বিক্রি")),
    GLOBE_TRADE("Global Trade / Export", "বিশ্ব বাণিজ্য / রপ্তানি", StickerCategory.BUSINESS_CORP, StickerMotion.FLOAT, listOf("export", "import", "global", "trade", "world", "আমদানি", "রপ্তানি", "বিশ্ব বাণিজ্য", "আন্তর্জাতিক", "বন্দর")),
    DELIVERY_PARCEL("Delivery / Logistics", "ডেলিভারি / পার্সেল", StickerCategory.BUSINESS_CORP, StickerMotion.FLY_ACROSS, listOf("delivery", "parcel", "courier", "logistics", "cargo", "ডেলিভারি", "পার্সেল", "কুরিয়ার", "পণ্য পরিবহন")),

    // Deep Technology, AI, Cloud & Gadgets
    LAPTOP_CODE("Laptop / Software", "ল্যাপটপ / কোডিং", StickerCategory.TECH_MONEY, StickerMotion.FLOAT, listOf("laptop", "coding", "software", "computer", "developer", "ল্যাপটপ", "কম্পিউটার", "সফটওয়্যার", "কোডিং", "ওয়েবসাইট")),
    AI_ROBOT("AI & Robotics", "এআই / রোবট", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("robot", "ai", "automation", "chatbot", "machine", "এআই", "রোবট", "কৃত্রিম বুদ্ধিমত্তা", "অটোমেশন")),
    CLOUD_SERVER("Cloud & Data Server", "ক্লাউড / সার্ভার", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("cloud", "server", "database", "hosting", "data", "ক্লাউড", "সার্ভার", "ডেটা", "ইন্টারনেট")),
    DRONE_TECH("Drone / Tech Cam", "ড্রোন / টেকনোলজি", StickerCategory.TECH_MONEY, StickerMotion.FLOAT, listOf("drone", "uav", "quadcopter", "tech", "ড্রোন", "টেক", "প্রযুক্তি", "ক্যামেরা")),
    WIFI_5G("5G / WiFi Network", "৫জি / নেটওয়ার্ক", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("wifi", "5g", "telecom", "network", "broadband", "ওয়াইফাই", "৫জি", "নেটওয়ার্ক", "ব্রডব্যান্ড", "সিম")),

    // Water & Sky Dedicated Shapes
    WATER_DROP("Water / Supply", "পানি / জল", StickerCategory.WATER_SKY, StickerMotion.BOUNCE, listOf("water", "drinking", "drop", "tank", "wasa", "পানি", "জল", "পানীয়", "ওয়াসা", "নলকূপ", "ট্যাংকার")),
    FLOOD_SUBMERGE("Flood / Waterlogging", "বন্যা / জলাবদ্ধতা", StickerCategory.WATER_SKY, StickerMotion.SHAKE, listOf("flood", "submerge", "waterlogging", "deluge", "বন্যা", "জলাবদ্ধতা", "প্লাবন", "ডুবে", "তলিয়ে", "নদীভাঙন")),
    DAM_WATERFALL("Dam / Waterfall", "বাঁধ / জলপ্রপাত", StickerCategory.WATER_SKY, StickerMotion.FLOAT, listOf("dam", "waterfall", "hydro", "cascade", "বাঁধ", "স্লুইসগেট", "ঝরনা", "জলপ্রপাত", "খাল")),
    SKY_CLOUDS("Sky & Clouds", "আকাশ / মেঘ", StickerCategory.WATER_SKY, StickerMotion.FLOAT, listOf("sky", "cloud", "atmosphere", "breeze", "আকাশ", "মেঘ", "মেঘলা", "বাতাস", "নীল আকাশ")),
    MOON_STARS("Night Sky / Moon", "রাতের আকাশ / চাঁদ-তারা", StickerCategory.WATER_SKY, StickerMotion.FLOAT, listOf("night", "stars", "moonlight", "cosmos", "রাত", "রাতের আকাশ", "চাঁদ", "তারা", "নক্ষত্র")),
    RAINBOW_SKY("Rainbow / Clear Sky", "রংধনু / স্বচ্ছ আকাশ", StickerCategory.WATER_SKY, StickerMotion.PULSE, listOf("rainbow", "horizon", "sunrise", "sunset", "রংধনু", "রৌদ্রোজ্জ্বল", "সূর্যোদয়", "সূর্যাস্ত")),
    ROCKET_SPACE("Space / Rocket", "মহাকাশ / রকেট", StickerCategory.AIR_SKY, StickerMotion.FLY_ACROSS, listOf("rocket", "space", "launch", "orbit", "nasa", "মহাকাশ", "রকেট", "কক্ষপথ", "উৎক্ষেপণ")),

    // Diverse People (মানুষ) & Professions
    WOMAN_PERSON("Woman / Citizen", "নারী / মহিলা", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("woman", "female", "lady", "mother", "girl", "নারী", "মহিলা", "মা", "মেয়ে", "ছাত্রী", "কর্মজীবী নারী")),
    FAMILY_GROUP("Family / Parents", "পরিবার / মা-বাবা-শিশু", StickerCategory.FAMILY_LIFE, StickerMotion.FLOAT, listOf("family", "child", "parents", "kids", "মানুষ", "পরিবার", "শিশু", "সন্তান", "মা-বাবা", "স্বজন")),
    WORKER_HELMET("Worker / Labor", "শ্রমিক / কর্মী", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("worker", "labor", "engineer", "mason", "শ্রমিক", "মজুর", "নির্মাণকর্মী", "কারিগর", "ইঞ্জিনিয়ার")),
    DOCTOR_NURSE("Doctor / Medical Staff", "ডাক্তার / নার্স", StickerCategory.HEALTH_RESCUE, StickerMotion.PULSE, listOf("doctor", "nurse", "surgeon", "physician", "ডাক্তার", "চিকিৎসক", "নার্স", "স্বাস্থ্যকর্মী")),
    STUDENT_YOUTH("Student / Youth", "ছাত্র / তরুণ", StickerCategory.SPORTS_EDU, StickerMotion.BOUNCE, listOf("student", "youth", "graduate", "teen", "ছাত্র", "শিক্ষার্থী", "তরুণ", "যুবক", "ক্যাম্পাস")),

    // Medicine, Food, Camera & Audio Media
    MEDICINE_PILL("Medicine / Pharmacy", "ওষুধ / চিকিৎসা", StickerCategory.HEALTH_RESCUE, StickerMotion.PULSE, listOf("medicine", "pill", "tablet", "pharmacy", "vaccine", "ওষুধ", "ট্যাবলেট", "ফার্মেসি", "ভ্যাকসিন", "টিকা")),
    FOOD_PLATE("Food / Kitchen / Meal", "খাবার / খাদ্য", StickerCategory.TECH_MONEY, StickerMotion.BOUNCE, listOf("food", "meal", "rice", "restaurant", "kitchen", "খাবার", "খাদ্য", "ভাত", "বিরিয়ানি", "হোটেল", "রেস্তোরাঁ")),
    CAMERA_MEDIA("Camera / Photojournalism", "ক্যামেরা / মিডিয়া", StickerCategory.PEOPLE_NEWS, StickerMotion.PULSE, listOf("camera", "photo", "media", "video", "studio", "ক্যামেরা", "ছবি", "ভিডিও", "মিডিয়া", "সাংবাদিকতা")),
    MUSIC_AUDIO("Audio / Voice / Sound", "অডিও / ভয়েস", StickerCategory.ALERT_SOCIAL, StickerMotion.PULSE, listOf("audio", "voice", "music", "sound", "podcast", "অডিও", "ভয়েস", "মিউজিক", "গান", "শব্দ", "কণ্ঠ")),

    // Arrows, Doodles, Censored, Reactions, Symbols, Countdown, Celebration, Glitch, Light
    ARROW_POINTER("Arrow / Pointer", "তীর / নির্দেশক", StickerCategory.DOODLE_VFX, StickerMotion.BOUNCE, listOf("arrow", "pointer", "direction", "next", "তীর", "নির্দেশ", "অ্যারো")),
    DOODLE_SCRIBBLE("Doodle / Scribble", "ডুডল / স্কেচ", StickerCategory.DOODLE_VFX, StickerMotion.FLOAT, listOf("doodle", "sketch", "scribble", "underline", "ডুডল", "দাগ", "হাইলাইট")),
    CENSORED_BAR("Censored / Redact", "সেন্সরড / গোপন", StickerCategory.DOODLE_VFX, StickerMotion.SHAKE, listOf("censored", "redact", "blur", "secret", "সেন্সরড", "গোপন", "ব্লার")),
    REACTION_EMOJI("Reaction Emoji", "রিয়্যাকশন / ইমোজি", StickerCategory.CARTOON_SPOOKY, StickerMotion.BOUNCE, listOf("reaction", "emoji", "shock", "wow", "angry", "রিয়্যাকশন", "ইমোজি", "অবাক")),
    SYMBOL_BADGE("Symbol / Icon", "সিম্বল / প্রতীক", StickerCategory.DOODLE_VFX, StickerMotion.PULSE, listOf("symbol", "sign", "icon", "mark", "সিম্বল", "প্রতীক", "চিহ্ন")),
    COUNTDOWN_TIMER("Countdown 3-2-1", "কাউন্টডাউন / টাইমার", StickerCategory.TIME_EVENT, StickerMotion.PULSE, listOf("countdown", "timer", "321", "কাউন্টডাউন", "অপেক্ষা")),
    CELEBRATION_CONFETTI("Celebration / Party", "উদযাপন / সেলিব্রেশন", StickerCategory.TIME_EVENT, StickerMotion.BOUNCE, listOf("celebration", "confetti", "party", "win", "সেলিব্রেশন", "উদযাপন", "আনন্দ", "উৎসব")),
    GLITCH_VFX("Glitch / Signal VFX", "গ্লিচ / সিগন্যাল", StickerCategory.DOODLE_VFX, StickerMotion.SHAKE, listOf("glitch", "vhs", "static", "error", "গ্লিচ", "সিগন্যাল", "ঝিরঝির")),
    LIGHT_FLARE("Light / Idea Glow", "লাইট / আলোকরশ্মি", StickerCategory.DOODLE_VFX, StickerMotion.PULSE, listOf("light", "bulb", "glow", "flare", "spotlight", "লাইট", "আলো", "বাল্ব")),
    WEIRD_SOUND_SFX("Weird Sound / SFX", "অদ্ভুত শব্দ / সাউন্ড", StickerCategory.CARTOON_SPOOKY, StickerMotion.SHAKE, listOf("weird sound", "sfx", "sound effect", "noise", "অদ্ভুত শব্দ", "অদ্ভুত", "শব্দ", "সাউন্ড")),

    // Comic, Cartoon, Ghost/Spooky, Nursing, Energy
    COMIC_POP_TEXT("Comic Pop Burst", "কমিক বাবল / বুম", StickerCategory.CARTOON_SPOOKY, StickerMotion.BOUNCE, listOf("comic", "boom", "pow", "bang", "কমিক", "কার্টুন বাবল")),
    GHOST_SPOOKY("Ghost / Spooky", "ভূত / রহস্যময়", StickerCategory.CARTOON_SPOOKY, StickerMotion.FLOAT, listOf("ghost", "spooky", "haunted", "horror", "ভূত", "ভুত", "ভৌতিক", "অলৌকিক", "রহস্য")),
    CARTOON_HERO("Cartoon Character", "কার্টুন চরিত্র", StickerCategory.CARTOON_SPOOKY, StickerMotion.BOUNCE, listOf("cartoon", "toon", "animation", "কার্টুন", "অ্যানিমেশন")),
    NURSING_CAP("Nursing / Healthcare", "নার্সিং / সেবা", StickerCategory.HEALTH_RESCUE, StickerMotion.PULSE, listOf("nursing", "nurse", "care", "injection", "নার্সিং", "নার্স", "সেবা")),
    ENERGY_BATTERY("Energy / Power Boost", "এনার্জি / শক্তি", StickerCategory.ENERGY_INDUSTRY, StickerMotion.PULSE, listOf("energy", "battery", "boost", "charge", "এনার্জি", "ব্যাটারি", "শক্তি")),

    // Islamic Huzur, Crime Thief/Terror/Extortion, Presenter, Army/Navy/Drone Strike, Charity, Announce, Encroach, Time/ML
    HUZUR_SCHOLAR("Islamic Scholar / Huzur", "হুজুর / আলেম", StickerCategory.ISLAMIC_CULTURE, StickerMotion.FLOAT, listOf("huzur", "imam", "maulana", "scholar", "হুজুর", "আলেম", "মাওলানা", "ইমাম", "বক্তা")),
    THIEF_MASKED("Thief / Robber", "চোর / ডাকাত", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("thief", "robber", "burglar", "mask", "চোর", "ডাকাত", "চুরি", "ডাকাতি")),
    TERROR_DANGER("Terror / Extortion / Tender", "সন্ত্রাসী / চাঁদাবাজি / টেন্ডারবাজি", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("terrorist", "extortion", "tender", "mafia", "সন্ত্রাসী", "সন্ত্রাস", "চাঁদাবাজি", "টেন্ডারবাজি", "দখলদার")),
    NEWS_PRESENTER("News Presenter / Anchor", "নিউজ প্রেজেন্টার / উপস্থাপক", StickerCategory.PEOPLE_NEWS, StickerMotion.PULSE, listOf("presenter", "news anchor", "host", "নিউজ প্রেজেন্টার", "উপস্থাপক", "সংবাদ পাঠক")),
    ARMY_TANK("Army / Land Force", "সেনাবাহিনী / ট্যাংক", StickerCategory.FORCES_DEFENSE, StickerMotion.FLY_ACROSS, listOf("army", "tank", "troops", "military", "সেনাবাহিনী", "সেনা", "ট্যাংক", "সৈন্য")),
    NAVY_WARSHIP("Navy / Warship", "নৌবাহিনী / যুদ্ধজাহাজ", StickerCategory.FORCES_DEFENSE, StickerMotion.FLOAT, listOf("navy", "warship", "submarine", "নৌবাহিনী", "নৌসেনা", "যুদ্ধজাহাজ", "সাবমেরিন")),
    DRONE_STRIKE("Drone Strike / Attack", "ড্রোন হামলা / স্ট্রাইক", StickerCategory.FORCES_DEFENSE, StickerMotion.SHAKE, listOf("drone strike", "drone attack", "uav strike", "ড্রোন হামলা", "ড্রোন আক্রমণ")),
    CHARITY_DONATE("Charity / Donation Drive", "দান কর্মসূচি / সহায়তা", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("charity", "donate", "donation", "দান", "দান কর্মসূচি", "যাকাত", "সাদকা")),
    ANNOUNCEMENT_HORN("Official Announcement", "ঘোষণা / মাইকিং", StickerCategory.GOV_CARD, StickerMotion.PULSE, listOf("announcement", "declare", "notice", "ঘোষণা", "মাইকিং", "বিজ্ঞপ্তি")),
    OCCUPATION_FLAG("Occupation / Eviction", "দখল / উচ্ছেদ", StickerCategory.CITY_ROAD, StickerMotion.SHAKE, listOf("occupy", "grab", "eviction", "bulldozer", "দখল", "অবৈধ দখল", "উচ্ছেদ")),
    CALENDAR_YEAR("Day / Month / Year", "দিন / মাস / বছর", StickerCategory.TIME_EVENT, StickerMotion.BOUNCE, listOf("day", "month", "year", "calendar", "anniversary", "দিন", "মাস", "বছর", "তারিখ", "ক্যালেন্ডার")),
    TIME_MACHINE("Time Machine / Clock", "টাইম মেশিন / সময়", StickerCategory.TIME_EVENT, StickerMotion.PULSE, listOf("time machine", "clock", "portal", "history", "টাইম মেশিন", "সময়", "ঘড়ি", "অতীত", "ভবিষ্যৎ")),
    ML_NEURAL_NET("Machine Learning / AI", "মেশিন লার্নিং / নেটওয়ার্ক", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("machine learning", "neural", "deep learning", "মেশিন লার্নিং", "লার্নিং", "নিউরাল")),

    // Auto Documentary Storytelling Visuals (10 new primitives)
    MAP_PIN_ROUTE("Border Route Map", "সীমান্ত ম্যাপ ও রুট", StickerCategory.MILITARY_BORDER, StickerMotion.PULSE, listOf("map", "route", "border", "location", "territory", "gps", "ম্যাপ", "মানচিত্র", "সীমান্ত", "এলাকা", "অঞ্চল", "রুট", "বান্দরবান", "রুমা")),
    HOURGLASS_SAND("Time Elapsed Hourglass", "সময় গণনা / বালিঘড়ি", StickerCategory.TIME_EVENT, StickerMotion.FLOAT, listOf("hourglass", "waiting", "delay", "pending", "deadline", "duration", "বালিঘড়ি", "অপেক্ষা", "দীর্ঘ সময়", "বিলম্ব", "এখনো", "দীর্ঘ বিলম্ব")),
    JUSTICE_SCALE("Justice & Truth Scale", "ন্যায়বিচার / তদন্ত", StickerCategory.GOV_CARD, StickerMotion.FLOAT, listOf("justice", "scale", "truth", "probe", "inquiry", "verdict", "বিচার", "ন্যায়বিচার", "দাঁড়িপাল্লা", "তদন্ত", "সুষ্ঠু বিচার", "সত্য", "অধিকার")),
    STAMP_REJECT_X("Denied / Unresolved Mark", "নাকচ / জানা যায়নি", StickerCategory.ALERT_SOCIAL, StickerMotion.SHAKE, listOf("reject", "denied", "false", "unknown", "unresolved", "unidentified", "cancel", "নাকচ", "বাতিল", "জানা যায়নি", "অজ্ঞাত", "বন্ধ")),
    ROAD_EXCAVATOR("Construction / Road Work", "সড়ক নির্মাণ / খনন", StickerCategory.CITY_ROAD, StickerMotion.BOUNCE, listOf("excavator", "construction", "highway work", "infrastructure", "project", "নির্মাণ", "প্রকল্প", "সড়ক নির্মাণ", "ভেকু", "খনন", "মেরামত")),
    SUMMIT_FLAG("National Flag & Pride", "পতাকা / রাষ্ট্রীয় মর্যাদা", StickerCategory.FORCES_DEFENSE, StickerMotion.FLOAT, listOf("flag", "national flag", "patriot", "state honor", "salute", "border guard", "পতাকা", "রাষ্ট্রীয় মর্যাদা", "জাতীয় পতাকা", "বিজিবি", "সম্মান")),
    SOLDIER_PATROL("Armed Forces Patrol", "সশস্ত্র টহল / অভিযান", StickerCategory.FORCES_DEFENSE, StickerMotion.FLY_ACROSS, listOf("patrol", "guard", "convoy", "commandos", "battalion", "টহল", "অভিযান", "বাহিনী সদস্য", "সৈনিক", "কমান্ডো", "মোতায়েন")),
    AMBUSH_RADAR("Ambush & Threat Radar", "অতর্কিত হামলা / রাডার", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("ambush", "trap", "preplanned", "threat", "radar", "conflict", "অতর্কিত", "পূর্বপরিকল্পিত", "ফাঁদ", "সশস্ত্র গোষ্ঠী", "গোলাগুলি")),
    MEMORIAL_STARS("Tribute & Memorial", "স্মরণ ও শ্রদ্ধাঞ্জলি", StickerCategory.FAMILY_LIFE, StickerMotion.FLOAT, listOf("memorial", "tribute", "candle", "martyrdom", "sacrifice", "আত্মত্যাগ", "শ্রদ্ধা", "স্মরণ", "মোমবাতি", "দাহ", "জানাজা")),
    COMMENT_ENGAGE("Opinion & Comment", "মতামত ও মন্তব্য", StickerCategory.ALERT_SOCIAL, StickerMotion.BOUNCE, listOf("comment", "opinion", "feedback", "question", "debate", "প্রশ্ন", "মতামত", "কমেন্ট", "মন্তব্য", "জনমত")),

    // Explainer, Tutorial & Informative Documentary Motion Graphics Elements (12 new primitives)
    BROWSER_SEARCH_BAR("Website Search Bar", "ওয়েবসাইট ও সার্চ বার", StickerCategory.TECH_MONEY, StickerMotion.BOUNCE, listOf("website", "browser", "search", "url", "link", "canva", "google", "ওয়েবসাইট", "ব্রাউজার", "সার্চ", "লিংক", "ক্যানভা", "ওয়েব")),
    QR_SCAN_CARD("QR & Digital Card", "কিউআর কোড ও ডিজিটাল কার্ড", StickerCategory.BUSINESS_CORP, StickerMotion.PULSE, listOf("qr", "scan", "digital card", "business card", "nfc", "কিউআর", "স্ক্যান", "ডিজিটাল কার্ড", "ভিজিটিং কার্ড", "বারকোড")),
    CHECKLIST_PILLS("Feature Checklist Bars", "তালিকা ও চেকলিস্ট বার", StickerCategory.PEOPLE_NEWS, StickerMotion.FLOAT, listOf("checklist", "features", "list", "benefits", "rules", "tips", "তালিকা", "চেকলিস্ট", "বৈশিষ্ট্য", "টিপস", "নিয়ম", "পদ্ধতি")),
    STEP_NUMBER_BADGE("Step / Number Badge", "ধাপ ও নম্বর ব্যাজ", StickerCategory.TIME_EVENT, StickerMotion.BOUNCE, listOf("step", "number", "first", "second", "third", "point", "tutorial", "ধাপ", "নম্বর", "পয়েন্ট", "প্রথম", "দ্বিতীয়", "তৃতীয়")),
    GRID_MATRIX_COUNTER("LED Matrix Counter", "ম্যাট্রিক্স কাউন্টার ও ডেটা", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("gpu", "cpu", "matrix", "counter", "compute", "nodes", "ম্যাট্রিক্স", "কাউন্টার", "সংখ্যা", "গ্রিড", "চিপ", "ক্ষমতা")),
    ORBIT_SATELLITE_BEAM("Space Orbit & Solar AI", "কক্ষপথ ও সোলার স্যাটেলাইট", StickerCategory.AIR_SKY, StickerMotion.FLOAT, listOf("orbit", "space ai", "spacex", "nvidia", "solar beam", "constellation", "কক্ষপথ", "স্পেসএক্স", "এনভিডিয়া", "সোলার বিম", "উপগ্রহ")),
    SERVER_RACK_STREAM("Server Rack & Data Flow", "সার্ভার ও ডেটা স্ট্রিম", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("server rack", "data center", "supercomputer", "processing", "bandwidth", "সার্ভার র‍্যাক", "ডেটা সেন্টার", "সুপারকম্পিউটার", "প্রসেসিং")),
    FILE_TRANSFER_LINK("Wireless File Transfer", "ফাইল ট্রান্সফার ও শেয়ার", StickerCategory.TECH_MONEY, StickerMotion.FLY_ACROSS, listOf("transfer", "pairdrop", "airdrop", "upload", "download", "share file", "ট্রান্সফার", "ফাইল", "শেয়ার", "আপলোড", "ডাউনলোড", "পাঠানো")),
    IMAGE_RESIZE_FRAME("Design Crop & Resize", "ডিজাইন ক্রপ ও রিসাইজ", StickerCategory.DOODLE_VFX, StickerMotion.BOUNCE, listOf("resize", "crop", "edit photo", "iloveimg", "design", "template", "template edit", "রিসাইজ", "ক্রপ", "ডিজাইন", "ফটো এডিট", "টেমপ্লেট")),
    VERIFY_APPROVAL_STAMP("Verified & PDF Approved", "ভেরিফায়েড ও পিডিএফ অনুমোদন", StickerCategory.GOV_CARD, StickerMotion.BOUNCE, listOf("verified", "approved", "fcc", "pdf", "free", "useful", "safe", "ভেরিফায়েড", "অনুমোদিত", "সঠিক", "পিডিএফ", "ফ্রি", "নিরাপদ")),
    PROS_COMPARISON_ROW("Myth vs Fact Compare", "তুলনা / ভুল বনাম সঠিক", StickerCategory.ALERT_SOCIAL, StickerMotion.PULSE, listOf("compare", "comparison", "versus", "vs", "myth", "reality", "sci-fi", "তুলনা", "পার্থক্য", "ভুল বনাম সঠিক", "সত্য", "মিথ্যা", "বনাম")),
    FOLLOW_SUBSCRIBE_PILL("Save & Follow Action", "সেভ ও ফলো বাটন", StickerCategory.ALERT_SOCIAL, StickerMotion.BOUNCE, listOf("save", "bookmark", "follow us", "share video", "like", "সেভ", "বুকমার্ক", "ফলো", "লাইক", "সংরক্ষণ")),

    // Geopolitics, Airspace, Radar, Diplomacy & 3D Newsreel Motion Graphics Elements (12 new primitives)
    DRONE_BORDER_FLEET("Airspace Drone Fleet", "আকাশসীমায় ড্রোন বহর", StickerCategory.FORCES_DEFENSE, StickerMotion.FLY_ACROSS, listOf("drone fleet", "airspace drone", "border drone", "uav", "আকাশসীমা", "আকাশসীমায়", "ড্রোন বহর", "চালকবিহীন")),
    BORDER_COUNTRY_MAP("Border Country Map", "দেশের সীমান্ত মানচিত্র", StickerCategory.MILITARY_BORDER, StickerMotion.PULSE, listOf("country map", "bangladesh map", "west border", "borderline", "সীমান্ত এলাকা", "পশ্চিম সীমান্ত", "বাংলাদেশ মানচিত্র", "সীমানা")),
    DEFENSE_SWEEP_RADAR("Air Defense Radar", "এয়ার ডিফেন্স রাডার", StickerCategory.FORCES_DEFENSE, StickerMotion.PULSE, listOf("air defense", "radar sweep", "radar track", "radar lock", "রাডার", "রাডারে", "এয়ার ডিফেন্স রাডার", "বিমান প্রতিরক্ষা", "নজরদারি রাডার")),
    DAWN_TO_NOON_ARC("Dawn to Noon Timeline", "ভোর থেকে দুপুর সময়রেখা", StickerCategory.TIME_EVENT, StickerMotion.FLOAT, listOf("dawn", "noon", "morning to noon", "timeline arc", "সকাল থেকে", "ভোর থেকে", "দুপুর পর্যন্ত", "সূর্যোদয় সময়")),
    THOUGHT_QUESTION_MAN("Analyst Question Thought", "চিন্তা ও প্রশ্নবোধক", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("why question", "thought bubble", "wonder", "analyst", "কেন প্রশ্ন", "চিন্তা", "প্রশ্নবোধক", "বিস্ময়")),
    MAGNIFY_INSPECT("Magnifying Lens Inspect", "আতশকাঁচ ও অনুসন্ধান", StickerCategory.DOODLE_VFX, StickerMotion.FLOAT, listOf("magnifying", "inspect", "investigate", "clue", "আতশকাঁচ", "খুঁজছে", "অনুসন্ধান", "যাচাই-বাছাই")),
    INFO_STAMP_TABLE("Official Report & Stamp", "অফিশিয়াল তথ্য ও সিল", StickerCategory.GOV_CARD, StickerMotion.BOUNCE, listOf("ispr", "official report", "unconfirmed", "fact table", "আইএসপিআর", "তথ্যকার্ড", "জানা যায়নি", "প্রতিবেদন")),
    SECURITY_GAUGE_DOME("Security Gauge & Dome", "নিরাপত্তা মিটার ও ঢাল", StickerCategory.FORCES_DEFENSE, StickerMotion.PULSE, listOf("security gauge", "defense dome", "protection meter", "airshield", "নিরাপত্তা মিটার", "আকাশ প্রতিরক্ষা", "সুরক্ষা বলয়")),
    PEACE_DIPLOMACY("Peace Dove & Diplomacy", "শান্তির পায়রা ও কূটনীতি", StickerCategory.PEOPLE_NEWS, StickerMotion.FLOAT, listOf("peace", "dove", "diplomacy", "friendship", "harmony", "শান্তি", "পায়রা", "কূটনীতি", "বন্ধুত্ব", "সংঘাত নয়")),
    URGENT_QUESTION_BANNER("Sovereignty Urgent Banner", "জরুরি প্রশ্ন ও সার্বভৌমত্ব", StickerCategory.ALERT_SOCIAL, StickerMotion.SHAKE, listOf("sovereignty", "no compromise", "urgent banner", "সার্বভৌমত্ব", "কোনো আপস", "আপস নয়", "কয়টা জায়গা")),
    NEWS_CLIPPING_3D("3D Newspaper Clipping", "সংবাদপত্র কাটিং কার্ড", StickerCategory.PEOPLE_NEWS, StickerMotion.FLOAT, listOf("newspaper", "clipping", "press cutting", "headline card", "পাহাড় অশান্ত", "সংবাদপত্র", "কাটিং", "পত্রিকার পাতা", "অস্থির শিরোনাম")),
    SPLIT_BORDER_FACEOFF("Nations Split Faceoff", "দুই দেশের তুলনা ও মুখোমুখি", StickerCategory.MILITARY_BORDER, StickerMotion.PULSE, listOf("faceoff", "geopolitics", "bilateral", "two nations", "মুখোমুখি", "ভূরাজনীতি", "দ্বিপাক্ষিক", "পাকিস্তান", "ভারত")),

    // Multi-Genre Funny, Roasting News, Kinetic Text & Informative Storytelling Primitives (12 new primitives)
    ROAST_FIRE_MIC("Roast Burn Mic", "রোস্ট ফায়ার মাইক", StickerCategory.CARTOON_SPOOKY, StickerMotion.SHAKE, listOf("roast", "roasting", "burn mic", "savage", "satire", "রোস্ট", "রোস্টিং", "খোঁচা", "কটাক্ষ", "পচানো", "ব্যঙ্গ")),
    MEME_SHOCK_EYES("Meme Shock Eyes", "মিম অবাক চোখ", StickerCategory.CARTOON_SPOOKY, StickerMotion.BOUNCE, listOf("meme shock", "wtf", "bruh", "mind blown", "শকড", "ভ্যাবাচ্যাকা", "হাঁ হয়ে", "কী দেখলাম", "মিম রিয়্যাক্ট")),
    LAUGH_LOL_BURST("Haha LOL Burst", "হাহা ফানি রিয়্যাকশন", StickerCategory.CARTOON_SPOOKY, StickerMotion.BOUNCE, listOf("funny", "comedy", "laugh", "haha", "lol", "hilarious", "joke", "ফানি", "হাসি", "হাহা", "কমেডি", "মজা", "মজার", "কৌতুক")),
    CLOWN_EXPOSE_BADGE("Clown / Expose Card", "জোকার / ভণ্ডামি এক্সপোজ", StickerCategory.CARTOON_SPOOKY, StickerMotion.SHAKE, listOf("clown", "expose", "hypocrisy", "circus", "joker", "ভণ্ডামি", "ভাওতাবাজি", "জোকার", "নাটকীয়তা", "এক্সপোজ", "মুখোশ উন্মোচন")),
    SARCASM_EYEROLL("Sarcasm Clap / Eye Roll", "সাবাস / স্যাটায়ার তালি", StickerCategory.CARTOON_SPOOKY, StickerMotion.PULSE, listOf("sarcasm", "slow clap", "eyeroll", "irony", "সাবাস", "বাহবা", "ব্যঙ্গাত্মক", "তাচ্ছিল্য", "তালি")),
    CAP_LIE_DETECTOR("Fake Claim / Lie Meter", "ভুয়া দাবি / মিথ্যাচার মিটার", StickerCategory.ALERT_SOCIAL, StickerMotion.SHAKE, listOf("cap", "lie detector", "fake claim", "bluff", "মিথ্যাচার", "ভুয়া দাবি", "চাপাবাজি", "গুজব", "ধাপ্পাবাজি")),
    MEGA_TEXT_SLAM("Kinetic Mega Word", "কাইনেটিক মেগা টেক্সট", StickerCategory.DOODLE_VFX, StickerMotion.BOUNCE, listOf("kinetic text", "mega title", "punchline", "slam text", "কাইনেটিক", "মেগা টেক্সট", "পাঞ্চলাইন", "শিরোনাম পপ")),
    QUOTE_CALLOUT_BOX("Quote Speech Card", "উক্তি ও বক্তব্য কার্ড", StickerCategory.PEOPLE_NEWS, StickerMotion.FLOAT, listOf("quote", "statement card", "citation", "viral quote", "উক্তি", "মন্তব্য কার্ড", "উদ্ধৃতি", "ভাইরাল উক্তি")),
    NUMBER_STAT_POP("Big Number Stat Pop", "বড় পরিসংখ্যান পপ", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("stat pop", "big number", "million count", "billion stat", "কোটি পরিসংখ্যান", "শতাংশ পপ", "হিসাব কার্ড")),
    SPOTLIGHT_TROPHY("Hero Spotlight Badge", "স্পটলাইট ও সম্মাননা", StickerCategory.SPORTS_EDU, StickerMotion.BOUNCE, listOf("winner", "goat", "champion", "masterpiece", "legend", "সেরা", "চ্যাম্পিয়ন", "স্বর্ণপদক", "বীরত্ব", "সাফল্যগাথা")),
    BROKEN_HEART_DRAMA("Drama / Betrayal Split", "হতাশা ও নাটকীয় মোড়", StickerCategory.FAMILY_LIFE, StickerMotion.SHAKE, listOf("heartbreak", "betrayal", "plot twist", "dramatic", "প্লট টুইস্ট", "বিশ্বাসঘাতকতা", "মন ভাঙা", "আক্ষেপ")),
    BRAIN_GENIUS_GLOW("200 IQ Genius Fact", "বুদ্ধিমত্তা ও তথ্যবিস্ময়", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("genius", "200 iq", "brain fact", "smart idea", "mindset", "২০০ আইকিউ", "বুদ্ধিমত্তা", "জানা অজানা", "মগজ", "অবাক তথ্য")),

    // 2D Motion Graphics & Studio Sticker Animation Primitives (16 new primitives)
    NEON_RING_PULSE("2D Neon Ring Pulse", "২ডি নিয়ন রিং পালস", StickerCategory.DOODLE_VFX, StickerMotion.SPIN_ORBIT, listOf("neon ring", "2d motion", "glowing ring", "cyber circle", "নিয়ন রিং", "২ডি মোশন", "ঘূর্ণায়মান বৃত্ত")),
    LOADING_PROGRESS_BAR("2D Progress Bar", "২ডি প্রোগ্রেস লোডার বার", StickerCategory.TECH_MONEY, StickerMotion.POP_SPRING, listOf("progress bar", "loading meter", "percent bar", "status bar", "প্রোগ্রেস বার", "লোডিং বার", "শতাংশ মিটার")),
    SUBSCRIBE_BELL_SWING("2D Ringing Bell", "২ডি বেল নোটিফিকেশন", StickerCategory.ALERT_SOCIAL, StickerMotion.SWING_PENDULUM, listOf("ringing bell", "notification bell", "bell swing", "ঘণ্টা বাজানো", "নোটিফিকেশন বেল", "অ্যালার্ট বেল")),
    THUMBS_UP_POP("2D Thumbs Up Pop", "২ডি লাইক থাম্বস আপ", StickerCategory.ALERT_SOCIAL, StickerMotion.WIGGLE_JELLY, listOf("thumbs up", "like button", "approve hand", "লাইক বাটন", "থাম্বস আপ", "সমর্থন")),
    PIN_DROP_MAP("2D Map Pin Drop", "২ডি লোকেশন পিন ড্রপ", StickerCategory.MILITARY_BORDER, StickerMotion.BOUNCE, listOf("pin drop", "gps marker", "location drop", "পিন ড্রপ", "জিপিএস পিন", "অবস্থান চিহ্ন")),
    MAGNET_VIRAL_PULL("2D Viral Magnet Pull", "২ডি ভাইরাল ম্যাগনেট", StickerCategory.BUSINESS_CORP, StickerMotion.PULSE, listOf("magnet", "viral pull", "attraction", "lead magnet", "ম্যাগনেট", "চুম্বক আকর্ষণ", "ভাইরাল টান")),
    BREAKING_TICKER_CUBE("2D Broadcast Cube", "২ডি ব্রডকাস্ট থ্রিডি কিউব", StickerCategory.PEOPLE_NEWS, StickerMotion.SPIN_ORBIT, listOf("news cube", "rotating prism", "3d cube", "নিউজ কিউব", "ঘূর্ণায়মান কিউব", "স্টুডিও বক্স")),
    STOPWATCH_CHRONO("2D Chrono Stopwatch", "২ডি স্টপওয়াচ টাইমার", StickerCategory.TIME_EVENT, StickerMotion.PULSE, listOf("stopwatch", "chrono timer", "speed clock", "স্টপওয়াচ", "দ্রুত টাইমার", "সময়ের হিসাব")),
    WAVE_EQUALIZER_3D("2D Sound Equalizer", "২ডি সাউন্ড ইকুয়ালাইজার", StickerCategory.ALERT_SOCIAL, StickerMotion.WIGGLE_JELLY, listOf("equalizer", "spectrum bars", "sound wave", "audio meter", "ইকুয়ালাইজার", "অডিও বিট", "সাউন্ড ওয়েভ")),
    ROCKET_ORBIT_LOOP("2D Rocket Orbit", "২ডি রকেট কক্ষপথ লুপ", StickerCategory.AIR_SKY, StickerMotion.SPIN_ORBIT, listOf("rocket orbit", "space loop", "launch trajectory", "রকেট অরবিট", "কক্ষপথ ভ্রমণ", "মহাকাশ লুপ")),
    MAGIC_SPARKLE_STAR("2D Sparkle Stars", "২ডি স্পার্কেল তারা ঝিলিক", StickerCategory.DOODLE_VFX, StickerMotion.POP_SPRING, listOf("sparkle", "twinkle star", "magic dust", "glitter", "স্পার্কেল", "ঝিলিক", "তারকা আলো")),
    CHECKMARK_SUCCESS_DRAW("2D Checkmark Success", "২ডি সফল টিক চিহ্ন", StickerCategory.GOV_CARD, StickerMotion.ZOOM_SLAM, listOf("checkmark", "done tick", "success check", "completed", "টিক চিহ্ন", "সফল যাচাই", "সম্পন্ন")),
    MEGAPHONE_BLAST_WAVES("2D Megaphone Blast", "২ডি মেগাফোন ঘোষণা", StickerCategory.PEOPLE_NEWS, StickerMotion.SHAKE, listOf("megaphone", "loudspeaker", "broadcast horn", "হ্যান্ডমাইক", "মেগাফোন", "প্রচার")),
    COIN_STACK_GROW("2D Coin Stack Growth", "২ডি মুদ্রা ও অর্থ বৃদ্ধি", StickerCategory.BUSINESS_CORP, StickerMotion.GLIDE_RISE, listOf("coin stack", "profit bars", "wealth grow", "টাকার স্তূপ", "মুদ্রা বৃদ্ধি", "আয় উন্নতি")),
    SPOTLIGHT_STAGE_BEAM("2D Stage Spotlights", "২ডি স্টেজ স্পটলাইট রশ্মি", StickerCategory.CARTOON_SPOOKY, StickerMotion.SWING_PENDULUM, listOf("stage lights", "spotlight beams", "concert glow", "স্টেজ লাইট", "স্পটলাইট রশ্মি", "মঞ্চ আলো")),
    SOCIAL_SHARE_NETWORK("2D Share Network Nodes", "২ডি নেটওয়ার্ক শেয়ার নোড", StickerCategory.TECH_MONEY, StickerMotion.SPIN_ORBIT, listOf("network nodes", "share graph", "viral web", "নেটওয়ার্ক নোড", "শেয়ার জাল", "সংযোগ গ্রাফ")),

    // Premium Broadcast, Holographic, Podcast, Science & Prestige Primitives (12 new primitives)
    GOLD_CROWN_VIP("VIP Gold Crown", "ভিআইপি সোনার মুকুট", StickerCategory.BUSINESS_CORP, StickerMotion.POP_SPRING, listOf("vip crown", "gold crown", "royal premium", "সোনার মুকুট", "ভিআইপি", "সেরা মুকুট")),
    CINEMA_CLAPPER_SLATE("Cinema Clapper Slate", "সিনেমা ক্ল্যাপার স্লেট", StickerCategory.PEOPLE_NEWS, StickerMotion.ZOOM_SLAM, listOf("clapperboard", "cinema slate", "film cut", "সিনেমা স্লেট", "ক্ল্যাপার", "শুটিং কাট")),
    LIVE_STREAM_PULSE("Live Studio Broadcast", "লাইভ ব্রডকাস্ট পিল", StickerCategory.ALERT_SOCIAL, StickerMotion.PULSE, listOf("live stream", "on air live", "live broadcast", "লাইভ স্ট্রিম", "সরাসরি প্রচার", "অন এয়ার")),
    HOLO_GLOBE_WIRE("3D Wireframe Globe", "থ্রিডি ওয়্যারফ্রেম গ্লোব", StickerCategory.BUSINESS_CORP, StickerMotion.SPIN_ORBIT, listOf("wireframe globe", "3d world", "hologram earth", "গ্লোব ম্যাপ", "হলোগ্রাম বিশ্ব", "থ্রিডি পৃথিবী")),
    DNA_HELIX_SCIENCE("Science DNA Helix", "ডিএনএ হেলিক্স বিজ্ঞান", StickerCategory.HEALTH_RESCUE, StickerMotion.FLOAT, listOf("dna helix", "genetics", "biotech", "ডিএনএ", "জিন বিজ্ঞান", "বায়োটেক")),
    CYBER_LOCK_VAULT("Cyber Security Vault", "সাইবার সিকিউরিটি লক", StickerCategory.TECH_MONEY, StickerMotion.PULSE, listOf("cyber vault", "security padlock", "encryption", "সিকিউরিটি লক", "সাইবার তালা", "এনক্রিপশন")),
    AUDIO_VINYL_SPIN("Podcast Vinyl Disc", "পডকাস্ট ভিনাইল ডিস্ক", StickerCategory.ALERT_SOCIAL, StickerMotion.SPIN_ORBIT, listOf("vinyl record", "music disc", "turntable", "ভিনাইল ডিস্ক", "মিউজিক রেকর্ড", "অডিও ডিস্ক")),
    PODCAST_STUDIO_MIC("Pro Studio Condenser Mic", "প্রো স্টুডিও মাইক্রোফোন", StickerCategory.PEOPLE_NEWS, StickerMotion.WIGGLE_JELLY, listOf("podcast mic", "condenser mic", "studio voice", "পডকাস্ট মাইক", "স্টুডিও মাইক্রোফোন", "ভয়েস রেকর্ডিং")),
    MEDAL_RIBBON_HONOR("Prestige Honor Medal", "সম্মাননা গোল্ড মেডেল", StickerCategory.SPORTS_EDU, StickerMotion.SWING_PENDULUM, listOf("gold medal", "honor ribbon", "merit badge", "গোল্ড মেডেল", "সম্মাননা পদক", "স্বর্ণ পদক")),
    WEATHER_RADAR_DOPPLER("Doppler Weather Cyclone", "ডপলার আবহাওয়া রাডার", StickerCategory.WATER_SKY, StickerMotion.SPIN_ORBIT, listOf("doppler radar", "cyclone track", "weather map", "আবহাওয়া রাডার", "ঘূর্ণিঝড় ট্র্যাক", "ডপলার")),
    CRYPTO_DIAMOND_GEM("Luxury Diamond Gem", "হীরার প্রিমিয়াম জেম", StickerCategory.BUSINESS_CORP, StickerMotion.POP_SPRING, listOf("diamond gem", "luxury jewel", "high value", "হীরা রত্ন", "প্রিমিয়াম জেম", "মূল্যবান হীরা")),
    TIMELINE_MILESTONE_ARC("History Milestone Arc", "ইতিহাস মাইলফলক আর্ক", StickerCategory.TIME_EVENT, StickerMotion.GLIDE_RISE, listOf("milestone arc", "history curve", "era timeline", "মাইলফলক", "ইতিহাস রেখা", "সময় অধ্যায়")),

    // Narrative Documentary Storytelling Primitives (4 new primitives)
    STARBURST_CALLOUT("Starburst Alert Badge", "তারকা অ্যালার্ট ব্যাজ", StickerCategory.ALERT_SOCIAL, StickerMotion.POP_SPRING, listOf("starburst", "alert badge", "panic", "fear", "mystery", "আতংক", "ভীতিকর", "রহস্যজনক", "সতর্কতা")),
    EVIDENCE_POINTER_SCENE("Evidence Macro Lab", "আলামত ও প্রমাণ চিহ্ন", StickerCategory.CRIME_CONFLICT, StickerMotion.PULSE, listOf("evidence", "clue", "straw doll", "ritual", "খড়ের পুতুল", "বেলকাঁটা", "পুতুল", "আটা", "ময়দা", "কাফন", "আগরবাতি", "আলামত", "লাল রং", "গোলাপ জল")),
    TALKING_CITIZEN_FIG("Talking Witness Figure", "প্রত্যক্ষদর্শী ও নাগরিক", StickerCategory.PEOPLE_NEWS, StickerMotion.FLOAT, listOf("witness", "resident", "citizen", "villager", "প্রত্যক্ষদর্শী", "বাসিন্দা", "সমর্থক", "ফোরাম", "সম্পাদক", "গ্রামের", "সৌদি")),
    MIGRATION_TRAVEL_ARC("Travel & Migration Arc", "প্রবাস ও যাত্রা রুট", StickerCategory.TIME_EVENT, StickerMotion.GLIDE_RISE, listOf("travel arc", "migration", "abroad", "decade", "প্রবাস", "সৌদি প্রবাস", "যাত্রা", "বিদেশ", "দশ বছর")),

    // Profession, Food, Letter, Clothing, Housing & Roasting Stage Primitives (6 new primitives)
    WORK_TOOLS_PROFESSION("Profession & Work", "পেশা ও কর্মক্ষেত্র", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("profession", "occupation", "career", "workplace", "freelance", "artisan", "পেশা", "কর্ম", "কর্মসংস্থান", "কর্মজীবী", "পেশাজীবী", "শ্রম", "ফ্রিল্যান্সিং", "দক্ষতা", "কারিগর", "অফিস কর্ম")),
    FOOD_BASKET_RICE("Food & Ration Basket", "খাদ্য, চাল ও বাজার", StickerCategory.TECH_MONEY, StickerMotion.BOUNCE, listOf("food", "ration", "grain", "wheat", "grocery", "nutrition", "khaddo", "খাদ্য", "চাল", "ডাল", "আটা", "রেশন", "খাদ্যদ্রব্য", "পুষ্টি", "শস্য", "খাদ্য নিরাপত্তা", "বাজারদর")),
    LETTER_NEWSPAPER_SEAL("Letter & Official Mail", "পত্র, চিঠি ও দলিল", StickerCategory.GOV_CARD, StickerMotion.FLOAT, listOf("letter", "envelope", "mail", "petition", "gazette", "postal", "document", "পত্র", "চিঠি", "খাম", "আবেদনপত্র", "দরখাস্ত", "দলিল", "অভিযোগপত্র", "স্মারকলিপি", "নিয়োগপত্র", "ডাক")),
    CLOTHING_TEXTILE_GARMENT("Clothing & Textiles", "বস্ত্র, পোশাক ও তাঁত", StickerCategory.BUSINESS_CORP, StickerMotion.PULSE, listOf("clothing", "garment", "textile", "apparel", "loom", "fabric", "dress", "বস্ত্র", "পোশাক", "কাপড়", "তাঁত", "শাড়ি", "পাঞ্জাবি", "বস্ত্রশিল্প", "শীতবস্ত্র", "টেক্সটাইল")),
    HOUSING_HOME_BLUEPRINT("Housing & Shelter", "আবাসস্থান ও গৃহায়ণ", StickerCategory.HOUSE_NATURE, StickerMotion.GLIDE_RISE, listOf("housing", "shelter", "residence", "home", "apartment", "rent", "dwelling", "আবাসস্থান", "বাসস্থান", "গৃহায়ণ", "আশ্রয়", "আশ্রয়ণ", "বাড়িভাড়া", "বসতবাড়ি", "বাসগৃহ", "আবাসন")),
    ROAST_MIC_SPOTLIGHT("Roast Stage Spotlight", "রোস্টিং স্টেজ ও স্যাটায়ার", StickerCategory.CARTOON_SPOOKY, StickerMotion.SHAKE, listOf("roast stage", "roasting style", "satire mic", "standup roast", "burn alert", "রোস্টিং স্টাইল", "রোস্ট স্টেজ", "ব্যঙ্গ মঞ্চ", "কড়া রোস্ট", "ট্রল", "খোঁচামারা", "স্যাতায়ার")),

    // Missing Real-World Traffic, Climate, Culture, Migration, Civic, Cyber Scam, Agro Supply & Mental Health Primitives (8 new primitives)
    TRAFFIC_CONGESTION_JAM("Traffic & Gridlock", "যানজট ও সড়ক সিগন্যাল", StickerCategory.CITY_ROAD, StickerMotion.SHAKE, listOf("traffic jam", "gridlock", "toll plaza", "signal jam", "যানজট", "ট্রাফিক জ্যাম", "টোল প্লাজা", "সিগন্যাল জট", "রাস্তায় জট")),
    CLIMATE_ENVIRONMENT("Climate & Air AQI", "জলবায়ু ও পরিবেশ দূষণ", StickerCategory.HOUSE_NATURE, StickerMotion.FLOAT, listOf("climate change", "air pollution", "aqi", "smog", "carbon", "plastic waste", "জলবায়ু", "বায়ুদূষণ", "পরিবেশ দূষণ", "প্লাস্টিক বর্জ্য", "বৈশ্বিক উষ্ণতা")),
    CULTURE_HERITAGE_FEST("Culture & Book Fair", "বইমেলা, সংস্কৃতি ও ঐতিহ্য", StickerCategory.PEOPLE_NEWS, StickerMotion.BOUNCE, listOf("book fair", "heritage fest", "pohela boishakh", "folk culture", "একুশে বইমেলা", "বইমেলা", "পহেলা বৈশাখ", "লোকসংস্কৃতি", "সংস্কৃতি", "শহীদ মিনার")),
    PASSPORT_REMITTANCE("Passport & Remittance", "পাসপোর্ট, ভিসা ও রেমিট্যান্স", StickerCategory.AIR_SKY, StickerMotion.FLY_ACROSS, listOf("remittance", "passport office", "visa queue", "immigration", "nrb diaspora", "রেমিট্যান্স", "প্রবাসী আয়", "পাসপোর্ট অফিস", "ইমিগ্রেশন", "ভিসা জট", "জনশক্তি রপ্তানি")),
    VILLAGE_PANCHAYAT_CIVIC("Civic Utilities & Ward", "পৌরসভা, ওয়াসা ও নাগরিক সেবা", StickerCategory.GOV_CARD, StickerMotion.PULSE, listOf("municipality", "drainage", "dengue drive", "ward council", "utility bill", "পৌরসভা", "সিটি কর্পোরেশন", "ড্রেনেজ", "জলাবদ্ধ নর্দমা", "মশক নিধন", "ডেঙ্গু অভিযান", "ইউনিয়ন পরিষদ")),
    SCAM_CYBER_AWARENESS("Scam & Cyber Phishing", "অনলাইন প্রতারণা ও ফিশিং", StickerCategory.TECH_MONEY, StickerMotion.SHAKE, listOf("otp scam", "phishing link", "deepfake", "ponzi fraud", "fake loan", "ওটিপি প্রতারণা", "ফিশিং লিংক", "ডিপফেক", "অনলাইন প্রতারণা", "হ্যাকিং ফাঁদ", "ভুয়া অ্যাপ")),
    AGRICULTURE_SUPPLY_CHAIN("Agro Supply & Syndicate", "সার-বীজ ও কৃষি সিন্ডিকেট", StickerCategory.HOUSE_NATURE, StickerMotion.GLIDE_RISE, listOf("fertilizer", "agro syndicate", "irrigation", "seed bank", "mandi", "সার সংকট", "সেচ পাম্প", "বীজ ভান্ডার", "কৃষি সিন্ডিকেট", "পাইকারি আড়ত", "মধ্যস্বত্বভোগী")),
    PSYCHOLOGY_MINDSET_STORY("Mindset & Mental Health", "মানসিক স্বাস্থ্য ও মনস্তত্ত্ব", StickerCategory.FAMILY_LIFE, StickerMotion.HEARTBEAT_DOUBLE, listOf("mental health", "burnout", "screen addiction", "exam stress", "mindfulness", "মানসিক স্বাস্থ্য", "অবসাদ", "মনস্তত্ত্ব", "আসক্তি", "চাপ ও হতাশা", "প্যারেন্টিং")),

    // Islamic & Moral 2D Animated Story Pack (Reference Videos)
    MORAL_CHARACTER_WALK("Moral Story Character", "2D গল্পের চরিত্র ও মেঘ", StickerCategory.MORAL_STORY_2D, StickerMotion.FLOAT, listOf("জুতো", "দুঃখ", "অভিযোগ", "পা নেই", "একটা গল্প", "গরিব", "পথচারী", "moral story")),
    MORAL_DUA_HANDS_CHARACTER("Dua & Gratitude Pose", "মোনাজাত ও শোকরিয়া চরিত্র", StickerCategory.MORAL_STORY_2D, StickerMotion.GLIDE_RISE, listOf("আলহামদুলিল্লাহ", "শোকরিয়া", "ধন্যবাদ", "মোনাজাত", "দোয়া", "তওবা", "gratitude", "alhamdulillah")),
    SALAH_SUJOOD_CYCLE("Salah Sujood Cycle", "নামাজ ও সিজদা অ্যানিমেশন", StickerCategory.MORAL_STORY_2D, StickerMotion.PULSE, listOf("সিজদা", "সেজদা", "নামাজ", "দুই সিজদা", "আল্লাহু আকবার", "জায়নামাজ", "salah", "sujood", "namaz")),
    FIVE_WAQT_CLOCKS_COUNTER("5 Waqt 48 Rakat", "পাঁচ ওয়াক্ত ৪৮ রাকাত", StickerCategory.MORAL_STORY_2D, StickerMotion.POP_SPRING, listOf("পাঁচ ওয়াক্ত", "৪৮ রাকাত", "রাকাত", "ফজর", "যোহর", "আসর", "মাগরিব", "এশা")),
    MISSED_SUJOOD_GRID_96("96 Sujood Counter", "৯৬ সেজদা হিসাব গ্রিড", StickerCategory.MORAL_STORY_2D, StickerMotion.POP_SPRING, listOf("৯৬", "হারানো সেজদা", "একদিন নামাজ", "হিসাব", "সেজদা বাকি", "কত ওয়াক্ত")),
    HADITH_BOOK_CARD("Hadith Book Card", "সহীহ বুখারী ও হাদিস কার্ড", StickerCategory.MORAL_STORY_2D, StickerMotion.FLOAT, listOf("হাদিস", "সহীহ বুখারী", "বুখারী", "মুসলিম শরীফ", "কুরআন", "খণ্ড", "নবী", "hadith")),
    MORAL_EXAM_CHECK_CARD("Life Test Check Card", "পরীক্ষা ও সন্তুষ্টি কার্ড", StickerCategory.MORAL_STORY_2D, StickerMotion.BOUNCE, listOf("পরীক্ষা", "সন্তুষ্ট", "সন্তুষ্টি", "পরিতুষ্ট", "ধৈর্য", "সবর", "contentment")),
    TRUE_WEALTH_EMERALD_GEM("True Wealth Emerald", "সত্যিকারের সম্পদ ও রত্ন", StickerCategory.MORAL_STORY_2D, StickerMotion.PULSE, listOf("সত্যিকারের সম্পদ", "সম্পদ", "ধন সম্পত্তি", "রিজিক", "true wealth", "rizq")),
    MORAL_VILLAGE_DIALOGUE("Village Moral Dialogue", "2D চরিত্রের সংলাপ ও গল্প", StickerCategory.MORAL_STORY_2D, StickerMotion.FLOAT, listOf("দেশপ্রেম", "চেয়ারম্যান", "নেতা", "আব্বা", "কাল্পনিক গল্প", "নৈতিক গল্প", "সংলাপ", "মিছিল")),
    MORAL_SPLIT_CONTRAST_CARD("Good vs Bad Split", "বই বনাম সংঘাত তুলনা", StickerCategory.MORAL_STORY_2D, StickerMotion.ZOOM_SLAM, listOf("বই", "অস্ত্র", "সংঘাত", "ভবিষ্যৎ", "সার্টিফিকেট", "লেখাপড়া", "সৎপথ", "তুলনা")),

    // Universal Dark-Grid Fact Explainer & Investigation 2D Primitives (16 reusable primitives)
    FACT_CHECKLIST_2X2_GRID("2x2 Capability Grid", "৪-ঘর সক্ষমতা গ্রিড", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("সক্ষমতা গ্রিড", "তালিকা নেই", "সামরিক জোট", "পারমাণবিক অস্ত্র", "ঘাটতি কার্ড", "capability grid", "missing checklist")),
    FACT_PUPPET_STRINGS_CONTROL("Puppet Strings Control", "কলকাঠি ও সুতো কাটা", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.SWING_PENDULUM, listOf("কলকাঠি", "সুতো", "সুতোর টান", "আধিপত্য", "অদৃশ্য শক্তি", "ইশারায়", "নিয়ন্ত্রণ", "puppet strings", "manipulation")),
    FACT_CHAINED_DOCUMENT_SEAL("Chained Treaty Seal", "শিকলবন্দি চুক্তি ও দলিল", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.ZOOM_SLAM, listOf("শিকলবন্দি", "গোলামির", "মৈত্রী চুক্তি", "গোলামির চুক্তি", "চুক্তি সই", "আগ্রহপত্র", "খসড়া চুক্তি", "আত্মসমর্পণ", "সিদ্ধান্ত", "chained treaty", "contract seal")),
    FACT_SURVEILLANCE_EYE_SCAN("Surveillance Eye Scan", "নজরদারি চোখ ও প্রত্যক্ষদর্শী", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.PULSE, listOf("নজর", "চোখ তুলে", "চীনের চোখ", "প্রত্যক্ষদর্শী", "জবানবন্দি", "নজরদারি", "গোপন আনুকূল্য", "surveillance eye", "eyewitness")),
    FACT_PEOPLE_MATRIX_STAT("People Stat Matrix", "মানুষের সংখ্যা গ্রিড", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("জন বাংলাদেশি", "১৮ কোটি", "মানুষের সংখ্যা", "জনসংখ্যা গ্রিড", "প্রাণ গেছে", "ভোটার সংখ্যা", "ভুক্তভোগী", "people matrix", "crowd stat")),
    FACT_PODIUM_SPEECH_BUBBLES("Podium Press Briefing", "ব্রিফিং ও মন্তব্য পডিয়াম", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.BOUNCE, listOf("ব্রিফিং রুম", "মন্তব্য", "মাতব্বরি", "বক্তব্য", "আশ্বাস", "প্রেস ব্রিফিং", "টকশো", "podium briefing", "speech bubbles")),
    FACT_STRATEGY_3STEP_STACK("3-Step Strategy Stack", "৩ ধাপের কৌশল কার্ড", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("তিন ধাপ", "কৌশল কার্ড", "শেষ লক্ষ্য", "অস্থির রাখো", "বিচ্ছিন্ন", "রোডম্যাপ", "strategy stack", "three steps")),
    FACT_EQUATION_MULTIPLIER_BOARD("Math Multiplier Board", "আয় ও হিসাব সমীকরণ", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("কোটি টাকা", "লাখ টাকা", "হিসাবটা করুন", "আয়ের হিসাব", "গুণফল", "বাজেট সমীকরণ", "revenue math", "multiplier board")),
    FACT_FISHING_HOOK_BAIT_TRAP("Hook & Bait Trap", "বড়শি ও লোভের ফাঁদ", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.SWING_PENDULUM, listOf("ফাঁদ", "বড়শি", "বেকারত্ব", "লোভ", "কম সময়ে বড়লোক", "কোর্স ফাঁদ", "প্রলোভন", "bait trap", "fishing hook")),
    FACT_LIVE_PHONE_HYPE_SCREEN("Live Course Phone", "লাইভ কোর্স ও স্ক্রিনশট", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.PULSE, listOf("লাইভ কোর্স", "কোর্স বেচবে", "স্ক্রিনশট", "আর্নিং", "ভুয়া গুরু", "ডিজিটাল মজিদ", "অফার শেষ", "fake course", "live hype")),
    FACT_SPLIT_PRO_CON_DIVIDER("Split Truth vs Myth", "আসল বনাম নকল বিভাজন", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.ZOOM_SLAM, listOf("আসল বনাম নকল", "নিজের কাজ", "শুধু গাড়ি", "শিক্ষক বনাম", "সঠিক বনাম ভুল", "অসম বাণিজ্য", "split comparison", "truth vs myth")),
    FACT_CLOCK_COIN_EXCHANGE("Time vs Money Clock", "সময়ের দাম ও মুদ্রা", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.SPIN_ORBIT, listOf("ঘণ্টার দাম", "সময়ের মূল্য", "সময় নষ্ট", "প্যাসিভ ইনকাম", "হাজার টাকা", "ঘণ্টায় আয়", "time is money", "clock coins")),
    FACT_YEAR_TIMELINE_SLIDER("Year Timeline Slider", "সাল ও সময়সীমা স্লাইডার", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("৫০ বছর", "৪০ বছর", "১৯৭৪", "অপেক্ষা", "তিন মাস", "সময়সীমা", "দীর্ঘ অপেক্ষা", "year timeline", "progress slider")),
    FACT_CARGO_LOGISTICS_FLOW("Cargo & Border Flow", "জাহাজ, বগি ও সীমান্ত চালান", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.FLY_ACROSS, listOf("জাহাজ", "বন্দর", "২০০ বগি", "ট্রানজিট", "বেনাপোল", "চালান", "কারখানা", "লুট", "cargo flow", "freight border")),
    FACT_BURNING_ARCHIVE_FILES("Burning Archive Files", "পোড়ানো নথি ও গোপন ফাইল", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.SHAKE, listOf("নথি ধ্বংস", "নথি পোড়ানো", "গোপন ফাইল", "ইস্টার্ন কমান্ড", "অবাক তথ্য", "আর্কাইভ ফাইল", "burning files", "destroyed archive")),
    FACT_TAHAJJUD_MOON_NOOR("Midnight Moon Noor", "তাহাজ্জুদ চাঁদ ও নূরের আলো", StickerCategory.FACT_EXPLAINER_2D, StickerMotion.FLOAT, listOf("রাত ৩টা", "রাত তিনটা", "তাহাজ্জুদ", "জ্যোৎস্না", "সুগন্ধি", "আয়না", "সবাই ঘুমাচ্ছে", "ভালোবাসা", "তাহাজ্জুদের", "tahajjud moon", "night noor")),

    // News Politics 2D Flat-Vector Editorial Explainer Primitives (16 reusable primitives)
    POL_RALLY_PODIUM_CROWD("Political Rally Podium", "জনসভা মঞ্চ ও পতাকা মিছিল", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.BOUNCE, listOf("জনসভা", "মহাসমাবেশ", "দলের বার্তা", "নেতার ভাষণ", "মিছিল সমাবেশ", "rally podium", "political speech")),
    POL_MAP_SOVEREIGNTY_BLOCK("Sovereignty Map Block", "মানচিত্র ও হস্তক্ষেপ প্রতিরোধ", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.PULSE, listOf("অভ্যন্তরীণ ইস্যু", "নাক গলানো", "হস্তক্ষেপ বন্ধ", "ষড়যন্ত্র প্রতিরোধ", "sovereignty block", "map interference")),
    POL_SIGNPOST_TARGET_CUT("Signpost Target & Cut", "সাইনপোস্ট টার্গেট ও বিচ্ছেদ", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("তাবেদারি", "সরাসরি টার্গেট", "দখল রাজনীতি", "সম্পর্ক ছিন্ন", "signpost target", "cut ties")),
    POL_DIPLOMACY_PLANE_SHIP("Diplomatic Envoy & Ship", "কূটনৈতিক সফর ও চুক্তি জাহাজ", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.FLY_ACROSS, listOf("কূটনৈতিক সফর", "অ্যাসাইনমেন্ট সফর", "খাদ্য নিরাপত্তা চুক্তি", "বিদেশ সফর", "diplomatic visit", "trade envoy")),
    POL_BORDER_DRONE_FACEOFF("Border Drone Swarm", "সীমান্তে ড্রোন ও সতর্কতা", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.FLY_ACROSS, listOf("আকাশসীমায় ড্রোন", "সামরিক হুমকি", "সীমান্ত মহড়া", "অনুপ্রবেশ ড্রোন", "border drone swarm", "airspace alert")),
    POL_ELECTION_FACTION_STANDOFF("Election Faction Faceoff", "নির্বাচনী মুখোমুখি ও ব্যালট", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.SHAKE, listOf("সামনের নির্বাচন", "রাজনৈতিক মেরুকরণ", "নির্বাচনী মাঠ", "দুই শিবির", "election standoff", "ballot faceoff")),
    POL_TWO_PATH_V_FORK("Two-Path Political Fork", "দুই ধারার রাজনীতি ভি-চক্র", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("রাজনীতি দুইটা", "দুই ধারা", "দালালির রাজনীতি", "লড়াইয়ের রাজনীতি", "two path fork", "political choice")),
    POL_UNITY_LINEUP_BANNER("National Unity Lineup", "বিরোধী ঐক্য ও মেসেজ ক্লিয়ার", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("বিরোধী দলগুলো", "জাতীয় ঐক্য", "মেসেজ ক্লিয়ার", "ঐক্যবদ্ধ অবস্থান", "political unity", "alliance lineup")),
    POL_CALENDAR_DATE_SUNRISE("Historic Date Sunrise", "ঐতিহাসিক তারিখ ও সূর্যোদয়", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("৫ আগস্ট", "ঐতিহাসিক দিন", "নতুন অধ্যায়", "গণঅভ্যুত্থান তারিখ", "historic date", "august sunrise")),
    POL_MEMORIAL_TRIBUTE_CANDLES("Martyr Tribute Candles", "শহীদ স্মরণে মোমবাতি শ্রদ্ধা", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.FLOAT, listOf("শহীদ স্মরণ", "রক্তাক্ত পথ", "শ্রদ্ধাঞ্জলি ফ্রেম", "শোকের মোমবাতি", "martyr tribute", "candle vigil")),
    POL_WATCHING_EYES_DOME("Defiant Shield Dome", "চোখ রাঙানি ও সুরক্ষা বলয়", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.PULSE, listOf("চোখ রাঙানি", "ভয়ভীতি উপেক্ষা", "দেশরক্ষা ঢাল", "সুরক্ষা বলয়", "defiant dome", "watching eyes")),
    POL_HISTORY_3CARDS_STAMP("3-Region History Stamp", "ইতিহাসের শিক্ষা দখল স্ট্যাম্প", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.ZOOM_SLAM, listOf("ইতিহাসের শিক্ষা", "দখল স্ট্যাম্প", "তিন অঞ্চলের ইতিহাস", "আঞ্চলিক ইতিহাস", "history lesson cards", "annex stamp")),
    POL_TIGER_ROAR_VICTORY("Bengal Tiger Roar", "বাংলার বাঘ ও প্রতিরোধ গর্জন", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.BOUNCE, listOf("বাঙাল বাঘ", "বাংলার বাঘ", "পাল্টা প্রতিরোধ", "ইতিহাসের গর্জন", "bengal tiger roar", "fierce defense")),
    POL_FACTORY_RIBBON_LAUNCH("Defense Factory Launch", "কারখানা উদ্বোধন ও ফিতা কাটা", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("কারখানা উদ্বোধন", "ফিতা কাটা", "প্রতিরক্ষা শিল্প", "ড্রোন কারখানা", "factory launch", "ribbon cut")),
    POL_BORDER_GATE_BLOCKED("Blocked Border Gates", "দুই সীমান্ত গেট বন্ধ", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.SHAKE, listOf("সীমান্ত গেট বন্ধ", "পালানোর জায়গা নেই", "এই দেশেই থাকবো", "দুই পাশের গেট", "blocked border gate", "closed frontier")),
    POL_ROAD_BARRIER_STEPS("Road Barrier & 2 Steps", "রাস্তা বন্ধ ও ২ করণীয় ধাপ", StickerCategory.POLITICAL_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("দুটো কাজ", "করণীয় ধাপ", "কোন রাস্তা খোলা নেই", "দ্রুত প্রস্তুতি", "road barrier steps", "two action plan")),

    // Defense & Aviation 2D Tactical Primitives (12 reusable vector primitives)
    DEF_FIGHTER_JET_INTERCEPT("Fighter Jet Intercept", "যুদ্ধবিমান ইন্টারসেপ্ট", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.FLY_ACROSS, listOf("যুদ্ধবিমান", "বিমান বাহিনী", "ইন্টারসেপ্ট", "ফাইটার জেট", "আকাশ প্রতিরক্ষা", "fighter jet", "air force")),
    DEF_RADAR_UFO_LOCK("Radar Target Lock", "রাডার শনাক্ত ও অজ্ঞাত বস্তু", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.PULSE, listOf("রাডার", "অজ্ঞাত উড়ন্ত বস্তু", "শনাক্ত", "ভূপাতিত", "আকাশসীমা", "radar lock", "ufo detect")),
    DEF_AIR_DEFENSE_BATTERY("Air Defense Battery", "আকাশ প্রতিরক্ষা ও মিসাইল", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.SHAKE, listOf("ভূপাতিত করেছে", "আকাশসীমায়", "প্রতিরোধমূলক", "এয়ার ডিফেন্স", "air defense", "sam battery")),
    DEF_NAVAL_FRIGATE_PATROL("Naval Frigate Patrol", "নৌবাহিনী ফ্রিগেট টহল", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.FLOAT, listOf("নৌবাহিনী", "জাহাজ টহল", "বঙ্গোপসাগর", "সমুদ্রসীমা", "নৌঘাঁটি", "naval frigate", "patrol ship")),
    DEF_CYBER_SHIELD_DOME("National Cyber Shield", "জাতীয় সাইবার ও সার্বভৌমত্ব ঢাল", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.PULSE, listOf("সার্বভৌমত্ব", "অখণ্ডতা", "প্রতিরোধমূলক ব্যবস্থা", "সাইবার প্রতিরক্ষা", "cyber shield", "national defense")),
    DEF_SATELLITE_TRACK_ORBIT("Recon Satellite Track", "স্যাটেলাইট ও নজরদারি কক্ষপথ", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.SPIN_ORBIT, listOf("স্যাটেলাইট", "নজরদারি", "গোয়েন্দা তথ্য", "উচ্চতায়", "হাজার ফুট", "recon satellite", "orbit track")),
    DEF_MISSILE_TRAJECTORY_ARC("Missile Intercept Arc", "ক্ষেপণাস্ত্র প্রতিরোধ গতিপথ", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.FLY_ACROSS, listOf("হুমকি প্রতিহত", "মিসাইল আঘাত", "আঘাত হানা", "ক্ষেপণাস্ত্র প্রতিরোধ", "missile arc", "intercept path")),
    DEF_FLAG_HONOR_SALUTE("Armed Forces Honor", "সশস্ত্র বাহিনী ও স্যালুট", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.POP_SPRING, listOf("সশস্ত্র বাহিনী", "সর্বোচ্চ সতর্কাবস্থায়", "রাষ্ট্রীয় নিরাপত্তা", "বীরত্ব", "armed forces", "honor salute")),
    DEF_HELI_RESCUE_HOVER("Tactical Heli Hover", "সামরিক হেলিকপ্টার টহল", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.FLOAT, listOf("সামরিক হেলিকপ্টার", "উদ্ধার অভিযান", "বিশেষ টহল", "কমব্যাট হেলি", "tactical heli", "chopper hover")),
    DEF_BORDER_CHECKPOST_GATE("Border Watchtower", "সীমান্ত পর্যবেক্ষণ টাওয়ার", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.PULSE, listOf("সীমান্ত নজরদারি", "বিজিবি টহল", "চেকপোস্ট", "নিরাপত্তা চৌকি", "border tower", "watchpost")),
    DEF_TACTICAL_BRIEF_MAP("Tactical Airspace Map", "ট্যাকটিক্যাল আকাশসীমা ম্যাপ", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.POP_SPRING, listOf("এয়ারস্পেস ম্যাপ", "অবস্থান নির্ণয়", "সমন্বয় কেন্দ্র", "প্রতিরক্ষা মানচিত্র", "tactical map", "airspace brief")),
    DEF_SONAR_PING_WAVE("Sonar & Signal Wave", "সোনার ও সিগন্যাল সতর্কতা", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.PULSE, listOf("সিগন্যাল", "সতর্কতা সংকেত", "সোনার তরঙ্গ", "জরুরি অ্যালার্ট", "sonar ping", "signal alert")),

    // ELI5 2D Flat-Vector Dark-Emerald Explainer Primitives (12 reusable primitives)
    ELI5_PODIUM_SPEECH("ELI5 Podium Speech", "পডিয়াম ভাষণ ও বাবল", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.BOUNCE, listOf("পডিয়াম ভাষণ", "বক্তব্য বাবল", "পডিয়ামে বক্তা", "ক্যালেন্ডার ১৬ ডিসেম্বর", "eli5 podium", "speech bubble")),
    ELI5_FENCE_SIGNPOST("ELI5 Fence & Signpost", "ফাঁকা জমি ও বেড়া", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("ফাঁকা জমি", "কাঠের বেড়া", "সাইনবোর্ড কাটা", "বাড়ি দখল", "eli5 fence", "empty plot")),
    ELI5_NEWSPAPER_CLAIM("ELI5 Newspaper Claim", "পত্রিকা ও মাইক দাবি", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.PULSE, listOf("সংবাদপত্র দাবি", "গুজব পত্রিকা", "মাইক সংবাদ", "eli5 newspaper", "media claim")),
    ELI5_CHECKLIST_QUESTION("ELI5 Checklist & Question", "কাগজ চেকলিস্ট ও প্রশ্ন", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.BOUNCE, listOf("তালিকা প্রশ্ন", "নথির প্রশ্ন", "চেকলিস্ট প্রশ্নবোধক", "eli5 checklist", "question sheet")),
    ELI5_CAPITOL_VS_TEASTALL("ELI5 Capitol vs Teastall", "পার্লামেন্ট বনাম চায়ের দোকান", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("চায়ের দোকান", "পার্লামেন্ট বনাম", "বড় ভবন বনাম", "কেতলি চা", "eli5 teastall", "capitol debate")),
    ELI5_TIMELINE_CHAPTERS("ELI5 Year Timeline", "সাল অধ্যায় টাইমলাইন", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("সাল টাইমলাইন", "২০১৯ ২০২০ ২০২৫", "অধ্যায় শিরোনাম", "গোল্ডেন হেডলাইন", "eli5 timeline", "year chapter")),
    ELI5_BORDER_DOGFIGHT("ELI5 Border Dogfight", "সীমান্ত পতাকা ও জেট সংঘর্ষ", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.FLY_ACROSS, listOf("পতাকা সংঘর্ষ", "সীমান্ত আকাশযুদ্ধ", "প্যারাসুট আটক", "বিমান পতন", "eli5 dogfight", "border clash")),
    ELI5_MOUNTAIN_DETENTION("ELI5 Mountain Lock", "পাহাড় নদী ও আটক বলয়", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.PULSE, listOf("লাদাখ", "পাহাড় নদী", "আটক বক্স", "তালাবদ্ধ সেনা", "eli5 mountain", "detention box")),
    ELI5_BORDER_LOUDSPEAKER("ELI5 Loudspeaker Music", "সীমান্ত মাইক ও সুর", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.BOUNCE, listOf("লাউডস্পিকারে গান", "সীমান্তে মাইক", "ডিস্কো সুর", "মিউজিক নোট", "eli5 loudspeaker", "border music")),
    ELI5_CINEMA_VS_REALITY("ELI5 Cinema vs Reality", "সিনেমা বনাম বাস্তব", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.ZOOM_SLAM, listOf("বাস্তব সিনেমা", "থিয়েটার পর্দা", "হিরো কল্পনা", "অ্যাকশন পর্দা", "eli5 cinema", "cinema vs reality")),
    ELI5_CITIZENS_SOLIDARITY("ELI5 Citizens Solidarity", "নাগরিক ঐক্য ও পতাকা", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("কোনো আপস নয়", "হাত ধরে ঐক্য", "নাগরিক সংহতি", "স্বাধীনতা অধিকার", "eli5 citizens", "solidarity")),
    ELI5_MYTH_BUBBLE_DENIED("ELI5 Myth Bubble Cut", "দিবাস্বপ্ন ও মিথ্যা প্রচারণা", StickerCategory.ELI5_EXPLAINER_2D, StickerMotion.SHAKE, listOf("দিবাস্বপ্ন", "মিথ্যা প্রচারণা", "মিথ্যা মিডিয়া", "কাল্পনিক বিজয়", "eli5 myth", "daydream")),

    // 2D Flat-Vector Dark-Outlined Animation Primitives (16 reusable primitives)
    FLAT_IDEA_BULB("Flat Idea Bulb", "আইডিয়া বাতি ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.PULSE, listOf("flat idea", "vector bulb", "চিন্তা বাতি", "নতুন ধারণা ২ডি")),
    FLAT_BOOK_QUILL("Flat Book & Quill", "বই ও কলম ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.FLOAT, listOf("flat book", "vector quill", "গল্পের বই ২ডি", "ইতিহাস লিখন")),
    FLAT_COMPASS_ROUTE("Flat Compass Route", "কম্পাস ও পথ ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.SPIN_ORBIT, listOf("flat compass", "vector route", "দিকনির্দেশক ২ডি", "ভ্রমণ দিক")),
    FLAT_SCALES_BALANCE("Flat Balance Scales", "দাঁড়িপাল্লা ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.SWING_PENDULUM, listOf("flat balance", "vector scales", "ভারসাম্য পাল্লা ২ডি", "সমান বিচার")),
    FLAT_FACTORY_GEAR("Flat Gear Industry", "গিয়ার ও কারখানা ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.SPIN_ORBIT, listOf("flat gear", "vector factory", "যন্ত্রপাতি গিয়ার ২ডি", "শিল্প উৎপাদন")),
    FLAT_BRIDGE_TRAIN("Flat Bridge & Train", "সেতু ও রেল ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.FLY_ACROSS, listOf("flat train", "vector bridge", "সেতু ও রেল ২ডি", "যোগাযোগ সেতু")),
    FLAT_SOLAR_TURBINE("Flat Solar & Turbine", "সৌর ও বায়ুকল ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.SPIN_ORBIT, listOf("flat turbine", "vector wind", "সবুজ শক্তি ২ডি", "বায়ুকল ও সোলার")),
    FLAT_MICROSCOPE_CELL("Flat Microscope Lab", "অণুবীক্ষণ যন্ত্র ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.PULSE, listOf("flat microscope", "vector lab", "অণুবীক্ষণ ২ডি", "ল্যাব পরীক্ষা")),
    FLAT_CALENDAR_PLANNER("Flat Calendar Plan", "ক্যালেন্ডার সূচি ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.POP_SPRING, listOf("flat calendar", "vector planner", "কর্মপরিকল্পনা ২ডি", "তারিখ বোর্ড")),
    FLAT_SHIELD_PADLOCK("Flat Shield Padlock", "তালা ও বর্ম ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.PULSE, listOf("flat padlock", "vector guard", "ডিজিটাল তালা ২ডি", "সুরক্ষা বর্ম")),
    FLAT_MEGAPHONE_STAGE("Flat Megaphone Wave", "মঞ্চ মাইক ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.BOUNCE, listOf("flat megaphone", "vector announce", "ঘোষণা মাইক ২ডি", "মঞ্চ প্রচার")),
    FLAT_WALLET_COINS("Flat Wallet & Coins", "মানিব্যাগ ও মুদ্রা ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.BOUNCE, listOf("flat wallet", "vector budget", "মানিব্যাগ মুদ্রা ২ডি", "সঞ্চয় ও বাজেট")),
    FLAT_SATELLITE_DISH("Flat Dish Antenna", "অ্যান্টেনা সিগন্যাল ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.PULSE, listOf("flat dish", "vector antenna", "ডিশ অ্যান্টেনা ২ডি", "সংযোগ তরঙ্গ")),
    FLAT_GLOBE_TRADE_ARC("Flat Globe Trade Arc", "গ্লোব ও রুট ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.SPIN_ORBIT, listOf("flat globe", "vector export", "বৈশ্বিক সংযোগ ২ডি", "আন্তর্জাতিক রুট")),
    FLAT_HOURGLASS_FLOW("Flat Hourglass Time", "বালিঘড়ি সময় ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.SWING_PENDULUM, listOf("flat hourglass", "vector sand", "বালিঘড়ি ২ডি", "সময় প্রবাহ")),
    FLAT_ROCKET_LAUNCH_2D("Flat Rocket Launch", "রকেট উৎক্ষেপণ ২ডি", StickerCategory.FLAT_VECTOR_2D, StickerMotion.GLIDE_RISE, listOf("flat rocket", "vector launch", "রকেট উৎক্ষেপণ ২ডি", "গতি মিশন")),

    // Advanced Analytical, Storytelling & Explainer 2D Shapes (16 reusable primitives)
    ADV_FUNNEL_CONVERSION("Adv Data Funnel", "ডেটা ফিল্টার ফানেল ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.GLIDE_RISE, listOf("adv funnel", "conversion funnel", "ফিল্টার ফানেল", "বাছাই প্রক্রিয়া")),
    ADV_CAUSE_EFFECT_DOMINO("Adv Cause & Effect", "কারণ ও ফলাফল ডমিনো ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.POP_SPRING, listOf("adv domino", "cause effect", "কারণ ও ফলাফল", "ধারাবাহিক প্রভাব")),
    ADV_FLOWCHART_DECISION("Adv Decision Flow", "সিদ্ধান্ত ফ্লোচার্ট ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.PULSE, listOf("adv flowchart", "decision tree", "ফ্লোচার্ট সিদ্ধান্ত", "বিকল্প পথ বিশ্লেষণ")),
    ADV_KPI_SPEEDOMETER("Adv Telemetry Gauge", "কেপিআই স্পিডোমিটার ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.POP_SPRING, listOf("adv kpi gauge", "speedometer", "সূচক মিটার", "গতি পরিমাপক")),
    ADV_VENN_OVERLAP_2D("Adv Venn Overlap", "ভেন ডায়াগ্রাম সংযোগ ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.PULSE, listOf("adv venn", "overlap diagram", "ভেন ডায়াগ্রাম", "যৌথ ক্ষেত্র")),
    ADV_BAR_RACE_COMPARE("Adv Bar Race Chart", "তুলনামূলক বার চার্ট ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.BOUNCE, listOf("adv bar race", "ranking chart", "তুলনামূলক গ্রাফ", "শীর্ষ তালিকা চার্ট")),
    ADV_PIPELINE_STAGES("Adv 4-Stage Pipeline", "৪ ধাপের পাইপলাইন ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.FLY_ACROSS, listOf("adv pipeline", "workflow stages", "পাইপলাইন ধাপ", "কার্যপ্রবাহ মডেল")),
    ADV_PYRAMID_HIERARCHY("Adv Pyramid Hierarchy", "পিরামিড কাঠামো স্তর ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.GLIDE_RISE, listOf("adv pyramid", "tier hierarchy", "পিরামিড স্তর", "সাংগঠনিক কাঠামো")),
    ADV_GEO_PIN_RADAR("Adv Geo Target Map", "জিও পিন ও রুট রাডার ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.PULSE, listOf("adv geo radar", "target map", "জিও টার্গেট ম্যাপ", "অবস্থান বিশ্লেষণ")),
    ADV_PERSONA_QUOTE_SPLIT("Adv Speaker Quote Card", "বক্তা ও উক্তি কার্ড ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.POP_SPRING, listOf("adv persona quote", "speaker card", "বক্তার উক্তি কার্ড", "মন্তব্য বিশ্লেষণ")),
    ADV_BEFORE_AFTER_SLIDER("Adv Before vs After", "পূর্ব বনাম বর্তমান স্লাইডার ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.ZOOM_SLAM, listOf("adv before after", "split slider", "আগে ও পরে তুলনা", "পরিবর্তন স্লাইডার")),
    ADV_RISK_MATRIX_GRID("Adv Risk Matrix 3x3", "ঝুঁকি ম্যাট্রিক্স গ্রিড ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.SHAKE, listOf("adv risk matrix", "heatmap grid", "ঝুঁকি ম্যাট্রিক্স", "সংকট মূল্যায়ন")),
    ADV_SUPPLY_CHAIN_NODES("Adv Supply Loop", "সাপ্লাই চেইন নেটওয়ার্ক ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.SPIN_ORBIT, listOf("adv supply chain", "logistics loop", "সরবরাহ শৃঙ্খল", "উৎপাদন থেকে বাজার")),
    ADV_TIMELINE_MILESTONES_4("Adv 4-Node Timeline", "৪-বিন্দু সময়রেখা ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.GLIDE_RISE, listOf("adv timeline 4", "milestone track", "চার ধাপের সময়রেখা", "ইতিহাসের গতিপথ")),
    ADV_ALERT_BROADCAST_HUB("Adv Broadcast Shockwave", "সম্প্রচার তরঙ্গ হাব ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.PULSE, listOf("adv broadcast hub", "signal wave", "সম্প্রচার হাব", "সতর্কতা তরঙ্গ")),
    ADV_AI_CORE_SYNAPSE("Adv AI Core Synapse", "এআই সিন্যাপ্স কোর ২ডি", StickerCategory.ADVANCED_2D, StickerMotion.SPIN_ORBIT, listOf("adv ai synapse", "neural core", "এআই কোর নেটওয়ার্ক", "স্মার্ট বিশ্লেষণ")),

    // Scalable SVG Vector Path Illustrations (`SVG_*`, 16 primitives)
    SVG_GLOBE_GEO("SVG World & Geo Pin", "বিশ্ব মানচিত্র ও অবস্থান SVG", StickerCategory.SVG_VECTOR, StickerMotion.PULSE, listOf("svg map", "svg globe", "মানচিত্র svg", "বিশ্ব মানচিত্র", "অবস্থান", "সীমান্ত", "গাজা", "ফিলিস্তিন")),
    SVG_FIGHTER_AIRSPACE("SVG Jet & Airspace", "যুদ্ধবিমান ও আকাশ SVG", StickerCategory.SVG_VECTOR, StickerMotion.FLY_ACROSS, listOf("svg jet", "svg plane", "বিমান svg", "বিমান হামলা", "যুদ্ধবিমান", "আকাশসীমা")),
    SVG_ATHLETE_SPORTS("SVG Athlete & Trophy", "ক্রীড়া ও খেলোয়াড় SVG", StickerCategory.SVG_VECTOR, StickerMotion.BOUNCE, listOf("svg sports", "svg athlete", "খেলা svg", "খেলোয়াড়", "বাস্কেটবল", "ক্রিকেট", "ফুটবল", "অলিম্পিক", "অধিনায়ক")),
    SVG_PARLIAMENT_CIVIC("SVG Capitol & Law", "সংসদ ও সরকার SVG", StickerCategory.SVG_VECTOR, StickerMotion.FLOAT, listOf("svg gov", "svg capitol", "সংসদ svg", "সরকার", "আইন", "নির্বাচন", "মন্ত্রণালয়")),
    SVG_FINANCE_CHART("SVG Economy & Numbers", "অর্থনীতি ও সংখ্যা চার্ট SVG", StickerCategory.SVG_VECTOR, StickerMotion.POP_SPRING, listOf("svg chart", "svg finance", "চার্ট svg", "টাকা", "শতাংশ", "প্রবৃদ্ধি", "বাজার", "অর্থনীতি")),
    SVG_PEOPLE_CROWD("SVG People & Toll", "জনসংখ্যা ও মানবিক SVG", StickerCategory.SVG_VECTOR, StickerMotion.PULSE, listOf("svg people", "svg crowd", "মানুষ svg", "জনতা", "শরণার্থী", "সদস্য", "যুব", "নাগরিক")),
    SVG_NEWS_MIC_PRESS("SVG Press & Quote", "সংবাদ ও বক্তব্য মাইক SVG", StickerCategory.SVG_VECTOR, StickerMotion.BOUNCE, listOf("svg mic", "svg press", "সংবাদ svg", "বক্তব্য", "রিপোর্ট", "তথ্যমতে", "ঘোষণা")),
    SVG_CRISIS_SHIELD("SVG Crisis & Defense", "সংকট ও নিরাপত্তা বর্ম SVG", StickerCategory.SVG_VECTOR, StickerMotion.SHAKE, listOf("svg shield", "svg alert", "সতর্কতা svg", "হামলা", "বিস্ফোরণ", "সংঘর্ষ", "যুদ্ধ", "নিরাপত্তা")),
    SVG_MEDICAL_AID("SVG Medical & Rescue", "চিকিৎসা ও উদ্ধার SVG", StickerCategory.SVG_VECTOR, StickerMotion.PULSE, listOf("svg medical", "svg aid", "চিকিৎসা svg", "হাসপাতাল", "আহত", "উদ্ধার", "অ্যাম্বুলেন্স")),
    SVG_AI_BRAIN_NET("SVG AI & Tech Core", "প্রযুক্তি ও এআই নেট SVG", StickerCategory.SVG_VECTOR, StickerMotion.SPIN_ORBIT, listOf("svg ai", "svg tech", "প্রযুক্তি svg", "এআই", "ডিজিটাল", "নেটওয়ার্ক", "সার্ভার")),
    SVG_FACTORY_POWER("SVG Industry & Energy", "শিল্প ও বিদ্যুৎ গিয়ার SVG", StickerCategory.SVG_VECTOR, StickerMotion.SPIN_ORBIT, listOf("svg factory", "svg gear", "কারখানা svg", "শিল্প", "বিদ্যুৎ", "গ্যাস", "জ্বালানি")),
    SVG_EDUCATION_BOOK("SVG Education & Study", "শিক্ষা ও গবেষণা বই SVG", StickerCategory.SVG_VECTOR, StickerMotion.FLOAT, listOf("svg book", "svg edu", "শিক্ষা svg", "বই", "গবেষণা", "স্কুল", "বিশ্ববিদ্যালয়")),
    SVG_CARGO_TRANSIT("SVG Ship & Transit", "পরিবহন ও বন্দর SVG", StickerCategory.SVG_VECTOR, StickerMotion.FLY_ACROSS, listOf("svg transit", "svg ship", "পরিবহন svg", "বন্দর", "রেল", "গাড়ি", "সড়ক")),
    SVG_CLIMATE_NATURE("SVG Earth & Climate", "পরিবেশ ও দুর্যোগ SVG", StickerCategory.SVG_VECTOR, StickerMotion.FLOAT, listOf("svg earth", "svg climate", "পরিবেশ svg", "জলবায়ু", "বন্যা", "বৃষ্টি", "নদী")),
    SVG_TIMELINE_CLOCK("SVG Time & History", "সময় ও ইতিহাস ঘড়ি SVG", StickerCategory.SVG_VECTOR, StickerMotion.SWING_PENDULUM, listOf("svg clock", "svg history", "সময় svg", "ইতিহাস", "বছর", "তারিখ", "সময়রেখা")),
    SVG_MEMORIAL_TRIBUTE("SVG Tribute & Memorial", "শোক ও শ্রদ্ধাঞ্জলি SVG", StickerCategory.SVG_VECTOR, StickerMotion.FLOAT, listOf("svg memorial", "svg tribute", "শোক svg", "নিহত", "প্রাণহানি", "প্রাণ হারিয়েছেন", "শহীদ", "শ্রদ্ধা")),

    // Rich HTML-Parity Editorial & Infographic Shapes
    STAT_QUADRANT_2X2("2x2 Animated Stat Grid", "২×২ পরিসংখ্যান গ্রিড", StickerCategory.TECH_MONEY, StickerMotion.POP_SPRING, listOf("2x2 stats", "quadrant grid", "per capita", "পরিসংখ্যান গ্রিড", "তথ্য কার্ড", "৪ দফা")),
    CALENDAR_DATE_SPAN("Date Range Calendar", "তারিখ রেঞ্জ ক্যালেন্ডার", StickerCategory.TIME_EVENT, StickerMotion.POP_SPRING, listOf("calendar range", "date span", "তারিখ ক্যালেন্ডার", "সময়সীমা", "দিন গণনা", "সপ্তাহ")),
    DIPLOMACY_MULTI_FLAG("Multi-Flag Diplomacy", "আন্তর্জাতিক কূটনীতি সেতু", StickerCategory.MILITARY_BORDER, StickerMotion.FLOAT, listOf("diplomacy flags", "bilateral bridge", "কূটনীতি সেতু", "দ্বিপাক্ষিক সম্পর্ক", "পতাকা", "সমঝোতা")),
    SHIP_GEAR_SCHOLAR("Trade Ship, Gear & Scholar", "জাহাজ গিয়ার ও বৃত্তি", StickerCategory.BUSINESS_CORP, StickerMotion.FLY_ACROSS, listOf("cargo ship gear", "trade scholar", "বাণিজ্য জাহাজ", "বৃত্তি ও শিল্প", "আমদানি রপ্তানি")),

    // Show-Don't-Tell Cinema Storytelling Dioramas (8 dedicated HTML-parity scenes)
    STORY_BANK_MONEY_FLOW("Bank & Currency Split", "ব্যাংক ও টাকার প্রবাহ", StickerCategory.TECH_MONEY, StickerMotion.FLOAT, listOf("bank flow", "currency split", "ব্যাংক লেনদেন", "টাকার প্রবাহ", "গ্রাহক ব্যাংক", "সুদ", "হিসাব", "পকেট খালি", "মানিব্যাগ")),
    STORY_SOURCE_STAMP_STACK("Source Stack & Stamp", "তথ্যসূত্র ও সিলমোহর", StickerCategory.GOV_CARD, StickerMotion.POP_SPRING, listOf("fact check stamp", "source verified", "বাংলাফ্যাক্ট", "তথ্যসূত্র", "যাচাই", "সিলমোহর", "রিপোর্ট নিশ্চিত", "ভেরিফায়েড")),
    STORY_MAP_MULTI_PIN("Tactical Multi-Pin Map", "ম্যাপ ও লোকেশন পিন", StickerCategory.MILITARY_BORDER, StickerMotion.PULSE, listOf("multi pin map", "location pins", "মানচিত্র পিন", "অঞ্চল পিন", "ম্যাপ লোকেশন", "উপজেলা ম্যাপ", "সীমান্ত পিন")),
    STORY_TIMELINE_CLOCK_SPARK("Cause -> Sparkline & Clock", "কারণ-ফলাফল ও সময় গ্রাফ", StickerCategory.TIME_EVENT, StickerMotion.GLIDE_RISE, listOf("cause effect graph", "rising sparkline", "সময়ের গ্রাফ", "ঊর্ধ্বমুখী রেখা", "কারণ ফলাফল", "ঘড়ি ও চার্ট", "তীব্রতা বৃদ্ধি")),
    STORY_SUMMIT_DELEGATES("Parliament & Summit Cards", "সংসদ ও শীর্ষ বৈঠক", StickerCategory.GOV_CARD, StickerMotion.FLOAT, listOf("summit delegates", "diplomatic talks", "শীর্ষ বৈঠক", "কূটনৈতিক বৈঠক", "সংসদ ভবন", "প্রতিনিধি দল", "দ্বিপাক্ষিক বৈঠক")),
    STORY_SHUTTER_CLOSED_LOCK("Shuttered Market Lock", "দোকান বন্ধ ও তালা", StickerCategory.BUSINESS_CORP, StickerMotion.ZOOM_SLAM, listOf("market closed", "shop shutter", "দোকান বন্ধ", "শাটার নামানো", "বাজার বন্ধ", "কারখানা বন্ধ", "তালাবদ্ধ", "ধর্মঘট বন্ধ")),
    STORY_ROAD_BARRICADE_BUS("Road Block & Ambulance", "সড়ক অবরোধ ও অ্যাম্বুলেন্স", StickerCategory.CITY_ROAD, StickerMotion.SHAKE, listOf("road barricade", "bus stopped", "সড়ক অবরোধ", "বাস চলাচল বন্ধ", "রাস্তা বন্ধ", "ব্যারিকেড", "অ্যাম্বুলেন্স আটকা")),
    STORY_COMIC_CLASH_BUBBLE("Comic Thought & Clash", "কমিক ভাবনা ও সংঘর্ষ", StickerCategory.CARTOON_SPOOKY, StickerMotion.BOUNCE, listOf("comic clash", "thought bubble", "কমিক দৃশ্য", "ভাবনা বাবল", "ধস্তাধস্তি ধুলো", "রোস্ট কমিক", "বক্তব্য বাবল")),

    // Expanded Reference-Matched Storytelling Dioramas (Anatomy, Accident, Crime Alert, Mystery, Education, Geo War)
    STORY_BODY_JOINT_ANATOMY("Body & Joint Anatomy", "শরীর ও জয়েন্ট অ্যানাটমি", StickerCategory.HEALTH_RESCUE, StickerMotion.PULSE, listOf("body anatomy", "joint pain", "knee joint", "skeleton", "spine", "muscle", "শরীর", "জয়েন্ট", "হাঁটু", "কোমর", "হাড়", "মেরুদণ্ড", "অস্থিসন্ধি", "বাত ব্যথা", "পেশি", "স্নায়ু", "রক্তচলাচল")),
    STORY_ROAD_ACCIDENT_SCENE("Road Accident Scene", "সড়ক দুর্ঘটনা দৃশ্য", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("road accident", "highway crash", "vehicle collision", "car crash", "সড়ক দুর্ঘটনা", "মহাসড়ক দুর্ঘটনা", "বাস-ট্রাক সংঘর্ষ", "এক্সিডেন্ট", "অ্যাক্সিডেন্ট", "মোটরসাইকেল দুর্ঘটনা", "মুখোমুখি সংঘর্ষ")),
    STORY_CRIME_CLASH_ALERT("Crime & Clash Alert", "সংঘর্ষ ও অপরাধ সতর্কতা", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("crime alert", "clash scene", "brawl investigation", "police tape", "কোপাকুপি", "কুপিয়ে", "ছিনতাই", "হামলা", "সংঘর্ষ", "মারামারি", "ক্রাইম সিন", "পুলিশি তদন্ত", "অপরাধ দমন")),
    STORY_MYSTERY_UNKNOWN_FACT("Mystery & Unknown Facts", "জানা-অজানা ও রহস্য", StickerCategory.CARTOON_SPOOKY, StickerMotion.FLOAT, listOf("mystery fact", "unknown truth", "did you know", "secret dossier", "জানা অজানা", "জানা-অজানা", "অজানা তথ্য", "অবাক করা তথ্য", "গোপন রহস্য", "রহস্যময়", "অবিশ্বাস্য সত্য")),
    STORY_EDU_EXAMPLE_STEP("Educational Example Card", "শিক্ষামূলক উদাহরণ ও ধাপ", StickerCategory.SPORTS_EDU, StickerMotion.POP_SPRING, listOf("education example", "step tutorial", "how it works", "lesson demo", "উদাহরণ", "শিক্ষামূলক", "টিউটোরিয়াল", "ধাপে ধাপে", "ব্যাখ্যা", "উদাহরণস্বরূপ", "সহজ সূত্র")),
    STORY_GEO_WAR_BRIEFING("Geo & War Airspace Map", "যুদ্ধ ও ভূরাজনীতি ব্রিফিং", StickerCategory.DEFENSE_AVIATION_2D, StickerMotion.PULSE, listOf("war briefing", "geopolitics map", "airspace defense", "border tension", "যুদ্ধ পরিস্থিতি", "ভূরাজনীতি", "আকাশসীমা", "সীমান্ত উত্তেজনা", "সামরিক কৌশল", "প্রতিরক্ষা বলয়")),
    STORY_VEHICLE_COLLISION_NEWS("Bike-Bus Vehicle Crash", "মোটরসাইকেল-বাস সংঘর্ষ", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("bike bus crash", "motorcycle bus collision", "মোটরসাইকেল বাস সংঘর্ষ", "মোটর সাইকেল বাস সংঘর্ষ", "বাইক বাস সংঘর্ষ", "বাস ট্রাক মুখোমুখি", "সিএনজি সংঘর্ষ", "সড়ক সংঘর্ষ")),
    STORY_FIRE_GAS_EXPLOSION("Factory & Gas Explosion", "আগুন ও গ্যাস বিস্ফোরণ", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("factory fire", "gas explosion", "shop fire", "ফ্যাক্টরিতে আগুন", "কারখানায় আগুন", "গ্যাস বিস্ফোরণ", "দোকানে আগুন", "সিলিন্ডার বিস্ফোরণ", "অগ্নিকাণ্ড", "বিস্ফোরণ")),
    STORY_LAUNCH_WATER_RESCUE("Launch Sinking & Rescue", "লঞ্চ ডুবি ও নিখোঁজ উদ্ধার", StickerCategory.WATER_SKY, StickerMotion.SHAKE, listOf("launch sinking", "ferry capsize", "boat sink missing", "লঞ্চ ডুবি", "লঞ্চডুবি", "ইঞ্জিন সমস্যা লঞ্চ", "ফেরি ডুবি", "নৌকা ডুবি", "নিখোঁজ শতাধিক", "নদীতে উদ্ধার")),
    STORY_AVIATION_CRASH_ALERT("Plane Crash Emergency", "বিমান বিধ্বস্ত ও উদ্ধার", StickerCategory.AIR_SKY, StickerMotion.SHAKE, listOf("plane crash", "aircraft down", "helicopter crash", "বিমান বিধ্বস্ত", "হেলিকপ্টার বিধ্বস্ত", "উড়োজাহাজ দুর্ঘটনা", "রানওয়ে দুর্ঘটনা", "ব্ল্যাক বক্স")),
    STORY_BORDER_CLASH_ALERT("Border Firing & BGB-BSF", "সীমান্তে গোলাগুলি ও সতর্কতা", StickerCategory.WAR_FIGHT, StickerMotion.SHAKE, listOf("border firing", "bgb bsf clash", "border tension", "সীমান্তে গোলাগুলি", "সীমান্তে গুলাগুলি", "বিএসএফ গুলি", "বিজিবি বিএসএফ", "দুই দেশের গোলাগুলি", "কাঁটাতার সীমান্ত")),
    STORY_HAZARD_ELECTRIC_SNAKE("Electrocution & Snakebite", "বিদ্যুৎস্পৃষ্ট ও সাপের কামড়", StickerCategory.HEALTH_RESCUE, StickerMotion.SHAKE, listOf("electrocution", "electric shock death", "snakebite", "venomous snake", "বিদ্যুৎ সংস্পর্শে", "বিদ্যুৎস্পৃষ্ট", "কারেন্ট শক", "সাপের কামড়", "সাপের কামড়ে", "রাসেলস ভাইপার", "বিষধর সাপ")),

    // 12 Cinematic 2D Animated Storytelling, Moral Fable, Animal/Bird, Folk Tale & Village Life Dioramas
    STORY_FABLE_JOURNEY_QUEST("Fable Travelers & Quest", "যাত্রা ও গুপ্তধনের সন্ধান", StickerCategory.MORAL_STORY_2D, StickerMotion.FLOAT, listOf("travelers quest", "four youths journey", "treasure hunt", "অনেক দিন আগের কথা", "চারজন যুবক", "গুপ্তধনের সন্ধানে", "অনেক পথ পাড়ি", "নির্জন জায়গায়", "ভ্রমণ যাত্রা", "জঙ্গলের পথ")),
    STORY_TREASURE_GOLD_FIND("Golden Treasure Discovery", "স্বর্ণ ও গুপ্তধন আবিষ্কার", StickerCategory.MORAL_STORY_2D, StickerMotion.POP_SPRING, listOf("gold treasure", "four gold pieces", "treasure chest", "স্বর্ণের টুকরো", "চারটি মূল্যবান স্বর্ণ", "সোনা-সম্পদ", "গুপ্তধন খুঁজে পেল", "স্বর্ণ দেখে", "ধনরত্ন", "সোনা দিয়ে")),
    STORY_GREED_SHADOW_THOUGHT("Greed & Dark Temptation", "লোভ, মোহ ও অন্ধ চিন্তা", StickerCategory.MORAL_STORY_2D, StickerMotion.PULSE, listOf("greed shadow", "blinded by greed", "selfish thought", "লোভ", "লোভী মানুষ", "লোভে অন্ধ", "লোভে পড়ল", "আনন্দের আড়ালে লোভ", "হিংসা", "স্বার্থপরতা", "কুচিন্তা")),
    STORY_MARKET_FOOD_ERRAND("Village Bazaar Food Errand", "গ্রাম্য বাজার ও খাবার সংগ্রহ", StickerCategory.MORAL_STORY_2D, StickerMotion.FLOAT, listOf("village market food", "food errand", "meal basket", "খাবার সংগ্রহ", "বাজারে পাঠানো", "খাবার কেনার পর", "খাবার নিয়ে ফিরে", "খাবার খেতে শুরু", "গ্রাম্য হাট", "অপেক্ষা করতে লাগল")),
    STORY_CONSPIRACY_WHISPER_PLOT("Secret Conspiracy & Betrayal", "গোপন ষড়যন্ত্র ও কূটবুদ্ধি", StickerCategory.MORAL_STORY_2D, StickerMotion.SHAKE, listOf("secret conspiracy", "betrayal plot", "whispering trap", "ভয়ংকর চিন্তা", "গোপন পরিকল্পনা", "পরিকল্পনা অনুযায়ী", "ষড়যন্ত্র", "ফন্দি আঁটল", "বিশ্বাসঘাতকতা", "আক্রমণ করল")),
    STORY_POISON_BOWL_BETRAYAL("Poison Vial & Meal Plot", "খাবারে বিষ ও গোপন ফাঁদ", StickerCategory.MORAL_STORY_2D, StickerMotion.SHAKE, listOf("poison food", "poisoned meal", "hidden venom", "বিষ মিশিয়ে", "খাবারের মধ্যে বিষ", "বিষের প্রতিক্রিয়া", "বিষ মেশানো", "গোপনে বিষ", "বিষাক্ত খাবার")),
    STORY_TRAGIC_END_ABANDONED_GOLD("Fateful End & Abandoned Gold", "পতন, শূন্যতা ও পড়ে থাকা সোনা", StickerCategory.MORAL_STORY_2D, StickerMotion.FLOAT, listOf("abandoned gold", "tragic fate", "empty hands", "মৃত্যুর কোলে", "কেউই বেঁচে রইল না", "সোনা সেখানেই পড়ে রইল", "ভোগ করতে পারল না", "ধ্বংসের কারণ", "শূন্য হাত", "পরিণতি")),
    STORY_MORAL_LESSON_SCROLL("Moral Lesson & Conscience", "গল্পের শিক্ষা ও বিবেকের পাল্লা", StickerCategory.MORAL_STORY_2D, StickerMotion.GLIDE_RISE, listOf("moral of the story", "conscience scale", "wisdom scroll", "গল্পের শিক্ষা", "নৈতিক শিক্ষা", "বিবেক", "বন্ধুত্ব", "বিশ্বাস", "মনে রাখবেন", "সততা", "অন্যায়ের পথ", "জীবনের শিক্ষা")),
    STORY_FOREST_ANIMAL_FABLE("Forest Animals 2D Fable", "বন ও পশুর গল্প অ্যানিমেশন", StickerCategory.ANIMALS, StickerMotion.BOUNCE, listOf("animal fable", "forest story", "lion fox rabbit tortoise", "পশুর গল্প", "বনের গল্প", "সিংহ ও ইঁদুর", "চতুর শিয়াল", "খরগোশ ও কচ্ছপ", "বনের রাজা", "হাতি", "হরিণ", "বানর", "জঙ্গলের প্রাণী")),
    STORY_BIRD_SKY_FABLE("Birds & Sky 2D Fable", "পাখি, আকাশ ও ডানার গল্প", StickerCategory.ANIMALS, StickerMotion.FLY_ACROSS, listOf("bird fable", "thirsty crow", "flying birds story", "পাখির গল্প", "তৃষ্ণার্ত কাক", "কাক", "কবুতর", "চড়ুই", "ময়ূর", "ঈগল", "সোনার ডিম পাড়া হাঁস", "টিয়া পাখি", "পাখির বাসা")),
    STORY_KING_PALACE_FOLKTALE("Royal Palace & Folk Tale", "রাজা-রানী, প্রাসাদ ও লোককথা", StickerCategory.STORYBOOK_2D, StickerMotion.FLOAT, listOf("king palace", "folk tale", "royal court", "রাজা", "রানী", "রাজপুত্র", "রাজকন্যা", "রাজপ্রাসাদ", "বাদশাহ", "উজির", "সিংহাসন", "রূপকথা", "লোককথা", "ঠাকুরমার ঝুলি")),
    STORY_VILLAGE_STORY_LIFE("Bengal Village & Farmer Tale", "গ্রামবাংলার গল্প ও কৃষক-পরিবার", StickerCategory.STORYBOOK_2D, StickerMotion.FLOAT, listOf("village story", "honest woodcutter", "farmer life", "গ্রামের গল্প", "সৎ কাঠুরে", "সোনার কুঠার", "কৃষক", "জেলে", "রাখাল বালক", "নদীর পাড়ে গ্রাম", "দরিদ্র পরিবার", "দাদা দাদির গল্প")),
    // 8 Additional Dedicated Storybook 2D Animated Dioramas (20 Total Animated Story Scenes)
    STORY_MAGIC_FOREST_FANTASY("Enchanted Fantasy & Magic", "রূপকথা, পরী ও জাদুর বন", StickerCategory.STORYBOOK_2D, StickerMotion.FLOAT, listOf("fairy tale", "magic lamp", "enchanted forest", "রূপকথা", "পরী", "জাদুর বন", "জাদুর কাঠি", "আলাদিনের চেরাগ", "দৈত্য", "জাদুকর", "মায়াবী জঙ্গল", "সোনার কাঠি", "পক্ষীরাজ ঘোড়া")),
    STORY_OCEAN_RIVER_VOYAGE("River Boat & Ocean Voyage", "নৌকা ভ্রমণ, নদী ও সমুদ্র গল্প", StickerCategory.STORYBOOK_2D, StickerMotion.FLOAT, listOf("river boat story", "ocean voyage", "island adventure", "নদীর গল্প", "মাঝি", "জেলে নৌকা", "সমুদ্র যাত্রা", "অজানা দ্বীপ", "পালতোলা নৌকা", "সিন্দবাদ", "জাহাজ ভ্রমণ", "নদীর তীরে")),
    STORY_HORROR_MYSTERY_NIGHT("Mystery Mansion & Night Tale", "রহস্য, ভৌতিক রাত ও জমিদার বাড়ি", StickerCategory.STORYBOOK_2D, StickerMotion.PULSE, listOf("mystery night", "haunted mansion", "spooky tale", "ভূতের গল্প", "রহস্যময় রাত", "পুরনো জমিদার বাড়ি", "অন্ধকার রাত", "অলৌকিক ঘটনা", "গা ছমছমে", "গভীর রাত", "কুয়াশাচ্ছন্ন পথ")),
    STORY_FAMILY_LOVE_EMOTION("Family Warmth & Emotion", "মা-বাবা, পরিবার ও ভালোবাসার গল্প", StickerCategory.STORYBOOK_2D, StickerMotion.GLIDE_RISE, listOf("family story", "mother love", "heartwarming tale", "মায়ের ভালোবাসা", "বাবার ত্যাগ", "পরিবারের গল্প", "ভাই বোনের ভালোবাসা", "আবেগঘন গল্প", "সন্তানের মায়া", "বৃদ্ধ মা-বাবা", "দাম্পত্য গল্প")),
    STORY_SCHOOL_SCIENCE_KID("Kids School & Science Story", "শিশু-কিশোর, স্কুল ও বিজ্ঞানের গল্প", StickerCategory.STORYBOOK_2D, StickerMotion.POP_SPRING, listOf("kids educational story", "school lesson", "science discovery", "শিশুদের গল্প", "ছোটদের গল্প", "স্কুলের গল্প", "শিক্ষক ও ছাত্র", "বিজ্ঞানীর গল্প", "আবিষ্কারের গল্প", "ছাত্রজীবন", "বই পড়ার আনন্দ")),
    STORY_FARM_HARVEST_SEASON("Golden Paddy & Bengal Seasons", "ধানক্ষেত, বর্ষা ও বাংলার ঋতু গল্প", StickerCategory.STORYBOOK_2D, StickerMotion.FLOAT, listOf("harvest season", "bengal monsoon", "paddy field story", "ধানক্ষেত", "সোনার ফসল", "বর্ষাকাল", "বৃষ্টির দিন", "শীতের সকাল", "শরতের কাশফুল", "কৃষকের হাসি", "নবান্ন উৎসব")),
    STORY_ADVENTURE_MOUNTAIN_CAMP("Mountain Quest & Campfire", "পাহাড় অভিযান, গুহা ও ক্যাম্পফায়ার", StickerCategory.STORYBOOK_2D, StickerMotion.BOUNCE, listOf("mountain adventure", "campfire tale", "cave exploration", "পাহাড় অভিযান", "রোমাঞ্চকর অভিযান", "গুহার রহস্য", "ক্যাম্পফায়ার", "পর্বতারোহণ", "ট্রেকিং গল্প", "দুঃসাহসিক যাত্রা", "মরুভূমির অভিযান")),
    STORY_WISE_COURT_JUSTICE("Wise Judge, Birbal & Wit Tale", "বুদ্ধির গল্প, বীরবল ও গোপাল ভাঁড়", StickerCategory.STORYBOOK_2D, StickerMotion.POP_SPRING, listOf("wise judge", "birbal gopal bhar", "clever riddle", "বুদ্ধির গল্প", "গোপাল ভাঁড়", "বীরবল", "নাসিরুদ্দিন হোজ্জা", "বিচারকের রায়", "বুদ্ধিমান ছেলে", "ধাঁধার সমাধান", "পণ্ডিত ও মূর্খ")),

    // 14 Fact-News Tactical 2D Animated Dioramas (Reference Video Style: Dynamic Counts 1..20, Border, Crime, Kidnap, Child Protection, Food, Hospital ECG, Politics)
    NEWS_BORDER_CLASH_BUNKER("Border Bunker & Forces Clash", "সীমান্ত বাঙ্কার, সেনা-বিজিবি ও গোলাগুলি", StickerCategory.MILITARY_BORDER, StickerMotion.SHAKE, listOf("border clash", "bgb army bunker", "knf firing", "সীমান্ত বাঙ্কার", "বিজিবি ও সেনাবাহিনী", "সেনাবাহিনী অভিযান", "কেএনএফ", "পাহাড়ি সন্ত্রাসী", "গুলি বিনিময়", "যৌথ বাহিনী")),
    NEWS_NUMBERED_SUSPECT_LINEUP("Numbered Suspect & Force Lineup", "সংখ্যাভিত্তিক আটক, সদস্য ও আসামি সারি", StickerCategory.CRIME_CONFLICT, StickerMotion.POP_SPRING, listOf("suspect lineup", "arrested group", "numbered count", "আটক সদস্য", "গ্রেপ্তার আসামি", "জঙ্গি আটক", "হাতকড়া", "জন সদস্য", "একজন দশজন", "স্পটলাইট আসামি")),
    NEWS_WOUNDED_TARGET_HUD("Wounded Soldier & Target HUD", "গুলিবিদ্ধ ও আহত সদস্য টার্গেট দৃশ্য", StickerCategory.HEALTH_RESCUE, StickerMotion.PULSE, listOf("wounded hud", "gunshot target", "injured soldier", "গুলিবিদ্ধ", "আহত সদস্য", "ল্যান্স নায়েক", "কাঁধে গুলি", "আহত সৈন্য", "গুলি লেগেছে")),
    NEWS_MAP_ATTACK_ROUTE("Tactical Border Map & Attack Arc", "মানচিত্র, লাল সীমান্ত ও হামলার রুট", StickerCategory.MILITARY_BORDER, StickerMotion.PULSE, listOf("tactical border map", "attack route", "rangamati bandarban map", "মানচিত্র রুট", "রাঙ্গামাটি", "বান্দরবান", "বিলাইছড়ি", "হামলার পথ", "লাল সীমান্ত", "মিয়ানমার সীমান্ত")),
    NEWS_MAP_HELI_EVAC("Medical Helicopter Map Evac", "মানচিত্র ও হেলিকপ্টারে জরুরি উদ্ধার", StickerCategory.HEALTH_RESCUE, StickerMotion.FLY_ACROSS, listOf("heli medevac", "air evacuation map", "সামরিক হাসপাতাল", "হেলিকপ্টার উদ্ধার", "চট্টগ্রাম হাসপাতাল", "আকাশপথে স্থানান্তর", "জরুরি হেলিকপ্টার")),
    NEWS_RADAR_PIN_CLUSTER("Radar Sweep & Numbered Pins", "রাডার স্ক্যান ও নম্বরযুক্ত অবস্থান পিন", StickerCategory.MILITARY_BORDER, StickerMotion.SPIN_ORBIT, listOf("radar pins", "numbered hotspots", "রাডার পিন", "অবস্থান শনাক্ত", "আটক অভিযান", "অঞ্চল পিন", "পাহাড়ি আস্তানা")),
    NEWS_NIGHT_DRONE_SEARCHLIGHT("Night Watchtower, Drone & Patrol", "রাতের সার্চলাইট, ড্রোন ও যৌথ টহল", StickerCategory.MILITARY_BORDER, StickerMotion.FLOAT, listOf("night drone searchlight", "watchtower patrol", "রাতের টহল", "সার্চলাইট", "নজরদারি ড্রোন", "যৌথ বাহিনী টহল", "চেকপোস্ট")),
    NEWS_MAP_RULER_NO_COMPROMISE("BD Sovereignty & No Compromise", "এক ইঞ্চি মাটি ও কোনো আপস নয়", StickerCategory.GOV_CARD, StickerMotion.ZOOM_SLAM, listOf("no compromise", "one inch land", "বাংলাদেশ মানচিত্র", "এক ইঞ্চি মাটি", "কোনো আপস হবে না", "সার্বভৌমত্ব রক্ষা", "আপসহীন অবস্থান")),
    NEWS_UNDERGROUND_ROOT_UPROOT("Uprooting Terror & Corruption Roots", "অন্ধকার শিকড় ও সন্ত্রাস উপড়ে ফেলা", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("uproot terror", "underground roots", "শিকড় উপড়ে ফেলা", "জঙ্গিবাদ নির্মূল", "সন্ত্রাসের শিকড়", "অপরাধের মূল", "নির্মূল অভিযান")),
    NEWS_HOSPITAL_ECG_RECOVERY("Night Hospital & Green ECG Pulse", "হাসপাতাল, হৃদস্পন্দন ও সুস্থতা কামনা", StickerCategory.HEALTH_RESCUE, StickerMotion.HEARTBEAT_DOUBLE, listOf("hospital ecg", "heartbeat monitor", "সুস্থতা কামনা", "ইসিজি হার্টবিট", "চিকিৎসাধীন", "জরুরি ওয়ার্ড", "হাসপাতালে ভর্তি")),
    NEWS_KIDNAPPING_RESCUE_ALERT("Kidnapping Alert & Search Rescue", "অপহরণ সতর্কতা ও জিম্মি উদ্ধার অভিযান", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("kidnapping rescue", "hostage alert", "অপহরণ", "অপহৃত", "মুক্তিপণ", "জিম্মি উদ্ধার", "নিখোঁজ সন্ধান", "গুম ও অপহরণ")),
    NEWS_CHILD_PROTECTION_ABUSE("Child Protection & Abuse Shield", "শিশু নির্যাতন প্রতিরোধ ও সুরক্ষা বর্ম", StickerCategory.FAMILY_LIFE, StickerMotion.PULSE, listOf("child protection", "child abuse shield", "শিশু নির্যাতন", "শিশু অপব্যবহার", "শিশু শ্রম", "শিশু সুরক্ষা", "হেল্পলাইন ১০৯৮", "অসহায় শিশু")),
    NEWS_FOOD_CRISIS_INSPECTION("Food Crisis, Ration & Adulteration Check", "খাদ্য সংকট, ভেজাল অভিযান ও বাজার তদারকি", StickerCategory.BUSINESS_CORP, StickerMotion.BOUNCE, listOf("food crisis inspection", "food adulteration", "খাদ্য", "খাদ্য সংকট", "ভেজাল খাদ্য", "রেশন বিতরণ", "বাজার তদারকি", "চাল ডাল মজুত", "নিরাপদ খাদ্য")),
    NEWS_ROBBERY_TERROR_CRIME("Robbery, Terror & Homicide Investigation", "ডাকাতি, সন্ত্রাস, খুনাখুনি ও অপরাধ তদন্ত", StickerCategory.CRIME_CONFLICT, StickerMotion.SHAKE, listOf("robbery terror crime", "homicide investigation", "ডাকাত", "ডাকাতি", "সন্ত্রাসী কর্মকাণ্ড", "খুনাখুনি", "মারামারি", "অপব্যবহার", "ভুল তদন্ত", "অপরাধ দমন")),

    // 8 Soft Reference-Style Broadcast Explainer 2D Dioramas (Matte Pastel & Clean Editorial Grammar)
    SOFT_DECISION_BALANCE_CARD("Soft Decision & Ethics Balance", "সিদ্ধান্ত, নৈতিকতা ও তুলনামূলক পাল্লা", StickerCategory.SOFT_EXPLAINER_2D, StickerMotion.FLOAT, listOf("soft balance", "ethics dilemma", "choice compare", "সিদ্ধান্ত", "নৈতিকতা", "তুলনা", "পক্ষে বিপক্ষে", "ভালো মন্দ", "বিবেচনা", "যুক্তি")),
    SOFT_SOCIETY_COMMUNITY_CIRCLE("Soft Community & Unity Network", "সমাজ, জনগণ ও সম্মিলিত মানুষ", StickerCategory.SOFT_EXPLAINER_2D, StickerMotion.POP_SPRING, listOf("soft community", "society circle", "citizens group", "সমাজ", "নাগরিক", "জনসাধারণ", "মানবসম্পদ", "একতা", "সম্প্রদায়", "সংগঠন", "সদস্য দল")),
    SOFT_DIPLOMACY_GLOBE_ARCS("Soft Global Diplomacy & Trade Arcs", "বিশ্ব মানচিত্র, কূটনীতি ও যোগাযোগ", StickerCategory.WORLD_GEO_DIPLOMACY, StickerMotion.FLOAT, listOf("soft diplomacy", "global trade arcs", "world relation", "বিশ্ব মানচিত্র", "কূটনীতি", "আন্তর্জাতিক সম্পর্ক", "বাণিজ্য পথ", "বৈশ্বিক", "দূতাবাস", "চুক্তি")),
    SOFT_TIMELINE_CHAPTER_FLOW("Soft 3-Step Timeline Progression", "ঘটনাপ্রবাহ, ইতিহাস ও ধাপ রেখা", StickerCategory.SOFT_EXPLAINER_2D, StickerMotion.GLIDE_RISE, listOf("soft timeline", "chapter progression", "history steps", "ঘটনাপ্রবাহ", "ইতিহাস", "ধারাবাহিকতা", "পর্যায়ক্রম", "অধ্যায়", "পটভূমি", "বিবর্তন")),
    SOFT_ECONOMY_BASKET_TREND("Soft Economy, Budget & Household Dial", "অর্থনীতি, বাজার ও জীবনযাত্রা ব্যয়", StickerCategory.ECON_SOCIETY_FOOD, StickerMotion.PULSE, listOf("soft economy", "household budget", "market price dial", "জীবনযাত্রার ব্যয়", "সংসার খরচ", "বাজার দর", "বাজেট", "আয় ব্যয়", "মূল্যস্ফীতি", "সাশ্রয়")),
    SOFT_COURTHOUSE_VERDICT_PILLAR("Soft Justice, Constitution & Probe", "আদালত, সংবিধান ও আইনি প্রক্রিয়া", StickerCategory.CIVIC_LAW_SECURITY, StickerMotion.PULSE, listOf("soft court", "constitution pillar", "legal inquiry", "আদালত", "সংবিধান", "আইনি প্রক্রিয়া", "হাইকোর্ট", "সুপ্রিম কোর্ট", "বিচার বিভাগ", "রায়", "অভিযোগপত্র")),
    SOFT_TECH_SHIELD_VAULT("Soft Cyber Safety & Digital Shield", "ডিজিটাল সুরক্ষা, ডেটা ও প্রযুক্তি", StickerCategory.SOFT_EXPLAINER_2D, StickerMotion.PULSE, listOf("soft cyber safety", "digital trust", "privacy vault", "ডিজিটাল নিরাপত্তা", "সাইবার সুরক্ষা", "ডেটা নিরাপত্তা", "অ্যাপ সুরক্ষা", "অনলাইন প্রতারণা", "সচেতনতা")),
    SOFT_NATURE_CLIMATE_LEAF("Soft Nature, Climate & Agro Harmony", "পরিবেশ, জলবায়ু ও কৃষি ভারসাম্য", StickerCategory.ECON_SOCIETY_FOOD, StickerMotion.FLOAT, listOf("soft climate", "agro leaf", "eco balance", "পরিবেশ", "জলবায়ু", "সবুজায়ন", "নবায়নযোগ্য শক্তি", "কৃষি খাত", "বন্যপ্রাণী", "নদী রক্ষা")),

    BD_DISTRICT_MAP_PIN("Bangladesh 64-District Map Pin", "বাংলাদেশ ৬৪ জেলা ও বিভাগ ম্যাপ", StickerCategory.BD_MAP_ADMIN_NEWS, StickerMotion.PULSE, listOf("bangladesh map", "64 districts", "division map", "বাংলাদেশ ম্যাপ", "৬৪ জেলা", "বিভাগ", "ঢাকা", "চট্টগ্রাম", "রাজশাহী", "খুলনা", "বরিশাল", "সিলেট", "রংপুর", "ময়মনসিংহ")),
    BD_ADMIN_NEWS_EMOJI("BD Admin, Police & News Badge", "প্রশাসন, গ্রেপ্তার ও নিউজ আইকন", StickerCategory.BD_MAP_ADMIN_NEWS, StickerMotion.POP_SPRING, listOf("bd police", "rab", "pbi", "arrest", "court", "secretariat", "dc office", "প্রশাসন", "পুলিশ", "র‍্যাব", "গ্রেপ্তার", "হাতকড়া", "আদালত", "সচিবালয়", "জেলা প্রশাসক", "থানা", "দুদক", "নির্বাচন কমিশন")),

    // 26 Full A-to-Z Documentary Subjects + 4 Documentary Production Materials (30 Bespoke Editorial Visuals)
    DOC_AZ_ARCHAEOLOGY("A • Archaeology & Ancient Civilizations", "A • প্রত্নতত্ত্ব ও প্রাচীন সভ্যতা", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("archaeology", "ancient civilization", "pyramid", "excavation", "fossil", "pharaoh", "mesopotamia", "প্রত্নতত্ত্ব", "প্রাচীন সভ্যতা", "পিরামিড", "খননকাজ", "ধ্বংসাবশেষ", "মমি")),
    DOC_AZ_BIOGRAPHY("B • Biography & Historical Figures", "B • জীবনী ও ঐতিহাসিক ব্যক্তিত্ব", StickerCategory.DOC_A_TO_Z, StickerMotion.POP_SPRING, listOf("biography", "life story", "historical figure", "portrait", "legacy", "autobiography", "জীবনী", "জীবনকাহিনি", "ঐতিহাসিক ব্যক্তিত্ব", "মনিষী", "কিংবদন্তি")),
    DOC_AZ_CLIMATE_WILDLIFE("C • Climate, Environment & Wildlife", "C • জলবায়ু, পরিবেশ ও বন্যপ্রাণী", StickerCategory.DOC_A_TO_Z, StickerMotion.PULSE, listOf("climate change", "global warming", "glacier melt", "rainforest", "wildlife", "carbon", "জলবায়ু পরিবর্তন", "বৈশ্বিক উষ্ণতা", "হিমবাহ গলন", "বন্যপ্রাণী", "আমাজন")),
    DOC_AZ_DEEP_OCEAN("D • Deep Ocean & Marine Sonar", "D • গভীর সমুদ্র ও মেরিন অভিযান", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("deep ocean", "mariana trench", "submarine", "sonar", "coral reef", "abyss", "গভীর সমুদ্র", "মারিয়ানা ট্রেঞ্চ", "সাবমেরিন", "সমুদ্রতল", "প্রবাল প্রাচীর")),
    DOC_AZ_ECONOMY_TRADE("E • Global Economy & Financial Crises", "E • বিশ্ব অর্থনীতি ও বাণিজ্য প্রবাহ", StickerCategory.DOC_A_TO_Z, StickerMotion.GLIDE_RISE, listOf("global economy", "recession", "great depression", "wall street", "gold reserve", "supply chain", "বিশ্ব অর্থনীতি", "অর্থনৈতিক মন্দা", "স্বর্ণ রিজার্ভ", "আন্তর্জাতিক বাণিজ্য")),
    DOC_AZ_FOOD_AGRI("F • Food Systems, Agriculture & Famine", "F • খাদ্য, কৃষি ও দুর্ভিক্ষ ইতিহাস", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("agriculture history", "food security", "famine", "green revolution", "grain yield", "কৃষি ইতিহাস", "খাদ্য নিরাপত্তা", "দুর্ভিক্ষ", "সবুজ বিপ্লব", "শস্য উৎপাদন")),
    DOC_AZ_GEOPOLITICS_MAP("G • Geopolitics, Choke Points & Treaties", "G • ভূরাজনীতি, কূটনীতি ও সীমান্ত", StickerCategory.DOC_A_TO_Z, StickerMotion.PULSE, listOf("geopolitics", "cold war", "suez canal", "treaty", "superpower", "strait", "ভূরাজনীতি", "স্নায়ুযুদ্ধ", "পরাশক্তি", "কূটনৈতিক চুক্তি", "সুয়েজ খাল")),
    DOC_AZ_HISTORY_TIMELINE("H • History, Empires & World Wars", "H • ইতিহাস, সাম্রাজ্য ও বিশ্বযুদ্ধ", StickerCategory.DOC_A_TO_Z, StickerMotion.GLIDE_RISE, listOf("world history", "roman empire", "ottoman empire", "mughal empire", "world war", "colonial", "বিশ্ব ইতিহাস", "সাম্রাজ্য", "মোগল সাম্রাজ্য", "উসমানীয় সাম্রাজ্য", "বিশ্বযুদ্ধ")),
    DOC_AZ_INVENTION_BLUEPRINT("I • Inventions, Engineering & Megastructures", "I • আবিষ্কার, প্রকৌশল ও মেগাস্ট্রাকচার", StickerCategory.DOC_A_TO_Z, StickerMotion.POP_SPRING, listOf("invention", "blueprint", "patent", "megastructure", "industrial revolution", "engineering", "আবিষ্কার", "ব্লুপ্রিন্ট", "শিল্পবিপ্লব", "প্রকৌশল", "মেগাস্ট্রাকচার")),
    DOC_AZ_JUSTICE_LAW("J • Justice, International Law & Human Rights", "J • বিচার, সংবিধান ও মানবাধিকার", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("human rights", "international court", "constitution", "geneva convention", "war crime", "মানবাধিকার", "আন্তর্জাতিক আদালত", "সংবিধান", "ন্যায়বিচার", "আইনের শাসন")),
    DOC_AZ_KNOWLEDGE_PHILOSOPHY("K • Knowledge, Philosophy & Manuscripts", "K • জ্ঞান, দর্শন ও প্রাচীন পাণ্ডুলিপি", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("philosophy", "library of alexandria", "manuscript", "stoicism", "socrates", "literature", "দর্শনশাস্ত্র", "প্রাচীন পাণ্ডুলিপি", "সাহিত্য ইতিহাস", "আলেকজান্দ্রিয়া লাইব্রেরি")),
    DOC_AZ_LANGUAGE_HERITAGE("L • Languages, Scripts & World Heritage", "L • ভাষা, লিপি ও বিশ্ব ঐতিহ্য", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("ancient language", "cuneiform", "hieroglyphs", "unesco heritage", "script evolution", "ভাষা বিবর্তন", "হায়ারোগ্লিফ", "বিশ্ব ঐতিহ্য", "সংস্কৃতি", "প্রাচীন লিপি")),
    DOC_AZ_MEDICINE_ANATOMY("M • Medicine, Pandemics & DNA Genetics", "M • চিকিৎসা, মহামারি ও ডিএনএ বিজ্ঞান", StickerCategory.DOC_A_TO_Z, StickerMotion.PULSE, listOf("dna helix", "pandemic history", "black death", "vaccine", "human anatomy", "genetics", "মহামারি ইতিহাস", "ডিএনএ", "জেনেটিক্স", "ভ্যাকসিন আবিষ্কার", "মানবদেহ")),
    DOC_AZ_NATURE_VOLCANO("N • Nature, Tectonics & Volcanoes", "N • প্রকৃতি, আগ্নেয়গিরি ও ভূতত্ত্ব", StickerCategory.DOC_A_TO_Z, StickerMotion.SHAKE, listOf("volcano eruption", "tectonic plates", "earthquake seismograph", "pompeii", "tsunami", "geology", "আগ্নেয়গিরি", "অগ্ন্যুৎপাত", "ভূমিকম্প", "টেকটোনিক প্লেট", "ভূতত্ত্ব")),
    DOC_AZ_OUTER_SPACE("O • Outer Space, Cosmos & Black Holes", "O • মহাকাশ, জ্যোতির্বিজ্ঞান ও ব্ল্যাকহোল", StickerCategory.DOC_A_TO_Z, StickerMotion.SPIN_ORBIT, listOf("outer space", "black hole", "james webb", "mars rover", "big bang", "galaxy", "solar system", "মহাকাশ", "ব্ল্যাক হোল", "সৌরজগৎ", "মঙ্গল গ্রহ", "গ্যালাক্সি", "নাসা")),
    DOC_AZ_PSYCHOLOGY_BRAIN("P • Psychology, Neuroscience & Human Mind", "P • মনোবিজ্ঞান, মস্তিষ্ক ও স্নায়ুবিজ্ঞান", StickerCategory.DOC_A_TO_Z, StickerMotion.PULSE, listOf("psychology", "neuroscience", "human brain", "cognitive bias", "lucid dream", "memory", "মনোবিজ্ঞান", "মানব মস্তিষ্ক", "স্নায়ুবিজ্ঞান", "মানসিকতা", "অবচেতন মন")),
    DOC_AZ_QUANTUM_PHYSICS("Q • Quantum Physics, Atom & Relativity", "Q • কোয়ান্টাম পদার্থবিজ্ঞান ও পরমাণু", StickerCategory.DOC_A_TO_Z, StickerMotion.SPIN_ORBIT, listOf("quantum physics", "atom", "relativity", "cern collider", "nuclear fission", "schrodinger", "কোয়ান্টাম", "পরমাণু", "আপেক্ষিকতা", "পারমাণবিক শক্তি", "পদার্থবিজ্ঞান")),
    DOC_AZ_RELIGION_TRADITION("R • World Religions, Faith & Sacred History", "R • ধর্মের ইতিহাস ও আধ্যাত্মিক ঐতিহ্য", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("islamic golden age", "sacred history", "silk road faith", "pilgrimage", "world religions", "ধর্মের ইতিহাস", "ইসলামি স্বর্ণযুগ", "আধ্যাত্মিকতা", "ঐতিহাসিক মসজিদ")),
    DOC_AZ_SPYCRAFT_DOSSIER("S • Spycraft, Intelligence & True Crime", "S • গোয়েন্দা কাহিনি, সিক্রেট ফাইল ও ক্রাইম", StickerCategory.DOC_A_TO_Z, StickerMotion.PULSE, listOf("spycraft", "declassified", "cia", "kgb", "mossad", "espionage", "true crime", "cold case", "গোয়েন্দা কাহিনি", "গুপ্তচর", "সিক্রেট ফাইল", "ট্রু ক্রাইম", "রহস্য উন্মোচন")),
    DOC_AZ_TECH_AI_CYBER("T • Technology, AI, Microchips & Cyber History", "T • প্রযুক্তি, এআই, মাইক্রোচিপ ও সাইবার", StickerCategory.DOC_A_TO_Z, StickerMotion.SPIN_ORBIT, listOf("artificial intelligence", "microchip", "semiconductor", "internet history", "cyber warfare", "robotics", "কৃত্রিম বুদ্ধিমত্তা", "মাইক্রোচিপ", "ইন্টারনেট ইতিহাস", "রোবটিক্স", "সাইবার যুদ্ধ")),
    DOC_AZ_URBAN_MEGACITY("U • Urbanization, Megacities & Architecture", "U • নগরায়ণ, মেগাসিটি ও স্থাপত্যকলা", StickerCategory.DOC_A_TO_Z, StickerMotion.GLIDE_RISE, listOf("megacity", "urbanization", "skyscraper", "architecture", "smart city", "subway history", "মেগাসিটি", "নগরায়ণ", "স্থাপত্যকলা", "গগনচুম্বী ভবন", "স্মার্ট সিটি")),
    DOC_AZ_VOYAGE_EXPLORATION("V • Great Voyages, Explorers & Aviation", "V • মহা-অভিযান, নাবিক ও এভিয়েশন ইতিহাস", StickerCategory.DOC_A_TO_Z, StickerMotion.FLY_ACROSS, listOf("great voyages", "expedition", "ibn battuta", "magellan", "aviation history", "everest", "মহা অভিযান", "ইবনে বতুতা", "নৌ অভিযান", "এভারেস্ট জয়", "বিমান আবিষ্কার")),
    DOC_AZ_WATER_ENERGY("W • Water Crisis, Rivers & Energy Future", "W • পানি সংকট, নদী ও জ্বালানি ভবিষ্যৎ", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("water crisis", "hydroelectric dam", "nile river", "nuclear fusion", "renewable energy", "oil geopolitics", "পানি সংকট", "জলবিদ্যুৎ বাঁধ", "নীল নদ", "নবায়নযোগ্য জ্বালানি", "তেল রাজনীতি")),
    DOC_AZ_XFILES_MYSTERY("X • Unsolved Mysteries, Lost Cities & Anomalies", "X • অমীমাংসিত রহস্য, আটলান্টিস ও বারমুডা", StickerCategory.DOC_A_TO_Z, StickerMotion.PULSE, listOf("unsolved mystery", "bermuda triangle", "atlantis", "area 51", "voynich manuscript", "lost city", "অমীমাংসিত রহস্য", "বারমুডা ট্রায়াঙ্গেল", "আটলান্টিস", "এরিয়া ৫১", "হারানো শহর")),
    DOC_AZ_YOUTH_DEMOGRAPHICS("Y • Youth, Demographics, Education & Society", "Y • জনমিতি, শিক্ষা ও সমাজ বিবর্তন", StickerCategory.DOC_A_TO_Z, StickerMotion.POP_SPRING, listOf("demographics", "population pyramid", "aging population", "generation z", "education evolution", "জনসংখ্যা পিরামিড", "জনমিতি", "তরুণ প্রজন্ম", "শিক্ষা বিপ্লব", "সমাজ বিবর্তন")),
    DOC_AZ_ZOOLOGY_EVOLUTION("Z • Zoology, Evolution & Prehistoric Earth", "Z • প্রাণিবিজ্ঞান, বিবর্তন ও ডাইনোসর যুগ", StickerCategory.DOC_A_TO_Z, StickerMotion.BOUNCE, listOf("zoology", "evolution", "dinosaur", "ice age", "extinction", "prehistoric", "biodiversity", "প্রাণিবিজ্ঞান", "ডাইনোসর", "বিবর্তনবাদ", "বরফ যুগ", "প্রাগৈতিহাসিক")),

    // 4 Documentary Production Editorial Materials (Chapter Slates, Redacted Files, Archival Newspaper Clips, Era Timeline Stamps)
    DOC_MAT_CHAPTER_SLATE("Doc Material • Chapter Title Slate", "ডক ম্যাটেরিয়াল • চ্যাপ্টার টাইটেল স্লেট", StickerCategory.DOC_A_TO_Z, StickerMotion.POP_SPRING, listOf("chapter slate", "documentary title", "act one", "episode card", "চ্যাপ্টার কার্ড", "অধ্যায় শিরোনাম", "পর্ব শুরু")),
    DOC_MAT_REDACTED_FILE("Doc Material • Declassified Redacted Strip", "ডক ম্যাটেরিয়াল • গোপন ডিক্লাসিফায়েড ফাইল", StickerCategory.DOC_A_TO_Z, StickerMotion.ZOOM_SLAM, listOf("redacted document", "top secret stamp", "classified dossier", "evidence strip", "গোপন নথি", "ডিক্লাসিফায়েড", "সিলমোহর ফাইল")),
    DOC_MAT_NEWSPAPER_CLIP("Doc Material • Archival Newspaper Cutout", "ডক ম্যাটেরিয়াল • আর্কাইভ পত্রিকা কাটিং", StickerCategory.DOC_A_TO_Z, StickerMotion.GLIDE_RISE, listOf("newspaper cutout", "archival headline", "highlighter pen", "vintage press", "পত্রিকা কাটিং", "পুরনো সংবাদপত্র", "হাইলাইটার কাটিং")),
    DOC_MAT_TIMELINE_STAMP("Doc Material • Era Year & Location Stamp", "ডক ম্যাটেরিয়াল • সাল, যুগ ও লোকেশন স্ট্যাম্প", StickerCategory.DOC_A_TO_Z, StickerMotion.FLOAT, listOf("year stamp", "date ticker", "location coordinates", "historical era", "সাল স্ট্যাম্প", "সময়কাল", "অবস্থান স্থানাঙ্ক")),

    VECTOR_MORPH_SHAPE("2D Vector Morph", "ভেক্টর মর্ফ শেপ", StickerCategory.ADVANCED_2D, StickerMotion.PULSE, listOf("morph", "shape morph", "vector morph", "pen shape", "মর্ফ", "শেপ অ্যানিমেশন")),
    PEN_MOTION_PATH("Pen Curve Path", "পেন কার্ভ পাথ", StickerCategory.DOODLE_VFX, StickerMotion.FLOAT, listOf("pen tool", "bezier", "curve path", "পেন টুল", "কার্ভ পাথ")),
    DYNAMIC_KEYWORD_CARD("Keyword Badge", "র‍্যান্ডম কিওয়ার্ড কার্ড", StickerCategory.ALERT_SOCIAL, StickerMotion.PULSE, emptyList())
}

data class AnimatedStickerItem(
    val id: String = UUID.randomUUID().toString(),
    val kind: AnimatedStickerKind = AnimatedStickerKind.BREAKING_SIREN,
    val catalogId: String = "",
    val customGifUri: String? = null,
    val customImageUri: String? = null,
    val customImageIsPortrait: Boolean = false,
    val label: String = kind.title,
    val calloutBadge: String = "",
    val cardSubtext: String = "",
    val motionCardStyle: MotionCardStyle = MotionCardStyle.NONE,
    val showLabelOnVideo: Boolean = true,
    val isNegated: Boolean = false,
    val entityCount: Int = 0,
    val sfxKind: AutoSfxKind = AutoSfxKind.AUTO,
    val startMs: Long = 0L,
    val endMs: Long = 4000L,
    val xNorm: Float = 0.5f,
    val yNorm: Float = 0.42f,
    val scale: Float = 1.0f,
    val motion: StickerMotion = kind.defaultMotion,
    val motionPathPreset: VectorPathPreset = VectorPathPreset.NONE,
    val penPathPoints: List<PathAnchorPoint> = emptyList(),
    val orientAlongPath: Boolean = true,
    val morphFromShape: VectorMorphShape = VectorMorphShape.CIRCLE,
    val morphToShape: VectorMorphShape = VectorMorphShape.STAR,
    val morphSpeed: Float = 1.0f,
    val gradient: GradientConfig = GradientConfig(),
    val blurRadius: Float = 0f,
    val blurMode: LayerBlurMode = LayerBlurMode.STATIC,
    val blendMode: LayerBlendMode = LayerBlendMode.NORMAL
)

data class MediaClip(
    val id: String = UUID.randomUUID().toString(),
    val uri: String,
    val type: ClipType,
    val title: String = "Clip",
    val durationMs: Long = 4000L,
    val sourceDurationMs: Long = 4000L,
    val trimStartMs: Long = 0L,
    val trimEndMs: Long = 4000L,
    val cropLeft: Float = 0f,
    val cropTop: Float = 0f,
    val cropRight: Float = 1f,
    val cropBottom: Float = 1f,
    val fitMode: FitMode = FitMode.AUTO_FIT,
    val motionPreset: PhotoMotionPreset = PhotoMotionPreset.ZOOM_IN,
    val transitionOut: NewsTransition = NewsTransition.FLASH_WHITE,
    val filter: NewsFilter = NewsFilter.BROADCAST_CRISP,
    val brightness: Float = 0f,
    val contrast: Float = 1f,
    val volume: Float = 0.4f,
    val speed: Float = 1.0f,
    val sceneThemeId: String = "",
    val backdropBlur: Float = 0f,
    val pinnedKind: AnimatedStickerKind? = null,
    val pinnedCatalogId: String = "",
    val pinnedLabel: String = "",
    val pinnedMotion: StickerMotion = StickerMotion.FLOAT,
    val reenactmentSpec: String = "",
    val factDocSpec: String = "",
    val sceneSlots: SceneSlotConfig? = null
)

data class TextOverlayItem(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val startMs: Long = 0L,
    val endMs: Long = 5000L,
    val xNorm: Float = 0.5f,
    val yNorm: Float = 0.28f,
    val scale: Float = 1.0f,
    val style: OverlayStyle = OverlayStyle.RED_PILL,
    val textColorArgb: Long = 0xFFFFFFFFL,
    val gradient: GradientConfig = GradientConfig(),
    val blendMode: LayerBlendMode = LayerBlendMode.NORMAL
)

data class OverlayVideoItem(
    val id: String = UUID.randomUUID().toString(),
    val uri: String,
    val title: String = "Overlay Video",
    val startMs: Long = 0L,
    val endMs: Long = 10_000L,
    val sourceDurationMs: Long = 5_000L,
    val xNorm: Float = 0.50f,
    val yNorm: Float = 0.36f,
    val scale: Float = 0.58f,
    val opacity: Float = 0.96f,
    val cornerRadiusNorm: Float = 0.06f,
    val blendMode: LayerBlendMode = LayerBlendMode.NORMAL,
    val showFrameBorder: Boolean = true,
    val loopPlayback: Boolean = true
)

data class LogoConfig(
    val enabled: Boolean = true,
    val customUri: String? = null,
    val channelTag: String = "",
    val position: LogoPosition = LogoPosition.TOP_RIGHT,
    val sizePercent: Float = 0.13f,
    val opacity: Float = 0.92f,
    val animatedPulse: Boolean = true
)

data class AudioConfig(
    val voiceoverUri: String? = null,
    val voiceoverName: String = "",
    val voiceoverVolume: Float = 1.0f,
    val voiceoverDurationMs: Long = 0L,
    val voiceBoost: Boolean = true,
    val bgmUri: String? = null,
    val bgmName: String = "",
    val bgmPresetId: String? = null,
    val bgmVolume: Float = 0.28f,
    val autoDucking: Boolean = true,
    val sfxOnTransitions: Boolean = true
)

data class NewsTemplate(
    val id: String,
    val name: String,
    val category: String,
    val description: String,
    val aspectRatio: AspectRatioOption,
    val primaryColorHex: Long,
    val accentColorHex: Long,
    val lowerThirdStyle: LowerThirdStyle,
    val defaultBadgeLabel: String,
    val defaultMotionCycle: List<PhotoMotionPreset>,
    val defaultTransitionCycle: List<NewsTransition>,
    val defaultClipDurationMs: Long,
    val defaultFilter: NewsFilter,
    val sampleHeadline: String,
    val sampleTicker: String,
    val defaultBgmPresetId: String
)

enum class AutoEditMode(
    val title: String,
    val bnTitle: String,
    val subtitle: String,
    val motionCycle: List<PhotoMotionPreset>,
    val transitionCycle: List<NewsTransition>,
    val defaultFilter: NewsFilter,
    val defaultClipDurationMs: Long,
    val lowerThirdStyle: LowerThirdStyle
) {
    NEWS_STANDARD(
        title = "News Classic",
        bnTitle = "নিউজ স্ট্যান্ডার্ড",
        subtitle = "জুম-ইন/আউট ও ক্লিন ক্রসফেড",
        motionCycle = listOf(
            PhotoMotionPreset.ZOOM_IN,
            PhotoMotionPreset.ZOOM_OUT,
            PhotoMotionPreset.PAN_RIGHT,
            PhotoMotionPreset.ZOOM_IN,
            PhotoMotionPreset.ZOOM_OUT,
            PhotoMotionPreset.PAN_LEFT
        ),
        transitionCycle = listOf(
            NewsTransition.CROSSFADE,
            NewsTransition.SLIDE_LEFT,
            NewsTransition.NEWS_SWEEP_WIPE,
            NewsTransition.CROSSFADE
        ),
        defaultFilter = NewsFilter.BROADCAST_CRISP,
        defaultClipDurationMs = 3600L,
        lowerThirdStyle = LowerThirdStyle.BREAKING_BAR
    ),
    BREAKING_FAST(
        title = "Breaking Fast",
        bnTitle = "ব্রেকিং ফাস্ট",
        subtitle = "দ্রুত ফ্ল্যাশ, পাঞ্চ ও ওয়াইপ কাট",
        motionCycle = listOf(
            PhotoMotionPreset.FLASH_PULSE,
            PhotoMotionPreset.ZOOM_IN,
            PhotoMotionPreset.POP_PUNCH,
            PhotoMotionPreset.ZOOM_OUT,
            PhotoMotionPreset.HEARTBEAT
        ),
        transitionCycle = listOf(
            NewsTransition.FLASH_WHITE,
            NewsTransition.ZOOM_CUT,
            NewsTransition.NEWS_SWEEP_WIPE,
            NewsTransition.WIPE_BAR
        ),
        defaultFilter = NewsFilter.VIRAL_PUNCH,
        defaultClipDurationMs = 2400L,
        lowerThirdStyle = LowerThirdStyle.DUAL_DECK
    ),
    DOC_CINEMA(
        title = "Cinema Doc",
        bnTitle = "সিনেমা ডকুমেন্টারি",
        subtitle = "সিনেমা সুইপ, ডিপ ব্ল্যাক ও আইরিশ",
        motionCycle = listOf(
            PhotoMotionPreset.DIAG_SWEEP,
            PhotoMotionPreset.ZOOM_OUT,
            PhotoMotionPreset.TILT_DRIFT,
            PhotoMotionPreset.ZOOM_IN,
            PhotoMotionPreset.PAN_LEFT
        ),
        transitionCycle = listOf(
            NewsTransition.DIP_BLACK,
            NewsTransition.CROSSFADE,
            NewsTransition.IRIS_CIRCLE,
            NewsTransition.SHUTTER_BLIND
        ),
        defaultFilter = NewsFilter.CINEMA_DRAMA,
        defaultClipDurationMs = 4500L,
        lowerThirdStyle = LowerThirdStyle.DOCUMENTARY_SLATE
    ),
    VIRAL_REELS(
        title = "Viral Punch",
        bnTitle = "ভাইরাল রিলস",
        subtitle = "বাউন্স জুম, গ্লিচ ও হাই এনার্জি",
        motionCycle = listOf(
            PhotoMotionPreset.POP_PUNCH,
            PhotoMotionPreset.ZOOM_IN,
            PhotoMotionPreset.HEARTBEAT,
            PhotoMotionPreset.ZOOM_OUT,
            PhotoMotionPreset.FLASH_PULSE
        ),
        transitionCycle = listOf(
            NewsTransition.BOUNCE_ZOOM_POP,
            NewsTransition.GLITCH_SCAN,
            NewsTransition.ZOOM_CUT,
            NewsTransition.SLIDE_RIGHT
        ),
        defaultFilter = NewsFilter.VIRAL_PUNCH,
        defaultClipDurationMs = 2200L,
        lowerThirdStyle = LowerThirdStyle.BOLD_BANNER
    ),
    STORY_CALM(
        title = "Story Calm",
        bnTitle = "গল্প ও ইসলামিক শান্ত",
        subtitle = "নরম জুম ও সোনালি গ্লো ট্রানজিশন",
        motionCycle = listOf(
            PhotoMotionPreset.ZOOM_IN,
            PhotoMotionPreset.ZOOM_OUT,
            PhotoMotionPreset.TILT_DRIFT,
            PhotoMotionPreset.PAN_RIGHT
        ),
        transitionCycle = listOf(
            NewsTransition.FLASH_GOLD_GLOW,
            NewsTransition.CROSSFADE,
            NewsTransition.IRIS_CIRCLE
        ),
        defaultFilter = NewsFilter.ISLAMIC_WARM_GOLD,
        defaultClipDurationMs = 4200L,
        lowerThirdStyle = LowerThirdStyle.MINIMAL_GLASS
    )
}

data class NewsProject(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "Untitled News Story",
    val templateId: String = "breaking_24",
    val aspectRatio: AspectRatioOption = AspectRatioOption.RATIO_16_9,
    val primaryColorHex: Long = 0xFFE11D48L,
    val accentColorHex: Long = 0xFFF59E0BL,
    val lowerThirdStyle: LowerThirdStyle = LowerThirdStyle.BREAKING_BAR,
    val showLiveBadge: Boolean = true,
    val liveBadgeLabel: String = "BREAKING",
    val headlineText: String = "BREAKING NEWS: MAJOR DEVELOPMENT REPORTED LIVE",
    val subHeadlineText: String = "Exclusive visual report • Field Desk",
    val tickerText: String = "STAY TUNED FOR FULL COVERAGE • REPORT COMPILED BY NEWS DESK • SUBSCRIBE FOR LIVE UPDATES • ",
    val sourceCredit: String = "",
    val scriptText: String = "",
    val showLowerThird: Boolean = true,
    val showTicker: Boolean = true,
    val showProgressBar: Boolean = false,
    val contentStyle: AutoContentStyle = AutoContentStyle.AUTO_DETECT,
    val visualMode: AutoVisualMode = AutoVisualMode.STICKER_TEXT,
    val autoEditMode: AutoEditMode = AutoEditMode.NEWS_STANDARD,
    val textMotionOnFootageEnabled: Boolean = false,
    val clips: List<MediaClip> = emptyList(),
    val textOverlays: List<TextOverlayItem> = emptyList(),
    val animatedStickers: List<AnimatedStickerItem> = emptyList(),
    val overlayVideos: List<OverlayVideoItem> = emptyList(),
    val subtitles: SubtitleStyleConfig = SubtitleStyleConfig(),
    val audio: AudioConfig = AudioConfig(),
    val logo: LogoConfig = LogoConfig(),
    val globalBackdropBlur: Float = 0f,
    val backdropBlurMode: LayerBlurMode = LayerBlurMode.STATIC,
    val updatedAtMs: Long = System.currentTimeMillis()
) {
    val totalDurationMs: Long
        get() = clips.sumOf { (it.durationMs / it.speed).toLong().coerceAtLeast(200L) }
}
