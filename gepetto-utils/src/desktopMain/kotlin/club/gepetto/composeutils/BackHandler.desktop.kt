package club.gepetto.composeutils

import androidx.compose.runtime.Composable

/**
 * A Composable that handles system back navigation events. This is a no-op on desktop.
 *
 * @param enabled Whether back handling is enabled.
 * @param onBack Callback function invoked when the back action is triggered.
 */
@Composable
actual fun BackHandler(enabled: Boolean, onBack: () -> Unit) {
    // No-op on Desktop
}
