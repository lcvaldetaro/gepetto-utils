package club.gepetto.composeutils.image

import android.content.Context
import android.graphics.Bitmap
import androidx.compose.ui.graphics.vector.ImageVector
import club.gepetto.R

/**
 * Starts the GepettoFullImageActivity to display an image or list of images in full screen.
 *
 * @param ctx the Context to start the activity from
 * @param imageFile the name/path of the image file
 * @param imageResource the drawable resource ID of the image
 * @param imageBitmap the Bitmap object of the image
 * @param imageVector the ImageVector object of the image
 * @param folder the folder where the image is stored
 * @param urlForImages the base URL for fetching the image over the network
 * @param errorImage the drawable resource ID for error placeholder
 * @param fallbackImage the drawable resource ID for fallback placeholder
 * @param placeHolderImage the drawable resource ID for progress placeholder
 * @param files list of image filenames if displaying multiple images
 */
fun gCfullImage (
    ctx: Context,
    imageFile: String? = null,
    imageResource: Int = 0,
    imageBitmap: Bitmap? = null,
    imageVector: ImageVector? = null,
    folder: String? = null,
    urlForImages: String? = null,
    errorImage: Int = R.drawable.gepetto_icon,
    fallbackImage: Int = R.drawable.gepetto_icon,
    placeHolderImage: Int = R.drawable.gepetto_hourglass,
    files: Array<String>? = null,
) {
    GepettoFullImageActivity.start(
        context = ctx,
        imageFile = imageFile,
        imageResource = imageResource,
        imageBitmap = imageBitmap,
        imageVector = imageVector,
        folder = folder,
        urlForImages = urlForImages,
        files = files,
        errorImage = errorImage,
        fallbackImage = fallbackImage,
        placeHolderImage = placeHolderImage,
    )
}
