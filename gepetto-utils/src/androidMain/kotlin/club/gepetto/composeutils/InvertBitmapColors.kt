package club.gepetto.composeutils

import android.graphics.Bitmap
import androidx.core.graphics.get


/**
 * Inverts the colors of a given PlatformBitmap.
 *
 * @param bitmap the PlatformBitmap whose colors are to be inverted
 * @return the color-inverted PlatformBitmap, or the original bitmap if copy fails
 */
actual fun invertBitmapColors(bitmap: PlatformBitmap) : PlatformBitmap? {
    val t1 = System.currentTimeMillis()
    var resultBitmap = bitmap.config?.let { bitmap.copy(it, true) }
    if (resultBitmap != null) {
        for (i in 0 until resultBitmap.width) {
            for (j in 0 until resultBitmap.height) {
                resultBitmap.setPixel(i, j, resultBitmap.getPixel(i, j) xor 0x00ffffff)
            }
        }
    }
    else
        resultBitmap = bitmap

    return resultBitmap
}