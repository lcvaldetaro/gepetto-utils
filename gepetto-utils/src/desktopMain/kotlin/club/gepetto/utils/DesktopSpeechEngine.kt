package club.gepetto.utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import java.util.Locale

object DesktopSpeechEngine {
    private val speechQueue = Channel<String>(Channel.UNLIMITED)
    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var activeProcess: Process? = null

    // Preferred localized voices on macOS by ISO-639-1 language code
    private val macVoicePreferences = mapOf(
        "pt" to listOf("Luciana", "Joana"),
        "es" to listOf("Mónica", "Paulina"),
        "fr" to listOf("Amélie", "Thomas"),
        "de" to listOf("Anna"),
        "it" to listOf("Alice"),
        "en" to listOf("Samantha")
    )

    init {
        scope.launch {
            for (text in speechQueue) {
                if (text.isNotBlank()) {
                    speakSynchronous(text)
                }
            }
        }
    }

    /**
     * Queues the text to be spoken sequentially on a background thread.
     */
    fun speak(text: String) {
        if (text.isNotBlank()) {
            speechQueue.trySend(text)
        }
    }

    /**
     * Immediately stops current speech and clears all pending speech in the queue.
     */
    fun stop() {
        // Drain pending queue items
        while (speechQueue.tryReceive().isSuccess) {}

        // Forcibly terminate the currently executing speech process
        try {
            activeProcess?.destroyForcibly()
        } catch (_: Exception) {
        } finally {
            activeProcess = null
        }
    }

    private fun speakSynchronous(text: String) {
        val os = System.getProperty("os.name").lowercase()
        val lang = Locale.getDefault().language.lowercase()

        try {
            when {
                os.contains("mac") -> {
                    speakMac(text, lang)
                }
                os.contains("win") -> {
                    speakWindows(text, lang)
                }
                else -> {
                    speakLinux(text)
                }
            }
        } catch (e: Exception) {
            System.err.println("DesktopSpeechEngine: error synthesizing speech: ${e.message}")
        } finally {
            activeProcess = null
        }
    }

    private fun speakMac(text: String, lang: String) {
        val preferredVoices = macVoicePreferences[lang]
        if (!preferredVoices.isNullOrEmpty()) {
            for (voice in preferredVoices) {
                try {
                    val pb = ProcessBuilder("say", "-v", voice, text)
                    val proc = pb.start()
                    activeProcess = proc
                    val exit = proc.waitFor()
                    if (exit == 0) return
                } catch (_: Exception) {
                    // Try next voice in list
                }
            }
        }

        // Fallback to default voice
        try {
            val pb = ProcessBuilder("say", text)
            val proc = pb.start()
            activeProcess = proc
            proc.waitFor()
        } catch (e: Exception) {
            System.err.println("DesktopSpeechEngine: macOS 'say' failed: ${e.message}")
        }
    }

    private fun speakWindows(text: String, lang: String) {
        val escapedText = text.replace("'", "''").replace("\"", "`\"")
        val command = """
            Add-Type -AssemblyName System.Speech;
            ${'$'}synth = New-Object System.Speech.Synthesis.SpeechSynthesizer;
            ${'$'}voice = ${'$'}synth.GetInstalledVoices() | Where-Object { ${'$'}_.VoiceInfo.Culture.TwoLetterISOLanguageName -eq '$lang' } | Select-Object -First 1;
            if (${'$'}voice) { ${'$'}synth.SelectVoice(${'$'}voice.VoiceInfo.Name) };
            ${'$'}synth.Speak('$escapedText')
        """.trimIndent()

        val pb = ProcessBuilder("powershell", "-NoProfile", "-NonInteractive", "-Command", command)
        pb.redirectErrorStream(true)
        val proc = pb.start()
        activeProcess = proc
        proc.waitFor()
    }

    private fun speakLinux(text: String) {
        try {
            val pb = ProcessBuilder("spd-say", text)
            val proc = pb.start()
            activeProcess = proc
            proc.waitFor()
        } catch (_: Exception) {
            // No spd-say installed
        }
    }
}
