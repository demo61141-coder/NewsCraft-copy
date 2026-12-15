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
import com.example.model.NewsTemplateCatalog
import com.example.model.NewsTransition
import com.example.model.PhotoMotionPreset
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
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
    }
}

