package com.khang.toeic.core.audio

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import androidx.core.content.ContextCompat
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Audio focus for the app's speech and clips (spec GĐ8): an incoming call, another app taking
 * over audio, or unplugging headphones interrupts playback instead of talking over it.
 */
@Singleton
class AudioFocus @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val audioManager = context.getSystemService(AudioManager::class.java)
    private val attributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
        .build()

    /**
     * Runs [block] while holding audio focus. If focus is refused (e.g. during a call) or lost
     * while it runs, [block] is cancelled and null is returned. Ducking requests are ignored.
     */
    suspend fun <T> hold(block: suspend () -> T): T? = coroutineScope {
        val lost = AtomicBoolean(false)
        val work = async(start = CoroutineStart.LAZY) { block() }
        fun interrupt() {
            lost.set(true)
            work.cancel()
        }
        val request = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT)
            .setAudioAttributes(attributes)
            .setWillPauseWhenDucked(false)
            .setOnAudioFocusChangeListener { change ->
                if (change == AudioManager.AUDIOFOCUS_LOSS || change == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT) interrupt()
            }
            .build()
        if (audioManager.requestAudioFocus(request) != AudioManager.AUDIOFOCUS_REQUEST_GRANTED) {
            work.cancel()
            return@coroutineScope null
        }
        val noisy = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) = interrupt()
        }
        ContextCompat.registerReceiver(
            context,
            noisy,
            IntentFilter(AudioManager.ACTION_AUDIO_BECOMING_NOISY),
            ContextCompat.RECEIVER_NOT_EXPORTED,
        )
        try {
            work.await()
        } catch (e: CancellationException) {
            if (lost.get()) null else throw e
        } finally {
            context.unregisterReceiver(noisy)
            audioManager.abandonAudioFocusRequest(request)
        }
    }
}
