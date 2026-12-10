package club.gepetto.composeutils.image

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import coil3.request.ErrorResult
import org.jetbrains.compose.resources.DrawableResource

/**
 * A composable wrapper around [AsyncImage] that loads an image from a URL, 
 * with support for disk/memory caching and success/error callbacks.
 *
 * @param url The image URL to load.
 * @param modifier The modifier to apply to the layout.
 * @param contentScale The content scaling strategy.
 * @param contentDescription The description of the image content for accessibility.
 * @param errorImage The error fallback image resource.
 * @param fallbackImage The fallback image resource when data is null.
 * @param placeHolderImage The placeholder image resource.
 * @param cache If true, enables disk and memory caching policies.
 * @param onError Callback invoked when image loading fails.
 * @param onSuccess Callback invoked when image loading succeeds.
 */
@Composable
fun GcAsyncImage(
    url: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.FillBounds,
    contentDescription: String? = null,
    errorImage: DrawableResource? = null,
    fallbackImage: DrawableResource? = null,
    placeHolderImage: DrawableResource? = null,
    cache: Boolean = true,
    onError: (ErrorResult) -> Unit = {},
    onSuccess: () -> Unit = {}
) {
    val context = coil3.compose.LocalPlatformContext.current

    val imageRequest = ImageRequest.Builder(context)
        .data(url)
        .listener(
            onSuccess = { _, _ -> onSuccess() },
            onError = { _, result -> onError(result) }
        )
        .diskCachePolicy(if (cache) CachePolicy.ENABLED else CachePolicy.DISABLED)
        .memoryCachePolicy(if (cache) CachePolicy.ENABLED else CachePolicy.DISABLED)
        .build()

    AsyncImage(
        model = imageRequest,
        contentDescription = contentDescription,
        modifier = modifier,
        contentScale = contentScale,
    )
}
