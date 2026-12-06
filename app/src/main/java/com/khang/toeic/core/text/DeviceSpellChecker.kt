package com.khang.toeic.core.text

import android.content.Context
import android.view.textservice.SentenceSuggestionsInfo
import android.view.textservice.SpellCheckerSession
import android.view.textservice.SuggestionsInfo
import android.view.textservice.TextInfo
import android.view.textservice.TextServicesManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.util.Locale
import javax.inject.Inject
import kotlin.coroutines.resume

/**
 * Offline spelling check with the phone's own spell checker service (weakness #5). Returns the
 * words it flags as typos, or null when no English spell checker is available.
 */
class DeviceSpellChecker @Inject constructor(@ApplicationContext private val context: Context) {

    suspend fun misspelled(text: String): List<String>? {
        if (text.isBlank()) return emptyList()
        return withContext(Dispatchers.Main) {
            val tsm = context.getSystemService(Context.TEXT_SERVICES_MANAGER_SERVICE) as? TextServicesManager
                ?: return@withContext null
            withTimeoutOrNull(TIMEOUT_MS) {
                suspendCancellableCoroutine { cont ->
                    var session: SpellCheckerSession? = null
                    val listener = object : SpellCheckerSession.SpellCheckerSessionListener {
                        override fun onGetSuggestions(results: Array<out SuggestionsInfo>?) = Unit

                        override fun onGetSentenceSuggestions(results: Array<out SentenceSuggestionsInfo>?) {
                            val words = mutableListOf<String>()
                            results.orEmpty().filterNotNull().forEach { sentence ->
                                for (i in 0 until sentence.suggestionsCount) {
                                    val info = sentence.getSuggestionsInfoAt(i) ?: continue
                                    if (info.suggestionsAttributes and SuggestionsInfo.RESULT_ATTR_LOOKS_LIKE_TYPO == 0) continue
                                    val start = sentence.getOffsetAt(i)
                                    val end = start + sentence.getLengthAt(i)
                                    if (start >= 0 && end <= text.length) words += text.substring(start, end)
                                }
                            }
                            session?.close()
                            if (cont.isActive) cont.resume(words.distinct())
                        }
                    }
                    session = runCatching { tsm.newSpellCheckerSession(null, Locale.US, listener, false) }.getOrNull()
                    if (session == null) {
                        cont.resume(null)
                        return@suspendCancellableCoroutine
                    }
                    session.getSentenceSuggestions(arrayOf(TextInfo(text)), SUGGESTIONS)
                    cont.invokeOnCancellation { session.close() }
                }
            }
        }
    }

    private companion object {
        const val TIMEOUT_MS = 4_000L
        const val SUGGESTIONS = 3
    }
}
