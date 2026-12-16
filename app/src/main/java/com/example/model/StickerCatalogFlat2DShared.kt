package com.example.model

/**
 * Shared low-memory 42-variant palette/motion generator for 42,500+ Flat-Vector & Advanced 2D elements
 * across StickerCatalogPart46..Part49.
 * Reuses a single immutable `keywords` List reference per seed across all 42 variants so
 * heap footprint and GC pressure stay tiny on 1-2GB RAM Android phones.
 */
internal object StickerCatalogFlat2DShared {

    data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val baseKind: AnimatedStickerKind,
        val emblem: String,
        val bg: String,
        val kw: List<String>,
        val category: StickerCategory? = null
    )

    data class VariantSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
        val pColor: Long,
        val aColor: Long,
        val motion: StickerMotion
    )

    val variants42: List<VariantSpec> = listOf(
        VariantSpec("fv01_emerald", "Flat Emerald", "এমারেল্ড", 0xFF10B981L, 0xFFF59E0BL, StickerMotion.POP_SPRING),
        VariantSpec("fv02_amber", "Flat Amber", "অ্যাম্বার", 0xFFF59E0BL, 0xFF10B981L, StickerMotion.PULSE),
        VariantSpec("fv03_sky", "Flat Sky", "স্কাই", 0xFF38BDF8L, 0xFFFACC15L, StickerMotion.GLIDE_RISE),
        VariantSpec("fv04_coral", "Flat Coral", "কোরাল", 0xFFEF4444L, 0xFFF59E0BL, StickerMotion.BOUNCE),
        VariantSpec("fv05_mint", "Flat Mint", "মিন্ট", 0xFF34D399L, 0xFF0F4C3AL, StickerMotion.FLOAT),
        VariantSpec("fv06_cobalt", "Flat Cobalt", "কোবাল্ট", 0xFF2563EBL, 0xFF34D399L, StickerMotion.ZOOM_SLAM),
        VariantSpec("fv07_gold", "Flat Gold", "গোল্ড", 0xFFFACC15L, 0xFF0F766EL, StickerMotion.POP_SPRING),
        VariantSpec("fv08_teal", "Flat Teal", "টিল", 0xFF14B8A6L, 0xFFF59E0BL, StickerMotion.PULSE),
        VariantSpec("fv09_violet", "Flat Violet", "বেগুনি", 0xFF8B5CF6L, 0xFF34D399L, StickerMotion.FLOAT),
        VariantSpec("fv10_rose", "Flat Rose", "গোলাপি", 0xFFF43F5EL, 0xFFFACC15L, StickerMotion.BOUNCE),
        VariantSpec("fv11_lime", "Flat Lime", "লাইম", 0xFF84CC16L, 0xFF0F4C3AL, StickerMotion.GLIDE_RISE),
        VariantSpec("fv12_cyan", "Flat Cyan", "সায়ান", 0xFF06B6D4L, 0xFFF59E0BL, StickerMotion.SPIN_ORBIT),
        VariantSpec("fv13_indigo", "Flat Indigo", "ইন্ডিগো", 0xFF6366F1L, 0xFF38BDF8L, StickerMotion.SWING_PENDULUM),
        VariantSpec("fv14_orange", "Flat Tangerine", "কমলা", 0xFFF97316L, 0xFFFEF3C7L, StickerMotion.POP_SPRING),
        VariantSpec("fv15_jade", "Flat Jade", "জেড", 0xFF059669L, 0xFFA7F3D0L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("fv16_slate", "Flat Slate", "স্লেট", 0xFF475569L, 0xFFFACC15L, StickerMotion.WIGGLE_JELLY),
        VariantSpec("fv17_crimson", "Flat Crimson", "লাল", 0xFFDC2626L, 0xFFFDE047L, StickerMotion.SHAKE),
        VariantSpec("fv18_ochre", "Flat Ochre", "গেরুয়া", 0xFFD97706L, 0xFF34D399L, StickerMotion.FLOAT),
        VariantSpec("fv19_aqua", "Flat Aqua", "অ্যাকোয়া", 0xFF22D3EEL, 0xFF1E3A8AL, StickerMotion.FLY_ACROSS),
        VariantSpec("fv20_sage", "Flat Sage", "সেজ", 0xFF65A30DL, 0xFFFEF08AL, StickerMotion.PULSE),
        VariantSpec("fv21_plum", "Flat Plum", "প্লাম", 0xFFA855F7L, 0xFFF59E0BL, StickerMotion.BOUNCE),
        VariantSpec("fv22_bronze", "Flat Bronze", "ব্রোঞ্জ", 0xFFB45309L, 0xFF38BDF8L, StickerMotion.GLIDE_RISE),
        VariantSpec("fv23_marine", "Flat Marine", "মেরিন", 0xFF0284C7L, 0xFFA7F3D0L, StickerMotion.POP_SPRING),
        VariantSpec("fv24_forest", "Flat Forest", "ফরেস্ট", 0xFF1E4D3BL, 0xFFFBBF24L, StickerMotion.FLOAT),
        VariantSpec("fv25_magenta", "Flat Magenta", "ম্যাজেন্টা", 0xFFEC4899L, 0xFF34D399L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("fv26_sun", "Flat Sunburst", "সূর্য", 0xFFEAB308L, 0xFF0F172AL, StickerMotion.SPIN_ORBIT),
        VariantSpec("fv27_steel", "Flat Steel", "স্টিল", 0xFF64748BL, 0xFF38BDF8L, StickerMotion.SWING_PENDULUM),
        VariantSpec("fv28_ruby", "Flat Ruby", "রুবি", 0xFFE11D48L, 0xFFFDE047L, StickerMotion.ZOOM_SLAM),
        VariantSpec("fv29_pine", "Flat Pine", "পাইন", 0xFF047857L, 0xFFF59E0BL, StickerMotion.BOUNCE),
        VariantSpec("fv30_azure", "Flat Azure", "আজুর", 0xFF3B82F6L, 0xFFFACC15L, StickerMotion.FLY_ACROSS),
        VariantSpec("fv31_sand", "Flat Cream Sand", "ক্রিম", 0xFFFDE68AL, 0xFF0F4C3AL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("fv32_neon", "Flat Vector Glow", "গ্লো", 0xFF2DD4BFL, 0xFFF43F5EL, StickerMotion.POP_SPRING),
        VariantSpec("fv33_coral_dark", "Studio Coral", "স্টুডিও কোরাল", 0xFFFB7185L, 0xFF0F172AL, StickerMotion.PULSE),
        VariantSpec("fv34_arctic", "Arctic Cyan", "আর্কটিক", 0xFF67E8F9L, 0xFF0E7490L, StickerMotion.GLIDE_RISE),
        VariantSpec("fv35_mustard", "Editorial Mustard", "সরিষা", 0xFFCA8A04L, 0xFFFEF9C3L, StickerMotion.POP_SPRING),
        VariantSpec("fv36_turquoise", "Turquoise Ink", "ফিরোজা", 0xFF0D9488L, 0xFF99F6E4L, StickerMotion.FLOAT),
        VariantSpec("fv37_cherry", "Breaking Cherry", "চেরি", 0xFFBE123CL, 0xFFFDA4AFL, StickerMotion.ZOOM_SLAM),
        VariantSpec("fv38_lavend", "Soft Lavender", "ল্যাভেন্ডার", 0xFFC084FCL, 0xFF3B0764L, StickerMotion.SWING_PENDULUM),
        VariantSpec("fv39_moss", "Olive Moss", "অলিভ", 0xFF4D7C0FL, 0xFFD9F99DL, StickerMotion.BOUNCE),
        VariantSpec("fv40_electric", "Electric Blue", "ইলেকট্রিক", 0xFF0EA5E9L, 0xFFFDE047L, StickerMotion.SPIN_ORBIT),
        VariantSpec("fv41_copper", "Copper Tone", "তাম্র", 0xFFEA580CL, 0xFFFED7AAL, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("fv42_obsidian", "Ink Obsidian", "অবসিডিয়ান", 0xFF334155L, 0xFF34D399L, StickerMotion.WIGGLE_JELLY)
    )

    fun expandSeeds(
        prefix: String,
        seeds: List<SeedSpec>,
        category: StickerCategory = StickerCategory.FLAT_VECTOR_2D
    ): List<StickerCatalogEntry> {
        val out = ArrayList<StickerCatalogEntry>(seeds.size * variants42.size)
        for (i in seeds.indices) {
            val s = seeds[i]
            val sharedKw = s.kw
            for (j in variants42.indices) {
                val v = variants42[j]
                out.add(
                    StickerCatalogEntry(
                        id = "${prefix}_${s.key}_${v.key}",
                        title = "${s.title} (${v.title})",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = s.category ?: category,
                        baseKind = s.baseKind,
                        badgeStyle = StickerBadgeStyle.HUD_EMBLEM,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = sharedKw
                    )
                )
            }
        }
        return out
    }

    /**
     * Ultra-lightweight 12-variant expansion (3.5x smaller heap than 42-variant expansion)
     * for mega real-world entity packs (all 195 countries, 64 districts, cities, vehicles, emergencies).
     * Reuses each seed's immutable keywords list reference so RAM usage stays minimal on 1-2GB phones.
     */
    private val compactIndices = intArrayOf(0, 1, 2, 3, 5, 6, 7, 8, 11, 13, 16, 27)

    fun expandCompactSeeds(
        prefix: String,
        seeds: List<SeedSpec>,
        category: StickerCategory = StickerCategory.FLAT_VECTOR_2D
    ): List<StickerCatalogEntry> {
        val out = ArrayList<StickerCatalogEntry>(seeds.size * compactIndices.size)
        for (i in seeds.indices) {
            val s = seeds[i]
            val sharedKw = s.kw
            val resolvedCat = s.category ?: category
            for (k in compactIndices.indices) {
                val v = variants42[compactIndices[k]]
                out.add(
                    StickerCatalogEntry(
                        id = "${prefix}_${s.key}_${v.key}",
                        title = "${s.title} (${v.title})",
                        bnTitle = "${s.bnTitle} (${v.bnTitle})",
                        category = resolvedCat,
                        baseKind = s.baseKind,
                        badgeStyle = StickerBadgeStyle.HUD_EMBLEM,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = sharedKw
                    )
                )
            }
        }
        return out
    }
}
