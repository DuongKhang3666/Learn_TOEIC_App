package com.khang.toeic.core.audio

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Records the microphone to an AAC/m4a file (spec 3: MediaRecorder). The caller must hold
 * RECORD_AUDIO. Only one recording runs at a time.
 */
@Singleton
class Recorder @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private var recorder: MediaRecorder? = null
    private var output: File? = null
    private var startedAt = 0L

    val isRecording: Boolean get() = recorder != null

    /** Folder for drill recordings; cleared with the app cache. */
    fun fileFor(name: String): File = File(context.cacheDir, "recordings").apply { mkdirs() }.resolve("$name.m4a")

    /** Folder for Speaking answers kept in the history (not cleared with the cache). */
    fun keptFileFor(name: String): File = File(context.filesDir, "sw_audio").apply { mkdirs() }.resolve("$name.m4a")

    /** Starts recording into [file]; returns false if the microphone could not be opened. */
    @Synchronized
    fun start(file: File): Boolean {
        cancel()
        val r = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) MediaRecorder(context) else @Suppress("DEPRECATION") MediaRecorder()
        return try {
            r.setAudioSource(MediaRecorder.AudioSource.MIC)
            r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            r.setAudioSamplingRate(SAMPLE_RATE)
            r.setAudioEncodingBitRate(BIT_RATE)
            r.setMaxDuration(MAX_MS)
            r.setOutputFile(file.absolutePath)
            r.prepare()
            r.start()
            recorder = r
            output = file
            startedAt = System.currentTimeMillis()
            true
        } catch (e: Exception) {
            Log.w(TAG, "Cannot start recording", e)
            r.release()
            file.delete()
            false
        }
    }

    /** Stops and keeps the file; returns it, or null if nothing usable was recorded. */
    @Synchronized
    fun stop(): File? {
        val r = recorder ?: return null
        val file = output
        recorder = null
        output = null
        val ok = try {
            r.stop()
            System.currentTimeMillis() - startedAt >= MIN_MS
        } catch (e: RuntimeException) {
            // stop() throws when no audio was captured (stopped right after start).
            false
        } finally {
            r.release()
        }
        if (!ok) file?.delete()
        return file?.takeIf { ok && it.exists() }
    }

    @Synchronized
    fun cancel() {
        val r = recorder ?: return
        recorder = null
        runCatching { r.stop() }
        r.release()
        output?.delete()
        output = null
    }

    private companion object {
        const val TAG = "Recorder"
        const val SAMPLE_RATE = 44_100
        const val BIT_RATE = 96_000
        const val MAX_MS = 90_000 // Speaking Q11 answers last 60 s
        const val MIN_MS = 300L
    }
}
