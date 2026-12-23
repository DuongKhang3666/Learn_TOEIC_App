package com.khang.toeic.core.audio

import android.content.Context
import android.net.Uri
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

/**
 * Finds the recording of a line: an imported voice pack (files/content/tts/) wins, else the
 * recordings bundled in the APK (assets/tts/, copied by tools/tts-gen before the build).
 */
@Singleton
class SpeechClips @Inject constructor(@ApplicationContext private val context: Context) {
    private val dir: File get() = File(ContentFiles.root(context), SpeechClipKey.DIR)

    /** Media3 URI of the line's recording, or null when the device TTS has to read it. */
    fun find(text: String, voice: VoiceSpec): String? {
        val key = SpeechClipKey.of(text, voice)
        for (ext in SpeechClipKey.EXTENSIONS) {
            val file = File(dir, "$key.$ext")
            if (file.isFile) return Uri.fromFile(file).toString()
        }
        // Bundled recordings are stored uncompressed, so openFd is a cheap existence check
        // (no listing of thousands of names on the playback path).
        for (ext in SpeechClipKey.EXTENSIONS) {
            val path = "${SpeechClipKey.DIR}/$key.$ext"
            val exists = runCatching { context.assets.openFd(path).close() }.isSuccess
            if (exists) return "asset:///$path"
        }
        return null
    }

    /** Number of imported recordings (shown in Settings). */
    fun count(): Int = dir.listFiles()?.size ?: 0

    /** Number of recordings that ship with the app (lists assets/tts: call off the main thread). */
    fun bundledCount(): Int = runCatching { context.assets.list(SpeechClipKey.DIR)?.size }.getOrNull() ?: 0

    fun deleteAll(): Boolean = dir.deleteRecursively()
}
