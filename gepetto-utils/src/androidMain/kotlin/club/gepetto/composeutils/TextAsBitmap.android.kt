package club.gepetto.composeutils

import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect

/**
 * Renders a given string as a PlatformBitmap with the specified text size and text color.
 *
 * @param text the text to be rendered
 * @param textSize the size of the text to be drawn
 * @param textColor the color of the text to be drawn
 * @return the rendered PlatformBitmap containing the text
 */
actual fun textAsBitmap(
    text: String,
    textSize: Float,
    textColor: Int,
): PlatformBitmap {
    val width = 300
    val height = 200
    
    val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(bitmap)

    // Themed background placeholder
    val r = (textColor shr 16) and 0xFF
    val g = (textColor shr 8) and 0xFF
    val b = textColor and 0xFF
    val luminance = 0.299 * r + 0.587 * g + 0.114 * b
    val isDarkText = luminance < 128
    val bgColor = if (isDarkText) 0xFFE0E0E0.toInt() else 0xFF000000.toInt()
    val finalTextColor = if (isDarkText) textColor else 0xFFFFFFFF.toInt()

    val bgPaint = Paint().apply {
        color = bgColor
        style = Paint.Style.FILL
    }
    canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

    val paint = Paint().apply {
        color = finalTextColor
        this.textSize = textSize
        isAntiAlias = true
        textAlign = Paint.Align.LEFT
    }
    
    var textWidth = paint.measureText(text)
    val maxTextWidth = width - 40f
    if (textWidth > maxTextWidth) {
        val scale = maxTextWidth / textWidth
        paint.textSize = textSize * scale
        textWidth = paint.measureText(text)
    }
    val x = (width - textWidth) / 2f
    val y = (height + paint.textSize) / 2f - (paint.textSize * 0.15f)
    
    canvas.drawText(text, x, y, paint)

    return bitmap
}
