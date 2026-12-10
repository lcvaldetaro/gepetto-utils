package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.ImageLoader
import coil3.PlatformContext
import androidx.compose.material3.Text
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.foundation.layout.size

/**
 * Creates and returns a new Coil ImageLoader instance for WasmJs.
 *
 * @param context The platform context (not used on WasmJs).
 * @return The constructed ImageLoader instance.
 */
actual fun gCnewImageLoader(context: Any?): ImageLoader {
    return ImageLoader.Builder(PlatformContext.INSTANCE).build()
}

/**
 * A Composable that displays an image resource using a legacy resource ID on WasmJs.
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
    // Stub
}

/**
 * A Composable popup that displays a full-size image carousel.
 *
 * @param imageFile The file path of the image.
 * @param imageResource The resource ID of the image.
 * @param imageResourceRes The drawable resource representation of the image.
 * @param imageBitmap The platform-specific bitmap representation of the image.
 * @param files An array of file paths for a carousel.
 * @param folder The folder path where the image is stored.
 * @param urlForImages The URL pointing to the images.
 * @param errorImage The drawable resource to display if an error occurs.
 * @param fallbackImage The drawable resource to display if the primary image is null.
 * @param placeHolderImage The drawable resource to display while loading.
 * @param onDismiss Callback function invoked when the popup is dismissed.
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
    androidx.compose.ui.window.Popup(
        onDismissRequest = onDismiss,
        properties = androidx.compose.ui.window.PopupProperties(focusable = true)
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
