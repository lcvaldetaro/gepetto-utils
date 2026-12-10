package club.gepetto.composeutils

import androidx.compose.ui.graphics.asComposeImageBitmap
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.Font
import org.jetbrains.skia.FontEdging
import org.jetbrains.skia.FontMgr
import org.jetbrains.skia.FontStyle
import org.jetbrains.skia.Paint
import org.jetbrains.skia.Rect

/**
 * Renders the given text into a platform-specific bitmap representation on desktop.
 *
 * @param text The text to render onto the bitmap.
 * @param textSize The font size of the text.
 * @param textColor The ARGB color integer of the text.
 * @return The generated PlatformBitmap containing the rendered text.
 */
actual fun textAsBitmap(
    text: String,
    textSize: Float,
    textColor: Int,
): PlatformBitmap {
    val width = 300
    val height = 200
    
    val bitmap = Bitmap()
    bitmap.allocN32Pixels(width, height)
    val canvas = Canvas(bitmap)

    // Themed background placeholder
    val colorVal = textColor.toLong() and 0xFFFFFFFFL
    val r = ((colorVal shr 16) and 0xFFL).toInt()
    val g = ((colorVal shr 8) and 0xFFL).toInt()
    val b = (colorVal and 0xFFL).toInt()
    val luminance = 0.299 * r + 0.587 * g + 0.114 * b
    val isDarkText = luminance < 128
    val bgColor = if (isDarkText) 0xFFE0E0E0.toInt() else 0xFF242424.toInt()
    val finalTextColor = if (isDarkText) textColor else 0xFFFFFFFE.toInt()

    val bgPaint = Paint().apply {
        color = bgColor
        alpha = 255
    }
    canvas.drawRect(Rect.makeWH(width.toFloat(), height.toFloat()), bgPaint)

    val paint = Paint().apply {
        color = finalTextColor
        alpha = 255
        isAntiAlias = true
    }
    
    val typeface = try {
        val fm = FontMgr.default
        fm.matchFamilyStyle("Helvetica", FontStyle.NORMAL)
            ?: fm.matchFamilyStyle("Arial", FontStyle.NORMAL)
            ?: fm.matchFamilyStyle("sans-serif", FontStyle.NORMAL)
    } catch (_: Exception) {
        null
    }
    val font = Font(typeface, textSize).apply {
        edging = FontEdging.ANTI_ALIAS
    }
    var textWidth = font.measureTextWidth(text)
    val maxTextWidth = width - 40f
    var finalFont = font
    if (textWidth > maxTextWidth && textWidth > 0f) {
        val scale = maxTextWidth / textWidth
        finalFont = Font(typeface, textSize * scale).apply {
            edging = FontEdging.ANTI_ALIAS
        }
        textWidth = finalFont.measureTextWidth(text)
    }
    val x = (width - textWidth) / 2f
    val y = (height + finalFont.size) / 2f - (finalFont.size * 0.15f)

    canvas.drawString(text, x, y, finalFont, paint)

    return PlatformBitmap(bitmap.asComposeImageBitmap())
}
