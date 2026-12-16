package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Dedicated "গল্প" (STORYBOOK_2D) Mega Pack — Part 79:
 * Forest Animals, Talking Birds, Insects, Jungle & Wildlife Fables.
 * 32 rich Bengali+English archetypes × 42 studio variants = 1,344 concrete entries
 * (134,400+ addressable zero-RAM storybook resources with STORYBOOK_VIRTUAL_MULTIPLIER).
 */
internal object StickerCatalogPart79 {
    private val seeds: List<SeedSpec> = listOf(
        SeedSpec("sb79_lion_mouse", "Lion & Helpful Little Mouse", "বনের রাজা সিংহ ও ছোট্ট ইঁদুর", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "LION", "BG_STORYBOOK_FOREST_DAWN", listOf("সিংহ ও ইঁদুর", "বনের রাজা সিংহ", "জাল কেটে", "ছোট্ট ইঁদুর", "উপকারের প্রতিদান", "lion and mouse")),
        SeedSpec("sb79_fox_sour_grapes", "Clever Fox & Sour Grapes", "চালাক শিয়াল ও আঙুর ফল টক", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "FOX", "BG_STORYBOOK_FOREST_DAWN", listOf("শিয়াল", "চতুর শিয়াল", "আঙুর ফল টক", "শিয়াল পণ্ডিত", "fox and grapes")),
        SeedSpec("sb79_fox_crow_cheese", "Fox & Crow With Cheese", "শিয়াল ও কাকের পনির গল্প", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "CROW", "BG_STORYBOOK_SKY_MEADOW", listOf("শিয়াল ও কাক", "কাকের মুখে খাবার", "মিষ্টি কথায় ভুলে", "তোষামোদ", "fox and crow")),
        SeedSpec("sb79_hare_tortoise", "Hare & Tortoise Classic Race", "খরগোশ ও কচ্ছপের দৌড় প্রতিযোগিতা", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "RACE", "BG_STORYBOOK_SKY_MEADOW", listOf("খরগোশ ও কচ্ছপ", "খরগোশ", "কচ্ছপ", "দৌড় প্রতিযোগিতা", "ধীরে চলো", "hare and tortoise")),
        SeedSpec("sb79_thirsty_crow", "Thirsty Crow & Water Pitcher", "তৃষ্ণার্ত কাক ও পাথরের বুদ্ধি", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "WATR", "BG_STORYBOOK_SKY_MEADOW", listOf("তৃষ্ণার্ত কাক", "কলসিতে পাথর", "পানির কলসি", "বুদ্ধিমান কাক", "thirsty crow")),
        SeedSpec("sb79_golden_egg_goose", "Goose That Laid Golden Eggs", "সোনার ডিম পাড়া হাঁস ও লোভ", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "EGG", "BG_STORYBOOK_VILLAGE_WARM", listOf("সোনার ডিম", "সোনার ডিম পাড়া হাঁস", "হাঁসের গল্প", "অতিরিক্ত লোভে ক্ষতি", "golden egg goose")),
        SeedSpec("sb79_dove_and_ant", "Kind Dove & Grateful Ant", "ঘুঘু পাখি ও পিঁপড়ার বন্ধুত্ব", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "DOVE", "BG_STORYBOOK_FOREST_DAWN", listOf("ঘুঘু ও পিঁপড়া", "কবুতর", "গাছের পাতা", "শিকারি", "dove and ant")),
        SeedSpec("sb79_elephant_tailor", "Elephant & Clever Tailor", "হাতি ও দর্জির মজার গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "ELPH", "BG_STORYBOOK_VILLAGE_WARM", listOf("হাতি ও দর্জি", "হাতির গল্প", "শুঁড়", "যেমন কর্ম তেমন ফল", "elephant tailor")),
        SeedSpec("sb79_deer_antlers", "Vain Deer & Beautiful Horns", "হরিণের সুন্দর শিং ও অহংকার", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "DEER", "BG_STORYBOOK_FOREST_DAWN", listOf("হরিণ", "মায়াবী হরিণ", "হরিণের শিং", "চিতাবাঘ", "deer antlers")),
        SeedSpec("sb79_monkey_crocodile", "Clever Monkey & Crocodile", "বুদ্ধিমান বানর ও কুমিরের গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "MONK", "BG_STORYBOOK_RIVER_SUNSET", listOf("বানর ও কুমির", "বানর", "কুমির", "জাম গাছ", "কলিজা", "monkey and crocodile")),
        SeedSpec("sb79_monkey_cap_seller", "Cap Seller & Playful Monkeys", "টুপিওয়ালা ও দুষ্টু বানরের দল", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "CAPS", "BG_STORYBOOK_FOREST_DAWN", listOf("টুপিওয়ালা", "বানরের দল", "অনুকরণ", "বুদ্ধি খাটিয়ে", "cap seller monkeys")),
        SeedSpec("sb79_two_friends_bear", "Two Friends & Forest Bear", "দুই বন্ধু ও বনের ভালুক", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "BEAR", "BG_STORYBOOK_FOREST_DAWN", listOf("দুই বন্ধু ও ভালুক", "ভালুক", "বিপদের বন্ধু", "প্রকৃত বন্ধু", "two friends bear")),
        SeedSpec("sb79_wolf_and_lamb", "Fierce Wolf & Innocent Lamb", "নেকড়ে বাঘ ও নিরীহ ভেড়ার ছানা", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "WOLF", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("নেকড়ে", "নেকড়ে ও ভেড়া", "ঝরনার পানি", "অন্যায় অজুহাত", "wolf and lamb")),
        SeedSpec("sb79_greedy_dog_bridge", "Greedy Dog & River Reflection", "লোভী কুকুর ও পানির ছায়া", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "DOG", "BG_STORYBOOK_RIVER_SUNSET", listOf("লোভী কুকুর", "মাংসের টুকরো", "পানির ছায়া", "সেতু", "greedy dog")),
        SeedSpec("sb79_belling_the_cat", "Mice & Belling the Cat", "বিড়ালের গলায় ঘণ্টা বাঁধা", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "CAT", "BG_STORYBOOK_VILLAGE_WARM", listOf("বিড়াল", "বিড়ালের গলায় ঘণ্টা", "ইঁদুরের সভা", "কথা বলা সহজ", "belling the cat")),
        SeedSpec("sb79_ant_grasshopper", "Hardworking Ant & Grasshopper", "পরিশ্রমী পিঁপড়া ও অলস ফড়িং", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "ANT", "BG_STORYBOOK_SKY_MEADOW", listOf("পিঁপড়া ও ফড়িং", "পিঁপড়া", "শীতের সঞ্চয়", "পরিশ্রম", "ant and grasshopper")),
        SeedSpec("sb79_busy_honeybee", "Busy Honeybee & Sweet Hive", "মৌমাছি, ফুল ও মধুর চাক", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "BEE", "BG_STORYBOOK_SKY_MEADOW", listOf("মৌমাছি", "মধুর চাক", "ফুলের মধু", "দলবদ্ধ কাজ", "honeybee story")),
        SeedSpec("sb79_butterfly_wings", "Caterpillar to Butterfly", "শুঁয়োপোকা থেকে রঙিন প্রজাপতি", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "BFLY", "BG_STORYBOOK_SKY_MEADOW", listOf("প্রজাপতি", "শুঁয়োপোকা", "রঙিন ডানা", "প্রকৃতির বিস্ময়", "butterfly story")),
        SeedSpec("sb79_frog_in_well", "Little Frog in the Well", "কূপের ব্যাঙ ও বিশাল সাগর", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "FROG", "BG_STORYBOOK_FOREST_DAWN", listOf("ব্যাঙ", "কূপের ব্যাঙ", "কুয়োর ব্যাঙ", "সংকীর্ণ মন", "frog in well")),
        SeedSpec("sb79_golden_fish_wish", "Talking Golden Fish", "কথা বলা সোনার মাছ ও জেলে", AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE, "FISH", "BG_STORYBOOK_RIVER_SUNSET", listOf("সোনার মাছ", "মাছের গল্প", "জেলে ও মাছ", "নদীর মাছ", "golden fish")),
        SeedSpec("sb79_tuntuni_sparrow", "Clever Tuntuni Bird Tale", "টুনটুনি পাখি ও রাজার গল্প", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "TUNT", "BG_STORYBOOK_SKY_MEADOW", listOf("টুনটুনি", "টুনটুনি পাখি", "চড়ুই পাখি", "বাবুই পাখির বাসা", "tuntuni bird")),
        SeedSpec("sb79_proud_peacock", "Proud Peacock & Humble Crane", "অহংকারী ময়ূর ও সারস পাখি", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "PCK", "BG_STORYBOOK_FOREST_DAWN", listOf("ময়ূর", "ময়ূরের পেখম", "সারস পাখি", "বৃষ্টিতে নাচ", "proud peacock")),
        SeedSpec("sb79_wise_night_owl", "Wise Old Owl in the Tree", "জ্ঞানী পেঁচা ও বনের পরামর্শ", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "OWL", "BG_STORYBOOK_TWILIGHT_MYSTERY", listOf("পেঁচা", "জ্ঞানী পেঁচা", "রাতের পাখি", "কম কথা বেশি শোনা", "wise owl")),
        SeedSpec("sb79_fearless_eagle", "Soaring Eagle Above Storm", "ঝড়ের ওপরে উড়ন্ত ঈগল পাখি", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "EAGL", "BG_STORYBOOK_SKY_MEADOW", listOf("ঈগল", "ঈগল পাখি", "আকাশের রাজা", "সাহস ও উড়ান", "soaring eagle")),
        SeedSpec("sb79_talking_parrot", "Clever Parrot & Freedom", "টিয়া পাখি, খাঁচা ও স্বাধীনতা", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "PRRT", "BG_STORYBOOK_SKY_MEADOW", listOf("টিয়া পাখি", "ময়না পাখি", "পাখির খাঁচা", "মুক্ত আকাশ", "talking parrot")),
        SeedSpec("sb79_hen_and_chicks", "Mother Hen & Little Chicks", "মা মুরগি ও ছানাদের ভালোবাসা", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "HEN", "BG_STORYBOOK_VILLAGE_WARM", listOf("মুরগি", "মুরগির ছানা", "মায়ের ডানা", "হাঁস মুরগি", "mother hen")),
        SeedSpec("sb79_crane_and_crab", "Greedy Crane & Clever Crab", "লোভী বক ও বুদ্ধিমান কাঁকড়া", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "CRAB", "BG_STORYBOOK_RIVER_SUNSET", listOf("বক ও কাঁকড়া", "সাদা বক", "পুকুরের মাছ", "চালাক কাঁকড়া", "crane and crab")),
        SeedSpec("sb79_ugly_duckling", "Little Duckling Becomes Swan", "ছোট্ট হাঁসের ছানা ও রাজহাঁস", AnimatedStickerKind.STORY_BIRD_SKY_FABLE, "SWAN", "BG_STORYBOOK_SKY_MEADOW", listOf("রাজহাঁস", "হাঁসের ছানা", "সৌন্দর্য", "আত্মবিশ্বাস", "swan duckling")),
        SeedSpec("sb79_royal_bengal_tiger", "Sundarbans Royal Bengal Tiger", "সুন্দরবনের বাঘ ও বনের গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "TIGR", "BG_STORYBOOK_FOREST_DAWN", listOf("বাঘ", "রয়েল বেঙ্গল টাইগার", "সুন্দরবন", "বাঘের গর্জন", "tiger jungle")),
        SeedSpec("sb79_faithful_horse", "Brave Horse & Loyal Rider", "বিশ্বস্ত ঘোড়া ও সাহসী সওয়ার", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "HORS", "BG_STORYBOOK_SKY_MEADOW", listOf("ঘোড়া", "সাদা ঘোড়া", "বিশ্বস্ত প্রাণী", "তেপান্তরের মাঠ", "brave horse")),
        SeedSpec("sb79_desert_camel", "Camel & Arab Tent Fable", "উট ও মরুভূমির তাঁবুর গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "CAML", "BG_STORYBOOK_VILLAGE_WARM", listOf("উট", "মরুভূমির উট", "তাঁবু", "ধীরে ধীরে দখল", "camel tent")),
        SeedSpec("sb79_four_cows_unity", "Four Cows & Lion Unity", "চারটি গরু ও সিংহের গল্প", AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE, "COWS", "BG_STORYBOOK_SKY_MEADOW", listOf("চারটি গরু", "গরু ও সিংহ", "বিভেদ", "একসাথে থাকা", "four cows lion"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandSeeds("sb79", seeds, StickerCategory.STORYBOOK_2D)
    }
}
