package club.gepetto.composeutils.navigation3

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.window.core.layout.WindowWidthSizeClass
import androidx.window.core.layout.WindowHeightSizeClass

/**
 * Removes elements from the list up to but excluding the specified [key], then adds [newKey].
 *
 * @param key The key to look for as the stop boundary (not removed).
 * @param newKey The new key to be added to the list.
 */
fun <T : NavKey> MutableList<T>.removeUpToExclusiveAndAdd(key: T, newKey: T) {
    this.removeUpToExclusive(key)
    this.add(newKey)
}

/**
 * Removes elements from the list up to and including the specified [key], then adds [newKey].
 *
 * @param key The key to look for as the stop boundary (removed).
 * @param newKey The new key to be added to the list.
 */
fun <T : NavKey> MutableList<T>.removeUpToInclusiveAndAdd(key: T, newKey: T) {
    this.removeUpToInclusive(key)
    this.add(newKey)
}

/**
 * Removes elements from the list up to but excluding the specified [key].
 *
 * @param key The key to look for as the stop boundary.
 */
fun <T : NavKey> MutableList<T>.removeUpToExclusive(key: T) {
    while (this.last() != key) this.removeLastOrNull()
}

/**
 * Removes elements from the list up to and including the specified [key].
 *
 * @param key The key to look for as the stop boundary.
 */
fun <T : NavKey> MutableList<T>.removeUpToInclusive(key: T) {
    this.removeUpToExclusive(key)
    this.removeLastOrNull()
}

/**
 * Removes elements from the list up to and including the specified [key] taking into account adaptive panes.
 *
 * @param key The key to look for as the stop boundary.
 * @param adaptiveInfo The current adaptive layout information.
 */
fun <T : NavKey> MutableList<T>.removeUpToInclusivePanes(key: T, adaptiveInfo: GcAdaptiveInfo) {
    this.removeUpToExclusive(key)
    if (adaptiveInfo.type == GcPaneType.DETAIL && adaptiveInfo.pane == 2)
        this.removeLastOrNull()
    else
    if (adaptiveInfo.type != GcPaneType.DETAIL)
        this.removeLastOrNull()
    var numberRemovals = if (adaptiveInfo.type == GcPaneType.EXTRA && adaptiveInfo.pane == 3) 2 else 0
    while (numberRemovals-- > 0) this.removeLastOrNull()
}


/**
 * A helper composable that provides [GcAdaptiveInfo] local configuration to its [content].
 *
 * @param pane The current pane index.
 * @param position The position of the pane.
 * @param backButton Whether the back button should be visible in the pane.
 * @param type The type of the pane.
 * @param adaptiveScaffoldState The state of the adaptive scaffold.
 * @param stackPosition The position of the pane in the stack.
 * @param content The child content to be wrapped.
 */
@Composable
internal fun LocalVariables(
    pane: Int = 1,
    position: GcPanePosition = GcPanePosition.NONE,
    backButton: Boolean = true,
    type: GcPaneType = GcPaneType.NONE,
    adaptiveScaffoldState: GcAdaptiveScaffoldState = GcAdaptiveScaffoldState.NONE,
    stackPosition: Int = 0,
    content : (@Composable () -> Unit)
) {
    val gcAdaptiveInfo = GcAdaptiveInfo(
        pane = pane,
        panePosition = position,
        backButtonVisibility = backButton,
        type = type,
        adaptiveScaffoldState = adaptiveScaffoldState,
        stackPosition = stackPosition
    )
    CompositionLocalProvider(LocalGcAdaptiveInfo provides gcAdaptiveInfo) {
        content()
    }
}

/**
 * Checks if the current device is a large screen device.
 *
 * @param isLarge A callback triggered with the evaluation result.
 * @return True if the device is a large screen device, false otherwise.
 */
@Composable
fun isLargeScreenDevice(isLarge: (Boolean) -> Unit = {}) : Boolean {
    val result = remember { mutableStateOf(false) }
    BoxWithConstraints {
        result.value = this.maxWidth >= 800.dp && this.maxHeight >= 1250.dp ||this.maxWidth >= 1250.dp && this.maxHeight >= 800.dp
        isLarge(result.value)
    }
    return result.value
}

/**
 * Checks if the current device is not a small screen device.
 *
 * @param isNotSmall A callback triggered with the evaluation result.
 * @return True if the device is not a small screen device, false otherwise.
 */
@Composable
fun isNotSmallScreenDevice(isNotSmall: (Boolean) -> Unit = {}) : Boolean {
    val result = remember { mutableStateOf(false) }
    BoxWithConstraints {
        result.value = this.maxHeight >= 800.dp && this.maxWidth >= 400.dp
        isNotSmall(result.value)
    }
    return result.value
}

/**
 * Checks if the current window size class is expanded.
 *
 * @return True if either the width or height size class is expanded, false otherwise.
 */
@Composable
fun isExpandedScreenDevice() : Boolean {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    return  windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED ||
            windowSizeClass.windowHeightSizeClass == WindowHeightSizeClass.EXPANDED
}

/**
 * Checks if the current window size class is medium.
 *
 * @return True if either the width or height size class is medium, false otherwise.
 */
@Composable
fun isMediumScreenDevice() : Boolean {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    return  windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM ||
            windowSizeClass.windowHeightSizeClass == WindowHeightSizeClass.MEDIUM
}
