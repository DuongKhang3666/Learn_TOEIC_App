package com.khang.toeic.core.security

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SecureKeyStoreTest {

    private val store = SecureKeyStore()

    @Test
    fun encryptThenDecrypt_returnsOriginal() {
        val secret = "sk-test-not-a-real-key-123"
        val encrypted = store.encrypt(secret)
        assertFalse(encrypted.contains(secret))
        assertEquals(secret, store.decrypt(encrypted))
    }

    @Test
    fun sameInput_producesDifferentCiphertext() {
        assertNotEquals(store.encrypt("abc"), store.encrypt("abc"))
    }

    @Test
    fun garbage_returnsNull() {
        assertNull(store.decrypt("not-base64-%%%"))
        assertNull(store.decrypt("AAAAAAAAAAAAAAAAAAAAAAAAAAAA"))
    }
}
