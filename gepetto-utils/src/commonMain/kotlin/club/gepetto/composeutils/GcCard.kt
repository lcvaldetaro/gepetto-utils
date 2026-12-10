package club.gepetto.composeutils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.dp

/**
 * A custom Card composable wrapper that automatically fits the max height among sibling cards 
 * when synchronized using a shared [maxHeight] state.
 *
 * @param modifier The modifier to be applied to the card layout.
 * @param maxHeight An optional shared mutable state to track and synchronize the maximum height among cards.
 * @param content The composable content lambda, which receives a modifier to be applied to its root layout.
 */
@Composable
fun GcCard(
    modifier: Modifier = Modifier,
    maxHeight: MutableState<Int>? = null,
    content: @Composable (modifier: Modifier) -> Unit,
) {
    val rowHeight = remember { mutableStateOf(0) }

    var cardModifier = modifier
        .padding(horizontal = 4.dp, vertical = 4.dp)
        .onSizeChanged {
            if (maxHeight != null) {
                if (it.height > maxHeight.value)
                    maxHeight.value = it.height
            }
        }
        .fillMaxWidth()
        .background(sysBackgroundColor())

    if (maxHeight != null) {
        if (maxHeight.value > 0 && rowHeight.value > 0) {
            maxHeight.value
            cardModifier = cardModifier.height(pixelsToDp(pixels = maxHeight.value))
        }
    }

    Card(
        modifier = cardModifier,
        colors = CardDefaults.cardColors(containerColor = sysBackgroundColor()),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(corner = CornerSize(8.dp))
    ) {
        val rowModifier = Modifier
            .onSizeChanged {
                if (maxHeight != null) {
                    rowHeight.value = it.height
                    if (rowHeight.value > maxHeight.value)
                        maxHeight.value = rowHeight.value
                }
            }

        content(rowModifier)
    }
}
