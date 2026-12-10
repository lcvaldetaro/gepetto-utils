package club.gepetto.composeutils

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap

actual typealias PlatformBitmap = android.graphics.Bitmap

/**
 * Converts a PlatformBitmap to an ImageBitmap.
 *
 * @return the converted ImageBitmap
 */
actual fun PlatformBitmap.toImageBitmap(): ImageBitmap = this.asImageBitmap()
