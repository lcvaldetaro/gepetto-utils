package club.gepetto.utils

import java.io.File

/**
 * Resolves the application data directory based on the host operating system.
 *
 * @param appName The folder name of the application.
 * @return The resolved data/cache directory.
 */
fun getAppDataDir(appName: String): File {
    val os = System.getProperty("os.name").lowercase()
    val userHome = System.getProperty("user.home")
    val appDataDir = when {
        os.contains("mac") -> File(userHome, "Library/Application Support/$appName")
        os.contains("win") -> {
            val appData = System.getenv("APPDATA")
            if (!appData.isNullOrEmpty()) File(appData, appName) else File(userHome, ".$appName")
        }
        else -> {
            val xdgData = System.getenv("XDG_DATA_HOME")
            if (!xdgData.isNullOrEmpty()) File(xdgData, appName) else File(userHome, ".local/share/$appName")
        }
    }
    return if (appDataDir.exists() || appDataDir.mkdirs()) appDataDir else File("cache").apply { mkdirs() }
}
