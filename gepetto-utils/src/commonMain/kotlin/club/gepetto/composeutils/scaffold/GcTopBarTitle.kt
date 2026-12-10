package club.gepetto.composeutils.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor

/**
 * A customized text title container for top bars, supporting rounded/flat shapes and bordered/borderless styles.
 *
 * @param title The title text string to render.
 * @param modifier The modifier to be applied to the outer layout box.
 * @param style The visual style style category of the title container.
 * @param textStyle The text style configuration (font size, letter spacing, etc.).
 * @param fontWeight The font weight (thickness) of the title text.
 * @param backgroundColor The background color of the title container.
 * @param color The text and border color of the title container.
 */
@Composable
fun GcTopBarTitle(
    title: String,
    modifier: Modifier = Modifier,
    style: GcTopBarTitleStyle = GcTopBarTitleStyle.ROUNDED_WITH_BORDER,
    textStyle: TextStyle = MaterialTheme.typography.headlineSmall,
    fontWeight: FontWeight = FontWeight.Normal,
    backgroundColor: Color = sysBackgroundColor(),
    color: Color = sysForegroundColor()
) {

    val boxModifier = when(style) {
        GcTopBarTitleStyle.ROUNDED_WITH_BORDER -> modifier
            .clip(shape = MaterialTheme.shapes.large)
            .border(width = 1.dp, color = color, shape = MaterialTheme.shapes.large)
            .background(backgroundColor)
            .padding(horizontal = 4.dp)
        GcTopBarTitleStyle.ROUNDED_WITHOUT_BORDER -> modifier
            .clip(shape = MaterialTheme.shapes.large)
            .border(width = 1.dp, color = backgroundColor, shape = MaterialTheme.shapes.large)
            .background(backgroundColor)
            .padding(horizontal = 4.dp)
        GcTopBarTitleStyle.FLAT_WITH_BORDER -> modifier
            .border(width = 1.dp, color = color)
            .background(backgroundColor)
            .padding(horizontal = 4.dp)
        GcTopBarTitleStyle.FLAT_WITHOUT_BORDER -> modifier
            .background(backgroundColor)
            .padding(horizontal = 4.dp)
    }
    Box(boxModifier) {
        Text(
            modifier = Modifier.align(Alignment.Center),
            text = title,
            textAlign = TextAlign.Center,
            fontWeight = fontWeight,
            style = textStyle,
            color = color,
        )
    }
}

enum class GcTopBarTitleStyle { ROUNDED_WITH_BORDER, ROUNDED_WITHOUT_BORDER, FLAT_WITHOUT_BORDER, FLAT_WITH_BORDER }