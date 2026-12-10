package club.gepetto.composeutils.image

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import club.gepetto.composeutils.textAsBitmap

import java.io.File

/**
 * Retrieves a Bitmap from a variety of sources such as a file path, resource ID, or another Bitmap object.
 *
 * @param imageFile the name or path of the image file, or special "word" commands to generate text-based bitmaps
 * @param imageResource the drawable resource ID of the image
 * @param imageBitmap the pre-loaded Bitmap object to be used directly
 * @param imageVector the ImageVector representation of the image
 * @param folder the directory path where imageFile is located
 * @param onUpdate a callback invoked when the bitmap updates
 * @return the retrieved Bitmap, or null if it cannot be loaded or resolved
 */
@Composable
fun gCgetBitmap (
    imageFile: String? = null,
    imageResource: Int = 0,
    imageBitmap: Bitmap? = null,
    imageVector: ImageVector? = null,
    folder: String? = null,
    onUpdate: () -> Unit = {},
) : Bitmap? {
    val ctx = LocalContext.current.applicationContext
    var result : Bitmap? = null

    if (imageFile != null && imageFile.startsWith("word")) {
        val words = imageFile.split(" ")
        if (words.size > 1) {
            val imgBitmap = textAsBitmap(
                text = words[1],
                textColor = if (isSystemInDarkTheme()) Color.WHITE else Color.BLACK)
            result = imgBitmap
        }
    }
    else
    if (imageBitmap != null)
        result = imageBitmap
    else
    if (imageResource != 0)
        result = BitmapFactory.decodeResource(ctx.resources, imageResource)
    else
    if (imageVector != null) {
        result = null // TODO
    }
    else
    if (imageFile != null && File("$folder/$imageFile").exists())
        result = BitmapFactory.decodeFile("$folder/$imageFile")
    else
    if (imageFile != null && File(imageFile).exists())
        result = BitmapFactory.decodeFile(imageFile)
    else {
        // TODO this is where we download the file
    }

    return result
}

