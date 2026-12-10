package club.gepetto.composeutils.image

import coil3.ImageLoader

/**
 * Creates and returns a new Coil ImageLoader instance for the desktop platform.
 *
 * @param context The platform-specific context (not used on desktop).
 * @return A configured Coil ImageLoader instance.
 */
actual fun gCnewImageLoader(context: Any?): ImageLoader {
    return ImageLoader.Builder(coil3.PlatformContext.INSTANCE).build()
}
