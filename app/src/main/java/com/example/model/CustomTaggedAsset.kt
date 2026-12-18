package com.example.model

import java.util.UUID

/**
 * Controls how a user-uploaded custom tagged asset is rendered on the video frame
 * during both manual insertion and offline auto-storyboard generation.
 */
enum class CustomAssetRole(
    val label: String,
    val bnLabel: String,
    val bnHint: String
) {
    LOGO_BADGE(
        label = "Logo",
        bnLabel = "লোগো",
        bnHint = "দলীয় বা প্রতিষ্ঠানের লোগো / PNG স্টিকার"
    ),
    PERSON_PORTRAIT(
        label = "Person",
        bnLabel = "ব্যক্তির ছবি",
        bnHint = "নাম ও পদবিসহ নিউজ ফটো-কার্ড"
    ),
    BACKGROUND_SCENE(
        label = "Backdrop",
        bnLabel = "ব্যাকগ্রাউন্ড",
        bnHint = "ফুল-ফ্রেম অ্যানিমেটেড ফুটেজ ছবি"
    )
}

/**
 * Offline user-uploaded photo or logo stored privately inside app storage
 * with custom Bengali/English trigger tags for automatic transcript matching.
 */
data class CustomTaggedAsset(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val subtitle: String = "",
    val imageUri: String,
    val role: CustomAssetRole = CustomAssetRole.LOGO_BADGE,
    val tags: List<String> = emptyList(),
    val preferredMotion: StickerMotion = StickerMotion.POP_SPRING,
    val defaultScale: Float = 1.45f,
    val enabled: Boolean = true,
    val createdAtMs: Long = System.currentTimeMillis()
)

private val CUSTOM_TAG_SPLIT_REGEX = Regex("""[,،;।\n]+""")

/**
 * Splits a user-entered tag string (Bengali/English) separated by commas,
 * semicolons, Bengali dari, or newlines into clean deduplicated tags.
 */
fun parseCustomAssetTags(raw: String): List<String> {
    if (raw.isBlank()) return emptyList()
    val seen = LinkedHashSet<String>()
    val result = ArrayList<String>()
    for (part in raw.split(CUSTOM_TAG_SPLIT_REGEX)) {
        val cleaned = part.trim().replace(Regex("""\s+"""), " ")
        if (cleaned.length >= 2) {
            val key = cleaned.lowercase()
                .replace("য়", "য়")
                .replace("ী", "ি")
                .replace("ূ", "ু")
            if (seen.add(key)) {
                result.add(cleaned)
            }
        }
    }
    return result
}
