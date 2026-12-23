package com.khang.toeic.core.audio

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.khang.toeic.core.content.ContentFiles
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

/** Plays recorded audio (groups with audioRef: imported files, else assets/) through Media3 ExoPlayer. */
@Singleton
class AudioClipPlayer @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private var player: ExoPlayer? = null

    /** Plays the asset to the end; returns false if it could not be played. */
    suspend fun play(assetPath: String, speed: Float): Boolean = playUri(ContentFiles.audioUri(context, assetPath), speed)

    /** Plays a local file (e.g. the learner's own recording) to the end. */
    suspend fun playFile(file: java.io.File, speed: Float = 1f): Boolean = playUri(android.net.Uri.fromFile(file).toString(), speed)

    /** Plays a Media3 URI (file://, asset:///) to the end. */
    suspend fun playUri(uri: String, speed: Float): Boolean = withContext(Dispatchers.Main) {
        val exo = player ?: ExoPlayer.Builder(context).build().also { player = it }
        suspendCancellableCoroutine { cont ->
            val listener = object : Player.Listener {
                override fun onPlaybackStateChanged(state: Int) {
                    if (state == Player.STATE_ENDED && cont.isActive) {
                        exo.removeListener(this)
                        cont.resume(true)
                    }
                }

                override fun onPlayerError(error: PlaybackException) {
                    exo.removeListener(this)
                    if (cont.isActive) cont.resume(false)
                }
            }
            exo.addListener(listener)
            exo.setMediaItem(MediaItem.fromUri(uri))
            exo.setPlaybackSpeed(speed)
            exo.prepare()
            exo.play()
            cont.invokeOnCancellation {
                exo.removeListener(listener)
                exo.stop()
            }
        }
    }

    fun stop() {
        player?.stop()
    }

    fun release() {
        player?.release()
        player = null
    }
}
