package club.gepetto.utils

actual object GcAppInfo {
    actual var application_Context: Any? = null
    actual var versionCode: Long? = 1L
    actual var versionName: String? = "1.0"
    actual var ttsHandle: Any? = null
    actual var appPackageFolder: String = "./"
    actual var releaseVersion: Boolean = false
}
