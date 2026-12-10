package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
expect class PlatformFile {
    constructor(pathname: String)
    constructor(parent: String, child: String)
    constructor(parent: PlatformFile?, child: String)

    val parentFile: PlatformFile?
    val absolutePath: String

    /**
     * Checks if this platform file exists.
     *
     * @return True if the file exists, false otherwise.
     */
    fun exists(): Boolean

    /**
     * Writes the specified text to this file.
     *
     * @param text The text to write.
     */
    fun writeText(text: String)

    /**
     * Reads the entire content of this file as a string.
     *
     * @return The file content as a string.
     */
    fun readText(): String

    /**
     * Writes the specified byte array to this file.
     *
     * @param bytes The bytes to write.
     */
    fun writeBytes(bytes: ByteArray)

    /**
     * Creates the directory named by this abstract pathname.
     *
     * @return True if the directory was created, false otherwise.
     */
    fun mkdir(): Boolean

    /**
     * Creates the directory named by this abstract pathname, including any necessary parent directories.
     *
     * @return True if directories were created, false otherwise.
     */
    fun mkdirs(): Boolean

    /**
     * Returns the length of the file denoted by this pathname.
     *
     * @return The length of the file in bytes.
     */
    fun length(): Long

    /**
     * Returns the time when this file was last modified.
     *
     * @return The last modified timestamp in milliseconds.
     */
    fun lastModified(): Long

    /**
     * Deletes the file or directory denoted by this pathname.
     *
     * @return True if deletion succeeded, false otherwise.
     */
    fun delete(): Boolean
}

/**
 * Obtains the current system time in milliseconds.
 *
 * @return The current system time in milliseconds.
 */
expect fun gcCurrentTimeMillis(): Long

expect abstract class Context

// QrCodeView expectation
/**
 * A composable view that renders a QR code for the specified data.
 *
 * @param data The data to encode in the QR code.
 * @param modifier The modifier to apply to the layout.
 */
@Composable
expect fun QrCodeView(
    data: String,
    modifier: Modifier = Modifier,
)

// File utility expectations
/**
 * Copies an image file from assets to the specified platform file.
 *
 * @param ctx The context to access assets.
 * @param image The destination file.
 * @param resource The asset resource path.
 */
expect fun createFileImageFromAssets(ctx: Context, image: PlatformFile, resource: String)

/**
 * Copies an image file from a drawable resource to the specified platform file.
 *
 * @param ctx The context to access drawable resources.
 * @param imageFile The destination file.
 * @param resource The drawable resource ID.
 */
expect fun createFileImageFromDrawable(ctx: Context, imageFile: PlatformFile, resource: Int)

/**
 * Creates a platform bitmap from a drawable resource.
 *
 * @param ctx The context to access drawable resources.
 * @param resource The drawable resource ID.
 * @return The created [PlatformBitmap], or null if it could not be created.
 */
expect fun createBitmapFromDrawable(ctx: Context, resource: Int): PlatformBitmap?

/**
 * Composable function to create a file image from a drawable resource.
 *
 * @param imageFile The destination file.
 * @param resource The drawable resource ID.
 */
@Composable
expect fun CreateFileImageFromDrawable(imageFile: PlatformFile, resource: Int)

// Bitmap utility expectations
/**
 * Inverts the colors of the specified platform bitmap.
 *
 * @param bitmap The source bitmap.
 * @return The inverted [PlatformBitmap], or null if inversion failed.
 */
expect fun invertBitmapColors(bitmap: PlatformBitmap): PlatformBitmap?

// GcCoil2Image expectation
/**
 * Composable function that loads and displays an image from a URL, with caching and fallback options.
 *
 * @param url The image URL.
 * @param modifier The modifier to apply to the layout.
 * @param contentScale The content scale to apply.
 * @param contentDescription The description of the image content.
 * @param errorImage The drawable resource ID for error image.
 * @param fallbackImage The drawable resource ID for fallback image.
 * @param placeHolderImage The drawable resource ID for placeholder image.
 * @param cache Whether to cache the image.
 * @param onError Callback triggered on image loading error.
 * @param onSuccess Callback triggered on image loading success.
 */
@Composable
expect fun GcCoil2Image(
    url: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.FillBounds,
    contentDescription: String? = null,
    errorImage: Int = 0,
    fallbackImage: Int = 0,
    placeHolderImage: Int = 0,
    cache: Boolean = true,
    onError: (Any) -> Unit = {},
    onSuccess: () -> Unit = {}
)
