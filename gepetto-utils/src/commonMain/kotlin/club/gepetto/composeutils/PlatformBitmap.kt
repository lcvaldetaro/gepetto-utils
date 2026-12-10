package club.gepetto.composeutils

import androidx.compose.ui.graphics.ImageBitmap

expect class PlatformBitmap

/**
 * Converts a [PlatformBitmap] to an [ImageBitmap].
 *
 * @return The converted [ImageBitmap].
 */
expect fun PlatformBitmap.toImageBitmap(): ImageBitmap
