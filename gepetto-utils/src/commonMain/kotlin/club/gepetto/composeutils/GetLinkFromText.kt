package club.gepetto.composeutils

/**
 * Extracts the first URL (starting with http:// or https://) from the given text string.
 *
 * @param string The text containing the potential URL.
 * @return The extracted URL string, or an empty string if no URL is found.
 */
fun getLinkFromText (string: String) : String {
    var result = ""
    var protocolIndex = string.indexOf("http://")
    if (protocolIndex == -1)
        protocolIndex = string.indexOf("https://")
    if (protocolIndex != -1) {
        var endIndex = string.indexOf(' ', protocolIndex)
        if (endIndex == -1)
            endIndex = string.length

        result = string.substring(protocolIndex, endIndex)
    }

    return result
}