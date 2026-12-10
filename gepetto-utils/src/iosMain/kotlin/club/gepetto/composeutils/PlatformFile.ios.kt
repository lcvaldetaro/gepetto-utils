@file:OptIn(kotlinx.cinterop.ExperimentalForeignApi::class)
package club.gepetto.composeutils

import kotlinx.cinterop.addressOf
import kotlinx.cinterop.usePinned
import platform.Foundation.*

actual class PlatformFile {
    val path: String

    actual constructor(pathname: String) { 
        this.path = pathname 
    }
    actual constructor(parent: String, child: String) { 
        this.path = if (parent.isEmpty()) child else if (parent.endsWith("/")) "$parent$child" else "$parent/$child" 
    }
    actual constructor(parent: PlatformFile?, child: String) {
        this.path = if (parent == null) child else if (parent.path.endsWith("/")) "${parent.path}$child" else "${parent.path}/$child"
    }

    actual val parentFile: PlatformFile?
        get() {
            val trimmed = path.trimEnd('/')
            val idx = trimmed.lastIndexOf('/')
            return if (idx > 0) PlatformFile(trimmed.substring(0, idx)) else null
        }
    actual val absolutePath: String get() = path

    actual fun exists(): Boolean = NSFileManager.defaultManager.fileExistsAtPath(path)

    actual fun writeText(text: String) {
        val nsStr = NSString.create(string = text)
        nsStr.writeToFile(path, atomically = true, encoding = NSUTF8StringEncoding, error = null)
    }

    actual fun readText(): String {
        val data = NSData.dataWithContentsOfFile(path) ?: return ""
        return NSString.create(data = data, encoding = NSUTF8StringEncoding)?.toString() ?: ""
    }

    actual fun writeBytes(bytes: ByteArray) {
        if (bytes.isEmpty()) {
            NSData().writeToFile(path, atomically = true)
            return
        }
        bytes.usePinned { pinned ->
            val nsData = NSData.create(
                bytes = pinned.addressOf(0),
                length = bytes.size.toULong()
            )
            nsData.writeToFile(path, atomically = true)
        }
    }

    actual fun mkdir(): Boolean =
        NSFileManager.defaultManager.createDirectoryAtPath(
            path, withIntermediateDirectories = false, attributes = null, error = null
        )

    actual fun mkdirs(): Boolean =
        NSFileManager.defaultManager.createDirectoryAtPath(
            path, withIntermediateDirectories = true, attributes = null, error = null
        )

    actual fun length(): Long {
        val attrs = NSFileManager.defaultManager.attributesOfItemAtPath(path, error = null)
            ?: return 0L
        return (attrs[NSFileSize] as? NSNumber)?.longValue ?: 0L
    }

    actual fun lastModified(): Long {
        val attrs = NSFileManager.defaultManager.attributesOfItemAtPath(path, error = null)
            ?: return 0L
        val date = attrs[NSFileModificationDate] as? NSDate ?: return 0L
        return (date.timeIntervalSince1970 * 1000.0).toLong()
    }

    actual fun delete(): Boolean =
        NSFileManager.defaultManager.removeItemAtPath(path, error = null)
}
