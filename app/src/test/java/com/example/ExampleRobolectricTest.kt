package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.NewsCutDatabase
import com.example.data.NewsProjectRepository
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AutoContentStyle
import com.example.model.ClipType
import com.example.model.MediaClip
import com.example.model.NewsProject
import android.app.Application
import android.graphics.Bitmap
import android.graphics.Canvas
import com.example.engine.BitmapLoader
import com.example.engine.EventReenactmentCodec
import com.example.engine.EventReenactmentMatcher
import com.example.engine.FactDocCinemaCodec
import com.example.engine.FactDocCinemaRenderer
import com.example.engine.FactDocSceneType
import com.example.engine.LottieMotionPackEngine
import com.example.engine.NewsFrameRenderer
import com.example.engine.ParsedFactDocSpec
import com.example.engine.ParsedReenactmentSpec
import com.example.engine.ReenactmentType
import com.example.model.AutoEditMode
import com.example.model.AutoVisualMode
import com.example.model.CustomAssetRole
import com.example.model.MotionCardStyle
import com.example.model.NewsFilter
import com.example.model.NewsTemplateCatalog
import com.example.model.NewsTransition
import com.example.model.PhotoMotionPreset
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import com.example.model.StickerMotion
import com.example.model.AspectRatioOption
import com.example.model.OverlayStyle
import com.example.model.SubtitleCue
import com.example.model.SubtitleFontOption
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import com.example.model.TextOverlayItem
import com.example.viewmodel.EditorToolTab
import com.example.viewmodel.NewsEditorViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.annotation.Config
import android.os.Looper
import java.util.concurrent.atomic.AtomicBoolean

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `app name and catalog presets are configured`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("NewsCut", appName)
        assertTrue(NewsTemplateCatalog.templates.size >= 12)
        assertTrue(PhotoMotionPreset.entries.size >= 10)
        assertTrue(NewsTransition.entries.size >= 10)
    }

    @Test
    fun `project persistence roundtrip keeps trim crop logo visibility and subtitle size`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = NewsCutDatabase.getInstance(context)
        val repo = NewsProjectRepository(db.projectDao())

        val original = NewsProject(
            title = "Air Defense 2D",
            templateId = "defense_airspace_2d",
            contentStyle = AutoContentStyle.DEFENSE_GEO_2D,
            clips = listOf(
                MediaClip(
                    uri = "content://media/video/99",
                    type = ClipType.VIDEO,
                    title = "Intercept Clip",
                    durationMs = 5000L,
                    sourceDurationMs = 15000L,
                    trimStartMs = 2500L,
                    trimEndMs = 7500L,
                    cropLeft = 0.15f,
                    cropTop = 0.10f,
                    cropRight = 0.85f,
                    cropBottom = 0.90f
                )
            ),
            animatedStickers = listOf(
                AnimatedStickerItem(
                    kind = AnimatedStickerKind.DEF_RADAR_UFO_LOCK,
                    customImageUri = "file:///data/user/0/com.example/files/custom_assets/baf.png",
                    label = "বাংলাদেশ বিমান বাহিনী লোগো",
                    showLabelOnVideo = false,
                    scale = 1.72f
                )
            ),
            subtitles = SubtitleStyleConfig(
                preset = SubtitlePresetStyle.DEFENSE_TACTICAL_BAR,
                fontSizeScale = 1.80f,
                yNorm = 0.24f
            )
        )

        val encoded = repo.encodeProject(original)
        val decoded = repo.decodeProject(encoded)

        assertEquals(AutoContentStyle.DEFENSE_GEO_2D, decoded.contentStyle)
        assertEquals(1, decoded.clips.size)
        val clip = decoded.clips.first()
        assertEquals(2500L, clip.trimStartMs)
        assertEquals(7500L, clip.trimEndMs)
        assertEquals(0.15f, clip.cropLeft, 0.001f)
        assertEquals(0.10f, clip.cropTop, 0.001f)
        assertEquals(0.85f, clip.cropRight, 0.001f)
        assertEquals(0.90f, clip.cropBottom, 0.001f)

        assertEquals(1, decoded.animatedStickers.size)
        val sticker = decoded.animatedStickers.first()
        assertFalse(sticker.showLabelOnVideo)
        assertEquals(1.72f, sticker.scale, 0.001f)

        assertEquals(SubtitlePresetStyle.DEFENSE_TACTICAL_BAR, decoded.subtitles.preset)
        assertEquals(1.80f, decoded.subtitles.fontSizeScale, 0.001f)
        assertEquals(0.24f, decoded.subtitles.yNorm, 0.001f)
        assertFalse(decoded.textMotionOnFootageEnabled)

        val withTextFx = original.copy(textMotionOnFootageEnabled = true)
        assertTrue(repo.decodeProject(repo.encodeProject(withTextFx)).textMotionOnFootageEnabled)
    }

    @Test
    fun `uploaded photo footage suppresses auto stickers applies auto zoom and toggles text motion fx separately`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        vm.startNewProjectFromTemplate(NewsTemplateCatalog.getById("breaking_24"), includeSampleMedia = false)

        // Case 1: Empty project (no footage) auto-generates animated scenes & stickers normally
        val noFootageCount = vm.generateAutoStoryboard(replaceClips = true, useSampleIfEmpty = true)
        assertTrue("Expected auto stickers when no photo/video footage is uploaded", noFootageCount > 0)
        assertTrue(vm.currentProject.value.clips.all { it.type == ClipType.ANIMATED_SCENE })
        assertTrue(vm.currentProject.value.animatedStickers.isNotEmpty())

        // Case 2: Project with real photo footage keeps auto stickers OFF and applies alternating Zoom-In/Zoom-Out
        vm.startNewProjectFromTemplate(NewsTemplateCatalog.getById("breaking_24"), includeSampleMedia = false)
        vm.addSamplePhotosToCurrentProject()
        vm.updateScriptText("আজকের গুরুত্বপূর্ণ সংবাদ বিশ্লেষণ ও মূল তথ্যগুলো তুলে ধরা হলো।")

        val stickersOnFootage = vm.selectVisualModeAndGenerate(AutoVisualMode.VECTOR_STICKER_TEXT)
        val afterModeProj = vm.currentProject.value
        assertEquals(0, stickersOnFootage)
        assertTrue("Auto stickers must stay empty when photo/video footage is uploaded", afterModeProj.animatedStickers.isEmpty())
        assertTrue("Clips must remain real photos", afterModeProj.clips.all { it.type == ClipType.PHOTO })
        assertFalse("Text motion FX should stay OFF by default on footage", afterModeProj.textMotionOnFootageEnabled)
        assertTrue("Text overlays should stay empty until user taps Text Motion FX button", afterModeProj.textOverlays.isEmpty())

        val photoMotions = afterModeProj.clips.map { it.motionPreset }.toSet()
        assertTrue(
            "Expected alternating ZOOM_IN & ZOOM_OUT on still photos, got $photoMotions",
            PhotoMotionPreset.ZOOM_IN in photoMotions && PhotoMotionPreset.ZOOM_OUT in photoMotions
        )

        // Case 3: Even calling generateAutoStoryboard(replaceClips = false) must NOT add auto stickers over photo footage
        val stickersAfterMatch = vm.generateAutoStoryboard(replaceClips = false, useSampleIfEmpty = false)
        assertEquals(0, stickersAfterMatch)
        assertTrue(vm.currentProject.value.animatedStickers.isEmpty())

        // Case 4: Separate Text Motion Graphics toggle turns kinetic text ON without adding stickers, then cleanly turns OFF
        val (enabledOn, fxCount) = vm.toggleOrGenerateTextMotionGraphics()
        assertTrue(enabledOn)
        assertTrue("Expected kinetic text overlays generated when toggled ON", fxCount > 0)
        assertTrue(vm.currentProject.value.textMotionOnFootageEnabled)
        assertTrue(vm.currentProject.value.textOverlays.isNotEmpty())
        assertTrue("Toggling Text Motion FX must NOT add stickers over footage", vm.currentProject.value.animatedStickers.isEmpty())

        val (enabledOff, clearedCount) = vm.toggleOrGenerateTextMotionGraphics()
        assertFalse(enabledOff)
        assertEquals(0, clearedCount)
        assertFalse(vm.currentProject.value.textMotionOnFootageEnabled)
        assertTrue(vm.currentProject.value.textOverlays.isEmpty())
    }

    @Test
    fun `pinned library scene clip roundtrip inserts reorders and auto edit modes configure clips`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = NewsCutDatabase.getInstance(context)
        val repo = NewsProjectRepository(db.projectDao())

        val sampleEntry = StickerCatalogRegistry.allEntries.first {
            it.baseKind != AnimatedStickerKind.DYNAMIC_KEYWORD_CARD
        }
        val sceneClip = MediaClip(
            uri = "scene://BG_BREAKING_RED",
            type = ClipType.ANIMATED_SCENE,
            title = sampleEntry.bnTitle,
            durationMs = 2600L,
            sceneThemeId = "BG_BREAKING_RED",
            pinnedKind = sampleEntry.baseKind,
            pinnedCatalogId = sampleEntry.id,
            pinnedLabel = sampleEntry.bnTitle,
            pinnedMotion = sampleEntry.motion
        )
        val proj = NewsProject(
            title = "Scene + Footage Mix",
            autoEditMode = AutoEditMode.BREAKING_FAST,
            clips = listOf(sceneClip)
        )
        val decoded = repo.decodeProject(repo.encodeProject(proj))
        assertEquals(AutoEditMode.BREAKING_FAST, decoded.autoEditMode)
        assertEquals(1, decoded.clips.size)
        val decodedClip = decoded.clips.first()
        assertEquals(ClipType.ANIMATED_SCENE, decodedClip.type)
        assertEquals(sampleEntry.baseKind, decodedClip.pinnedKind)
        assertEquals(sampleEntry.id, decodedClip.pinnedCatalogId)
        assertEquals(sampleEntry.bnTitle, decodedClip.pinnedLabel)
        assertEquals(sampleEntry.motion, decodedClip.pinnedMotion)

        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        vm.startNewProjectFromTemplate(NewsTemplateCatalog.getById("breaking_24"), includeSampleMedia = false)
        vm.addSamplePhotosToCurrentProject()
        val initialCount = vm.currentProject.value.clips.size
        assertTrue(initialCount >= 2)

        // Insert a Resource Pack item as a new scene clip after selected clip, then reorder via moveClip
        vm.selectClip(vm.currentProject.value.clips.first().id)
        vm.addCatalogSceneClip(sampleEntry)
        val withInserted = vm.currentProject.value
        assertEquals(initialCount + 1, withInserted.clips.size)
        val inserted = withInserted.clips[1]
        assertEquals(ClipType.ANIMATED_SCENE, inserted.type)
        assertEquals(sampleEntry.id, inserted.pinnedCatalogId)

        vm.moveClip(1, 0)
        assertEquals(inserted.id, vm.currentProject.value.clips.first().id)

        // Apply Auto-Edit Mode updates transitions, motions, and filter cleanly while keeping pinned scene clip
        vm.applyAutoEditMode(AutoEditMode.BREAKING_FAST)
        val afterMode = vm.currentProject.value
        assertEquals(AutoEditMode.BREAKING_FAST, afterMode.autoEditMode)
        assertTrue(afterMode.clips.all { it.filter == AutoEditMode.BREAKING_FAST.defaultFilter })
        assertTrue(afterMode.clips.any { it.id == inserted.id && it.pinnedCatalogId == sampleEntry.id })
    }

    @Test
    fun `custom tagged asset auto-match toggle places and clears tagged logo on uploaded footage`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        vm.startNewProjectFromTemplate(NewsTemplateCatalog.getById("breaking_24"), includeSampleMedia = false)
        vm.addSamplePhotosToCurrentProject()
        vm.updateScriptText("আজকের সংবাদে বিএমপি এবং বিএনপি সমাবেশ নিয়ে বড় ঘোষণা এসেছে।")

        val saved = AtomicBoolean(false)
        vm.saveCustomTaggedAsset(
            existingId = null,
            pickedSourceUri = null,
            existingImageUri = "drawable://img_sample_news_city",
            name = "বিএনপি লোগো",
            subtitle = "রাজনৈতিক দল",
            role = CustomAssetRole.LOGO_BADGE,
            rawTags = "বিএনপি, বিএমপি, BNP",
            motion = StickerMotion.POP_SPRING,
            enabled = true
        ) { ok ->
            if (ok) saved.set(true)
        }
        val saveDeadline = System.currentTimeMillis() + 5000L
        while (!saved.get() && System.currentTimeMillis() < saveDeadline) {
            Shadows.shadowOf(Looper.getMainLooper()).idle()
            Thread.sleep(20L)
        }
        assertTrue("Expected custom asset save callback", saved.get())

        // Wait until customAssets flow emits or setAutoMatchCustomAssetsOnFootage finishes syncing
        vm.setAutoMatchCustomAssetsOnFootage(true)
        val onDeadline = System.currentTimeMillis() + 3000L
        while (
            vm.currentProject.value.animatedStickers.none { it.catalogId.startsWith("custom_auto_") } &&
            System.currentTimeMillis() < onDeadline
        ) {
            Shadows.shadowOf(Looper.getMainLooper()).idle()
            Thread.sleep(20L)
        }

        // Add one manual sticker to confirm toggling OFF never deletes manual stickers
        vm.addAnimatedSticker(AnimatedStickerKind.BREAKING_SIREN)
        vm.setAutoMatchCustomAssetsOnFootage(true)
        Shadows.shadowOf(Looper.getMainLooper()).idle()

        val onProj = vm.currentProject.value
        val autoCustomStickers = onProj.animatedStickers.filter { it.catalogId.startsWith("custom_auto_") }
        assertTrue("Expected auto-matched custom logo on matching script over uploaded photos", autoCustomStickers.isNotEmpty())
        assertTrue(autoCustomStickers.all { it.customImageUri == "drawable://img_sample_news_city" })

        // Toggle OFF -> removes only custom_auto_* overlays while preserving manual sticker
        vm.setAutoMatchCustomAssetsOnFootage(false)
        val offDeadline = System.currentTimeMillis() + 3000L
        while (
            vm.currentProject.value.animatedStickers.any { it.catalogId.startsWith("custom_auto_") } &&
            System.currentTimeMillis() < offDeadline
        ) {
            Shadows.shadowOf(Looper.getMainLooper()).idle()
            Thread.sleep(20L)
        }

        val offProj = vm.currentProject.value
        assertTrue(offProj.animatedStickers.none { it.catalogId.startsWith("custom_auto_") })
        assertTrue("Manual sticker must stay when auto-match is turned OFF", offProj.animatedStickers.isNotEmpty())
    }

    @Test
    fun `pro motion graphics pack replaces sticker labels and defaults to broadcast motion cards`() {
        assertEquals("Motion FX", EditorToolTab.STICKERS.label)
        assertEquals("Motion Card + Text", AutoVisualMode.STICKER_TEXT.label)
        assertEquals("Open Motion FX", MotionCardStyle.NONE.label)

        val broadcastTemplate = NewsTemplateCatalog.getById("pro_motion_broadcast")
        val hudTemplate = NewsTemplateCatalog.getById("hud_data_motion")
        assertEquals("pro_motion_broadcast", broadcastTemplate.id)
        assertEquals("hud_data_motion", hudTemplate.id)

        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        vm.startNewProjectFromTemplate(broadcastTemplate, includeSampleMedia = false)
        vm.addAnimatedSticker(AnimatedStickerKind.TARGET_SCOPE)
        val firstManual = vm.currentProject.value.animatedStickers.last()
        assertEquals(MotionCardStyle.EDITORIAL_FRAME, firstManual.motionCardStyle)

        val hudEntry = StickerCatalogRegistry.allEntries.first {
            it.category == StickerCategory.DEFENSE_AVIATION_2D
        }
        vm.addCatalogSticker(hudEntry)
        val catalogInserted = vm.currentProject.value.animatedStickers.last()
        assertEquals(MotionCardStyle.TACTICAL_HUD_CARD, catalogInserted.motionCardStyle)
    }

    @Test
    fun `bundled lottie motion packs load and 1080p cinema compositor renders animated stage`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals(6, LottieMotionPackEngine.bundledAssetFiles.size)
        LottieMotionPackEngine.bundledAssetFiles.forEach { fileName ->
            val comp = LottieMotionPackEngine.getOrLoadComposition(context, fileName)
            assertTrue("Expected valid Lottie composition for $fileName", comp != null && comp.duration > 0f)
        }

        val renderer = NewsFrameRenderer(context, BitmapLoader(context))
        val tpl = NewsTemplateCatalog.getById("pro_motion_broadcast")
        val proj = NewsProject(
            title = tpl.name,
            primaryColorHex = tpl.primaryColorHex,
            accentColorHex = tpl.accentColorHex,
            lowerThirdStyle = tpl.lowerThirdStyle,
            headlineText = "সীমান্ত নিরাপত্তা ও রাডার মনিটরিং আপডেট",
            clips = listOf(
                MediaClip(
                    id = "clip_lottie_1",
                    uri = "scene://def_radar",
                    type = ClipType.ANIMATED_SCENE,
                    sceneThemeId = "BG_DEF_RADAR",
                    durationMs = 4000L,
                    pinnedKind = AnimatedStickerKind.TARGET_SCOPE,
                    pinnedLabel = "রাডার স্ক্যান"
                )
            ),
            animatedStickers = listOf(
                AnimatedStickerItem(
                    id = "st_lottie_1",
                    kind = AnimatedStickerKind.CHART_UP,
                    label = "ডেটা রিপোর্ট",
                    calloutBadge = "৮৫% প্রবৃদ্ধি",
                    motionCardStyle = MotionCardStyle.TACTICAL_HUD_CARD,
                    startMs = 0L,
                    endMs = 3500L
                )
            )
        )

        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        LottieMotionPackEngine.bundledAssetFiles.forEach { fileName ->
            val drew = LottieMotionPackEngine.drawAssetCentered(
                context = context,
                canvas = canvas,
                assetFileName = fileName,
                cx = 270f,
                cy = 480f,
                sizePx = 320f,
                localMs = 950L,
                alpha = 220
            )
            assertTrue("Expected Lottie asset $fileName to draw onto Canvas", drew)
        }
        renderer.renderFrame(canvas, 540, 960, proj, 0L, 768)
        renderer.renderFrame(canvas, 540, 960, proj, 1200L, 768)
        renderer.renderFrame(canvas, 540, 960, proj, 2800L, 768)
        bmp.recycle()
    }

    @Test
    fun `event reenactments render across keyframes and persist reenactmentSpec in repository`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val renderer = NewsFrameRenderer(context, BitmapLoader(context))
        val collisionSpec = EventReenactmentMatcher.matchEventForBeat(
            beatText = "ব্রাহ্মণবাড়িয়ায় লরির চাপায় অটোরিকশার ৩ যাত্রী নিহত, আহত ২ জন",
            parentCueText = "ব্রাহ্মণবাড়িয়ায় লরির চাপায় অটোরিকশার ৩ যাত্রী নিহত, আহত ২ জন",
            style = AutoContentStyle.ACCIDENT_DISASTER
        )!!
        val fireSpec = EventReenactmentMatcher.matchEventForBeat(
            beatText = "শর্টসার্কিট থেকে অগ্নিকাণ্ডে ১০ দোকান পুড়ে ৫০ লাখ টাকার ক্ষতি",
            parentCueText = "শর্টসার্কিট থেকে অগ্নিকাণ্ডে ১০ দোকান পুড়ে ৫০ লাখ টাকার ক্ষতি",
            style = AutoContentStyle.ACCIDENT_DISASTER
        )!!
        val textCutSpec = EventReenactmentMatcher.buildTextMotionCutSpec(
            beatText = "বিস্তারিত প্রতিবেদনে বিষয়টি উল্লেখ করা হয়েছে",
            parentCueText = "বিস্তারিত প্রতিবেদনে বিষয়টি উল্লেখ করা হয়েছে",
            metric = null
        )

        val clipTypesToTest = listOf(
            collisionSpec,
            fireSpec,
            EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.CRIME_FORENSICS,
                    leftActor = "CLUE_EVIDENCE",
                    rightActor = "HANDCUFFS",
                    statBadge = "গ্রেপ্তার ২",
                    headlinePhrase = "পুলিশি তদন্ত ও গ্রেপ্তার",
                    subTag = "অপরাধ ও তদন্ত"
                )
            ),
            EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.PROTEST_CLASH,
                    leftActor = "CROWD_A",
                    rightActor = "POLICE_RIOT",
                    statBadge = "ককটেল ও টিয়ারশেল",
                    headlinePhrase = "সড়কে বিক্ষোভ ও সংঘর্ষ",
                    subTag = "মাঠপর্যায়ের দৃশ্য"
                )
            ),
            EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.BORDER_RIVER_DRONE,
                    leftActor = "RIVER_BARRAGE",
                    rightActor = "FLOW_METER",
                    statBadge = "পানিবণ্টন সংকট",
                    headlinePhrase = "গঙ্গা চুক্তি ও নদী প্রবাহ",
                    subTag = "কূটনীতি ও সীমান্ত"
                )
            ),
            EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.AIR_WATER_DISASTER,
                    leftActor = "PLANE",
                    rightActor = "HELI_RESCUE",
                    statBadge = "নিহত ২৯ • জীবিত ১৬",
                    headlinePhrase = "বিমান দুর্ঘটনা ও উদ্ধার",
                    subTag = "ডকুমেন্টারি দৃশ্য"
                )
            ),
            EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.CYBER_AI_SHIELD,
                    leftActor = "CODE_MATRIX",
                    rightActor = "AI_SHIELD",
                    statBadge = "AI সাইবার প্রতিরক্ষা",
                    headlinePhrase = "এআই কোড স্ক্যান ও সাইবার সুরক্ষা",
                    subTag = "প্রযুক্তি বিশ্লেষণ"
                )
            ),
            EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = ReenactmentType.WEALTH_MARKET_STAT,
                    leftActor = "TREND_CHART",
                    rightActor = "COIN_VAULT",
                    statBadge = "৫০ লাখ টাকা",
                    headlinePhrase = "অর্থনীতি ও বাজার",
                    subTag = "ডেটা ও অর্থনীতি"
                )
            ),
            textCutSpec
        )

        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)
        clipTypesToTest.forEach { spec ->
            val proj = NewsProject(
                title = "Event Test",
                contentStyle = AutoContentStyle.ACCIDENT_DISASTER,
                headlineText = "সংবাদ পুনর্নির্মাণ",
                clips = listOf(
                    MediaClip(
                        id = "ev_clip",
                        uri = "scene://BG_BREAKING_RED",
                        type = ClipType.ANIMATED_SCENE,
                        sceneThemeId = "BG_BREAKING_RED",
                        durationMs = 3000L,
                        reenactmentSpec = spec
                    )
                )
            )
            // Render early approach, collision/impact peak, and post-impact stat callout keyframes
            renderer.renderFrame(canvas, 540, 960, proj, 450L, 768)
            renderer.renderFrame(canvas, 540, 960, proj, 1200L, 768)
            renderer.renderFrame(canvas, 540, 960, proj, 2250L, 768)
        }
        bmp.recycle()

        // Verify Room JSON persistence preserves reenactmentSpec and new AutoContentStyle values
        val db = NewsCutDatabase.getInstance(context)
        val repo = NewsProjectRepository(db.projectDao())
        val savedProj = NewsProject(
            title = "Road Collision News",
            contentStyle = AutoContentStyle.ACCIDENT_DISASTER,
            clips = listOf(
                MediaClip(
                    uri = "scene://BG_CRIME_SIREN",
                    type = ClipType.ANIMATED_SCENE,
                    sceneThemeId = "BG_CRIME_SIREN",
                    durationMs = 3000L,
                    reenactmentSpec = collisionSpec
                )
            )
        )
        val roundtrip = repo.decodeProject(repo.encodeProject(savedProj))
        assertEquals(AutoContentStyle.ACCIDENT_DISASTER, roundtrip.contentStyle)
        assertEquals(collisionSpec, roundtrip.clips.first().reenactmentSpec)
    }

    @Test
    fun factDocCinema_rendersAll18ScenesAndCreatesCleanStickerFreeProject() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val loader = BitmapLoader(context)
        val renderer = NewsFrameRenderer(context, loader)
        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        // Render every single FactDocSceneType across early & late animation keyframes
        FactDocSceneType.entries.forEachIndexed { idx, sceneType ->
            val spec = FactDocCinemaCodec.encode(
                ParsedFactDocSpec(
                    type = sceneType,
                    subVariant = "DEFAULT",
                    chapterNo = String.format("%02d", idx + 1),
                    chapterTitle = "অধ্যায় ${idx + 1} বিশ্লেষণ",
                    heroNumber = "৩৪ জন",
                    pillPrimary = "বাংলাদেশ • ২৫০ কিমি",
                    pillSecondary = "তথ্য ও প্রমাণ বিশ্লেষণ",
                    headlineText = "বিশেষ অনুসন্ধানী প্রতিবেদন",
                    coordTag = "23.810° N  90.412° E",
                    countValue = 34
                )
            )
            assertTrue(
                "FactDocCinemaRenderer failed on ${sceneType.name} at p=0.18",
                FactDocCinemaRenderer.drawFactDocScene(
                    canvas = canvas,
                    w = 540,
                    h = 960,
                    specRaw = spec,
                    progress = 0.18f,
                    localMs = 540L,
                    alpha = 255,
                    headlineFace = android.graphics.Typeface.DEFAULT_BOLD,
                    bengaliFace = android.graphics.Typeface.DEFAULT,
                    monoFace = android.graphics.Typeface.MONOSPACE
                )
            )
            assertTrue(
                "FactDocCinemaRenderer failed on ${sceneType.name} at p=0.82",
                FactDocCinemaRenderer.drawFactDocScene(
                    canvas = canvas,
                    w = 540,
                    h = 960,
                    specRaw = spec,
                    progress = 0.82f,
                    localMs = 2460L,
                    alpha = 255,
                    headlineFace = android.graphics.Typeface.DEFAULT_BOLD,
                    bengaliFace = android.graphics.Typeface.DEFAULT,
                    monoFace = android.graphics.Typeface.MONOSPACE
                )
            )
        }

        // Verify ViewModel dedicated Fact-Doc Cinema Studio creator produces sticker-free project & renders via NewsFrameRenderer
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        val clipCount = vm.createFactDocCinemaProject()
        assertTrue("Expected >= 6 Fact-Doc clips, got $clipCount", clipCount >= 6)
        val project = vm.currentProject.value
        assertEquals(AutoVisualMode.FACT_DOC_CINEMA, project.visualMode)
        assertTrue("Expected zero stickers in Fact-Doc Cinema project", project.animatedStickers.isEmpty())
        assertTrue("Expected zero mid-screen text overlays", project.textOverlays.isEmpty())
        assertFalse(project.showLiveBadge)
        assertFalse(project.showLowerThird)
        assertFalse(project.showTicker)
        assertEquals(SubtitlePresetStyle.FACT_MINT_PILL, project.subtitles.preset)
        assertTrue(project.clips.all { FactDocCinemaCodec.isFactDocSpec(it.reenactmentSpec) })

        renderer.renderFrame(canvas, 540, 960, project, 600L, 768)
        renderer.renderFrame(canvas, 540, 960, project, 5200L, 768)
        bmp.recycle()

        // Verify Room JSON persistence preserves AutoVisualMode.FACT_DOC_CINEMA + FDOC| specs
        val db = NewsCutDatabase.getInstance(context)
        val repo = NewsProjectRepository(db.projectDao())
        val roundtrip = repo.decodeProject(repo.encodeProject(project))
        assertEquals(AutoVisualMode.FACT_DOC_CINEMA, roundtrip.visualMode)
        assertEquals(project.clips.first().reenactmentSpec, roundtrip.clips.first().reenactmentSpec)
    }

    @Test
    fun cartoonStories_bd64Map_andCustomElementsOnlyStudio_renderAndResizeCleanly() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val loader = BitmapLoader(context)
        val renderer = NewsFrameRenderer(context, loader)
        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        // 1. Render all 10 new cartoon story & BD 64-district map reenactments at early + late keyframes
        val newCartoonTypes = listOf(
            ReenactmentType.BD_DISTRICT_MAP_SPOTLIGHT to ("bd_dist_coxs_bazar" to "bd_dist_dhaka"),
            ReenactmentType.POLICE_ARREST_CHASE to ("POLICE" to "SUSPECT"),
            ReenactmentType.COURT_VERDICT_SCENE to ("JUDGE" to "GAVEL"),
            ReenactmentType.ROBBERY_CRIME_ACTION to ("CITIZEN" to "THIEF"),
            ReenactmentType.BD_ADMIN_BRIEFING_SCENE to ("OFFICIAL" to "PODIUM"),
            ReenactmentType.MARKET_PRICE_SHOCK_SCENE to ("SHOPKEEPER" to "BUYER"),
            ReenactmentType.HOSPITAL_AMBULANCE_RESCUE to ("AMBULANCE" to "DOCTOR"),
            ReenactmentType.FLOOD_STORM_RESCUE_SCENE to ("RESCUE_BOAT" to "VILLAGE"),
            ReenactmentType.CORRUPTION_ACC_RAID_SCENE to ("OFFICIAL" to "CASH_CASE"),
            ReenactmentType.SOCIAL_STORY_DIALOGUE to ("কী ঘটেছে?" to "প্রত্যক্ষদর্শী")
        )
        newCartoonTypes.forEach { (type, actors) ->
            val spec = EventReenactmentCodec.encode(
                ParsedReenactmentSpec(
                    type = type,
                    leftActor = actors.first,
                    rightActor = actors.second,
                    statBadge = "৩ জন",
                    headlinePhrase = type.bnTitle,
                    subTag = "কার্টুন সংবাদ চিত্র"
                )
            )
            assertTrue(
                "EventReenactmentRenderer failed for ${type.name} at p=0.2",
                com.example.engine.EventReenactmentRenderer.drawEventReenactment(
                    canvas, 540, 960, spec, 0.2f, 600L, 255,
                    android.graphics.Typeface.DEFAULT_BOLD, android.graphics.Typeface.DEFAULT, android.graphics.Typeface.MONOSPACE
                )
            )
            assertTrue(
                "EventReenactmentRenderer failed for ${type.name} at p=0.8",
                com.example.engine.EventReenactmentRenderer.drawEventReenactment(
                    canvas, 540, 960, spec, 0.8f, 2400L, 255,
                    android.graphics.Typeface.DEFAULT_BOLD, android.graphics.Typeface.DEFAULT, android.graphics.Typeface.MONOSPACE
                )
            )
        }

        // 2. Render BD_DISTRICT_MAP_PIN and BD_ADMIN_NEWS_EMOJI catalog stickers + BG_CUSTOM_CLEAN_STAGE
        com.example.engine.AnimatedStickerCanvasRenderer.drawAnimatedSceneBackdrop(
            canvas, 540, 960, "BG_CUSTOM_CLEAN_STAGE", 0.5f, 1200L, 255
        )
        com.example.engine.AnimatedStickerCanvasRenderer.drawSticker(
            canvas = canvas,
            kind = AnimatedStickerKind.BD_DISTRICT_MAP_PIN,
            motion = StickerMotion.PULSE,
            centerX = 270f,
            centerY = 420f,
            sizePx = 300f,
            timeMs = 1500L,
            catalogId = "bd_dist_sylhet"
        )
        com.example.engine.AnimatedStickerCanvasRenderer.drawSticker(
            canvas = canvas,
            kind = AnimatedStickerKind.BD_ADMIN_NEWS_EMOJI,
            motion = StickerMotion.POP_SPRING,
            centerX = 270f,
            centerY = 420f,
            sizePx = 220f,
            timeMs = 1500L,
            catalogId = "bd_news_police"
        )

        // 3. Test ViewModel dedicated Custom Elements Only Studio + Apply Size to Matching
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        val clipCount = vm.createCustomElementsOnlyProject()
        assertTrue("Expected >= 4 clips in Custom Elements Only Studio, got $clipCount", clipCount >= 4)
        val customProject = vm.currentProject.value
        assertEquals(AutoVisualMode.CUSTOM_ELEMENTS_ONLY, customProject.visualMode)
        assertTrue("Expected zero built-in stickers when vault is empty", customProject.animatedStickers.isEmpty())
        assertTrue("Expected clean studio backdrop", customProject.clips.all { it.sceneThemeId == "BG_CUSTOM_CLEAN_STAGE" })

        // Verify applyStickerScaleToMatching propagates resize across duplicate placements of same asset
        val st1 = AnimatedStickerItem(
            id = "s1",
            kind = AnimatedStickerKind.BREAKING_SIREN,
            catalogId = "custom_dhaka",
            customImageUri = "file:///dhaka.png",
            scale = 2.40f,
            xNorm = 0.50f,
            yNorm = 0.42f,
            startMs = 0L,
            endMs = 2000L
        )
        val st2 = st1.copy(id = "s2", scale = 1.10f, startMs = 2000L, endMs = 4000L)
        vm.openProject(customProject.copy(animatedStickers = listOf(st1, st2)))
        val updatedCount = vm.applyStickerScaleToMatching("s1")
        assertEquals(2, updatedCount)
        assertTrue(vm.currentProject.value.animatedStickers.all { kotlin.math.abs(it.scale - 2.40f) < 0.01f })

        renderer.renderFrame(canvas, 540, 960, vm.currentProject.value, 500L, 768)
        bmp.recycle()
    }

    @Test
    fun scriptFootagePlanner_webDataUriDownloadAndAutoEditTimelineBuild() = kotlinx.coroutines.runBlocking {
        val app = ApplicationProvider.getApplicationContext<Application>()

        // 1. Verify base64 data:image/png download saves cleanly into app-private custom_assets vault
        val tinyBmp = android.graphics.Bitmap.createBitmap(16, 16, android.graphics.Bitmap.Config.ARGB_8888)
        tinyBmp.eraseColor(android.graphics.Color.CYAN)
        val baos = java.io.ByteArrayOutputStream()
        tinyBmp.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, baos)
        tinyBmp.recycle()
        val dataUri = "data:image/png;base64," + android.util.Base64.encodeToString(baos.toByteArray(), android.util.Base64.NO_WRAP)

        val dl = com.example.engine.WebMediaDownloader.downloadImageOrGifToVault(app, dataUri)
        assertTrue("Expected downloaded file URI, got error=${dl.errorMessage}", dl.fileUri.startsWith("file://"))
        assertFalse(dl.isGif)
        assertTrue(dl.byteSize > 0L)

        // 2. Load sample Bengali SRT into Footage Planner, assign downloaded media, and build auto-edited timeline
        val vm = NewsEditorViewModel(app)
        val shotCount = vm.loadSampleScriptForFootageShots()
        assertEquals(5, shotCount)
        val firstShot = vm.scriptFootageShots.value.first()
        vm.assignVaultAssetToShot(
            shotId = firstShot.id,
            asset = com.example.model.CustomTaggedAsset(
                id = "test_vault_photo",
                name = "ঢাকা পুলিশ অভিযান",
                imageUri = dl.fileUri,
                role = com.example.model.CustomAssetRole.BACKGROUND_SCENE,
                tags = listOf("ঢাকা", "পুলিশ")
            )
        )
        assertTrue(vm.scriptFootageShots.value.first().isFilled)

        var builtCount = -1
        vm.buildAutoEditedVideoFromFootageShots(includeTextMotionFx = true) { count ->
            builtCount = count
        }
        val deadline = System.currentTimeMillis() + 5000L
        while (builtCount < 0 && System.currentTimeMillis() < deadline) {
            org.robolectric.Shadows.shadowOf(android.os.Looper.getMainLooper()).idle()
            Thread.sleep(25L)
        }
        assertEquals(5, builtCount)
        val builtProject = vm.currentProject.value
        assertEquals(AutoVisualMode.CUSTOM_ELEMENTS_ONLY, builtProject.visualMode)
        assertEquals(ClipType.PHOTO, builtProject.clips.first().type)
        assertEquals(dl.fileUri, builtProject.clips.first().uri)
        assertEquals(4200L, builtProject.clips.first().durationMs)
    }

    @Test
    fun documentaryAtoZRenderer_drawsAll30KindsAnd12BackdropsCleanly() {
        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        // 1. Render all 12 animated Documentary Scene Backdrops across early & late timestamps
        com.example.engine.DocumentaryAtoZRenderer.DOC_BACKDROP_THEMES.forEach { themeId ->
            assertTrue(
                "Expected drawDocAtoZBackdrop to handle $themeId",
                com.example.engine.DocumentaryAtoZRenderer.drawDocAtoZBackdrop(
                    canvas = canvas, w = 540, h = 960, themeId = themeId,
                    progress = 0.45f, localMs = 1800L, alpha = 255
                )
            )
            com.example.engine.AnimatedStickerCanvasRenderer.drawAnimatedSceneBackdrop(
                canvas = canvas, w = 540, h = 960, categoryName = themeId,
                progress = 0.85f, localMs = 3400L, alpha = 255
            )
        }

        // 2. Render all 30 DOC_AZ_* and DOC_MAT_* procedural documentary visuals
        val docKinds = AnimatedStickerKind.entries.filter {
            it.name.startsWith("DOC_AZ_") || it.name.startsWith("DOC_MAT_")
        }
        assertEquals(30, docKinds.size)
        docKinds.forEach { kind ->
            assertTrue(
                "Expected DocumentaryAtoZRenderer to draw ${kind.name}",
                com.example.engine.DocumentaryAtoZRenderer.drawDocumentaryShape(
                    canvas = canvas,
                    kind = kind,
                    r = 140f,
                    t = 1.6f,
                    alpha = 255,
                    labelText = kind.bnTitle,
                    typeface = android.graphics.Typeface.DEFAULT_BOLD
                )
            )
            com.example.engine.AnimatedStickerCanvasRenderer.drawSticker(
                canvas = canvas,
                kind = kind,
                motion = kind.defaultMotion,
                centerX = 270f,
                centerY = 460f,
                sizePx = 280f,
                timeMs = 1600L,
                labelText = kind.bnTitle
            )
        }
        bmp.recycle()
    }

    @Test
    fun quickSceneOverride_switchesClipBetweenMapQuoteStatCustomCleanAndRendersCleanly() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = NewsEditorViewModel(app)
        val renderer = NewsFrameRenderer(app, BitmapLoader(app))

        // Build a 2-clip project with Bengali cues + an overlapping sticker to verify sticker cleanup on override
        val clip1 = MediaClip(
            id = "clip_override_1",
            uri = "scene://BG_BREAKING_RED",
            type = ClipType.ANIMATED_SCENE,
            title = "Original Clip",
            durationMs = 3000L,
            sourceDurationMs = 3000L,
            trimEndMs = 3000L,
            sceneThemeId = "BG_BREAKING_RED"
        )
        val clip2 = MediaClip(
            id = "clip_override_2",
            uri = "scene://BG_STUDIO_BLUE",
            type = ClipType.ANIMATED_SCENE,
            title = "Second Clip",
            durationMs = 3000L,
            sourceDurationMs = 3000L,
            trimEndMs = 3000L,
            sceneThemeId = "BG_STUDIO_BLUE"
        )
        val cues = listOf(
            com.example.model.SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "সিলেট জেলায় ২৫০ কোটি টাকার নতুন প্রকল্প নিয়ে সংবাদ সম্মেলন।"),
            com.example.model.SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "পরবর্তী ধাপে বাস্তবায়ন শুরু হবে।")
        )
        val initialSticker = AnimatedStickerItem(
            id = "st_overlap_1",
            kind = AnimatedStickerKind.BREAKING_SIREN,
            startMs = 0L,
            endMs = 2800L
        )
        val proj = vm.currentProject.value.copy(
            clips = listOf(clip1, clip2),
            animatedStickers = listOf(initialSticker),
            subtitles = vm.currentProject.value.subtitles.copy(cues = cues)
        )
        vm.openProject(proj)

        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        // 1. MAP override -> detects Sylhet district map spotlight and removes overlapping sticker
        assertTrue(vm.applyQuickSceneOverride("clip_override_1", com.example.model.QuickSceneOverride.MAP))
        val mapClip = vm.currentProject.value.clips.first()
        assertTrue("Expected BD_DISTRICT_MAP_SPOTLIGHT for Sylhet cue, got ${mapClip.reenactmentSpec}", mapClip.reenactmentSpec.contains("BD_DISTRICT_MAP_SPOTLIGHT"))
        assertTrue("Overlapping sticker should be cleared on override", vm.currentProject.value.animatedStickers.isEmpty())
        renderer.renderFrame(canvas, 540, 960, vm.currentProject.value, 900L, 768)

        // 2. QUOTE override
        assertTrue(vm.applyQuickSceneOverride("clip_override_1", com.example.model.QuickSceneOverride.QUOTE))
        assertTrue(vm.currentProject.value.clips.first().reenactmentSpec.contains("QUOTE_CARD"))
        renderer.renderFrame(canvas, 540, 960, vm.currentProject.value, 900L, 768)

        // 3. STAT override -> extracts ২৫০ কোটি
        assertTrue(vm.applyQuickSceneOverride("clip_override_1", com.example.model.QuickSceneOverride.STAT))
        val statClip = vm.currentProject.value.clips.first()
        assertTrue(statClip.reenactmentSpec.contains("STAT_CARD"))
        assertTrue(statClip.reenactmentSpec.contains("২৫০"))
        renderer.renderFrame(canvas, 540, 960, vm.currentProject.value, 900L, 768)

        // 4. CLEAN override -> Clean Documentary Panel with zero stickers
        assertTrue(vm.applyQuickSceneOverride("clip_override_1", com.example.model.QuickSceneOverride.CLEAN))
        val cleanClip = vm.currentProject.value.clips.first()
        assertEquals("BG_CUSTOM_CLEAN_STAGE", cleanClip.sceneThemeId)
        assertTrue(cleanClip.reenactmentSpec.contains("TEXT_MOTION_CUT"))
        renderer.renderFrame(canvas, 540, 960, vm.currentProject.value, 900L, 768)

        // 5. CUSTOM override: returns false when vault is empty (prompts gallery picker) and converts to PHOTO when vault has an asset
        val (_, appliedEmpty) = com.example.engine.NewsMatchSafetyEngine.applyQuickOverrideToClip(
            clip = cleanClip,
            override = com.example.model.QuickSceneOverride.CUSTOM,
            cueText = cues.first().text,
            customVault = emptyList(),
            clipIndex = 0
        )
        assertFalse(appliedEmpty)
        val (photoClip, appliedCustom) = com.example.engine.NewsMatchSafetyEngine.applyQuickOverrideToClip(
            clip = cleanClip,
            override = com.example.model.QuickSceneOverride.CUSTOM,
            cueText = cues.first().text,
            customVault = listOf(
                com.example.model.CustomTaggedAsset(
                    id = "sylhet_photo_override",
                    name = "সিলেট প্রকল্প",
                    imageUri = "drawable://img_sample_news_city",
                    role = com.example.model.CustomAssetRole.BACKGROUND_SCENE,
                    tags = listOf("সিলেট", "প্রকল্প")
                )
            ),
            clipIndex = 0
        )
        assertTrue(appliedCustom)
        assertEquals(ClipType.PHOTO, photoClip.type)
        assertEquals("drawable://img_sample_news_city", photoClip.uri)

        bmp.recycle()
    }

    @Test
    fun `packSceneSlots mapLayer cameraPresets bengaliFonts and renderGuardGapHold render cleanly`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val context = ApplicationProvider.getApplicationContext<Context>()
        com.example.engine.PackManifestLoader.clearCache()
        val manifest = com.example.engine.PackManifestLoader.load(context)
        assertTrue("Expected >= 95 items from Android assets/pack_manifest.json", manifest.items.size >= 95)

        val vm = NewsEditorViewModel(app)
        vm.startNewProjectFromTemplate(NewsTemplateCatalog.getById("breaking_24"), includeSampleMedia = false)
        val shortCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 900L, text = "ঢাকায়"),
            SubtitleCue(index = 2, startMs = 950L, endMs = 1900L, text = "আদালতে"),
            SubtitleCue(index = 3, startMs = 1950L, endMs = 3100L, text = "গুরুত্বপূর্ণ রায়"),
            SubtitleCue(index = 4, startMs = 4000L, endMs = 5200L, text = "ভারতের সাথে"),
            SubtitleCue(index = 5, startMs = 5250L, endMs = 6800L, text = "সীমান্ত বৈঠক")
        )
        vm.updateSubtitleConfig { it.copy(cues = shortCues, font = SubtitleFontOption.NOTO_SANS_BENGALI) }

        val slotCount = vm.applyAutoPackSceneSlots()
        assertEquals(2, slotCount)
        assertEquals("Untouched word-by-word cues must stay intact", 5, vm.currentProject.value.subtitles.cues.size)

        val firstClipId = vm.currentProject.value.clips.first().id
        vm.updateClipCameraPreset(firstClipId, com.example.model.CameraPreset.SPLIT_VS_COMPOSER)
        assertEquals(
            com.example.model.CameraPreset.SPLIT_VS_COMPOSER,
            vm.currentProject.value.clips.first().sceneSlots?.cameraPreset
        )
        vm.cycleClipSceneSlot(firstClipId, com.example.engine.PackItemKind.MAP)

        // Render 9:16 frames across active beat, inter-beat gap (3550ms), second beat, and end tail (8500ms)
        val renderer = NewsFrameRenderer(context, BitmapLoader(context))
        val bmp = Bitmap.createBitmap(540, 960, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bmp)

        val fontsToVerify = listOf(
            SubtitleFontOption.HIND_SILIGURI,
            SubtitleFontOption.NOTO_SANS_BENGALI,
            SubtitleFontOption.KALPURUSH_SERIF
        )
        fontsToVerify.forEach { fontOpt ->
            val proj = vm.currentProject.value.copy(
                aspectRatio = AspectRatioOption.RATIO_9_16,
                subtitles = vm.currentProject.value.subtitles.copy(font = fontOpt),
                textOverlays = listOf(
                    TextOverlayItem(
                        text = "মূল তথ্য: পরীক্ষামূলক কার্ড",
                        startMs = 0L,
                        endMs = 7000L,
                        style = OverlayStyle.DOC_FACT_CHIP
                    )
                )
            )
            renderer.renderFrame(canvas, 540, 960, proj, 1200L, 512)
            renderer.renderFrame(canvas, 540, 960, proj, 3550L, 512) // inter-beat gap hold
            renderer.renderFrame(canvas, 540, 960, proj, 5600L, 512)
            renderer.renderFrame(canvas, 540, 960, proj, 8500L, 512) // end-of-timeline hold
        }

        // Verify storyboard.json round-trip directly in ViewModel
        val exported = com.example.engine.StoryboardJsonCodec.exportStoryboardJson(vm.currentProject.value)
        assertTrue(vm.importStoryboardJsonString(exported))
        assertEquals(5, vm.currentProject.value.subtitles.cues.size)

        bmp.recycle()
    }
}



