package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration

/**
 * Utility function to find a URL inside a string and format it as an [AnnotatedString] with underline and blue link styling.
 *
 * @param string The text content containing potential URLs to format.
 * @return An [AnnotatedString] containing the formatted text and hyperlink styles.
 */
@Composable
fun textWithLinks (
    string: String
) : AnnotatedString {
    var protocolIndex = string.indexOf("http://")
    if (protocolIndex == -1)
        protocolIndex = string.indexOf("https://")
    if (protocolIndex != -1) {
        val annotatedString = buildAnnotatedString {
            var endIndex = string.indexOf(' ', protocolIndex)
            if (endIndex == -1)
                endIndex = string.length
            append(string)
            addStyle(
                style = SpanStyle(
                    color = Color(0xff64B5F6),
                    textDecoration = TextDecoration.Underline
                ), start = protocolIndex, end = endIndex
            )
        }
        return annotatedString
    }
    else {
        val annotatedString = buildAnnotatedString { append(string) }
        return annotatedString
    }
}
