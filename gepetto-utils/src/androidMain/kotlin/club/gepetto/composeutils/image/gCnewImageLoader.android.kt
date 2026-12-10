package club.gepetto.composeutils.image

import coil3.ImageLoader

/**
 * Creates and returns a new Coil ImageLoader instance for the Android platform.
 *
 * @param context the context to be used, must be an android.content.Context
 * @return the configured ImageLoader instance
 * @throws IllegalArgumentException if the provided context is not an android.content.Context
 */
actual fun gCnewImageLoader(context: Any?): ImageLoader {
    val platformContext = context as? android.content.Context
        ?: throw IllegalArgumentException("Context must be provided on Android")
    return ImageLoader.Builder(platformContext).build()
}
