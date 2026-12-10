package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import club.gepetto.composeutils.PlatformBitmap
import coil3.ImageLoader
import coil3.PlatformContext
import org.jetbrains.compose.resources.DrawableResource

@Composable
actual fun LegacyImageResource(
    resId: Int,
    modifier: Modifier,
    contentDescription: String?,
    contentScale: ContentScale
) {
    // iOS stub — legacy Android resource IDs are not applicable
}

@Composable
actual fun GcFullImagePopup(
    imageFile: String?,
    imageResource: Int,
    imageResourceRes: DrawableResource?,
    imageBitmap: PlatformBitmap?,
    files: Array<String>?,
    folder: String?,
    urlForImages: String?,
    errorImage: DrawableResource?,
    fallbackImage: DrawableResource?,
    placeHolderImage: DrawableResource?,
    onDismiss: () -> Unit,
) {
    Popup(
        onDismissRequest = onDismiss,
        properties = PopupProperties(focusable = true)
    ) {
        GcFullImageCarousel(
            imageFile = imageFile,
            imageResource = imageResource,
            imageResourceRes = imageResourceRes,
            imageBitmap = imageBitmap,
            files = files,
            folder = folder,
            urlForImages = urlForImages,
            onDismiss = onDismiss
        )
    }
}

actual fun gCnewImageLoader(context: Any?): ImageLoader {
    return ImageLoader.Builder(PlatformContext.INSTANCE).build()
}
