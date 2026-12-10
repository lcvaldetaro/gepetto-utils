package club.gepetto.composeutils

import androidx.compose.ui.graphics.ImageBitmap

actual class PlatformBitmap(val imageBitmap: ImageBitmap)

actual fun PlatformBitmap.toImageBitmap(): ImageBitmap = this.imageBitmap
