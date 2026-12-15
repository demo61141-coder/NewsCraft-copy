package com.example.model

/**
 * Part 10 (280 Entries): Comic, Animals, Huzur, Thief/Robber, Terrorist, News Presenter,
 * Extortion/Tender, Army, Navy, Drone Strike, Cartoon, Ghost, Weird Sound, Charity Drive,
 * Announcement, Occupation, Day/Year, Time Machine, Machine Learning + New Scene BGs.
 */
object StickerCatalogPart10 {
    val entries: List<StickerCatalogEntry> by lazy {
        val raw = listOf(
            // Curated high-priority entries matching every requested Bengali & English term
            sEntry("crx_comic_boom", "Comic BOOM Burst", "কমিক বাবল / বুম", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT, "BOOM", 0xFFFACC15, 0xFFE11D48, sceneBgTheme = "BG_COMIC_BURST", keywords = listOf("comic", "boom", "pow", "কমিক", "বাবল", "কার্টুন")),
            sEntry("crx_cartoon_toon", "Cartoon Animation", "কার্টুন চরিত্র", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CARTOON_HERO, "TOON", 0xFF38BDF8, 0xFFFACC15, sceneBgTheme = "BG_COMIC_BURST", keywords = listOf("cartoon", "toon", "কার্টুন", "অ্যানিমেশন")),
            sEntry("crx_ghost_bhut", "Spooky Ghost Alert", "ভুত / ভৌতিক রহস্য", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY, "GHOST", 0xFF8B5CF6, 0xFF38BDF8, sceneBgTheme = "BG_SPOOKY_HAUNTED", keywords = listOf("ghost", "spooky", "horror", "ভুত", "ভূত", "ভৌতিক", "অলৌকিক")),
            sEntry("crx_huzur", "Islamic Scholar Huzur", "হুজুর / আলেম বক্তা", StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.HUZUR_SCHOLAR, "HUZUR", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_ISLAMIC_NIGHT", keywords = listOf("huzur", "imam", "maulana", "হুজুর", "আলেম", "মাওলানা", "ইমাম", "ওয়াজ")),
            sEntry("crx_thief_robber", "Thief & Robber Alert", "চোর ও ডাকাত", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.THIEF_MASKED, "THIEF", 0xFF1E293B, 0xFFEF4444, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("thief", "robber", "চোর", "ডাকাত", "চুরি", "ডাকাতি", "তস্কর")),
            sEntry("crx_terror_activity", "Terrorist Activity", "সন্ত্রাসী কর্মকাণ্ড", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER, "TERROR", 0xFFDC2626, 0xFFFACC15, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("terrorist", "terror", "সন্ত্রাসী", "সন্ত্রাসী কর্মকাণ্ড", "জঙ্গি", "নাশকতা")),
            sEntry("crx_extortion", "Extortion & Tender", "চাঁদাবাজি ও টেন্ডারবাজি", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER, "MAFIA", 0xFFB91C1CL, 0xFFF59E0BL, sceneBgTheme = "BG_BRAWL_IMPACT", keywords = listOf("extortion", "tender", "চাঁদাবাজি", "টেন্ডারবাজি", "দখলদারি", "মাস্তান")),
            sEntry("crx_news_presenter", "TV News Presenter", "নিউজ প্রেজেন্টার", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER, "ANCHOR", 0xFF2563EB, 0xFFE11D48, sceneBgTheme = "BG_STUDIO_DESK", keywords = listOf("presenter", "anchor", "নিউজ প্রেজেন্টার", "উপস্থাপক", "সংবাদ পাঠক", "স্টুডিও")),
            sEntry("crx_army_force", "Bangladesh Army", "সেনাবাহিনী ও ট্যাংক", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.ARMY_TANK, "ARMY", 0xFF15803D, 0xFFFACC15, sceneBgTheme = "BG_ARMY_NAVY", keywords = listOf("army", "military", "সেনাবাহিনী", "সেনা", "ট্যাংক", "সৈন্য")),
            sEntry("crx_navy_ship", "Bangladesh Navy", "নৌবাহিনী ও যুদ্ধজাহাজ", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.NAVY_WARSHIP, "NAVY", 0xFF0369A1, 0xFF38BDF8, sceneBgTheme = "BG_ARMY_NAVY", keywords = listOf("navy", "warship", "নৌবাহিনী", "নৌসেনা", "যুদ্ধজাহাজ", "সমুদ্রসীমা")),
            sEntry("crx_drone_strike", "Drone Strike Attack", "ড্রোন হামলা", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_STRIKE, "STRIKE", 0xFFDC2626, 0xFFF59E0B, sceneBgTheme = "BG_BORDER_RADAR", keywords = listOf("drone strike", "ড্রোন হামলা", "ড্রোন আক্রমণ", "মিসাইল")),
            sEntry("crx_charity_drive", "Charity Donation Program", "দান কর্মসূচি ও ত্রাণ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHARITY_DONATE, "DONATE", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_PEOPLE_COMMUNITY", keywords = listOf("charity", "donate", "দান", "দান কর্মসূচি", "ত্রাণ বিতরণ", "সাদকা")),
            sEntry("crx_announcement", "Official Announcement", "সরকারি ও জরুরি ঘোষণা", StickerCategory.GOV_CARD, AnimatedStickerKind.ANNOUNCEMENT_HORN, "DECLARE", 0xFF2563EB, 0xFFFACC15, sceneBgTheme = "BG_STUDIO_DESK", keywords = listOf("announcement", "declare", "ঘোষণা", "ঘোষিত", "বিজ্ঞপ্তি")),
            sEntry("crx_occupation", "Illegal Occupation", "দখল ও উচ্ছেদ অভিযান", StickerCategory.CITY_ROAD, AnimatedStickerKind.OCCUPATION_FLAG, "GRAB", 0xFFE11D48, 0xFFF59E0B, sceneBgTheme = "BG_HIGHWAY_NIGHT", keywords = listOf("occupy", "eviction", "দখল", "অবৈধ দখল", "উচ্ছেদ")),
            sEntry("crx_day_year", "Day, Month & Year", "দিন, মাস ও বছর", StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR, "YEAR", 0xFFE11D48, 0xFFFFFFFF, sceneBgTheme = "BG_TIME_VORTEX", keywords = listOf("day", "month", "year", "দিন", "মাস", "বছর", "তারিখ", "বর্ষ")),
            sEntry("crx_time_machine", "Time Machine Portal", "টাইম মেশিন ও অতীত", StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE, "TIME", 0xFF8B5CF6, 0xFF06B6D4, sceneBgTheme = "BG_TIME_VORTEX", keywords = listOf("time machine", "time", "টাইম মেশিন", "সময়", "সময়", "ফ্ল্যাশব্যাক")),
            sEntry("crx_ml_learning", "Machine Learning Neural", "মেশিন লার্নিং এআই", StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET, "ML-AI", 0xFF06B6D4, 0xFF8B5CF6, sceneBgTheme = "BG_ML_NEURAL", keywords = listOf("machine learning", "neural", "লার্নিং", "মেশিন লার্নিং", "ডিপ লার্নিং")),
            sEntry("crx_natural_tree", "Natural Forest Tree", "প্রাকৃতিক গাছ ও সবুজ", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.GREEN_TREE, "TREE", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_HILLS_MIST", keywords = listOf("natural", "tree", "forest", "প্রাকৃতিক", "গাছ", "বৃক্ষরোপণ")),
            // 12 New Animated Scene Backdrops
            bgEntry("bgx_glitch_vhs", "Glitch VHS BG", "গ্লিচ ভিএইচএস সিন", AnimatedStickerKind.GLITCH_VFX, "BG_GLITCH_VHS", 0xFF120C22, 0xFF06B6D4, listOf("glitch", "গ্লিচ")),
            bgEntry("bgx_time_vortex", "Time Machine Vortex BG", "টাইম মেশিন পোর্টাল সিন", AnimatedStickerKind.TIME_MACHINE, "BG_TIME_VORTEX", 0xFF240C4A, 0xFF8B5CF6, listOf("time machine", "টাইম মেশিন")),
            bgEntry("bgx_spooky_mist", "Spooky Haunted BG", "ভৌতিক রাত সিন", AnimatedStickerKind.GHOST_SPOOKY, "BG_SPOOKY_HAUNTED", 0xFF180A2C, 0xFFA78BFA, listOf("ghost", "ভুত", "ভূত")),
            bgEntry("bgx_party_confetti", "Celebration Party BG", "উৎসব কনফেত্তি সিন", AnimatedStickerKind.CELEBRATION_CONFETTI, "BG_CELEBRATION_PARTY", 0xFF40103E, 0xFFEC4899, listOf("celebration", "সেলিব্রেশন")),
            bgEntry("bgx_army_navy", "Army & Navy Tactical BG", "সেনা ও নৌবাহিনী সিন", AnimatedStickerKind.ARMY_TANK, "BG_ARMY_NAVY", 0xFF0E2A20, 0xFF10B981, listOf("army", "navy", "সেনাবাহিনী", "নৌবাহিনী")),
            bgEntry("bgx_comic_pop", "Comic Burst BG", "কমিক ও কার্টুন সিন", AnimatedStickerKind.COMIC_POP_TEXT, "BG_COMIC_BURST", 0xFF42180E, 0xFFFACC15, listOf("comic", "cartoon", "কমিক", "কার্টুন")),
            bgEntry("bgx_studio_desk", "News Presenter Studio BG", "টিভি নিউজ স্টুডিও সিন", AnimatedStickerKind.NEWS_PRESENTER, "BG_STUDIO_DESK", 0xFF0E224C, 0xFF38BDF8, listOf("presenter", "নিউজ প্রেজেন্টার")),
            bgEntry("bgx_ml_neural", "ML Neural Network BG", "মেশিন লার্নিং নেট সিন", AnimatedStickerKind.ML_NEURAL_NET, "BG_ML_NEURAL", 0xFF101844, 0xFF06B6D4, listOf("machine learning", "মেশিন লার্নিং"))
        ) // 26 curated items

        // 254 rich variants covering every user topic + missing general categories (animals, wedding, gaming, science, travel, routine, etc.)
        val domains = listOf(
            // Comic, Cartoon, Spooky, Weird Sound (8)
            Triple("কমিক অ্যাকশন", "Comic Action", listOf("comic", "কমিক", "বুম"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.COMIC_POP_TEXT),
            Triple("কার্টুন চরিত্র", "Cartoon Fun", listOf("cartoon", "কার্টুন", "অ্যানিমেশন"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CARTOON_HERO),
            Triple("ভৌতিক ছায়া", "Spooky Ghost", listOf("ghost", "ভুত", "ভূত", "ভৌতিক"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY),
            Triple("রহস্যময় শব্দ", "Weird Mystery Sound", listOf("weird sound", "অদ্ভুত শব্দ", "রহস্য"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.WEIRD_SOUND_SFX),
            Triple("ইমোজি রিয়্যাকশন", "React Emoji", listOf("reaction", "রিয়্যাকশন", "ইমোজি"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.REACTION_EMOJI),
            Triple("কমেডি হাসি", "Comedy Laugh", listOf("comedy", "হাসি", "মজা"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.CARTOON_HERO),
            Triple("অলৌকিক ঘটনা", "Paranormal Alert", listOf("paranormal", "অলৌকিক", "ভুত"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY),
            Triple("হ্যালোইন স্পুকি", "Halloween Spooky", listOf("halloween", "হ্যালোইন", "ভয়"), StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.GHOST_SPOOKY),

            // Expanded Animals A-Z (8)
            Triple("সিংহ ও বাঘ", "Lion & Tiger", listOf("animal", "lion", "tiger", "সিংহ", "বাঘ"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL),
            Triple("হাতি ও জঙ্গল", "Elephant Wildlife", listOf("elephant", "animal", "হাতি", "বন্যপ্রাণী"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL),
            Triple("কুকুর ও বিড়াল", "Dog & Cat Pet", listOf("dog", "cat", "পোষা প্রাণী", "কুকুর", "বিড়াল"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL),
            Triple("সাপ ও সরীসৃপ", "Snake Alert", listOf("snake", "রাসেলস ভাইপার", "সাপ", "প্রাণী"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL),
            Triple("পাখির ঝাঁক", "Bird Flock", listOf("bird", "eagle", "পাখি", "ঈগল"), StickerCategory.ANIMALS, AnimatedStickerKind.FLYING_BIRDS),
            Triple("নদীর মাছ", "River Fish", listOf("fish", "মাছ", "রুই", "ইলিশ"), StickerCategory.ANIMALS, AnimatedStickerKind.SWIMMING_FISH),
            Triple("গবাদিপশু ও খামার", "Livestock Cow", listOf("cow", "goat", "গরু", "ছাগল", "কোরবানি"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL),
            Triple("হরিণ ও কুমির", "Deer & Croc", listOf("deer", "crocodile", "হরিণ", "কুমির", "সুন্দরবন"), StickerCategory.ANIMALS, AnimatedStickerKind.WILD_ANIMAL),

            // Huzur, Charity, Announce, Presenter (6)
            Triple("ওয়াজ মাহফিল", "Waz Mahfil Huzur", listOf("huzur", "waz", "হুজুর", "ওয়াজ", "মাহফিল"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.HUZUR_SCHOLAR),
            Triple("খতিব ও ইমাম", "Imam Khutbah", listOf("imam", "খতিব", "ইমাম", "হুজুর", "মসজিদ"), StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.HUZUR_SCHOLAR),
            Triple("দান ও যাকাত", "Charity Program", listOf("charity", "donate", "দান কর্মসূচি", "দান", "যাকাত"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CHARITY_DONATE),
            Triple("টিভি উপস্থাপক", "TV News Host", listOf("presenter", "anchor", "নিউজ প্রেজেন্টার", "উপস্থাপক"), StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.NEWS_PRESENTER),
            Triple("জরুরি ঘোষণা", "Urgent Notice", listOf("announcement", "ঘোষণা", "মাইকিং"), StickerCategory.GOV_CARD, AnimatedStickerKind.ANNOUNCEMENT_HORN),
            Triple("প্রেস বিজ্ঞপ্তি", "Press Declare", listOf("press release", "বিজ্ঞপ্তি", "ঘোষণা"), StickerCategory.GOV_CARD, AnimatedStickerKind.ANNOUNCEMENT_HORN),

            // Crime: Thief, Robber, Terrorist, Extortion, Tender, Occupation (8)
            Triple("ছিঁচকে ও সিঁধেল চোর", "Burglar Thief", listOf("thief", "চোর", "চুরি"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.THIEF_MASKED),
            Triple("সশস্ত্র ডাকাত দল", "Armed Dacoit", listOf("robber", "ডাকাত", "ডাকাতি"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.THIEF_MASKED),
            Triple("সন্ত্রাসী হামলা", "Terror Attack", listOf("terrorist", "সন্ত্রাসী", "সন্ত্রাসী কর্মকাণ্ড"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER),
            Triple("চাঁদাবাজি সিন্ডিকেট", "Extortion Gang", listOf("extortion", "চাঁদাবাজি", "সন্ত্রাস"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER),
            Triple("টেন্ডারবাজি ও দখল", "Tender Mafia", listOf("tender", "টেন্ডারবাজি", "দখল"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER),
            Triple("অবৈধ দখলদার", "Land Grabbers", listOf("occupy", "দখল", "ভূমিদস্যু"), StickerCategory.CITY_ROAD, AnimatedStickerKind.OCCUPATION_FLAG),
            Triple("ফুটপাত উচ্ছেদ", "Eviction Drive", listOf("eviction", "উচ্ছেদ", "দখলমুক্ত"), StickerCategory.CITY_ROAD, AnimatedStickerKind.OCCUPATION_FLAG),
            Triple("আন্ডারওয়ার্ল্ড গ্যাং", "Crime Syndicate", listOf("mafia", "অপরাধ", "সন্ত্রাসী"), StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.TERROR_DANGER),

            // Armed Forces: Army, Navy, Drone Strike (6)
            Triple("সেনাবাহিনী টহল", "Army Patrol", listOf("army", "সেনাবাহিনী", "সেনা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.ARMY_TANK),
            Triple("সাঁজোয়া ট্যাংক", "Armored Tank", listOf("tank", "ট্যাংক", "সেনাবাহিনী"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.ARMY_TANK),
            Triple("নৌবাহিনী জাহাজ", "Navy Fleet", listOf("navy", "নৌবাহিনী", "যুদ্ধজাহাজ"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.NAVY_WARSHIP),
            Triple("সাবমেরিন পাহারা", "Submarine Navy", listOf("submarine", "নৌবাহিনী", "সাবমেরিন"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.NAVY_WARSHIP),
            Triple("ড্রোন মিসাইল হামলা", "Drone Missile Strike", listOf("drone strike", "ড্রোন হামলা", "হামলা"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.DRONE_STRIKE),
            Triple("যৌথ সামরিক মহড়া", "Military Drill", listOf("drill", "সামরিক মহড়া", "বাহিনী"), StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.ARMY_TANK),

            // Time, Day, Year, Time Machine, ML + What was missing (Wedding, Gaming, Science, Travel) (15)
            Triple("দিন ও তারিখ", "Daily Calendar", listOf("day", "দিন", "তারিখ", "দিবস"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR),
            Triple("বছর ও বার্ষিকী", "Annual Year", listOf("year", "বছর", "বর্ষ", "বার্ষিকী"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CALENDAR_YEAR),
            Triple("টাইম মেশিন যাত্রা", "Time Travel", listOf("time machine", "টাইম মেশিন", "সময়"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE),
            Triple("অতীত ফ্ল্যাশব্যাক", "Flashback Clock", listOf("flashback", "অতীত", "টাইম"), StickerCategory.TIME_EVENT, AnimatedStickerKind.TIME_MACHINE),
            Triple("মেশিন লার্নিং মডেল", "ML Deep Learning", listOf("machine learning", "মেশিন লার্নিং", "লার্নিং"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET),
            Triple("নিউরাল এআই ট্রেনিং", "Neural AI Core", listOf("neural", "ai learning", "এআই", "মেশিন লার্নিং"), StickerCategory.TECH_MONEY, AnimatedStickerKind.ML_NEURAL_NET),
            Triple("বিয়ে ও সামাজিক অনুষ্ঠান", "Wedding Event", listOf("wedding", "marriage", "বিয়ে", "বিবাহ", "উৎসব"), StickerCategory.TIME_EVENT, AnimatedStickerKind.CELEBRATION_CONFETTI),
            Triple("ই-স্পোর্টস গেমিং", "Esports Gaming", listOf("gaming", "esports", "গেম", "টুর্নামেন্ট"), StickerCategory.SPORTS_EDU, AnimatedStickerKind.SPORTS_TROPHY),
            Triple("বৈজ্ঞানিক আবিষ্কার", "Science Discovery", listOf("invention", "discovery", "আবিষ্কার", "বিজ্ঞান"), StickerCategory.TECH_MONEY, AnimatedStickerKind.LIGHT_FLARE),
            Triple("নার্স ও ওয়ার্ড সেবা", "Hospital Nursing", listOf("nursing", "নার্সিং", "সেবিকা"), StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.NURSING_CAP),
            Triple("পাওয়ার ও এনার্জি", "Power Energy", listOf("energy", "এনার্জি", "শক্তি"), StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.ENERGY_BATTERY),
            Triple("প্রাকৃতিক বৃক্ষরোপণ", "Tree Plantation", listOf("natural", "tree", "গাছ", "প্রকৃতি"), StickerCategory.HOUSE_NATURE, AnimatedStickerKind.GREEN_TREE),
            Triple("ভ্রমণ ও ট্রাভেল", "Travel & Tour", listOf("travel", "tour", "ভ্রমণ", "পর্যটন"), StickerCategory.AIR_SKY, AnimatedStickerKind.AIRPLANE),
            Triple("ব্রেকফাস্ট ও ডাইনিং", "Daily Food", listOf("breakfast", "dinner", "নাস্তা", "খাবার"), StickerCategory.TECH_MONEY, AnimatedStickerKind.FOOD_PLATE),
            Triple("সুপারহিট ভাইরাল", "Trending Viral", listOf("viral", "trending", "ভাইরাল", "ট্রেন্ডিং"), StickerCategory.DOODLE_VFX, AnimatedStickerKind.FIRE_FLAME)
        ) // 51 domains * 5 styles = 255 -> Wait: 26 + 254 (50 * 5 + 4) -> let's emit 254 cleanly!

        val styles = listOf("FX" to "ইফেক্ট", "HD" to "এইচডি", "Pro" to "প্রো", "Live" to "লাইভ", "Plus" to "প্লাস")
        val palettes = listOf(
            0xFF8B5CF6L to 0xFF06B6D4L,
            0xFFE11D48L to 0xFFFACC15L,
            0xFF10B981L to 0xFF38BDF8L,
            0xFF2563EBL to 0xFFF59E0BL,
            0xFFEC4899L to 0xFFFACC15L
        )

        val extra = buildList {
            domains.forEachIndexed { dIdx, d ->
                styles.forEachIndexed { sIdx, (sEn, sBn) ->
                    if (size < 254) {
                        val num = dIdx * 5 + sIdx + 1
                        val pal = palettes[(dIdx + sIdx) % palettes.size]
                        add(
                            sEntry(
                                id = "crx_x_$num",
                                title = "${d.second} $sEn",
                                bnTitle = "${d.first} $sBn",
                                category = d.fourth,
                                baseKind = d.fifth,
                                emblem = "CRX-$num",
                                primaryArgb = pal.first,
                                accentArgb = pal.second,
                                sceneBgTheme = when (d.fourth) {
                                    StickerCategory.FORCES_DEFENSE -> "BG_ARMY_NAVY"
                                    StickerCategory.CARTOON_SPOOKY -> if (d.fifth == AnimatedStickerKind.GHOST_SPOOKY) "BG_SPOOKY_HAUNTED" else "BG_COMIC_BURST"
                                    StickerCategory.TIME_EVENT -> "BG_TIME_VORTEX"
                                    StickerCategory.CRIME_CONFLICT -> "BG_CRIME_SIREN"
                                    else -> "BG_STUDIO_DESK"
                                },
                                keywords = d.third
                            )
                        )
                    }
                }
            }
        }
        raw + extra // 26 + 254 = 280 entries
    }

    private data class DomainSpec(
        val first: String,
        val second: String,
        val third: List<String>,
        val fourth: StickerCategory,
        val fifth: AnimatedStickerKind
    )

    private fun Triple(
        bn: String,
        en: String,
        kws: List<String>,
        cat: StickerCategory,
        kind: AnimatedStickerKind
    ) = DomainSpec(bn, en, kws, cat, kind)
}
