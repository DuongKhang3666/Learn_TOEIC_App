package com.khang.toeic.core.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WordFormsTest {

    private fun has(word: String, base: String) =
        assertTrue("$word → $base: ${WordForms.candidates(word)}", base in WordForms.candidates(word))

    @Test
    fun firstCandidateIsTheCleanedWord() {
        assertEquals("invoice", WordForms.candidates("Invoice,").first())
        assertEquals("company", WordForms.candidates("company's").first())
        assertTrue(WordForms.candidates("  ...  ").isEmpty())
    }

    @Test
    fun commonInflections() {
        has("companies", "company")
        has("invoices", "invoice")
        has("boxes", "box")
        has("shelves", "shelf")
        has("applied", "apply")
        has("used", "use")
        has("planned", "plan")
        has("worked", "work")
        has("making", "make")
        has("running", "run")
        has("shipping", "ship")
        has("quickly", "quick")
    }

    @Test
    fun doesNotStripDoubleS() {
        assertTrue("busines" !in WordForms.candidates("business"))
    }
}
