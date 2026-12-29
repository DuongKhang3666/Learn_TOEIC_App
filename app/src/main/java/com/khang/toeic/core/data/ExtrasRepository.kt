package com.khang.toeic.core.data

import android.content.Context
import com.khang.toeic.core.content.ContentFiles
import com.khang.toeic.core.model.Confusable
import com.khang.toeic.core.model.ErrorSentence
import com.khang.toeic.core.model.GuideSection
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Confusable words, find-the-error sentences and the guide (json files in assets/content, or the same
 * file from an imported pack). Small files, parsed once and kept in memory.
 */
@Singleton
class ExtrasRepository internal constructor(private val read: (String) -> String?) {

    @Inject
    constructor(@ApplicationContext context: Context) : this({ name ->
        File(ContentFiles.root(context), name).takeIf { it.isFile }?.readText()
            ?: runCatching { context.assets.open("content/$name").bufferedReader().use { it.readText() } }.getOrNull()
    })

    private val json = Json { ignoreUnknownKeys = true }
    private val mutex = Mutex()
    private var confusables: List<Confusable>? = null
    private var errors: List<ErrorSentence>? = null
    private var guide: List<GuideSection>? = null

    suspend fun confusables(): List<Confusable> = mutex.withLock {
        confusables ?: load<List<Confusable>>(CONFUSABLES).also { confusables = it }
    }

    suspend fun errors(): List<ErrorSentence> = mutex.withLock {
        errors ?: load<List<ErrorSentence>>(ERRORS).also { errors = it }
    }

    /** Guide sections, without blocks meant for the web version only. */
    suspend fun guide(): List<GuideSection> = mutex.withLock {
        guide ?: load<List<GuideSection>>(GUIDE)
            .map { s -> s.copy(blocks = s.blocks.filter { it.only != "web" }) }
            .also { guide = it }
    }

    suspend fun confusable(id: String): Confusable? = confusables().firstOrNull { it.id == id }

    /** Groups that contain [word] (case-insensitive), for the "Dễ nhầm với…" line of a word. */
    suspend fun confusablesFor(word: String): List<Confusable> {
        val w = word.trim().lowercase()
        return confusables().filter { g -> g.words.any { it.lowercase() == w } }
    }

    private suspend inline fun <reified T> load(name: String): T = withContext(Dispatchers.IO) {
        val text = read(name) ?: "[]"
        json.decodeFromString<T>(text)
    }

    companion object {
        const val CONFUSABLES = "confusables.json"
        const val ERRORS = "errors.json"
        const val GUIDE = "guide.json"
    }
}
