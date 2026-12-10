package club.gepetto.utils

import java.io.File

class GcMediaPlayer(val file: File) {
    /**
     * Plays the media file on desktop.
     */
    fun play() {
        // Stub
    }

    /**
     * Stops the media playback on desktop.
     */
    fun stop() {
        // Stub
    }
}

class MediaPlayer {
    /**
     * Starts or resumes media playback.
     */
    fun start() {}
    /**
     * Pauses media playback.
     */
    fun pause() {}
    /**
     * Seeks to specified time position in milliseconds.
     *
     * @param msec The offset in milliseconds from the start to seek to.
     */
    fun seekTo(msec: Int) {}
    /**
     * Releases resources associated with this media player.
     */
    fun release() {}
    /**
     * Stops media playback.
     */
    fun stop() {}
    val isPlaying: Boolean = false
    val isLooping: Boolean = false
}

/**
 * Extension function to play media on the MediaPlayer instance (stub).
 */
fun MediaPlayer.play() {
    // Stub
}

/**
 * Extension function to halt media playback on the MediaPlayer instance (stub).
 */
fun MediaPlayer.halt() {
    // Stub
}

/**
 * Plays a media file from application resources.
 *
 * @param context The context object.
 * @param resid The resource ID of the media file.
 */
fun playMediaFileFromResources(context: Any?, resid: Int) {
    // Stub
}

/**
 * Plays a media file.
 *
 * @param context The context object.
 * @param resid The resource ID of the media file.
 */
fun playMediaFile(
    context: Any?,
    resid: Int,
) {
    // Stub
}
