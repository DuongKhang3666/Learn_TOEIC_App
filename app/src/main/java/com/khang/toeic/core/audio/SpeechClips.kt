package com.khang.toeic.core.audio

import android.content.Context
import com.khang.toeic.core.content.ContentFiles
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import java.security.MessageDigest
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Pre-generated neural TTS recordings (weakness #1). A voice pack (.zip imported like any content
 * pack) holds `tts/<key>.mp3` files; [key] identifies a line by its text and the voice that reads
 * it, so the PC generator (tools/tts-gen) and the app agree without a lookup table.
 */
object SpeechClipKey {
    const val DIR = "tts"
    val EXTENSIONS = listOf("mp3", "ogg", "m4a")

    fun normalize(text: String): String = text.trim().replace(WHITESPACE, " ")

    fun of(text: String, voice: VoiceSpec): String {
        val raw = "${voice.accent.name}|${voice.gender.name}|${voice.variant}|${normalize(text)}"
        val digest = MessageDigest.getInstance("SHA-1").digest(raw.toByteArray(Charsets.UTF_8))
        return digest.take(KEY_BYTES).joinToString("") { "%02x".format(it) }
    }

    private val WHITESPACE = Regex("\\s+")
    private const val KEY_BYTES = 10
}

/** Finds the recording of a line in the imported voice pack, if any. */
@Singleton
class SpeechClips @Inject constructor(@ApplicationContext private val context: Context) {
    private val dir: File get() = File(ContentFiles.root(context), SpeechClipKey.DIR)

    fun find(text: String, voice: VoiceSpec): File? {
        val key = SpeechClipKey.of(text, voice)
        return SpeechClipKey.EXTENSIONS.asSequence().map { File(dir, "$key.$it") }.firstOrNull { it.isFile }
    }

    /** Number of recordings installed (shown in Settings). */
    fun count(): Int = dir.listFiles()?.size ?: 0

    fun deleteAll(): Boolean = dir.deleteRecursively()
}
