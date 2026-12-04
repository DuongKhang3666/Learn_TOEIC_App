package com.khang.toeic.core.backup

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.khang.toeic.core.content.AssetContentSource
import com.khang.toeic.core.content.ContentLoader
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.ContentValidator
import com.khang.toeic.core.data.DefaultSpeakWriteRepository
import com.khang.toeic.core.data.DefaultSwTaskRepository
import com.khang.toeic.core.data.DefaultTestRepository
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.datastore.ThemeMode
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.feature.speakwrite.domain.SpeakingMetrics
import com.khang.toeic.feature.speakwrite.domain.WritingAnalyzer
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class BackupManagerTest {

    private lateinit var context: Context
    private lateinit var db: AppDatabase
    private lateinit var prefsFile: File
    private lateinit var prefs: UserPreferencesRepository
    private lateinit var backups: BackupManager
    private lateinit var sw: DefaultSpeakWriteRepository
    private val clock = Clock.fixed(Instant.parse("2026-12-05T08:00:00Z"), ZoneOffset.UTC)

    @Before
    fun setUp() = runTest {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator()).ensureSeeded()
        prefsFile = File(context.cacheDir, "backup_test_${UUID.randomUUID()}.preferences_pb")
        val store = PreferenceDataStoreFactory.create(produceFile = { prefsFile })
        prefs = UserPreferencesRepository(store)
        backups = BackupManager(context, db, store, clock)
        sw = DefaultSpeakWriteRepository(db, DefaultSwTaskRepository(db.swTaskDao()), DefaultTestRepository(db.testDao()), clock)
    }

    @After
    fun tearDown() {
        db.close()
        prefsFile.delete()
    }

    private suspend fun makeProgress() {
        val task = sw.getTask("wr_s1_q01")!!
        val text = "The man is riding a bicycle."
        val id = sw.saveWriting(task, null, text, 30_000, WritingAnalyzer.metrics(text, task.requiredWords, true))
        sw.setSelfScore(id, 3)
        val (skill, tasks) = sw.getTestTasks("speaking_set1")!!
        val result = sw.startTest("speaking_set1", skill)
        tasks.take(3).forEach { sw.saveSpeaking(it, result, File("/nope/${it.id}.m4a"), "hello", 5_000, SpeakingMetrics(1, 5)) }
        sw.finishTest(result)
        sw.addStudyTime(60_000)
        db.openHelper.writableDatabase.execSQL("INSERT INTO bookmark (itemType, itemId, note, createdAt) VALUES ('QUESTION', 'p1_g0001_q1', 'note', 1)")
        prefs.setThemeMode(ThemeMode.DARK)
        prefs.setFontScale(1.3f)
        prefs.setCardLimits(20, 100)
    }

    private fun tablesOf(backup: String) = Json.parseToJsonElement(backup).jsonObject.getValue("tables").jsonObject

    @Test
    fun backupResetRestoreRoundTrip() = runTest {
        makeProgress()
        val backup = backups.createBackup()
        val before = tablesOf(backup)
        assertEquals(4, before.getValue("sw_response").jsonArray.size)
        assertEquals(1, before.getValue("bookmark").jsonArray.size)

        backups.resetProgress()
        prefs.setThemeMode(ThemeMode.LIGHT)
        prefs.setFontScale(1f)
        BackupManager.USER_TABLES.forEach { table ->
            db.openHelper.readableDatabase.query("SELECT COUNT(*) FROM `$table`").use { c ->
                c.moveToFirst()
                assertEquals("$table after reset", 0, c.getInt(0))
            }
        }
        // Content stays after a reset.
        assertTrue(sw.getTask("wr_s1_q01") != null)

        val summary = backups.restore(backup)
        assertEquals(Instant.parse("2026-12-05T08:00:00Z").toEpochMilli(), summary.createdAt)

        val after = tablesOf(backups.createBackup())
        // Recordings are not backed up: their missing paths are cleared, everything else is identical.
        BackupManager.USER_TABLES.filter { it != "sw_response" }.forEach { assertEquals(it, before[it], after[it]) }
        assertEquals(4, after.getValue("sw_response").jsonArray.size)
        sw.observeTestResults().first().single().let { assertEquals("speaking_set1", it.testId) }
        sw.observeHistory("wr_s1_q01").first().single().let { assertEquals(3, it.selfScore) }
        sw.observeTestReview(sw.observeTestResults().first().single().id).first()!!.items
            .mapNotNull { it.second }
            .forEach { assertNull(it.audioPath) }

        val p = prefs.userPreferences.first()
        assertEquals(ThemeMode.DARK, p.themeMode)
        assertEquals(1.3f, p.fontScale)
        assertEquals(20, p.newCardsPerDay)
        assertEquals(100, p.maxReviewsPerDay)
    }

    @Test
    fun invalidFileLeavesDataUntouched() = runTest {
        makeProgress()
        val before = tablesOf(backups.createBackup())
        for (bad in listOf("not json", """{"format":"other"}""", """{"format":"toeic-backup","version":99,"tables":{}}""")) {
            try {
                backups.restore(bad)
                fail("accepted: $bad")
            } catch (_: BackupException) {
            }
        }
        // A row that breaks a constraint rolls the whole restore back.
        val broken = """{"format":"toeic-backup","version":1,"dbVersion":1,"tables":{"bookmark":[{"itemType":null,"itemId":"x","createdAt":1}]}}"""
        runCatching { backups.restore(broken) }
        assertEquals(before, tablesOf(backups.createBackup()))
        assertEquals(ThemeMode.DARK, prefs.userPreferences.first().themeMode)
    }

    @Test
    fun autoBackupsKeepTheNewestFour() = runTest {
        backups.autoBackupDir().deleteRecursively()
        repeat(6) { i ->
            val clockI = Clock.fixed(Instant.parse("2026-12-05T08:00:00Z").plusSeconds(i * 86_400L * 7), ZoneOffset.UTC)
            BackupManager(context, db, PreferenceDataStoreFactory.create(produceFile = { File(context.cacheDir, "auto_$i.preferences_pb") }), clockI)
                .writeAutoBackup()
        }
        val files = backups.autoBackups()
        assertEquals(BackupManager.AUTO_KEEP, files.size)
        assertTrue(files.first().name.contains("20270109"))
        backups.restore(files.first().readText())
        backups.autoBackupDir().deleteRecursively()
        (0 until 6).forEach { File(context.cacheDir, "auto_$it.preferences_pb").delete() }
    }

    /** Every table is either backed up or deliberately left out: new tables must be classified. */
    @Test
    fun everyTableIsClassified() {
        val known = BackupManager.USER_TABLES + BackupManager.CONTENT_TABLES.keys + BackupManager.EXCLUDED_TABLES
        val tables = db.openHelper.readableDatabase.query(
            "SELECT name FROM sqlite_master WHERE type = 'table' AND name NOT LIKE 'sqlite_%' AND name NOT LIKE 'vocab_fts_%' " +
                "AND name NOT IN ('android_metadata', 'room_master_table', 'room_table_modification_log')",
        ).use { c -> buildList { while (c.moveToNext()) add(c.getString(0)) } }
        assertEquals(emptyList<String>(), tables.filter { it !in known })
    }
}
