package com.khang.toeic.core.backup

import android.content.Context
import android.database.Cursor
import android.util.Base64
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.sqlite.db.SupportSQLiteDatabase
import com.khang.toeic.core.database.AppDatabase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.double
import kotlinx.serialization.json.float
import kotlinx.serialization.json.int
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.long
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import java.io.File
import java.time.Clock
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

/** What a restore brought back. */
data class RestoreSummary(val rows: Int, val createdAt: Long)

class BackupException(message: String) : Exception(message)

/**
 * Backup/restore of all learning progress as one JSON file (spec 5.12).
 *
 * The dump is generic (every row of every progress table, column by column) so new columns and
 * tables need no code here, only an entry in [USER_TABLES]. Bundled content is not included
 * (the app ships it); imported content rows are, but not their media files. Settings from
 * DataStore are included; the API key lives elsewhere and never enters a backup (spec 9).
 */
@Singleton
class BackupManager @Inject constructor(
    @ApplicationContext private val context: Context,
    private val db: AppDatabase,
    private val dataStore: DataStore<Preferences>,
    private val clock: Clock,
) {
    private val json = Json { prettyPrint = false }

    // ------------------------------------------------------------------ Export

    suspend fun createBackup(): String {
        val prefs = dataStore.data.first().asMap()
        val dump = withContext(Dispatchers.IO) {
            db.runInTransaction<Pair<JsonObject, JsonObject>> {
                val sdb = db.openHelper.writableDatabase
                val tables = buildJsonObject {
                    USER_TABLES.forEach { put(it, sdb.dump("SELECT * FROM `$it`")) }
                }
                val content = buildJsonObject {
                    CONTENT_TABLES.forEach { (table, where) -> put(table, sdb.dump("SELECT * FROM `$table` WHERE $where")) }
                }
                tables to content
            }
        }
        val root = buildJsonObject {
            put("format", FORMAT)
            put("version", VERSION)
            put("dbVersion", dbVersion())
            put("createdAt", clock.millis())
            put("tables", dump.first)
            put("content", dump.second)
            put("preferences", encodePreferences(prefs))
        }
        return json.encodeToString(JsonObject.serializer(), root)
    }

    private fun SupportSQLiteDatabase.dump(sql: String): JsonArray = query(sql).use { c ->
        buildJsonArray {
            while (c.moveToNext()) {
                add(buildJsonObject { for (i in 0 until c.columnCount) put(c.getColumnName(i), c.cell(i)) })
            }
        }
    }

    private fun Cursor.cell(i: Int): JsonElement = when (getType(i)) {
        Cursor.FIELD_TYPE_NULL -> JsonNull
        Cursor.FIELD_TYPE_INTEGER -> JsonPrimitive(getLong(i))
        Cursor.FIELD_TYPE_FLOAT -> JsonPrimitive(getDouble(i))
        Cursor.FIELD_TYPE_BLOB -> buildJsonObject { put(BLOB, Base64.encodeToString(getBlob(i), Base64.NO_WRAP)) }
        else -> JsonPrimitive(getString(i))
    }

    // ------------------------------------------------------------------ Restore

    /**
     * Replaces all progress with the backup's. Runs in one transaction: a bad file leaves the
     * current data untouched.
     */
    suspend fun restore(text: String): RestoreSummary {
        val root = runCatching { json.parseToJsonElement(text).jsonObject }.getOrNull()
            ?: throw BackupException("not JSON")
        if (root["format"]?.jsonPrimitive?.content != FORMAT) throw BackupException("not a backup file")
        val version = root["version"]?.jsonPrimitive?.intOrNull ?: 0
        if (version > VERSION) throw BackupException("backup from a newer app")
        val backupDb = root["dbVersion"]?.jsonPrimitive?.intOrNull ?: 0
        if (backupDb > dbVersion()) throw BackupException("backup from a newer app")
        val tables = root["tables"]?.jsonObject ?: throw BackupException("no tables")
        val content = root["content"]?.jsonObject ?: JsonObject(emptyMap())

        val rows = withContext(Dispatchers.IO) {
            db.runInTransaction<Int> {
                val sdb = db.openHelper.writableDatabase
                sdb.execSQL("PRAGMA defer_foreign_keys = ON")
                // Imported content: drop what is there now, then put the backup's back. Children
                // (questions, test items) go with their parents through ON DELETE CASCADE.
                SOURCE_TABLES.forEach { sdb.execSQL("DELETE FROM `$it` WHERE source = 'IMPORTED'") }
                var count = 0
                CONTENT_TABLES.keys.forEach { table ->
                    // OR IGNORE: never overwrite bundled content that took the same id since.
                    count += sdb.insertRows(table, content[table]?.jsonArray, "INSERT OR IGNORE")
                }
                USER_TABLES.reversed().forEach { sdb.execSQL("DELETE FROM `$it`") }
                USER_TABLES.forEach { table ->
                    count += sdb.insertRows(table, tables[table]?.jsonArray, "INSERT OR REPLACE")
                }
                // Recordings are not in the backup: forget paths that no longer exist.
                sdb.query("SELECT id, audioPath FROM sw_response WHERE audioPath IS NOT NULL").use { c ->
                    val missing = buildList { while (c.moveToNext()) if (!File(c.getString(1)).exists()) add(c.getLong(0)) }
                    missing.forEach { sdb.execSQL("UPDATE sw_response SET audioPath = NULL WHERE id = ?", arrayOf(it)) }
                }
                count
            }
        }
        root["preferences"]?.jsonObject?.let { restorePreferences(it) }
        return RestoreSummary(rows, root["createdAt"]?.jsonPrimitive?.longOrNull ?: 0L)
    }

    private fun SupportSQLiteDatabase.insertRows(table: String, rows: JsonArray?, verb: String): Int {
        if (rows.isNullOrEmpty()) return 0
        val columns = columnsOf(table)
        var count = 0
        rows.forEach { element ->
            val row = element.jsonObject.filterKeys { it in columns }
            if (row.isEmpty()) return@forEach
            val names = row.keys.joinToString(",") { "`$it`" }
            val marks = row.keys.joinToString(",") { "?" }
            execSQL("$verb INTO `$table` ($names) VALUES ($marks)", row.values.map { it.toSqlValue() }.toTypedArray())
            count++
        }
        return count
    }

    private fun SupportSQLiteDatabase.columnsOf(table: String): Set<String> =
        query("PRAGMA table_info(`$table`)").use { c ->
            val name = c.getColumnIndexOrThrow("name")
            buildSet { while (c.moveToNext()) add(c.getString(name)) }
        }

    private fun JsonElement.toSqlValue(): Any? = when (this) {
        is JsonNull -> null
        is JsonPrimitive -> if (isString) content else longOrNull ?: content.toDouble()
        is JsonObject -> this[BLOB]?.jsonPrimitive?.content?.let { Base64.decode(it, Base64.NO_WRAP) }
        is JsonArray -> toString()
    }

    // ------------------------------------------------------------------ Preferences

    private fun encodePreferences(prefs: Map<Preferences.Key<*>, Any>): JsonObject = buildJsonObject {
        prefs.forEach { (key, value) ->
            val (type, element) = when (value) {
                is Boolean -> "bool" to JsonPrimitive(value)
                is Int -> "int" to JsonPrimitive(value)
                is Long -> "long" to JsonPrimitive(value)
                is Float -> "float" to JsonPrimitive(value)
                is Double -> "double" to JsonPrimitive(value)
                is String -> "string" to JsonPrimitive(value)
                is Set<*> -> "strings" to JsonArray(value.map { JsonPrimitive(it.toString()) })
                else -> return@forEach
            }
            put(key.name, buildJsonObject {
                put("type", type)
                put("value", element)
            })
        }
    }

    private suspend fun restorePreferences(saved: JsonObject) {
        dataStore.edit { prefs ->
            prefs.clear()
            saved.forEach { (name, entry) ->
                runCatching {
                    val obj = entry.jsonObject
                    val value = obj.getValue("value")
                    when (obj.getValue("type").jsonPrimitive.content) {
                        "bool" -> prefs[booleanPreferencesKey(name)] = value.jsonPrimitive.boolean
                        "int" -> prefs[intPreferencesKey(name)] = value.jsonPrimitive.int
                        "long" -> prefs[longPreferencesKey(name)] = value.jsonPrimitive.long
                        "float" -> prefs[floatPreferencesKey(name)] = value.jsonPrimitive.float
                        "double" -> prefs[doublePreferencesKey(name)] = value.jsonPrimitive.double
                        "string" -> prefs[stringPreferencesKey(name)] = value.jsonPrimitive.content
                        "strings" -> prefs[stringSetPreferencesKey(name)] = value.jsonArray.map { it.jsonPrimitive.content }.toSet()
                    }
                }
            }
        }
    }

    // ------------------------------------------------------------------ Reset

    /** Deletes all learning progress (spec 5.12). Settings and content stay. */
    suspend fun resetProgress() {
        withContext(Dispatchers.IO) {
            db.runInTransaction {
                val sdb = db.openHelper.writableDatabase
                USER_TABLES.reversed().forEach { sdb.execSQL("DELETE FROM `$it`") }
            }
            File(context.filesDir, "sw_audio").listFiles()?.forEach { it.delete() }
        }
    }

    // ------------------------------------------------------------------ Automatic backups

    fun autoBackupDir(): File = File(context.filesDir, "backups")

    /** Automatic backups, newest first. */
    fun autoBackups(): List<File> =
        autoBackupDir().listFiles { f -> f.name.startsWith(AUTO_PREFIX) && f.name.endsWith(".json") }
            .orEmpty()
            .sortedByDescending { it.name }

    /** Writes a weekly backup into the app folder, keeping the newest [AUTO_KEEP]. */
    suspend fun writeAutoBackup(): File {
        val text = createBackup()
        return withContext(Dispatchers.IO) {
            val dir = autoBackupDir().apply { mkdirs() }
            val stamp = LocalDateTime.now(clock).format(STAMP)
            val file = File(dir, "$AUTO_PREFIX$stamp.json")
            val tmp = File(dir, "${file.name}.tmp")
            tmp.writeText(text)
            tmp.renameTo(file)
            autoBackups().drop(AUTO_KEEP).forEach { it.delete() }
            file
        }
    }

    private fun dbVersion(): Int = db.openHelper.readableDatabase.version

    companion object {
        const val FORMAT = "toeic-backup"
        const val VERSION = 1
        private const val BLOB = "b64"
        private const val AUTO_PREFIX = "auto-"
        const val AUTO_KEEP = 4
        private val STAMP: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss")

        /** Learning progress tables, parents before children (spec 7.2). ai_usage is not progress. */
        val USER_TABLES = listOf(
            "attempt", "attempt_answer", "mistake", "bookmark", "vocab_card", "vocab_review_log",
            "sw_test_result", "sw_response", "dictation_log", "unit_progress", "study_plan", "plan_task",
            "daily_stat",
        )

        /** Content tables with a source column. */
        val SOURCE_TABLES = listOf("question_group", "test", "vocab", "grammar_topic", "sw_task", "roadmap_unit")

        /** Imported content kept in a backup: table → which rows. Parents first. */
        val CONTENT_TABLES = linkedMapOf(
            "question_group" to "source = 'IMPORTED'",
            "question" to "groupId IN (SELECT id FROM question_group WHERE source = 'IMPORTED')",
            "test" to "source = 'IMPORTED'",
            "test_item" to "testId IN (SELECT id FROM test WHERE source = 'IMPORTED')",
            "vocab" to "source = 'IMPORTED'",
            "grammar_topic" to "source = 'IMPORTED'",
            "sw_task" to "source = 'IMPORTED'",
            "roadmap_unit" to "source = 'IMPORTED'",
        )

        /** Tables deliberately left out of backups. */
        val EXCLUDED_TABLES = setOf("ai_usage", "content_meta", "vocab_fts")
    }
}
