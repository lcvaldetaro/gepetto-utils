package club.gepetto.utils

import android.content.Context
import android.media.MediaPlayer

import java.io.File
import java.io.IOException

class GcMediaPlayer(val file: File) {
    private var mediaPlayer: MediaPlayer? = null

    /**
     * Plays the media file asynchronously using Android's MediaPlayer.
     */
    fun play() {
        if (!file.exists()) {
            return
        }

        stop()

        mediaPlayer = MediaPlayer().apply {
            try {
                setDataSource(file.path)

                setOnPreparedListener { it.start() }

                setOnCompletionListener {
                    it.release()
                    mediaPlayer = null
                    true
                }

                setOnErrorListener { _, what, extra ->
                    stop()
                    true
                }

                prepareAsync()
            }
            catch (e: IOException) {
                e.printStackTrace()
                mediaPlayer = null
            }
            catch (e: IllegalArgumentException) {
                e.printStackTrace()
                mediaPlayer = null
            }
        }
    }

    /**
     * Stops the playback and releases the MediaPlayer resources.
     */
    fun stop() {
        if (mediaPlayer?.isPlaying == true || mediaPlayer?.isLooping == true) {
            mediaPlayer?.stop()
        }
        mediaPlayer?.release()
        mediaPlayer = null
    }
}

/**
 * Starts or resumes playback of the MediaPlayer.
 */
fun MediaPlayer.play() {
    try { this.start() } catch (e: Exception) {}
}

/**
 * Pauses the playback and resets the playback position to the beginning.
 */
fun MediaPlayer.halt() {
    try { this.pause(); this.seekTo(0 ) } catch (e: Exception) {}
}

/**
 * Creates and plays a MediaPlayer for a raw resource ID.
 *
 * @param context the Context to load the resource from
 * @param resid the raw resource ID of the media file
 */
fun playMediaFileFromResources(context: Context?, resid: Int) {
    try {
        if (context != null) {
            val mediaPlayer = MediaPlayer.create(context, resid)
            mediaPlayer?.setOnCompletionListener { it.release() }
            mediaPlayer?.start()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

/**
 * Convenience function to play a media file from resources.
 *
 * @param context the Context to load the resource from
 * @param resid the raw resource ID of the media file
 */
fun playMediaFile(
    context: Context?,
    resid: Int,
) {
    playMediaFileFromResources(context, resid)
}
