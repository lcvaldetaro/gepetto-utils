package club.gepetto.composeutils.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.image.GcImage
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysDisabledColor
import club.gepetto.composeutils.sysForegroundColor
import club.gepetto.composeutils.sysScrimColor
import club.gepetto.composeutils.sysTextColor
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import club.gepetto.composeutils.Res
import club.gepetto.composeutils.*

/**
 * A standard title bar composable supporting close, power off, back, and custom action icons, 
 * as well as single or multi-part titles.
 *
 * @param title The main title text.
 * @param modifier The modifier to apply to the row layout.
 * @param title2 An optional secondary title appended to the main title.
 * @param actionIcon The platform-specific icon resource for the custom action button.
 * @param disabledActionIcon The platform-specific icon resource to display when the action button is disabled.
 * @param menuUsed Whether to show a side menu icon button.
 * @param backUsed Whether to show a back button.
 * @param closeUsed Whether to show a close window/screen button.
 * @param actionIconEnabled Whether the custom action icon button is enabled for clicks.
 * @param powerOffUsed Whether to show a power-off style close button.
 * @param thinMode If true, renders smaller text and icons.
 * @param actionIconColor Tonal color applied to the custom action icon.
 * @param textColor Color of the title text.
 * @param backgroundColor Background color of the title bar row.
 * @param menuClicked Callback when the menu icon is clicked.
 * @param backClicked Callback when the back button is clicked.
 * @param closeClicked Callback when close or power off buttons are clicked.
 * @param actionIconClicked Callback when the custom action icon is clicked.
 */
@Composable
fun GcTitleWithActionIcon(
    title: String,
    modifier: Modifier = Modifier,
    title2: String? = null,
    actionIcon: PlatformIconResource? = null,
    disabledActionIcon: PlatformIconResource? = null,
    menuUsed: Boolean = false,
    backUsed: Boolean = true,
    closeUsed: Boolean = false,
    actionIconEnabled: Boolean = true,
    powerOffUsed: Boolean = false,
    thinMode : Boolean = false,
    actionIconColor: Color = sysScrimColor(),
    textColor: Color = sysTextColor(),
    backgroundColor: Color = sysBackgroundColor(),
    menuClicked: () -> Unit = {},
    backClicked: () -> Unit = {},
    closeClicked: () -> Unit = {},
    actionIconClicked: () -> Unit = {},
) {
    val iconSize = if (thinMode) 18.dp else 36.dp
    val fontSize = if (thinMode) 10.sp else 14.sp

    Row (modifier
        .fillMaxWidth()
        .background(backgroundColor)
    ) {
        if (closeUsed) {
            Icon(
                painter = painterResource(Res.drawable.gepetto_close_white_x),
                contentDescription = "Close",
                tint = sysForegroundColor(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .size(iconSize)
                    .clickable { closeClicked() }
                    .weight(1f),
            )
        }

        if (powerOffUsed) {
            GcImage(
                imageResourceRes = Res.drawable.gepetto_poweroff,
                contentDescription = "Close",
                modifier = Modifier.align(Alignment.CenterVertically).size(iconSize),
                onClick = closeClicked
            )
        }

        if (backUsed) {
            Icon(
                painter = painterResource(Res.drawable.gepetto_backarrow),
                contentDescription = "Back",
                tint = sysForegroundColor(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .size(iconSize)
                    .clickable { backClicked() }
                    .weight(1f),
            )
        }

        Column (Modifier.align(Alignment.CenterVertically).weight(5f)) {
            var newTitle = title
            title2?.let { newTitle = "${newTitle} - ${it}"}
            Text(
                text = newTitle,
                style = MaterialTheme.typography.titleLarge,
                color = textColor,
                fontWeight = FontWeight.Bold,
                fontSize = fontSize,
                modifier = Modifier.align(Alignment.CenterHorizontally),
            )
        }

        if (actionIcon != null) {
            val id = if (actionIconEnabled) actionIcon else if (disabledActionIcon != null) disabledActionIcon else actionIcon
            if (disabledActionIcon == null) {
                val clr = if (actionIconEnabled) actionIconColor else sysDisabledColor()
                Icon(
                    painter = platformPainterResource(id),
                    contentDescription = "Edit",
                    tint = clr,
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .size(iconSize)
                        .clickable { if (actionIconEnabled) actionIconClicked() }
                        .weight(1f),
                )
            }
            else {
                Icon(
                    painter = platformPainterResource(id),
                    contentDescription = "Edit",
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .size(iconSize)
                        .clickable { if (actionIconEnabled) actionIconClicked() }
                        .weight(1f),
                )
            }
        }

        if (menuUsed) {
            Icon(
                painter = painterResource(Res.drawable.gepetto_menu),
                contentDescription = "Menu",
                tint = sysForegroundColor(),
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .size(iconSize)
                    .clickable { menuClicked() }
            )
        }

        if ((closeUsed || powerOffUsed || backUsed) && actionIcon == null && !menuUsed) {
            Spacer(Modifier.size(iconSize))
        }
    }
}