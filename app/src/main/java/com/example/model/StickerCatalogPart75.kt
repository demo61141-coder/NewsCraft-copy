package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Mega Animals, Birds, Insects & Wildlife Fables Pack (Part 75):
 * Covers every classic animal & bird story character in Bengali & English fables (Panchatantra / Aesop / Bangla Golpo):
 * Lion, Tiger, Fox, Rabbit, Tortoise, Elephant, Deer, Monkey, Bear, Wolf, Ant, Bee, Butterfly, Horse, Cow, Dog, Cat,
 * Crow, Thirsty Crow, Pigeon, Sparrow, Eagle, Swan, Golden Egg Goose, Peacock, Owl, Parrot, Cuckoo, Duck, Crane, Fish, Frog, Camel.
 */
internal object StickerCatalogPart75 {
    private val animalBirdFableSeeds: List<SeedSpec> = listOf(
        // Classic Forest Mammals & Animal Fables
        SeedSpec("ani75_lion_mouse_king", "Lion & Mouse Forest King", "সিংহ ও ইঁদুর — বনের রাজা", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "LION", "BG_STORYBOOK_FOREST_DAWN", listOf("সিংহ", "বনের রাজা", "সিংহ ও ইঁদুর", "ইঁদুর", "জালের ফাঁদ", "গর্জন", "lion", "lion and mouse", "king of jungle"), StickerCategory.ANIMALS),
        SeedSpec("ani75_tiger_sundarban", "Royal Bengal Tiger Story", "বাঘ ও সুন্দরবনের গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "TIGR", "BG_STORYBOOK_FOREST_DAWN", listOf("বাঘ", "রয়েল বেঙ্গল টাইগার", "বাঘ মামা", "সুন্দরবনের বাঘ", "হিংস্র বাঘ", "tiger", "bengal tiger"), StickerCategory.ANIMALS),
        SeedSpec("ani75_clever_fox_grapes", "Clever Fox & Sour Grapes", "চতুর শিয়াল ও আঙুর ফল", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "FOX", "BG_STORYBOOK_FOREST_DAWN", listOf("শিয়াল", "চতুর শিয়াল", "শিয়াল পণ্ডিত", "আঙুর ফল টক", "কাক ও শিয়াল", "ধূর্ত শিয়াল", "fox", "clever fox", "sour grapes"), StickerCategory.ANIMALS),
        SeedSpec("ani75_hare_tortoise_race", "Hare & Tortoise Slow Race", "খরগোশ ও কচ্ছপের দৌড়", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "RACE", "BG_STORYBOOK_SKY_MEADOW", listOf("খরগোশ", "কচ্ছপ", "খরগোশ ও কচ্ছপ", "ধীরে চলো জয়ী হও", "দৌড় প্রতিযোগিতা", "hare", "rabbit", "tortoise", "turtle"), StickerCategory.ANIMALS),
        SeedSpec("ani75_elephant_herd", "Wise Elephant & Jungle Herd", "হাতি ও বনের দল", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "ELEP", "BG_STORYBOOK_FOREST_DAWN", listOf("হাতি", "দাঁতাল হাতি", "হাতির পাল", "বুদ্ধিমান হাতি", "হস্তী", "elephant", "wise elephant"), StickerCategory.ANIMALS),
        SeedSpec("ani75_deer_fawn_meadow", "Spotted Deer & Forest Stream", "মায়াবী হরিণ ও ঝরনা", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "DEER", "BG_STORYBOOK_FOREST_DAWN", listOf("হরিণ", "চিত্রা হরিণ", "হরিণ শাবক", "শিংওয়ালা হরিণ", "deer", "fawn", "stag"), StickerCategory.ANIMALS),
        SeedSpec("ani75_monkey_crocodile", "Clever Monkey & Crocodile", "বুদ্ধিমান বানর ও কুমির", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "MNKY", "BG_STORYBOOK_FOREST_DAWN", listOf("বানর", "বাঁদর", "বানর ও কুমির", "কুমির", "জাম গাছ", "টুপির ফেরিওয়ালা", "monkey", "crocodile"), StickerCategory.ANIMALS),
        SeedSpec("ani75_bear_wolf_wild", "Forest Bear & Wolf Pack", "ভালুক ও নেকড়ের গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "BEAR", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("ভালুক", "ভাল্লুক", "নেকড়ে", "নেকড়ে বাঘ", "হায়েনা", "বন্য পশু", "bear", "wolf"), StickerCategory.ANIMALS),
        SeedSpec("ani75_dog_cat_loyal", "Loyal Dog & Clever Cat", "বিশ্বস্ত কুকুর ও বিড়াল", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "PET", "BG_STORYBOOK_VILLAGE_WARM", listOf("কুকুর", "লোভী কুকুর", "কুকুরের ছায়া", "বিড়াল", "বিড়ালের গলায় ঘণ্টা", "পোষা প্রাণী", "dog", "cat", "greedy dog"), StickerCategory.ANIMALS),
        SeedSpec("ani75_cow_horse_farm", "Farm Cow, Goat, Horse & Camel", "গরু, ঘোড়া, ছাগল, ভেড়া ও উট", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "FARM", "BG_STORYBOOK_SKY_MEADOW", listOf("গরু", "গাভী", "ঘোড়া", "ছাগল", "ভেড়া", "উট", "গাধা", "মহিষ", "খামার", "cow", "horse", "goat", "camel", "donkey"), StickerCategory.ANIMALS),
        SeedSpec("ani75_ant_grasshopper_bee", "Hardworking Ant, Bee & Butterfly", "পরিশ্রমী পিঁপড়া, মৌমাছি ও প্রজাপতি", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "ANT", "BG_STORYBOOK_SKY_MEADOW", listOf("পিঁপড়া", "পিঁপড়া ও ঘাসফড়িং", "মৌমাছি", "মধু সংগ্রহ", "প্রজাপতি", "মাকড়সা", "পোকামাকড়", "ant", "grasshopper", "bee", "butterfly"), StickerCategory.ANIMALS),
        SeedSpec("ani75_frog_fish_pond", "Pond Frog, Golden Fish & Dolphin", "ব্যাঙ, সোনালি মাছ ও ডলফিন", AnimatedStickerKind.SWIMMING_FISH, "FISH", "BG_STORYBOOK_SKY_MEADOW", listOf("ব্যাঙ", "কূপমণ্ডূক", "সোনালি মাছ", "রঙিন মাছ", "ডলফিন", "তিমি", "কচ্ছপ ও হাঁস", "পুকুরের গল্প", "frog", "golden fish", "dolphin"), StickerCategory.ANIMALS),
        // Classic Birds & Sky Fables ("পাখির গল্প")
        SeedSpec("brd75_thirsty_crow_pitcher", "Thirsty Crow & Water Pitcher", "তৃষ্ণার্ত কাক ও কলসির পানি", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "CROW", "BG_STORYBOOK_SKY_MEADOW", listOf("কাক", "তৃষ্ণার্ত কাক", "কলসির পানি", "নুড়ি পাথর", "বুদ্ধিমান কাক", "দাঁড়কাক", "crow", "thirsty crow", "pitcher"), StickerCategory.ANIMALS),
        SeedSpec("brd75_dove_ant_pigeon", "Kind Dove & Ant Rescue", "ঘুঘু, কবুতর ও পিঁপড়ার বন্ধুত্ব", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "DOVE", "BG_STORYBOOK_SKY_MEADOW", listOf("কবুতর", "ঘুঘু", "ঘুঘু ও পিঁপড়া", "পায়রা", "শান্তির পাখি", "পাখির ঝাঁক", "pigeon", "dove", "dove and ant"), StickerCategory.ANIMALS),
        SeedSpec("brd75_golden_egg_goose", "Goose That Laid Golden Eggs", "সোনার ডিম পাড়া হাঁস", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "EGG", "BG_STORYBOOK_VILLAGE_WARM", listOf("হাঁস", "সোনার ডিম", "সোনার ডিম পাড়া হাঁস", "রাজহাঁস", "মুরগি", "লোভে সব হারানো", "golden egg", "goose", "duck", "swan"), StickerCategory.ANIMALS),
        SeedSpec("brd75_eagle_hawk_sky", "Soaring Eagle & Sky Courage", "ঈগল, বাজপাখি ও উঁচু আকাশ", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "EAGL", "BG_STORYBOOK_SKY_MEADOW", listOf("ঈগল", "ঈগল পাখি", "বাজপাখি", "শকুন", "ডানা মেলে", "আকাশের রাজা", "eagle", "hawk", "falcon"), StickerCategory.ANIMALS),
        SeedSpec("brd75_sparrow_nest_bird", "Little Sparrow, Doel & Tuntuni", "টুনটুনি, চড়ুই, দোয়েল ও বাবুই পাখি", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "BIRD", "BG_STORYBOOK_SKY_MEADOW", listOf("পাখি", "পশু-পাখি", "পশু পাখি", "চড়ুই", "টুনটুনি", "টুনটুনির গল্প", "দোয়েল", "বাবুই পাখি", "পাখির বাসা", "টিয়া পাখি", "ময়না", "কোকিল", "sparrow", "bird nest", "parrot"), StickerCategory.ANIMALS),
        SeedSpec("brd75_peacock_owl_crane", "Peacock, Wise Owl & Crane", "ময়ূর, জ্ঞানী পেঁচা ও বক", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "OWL", "BG_STORYBOOK_FOREST_DAWN", listOf("ময়ূর", "ময়ূরের পেখম", "পেঁচা", "জ্ঞানী পেঁচা", "বক", "বক ধার্মিক", "মাছরাঙা", "peacock", "owl", "crane"), StickerCategory.ANIMALS)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("ani75", animalBirdFableSeeds, StickerCategory.ANIMALS)
    }
}
