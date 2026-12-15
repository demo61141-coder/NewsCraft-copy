package com.example.model

/**
 * Part 7 (220 Entries): মানুষ (People, Citizens, Professions) + চাকু (Knife/Weapons/Crime) + মারামারি (Fighting/Brawl/Clashes).
 */
object StickerCatalogPart7 {
    val entries: List<StickerCatalogEntry> by lazy {
        val raw = listOf(
            // Knife (চাকু), Crime & Fighting (মারামারি) Priority Entries (12)
            sEntry("crm_knife_attack", "Knife Attack Alert", "চাকু / ছুরিকাঘাত", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.KNIFE_DAGGER, "KNIFE", 0xFFEF4444, 0xFFFACC15, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("knife", "stab", "চাকু", "ছুরি", "ছুরিকাঘাত", "কোপ", "ধারালো অস্ত্র")),
            sEntry("crm_chapati", "Cleaver / Local Weapon", "চাপাতি ও দেশীয় অস্ত্র", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.KNIFE_DAGGER, "ARMS", 0xFFDC2626, 0xFFCBD5E1, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("chopper", "machete", "চাপাতি", "রামদা", "দেশীয় অস্ত্র", "চাকু")),
            sEntry("crm_snatching", "Knife Snatching", "চাকু ধরে ছিনতাই", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.KNIFE_DAGGER, "SNATCH", 0xFFE11D48, 0xFFF59E0B, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("snatch", "mug", "ছিনতাই", "চাকু", "ডাকাতি", "সন্ত্রাস")),
            sEntry("crm_brawl_fight", "Street Brawl", "মারামারি ও হাতাহাতি", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.PUNCH_BRAWL, "BRAWL", 0xFFEF4444, 0xFFF59E0B, sceneBgTheme = "BG_BRAWL_IMPACT", keywords = listOf("fight", "brawl", "মারামারি", "হাতাহাতি", "ঘুষি", "লাঠিসোটা", "সংঘর্ষ")),
            sEntry("crm_mob_clash", "Two-Group Clash", "দুই পক্ষের মারামারি", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.PUNCH_BRAWL, "CLASH", 0xFFDC2626, 0xFF38BDF8, sceneBgTheme = "BG_BRAWL_IMPACT", keywords = listOf("clash", "group fight", "ধাওয়া", "পাল্টা ধাওয়া", "মারামারি", "সংঘর্ষ")),
            sEntry("crm_vandalism", "Chaos & Vandalism", "ভাঙচুর ও তাণ্ডব", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.FIGHT_CLASH, "CHAOS", 0xFFE11D48, 0xFFFACC15, sceneBgTheme = "BG_BRAWL_IMPACT", keywords = listOf("vandalism", "riot", "ভাঙচুর", "তাণ্ডব", "দাঙ্গা", "মারামারি")),
            sEntry("crm_arrest_cuffs", "Police Arrest", "পুলিশি গ্রেপ্তার", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.HANDCUFFS_ARREST, "ARREST", 0xFF2563EB, 0xFFFACC15, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("arrest", "police", "গ্রেপ্তার", "আটক", "হাতকড়া", "অপরাধী")),
            sEntry("crm_cctv_evidence", "CCTV Footage", "সিসিটিভি ফুটেজ", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.CCTV_CAMERA, "CCTV", 0xFF06B6D4, 0xFFEF4444, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("cctv", "footage", "সিসিটিভি", "ফুটেজ", "প্রমাণ", "তদন্ত")),
            sEntry("crm_999", "999 Emergency Call", "৯৯৯ জরুরি সেবা", StickerCategory.CRIME_CONFLICT, AnimatedStickerKind.BREAKING_SIREN, "999", 0xFFEF4444, 0xFF38BDF8, sceneBgTheme = "BG_CRIME_SIREN", keywords = listOf("999", "emergency", "৯৯৯", "জরুরি", "পুলিশ")),
            sEntry("pplx_man_citizen", "Citizen / Person", "সাধারণ মানুষ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.MAN_ANCHOR, "MAN", 0xFF2563EB, 0xFF38BDF8, sceneBgTheme = "BG_PEOPLE_COMMUNITY", keywords = listOf("man", "person", "মানুষ", "লোক", "ব্যক্তি", "নাগরিক")),
            sEntry("pplx_woman", "Woman / Mother", "নারী ও মা", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.WOMAN_PERSON, "WOMAN", 0xFFEC4899, 0xFFFACC15, sceneBgTheme = "BG_PEOPLE_COMMUNITY", keywords = listOf("woman", "mother", "নারী", "মহিলা", "মা", "মানুষ")),
            sEntry("pplx_family", "Family & Child", "পরিবার ও মানুষ", StickerCategory.PEOPLE_NEWS, AnimatedStickerKind.FAMILY_GROUP, "FAM", 0xFF10B981, 0xFFFACC15, sceneBgTheme = "BG_PEOPLE_COMMUNITY", keywords = listOf("family", "people", "পরিবার", "শিশু", "মানুষ", "স্বজন"))
        )

        // 104 People (মানুষ) items across diverse professions & social roles
        val peopleTopics = listOf(
            Triple("সাধারণ জনগণ", "Public Citizen", listOf("people", "citizen", "মানুষ", "জনগণ", "নাগরিক")),
            Triple("শ্রমিক ও মজুর", "Daily Worker", listOf("worker", "labor", "শ্রমিক", "মজুর", "মানুষ")),
            Triple("নির্মাণকর্মী", "Construction Crew", listOf("mason", "নির্মাণকর্মী", "রাজমিস্ত্রি", "শ্রমিক")),
            Triple("গার্মেন্টস কর্মী", "Garment Worker", listOf("garment worker", "গার্মেন্টস কর্মী", "শ্রমিক", "নারী")),
            Triple("রিকশাচালক", "Rickshaw Puller", listOf("rickshaw", "রিকশাচালক", "চালক", "মানুষ")),
            Triple("প্রবাসী কর্মী", "Migrant Worker", listOf("migrant", "প্রবাসী", "রেমিট্যান্স", "মানুষ")),
            Triple("চিকিৎসক ও ডাক্তার", "Medical Doctor", listOf("doctor", "ডাক্তার", "চিকিৎসক", "মানুষ")),
            Triple("নার্স ও সেবিকা", "Hospital Nurse", listOf("nurse", "নার্স", "স্বাস্থ্যকর্মী", "নারী")),
            Triple("শিক্ষার্থী ও ছাত্র", "Campus Student", listOf("student", "ছাত্র", "শিক্ষার্থী", "তরুণ")),
            Triple("শিক্ষক ও গুরুজন", "School Teacher", listOf("teacher", "শিক্ষক", "অধ্যাপক", "মানুষ")),
            Triple("সাংবাদিক ও ক্যামেরা", "Field Journalist", listOf("journalist", "সাংবাদিক", "রিপোর্টার", "মিডিয়া")),
            Triple("আইনজীবী ও বিচারক", "Lawyer Counsel", listOf("lawyer", "উকিল", "আইনজীবী", "বিচার")),
            Triple("ট্রাফিক পুলিশ", "Traffic Officer", listOf("traffic police", "ট্রাফিক", "পুলিশ", "সড়ক")),
            Triple("ফায়ার ফাইটার", "Firefighter Crew", listOf("firefighter", "ফায়ার কর্মী", "দমকল", "উদ্ধার")),
            Triple("কৃষক ও চাষি", "Village Farmer", listOf("farmer", "কৃষক", "চাষি", "গ্রাম")),
            Triple("যাত্রী ও পথচারী", "Commuter Crowd", listOf("passenger", "যাত্রী", "পথচারী", "মানুষ")),
            Triple("ভুক্তভোগী পরিবার", "Affected Family", listOf("victim", "ভুক্তভোগী", "পরিবার", "মানুষ")),
            Triple("স্বেচ্ছাসেবক দল", "Volunteer Team", listOf("volunteer", "স্বেচ্ছাসেবক", "মানবতা", "সাহায্য")),
            Triple("প্রবীণ নাগরিক", "Senior Citizen", listOf("elderly", "প্রবীণ", "বৃদ্ধ", "মানুষ")),
            Triple("তরুণ প্রজন্ম", "Youth Voice", listOf("youth", "তরুণ", "যুবসমাজ", "মানুষ")),
            Triple("দোকানদার ও ক্রেতা", "Shopkeeper Buyer", listOf("buyer", "ক্রেতা", "বিক্রেতা", "দোকান")),
            Triple("ইঞ্জিনিয়ার ও টেক", "Tech Engineer", listOf("engineer", "প্রকৌশলী", "ইঞ্জিনিয়ার")),
            Triple("মা ও শিশু", "Mother & Child", listOf("mother", "child", "মা", "শিশু")),
            Triple("ব্যবসায়ী সমাজ", "Business Person", listOf("businessman", "ব্যবসায়ী", "উদ্যোক্তা")),
            Triple("ক্ষুদ্র ব্যবসায়ী", "Street Vendor", listOf("vendor", "হকার", "ক্ষুদ্র ব্যবসায়ী")),
            Triple("ভোটার ও জনতা", "Voter Queue", listOf("voter", "ভোটার", "জনতা", "মানুষ"))
        )
        val peopleKinds = listOf(
            AnimatedStickerKind.MAN_ANCHOR,
            AnimatedStickerKind.WOMAN_PERSON,
            AnimatedStickerKind.FAMILY_GROUP,
            AnimatedStickerKind.WORKER_HELMET,
            AnimatedStickerKind.DOCTOR_NURSE,
            AnimatedStickerKind.STUDENT_YOUTH,
            AnimatedStickerKind.CROWD_PEOPLE
        )
        val peopleModes = listOf("Voice" to "কণ্ঠ", "Story" to "গল্প", "Focus" to "ফোকাস", "Team" to "দল")

        val peopleEntries = buildList {
            peopleTopics.forEachIndexed { i, (bn, en, kws) ->
                peopleModes.forEachIndexed { m, (mEn, mBn) ->
                    val num = i * 4 + m + 1
                    add(
                        sEntry(
                            id = "pplx_x_$num",
                            title = "$en $mEn",
                            bnTitle = "$bn $mBn",
                            category = StickerCategory.PEOPLE_NEWS,
                            baseKind = peopleKinds[(i + m) % peopleKinds.size],
                            emblem = "PPL-$num",
                            primaryArgb = if (m % 2 == 0) 0xFF2563EB else 0xFFEC4899,
                            accentArgb = if (m % 2 == 0) 0xFF38BDF8 else 0xFFFACC15,
                            sceneBgTheme = "BG_PEOPLE_COMMUNITY",
                            keywords = kws + listOf("মানুষ", "people")
                        )
                    )
                }
            }
        } // 26 * 4 = 104 entries

        // 104 Crime, Knife (চাকু) & Fighting (মারামারি) items
        val crimeTopics = listOf(
            Triple("চাকু ও ছিনতাই", "Knife Snatching", listOf("knife", "চাকু", "ছুরি", "ছিনতাই")),
            Triple("মারামারি ও কোপ", "Brawl & Stab", listOf("brawl", "stab", "মারামারি", "চাকু", "কোপ")),
            Triple("হাতাহাতি সংঘর্ষ", "Fist Scuffle", listOf("scuffle", "হাতাহাতি", "মারামারি", "ঘুষি")),
            Triple("লাঠিসোটা হামলা", "Stick Assault", listOf("assault", "লাঠিসোটা", "হামলা", "মারামারি")),
            Triple("কিশোর গ্যাং", "Gang Violence", listOf("gang", "কিশোর গ্যাং", "চাকু", "হামলা")),
            Triple("ধাওয়া-পাল্টা ধাওয়া", "Street Chase", listOf("chase", "ধাওয়া", "সংঘর্ষ", "মারামারি")),
            Triple("গণপিটুনি ঘটনা", "Mob Justice", listOf("mob", "গণপিটুনি", "মারধর", "জনতা")),
            Triple("দেশীয় অস্ত্র উদ্ধার", "Weapon Seized", listOf("weapon", "দেশীয় অস্ত্র", "চাকু", "চাপাতি")),
            Triple("ডাকাতি ও লুট", "Armed Robbery", listOf("robbery", "ডাকাতি", "চুরি", "অস্ত্র")),
            Triple("চাঁদাবাজি চক্র", "Extortion Gang", listOf("extortion", "চাঁদাবাজি", "হুমকি")),
            Triple("রক্তাক্ত জখম", "Bloody Injury", listOf("blood", "রক্তাক্ত", "আহত", "কোপ")),
            Triple("মাদক বিরোধী অভিযান", "Anti-Drug Raid", listOf("drug raid", "মাদক", "অভিযান", "গ্রেপ্তার")),
            Triple("অপহরণ ও উদ্ধার", "Kidnap Rescue", listOf("kidnap", "অপহরণ", "মুক্তিপণ", "উদ্ধার")),
            Triple("হত্যাকাণ্ড তদন্ত", "Murder Probe", listOf("murder", "হত্যা", "খুন", "তদন্ত")),
            Triple("গ্রেপ্তার ও হাতকড়া", "Suspect Arrested", listOf("arrest", "গ্রেপ্তার", "হাতকড়া", "আসামি")),
            Triple("রিমান্ড ও জিজ্ঞাসাবাদ", "Police Remand", listOf("remand", "রিমান্ড", "জিজ্ঞাসাবাদ", "থানা")),
            Triple("সিসিটিভি শনাক্ত", "CCTV Suspect", listOf("cctv", "সিসিটিভি", "শনাক্ত", "ভিডিও")),
            Triple("র‍্যাব ও পুলিশ", "Joint Force", listOf("rab", "police", "র‍্যাব", "পুলিশ", "অভিযান")),
            Triple("ভাঙচুর ও অগ্নিসংযোগ", "Arson & Clash", listOf("arson", "ভাঙচুর", "আগুন", "মারামারি")),
            Triple("অভিযোগ ও মামলা", "Police FIR Case", listOf("fir", "case", "মামলা", "থানা", "অভিযোগ")),
            Triple("কারাগার ও জেল", "Prison Custody", listOf("jail", "prison", "কারাগার", "জেলহাজত")),
            Triple("চোরাচালান আটক", "Smuggling Bust", listOf("smuggling", "চোরাচালান", "সীমান্ত", "আটক")),
            Triple("পারিবারিক কলহ", "Domestic Dispute", listOf("dispute", "কলহ", "বিবাদ", "মারামারি")),
            Triple("জমি নিয়ে সংঘর্ষ", "Land Clash", listOf("land clash", "জমি বিরোধ", "মারামারি")),
            Triple("নিরাপত্তা টহল", "Night Patrol", listOf("patrol", "টহল", "নিরাপত্তা", "পুলিশ")),
            Triple("ক্রাইম রিপোর্ট", "Crime Alert", listOf("crime", "অপরাধ", "সন্ত্রাস", "চাকু"))
        )
        val crimeKinds = listOf(
            AnimatedStickerKind.KNIFE_DAGGER,
            AnimatedStickerKind.PUNCH_BRAWL,
            AnimatedStickerKind.HANDCUFFS_ARREST,
            AnimatedStickerKind.CCTV_CAMERA,
            AnimatedStickerKind.FIGHT_CLASH,
            AnimatedStickerKind.SHIELD_DEFENSE
        )
        val crimeModes = listOf("Alert" to "অ্যালার্ট", "Case" to "ঘটনা", "Raid" to "অভিযান", "Desk" to "ডেস্ক")

        val crimeEntries = buildList {
            crimeTopics.forEachIndexed { i, (bn, en, kws) ->
                crimeModes.forEachIndexed { m, (mEn, mBn) ->
                    val num = i * 4 + m + 1
                    add(
                        sEntry(
                            id = "crm_x_$num",
                            title = "$en $mEn",
                            bnTitle = "$bn $mBn",
                            category = StickerCategory.CRIME_CONFLICT,
                            baseKind = crimeKinds[(i + m) % crimeKinds.size],
                            emblem = "CRM-$num",
                            primaryArgb = if (m % 2 == 0) 0xFFEF4444 else 0xFF2563EB,
                            accentArgb = 0xFFFACC15,
                            sceneBgTheme = if (i % 2 == 0) "BG_CRIME_SIREN" else "BG_BRAWL_IMPACT",
                            keywords = kws + listOf("crime", "চাকু", "মারামারি")
                        )
                    )
                }
            }
        } // 26 * 4 = 104 entries

        raw + peopleEntries + crimeEntries // 12 + 104 + 104 = 220 entries
    }
}
