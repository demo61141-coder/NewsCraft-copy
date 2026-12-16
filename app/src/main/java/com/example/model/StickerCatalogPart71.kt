package com.example.model

import com.example.model.StickerCatalogFlat2DShared.SeedSpec

/**
 * Policy-Safe Crime News, Investigation, Campus/Student Safety, Domestic Dispute,
 * Protest/Leader Arrest & Theft Pack (Part 71):
 * Strictly symbolic newsroom alert / legal / police / court visuals (zero graphic violence).
 * Covers: college/student safety & assault legal case ("কলেজ ফাঁকি দিয়ে শিক্ষার্থী..."),
 * family money dispute / head injury / police case ("টাকা না দেওয়ায়... মাথায় আঘাত / হত্যা মামলা"),
 * protest & leader arrest ("আন্দোলন নেতা গ্রেফতার"), thief/robber ("চোর"), court/bail/jail.
 */
internal object StickerCatalogPart71 {
    private val crimeLawOrderSeeds: List<SeedSpec> = listOf(
        // Student / Campus Safety, Exploitation & Legal Action (Policy-safe symbolic alert)
        SeedSpec("crm_student_safety_alert", "Student Safety & Legal Alert", "শিক্ষার্থী নিরাপত্তা ও আইনগত ব্যবস্থা", AnimatedStickerKind.STORY_CRIME_CLASH_ALERT, "SAFE", "BG_POLICE_SIREN", listOf("কলেজ ফাঁকি", "স্কুল ফাঁকি", "শিক্ষার্থী প্রতারণা", "ধর্ষণের শিকার", "দর্শন এর সিকার", "ধর্ষণ মামলা", "বয়ফ্রেন্ড প্রতারণা", "নারী নির্যাতন", "ইভটিজিং", "ছাত্রী নিরাপত্তা", "নারী ও শিশু নির্যাতন", "student safety alert", "assault case"), StickerCategory.CRIME_CONFLICT),
        // Family Dispute, Money Conflict, Head Injury & Police Case (Policy-safe)
        SeedSpec("crm_family_dispute_case", "Domestic Dispute & Head Injury", "পারিবারিক কলহ, আঘাত ও হত্যা মামলা", AnimatedStickerKind.STORY_CRIME_CLASH_ALERT, "CASE", "BG_POLICE_SIREN", listOf("টাকা না দেওয়ায়", "বাবাকে হত্যা", "মাথায় আঘাত", "পারিবারিক কলহ", "জমি নিয়ে সংঘর্ষ", "হত্যা মামলা", "খুনের মামলা", "মরদেহ উদ্ধার", "লাশ উদ্ধার", "ময়নাতদন্ত", "domestic dispute case", "head injury", "murder investigation"), StickerCategory.CRIME_CONFLICT),
        // Protest, Movement & Leader Arrest ("আন্দোলন নেতা গ্রেফতার")
        SeedSpec("crm_protest_leader_arrest", "Protest & Leader Arrest", "আন্দোলন ও নেতা গ্রেফতার", AnimatedStickerKind.HANDCUFFS_ARREST, "ARST", "BG_POLICE_SIREN", listOf("আন্দোলন নেতা গ্রেফতার", "নেতা গ্রেফতার", "নেতা গ্রেপ্তার", "আন্দোলন", "বিক্ষোভ মিছিল", "অবরোধ কর্মসূচি", "হরতাল", "ধর্মঘট", "পুলিশি বাধা", "টিয়ারশেল", "আটক নেতা", "protest leader arrest", "demonstration"), StickerCategory.CRIME_CONFLICT),
        SeedSpec("crm_handcuff_detain_raid", "Police Arrest & Remand", "পুলিশের অভিযান, গ্রেফতার ও রিমান্ড", AnimatedStickerKind.HANDCUFFS_ARREST, "RAID", "BG_POLICE_SIREN", listOf("গ্রেফতার", "গ্রেপ্তার", "আটক", "রিমান্ড", "জেলহাজত", "কারাগার", "যৌথ অভিযান", "র‍্যাব অভিযান", "ডিবি পুলিশ", "পিবিআই", "সিআইডি তদন্ত", "police arrest", "remand"), StickerCategory.CRIME_CONFLICT),
        // Thief, Burglary, Snatching, Robbery ("চোর / চুরি / ছিনতাই / ডাকাতি")
        SeedSpec("crm_thief_burglary_alert", "Thief, Burglary & Snatching", "চোর, চুরি, ছিনতাই ও ডাকাতি", AnimatedStickerKind.THIEF_MASKED, "THIF", "BG_POLICE_SIREN", listOf("চোর", "চোর চক্র", "চুরি", "মোটরসাইকেল চুরি", "মোবাইল চোর", "পকেটমার", "সিঁধেল চোর", "ছিনতাই", "ছিনতাইকারী", "ডাকাতি", "ডাকাত দল", "গৃহকর্মী চুরি", "thief", "burglar", "robbery", "snatching"), StickerCategory.CRIME_CONFLICT),
        SeedSpec("crm_teen_gang_clash", "Street Clash & Gang Crackdown", "কিশোর গ্যাং ও সংঘর্ষ দমন", AnimatedStickerKind.STORY_CRIME_CLASH_ALERT, "GANG", "BG_POLICE_SIREN", listOf("কিশোর গ্যাং", "কোপাকুপি", "কুপিয়ে আহত", "ছুরিকাঘাত", "হামলা ও ভাঙচুর", "চাঁদাবাজি", "দখলবাজি", "gang crackdown"), StickerCategory.CRIME_CONFLICT),
        SeedSpec("crm_fraud_scam_cyber", "Fraud, Bribery & Cyber Scam", "প্রতারণা, জালিয়াতি ও সাইবার অপরাধ", AnimatedStickerKind.CAP_LIE_DETECTOR, "SCAM", "BG_CYBER_BLUE", listOf("প্রতারণা", "জালিয়াতি", "চাকরির নামে প্রতারণা", "বিকাশ প্রতারণা", "হানি ট্র্যাপ", "ব্ল্যাকমেইল", "সাইবার অপরাধ", "হ্যাকিং", "জাল টাকা", "ঘুষ ও দুর্নীতি", "দুদক মামলা", "cyber crime", "fraud scam"), StickerCategory.CRIME_CONFLICT),
        SeedSpec("crm_drugs_smuggling", "Anti-Narcotics & Smuggling", "মাদক উদ্ধার ও চোরাচালান দমন", AnimatedStickerKind.SHIELD_DEFENSE, "DRUG", "BG_POLICE_SIREN", listOf("মাদক উদ্ধার", "ইয়াবা উদ্ধার", "ফেনসিডিল", "স্বর্ণ চোরাচালান", "মানবপাচার", "মাদকবিরোধী অভিযান", "anti narcotics"), StickerCategory.CRIME_CONFLICT),
        SeedSpec("crm_court_verdict_law", "Court Verdict, Bail & Lawyer", "আদালত, রায়, জামিন ও আইনজীবী", AnimatedStickerKind.COURT_JUSTICE, "LAW", "BG_COURT_SLATE", listOf("আদালত", "হাইকোর্ট", "সুপ্রিম কোর্ট", "বিচারক", "রায় ঘোষণা", "জামিন", "যাবজ্জীবন", "ফাঁসির রায়", "মামলা দায়ের", "চার্জশিট", "আইনজীবী", "court verdict", "high court"), StickerCategory.GOV_CARD),
        SeedSpec("crm_cctv_forensic_clue", "CCTV Footage & Forensics", "সিসিটিভি ফুটেজ ও ফরেনসিক সূত্র", AnimatedStickerKind.MAGNIFY_INSPECT, "CCTV", "BG_DOC_ARCHIVE_ROYAL", listOf("সিসিটিভি ফুটেজ", "ভিডিও ভাইরাল", "ফরেনসিক রিপোর্ট", "ডিএনএ পরীক্ষা", "কল লিস্ট", "আলামত উদ্ধার", "প্রত্যক্ষদর্শী", "cctv footage", "forensics"), StickerCategory.CRIME_CONFLICT)
    )

    val entries: List<StickerCatalogEntry> by lazy {
        StickerCatalogFlat2DShared.expandCompactSeeds("crm71", crimeLawOrderSeeds, StickerCategory.CRIME_CONFLICT)
    }
}
