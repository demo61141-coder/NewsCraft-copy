package com.example.model

/**
 * 3,222 Fact Explainer 2D Elements (Part A — Geopolitics, Defense, History, Archives & Investigations):
 * - 6 Animated Full-Frame Dark Explainer Backdrops (with corner viewfinder brackets & grids)
 * - 16 Curated Hero Animated 2D Explainer Vectors (one for each universal FACT_* primitive)
 * - 100 Geopolitical, Defense, Historical & Investigative Seeds × 32 Palette/Motion Variants = 3,200
 */
object StickerCatalogPart40 {

    private data class SeedSpec(
        val key: String,
        val title: String,
        val bnTitle: String,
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
        val motion: StickerMotion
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
                        category = StickerCategory.FACT_EXPLAINER_2D,
                        baseKind = s.baseKind,
                        emblem = s.emblem,
                        primaryArgb = v.pColor,
                        accentArgb = v.aColor,
                        motion = v.motion,
                        sceneBgTheme = s.bg,
                        keywords = s.kw + listOf(v.key)
                    )
                )
            }
        }
        return out
    }

    internal val heroBackdrops: List<StickerCatalogEntry> = listOf(
        bgEntry(
            id = "p40_bg_fact_tactical_grid_mint",
            title = "Tactical Dotted Grid Mint",
            bnTitle = "ট্যাকটিক্যাল মিন্ট গ্রিড",
            baseKind = AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID,
            themeId = "BG_FACT_TACTICAL_GRID_MINT",
            primaryArgb = 0xFF0A1219L,
            accentArgb = 0xFF2EF2A7L,
            keywords = listOf("fact grid mint", "tactical backdrop", "ট্যাকটিক্যাল গ্রিড", "ডার্ক গ্রিড ব্যাকগ্রাউন্ড")
        ),
        bgEntry(
            id = "p40_bg_fact_archive_olive_gold",
            title = "Archive Olive Gold Grid",
            bnTitle = "ইতিহাস আর্কাইভ গ্রিড",
            baseKind = AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER,
            themeId = "BG_FACT_ARCHIVE_OLIVE_GOLD",
            primaryArgb = 0xFF14150EL,
            accentArgb = 0xFFFBBF24L,
            keywords = listOf("archive olive grid", "history backdrop", "আর্কাইভ গ্রিড", "ইতিহাস ব্যাকগ্রাউন্ড")
        ),
        bgEntry(
            id = "p40_bg_fact_expose_spotlight_red",
            title = "Expose Overhead Spotlight",
            bnTitle = "এক্সপোজ স্পটলাইট",
            baseKind = AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP,
            themeId = "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            primaryArgb = 0xFF0E0F14L,
            accentArgb = 0xFFEF4444L,
            keywords = listOf("expose spotlight", "conical beam backdrop", "এক্সপোজ স্পটলাইট", "ডার্ক স্পটলাইট")
        ),
        bgEntry(
            id = "p40_bg_fact_satellite_radar_map",
            title = "Satellite Radar Map",
            bnTitle = "স্যাটেলাইট রাডার ম্যাপ",
            baseKind = AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL,
            themeId = "BG_FACT_SATELLITE_RADAR_MAP",
            primaryArgb = 0xFF071117L,
            accentArgb = 0xFF10B981L,
            keywords = listOf("satellite radar map", "airspace map", "রাডার ম্যাপ", "আকাশসীমা রাডার")
        ),
        bgEntry(
            id = "p40_bg_fact_blueprint_schematic",
            title = "Defense Blueprint Schematic",
            bnTitle = "ব্লুপ্রিন্ট স্কিম্যাটিক",
            baseKind = AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK,
            themeId = "BG_FACT_BLUEPRINT_SCHEMATIC",
            primaryArgb = 0xFF0A1626L,
            accentArgb = 0xFF38BDF8L,
            keywords = listOf("blueprint schematic", "engineering grid", "ব্লুপ্রিন্ট ব্যাকগ্রাউন্ড", "স্কিম্যাটিক গ্রিড")
        ),
        bgEntry(
            id = "p40_bg_fact_midnight_window_moon",
            title = "Midnight Arched Moon Window",
            bnTitle = "রাত ৩টা জ্যোৎস্না জানালা",
            baseKind = AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR,
            themeId = "BG_FACT_MIDNIGHT_WINDOW_MOON",
            primaryArgb = 0xFF0B1028L,
            accentArgb = 0xFFFDE68AL,
            keywords = listOf("midnight moon window", "tahajjud backdrop", "তাহাজ্জুদ জানালা", "রাত তিনটা আকাশ")
        )
    )

    internal val heroStickers: List<StickerCatalogEntry> = listOf(
        sEntry(
            id = "p40_hero_checklist_2x2",
            title = "2x2 Capability Checklist",
            bnTitle = "সক্ষমতা চেকলিস্ট গ্রিড",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID,
            emblem = "2X2",
            primaryArgb = 0xFF2EF2A7L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_FACT_TACTICAL_GRID_MINT",
            keywords = listOf("সক্ষমতা চেকলিস্ট", "অরক্ষিত আকাশ", "২x২ গ্রিড", "ঘাটতি তালিকা", "capability checklist")
        ),
        sEntry(
            id = "p40_hero_puppet_strings",
            title = "Puppet Strings Control",
            bnTitle = "কলকাঠি ও সুতো নিয়ন্ত্রণ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL,
            emblem = "CTRL",
            primaryArgb = 0xFF2EF2A7L,
            accentArgb = 0xFFF97316L,
            motion = StickerMotion.SWING_PENDULUM,
            sceneBgTheme = "BG_FACT_SATELLITE_RADAR_MAP",
            keywords = listOf("কলকাঠি", "সুতো কাটা", "পুতুল নাচ", "আধিপত্যবাদ", "puppet strings", "proxy control")
        ),
        sEntry(
            id = "p40_hero_chained_document",
            title = "Chained Treaty Document",
            bnTitle = "শিকলবন্দি চুক্তি দলিল",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL,
            emblem = "SEAL",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.SHAKE,
            sceneBgTheme = "BG_FACT_ARCHIVE_OLIVE_GOLD",
            keywords = listOf("শিকলবন্দি", "গোলামির", "মৈত্রী", "শিকলবন্দি চুক্তি", "মৈত্রী চুক্তি", "গোলামির চুক্তি", "গোপন শর্ত", "chained treaty")
        ),
        sEntry(
            id = "p40_hero_surveillance_eye",
            title = "Surveillance Witness Eye",
            bnTitle = "নজরদারি ও সাক্ষীর চোখ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN,
            emblem = "EYE",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_FACT_ARCHIVE_OLIVE_GOLD",
            keywords = listOf("গোপন নজরদারি", "সাক্ষীর চোখ", "জবানবন্দি", "নজরদারি স্ক্যান", "surveillance eye")
        ),
        sEntry(
            id = "p40_hero_people_matrix",
            title = "Crimson Silhouette Matrix",
            bnTitle = "হতাহত মানব ম্যাট্রিক্স",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT,
            emblem = "34+",
            primaryArgb = 0xFFEF4444L,
            accentArgb = 0xFF2EF2A7L,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_FACT_TACTICAL_GRID_MINT",
            keywords = listOf("কাঁটাতার", "৩৪ জন", "মানব ম্যাট্রিক্স", "হতাহতের হিসাব", "silhouette matrix")
        ),
        sEntry(
            id = "p40_hero_podium_briefing",
            title = "Podium Briefing Speaker",
            bnTitle = "পোডিয়াম ব্রিফিং বক্তা",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES,
            emblem = "MIC",
            primaryArgb = 0xFF2EF2A7L,
            accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.BOUNCE,
            sceneBgTheme = "BG_FACT_TACTICAL_GRID_MINT",
            keywords = listOf("পোডিয়াম ব্রিফিং", "প্রেস বিবৃতি", "আশ্বাস বাণী", "কূটনৈতিক বক্তব্য", "podium briefing")
        ),
        sEntry(
            id = "p40_hero_strategy_3step",
            title = "3-Step Strategy Stack",
            bnTitle = "৩ ধাপের কৌশল কার্ড",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK,
            emblem = "1-2-3",
            primaryArgb = 0xFF2EF2A7L,
            accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.GLIDE_RISE,
            sceneBgTheme = "BG_FACT_BLUEPRINT_SCHEMATIC",
            keywords = listOf("তিন ধাপের কৌশল", "রোডম্যাপ ধাপ", "রণকৌশল পরিকল্পনা", "মহাপরিকল্পনা", "strategy steps")
        ),
        sEntry(
            id = "p40_hero_equation_board",
            title = "Money Multiplier Equation",
            bnTitle = "আয়ের গুণফল সমীকরণ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD,
            emblem = "৳×N",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFF2EF2A7L,
            motion = StickerMotion.POP_SPRING,
            sceneBgTheme = "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            keywords = listOf("হিসাবটা করুন", "গুণফল সমীকরণ", "কোটি টাকার ব্যবসা", "অঙ্কটা দেখুন", "equation multiplier")
        ),
        sEntry(
            id = "p40_hero_fishing_hook",
            title = "Fishing Hook Coin Trap",
            bnTitle = "বড়শি ও লোভের ফাঁদ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP,
            emblem = "TRAP",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.SWING_PENDULUM,
            sceneBgTheme = "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            keywords = listOf("বড়শি", "লোভের ফাঁদ", "প্রতারণার টোপ", "ফ্রি সেমিনার ফাঁদ", "bait trap")
        ),
        sEntry(
            id = "p40_hero_live_phone_hype",
            title = "Hype Course Phone Screen",
            bnTitle = "কোর্স বিক্রির হাইপ স্ক্রিন",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_LIVE_PHONE_HYPE_SCREEN,
            emblem = "HYPE",
            primaryArgb = 0xFFEF4444L,
            accentArgb = 0xFFFBBF24L,
            motion = StickerMotion.ZOOM_SLAM,
            sceneBgTheme = "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            keywords = listOf("কোর্স বেচবে", "ভুয়া কোর্স", "ডিজিটাল লালসালু", "হাইপ অফার", "hype course")
        ),
        sEntry(
            id = "p40_hero_split_pro_con",
            title = "Truth vs Myth Split",
            bnTitle = "সত্য বনাম মিথ্যা ভাগ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER,
            emblem = "✓|✕",
            primaryArgb = 0xFF2EF2A7L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.PULSE,
            sceneBgTheme = "BG_FACT_TACTICAL_GRID_MINT",
            keywords = listOf("সত্য বনাম মিথ্যা", "পার্থক্য দেখুন", "বাস্তবতা বনাম স্বপ্ন", "দাবি বনাম বাস্তবতা", "truth versus myth")
        ),
        sEntry(
            id = "p40_hero_clock_coin",
            title = "Clock Raining Coins",
            bnTitle = "সময়ের বিনিময়ে অর্থ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE,
            emblem = "TIME",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFF38BDF8L,
            motion = StickerMotion.SPIN_ORBIT,
            sceneBgTheme = "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            keywords = listOf("ঘণ্টায় আয়", "সময়ের মূল্য", "রাতারাতি ধনী", "ঘড়ি ও কয়েন", "time coin exchange")
        ),
        sEntry(
            id = "p40_hero_year_timeline",
            title = "Year Span Timeline Slider",
            bnTitle = "সাল ভিত্তিক সময়রেখা",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER,
            emblem = "YEAR",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFF2EF2A7L,
            motion = StickerMotion.FLOAT,
            sceneBgTheme = "BG_FACT_ARCHIVE_OLIVE_GOLD",
            keywords = listOf("১৯৭১ থেকে", "৫০ বছর ধরে", "সাল ভিত্তিক", "কালক্রম স্লাইডার", "year span slider")
        ),
        sEntry(
            id = "p40_hero_cargo_logistics",
            title = "Border Freight Rail Flow",
            bnTitle = "সীমান্ত বগি ও কার্গো প্রবাহ",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW,
            emblem = "200+",
            primaryArgb = 0xFFFBBF24L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.FLY_ACROSS,
            sceneBgTheme = "BG_FACT_ARCHIVE_OLIVE_GOLD",
            keywords = listOf("২০০ বগি", "মালবাহী ট্রেন", "অস্ত্র স্থানান্তর", "সীমান্ত গেট পার", "freight rail border")
        ),
        sEntry(
            id = "p40_hero_burning_archive",
            title = "Burning Secret Archive",
            bnTitle = "জ্বলন্ত গোপন নথিপত্র",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES,
            emblem = "FILE",
            primaryArgb = 0xFFF97316L,
            accentArgb = 0xFFEF4444L,
            motion = StickerMotion.SHAKE,
            sceneBgTheme = "BG_FACT_ARCHIVE_OLIVE_GOLD",
            keywords = listOf("নথি ধ্বংস", "ফাইল পোড়ানো", "প্রমাণ গায়েব", "গোপন আর্কাইভ", "burning archive")
        ),
        sEntry(
            id = "p40_hero_tahajjud_moon",
            title = "Tahajjud Midnight Noor",
            bnTitle = "রাত ৩টায় তাহাজ্জুদের নূর",
            category = StickerCategory.FACT_EXPLAINER_2D,
            baseKind = AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR,
            emblem = "NOOR",
            primaryArgb = 0xFFFDE68AL,
            accentArgb = 0xFF93C5FDL,
            motion = StickerMotion.GLIDE_RISE,
            sceneBgTheme = "BG_FACT_MIDNIGHT_WINDOW_MOON",
            keywords = listOf("রাত ৩টা", "রাত তিনটা", "গভীর রাতের দোয়া", "তাহাজ্জুদের নূর", "tahajjud moonlight")
        )
    )

    private val variants32: List<VariantSpec> = listOf(
        VariantSpec("mint_hud", "Mint HUD", "মিন্ট হাড", 0xFF2EF2A7L, 0xFF38BDF8L, StickerMotion.POP_SPRING),
        VariantSpec("emerald_tac", "Emerald Tactical", "এমারেল্ড", 0xFF10B981L, 0xFF6EE7B7L, StickerMotion.FLOAT),
        VariantSpec("amber_arch", "Amber Archive", "অ্যাম্বার", 0xFFFBBF24L, 0xFFF59E0BL, StickerMotion.PULSE),
        VariantSpec("gold_foil", "Gold Dossier", "সোনালি নথি", 0xFFEAB308L, 0xFFFEF08AL, StickerMotion.GLIDE_RISE),
        VariantSpec("crimson_alert", "Crimson Alert", "লাল সতর্কতা", 0xFFEF4444L, 0xFFFCA5A5L, StickerMotion.SHAKE),
        VariantSpec("scarlet_slam", "Scarlet Expose", "স্কারলেট", 0xFFDC2626L, 0xFFFBBF24L, StickerMotion.ZOOM_SLAM),
        VariantSpec("cyan_radar", "Cyan Radar", "সায়ান রাডার", 0xFF06B6D4L, 0xFF2EF2A7L, StickerMotion.SPIN_ORBIT),
        VariantSpec("sky_blueprint", "Sky Blueprint", "ব্লুপ্রিন্ট", 0xFF38BDF8L, 0xFFBAE6FDL, StickerMotion.FLOAT),
        VariantSpec("cobalt_strat", "Cobalt Strategy", "কোবাল্ট", 0xFF3B82F6L, 0xFF60A5FAL, StickerMotion.POP_SPRING),
        VariantSpec("indigo_night", "Indigo Night", "ইন্ডিগো রাত", 0xFF6366F1L, 0xFFC7D2FEL, StickerMotion.GLIDE_RISE),
        VariantSpec("violet_intel", "Violet Intel", "ভায়োলেট", 0xFF8B5CF6L, 0xFFDDD6FEL, StickerMotion.PULSE),
        VariantSpec("rose_breach", "Rose Breach", "রোজ অ্যালার্ট", 0xFFF43F5EL, 0xFFFDA4AFL, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("orange_ember", "Orange Ember", "অগ্নিশিখা", 0xFFF97316L, 0xFFFED7AAL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("teal_scan", "Teal Scanner", "টিল স্ক্যান", 0xFF14B8A6L, 0xFF99F6E4L, StickerMotion.FLY_ACROSS),
        VariantSpec("lime_signal", "Lime Signal", "লাইম সিগন্যাল", 0xFF84CC16L, 0xFFD9F99DL, StickerMotion.BOUNCE),
        VariantSpec("slate_mono", "Slate Classified", "গোপনীয় স্লেট", 0xFF94A3B8L, 0xFFE2E8F0L, StickerMotion.FLOAT),
        VariantSpec("mint_pend", "Mint Swing", "মিন্ট সুইং", 0xFF34D399L, 0xFFEF4444L, StickerMotion.SWING_PENDULUM),
        VariantSpec("amber_slam", "Amber Impact", "অ্যাম্বার স্ল্যাম", 0xFFD97706L, 0xFFFDE68AL, StickerMotion.ZOOM_SLAM),
        VariantSpec("red_pulse", "Red Heartbeat", "রেড পালস", 0xFFB91C1CL, 0xFFF87171L, StickerMotion.HEARTBEAT_DOUBLE),
        VariantSpec("ice_vector", "Ice Vector", "আইস ভেক্টর", 0xFF67E8F9L, 0xFFE0F2FEL, StickerMotion.GLIDE_RISE),
        VariantSpec("olive_doc", "Olive History", "অলিভ ইতিহাস", 0xFFA3E635L, 0xFFFBBF24L, StickerMotion.FLOAT),
        VariantSpec("brass_seal", "Brass Seal", "পিতল সিল", 0xFFCA8A04L, 0xFFFEF3C7L, StickerMotion.POP_SPRING),
        VariantSpec("coral_warn", "Coral Warning", "কোরাল ওয়ার্নিং", 0xFFFB7185L, 0xFFFDE047L, StickerMotion.SHAKE),
        VariantSpec("azure_ops", "Azure Ops", "অ্যাজিউর অপস", 0xFF0EA5E9L, 0xFF2EF2A7L, StickerMotion.FLY_ACROSS),
        VariantSpec("purple_myth", "Purple Myth", "পার্পল মিথ", 0xFFA855F7L, 0xFFF472B6L, StickerMotion.SWING_PENDULUM),
        VariantSpec("noor_gold", "Noor Gold", "নূর সোনালি", 0xFFFDE68AL, 0xFF93C5FDL, StickerMotion.GLIDE_RISE),
        VariantSpec("steel_grid", "Steel Grid", "স্টিল গ্রিড", 0xFFCBD5E1L, 0xFF38BDF8L, StickerMotion.PULSE),
        VariantSpec("copper_file", "Copper Archive", "তামা আর্কাইভ", 0xFFEA580CL, 0xFFFBBF24L, StickerMotion.BOUNCE),
        VariantSpec("neon_verdict", "Neon Verdict", "নিয়ন রায়", 0xFF22D3EEL, 0xFFF43F5EL, StickerMotion.ZOOM_SLAM),
        VariantSpec("jade_truth", "Jade Truth", "জেড সত্য", 0xFF059669L, 0xFFA7F3D0L, StickerMotion.POP_SPRING),
        VariantSpec("ruby_fact", "Ruby Fact", "রুবি ফ্যাক্ট", 0xFFE11D48L, 0xFFFEF08AL, StickerMotion.WIGGLE_JELLY),
        VariantSpec("silver_orbit", "Silver Orbit", "সিলভার অরবিট", 0xFFE2E8F0L, 0xFF2EF2A7L, StickerMotion.SPIN_ORBIT)
    )

    private val seeds100: List<SeedSpec> = listOf(
        // Geopolitics & Air Defense (1..25)
        SeedSpec("airspace_gap", "Airspace Defense Gap", "আকাশ প্রতিরক্ষা ঘাটতি", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "AIR", "BG_FACT_TACTICAL_GRID_MINT", listOf("airspace gap", "আকাশ ঘাটতি")),
        SeedSpec("sam_shield", "SAM Missile Shield", "স্যাম মিসাইল ঢাল", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "SAM", "BG_FACT_SATELLITE_RADAR_MAP", listOf("sam shield", "স্যাম ব্যাটারি")),
        SeedSpec("awacs_eye", "AWACS Early Warning", "আওয়াক্স নজরদারি", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "AWC", "BG_FACT_SATELLITE_RADAR_MAP", listOf("awacs scan", "আওয়াক্স রাডার")),
        SeedSpec("bvr_range", "BVR Combat Range", "বিভিআর পাল্লা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "BVR", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("bvr range", "বিভিআর ক্ষেপণাস্ত্র")),
        SeedSpec("mig_retrofit", "Legacy Jet Status", "পুরোনো যুদ্ধবিমান", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "JET", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("mig29 status", "মিগ২৯ বহর")),
        SeedSpec("j10c_spec", "4.5 Gen Fighter Plan", "আধুনিক ফাইটার প্ল্যান", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "GEN4", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("j10c plan", "জে১০সি পরিকল্পনা")),
        SeedSpec("radar_blind", "Radar Blind Spot", "রাডার অন্ধ অঞ্চল", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "BLND", "BG_FACT_SATELLITE_RADAR_MAP", listOf("blind spot radar", "রাডার ফাঁক")),
        SeedSpec("drone_swarm", "UAV Drone Recon", "ড্রোন রিকন জোন", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "UAV", "BG_FACT_SATELLITE_RADAR_MAP", listOf("uav recon", "ড্রোন গোয়েন্দা")),
        SeedSpec("bay_corridor", "Maritime Corridor", "সমুদ্র করিডোর", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "SEA", "BG_FACT_SATELLITE_RADAR_MAP", listOf("maritime corridor", "সমুদ্রসীমা করিডোর")),
        SeedSpec("deep_port", "Deep Sea Port Control", "গভীর সমুদ্রবন্দর", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "PORT", "BG_FACT_SATELLITE_RADAR_MAP", listOf("deep port geopolitics", "গভীর বন্দর")),
        SeedSpec("transit_route", "Transit Rail Corridor", "ট্রানজিট রুট", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "TRNS", "BG_FACT_SATELLITE_RADAR_MAP", listOf("transit corridor", "ট্রানজিট করিডোর")),
        SeedSpec("puppet_state", "External Puppet Lever", "বিদেশি প্রভাব সুতো", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "LEVR", "BG_FACT_SATELLITE_RADAR_MAP", listOf("external lever", "বিদেশি কলকাঠি")),
        SeedSpec("cut_strings", "Severing Dependency", "নির্ভরতা ছিন্ন", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "CUT", "BG_FACT_TACTICAL_GRID_MINT", listOf("cut dependency", "সুতো ছিন্ন")),
        SeedSpec("proxy_axis", "Regional Power Axis", "আঞ্চলিক শক্তি বলয়", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "AXIS", "BG_FACT_SATELLITE_RADAR_MAP", listOf("power axis", "শক্তি ভারসাম্য")),
        SeedSpec("deterrence", "Strategic Deterrence", "কৌশলগত প্রতিরোধ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "DETR", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("strategic deterrence", "প্রতিরোধ সক্ষমতা")),
        SeedSpec("alliance_bloc", "Military Bloc Shift", "সামরিক জোট বদল", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "BLOC", "BG_FACT_TACTICAL_GRID_MINT", listOf("military bloc", "সামরিক জোট")),
        SeedSpec("defense_budget", "Defense Budget Split", "প্রতিরক্ষা বাজেট", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "BDGT", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("defense budget", "প্রতিরক্ষা বরাদ্দ")),
        SeedSpec("arms_embargo", "Arms Export Restriction", "অস্ত্র নিষেধাজ্ঞা", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "BAN", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("arms embargo", "অস্ত্র নিষেধাজ্ঞা")),
        SeedSpec("local_factory", "Domestic Arms Unit", "দেশীয় সমরাস্ত্র কারখানা", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "MFG", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("ordnance factory", "দেশীয় কারখানা")),
        SeedSpec("naval_sub", "Submarine Patrol Base", "সাবমেরিন ঘাঁটি", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "SUB", "BG_FACT_SATELLITE_RADAR_MAP", listOf("submarine patrol", "সাবমেরিন ঘাঁটি")),
        SeedSpec("border_fence", "Border Barbed Wire", "সীমান্ত কাঁটাতার", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "FENC", "BG_FACT_TACTICAL_GRID_MINT", listOf("barbed wire border", "সীমান্ত বেড়া")),
        SeedSpec("border_casualty", "Border Casualty Count", "সীমান্ত হতাহত", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "LOSS", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("border casualty", "সীমান্তে নিহত")),
        SeedSpec("river_dam", "Upstream River Dam", "উজানে বাঁধ নিয়ন্ত্রণ", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "DAM", "BG_FACT_SATELLITE_RADAR_MAP", listOf("river dam control", "উজানে বাঁধ")),
        SeedSpec("water_treaty", "River Water Clause", "পানি বণ্টন শর্ত", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "H2O", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("water treaty clause", "পানি চুক্তি")),
        SeedSpec("air_doctrine", "Layered Air Shield", "ত্রিস্তরীয় আকাশ ঢাল", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "3LYR", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("layered shield", "ত্রিস্তর প্রতিরক্ষা")),

        // History & 1971 Archive Investigations (26..50)
        SeedSpec("arch_1971_arms", "1971 Arms Inventory", "৭১-এর অস্ত্র তালিকা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "1971", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("1971 arms inventory", "৭১ এর অস্ত্র")),
        SeedSpec("arch_wagons", "200 Freight Wagons", "২০০ মালবাহী বগি", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "RAIL", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("200 wagons", "দুইশো বগি")),
        SeedSpec("arch_ship_cargo", "Port Cargo Vessel", "জাহাজে মাল খালাস", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "SHIP", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("cargo vessel 1972", "কার্গো জাহাজ")),
        SeedSpec("arch_truck_convoy", "Border Truck Convoy", "সীমান্ত ট্রাক বহর", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "TRUK", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("truck convoy border", "ট্রাক বহর")),
        SeedSpec("arch_surrender", "Surrender Ledger", "আত্মসমর্পণ তালিকা", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "LDGR", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("surrender ledger", "অস্ত্রের হিসাবপত্র")),
        SeedSpec("arch_treaty_25", "25-Year Treaty File", "২৫ বছরের চুক্তি নথি", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "25YR", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("25 year treaty", "পঁচিশ বছরের চুক্তি")),
        SeedSpec("arch_burned_log", "Destroyed Depot Log", "পোড়ানো ডিপো লগ", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "BURN", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("burned depot log", "ডিপো নথি")),
        SeedSpec("arch_redacted", "Redacted Cable Page", "গোপন তারবার্তা", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "CABL", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("redacted cable", "ডি-ক্লাসিফাইড")),
        SeedSpec("arch_cia_memo", "Declassified Memo", "উন্মুক্ত গোয়েন্দা নথি", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "MEMO", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("declassified memo", "গোয়েন্দা মেমো")),
        SeedSpec("arch_witness_log", "Sworn Witness Note", "শপথবদ্ধ জবানবন্দি", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "WTNS", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("sworn testimony", "লিখিত সাক্ষ্য")),
        SeedSpec("arch_era_71_74", "1971 to 1974 Span", "১৯৭১ থেকে ১৯৭৪", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "71-74", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("1971 1974 span", "বাহাত্তর চুয়াত্তর")),
        SeedSpec("arch_famine_74", "1974 Archive Data", "৭৪-এর আর্কাইভ তথ্য", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "1974", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("1974 archive", "চুয়াত্তরের নথি")),
        SeedSpec("arch_decade_50", "50-Year Timeline", "৫০ বছরের কালক্রম", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "50YR", "BG_FACT_TACTICAL_GRID_MINT", listOf("50 year span", "পঞ্চাশ বছর")),
        SeedSpec("arch_museum_gun", "War Museum Cannon", "জাদুঘরের কামান", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "MUSM", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("museum cannon", "জাদুঘরে প্রদর্শিত")),
        SeedSpec("arch_memoir", "Commander Memoir", "কমান্ডারের স্মৃতিকথা", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "BOOK", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("commander memoir", "স্মৃতিকথা বই")),
        SeedSpec("arch_border_gate", "Checkpost Gate Log", "চেকপোস্ট গেট রেজিস্টার", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "GATE", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("checkpost gate", "সীমান্ত চেকপোস্ট")),
        SeedSpec("arch_artillery", "Heavy Artillery Unit", "ভারী কামান হিসাব", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "ARTY", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("artillery count", "ভারী কামান")),
        SeedSpec("arch_factory_loot", "Dismantled Mill Parts", "খুলে নেওয়া যন্ত্রপাতি", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "MILL", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("mill machinery", "কলকারখানার যন্ত্র")),
        SeedSpec("arch_missing_file", "Missing Registry Box", "নিখোঁজ ফাইল বাক্স", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "MISS", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("missing dossier", "নিখোঁজ নথি")),
        SeedSpec("arch_press_clip", "1972 Newspaper Clip", "৭২-এর পত্রিকা কাটিং", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "CLIP", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("newspaper clipping", "পুরোনো পত্রিকা")),
        SeedSpec("arch_colony_map", "Colonial Border Line", "ঔপনিবেশিক সীমারেখা", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "1947", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("colonial border", "সাতচল্লিশের ভাগ")),
        SeedSpec("arch_treaty_lock", "Secret Annex Clause", "গোপন পরিশিষ্ট", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "LOCK", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("secret annex", "গোপন ধারা")),
        SeedSpec("arch_parade_72", "March 1972 Pullout", "মার্চ ১৯৭২ প্রত্যাহার", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "MAR72", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("march 1972", "১৯৭২ মার্চ")),
        SeedSpec("arch_vault_fire", "Archive Vault Ash", "আর্কাইভ অগ্নিকাণ্ড", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "ASH", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("vault fire", "নথি ভস্মীভূত")),
        SeedSpec("arch_historian", "Historian Verdict", "ইতিহাসবিদের মন্তব্য", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "HIST", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("historian quote", "ইতিহাসবিদ")),

        // Diplomacy, Briefings & Rhetoric (51..75)
        SeedSpec("dip_summit", "Bilateral Summit", "দ্বিপাক্ষিক সম্মেলন", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "SUMM", "BG_FACT_TACTICAL_GRID_MINT", listOf("bilateral summit", "দ্বিপাক্ষিক বৈঠক")),
        SeedSpec("dip_un_floor", "UN Assembly Podium", "জাতিসংঘ পোডিয়াম", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "UNGA", "BG_FACT_TACTICAL_GRID_MINT", listOf("un podium", "জাতিসংঘ ভাষণ")),
        SeedSpec("dip_promise", "Empty Podium Pledge", "ফাঁকা আশ্বাস", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "PLDG", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("empty pledge", "খালি আশ্বাস")),
        SeedSpec("dip_veto", "Security Veto Lock", "ভেটো ক্ষমতা", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "VETO", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("veto power", "ভেটো প্রয়োগ")),
        SeedSpec("dip_envoy", "Foreign Envoy Visit", "বিদেশি দূত সফর", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "ENVY", "BG_FACT_TACTICAL_GRID_MINT", listOf("foreign envoy", "বিদেশি দূত")),
        SeedSpec("dip_sanction", "Economic Sanction", "অর্থনৈতিক নিষেধাজ্ঞা", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "SANC", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("economic sanction", "বাণিজ্য নিষেধাজ্ঞা")),
        SeedSpec("dip_lobby", "Shadow Lobby Firm", "গোপন লবিস্ট", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "LOBY", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("lobbying firm", "লবিস্ট নিয়োগ")),
        SeedSpec("dip_note_verbale", "Protest Note Sent", "প্রতিবাদলিপি প্রেরণ", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "NOTE", "BG_FACT_TACTICAL_GRID_MINT", listOf("protest note", "কূটনৈতিক প্রতিবাদ")),
        SeedSpec("dip_media_spin", "Press Spin Narrative", "মিডিয়া ন্যারেটিভ", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "SPIN", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("media spin", "মিডিয়া প্রপাগান্ডা")),
        SeedSpec("dip_joint_stmt", "Joint Statement Check", "যৌথ বিবৃতি যাচাই", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "STMT", "BG_FACT_TACTICAL_GRID_MINT", listOf("joint statement", "যৌথ বিবৃতি")),
        SeedSpec("dip_trade_gap", "Trade Deficit Ratio", "বাণিজ্য ঘাটতি", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "TRDE", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("trade deficit", "বাণিজ্য ঘাটতি")),
        SeedSpec("dip_debt_trap", "Sovereign Debt Trap", "ঋণের ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "DEBT", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("debt trap", "বিদেশি ঋণের ফাঁদ")),
        SeedSpec("dip_loan_chain", "Conditional Loan Pact", "শর্তযুক্ত ঋণ", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "LOAN", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("conditional loan", "কঠিন শর্তের ঋণ")),
        SeedSpec("dip_mou_pile", "Unsigned MoU Stack", "সমঝোতা স্মারক", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "MOU", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("mou agreement", "সমঝোতা স্মারক")),
        SeedSpec("dip_visa_gate", "Visa Quota Filter", "ভিসা কোটা", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "VISA", "BG_FACT_TACTICAL_GRID_MINT", listOf("visa restriction", "ভিসা জটিলতা")),
        SeedSpec("dip_expats", "Diaspora Remittance", "প্রবাসী রেমিট্যান্স", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "REMT", "BG_FACT_TACTICAL_GRID_MINT", listOf("remittance flow", "রেমিট্যান্স প্রবাহ")),
        SeedSpec("dip_oil_route", "Energy Supply Line", "জ্বালানি সরবরাহ পথ", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "FUEL", "BG_FACT_SATELLITE_RADAR_MAP", listOf("energy pipeline", "জ্বালানি করিডোর")),
        SeedSpec("dip_power_deal", "Power Tariff Contract", "বিদ্যুৎ ক্রয় চুক্তি", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "GRID", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("power tariff deal", "বিদ্যুৎ চুক্তি")),
        SeedSpec("dip_capacity_chg", "Capacity Charge Math", "ক্যাপাসিটি চার্জ হিসাব", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "CAP$", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("capacity charge", "ক্যাপাসিটি চার্জ")),
        SeedSpec("dip_brief_qa", "Unanswered Press Q&A", "উত্তরহীন প্রশ্ন", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "Q&A", "BG_FACT_TACTICAL_GRID_MINT", listOf("unanswered question", "প্রশ্নের উত্তর নেই")),
        SeedSpec("dip_ally_check", "Ally Reliability Matrix", "মিত্রতার যাচাই", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "ALLY", "BG_FACT_TACTICAL_GRID_MINT", listOf("ally reliability", "মিত্র যাচাই")),
        SeedSpec("dip_cyber_watch", "Cross-Border Intel", "সাইবার নজরদারি", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "CYBR", "BG_FACT_SATELLITE_RADAR_MAP", listOf("cyber surveillance", "গোয়েন্দা নজরদারি")),
        SeedSpec("dip_satellite", "Orbital Recon Track", "স্যাটেলাইট ট্র্যাক", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "SAT", "BG_FACT_SATELLITE_RADAR_MAP", listOf("orbital recon", "উপগ্রহ চিত্র")),
        SeedSpec("dip_election_obs", "Observer Ratio Grid", "পর্যবেক্ষক পরিসংখ্যান", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "OBSV", "BG_FACT_TACTICAL_GRID_MINT", listOf("observer count", "পর্যবেক্ষক দল")),
        SeedSpec("dip_sovereignty", "Sovereignty Pillar", "সার্বভৌমত্বের স্তম্ভ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "SOVR", "BG_FACT_TACTICAL_GRID_MINT", listOf("sovereignty pillar", "সার্বভৌমত্ব রক্ষা")),

        // Surveillance, Law, Audits & Accountability (76..100)
        SeedSpec("inv_evidence_ash", "Evidence Tampering", "আলামত নষ্ট", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "TAMP", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("evidence tampering", "প্রমাণ নষ্ট")),
        SeedSpec("inv_audit_gap", "Audit Missing Columns", "অডিট আপত্তি", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "AUDT", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("audit discrepancy", "অডিট আপত্তি")),
        SeedSpec("inv_shell_corp", "Shell Company Strings", "শেল কোম্পানি জাল", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "SHLL", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("shell company", "ভুয়া কোম্পানি")),
        SeedSpec("inv_launder_flow", "Offshore Flight Flow", "অর্থ পাচার রুট", AnimatedStickerKind.FACT_CARGO_LOGISTICS_FLOW, "LAUN", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("money laundering route", "টাকা পাচার")),
        SeedSpec("inv_whistle", "Whistleblower Eye", "তথ্যফাঁসকারী", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "WHSL", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("whistleblower leak", "গোপন তথ্যফাঁস")),
        SeedSpec("inv_probe_panel", "3-Member Probe Panel", "তদন্ত কমিটি ধাপ", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "PRBE", "BG_FACT_TACTICAL_GRID_MINT", listOf("probe committee", "তদন্তের ধাপ")),
        SeedSpec("inv_report_buried", "Buried Probe Report", "চাপা পড়া প্রতিবেদন", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "BURY", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("buried report", "প্রতিবেদন আলমারিতে")),
        SeedSpec("inv_court_stay", "Stay Order Chain", "স্থগিতাদেশ শিকল", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "STAY", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("stay order", "মামলার জট")),
        SeedSpec("inv_case_backlog", "Case Delay Timeline", "দীর্ঘসূত্রতা রেখা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "DLAY", "BG_FACT_ARCHIVE_OLIVE_GOLD", listOf("case backlog", "বছরের পর বছর মামলা")),
        SeedSpec("inv_victim_grid", "Affected Citizen Grid", "ভুক্তভোগী তালিকা", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "VCTM", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("affected citizens", "ভুক্তভোগী সংখ্যা")),
        SeedSpec("inv_fact_vs_claim", "Fact-Check Divider", "তথ্য যাচাই তুলনা", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "FACT", "BG_FACT_TACTICAL_GRID_MINT", listOf("fact check divider", "ফ্যাক্ট চেক")),
        SeedSpec("inv_syndicate", "Market Syndicate Web", "সিন্ডিকেটের সুতো", AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL, "SYND", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("syndicate strings", "বাজার সিন্ডিকেট")),
        SeedSpec("inv_tender_rig", "Rigged Tender Trap", "টেন্ডারবাজি ফাঁদ", AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP, "TNDR", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("rigged tender", "টেন্ডার দুর্নীতি")),
        SeedSpec("inv_cost_overrun", "Project Cost Multiplier", "ব্যয় বৃদ্ধি হিসাব", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "COST", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("cost overrun", "প্রকল্প ব্যয় বৃদ্ধি")),
        SeedSpec("inv_time_overrun", "Deadline Slip Slider", "মেয়াদ বৃদ্ধি রেখা", AnimatedStickerKind.FACT_YEAR_TIMELINE_SLIDER, "SLIP", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("deadline extended", "মেয়াদ বাড়ানো")),
        SeedSpec("inv_cctv_wipe", "CCTV Footage Wipe", "সিসিটিভি গায়েব", AnimatedStickerKind.FACT_SURVEILLANCE_EYE_SCAN, "CCTV", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("cctv deleted", "ফুটেজ গায়েব")),
        SeedSpec("inv_gag_order", "Gag Law Restriction", "কণ্ঠরোধ আইন", AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL, "GAG", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("gag clause", "নিবর্তনমূলক ধারা")),
        SeedSpec("inv_public_poll", "Voter Sample Matrix", "জনমত জরিপ গ্রিড", AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT, "POLL", "BG_FACT_TACTICAL_GRID_MINT", listOf("survey matrix", "জরিপের ফল")),
        SeedSpec("inv_manifesto", "Manifesto Scorecard", "ইশতেহার স্কোরকার্ড", AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID, "MNFS", "BG_FACT_TACTICAL_GRID_MINT", listOf("manifesto score", "ইশতেহার যাচাই")),
        SeedSpec("inv_parliament", "Floor Debate Podium", "সংসদ বিতর্ক", AnimatedStickerKind.FACT_PODIUM_SPEECH_BUBBLES, "PARL", "BG_FACT_TACTICAL_GRID_MINT", listOf("parliament debate", "সংসদীয় বক্তব্য")),
        SeedSpec("inv_reform_plan", "3-Point Reform Plan", "সংস্কার রূপরেখা", AnimatedStickerKind.FACT_STRATEGY_3STEP_STACK, "RFRM", "BG_FACT_BLUEPRINT_SCHEMATIC", listOf("reform roadmap", "সংস্কার পরিকল্পনা")),
        SeedSpec("inv_tax_leak", "Tax Evasion Flow", "কর ফাঁকির হিসাব", AnimatedStickerKind.FACT_CLOCK_COIN_EXCHANGE, "TAX", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("tax evasion", "কর ফাঁকি")),
        SeedSpec("inv_bank_default", "Loan Default Board", "খেলাপি ঋণের অঙ্ক", AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD, "DFLT", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("loan default math", "খেলাপি ঋণ")),
        SeedSpec("inv_ghost_proj", "Ghost Project Burn", "কাগুজে প্রকল্প", AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES, "GHST", "BG_FACT_EXPOSE_SPOTLIGHT_RED", listOf("ghost project", "কাগুজে প্রকল্প")),
        SeedSpec("inv_verdict_card", "Final Verdict Split", "চূড়ান্ত বিশ্লেষণ", AnimatedStickerKind.FACT_SPLIT_PRO_CON_DIVIDER, "VRDC", "BG_FACT_TACTICAL_GRID_MINT", listOf("final verdict", "চূড়ান্ত উপসংহার"))
    )

    val entries: List<StickerCatalogEntry> by lazy {
        ArrayList<StickerCatalogEntry>(heroBackdrops.size + heroStickers.size + seeds100.size * variants32.size).apply {
            addAll(heroBackdrops)
            addAll(heroStickers)
            addAll(expandSeeds("p40_fx", seeds100, variants32))
        }
    }
}
