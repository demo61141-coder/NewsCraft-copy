package com.example.engine

import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AutoContentStyle
import com.example.model.AutoSfxKind
import com.example.model.AutoVisualMode
import com.example.model.ClipType
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.MediaClip
import com.example.model.MotionCardStyle
import com.example.model.NewsFilter
import com.example.model.NewsProject
import com.example.model.NewsTransition
import com.example.model.OverlayStyle
import com.example.model.PhotoMotionPreset
import com.example.model.StickerCatalogEntry
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import com.example.model.StickerMotion
import com.example.model.SubtitleAnimation
import com.example.model.SubtitleCue
import com.example.model.SubtitlePresetStyle
import com.example.model.TextOverlayItem
import java.util.UUID

data class GeneratedStoryboardResult(
    val sceneClips: List<MediaClip>,
    val stickers: List<AnimatedStickerItem>,
    val cues: List<SubtitleCue>,
    val textOverlays: List<TextOverlayItem> = emptyList(),
    val detectedStyle: AutoContentStyle = AutoContentStyle.BREAKING_NEWS,
    val recommendedSubPreset: SubtitlePresetStyle = SubtitlePresetStyle.DOC_WORD_BOX,
    val recommendedSubAnim: SubtitleAnimation = SubtitleAnimation.WORD_HIGHLIGHT,
    val recommendedBgmPresetId: String = "urgent_pulse"
)

private data class StoryboardBeatSlice(
    val startMs: Long,
    val endMs: Long,
    val text: String,
    val parentCueText: String
)

enum class BeatSemanticIntent(
    val bnTag: String,
    val preferredKinds: List<AnimatedStickerKind>
) {
    BEFORE_AFTER(
        "পূর্ব বনাম বর্তমান",
        listOf(AnimatedStickerKind.ADV_BEFORE_AFTER_SLIDER, AnimatedStickerKind.ELI5_CINEMA_VS_REALITY, AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD)
    ),
    CAUSE_EFFECT(
        "কারণ ও প্রভাব",
        listOf(AnimatedStickerKind.ADV_CAUSE_EFFECT_DOMINO, AnimatedStickerKind.ADV_FLOWCHART_DECISION)
    ),
    FUNNEL_FILTER(
        "ধাপে ধাপে বাছাই",
        listOf(AnimatedStickerKind.ADV_FUNNEL_CONVERSION, AnimatedStickerKind.ADV_PIPELINE_STAGES, AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK)
    ),
    COMPARISON_RANK(
        "তুলনামূলক বিশ্লেষণ",
        listOf(AnimatedStickerKind.ADV_BAR_RACE_COMPARE, AnimatedStickerKind.ADV_VENN_OVERLAP_2D, AnimatedStickerKind.FLAT_SCALES_BALANCE)
    ),
    KPI_METRIC(
        "সূচক ও পরিসংখ্যান",
        listOf(AnimatedStickerKind.ADV_KPI_SPEEDOMETER, AnimatedStickerKind.ADV_BAR_RACE_COMPARE, AnimatedStickerKind.FLAT_WALLET_COINS)
    ),
    DECISION_CHOICE(
        "সিদ্ধান্ত ও বিকল্প",
        listOf(AnimatedStickerKind.ADV_FLOWCHART_DECISION, AnimatedStickerKind.POL_TWO_PATH_V_FORK, AnimatedStickerKind.FLAT_COMPASS_ROUTE)
    ),
    SUPPLY_CHAIN(
        "সরবরাহ শৃঙ্খল",
        listOf(AnimatedStickerKind.ADV_SUPPLY_CHAIN_NODES, AnimatedStickerKind.FLAT_FACTORY_GEAR, AnimatedStickerKind.FLAT_GLOBE_TRADE_ARC)
    ),
    RISK_HEATMAP(
        "ঝুঁকি মূল্যায়ন",
        listOf(AnimatedStickerKind.ADV_RISK_MATRIX_GRID, AnimatedStickerKind.FLAT_SHIELD_PADLOCK)
    ),
    TIMELINE_EVOLUTION(
        "সময়ের গতিপথ",
        listOf(AnimatedStickerKind.ADV_TIMELINE_MILESTONES_4, AnimatedStickerKind.FLAT_HOURGLASS_FLOW, AnimatedStickerKind.FLAT_CALENDAR_PLANNER)
    ),
    GEO_LOCUS(
        "ভৌগোলিক অবস্থান",
        listOf(AnimatedStickerKind.ADV_GEO_PIN_RADAR, AnimatedStickerKind.ADV_ALERT_BROADCAST_HUB, AnimatedStickerKind.FLAT_COMPASS_ROUTE)
    ),
    SPEAKER_QUOTE(
        "উক্তি ও বক্তব্য",
        listOf(AnimatedStickerKind.ADV_PERSONA_QUOTE_SPLIT, AnimatedStickerKind.FLAT_MEGAPHONE_STAGE)
    ),
    HIERARCHY_PYRAMID(
        "স্তরভিত্তিক কাঠামো",
        listOf(AnimatedStickerKind.ADV_PYRAMID_HIERARCHY, AnimatedStickerKind.ADV_PIPELINE_STAGES)
    ),
    AI_SYNAPSE(
        "প্রযুক্তি ও এআই",
        listOf(AnimatedStickerKind.ADV_AI_CORE_SYNAPSE, AnimatedStickerKind.FLAT_SATELLITE_DISH)
    ),
    BROADCAST_ALERT(
        "জরুরি সতর্কতা",
        listOf(AnimatedStickerKind.ADV_ALERT_BROADCAST_HUB, AnimatedStickerKind.FLAT_MEGAPHONE_STAGE)
    ),
    NONE("", emptyList())
}

data class BeatSemanticProfile(
    val intent: BeatSemanticIntent,
    val metric: String?,
    val hasSpeaker: Boolean,
    val isNegated: Boolean
)

/**
 * 100% Offline Audio/SRT/Script -> Rapid Motion Graphics Photo-Card & Scene Engine.
 * - Slices any cue >3.05s into crisp ~1.75s audio-synced visual beats so no visual lingers too long.
 * - Enforces strict anti-repetition across sticker IDs (24-beat window), sticker kinds (10-beat window + usage decay),
 *   contextual scene backdrops (10-beat window), camera motions, transitions, and Motion Graphics Photo Card styles.
 */
object OfflineStoryboardEngine {

    private val rangeRegex = Regex("""^\s*\[?(\d{1,2}):(\d{2})\]?\s*[-–—>]+\s*\[?(\d{1,2}):(\d{2})\]?\s*[:\-]?\s*(.+)$""")
    private val singleStampRegex = Regex("""^\s*\[?(\d{1,2}):(\d{2})\]?\s*[:\-]?\s*(.+)$""")

    private val stopWords = setOf(
        "এবং", "কিন্তু", "তবে", "আর", "ও", "বা", "যে", "যা", "যদি", "তাহলে", "কারণ", "জন্য", "জন্যে",
        "থেকে", "হতে", "দিয়ে", "নিয়ে", "সাথে", "সঙ্গে", "করে", "করা", "হয়েছে", "হবে", "হয়", "হচ্ছে",
        "করছে", "করেন", "বলেন", "বলেছেন", "জানান", "জানিয়েছেন", "জানা", "গেছে", "যায়", "পারে",
        "এই", "সেই", "ওই", "এক", "একটি", "কোনো", "কোন", "সব", "সকল", "অনেক", "কিছু", "বেশি", "কম",
        "আজ", "গত", "আগামী", "নতুন", "বড়", "ছোট", "ভালো", "খারাপ", "মধ্যে", "উপর", "নিচে", "পাশে",
        "তার", "তাদের", "তাঁর", "তাঁদের", "আমরা", "আমাদের", "আপনার", "তারা", "তিনি", "এখন", "তখন",
        "আবার", "আরও", "শুধু", "না", "নয়", "নেই", "ছিল", "ছিলেন", "থাকে", "থাকবে", "দেওয়া", "নেওয়া",
        "মতো", "হিসেবে", "দিকে", "সময়", "এমন", "করাই", "হলে", "হন", "রয়েছে", "রয়েছেন", "চলছে",
        "পর্যন্ত", "শুরু", "শুরুর", "তথ্যমতে", "অনুযায়ী", "সাবেক", "বয়সী", "প্রাণ", "দলের",
        "হয়েছে", "হারিয়েছেন", "হয়নি", "বছরের", "হাজার", "পরে", "আগে", "পর", "জন",
        "the", "and", "for", "with", "that", "this", "from", "into", "about", "after", "before",
        "over", "under", "been", "have", "has", "had", "were", "was", "are", "is", "will", "would",
        "could", "should", "they", "their", "them", "there", "here", "what", "when", "where", "which",
        "today", "yesterday", "said", "says", "news", "report", "update", "more", "some", "many"
    )

    private fun normalizeToken(token: String): String = StickerCatalogRegistry.normalizeForIndex(token)

    private val negationTokens = setOf(
        "না", "নয়", "নয়", "নেই", "যায়নি", "যায়নি", "হয়নি", "হয়নি", "মেলেনি",
        "বন্ধ", "নাকচ", "বাতিল", "অজ্ঞাত", "নিখোঁজ",
        "not", "no", "never", "deny", "denied", "cannot", "can't", "failed", "unknown"
    )
    private val negationPhrases = listOf(
        "জানা যায়নি", "জানা যায়নি", "পাওয়া যায়নি", "পাওয়া যায়নি",
        "খুঁজে পাওয়া যায়নি", "গ্রেপ্তার হয়নি", "শনাক্ত হয়নি", "পরিচয় মেলেনি"
    )

    private val roastSignals = listOf(
        "রোস্ট", "রোস্টিং", "ভণ্ডামি", "ভাওতাবাজি", "চাপাবাজি", "ধাপ্পাবাজি", "মিথ্যাচার", "ভুয়া দাবি",
        "কটাক্ষ", "ব্যঙ্গ", "এক্সপোজ", "খোঁচা", "পচানো", "নাটকীয়তা", "মুখোশ উন্মোচন",
        "roast", "roasting", "satire", "expose", "hypocrisy", "clown", "sarcasm", "cap", "bluff", "troll", "savage"
    )
    private val funnySignals = listOf(
        "ফানি", "হাসি", "হাহা", "কমেডি", "মজা", "মজার", "কৌতুক", "মিম", "প্র্যাঙ্ক", "রসিকতা", "শকড", "ভ্যাবাচ্যাকা",
        "funny", "comedy", "laugh", "haha", "lol", "meme", "joke", "prank", "hilarious", "cringe", "bruh", "wtf"
    )
    private val informativeSignals = listOf(
        "জানেন কি", "অজানা তথ্য", "বিজ্ঞান", "গবেষণা", "ইতিহাস", "পরিসংখ্যান", "ধাপে ধাপে", "টিপস", "কিভাবে",
        "বৈশিষ্ট্য", "কৌশল", "প্রযুক্তি", "মগজ", "আইকিউ", "অবাক তথ্য", "ওয়েবসাইট", "চেকলিস্ট",
        "বুদ্ধিমত্তা", "ব্যাখ্যা", "ফ্যাক্ট",
        "fact", "science", "history", "research", "stats", "tips", "guide", "how to", "explain",
        "200 iq", "brain"
    )
    private val sportsSignals = listOf(
        "ক্রিকেট", "ফুটবল", "খেলাধুলা", "খেলা", "খেলোয়াড়", "অধিনায়ক", "বিশ্বকাপ", "সেমিফাইনাল", "ফাইনাল",
        "টুর্নামেন্ট", "উইকেট", "শতক", "সেঞ্চুরি", "গোল", "স্টেডিয়াম", "অলিম্পিক", "স্বর্ণপদক", "বাস্কেটবল", "কোচ",
        "cricket", "football", "soccer", "sports", "match", "tournament", "world cup", "goal", "wicket", "champion", "stadium"
    )
    private val motivationSignals = listOf(
        "মোটিভেশন", "মোটিভেশনাল", "অনুপ্রেরণা", "আত্মবিশ্বাস", "অধ্যবসায়", "ধৈর্য", "সফলতা", "সাফল্য", "হাল ছেড়ো না",
        "লক্ষ্য অর্জন", "স্বপ্ন পূরণ", "জীবনের গল্প", "মনোবল", "দৃঢ় সংকল্প", "ইতিবাচক চিন্তা",
        "motivation", "motivational", "inspire", "inspiration", "mindset", "discipline", "success", "never give up", "self growth"
    )
    private val businessSignals = listOf(
        "ব্যবসা", "বাণিজ্য", "স্টার্টআপ", "বিনিয়োগ", "অর্থনীতি", "মুদ্রাস্ফীতি", "শেয়ার বাজার", "রেমিট্যান্স", "ব্যাংক",
        "রপ্তানি", "আমদানি", "মুনাফা", "উদ্যোক্তা", "জিডিপি", "বাজেট", "ট্যাক্স", "রিজার্ভ", "মূল্যবৃদ্ধি",
        "business", "startup", "investment", "economy", "finance", "profit", "trade", "export", "import", "stock market", "gdp"
    )
    private val accidentCrimeSignals = listOf(
        "সড়ক দুর্ঘটনা", "দুর্ঘটনা", "দুর্ঘটনায়", "অগ্নিকাণ্ড", "ফায়ার সার্ভিস", "সংঘর্ষ", "অ্যাম্বুলেন্স", "অনিয়ম",
        "দুর্নীতি", "ঘুষ", "সিন্ডিকেট", "গ্রেপ্তার", "গ্রেফতার", "ছিনতাই", "প্রতারণা", "রাস্তা অবরোধ", "মাদক", "ক্রাইম", "পুলিশ",
        "অপহরণ", "অপহৃত", "জিম্মি", "শিশু নির্যাতন", "শিশু অপব্যবহার", "ডাকাতি", "ডাকাত", "খুনাখুনি", "সন্ত্রাসী কর্মকাণ্ড",
        "ভেজাল খাদ্য", "অপব্যবহার", "ভুল চিকিৎসা", "গুলিবিদ্ধ",
        "accident", "crash", "road accident", "fire", "corruption", "bribe", "crime", "arrest", "fraud", "scam",
        "kidnapping", "robbery", "child abuse"
    )
    private val accidentDisasterSignals = listOf(
        "সড়ক দুর্ঘটনা", "মহাসড়কে দুর্ঘটনা", "বাস", "ট্রাক", "লরি", "পিকআপ", "অটোরিকশা", "সিএনজি", "মোটরসাইকেল",
        "সংঘর্ষ", "চাপায়", "ধাক্কা", "মুখোমুখি", "উল্টে", "অগ্নিকাণ্ড", "আগুন", "শর্টসার্কিট", "পুড়ে", "ফায়ার সার্ভিস",
        "বিধ্বস্ত", "উড়োজাহাজ বিধ্বস্ত", "বিমান বিধ্বস্ত", "লঞ্চ ডুবি", "দগ্ধ", "আহত", "নিহত", "দোকান পুড়ে",
        "collision", "crash", "short circuit", "fire", "arson", "blaze", "plane crash", "injured", "killed"
    )
    private val crimeInvestigationSignals = listOf(
        "ছুরিকাঘাত", "মরদেহ উদ্ধার", "লাশ উদ্ধার", "ময়নাতদন্ত", "সুরতহাল", "পিবিআই", "হাতুড়ি", "রশি",
        "হত্যাকাণ্ড", "খুন", "খুনাখুনি", "আত্মহত্যা", "গলা কেটে", "গলা কাটার", "নির্যাতন", "অপহরণ", "জিম্মি",
        "ছিনতাই", "ডাকাতি", "গ্রেপ্তার", "গ্রেফতার", "আসামি", "মামলা", "থানা", "তদন্ত", "পুলিশি অভিযান",
        "murder", "forensic", "autopsy", "stabbing", "abduction", "robbery", "pbi", "crime scene"
    )
    private val politicsDiplomacySignals = listOf(
        "বিএনপি", "আওয়ামী লীগ", "জামায়াত", "ধাওয়া-পাল্টা", "ধাওয়া পাল্টা", "ককটেল", "টিয়ারশেল", "কাঁদানে গ্যাস",
        "হাতাহাতি", "বিক্ষোভ", "মিছিল", "সমাবেশ", "অবরোধ", "নির্বাচন", "গঙ্গার পানি", "পানিবণ্টন", "ফারাক্কা",
        "সীমান্তে ড্রোন", "কূটনীতি", "চুক্তি", "দিল্লি", "পররাষ্ট্র", "প্রধানমন্ত্রী", "সংসদ",
        "protest", "teargas", "cocktail", "water treaty", "border drone", "diplomacy", "election"
    )
    private val economyTechSignals = listOf(
        "সঞ্চয়পত্র", "নিবন্ধন মাশুল", "মাশুল", "বিলিয়নিয়ার", "ইলন মাস্ক", "সম্পদের পরিমাণ", "নিলামে", "কোটি রুপি",
        "জেমিনাই", "টাইটানিয়াম", "সাইবার নিরাপত্তা", "সাইবার হামলা", "ম্যালওয়্যার", "জিরো-ডে", "কোড বিশ্লেষণ",
        "এআই", "হ্যাকার", "ফিশিং", "ডিপফেক", "টাকার ক্ষতি",
        "billionaire", "net worth", "auction", "cybersecurity", "malware", "zero-day", "gemini titanium"
    )
    private val warConflictSignals = listOf(
        "যুদ্ধ", "যুদ্ধবিরতি", "রণাঙ্গন", "সামরিক সংঘাত", "বোমা হামলা", "গোলাবর্ষণ", "আগ্রাসন", "সেনা অভিযান",
        "আন্তর্জাতিক সংঘাত", "নিষেধাজ্ঞা", "ক্ষেপণাস্ত্র হামলা", "যুদ্ধবিমান হামলা", "সশস্ত্র সংঘাত",
        "যৌথ বাহিনী", "কেএনএফ", "সীমান্ত বাঙ্কার", "গুলি বিনিময়",
        "war", "conflict", "ceasefire", "airstrike", "bombing", "battlefield", "invasion", "sanctions", "frontline", "artillery"
    )
    private val educationSignals = listOf(
        "শিক্ষামূলক", "শিক্ষা", "পড়াশোনা", "পরীক্ষা", "শিক্ষার্থী", "স্কুল", "কলেজ", "বিশ্ববিদ্যালয়", "বৃত্তি", "ক্লাস",
        "লেসন", "সিলেবাস", "অধ্যায়", "ক্যারিয়ার গাইড", "পাঠ্যবই", "ছাত্রছাত্রী", "বোর্ড পরীক্ষা", "পাঠদান",
        "education", "educational", "student", "school", "university", "exam", "lesson", "lecture", "syllabus", "study", "tutorial"
    )
    private val documentarySignals = listOf(
        "সীমান্ত", "আর্কাইভ", "মরদেহ", "নিহত", "প্রাণহানি", "আহত", "অতর্কিত", "তদন্ত", "বিচার", "ন্যায়বিচার", "রাডার", "সেনাবাহিনী",
        "নৌবাহিনী", "কূটনীতি", "মামলা", "বিজিবি", "মুক্তিযুদ্ধ", "শহীদ", "গোলাগুলি", "রাষ্ট্রীয় মর্যাদা",
        "থানা", "ভারপ্রাপ্ত", "আতংক", "আতঙ্ক", "রহস্য", "উদঘাটন", "গ্রাম", "ফটক", "পুতুল", "আলামত",
        "বিস্ফোরণ", "বিস্ফোরক", "সামরিক কারখানা", "স্বরাষ্ট্র মন্ত্রণালয়", "জরুরি বিভাগ", "উদ্ধারকর্মী", "তল্লাশি",
        "আবাসিক এলাকা", "নাশকতা", "ক্ষতিগ্রস্ত", "নিরাপত্তা ব্যবস্থা", "জানমাল", "আন্তঃবাহিনী", "সংবাদ বিজ্ঞপ্তি",
        "শরণার্থী", "শরণার্থীশিবির", "প্রাণ হারিয়েছেন", "রাঙ্গামাটি", "বিলাইছড়ি", "বান্দরবান", "রুমা",
        "সামরিক হাসপাতাল", "সুস্থতা কামনা", "শিকড় উপড়ে", "কোনো আপস হবে না",
        "documentary", "archive", "border", "investigation", "verdict", "geopolitics", "chronicle", "tragedy", "explosion", "rescue",
        "refugee", "casualty"
    )

    private val lifestyleSignals = listOf(
        "পেশা", "কর্মসংস্থান", "কর্মজীবী", "ফ্রিল্যান্সিং", "কারিগর", "খাদ্য", "চাল", "ডাল", "রেশন", "পুষ্টি",
        "পত্র", "চিঠি", "আবেদনপত্র", "স্মারকলিপি", "দলিল", "প্রজ্ঞাপন", "বস্ত্র", "পোশাক", "তাঁত", "শাড়ি", "শীতবস্ত্র",
        "আবাসস্থান", "বাসস্থান", "গৃহায়ণ", "আশ্রয়ণ", "বাড়িভাড়া", "বসতবাড়ি",
        "profession", "occupation", "food", "ration", "letter", "petition", "clothing", "textile", "housing", "shelter"
    )

    private val storybookSignals = listOf(
        "অনেক দিন আগের কথা", "গল্পের শিক্ষা", "নৈতিক শিক্ষা", "গুপ্তধন", "স্বর্ণের টুকরো", "সোনা-সম্পদ",
        "লোভ", "লোভী", "বিষ মিশিয়ে", "খাবারের মধ্যে বিষ", "বিবেক", "বন্ধুত্ব", "রাজপ্রাসাদ", "রূপকথা",
        "লোককথা", "উপকথা", "ঠাকুরমার ঝুলি", "সৎ কাঠুরে", "সোনার কুঠার", "রাখাল বালক", "তৃষ্ণার্ত কাক",
        "খরগোশ ও কচ্ছপ", "চতুর শিয়াল", "সিংহ ও ইঁদুর", "সোনার ডিম পাড়া হাঁস", "বনের রাজা", "পশু-পাখি",
        "বীরবল", "গোপাল ভাঁড়", "নাসিরুদ্দিন হোজ্জা", "আলাদিনের চেরাগ", "জমিদার বাড়ি", "দাদির গল্প",
        "নানির গল্প", "মায়ের ভালোবাসা", "বাবার ত্যাগ", "শিশুদের গল্প", "ছোটদের গল্প", "ভূতের গল্প",
        "বাস্তব গল্প", "হৃদয়ছোঁয়া গল্প", "গল্পের আসর", "চারজন যুবক", "চার যুবক", "কেউই বেঁচে রইল না",
        "once upon a time", "moral of the story", "fable", "folk tale", "fairy tale", "treasure quest", "bedtime story"
    )

    private val islamicMoralSignals = listOf(
        "নামাজ", "নামায", "সিজদা", "সেজদা", "রাকাত", "দোয়া", "মোনাজাত", "হাদিস", "বুখারী", "সহীহ বুখারী",
        "কুরআন", "আল-কুরআন", "আলহামদুলিল্লাহ", "সুবহানাল্লাহ", "আস্তাগফিরুল্লাহ", "ইস্তেগফার", "ইবলিশ",
        "শয়তান", "জায়নামাজ", "তওবা", "শোকরিয়া", "সন্তুষ্টি", "পাঁচ ওয়াক্ত", "ফজর", "যোহর", "আসর", "মাগরিব",
        "এশা", "তাহাজ্জুদ", "সবর", "তাওয়াক্কুল", "আখিরাত", "জান্নাত", "সদকা", "রমজান", "আমলনামা", "গীবত", "আখলাক",
        "সীরাত", "নবীর গল্প", "সাহাবি", "খলিফা ওমর", "ইসলামিক গল্প",
        "salah", "namaz", "sujood", "rakat", "hadith", "bukhari", "alhamdulillah", "moral story",
        "islamic reminder"
    )

    private val factExplainerSignals = listOf(
        "ফ্যাক্ট", "বিশ্লেষণ", "অরক্ষিত আকাশ", "কলকাঠি", "সুতো", "মৈত্রী চুক্তি", "গোলামির চুক্তি",
        "আধিপত্য", "সামরিক জোট", "নজরদারি", "জবানবন্দি", "কোর্স বেচবে", "বড়শি", "লালসালু",
        "ডিজিটাল মজিদ", "হিসাবটা করুন", "নথি ধ্বংস", "বগি", "মিগ-২৯", "জে-১০সি", "রাত ৩টা", "রাত তিনটা",
        "fact explainer", "geopolitical analysis", "scam expose"
    )

    private val politicalExplainerSignals = listOf(
        "রাজনীতি", "রাজনৈতিক", "জনসভা", "মহাসমাবেশ", "বিরোধী দলগুলো", "দিল্লি", "তাবেদারি",
        "অভ্যন্তরীণ ইস্যু", "নাক গলানো", "গোলামির জিঞ্জির", "স্বাধীনতার পতাকা", "মেসেজ ক্লিয়ার",
        "৫ আগস্ট", "শহীদ স্মরণ", "চোখ রাঙানি", "বাঙাল বাঘ", "দখলের আলাপ", "সামনের নির্বাচন",
        "দলের বার্তা", "ছাত্রদল", "বিএনপির বার্তা", "নিউজ রাজনীতি", "political explainer", "coalition rally"
    )

    private val defenseGeoSignals = listOf(
        "বিমান বাহিনী", "বাংলাদেশ বিমান বাহিনী", "যুদ্ধবিমান", "অজ্ঞাত উড়ন্ত", "উড়ন্ত বস্তু", "আকাশসীমা", "ভূপাতিত",
        "রাডার", "এয়ার ডিফেন্স", "বাইশ হাজার ফুট", "২২ হাজার ফুট", "ফাইটার জেট", "চালকবিহীন", "আকাশযান", "অনুপ্রবেশ",
        "নৌবাহিনী", "সশস্ত্র বাহিনী", "সার্বভৌমত্ব", "আকাশ প্রতিরক্ষা", "ইন্টারসেপ্ট", "আন্তঃবাহিনী", "আইএসপিআর",
        "প্রতিরক্ষামন্ত্রী", "প্রতিরোধমূলক", "সামরিক বিস্ফোরক", "সামরিক কারখানা", "সর্বোচ্চ সতর্কাবস্থায়",
        "মিসাইল", "সাবমেরিন", "ক্ষেপণাস্ত্র", "র‍্যাডার", "উড্ডয়ন", "টহল বিমান",
        "fighter jet", "air force", "airspace", "radar", "intercept", "air defense", "ufo", "missile", "frigate", "uav", "drone"
    )

    private val eli5ExplainerSignals = listOf(
        "eli5", "সহজ ভাষায়", "সহজ ব্যাখ্যা", "দিবাস্বপ্ন", "লাউডস্পিকারে গান", "চায়ের দোকান",
        "ক্যাপিটল বনাম চা", "সিনেমা বনাম বাস্তব", "ফাঁকা জমি", "লাদাখ", "তিন অধ্যায়",
        "মিথ্যা প্রচারণা", "কোনো আপস নয়", "পার্লামেন্ট বনাম চা", "সহজ গল্প"
    )

    private val dynamicMetricRegex = Regex(
        """[$৳]?[\d০-৯][,\d০-৯.+]*(?:\s*(?:কোটি|লাখ|লক্ষ|হাজার|শত|মিলিয়ন|বিলিয়ন))?(?:\s*(?:%|শতাংশ|গুণ|x|বছর|মাস|দিন|ঘণ্টা|সপ্তাহ|দশক|শতাব্দী|টন|বগি|জন|মানুষ|সদস্য|খেলোয়াড়|নাগরিক|শিশু|সেনা|সৈন্য|কিমি|কিলোমিটার|ফুট|মিটার|টাকা|৳|ডলার|\$|রাকাত|সেজদা|টা|টি|আসন|ভোট|দফা|পৃষ্ঠা|নম্বর|ভাগ|বার|পয়েন্ট|ডিগ্রি|সেকেন্ড|মিনিট|অধ্যায়|তম|আগস্ট|ডিসেম্বর|মার্চ|সালে?))?"""
    )

    private val factArchiveToneSignals = listOf("১৯৭১", "১৯৭২", "১৯৭৪", "ইতিহাস", "নথি", "জাদুঘর", "কামান", "বগি", "আর্কাইভ")

    private fun foldBnText(raw: String): String = StickerCatalogRegistry.foldBengaliChars(raw)

    private val yearSignalRegex = Regex("""(?:19[6-9]\d|20[0-3]\d|১৯[৬-৯][০-৯]|২০[০-৩][০-৯])""")

    private val beforeAfterMarkers = listOf("আগে বনাম", "বনাম এখন", "আগে ছিল", "এখন হয়েছে", "পুরোনো বনাম", "বনাম", "before after", "before and after", "versus", "vs")
    private val causeEffectMarkers = listOf("যার ফলে", "এর ফলে", "ফলাফল", "প্রভাবে", "ডমিনো", "কারণে", "তাই", "ফলস্বরূপ", "because", "consequence", "chain reaction", "ripple", "impact")
    private val funnelMarkers = listOf("প্রথম ধাপ", "দ্বিতীয় ধাপ", "তৃতীয় ধাপ", "ধাপে ধাপে", "বাছাই", "ফানেল", "ফিল্টার", "funnel", "pipeline", "filtering", "conversion")
    private val compareMarkers = listOf("তুলনা", "তুলনামূলক", "শীর্ষ", "র‍্যাংকিং", "প্রথম স্থানে", "বেড়েছে নাকি কমেছে", "ভিন্নতা", "মিল ও অমিল", "rank", "compare", "top", "leaderboard")
    private val kpiMarkers = listOf("শতাংশ", "প্রবৃদ্ধি", "সূচক", "জিডিপি", "মুদ্রাস্ফীতি", "গুণ", "হার", "টার্গেট", "লক্ষ্যমাত্রা", "kpi", "growth", "percent", "meter", "speedometer")
    private val decisionMarkers = listOf("যদি", "নাকি", "বিকল্প", "সিদ্ধান্ত", "দুটো পথ", "কোন পথে", "শর্ত", "decision", "either", "flowchart", "choose")
    private val supplyChainMarkers = listOf("সরবরাহ", "উৎপাদন", "আমদানি", "রপ্তানি", "শৃঙ্খল", "কারখানা", "বন্দর", "মধ্যস্বত্বভোগী", "supply chain", "export", "import", "logistics")
    private val riskMarkers = listOf("ঝুঁকি", "সতর্কতা", "বিপদ", "সংকট", "হুমকি", "প্রতারণা", "হ্যাকিং", "দুর্ঘটনা", "দুর্যোগ", "risk", "threat", "hazard", "heatmap", "scam")
    private val timelineMarkers = listOf("সময়রেখা", "ইতিহাস", "দশক", "যুগ", "ক্রমবিকাশ", "অধ্যায়", "সাল", "ধারাবাহিক", "timeline", "decade", "history", "milestone")
    private val geoMarkers = listOf("সীমান্ত", "মানচিত্র", "অঞ্চল", "জেলা", "উপজেলা", "ম্যাপ", "সমুদ্র", "উপকূল", "location", "border", "radar", "region", "port")
    private val quoteMarkers = listOf("বলেছেন", "জানিয়েছেন", "জানান", "বক্তব্য", "বিবৃতি", "মন্তব্য", "উক্তি", "দাবি করেছেন", "stated", "said", "quote", "briefed")
    private val hierarchyMarkers = listOf("পিরামিড", "স্তর", "ভিত্তি", "অগ্রাধিকার", "কাঠামো", "hierarchy", "pyramid", "tier", "foundation")
    private val aiMarkers = listOf("কৃত্রিম বুদ্ধিমত্তা", "এআই", "অ্যালগরিদম", "সিন্যাপ্স", "মেশিন লার্নিং", "algorithm", "neural", "synapse")
    private val alertMarkers = listOf("জরুরি সতর্কতা", "সতর্ক সংকেত", "লাইভ সম্প্রচার", "ঘূর্ণিঝড় সংকেত", "emergency broadcast", "alert hub", "warning tower")

    /**
     * Deep script structure analyzer: classifies the analytical / storytelling role of a beat
     * in O(1) string checks so infographics, flowcharts, dominos, KPI meters, and flat vectors match naturally.
     */
    fun analyzeBeatSemantics(text: String): BeatSemanticProfile {
        val folded = foldBnText(text)
        val metric = extractDynamicMetric(text)
        val hasSpeaker = extractSpeakerAndRole(text) != null || quoteMarkers.any { folded.contains(foldBnText(it)) }
        val negated = detectNegation(text)

        val hasExplicitKpi = (metric != null && (metric.contains('%') || metric.contains('$') || metric.contains('৳'))) ||
            listOf("শতাংশ", "প্রবৃদ্ধি", "জিডিপি", "মুদ্রাস্ফীতি", "সূচক", "kpi", "percent").any { folded.contains(foldBnText(it)) }

        val intent = when {
            beforeAfterMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.BEFORE_AFTER
            causeEffectMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.CAUSE_EFFECT
            funnelMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.FUNNEL_FILTER
            hasExplicitKpi -> BeatSemanticIntent.KPI_METRIC
            riskMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.RISK_HEATMAP
            supplyChainMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.SUPPLY_CHAIN
            decisionMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.DECISION_CHOICE
            aiMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.AI_SYNAPSE
            hierarchyMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.HIERARCHY_PYRAMID
            alertMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.BROADCAST_ALERT
            compareMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.COMPARISON_RANK
            kpiMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.KPI_METRIC
            yearSignalRegex.containsMatchIn(folded) || timelineMarkers.any { folded.contains(foldBnText(it)) } ->
                BeatSemanticIntent.TIMELINE_EVOLUTION
            geoMarkers.any { folded.contains(foldBnText(it)) } -> BeatSemanticIntent.GEO_LOCUS
            hasSpeaker -> BeatSemanticIntent.SPEAKER_QUOTE
            else -> BeatSemanticIntent.NONE
        }
        return BeatSemanticProfile(intent = intent, metric = metric, hasSpeaker = hasSpeaker, isNegated = negated)
    }

    private val bnUnitWordValues: Map<String, Long> by lazy {
        val raw = mapOf(
            "শূন্য" to 0L,
            "এক" to 1L, "দুই" to 2L, "দু" to 2L, "তিন" to 3L, "চার" to 4L, "পাঁচ" to 5L,
            "ছয়" to 6L, "ছয়" to 6L, "সাত" to 7L, "আট" to 8L, "নয়" to 9L, "নয়" to 9L,
            "দশ" to 10L, "এগারো" to 11L, "এগার" to 11L, "বারো" to 12L, "বার" to 12L,
            "তেরো" to 13L, "তের" to 13L, "চৌদ্দ" to 14L, "পনেরো" to 15L, "পনের" to 15L,
            "ষোলো" to 16L, "ষোল" to 16L, "সতেরো" to 17L, "সতের" to 17L, "আঠারো" to 18L,
            "আঠার" to 18L, "উনিশ" to 19L, "বিশ" to 20L, "কুড়ি" to 20L,
            "একুশ" to 21L, "বাইশ" to 22L, "তেইশ" to 23L, "চব্বিশ" to 24L, "পঁচিশ" to 25L,
            "ছাব্বিশ" to 26L, "সাতাশ" to 27L, "আটাশ" to 28L, "ঊনত্রিশ" to 29L, "উনত্রিশ" to 29L,
            "ত্রিশ" to 30L, "একত্রিশ" to 31L, "বত্রিশ" to 32L, "তেত্রিশ" to 33L, "চৌত্রিশ" to 34L,
            "পঁয়ত্রিশ" to 35L, "পয়ত্রিশ" to 35L, "ছত্রিশ" to 36L, "সাঁইত্রিশ" to 37L,
            "আটত্রিশ" to 38L, "ঊনচল্লিশ" to 39L, "উনচল্লিশ" to 39L, "চল্লিশ" to 40L,
            "একচল্লিশ" to 41L, "বিয়াল্লিশ" to 42L, "তেতাল্লিশ" to 43L, "চুয়াল্লিশ" to 44L,
            "পঁয়তাল্লিশ" to 45L, "পয়তাল্লিশ" to 45L, "ছেচল্লিশ" to 46L, "সাতচল্লিশ" to 47L,
            "আটচল্লিশ" to 48L, "ঊনপঞ্চাশ" to 49L, "উনপঞ্চাশ" to 49L, "পঞ্চাশ" to 50L,
            "একান্ন" to 51L, "বাহান্ন" to 52L, "তিপ্পান্ন" to 53L, "চুয়ান্ন" to 54L,
            "পঞ্চান্ন" to 55L, "ছাপ্পান্ন" to 56L, "সাতান্ন" to 57L, "আটান্ন" to 58L,
            "ঊনষাট" to 59L, "উনষাট" to 59L, "ষাট" to 60L,
            "একষট্টি" to 61L, "বাষট্টি" to 62L, "তেষট্টি" to 63L, "চৌষট্টি" to 64L,
            "পঁয়ষট্টি" to 65L, "ছেষট্টি" to 66L, "সাতষট্টি" to 67L, "আটষট্টি" to 68L,
            "ঊনসত্তর" to 69L, "উনসত্তর" to 69L, "সত্তর" to 70L,
            "একাত্তর" to 71L, "বাহাত্তর" to 72L, "তিয়াত্তর" to 73L, "চুয়াত্তর" to 74L,
            "পঁচাত্তর" to 75L, "ছিয়াত্তর" to 76L, "সাতাত্তর" to 77L, "আটাত্তর" to 78L,
            "ঊনআশি" to 79L, "উনআশি" to 79L, "আশি" to 80L,
            "একাশি" to 81L, "বিরাশি" to 82L, "তিরাশি" to 83L, "চুরাশি" to 84L,
            "পঁচাশি" to 85L, "ছিয়াশি" to 86L, "সাতাশি" to 87L, "আটাশি" to 88L,
            "ঊননব্বই" to 89L, "উননব্বই" to 89L, "নব্বই" to 90L,
            "একানব্বই" to 91L, "বিরানব্বই" to 92L, "তিরানব্বই" to 93L, "চুরানব্বই" to 94L,
            "পঁচানব্বই" to 95L, "ছিয়ানব্বই" to 96L, "সাতানব্বই" to 97L, "আটানব্বই" to 98L,
            "নিরানব্বই" to 99L,
            "একশো" to 100L, "একশ" to 100L, "একশত" to 100L, "শত" to 100L,
            "দুইশো" to 200L, "দুইশ" to 200L, "দুইশত" to 200L, "দুশো" to 200L, "দুশ" to 200L,
            "তিনশো" to 300L, "তিনশ" to 300L, "তিনশত" to 300L,
            "চারশো" to 400L, "চারশ" to 400L, "চারশত" to 400L,
            "পাঁচশো" to 500L, "পাঁচশ" to 500L, "পাঁচশত" to 500L,
            "ছয়শো" to 600L, "ছয়শ" to 600L, "ছয়শত" to 600L,
            "সাতশো" to 700L, "সাতশ" to 700L, "সাতশত" to 700L,
            "আটশো" to 800L, "আটশ" to 800L, "আটশত" to 800L,
            "নয়শো" to 900L, "নয়শ" to 900L, "নয়শত" to 900L
        )
        raw.mapKeys { (k, _) -> foldBnText(k) }
    }

    private val bnScaleWordValues: Map<String, Long> by lazy {
        mapOf(
            "শত" to 100L,
            "শো" to 100L,
            "হাজার" to 1_000L,
            "লাখ" to 100_000L,
            "লক্ষ" to 100_000L,
            "কোটি" to 10_000_000L
        ).mapKeys { (k, _) -> foldBnText(k) }
    }

    private val bnMetricUnitLabels: Map<String, String> by lazy {
        listOf(
            "শতাংশ", "গুণ", "বছর", "বয়সী", "মাস", "দিন", "ঘণ্টা", "সপ্তাহ", "দশক", "শতাব্দী",
            "জন", "মানুষ", "সদস্য", "খেলোয়াড়", "নাগরিক", "শিশু", "সেনা", "সৈন্য",
            "ফুট", "কিমি", "কিলোমিটার", "মিটার", "টাকা", "ডলার", "টন", "বগি",
            "আসন", "ভোট", "দফা", "ভাগ", "বার", "পয়েন্ট", "ডিগ্রি", "মিলিয়ন", "বিলিয়ন",
            "অধ্যায়", "ডিসেম্বর", "আগস্ট", "মার্চ", "জানুয়ারি", "ফেব্রুয়ারি", "এপ্রিল",
            "মে", "জুন", "জুলাই", "সেপ্টেম্বর", "অক্টোবর", "নভেম্বর", "সাল", "সালে", "টি", "টা"
        ).associateBy { foldBnText(it) }
    }

    private val strongUnitFoldedSet: Set<String> by lazy {
        setOf("শতাংশ", "গুণ", "টাকা", "ডলার", "ফুট", "কিমি", "কিলোমিটার", "টন", "বছর", "মিলিয়ন", "বিলিয়ন")
            .map { foldBnText(it) }.toSet()
    }

    private fun formatBengaliIntegerWithCommas(value: Long): String {
        val base = value.toString()
        val withCommas = if (base.length <= 3) {
            base
        } else {
            val sb = StringBuilder()
            var cnt = 0
            for (i in base.length - 1 downTo 0) {
                sb.append(base[i])
                cnt++
                if (cnt % 3 == 0 && i != 0) sb.append(',')
            }
            sb.reverse().toString()
        }
        return SvgVectorSceneRenderer.toBengaliDigits(withCommas)
    }

    private fun extractBengaliWordNumber(text: String): String? {
        val folded = foldBnText(text)
        val tokens = folded.split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+"""))
            .filter { it.isNotBlank() }
        if (tokens.isEmpty()) return null

        var i = 0
        while (i < tokens.size) {
            var tok = tokens[i]
            var attachedUnit: String? = null
            if (tok !in bnUnitWordValues && tok.length > 3) {
                for (suf in listOf("টি", "টা", "জন")) {
                    if (tok.endsWith(suf)) {
                        val stem = tok.removeSuffix(suf)
                        if (stem in bnUnitWordValues) {
                            tok = stem
                            attachedUnit = suf
                            break
                        }
                    }
                }
            }

            val firstVal = bnUnitWordValues[tok]
            if (firstVal == null) {
                i++
                continue
            }

            var total = 0L
            var current: Long = firstVal
            var usedMultiplier = firstVal >= 100L
            var bigScaleDisplay: Pair<Long, String>? = null
            var j = i + 1

            if (attachedUnit == null) {
                while (j < tokens.size) {
                    var nextTok = tokens[j]
                    var nextAttachedUnit: String? = null
                    if (nextTok !in bnUnitWordValues && nextTok !in bnScaleWordValues && nextTok.length > 3) {
                        for (suf in listOf("টি", "টা", "জন")) {
                            if (nextTok.endsWith(suf)) {
                                val stem = nextTok.removeSuffix(suf)
                                if (stem in bnUnitWordValues) {
                                    nextTok = stem
                                    nextAttachedUnit = suf
                                    break
                                }
                            }
                        }
                    }

                    val scaleVal = bnScaleWordValues[nextTok]
                    if (scaleVal != null && nextAttachedUnit == null) {
                        usedMultiplier = true
                        if (scaleVal >= 100_000L && total == 0L) {
                            bigScaleDisplay = current to nextTok
                        } else if (bigScaleDisplay != null) {
                            bigScaleDisplay = null
                        }
                        val multBase = if (current == 0L) 1L else current
                        total += multBase * scaleVal
                        current = 0L
                        j++
                        continue
                    }

                    val unitVal = bnUnitWordValues[nextTok]
                    if (unitVal != null) {
                        if (unitVal >= 100L) usedMultiplier = true
                        if (bigScaleDisplay != null) bigScaleDisplay = null
                        current += unitVal
                        j++
                        if (nextAttachedUnit != null) {
                            attachedUnit = nextAttachedUnit
                            break
                        }
                        continue
                    }
                    break
                }
            }

            val finalValue = total + current
            val nextUnitTok = attachedUnit ?: tokens.getOrNull(j)
            val matchedUnit = nextUnitTok?.let { bnMetricUnitLabels[it] }
            val unitIsStrong = nextUnitTok != null && nextUnitTok in strongUnitFoldedSet
            val isBareArticle = finalValue == 1L && !usedMultiplier && !unitIsStrong

            if (!isBareArticle && finalValue >= 0L) {
                val baseNumberStr = if (bigScaleDisplay != null && current == 0L) {
                    val scaleLabel = if (bigScaleDisplay.second == foldBnText("লক্ষ")) "লাখ" else "কোটি"
                    "${formatBengaliIntegerWithCommas(bigScaleDisplay.first)} $scaleLabel"
                } else {
                    formatBengaliIntegerWithCommas(finalValue)
                }
                val suffix = when {
                    matchedUnit == null -> ""
                    matchedUnit == "বয়সী" -> " বছর"
                    matchedUnit == "সালে" -> " সাল"
                    matchedUnit == "টি" || matchedUnit == "টা" -> matchedUnit
                    else -> " $matchedUnit"
                }
                return "$baseNumberStr$suffix".take(20)
            }
            i = j
        }
        return null
    }

    internal fun extractDynamicMetric(text: String): String? {
        val m = dynamicMetricRegex.find(text)?.value?.trim()
        if (m != null && m.any { it.isDigit() || it in '০'..'৯' }) return m.take(20)
        return extractBengaliWordNumber(text)
    }

    private val bnEntityNumberWords: List<Pair<String, Int>> by lazy {
        listOf(
            "একজন" to 1, "একমাত্র" to 1, "একটি" to 1, "একটা" to 1,
            "দুজন" to 2, "দুজনে" to 2, "দুইজন" to 2, "দুটি" to 2, "দুটো" to 2,
            "তিনজন" to 3, "তিনটি" to 3,
            "চারজন" to 4, "চারটি" to 4,
            "পাঁচজন" to 5, "পাঁচটি" to 5,
            "ছয়জন" to 6, "ছয়জন" to 6, "ছয়টি" to 6,
            "সাতজন" to 7, "সাতটি" to 7,
            "আটজন" to 8, "আটটি" to 8,
            "নয়জন" to 9, "নয়জন" to 9, "নয়টি" to 9,
            "দশজন" to 10, "দশটি" to 10,
            "এগারোজন" to 11, "বারোজন" to 12, "তেরোজন" to 13, "চৌদ্দজন" to 14,
            "পনেরোজন" to 15, "ষোলোজন" to 16, "সতেরোজন" to 17, "আঠারোজন" to 18,
            "উনিশজন" to 19, "বিশজন" to 20, "কুড়িজন" to 20
        ).map { (k, v) -> foldBnText(k) to v }
    }

    private val bnCountContextUnits: Set<String> by lazy {
        listOf(
            "জন", "সদস্য", "সদস্যের", "টি", "টা", "জঙ্গি", "আসামি", "সৈন্য", "সেনা", "সেনাসদস্য",
            "বিজিবি", "পুলিশ", "র‍্যাব", "শিশু", "নারী", "পুরুষ", "ভুক্তভোগী", "ডাকাত",
            "সন্ত্রাসী", "চোর", "আহত", "নিহত", "আটক", "গ্রেপ্তার", "গ্রেফতার", "নিখোঁজ",
            "পিন", "মানুষ", "নেতা", "যুবক", "ব্যক্তি", "রোগী", "অপহৃত", "জিম্মি",
            "member", "members", "people", "suspect", "suspects", "person", "persons", "soldier", "soldiers", "pin", "pins"
        ).map { foldBnText(it) }.toSet()
    }

    /**
     * Extracts exact spoken count (`1..20`) so `একজন`/`১` draws 1 figure, `৫ সদস্য` draws 5,
     * `দশজন`/`১০` draws 10, etc. Ignores 4-digit years and emergency codes like 999.
     */
    internal fun extractEntityCountForBeat(text: String): Int {
        if (text.isBlank()) return 0
        val folded = foldBnText(text)
        val asciiDigits = buildString(folded.length) {
            for (ch in folded) {
                when (ch) {
                    in '০'..'৯' -> append(('0'.code + (ch.code - '০'.code)).toChar())
                    else -> append(ch)
                }
            }
        }
        val tokens = asciiDigits.split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+""")).filter { it.isNotBlank() }

        // 1. Check explicit numeric digits paired with people/pin/unit context
        for (i in tokens.indices) {
            val tok = tokens[i]
            val attachedMatch = Regex("""^(\d{1,2})([a-z\u0980-\u09FF]+)?$""").find(tok)
            if (attachedMatch != null) {
                val n = attachedMatch.groupValues[1].toIntOrNull() ?: 0
                val attachedUnit = attachedMatch.groupValues[2]
                if (n in 1..20) {
                    val nextTok = tokens.getOrNull(i + 1).orEmpty()
                    val prevTok = tokens.getOrNull(i - 1).orEmpty()
                    val hasUnitContext = (attachedUnit.isNotBlank() && bnCountContextUnits.any { attachedUnit.startsWith(it) }) ||
                        bnCountContextUnits.any { nextTok.startsWith(it) || prevTok == it }
                    if (hasUnitContext) return n
                }
            }
        }

        // 2. Check attached Bengali count words like "একজন", "পাঁচজন", "দশজন"
        for (tok in tokens) {
            for ((kw, value) in bnEntityNumberWords) {
                if (tok == kw || tok.startsWith(kw)) return value
            }
        }

        // 3. Check separated Bengali number word + unit word (e.g., "পাঁচ সদস্য", "দশ জন", "দুই শিশু")
        for (i in tokens.indices) {
            val wordVal = bnUnitWordValues[tokens[i]]?.toInt()
            if (wordVal != null && wordVal in 1..20) {
                val nextTok = tokens.getOrNull(i + 1).orEmpty()
                val prevTok = tokens.getOrNull(i - 1).orEmpty()
                if (bnCountContextUnits.any { nextTok.startsWith(it) || prevTok == it }) {
                    return wordVal
                }
            }
        }
        return 0
    }

    internal fun toBnNum(n: Int): String {
        val s = n.toString()
        val sb = StringBuilder(s.length)
        for (ch in s) {
            sb.append(
                when (ch) {
                    '0' -> '০'
                    '1' -> '১'
                    '2' -> '২'
                    '3' -> '৩'
                    '4' -> '৪'
                    '5' -> '৫'
                    '6' -> '৬'
                    '7' -> '৭'
                    '8' -> '৮'
                    '9' -> '৯'
                    else -> ch
                }
            )
        }
        return sb.toString()
    }

    fun detectContentStyle(text: String): AutoContentStyle {
        val lower = foldBnText(text)
        val storybookHits = storybookSignals.count { lower.contains(foldBnText(it)) }
        val islamicMoralHits = islamicMoralSignals.count { lower.contains(foldBnText(it)) }
        val eli5Hits = eli5ExplainerSignals.count { lower.contains(foldBnText(it)) }
        val politicalHits = politicalExplainerSignals.count { lower.contains(foldBnText(it)) }
        val factHits = factExplainerSignals.count { lower.contains(foldBnText(it)) }
        val defenseHits = defenseGeoSignals.count { lower.contains(foldBnText(it)) }
        val roastHits = roastSignals.count { lower.contains(foldBnText(it)) }
        val funnyHits = funnySignals.count { lower.contains(foldBnText(it)) }
        val sportsHits = sportsSignals.count { lower.contains(foldBnText(it)) }
        val motivationHits = motivationSignals.count { lower.contains(foldBnText(it)) }
        val businessHits = businessSignals.count { lower.contains(foldBnText(it)) }
        val accidentHits = accidentCrimeSignals.count { lower.contains(foldBnText(it)) }
        val accidentDisasterHits = accidentDisasterSignals.count { lower.contains(foldBnText(it)) }
        val crimeInvestigationHits = crimeInvestigationSignals.count { lower.contains(foldBnText(it)) }
        val politicsDiplomacyHits = politicsDiplomacySignals.count { lower.contains(foldBnText(it)) }
        val economyTechHits = economyTechSignals.count { lower.contains(foldBnText(it)) }
        val warHits = warConflictSignals.count { lower.contains(foldBnText(it)) }
        val educationHits = educationSignals.count { lower.contains(foldBnText(it)) }
        val infoHits = informativeSignals.count { lower.contains(foldBnText(it)) }
        val lifestyleHits = lifestyleSignals.count { lower.contains(foldBnText(it)) }
        val docHits = documentarySignals.count { lower.contains(foldBnText(it)) }

        val topScore = maxOf(
            storybookHits, islamicMoralHits, eli5Hits, politicalHits, factHits, defenseHits,
            roastHits, funnyHits, sportsHits, motivationHits, businessHits,
            accidentHits, accidentDisasterHits, crimeInvestigationHits, politicsDiplomacyHits, economyTechHits,
            warHits, educationHits, infoHits, lifestyleHits, docHits
        )
        if (topScore == 0) return AutoContentStyle.BREAKING_NEWS

        // Preserve ACCIDENT_CRIME whenever corruption/bribe/irregularity co-occurs with accident/fire
        val hasCorruptionCue = lower.contains(foldBnText("ঘুষ")) ||
            lower.contains(foldBnText("অনিয়ম")) ||
            lower.contains(foldBnText("দুর্নীতি")) ||
            lower.contains("bribe") ||
            lower.contains("corruption")
        if (hasCorruptionCue && accidentHits >= 2 && accidentHits >= topScore - 1) {
            return AutoContentStyle.ACCIDENT_CRIME
        }

        return when {
            storybookHits == topScore -> AutoContentStyle.STORYBOOK_2D
            islamicMoralHits == topScore -> AutoContentStyle.ISLAMIC_MORAL_STORY
            eli5Hits == topScore -> AutoContentStyle.ELI5_EXPLAINER_2D
            defenseHits == topScore && defenseHits >= 2 -> AutoContentStyle.DEFENSE_GEO_2D
            politicalHits == topScore -> AutoContentStyle.POLITICAL_EXPLAINER_2D
            factHits == topScore -> AutoContentStyle.FACT_EXPLAINER_2D
            defenseHits == topScore -> AutoContentStyle.DEFENSE_GEO_2D
            roastHits == topScore -> AutoContentStyle.ROASTING_NEWS
            funnyHits == topScore -> AutoContentStyle.FUNNY_MEME
            docHits == topScore -> AutoContentStyle.DOCUMENTARY
            sportsHits == topScore -> AutoContentStyle.SPORTS
            motivationHits == topScore -> AutoContentStyle.MOTIVATIONAL
            businessHits == topScore -> AutoContentStyle.BUSINESS
            accidentHits == topScore && hasCorruptionCue -> AutoContentStyle.ACCIDENT_CRIME
            accidentDisasterHits == topScore -> AutoContentStyle.ACCIDENT_DISASTER
            crimeInvestigationHits == topScore -> AutoContentStyle.CRIME_INVESTIGATION
            politicsDiplomacyHits == topScore -> AutoContentStyle.POLITICS_DIPLOMACY
            economyTechHits == topScore -> AutoContentStyle.ECONOMY_TECH
            accidentHits == topScore -> AutoContentStyle.ACCIDENT_CRIME
            warHits == topScore -> AutoContentStyle.WAR_CONFLICT
            educationHits == topScore -> AutoContentStyle.EDUCATION
            lifestyleHits == topScore -> AutoContentStyle.SOCIAL_LIFESTYLE
            infoHits == topScore -> AutoContentStyle.INFORMATIVE
            else -> AutoContentStyle.BREAKING_NEWS
        }
    }

    fun detectNegation(text: String): Boolean {
        val lower = text.lowercase()
        if (negationPhrases.any { lower.contains(it) }) return true
        val tokens = lower.split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+"""))
        return tokens.any { it in negationTokens }
    }

    fun extractCalloutBadge(text: String, fallback: String): String {
        val words = text.trim()
            .split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+"""))
            .map { it.trim() }
            .filter { w ->
                val l = w.lowercase()
                w.length >= 2 && l !in stopWords && !l.all { it.isDigit() }
            }
        if (words.isEmpty()) return fallback.take(22)
        val picked = words.take(3).joinToString(" ")
        return if (picked.length > 24) words.take(2).joinToString(" ").take(24) else picked
    }

    /**
     * Public helper kept for direct sentence queries & tests.
     */
    fun matchVisualForSentence(text: String): List<Pair<AnimatedStickerKind, String>> {
        val picks = matchCatalogForBeat(
            text = text,
            recentIds = emptySet(),
            recentKinds = emptySet(),
            lastPrimaryKind = null,
            kindUsageCounts = emptyMap(),
            lastCategory = null
        )
        if (picks.isNotEmpty()) {
            return picks.map { entry ->
                if (entry.baseKind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD) {
                    entry.baseKind to extractFocusKeyword(text)
                } else {
                    entry.baseKind to entry.bnTitle
                }
            }
        }
        val focus = extractFocusKeyword(text)
        return listOf(AnimatedStickerKind.DYNAMIC_KEYWORD_CARD to focus.ifBlank { "BREAKING" })
    }

    fun matchStickersForText(text: String): List<AnimatedStickerKind> {
        return matchVisualForSentence(text).map { it.first }
    }

    /**
     * Matches user-uploaded offline tagged assets (logos, person portraits, and scene photos)
     * against Bengali/English transcript text with vowel/ya normalization, suffix stemming
     * (e.g., "বিএনপির" -> "বিএনপি", "তারেক রহমানের" -> "তারেক রহমান"), and multi-word phrase scoring.
     */
    fun matchCustomAssetsForText(
        text: String,
        customAssets: List<CustomTaggedAsset>,
        maxResults: Int = 3
    ): List<CustomTaggedAsset> {
        if (text.isBlank() || customAssets.isEmpty()) return emptyList()

        val rawClean = foldBnText(text)
            .replace(Regex("""[,।.!?;:'"()\[\]{}\-–—/]+"""), " ")
            .replace(Regex("""\s+"""), " ")
            .trim()
        if (rawClean.isEmpty()) return emptyList()

        val rawTokens = rawClean.split(' ').filter { it.isNotBlank() }
        val stemmedTokens = rawTokens.map { normalizeToken(it) }
        val stemmedJoined = stemmedTokens.joinToString(" ")

        val scored = ArrayList<Pair<CustomTaggedAsset, Int>>(4)
        for (i in customAssets.indices) {
            val asset = customAssets[i]
            if (!asset.enabled || asset.imageUri.isBlank()) continue
            var bestScore = 0
            var totalBonus = 0

            fun scoreCandidate(rawCandidate: String, isExplicitTag: Boolean) {
                val candClean = foldBnText(rawCandidate)
                    .replace(Regex("""[,।.!?;:'"()\[\]{}\-–—/]+"""), " ")
                    .replace(Regex("""\s+"""), " ")
                    .trim()
                if (candClean.length < 2) return
                val candTokens = candClean.split(' ').filter { it.isNotBlank() }
                val baseBoost = if (isExplicitTag) 4 else 0

                if (candTokens.size >= 2) {
                    val candStemJoined = candTokens.joinToString(" ") { normalizeToken(it) }
                    val matched = rawClean.contains(candClean) ||
                        (candStemJoined.length >= 4 && stemmedJoined.contains(candStemJoined))
                    if (matched) {
                        val s = 26 + baseBoost + candTokens.size * 5 + candClean.length.coerceAtMost(18)
                        if (s > bestScore) bestScore = s
                        totalBonus += 3
                    }
                } else {
                    val tok = candTokens.first()
                    val stemTok = normalizeToken(tok)
                    val exactHit = rawTokens.any { it == tok }
                    val stemHit = !exactHit && stemTok.length >= 2 && stemmedTokens.any { it == stemTok }
                    val prefixHit = !exactHit && !stemHit && stemTok.length >= 4 &&
                        rawTokens.any { it.startsWith(stemTok) && it.length <= stemTok.length + 4 }
                    val s = when {
                        exactHit -> 18 + baseBoost + tok.length.coerceAtMost(10)
                        stemHit -> 14 + baseBoost + stemTok.length.coerceAtMost(10)
                        prefixHit -> 11 + baseBoost
                        else -> 0
                    }
                    if (s > bestScore) bestScore = s
                    if (s > 0) totalBonus += 2
                }
            }

            scoreCandidate(asset.name, isExplicitTag = false)
            for (tIdx in asset.tags.indices) {
                scoreCandidate(asset.tags[tIdx], isExplicitTag = true)
            }

            if (bestScore > 0) {
                scored.add(asset to (bestScore + totalBonus.coerceAtMost(8)))
            }
        }

        if (scored.isEmpty()) return emptyList()
        scored.sortWith(
            compareByDescending<Pair<CustomTaggedAsset, Int>> { it.second }
                .thenBy {
                    when (it.first.role) {
                        CustomAssetRole.PERSON_PORTRAIT -> 0
                        CustomAssetRole.LOGO_BADGE -> 1
                        CustomAssetRole.BACKGROUND_SCENE -> 2
                    }
                }
                .thenByDescending { it.first.createdAtMs }
        )
        return scored.take(maxResults).map { it.first }
    }

    private fun matchCatalogForBeat(
        text: String,
        recentIds: Collection<String>,
        recentKinds: Collection<AnimatedStickerKind>,
        lastPrimaryKind: AnimatedStickerKind?,
        kindUsageCounts: Map<AnimatedStickerKind, Int>,
        lastCategory: StickerCategory?,
        preferredCategory: StickerCategory? = null,
        enableSemanticFallback: Boolean = false,
        semanticIntent: BeatSemanticIntent = BeatSemanticIntent.NONE,
        parentContextText: String = "",
        preferredCategories: Set<StickerCategory> = emptySet(),
        requiredCategories: Set<StickerCategory>? = null,
        isStoryFableContext: Boolean = false,
        allowOptionalSvg: Boolean = false,
        contentStyle: AutoContentStyle = AutoContentStyle.AUTO_DETECT
    ): List<StickerCatalogEntry> = matchCatalogWithConfidence(
        text = text,
        recentIds = recentIds,
        recentKinds = recentKinds,
        lastPrimaryKind = lastPrimaryKind,
        kindUsageCounts = kindUsageCounts,
        lastCategory = lastCategory,
        preferredCategory = preferredCategory,
        enableSemanticFallback = enableSemanticFallback,
        semanticIntent = semanticIntent,
        parentContextText = parentContextText,
        preferredCategories = preferredCategories,
        requiredCategories = requiredCategories,
        isStoryFableContext = isStoryFableContext,
        allowOptionalSvg = allowOptionalSvg,
        contentStyle = contentStyle
    ).first

    private fun matchCatalogWithConfidence(
        text: String,
        recentIds: Collection<String>,
        recentKinds: Collection<AnimatedStickerKind>,
        lastPrimaryKind: AnimatedStickerKind?,
        kindUsageCounts: Map<AnimatedStickerKind, Int>,
        lastCategory: StickerCategory?,
        preferredCategory: StickerCategory? = null,
        enableSemanticFallback: Boolean = false,
        semanticIntent: BeatSemanticIntent = BeatSemanticIntent.NONE,
        parentContextText: String = "",
        preferredCategories: Set<StickerCategory> = emptySet(),
        requiredCategories: Set<StickerCategory>? = null,
        isStoryFableContext: Boolean = false,
        allowOptionalSvg: Boolean = false,
        contentStyle: AutoContentStyle = AutoContentStyle.AUTO_DETECT
    ): Pair<List<StickerCatalogEntry>, Int> {
        val rawLower = foldBnText(text)
        val parentLower = if (parentContextText.isNotBlank() && parentContextText != text) {
            foldBnText(parentContextText)
        } else {
            ""
        }
        val combinedContextLower = if (parentLower.isNotEmpty()) "$rawLower $parentLower" else rawLower

        val tokens = rawLower
            .split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+"""))
            .filter { it.isNotBlank() }
        val stemmedTokens = tokens.map { normalizeToken(it) }.filter { it.length >= 2 }
        val parentDomainTokens = if (parentLower.isNotEmpty()) {
            parentLower
                .split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+"""))
                .filter { it.length >= 2 && it !in stopWords }
        } else {
            emptyList()
        }
        if (stemmedTokens.isEmpty() && parentDomainTokens.isEmpty()) return emptyList<StickerCatalogEntry>() to 0

        val index = StickerCatalogRegistry.keywordIndex
        val hitScores = HashMap<StickerCatalogEntry, Int>(64)

        for (rawTok in tokens) {
            val normTok = normalizeToken(rawTok)
            if (normTok.length < 2) continue
            if (rawTok in stopWords && normTok in stopWords) continue
            val normFalseHit = NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(normTok, text)

            val matchedSet = HashSet<StickerCatalogEntry>()
            if (!NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(rawTok, text)) {
                index[rawTok]?.let { matchedSet.addAll(it) }
            }
            if (normTok != rawTok && !normFalseHit) {
                index[normTok]?.let { matchedSet.addAll(it) }
            }
            for (entry in matchedSet) {
                val isPrimary = entry.keywords.any { kw ->
                    val lk = foldBnText(kw)
                    (lk == rawTok || normalizeToken(lk) == normTok) &&
                        !NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(kw, text)
                }
                hitScores[entry] = (hitScores[entry] ?: 0) + if (isPrimary) 6 else 2
            }
        }

        // Context-anchor sparse/fragmented sub-beats with meaningful nouns from the parent cue
        if (parentDomainTokens.isNotEmpty() && hitScores.size < 4) {
            for (pTok in parentDomainTokens) {
                val pNorm = normalizeToken(pTok)
                if (pNorm.length < 2) continue
                val matchedSet = HashSet<StickerCatalogEntry>()
                if (!NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(pTok, parentContextText)) {
                    index[pTok]?.let { matchedSet.addAll(it) }
                }
                if (pNorm != pTok && !NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(pNorm, parentContextText)) {
                    index[pNorm]?.let { matchedSet.addAll(it) }
                }
                for (entry in matchedSet) {
                    val isPrimary = entry.keywords.any { kw ->
                        val lk = foldBnText(kw)
                        (lk == pTok || normalizeToken(lk) == pNorm) &&
                            !NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(kw, parentContextText)
                    }
                    hitScores[entry] = (hitScores[entry] ?: 0) + if (isPrimary) 3 else 1
                }
            }
        }

        // Fast compound-word substring check over canonical seeds only when direct index hits are sparse
        if (hitScores.size < 6) {
            for (entry in StickerCatalogRegistry.compoundFallbackEntries) {
                var subScore = 0
                for (kw in entry.keywords) {
                    if (NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit(kw, text)) continue
                    val lowerKw = foldBnText(kw)
                    if (lowerKw.length >= 5 && rawLower.contains(lowerKw)) {
                        subScore += 3
                    } else {
                        val normKw = normalizeToken(lowerKw)
                        if (normKw.length >= 4 && stemmedTokens.any { it.startsWith(normKw) }) {
                            subScore += 2
                        }
                    }
                }
                if (subScore > 0) {
                    hitScores[entry] = (hitScores[entry] ?: 0) + subScore
                }
            }
        }

        // Deep semantic script analyzer: refine ambiguous matches or elevate bare narrative beats with ADV_*/FLAT_* vectors
        val syntheticSemanticBoost = HashMap<StickerCatalogEntry, Int>()
        if (enableSemanticFallback && semanticIntent != BeatSemanticIntent.NONE) {
            val preferredKinds = semanticIntent.preferredKinds
            val maxRawBeforeBoost = hitScores.values.maxOrNull() ?: 0
            if (maxRawBeforeBoost < 10) {
                for (k in preferredKinds) {
                    val catEntry = StickerCatalogRegistry.defaultForKind(k)
                    val cur = hitScores[catEntry] ?: 0
                    val nextScore = maxOf(cur, 6) + if (cur > 0) 4 else 0
                    hitScores[catEntry] = nextScore
                    syntheticSemanticBoost[catEntry] = (syntheticSemanticBoost[catEntry] ?: 0) + (nextScore - cur)
                }
            } else {
                for (entry in hitScores.keys.toList()) {
                    if (entry.baseKind in preferredKinds) {
                        hitScores[entry] = (hitScores[entry] ?: 0) + 5
                        syntheticSemanticBoost[entry] = (syntheticSemanticBoost[entry] ?: 0) + 5
                    }
                }
            }
        }

        // Story / Fable / Animal / Bird / Folk Tale Narrative Intelligence:
        // Precompute once per beat (O(1)) and seed exact 2D animated story dioramas even on short poetic lines.
        val hasModernNewsAnchor = listOf(
            "পুলিশ", "র‍্যাব", "ডিবি", "থানা", "হাইকোর্ট", "সুপ্রিম কোর্ট", "মহাসড়ক", "বাস সংঘর্ষ",
            "বিএসএফ", "বিজিবি", "সংসদ", "নির্বাচন", "মন্ত্রণালয়", "আইএসপিআর", "প্রেস ব্রিফিং",
            "police", "high court", "highway", "parliament", "election", "ministry", "stock market"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val hasLocalStorySignal = listOf(
            "অনেক দিন আগের", "চারজন যুবক", "চার যুবক", "দুজন যুবক", "একজন যুবক", "গুপ্তধন",
            "স্বর্ণের টুকরো", "চার টুকরো সোনা", "সোনা-সম্পদ", "লোভ", "লোভী", "বিষ মিশিয়ে",
            "খাবারের মধ্যে বিষ", "বিষের প্রতিক্রিয়া", "বিষ মেশানো", "গল্পের শিক্ষা", "বিবেক",
            "বন্ধুত্ব", "মৃত্যুর কোলে", "কেউই বেঁচে রইল না", "ভোগ করতে পারল না", "রাজা", "রানী",
            "রাজপ্রাসাদ", "রূপকথা", "লোককথা", "কাঠুরে", "রাখাল বালক", "তৃষ্ণার্ত কাক",
            "খরগোশ", "কচ্ছপ", "শিয়াল", "সিংহ", "বানর", "কবুতর", "ময়ূর", "টুনটুনি",
            "পরী", "আলাদিনের চেরাগ", "জাদুর বন", "জমিদার বাড়ি", "ভূতের গল্প", "মায়ের ভালোবাসা",
            "বাবার ত্যাগ", "দাদির গল্প", "বীরবল", "গোপাল ভাঁড়", "সিন্দবাদ", "ধানক্ষেত", "নবান্ন",
            "once upon a time", "moral of the story", "fable", "folk tale", "fairy tale", "treasure"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val effectiveStoryMode = (isStoryFableContext || hasLocalStorySignal) && !hasModernNewsAnchor

        val isJourneyStoryBeat = listOf("অনেক দিন আগের", "চারজন যুবক", "গুপ্তধনের সন্ধানে", "অনেক পথ পাড়ি", "নির্জন জায়গায়", "যাত্রা শুরু", "দুই বন্ধু", "সওদাগর", "কাফেলা", "once upon a time", "treasure quest")
            .any { combinedContextLower.contains(foldBnText(it)) }
        val isGoldTreasureBeat = listOf("স্বর্ণের টুকরো", "মূল্যবান স্বর্ণ", "স্বর্ণ দেখে", "গুপ্তধন খুঁজে", "সোনা-সম্পদ", "এই সোনা দিয়ে", "সোনার মোহর", "ধনরত্ন", "সোনার চাবি", "সোনার আংটি", "মাটির ব্যাংক", "gold treasure", "four gold")
            .any { combinedContextLower.contains(foldBnText(it)) } &&
            !combinedContextLower.contains(foldBnText("পড়ে রইল")) &&
            !combinedContextLower.contains(foldBnText("ভোগ করতে পারল না"))
        val isGreedShadowBeat = listOf("জন্ম নিতে শুরু করল লোভ", "লোভে পড়ল", "লোভে অন্ধ", "লোভী মানুষ", "লোভই তার মালিক", "সম্পদের লোভ", "হিংসা", "স্বার্থপরতা", "greed", "selfishness")
            .any { combinedContextLower.contains(foldBnText(it)) } &&
            !combinedContextLower.contains(foldBnText("বিষ")) &&
            !combinedContextLower.contains(foldBnText("পড়ে রইল"))
        val isMarketFoodStoryBeat = effectiveStoryMode && listOf("খাবার সংগ্রহ", "বাজারে পাঠানো", "খাবার কেনার", "খাবার নিয়ে ফিরে", "খাবার খেতে শুরু", "অপেক্ষা করতে লাগল", "গ্রাম্য হাট", "ভোজন")
            .any { combinedContextLower.contains(foldBnText(it)) } &&
            !combinedContextLower.contains(foldBnText("বিষ"))
        val isConspiracyStoryBeat = effectiveStoryMode && listOf("ভয়ংকর এক চিন্তা", "ভয়ংকর চিন্তা", "বাকি দুজনকে হত্যা", "সমস্ত সোনা শুধু তাদের", "পরিকল্পনা অনুযায়ী", "আক্রমণ করল", "তাকে হত্যা করে", "গোপন পরিকল্পনা", "ষড়যন্ত্র", "ফন্দি", "বিশ্বাসঘাতকতা")
            .any { combinedContextLower.contains(foldBnText(it)) } &&
            !combinedContextLower.contains(foldBnText("বিষ"))
        val isPoisonStoryBeat = listOf("বিষ মিশিয়ে", "খাবারের মধ্যে বিষ", "বিষ মেশানো", "বিষের প্রতিক্রিয়া", "গোপনে বিষ", "বিষাক্ত খাবার", "poisoned food", "poison")
            .any { combinedContextLower.contains(foldBnText(it)) }
        val isTragicEndGoldBeat = effectiveStoryMode && listOf("মৃত্যুর কোলে", "কেউই বেঁচে রইল না", "সোনা সেখানেই পড়ে রইল", "চার টুকরো সোনা", "ভোগ করতে পারল না", "ধ্বংসের কারণ", "শূন্য হাত", "করুণ পরিণতি")
            .any { combinedContextLower.contains(foldBnText(it)) }
        val isMoralLessonBeat = listOf("গল্পের শিক্ষা", "নৈতিক শিক্ষা", "বিবেক", "বন্ধুত্ব", "বিশ্বাস", "মনে রাখবেন", "অন্যায়ের পথ", "জীবনের শিক্ষা", "আমানতদারিতা", "moral of the story", "conscience")
            .any { combinedContextLower.contains(foldBnText(it)) }
        val isAnimalFableBeat = listOf("সিংহ", "বাঘ", "শিয়াল", "খরগোশ", "কচ্ছপ", "হাতি", "হরিণ", "বানর", "ভালুক", "নেকড়ে", "পিঁপড়া", "কুকুর", "বিড়াল", "বনের রাজা", "পশুর গল্প", "lion", "fox", "rabbit", "tortoise", "elephant")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isBirdFableBeat = listOf("কাক", "তৃষ্ণার্ত কাক", "কবুতর", "ঘুঘু", "চড়ুই", "টুনটুনি", "দোয়েল", "ঈগল", "ময়ূর", "পেঁচা", "হাঁস", "সোনার ডিম", "টিয়া পাখি", "পাখির বাসা", "পাখির গল্প", "crow", "pigeon", "eagle", "sparrow", "peacock")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isKingPalaceBeat = listOf("রাজা", "রানী", "রাজপুত্র", "রাজকন্যা", "বাদশাহ", "রাজপ্রাসাদ", "সিংহাসন", "উজির", "রাজদরবার", "ঠাকুরমার ঝুলি", "king palace", "royal court")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isVillageStoryBeat = listOf("সৎ কাঠুরে", "কাঠুরে", "সোনার কুঠার", "রাখাল বালক", "বৃদ্ধ কৃষক", "লাঠির আঁটি", "একতাই বল", "ছোট্ট গ্রাম", "গ্রামের গল্প", "জেলের গল্প", "honest woodcutter", "shepherd boy", "village story")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isMagicFantasyBeat = (listOf("পরীর দেশ", "পরীর গল্প", "পরী রাজকন্যা", "জাদুর পরী", "জাদুর বন", "জাদুর প্রদীপ", "জাদুর কাঠি", "জাদু", "আলাদিন", "চেরাগ", "দৈত্য", "জাদুকর", "মায়াবী জঙ্গল", "উড়ন্ত গালিচা", "জোনাকি", "রূপকথা", "fairy tale", "magic lamp", "enchanted")
            .any { combinedContextLower.contains(foldBnText(it)) } ||
            Regex("""(?:^|\s)পর[ীি](?:র|দের)?(?:\s|$)""").containsMatchIn(combinedContextLower)) && !hasModernNewsAnchor
        val isOceanRiverBeat = listOf("সিন্দবাদ", "সমুদ্র যাত্রা", "সমুদ্রযাত্রা", "অজানা দ্বীপ", "মাঝি", "পালতোলা নৌকা", "জেলের নৌকা", "বাতিঘর", "জ্যোৎস্না রাত", "নদীর ঘাট", "নদীর গল্প", "সোনার মাছ", "ocean voyage", "sailboat", "river story")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isMysteryNightBeat = listOf("জমিদার বাড়ি", "ভূতের গল্প", "ভৌতিক গল্প", "ভুতুড়ে", "ভুতের ছায়া", "ভূতের ছায়া", "গা ছমছমে", "কুয়াশাচ্ছন্ন পথ", "গভীর রাত", "অমাবস্যার রাত", "পুরনো বটতলা", "রহস্যময় রাত", "রাতের ট্রেন", "haunted mansion", "mystery night", "spooky")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isFamilyLoveBeat = listOf("মায়ের ভালোবাসা", "মায়ের দোয়া", "বাবার ত্যাগ", "বাবার ভালোবাসা", "পরিবারের গল্প", "ভাই বোন", "বৃদ্ধ মা-বাবা", "দাদির গল্প", "নানির গল্প", "এতিম শিশু", "হৃদয়ছোঁয়া গল্প", "অসহায় পরিবার", "mother love", "family story")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isSchoolScienceKidBeat = (listOf("শিশুদের গল্প", "ছোটদের গল্প", "স্কুলের গল্প", "গ্রাম্য বিদ্যালয়", "বিদ্যালয়ের গল্প", "বিজ্ঞানী বালক", "ছোট বিজ্ঞানী", "পাঠশালা", "প্রিয় শিক্ষক", "বিজ্ঞানীর গল্প", "চাঁদের দেশ", "সৌরজগৎ", "ভালো অভ্যাস", "সময়ের মূল্য", "বই পড়া", "kids story", "school story")
            .any { combinedContextLower.contains(foldBnText(it)) } ||
            (effectiveStoryMode && listOf("বিদ্যালয়", "বিজ্ঞানী", "শিক্ষক", "পাঠ্যবই", "ছাত্র").any { combinedContextLower.contains(foldBnText(it)) })) && !hasModernNewsAnchor
        val isFarmHarvestBeat = listOf("ধানক্ষেত", "সোনার ফসল", "সোনালি ধান", "নবান্ন উৎসব", "বর্ষাকাল", "বর্ষা মৌসুম", "বৃষ্টির দিন", "শীতের সকাল", "শরৎকাল", "কাশফুল", "বসন্তকাল", "জলচক্র", "harvest", "monsoon story", "paddy field")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isAdventureCampBeat = listOf("পাহাড় অভিযান", "পাহাড়ি পথ", "ক্যাম্পফায়ার", "গুহার রহস্য", "আলী বাবা", "চিচিং ফাঁক", "মরূদ্যান", "মরুভূমি", "বরফের পাহাড়", "ড্রাগন", "হাল ছেড়ো না", "mountain adventure", "campfire", "secret cave")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor
        val isWiseWitBeat = listOf("বীরবল", "গোপাল ভাঁড়", "নাসিরুদ্দিন হোজ্জা", "জ্ঞানী বিচারক", "বিচারকের রায়", "বুদ্ধির গল্প", "ধাঁধার সমাধান", "গোয়েন্দা গল্প", "খলিফা ওমর", "wise judge", "birbal", "gopal bhar")
            .any { combinedContextLower.contains(foldBnText(it)) } && !hasModernNewsAnchor

        fun seedStoryKind(kind: AnimatedStickerKind) {
            val catEntry = StickerCatalogRegistry.defaultForKind(kind)
            hitScores[catEntry] = maxOf(hitScores[catEntry] ?: 0, 12)
        }
        if (isJourneyStoryBeat) seedStoryKind(AnimatedStickerKind.STORY_FABLE_JOURNEY_QUEST)
        if (isGoldTreasureBeat) seedStoryKind(AnimatedStickerKind.STORY_TREASURE_GOLD_FIND)
        if (isGreedShadowBeat) seedStoryKind(AnimatedStickerKind.STORY_GREED_SHADOW_THOUGHT)
        if (isMarketFoodStoryBeat) seedStoryKind(AnimatedStickerKind.STORY_MARKET_FOOD_ERRAND)
        if (isConspiracyStoryBeat) seedStoryKind(AnimatedStickerKind.STORY_CONSPIRACY_WHISPER_PLOT)
        if (isPoisonStoryBeat) seedStoryKind(AnimatedStickerKind.STORY_POISON_BOWL_BETRAYAL)
        if (isTragicEndGoldBeat) seedStoryKind(AnimatedStickerKind.STORY_TRAGIC_END_ABANDONED_GOLD)
        if (isMoralLessonBeat) seedStoryKind(AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL)
        if (isAnimalFableBeat) seedStoryKind(AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE)
        if (isBirdFableBeat) seedStoryKind(AnimatedStickerKind.STORY_BIRD_SKY_FABLE)
        if (isKingPalaceBeat) seedStoryKind(AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE)
        if (isVillageStoryBeat) seedStoryKind(AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE)
        if (isMagicFantasyBeat) seedStoryKind(AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY)
        if (isOceanRiverBeat) seedStoryKind(AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE)
        if (isMysteryNightBeat) seedStoryKind(AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT)
        if (isFamilyLoveBeat) seedStoryKind(AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION)
        if (isSchoolScienceKidBeat) seedStoryKind(AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID)
        if (isFarmHarvestBeat) seedStoryKind(AnimatedStickerKind.STORY_FARM_HARVEST_SEASON)
        if (isAdventureCampBeat) seedStoryKind(AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP)
        if (isWiseWitBeat) seedStoryKind(AnimatedStickerKind.STORY_WISE_COURT_JUSTICE)

        // Tactical Fact-News 2D Scenario Detection (Reference Video Style + All Requested News Domains)
        val beatEntityCount = extractEntityCountForBeat(text)
        val hasBunkerClashSignal = !effectiveStoryMode &&
            listOf("বিজিবি", "সেনাবাহিনী", "যৌথ বাহিনী", "সীমান্ত বাঙ্কার", "সীমান্তে", "কেএনএফ", "bgb", "bunker").any {
                combinedContextLower.contains(foldBnText(it))
            } &&
            listOf("গোলাগুলি", "গুলি বিনিময়", "বাঙ্কার", "কেএনএফ", "অভিযান", "সংঘর্ষ", "হামলা", "মর্টার").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasLineupCountSignal = !effectiveStoryMode && beatEntityCount in 1..20 &&
            (listOf("সদস্য", "আটক", "গ্রেপ্তার", "গ্রেফতার", "আসামি", "জঙ্গি", "ভুক্তভোগী", "ডাকাত", "সন্ত্রাসী", "অপহৃত", "জিম্মি").any {
                combinedContextLower.contains(foldBnText(it))
            } || (listOf("জন", "মানুষ", "নিখোঁজ", "আহত").any { combinedContextLower.contains(foldBnText(it)) } &&
                listOf("নিহত", "মারা", "মৃত্যু", "প্রাণহানি", "শহীদ").none { combinedContextLower.contains(foldBnText(it)) }))
        val hasWoundedTargetSignal = !effectiveStoryMode &&
            listOf("গুলিবিদ্ধ", "ল্যান্স নায়েক", "কাঁধে গুলি", "আহত বিজিবি", "আহত সেনা", "wounded soldier", "gunshot target").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasMapAttackSignal = !effectiveStoryMode &&
            (listOf("রাঙ্গামাটি", "বিলাইছড়ি", "বান্দরবান", "রুমা", "থানচি", "হাতিছড়া", "মিয়ানমার সীমান্ত", "হামলার পথ", "তুমব্রু", "টেকনাফ").any {
                combinedContextLower.contains(foldBnText(it))
            } || (listOf("ম্যাপ", "মানচিত্র", "করিডোর").any { combinedContextLower.contains(foldBnText(it)) } &&
                listOf("হামলা", "আক্রমণ", "পাল্টা অভিযান", "ক্ষেপণাস্ত্র", "অনুপ্রবেশ").any {
                    combinedContextLower.contains(foldBnText(it))
                })) && !combinedContextLower.contains(foldBnText("হেলিকপ্টার"))
        val hasHeliMedevacSignal = !effectiveStoryMode &&
            (combinedContextLower.contains(foldBnText("সামরিক হাসপাতাল")) ||
                combinedContextLower.contains(foldBnText("এয়ার অ্যাম্বুলেন্স")) ||
                (combinedContextLower.contains(foldBnText("হেলিকপ্টার")) &&
                    listOf("হাসপাতাল", "উদ্ধার", "স্থানান্তর", "চিকিৎসা", "চট্টগ্রাম", "সিএমএইচ").any {
                        combinedContextLower.contains(foldBnText(it))
                    }))
        val hasRadarPinSignal = !effectiveStoryMode &&
            listOf("পাহাড়ি আস্তানা", "অবস্থান শনাক্ত", "আস্তানায় অভিযান", "নম্বরযুক্ত পিন", "ক্রাইম স্পট", "একাধিক স্থানে অভিযান", "রাডার পিন").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasNightDroneSignal = !effectiveStoryMode &&
            listOf("ওয়াচটাওয়ার", "সার্চলাইট", "নজরদারি ড্রোন", "রাতের টহল", "চেকপোস্ট", "যৌথ বাহিনী টহল", "সাঁড়াশি অভিযান").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasNoCompromiseSignal = !effectiveStoryMode &&
            listOf("এক ইঞ্চি মাটি", "কোনো আপস হবে না", "আপস নয়", "আপসহীন", "সার্বভৌমত্ব রক্ষা", "এক ইঞ্চি জমি").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasUprootSignal = !effectiveStoryMode &&
            listOf("শিকড় উপড়ে", "মূলোৎপাটন", "জঙ্গিবাদ নির্মূল", "দুর্নীতির শিকড়", "অপরাধের শিকড়", "সন্ত্রাসের মূল").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasHospitalEcgSignal = !effectiveStoryMode &&
            (listOf("সুস্থতা কামনা", "দ্রুত সুস্থতা", "ইসিজি", "হৃদস্পন্দন", "আইসিইউ", "চিকিৎসাধীন").any {
                combinedContextLower.contains(foldBnText(it))
            } || (combinedContextLower.contains(foldBnText("হাসপাতালে ভর্তি")) &&
                !combinedContextLower.contains(foldBnText("অনেক মানুষ আহত"))))
        val hasKidnapSignal = !effectiveStoryMode &&
            listOf("অপহরণ", "অপহৃত", "কিডন্যাপ", "মুক্তিপণ", "জিম্মি উদ্ধার", "গুম", "kidnapping", "hostage").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasChildAbuseSignal = !effectiveStoryMode &&
            listOf("শিশু নির্যাতন", "শিশু অপব্যবহার", "শিশু শ্রম", "শিশু পাচার", "শিশু সুরক্ষা", "হেল্পলাইন ১০৯৮", "child abuse", "child protection").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasFoodInspectionSignal = !effectiveStoryMode &&
            (listOf("ভেজাল খাদ্য", "খাদ্যে ভেজাল", "খাদ্য সংকট", "খাদ্য বিতরণ", "খাদ্য নিরাপত্তা", "খাদ্যপণ্য", "খাদ্যগুদাম", "নিরাপদ খাদ্য", "food crisis", "food adulteration").any {
                combinedContextLower.contains(foldBnText(it))
            } || (combinedContextLower.contains(foldBnText("খাদ্য")) &&
                listOf("সংকট", "দাম", "মজুত", "বিতরণ", "রেশন", "তদারকি", "অভিযান", "সিন্ডিকেট").any {
                    combinedContextLower.contains(foldBnText(it))
                }))
        val hasRobberyTerrorCrimeSignal = !effectiveStoryMode &&
            listOf("ডাকাতি", "ডাকাত দল", "সন্ত্রাসী কর্মকাণ্ড", "খুনাখুনি", "হত্যাকাণ্ড", "ক্ষমতার অপব্যবহার", "অপব্যবহার", "ভুল তদন্ত", "ভুল চিকিৎসা", "robbery").any {
                combinedContextLower.contains(foldBnText(it))
            }

        fun seedNewsKind(kind: AnimatedStickerKind, baseScore: Int = 12) {
            val catEntry = StickerCatalogRegistry.defaultForKind(kind)
            hitScores[catEntry] = maxOf(hitScores[catEntry] ?: 0, baseScore)
        }
        if (hasBunkerClashSignal) seedNewsKind(AnimatedStickerKind.NEWS_BORDER_CLASH_BUNKER, 14)
        if (hasLineupCountSignal) seedNewsKind(AnimatedStickerKind.NEWS_NUMBERED_SUSPECT_LINEUP, 14)
        if (hasWoundedTargetSignal) seedNewsKind(AnimatedStickerKind.NEWS_WOUNDED_TARGET_HUD, 16)
        if (hasMapAttackSignal) seedNewsKind(AnimatedStickerKind.NEWS_MAP_ATTACK_ROUTE, 14)
        if (hasHeliMedevacSignal) seedNewsKind(AnimatedStickerKind.NEWS_MAP_HELI_EVAC, 16)
        if (hasRadarPinSignal) seedNewsKind(AnimatedStickerKind.NEWS_RADAR_PIN_CLUSTER, 14)
        if (hasNightDroneSignal) seedNewsKind(AnimatedStickerKind.NEWS_NIGHT_DRONE_SEARCHLIGHT, 14)
        if (hasNoCompromiseSignal) seedNewsKind(AnimatedStickerKind.NEWS_MAP_RULER_NO_COMPROMISE, 16)
        if (hasUprootSignal) seedNewsKind(AnimatedStickerKind.NEWS_UNDERGROUND_ROOT_UPROOT, 16)
        if (hasHospitalEcgSignal) seedNewsKind(AnimatedStickerKind.NEWS_HOSPITAL_ECG_RECOVERY, 16)
        if (hasKidnapSignal) seedNewsKind(AnimatedStickerKind.NEWS_KIDNAPPING_RESCUE_ALERT, 16)
        if (hasChildAbuseSignal) seedNewsKind(AnimatedStickerKind.NEWS_CHILD_PROTECTION_ABUSE, 16)
        if (hasFoodInspectionSignal) seedNewsKind(AnimatedStickerKind.NEWS_FOOD_CRISIS_INSPECTION, 15)
        if (hasRobberyTerrorCrimeSignal) seedNewsKind(AnimatedStickerKind.NEWS_ROBBERY_TERROR_CRIME, 12)

        // 8 Soft Reference-Style Explainer Detectors (active when not in classic folk-story fable mode)
        val hasSoftBalanceSignal = !effectiveStoryMode &&
            listOf("পক্ষে বিপক্ষে", "সুবিধা অসুবিধা", "নৈতিকতা", "বিবেচনা", "যুক্তিতর্ক", "আইনের শাসন", "ethics balance", "dilemma compare").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftCommunitySignal = !effectiveStoryMode &&
            listOf("সামাজিক বন্ধন", "তরুণ প্রজন্ম", "জননিরাপত্তা", "নাগরিক অধিকার", "স্বেচ্ছাসেবক", "সম্মিলিত একতা", "citizens circle", "civic unity").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftDiplomacySignal = !effectiveStoryMode &&
            listOf("বৈশ্বিক কূটনীতি", "দ্বিপাক্ষিক চুক্তি", "সমঝোতা স্মারক", "পররাষ্ট্র মন্ত্রণালয়", "আন্তর্জাতিক সম্পর্ক", "বাণিজ্য পথ", "global diplomacy").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftTimelineSignal = !effectiveStoryMode &&
            listOf("ঘটনাপ্রবাহ", "পর্যায়ক্রম", "ধারাবাহিকতা", "উৎপত্তি ও বিবর্তন", "গবেষণা ধাপ", "অর্থনৈতিক রোডম্যাপ", "story timeline").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftEconomySignal = !effectiveStoryMode &&
            listOf("সংসার খরচ", "জীবনযাত্রার ব্যয়", "আয় ব্যয়", "মাসিক বাজেট", "বাজার দর", "মূল্যস্ফীতি", "household budget").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftCourtSignal = !effectiveStoryMode &&
            listOf("সুপ্রিম কোর্ট", "হাইকোর্ট", "সাংবিধানিক", "চার্জশিট", "অভিযোগপত্র", "আইনি প্রক্রিয়া", "বিচার বিভাগ", "supreme court").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftTechShieldSignal = !effectiveStoryMode &&
            listOf("ডিজিটাল নিরাপত্তা", "সাইবার নিরাপত্তা", "তথ্য সুরক্ষা", "অনলাইন প্রতারণা", "হ্যাকিং প্রতিরোধ", "সাইবার অপরাধ", "digital safety").any {
                combinedContextLower.contains(foldBnText(it))
            }
        val hasSoftClimateSignal = !effectiveStoryMode &&
            listOf("পরিবেশ সুরক্ষা", "জলবায়ু ঝুঁকি", "নদী রক্ষা", "সবুজায়ন", "বৃক্ষরোপণ", "পরিবেশবান্ধব", "কৃষি খাত", "green ecology").any {
                combinedContextLower.contains(foldBnText(it))
            }
        if (hasSoftBalanceSignal) seedNewsKind(AnimatedStickerKind.SOFT_DECISION_BALANCE_CARD, 14)
        if (hasSoftCommunitySignal) seedNewsKind(AnimatedStickerKind.SOFT_SOCIETY_COMMUNITY_CIRCLE, 14)
        if (hasSoftDiplomacySignal) seedNewsKind(AnimatedStickerKind.SOFT_DIPLOMACY_GLOBE_ARCS, 14)
        if (hasSoftTimelineSignal) seedNewsKind(AnimatedStickerKind.SOFT_TIMELINE_CHAPTER_FLOW, 14)
        if (hasSoftEconomySignal) seedNewsKind(AnimatedStickerKind.SOFT_ECONOMY_BASKET_TREND, 14)
        if (hasSoftCourtSignal) seedNewsKind(AnimatedStickerKind.SOFT_COURTHOUSE_VERDICT_PILLAR, 14)
        if (hasSoftTechShieldSignal) seedNewsKind(AnimatedStickerKind.SOFT_TECH_SHIELD_VAULT, 14)
        if (hasSoftClimateSignal) seedNewsKind(AnimatedStickerKind.SOFT_NATURE_CLIMATE_LEAF, 14)

        if (hitScores.isEmpty()) return emptyList<StickerCatalogEntry>() to 0

        // Award strong phrase-match bonus to multi-word keywords (e.g., "বাংলাদেশ বিমান বাহিনী", "অজ্ঞাত উড়ন্ত বস্তু")
        val stemmedJoinedText = stemmedTokens.joinToString(" ")
        for (entry in hitScores.keys.toList()) {
            var phraseBonus = 0
            for (kw in entry.keywords) {
                if (' ' !in kw) continue
                val foldedKw = foldBnText(kw)
                if (rawLower.contains(foldedKw)) {
                    val wordCount = foldedKw.split(' ').count { it.isNotBlank() }
                    phraseBonus += 14 + wordCount * 4
                } else {
                    val stemmedKw = foldedKw.split(' ')
                        .filter { it.isNotBlank() }
                        .joinToString(" ") { normalizeToken(it) }
                    if (stemmedKw.length >= 6 && stemmedJoinedText.contains(stemmedKw)) {
                        val wordCount = stemmedKw.split(' ').size
                        phraseBonus += 10 + wordCount * 3
                    }
                }
            }
            if (phraseBonus > 0) {
                hitScores[entry] = (hitScores[entry] ?: 0) + phraseBonus
            }
        }

        // Strict anti-mismatch domain guards: prevent social/timer/sunrise/ghost/comic/foreign-flag leakage on serious scripts
        val allowSocialCta = listOf(
            "সাবস্ক্রাইব", "subscribe", "ফলো", "follow", "লাইক", "like", "চ্যানেল",
            "youtube", "ইউটিউব", "ফেসবুক", "facebook", "bookmark", "বুকমার্ক", "save", "শেয়ার"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowCountdown = listOf(
            "কাউন্টডাউন", "countdown", "timer", "টাইমার", "321", "3-2-1", "৩-২-১", "3 2 1"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowDawnArc = listOf(
            "ভোর", "সকাল", "দুপুর", "সূর্যোদয়", "dawn", "noon", "sunrise", "morning"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowGhost = listOf(
            "ভূত", "ভুত", "ভৌতিক", "পেত্নী", "অলৌকিক", "প্রেত", "অশরীরী", "ghost", "spooky", "haunted", "horror"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowComicHumor = roastSignals.any { combinedContextLower.contains(foldBnText(it)) } ||
            funnySignals.any { combinedContextLower.contains(foldBnText(it)) } ||
            listOf("পার্টি", "party", "celebration", "confetti", "উৎসব", "জন্মদিন", "আনন্দ")
                .any { combinedContextLower.contains(foldBnText(it)) }
        val allowWeirdGlitchCensor = listOf(
            "গ্লিচ", "glitch", "vhs", "rgb", "সেন্সর", "censored", "blur", "weird sound", "noise", "অদ্ভুত শব্দ"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val foreignCountryTokens = listOf(
            "গাজা", "ফিলিস্তিন", "ইসরায়েল", "ইসরায়েলি", "ইউক্রেন", "রাশিয়া", "আমেরিকা", "যুক্তরাষ্ট্র",
            "ভারত", "পাকিস্তান", "সুদান", "চীন", "মায়ানমার", "gaza", "palestine", "israel", "ukraine", "russia"
        )
        val mentionsForeignWithoutBd = foreignCountryTokens.any { combinedContextLower.contains(foldBnText(it)) } &&
            !combinedContextLower.contains("বাংলাদেশ")
        val allowSummitFlag = !mentionsForeignWithoutBd && (
            combinedContextLower.contains("বাংলাদেশ") ||
                combinedContextLower.contains("পতাকা") ||
                combinedContextLower.contains("flag") ||
                combinedContextLower.contains("রাষ্ট্রীয় মর্যাদা")
            )
        val allowWarWeapon = listOf(
            "যুদ্ধ", "হামলা", "আক্রমণ", "বোমা", "বিস্ফোরণ", "ক্ষেপণাস্ত্র", "মিসাইল", "সেনা", "সামরিক",
            "সীমান্ত", "গোলাগুলি", "অস্ত্র", "চাকু", "ছুরি", "গুলি", "ড্রোন", "নৌবাহিনী", "ট্যাংক",
            "war", "attack", "bomb", "missile", "military", "army", "border", "weapon", "knife", "gun", "drone", "strike"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowRoastMock = allowComicHumor || listOf(
            "ধস্তাধস্তি", "হৈচৈ", "বিতর্ক", "তর্ক", "মিম", "কমিক", "কার্টুন", "স্ক্যাম", "মিথ্যা",
            "সার্কাজম", "তাচ্ছিল্য", "সাবাস", "বাহবা", "কটাক্ষ", "খোঁচা", "চাপাবাজি", "ধাপ্পাবাজি", "ভণ্ডামি", "ব্যঙ্গ", "ভাওতাবাজি",
            "roast", "sarcasm", "meme", "clash", "comic", "fake", "expose", "lie"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowIslamicSpecific = listOf(
            "ইসলাম", "মসজিদ", "নামাজ", "সালাত", "রোজা", "রমজান", "ঈদ", "হজ", "হজ্ব", "কুরআন", "হাদিস",
            "হুজুর", "আলেম", "ইমাম", "দোয়া", "যাকাত", "আল্লাহ", "নবী", "তাহাজ্জুদ", "মাদ্রাসা", "ওয়াজ",
            "অজু", "ওযু", "জায়নামাজ", "সিজদা", "সেজদা", "জিকির", "তওবা", "ইস্তেগফার", "শোকরিয়া",
            "আলহামদুলিল্লাহ", "সুবহানাল্লাহ", "হালাল", "রিজিক", "আখিরাত", "জান্নাত", "কাবা", "মদিনা",
            "আকসা", "ওমরাহ", "ইফতার", "সেহরি", "তারাবি", "শবে কদর", "জুমা", "আযান", "সাহাবি", "সীরাত",
            "তাকওয়া", "সদকা", "ফিতরা", "ইজতেমা", "হিজরি",
            "islam", "islamic", "mosque", "namaz", "salah", "ramadan", "eid", "hajj", "quran", "hadith",
            "dua", "allah", "wudu", "sujood", "zakat", "umrah", "seerah", "sunnah", "halal", "jummah", "iftar", "dhikr"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowMedicalHospital = listOf(
            "হাসপাতাল", "ডাক্তার", "চিকিৎসক", "নার্স", "রোগী", "রোগ", "চিকিৎসা", "স্বাস্থ্য", "ওষুধ",
            "টিকা", "ভ্যাকসিন", "আহত", "দগ্ধ", "অ্যাম্বুলেন্স", "ডায়াবেটিস", "ক্যান্সার", "ডেঙ্গু", "জ্বর",
            "শরীর", "মানবদেহ", "জয়েন্ট", "হাঁটু", "কোমর", "হাড়", "মেরুদণ্ড", "পেশি", "স্নায়ু", "হৃৎপিণ্ড",
            "ফুসফুস", "কিডনি", "লিভার", "পাকস্থলী", "মস্তিষ্ক", "রক্তচাপ", "রক্তচলাচল", "ব্যথা", "বাত",
            "পুষ্টি", "ব্যায়াম", "ফিজিও", "অ্যানাটমি", "কার্টিলেজ", "লিগামেন্ট", "থাইরয়েড", "স্ট্রোক",
            "hospital", "doctor", "nurse", "patient", "health", "medical", "medicine", "vaccine", "injured",
            "ambulance", "joint", "bone", "spine", "anatomy", "muscle", "heart", "brain", "liver", "kidney", "nutrition", "fitness"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowAccidentCrash = listOf(
            "দুর্ঘটনা", "এক্সিডেন্ট", "অ্যাক্সিডেন্ট", "সংঘর্ষ", "উল্টে", "চাপা", "ধাক্কা", "লাইনচ্যুত",
            "লঞ্চডুবি", "নৌকাডুবি", "লঞ্চ ডুবি", "ফেরি ডুবি", "নৌকা ডুবি", "লচ ডুবি", "লচজে ডুবি",
            "ডুবি", "ডুবে", "নিখোঁজ", "ইঞ্জিন সমস্যা", "ব্রেক ফেল", "ধস", "বিস্ফোরণ", "আগুন",
            "অগ্নিকাণ্ড", "খাদে", "বিধ্বস্ত", "দগ্ধ",
            "accident", "crash", "collision", "derail", "capsize", "sink", "sinking", "collapse", "fire", "blast", "wreck"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowCrimeClash = allowWarWeapon || listOf(
            "কোপাকুপি", "কুপিয়ে", "কোপানো", "ছিনতাই", "ডাকাতি", "চুরি", "চোর", "চাঁদাবাজি", "গ্যাং", "সংঘর্ষ",
            "মারামারি", "হাতাহাতি", "গ্রেপ্তার", "গ্রেফতার", "আটক", "মামলা", "আসামি", "পুলিশ", "র‍্যাব", "ডিবি",
            "সিআইডি", "পিবিআই", "অপরাধ", "প্রতারণা", "স্ক্যাম", "জালিয়াতি", "হ্যাক", "মাদক", "পাচার",
            "দুর্নীতি", "ঘুষ", "হত্যা", "খুন", "অপহরণ", "ভাঙচুর", "সন্ত্রাস", "ক্রাইম", "জলদস্যু",
            "ধর্ষণ", "দর্শন এর সিকার", "নির্যাতন", "মাথায় আঘাত", "আঘাত", "আন্দোলন নেতা", "কলেজ ফাঁকি",
            "crime", "clash", "brawl", "police", "arrest", "scam", "fraud", "theft", "thief", "robbery", "gang",
            "murder", "assault", "hack", "corruption", "forensic", "smuggling"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowWarOrDefense = allowWarWeapon || listOf(
            "আকাশসীমা", "বিমান বাহিনী", "রাডার", "ভূরাজনীতি", "পরাশক্তি", "ন্যাটো", "যুদ্ধবিরতি", "প্রতিরক্ষা",
            "প্রতিরক্ষামন্ত্রী", "বিজিবি", "বিএসএফ", "গোলাগুলি", "গুলাগুলি", "যুদ্ধ সরঞ্জাম", "অস্ত্র সরঞ্জাম",
            "সেনাবাহিনী", "সাবমেরিন", "রণতরী", "ফ্রিগেট", "ফাইটার", "এয়ার ডিফেন্স", "নৌবাহিনী",
            "সশস্ত্র বাহিনী", "সীমান্ত উত্তেজনা", "সীমান্তে", "যুদ্ধবিমান", "ক্ষেপণাস্ত্র",
            "airspace", "radar", "geopolitics", "defense", "nato", "submarine", "frigate", "ceasefire", "fighter", "bsf", "bgb"
        ).any { combinedContextLower.contains(foldBnText(it)) }
        val allowSports = listOf(
            "খেলা", "ক্রিকেট", "ফুটবল", "ম্যাচ", "টুর্নামেন্ট", "বিশ্বকাপ", "বিপিএল", "আইপিএল", "অলিম্পিক",
            "গোল", "উইকেট", "সেঞ্চুরি", "স্টেডিয়াম", "খেলোয়াড়", "ব্যাটিং", "বোলিং", "কাবাডি", "দাবা",
            "ব্যাডমিন্টন", "টেনিস", "আর্চারি", "ম্যারাথন", "বক্সিং", "সাফ", "বিসিবি", "ফিফা", "পিচ",
            "cricket", "football", "match", "sport", "olympic", "fifa", "trophy", "tournament", "stadium",
            "goal", "wicket", "athlete", "batting", "bowling", "chess", "tennis"
        ).any { combinedContextLower.contains(foldBnText(it)) }

        val hasNonRepeatingKind = lastPrimaryKind != null && hitScores.entries.any { (e, hits) ->
            hits >= 2 && e.baseKind != lastPrimaryKind && e.id !in recentIds
        }

        val scored = hitScores.entries
            .asSequence()
            .filter { (entry, _) ->
                if (requiredCategories != null) {
                    entry.category in requiredCategories
                } else {
                    entry.category != StickerCategory.SVG_VECTOR ||
                        allowOptionalSvg ||
                        StickerCategory.SVG_VECTOR in preferredCategories
                }
            }
            .map { (entry, rawHits) ->
                var adjusted = rawHits
                if (!entry.id.contains("_x_")) adjusted += 2
                if (preferredCategory != null && entry.category == preferredCategory) adjusted += 10
                if (preferredCategories.isNotEmpty() && entry.category in preferredCategories) adjusted += 26
                if (NewsMatchSafetyEngine.shouldBlockEntryForNewsContext(entry, text, parentContextText, contentStyle, isStoryFableContext = effectiveStoryMode)) {
                    adjusted -= 350
                } else if (entry.id.startsWith("json_news_") && contentStyle != AutoContentStyle.AUTO_DETECT) {
                    adjusted += 2
                }
                if (!allowSocialCta && (entry.baseKind == AnimatedStickerKind.SUBSCRIBE_CTA ||
                        entry.baseKind == AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL ||
                        entry.category == StickerCategory.SOCIAL_BRANDS)
                ) {
                    adjusted -= 220
                }
                if (!allowCountdown && entry.baseKind == AnimatedStickerKind.COUNTDOWN_TIMER) {
                    adjusted -= 180
                }
                if (!allowDawnArc && entry.baseKind == AnimatedStickerKind.DAWN_TO_NOON_ARC) {
                    adjusted -= 160
                }
                if (!allowGhost && (entry.baseKind == AnimatedStickerKind.GHOST_SPOOKY ||
                        entry.id.contains("ghost", ignoreCase = true))
                ) {
                    adjusted -= 220
                }
                if (!allowComicHumor && (entry.baseKind == AnimatedStickerKind.CELEBRATION_CONFETTI ||
                        entry.baseKind == AnimatedStickerKind.LAUGH_LOL_BURST ||
                        entry.baseKind == AnimatedStickerKind.CLOWN_EXPOSE_BADGE)
                ) {
                    adjusted -= 180
                }
                if (!allowWeirdGlitchCensor && (entry.baseKind == AnimatedStickerKind.WEIRD_SOUND_SFX ||
                        entry.baseKind == AnimatedStickerKind.GLITCH_VFX ||
                        entry.baseKind == AnimatedStickerKind.CENSORED_BAR)
                ) {
                    adjusted -= 160
                }
                if (!allowSummitFlag && entry.baseKind == AnimatedStickerKind.SUMMIT_FLAG) {
                    adjusted -= 180
                }
                if (!allowWarWeapon && (entry.baseKind == AnimatedStickerKind.MISSILE_ROCKET ||
                        entry.baseKind == AnimatedStickerKind.ARMY_TANK ||
                        entry.baseKind == AnimatedStickerKind.NAVY_WARSHIP ||
                        entry.baseKind == AnimatedStickerKind.EXPLOSION ||
                        entry.baseKind == AnimatedStickerKind.KNIFE_DAGGER ||
                        entry.baseKind == AnimatedStickerKind.TARGET_SCOPE ||
                        entry.baseKind == AnimatedStickerKind.DRONE_STRIKE ||
                        entry.baseKind == AnimatedStickerKind.AMBUSH_RADAR)
                ) {
                    adjusted -= 190
                }
                if (!allowWarOrDefense && (entry.baseKind == AnimatedStickerKind.STORY_GEO_WAR_BRIEFING ||
                        entry.baseKind == AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT ||
                        entry.baseKind == AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY ||
                        entry.baseKind == AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC ||
                        entry.baseKind == AnimatedStickerKind.DRONE_BORDER_FLEET)
                ) {
                    adjusted -= 180
                }
                if (!allowRoastMock && (entry.baseKind == AnimatedStickerKind.ROAST_FIRE_MIC ||
                        entry.baseKind == AnimatedStickerKind.ROAST_MIC_SPOTLIGHT ||
                        entry.baseKind == AnimatedStickerKind.SARCASM_EYEROLL ||
                        entry.baseKind == AnimatedStickerKind.CAP_LIE_DETECTOR ||
                        entry.baseKind == AnimatedStickerKind.STORY_COMIC_CLASH_BUBBLE)
                ) {
                    adjusted -= 180
                }
                if (!allowIslamicSpecific && (entry.baseKind == AnimatedStickerKind.HUZUR_SCHOLAR ||
                        entry.baseKind == AnimatedStickerKind.MOSQUE_ISLAMIC ||
                        entry.baseKind == AnimatedStickerKind.SALAH_SUJOOD_CYCLE ||
                        entry.baseKind == AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER ||
                        entry.baseKind == AnimatedStickerKind.MISSED_SUJOOD_GRID_96 ||
                        entry.baseKind == AnimatedStickerKind.HADITH_BOOK_CARD ||
                        entry.baseKind == AnimatedStickerKind.CRESCENT_RAMADAN ||
                        entry.baseKind == AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR)
                ) {
                    adjusted -= 190
                }
                if (!allowMedicalHospital && (entry.baseKind == AnimatedStickerKind.HOSPITAL ||
                        entry.baseKind == AnimatedStickerKind.MEDICINE_PILL ||
                        entry.baseKind == AnimatedStickerKind.NURSING_CAP ||
                        entry.baseKind == AnimatedStickerKind.DOCTOR_NURSE ||
                        entry.baseKind == AnimatedStickerKind.INJURED_MEDICAL ||
                        entry.baseKind == AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY)
                ) {
                    adjusted -= 170
                }
                if (!allowAccidentCrash && (entry.baseKind == AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE ||
                        entry.baseKind == AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS ||
                        entry.baseKind == AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION ||
                        entry.baseKind == AnimatedStickerKind.STORY_LAUNCH_WATER_RESCUE ||
                        entry.baseKind == AnimatedStickerKind.STORY_AVIATION_CRASH_ALERT ||
                        entry.baseKind == AnimatedStickerKind.ACCIDENT_CRASH)
                ) {
                    adjusted -= 180
                }
                if (!allowCrimeClash && entry.baseKind == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT) {
                    adjusted -= 180
                }
                if (!allowWarOrDefense && entry.baseKind == AnimatedStickerKind.STORY_BORDER_CLASH_ALERT) {
                    adjusted -= 180
                }
                if (!allowSports && entry.baseKind == AnimatedStickerKind.SPORTS_TROPHY) {
                    adjusted -= 170
                }
                // Precision compound-scenario boosts so specific multi-word news scripts pick exact dioramas
                val hasBikeOrBusCrash = (combinedContextLower.contains(foldBnText("মোটর")) ||
                    combinedContextLower.contains(foldBnText("বাইক")) ||
                    combinedContextLower.contains(foldBnText("বাস")) ||
                    combinedContextLower.contains(foldBnText("ট্রাক")) ||
                    combinedContextLower.contains(foldBnText("সিএনজি"))) &&
                    (combinedContextLower.contains(foldBnText("সংঘর্ষ")) ||
                        combinedContextLower.contains(foldBnText("দুর্ঘটনা")) ||
                        combinedContextLower.contains(foldBnText("চাপা")) ||
                        combinedContextLower.contains(foldBnText("উল্টে")))
                if (hasBikeOrBusCrash && entry.baseKind == AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS) {
                    adjusted += 28
                }
                val hasFireOrGasBlast = (combinedContextLower.contains(foldBnText("আগুন")) ||
                    combinedContextLower.contains(foldBnText("অগ্নিকাণ্ড")) ||
                    combinedContextLower.contains(foldBnText("দগ্ধ"))) &&
                    (combinedContextLower.contains(foldBnText("ফ্যাক্টরি")) ||
                        combinedContextLower.contains(foldBnText("কারখানা")) ||
                        combinedContextLower.contains(foldBnText("গ্যাস")) ||
                        combinedContextLower.contains(foldBnText("বিস্ফোরণ")) ||
                        combinedContextLower.contains(foldBnText("দোকান")) ||
                        combinedContextLower.contains(foldBnText("সিলিন্ডার")))
                if (hasFireOrGasBlast && entry.baseKind == AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION) {
                    adjusted += 30
                }
                val hasLaunchSink = (combinedContextLower.contains(foldBnText("লঞ্চ")) ||
                    combinedContextLower.contains(foldBnText("লচ")) ||
                    combinedContextLower.contains(foldBnText("ফেরি")) ||
                    combinedContextLower.contains(foldBnText("নৌকা")) ||
                    combinedContextLower.contains(foldBnText("ট্রলার"))) &&
                    (combinedContextLower.contains(foldBnText("ডুবি")) ||
                        combinedContextLower.contains(foldBnText("ডুবে")) ||
                        combinedContextLower.contains(foldBnText("নিখোঁজ")) ||
                        combinedContextLower.contains(foldBnText("ইঞ্জিন")))
                if (hasLaunchSink && entry.baseKind == AnimatedStickerKind.STORY_LAUNCH_WATER_RESCUE) {
                    adjusted += 34
                }
                val hasPlaneCrash = (combinedContextLower.contains(foldBnText("বিমান")) ||
                    combinedContextLower.contains(foldBnText("হেলিকপ্টার")) ||
                    combinedContextLower.contains(foldBnText("উড়োজাহাজ"))) &&
                    (combinedContextLower.contains(foldBnText("বিধ্বস্ত")) ||
                        combinedContextLower.contains(foldBnText("দুর্ঘটনা")) ||
                        combinedContextLower.contains(foldBnText("আছড়ে")) ||
                        combinedContextLower.contains("crash"))
                if (hasPlaneCrash && entry.baseKind == AnimatedStickerKind.STORY_AVIATION_CRASH_ALERT) {
                    adjusted += 34
                }
                val hasBorderClash = (combinedContextLower.contains(foldBnText("সীমান্ত")) ||
                    combinedContextLower.contains(foldBnText("বিএসএফ")) ||
                    combinedContextLower.contains(foldBnText("বিজিবি"))) &&
                    (combinedContextLower.contains(foldBnText("গোলাগুলি")) ||
                        combinedContextLower.contains(foldBnText("গুলাগুলি")) ||
                        combinedContextLower.contains(foldBnText("গুলি")) ||
                        combinedContextLower.contains(foldBnText("সংঘর্ষ")) ||
                        combinedContextLower.contains(foldBnText("উত্তেজনা")))
                if (hasBorderClash && entry.baseKind == AnimatedStickerKind.STORY_BORDER_CLASH_ALERT) {
                    adjusted += 32
                }
                val hasElectricOrSnake = combinedContextLower.contains(foldBnText("বিদ্যুৎস্পৃষ্ট")) ||
                    combinedContextLower.contains(foldBnText("বিদ্যুৎ সংস্পর্শ")) ||
                    combinedContextLower.contains(foldBnText("কারেন্ট শক")) ||
                    combinedContextLower.contains(foldBnText("সাপের কামড়")) ||
                    combinedContextLower.contains(foldBnText("রাসেলস ভাইপার")) ||
                    combinedContextLower.contains("snakebite") ||
                    combinedContextLower.contains("electrocution")
                if (hasElectricOrSnake && entry.baseKind == AnimatedStickerKind.STORY_HAZARD_ELECTRIC_SNAKE) {
                    adjusted += 34
                }

                // Story / Fable / Animal / Bird / Folk Tale Narrative Intelligence:
                // Prevent modern newsroom sirens/police-tape/stock-charts from hijacking stories & boost exact 2D story dioramas.
                if (effectiveStoryMode) {
                    if (entry.baseKind == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT ||
                        entry.baseKind == AnimatedStickerKind.SHIELD_DEFENSE ||
                        entry.baseKind == AnimatedStickerKind.HANDCUFFS_ARREST ||
                        entry.baseKind == AnimatedStickerKind.BREAKING_SIREN ||
                        entry.baseKind == AnimatedStickerKind.INFLATION_TAG ||
                        entry.baseKind == AnimatedStickerKind.CHART_UP ||
                        entry.baseKind == AnimatedStickerKind.PRICE_DROP_CHART ||
                        entry.baseKind == AnimatedStickerKind.GOODS_MARKET ||
                        entry.baseKind == AnimatedStickerKind.ARMY_TANK ||
                        entry.baseKind == AnimatedStickerKind.MISSILE_ROCKET ||
                        entry.baseKind == AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE ||
                        entry.baseKind == AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS ||
                        entry.baseKind == AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION ||
                        entry.baseKind == AnimatedStickerKind.STORY_BORDER_CLASH_ALERT ||
                        entry.baseKind == AnimatedStickerKind.KNIFE_DAGGER ||
                        entry.baseKind == AnimatedStickerKind.TERROR_DANGER
                    ) {
                        adjusted -= 220
                    }
                }

                if (isJourneyStoryBeat && entry.baseKind == AnimatedStickerKind.STORY_FABLE_JOURNEY_QUEST) adjusted += 42
                if (isGoldTreasureBeat && entry.baseKind == AnimatedStickerKind.STORY_TREASURE_GOLD_FIND) adjusted += 44
                if (isGreedShadowBeat && entry.baseKind == AnimatedStickerKind.STORY_GREED_SHADOW_THOUGHT) adjusted += 44
                if (isMarketFoodStoryBeat && entry.baseKind == AnimatedStickerKind.STORY_MARKET_FOOD_ERRAND) adjusted += 46
                if (isConspiracyStoryBeat && entry.baseKind == AnimatedStickerKind.STORY_CONSPIRACY_WHISPER_PLOT) adjusted += 48
                if (isPoisonStoryBeat && entry.baseKind == AnimatedStickerKind.STORY_POISON_BOWL_BETRAYAL) adjusted += 52
                if (isTragicEndGoldBeat && entry.baseKind == AnimatedStickerKind.STORY_TRAGIC_END_ABANDONED_GOLD) adjusted += 50
                if (isMoralLessonBeat && entry.baseKind == AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL) adjusted += 48
                if (isAnimalFableBeat && entry.baseKind == AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE) adjusted += 42
                if (isBirdFableBeat && entry.baseKind == AnimatedStickerKind.STORY_BIRD_SKY_FABLE) adjusted += 44
                if (isKingPalaceBeat && entry.baseKind == AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE) adjusted += 44
                if (isVillageStoryBeat && entry.baseKind == AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE) adjusted += 44
                if (isMagicFantasyBeat && entry.baseKind == AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY) adjusted += 48
                if (isOceanRiverBeat && entry.baseKind == AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE) adjusted += 48
                if (isMysteryNightBeat && entry.baseKind == AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT) adjusted += 48
                if (isFamilyLoveBeat && entry.baseKind == AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION) adjusted += 48
                if (isSchoolScienceKidBeat && entry.baseKind == AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID) adjusted += 46
                if (isFarmHarvestBeat && entry.baseKind == AnimatedStickerKind.STORY_FARM_HARVEST_SEASON) adjusted += 46
                if (isAdventureCampBeat && entry.baseKind == AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP) adjusted += 46
                if (isWiseWitBeat && entry.baseKind == AnimatedStickerKind.STORY_WISE_COURT_JUSTICE) adjusted += 48

                if (hasBunkerClashSignal && entry.baseKind == AnimatedStickerKind.NEWS_BORDER_CLASH_BUNKER) adjusted += 24
                if (hasLineupCountSignal && entry.baseKind == AnimatedStickerKind.NEWS_NUMBERED_SUSPECT_LINEUP) adjusted += 28
                if (hasWoundedTargetSignal && entry.baseKind == AnimatedStickerKind.NEWS_WOUNDED_TARGET_HUD) adjusted += 34
                if (hasMapAttackSignal && entry.baseKind == AnimatedStickerKind.NEWS_MAP_ATTACK_ROUTE) adjusted += 16
                if (hasHeliMedevacSignal && entry.baseKind == AnimatedStickerKind.NEWS_MAP_HELI_EVAC) adjusted += 36
                if (hasRadarPinSignal && entry.baseKind == AnimatedStickerKind.NEWS_RADAR_PIN_CLUSTER) adjusted += 30
                if (hasNightDroneSignal && entry.baseKind == AnimatedStickerKind.NEWS_NIGHT_DRONE_SEARCHLIGHT) adjusted += 28
                if (hasNoCompromiseSignal && entry.baseKind == AnimatedStickerKind.NEWS_MAP_RULER_NO_COMPROMISE) adjusted += 36
                if (hasUprootSignal && entry.baseKind == AnimatedStickerKind.NEWS_UNDERGROUND_ROOT_UPROOT) adjusted += 36
                if (hasHospitalEcgSignal && entry.baseKind == AnimatedStickerKind.NEWS_HOSPITAL_ECG_RECOVERY) adjusted += 34
                if (hasKidnapSignal && entry.baseKind == AnimatedStickerKind.NEWS_KIDNAPPING_RESCUE_ALERT) adjusted += 36
                if (hasChildAbuseSignal && entry.baseKind == AnimatedStickerKind.NEWS_CHILD_PROTECTION_ABUSE) adjusted += 38
                if (hasFoodInspectionSignal && entry.baseKind == AnimatedStickerKind.NEWS_FOOD_CRISIS_INSPECTION) adjusted += 32
                if (hasRobberyTerrorCrimeSignal && entry.baseKind == AnimatedStickerKind.NEWS_ROBBERY_TERROR_CRIME) adjusted += 18
                if (hasSoftBalanceSignal && entry.baseKind == AnimatedStickerKind.SOFT_DECISION_BALANCE_CARD) adjusted += 22
                if (hasSoftCommunitySignal && entry.baseKind == AnimatedStickerKind.SOFT_SOCIETY_COMMUNITY_CIRCLE) adjusted += 22
                if (hasSoftDiplomacySignal && entry.baseKind == AnimatedStickerKind.SOFT_DIPLOMACY_GLOBE_ARCS) adjusted += 22
                if (hasSoftTimelineSignal && entry.baseKind == AnimatedStickerKind.SOFT_TIMELINE_CHAPTER_FLOW) adjusted += 22
                if (hasSoftEconomySignal && entry.baseKind == AnimatedStickerKind.SOFT_ECONOMY_BASKET_TREND) adjusted += 22
                if (hasSoftCourtSignal && entry.baseKind == AnimatedStickerKind.SOFT_COURTHOUSE_VERDICT_PILLAR) adjusted += 24
                if (hasSoftTechShieldSignal && entry.baseKind == AnimatedStickerKind.SOFT_TECH_SHIELD_VAULT) adjusted += 22
                if (hasSoftClimateSignal && entry.baseKind == AnimatedStickerKind.SOFT_NATURE_CLIMATE_LEAF) adjusted += 22

                if (entry.id in recentIds) adjusted -= 60
                if (entry.baseKind == lastPrimaryKind) {
                    adjusted -= if (hasNonRepeatingKind) 120 else 35
                }
                if (entry.baseKind in recentKinds) adjusted -= 26
                adjusted -= (kindUsageCounts[entry.baseKind] ?: 0) * 9
                if (lastCategory != null && entry.category == lastCategory) adjusted -= 4
                Triple(entry, rawHits, adjusted)
            }
            .sortedWith(
                compareByDescending<Triple<StickerCatalogEntry, Int, Int>> { it.third }
                    .thenByDescending { it.second }
                    .thenBy { it.first.id }
            )

        // Filter out heavily penalized off-domain hits so semantic/fallback can step in cleanly
        val viable = scored.filter { it.third > -50 }.toList()
        if (viable.isEmpty()) return emptyList<StickerCatalogEntry>() to 0

        val firstTriple = viable.first()
        val first = firstTriple.first
        val bestConfidence = (firstTriple.second - (syntheticSemanticBoost[first] ?: 0)).coerceAtLeast(0)
        // Pick a second distinct visual from a different baseKind only occasionally when fresh
        val second = viable.drop(1)
            .firstOrNull { (cand, rawHits, _) ->
                rawHits >= 4 &&
                    cand.baseKind != first.baseKind &&
                    cand.baseKind != lastPrimaryKind &&
                    cand.id != first.id &&
                    cand.id !in recentIds
            }?.first

        val list = if (second != null) listOf(first, second) else listOf(first)
        return list to bestConfidence
    }

    fun extractFocusKeyword(text: String): String {
        val words = text.trim()
            .split(Regex("""[\s,।.!?;:'"()\[\]{}\-–—/]+"""))
            .map { it.trim() }
            .filter { word ->
                val lower = word.lowercase()
                word.length >= 3 && lower !in stopWords && !lower.all { ch -> ch.isDigit() }
            }

        if (words.isEmpty()) return text.trim().take(18)

        val bestSingle = words.maxByOrNull { it.length } ?: words.first()
        val bestIdx = words.indexOf(bestSingle)
        val nextWord = words.getOrNull(bestIdx + 1)
        val combined = if (nextWord != null && (bestSingle.length + nextWord.length + 1) <= 20) {
            "$bestSingle $nextWord"
        } else {
            bestSingle
        }
        return combined.take(22)
    }

    fun buildCuesFromProject(project: NewsProject): List<SubtitleCue> {
        if (project.subtitles.cues.isNotEmpty()) {
            return project.subtitles.cues
        }

        val rawScript = project.scriptText.trim().ifBlank {
            "${project.headlineText}. ${project.subHeadlineText}"
        }
        val audioDur = project.audio.voiceoverDurationMs.takeIf { it > 1500L }
            ?: project.totalDurationMs.takeIf { it > 1500L }
            ?: 0L

        return parseScriptToTimedCues(rawScript, audioDur)
    }

    fun parseScriptToTimedCues(rawScript: String, totalAudioMs: Long = 0L): List<SubtitleCue> {
        val trimmed = rawScript.trim()
        if (trimmed.isEmpty()) return emptyList()

        if (trimmed.contains("-->")) {
            val srtCues = SrtParser.parse(trimmed)
            if (srtCues.isNotEmpty()) return srtCues
        }

        val lines = trimmed.lines().map { it.trim() }.filter { it.isNotEmpty() }
        val explicitCues = mutableListOf<SubtitleCue>()
        var foundTimestamps = false

        for (i in lines.indices) {
            val line = lines[i]
            val rangeM = rangeRegex.find(line)
            if (rangeM != null) {
                foundTimestamps = true
                val startMs = (rangeM.groupValues[1].toLong() * 60L + rangeM.groupValues[2].toLong()) * 1000L
                val endMs = ((rangeM.groupValues[3].toLong() * 60L + rangeM.groupValues[4].toLong()) * 1000L)
                    .coerceAtLeast(startMs + 1200L)
                val body = rangeM.groupValues[5].trim()
                if (body.isNotEmpty()) {
                    explicitCues.add(
                        SubtitleCue(index = explicitCues.size + 1, startMs = startMs, endMs = endMs, text = body)
                    )
                }
                continue
            }

            val singleM = singleStampRegex.find(line)
            if (singleM != null) {
                foundTimestamps = true
                val startMs = (singleM.groupValues[1].toLong() * 60L + singleM.groupValues[2].toLong()) * 1000L
                val body = singleM.groupValues[3].trim()
                if (body.isNotEmpty()) {
                    explicitCues.add(
                        SubtitleCue(index = explicitCues.size + 1, startMs = startMs, endMs = startMs + 2800L, text = body)
                    )
                }
            }
        }

        if (foundTimestamps && explicitCues.isNotEmpty()) {
            val sorted = explicitCues.sortedBy { it.startMs }.toMutableList()
            for (i in 0 until sorted.lastIndex) {
                val cur = sorted[i]
                val nextStart = sorted[i + 1].startMs
                if (cur.endMs > nextStart || cur.endMs == cur.startMs + 2800L) {
                    sorted[i] = cur.copy(endMs = nextStart.coerceAtLeast(cur.startMs + 900L))
                }
            }
            if (totalAudioMs > sorted.last().startMs + 1000L) {
                val last = sorted.last()
                sorted[sorted.lastIndex] = last.copy(endMs = totalAudioMs)
            }
            return sorted
        }

        val sentences = trimmed.split(Regex("""[।.!?\n]+"""))
            .map { it.trim() }
            .filter { it.isNotEmpty() }

        if (sentences.isEmpty()) return emptyList()

        val targetTotal = if (totalAudioMs >= sentences.size * 1200L) {
            totalAudioMs
        } else {
            sentences.size * 3000L
        }
        val totalChars = sentences.sumOf { it.length.coerceAtLeast(6) }.toDouble()
        var cursorMs = 0L

        return sentences.mapIndexed { idx, sentence ->
            val weight = sentence.length.coerceAtLeast(6) / totalChars
            val dur = if (idx == sentences.lastIndex) {
                (targetTotal - cursorMs).coerceAtLeast(1200L)
            } else {
                (targetTotal * weight).toLong().coerceAtLeast(1300L)
            }
            val cue = SubtitleCue(
                index = idx + 1,
                startMs = cursorMs,
                endMs = cursorMs + dur,
                text = sentence
            )
            cursorMs += dur
            cue
        }
    }

    /** Formats timed cues into standard SubRip (.srt) text so script files can be exported directly. */
    fun formatCuesAsSrt(cues: List<SubtitleCue>): String {
        if (cues.isEmpty()) return ""
        val sb = StringBuilder()
        cues.sortedBy { it.startMs }.forEachIndexed { i, cue ->
            val start = cue.startMs.coerceAtLeast(0L)
            val end = cue.endMs.coerceAtLeast(start + 300L)
            sb.append(i + 1).append('\n')
            sb.append(formatSrtTime(start)).append(" --> ").append(formatSrtTime(end)).append('\n')
            sb.append(cue.text.trim()).append("\n\n")
        }
        return sb.toString()
    }

    private fun formatSrtTime(ms: Long): String {
        val totalSec = ms / 1000L
        val millis = (ms % 1000L).toInt()
        val hrs = (totalSec / 3600L).toInt()
        val mins = ((totalSec % 3600L) / 60L).toInt()
        val secs = (totalSec % 60L).toInt()
        return String.format(java.util.Locale.US, "%02d:%02d:%02d,%03d", hrs, mins, secs, millis)
    }

    /**
     * Converts a merged [VisualBeat] into one or more [StoryboardBeatSlice]s.
     * - Multi-cue beats merged from rapid 1–2 word SRT lines ([VisualBeat.cues].size > 1)
     *   remain intact within 2.2s–6.5s (no micro-cuts on short SRT lines).
     * - Single long unbroken sentence cues (> 1.45× target beat) are subdivided cleanly so
     *   12-second narration blocks never stall on a single static visual.
     */
    private fun expandVisualBeatToSlices(
        beat: VisualBeat,
        targetBeatMs: Long = 1850L
    ): List<StoryboardBeatSlice> {
        val dur = (beat.endMs - beat.startMs).coerceAtLeast(1000L)
        val cleanText = beat.mergedText.replace('\n', ' ').trim()
        val words = cleanText.split(Regex("""\s+""")).filter { it.isNotBlank() }

        if (beat.cues.size > 1) {
            if (dur <= CueMerger.DEFAULT_MAX_BEAT_MS || words.size < 4) {
                return listOf(StoryboardBeatSlice(beat.startMs, beat.endMs, cleanText, cleanText))
            }
            val minSliceMs = maxOf(targetBeatMs, CueMerger.DEFAULT_MIN_BEAT_MS)
            val beatCount = ((dur + minSliceMs / 2L) / minSliceMs).toInt().coerceIn(2, 8).coerceAtMost(words.size)
            val slices = mutableListOf<StoryboardBeatSlice>()
            val perBeatDur = dur / beatCount
            for (b in 0 until beatCount) {
                val wStart = (words.size * b) / beatCount
                val wEnd = if (b == beatCount - 1) words.size else (words.size * (b + 1)) / beatCount
                val sliceText = words.subList(wStart, wEnd).joinToString(" ").ifBlank { cleanText }
                val bStart = beat.startMs + b * perBeatDur
                val bEnd = if (b == beatCount - 1) beat.endMs else beat.startMs + (b + 1) * perBeatDur
                slices.add(StoryboardBeatSlice(bStart, bEnd, sliceText, cleanText))
            }
            return slices
        }

        if (dur <= (targetBeatMs * 1.45f).toLong() || (dur <= 4200L && words.size < 8) || words.size < 4) {
            return listOf(StoryboardBeatSlice(beat.startMs, beat.endMs, cleanText, cleanText))
        }

        val beatCount = ((dur + targetBeatMs / 2L) / targetBeatMs).toInt().coerceIn(2, 8).coerceAtMost(words.size)
        val slices = mutableListOf<StoryboardBeatSlice>()
        val perBeatDur = dur / beatCount

        for (b in 0 until beatCount) {
            val wStart = (words.size * b) / beatCount
            val wEnd = if (b == beatCount - 1) words.size else (words.size * (b + 1)) / beatCount
            val sliceText = words.subList(wStart, wEnd).joinToString(" ").ifBlank { cleanText }
            val bStart = beat.startMs + b * perBeatDur
            val bEnd = if (b == beatCount - 1) beat.endMs else beat.startMs + (b + 1) * perBeatDur
            slices.add(StoryboardBeatSlice(bStart, bEnd, sliceText, cleanText))
        }
        return slices
    }

    fun generateStoryboard(
        cues: List<SubtitleCue>,
        transitionCycle: List<NewsTransition>,
        documentaryMode: Boolean = false,
        contentStyle: AutoContentStyle = AutoContentStyle.AUTO_DETECT,
        customAssets: List<CustomTaggedAsset> = emptyList(),
        visualMode: AutoVisualMode = AutoVisualMode.STICKER_TEXT,
        includeEndCard: Boolean = false,
        targetTotalDurationMs: Long = 0L
    ): GeneratedStoryboardResult {
        if (cues.isEmpty()) {
            return GeneratedStoryboardResult(emptyList(), emptyList(), emptyList())
        }

        val fullScript = cues.joinToString(" ") { it.text }
        val resolvedStyle = when {
            contentStyle != AutoContentStyle.AUTO_DETECT -> contentStyle
            documentaryMode -> AutoContentStyle.DOCUMENTARY
            else -> detectContentStyle(fullScript)
        }

        val targetBeatMs = when (resolvedStyle) {
            AutoContentStyle.ROASTING_NEWS, AutoContentStyle.FUNNY_MEME -> 1500L
            AutoContentStyle.SPORTS, AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER -> 1550L
            AutoContentStyle.CRIME_INVESTIGATION -> 1750L
            AutoContentStyle.POLITICS_DIPLOMACY -> 1850L
            AutoContentStyle.ECONOMY_TECH, AutoContentStyle.BUSINESS -> 1800L
            AutoContentStyle.INFORMATIVE, AutoContentStyle.EDUCATION -> 1750L
            AutoContentStyle.SOCIAL_LIFESTYLE -> 1850L
            AutoContentStyle.WAR_CONFLICT, AutoContentStyle.MOTIVATIONAL -> 1900L
            AutoContentStyle.STORYBOOK_2D, AutoContentStyle.ISLAMIC_MORAL_STORY -> 2150L
            AutoContentStyle.FACT_EXPLAINER_2D -> 1850L
            AutoContentStyle.POLITICAL_EXPLAINER_2D -> 1950L
            AutoContentStyle.DEFENSE_GEO_2D -> 1850L
            AutoContentStyle.ELI5_EXPLAINER_2D -> 1950L
            AutoContentStyle.DOCUMENTARY -> 2050L
            AutoContentStyle.BREAKING_NEWS, AutoContentStyle.AUTO_DETECT -> 1750L
        }

        // Merge 1-2 word / short SRT cues into 2.2s-6.5s visual beats while keeping original `cues` intact!
        val mergedVisualBeats = CueMerger.mergeCuesIntoBeats(
            cues = cues,
            minBeatMs = CueMerger.DEFAULT_MIN_BEAT_MS,
            maxBeatMs = CueMerger.DEFAULT_MAX_BEAT_MS,
            maxBridgeGapMs = CueMerger.DEFAULT_MAX_BRIDGE_GAP_MS
        )
        val beats = mergedVisualBeats.flatMap { expandVisualBeatToSlices(it, targetBeatMs) }
        val clips = mutableListOf<MediaClip>()
        val stickers = mutableListOf<AnimatedStickerItem>()
        val overlays = mutableListOf<TextOverlayItem>()

        val motionCycle = when (resolvedStyle) {
            AutoContentStyle.ROASTING_NEWS, AutoContentStyle.FUNNY_MEME, AutoContentStyle.SPORTS,
            AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER -> listOf(
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.FLASH_PULSE,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.HEARTBEAT,
                PhotoMotionPreset.TILT_DRIFT
            )
            AutoContentStyle.INFORMATIVE, AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH, AutoContentStyle.EDUCATION -> listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_LEFT
            )
            AutoContentStyle.STORYBOOK_2D,
            AutoContentStyle.ISLAMIC_MORAL_STORY,
            AutoContentStyle.MOTIVATIONAL -> listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_LEFT
            )
            AutoContentStyle.FACT_EXPLAINER_2D -> listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.TILT_DRIFT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_LEFT
            )
            AutoContentStyle.POLITICAL_EXPLAINER_2D, AutoContentStyle.ELI5_EXPLAINER_2D -> listOf(
                PhotoMotionPreset.STATIC,
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT
            )
            AutoContentStyle.DEFENSE_GEO_2D, AutoContentStyle.WAR_CONFLICT -> listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_LEFT
            )
            else -> listOf(
                PhotoMotionPreset.ZOOM_IN,
                PhotoMotionPreset.DIAG_SWEEP,
                PhotoMotionPreset.POP_PUNCH,
                PhotoMotionPreset.ZOOM_OUT,
                PhotoMotionPreset.PAN_RIGHT,
                PhotoMotionPreset.PAN_LEFT,
                PhotoMotionPreset.TILT_DRIFT
            )
        }

        val effectiveTransitions = when (resolvedStyle) {
            AutoContentStyle.ROASTING_NEWS, AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER -> listOf(
                NewsTransition.RGB_SPLIT_GLITCH,
                NewsTransition.ZOOM_CUT,
                NewsTransition.GLITCH_SCAN,
                NewsTransition.BOUNCE_ZOOM_POP
            )
            AutoContentStyle.FUNNY_MEME, AutoContentStyle.SPORTS -> listOf(
                NewsTransition.BOUNCE_ZOOM_POP,
                NewsTransition.FLASH_WHITE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.NEWS_SWEEP_WIPE
            )
            AutoContentStyle.INFORMATIVE, AutoContentStyle.EDUCATION, AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH -> listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.WIPE_BAR,
                NewsTransition.ZOOM_CUT,
                NewsTransition.CROSSFADE
            )
            AutoContentStyle.STORYBOOK_2D,
            AutoContentStyle.ISLAMIC_MORAL_STORY,
            AutoContentStyle.MOTIVATIONAL -> listOf(
                NewsTransition.FLASH_GOLD_GLOW,
                NewsTransition.CROSSFADE,
                NewsTransition.DIP_BLACK,
                NewsTransition.IRIS_CIRCLE
            )
            AutoContentStyle.FACT_EXPLAINER_2D, AutoContentStyle.ELI5_EXPLAINER_2D -> listOf(
                NewsTransition.CROSSFADE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.DIP_BLACK
            )
            AutoContentStyle.POLITICAL_EXPLAINER_2D, AutoContentStyle.POLITICS_DIPLOMACY -> listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.CROSSFADE,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.ZOOM_CUT
            )
            AutoContentStyle.DEFENSE_GEO_2D, AutoContentStyle.WAR_CONFLICT -> listOf(
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.WIPE_BAR,
                NewsTransition.ZOOM_CUT,
                NewsTransition.IRIS_CIRCLE
            )
            AutoContentStyle.DOCUMENTARY, AutoContentStyle.CRIME_INVESTIGATION -> listOf(
                NewsTransition.IRIS_CIRCLE,
                NewsTransition.NEWS_SWEEP_WIPE,
                NewsTransition.ZOOM_CUT,
                NewsTransition.SLIDE_LEFT,
                NewsTransition.CROSSFADE
            )
            else -> if (transitionCycle.isNotEmpty()) {
                transitionCycle
            } else {
                listOf(NewsTransition.NEWS_SWEEP_WIPE, NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT, NewsTransition.ZOOM_CUT)
            }
        }
        val beatFilter = when (resolvedStyle) {
            AutoContentStyle.ROASTING_NEWS, AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER -> NewsFilter.ROAST_HIGH_CONTRAST
            AutoContentStyle.FUNNY_MEME -> NewsFilter.COMEDY_POP
            AutoContentStyle.STORYBOOK_2D, AutoContentStyle.ISLAMIC_MORAL_STORY, AutoContentStyle.MOTIVATIONAL -> NewsFilter.ISLAMIC_WARM_GOLD
            AutoContentStyle.DEFENSE_GEO_2D, AutoContentStyle.WAR_CONFLICT -> NewsFilter.FIELD_REPORT_RAW
            AutoContentStyle.DOCUMENTARY, AutoContentStyle.CRIME_INVESTIGATION -> NewsFilter.CINEMA_DRAMA
            AutoContentStyle.INFORMATIVE, AutoContentStyle.FACT_EXPLAINER_2D, AutoContentStyle.SPORTS -> NewsFilter.VIRAL_PUNCH
            else -> NewsFilter.BROADCAST_CRISP
        }

        val cardStyleCycle = when (resolvedStyle) {
            AutoContentStyle.ROASTING_NEWS -> listOf(
                MotionCardStyle.ROAST_MEME_CARD,
                MotionCardStyle.COMIC_POP_CARD,
                MotionCardStyle.EDITORIAL_FRAME,
                MotionCardStyle.SPLIT_SPOTLIGHT_CARD,
                MotionCardStyle.NEON_GLASS_HOLO
            )
            AutoContentStyle.FUNNY_MEME -> listOf(
                MotionCardStyle.COMIC_POP_CARD,
                MotionCardStyle.ROAST_MEME_CARD,
                MotionCardStyle.CYBER_KINETIC_CARD,
                MotionCardStyle.NEON_GLASS_HOLO,
                MotionCardStyle.GLASS_PHOTO_CARD
            )
            AutoContentStyle.SPORTS -> listOf(
                MotionCardStyle.CYBER_KINETIC_CARD,
                MotionCardStyle.COMIC_POP_CARD,
                MotionCardStyle.SPLIT_SPOTLIGHT_CARD,
                MotionCardStyle.NEON_GLASS_HOLO
            )
            AutoContentStyle.MOTIVATIONAL -> listOf(
                MotionCardStyle.LUXURY_GOLD_CARD,
                MotionCardStyle.CREAM_STORY_CARD,
                MotionCardStyle.DOC_EDITORIAL_CLEAN,
                MotionCardStyle.GLASS_PHOTO_CARD
            )
            AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH -> listOf(
                MotionCardStyle.CYBER_KINETIC_CARD,
                MotionCardStyle.FACT_HUD_CARD,
                MotionCardStyle.LUXURY_GOLD_CARD,
                MotionCardStyle.NEON_GLASS_HOLO
            )
            AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER, AutoContentStyle.CRIME_INVESTIGATION -> listOf(
                MotionCardStyle.TACTICAL_HUD_CARD,
                MotionCardStyle.ROAST_MEME_CARD,
                MotionCardStyle.EDITORIAL_FRAME,
                MotionCardStyle.SPLIT_SPOTLIGHT_CARD
            )
            AutoContentStyle.WAR_CONFLICT -> listOf(
                MotionCardStyle.DEFENSE_RADAR_HUD,
                MotionCardStyle.TACTICAL_HUD_CARD,
                MotionCardStyle.DOC_CHRONICLE_CARD,
                MotionCardStyle.EDITORIAL_FRAME
            )
            AutoContentStyle.POLITICS_DIPLOMACY -> listOf(
                MotionCardStyle.POLITICAL_EDITORIAL_CARD,
                MotionCardStyle.EDITORIAL_FRAME,
                MotionCardStyle.DOC_CHRONICLE_CARD
            )
            AutoContentStyle.INFORMATIVE, AutoContentStyle.EDUCATION -> listOf(
                MotionCardStyle.CYBER_KINETIC_CARD,
                MotionCardStyle.NEON_GLASS_HOLO,
                MotionCardStyle.GLASS_PHOTO_CARD,
                MotionCardStyle.SPLIT_SPOTLIGHT_CARD,
                MotionCardStyle.DOC_CHRONICLE_CARD
            )
            AutoContentStyle.SOCIAL_LIFESTYLE -> listOf(
                MotionCardStyle.DOC_EDITORIAL_CLEAN,
                MotionCardStyle.EDITORIAL_FRAME,
                MotionCardStyle.GLASS_PHOTO_CARD,
                MotionCardStyle.DOC_CHRONICLE_CARD,
                MotionCardStyle.LUXURY_GOLD_CARD
            )
            AutoContentStyle.STORYBOOK_2D,
            AutoContentStyle.ISLAMIC_MORAL_STORY -> listOf(
                MotionCardStyle.CREAM_STORY_CARD,
                MotionCardStyle.DOC_EDITORIAL_CLEAN
            )
            AutoContentStyle.FACT_EXPLAINER_2D -> listOf(
                MotionCardStyle.FACT_HUD_CARD,
                MotionCardStyle.DOC_EDITORIAL_CLEAN
            )
            AutoContentStyle.POLITICAL_EXPLAINER_2D -> listOf(
                MotionCardStyle.POLITICAL_EDITORIAL_CARD,
                MotionCardStyle.POLITICAL_EDITORIAL_CARD
            )
            AutoContentStyle.DEFENSE_GEO_2D -> listOf(
                MotionCardStyle.DEFENSE_RADAR_HUD,
                MotionCardStyle.TACTICAL_HUD_CARD
            )
            AutoContentStyle.ELI5_EXPLAINER_2D -> listOf(
                MotionCardStyle.ELI5_CLEAN_VECTOR,
                MotionCardStyle.ELI5_CLEAN_VECTOR
            )
            AutoContentStyle.DOCUMENTARY -> listOf(
                MotionCardStyle.DOC_EDITORIAL_CLEAN,
                MotionCardStyle.DOC_CHRONICLE_CARD,
                MotionCardStyle.EDITORIAL_FRAME,
                MotionCardStyle.LUXURY_GOLD_CARD,
                MotionCardStyle.TACTICAL_HUD_CARD
            )
            else -> listOf(
                MotionCardStyle.GLASS_PHOTO_CARD,
                MotionCardStyle.LUXURY_GOLD_CARD,
                MotionCardStyle.NEON_GLASS_HOLO,
                MotionCardStyle.EDITORIAL_FRAME,
                MotionCardStyle.SPLIT_SPOTLIGHT_CARD,
                MotionCardStyle.TACTICAL_HUD_CARD
            )
        }

        val roastBgPool = listOf(
            "BG_STORY_ROAST_STAGE", "BG_ROAST_FIRE_DARK", "BG_PODCAST_STUDIO_NEON", "BG_CINEMA_NOIR_SPOTLIGHT",
            "BG_NEWS_CLIPPING_DARK", "BG_GLITCH_VHS", "BG_MEME_NEON_GRID", "BG_COMIC_BURST",
            "BG_BREAKING_RED", "BG_FUNNY_COMIC_POP", "BG_KINETIC_STRIPES_2D", "BG_DUOTONE_STUDIO_2D"
        )
        val funnyBgPool = listOf(
            "BG_FUNNY_COMIC_POP", "BG_PODCAST_STUDIO_NEON", "BG_MEME_NEON_GRID", "BG_CELEBRATION_PARTY",
            "BG_SOCIAL_NEON", "BG_COMIC_BURST", "BG_COSMOS_NEBULA", "BG_ROAST_FIRE_DARK",
            "BG_WAVE_GRADIENT_2D", "BG_KINETIC_STRIPES_2D"
        )
        val infoBgPool = listOf(
            "BG_STORY_EDU_MOTIVATION", "BG_INFO_CLEAN_SLATE", "BG_HOLO_CYBER_AURORA", "BG_LUXURY_GOLD_OBSIDIAN",
            "BG_COSMOS_NEBULA", "BG_DATA_MATRIX_DARK", "BG_SPACE_ORBIT", "BG_TECH_CIRCUIT",
            "BG_GLASS_NAVY_RAYS", "BG_ML_NEURAL", "BG_MOTION_PRISM_2D", "BG_PARTICLE_STARFIELD_2D"
        )
        val lifestyleBgPool = listOf(
            "BG_STORY_PROFESSION_WORK",
            "BG_STORY_FOOD_MARKET",
            "BG_STORY_MARKET_LOCKDOWN",
            "BG_STORY_TRANSIT_BLOCKADE",
            "BG_STORY_DOCUMENT_LETTER",
            "BG_STORY_CLOTHING_TEXTILE",
            "BG_STORY_HOUSING_SHELTER",
            "BG_STORY_TRAFFIC_METRO",
            "BG_STORY_CLIMATE_EARTH",
            "BG_STORY_AIRPORT_TRANSIT",
            "BG_STORY_VILLAGE_MORNING",
            "BG_STORY_CROWD_INQUIRY",
            "BG_DOC_ARCHIVE_SEPIA",
            "BG_LUXURY_GOLD_OBSIDIAN"
        )
        val storybookBgPool = listOf(
            "BG_STORYBOOK_FOREST_DAWN",
            "BG_STORYBOOK_TWILIGHT_MYSTERY",
            "BG_STORYBOOK_VILLAGE_WARM",
            "BG_STORYBOOK_SKY_MEADOW",
            "BG_STORYBOOK_MAGIC_AURORA",
            "BG_STORYBOOK_RIVER_SUNSET"
        )
        val islamicMoralBgPool = listOf(
            "BG_STORY_MOSQUE_LANTERNS_DUSK",
            "BG_STORY_FIVE_WAQT_NIGHT",
            "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
            "BG_STORY_SUNRISE_GRATITUDE_VILLAGE",
            "BG_STORY_MORAL_BAZAAR",
            "BG_STORY_SPOTLIGHT_REPENTANCE"
        )
        val factExplainerBgPool = listOf(
            "BG_FACT_TACTICAL_GRID_MINT",
            "BG_FACT_SATELLITE_RADAR_MAP",
            "BG_FACT_BLUEPRINT_SCHEMATIC",
            "BG_FACT_ARCHIVE_OLIVE_GOLD",
            "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            "BG_FACT_MIDNIGHT_WINDOW_MOON"
        )
        val politicalExplainerBgPool = listOf(
            "BG_POL_PASTEL_SKY_STAGE",
            "BG_POL_MINT_UNITY_STAGE",
            "BG_POL_CREAM_EDITORIAL_STAGE",
            "BG_POL_AMBER_SUMMIT_STAGE",
            "BG_POL_LAVENDER_HISTORY_STAGE",
            "BG_POL_ROSE_ALERT_STAGE"
        )
        val defenseGeoBgPool = listOf(
            "BG_DEF_AIRSPACE_RADAR",
            "BG_DEF_NIGHT_INTERCEPT",
            "BG_DEF_MARITIME_FLEET",
            "BG_DEF_COMMAND_BUNKER",
            "BG_FACT_SATELLITE_RADAR_MAP",
            "BG_RADAR_OPS_DARK"
        )
        val eli5BgPool = listOf(
            "BG_ELI5_EMERALD_STAGE",
            "BG_ELI5_TIMELINE_DARK",
            "BG_ELI5_BORDER_HORIZON",
            "BG_ELI5_THEATER_DARK"
        )
        val storyDioramaPool = listOf(
            "BG_STORY_SCHEMATIC_MAP",
            "BG_STORY_TRANSIT_BLOCKADE",
            "BG_STORY_MARKET_LOCKDOWN",
            "BG_STORY_EDU_MOTIVATION",
            "BG_STORY_WAR_HISTORY",
            "BG_STORY_VILLAGE_DUSK",
            "BG_STORY_VILLAGE_MORNING",
            "BG_STORY_EVIDENCE_MACRO",
            "BG_STORY_TRAVEL_ARC",
            "BG_STORY_CROWD_INQUIRY",
            "BG_STORY_POLICE_PATROL",
            "BG_STORY_NIGHT_SEARCHLIGHT",
            "BG_STORY_PROFESSION_WORK",
            "BG_STORY_FOOD_MARKET",
            "BG_STORY_DOCUMENT_LETTER",
            "BG_STORY_CLOTHING_TEXTILE",
            "BG_STORY_HOUSING_SHELTER",
            "BG_STORY_ROAST_STAGE",
            "BG_STORY_TRAFFIC_METRO",
            "BG_STORY_CLIMATE_EARTH",
            "BG_STORY_AIRPORT_TRANSIT",
            "BG_STORY_DIGITAL_FRAUD_LAB"
        )
        val documentaryBgPool = storyDioramaPool + listOf(
            "BG_NEWS_TAC_NIGHT_WATCH",
            "BG_NEWS_TAC_CRIMSON_SPOTLIGHT",
            "BG_NEWS_TAC_BD_MAP_DARK",
            "BG_NEWS_TAC_HOSPITAL_PULSE",
            "BG_DOC_ARCHIVE_SEPIA",
            "BG_DOC_ARCHIVE_ROYAL",
            "BG_CINEMA_NOIR_SPOTLIGHT",
            "BG_NIGHT_BORDER_PATROL",
            "BG_RADAR_OPS_DARK",
            "BG_NEWS_CLIPPING_DARK",
            "BG_SUNRISE_HORIZON_VILLAGE",
            "BG_COSMOS_NEBULA",
            "BG_SPACE_ORBIT",
            "BG_GLASS_NAVY_RAYS",
            "BG_DATA_MATRIX_DARK",
            "BG_MAP_TACTICAL",
            "BG_MOUNTAIN_NIGHT",
            "BG_HIGHWAY_CONVOY",
            "BG_JUSTICE_SCALE",
            "BG_PATRIOT_SUMMIT",
            "BG_AMBUSH_FOREST",
            "BG_MILITARY_GRID",
            "BG_HILLS_MIST",
            "BG_BORDER_RADAR",
            "BG_MEMORIAL_GOLD",
            "BG_LUXURY_GOLD_OBSIDIAN",
            "BG_STUDIO_DESK",
            "BG_TIME_VORTEX",
            "BG_CRIME_SIREN",
            "BG_BUSINESS_TOWER",
            "BG_TECH_CIRCUIT"
        )
        val standardBgPool = listOf(
            "BG_INFO_CLEAN_SLATE",
            "BG_LUXURY_GOLD_OBSIDIAN",
            "BG_HOLO_CYBER_AURORA",
            "BG_CINEMA_NOIR_SPOTLIGHT",
            "BG_PODCAST_STUDIO_NEON",
            "BG_DOC_ARCHIVE_ROYAL",
            "BG_ROAST_FIRE_DARK",
            "BG_FUNNY_COMIC_POP",
            "BG_MEME_NEON_GRID",
            "BG_DOC_ARCHIVE_SEPIA",
            "BG_NIGHT_BORDER_PATROL",
            "BG_RADAR_OPS_DARK",
            "BG_NEWS_CLIPPING_DARK",
            "BG_SUNRISE_HORIZON_VILLAGE",
            "BG_COSMOS_NEBULA",
            "BG_GLASS_NAVY_RAYS",
            "BG_SPACE_ORBIT",
            "BG_DATA_MATRIX_DARK",
            "BG_BREAKING_RED",
            "BG_BUSINESS_TOWER",
            "BG_TECH_CIRCUIT",
            "BG_WATER_OCEAN",
            "BG_SKY_DAYLIGHT",
            "BG_CRIME_SIREN",
            "BG_PEOPLE_COMMUNITY",
            "BG_BORDER_RADAR",
            "BG_HILLS_MIST",
            "BG_AI_MATRIX",
            "BG_SEARCHLIGHT",
            "BG_MEMORIAL_GOLD",
            "BG_MILITARY_GRID",
            "BG_PRESS_DESK",
            "BG_FLOOD_STORM",
            "BG_SKY_AURORA",
            "BG_BRAWL_IMPACT",
            "BG_MEDICAL_CLEAN",
            "BG_STOCK_MATRIX",
            "BG_HIGHWAY_NIGHT",
            "BG_VILLAGE_DAWN",
            "BG_SPORTS_ARENA",
            "BG_GLITCH_VHS",
            "BG_TIME_VORTEX",
            "BG_SPOOKY_HAUNTED",
            "BG_CELEBRATION_PARTY",
            "BG_ARMY_NAVY",
            "BG_COMIC_BURST",
            "BG_STUDIO_DESK",
            "BG_ML_NEURAL",
            "BG_MAP_TACTICAL",
            "BG_MOUNTAIN_NIGHT",
            "BG_HIGHWAY_CONVOY",
            "BG_JUSTICE_SCALE",
            "BG_PATRIOT_SUMMIT",
            "BG_AMBUSH_FOREST",
            "BG_MOTION_PRISM_2D",
            "BG_WAVE_GRADIENT_2D",
            "BG_KINETIC_STRIPES_2D",
            "BG_PARTICLE_STARFIELD_2D",
            "BG_DUOTONE_STUDIO_2D"
        )
        val softRefBgPool = listOf(
            "BG_SOFT_REF_TEAL_MIST",
            "BG_SOFT_REF_CREAM_PAPER",
            "BG_SOFT_REF_SLATE_CORAL",
            "BG_SOFT_REF_OLIVE_SAGE",
            "BG_SOFT_REF_SAND_AMBER",
            "BG_SOFT_REF_NAVY_PASTEL"
        )
        val svgBgPool = listOf(
            "BG_FACT_BLUEPRINT_SCHEMATIC",
            "BG_FACT_TACTICAL_GRID_MINT",
            "BG_HOLO_CYBER_AURORA",
            "BG_DATA_MATRIX_DARK",
            "BG_ELI5_EMERALD_STAGE",
            "BG_DEF_AIRSPACE_RADAR",
            "BG_MOTION_PRISM_2D"
        )
        val vectorBgPool = listOf(
            "BG_SOFT_REF_TEAL_MIST",
            "BG_SOFT_REF_SLATE_CORAL",
            "BG_SOFT_REF_NAVY_PASTEL",
            "BG_ELI5_EMERALD_STAGE",
            "BG_FACT_TACTICAL_GRID_MINT",
            "BG_SOFT_REF_OLIVE_SAGE",
            "BG_FACT_BLUEPRINT_SCHEMATIC",
            "BG_DUOTONE_STUDIO_2D",
            "BG_MOTION_PRISM_2D",
            "BG_WAVE_GRADIENT_2D",
            "BG_ELI5_BORDER_HORIZON"
        )
        val sportsBgPool = listOf(
            "BG_SPORTS_ARENA", "BG_CELEBRATION_PARTY", "BG_KINETIC_STRIPES_2D", "BG_COSMOS_NEBULA", "BG_LUXURY_GOLD_OBSIDIAN"
        )
        val motivationBgPool = listOf(
            "BG_STORY_EDU_MOTIVATION", "BG_STORY_SUNRISE_GRATITUDE_VILLAGE", "BG_LUXURY_GOLD_OBSIDIAN", "BG_SKY_AURORA", "BG_PARTICLE_STARFIELD_2D"
        )
        val businessBgPool = listOf(
            "BG_BUSINESS_TOWER", "BG_STOCK_MATRIX", "BG_DATA_MATRIX_DARK", "BG_GLASS_NAVY_RAYS", "BG_LUXURY_GOLD_OBSIDIAN"
        )
        val accidentCrimeBgPool = listOf(
            "BG_STORY_TRANSIT_BLOCKADE", "BG_CRIME_SIREN", "BG_STORY_POLICE_PATROL", "BG_BREAKING_RED", "BG_STORY_NIGHT_SEARCHLIGHT"
        )
        val warConflictBgPool = listOf(
            "BG_STORY_WAR_HISTORY", "BG_DEF_NIGHT_INTERCEPT", "BG_MAP_TACTICAL", "BG_RADAR_OPS_DARK", "BG_BORDER_RADAR"
        )
        val educationBgPool = listOf(
            "BG_STORY_EDU_MOTIVATION", "BG_INFO_CLEAN_SLATE", "BG_FACT_TACTICAL_GRID_MINT", "BG_ELI5_EMERALD_STAGE", "BG_TECH_CIRCUIT"
        )
        val isStoryStyle = resolvedStyle == AutoContentStyle.STORYBOOK_2D ||
            resolvedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY
        val isFactDocMode = visualMode == AutoVisualMode.FACT_DOC_CINEMA
        val isCustomOnlyMode = visualMode == AutoVisualMode.CUSTOM_ELEMENTS_ONLY
        val bgRotationPool = when (visualMode) {
            AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> listOf("BG_CUSTOM_CLEAN_STAGE")
            AutoVisualMode.FACT_DOC_CINEMA -> listOf(
                "BG_FACT_OBSIDIAN_RADAR",
                "BG_DEF_NIGHT_INTERCEPT",
                "BG_FACT_TACTICAL_GRID_MINT",
                "BG_RADAR_OPS_DARK"
            )
            AutoVisualMode.SVG_SCENE -> svgBgPool
            AutoVisualMode.PURE_VECTOR -> if (isStoryStyle) (softRefBgPool + storybookBgPool).distinct() else vectorBgPool
            AutoVisualMode.ANIMATION_2D -> (softRefBgPool + vectorBgPool + infoBgPool + eli5BgPool).distinct()
            AutoVisualMode.VECTOR_STICKER_TEXT -> if (isStoryStyle) {
                (storybookBgPool + softRefBgPool).distinct()
            } else {
                (softRefBgPool + vectorBgPool + factExplainerBgPool).distinct()
            }
            AutoVisualMode.SMART_ALL_MIX -> if (isStoryStyle) {
                (storybookBgPool + softRefBgPool).distinct()
            } else {
                (softRefBgPool + vectorBgPool + factExplainerBgPool + eli5BgPool + listOf(
                    "BG_NEWS_TAC_BD_MAP_DARK",
                    "BG_NEWS_TAC_NIGHT_WATCH",
                    "BG_NEWS_TAC_HOSPITAL_PULSE"
                )).distinct()
            }
            AutoVisualMode.STICKER_TEXT -> when (resolvedStyle) {
                AutoContentStyle.STORYBOOK_2D -> storybookBgPool
                AutoContentStyle.ISLAMIC_MORAL_STORY -> islamicMoralBgPool
                AutoContentStyle.FACT_EXPLAINER_2D -> factExplainerBgPool
                AutoContentStyle.POLITICAL_EXPLAINER_2D -> politicalExplainerBgPool
                AutoContentStyle.POLITICS_DIPLOMACY -> documentaryBgPool + politicalExplainerBgPool
                AutoContentStyle.DEFENSE_GEO_2D -> defenseGeoBgPool
                AutoContentStyle.ELI5_EXPLAINER_2D -> eli5BgPool
                AutoContentStyle.ROASTING_NEWS -> roastBgPool + documentaryBgPool
                AutoContentStyle.FUNNY_MEME -> funnyBgPool + infoBgPool
                AutoContentStyle.SPORTS -> sportsBgPool + infoBgPool
                AutoContentStyle.MOTIVATIONAL -> motivationBgPool + infoBgPool
                AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH -> businessBgPool + infoBgPool
                AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER, AutoContentStyle.CRIME_INVESTIGATION -> accidentCrimeBgPool + documentaryBgPool
                AutoContentStyle.WAR_CONFLICT -> warConflictBgPool + defenseGeoBgPool
                AutoContentStyle.EDUCATION -> educationBgPool + infoBgPool
                AutoContentStyle.INFORMATIVE -> infoBgPool + documentaryBgPool
                AutoContentStyle.SOCIAL_LIFESTYLE -> lifestyleBgPool + documentaryBgPool
                AutoContentStyle.DOCUMENTARY -> documentaryBgPool
                else -> if (documentaryMode) documentaryBgPool else standardBgPool
            }
        }

        val recentCatalogIds = ArrayDeque<String>()
        val recentKinds = ArrayDeque<AnimatedStickerKind>()
        val recentBgs = ArrayDeque<String>()
        val kindUsageCounts = HashMap<AnimatedStickerKind, Int>()
        val bgUsageCounts = HashMap<String, Int>()
        var lastPrimaryKind: AnimatedStickerKind? = null
        var lastCategory: StickerCategory? = null
        var lastTransition: NewsTransition? = null
        var lastCardStyle: MotionCardStyle? = null
        var timelineCursorMs = 0L

        val overlayStyle = when (resolvedStyle) {
            AutoContentStyle.STORYBOOK_2D,
            AutoContentStyle.ISLAMIC_MORAL_STORY,
            AutoContentStyle.FACT_EXPLAINER_2D,
            AutoContentStyle.POLITICAL_EXPLAINER_2D,
            AutoContentStyle.ELI5_EXPLAINER_2D -> OverlayStyle.DOC_FACT_CHIP
            AutoContentStyle.DEFENSE_GEO_2D, AutoContentStyle.WAR_CONFLICT, AutoContentStyle.POLITICS_DIPLOMACY -> OverlayStyle.DOC_HEADLINE_OCHRE
            AutoContentStyle.ROASTING_NEWS -> OverlayStyle.ROAST_STAMP
            AutoContentStyle.FUNNY_MEME, AutoContentStyle.MOTIVATIONAL -> OverlayStyle.AMBER_TAG
            AutoContentStyle.SPORTS, AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH,
            AutoContentStyle.INFORMATIVE, AutoContentStyle.EDUCATION -> OverlayStyle.NEON_SLAM
            AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER, AutoContentStyle.CRIME_INVESTIGATION -> OverlayStyle.RED_PILL
            AutoContentStyle.SOCIAL_LIFESTYLE -> OverlayStyle.DOC_HEADLINE_OCHRE
            AutoContentStyle.DOCUMENTARY -> OverlayStyle.DARK_BOX
            else -> OverlayStyle.RED_PILL
        }

        var lastParentCueText = ""
        var activeCueStartMs = 0L
        var activeCueEndMs = 0L

        val enabledCustomAssets = customAssets.filter { it.enabled && it.imageUri.isNotBlank() }
        var lastCustomParentCue = ""
        val factDocSpecs = if (isFactDocMode) {
            FactDocCinemaPlanner.planScenesForBeats(
                beats = beats.map { it.text to it.parentCueText },
                style = resolvedStyle
            )
        } else {
            emptyList()
        }

        beats.forEachIndexed { idx, beat ->
            val minBeatFloor = if (targetTotalDurationMs > 0L) 250L else 1000L
            val rawDur = if (targetTotalDurationMs > 0L) {
                (beat.endMs - maxOf(beat.startMs, timelineCursorMs)).coerceAtLeast(minBeatFloor)
            } else {
                (beat.endMs - beat.startMs).coerceAtLeast(minBeatFloor)
            }
            val gapBefore = (beat.startMs - timelineCursorMs).coerceAtLeast(0L)
            val isFirstBeatOfCue = beat.parentCueText != lastCustomParentCue
            if (isFirstBeatOfCue) {
                lastCustomParentCue = beat.parentCueText
            }

            val beatCustomHits = if (enabledCustomAssets.isNotEmpty()) {
                val direct = matchCustomAssetsForText(beat.text, enabledCustomAssets, maxResults = 3)
                if (direct.isNotEmpty()) {
                    direct
                } else if (isFirstBeatOfCue && beat.parentCueText != beat.text) {
                    matchCustomAssetsForText(beat.parentCueText, enabledCustomAssets, maxResults = 3)
                } else {
                    emptyList()
                }
            } else {
                emptyList()
            }
            val customBgAsset = beatCustomHits.firstOrNull { it.role == CustomAssetRole.BACKGROUND_SCENE }
            val customFgAssets = beatCustomHits
                .filter { it.role != CustomAssetRole.BACKGROUND_SCENE }
                .sortedBy { if (it.role == CustomAssetRole.PERSON_PORTRAIT) 0 else 1 }
                .take(2)

            val storyContextActive = resolvedStyle == AutoContentStyle.STORYBOOK_2D ||
                resolvedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY
            val preferredCategory = when (visualMode) {
                AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> StickerCategory.BD_MAP_ADMIN_NEWS
                AutoVisualMode.FACT_DOC_CINEMA -> StickerCategory.FACT_EXPLAINER_2D
                AutoVisualMode.SVG_SCENE -> StickerCategory.SVG_VECTOR
                AutoVisualMode.PURE_VECTOR -> if (storyContextActive) StickerCategory.STORYBOOK_2D else StickerCategory.FLAT_VECTOR_2D
                AutoVisualMode.ANIMATION_2D -> StickerCategory.ADVANCED_2D
                AutoVisualMode.VECTOR_STICKER_TEXT -> if (storyContextActive) StickerCategory.STORYBOOK_2D else StickerCategory.SOFT_EXPLAINER_2D
                AutoVisualMode.SMART_ALL_MIX -> if (storyContextActive) StickerCategory.STORYBOOK_2D else null
                AutoVisualMode.STICKER_TEXT -> when (resolvedStyle) {
                    AutoContentStyle.STORYBOOK_2D -> StickerCategory.STORYBOOK_2D
                    AutoContentStyle.DEFENSE_GEO_2D -> StickerCategory.DEFENSE_AVIATION_2D
                    AutoContentStyle.POLITICAL_EXPLAINER_2D -> StickerCategory.POLITICAL_EXPLAINER_2D
                    AutoContentStyle.FACT_EXPLAINER_2D -> StickerCategory.FACT_EXPLAINER_2D
                    AutoContentStyle.ISLAMIC_MORAL_STORY -> StickerCategory.MORAL_STORY_2D
                    AutoContentStyle.ELI5_EXPLAINER_2D -> StickerCategory.ELI5_EXPLAINER_2D
                    else -> null
                }
            }
            val modePreferredCategories = when (visualMode) {
                AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
                AutoVisualMode.FACT_DOC_CINEMA -> emptySet()
                AutoVisualMode.PURE_VECTOR -> setOf(
                    StickerCategory.FLAT_VECTOR_2D,
                    StickerCategory.SOFT_EXPLAINER_2D,
                    StickerCategory.CIVIC_LAW_SECURITY,
                    StickerCategory.WORLD_GEO_DIPLOMACY,
                    StickerCategory.ECON_SOCIETY_FOOD,
                    StickerCategory.ADVANCED_2D,
                    StickerCategory.FACT_EXPLAINER_2D,
                    StickerCategory.POLITICAL_EXPLAINER_2D,
                    StickerCategory.ELI5_EXPLAINER_2D,
                    StickerCategory.DEFENSE_AVIATION_2D,
                    StickerCategory.MORAL_STORY_2D,
                    StickerCategory.STORYBOOK_2D
                )
                AutoVisualMode.ANIMATION_2D -> setOf(
                    StickerCategory.ADVANCED_2D,
                    StickerCategory.FLAT_VECTOR_2D,
                    StickerCategory.SOFT_EXPLAINER_2D,
                    StickerCategory.ELI5_EXPLAINER_2D,
                    StickerCategory.DEFENSE_AVIATION_2D,
                    StickerCategory.MORAL_STORY_2D,
                    StickerCategory.STORYBOOK_2D,
                    StickerCategory.FACT_EXPLAINER_2D,
                    StickerCategory.POLITICAL_EXPLAINER_2D
                )
                AutoVisualMode.VECTOR_STICKER_TEXT -> setOf(
                    StickerCategory.SOFT_EXPLAINER_2D,
                    StickerCategory.CIVIC_LAW_SECURITY,
                    StickerCategory.WORLD_GEO_DIPLOMACY,
                    StickerCategory.ECON_SOCIETY_FOOD,
                    StickerCategory.FLAT_VECTOR_2D,
                    StickerCategory.FACT_EXPLAINER_2D,
                    StickerCategory.ELI5_EXPLAINER_2D,
                    StickerCategory.POLITICAL_EXPLAINER_2D,
                    StickerCategory.DEFENSE_AVIATION_2D,
                    StickerCategory.STORYBOOK_2D,
                    StickerCategory.MORAL_STORY_2D,
                    StickerCategory.MILITARY_BORDER,
                    StickerCategory.CRIME_CONFLICT,
                    StickerCategory.HEALTH_RESCUE,
                    StickerCategory.GOV_CARD,
                    StickerCategory.BUSINESS_CORP
                )
                AutoVisualMode.SMART_ALL_MIX -> emptySet()
                AutoVisualMode.SVG_SCENE -> setOf(StickerCategory.SVG_VECTOR)
                AutoVisualMode.STICKER_TEXT -> emptySet()
            }
            val modeRequiredCategories = if (visualMode == AutoVisualMode.SVG_SCENE) {
                setOf(StickerCategory.SVG_VECTOR)
            } else {
                null
            }
            val beatProfile = analyzeBeatSemantics(beat.text)
            val parentProfile = if (beatProfile.intent == BeatSemanticIntent.NONE && beat.parentCueText != beat.text) {
                analyzeBeatSemantics(beat.parentCueText)
            } else {
                beatProfile
            }
            val resolvedSemanticIntent = if (beatProfile.intent != BeatSemanticIntent.NONE) {
                beatProfile.intent
            } else {
                parentProfile.intent
            }
            val isNonStickerTextModeForMatch = visualMode == AutoVisualMode.PURE_VECTOR ||
                visualMode == AutoVisualMode.ANIMATION_2D ||
                visualMode == AutoVisualMode.SVG_SCENE ||
                isFactDocMode ||
                isCustomOnlyMode
            val eventReenactmentSpec = if (
                customBgAsset == null &&
                customFgAssets.isEmpty() &&
                !storyContextActive &&
                !isNonStickerTextModeForMatch
            ) {
                EventReenactmentMatcher.matchEventForBeat(beat.text, beat.parentCueText, resolvedStyle)
            } else {
                null
            }
            var (matchedEntries, matchConfidence) = if (isFactDocMode || isCustomOnlyMode) {
                emptyList<StickerCatalogEntry>() to 0
            } else {
                matchCatalogWithConfidence(
                    text = beat.text,
                    recentIds = recentCatalogIds,
                    recentKinds = recentKinds,
                    lastPrimaryKind = lastPrimaryKind,
                    kindUsageCounts = kindUsageCounts,
                    lastCategory = lastCategory,
                    preferredCategory = preferredCategory,
                    enableSemanticFallback = true,
                    semanticIntent = beatProfile.intent,
                    parentContextText = beat.parentCueText,
                    preferredCategories = modePreferredCategories,
                    requiredCategories = modeRequiredCategories,
                    isStoryFableContext = storyContextActive,
                    allowOptionalSvg = (visualMode == AutoVisualMode.SMART_ALL_MIX),
                    contentStyle = resolvedStyle
                )
            }
            // If sliced sub-beat had weak/no direct keywords (e.g., verb tail), inspect parent cue with strict anti-repeat
            if (!isFactDocMode && !isCustomOnlyMode && (matchedEntries.isEmpty() || matchConfidence < 6) && beat.parentCueText != beat.text) {
                val parentMatch = matchCatalogWithConfidence(
                    text = beat.parentCueText,
                    recentIds = recentCatalogIds,
                    recentKinds = recentKinds,
                    lastPrimaryKind = lastPrimaryKind,
                    kindUsageCounts = kindUsageCounts,
                    lastCategory = lastCategory,
                    preferredCategory = preferredCategory,
                    enableSemanticFallback = true,
                    semanticIntent = parentProfile.intent,
                    parentContextText = beat.parentCueText,
                    preferredCategories = modePreferredCategories,
                    requiredCategories = modeRequiredCategories,
                    isStoryFableContext = storyContextActive,
                    allowOptionalSvg = (visualMode == AutoVisualMode.SMART_ALL_MIX),
                    contentStyle = resolvedStyle
                )
                if (matchedEntries.isEmpty()) {
                    matchedEntries = parentMatch.first
                }
                if (parentMatch.second > matchConfidence) {
                    matchConfidence = parentMatch.second
                }
            }

            val hasConcreteSemanticIntent = resolvedSemanticIntent != BeatSemanticIntent.NONE &&
                resolvedSemanticIntent != BeatSemanticIntent.SPEAKER_QUOTE
            val isConfidentCatalogMatch = matchedEntries.isNotEmpty() &&
                (matchConfidence >= 6 || hasConcreteSemanticIntent)
            val isNewsKineticEligible = customBgAsset == null &&
                customFgAssets.isEmpty() &&
                !storyContextActive &&
                !isNonStickerTextModeForMatch &&
                (visualMode == AutoVisualMode.STICKER_TEXT ||
                    visualMode == AutoVisualMode.VECTOR_STICKER_TEXT ||
                    visualMode == AutoVisualMode.SMART_ALL_MIX)
            val clipReenactmentSpec = when {
                isCustomOnlyMode -> ""
                isFactDocMode && customBgAsset == null -> factDocSpecs.getOrElse(idx) { "" }
                eventReenactmentSpec != null -> eventReenactmentSpec
                isNewsKineticEligible && !isConfidentCatalogMatch -> {
                    val cutMetric = beatProfile.metric ?: parentProfile.metric
                    EventReenactmentMatcher.buildTextMotionCutSpec(beat.text, beat.parentCueText, cutMetric)
                }
                else -> ""
            }

            val primaryEntry: StickerCatalogEntry? = matchedEntries.firstOrNull()
            val primaryCat = primaryEntry?.category ?: when (visualMode) {
                AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> StickerCategory.BD_MAP_ADMIN_NEWS
                AutoVisualMode.FACT_DOC_CINEMA -> StickerCategory.FACT_EXPLAINER_2D
                AutoVisualMode.SVG_SCENE -> StickerCategory.SVG_VECTOR
                AutoVisualMode.PURE_VECTOR -> StickerCategory.FLAT_VECTOR_2D
                AutoVisualMode.ANIMATION_2D -> StickerCategory.ADVANCED_2D
                AutoVisualMode.VECTOR_STICKER_TEXT,
                AutoVisualMode.SMART_ALL_MIX -> StickerCategory.SOFT_EXPLAINER_2D
                AutoVisualMode.STICKER_TEXT -> StickerCategory.ALERT_SOCIAL
            }
            val candidateBgs = contextualBgsForCategory(primaryCat, primaryEntry?.sceneBgTheme)
            val lastBg = recentBgs.lastOrNull()
            val storyPreferredBg = if (visualMode == AutoVisualMode.STICKER_TEXT || storyContextActive) {
                val inferred = inferDocumentaryDioramaBg(beat.text, beat.parentCueText, resolvedStyle)
                val isDocumentaryFamily = resolvedStyle == AutoContentStyle.STORYBOOK_2D ||
                    resolvedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY ||
                    resolvedStyle == AutoContentStyle.FACT_EXPLAINER_2D ||
                    resolvedStyle == AutoContentStyle.POLITICAL_EXPLAINER_2D ||
                    resolvedStyle == AutoContentStyle.DEFENSE_GEO_2D ||
                    resolvedStyle == AutoContentStyle.ELI5_EXPLAINER_2D ||
                    resolvedStyle == AutoContentStyle.DOCUMENTARY ||
                    resolvedStyle == AutoContentStyle.SOCIAL_LIFESTYLE ||
                    resolvedStyle == AutoContentStyle.ROASTING_NEWS ||
                    resolvedStyle == AutoContentStyle.INFORMATIVE ||
                    documentaryMode
                if (isDocumentaryFamily) {
                    inferred
                } else if (inferred != "BG_STORY_VILLAGE_DUSK") {
                    inferred
                } else {
                    null
                }
            } else {
                null
            }
            val chosenBg = when {
                isCustomOnlyMode -> "BG_CUSTOM_CLEAN_STAGE"
                isFactDocMode -> "BG_FACT_OBSIDIAN_RADAR"
                visualMode == AutoVisualMode.SVG_SCENE || visualMode == AutoVisualMode.PURE_VECTOR || visualMode == AutoVisualMode.ANIMATION_2D ->
                    (if (storyContextActive && storyPreferredBg != null && storyPreferredBg != lastBg) storyPreferredBg else null)
                        ?: bgRotationPool.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: candidateBgs.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: bgRotationPool.filter { it != lastBg }.minByOrNull { bgUsageCounts[it] ?: 0 }
                        ?: bgRotationPool.first { it != lastBg }
                visualMode == AutoVisualMode.VECTOR_STICKER_TEXT || visualMode == AutoVisualMode.SMART_ALL_MIX ->
                    (if (storyContextActive && storyPreferredBg != null && storyPreferredBg != lastBg) storyPreferredBg else null)
                        ?: primaryEntry?.sceneBgTheme?.takeIf { it.startsWith("BG_SOFT_REF_") && it != lastBg && it !in recentBgs }
                        ?: bgRotationPool.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: candidateBgs.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: bgRotationPool.filter { it != lastBg }.minByOrNull { bgUsageCounts[it] ?: 0 }
                        ?: bgRotationPool.first { it != lastBg }
                storyPreferredBg != null && storyPreferredBg != lastBg && storyPreferredBg !in recentBgs ->
                    storyPreferredBg
                resolvedStyle == AutoContentStyle.STORYBOOK_2D ||
                    resolvedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY ||
                    resolvedStyle == AutoContentStyle.FACT_EXPLAINER_2D ||
                    resolvedStyle == AutoContentStyle.POLITICAL_EXPLAINER_2D ||
                    resolvedStyle == AutoContentStyle.DEFENSE_GEO_2D ||
                    resolvedStyle == AutoContentStyle.ELI5_EXPLAINER_2D ->
                    storyPreferredBg?.takeIf { it != lastBg }
                        ?: bgRotationPool.filter { it != lastBg }.minByOrNull { bgUsageCounts[it] ?: 0 }
                        ?: bgRotationPool.first { it != lastBg }
                resolvedStyle == AutoContentStyle.ROASTING_NEWS || resolvedStyle == AutoContentStyle.FUNNY_MEME || resolvedStyle == AutoContentStyle.INFORMATIVE ->
                    bgRotationPool.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: candidateBgs.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: bgRotationPool.filter { it != lastBg }.minByOrNull { bgUsageCounts[it] ?: 0 }
                        ?: bgRotationPool.first { it != lastBg }
                else ->
                    candidateBgs.firstOrNull { it != lastBg && it !in recentBgs }
                        ?: bgRotationPool.filter { it != lastBg && it !in recentBgs }.minByOrNull { bgUsageCounts[it] ?: 0 }
                        ?: candidateBgs.firstOrNull { it != lastBg }
                        ?: bgRotationPool.filter { it != lastBg }.minByOrNull { bgUsageCounts[it] ?: 0 }
                        ?: bgRotationPool.first { it != lastBg }
            }

            // Preserve exact SRT/JSON timestamps by inserting an atmospheric pause clip whenever silence >= 800ms precedes a cue
            val visualStartMs = if (gapBefore in 1L until 800L) (beat.startMs - gapBefore).coerceAtLeast(0L) else beat.startMs
            val clipDur = if (gapBefore >= 800L) {
                val gapBg = bgRotationPool.firstOrNull { it != lastBg && it != chosenBg && it !in recentBgs }
                    ?: bgRotationPool.firstOrNull { it != lastBg && it != chosenBg }
                    ?: "BG_CINEMA_NOIR_SPOTLIGHT"
                val gapTransition = effectiveTransitions.firstOrNull { it != lastTransition } ?: NewsTransition.CROSSFADE
                lastTransition = gapTransition
                recentBgs.addLast(gapBg)
                while (recentBgs.size > 10) recentBgs.removeFirst()
                bgUsageCounts[gapBg] = (bgUsageCounts[gapBg] ?: 0) + 1
                clips.add(
                    MediaClip(
                        id = UUID.randomUUID().toString(),
                        uri = "scene://$gapBg",
                        type = ClipType.ANIMATED_SCENE,
                        title = "Establishing Beat",
                        durationMs = gapBefore,
                        sourceDurationMs = gapBefore,
                        trimStartMs = 0L,
                        trimEndMs = gapBefore,
                        motionPreset = PhotoMotionPreset.ZOOM_OUT,
                        transitionOut = gapTransition,
                        filter = NewsFilter.BROADCAST_CRISP,
                        sceneThemeId = if (isFactDocMode) "BG_FACT_OBSIDIAN_RADAR" else gapBg,
                        reenactmentSpec = if (isFactDocMode) factDocSpecs.getOrElse(idx) { "" } else ""
                    )
                )
                timelineCursorMs += gapBefore
                rawDur
            } else {
                rawDur + gapBefore
            }

            recentBgs.addLast(chosenBg)
            while (recentBgs.size > 10) recentBgs.removeFirst()
            bgUsageCounts[chosenBg] = (bgUsageCounts[chosenBg] ?: 0) + 1

            val sceneTitle = if (primaryEntry != null) {
                "${primaryEntry.bnTitle} Scene"
            } else {
                "${extractFocusKeyword(beat.text)} Scene"
            }

            val transitionOut = effectiveTransitions
                .firstOrNull { it != lastTransition && effectiveTransitions.indexOf(it) >= (idx % effectiveTransitions.size) }
                ?: effectiveTransitions.firstOrNull { it != lastTransition }
                ?: effectiveTransitions[idx % effectiveTransitions.size]
            lastTransition = transitionOut

            if (customBgAsset != null) {
                clips.add(
                    MediaClip(
                        id = UUID.randomUUID().toString(),
                        uri = customBgAsset.imageUri,
                        type = ClipType.PHOTO,
                        title = customBgAsset.name,
                        durationMs = clipDur,
                        sourceDurationMs = clipDur,
                        trimStartMs = 0L,
                        trimEndMs = clipDur,
                        motionPreset = motionCycle[idx % motionCycle.size],
                        transitionOut = transitionOut,
                        filter = beatFilter,
                        sceneThemeId = ""
                    )
                )
            } else {
                clips.add(
                    MediaClip(
                        id = UUID.randomUUID().toString(),
                        uri = "scene://$chosenBg",
                        type = ClipType.ANIMATED_SCENE,
                        title = sceneTitle,
                        durationMs = clipDur,
                        sourceDurationMs = clipDur,
                        trimStartMs = 0L,
                        trimEndMs = clipDur,
                        motionPreset = motionCycle[idx % motionCycle.size],
                        transitionOut = transitionOut,
                        filter = beatFilter,
                        sceneThemeId = chosenBg,
                        reenactmentSpec = clipReenactmentSpec
                    )
                )
            }
            timelineCursorMs += clipDur

            val beatNegated = detectNegation(beat.text)
            val cardStyle = when (visualMode) {
                AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
                AutoVisualMode.FACT_DOC_CINEMA -> MotionCardStyle.NONE
                AutoVisualMode.PURE_VECTOR -> MotionCardStyle.VECTOR_STAGE
                AutoVisualMode.ANIMATION_2D -> MotionCardStyle.NONE
                AutoVisualMode.SVG_SCENE -> MotionCardStyle.SVG_STAGE
                AutoVisualMode.VECTOR_STICKER_TEXT -> when {
                    storyContextActive -> MotionCardStyle.SOFT_MATTE_STAGE
                    idx % 3 == 0 -> MotionCardStyle.SOFT_MATTE_STAGE
                    idx % 3 == 1 -> MotionCardStyle.ELI5_CLEAN_VECTOR
                    else -> MotionCardStyle.VECTOR_STAGE
                }
                AutoVisualMode.SMART_ALL_MIX -> when (primaryEntry?.category) {
                    StickerCategory.SVG_VECTOR -> MotionCardStyle.SVG_STAGE
                    StickerCategory.ADVANCED_2D -> MotionCardStyle.NONE
                    StickerCategory.STORYBOOK_2D, StickerCategory.MORAL_STORY_2D -> MotionCardStyle.CREAM_STORY_CARD
                    else -> when (idx % 3) {
                        0 -> MotionCardStyle.SOFT_MATTE_STAGE
                        1 -> MotionCardStyle.ELI5_CLEAN_VECTOR
                        else -> MotionCardStyle.FACT_HUD_CARD
                    }
                }
                AutoVisualMode.STICKER_TEXT -> pickMotionCardStyle(
                    category = primaryCat,
                    idx = idx,
                    lastStyle = lastCardStyle,
                    cycle = cardStyleCycle,
                    contentStyle = resolvedStyle
                )
            }
            lastCardStyle = cardStyle

            val anim2dMotionCycle = listOf(
                StickerMotion.POP_SPRING,
                StickerMotion.FLY_ACROSS,
                StickerMotion.BOUNCE,
                StickerMotion.SPIN_ORBIT,
                StickerMotion.GLIDE_RISE
            )
            val isNonStickerTextMode = visualMode == AutoVisualMode.PURE_VECTOR ||
                visualMode == AutoVisualMode.ANIMATION_2D ||
                visualMode == AutoVisualMode.SVG_SCENE ||
                isFactDocMode ||
                isCustomOnlyMode
            val beatEntityCount = extractEntityCountForBeat(beat.text).let {
                if (it > 0) it else extractEntityCountForBeat(beat.parentCueText)
            }
            val dynamicMetric = beatProfile.metric ?: parentProfile.metric
                ?: if (beatEntityCount > 0) "${toBnNum(beatEntityCount)} জন" else null
            val subtextTag = if (isNonStickerTextMode) {
                ""
            } else {
                when (resolvedStyle) {
                    AutoContentStyle.FACT_EXPLAINER_2D -> {
                        val chapterNo = (idx / 2 + 1).toString().padStart(2, '0')
                        val shortTopic = if (resolvedSemanticIntent != BeatSemanticIntent.NONE) {
                            resolvedSemanticIntent.bnTag
                        } else {
                            extractCalloutBadge(beat.parentCueText, primaryEntry?.bnTitle ?: "বিশ্লেষণ").take(20)
                        }
                        "$chapterNo  $shortTopic"
                    }
                    AutoContentStyle.POLITICAL_EXPLAINER_2D -> {
                        val topic = extractCalloutBadge(beat.parentCueText, primaryEntry?.bnTitle ?: "আজকের প্রসঙ্গ").take(20)
                        val speaker = extractSpeakerAndRole(beat.parentCueText)
                        if (speaker != null) "$topic||${speaker.first}|${speaker.second}" else topic
                    }
                    AutoContentStyle.ELI5_EXPLAINER_2D -> {
                        if (beat.parentCueText.contains("২০১৯") || beat.parentCueText.contains("২০২০") || beat.parentCueText.contains("২০২৫")) {
                            "২০১৯  •  ২০২০  •  ২০২৫"
                        } else if (resolvedSemanticIntent != BeatSemanticIntent.NONE) {
                            resolvedSemanticIntent.bnTag
                        } else {
                            extractCalloutBadge(beat.parentCueText, primaryEntry?.bnTitle ?: "সহজ ব্যাখ্যা").take(24)
                        }
                    }
                    AutoContentStyle.INFORMATIVE -> {
                        if (resolvedSemanticIntent != BeatSemanticIntent.NONE) {
                            "বিশ্লেষণ • ${resolvedSemanticIntent.bnTag}"
                        } else {
                            styleSubtextTag(resolvedStyle, primaryCat)
                        }
                    }
                    else -> {
                        if (resolvedSemanticIntent != BeatSemanticIntent.NONE &&
                            (resolvedStyle == AutoContentStyle.DOCUMENTARY || resolvedStyle == AutoContentStyle.BREAKING_NEWS)
                        ) {
                            "${categoryCardSubtext(primaryCat)} • ${resolvedSemanticIntent.bnTag}"
                        } else {
                            styleSubtextTag(resolvedStyle, primaryCat)
                        }
                    }
                }
            }

            if (clipReenactmentSpec.isNotBlank() || isFactDocMode) {
                // Fact-Doc Cinema, keyframed event reenactment, or TEXT_MOTION_CUT owns the stage cleanly with zero sticker animations.
            } else if (customFgAssets.isNotEmpty()) {
                customFgAssets.forEachIndexed { cIdx, asset ->
                    val isPortrait = asset.role == CustomAssetRole.PERSON_PORTRAIT
                    val isLogoBadge = asset.role == CustomAssetRole.LOGO_BADGE
                    val isCardSlot = !isCustomOnlyMode && cIdx == 0 && !isLogoBadge
                    val xPos = when {
                        customFgAssets.size == 1 -> 0.50f
                        isCustomOnlyMode && cIdx == 0 -> 0.34f
                        isCustomOnlyMode -> 0.68f
                        cIdx == 0 -> 0.43f
                        else -> 0.74f
                    }
                    val yPos = when {
                        customFgAssets.size == 1 -> if (isCustomOnlyMode) 0.43f else if (isLogoBadge) 0.40f else 0.42f
                        isCustomOnlyMode -> 0.43f
                        cIdx == 0 -> 0.42f
                        else -> 0.27f
                    }
                    val isGifAsset = asset.imageUri.endsWith(".gif", ignoreCase = true)
                    val resolvedSub = asset.subtitle.ifBlank {
                        if (isPortrait) "বিশেষ প্রতিবেদন" else subtextTag
                    }
                    val userScale = asset.defaultScale.coerceIn(0.35f, 3.50f)
                    stickers.add(
                        AnimatedStickerItem(
                            kind = if (isPortrait) AnimatedStickerKind.DYNAMIC_KEYWORD_CARD else AnimatedStickerKind.BREAKING_SIREN,
                            catalogId = "custom_${asset.id}",
                            customGifUri = if (isGifAsset) asset.imageUri else null,
                            customImageUri = if (isGifAsset) null else asset.imageUri,
                            customImageIsPortrait = isPortrait,
                            label = if (isCustomOnlyMode) asset.name else if (isNonStickerTextMode) (dynamicMetric ?: "") else asset.name,
                            showLabelOnVideo = if (isCustomOnlyMode) false else if (isNonStickerTextMode) (isCardSlot && dynamicMetric != null) else !isLogoBadge,
                            calloutBadge = if (isCustomOnlyMode) "" else if (isNonStickerTextMode) {
                                if (isCardSlot && dynamicMetric != null) dynamicMetric else ""
                            } else if (isCardSlot) {
                                asset.name
                            } else {
                                ""
                            },
                            cardSubtext = if (isCardSlot && !isNonStickerTextMode) resolvedSub else "",
                            motionCardStyle = if (isCardSlot) cardStyle else MotionCardStyle.NONE,
                            isNegated = beatNegated && isCardSlot,
                            sfxKind = if (cIdx == 0) AutoSfxKind.WHOOSH_SWIPE else AutoSfxKind.POP_BUBBLE,
                            startMs = visualStartMs,
                            endMs = beat.endMs,
                            xNorm = xPos,
                            yNorm = yPos,
                            scale = if (customFgAssets.size > 1 && cIdx > 0) (userScale * 0.82f).coerceIn(0.40f, 3.20f) else userScale,
                            motion = asset.preferredMotion
                        )
                    )
                }
            } else if (isCustomOnlyMode) {
                // CUSTOM_ELEMENTS_ONLY mode: strictly zero built-in stickers, vectors, or fallback packs on unmatched beats.
            } else if (matchedEntries.isNotEmpty()) {
                matchedEntries.forEachIndexed { sIdx, entry ->
                    val isCardSlot = sIdx == 0
                    val xPos = when {
                        matchedEntries.size == 1 -> when (idx % 3) {
                            0 -> 0.50f
                            1 -> 0.46f
                            else -> 0.54f
                        }
                        sIdx == 0 -> 0.42f
                        else -> 0.72f
                    }
                    val yPos = when {
                        matchedEntries.size == 1 -> if (idx % 2 == 0) 0.41f else 0.44f
                        sIdx == 0 -> 0.42f
                        else -> 0.30f
                    }
                    val resolvedKind = if (
                        isNonStickerTextMode && entry.baseKind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD
                    ) {
                        if (visualMode == AutoVisualMode.SVG_SCENE) {
                            inferSvgKindForBeat(beat.text, beat.parentCueText, resolvedSemanticIntent)
                        } else {
                            inferFlatVectorFallbackKind(beat.text, resolvedSemanticIntent, idx)
                        }
                    } else {
                        entry.baseKind
                    }
                    val badge = if (isCardSlot) {
                        if (isNonStickerTextMode) {
                            dynamicMetric ?: ""
                        } else {
                            val beatCallout = extractCalloutBadge(beat.text, "")
                            when {
                                dynamicMetric != null -> "$dynamicMetric • ${beatCallout.ifBlank { entry.bnTitle }}".take(24)
                                beatCallout.length >= 5 -> beatCallout
                                else -> extractCalloutBadge(beat.parentCueText, entry.bnTitle)
                            }
                        }
                    } else {
                        ""
                    }
                    val resolvedLabel = if (isNonStickerTextMode) {
                        if (isCardSlot && dynamicMetric != null) dynamicMetric else ""
                    } else if (isCardSlot && dynamicMetric != null) {
                        dynamicMetric
                    } else {
                        entry.bnTitle
                    }
                    val resolvedMotion = if (
                        visualMode == AutoVisualMode.ANIMATION_2D &&
                        (entry.motion == StickerMotion.FLOAT || entry.motion == StickerMotion.PULSE)
                    ) {
                        anim2dMotionCycle[(idx + sIdx) % anim2dMotionCycle.size]
                    } else {
                        entry.motion
                    }
                    val resolvedScale = when {
                        visualMode == AutoVisualMode.ANIMATION_2D -> if (isCardSlot) 1.56f else 0.92f
                        visualMode == AutoVisualMode.SVG_SCENE -> if (isCardSlot) 1.18f else 0.78f
                        visualMode == AutoVisualMode.PURE_VECTOR -> if (isCardSlot) 1.16f else 0.78f
                        else -> if (isCardSlot) (if (documentaryMode || resolvedStyle == AutoContentStyle.DOCUMENTARY) 1.04f else 1.08f) else 0.74f
                    }
                    stickers.add(
                        AnimatedStickerItem(
                            kind = resolvedKind,
                            catalogId = entry.id,
                            label = resolvedLabel,
                            showLabelOnVideo = if (isNonStickerTextMode) (isCardSlot && dynamicMetric != null) else true,
                            calloutBadge = badge,
                            cardSubtext = if (isCardSlot && !isNonStickerTextMode) subtextTag else "",
                            motionCardStyle = if (isCardSlot) cardStyle else MotionCardStyle.NONE,
                            isNegated = beatNegated && isCardSlot,
                            entityCount = beatEntityCount,
                            sfxKind = if (isCardSlot) inferBeatSfxKind(resolvedKind, beatNegated, idx == 0, beat.text) else AutoSfxKind.NONE,
                            startMs = visualStartMs,
                            endMs = beat.endMs,
                            xNorm = xPos,
                            yNorm = yPos,
                            scale = resolvedScale,
                            motion = resolvedMotion
                        )
                    )
                    recentCatalogIds.addLast(entry.id)
                    while (recentCatalogIds.size > 24) recentCatalogIds.removeFirst()
                    recentKinds.addLast(resolvedKind)
                    while (recentKinds.size > 10) recentKinds.removeFirst()
                    kindUsageCounts[resolvedKind] = (kindUsageCounts[resolvedKind] ?: 0) + 1
                    if (isCardSlot) {
                        lastPrimaryKind = resolvedKind
                    }
                }
                lastCategory = primaryEntry?.category
            } else {
                val useCleanDocFallback = customBgAsset == null &&
                    customFgAssets.isEmpty() &&
                    !storyContextActive &&
                    (visualMode == AutoVisualMode.STICKER_TEXT ||
                        visualMode == AutoVisualMode.VECTOR_STICKER_TEXT ||
                        visualMode == AutoVisualMode.SMART_ALL_MIX) &&
                    NewsMatchSafetyEngine.shouldUseCleanFallbackPanel(resolvedStyle, beat.text)

                if (useCleanDocFallback && clips.isNotEmpty()) {
                    val lastClip = clips.last()
                    val panelSpec = lastClip.reenactmentSpec.ifBlank {
                        NewsMatchSafetyEngine.buildCleanDocumentaryPanelSpec(
                            beatText = beat.text,
                            parentCueText = beat.parentCueText,
                            metric = dynamicMetric
                        )
                    }
                    clips[clips.lastIndex] = lastClip.copy(
                        sceneThemeId = lastClip.sceneThemeId.ifBlank { "BG_CUSTOM_CLEAN_STAGE" },
                        reenactmentSpec = panelSpec
                    )
                    lastPrimaryKind = null
                } else {
                    val focus = extractFocusKeyword(beat.text).ifBlank { "BREAKING" }
                    val beatCallout = extractCalloutBadge(beat.text, "")
                    val badge = if (isNonStickerTextMode) {
                        dynamicMetric ?: ""
                    } else {
                        when {
                            dynamicMetric != null -> dynamicMetric
                            beatCallout.length >= 5 -> beatCallout
                            else -> extractCalloutBadge(beat.parentCueText, focus)
                        }
                    }
                    val factFallbacks = listOf(
                        AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK,
                        AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER,
                        AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER,
                        AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID,
                        AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES
                    )
                    val polFallbacks = listOf(
                        AnimatedStickerKind.POL_RALLY_PODIUM_CROWD,
                        AnimatedStickerKind.POL_UNITY_LINEUP_BANNER,
                        AnimatedStickerKind.POL_TWO_PATH_V_FORK,
                        AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK,
                        AnimatedStickerKind.POL_SIGNPOST_TARGET_CUT,
                        AnimatedStickerKind.POL_ROAD_BARRIER_STEPS
                    )
                    val defenseFallbacks = listOf(
                        AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT,
                        AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
                        AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY,
                        AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT,
                        AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP
                    )
                    val eli5Fallbacks = listOf(
                        AnimatedStickerKind.ELI5_PODIUM_SPEECH,
                        AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS,
                        AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL,
                        AnimatedStickerKind.ELI5_CHECKLIST_QUESTION,
                        AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER,
                        AnimatedStickerKind.ELI5_CINEMA_VS_REALITY,
                        AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY,
                        AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED
                    )
                    val storybookFallbacks = listOf(
                        AnimatedStickerKind.STORY_FABLE_JOURNEY_QUEST,
                        AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE,
                        AnimatedStickerKind.STORY_BIRD_SKY_FABLE,
                        AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE,
                        AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE,
                        AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY,
                        AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE,
                        AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION,
                        AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID,
                        AnimatedStickerKind.STORY_FARM_HARVEST_SEASON,
                        AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP,
                        AnimatedStickerKind.STORY_WISE_COURT_JUSTICE,
                        AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL
                    )
                    val fallbackKind = when (visualMode) {
                        AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
                        AutoVisualMode.FACT_DOC_CINEMA -> AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID
                        AutoVisualMode.SVG_SCENE -> inferSvgKindForBeat(beat.text, beat.parentCueText, resolvedSemanticIntent)
                        AutoVisualMode.PURE_VECTOR, AutoVisualMode.ANIMATION_2D ->
                            inferFlatVectorFallbackKind(beat.text, resolvedSemanticIntent, idx)
                        AutoVisualMode.VECTOR_STICKER_TEXT,
                        AutoVisualMode.SMART_ALL_MIX -> when {
                            storyContextActive -> storybookFallbacks[idx % storybookFallbacks.size]
                            else -> listOf(
                                AnimatedStickerKind.SOFT_DECISION_BALANCE_CARD,
                                AnimatedStickerKind.SOFT_SOCIETY_COMMUNITY_CIRCLE,
                                AnimatedStickerKind.SOFT_DIPLOMACY_GLOBE_ARCS,
                                AnimatedStickerKind.SOFT_TIMELINE_CHAPTER_FLOW,
                                AnimatedStickerKind.SOFT_ECONOMY_BASKET_TREND,
                                AnimatedStickerKind.SOFT_COURTHOUSE_VERDICT_PILLAR,
                                AnimatedStickerKind.SOFT_TECH_SHIELD_VAULT,
                                AnimatedStickerKind.SOFT_NATURE_CLIMATE_LEAF
                            )[idx % 8]
                        }
                        AutoVisualMode.STICKER_TEXT -> when (resolvedStyle) {
                            AutoContentStyle.STORYBOOK_2D -> storybookFallbacks[idx % storybookFallbacks.size]
                            AutoContentStyle.ISLAMIC_MORAL_STORY -> AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER
                            AutoContentStyle.FACT_EXPLAINER_2D -> factFallbacks[idx % factFallbacks.size]
                            AutoContentStyle.POLITICAL_EXPLAINER_2D -> polFallbacks[idx % polFallbacks.size]
                            AutoContentStyle.DEFENSE_GEO_2D -> defenseFallbacks[idx % defenseFallbacks.size]
                            AutoContentStyle.ELI5_EXPLAINER_2D -> eli5Fallbacks[idx % eli5Fallbacks.size]
                            AutoContentStyle.ROASTING_NEWS -> AnimatedStickerKind.ROAST_FIRE_MIC
                            AutoContentStyle.FUNNY_MEME -> AnimatedStickerKind.LAUGH_LOL_BURST
                            AutoContentStyle.SPORTS -> AnimatedStickerKind.SPOTLIGHT_TROPHY
                            AutoContentStyle.MOTIVATIONAL -> AnimatedStickerKind.BRAIN_GENIUS_GLOW
                            AutoContentStyle.BUSINESS -> AnimatedStickerKind.COIN_STACK_GROW
                            AutoContentStyle.ACCIDENT_CRIME -> AnimatedStickerKind.ACCIDENT_CRASH
                            AutoContentStyle.WAR_CONFLICT -> AnimatedStickerKind.DIPLOMACY_MULTI_FLAG
                            AutoContentStyle.EDUCATION -> AnimatedStickerKind.STAT_QUADRANT_2X2
                            AutoContentStyle.INFORMATIVE -> AnimatedStickerKind.BRAIN_GENIUS_GLOW
                            else -> AnimatedStickerKind.DYNAMIC_KEYWORD_CARD
                        }
                    }
                    val fallbackMotion = if (
                        (visualMode == AutoVisualMode.ANIMATION_2D || visualMode == AutoVisualMode.SMART_ALL_MIX) &&
                        (fallbackKind.defaultMotion == StickerMotion.FLOAT || fallbackKind.defaultMotion == StickerMotion.PULSE)
                    ) {
                        anim2dMotionCycle[idx % anim2dMotionCycle.size]
                    } else {
                        fallbackKind.defaultMotion
                    }
                    val fallbackScale = when (visualMode) {
                        AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
                        AutoVisualMode.FACT_DOC_CINEMA -> 1.0f
                        AutoVisualMode.ANIMATION_2D -> 1.56f
                        AutoVisualMode.SVG_SCENE -> 1.18f
                        AutoVisualMode.PURE_VECTOR -> 1.16f
                        AutoVisualMode.VECTOR_STICKER_TEXT -> 1.14f
                        AutoVisualMode.SMART_ALL_MIX -> 1.18f
                        AutoVisualMode.STICKER_TEXT -> 1.08f
                    }
                    stickers.add(
                        AnimatedStickerItem(
                            kind = fallbackKind,
                            catalogId = if (fallbackKind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD) "ui_dynamic_keyword" else "",
                            label = if (isNonStickerTextMode) (dynamicMetric ?: "") else (dynamicMetric ?: focus),
                            showLabelOnVideo = if (isNonStickerTextMode) (dynamicMetric != null) else true,
                            calloutBadge = badge,
                            cardSubtext = if (isNonStickerTextMode) "" else subtextTag,
                            motionCardStyle = cardStyle,
                            isNegated = beatNegated,
                            entityCount = beatEntityCount,
                            sfxKind = inferBeatSfxKind(fallbackKind, beatNegated, idx == 0, beat.text),
                            startMs = visualStartMs,
                            endMs = beat.endMs,
                            xNorm = 0.50f,
                            yNorm = 0.42f,
                            scale = fallbackScale,
                            motion = fallbackMotion
                        )
                    )
                    lastPrimaryKind = fallbackKind
                    lastCategory = when (visualMode) {
                        AutoVisualMode.CUSTOM_ELEMENTS_ONLY -> StickerCategory.BD_MAP_ADMIN_NEWS
                        AutoVisualMode.FACT_DOC_CINEMA -> StickerCategory.FACT_EXPLAINER_2D
                        AutoVisualMode.SVG_SCENE -> StickerCategory.SVG_VECTOR
                        AutoVisualMode.PURE_VECTOR -> StickerCategory.FLAT_VECTOR_2D
                        AutoVisualMode.ANIMATION_2D -> StickerCategory.ADVANCED_2D
                        AutoVisualMode.VECTOR_STICKER_TEXT,
                        AutoVisualMode.SMART_ALL_MIX -> StickerCategory.SOFT_EXPLAINER_2D
                        AutoVisualMode.STICKER_TEXT -> StickerCategory.ALERT_SOCIAL
                    }
                }
            }

            // Editorial documentary & explainer-comic staggered headline + starburst + stamp + leader-callout overlays
            // Kept focused on STICKER_TEXT mode so PURE_VECTOR, ANIMATION_2D, SVG_SCENE, VECTOR_STICKER_TEXT & SMART_ALL_MIX stay clean
            val isExplainerComicStyle = resolvedStyle == AutoContentStyle.DOCUMENTARY ||
                resolvedStyle == AutoContentStyle.STORYBOOK_2D ||
                resolvedStyle == AutoContentStyle.DEFENSE_GEO_2D ||
                resolvedStyle == AutoContentStyle.FACT_EXPLAINER_2D ||
                resolvedStyle == AutoContentStyle.POLITICAL_EXPLAINER_2D ||
                resolvedStyle == AutoContentStyle.ELI5_EXPLAINER_2D ||
                resolvedStyle == AutoContentStyle.INFORMATIVE ||
                resolvedStyle == AutoContentStyle.SOCIAL_LIFESTYLE ||
                resolvedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY ||
                resolvedStyle == AutoContentStyle.ROASTING_NEWS ||
                resolvedStyle == AutoContentStyle.WAR_CONFLICT ||
                resolvedStyle == AutoContentStyle.BUSINESS ||
                resolvedStyle == AutoContentStyle.ECONOMY_TECH ||
                resolvedStyle == AutoContentStyle.EDUCATION ||
                resolvedStyle == AutoContentStyle.MOTIVATIONAL ||
                resolvedStyle == AutoContentStyle.BREAKING_NEWS ||
                resolvedStyle == AutoContentStyle.SPORTS ||
                resolvedStyle == AutoContentStyle.ACCIDENT_CRIME ||
                resolvedStyle == AutoContentStyle.ACCIDENT_DISASTER ||
                resolvedStyle == AutoContentStyle.CRIME_INVESTIGATION ||
                resolvedStyle == AutoContentStyle.POLITICS_DIPLOMACY ||
                documentaryMode

            if (clipReenactmentSpec.isNotBlank() || isFactDocMode) {
                // Keep Fact-Doc Cinema, full-stage keyframed reenactment & kinetic text cuts clean without mid-stage overlay collision
                if (beat.parentCueText != lastParentCueText) {
                    lastParentCueText = beat.parentCueText
                }
            } else if (visualMode == AutoVisualMode.STICKER_TEXT && isExplainerComicStyle) {
                val isNewCue = beat.parentCueText != lastParentCueText
                if (isNewCue) {
                    lastParentCueText = beat.parentCueText
                    activeCueStartMs = beat.startMs
                    activeCueEndMs = cues.firstOrNull { beat.startMs in it.startMs..it.endMs }?.endMs
                        ?: (beat.endMs + 1800L)

                    val headlineLabel = extractCalloutBadge(beat.parentCueText, primaryEntry?.bnTitle ?: "প্রতিবেদন")
                    if (headlineLabel.length >= 2) {
                        overlays.add(
                            TextOverlayItem(
                                text = headlineLabel,
                                startMs = activeCueStartMs,
                                endMs = activeCueEndMs,
                                xNorm = 0.05f,
                                yNorm = 0.145f,
                                scale = 0.96f,
                                style = OverlayStyle.DOC_HEADLINE_OCHRE,
                                textColorArgb = 0xFFFFFFFFL
                            )
                        )
                    }

                    val speakerAndRole = extractSpeakerAndRole(beat.parentCueText)
                    if (speakerAndRole != null) {
                        val speakerText = if (speakerAndRole.second.isNotBlank()) {
                            "${speakerAndRole.first} | ${speakerAndRole.second}"
                        } else {
                            speakerAndRole.first
                        }
                        overlays.add(
                            TextOverlayItem(
                                text = speakerText,
                                startMs = (activeCueStartMs + 450L).coerceAtMost(activeCueEndMs - 300L),
                                endMs = activeCueEndMs,
                                xNorm = 0.05f,
                                yNorm = 0.72f,
                                scale = 0.94f,
                                style = OverlayStyle.DOC_SPEAKER_CARD,
                                textColorArgb = 0xFFFFFFFFL
                            )
                        )
                    } else {
                        val claimQuote = extractQuoteStatement(beat.parentCueText)
                        if (claimQuote != null) {
                            overlays.add(
                                TextOverlayItem(
                                    text = claimQuote,
                                    startMs = (activeCueStartMs + 500L).coerceAtMost(activeCueEndMs - 300L),
                                    endMs = activeCueEndMs,
                                    xNorm = 0.05f,
                                    yNorm = 0.72f,
                                    scale = 0.90f,
                                    style = OverlayStyle.DOC_QUOTE_CREAM,
                                    textColorArgb = 0xFF101A19L
                                )
                            )
                        }
                    }
                }

                val foldedBeat = foldBnText(beat.text)
                val stampWord = when {
                    foldedBeat.contains("বন্ধ") || foldedBeat.contains("শাটার") -> "বন্ধ"
                    foldedBeat.contains("বাতিল") || foldedBeat.contains("নাকচ") -> "বাতিল"
                    foldedBeat.contains("অচল") || foldedBeat.contains("অবরোধ") || foldedBeat.contains("বাস নেই") -> "অচল"
                    foldedBeat.contains("ভুয়া") || foldedBeat.contains("মিথ্যা") || foldedBeat.contains("প্রতারণা") -> "ভুয়া"
                    foldedBeat.contains("গ্রেপ্তার") || foldedBeat.contains("থানা") -> "গ্রেপ্তার"
                    beatNegated -> "অনিশ্চিত"
                    else -> null
                }
                val isDramaBurst = listOf(
                    "আতঙ্ক", "অবরোধ", "বিস্ফোরণ", "হামলা", "রহস্যজনক", "চমক", "সাফল্য",
                    "রোস্ট", "ভয়ঙ্কর", "জরুরি", "নিহত", "দুর্ঘটনা"
                ).any { foldedBeat.contains(foldBnText(it)) }

                if (stampWord != null && idx % 2 == 0) {
                    overlays.add(
                        TextOverlayItem(
                            text = stampWord,
                            startMs = visualStartMs,
                            endMs = beat.endMs,
                            xNorm = 0.74f,
                            yNorm = 0.25f,
                            scale = 0.92f,
                            style = OverlayStyle.DOC_RUBBER_STAMP,
                            textColorArgb = 0xFFB3261EL
                        )
                    )
                } else if (isDramaBurst || idx % 4 == 0) {
                    val burstHook = extractCalloutBadge(beat.text, primaryEntry?.bnTitle ?: "গুরুত্বপূর্ণ")
                    if (burstHook.length >= 2) {
                        overlays.add(
                            TextOverlayItem(
                                text = burstHook,
                                startMs = visualStartMs,
                                endMs = beat.endMs,
                                xNorm = 0.76f,
                                yNorm = 0.22f,
                                scale = 0.88f,
                                style = OverlayStyle.DOC_STARBURST_BADGE,
                                textColorArgb = 0xFF101A19L
                            )
                        )
                    }
                }

                // Staggered warm parchment fact pill / pointed leader callout on concrete facts or metrics
                if (idx % 2 == 1) {
                    val chipText = dynamicMetric ?: extractCalloutBadge(beat.text, "")
                    if (chipText.length >= 6 || dynamicMetric != null) {
                        val useLeaderCallout = idx % 4 == 1
                        overlays.add(
                            TextOverlayItem(
                                text = if (useLeaderCallout) "0.50|0.44|$chipText" else chipText,
                                startMs = visualStartMs,
                                endMs = beat.endMs,
                                xNorm = if (useLeaderCallout) 0.24f else 0.05f,
                                yNorm = if (useLeaderCallout) 0.24f else 0.228f,
                                scale = 0.90f,
                                style = if (useLeaderCallout) OverlayStyle.DOC_LEADER_CALLOUT else OverlayStyle.DOC_FACT_CHIP,
                                textColorArgb = 0xFF101A19L
                            )
                        )
                    }
                }
            } else if (!isNonStickerTextMode && idx % 2 == 0 && overlays.size < 8) {
                // Inject punchy kinetic upper-zone floating TextOverlay callouts on rhythmic beats
                val hookText = extractCalloutBadge(beat.text, primaryEntry?.bnTitle ?: "FOCUS").uppercase()
                if (hookText.length >= 2) {
                    overlays.add(
                        TextOverlayItem(
                            text = hookText,
                            startMs = beat.startMs,
                            endMs = beat.endMs,
                            xNorm = 0.50f,
                            yNorm = if (idx % 4 == 0) 0.14f else 0.17f,
                            scale = if (resolvedStyle == AutoContentStyle.ROASTING_NEWS || resolvedStyle == AutoContentStyle.FUNNY_MEME) 1.05f else 0.92f,
                            style = overlayStyle,
                            textColorArgb = 0xFFFFFFFFL
                        )
                    )
                }
            }
        }

        // Exact Audio / Subtitle Duration Lock: when targetTotalDurationMs > 0L, lock the video timeline
        // precisely to the uploaded audio / SRT timestamp end with zero extra tail drift!
        if (targetTotalDurationMs > 0L && clips.isNotEmpty()) {
            val aligned = syncClipsToExactDuration(clips, targetTotalDurationMs)
            if (aligned !== clips) {
                clips.clear()
                clips.addAll(aligned)
            }
            for (i in stickers.indices) {
                val st = stickers[i]
                if (st.startMs >= targetTotalDurationMs) {
                    val clampedStart = (targetTotalDurationMs - 400L).coerceAtLeast(0L)
                    stickers[i] = st.copy(startMs = clampedStart, endMs = targetTotalDurationMs)
                } else if (st.endMs > targetTotalDurationMs) {
                    stickers[i] = st.copy(endMs = targetTotalDurationMs)
                }
            }
            for (i in overlays.indices) {
                val ov = overlays[i]
                if (ov.startMs >= targetTotalDurationMs) {
                    val clampedStart = (targetTotalDurationMs - 400L).coerceAtLeast(0L)
                    overlays[i] = ov.copy(startMs = clampedStart, endMs = targetTotalDurationMs)
                } else if (ov.endMs > targetTotalDurationMs) {
                    overlays[i] = ov.copy(endMs = targetTotalDurationMs)
                }
            }
        } else if (includeEndCard && visualMode == AutoVisualMode.STICKER_TEXT && clips.isNotEmpty()) {
            // Append +1.5s editorial End Card hold when requested and no strict duration lock is active
            val endCardStartMs = clips.sumOf { it.durationMs }.coerceAtLeast(beats.last().endMs)
            val endCardDurMs = 1500L
            clips.add(
                MediaClip(
                    id = UUID.randomUUID().toString(),
                    uri = "scene://BG_STORY_END_CARD",
                    type = ClipType.ANIMATED_SCENE,
                    title = "End Card",
                    durationMs = endCardDurMs,
                    sourceDurationMs = endCardDurMs,
                    trimStartMs = 0L,
                    trimEndMs = endCardDurMs,
                    motionPreset = PhotoMotionPreset.ZOOM_OUT,
                    transitionOut = NewsTransition.CROSSFADE,
                    filter = beatFilter,
                    sceneThemeId = "BG_STORY_END_CARD"
                )
            )
            val summaryTitle = extractCalloutBadge(cues.last().text, "মূল প্রতিবেদন")
            overlays.add(
                TextOverlayItem(
                    text = summaryTitle,
                    startMs = endCardStartMs,
                    endMs = endCardStartMs + endCardDurMs,
                    xNorm = 0.10f,
                    yNorm = 0.44f,
                    scale = 1.06f,
                    style = OverlayStyle.DOC_HEADLINE_OCHRE,
                    textColorArgb = 0xFFFFFFFFL
                )
            )
        }

        val allCueTextLower = cues.joinToString(" ") { it.text }.lowercase()
        val (subPreset, subAnim) = if (isFactDocMode || isCustomOnlyMode) {
            SubtitlePresetStyle.FACT_MINT_PILL to SubtitleAnimation.WORD_HIGHLIGHT
        } else when (resolvedStyle) {
            AutoContentStyle.STORYBOOK_2D,
            AutoContentStyle.ISLAMIC_MORAL_STORY -> SubtitlePresetStyle.CREAM_STORY_PILL to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.FACT_EXPLAINER_2D -> {
                val isArchiveTone = factArchiveToneSignals.count { allCueTextLower.contains(it) } >= 2
                val pill = if (isArchiveTone) SubtitlePresetStyle.FACT_AMBER_PILL else SubtitlePresetStyle.FACT_MINT_PILL
                pill to SubtitleAnimation.WORD_HIGHLIGHT
            }
            AutoContentStyle.POLITICAL_EXPLAINER_2D -> SubtitlePresetStyle.POLITICS_WHITE_PILL to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.DEFENSE_GEO_2D, AutoContentStyle.WAR_CONFLICT -> SubtitlePresetStyle.DEFENSE_TACTICAL_BAR to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.ELI5_EXPLAINER_2D -> SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.ROASTING_NEWS -> SubtitlePresetStyle.ROAST_CRIMSON to SubtitleAnimation.GLITCH_FLICKER
            AutoContentStyle.FUNNY_MEME -> SubtitlePresetStyle.MEME_IMPACT to SubtitleAnimation.BOUNCE_WORD
            AutoContentStyle.SPORTS -> SubtitlePresetStyle.MEME_IMPACT to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.MOTIVATIONAL -> SubtitlePresetStyle.DOC_YELLOW_STROKE to SubtitleAnimation.POP_IN
            AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH, AutoContentStyle.EDUCATION, AutoContentStyle.INFORMATIVE ->
                SubtitlePresetStyle.KINETIC_NEON to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER -> SubtitlePresetStyle.ROAST_CRIMSON to SubtitleAnimation.POP_IN
            AutoContentStyle.CRIME_INVESTIGATION -> SubtitlePresetStyle.DOC_YELLOW_STROKE to SubtitleAnimation.POP_IN
            AutoContentStyle.POLITICS_DIPLOMACY -> SubtitlePresetStyle.POLITICS_WHITE_PILL to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.SOCIAL_LIFESTYLE -> SubtitlePresetStyle.DOC_WORD_BOX to SubtitleAnimation.WORD_HIGHLIGHT
            AutoContentStyle.DOCUMENTARY -> SubtitlePresetStyle.DOC_YELLOW_STROKE to SubtitleAnimation.POP_IN
            else -> SubtitlePresetStyle.HIGHLIGHTER_PEN to SubtitleAnimation.POP_IN
        }

        val recommendedBgm = when {
            isFactDocMode -> "doc_suspense_drone"
            isCustomOnlyMode -> "studio_ambient"
            else -> when (resolvedStyle) {
                AutoContentStyle.ROASTING_NEWS -> "roast_trap_beat"
                AutoContentStyle.FUNNY_MEME -> "comedy_quirky_bounce"
                AutoContentStyle.SPORTS -> "sports_stadium_drive"
                AutoContentStyle.MOTIVATIONAL -> "motivation_inspire"
                AutoContentStyle.BUSINESS, AutoContentStyle.ECONOMY_TECH -> "business_corporate_pulse"
                AutoContentStyle.WAR_CONFLICT, AutoContentStyle.DEFENSE_GEO_2D -> "war_tactical_tension"
                AutoContentStyle.STORYBOOK_2D -> "studio_ambient"
                AutoContentStyle.ISLAMIC_MORAL_STORY -> "islamic_nasheed_pad"
                AutoContentStyle.INFORMATIVE, AutoContentStyle.FACT_EXPLAINER_2D,
                AutoContentStyle.EDUCATION, AutoContentStyle.ELI5_EXPLAINER_2D -> "studio_ambient"
                AutoContentStyle.DOCUMENTARY, AutoContentStyle.POLITICAL_EXPLAINER_2D,
                AutoContentStyle.POLITICS_DIPLOMACY, AutoContentStyle.CRIME_INVESTIGATION,
                AutoContentStyle.SOCIAL_LIFESTYLE -> "doc_suspense_drone"
                AutoContentStyle.ACCIDENT_CRIME, AutoContentStyle.ACCIDENT_DISASTER,
                AutoContentStyle.BREAKING_NEWS, AutoContentStyle.AUTO_DETECT -> "urgent_pulse"
            }
        }

        val finalCues = if (
            isFactDocMode ||
            isCustomOnlyMode ||
            resolvedStyle == AutoContentStyle.DOCUMENTARY ||
            resolvedStyle == AutoContentStyle.STORYBOOK_2D ||
            resolvedStyle == AutoContentStyle.ELI5_EXPLAINER_2D ||
            resolvedStyle == AutoContentStyle.FACT_EXPLAINER_2D ||
            resolvedStyle == AutoContentStyle.POLITICAL_EXPLAINER_2D ||
            resolvedStyle == AutoContentStyle.POLITICS_DIPLOMACY ||
            resolvedStyle == AutoContentStyle.CRIME_INVESTIGATION ||
            resolvedStyle == AutoContentStyle.ECONOMY_TECH ||
            resolvedStyle == AutoContentStyle.INFORMATIVE ||
            resolvedStyle == AutoContentStyle.ISLAMIC_MORAL_STORY ||
            resolvedStyle == AutoContentStyle.SOCIAL_LIFESTYLE ||
            resolvedStyle == AutoContentStyle.MOTIVATIONAL ||
            resolvedStyle == AutoContentStyle.EDUCATION ||
            resolvedStyle == AutoContentStyle.BUSINESS ||
            resolvedStyle == AutoContentStyle.WAR_CONFLICT ||
            documentaryMode
        ) {
            subdivideCuesForDynamicCaptions(cues)
        } else {
            cues
        }

        return GeneratedStoryboardResult(
            sceneClips = clips,
            stickers = stickers,
            cues = finalCues,
            textOverlays = overlays,
            detectedStyle = resolvedStyle,
            recommendedSubPreset = subPreset,
            recommendedSubAnim = subAnim,
            recommendedBgmPresetId = recommendedBgm
        )
    }

    /**
     * Deterministically aligns any clip list so its total effective duration equals `targetDurationMs`
     * down to the exact millisecond — extending with closing/cycled scenes if shorter, or cleanly
     * trimming the tail clips if longer. Used whenever audio or SRT/JSON files are uploaded.
     */
    fun syncClipsToExactDuration(clips: List<MediaClip>, targetDurationMs: Long): List<MediaClip> {
        val target = targetDurationMs.coerceAtLeast(400L)
        if (clips.isEmpty()) {
            return listOf(
                MediaClip(
                    id = UUID.randomUUID().toString(),
                    uri = "scene://BG_BREAKING_RED",
                    type = ClipType.ANIMATED_SCENE,
                    title = "Studio Scene",
                    durationMs = target,
                    sourceDurationMs = target,
                    trimStartMs = 0L,
                    trimEndMs = target,
                    sceneThemeId = "BG_BREAKING_RED"
                )
            )
        }

        val currentTotal = clips.sumOf { (it.durationMs / it.speed).toLong().coerceAtLeast(200L) }
        if (currentTotal == target) return clips.toList()

        val out = clips.toMutableList()
        if (currentTotal < target) {
            var remaining = target - currentTotal
            val lastClip = out.last()
            // If deficit is small (< 2.6s) and last clip is a scene/photo, extend last clip smoothly
            if (remaining <= 2600L && lastClip.type != ClipType.VIDEO) {
                val addRaw = (remaining * lastClip.speed).toLong().coerceAtLeast(1L)
                val newDur = lastClip.durationMs + addRaw
                out[out.lastIndex] = lastClip.copy(
                    durationMs = newDur,
                    sourceDurationMs = maxOf(lastClip.sourceDurationMs, newDur),
                    trimEndMs = lastClip.trimStartMs + newDur
                )
                return out
            }
            // Otherwise cycle varied scenes/clips in ~2.2s beats until exact targetDurationMs is reached
            val bgPool = listOf(
                "BG_GLASS_NAVY_RAYS", "BG_BREAKING_RED_DARK", "BG_DOC_ARCHIVE_ROYAL",
                "BG_CITY_NIGHT", "BG_INFO_CLEAN_SLATE", "BG_LUXURY_GOLD_OBSIDIAN"
            )
            var idx = 0
            while (remaining > 0L) {
                val chunk = if (remaining <= 3200L) remaining else 2200L
                val template = clips[idx % clips.size]
                val newsMotions = arrayOf(
                    PhotoMotionPreset.ZOOM_IN,
                    PhotoMotionPreset.ZOOM_OUT,
                    PhotoMotionPreset.PAN_RIGHT,
                    PhotoMotionPreset.ZOOM_IN,
                    PhotoMotionPreset.ZOOM_OUT,
                    PhotoMotionPreset.PAN_LEFT,
                    PhotoMotionPreset.DIAG_SWEEP
                )
                val newsTransitions = arrayOf(
                    NewsTransition.CROSSFADE,
                    NewsTransition.SLIDE_LEFT,
                    NewsTransition.ZOOM_CUT,
                    NewsTransition.FLASH_WHITE
                )
                if (template.type == ClipType.PHOTO || template.type == ClipType.VIDEO) {
                    val srcDur = template.sourceDurationMs.coerceAtLeast(chunk)
                    val sliceDur = if (template.type == ClipType.VIDEO) chunk.coerceAtMost(srcDur) else chunk
                    val step = out.size
                    out.add(
                        template.copy(
                            id = UUID.randomUUID().toString(),
                            durationMs = sliceDur,
                            trimStartMs = 0L,
                            trimEndMs = sliceDur,
                            motionPreset = if (template.type == ClipType.PHOTO) {
                                newsMotions[step % newsMotions.size]
                            } else {
                                PhotoMotionPreset.STATIC
                            },
                            transitionOut = newsTransitions[step % newsTransitions.size],
                            speed = 1.0f
                        )
                    )
                    remaining -= sliceDur
                } else {
                    val bg = bgPool[(out.size + idx) % bgPool.size]
                    out.add(
                        MediaClip(
                            id = UUID.randomUUID().toString(),
                            uri = "scene://$bg",
                            type = ClipType.ANIMATED_SCENE,
                            title = "Scene ${out.size + 1}",
                            durationMs = chunk,
                            sourceDurationMs = chunk,
                            trimStartMs = 0L,
                            trimEndMs = chunk,
                            motionPreset = PhotoMotionPreset.ZOOM_IN,
                            transitionOut = NewsTransition.CROSSFADE,
                            filter = template.filter,
                            sceneThemeId = bg
                        )
                    )
                    remaining -= chunk
                }
                idx++
            }
            return out
        }

        // currentTotal > target: trim clips cleanly from the end without breaking earlier timestamps
        val trimmed = mutableListOf<MediaClip>()
        var acc = 0L
        for (clip in out) {
            val effDur = (clip.durationMs / clip.speed).toLong().coerceAtLeast(200L)
            if (acc + effDur <= target) {
                trimmed.add(clip)
                acc += effDur
                if (acc == target) break
            } else {
                val remEff = target - acc
                if (remEff >= 200L) {
                    val newRaw = (remEff * clip.speed).toLong().coerceAtLeast(200L)
                    trimmed.add(
                        clip.copy(
                            durationMs = newRaw,
                            trimEndMs = (clip.trimStartMs + newRaw).coerceAtMost(maxOf(clip.sourceDurationMs, clip.trimStartMs + newRaw))
                        )
                    )
                } else if (trimmed.isNotEmpty() && remEff > 0L) {
                    val prev = trimmed.last()
                    val addRaw = (remEff * prev.speed).toLong()
                    trimmed[trimmed.lastIndex] = prev.copy(
                        durationMs = prev.durationMs + addRaw,
                        trimEndMs = prev.trimStartMs + prev.durationMs + addRaw
                    )
                }
                break
            }
        }
        return trimmed.ifEmpty {
            val first = out.first()
            listOf(first.copy(durationMs = target, trimEndMs = first.trimStartMs + target, speed = 1.0f))
        }
    }

    private fun subdivideCuesForDynamicCaptions(cues: List<SubtitleCue>): List<SubtitleCue> {
        val out = mutableListOf<SubtitleCue>()
        for (cue in cues) {
            val words = cue.text.replace('\n', ' ').trim()
                .split(Regex("""\s+"""))
                .filter { it.isNotBlank() }
            if (words.size <= 2) {
                out.add(cue.copy(index = out.size + 1))
                continue
            }
            val totalChars = words.sumOf { it.length.coerceAtLeast(1) }.toDouble()
            val dur = (cue.endMs - cue.startMs).coerceAtLeast(words.size * 180L)
            var charCursor = 0L
            val wordTimed = words.map { w ->
                val sMs = cue.startMs + ((dur * charCursor) / totalChars).toLong()
                charCursor += w.length.coerceAtLeast(1)
                val eMs = cue.startMs + ((dur * charCursor) / totalChars).toLong()
                Triple(w, sMs, eMs)
            }
            var i = 0
            while (i < wordTimed.size) {
                val a = wordTimed[i]
                val b = wordTimed.getOrNull(i + 1)
                if (b != null && (a.first.length + b.first.length) <= 12) {
                    out.add(
                        SubtitleCue(
                            index = out.size + 1,
                            startMs = a.second,
                            endMs = b.third.coerceAtLeast(a.second + 160L),
                            text = "${a.first} ${b.first}"
                        )
                    )
                    i += 2
                } else {
                    out.add(
                        SubtitleCue(
                            index = out.size + 1,
                            startMs = a.second,
                            endMs = a.third.coerceAtLeast(a.second + 160L),
                            text = a.first
                        )
                    )
                    i += 1
                }
            }
        }
        return out
    }

    private fun inferDocumentaryDioramaBg(
        beatText: String,
        parentText: String,
        style: AutoContentStyle = AutoContentStyle.DOCUMENTARY
    ): String {
        val combined = "$beatText $parentText".lowercase()
        if (style == AutoContentStyle.ELI5_EXPLAINER_2D) {
            return when {
                listOf("সময়রেখা", "অধ্যায়", "২০১৯", "২০২০", "২০২৫", "timeline", "chapter").any { combined.contains(it) } ->
                    "BG_ELI5_TIMELINE_DARK"
                listOf("সীমান্ত", "লাদাখ", "পাহাড়", "বেড়া", "লাউডস্পিকার", "ডগফাইট", "border", "mountain", "fence").any { combined.contains(it) } ->
                    "BG_ELI5_BORDER_HORIZON"
                listOf("সিনেমা", "বাস্তব", "দিবাস্বপ্ন", "মিথ্যা", "গুজব", "cinema", "myth", "reality").any { combined.contains(it) } ->
                    "BG_ELI5_THEATER_DARK"
                else -> "BG_ELI5_EMERALD_STAGE"
            }
        }
        if (style == AutoContentStyle.DEFENSE_GEO_2D) {
            return when {
                listOf("সাগর", "সমুদ্র", "নৌবাহিনী", "ফ্রিগেট", "সাবমেরিন", "জাহাজ", "fleet", "navy", "maritime", "sea").any { combined.contains(it) } ->
                    "BG_DEF_MARITIME_FLEET"
                listOf("কমান্ড", "সদর দপ্তর", "বাংকার", "পেন্টাগন", "কূটনীতি", "বৈঠক", "আইএসপিআর", "command", "bunker", "brief").any { combined.contains(it) } ->
                    "BG_DEF_COMMAND_BUNKER"
                listOf("ইন্টারসেপ্ট", "ভূপাতিত", "মিসাইল", "যুদ্ধবিমান", "হামলা", "রাত", "intercept", "missile", "night", "strike").any { combined.contains(it) } ->
                    "BG_DEF_NIGHT_INTERCEPT"
                else -> "BG_DEF_AIRSPACE_RADAR"
            }
        }
        if (style == AutoContentStyle.POLITICAL_EXPLAINER_2D) {
            return when {
                listOf("ড্রোন", "কারখানা", "বাঘ", "সিকিম", "ইতিহাসের শিক্ষা", "ট্রেনিং", "দুটো কাজ", "রাস্তা", "পাহাড়", "drone", "factory", "tiger").any { combined.contains(it) } ->
                    "BG_POL_CREAM_EDITORIAL_STAGE"
                listOf("ঐক্য", "বিরোধী দল", "মেসেজ ক্লিয়ার", "স্বাধীনতার পতাকা", "বিএনপির বার্তা", "সার্বভৌমত্ব", "unity", "flag").any { combined.contains(it) } ->
                    "BG_POL_MINT_UNITY_STAGE"
                listOf("নির্বাচন", "দখলের আলাপ", "সম্মেলন", "ব্যালট", "বৈঠক", "election", "summit", "ballot").any { combined.contains(it) } ->
                    "BG_POL_AMBER_SUMMIT_STAGE"
                listOf("সফর", "অ্যাসাইনমেন্ট", "চুক্তি", "জাহাজ", "কূটনীতি", "ইতিহাস মনে", "বই", "diplomacy", "visit", "treaty").any { combined.contains(it) } ->
                    "BG_POL_LAVENDER_HISTORY_STAGE"
                listOf("চোখ রাঙানি", "সীমান্ত গেট", "পালানো", "শহীদ", "৫ আগস্ট", "হুমকি", "ষড়যন্ত্র", "গণ কেস", "alert", "martyr").any { combined.contains(it) } ->
                    "BG_POL_ROSE_ALERT_STAGE"
                else -> "BG_POL_PASTEL_SKY_STAGE"
            }
        }
        if (style == AutoContentStyle.FACT_EXPLAINER_2D) {
            return when {
                listOf("রাত ৩টা", "রাত তিনটা", "তাহাজ্জুদ", "চাঁদ", "জ্যোৎস্না", "নূর", "সবাই ঘুমাচ্ছে", "tahajjud", "midnight").any { combined.contains(it) } ->
                    "BG_FACT_MIDNIGHT_WINDOW_MOON"
                listOf("১৯৭১", "১৯৭২", "১৯৭৪", "ইতিহাস", "নথি", "আর্কাইভ", "জাদুঘর", "বগি", "ট্রেন", "জাহাজ", "কামান", "archive", "wagon").any { combined.contains(it) } ->
                    "BG_FACT_ARCHIVE_OLIVE_GOLD"
                listOf("কোর্স", "বড়শি", "ফাঁদ", "লালসালু", "হাইপ", "প্রতারণা", "হিসাবটা", "টোপ", "মিথ্যা", "scam", "hook", "bait").any { combined.contains(it) } ->
                    "BG_FACT_EXPOSE_SPOTLIGHT_RED"
                listOf("মানচিত্র", "ম্যাপ", "রাডার", "সীমান্ত", "আকাশসীমা", "কলকাঠি", "সুতো", "satellite", "radar", "border").any { combined.contains(it) } ->
                    "BG_FACT_SATELLITE_RADAR_MAP"
                listOf("ব্লুপ্রিন্ট", "যুদ্ধবিমান", "মিগ", "জে-১০", "ইঞ্জিন", "প্রযুক্তি", "ধাপ", "কৌশল", "blueprint", "formula", "step").any { combined.contains(it) } ->
                    "BG_FACT_BLUEPRINT_SCHEMATIC"
                else -> "BG_FACT_TACTICAL_GRID_MINT"
            }
        }
        if (style == AutoContentStyle.STORYBOOK_2D) {
            return when {
                listOf("পরী", "জাদুর বন", "আলাদিনের চেরাগ", "দৈত্য", "জাদুকর", "রূপকথা", "জোনাকি", "fairy", "magic lamp", "enchanted").any { combined.contains(it) } ->
                    "BG_STORYBOOK_MAGIC_AURORA"
                listOf("নদী", "মাঝি", "নৌকা", "সমুদ্র", "সিন্দবাদ", "দ্বীপ", "বাতিঘর", "বর্ষাকাল", "মায়ের ভালোবাসা", "বাবার ত্যাগ", "দাদির গল্প", "boat", "river", "ocean").any { combined.contains(it) } ->
                    "BG_STORYBOOK_RIVER_SUNSET"
                listOf("বিষ", "ষড়যন্ত্র", "ভয়ংকর চিন্তা", "ভয়ংকর এক চিন্তা", "আক্রমণ", "মৃত্যুর কোলে", "বেঁচে রইল না", "পড়ে রইল", "ধ্বংস", "গোপনে", "লোভে অন্ধ", "লোভ", "জমিদার বাড়ি", "ভূতের গল্প", "গভীর রাত", "poison", "conspiracy", "greed", "horror").any { combined.contains(it) } ->
                    "BG_STORYBOOK_TWILIGHT_MYSTERY"
                listOf("গুপ্তধন", "নির্জন জায়গা", "অনেক পথ", "চারজন যুবক", "স্বর্ণ", "সোনা", "জঙ্গল", "বনের", "গহীন বন", "অরণ্য", "সিংহ", "বাঘ", "শিয়াল", "হরিণ", "হাতি", "কাঠুরে", "পাহাড় অভিযান", "forest", "treasure", "journey").any { combined.contains(it) } ->
                    "BG_STORYBOOK_FOREST_DAWN"
                listOf("পাখি", "কাক", "কবুতর", "খরগোশ", "কচ্ছপ", "ঈগল", "আকাশ", "হাঁস", "রাখাল", "শিশুদের গল্প", "স্কুলের গল্প", "bird", "crow", "sky", "meadow").any { combined.contains(it) } ->
                    "BG_STORYBOOK_SKY_MEADOW"
                else -> "BG_STORYBOOK_VILLAGE_WARM"
            }
        }
        if (style == AutoContentStyle.ISLAMIC_MORAL_STORY) {
            return when {
                listOf("বিষ", "ষড়যন্ত্র", "ভয়ংকর চিন্তা", "ভয়ংকর এক চিন্তা", "আক্রমণ", "মৃত্যুর কোলে", "বেঁচে রইল না", "পড়ে রইল", "ধ্বংস", "গোপনে", "লোভে অন্ধ", "লোভ", "রাক্ষস", "poison", "conspiracy", "greed").any { combined.contains(it) } ->
                    "BG_STORYBOOK_TWILIGHT_MYSTERY"
                listOf("গুপ্তধন", "নির্জন জায়গা", "অনেক পথ", "চারজন যুবক", "স্বর্ণ", "সোনা", "জঙ্গল", "বনের", "গহীন বন", "অরণ্য", "সিংহ", "বাঘ", "শিয়াল", "হরিণ", "হাতি", "কাঠুরে", "forest", "treasure", "journey").any { combined.contains(it) } ->
                    "BG_STORYBOOK_FOREST_DAWN"
                listOf("পাখি", "কাক", "কবুতর", "খরগোশ", "কচ্ছপ", "ঈগল", "আকাশ", "হাঁস", "রাখাল", "bird", "crow", "sky", "meadow").any { combined.contains(it) } ->
                    "BG_STORYBOOK_SKY_MEADOW"
                listOf("গল্পের শিক্ষা", "বিবেক", "বন্ধুত্ব", "বিশ্বাস", "রাজা", "রাজপ্রাসাদ", "বাজারে", "খাবার", "ছোট্ট গ্রাম", "গ্রামের", "কৃষক", "মনে রাখবেন", "moral", "palace", "village", "bazaar").any { combined.contains(it) } ->
                    "BG_STORYBOOK_VILLAGE_WARM"
                listOf("৯৬", "খাতা", "হিসাব", "আমলনামা", "বাকি সেজদা", "হারানো সেজদা", "পরীক্ষা", "কাজা", "sujood grid", "notebook").any { combined.contains(it) } ->
                    "BG_STORY_NOTEBOOK_PARCHMENT_GRID"
                listOf("পাঁচ ওয়াক্ত", "৪৮", "রাকাত", "ফজর", "যোহর", "আসর", "এশা", "five waqt", "rakat").any { combined.contains(it) } ->
                    "BG_STORY_FIVE_WAQT_NIGHT"
                listOf("ইবলিশ", "শয়তান", "তওবা", "অনুতাপ", "আস্তাগফিরুল্লাহ", "অহংকার", "গুনাহ", "একটি সেজদা", "iblis", "taubah").any { combined.contains(it) } ->
                    "BG_STORY_SPOTLIGHT_REPENTANCE"
                listOf("দেশপ্রেম", "বই বনাম লাঠি", "প্রতিবেশী", "হিংসা", "কথোপকথন", "কাল্পনিক গল্প", "নৈতিক গল্প", "parable").any { combined.contains(it) } ->
                    "BG_STORY_MORAL_BAZAAR"
                listOf("আলহামদুলিল্লাহ", "শোকরিয়া", "সন্তুষ্টি", "সম্পদ", "কৃতজ্ঞতা", "জুতো", "দুঃখ", "হতাশা", "সূর্যোদয়", "নেয়ামত", "alhamdulillah", "gratitude").any { combined.contains(it) } ->
                    "BG_STORY_SUNRISE_GRATITUDE_VILLAGE"
                else -> "BG_STORY_MOSQUE_LANTERNS_DUSK"
            }
        }
        return when {
            style == AutoContentStyle.ROASTING_NEWS || roastSignals.any { combined.contains(it) } ->
                "BG_STORY_ROAST_STAGE"
            listOf("বাস নেই", "বাস স্ট্যান্ড", "বাসস্ট্যান্ড", "রাস্তা অবরোধ", "অবরোধ", "ব্যারিকেড", "অ্যাম্বুলেন্স", "দুর্ঘটনা", "দুর্ঘটনায়", "barricade", "bus stand", "no bus", "blocked road", "accident").any { combined.contains(it) } ->
                "BG_STORY_TRANSIT_BLOCKADE"
            listOf("শাটার", "দোকান বন্ধ", "বাজার বন্ধ", "ব্যবসা বন্ধ", "হরতাল", "ট্রাক আটকে", "তালাবদ্ধ", "shutter", "market closed", "lockdown").any { combined.contains(it) } ->
                "BG_STORY_MARKET_LOCKDOWN"
            listOf("শিক্ষা", "মোটিভেশন", "সফলতা", "সাফল্য", "পড়াশোনা", "ক্যারিয়ার", "পরীক্ষা", "টিপস", "অনুপ্রেরণা", "আইকিউ", "motivation", "education", "study", "success", "career").any { combined.contains(it) } ->
                "BG_STORY_EDU_MOTIVATION"
            listOf("যুদ্ধ", "ইতিহাস", "মুক্তিযুদ্ধ", "আর্কাইভ", "১৯৭১", "সংঘাত", "রণাঙ্গন", "সামরিক", "war", "history", "battle", "archive").any { combined.contains(it) } ->
                "BG_STORY_WAR_HISTORY"
            listOf("পেশা", "কর্মসংস্থান", "কর্মজীবী", "ফ্রিল্যান্সিং", "শ্রমিক", "কারিগর", "চাকরি", "profession", "career", "workplace", "worker").any { combined.contains(it) } ->
                "BG_STORY_PROFESSION_WORK"
            listOf("খাদ্য", "চাল", "ডাল", "রেশন", "পুষ্টি", "শস্য", "বাজারদর", "খাবার", "food", "rice", "grain", "ration").any { combined.contains(it) } ->
                "BG_STORY_FOOD_MARKET"
            listOf("পত্র", "চিঠি", "খাম", "আবেদনপত্র", "দরখাস্ত", "দলিল", "স্মারকলিপি", "প্রজ্ঞাপন", "গেজেট", "letter", "petition", "gazette", "envelope").any { combined.contains(it) } ->
                "BG_STORY_DOCUMENT_LETTER"
            listOf("বস্ত্র", "পোশাক", "কাপড়", "তাঁত", "শাড়ি", "পাঞ্জাবি", "জামদানি", "শীতবস্ত্র", "গার্মেন্টস", "clothing", "textile", "garment", "loom").any { combined.contains(it) } ->
                "BG_STORY_CLOTHING_TEXTILE"
            listOf("আবাসস্থান", "বাসস্থান", "গৃহায়ণ", "আশ্রয়", "আশ্রয়ণ", "বাড়িভাড়া", "বসতবাড়ি", "ফ্ল্যাট", "housing", "shelter", "apartment").any { combined.contains(it) } ->
                "BG_STORY_HOUSING_SHELTER"
            listOf("যানজট", "ট্রাফিক", "সিগন্যাল", "ফ্লাইওভার", "মেট্রোরেল", "টোল প্লাজা", "traffic", "gridlock", "commute").any { combined.contains(it) } ->
                "BG_STORY_TRAFFIC_METRO"
            listOf("জলবায়ু", "বায়ুদূষণ", "পরিবেশ", "প্লাস্টিক বর্জ্য", "তাপপ্রবাহ", "climate", "aqi", "pollution").any { combined.contains(it) } ->
                "BG_STORY_CLIMATE_EARTH"
            listOf("রেমিট্যান্স", "পাসপোর্ট", "ইমিগ্রেশন", "ভিসা", "বিমানবন্দর", "থার্ড টার্মিনাল", "remittance", "passport", "airport", "visa").any { combined.contains(it) } ->
                "BG_STORY_AIRPORT_TRANSIT"
            listOf("ওটিপি", "ফিশিং", "ডিপফেক", "অনলাইন প্রতারণা", "হ্যাকিং", "এমএলএম", "scam", "phishing", "deepfake", "fraud").any { combined.contains(it) } ->
                "BG_STORY_DIGITAL_FRAUD_LAB"
            listOf("গাজা", "ফিলিস্তিন", "ইসরায়েল", "ইসরায়েলি", "বিমান হামলা", "ক্ষেপণাস্ত্র", "gaza", "palestine", "airstrike", "missile").any { combined.contains(it) } ->
                "BG_DEF_NIGHT_INTERCEPT"
            listOf("শরণার্থী", "শরণার্থীশিবির", "বাস্তুচ্যুত", "উদ্ধারকর্মী", "refugee", "displaced", "humanitarian").any { combined.contains(it) } ->
                "BG_MAP_TACTICAL"
            listOf("নিহত", "প্রাণ হারিয়েছেন", "প্রাণহানি", "শহীদ", "শ্রদ্ধা", "স্মরণ", "memorial", "martyr", "casualty").any { combined.contains(it) } ->
                "BG_MEMORIAL_GOLD"
            listOf("বাস্কেটবল", "ফুটবল", "ক্রিকেট", "খেলোয়াড়", "অধিনায়ক", "অলিম্পিক", "ক্রীড়া", "ক্লাব", "sports", "basketball", "athlete", "olympic").any { combined.contains(it) } ->
                "BG_SPORTS_ARENA"
            listOf("থানা", "পুলিশ", "ভারপ্রাপ্ত", "ঘটনাস্থলে", "গ্রেপ্তার", "টহল", "police", "patrol", "station").any { combined.contains(it) } ->
                "BG_STORY_POLICE_PATROL"
            listOf("পুতুল", "খড়", "বেলকাঁটা", "কাফন", "ময়দা", "আটা", "লাল রং", "গোলাপ জল", "আগরবাতি", "আলামত", "doll", "evidence").any { combined.contains(it) } ->
                "BG_STORY_EVIDENCE_MACRO"
            listOf("প্রবাস", "সৌদি", "বিদেশ", "দশ বছর", "যাত্রা", "বিমান", "abroad", "saudi", "migration").any { combined.contains(it) } ->
                "BG_STORY_TRAVEL_ARC"
            listOf("মানচিত্র", "ম্যাপ", "উপজেলা", "জেলা", "সীমান্ত", "গাজীপুর", "শ্রীপুর", "বান্দরবান", "রুমা", "map", "district", "border").any { combined.contains(it) } ->
                "BG_STORY_SCHEMATIC_MAP"
            listOf("বাসিন্দা", "নাগরিক", "ফোরাম", "জনতা", "উদঘাটন", "প্রতিবাদ", "crowd", "forum", "resident").any { combined.contains(it) } ->
                "BG_STORY_CROWD_INQUIRY"
            listOf("খতিয়ে", "জড়িত", "পেছনে কারা", "তদন্ত", "অনুসন্ধান", "রহস্যজনক", "সার্চলাইট", "ওয়াচটাওয়ার", "ড্রোন", "searchlight", "investigat").any { combined.contains(it) } ->
                "BG_NEWS_TAC_NIGHT_WATCH"
            listOf("হাসপাতাল", "ইসিজি", "সুস্থতা", "আইসিইউ", "চিকিৎসাধীন", "রোগী", "hospital", "ecg", "recovery").any { combined.contains(it) } ->
                "BG_NEWS_TAC_HOSPITAL_PULSE"
            listOf("আটক", "গ্রেপ্তার", "আসামি", "জঙ্গি", "শিকড় উপড়ে", "গুলিবিদ্ধ", "ডাকাতি", "সন্ত্রাসী", "খুনাখুনি", "অপহরণ").any { combined.contains(it) } ->
                "BG_NEWS_TAC_CRIMSON_SPOTLIGHT"
            listOf("মানচিত্র", "ম্যাপ", "রাঙ্গামাটি", "বিলাইছড়ি", "বান্দরবান", "সীমান্ত", "এক ইঞ্চি মাটি", "রাডার").any { combined.contains(it) } ->
                "BG_NEWS_TAC_BD_MAP_DARK"
            listOf("সকাল", "সকালে", "রোববার", "ভোর", "morning", "sunrise", "witness").any { combined.contains(it) } ->
                "BG_STORY_VILLAGE_MORNING"
            else -> "BG_STORY_VILLAGE_DUSK"
        }
    }

    private fun extractSpeakerAndRole(sentence: String): Pair<String, String>? {
        val verbs = listOf("জানিয়েছেন", "জানিয়েছেন", "বলেছেন", "জানান", "উল্লেখ করে", "দাবি করেছেন", "দাবি জানিয়েছেন")
        val verbIdx = verbs.mapNotNull { v ->
            val idx = sentence.indexOf(v)
            if (idx > 4) idx else null
        }.minOrNull() ?: return null

        val prefix = sentence.substring(0, verbIdx).trim()
        val words = prefix.split(Regex("""\s+""")).filter { it.isNotBlank() }
        if (words.size < 2) return null

        val filtered = words.dropLastWhile { it in setOf("তিনি", "ওই", "ব্যক্তি", "ঘটনাটিকে", "ভীতিকর", "নিয়ে") }
        if (filtered.size < 2) return null

        val name = filtered.takeLast(2).joinToString(" ").trim(',', '।', ' ')
        if (name.length < 4) return null
        val roleWords = filtered.dropLast(2).takeLast(5).joinToString(" ").trim(',', '।', ' ')
        return name to roleWords
    }

    internal fun extractSpeakerNameHint(sentence: String): String? = extractSpeakerAndRole(sentence)?.first

    private fun extractQuoteStatement(sentence: String): String? {
        val markers = listOf("জানিয়েছেন", "জানিয়েছেন", "বলেছেন", "দেখেন")
        val found = markers.firstOrNull { sentence.contains(it) } ?: return null
        val tail = sentence.substringAfter(found).trim(',', ' ', '।', ':')
        return if (tail.length >= 10) tail.take(48) else null
    }

    private fun styleSubtextTag(style: AutoContentStyle, category: StickerCategory): String = when (style) {
        AutoContentStyle.STORYBOOK_2D -> "গল্পের আসর • STORY 2D"
        AutoContentStyle.ISLAMIC_MORAL_STORY -> "ইসলামিক গল্প"
        AutoContentStyle.FACT_EXPLAINER_2D -> "01  ফ্যাক্ট বিশ্লেষণ"
        AutoContentStyle.POLITICAL_EXPLAINER_2D -> "আজকের প্রসঙ্গ"
        AutoContentStyle.POLITICS_DIPLOMACY -> "রাজনীতি ও কূটনীতি"
        AutoContentStyle.DEFENSE_GEO_2D -> "DEFENSE • AIRSPACE OPS"
        AutoContentStyle.ELI5_EXPLAINER_2D -> "সহজ ভাষায় ELI5"
        AutoContentStyle.ROASTING_NEWS -> "ROAST DESK • HOT TAKE"
        AutoContentStyle.FUNNY_MEME -> "FUNNY & MEME CUT"
        AutoContentStyle.SPORTS -> "খেলাধুলা • SPORTS REEL"
        AutoContentStyle.MOTIVATIONAL -> "অনুপ্রেরণা • MINDSET"
        AutoContentStyle.BUSINESS -> "অর্থনীতি ও ব্যবসা"
        AutoContentStyle.ECONOMY_TECH -> "অর্থনীতি ও প্রযুক্তি"
        AutoContentStyle.ACCIDENT_CRIME -> "জরুরি সতর্কতা ও তদন্ত"
        AutoContentStyle.ACCIDENT_DISASTER -> "দুর্ঘটনা ও উদ্ধার"
        AutoContentStyle.CRIME_INVESTIGATION -> "অপরাধ ও ফরেনসিক"
        AutoContentStyle.WAR_CONFLICT -> "যুদ্ধ ও কূটনীতি"
        AutoContentStyle.EDUCATION -> "শিক্ষা ও বিজ্ঞান ব্যাখ্যা"
        AutoContentStyle.INFORMATIVE -> "EXPLAINER • FACT FILE"
        AutoContentStyle.SOCIAL_LIFESTYLE -> "SOCIETY • BASIC NEEDS"
        AutoContentStyle.DOCUMENTARY -> "DOC ARCHIVE • ${categoryCardSubtext(category)}"
        else -> categoryCardSubtext(category)
    }

    private fun pickMotionCardStyle(
        category: StickerCategory,
        idx: Int,
        lastStyle: MotionCardStyle?,
        cycle: List<MotionCardStyle>,
        contentStyle: AutoContentStyle = AutoContentStyle.BREAKING_NEWS
    ): MotionCardStyle {
        val preferred = when {
            contentStyle == AutoContentStyle.STORYBOOK_2D ||
                contentStyle == AutoContentStyle.ISLAMIC_MORAL_STORY -> MotionCardStyle.CREAM_STORY_CARD
            contentStyle == AutoContentStyle.FACT_EXPLAINER_2D -> MotionCardStyle.FACT_HUD_CARD
            contentStyle == AutoContentStyle.POLITICAL_EXPLAINER_2D || contentStyle == AutoContentStyle.POLITICS_DIPLOMACY -> MotionCardStyle.POLITICAL_EDITORIAL_CARD
            contentStyle == AutoContentStyle.DEFENSE_GEO_2D || contentStyle == AutoContentStyle.WAR_CONFLICT -> MotionCardStyle.DEFENSE_RADAR_HUD
            contentStyle == AutoContentStyle.ELI5_EXPLAINER_2D -> MotionCardStyle.ELI5_CLEAN_VECTOR
            contentStyle == AutoContentStyle.ROASTING_NEWS && idx % 2 == 0 -> MotionCardStyle.ROAST_MEME_CARD
            contentStyle == AutoContentStyle.FUNNY_MEME && idx % 2 == 0 -> MotionCardStyle.COMIC_POP_CARD
            contentStyle == AutoContentStyle.SPORTS && idx % 2 == 0 -> MotionCardStyle.CYBER_KINETIC_CARD
            contentStyle == AutoContentStyle.MOTIVATIONAL && idx % 2 == 0 -> MotionCardStyle.LUXURY_GOLD_CARD
            (contentStyle == AutoContentStyle.BUSINESS || contentStyle == AutoContentStyle.ECONOMY_TECH) && idx % 2 == 0 -> MotionCardStyle.FACT_HUD_CARD
            (contentStyle == AutoContentStyle.ACCIDENT_CRIME || contentStyle == AutoContentStyle.ACCIDENT_DISASTER || contentStyle == AutoContentStyle.CRIME_INVESTIGATION) && idx % 2 == 0 -> MotionCardStyle.TACTICAL_HUD_CARD
            contentStyle == AutoContentStyle.EDUCATION && idx % 2 == 0 -> MotionCardStyle.DOC_EDITORIAL_CLEAN
            contentStyle == AutoContentStyle.INFORMATIVE && idx % 2 == 0 -> MotionCardStyle.CYBER_KINETIC_CARD
            contentStyle == AutoContentStyle.SOCIAL_LIFESTYLE && idx % 2 == 0 -> MotionCardStyle.DOC_EDITORIAL_CLEAN
            contentStyle == AutoContentStyle.DOCUMENTARY && idx % 2 == 0 -> MotionCardStyle.DOC_EDITORIAL_CLEAN
            contentStyle == AutoContentStyle.DOCUMENTARY -> MotionCardStyle.DOC_CHRONICLE_CARD
            category == StickerCategory.ELI5_EXPLAINER_2D -> MotionCardStyle.ELI5_CLEAN_VECTOR
            category == StickerCategory.DEFENSE_AVIATION_2D -> MotionCardStyle.DEFENSE_RADAR_HUD
            category == StickerCategory.MILITARY_BORDER || category == StickerCategory.FORCES_DEFENSE || category == StickerCategory.WAR_FIGHT ->
                MotionCardStyle.TACTICAL_HUD_CARD
            category == StickerCategory.CRIME_CONFLICT || category == StickerCategory.ALERT_SOCIAL || category == StickerCategory.GOV_CARD ->
                MotionCardStyle.EDITORIAL_FRAME
            category == StickerCategory.TECH_MONEY || category == StickerCategory.BUSINESS_CORP || category == StickerCategory.ENERGY_INDUSTRY ->
                MotionCardStyle.CYBER_KINETIC_CARD
            else -> cycle[idx % cycle.size]
        }
        return if (preferred != lastStyle ||
            contentStyle == AutoContentStyle.POLITICAL_EXPLAINER_2D ||
            contentStyle == AutoContentStyle.ELI5_EXPLAINER_2D
        ) {
            preferred
        } else {
            cycle.firstOrNull { it != lastStyle && cycle.indexOf(it) >= (idx % cycle.size) }
                ?: cycle.firstOrNull { it != lastStyle }
                ?: preferred
        }
    }

    private fun categoryCardSubtext(category: StickerCategory): String = when (category) {
        StickerCategory.MILITARY_BORDER, StickerCategory.FORCES_DEFENSE -> "DEFENSE & BORDER"
        StickerCategory.DEFENSE_AVIATION_2D -> "AIRSPACE & DEFENSE"
        StickerCategory.ELI5_EXPLAINER_2D -> "সহজ ভাষায় ELI5"
        StickerCategory.WAR_FIGHT -> "CONFLICT REPORT"
        StickerCategory.CRIME_CONFLICT -> "CRIME & SECURITY"
        StickerCategory.HEALTH_RESCUE -> "MEDICAL & RESCUE"
        StickerCategory.FAMILY_LIFE -> "HUMAN STORY"
        StickerCategory.GOV_CARD -> "GOVERNMENT & LAW"
        StickerCategory.ENERGY_INDUSTRY -> "POWER & INDUSTRY"
        StickerCategory.BUSINESS_CORP -> "ECONOMY & TRADE"
        StickerCategory.TECH_MONEY -> "TECH & DATA"
        StickerCategory.ISLAMIC_CULTURE -> "CULTURE & FAITH"
        StickerCategory.STORYBOOK_2D -> "গল্প ও রূপকথা ২ডি"
        StickerCategory.MORAL_STORY_2D -> "ইসলামিক ও নৈতিক গল্প"
        StickerCategory.FACT_EXPLAINER_2D -> "ফ্যাক্ট এক্সপ্লেইনার ২ডি"
        StickerCategory.POLITICAL_EXPLAINER_2D -> "নিউজ রাজনীতি"
        StickerCategory.FLAT_VECTOR_2D -> "ফ্ল্যাট ভেক্টর ২ডি"
        StickerCategory.ADVANCED_2D -> "অ্যাডভান্স অ্যানিমেশন ২ডি"
        StickerCategory.SVG_VECTOR -> "SVG ২ডি দৃশ্য"
        StickerCategory.SOFT_EXPLAINER_2D -> "সফট এক্সপ্লেইনার ২ডি"
        StickerCategory.CIVIC_LAW_SECURITY -> "আইন ও নাগরিক নিরাপত্তা"
        StickerCategory.WORLD_GEO_DIPLOMACY -> "বিশ্ব ভূরাজনীতি ও কূটনীতি"
        StickerCategory.BD_MAP_ADMIN_NEWS -> "বাংলাদেশ ৬৪ জেলা ও প্রশাসন"
        StickerCategory.DOC_A_TO_Z -> "ডকুমেন্টারি A-Z"
        StickerCategory.ECON_SOCIETY_FOOD -> "অর্থনীতি, সমাজ ও খাদ্য"
        StickerCategory.RIVER_BOAT, StickerCategory.WATER_SKY -> "RIVER & WEATHER"
        StickerCategory.AIR_SKY -> "AVIATION & SKY"
        StickerCategory.CITY_ROAD -> "URBAN & TRANSIT"
        StickerCategory.HOUSE_NATURE, StickerCategory.ANIMALS -> "NATURE & REGION"
        StickerCategory.TIME_EVENT -> "TIMELINE & HISTORY"
        else -> "NEWS VISUAL CARD"
    }

    private fun inferBeatSfxKind(
        kind: AnimatedStickerKind,
        isNegated: Boolean,
        isFirstBeat: Boolean,
        beatText: String = ""
    ): AutoSfxKind {
        // Strict Context-Matching Rule (Section 17A): Never play upbeat/comic/pop SFX on mourning, casualty, or humanitarian grief scenes.
        if (AudioMixEncoder.isSolemnLabel(beatText) ||
            kind == AnimatedStickerKind.CASUALTY_TRIBUTE ||
            kind == AnimatedStickerKind.MEMORIAL_STARS ||
            kind == AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE ||
            kind == AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES
        ) {
            return AutoSfxKind.NONE
        }
        if (isNegated ||
            kind == AnimatedStickerKind.STAMP_REJECT_X ||
            kind == AnimatedStickerKind.STORY_SOURCE_STAMP_STACK ||
            kind == AnimatedStickerKind.STORY_SHUTTER_CLOSED_LOCK
        ) {
            return AutoSfxKind.STAMP_THUD
        }
        if (kind == AnimatedStickerKind.PROS_COMPARISON_ROW) {
            return AutoSfxKind.ALERT_BUZZ
        }
        if (isFirstBeat) {
            return if (kind.category == StickerCategory.WAR_FIGHT ||
                kind.category == StickerCategory.CRIME_CONFLICT ||
                kind.category == StickerCategory.MILITARY_BORDER
            ) {
                AutoSfxKind.TENSION_PULSE
            } else {
                AutoSfxKind.IMPACT_BOOM
            }
        }
        return when (kind) {
            AnimatedStickerKind.STORY_BANK_MONEY_FLOW,
            AnimatedStickerKind.MONEY_COIN,
            AnimatedStickerKind.COIN_STACK_GROW,
            AnimatedStickerKind.FLAT_WALLET_COINS -> AutoSfxKind.MONEY_COUNT

            AnimatedStickerKind.STORY_MAP_MULTI_PIN,
            AnimatedStickerKind.STORY_GEO_WAR_BRIEFING,
            AnimatedStickerKind.MAP_PIN_ROUTE,
            AnimatedStickerKind.ADV_GEO_PIN_RADAR,
            AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
            AnimatedStickerKind.DEF_SONAR_PING_WAVE -> AutoSfxKind.RADAR_PING

            AnimatedStickerKind.STORY_TIMELINE_CLOCK_SPARK,
            AnimatedStickerKind.TIME_MACHINE,
            AnimatedStickerKind.HOURGLASS_SAND,
            AnimatedStickerKind.STOPWATCH_CHRONO,
            AnimatedStickerKind.SVG_TIMELINE_CLOCK -> AutoSfxKind.CLOCK_TICK

            AnimatedStickerKind.STORY_SUMMIT_DELEGATES,
            AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP,
            AnimatedStickerKind.DOCUMENT_GAZETTE,
            AnimatedStickerKind.LETTER_NEWSPAPER_SEAL -> AutoSfxKind.PAPER_SLIDE

            AnimatedStickerKind.STORY_ROAD_BARRICADE_BUS,
            AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE,
            AnimatedStickerKind.STORY_CRIME_CLASH_ALERT -> AutoSfxKind.TENSION_PULSE
            AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT,
            AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY -> AutoSfxKind.TECH_CHIME
            AnimatedStickerKind.STORY_COMIC_CLASH_BUBBLE -> AutoSfxKind.LAUGH_BOING

            AnimatedStickerKind.EXPLOSION,
            AnimatedStickerKind.MISSILE_ROCKET,
            AnimatedStickerKind.AMBUSH_RADAR,
            AnimatedStickerKind.ROCKET_SPACE,
            AnimatedStickerKind.EARTHQUAKE,
            AnimatedStickerKind.SPLIT_BORDER_FACEOFF,
            AnimatedStickerKind.NEWS_CLIPPING_3D,
            AnimatedStickerKind.MEGA_TEXT_SLAM,
            AnimatedStickerKind.SPOTLIGHT_TROPHY,
            AnimatedStickerKind.MEGAPHONE_BLAST_WAVES,
            AnimatedStickerKind.ROCKET_ORBIT_LOOP,
            AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM,
            AnimatedStickerKind.CINEMA_CLAPPER_SLATE,
            AnimatedStickerKind.GOLD_CROWN_VIP,
            AnimatedStickerKind.STARBURST_CALLOUT -> AutoSfxKind.IMPACT_BOOM

            AnimatedStickerKind.GRID_MATRIX_COUNTER,
            AnimatedStickerKind.STEP_NUMBER_BADGE,
            AnimatedStickerKind.COUNTDOWN_TIMER,
            AnimatedStickerKind.CHART_UP,
            AnimatedStickerKind.PRICE_DROP_CHART,
            AnimatedStickerKind.PIE_STATS_CHART,
            AnimatedStickerKind.BROWSER_SEARCH_BAR,
            AnimatedStickerKind.INFO_STAMP_TABLE,
            AnimatedStickerKind.SECURITY_GAUGE_DOME,
            AnimatedStickerKind.NUMBER_STAT_POP,
            AnimatedStickerKind.BRAIN_GENIUS_GLOW,
            AnimatedStickerKind.LOADING_PROGRESS_BAR,
            AnimatedStickerKind.STOPWATCH_CHRONO,
            AnimatedStickerKind.COIN_STACK_GROW,
            AnimatedStickerKind.WAVE_EQUALIZER_3D,
            AnimatedStickerKind.DNA_HELIX_SCIENCE,
            AnimatedStickerKind.TIMELINE_MILESTONE_ARC,
            AnimatedStickerKind.WEATHER_RADAR_DOPPLER,
            AnimatedStickerKind.EVIDENCE_POINTER_SCENE -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.ORBIT_SATELLITE_BEAM,
            AnimatedStickerKind.SERVER_RACK_STREAM,
            AnimatedStickerKind.QR_SCAN_CARD,
            AnimatedStickerKind.FILE_TRANSFER_LINK,
            AnimatedStickerKind.VERIFY_APPROVAL_STAMP,
            AnimatedStickerKind.TECH_CHIP,
            AnimatedStickerKind.AI_ROBOT,
            AnimatedStickerKind.ML_NEURAL_NET,
            AnimatedStickerKind.MAGNIFY_INSPECT,
            AnimatedStickerKind.BORDER_COUNTRY_MAP,
            AnimatedStickerKind.NEON_RING_PULSE,
            AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW,
            AnimatedStickerKind.SOCIAL_SHARE_NETWORK,
            AnimatedStickerKind.BREAKING_TICKER_CUBE,
            AnimatedStickerKind.MAGIC_SPARKLE_STAR,
            AnimatedStickerKind.HOLO_GLOBE_WIRE,
            AnimatedStickerKind.CYBER_LOCK_VAULT,
            AnimatedStickerKind.CRYPTO_DIAMOND_GEM,
            AnimatedStickerKind.MEDAL_RIBBON_HONOR,
            AnimatedStickerKind.AUDIO_VINYL_SPIN,
            AnimatedStickerKind.MIGRATION_TRAVEL_ARC -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.WORK_TOOLS_PROFESSION,
            AnimatedStickerKind.FOOD_BASKET_RICE -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.LETTER_NEWSPAPER_SEAL,
            AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT,
            AnimatedStickerKind.HOUSING_HOME_BLUEPRINT,
            AnimatedStickerKind.CLIMATE_ENVIRONMENT,
            AnimatedStickerKind.PASSPORT_REMITTANCE,
            AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC,
            AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.TRAFFIC_CONGESTION_JAM,
            AnimatedStickerKind.SCAM_CYBER_AWARENESS,
            AnimatedStickerKind.ROAST_MIC_SPOTLIGHT,
            AnimatedStickerKind.BREAKING_SIREN,
            AnimatedStickerKind.FIGHT_CLASH,
            AnimatedStickerKind.ACCIDENT_CRASH,
            AnimatedStickerKind.KNIFE_DAGGER,
            AnimatedStickerKind.PUNCH_BRAWL,
            AnimatedStickerKind.URGENT_QUESTION_BANNER,
            AnimatedStickerKind.DRONE_BORDER_FLEET,
            AnimatedStickerKind.DEFENSE_SWEEP_RADAR,
            AnimatedStickerKind.ROAST_FIRE_MIC,
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            AnimatedStickerKind.CAP_LIE_DETECTOR,
            AnimatedStickerKind.BROKEN_HEART_DRAMA,
            AnimatedStickerKind.SUBSCRIBE_BELL_SWING,
            AnimatedStickerKind.MAGNET_VIRAL_PULL,
            AnimatedStickerKind.LIVE_STREAM_PULSE,
            AnimatedStickerKind.PODCAST_STUDIO_MIC -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER,
            AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            AnimatedStickerKind.MORAL_EXAM_CHECK_CARD -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.HADITH_BOOK_CARD,
            AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM,
            AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.MORAL_CHARACTER_WALK,
            AnimatedStickerKind.MORAL_VILLAGE_DIALOGUE,
            AnimatedStickerKind.MORAL_SPLIT_CONTRAST_CARD,
            AnimatedStickerKind.CULTURE_HERITAGE_FEST,
            AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY -> AutoSfxKind.POP_BUBBLE

            AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID,
            AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT,
            AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD,
            AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER,
            AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE,
            AnimatedStickerKind.POL_TWO_PATH_V_FORK -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK,
            AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR,
            AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN,
            AnimatedStickerKind.POL_DIPLOMACY_PLANE_SHIP,
            AnimatedStickerKind.POL_UNITY_LINEUP_BANNER,
            AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH,
            AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL,
            AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP,
            AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN,
            AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES,
            AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK,
            AnimatedStickerKind.POL_BORDER_DRONE_FACEOFF,
            AnimatedStickerKind.POL_ELECTION_FACTION_STANDOFF,
            AnimatedStickerKind.POL_BORDER_GATE_BLOCKED -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.POL_HISTORY_3CARDS_STAMP,
            AnimatedStickerKind.POL_TIGER_ROAR_VICTORY,
            AnimatedStickerKind.DEF_AIR_DEFENSE_BATTERY,
            AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC -> AutoSfxKind.IMPACT_BOOM

            AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
            AnimatedStickerKind.DEF_CYBER_SHIELD_DOME,
            AnimatedStickerKind.DEF_SATELLITE_TRACK_ORBIT,
            AnimatedStickerKind.DEF_TACTICAL_BRIEF_MAP -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.DEF_SONAR_PING_WAVE,
            AnimatedStickerKind.DEF_BORDER_CHECKPOST_GATE -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT,
            AnimatedStickerKind.DEF_NAVAL_FRIGATE_PATROL,
            AnimatedStickerKind.DEF_HELI_RESCUE_HOVER,
            AnimatedStickerKind.DEF_FLAG_HONOR_SALUTE -> AutoSfxKind.WHOOSH_SWIPE

            AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS,
            AnimatedStickerKind.ELI5_BORDER_DOGFIGHT -> AutoSfxKind.IMPACT_BOOM

            AnimatedStickerKind.ELI5_CHECKLIST_QUESTION,
            AnimatedStickerKind.ELI5_CINEMA_VS_REALITY -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL,
            AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.ELI5_FENCE_SIGNPOST,
            AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION,
            AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED,
            AnimatedStickerKind.FLAT_MEGAPHONE_STAGE,
            AnimatedStickerKind.ADV_RISK_MATRIX_GRID,
            AnimatedStickerKind.ADV_ALERT_BROADCAST_HUB -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.FLAT_ROCKET_LAUNCH_2D,
            AnimatedStickerKind.ADV_CAUSE_EFFECT_DOMINO -> AutoSfxKind.IMPACT_BOOM

            AnimatedStickerKind.FLAT_SCALES_BALANCE,
            AnimatedStickerKind.FLAT_CALENDAR_PLANNER,
            AnimatedStickerKind.FLAT_WALLET_COINS,
            AnimatedStickerKind.FLAT_HOURGLASS_FLOW,
            AnimatedStickerKind.ADV_FUNNEL_CONVERSION,
            AnimatedStickerKind.ADV_FLOWCHART_DECISION,
            AnimatedStickerKind.ADV_KPI_SPEEDOMETER,
            AnimatedStickerKind.ADV_VENN_OVERLAP_2D,
            AnimatedStickerKind.ADV_BAR_RACE_COMPARE,
            AnimatedStickerKind.ADV_PIPELINE_STAGES,
            AnimatedStickerKind.ADV_PYRAMID_HIERARCHY,
            AnimatedStickerKind.ADV_TIMELINE_MILESTONES_4 -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.FLAT_IDEA_BULB,
            AnimatedStickerKind.FLAT_BOOK_QUILL,
            AnimatedStickerKind.FLAT_COMPASS_ROUTE,
            AnimatedStickerKind.FLAT_FACTORY_GEAR,
            AnimatedStickerKind.FLAT_SOLAR_TURBINE,
            AnimatedStickerKind.FLAT_MICROSCOPE_CELL,
            AnimatedStickerKind.FLAT_SHIELD_PADLOCK,
            AnimatedStickerKind.FLAT_SATELLITE_DISH,
            AnimatedStickerKind.ADV_GEO_PIN_RADAR,
            AnimatedStickerKind.ADV_SUPPLY_CHAIN_NODES,
            AnimatedStickerKind.ADV_AI_CORE_SYNAPSE -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.FLAT_BRIDGE_TRAIN,
            AnimatedStickerKind.FLAT_GLOBE_TRADE_ARC,
            AnimatedStickerKind.ADV_PERSONA_QUOTE_SPLIT,
            AnimatedStickerKind.ADV_BEFORE_AFTER_SLIDER,
            AnimatedStickerKind.SVG_FIGHTER_AIRSPACE,
            AnimatedStickerKind.SVG_ATHLETE_SPORTS,
            AnimatedStickerKind.SVG_CARGO_TRANSIT -> AutoSfxKind.WHOOSH_SWIPE

            AnimatedStickerKind.SVG_FINANCE_CHART,
            AnimatedStickerKind.SVG_TIMELINE_CLOCK,
            AnimatedStickerKind.SVG_PEOPLE_CROWD,
            AnimatedStickerKind.STAT_QUADRANT_2X2,
            AnimatedStickerKind.CALENDAR_DATE_SPAN -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.SVG_GLOBE_GEO,
            AnimatedStickerKind.SVG_PARLIAMENT_CIVIC,
            AnimatedStickerKind.SVG_MEDICAL_AID,
            AnimatedStickerKind.SVG_AI_BRAIN_NET,
            AnimatedStickerKind.SVG_FACTORY_POWER,
            AnimatedStickerKind.SVG_EDUCATION_BOOK,
            AnimatedStickerKind.SVG_CLIMATE_NATURE,
            AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE,
            AnimatedStickerKind.DIPLOMACY_MULTI_FLAG -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.SHIP_GEAR_SCHOLAR -> AutoSfxKind.WHOOSH_SWIPE

            AnimatedStickerKind.SVG_CRISIS_SHIELD,
            AnimatedStickerKind.SVG_NEWS_MIC_PRESS -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.LAUGH_LOL_BURST,
            AnimatedStickerKind.MEME_SHOCK_EYES,
            AnimatedStickerKind.COMIC_POP_TEXT,
            AnimatedStickerKind.REACTION_EMOJI -> AutoSfxKind.LAUGH_BOING

            AnimatedStickerKind.ROAST_FIRE_MIC,
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            AnimatedStickerKind.CAP_LIE_DETECTOR,
            AnimatedStickerKind.ROAST_MIC_SPOTLIGHT,
            AnimatedStickerKind.SARCASM_EYEROLL -> AutoSfxKind.RECORD_SCRATCH

            AnimatedStickerKind.MOSQUE_ISLAMIC,
            AnimatedStickerKind.CRESCENT_RAMADAN,
            AnimatedStickerKind.HUZUR_SCHOLAR -> AutoSfxKind.ISLAMIC_CHIME

            AnimatedStickerKind.NEWS_PRESENTER,
            AnimatedStickerKind.MICROPHONE,
            AnimatedStickerKind.ANNOUNCEMENT_HORN -> AutoSfxKind.NEWS_STINGER

            AnimatedStickerKind.VECTOR_MORPH_SHAPE,
            AnimatedStickerKind.PEN_MOTION_PATH -> AutoSfxKind.VIRAL_RISER

            AnimatedStickerKind.NEWS_BORDER_CLASH_BUNKER,
            AnimatedStickerKind.NEWS_KIDNAPPING_RESCUE_ALERT,
            AnimatedStickerKind.NEWS_ROBBERY_TERROR_CRIME -> AutoSfxKind.TENSION_PULSE

            AnimatedStickerKind.NEWS_MAP_ATTACK_ROUTE,
            AnimatedStickerKind.NEWS_RADAR_PIN_CLUSTER -> AutoSfxKind.RADAR_PING

            AnimatedStickerKind.NEWS_MAP_HELI_EVAC,
            AnimatedStickerKind.NEWS_NIGHT_DRONE_SEARCHLIGHT -> AutoSfxKind.WHOOSH_SWIPE

            AnimatedStickerKind.NEWS_MAP_RULER_NO_COMPROMISE,
            AnimatedStickerKind.NEWS_UNDERGROUND_ROOT_UPROOT -> AutoSfxKind.IMPACT_BOOM

            AnimatedStickerKind.NEWS_NUMBERED_SUSPECT_LINEUP,
            AnimatedStickerKind.NEWS_HOSPITAL_ECG_RECOVERY,
            AnimatedStickerKind.NEWS_FOOD_CRISIS_INSPECTION -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.NEWS_CHILD_PROTECTION_ABUSE,
            AnimatedStickerKind.NEWS_WOUNDED_TARGET_HUD -> AutoSfxKind.ALERT_BUZZ

            AnimatedStickerKind.SOFT_DECISION_BALANCE_CARD,
            AnimatedStickerKind.SOFT_SOCIETY_COMMUNITY_CIRCLE,
            AnimatedStickerKind.SOFT_DIPLOMACY_GLOBE_ARCS,
            AnimatedStickerKind.SOFT_TECH_SHIELD_VAULT,
            AnimatedStickerKind.SOFT_NATURE_CLIMATE_LEAF -> AutoSfxKind.TECH_CHIME

            AnimatedStickerKind.SOFT_TIMELINE_CHAPTER_FLOW,
            AnimatedStickerKind.SOFT_ECONOMY_BASKET_TREND -> AutoSfxKind.DATA_TICK

            AnimatedStickerKind.SOFT_COURTHOUSE_VERDICT_PILLAR -> AutoSfxKind.STAMP_THUD

            else -> AutoSfxKind.POP_BUBBLE
        }
    }

    private fun inferSvgKindForBeat(
        beatText: String,
        parentText: String,
        intent: BeatSemanticIntent
    ): AnimatedStickerKind {
        val combined = foldBnText("$beatText $parentText")
        return when {
            listOf("বিমান", "যুদ্ধবিমান", "হামলা", "ড্রোন", "আকাশ", "ক্ষেপণাস্ত্র", "jet", "air", "ufo", "missile").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_FIGHTER_AIRSPACE
            listOf("খেলা", "বাস্কেটবল", "ক্রিকেট", "ফুটবল", "অলিম্পিক", "খেলোয়াড়", "অধিনায়ক", "ক্রীড়া", "sport", "athlete").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_ATHLETE_SPORTS
            listOf("বিস্ফোরণ", "সংঘর্ষ", "সতর্ক", "হুমকি", "নিরাপত্তা", "আগুন", "explosion", "crisis", "threat", "risk").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_CRISIS_SHIELD
            listOf("আহত", "হাসপাতাল", "চিকিৎসা", "স্বাস্থ্য", "অ্যাম্বুলেন্স", "উদ্ধার", "উদ্ধারকর্মী", "medical", "rescue", "injured").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_MEDICAL_AID
            listOf("নিহত", "প্রাণহানি", "প্রাণ হারিয়েছেন", "শোক", "মৃত্যু", "শহীদ", "memorial", "tribute", "killed", "died").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_MEMORIAL_TRIBUTE
            listOf("মানুষ", "জনতা", "সদস্য", "নাগরিক", "শরণার্থী", "শিশু", "বাসিন্দা", "জন", "crowd", "people", "member").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_PEOPLE_CROWD
            listOf("কারখানা", "বিদ্যুৎ", "গ্যাস", "শিল্প", "বিস্ফোরক", "উৎপাদন", "factory", "plant", "power", "industry").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_FACTORY_POWER
            listOf("অর্থনীতি", "বাজেট", "কোটি", "টাকা", "ডলার", "শতাংশ", "প্রবৃদ্ধি", "বাজার", "chart", "finance", "economy").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_FINANCE_CHART
            listOf("সরকার", "মন্ত্রণালয়", "প্রতিরক্ষামন্ত্রী", "সংসদ", "আইন", "নির্বাচন", "রাজনীতি", "parliament", "ministry", "gov").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_PARLIAMENT_CIVIC
            listOf("সংবাদ", "বক্তব্য", "ব্রিফিং", "জানিয়েছেন", "বলেছেন", "প্রেস", "মিডিয়া", "news", "press", "mic").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_NEWS_MIC_PRESS
            listOf("এআই", "প্রযুক্তি", "কম্পিউটার", "সাইবার", "ইন্টারনেট", "ডিজিটাল", "ai", "tech", "cyber").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_AI_BRAIN_NET
            listOf("শিক্ষা", "স্কুল", "কলেজ", "বিশ্ববিদ্যালয়", "বই", "পরীক্ষা", "ছাত্র", "education", "school", "book").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_EDUCATION_BOOK
            listOf("জাহাজ", "বন্দর", "রেল", "ট্রেন", "সড়ক", "পরিবহন", "আমদানি", "রপ্তানি", "cargo", "ship", "port").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_CARGO_TRANSIT
            listOf("বন্যা", "জলবায়ু", "নদী", "পানি", "ঝড়", "পরিবেশ", "গাছ", "climate", "flood", "nature").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.SVG_CLIMATE_NATURE
            listOf("সাল", "বছর", "ইতিহাস", "সময়", "দশক", "শনিবার", "ভোর", "রাত", "timeline", "year", "history").any { combined.contains(foldBnText(it)) } ||
                intent == BeatSemanticIntent.TIMELINE_EVOLUTION ->
                AnimatedStickerKind.SVG_TIMELINE_CLOCK
            else -> AnimatedStickerKind.SVG_GLOBE_GEO
        }
    }

    private fun inferFlatVectorFallbackKind(
        beatText: String,
        intent: BeatSemanticIntent,
        idx: Int
    ): AnimatedStickerKind {
        val combined = foldBnText(beatText)
        when {
            listOf("ব্যাংক", "সুদ", "মানিব্যাগ", "টাকার প্রবাহ", "কিস্তি", "গ্রাহক", "bank", "wallet", "deposit").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_BANK_MONEY_FLOW
            listOf("তথ্যসূত্র", "বাংলাফ্যাক্ট", "ফ্যাক্টচেক", "যাচাই", "নিশ্চিত", "সিলমোহর", "গুজব", "fact check", "verified", "stamp").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_SOURCE_STAMP_STACK
            listOf("দোকান বন্ধ", "বাজার বন্ধ", "শাটার", "তালাবদ্ধ", "কারখানা বন্ধ", "ধর্মঘট", "হরতাল", "shutter", "closed", "lockdown").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_SHUTTER_CLOSED_LOCK
            listOf("সড়ক অবরোধ", "রাস্তা বন্ধ", "ব্যারিকেড", "বাস বন্ধ", "অ্যাম্বুলেন্স", "যানজট", "barricade", "roadblock", "ambulance").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_ROAD_BARRICADE_BUS
            listOf("শীর্ষ বৈঠক", "কূটনীতি", "দ্বিপাক্ষিক", "সংসদ", "প্রতিনিধি", "সম্মেলন", "summit", "parliament", "delegates").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_SUMMIT_DELEGATES
            listOf("ধস্তাধস্তি", "হৈচৈ", "তর্কাতর্কি", "রোস্ট", "হাস্যকর", "কমিক", "roast", "comic", "scuffle", "meme").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_COMIC_CLASH_BUBBLE
            listOf("সময়ের সাথে", "তীব্রতা", "ঊর্ধ্বমুখী", "সময়সীমা", "ডেডলাইন", "প্রবণতা", "sparkline", "deadline", "surge").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_TIMELINE_CLOCK_SPARK
            listOf("মানচিত্র", "ম্যাপ লোকেশন", "উপজেলা ম্যাপ", "সীমান্ত ম্যাপ", "hotspot", "pins", "map").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_MAP_MULTI_PIN
            listOf("জয়েন্ট", "হাঁটু", "মেরুদণ্ড", "অস্থিসন্ধি", "শরীরের হাড়", "পেশি", "হৃৎপিণ্ড", "ফুসফুস", "joint pain", "anatomy", "skeleton").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY
            listOf("সড়ক দুর্ঘটনা", "মহাসড়ক দুর্ঘটনা", "এক্সিডেন্ট", "অ্যাক্সিডেন্ট", "মুখোমুখি সংঘর্ষ", "বাস উল্টে", "বাইক দুর্ঘটনা", "road accident", "car crash").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE
            listOf("কোপাকুপি", "কুপিয়ে", "চাপাতি", "ছিনতাই", "ক্রাইম সিন", "কিশোর গ্যাং", "পুলিশি তদন্ত", "armed clash", "crime scene").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_CRIME_CLASH_ALERT
            listOf("জানা অজানা", "জানা-অজানা", "অজানা তথ্য", "অবাক করা তথ্য", "গোপন রহস্য", "অমীমাংসিত", "did you know", "unknown fact", "mystery").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT
            listOf("উদাহরণ", "উদাহরণস্বরূপ", "ধাপে ধাপে", "টিউটোরিয়াল", "শিক্ষামূলক", "সহজ সূত্র", "how it works", "tutorial", "step by step").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP
            listOf("আকাশসীমা", "ভূরাজনীতি", "এয়ার ডিফেন্স", "ড্রোন হামলা", "যুদ্ধ পরিস্থিতি", "সীমান্ত উত্তেজনা", "airspace", "geopolitics", "missile shield").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_GEO_WAR_BRIEFING
            listOf("বিষ মিশিয়ে", "খাবারের মধ্যে বিষ", "বিষের প্রতিক্রিয়া", "বিষ মেশানো", "poison").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_POISON_BOWL_BETRAYAL
            listOf("গল্পের শিক্ষা", "বিবেক", "বন্ধুত্ব", "moral of the story").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL
            listOf("গুপ্তধন", "স্বর্ণের টুকরো", "চার টুকরো সোনা", "সোনা-সম্পদ", "gold treasure").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_TREASURE_GOLD_FIND
            listOf("লোভ", "লোভী", "হিংসা", "greed").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_GREED_SHADOW_THOUGHT
            listOf("সিংহ", "শিয়াল", "খরগোশ", "কচ্ছপ", "হাতি", "হরিণ", "বানর", "lion", "fox", "rabbit").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE
            listOf("কাক", "কবুতর", "ময়ূর", "টুনটুনি", "ঈগল", "হাঁস", "crow", "pigeon", "eagle").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_BIRD_SKY_FABLE
            listOf("রাজা", "রানী", "রাজপ্রাসাদ", "রূপকথা", "লোককথা", "king palace").any { combined.contains(foldBnText(it)) } ->
                return AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE
        }
        if (intent != BeatSemanticIntent.NONE && intent.preferredKinds.isNotEmpty()) {
            return intent.preferredKinds[idx % intent.preferredKinds.size]
        }
        val flatPool = listOf(
            AnimatedStickerKind.STORY_SOURCE_STAMP_STACK,
            AnimatedStickerKind.STORY_TIMELINE_CLOCK_SPARK,
            AnimatedStickerKind.STORY_MAP_MULTI_PIN,
            AnimatedStickerKind.FLAT_GLOBE_TRADE_ARC,
            AnimatedStickerKind.ADV_BAR_RACE_COMPARE,
            AnimatedStickerKind.FLAT_IDEA_BULB,
            AnimatedStickerKind.ADV_FLOWCHART_DECISION,
            AnimatedStickerKind.FLAT_SHIELD_PADLOCK,
            AnimatedStickerKind.ADV_GEO_PIN_RADAR,
            AnimatedStickerKind.FLAT_MEGAPHONE_STAGE,
            AnimatedStickerKind.ADV_TIMELINE_MILESTONES_4
        )
        return when {
            listOf("বিমান", "আকাশ", "হামলা", "রকেট", "ক্ষেপণাস্ত্র").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT
            listOf("শতাংশ", "টাকা", "কোটি", "বাজেট", "আয়").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.STORY_BANK_MONEY_FLOW
            listOf("কারখানা", "বিদ্যুৎ", "শিল্প", "গ্যাস").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.FLAT_FACTORY_GEAR
            listOf("মানচিত্র", "সীমান্ত", "শহর", "এলাকা", "দেশ").any { combined.contains(foldBnText(it)) } ->
                AnimatedStickerKind.STORY_MAP_MULTI_PIN
            else -> flatPool[idx % flatPool.size]
        }
    }

    private fun contextualBgsForCategory(category: StickerCategory, preferredTheme: String?): List<String> {
        val list = mutableListOf<String>()
        if (!preferredTheme.isNullOrBlank()) list.add(preferredTheme)
        when (category) {
            StickerCategory.ELI5_EXPLAINER_2D ->
                list.addAll(
                    listOf(
                        "BG_ELI5_EMERALD_STAGE",
                        "BG_ELI5_TIMELINE_DARK",
                        "BG_ELI5_BORDER_HORIZON",
                        "BG_ELI5_THEATER_DARK"
                    )
                )
            StickerCategory.DEFENSE_AVIATION_2D ->
                list.addAll(
                    listOf(
                        "BG_DEF_AIRSPACE_RADAR",
                        "BG_DEF_NIGHT_INTERCEPT",
                        "BG_DEF_MARITIME_FLEET",
                        "BG_DEF_COMMAND_BUNKER",
                        "BG_FACT_SATELLITE_RADAR_MAP",
                        "BG_RADAR_OPS_DARK"
                    )
                )
            StickerCategory.MILITARY_BORDER, StickerCategory.FORCES_DEFENSE ->
                list.addAll(listOf("BG_DEF_AIRSPACE_RADAR", "BG_RADAR_OPS_DARK", "BG_NIGHT_BORDER_PATROL", "BG_MILITARY_GRID", "BG_ARMY_NAVY", "BG_MAP_TACTICAL", "BG_PATRIOT_SUMMIT", "BG_SPACE_ORBIT"))
            StickerCategory.WAR_FIGHT ->
                list.addAll(listOf("BG_AMBUSH_FOREST", "BG_BORDER_RADAR", "BG_CRIME_SIREN", "BG_BRAWL_IMPACT"))
            StickerCategory.CRIME_CONFLICT ->
                list.addAll(listOf("BG_CRIME_SIREN", "BG_BRAWL_IMPACT", "BG_JUSTICE_SCALE", "BG_BREAKING_RED", "BG_CINEMA_NOIR_SPOTLIGHT"))
            StickerCategory.HEALTH_RESCUE ->
                list.addAll(listOf("BG_MEDICAL_CLEAN", "BG_SEARCHLIGHT", "BG_HOSPITAL_PULSE", "BG_GLASS_NAVY_RAYS", "BG_HOLO_CYBER_AURORA"))
            StickerCategory.FAMILY_LIFE ->
                list.addAll(listOf("BG_MEMORIAL_GOLD", "BG_PEOPLE_COMMUNITY", "BG_VILLAGE_DAWN", "BG_COSMOS_NEBULA", "BG_DOC_ARCHIVE_ROYAL"))
            StickerCategory.SOCIAL_BRANDS, StickerCategory.BACKGROUNDS ->
                list.addAll(listOf("BG_MOTION_PRISM_2D", "BG_PODCAST_STUDIO_NEON", "BG_COSMOS_NEBULA", "BG_SOCIAL_NEON", "BG_DUOTONE_STUDIO_2D", "BG_GLASS_NAVY_RAYS", "BG_STUDIO_DESK"))
            StickerCategory.GOV_CARD ->
                list.addAll(listOf("BG_GLASS_NAVY_RAYS", "BG_PARLIAMENT_GOLD", "BG_DOC_ARCHIVE_ROYAL", "BG_JUSTICE_SCALE", "BG_COURT_SLATE"))
            StickerCategory.ENERGY_INDUSTRY ->
                list.addAll(listOf("BG_POWER_GRID", "BG_CONSTRUCTION", "BG_HIGHWAY_CONVOY", "BG_SPACE_ORBIT"))
            StickerCategory.BUSINESS_CORP ->
                list.addAll(listOf("BG_LUXURY_GOLD_OBSIDIAN", "BG_COSMOS_NEBULA", "BG_BUSINESS_TOWER", "BG_DUOTONE_STUDIO_2D", "BG_GLASS_NAVY_RAYS", "BG_STOCK_MATRIX"))
            StickerCategory.WATER_SKY ->
                list.addAll(listOf("BG_WATER_OCEAN", "BG_WAVE_GRADIENT_2D", "BG_FLOOD_STORM", "BG_SKY_AURORA", "BG_CYCLONE_EYE"))
            StickerCategory.ISLAMIC_CULTURE ->
                listOf("BG_STORY_MOSQUE_LANTERNS_DUSK", "BG_ISLAMIC_NIGHT", "BG_MEMORIAL_GOLD", "BG_VILLAGE_DAWN", "BG_DOC_ARCHIVE_ROYAL")
                    .let { list.addAll(it) }
            StickerCategory.MORAL_STORY_2D ->
                list.addAll(
                    listOf(
                        "BG_STORY_MOSQUE_LANTERNS_DUSK",
                        "BG_STORY_FIVE_WAQT_NIGHT",
                        "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
                        "BG_STORY_SUNRISE_GRATITUDE_VILLAGE",
                        "BG_STORY_MORAL_BAZAAR",
                        "BG_STORY_SPOTLIGHT_REPENTANCE"
                    )
                )
            StickerCategory.STORYBOOK_2D ->
                list.addAll(
                    listOf(
                        "BG_STORYBOOK_FOREST_DAWN",
                        "BG_STORYBOOK_TWILIGHT_MYSTERY",
                        "BG_STORYBOOK_VILLAGE_WARM",
                        "BG_STORYBOOK_SKY_MEADOW",
                        "BG_STORYBOOK_MAGIC_AURORA",
                        "BG_STORYBOOK_RIVER_SUNSET"
                    )
                )
            StickerCategory.FACT_EXPLAINER_2D ->
                list.addAll(
                    listOf(
                        "BG_FACT_TACTICAL_GRID_MINT",
                        "BG_FACT_SATELLITE_RADAR_MAP",
                        "BG_FACT_BLUEPRINT_SCHEMATIC",
                        "BG_FACT_ARCHIVE_OLIVE_GOLD",
                        "BG_FACT_EXPOSE_SPOTLIGHT_RED",
                        "BG_FACT_MIDNIGHT_WINDOW_MOON"
                    )
                )
            StickerCategory.POLITICAL_EXPLAINER_2D ->
                list.addAll(
                    listOf(
                        "BG_POL_PASTEL_SKY_STAGE",
                        "BG_POL_MINT_UNITY_STAGE",
                        "BG_POL_CREAM_EDITORIAL_STAGE",
                        "BG_POL_AMBER_SUMMIT_STAGE",
                        "BG_POL_LAVENDER_HISTORY_STAGE",
                        "BG_POL_ROSE_ALERT_STAGE"
                    )
                )
            StickerCategory.FLAT_VECTOR_2D ->
                list.addAll(
                    listOf(
                        "BG_ELI5_EMERALD_STAGE",
                        "BG_FACT_TACTICAL_GRID_MINT",
                        "BG_MOTION_PRISM_2D",
                        "BG_DUOTONE_STUDIO_2D",
                        "BG_ELI5_BORDER_HORIZON"
                    )
                )
            StickerCategory.ADVANCED_2D ->
                list.addAll(
                    listOf(
                        "BG_FACT_BLUEPRINT_SCHEMATIC",
                        "BG_DATA_MATRIX_DARK",
                        "BG_HOLO_CYBER_AURORA",
                        "BG_FACT_TACTICAL_GRID_MINT",
                        "BG_ELI5_TIMELINE_DARK",
                        "BG_STOCK_MATRIX"
                    )
                )
            StickerCategory.SVG_VECTOR ->
                list.addAll(
                    listOf(
                        "BG_FACT_BLUEPRINT_SCHEMATIC",
                        "BG_FACT_TACTICAL_GRID_MINT",
                        "BG_HOLO_CYBER_AURORA",
                        "BG_DATA_MATRIX_DARK",
                        "BG_ELI5_EMERALD_STAGE",
                        "BG_DEF_AIRSPACE_RADAR",
                        "BG_MOTION_PRISM_2D"
                    )
                )
            StickerCategory.SOFT_EXPLAINER_2D ->
                list.addAll(
                    listOf(
                        "BG_SOFT_REF_TEAL_MIST",
                        "BG_SOFT_REF_CREAM_PAPER",
                        "BG_SOFT_REF_OLIVE_SAGE",
                        "BG_SOFT_REF_NAVY_PASTEL",
                        "BG_SOFT_REF_SAND_AMBER",
                        "BG_SOFT_REF_SLATE_CORAL"
                    )
                )
            StickerCategory.CIVIC_LAW_SECURITY ->
                list.addAll(
                    listOf(
                        "BG_SOFT_REF_NAVY_PASTEL",
                        "BG_SOFT_REF_CREAM_PAPER",
                        "BG_SOFT_REF_TEAL_MIST",
                        "BG_SOFT_REF_SLATE_CORAL",
                        "BG_SOFT_REF_SAND_AMBER"
                    )
                )
            StickerCategory.WORLD_GEO_DIPLOMACY ->
                list.addAll(
                    listOf(
                        "BG_SOFT_REF_TEAL_MIST",
                        "BG_SOFT_REF_NAVY_PASTEL",
                        "BG_SOFT_REF_CREAM_PAPER",
                        "BG_SOFT_REF_OLIVE_SAGE",
                        "BG_SOFT_REF_SAND_AMBER"
                    )
                )
            StickerCategory.BD_MAP_ADMIN_NEWS ->
                listOf("BG_FACT_OBSIDIAN_RADAR", "BG_NEWS_TAC_BD_MAP_DARK", "BG_DEF_NIGHT_INTERCEPT")
                    .let { list.addAll(it) }
            StickerCategory.DOC_A_TO_Z ->
                list.addAll(
                    listOf(
                        "BG_DOC_ARCHIVE_SEPIA",
                        "BG_DOC_COSMOS_DEEP",
                        "BG_DOC_ANCIENT_PARCHMENT",
                        "BG_DOC_SCIENCE_LAB",
                        "BG_DOC_OCEAN_SONAR",
                        "BG_DOC_BLUEPRINT_TECH",
                        "BG_DOC_CRIME_EVIDENCE",
                        "BG_DOC_WAR_STRATEGIC",
                        "BG_DOC_CLIMATE_EARTH",
                        "BG_DOC_ECON_TERMINAL",
                        "BG_DOC_MYSTERY_NOIR",
                        "BG_DOC_NATURE_BIOME"
                    )
                )
            StickerCategory.ECON_SOCIETY_FOOD ->
                list.addAll(
                    listOf(
                        "BG_SOFT_REF_CREAM_PAPER",
                        "BG_SOFT_REF_OLIVE_SAGE",
                        "BG_SOFT_REF_SAND_AMBER",
                        "BG_SOFT_REF_TEAL_MIST",
                        "BG_SOFT_REF_SLATE_CORAL"
                    )
                )
            StickerCategory.SPORTS_EDU ->
                list.addAll(listOf("BG_SPORTS_ARENA", "BG_LUXURY_GOLD_OBSIDIAN", "BG_COSMOS_NEBULA", "BG_SKY_DAYLIGHT"))
            StickerCategory.AIR_SKY ->
                list.addAll(listOf("BG_DEF_AIRSPACE_RADAR", "BG_NIGHT_BORDER_PATROL", "BG_PARTICLE_STARFIELD_2D", "BG_SPACE_ORBIT", "BG_SKY_DAYLIGHT", "BG_SKY_AURORA", "BG_MOUNTAIN_NIGHT"))
            StickerCategory.RIVER_BOAT ->
                list.addAll(listOf("BG_RIVER_PADMA", "BG_WATER_OCEAN", "BG_FLOOD_STORM"))
            StickerCategory.CITY_ROAD ->
                list.addAll(listOf("BG_HIGHWAY_NIGHT", "BG_HIGHWAY_CONVOY", "BG_CITY_SUNSET", "BG_CONSTRUCTION"))
            StickerCategory.HOUSE_NATURE, StickerCategory.ANIMALS ->
                list.addAll(
                    listOf(
                        "BG_STORYBOOK_FOREST_DAWN",
                        "BG_STORYBOOK_SKY_MEADOW",
                        "BG_STORYBOOK_VILLAGE_WARM",
                        "BG_SUNRISE_HORIZON_VILLAGE",
                        "BG_HILLS_MIST",
                        "BG_MOUNTAIN_NIGHT",
                        "BG_VILLAGE_DAWN"
                    )
                )
            StickerCategory.PEOPLE_NEWS ->
                list.addAll(listOf("BG_NEWS_CLIPPING_DARK", "BG_CINEMA_NOIR_SPOTLIGHT", "BG_PODCAST_STUDIO_NEON", "BG_COSMOS_NEBULA", "BG_PEOPLE_COMMUNITY", "BG_PRESS_DESK", "BG_GLASS_NAVY_RAYS"))
            StickerCategory.TECH_MONEY ->
                list.addAll(listOf("BG_DATA_MATRIX_DARK", "BG_HOLO_CYBER_AURORA", "BG_MOTION_PRISM_2D", "BG_SPACE_ORBIT", "BG_GLASS_NAVY_RAYS", "BG_TECH_CIRCUIT", "BG_AI_MATRIX"))
            StickerCategory.DOODLE_VFX ->
                list.addAll(listOf("BG_MOTION_PRISM_2D", "BG_HOLO_CYBER_AURORA", "BG_WAVE_GRADIENT_2D", "BG_KINETIC_STRIPES_2D", "BG_COSMOS_NEBULA", "BG_COMIC_BURST", "BG_GLITCH_VHS"))
            StickerCategory.CARTOON_SPOOKY ->
                list.addAll(listOf("BG_SPOOKY_HAUNTED", "BG_PODCAST_STUDIO_NEON", "BG_DUOTONE_STUDIO_2D", "BG_COMIC_BURST", "BG_CELEBRATION_PARTY"))
            StickerCategory.TIME_EVENT ->
                list.addAll(listOf("BG_DOC_ARCHIVE_ROYAL", "BG_SUNRISE_HORIZON_VILLAGE", "BG_PARTICLE_STARFIELD_2D", "BG_COSMOS_NEBULA", "BG_TIME_VORTEX", "BG_GLASS_NAVY_RAYS"))
            StickerCategory.ALERT_SOCIAL, StickerCategory.ALL ->
                list.addAll(listOf("BG_KINETIC_STRIPES_2D", "BG_CINEMA_NOIR_SPOTLIGHT", "BG_NEWS_CLIPPING_DARK", "BG_GLASS_NAVY_RAYS", "BG_COSMOS_NEBULA", "BG_BREAKING_RED", "BG_PRESS_DESK"))
        }
        return list.distinct()
    }

    private fun defaultBgForCategory(category: StickerCategory): String =
        contextualBgsForCategory(category, null).first()

    fun defaultBgThemeForCategory(category: StickerCategory, preferredTheme: String? = null): String =
        contextualBgsForCategory(category, preferredTheme.takeIf { !it.isNullOrBlank() }).first()

    fun categoryAccentDescription(category: StickerCategory): String = when (category) {
        StickerCategory.SOCIAL_BRANDS -> "Social Media & Brand Backdrop"
        StickerCategory.BACKGROUNDS -> "Studio Motion Background"
        StickerCategory.MILITARY_BORDER -> "Border & Tactical Force Backdrop"
        StickerCategory.DEFENSE_AVIATION_2D -> "Tactical Defense, Air Force & Geopolitics 2D Backdrop"
        StickerCategory.ELI5_EXPLAINER_2D -> "ELI5 Forest-Emerald 2D Chalkboard Stage Backdrop"
        StickerCategory.FLAT_VECTOR_2D -> "Clean Flat-Vector 2D Studio Stage Backdrop"
        StickerCategory.ADVANCED_2D -> "Advanced Analytical Infographic & Blueprint Backdrop"
        StickerCategory.SVG_VECTOR -> "Scalable SVG Vector Blueprint Stage Backdrop"
        StickerCategory.SOFT_EXPLAINER_2D -> "Soft Reference-Style Matte 2D Explainer Backdrop"
        StickerCategory.CIVIC_LAW_SECURITY -> "Soft Civic Law, Court & Public Safety Backdrop"
        StickerCategory.WORLD_GEO_DIPLOMACY -> "Soft World Geopolitics, Map & Diplomacy Backdrop"
        StickerCategory.BD_MAP_ADMIN_NEWS -> "Bangladesh 64-District Interactive Map & Admin News Pack"
        StickerCategory.DOC_A_TO_Z -> "A-to-Z Documentary Cinema & Archival Resource Pack"
        StickerCategory.ECON_SOCIETY_FOOD -> "Soft Economy, Household & Society 2D Backdrop"
        StickerCategory.WAR_FIGHT -> "Conflict & Incident Backdrop"
        StickerCategory.CRIME_CONFLICT -> "Crime, Knife & Brawl Backdrop"
        StickerCategory.HEALTH_RESCUE -> "Search, Medical & Rescue Backdrop"
        StickerCategory.FAMILY_LIFE -> "Family, Memorial & Tribute Backdrop"
        StickerCategory.GOV_CARD -> "Government & Official Card Backdrop"
        StickerCategory.ENERGY_INDUSTRY -> "Power, Gas & Industry Backdrop"
        StickerCategory.BUSINESS_CORP -> "Business, Corporate & Trade Backdrop"
        StickerCategory.WATER_SKY -> "Water, Flood, Sky & Cosmos Backdrop"
        StickerCategory.ISLAMIC_CULTURE -> "Islamic & Cultural Backdrop"
        StickerCategory.STORYBOOK_2D -> "Dedicated Storybook 2D Animated Backdrop"
        StickerCategory.MORAL_STORY_2D -> "Islamic & Moral 2D Flat-Vector Backdrop"
        StickerCategory.FACT_EXPLAINER_2D -> "Dark Dotted-Grid Fact Explainer 2D Backdrop"
        StickerCategory.POLITICAL_EXPLAINER_2D -> "Pastel Flat-Vector Political News 2D Backdrop"
        StickerCategory.SPORTS_EDU -> "Sports & Education Backdrop"
        StickerCategory.AIR_SKY -> "Aviation & Sky Backdrop"
        StickerCategory.RIVER_BOAT -> "River & Maritime Backdrop"
        StickerCategory.CITY_ROAD -> "Urban Metro & Road Backdrop"
        StickerCategory.HOUSE_NATURE -> "Hills, Nature & Township Backdrop"
        StickerCategory.PEOPLE_NEWS -> "People, Citizens & Press Backdrop"
        StickerCategory.ANIMALS -> "Wildlife & Nature Backdrop"
        StickerCategory.TECH_MONEY -> "Tech, AI, Market & Chart Backdrop"
        StickerCategory.FORCES_DEFENSE -> "Army, Navy & Drone Strike Backdrop"
        StickerCategory.DOODLE_VFX -> "Arrows, Doodle, Glitch & Light VFX Backdrop"
        StickerCategory.CARTOON_SPOOKY -> "Comic, Cartoon & Spooky Ghost Backdrop"
        StickerCategory.TIME_EVENT -> "Countdown, Calendar & Time Vortex Backdrop"
        StickerCategory.ALERT_SOCIAL, StickerCategory.ALL -> "Breaking News Backdrop"
    }
}
