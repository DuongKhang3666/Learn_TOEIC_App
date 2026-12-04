package com.khang.toeic.core.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VocabSearchTest {

    @Test
    fun buildsPrefixQuery_perToken() {
        assertEquals("hợp* đồng*", VocabSearch.toFtsQuery("  Hợp   đồng "))
    }

    @Test
    fun stripsFtsOperators() {
        assertEquals("contract* or*", VocabSearch.toFtsQuery("contract\" OR*"))
    }

    @Test
    fun returnsNull_forBlankOrSymbolsOnly() {
        assertNull(VocabSearch.toFtsQuery("   "))
        assertNull(VocabSearch.toFtsQuery("*\"-"))
    }
}
