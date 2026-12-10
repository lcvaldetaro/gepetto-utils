@file:JvmName("GcImageKt")
@file:JvmMultifileClass
package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import club.gepetto.composeutils.PlatformBitmap
import club.gepetto.R

/**
 * A Composable function to display an image with options for sizing, corners, padding, scale,
 * error handling, and placeholder images. Deprecated for binary compatibility.
 *
 * @param modifier the Modifier to be applied to the layout
 * @param size the size of the image
 * @param cornerSize the corner size for clipping the image
 * @param paddingSize the padding size to be applied around the image
 * @param contentScale the ContentScale parameter for scaling the image
 * @param contentDescription description of the image for accessibility
 * @param imageFile the filename of the image
 * @param imageResource the drawable resource ID of the image
 * @param imageBitmap the PlatformBitmap object of the image
 * @param imageVector the ImageVector object of the image
 * @param imageFromUrl direct URL for loading the image
 * @param urlForImages the base URL for fetching the image over the network
 * @param errorImage the drawable resource ID for error placeholder
 * @param fallbackImage the drawable resource ID for fallback placeholder
 * @param placeHolderImage the drawable resource ID for progress placeholder
 * @param files list of image filenames if displaying multiple images
 * @param fullImageOnClick if true, show full image popup when clicked
 * @param folder the folder where the image is stored
 * @param needsDownload callback triggered when image download is needed
 * @param onClick callback triggered when the image is clicked
 * @param onUpdate callback triggered when the image updates
 */
@Composable
@Deprecated("Binary compatibility", level = DeprecationLevel.HIDDEN)
fun GcImage(
    modifier: Modifier = Modifier,
    size: Dp = 0.dp,
    cornerSize: Dp = 0.dp,
    paddingSize: Dp = 0.dp,
    contentScale: ContentScale = ContentScale.FillBounds,
    contentDescription: String? = null,
    imageFile: String? = null,
    imageResource: Int = 0,
    imageBitmap: PlatformBitmap? = null,
    imageVector: ImageVector? = null,
    imageFromUrl: String? = null,
    urlForImages: String? = null,
    errorImage: Int = R.drawable.gepetto_icon,
    fallbackImage: Int = R.drawable.gepetto_icon,
    placeHolderImage: Int = R.drawable.gepetto_hourglass,
    files: Array<String>? = null,
    fullImageOnClick: Boolean = false,
    folder: String? = null,
    needsDownload: () -> Unit = {},
    onClick: () -> Unit = {},
    onUpdate: () -> Unit = {},
) {
    GcImage(
        modifier = modifier,
        size = size,
        cornerSize = cornerSize,
        paddingSize = paddingSize,
        contentScale = contentScale,
        contentDescription = contentDescription,
        imageFile = imageFile,
        imageResource = imageResource,
        imageResourceRes = null,
        imageBitmap = imageBitmap,
        imageVector = imageVector,
        imageFromUrl = imageFromUrl,
        urlForImages = urlForImages,
        errorImage = null,
        fallbackImage = null,
        placeHolderImage = null,
        files = files,
        fullImageOnClick = fullImageOnClick,
        folder = folder,
        needsDownload = needsDownload,
        onClick = onClick,
        onUpdate = onUpdate
    )
}

/**
 * A Composable function that shows a popup containing a full-screen image.
 *
 * @param imageFile the filename of the image
 * @param imageResource the drawable resource ID of the image
 * @param imageResourceRes the DrawableResource of the image
 * @param imageBitmap the PlatformBitmap object of the image
 * @param files list of image filenames if displaying multiple images
 * @param folder the folder where the image is stored
 * @param urlForImages the base URL for fetching the image over the network
 * @param errorImage the DrawableResource for error placeholder
 * @param fallbackImage the DrawableResource for fallback placeholder
 * @param placeHolderImage the DrawableResource for progress placeholder
 * @param onDismiss callback triggered when the popup is dismissed
 */
@Composable
actual fun GcFullImagePopup(
    imageFile: String?,
    imageResource: Int,
    imageResourceRes: org.jetbrains.compose.resources.DrawableResource?,
    imageBitmap: club.gepetto.composeutils.PlatformBitmap?,
    files: Array<String>?,
    folder: String?,
    urlForImages: String?,
    errorImage: org.jetbrains.compose.resources.DrawableResource?,
    fallbackImage: org.jetbrains.compose.resources.DrawableResource?,
    placeHolderImage: org.jetbrains.compose.resources.DrawableResource?,
    onDismiss: () -> Unit,
) {
    val ctx = androidx.compose.ui.platform.LocalContext.current
    gCfullImage(
        ctx = ctx,
        imageFile = imageFile,
        imageResource = imageResource,
        imageBitmap = imageBitmap,
        files = files,
        folder = folder,
        urlForImages = urlForImages,
    )
    onDismiss()
}
