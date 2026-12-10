package club.gepetto.utils

import android.app.Application
import android.os.Build
import android.speech.tts.TextToSpeech
import androidx.annotation.RequiresApi
import java.io.File

actual object GcAppInfo {
    actual var application_Context: Any? = null
    actual var versionCode: Long? = null
    actual var versionName: String? = null
    actual var ttsHandle: Any? = null
    var appDirectoryFile : File? = null
    var filesDir :  File? = null
    actual var appPackageFolder: String = ""
    actual var releaseVersion = false

    /**
     * Initializes the GcAppInfo properties with values from the given Application object.
     *
     * @param app the Application instance
     */
    @RequiresApi(Build.VERSION_CODES.N)
    fun initialize(app: Application) {
        application_Context = app
        versionName  = gcGetAppVersion(app)
        versionCode  = gcGetAppBuild(app)
        releaseVersion = !app.isDebuggable

        appDirectoryFile = app.dataDir
        appPackageFolder = gcGetAppFolder(app)
        filesDir = app.filesDir
    }
}