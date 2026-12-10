package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalWindowInfo

/**
 * Checks if the system window orientation is landscape.
 *
 * @return True if the window width is greater than its height, false otherwise.
 */
@Composable
fun isSystemInLandscape() : Boolean {
    val size = LocalWindowInfo.current.containerSize
    return size.width > size.height
}

/**
 * Checks if the system is currently configured in tablet mode.
 *
 * @return True if tablet mode is enabled, false otherwise.
 */
fun isSystemAtablet() = tabletMode

private var tabletMode = false
/**
 * Configures the system tablet mode status.
 *
 * @param mode True to enable tablet mode, false to disable.
 */
fun setTabletMode(mode: Boolean = true) {
    tabletMode = mode
}

/**
 * Checks if the system is currently configured in compact mode.
 *
 * @return True if compact mode is enabled, false otherwise.
 */
fun isSystemCompact() = compactMode
private var compactMode = false
/**
 * Configures the system compact mode status.
 *
 * @param mode True to enable compact mode, false to disable.
 */
fun setCompactMode(mode: Boolean = true) {
    compactMode = mode
}

/**
 * Checks if the system is currently in medium layout configuration (neither compact nor tablet).
 *
 * @return True if the layout is medium, false otherwise.
 */
fun isSystemMedium() = !compactMode && !tabletMode
