package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale

/**
 * A Composable that displays an image resource using a legacy resource ID on desktop (stub).
 *
 * @param resId The legacy resource ID of the image.
 * @param modifier The modifier to be applied to the layout.
 * @param contentDescription Text description of the image for accessibility.
 * @param contentScale Strategy used to scale the image.
 */
@Composable
actual fun LegacyImageResource(
    resId: Int,
    modifier: Modifier,
    contentDescription: String?,
    contentScale: ContentScale
) {
    // Desktop stub
}
