package com.khang.toeic.core.content

import com.khang.toeic.core.model.ContentBundle
import com.khang.toeic.core.model.ContentManifest
import com.khang.toeic.core.model.GrammarTopic
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.RoadmapUnit
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.VocabItem
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/** Strict JSON: unknown keys fail so typos in content files are caught by tests. */
val ContentJson: Json = Json {
    ignoreUnknownKeys = false
    explicitNulls = false
}

/** Thrown when a content file is missing or not valid JSON for its schema. */
class ContentParseException(val file: String, cause: Throwable) :
    Exception("Lỗi đọc file nội dung '$file': ${cause.message}", cause)

/**
 * Parses the bundled content described by manifest.json. Pure Kotlin: [read] returns the text
 * of a file path relative to the content folder, so it works from assets or from disk in tests.
 */
class ContentLoader(private val json: Json = ContentJson) {

    fun load(read: (path: String) -> String): ContentBundle {
        val manifest = parse<ContentManifest>(MANIFEST, read)
        return ContentBundle(
            version = manifest.version,
            groups = manifest.questionFiles.flatMap { parse<List<QuestionGroup>>(it, read) },
            vocab = manifest.vocabFiles.flatMap { parse<List<VocabItem>>(it, read) },
            grammar = manifest.grammarFiles.flatMap { parse<List<GrammarTopic>>(it, read) },
            swTasks = manifest.swTaskFiles.flatMap { parse<List<SwTask>>(it, read) },
            tests = manifest.testFiles.flatMap { parse<List<TestDefinition>>(it, read) },
            roadmap = manifest.roadmapFiles.flatMap { parse<List<RoadmapUnit>>(it, read) },
        )
    }

    fun readVersion(read: (path: String) -> String): Int =
        parse<ContentManifest>(MANIFEST, read).version

    private inline fun <reified T> parse(file: String, read: (String) -> String): T =
        try {
            json.decodeFromString<T>(read(file))
        } catch (e: SerializationException) {
            throw ContentParseException(file, e)
        } catch (e: IllegalArgumentException) {
            throw ContentParseException(file, e)
        } catch (e: java.io.IOException) {
            throw ContentParseException(file, e)
        }

    companion object {
        const val MANIFEST = "manifest.json"
    }
}
