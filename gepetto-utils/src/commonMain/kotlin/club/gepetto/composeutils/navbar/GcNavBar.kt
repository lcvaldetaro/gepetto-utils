package club.gepetto.composeutils.navbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.sysForegroundColor

/**
 * A navigation bar component that draws a series of [GcNavButton]s either horizontally or vertically.
 *
 * @param modifier The modifier to apply to the layout.
 * @param foregroundColor The color to use for the button foregrounds (text and icons).
 * @param backgroundColor The background color of the navigation bar.
 * @param iconBackgroundColor The background color to use for icons inside the buttons.
 * @param iconSize The size of the icons.
 * @param fontSize The size of the button label text.
 * @param columns The number of columns, applicable if vertical.
 * @param divider Whether to display a divider line at the top/side.
 * @param vertical Whether the navigation bar should be drawn vertically.
 * @param navChoice The currently selected navigation item key.
 * @param gcNavButtons The list of buttons to display in the navigation bar.
 */
@Composable
fun GcNavBar(
    modifier: Modifier = Modifier,
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = Color.Companion.Transparent,
    iconBackgroundColor: Color = backgroundColor,
    iconSize: Dp = 24.dp,
    fontSize: TextUnit = 10.sp,
    columns: Int = 1,
    divider: Boolean = true,
    vertical: Boolean = false,
    navChoice: String? = null,
    gcNavButtons: List<GcNavButton> = listOf(),
) {

    if (vertical) {
        GcVerticalNavBar(
            modifier = modifier,
            foregroundColor = foregroundColor,
            backgroundColor = backgroundColor,
            iconBackgroundColor = iconBackgroundColor,
            iconSize = iconSize,
            fontSize = fontSize,
            columns = columns,
            divider = divider,
            navChoice = navChoice,
            gcNavButtons = gcNavButtons,
        )
        return
    }

    Column(modifier.fillMaxWidth().background(color = backgroundColor)) {

        if (divider) HorizontalDivider(color = Color.LightGray, modifier = Modifier.padding(bottom = 4.dp))

        Row {
            val weight: Float = 100.0F / gcNavButtons.size

            gcNavButtons.forEach { gcButton ->
                GcDrawNavButton(
                    foregroundColor = foregroundColor,
                    backgroundColor = backgroundColor,
                    iconSize = iconSize,
                    gcButton = gcButton,
                    fontSize = fontSize,
                    navChoice = navChoice,
                    modifier = Modifier.weight(weight)
                )
            }
        }
    }
}
