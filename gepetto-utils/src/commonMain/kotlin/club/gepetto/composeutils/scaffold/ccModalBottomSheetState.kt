package club.gepetto.composeutils.scaffold

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable

/**
 * Creates and remembers a [SheetState] for a modal bottom sheet.
 *
 * @return A remembered [SheetState] instance.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun gcModalBottomSheetState(
) : SheetState {
    return rememberModalBottomSheetState()
}

