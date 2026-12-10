package club.gepetto.composeutils

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DividerDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

/**
 * A custom slider bar composable that visualizes touch states (press/release) 
 * and displays a dotted divider line inside.
 *
 * @param modifier The modifier to be applied to the slider box.
 * @param selected Whether the slider is pre-selected or highlighted.
 */
@Composable
fun GcSlider(modifier: Modifier = Modifier.Companion, selected: Boolean = false) {
    var beingTouched by remember { mutableStateOf(selected) }
    val backgroundColor =  if (beingTouched || selected) { if (isDark()) Color.DarkGray else Color.LightGray } else Color.Transparent
    val borderColor = if (beingTouched || selected) backgroundColor else sysBorderColor()
    val thickNess = if (beingTouched || selected) 3.dp else DividerDefaults.Thickness
    val borderStroke = BorderStroke(thickNess, color = borderColor)
    val shape = RoundedCornerShape(4.dp)

    Box(
        modifier
        .fillMaxHeight()
        .width(8.dp)
        .pointerInput(Unit) {
            awaitPointerEventScope {
                while (true) {
                    awaitFirstDown()
                    beingTouched = true
                    waitForUpOrCancellation()
                    beingTouched = false
                }
            }
        }
        .clip(shape)
        .border(borderStroke, shape)
        .background(backgroundColor)
    ) {
        GcDottedLineDivider(
            Modifier.align(Alignment.BottomCenter),
            thickness = thickNess
        )
    }
}