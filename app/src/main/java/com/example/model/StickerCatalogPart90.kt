package com.example.model

import com.example.engine.BangladeshGeoAtlas
import com.example.engine.BdDivision

/**
 * Curated high-utility Bangladesh News Resource Pack:
 * - Full Bangladesh Map (64 districts + 8 divisions overview)
 * - All 8 Divisions individually searchable & insertable
 * - All 64 Districts individually searchable & insertable (renders exact district highlighted on BD map)
 * - 36 Bangladesh Administration, Law Enforcement, Arrest, Court, Emergency & News Emoji/Info Badges
 */
object StickerCatalogPart90 {

    val entries: List<StickerCatalogEntry> by lazy {
        val list = ArrayList<StickerCatalogEntry>(120)

        // 1. Full Bangladesh Map (64 districts + 8 divisions)
        list.add(
            StickerCatalogEntry(
                id = "bd_map_full_64",
                title = "Bangladesh Full Map (64 Districts)",
                bnTitle = "বাংলাদেশ সম্পূর্ণ ম্যাপ (৬৪ জেলা)",
                baseKind = AnimatedStickerKind.BD_DISTRICT_MAP_PIN,
                category = StickerCategory.BD_MAP_ADMIN_NEWS,
                keywords = listOf("bangladesh map", "bd map", "64 districts", "full map", "বাংলাদেশ ম্যাপ", "বাংলাদেশের মানচিত্র", "৬৪ জেলা", "সারা দেশ", "৮ বিভাগ"),
                motion = StickerMotion.PULSE,
                badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                sceneBgTheme = "BG_FACT_OBSIDIAN_RADAR"
            )
        )

        // 2. All 8 Divisions
        BdDivision.entries.forEach { div ->
            list.add(
                StickerCatalogEntry(
                    id = "bd_div_${div.name.lowercase()}",
                    title = "${div.enName} Division Map",
                    bnTitle = "${div.bnName} ম্যাপ",
                    baseKind = AnimatedStickerKind.BD_DISTRICT_MAP_PIN,
                    category = StickerCategory.BD_MAP_ADMIN_NEWS,
                    keywords = listOf(div.enName.lowercase(), "${div.enName.lowercase()} division", div.bnName, div.bnName.replace(" বিভাগ", ""), "বিভাগ", "ম্যাপ") + div.aliases,
                    motion = StickerMotion.PULSE,
                    badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                    sceneBgTheme = "BG_FACT_OBSIDIAN_RADAR"
                )
            )
        }

        // 3. All 64 Districts (each id = "bd_dist_*" renders that exact district highlighted on full BD map!)
        BangladeshGeoAtlas.districts.forEach { dist ->
            list.add(
                StickerCatalogEntry(
                    id = dist.id,
                    title = "${dist.enName} District (${dist.division.enName})",
                    bnTitle = "${dist.bnName} জেলা (${dist.division.bnName.replace(" বিভাগ", "")})",
                    baseKind = AnimatedStickerKind.BD_DISTRICT_MAP_PIN,
                    category = StickerCategory.BD_MAP_ADMIN_NEWS,
                    keywords = listOf(
                        dist.bnName,
                        "${dist.bnName} জেলা",
                        dist.enName.lowercase(),
                        "${dist.enName.lowercase()} district",
                        dist.division.bnName,
                        "জেলা",
                        "ম্যাপ"
                    ) + dist.aliases,
                    motion = StickerMotion.PULSE,
                    badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                    sceneBgTheme = "BG_FACT_OBSIDIAN_RADAR"
                )
            )
        }

        // 4. Bangladesh Administration, Police, Arrest, Court, Emergency & News Emoji Badges (36 items)
        val adminBadges = listOf(
            Triple("bd_news_police", "বাংলাদেশ পুলিশ 👮", listOf("bangladesh police", "police", "পুলিশ", "থানা পুলিশ", "আইনশৃঙ্খলা", "ডিএমপি", "dmp")),
            Triple("bd_news_arrest", "গ্রেপ্তার ও হাতকড়া 🚔", listOf("arrest", "handcuffs", "গ্রেপ্তার", "আটক", "হাতকড়া", "আসামি আটক", "ধরা পড়েছে")),
            Triple("bd_news_rab", "র‍্যাব অভিযান 🛡️", listOf("rab", "rab raid", "র‍্যাব", "র্যাব", "র‍্যাব অভিযান", "যৌথ অভিযান")),
            Triple("bd_news_pbi", "পিবিআই তদন্ত 🔍", listOf("pbi", "cid", "investigation", "পিবিআই", "সিআইডি", "তদন্ত", "রহস্য উদ্ঘাটন")),
            Triple("bd_news_db_police", "ডিবি পুলিশ অভিযান 👮", listOf("db police", "detective branch", "ডিবি", "ডিবি পুলিশ", "গোয়েন্দা পুলিশ")),
            Triple("bd_news_thana", "থানা ও জিডি/মামলা 📋", listOf("thana", "police station", "gd", "থানা", "মামলা", "জিডি", "অভিযোগ")),
            Triple("bd_news_bgb", "বিজিবি ও সীমান্ত 🪖", listOf("bgb", "border guard", "বিজিবি", "সীমান্ত", "সীমান্তরক্ষী", "পুশইন", "চোরাচালান")),
            Triple("bd_news_army", "বাংলাদেশ সেনাবাহিনী ⭐", listOf("bangladesh army", "army", "সেনাবাহিনী", "যৌথ বাহিনী", "সশস্ত্র বাহিনী")),
            Triple("bd_news_navy", "নৌবাহিনী ও কোস্ট গার্ড ⚓", listOf("bangladesh navy", "coast guard", "নৌবাহিনী", "কোস্ট গার্ড", "সমুদ্রসীমা")),
            Triple("bd_news_airforce", "বাংলাদেশ বিমান বাহিনী ✈️", listOf("bangladesh air force", "baf", "বিমান বাহিনী", "আকাশসীমা", "যুদ্ধবিমান")),
            Triple("bd_news_secretariat", "বাংলাদেশ সচিবালয় 🏛️", listOf("secretariat", "ministry", "সচিবালয়", "মন্ত্রণালয়", "উপদেষ্টা", "মন্ত্রিপরিষদ", "প্রজ্ঞাপন")),
            Triple("bd_news_dc_office", "জেলা প্রশাসন / ডিসি অফিস 🏛️", listOf("dc office", "district administration", "জেলা প্রশাসন", "জেলা প্রশাসক", "ডিসি অফিস", "ম্যাজিস্ট্রেট", "ভ্রাম্যমাণ আদালত")),
            Triple("bd_news_uno", "উপজেলা প্রশাসন / ইউএনও 🏛️", listOf("uno", "upazila", "উপজেলা", "ইউএনও", "প্রশাসন", "উপজেলা পরিষদ")),
            Triple("bd_news_parliament", "জাতীয় সংসদ ভবন 🏢", listOf("parliament", "jatiya sangsad", "জাতীয় সংসদ", "সংসদ ভবন", "আইন পাস", "বাজেট")),
            Triple("bd_news_court", "আদালত ও বিচারকের রায় ⚖️", listOf("court", "verdict", "high court", "supreme court", "আদালত", "হাইকোর্ট", "সুপ্রিম কোর্ট", "বিচারক", "রায়", "জামিন")),
            Triple("bd_news_prison", "কারাগার, রিমান্ড ও আসামি ⛓️", listOf("prison", "jail", "remand", "কারাগার", "জেলহাজত", "রিমান্ড", "আসামি", "প্রিজন ভ্যান")),
            Triple("bd_news_acc", "দুদক ও দুর্নীতি অভিযান 🚫", listOf("acc", "dudok", "corruption", "দুদক", "দুর্নীতি", "ঘুষ", "অবৈধ সম্পদ", "অর্থপাচার")),
            Triple("bd_news_election", "নির্বাচন কমিশন ও ভোট 🗳️", listOf("election commission", "vote", "নির্বাচন", "নির্বাচন কমিশন", "ভোট", "ব্যালট", "তফসিল")),
            Triple("bd_news_case_file", "মামলা, এফআইআর ও চার্জশিট 📋", listOf("chargesheet", "fir", "case file", "মামলা", "চার্জশিট", "অভিযোগপত্র", "এফআইআর")),
            Triple("bd_news_drug_raid", "মাদক উদ্ধার অভিযান 💊", listOf("drug raid", "yaba", "narcotics", "মাদক", "ইয়াবা", "ফেনসিডিল", "গাঁজা", "মাদক উদ্ধার")),
            Triple("bd_news_999", "৯৯৯ জরুরি সেবা 🚨", listOf("999", "emergency", "৯৯৯", "জরুরি সেবা", "হেল্পলাইন", "সতর্কতা")),
            Triple("bd_news_fire", "ফায়ার সার্ভিস উদ্ধার 🚒", listOf("fire service", "fire", "ফায়ার সার্ভিস", "অগ্নিকাণ্ড", "আগুন", "উদ্ধার অভিযান")),
            Triple("bd_news_hospital", "হাসপাতাল ও অ্যাম্বুলেন্স 🚑", listOf("hospital", "ambulance", "medical", "হাসপাতাল", "অ্যাম্বুলেন্স", "চিকিৎসা", "ডাক্তার", "আহত")),
            Triple("bd_news_flood", "বন্যা ও ঘূর্ণিঝড় সতর্কতা 🌊", listOf("flood", "cyclone", "weather", "বন্যা", "ঘূর্ণিঝড়", "আবহাওয়া", "সতর্ক সংকেত", "নদীভাঙন")),
            Triple("bd_news_market", "বাজার দর ও দ্রব্যমূল্য 💰", listOf("market price", "inflation", "taka", "বাজার দর", "দ্রব্যমূল্য", "দাম বেড়েছে", "মূল্যস্ফীতি", "টাকা")),
            Triple("bd_news_power", "বিদ্যুৎ, গ্যাস ও জ্বালানি ⚡", listOf("electricity", "gas", "power", "বিদ্যুৎ", "লোডশেডিং", "গ্যাস সংকট", "জ্বালানি তেল")),
            Triple("bd_news_metro_bridge", "মেট্রোরেল, পদ্মা সেতু ও সড়ক 🚆", listOf("metro rail", "padma bridge", "highway", "মেট্রোরেল", "পদ্মা সেতু", "মহাসড়ক", "যানজট")),
            Triple("bd_news_education", "শিক্ষা, স্কুল-কলেজ ও পরীক্ষা 🎓", listOf("education", "exam", "school", "শিক্ষা", "পরীক্ষা", "ফলাফল", "ভর্তি", "বিশ্ববিদ্যালয়")),
            Triple("bd_news_remittance", "প্রবাসী, রেমিট্যান্স ও বিমানবন্দর 🛫", listOf("remittance", "expat", "airport", "প্রবাসী", "রেমিট্যান্স", "বিমানবন্দর", "ভিসা", "পাসপোর্ট")),
            Triple("bd_news_agriculture", "কৃষি, কৃষক ও ধান-ফসল 🌾", listOf("agriculture", "farmer", "harvest", "কৃষি", "কৃষক", "ধান", "ফসল", "সার")),
            Triple("bd_news_protest", "বিক্ষোভ, মানববন্ধন ও সমাবেশ 📢", listOf("protest", "rally", "human chain", "বিক্ষোভ", "মানববন্ধন", "সমাবেশ", "অবরোধ", "আন্দোলন")),
            Triple("bd_news_breaking_bd", "বাংলাদেশ ব্রেকিং তথ্য 🇧🇩", listOf("bangladesh news", "bd update", "বাংলাদেশ সংবাদ", "জাতীয় খবর", "জরুরি আপডেট")),
            Triple("bd_news_bribe_alert", "ঘুষ ও জালিয়াতি সতর্কতা 🚫", listOf("bribe", "fraud", "scam", "ঘুষ", "জালিয়াতি", "প্রতারণা", "অনিয়ম")),
            Triple("bd_news_crime_scene", "ক্রাইম সিন ও ফরেনসিক 🔍", listOf("crime scene", "forensic", "autopsy", "ক্রাইম সিন", "ময়নাতদন্ত", "লাশ উদ্ধার", "হত্যা")),
            Triple("bd_news_cyber_police", "সাইবার পুলিশ ও অনলাইন সুরক্ষা 🛡️", listOf("cyber police", "hacking", "সাইবার পুলিশ", "অনলাইন প্রতারণা", "হ্যাকিং", "গুজব")),
            Triple("bd_news_bank_econ", "বাংলাদেশ ব্যাংক ও অর্থনীতি 💰", listOf("bangladesh bank", "dollar", "reserve", "বাংলাদেশ ব্যাংক", "ডলার", "রিজার্ভ", "ব্যাংক খাত"))
        )

        adminBadges.forEach { (id, bnTitle, kws) ->
            list.add(
                StickerCatalogEntry(
                    id = id,
                    title = kws.first().replaceFirstChar { it.uppercase() },
                    bnTitle = bnTitle,
                    baseKind = AnimatedStickerKind.BD_ADMIN_NEWS_EMOJI,
                    category = StickerCategory.BD_MAP_ADMIN_NEWS,
                    keywords = kws,
                    motion = StickerMotion.POP_SPRING,
                    badgeStyle = StickerBadgeStyle.CORE_VECTOR,
                    sceneBgTheme = "BG_FACT_OBSIDIAN_RADAR"
                )
            )
        }

        list
    }
}
