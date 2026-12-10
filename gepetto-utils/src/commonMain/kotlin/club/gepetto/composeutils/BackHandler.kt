package club.gepetto.composeutils

import androidx.compose.runtime.Composable

/**
 * A composable that intercepts back press gestures and calls [onBack] when [enabled].
 *
 * @param enabled Whether this back handler is enabled and should intercept the back gesture.
 * @param onBack Callback triggered when the back gesture is performed.
 */
@Composable
expect fun BackHandler(enabled: Boolean = true, onBack: () -> Unit)
