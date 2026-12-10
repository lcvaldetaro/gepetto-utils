package club.gepetto.composeutils.webpage

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * Renders raw HTML data in a platform-specific Web view container.
 *
 * @param htmlData The raw HTML document text string to display.
 * @param modifier The modifier to be applied to the view container layout.
 */
@Composable
expect fun GcHtmlView(
    htmlData: String,
    modifier: Modifier = Modifier,
)

/**
 * Renders a simple HTML formatted text snippet in a platform-specific text or web viewer container.
 *
 * @param htmlText The HTML text content.
 * @param modifier The modifier to be applied to the view container layout.
 */
@Composable
expect fun GcHtmlText (
    htmlText : String,
    modifier: Modifier = Modifier,
)

/**
 * Renders an HTML file loaded from a local directory storage in a platform-specific Web view container.
 *
 * @param htmlFolder The directory folder path containing the HTML file.
 * @param htmlFilename The name of the HTML file.
 * @param modifier The modifier to be applied to the view container layout.
 */
@Composable
expect fun GcHtmlFile(
    htmlFolder: String,
    htmlFilename: String,
    modifier: Modifier = Modifier,
)


