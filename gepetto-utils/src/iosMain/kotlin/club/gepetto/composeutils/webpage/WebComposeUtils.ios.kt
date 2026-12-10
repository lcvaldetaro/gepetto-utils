package club.gepetto.composeutils.webpage

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun GcHtmlView(htmlData: String, modifier: Modifier) {
    Box(modifier) { Text(htmlData) }
}

@Composable
actual fun GcHtmlText(htmlText: String, modifier: Modifier) {
    Box(modifier) { Text(htmlText) }
}

@Composable
actual fun GcHtmlFile(htmlFolder: String, htmlFilename: String, modifier: Modifier) {
    Box(modifier)
}
