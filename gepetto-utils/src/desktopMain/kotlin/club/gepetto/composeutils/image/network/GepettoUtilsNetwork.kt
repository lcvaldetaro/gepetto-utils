package club.gepetto.composeutils.image.network

object GepettoUtilsNetwork {
    /**
     * Downloads or retrieves a file from the network on desktop.
     *
     * @param ctx The context object (platform-specific).
     * @param filename The name of the file to retrieve.
     * @param baseUrl The base URL of the remote server.
     * @param directory The local directory to store/read the file.
     * @param forceOption If true, forces download even if file exists locally.
     * @param cleanOption If true, cleans up temporary files or directories.
     * @param onError Callback function invoked on error with an error code.
     * @param onSuccess Callback function invoked on success with response code and file bytes.
     */
    fun getFile(
        ctx: Any,
        filename: String,
        baseUrl: String = "",
        directory: String = "",
        forceOption: Boolean = false,
        cleanOption: Boolean = false,
        onError: (Int) -> Unit = {},
        onSuccess: (Int, ByteArray) -> Unit,
    ) {
        onError(-1)
    }
}
