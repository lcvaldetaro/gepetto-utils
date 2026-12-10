@file:kotlin.jvm.JvmName("UtilsKt")
@file:kotlin.jvm.JvmMultifileClass
package club.gepetto.utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

expect val ioDispatcher: kotlinx.coroutines.CoroutineDispatcher

/**
 * Triggers platform-specific text-to-speech engine to speak the given text content.
 *
 * @param text The text message to speak out loud.
 */
expect fun gCSpeak(text: String)

/**
 * Stops or cancels any currently active or queued text-to-speech playback.
 */
expect fun gCStopSpeech()

/**
 * Detects if the current application context is running on a Chromebook platform.
 *
 * @param context The platform-specific application context.
 * @return True if running on a Chromebook, false otherwise.
 */
expect fun isRunningOnChromebook(context: Any): Boolean

expect object GcAppInfo {
    var application_Context: Any?
    var versionCode: Long?
    var versionName: String?
    var ttsHandle: Any?
    var appPackageFolder: String
    var releaseVersion: Boolean
}

/**
 * Launches a coroutine job on the platform I/O dispatcher.
 *
 * @param function The block of code to run asynchronously on the I/O thread pool.
 */
fun ioCoroutine (function: () -> Unit) {
    CoroutineScope(ioDispatcher).launch {
        function()
    }
}

/**
 * Launches a coroutine job on the main/UI thread dispatcher.
 *
 * @param function The block of code to run on the main UI thread.
 */
fun mainCoroutine (function: () -> Unit) {
    CoroutineScope(Dispatchers.Main).launch {
        function()
    }
}
