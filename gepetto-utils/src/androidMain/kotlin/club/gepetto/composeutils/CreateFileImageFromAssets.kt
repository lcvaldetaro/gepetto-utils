package club.gepetto.composeutils

import android.content.Context
import java.io.File

/**
 * Copies a file asset from Android assets to a PlatformFile.
 *
 * @param ctx the Context to access asset manager
 * @param image the target PlatformFile where asset data is written
 * @param resource the asset resource path
 */
actual fun createFileImageFromAssets (ctx: Context, image: PlatformFile, resource: String) {
    val stream = ctx.assets.open(resource)
    val data = ByteArray(1000000)
    stream.read(data)
    image.writeBytes(data)
}

