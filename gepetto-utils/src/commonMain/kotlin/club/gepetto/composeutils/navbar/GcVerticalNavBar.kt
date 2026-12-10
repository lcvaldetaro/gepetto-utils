package club.gepetto.composeutils.navbar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.sysForegroundColor

/**
 * A vertical navigation bar component that draws a series of [GcNavButton]s inside a grid.
 *
 * @param modifier The modifier to apply to the layout.
 * @param foregroundColor The color to use for the button foregrounds (text and icons).
 * @param backgroundColor The background color of the navigation bar.
 * @param iconBackgroundColor The background color to use for icons inside the buttons.
 * @param iconSize The size of the icons.
 * @param fontSize The size of the button label text.
 * @param columns The number of columns in the grid.
 * @param divider Whether to display a vertical divider line on the right side.
 * @param navChoice The currently selected navigation item key.
 * @param gcNavButtons The list of buttons to display in the navigation bar.
 */
@Composable
fun GcVerticalNavBar(
    modifier: Modifier = Modifier,
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = Color.Transparent,
    iconBackgroundColor: Color = backgroundColor,
    iconSize: Dp = 24.dp,
    fontSize: TextUnit = 10.sp,
    columns: Int = 1,
    divider: Boolean = true,
    navChoice: String? = null,
    gcNavButtons: List<GcNavButton> = listOf(),
) {
    Row(modifier.background(color = backgroundColor)) {
       val gridColumns = GridCells.Fixed(columns)
       LazyVerticalGrid (columns = gridColumns, modifier = Modifier.padding(horizontal = 4.dp)) {
            gcNavButtons.forEach { gcButton ->
                item {
                    GcDrawNavButton(
                        foregroundColor = foregroundColor,
                        backgroundColor = backgroundColor,
                        iconBackgroundColor = iconBackgroundColor,
                        iconSize = iconSize,
                        gcButton = gcButton,
                        fontSize = fontSize,
                        navChoice = navChoice,
                    )
                }
            }
        }

        if (divider) VerticalDivider(color = Color.LightGray, modifier = Modifier.padding(bottom = 4.dp))
    }
}
