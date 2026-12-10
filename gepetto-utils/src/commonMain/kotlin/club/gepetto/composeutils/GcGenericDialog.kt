package club.gepetto.composeutils

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * A reusable alert dialog with a customizable title, message, and button action.
 *
 * @param message The main content message text to display in the dialog.
 * @param modifier The modifier to apply to the dialog's confirm button.
 * @param title The title text of the dialog.
 * @param buttonText The text label on the confirmation button.
 * @param onClick Callback invoked when the confirmation button is clicked.
 */
@Composable
fun GcGenericDialog (
    message: String,
    modifier: Modifier = Modifier,
    title: String = "",
    buttonText : String = "Ok",
    onClick: () -> Unit = {}
) {
    AlertDialog(
        title = { Text(text=title) },
        text = { Text(text=message) },
        confirmButton = {
            Button(
                enabled = true,
                colors = ButtonDefaults.buttonColors(containerColor = sysButtonBackgroundColor()),
                shape = MaterialTheme.shapes.small,
                modifier = modifier.padding(end = 16.dp),
                onClick = { onClick() }) {
                Text(
                    color = sysTextColor(),
                    text = buttonText
                )
            }
        },
        onDismissRequest = {  }
    )
}
