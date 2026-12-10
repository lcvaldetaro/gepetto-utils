package club.gepetto.composeutils.image

import club.gepetto.composeutils.PlatformFile

/**
 * Sets the global cache directory used by the library and ensures the directory exists.
 *
 * @param folder The base directory path.
 * @param gepetto_folder The sub-directory name for cache files.
 */
fun gCSetGcFolder(folder: String, gepetto_folder: String = "/gepetto_utils_cache") {
    gCcacheFolder = folder + gepetto_folder
    PlatformFile(folder + gepetto_folder).mkdir()
}

internal var gCcacheFolder: String = ""