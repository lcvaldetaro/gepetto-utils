package club.gepetto.composeutils.webpage

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * A Composable that displays raw HTML content. Not supported on Desktop.
 *
 * @param htmlData The HTML string data to display.
 * @param modifier The modifier to be applied to the layout.
 */
@Composable
actual fun GcHtmlView(
    htmlData: String,
    modifier: Modifier,
) {
    Box(modifier) {
        Text("HTML View is not supported on Desktop")
    }
}

/**
 * A Composable that displays HTML text as a plain string on desktop.
 *
 * @param htmlText The HTML string text to display.
 * @param modifier The modifier to be applied to the layout.
 */
@Composable
actual fun GcHtmlText(
    htmlText: String,
    modifier: Modifier,
) {
    Box(modifier) {
        Text(htmlText)
    }
}

/**
 * A Composable that displays an HTML file from a specified folder. Not supported on Desktop.
 *
 * @param htmlFolder The folder where the HTML file is located.
 * @param htmlFilename The name of the HTML file.
 * @param modifier The modifier to be applied to the layout.
 */
@Composable
actual fun GcHtmlFile(
    htmlFolder: String,
    htmlFilename: String,
    modifier: Modifier,
) {
    Box(modifier) {
        Text("HTML File View is not supported on Desktop")
    }
}


