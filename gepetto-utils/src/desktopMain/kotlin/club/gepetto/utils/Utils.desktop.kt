@file:JvmName("UtilsKt")
@file:JvmMultifileClass
package club.gepetto.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import jni.GcCutils
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Base64
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Extracts a ComponentActivity from the given context object.
 *
 * @param context The context object.
 * @return The extracted ComponentActivity, or null if it cannot be extracted or is not supported.
 */
fun extractComponentAcivityFromContext(context: Any): Any? = null

/**
 * Installs an asset file to a target folder.
 *
 * @param ctx The context object.
 * @param folder The target directory.
 * @param name The name of the asset.
 * @param overwrite Whether to overwrite the file if it already exists.
 */
fun gcInstallAssetFile(ctx: Any, folder: String, name: String, overwrite: Boolean = true) {
    // Stub
}

/**
 * Reads a text file located inside the application's files folder.
 *
 * @param fileName The name of the file to read.
 * @return The text content of the file, or an empty string if reading fails.
 */
fun readTextFileInFilesFolder(fileName: String): String {
    var result = ""
    try {
        val file = File(GcAppInfo.filesDir, fileName)
        if (file.exists()) {
            result = file.readText()
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return result
}

/**
 * Copies an asset to the application's files folder.
 *
 * @param assetName The name of the asset to copy.
 * @param overwrite Whether to overwrite the file if it already exists.
 */
fun copyAssetToFilesFolder(assetName: String, overwrite: Boolean = true) {
    // Stub
}

/**
 * Copies data from the input stream to the output stream.
 *
 * @param ins The InputStream to read from.
 * @param outs The OutputStream to write to.
 */
fun gcCopyFile(ins: InputStream, outs: OutputStream) {
    val bytes = ByteArray(2048)
    try {
        var c = ins.read(bytes)
        while (c != -1) {
            outs.write(bytes, 0, c)
            c = ins.read(bytes)
        }
        ins.close()
        outs.close()
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

/**
 * Displays a toast message.
 *
 * @param ctx The context object.
 * @param msg The message text to display.
 */
fun gcToast(ctx: Any, msg: String) {
    println("Toast: $msg")
}

/**
 * Formats a time stamp into a human-readable display string.
 *
 * @param timeStamp The timestamp to format.
 * @return The formatted date and time string.
 */
fun gcDisplayableTime(timeStamp: Long): String {
    val sdf = SimpleDateFormat("MMM dd,yyyy HH:mm")
    val resultdate = Date(timeStamp)
    return sdf.format(resultdate)
}

/**
 * Converts a local time stamp to UTC time stamp.
 *
 * @param time The local timestamp to convert.
 * @return The converted UTC timestamp.
 */
fun gcLocalToUTC(time: Long): Long {
    try {
        val dateFormat = SimpleDateFormat("yyyy.MM.dd HH:mm:ss")
        val date = Date(time)
        dateFormat.timeZone = TimeZone.getTimeZone("UTC")
        val strDate: String = dateFormat.format(date)
        val dateFormatLocal = SimpleDateFormat("yyyy.MM.dd HH:mm:ss")
        val utcDate: Date = dateFormatLocal.parse(strDate)!!
        return utcDate.time
    } catch (e: Exception) {
        e.printStackTrace()
    }
    return time
}

/**
 * Retrieves the application version name.
 *
 * @param ctx The context object.
 * @return The version name string.
 */
fun gcGetAppVersion(ctx: Any): String = GcAppInfo.versionName ?: "1.0"

/**
 * Retrieves the application version/build code.
 *
 * @param ctx The context object.
 * @return The version code as a long.
 */
fun gcGetAppBuild(ctx: Any): Long = GcAppInfo.versionCode ?: 1L

/**
 * Retrieves the application root folder path.
 *
 * @param ctx The context object.
 * @return The application folder path.
 */
fun gcGetAppFolder(ctx: Any): String = "./"

/**
 * Retrieves the application files directory path.
 *
 * @param ctx The context object.
 * @return The files directory path.
 */
fun gcGetAppFilesFolder(ctx: Any): String = "./files/"

/**
 * Sets up the text-to-speech engine.
 *
 * @param ctx The context object.
 */
fun gCsetupTextToSpeech(ctx: Any) {
    // Stub
}

/**
 * Retrieves a handler/instance for the text-to-speech system.
 *
 * @param ctx The context object.
 * @return The text-to-speech handler object.
 */
fun gCtextToSpeechHandler(ctx: Any): Any = Any()

/**
 * Speaks the given text using text-to-speech.
 *
 * @param text The text to speak.
 */
actual fun gCSpeak(text: String) {
    DesktopSpeechEngine.speak(text)
}

/**
 * Stops or cancels any currently active or queued text-to-speech playback.
 */
actual fun gCStopSpeech() {
    DesktopSpeechEngine.stop()
}

/**
 * Checks whether the current platform architecture is 64-bit.
 *
 * @return True if the platform is 64-bit, false otherwise.
 */
fun gCIs64Bits() = GcCutils.is64Bits()

/**
 * Checks whether the current platform architecture is ARM.
 *
 * @return True if the platform is ARM, false otherwise.
 */
fun gCIsArm() = GcCutils.isArm()

/**
 * Plays a MIDI audio file.
 *
 * @param midiFile The path to the MIDI file to play.
 * @return A platform-specific handler or result object.
 */
fun Any.playMidFile(midiFile: String): Any = Any()

/**
 * Checks whether the string contains only letters (a-z, A-Z).
 *
 * @return True if the string is letters-only, false otherwise.
 */
fun String.isLettersOnly(): Boolean {
    var lettersOnly = true
    var i = 0
    while (i < this.length) {
        val c = this.substring(i)
        i++
        if ((c >= "a" && c <= "z") || (c >= "A" && c <= "Z"))
            continue
        lettersOnly = false
        break
    }
    return lettersOnly
}

/**
 * Checks whether the string contains only numbers (0-9).
 *
 * @return True if the string is numbers-only, false otherwise.
 */
fun String.isNumbersOnly(): Boolean {
    var numbersOnly = true
    var i = 0
    while (i < this.length) {
        val c = this.substring(i)
        i++
        if (c >= "0" && c <= "9")
            continue
        numbersOnly = false
        break
    }
    return numbersOnly
}

val Any.isDebuggable: Boolean
    get() = true

/**
 * Converts a Compose Color to an ARGB integer value.
 *
 * @return The ARGB representation of the color.
 */
fun Color.toInt(): Int {
    return this.toArgb()
}

/**
 * Encodes the string to a Base64-encoded string.
 *
 * @return The Base64 encoded representation.
 */
fun String.toBase64(): String {
    return Base64.getEncoder().encodeToString(this.toByteArray(Charsets.UTF_8))
}

/**
 * Decodes a Base64-encoded string back to its original plain text.
 *
 * @return The decoded plain text string.
 */
fun String.fromBase64(): String {
    return String(Base64.getDecoder().decode(this), Charsets.UTF_8)
}

/**
 * Extracts the first word from a space-separated string.
 *
 * @return The first word of the string.
 */
fun String.firstWord(): String {
    val splt = this.split(" ")
    return splt[0]
}

/**
 * Checks whether the application is running on a Chromebook.
 *
 * @param context The context object.
 * @return True if running on a Chromebook, false otherwise.
 */
actual fun isRunningOnChromebook(context: Any): Boolean = false
