package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Explosion, Factory Fire, Gas Cylinder Shop Fire, Electrocution & Snakebite Pack (Part 69):
 * Directly covers: "বিস্ফোরণ", "ফ্যাক্টরিতে আগুন আহত ১", "গ্যাস বিস্ফোরণে দোকানে আগুন",
 * "বিদ্যুৎ সংস্পর্শে মৃত্যু", "সাপের কামড়ে", plus industrial/home disasters & medical rescue.
 */
internal object StickerCatalogPart69 {
    private val disasterFireHazardSeeds: List<SeedSpec> = listOf(
        // Factory, Market, Shop Fire & Gas Explosions
        SeedSpec("fire_factory_blaze", "Factory Fire & Injured", "ফ্যাক্টরিতে আগুন ও আহত", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "FACT", "BG_BREAKING_RED_DARK", listOf("ফ্যাক্টরিতে আগুন", "কারখানায় আগুন", "গার্মেন্টসে আগুন", "ফ্যাক্টরি অগ্নিকাণ্ড", "মিল কারখানায় আগুন", "আহত শ্রমিক", "factory fire", "garment fire"), StickerCategory.WAR_FIGHT),
        SeedSpec("fire_gas_shop_blast", "Gas Explosion Shop Fire", "গ্যাস বিস্ফোরণে দোকানে আগুন", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "GAS", "BG_BREAKING_RED_DARK", listOf("গ্যাস বিস্ফোরণে দোকানে আগুন", "দোকানে আগুন", "মার্কেটে আগুন", "গ্যাস বিস্ফোরণ", "সিলিন্ডার বিস্ফোরণ", "গ্যাস সিলিন্ডার", "গ্যাস লিকেজ", "রেস্টুরেন্টে আগুন", "হোটেলে আগুন", "shop fire", "gas explosion"), StickerCategory.WAR_FIGHT),
        SeedSpec("blast_major_explosion", "Major Blast & Shockwave", "ভয়াবহ বিস্ফোরণ ও ধোঁয়া", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "BLST", "BG_BREAKING_RED_DARK", listOf("বিস্ফোরণ", "ভয়াবহ বিস্ফোরণ", "বিকট বিস্ফোরণ", "বোমা বিস্ফোরণ", "ককটেল বিস্ফোরণ", "বয়লার বিস্ফোরণ", "এসি বিস্ফোরণ", "ট্রান্সফরমার বিস্ফোরণ", "explosion", "blast"), StickerCategory.WAR_FIGHT),
        SeedSpec("fire_chemical_depot", "Chemical Warehouse Fire", "কেমিক্যাল গোডাউনে আগুন", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "CHEM", "BG_BREAKING_RED_DARK", listOf("কেমিক্যাল গোডাউন", "গুদামে আগুন", "রাসায়নিক বিস্ফোরণ", "ডিপোতে আগুন", "কনটেইনার ডিপো", "chemical fire"), StickerCategory.WAR_FIGHT),
        SeedSpec("fire_slum_house", "Residential & Building Fire", "বসতবাড়ি ও বহুতল ভবনে আগুন", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "BLDG", "BG_BREAKING_RED_DARK", listOf("ভবনে আগুন", "বহুতল ভবনে আগুন", "বস্তিতে আগুন", "বাড়িতে আগুন", "অগ্নিকাণ্ড", "আগুন নিয়ন্ত্রণে", "আগুনে পুড়ে", "building fire"), StickerCategory.WAR_FIGHT),
        SeedSpec("fire_short_circuit", "Short Circuit Fire Alert", "শর্ট সার্কিট থেকে আগুন", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "SHRT", "BG_ENERGY_INDUSTRY", listOf("শর্ট সার্কিট", "বৈদ্যুতিক শর্ট সার্কিট", "মিটারে আগুন", "সাবস্টেশনে আগুন", "short circuit fire"), StickerCategory.WAR_FIGHT),
        SeedSpec("fire_burn_unit_rescue", "Burn Unit & Rescue Aid", "দগ্ধ রোগী ও বার্ন ইউনিট", AnimatedStickerKind.INJURED_MEDICAL, "BURN", "BG_MEDICAL_CLEAN", listOf("দগ্ধ", "আগুনে দগ্ধ", "বার্ন ইনস্টিটিউট", "বার্ন ইউনিট", "ঝলসে গেছে", "গুরুতর আহত", "burn unit"), StickerCategory.HEALTH_RESCUE),
        // Electrocution & Snakebite Emergencies
        SeedSpec("haz_electrocution_death", "Electrocution & Shock Alert", "বিদ্যুৎ সংস্পর্শে মৃত্যু ও শক", AnimatedStickerKind.STORY_HAZARD_ELECTRIC_SNAKE, "VOLT", "BG_ENERGY_INDUSTRY", listOf("বিদ্যুৎ সংস্পর্শে মৃত্যু", "বিদ্যুৎ সংস্পর্শে", "বিদ্যুৎস্পৃষ্ট", "বিদ্যুৎস্পৃষ্টে মৃত্যু", "বিদ্যুৎপৃষ্ট", "কারেন্ট শক", "বৈদ্যুতিক তারে", "ছেঁড়া তার", "হাই ভোল্টেজ", "electrocution", "electric shock"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("haz_lightning_strike", "Thunderbolt & Lightning", "বজ্রপাতে মৃত্যু ও সতর্কতা", AnimatedStickerKind.STORM_RAIN, "LTNG", "BG_FLOOD_STORM", listOf("বজ্রপাত", "বজ্রপাতে মৃত্যু", "বজ্রপাতে নিহত", "বজ্রবৃষ্টি", "আকাশে বিদ্যুৎ চমকানো", "lightning strike"), StickerCategory.WATER_SKY),
        SeedSpec("haz_snakebite_venom", "Snakebite & Antivenom Alert", "সাপের কামড় ও অ্যান্টিভেনম", AnimatedStickerKind.STORY_HAZARD_ELECTRIC_SNAKE, "SNKE", "BG_MEDICAL_CLEAN", listOf("সাপের কামড়", "সাপের কামড়ে", "সাপে কাটা", "সাপের দংশন", "বিষধর সাপ", "রাসেলস ভাইপার", "গোখরা সাপ", "অ্যান্টিভেনম", "snakebite", "russells viper", "venomous snake"), StickerCategory.HEALTH_RESCUE),
        SeedSpec("haz_rabies_insect_bite", "Dog Bite & Dengue Vector", "কুকুরের কামড় ও ডেঙ্গু মশা", AnimatedStickerKind.MEDICINE_PILL, "BITE", "BG_MEDICAL_CLEAN", listOf("কুকুরের কামড়", "জলাতঙ্ক", "ভিমরুলের কামড়", "এডিস মশা", "ডেঙ্গু রোগী", "rabies", "dog bite"), StickerCategory.HEALTH_RESCUE),
        // Structural, Drowning, Weather & Natural Disasters
        SeedSpec("dis_building_collapse", "Building & Wall Collapse", "ভবন ধস ও দেয়াল চাপা", AnimatedStickerKind.EARTHQUAKE, "CLPS", "BG_BREAKING_RED_DARK", listOf("ভবন ধস", "রানা প্লাজা", "দেয়াল ধসে", "ছাদ ধসে", "নির্মাণাধীন ভবন", "ধ্বংসস্তূপ", "building collapse"), StickerCategory.WAR_FIGHT),
        SeedSpec("dis_landslide_hill", "Hill Landslide Emergency", "পাহাড় ধস ও উদ্ধার অভিযান", AnimatedStickerKind.EARTHQUAKE, "LAND", "BG_HILLS_MIST", listOf("পাহাড় ধস", "ভূমিধস", "মাটি চাপা", "পাহাড়ি ঢল", "landslide"), StickerCategory.WATER_SKY),
        SeedSpec("dis_drowning_river", "River & Pond Drowning", "পানিতে ডুবে মৃত্যু ও ডুবুরি", AnimatedStickerKind.STORY_LAUNCH_WATER_RESCUE, "DRWN", "BG_FLOOD_STORM", listOf("পানিতে ডুবে", "পুকুরে ডুবে", "নদীতে ডুবে", "ডুবুরি দল", "নিখোঁজ উদ্ধার", "drowning rescue"), StickerCategory.WATER_SKY),
        SeedSpec("dis_cyclone_tidal", "Cyclone & Tidal Surge", "ঘূর্ণিঝড়, মহাবিপদ সংকেত ও জলোচ্ছ্বাস", AnimatedStickerKind.STORM_RAIN, "CYCL", "BG_FLOOD_STORM", listOf("ঘূর্ণিঝড়", "জলোচ্ছ্বাস", "মহাবিপদ সংকেত", "টর্নেডো", "কালবৈশাখী", "নিম্নচাপ", "আবহাওয়া সতর্কতা", "cyclone warning"), StickerCategory.WATER_SKY),
        SeedSpec("dis_earthquake_tremor", "Earthquake & Richter Scale", "ভূমিকম্প ও রিখটার স্কেল", AnimatedStickerKind.EARTHQUAKE, "QUAK", "BG_BREAKING_RED_DARK", listOf("ভূমিকম্প", "রিখটার স্কেল", "ভূকম্পন", "আফটারশক", "সুনামি সতর্কতা", "earthquake"), StickerCategory.WAR_FIGHT),
        SeedSpec("dis_flood_erosion", "Flash Flood & River Erosion", "বন্যা, প্লাবন ও নদীভাঙন", AnimatedStickerKind.FLOOD_SUBMERGE, "FLOD", "BG_FLOOD_STORM", listOf("আকস্মিক বন্যা", "নদীভাঙন", "বাঁধ ভেঙে", "পানিবন্দি", "আশ্রয়কেন্দ্র", "ত্রাণ বিতরণ", "flash flood"), StickerCategory.WATER_SKY),
        SeedSpec("dis_lift_septic_hazard", "Elevator & Septic Tank Rescue", "লিফট দুর্ঘটনা ও বিষাক্ত গ্যাস", AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION, "LIFT", "BG_CITY_NIGHT", listOf("লিফট ছিঁড়ে", "লিফট দুর্ঘটনা", "সেপটিক ট্যাংক", "বিষাক্ত গ্যাসে", "ম্যানহোল", "elevator accident"), StickerCategory.WAR_FIGHT)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("haz69", disasterFireHazardSeeds, StickerCategory.WAR_FIGHT)
    }
}
