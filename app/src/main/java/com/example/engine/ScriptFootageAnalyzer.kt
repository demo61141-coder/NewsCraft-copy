package com.example.engine

import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.StickerCatalogRegistry
import com.example.model.SubtitleCue
import java.util.UUID

enum class ShotMediaSuggestionType(val bnLabel: String) {
    PHOTO_OR_GIF("ফটো / GIF"),
    LOGO_OR_PNG("লোগো / PNG"),
    PERSON_PHOTO("ব্যক্তির ছবি")
}

data class ScriptFootageShot(
    val id: String = UUID.randomUUID().toString(),
    val index: Int,
    val startMs: Long,
    val endMs: Long,
    val scriptText: String,
    val visualNeedTitle: String,
    val searchQueryEn: String,
    val searchQueryBn: String,
    val recommendedType: ShotMediaSuggestionType,
    val recommendedRole: CustomAssetRole,
    val autoTags: List<String>,
    val assignedMediaUri: String? = null,
    val assignedAssetId: String? = null,
    val assignedAssetName: String? = null,
    val assignedIsVideo: Boolean = false,
    val assignedIsGif: Boolean = false,
    val assignedRole: CustomAssetRole = recommendedRole,
    val isAutoMatchedFromVault: Boolean = false
) {
    val durationMs: Long get() = (endMs - startMs).coerceAtLeast(500L)
    val isFilled: Boolean get() = !assignedMediaUri.isNullOrBlank()
}

private data class VisualConceptRule(
    val triggers: List<String>,
    val bnVisualNeed: String,
    val enQuery: String,
    val bnQuery: String,
    val mediaType: ShotMediaSuggestionType = ShotMediaSuggestionType.PHOTO_OR_GIF,
    val role: CustomAssetRole = CustomAssetRole.BACKGROUND_SCENE,
    val extraTags: List<String> = emptyList()
)

/**
 * Analyzes SRT, JSON, or plain Text scripts into an exact-timestamped Visual Shot-List
 * with ready-to-copy Google Images/GIF search keywords (English + Bengali), recommended
 * visual role, and automatic matching against the user's reusable CustomTaggedAsset vault.
 */
object ScriptFootageAnalyzer {

    private val conceptRules: List<VisualConceptRule> = listOf(
        // Law Enforcement, Arrest, Crime, Investigation
        VisualConceptRule(
            triggers = listOf("গ্রেপ্তার", "গ্রেফতার", "আটক", "হাতকড়া", "আসামি", "ধরা পড়েছে", "arrest", "handcuffs"),
            bnVisualNeed = "পুলিশ গ্রেপ্তার / হাতকড়া দৃশ্য",
            enQuery = "Bangladesh police arrest handcuffs news photo",
            bnQuery = "পুলিশ গ্রেপ্তার আসামি বাংলাদেশ",
            extraTags = listOf("গ্রেপ্তার", "আটক", "হাতকড়া", "পুলিশ")
        ),
        VisualConceptRule(
            triggers = listOf("র‍্যাব", "র্যাব", "rab"),
            bnVisualNeed = "র‍্যাব অভিযান / লোগো ও ফুটেজ",
            enQuery = "RAB Bangladesh Rapid Action Battalion raid photo",
            bnQuery = "র‍্যাব অভিযান বাংলাদেশ",
            extraTags = listOf("র‍্যাব", "র্যাব", "অভিযান")
        ),
        VisualConceptRule(
            triggers = listOf("ডিবি", "পিবিআই", "সিআইডি", "তদন্ত", "গোয়েন্দা", "investigation", "pbi", "cid"),
            bnVisualNeed = "পুলিশ / পিবিআই / ডিবি তদন্ত দৃশ্য",
            enQuery = "police investigation detective forensic news photo",
            bnQuery = "পিবিআই ডিবি পুলিশ তদন্ত বাংলাদেশ",
            extraTags = listOf("তদন্ত", "পিবিআই", "ডিবি", "সিআইডি")
        ),
        VisualConceptRule(
            triggers = listOf("পুলিশ", "থানা", "ডিএমপি", "আইনশৃঙ্খলা", "police", "dmp"),
            bnVisualNeed = "বাংলাদেশ পুলিশ / টহল দৃশ্য",
            enQuery = "Bangladesh police patrol vehicle news photo",
            bnQuery = "বাংলাদেশ পুলিশ থানা টহল",
            extraTags = listOf("পুলিশ", "থানা", "ডিএমপি")
        ),
        VisualConceptRule(
            triggers = listOf("বিজিবি", "সীমান্ত", "বিএসএফ", "কাঁটাতার", "পুশইন", "border", "bgb"),
            bnVisualNeed = "বিজিবি ও বাংলাদেশ সীমান্ত দৃশ্য",
            enQuery = "BGB Border Guard Bangladesh patrol border fence photo",
            bnQuery = "বিজিবি বাংলাদেশ সীমান্ত পাহারা",
            extraTags = listOf("বিজিবি", "সীমান্ত", "কাঁটাতার")
        ),
        VisualConceptRule(
            triggers = listOf("সেনাবাহিনী", "যৌথ বাহিনী", "সশস্ত্র বাহিনী", "army", "military"),
            bnVisualNeed = "বাংলাদেশ সেনাবাহিনী / যৌথ বাহিনী দৃশ্য",
            enQuery = "Bangladesh Army patrol joint force photo",
            bnQuery = "বাংলাদেশ সেনাবাহিনী যৌথ বাহিনী",
            extraTags = listOf("সেনাবাহিনী", "যৌথ বাহিনী")
        ),
        VisualConceptRule(
            triggers = listOf("বিমান বাহিনী", "যুদ্ধবিমান", "ফাইটার জেট", "air force", "fighter jet"),
            bnVisualNeed = "বিমান বাহিনী / যুদ্ধবিমান ফুটেজ",
            enQuery = "fighter jet air force military aircraft photo",
            bnQuery = "যুদ্ধবিমান বিমান বাহিনী",
            extraTags = listOf("বিমান বাহিনী", "যুদ্ধবিমান")
        ),
        VisualConceptRule(
            triggers = listOf("নৌবাহিনী", "কোস্ট গার্ড", "যুদ্ধজাহাজ", "navy", "warship"),
            bnVisualNeed = "নৌবাহিনী / কোস্ট গার্ড জাহাজ দৃশ্য",
            enQuery = "Bangladesh Navy warship coast guard sea patrol photo",
            bnQuery = "বাংলাদেশ নৌবাহিনী কোস্ট গার্ড",
            extraTags = listOf("নৌবাহিনী", "কোস্ট গার্ড")
        ),
        VisualConceptRule(
            triggers = listOf("মাদক", "ইয়াবা", "ফেনসিডিল", "গাঁজা", "হেরোইন", "drug", "yaba", "narcotics"),
            bnVisualNeed = "মাদক উদ্ধার অভিযান দৃশ্য",
            enQuery = "police narcotics drug seizure evidence table photo",
            bnQuery = "মাদক ইয়াবা উদ্ধার অভিযান বাংলাদেশ",
            extraTags = listOf("মাদক", "ইয়াবা", "গাঁজা")
        ),
        VisualConceptRule(
            triggers = listOf("ছিনতাই", "ডাকাতি", "ডাকাত", "চুরি", "অপহরণ", "লুট", "robbery", "kidnap", "theft"),
            bnVisualNeed = "ছিনতাই / ডাকাতি / অপরাধ দৃশ্য",
            enQuery = "night street robbery crime alert cctv news photo",
            bnQuery = "ছিনতাই ডাকাতি অপরাধ সিসিটিভি",
            extraTags = listOf("ছিনতাই", "ডাকাতি", "অপহরণ", "চুরি")
        ),
        VisualConceptRule(
            triggers = listOf("খুন", "হত্যা", "লাশ উদ্ধার", "মরদেহ", "ছুরিকাঘাত", "ময়নাতদন্ত", "murder", "crime scene"),
            bnVisualNeed = "ক্রাইম সিন / পুলিশ টেপ তদন্ত দৃশ্য",
            enQuery = "crime scene police yellow tape investigation photo",
            bnQuery = "ক্রাইম সিন হত্যা তদন্ত পুলিশ",
            extraTags = listOf("হত্যা", "খুন", "ক্রাইম সিন")
        ),
        VisualConceptRule(
            triggers = listOf("আদালত", "হাইকোর্ট", "সুপ্রিম কোর্ট", "বিচারক", "মামলার রায়", "আদালতের রায়", "রায় ঘোষণা", "জামিন", "রিমান্ড", "মামলা", "court", "verdict"),
            bnVisualNeed = "আদালত / সুপ্রিম কোর্ট / বিচারকের হাতুড়ি",
            enQuery = "Bangladesh Supreme Court building judge gavel photo",
            bnQuery = "বাংলাদেশ হাইকোর্ট সুপ্রিম কোর্ট আদালত",
            extraTags = listOf("আদালত", "হাইকোর্ট", "সুপ্রিম কোর্ট", "রায়")
        ),
        VisualConceptRule(
            triggers = listOf("দুদক", "দুর্নীতি", "ঘুষ", "অর্থপাচার", "টাকা পাচার", "জালিয়াতি", "corruption", "bribe"),
            bnVisualNeed = "দুদক অভিযান / দুর্নীতি ও টাকার দৃশ্য",
            enQuery = "anti corruption raid cash bribery investigation photo",
            bnQuery = "দুদক দুর্নীতি ঘুষ অভিযান বাংলাদেশ",
            extraTags = listOf("দুদক", "দুর্নীতি", "ঘুষ")
        ),
        VisualConceptRule(
            triggers = listOf("কারাগার", "জেল", "জেলহাজত", "প্রিজন ভ্যান", "prison", "jail"),
            bnVisualNeed = "কারাগার / প্রিজন ভ্যান দৃশ্য",
            enQuery = "prison van jail bars police custody photo",
            bnQuery = "কারাগার প্রিজন ভ্যান আসামি",
            extraTags = listOf("কারাগার", "প্রিজন ভ্যান", "জেল")
        ),

        // Politics, Parties, Government, Administration
        VisualConceptRule(
            triggers = listOf("বিএনপি", "বিএমপি", "bnp", "ধানের শীষ"),
            bnVisualNeed = "বিএনপি (BNP) দলীয় লোগো / সমাবেশ ফুটেজ",
            enQuery = "BNP Bangladesh Nationalist Party flag logo rally",
            bnQuery = "বিএনপি লোগো সমাবেশ বাংলাদেশ",
            mediaType = ShotMediaSuggestionType.LOGO_OR_PNG,
            role = CustomAssetRole.LOGO_BADGE,
            extraTags = listOf("বিএনপি", "বিএমপি", "BNP")
        ),
        VisualConceptRule(
            triggers = listOf("জামায়াত", "জামায়াতে ইসলামী", "jamaat", "দাঁড়িপাল্লা"),
            bnVisualNeed = "জামায়াতে ইসলামী লোগো / সমাবেশ দৃশ্য",
            enQuery = "Bangladesh Jamaat e Islami rally flag logo",
            bnQuery = "জামায়াতে ইসলামী বাংলাদেশ লোগো",
            mediaType = ShotMediaSuggestionType.LOGO_OR_PNG,
            role = CustomAssetRole.LOGO_BADGE,
            extraTags = listOf("জামায়াত", "জামায়াতে ইসলামী")
        ),
        VisualConceptRule(
            triggers = listOf("আওয়ামী লীগ", "awami league", "নৌকা প্রতীক"),
            bnVisualNeed = "আওয়ামী লীগ দলীয় লোগো / রাজনৈতিক দৃশ্য",
            enQuery = "Bangladesh Awami League political news photo",
            bnQuery = "আওয়ামী লীগ বাংলাদেশ রাজনীতি",
            mediaType = ShotMediaSuggestionType.LOGO_OR_PNG,
            role = CustomAssetRole.LOGO_BADGE,
            extraTags = listOf("আওয়ামী লীগ", "awami league")
        ),
        VisualConceptRule(
            triggers = listOf("জাতীয় সংসদ", "সংসদ ভবন", "সংসদ", "parliament", "jatiya sangsad"),
            bnVisualNeed = "জাতীয় সংসদ ভবন ঢাকা",
            enQuery = "Jatiya Sangsad Bhaban Bangladesh Parliament Dhaka photo",
            bnQuery = "জাতীয় সংসদ ভবন ঢাকা",
            extraTags = listOf("জাতীয় সংসদ", "সংসদ ভবন")
        ),
        VisualConceptRule(
            triggers = listOf("সচিবালয়", "মন্ত্রণালয়", "উপদেষ্টা", "প্রধান উপদেষ্টা", "মন্ত্রিপরিষদ", "প্রজ্ঞাপন", "secretariat", "ministry"),
            bnVisualNeed = "বাংলাদেশ সচিবালয় / মন্ত্রণালয় ভবন",
            enQuery = "Bangladesh Secretariat building Dhaka government office photo",
            bnQuery = "বাংলাদেশ সচিবালয় মন্ত্রণালয়",
            extraTags = listOf("সচিবালয়", "মন্ত্রণালয়", "উপদেষ্টা")
        ),
        VisualConceptRule(
            triggers = listOf("জেলা প্রশাসন", "জেলা প্রশাসক", "ডিসি অফিস", "ইউএনও", "ম্যাজিস্ট্রেট", "dc office", "administration"),
            bnVisualNeed = "জেলা প্রশাসন / ডিসি অফিস ও সংবাদ সম্মেলন",
            enQuery = "Bangladesh government official press briefing office photo",
            bnQuery = "জেলা প্রশাসন ডিসি অফিস বাংলাদেশ",
            extraTags = listOf("জেলা প্রশাসন", "ডিসি অফিস", "প্রশাসন")
        ),
        VisualConceptRule(
            triggers = listOf("নির্বাচন", "নির্বাচন কমিশন", "ভোট", "ব্যালট", "তফসিল", "election", "vote"),
            bnVisualNeed = "নির্বাচন / ভোট কেন্দ্র ও ব্যালট বক্স",
            enQuery = "Bangladesh election voting ballot box polling booth photo",
            bnQuery = "বাংলাদেশ নির্বাচন ভোট ব্যালট",
            extraTags = listOf("নির্বাচন", "ভোট", "নির্বাচন কমিশন")
        ),
        VisualConceptRule(
            triggers = listOf("সংবাদ সম্মেলন", "প্রেস ব্রিফিং", "ব্রিফিং", "প্রেস ক্লাব", "press conference", "briefing"),
            bnVisualNeed = "সংবাদ সম্মেলন / মাইক্রোফোন ও সাংবাদিক",
            enQuery = "press conference microphones journalists news briefing photo",
            bnQuery = "সংবাদ সম্মেলন প্রেস ব্রিফিং বাংলাদেশ",
            extraTags = listOf("সংবাদ সম্মেলন", "প্রেস ব্রিফিং")
        ),
        VisualConceptRule(
            triggers = listOf("বিক্ষোভ", "মিছিল", "সমাবেশ", "মানববন্ধন", "অবরোধ", "সংঘর্ষ", "protest", "rally"),
            bnVisualNeed = "বিক্ষোভ মিছিল / মানববন্ধন দৃশ্য",
            enQuery = "Bangladesh street protest rally crowd demonstration photo",
            bnQuery = "বিক্ষোভ মিছিল মানববন্ধন বাংলাদেশ",
            extraTags = listOf("বিক্ষোভ", "মিছিল", "মানববন্ধন")
        ),

        // Economy, Market, Bank, Prices
        VisualConceptRule(
            triggers = listOf("বাংলাদেশ ব্যাংক", "রিজার্ভ", "ডলার", "রেমিট্যান্স", "ব্যাংক", "মুদ্রানীতি", "bank", "dollar", "remittance"),
            bnVisualNeed = "বাংলাদেশ ব্যাংক / টাকা ও ডলার অর্থনীতি",
            enQuery = "Bangladesh Bank building Dhaka taka dollar currency photo",
            bnQuery = "বাংলাদেশ ব্যাংক টাকা ডলার রিজার্ভ",
            extraTags = listOf("বাংলাদেশ ব্যাংক", "ডলার", "টাকা", "ব্যাংক")
        ),
        VisualConceptRule(
            triggers = listOf("কাঁচাবাজার", "বাজার দর", "বাজারদর", "দ্রব্যমূল্য", "মূল্যস্ফীতি", "দাম বেড়েছে", "পেঁয়াজ", "চালের দাম", "চালের বাজার", "চাল ডাল", "সবজি", "সবজি বাজার", "market", "inflation"),
            bnVisualNeed = "কাঁচাবাজার ও দ্রব্যমূল্যের দৃশ্য",
            enQuery = "Bangladesh vegetable bazaar market price shopping photo",
            bnQuery = "বাংলাদেশ কাঁচাবাজার দ্রব্যমূল্য বাজার দর",
            extraTags = listOf("কাঁচাবাজার", "বাজার দর", "দ্রব্যমূল্য", "মূল্যস্ফীতি")
        ),
        VisualConceptRule(
            triggers = listOf("শেয়ার বাজার", "পুঁজিবাজার", "স্টক", "stock market", "trading"),
            bnVisualNeed = "শেয়ার বাজার চার্ট / ডিএসই স্ক্রিন",
            enQuery = "stock market chart red green candlestick trading screen",
            bnQuery = "শেয়ার বাজার ঢাকা স্টক এক্সচেঞ্জ",
            extraTags = listOf("শেয়ার বাজার", "পুঁজিবাজার")
        ),
        VisualConceptRule(
            triggers = listOf("সোনা", "স্বর্ণ", "ভরি", "gold", "jewelry"),
            bnVisualNeed = "স্বর্ণের দাম / গোল্ড বার ফুটেজ",
            enQuery = "gold bars jewelry price market shiny photo",
            bnQuery = "স্বর্ণের দাম সোনার বার বাংলাদেশ",
            extraTags = listOf("স্বর্ণ", "সোনা")
        ),
        VisualConceptRule(
            triggers = listOf("টাকা", "কোটি টাকা", "বাজেট", "আয়কর", "ভ্যাট", "taka", "budget"),
            bnVisualNeed = "বাংলাদেশি টাকা / অর্থনৈতিক বাজেট",
            enQuery = "Bangladeshi taka banknotes bundle finance photo",
            bnQuery = "বাংলাদেশি টাকা বাজেট অর্থনীতি",
            extraTags = listOf("টাকা", "বাজেট")
        ),

        // Specific Documentary A-Z Subjects (prioritized before generic words like 'চীন' inside 'প্রাচীন' or 'পরীক্ষা')
        VisualConceptRule(
            triggers = listOf("প্রত্নতত্ত্ব", "পিরামিড", "ফারাও", "মমি", "সভ্যতা", "মহেঞ্জোদারো", "খনন", "archaeology", "pyramid", "pharaoh", "ancient", "ruins", "mesopotamia"),
            bnVisualNeed = "প্রত্নতত্ত্ব ও প্রাচীন সভ্যতা ফুটেজ (A)",
            enQuery = "ancient civilization pyramid archaeological excavation documentary photo",
            bnQuery = "প্রাচীন সভ্যতা পিরামিড প্রত্নতত্ত্ব ডকুমেন্টারি",
            extraTags = listOf("প্রত্নতত্ত্ব", "পিরামিড", "প্রাচীন সভ্যতা")
        ),
        VisualConceptRule(
            triggers = listOf("মহাকাশ", "ব্ল্যাক হোল", "গ্যালাক্সি", "নাসা", "মঙ্গল গ্রহ", "সৌরজগৎ", "জেমস ওয়েব", "বিগ ব্যাং", "space", "black hole", "galaxy", "nasa", "mars", "cosmos"),
            bnVisualNeed = "মহাকাশ, গ্যালাক্সি ও ব্ল্যাকহোল ফুটেজ (O)",
            enQuery = "deep space galaxy black hole NASA James Webb telescope documentary",
            bnQuery = "মহাকাশ ব্ল্যাক হোল গ্যালাক্সি ডকুমেন্টারি",
            extraTags = listOf("মহাকাশ", "ব্ল্যাক হোল", "গ্যালাক্সি")
        ),
        VisualConceptRule(
            triggers = listOf("গভীর সমুদ্র", "মারিয়ানা ট্রেঞ্চ", "সাবমেরিন", "টাইটানিক", "সমুদ্রতল", "প্রবাল", "deep ocean", "mariana trench", "submarine", "titanic", "abyss"),
            bnVisualNeed = "গভীর সমুদ্র ও সাবমেরিন অভিযান (D)",
            enQuery = "deep ocean submarine underwater exploration Mariana Trench documentary",
            bnQuery = "গভীর সমুদ্র সাবমেরিন মারিয়ানা ট্রেঞ্চ",
            extraTags = listOf("গভীর সমুদ্র", "সাবমেরিন", "মারিয়ানা ট্রেঞ্চ")
        ),
        VisualConceptRule(
            triggers = listOf("আগ্নেয়গিরি", "অগ্ন্যুৎপাত", "লাভা", "টেকটোনিক", "সুনামি", "হিমালয়", "volcano", "eruption", "lava", "tectonic", "tsunami", "geology"),
            bnVisualNeed = "আগ্নেয়গিরি, লাভা ও ভূতাত্ত্বিক দৃশ্য (N)",
            enQuery = "volcano eruption glowing lava tectonic geology documentary photo",
            bnQuery = "আগ্নেয়গিরি অগ্ন্যুৎপাত লাভা ডকুমেন্টারি",
            extraTags = listOf("আগ্নেয়গিরি", "লাভা", "ভূতত্ত্ব")
        ),
        VisualConceptRule(
            triggers = listOf("কোয়ান্টাম", "পরমাণু", "আপেক্ষিকতা", "সার্ন", "ওপেনহাইমার", "পারমাণবিক", "quantum", "atom", "relativity", "cern", "nuclear", "physics"),
            bnVisualNeed = "কোয়ান্টাম পদার্থবিজ্ঞান ও পরমাণু ভিজুয়াল (Q)",
            enQuery = "quantum physics atom particle collider CERN science documentary",
            bnQuery = "কোয়ান্টাম পরমাণু পদার্থবিজ্ঞান ডকুমেন্টারি",
            extraTags = listOf("কোয়ান্টাম", "পরমাণু", "পদার্থবিজ্ঞান")
        ),
        VisualConceptRule(
            triggers = listOf("ডিএনএ", "জেনেটিক্স", "ক্রিসপার", "মহামারি", "প্লেগ", "ভ্যাকসিন", "dna", "genetics", "crispr", "pandemic", "microscope"),
            bnVisualNeed = "ডিএনএ, জেনেটিক্স ও মেডিকেল গবেষণা (M)",
            enQuery = "DNA double helix microscope medical genetics laboratory documentary",
            bnQuery = "ডিএনএ জেনেটিক্স চিকিৎসা বিজ্ঞান ডকুমেন্টারি",
            extraTags = listOf("ডিএনএ", "জেনেটিক্স", "মহামারি")
        ),
        VisualConceptRule(
            triggers = listOf("মনোবিজ্ঞান", "মস্তিষ্ক", "নিউরন", "ডোপামিন", "অবচেতন", "স্বপ্ন", "psychology", "brain", "neuroscience", "dopamine", "cognitive"),
            bnVisualNeed = "মানব মস্তিষ্ক ও মনোবিজ্ঞান ভিজুয়াল (P)",
            enQuery = "human brain neural network psychology neuroscience documentary",
            bnQuery = "মানব মস্তিষ্ক মনোবিজ্ঞান ডকুমেন্টারি",
            extraTags = listOf("মনোবিজ্ঞান", "মস্তিষ্ক", "নিউরন")
        ),
        VisualConceptRule(
            triggers = listOf("গুপ্তচর", "সিআইএ", "কেজিবি", "মোসাদ", "ডিক্লাসিফায়েড", "সিক্রেট ফাইল", "ট্রু ক্রাইম", "spy", "cia", "kgb", "mossad", "declassified", "espionage", "true crime"),
            bnVisualNeed = "গোয়েন্দা ডিক্লাসিফায়েড ফাইল ও এভিডেন্স বোর্ড (S)",
            enQuery = "declassified top secret dossier red string evidence board documentary",
            bnQuery = "গোয়েন্দা কাহিনি ডিক্লাসিফায়েড ফাইল ডকুমেন্টারি",
            extraTags = listOf("গুপ্তচর", "ডিক্লাসিফায়েড", "ট্রু ক্রাইম")
        ),
        VisualConceptRule(
            triggers = listOf("বারমুডা", "আটলান্টিস", "এরিয়া ৫১", "অমীমাংসিত রহস্য", "রহস্যময়", "হারানো শহর", "bermuda triangle", "atlantis", "area 51", "unsolved mystery", "ufo"),
            bnVisualNeed = "অমীমাংসিত রহস্য ও হারিয়ে যাওয়া নগরী (X)",
            enQuery = "Bermuda Triangle Atlantis unsolved mystery atmospheric documentary photo",
            bnQuery = "বারমুডা ট্রায়াঙ্গেল আটলান্টিস অমীমাংসিত রহস্য",
            extraTags = listOf("বারমুডা", "আটলান্টিস", "অমীমাংসিত রহস্য")
        ),
        VisualConceptRule(
            triggers = listOf("ডাইনোসর", "জুরাসিক", "ম্যামথ", "বরফ যুগ", "বিবর্তন", "জীবাশ্ম", "dinosaur", "jurassic", "mammoth", "ice age", "evolution", "fossil"),
            bnVisualNeed = "ডাইনোসর, জীবাশ্ম ও বিবর্তন ইতিহাস (Z)",
            enQuery = "dinosaur fossil museum prehistoric Jurassic evolution documentary photo",
            bnQuery = "ডাইনোসর জীবাশ্ম বিবর্তন ডকুমেন্টারি",
            extraTags = listOf("ডাইনোসর", "জীবাশ্ম", "বিবর্তন")
        ),
        VisualConceptRule(
            triggers = listOf("জীবনী", "আইনস্টাইন", "টেসলা", "মেরি কুরি", "ইবনে সিনা", "ইবনে বতুতা", "biography", "einstein", "tesla", "curie", "explorer"),
            bnVisualNeed = "ঐতিহাসিক ব্যক্তিত্ব ও জীবনী পোর্ট্রেট (B)",
            enQuery = "historical scientist portrait archival biography documentary photo",
            bnQuery = "ঐতিহাসিক ব্যক্তিত্ব বিজ্ঞানী জীবনী ডকুমেন্টারি",
            mediaType = ShotMediaSuggestionType.PERSON_PHOTO,
            extraTags = listOf("জীবনী", "বিজ্ঞানী", "ঐতিহাসিক ব্যক্তিত্ব")
        ),
        VisualConceptRule(
            triggers = listOf("ব্লুপ্রিন্ট", "আবিষ্কার", "মেগাস্ট্রাকচার", "প্রকৌশল", "মাইক্রোচিপ", "রোবটিক্স", "কৃত্রিম বুদ্ধিমত্তা", "invention", "blueprint", "megastructure", "microchip", "robotics"),
            bnVisualNeed = "আবিষ্কার, ব্লুপ্রিন্ট ও মেগাস্ট্রাকচার (I / T)",
            enQuery = "engineering blueprint microchip megastructure invention documentary photo",
            bnQuery = "আবিষ্কার প্রকৌশল ব্লুপ্রিন্ট ডকুমেন্টারি",
            extraTags = listOf("আবিষ্কার", "ব্লুপ্রিন্ট", "মেগাস্ট্রাকচার")
        ),

        // Disasters, Weather, Accidents, Fire, Medical
        VisualConceptRule(
            triggers = listOf("বন্যা", "প্লাবিত", "পানিবন্দি", "নদীভাঙন", "flood"),
            bnVisualNeed = "বন্যা ও পানিবন্দি এলাকা উদ্ধার দৃশ্য",
            enQuery = "Bangladesh flood submerged village rescue boat photo",
            bnQuery = "বাংলাদেশ বন্যা পানিবন্দি উদ্ধার",
            extraTags = listOf("বন্যা", "প্লাবিত", "নদীভাঙন")
        ),
        VisualConceptRule(
            triggers = listOf("ঘূর্ণিঝড়", "জলোচ্ছ্বাস", "বজ্রপাত", "ঝড়", "বৃষ্টি", "আবহাওয়া", "cyclone", "storm", "rain"),
            bnVisualNeed = "ঘূর্ণিঝড় / ঝড়-বৃষ্টি ও আবহাওয়া রাডার",
            enQuery = "cyclone heavy rain storm coastal weather Bangladesh photo",
            bnQuery = "ঘূর্ণিঝড় ঝড় বৃষ্টি আবহাওয়া বাংলাদেশ",
            extraTags = listOf("ঘূর্ণিঝড়", "ঝড়", "বৃষ্টি", "আবহাওয়া")
        ),
        VisualConceptRule(
            triggers = listOf("আগুন", "অগ্নিকাণ্ড", "ফায়ার সার্ভিস", "দমকল", "fire", "firefighter"),
            bnVisualNeed = "অগ্নিকাণ্ড ও ফায়ার সার্ভিস উদ্ধার দৃশ্য",
            enQuery = "fire service firefighters extinguishing building fire photo",
            bnQuery = "ফায়ার সার্ভিস আগুন অগ্নিকাণ্ড বাংলাদেশ",
            extraTags = listOf("আগুন", "অগ্নিকাণ্ড", "ফায়ার সার্ভিস")
        ),
        VisualConceptRule(
            triggers = listOf("সড়ক দুর্ঘটনা", "দুর্ঘটনা", "বাস", "ট্রাক", "মহাসড়ক", "মোটরসাইকেল", "accident", "highway"),
            bnVisualNeed = "সড়ক দুর্ঘটনা / মহাসড়ক ট্রাফিক দৃশ্য",
            enQuery = "Bangladesh highway bus truck road traffic safety photo",
            bnQuery = "মহাসড়ক বাস সড়ক দুর্ঘটনা বাংলাদেশ",
            extraTags = listOf("সড়ক দুর্ঘটনা", "বাস", "মহাসড়ক")
        ),
        VisualConceptRule(
            triggers = listOf("হাসপাতাল", "অ্যাম্বুলেন্স", "চিকিৎসা", "ডাক্তার", "ডেঙ্গু", "রোগী", "আইসিইউ", "hospital", "ambulance", "dengue"),
            bnVisualNeed = "হাসপাতাল / অ্যাম্বুলেন্স ও চিকিৎসা দৃশ্য",
            enQuery = "hospital emergency ambulance doctor medical care photo",
            bnQuery = "হাসপাতাল অ্যাম্বুলেন্স চিকিৎসা বাংলাদেশ",
            extraTags = listOf("হাসপাতাল", "অ্যাম্বুলেন্স", "চিকিৎসা", "ডাক্তার")
        ),

        // Transport, Infrastructure, Energy, Education, Agriculture
        VisualConceptRule(
            triggers = listOf("মেট্রোরেল", "মেট্রো", "metro rail"),
            bnVisualNeed = "ঢাকা মেট্রোরেল ফুটেজ",
            enQuery = "Dhaka Metro Rail train Bangladesh photo",
            bnQuery = "ঢাকা মেট্রোরেল",
            extraTags = listOf("মেট্রোরেল", "মেট্রো")
        ),
        VisualConceptRule(
            triggers = listOf("পদ্মা সেতু", "সেতু", "padma bridge"),
            bnVisualNeed = "পদ্মা সেতু দৃশ্য",
            enQuery = "Padma Bridge Bangladesh aerial photo",
            bnQuery = "পদ্মা সেতু বাংলাদেশ",
            extraTags = listOf("পদ্মা সেতু", "সেতু")
        ),
        VisualConceptRule(
            triggers = listOf("বিমানবন্দর", "ফ্লাইট", "বিমান", "পাসপোর্ট", "ভিসা", "প্রবাসী", "airport", "flight", "visa"),
            bnVisualNeed = "বিমানবন্দর / ফ্লাইট ও পাসপোর্ট দৃশ্য",
            enQuery = "Hazrat Shahjalal airport airplane passport travel photo",
            bnQuery = "বিমানবন্দর ফ্লাইট পাসপোর্ট প্রবাসী",
            extraTags = listOf("বিমানবন্দর", "ফ্লাইট", "প্রবাসী", "ভিসা")
        ),
        VisualConceptRule(
            triggers = listOf("বিদ্যুৎ", "লোডশেডিং", "গ্যাস", "জ্বালানি", "তেল", "electricity", "gas", "power"),
            bnVisualNeed = "বিদ্যুৎ গ্রিড / গ্যাস ও জ্বালানি দৃশ্য",
            enQuery = "power plant electricity grid lines gas pipeline photo",
            bnQuery = "বিদ্যুৎ কেন্দ্র গ্যাস জ্বালানি বাংলাদেশ",
            extraTags = listOf("বিদ্যুৎ", "গ্যাস", "জ্বালানি")
        ),
        VisualConceptRule(
            triggers = listOf("শিক্ষা", "স্কুল", "কলেজ", "বিশ্ববিদ্যালয়", "পরীক্ষা", "ফলাফল", "ছাত্র", "শিক্ষার্থী", "education", "exam", "university"),
            bnVisualNeed = "শিক্ষা প্রতিষ্ঠান / পরীক্ষা ও শিক্ষার্থী",
            enQuery = "Bangladesh school college university students exam photo",
            bnQuery = "স্কুল কলেজ বিশ্ববিদ্যালয় পরীক্ষা শিক্ষার্থী বাংলাদেশ",
            extraTags = listOf("শিক্ষা", "পরীক্ষা", "স্কুল", "বিশ্ববিদ্যালয়")
        ),
        VisualConceptRule(
            triggers = listOf("কৃষি", "কৃষক", "ধান", "ফসল", "খাদ্য", "সার", "farmer", "agriculture", "rice"),
            bnVisualNeed = "কৃষক ও ধান-ফসলের মাঠ",
            enQuery = "Bangladesh farmer paddy rice field harvest agriculture photo",
            bnQuery = "বাংলাদেশ কৃষক ধান ক্ষেত কৃষি",
            extraTags = listOf("কৃষি", "কৃষক", "ধান")
        ),

        // War, Geopolitics, Tech, Sports, Religion
        VisualConceptRule(
            triggers = listOf("যুদ্ধ", "ক্ষেপণাস্ত্র", "মিসাইল", "বোমা", "ড্রোন", "ইসরায়েল", "ইরান", "গাজা", "ফিলিস্তিন", "ইউক্রেন", "রাশিয়া", "war", "missile", "drone", "gaza"),
            bnVisualNeed = "যুদ্ধ / ক্ষেপণাস্ত্র ও আন্তর্জাতিক পরিস্থিতি",
            enQuery = "geopolitics war missile military map international news photo",
            bnQuery = "আন্তর্জাতিক যুদ্ধ পরিস্থিতি নিউজ",
            extraTags = listOf("যুদ্ধ", "মিসাইল", "ড্রোন")
        ),
        VisualConceptRule(
            triggers = listOf("ভারত", "পাকিস্তান", "চীন", "আমেরিকা", "যুক্তরাষ্ট্র", "জাতিসংঘ", "কূটনীতি", "india", "china", "usa", "un"),
            bnVisualNeed = "আন্তর্জাতিক কূটনীতি ও পতাকা দৃশ্য",
            enQuery = "international diplomacy flags United Nations summit photo",
            bnQuery = "আন্তর্জাতিক কূটনীতি জাতিসংঘ",
            extraTags = listOf("কূটনীতি", "আন্তর্জাতিক")
        ),
        VisualConceptRule(
            triggers = listOf("ক্রিকেট", "ফুটবল", "খেলা", "বিশ্বকাপ", "ম্যাচ", "গোল", "cricket", "football", "sports"),
            bnVisualNeed = "ক্রিকেট / ফুটবল স্টেডিয়াম ও খেলা",
            enQuery = "Bangladesh cricket team stadium match celebration photo",
            bnQuery = "বাংলাদেশ ক্রিকেট ফুটবল খেলা স্টেডিয়াম",
            extraTags = listOf("ক্রিকেট", "ফুটবল", "খেলা")
        ),
        VisualConceptRule(
            triggers = listOf("মোবাইল", "ইন্টারনেট", "সাইবার", "হ্যাকার", "ফেসবুক", "এআই", "প্রযুক্তি", "অ্যাপ", "cyber", "ai", "mobile", "tech"),
            bnVisualNeed = "প্রযুক্তি / সাইবার সিকিউরিটি ও স্মার্টফোন",
            enQuery = "cybersecurity technology smartphone digital data screen photo",
            bnQuery = "প্রযুক্তি ইন্টারনেট সাইবার নিরাপত্তা",
            extraTags = listOf("প্রযুক্তি", "সাইবার", "ইন্টারনেট", "মোবাইল")
        ),
        VisualConceptRule(
            triggers = listOf("মসজিদ", "নামাজ", "রমজান", "ঈদ", "কুরআন", "হজ", "ইসলাম", "mosque", "ramadan", "eid"),
            bnVisualNeed = "মসজিদ / ইসলামিক দৃশ্য",
            enQuery = "Baitul Mukarram mosque Dhaka Islamic architecture photo",
            bnQuery = "বায়তুল মোকাররম মসজিদ বাংলাদেশ",
            extraTags = listOf("মসজিদ", "ইসলামিক", "রমজান", "ঈদ")
        ),
        VisualConceptRule(
            triggers = listOf("সাম্রাজ্য", "বিশ্বযুদ্ধ", "রোমান", "উসমানীয়", "মোগল", "মঙ্গোল", "শিল্পবিপ্লব", "ইতিহাস", "empire", "world war", "ottoman", "mughal", "roman", "history"),
            bnVisualNeed = "ঐতিহাসিক সাম্রাজ্য ও আর্কাইভ ফুটেজ (H)",
            enQuery = "historical empire archival vintage black and white history documentary photo",
            bnQuery = "ঐতিহাসিক সাম্রাজ্য বিশ্ব ইতিহাস আর্কাইভ",
            extraTags = listOf("সাম্রাজ্য", "ইতিহাস", "বিশ্বযুদ্ধ")
        ),
        VisualConceptRule(
            triggers = listOf("জলবায়ু", "হিমবাহ", "আমাজন", "সুন্দরবন", "বৈশ্বিক উষ্ণতা", "পানি সংকট", "জলবিদ্যুৎ", "climate", "glacier", "amazon", "water crisis", "renewable"),
            bnVisualNeed = "জলবায়ু পরিবর্তন, হিমবাহ ও প্রকৃতি (C / W)",
            enQuery = "climate change melting glacier rainforest nature earth documentary photo",
            bnQuery = "জলবায়ু পরিবর্তন হিমবাহ প্রকৃতি ডকুমেন্টারি",
            extraTags = listOf("জলবায়ু", "হিমবাহ", "পরিবেশ")
        ),
        VisualConceptRule(
            triggers = listOf("শিশু", "নারী", "পরিবার", "মানুষ", "জনগণ", "গ্রাম", "child", "family", "village"),
            bnVisualNeed = "মানবিক / সামাজিক ও পারিবারিক দৃশ্য",
            enQuery = "Bangladesh people community village lifestyle documentary photo",
            bnQuery = "বাংলাদেশ মানুষ গ্রাম সামাজিক দৃশ্য",
            extraTags = listOf("মানুষ", "পরিবার", "গ্রাম")
        )
    )

    private val bengaliStopWords = setOf(
        "এবং", "কিন্তু", "তবে", "আর", "ও", "যে", "এই", "সেই", "তা", "তাই", "হয়", "হয়েছে",
        "করে", "করেছে", "করেন", "করা", "থেকে", "জন্য", "নিয়ে", "মধ্যে", "দিয়ে", "পর",
        "আগে", "সাথে", "হলে", "যায়", "একটি", "কোনো", "সব", "এখন", "আজ", "গত", "নতুন",
        "বলে", "বলেন", "জানান", "জানা", "যাবে", "পারে", "না", "নয়", "ছিল", "আছে", "হবে",
        "the", "and", "for", "with", "that", "this", "from", "are", "was", "were", "have"
    )

    fun analyzeRawScript(
        rawText: String,
        fileName: String? = null,
        existingVault: List<CustomTaggedAsset> = emptyList()
    ): Pair<List<SubtitleCue>, List<ScriptFootageShot>> {
        val trimmed = rawText.trim()
        if (trimmed.isEmpty()) return emptyList<SubtitleCue>() to emptyList()

        val parsed = SrtParser.parseTranscript(trimmed, fileName.orEmpty())
        val cues = if (parsed.cues.isNotEmpty()) {
            parsed.cues
        } else {
            buildFallbackCuesFromPlainText(trimmed)
        }
        return cues to analyzeCues(cues, existingVault)
    }

    fun analyzeCues(
        cues: List<SubtitleCue>,
        existingVault: List<CustomTaggedAsset> = emptyList()
    ): List<ScriptFootageShot> {
        if (cues.isEmpty()) return emptyList()

        // Group ultra-short word/sub-second cues into comfortable 2.4s-5.2s visual shots
        // while keeping normal SRT cues (>= 1.8s) at their exact timestamps!
        val grouped = ArrayList<Triple<Long, Long, String>>()
        var curStart = cues.first().startMs
        var curEnd = cues.first().endMs.coerceAtLeast(curStart + 800L)
        val curText = StringBuilder(cues.first().text.trim())

        for (i in 1 until cues.size) {
            val c = cues[i]
            val cStart = c.startMs.coerceAtLeast(curEnd)
            val cEnd = c.endMs.coerceAtLeast(cStart + 600L)
            val curDur = curEnd - curStart
            val nextDur = cEnd - curStart
            val endsSentence = curText.toString().trim().let {
                it.endsWith("।") || it.endsWith(".") || it.endsWith("?") || it.endsWith("!")
            }
            val shouldMerge = curDur < 2000L && nextDur <= 5200L && !endsSentence
            if (shouldMerge) {
                curEnd = cEnd
                val t = c.text.trim()
                if (t.isNotEmpty()) {
                    if (curText.isNotEmpty()) curText.append(' ')
                    curText.append(t)
                }
            } else {
                grouped.add(Triple(curStart, curEnd, curText.toString().trim()))
                curStart = cStart
                curEnd = cEnd
                curText.clear()
                curText.append(c.text.trim())
            }
        }
        if (curText.isNotEmpty()) {
            grouped.add(Triple(curStart, curEnd, curText.toString().trim()))
        }

        val enabledVault = existingVault.filter { it.enabled && it.imageUri.isNotBlank() }

        return grouped.mapIndexed { idx, (startMs, endMs, text) ->
            buildShotForSegment(
                index = idx,
                startMs = startMs,
                endMs = endMs,
                text = text,
                enabledVault = enabledVault
            )
        }
    }

    private fun buildShotForSegment(
        index: Int,
        startMs: Long,
        endMs: Long,
        text: String,
        enabledVault: List<CustomTaggedAsset>
    ): ScriptFootageShot {
        val folded = StickerCatalogRegistry.foldBengaliChars(text)
        val geo = BangladeshGeoAtlas.findMentionedLocations(text)
        val primaryDistrict = geo.districts.firstOrNull()
        val matchedRule = conceptRules.firstOrNull { rule ->
            rule.triggers.any { trig ->
                folded.contains(StickerCatalogRegistry.foldBengaliChars(trig)) &&
                    !NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(trig, text)
            }
        }

        val extractedKeywords = extractSalientTokens(text)
        val bnKeyPhrase = extractedKeywords.take(3).joinToString(" ").ifBlank { text.take(28).trim() }

        val visualNeedTitle: String
        val searchQueryEn: String
        val searchQueryBn: String
        val recommendedType: ShotMediaSuggestionType
        val recommendedRole: CustomAssetRole
        val autoTags = LinkedHashSet<String>()

        when {
            primaryDistrict != null && matchedRule != null -> {
                visualNeedTitle = "${primaryDistrict.bnName} — ${matchedRule.bnVisualNeed}"
                searchQueryEn = "${primaryDistrict.enName} ${matchedRule.enQuery}"
                searchQueryBn = "${primaryDistrict.bnName} ${matchedRule.bnQuery}"
                recommendedType = matchedRule.mediaType
                recommendedRole = matchedRule.role
                autoTags.add(primaryDistrict.bnName)
                autoTags.add(primaryDistrict.enName)
                autoTags.addAll(matchedRule.extraTags)
            }
            matchedRule != null -> {
                visualNeedTitle = matchedRule.bnVisualNeed
                searchQueryEn = matchedRule.enQuery
                searchQueryBn = matchedRule.bnQuery
                recommendedType = matchedRule.mediaType
                recommendedRole = matchedRule.role
                autoTags.addAll(matchedRule.extraTags)
            }
            primaryDistrict != null -> {
                visualNeedTitle = "${primaryDistrict.bnName} জেলা / শহরের ফুটেজ বা ম্যাপ"
                searchQueryEn = "${primaryDistrict.enName} Bangladesh city landmark map photo"
                searchQueryBn = "${primaryDistrict.bnName} জেলা বাংলাদেশ ছবি"
                recommendedType = ShotMediaSuggestionType.PHOTO_OR_GIF
                recommendedRole = CustomAssetRole.BACKGROUND_SCENE
                autoTags.add(primaryDistrict.bnName)
                autoTags.add("${primaryDistrict.bnName} জেলা")
                autoTags.add(primaryDistrict.enName)
            }
            geo.division != null -> {
                visualNeedTitle = "${geo.division.bnName} দৃশ্য বা ম্যাপ"
                searchQueryEn = "${geo.division.enName} Bangladesh aerial city photo"
                searchQueryBn = "${geo.division.bnName} বাংলাদেশ"
                recommendedType = ShotMediaSuggestionType.PHOTO_OR_GIF
                recommendedRole = CustomAssetRole.BACKGROUND_SCENE
                autoTags.add(geo.division.bnName)
                autoTags.add(geo.division.enName)
            }
            else -> {
                val catalogHit = if (extractedKeywords.isNotEmpty()) {
                    StickerCatalogRegistry.searchEntries(
                        baseList = StickerCatalogRegistry.allEntries,
                        tokens = extractedKeywords.take(2)
                    ).firstOrNull()
                } else {
                    null
                }
                if (catalogHit != null) {
                    visualNeedTitle = "${catalogHit.bnTitle} সম্পর্কিত ফুটেজ / GIF"
                    searchQueryEn = "${catalogHit.title} news editorial photo"
                    searchQueryBn = "$bnKeyPhrase বাংলাদেশ"
                    autoTags.add(catalogHit.bnTitle)
                } else {
                    visualNeedTitle = "$bnKeyPhrase — সম্পর্কিত ছবি বা GIF"
                    searchQueryEn = "$bnKeyPhrase Bangladesh news photo"
                    searchQueryBn = "$bnKeyPhrase ছবি"
                }
                recommendedType = ShotMediaSuggestionType.PHOTO_OR_GIF
                recommendedRole = CustomAssetRole.BACKGROUND_SCENE
            }
        }

        // Add salient script tokens as reusable tags so future scripts auto-match!
        extractedKeywords.take(4).forEach { autoTags.add(it) }

        // Check if user's reusable Vault already has a saved photo/GIF/logo matching this shot!
        val bestVaultMatch = OfflineStoryboardEngine.matchCustomAssetsForText(
            text = text,
            customAssets = enabledVault,
            maxResults = 1
        ).firstOrNull()

        val matchedIsGif = bestVaultMatch?.imageUri?.endsWith(".gif", ignoreCase = true) == true

        return ScriptFootageShot(
            index = index,
            startMs = startMs,
            endMs = endMs,
            scriptText = text,
            visualNeedTitle = visualNeedTitle,
            searchQueryEn = searchQueryEn.trim(),
            searchQueryBn = searchQueryBn.trim(),
            recommendedType = recommendedType,
            recommendedRole = recommendedRole,
            autoTags = autoTags.filter { it.length >= 2 }.take(8),
            assignedMediaUri = bestVaultMatch?.imageUri,
            assignedAssetId = bestVaultMatch?.id,
            assignedAssetName = bestVaultMatch?.name,
            assignedIsVideo = false,
            assignedIsGif = matchedIsGif,
            assignedRole = bestVaultMatch?.role ?: recommendedRole,
            isAutoMatchedFromVault = bestVaultMatch != null
        )
    }

    private fun extractSalientTokens(text: String): List<String> {
        return text
            .replace(Regex("""[।,;:!?"'()\[\]{}—–\-]+"""), " ")
            .split(Regex("""\s+"""))
            .map { it.trim() }
            .filter { tok ->
                tok.length >= 3 &&
                    tok.lowercase() !in bengaliStopWords &&
                    !tok.all { it.isDigit() }
            }
            .distinct()
    }

    private fun buildFallbackCuesFromPlainText(raw: String): List<SubtitleCue> {
        val sentences = raw
            .split(Regex("""[।.!?\n]+"""))
            .map { it.trim() }
            .filter { it.length >= 3 }
        if (sentences.isEmpty()) return emptyList()

        val result = ArrayList<SubtitleCue>(sentences.size)
        var cursorMs = 0L
        for (line in sentences) {
            val words = line.split(Regex("""\s+""")).size.coerceAtLeast(3)
            val durMs = (words * 420L).coerceIn(2400L, 6500L)
            result.add(
                SubtitleCue(
                    startMs = cursorMs,
                    endMs = cursorMs + durMs,
                    text = line
                )
            )
            cursorMs += durMs
        }
        return result
    }

    fun formatTimestamp(ms: Long): String {
        val safe = ms.coerceAtLeast(0L)
        val totalSec = safe / 1000L
        val min = totalSec / 60L
        val sec = totalSec % 60L
        val tenth = (safe % 1000L) / 100L
        return String.format("%02d:%02d.%d", min, sec, tenth)
    }

    val sampleBengaliShotListSrt: String = """
        1
        00:00:00,000 --> 00:00:04,200
        ঢাকায় রাতভর পুলিশের বিশেষ অভিযানে বিপুল মাদকসহ তিন আসামি গ্রেপ্তার হয়েছে।

        2
        00:00:04,200 --> 00:00:08,600
        এদিকে কাঁচাবাজারে পেঁয়াজ ও নিত্যপণ্যের দাম বেড়ে যাওয়ায় বিপাকে সাধারণ মানুষ।

        3
        00:00:08,600 --> 00:00:13,000
        সচিবালয়ে জরুরি সংবাদ সম্মেলনে জেলা প্রশাসনকে বাজার তদারকির নির্দেশ দেওয়া হয়েছে।

        4
        00:00:13,000 --> 00:00:17,500
        অন্যদিকে কক্সবাজার ও চট্টগ্রাম উপকূলে ঘূর্ণিঝড় ও ভারী বৃষ্টির সতর্কতা জারি করেছে আবহাওয়া অফিস।

        5
        00:00:17,500 --> 00:00:22,000
        সিলেট অঞ্চলে বন্যায় পানিবন্দি মানুষের উদ্ধারে কাজ করছে সেনাবাহিনী ও ফায়ার সার্ভিস।
    """.trimIndent()
}
