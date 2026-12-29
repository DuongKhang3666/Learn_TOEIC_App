package com.khang.toeic.feature.extras

import com.khang.toeic.core.content.ContentLoader
import com.khang.toeic.core.data.ExtrasRepository
import com.khang.toeic.core.data.PracticeSets
import com.khang.toeic.core.data.SetScore
import com.khang.toeic.core.model.ConfusableFill
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.TranscriptLine
import com.khang.toeic.core.model.VocabItem
import com.khang.toeic.feature.stats.AchievementInput
import com.khang.toeic.feature.stats.Achievements
import com.khang.toeic.feature.stats.RetentionAdvice
import com.khang.toeic.feature.stats.RetentionCheck
import com.khang.toeic.feature.stats.XpLevel
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

class ExtrasTest {

    private val repo = ExtrasRepository { name -> File("src/main/assets/content", name).takeIf { it.isFile }?.readText(Charsets.UTF_8) }

    @Test
    fun bundledConfusables_parseAndEveryFillHasOneBlankAndAnAnswerInTheGroup() = runTest {
        val groups = repo.confusables()
        assertTrue(groups.size >= 60)
        groups.forEach { g ->
            assertEquals(g.id, g.words.size, g.notes.size)
            assertTrue(g.id, g.fills.size >= 3)
            g.fills.forEach { f ->
                assertEquals(f.sentence, 1, f.sentence.split(ConfusableFill.BLANK).size - 1)
                assertTrue(f.sentence, f.answer in g.words)
            }
        }
        assertEquals(groups.size, groups.map { it.id }.distinct().size)
    }

    @Test
    fun confusablesFor_findsTheGroupOfAWordIgnoringCase() = runTest {
        val first = repo.confusables().first()
        val found = repo.confusablesFor(first.words.first().uppercase())
        assertTrue(found.any { it.id == first.id })
        assertTrue(repo.confusablesFor("zzzz-not-a-word").isEmpty())
    }

    @Test
    fun bundledErrors_markARealTokenAsWrong() = runTest {
        val items = repo.errors()
        assertTrue(items.size >= 150)
        items.forEach { e ->
            assertTrue(e.id, e.wrong.isNotEmpty())
            assertTrue(e.id, e.wrong.all { it in e.tokens.indices })
            assertFalse(e.id, e.tokens.joinToString(" ") == e.correct)
        }
    }

    @Test
    fun guide_dropsWebOnlyBlocksOnAndroid() = runTest {
        val sections = repo.guide()
        assertTrue(sections.isNotEmpty())
        assertTrue(sections.flatMap { it.blocks }.none { it.only == "web" })
        assertTrue(sections.flatMap { it.blocks }.any { it.only == "android" })
    }

    @Test
    fun chunk_mergesAShortTailIntoThePreviousSet() {
        assertEquals(listOf(10, 10, 13), PracticeSets.chunk((1..33).toList()).map { it.size })
        assertEquals(listOf(10, 10, 6), PracticeSets.chunk((1..26).toList()).map { it.size })
        assertEquals(listOf(7), PracticeSets.chunk((1..7).toList()).map { it.size })
        assertTrue(PracticeSets.chunk(emptyList<Int>()).isEmpty())
    }

    @Test
    fun nextIndex_isTheFirstSetNotPassed() {
        val scores = mapOf("a" to SetScore(9, 10, 1), "b" to SetScore(5, 10, 2))
        assertEquals(1, PracticeSets.nextIndex(listOf("a", "b", "c"), scores))
        assertNull(PracticeSets.nextIndex(listOf("a"), scores))
        assertTrue(SetScore(7, 10, 1).passed)
        assertFalse(SetScore(6, 10, 1).passed)
    }

    private fun word(i: Int, topic: String = "office", level: Int = 1, example: String? = "We will meet the client at noon today.") =
        VocabItem(id = "v$i", word = "word$i", pos = "n", meaningVi = "nghĩa $i", exampleEn = example, exampleVi = "câu $i", topic = topic, level = level)

    @Test
    fun lessons_areStableAndSkipMyWords() {
        val all = (1..25).map { word(it) } + word(99, topic = "mine")
        val a = LessonCatalog.lessons(all.shuffled(Random(1)), LessonKind.QUIZ, "office", 1)
        val b = LessonCatalog.lessons(all.shuffled(Random(2)), LessonKind.QUIZ, "office", 1)
        assertEquals(a.map { l -> l.words.map { it.id } }, b.map { l -> l.words.map { it.id } })
        assertEquals("vq:office:1:1", a.first().setId)
        assertTrue(LessonCatalog.topics(all, LessonKind.QUIZ).none { it.first == "mine" })
    }

    @Test
    fun builderLessons_needAnExampleOfFiveToFourteenWords() {
        assertTrue(LessonCatalog.usableForBuilder(word(1)))
        assertFalse(LessonCatalog.usableForBuilder(word(2, example = "Too short.")))
        assertFalse(LessonCatalog.usableForBuilder(word(3, example = null)))
    }

    @Test
    fun quiz_hasFourDistinctOptionsIncludingTheAnswer() {
        val pool = (1..20).map { word(it) }
        val qs = VocabQuizBuilder.build(pool.take(10), pool, QuizMode.MEANING, Random(3))
        assertEquals(10, qs.size)
        qs.forEach { q ->
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.map { it.meaningVi }.distinct().size)
            assertEquals(q.word.id, q.options[q.answer].id)
        }
    }

    @Test
    fun builder_shufflesTilesAndChecksByText() {
        val item = BuilderItem.of("Please send the report by Friday.", "", Random(4))
        assertEquals(BuilderItem.words(item.en).sorted(), item.tiles.sorted())
        assertTrue(item.tiles != BuilderItem.words(item.en))
        assertTrue(BuilderItem.matches(item.en, listOf("Please", "send", "the", "report", "by", "Friday.")))
        assertFalse(BuilderItem.matches(item.en, listOf("send", "Please", "the", "report", "by", "Friday.")))
    }

    @Test
    fun roleplay_pairsEachLineWithItsTranslation() {
        val group = QuestionGroup(
            id = "g", part = 3, topic = "office", difficulty = 1,
            transcript = listOf(TranscriptLine("W", text = "Hello."), TranscriptLine("M", text = "Hi there.")),
            translationVi = "W: Xin chào.\nM: Chào bạn.",
            questions = emptyList(),
        )
        val lines = Roleplay.lines(group)
        assertNotNull(lines)
        assertEquals(listOf("Xin chào.", "Chào bạn."), lines!!.map { it.vi })
        assertNull(Roleplay.lines(group.copy(translationVi = "W: Xin chào.")))
    }

    @Test
    fun bundledPart3_hasManyConversationsForRolePlay() {
        val bundle = ContentLoader().load { File("src/main/assets/content", it).readText(Charsets.UTF_8) }
        val usable = bundle.groups.filter { it.part == 3 }.count { Roleplay.lines(it) != null }
        assertTrue("usable=$usable", usable >= 200)
    }

    @Test
    fun xpLevels_followFiftyLTimesLMinusOne() {
        assertEquals(1, XpLevel.of(0).level)
        assertEquals(1, XpLevel.of(99).level)
        assertEquals(2, XpLevel.of(100).level)
        assertEquals(3, XpLevel.of(300).level)
        assertEquals(200, XpLevel.of(100).toNext)
        assertEquals(0.5f, XpLevel.of(200).progress, 0.001f)
    }

    @Test
    fun badges_unlockAtTheirGoal() {
        val none = Achievements.badges(AchievementInput())
        assertTrue(none.none { it.unlocked })
        val some = Achievements.badges(AchievementInput(knownWords = 100, longestStreak = 7))
        assertEquals(4, some.count { it.unlocked })
    }

    @Test
    fun retentionAdvice_needsThirtyReviewsAndComparesWithTheTarget() {
        assertEquals(RetentionAdvice.TOO_FEW, RetentionCheck.advice(20, 29, 0.9f))
        assertEquals(RetentionAdvice.LOW, RetentionCheck.advice(70, 100, 0.9f))
        assertEquals(RetentionAdvice.OK, RetentionCheck.advice(88, 100, 0.9f))
        assertEquals(RetentionAdvice.HIGH, RetentionCheck.advice(99, 100, 0.85f))
    }
}
