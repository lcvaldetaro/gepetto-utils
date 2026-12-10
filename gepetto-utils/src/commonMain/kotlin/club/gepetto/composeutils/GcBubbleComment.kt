package club.gepetto.composeutils

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.absoluteOffset
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/**
 * A speech/comment bubble composable with an optional pointer triangle at one of the corners.
 *
 * @param modifier The modifier to be applied to the bubble layout.
 * @param alpha The opacity value of the bubble surface.
 * @param corner The corner of the bubble where the pointer points to.
 * @param backgroundcolor The background color of the bubble.
 * @param bordercolor The border color of the bubble.
 * @param pointer Whether to display the triangle pointer.
 * @param content The composable content layout inside the bubble.
 */
@Composable
fun GcBubbleComment (
    modifier : Modifier = Modifier,
    alpha: Float = 0.5F,
    corner: Corner = Corner.BOTTOM_LEFT,
    backgroundcolor: Color = if (isSystemInDarkTheme()) Color.DarkGray else Color.LightGray,
    bordercolor: Color = if (isSystemInDarkTheme()) Color.Gray else Color.White,
    pointer: Boolean = true,
    content: @Composable () -> Unit
) {
    val roundedCorners = RoundedCornerShape(8.dp)
    val shape = bubbleShape(corner = corner)
    val pointerShape = trianglePointerShape(corner = corner)

    val color = if (isSystemInDarkTheme()) {
        Color.DarkGray
    } else {
        Color.LightGray
    }

    val offset = 10.dp
    val pointerModifier = when (corner) {
        Corner.TOP_LEFT -> Modifier.absoluteOffset(x = (-10).dp, y = (-10).dp)
        Corner.TOP_RIGHT -> Modifier.absoluteOffset(x = 10.dp, y = (-10).dp)
        Corner.BOTTOM_RIGHT -> Modifier.absoluteOffset(x = 10.dp, y = 10.dp)
        Corner.BOTTOM_LEFT -> Modifier.absoluteOffset(x = (-10).dp, y = 10.dp)
    }

    Box(modifier = modifier) {
        if (pointer) {
            Surface(
                modifier = pointerModifier
                    .width(offset)
                    .height(offset)
                    .clip(pointerShape)
                    .background(Color.Red)
                    .align(Alignment.Center),
                border = BorderStroke(1.dp, color = bordercolor),
                color = backgroundcolor,
            ) {}
        }
        Surface(
            modifier = Modifier
                .padding(bottom = 0.dp)
                .alpha(alpha)
                .clip(shape)
                .background(Color.Red),
            border = BorderStroke(1.dp, color = bordercolor),
            color = backgroundcolor,
            content = content,
        )
    }
}

enum class Corner {
    TOP_LEFT,
    TOP_RIGHT,
    BOTTOM_RIGHT,
    BOTTOM_LEFT,
}

/**
 * Creates a platform-independent triangle pointer [Shape] pointing from the specified corner.
 *
 * @param corner The target corner for the pointer.
 * @return A [Shape] representing the triangle pointer.
 */
@Composable
private fun trianglePointerShape(
    corner: Corner,
): Shape {
    return TrianglePointerShape(corner = corner)
}

private class TrianglePointerShape(val corner: Corner) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val trianglePath = Path().apply {
            val offset = size.width
            when (corner) {
                Corner.BOTTOM_LEFT -> {
                    moveTo(x = size.width, y = 0f)
                    lineTo(x = size.width - offset, y = 0f - offset)
                    lineTo(x = size.width, y = 0f - offset)
                }
                Corner.TOP_LEFT -> {
                    moveTo(x = size.width, y = size.height)
                    lineTo(x = size.width - offset, y = size.height + offset)
                    lineTo(x = size.width, y = size.height + offset)
                }
                Corner.TOP_RIGHT -> {
                    moveTo(x = 0f, y = size.height)
                    lineTo(x = 0f + offset, y = size.height + offset)
                    lineTo(x = 0f, y = size.height + offset)
                }
                Corner.BOTTOM_RIGHT -> {
                    moveTo(x = 0f, y = size.height)
                    lineTo(x = 0f + offset, y = size.height + offset)
                    lineTo(x = 0f, y = size.height + offset)
                }
            }
        }
        return Outline.Generic(path = trianglePath)
    }
}

/**
 * Creates a rounded corner [Shape] where one specific corner is sharp (0 rounding size).
 *
 * @param corner The corner to keep sharp (not rounded).
 * @param cornerRounding The rounding radius for the other three corners.
 * @return A [Shape] configuration representing the bubble container.
 */
@Composable
private fun bubbleShape(
    corner : Corner,
    cornerRounding : Dp = 8.dp
): Shape {
    val roundedCorners = RoundedCornerShape(cornerRounding)
    return when (corner){
        Corner.TOP_LEFT -> roundedCorners.copy(topStart = CornerSize(0))
        Corner.TOP_RIGHT -> roundedCorners.copy(topEnd = CornerSize(0))
        Corner.BOTTOM_RIGHT -> roundedCorners.copy(bottomEnd = CornerSize(0))
        Corner.BOTTOM_LEFT -> roundedCorners.copy(bottomStart = CornerSize(0))
    }
}
