package com.khang.toeic.core.database

import androidx.room.testing.MigrationTestHelper
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Every schema version must migrate forward without losing progress (spec 7.1). */
@RunWith(AndroidJUnit4::class)
class MigrationTest {

    @get:Rule
    val helper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        AppDatabase::class.java,
    )

    @Test
    fun migrate1To2_keepsAttemptsAndAddsDefaults() {
        helper.createDatabase(DB, 1).use { db ->
            db.execSQL(
                "INSERT INTO attempt (id, testId, kind, partFilter, questionIds, startedAt, status, elapsedMs, currentIndex) " +
                    "VALUES (7, 'mini_sample', 'MINI', NULL, '[\"q1\",\"q2\"]', 1000, 'IN_PROGRESS', 5000, 1)",
            )
        }
        helper.runMigrationsAndValidate(DB, 2, true).use { db ->
            db.query("SELECT id, mode, interrupted, elapsedMs FROM attempt").use { c ->
                c.moveToFirst()
                assertEquals(7, c.getLong(0))
                assertEquals("EXAM", c.getString(1))
                assertEquals(0, c.getInt(2))
                assertEquals(5000, c.getLong(3))
            }
        }
    }

    @Test
    fun migrate2To3_keepsDictationLogsAsDictation() {
        helper.createDatabase(DB, 2).use { db ->
            db.execSQL(
                "INSERT INTO dictation_log (id, groupId, sentenceIndex, userText, accuracy, createdAt) " +
                    "VALUES (3, 'p2_g0001', 0, 'when does it start', 0.5, 1000)",
            )
        }
        helper.runMigrationsAndValidate(DB, 3, true).use { db ->
            db.query("SELECT id, mode, accuracy FROM dictation_log").use { c ->
                c.moveToFirst()
                assertEquals(3, c.getLong(0))
                assertEquals("DICTATION", c.getString(1))
                assertEquals(0.5f, c.getFloat(2))
            }
        }
    }

    @Test
    fun migrate3To4_keepsSwResponsesAndAddsTestResults() {
        helper.createDatabase(DB, 3).use { db ->
            db.execSQL(
                "INSERT INTO sw_response (id, taskId, durationMs, createdAt) VALUES (5, 'sp_s1_q01', 40000, 1000)",
            )
        }
        helper.runMigrationsAndValidate(DB, 4, true).use { db ->
            db.query("SELECT id, taskId FROM sw_response").use { c ->
                c.moveToFirst()
                assertEquals(5, c.getLong(0))
                assertEquals("sp_s1_q01", c.getString(1))
            }
            db.execSQL("INSERT INTO sw_test_result (testId, skill, startedAt, rawMax) VALUES ('speaking_set1', 'SPEAKING', 1, 35)")
            db.query("SELECT COUNT(*) FROM sw_test_result").use { c ->
                c.moveToFirst()
                assertEquals(1, c.getInt(0))
            }
        }
    }

    @Test
    fun migrate4To5_dropsAiUsageAndKeepsProgress() {
        helper.createDatabase(DB, 4).use { db ->
            db.execSQL("INSERT INTO ai_usage (id, feature, createdAt) VALUES (1, 'writing_feedback', 1000)")
            db.execSQL("INSERT INTO mistake (questionId, firstWrongAt, lastWrongAt, wrongCount, correctStreak, status) VALUES ('p5_0001', 1, 2, 3, 0, 'OPEN')")
        }
        helper.runMigrationsAndValidate(DB, 5, true).use { db ->
            db.query("SELECT COUNT(*) FROM sqlite_master WHERE type = 'table' AND name = 'ai_usage'").use { c ->
                c.moveToFirst()
                assertEquals(0, c.getInt(0))
            }
            db.query("SELECT wrongCount FROM mistake WHERE questionId = 'p5_0001'").use { c ->
                c.moveToFirst()
                assertEquals(3, c.getInt(0))
            }
        }
    }

    @Test
    fun migrate6To7_addsFsrsStateAndKeepsCards() {
        helper.createDatabase(DB, 6).use { db ->
            db.execSQL(
                "INSERT INTO vocab_card (vocabId, state, ease, intervalDays, step, reps, lapses, dueAt, lastReviewAt, origin, addedAt) " +
                    "VALUES ('voc_budget', 'REVIEW', 2.3, 12.0, 0, 5, 1, 1000, 900, 'SYSTEM', 100)",
            )
        }
        helper.runMigrationsAndValidate(DB, 7, true).use { db ->
            db.query("SELECT intervalDays, stability, difficulty FROM vocab_card WHERE vocabId = 'voc_budget'").use { c ->
                c.moveToFirst()
                assertEquals(12.0, c.getDouble(0), 0.0)
                assertEquals(0.0, c.getDouble(1), 0.0)
                assertEquals(0.0, c.getDouble(2), 0.0)
            }
        }
    }

    @Test
    fun migrate7To8_addsPracticeScoreAndKeepsCards() {
        helper.createDatabase(DB, 7).use { db ->
            db.execSQL(
                "INSERT INTO vocab_card (vocabId, state, ease, intervalDays, step, reps, lapses, dueAt, lastReviewAt, origin, addedAt, stability, difficulty) " +
                    "VALUES ('voc_budget', 'REVIEW', 2.3, 12.0, 0, 5, 1, 1000, 900, 'SYSTEM', 100, 8.5, 5.0)",
            )
        }
        helper.runMigrationsAndValidate(DB, 8, true).use { db ->
            db.execSQL("INSERT INTO practice_score (setId, best, total, attempts, lastAt) VALUES ('vq:office:1', 8, 10, 1, 5)")
            db.query("SELECT best FROM practice_score WHERE setId = 'vq:office:1'").use { c ->
                c.moveToFirst()
                assertEquals(8, c.getInt(0))
            }
            db.query("SELECT stability FROM vocab_card WHERE vocabId = 'voc_budget'").use { c ->
                c.moveToFirst()
                assertEquals(8.5, c.getDouble(0), 0.0)
            }
        }
    }

    private companion object {
        const val DB = "migration-test.db"
    }
}
