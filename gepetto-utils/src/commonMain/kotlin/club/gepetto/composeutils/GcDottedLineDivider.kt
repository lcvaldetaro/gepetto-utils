package club.gepetto.composeutils

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DividerDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class GcDividerOrientation {
    Horizontal,
    Vertical
}

/**
 * A divider that draws a dotted or dashed line.
 *
 * @param modifier Modifier for the divider (e.g., padding).
 * @param orientation Whether the line is horizontal or vertical.
 * @param color The color of the line. Defaults to current LocalContentColor.
 * @param thickness The thickness (stroke width) of the line.
 * @param dotInterval The distance between the start of one dot and the start of the next.
 * @param dotLength The length of the dot/dash itself. Set equal to thickness for round dots.
 */
@Composable
fun GcDottedLineDivider(
    modifier: Modifier = Modifier,
    orientation: GcDividerOrientation = GcDividerOrientation.Vertical,
    color: Color = sysTextColor(),
    thickness: Dp = DividerDefaults.Thickness,
    dotInterval: Dp = 3.dp,
    dotLength: Dp = 1.dp
) {
    val canvasModifier = when (orientation) {
        GcDividerOrientation.Horizontal -> modifier.fillMaxWidth().height(thickness)
        GcDividerOrientation.Vertical -> modifier.fillMaxHeight().width(thickness)
    }

    Canvas(modifier = canvasModifier) {
        val strokeWidth = thickness.toPx()
        val dashOn = dotLength.toPx()
        val dashOff = (dotInterval - dotLength).toPx()
        val isHorizontal = orientation == GcDividerOrientation.Horizontal
        val start = if (isHorizontal) Offset(x = 0f, y = 0f) else Offset(x = 2f, y = 0f)
        val end = if (isHorizontal) Offset(x = size.width, y = 0f) else Offset(x = 2f, y = size.height)

        drawLine(
            color = color,
            start = start,
            end = end,
            strokeWidth = strokeWidth,
            pathEffect = PathEffect.dashPathEffect(
                intervals = floatArrayOf(dashOn, dashOff),
                phase = 0f
            )
        )
    }
}
