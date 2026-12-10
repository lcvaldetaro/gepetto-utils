package club.gepetto.composeutils

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import java.io.File

/**
 * Desktop stub implementation for QrCodeView composable.
 *
 * @param data The QR code data payload.
 * @param modifier The modifier to apply to the view container layout.
 */
@Composable
actual fun QrCodeView(
    data: String,
    modifier: Modifier,
) {
    // Stub
    Box(modifier = modifier)
}

/**
 * Desktop stub implementation to create a file image from asset storage.
 *
 * @param ctx Platform context instance.
 * @param image Target platform file to write.
 * @param resource Asset resource identifier path.
 */
actual fun createFileImageFromAssets(ctx: Context, image: PlatformFile, resource: String) {
    // Stub
}

/**
 * Desktop stub implementation to create a file image from drawable resource.
 *
 * @param ctx Platform context instance.
 * @param imageFile Target platform file to write.
 * @param resource Resource integer ID.
 */
actual fun createFileImageFromDrawable(ctx: Context, imageFile: PlatformFile, resource: Int) {
    // Stub
}

/**
 * Desktop stub implementation to create a bitmap from a drawable resource.
 *
 * @param ctx Platform context instance.
 * @param resource Resource integer ID.
 * @return Null placeholder on desktop platform.
 */
actual fun createBitmapFromDrawable(ctx: Context, resource: Int): PlatformBitmap? {
    // Stub
    return null
}

/**
 * Desktop stub Composable implementation to create a file image from drawable resource.
 *
 * @param imageFile Target platform file to write.
 * @param resource Resource integer ID.
 */
@Composable
actual fun CreateFileImageFromDrawable(imageFile: PlatformFile, resource: Int) {
    // Stub
}

/**
 * Desktop stub implementation to invert bitmap pixel colors.
 *
 * @param bitmap The source platform bitmap.
 * @return Null placeholder on desktop platform.
 */
actual fun invertBitmapColors(bitmap: PlatformBitmap): PlatformBitmap? {
    // Stub
    return null
}

/**
 * Desktop stub implementation for Coil2-based image loading composable.
 *
 * @param url The image URL source.
 * @param modifier The layout modifier.
 * @param contentScale Content scaling strategy.
 * @param contentDescription Accessibility content description.
 * @param errorImage Resource ID for error state.
 * @param fallbackImage Resource ID for fallback state.
 * @param placeHolderImage Resource ID for placeholder loading state.
 * @param cache Whether caching policy is enabled.
 * @param onError Callback when loading fails.
 * @param onSuccess Callback when loading succeeds.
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
    // Stub
    Box(modifier = modifier)
}
