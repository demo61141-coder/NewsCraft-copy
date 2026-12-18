package com.example.model

/**
 * Documentary Video Material & Resources Atlas — Part 1:
 * - 12 Animated Documentary Scene Backdrops (`BG_DOC_*`)
 * - Documentary Production & Editorial Materials (Chapter Slates, Redacted Dossiers, Archival Clippings, Era Stamps)
 * - Subjects A through M (Archaeology, Biography, Climate, Deep Ocean, Economy, Food/Agri, Geopolitics, History, Inventions, Justice, Knowledge, Language, Medicine)
 */
object StickerCatalogPart91 {

    internal data class DocSubjectSpec(
        val letter: String,
        val slug: String,
        val kind: AnimatedStickerKind,
        val bgTheme: String,
        val primaryArgb: Long,
        val accentArgb: Long,
        val motion: StickerMotion,
        val topics: List<Triple<String, String, List<String>>>
    )

    internal data class DocMaterialVariant(
        val code: String,
        val enSuffix: String,
        val bnSuffix: String,
        val motion: StickerMotion,
        val extraKeywords: List<String>
    )

    internal val docStyleVariants: List<DocMaterialVariant> = listOf(
        DocMaterialVariant("scene", "Documentary Scene", "ডকুমেন্টারি দৃশ্য", StickerMotion.FLOAT, listOf("documentary", "ডকুমেন্টারি")),
        DocMaterialVariant("archive", "Archival Reel", "আর্কাইভ রিল", StickerMotion.GLIDE_RISE, listOf("archival", "archive", "আর্কাইভ")),
        DocMaterialVariant("timeline", "Timeline Analysis", "টাইমলাইন বিশ্লেষণ", StickerMotion.POP_SPRING, listOf("timeline", "chronology", "সময়রেখা")),
        DocMaterialVariant("dossier", "Case Study Card", "কেস স্টাডি কার্ড", StickerMotion.PULSE, listOf("case study", "dossier", "কেস স্টাডি")),
        DocMaterialVariant("infographic", "Data Infographic", "তথ্যচিত্র চার্ট", StickerMotion.POP_SPRING, listOf("infographic", "fact chart", "তথ্যচিত্র")),
        DocMaterialVariant("explainer", "Deep Dive Explainer", "ডিপ ডাইভ ব্যাখ্যা", StickerMotion.FLOAT, listOf("explainer", "deep dive", "বিশ্লেষণ")),
        DocMaterialVariant("cinema", "Cinema B-Roll Motion", "সিনেমা বি-রোল", StickerMotion.ZOOM_SLAM, listOf("b-roll", "cinematic", "বি-রোল")),
        DocMaterialVariant("chapter", "Episode Feature", "এপিসোড ফিচার", StickerMotion.GLIDE_RISE, listOf("episode", "feature", "পর্ব"))
    )

    internal fun buildSubjectEntries(specs: List<DocSubjectSpec>): List<StickerCatalogEntry> {
        val out = ArrayList<StickerCatalogEntry>(specs.size * 12 * docStyleVariants.size)
        for (spec in specs) {
            for ((topicIdx, topic) in spec.topics.withIndex()) {
                val (enTitle, bnTitle, topicKw) = topic
                for (variant in docStyleVariants) {
                    val id = "doc_az_${spec.letter.lowercase()}_${spec.slug}_${topicIdx + 1}_${variant.code}"
                    out.add(
                        StickerCatalogEntry(
                            id = id,
                            title = "${spec.letter} • $enTitle — ${variant.enSuffix}",
                            bnTitle = "${spec.letter} • $bnTitle (${variant.bnSuffix})",
                            category = StickerCategory.DOC_A_TO_Z,
                            baseKind = spec.kind,
                            badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                            emblem = spec.letter,
                            primaryArgb = spec.primaryArgb,
                            accentArgb = spec.accentArgb,
                            motion = variant.motion,
                            sceneBgTheme = spec.bgTheme,
                            keywords = (topicKw + variant.extraKeywords + listOf(
                                "doc ${spec.letter.lowercase()}",
                                "documentary ${spec.slug}",
                                enTitle.lowercase()
                            )).distinct()
                        )
                    )
                }
            }
        }
        return out
    }

    private val subjectsAToM: List<DocSubjectSpec> = listOf(
        DocSubjectSpec(
            letter = "A", slug = "archaeology", kind = AnimatedStickerKind.DOC_AZ_ARCHAEOLOGY,
            bgTheme = "BG_DOC_ANCIENT_PARCHMENT", primaryArgb = 0xFFF5B95CL, accentArgb = 0xFFD97706L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Pyramids of Giza", "গিজার পিরামিড ও ফারাও", listOf("pyramid", "giza", "pharaoh", "egypt", "পিরামিড", "ফারাও", "মিশর")),
                Triple("Indus Valley Harappa", "সিন্ধু সভ্যতা ও মহেঞ্জোদারো", listOf("indus valley", "harappa", "mohenjo daro", "সিন্ধু সভ্যতা", "মহেঞ্জোদারো", "হরপ্পা")),
                Triple("Mesopotamia & Babylon", "মেসোপটেমিয়া ও ব্যাবিলন", listOf("mesopotamia", "babylon", "sumerian", "মেসোপটেমিয়া", "ব্যাবিলন", "সুমেরীয়")),
                Triple("Machu Picchu & Inca", "মাচু পিচু ও ইনকা সভ্যতা", listOf("machu picchu", "inca", "andes", "মাচু পিচু", "ইনকা সভ্যতা")),
                Triple("Mayan Ruins & Calendar", "মায়া সভ্যতা ও পিরামিড", listOf("mayan", "maya ruins", "chichen itza", "মায়া সভ্যতা", "মায়ান")),
                Triple("Petra Rose City", "পেত্রা প্রাচীন পাথুরে শহর", listOf("petra", "jordan ruins", "nabataean", "পেত্রা", "প্রাচীন শহর")),
                Triple("Angkor Wat Ruins", "অ্যাংকর ভাট প্রত্নস্থল", listOf("angkor wat", "khmer", "অ্যাংকর ভাট", "প্রাচীন মন্দির")),
                Triple("Pompeii Ash Excavation", "পম্পেই ধ্বংসাবশেষ খনন", listOf("pompeii", "ash ruins", "excavation", "পম্পেই", "খননকাজ")),
                Triple("Mahasthangarh & Paharpur", "মহাস্থানগড় ও পাহাড়পুর বৌদ্ধবিহার", listOf("mahasthangarh", "paharpur", "wari bateshwar", "মহাস্থানগড়", "পাহাড়পুর", "উয়ারী বটেশ্বর")),
                Triple("Tutankhamun Golden Tomb", "তুতেনখামেনের সমাধি ও মমি", listOf("tutankhamun", "mummy", "tomb", "তুতেনখামেন", "মমি", "সমাধি")),
                Triple("Stonehenge Megalith", "স্টোনহেঞ্জ রহস্যময় পাথর", listOf("stonehenge", "megalith", "স্টোনহেঞ্জ", "প্রাগৈতিহাসিক পাথর")),
                Triple("Terracotta Army Dig", "টেরাকোটা আর্মি প্রত্নখনন", listOf("terracotta army", "qin shi huang", "টেরাকোটা আর্মি", "প্রত্নতত্ত্ব"))
            )
        ),
        DocSubjectSpec(
            letter = "B", slug = "biography", kind = AnimatedStickerKind.DOC_AZ_BIOGRAPHY,
            bgTheme = "BG_DOC_ARCHIVE_SEPIA", primaryArgb = 0xFFE2B16DL, accentArgb = 0xFFF59E0BL,
            motion = StickerMotion.POP_SPRING,
            topics = listOf(
                Triple("Albert Einstein Biography", "আলবার্ট আইনস্টাইনের জীবনী", listOf("einstein", "albert einstein", "আইনস্টাইন", "জীবনী")),
                Triple("Nikola Tesla Life Story", "নিকোলা টেসলার অজানা জীবন", listOf("nikola tesla", "tesla biography", "নিকোলা টেসলা", "আবিষ্কারক")),
                Triple("Marie Curie Pioneer", "মেরি কুরি ও নোবেল ইতিহাস", listOf("marie curie", "nobel", "মেরি কুরি", "বিজ্ঞানী জীবনী")),
                Triple("Ibn Sina Medical Genius", "ইবনে সিনার জীবন ও চিকিৎসা", listOf("ibn sina", "avicenna", "ইবনে সিনা", "মুসলিম বিজ্ঞানী")),
                Triple("Al-Khwarizmi & Algebra", "আল-খোয়ারিজমি ও বীজগণিত", listOf("khwarizmi", "algebra", "algorithm", "আল খোয়ারিজমি", "অ্যালগরিদম")),
                Triple("Leonardo da Vinci Mind", "লিওনার্দো দা ভিঞ্চি প্রতিভা", listOf("leonardo da vinci", "renaissance", "দা ভিঞ্চি", "রেনেসাঁ")),
                Triple("Alan Turing Codebreaker", "অ্যালান টিউরিং ও এনিগমা", listOf("alan turing", "enigma", "অ্যালান টিউরিং", "কম্পিউটার জনক")),
                Triple("Nelson Mandela Legacy", "নেলসন ম্যান্ডেলার সংগ্রাম", listOf("nelson mandela", "apartheid", "নেলসন ম্যান্ডেলা", "স্বাধীনতা সংগ্রাম")),
                Triple("Rabindranath Tagore Era", "রবীন্দ্রনাথ ঠাকুরের জীবনকথা", listOf("rabindranath tagore", "gitanjali", "রবীন্দ্রনাথ ঠাকুর", "সাহিত্যিক জীবনী")),
                Triple("Kazi Nazrul Islam Rebel", "কাজী নজরুল ইসলামের জীবনী", listOf("kazi nazrul", "rebel poet", "কাজী নজরুল ইসলাম", "বিদ্রোহী কবি")),
                Triple("Jagadish Chandra Bose", "জগদীশ চন্দ্র বসু ও বেতার", listOf("jagadish chandra bose", "radio pioneer", "জগদীশ চন্দ্র বসু")),
                Triple("Historical Leader Profile", "ঐতিহাসিক ব্যক্তিত্ব ও প্রোফাইল", listOf("historical figure", "autobiography", "biography", "মনিষী", "কিংবদন্তি"))
            )
        ),
        DocSubjectSpec(
            letter = "C", slug = "climate", kind = AnimatedStickerKind.DOC_AZ_CLIMATE_WILDLIFE,
            bgTheme = "BG_DOC_CLIMATE_EARTH", primaryArgb = 0xFF34D399L, accentArgb = 0xFFF97316L,
            motion = StickerMotion.PULSE,
            topics = listOf(
                Triple("Global Warming Anomaly", "বৈশ্বিক উষ্ণতা ও তাপমাত্রা বৃদ্ধি", listOf("global warming", "climate change", "temperature", "বৈশ্বিক উষ্ণতা", "জলবায়ু পরিবর্তন")),
                Triple("Arctic Glacier Meltdown", "মেরু অঞ্চলের হিমবাহ গলন", listOf("glacier melt", "arctic ice", "antarctica", "হিমবাহ গলন", "অ্যান্টার্কটিকা", "মেরু বরফ")),
                Triple("Amazon Rainforest Lungs", "আমাজন রেইনফরেস্ট ও বন উজাড়", listOf("amazon rainforest", "deforestation", "আমাজন জঙ্গল", "বন উজাড়")),
                Triple("Sundarbans Mangrove Shield", "সুন্দরবন ম্যানগ্রোভ ও বাস্তুতন্ত্র", listOf("sundarbans", "mangrove", "royal bengal", "সুন্দরবন", "ম্যানগ্রোভ", "রয়েল বেঙ্গল")),
                Triple("Rising Sea Level Coastal", "সমুদ্রপৃষ্ঠের উচ্চতা বৃদ্ধি", listOf("sea level rise", "coastal erosion", "সমুদ্রপৃষ্ঠ বৃদ্ধি", "উপকূলীয় ঝুঁকি")),
                Triple("Carbon Emissions Tracker", "কার্বন নিঃসরণ ও গ্রিনহাউস গ্যাস", listOf("carbon emissions", "co2", "greenhouse gas", "কার্বন নিঃসরণ", "গ্রিনহাউস")),
                Triple("Coral Reef Bleaching", "প্রবাল প্রাচীর ও সামুদ্রিক সংকট", listOf("coral bleaching", "great barrier reef", "প্রবাল প্রাচীর")),
                Triple("Endangered Wildlife Watch", "বিপন্ন বন্যপ্রাণী সংরক্ষণ", listOf("endangered species", "wildlife conservation", "বিপন্ন প্রাণী", "বন্যপ্রাণী সংরক্ষণ")),
                Triple("Sahara Desertification", "মরুকরণ ও সাহারা সম্প্রসারণ", listOf("desertification", "sahara", "drought", "মরুকরণ", "সাহারা মরুভূমি")),
                Triple("Wildfire & Megafire Season", "দাবানল ও বনভূমি ধ্বংস", listOf("wildfire", "forest fire", "দাবানল", "বনাগ্নি")),
                Triple("Plastic Pollution Crisis", "প্লাস্টিক ও মাইক্রোপ্লাস্টিক দূষণ", listOf("plastic pollution", "microplastic", "প্লাস্টিক দূষণ", "মাইক্রোপ্লাস্টিক")),
                Triple("Ozone Layer Recovery", "ওজোন স্তর রক্ষা ও পরিবেশ চুক্তি", listOf("ozone layer", "paris agreement", "ওজোন স্তর", "পরিবেশ সুরক্ষা"))
            )
        ),
        DocSubjectSpec(
            letter = "D", slug = "deep_ocean", kind = AnimatedStickerKind.DOC_AZ_DEEP_OCEAN,
            bgTheme = "BG_DOC_OCEAN_SONAR", primaryArgb = 0xFF22D3EEL, accentArgb = 0xFF0EA5E9L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Mariana Trench Abyss", "মারিয়ানা ট্রেঞ্চ গভীরতম খাত", listOf("mariana trench", "challenger deep", "মারিয়ানা ট্রেঞ্চ", "গভীরতম সমুদ্র")),
                Triple("Deep Sea Bioluminescence", "গভীর সমুদ্রের আলোকিত প্রাণী", listOf("bioluminescence", "anglerfish", "deep sea creature", "গভীর সমুদ্রের প্রাণী")),
                Triple("Titanic Shipwreck Sonar", "টাইটানিক ধ্বংসাবশেষ ও সোনার", listOf("titanic wreck", "shipwreck", "টাইটানিক", "জাহাজডুবি")),
                Triple("Submarine Abyssal Dive", "সাবমেরিন ও ডুবোজাহাজ অভিযান", listOf("submarine", "bathysphere", "submersible", "সাবমেরিন", "ডুবোজাহাজ")),
                Triple("Hydrothermal Black Smokers", "সমুদ্রতলের আগ্নেয়গিরি ও ভেন্ট", listOf("hydrothermal vent", "ocean floor", "সমুদ্রতল")),
                Triple("Blue Whale Migration", "নীল তিমি ও মহাসাগরীয় যাত্রা", listOf("blue whale", "whale migration", "নীল তিমি", "মহাসাগর")),
                Triple("Great White Shark Habitat", "হাঙ্গর ও সমুদ্রের খাদ্যশৃঙ্খল", listOf("great white shark", "ocean predator", "হাঙ্গর", "সামুদ্রিক প্রাণী")),
                Triple("Undersea Fiber Cables", "সমুদ্রতলের সাবমেরিন ইন্টারনেট কেবল", listOf("submarine cable", "undersea fiber", "সাবমেরিন কেবল")),
                Triple("Ocean Current & Gulf Stream", "মহাসাগরীয় স্রোত ও গালফ স্ট্রিম", listOf("ocean current", "gulf stream", "সমুদ্রস্রোত")),
                Triple("Bay of Bengal Marine Bed", "বঙ্গোপসাগরের তলদেশ ও সম্পদ", listOf("bay of bengal", "blue economy", "বঙ্গোপসাগর", "ব্লু ইকোনমি")),
                Triple("Sunken Ancient Harbor", "ডুবে যাওয়া প্রাচীন বন্দর নগরী", listOf("sunken city", "underwater archaeology", "ডুবে যাওয়া শহর")),
                Triple("Abyssal Pressure Science", "সমুদ্রের অতল চাপ ও বিজ্ঞান", listOf("abyssal zone", "midnight zone", "sonar mapping", "সোনার ম্যাপ"))
            )
        ),
        DocSubjectSpec(
            letter = "E", slug = "economy", kind = AnimatedStickerKind.DOC_AZ_ECONOMY_TRADE,
            bgTheme = "BG_DOC_ECON_TERMINAL", primaryArgb = 0xFFFACC15L, accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.GLIDE_RISE,
            topics = listOf(
                Triple("Great Depression 1929", "১৯২৯ সালের মহামন্দা ইতিহাস", listOf("great depression", "1929 crash", "মহামন্দা", "অর্থনৈতিক ধস")),
                Triple("2008 Financial Meltdown", "২০০৮ বিশ্ব অর্থনৈতিক সংকট", listOf("2008 crisis", "lehman brothers", "recession", "বিশ্ব মন্দা", "ব্যাংক ধস")),
                Triple("Gold Standard & Bretton Woods", "স্বর্ণমান ও ব্রেটন উডস চুক্তি", listOf("gold standard", "bretton woods", "স্বর্ণমান", "ডলার ইতিহাস")),
                Triple("Silk Road Trade Empire", "সিল্ক রোড ও প্রাচীন বাণিজ্য পথ", listOf("silk road", "ancient trade", "সিল্ক রোড", "বাণিজ্য পথ")),
                Triple("Hyperinflation Case Studies", "অতি-মূল্যস্ফীতি ও মুদ্রা ধস", listOf("hyperinflation", "currency collapse", "অতি মূল্যস্ফীতি", "মুদ্রা ধস")),
                Triple("Global Supply Chain Map", "বৈশ্বিক সাপ্লাই চেইন ও কন্টেইনার", listOf("supply chain", "container shipping", "সাপ্লাই চেইন", "জাহাজ বাণিজ্য")),
                Triple("Petrodollar & OPEC Oil", "পেট্রোডলার ও ওপেক তেল অর্থনীতি", listOf("petrodollar", "opec", "crude oil", "পেট্রোডলার", "জ্বালানি তেল")),
                Triple("Central Banks & Reserve", "কেন্দ্রীয় ব্যাংক ও স্বর্ণ রিজার্ভ", listOf("central bank", "gold reserve", "federal reserve", "স্বর্ণ রিজার্ভ")),
                Triple("Cryptocurrency & Blockchain", "ক্রিপ্টোকারেন্সি ও বিটকয়েন উত্থান", listOf("bitcoin", "cryptocurrency", "blockchain", "বিটকয়েন", "ক্রিপ্টো")),
                Triple("East India Company Trade", "ইস্ট ইন্ডিয়া কোম্পানির অর্থনীতি", listOf("east india company", "colonial trade", "ইস্ট ইন্ডিয়া কোম্পানি")),
                Triple("Wealth Inequality Gap", "বৈশ্বিক সম্পদ বৈষম্য ও জিডিপি", listOf("wealth gap", "gdp ranking", "billionaires", "সম্পদ বৈষম্য", "জিডিপি")),
                Triple("Semiconductor Trade War", "সেমিকন্ডাক্টর ও চিপ অর্থনীতি", listOf("chip war", "tsmc", "semiconductor trade", "চিপ যুদ্ধ", "সেমিকন্ডাক্টর"))
            )
        ),
        DocSubjectSpec(
            letter = "F", slug = "food_agri", kind = AnimatedStickerKind.DOC_AZ_FOOD_AGRI,
            bgTheme = "BG_DOC_NATURE_BIOME", primaryArgb = 0xFFA3E635L, accentArgb = 0xFFFACC15L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Agricultural Revolution", "কৃষি বিপ্লব ও মানব বসতি", listOf("agricultural revolution", "neolithic farming", "কৃষি বিপ্লব")),
                Triple("Green Revolution Grain Boom", "সবুজ বিপ্লব ও উচ্চফলনশীল শস্য", listOf("green revolution", "norman borlaug", "সবুজ বিপ্লব")),
                Triple("Spice Trade History", "মসলা বাণিজ্যের বিশ্ব ইতিহাস", listOf("spice trade", "pepper history", "মসলা বাণিজ্য")),
                Triple("Coffee & Tea Global Journey", "চা ও কফির বিশ্বযাত্রা", listOf("tea history", "coffee trade", "চা ইতিহাস", "কফি ইতিহাস")),
                Triple("Bengal Famine 1943 Archive", "১৯৪৩-এর মন্বন্তর ও দুর্ভিক্ষ", listOf("bengal famine", "1943 famine", "মন্বন্তর", "দুর্ভিক্ষ ইতিহাস")),
                Triple("Vertical Farming Future", "ভার্টিকেল ফার্মিং ও আধুনিক কৃষি", listOf("vertical farming", "hydroponics", "আধুনিক কৃষি", "হাইড্রোপনিক্স")),
                Triple("Svalbard Global Seed Vault", "স্বালবার্ড বিশ্ব বীজ ভাণ্ডার", listOf("seed vault", "svalbard", "doomsday vault", "বীজ ভাণ্ডার")),
                Triple("Honeybee Pollination Crisis", "মৌমাছি ও পরাগায়ন সংকট", listOf("honeybee", "pollination", "মৌমাছি", "পরাগায়ন")),
                Triple("Ultra-Processed Food Study", "প্রক্রিয়াজাত খাবার ও স্বাস্থ্য", listOf("processed food", "nutrition study", "প্রক্রিয়াজাত খাবার")),
                Triple("Global Wheat & Rice Belts", "বিশ্বের ধান ও গম উৎপাদন অঞ্চল", listOf("wheat belt", "rice harvest", "food security", "খাদ্য নিরাপত্তা"))
            )
        ),
        DocSubjectSpec(
            letter = "G", slug = "geopolitics", kind = AnimatedStickerKind.DOC_AZ_GEOPOLITICS_MAP,
            bgTheme = "BG_DOC_WAR_STRATEGIC", primaryArgb = 0xFFF87171L, accentArgb = 0xFF60A5FAL,
            motion = StickerMotion.PULSE,
            topics = listOf(
                Triple("Cold War Superpowers", "স্নায়ুযুদ্ধ ও দুই পরাশক্তি", listOf("cold war", "soviet union", "nato", "স্নায়ুযুদ্ধ", "সোভিয়েত ইউনিয়ন")),
                Triple("Suez Canal Choke Point", "সুয়েজ খাল ও বিশ্ব নৌপথ", listOf("suez canal", "red sea", "choke point", "সুয়েজ খাল", "লোহিত সাগর")),
                Triple("Strait of Hormuz & Malacca", "হরমুজ ও মালাক্কা প্রণালী", listOf("strait of hormuz", "malacca strait", "হরমুজ প্রণালী", "মালাক্কা প্রণালী")),
                Triple("Panama Canal Engineering", "পানামা খাল ও ভূকৌশল", listOf("panama canal", "পানামা খাল")),
                Triple("United Nations & Veto Power", "জাতিসংঘ ও ভেটো ক্ষমতার রাজনীতি", listOf("united nations", "veto power", "security council", "জাতিসংঘ", "ভেটো ক্ষমতা")),
                Triple("Berlin Wall Fall 1989", "বার্লিন প্রাচীর পতন ইতিহাস", listOf("berlin wall", "1989", "বার্লিন প্রাচীর")),
                Triple("South China Sea Corridors", "দক্ষিণ চীন সাগর ভূরাজনীতি", listOf("south china sea", "indo pacific", "দক্ষিণ চীন সাগর")),
                Triple("Arctic Geopolitical Race", "আর্কটিক অঞ্চল ও নতুন নৌপথ", listOf("arctic geopolitics", "northern sea route", "আর্কটিক")),
                Triple("Belt & Road Initiative Map", "বেল্ট অ্যান্ড রোড করিডোর", listOf("belt and road", "bri", "বেল্ট অ্যান্ড রোড")),
                Triple("Diplomatic Treaties Archive", "ঐতিহাসিক চুক্তি ও সীমান্তরেখা", listOf("treaty", "border line", "diplomacy", "কূটনৈতিক চুক্তি", "সীমান্তরেখা"))
            )
        ),
        DocSubjectSpec(
            letter = "H", slug = "history", kind = AnimatedStickerKind.DOC_AZ_HISTORY_TIMELINE,
            bgTheme = "BG_DOC_ARCHIVE_SEPIA", primaryArgb = 0xFFF59E0BL, accentArgb = 0xFFFEF08AL,
            motion = StickerMotion.GLIDE_RISE,
            topics = listOf(
                Triple("Roman Empire Rise & Fall", "রোমান সাম্রাজ্যের উত্থান ও পতন", listOf("roman empire", "julius caesar", "রোমান সাম্রাজ্য")),
                Triple("Ottoman Empire 600 Years", "উসমানীয় সাম্রাজ্যের ৬০০ বছর", listOf("ottoman empire", "constantinople", "উসমানীয় সাম্রাজ্য", "কনস্টান্টিনোপল")),
                Triple("Mughal Empire & Bengal", "মোগল সাম্রাজ্য ও সুবাহ বাংলা", listOf("mughal empire", "akbar", "subah bangla", "মোগল সাম্রাজ্য", "সুবাহ বাংলা")),
                Triple("Mongol Empire Conquests", "মঙ্গোল সাম্রাজ্য ও চেঙ্গিস খান", listOf("mongol empire", "genghis khan", "মঙ্গোল সাম্রাজ্য", "চেঙ্গিস খান")),
                Triple("World War I Trenches", "প্রথম বিশ্বযুদ্ধের ইতিহাস", listOf("world war 1", "ww1", "প্রথম বিশ্বযুদ্ধ")),
                Triple("World War II Turning Points", "দ্বিতীয় বিশ্বযুদ্ধের মোড় ঘোরানো অধ্যায়", listOf("world war 2", "ww2", "normandy", "দ্বিতীয় বিশ্বযুদ্ধ")),
                Triple("1971 Liberation War History", "১৯৭১ মুক্তিযুদ্ধের ইতিহাস", listOf("1971", "liberation war", "মুক্তিযুদ্ধ", "১৯৭১ ইতিহাস")),
                Triple("1952 Language Movement", "১৯৫২ ভাষা আন্দোলনের অধ্যায়", listOf("1952", "language movement", "ভাষা আন্দোলন", "একুশে ফেব্রুয়ারি")),
                Triple("French Revolution 1789", "ফরাসি বিপ্লব ও বাস্তিল দুর্গ", listOf("french revolution", "bastille", "ফরাসি বিপ্লব")),
                Triple("Industrial Revolution Era", "শিল্পবিপ্লব ও আধুনিক যুগের সূচনা", listOf("industrial revolution", "steam engine", "শিল্পবিপ্লব")),
                Triple("Abbasid Golden Age Baghdad", "আব্বাসীয় খিলাফত ও বাগদাদ", listOf("abbasid", "house of wisdom", "বাগদাদ", "আব্বাসীয়")),
                Triple("Colonial Partition 1947", "১৯৪৭ দেশভাগ ও উপমহাদেশ", listOf("1947 partition", "british raj", "দেশভাগ", "১৯৪৭"))
            )
        ),
        DocSubjectSpec(
            letter = "I", slug = "inventions", kind = AnimatedStickerKind.DOC_AZ_INVENTION_BLUEPRINT,
            bgTheme = "BG_DOC_BLUEPRINT_TECH", primaryArgb = 0xFF60A5FAL, accentArgb = 0xFFFACC15L,
            motion = StickerMotion.POP_SPRING,
            topics = listOf(
                Triple("Printing Press Gutenberg", "ছাপাখানা আবিষ্কার ও জ্ঞান বিপ্লব", listOf("printing press", "gutenberg", "ছাপাখানা আবিষ্কার")),
                Triple("Electricity AC vs DC War", "বিদ্যুৎ আবিষ্কার ও এসি-ডিসি যুদ্ধ", listOf("electricity", "ac dc", "edison tesla", "বিদ্যুৎ আবিষ্কার")),
                Triple("Wright Brothers First Flight", "রাইট ব্রাদার্স ও বিমান আবিষ্কার", listOf("wright brothers", "first flight", "বিমান আবিষ্কার")),
                Triple("Telephone & Telegraph Wire", "টেলিফোন ও টেলিগ্রাফ ইতিহাস", listOf("telephone", "alexander bell", "টেলিফোন আবিষ্কার")),
                Triple("Steam Engine & Railways", "বাষ্পীয় ইঞ্জিন ও রেলপথ", listOf("steam engine", "james watt", "বাষ্পীয় ইঞ্জিন")),
                Triple("Burj Khalifa Megastructure", "বুর্জ খলিফা প্রকৌশল বিস্ময়", listOf("burj khalifa", "megastructure", "বুর্জ খলিফা", "মেগাস্ট্রাকচার")),
                Triple("Padma Bridge Engineering", "পদ্মা সেতু প্রকৌশল ও পাইলিং", listOf("padma bridge", "bridge engineering", "পদ্মা সেতু", "সেতু প্রকৌশল")),
                Triple("Transistor & Silicon Age", "ট্রানজিস্টর ও সিলিকন যুগ", listOf("transistor", "bell labs", "ট্রানজিস্টর")),
                Triple("Camera & Cinema Projector", "ক্যামেরা ও চলচ্চিত্রের জন্ম", listOf("cinema invention", "lumiere", "ক্যামেরা আবিষ্কার")),
                Triple("Patent Blueprint Schematic", "আবিষ্কারের পেটেন্ট ও ব্লুপ্রিন্ট", listOf("patent", "blueprint", "engineering schematic", "ব্লুপ্রিন্ট", "প্রকৌশল"))
            )
        ),
        DocSubjectSpec(
            letter = "J", slug = "justice", kind = AnimatedStickerKind.DOC_AZ_JUSTICE_LAW,
            bgTheme = "BG_DOC_ARCHIVE_SEPIA", primaryArgb = 0xFFFBBF24L, accentArgb = 0xFF94A3B8L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Magna Carta 1215 Charter", "ম্যাগনা কার্টা ও আইনের শাসন", listOf("magna carta", "rule of law", "ম্যাগনা কার্টা")),
                Triple("International Court ICJ", "আন্তর্জাতিক বিচার আদালত", listOf("icj", "hague court", "international court", "আন্তর্জাতিক আদালত")),
                Triple("Geneva Conventions Law", "জেনেভা কনভেনশন ও যুদ্ধ আইন", listOf("geneva convention", "war law", "জেনেভা কনভেনশন")),
                Triple("Universal Human Rights 1948", "মানবাধিকার সনদ ও ইতিহাস", listOf("human rights", "udhr", "মানবাধিকার")),
                Triple("Nuremberg Historic Trials", "নুরেমবার্গ বিচার ও ইতিহাস", listOf("nuremberg trials", "war tribunal", "নুরেমবার্গ বিচার")),
                Triple("Constitutional Democracy", "সংবিধান ও গণতান্ত্রিক অধিকার", listOf("constitution", "democracy", "সংবিধান", "গণতন্ত্র")),
                Triple("Hammurabi Ancient Code", "হামুরাবির প্রাচীন আইন সংহিতা", listOf("hammurabi", "ancient law", "হামুরাবি আইন")),
                Triple("Civil Rights Landmark", "নাগরিক অধিকার আন্দোলন", listOf("civil rights", "martin luther king", "নাগরিক অধিকার"))
            )
        ),
        DocSubjectSpec(
            letter = "K", slug = "knowledge", kind = AnimatedStickerKind.DOC_AZ_KNOWLEDGE_PHILOSOPHY,
            bgTheme = "BG_DOC_ANCIENT_PARCHMENT", primaryArgb = 0xFFC4B5FDL, accentArgb = 0xFFFACC15L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Library of Alexandria", "আলেকজান্দ্রিয়ার প্রাচীন লাইব্রেরি", listOf("library of alexandria", "lost scrolls", "আলেকজান্দ্রিয়া লাইব্রেরি")),
                Triple("Greek Philosophy Socrates", "সক্রেটিস, প্লেটো ও অ্যারিস্টটল", listOf("socrates", "plato", "aristotle", "philosophy", "সক্রেটিস", "প্লেটো", "অ্যারিস্টটল")),
                Triple("Stoicism Marcus Aurelius", "স্টোয়িসিজম ও জীবন দর্শন", listOf("stoicism", "marcus aurelius", "seneca", "স্টোয়িসিজম", "জীবন দর্শন")),
                Triple("House of Wisdom Baghdad", "বাইতুল হিকমাহ ও জ্ঞানচর্চা", listOf("house of wisdom", "bayt al hikma", "বাইতুল হিকমাহ")),
                Triple("Nalanda Ancient University", "নালন্দা ও প্রাচীন বিশ্ববিদ্যালয়", listOf("nalanda", "ancient university", "নালন্দা")),
                Triple("Scientific Method Birth", "বৈজ্ঞানিক পদ্ধতি ও যুক্তিবাদ", listOf("scientific method", "empiricism", "বৈজ্ঞানিক পদ্ধতি")),
                Triple("World Classic Literature", "বিশ্বসাহিত্য ও অমর পাণ্ডুলিপি", listOf("manuscript", "classic literature", "পাণ্ডুলিপি", "সাহিত্য ইতিহাস")),
                Triple("Paradoxes & Logic Puzzles", "যুক্তিবিদ্যা ও দার্শনিক প্যারাডক্স", listOf("paradox", "philosophy logic", "প্যারাডক্স", "যুক্তিবিদ্যা"))
            )
        ),
        DocSubjectSpec(
            letter = "L", slug = "language", kind = AnimatedStickerKind.DOC_AZ_LANGUAGE_HERITAGE,
            bgTheme = "BG_DOC_ANCIENT_PARCHMENT", primaryArgb = 0xFFFB923CL, accentArgb = 0xFFFDE68AL,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Rosetta Stone Deciphered", "রোসেটা স্টোন ও হায়ারোগ্লিফ", listOf("rosetta stone", "hieroglyphs", "রোসেটা স্টোন", "হায়ারোগ্লিফ")),
                Triple("Sumerian Cuneiform Script", "কিউনিফর্ম ও প্রথম লেখার ইতিহাস", listOf("cuneiform", "first writing", "কিউনিফর্ম", "প্রাচীন লিপি")),
                Triple("Bengali Script Evolution", "বাংলা ভাষা ও লিপির বিবর্তন", listOf("bengali language history", "charyapada", "বাংলা ভাষার ইতিহাস", "চর্যাপদ")),
                Triple("UNESCO World Heritage", "ইউনেস্কো বিশ্ব ঐতিহ্যবাহী স্থান", listOf("unesco", "world heritage", "ইউনেস্কো", "বিশ্ব ঐতিহ্য")),
                Triple("Endangered Languages Map", "বিলুপ্তপ্রায় ভাষা ও সংস্কৃতি", listOf("endangered language", "linguistics", "ভাষাতত্ত্ব", "বিলুপ্ত ভাষা")),
                Triple("Brahmi & Sanskrit Scripts", "ব্রাহ্মী লিপি ও প্রাচীন বর্ণমালা", listOf("brahmi script", "alphabet origin", "ব্রাহ্মী লিপি", "বর্ণমালা")),
                Triple("Calligraphy Art Heritage", "ক্যালিগ্রাফি ও হস্তশিল্প ঐতিহ্য", listOf("calligraphy", "cultural heritage", "ক্যালিগ্রাফি", "সাংস্কৃতিক ঐতিহ্য")),
                Triple("Silk Road Cultural Fusion", "সিল্ক রোডের ভাষা ও সংস্কৃতি", listOf("cultural exchange", "folklore", "সংস্কৃতি বিনিময়"))
            )
        ),
        DocSubjectSpec(
            letter = "M", slug = "medicine", kind = AnimatedStickerKind.DOC_AZ_MEDICINE_ANATOMY,
            bgTheme = "BG_DOC_SCIENCE_LAB", primaryArgb = 0xFF2DD4BFL, accentArgb = 0xFFF43F5EL,
            motion = StickerMotion.PULSE,
            topics = listOf(
                Triple("DNA Double Helix Discovery", "ডিএনএ ডাবল হেলিক্স ও জিনতত্ত্ব", listOf("dna", "genetics", "double helix", "ডিএনএ", "জেনেটিক্স")),
                Triple("CRISPR Gene Editing", "ক্রিসপার জিন এডিটিং বিপ্লব", listOf("crispr", "gene editing", "জিন এডিটিং")),
                Triple("Black Death Plague History", "ব্ল্যাক ডেথ ও প্লেগ মহামারি", listOf("black death", "plague", "মহামারি ইতিহাস", "প্লেগ")),
                Triple("Penicillin Antibiotic Era", "পেনিসিলিন ও অ্যান্টিবায়োটিক আবিষ্কার", listOf("penicillin", "alexander fleming", "antibiotic", "পেনিসিলিন", "অ্যান্টিবায়োটিক")),
                Triple("Vaccine & Immunity Science", "ভ্যাকসিন ও রোগ প্রতিরোধ ব্যবস্থা", listOf("vaccine", "immune system", "ভ্যাকসিন", "রোগ প্রতিরোধ")),
                Triple("Human Heart & Circulation", "মানব হৃৎপিণ্ড ও রক্ত সঞ্চালন", listOf("human heart", "cardiology", "anatomy", "হৃৎপিণ্ড", "মানবদেহ")),
                Triple("Microbiology & Stem Cells", "মাইক্রোবায়োলজি ও স্টেম সেল", listOf("stem cells", "microscope", "bacteria", "virus", "স্টেম সেল", "ভাইরাস")),
                Triple("Surgery & Anesthesia Birth", "আধুনিক শল্যচিকিৎসা ও অ্যানেস্থেশিয়া", listOf("surgery history", "anesthesia", "শল্যচিকিৎসা", "চিকিৎসা ইতিহাস")),
                Triple("Human Longevity Research", "দীর্ঘায়ু ও বার্ধক্য বিজ্ঞান", listOf("longevity", "aging science", "দীর্ঘায়ু", "বার্ধক্য বিজ্ঞান")),
                Triple("Gut Microbiome Ecosystem", "মানবদেহের মাইক্রোবায়োম জগৎ", listOf("microbiome", "gut health", "মাইক্রোবায়োম"))
            )
        )
    )

    private val documentaryBackdrops: List<StickerCatalogEntry> = listOf(
        bgEntry("doc_bg_archive_sepia", "Doc BG • 16mm Archival Sepia Film", "ডক ব্যাকড্রপ • ১৬মিমি আর্কাইভ ফিল্ম", AnimatedStickerKind.DOC_AZ_HISTORY_TIMELINE, "BG_DOC_ARCHIVE_SEPIA", 0xFF2A1F15L, 0xFFD9AD73L, listOf("doc bg", "archival film", "sepia", "16mm", "আর্কাইভ ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_cosmos_deep", "Doc BG • Deep Cosmos Starfield", "ডক ব্যাকড্রপ • গভীর মহাকাশ", AnimatedStickerKind.DOC_AZ_OUTER_SPACE, "BG_DOC_COSMOS_DEEP", 0xFF070A1CL, 0xFF63B3EDL, listOf("doc bg", "cosmos", "space backdrop", "মহাকাশ ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_ocean_sonar", "Doc BG • Abyssal Ocean Sonar", "ডক ব্যাকড্রপ • গভীর সমুদ্র সোনার", AnimatedStickerKind.DOC_AZ_DEEP_OCEAN, "BG_DOC_OCEAN_SONAR", 0xFF051D2EL, 0xFF22D3EEL, listOf("doc bg", "ocean sonar", "deep sea", "সমুদ্র ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_blueprint_tech", "Doc BG • Engineering Blueprint Grid", "ডক ব্যাকড্রপ • ইঞ্জিনিয়ারিং ব্লুপ্রিন্ট", AnimatedStickerKind.DOC_AZ_INVENTION_BLUEPRINT, "BG_DOC_BLUEPRINT_TECH", 0xFF0A2244L, 0xFF60A5FAL, listOf("doc bg", "blueprint", "engineering grid", "ব্লুপ্রিন্ট ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_crime_evidence", "Doc BG • True Crime Red-String Board", "ডক ব্যাকড্রপ • ক্রাইম এভিডেন্স বোর্ড", AnimatedStickerKind.DOC_AZ_SPYCRAFT_DOSSIER, "BG_DOC_CRIME_EVIDENCE", 0xFF201216L, 0xFFF43F5EL, listOf("doc bg", "crime board", "red string", "ক্রাইম বোর্ড")),
        bgEntry("doc_bg_ancient_parchment", "Doc BG • Ancient Parchment Atlas", "ডক ব্যাকড্রপ • প্রাচীন পুঁথি ও পার্চমেন্ট", AnimatedStickerKind.DOC_AZ_ARCHAEOLOGY, "BG_DOC_ANCIENT_PARCHMENT", 0xFF362918L, 0xFFF5C26BL, listOf("doc bg", "parchment", "ancient atlas", "প্রাচীন ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_science_lab", "Doc BG • Bio-Lab & Quantum Matrix", "ডক ব্যাকড্রপ • সায়েন্স ল্যাব ম্যাট্রিক্স", AnimatedStickerKind.DOC_AZ_MEDICINE_ANATOMY, "BG_DOC_SCIENCE_LAB", 0xFF082226L, 0xFF2DD4BFL, listOf("doc bg", "science lab", "dna matrix", "বিজ্ঞান ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_climate_earth", "Doc BG • Climate & Biosphere Earth", "ডক ব্যাকড্রপ • জলবায়ু ও পরিবেশ", AnimatedStickerKind.DOC_AZ_CLIMATE_WILDLIFE, "BG_DOC_CLIMATE_EARTH", 0xFF0C261EL, 0xFF34D399L, listOf("doc bg", "climate backdrop", "earth", "পরিবেশ ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_econ_terminal", "Doc BG • Financial Macro Terminal", "ডক ব্যাকড্রপ • অর্থনীতি ডেটা টার্মিনাল", AnimatedStickerKind.DOC_AZ_ECONOMY_TRADE, "BG_DOC_ECON_TERMINAL", 0xFF0C1422L, 0xFFFACC15L, listOf("doc bg", "economy terminal", "macro chart", "অর্থনীতি ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_war_strategic", "Doc BG • Geopolitical War Room", "ডক ব্যাকড্রপ • ভূরাজনীতি ও ওয়ার রুম", AnimatedStickerKind.DOC_AZ_GEOPOLITICS_MAP, "BG_DOC_WAR_STRATEGIC", 0xFF221610L, 0xFFFB923CL, listOf("doc bg", "war room", "geopolitics map", "ওয়ার রুম ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_mystery_noir", "Doc BG • Unsolved Mystery Noir", "ডক ব্যাকড্রপ • রহস্য ও নয়ার অ্যাটমসফিয়ার", AnimatedStickerKind.DOC_AZ_XFILES_MYSTERY, "BG_DOC_MYSTERY_NOIR", 0xFF140E24L, 0xFFC084FCL, listOf("doc bg", "mystery noir", "unsolved", "রহস্য ব্যাকগ্রাউন্ড")),
        bgEntry("doc_bg_nature_biome", "Doc BG • Wild Nature & Evolution", "ডক ব্যাকড্রপ • প্রকৃতি ও জীববৈচিত্র্য", AnimatedStickerKind.DOC_AZ_ZOOLOGY_EVOLUTION, "BG_DOC_NATURE_BIOME", 0xFF0E2418L, 0xFF86EFACL, listOf("doc bg", "nature biome", "wildlife", "প্রকৃতি ব্যাকগ্রাউন্ড"))
    )

    private val productionMaterials: List<StickerCatalogEntry> = run {
        val matSpecs = listOf(
            Triple(AnimatedStickerKind.DOC_MAT_CHAPTER_SLATE, "BG_DOC_ARCHIVE_SEPIA", listOf(
                Triple("Act I • Prologue Slate", "অধ্যায় ১ • সূচনা স্লেট", listOf("chapter 1", "prologue", "act 1", "অধ্যায় ১")),
                Triple("Act II • Turning Point Slate", "অধ্যায় ২ • মোড় ঘোরানো অধ্যায়", listOf("chapter 2", "turning point", "অধ্যায় ২")),
                Triple("Act III • Investigation Slate", "অধ্যায় ৩ • অনুসন্ধান পর্ব", listOf("chapter 3", "investigation", "অধ্যায় ৩")),
                Triple("Act IV • Aftermath & Legacy", "অধ্যায় ৪ • পরিণতি ও প্রভাব", listOf("chapter 4", "aftermath", "epilogue", "অধ্যায় ৪")),
                Triple("Cold Open Teaser Card", "কোল্ড ওপেন টিজার কার্ড", listOf("cold open", "teaser", "intro card")),
                Triple("Documentary Credits End Card", "ডকুমেন্টারি ক্রেডিট এন্ড কার্ড", listOf("end credits", "outro", "সমাপ্তি"))
            )),
            Triple(AnimatedStickerKind.DOC_MAT_REDACTED_FILE, "BG_DOC_CRIME_EVIDENCE", listOf(
                Triple("Declassified CIA Memo", "ডিক্লাসিফায়েড গোপন মেমো", listOf("declassified", "redacted", "cia memo", "গোপন নথি")),
                Triple("Top Secret Intelligence Strip", "টপ সিক্রেট গোয়েন্দা স্ট্রিপ", listOf("top secret", "classified", "টপ সিক্রেট")),
                Triple("Forensic Evidence Tag #01", "ফরেনসিক এভিডেন্স ট্যাগ", listOf("evidence tag", "forensic", "প্রমাণ ট্যাগ")),
                Triple("Leaked Diplomatic Cable", "ফাঁস হওয়া কূটনৈতিক তারবার্তা", listOf("leaked cable", "diplomatic memo", "ফাঁস নথি")),
                Triple("Court Exhibit Document", "আদালতের প্রদর্শনী নথি", listOf("court exhibit", "case file", "মামলার নথি")),
                Triple("Black-Box Transcript Strip", "ব্ল্যাক-বক্স ট্রান্সক্রিপ্ট ফাইল", listOf("black box", "transcript", "ট্রান্সক্রিপ্ট"))
            )),
            Triple(AnimatedStickerKind.DOC_MAT_NEWSPAPER_CLIP, "BG_DOC_ARCHIVE_SEPIA", listOf(
                Triple("Vintage Headline Highlighter", "পুরনো পত্রিকার হাইলাইট কাটিং", listOf("newspaper cutout", "highlighter", "পত্রিকা কাটিং")),
                Triple("Archival Press Quote Zoom", "আর্কাইভ সংবাদপত্র উদ্ধৃতি", listOf("press quote", "archival paper", "সংবাদ কাটিং")),
                Triple("Investigative Report Excerpt", "অনুসন্ধানী প্রতিবেদনের অংশ", listOf("report excerpt", "journalism", "অনুসন্ধানী রিপোর্ট")),
                Triple("Historic Front Page Flash", "ঐতিহাসিক প্রথম পাতা ফ্ল্যাশ", listOf("front page", "historic newspaper", "প্রথম পাতা")),
                Triple("Academic Paper Citation", "গবেষণাপত্র ও জার্নাল হাইলাইট", listOf("research paper", "citation", "journal", "গবেষণাপত্র")),
                Triple("Source Verification Callout", "তথ্যসূত্র ও রেফারেন্স কার্ড", listOf("source credit", "reference", "তথ্যসূত্র"))
            )),
            Triple(AnimatedStickerKind.DOC_MAT_TIMELINE_STAMP, "BG_DOC_WAR_STRATEGIC", listOf(
                Triple("Historical Year Counter", "ঐতিহাসিক সাল কাউন্টার", listOf("year counter", "era stamp", "সাল কাউন্টার")),
                Triple("GPS Coordinate Location Pin", "জিপিএস স্থানাঙ্ক ও লোকেশন", listOf("gps coordinates", "latitude longitude", "অবস্থান স্থানাঙ্ক")),
                Triple("16mm Film Timecode HUD", "১৬মিমি ফিল্ম টাইমকোড", listOf("timecode", "film frame", "টাইমকোড")),
                Triple("Decade-by-Decade Jump Bar", "দশক পরিবর্তন টাইমলাইন", listOf("decade jump", "chronology", "দশক পরিবর্তন")),
                Triple("Before vs After Era Split", "অতীত বনাম বর্তমান তুলনা", listOf("before after era", "then and now", "অতীত বনাম বর্তমান")),
                Triple("Live Archive REC Indicator", "আর্কাইভ রেকর্ডিং ইনডিকেটর", listOf("rec indicator", "vhs archive", "আর্কাইভ রেক"))
            ))
        )
        val out = ArrayList<StickerCatalogEntry>(192)
        for ((kind, bg, items) in matSpecs) {
            for ((idx, item) in items.withIndex()) {
                val (enT, bnT, kws) = item
                for (v in docStyleVariants) {
                    out.add(
                        StickerCatalogEntry(
                            id = "doc_mat_${kind.name.lowercase()}_${idx + 1}_${v.code}",
                            title = "MAT • $enT — ${v.enSuffix}",
                            bnTitle = "MAT • $bnT (${v.bnSuffix})",
                            category = StickerCategory.DOC_A_TO_Z,
                            baseKind = kind,
                            badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                            emblem = "MAT",
                            primaryArgb = 0xFF38BDF8L,
                            accentArgb = 0xFFFACC15L,
                            motion = v.motion,
                            sceneBgTheme = bg,
                            keywords = (kws + v.extraKeywords + listOf("doc material", "documentary overlay", "ডক ম্যাটেরিয়াল")).distinct()
                        )
                    )
                }
            }
        }
        out
    }

    val entries: List<StickerCatalogEntry> by lazy {
        ArrayList<StickerCatalogEntry>(1_450).apply {
            addAll(documentaryBackdrops)
            addAll(productionMaterials)
            addAll(buildSubjectEntries(subjectsAToM))
        }
    }
}
