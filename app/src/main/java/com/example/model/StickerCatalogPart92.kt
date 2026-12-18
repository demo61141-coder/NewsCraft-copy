package com.example.model

/**
 * Documentary Video Material & Resources Atlas — Part 2:
 * - Subjects N through Z (Nature/Volcano, Outer Space, Psychology, Quantum Physics, Religion/Heritage,
 *   Spycraft/True Crime, Tech/AI/Cyber, Urban/Megacity, Voyages/Exploration, Water/Energy,
 *   X-Files/Mysteries, Youth/Demographics, Zoology/Evolution).
 */
object StickerCatalogPart92 {

    private val subjectsNToZ: List<StickerCatalogPart91.DocSubjectSpec> = listOf(
        StickerCatalogPart91.DocSubjectSpec(
            letter = "N", slug = "nature_volcano", kind = AnimatedStickerKind.DOC_AZ_NATURE_VOLCANO,
            bgTheme = "BG_DOC_NATURE_BIOME", primaryArgb = 0xFFFB923CL, accentArgb = 0xFFFDE047L,
            motion = StickerMotion.SHAKE,
            topics = listOf(
                Triple("Ring of Fire Volcanoes", "রিং অব ফায়ার ও আগ্নেয়গিরি", listOf("ring of fire", "volcano", "magma", "আগ্নেয়গিরি", "লাভা")),
                Triple("Mount Vesuvius Eruption", "মাউন্ট ভিসুভিয়াস অগ্ন্যুৎপাত", listOf("vesuvius", "volcanic eruption", "ভিসুভিয়াস", "অগ্ন্যুৎপাত")),
                Triple("Krakatoa & Supervolcanoes", "ক্রাকাতোয়া ও সুপারভলকানো", listOf("krakatoa", "yellowstone", "supervolcano", "সুপারভলকানো")),
                Triple("Tectonic Plates & Pangea", "টেকটোনিক প্লেট ও প্যানজিয়া", listOf("tectonic plates", "pangea", "continental drift", "টেকটোনিক প্লেট")),
                Triple("Earthquake Seismograph", "ভূমিকম্প ও সিসমোগ্রাফ তরঙ্গ", listOf("earthquake", "seismograph", "richter scale", "ভূমিকম্প", "সিসমোগ্রাফ")),
                Triple("Mega Tsunami Mechanics", "সুনামি ও সমুদ্রতলের কম্পন", listOf("tsunami", "mega wave", "সুনামি")),
                Triple("Himalayas Mountain Formation", "হিমালয় পর্বতমালার জন্ম", listOf("himalayas", "mountain geology", "হিমালয়", "ভূতত্ত্ব")),
                Triple("Aurora Borealis Magnetism", "অরোরা বোরিয়ালিস ও চৌম্বকক্ষেত্র", listOf("aurora borealis", "northern lights", "অরোরা", "মেরুজ্যোতি")),
                Triple("Grand Canyon Strata", "গ্র্যান্ড ক্যানিয়ন ও ভূস্তর", listOf("grand canyon", "rock strata", "গ্র্যান্ড ক্যানিয়ন")),
                Triple("Tornado & Supercell Storm", "টর্নেডো ও সুপারসেল ঘূর্ণিঝড়", listOf("tornado", "supercell", "hurricane", "টর্নেডো", "ঘূর্ণিঝড়"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "O", slug = "outer_space", kind = AnimatedStickerKind.DOC_AZ_OUTER_SPACE,
            bgTheme = "BG_DOC_COSMOS_DEEP", primaryArgb = 0xFF60A5FAL, accentArgb = 0xFFFB923CL,
            motion = StickerMotion.SPIN_ORBIT,
            topics = listOf(
                Triple("Black Hole Event Horizon", "ব্ল্যাক হোল ও ইভেন্ট হরাইজন", listOf("black hole", "event horizon", "singularity", "ব্ল্যাক হোল", "কৃষ্ণগহ্বর")),
                Triple("Big Bang Cosmic Origin", "বিগ ব্যাং ও মহাবিশ্বের জন্ম", listOf("big bang", "universe origin", "বিগ ব্যাং", "মহাবিশ্ব")),
                Triple("James Webb Deep Field", "জেমস ওয়েব স্পেস টেলিস্কোপ", listOf("james webb", "jwst", "space telescope", "জেমস ওয়েব", "টেলিস্কোপ")),
                Triple("Mars Rover Colonization", "মঙ্গল গ্রহ অভিযান ও রোভার", listOf("mars", "mars rover", "perseverance", "মঙ্গল গ্রহ", "মার্স")),
                Triple("Apollo 11 Moon Landing", "অ্যাপোলো ১১ ও চন্দ্রাভিযান", listOf("apollo 11", "moon landing", "neil armstrong", "চন্দ্রাভিযান", "চাঁদ")),
                Triple("Voyager Interstellar Probe", "ভয়েজার ১ ও সৌরজগতের বাইরে", listOf("voyager", "interstellar", "ভয়েজার", "মহাকাশযান")),
                Triple("Milky Way & Andromeda", "মিল্কিওয়ে ও অ্যান্ড্রোমিডা গ্যালাক্সি", listOf("milky way", "andromeda", "galaxy", "গ্যালাক্সি", "ছায়াপথ")),
                Triple("Exoplanets & Habitable Zone", "এক্সোপ্ল্যানেট ও ভিনগ্রহে প্রাণ", listOf("exoplanet", "habitable zone", "alien life", "এক্সোপ্ল্যানেট", "ভিনগ্রহ")),
                Triple("Dark Matter & Dark Energy", "ডার্ক ম্যাটার ও ডার্ক এনার্জি", listOf("dark matter", "dark energy", "ডার্ক ম্যাটার")),
                Triple("Saturn Rings & Jupiter Moons", "শনি গ্রহের বলয় ও বৃহস্পতি", listOf("saturn", "jupiter", "europa", "titan", "শনি গ্রহ", "বৃহস্পতি")),
                Triple("Asteroid Impact & Defense", "গ্রহাণু সংঘর্ষ ও মহাকাশ প্রতিরক্ষা", listOf("asteroid", "meteor", "comet", "গ্রহাণু", "উল্কা")),
                Triple("ISS Space Station Orbit", "আন্তর্জাতিক মহাকাশ স্টেশন", listOf("iss", "space station", "astronaut", "মহাকাশ স্টেশন", "নভোচারী"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "P", slug = "psychology", kind = AnimatedStickerKind.DOC_AZ_PSYCHOLOGY_BRAIN,
            bgTheme = "BG_DOC_MYSTERY_NOIR", primaryArgb = 0xFFE879F9L, accentArgb = 0xFFFACC15L,
            motion = StickerMotion.PULSE,
            topics = listOf(
                Triple("Human Brain Synapses", "মানব মস্তিষ্ক ও নিউরন সংযোগ", listOf("human brain", "neuroscience", "neuron", "মস্তিষ্ক", "নিউরন")),
                Triple("Cognitive Biases Explained", "কগনিটিভ বায়াস ও চিন্তার ফাঁদ", listOf("cognitive bias", "dunning kruger", "কগনিটিভ বায়াস")),
                Triple("Dopamine & Habit Loops", "ডোপামিন ও অভ্যাস গঠনের বিজ্ঞান", listOf("dopamine", "habit loop", "addiction", "ডোপামিন", "অভ্যাস")),
                Triple("Sleep, REM & Lucid Dreams", "ঘুম, স্বপ্ন ও অবচেতন মন", listOf("lucid dream", "rem sleep", "subconscious", "স্বপ্ন", "অবচেতন মন")),
                Triple("Memory & Déjà Vu Science", "স্মৃতিশক্তি ও দেজা ভ্যু রহস্য", listOf("memory", "deja vu", "amnesia", "স্মৃতিশক্তি", "দেজা ভ্যু")),
                Triple("Stanford & Milgram Studies", "মনোবিজ্ঞানের বিখ্যাত পরীক্ষা", listOf("milgram experiment", "stanford prison", "psychology study", "মনোবিজ্ঞান")),
                Triple("Placebo Effect Mind Power", "প্লাসিবো ইফেক্ট ও মনের শক্তি", listOf("placebo effect", "mind body", "প্লাসিবো")),
                Triple("Body Language & Micro-Cues", "বডি ল্যাঙ্গুয়েজ ও মানসিক সংকেত", listOf("body language", "microexpression", "বডি ল্যাঙ্গুয়েজ")),
                Triple("Mass Psychology & Propaganda", "গণ-মনস্তত্ত্ব ও প্রপাগান্ডা", listOf("crowd psychology", "propaganda", "গণ মনস্তত্ত্ব")),
                Triple("Emotional Intelligence EQ", "আবেগীয় বুদ্ধিমত্তা ও মানসিক স্বাস্থ্য", listOf("emotional intelligence", "mental health", "মানসিক স্বাস্থ্য"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "Q", slug = "quantum", kind = AnimatedStickerKind.DOC_AZ_QUANTUM_PHYSICS,
            bgTheme = "BG_DOC_SCIENCE_LAB", primaryArgb = 0xFF22D3EEL, accentArgb = 0xFFF43F5EL,
            motion = StickerMotion.SPIN_ORBIT,
            topics = listOf(
                Triple("Quantum Entanglement Spooky", "কোয়ান্টাম এনট্যাঙ্গলমেন্ট রহস্য", listOf("quantum entanglement", "quantum physics", "কোয়ান্টাম", "এনট্যাঙ্গলমেন্ট")),
                Triple("Double-Slit Wave Particle", "ডাবল স্লিট ও তরঙ্গ-কণা দ্বৈততা", listOf("double slit", "wave particle", "ডাবল স্লিট")),
                Triple("Schrödinger's Cat Paradox", "শ্রোডিঞ্জারের বিড়াল প্যারাডক্স", listOf("schrodinger cat", "superposition", "শ্রোডিঞ্জার")),
                Triple("CERN Large Hadron Collider", "সার্ন পার্টিকেল কোলাইডার ও হিগস বোসন", listOf("cern", "higgs boson", "hadron collider", "সার্ন", "হিগস বোসন")),
                Triple("Einstein General Relativity", "আপেক্ষিকতা তত্ত্ব ও স্পেসটাইম", listOf("relativity", "spacetime", "time dilation", "আপেক্ষিকতা", "স্পেসটাইম")),
                Triple("Quantum Computing Qubits", "কোয়ান্টাম কম্পিউটার ও কিউবিট", listOf("quantum computer", "qubit", "কোয়ান্টাম কম্পিউটার")),
                Triple("Nuclear Fission & Manhattan", "পারমাণবিক বিভাজন ও ম্যানহাটন প্রজেক্ট", listOf("nuclear fission", "manhattan project", "oppenheimer", "পারমাণবিক", "ওপেনহাইমার")),
                Triple("String Theory & Multiverse", "স্ট্রিং থিওরি ও মাল্টিভার্স", listOf("string theory", "multiverse", "parallel universe", "মাল্টিভার্স", "স্ট্রিং থিওরি")),
                Triple("Periodic Table Elements", "পর্যায় সারণি ও মৌলিক কণা", listOf("periodic table", "atom", "quark", "পরমাণু", "পর্যায় সারণি")),
                Triple("Antimatter & Cosmic Rays", "অ্যান্টিম্যাটার ও মহাজাগতিক রশ্মি", listOf("antimatter", "cosmic rays", "অ্যান্টিম্যাটার"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "R", slug = "religion", kind = AnimatedStickerKind.DOC_AZ_RELIGION_TRADITION,
            bgTheme = "BG_DOC_ANCIENT_PARCHMENT", primaryArgb = 0xFFFBBF24L, accentArgb = 0xFF10B981L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Islamic Golden Age Scholars", "ইসলামি স্বর্ণযুগ ও বিজ্ঞানচর্চা", listOf("islamic golden age", "muslim scholars", "ইসলামি স্বর্ণযুগ")),
                Triple("Historic Architecture of Al-Andalus", "আন্দালুসিয়া ও কর্ডোভা ঐতিহ্য", listOf("andalusia", "cordoba", "alhambra", "আন্দালুসিয়া", "কর্ডোভা")),
                Triple("Historic Mosques & Minarets", "ঐতিহাসিক মসজিদ ও স্থাপত্যকলা", listOf("historic mosque", "shat gombuj", "ষাট গম্বুজ", "ঐতিহাসিক মসজিদ")),
                Triple("Jerusalem Sacred Crossroads", "জেরুজালেম ও আল-আকসা ইতিহাস", listOf("jerusalem", "al aqsa", "জেরুজালেম", "আল আকসা")),
                Triple("Silk Road Faiths & Monasteries", "সিল্ক রোডের ধর্ম ও মঠ ঐতিহ্য", listOf("silk road faith", "monastery", "ধর্মের ইতিহাস")),
                Triple("Comparative World Traditions", "বিশ্বের প্রধান ধর্ম ও ঐতিহ্য", listOf("world religions", "interfaith", "বিশ্ব ধর্ম")),
                Triple("Sufi Poetry & Rumi Legacy", "সুফি দর্শন ও রুমির কবিতা", listOf("sufi", "rumi", "সুফি দর্শন", "রুমি")),
                Triple("Pilgrimage Routes History", "ঐতিহাসিক তীর্থ ও হজ যাত্রা", listOf("pilgrimage", "hajj history", "হজ ইতিহাস", "আধ্যাত্মিক যাত্রা"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "S", slug = "spycraft", kind = AnimatedStickerKind.DOC_AZ_SPYCRAFT_DOSSIER,
            bgTheme = "BG_DOC_CRIME_EVIDENCE", primaryArgb = 0xFFF43F5EL, accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.PULSE,
            topics = listOf(
                Triple("CIA & KGB Cold War Spies", "সিআইএ ও কেজিবি গোয়েন্দা যুদ্ধ", listOf("cia", "kgb", "cold war spy", "সিআইএ", "কেজিবি", "গুপ্তচর")),
                Triple("Mossad & MI6 Operations", "মোসাদ ও এমআই৬ গোপন অভিযান", listOf("mossad", "mi6", "intelligence agency", "মোসাদ", "গোয়েন্দা সংস্থা")),
                Triple("Enigma & Cipher Cracking", "এনিগমা মেশিন ও গোপন কোড ভাঙা", listOf("enigma", "cryptography", "cipher", "এনিগমা", "গোপন কোড")),
                Triple("U-2 Spy Plane & Satellites", "গুপ্তচর বিমান ও স্যাটেলাইট নজরদারি", listOf("spy plane", "u2", "recon satellite", "গুপ্তচর বিমান")),
                Triple("True Crime Cold Case Board", "অমীমাংসিত ট্রু ক্রাইম তদন্ত", listOf("true crime", "cold case", "detective", "ট্রু ক্রাইম", "রহস্য তদন্ত")),
                Triple("Famous Heists & Art Theft", "ইতিহাসের বিখ্যাত ব্যাংক ও শিল্প ডাকাতি", listOf("famous heist", "art theft", "ব্যাংক হেইস্ট", "চুরি রহস্য")),
                Triple("Double Agents & Dead Drops", "ডাবল এজেন্ট ও গুপ্তচর কৌশল", listOf("double agent", "espionage", "ডাবল এজেন্ট", "গুপ্তচরবৃত্তি")),
                Triple("Forensic DNA Breakthrough", "ফরেনসিক ডিএনএ ও অপরাধ উদঘাটন", listOf("forensic science", "fingerprint", "ফরেনসিক", "অপরাধ তদন্ত")),
                Triple("Whistleblowers & Leaks", "হুইসেলব্লোয়ার ও গোপন নথি ফাঁস", listOf("whistleblower", "leaked documents", "গোপন নথি ফাঁস")),
                Triple("Declassified Files Vault", "ডিক্লাসিফায়েড আর্কাইভ ভল্ট", listOf("declassified files", "secret dossier", "ডিক্লাসিফায়েড", "সিক্রেট ফাইল"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "T", slug = "tech_ai", kind = AnimatedStickerKind.DOC_AZ_TECH_AI_CYBER,
            bgTheme = "BG_DOC_BLUEPRINT_TECH", primaryArgb = 0xFF38BDF8L, accentArgb = 0xFF22D3EEL,
            motion = StickerMotion.SPIN_ORBIT,
            topics = listOf(
                Triple("Artificial Intelligence Evolution", "কৃত্রিম বুদ্ধিমত্তা ও এআই বিবর্তন", listOf("artificial intelligence", "ai history", "neural network", "কৃত্রিম বুদ্ধিমত্তা", "এআই")),
                Triple("ARPANET to Modern Internet", "ইন্টারনেট ও ওয়ার্ল্ড ওয়াইড ওয়েবের জন্ম", listOf("internet history", "arpanet", "world wide web", "ইন্টারনেট ইতিহাস")),
                Triple("Microchip & Moore's Law", "মাইক্রোচিপ ও মুর'স ল বিপ্লব", listOf("microchip", "moore law", "silicon valley", "মাইক্রোচিপ", "সিলিকন ভ্যালি")),
                Triple("Cyber Warfare & Stuxnet", "সাইবার যুদ্ধ ও স্টাক্সনেট ভাইরাস", listOf("cyber warfare", "stuxnet", "hacker", "সাইবার যুদ্ধ", "হ্যাকার")),
                Triple("Humanoid Robotics Future", "হিউম্যানয়েড রোবট ও অটোমেশন", listOf("robotics", "humanoid robot", "রোবটিক্স", "রোবট")),
                Triple("Smartphone Revolution 2007", "স্মার্টফোন বিপ্লব ও মোবাইল যুগ", listOf("smartphone history", "mobile revolution", "স্মার্টফোন বিপ্লব")),
                Triple("Brain-Computer Interfaces", "ব্রেইন-কম্পিউটার ইন্টারফেস", listOf("neuralink", "brain interface", "ব্রেইন চিপ")),
                Triple("Algorithm & Social Media", "অ্যালগরিদম ও সোশ্যাল মিডিয়ার প্রভাব", listOf("social media algorithm", "big tech", "সোশ্যাল মিডিয়া অ্যালগরিদম")),
                Triple("Data Centers & Cloud Atlas", "ডেটা সেন্টার ও ক্লাউড কম্পিউটিং", listOf("data center", "cloud computing", "ডেটা সেন্টার")),
                Triple("Satellite Internet Constellations", "স্যাটেলাইট ইন্টারনেট ও স্টারলিংক", listOf("starlink", "satellite internet", "স্যাটেলাইট ইন্টারনেট"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "U", slug = "urban_megacity", kind = AnimatedStickerKind.DOC_AZ_URBAN_MEGACITY,
            bgTheme = "BG_DOC_ECON_TERMINAL", primaryArgb = 0xFF818CF8L, accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.GLIDE_RISE,
            topics = listOf(
                Triple("Tokyo & Mega-Metropolis", "টোকিও ও বিশ্বের বৃহত্তম মেগাসিটি", listOf("tokyo megacity", "megacity", "মেগাসিটি", "টোকিও")),
                Triple("Dhaka 400 Years Urban Growth", "৪০০ বছরের ঢাকা নগরায়ণ ইতিহাস", listOf("dhaka history", "old dhaka", "পুরান ঢাকা", "নগরায়ণ")),
                Triple("Dubai Desert to Skyline", "মরুভূমি থেকে দুবাই স্কাইলাইন", listOf("dubai skyline", "urban miracle", "দুবাই", "গগনচুম্বী ভবন")),
                Triple("London & NYC Underground", "লন্ডন ও নিউইয়র্ক সাবওয়ে ইতিহাস", listOf("subway history", "metro rail", "সাবওয়ে", "মেট্রোরেল")),
                Triple("Smart Cities & Green Urban", "স্মার্ট সিটি ও সবুজ নগর পরিকল্পনা", listOf("smart city", "urban planning", "স্মার্ট সিটি", "নগর পরিকল্পনা")),
                Triple("Ghost Cities & Urban Abandonment", "পরিত্যক্ত শহর ও ঘোস্ট সিটি", listOf("ghost city", "chernobyl", "pripyat", "পরিত্যক্ত শহর", "চেরনোবিল")),
                Triple("Gothic to Modern Architecture", "স্থাপত্যকলার যুগান্তকারী বিবর্তন", listOf("architecture history", "skyscraper", "স্থাপত্যকলা")),
                Triple("Slums, Housing & Urbanization", "নগরায়ণ ও আবাসন সংকট বিশ্লেষণ", listOf("urbanization", "housing crisis", "আবাসন সংকট"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "V", slug = "voyages", kind = AnimatedStickerKind.DOC_AZ_VOYAGE_EXPLORATION,
            bgTheme = "BG_DOC_ANCIENT_PARCHMENT", primaryArgb = 0xFFFBBF24L, accentArgb = 0xFFEF4444L,
            motion = StickerMotion.FLY_ACROSS,
            topics = listOf(
                Triple("Ibn Battuta 75,000-Mile Journey", "ইবনে বতুতার বিশ্বভ্রমণ ও বাংলা", listOf("ibn battuta", "explorer", "ইবনে বতুতা", "বিশ্বভ্রমণ")),
                Triple("Marco Polo & The East", "মার্কো পোলো ও প্রাচ্য যাত্রা", listOf("marco polo", "travelogue", "মার্কো পোলো")),
                Triple("Magellan First Circumnavigation", "ম্যাগেলানের পৃথিবী প্রদক্ষিণ", listOf("magellan", "circumnavigation", "ম্যাগেলান", "সমুদ্র অভিযান")),
                Triple("Mount Everest Summit 1953", "মাউন্ট এভারেস্ট জয় ও পর্বতারোহণ", listOf("mount everest", "hillary tenzing", "এভারেস্ট জয়", "পর্বতারোহণ")),
                Triple("Race to the South Pole", "দক্ষিণ মেরু ও অ্যান্টার্কটিকা অভিযান", listOf("south pole", "amundsen", "scott", "দক্ষিণ মেরু অভিযান")),
                Triple("Concorde & Supersonic Flight", "কনকর্ড ও সুপারসনিক এভিয়েশন", listOf("concorde", "supersonic", "aviation history", "কনকর্ড", "এভিয়েশন")),
                Triple("Zheng He Treasure Fleet", "ঝেং হি-র বিশাল নৌবহর", listOf("zheng he", "treasure fleet", "নৌ অভিযান")),
                Triple("Age of Discovery Cartography", "মানচিত্র অঙ্কন ও আবিষ্কারের যুগ", listOf("cartography", "age of discovery", "compass", "মানচিত্র ইতিহাস"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "W", slug = "water_energy", kind = AnimatedStickerKind.DOC_AZ_WATER_ENERGY,
            bgTheme = "BG_DOC_OCEAN_SONAR", primaryArgb = 0xFF38BDF8L, accentArgb = 0xFFFACC15L,
            motion = StickerMotion.FLOAT,
            topics = listOf(
                Triple("Global Freshwater Crisis", "বৈশ্বিক সুপেয় পানির সংকট", listOf("water crisis", "freshwater", "পানি সংকট")),
                Triple("Nile, Amazon & Padma Basins", "নীল, আমাজন ও পদ্মা অববাহিকা", listOf("nile river", "river basin", "delta", "নীল নদ", "বদ্বীপ")),
                Triple("Three Gorges Mega Dam", "থ্রি গর্জেস ও জলবিদ্যুৎ বাঁধ", listOf("hydroelectric dam", "three gorges", "জলবিদ্যুৎ বাঁধ")),
                Triple("Nuclear Fusion Artificial Sun", "নিউক্লিয়ার ফিউশন ও কৃত্রিম সূর্য", listOf("nuclear fusion", "artificial sun", "tokamak", "নিউক্লিয়ার ফিউশন", "কৃত্রিম সূর্য")),
                Triple("Solar & Wind Energy Transition", "সৌর ও বায়ুশক্তির ভবিষ্যৎ", listOf("solar energy", "wind turbine", "renewable energy", "সৌরবিদ্যুৎ", "নবায়নযোগ্য জ্বালানি")),
                Triple("Oil Geopolitics & Pipelines", "তেল-গ্যাস পাইপলাইন ও জ্বালানি যুদ্ধ", listOf("oil geopolitics", "pipeline", "জ্বালানি রাজনীতি")),
                Triple("Aral Sea Disappearance", "আরাল সাগর শুকিয়ে যাওয়ার ট্র্যাজেডি", listOf("aral sea", "drying lake", "আরাল সাগর")),
                Triple("Desalination & Water Tech", "সমুদ্রের লবণাক্ত পানি শোধন প্রযুক্তি", listOf("desalination", "water tech", "পানি শোধন"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "X", slug = "xfiles_mystery", kind = AnimatedStickerKind.DOC_AZ_XFILES_MYSTERY,
            bgTheme = "BG_DOC_MYSTERY_NOIR", primaryArgb = 0xFFC084FCL, accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.PULSE,
            topics = listOf(
                Triple("Bermuda Triangle Mystery", "বারমুডা ট্রায়াঙ্গেল ও নিখোঁজ জাহাজ", listOf("bermuda triangle", "missing flight", "বারমুডা ট্রায়াঙ্গেল")),
                Triple("Lost City of Atlantis", "হারানো নগরী আটলান্টিস রহস্য", listOf("atlantis", "lost city", "আটলান্টিস", "হারানো শহর")),
                Triple("Area 51 Classified Base", "এরিয়া ৫১ ও গোপন সামরিক ঘাঁটি", listOf("area 51", "ufo", "এরিয়া ৫১", "ইউএফও")),
                Triple("Voynich Uncracked Manuscript", "ভয়নিচ পাণ্ডুলিপির অজানা ভাষা", listOf("voynich manuscript", "uncracked code", "ভয়নিচ পাণ্ডুলিপি")),
                Triple("Nazca Lines Peru Geoglyphs", "নাজকা লাইনস ও মরুভূমির চিত্র", listOf("nazca lines", "geoglyphs", "নাজকা লাইনস")),
                Triple("MH370 Aviation Mystery", "এমএইচ ৩৭০ নিখোঁজ বিমান রহস্য", listOf("mh370", "missing plane", "নিখোঁজ বিমান রহস্য")),
                Triple("Easter Island Moai Statues", "ইস্টার আইল্যান্ডের রহস্যময় মূর্তি", listOf("easter island", "moai", "ইস্টার আইল্যান্ড")),
                Triple("Fermi Paradox Alien Silence", "ফার্মি প্যারাডক্স ও ভিনগ্রহের নীরবতা", listOf("fermi paradox", "seti", "ফার্মি প্যারাডক্স")),
                Triple("Antikythera Ancient Computer", "অ্যান্টিকাইথেরা প্রাচীন যন্ত্র", listOf("antikythera", "ancient computer", "অ্যান্টিকাইথেরা")),
                Triple("Dyatlov Pass & Cold Mysteries", "ডায়াটলভ পাস ও অমীমাংসিত রহস্য", listOf("dyatlov pass", "unsolved mystery", "অমীমাংসিত রহস্য"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "Y", slug = "youth_demographics", kind = AnimatedStickerKind.DOC_AZ_YOUTH_DEMOGRAPHICS,
            bgTheme = "BG_DOC_ECON_TERMINAL", primaryArgb = 0xFF34D399L, accentArgb = 0xFFF472B6L,
            motion = StickerMotion.POP_SPRING,
            topics = listOf(
                Triple("8 Billion Human Milestone", "৮০০ কোটি মানুষের পৃথিবী ও জনমিতি", listOf("8 billion", "world population", "জনসংখ্যা", "জনমিতি")),
                Triple("Japan & Europe Aging Crisis", "জাপান ও ইউরোপের বার্ধক্য সংকট", listOf("aging population", "birth rate", "বার্ধক্য সংকট", "জন্মহার")),
                Triple("Youth Demographic Dividend", "তরুণ প্রজন্ম ও ডেমোগ্রাফিক ডিভিডেন্ড", listOf("demographic dividend", "youth power", "তরুণ প্রজন্ম")),
                Triple("Gen Z & Digital Culture", "জেন-জি ও ডিজিটাল প্রজন্মের পরিবর্তন", listOf("gen z", "digital native", "জেন জি")),
                Triple("Global Literacy & Education", "বিশ্ব সাক্ষরতা ও শিক্ষাব্যবস্থার বিবর্তন", listOf("literacy rate", "education evolution", "সাক্ষরতা", "শিক্ষা বিপ্লব")),
                Triple("Global Migration Patterns", "বৈশ্বিক অভিবাসন ও প্রবাসী ইতিহাস", listOf("global migration", "diaspora", "অভিবাসন ইতিহাস")),
                Triple("Future of Work & Automation", "ভবিষ্যতের কর্মসংস্থান ও অটোমেশন", listOf("future of work", "job automation", "ভবিষ্যৎ কর্মসংস্থান")),
                Triple("Social Mobility & Middle Class", "মধ্যবিত্ত সমাজ ও অর্থনৈতিক উত্থান", listOf("middle class", "social mobility", "মধ্যবিত্ত সমাজ"))
            )
        ),
        StickerCatalogPart91.DocSubjectSpec(
            letter = "Z", slug = "zoology_evolution", kind = AnimatedStickerKind.DOC_AZ_ZOOLOGY_EVOLUTION,
            bgTheme = "BG_DOC_NATURE_BIOME", primaryArgb = 0xFF86EFACL, accentArgb = 0xFFFACC15L,
            motion = StickerMotion.BOUNCE,
            topics = listOf(
                Triple("Age of Dinosaurs Jurassic", "ডাইনোসর যুগ ও জুরাসিক পৃথিবী", listOf("dinosaur", "jurassic", "t rex", "ডাইনোসর", "জুরাসিক")),
                Triple("Chicxulub Mass Extinction", "গ্রহাণুর আঘাতে ডাইনোসর বিলুপ্তি", listOf("mass extinction", "chicxulub", "ডাইনোসর বিলুপ্তি")),
                Triple("Ice Age Woolly Mammoth", "বরফ যুগ ও উলি ম্যামথ", listOf("ice age", "mammoth", "sabertooth", "বরফ যুগ", "ম্যামথ")),
                Triple("Darwin & Tree of Evolution", "বিবর্তনবাদ ও প্রাণের শাখাপ্রশাখা", listOf("evolution", "charles darwin", "natural selection", "বিবর্তনবাদ", "ডারউইন")),
                Triple("Cambrian Explosion Origins", "ক্যামব্রিয়ান বিস্ফোরণ ও প্রাণের সূচনা", listOf("cambrian explosion", "fossil record", "প্রাণের সূচনা", "জীবাশ্ম")),
                Triple("Animal Migration Wonders", "পাখি ও প্রাণীদের বিস্ময়কর পরিযান", listOf("animal migration", "monarch butterfly", "পরিযায়ী পাখি")),
                Triple("Octopus & Dolphin Intelligence", "অক্টোপাস ও ডলফিনের বুদ্ধিমত্তা", listOf("octopus intelligence", "dolphin", "অক্টোপাস", "ডলফিন")),
                Triple("Apex Predators Ecosystem", "বনের শীর্ষ শিকারি ও খাদ্যশৃঙ্খল", listOf("apex predator", "lion", "tiger", "wolf", "খাদ্যশৃঙ্খল", "বন্যপ্রাণী")),
                Triple("Insect Supercolonies World", "পিঁপড়া ও পোকামাকড়ের অদ্ভুত জগৎ", listOf("ant colony", "entomology", "পোকামাকড়", "প্রাণিবিজ্ঞান")),
                Triple("Extinct Dodo & Thylacine", "বিলুপ্ত ডোডো ও তাসমানিয়ান টাইগার", listOf("extinct animal", "dodo", "thylacine", "বিলুপ্ত প্রাণী"))
            )
        )
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogPart91.buildSubjectEntries(subjectsNToZ)
    }
}
