package club.gepetto.composeutils.scaffold

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState


/**
 * Toggles the visibility state of the [SheetState] modal bottom sheet (hides if visible, shows otherwise).
 *
 * @param modalBottomSheetState The sheet state to toggle.
 */
@OptIn(ExperimentalMaterial3Api::class)
suspend fun GcFlipModalSheet (modalBottomSheetState: SheetState
) {
    if (modalBottomSheetState.isVisible) {
        modalBottomSheetState.hide()
    }
    else {
        modalBottomSheetState.show()
    }
}
