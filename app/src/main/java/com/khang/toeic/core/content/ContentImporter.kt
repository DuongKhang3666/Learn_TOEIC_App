package com.khang.toeic.core.content

import android.content.Context
import androidx.room.withTransaction
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.dao.ContentRows
import com.khang.toeic.core.model.ContentSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.InputStream
import java.util.zip.ZipInputStream
import javax.inject.Inject
import javax.inject.Singleton

/** Outcome of importing a content pack. */
sealed interface ImportResult {
    data class Success(
        val groups: Int,
        val questions: Int,
        val tests: Int,
        val vocab: Int,
        val grammar: Int,
        val swTasks: Int,
        val units: Int,
        val mediaFiles: Int,
        val warnings: List<String>,
    ) : ImportResult

    data class Failure(val errors: List<String>) : ImportResult
}

/**
 * Imports a content pack (spec 5.12): a .zip with manifest.json + the JSON files it lists (same
 * schema as the bundled content, spec 8) and optional images/ and audio/ folders. Everything is
 * validated first; nothing is written unless the whole pack is valid. Imported rows are marked
 * IMPORTED so reseeding bundled content never removes them.
 */
@Singleton
class ContentImporter(
    private val filesRoot: File,
    private val db: AppDatabase,
    private val loader: ContentLoader,
    private val validator: ContentValidator,
) {
    @Inject constructor(@ApplicationContext context: Context, db: AppDatabase) :
        this(ContentFiles.root(context), db, ContentLoader(), ContentValidator())

    suspend fun import(input: InputStream): ImportResult {
        val files = try {
            withContext(Dispatchers.IO) { readZip(input) }
        } catch (e: Exception) {
            return ImportResult.Failure(listOf("Không đọc được file zip: ${e.message}"))
        }
        val manifest = files.keys.filter { it == MANIFEST || it.endsWith("/$MANIFEST") }.minByOrNull { it.length }
            ?: return ImportResult.Failure(listOf("Không tìm thấy $MANIFEST trong gói"))
        val prefix = manifest.removeSuffix(MANIFEST)

        val bundle = try {
            loader.load { path -> files["$prefix$path"]?.toString(Charsets.UTF_8) ?: throw IllegalArgumentException("Thiếu file '$path'") }
        } catch (e: Exception) {
            return ImportResult.Failure(listOf(e.message ?: e.toString()))
        }
        val report = validator.validate(bundle)
        if (!report.isValid) return ImportResult.Failure(report.errors)

        val rows = bundle.toRows().asImported()
        val clashes = clashesWithBundled(rows)
        if (clashes.isNotEmpty()) {
            return ImportResult.Failure(listOf("Trùng id với nội dung có sẵn: " + clashes.take(MAX_LISTED).joinToString() + if (clashes.size > MAX_LISTED) "…" else ""))
        }

        val media = files.filterKeys { name ->
            name.startsWith(prefix) && name.removePrefix(prefix).let { it.startsWith("images/") || it.startsWith("audio/") || it.startsWith("tts/") }
        }
        val warnings = report.warnings + missingMedia(rows, media.keys.map { it.removePrefix(prefix) }.toSet())
        withContext(Dispatchers.IO) {
            media.forEach { (name, bytes) ->
                val target = File(filesRoot, name.removePrefix(prefix))
                target.parentFile?.mkdirs()
                target.writeBytes(bytes)
            }
        }
        val dao = db.contentDao()
        db.withTransaction {
            dao.upsertGroups(rows.groups)
            dao.upsertQuestions(rows.questions)
            dao.upsertTests(rows.tests)
            dao.upsertTestItems(rows.testItems)
            dao.upsertVocab(rows.vocab)
            dao.upsertGrammar(rows.grammar)
            dao.upsertSwTasks(rows.swTasks)
            dao.upsertUnits(rows.units)
        }
        return ImportResult.Success(
            groups = rows.groups.size,
            questions = rows.questions.size,
            tests = rows.tests.size,
            vocab = rows.vocab.size,
            grammar = rows.grammar.size,
            swTasks = rows.swTasks.size,
            units = rows.units.size,
            mediaFiles = media.size,
            warnings = warnings,
        )
    }

    /** Reads every file of the zip into memory, refusing unsafe paths and oversized packs. */
    private fun readZip(input: InputStream): Map<String, ByteArray> {
        val files = linkedMapOf<String, ByteArray>()
        var total = 0L
        ZipInputStream(input.buffered()).use { zip ->
            while (true) {
                val entry = zip.nextEntry ?: break
                if (entry.isDirectory) continue
                val name = entry.name.replace('\\', '/')
                require(!name.startsWith("/") && name.split('/').none { it == ".." }) { "đường dẫn không hợp lệ '$name'" }
                if (name.startsWith("__MACOSX/") || name.substringAfterLast('/').startsWith(".")) continue
                val bytes = zip.readBytes()
                total += bytes.size
                require(total <= MAX_TOTAL_BYTES) { "gói quá lớn (tối đa ${MAX_TOTAL_BYTES / 1_000_000} MB)" }
                files[name] = bytes
            }
        }
        return files
    }

    private fun ContentRows.asImported() = copy(
        groups = groups.map { it.copy(source = ContentSource.IMPORTED) },
        tests = tests.map { it.copy(source = ContentSource.IMPORTED) },
        vocab = vocab.map { it.copy(source = ContentSource.IMPORTED) },
        grammar = grammar.map { it.copy(source = ContentSource.IMPORTED) },
        swTasks = swTasks.map { it.copy(source = ContentSource.IMPORTED) },
        units = units.map { it.copy(source = ContentSource.IMPORTED) },
    )

    /** Ids the pack shares with bundled (non-imported) content; overwriting those is refused. */
    private suspend fun clashesWithBundled(rows: ContentRows): List<String> = withContext(Dispatchers.IO) {
        val sdb = db.openHelper.readableDatabase
        listOf(
            "question_group" to rows.groups.map { it.id },
            "test" to rows.tests.map { it.id },
            "vocab" to rows.vocab.map { it.id },
            "grammar_topic" to rows.grammar.map { it.id },
            "sw_task" to rows.swTasks.map { it.id },
            "roadmap_unit" to rows.units.map { it.id },
        ).flatMap { (table, ids) ->
            ids.chunked(CHUNK).flatMap { chunk ->
                val marks = chunk.joinToString(",") { "?" }
                sdb.query("SELECT id FROM `$table` WHERE source != 'IMPORTED' AND id IN ($marks)", chunk.toTypedArray()).use { c ->
                    buildList { while (c.moveToNext()) add(c.getString(0)) }
                }
            }
        }
    }

    private fun missingMedia(rows: ContentRows, packed: Set<String>): List<String> {
        val images = (rows.groups.mapNotNull { it.imageRef } + rows.swTasks.mapNotNull { it.imageRef })
            .filter { "images/$it" !in packed }
        val audio = rows.groups.mapNotNull { it.audioRef }.filter { it !in packed && "audio/$it" !in packed }
        return (images + audio).distinct().map { "Thiếu file media '$it' trong gói (sẽ dùng mô tả/TTS nếu có)" }
    }

    private companion object {
        const val MANIFEST = "manifest.json"
        const val MAX_TOTAL_BYTES = 300_000_000L
        const val MAX_LISTED = 5
        const val CHUNK = 500
    }
}
