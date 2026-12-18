package com.example.engine

import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AutoContentStyle
import com.example.model.ClipType
import com.example.model.CustomTaggedAsset
import com.example.model.MediaClip
import com.example.model.NewsCatalogJsonLoader
import com.example.model.PhotoMotionPreset
import com.example.model.QuickSceneOverride
import com.example.model.StickerCatalogEntry
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import com.example.model.SubtitleCue

data class StoryboardMatchAuditRow(
    val cueIndex: Int,
    val text: String,
    val sceneTitle: String,
    val matchedStickerTitle: String,
    val matchedCategory: String,
    val usedCleanFallback: Boolean,
    val hasCustomAsset: Boolean,
    val sceneThemeId: String
)

/**
 * Centralized News Safety Gate, Anti-Conflict Negative Keyword Blocker, Over-Matched Bengali
 * Substring Guard, Unknown-Line Clean Documentary Fallback Builder, and 1-Tap Scene Override Builder.
 * Reads rules dynamically from `assets/news_catalog.json` via `NewsCatalogJsonLoader`.
 */
object NewsMatchSafetyEngine {

    private val strictNewsStyles = setOf(
        AutoContentStyle.BREAKING_NEWS,
        AutoContentStyle.POLITICS_DIPLOMACY,
        AutoContentStyle.POLITICAL_EXPLAINER_2D,
        AutoContentStyle.CRIME_INVESTIGATION,
        AutoContentStyle.ACCIDENT_DISASTER,
        AutoContentStyle.ACCIDENT_CRIME,
        AutoContentStyle.ECONOMY_TECH,
        AutoContentStyle.WAR_CONFLICT,
        AutoContentStyle.DEFENSE_GEO_2D
    )

    private val documentaryAllowedStyles = setOf(
        AutoContentStyle.DOCUMENTARY,
        AutoContentStyle.INFORMATIVE,
        AutoContentStyle.EDUCATION,
        AutoContentStyle.FACT_EXPLAINER_2D,
        AutoContentStyle.ELI5_EXPLAINER_2D
    )

    private val explicitDocTriggers = listOf(
        "পিরামিড", "ফারাও", "প্রত্নতত্ত্ব", "ব্ল্যাক হোল", "মারিয়ানা ট্রেঞ্চ", "কোয়ান্টাম",
        "ডাইনোসর", "বারমুডা", "আটলান্টিস", "আগ্নেয়গিরি", "ডিক্লাসিফায়েড", "ডিএনএ",
        "pyramid", "black hole", "mariana trench", "quantum", "dinosaur", "bermuda", "atlantis", "volcano"
    )

    /**
     * Checks whether a candidate short keyword inside `rawText` is actually a false substring
     * trap (e.g. "বাস" inside "বাসিন্দা"/"আবাসন", "জেল" inside "জেলা"/"ডিজেল", "রায়" inside "প্রায়"/"নারায়ণগঞ্জ").
     */
    fun isOvermatchedSubstringFalseHit(shortKeyword: String, rawText: String): Boolean {
        val foldedKw = StickerCatalogRegistry.foldBengaliChars(shortKeyword)
        if (foldedKw.length > 6) return false
        val guards = NewsCatalogJsonLoader.loadSafetyConfig().substringGuards
        val matchedGuard = guards.firstOrNull {
            StickerCatalogRegistry.foldBengaliChars(it.shortTag) == foldedKw
        } ?: return false

        val foldedText = StickerCatalogRegistry.foldBengaliChars(rawText)
        if (!foldedText.contains(foldedKw)) return false

        // Strip all known false-positive wrapper words; if the shortTag no longer appears, it was a false hit!
        var cleaned = foldedText
        for (wrapper in matchedGuard.blockedInside) {
            val fw = StickerCatalogRegistry.foldBengaliChars(wrapper)
            if (cleaned.contains(fw)) {
                cleaned = cleaned.replace(fw, " ")
            }
        }
        return !cleaned.contains(foldedKw)
    }

    /**
     * Returns true when the text or style demands serious/safe broadcast news standards
     * (blocking comic, funny, spooky, storybook, and unverified playful stickers).
     */
    fun requiresNewsSafety(
        beatText: String,
        style: AutoContentStyle,
        isStoryFableContext: Boolean = false
    ): Boolean {
        if (style == AutoContentStyle.ROASTING_NEWS ||
            style == AutoContentStyle.FUNNY_MEME ||
            style == AutoContentStyle.STORYBOOK_2D
        ) {
            return false
        }
        if (style in strictNewsStyles) return true
        if (isStoryFableContext) return false
        val folded = StickerCatalogRegistry.foldBengaliChars(beatText)
        return NewsCatalogJsonLoader.loadSafetyConfig().seriousNewsTriggersBn.any { trig ->
            folded.contains(StickerCatalogRegistry.foldBengaliChars(trig)) &&
                !isOvermatchedSubstringFalseHit(trig, beatText)
        }
    }

    /**
     * Evaluates whether a catalog entry should be blocked or heavily penalized for the given beat & style.
     * Enforces:
     * 1. Negative keyword anti-conflict rules (`entry.negativeKeywords`)
     * 2. Serious-news safety gate (`entry.safeForNews`, `mood`, blocked categories)
     * 3. Documentary A-Z noise isolation in standard news bulletins
     */
    fun shouldBlockEntryForNewsContext(
        entry: StickerCatalogEntry,
        beatText: String,
        parentText: String,
        style: AutoContentStyle,
        isStoryFableContext: Boolean = false
    ): Boolean {
        val combinedRaw = "$beatText $parentText"
        val combinedFolded = StickerCatalogRegistry.foldBengaliChars(combinedRaw)

        // 1. Negative anti-conflict keywords on the entry itself
        if (entry.negativeKeywords.isNotEmpty()) {
            val negHit = entry.negativeKeywords.any { neg ->
                val fn = StickerCatalogRegistry.foldBengaliChars(neg)
                fn.isNotEmpty() && combinedFolded.contains(fn) && !isOvermatchedSubstringFalseHit(neg, combinedRaw)
            }
            if (negHit) return true
        }

        val safetyConfig = NewsCatalogJsonLoader.loadSafetyConfig()

        // 2. News-mode Documentary A-Z isolation: keep 2,200+ A-Z documentary items out of breaking news
        // unless the user chose Documentary/Informative/Education OR explicitly mentioned an A-Z doc topic.
        if (entry.category == StickerCategory.DOC_A_TO_Z && style !in documentaryAllowedStyles) {
            val hasExplicitDocTopic = explicitDocTriggers.any { trig ->
                combinedFolded.contains(StickerCatalogRegistry.foldBengaliChars(trig))
            }
            if (!hasExplicitDocTopic) return true
        }

        // 3. Serious News Safety Gate: never let funny/cartoon/spooky/storybook/social CTA enter serious news
        if (requiresNewsSafety(combinedRaw, style, isStoryFableContext)) {
            if (!entry.safeForNews) return true
            if (entry.mood == "funny" || entry.mood == "roast" || entry.mood == "spooky" || entry.mood == "comic") {
                return true
            }
            if (entry.category in safetyConfig.blockedCategoriesInNews &&
                entry.category != StickerCategory.DOC_A_TO_Z
            ) {
                return true
            }
        }

        return false
    }

    /**
     * True if a news/documentary unmatched beat should display a Clean Documentary Typography Panel
     * instead of dropping a random unrelated sticker.
     */
    fun shouldUseCleanFallbackPanel(
        style: AutoContentStyle,
        beatText: String
    ): Boolean {
        return style == AutoContentStyle.BREAKING_NEWS ||
            style == AutoContentStyle.DOCUMENTARY ||
            style == AutoContentStyle.POLITICS_DIPLOMACY ||
            style == AutoContentStyle.CRIME_INVESTIGATION ||
            style == AutoContentStyle.ACCIDENT_DISASTER ||
            style == AutoContentStyle.ECONOMY_TECH ||
            requiresNewsSafety(beatText, style)
    }

    /**
     * Builds a clean, broadcast-grade Documentary Typography / Briefing Panel spec (ZERO random stickers)
     * for lines where no confident domain visual matched.
     */
    fun buildCleanDocumentaryPanelSpec(
        beatText: String,
        parentCueText: String,
        metric: String? = null
    ): String {
        return EventReenactmentMatcher.buildTextMotionCutSpec(
            beatText = beatText,
            parentCueText = parentCueText,
            metric = metric
        )
    }

    /**
     * Builds a 1-tap override clip transformation (`Map` / `Quote` / `Stat` / `Custom` / `Clean`)
     * so users treat Auto-Storyboard as a fast draft and refine any cue in 1 tap before exporting.
     */
    fun applyQuickOverrideToClip(
        clip: MediaClip,
        override: QuickSceneOverride,
        cueText: String,
        customVault: List<CustomTaggedAsset>,
        clipIndex: Int
    ): Pair<MediaClip, Boolean> {
        val textContext = cueText.ifBlank { clip.title }
        val chapterStr = String.format("%02d", (clipIndex + 1).coerceIn(1, 99))
        return when (override) {
            QuickSceneOverride.MAP -> {
                val geo = BangladeshGeoAtlas.findMentionedLocations(textContext)
                val primaryDist = geo.districts.firstOrNull()
                val spec = if (primaryDist != null) {
                    EventReenactmentCodec.encode(
                        ParsedReenactmentSpec(
                            type = ReenactmentType.BD_DISTRICT_MAP_SPOTLIGHT,
                            leftActor = primaryDist.id,
                            rightActor = geo.districts.getOrNull(1)?.id ?: "",
                            statBadge = primaryDist.division.bnName,
                            headlinePhrase = "${primaryDist.bnName} অঞ্চল",
                            subTag = "বাংলাদেশ ম্যাপ ফোকাস"
                        )
                    )
                } else {
                    FactDocCinemaCodec.encode(
                        ParsedFactDocSpec(
                            type = FactDocSceneType.SATELLITE_MAP_RADAR,
                            subVariant = "MAP_FOCUS",
                            chapterNo = chapterStr,
                            chapterTitle = "অবস্থান ও মানচিত্র",
                            heroNumber = "",
                            pillPrimary = textContext.take(26).ifBlank { "অবস্থান বিশ্লেষণ" },
                            pillSecondary = "স্যাটেলাইট ও ম্যাপ ব্রিফিং",
                            headlineText = textContext.take(44).ifBlank { "মানচিত্র পর্যালোচনা" },
                            coordTag = "23.810° N  90.412° E",
                            countValue = 0
                        )
                    )
                }
                clip.copy(
                    type = ClipType.ANIMATED_SCENE,
                    uri = "scene://BG_FACT_OBSIDIAN_RADAR",
                    sceneThemeId = "BG_FACT_OBSIDIAN_RADAR",
                    reenactmentSpec = spec,
                    title = if (primaryDist != null) "Map • ${primaryDist.bnName}" else "Map Focus"
                ) to true
            }
            QuickSceneOverride.QUOTE -> {
                val spec = FactDocCinemaCodec.encode(
                    ParsedFactDocSpec(
                        type = FactDocSceneType.PODIUM_BRIEFING_BUBBLES,
                        subVariant = "QUOTE_CARD",
                        chapterNo = chapterStr,
                        chapterTitle = "বক্তব্য ও বিবৃতি",
                        heroNumber = "",
                        pillPrimary = "অফিশিয়াল বক্তব্য",
                        pillSecondary = "প্রেস ও বিবৃতি কার্ড",
                        headlineText = textContext.take(56).ifBlank { "গুরুত্বপূর্ণ বক্তব্য" },
                        coordTag = "BRIEFING • QUOTE",
                        countValue = 0
                    )
                )
                clip.copy(
                    type = ClipType.ANIMATED_SCENE,
                    uri = "scene://BG_NEWS_CLIPPING_DARK",
                    sceneThemeId = "BG_NEWS_CLIPPING_DARK",
                    reenactmentSpec = spec,
                    title = "Quote Card"
                ) to true
            }
            QuickSceneOverride.STAT -> {
                val numMatch = Regex("""[\d০-৯]+(?:\.[\d০-৯]+)?\s*(?:%|শতাংশ|কোটি|লাখ|লক্ষ|হাজার|জন|টাকা|ডলার|বছর)?""").find(textContext)?.value?.trim().orEmpty()
                val spec = FactDocCinemaCodec.encode(
                    ParsedFactDocSpec(
                        type = FactDocSceneType.ECONOMY_PRICE_HOSPITAL_DATA,
                        subVariant = "STAT_CARD",
                        chapterNo = chapterStr,
                        chapterTitle = "তথ্য ও পরিসংখ্যান",
                        heroNumber = numMatch.ifBlank { "১০০%" },
                        pillPrimary = numMatch.ifBlank { "মূল তথ্যসূচক" },
                        pillSecondary = "ডেটা ও তুলনামূলক চিত্র",
                        headlineText = textContext.take(48).ifBlank { "তথ্য ও পরিসংখ্যান বিশ্লেষণ" },
                        coordTag = "DATA • VERIFIED",
                        countValue = 4
                    )
                )
                clip.copy(
                    type = ClipType.ANIMATED_SCENE,
                    uri = "scene://BG_DATA_MATRIX_DARK",
                    sceneThemeId = "BG_DATA_MATRIX_DARK",
                    reenactmentSpec = spec,
                    title = "Stat Panel"
                ) to true
            }
            QuickSceneOverride.CUSTOM -> {
                val enabledVault = customVault.filter { it.enabled && it.imageUri.isNotBlank() }
                val matched = OfflineStoryboardEngine.matchCustomAssetsForText(textContext, enabledVault, maxResults = 1).firstOrNull()
                    ?: enabledVault.firstOrNull()
                if (matched != null) {
                    clip.copy(
                        type = ClipType.PHOTO,
                        uri = matched.imageUri,
                        title = matched.name,
                        sceneThemeId = "",
                        reenactmentSpec = "",
                        motionPreset = PhotoMotionPreset.ZOOM_IN
                    ) to true
                } else {
                    // Caller can launch media picker when returned boolean is false
                    clip to false
                }
            }
            QuickSceneOverride.CLEAN -> {
                val spec = buildCleanDocumentaryPanelSpec(
                    beatText = textContext,
                    parentCueText = textContext,
                    metric = null
                )
                clip.copy(
                    type = ClipType.ANIMATED_SCENE,
                    uri = "scene://BG_CUSTOM_CLEAN_STAGE",
                    sceneThemeId = "BG_CUSTOM_CLEAN_STAGE",
                    reenactmentSpec = spec,
                    title = "Clean Panel"
                ) to true
            }
        }
    }

    /**
     * Diagnostic Mismatch Auditor: runs `OfflineStoryboardEngine.generateStoryboard` on any SRT/cues
     * and returns a clean per-beat audit table showing matched visual, category, and whether Clean
     * Fallback stepped in — ideal for testing top-20 mismatches across Bengali news scripts.
     */
    fun auditStoryboardMatches(
        cues: List<SubtitleCue>,
        style: AutoContentStyle = AutoContentStyle.BREAKING_NEWS,
        customAssets: List<CustomTaggedAsset> = emptyList()
    ): List<StoryboardMatchAuditRow> {
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(com.example.model.NewsTransition.CROSSFADE),
            contentStyle = style,
            customAssets = customAssets
        )
        var cursorMs = 0L
        return board.sceneClips.mapIndexed { idx, clip ->
            val clipStart = cursorMs
            val clipEnd = cursorMs + clip.durationMs
            cursorMs = clipEnd
            val activeSticker = board.stickers.firstOrNull { st ->
                st.startMs < clipEnd && st.endMs > clipStart
            }
            val cueText = cues.firstOrNull { c ->
                c.startMs < clipEnd && c.endMs > clipStart
            }?.text ?: clip.title
            val usedClean = activeSticker == null &&
                (clip.reenactmentSpec.contains("TEXT_MOTION_CUT") || clip.sceneThemeId == "BG_CUSTOM_CLEAN_STAGE")
            val matchedCat = activeSticker?.let { st ->
                StickerCatalogRegistry.findById(st.catalogId)?.category?.name ?: st.kind.category.name
            } ?: if (usedClean) "CLEAN_DOC_PANEL" else "SCENE_ONLY"
            StoryboardMatchAuditRow(
                cueIndex = idx,
                text = cueText,
                sceneTitle = clip.title,
                matchedStickerTitle = activeSticker?.label ?: if (usedClean) "Clean Documentary Panel" else "None",
                matchedCategory = matchedCat,
                usedCleanFallback = usedClean,
                hasCustomAsset = clip.type == ClipType.PHOTO || activeSticker?.customImageUri != null,
                sceneThemeId = clip.sceneThemeId
            )
        }
    }
}
