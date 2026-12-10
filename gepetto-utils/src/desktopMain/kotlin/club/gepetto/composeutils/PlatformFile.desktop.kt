package club.gepetto.composeutils

actual class PlatformFile(val file: java.io.File) {
    actual constructor(pathname: String) : this(java.io.File(pathname))
    actual constructor(parent: String, child: String) : this(java.io.File(parent, child))
    actual constructor(parent: PlatformFile?, child: String) : this(java.io.File(parent?.file, child))

    actual val parentFile: PlatformFile? get() = file.parentFile?.let { PlatformFile(it) }
    actual val absolutePath: String get() = file.absolutePath

    /**
     * Checks whether the file or directory exists.
     *
     * @return True if the file or directory exists, false otherwise.
     */
    actual fun exists(): Boolean = file.exists()
    /**
     * Creates the directory named by this abstract pathname.
     *
     * @return True if and only if the directory was created, false otherwise.
     */
    actual fun mkdir(): Boolean = file.mkdir()
    /**
     * Creates the directory named by this abstract pathname, including any necessary
     * but nonexistent parent directories.
     *
     * @return True if and only if the directory was created, along with all necessary
     * parent directories, false otherwise.
     */
    actual fun mkdirs(): Boolean = file.mkdirs()
    /**
     * Returns the length of the file denoted by this abstract pathname.
     *
     * @return The length, in bytes, of the file.
     */
    actual fun length(): Long = file.length()
    /**
     * Returns the time that the file denoted by this abstract pathname was last modified.
     *
     * @return A long value representing the time the file was last modified, measured in
     * milliseconds since the epoch.
     */
    actual fun lastModified(): Long = file.lastModified()
    /**
     * Deletes the file or directory denoted by this abstract pathname.
     *
     * @return True if and only if the file or directory is successfully deleted, false otherwise.
     */
    actual fun delete(): Boolean = file.delete()

    /**
     * Writes the specified text to the file.
     *
     * @param text The text to write to the file.
     */
    actual fun writeText(text: String) = file.writeText(text)
    /**
     * Reads the entire content of the file as a String.
     *
     * @return The text content of the file.
     */
    actual fun readText(): String = file.readText()
    /**
     * Writes the specified byte array to the file.
     *
     * @param bytes The byte array to write to the file.
     */
    actual fun writeBytes(bytes: ByteArray) = file.writeBytes(bytes)
}
