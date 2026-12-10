package club.gepetto.utils

import platform.AVFAudio.AVSpeechSynthesizer
import platform.AVFAudio.AVSpeechUtterance

private val synthesizer by lazy { AVSpeechSynthesizer() }

actual fun gCSpeak(text: String) {
    if (text.isBlank()) return
    synthesizer.speakUtterance(AVSpeechUtterance(string = text))
}

actual fun gCStopSpeech() {
    synthesizer.stopSpeakingAtBoundary(platform.AVFAudio.AVSpeechBoundary.AVSpeechBoundaryImmediate)
}

actual fun isRunningOnChromebook(context: Any): Boolean = false
