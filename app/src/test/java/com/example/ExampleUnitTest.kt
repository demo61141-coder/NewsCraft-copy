package com.example

import com.example.engine.AudioMixEncoder
import com.example.engine.BeatSemanticIntent
import com.example.engine.EventReenactmentCodec
import com.example.engine.EventReenactmentMatcher
import com.example.engine.FactDocCinemaCodec
import com.example.engine.FactDocCinemaPlanner
import com.example.engine.FactDocSceneType
import com.example.engine.OfflineStoryboardEngine
import com.example.engine.ProceduralBgmSynth
import com.example.engine.ReenactmentType
import com.example.engine.SrtParser
import com.example.engine.SvgVectorSceneRenderer
import com.example.engine.VehicleVariant
import com.example.engine.YuvConverter
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.AspectRatioOption
import com.example.model.AudioConfig
import com.example.model.AutoContentStyle
import com.example.model.AutoSfxKind
import com.example.model.AutoVisualMode
import com.example.model.ClipType
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.MediaClip
import com.example.model.parseCustomAssetTags
import com.example.model.MotionCardStyle
import com.example.engine.BgmPresetCatalog
import com.example.engine.VectorMotionEngine
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LayerBlurMode
import com.example.model.NewsFilter
import com.example.model.PathAnchorPoint
import com.example.model.VectorMorphShape
import com.example.model.VectorPathPreset
import com.example.model.NewsProject
import com.example.model.NewsTemplateCatalog
import com.example.model.NewsTransition
import com.example.model.OverlayStyle
import com.example.model.PhotoMotionPreset
import com.example.model.SubtitleFontOption
import com.example.model.StickerCatalogPart35
import com.example.model.StickerCatalogPart36
import com.example.model.StickerCatalogPart37
import com.example.model.StickerCatalogPart38
import com.example.model.StickerCatalogPart39
import com.example.model.StickerCatalogPart40
import com.example.model.StickerCatalogPart41
import com.example.model.StickerCatalogPart42
import com.example.model.StickerCatalogPart43
import com.example.model.StickerCatalogPart44
import com.example.model.StickerCatalogPart45
import com.example.model.StickerCatalogPart46
import com.example.model.StickerCatalogPart47
import com.example.model.StickerCatalogPart48
import com.example.model.StickerCatalogPart49
import com.example.model.StickerCatalogPart50
import com.example.model.StickerCatalogPart51
import com.example.model.StickerCatalogPart56
import com.example.model.StickerCatalogPart57
import com.example.model.StickerCatalogPart58
import com.example.model.StickerCatalogPart59
import com.example.model.StickerCatalogPart60
import com.example.model.StickerCatalogPart61
import com.example.model.StickerCatalogPart62
import com.example.model.StickerCatalogPart63
import com.example.model.StickerCatalogPart64
import com.example.model.StickerCatalogPart65
import com.example.model.StickerCatalogPart74
import com.example.model.StickerCatalogPart75
import com.example.model.StickerCatalogPart76
import com.example.model.StickerCatalogPart77
import com.example.model.StickerCatalogPart78
import com.example.model.StickerCatalogPart79
import com.example.model.StickerCatalogPart80
import com.example.model.StickerCatalogPart81
import com.example.model.StickerCatalogPart82
import com.example.model.StickerCatalogPart83
import com.example.model.StickerCatalogPart84
import com.example.model.StickerCatalogPart85
import com.example.model.StickerCatalogPart86
import com.example.model.StickerCatalogPart87
import com.example.model.StickerCatalogPart88
import com.example.model.StickerCatalogPart89
import com.example.model.StickerCatalogRegistry
import com.example.model.StickerCategory
import com.example.model.StickerMotion
import com.example.model.SubtitleAnimation
import com.example.model.SubtitleCue
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.ByteBuffer
import kotlin.math.abs

class ExampleUnitTest {

    @Test
    fun templates_motions_and_transitions_are_complete() {
        assertTrue(NewsTemplateCatalog.templates.size >= 12)
        assertTrue(PhotoMotionPreset.entries.size >= 10)
        assertTrue(NewsTransition.entries.size >= 10)
    }

    @Test
    fun project_totalDuration_and_transition_offsets_are_exact() {
        val project = NewsProject(
            clips = listOf(
                MediaClip(uri = "drawable://img_sample_news_city", type = ClipType.PHOTO, durationMs = 3000L, speed = 1.0f),
                MediaClip(uri = "drawable://img_sample_news_tech", type = ClipType.PHOTO, durationMs = 4000L, speed = 2.0f),
                MediaClip(uri = "drawable://img_studio_hero", type = ClipType.PHOTO, durationMs = 3000L, speed = 1.0f)
            ),
            audio = AudioConfig(sfxOnTransitions = true)
        )
        assertEquals(8000L, project.totalDurationMs)
        val offsets = AudioMixEncoder.computeTransitionSampleIndices(project)
        assertEquals(2, offsets.size)
        assertEquals((3000L * 44100L) / 1000L, offsets[0])
        assertEquals((5000L * 44100L) / 1000L, offsets[1])
    }

    @Test
    fun yuvConverter_produces_valid_semiPlanar_and_planar_yuv420() {
        val w = 16
        val h = 16
        val argb = IntArray(w * h) { idx ->
            if (idx < (w * h) / 2) 0xFFE11D48.toInt() else 0xFF06B6D4.toInt()
        }
        val expectedSize = w * h * 3 / 2

        val semiBuf = ByteBuffer.allocate(expectedSize)
        YuvConverter.writeArgbToYuvBuffer(argb, w, h, semiBuf, semiPlanar = true)
        val topY = semiBuf.get(0).toInt() and 0xFF
        val bottomY = semiBuf.get(w * h - 1).toInt() and 0xFF
        assertTrue(topY != bottomY)

        val planarBuf = ByteBuffer.allocate(expectedSize)
        YuvConverter.writeArgbToYuvBuffer(argb, w, h, planarBuf, semiPlanar = false)
        assertTrue(planarBuf.get(w * h) != planarBuf.get(w * h + (w * h / 4)))
    }

    @Test
    fun procedural_bgm_and_transition_sfx_are_nonSilent() {
        val bed = ProceduralBgmSynth.generateLoopPcm("urgent_pulse")
        assertTrue(bed.any { abs(it.toInt()) > 500 })

        val sfx = ProceduralBgmSynth.generateTransitionSfxPcm()
        assertTrue(sfx.any { abs(it.toInt()) > 500 })
    }

    @Test
    fun srtParser_parses_bengali_and_english_cues_correctly() {
        val rawSrt = """
            |${'\uFEFF'}1
            |00:00:01,250 --> 00:00:04,500
            |<i>ঢাকার শাহজালাল</i>
            |আন্তর্জাতিক বিমানবন্দরে
            |
            |2
            |00:00:05.000 --> 00:00:08,100
            |Breaking News Update
        """.trimMargin()

        val cues = SrtParser.parse(rawSrt)
        assertEquals(2, cues.size)
        assertEquals(1250L, cues[0].startMs)
        assertEquals(4500L, cues[0].endMs)
        assertEquals("ঢাকার শাহজালাল\nআন্তর্জাতিক বিমানবন্দরে", cues[0].text)
        assertEquals(5000L, cues[1].startMs)
        assertEquals(8100L, cues[1].endMs)
        assertEquals("Breaking News Update", cues[1].text)
    }

    @Test
    fun offlineStoryboard_matches_az_keywords_and_builds_animated_scenes() {
        val script = """
            00:00 - 00:03 সীমান্তে যুদ্ধ ও গুলি বিনিময় শুরু
            00:03 - 00:06 পদ্মা নদীতে লঞ্চ ও নৌকা চলাচল করছে
            00:06 - 00:09 শহরের রাস্তায় গাড়ি ও গাছপালা দেখা যাচ্ছে
            00:09 - 00:12 আকাশে বিমান ও পাখি উড়ছে
        """.trimIndent()

        val cues = OfflineStoryboardEngine.parseScriptToTimedCues(script)
        assertEquals(4, cues.size)

        val warMatch = OfflineStoryboardEngine.matchStickersForText(cues[0].text)
        assertTrue(warMatch.any { it.category == StickerCategory.WAR_FIGHT })

        val riverMatch = OfflineStoryboardEngine.matchStickersForText(cues[1].text)
        assertTrue(riverMatch.any { it == AnimatedStickerKind.RIVER_LAUNCH || it == AnimatedStickerKind.RIVER_WAVES })

        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT)
        )
        assertEquals(4, board.sceneClips.size)
        assertTrue(board.sceneClips.all { it.type == ClipType.ANIMATED_SCENE })
        assertTrue(board.stickers.size >= 4)
        assertTrue(AnimatedStickerKind.entries.size >= 60)
    }

    @Test
    fun offlineStoryboard_handles_news_domains_and_random_unknown_keywords() {
        val cases = listOf(
            "মহাসড়কে ভয়াবহ দুর্ঘটনায় এক্সিডেন্ট হয়েছে" to AnimatedStickerKind.ACCIDENT_CRASH,
            "হাসপাতালে অনেক মানুষ আহত অবস্থায় ভর্তি" to AnimatedStickerKind.INJURED_MEDICAL,
            "ঘটনাস্থলে তিনজন নিহত হয়েছেন" to AnimatedStickerKind.CASUALTY_TRIBUTE,
            "বিদ্যুতের লোডশেডিং বেড়ে গেছে" to AnimatedStickerKind.ELECTRIC_POWER,
            "রান্নার গ্যাস সিলিন্ডার সংকট" to AnimatedStickerKind.GAS_CYLINDER,
            "নিত্যপণ্যের বাজারে পণ্যের দাম ও চার্ট" to AnimatedStickerKind.GOODS_MARKET,
            "সরকারি চাকরি নিয়োগ বিজ্ঞপ্তি প্রকাশ" to AnimatedStickerKind.JOB_CAREER,
            "ইসলামিক জলসা ও মসজিদে নামাজ" to AnimatedStickerKind.MOSQUE_ISLAMIC,
            "সরকার সংসদে নতুন আইন পাস করেছে" to AnimatedStickerKind.GOVERNMENT_PARLIAMENT,
            "নতুন স্মার্ট কার্ড ও এনআইডি বিতরণ" to AnimatedStickerKind.ID_CARD_PASSPORT
        )
        cases.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence' but got $matched", expectedKind in matched)
        }

        // Completely random unknown words should generate a DYNAMIC_KEYWORD_CARD with extracted keyword
        val randomSentence = "আজকে ক্যাকটাস উদ্ভিদের জেরোফাইটিক রূপান্তর প্রক্রিয়া"
        val fallback = OfflineStoryboardEngine.matchVisualForSentence(randomSentence)
        assertEquals(1, fallback.size)
        assertEquals(AnimatedStickerKind.DYNAMIC_KEYWORD_CARD, fallback.first().first)
        assertTrue(fallback.first().second.isNotBlank())
    }

    @Test
    fun catalog_has_over_550_items_and_user_srt_produces_varied_multibeat_visuals() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 550+ stickers, got ${all.size}", all.size >= 550)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)
        assertTrue(all.any { it.category == StickerCategory.SOCIAL_BRANDS && it.id == "brand_facebook" })
        assertTrue(all.any { it.category == StickerCategory.SOCIAL_BRANDS && it.id == "brand_youtube" })
        assertTrue(all.any { it.category == StickerCategory.BACKGROUNDS })

        val bandarbanSrt = """
            1
            00:00:00,000 --> 00:00:10,520
            বান্দরবানের সীমান্তে সশস্ত্র গোষ্ঠী কুকি চিন ন্যাশনাল ফ্রন্টের সঙ্গে গোলাগুলিতে নিহত বিজিবি সদস্য সিপাহি রাজন চন্দ্র রায়ের মরদেহ শনিবার রাষ্ট্রীয় মর্যাদায় দাহ করা হয়েছে।

            2
            00:00:11,020 --> 00:00:18,980
            হেলিকপ্টারে করে তাঁর মরদেহ ময়মনসিংহের ঈশ্বরগঞ্জ উপজেলার কুমারুলী গ্রামের বাড়িতে নেওয়া হলে স্বজন ও এলাকাবাসী কান্নায় ভেঙে পড়েন।

            3
            00:00:19,480 --> 00:00:31,410
            গত বৃহস্পতিবার বিকেলে বান্দরবানের রুমা উপজেলার হাতিছড়া সীমান্ত এলাকায় সীমান্ত সড়ক নির্মাণ প্রকল্পের কাজের সময় কেএনএফের সঙ্গে গোলাগুলিতে এক সেনাসদস্য ও তিন বিজিবি সদস্য নিহত হন।

            4
            00:00:31,910 --> 00:00:42,480
            বিজিবির মহাপরিচালক মেজর জেনারেল মোহাম্মদ আশরাফুজ্জামান সিদ্দিকী জানিয়েছেন, এই হামলা পূর্বপরিকল্পিত এবং পার্বত্য চট্টগ্রামে অশান্তি সৃষ্টি করাই এর উদ্দেশ্য।

            5
            00:00:42,980 --> 00:00:50,600
            এই ঘটনায় এক বিজিবি সদস্য ও দুই বেসামরিক গাড়িচালক এখনো নিখোঁজ রয়েছেন এবং তাঁদের সন্ধানে উদ্ধার অভিযান চলছে।

            6
            00:00:51,100 --> 00:00:57,610
            সিপাহি রাজন চন্দ্র রায়ের স্ত্রী ও দুই শিশুসন্তানকে হারিয়ে পরিবারে নেমে এসেছে গভীর শোক ও অনিশ্চয়তা।

            7
            00:00:58,110 --> 00:01:07,840
            সীমান্তের নিরাপত্তায় নিয়োজিত সদস্যদের এমন আত্মত্যাগ ও পাহাড়ে সশস্ত্র হামলার ঘটনা দেশের নিরাপত্তা ও শান্তি নিয়ে নতুন করে প্রশ্ন তুলেছে।
        """.trimIndent()

        val cues = SrtParser.parse(bandarbanSrt)
        assertEquals(7, cues.size)

        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT, NewsTransition.ZOOM_CUT)
        )

        // Long 7-12s cues must subdivide into >= 22 rapid dynamic visual beats (~2.1s each)
        assertTrue("Expected >= 22 beats, got ${board.sceneClips.size}", board.sceneClips.size >= 22)
        assertTrue("Expected >= 22 diverse stickers, got ${board.stickers.size}", board.stickers.size >= 22)

        // Ensure rich diversity of distinct sticker IDs across the 7 cues
        val distinctCatalogIds = board.stickers.map { it.catalogId }.distinct()
        assertTrue("Expected >= 14 distinct stickers, got $distinctCatalogIds", distinctCatalogIds.size >= 14)

        // Adjacent scene backdrops must not stay identical across beats
        val sameBgConsecutive = board.sceneClips.zipWithNext().count { (a, b) -> a.sceneThemeId == b.sceneThemeId }
        assertEquals(0, sameBgConsecutive)
    }

    @Test
    fun catalog_has_over_1650_items_and_audio_sync_covers_new_domains() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 1650+ stickers, got ${all.size}", all.size >= 1650)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val domainChecks = listOf(
            "স্টার্টআপ ব্যবসা ও কোম্পানি বিনিয়োগ" to setOf(AnimatedStickerKind.BUSINESS_OFFICE, AnimatedStickerKind.HANDSHAKE, AnimatedStickerKind.MONEY_COIN, AnimatedStickerKind.CHART_UP, AnimatedStickerKind.GLOBE_TRADE),
            "কৃত্রিম বুদ্ধিমত্তা এআই ও সফটওয়্যার টেকনোলজি" to setOf(AnimatedStickerKind.AI_ROBOT, AnimatedStickerKind.LAPTOP_CODE, AnimatedStickerKind.TECH_CHIP),
            "বিশুদ্ধ পানি সরবরাহ ও বন্যা পরিস্থিতি" to setOf(AnimatedStickerKind.WATER_DROP, AnimatedStickerKind.FLOOD_SUBMERGE, AnimatedStickerKind.RIVER_WAVES),
            "নীল আকাশ মেঘ ও রাতের তারা" to setOf(AnimatedStickerKind.SKY_CLOUDS, AnimatedStickerKind.MOON_STARS, AnimatedStickerKind.RAINBOW_SKY),
            "সাধারণ মানুষ পরিবার ও নাগরিক" to setOf(AnimatedStickerKind.MAN_ANCHOR, AnimatedStickerKind.FAMILY_GROUP, AnimatedStickerKind.WOMAN_PERSON, AnimatedStickerKind.CROWD_PEOPLE),
            "চাকু ও ছুরি ধরে ছিনতাই ঘটনা" to setOf(AnimatedStickerKind.KNIFE_DAGGER),
            "রাস্তায় দুই পক্ষের মারামারি ও হাতাহাতি" to setOf(AnimatedStickerKind.PUNCH_BRAWL, AnimatedStickerKind.FIGHT_CLASH)
        )
        domainChecks.forEach { (sentence, expectedSet) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected any of $expectedSet for '$sentence', got $matched", matched.any { it in expectedSet })
        }

        // Plain script paired with 45s uploaded audio must span the full 45s duration cleanly
        val audioCues = OfflineStoryboardEngine.parseScriptToTimedCues(
            rawScript = "ব্যবসা ও টেকনোলজি এগিয়ে যাচ্ছে। পানির সংকট ও আকাশে মেঘ জমেছে। মানুষ চাকু ও মারামারি থেকে মুক্তি চায়।",
            totalAudioMs = 45_000L
        )
        assertEquals(45_000L, audioCues.last().endMs)
        val audioBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = audioCues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT)
        )
        assertTrue("Expected >= 14 audio-synced visual beats for 45s audio, got ${audioBoard.sceneClips.size}", audioBoard.sceneClips.size >= 14)
        assertEquals(0, audioBoard.sceneClips.zipWithNext().count { (a, b) -> a.sceneThemeId == b.sceneThemeId })
    }

    @Test
    fun catalog_has_over_2200_items_and_matches_all_creative_and_news_elements() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 2200+ stickers, got ${all.size}", all.size >= 2200)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val checks = listOf(
            "arrow pointer direction" to AnimatedStickerKind.ARROW_POINTER,
            "doodle scribble sketch" to AnimatedStickerKind.DOODLE_SCRIBBLE,
            "censored blur block" to AnimatedStickerKind.CENSORED_BAR,
            "reaction emoji expression" to AnimatedStickerKind.REACTION_EMOJI,
            "symbol badge icon" to AnimatedStickerKind.SYMBOL_BADGE,
            "countdown timer 321" to AnimatedStickerKind.COUNTDOWN_TIMER,
            "celebration party confetti" to AnimatedStickerKind.CELEBRATION_CONFETTI,
            "glitch vhs rgb distortion" to AnimatedStickerKind.GLITCH_VFX,
            "light flare spotlight glow" to AnimatedStickerKind.LIGHT_FLARE,
            "weird sound mysterious noise" to AnimatedStickerKind.WEIRD_SOUND_SFX,
            "ওয়াজ মাহফিলে হুজুর বক্তব্য দিয়েছেন" to AnimatedStickerKind.HUZUR_SCHOLAR,
            "রাতে বাড়িতে চোর ও ডাকাত হানা" to AnimatedStickerKind.THIEF_MASKED,
            "সন্ত্রাসী কর্মকাণ্ড চাঁদাবাজি ও টেন্ডারবাজি" to AnimatedStickerKind.TERROR_DANGER,
            "স্টুডিওতে নিউজ প্রেজেন্টার সংবাদ পাঠ করছেন" to AnimatedStickerKind.NEWS_PRESENTER,
            "সীমান্তে সেনাবাহিনী মোতায়েন করা হয়েছে" to AnimatedStickerKind.ARMY_TANK,
            "সমুদ্রে নৌবাহিনী যুদ্ধজাহাজ টহল" to AnimatedStickerKind.NAVY_WARSHIP,
            "আকাশ থেকে ড্রোন হামলা চালানো হয়েছে" to AnimatedStickerKind.DRONE_STRIKE,
            "রাতের অন্ধকারে ভুত দেখা গেছে" to AnimatedStickerKind.GHOST_SPOOKY,
            "অসহায়দের মাঝে দান কর্মসূচি শুরু" to AnimatedStickerKind.CHARITY_DONATE,
            "সরকারি জরুরি ঘোষণা প্রকাশ" to AnimatedStickerKind.ANNOUNCEMENT_HORN,
            "অবৈধ দখল উচ্ছেদ অভিযান" to AnimatedStickerKind.OCCUPATION_FLAG,
            "প্রতিদিন মাস ও বছর হিসাব" to AnimatedStickerKind.CALENDAR_YEAR,
            "টাইম মেশিন দিয়ে অতীতে যাত্রা" to AnimatedStickerKind.TIME_MACHINE,
            "মেশিন লার্নিং ও নিউরাল নেটওয়ার্ক" to AnimatedStickerKind.ML_NEURAL_NET
        )
        checks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }
    }

    @Test
    fun documentary_mode_has_2330_plus_catalog_negation_callout_and_doc_subtitle() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 2300+ stickers, got ${all.size}", all.size >= 2300)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val docChecks = listOf(
            "বান্দরবান রুমা সীমান্ত ম্যাপ ও মানচিত্র রুট" to AnimatedStickerKind.MAP_PIN_ROUTE,
            "দীর্ঘ সময় অপেক্ষা বালিঘড়ি" to AnimatedStickerKind.HOURGLASS_SAND,
            "সুষ্ঠু তদন্ত ও ন্যায়বিচার দাবি" to AnimatedStickerKind.JUSTICE_SCALE,
            "নাকচ ও বাতিল ঘোষণা" to AnimatedStickerKind.STAMP_REJECT_X,
            "সীমান্ত সড়ক নির্মাণ প্রকল্পের কাজ" to AnimatedStickerKind.ROAD_EXCAVATOR,
            "রাষ্ট্রীয় মর্যাদায় পতাকা সালাম" to AnimatedStickerKind.SUMMIT_FLAG,
            "সশস্ত্র টহল ও কমান্ডো অভিযান" to AnimatedStickerKind.SOLDIER_PATROL,
            "অতর্কিত হামলা ছিল পূর্বপরিকল্পিত" to AnimatedStickerKind.AMBUSH_RADAR,
            "শহীদদের আত্মত্যাগ স্মরণে শ্রদ্ধা" to AnimatedStickerKind.MEMORIAL_STARS,
            "জনমত ও দর্শক মন্তব্য" to AnimatedStickerKind.COMMENT_ENGAGE
        )
        docChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        assertTrue(OfflineStoryboardEngine.detectNegation("হামলাকারীর পরিচয় এখনো জানা যায়নি"))
        assertFalse(OfflineStoryboardEngine.detectNegation("সীমান্তে সেনাবাহিনী ও বিজিবি টহল জোরদার করেছে"))

        val docCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "হামলাকারীর পরিচয় এখনো জানা যায়নি"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "বান্দরবান সীমান্তে সশস্ত্র টহল ও ম্যাপ রুট বিশ্লেষণ")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = docCues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT),
            documentaryMode = true
        )
        assertTrue(board.stickers.isNotEmpty())
        assertTrue(board.stickers.any { it.isNegated })
        assertTrue(board.stickers.any { it.calloutBadge.isNotBlank() })

        val docStyle = SubtitlePresetStyle.DOC_WORD_BOX
        assertEquals(0xFFFACC15L, docStyle.defaultHighlightArgb)
        assertEquals(0xFF0A0D14L, docStyle.defaultStrokeArgb)
    }

    @Test
    fun motionGraphics_pacing_and_antiRepeat_prevent_long_static_visuals() {
        val longScript = """
            1
            00:00:00,000 --> 00:00:12,000
            বাংলাদেশের বাজারে নিত্যপণ্যের দাম ও শেয়ার বাজার নিয়ে অর্থনীতিবিদদের নতুন বিশ্লেষণ ও সতর্কবার্তা।

            2
            00:00:12,000 --> 00:00:24,000
            সীমান্তে নিরাপত্তা বাহিনীর টহল, স্যাটেলাইট পর্যবেক্ষণ এবং প্রযুক্তিগত আধুনিকায়নের ফলে অপরাধ দমন সহজ হয়েছে।
        """.trimIndent()
        val cues = SrtParser.parse(longScript)
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT, NewsTransition.ZOOM_CUT),
            documentaryMode = false
        )

        // Two 12-second cues (24s total) must subdivide into >= 12 crisp ~1.75s beats (no long static hold)
        assertTrue("Expected >= 12 beats for 24s script, got ${board.sceneClips.size}", board.sceneClips.size >= 12)
        assertTrue("No scene should exceed 2500ms on long cues", board.sceneClips.all { it.durationMs <= 2500L })

        // Zero consecutive repeats for backgrounds and transitions
        assertEquals(0, board.sceneClips.zipWithNext().count { (a, b) -> a.sceneThemeId == b.sceneThemeId })
        assertEquals(0, board.sceneClips.zipWithNext().count { (a, b) -> a.transitionOut == b.transitionOut })

        // Motion Graphics Photo Cards must populate primary slots with varied card styles
        val primaryCards = board.stickers.filter { it.motionCardStyle != MotionCardStyle.NONE }
        assertTrue("Expected primary Motion Graphics Photo Cards on every beat", primaryCards.size >= board.sceneClips.size)
        assertTrue(primaryCards.all { it.cardSubtext.isNotBlank() && it.calloutBadge.isNotBlank() })
        assertEquals(0, primaryCards.zipWithNext().count { (a, b) -> a.motionCardStyle == b.motionCardStyle })
    }

    @Test
    fun explainer_elements_and_auto_sfx_match_documentary_and_tutorial_scripts() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 2450+ stickers with Explainer pack, got ${all.size}", all.size >= 2450)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val explainerChecks = listOf(
            "canva website browser search url" to AnimatedStickerKind.BROWSER_SEARCH_BAR,
            "digital business card qr scan" to AnimatedStickerKind.QR_SCAN_CARD,
            "বৈশিষ্ট্য তালিকা ও চেকলিস্ট টিপস" to AnimatedStickerKind.CHECKLIST_PILLS,
            "প্রথম ধাপ নম্বর পয়েন্ট শুরু" to AnimatedStickerKind.STEP_NUMBER_BADGE,
            "gpu matrix compute counter" to AnimatedStickerKind.GRID_MATRIX_COUNTER,
            "spacex nvidia orbit solar beam" to AnimatedStickerKind.ORBIT_SATELLITE_BEAM,
            "supercomputer data center server rack" to AnimatedStickerKind.SERVER_RACK_STREAM,
            "pairdrop wireless file transfer share" to AnimatedStickerKind.FILE_TRANSFER_LINK,
            "iloveimg photo crop resize design" to AnimatedStickerKind.IMAGE_RESIZE_FRAME,
            "verified fcc approved free pdf" to AnimatedStickerKind.VERIFY_APPROVAL_STAMP,
            "সত্য বনাম মিথ্যা তুলনা পার্থক্য" to AnimatedStickerKind.PROS_COMPARISON_ROW,
            "save bookmark follow share video" to AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL
        )
        explainerChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        // All 6 procedural SFX kinds must synthesize crisp non-silent PCM audio
        val activeSfxKinds = listOf(
            AutoSfxKind.WHOOSH_SWIPE,
            AutoSfxKind.POP_BUBBLE,
            AutoSfxKind.TECH_CHIME,
            AutoSfxKind.ALERT_BUZZ,
            AutoSfxKind.DATA_TICK,
            AutoSfxKind.IMPACT_BOOM
        )
        activeSfxKinds.forEach { kind ->
            val pcm = ProceduralBgmSynth.generateSfxPcm(kind)
            assertTrue("SFX $kind should have > 2000 samples", pcm.size > 2000)
            assertTrue("SFX $kind must be non-silent", pcm.any { abs(it.toInt()) > 500 })
        }

        // Storyboard + Auto SFX events should cover varied contextual sounds
        val script = """
            00:00 - 00:03 প্রথমে ওয়েবসাইট ও ব্রাউজার সার্চ করে ক্যানভা খুলুন
            00:03 - 00:06 কিউআর কোড সহ ডিজিটাল কার্ড ও স্পেসএক্স কক্ষপথ স্যাটেলাইট এআই
            00:06 - 00:09 ভুল বনাম সঠিক তুলনা এবং ফ্রি পিডিএফ ভেরিফায়েড অনুমোদন
        """.trimIndent()
        val cues = OfflineStoryboardEngine.parseScriptToTimedCues(script)
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE, NewsTransition.SLIDE_LEFT),
            documentaryMode = true
        )
        val project = NewsProject(
            clips = board.sceneClips,
            animatedStickers = board.stickers,
            audio = AudioConfig(sfxOnTransitions = true)
        )
        val sfxEvents = AudioMixEncoder.computeContextualSfxEvents(project)
        assertTrue("Expected contextual SFX events across clips & stickers", sfxEvents.size >= board.sceneClips.size)
        assertTrue("Expected varied SFX kinds beyond plain whoosh", sfxEvents.map { it.kind }.distinct().size >= 2)
    }

    @Test
    fun geopolitics_newsroom_pack_adds_1200_plus_elements_and_matches_reference_scripts() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 3700+ total stickers with 1200+ new pack, got ${all.size}", all.size >= 3700)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val refChecks = listOf(
            "বাংলাদেশের আকাশসীমায় ৯টি চালকবিহীন ড্রোন বহর" to AnimatedStickerKind.DRONE_BORDER_FLEET,
            "বাংলাদেশ পশ্চিম সীমানা বর্ডারলাইন মানচিত্র" to AnimatedStickerKind.BORDER_COUNTRY_MAP,
            "এয়ার ডিফেন্স রাডারে ধরা পড়ে সন্দেহজনক সংকেত" to AnimatedStickerKind.DEFENSE_SWEEP_RADAR,
            "ভোর থেকে দুপুর পর্যন্ত আকাশপথ সময়রেখা" to AnimatedStickerKind.DAWN_TO_NOON_ARC,
            "বিশ্লেষকের চিন্তা ও প্রশ্নবোধক কেন ঘটলো" to AnimatedStickerKind.THOUGHT_QUESTION_MAN,
            "আতশকাঁচ দিয়ে অনুসন্ধান ও যাচাই-বাছাই চলছে" to AnimatedStickerKind.MAGNIFY_INSPECT,
            "আইএসপিআর প্রতিবেদন তথ্যকার্ড ও জানা যায়নি" to AnimatedStickerKind.INFO_STAMP_TABLE,
            "আকাশ প্রতিরক্ষা নিরাপত্তা মিটার ও সুরক্ষা বলয়" to AnimatedStickerKind.SECURITY_GAUGE_DOME,
            "শান্তির পায়রা ও কূটনীতি সংঘাত নয় বন্ধুত্ব" to AnimatedStickerKind.PEACE_DIPLOMACY,
            "দেশের সার্বভৌমত্ব প্রশ্নে কোনো আপস নয়" to AnimatedStickerKind.URGENT_QUESTION_BANNER,
            "সংবাদপত্র কাটিং ও পাহাড় অশান্ত শিরোনাম" to AnimatedStickerKind.NEWS_CLIPPING_3D,
            "দুই দেশের ভূরাজনীতি মুখোমুখি দ্বিপাক্ষিক সমীকরণ" to AnimatedStickerKind.SPLIT_BORDER_FACEOFF
        )
        refChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }
    }

    @Test
    fun multigenre_roast_funny_informative_pack_over_5300_and_auto_style_engine() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 5300+ total stickers with 1500+ new pack, got ${all.size}", all.size >= 5300)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val newKindChecks = listOf(
            "আজকের তীব্র রোস্ট এবং খোঁচা ও কটাক্ষ" to AnimatedStickerKind.ROAST_FIRE_MIC,
            "শকড সারপ্রাইজ ও মাইন্ড ব্লোন অবাক" to AnimatedStickerKind.MEME_SHOCK_EYES,
            "ফানি হাসি হাহা ও মিম কৌতুক" to AnimatedStickerKind.LAUGH_LOL_BURST,
            "ক্লাউন জোকার ও ভাওতাবাজি এক্সপোজ" to AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            "সাবাস বাহবা সার্কাজম তাচ্ছিল্য তালি" to AnimatedStickerKind.SARCASM_EYEROLL,
            "ভুয়া দাবি চাপাবাজি ও ধাপ্পাবাজি মিথ্যাচার" to AnimatedStickerKind.CAP_LIE_DETECTOR,
            "কাইনেটিক মেগা টেক্সট ও পাঞ্চলাইন স্ল্যাম" to AnimatedStickerKind.MEGA_TEXT_SLAM,
            "গুরুত্বপূর্ণ উক্তি ও উদ্ধৃতি ভাইরাল উক্তি" to AnimatedStickerKind.QUOTE_CALLOUT_BOX,
            "হিসাব কার্ড ও কোটি পরিসংখ্যান শতাংশ পপ" to AnimatedStickerKind.NUMBER_STAT_POP,
            "চ্যাম্পিয়ন স্বর্ণপদক বীরত্ব ও সাফল্যগাথা" to AnimatedStickerKind.SPOTLIGHT_TROPHY,
            "প্লট টুইস্ট বিশ্বাসঘাতকতা ও মন ভাঙা আক্ষেপ" to AnimatedStickerKind.BROKEN_HEART_DRAMA,
            "২০০ আইকিউ মগজ ও বুদ্ধিমত্তা অবাক তথ্য" to AnimatedStickerKind.BRAIN_GENIUS_GLOW
        )
        newKindChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        // Script-adaptive genre detection
        assertEquals(
            AutoContentStyle.ROASTING_NEWS,
            OfflineStoryboardEngine.detectContentStyle("ভণ্ডামি ও চাপাবাজি নিয়ে আজকের তীব্র রোস্টিং এবং মুখোশ উন্মোচন")
        )
        assertEquals(
            AutoContentStyle.FUNNY_MEME,
            OfflineStoryboardEngine.detectContentStyle("ফানি মিম প্র্যাঙ্ক ও হাহা কৌতুক দেখে দর্শক হাসিতে লুটোপুটি")
        )
        assertEquals(
            AutoContentStyle.INFORMATIVE,
            OfflineStoryboardEngine.detectContentStyle("জানেন কি অজানা তথ্য ও বিজ্ঞান গবেষণা অনুযায়ী পরিসংখ্যান")
        )
        assertEquals(
            AutoContentStyle.DOCUMENTARY,
            OfflineStoryboardEngine.detectContentStyle("সীমান্তে অতর্কিত হামলা ও রাষ্ট্রীয় মর্যাদায় তদন্ত ডকুমেন্টারি")
        )

        // End-to-end adaptive storyboard generation for Roasting News
        val roastCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "নেতার চাপাবাজি ও ভাওতাবাজি রোস্ট করে মুখোশ উন্মোচন"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "ভুয়া দাবি ও মিথ্যাচার ধরে ফেলল লাই ডিটেক্টর")
        )
        val roastBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = roastCues,
            transitionCycle = listOf(NewsTransition.GLITCH_SCAN, NewsTransition.ZOOM_CUT),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertEquals(AutoContentStyle.ROASTING_NEWS, roastBoard.detectedStyle)
        assertEquals(SubtitlePresetStyle.ROAST_CRIMSON, roastBoard.recommendedSubPreset)
        assertTrue(roastBoard.textOverlays.isNotEmpty())
        assertTrue(roastBoard.stickers.any { it.motionCardStyle == MotionCardStyle.ROAST_MEME_CARD })

        // End-to-end adaptive storyboard generation for Funny/Meme
        val funnyCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "এই ফানি মিম ও হাসির প্র্যাঙ্ক দেখে সবাই অবাক")
        )
        val funnyBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = funnyCues,
            transitionCycle = listOf(NewsTransition.FLASH_WHITE),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertEquals(AutoContentStyle.FUNNY_MEME, funnyBoard.detectedStyle)
        assertEquals(SubtitlePresetStyle.MEME_IMPACT, funnyBoard.recommendedSubPreset)
        assertTrue(funnyBoard.stickers.any { it.motionCardStyle == MotionCardStyle.COMIC_POP_CARD })
    }

    @Test
    fun motion2d_pack_adds_2000_plus_elements_and_12_motion_physics() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 7400+ total stickers with 2000+ 2D motion pack, got ${all.size}", all.size >= 7400)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)
        assertTrue("Expected >= 12 StickerMotion physics modes", StickerMotion.entries.size >= 12)

        val motion2dChecks = listOf(
            "ঘূর্ণায়মান বৃত্ত নিয়ন রিং পালস" to AnimatedStickerKind.NEON_RING_PULSE,
            "শতাংশ মিটার প্রোগ্রেস বার লোডিং" to AnimatedStickerKind.LOADING_PROGRESS_BAR,
            "নোটিফিকেশন বেল ঘণ্টা বাজানো" to AnimatedStickerKind.SUBSCRIBE_BELL_SWING,
            "সমর্থন লাইক বাটন থাম্বস আপ" to AnimatedStickerKind.THUMBS_UP_POP,
            "জিপিএস পিন ড্রপ অবস্থান চিহ্ন" to AnimatedStickerKind.PIN_DROP_MAP,
            "ভাইরাল টান চুম্বক আকর্ষণ ম্যাগনেট" to AnimatedStickerKind.MAGNET_VIRAL_PULL,
            "ঘূর্ণায়মান কিউব নিউজ কিউব স্টুডিও" to AnimatedStickerKind.BREAKING_TICKER_CUBE,
            "দ্রুত টাইমার স্টপওয়াচ সময়ের হিসাব" to AnimatedStickerKind.STOPWATCH_CHRONO,
            "অডিও বিট সাউন্ড ওয়েভ ইকুয়ালাইজার" to AnimatedStickerKind.WAVE_EQUALIZER_3D,
            "কক্ষপথ ভ্রমণ মহাকাশ লুপ রকেট অরবিট" to AnimatedStickerKind.ROCKET_ORBIT_LOOP,
            "তারকা আলো ঝিলিক স্পার্কেল" to AnimatedStickerKind.MAGIC_SPARKLE_STAR,
            "সফল যাচাই সম্পন্ন টিক চিহ্ন" to AnimatedStickerKind.CHECKMARK_SUCCESS_DRAW,
            "প্রচার হ্যান্ডমাইক মেগাফোন ঘোষণা" to AnimatedStickerKind.MEGAPHONE_BLAST_WAVES,
            "টাকার স্তূপ আয় উন্নতি মুদ্রা বৃদ্ধি" to AnimatedStickerKind.COIN_STACK_GROW,
            "মঞ্চ আলো স্পটলাইট রশ্মি স্টেজ লাইট" to AnimatedStickerKind.SPOTLIGHT_STAGE_BEAM,
            "সংযোগ গ্রাফ শেয়ার জাল নেটওয়ার্ক নোড" to AnimatedStickerKind.SOCIAL_SHARE_NETWORK
        )
        motion2dChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val bgIds = all.filter { it.category == StickerCategory.BACKGROUNDS }.map { it.sceneBgTheme }.toSet()
        assertTrue("BG_MOTION_PRISM_2D" in bgIds)
        assertTrue("BG_WAVE_GRADIENT_2D" in bgIds)
        assertTrue("BG_KINETIC_STRIPES_2D" in bgIds)
        assertTrue("BG_PARTICLE_STARFIELD_2D" in bgIds)
        assertTrue("BG_DUOTONE_STUDIO_2D" in bgIds)
    }

    @Test
    fun premium_pack_adds_3000_plus_elements_and_new_features() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 10500+ total stickers with 3000+ premium pack, got ${all.size}", all.size >= 10_500)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        assertTrue("Expected >= 11 MotionCardStyle options", MotionCardStyle.entries.size >= 11)
        assertTrue(MotionCardStyle.LUXURY_GOLD_CARD in MotionCardStyle.entries)
        assertTrue(MotionCardStyle.NEON_GLASS_HOLO in MotionCardStyle.entries)

        val premiumChecks = listOf(
            "vip crown gold crown royal premium" to AnimatedStickerKind.GOLD_CROWN_VIP,
            "clapperboard cinema slate film cut" to AnimatedStickerKind.CINEMA_CLAPPER_SLATE,
            "live stream on air live broadcast" to AnimatedStickerKind.LIVE_STREAM_PULSE,
            "wireframe globe 3d world hologram earth" to AnimatedStickerKind.HOLO_GLOBE_WIRE,
            "dna helix genetics biotech" to AnimatedStickerKind.DNA_HELIX_SCIENCE,
            "cyber vault security padlock encryption" to AnimatedStickerKind.CYBER_LOCK_VAULT,
            "vinyl record music disc turntable" to AnimatedStickerKind.AUDIO_VINYL_SPIN,
            "podcast mic condenser mic studio voice" to AnimatedStickerKind.PODCAST_STUDIO_MIC,
            "gold medal honor ribbon merit badge" to AnimatedStickerKind.MEDAL_RIBBON_HONOR,
            "doppler radar cyclone track weather map" to AnimatedStickerKind.WEATHER_RADAR_DOPPLER,
            "diamond gem luxury jewel high value" to AnimatedStickerKind.CRYPTO_DIAMOND_GEM,
            "milestone arc history curve era timeline" to AnimatedStickerKind.TIMELINE_MILESTONE_ARC
        )
        premiumChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val bgIds = all.filter { it.category == StickerCategory.BACKGROUNDS }.map { it.sceneBgTheme }.toSet()
        assertTrue("BG_LUXURY_GOLD_OBSIDIAN" in bgIds)
        assertTrue("BG_HOLO_CYBER_AURORA" in bgIds)
        assertTrue("BG_CINEMA_NOIR_SPOTLIGHT" in bgIds)
        assertTrue("BG_PODCAST_STUDIO_NEON" in bgIds)
        assertTrue("BG_DOC_ARCHIVE_ROYAL" in bgIds)

        val defaultProj = NewsProject()
        assertFalse(defaultProj.showProgressBar)
        val enabledProj = defaultProj.copy(showProgressBar = true)
        assertTrue(enabledProj.showProgressBar)
    }

    @Test
    fun documentary_diorama_story_scenes_and_editorial_overlays() {
        assertTrue(NewsTransition.IRIS_CIRCLE in NewsTransition.entries)
        assertTrue(SubtitlePresetStyle.DOC_YELLOW_STROKE in SubtitlePresetStyle.entries)
        assertTrue(MotionCardStyle.DOC_EDITORIAL_CLEAN in MotionCardStyle.entries)
        assertTrue(OverlayStyle.DOC_HEADLINE_OCHRE in OverlayStyle.entries)
        assertTrue(OverlayStyle.DOC_SPEAKER_CARD in OverlayStyle.entries)

        val bgIds = StickerCatalogRegistry.allEntries
            .filter { it.category == StickerCategory.BACKGROUNDS }
            .map { it.sceneBgTheme }
            .toSet()
        listOf(
            "BG_STORY_SCHEMATIC_MAP",
            "BG_STORY_VILLAGE_DUSK",
            "BG_STORY_VILLAGE_MORNING",
            "BG_STORY_EVIDENCE_MACRO",
            "BG_STORY_TRAVEL_ARC",
            "BG_STORY_CROWD_INQUIRY",
            "BG_STORY_POLICE_PATROL",
            "BG_STORY_NIGHT_SEARCHLIGHT"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in catalog", expectedBg in bgIds)
        }

        val storyChecks = listOf(
            "গ্রামে আতংক ও ভীতিকর সতর্কতা" to AnimatedStickerKind.STARBURST_CALLOUT,
            "খড়ের পুতুল বেলকাঁটা কাফন ও লাল রং আলামত" to AnimatedStickerKind.EVIDENCE_POINTER_SCENE,
            "সচেতন নাগরিক ফোরামের বাসিন্দা ও প্রত্যক্ষদর্শী" to AnimatedStickerKind.TALKING_CITIZEN_FIG,
            "সৌদি প্রবাস থেকে দশ বছর পর বিদেশ যাত্রা" to AnimatedStickerKind.MIGRATION_TRAVEL_ARC
        )
        storyChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val sripurScript = """
            00:00 - 00:08 গাজীপুরের শ্রীপুরে এক বিএনপি সমর্থকের বাড়ির ফটকের সামনে খড়ের পুতুল ও বেলকাঁটা রেখে যাওয়ার ঘটনায় গ্রামে আতংক ছড়িয়ে পড়েছে।
            00:08 - 00:16 রোববার সকালে মাওনা ইউনিয়নের শিরিশগুড়ি গ্রামে আলী হোসেন নামের ওই ব্যক্তির বাড়ির সামনে এই ঘটনা ঘটে বলে তিনি জানিয়েছেন।
            00:16 - 00:25 সকালে গেট খুলে তিনি দেখেন আটা বা ময়দার গোল বৃত্তের ভেতর খড়ের পুতুলকে কাফনের কাপড় পরিয়ে বুকে পনেরো থেকে কুড়িটি বেলকাঁটা গেঁথে রাখা হয়েছে।
            00:34 - 00:44 দীর্ঘদিন সৌদি প্রবাসে থাকার পর প্রায় দশ বছর ধরে বাড়িতে থাকা আলী হোসেন জানিয়েছেন কারও সঙ্গে তাঁর শত্রুতা নেই।
            00:45 - 00:53 স্থানীয় বাসিন্দা ও সচেতন নাগরিক ফোরামের সাধারণ সম্পাদক খোরশেদ আলম ঘটনাটিকে ভীতিকর উল্লেখ করে রহস্য উদঘাটনের দাবি জানিয়েছেন।
            00:53 - 01:02 শ্রীপুর থানার ভারপ্রাপ্ত কর্মকর্তা মাজহারুল ইসলাম জানিয়েছেন খবর পেয়ে ঘটনাস্থলে পুলিশ পাঠানো হচ্ছে এবং তদন্তের পর বিষয়টি জানা যাবে।
            01:02 - 01:09 এ ধরনের রহস্যজনক ও ভীতিকর কর্মকাণ্ডের পেছনে কারা জড়িত তা খতিয়ে দেখা জরুরি হয়ে উঠেছে।
        """.trimIndent()

        val cues = OfflineStoryboardEngine.parseScriptToTimedCues(sripurScript)
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.IRIS_CIRCLE, NewsTransition.WIPE_BAR),
            documentaryMode = true,
            contentStyle = AutoContentStyle.DOCUMENTARY
        )

        assertEquals(AutoContentStyle.DOCUMENTARY, board.detectedStyle)
        assertEquals(SubtitlePresetStyle.DOC_YELLOW_STROKE, board.recommendedSubPreset)

        // Diorama full-screen scenes chosen contextually across the story
        val storyThemesUsed = board.sceneClips.map { it.sceneThemeId }.toSet()
        assertTrue("Expected multiple BG_STORY_* dioramas, got $storyThemesUsed", storyThemesUsed.any { it.startsWith("BG_STORY_") })
        assertEquals(0, board.sceneClips.zipWithNext().count { (a, b) -> a.sceneThemeId == b.sceneThemeId })
        assertEquals(0, board.sceneClips.zipWithNext().count { (a, b) -> a.transitionOut == b.transitionOut })

        // Editorial top headline, cream fact chips, and crimson speaker cards generated automatically
        assertTrue(board.textOverlays.any { it.style == OverlayStyle.DOC_HEADLINE_OCHRE })
        assertTrue(board.textOverlays.any { it.style == OverlayStyle.DOC_FACT_CHIP })
        assertTrue(board.textOverlays.any { it.style == OverlayStyle.DOC_SPEAKER_CARD })
        assertTrue(board.textOverlays.any { it.style == OverlayStyle.DOC_SPEAKER_CARD && it.text.contains("খোরশেদ আলম") })
        assertTrue(board.textOverlays.any { it.style == OverlayStyle.DOC_SPEAKER_CARD && it.text.contains("মাজহারুল ইসলাম") })

        // Captions chunked into crisp short cues for dynamic pop-in readability
        assertTrue("Expected dynamic short caption cues > original cue count", board.cues.size > cues.size)
    }

    @Test
    fun jsonTranscript_preserves_exact_timestamps_and_lifestyle_roast_2000_pack() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected >= 12650 total stickers with 2000+ lifestyle & roast pack, got ${all.size}", all.size >= 12_650)
        assertEquals("Duplicate catalog IDs found", all.size, all.map { it.id }.distinct().size)

        val bgIds = all.filter { it.category == StickerCategory.BACKGROUNDS }.map { it.sceneBgTheme }.toSet()
        listOf(
            "BG_STORY_PROFESSION_WORK",
            "BG_STORY_FOOD_MARKET",
            "BG_STORY_DOCUMENT_LETTER",
            "BG_STORY_CLOTHING_TEXTILE",
            "BG_STORY_HOUSING_SHELTER",
            "BG_STORY_ROAST_STAGE"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in catalog", expectedBg in bgIds)
        }

        val lifestyleRoastChecks = listOf(
            "পেশা ও কর্মসংস্থান বাড়াতে ফ্রিল্যান্সিং ও কারিগর প্রশিক্ষণ" to AnimatedStickerKind.WORK_TOOLS_PROFESSION,
            "খাদ্য নিরাপত্তা ও চাল ডাল রেশন বাজারদর" to AnimatedStickerKind.FOOD_BASKET_RICE,
            "সরকারি আবেদনপত্র স্মারকলিপি ও জমির দলিল চিঠি" to AnimatedStickerKind.LETTER_NEWSPAPER_SEAL,
            "বস্ত্রশিল্প ও তাঁতের শাড়ি পাঞ্জাবি শীতবস্ত্র পোশাক" to AnimatedStickerKind.CLOTHING_TEXTILE_GARMENT,
            "নিরাপদ আবাসস্থান গৃহায়ণ ও আশ্রয়ণ বাড়িভাড়া প্রকল্প" to AnimatedStickerKind.HOUSING_HOME_BLUEPRINT,
            "রোস্টিং স্টাইল মঞ্চে কড়া রোস্ট ও ব্যঙ্গ স্যাটায়ার" to AnimatedStickerKind.ROAST_MIC_SPOTLIGHT
        )
        lifestyleRoastChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        // Whisper-style JSON with leading 1.5s offset & mid-track 1.2s pause gap (seconds)
        val whisperJson = """
            {
              "segments": [
                {"start": 1.5, "end": 4.0, "text": "পেশা ও কর্মসংস্থান নিয়ে নতুন প্রতিবেদন"},
                {"start": 4.0, "end": 6.8, "text": "খাদ্য বাজারে চাল ডাল ও পুষ্টি সরবরাহ"},
                {"start": 8.0, "end": 10.5, "text": "বস্ত্র ও পোশাক রপ্তানি এবং আবাসস্থান প্রকল্প"}
              ]
            }
        """.trimIndent()
        val parsedWhisper = SrtParser.parseTranscript(whisperJson, "audio.json")
        assertEquals("JSON", parsedWhisper.formatLabel)
        assertEquals(3, parsedWhisper.cues.size)
        assertEquals(1500L, parsedWhisper.cues[0].startMs)
        assertEquals(4000L, parsedWhisper.cues[0].endMs)
        assertEquals(8000L, parsedWhisper.cues[2].startMs)
        assertEquals(10500L, parsedWhisper.cues[2].endMs)

        // Millisecond JSON array format
        val msJson = """
            [
              {"startMs": 0, "endMs": 2200, "text": "রোস্টিং স্টাইল নিয়ে ভণ্ডামি এক্সপোজ"},
              {"startMs": 2200, "endMs": 4500, "text": "চিঠি ও প্রজ্ঞাপন পত্র প্রকাশ"}
            ]
        """.trimIndent()
        val parsedMs = SrtParser.parseTranscript(msJson, "captions.json")
        assertEquals(2, parsedMs.cues.size)
        assertEquals(0L, parsedMs.cues[0].startMs)
        assertEquals(2200L, parsedMs.cues[0].endMs)
        assertEquals(4500L, parsedMs.cues[1].endMs)

        // Exact timeline sync check: total clip duration must match last cue endMs (10500ms) including leading & mid gaps!
        val lifestyleBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = parsedWhisper.cues,
            transitionCycle = listOf(NewsTransition.IRIS_CIRCLE, NewsTransition.WIPE_BAR),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertEquals(AutoContentStyle.SOCIAL_LIFESTYLE, lifestyleBoard.detectedStyle)
        val totalTimelineMs = lifestyleBoard.sceneClips.sumOf { it.durationMs }
        assertEquals(10500L, totalTimelineMs)
        assertEquals(0, lifestyleBoard.sceneClips.zipWithNext().count { (a, b) -> a.sceneThemeId == b.sceneThemeId })

        // Roasting Style storyboard should route to BG_STORY_ROAST_STAGE
        val roastBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = parsedMs.cues,
            transitionCycle = listOf(NewsTransition.ZOOM_CUT),
            contentStyle = AutoContentStyle.ROASTING_NEWS
        )
        assertTrue(roastBoard.sceneClips.any { it.sceneThemeId == "BG_STORY_ROAST_STAGE" })
    }

    @Test
    fun missing_domains_5000_pack_and_optimized_catalog_lookup() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected 18,000+ total catalog entries (5,000+ new), got ${all.size}", all.size >= 18_000)
        assertEquals("Duplicate catalog IDs found across 18,000+ entries", all.size, all.map { it.id }.distinct().size)

        val newPartCount = StickerCatalogPart35.entries.size +
            StickerCatalogPart36.entries.size +
            StickerCatalogPart37.entries.size +
            StickerCatalogPart38.entries.size
        assertTrue("Expected 5,000+ new elements in Parts 35..38, got $newPartCount", newPartCount >= 5_000)

        val bgIds = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS)
            .map { it.sceneBgTheme }
            .toSet()
        listOf(
            "BG_STORY_TRAFFIC_METRO",
            "BG_STORY_CLIMATE_EARTH",
            "BG_STORY_AIRPORT_TRANSIT",
            "BG_STORY_DIGITAL_FRAUD_LAB"
        ).forEach { expectedBg ->
            assertTrue("Missing new diorama $expectedBg in BACKGROUNDS", expectedBg in bgIds)
        }

        val domainChecks = listOf(
            "ঢাকা মহানগর যানজট ও টোল প্লাজা জট" to AnimatedStickerKind.TRAFFIC_CONGESTION_JAM,
            "জলবায়ু পরিবর্তন ও বায়ুদূষণ একিউআই সূচক" to AnimatedStickerKind.CLIMATE_ENVIRONMENT,
            "অমর একুশে বইমেলা পহেলা বৈশাখ লোকসংস্কৃতি" to AnimatedStickerKind.CULTURE_HERITAGE_FEST,
            "প্রবাসী রেমিট্যান্স ই-পাসপোর্ট ও ইমিগ্রেশন" to AnimatedStickerKind.PASSPORT_REMITTANCE,
            "সিটি কর্পোরেশন ড্রেনেজ ও ডেঙ্গু মশক নিধন অভিযান" to AnimatedStickerKind.VILLAGE_PANCHAYAT_CIVIC,
            "ওটিপি প্রতারণা ফিশিং লিংক ও ডিপফেক সতর্কতা" to AnimatedStickerKind.SCAM_CYBER_AWARENESS,
            "সার সংকট সেচ পাম্প ও কৃষি সিন্ডিকেট" to AnimatedStickerKind.AGRICULTURE_SUPPLY_CHAIN,
            "মানসিক স্বাস্থ্য অবসাদ ও মোবাইল আসক্তি" to AnimatedStickerKind.PSYCHOLOGY_MINDSET_STORY
        )
        domainChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        // Verify O(1) category lookup and zero-allocation search tokens
        val cityItems = StickerCatalogRegistry.entriesForCategory(StickerCategory.CITY_ROAD)
        assertTrue(cityItems.isNotEmpty())
        assertTrue(cityItems.all { it.category == StickerCategory.CITY_ROAD })
        assertTrue(cityItems.any { StickerCatalogRegistry.matchesSearchTokens(it, listOf("যানজট")) })
    }

    @Test
    fun customTaggedAssets_matchBengaliVariants_and_prioritizeStoryboard() {
        val parsed = parseCustomAssetTags("বিএনপি, বিএমপি, BNP; ধানের শীষ। বিএনপি\n")
        assertEquals(listOf("বিএনপি", "বিএমপি", "BNP", "ধানের শীষ"), parsed)

        val bnpLogo = CustomTaggedAsset(
            id = "bnp_1",
            name = "বিএনপি",
            imageUri = "file:///data/user/0/com.example/files/custom_assets/bnp.png",
            role = CustomAssetRole.LOGO_BADGE,
            tags = parsed,
            createdAtMs = 100L
        )
        val tarique = CustomTaggedAsset(
            id = "tarique_1",
            name = "তারেক রহমান",
            subtitle = "চেয়ারম্যান, বিএনপি",
            imageUri = "file:///data/user/0/com.example/files/custom_assets/tarique.jpg",
            role = CustomAssetRole.PERSON_PORTRAIT,
            tags = listOf("তারেক রহমান", "Tarique Rahman", "বিএনপি চেয়ারম্যান"),
            createdAtMs = 200L
        )
        val shafiqur = CustomTaggedAsset(
            id = "shafiqur_1",
            name = "ড. শফিকুর রহমান",
            subtitle = "আমির, জামায়াতে ইসলামী",
            imageUri = "file:///data/user/0/com.example/files/custom_assets/shafiqur.jpg",
            role = CustomAssetRole.PERSON_PORTRAIT,
            tags = listOf("ড. শফিকুর রহমান", "ডক্টর শফিকুর রহমান", "জামাত ইসলামীর আমির"),
            createdAtMs = 300L
        )
        val parliamentBg = CustomTaggedAsset(
            id = "sangsad_bg",
            name = "জাতীয় সংসদ ভবন",
            imageUri = "file:///data/user/0/com.example/files/custom_assets/sangsad.jpg",
            role = CustomAssetRole.BACKGROUND_SCENE,
            tags = listOf("সংসদ ভবন", "জাতীয় সংসদ"),
            createdAtMs = 400L
        )
        val disabledAsset = bnpLogo.copy(id = "disabled_1", name = "Disabled", enabled = false)
        val vault = listOf(bnpLogo, tarique, shafiqur, parliamentBg, disabledAsset)

        // Handles STT typo + Bengali possessive suffix ("বিএমপির" -> matches "বিএমপি")
        val sttHits = OfflineStoryboardEngine.matchCustomAssetsForText("আজ বিএমপির জরুরি বৈঠক হয়েছে", vault)
        assertEquals(listOf("bnp_1"), sttHits.map { it.id })

        // Matches both person portrait and party logo on the same cue, ordering portrait first in storyboard
        val cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2400L, text = "বিএনপির চেয়ারম্যান তারেক রহমান আজ বক্তব্য দিয়েছেন"),
            SubtitleCue(index = 2, startMs = 2400L, endMs = 4800L, text = "অন্যদিকে জাতীয় সংসদ ভবন এলাকায় ডক্টর শফিকুর রহমান সংবাদ সম্মেলন করেন")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            documentaryMode = true,
            customAssets = vault
        )

        val cue1Stickers = board.stickers.filter { it.startMs == 0L }
        assertEquals(2, cue1Stickers.size)
        assertEquals(tarique.imageUri, cue1Stickers[0].customImageUri)
        assertTrue(cue1Stickers[0].customImageIsPortrait)
        assertEquals("চেয়ারম্যান, বিএনপি", cue1Stickers[0].cardSubtext)
        assertEquals(bnpLogo.imageUri, cue1Stickers[1].customImageUri)
        assertFalse(cue1Stickers[1].customImageIsPortrait)

        val cue2PhotoClip = board.sceneClips.firstOrNull { it.uri == parliamentBg.imageUri }
        assertTrue("Expected custom BACKGROUND_SCENE photo clip in timeline", cue2PhotoClip != null && cue2PhotoClip.type == ClipType.PHOTO)
        assertTrue(board.stickers.any { it.customImageUri == shafiqur.imageUri })
    }

    @Test
    fun islamicMoralStory_2d_category_pack_and_autoStoryboard() {
        assertTrue(
            "Expected >= 1000 entries in StickerCatalogPart39, got ${StickerCatalogPart39.entries.size}",
            StickerCatalogPart39.entries.size >= 1_000
        )
        val all = StickerCatalogRegistry.allEntries
        assertEquals("Duplicate catalog IDs found after adding Part 39", all.size, all.map { it.id }.distinct().size)

        val bgIds = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS)
            .map { it.sceneBgTheme }
            .toSet()
        listOf(
            "BG_STORY_MORAL_BAZAAR",
            "BG_STORY_MOSQUE_LANTERNS_DUSK",
            "BG_STORY_FIVE_WAQT_NIGHT",
            "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
            "BG_STORY_SPOTLIGHT_REPENTANCE",
            "BG_STORY_SUNRISE_GRATITUDE_VILLAGE"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in BACKGROUNDS", expectedBg in bgIds)
        }

        val moralChecks = listOf(
            "দুই সিজদার মাঝখানের দোয়া ও জায়নামাজ" to AnimatedStickerKind.SALAH_SUJOOD_CYCLE,
            "পাঁচ ওয়াক্ত নামাজে ৪৮ রাকাত ফজর যোহর আসর" to AnimatedStickerKind.FIVE_WAQT_CLOCKS_COUNTER,
            "একদিন নামাজ না পড়লে ৯৬ সেজদা বাকি থাকে" to AnimatedStickerKind.MISSED_SUJOOD_GRID_96,
            "সহীহ বুখারী শরীফের সুন্দর হাদিস" to AnimatedStickerKind.HADITH_BOOK_CARD,
            "জীবনের পরীক্ষা সবর ও ধৈর্য" to AnimatedStickerKind.MORAL_EXAM_CHECK_CARD,
            "সত্যিকারের সম্পদ হলো মনের সন্তুষ্টি" to AnimatedStickerKind.TRUE_WEALTH_EMERALD_GEM,
            "আলহামদুলিল্লাহ মোনাজাত ও শোকরিয়া দোয়া" to AnimatedStickerKind.MORAL_DUA_HANDS_CHARACTER
        )
        moralChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2600L, text = "পাঁচ ওয়াক্ত নামাজে মোট ৪৮ রাকাত পড়তে হয়"),
            SubtitleCue(index = 2, startMs = 2600L, endMs = 5200L, text = "৪৮ রাকাত নামাজে ৯৬ সেজদা হিসাবের খাতায় জমা হয়"),
            SubtitleCue(index = 3, startMs = 5200L, endMs = 7800L, text = "অথচ ইবলিশকে একটি সেজদার জন্য শয়তান বলা হয়েছিল"),
            SubtitleCue(index = 4, startMs = 7800L, endMs = 10400L, text = "সহীহ বুখারী হাদিসে বলা হয়েছে সত্যিকারের সম্পদ সন্তুষ্টি"),
            SubtitleCue(index = 5, startMs = 10400L, endMs = 13000L, text = "তাই প্রতিদিন আলহামদুলিল্লাহ বলে শোকরিয়া আদায় করুন")
        )
        val detected = OfflineStoryboardEngine.detectContentStyle(cues.joinToString(" ") { it.text })
        assertEquals(AutoContentStyle.ISLAMIC_MORAL_STORY, detected)

        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.DIP_BLACK),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertEquals(AutoContentStyle.ISLAMIC_MORAL_STORY, board.detectedStyle)
        assertEquals(SubtitlePresetStyle.CREAM_STORY_PILL, board.recommendedSubPreset)
        assertTrue(board.stickers.any { it.motionCardStyle == MotionCardStyle.CREAM_STORY_CARD })

        val moralThemes = setOf(
            "BG_STORY_MORAL_BAZAAR",
            "BG_STORY_MOSQUE_LANTERNS_DUSK",
            "BG_STORY_FIVE_WAQT_NIGHT",
            "BG_STORY_NOTEBOOK_PARCHMENT_GRID",
            "BG_STORY_SPOTLIGHT_REPENTANCE",
            "BG_STORY_SUNRISE_GRATITUDE_VILLAGE"
        )
        assertTrue(
            "Expected all clips to use Islamic & Moral 2D backdrops, got ${board.sceneClips.map { it.sceneThemeId }}",
            board.sceneClips.all { it.sceneThemeId in moralThemes }
        )
        assertEquals("islamic_moral_story", NewsTemplateCatalog.getById("islamic_moral_story").id)
    }

    @Test
    fun factExplainer_2d_unlimited_pack_and_script_adaptive_engine() {
        val factAdded = StickerCatalogPart40.entries.size + StickerCatalogPart41.entries.size
        assertTrue("Expected >= 6400 entries across Part40+Part41, got $factAdded", factAdded >= 6_400)
        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected >= 25000 total catalog entries, got ${all.size}", all.size >= 25_000)
        assertEquals("Duplicate catalog IDs found after adding Part40/41/42", all.size, all.map { it.id }.distinct().size)

        val bgIds = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS).map { it.sceneBgTheme }.toSet()
        listOf(
            "BG_FACT_TACTICAL_GRID_MINT",
            "BG_FACT_ARCHIVE_OLIVE_GOLD",
            "BG_FACT_EXPOSE_SPOTLIGHT_RED",
            "BG_FACT_SATELLITE_RADAR_MAP",
            "BG_FACT_BLUEPRINT_SCHEMATIC",
            "BG_FACT_MIDNIGHT_WINDOW_MOON"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in BACKGROUNDS", expectedBg in bgIds)
        }

        val factChecks = listOf(
            "অরক্ষিত আকাশ সক্ষমতা চেকলিস্ট গ্রিড" to AnimatedStickerKind.FACT_CHECKLIST_2X2_GRID,
            "বিদেশি কলকাঠি ও সুতো কাটা আধিপত্যবাদ" to AnimatedStickerKind.FACT_PUPPET_STRINGS_CONTROL,
            "শিকলবন্দি চুক্তি ও গোলামির চুক্তি দলিল" to AnimatedStickerKind.FACT_CHAINED_DOCUMENT_SEAL,
            "বড়শি ও লোভের ফাঁদ প্রতারণার টোপ" to AnimatedStickerKind.FACT_FISHING_HOOK_BAIT_TRAP,
            "হিসাবটা করুন গুণফল সমীকরণ কোটি টাকার ব্যবসা" to AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD,
            "নথি ধ্বংস ও গোপন আর্কাইভ ফাইল পোড়ানো" to AnimatedStickerKind.FACT_BURNING_ARCHIVE_FILES
        )
        factChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val mintCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2600L, text = "ফ্যাক্ট বিশ্লেষণ: অরক্ষিত আকাশ ও ৫০ বছর ধরে প্রতিরক্ষা ঘাটতি"),
            SubtitleCue(index = 2, startMs = 2600L, endMs = 5200L, text = "কলকাঠি ও সুতো দিয়ে কীভাবে সামরিক জোট নিয়ন্ত্রণ করা হয়")
        )
        val mintBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = mintCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertEquals(AutoContentStyle.FACT_EXPLAINER_2D, mintBoard.detectedStyle)
        assertEquals(SubtitlePresetStyle.FACT_MINT_PILL, mintBoard.recommendedSubPreset)
        assertTrue(mintBoard.stickers.any { it.motionCardStyle == MotionCardStyle.FACT_HUD_CARD })
        assertTrue(mintBoard.stickers.any { it.cardSubtext.startsWith("01  ") })
        assertTrue(mintBoard.stickers.any { it.label.contains("৫০") })
        assertTrue(mintBoard.sceneClips.all { it.sceneThemeId.startsWith("BG_FACT_") })

        val archiveCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2600L, text = "১৯৭১ থেকে ১৯৭৪ ইতিহাস আর্কাইভ: ২০০ বগি ও নথি ধ্বংস"),
            SubtitleCue(index = 2, startMs = 2600L, endMs = 5200L, text = "জাদুঘরের কামান ও গোপন জবানবন্দি ফ্যাক্ট বিশ্লেষণ")
        )
        val archiveBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = archiveCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.FACT_EXPLAINER_2D
        )
        assertEquals(SubtitlePresetStyle.FACT_AMBER_PILL, archiveBoard.recommendedSubPreset)
        assertEquals("fact_explainer_2d", NewsTemplateCatalog.getById("fact_explainer_2d").id)
    }

    @Test
    fun politicalExplainer_2d_news_rajniti_category_and_storyboard() {
        assertTrue(
            "Expected >= 3200 entries in StickerCatalogPart42, got ${StickerCatalogPart42.entries.size}",
            StickerCatalogPart42.entries.size >= 3_200
        )
        assertTrue("Expected >= 28000 total catalog entries", StickerCatalogRegistry.allEntries.size >= 28_000)

        val bgIds = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS).map { it.sceneBgTheme }.toSet()
        listOf(
            "BG_POL_PASTEL_SKY_STAGE",
            "BG_POL_CREAM_EDITORIAL_STAGE",
            "BG_POL_ROSE_ALERT_STAGE",
            "BG_POL_AMBER_SUMMIT_STAGE",
            "BG_POL_LAVENDER_HISTORY_STAGE",
            "BG_POL_MINT_UNITY_STAGE"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in BACKGROUNDS", expectedBg in bgIds)
        }

        val polChecks = listOf(
            "জনসভা মহাসমাবেশ ও দলের বার্তা রাজনৈতিক সমাবেশ" to AnimatedStickerKind.POL_RALLY_PODIUM_CROWD,
            "অভ্যন্তরীণ ইস্যু ও নাক গলানো হস্তক্ষেপ বন্ধ" to AnimatedStickerKind.POL_MAP_SOVEREIGNTY_BLOCK,
            "রাজনীতি দুইটা দুই ধারা লড়াইয়ের রাজনীতি" to AnimatedStickerKind.POL_TWO_PATH_V_FORK,
            "বিরোধী দলগুলো জাতীয় ঐক্য ও মেসেজ ক্লিয়ার" to AnimatedStickerKind.POL_UNITY_LINEUP_BANNER,
            "৫ আগস্ট ঐতিহাসিক দিন গণঅভ্যুত্থান তারিখ" to AnimatedStickerKind.POL_CALENDAR_DATE_SUNRISE,
            "কারখানা উদ্বোধন ফিতা কাটা ড্রোন কারখানা" to AnimatedStickerKind.POL_FACTORY_RIBBON_LAUNCH
        )
        polChecks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val polCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2600L, text = "আজকের জনসভা থেকে দলের বার্তা: অভ্যন্তরীণ ইস্যুতে নাক গলানো চলবে না"),
            SubtitleCue(index = 2, startMs = 2600L, endMs = 5200L, text = "সামনের নির্বাচন ঘিরে বিরোধী দলগুলো ঐক্যবদ্ধ হয়ে মেসেজ ক্লিয়ার করেছে"),
            SubtitleCue(index = 3, startMs = 5200L, endMs = 7800L, text = "৫ আগস্টের পর স্বাধীনতার পতাকা হাতে সবাই একসাথে দাঁড়াবে")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = polCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertEquals(AutoContentStyle.POLITICAL_EXPLAINER_2D, board.detectedStyle)
        assertEquals(SubtitlePresetStyle.POLITICS_WHITE_PILL, board.recommendedSubPreset)
        assertTrue(board.stickers.any { it.motionCardStyle == MotionCardStyle.POLITICAL_EDITORIAL_CARD })
        assertTrue(
            "Expected all clips to use BG_POL_* pastel backdrops, got ${board.sceneClips.map { it.sceneThemeId }}",
            board.sceneClips.all { it.sceneThemeId.startsWith("BG_POL_") }
        )
        assertEquals("political_explainer_2d", NewsTemplateCatalog.getById("political_explainer_2d").id)
    }

    @Test
    fun defense2d_5300_plus_catalog_clean_logo_and_trim_crop_checks() {
        val addedCount = StickerCatalogPart43.entries.size + StickerCatalogPart44.entries.size
        assertTrue("Expected >= 5300 entries in Part43+Part44, got $addedCount", addedCount >= 5_300)

        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected >= 34000 total catalog entries, got ${all.size}", all.size >= 34_000)
        assertEquals("Duplicate catalog IDs found after Part43+Part44", all.size, all.map { it.id }.distinct().size)

        val bgIds = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS)
            .map { it.sceneBgTheme }
            .toSet()
        listOf(
            "BG_DEF_AIRSPACE_RADAR",
            "BG_DEF_NIGHT_INTERCEPT",
            "BG_DEF_MARITIME_FLEET",
            "BG_DEF_COMMAND_BUNKER"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in BACKGROUNDS", expectedBg in bgIds)
        }

        val defenseSentence = "বাংলাদেশের আকাশে বাইশ হাজার ফুট উচ্চতায় অজ্ঞাত উড়ন্ত বস্তু শনাক্ত করার পর তা ভূপাতিত করেছে বাংলাদেশ বিমান বাহিনী"
        val detected = OfflineStoryboardEngine.detectContentStyle(defenseSentence)
        assertEquals(AutoContentStyle.DEFENSE_GEO_2D, detected)

        val matchedKinds = OfflineStoryboardEngine.matchStickersForText(defenseSentence)
        assertTrue(
            "Expected at least one DEF_* animated vector shape for defense sentence, got $matchedKinds",
            matchedKinds.any { it.name.startsWith("DEF_") }
        )

        val serbiaExplosionSentence = "সার্বিয়ার একটি সামরিক বিস্ফোরক তৈরির কারখানায় ভয়াবহ বিস্ফোরণের ঘটনায় প্রাণহানির সংখ্যা বেড়ে এগারো জনে দাঁড়িয়েছে"
        val serbiaMatched = OfflineStoryboardEngine.matchStickersForText(serbiaExplosionSentence)
        assertTrue(
            "Expected blast/factory/casualty animated vector rather than plain fallback, got $serbiaMatched",
            serbiaMatched.any { it != AnimatedStickerKind.DYNAMIC_KEYWORD_CARD }
        )

        val bafLogo = CustomTaggedAsset(
            id = "baf_logo_1",
            name = "বাংলাদেশ বিমান বাহিনী ও লোগো",
            imageUri = "file:///data/user/0/com.example/files/custom_assets/baf_logo.png",
            role = CustomAssetRole.LOGO_BADGE,
            tags = listOf("বাংলাদেশ বিমান বাহিনী", "বিমান বাহিনী", "Air Force"),
            createdAtMs = 500L
        )
        val cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2800L, text = defenseSentence),
            SubtitleCue(index = 2, startMs = 2800L, endMs = 5400L, text = "রাডার স্ক্রিনে এয়ার ডিফেন্স মিসাইল লঞ্চার প্রস্তুত রাখা হয়েছে")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.AUTO_DETECT,
            customAssets = listOf(bafLogo)
        )

        assertEquals(AutoContentStyle.DEFENSE_GEO_2D, board.detectedStyle)
        assertEquals(SubtitlePresetStyle.DEFENSE_TACTICAL_BAR, board.recommendedSubPreset)
        assertTrue(board.sceneClips.all { it.sceneThemeId.startsWith("BG_DEF_") })
        assertTrue(board.stickers.any { it.motionCardStyle == MotionCardStyle.DEFENSE_RADAR_HUD })

        val logoSticker = board.stickers.firstOrNull { it.customImageUri == bafLogo.imageUri }
        assertTrue("Expected custom LOGO_BADGE sticker in storyboard", logoSticker != null)
        logoSticker!!
        assertFalse("LOGO_BADGE must hide text label on video", logoSticker.showLabelOnVideo)
        assertEquals("", logoSticker.calloutBadge)
        assertEquals("", logoSticker.cardSubtext)
        assertEquals(MotionCardStyle.NONE, logoSticker.motionCardStyle)
        assertTrue("LOGO_BADGE should render larger (${logoSticker.scale})", logoSticker.scale >= 1.4f)

        val customSub = SubtitleStyleConfig(fontSizeScale = 1.95f, yNorm = 0.22f)
        assertEquals(1.95f, customSub.fontSizeScale, 0.001f)
        assertEquals(0.22f, customSub.yNorm, 0.001f)

        val croppedClip = MediaClip(
            uri = "content://media/video/1",
            type = ClipType.VIDEO,
            durationMs = 4500L,
            sourceDurationMs = 12000L,
            trimStartMs = 2000L,
            trimEndMs = 6500L,
            cropLeft = 0.12f,
            cropTop = 0.08f,
            cropRight = 0.88f,
            cropBottom = 0.92f
        )
        assertEquals(0.12f, croppedClip.cropLeft, 0.001f)
        assertEquals(0.92f, croppedClip.cropBottom, 0.001f)
        assertEquals("defense_airspace_2d", NewsTemplateCatalog.getById("defense_airspace_2d").id)
    }

    @Test
    fun eli5_explainer_2d_pack_studio_template_and_storyboard_checks() {
        assertTrue(
            "Expected >= 2200 ELI5 entries in Part45, got ${StickerCatalogPart45.entries.size}",
            StickerCatalogPart45.entries.size >= 2_200
        )

        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected >= 36200 total catalog entries, got ${all.size}", all.size >= 36_200)
        assertEquals("Duplicate catalog IDs found after Part45", all.size, all.map { it.id }.distinct().size)

        val eli5Bgs = StickerCatalogRegistry.entriesForCategory(StickerCategory.ELI5_EXPLAINER_2D)
            .map { it.sceneBgTheme }
            .toSet()
        listOf(
            "BG_ELI5_EMERALD_STAGE",
            "BG_ELI5_TIMELINE_DARK",
            "BG_ELI5_BORDER_HORIZON",
            "BG_ELI5_THEATER_DARK"
        ).forEach { expectedBg ->
            assertTrue("Missing $expectedBg in ELI5_EXPLAINER_2D", expectedBg in eli5Bgs)
        }

        val eli5Checks = listOf(
            "সহজ ভাষায় পডিয়াম বক্তব্য ব্যাখ্যা" to AnimatedStickerKind.ELI5_PODIUM_SPEECH,
            "ফাঁকা জমি ও সাইনপোস্ট সীমানা" to AnimatedStickerKind.ELI5_FENCE_SIGNPOST,
            "পত্রিকার দাবি যাচাই সংবাদ" to AnimatedStickerKind.ELI5_NEWSPAPER_CLAIM,
            "তালিকা ও প্রশ্নবোধক চিহ্ন সহজ প্রশ্ন" to AnimatedStickerKind.ELI5_CHECKLIST_QUESTION,
            "পার্লামেন্ট বনাম চায়ের দোকান আলাপ" to AnimatedStickerKind.ELI5_CAPITOL_VS_TEASTALL,
            "২০১৯ ২০২০ ২০২৫ তিন অধ্যায়ের সময়রেখা" to AnimatedStickerKind.ELI5_TIMELINE_CHAPTERS,
            "আকাশসীমা ডগফাইট যুদ্ধবিমান তুলনা" to AnimatedStickerKind.ELI5_BORDER_DOGFIGHT,
            "লাদাখ পাহাড়ি সীমান্ত ঘাঁটি" to AnimatedStickerKind.ELI5_MOUNTAIN_DETENTION,
            "লাউডস্পিকারে গান ও বার্তা ঘোষণা" to AnimatedStickerKind.ELI5_BORDER_LOUDSPEAKER,
            "সিনেমা বনাম বাস্তব ফিল্ম বনাম সত্য" to AnimatedStickerKind.ELI5_CINEMA_VS_REALITY,
            "সাধারণ নাগরিকদের ঐক্য কোনো আপস নয়" to AnimatedStickerKind.ELI5_CITIZENS_SOLIDARITY,
            "দিবাস্বপ্ন ও মিথ্যা প্রচারণা গুজব বাতিল" to AnimatedStickerKind.ELI5_MYTH_BUBBLE_DENIED
        )
        eli5Checks.forEach { (sentence, expectedKind) ->
            val matched = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $matched", expectedKind in matched)
        }

        val detected = OfflineStoryboardEngine.detectContentStyle(
            "সহজ ভাষায় চায়ের দোকানে সিনেমা বনাম বাস্তব আর দিবাস্বপ্ন নিয়ে আজকের ব্যাখ্যা"
        )
        assertEquals(AutoContentStyle.ELI5_EXPLAINER_2D, detected)

        val eli5Cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "সহজ ভাষায় ২০১৯, ২০২০ আর ২০২৫ এর তিন অধ্যায়"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "সিনেমা বনাম বাস্তবতায় মিথ্যা দিবাস্বপ্ন বাতিল"),
            SubtitleCue(index = 3, startMs = 6000L, endMs = 9000L, text = "সীমান্তে লাউডস্পিকারে গান ও নাগরিক ঐক্য")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = eli5Cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.ELI5_EXPLAINER_2D
        )
        assertEquals(AutoContentStyle.ELI5_EXPLAINER_2D, board.detectedStyle)
        assertEquals(SubtitlePresetStyle.ELI5_HIGHLIGHT_BOX, board.recommendedSubPreset)
        assertEquals(SubtitleAnimation.WORD_HIGHLIGHT, board.recommendedSubAnim)
        assertTrue(board.sceneClips.all { it.sceneThemeId.startsWith("BG_ELI5_") })
        assertTrue(board.stickers.any { it.motionCardStyle == MotionCardStyle.ELI5_CLEAN_VECTOR })
        assertEquals("eli5_explainer_2d", NewsTemplateCatalog.getById("eli5_explainer_2d").id)
    }

    @Test
    fun flatVector20k_and_advanced20k_catalog_zero_duplicates_fast_search_and_deep_script_analyzer() {
        val flatCount = StickerCatalogPart46.entries.size + StickerCatalogPart47.entries.size
        val advCount = StickerCatalogPart48.entries.size + StickerCatalogPart49.entries.size
        assertTrue("Expected >= 20,000 FLAT_VECTOR_2D items in Part46+Part47, got $flatCount", flatCount >= 20_000)
        assertTrue("Expected >= 20,000 ADVANCED_2D items in Part48+Part49, got $advCount", advCount >= 20_000)
        assertTrue(StickerCatalogPart46.entries.all { it.category == StickerCategory.FLAT_VECTOR_2D })
        assertTrue(StickerCatalogPart47.entries.all { it.category == StickerCategory.FLAT_VECTOR_2D })
        assertTrue(StickerCatalogPart48.entries.all { it.category == StickerCategory.ADVANCED_2D })
        assertTrue(StickerCatalogPart49.entries.all { it.category == StickerCategory.ADVANCED_2D })

        val all = StickerCatalogRegistry.allEntries
        assertTrue("Expected >= 78,000 total catalog entries, got ${all.size}", all.size >= 78_000)
        assertEquals("Duplicate catalog IDs found after Part46..Part49", all.size, all.map { it.id }.distinct().size)

        // Verify optimized compound fallback stays compact (~3k instead of 78k+)
        assertTrue(
            "Expected compoundFallbackEntries to be compact (<= 4500), got ${StickerCatalogRegistry.compoundFallbackEntries.size}",
            StickerCatalogRegistry.compoundFallbackEntries.size <= 4_500
        )

        // Verify fast batch search across 78k+ items
        val t0 = System.nanoTime()
        val funnelSearch = StickerCatalogRegistry.searchEntries(
            baseList = StickerCatalogRegistry.entriesForCategory(StickerCategory.ADVANCED_2D),
            tokens = listOf("funnel")
        )
        val elapsedMs = (System.nanoTime() - t0) / 1_000_000L
        assertTrue("Expected Funnel hits in ADVANCED_2D, got ${funnelSearch.size}", funnelSearch.isNotEmpty())
        assertTrue("Expected fast search <= 500ms, took ${elapsedMs}ms", elapsedMs <= 500L)

        // Verify semantic intent analyzer classification
        assertEquals(
            BeatSemanticIntent.BEFORE_AFTER,
            OfflineStoryboardEngine.analyzeBeatSemantics("আগে ছিল কাগজের নথি বনাম এখন সম্পূর্ণ ডিজিটাল ব্যবস্থা").intent
        )
        assertEquals(
            BeatSemanticIntent.CAUSE_EFFECT,
            OfflineStoryboardEngine.analyzeBeatSemantics("মূল্যবৃদ্ধির কারণে বাজারে ডমিনো প্রভাব পড়েছে").intent
        )
        assertEquals(
            BeatSemanticIntent.FUNNEL_FILTER,
            OfflineStoryboardEngine.analyzeBeatSemantics("প্রথম ধাপ থেকে শেষ ধাপ পর্যন্ত বাছাই ও ফানেল প্রক্রিয়া").intent
        )
        assertEquals(
            BeatSemanticIntent.RISK_HEATMAP,
            OfflineStoryboardEngine.analyzeBeatSemantics("হ্যাকিং ও সাইবার ঝুঁকি মোকাবিলায় জরুরি পদক্ষেপ").intent
        )
        assertEquals(
            BeatSemanticIntent.KPI_METRIC,
            OfflineStoryboardEngine.analyzeBeatSemantics("রপ্তানি প্রবৃদ্ধি ৪৫% বেড়ে নতুন রেকর্ড গড়েছে").intent
        )
        assertEquals(
            BeatSemanticIntent.NONE,
            OfflineStoryboardEngine.analyzeBeatSemantics("আজকে ক্যাকটাস উদ্ভিদের জেরোফাইটিক রূপান্তর প্রক্রিয়া").intent
        )

        // End-to-end Deep Script Analyzer storyboard test: varied multi-concept Bengali script
        val richCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 2800L, text = "রপ্তানি প্রবৃদ্ধি ৩৮% বেড়ে অর্থনীতিতে নতুন গতি এসেছে"),
            SubtitleCue(index = 2, startMs = 2800L, endMs = 5600L, text = "আগে ছিল ফেরি পারাপার বনাম এখন আধুনিক মেট্রো সেতু"),
            SubtitleCue(index = 3, startMs = 5600L, endMs = 8400L, text = "এর ফলে সরবরাহ শৃঙ্খলে ডমিনো প্রভাব ও খরচ কমেছে"),
            SubtitleCue(index = 4, startMs = 8400L, endMs = 11200L, text = "তবে সাইবার ঝুঁকি ও প্রতারণা প্রতিরোধে সুরক্ষা তালা জরুরি"),
            SubtitleCue(index = 5, startMs = 11200L, endMs = 14000L, text = "২০২০ থেকে ২০২৫ সময়রেখায় সৌর ও বায়ু বিদ্যুৎ দ্বিগুণ হয়েছে")
        )
        val result = OfflineStoryboardEngine.generateStoryboard(
            cues = richCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )
        assertTrue(
            "Expected zero DYNAMIC_KEYWORD_CARD fallbacks on rich analytical script, got ${result.stickers.map { it.kind }}",
            result.stickers.none { it.kind == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD }
        )
        assertTrue(
            "Expected FLAT_* or ADV_* shapes in analytical storyboard, got ${result.stickers.map { it.kind }}",
            result.stickers.any { it.kind.name.startsWith("ADV_") || it.kind.name.startsWith("FLAT_") }
        )
        assertTrue(
            "Expected quantitative metric '৩৮%' extracted on storyboard card",
            result.stickers.any { it.label.contains("৩৮%") }
        )
        assertTrue(
            "Expected diverse sticker kinds (>= 4 distinct kinds)",
            result.stickers.map { it.kind }.distinct().size >= 4
        )
    }

    @Test
    fun gazaSportsTragedy_srt_matches_domain_visuals_without_social_countdown_flag_or_blank_gaps() {
        val srt = """
            1
            00:00:00,000 --> 00:00:07,980
            মধ্য গাজার মাগাজি শরণার্থীশিবিরে ইসরায়েলি বিমান হামলায় ফিলিস্তিনের সাবেক জাতীয় বাস্কেটবল দলের খেলোয়াড় মুসা খালেদ মুসা নিহত হয়েছেন।

            2
            00:00:08,480 --> 00:00:12,970
            ঊনচল্লিশ বছর বয়সী এই খেলোয়াড় খাদামাত আল-মাগাজি ক্লাবের অধিনায়ক ছিলেন।

            3
            00:00:13,470 --> 00:00:23,020
            ফিলিস্তিন অলিম্পিক কমিটির তথ্যমতে, গাজায় যুদ্ধ শুরুর পর থেকে এ পর্যন্ত দেশটির ক্রীড়া ও যুব আন্দোলনের এক হাজার তেইশ জন সদস্য প্রাণ হারিয়েছেন।
        """.trimIndent()

        val cues = OfflineStoryboardEngine.parseScriptToTimedCues(srt)
        assertEquals(3, cues.size)

        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.AUTO_DETECT
        )

        assertEquals(AutoContentStyle.DOCUMENTARY, board.detectedStyle)

        val forbiddenKinds = setOf(
            AnimatedStickerKind.SUBSCRIBE_CTA,
            AnimatedStickerKind.FOLLOW_SUBSCRIBE_PILL,
            AnimatedStickerKind.COUNTDOWN_TIMER,
            AnimatedStickerKind.DAWN_TO_NOON_ARC,
            AnimatedStickerKind.SUMMIT_FLAG
        )
        val foundForbidden = board.stickers.filter { it.kind in forbiddenKinds }
        assertTrue(
            "Expected zero off-domain social/countdown/sunrise/Bangladesh-flag stickers, found: ${foundForbidden.map { it.kind to it.calloutBadge }}",
            foundForbidden.isEmpty()
        )

        assertTrue(
            "Expected zero meaningless 'পর পর্যন্ত' badges",
            board.stickers.none { it.calloutBadge.trim() == "পর পর্যন্ত" }
        )
        assertTrue(
            "Expected extracted '৩৯ বছর' metric in storyboard stickers, got ${board.stickers.map { it.label }}",
            board.stickers.any { it.label.contains("৩৯ বছর") }
        )
        assertTrue(
            "Expected extracted '১,০২৩ জন' metric in storyboard stickers, got ${board.stickers.map { it.label }}",
            board.stickers.any { it.label.contains("১,০২৩ জন") }
        )

        val expectedDomainKinds = setOf(
            AnimatedStickerKind.ADV_GEO_PIN_RADAR,
            AnimatedStickerKind.DEF_MISSILE_TRAJECTORY_ARC,
            AnimatedStickerKind.MEDAL_RIBBON_HONOR,
            AnimatedStickerKind.POL_MEMORIAL_TRIBUTE_CANDLES,
            AnimatedStickerKind.FACT_PEOPLE_MATRIX_STAT,
            AnimatedStickerKind.SPOTLIGHT_TROPHY,
            AnimatedStickerKind.SPORTS_TROPHY,
            AnimatedStickerKind.ADV_PERSONA_QUOTE_SPLIT,
            AnimatedStickerKind.ADV_TIMELINE_MILESTONES_4,
            AnimatedStickerKind.EXPLOSION,
            AnimatedStickerKind.AIRPLANE,
            AnimatedStickerKind.CASUALTY_TRIBUTE,
            AnimatedStickerKind.MICROPHONE,
            AnimatedStickerKind.SHIELD_DEFENSE,
            AnimatedStickerKind.ARMY_TANK
        )
        assertTrue(
            "Expected conflict/geo/sports/tribute visuals in Gaza storyboard, got ${board.stickers.map { it.kind }}",
            board.stickers.any { it.kind in expectedDomainKinds }
        )

        // Ensure 500ms inter-cue gaps (7980..8480ms and 12970..13470ms) do NOT leave blank visual screen
        assertTrue(
            "Expected active visual sticker covering 8100ms transition gap",
            board.stickers.any { 8100L in it.startMs..it.endMs }
        )
        assertTrue(
            "Expected active visual sticker covering 13100ms transition gap",
            board.stickers.any { 13100L in it.startMs..it.endMs }
        )
    }

    @Test
    fun svgVectorCatalog_part50_hasRichEntriesAndUniqueIds() {
        val svgEntries = StickerCatalogPart50.entries
        assertTrue("Expected 4000+ SVG catalog entries, got ${svgEntries.size}", svgEntries.size >= 4000)
        assertTrue(svgEntries.all { it.category == StickerCategory.SVG_VECTOR })
        assertTrue(svgEntries.all { it.baseKind.name.startsWith("SVG_") })
        assertEquals(svgEntries.size, svgEntries.map { it.id }.toSet().size)

        val registeredSvg = StickerCatalogRegistry.entriesForCategory(StickerCategory.SVG_VECTOR)
        assertEquals(svgEntries.size, registeredSvg.size)
    }

    @Test
    fun exactScriptNumberExtractor_handlesBengaliWordsAndDigitsAccurately() {
        assertEquals("১০০", OfflineStoryboardEngine.extractDynamicMetric("ওখানে একশো বললে ফুটেজ মিলবে"))
        assertEquals("১০০ মানুষ", OfflineStoryboardEngine.extractDynamicMetric("মোট একশ মানুষ ছিল"))
        assertEquals("১০০ শতাংশ", OfflineStoryboardEngine.extractDynamicMetric("প্রকল্পের একশো শতাংশ কাজ শেষ"))
        assertEquals("১০০ জন", OfflineStoryboardEngine.extractDynamicMetric("এখানে ১০০ জন অংশ নিয়েছে"))
        assertEquals("100%", OfflineStoryboardEngine.extractDynamicMetric("Accuracy is 100% verified"))
        assertEquals("৫০০ কোটি টাকা", OfflineStoryboardEngine.extractDynamicMetric("সরকার পাঁচশো কোটি টাকা বরাদ্দ দিয়েছে"))
        assertEquals("২০ বছর", OfflineStoryboardEngine.extractDynamicMetric("বিশ বছর পর আবারও ফেরা"))
        assertEquals("১,৬৪২ জন", OfflineStoryboardEngine.extractDynamicMetric("আহত হয়েছেন এক হাজার ছয়শো বিয়াল্লিশ জন"))
        assertEquals("১,০২৩ জন", OfflineStoryboardEngine.extractDynamicMetric("দেশটির এক হাজার তেইশ জন সদস্য"))
        assertEquals(null, OfflineStoryboardEngine.extractDynamicMetric("সার্বিয়ার একটি সামরিক কারখানায় বিস্ফোরণ"))

        // Animated counter interpolation check
        val midCounter = SvgVectorSceneRenderer.animateMetricCounterText("১০০ জন", 180L)
        assertTrue("Expected intermediate counter before 360ms, got $midCounter", midCounter.endsWith("জন"))
        assertEquals("১০০ জন", SvgVectorSceneRenderer.animateMetricCounterText("১০০ জন", 360L))
    }

    @Test
    fun fourVisualModes_produceDistinctReplaceableOutputsWithExactNumbers() {
        val cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3500L, text = "বিমান বাহিনীর ১০০টি ড্রোন মহড়ায় অংশ নিয়েছে"),
            SubtitleCue(index = 2, startMs = 3500L, endMs = 7000L, text = "নতুন কারখানায় পাঁচশো কোটি টাকা বিনিয়োগ হয়েছে"),
            SubtitleCue(index = 3, startMs = 7000L, endMs = 10000L, text = "উপকূলীয় এলাকায় নাগরিকদের নিরাপত্তা জোরদার করা হয়েছে")
        )

        val stickerTextBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            visualMode = AutoVisualMode.STICKER_TEXT
        )
        val pureVectorBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            visualMode = AutoVisualMode.PURE_VECTOR
        )
        val anim2dBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            visualMode = AutoVisualMode.ANIMATION_2D
        )
        val svgBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            visualMode = AutoVisualMode.SVG_SCENE
        )

        // 1. Mode 1 (STICKER_TEXT) has text overlays & framed/editorial cards
        assertTrue(stickerTextBoard.textOverlays.isNotEmpty())
        assertTrue(stickerTextBoard.stickers.any { it.motionCardStyle != MotionCardStyle.NONE })

        // 2. Mode 2 (PURE_VECTOR) uses VECTOR_STAGE, zero non-numeric clutter, exact numbers surfaced
        assertTrue(pureVectorBoard.textOverlays.isEmpty())
        assertTrue(pureVectorBoard.stickers.any { it.motionCardStyle == MotionCardStyle.VECTOR_STAGE })
        assertTrue(pureVectorBoard.stickers.all { it.motionCardStyle == MotionCardStyle.VECTOR_STAGE || it.motionCardStyle == MotionCardStyle.NONE })
        assertTrue(pureVectorBoard.stickers.any { it.calloutBadge.contains("১০০") })
        assertTrue(pureVectorBoard.stickers.any { it.calloutBadge.contains("৫০০ কোটি টাকা") })
        assertTrue(pureVectorBoard.stickers.filter { !it.calloutBadge.any { ch -> ch in '0'..'9' || ch in '০'..'৯' } }
            .all { !it.showLabelOnVideo && it.label.isEmpty() })

        // 3. Mode 3 (ANIMATION_2D) uses MotionCardStyle.NONE, larger scale, energetic motion, exact numbers
        assertTrue(anim2dBoard.textOverlays.isEmpty())
        assertTrue(anim2dBoard.stickers.all { it.motionCardStyle == MotionCardStyle.NONE })
        assertTrue(anim2dBoard.stickers.any { it.scale >= 1.50f })
        assertTrue(anim2dBoard.stickers.any { it.calloutBadge.contains("১০০") })

        // 4. Mode 4 (SVG_SCENE) uses SVG_STAGE + genuine SVG_* primitives + exact numbers
        assertTrue(svgBoard.textOverlays.isEmpty())
        assertTrue(svgBoard.stickers.any { it.motionCardStyle == MotionCardStyle.SVG_STAGE })
        assertTrue(svgBoard.stickers.all { it.motionCardStyle == MotionCardStyle.SVG_STAGE || it.motionCardStyle == MotionCardStyle.NONE })
        assertTrue(svgBoard.stickers.all { it.kind.name.startsWith("SVG_") })
        assertTrue(svgBoard.stickers.any { it.calloutBadge.contains("১০০") })
        assertTrue(svgBoard.stickers.any { it.calloutBadge.contains("৫০০ কোটি টাকা") })
    }

    @Test
    fun vectorMorph_contourAndInterpolation_produces24ValidPoints() {
        VectorMorphShape.entries.forEach { shape ->
            val contour = VectorMotionEngine.shapeContour24(shape)
            assertEquals("Shape $shape should have 24 points", 24, contour.size)
            contour.forEach { pt ->
                assertTrue("Point $pt for $shape is out of bounds", pt.first in -2.0f..2.0f && pt.second in -2.0f..2.0f)
            }
        }

        val fromCircle = VectorMotionEngine.shapeContour24(VectorMorphShape.CIRCLE)
        val toStar = VectorMotionEngine.shapeContour24(VectorMorphShape.STAR)
        val midContour = VectorMotionEngine.interpolateMorphContour(VectorMorphShape.CIRCLE, VectorMorphShape.STAR, 0.5f)
        assertEquals(24, midContour.size)
        midContour.forEachIndexed { i, pt ->
            val expectedX = (fromCircle[i].first + toStar[i].first) * 0.5f
            val expectedY = (fromCircle[i].second + toStar[i].second) * 0.5f
            assertEquals(expectedX, pt.first, 0.001f)
            assertEquals(expectedY, pt.second, 0.001f)
        }
    }

    @Test
    fun catmullRom_and_motionPath_evaluation() {
        val pts = listOf(
            PathAnchorPoint(0.0f, 0.0f),
            PathAnchorPoint(0.2f, 0.5f),
            PathAnchorPoint(0.8f, 0.5f),
            PathAnchorPoint(1.0f, 1.0f)
        )
        val (startX, startY, _) = VectorMotionEngine.evalCatmullRom(pts, 0f)
        val (endX, endY, _) = VectorMotionEngine.evalCatmullRom(pts, 1f)
        assertEquals(0.0f, startX, 0.001f)
        assertEquals(0.0f, startY, 0.001f)
        assertEquals(1.0f, endX, 0.001f)
        assertEquals(1.0f, endY, 0.001f)

        VectorPathPreset.entries.forEach { preset ->
            val posStart = VectorMotionEngine.evaluateMotionPathNorm(preset, emptyList(), 0.5f, 0.5f, 0f, orientAlongPath = true)
            val posMid = VectorMotionEngine.evaluateMotionPathNorm(preset, emptyList(), 0.5f, 0.5f, 0.5f, orientAlongPath = true)
            val posEnd = VectorMotionEngine.evaluateMotionPathNorm(preset, emptyList(), 0.5f, 0.5f, 1f, orientAlongPath = true)
            assertTrue("Preset $preset start pos out of bounds: $posStart", posStart.xNorm in -1f..2f && posStart.yNorm in -1f..2f)
            assertTrue("Preset $preset mid pos out of bounds: $posMid", posMid.xNorm in -1f..2f && posMid.yNorm in -1f..2f)
            assertTrue("Preset $preset end pos out of bounds: $posEnd", posEnd.xNorm in -1f..2f && posEnd.yNorm in -1f..2f)
        }

        val penPoints = listOf(
            PathAnchorPoint(0.1f, 0.8f),
            PathAnchorPoint(0.3f, 0.2f),
            PathAnchorPoint(0.7f, 0.6f),
            PathAnchorPoint(0.9f, 0.1f)
        )
        val penStart = VectorMotionEngine.evaluateMotionPathNorm(VectorPathPreset.NONE, penPoints, 0f, 0f, 0f, orientAlongPath = true)
        val penEnd = VectorMotionEngine.evaluateMotionPathNorm(VectorPathPreset.NONE, penPoints, 0f, 0f, 1f, orientAlongPath = true)
        assertEquals(0.1f, penStart.xNorm, 0.01f)
        assertEquals(0.8f, penStart.yNorm, 0.01f)
        assertEquals(0.9f, penEnd.xNorm, 0.01f)
        assertEquals(0.1f, penEnd.yNorm, 0.01f)
    }

    @Test
    fun gradientPresets_and_blurCalculation_produceValidOutputs() {
        GradientPreset.entries.forEach { preset ->
            val colors = VectorMotionEngine.gradientStopsArgb(preset)
            assertTrue("Preset $preset should produce color stops", colors.isNotEmpty())
        }

        val staticBlur = VectorMotionEngine.computeEffectiveBlurPx(radiusNorm = 0.5f, mode = LayerBlurMode.STATIC, progress01 = 0.5f, timeSec = 1.0f, minDim = 1080f)
        assertTrue("Static blur should be > 0", staticBlur > 10f)

        val rackFocusStart = VectorMotionEngine.computeEffectiveBlurPx(radiusNorm = 0.8f, mode = LayerBlurMode.RACK_FOCUS, progress01 = 0.0f, timeSec = 0f, minDim = 1080f)
        val rackFocusMid = VectorMotionEngine.computeEffectiveBlurPx(radiusNorm = 0.8f, mode = LayerBlurMode.RACK_FOCUS, progress01 = 0.5f, timeSec = 0.5f, minDim = 1080f)
        assertTrue("Rack focus should be blurry at start", rackFocusStart > 10f)
        assertEquals(0f, rackFocusMid, 0.001f)

        val exitFadeBlurStart = VectorMotionEngine.computeEffectiveBlurPx(radiusNorm = 0.8f, mode = LayerBlurMode.EXIT_FADE_BLUR, progress01 = 0.2f, timeSec = 0.2f, minDim = 1080f)
        val exitFadeBlurEnd = VectorMotionEngine.computeEffectiveBlurPx(radiusNorm = 0.8f, mode = LayerBlurMode.EXIT_FADE_BLUR, progress01 = 1.0f, timeSec = 1.0f, minDim = 1080f)
        assertEquals(0f, exitFadeBlurStart, 0.001f)
        assertTrue("Exit fade blur should blur at end", exitFadeBlurEnd > 15f)
    }

    @Test
    fun expandedGenresAndProResources_arePresentAndComplete() {
        // 1. Verify Transitions (15 transitions)
        assertTrue(NewsTransition.entries.contains(NewsTransition.RGB_SPLIT_GLITCH))
        assertTrue(NewsTransition.entries.contains(NewsTransition.FLASH_GOLD_GLOW))
        assertTrue(NewsTransition.entries.contains(NewsTransition.BOUNCE_ZOOM_POP))
        assertTrue(NewsTransition.entries.contains(NewsTransition.NEWS_SWEEP_WIPE))
        assertTrue(NewsTransition.entries.size >= 14)

        // 2. Verify Filters (11 filters)
        assertTrue(NewsFilter.entries.contains(NewsFilter.VIRAL_PUNCH))
        assertTrue(NewsFilter.entries.contains(NewsFilter.ISLAMIC_WARM_GOLD))
        assertTrue(NewsFilter.entries.contains(NewsFilter.ROAST_HIGH_CONTRAST))
        assertTrue(NewsFilter.entries.contains(NewsFilter.COMEDY_POP))
        assertTrue(NewsFilter.entries.contains(NewsFilter.FIELD_REPORT_RAW))
        assertTrue(NewsFilter.entries.size >= 10)

        // 3. Verify SFX kinds (12 SFX)
        assertTrue(AutoSfxKind.entries.contains(AutoSfxKind.LAUGH_BOING))
        assertTrue(AutoSfxKind.entries.contains(AutoSfxKind.RECORD_SCRATCH))
        assertTrue(AutoSfxKind.entries.contains(AutoSfxKind.ISLAMIC_CHIME))
        assertTrue(AutoSfxKind.NEWS_STINGER in AutoSfxKind.entries)
        assertTrue(AutoSfxKind.entries.contains(AutoSfxKind.VIRAL_RISER))
        assertTrue(AutoSfxKind.entries.contains(AutoSfxKind.DRAMATIC_HIT))
        assertTrue(AutoSfxKind.entries.size >= 12)

        // 4. Verify BGM presets (8 presets)
        val bgmIds = BgmPresetCatalog.presets.map { it.id }
        assertTrue(bgmIds.contains("islamic_nasheed_pad"))
        assertTrue(bgmIds.contains("roast_trap_beat"))
        assertTrue(bgmIds.contains("comedy_quirky_bounce"))
        assertTrue(bgmIds.contains("viral_synth_drop"))
        assertTrue(bgmIds.contains("doc_suspense_drone"))
        assertTrue(BgmPresetCatalog.presets.size >= 8)

        // 5. Verify Procedural Audio Synthesis generates non-silent PCM waveforms
        val sfxKinds = listOf(
            AutoSfxKind.LAUGH_BOING,
            AutoSfxKind.RECORD_SCRATCH,
            AutoSfxKind.ISLAMIC_CHIME,
            AutoSfxKind.NEWS_STINGER,
            AutoSfxKind.VIRAL_RISER,
            AutoSfxKind.DRAMATIC_HIT
        )
        sfxKinds.forEach { kind ->
            val pcm = ProceduralBgmSynth.generateSfxPcm(kind)
            assertTrue("SFX $kind should produce non-empty PCM", pcm.isNotEmpty())
            assertTrue("SFX $kind should have >2000 samples", pcm.size > 2000)
            assertTrue("SFX $kind should not be pure silence", pcm.any { it != 0.toShort() })
        }

        // Test newly added procedural BGM loops
        val bgmLoopKeys = listOf("islamic_nasheed_pad", "roast_trap_beat", "comedy_quirky_bounce", "viral_synth_drop", "doc_suspense_drone")
        bgmLoopKeys.forEach { key ->
            val loop = ProceduralBgmSynth.generateLoopPcm(key)
            assertTrue("Loop $key should produce samples", loop.isNotEmpty())
            assertTrue("Loop $key should not be pure silence", loop.any { it != 0.toShort() })
        }

        // 6. Verify Studio Templates (21 templates)
        val templateIds = NewsTemplateCatalog.templates.map { it.id }
        assertTrue(templateIds.contains("roast_expose_desk"))
        assertTrue(templateIds.contains("funny_viral_meme"))
        assertTrue(templateIds.contains("field_reporting_live"))
        assertTrue(templateIds.contains("pro_motion_morph"))
        assertTrue(NewsTemplateCatalog.templates.size >= 20)
    }

    @Test
    fun explainerV2_characterLevelJson_4by5Ratio_multiGenre_antiHallucination_andEndCard() {
        // 1. Verify 4:5 Instagram/Portrait dimension support
        val ratio45 = AspectRatioOption.RATIO_4_5
        assertEquals("4:5", ratio45.label)
        assertEquals(1080, ratio45.width1080)
        assertEquals(1350, ratio45.height1080)

        // 2. Verify ElevenLabs-style character-level JSON parsing preserves Bengali conjuncts & spelling verbatim
        val bengaliSentence = "রাস্তায় বাস নেই তাই বাজার বন্ধ"
        val charsJson = bengaliSentence.map { ch -> "\"$ch\"" }.joinToString(",")
        val startsJson = bengaliSentence.indices.joinToString(",") { i -> "%.2f".format(java.util.Locale.US, i * 0.12) }
        val endsJson = bengaliSentence.indices.joinToString(",") { i -> "%.2f".format(java.util.Locale.US, (i + 1) * 0.12) }
        val charAlignmentJson = """
            {
              "alignment": {
                "characters": [$charsJson],
                "character_start_times_seconds": [$startsJson],
                "character_end_times_seconds": [$endsJson]
              }
            }
        """.trimIndent()
        val parsedCharCues = SrtParser.parseJson(charAlignmentJson)
        assertTrue("Expected non-empty cues from character-level JSON", parsedCharCues.isNotEmpty())
        val rejoinedText = parsedCharCues.joinToString(" ") { it.text }.replace(Regex("""\s+"""), " ").trim()
        assertEquals(bengaliSentence, rejoinedText)
        assertTrue("Expected millisecond timing converted from seconds", parsedCharCues.last().endMs >= 3000L)

        // 3. Anti-hallucination: ShriPur straw-doll crime script with "আতঙ্ক ও রহস্য" must NOT emit GHOST_SPOOKY
        val shripurCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "শ্রীপুরে খড়ের পুতুল ও বেলকাঁটা ঘিরে এলাকায় আতঙ্ক ও রহস্য ছড়িয়ে পড়ে।"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "পুলিশ ঘটনাস্থল পরিদর্শন করে আলামত উদ্ধার ও তদন্ত শুরু করেছে।")
        )
        val shripurBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = shripurCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            documentaryMode = true,
            includeEndCard = true
        )
        assertTrue(
            "Expected zero GHOST_SPOOKY hallucination on crime/mystery script",
            shripurBoard.stickers.none { it.kind == AnimatedStickerKind.GHOST_SPOOKY }
        )
        // Verify +1.5s End Card appended cleanly when includeEndCard = true
        val lastClip = shripurBoard.sceneClips.last()
        assertEquals("BG_STORY_END_CARD", lastClip.sceneThemeId)
        assertEquals(1500L, lastClip.durationMs)

        // 4. Verify illustrated diorama routing, rubber stamp & starburst overlays across multi-genre scripts
        val transitLockdownCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3200L, text = "সকালে অবরোধের কারণে রাস্তায় কোনো বাস নেই এবং অ্যাম্বুলেন্স আটকে পড়েছে।"),
            SubtitleCue(index = 2, startMs = 3200L, endMs = 6400L, text = "ব্যবসায়ীরা শাটার নামিয়ে দোকান ও বাজার বন্ধ ঘোষণা করেছেন।")
        )
        val transitBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = transitLockdownCues,
            transitionCycle = listOf(NewsTransition.NEWS_SWEEP_WIPE, NewsTransition.IRIS_CIRCLE),
            documentaryMode = true
        )
        assertTrue(
            "Expected BG_STORY_TRANSIT_BLOCKADE or BG_STORY_MARKET_LOCKDOWN diorama",
            transitBoard.sceneClips.any {
                it.sceneThemeId == "BG_STORY_TRANSIT_BLOCKADE" || it.sceneThemeId == "BG_STORY_MARKET_LOCKDOWN"
            }
        )
        assertTrue(
            "Expected DOC_RUBBER_STAMP overlay on shutdown/negation beat",
            transitBoard.textOverlays.any { it.style == OverlayStyle.DOC_RUBBER_STAMP }
        )

        // 5. Verify multi-genre style classification across education/motivation, war/history, islamic, roast, business
        assertEquals(
            AutoContentStyle.MOTIVATIONAL,
            OfflineStoryboardEngine.detectContentStyle("শিক্ষা ও ক্যারিয়ারে সফলতা পেতে মোটিভেশন ও অনুপ্রেরণা এবং স্টার্টআপ ব্যবসা কৌশল জরুরি।")
        )
        assertEquals(
            AutoContentStyle.ISLAMIC_MORAL_STORY,
            OfflineStoryboardEngine.detectContentStyle("পাঁচ ওয়াক্ত নামাজ ও সিজদা এবং কুরআন ও হাদিসের আলোকে তওবা ও শোকরিয়া আদায় করুন।")
        )
        assertEquals(
            AutoContentStyle.ROASTING_NEWS,
            OfflineStoryboardEngine.detectContentStyle("ভণ্ডামি ও চাপাবাজি নিয়ে আজকের রোস্ট ও মুখোশ উন্মোচন কটাক্ষ।")
        )
        val eduWarCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "শিক্ষা ও মোটিভেশন নিয়ে সফলতার নতুন কৌশল ও ক্যারিয়ার গাইড।"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "১৯৭১ সালের মুক্তিযুদ্ধ ও ইতিহাসের আর্কাইভ থেকে অজানা অধ্যায়।")
        )
        val eduWarBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = eduWarCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            documentaryMode = true
        )
        assertTrue(
            "Expected explainer comic overlays (leader callout / starburst / fact chip)",
            eduWarBoard.textOverlays.any {
                it.style == OverlayStyle.DOC_LEADER_CALLOUT ||
                    it.style == OverlayStyle.DOC_STARBURST_BADGE ||
                    it.style == OverlayStyle.DOC_FACT_CHIP
            }
        )
    }

    @Test
    fun autoStudio_categories_srtExport_part51_and_newBgmLoops() {
        // 1. Verify Script -> Timed Cues -> SRT Export -> SrtParser round-trip
        val rawScript = "ক্রিকেট বিশ্বকাপ ফাইনালে শেষ বলে ছক্কা মেরে চ্যাম্পিয়ন।\nনতুন স্টার্টআপ ও অর্থনীতিতে ২৫ শতাংশ প্রবৃদ্ধি।"
        val timedCues = OfflineStoryboardEngine.parseScriptToTimedCues(rawScript, totalAudioMs = 8000L)
        assertEquals(2, timedCues.size)
        assertEquals(8000L, timedCues.last().endMs)

        val exportedSrt = OfflineStoryboardEngine.formatCuesAsSrt(timedCues)
        assertTrue(exportedSrt.contains("-->"))
        val reparsed = SrtParser.parse(exportedSrt)
        assertEquals(2, reparsed.size)
        assertEquals(timedCues[0].text, reparsed[0].text)
        assertEquals(timedCues[1].endMs, reparsed[1].endMs)

        // 2. Verify all 6 new AutoContentStyle detections + recommended BGM validity
        val genreSamples = listOf(
            "ক্রিকেট ও ফুটবল বিশ্বকাপ সেমিফাইনাল স্টেডিয়াম গোল ও উইকেট" to AutoContentStyle.SPORTS,
            "মোটিভেশন ও অনুপ্রেরণা ধরে রেখে আত্মবিশ্বাস ও অধ্যবসায় নিয়ে সাফল্য" to AutoContentStyle.MOTIVATIONAL,
            "স্টার্টআপ ব্যবসা বিনিয়োগ শেয়ার বাজার অর্থনীতি ও জিডিপি প্রবৃদ্ধি" to AutoContentStyle.BUSINESS,
            "মহাসড়কে ভয়াবহ সড়ক দুর্ঘটনায় ফায়ার সার্ভিস ও অনিয়ম ঘুষ গ্রেপ্তার" to AutoContentStyle.ACCIDENT_CRIME,
            "গাজা ও ইউক্রেন যুদ্ধবিরতি রণাঙ্গন বোমা হামলা সামরিক সংঘাত" to AutoContentStyle.WAR_CONFLICT,
            "শিক্ষামূলক পাঠদান বোর্ড পরীক্ষা স্কুল কলেজ সিলেবাস ও শিক্ষার্থী বৃত্তি" to AutoContentStyle.EDUCATION
        )
        val availableBgmIds = BgmPresetCatalog.presets.map { it.id }.toSet()
        genreSamples.forEach { (script, expectedStyle) ->
            assertEquals("Genre mismatch for '$script'", expectedStyle, OfflineStoryboardEngine.detectContentStyle(script))
            val board = OfflineStoryboardEngine.generateStoryboard(
                cues = listOf(SubtitleCue(index = 1, startMs = 0L, endMs = 3500L, text = script)),
                transitionCycle = listOf(NewsTransition.CROSSFADE),
                contentStyle = expectedStyle
            )
            assertTrue(
                "Recommended BGM '${board.recommendedBgmPresetId}' missing from BgmPresetCatalog",
                board.recommendedBgmPresetId in availableBgmIds
            )
        }

        // 3. Verify Part 51 vector shapes & registry uniqueness
        val all = StickerCatalogRegistry.allEntries
        assertEquals("Duplicate catalog IDs after Part 51", all.size, all.map { it.id }.distinct().size)
        assertTrue(StickerCatalogPart51.entries.any { it.baseKind == AnimatedStickerKind.STAT_QUADRANT_2X2 })
        assertTrue(StickerCatalogPart51.entries.any { it.baseKind == AnimatedStickerKind.CALENDAR_DATE_SPAN })
        assertTrue(StickerCatalogPart51.entries.any { it.baseKind == AnimatedStickerKind.DIPLOMACY_MULTI_FLAG })
        assertTrue(StickerCatalogPart51.entries.any { it.baseKind == AnimatedStickerKind.SHIP_GEAR_SCHOLAR })

        // 4. Verify 4 new procedural BGM loop presets generate non-silent PCM
        listOf(
            "motivation_inspire",
            "sports_stadium_drive",
            "business_corporate_pulse",
            "war_tactical_tension"
        ).forEach { id ->
            val pcm = ProceduralBgmSynth.generateLoopPcm(id)
            assertTrue("Loop $id should be non-empty", pcm.isNotEmpty())
            assertTrue("Loop $id should be non-silent", pcm.any { abs(it.toInt()) > 400 })
        }
    }

    @Test
    fun megaResourcePack50k_catalogCount_uniqueness_and_zeroMismatch() {
        val all = StickerCatalogRegistry.allEntries
        assertTrue(
            "Expected >= 130,000 total catalog entries after Parts 56..65, got ${all.size}",
            all.size >= 130_000
        )
        assertEquals("Duplicate catalog IDs detected in 130k+ catalog", all.size, all.map { it.id }.distinct().size)

        val addedCount = StickerCatalogPart56.entries.size +
            StickerCatalogPart57.entries.size +
            StickerCatalogPart58.entries.size +
            StickerCatalogPart59.entries.size +
            StickerCatalogPart60.entries.size +
            StickerCatalogPart61.entries.size +
            StickerCatalogPart62.entries.size +
            StickerCatalogPart63.entries.size +
            StickerCatalogPart64.entries.size +
            StickerCatalogPart65.entries.size
        assertTrue("Expected >= 50,000 new entries across Parts 56..65, got $addedCount", addedCount >= 50_000)

        assertTrue(
            "Expected compact compoundFallbackEntries (<= 4500), got ${StickerCatalogRegistry.compoundFallbackEntries.size}",
            StickerCatalogRegistry.compoundFallbackEntries.size <= 4_500
        )

        val offDomainRoastKinds = setOf(
            AnimatedStickerKind.ROAST_FIRE_MIC,
            AnimatedStickerKind.ROAST_MIC_SPOTLIGHT,
            AnimatedStickerKind.LAUGH_LOL_BURST,
            AnimatedStickerKind.CLOWN_EXPOSE_BADGE,
            AnimatedStickerKind.SARCASM_EYEROLL
        )
        val offDomainWarKinds = setOf(
            AnimatedStickerKind.MISSILE_ROCKET,
            AnimatedStickerKind.ARMY_TANK,
            AnimatedStickerKind.DRONE_STRIKE,
            AnimatedStickerKind.DEF_FIGHTER_JET_INTERCEPT
        )

        // 1. Body & Joints script -> medical/anatomy, zero war/roast/sports mismatch
        val bodyHits = OfflineStoryboardEngine.matchStickersForText("হাঁটুর জয়েন্ট ব্যথা ও কোমরের ডিস্ক প্রলাপ্সের চিকিৎসা")
        assertTrue("Expected body/joint hits", bodyHits.isNotEmpty())
        assertTrue(
            "Body/joint script should pick medical/anatomy, got $bodyHits",
            bodyHits.any { it == AnimatedStickerKind.STORY_BODY_JOINT_ANATOMY || it.category == StickerCategory.HEALTH_RESCUE }
        )
        assertTrue("Body script must never leak war or roast", bodyHits.none { it in offDomainWarKinds || it in offDomainRoastKinds })

        // 2. Road Accident script -> accident diorama, zero comedy/Islamic/sports mismatch
        val accHits = OfflineStoryboardEngine.matchStickersForText("ঢাকা চট্টগ্রাম মহাসড়কে বাস ট্রাক মুখোমুখি সংঘর্ষ ও দুর্ঘটনা")
        assertTrue("Expected road accident hits", accHits.isNotEmpty())
        assertTrue(
            "Road accident script should pick road crash visual, got $accHits",
            accHits.any { it == AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE || it == AnimatedStickerKind.ACCIDENT_CRASH }
        )
        assertTrue("Accident script must never leak roast/comedy", accHits.none { it in offDomainRoastKinds })

        // 3. Policy-safe Crime/Kopakupi script -> crime alert
        val crimeHits = OfflineStoryboardEngine.matchStickersForText("কোপাকুপি ও কিশোর গ্যাং হামলায় পুলিশি অভিযান ও গ্রেপ্তার")
        assertTrue("Expected crime hits", crimeHits.isNotEmpty())
        assertTrue(
            "Crime script should pick crime/police visual, got $crimeHits",
            crimeHits.any { it.category == StickerCategory.CRIME_CONFLICT || it == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT }
        )
        assertTrue("Crime script must never leak roast/comedy", crimeHits.none { it in offDomainRoastKinds })

        // 4. Airspace & War Defense script -> defense/war
        val warHits = OfflineStoryboardEngine.matchStickersForText("স্টেলথ যুদ্ধবিমান আকাশসীমা লঙ্ঘন ও এয়ার ডিফেন্স রাডার সতর্কতা")
        assertTrue("Expected defense hits", warHits.isNotEmpty())
        assertTrue(
            "Airspace script should pick defense/war visual, got $warHits",
            warHits.any { it.category == StickerCategory.DEFENSE_AVIATION_2D || it == AnimatedStickerKind.STORY_GEO_WAR_BRIEFING }
        )

        // 5. Politics & Election script -> politics/governance
        val polHits = OfflineStoryboardEngine.matchStickersForText("জাতীয় সংসদ অধিবেশন ও নির্বাচন কমিশনের তফসিল ঘোষণা")
        assertTrue("Expected politics hits", polHits.isNotEmpty())
        assertTrue(
            "Politics script should pick gov/politics visual, got $polHits",
            polHits.any { it.category == StickerCategory.GOV_CARD || it.category == StickerCategory.POLITICAL_EXPLAINER_2D }
        )
        assertTrue("Politics script must never leak road accident", polHits.none { it == AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE })

        // 6. Islamic Tahajjud script -> Islamic/Tahajjud
        val islHits = OfflineStoryboardEngine.matchStickersForText("রাত তিনটায় উঠে অজু করে জায়নামাজে তাহাজ্জুদ নামাজ ও দোয়া")
        assertTrue("Expected Islamic hits", islHits.isNotEmpty())
        assertTrue(
            "Islamic script should pick Islamic/Moral visual, got $islHits",
            islHits.any { it.category == StickerCategory.MORAL_STORY_2D || it.category == StickerCategory.ISLAMIC_CULTURE || it == AnimatedStickerKind.FACT_TAHAJJUD_MOON_NOOR }
        )
        assertTrue("Islamic script must never leak war or roast", islHits.none { it in offDomainWarKinds || it in offDomainRoastKinds })

        // 7. Education & Physics script -> education/science
        val eduHits = OfflineStoryboardEngine.matchStickersForText("বীজগণিত সমীকরণ ও নিউটনের মহাকর্ষ সূত্র ধাপে ধাপে শিখুন")
        assertTrue("Expected education hits", eduHits.isNotEmpty())
        assertTrue(
            "Education script should pick edu visual, got $eduHits",
            eduHits.any { it.category == StickerCategory.SPORTS_EDU || it == AnimatedStickerKind.STORY_EDU_EXAMPLE_STEP || it == AnimatedStickerKind.FACT_EQUATION_MULTIPLIER_BOARD }
        )
        assertTrue("Education script must never leak crime/war", eduHits.none { it in offDomainWarKinds || it == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT })

        // 8. Economy & Inflation script -> finance/economy
        val ecoHits = OfflineStoryboardEngine.matchStickersForText("বাংলাদেশ ব্যাংকের মুদ্রানীতি ও কাঁচাবাজারে খাদ্য মূল্যস্ফীতি")
        assertTrue("Expected economy hits", ecoHits.isNotEmpty())
        assertTrue(
            "Economy script should pick finance/market visual, got $ecoHits",
            ecoHits.any { it.category == StickerCategory.TECH_MONEY || it.category == StickerCategory.BUSINESS_CORP }
        )

        // 9. Jana-Ojana Mystery script -> mystery fact
        val mystHits = OfflineStoryboardEngine.matchStickersForText("মিশরের পিরামিড ও বারমুডা ট্রায়াঙ্গল রহস্য জানা অজানা তথ্য")
        assertTrue("Expected mystery hits", mystHits.isNotEmpty())
        assertTrue(
            "Mystery script should pick mystery visual, got $mystHits",
            mystHits.any { it == AnimatedStickerKind.STORY_MYSTERY_UNKNOWN_FACT }
        )

        // 10. Cricket Sports script -> sports
        val sportHits = OfflineStoryboardEngine.matchStickersForText("বাংলাদেশ ক্রিকেট বিশ্বকাপ ফাইনালে সেঞ্চুরি ও হ্যাটট্রিক")
        assertTrue("Expected sports hits", sportHits.isNotEmpty())
        assertTrue(
            "Sports script should pick sports visual, got $sportHits",
            sportHits.any { it.category == StickerCategory.SPORTS_EDU }
        )
        assertTrue("Sports script must never leak war/crime", sportHits.none { it in offDomainWarKinds || it == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT })

        // 11. Unknown gibberish text -> zero false catalog matches (only DYNAMIC_KEYWORD_CARD fallback)
        val unknownHits = OfflineStoryboardEngine.matchStickersForText("জ্লক্ষ্ণভ ড্মপৃঘ ত্ব্রণজ")
        assertTrue(
            "Gibberish should produce only DYNAMIC_KEYWORD_CARD fallback, got $unknownHits",
            unknownHits.all { it == AnimatedStickerKind.DYNAMIC_KEYWORD_CARD }
        )
    }

    @Test
    fun mega1MResourceAtlas_exactAudioSrtDurationSync_and_breakingNewsPrecision() {
        // 1. Verify 1,000,000+ addressable zero-RAM virtual resources + zero duplicate concrete IDs
        val concreteCount = StickerCatalogRegistry.allEntries.size
        val virtualTotal = StickerCatalogRegistry.virtualTotalResourceCount
        assertTrue(
            "Expected >= 100,000 concrete entries, got $concreteCount",
            concreteCount >= 100_000
        )
        assertTrue(
            "Expected >= 1,000,000 addressable virtual resources, got $virtualTotal",
            virtualTotal >= 1_000_000L
        )
        val uniqueIds = HashSet<String>(concreteCount * 2)
        val duplicates = mutableListOf<String>()
        for (entry in StickerCatalogRegistry.allEntries) {
            if (!uniqueIds.add(entry.id)) {
                duplicates.add(entry.id)
            }
        }
        assertTrue(
            "Found duplicate catalog IDs: ${duplicates.take(10)}",
            duplicates.isEmpty()
        )
        // Verify virtual ID lookup works cleanly
        val sampleBase = StickerCatalogRegistry.allEntries.first()
        val resolvedVirtual = StickerCatalogRegistry.findById("${sampleBase.id}__v4")
        assertTrue("Expected virtual variant lookup to resolve", resolvedVirtual != null)
        assertEquals("${sampleBase.id}__v4", resolvedVirtual?.id)

        // 2. Exact audio/SRT timestamp duration lock (no drift on short cues, no extra tail)
        val exactTargetMs = 17_450L
        val timedCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 650L, text = "ঢাকা-চট্টগ্রাম মহাসড়কে"),
            SubtitleCue(index = 2, startMs = 650L, endMs = 3_800L, text = "একটা মোটর সাইকেল বাস সংঘর্ষ নিহত ২"),
            SubtitleCue(index = 3, startMs = 3_800L, endMs = 7_900L, text = "ফ্যাক্টরিতে আগুন আহত ১ ও উদ্ধারকাজ"),
            SubtitleCue(index = 4, startMs = 7_900L, endMs = 12_300L, text = "হঠাৎ ইঞ্জিন সমস্যা লঞ্চ ডুবি নিখোঁজ শতাধিক"),
            SubtitleCue(index = 5, startMs = 12_300L, endMs = exactTargetMs, text = "বিমান বিধ্বস্ত ও জরুরি সতর্কতা")
        )
        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = timedCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.FLASH_WHITE),
            includeEndCard = false,
            targetTotalDurationMs = exactTargetMs
        )
        val totalSceneDur = generated.sceneClips.sumOf { it.durationMs }
        assertEquals(
            "Storyboard duration must lock strictly to uploaded audio/SRT targetDurationMs",
            exactTargetMs,
            totalSceneDur
        )
        assertTrue(
            "All stickers must end at or before exactTargetMs",
            generated.stickers.all { it.endMs <= exactTargetMs }
        )
        // Also test syncClipsToExactDuration for both extending and trimming user clips
        val shortClips = listOf(
            MediaClip(uri = "sample://1", type = ClipType.PHOTO, title = "Clip 1", durationMs = 3_000L, sourceDurationMs = 3_000L, trimEndMs = 3_000L),
            MediaClip(uri = "sample://2", type = ClipType.PHOTO, title = "Clip 2", durationMs = 4_000L, sourceDurationMs = 4_000L, trimEndMs = 4_000L)
        )
        val extended = OfflineStoryboardEngine.syncClipsToExactDuration(shortClips, 15_200L)
        assertEquals(15_200L, extended.sumOf { it.durationMs })
        val trimmed = OfflineStoryboardEngine.syncClipsToExactDuration(extended, 5_100L)
        assertEquals(5_100L, trimmed.sumOf { it.durationMs })

        // 3. Exact breaking-news compound scenario matching (zero mismatch)
        val motoBusHits = OfflineStoryboardEngine.matchStickersForText("একটা মোটর সাইকেল বাস সংঘর্ষ নিহত ২")
        assertTrue(
            "Expected STORY_VEHICLE_COLLISION_NEWS for moto-bus crash, got $motoBusHits",
            motoBusHits.any { it == AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS }
        )

        val factoryFireHits = OfflineStoryboardEngine.matchStickersForText("ফ্যাক্টরিতে আগুন আহত ১")
        assertTrue(
            "Expected STORY_FIRE_GAS_EXPLOSION for factory fire, got $factoryFireHits",
            factoryFireHits.any { it == AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION }
        )

        val gasShopHits = OfflineStoryboardEngine.matchStickersForText("গ্যাস বিস্ফোরণে দোকানে আগুন")
        assertTrue(
            "Expected STORY_FIRE_GAS_EXPLOSION for gas explosion shop fire, got $gasShopHits",
            gasShopHits.any { it == AnimatedStickerKind.STORY_FIRE_GAS_EXPLOSION }
        )

        val launchSinkHits = OfflineStoryboardEngine.matchStickersForText("হঠাৎ ইঞ্জিন সমস্যা লঞ্চ ডুবি নিখোঁজ শতাধিক")
        assertTrue(
            "Expected STORY_LAUNCH_WATER_RESCUE for launch sinking, got $launchSinkHits",
            launchSinkHits.any { it == AnimatedStickerKind.STORY_LAUNCH_WATER_RESCUE }
        )

        val planeCrashHits = OfflineStoryboardEngine.matchStickersForText("বিমান বিধ্বস্ত হয়ে জরুরি উদ্ধার অভিযান")
        assertTrue(
            "Expected STORY_AVIATION_CRASH_ALERT for plane crash, got $planeCrashHits",
            planeCrashHits.any { it == AnimatedStickerKind.STORY_AVIATION_CRASH_ALERT }
        )

        val borderFiringHits = OfflineStoryboardEngine.matchStickersForText("সীমান্তে দুই দেশের গোলাগুলি বাংলাদেশ বিএসএফ আহত")
        assertTrue(
            "Expected STORY_BORDER_CLASH_ALERT for BGB-BSF border firing, got $borderFiringHits",
            borderFiringHits.any { it == AnimatedStickerKind.STORY_BORDER_CLASH_ALERT }
        )

        val electricSnakeHits = OfflineStoryboardEngine.matchStickersForText("বিদ্যুৎ সংস্পর্শে মৃত্যু ও সাপের কামড়ে রোগী")
        assertTrue(
            "Expected STORY_HAZARD_ELECTRIC_SNAKE for electrocution/snakebite, got $electricSnakeHits",
            electricSnakeHits.any { it == AnimatedStickerKind.STORY_HAZARD_ELECTRIC_SNAKE }
        )

        val defenseHits = OfflineStoryboardEngine.matchStickersForText("প্রতিরক্ষামন্ত্রী নতুন যুদ্ধ সরঞ্জাম ও অস্ত্র সরঞ্জাম পরিদর্শন")
        assertTrue(
            "Expected defense/war visual for defense minister & weapons, got $defenseHits",
            defenseHits.any { it.category == StickerCategory.DEFENSE_AVIATION_2D || it == AnimatedStickerKind.STORY_GEO_WAR_BRIEFING || it == AnimatedStickerKind.STORY_BORDER_CLASH_ALERT }
        )

        val studentCrimeHits = OfflineStoryboardEngine.matchStickersForText("কলেজ ফাঁকি দিয়ে শিক্ষার্থী প্রতারণা ও ধর্ষণের শিকার")
        assertTrue(
            "Expected policy-safe crime legal alert for student safety incident, got $studentCrimeHits",
            studentCrimeHits.any { it == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT || it.category == StickerCategory.CRIME_CONFLICT }
        )

        val domesticMurderHits = OfflineStoryboardEngine.matchStickersForText("টাকা না দেওয়ায় বাবাকে হত্যা ও মাথায় আঘাত")
        assertTrue(
            "Expected policy-safe crime legal alert for domestic murder/head injury, got $domesticMurderHits",
            domesticMurderHits.any { it == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT || it.category == StickerCategory.CRIME_CONFLICT }
        )

        val arrestThiefHits = OfflineStoryboardEngine.matchStickersForText("আন্দোলন নেতা গ্রেফতার ও চোর চক্র আটক")
        assertTrue(
            "Expected arrest/crime visual for protest leader arrest & thief, got $arrestThiefHits",
            arrestThiefHits.any { it.category == StickerCategory.CRIME_CONFLICT || it == AnimatedStickerKind.STORY_CRIME_CLASH_ALERT || it == AnimatedStickerKind.SHIELD_DEFENSE }
        )

        // 4. Verify 195 countries + cities + infrastructure + seasons + tourism + tech + Jana-Ojana search hits
        val worldQueries = listOf(
            "আর্জেন্টিনা", "আইসল্যান্ড", "তুরস্ক", "জাপান", "ভ্যাটিকান সিটি", "ফিলিস্তিন",
            "কানাডা", "মিশর", "পদ্মা সেতু", "রেল লাইন", "ইন্টারনেট ফাইবার", "অফিস বস",
            "পর্যটন কেন্দ্র", "বর্ষা মৌসুম", "জানা অজানা"
        )
        for (q in worldQueries) {
            val found = StickerCatalogRegistry.searchEntries(StickerCatalogRegistry.allEntries, q.split(" "))
            assertTrue("Expected catalog hits for query '$q', got empty", found.isNotEmpty())
        }
    }

    @Test
    fun storyFableEngine_fourYouthsGoldStory_animalsBirdsIslamicEdu_andZeroNewsLeak() {
        // 1. Verify Parts 74..77 added substantial story, animal/bird, Islamic, and educational packs with zero duplicate IDs
        val storyExpansionCount = StickerCatalogPart74.entries.size +
            StickerCatalogPart75.entries.size +
            StickerCatalogPart76.entries.size +
            StickerCatalogPart77.entries.size
        assertTrue(
            "Expected >= 600 new compact story/animal/Islamic/edu entries in Parts 74..77, got $storyExpansionCount",
            storyExpansionCount >= 600
        )
        val allEntries = StickerCatalogRegistry.allEntries
        val uniqueIds = HashSet<String>(allEntries.size * 2)
        val duplicates = allEntries.mapNotNull { if (!uniqueIds.add(it.id)) it.id else null }
        assertTrue("Duplicate catalog IDs found after Parts 74..77: ${duplicates.take(10)}", duplicates.isEmpty())

        // 2. Full end-to-end test of the user's exact 4-youths gold moral fable
        val fourYouthsCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3_500L, text = "অনেক দিন আগের কথা। চারজন যুবক একদিন গুপ্তধনের সন্ধানে বের হলো।"),
            SubtitleCue(index = 2, startMs = 3_500L, endMs = 7_000L, text = "তাদের স্বপ্ন ছিল, প্রচুর সোনা-সম্পদের মালিক হয়ে তারা সুখে-শান্তিতে জীবন কাটাবে।"),
            SubtitleCue(index = 3, startMs = 7_000L, endMs = 11_000L, text = "অনেক পথ পাড়ি দেওয়ার পর তারা এক নির্জন জায়গায় পৌঁছে সত্যিই মূল্যবান চার টুকরো স্বর্ণের টুকরো খুঁজে পেল।"),
            SubtitleCue(index = 4, startMs = 11_000L, endMs = 14_500L, text = "চার টুকরো স্বর্ণ দেখে তাদের মনে জন্ম নিতে শুরু করল লোভ।"),
            SubtitleCue(index = 5, startMs = 14_500L, endMs = 18_000L, text = "তাদের মধ্যে একজনকে খাবার সংগ্রহ করার জন্য বাজারে পাঠানো হলো।"),
            SubtitleCue(index = 6, startMs = 18_000L, endMs = 22_000L, text = "এদিকে বাকি দুজন যুবকের মনে ভয়ংকর এক চিন্তা এলো—তাকে হত্যা করে সমস্ত সোনা শুধু তাদের হবে।"),
            SubtitleCue(index = 7, startMs = 22_000L, endMs = 26_000L, text = "অন্যদিকে বাজারে যাওয়া যুবক গোপনে খাবারের মধ্যে বিষ মিশিয়ে দিল যাতে সে একাই সব সোনা পায়।"),
            SubtitleCue(index = 8, startMs = 26_000L, endMs = 30_000L, text = "অবশেষে সে খাবার নিয়ে ফিরে এলো। পরিকল্পনা অনুযায়ী বাকি দুজন তার ওপর আক্রমণ করল।"),
            SubtitleCue(index = 9, startMs = 30_000L, endMs = 34_000L, text = "এরপর তারা নিশ্চিন্তে সেই খাবার খেতে শুরু করল, কিন্তু বিষের প্রতিক্রিয়া শুরু হলো।"),
            SubtitleCue(index = 10, startMs = 34_000L, endMs = 38_000L, text = "এভাবে চার যুবকের কেউই বেঁচে রইল না। আর সেই চার টুকরো সোনা সেখানেই পড়ে রইল, কেউই তা ভোগ করতে পারল না।"),
            SubtitleCue(index = 11, startMs = 38_000L, endMs = 42_000L, text = "গল্পের শিক্ষা: লোভ মানুষের বিবেক, বন্ধুত্ব ও বিশ্বাস সবকিছু ধ্বংস করে দেয়।")
        )
        val fullStoryText = fourYouthsCues.joinToString(" ") { it.text }
        val detectedStyle = OfflineStoryboardEngine.detectContentStyle(fullStoryText)
        assertEquals(
            "4-youths moral fable must auto-detect as STORYBOOK_2D, never ACCIDENT_CRIME or BREAKING_NEWS",
            AutoContentStyle.STORYBOOK_2D,
            detectedStyle
        )

        val storyboard = OfflineStoryboardEngine.generateStoryboard(
            cues = fourYouthsCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.DIP_BLACK),
            contentStyle = AutoContentStyle.AUTO_DETECT,
            includeEndCard = false,
            targetTotalDurationMs = 42_000L
        )
        assertEquals(AutoContentStyle.STORYBOOK_2D, storyboard.detectedStyle)
        assertEquals(42_000L, storyboard.sceneClips.sumOf { it.durationMs })

        // Verify ZERO modern newsroom/police/military/stock-chart leaks across the entire story!
        val forbiddenNewsLeaks = setOf(
            AnimatedStickerKind.STORY_CRIME_CLASH_ALERT,
            AnimatedStickerKind.SHIELD_DEFENSE,
            AnimatedStickerKind.HANDCUFFS_ARREST,
            AnimatedStickerKind.BREAKING_SIREN,
            AnimatedStickerKind.INFLATION_TAG,
            AnimatedStickerKind.ARMY_TANK,
            AnimatedStickerKind.MISSILE_ROCKET,
            AnimatedStickerKind.STORY_VEHICLE_COLLISION_NEWS,
            AnimatedStickerKind.STORY_ROAD_ACCIDENT_SCENE
        )
        val producedKinds = storyboard.stickers.map { it.kind }.toSet()
        val leaked = producedKinds.intersect(forbiddenNewsLeaks)
        assertTrue(
            "Story fable leaked modern newsroom stickers: $leaked (produced=$producedKinds)",
            leaked.isEmpty()
        )

        // Verify key animated 2D story dioramas actually appear in the generated storyboard
        val expectedStoryDioramas = listOf(
            AnimatedStickerKind.STORY_FABLE_JOURNEY_QUEST,
            AnimatedStickerKind.STORY_TREASURE_GOLD_FIND,
            AnimatedStickerKind.STORY_GREED_SHADOW_THOUGHT,
            AnimatedStickerKind.STORY_MARKET_FOOD_ERRAND,
            AnimatedStickerKind.STORY_CONSPIRACY_WHISPER_PLOT,
            AnimatedStickerKind.STORY_POISON_BOWL_BETRAYAL,
            AnimatedStickerKind.STORY_TRAGIC_END_ABANDONED_GOLD,
            AnimatedStickerKind.STORY_MORAL_LESSON_SCROLL
        )
        for (expectedKind in expectedStoryDioramas) {
            assertTrue(
                "Expected animated 2D story diorama $expectedKind in 4-youths storyboard, got $producedKinds",
                expectedKind in producedKinds
            )
        }

        // Verify animated storybook backdrops are used
        val storybookBgs = setOf(
            "BG_STORYBOOK_FOREST_DAWN",
            "BG_STORYBOOK_TWILIGHT_MYSTERY",
            "BG_STORYBOOK_VILLAGE_WARM",
            "BG_STORYBOOK_SKY_MEADOW",
            "BG_STORYBOOK_MAGIC_AURORA",
            "BG_STORYBOOK_RIVER_SUNSET"
        )
        val producedThemes = storyboard.sceneClips.map { it.sceneThemeId }.toSet()
        assertTrue(
            "Expected animated BG_STORYBOOK_* backdrops for fable story, got $producedThemes",
            producedThemes.any { it in storybookBgs }
        )

        // 3. Verify Animals, Birds, Folk Tales, Village Stories, Islamic Stories, and Educational Stories match cleanly
        val diverseStoryChecks = listOf(
            "বনের রাজা সিংহ আর চালাক শিয়াল ও খরগোশ কচ্ছপের দৌড়" to AnimatedStickerKind.STORY_FOREST_ANIMAL_FABLE,
            "তৃষ্ণার্ত কাক কলসিতে পাথর ফেলে পানি পান করল ও সোনার ডিম পাড়া হাঁস" to AnimatedStickerKind.STORY_BIRD_SKY_FABLE,
            "এক দেশের রাজা ও রানীর রাজপ্রাসাদ আর রূপকথার গল্প" to AnimatedStickerKind.STORY_KING_PALACE_FOLKTALE,
            "নদীর পাড়ে সৎ কাঠুরে ও সোনার কুঠার আর বৃদ্ধ কৃষকের লাঠির আঁটি" to AnimatedStickerKind.STORY_VILLAGE_STORY_LIFE
        )
        for ((sentence, expectedKind) in diverseStoryChecks) {
            val hits = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $hits", expectedKind in hits)
        }

        // Verify catalog search coverage for Islamic & Educational story topics from Parts 76..77
        val extraStoryQueries = listOf(
            "তৃষ্ণার্ত কাক", "সৎ কাঠুরে", "আমানতদারিতা", "বাবা-মায়ের খেদমত",
            "সৌরজগৎ", "জলচক্র", "বিজ্ঞানীর গল্প", "ভালো অভ্যাস"
        )
        for (q in extraStoryQueries) {
            val found = StickerCatalogRegistry.searchEntries(allEntries, q.split(" "))
            assertTrue("Expected catalog hits for story/Islamic/edu query '$q', got empty", found.isNotEmpty())
        }
    }

    @Test
    fun dedicatedStorybook2dCategory_500kResources_andDiverseStoryScenes() {
        // 1. Verify dedicated "গল্প" template, enum, and 500,000+ virtual story resources
        val storyTemplate = NewsTemplateCatalog.getById("storybook_2d")
        assertEquals("storybook_2d", storyTemplate.id)
        assertEquals("গল্প", storyTemplate.category)
        assertEquals("গল্প", AutoContentStyle.STORYBOOK_2D.bnLabel)

        val megaStoryCount = StickerCatalogPart78.entries.size +
            StickerCatalogPart79.entries.size +
            StickerCatalogPart80.entries.size +
            StickerCatalogPart81.entries.size
        assertTrue("Expected >= 5000 concrete entries in Parts 78..81, got $megaStoryCount", megaStoryCount >= 5_000)

        val storyCategoryEntries = StickerCatalogRegistry.entriesForCategory(StickerCategory.STORYBOOK_2D)
        assertTrue("Expected >= 5000 concrete STORYBOOK_2D entries, got ${storyCategoryEntries.size}", storyCategoryEntries.size >= 5_000)
        assertTrue(
            "Expected >= 500,000 virtual storybook resources, got ${StickerCatalogRegistry.storybookVirtualResourceCount}",
            StickerCatalogRegistry.storybookVirtualResourceCount >= 500_000L
        )
        assertTrue(
            "Expected compact compoundFallbackEntries (<= 4500), got ${StickerCatalogRegistry.compoundFallbackEntries.size}",
            StickerCatalogRegistry.compoundFallbackEntries.size <= 4_500
        )

        val sampleBase = storyCategoryEntries.first()
        val virtualResolved = StickerCatalogRegistry.findById("${sampleBase.id}__sb42")
        assertNotNull("Expected virtual __sb42 storybook entry resolution", virtualResolved)
        assertEquals("${sampleBase.id}__sb42", virtualResolved?.id)
        assertEquals(sampleBase.baseKind, virtualResolved?.baseKind)

        // 2. Verify all 8 new animated 2D story dioramas match Bengali story sentences
        val newDioramaChecks = listOf(
            "জাদুর প্রদীপ আর জাদুকরী বনের পরী রাজকন্যা" to AnimatedStickerKind.STORY_MAGIC_FOREST_FANTASY,
            "উত্তাল সমুদ্রে পালতোলা নৌকা আর মাঝির সমুদ্রযাত্রা" to AnimatedStickerKind.STORY_OCEAN_RIVER_VOYAGE,
            "রহস্যময় পুরনো জমিদার বাড়িতে ভুতুড়ে রাত ও জোনাকি" to AnimatedStickerKind.STORY_HORROR_MYSTERY_NIGHT,
            "স্নেহময়ী মা ও বাবার ভালোবাসায় অসহায় পরিবার" to AnimatedStickerKind.STORY_FAMILY_LOVE_EMOTION,
            "গ্রাম্য বিদ্যালয়ের বিজ্ঞানী বালক ও মহাকাশের স্বপ্ন" to AnimatedStickerKind.STORY_SCHOOL_SCIENCE_KID,
            "বর্ষা মৌসুমে সোনালি ধানের ফসল কাটার গল্প" to AnimatedStickerKind.STORY_FARM_HARVEST_SEASON,
            "হিমালয়ের পাহাড়ি পথ পেরিয়ে ক্যাম্পফায়ার ও অভিযান" to AnimatedStickerKind.STORY_ADVENTURE_MOUNTAIN_CAMP,
            "গোপাল ভাঁড় ও বীরবলের বুদ্ধিমত্তায় ন্যায়বিচারের রায়" to AnimatedStickerKind.STORY_WISE_COURT_JUSTICE
        )
        for ((sentence, expectedKind) in newDioramaChecks) {
            val hits = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected new story diorama $expectedKind for '$sentence', got $hits", expectedKind in hits)
        }

        // 3. End-to-end STORYBOOK_2D storyboard generation on a multi-genre Bengali story script
        val mixedStoryCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3_000L, text = "রূপকথার জাদুর বনে জাদুর প্রদীপ নিয়ে পরি ঘুরে বেড়াত"),
            SubtitleCue(index = 2, startMs = 3_000L, endMs = 6_000L, text = "সাহসী মাঝি পালতোলা নৌকায় উত্তাল সমুদ্রে যাত্রা করল"),
            SubtitleCue(index = 3, startMs = 6_000L, endMs = 9_000L, text = "অমাবস্যার রাতে পোড়ো জমিদার বাড়িতে ভুতের ছায়া দেখা গেল"),
            SubtitleCue(index = 4, startMs = 9_000L, endMs = 12_000L, text = "বীরবল ও গোপাল ভাঁড়ের বুদ্ধিতে রাজদরবারে সত্য জয় হলো"),
            SubtitleCue(index = 5, startMs = 12_000L, endMs = 15_000L, text = "মা ও বাবার ভালোবাসা ও পরিশ্রমে সোনালি ফসলের হাসি ফুটল")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = mixedStoryCues,
            transitionCycle = storyTemplate.defaultTransitionCycle,
            contentStyle = AutoContentStyle.STORYBOOK_2D,
            includeEndCard = false,
            targetTotalDurationMs = 15_000L
        )
        assertEquals(AutoContentStyle.STORYBOOK_2D, board.detectedStyle)
        assertEquals(15_000L, board.sceneClips.sumOf { it.durationMs })
        assertTrue("Expected non-empty animated story stickers", board.stickers.isNotEmpty())
        assertTrue(
            "Expected storyboard scenes to contain STORY_* animated dioramas, got ${board.stickers.map { it.kind }}",
            board.stickers.any { it.kind.category == StickerCategory.STORYBOOK_2D }
        )
    }

    @Test
    fun factNewsTacticalDioramas_exactEntityCount_andMegaCatalog82to85() {
        // 1. Verify Parts 82..85 expansion volume, zero duplicate IDs, and compact compoundFallbackEntries cap
        val tacticalNewsCount = StickerCatalogPart82.entries.size +
            StickerCatalogPart83.entries.size +
            StickerCatalogPart84.entries.size +
            StickerCatalogPart85.entries.size
        assertTrue(
            "Expected >= 5,000 concrete entries in Parts 82..85, got $tacticalNewsCount",
            tacticalNewsCount >= 5_000
        )

        val allEntries = StickerCatalogRegistry.allEntries
        val uniqueIds = HashSet<String>(allEntries.size * 2)
        val duplicates = allEntries.mapNotNull { if (!uniqueIds.add(it.id)) it.id else null }
        assertTrue("Duplicate catalog IDs found after Parts 82..85: ${duplicates.take(10)}", duplicates.isEmpty())

        assertTrue(
            "Expected compact compoundFallbackEntries (<= 4500), got ${StickerCatalogRegistry.compoundFallbackEntries.size}",
            StickerCatalogRegistry.compoundFallbackEntries.size <= 4_500
        )

        val bgThemes = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS)
            .map { it.sceneBgTheme }.toSet()
        for (expectedBg in listOf(
            "BG_NEWS_TAC_NIGHT_WATCH",
            "BG_NEWS_TAC_CRIMSON_SPOTLIGHT",
            "BG_NEWS_TAC_BD_MAP_DARK",
            "BG_NEWS_TAC_HOSPITAL_PULSE"
        )) {
            assertTrue("Expected $expectedBg in BACKGROUNDS catalog", expectedBg in bgThemes)
        }

        // 2. Verify exact spoken entityCount extraction & Bengali numeral conversion
        assertEquals(1, OfflineStoryboardEngine.extractEntityCountForBeat("একজন সদস্য আটক"))
        assertEquals(5, OfflineStoryboardEngine.extractEntityCountForBeat("৫ সদস্যের জঙ্গি দল"))
        assertEquals(10, OfflineStoryboardEngine.extractEntityCountForBeat("দশজন ডাকাত গ্রেপ্তার"))
        assertEquals(3, OfflineStoryboardEngine.extractEntityCountForBeat("৩ জন আহত হয়েছে"))
        assertEquals(20, OfflineStoryboardEngine.extractEntityCountForBeat("২০ জন সন্ত্রাসী আটক"))
        assertEquals(0, OfflineStoryboardEngine.extractEntityCountForBeat("২০২৫ সালে সীমান্তে টহল"))
        assertEquals(0, OfflineStoryboardEngine.extractEntityCountForBeat("জরুরি প্রয়োজনে ৯৯৯ এ কল করুন"))
        assertEquals("১০", OfflineStoryboardEngine.toBnNum(10))

        // 3. Verify all 14 NEWS_* animated tactical dioramas match real Bengali news sentences
        val newsChecks = listOf(
            "বাংলাদেশ বর্ডার গার্ড বিজিবি সীমান্তে কেএনএফ বাঙ্কার সংঘর্ষ" to AnimatedStickerKind.NEWS_BORDER_CLASH_BUNKER,
            "রাঙ্গামাটি বিলাইছড়ি এলাকায় ৫ সদস্যের সশস্ত্র দলের আটক" to AnimatedStickerKind.NEWS_NUMBERED_SUSPECT_LINEUP,
            "অভিযানে গুলিবিদ্ধ ল্যান্স নায়েক আহত" to AnimatedStickerKind.NEWS_WOUNDED_TARGET_HUD,
            "ম্যাপ ও মানচিত্র রুট ধরে সশস্ত্র হামলা ও পাল্টা অভিযান" to AnimatedStickerKind.NEWS_MAP_ATTACK_ROUTE,
            "সামরিক হাসপাতালে জরুরি হেলিকপ্টারে উদ্ধার ও ইভাকুয়েশন" to AnimatedStickerKind.NEWS_MAP_HELI_EVAC,
            "পাহাড়ি আস্তানায় রাডার পিন ও লোকেশন ক্লাস্টার" to AnimatedStickerKind.NEWS_RADAR_PIN_CLUSTER,
            "রাতের অন্ধকারে ওয়াচটাওয়ার সার্চলাইট ও নজরদারি ড্রোন টহল" to AnimatedStickerKind.NEWS_NIGHT_DRONE_SEARCHLIGHT,
            "দেশের সার্বভৌমত্ব ও এক ইঞ্চি মাটিও কোনো আপস হবে না" to AnimatedStickerKind.NEWS_MAP_RULER_NO_COMPROMISE,
            "জঙ্গিবাদ ও দুর্নীতির শিকড় উপড়ে ফেলা হবে" to AnimatedStickerKind.NEWS_UNDERGROUND_ROOT_UPROOT,
            "গুরুতর আহত অবস্থায় হাসপাতালে ভর্তি দ্রুত সুস্থতা কামনা" to AnimatedStickerKind.NEWS_HOSPITAL_ECG_RECOVERY,
            "অপহরণ ও জিম্মি উদ্ধার করে নিরাপদ হেফাজতে নেয়া হয়েছে" to AnimatedStickerKind.NEWS_KIDNAPPING_RESCUE_ALERT,
            "শিশু নির্যাতন প্রতিরোধ ও শিশু সুরক্ষা হেল্পলাইন সতর্কতা" to AnimatedStickerKind.NEWS_CHILD_PROTECTION_ABUSE,
            "ভেজাল খাদ্য ও খাদ্য সংকট রোধে বাজার অভিযান ও রেশন" to AnimatedStickerKind.NEWS_FOOD_CRISIS_INSPECTION,
            "রাতে ডাকাতি সন্ত্রাসী কর্মকাণ্ড খুনাখুনি ও মারামারি প্রতিরোধ" to AnimatedStickerKind.NEWS_ROBBERY_TERROR_CRIME
        )
        for ((sentence, expectedKind) in newsChecks) {
            val hits = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $hits", expectedKind in hits)
        }

        // 4. End-to-end storyboard generation with exact entityCount propagation & BG_NEWS_TAC_* backdrop selection
        val tacticalCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3_500L, text = "বান্দরবান সীমান্তে বিজিবি বাঙ্কার ঘিরে কেএনএফ সশস্ত্র গোলাগুলি"),
            SubtitleCue(index = 2, startMs = 3_500L, endMs = 7_000L, text = "অভিযানে ৫ সদস্যের সশস্ত্র দলকে চিহ্নিত করে আটক করা হয়"),
            SubtitleCue(index = 3, startMs = 7_000L, endMs = 10_500L, text = "এতে একজন ল্যান্স নায়েক গুলিবিদ্ধ হয়ে আহত হন"),
            SubtitleCue(index = 4, startMs = 10_500L, endMs = 14_000L, text = "তাকে জরুরি হেলিকপ্টারে উদ্ধার করে সামরিক হাসপাতালে ভর্তি করা হয়"),
            SubtitleCue(index = 5, startMs = 14_000L, endMs = 17_500L, text = "অপর অভিযানে দশজন ডাকাত গ্রেফতার ও সন্ত্রাসের শিকড় উপড়ে ফেলা হবে"),
            SubtitleCue(index = 6, startMs = 17_500L, endMs = 21_000L, text = "দেশের সার্বভৌমত্ব রক্ষায় এক ইঞ্চি মাটিও কোনো আপস হবে না")
        )
        val generated = OfflineStoryboardEngine.generateStoryboard(
            cues = tacticalCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.FLASH_WHITE),
            contentStyle = AutoContentStyle.AUTO_DETECT,
            includeEndCard = false,
            targetTotalDurationMs = 21_000L
        )
        assertEquals(21_000L, generated.sceneClips.sumOf { it.durationMs })
        val stickerCounts = generated.stickers.map { it.entityCount }.toSet()
        assertTrue("Expected entityCount 5 propagated to storyboard sticker, got $stickerCounts", 5 in stickerCounts)
        assertTrue("Expected entityCount 1 propagated to storyboard sticker, got $stickerCounts", 1 in stickerCounts)
        assertTrue("Expected entityCount 10 propagated to storyboard sticker, got $stickerCounts", 10 in stickerCounts)
        assertTrue(
            "Expected tactical BG_NEWS_TAC_* scene themes, got ${generated.sceneClips.map { it.sceneThemeId }}",
            generated.sceneClips.any { it.sceneThemeId.startsWith("BG_NEWS_TAC_") }
        )

        // 5. Verify STORYBOOK_2D strictly never receives NEWS_* modern tactical dioramas
        val storyBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = listOf(
                SubtitleCue(index = 1, startMs = 0L, endMs = 3_000L, text = "অনেক দিন আগের কথা এক দেশে একজন সৎ কাঠুরে বসবাস করত"),
                SubtitleCue(index = 2, startMs = 3_000L, endMs = 6_000L, text = "বনের ভেতর নদীর ধারে সে ৫ টুকরো সোনা ও জাদুর প্রদীপ খুঁজে পেল")
            ),
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.STORYBOOK_2D,
            includeEndCard = false,
            targetTotalDurationMs = 6_000L
        )
        val newsKindsInStory = storyBoard.stickers.filter { it.kind.name.startsWith("NEWS_") && it.kind != AnimatedStickerKind.NEWS_PRESENTER && it.kind != AnimatedStickerKind.NEWS_CLIPPING_3D }
        assertTrue("STORYBOOK_2D must not leak modern NEWS_* dioramas: $newsKindsInStory", newsKindsInStory.isEmpty())
    }

    @Test
    fun softRefCategories_50kResources_andHybridVisualModes() {
        // 1. Verify all 8 AutoVisualMode entries exist cleanly
        assertEquals(8, AutoVisualMode.entries.size)
        assertTrue(AutoVisualMode.VECTOR_STICKER_TEXT in AutoVisualMode.entries)
        assertTrue(AutoVisualMode.SMART_ALL_MIX in AutoVisualMode.entries)
        assertTrue(AutoVisualMode.FACT_DOC_CINEMA in AutoVisualMode.entries)
        assertTrue(AutoVisualMode.CUSTOM_ELEMENTS_ONLY in AutoVisualMode.entries)
        assertTrue(MotionCardStyle.SOFT_MATTE_STAGE in MotionCardStyle.entries)

        // 2. Verify Parts 86..89 volume (>= 5,000 concrete = 50,000+ virtual) and 4 new categories
        val softConcreteCount = StickerCatalogPart86.entries.size +
            StickerCatalogPart87.entries.size +
            StickerCatalogPart88.entries.size +
            StickerCatalogPart89.entries.size
        assertTrue("Expected >= 5,000 concrete entries in Parts 86..89 (50,000+ virtual), got $softConcreteCount", softConcreteCount >= 5_000)
        assertTrue("Expected >= 50,000 virtual entries from Parts 86..89", softConcreteCount * 10L >= 50_000L)

        for (cat in listOf(
            StickerCategory.SOFT_EXPLAINER_2D,
            StickerCategory.CIVIC_LAW_SECURITY,
            StickerCategory.WORLD_GEO_DIPLOMACY,
            StickerCategory.ECON_SOCIETY_FOOD
        )) {
            val catCount = StickerCatalogRegistry.entriesForCategory(cat).size
            assertTrue("Expected >= 1,300 entries in category $cat, got $catCount", catCount >= 1_300)
        }

        val allEntries = StickerCatalogRegistry.allEntries
        val uniqueIds = HashSet<String>(allEntries.size * 2)
        val duplicates = allEntries.mapNotNull { if (!uniqueIds.add(it.id)) it.id else null }
        assertTrue("Duplicate catalog IDs found after Parts 86..89: ${duplicates.take(10)}", duplicates.isEmpty())
        assertTrue(
            "Expected compact compoundFallbackEntries (<= 4500), got ${StickerCatalogRegistry.compoundFallbackEntries.size}",
            StickerCatalogRegistry.compoundFallbackEntries.size <= 4_500
        )

        val bgThemes = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS)
            .map { it.sceneBgTheme }.toSet()
        for (expectedBg in listOf(
            "BG_SOFT_REF_TEAL_MIST",
            "BG_SOFT_REF_CREAM_PAPER",
            "BG_SOFT_REF_SLATE_CORAL",
            "BG_SOFT_REF_OLIVE_SAGE",
            "BG_SOFT_REF_SAND_AMBER",
            "BG_SOFT_REF_NAVY_PASTEL"
        )) {
            assertTrue("Expected $expectedBg in BACKGROUNDS catalog", expectedBg in bgThemes)
        }

        // 3. Verify all 8 SOFT_* reference-style animated dioramas match Bengali explainer scripts
        val softChecks = listOf(
            "পক্ষে বিপক্ষে যুক্তিতর্ক ও নৈতিকতা বিবেচনা" to AnimatedStickerKind.SOFT_DECISION_BALANCE_CARD,
            "সামাজিক বন্ধন ও নাগরিক অধিকার নিয়ে স্বেচ্ছাসেবক দল" to AnimatedStickerKind.SOFT_SOCIETY_COMMUNITY_CIRCLE,
            "বৈশ্বিক কূটনীতি ও দ্বিপাক্ষিক চুক্তি নিয়ে আলোচনা" to AnimatedStickerKind.SOFT_DIPLOMACY_GLOBE_ARCS,
            "ঘটনাপ্রবাহ ও পর্যায়ক্রম ধরে গবেষণা ধাপ" to AnimatedStickerKind.SOFT_TIMELINE_CHAPTER_FLOW,
            "সংসার খরচ ও জীবনযাত্রার ব্যয় বৃদ্ধির বাজার দর" to AnimatedStickerKind.SOFT_ECONOMY_BASKET_TREND,
            "সুপ্রিম কোর্ট ও হাইকোর্ট মামলার চার্জশিট প্রক্রিয়া" to AnimatedStickerKind.SOFT_COURTHOUSE_VERDICT_PILLAR,
            "ডিজিটাল নিরাপত্তা ও সাইবার অপরাধ থেকে তথ্য সুরক্ষা" to AnimatedStickerKind.SOFT_TECH_SHIELD_VAULT,
            "পরিবেশ সুরক্ষা ও জলবায়ু ঝুঁকি মোকাবিলায় সবুজায়ন" to AnimatedStickerKind.SOFT_NATURE_CLIMATE_LEAF
        )
        for ((sentence, expectedKind) in softChecks) {
            val hits = OfflineStoryboardEngine.matchStickersForText(sentence)
            assertTrue("Expected $expectedKind for '$sentence', got $hits", expectedKind in hits)
        }

        // 4. End-to-end storyboard generation in VECTOR_STICKER_TEXT and SMART_ALL_MIX modes
        val hybridCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3_500L, text = "বৈশ্বিক কূটনীতি ও বাণিজ্য পথ নিয়ে নতুন দ্বিপাক্ষিক চুক্তি"),
            SubtitleCue(index = 2, startMs = 3_500L, endMs = 7_000L, text = "সংসার খরচ ও মাসিক বাজেটে মূল্যস্ফীতির প্রভাব বিশ্লেষণ"),
            SubtitleCue(index = 3, startMs = 7_000L, endMs = 10_500L, text = "ডিজিটাল নিরাপত্তা নিশ্চিত করতে ৬ সদস্যের বিশেষ দল গঠন"),
            SubtitleCue(index = 4, startMs = 10_500L, endMs = 14_000L, text = "পরিবেশ সুরক্ষা ও নদী রক্ষা নিয়ে ঘটনাপ্রবাহ ও গবেষণা ধাপ")
        )
        val vstBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = hybridCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.FLASH_WHITE),
            visualMode = AutoVisualMode.VECTOR_STICKER_TEXT,
            includeEndCard = false,
            targetTotalDurationMs = 14_000L
        )
        assertEquals(14_000L, vstBoard.sceneClips.sumOf { it.durationMs })
        assertTrue(
            "Expected SOFT_MATTE_STAGE or ELI5_CLEAN_VECTOR cards in VECTOR_STICKER_TEXT mode",
            vstBoard.stickers.any {
                it.motionCardStyle == MotionCardStyle.SOFT_MATTE_STAGE ||
                    it.motionCardStyle == MotionCardStyle.ELI5_CLEAN_VECTOR
            }
        )
        assertTrue(
            "Expected soft backdrops BG_SOFT_REF_* in VECTOR_STICKER_TEXT mode, got ${vstBoard.sceneClips.map { it.sceneThemeId }}",
            vstBoard.sceneClips.any { it.sceneThemeId.startsWith("BG_SOFT_REF_") }
        )

        val mixBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = hybridCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.SLIDE_LEFT),
            visualMode = AutoVisualMode.SMART_ALL_MIX,
            includeEndCard = false,
            targetTotalDurationMs = 14_000L
        )
        assertEquals(14_000L, mixBoard.sceneClips.sumOf { it.durationMs })
        assertTrue("Expected propagated entityCount 6 in SMART_ALL_MIX mode", mixBoard.stickers.any { it.entityCount == 6 })
        assertTrue(
            "Expected varied stickers in SMART_ALL_MIX without forcing SVG on every cue, got ${mixBoard.stickers.map { it.motionCardStyle }}",
            mixBoard.stickers.any { it.motionCardStyle != MotionCardStyle.SVG_STAGE }
        )
    }

    @Test
    fun `syncClipsToExactDuration alternates news zoom-in and zoom-out across repeated still photos`() {
        val basePhoto = MediaClip(
            uri = "drawable://img_sample_news_city",
            type = ClipType.PHOTO,
            title = "Static News Photo",
            durationMs = 3_000L,
            sourceDurationMs = 3_000L,
            trimStartMs = 0L,
            trimEndMs = 3_000L,
            motionPreset = PhotoMotionPreset.ZOOM_IN
        )
        val synced = OfflineStoryboardEngine.syncClipsToExactDuration(listOf(basePhoto), 12_000L)
        assertTrue("Expected multiple synced beats for 12s duration", synced.size >= 3)
        assertEquals(12_000L, synced.sumOf { it.durationMs })
        val motions = synced.map { it.motionPreset }.toSet()
        assertTrue("Expected ZOOM_IN and ZOOM_OUT alternating motions, got $motions", PhotoMotionPreset.ZOOM_IN in motions && PhotoMotionPreset.ZOOM_OUT in motions)
    }

    @Test
    fun `event reenactments animate collisions disasters crime and eliminate mismatched stickers`() {
        // 1. Exact Bengali collision scenarios + casualty extraction
        val busPickupSpec = EventReenactmentMatcher.matchEventForBeat(
            beatText = "বাস ও পিকআপ সংঘর্ষ, আহত ২",
            parentCueText = "বাস ও পিকআপ সংঘর্ষ, আহত ২",
            style = AutoContentStyle.BREAKING_NEWS
        )
        assertTrue("Expected COLLISION_CRASH spec for bus-pickup collision", busPickupSpec != null)
        val parsedBus = EventReenactmentCodec.decode(busPickupSpec!!)!!
        assertEquals(ReenactmentType.COLLISION_CRASH, parsedBus.type)
        assertEquals(VehicleVariant.BUS.name, parsedBus.leftActor)
        assertEquals(VehicleVariant.PICKUP.name, parsedBus.rightActor)
        assertEquals("আহত ২", parsedBus.statBadge)

        val lorryAutoSpec = EventReenactmentMatcher.matchEventForBeat(
            beatText = "ব্রাহ্মণবাড়িয়ায় লরির চাপায় অটোরিকশার ৩ যাত্রী নিহত, আহত ২ জন",
            parentCueText = "ব্রাহ্মণবাড়িয়ায় লরির চাপায় অটোরিকশার ৩ যাত্রী নিহত, আহত ২ জন",
            style = AutoContentStyle.ACCIDENT_DISASTER
        )
        val parsedLorry = EventReenactmentCodec.decode(lorryAutoSpec!!)!!
        assertEquals(ReenactmentType.COLLISION_CRASH, parsedLorry.type)
        assertEquals(VehicleVariant.TRUCK.name, parsedLorry.leftActor)
        assertEquals(VehicleVariant.AUTO_RICKSHAW.name, parsedLorry.rightActor)
        assertEquals("নিহত ৩ • আহত ২", parsedLorry.statBadge)

        // 2. All 4 news sub-category classifications
        assertEquals(
            AutoContentStyle.ACCIDENT_DISASTER,
            OfflineStoryboardEngine.detectContentStyle("মহাসড়কে বাস ও পিকআপ সংঘর্ষ, শর্টসার্কিট থেকে অগ্নিকাণ্ড ও ফায়ার সার্ভিস উদ্ধার")
        )
        assertEquals(
            AutoContentStyle.CRIME_INVESTIGATION,
            OfflineStoryboardEngine.detectContentStyle("ছুরিকাঘাত ও হাতুড়ি দিয়ে হত্যা, ময়নাতদন্ত ও পিবিআই অভিযানে গ্রেপ্তার")
        )
        assertEquals(
            AutoContentStyle.POLITICS_DIPLOMACY,
            OfflineStoryboardEngine.detectContentStyle("বিএনপি-আওয়ামী লীগ ধাওয়া-পাল্টা, ককটেল, টিয়ারশেল ও গঙ্গার পানিবণ্টন চুক্তি")
        )
        assertEquals(
            AutoContentStyle.ECONOMY_TECH,
            OfflineStoryboardEngine.detectContentStyle("সঞ্চয়পত্রের নিবন্ধন মাশুল, বিলিয়নিয়ার তালিকা ও জেমিনাই টাইটানিয়াম এআই সাইবার নিরাপত্তা")
        )

        // 3. Fire, Crime Forensics, Protest, Border/River, Air Disaster, Cyber AI, Wealth Stat reenactments
        val scenarios = listOf(
            "বাজারে শর্টসার্কিট থেকে অগ্নিকাণ্ডে ১০ দোকান পুড়ে ৫০ লাখ টাকার ক্ষতি" to ReenactmentType.FIRE_ARSON_BLAST,
            "ছুরিকাঘাত ও হাতুড়ি দিয়ে হত্যার ঘটনায় পিবিআই অভিযানে গ্রেপ্তার ১" to ReenactmentType.CRIME_FORENSICS,
            "বিক্ষোভ মিছিলে ককটেল বিস্ফোরণ ও টিয়ারশেল নিক্ষেপ" to ReenactmentType.PROTEST_CLASH,
            "শুষ্ক মৌসুমে গঙ্গার পানিবণ্টন চুক্তি ও সীমান্তে ড্রোন নজরদারি" to ReenactmentType.BORDER_RIVER_DRONE,
            "পাহাড়ে উড়োজাহাজ বিধ্বস্ত হয়ে ২৯ জন নিহত ও ১৬ জন জীবিত উদ্ধার" to ReenactmentType.AIR_WATER_DISASTER,
            "জেমিনাই টাইটানিয়াম এআই ম্যালওয়্যার ও জিরো-ডে সাইবার নিরাপত্তা বিশ্লেষণ" to ReenactmentType.CYBER_AI_SHIELD,
            "ইলন মাস্ক ও বিশ্বের শীর্ষ বিলিয়নিয়ারদের সম্পদের পরিমাণ এবং নিবন্ধন মাশুল" to ReenactmentType.WEALTH_MARKET_STAT
        )
        scenarios.forEach { (line, expectedType) ->
            val raw = EventReenactmentMatcher.matchEventForBeat(line, line, AutoContentStyle.BREAKING_NEWS)
            val decoded = raw?.let { EventReenactmentCodec.decode(it) }
            assertTrue("Expected $expectedType for '$line', got $decoded", decoded?.type == expectedType)
        }

        // 4. End-to-end storyboard: vague conversational line gets TEXT_MOTION_CUT and ZERO random forced stickers
        val cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "মহাসড়কে বাস ও পিকআপ সংঘর্ষ, আহত ২ জন"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "এই বিষয়ে স্থানীয়রা বিস্তারিত জানিয়েছেন বলে জানা গেছে")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            visualMode = AutoVisualMode.STICKER_TEXT,
            includeEndCard = false,
            targetTotalDurationMs = 6000L
        )
        assertTrue("Expected at least 2 scene clips", board.sceneClips.size >= 2)
        val firstSpec = EventReenactmentCodec.decode(board.sceneClips.first().reenactmentSpec)
        val lastSpec = EventReenactmentCodec.decode(board.sceneClips.last().reenactmentSpec)
        assertEquals(ReenactmentType.COLLISION_CRASH, firstSpec?.type)
        assertEquals(ReenactmentType.TEXT_MOTION_CUT, lastSpec?.type)
        assertTrue(
            "Expected zero forced random stickers on reenactment & TEXT_MOTION_CUT beats, got ${board.stickers}",
            board.stickers.isEmpty()
        )
    }

    @Test
    fun `fact doc cinema matches reference documentary and general news scripts with zero stickers`() {
        val singleMatches = listOf(
            "বাংলাদেশের আকাশসীমা আজ কতটা অরক্ষিত ও রাডার নজরদারির বাইরে" to FactDocSceneType.SATELLITE_MAP_RADAR,
            "মিগ-২৯ যুদ্ধবিমানের ইঞ্জিন আজ পুরনো হয়ে রানওয়েতে পড়ে আছে" to FactDocSceneType.JET_RUNWAY_XRAY_SCAN,
            "মডার্ন ফাইটার নেই, সারফেস টু এয়ার মিসাইল নেই, রাডার সিস্টেম নেই" to FactDocSceneType.QUAD_CAPABILITY_GRID,
            "১৯৭১ সালের মুক্তিযুদ্ধ আর শহীদ মিনারের রক্তের বিনিময়ে স্বাধীনতা" to FactDocSceneType.MONUMENT_FLAG_SEARCH,
            "বিদেশি কলকাঠি আর পুতুল নাচের সুতো কেটে ফেলার সময় এখন" to FactDocSceneType.BLUEPRINT_PUPPET_CUT,
            "১৯৭২ সালের ২৫ বছর মেয়াদী মৈত্রী চুক্তি ছিল অদৃশ্য শিকল" to FactDocSceneType.TREATY_DOC_SIGN_CHAIN,
            "সীমান্তের কাঁটাতারে প্রাণ হারিয়েছেন ৩৪ জন নিরীহ মানুষ" to FactDocSceneType.BARBED_WIRE_COUNT_GRID,
            "দিল্লিতে পররাষ্ট্র মন্ত্রণালয়ের ব্রিফিংয়ে নতুন কৌশল ঘোষণা" to FactDocSceneType.PODIUM_BRIEFING_BUBBLES,
            "ক্যাপিটল ও সচিবালয়ের নীতিনির্ধারণে বিদেশি প্রভাবের সুতো" to FactDocSceneType.CAPITOL_BUILDING_STRINGS,
            "পর্দার আড়ালে গোপন ষড়যন্ত্র ও নজরদারি চলছে নীরবে" to FactDocSceneType.CURTAIN_COVERT_HAND_HUD,
            "এই তিন ধাপের কৌশলগত পরিকল্পনায় প্রতিরক্ষা ব্যবস্থা বদলে যাবে" to FactDocSceneType.THREE_STEP_STRATEGY_CARDS,
            "২৫০ কিলোমিটার পাল্লার এইচকিউ-৯ এয়ার ডিফেন্স মিসাইল শত্রু বিমান ভূপাতিত করবে" to FactDocSceneType.AIR_DEFENSE_INTERCEPT_ARC,
            "ইতিহাসের সেই বিখ্যাত উক্তি—ঘাস খেয়ে হলেও পারমাণবিক শক্তি অর্জন করবো" to FactDocSceneType.QUOTE_CAUSE_METAPHOR,
            "ছোট ডেভিড কীভাবে বিশাল গোলিয়াথের বিরুদ্ধে পাহাড়ে জয়ী হয়েছিল" to FactDocSceneType.SMALL_VS_GIANT_OPERATIONS,
            "দুই পরাশক্তির মুখোমুখি সংঘাত ও কৌশলগত অ্যালার্ম বেজে উঠেছে" to FactDocSceneType.DUAL_BEAMS_CLASH_ALARM,
            "মহাসড়কে বাস ও পিকআপ মুখোমুখি সংঘর্ষে ৩ জন নিহত ও ৫ জন আহত" to FactDocSceneType.HIGHWAY_INCIDENT_DIAGRAM,
            "বাজারে ভয়াবহ অগ্নিকাণ্ড ও ফায়ার সার্ভিসের উদ্ধার অভিযান" to FactDocSceneType.FIRE_CRIME_PROTEST_DIAGRAM,
            "মুদ্রাস্ফীতি, ডলারের দাম ও শেয়ার বাজারের সূচকে বড় পরিবর্তন" to FactDocSceneType.ECONOMY_PRICE_HOSPITAL_DATA
        )
        singleMatches.forEach { (line, expectedType) ->
            val parsed = FactDocCinemaPlanner.matchSingleBeatForTest(line, line, AutoContentStyle.DEFENSE_GEO_2D)
            assertEquals("Unexpected Fact-Doc scene for '$line'", expectedType, parsed.type)
        }

        val cues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "বাংলাদেশের আকাশসীমা কি আজ সত্যিই সুরক্ষিত নাকি রাডারের বাইরে?"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "আমাদের মিগ-২৯ যুদ্ধবিমানের ইঞ্জিন পুরনো হয়ে গেছে"),
            SubtitleCue(index = 3, startMs = 6000L, endMs = 9000L, text = "১৯৭২ সালের ২৫ বছর মেয়াদী মৈত্রী চুক্তির অদৃশ্য শিকল"),
            SubtitleCue(index = 4, startMs = 9000L, endMs = 12000L, text = "সীমান্তে কাঁটাতারের কাছে নিহত ৩৪ জন সাধারণ মানুষ"),
            SubtitleCue(index = 5, startMs = 12000L, endMs = 15000L, text = "২৫০ কিলোমিটার পাল্লার এইচকিউ-৯ মিসাইল প্রতিরক্ষা"),
            SubtitleCue(index = 6, startMs = 15000L, endMs = 18000L, text = "মহাসড়কে বাস ও ট্রাকের মুখোমুখি সংঘর্ষে আহত ৪ জন")
        )
        val board = OfflineStoryboardEngine.generateStoryboard(
            cues = cues,
            transitionCycle = listOf(NewsTransition.CROSSFADE, NewsTransition.DIP_BLACK),
            documentaryMode = true,
            contentStyle = AutoContentStyle.DEFENSE_GEO_2D,
            visualMode = AutoVisualMode.FACT_DOC_CINEMA,
            includeEndCard = false,
            targetTotalDurationMs = 18000L
        )
        assertTrue("Expected zero stickers in FACT_DOC_CINEMA mode, got ${board.stickers.size}", board.stickers.isEmpty())
        assertTrue("Expected zero mid-stage text overlays in FACT_DOC_CINEMA mode", board.textOverlays.isEmpty())
        assertEquals(SubtitlePresetStyle.FACT_MINT_PILL, board.recommendedSubPreset)
        assertTrue("Expected >= 6 Fact-Doc clips", board.sceneClips.size >= 6)
        assertTrue(
            "Every Fact-Doc clip must carry an FDOC| spec",
            board.sceneClips.all { FactDocCinemaCodec.isFactDocSpec(it.reenactmentSpec) }
        )
        val decodedPairs = board.sceneClips.mapNotNull { FactDocCinemaCodec.decode(it.reenactmentSpec) }
            .map { "${it.type.name}:${it.subVariant}" }
        for (i in 1 until decodedPairs.size) {
            assertTrue(
                "Consecutive duplicate Fact-Doc scene pair at $i: ${decodedPairs[i]}",
                decodedPairs[i] != decodedPairs[i - 1]
            )
        }
    }

    @Test
    fun `bangladesh 64 districts atlas, admin news pack, cartoon stories and custom elements only mode work cleanly`() {
        // 1. Complete 64 districts & 8 divisions offline geo-database
        assertEquals(8, com.example.engine.BdDivision.entries.size)
        assertEquals(64, com.example.engine.BangladeshGeoAtlas.districts.size)
        assertEquals(64, com.example.engine.BangladeshGeoAtlas.districts.map { it.id }.toSet().size)

        val sampleDistrictChecks = listOf(
            "ঢাকা শহরের যানজট পরিস্থিতি" to "bd_dist_dhaka",
            "ব্রাহ্মণবাড়িয়া জেলায় নতুন প্রকল্প" to "bd_dist_brahmanbaria",
            "কক্সবাজার সমুদ্র সৈকতে পর্যটকের ঢল" to "bd_dist_coxsbazar",
            "সিলেট অঞ্চলে ভারী বর্ষণ" to "bd_dist_sylhet",
            "রংপুর ও পঞ্চগড় সীমান্তে সতর্কতা" to "bd_dist_rangpur",
            "চাঁপাইনবাবগঞ্জ আম বাজারে নতুন রেকর্ড" to "bd_dist_chapainawabganj",
            "খুলনা ও বরিশাল নৌরুটে লঞ্চ চলাচল" to "bd_dist_khulna",
            "ময়মনসিংহ সদর এলাকায় অভিযান" to "bd_dist_mymensingh"
        )
        sampleDistrictChecks.forEach { (text, expectedId) ->
            val match = com.example.engine.BangladeshGeoAtlas.findMentionedLocations(text)
            assertTrue("Expected district $expectedId for '$text', got $match", match?.districts?.any { it.id == expectedId } == true)
        }

        // 2. StickerCatalogPart90 registered with all 64 districts + 8 divisions + 36 BD admin/news emoji items
        val bdPack = StickerCatalogRegistry.entriesForCategory(com.example.model.StickerCategory.BD_MAP_ADMIN_NEWS)
        assertTrue("Expected >= 105 BD map & admin pack entries, got ${bdPack.size}", bdPack.size >= 105)
        assertTrue(bdPack.any { it.id == "bd_map_full_64" })
        assertTrue(bdPack.any { it.id == "bd_dist_dhaka" })
        assertTrue(bdPack.any { it.id == "bd_dist_panchagarh" })
        assertTrue(bdPack.any { it.id == "bd_news_police" })
        assertTrue(bdPack.any { it.id == "bd_news_arrest" })
        assertTrue(bdPack.any { it.id == "bd_news_dc_office" })

        // 3. All 10 new cartoon/story ReenactmentTypes match Bengali news & story beats
        val cartoonMatches = listOf(
            "পুলিশ অভিযানে ৩ আসামি গ্রেপ্তার হয়েছে" to ReenactmentType.POLICE_ARREST_CHASE,
            "রাতে রাস্তায় ছিনতাই ও ডাকাতির ঘটনায় আতঙ্ক" to ReenactmentType.ROBBERY_CRIME_ACTION,
            "হাইকোর্টে মামলার রায় ও জামিন শুনানি" to ReenactmentType.COURT_VERDICT_SCENE,
            "দুদক অভিযানে কোটি টাকার ঘুষ ও দুর্নীতি ফাঁস" to ReenactmentType.CORRUPTION_ACC_RAID_SCENE,
            "টানা বৃষ্টি ও বন্যায় প্লাবিত নিম্নাঞ্চল, চলছে উদ্ধার" to ReenactmentType.FLOOD_STORM_RESCUE_SCENE,
            "জরুরি অ্যাম্বুলেন্সে হাসপাতালে ভর্তি ও চিকিৎসাধীন" to ReenactmentType.HOSPITAL_AMBULANCE_RESCUE,
            "কাঁচাবাজারে পেঁয়াজ ও চালের দাম বেড়েছে, ক্ষুব্ধ ক্রেতারা" to ReenactmentType.MARKET_PRICE_SHOCK_SCENE,
            "সচিবালয়ে জেলা প্রশাসক ও প্রশাসনের জরুরি সংবাদ সম্মেলন" to ReenactmentType.BD_ADMIN_BRIEFING_SCENE,
            "কক্সবাজার থেকে চট্টগ্রাম পর্যন্ত বিশেষ পর্যবেক্ষণ" to ReenactmentType.BD_DISTRICT_MAP_SPOTLIGHT,
            "ঘটনাটি ঘটে গ্রামের মানুষের সামনে, ভুক্তভোগী পরিবারের অভিযোগ করেন" to ReenactmentType.SOCIAL_STORY_DIALOGUE
        )
        cartoonMatches.forEach { (line, expectedType) ->
            val raw = EventReenactmentMatcher.matchEventForBeat(line, line, AutoContentStyle.BREAKING_NEWS)
            val decoded = raw?.let { EventReenactmentCodec.decode(it) }
            assertEquals("Unexpected cartoon story match for '$line'", expectedType, decoded?.type)
        }

        // 4. CUSTOM_ELEMENTS_ONLY mode: uses ONLY user's uploaded elements at their custom defaultScale, ZERO built-in packs!
        val userAssets = listOf(
            com.example.model.CustomTaggedAsset(
                id = "dhaka_map_1",
                name = "ঢাকা ম্যাপ",
                imageUri = "file:///storage/dhaka_map.png",
                role = com.example.model.CustomAssetRole.LOGO_BADGE,
                tags = listOf("ঢাকা", "Dhaka Map"),
                defaultScale = 2.15f,
                enabled = true
            )
        )
        val customOnlyCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3000L, text = "ঢাকা শহরে আজ নতুন প্রকল্প শুরু হচ্ছে"),
            SubtitleCue(index = 2, startMs = 3000L, endMs = 6000L, text = "পুলিশ অভিযানে আসামি গ্রেপ্তার ও মহাসড়কে বাস দুর্ঘটনা")
        )
        val customBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = customOnlyCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            customAssets = userAssets,
            visualMode = AutoVisualMode.CUSTOM_ELEMENTS_ONLY,
            includeEndCard = false,
            targetTotalDurationMs = 6000L
        )
        assertTrue("Expected at least 1 matched user element", customBoard.stickers.isNotEmpty())
        assertTrue(
            "Every sticker in CUSTOM_ELEMENTS_ONLY must belong to the user's uploaded assets, got ${customBoard.stickers}",
            customBoard.stickers.all { it.customImageUri == "file:///storage/dhaka_map.png" }
        )
        assertEquals(2.15f, customBoard.stickers.first().scale, 0.01f)
        assertTrue("Expected zero built-in reenactments in CUSTOM_ELEMENTS_ONLY", customBoard.sceneClips.all { it.reenactmentSpec.isBlank() })
        assertTrue("Expected clean studio backdrop in CUSTOM_ELEMENTS_ONLY", customBoard.sceneClips.all { it.sceneThemeId == "BG_CUSTOM_CLEAN_STAGE" })
        assertTrue("Expected zero mid-screen text overlays in CUSTOM_ELEMENTS_ONLY", customBoard.textOverlays.isEmpty())
    }

    @Test
    fun scriptFootageAnalyzer_generatesTimestampedShotsKeywordsAndVaultReuse() {
        val savedVault = listOf(
            com.example.model.CustomTaggedAsset(
                id = "vault_police_1",
                name = "বাংলাদেশ পুলিশ অভিযান",
                imageUri = "file:///custom_assets/police_raid.jpg",
                role = com.example.model.CustomAssetRole.BACKGROUND_SCENE,
                tags = listOf("পুলিশ", "অভিযান", "গ্রেপ্তার", "মাদক"),
                enabled = true
            ),
            com.example.model.CustomTaggedAsset(
                id = "vault_flood_gif",
                name = "সিলেট বন্যা GIF",
                imageUri = "file:///custom_assets/flood_rescue.gif",
                role = com.example.model.CustomAssetRole.BACKGROUND_SCENE,
                tags = listOf("সিলেট", "বন্যা", "উদ্ধার"),
                enabled = true
            )
        )

        val (cues, shots) = com.example.engine.ScriptFootageAnalyzer.analyzeRawScript(
            rawText = com.example.engine.ScriptFootageAnalyzer.sampleBengaliShotListSrt,
            fileName = "news_demo.srt",
            existingVault = savedVault
        )
        assertEquals(5, cues.size)
        assertEquals(5, shots.size)

        // Exact SRT timestamps preserved
        assertEquals(0L, shots[0].startMs)
        assertEquals(4200L, shots[0].endMs)
        assertEquals(4200L, shots[1].startMs)
        assertEquals(8600L, shots[1].endMs)

        // Shot 0 (Dhaka police arrest) auto-matched from Reusable Vault + generates crisp English/Bengali search queries
        assertTrue("Expected Vault auto-match on shot 0", shots[0].isAutoMatchedFromVault)
        assertEquals("file:///custom_assets/police_raid.jpg", shots[0].assignedMediaUri)
        assertTrue(shots[0].searchQueryEn.contains("Dhaka", ignoreCase = true))
        assertTrue(shots[0].searchQueryEn.contains("police", ignoreCase = true))

        // Shot 1 (Market prices) generates bazaar/price English keyword
        assertTrue(shots[1].searchQueryEn.contains("market", ignoreCase = true) || shots[1].searchQueryEn.contains("bazaar", ignoreCase = true))
        assertFalse(shots[1].isFilled)

        // Shot 3 (Cox's Bazar cyclone) detects district + cyclone
        assertTrue(shots[3].searchQueryEn.contains("Cox", ignoreCase = true))
        assertTrue(shots[3].searchQueryEn.contains("cyclone", ignoreCase = true) || shots[3].searchQueryEn.contains("storm", ignoreCase = true))

        // Shot 4 (Sylhet flood) auto-matched to saved GIF in Vault!
        assertTrue("Expected GIF Vault auto-match on shot 4", shots[4].isAutoMatchedFromVault)
        assertTrue(shots[4].assignedIsGif)

        // Plain Bengali text without timestamps also splits cleanly into timed visual shots
        val (_, plainShots) = com.example.engine.ScriptFootageAnalyzer.analyzeRawScript(
            rawText = "বিএনপির সংবাদ সম্মেলন অনুষ্ঠিত হয়েছে। হাইকোর্টে মামলার রায় ঘোষণা করা হবে।",
            fileName = "script.txt"
        )
        assertEquals(2, plainShots.size)
        assertEquals(com.example.model.CustomAssetRole.LOGO_BADGE, plainShots[0].recommendedRole)
        assertTrue(plainShots[1].searchQueryEn.contains("Court", ignoreCase = true))

        // GIF magic bytes check
        assertTrue(com.example.engine.WebMediaDownloader.detectGifMagicBytes("GIF89a123456".toByteArray()))
        assertFalse(com.example.engine.WebMediaDownloader.detectGifMagicBytes("PNG123456".toByteArray()))
    }

    @Test
    fun documentaryAtoZ_all26Subjects_materials_backdrops_and_matching() {
        val all = StickerCatalogRegistry.allEntries
        assertEquals("Duplicate catalog IDs found after adding Documentary A-Z packs", all.size, all.map { it.id }.distinct().size)

        val docEntries = StickerCatalogRegistry.entriesForCategory(StickerCategory.DOC_A_TO_Z)
        assertTrue("Expected >= 2000 Documentary A-Z entries, got ${docEntries.size}", docEntries.size >= 2_000)

        // Verify ALL 26 letters A..Z + MAT editorial materials exist
        for (letter in 'A'..'Z') {
            val prefix = "$letter • "
            val countForLetter = docEntries.count { it.title.startsWith(prefix) }
            assertTrue("Expected Documentary entries for letter $letter, got $countForLetter", countForLetter >= 64)
        }
        val matCount = docEntries.count { it.title.startsWith("MAT • ") }
        assertTrue("Expected >= 192 Documentary editorial materials, got $matCount", matCount >= 192)

        // Verify all 12 new documentary scene backdrops exist in BACKGROUNDS
        val bgThemes = StickerCatalogRegistry.entriesForCategory(StickerCategory.BACKGROUNDS)
            .map { it.sceneBgTheme }
            .toSet()
        listOf(
            "BG_DOC_ARCHIVE_SEPIA", "BG_DOC_COSMOS_DEEP", "BG_DOC_OCEAN_SONAR",
            "BG_DOC_BLUEPRINT_TECH", "BG_DOC_CRIME_EVIDENCE", "BG_DOC_ANCIENT_PARCHMENT",
            "BG_DOC_SCIENCE_LAB", "BG_DOC_CLIMATE_EARTH", "BG_DOC_ECON_TERMINAL",
            "BG_DOC_WAR_STRATEGIC", "BG_DOC_MYSTERY_NOIR", "BG_DOC_NATURE_BIOME"
        ).forEach { expectedBg ->
            assertTrue("Missing documentary backdrop $expectedBg", expectedBg in bgThemes)
        }

        // Verify ScriptFootageAnalyzer generates documentary queries for A-Z documentary scripts
        val docScript = """
            1
            00:00:00,000 --> 00:00:04,000
            মিশরের গিজার পিরামিড ও প্রাচীন ফারাও সভ্যতার প্রত্নতত্ত্ব রহস্য।

            2
            00:00:04,000 --> 00:00:08,000
            জেমস ওয়েব টেলিস্কোপ মহাকাশে নতুন ব্ল্যাক হোল ও গ্যালাক্সি আবিষ্কার করেছে।

            3
            00:00:08,000 --> 00:00:12,000
            মারিয়ানা ট্রেঞ্চের গভীর সমুদ্রে সাবমেরিন অভিযান চালানো হয়।

            4
            00:00:12,000 --> 00:00:16,000
            কোয়ান্টাম পদার্থবিজ্ঞান ও সার্ন পার্টিকেল কোলাইডার পরীক্ষা।

            5
            00:00:16,000 --> 00:00:20,000
            সিআইএ ও কেজিবি-র ডিক্লাসিফায়েড গোপন ফাইল ও বারমুডা ট্রায়াঙ্গেল রহস্য।
        """.trimIndent()
        val (_, docShots) = com.example.engine.ScriptFootageAnalyzer.analyzeRawScript(docScript, "doc.srt")
        assertEquals(5, docShots.size)
        assertTrue(docShots[0].searchQueryEn.contains("pyramid", ignoreCase = true))
        assertTrue(docShots[1].searchQueryEn.contains("black hole", ignoreCase = true))
        assertTrue(docShots[2].searchQueryEn.contains("Mariana Trench", ignoreCase = true))
        assertTrue(docShots[3].searchQueryEn.contains("quantum", ignoreCase = true))
        assertTrue(docShots[4].searchQueryEn.contains("declassified", ignoreCase = true) || docShots[4].searchQueryEn.contains("Bermuda", ignoreCase = true))
    }

    @Test
    fun newsCatalogJson_safetyRules_substringGuards_cleanFallback_and_3NewsSrtAudit() {
        // 1. Verify data-driven assets/news_catalog.json loads cleanly with rich metadata & zero duplicate IDs
        val jsonEntries = com.example.model.NewsCatalogJsonLoader.loadCatalogEntries()
        assertTrue("Expected >= 10 curated JSON news catalog entries, got ${jsonEntries.size}", jsonEntries.size >= 10)
        assertTrue(jsonEntries.all { it.id.startsWith("json_news_") })
        assertTrue(jsonEntries.all { it.domain.isNotBlank() && it.safeForNews })
        assertTrue(jsonEntries.any { it.negativeKeywords.isNotEmpty() })

        val safetyCfg = com.example.model.NewsCatalogJsonLoader.loadSafetyConfig()
        assertTrue("Expected >= 6 Bengali substring guards", safetyCfg.substringGuards.size >= 6)
        assertTrue("Expected serious news triggers", safetyCfg.seriousNewsTriggersBn.isNotEmpty())

        val all = StickerCatalogRegistry.allEntries
        assertEquals("Duplicate catalog IDs after loading news_catalog.json", all.size, all.map { it.id }.distinct().size)

        // 2. Verify Bengali over-matched substring false-hit guards
        assertTrue(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("বাস", "স্থানীয় বাসিন্দা ও আবাসন সমস্যা"))
        assertFalse(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("বাস", "মহাসড়কে বাস দুর্ঘটনা"))
        assertTrue(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("জেল", "চট্টগ্রাম জেলায় ডিজেল সরবরাহ"))
        assertFalse(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("জেল", "আসামিকে জেল হাজতে পাঠানো হয়েছে"))
        assertTrue(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("রায়", "প্রায় নারায়ণগঞ্জ এলাকায়"))
        assertFalse(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("রায়", "আদালতের রায় ঘোষণা"))
        assertTrue(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("চীন", "প্রাচীন সভ্যতার নিদর্শন"))
        assertTrue(com.example.engine.NewsMatchSafetyEngine.isOvermatchedSubstringFalseHit("চাল", "উদ্ধার অভিযান চালানো হয়েছে"))

        // 3. Verify serious news safety gate blocks funny/spooky/storybook/DOC_A_TO_Z in Breaking News
        val dummyFunnyEntry = com.example.model.StickerCatalogEntry(
            id = "test_funny_block",
            baseKind = AnimatedStickerKind.LAUGH_LOL_BURST,
            title = "Funny Burst",
            bnTitle = "ফানি",
            category = StickerCategory.CARTOON_SPOOKY,
            keywords = listOf("নিহত"),
            mood = "funny",
            safeForNews = false
        )
        assertTrue(
            com.example.engine.NewsMatchSafetyEngine.shouldBlockEntryForNewsContext(
                entry = dummyFunnyEntry,
                beatText = "সড়ক দুর্ঘটনায় ৩ জন নিহত ও এলাকায় শোক",
                parentText = "",
                style = AutoContentStyle.BREAKING_NEWS
            )
        )
        val dummyDocKind = AnimatedStickerKind.entries.first { it.name.startsWith("DOC_AZ_") }
        val dummyDocEntry = com.example.model.StickerCatalogEntry(
            id = "test_doc_isolation",
            baseKind = dummyDocKind,
            title = "A • Pyramid",
            bnTitle = "পিরামিড",
            category = StickerCategory.DOC_A_TO_Z,
            keywords = listOf("ভবন"),
            safeForNews = true
        )
        assertTrue(
            "DOC_A_TO_Z should be isolated from Breaking News unless explicit doc topic mentioned",
            com.example.engine.NewsMatchSafetyEngine.shouldBlockEntryForNewsContext(
                entry = dummyDocEntry,
                beatText = "সচিবালয় ভবনে জরুরি বৈঠক অনুষ্ঠিত হয়েছে",
                parentText = "",
                style = AutoContentStyle.BREAKING_NEWS
            )
        )
        assertFalse(
            "DOC_A_TO_Z should remain allowed in Documentary mode",
            com.example.engine.NewsMatchSafetyEngine.shouldBlockEntryForNewsContext(
                entry = dummyDocEntry,
                beatText = "প্রাচীন ভবন ও স্থাপত্যের ইতিহাস",
                parentText = "",
                style = AutoContentStyle.DOCUMENTARY
            )
        )

        // 4. Verify completely unknown/unmatched Bengali news line uses Clean Documentary Panel with ZERO random stickers
        val unknownNewsCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3500L, text = "জ্লক্ষ্ণভ ড্মপৃঘ ত্ব্রণজ ক্ঝপ্তম")
        )
        val unknownBoard = OfflineStoryboardEngine.generateStoryboard(
            cues = unknownNewsCues,
            transitionCycle = listOf(NewsTransition.CROSSFADE),
            contentStyle = AutoContentStyle.BREAKING_NEWS,
            visualMode = AutoVisualMode.STICKER_TEXT
        )
        assertTrue("Expected zero random stickers on unmatched breaking-news line, got ${unknownBoard.stickers}", unknownBoard.stickers.isEmpty())
        assertTrue(
            "Expected Clean Documentary Panel reenactmentSpec on unmatched line",
            unknownBoard.sceneClips.first().reenactmentSpec.contains("TEXT_MOTION_CUT")
        )

        // 5. Audit 3 realistic Bengali news SRT scripts via NewsMatchSafetyEngine.auditStoryboardMatches
        val unsafeCategories = setOf("CARTOON_SPOOKY", "STORYBOOK_2D", "SOCIAL_BRANDS", "DOC_A_TO_Z")
        val politicsCourtSrt = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3500L, text = "হাইকোর্টে গুরুত্বপূর্ণ মামলার রায় ঘোষণা করা হয়েছে।"),
            SubtitleCue(index = 2, startMs = 3500L, endMs = 7000L, text = "জাতীয় সংসদে নতুন বাজেট ও নীতিমালা নিয়ে আলোচনা হয়েছে।"),
            SubtitleCue(index = 3, startMs = 7000L, endMs = 10500L, text = "সচিবালয়ে সংবাদ সম্মেলনে প্রধান উপদেষ্টা বক্তব্য দেন।")
        )
        val accidentEmergencySrt = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3500L, text = "চট্টগ্রাম জেলায় ডিজেলবাহী ট্রাক ও বাস সংঘর্ষে ৩ জন নিহত।"),
            SubtitleCue(index = 2, startMs = 3500L, endMs = 7000L, text = "ফায়ার সার্ভিস ও পুলিশ ঘটনাস্থলে উদ্ধার অভিযান চালানো হয়েছে।"),
            SubtitleCue(index = 3, startMs = 7000L, endMs = 10500L, text = "আহত যাত্রীদের জরুরি ভিত্তিতে হাসপাতালে ভর্তি করা হয়েছে।")
        )
        val economyDistrictSrt = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 3500L, text = "ঢাকা ও সিলেটের স্থানীয় বাসিন্দা কাঁচাবাজারে নিত্যপণ্যের দামে বিপাকে।"),
            SubtitleCue(index = 2, startMs = 3500L, endMs = 7000L, text = "ডলার রেট ও মূল্যস্ফীতি নিয়ন্ত্রণে বাংলাদেশ ব্যাংকের নতুন নির্দেশনা।"),
            SubtitleCue(index = 3, startMs = 7000L, endMs = 10500L, text = "কক্সবাজার উপকূলে ঘূর্ণিঝড় সতর্কতা ও আশ্রয়কেন্দ্র প্রস্তুত।")
        )
        listOf(politicsCourtSrt, accidentEmergencySrt, economyDistrictSrt).forEachIndexed { scriptIdx, cues ->
            val rows = com.example.engine.NewsMatchSafetyEngine.auditStoryboardMatches(
                cues = cues,
                style = AutoContentStyle.BREAKING_NEWS
            )
            assertTrue("Expected audit rows for news script #$scriptIdx", rows.isNotEmpty())
            val badRows = rows.filter { it.matchedCategory in unsafeCategories }
            assertTrue(
                "Unsafe/off-domain mismatch found in news script #$scriptIdx: $badRows",
                badRows.isEmpty()
            )
        }
    }

    @Test
    fun cueMerger_mergesShort1To2WordCuesIntoStableBeats_whileKeepingCuesIntact() {
        val originalCues = listOf(
            SubtitleCue(index = 1, startMs = 0L, endMs = 800L, text = "ঢাকায়"),
            SubtitleCue(index = 2, startMs = 850L, endMs = 1650L, text = "জরুরি বৈঠক"),
            SubtitleCue(index = 3, startMs = 1700L, endMs = 2600L, text = "শুরু হয়েছে"),
            SubtitleCue(index = 4, startMs = 2900L, endMs = 3700L, text = "সীমান্তে"),
            SubtitleCue(index = 5, startMs = 3800L, endMs = 4700L, text = "বিজিবি টহল"),
            SubtitleCue(index = 6, startMs = 4750L, endMs = 5700L, text = "জোরদার করা হয়েছে"),
            SubtitleCue(index = 7, startMs = 6000L, endMs = 6700L, text = "সংবাদ সম্মেলনে"),
            SubtitleCue(index = 8, startMs = 6800L, endMs = 7600L, text = "বিস্তারিত জানানো হয়")
        )
        val snapshot = originalCues.map { Triple(it.startMs, it.endMs, it.text) }

        val beats = com.example.engine.CueMerger.mergeCuesIntoBeats(
            cues = originalCues,
            minBeatMs = 2200L,
            maxBeatMs = 6500L,
            maxBridgeGapMs = 1200L
        )

        // Original word-by-word cues must remain 100% untouched
        assertEquals(snapshot, originalCues.map { Triple(it.startMs, it.endMs, it.text) })
        assertTrue("Expected short 1-2 word cues to merge into fewer beats (got ${beats.size})", beats.size in 2..3)
        beats.forEach { beat ->
            assertTrue("Beat ${beat.index} duration ${beat.durationMs}ms < 2200ms", beat.durationMs >= 2200L)
            assertTrue("Beat ${beat.index} duration ${beat.durationMs}ms > 6500ms", beat.durationMs <= 6500L)
        }
        // Every original cue is preserved inside the merged beats
        assertEquals(originalCues.size, beats.sumOf { it.cues.size })
    }

    @Test
    fun renderGuard_safeZonesNonOverlapping_factCardSuppression_and_boundedHoldZoom() {
        // 1. SafeZones9x16 (1080x1920) zero pairwise overlap across all bands
        val zones = listOf(
            com.example.engine.SafeZones9x16.topChromeZone,
            com.example.engine.SafeZones9x16.mainVisualStageZone,
            com.example.engine.SafeZones9x16.factCardZone,
            com.example.engine.SafeZones9x16.subtitleCaptionZone,
            com.example.engine.SafeZones9x16.lowerThirdZone,
            com.example.engine.SafeZones9x16.tickerZone
        )
        for (i in zones.indices) {
            for (j in i + 1 until zones.size) {
                assertFalse("SafeZones9x16 overlap between zone #$i and #$j", zones[i].overlaps(zones[j]))
            }
        }

        // 2. shouldShowFactCard returns false whenever MAP or CUSTOM is active
        assertFalse(com.example.engine.RenderGuard.shouldShowFactCard(override = com.example.model.QuickSceneOverride.MAP))
        assertFalse(com.example.engine.RenderGuard.shouldShowFactCard(override = com.example.model.QuickSceneOverride.CUSTOM))
        assertFalse(com.example.engine.RenderGuard.shouldShowFactCard(isMapVisual = true))
        assertFalse(com.example.engine.RenderGuard.shouldShowFactCard(isCustomAsset = true))
        assertFalse(com.example.engine.RenderGuard.shouldShowFactCard(reenactmentSpec = "BD_DISTRICT_MAP_SPOTLIGHT|dhaka"))
        assertFalse(com.example.engine.RenderGuard.shouldShowFactCard(factDocSpec = "SATELLITE_MAP_RADAR|RADAR"))
        assertTrue(com.example.engine.RenderGuard.shouldShowFactCard(override = com.example.model.QuickSceneOverride.STAT))

        // 3. resolveBeatWithHold bridges inter-beat gaps (<= 1200ms) & end tail with holdZoom <= 1.06x
        val beats = listOf(
            com.example.engine.VisualBeat(0, 0L, 4000L, "প্রথম দৃশ্য", emptyList()),
            com.example.engine.VisualBeat(1, 5200L, 9500L, "দ্বিতীয় দৃশ্য", emptyList())
        )
        val inBeat = com.example.engine.RenderGuard.resolveBeatWithHold(beats, 2000L)
        assertFalse(inBeat.isHolding)
        assertEquals(1.0f, inBeat.holdZoom, 0.0001f)
        assertEquals(0, inBeat.activeBeatIndex)

        val midGap = com.example.engine.RenderGuard.resolveBeatWithHold(beats, 4600L, bridgeGapMs = 1200L)
        assertTrue("Expected smooth hold during inter-beat gap", midGap.isHolding)
        assertEquals(0, midGap.activeBeatIndex)
        assertTrue("Hold zoom must stay in (1.0, 1.06], got ${midGap.holdZoom}", midGap.holdZoom > 1.0f && midGap.holdZoom <= 1.06f)

        val endTail = com.example.engine.RenderGuard.resolveBeatWithHold(beats, 13000L, bridgeGapMs = 1200L)
        assertTrue("Expected smooth hold at end-of-timeline tail (no dark frame)", endTail.isHolding)
        assertEquals(1, endTail.activeBeatIndex)
        assertTrue("Tail hold zoom must never exceed 1.06x, got ${endTail.holdZoom}", endTail.holdZoom <= 1.06f)
    }

    @Test
    fun packManifest_and_packSceneResolver_entityLock_bengaliGuard_moodGate_fallback_and_storyboardJson() {
        // 1. Pack Manifest must load >= 95 core items with style lock & asset fallback rule
        com.example.engine.PackManifestLoader.clearCache()
        val manifest = com.example.engine.PackManifestLoader.load(context = null)
        assertTrue("Expected >= 95 manifest items, got ${manifest.items.size}", manifest.items.size >= 95)
        assertTrue(manifest.forbidRealPersonCaricature)
        assertTrue(manifest.itemsOfKind(com.example.engine.PackItemKind.MAP).size >= 20)
        assertTrue(manifest.itemsOfKind(com.example.engine.PackItemKind.CUTOUT).size >= 45)
        assertTrue(manifest.itemsOfKind(com.example.engine.PackItemKind.BACKDROP).size >= 14)
        assertTrue(manifest.itemsOfKind(com.example.engine.PackItemKind.OVERLAY).size >= 14)

        val missingFallback = com.example.engine.PackManifestLoader.resolveAssetOrFallback(manifest.items.first(), context = null)
        assertTrue("Missing asset file must safely fall back to procedural Canvas drawing", missingFallback.useCanvasFallback)
        assertTrue(missingFallback.fallbackSymbol.isNotBlank())

        // 2. Bengali Anti-Substring Guard & বিভক্তি Normalization
        assertFalse(
            "\"প্রাচীন\" must NEVER substring-match \"চীন\"",
            com.example.engine.PackSceneResolver.matchesAnyTerm("প্রাচীন স্থাপত্যের ইতিহাস", listOf("চীন"))
        )
        assertFalse(
            "\"চালানো\" must NEVER substring-match \"চাল\"",
            com.example.engine.PackSceneResolver.matchesAnyTerm("উদ্ধার অভিযান চালানো হচ্ছে", listOf("চাল"))
        )
        assertTrue(
            "Bengali বিভক্তি \"ভারতের\" must normalize to \"ভারত\"",
            com.example.engine.PackSceneResolver.matchesAnyTerm("ভারতের সাথে সীমান্ত বৈঠক", listOf("ভারত"))
        )
        assertTrue(
            "Bengali বিভক্তি \"ঢাকায়\" and \"আদালতে\" must normalize cleanly",
            com.example.engine.PackSceneResolver.matchesAnyTerm("ঢাকায় আদালতে শুনানি চলছে", listOf("ঢাকা")) &&
                com.example.engine.PackSceneResolver.matchesAnyTerm("ঢাকায় আদালতে শুনানি চলছে", listOf("আদালত"))
        )
        assertTrue(
            "Bengali বিভক্তি \"পুলিশের\" must normalize to \"পুলিশ\"",
            com.example.engine.PackSceneResolver.matchesAnyTerm("পুলিশের বিশেষ অভিযান", listOf("পুলিশ"))
        )

        // 3. Layer 1 Entity/Geo Lock across consecutive paragraph beats (zero flicker)
        val geoParagraphBeats = listOf(
            com.example.engine.VisualBeat(0, 0L, 3000L, "সিলেটে ভারী বর্ষণ ও পাহাড়ি ঢল নেমেছে", emptyList()),
            com.example.engine.VisualBeat(1, 3000L, 6000L, "নদীর পানি বিপদসীমার ওপর দিয়ে প্রবাহিত হচ্ছে", emptyList()),
            com.example.engine.VisualBeat(2, 6000L, 9000L, "আশ্রয়কেন্দ্রে জরুরি সহায়তা পাঠানো হয়েছে", emptyList())
        )
        val geoResolved = com.example.engine.PackSceneResolver.resolveBeats(geoParagraphBeats, manifest)
        assertEquals(com.example.engine.PackItemKind.MAP, geoResolved[0].backgroundEntry.kind)
        assertTrue("Beat 0 should lock geo entity", geoResolved[0].isEntityLocked)
        assertEquals(
            "Beat 1 should keep Layer 1 geo map locked instead of flickering",
            geoResolved[0].backgroundEntry.id,
            geoResolved[1].backgroundEntry.id
        )
        assertTrue(geoResolved[1].isEntityLocked)

        // 4. Mood Gate blocks satire/light cutouts & playful SFX on somber/accident/court news + Custom Vault priority
        val sensitiveBeats = listOf(
            com.example.engine.VisualBeat(0, 0L, 3200L, "মহাসড়কে ভয়াবহ দুর্ঘটনায় ৩ জন নিহত, মজার কোনো বিষয় নয় মিম হাস্যরস", emptyList()),
            com.example.engine.VisualBeat(1, 3200L, 6400L, "আদালতে মামলার রায় ও শোক প্রকাশ", emptyList()),
            com.example.engine.VisualBeat(2, 6400L, 9600L, "জ্লক্ষ্ণভ ড্মপৃঘ ত্ব্রণজ ক্ঝপ্তম", emptyList())
        )
        val customVault = listOf(
            CustomTaggedAsset(
                id = "user_custom_court",
                name = "আদালত",
                imageUri = "drawable://img_sample_news_city",
                role = CustomAssetRole.LOGO_BADGE,
                tags = listOf("আদালত", "মামলা")
            )
        )
        val sensitiveResolved = com.example.engine.PackSceneResolver.resolveBeats(
            beats = sensitiveBeats,
            manifest = manifest,
            customAssets = customVault,
            strictNewsSafety = false // even if strict flag is off, Mood Gate MUST still block satire_light!
        )
        assertTrue(sensitiveResolved[0].isMoodGated)
        assertFalse("Playful SFX must be blocked on accident/death beat", sensitiveResolved[0].allowPlayfulSfx)
        assertTrue(
            "Satire cutout must be blocked on accident/death beat",
            sensitiveResolved[0].heroEntry == null || sensitiveResolved[0].heroEntry!!.safeForNews
        )
        assertEquals(
            "User Custom Vault asset must take priority on matching beat",
            "user_custom_court",
            sensitiveResolved[1].matchedCustomAsset?.id
        )
        // Beat 2 has low confidence -> Layer 3 Clean Editorial Fallback + Hold-Zoom camera preset
        assertTrue("Low-confidence beat must trigger Clean Editorial Fallback", sensitiveResolved[2].usedEditorialFallback)
        assertEquals(com.example.model.CameraPreset.HOLD_ZOOM, sensitiveResolved[2].cameraPreset)

        // 5. Caption-safe Map Layer coordinates stay strictly inside SafeZones9x16.mainVisualStageZone
        val pin = com.example.engine.SouthAsiaMapLayerPack.computeCaptionSafePin("dhaka")
        assertTrue(pin.yNorm >= com.example.engine.SafeZones9x16.mainVisualStageZone.topNorm())
        assertTrue(pin.yNorm <= com.example.engine.SafeZones9x16.mainVisualStageZone.bottomNorm())

        // 6. storyboard.json Export & Import round-trip preserves cues, 3 locked slots, camera preset & Bengali font
        val sampleProject = NewsProject(
            title = "ব্রেকিং নিউজ প্যাক টেস্ট",
            aspectRatio = AspectRatioOption.RATIO_9_16,
            headlineText = "ভারত-বাংলাদেশ সীমান্ত বৈঠক",
            tickerText = "সর্বশেষ আপডেট",
            clips = listOf(
                MediaClip(
                    uri = "",
                    type = ClipType.ANIMATED_SCENE,
                    title = "সীমান্ত ম্যাপ",
                    durationMs = 3500L,
                    sceneSlots = com.example.model.SceneSlotConfig(
                        backgroundSlotId = "map_bd_india_border",
                        heroSubjectSlotId = "cutout_border_fence_post",
                        overlaySlotId = "overlay_doc_frame_gold",
                        cameraPreset = com.example.model.CameraPreset.SPLIT_VS_COMPOSER,
                        splitLeftLabel = "বাংলাদেশ",
                        splitRightLabel = "ভারত",
                        mapRouteId = "MAP_BD_INDIA_BORDER"
                    )
                )
            ),
            subtitles = SubtitleStyleConfig(
                font = SubtitleFontOption.NOTO_SANS_BENGALI,
                cues = listOf(
                    SubtitleCue(index = 1, startMs = 0L, endMs = 1500L, text = "ভারতের সাথে"),
                    SubtitleCue(index = 2, startMs = 1500L, endMs = 3500L, text = "সীমান্ত বৈঠক")
                )
            )
        )
        val exportedJson = com.example.engine.StoryboardJsonCodec.exportStoryboardJson(sampleProject)
        val imported = com.example.engine.StoryboardJsonCodec.importStoryboardJson(exportedJson)!!
        assertEquals(sampleProject.title, imported.title)
        assertEquals(SubtitleFontOption.NOTO_SANS_BENGALI, imported.subtitleFont)
        assertEquals(2, imported.cues.size)
        assertEquals("ভারতের সাথে", imported.cues[0].text)
        assertEquals(1, imported.clips.size)
        assertEquals("map_bd_india_border", imported.clips[0].sceneSlots?.backgroundSlotId)
        assertEquals("cutout_border_fence_post", imported.clips[0].sceneSlots?.heroSubjectSlotId)
        assertEquals(com.example.model.CameraPreset.SPLIT_VS_COMPOSER, imported.clips[0].sceneSlots?.cameraPreset)
        assertEquals("বাংলাদেশ", imported.clips[0].sceneSlots?.splitLeftLabel)
    }
}





