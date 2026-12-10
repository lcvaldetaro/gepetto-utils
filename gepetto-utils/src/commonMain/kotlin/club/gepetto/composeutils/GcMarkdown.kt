package club.gepetto.composeutils

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import com.mikepenz.markdown.m3.Markdown
import com.mikepenz.markdown.m3.markdownColor
import com.mikepenz.markdown.m3.markdownTypography
import com.mikepenz.markdown.compose.components.markdownComponents
import com.mikepenz.markdown.compose.elements.MarkdownCodeBlock
import com.mikepenz.markdown.compose.elements.MarkdownCodeFence
import com.mikepenz.markdown.compose.elements.MarkdownTable
import com.mikepenz.markdown.compose.elements.MarkdownTableHeader
import com.mikepenz.markdown.compose.elements.MarkdownTableRow
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth

/**
 * A unified markdown renderer that encapsulates text colors, standard heading font sizes
 * (H1 through H6), and layout details to prevent duplication across projects.
 */
@Composable
fun GcMarkdown(
    content: String,
    modifier: Modifier = Modifier,
    textColor: Color = sysTextColor(),
) {
    Markdown(
        content = content,
        colors = markdownColor(text = textColor),
        typography = markdownTypography(
            h1 = MaterialTheme.typography.headlineSmall,
            h2 = MaterialTheme.typography.headlineSmall.copy(fontSize = 20.sp),
            h3 = MaterialTheme.typography.headlineSmall.copy(fontSize = 18.sp),
            h4 = MaterialTheme.typography.headlineSmall.copy(fontSize = 16.sp),
            h5 = MaterialTheme.typography.headlineSmall.copy(fontSize = 14.sp),
            h6 = MaterialTheme.typography.headlineSmall.copy(fontSize = 12.sp),
            code = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, fontSize = 9.sp),
            inlineCode = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Monospace, fontSize = 9.sp),
        ),
        components = markdownComponents(
            table = { model ->
                MarkdownTable(
                    content = model.content,
                    node = model.node,
                    style = model.typography.table,
                    headerBlock = { content, node, tableWidth, style ->
                        MarkdownTableHeader(
                            content = content,
                            header = node,
                            tableWidth = tableWidth,
                            style = style,
                            maxLines = 10,
                            overflow = TextOverflow.Clip
                        )
                    },
                    rowBlock = { content, node, tableWidth, style ->
                        MarkdownTableRow(
                            content = content,
                            header = node,
                            tableWidth = tableWidth,
                            style = style,
                            maxLines = 10,
                            overflow = TextOverflow.Clip
                        )
                    }
                )
            }
        ),
        modifier = modifier
    )
}
