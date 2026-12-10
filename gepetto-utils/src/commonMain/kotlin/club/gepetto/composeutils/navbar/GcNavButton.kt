package club.gepetto.composeutils.navbar

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.isDark
import club.gepetto.composeutils.sysForegroundColor
import club.gepetto.composeutils.PlatformBitmap
import club.gepetto.composeutils.toImageBitmap
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

data class GcNavButton(
    val label: String? = null,
    val resourceIcon: Int? = null,
    val resourceResIcon: DrawableResource? = null,
    val imageVector: ImageVector? = null,
    val tint: Color? = null,
    val iconSize: Dp = 32.dp,
    val extraDp: Dp = 18.dp,
    val fontSize: TextUnit = 10.sp,
    val bitmap: PlatformBitmap? = null,
    val contentDescription: String? = null,
    val navChoice: String? = null,
    val outline: Boolean = false,
    val rounded: Boolean = true,
    val vector: Boolean = true,
    val onClick: (GcNavButton) -> Unit = {},
) {
    @Deprecated("Binary compatibility", level = DeprecationLevel.HIDDEN)
    constructor(
        label: String? = null,
        resourceIcon: Int? = null,
        imageVector: ImageVector? = null,
        tint: Color? = null,
        iconSize: Dp = 32.dp,
        extraDp: Dp = 18.dp,
        fontSize: TextUnit = 10.sp,
        bitmap: PlatformBitmap? = null,
        contentDescription: String? = null,
        navChoice: String? = null,
        outline: Boolean = false,
        rounded: Boolean = true,
        vector: Boolean = true,
        onClick: (GcNavButton) -> Unit = {},
    ) : this(
        label = label,
        resourceIcon = resourceIcon,
        resourceResIcon = null,
        imageVector = imageVector,
        tint = tint,
        iconSize = iconSize,
        extraDp = extraDp,
        fontSize = fontSize,
        bitmap = bitmap,
        contentDescription = contentDescription,
        navChoice = navChoice,
        outline = outline,
        rounded = rounded,
        vector = vector,
        onClick = onClick,
    )
}

/**
 * Composable function to draw a horizontal row of navigation buttons.
 *
 * @param gcButtons The list of [GcNavButton] configurations to display.
 * @param modifier The modifier to apply to the row layout.
 * @param foregroundColor The foreground color for text/icons.
 * @param backgroundColor The background color of the buttons.
 * @param iconBackgroundColor The background color to use for the button icons.
 * @param iconTitleColor The color for the button text labels.
 * @param iconSize The size of the button icons.
 * @param fontSize The size of the button label text.
 * @param extraDp Extra padding space around the icon.
 * @param railColumns The target number of columns to align to.
 * @param navChoice The currently selected navigation item key.
 * @param isFocused Whether the buttons should be displayed as focused.
 */
@Composable
internal fun GcDrawNavButtons(
    gcButtons : List<GcNavButton>,
    modifier: Modifier = Modifier,
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = Color.Companion.Transparent,
    iconBackgroundColor: Color = backgroundColor,
    iconTitleColor: Color = foregroundColor,
    iconSize: Dp = gcButtons[0].iconSize,
    fontSize: TextUnit = gcButtons[0].fontSize,
    extraDp: Dp = gcButtons[0].extraDp,
    railColumns: Int = 1,
    navChoice: String? = null,
    isFocused: Boolean = false,
) {
    @Composable
    fun drawButtons() {
        gcButtons.forEach { gcButton ->
            GcDrawNavButton(
                gcButton = gcButton,
                foregroundColor = foregroundColor,
                backgroundColor = backgroundColor,
                iconBackgroundColor = iconBackgroundColor,
                iconSize = iconSize,
                fontSize = fontSize,
                extraDp = extraDp,
                navChoice = navChoice,
                isFocused = isFocused,
            )
        }
    }

    Row(modifier) {
        drawButtons()
        if (gcButtons.size < railColumns) {
            var i = 0
            while(++i <= railColumns-gcButtons.size)
                Spacer(Modifier.size(gcButtons[0].iconSize + gcButtons[0].extraDp))
        }
    }
}

/**
 * Composable function to draw a single navigation button.
 *
 * @param gcButton The [GcNavButton] configuration to display.
 * @param modifier The modifier to apply to the button layout.
 * @param foregroundColor The foreground color for text/icons.
 * @param backgroundColor The background color of the button.
 * @param iconBackgroundColor The background color to use for the button icon.
 * @param iconTitleColor The color for the button text label.
 * @param iconSize The size of the button icon.
 * @param fontSize The size of the button label text.
 * @param extraDp Extra padding space around the icon.
 * @param navChoice The currently selected navigation item key.
 * @param isFocused Whether the button should be displayed as focused.
 */
@Composable
internal fun GcDrawNavButton(
    gcButton : GcNavButton,
    modifier: Modifier = Modifier,
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = Color.Transparent,
    iconBackgroundColor: Color = backgroundColor,
    iconTitleColor: Color = foregroundColor,
    iconSize: Dp = gcButton.iconSize,
    fontSize: TextUnit = gcButton.fontSize,
    extraDp: Dp = gcButton.extraDp,
    navChoice: String? = null,
    isFocused: Boolean = false,
) {
    val extra = extraDp
    val selected = (navChoice != null && navChoice == gcButton.label) || (gcButton.navChoice != null && gcButton.navChoice == gcButton.label)

    val interactionSource = remember { MutableInteractionSource() }
    val isFocusedInternally by interactionSource.collectIsFocusedAsState()
    val focused = isFocused || isFocusedInternally

    val boxSize = iconSize + extra
    val boxModifier = modifier
        .background(backgroundColor)
        .width(iconSize+extra)
        .height(boxSize)
        .clickable(
            interactionSource = interactionSource,
            indication = LocalIndication.current,
            onClick = { gcButton.onClick(gcButton) }
        )

    Box(modifier = boxModifier) {
        var imageModifier = Modifier
            .align(Alignment.TopCenter)
            .width(iconSize)
            .height(iconSize)

        val isDark = isDark()
        val borderStrokeColor = if (focused) foregroundColor else if (isDark) Color.Gray else Color.LightGray
        val borderStroke = BorderStroke(if (focused) 2.dp else 1.dp, color = borderStrokeColor)
        val shape = RoundedCornerShape(8.dp)

        val showOutline = if (focused) !gcButton.outline else gcButton.outline

        if (showOutline && gcButton.rounded) {
            imageModifier = imageModifier.clip(shape).border(borderStroke, shape)
        } else
        if (gcButton.rounded) {
            imageModifier = imageModifier.clip(shape)
        } else
        if (showOutline) {
            imageModifier = imageModifier.border(borderStroke)
        }

        if (gcButton.imageVector != null) {
            Icon(
                imageVector = gcButton.imageVector,
                contentDescription = gcButton.contentDescription,
                modifier = imageModifier.background(iconBackgroundColor),
                tint = if (gcButton.tint != null) gcButton.tint else foregroundColor
            )
        }

        if (gcButton.resourceResIcon != null) {
            if (gcButton.vector) {
                Icon(
                    painter = painterResource(gcButton.resourceResIcon),
                    contentDescription = gcButton.contentDescription,
                    modifier = imageModifier.background(iconBackgroundColor),
                    tint = if (gcButton.tint != null) gcButton.tint else foregroundColor
                )
            }
            else {
                Image(
                    painter = painterResource(gcButton.resourceResIcon),
                    contentDescription = gcButton.contentDescription,
                    contentScale = ContentScale.FillBounds,
                    modifier = imageModifier.background(iconBackgroundColor),
                )
            }
        } else if (gcButton.resourceIcon != null && gcButton.resourceIcon != 0) {
            club.gepetto.composeutils.image.LegacyImageResource(
                resId = gcButton.resourceIcon,
                modifier = imageModifier.background(iconBackgroundColor),
                contentDescription = gcButton.contentDescription,
                contentScale = ContentScale.FillBounds
            )
        }

        if (gcButton.bitmap != null) {
            Image(
                bitmap = gcButton.bitmap.toImageBitmap(),
                contentDescription = gcButton.contentDescription,
                contentScale = ContentScale.FillBounds,
                modifier = imageModifier,
            )
        }

        if (gcButton.label != null) {
            val fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
            Text(
                text = gcButton.label,
                textAlign = TextAlign.Center,
                fontSize = fontSize,
                fontWeight = fontWeight,
                lineHeight = fontSize,
                color = iconTitleColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(iconBackgroundColor)
            )
        }

        if (selected) HorizontalDivider(
            Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            color = foregroundColor
        )
    }
}
