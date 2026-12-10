@file:JvmName("GcE2eBoxKt")
@file:JvmMultifileClass
package club.gepetto.composeutils

import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale

/**
 * A Composable function representing an edge-to-edge box with background images, deprecated for binary compatibility.
 *
 * @param modifier the Modifier to be applied to the layout
 * @param imageResource the drawable resource ID of the default background image
 * @param imageBitmap the PlatformBitmap of the default background image
 * @param imageFile the name/path of the default background image file
 * @param darkImageResource the drawable resource ID of the dark mode background image
 * @param darkImageBitmap the PlatformBitmap of the dark mode background image
 * @param darkImageFile the name/path of the dark mode background image file
 * @param contentScale the ContentScale parameter for scaling the background image
 * @param backgroundColor optional solid color to use as background
 * @param shaded whether to apply a shaded overlay
 * @param progress whether to show a progress loader
 * @param forceDark if true, forces dark mode styles
 * @param defaultImages if true, uses default fallbacks for background images
 * @param content the Composable content inside the box
 */
@Composable
@Deprecated("Binary compatibility", level = DeprecationLevel.HIDDEN)
fun GcE2eBox(
    modifier: Modifier = Modifier,
    imageResource: Int = 0,
    imageBitmap: PlatformBitmap? = null,
    imageFile: String? = null,
    darkImageResource: Int = 0,
    darkImageBitmap: PlatformBitmap? = null,
    darkImageFile: String? = null,
    contentScale: ContentScale = if (isSystemInLandscape()) ContentScale.FillHeight else ContentScale.Crop,
    backgroundColor: Color? = null,
    shaded: Boolean = false,
    progress: Boolean = false,
    forceDark: Boolean = false,
    defaultImages: Boolean = false,
    content: @Composable BoxWithConstraintsScope.() -> Unit = {},
) {
    GcE2eBox(
        modifier = modifier,
        imageResource = imageResource,
        imageResourceRes = null,
        imageBitmap = imageBitmap,
        imageFile = imageFile,
        darkImageResource = darkImageResource,
        darkImageResourceRes = null,
        darkImageBitmap = darkImageBitmap,
        darkImageFile = darkImageFile,
        contentScale = contentScale,
        backgroundColor = backgroundColor,
        shaded = shaded,
        progress = progress,
        forceDark = forceDark,
        defaultImages = defaultImages,
        content = content
    )
}
