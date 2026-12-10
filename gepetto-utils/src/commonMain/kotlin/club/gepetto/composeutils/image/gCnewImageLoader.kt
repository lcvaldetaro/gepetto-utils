package club.gepetto.composeutils.image

import coil3.ImageLoader
import coil3.request.CachePolicy

/**
 * Creates a new instance of [ImageLoader] with optional platform context.
 *
 * @param context The optional platform-specific context used to initialize the image loader.
 * @return A configured [ImageLoader] instance.
 */
expect fun gCnewImageLoader(context: Any? = null): ImageLoader

internal var coil2IsUsed = false
internal var gCimageDiskCacheEnabled = CachePolicy.ENABLED
internal var gCimageRamCacheEnabled = CachePolicy.ENABLED