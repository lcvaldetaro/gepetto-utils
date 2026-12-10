package club.gepetto.composeutils.image

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

/**
 * A Composable function to display a legacy drawable image resource.
 *
 * @param resId the drawable resource ID to be loaded
 * @param modifier the Modifier to be applied to the layout
 * @param contentDescription description of the image for accessibility
 * @param contentScale the ContentScale parameter for scaling the image
 */
@Composable
actual fun LegacyImageResource(
    resId: Int,
    modifier: Modifier,
    contentDescription: String?,
    contentScale: ContentScale
) {
    Image(
        painter = painterResource(resId),
        contentDescription = contentDescription,
        contentScale = contentScale,
        modifier = modifier
    )
}
