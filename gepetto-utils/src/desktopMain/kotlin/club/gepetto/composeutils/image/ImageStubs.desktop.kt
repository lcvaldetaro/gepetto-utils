package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import android.graphics.Bitmap
import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable
import androidx.compose.material3.Text
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Canvas
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.foundation.layout.size
/**
 * A Composable that displays a zoomable, full-size image from various potential sources.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param imageFile The file path of the image.
 * @param imageResource The resource ID of the image.
 * @param imageBitmap The bitmap representation of the image.
 * @param files An array of file paths for a carousel/multiple images.
 * @param urlForImages The URL pointing to the images.
 * @param errorImage The resource ID to display if an error occurs.
 * @param fallbackImage The resource ID to display if the primary image is null/empty.
 * @param placeHolderImage The resource ID to display while loading.
 * @param folder The folder path where the image is stored.
 */
@Composable
fun GcZoomableFullSizeImage(
    modifier: Modifier = Modifier,
    imageFile: String? = null,
    imageResource : Int = 0,
    imageBitmap : Bitmap? = null,
    files : Array<String>? = null,
    urlForImages: String? = null,
    errorImage: Int = 0,
    fallbackImage: Int = 0,
    placeHolderImage: Int = 0,
    folder : String? = null
) {
    // Stub
}

/**
 * A Composable that displays a single zoomable, full-size image from various potential sources.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param imageFile The file path of the image.
 * @param imageResource The resource ID of the image.
 * @param imageBitmap The bitmap representation of the image.
 * @param folder The folder path where the image is stored.
 * @param urlForImages The URL pointing to the image.
 * @param errorImage The resource ID to display if an error occurs.
 * @param fallbackImage The resource ID to display if the primary image is null.
 * @param placeHolderImage The resource ID to display while loading.
 */
@Composable
fun GcZoomableSingleFullSizeImage(
    modifier: Modifier = Modifier,
    imageFile: String? = null,
    imageResource : Int = 0,
    imageBitmap : Bitmap? = null,
    folder : String? = null,
    urlForImages: String? = null,
    errorImage: Int = 0,
    fallbackImage: Int = 0,
    placeHolderImage: Int = 0
) {
    // Stub
}

/**
 * A Composable that displays a full-size image from a URL with loading and fallback states.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param url The URL of the image to display.
 * @param loading Whether the image is currently loading.
 * @param errorImage The resource ID to display if an error occurs.
 * @param fallbackImage The resource ID to display if the URL is empty or null.
 * @param placeHolderImage The resource ID to display while loading.
 */
@Composable
fun gCfullImage(
    modifier: Modifier = Modifier,
    url: String,
    loading: Boolean = true,
    errorImage: Int = 0,
    fallbackImage: Int = 0,
    placeHolderImage: Int = 0
) {
    // Stub
}

/**
 * Fetches a bitmap image from the specified URL and invokes the success callback.
 *
 * @param url The URL of the image to fetch.
 * @param onSuccess Callback function invoked when the bitmap is successfully fetched.
 */
fun gCgetBitmap(url: String, onSuccess: (Bitmap) -> Unit) {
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
