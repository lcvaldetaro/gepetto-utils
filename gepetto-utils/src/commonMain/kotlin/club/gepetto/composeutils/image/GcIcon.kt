@file:kotlin.jvm.JvmName("GcIconKt")
@file:kotlin.jvm.JvmMultifileClass
package club.gepetto.composeutils.image

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.DrawableResource
import club.gepetto.composeutils.PlatformBitmap
import club.gepetto.composeutils.gcCurrentTimeMillis

/**
 * A reusable icon composable that wraps [GcImage] and configures it with standard layout and styling defaults.
 *
 * @param modifier The modifier to apply to the icon layout.
 * @param imageFile The file path of the image if loaded from local storage.
 * @param imageResource The legacy drawable resource ID if loaded from local assets.
 * @param imageResourceRes The new [DrawableResource] if loaded from resources.
 * @param imageBitmap The platform bitmap if loaded from memory.
 * @param imageVector The vector asset to render.
 * @param contentDescription Description of the icon content.
 * @param size The width and height size of the icon.
 * @param onUpdate Callback triggered when the icon is updated, returning the timestamp in milliseconds.
 * @param onClick Callback triggered when the icon is clicked.
 */
@Composable
fun GcIcon (
    modifier : Modifier = Modifier,
    imageFile: String? = null,
    imageResource: Int = 0,
    imageResourceRes: DrawableResource? = null,
    imageBitmap: PlatformBitmap? = null,
    imageVector: ImageVector? = null,
    contentDescription : String? = null,
    size: Dp = 64.dp,
    onUpdate: (Long) -> Unit = {},
    onClick: () -> Unit = {},
) {
    GcImage(
        imageFile = imageFile,
        imageBitmap = imageBitmap,
        imageResource = imageResource,
        imageResourceRes = imageResourceRes,
        imageVector = imageVector,
        contentDescription = contentDescription,
        contentScale = ContentScale.FillBounds,
        fullImageOnClick = false,
        onUpdate = { onUpdate(gcCurrentTimeMillis()) },
        onClick = onClick,
        paddingSize = 4.dp,
        cornerSize = 16.dp,
        modifier = modifier.size(size, size)
    )
}
