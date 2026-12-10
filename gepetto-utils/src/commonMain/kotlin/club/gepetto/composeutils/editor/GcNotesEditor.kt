package club.gepetto.composeutils.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.isDark
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor

/**
 * A simple full-screen notes editor composable showing a title, a text field to edit content, and a row of action buttons (Cancel/Undo/File).
 *
 * @param title The title text of the notes editor.
 * @param text The initial text content of the note.
 * @param onSave Callback invoked with the updated text content when saving (clicking File).
 * @param modifier The modifier to apply to the editor layout scaffold.
 * @param onCancel Callback invoked when the user cancels editing.
 */
@Composable
fun GcNotesEditor(
    title: String,
    text: String,
    onSave: (String) -> Unit,
    modifier: Modifier = Modifier,
    onCancel: () -> Unit = {},
) {
    val currentText = remember { mutableStateOf(text) }
    val backColor = sysBackgroundColor()
    val foreColor = sysForegroundColor()
    val titleColor = sysForegroundColor()

    val colors = if (isDark())
        TextFieldDefaults.colors(
            focusedContainerColor = backColor,
            unfocusedContainerColor = backColor,
            focusedTextColor = foreColor,
            unfocusedTextColor = foreColor,
        )
    else
        TextFieldDefaults.colors()

    Scaffold(
        modifier = modifier,
        topBar = @Composable {
            Column (Modifier.fillMaxWidth()){
                Text(
                    text = title,
                    fontSize = 24.sp,
                    color = titleColor,
                    modifier = Modifier
                        .padding(4.dp)
                        .align(Alignment.CenterHorizontally)
                )
            }
        },
        bottomBar = {
            ButtonRow(
                modifier = Modifier.fillMaxWidth(),
                undoClicked = { currentText.value = text },
                cancelClicked = onCancel,
                fileClicked = { onSave(currentText.value) }
            )
        }
    ) {
        Box(Modifier
            .fillMaxSize()
            .background(backColor)
        ) {
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxWidth()
            ) {
                TextField(
                    value = currentText.value,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .fillMaxWidth(),
                    colors = colors,
                    onValueChange = { currentText.value = it }
                )
            }
        }
    }
}

/**
 * Bottom action button row containing Cancel, Undo, and Save (File) actions.
 *
 * @param fileClicked Callback when the File button is clicked.
 * @param undoClicked Callback when the Undo button is clicked.
 * @param cancelClicked Callback when the Cancel button is clicked.
 * @param modifier The modifier to apply to the row layout.
 */
@Composable
private fun ButtonRow(
    fileClicked: () -> Unit,
    undoClicked: () -> Unit,
    cancelClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row (modifier.fillMaxWidth()) {
        Button(
            onClick = cancelClicked,
            modifier = Modifier.weight(1f).padding(8.dp)
        ) { Text("Cancel") }
        Button(
            onClick = undoClicked,
            modifier = Modifier.weight(1f).padding(8.dp)
        ) { Text("Undo") }
        Button(
            onClick = fileClicked,
            modifier = Modifier.weight(1f).padding(8.dp)
        ) { Text("File") }
    }
}