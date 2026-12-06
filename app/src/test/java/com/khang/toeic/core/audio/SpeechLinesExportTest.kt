package com.khang.toeic.core.audio

import com.khang.toeic.core.content.ContentLoader
import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.feature.listening.domain.DrillSentences
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Lists every line the app may speak for the bundled Listening content, keyed like
 * [SpeechClipKey], for the PC voice-pack generator (tools/tts-gen). With the environment
 * variable TTS_LINES_OUT set, writes them as TSV: key, accent, gender, variant, text.
 * TTS_NARRATOR picks the narrator accents (comma-separated, default US).
 */
class SpeechLinesExportTest {

    private val bundle = ContentLoader().load { File("src/main/assets/content", it).readText(Charsets.UTF_8) }

    private fun collect(narrators: List<Accent>): Map<String, Pair<VoiceSpec, String>> {
        val lines = linkedMapOf<String, Pair<VoiceSpec, String>>()
        fun add(text: String, voice: VoiceSpec) {
            val key = SpeechClipKey.of(text, voice)
            val value = voice to SpeechClipKey.normalize(text)
            val old = lines.putIfAbsent(key, value)
            check(old == null || old == value) { "key clash: $key" }
        }
        fun addScript(script: AudioScript) = script.segments.filterIsInstance<AudioSegment.Speech>().forEach { add(it.text, it.voice) }

        val listening = bundle.groups.filter { it.part in 1..4 && it.audioRef == null }
        val byId: Map<String, QuestionGroup> = bundle.groups.associateBy { it.id }
        for (narrator in narrators) {
            listening.forEach { g ->
                addScript(AudioScriptBuilder.build(g, SessionMode.PRACTICE, 1, narrator))
                DrillSentences.of(g, narrator).forEach { add(it.text, it.voice) }
            }
            bundle.tests.forEach { t ->
                var number = 1
                t.items.mapNotNull(byId::get).forEach { g ->
                    if (g.part in 1..4 && g.audioRef == null) addScript(AudioScriptBuilder.build(g, SessionMode.EXAM, number, narrator))
                    number += g.questions.size
                }
            }
        }
        return lines
    }

    @Test
    fun keysAreStableAndUnique() {
        val lines = collect(listOf(Accent.US))
        assertTrue(lines.size > 1000)
        assertEquals("Hello there.", SpeechClipKey.normalize("  Hello \n there. "))
        assertEquals(
            SpeechClipKey.of("Hello there.", VoiceSpec(Accent.UK, VoiceGender.MALE, 1)),
            SpeechClipKey.of(" Hello  there.", VoiceSpec(Accent.UK, VoiceGender.MALE, 1)),
        )
        assertTrue(SpeechClipKey.of("a", VoiceSpec(Accent.US, VoiceGender.MALE)) != SpeechClipKey.of("a", VoiceSpec(Accent.US, VoiceGender.FEMALE)))
    }

    @Test
    fun exportWhenRequested() {
        val out = System.getenv("TTS_LINES_OUT") ?: return
        val narrators = (System.getenv("TTS_NARRATOR") ?: "US").split(',').map { Accent.valueOf(it.trim()) }
        val lines = collect(narrators)
        File(out).apply { parentFile?.mkdirs() }.printWriter(Charsets.UTF_8).use { w ->
            lines.forEach { (key, v) -> w.println("$key\t${v.first.accent}\t${v.first.gender}\t${v.first.variant}\t${v.second}") }
        }
        println("wrote ${lines.size} lines to $out")
    }
}
