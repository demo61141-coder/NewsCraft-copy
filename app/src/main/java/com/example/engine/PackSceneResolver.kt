package com.example.engine

import com.example.model.CameraPreset
import com.example.model.CustomTaggedAsset
import com.example.model.SceneSlotConfig

/**
 * Resolved 3-slot composition for a single [VisualBeat].
 * Guarantees 3 locked slots: Background (Map/Archive/Grid) + Hero Subject (1 Cutout/Card/Custom) + Caption.
 */
data class ResolvedBeatScene(
    val beat: VisualBeat,
    val backgroundEntry: PackManifestEntry,
    val heroEntry: PackManifestEntry?,
    val overlayEntry: PackManifestEntry?,
    val captionText: String,
    val cameraPreset: CameraPreset,
    val lockedEntityKey: String,
    val isEntityLocked: Boolean,
    val isMoodGated: Boolean,
    val allowPlayfulSfx: Boolean,
    val usedEditorialFallback: Boolean,
    val matchedCustomAsset: CustomTaggedAsset? = null,
    val mapDistrictId: String = "",
    val mapRouteId: String = "",
    val splitLeftLabel: String = "",
    val splitRightLabel: String = "",
    val heroConfidence: Int = 0
) {
    fun toSceneSlotConfig(): SceneSlotConfig {
        return SceneSlotConfig(
            backgroundSlotId = backgroundEntry.id,
            heroSubjectSlotId = matchedCustomAsset?.let { "custom:${it.id}" }
                ?: heroEntry?.id
                ?: "editorial_card",
            overlaySlotId = overlayEntry?.id.orEmpty(),
            captionLocked = true,
            cameraPreset = cameraPreset,
            splitLeftLabel = splitLeftLabel,
            splitRightLabel = splitRightLabel,
            mapDistrictId = mapDistrictId,
            mapRouteId = mapRouteId,
            lockedEntityKey = lockedEntityKey,
            usedEditorialFallback = usedEditorialFallback
        )
    }
}

/**
 * 3-Layer News Scene Auto-Resolver backed by `assets/pack_manifest.json`:
 * - Layer 1 (Entity/Geo Lock): locks map or major institution across consecutive paragraph beats (zero flicker).
 * - Layer 2 (Action/Concept Slot): resolves 1 focal Hero Subject with Bengali inflection normalization & anti-substring guard.
 * - Layer 3 (Clean Editorial Fallback): falls back to dark navy/charcoal documentary backdrop + KPI/typography card on low confidence.
 * - Mood Gate: blocks light/satire cutouts & playful SFX on somber/accident/court/conflict news; preserves Custom Vault & watermark priority.
 */
object PackSceneResolver {

    const val MIN_HERO_CONFIDENCE = 40
    const val ENTITY_LOCK_MAX_CARRY_BEATS = 2

    private val TOKEN_SPLIT_REGEX = Regex("""[\s।,.;:!?()\[\]{}"'“”‘’—–\-/|\\]+""")

    // Ordered longest-first so compound inflectional suffixes strip cleanly
    private val BENGALI_SUFFIXES = listOf(
        "গুলোর", "গুলির", "গুলো", "গুলি", "দেরকে", "সমূহ",
        "দের", "খান", "খানা", "য়ের", "এর", "ের",
        "কে", "তে", "য়ে", "রা", "টা", "টি", "য়", "ে"
    )

    // Verb/derived words that MUST NOT falsely stem to unrelated short nouns (e.g., "চালানো" -> "চাল")
    private val PROTECTED_NON_NOUN_WORDS = setOf(
        "প্রাচীন", "অর্বাচীন", "সমীচীন",
        "চালানো", "চালাচ্ছে", "চালিয়ে", "চালক", "চালনা", "পরিচালনা", "চলমান",
        "বালক", "পালন", "কারণ", "সাধারণ"
    )

    private val SENSITIVE_MOOD_STEMS = setOf(
        "শোক", "নিহত", "মৃত্যু", "মারা", "লাশ", "মরদেহ", "প্রাণহানি",
        "এক্সিডেন্ট", "দুর্ঘটনা", "সংঘর্ষ", "আহত", "দগ্ধ", "আগুন", "অগ্নিকাণ্ড",
        "আদালত", "মামলা", "বিচার", "কারাদণ্ড", "হত্যা", "খুন", "ধর্ষণ",
        "গুলি", "হামলা", "বন্যা", "ঘূর্ণিঝড়", "বিস্ফোরণ"
    )

    private val VS_COMPARISON_STEMS = setOf("বনাম", "তুলনা", "বিপরীতে", "পার্থক্য", "পাল্টাপাল্টি")

    /**
     * Tokenizes Bengali/English script into clean whole-word tokens (no substring shortcuts).
     */
    fun tokenize(text: String): List<String> {
        if (text.isBlank()) return emptyList()
        return text
            .lowercase()
            .replace('\u200C', ' ')
            .replace('\u200D', ' ')
            .split(TOKEN_SPLIT_REGEX)
            .map { it.trim() }
            .filter { it.isNotEmpty() }
    }

    /**
     * Normalizes a single Bengali token by stripping standard inflectional বিভক্তি
     * (-এর, -ের, -কে, -তে, -য়, -ে, -দের, -রা, etc.) while blocking false substring/verb stems
     * such as "প্রাচীন" -> "চীন" or "চালানো" -> "চাল".
     */
    fun normalizeBengaliToken(rawToken: String): Set<String> {
        val token = rawToken.trim().lowercase()
        if (token.isEmpty()) return emptySet()
        val forms = LinkedHashSet<String>(4)
        forms.add(token)

        if (token in PROTECTED_NON_NOUN_WORDS) {
            return forms
        }

        // Only strip inflectional suffixes if the resulting stem is at least 2 characters
        for (suffix in BENGALI_SUFFIXES) {
            if (token.endsWith(suffix) && token.length - suffix.length >= 2) {
                val stem = token.removeSuffix(suffix)
                // Guard against stripping 'ে'/'য়'/'রা' off verb roots like "চালাচ্ছে"/"চালিয়ে"/"চালানো"
                if (stem !in setOf("চালান", "চালা", "প্রাচী")) {
                    forms.add(stem)
                }
            }
        }
        return forms
    }

    /**
     * Exact whole-token / contiguous phrase matcher with Bengali inflection normalization.
     * NEVER performs raw substring `.contains()` so "প্রাচীন" never matches "চীন" and
     * "চালানো" never matches "চাল".
     */
    fun matchesTerm(
        textTokens: List<String>,
        normalizedTokenSets: List<Set<String>>,
        term: String
    ): Boolean {
        val termTokens = tokenize(term)
        if (termTokens.isEmpty() || textTokens.isEmpty()) return false

        if (termTokens.size == 1) {
            val targetForms = normalizeBengaliToken(termTokens[0])
            return normalizedTokenSets.any { tokenForms ->
                tokenForms.any { it in targetForms }
            }
        }

        // Multi-word phrase: require contiguous whole-token sequence match
        val n = termTokens.size
        if (n > textTokens.size) return false
        val targetFormsList = termTokens.map { normalizeBengaliToken(it) }
        for (start in 0..(textTokens.size - n)) {
            var allMatch = true
            for (offset in 0 until n) {
                val textSet = normalizedTokenSets[start + offset]
                val targetSet = targetFormsList[offset]
                if (textSet.none { it in targetSet }) {
                    allMatch = false
                    break
                }
            }
            if (allMatch) return true
        }
        return false
    }

    fun matchesAnyTerm(text: String, terms: List<String>, negatives: List<String> = emptyList()): Boolean {
        val tokens = tokenize(text)
        if (tokens.isEmpty()) return false
        val normSets = tokens.map { normalizeBengaliToken(it) }
        if (negatives.any { neg -> matchesTerm(tokens, normSets, neg) }) return false
        return terms.any { term -> matchesTerm(tokens, normSets, term) }
    }

    /**
     * Mood Gate detector: returns `true` for somber, accident, court, disaster, or conflict news.
     */
    fun isSensitiveNewsContext(text: String): Boolean {
        val tokens = tokenize(text)
        if (tokens.isEmpty()) return false
        val normSets = tokens.map { normalizeBengaliToken(it) }
        return normSets.any { forms -> forms.any { it in SENSITIVE_MOOD_STEMS } }
    }

    /**
     * Resolves an entire sequence of [VisualBeat]s with 3-Layer Entity/Geo Lock persistence,
     * Hero Subject scoring, Mood Gate enforcement, Custom Vault priority, and Clean Editorial Fallback.
     */
    fun resolveBeats(
        beats: List<VisualBeat>,
        manifest: PackManifest = PackManifestLoader.load(),
        customAssets: List<CustomTaggedAsset> = emptyList(),
        strictNewsSafety: Boolean = true
    ): List<ResolvedBeatScene> {
        if (beats.isEmpty()) return emptyList()

        val mapItems = manifest.itemsOfKind(PackItemKind.MAP)
        val cutoutItems = manifest.itemsOfKind(PackItemKind.CUTOUT)
        val backdropItems = manifest.itemsOfKind(PackItemKind.BACKDROP)
        val overlayItems = manifest.itemsOfKind(PackItemKind.OVERLAY)

        val defaultBackdrop = backdropItems.firstOrNull { it.id == "backdrop_navy_editorial_grid" }
            ?: backdropItems.firstOrNull()
            ?: PackManifestEntry(
                id = "backdrop_navy_editorial_grid",
                kind = PackItemKind.BACKDROP,
                domains = listOf("general"),
                mood = PackMood.ANALYTICAL,
                safeForNews = true,
                exactBn = emptyList(),
                synonymsBn = emptyList(),
                anchor = PackAnchor.CENTER,
                negatives = emptyList(),
                priority = 80,
                fallbackSymbol = "BG_NAVY_GRID",
                bnLabel = "ডার্ক নেভি এডিটোরিয়াল গ্রিড"
            )

        val enabledCustomAssets = customAssets.filter { it.enabled && it.imageUri.isNotBlank() }

        var lockedBgEntry: PackManifestEntry? = null
        var lockedEntityKey = ""
        var lockedDistrictId = ""
        var lockedRouteId = ""
        var lockRemainingBeats = 0

        val results = ArrayList<ResolvedBeatScene>(beats.size)

        for ((idx, beat) in beats.withIndex()) {
            val text = beat.mergedText
            val tokens = tokenize(text)
            val normSets = tokens.map { normalizeBengaliToken(it) }
            val sensitiveMood = isSensitiveNewsContext(text)

            // ---------------------------------------------------------
            // LAYER 1: Entity / Geo Lock (District, Country, Border, Institution)
            // ---------------------------------------------------------
            val detectedDistrict = detectDistrictByToken(tokens, normSets)
            val detectedMap = scoreBestEntry(mapItems, tokens, normSets, sensitiveMood, strictNewsSafety)
            val isExplicitGeoHit = detectedDistrict != null || (detectedMap != null && detectedMap.second >= 45)

            val resolvedBg: PackManifestEntry
            val beatEntityKey: String
            val beatDistrictId: String
            val beatRouteId: String
            val isEntityLockedNow: Boolean

            if (isExplicitGeoHit) {
                val chosenMap = detectedMap?.first
                    ?: mapItems.firstOrNull { it.id.contains(detectedDistrict?.id.orEmpty(), true) }
                    ?: mapItems.firstOrNull { it.id == "map_bd_national" }
                    ?: defaultBackdrop
                resolvedBg = chosenMap
                beatDistrictId = detectedDistrict?.id.orEmpty()
                beatRouteId = SouthAsiaMapLayerPack.resolveRouteForSymbol(chosenMap.fallbackSymbol)?.id.orEmpty()
                beatEntityKey = if (beatDistrictId.isNotEmpty()) "geo:$beatDistrictId" else "geo:${chosenMap.id}"
                lockedBgEntry = chosenMap
                lockedEntityKey = beatEntityKey
                lockedDistrictId = beatDistrictId
                lockedRouteId = beatRouteId
                lockRemainingBeats = ENTITY_LOCK_MAX_CARRY_BEATS
                isEntityLockedNow = true
            } else {
                // Check whether the beat switched to a strong new institutional backdrop (e.g. Court/Parliament/Bank)
                val bestBackdrop = scoreBestEntry(backdropItems, tokens, normSets, sensitiveMood, strictNewsSafety)
                val strongInstitutionSwitch = bestBackdrop != null && bestBackdrop.second >= 45
                if (lockedBgEntry != null && lockRemainingBeats > 0 && !strongInstitutionSwitch) {
                    // Keep previous geo/institution layer locked across paragraph continuation (prevents flickering)
                    resolvedBg = lockedBgEntry
                    beatEntityKey = lockedEntityKey
                    beatDistrictId = lockedDistrictId
                    beatRouteId = lockedRouteId
                    lockRemainingBeats--
                    isEntityLockedNow = true
                } else {
                    if (strongInstitutionSwitch) {
                        lockedBgEntry = null
                        lockedEntityKey = ""
                        lockedDistrictId = ""
                        lockedRouteId = ""
                        lockRemainingBeats = 0
                    }
                    // Pick domain-matched dark navy/charcoal backdrop
                    resolvedBg = when {
                        sensitiveMood && (bestBackdrop == null || bestBackdrop.second < 35) ->
                            backdropItems.firstOrNull { it.id == "backdrop_clinical_somber" } ?: defaultBackdrop
                        bestBackdrop != null && bestBackdrop.second >= 24 -> bestBackdrop.first
                        else -> defaultBackdrop
                    }
                    beatEntityKey = ""
                    beatDistrictId = ""
                    beatRouteId = ""
                    isEntityLockedNow = false
                }
            }

            // ---------------------------------------------------------
            // LAYER 2: Action / Concept Slot (1 Focal Hero Subject)
            // Priority 1: User Custom Vault (preserves user uploads & watermark priority)
            // Priority 2: Style-locked institutional/symbolic cutout from pack_manifest.json
            // ---------------------------------------------------------
            val matchedCustom = matchCustomAssetTokenSafe(tokens, normSets, enabledCustomAssets)
            val bestCutoutPair = if (matchedCustom == null) {
                scoreBestEntry(cutoutItems, tokens, normSets, sensitiveMood, strictNewsSafety)
            } else {
                null
            }

            val heroCutout = if (matchedCustom == null && bestCutoutPair != null && bestCutoutPair.second >= MIN_HERO_CONFIDENCE) {
                bestCutoutPair.first
            } else {
                null
            }
            val heroScore = when {
                matchedCustom != null -> 100
                heroCutout != null -> bestCutoutPair?.second ?: 0
                else -> 0
            }

            // ---------------------------------------------------------
            // LAYER 3: Clean Editorial Fallback when Hero confidence is low
            // ---------------------------------------------------------
            val usedFallback = matchedCustom == null && heroCutout == null && resolvedBg.kind != PackItemKind.MAP

            val bestOverlay = scoreBestEntry(overlayItems, tokens, normSets, sensitiveMood, strictNewsSafety)?.let { (entry, sc) ->
                if (sc >= 30) entry else null
            } ?: when {
                resolvedBg.kind == PackItemKind.MAP -> null // Keep maps clean of fact-card clutter
                usedFallback -> overlayItems.firstOrNull { it.id == "overlay_kpi_stat_card" }
                sensitiveMood -> overlayItems.firstOrNull { it.id == "overlay_alert_red_border" }
                else -> overlayItems.firstOrNull { it.id == "overlay_doc_frame_gold" }
            }

            // Camera Preset selection
            val isVsBeat = normSets.any { forms -> forms.any { it in VS_COMPARISON_STEMS } }
            val cameraPreset = when {
                isVsBeat -> CameraPreset.SPLIT_VS_COMPOSER
                resolvedBg.kind == PackItemKind.MAP -> CameraPreset.FOCUS_PULSE
                usedFallback -> CameraPreset.HOLD_ZOOM
                idx % 3 == 1 -> CameraPreset.PAN_LEFT_TO_RIGHT
                else -> CameraPreset.SLOW_ZOOM_IN
            }

            val (splitL, splitR) = if (cameraPreset == CameraPreset.SPLIT_VS_COMPOSER) {
                extractSplitLabels(text)
            } else {
                "" to ""
            }

            // Institutional lock: if a major institution cutout matched on non-map beat, lock its backdrop for continuity
            if (!isEntityLockedNow && heroCutout != null &&
                heroCutout.domains.any { it in setOf("court", "politics", "border", "port", "economy") }
            ) {
                lockedBgEntry = resolvedBg
                lockedEntityKey = "inst:${heroCutout.id}"
                lockedDistrictId = ""
                lockedRouteId = ""
                lockRemainingBeats = 1
            }

            results.add(
                ResolvedBeatScene(
                    beat = beat,
                    backgroundEntry = resolvedBg,
                    heroEntry = heroCutout,
                    overlayEntry = bestOverlay,
                    captionText = text,
                    cameraPreset = cameraPreset,
                    lockedEntityKey = beatEntityKey,
                    isEntityLocked = isEntityLockedNow,
                    isMoodGated = sensitiveMood,
                    allowPlayfulSfx = !sensitiveMood,
                    usedEditorialFallback = usedFallback,
                    matchedCustomAsset = matchedCustom,
                    mapDistrictId = beatDistrictId,
                    mapRouteId = beatRouteId,
                    splitLeftLabel = splitL,
                    splitRightLabel = splitR,
                    heroConfidence = heroScore
                )
            )
        }

        return results
    }

    private fun scoreBestEntry(
        entries: List<PackManifestEntry>,
        tokens: List<String>,
        normSets: List<Set<String>>,
        sensitiveMood: Boolean,
        strictNewsSafety: Boolean
    ): Pair<PackManifestEntry, Int>? {
        var best: PackManifestEntry? = null
        var bestScore = 0

        for (entry in entries) {
            // Mood Gate enforcement: block unsafe or satire_light items in sensitive or strict news
            if (sensitiveMood && (!entry.safeForNews || entry.mood == PackMood.SATIRE_LIGHT)) {
                continue
            }
            if (strictNewsSafety && !entry.safeForNews) {
                continue
            }
            // Negative guard (exact token boundary)
            if (entry.negatives.any { neg -> matchesTerm(tokens, normSets, neg) }) {
                continue
            }

            var score = 0
            var exactHits = 0
            for (term in entry.exactBn) {
                if (matchesTerm(tokens, normSets, term)) {
                    exactHits++
                    score += 48
                }
            }
            var synHits = 0
            for (term in entry.synonymsBn) {
                if (matchesTerm(tokens, normSets, term)) {
                    synHits++
                    score += 26
                }
            }

            if (exactHits == 0 && synHits == 0) continue

            // Priority tie-breaker (0..15)
            score += (entry.priority * 15) / 100
            if (sensitiveMood && (entry.mood == PackMood.SOMBER || entry.mood == PackMood.SERIOUS)) {
                score += 8
            }

            if (score > bestScore) {
                bestScore = score
                best = entry
            }
        }
        return best?.let { it to bestScore }
    }

    private fun detectDistrictByToken(
        tokens: List<String>,
        normSets: List<Set<String>>
    ): BdDistrict? {
        for (district in BangladeshGeoAtlas.districts) {
            val candidates = buildList {
                add(district.bnName)
                add(district.enName)
                addAll(district.aliases)
            }
            if (candidates.any { term -> term.length >= 2 && matchesTerm(tokens, normSets, term) }) {
                return district
            }
        }
        return null
    }

    private fun matchCustomAssetTokenSafe(
        tokens: List<String>,
        normSets: List<Set<String>>,
        assets: List<CustomTaggedAsset>
    ): CustomTaggedAsset? {
        for (asset in assets) {
            val terms = buildList {
                if (asset.name.isNotBlank()) add(asset.name)
                addAll(asset.tags)
            }
            if (terms.any { t -> matchesTerm(tokens, normSets, t) }) {
                return asset
            }
        }
        return null
    }

    private fun extractSplitLabels(text: String): Pair<String, String> {
        val parts = text.split("বনাম", "বিপরীতে", limit = 2).map { it.trim() }
        return if (parts.size == 2 && parts[0].isNotBlank() && parts[1].isNotBlank()) {
            parts[0].split(TOKEN_SPLIT_REGEX).takeLast(2).joinToString(" ") to
                parts[1].split(TOKEN_SPLIT_REGEX).take(2).joinToString(" ")
        } else {
            "পক্ষ ক" to "পক্ষ খ"
        }
    }
}
