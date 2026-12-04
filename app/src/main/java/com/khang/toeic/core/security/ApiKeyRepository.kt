package com.khang.toeic.core.security

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Stores the Claude API key encrypted with [SecureKeyStore]. Only ciphertext is persisted; the
 * key is never logged and must never be included in backups (spec 9).
 */
@Singleton
class ApiKeyRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    private val keyStore: SecureKeyStore,
) {

    val hasApiKey: Flow<Boolean> = dataStore.data.map { it[ENCRYPTED_API_KEY] != null }

    suspend fun saveApiKey(apiKey: String) {
        val trimmed = apiKey.trim()
        require(trimmed.isNotEmpty()) { "API key is empty" }
        val encrypted = keyStore.encrypt(trimmed)
        dataStore.edit { it[ENCRYPTED_API_KEY] = encrypted }
    }

    suspend fun getApiKey(): String? =
        dataStore.data.first()[ENCRYPTED_API_KEY]?.let(keyStore::decrypt)

    suspend fun clearApiKey() {
        dataStore.edit { it.remove(ENCRYPTED_API_KEY) }
    }

    private companion object {
        /** Excluded from the app's own JSON backup (spec 5.12). */
        val ENCRYPTED_API_KEY = stringPreferencesKey("encrypted_api_key")
    }
}
