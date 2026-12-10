@file:JvmName("GcIconKt")
@file:JvmMultifileClass
package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import club.gepetto.composeutils.PlatformBitmap

/**
 * A Composable function to display an icon, deprecated for binary compatibility.
 *
 * @param modifier the Modifier to be applied to the layout
 * @param imageFile the name/path of the image file
 * @param imageResource the drawable resource ID of the image
 * @param imageBitmap the PlatformBitmap object of the image
 * @param imageVector the ImageVector object of the image
 * @param contentDescription description of the icon for accessibility
 * @param size the size of the icon
 * @param onUpdate callback triggered when the icon updates
 * @param onClick callback triggered when the icon is clicked
 */
@Composable
@Deprecated("Binary compatibility", level = DeprecationLevel.HIDDEN)
fun GcIcon(
    modifier: Modifier = Modifier,
    imageFile: String? = null,
    imageResource: Int = 0,
    imageBitmap: PlatformBitmap? = null,
    imageVector: ImageVector? = null,
    contentDescription: String? = null,
    size: Dp = 64.dp,
    onUpdate: (Long) -> Unit = {},
    onClick: () -> Unit = {},
) {
    GcIcon(
        modifier = modifier,
        imageFile = imageFile,
        imageResource = imageResource,
        imageResourceRes = null,
        imageBitmap = imageBitmap,
        imageVector = imageVector,
        contentDescription = contentDescription,
        size = size,
        onUpdate = onUpdate,
        onClick = onClick
    )
}
