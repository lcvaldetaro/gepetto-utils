package club.gepetto.composeutils.webpage

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor

/**
 * A screen composable that triggers opening a web page [url] in the default platform browser 
 * while showing a placeholder message and a close/back navigation button.
 *
 * @param url The target web address to open.
 * @param modifier The modifier to be applied to the screen container layout.
 * @param onlyShowWhenLoaded Unused configuration parameter for loading state visibility.
 * @param closeIcon Whether to show a close icon (✕) button.
 * @param backIcon Whether to show a back navigation button style.
 * @param forceLightTheme If true, forces the light theme colors.
 * @param forceDarkTheme If true, forces the dark theme colors.
 * @param title The title text header.
 * @param onBackClick Callback invoked when the close/back icon button is clicked.
 */
@Composable
fun GcWebPageScreen(
    url: String,
    modifier: Modifier = Modifier,
    onlyShowWhenLoaded: Boolean = false,
    closeIcon: Boolean = true,
    backIcon: Boolean = false,
    forceLightTheme: Boolean = false,
    forceDarkTheme: Boolean = false,
    title: String = "",
    onBackClick: () -> Unit,
) {
    val tint = if (forceDarkTheme) ComposeColor.White else if (forceLightTheme) ComposeColor.Black else sysForegroundColor()
    val backGroundColor = if (forceDarkTheme) ComposeColor.Black else if (forceLightTheme) ComposeColor.White else sysBackgroundColor()

    val uriHandler = androidx.compose.ui.platform.LocalUriHandler.current
    LaunchedEffect(url) {
        try {
            uriHandler.openUri(url)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    Box (modifier.background(backGroundColor).fillMaxSize()) {
        Column(Modifier.safeContentPadding().padding(16.dp)) {
            Row {
                if (closeIcon || backIcon) {
                    Text(
                        text = "✕",
                        color = tint,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        modifier = Modifier.align(Alignment.CenterVertically).clickable { onBackClick() }
                    )
                }

                Text(
                    title,
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    modifier = Modifier.align(Alignment.CenterVertically).padding(horizontal = 16.dp)
                )
            }
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = "Opening URL in default browser:\n$url",
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp,
                    color = tint
                )
            }
        }
    }
}
