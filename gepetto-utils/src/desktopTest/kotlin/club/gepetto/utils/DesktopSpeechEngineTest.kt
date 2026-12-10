package club.gepetto.utils

import kotlin.test.Test
import kotlin.test.assertTrue

class DesktopSpeechEngineTest {

    @Test
    fun testBlankAndEmptyStringsDoNotThrow() {
        DesktopSpeechEngine.speak("")
        DesktopSpeechEngine.speak("    ")
        DesktopSpeechEngine.speak("\n\t")
        assertTrue(true, "Blank inputs should be ignored gracefully")
    }

    @Test
    fun testStopWhenIdleDoesNotThrow() {
        DesktopSpeechEngine.stop()
        assertTrue(true, "Stopping an idle engine should succeed")
    }

    @Test
    fun testGCSpeakAndStopSpeechContract() {
        gCSpeak("")
        gCStopSpeech()
        assertTrue(true, "gCSpeak and gCStopSpeech contracts should execute without error")
    }
}
