package com.khang.toeic.core.content

import android.content.Context
import android.util.Log
import com.khang.toeic.core.database.dao.ContentDao
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/** Reads files from the bundled content folder. */
fun interface ContentSource {
    fun read(path: String): String
}

class AssetContentSource(private val context: Context) : ContentSource {
    override fun read(path: String): String =
        context.assets.open("$ASSET_DIR/$path").bufferedReader(Charsets.UTF_8).use { it.readText() }

    companion object {
        const val ASSET_DIR = "content"
    }
}

sealed interface SeedState {
    data object Idle : SeedState
    data object Running : SeedState
    data class Ready(val version: Int, val seededNow: Boolean, val warnings: List<String>) : SeedState
    data class Failed(val message: String, val errors: List<String>) : SeedState
}

/**
 * Loads bundled content into Room on first launch and whenever manifest.json has a higher
 * version than the database (spec 7.1). Progress tables are never modified.
 */
@Singleton
class ContentSeeder internal constructor(
    private val source: ContentSource,
    private val contentDao: ContentDao,
    private val loader: ContentLoader,
    private val validator: ContentValidator,
) {

    @Inject
    constructor(
        @ApplicationContext context: Context,
        contentDao: ContentDao,
    ) : this(AssetContentSource(context), contentDao, ContentLoader(), ContentValidator())

    private val mutex = Mutex()
    private val _state = MutableStateFlow<SeedState>(SeedState.Idle)
    val state: StateFlow<SeedState> = _state.asStateFlow()

    /** Seeds if needed. Safe to call repeatedly and concurrently. */
    suspend fun ensureSeeded(force: Boolean = false): SeedState = mutex.withLock {
        withContext(Dispatchers.IO) {
            _state.value = SeedState.Running
            val result = try {
                seed(force)
            } catch (e: ContentParseException) {
                Log.e(TAG, "Content parse failed", e)
                SeedState.Failed(e.message.orEmpty(), emptyList())
            }
            _state.value = result
            result
        }
    }

    private suspend fun seed(force: Boolean): SeedState {
        val bundledVersion = loader.readVersion(source::read)
        val dbVersion = contentDao.getMeta(ContentDao.KEY_CONTENT_VERSION)?.toIntOrNull() ?: 0
        if (!force && dbVersion >= bundledVersion) {
            return SeedState.Ready(dbVersion, seededNow = false, warnings = emptyList())
        }

        val bundle = loader.load(source::read)
        val report = validator.validate(bundle)
        if (!report.isValid) {
            Log.e(TAG, "Content validation failed:\n" + report.errors.joinToString("\n"))
            return SeedState.Failed(
                message = "Nội dung v${bundle.version} có ${report.errors.size} lỗi, chưa nạp vào app.",
                errors = report.errors,
            )
        }
        contentDao.replaceBundledContent(bundle.toRows(), bundle.version)
        Log.i(TAG, "Seeded content v${bundle.version} (${bundle.groups.size} groups)")
        return SeedState.Ready(bundle.version, seededNow = true, warnings = report.warnings)
    }

    private companion object {
        const val TAG = "ContentSeeder"
    }
}
