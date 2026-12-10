package club.gepetto.utils

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

actual val ioDispatcher: CoroutineDispatcher = Dispatchers.Default

/**
 * Speaks the given text using the platform's text-to-speech engine. Stub implementation on WasmJs.
 *
 * @param text The text to speak.
 */
actual fun gCSpeak(text: String) {
    // Stub
}

/**
 * Stops the platform's text-to-speech engine. Stub implementation on WasmJs.
 */
actual fun gCStopSpeech() {
    // Stub
}

/**
 * Checks whether the application is running on a Chromebook. Stub implementation on WasmJs.
 *
 * @param context The context object.
 * @return True if running on a Chromebook, false otherwise.
 */
actual fun isRunningOnChromebook(context: Any): Boolean = false
