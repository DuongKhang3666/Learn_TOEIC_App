package com.khang.toeic.core.content

import com.khang.toeic.core.model.ContentBundle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import java.io.File

/** Runs the validator over the real bundled content (spec 12: ContentValidator on all assets). */
class BundledContentTest {

    companion object {
        private lateinit var bundle: ContentBundle
        private val contentDir = File("src/main/assets/content")

        @BeforeClass
        @JvmStatic
        fun loadBundle() {
            bundle = ContentLoader().load { path -> File(contentDir, path).readText(Charsets.UTF_8) }
        }
    }

    @Test
    fun bundledContent_hasNoValidationErrors() {
        val report = ContentValidator().validate(bundle)
        report.warnings.forEach { println("WARN  $it") }
        assertTrue(
            "Content errors:\n" + report.errors.joinToString("\n"),
            report.isValid,
        )
    }

    @Test
    fun bundledContent_coversEveryPartAndSkill() {
        val parts = bundle.groups.map { it.part }.toSet()
        assertEquals((1..7).toSet(), parts)
        assertTrue(bundle.vocab.size >= 50)
        assertTrue(bundle.grammar.isNotEmpty())
        assertTrue(bundle.swTasks.any { it.skill.name == "SPEAKING" })
        assertTrue(bundle.swTasks.any { it.skill.name == "WRITING" })
        assertTrue(bundle.tests.any { it.type.name == "PLACEMENT" })
        assertTrue(bundle.roadmap.map { it.level }.toSet().containsAll((0..5).toSet()))
    }

    @Test
    fun bundledContent_mapsToRowsWithStableQuestionOrder() {
        val rows = bundle.toRows()
        assertEquals(bundle.groups.sumOf { it.questions.size }, rows.questions.size)
        val p3 = rows.questions.filter { it.groupId == "p3_g0001" }.sortedBy { it.orderInGroup }
        assertEquals(listOf("p3_g0001_q1", "p3_g0001_q2", "p3_g0001_q3"), p3.map { it.id })
        assertEquals(bundle.tests.sumOf { it.items.size }, rows.testItems.size)
    }
}
