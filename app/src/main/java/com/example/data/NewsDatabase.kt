package com.example.data

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.model.AnimatedStickerItem
import com.example.model.AnimatedStickerKind
import com.example.model.CustomAssetRole
import com.example.model.CustomTaggedAsset
import com.example.model.AspectRatioOption
import com.example.model.AudioConfig
import com.example.model.AutoContentStyle
import com.example.model.AutoEditMode
import com.example.model.AutoSfxKind
import com.example.model.AutoVisualMode
import com.example.model.ClipType
import com.example.model.FitMode
import com.example.model.GradientAnimMode
import com.example.model.GradientConfig
import com.example.model.GradientPreset
import com.example.model.LayerBlendMode
import com.example.model.LayerBlurMode
import com.example.model.LogoConfig
import com.example.model.LogoPosition
import com.example.model.LowerThirdStyle
import com.example.model.MediaClip
import com.example.model.MotionCardStyle
import com.example.model.NewsFilter
import com.example.model.NewsProject
import com.example.model.NewsTransition
import com.example.model.OverlayStyle
import com.example.model.OverlayVideoItem
import com.example.model.PathAnchorPoint
import com.example.model.PhotoMotionPreset
import com.example.model.StickerMotion
import com.example.model.SubtitleAnimation
import com.example.model.SubtitleCue
import com.example.model.SubtitleFontOption
import com.example.model.SubtitleLineMode
import com.example.model.SubtitlePresetStyle
import com.example.model.SubtitleStyleConfig
import com.example.model.TextOverlayItem
import com.example.model.VectorMorphShape
import com.example.model.VectorPathPreset
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

@Entity(tableName = "news_projects")
data class NewsProjectEntity(
    @PrimaryKey val id: String,
    val title: String,
    val templateId: String,
    val payloadJson: String,
    val updatedAtMs: Long
)

@Dao
interface NewsProjectDao {
    @Query("SELECT * FROM news_projects ORDER BY updatedAtMs DESC")
    fun observeAll(): Flow<List<NewsProjectEntity>>

    @Query("SELECT * FROM news_projects WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): NewsProjectEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: NewsProjectEntity)

    @Query("DELETE FROM news_projects WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Entity(tableName = "custom_tagged_assets")
data class CustomTaggedAssetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val subtitle: String,
    val imageUri: String,
    val role: String,
    val tagsJson: String,
    val preferredMotion: String,
    val defaultScale: Float = 1.45f,
    val enabled: Boolean,
    val createdAtMs: Long
)

@Dao
interface CustomTaggedAssetDao {
    @Query("SELECT * FROM custom_tagged_assets ORDER BY createdAtMs DESC")
    fun observeAll(): Flow<List<CustomTaggedAssetEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: CustomTaggedAssetEntity)

    @Query("DELETE FROM custom_tagged_assets WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Database(
    entities = [NewsProjectEntity::class, CustomTaggedAssetEntity::class],
    version = 3,
    exportSchema = false
)
abstract class NewsCutDatabase : RoomDatabase() {
    abstract fun projectDao(): NewsProjectDao
    abstract fun customAssetDao(): CustomTaggedAssetDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `custom_tagged_assets` (
                        `id` TEXT NOT NULL,
                        `name` TEXT NOT NULL,
                        `subtitle` TEXT NOT NULL,
                        `imageUri` TEXT NOT NULL,
                        `role` TEXT NOT NULL,
                        `tagsJson` TEXT NOT NULL,
                        `preferredMotion` TEXT NOT NULL,
                        `enabled` INTEGER NOT NULL,
                        `createdAtMs` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `custom_tagged_assets` ADD COLUMN `defaultScale` REAL NOT NULL DEFAULT 1.45")
            }
        }

        @Volatile
        private var INSTANCE: NewsCutDatabase? = null

        fun getInstance(context: Context): NewsCutDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NewsCutDatabase::class.java,
                    "newscut_studio.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

class CustomTaggedAssetRepository(
    private val dao: CustomTaggedAssetDao,
    private val context: Context
) {
    private val vaultDir: File
        get() = File(context.filesDir, "custom_assets").apply { if (!exists()) mkdirs() }

    val assets: Flow<List<CustomTaggedAsset>> = dao.observeAll().map { list ->
        list.mapNotNull { entity -> runCatching { entity.toModel() }.getOrNull() }
    }

    /**
     * Copies a picked photo/logo into private app storage (downscaling huge photos to <= 1024px
     * to keep phone storage & RAM fast while preserving transparent PNGs and animated GIFs).
     */
    suspend fun importImageToVault(sourceUri: Uri): String? = withContext(Dispatchers.IO) {
        runCatching {
            val resolver = context.contentResolver
            val mime = (resolver.getType(sourceUri) ?: "").lowercase()
            val rawStr = sourceUri.toString().lowercase()

            if (mime.contains("gif") || rawStr.endsWith(".gif")) {
                val outFile = File(vaultDir, "asset_${UUID.randomUUID()}.gif")
                resolver.openInputStream(sourceUri)?.use { input ->
                    FileOutputStream(outFile).use { output -> input.copyTo(output) }
                } ?: return@withContext null
                return@withContext Uri.fromFile(outFile).toString()
            }

            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            resolver.openInputStream(sourceUri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return@withContext null

            val maxDim = 1024
            var sample = 1
            while ((bounds.outWidth / 2) / sample >= maxDim && (bounds.outHeight / 2) / sample >= maxDim) {
                sample *= 2
            }
            val decodeOpts = BitmapFactory.Options().apply {
                inSampleSize = sample
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            val decoded = resolver.openInputStream(sourceUri)?.use {
                BitmapFactory.decodeStream(it, null, decodeOpts)
            } ?: return@withContext null

            val maxSide = maxOf(decoded.width, decoded.height)
            val finalBmp = if (maxSide > maxDim) {
                val ratio = maxDim.toFloat() / maxSide.toFloat()
                val scaled = Bitmap.createScaledBitmap(
                    decoded,
                    (decoded.width * ratio).toInt().coerceAtLeast(1),
                    (decoded.height * ratio).toInt().coerceAtLeast(1),
                    true
                )
                if (scaled !== decoded) decoded.recycle()
                scaled
            } else {
                decoded
            }

            val keepAlpha = mime.contains("png") || mime.contains("webp") ||
                rawStr.endsWith(".png") || rawStr.endsWith(".webp") || finalBmp.hasAlpha()
            val outFile = File(vaultDir, "asset_${UUID.randomUUID()}.${if (keepAlpha) "png" else "jpg"}")
            FileOutputStream(outFile).use { out ->
                if (keepAlpha) {
                    finalBmp.compress(Bitmap.CompressFormat.PNG, 100, out)
                } else {
                    finalBmp.compress(Bitmap.CompressFormat.JPEG, 88, out)
                }
            }
            finalBmp.recycle()
            Uri.fromFile(outFile).toString()
        }.getOrNull()
    }

    suspend fun saveAsset(asset: CustomTaggedAsset) {
        dao.upsert(asset.toEntity())
    }

    suspend fun deleteAsset(asset: CustomTaggedAsset) {
        dao.deleteById(asset.id)
        deleteManagedFileIfOwned(asset.imageUri)
    }

    suspend fun deleteManagedFileIfOwned(imageUri: String?) = withContext(Dispatchers.IO) {
        if (imageUri.isNullOrBlank()) return@withContext
        runCatching {
            val parsed = Uri.parse(imageUri)
            if (parsed.scheme == "file" && !parsed.path.isNullOrBlank()) {
                val target = File(parsed.path!!)
                val root = vaultDir.canonicalFile
                if (target.exists() && target.canonicalFile.parentFile == root) {
                    target.delete()
                }
            }
        }
    }

    private fun CustomTaggedAsset.toEntity(): CustomTaggedAssetEntity {
        val arr = JSONArray()
        tags.forEach { arr.put(it) }
        return CustomTaggedAssetEntity(
            id = id,
            name = name,
            subtitle = subtitle,
            imageUri = imageUri,
            role = role.name,
            tagsJson = arr.toString(),
            preferredMotion = preferredMotion.name,
            defaultScale = defaultScale.coerceIn(0.35f, 3.50f),
            enabled = enabled,
            createdAtMs = createdAtMs
        )
    }

    private fun CustomTaggedAssetEntity.toModel(): CustomTaggedAsset {
        val arr = runCatching { JSONArray(tagsJson) }.getOrNull() ?: JSONArray()
        val parsedTags = ArrayList<String>(arr.length())
        for (i in 0 until arr.length()) {
            val t = arr.optString(i).trim()
            if (t.isNotEmpty()) parsedTags.add(t)
        }
        return CustomTaggedAsset(
            id = id,
            name = name,
            subtitle = subtitle,
            imageUri = imageUri,
            role = runCatching { CustomAssetRole.valueOf(role) }.getOrDefault(CustomAssetRole.LOGO_BADGE),
            tags = parsedTags,
            preferredMotion = runCatching { StickerMotion.valueOf(preferredMotion) }.getOrDefault(StickerMotion.POP_SPRING),
            defaultScale = defaultScale.coerceIn(0.35f, 3.50f),
            enabled = enabled,
            createdAtMs = createdAtMs
        )
    }
}

class NewsProjectRepository(private val dao: NewsProjectDao) {

    val projects: Flow<List<NewsProject>> = dao.observeAll().map { entities ->
        entities.mapNotNull { runCatching { decodeProject(it.payloadJson) }.getOrNull() }
    }

    suspend fun getProject(id: String): NewsProject? {
        val entity = dao.getById(id) ?: return null
        return runCatching { decodeProject(entity.payloadJson) }.getOrNull()
    }

    suspend fun saveProject(project: NewsProject) {
        val updated = project.copy(updatedAtMs = System.currentTimeMillis())
        dao.upsert(
            NewsProjectEntity(
                id = updated.id,
                title = updated.title,
                templateId = updated.templateId,
                payloadJson = encodeProject(updated),
                updatedAtMs = updated.updatedAtMs
            )
        )
    }

    suspend fun deleteProject(id: String) {
        dao.deleteById(id)
    }

    internal fun encodeProject(p: NewsProject): String {
        val root = JSONObject().apply {
            put("id", p.id)
            put("title", p.title)
            put("templateId", p.templateId)
            put("aspectRatio", p.aspectRatio.name)
            put("primaryColorHex", p.primaryColorHex)
            put("accentColorHex", p.accentColorHex)
            put("lowerThirdStyle", p.lowerThirdStyle.name)
            put("showLiveBadge", p.showLiveBadge)
            put("liveBadgeLabel", p.liveBadgeLabel)
            put("headlineText", p.headlineText)
            put("subHeadlineText", p.subHeadlineText)
            put("tickerText", p.tickerText)
            put("sourceCredit", p.sourceCredit)
            put("scriptText", p.scriptText)
            put("showLowerThird", p.showLowerThird)
            put("showTicker", p.showTicker)
            put("showProgressBar", p.showProgressBar)
            put("contentStyle", p.contentStyle.name)
            put("visualMode", p.visualMode.name)
            put("autoEditMode", p.autoEditMode.name)
            put("textMotionOnFootageEnabled", p.textMotionOnFootageEnabled)
            put("globalBackdropBlur", p.globalBackdropBlur.toDouble())
            put("backdropBlurMode", p.backdropBlurMode.name)
            put("updatedAtMs", p.updatedAtMs)

            put("clips", JSONArray().apply {
                p.clips.forEach { c ->
                    put(JSONObject().apply {
                        put("id", c.id)
                        put("uri", c.uri)
                        put("type", c.type.name)
                        put("title", c.title)
                        put("durationMs", c.durationMs)
                        put("sourceDurationMs", c.sourceDurationMs)
                        put("trimStartMs", c.trimStartMs)
                        put("trimEndMs", c.trimEndMs)
                        put("cropLeft", c.cropLeft.toDouble())
                        put("cropTop", c.cropTop.toDouble())
                        put("cropRight", c.cropRight.toDouble())
                        put("cropBottom", c.cropBottom.toDouble())
                        put("fitMode", c.fitMode.name)
                        put("motionPreset", c.motionPreset.name)
                        put("transitionOut", c.transitionOut.name)
                        put("filter", c.filter.name)
                        put("brightness", c.brightness.toDouble())
                        put("contrast", c.contrast.toDouble())
                        put("volume", c.volume.toDouble())
                        put("speed", c.speed.toDouble())
                        put("sceneThemeId", c.sceneThemeId)
                        put("backdropBlur", c.backdropBlur.toDouble())
                        put("pinnedKind", c.pinnedKind?.name ?: "")
                        put("pinnedCatalogId", c.pinnedCatalogId)
                        put("pinnedLabel", c.pinnedLabel)
                        put("pinnedMotion", c.pinnedMotion.name)
                        put("reenactmentSpec", c.reenactmentSpec)
                    })
                }
            })

            put("animatedStickers", JSONArray().apply {
                p.animatedStickers.forEach { st ->
                    put(JSONObject().apply {
                        put("id", st.id)
                        put("kind", st.kind.name)
                        put("catalogId", st.catalogId)
                        put("customGifUri", st.customGifUri ?: "")
                        put("customImageUri", st.customImageUri ?: "")
                        put("customImageIsPortrait", st.customImageIsPortrait)
                        put("label", st.label)
                        put("calloutBadge", st.calloutBadge)
                        put("cardSubtext", st.cardSubtext)
                        put("motionCardStyle", st.motionCardStyle.name)
                        put("showLabelOnVideo", st.showLabelOnVideo)
                        put("isNegated", st.isNegated)
                        put("entityCount", st.entityCount)
                        put("sfxKind", st.sfxKind.name)
                        put("startMs", st.startMs)
                        put("endMs", st.endMs)
                        put("xNorm", st.xNorm.toDouble())
                        put("yNorm", st.yNorm.toDouble())
                        put("scale", st.scale.toDouble())
                        put("motion", st.motion.name)
                        put("motionPathPreset", st.motionPathPreset.name)
                        put("orientAlongPath", st.orientAlongPath)
                        put("penPathPoints", JSONArray().apply {
                            st.penPathPoints.forEach { pt ->
                                put(JSONObject().apply {
                                    put("xNorm", pt.xNorm.toDouble())
                                    put("yNorm", pt.yNorm.toDouble())
                                })
                            }
                        })
                        put("morphFromShape", st.morphFromShape.name)
                        put("morphToShape", st.morphToShape.name)
                        put("morphSpeed", st.morphSpeed.toDouble())
                        put("gradient", encodeGradient(st.gradient))
                        put("blurRadius", st.blurRadius.toDouble())
                        put("blurMode", st.blurMode.name)
                        put("blendMode", st.blendMode.name)
                    })
                }
            })

            put("textOverlays", JSONArray().apply {
                p.textOverlays.forEach { t ->
                    put(JSONObject().apply {
                        put("id", t.id)
                        put("text", t.text)
                        put("startMs", t.startMs)
                        put("endMs", t.endMs)
                        put("xNorm", t.xNorm.toDouble())
                        put("yNorm", t.yNorm.toDouble())
                        put("scale", t.scale.toDouble())
                        put("style", t.style.name)
                        put("textColorArgb", t.textColorArgb)
                        put("gradient", encodeGradient(t.gradient))
                        put("blendMode", t.blendMode.name)
                    })
                }
            })

            put("overlayVideos", JSONArray().apply {
                p.overlayVideos.forEach { ov ->
                    put(JSONObject().apply {
                        put("id", ov.id)
                        put("uri", ov.uri)
                        put("title", ov.title)
                        put("startMs", ov.startMs)
                        put("endMs", ov.endMs)
                        put("sourceDurationMs", ov.sourceDurationMs)
                        put("xNorm", ov.xNorm.toDouble())
                        put("yNorm", ov.yNorm.toDouble())
                        put("scale", ov.scale.toDouble())
                        put("opacity", ov.opacity.toDouble())
                        put("cornerRadiusNorm", ov.cornerRadiusNorm.toDouble())
                        put("blendMode", ov.blendMode.name)
                        put("showFrameBorder", ov.showFrameBorder)
                        put("loopPlayback", ov.loopPlayback)
                    })
                }
            })

            put("audio", JSONObject().apply {
                put("voiceoverUri", p.audio.voiceoverUri ?: "")
                put("voiceoverName", p.audio.voiceoverName)
                put("voiceoverVolume", p.audio.voiceoverVolume.toDouble())
                put("voiceoverDurationMs", p.audio.voiceoverDurationMs)
                put("voiceBoost", p.audio.voiceBoost)
                put("bgmUri", p.audio.bgmUri ?: "")
                put("bgmName", p.audio.bgmName)
                put("bgmPresetId", p.audio.bgmPresetId ?: "")
                put("bgmVolume", p.audio.bgmVolume.toDouble())
                put("autoDucking", p.audio.autoDucking)
                put("sfxOnTransitions", p.audio.sfxOnTransitions)
            })

            put("logo", JSONObject().apply {
                put("enabled", p.logo.enabled)
                put("customUri", p.logo.customUri ?: "")
                put("channelTag", p.logo.channelTag)
                put("position", p.logo.position.name)
                put("sizePercent", p.logo.sizePercent.toDouble())
                put("opacity", p.logo.opacity.toDouble())
                put("animatedPulse", p.logo.animatedPulse)
            })

            put("subtitles", JSONObject().apply {
                val s = p.subtitles
                put("enabled", s.enabled)
                put("fileName", s.fileName)
                put("preset", s.preset.name)
                put("lineMode", s.lineMode.name)
                put("font", s.font.name)
                put("animation", s.animation.name)
                put("textColorArgb", s.textColorArgb)
                put("highlightColorArgb", s.highlightColorArgb)
                put("strokeColorArgb", s.strokeColorArgb)
                put("fontSizeScale", s.fontSizeScale.toDouble())
                put("yNorm", s.yNorm.toDouble())
                put("gradient", encodeGradient(s.gradient))
                put("cues", JSONArray().apply {
                    s.cues.forEach { c ->
                        put(JSONObject().apply {
                            put("id", c.id)
                            put("index", c.index)
                            put("startMs", c.startMs)
                            put("endMs", c.endMs)
                            put("text", c.text)
                        })
                    }
                })
            })
        }
        return root.toString()
    }

    internal fun decodeProject(jsonStr: String): NewsProject {
        val root = JSONObject(jsonStr)
        val clipsArr = root.optJSONArray("clips") ?: JSONArray()
        val clips = buildList {
            for (i in 0 until clipsArr.length()) {
                val o = clipsArr.getJSONObject(i)
                add(
                    MediaClip(
                        id = o.getString("id"),
                        uri = o.getString("uri"),
                        type = enumOrDefault(o.optString("type"), ClipType.PHOTO),
                        title = o.optString("title", "Clip"),
                        durationMs = o.optLong("durationMs", 4000L),
                        sourceDurationMs = o.optLong("sourceDurationMs", 4000L),
                        trimStartMs = o.optLong("trimStartMs", 0L),
                        trimEndMs = o.optLong("trimEndMs", 4000L),
                        cropLeft = o.optDouble("cropLeft", 0.0).toFloat().coerceIn(0f, 0.9f),
                        cropTop = o.optDouble("cropTop", 0.0).toFloat().coerceIn(0f, 0.9f),
                        cropRight = o.optDouble("cropRight", 1.0).toFloat().coerceIn(0.1f, 1f),
                        cropBottom = o.optDouble("cropBottom", 1.0).toFloat().coerceIn(0.1f, 1f),
                        fitMode = enumOrDefault(o.optString("fitMode"), FitMode.AUTO_FIT),
                        motionPreset = enumOrDefault(o.optString("motionPreset"), PhotoMotionPreset.ZOOM_IN),
                        transitionOut = enumOrDefault(o.optString("transitionOut"), NewsTransition.FLASH_WHITE),
                        filter = enumOrDefault(o.optString("filter"), NewsFilter.BROADCAST_CRISP),
                        brightness = o.optDouble("brightness", 0.0).toFloat(),
                        contrast = o.optDouble("contrast", 1.0).toFloat(),
                        volume = o.optDouble("volume", 0.4).toFloat(),
                        speed = o.optDouble("speed", 1.0).toFloat(),
                        sceneThemeId = o.optString("sceneThemeId", ""),
                        backdropBlur = o.optDouble("backdropBlur", 0.0).toFloat().coerceIn(0f, 1f),
                        pinnedKind = o.optString("pinnedKind").takeIf { it.isNotBlank() }?.let { kName ->
                            runCatching { AnimatedStickerKind.valueOf(kName) }.getOrNull()
                        },
                        pinnedCatalogId = o.optString("pinnedCatalogId", ""),
                        pinnedLabel = o.optString("pinnedLabel", ""),
                        pinnedMotion = enumOrDefault(o.optString("pinnedMotion"), StickerMotion.FLOAT),
                        reenactmentSpec = o.optString("reenactmentSpec", "")
                    )
                )
            }
        }

        val stickersArr = root.optJSONArray("animatedStickers") ?: JSONArray()
        val animatedStickers = buildList {
            for (i in 0 until stickersArr.length()) {
                val o = stickersArr.getJSONObject(i)
                val kind = enumOrDefault(o.optString("kind"), AnimatedStickerKind.BREAKING_SIREN)
                val ptsArr = o.optJSONArray("penPathPoints")
                val parsedPts = if (ptsArr != null) {
                    buildList {
                        for (j in 0 until ptsArr.length()) {
                            val pt = ptsArr.optJSONObject(j) ?: continue
                            add(
                                PathAnchorPoint(
                                    xNorm = pt.optDouble("xNorm", 0.5).toFloat().coerceIn(0.05f, 0.95f),
                                    yNorm = pt.optDouble("yNorm", 0.45).toFloat().coerceIn(0.08f, 0.92f)
                                )
                            )
                        }
                    }
                } else {
                    emptyList()
                }
                add(
                    AnimatedStickerItem(
                        id = o.optString("id", java.util.UUID.randomUUID().toString()),
                        kind = kind,
                        catalogId = o.optString("catalogId", ""),
                        customGifUri = o.optString("customGifUri").ifBlank { null },
                        customImageUri = o.optString("customImageUri").ifBlank { null },
                        customImageIsPortrait = o.optBoolean("customImageIsPortrait", false),
                        label = o.optString("label", kind.title),
                        calloutBadge = o.optString("calloutBadge", ""),
                        cardSubtext = o.optString("cardSubtext", ""),
                        motionCardStyle = enumOrDefault(o.optString("motionCardStyle"), MotionCardStyle.NONE),
                        showLabelOnVideo = o.optBoolean("showLabelOnVideo", true),
                        isNegated = o.optBoolean("isNegated", false),
                        entityCount = o.optInt("entityCount", 0).coerceIn(0, 30),
                        sfxKind = enumOrDefault(o.optString("sfxKind"), AutoSfxKind.AUTO),
                        startMs = o.optLong("startMs", 0L),
                        endMs = o.optLong("endMs", 4000L),
                        xNorm = o.optDouble("xNorm", 0.5).toFloat(),
                        yNorm = o.optDouble("yNorm", 0.42).toFloat(),
                        scale = o.optDouble("scale", 1.0).toFloat(),
                        motion = enumOrDefault(o.optString("motion"), kind.defaultMotion),
                        motionPathPreset = enumOrDefault(o.optString("motionPathPreset"), VectorPathPreset.NONE),
                        penPathPoints = parsedPts,
                        orientAlongPath = o.optBoolean("orientAlongPath", true),
                        morphFromShape = enumOrDefault(o.optString("morphFromShape"), VectorMorphShape.CIRCLE),
                        morphToShape = enumOrDefault(o.optString("morphToShape"), VectorMorphShape.STAR),
                        morphSpeed = o.optDouble("morphSpeed", 1.0).toFloat().coerceIn(0.25f, 4.0f),
                        gradient = decodeGradient(o.optJSONObject("gradient")),
                        blurRadius = o.optDouble("blurRadius", 0.0).toFloat().coerceIn(0f, 1f),
                        blurMode = enumOrDefault(o.optString("blurMode"), LayerBlurMode.STATIC),
                        blendMode = enumOrDefault(o.optString("blendMode"), LayerBlendMode.NORMAL)
                    )
                )
            }
        }

        val overlaysArr = root.optJSONArray("textOverlays") ?: JSONArray()
        val overlays = buildList {
            for (i in 0 until overlaysArr.length()) {
                val o = overlaysArr.getJSONObject(i)
                add(
                    TextOverlayItem(
                        id = o.getString("id"),
                        text = o.getString("text"),
                        startMs = o.optLong("startMs", 0L),
                        endMs = o.optLong("endMs", 5000L),
                        xNorm = o.optDouble("xNorm", 0.5).toFloat(),
                        yNorm = o.optDouble("yNorm", 0.28).toFloat(),
                        scale = o.optDouble("scale", 1.0).toFloat(),
                        style = enumOrDefault(o.optString("style"), OverlayStyle.RED_PILL),
                        textColorArgb = o.optLong("textColorArgb", 0xFFFFFFFFL),
                        gradient = decodeGradient(o.optJSONObject("gradient")),
                        blendMode = enumOrDefault(o.optString("blendMode"), LayerBlendMode.NORMAL)
                    )
                )
            }
        }

        val overlayVideosArr = root.optJSONArray("overlayVideos") ?: JSONArray()
        val overlayVideos = buildList {
            for (i in 0 until overlayVideosArr.length()) {
                val o = overlayVideosArr.getJSONObject(i)
                val uriStr = o.optString("uri", "")
                if (uriStr.isBlank()) continue
                add(
                    OverlayVideoItem(
                        id = o.optString("id", UUID.randomUUID().toString()),
                        uri = uriStr,
                        title = o.optString("title", "Overlay Video"),
                        startMs = o.optLong("startMs", 0L),
                        endMs = o.optLong("endMs", 10_000L),
                        sourceDurationMs = o.optLong("sourceDurationMs", 5_000L).coerceAtLeast(500L),
                        xNorm = o.optDouble("xNorm", 0.50).toFloat().coerceIn(0.05f, 0.95f),
                        yNorm = o.optDouble("yNorm", 0.36).toFloat().coerceIn(0.08f, 0.92f),
                        scale = o.optDouble("scale", 0.58).toFloat().coerceIn(0.18f, 1.0f),
                        opacity = o.optDouble("opacity", 0.96).toFloat().coerceIn(0.10f, 1.0f),
                        cornerRadiusNorm = o.optDouble("cornerRadiusNorm", 0.06).toFloat().coerceIn(0f, 0.25f),
                        blendMode = enumOrDefault(o.optString("blendMode"), LayerBlendMode.NORMAL),
                        showFrameBorder = o.optBoolean("showFrameBorder", true),
                        loopPlayback = o.optBoolean("loopPlayback", true)
                    )
                )
            }
        }

        val audioObj = root.optJSONObject("audio") ?: JSONObject()
        val audio = AudioConfig(
            voiceoverUri = audioObj.optString("voiceoverUri").ifBlank { null },
            voiceoverName = audioObj.optString("voiceoverName", ""),
            voiceoverVolume = audioObj.optDouble("voiceoverVolume", 1.0).toFloat(),
            voiceoverDurationMs = audioObj.optLong("voiceoverDurationMs", 0L),
            voiceBoost = audioObj.optBoolean("voiceBoost", true),
            bgmUri = audioObj.optString("bgmUri").ifBlank { null },
            bgmName = audioObj.optString("bgmName", ""),
            bgmPresetId = audioObj.optString("bgmPresetId").ifBlank { null },
            bgmVolume = audioObj.optDouble("bgmVolume", 0.28).toFloat(),
            autoDucking = audioObj.optBoolean("autoDucking", true),
            sfxOnTransitions = audioObj.optBoolean("sfxOnTransitions", true)
        )

        val logoObj = root.optJSONObject("logo") ?: JSONObject()
        val logo = LogoConfig(
            enabled = logoObj.optBoolean("enabled", true),
            customUri = logoObj.optString("customUri").ifBlank { null },
            channelTag = logoObj.optString("channelTag", ""),
            position = enumOrDefault(logoObj.optString("position"), LogoPosition.TOP_RIGHT),
            sizePercent = logoObj.optDouble("sizePercent", 0.13).toFloat(),
            opacity = logoObj.optDouble("opacity", 0.92).toFloat(),
            animatedPulse = logoObj.optBoolean("animatedPulse", true)
        )

        val subObj = root.optJSONObject("subtitles")
        val subtitles = if (subObj != null) {
            val cuesArr = subObj.optJSONArray("cues") ?: JSONArray()
            val cues = buildList {
                for (i in 0 until cuesArr.length()) {
                    val c = cuesArr.getJSONObject(i)
                    add(
                        SubtitleCue(
                            id = c.optString("id", java.util.UUID.randomUUID().toString()),
                            index = c.optInt("index", i + 1),
                            startMs = c.optLong("startMs", 0L),
                            endMs = c.optLong("endMs", 2000L),
                            text = c.optString("text", "")
                        )
                    )
                }
            }
            SubtitleStyleConfig(
                enabled = subObj.optBoolean("enabled", true),
                fileName = subObj.optString("fileName", ""),
                preset = enumOrDefault(subObj.optString("preset"), SubtitlePresetStyle.HIGHLIGHTER_PEN),
                lineMode = enumOrDefault(subObj.optString("lineMode"), SubtitleLineMode.MULTILINE),
                font = enumOrDefault(subObj.optString("font"), SubtitleFontOption.HIND_SILIGURI),
                animation = enumOrDefault(subObj.optString("animation"), SubtitleAnimation.POP_IN),
                textColorArgb = subObj.optLong("textColorArgb", 0xFFFFFFFFL),
                highlightColorArgb = subObj.optLong("highlightColorArgb", 0xFFB81D9EL),
                strokeColorArgb = subObj.optLong("strokeColorArgb", 0xFF0A0D14L),
                fontSizeScale = subObj.optDouble("fontSizeScale", 1.0).toFloat(),
                yNorm = subObj.optDouble("yNorm", 0.67).toFloat(),
                cues = cues,
                gradient = decodeGradient(subObj.optJSONObject("gradient"))
            )
        } else {
            SubtitleStyleConfig()
        }

        return NewsProject(
            id = root.getString("id"),
            title = root.optString("title", "News Project"),
            templateId = root.optString("templateId", "breaking_24"),
            aspectRatio = enumOrDefault(root.optString("aspectRatio"), AspectRatioOption.RATIO_16_9),
            primaryColorHex = root.optLong("primaryColorHex", 0xFFE11D48L),
            accentColorHex = root.optLong("accentColorHex", 0xFFF59E0BL),
            lowerThirdStyle = enumOrDefault(root.optString("lowerThirdStyle"), LowerThirdStyle.BREAKING_BAR),
            showLiveBadge = root.optBoolean("showLiveBadge", true),
            liveBadgeLabel = root.optString("liveBadgeLabel", "BREAKING"),
            headlineText = root.optString("headlineText", "BREAKING NEWS"),
            subHeadlineText = root.optString("subHeadlineText", ""),
            tickerText = root.optString("tickerText", ""),
            sourceCredit = root.optString("sourceCredit", ""),
            scriptText = root.optString("scriptText", ""),
            showLowerThird = root.optBoolean("showLowerThird", true),
            showTicker = root.optBoolean("showTicker", true),
            showProgressBar = root.optBoolean("showProgressBar", false),
            contentStyle = enumOrDefault(root.optString("contentStyle"), AutoContentStyle.AUTO_DETECT),
            visualMode = enumOrDefault(root.optString("visualMode"), AutoVisualMode.STICKER_TEXT),
            autoEditMode = enumOrDefault(root.optString("autoEditMode"), AutoEditMode.NEWS_STANDARD),
            textMotionOnFootageEnabled = root.optBoolean("textMotionOnFootageEnabled", false),
            clips = clips,
            textOverlays = overlays,
            animatedStickers = animatedStickers,
            overlayVideos = overlayVideos,
            subtitles = subtitles,
            audio = audio,
            logo = logo,
            globalBackdropBlur = root.optDouble("globalBackdropBlur", 0.0).toFloat().coerceIn(0f, 1f),
            backdropBlurMode = enumOrDefault(root.optString("backdropBlurMode"), LayerBlurMode.STATIC),
            updatedAtMs = root.optLong("updatedAtMs", System.currentTimeMillis())
        )
    }

    private fun encodeGradient(g: GradientConfig): JSONObject = JSONObject().apply {
        put("preset", g.preset.name)
        put("animMode", g.animMode.name)
        put("speed", g.speed.toDouble())
        put("angleDeg", g.angleDeg.toDouble())
        put("applyToFill", g.applyToFill)
        put("applyToStroke", g.applyToStroke)
        put("applyToText", g.applyToText)
    }

    private fun decodeGradient(obj: JSONObject?): GradientConfig {
        if (obj == null) return GradientConfig()
        return GradientConfig(
            preset = enumOrDefault(obj.optString("preset"), GradientPreset.NONE),
            animMode = enumOrDefault(obj.optString("animMode"), GradientAnimMode.FLOW_SLIDE),
            speed = obj.optDouble("speed", 1.0).toFloat().coerceIn(0.2f, 4.0f),
            angleDeg = obj.optDouble("angleDeg", 35.0).toFloat(),
            applyToFill = obj.optBoolean("applyToFill", true),
            applyToStroke = obj.optBoolean("applyToStroke", false),
            applyToText = obj.optBoolean("applyToText", true)
        )
    }

    private inline fun <reified T : Enum<T>> enumOrDefault(value: String?, default: T): T {
        if (value.isNullOrBlank()) return default
        return runCatching { enumValueOf<T>(value) }.getOrDefault(default)
    }
}
