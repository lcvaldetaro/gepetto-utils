package club.gepetto.composeutils

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.Layout

/**
 * A layout container that rotates its content by 90 degrees (either clockwise or counter-clockwise)
 * to display portrait content inside a landscape layout.
 *
 * @param modifier The modifier to apply to the layout.
 * @param clockwise Whether the rotation is clockwise (90 degrees) or counter-clockwise (-90 degrees).
 * @param content The child content to be drawn and rotated.
 */
@Composable
fun GcPortraitInLandscape(
    modifier: Modifier = Modifier,
    clockwise: Boolean = true,
    content: @Composable () -> Unit
) {
    Layout(
        content = {
            Box(
                modifier = Modifier.graphicsLayer {
                    rotationZ = if (clockwise) 90f else -90f
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin(0f, 0f)
                },
                contentAlignment = Alignment.Center
            ) {
                content()
            }
        },
        modifier = modifier
    ) { measurables, constraints ->
        val portraitConstraints = constraints.copy(
            minWidth = constraints.minHeight,
            maxWidth = constraints.maxHeight,
            minHeight = constraints.minWidth,
            maxHeight = constraints.maxWidth,
        )

        val placeable = measurables.first().measure(portraitConstraints)

        layout(width = placeable.height, height = placeable.width) {
            if (clockwise) {
                placeable.place(x = placeable.height, y = 0)
            } else {
                placeable.place(x = 0, y = placeable.width)
            }
        }
    }
}
