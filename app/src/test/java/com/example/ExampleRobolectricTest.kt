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
import com.example.model.AutoVisualMode
import com.example.model.NewsTemplateCatalog
import com.example.model.NewsTransition
import com.example.model.PhotoMotionPreset
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import com.example.viewmodel.NewsEditorViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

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
}

