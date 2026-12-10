package club.gepetto.composeutils.editor

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import club.gepetto.composeutils.models.GcNotes

/**
 * A file editor composable that restores a [GcNotes] object from disk (or uses the supplied notes object),
 * runs the note editor interface, and saves edits back to the file storage before exiting.
 *
 * @param filename The name of the file to read and save.
 * @param onExit Callback invoked with the final text content when exiting the editor.
 * @param modifier The modifier to apply to the layout.
 * @param folder The parent folder path where the file is stored.
 * @param notes The pre-loaded notes object, or null to load from [folder]/[filename].
 */
@Composable
fun GcFileEditor(
    filename: String,
    onExit: (String) -> Unit,
    modifier: Modifier = Modifier,
    folder: String = "./",
    notes: GcNotes? = null
) {
    val gcNotesRead = if (notes != null) notes else GcNotes.restore(folder, filename)

    GcNotesEditor(
        title = gcNotesRead.title,
        text = gcNotesRead.text,
        onSave = { newText ->
            val newGcNotes = GcNotes(gcNotesRead.title, newText)
            newGcNotes.save(folder, filename)
            onExit(newText)
        },
        onCancel = { onExit(gcNotesRead.text) },
        modifier = modifier
    )
}

