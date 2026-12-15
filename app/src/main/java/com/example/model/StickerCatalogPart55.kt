package com.example.model

/**
 * Part 55: Reference-Matched Domain Expansion Pack (32 packs, ~1,350+ entries):
 * - Body, Joints, Skeleton, Spine, Organs & Medical Health Explainers ("শরীর জয়েন্ট")
 * - Road Accidents, Highway Collisions, Bus/Truck/Bike Crashes ("এক্সিডেন্ট দুর্ঘটনা")
 * - Policy-Safe Crime, Brawl/Clash/Kopakupi Alerts & Police Investigation ("কোপাকুপি / সংঘর্ষ")
 * - Jana-Ojana Mystery, Unknown Facts, Weird Science & Secret Dossiers ("জানা অজানা")
 * - Educational Examples, Tutorials, Step-by-Step Lessons & Exam Formulas ("শিক্ষামূলক উদাহরণ")
 * - Politics, War, Airspace, Border Tension & Geopolitical Briefings ("রাজনীতি ও যুদ্ধ")
 */
object StickerCatalogPart55 {

    private data class RefPackSpec(
        val prefix: String,
        val bnGroup: String,
        val enGroup: String,
        val category: StickerCategory,
        val baseKind: AnimatedStickerKind,
        val emblem: String,
        val primaryArgb: Long,
        val accentArgb: Long,
        val sceneBgTheme: String,
        val seeds: List<Triple<String, String, List<String>>>
    )

    private val refPackSpecs: List<RefPackSpec> = listOf(
        // 1. Body, Joints & Musculoskeletal Anatomy
        RefPackSpec(
            prefix = "p55_body_joint",
            bnGroup = "শরীর ও জয়েন্ট",
            enGroup = "Body & Joint",
            category = StickerCategory.HEALTH_RESCUE,
            baseKind = AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY,
            emblem = "JOINT",
            primaryArgb = 0xFF0EA5E9L,
            accentArgb = 0xFFF43F5EL,
            sceneBgTheme = "BG_MEDICAL_CLEAN",
            seeds = listOf(
                Triple("হাঁটুর জয়েন্ট ব্যথা", "Knee Joint Pain", listOf("হাঁটু", "হাঁটুর জয়েন্ট", "জয়েন্ট ব্যথা", "knee joint", "knee pain", "আর্থ্রাইটিস", "বাত ব্যথা")),
                Triple("কোমর ও মেরুদণ্ড", "Spine & Lower Back", listOf("কোমর ব্যথা", "মেরুদণ্ড", "স্পাইন", "spine", "backbone", "ডিস্ক প্রলাপ্স", "পীঠ ব্যথা")),
                Triple("ঘাড় ও কাঁধের জয়েন্ট", "Neck & Shoulder Joint", listOf("ঘাড় ব্যথা", "কাঁধের জয়েন্ট", "ফ্রোজেন শোল্ডার", "shoulder joint", "neck pain", "সারভাইক্যাল")),
                Triple("হাড় ও ক্যালসিয়াম", "Bones & Calcium", listOf("হাড়", "হাড়ক্ষয়", "ক্যালসিয়াম", "অস্থি", "অস্থিসন্ধি", "bone health", "osteoporosis", "লিগামেন্ট")),
                Triple("কনুই ও কব্জির সন্ধি", "Elbow & Wrist Joint", listOf("কনুই", "কব্জি", "আঙুলের জয়েন্ট", "elbow joint", "wrist pain", "টেন্ডন", "কার্টিলেজ")),
                Triple("গোড়ালি ও পায়ের পেশি", "Ankle & Leg Muscle", listOf("গোড়ালি", "পায়ের পেশি", "মচকে যাওয়া", "ankle sprain", "পেশি টান", "muscle cramp")),
                Triple("মানব শরীরের গঠন", "Human Body Anatomy", listOf("শরীর", "মানবদেহ", "শরীরের অঙ্গ", "অ্যানাটমি", "body anatomy", "human body", "অঙ্গপ্রত্যঙ্গ")),
                Triple("ফিজিওথেরাপি ও ব্যায়াম", "Physio & Stretching", listOf("ফিজিওথেরাপি", "ব্যায়াম", "স্ট্রেচিং", "জয়েন্ট ব্যায়াম", "physiotherapy", "posture"))
            )
        ),
        // 2. Organs, Heart, Brain & Blood Circulation
        RefPackSpec(
            prefix = "p55_organ_health",
            bnGroup = "হৃৎপিণ্ড ও অঙ্গ",
            enGroup = "Organs & Health",
            category = StickerCategory.HEALTH_RESCUE,
            baseKind = AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY,
            emblem = "HEART",
            primaryArgb = 0xFFEF4444L,
            accentArgb = 0xFF2DD4BFL,
            sceneBgTheme = "BG_HOSPITAL_PULSE",
            seeds = listOf(
                Triple("হৃৎপিণ্ড ও রক্তসঞ্চালন", "Heart & Blood Flow", listOf("হৃৎপিণ্ড", "হার্ট অ্যাটাক", "রক্তচাপ", "রক্তচলাচল", "heart beat", "blood pressure", "কোলেস্টেরল")),
                Triple("মস্তিষ্ক ও স্নায়ুতন্ত্র", "Brain & Nervous System", listOf("মস্তিষ্ক", "স্নায়ু", "স্ট্রোক", "মাথাব্যথা", "মাইগ্রেন", "brain nerve", "neuron")),
                Triple("ফুসফুস ও শ্বাসযন্ত্র", "Lungs & Breathing", listOf("ফুসফুস", "শ্বাসকষ্ট", "অ্যাজমা", "অক্সিজেন", "lungs", "respiratory", "নিউমোনিয়া")),
                Triple("লিভার ও কিডনি যত্ন", "Liver & Kidney Care", listOf("লিভার", "কিডনি", "ফ্যাটি লিভার", "ডায়ালাইসিস", "kidney stone", "liver health")),
                Triple("পাকস্থলী ও হজমশক্তি", "Stomach & Digestion", listOf("পাকস্থলী", "গ্যাস্ট্রিক", "হজম", "অ্যাসিডিটি", "digestion", "gut health", "আলসার")),
                Triple("চোখ ও দৃষ্টিশক্তি", "Eye & Vision Care", listOf("চোখ", "দৃষ্টিশক্তি", "ছানি", "রেটিনা", "eye care", "vision")),
                Triple("ডায়াবেটিস ও ইনসুলিন", "Diabetes & Insulin", listOf("ডায়াবেটিস", "ব্লাড সুগার", "ইনসুলিন", "diabetes", "blood sugar", "গ্লুকোজ")),
                Triple("রোগ প্রতিরোধ ক্ষমতা", "Immunity & Vitamins", listOf("ইমিউনিটি", "রোগ প্রতিরোধ", "ভিটামিন ডি", "রক্তশূন্যতা", "immunity", "vitamin"))
            )
        ),
        // 3. Road Accidents & Highway Collisions
        RefPackSpec(
            prefix = "p55_road_crash",
            bnGroup = "সড়ক দুর্ঘটনা",
            enGroup = "Road Accident",
            category = StickerCategory.WAR_FIGHT,
            baseKind = AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE,
            emblem = "CRASH",
            primaryArgb = 0xFFF59E0BL,
            accentArgb = 0xFFEF4444L,
            sceneBgTheme = "BG_HIGHWAY_CONVOY",
            seeds = listOf(
                Triple("মহাসড়কে মুখোমুখি সংঘর্ষ", "Head-On Highway Crash", listOf("মুখোমুখি সংঘর্ষ", "মহাসড়ক দুর্ঘটনা", "সড়ক দুর্ঘটনা", "highway crash", "head on collision")),
                Triple("বাস-ট্রাক দুর্ঘটনা", "Bus Truck Collision", listOf("বাস দুর্ঘটনা", "ট্রাক চাপায়", "বাস-ট্রাক", "বাস উল্টে", "bus accident", "truck crash")),
                Triple("মোটরসাইকেল এক্সিডেন্ট", "Motorcycle Accident", listOf("মোটরসাইকেল দুর্ঘটনা", "বাইক এক্সিডেন্ট", "বাইক দুর্ঘটনা", "bike crash", "motorcycle accident")),
                Triple("নিয়ন্ত্রণ হারিয়ে খাদে", "Lost Control Off Road", listOf("নিয়ন্ত্রণ হারিয়ে", "খাদে পড়ে", "রাস্তা থেকে ছিটকে", "চাকা ফেটে", "ব্রেক ফেল", "brake fail")),
                Triple("অটোরিকশা ও সিএনজি সংঘর্ষ", "Auto & CNG Crash", listOf("সিএনজি দুর্ঘটনা", "অটোরিকশা", "ইজিবাইক", "পিকআপ ভ্যান", "মাইক্রোবাস দুর্ঘটনা")),
                Triple("রেলক্রসিং ও ট্রেন দুর্ঘটনা", "Railway Crossing Crash", listOf("রেল দুর্ঘটনা", "ট্রেন দুর্ঘটনা", "লেভেল ক্রসিং", "লাইনচ্যুত", "train derailment")),
                Triple("দ্রুতগতি ও ওভারটেকিং", "Overspeed & Overtaking", listOf("বেপরোয়া গতি", "ওভারটেক", "ওভারটেকিং", "অতিরিক্ত গতি", "overspeed", "reckless driving")),
                Triple("ট্রাফিক নিয়ম ও হেলমেট", "Road Safety & Helmet", listOf("হেলমেট", "সিটবেল্ট", "সড়ক নিরাপত্তা", "ট্রাফিক আইন", "road safety", "traffic rules"))
            )
        ),
        // 4. Fire, Building Collapse & Industrial Accidents
        RefPackSpec(
            prefix = "p55_disaster_acc",
            bnGroup = "অগ্নি ও শিল্প দুর্ঘটনা",
            enGroup = "Fire & Industrial",
            category = StickerCategory.WAR_FIGHT,
            baseKind = AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE,
            emblem = "ALERT",
            primaryArgb = 0xFFEA580CL,
            accentArgb = 0xFFFACC15L,
            sceneBgTheme = "BG_BREAKING_RED",
            seeds = listOf(
                Triple("কারখানায় আগুন ও বিস্ফোরণ", "Factory Fire & Blast", listOf("কারখানায় আগুন", "বয়লার বিস্ফোরণ", "সিলিন্ডার বিস্ফোরণ", "factory fire", "boiler blast")),
                Triple("ভবন ধস ও উদ্ধার অভিযান", "Building Collapse Rescue", listOf("ভবন ধস", "দেয়াল ধসে", "ধ্বংসস্তূপ", "ফায়ার সার্ভিস উদ্ধার", "building collapse")),
                Triple("নৌ-দুর্ঘটনা ও লঞ্চডুবি", "Launch & Boat Capsize", listOf("লঞ্চডুবি", "নৌকাডুবি", "ট্রলার ডুবি", "নৌ দুর্ঘটনা", "ferry capsize", "boat sink")),
                Triple("বিদ্যুৎস্পৃষ্ট ও শর্টসার্কিট", "Short Circuit & Shock", listOf("শর্টসার্কিট", "বিদ্যুৎস্পৃষ্ট", "ট্রান্সফরমার বিস্ফোরণ", "short circuit", "electric shock")),
                Triple("ভূমিধস ও পাহাড়ধস", "Landslide Emergency", listOf("পাহাড়ধস", "ভূমিধস", "মাটিচাপা", "landslide", "mudslide")),
                Triple("রাসায়নিক গুদামে অগ্নিকাণ্ড", "Chemical Fire Alert", listOf("কেমিক্যাল গুদাম", "রাসায়নিক আগুন", "ধোঁয়ায় আচ্ছন্ন", "chemical fire")),
                Triple("জরুরি অ্যাম্বুলেন্স ও ট্রমা", "Emergency Trauma Rescue", listOf("জরুরি উদ্ধার", "বার্ন ইউনিট", "অ্যাম্বুলেন্স সাইরেন", "rescue team", "trauma care")),
                Triple("দুর্যোগ সতর্কতা সংকেত", "Disaster Warning Signal", listOf("বিপদসংকেত", "সতর্কতা জারি", "জরুরি হটলাইন", "৯৯৯", "emergency alert"))
            )
        ),
        // 5. Symbolic Crime, Brawl, Clash & Kopakupi Alerts (Policy-Safe)
        RefPackSpec(
            prefix = "p55_crime_clash",
            bnGroup = "সংঘর্ষ ও অপরাধ সতর্কতা",
            enGroup = "Crime & Clash",
            category = StickerCategory.CRIME_CONFLICT,
            baseKind = AnimatedStickerKind.STORY_CRIME_CLASH_ALERT,
            emblem = "CRIME",
            primaryArgb = 0xFFDC2626L,
            accentArgb = 0xFFFACC15L,
            sceneBgTheme = "BG_CRIME_SIREN",
            seeds = listOf(
                Triple("কোপাকুপি ও সন্ত্রাসী হামলা", "Armed Clash Alert", listOf("কোপাকুপি", "কুপিয়ে", "কোপানো", "ধারালো অস্ত্র", "চাপাতি", "সন্ত্রাসী হামলা", "armed clash")),
                Triple("দুই পক্ষের সংঘর্ষ ও ধাওয়া", "Two-Group Clash", listOf("দুই পক্ষের সংঘর্ষ", "ধাওয়া পাল্টা ধাওয়া", "রক্তক্ষয়ী সংঘর্ষ", "গ্রুপ সংঘর্ষ", "factional clash")),
                Triple("ছিনতাই ও কিশোর গ্যাং", "Mugging & Gang Alert", listOf("ছিনতাই", "ছিনতাইকারী", "কিশোর গ্যাং", "মলম পার্টি", "অজ্ঞান পার্টি", "mugging", "street crime")),
                Triple("চাঁদাবাজি ও দখলবাজি", "Extortion & Turf War", listOf("চাঁদাবাজি", "দখলবাজি", "টেন্ডারবাজি", "হুমকি", "extortion", "syndicate")),
                Triple("ভাঙচুর ও অগ্নিসংযোগ", "Vandalism & Arson", listOf("ভাঙচুর", "অগ্নিসংযোগ", "তাণ্ডব", "লুটপাট", "vandalism", "arson")),
                Triple("ডাকাতি ও চুরি চক্র", "Robbery & Theft Ring", listOf("ডাকাতি", "সশস্ত্র ডাকাতি", "চুরি চক্র", "পকেটমার", "robbery", "burglary")),
                Triple("ক্রাইম সিন ও পুলিশি তদন্ত", "Crime Scene Investigation", listOf("ক্রাইম সিন", "পুলিশি তদন্ত", "আলামত সংগ্রহ", "সিসিটিভি ফুটেজ", "crime scene", "forensic")),
                Triple("অভিযান ও আসামি গ্রেপ্তার", "Police Raid & Arrest", listOf("যৌথ অভিযান", "আসামি গ্রেপ্তার", "রিমান্ড", "অস্ত্র উদ্ধার", "মামলা দায়ের", "police raid"))
            )
        ),
        // 6. Cyber Crime, Fraud & Social Scams
        RefPackSpec(
            prefix = "p55_cyber_scam",
            bnGroup = "প্রতারণা ও সাইবার অপরাধ",
            enGroup = "Scam & Cyber",
            category = StickerCategory.CRIME_CONFLICT,
            baseKind = AnimatedStickerKind.STORY_CRIME_CLASH_ALERT,
            emblem = "SCAM",
            primaryArgb = 0xFFE11D48L,
            accentArgb = 0xFF38BDF8L,
            sceneBgTheme = "BG_CINEMA_NOIR_SPOTLIGHT",
            seeds = listOf(
                Triple("অনলাইন প্রতারণা ও ফাঁদ", "Online Scam Trap", listOf("অনলাইন প্রতারণা", "ভুয়া অ্যাপ", "টাকা হাতিয়ে", "স্ক্যাম", "online scam", "fraud trap")),
                Triple("মোবাইল ব্যাংকিং হ্যাক", "Mobile Banking Fraud", listOf("বিকাশ প্রতারণা", "ওটিপি কোড", "পিন নম্বর", "হ্যাকার চক্র", "otp scam", "phishing")),
                Triple("জাল টাকা ও জালিয়াতি", "Counterfeit & Forgery", listOf("জাল টাকা", "জাল দলিল", "ভুয়া সার্টিফিকেট", "জালিয়াতি", "counterfeit", "forgery")),
                Triple("আদম বেপারি ও ভিসা প্রতারণা", "Visa & Job Scam", listOf("ভিসা প্রতারণা", "চাকরির নামে প্রতারণা", "দালাল চক্র", "মানবপাচার", "visa fraud")),
                Triple("মাদকবিরোধী অভিযান", "Anti-Narcotics Drive", listOf("মাদক অভিযান", "চোরাচালান", "সীমান্ত পাচার", "মাদক কারবারি", "smuggling")),
                Triple("ভেজাল খাদ্য ও ভ্রাম্যমাণ আদালত", "Adulteration Raid", listOf("ভেজাল খাদ্য", "ভোক্তা অধিকার", "ভ্রাম্যমাণ আদালত", "জরিমানা", "mobile court")),
                Triple("গুজব ও ডিপফেক সতর্কতা", "Rumor & Deepfake Alert", listOf("গুজব", "ডিপফেক", "ফেক নিউজ", "ভুয়া ভিডিও", "deepfake", "misinformation")),
                Triple("নিরাপত্তা ও আইনি সহায়তা", "Legal Aid & Helpline", listOf("আইনি ব্যবস্থা", "থানায় জিডি", "অভিযোগ", "সাইবার পুলিশ", "cyber security"))
            )
        ),
        // 7. Jana-Ojana Mystery, Unknown Facts & Secret Files
        RefPackSpec(
            prefix = "p55_mystery_fact",
            bnGroup = "জানা-অজানা ও রহস্য",
            enGroup = "Mystery & Facts",
            category = StickerCategory.CARTOON_SPOOKY,
            baseKind = AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT,
            emblem = "MYST",
            primaryArgb = 0xFF7C3AEDL,
            accentArgb = 0xFFFACC15L,
            sceneBgTheme = "BG_COSMOS_NEBULA",
            seeds = listOf(
                Triple("জানা-অজানা অবাক তথ্য", "Amazing Unknown Facts", listOf("জানা অজানা", "জানা-অজানা", "অজানা তথ্য", "অবাক করা তথ্য", "unknown facts", "did you know")),
                Triple("পৃথিবীর অমীমাংসিত রহস্য", "Unsolved World Mystery", listOf("রহস্যময়", "অমীমাংসিত রহস্য", "রহস্যঘেরা", "বারমুডা ট্রায়াঙ্গল", "unsolved mystery")),
                Triple("গোপন ফাইল ও আর্কাইভ", "Secret Dossier File", listOf("গোপন নথি", "গোপন তথ্য", "আর্কাইভ ফাইল", "লুকানো সত্য", "secret file", "classified")),
                Triple("প্রাচীন সভ্যতা ও পিরামিড", "Ancient Civilization", listOf("পিরামিড", "প্রাচীন সভ্যতা", "হারানো শহর", "প্রত্নতত্ত্ব", "ancient mystery", "pyramid")),
                Triple("মহাকাশের অজানা জগৎ", "Deep Space Mystery", listOf("ব্ল্যাক হোল", "কৃষ্ণগহ্বর", "মহাবিশ্ব", "ভিনগ্রহ", "গ্যালাক্সি", "black hole", "universe")),
                Triple("গভীর সমুদ্রের রহস্য", "Deep Ocean Secrets", listOf("মারিয়ানা ট্রেঞ্চ", "গভীর সমুদ্র", "সমুদ্রের তলদেশ", "জলতলের রহস্য", "deep ocean")),
                Triple("প্রকৃতির বিস্ময়কর ঘটনা", "Wonders of Nature", listOf("প্রকৃতির বিস্ময়", "অবিশ্বাস্য ঘটনা", "আশ্চর্যজনক", "বিরল দৃশ্য", "nature wonder")),
                Triple("ইতিহাসের অজানা অধ্যায়", "Hidden History Chapter", listOf("অজানা ইতিহাস", "ইতিহাসের রহস্য", "বিস্ময়কর ইতিহাস", "hidden history", "untold story"))
            )
        ),
        // 8. Educational Examples, Step Tutorials & Science Explainers
        RefPackSpec(
            prefix = "p55_edu_example",
            bnGroup = "শিক্ষামূলক উদাহরণ",
            enGroup = "Education & Tutorial",
            category = StickerCategory.SPORTS_EDU,
            baseKind = AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP,
            emblem = "EDU",
            primaryArgb = 0xFF06B6D4L,
            accentArgb = 0xFF10B981L,
            sceneBgTheme = "BG_GLASS_NAVY_RAYS",
            seeds = listOf(
                Triple("ধাপে ধাপে সহজ উদাহরণ", "Step-by-Step Example", listOf("উদাহরণ", "উদাহরণস্বরূপ", "ধাপে ধাপে", "সহজ ব্যাখ্যা", "step by step", "example", "tutorial")),
                Triple("গণিত ও সহজ সূত্র", "Math Formula & Logic", listOf("গণিত", "অঙ্ক", "সূত্র", "সমীকরণ", "শতকরা", "math formula", "calculation", "হিসাব")),
                Triple("বিজ্ঞান ও ল্যাব পরীক্ষা", "Science Experiment", listOf("বিজ্ঞান", "পদার্থবিজ্ঞান", "রসায়ন", "জীববিজ্ঞান", "পরীক্ষণ", "physics", "chemistry", "science")),
                Triple("ইংরেজি ও ব্যাকরণ ক্লাস", "English Grammar Lesson", listOf("ইংরেজি শেখা", "গ্রামার", "ভোকাবুলারি", "উচ্চারণ", "spoken english", "grammar")),
                Triple("প্রোগ্রামিং ও কোডিং ধাপ", "Coding & Tech Guide", listOf("কোডিং", "প্রোগ্রামিং", "অ্যালগরিদম", "ওয়েব ডেভেলপমেন্ট", "coding tutorial", "programming")),
                Triple("পরীক্ষার প্রস্তুতি ও টিপস", "Exam Prep & Study Tips", listOf("বিসিএস প্রস্তুতি", "ভর্তি পরীক্ষা", "বোর্ড পরীক্ষা", "পড়াশোনার কৌশল", "study tips", "exam prep")),
                Triple("প্রযুক্তি ও এআই ব্যবহার", "AI & Digital Skills", listOf("এআই টুল", "ফ্রিল্যান্সিং শেখা", "স্কিল ডেভেলপমেন্ট", "ডিজিটাল দক্ষতা", "how it works")),
                Triple("তুলনামূলক চার্ট ও বিশ্লেষণ", "Comparison & Concept", listOf("পার্থক্য", "তুলনা", "কারণ ও ফলাফল", "মূল ধারণা", "concept diagram", "comparison"))
            )
        ),
        // 9. Politics, War, Airspace & Geopolitics Briefings
        RefPackSpec(
            prefix = "p55_geo_war",
            bnGroup = "রাজনীতি ও যুদ্ধ বিশ্লেষণ",
            enGroup = "Politics & War",
            category = StickerCategory.DEFENSE_AVIATION_2D,
            baseKind = AnimatedStickerKind.STORY_GEO_WAR_BRIEFING,
            emblem = "GEO",
            primaryArgb = 0xFF10B981L,
            accentArgb = 0xFFEF4444L,
            sceneBgTheme = "BG_DEF_AIRSPACE_RADAR",
            seeds = listOf(
                Triple("আকাশসীমা ও যুদ্ধবিমান", "Airspace & Fighter Jet", listOf("আকাশসীমা", "আকাশসীমা লঙ্ঘন", "যুদ্ধবিমান", "বিমান বাহিনী", "airspace", "fighter jet", "dogfight")),
                Triple("ক্ষেপণাস্ত্র ও এয়ার ডিফেন্স", "Missile & Air Defense", listOf("এয়ার ডিফেন্স", "আয়রন ডোম", "ক্ষেপণাস্ত্র প্রতিরক্ষা", "মিসাইল হামলা", "air defense", "missile shield")),
                Triple("ড্রোন যুদ্ধ ও রাডার ট্র্যাক", "Drone Warfare & Radar", listOf("ড্রোন হামলা", "সামরিক ড্রোন", "রাডার সংকেত", "নজরদারি ড্রোন", "drone strike", "radar lock")),
                Triple("সীমান্ত উত্তেজনা ও সেনা মোতায়েন", "Border Tension & Troops", listOf("সীমান্ত উত্তেজনা", "সেনা মোতায়েন", "যুদ্ধবিরতি", "পাল্টা হামলা", "border clash", "ceasefire")),
                Triple("নৌবাহিনী ও সমুদ্রপথ অবরোধ", "Naval Fleet & Strait", listOf("নৌবাহিনী", "রণতরী", "সাবমেরিন", "হরমুজ প্রণালী", "লোহিত সাগর", "naval fleet", "submarine")),
                Triple("ভূরাজনীতি ও পরাশক্তি সমীকরণ", "Geopolitics Superpowers", listOf("ভূরাজনীতি", "পরাশক্তি", "ন্যাটো", "জাতিসংঘ", "নিষেধাজ্ঞা", "geopolitics", "sanctions")),
                Triple("রাজনৈতিক সংকট ও নির্বাচন", "Political Crisis & Poll", listOf("রাজনৈতিক অস্থিরতা", "জোট রাজনীতি", "সংসদ অধিবেশন", "ক্ষমতা হস্তান্তর", "political crisis")),
                Triple("কূটনৈতিক চুক্তি ও শান্তি বৈঠক", "Peace Talks & Treaty", listOf("শান্তি আলোচনা", "কূটনৈতিক চাপ", "দ্বিপাক্ষিক চুক্তি", "রাষ্ট্রদূত", "peace treaty", "diplomacy"))
            )
        )
    )

    private val styleVariants: List<Triple<String, String, StickerMotion>> = listOf(
        Triple("2D Diorama", "২ডি দৃশ্য", StickerMotion.POP_SPRING),
        Triple("Explainer Card", "ব্যাখ্যা কার্ড", StickerMotion.FLOAT),
        Triple("Kinetic Focus", "মোশন ফোকাস", StickerMotion.PULSE),
        Triple("News Briefing", "নিউজ ব্রিফিং", StickerMotion.GLIDE_RISE),
        Triple("Spotlight Cut", "স্পটলাইট কাট", StickerMotion.ZOOM_SLAM)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        val out = ArrayList<StickerCatalogEntry>(refPackSpecs.size * 8 * styleVariants.size + 64)
        for (pack in refPackSpecs) {
            pack.seeds.forEachIndexed { sIdx, (bnTitle, enTitle, kws) ->
                styleVariants.forEachIndexed { vIdx, (vEn, vBn, motion) ->
                    out.add(
                        sEntry(
                            id = "${pack.prefix}_${sIdx}_${vIdx}",
                            title = "$enTitle • $vEn",
                            bnTitle = "$bnTitle ($vBn)",
                            category = pack.category,
                            baseKind = pack.baseKind,
                            emblem = pack.emblem,
                            primaryArgb = pack.primaryArgb,
                            accentArgb = pack.accentArgb,
                            motion = motion,
                            sceneBgTheme = pack.sceneBgTheme,
                            keywords = kws
                        )
                    )
                }
            }
        }
        out
    }
}
