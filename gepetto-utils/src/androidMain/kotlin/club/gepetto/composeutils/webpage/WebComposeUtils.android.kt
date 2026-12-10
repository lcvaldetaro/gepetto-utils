package club.gepetto.composeutils.webpage

import android.annotation.SuppressLint
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color as ComposeColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.text.HtmlCompat
import club.gepetto.R
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor
import java.io.File

/**
 * A Composable function that renders HTML content in a WebView.
 *
 * @param htmlData the HTML string to display
 * @param modifier the Modifier to be applied to the layout
 */
@SuppressLint("SetJavaScriptEnabled")
@Composable
actual fun GcHtmlView(
    htmlData: String,
    modifier: Modifier,
) {
    AndroidView(
        modifier = modifier,
        factory = {
            WebView(it).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                webViewClient = WebViewClient()
                loadDataWithBaseURL(null, htmlData, "text/html", "UTF-8", null)
                settings.javaScriptEnabled = true
            }
        },
        update = {}
    )
}

/**
 * A Composable function that renders HTML text using an Android TextView.
 *
 * @param htmlText the HTML formatted string to display
 * @param modifier the Modifier to be applied to the layout
 */
@Composable
actual fun GcHtmlText(
    htmlText: String,
    modifier: Modifier,
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            TextView(context).apply {
                setText(HtmlCompat.fromHtml(htmlText, HtmlCompat.FROM_HTML_MODE_LEGACY))
            }
        }
    )
}

/**
 * A Composable function that reads an HTML file and renders it in a GcHtmlView.
 *
 * @param htmlFolder the directory path containing the HTML file
 * @param htmlFilename the name of the HTML file
 * @param modifier the Modifier to be applied to the layout
 */
@Composable
actual fun GcHtmlFile(
    htmlFolder: String,
    htmlFilename: String,
    modifier: Modifier,
) {
    val htmlFile = File(htmlFolder, htmlFilename)
    val htmlData = String(htmlFile.readBytes())
    GcHtmlView(htmlData, modifier)
}


