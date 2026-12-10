package club.gepetto.composeutils

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import java.io.File

/**
 * Decodes a drawable resource into a platform bitmap on Android.
 *
 * @param ctx The android Context.
 * @param resource The drawable resource ID.
 * @return The decoded PlatformBitmap, or null if decoding fails.
 */
actual fun createBitmapFromDrawable (ctx: Context, resource: Int) : PlatformBitmap? {
    return BitmapFactory.decodeResource(ctx.resources, resource)
}

/**
 * A Composable that writes a drawable resource into a local file on Android.
 *
 * @param imageFile The target platform file to write the image to.
 * @param resource The drawable resource ID.
 */
@Composable
actual fun CreateFileImageFromDrawable (imageFile: PlatformFile, resource: Int) {
    createFileImageFromDrawable(LocalContext.current.applicationContext, imageFile, resource)
}

/**
 * Writes a drawable resource to a platform file on Android.
 *
 * @param ctx The android Context.
 * @param imageFile The target platform file to write the image to.
 * @param resource The drawable resource ID.
 */
actual fun createFileImageFromDrawable (ctx: Context, imageFile: PlatformFile, resource: Int) {
    val bitmap = createBitmapFromDrawable(ctx, resource)
    if (bitmap != null) {
        val fos = imageFile.file.outputStream()
        bitmap.compress(
            Bitmap.CompressFormat.JPEG,
            100,
            fos
        )
        fos.close()
    }
}
