package club.gepetto.composeutils

actual class PlatformFile actual constructor(val pathname: String) {
    actual constructor(parent: String, child: String) : this(if (parent.isEmpty()) child else "$parent/$child")
    actual constructor(parent: PlatformFile?, child: String) : this(if (parent == null) child else "${parent.pathname}/$child")

    actual val parentFile: PlatformFile? get() {
        val idx = pathname.lastIndexOf('/')
        return if (idx == -1) null else PlatformFile(pathname.substring(0, idx))
    }
    actual val absolutePath: String get() = pathname

    /**
     * Checks whether the file or directory exists. Stub implementation on WasmJs.
     *
     * @return True if the file or directory exists, false otherwise.
     */
    actual fun exists(): Boolean = false
    /**
     * Writes the specified text to the file. Stub implementation on WasmJs.
     *
     * @param text The text to write to the file.
     */
    actual fun writeText(text: String) {}
    /**
     * Reads the entire content of the file as a String. Stub implementation on WasmJs.
     *
     * @return The text content of the file.
     */
    actual fun readText(): String = ""
    /**
     * Writes the specified byte array to the file. Stub implementation on WasmJs.
     *
     * @param bytes The byte array to write to the file.
     */
    actual fun writeBytes(bytes: ByteArray) {}
    /**
     * Creates the directory named by this abstract pathname. Stub implementation on WasmJs.
     *
     * @return True if and only if the directory was created, false otherwise.
     */
    actual fun mkdir(): Boolean = false
    /**
     * Creates the directory named by this abstract pathname, including any necessary
     * but nonexistent parent directories. Stub implementation on WasmJs.
     *
     * @return True if and only if the directory was created, along with all necessary
     * parent directories, false otherwise.
     */
    actual fun mkdirs(): Boolean = false
    /**
     * Returns the length of the file denoted by this abstract pathname. Stub implementation on WasmJs.
     *
     * @return The length, in bytes, of the file.
     */
    actual fun length(): Long = 0L
    /**
     * Returns the time that the file denoted by this abstract pathname was last modified. Stub implementation on WasmJs.
     *
     * @return A long value representing the time the file was last modified.
     */
    actual fun lastModified(): Long = 0L
    /**
     * Deletes the file or directory denoted by this abstract pathname. Stub implementation on WasmJs.
     *
     * @return True if and only if the file or directory is successfully deleted, false otherwise.
     */
    actual fun delete(): Boolean = false
}
