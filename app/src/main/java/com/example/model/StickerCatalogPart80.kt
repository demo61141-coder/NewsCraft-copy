package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Dedicated "গল্প" (STORYBOOK_2D) Mega Pack — Part 80:
 * Fairy Tales, Magic Kingdoms, Ocean & River Voyages, Mountain Adventures, Mystery & Night Tales.
 * 32 rich Bengali+English archetypes × 42 studio variants = 1,344 concrete entries
 * (134,400+ addressable zero-RAM storybook resources with STORYBOOK_VIRTUAL_MULTIPLIER).
 */
internal object StickerCatalogPart80 {
    private val seeds: List<SeedSpec> = listOf(
        SeedSpec("sb80_fairy_queen", "Fairy Queen & Magic Forest", "পরীর দেশ ও মায়াবী জাদুর বন", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "FAIR", "BG_STORYBOOK_MAGIC_AURORA", listOf("পরী", "পরীর দেশ", "রূপকথা", "মায়াবী জঙ্গল", "জাদুর বন", "fairy queen")),
        SeedSpec("sb80_aladdin_lamp", "Aladdin Magic Lamp & Genie", "আলাদিনের চেরাগ ও দৈত্য", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "LAMP", "BG_STORYBOOK_MAGIC_AURORA", listOf("আলাদিনের চেরাগ", "জাদুর প্রদীপ", "দৈত্য", "তিনটি ইচ্ছা", "aladdin lamp")),
        SeedSpec("sb80_flying_carpet", "Flying Carpet Over Clouds", "উড়ন্ত গালিচা ও আকাশ ভ্রমণ", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "CRPT", "BG_STORYBOOK_MAGIC_AURORA", listOf("উড়ন্ত গালিচা", "আকাশের শহর", "ম্যাজিক কার্পেট", "আরব্য রজনী", "flying carpet")),
        SeedSpec("sb80_crystal_castle", "Enchanted Crystal Castle", "স্বপ্নের প্রাসাদ ও জাদুর দুর্গ", AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE, "CSTL", "BG_STORYBOOK_MAGIC_AURORA", listOf("জাদুর প্রাসাদ", "স্বপ্নের রাজপ্রাসাদ", "দুর্গ", "রহস্যময় প্রাসাদ", "crystal castle")),
        SeedSpec("sb80_sleeping_princess", "Sleeping Princess & Golden Wand", "ঘুমন্ত রাজকন্যা ও সোনার কাঠি", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "PRNC", "BG_STORYBOOK_MAGIC_AURORA", listOf("ঘুমন্ত রাজকন্যা", "সোনার কাঠি", "রুপার কাঠি", "রাক্ষুসী", "sleeping princess")),
        SeedSpec("sb80_brave_prince", "Brave Prince & Winged Horse", "সাহসী রাজপুত্র ও পক্ষীরাজ ঘোড়া", AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE, "PRCE", "BG_STORYBOOK_FOREST_DAWN", listOf("রাজপুত্র", "পক্ষীরাজ ঘোড়া", "সাত সমুদ্র তেরো নদী", "সাহসী যুবক", "brave prince")),
        SeedSpec("sb80_thakurmar_jhuli", "Thakurmar Jhuli Classic Folk", "ঠাকুরমার ঝুলি ও বাংলার লোককথা", AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE, "JHUL", "BG_STORYBOOK_VILLAGE_WARM", listOf("ঠাকুরমার ঝুলি", "বাংলার লোককথা", "ডালিম কুমার", "কিরণমালা", "লালকমল নীলকমল", "thakurmar jhuli")),
        SeedSpec("sb80_secret_golden_key", "Golden Key & Hidden Door", "সোনার চাবি ও গোপন দরজা", AnimatedStickerKind.STORY_TREASURE_GOLD_FIND, "KEY", "BG_STORYBOOK_MAGIC_AURORA", listOf("সোনার চাবি", "গোপন দরজা", "রহস্যের তালা", "গুপ্তকক্ষ", "golden key")),
        SeedSpec("sb80_wishing_well", "Magical Wishing Well", "জাদুর কূপ ও সৎ মনের ইচ্ছা", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "WELL", "BG_STORYBOOK_MAGIC_AURORA", listOf("জাদুর কূপ", "ইচ্ছাপূরণ", "অলৌকিক আশীর্বাদ", "wishing well")),
        SeedSpec("sb80_wizard_staff", "Wise Wizard & Starry Tower", "জাদুকর, মন্ত্র ও নক্ষত্রের গল্প", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "WIZ", "BG_STORYBOOK_MAGIC_AURORA", listOf("জাদুকর", "জাদুর কাঠি", "মায়াজাল", "রহস্যময় মন্ত্র", "wise wizard")),
        SeedSpec("sb80_sindbad_voyage", "Sindbad Ocean Voyage", "সিন্দবাদের সমুদ্র যাত্রা ও জাহাজ", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "SIND", "BG_STORYBOOK_RIVER_SUNSET", listOf("সিন্দবাদ", "সমুদ্র যাত্রা", "নাবিক", "জাহাজ ভ্রমণ", "সাত সাগর", "sindbad voyage")),
        SeedSpec("sb80_mysterious_island", "Hidden Island & Treasure Map", "অজানা দ্বীপ ও গুপ্তধনের মানচিত্র", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "ISLD", "BG_STORYBOOK_RIVER_SUNSET", listOf("অজানা দ্বীপ", "নির্জন দ্বীপ", "গুপ্তধনের ম্যাপ", "সাগরপাড়", "mystery island")),
        SeedSpec("sb80_fisherman_boat", "River Boatman & Golden Net", "মাঝি, পালতোলা নৌকা ও নদী", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "BOAT", "BG_STORYBOOK_RIVER_SUNSET", listOf("মাঝি", "পালতোলা নৌকা", "জেলের নৌকা", "নদীর গান", "ভাটিয়ালি", "river boatman")),
        SeedSpec("sb80_storm_lighthouse", "Lighthouse Guiding Ships", "ঝড়ের রাতে বাতিঘর ও আশা", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "LGHT", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("বাতিঘর", "উত্তাল সাগর", "ঝড়ের রাত", "নাবিকের আশা", "lighthouse storm")),
        SeedSpec("sb80_mountain_campfire", "Mountain Quest & Campfire", "পাহাড় অভিযান ও রাতের ক্যাম্পফায়ার", AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP, "CAMP", "BG_STORYBOOK_FOREST_DAWN", listOf("পাহাড় অভিযান", "ক্যাম্পফায়ার", "তাঁবু", "দুঃসাহসিক অভিযান", "mountain camp")),
        SeedSpec("sb80_secret_cave", "Alibaba & Forty Thieves Cave", "গুহার রহস্য ও চিচিং ফাঁক", AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP, "CAVE", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("আলী বাবা", "গুহার দরজা", "চিচিং ফাঁক", "পাহাড়ি গুহা", "secret cave")),
        SeedSpec("sb80_desert_oasis", "Desert Journey & Oasis Hope", "মরুভূমির পথ ও মরূদ্যান", AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP, "OASS", "BG_STORYBOOK_VILLAGE_WARM", listOf("মরুভূমি", "মরূদ্যান", "বালিয়াড়ি", "তৃষ্ণা ও আশা", "desert oasis")),
        SeedSpec("sb80_snow_peak_trek", "Snowy Mountain Summit", "বরফের পাহাড় ও অদম্য সাহস", AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP, "SNOW", "BG_STORYBOOK_SKY_MEADOW", listOf("বরফের পাহাড়", "হিমালয়", "পর্বতারোহণ", "চূড়ায় ওঠা", "snow mountain")),
        SeedSpec("sb80_zamindar_mansion", "Old Zamindar Mansion Mystery", "পুরনো জমিদার বাড়ির রহস্য", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "ZMDR", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("জমিদার বাড়ি", "পুরনো বাড়ি", "পরিত্যক্ত বাড়ি", "রহস্যময় প্রাসাদ", "old mansion")),
        SeedSpec("sb80_haunted_night_tale", "Spooky Midnight Story", "গভীর রাতের ভৌতিক গল্প", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "SPKY", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("ভূতের গল্প", "ভৌতিক গল্প", "গা ছমছমে", "গভীর রাত", "অমাবস্যার রাত", "horror story")),
        SeedSpec("sb80_whispering_banyan", "Ancient Banyan Tree Secret", "পুরনো বটগাছ ও রাতের রহস্য", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "BNYN", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("বটগাছ", "পুরনো বটতলা", "রাতের বাতাস", "গ্রামের গল্প", "banyan mystery")),
        SeedSpec("sb80_foggy_midnight_road", "Foggy Night Path & Lantern", "কুয়াশাচ্ছন্ন পথ ও হারিকেন আলো", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "FOG", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("কুয়াশাচ্ছন্ন পথ", "হারিকেন", "অন্ধকার রাস্তা", "একা পথিক", "foggy midnight")),
        SeedSpec("sb80_old_railway_station", "Quiet Midnight Train Station", "নির্জন রেলস্টেশন ও শেষ ট্রেন", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "TRN", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("নির্জন স্টেশন", "রাতের ট্রেন", "পুরনো প্ল্যাটফর্ম", "অদ্ভুত যাত্রী", "midnight station")),
        SeedSpec("sb80_firefly_swamp", "Glowing Fireflies in Dark Woods", "জোনাকি পোকা ও রাতের বন", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "FRFL", "BG_STORYBOOK_MAGIC_AURORA", listOf("জোনাকি", "জোনাকি পোকা", "রাতের জঙ্গল", "মায়াবী আলো", "fireflies woods")),
        SeedSpec("sb80_antique_clock", "Grandfather Clock & Time Riddle", "পুরনো দেয়াল ঘড়ি ও সময়ের রহস্য", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "CLCK", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("রাত বারোটা", "পুরনো ঘড়ি", "সময়ের রহস্য", "ঘড়ির কাঁটা", "antique clock")),
        SeedSpec("sb80_locked_attic", "Locked Room & Dusty Diary", "তালাবদ্ধ ঘর ও পুরনো ডায়েরি", AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT, "DIAR", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("পুরনো ডায়েরি", "গোপন চিঠি", "তালাবদ্ধ ঘর", "অতীতের রহস্য", "old diary mystery")),
        SeedSpec("sb80_moonlit_river_ghat", "Moonlit River Ghat Story", "জ্যোৎস্না রাত ও নদীর ঘাট", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "GHAT", "BG_STORYBOOK_RIVER_SUNSET", listOf("জ্যোৎস্না রাত", "নদীর ঘাট", "চাঁদের আলো", "রাতের নৌকা", "moonlit ghat")),
        SeedSpec("sb80_detective_clue", "Detective Mystery & Magnifier", "গোয়েন্দা গল্প ও রহস্যভেদ", AnimatedStickerKind.STORY_WISE_COURT_JUSTICE, "DTCT", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("গোয়েন্দা গল্প", "ফেলুদা", "ব্যোমকেশ", "রহস্য সমাধান", "তদন্ত গল্প", "detective story")),
        SeedSpec("sb80_time_portal", "Time Travel & Future Fantasy", "সময় ভ্রমণ ও কল্পবিজ্ঞানের গল্প", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "TIME", "BG_STORYBOOK_MAGIC_AURORA", listOf("টাইম মেশিন", "কল্পবিজ্ঞান", "ভবিষ্যতের পৃথিবী", "রহস্যময় দরজা", "sci fi story")),
        SeedSpec("sb80_starlight_dream", "Starlight Dream & Magic Cloud", "স্বপ্নের জগৎ ও তারার দেশে", AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY, "STRS", "BG_STORYBOOK_MAGIC_AURORA", listOf("তারার দেশ", "স্বপ্নের গল্প", "চাঁদের বুড়ি", "আকাশের তারা", "starlight dream")),
        SeedSpec("sb80_dragon_guardian", "Mythic Dragon & Courage", "ড্রাগন, সাহস ও বীরত্বের গল্প", AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP, "DRGN", "BG_STORYBOOK_MAGIC_AURORA", listOf("ড্রাগন", "আগুনের পাহাড়", "বীরত্বের গল্প", "রূপকথার যোদ্ধা", "dragon fantasy")),
        SeedSpec("sb80_lost_kingdom", "Forgotten Ancient Kingdom", "হারানো সভ্যতা ও প্রাচীন রাজ্য", AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE, "ANC", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("প্রাচীন রাজ্য", "হারানো শহর", "ধ্বংসাবশেষ", "ইতিহাসের রহস্য", "lost kingdom"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandSeeds("sb80", seeds, StickerCategory.STORYBOOK_2D)
    }
}
