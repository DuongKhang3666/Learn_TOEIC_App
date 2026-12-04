package com.khang.toeic.feature.questiontools

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class WordAtTest {
    private val text = "M (US): The company's new-hire forms are due, aren't they?"

    @Test
    fun findsWordAroundOffset() {
        assertEquals("company's", wordAt(text, text.indexOf("company") + 3))
        assertEquals("new-hire", wordAt(text, text.indexOf("hire")))
        assertEquals("aren't", wordAt(text, text.indexOf("aren")))
    }

    @Test
    fun offsetJustAfterWordStillMatches() {
        assertEquals("due", wordAt(text, text.indexOf("due") + 3)) // on the comma
    }

    @Test
    fun spacesAndPunctuationGiveNull() {
        assertNull(wordAt(text, text.indexOf(":") + 1)) // the space after ':' follows ':' not a word
        assertNull(wordAt("", 0))
        assertNull(wordAt("--  ", 1))
    }
}
