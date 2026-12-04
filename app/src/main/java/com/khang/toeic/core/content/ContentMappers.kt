package com.khang.toeic.core.content

import com.khang.toeic.core.database.dao.ContentRows
import com.khang.toeic.core.database.dao.GroupWithQuestions
import com.khang.toeic.core.database.dao.TestWithItems
import com.khang.toeic.core.database.entity.GrammarTopicEntity
import com.khang.toeic.core.database.entity.QuestionEntity
import com.khang.toeic.core.database.entity.QuestionGroupEntity
import com.khang.toeic.core.database.entity.RoadmapUnitEntity
import com.khang.toeic.core.database.entity.SwTaskEntity
import com.khang.toeic.core.database.entity.TestEntity
import com.khang.toeic.core.database.entity.TestItemEntity
import com.khang.toeic.core.database.entity.VocabEntity
import com.khang.toeic.core.model.ContentBundle
import com.khang.toeic.core.model.GrammarTopic
import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.RoadmapUnit
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.VocabItem

// ------------------------------------------------------------------ model -> entity

fun ContentBundle.toRows(): ContentRows = ContentRows(
    groups = groups.map { it.toEntity() },
    questions = groups.flatMap { g -> g.questions.mapIndexed { i, q -> q.toEntity(g, i) } },
    tests = tests.map { it.toEntity() },
    testItems = tests.flatMap { t -> t.items.mapIndexed { i, item -> TestItemEntity(t.id, i, item) } },
    vocab = vocab.map { it.toEntity() },
    grammar = grammar.map { it.toEntity() },
    swTasks = swTasks.map { it.toEntity() },
    units = roadmap.map { it.toEntity() },
)

fun QuestionGroup.toEntity() = QuestionGroupEntity(
    id = id, part = part, topic = topic, difficulty = difficulty, usage = usage, source = source,
    imageRef = imageRef, imageDescription = imageDescription, passages = passages,
    transcript = transcript, graphic = graphic, audioRef = audioRef, translationVi = translationVi,
)

fun Question.toEntity(group: QuestionGroup, order: Int) = QuestionEntity(
    id = id, groupId = group.id, part = group.part, orderInGroup = order, stem = stem,
    options = options, answer = answer, explanationVi = explanationVi, skillTag = skillTag,
    trapTag = trapTag, difficulty = difficulty, keyVocab = keyVocab,
)

fun TestDefinition.toEntity() = TestEntity(
    id = id, type = type, title = title, durationSec = durationSec, level = level, source = source,
)

fun VocabItem.toEntity() = VocabEntity(
    id = id, word = word, ipaUs = ipaUs, ipaUk = ipaUk, pos = pos, meaningVi = meaningVi,
    definitionEn = definitionEn, exampleEn = exampleEn, exampleVi = exampleVi,
    collocations = collocations, wordFamily = wordFamily, synonyms = synonyms, topic = topic,
    level = level, source = source,
)

fun GrammarTopic.toEntity() = GrammarTopicEntity(
    id = id, title = title, level = level, order = order, skillTag = skillTag,
    contentMd = contentMd, source = source,
)

fun SwTask.toEntity() = SwTaskEntity(
    id = id, setId = setId, skill = skill, taskNo = taskNo, prompt = prompt, imageRef = imageRef,
    imageDescription = imageDescription, infoText = infoText, requiredWords = requiredWords,
    prepSec = prepSec, responseSec = responseSec, sampleAnswer = sampleAnswer,
    template = template, usefulPhrases = usefulPhrases, difficulty = difficulty, usage = usage,
    source = source,
)

fun RoadmapUnit.toEntity() = RoadmapUnitEntity(
    id = id, level = level, order = order, title = title, description = description,
    grammarTopicIds = grammarTopicIds, vocabTopic = vocabTopic, practice = practice,
    unitTestId = unitTestId, source = source,
)

// ------------------------------------------------------------------ entity -> model

fun GroupWithQuestions.toModel() = QuestionGroup(
    id = group.id, part = group.part, topic = group.topic, difficulty = group.difficulty,
    usage = group.usage, source = group.source, imageRef = group.imageRef,
    imageDescription = group.imageDescription, passages = group.passages,
    transcript = group.transcript, graphic = group.graphic, audioRef = group.audioRef,
    translationVi = group.translationVi,
    questions = questions.sortedBy { it.orderInGroup }.map { it.toModel() },
)

fun QuestionEntity.toModel() = Question(
    id = id, stem = stem, options = options, answer = answer, explanationVi = explanationVi,
    skillTag = skillTag, trapTag = trapTag, difficulty = difficulty, keyVocab = keyVocab,
)

fun TestWithItems.toModel() = TestDefinition(
    id = test.id, type = test.type, title = test.title, durationSec = test.durationSec,
    level = test.level, items = items.sortedBy { it.position }.map { it.itemId },
    source = test.source,
)

fun VocabEntity.toModel() = VocabItem(
    id = id, word = word, ipaUs = ipaUs, ipaUk = ipaUk, pos = pos, meaningVi = meaningVi,
    definitionEn = definitionEn, exampleEn = exampleEn, exampleVi = exampleVi,
    collocations = collocations, wordFamily = wordFamily, synonyms = synonyms, topic = topic,
    level = level, source = source,
)

fun GrammarTopicEntity.toModel() = GrammarTopic(
    id = id, title = title, level = level, order = order, skillTag = skillTag,
    contentMd = contentMd, source = source,
)

fun SwTaskEntity.toModel() = SwTask(
    id = id, setId = setId, skill = skill, taskNo = taskNo, prompt = prompt, imageRef = imageRef,
    imageDescription = imageDescription, infoText = infoText, requiredWords = requiredWords,
    prepSec = prepSec, responseSec = responseSec, sampleAnswer = sampleAnswer,
    template = template, usefulPhrases = usefulPhrases, difficulty = difficulty, usage = usage,
    source = source,
)

fun RoadmapUnitEntity.toModel() = RoadmapUnit(
    id = id, level = level, order = order, title = title, description = description,
    grammarTopicIds = grammarTopicIds, vocabTopic = vocabTopic, practice = practice,
    unitTestId = unitTestId, source = source,
)
