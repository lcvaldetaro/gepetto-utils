package club.gepetto.composeutils.image

internal var gCurlForImagesStorage = ""
/**
 * Obtains the base URL path configured for image storage.
 *
 * @return The base URL as a string.
 */
fun gCgetImagesBaseUrl() : String = gCurlForImagesStorage

/**
 * Configures the base URL path for image storage.
 *
 * @param url The base URL to set.
 */
fun gCsetImagesBaseUrl(url: String) {
    gCurlForImagesStorage = url
}