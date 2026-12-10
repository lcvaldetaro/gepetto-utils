package club.gepetto.composeutils

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * A filter chip button that visually indicates its selection state and handles click actions.
 *
 * @param label The text label of the filter option.
 * @param selection The currently selected filter option value.
 * @param modifier The modifier to be applied to the button layout.
 * @param onClick Callback invoked with the label when the button is clicked.
 */
@Composable
fun GcFilterButton(
    label: String,
    selection: String,
    modifier: Modifier = Modifier,
    onClick: (String) -> Unit
) {
    val selected = selection == label

    val backgroundColor = if (isSystemInDarkTheme()) {
        if (selected) Color.Blue else Color.DarkGray
    } else {
        if (selected) Color.Blue else Color.LightGray
    }

    val textColor = if (isSystemInDarkTheme()) {
        if (selected) Color.White else Color.Cyan
    } else {
        if (selected) Color.White else Color.Black
    }

    Card (
        shape = RoundedCornerShape(corner = CornerSize(16.dp)),
        modifier = modifier.clickable { onClick(label) }.background(sysBackgroundColor())
    ) {
        Text(
            modifier = Modifier
                .background(color = backgroundColor)
                .clickable { onClick(label) }
                .padding(horizontal = 10.dp, vertical = 4.dp),
            text = label,
            color = textColor,
            fontSize = 16.sp
        )
    }
}