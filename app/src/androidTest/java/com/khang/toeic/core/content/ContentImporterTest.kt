package com.khang.toeic.core.content

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.model.ContentSource
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

@RunWith(AndroidJUnit4::class)
class ContentImporterTest {

    private lateinit var db: AppDatabase
    private lateinit var root: File
    private lateinit var importer: ContentImporter
    private lateinit var seeder: ContentSeeder

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        seeder = ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator())
        seeder.ensureSeeded()
        root = File(context.cacheDir, "import_test").apply { deleteRecursively() }
        importer = ContentImporter(root, db, ContentLoader(), ContentValidator())
    }

    @After
    fun tearDown() {
        db.close()
        root.deleteRecursively()
    }

    private fun zip(files: Map<String, String>): ByteArray {
        val out = ByteArrayOutputStream()
        ZipOutputStream(out).use { z ->
            files.forEach { (name, text) ->
                z.putNextEntry(ZipEntry(name))
                z.write(text.toByteArray())
                z.closeEntry()
            }
        }
        return out.toByteArray()
    }

    private fun manifest(vararg questionFiles: String, vocab: String = "vocab.json") = """
        {"version": 1, "questionFiles": [${questionFiles.joinToString { "\"$it\"" }}], "vocabFiles": ["$vocab"],
         "grammarFiles": [], "swTaskFiles": [], "testFiles": [], "roadmapFiles": []}
    """.trimIndent()

    private fun vocab(id: String, word: String) = """
        [{"id": "$id", "word": "$word", "ipaUs": "/x/", "pos": "n", "meaningVi": "nghĩa", "definitionEn": "a thing",
          "exampleEn": "This is a $word.", "exampleVi": "Đây là $word.", "collocations": [], "synonyms": [], "topic": "office", "level": 1}]
    """.trimIndent()

    private val photoGroup = """
        [{"id": "imp_p1_g1", "part": 1, "topic": "office", "difficulty": 1, "imageRef": "imp_photo.png",
          "questions": [{"id": "imp_p1_g1_q1", "options": ["She's typing.", "She's eating.", "She's running.", "She's sleeping."],
            "answer": 0, "explanationVi": "Cô ấy đang gõ phím.", "skillTag": "listening.photo_action", "difficulty": 1, "keyVocab": []}]}]
    """.trimIndent()

    @Test
    fun validPackIsImportedWithMediaAndSurvivesReseed() = runTest {
        val pack = zip(
            mapOf(
                "mypack/manifest.json" to manifest("p1.json"),
                "mypack/p1.json" to photoGroup,
                "mypack/vocab.json" to vocab("imp_voc_1", "stapler"),
                "mypack/images/imp_photo.png" to "fake-png",
            ),
        )
        val result = importer.import(pack.inputStream())
        assertTrue(result.toString(), result is ImportResult.Success)
        result as ImportResult.Success
        assertEquals(1, result.groups)
        assertEquals(1, result.questions)
        assertEquals(1, result.vocab)
        assertEquals(1, result.mediaFiles)
        assertTrue(File(root, "images/imp_photo.png").isFile)

        val group = db.questionDao().getGroup("imp_p1_g1")!!
        assertEquals(ContentSource.IMPORTED, group.group.source)

        // Reseeding bundled content keeps imported rows.
        db.contentDao().replaceBundledContent(ContentLoader().load { AssetContentSource(ApplicationProvider.getApplicationContext()).read(it) }.toRows(), 99)
        assertEquals(1, db.questionDao().getGroup("imp_p1_g1")!!.questions.size)
    }

    @Test
    fun packClashingWithBundledContentIsRefused() = runTest {
        val pack = zip(mapOf("manifest.json" to manifest(), "vocab.json" to vocab("voc_office_0001", "agenda")))
        val result = importer.import(pack.inputStream())
        assertTrue(result.toString(), result is ImportResult.Failure)
        assertTrue((result as ImportResult.Failure).errors.single().contains("voc_office_0001"))
    }

    @Test
    fun brokenPacksAreRefusedWithoutWriting() = runTest {
        val cases = listOf(
            zip(mapOf("readme.txt" to "hi")),
            zip(mapOf("manifest.json" to manifest())), // vocab.json missing
            zip(mapOf("manifest.json" to manifest(), "vocab.json" to "[{\"id\": 1}]")),
            "not a zip".toByteArray(),
        )
        cases.forEach { bytes ->
            val result = importer.import(bytes.inputStream())
            assertTrue(result.toString(), result is ImportResult.Failure)
        }
        assertTrue(!root.exists() || root.walk().none { it.isFile })
    }

    @Test
    fun mediaOnlyVoicePackIsImported() = runTest {
        val empty = """{"version": 1, "questionFiles": [], "vocabFiles": [], "grammarFiles": [], "swTaskFiles": [], "testFiles": [], "roadmapFiles": []}"""
        val pack = zip(mapOf("manifest.json" to empty, "tts/0123456789abcdef0123.mp3" to "fake-mp3"))
        val result = importer.import(pack.inputStream())
        assertTrue(result.toString(), result is ImportResult.Success)
        assertEquals(1, (result as ImportResult.Success).mediaFiles)
        assertTrue(File(root, "tts/0123456789abcdef0123.mp3").isFile)
    }
}
