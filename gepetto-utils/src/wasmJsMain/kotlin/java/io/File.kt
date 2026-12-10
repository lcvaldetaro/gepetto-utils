package java.io

class File(val path: String) {
    constructor(parent: String, child: String) : this(if (parent.isEmpty()) child else "$parent/$child")
    constructor(parent: File?, child: String) : this(if (parent == null) child else "${parent.path}/$child")

    val parentFile: File? get() {
        val idx = path.lastIndexOf('/')
        return if (idx == -1) null else File(path.substring(0, idx))
    }
    val absolutePath: String get() = path

    /**
     * Checks whether the file or directory exists. Stub implementation.
     *
     * @return True if the file or directory exists, false otherwise.
     */
    fun exists(): Boolean = false
    /**
     * Writes the specified text to the file. Stub implementation.
     *
     * @param text The text to write to the file.
     */
    fun writeText(text: String) {}
    /**
     * Reads the entire content of the file as a String. Stub implementation.
     *
     * @return The text content of the file.
     */
    fun readText(): String = ""
    /**
     * Writes the specified byte array to the file. Stub implementation.
     *
     * @param bytes The byte array to write to the file.
     */
    fun writeBytes(bytes: ByteArray) {}
    /**
     * Reads the entire content of the file as a byte array. Stub implementation.
     *
     * @return The byte content of the file.
     */
    fun readBytes(): ByteArray = ByteArray(0)
    /**
     * Creates the directory named by this abstract pathname, including any necessary
     * but nonexistent parent directories. Stub implementation.
     *
     * @return True if and only if the directory was created, along with all necessary
     * parent directories, false otherwise.
     */
    fun mkdirs(): Boolean = false
    /**
     * Returns the length of the file denoted by this abstract pathname. Stub implementation.
     *
     * @return The length, in bytes, of the file.
     */
    fun length(): Long = 0L
    /**
     * Returns the time that the file denoted by this abstract pathname was last modified. Stub implementation.
     *
     * @return A long value representing the time the file was last modified.
     */
    fun lastModified(): Long = 0L
    /**
     * Deletes the file or directory denoted by this abstract pathname. Stub implementation.
     *
     * @return True if and only if the file or directory is successfully deleted, false otherwise.
     */
    fun delete(): Boolean = false
}
