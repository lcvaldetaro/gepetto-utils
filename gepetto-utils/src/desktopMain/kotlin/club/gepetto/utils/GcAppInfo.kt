package club.gepetto.utils

import java.io.File

actual object GcAppInfo {
    actual var application_Context: Any? = null
    actual var versionCode: Long? = 1L
    actual var versionName: String? = "1.0"
    actual var ttsHandle: Any? = null
    var appDirectoryFile : File? = File(".")
    var filesDir :  File? = File("./files")
    actual var appPackageFolder: String = "./"
    actual var releaseVersion = false

    /**
     * Initializes the application information with the given application instance/stub on desktop.
     *
     * @param app The application instance.
     */
    fun initialize(app: Any) {
        // Stub
    }
}
