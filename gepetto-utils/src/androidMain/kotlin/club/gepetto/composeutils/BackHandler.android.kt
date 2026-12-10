package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.activity.compose.BackHandler as ActualBackHandler

/**
 * A Composable function that intercepts system back button presses.
 *
 * @param enabled whether the back handler is enabled
 * @param onBack callback triggered when the back button is pressed
 */
@Composable
actual fun BackHandler(enabled: Boolean, onBack: () -> Unit) {
    ActualBackHandler(enabled, onBack)
}
