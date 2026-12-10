package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp

/**
 * Obtains the current window screen width in Density-independent Pixels (Dp).
 *
 * @return The screen width as [Dp].
 */
@Composable
fun getScreenWidth() : Dp {
    val size = LocalWindowInfo.current.containerSize
    return with(LocalDensity.current) { size.width.toDp() }
}

/**
 * Obtains the current window screen height in Density-independent Pixels (Dp).
 *
 * @return The screen height as [Dp].
 */
@Composable
fun getScreenHeight() : Dp {
    val size = LocalWindowInfo.current.containerSize
    return with(LocalDensity.current) { size.height.toDp() }
}

/**
 * Converts a pixel value to a Density-independent Pixel (Dp) value.
 *
 * @param pixels The pixel value to convert.
 * @return The equivalent [Dp] value.
 */
@Composable
fun pixelsToDp (pixels : Int) : Dp {
    return with(LocalDensity.current) {
        pixels.toDp()
    }
}

/**
 * Converts this integer value representing pixels to a Density-independent Pixel (Dp) value.
 *
 * @return The equivalent [Dp] value.
 */
@Composable
fun Int.toDp () : Dp {
    return pixelsToDp(pixels = this)
}
