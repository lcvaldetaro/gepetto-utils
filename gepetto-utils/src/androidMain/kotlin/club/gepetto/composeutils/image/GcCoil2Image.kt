package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import club.gepetto.composeutils.image.gCimageDiskCacheEnabled
import club.gepetto.composeutils.image.gCimageRamCacheEnabled
import coil.compose.AsyncImage
import coil.request.CachePolicy
import coil.request.ErrorResult
import coil.request.ImageRequest
import coil.request.SuccessResult
import kotlinx.coroutines.Dispatchers

/**
 * A Composable function that uses Coil to asynchronously load and display an image from a URL.
 *
 * @param url the URL of the image to load
 * @param modifier the Modifier to be applied to the layout
 * @param contentScale the ContentScale parameter for scaling the image
 * @param contentDescription description of the image for accessibility
 * @param errorImage the drawable resource ID to use as an error fallback
 * @param fallbackImage the drawable resource ID to use as a fallback if the url is null
 * @param placeHolderImage the drawable resource ID to use as a loading placeholder
 * @param cache whether to enable caching for this image request
 * @param onError callback invoked when the image load fails
 * @param onSuccess callback invoked when the image load succeeds
 */
@Composable
actual fun GcCoil2Image(
    url: String,
    modifier: Modifier,
    contentScale: ContentScale,
    contentDescription: String?,
    errorImage: Int,
    fallbackImage: Int,
    placeHolderImage: Int,
    cache: Boolean,
    onError: (Any) -> Unit,
    onSuccess: () -> Unit
) {
    val listener = object : ImageRequest.Listener {
        override fun onError(request: ImageRequest, result: ErrorResult) {
            super.onError(request, result)
            onError(result)
        }

        override fun onSuccess(request: ImageRequest, result: SuccessResult) {
            super.onSuccess(request, result)
            onSuccess()
        }
    }

    val imageRequest = ImageRequest.Builder(androidx.compose.ui.platform.LocalContext.current)
        .data(url)
        .listener(listener)
        .memoryCacheKey(url)
        .diskCacheKey(url)
        .dispatcher(Dispatchers.IO)
        .placeholder(placeHolderImage)
        .error(errorImage)
        .fallback(fallbackImage)
        .diskCachePolicy(if (!cache) CachePolicy.DISABLED else CachePolicy.valueOf(gCimageDiskCacheEnabled.name))
        .memoryCachePolicy(if (!cache) CachePolicy.DISABLED else CachePolicy.valueOf(gCimageRamCacheEnabled.name))
        .build()

    AsyncImage(
        model = imageRequest,
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale,
    )
}