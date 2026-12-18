package com.example.engine

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.DashPathEffect
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RadialGradient
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.Typeface
import com.example.model.StickerCatalogRegistry
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

enum class BdDivision(
    val bnName: String,
    val enName: String,
    val centerLat: Float,
    val centerLon: Float,
    val accentColor: Int,
    val aliases: List<String>
) {
    DHAKA("ঢাকা বিভাগ", "Dhaka", 23.81f, 90.41f, 0xFF2EF2A7.toInt(), listOf("ঢাকা বিভাগ", "dhaka division")),
    CHATTOGRAM("চট্টগ্রাম বিভাগ", "Chattogram", 22.85f, 91.65f, 0xFF38BDF8.toInt(), listOf("চট্টগ্রাম বিভাগ", "chattogram division", "chittagong division")),
    RAJSHAHI("রাজশাহী বিভাগ", "Rajshahi", 24.55f, 88.95f, 0xFFFACC15.toInt(), listOf("রাজশাহী বিভাগ", "rajshahi division")),
    KHULNA("খুলনা বিভাগ", "Khulna", 22.95f, 89.25f, 0xFF34D399.toInt(), listOf("খুলনা বিভাগ", "khulna division")),
    BARISHAL("বরিশাল বিভাগ", "Barishal", 22.55f, 90.35f, 0xFF22D3EE.toInt(), listOf("বরিশাল বিভাগ", "barishal division", "barisal division")),
    SYLHET("সিলেট বিভাগ", "Sylhet", 24.65f, 91.80f, 0xFFA3E635.toInt(), listOf("সিলেট বিভাগ", "sylhet division")),
    RANGPUR("রংপুর বিভাগ", "Rangpur", 25.75f, 89.10f, 0xFFFB923C.toInt(), listOf("রংপুর বিভাগ", "rangpur division")),
    MYMENSINGH("ময়মনসিংহ বিভাগ", "Mymensingh", 24.85f, 90.35f, 0xFFC084FC.toInt(), listOf("ময়মনসিংহ বিভাগ", "mymensingh division"))
}

data class BdDistrict(
    val id: String,
    val bnName: String,
    val enName: String,
    val division: BdDivision,
    val lat: Float,
    val lon: Float,
    val aliases: List<String> = emptyList()
) {
    val mapX: Float get() = ((lon - 88.00f) / 4.70f).coerceIn(0.05f, 0.95f)
    val mapY: Float get() = ((26.65f - lat) / 6.00f).coerceIn(0.04f, 0.95f)
    val coordLabel: String get() = String.format("%.2f° N  %.2f° E", lat, lon)
}

data class BdLocationMatch(
    val districts: List<BdDistrict>,
    val division: BdDivision?,
    val wholeCountry: Boolean
) {
    val primaryDistrict: BdDistrict? get() = districts.firstOrNull()
    val hasAny: Boolean get() = districts.isNotEmpty() || division != null || wholeCountry
}

/**
 * Complete offline geographic database of Bangladesh:
 * All 8 Divisions + All 64 Districts with real lat/lon coordinates, Bengali/English spelling aliases,
 * and normalized map coordinates for dynamic zoom/pin/highlight rendering.
 */
object BangladeshGeoAtlas {

    val districts: List<BdDistrict> = listOf(
        // Dhaka Division (13)
        BdDistrict("bd_dist_dhaka", "ঢাকা", "Dhaka", BdDivision.DHAKA, 23.81f, 90.41f, listOf("ঢাকা", "dhaka", "রাজধানী", "মিরপুর", "উত্তরা", "ধানমন্ডি", "গুলশান", "মতিঝিল", "সাভার")),
        BdDistrict("bd_dist_gazipur", "গাজীপুর", "Gazipur", BdDivision.DHAKA, 24.00f, 90.43f, listOf("গাজীপুর", "gazipur", "টঙ্গী")),
        BdDistrict("bd_dist_narayanganj", "নারায়ণগঞ্জ", "Narayanganj", BdDivision.DHAKA, 23.62f, 90.50f, listOf("নারায়ণগঞ্জ", "নারায়ণগঞ্জ", "narayanganj", "ফতুল্লা")),
        BdDistrict("bd_dist_narsingdi", "নরসিংদী", "Narsingdi", BdDivision.DHAKA, 23.92f, 90.72f, listOf("নরসিংদী", "narsingdi")),
        BdDistrict("bd_dist_munshiganj", "মুন্সীগঞ্জ", "Munshiganj", BdDivision.DHAKA, 23.54f, 90.53f, listOf("মুন্সীগঞ্জ", "মুন্সিগঞ্জ", "munshiganj", "মাওয়া")),
        BdDistrict("bd_dist_manikganj", "মানিকগঞ্জ", "Manikganj", BdDivision.DHAKA, 23.86f, 90.00f, listOf("মানিকগঞ্জ", "manikganj", "পাটুরিয়া")),
        BdDistrict("bd_dist_tangail", "টাঙ্গাইল", "Tangail", BdDivision.DHAKA, 24.25f, 89.92f, listOf("টাঙ্গাইল", "tangail")),
        BdDistrict("bd_dist_kishoreganj", "কিশোরগঞ্জ", "Kishoreganj", BdDivision.DHAKA, 24.43f, 90.78f, listOf("কিশোরগঞ্জ", "kishoreganj", "ভৈরব")),
        BdDistrict("bd_dist_faridpur", "ফরিদপুর", "Faridpur", BdDivision.DHAKA, 23.60f, 89.84f, listOf("ফরিদপুর", "faridpur")),
        BdDistrict("bd_dist_gopalganj", "গোপালগঞ্জ", "Gopalganj", BdDivision.DHAKA, 23.01f, 89.83f, listOf("গোপালগঞ্জ", "gopalganj", "টুঙ্গিপাড়া")),
        BdDistrict("bd_dist_madaripur", "মাদারীপুর", "Madaripur", BdDivision.DHAKA, 23.16f, 90.19f, listOf("মাদারীপুর", "madaripur")),
        BdDistrict("bd_dist_shariatpur", "শরীয়তপুর", "Shariatpur", BdDivision.DHAKA, 23.24f, 90.43f, listOf("শরীয়তপুর", "শরীয়তপুর", "shariatpur")),
        BdDistrict("bd_dist_rajbari", "রাজবাড়ী", "Rajbari", BdDivision.DHAKA, 23.76f, 89.64f, listOf("রাজবাড়ী", "রাজবাড়ী", "rajbari", "দৌলতদিয়া")),

        // Chattogram Division (11)
        BdDistrict("bd_dist_chattogram", "চট্টগ্রাম", "Chattogram", BdDivision.CHATTOGRAM, 22.36f, 91.78f, listOf("চট্টগ্রাম", "chattogram", "chittagong", "পতেঙ্গা", "সীতাকুণ্ড", "চট্টগ্রাম বন্দর")),
        BdDistrict("bd_dist_coxsbazar", "কক্সবাজার", "Cox's Bazar", BdDivision.CHATTOGRAM, 21.43f, 92.00f, listOf("কক্সবাজার", "কক্স বাজার", "coxs bazar", "cox's bazar", "টেকনাফ", "উখিয়া", "সেন্টমার্টিন")),
        BdDistrict("bd_dist_cumilla", "কুমিল্লা", "Cumilla", BdDivision.CHATTOGRAM, 23.46f, 91.18f, listOf("কুমিল্লা", "cumilla", "comilla")),
        BdDistrict("bd_dist_brahmanbaria", "ব্রাহ্মণবাড়িয়া", "Brahmanbaria", BdDivision.CHATTOGRAM, 23.96f, 91.11f, listOf("ব্রাহ্মণবাড়িয়া", "ব্রাহ্মণবাড়িয়া", "brahmanbaria", "আশুগঞ্জ", "আখাউড়া")),
        BdDistrict("bd_dist_chandpur", "চাঁদপুর", "Chandpur", BdDivision.CHATTOGRAM, 23.23f, 90.67f, listOf("চাঁদপুর", "chandpur")),
        BdDistrict("bd_dist_noakhali", "নোয়াখালী", "Noakhali", BdDivision.CHATTOGRAM, 22.87f, 91.10f, listOf("নোয়াখালী", "নোয়াখালী", "noakhali", "হাতিয়া")),
        BdDistrict("bd_dist_feni", "ফেনী", "Feni", BdDivision.CHATTOGRAM, 23.02f, 91.40f, listOf("ফেনী", "ফেনি", "feni")),
        BdDistrict("bd_dist_lakshmipur", "লক্ষ্মীপুর", "Lakshmipur", BdDivision.CHATTOGRAM, 22.94f, 90.83f, listOf("লক্ষ্মীপুর", "লক্ষীপুর", "lakshmipur")),
        BdDistrict("bd_dist_rangamati", "রাঙ্গামাটি", "Rangamati", BdDivision.CHATTOGRAM, 22.73f, 92.20f, listOf("রাঙ্গামাটি", "রাঙামাটি", "rangamati", "সাজেক", "কাপ্তাই", "বিলাইছড়ি")),
        BdDistrict("bd_dist_bandarban", "বান্দরবান", "Bandarban", BdDivision.CHATTOGRAM, 22.19f, 92.22f, listOf("বান্দরবান", "bandarban", "রুমা", "থানচি")),
        BdDistrict("bd_dist_khagrachari", "খাগড়াছড়ি", "Khagrachari", BdDivision.CHATTOGRAM, 23.12f, 91.98f, listOf("খাগড়াছড়ি", "খাগড়াছড়ি", "khagrachari")),

        // Rajshahi Division (8)
        BdDistrict("bd_dist_rajshahi", "রাজশাহী", "Rajshahi", BdDivision.RAJSHAHI, 24.37f, 88.60f, listOf("রাজশাহী", "rajshahi")),
        BdDistrict("bd_dist_bogura", "বগুড়া", "Bogura", BdDivision.RAJSHAHI, 24.85f, 89.37f, listOf("বগুড়া", "বগুড়া", "bogura", "bogra")),
        BdDistrict("bd_dist_pabna", "পাবনা", "Pabna", BdDivision.RAJSHAHI, 24.01f, 89.24f, listOf("পাবনা", "pabna", "ঈশ্বরদী", "রূপপুর")),
        BdDistrict("bd_dist_sirajganj", "সিরাজগঞ্জ", "Sirajganj", BdDivision.RAJSHAHI, 24.45f, 89.70f, listOf("সিরাজগঞ্জ", "sirajganj")),
        BdDistrict("bd_dist_natore", "নাটোর", "Natore", BdDivision.RAJSHAHI, 24.41f, 88.99f, listOf("নাটোর", "natore")),
        BdDistrict("bd_dist_naogaon", "নওগাঁ", "Naogaon", BdDivision.RAJSHAHI, 24.80f, 88.94f, listOf("নওগাঁ", "naogaon")),
        BdDistrict("bd_dist_chapainawabganj", "চাঁপাইনবাবগঞ্জ", "Chapainawabganj", BdDivision.RAJSHAHI, 24.60f, 88.27f, listOf("চাঁপাইনবাবগঞ্জ", "নবাবগঞ্জ", "chapainawabganj")),
        BdDistrict("bd_dist_joypurhat", "জয়পুরহাট", "Joypurhat", BdDivision.RAJSHAHI, 25.10f, 89.03f, listOf("জয়পুরহাট", "জয়পুরহাট", "joypurhat")),

        // Khulna Division (10)
        BdDistrict("bd_dist_khulna", "খুলনা", "Khulna", BdDivision.KHULNA, 22.82f, 89.56f, listOf("খুলনা", "khulna", "সুন্দরবন")),
        BdDistrict("bd_dist_jashore", "যশোর", "Jashore", BdDivision.KHULNA, 23.17f, 89.21f, listOf("যশোর", "jashore", "jessore", "বেনাপোল")),
        BdDistrict("bd_dist_satkhira", "সাতক্ষীরা", "Satkhira", BdDivision.KHULNA, 22.72f, 89.07f, listOf("সাতক্ষীরা", "সাতক্ষিরা", "satkhira")),
        BdDistrict("bd_dist_bagerhat", "বাগেরহাট", "Bagerhat", BdDivision.KHULNA, 22.65f, 89.79f, listOf("বাগেরহাট", "bagerhat", "মোংলা")),
        BdDistrict("bd_dist_kushtia", "কুষ্টিয়া", "Kushtia", BdDivision.KHULNA, 23.90f, 89.12f, listOf("কুষ্টিয়া", "কুষ্টিয়া", "kushtia")),
        BdDistrict("bd_dist_jhenaidah", "ঝিনাইদহ", "Jhenaidah", BdDivision.KHULNA, 23.54f, 89.15f, listOf("ঝিনাইদহ", "jhenaidah")),
        BdDistrict("bd_dist_magura", "মাগুরা", "Magura", BdDivision.KHULNA, 23.49f, 89.42f, listOf("মাগুরা", "magura")),
        BdDistrict("bd_dist_narail", "নড়াইল", "Narail", BdDivision.KHULNA, 23.17f, 89.51f, listOf("নড়াইল", "নড়াইল", "narail")),
        BdDistrict("bd_dist_chuadanga", "চুয়াডাঙ্গা", "Chuadanga", BdDivision.KHULNA, 23.64f, 88.84f, listOf("চুয়াডাঙ্গা", "চুয়াডাঙ্গা", "chuadanga")),
        BdDistrict("bd_dist_meherpur", "মেহেরপুর", "Meherpur", BdDivision.KHULNA, 23.76f, 88.63f, listOf("মেহেরপুর", "meherpur", "মুজিবনগর")),

        // Barishal Division (6)
        BdDistrict("bd_dist_barishal", "বরিশাল", "Barishal", BdDivision.BARISHAL, 22.70f, 90.37f, listOf("বরিশাল", "barishal", "barisal")),
        BdDistrict("bd_dist_patuakhali", "পটুয়াখালী", "Patuakhali", BdDivision.BARISHAL, 22.36f, 90.33f, listOf("পটুয়াখালী", "পটুয়াখালী", "patuakhali", "কুয়াকাটা", "পায়রা")),
        BdDistrict("bd_dist_bhola", "ভোলা", "Bhola", BdDivision.BARISHAL, 22.69f, 90.65f, listOf("ভোলা", "bhola", "মনপুরা")),
        BdDistrict("bd_dist_barguna", "বরগুনা", "Barguna", BdDivision.BARISHAL, 22.15f, 90.12f, listOf("বরগুনা", "barguna")),
        BdDistrict("bd_dist_jhalokati", "ঝালকাঠি", "Jhalokati", BdDivision.BARISHAL, 22.64f, 90.20f, listOf("ঝালকাঠি", "ঝালকাঠী", "jhalokati")),
        BdDistrict("bd_dist_pirojpur", "পিরোজপুর", "Pirojpur", BdDivision.BARISHAL, 22.58f, 89.97f, listOf("পিরোজপুর", "pirojpur")),

        // Sylhet Division (4)
        BdDistrict("bd_dist_sylhet", "সিলেট", "Sylhet", BdDivision.SYLHET, 24.90f, 91.87f, listOf("সিলেট", "sylhet", "জাফলং")),
        BdDistrict("bd_dist_sunamganj", "সুনামগঞ্জ", "Sunamganj", BdDivision.SYLHET, 25.07f, 91.40f, listOf("সুনামগঞ্জ", "sunamganj", "টাঙ্গুয়ার হাওর")),
        BdDistrict("bd_dist_habiganj", "হবিগঞ্জ", "Habiganj", BdDivision.SYLHET, 24.38f, 91.41f, listOf("হবিগঞ্জ", "habiganj")),
        BdDistrict("bd_dist_moulvibazar", "মৌলভীবাজার", "Moulvibazar", BdDivision.SYLHET, 24.48f, 91.77f, listOf("মৌলভীবাজার", "moulvibazar", "শ্রীমঙ্গল")),

        // Rangpur Division (8)
        BdDistrict("bd_dist_rangpur", "রংপুর", "Rangpur", BdDivision.RANGPUR, 25.74f, 89.25f, listOf("রংপুর", "rangpur")),
        BdDistrict("bd_dist_dinajpur", "দিনাজপুর", "Dinajpur", BdDivision.RANGPUR, 25.63f, 88.63f, listOf("দিনাজপুর", "dinajpur", "হিলি")),
        BdDistrict("bd_dist_kurigram", "কুড়িগ্রাম", "Kurigram", BdDivision.RANGPUR, 25.81f, 89.64f, listOf("কুড়িগ্রাম", "কুড়িগ্রাম", "kurigram")),
        BdDistrict("bd_dist_gaibandha", "গাইবান্ধা", "Gaibandha", BdDivision.RANGPUR, 25.33f, 89.54f, listOf("গাইবান্ধা", "gaibandha")),
        BdDistrict("bd_dist_lalmonirhat", "লালমনিরহাট", "Lalmonirhat", BdDivision.RANGPUR, 25.92f, 89.45f, listOf("লালমনিরহাট", "lalmonirhat")),
        BdDistrict("bd_dist_nilphamari", "নীলফামারী", "Nilphamari", BdDivision.RANGPUR, 25.93f, 88.85f, listOf("নীলফামারী", "নিলফামারী", "nilphamari", "সৈয়দপুর")),
        BdDistrict("bd_dist_panchagarh", "পঞ্চগড়", "Panchagarh", BdDivision.RANGPUR, 26.34f, 88.55f, listOf("পঞ্চগড়", "পঞ্চগড়", "panchagarh", "তেঁতুলিয়া")),
        BdDistrict("bd_dist_thakurgaon", "ঠাকুরগাঁও", "Thakurgaon", BdDivision.RANGPUR, 26.03f, 88.46f, listOf("ঠাকুরগাঁও", "ঠাকুরগাও", "thakurgaon")),

        // Mymensingh Division (4)
        BdDistrict("bd_dist_mymensingh", "ময়মনসিংহ", "Mymensingh", BdDivision.MYMENSINGH, 24.75f, 90.41f, listOf("ময়মনসিংহ", "ময়মনসিংহ", "mymensingh")),
        BdDistrict("bd_dist_jamalpur", "জামালপুর", "Jamalpur", BdDivision.MYMENSINGH, 24.93f, 89.94f, listOf("জামালপুর", "jamalpur")),
        BdDistrict("bd_dist_netrokona", "নেত্রকোনা", "Netrokona", BdDivision.MYMENSINGH, 24.88f, 90.73f, listOf("নেত্রকোনা", "নেত্রকোণা", "netrokona")),
        BdDistrict("bd_dist_sherpur", "শেরপুর", "Sherpur", BdDivision.MYMENSINGH, 25.02f, 90.02f, listOf("শেরপুর", "sherpur"))
    )

    private val byId: Map<String, BdDistrict> by lazy { districts.associateBy { it.id } }

    private val foldedDistrictIndex: List<Pair<BdDistrict, List<String>>> by lazy {
        districts.map { d ->
            val keys = (listOf(d.bnName, d.enName) + d.aliases)
                .map { StickerCatalogRegistry.foldBengaliChars(it) }
                .filter { it.length >= 3 }
                .distinct()
                .sortedByDescending { it.length }
            d to keys
        }
    }

    private val foldedDivisionIndex: List<Pair<BdDivision, List<String>>> by lazy {
        BdDivision.entries.map { div ->
            val keys = (listOf(div.bnName) + div.aliases)
                .map { StickerCatalogRegistry.foldBengaliChars(it) }
                .distinct()
            div to keys
        }
    }

    fun findById(id: String): BdDistrict? = byId[id]

    fun findMentionedLocations(text: String): BdLocationMatch {
        if (text.isBlank()) return BdLocationMatch(emptyList(), null, false)
        val folded = StickerCatalogRegistry.foldBengaliChars(text)
        val matchedPairs = ArrayList<Pair<Int, BdDistrict>>(4)
        for ((d, keys) in foldedDistrictIndex) {
            var earliestIdx = Int.MAX_VALUE
            for (k in keys) {
                val pos = folded.indexOf(k)
                if (pos >= 0 && pos < earliestIdx) {
                    earliestIdx = pos
                }
            }
            if (earliestIdx != Int.MAX_VALUE) {
                matchedPairs.add(earliestIdx to d)
            }
        }
        val matchedDistricts = matchedPairs
            .sortedBy { it.first }
            .take(4)
            .map { it.second }
        val matchedDivision = foldedDivisionIndex.firstOrNull { (_, keys) ->
            keys.any { k -> folded.contains(k) }
        }?.first ?: matchedDistricts.firstOrNull()?.division

        val wholeCountry = folded.contains(StickerCatalogRegistry.foldBengaliChars("বাংলাদেশ")) ||
            folded.contains(StickerCatalogRegistry.foldBengaliChars("সারা দেশ")) ||
            folded.contains(StickerCatalogRegistry.foldBengaliChars("৬৪ জেলা")) ||
            folded.contains("bangladesh")

        return BdLocationMatch(
            districts = matchedDistricts,
            division = matchedDivision,
            wholeCountry = wholeCountry
        )
    }
}

/**
 * High-craft procedural Canvas renderer for:
 * 1) Full Bangladesh Map with all 8 Divisions, Padma-Jamuna-Meghna rivers, and animated zoom/pin spotlight onto any of the 64 districts.
 * 2) Bangladesh Administration, Police/RAB/PBI/Army/BGB, Arrest/Handcuffs, Court, Emergency & News Emoji Badges.
 */
object BangladeshMapRenderer {

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }
    private val dashPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        pathEffect = DashPathEffect(floatArrayOf(10f, 8f), 0f)
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { textAlign = Paint.Align.CENTER }
    private val mapPath = Path()
    private val riverPath = Path()
    private val rectF = RectF()

    // 38-point normalized [0..1] Bangladesh geographic contour (lon 88.0..92.7, lat 20.65..26.65)
    private val bdOutlineCoords = floatArrayOf(
        0.09f, 0.04f,  // Panchagarh/Tetulia N tip
        0.19f, 0.08f,  // Nilphamari
        0.30f, 0.11f,  // Lalmonirhat
        0.37f, 0.14f,  // Kurigram NE
        0.36f, 0.24f,  // Gaibandha/Jamalpur border
        0.48f, 0.26f,  // Sherpur/Mymensingh N
        0.61f, 0.27f,  // Netrokona N
        0.72f, 0.25f,  // Sunamganj N
        0.86f, 0.27f,  // Sylhet NE
        0.90f, 0.34f,  // Sylhet E
        0.81f, 0.38f,  // Moulvibazar E
        0.74f, 0.42f,  // Habiganj
        0.68f, 0.47f,  // Brahmanbaria E
        0.70f, 0.54f,  // Cumilla E
        0.74f, 0.61f,  // Feni neck
        0.84f, 0.59f,  // Khagrachari N
        0.92f, 0.64f,  // Rangamati E
        0.95f, 0.74f,  // Bandarban SE
        0.91f, 0.85f,  // Cox's Bazar / Teknaf E
        0.88f, 0.96f,  // Teknaf S tip
        0.83f, 0.89f,  // Cox's Bazar beach
        0.79f, 0.78f,  // Chattogram coast
        0.73f, 0.69f,  // Feni/Noakhali estuary
        0.66f, 0.73f,  // Noakhali coast
        0.58f, 0.78f,  // Bhola island tip
        0.51f, 0.79f,  // Patuakhali / Kuakata
        0.43f, 0.77f,  // Barguna
        0.35f, 0.75f,  // Bagerhat / Sundarbans E
        0.24f, 0.75f,  // Sundarbans W / Satkhira S
        0.21f, 0.66f,  // Satkhira W
        0.19f, 0.57f,  // Jashore W
        0.14f, 0.49f,  // Meherpur W
        0.16f, 0.41f,  // Rajshahi SW
        0.06f, 0.35f,  // Chapainawabganj W bulge
        0.14f, 0.29f,  // Naogaon W
        0.13f, 0.21f,  // Dinajpur W
        0.09f, 0.13f   // Thakurgaon W
    )

    private fun buildDetailedBangladeshPath(cx: Float, cy: Float, mapW: Float, mapH: Float, outPath: Path) {
        outPath.reset()
        val left = cx - mapW * 0.50f
        val top = cy - mapH * 0.50f
        var i = 0
        while (i < bdOutlineCoords.size) {
            val px = left + bdOutlineCoords[i] * mapW
            val py = top + bdOutlineCoords[i + 1] * mapH
            if (i == 0) outPath.moveTo(px, py) else outPath.lineTo(px, py)
            i += 2
        }
        outPath.close()
    }

    /**
     * Draws a full animated Bangladesh 64-district / 8-division map scene (used both as full-stage
     * animated news scene AND compact library/sticker visual).
     */
    fun drawBangladeshMapGraphic(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        stageSize: Float,
        focusDistrict: BdDistrict?,
        focusDivision: BdDivision?,
        extraDistricts: List<BdDistrict> = emptyList(),
        progress: Float,
        localMs: Long,
        alpha: Int,
        headlineFace: Typeface,
        bengaliFace: Typeface,
        monoFace: Typeface,
        compactStickerMode: Boolean = false,
        headlineLabel: String = "",
        subLabel: String = ""
    ) {
        val a = alpha.coerceIn(0, 255)
        if (a <= 4 || stageSize <= 8f) return
        val p = progress.coerceIn(0f, 1f)
        val t = localMs / 1000f

        val mapW = stageSize * (if (compactStickerMode) 0.78f else 0.76f)
        val mapH = stageSize * (if (compactStickerMode) 0.90f else 0.92f)

        // Smooth documentary camera zoom onto target district when full-stage mode is active
        val zoomTarget = if (!compactStickerMode && focusDistrict != null) 1.52f else if (!compactStickerMode && focusDivision != null) 1.28f else 1.08f
        val easeZoom = 1f - (1f - (p * 1.6f).coerceIn(0f, 1f)).let { it * it * it }
        val camScale = if (compactStickerMode) 1.0f else (1.0f + (zoomTarget - 1.0f) * easeZoom)

        val focusMapX = focusDistrict?.mapX ?: focusDivision?.let { ((it.centerLon - 88.00f) / 4.70f).coerceIn(0.1f, 0.9f) } ?: 0.50f
        val focusMapY = focusDistrict?.mapY ?: focusDivision?.let { ((26.65f - it.centerLat) / 6.00f).coerceIn(0.1f, 0.9f) } ?: 0.48f

        val mapLeft = cx - mapW * 0.50f
        val mapTop = cy - mapH * 0.50f
        val pivotX = mapLeft + focusMapX * mapW
        val pivotY = mapTop + focusMapY * mapH

        canvas.save()
        if (!compactStickerMode) {
            val shiftX = (cx - pivotX) * easeZoom * 0.52f
            val shiftY = (cy - pivotY) * easeZoom * 0.52f
            canvas.translate(shiftX, shiftY)
            canvas.scale(camScale, camScale, pivotX, pivotY)
        }

        // Subtle emerald halo glow behind Bangladesh
        fillPaint.shader = RadialGradient(
            cx, cy, mapH * 0.62f,
            intArrayOf(
                Color.argb((a * 0.24f).toInt(), 46, 242, 167),
                Color.argb((a * 0.08f).toInt(), 6, 182, 212),
                Color.TRANSPARENT
            ),
            floatArrayOf(0f, 0.58f, 1f),
            Shader.TileMode.CLAMP
        )
        canvas.drawCircle(cx, cy, mapH * 0.62f, fillPaint)
        fillPaint.shader = null

        // Build and fill detailed Bangladesh silhouette
        buildDetailedBangladeshPath(cx, cy, mapW, mapH, mapPath)
        fillPaint.shader = LinearGradient(
            mapLeft, mapTop, mapLeft + mapW, mapTop + mapH,
            Color.argb((a * 0.94f).toInt(), 11, 61, 48),
            Color.argb((a * 0.96f).toInt(), 7, 36, 46),
            Shader.TileMode.CLAMP
        )
        canvas.drawPath(mapPath, fillPaint)
        fillPaint.shader = null

        // Clip internal details (division zones, 64 district dots, rivers) strictly inside Bangladesh
        canvas.save()
        canvas.clipPath(mapPath)

        // Draw subtle lat/lon grid inside country
        strokePaint.color = Color.argb((a * 0.16f).toInt(), 148, 163, 184)
        strokePaint.strokeWidth = 1f
        for (g in 1..5) {
            val gx = mapLeft + mapW * (g / 6f)
            val gy = mapTop + mapH * (g / 6f)
            canvas.drawLine(gx, mapTop, gx, mapTop + mapH, strokePaint)
            canvas.drawLine(mapLeft, gy, mapLeft + mapW, gy, strokePaint)
        }

        // Highlight active division glow sector
        val activeDiv = focusDistrict?.division ?: focusDivision
        if (activeDiv != null) {
            val dx = mapLeft + ((activeDiv.centerLon - 88.00f) / 4.70f) * mapW
            val dy = mapTop + ((26.65f - activeDiv.centerLat) / 6.00f) * mapH
            val divR = mapW * 0.26f
            fillPaint.shader = RadialGradient(
                dx, dy, divR,
                intArrayOf(
                    Color.argb((a * 0.48f).toInt(), Color.red(activeDiv.accentColor), Color.green(activeDiv.accentColor), Color.blue(activeDiv.accentColor)),
                    Color.TRANSPARENT
                ),
                null,
                Shader.TileMode.CLAMP
            )
            canvas.drawCircle(dx, dy, divR, fillPaint)
            fillPaint.shader = null
        }

        // Padma, Jamuna & Meghna river network
        strokePaint.color = Color.argb((a * 0.52f).toInt(), 56, 189, 248)
        strokePaint.strokeWidth = (stageSize * 0.0065f).coerceIn(1.5f, 4.0f)
        riverPath.reset()
        // Jamuna (north -> center)
        riverPath.moveTo(mapLeft + 0.36f * mapW, mapTop + 0.15f * mapH)
        riverPath.cubicTo(
            mapLeft + 0.38f * mapW, mapTop + 0.30f * mapH,
            mapLeft + 0.40f * mapW, mapTop + 0.41f * mapH,
            mapLeft + 0.43f * mapW, mapTop + 0.48f * mapH
        )
        // Padma (west -> confluence -> Bay)
        riverPath.moveTo(mapLeft + 0.10f * mapW, mapTop + 0.36f * mapH)
        riverPath.cubicTo(
            mapLeft + 0.26f * mapW, mapTop + 0.44f * mapH,
            mapLeft + 0.43f * mapW, mapTop + 0.48f * mapH,
            mapLeft + 0.56f * mapW, mapTop + 0.65f * mapH
        )
        // Meghna (NE -> confluence -> estuary)
        riverPath.moveTo(mapLeft + 0.80f * mapW, mapTop + 0.31f * mapH)
        riverPath.cubicTo(
            mapLeft + 0.66f * mapW, mapTop + 0.44f * mapH,
            mapLeft + 0.59f * mapW, mapTop + 0.56f * mapH,
            mapLeft + 0.62f * mapW, mapTop + 0.72f * mapH
        )
        canvas.drawPath(riverPath, strokePaint)

        // Subtle dots for all 64 districts across Bangladesh
        val dotR = (stageSize * 0.0052f).coerceIn(1.4f, 3.4f)
        BangladeshGeoAtlas.districts.forEach { dist ->
            val px = mapLeft + dist.mapX * mapW
            val py = mapTop + dist.mapY * mapH
            val isFocused = dist.id == focusDistrict?.id || extraDistricts.any { it.id == dist.id }
            fillPaint.color = if (isFocused) {
                Color.argb(a, 248, 113, 113)
            } else if (dist.division == activeDiv) {
                Color.argb((a * 0.82f).toInt(), 46, 242, 167)
            } else {
                Color.argb((a * 0.38f).toInt(), 186, 230, 253)
            }
            canvas.drawCircle(px, py, if (isFocused) dotR * 1.5f else dotR, fillPaint)
        }

        // Division names softly rendered across the 8 divisions (when not tiny thumbnail)
        if (!compactStickerMode) {
            textPaint.typeface = bengaliFace
            textPaint.textSize = (stageSize * 0.025f).coerceIn(9f, 20f)
            BdDivision.entries.forEach { div ->
                val dx = mapLeft + ((div.centerLon - 88.00f) / 4.70f) * mapW
                val dy = mapTop + ((26.65f - div.centerLat) / 6.00f) * mapH
                val isSel = div == activeDiv
                textPaint.color = if (isSel) {
                    Color.argb((a * 0.96f).toInt(), 255, 255, 255)
                } else {
                    Color.argb((a * 0.48f).toInt(), 203, 213, 225)
                }
                canvas.drawText(div.bnName.replace(" বিভাগ", ""), dx, dy + stageSize * 0.014f, textPaint)
            }
        }
        canvas.restore()

        // Crisp neon emerald Bangladesh border stroke + outer glow
        strokePaint.color = Color.argb((a * 0.32f).toInt(), 46, 242, 167)
        strokePaint.strokeWidth = (stageSize * 0.015f).coerceIn(4f, 10f)
        canvas.drawPath(mapPath, strokePaint)
        strokePaint.color = Color.argb(a, 46, 242, 167)
        strokePaint.strokeWidth = (stageSize * 0.0055f).coerceIn(1.8f, 4.2f)
        canvas.drawPath(mapPath, strokePaint)

        // Draw connecting animated arcs when multiple districts are mentioned
        val pinTargets = buildList {
            if (focusDistrict != null) add(focusDistrict)
            extraDistricts.forEach { d -> if (none { it.id == d.id }) add(d) }
        }
        if (pinTargets.size >= 2) {
            val p0 = pinTargets[0]
            val x0 = mapLeft + p0.mapX * mapW
            val y0 = mapTop + p0.mapY * mapH
            dashPaint.color = Color.argb((a * 0.88f).toInt(), 250, 204, 21)
            dashPaint.strokeWidth = (stageSize * 0.005f).coerceIn(1.8f, 3.6f)
            for (k in 1 until pinTargets.size) {
                val pk = pinTargets[k]
                val xk = mapLeft + pk.mapX * mapW
                val yk = mapTop + pk.mapY * mapH
                riverPath.reset()
                riverPath.moveTo(x0, y0)
                riverPath.quadTo((x0 + xk) * 0.5f, minOf(y0, yk) - stageSize * 0.08f, xk, yk)
                canvas.drawPath(riverPath, dashPaint)
            }
        }

        // Draw pulsing radar rings + glowing GPS pins on target district(s)
        val targetsToPin = if (pinTargets.isNotEmpty()) {
            pinTargets
        } else {
            listOf(BangladeshGeoAtlas.districts.first()) // Dhaka capital pin on full-country view
        }
        targetsToPin.forEachIndexed { idx, dist ->
            val px = mapLeft + dist.mapX * mapW
            val py = mapTop + dist.mapY * mapH
            val isPrimary = idx == 0
            val pinColor = if (isPrimary) Color.rgb(239, 68, 68) else Color.rgb(250, 204, 21)

            // 2 expanding radar pulse rings
            for (ring in 0..1) {
                val rp = ((t * 1.15f + ring * 0.5f) % 1f)
                val rr = stageSize * (0.018f + rp * (if (isPrimary) 0.095f else 0.055f))
                strokePaint.color = Color.argb(((1f - rp) * a * 0.85f).toInt(), Color.red(pinColor), Color.green(pinColor), Color.blue(pinColor))
                strokePaint.strokeWidth = (stageSize * 0.0045f).coerceIn(1.5f, 3.2f)
                canvas.drawCircle(px, py, rr, strokePaint)
            }
            // Pin dot + teardrop
            val pr = stageSize * (if (isPrimary) 0.022f else 0.015f)
            fillPaint.color = Color.argb(a, Color.red(pinColor), Color.green(pinColor), Color.blue(pinColor))
            canvas.drawCircle(px, py - pr * 0.7f, pr, fillPaint)
            fillPaint.color = Color.argb(a, 255, 255, 255)
            canvas.drawCircle(px, py - pr * 0.7f, pr * 0.42f, fillPaint)

            // Crisp floating district tag pill
            val labelTxt = dist.bnName
            textPaint.typeface = headlineFace
            textPaint.textSize = (stageSize * (if (compactStickerMode) 0.068f else 0.036f)).coerceIn(10f, 28f)
            val tw = textPaint.measureText(labelTxt)
            val padX = textPaint.textSize * 0.55f
            val pillW = tw + padX * 2f
            val pillH = textPaint.textSize * 1.48f
            val pillY = (py - pr * 2.6f - pillH * 0.5f).coerceAtLeast(mapTop + pillH * 0.6f)
            rectF.set(px - pillW * 0.5f, pillY - pillH * 0.5f, px + pillW * 0.5f, pillY + pillH * 0.5f)
            fillPaint.color = Color.argb((a * 0.92f).toInt(), 9, 15, 26)
            canvas.drawRoundRect(rectF, pillH * 0.35f, pillH * 0.35f, fillPaint)
            strokePaint.color = Color.argb(a, Color.red(pinColor), Color.green(pinColor), Color.blue(pinColor))
            strokePaint.strokeWidth = 2f
            canvas.drawRoundRect(rectF, pillH * 0.35f, pillH * 0.35f, strokePaint)
            textPaint.color = Color.argb(a, 255, 255, 255)
            canvas.drawText(labelTxt, px, pillY + textPaint.textSize * 0.34f, textPaint)
        }

        canvas.restore()

        // Overlay HUD info pill at bottom when in full-stage scene mode
        if (!compactStickerMode) {
            val bannerTitle = headlineLabel.ifBlank {
                when {
                    focusDistrict != null -> "${focusDistrict.bnName} জেলা • ${focusDistrict.division.bnName}"
                    focusDivision != null -> focusDivision.bnName
                    else -> "বাংলাদেশ • ৬৪ জেলা ও ৮ বিভাগ"
                }
            }
            val bannerSub = subLabel.ifBlank {
                focusDistrict?.coordLabel ?: "23.81° N  90.41° E • BANGLADESH ATLAS"
            }
            val cardW = stageSize * 0.88f
            val cardH = stageSize * 0.155f
            val cardCy = cy + stageSize * 0.44f
            rectF.set(cx - cardW * 0.5f, cardCy - cardH * 0.5f, cx + cardW * 0.5f, cardCy + cardH * 0.5f)
            fillPaint.color = Color.argb((a * 0.90f).toInt(), 7, 15, 28)
            canvas.drawRoundRect(rectF, cardH * 0.28f, cardH * 0.28f, fillPaint)
            strokePaint.color = Color.argb((a * 0.82f).toInt(), 46, 242, 167)
            strokePaint.strokeWidth = 2.4f
            canvas.drawRoundRect(rectF, cardH * 0.28f, cardH * 0.28f, strokePaint)

            textPaint.typeface = headlineFace
            textPaint.textSize = (stageSize * 0.044f).coerceIn(14f, 34f)
            val m = textPaint.measureText(bannerTitle)
            if (m > cardW * 0.90f && m > 1f) textPaint.textSize *= (cardW * 0.90f / m)
            textPaint.color = Color.argb(a, 248, 250, 252)
            canvas.drawText(bannerTitle, cx, cardCy - cardH * 0.04f, textPaint)

            textPaint.typeface = monoFace
            textPaint.textSize = (stageSize * 0.028f).coerceIn(10f, 22f)
            textPaint.color = Color.argb((a * 0.88f).toInt(), 46, 242, 167)
            canvas.drawText(bannerSub, cx, cardCy + cardH * 0.30f, textPaint)
        }
    }

    /**
     * Renders Bangladesh Administration, Law Enforcement, Arrest, Court, Emergency & News Emoji Badges
     * with crisp glowing shield medallions + expressive emoji + Bengali badge title.
     */
    fun drawBdAdminNewsBadge(
        canvas: Canvas,
        cx: Float,
        cy: Float,
        sizePx: Float,
        catalogId: String,
        labelText: String,
        timeMs: Long,
        alpha: Int,
        typeface: Typeface
    ) {
        val a = alpha.coerceIn(0, 255)
        if (a <= 4 || sizePx <= 6f) return
        val t = timeMs / 1000f
        val pulse = 1f + 0.04f * sin(t * 4.2f)
        val r = sizePx * 0.44f * pulse

        val (emoji, accent, title) = resolveBdNewsBadgeVisual(catalogId, labelText)

        // Glowing radial halo
        fillPaint.shader = RadialGradient(
            cx, cy, r * 1.25f,
            intArrayOf(
                Color.argb((a * 0.40f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent)),
                Color.TRANSPARENT
            ),
            null,
            Shader.TileMode.CLAMP
        )
        canvas.drawCircle(cx, cy, r * 1.25f, fillPaint)
        fillPaint.shader = null

        // Dark broadcast medallion shield
        fillPaint.shader = LinearGradient(
            cx - r, cy - r, cx + r, cy + r,
            Color.argb((a * 0.96f).toInt(), 14, 24, 42),
            Color.argb((a * 0.96f).toInt(), 6, 12, 24),
            Shader.TileMode.CLAMP
        )
        canvas.drawCircle(cx, cy, r, fillPaint)
        fillPaint.shader = null

        // Rotating tactical dashed outer arc
        strokePaint.color = Color.argb((a * 0.88f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent))
        strokePaint.strokeWidth = (sizePx * 0.022f).coerceIn(2f, 5.5f)
        canvas.drawCircle(cx, cy, r * 0.95f, strokePaint)

        rectF.set(cx - r * 1.07f, cy - r * 1.07f, cx + r * 1.07f, cy + r * 1.07f)
        val deg = (t * 55f) % 360f
        strokePaint.color = Color.argb((a * 0.65f).toInt(), 255, 255, 255)
        strokePaint.strokeWidth = (sizePx * 0.012f).coerceIn(1.2f, 3f)
        canvas.drawArc(rectF, deg, 65f, false, strokePaint)
        canvas.drawArc(rectF, deg + 180f, 65f, false, strokePaint)

        // Large crisp expressive emoji icon centered in medallion
        textPaint.typeface = Typeface.DEFAULT
        textPaint.textSize = r * 0.92f
        textPaint.color = Color.argb(a, 255, 255, 255)
        canvas.drawText(emoji, cx, cy + r * 0.24f, textPaint)

        // Bengali news badge pill at bottom of medallion
        if (title.isNotBlank()) {
            textPaint.typeface = typeface
            textPaint.textSize = (sizePx * 0.125f).coerceIn(10f, 30f)
            val maxW = sizePx * 0.94f
            val tw = textPaint.measureText(title)
            if (tw > maxW && tw > 1f) textPaint.textSize *= (maxW / tw)
            val pillW = (textPaint.measureText(title) + textPaint.textSize * 1.1f).coerceAtMost(sizePx * 1.08f)
            val pillH = textPaint.textSize * 1.48f
            val pillY = cy + r * 0.88f
            rectF.set(cx - pillW * 0.5f, pillY - pillH * 0.5f, cx + pillW * 0.5f, pillY + pillH * 0.5f)
            fillPaint.color = Color.argb((a * 0.95f).toInt(), Color.red(accent), Color.green(accent), Color.blue(accent))
            canvas.drawRoundRect(rectF, pillH * 0.36f, pillH * 0.36f, fillPaint)
            textPaint.color = if (isBrightColor(accent)) Color.argb(a, 10, 14, 22) else Color.argb(a, 255, 255, 255)
            canvas.drawText(title, cx, pillY + textPaint.textSize * 0.34f, textPaint)
        }
    }

    private fun isBrightColor(c: Int): Boolean {
        val lum = 0.299f * Color.red(c) + 0.587f * Color.green(c) + 0.114f * Color.blue(c)
        return lum > 155f
    }

    private fun resolveBdNewsBadgeVisual(catalogId: String, label: String): Triple<String, Int, String> {
        val key = "$catalogId $label".lowercase()
        return when {
            key.contains("arrest") || key.contains("গ্রেপ্তার") || key.contains("হাতকড়া") -> Triple("🚔", Color.rgb(239, 68, 68), label.ifBlank { "গ্রেপ্তার" })
            key.contains("police") || key.contains("পুলিশ") || key.contains("থানা") || key.contains("ডিবি") -> Triple("👮", Color.rgb(37, 99, 235), label.ifBlank { "বাংলাদেশ পুলিশ" })
            key.contains("rab") || key.contains("র‍্যাব") || key.contains("র্যাব") -> Triple("🛡️", Color.rgb(15, 118, 110), label.ifBlank { "র‍্যাব অভিযান" })
            key.contains("pbi") || key.contains("পিবিআই") || key.contains("তদন্ত") -> Triple("🔍", Color.rgb(14, 165, 233), label.ifBlank { "পিবিআই তদন্ত" })
            key.contains("bgb") || key.contains("বিজিবি") || key.contains("সীমান্ত") -> Triple("🪖", Color.rgb(22, 163, 74), label.ifBlank { "বিজিবি সীমান্ত" })
            key.contains("army") || key.contains("সেনাবাহিনী") -> Triple("⭐", Color.rgb(21, 128, 61), label.ifBlank { "সেনাবাহিনী" })
            key.contains("navy") || key.contains("নৌবাহিনী") || key.contains("কোস্ট") -> Triple("⚓", Color.rgb(2, 132, 199), label.ifBlank { "নৌবাহিনী" })
            key.contains("airforce") || key.contains("বিমান বাহিনী") -> Triple("✈️", Color.rgb(56, 189, 248), label.ifBlank { "বিমান বাহিনী" })
            key.contains("court") || key.contains("আদালত") || key.contains("হাইকোর্ট") || key.contains("রায়") -> Triple("⚖️", Color.rgb(245, 158, 11), label.ifBlank { "আদালত ও রায়" })
            key.contains("secretariat") || key.contains("সচিবালয়") || key.contains("প্রশাসন") || key.contains("ডিসি") || key.contains("উপজেলা") -> Triple("🏛️", Color.rgb(46, 242, 167), label.ifBlank { "প্রশাসন" })
            key.contains("parliament") || key.contains("সংসদ") -> Triple("🏢", Color.rgb(16, 185, 129), label.ifBlank { "জাতীয় সংসদ" })
            key.contains("election") || key.contains("নির্বাচন") || key.contains("ভোট") -> Triple("🗳️", Color.rgb(168, 85, 247), label.ifBlank { "নির্বাচন কমিশন" })
            key.contains("acc") || key.contains("দুদক") || key.contains("দুর্নীতি") -> Triple("🚫", Color.rgb(220, 38, 38), label.ifBlank { "দুদক অভিযান" })
            key.contains("prison") || key.contains("কারাগার") || key.contains("রিমান্ড") || key.contains("আসামি") -> Triple("⛓️", Color.rgb(239, 68, 68), label.ifBlank { "কারাগার ও রিমান্ড" })
            key.contains("fire") || key.contains("ফায়ার") || key.contains("আগুন") -> Triple("🚒", Color.rgb(249, 115, 22), label.ifBlank { "ফায়ার সার্ভিস" })
            key.contains("999") || key.contains("জরুরি") -> Triple("🚨", Color.rgb(239, 68, 68), label.ifBlank { "৯৯৯ জরুরি সেবা" })
            key.contains("hospital") || key.contains("হাসপাতাল") || key.contains("অ্যাম্বুলেন্স") || key.contains("চিকিৎসা") -> Triple("🚑", Color.rgb(225, 29, 72), label.ifBlank { "হাসপাতাল ও চিকিৎসা" })
            key.contains("flood") || key.contains("বন্যা") || key.contains("ঘূর্ণিঝড়") || key.contains("আবহাওয়া") -> Triple("🌊", Color.rgb(6, 182, 212), label.ifBlank { "আবহাওয়া ও বন্যা" })
            key.contains("market") || key.contains("বাজার") || key.contains("টাকা") || key.contains("দাম") -> Triple("💰", Color.rgb(250, 204, 21), label.ifBlank { "বাজার দর ও অর্থনীতি" })
            key.contains("power") || key.contains("বিদ্যুৎ") || key.contains("গ্যাস") -> Triple("⚡", Color.rgb(234, 179, 8), label.ifBlank { "বিদ্যুৎ ও জ্বালানি" })
            key.contains("metro") || key.contains("পদ্মা") || key.contains("সেতু") || key.contains("সড়ক") -> Triple("🚆", Color.rgb(34, 211, 238), label.ifBlank { "যোগাযোগ ও অবকাঠামো" })
            key.contains("school") || key.contains("শিক্ষা") || key.contains("পরীক্ষা") -> Triple("🎓", Color.rgb(99, 102, 241), label.ifBlank { "শিক্ষা ও পরীক্ষা" })
            key.contains("remittance") || key.contains("প্রবাসী") || key.contains("বিমানবন্দর") -> Triple("🛫", Color.rgb(16, 185, 129), label.ifBlank { "প্রবাসী ও রেমিট্যান্স" })
            key.contains("farmer") || key.contains("কৃষি") || key.contains("ধান") -> Triple("🌾", Color.rgb(132, 204, 22), label.ifBlank { "কৃষি ও খাদ্য" })
            key.contains("case") || key.contains("মামলা") || key.contains("চার্জশিট") -> Triple("📋", Color.rgb(245, 158, 11), label.ifBlank { "মামলা ও চার্জশিট" })
            key.contains("drug") || key.contains("মাদক") -> Triple("💊", Color.rgb(225, 29, 72), label.ifBlank { "মাদক উদ্ধার" })
            key.contains("protest") || key.contains("বিক্ষোভ") || key.contains("আন্দোলন") -> Triple("📢", Color.rgb(249, 115, 22), label.ifBlank { "বিক্ষোভ ও সমাবেশ" })
            else -> Triple("🇧🇩", Color.rgb(46, 242, 167), label.ifBlank { "বাংলাদেশ নিউজ" })
        }
    }
}
