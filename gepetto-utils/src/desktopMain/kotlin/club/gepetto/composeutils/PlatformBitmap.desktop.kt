package club.gepetto.composeutils

import androidx.compose.ui.graphics.ImageBitmap

actual class PlatformBitmap(val imageBitmap: ImageBitmap)

/**
 * Desktop implementation to convert a [PlatformBitmap] to Compose [ImageBitmap].
 *
 * @return The converted [ImageBitmap].
 */
actual fun PlatformBitmap.toImageBitmap(): ImageBitmap = this.imageBitmap
