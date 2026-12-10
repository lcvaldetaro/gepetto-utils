package club.gepetto.composeutils

import androidx.compose.ui.graphics.ImageBitmap

/**
 * Renders the given text into a platform-specific bitmap representation.
 *
 * @param text The text content to convert.
 * @param textSize The font size to use for rendering the text.
 * @param textColor The ARGB color integer of the text.
 * @return A [PlatformBitmap] containing the rendered text.
 */
expect fun textAsBitmap(
    text: String,
    textSize: Float = 120F,
    textColor: Int = 0xFF000000.toInt(),
): PlatformBitmap

