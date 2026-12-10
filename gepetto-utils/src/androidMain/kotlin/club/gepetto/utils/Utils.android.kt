@file:JvmName("UtilsKt")
@file:JvmMultifileClass
package club.gepetto.utils

import android.app.Application
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ApplicationInfo
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.speech.tts.TextToSpeech
import android.speech.tts.TextToSpeech.OnInitListener
import android.util.Base64
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import club.gepetto.utils.GcAppInfo.ttsHandle
import jni.GcCutils
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Extracts a ComponentActivity from the given Context, unwrapping it if it is a ContextWrapper.
 *
 * @param context the Context to extract the activity from
 * @return the extracted ComponentActivity, or null if it cannot be found
 */
fun extractComponentAcivityFromContext (context: Context): ComponentActivity? {
    var currentContext = context
    if (currentContext is ComponentActivity) {
        return currentContext
    }
    else {
        while (currentContext is ContextWrapper) {
            if (currentContext is ComponentActivity)
                return currentContext
            currentContext = currentContext.baseContext
        }
    }
    return null
}

/**
 * Copies a file from assets to the specified folder.
 *
 * @param ctx the Context to access asset manager
 * @param folder the destination folder path
 * @param name the name of the asset file
 * @param overwrite if true, overwrites any existing file
 */
fun gcInstallAssetFile(ctx: Context, folder: String, name: String, overwrite: Boolean = true) {
    val file = File("${folder}/${name}")

    if (!overwrite && file.exists()) {
        return
    }

    try {
        val os = FileOutputStream(file)
        gcCopyFile(ctx.assets.open(name), os)
    } catch (e: Exception) {
    }
}

/**
 * Reads the content of a text file located in the application's files directory.
 *
 * @param fileName the name of the file to read
 * @return the file content as a String, or an empty string if reading fails
 */
fun readTextFileInFilesFolder(fileName: String): String {
    var result = ""
    try {
        val file = File(GcAppInfo.filesDir, fileName)
        if (file.exists()) {
            result = file.readText()
        }
    } catch (e: Exception) {
    }
    return result
}

/**
 * Copies an asset file to the application's files directory.
 *
 * @param assetName the name of the asset to copy
 * @param overwrite if true, overwrites the destination file if it exists
 */
fun copyAssetToFilesFolder(assetName: String, overwrite: Boolean = true) {
    if (GcAppInfo.filesDir != null) {
        val destFile = File(GcAppInfo.filesDir, assetName)

        if (!destFile.exists() || overwrite) {
            (GcAppInfo.application_Context as Application).assets.open(assetName).use { inputStream ->
                FileOutputStream(destFile).use { outputStream ->
                    inputStream.copyTo(outputStream)
                }
            }
        }
    }
}

/**
 * Copies data from an InputStream to an OutputStream.
 *
 * @param in the input stream to copy from
 * @param out the output stream to copy to
 * @throws IOException if an I/O error occurs
 */
@Throws(IOException::class)
fun gcCopyFile(`in`: InputStream, out: OutputStream) {
    val bytes = ByteArray(2048)
    try {
        var c = `in`.read(bytes)
        while (c != -1) {
            out.write(bytes, 0, c)
            c = `in`.read(bytes)
        }
        `in`.close()
        out.close()
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

/**
 * Displays a short Toast message on the screen.
 *
 * @param ctx the Context used to display the toast
 * @param msg the message string to display
 */
fun gcToast (ctx: Context, msg: String) {
    Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show()
}

/**
 * Formats a timestamp into a human-readable date-time string.
 *
 * @param timeStamp the timestamp in milliseconds
 * @return the formatted date-time string
 */
fun gcDisplayableTime (timeStamp : Long) : String {
    val sdf = SimpleDateFormat("MMM dd,yyyy HH:mm")
    val resultdate = Date(timeStamp)
    val time = sdf.format(resultdate)
    return time
}

/**
 * Converts a local time in milliseconds to UTC time.
 *
 * @param time the local time in milliseconds
 * @return the UTC time in milliseconds
 */
fun gcLocalToUTC(time: Long): Long {
    try {
        val dateFormat = SimpleDateFormat("yyyy.MM.dd HH:mm:ss")
        val date = Date(time)
        dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"))
        val strDate: String = dateFormat.format(date)
        val dateFormatLocal = SimpleDateFormat("yyyy.MM.dd HH:mm:ss")
        val utcDate: Date = dateFormatLocal.parse(strDate)!!
        return utcDate.time
    } catch (e: java.lang.Exception) {
        e.printStackTrace()
    }
    return time
}

/**
 * Retrieves the version name of the application.
 *
 * @param ctx the Context to access package manager
 * @return the application version name
 */
fun gcGetAppVersion(ctx: Context) : String {
    return ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).versionName.toString()
}

/**
 * Retrieves the version code of the application.
 *
 * @param ctx the Context to access package manager
 * @return the version code as a Long
 */
fun gcGetAppBuild(ctx: Context) : Long {
    return if (Build.VERSION.SDK_INT >= 28) {
        ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).longVersionCode
    } else {
        ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).versionCode.toLong()
    }
}

/**
 * Creates a "files" directory inside the specified package folder.
 *
 * @param packageFolder the parent folder path
 * @return the path of the created files directory
 */
private fun makeFilesDirectory(packageFolder: String) : String {
    val packageFiles = "${packageFolder}/files"
    val packageFile = File(packageFiles)

    packageFile.mkdir()

    return packageFiles
}

/**
 * Retrieves the absolute path of the external files directory.
 *
 * @param ctx the Context to access external files directory
 * @return the absolute path of the external files directory
 */
fun gcGetAppFolder(ctx: Context) : String {
    val baseDir = ctx.getExternalFilesDir(null) ?: ctx.filesDir
    val packageFolder = baseDir.absolutePath + "/"

    makeFilesDirectory(packageFolder)

    return packageFolder
}

/**
 * Retrieves the path of the files directory inside the app's external files directory.
 *
 * @param ctx the Context to access external files directory
 * @return the path of the created files directory
 */
fun gcGetAppFilesFolder(ctx: Context) : String {
    val packageFolder = gcGetAppFolder(ctx)

    return makeFilesDirectory(packageFolder)
}

/**
 * Initializes and configures the TextToSpeech engine.
 *
 * @param ctx the Context to initialize TextToSpeech with
 */
fun gCsetupTextToSpeech(ctx: Context) {
    var textToSpeech: TextToSpeech? = null
    textToSpeech = TextToSpeech(ctx) { status ->
        if (status != TextToSpeech.ERROR) {
            textToSpeech?.language = Locale.getDefault()
        }
    }
    GcAppInfo.ttsHandle = textToSpeech
}

/**
 * Initializes and returns a TextToSpeech instance.
 *
 * @param ctx the Context to initialize TextToSpeech with
 * @return the initialized TextToSpeech instance
 */
fun gCtextToSpeechHandler(ctx: Context) : TextToSpeech {
    lateinit var textToSpeech: TextToSpeech
    textToSpeech = TextToSpeech(ctx, object : OnInitListener {
        override fun onInit(i: Int) {
            // if No error is found then only it will run
            if (i != TextToSpeech.ERROR) {
                // To Choose language of speech
                textToSpeech.setLanguage(Locale.getDefault())
            }
        }
    })
    GcAppInfo.ttsHandle = textToSpeech

    return textToSpeech
}

/**
 * Speaks the given text using the initialized TextToSpeech engine.
 *
 * @param text the text to be spoken
 */
actual fun gCSpeak (text: String) {
    val tts = GcAppInfo.ttsHandle as? TextToSpeech
    if (tts != null) {
        tts.speak(text, TextToSpeech.QUEUE_ADD, null)
    }
}

/**
 * Stops any ongoing or queued text-to-speech playback.
 */
actual fun gCStopSpeech() {
    val tts = GcAppInfo.ttsHandle as? TextToSpeech
    tts?.stop()
}

/**
 * Checks if the platform is running on a 64-bit architecture.
 *
 * @return true if the architecture is 64-bit, false otherwise
 */
fun gCIs64Bits() = GcCutils.is64Bits()

/**
 * Checks if the platform is running on an ARM processor architecture.
 *
 * @return true if the processor is ARM, false otherwise
 */
fun gCIsArm() = GcCutils.isArm()

/**
 * Plays a MIDI file using the MediaPlayer.
 *
 * @param midiFile the path of the MIDI file to play
 * @return the MediaPlayer instance playing the file
 */
fun Context.playMidFile(midiFile: String) : MediaPlayer {
    val mediaPlayer = MediaPlayer()
    try {
        // Set the data source for the MediaPlayer
        mediaPlayer.setDataSource(this, Uri.fromFile(File(midiFile)))
        mediaPlayer.prepare() // Prepare the MediaPlayer for playback
        mediaPlayer.start() // Start playback
    } catch (e: IOException) {
        e.printStackTrace()
    }
    return mediaPlayer
}

/**
 * Checks if the string consists of alphabetical letters only.
 *
 * @return true if the string is empty or contains only alphabetical characters, false otherwise
 */
fun String.isLettersOnly () : Boolean {
    var lettersOnly = true
    var i = 0
    while (i < this.length) {
        val c = this.substring(i)
        i++
        if ((c >= "a" && c <= "z") || (c >= "A" && c <= "Z") )
            continue
        lettersOnly = false
        break
    }
    return lettersOnly
}

/**
 * Checks if the string consists of numbers only.
 *
 * @return true if the string is empty or contains only numeric characters, false otherwise
 */
fun String.isNumbersOnly () : Boolean {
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

val Context.isDebuggable: Boolean
    get() = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0

/**
 * Converts a Compose Color to its ARGB integer representation.
 *
 * @return the ARGB integer color value
 */
fun Color.toInt(): Int {
    return this.toArgb()
}

/**
 * Extension function to convert a String to Base64 encoding.
 */
fun String.toBase64(): String {
    return Base64.encodeToString(this.toByteArray(Charsets.UTF_8), Base64.DEFAULT)
}

/**
 * Extension function to decode a Base64 encoded String.
 */
fun String.fromBase64(): String {
    return String(Base64.decode(this, Base64.DEFAULT), Charsets.UTF_8)
}

/**
 * Returns the first word of the string (delimited by spaces).
 *
 * @return the first word of the string
 */
fun String.firstWord() : String {
    val splt = this.split(" ")
    return splt[0]
}

/**
 * Checks if the application is running on a Chromebook device.
 *
 * @param context the context to access system features, must be an android.content.Context
 * @return true if running on Chromebook, false otherwise
 */
actual fun isRunningOnChromebook(context: Any): Boolean {
    val ctx = context as? android.content.Context ?: return false
    return ctx.packageManager.hasSystemFeature("org.chromium.arc.device_management")
}

