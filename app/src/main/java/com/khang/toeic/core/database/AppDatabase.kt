package com.khang.toeic.core.database

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.DeleteTable
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.AutoMigrationSpec
import com.khang.toeic.core.database.dao.AttemptDao
import com.khang.toeic.core.database.dao.BookmarkDao
import com.khang.toeic.core.database.dao.ContentDao
import com.khang.toeic.core.database.dao.DailyStatDao
import com.khang.toeic.core.database.dao.DictationDao
import com.khang.toeic.core.database.dao.GrammarDao
import com.khang.toeic.core.database.dao.MistakeDao
import com.khang.toeic.core.database.dao.PlanDao
import com.khang.toeic.core.database.dao.PracticeScoreDao
import com.khang.toeic.core.database.dao.QuestionDao
import com.khang.toeic.core.database.dao.RoadmapDao
import com.khang.toeic.core.database.dao.SwResponseDao
import com.khang.toeic.core.database.dao.SwTaskDao
import com.khang.toeic.core.database.dao.TestDao
import com.khang.toeic.core.database.dao.UnitProgressDao
import com.khang.toeic.core.database.dao.VocabCardDao
import com.khang.toeic.core.database.dao.VocabDao
import com.khang.toeic.core.database.entity.AttemptAnswerEntity
import com.khang.toeic.core.database.entity.AttemptEntity
import com.khang.toeic.core.database.entity.BookmarkEntity
import com.khang.toeic.core.database.entity.ContentMetaEntity
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.DictationLogEntity
import com.khang.toeic.core.database.entity.GrammarTopicEntity
import com.khang.toeic.core.database.entity.MistakeEntity
import com.khang.toeic.core.database.entity.PlanTaskEntity
import com.khang.toeic.core.database.entity.PracticeScoreEntity
import com.khang.toeic.core.database.entity.QuestionEntity
import com.khang.toeic.core.database.entity.QuestionGroupEntity
import com.khang.toeic.core.database.entity.RoadmapUnitEntity
import com.khang.toeic.core.database.entity.StudyPlanEntity
import com.khang.toeic.core.database.entity.SwResponseEntity
import com.khang.toeic.core.database.entity.SwTestResultEntity
import com.khang.toeic.core.database.entity.SwTaskEntity
import com.khang.toeic.core.database.entity.TestEntity
import com.khang.toeic.core.database.entity.TestItemEntity
import com.khang.toeic.core.database.entity.UnitProgressEntity
import com.khang.toeic.core.database.entity.VocabCardEntity
import com.khang.toeic.core.database.entity.VocabEntity
import com.khang.toeic.core.database.entity.VocabFtsEntity
import com.khang.toeic.core.database.entity.VocabReviewLogEntity

/**
 * Single app database. Every schema change after the user starts using the app MUST ship a
 * Migration with a migration test (spec 7.1). Schemas are exported to app/schemas/.
 */
@Database(
    version = 8,
    exportSchema = true,
    autoMigrations = [
        // v2: attempt.mode, attempt.interrupted
        AutoMigration(from = 1, to = 2),
        // v3: dictation_log.mode (dictation / shadowing)
        AutoMigration(from = 2, to = 3),
        // v4: sw_test_result (full Speaking / Writing tests)
        AutoMigration(from = 3, to = 4),
        // v5: drop ai_usage (no AI features, spec 9)
        AutoMigration(from = 4, to = 5, spec = AppDatabase.DropAiUsage::class),
        // v6: mistake.nextReviewAt (spaced review of mistakes), attempt.timeLimitMs (timed practice)
        AutoMigration(from = 5, to = 6),
        // v7: vocab_card.stability / difficulty (FSRS-6 replaces SM-2)
        AutoMigration(from = 6, to = 7),
        // v8: practice_score (best result of fixed practice sets)
        AutoMigration(from = 7, to = 8),
    ],
    entities = [
        // Content
        QuestionGroupEntity::class,
        QuestionEntity::class,
        TestEntity::class,
        TestItemEntity::class,
        VocabEntity::class,
        VocabFtsEntity::class,
        GrammarTopicEntity::class,
        SwTaskEntity::class,
        RoadmapUnitEntity::class,
        ContentMetaEntity::class,
        // Progress
        AttemptEntity::class,
        AttemptAnswerEntity::class,
        MistakeEntity::class,
        BookmarkEntity::class,
        VocabCardEntity::class,
        VocabReviewLogEntity::class,
        SwResponseEntity::class,
        SwTestResultEntity::class,
        DictationLogEntity::class,
        UnitProgressEntity::class,
        StudyPlanEntity::class,
        PlanTaskEntity::class,
        DailyStatEntity::class,
        PracticeScoreEntity::class,
    ],
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun contentDao(): ContentDao
    abstract fun questionDao(): QuestionDao
    abstract fun testDao(): TestDao
    abstract fun vocabDao(): VocabDao
    abstract fun grammarDao(): GrammarDao
    abstract fun swTaskDao(): SwTaskDao
    abstract fun roadmapDao(): RoadmapDao

    abstract fun attemptDao(): AttemptDao
    abstract fun mistakeDao(): MistakeDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun vocabCardDao(): VocabCardDao
    abstract fun swResponseDao(): SwResponseDao
    abstract fun dictationDao(): DictationDao
    abstract fun unitProgressDao(): UnitProgressDao
    abstract fun planDao(): PlanDao
    abstract fun dailyStatDao(): DailyStatDao
    abstract fun practiceScoreDao(): PracticeScoreDao

    @DeleteTable(tableName = "ai_usage")
    class DropAiUsage : AutoMigrationSpec

    companion object {
        const val NAME = "toeic.db"
    }
}
