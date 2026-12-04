package com.khang.toeic.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Fts4
import androidx.room.FtsOptions
import androidx.room.Index
import androidx.room.PrimaryKey
import com.khang.toeic.core.model.ContentSource
import com.khang.toeic.core.model.ContentUsage
import com.khang.toeic.core.model.Graphic
import com.khang.toeic.core.model.Passage
import com.khang.toeic.core.model.PracticeSpec
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.TestType
import com.khang.toeic.core.model.TranscriptLine

/*
 * Learning content (spec 7.2). Ids are stable strings so progress survives content updates.
 * User-progress tables reference these ids WITHOUT foreign keys on purpose: content can be
 * replaced on reseed while progress stays.
 */

@Entity(
    tableName = "question_group",
    indices = [Index("part"), Index("usage"), Index("source")],
)
data class QuestionGroupEntity(
    @PrimaryKey val id: String,
    val part: Int,
    val topic: String,
    val difficulty: Int,
    val usage: ContentUsage,
    val source: ContentSource,
    val imageRef: String?,
    val imageDescription: String?,
    val passages: List<Passage>,
    val transcript: List<TranscriptLine>,
    val graphic: Graphic?,
    val audioRef: String?,
    val translationVi: String?,
)

@Entity(
    tableName = "question",
    foreignKeys = [
        ForeignKey(
            entity = QuestionGroupEntity::class,
            parentColumns = ["id"],
            childColumns = ["groupId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("groupId"), Index("part"), Index("skillTag")],
)
data class QuestionEntity(
    @PrimaryKey val id: String,
    val groupId: String,
    val part: Int,
    val orderInGroup: Int,
    val stem: String?,
    val options: List<String>,
    val answer: Int,
    val explanationVi: String,
    val skillTag: String?,
    val trapTag: String?,
    val difficulty: Int,
    val keyVocab: List<String>,
)

@Entity(tableName = "test", indices = [Index("type")])
data class TestEntity(
    @PrimaryKey val id: String,
    val type: TestType,
    val title: String,
    val durationSec: Int,
    val level: Int?,
    val source: ContentSource,
)

@Entity(
    tableName = "test_item",
    primaryKeys = ["testId", "position"],
    foreignKeys = [
        ForeignKey(
            entity = TestEntity::class,
            parentColumns = ["id"],
            childColumns = ["testId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
)
data class TestItemEntity(
    val testId: String,
    val position: Int,
    /** Question group id (L&R tests) or sw task id (S&W tests). */
    val itemId: String,
)

@Entity(
    tableName = "vocab",
    indices = [Index("topic"), Index("level"), Index("word")],
)
data class VocabEntity(
    @PrimaryKey val id: String,
    val word: String,
    val ipaUs: String?,
    val ipaUk: String?,
    val pos: String,
    val meaningVi: String,
    val definitionEn: String?,
    val exampleEn: String?,
    val exampleVi: String?,
    val collocations: List<String>,
    val wordFamily: List<String>,
    val synonyms: List<String>,
    val topic: String,
    val level: Int,
    val source: ContentSource,
)

/** Full-text index over vocab; unicode61 folds Vietnamese diacritics ("hop dong" finds "hợp đồng"). */
@Fts4(contentEntity = VocabEntity::class, tokenizer = FtsOptions.TOKENIZER_UNICODE61)
@Entity(tableName = "vocab_fts")
data class VocabFtsEntity(
    val word: String,
    val meaningVi: String,
)

@Entity(tableName = "grammar_topic", indices = [Index("level"), Index("skillTag")])
data class GrammarTopicEntity(
    @PrimaryKey val id: String,
    val title: String,
    val level: Int,
    val order: Int,
    val skillTag: String,
    val contentMd: String,
    val source: ContentSource,
)

@Entity(tableName = "sw_task", indices = [Index("skill", "taskNo"), Index("setId")])
data class SwTaskEntity(
    @PrimaryKey val id: String,
    val setId: String,
    val skill: SwSkill,
    val taskNo: Int,
    val prompt: String,
    val imageRef: String?,
    val imageDescription: String?,
    val infoText: String?,
    val requiredWords: List<String>,
    val prepSec: Int,
    val responseSec: Int,
    val sampleAnswer: String,
    val template: String?,
    val usefulPhrases: List<String>,
    val difficulty: Int,
    val usage: ContentUsage,
    val source: ContentSource,
)

@Entity(tableName = "roadmap_unit", indices = [Index("level")])
data class RoadmapUnitEntity(
    @PrimaryKey val id: String,
    val level: Int,
    val order: Int,
    val title: String,
    val description: String,
    val grammarTopicIds: List<String>,
    val vocabTopic: String?,
    val practice: List<PracticeSpec>,
    val unitTestId: String?,
    val source: ContentSource,
)

@Entity(tableName = "content_meta")
data class ContentMetaEntity(
    @PrimaryKey val key: String,
    val value: String,
)
