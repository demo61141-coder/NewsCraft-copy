package com.example.model

/**
 * 1,090+ Reference-Style Elements for:
 * - Clothing, Garments & Textiles (বস্ত্র ও পোশাক)
 * - Housing, Shelter & Real Estate (আবাসস্থান ও গৃহায়ণ)
 * - Roasting Style, Satire & Expose Stage (রোস্টিং স্টাইল)
 */
object StickerCatalogPart34 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val category: StickerCategory,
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
        val motion: StickerMotion,
        val kw: List<String>
    )

    private fun expandSeeds(
        prefix: String,
        seeds: List<SeedSpec>,
        variants: List<VariantSpec>
    ): List<StickerCatalogEntry> {
        val out = ArrayList<StickerCatalogEntry>(seeds.size * variants.size)
        for (i in seeds.indices) {
            val s = seeds[i]
            for (j in variants.indices) {
                val v = variants[j]
                out.add(
                    sEntry(
                        id = "${prefix}_x_${i}_${j}_${s.key}_${v.key}",
                        title = "${s.title} • ${v.title}",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = s.category,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + v.kw
                    )
                )
            }
        }
        return out
    }

    private val curated: List<StickerCatalogEntry> = listOf(
        sEntry("p34_hero_cloth_jamdani", "Jamdani & Heritage Loom", "জামদানি ও দেশীয় তাঁত বস্ত্র", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👘", 0xFFEC4899L, 0xFFFACC15L, StickerMotion.FLOAT, "BG_STORY_CLOTHING_TEXTILE", listOf("jamdani", "handloom", "sharee", "জামদানি", "তাঁত", "শাড়ি", "দেশীয় বস্ত্র")),
        sEntry("p34_hero_cloth_rmg", "RMG Apparel Export", "তৈরি পোশাক ও রপ্তানি বস্ত্র", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👔", 0xFF06B6D4L, 0xFFF59E0BL, StickerMotion.PULSE, "BG_STORY_CLOTHING_TEXTILE", listOf("rmg", "apparel export", "বস্ত্রশিল্প", "তৈরি পোশাক", "রপ্তানি")),
        sEntry("p34_hero_cloth_winter", "Winter Warm Cloth Aid", "শীতবস্ত্র ও কম্বল বিতরণ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🧥", 0xFF3B82F6L, 0xFFFEF08AL, StickerMotion.BOUNCE, "BG_STORY_CLOTHING_TEXTILE", listOf("winter cloth", "blanket", "শীতবস্ত্র", "কম্বল", "উষ্ণ পোশাক")),
        sEntry("p34_hero_house_shelter", "Ashrayan Shelter Home", "আশ্রয়ণ ও গৃহহীন আবাসন", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏡", 0xFF10B981L, 0xFFFACC15L, StickerMotion.GLIDE_RISE, "BG_STORY_HOUSING_SHELTER", listOf("ashrayan", "shelter home", "আশ্রয়ণ", "আবাসস্থান", "গৃহহীন")),
        sEntry("p34_hero_house_rent", "City Rent & Flats", "বাড়িভাড়া ও নাগরিক আবাসন", StickerCategory.CITY_ROAD, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏢", 0xFF38BDF8L, 0xFFE11D48L, StickerMotion.PULSE, "BG_STORY_HOUSING_SHELTER", listOf("house rent", "flat", "apartment", "বাড়িভাড়া", "ফ্ল্যাট", "আবাসন")),
        sEntry("p34_hero_house_evict", "Riverbank Erosion Home", "নদীভাঙন ও বসতবাড়ি হারানো", StickerCategory.WATER_SKY, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏚", 0xFFE11D48L, 0xFFF59E0BL, StickerMotion.SHAKE, "BG_STORY_HOUSING_SHELTER", listOf("erosion", "homeless", "বসতবাড়ি", "উচ্ছেদ", "ঘরবাড়ি")),
        sEntry("p34_hero_roast_stage", "Roast Stage Live Burn", "রোস্টিং স্টেজ ও কড়া জবাব", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🔥", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.SHAKE, "BG_STORY_ROAST_STAGE", listOf("roast", "roasting", "burn", "রোস্টিং", "রোস্ট", "কড়া জবাব", "ব্যঙ্গ")),
        sEntry("p34_hero_roast_satire", "News Satire Expose", "খোঁচামারা স্যাটায়ার ও এক্সপোজ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🎤", 0xFFF43F5EL, 0xFF22D3EEL, StickerMotion.WIGGLE_JELLY, "BG_STORY_ROAST_STAGE", listOf("satire", "expose", "troll", "স্যাতায়ার", "মুখোশ", "ট্রল", "খোঁচা")),
        sEntry("p34_hero_roast_clapback", "Savage Clapback Punch", "রোস্টিং পাঞ্চলাইন ও পাল্টা খোঁচা", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "💥", 0xFFF59E0BL, 0xFF9333EAL, StickerMotion.ZOOM_SLAM, "BG_STORY_ROAST_STAGE", listOf("clapback", "punchline", "পচানো", "পাঞ্চলাইন", "ভণ্ডামি"))
    )

    private val clothingSeeds = listOf(
        SeedSpec("sharee_loom", "Traditional Sharee", "তাঁতের শাড়ি ও জামদানি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👘", "BG_STORY_CLOTHING_TEXTILE", listOf("শাড়ি", "জামদানি", "মসলিন", "তাঁতের শাড়ি")),
        SeedSpec("panjabi_eid", "Eid Panjabi Wear", "পাঞ্জাবি ও উৎসব পোশাক", StickerCategory.ISLAMIC_CULTURE, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🧥", "BG_STORY_CLOTHING_TEXTILE", listOf("পাঞ্জাবি", "ঈদ পোশাক", "পোশাক")),
        SeedSpec("garment_export", "Apparel Factory Line", "তৈরি পোশাক রপ্তানি", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👔", "BG_STORY_CLOTHING_TEXTILE", listOf("বস্ত্র", "পোশাক", "গার্মেন্টস", "পোশাকশিল্প")),
        SeedSpec("cotton_yarn", "Cotton & Spinning Mill", "তুলা, সুতা ও স্পিনিং মিল", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🧶", "BG_STORY_CLOTHING_TEXTILE", listOf("সুতা", "তুলা", "টেক্সটাইল মিল", "বস্ত্রকল")),
        SeedSpec("winter_blanket", "Winter Blanket Relief", "শীতবস্ত্র ও কম্বল বিতরণ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🧣", "BG_STORY_CLOTHING_TEXTILE", listOf("শীতবস্ত্র", "কম্বল", "জ্যাকেট", "সোয়েটার")),
        SeedSpec("school_uniform", "School Uniform Dress", "শিক্ষার্থীদের পোশাক", StickerCategory.SPORTS_EDU, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👕", "BG_STORY_CLOTHING_TEXTILE", listOf("ইউনিফর্ম", "স্কুল ড্রেস", "ছাত্র পোশাক")),
        SeedSpec("silk_rajshahi", "Rajshahi Silk Fabric", "রাজশাহী সিল্ক ও রেশম", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "✨", "BG_STORY_CLOTHING_TEXTILE", listOf("সিল্ক", "রেশম", "বস্ত্র ঐতিহ্য")),
        SeedSpec("denim_jeans", "Denim Jeans Export", "ডেনিম ও জিন্স কারখানা", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👖", "BG_STORY_CLOTHING_TEXTILE", listOf("ডেনিম", "জিন্স", "কাপড়")),
        SeedSpec("safety_vest", "Safety Workwear", "কর্মক্ষেত্রের সুরক্ষা পোশাক", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🦺", "BG_STORY_CLOTHING_TEXTILE", listOf("সুরক্ষা পোশাক", "ইউনিফর্ম", "ভেস্ট")),
        SeedSpec("tailoring_shop", "Boutique & Tailoring", "বুটিক ও ফ্যাশন হাউস", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "✂", "BG_STORY_CLOTHING_TEXTILE", listOf("ফ্যাশন", "বুটিক", "কাপড়ের দোকান")),
        SeedSpec("dyeing_textile", "Dyeing & Fabric Print", "ডাইং ও প্রিন্টিং বস্ত্র", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🎨", "BG_STORY_CLOTHING_TEXTILE", listOf("ডাইং", "কাপড় প্রিন্ট", "ফ্যাব্রিক")),
        SeedSpec("lungi_gamcha", "Lungi & Gamcha Weaver", "লুঙ্গি ও গামছা তাঁত", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🪡", "BG_STORY_CLOTHING_TEXTILE", listOf("লুঙ্গি", "গামছা", "তাঁতি")),
        SeedSpec("medical_ppe", "Medical Apron & Gown", "চিকিৎসা অ্যাপ্রোন ও পোশাক", StickerCategory.HEALTH_RESCUE, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🩺", "BG_STORY_CLOTHING_TEXTILE", listOf("অ্যাপ্রোন", "পিপিই", "মাস্ক")),
        SeedSpec("footwear_leather", "Leather & Footwear", "চামড়া ও জুতা শিল্প", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "👞", "BG_STORY_CLOTHING_TEXTILE", listOf("চামড়া", "জুতা", "পাদুকা")),
        SeedSpec("khadi_cumilla", "Heritage Khadi Cloth", "কুমিল্লার খাদি বস্ত্র", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🧵", "BG_STORY_CLOTHING_TEXTILE", listOf("খাদি", "খদ্দর", "দেশীয় কাপড়")),
        SeedSpec("nakshi_kantha", "Nakshi Kantha Craft", "নকশিকাঁথা ও সূচিশিল্প", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🪡", "BG_STORY_CLOTHING_TEXTILE", listOf("নকশিকাঁথা", "কাঁথা", "সেলাই শিল্প")),
        SeedSpec("market_banga", "Wholesale Cloth Market", "পাইকারি কাপড়ের বাজার", StickerCategory.TECH_MONEY, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🛍", "BG_STORY_CLOTHING_TEXTILE", listOf("কাপড়ের বাজার", "পাইকারি বস্ত্র", "হকার্স মার্কেট")),
        SeedSpec("knitwear_sweater", "Knitwear Sweater", "নিটওয়্যার ও সোয়েটার", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🧶", "BG_STORY_CLOTHING_TEXTILE", listOf("নিটওয়্যার", "সোয়েটার", "উলের কাপড়")),
        SeedSpec("police_army_uniform", "Defense Uniform", "বাহিনীর আনুষ্ঠানিক পোশাক", StickerCategory.FORCES_DEFENSE, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🎖", "BG_STORY_CLOTHING_TEXTILE", listOf("পোশাক বিধি", "ইউনিফর্ম", "সাজপোশাক")),
        SeedSpec("cloth_aid_drive", "Clothes Donation", "বস্ত্র বিতরণ কর্মসূচি", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT, "🎁", "BG_STORY_CLOTHING_TEXTILE", listOf("বস্ত্র বিতরণ", "কাপড় দান", "মানবিক বস্ত্র"))
    )

    private val housingSeeds = listOf(
        SeedSpec("family_home", "Family Residence", "পারিবারিক আবাসস্থান", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏠", "BG_STORY_HOUSING_SHELTER", listOf("আবাসস্থান", "বাসস্থান", "বসতবাড়ি", "ঘর")),
        SeedSpec("urban_apartment", "City Highrise Flat", "নগর ফ্ল্যাট ও অ্যাপার্টমেন্ট", StickerCategory.CITY_ROAD, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏢", "BG_STORY_HOUSING_SHELTER", listOf("ফ্ল্যাট", "অ্যাপার্টমেন্ট", "আবাসন", "বহুতল ভবন")),
        SeedSpec("ashrayan_colony", "Govt Shelter Cluster", "সরকারি আশ্রয়ণ প্রকল্প", StickerCategory.GOV_CARD, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏘", "BG_STORY_HOUSING_SHELTER", listOf("আশ্রয়ণ", "গৃহায়ণ", "পুনর্বাসন ঘর")),
        SeedSpec("rent_crisis", "House Rent Surge", "বাড়িভাড়া ও ভাড়াটিয়া সংকট", StickerCategory.TECH_MONEY, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "💸", "BG_STORY_HOUSING_SHELTER", listOf("বাড়িভাড়া", "ভাড়াটিয়া", "বাসা ভাড়া")),
        SeedSpec("village_tin_house", "Rural Tin-Shed Home", "গ্রামীণ টিনশেড বসতঘর", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏡", "BG_STORY_HOUSING_SHELTER", listOf("টিনশেড ঘর", "গ্রামের বাড়ি", "ভিটেমাটি")),
        SeedSpec("student_hostel", "Student Hostel Dorm", "ছাত্রাবাস ও মেস আবাসন", StickerCategory.SPORTS_EDU, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏫", "BG_STORY_HOUSING_SHELTER", listOf("ছাত্রাবাস", "হল", "মেস", "হোস্টেল")),
        SeedSpec("flood_shelter", "Cyclone Shelter Center", "ঘূর্ণিঝড় আশ্রয়কেন্দ্র", StickerCategory.WATER_SKY, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🛟", "BG_STORY_HOUSING_SHELTER", listOf("আশ্রয়কেন্দ্র", "সাইক্লোন শেল্টার", "নিরাপদ আশ্রয়")),
        SeedSpec("eco_smart_home", "Green Eco Home", "পরিবেশবান্ধব স্মার্ট বাড়ি", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🌿", "BG_STORY_HOUSING_SHELTER", listOf("ইকো হাউস", "স্মার্ট হোম", "নগর পরিকল্পনা")),
        SeedSpec("land_plot", "Residential Plot", "আবাসিক প্লট ও জমি", StickerCategory.BUSINESS_CORP, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "📐", "BG_STORY_HOUSING_SHELTER", listOf("আবাসিক প্লট", "জমি", "রিয়েল এস্টেট")),
        SeedSpec("home_loan", "Housing Bank Loan", "গৃহনির্মাণ ঋণ ও অর্থায়ন", StickerCategory.TECH_MONEY, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏦", "BG_STORY_HOUSING_SHELTER", listOf("গৃহঋণ", "আবাসন ঋণ", "হোম লোন")),
        SeedSpec("construction_brick", "Building Construction", "ভবন নির্মাণ ও রড-সিমেন্ট", StickerCategory.CITY_ROAD, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏗", "BG_STORY_HOUSING_SHELTER", listOf("ভবন নির্মাণ", "নির্মাণ সামগ্রী", "ইট বালু")),
        SeedSpec("slum_upgrade", "Low-Income Housing", "নিম্ন আয়ের নিরাপদ বাসস্থান", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🧱", "BG_STORY_HOUSING_SHELTER", listOf("স্বল্প আয়ের আবাসন", "বস্তি উন্নয়ন", "বাসগৃহ")),
        SeedSpec("fire_safety_bldg", "Building Fire Safety", "ভবনের অগ্নিনিরাপত্তা কোড", StickerCategory.WAR_FIGHT, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🧯", "BG_STORY_HOUSING_SHELTER", listOf("বিল্ডিং কোড", "ভবন নিরাপত্তা", "নকশা")),
        SeedSpec("old_dhaka_heritage", "Heritage Architecture", "ঐতিহ্যবাহী স্থাপত্য ও বাড়ি", StickerCategory.HOUSE_NATURE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🏛", "BG_STORY_HOUSING_SHELTER", listOf("স্থাপত্য", "ঐতিহ্য ভবন", "পুরান ঢাকা")),
        SeedSpec("old_age_home", "Elder Care Home", "প্রবীণ নিবাস ও আশ্রয়", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🤍", "BG_STORY_HOUSING_SHELTER", listOf("প্রবীণ নিবাস", "বৃদ্ধাশ্রম", "আবাস সেবা")),
        SeedSpec("orphanage_shelter", "Child Care Shelter", "শিশু নিবাস ও এতিমখানা", StickerCategory.FAMILY_LIFE, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🫶", "BG_STORY_HOUSING_SHELTER", listOf("শিশু নিবাস", "আবাসিক আশ্রয়")),
        SeedSpec("haor_raised_house", "Haor Flood-Safe House", "হাওর ও চরাঞ্চলের উঁচু বাড়ি", StickerCategory.WATER_SKY, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🌊", "BG_STORY_HOUSING_SHELTER", listOf("উঁচু ভিটা", "চরাঞ্চল বাড়ি", "হাওর আবাসন")),
        SeedSpec("solar_rooftop", "Solar Rooftop Home", "সৌরবিদ্যুৎ ছাদ ও বাড়ি", StickerCategory.ENERGY_INDUSTRY, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "☀", "BG_STORY_HOUSING_SHELTER", listOf("ছাদ বাগান", "সৌর ছাদ", "আধুনিক বাড়ি")),
        SeedSpec("eviction_notice", "Eviction & Demolition", "অবৈধ স্থাপনা ও বসতি উচ্ছেদ", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🚧", "BG_STORY_HOUSING_SHELTER", listOf("উচ্ছেদ অভিযান", "অবৈধ স্থাপনা", "দখলমুক্ত")),
        SeedSpec("key_handover", "New Home Key Handover", "নতুন ঘরের চাবি হস্তান্তর", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.HOUSING_HOME_BLUEPRINT, "🔑", "BG_STORY_HOUSING_SHELTER", listOf("চাবি হস্তান্তর", "নতুন বাড়ি", "স্বপ্নের ঠিকানা"))
    )

    private val roastSeeds = listOf(
        SeedSpec("roast_hypocrite", "Hypocrisy Roast", "ভণ্ডামি ও দ্বিচারিতা রোস্ট", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🔥", "BG_STORY_ROAST_STAGE", listOf("ভণ্ডামি", "দ্বিচারিতা", "রোস্ট", "রোস্টিং স্টাইল")),
        SeedSpec("roast_bluff", "Bluff Master Expose", "চাপাবাজি ও ধাপ্পাবাজি এক্সপোজ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🤡", "BG_STORY_ROAST_STAGE", listOf("চাপাবাজি", "ধাপ্পাবাজি", "গল্পবাজি", "এক্সপোজ")),
        SeedSpec("roast_fake_promise", "Broken Promise Roast", "ভুয়া প্রতিশ্রুতি খোঁচা", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🧢", "BG_STORY_ROAST_STAGE", listOf("ভুয়া প্রতিশ্রুতি", "ভাওতাবাজি", "মিথ্যাচার")),
        SeedSpec("roast_viral_cringe", "Viral Drama Roast", "ভাইরাল নাটকীয়তা পচানো", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🎭", "BG_STORY_ROAST_STAGE", listOf("নাটকীয়তা", "ভাইরাল ট্রল", "পচানো")),
        SeedSpec("roast_logic_fail", "Zero Logic Burn", "যুক্তিহীন কথার কড়া রোস্ট", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🤯", "BG_STORY_ROAST_STAGE", listOf("যুক্তিহীন", "হাঁ হয়ে", "কটাক্ষ")),
        SeedSpec("roast_mic_drop", "Mic Drop Punchline", "মাইক ড্রপ পাঞ্চলাইন", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🎤", "BG_STORY_ROAST_STAGE", listOf("পাঞ্চলাইন", "মাইক ড্রপ", "জবাব")),
        SeedSpec("roast_sarcasm_clap", "Slow Sarcasm Clap", "ব্যঙ্গাত্মক সাবাস তালি", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "👏", "BG_STORY_ROAST_STAGE", listOf("সাবাস", "বাহবা", "তাচ্ছিল্য", "ব্যঙ্গ")),
        SeedSpec("roast_fact_slap", "Fact-Check Burn", "তথ্যপ্রমাণ দিয়ে রোস্ট", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "📌", "BG_STORY_ROAST_STAGE", listOf("ফ্যাক্টচেক রোস্ট", "প্রমাণ সহ", "মুখোশ উন্মোচন")),
        SeedSpec("roast_scam_guru", "Fake Guru Roast", "ভুয়া মোটিভেশনাল গুরু রোস্ট", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "💸", "BG_STORY_ROAST_STAGE", listOf("ভুয়া গুরু", "কোর্স ব্যবসা", "প্রতারক রোস্ট")),
        SeedSpec("roast_media_hype", "Clickbait News Roast", "ক্লিকবেইট থাম্বনেইল রোস্ট", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "📺", "BG_STORY_ROAST_STAGE", listOf("ক্লিকবেইট", "গুজব রোস্ট", "ভুয়া খবর")),
        SeedSpec("roast_traffic_jam", "Civic Chaos Satire", "যানজট ও অব্যবস্থাপনা স্যাটায়ার", StickerCategory.CITY_ROAD, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🚦", "BG_STORY_ROAST_STAGE", listOf("অব্যবস্থাপনা", "রাস্তা খোঁড়া", "স্যাতায়ার")),
        SeedSpec("roast_price_excuse", "Market Syndicate Roast", "বাজার সিন্ডিকেট অজুহাত রোস্ট", StickerCategory.TECH_MONEY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🧅", "BG_STORY_ROAST_STAGE", listOf("সিন্ডিকেট", "অজুহাত", "দাম নিয়ে রোস্ট")),
        SeedSpec("roast_social_showoff", "Showoff Flex Roast", "দেখানোপনা ও ফ্লেক্স রোস্ট", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🕶", "BG_STORY_ROAST_STAGE", listOf("শোঅফ", "ফ্লেক্স", "অহংকার রোস্ট")),
        SeedSpec("roast_celebrity_gossip", "Pop Culture Roast", "তারকা ও শোবিজ ব্যঙ্গ", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🌟", "BG_STORY_ROAST_STAGE", listOf("শোবিজ", "ভাইরাল ক্লিপ", "রোস্ট ভিডিও")),
        SeedSpec("roast_old_clip", "Old Clip Receipt", "পুরোনো ভিডিও ক্লিপ ফাঁস", StickerCategory.TIME_EVENT, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "📼", "BG_STORY_ROAST_STAGE", listOf("পুরোনো ক্লিপ", "রিসিপ্ট", "কথার বরখেলাপ")),
        SeedSpec("roast_excuse_wheel", "Excuse Spinner", "অজুহাতের চাকতি স্যাটায়ার", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🎡", "BG_STORY_ROAST_STAGE", listOf("অজুহাত", "তালবাহানা", "হাস্যকর")),
        SeedSpec("roast_meme_king", "Roast Meme Crown", "মিম রোস্ট সম্রাট", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "👑", "BG_STORY_ROAST_STAGE", listOf("রোস্ট কিং", "মিম", "কমেডি রোস্ট")),
        SeedSpec("roast_red_flag", "Red Flag Alert", "রেড ফ্ল্যাগ সতর্কতা", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🚩", "BG_STORY_ROAST_STAGE", listOf("রেড ফ্ল্যাগ", "সতর্ক", "হুঁশিয়ারি রোস্ট")),
        SeedSpec("roast_keyboard_hero", "Comment Troll Roast", "কমেন্ট বক্স যোদ্ধা রোস্ট", StickerCategory.ALERT_SOCIAL, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "⌨", "BG_STORY_ROAST_STAGE", listOf("কমেন্ট যোদ্ধা", "ট্রলার", "অনলাইন রোস্ট")),
        SeedSpec("roast_finale_burn", "Savage Outro Burn", "চূড়ান্ত রোস্টিং সমাপ্তি", StickerCategory.CARTOON_SPOOKY, AnimatedStickerKind.ROAST_MIC_SPOTLIGHT, "🧨", "BG_STORY_ROAST_STAGE", listOf("চূড়ান্ত খোঁচা", "রোস্টিং শেষ", "কড়া কথা"))
    )

    private val variants = listOf(
        VariantSpec("r01", "Stage Spotlight", "মঞ্চ স্পটলাইট", 0xFFE11D48L, 0xFFFACC15L, StickerMotion.SHAKE, emptyList()),
        VariantSpec("r02", "Editorial Loom", "সম্পাদকীয় বুনন", 0xFFEC4899L, 0xFFFAF5FFL, StickerMotion.FLOAT, emptyList()),
        VariantSpec("r03", "Blueprint Cyan", "ব্লুপ্রিন্ট সায়ান", 0xFF06B6D4L, 0xFFE2E8F0L, StickerMotion.PULSE, emptyList()),
        VariantSpec("r04", "Golden Heritage", "সোনালি ঐতিহ্য", 0xFFF59E0BL, 0xFF101A19L, StickerMotion.GLIDE_RISE, emptyList()),
        VariantSpec("r05", "Crimson Punch", "লাল পাঞ্চ", 0xFFDC2626L, 0xFFFEF08AL, StickerMotion.ZOOM_SLAM, emptyList()),
        VariantSpec("r06", "Neon Satire", "নিয়ন স্যাটায়ার", 0xFF9333EAL, 0xFF22D3EEL, StickerMotion.WIGGLE_JELLY, emptyList()),
        VariantSpec("r07", "Emerald Relief", "সবুজ সহায়তা", 0xFF10B981L, 0xFFFFFFFFL, StickerMotion.BOUNCE, emptyList()),
        VariantSpec("r08", "Warm Terracotta", "ট্যারাকোটা মাটি", 0xFFEA580CL, 0xFFFDE68AL, StickerMotion.FLOAT, emptyList()),
        VariantSpec("r09", "Obsidian Gold", "অবসিডিয়ান গোল্ড", 0xFFCA8A04L, 0xFF0F172AL, StickerMotion.POP_SPRING, emptyList()),
        VariantSpec("r10", "Skyline Slate", "আকাশ স্লেট", 0xFF3B82F6L, 0xFFF8FAFCL, StickerMotion.FLY_ACROSS, emptyList()),
        VariantSpec("r11", "Hot Flame", "আগুনে গ্লো", 0xFFF97316L, 0xFFFEF08AL, StickerMotion.SHAKE, emptyList()),
        VariantSpec("r12", "Comic Pop Pink", "কমিক পিংক", 0xFFF43F5EL, 0xFF38BDF8L, StickerMotion.BOUNCE, emptyList()),
        VariantSpec("r13", "Industrial Steel", "শিল্প স্টিল", 0xFF475569L, 0xFFFACC15L, StickerMotion.PULSE, emptyList()),
        VariantSpec("r14", "Rural Green", "গ্রামীণ সবুজ", 0xFF16A34AL, 0xFFFEF9C3L, StickerMotion.FLOAT, emptyList()),
        VariantSpec("r15", "Neon Glitch", "নিয়ন গ্লিচ", 0xFF7C3AEDL, 0xFFF43F5EL, StickerMotion.SHAKE, emptyList()),
        VariantSpec("r16", "Sky Pulse", "স্কাই পালস", 0xFF0EA5E9L, 0xFFFEF08AL, StickerMotion.HEARTBEAT_DOUBLE, emptyList()),
        VariantSpec("r17", "Flash Contrast", "ফ্ল্যাশ কনট্রাস্ট", 0xFFFBBF24L, 0xFF991B1BL, StickerMotion.ZOOM_SLAM, emptyList()),
        VariantSpec("r18", "Deep Indigo", "গভীর ইনডিগো", 0xFF1E3A8AL, 0xFFE8A548L, StickerMotion.FLOAT, emptyList())
    )

    val entries: List<StickerCatalogEntry> by lazy {
        curated +
            expandSeeds("p34_cloth", clothingSeeds, variants) +
            expandSeeds("p34_house", housingSeeds, variants) +
            expandSeeds("p34_roast", roastSeeds, variants)
    }
}
