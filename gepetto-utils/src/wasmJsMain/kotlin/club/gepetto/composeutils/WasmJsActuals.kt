package club.gepetto.composeutils

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asComposeImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.skia.Bitmap
import org.jetbrains.skia.Canvas
import org.jetbrains.skia.Image

actual class PlatformBitmap(val imageBitmap: ImageBitmap)

/**
 * Extension function to retrieve the Compose ImageBitmap from a PlatformBitmap on WasmJs.
 *
 * @return The inner Compose ImageBitmap.
 */
actual fun PlatformBitmap.toImageBitmap(): ImageBitmap = this.imageBitmap

actual abstract class Context

/**
 * A Composable that displays a QR code. Not fully implemented on WasmJs.
 *
 * @param data The data string to encode into the QR code.
 * @param modifier The modifier to be applied to the layout.
 */
@Composable
actual fun QrCodeView(
    data: String,
    modifier: Modifier,
) {
    Box(modifier = modifier)
}

/**
 * Creates a file image from asset resources. Stub implementation on WasmJs.
 *
 * @param ctx The context object.
 * @param image The platform file representation where the image should be written.
 * @param resource The asset path of the image.
 */
actual fun createFileImageFromAssets(ctx: Context, image: PlatformFile, resource: String) {
    // Stub
}

/**
 * Creates a file image from drawable resources. Stub implementation on WasmJs.
 *
 * @param ctx The context object.
 * @param imageFile The platform file representation where the image should be written.
 * @param resource The drawable resource ID.
 */
actual fun createFileImageFromDrawable(ctx: Context, imageFile: PlatformFile, resource: Int) {
    // Stub
}

/**
 * Creates a platform bitmap from drawable resources. Stub implementation on WasmJs.
 *
 * @param ctx The context object.
 * @param resource The drawable resource ID.
 * @return The generated PlatformBitmap, or null if creation failed.
 */
actual fun createBitmapFromDrawable(ctx: Context, resource: Int): PlatformBitmap? {
    // Stub
    return null
}

/**
 * A Composable that loads a drawable resource into a local file. Stub implementation on WasmJs.
 *
 * @param imageFile The target platform file.
 * @param resource The drawable resource ID.
 */
@Composable
actual fun CreateFileImageFromDrawable(imageFile: PlatformFile, resource: Int) {
    // Stub
}

/**
 * Inverts the colors of the given bitmap. Stub implementation on WasmJs.
 *
 * @param bitmap The platform bitmap to invert.
 * @return The inverted PlatformBitmap, or null if operation failed.
 */
actual fun invertBitmapColors(bitmap: PlatformBitmap): PlatformBitmap? {
    // Stub
    return null
}

/**
 * A Composable that loads images from the network using Coil. Stub implementation on WasmJs.
 *
 * @param url The image URL.
 * @param modifier The modifier to be applied to the layout.
 * @param contentScale The scale strategy for the image.
 * @param contentDescription The content description for accessibility.
 * @param errorImage The resource ID to display if loading fails.
 * @param fallbackImage The resource ID to display if URL is null.
 * @param placeHolderImage The resource ID to display while loading.
 * @param cache Whether to cache the image.
 * @param onError Callback function invoked on error.
 * @param onSuccess Callback function invoked on success.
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

actual val isAndroidPlatform: Boolean = false

/**
 * A Composable that handles system back navigation events. Stub implementation on WasmJs.
 *
 * @param enabled Whether back handling is enabled.
 * @param onBack Callback function invoked when back action is triggered.
 */
@Composable
actual fun BackHandler(enabled: Boolean, onBack: () -> Unit) {
    // Stub
}

@OptIn(kotlin.js.ExperimentalWasmJsInterop::class)
@kotlin.JsFun(
    """(text, textSize, textColorHex, bgColorHex) => {
    const canvas = document.createElement('canvas');
    canvas.width = 300;
    canvas.height = 200;
    const ctx = canvas.getContext('2d');
    
    // Draw background
    ctx.fillStyle = bgColorHex;
    ctx.fillRect(0, 0, canvas.width, canvas.height);
    
    // Draw text
    ctx.fillStyle = textColorHex;
    let currentTextSize = textSize;
    ctx.font = 'bold ' + currentTextSize + 'px sans-serif';
    let textWidth = ctx.measureText(text).width;
    const maxTextWidth = canvas.width - 40;
    if (textWidth > maxTextWidth) {
        const scale = maxTextWidth / textWidth;
        currentTextSize = textSize * scale;
        ctx.font = 'bold ' + currentTextSize + 'px sans-serif';
    }
    ctx.textAlign = 'center';
    ctx.textBaseline = 'middle';
    ctx.fillText(text, canvas.width / 2, canvas.height / 2);
    
    const dataUrl = canvas.toDataURL('image/png');
    return dataUrl.substring(dataUrl.indexOf(',') + 1);
}"""
)
/**
 * JavaScript implementation of rendering text onto a canvas and returning the image base64 encoded.
 *
 * @param text The text to render.
 * @param textSize The font size.
 * @param textColorHex The text color in hex format.
 * @param bgColorHex The background color in hex format.
 * @return The base64-encoded image string.
 */
external fun drawTextToCanvasJs(
    text: String,
    textSize: Float,
    textColorHex: String,
    bgColorHex: String
): String

/**
 * Decodes a Base64-encoded string into a byte array.
 *
 * @param base64 The Base64 string to decode.
 * @return The decoded byte array.
 */
private fun decodeBase64(base64: String): ByteArray {
    val tbl = IntArray(256) { -1 }
    val alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"
    for (i in 0 until 64) tbl[alphabet[i].code] = i
    
    val len = base64.length
    var padding = 0
    if (len > 0 && base64[len - 1] == '=') padding++
    if (len > 1 && base64[len - 2] == '=') padding++
    
    val outputLen = (len * 3 / 4) - padding
    val out = ByteArray(outputLen)
    
    var outIdx = 0
    var buffer = 0
    var bits = 0
    for (i in 0 until len) {
        val c = base64[i]
        if (c == '=') break
        val v = tbl[c.code]
        if (v != -1) {
            buffer = (buffer shl 6) or v
            bits += 6
            if (bits >= 8) {
                bits -= 8
                out[outIdx++] = ((buffer shr bits) and 0xFF).toByte()
            }
        }
    }
    return out
}

/**
 * Converts a color integer value into an HTML-compatible hex string.
 *
 * @param color The color integer.
 * @return The hex color string.
 */
private fun colorToHex(color: Int): String {
    val a = ((color shr 24) and 0xFF).toString(16).padStart(2, '0')
    val r = ((color shr 16) and 0xFF).toString(16).padStart(2, '0')
    val g = ((color shr 8) and 0xFF).toString(16).padStart(2, '0')
    val b = (color and 0xFF).toString(16).padStart(2, '0')
    return "#$r$g$b$a"
}

/**
 * Renders the given text into a platform-specific bitmap representation on wasmJs.
 *
 * @param text The text to render.
 * @param textSize The size of the text.
 * @param textColor The color of the text.
 * @return The generated PlatformBitmap containing the rendered text.
 */
actual fun textAsBitmap(
    text: String,
    textSize: Float,
    textColor: Int,
): PlatformBitmap {
    val width = 300
    val height = 200

    val colorVal = textColor.toLong() and 0xFFFFFFFFL
    val r = ((colorVal shr 16) and 0xFFL).toInt()
    val g = ((colorVal shr 8) and 0xFFL).toInt()
    val b = (colorVal and 0xFFL).toInt()
    val luminance = 0.299 * r + 0.587 * g + 0.114 * b
    val isDarkText = luminance < 128
    val bgColor = if (isDarkText) 0xFFE0E0E0.toInt() else 0xFF242424.toInt()
    val finalTextColor = if (isDarkText) textColor else 0xFFFFFFFE.toInt()

    val textColorHex = colorToHex(finalTextColor)
    val bgColorHex = colorToHex(bgColor)

    val base64 = drawTextToCanvasJs(text, textSize, textColorHex, bgColorHex)
    val bytes = decodeBase64(base64)

    val image = Image.makeFromEncoded(bytes)
    val bitmap = Bitmap()
    bitmap.allocN32Pixels(width, height)
    val canvas = Canvas(bitmap)
    canvas.drawImage(image, 0f, 0f)

    return PlatformBitmap(bitmap.asComposeImageBitmap())
}
