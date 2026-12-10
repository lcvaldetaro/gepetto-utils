package club.gepetto.composeutils

import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Determines if the current orientation is landscape (width > height) and the width is greater than 400.dp.
 *
 * @return True if in landscape orientation, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isLandscape() = if (this.maxWidth > 400.dp) this.maxWidth > this.maxHeight else false

/**
 * Determines if the current orientation is portrait (width < height).
 *
 * @return True if in portrait orientation, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isPortrait() = this.maxWidth < this.maxHeight

/**
 * Determines if the layout is approximately square based on width/height aspect ratio.
 *
 * @return True if the layout is nearly square, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isSquare() = this.maxWidth / this.maxHeight > 0.95 || this.maxHeight / this.maxWidth > 0.95

/**
 * Determines if the layout is either in landscape orientation or is approximately square.
 *
 * @return True if landscape or square, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isLandscapeOrSquare() = this.isLandscape() || this.isSquare()

/**
 * Determines if either the maximum height or maximum width is greater than 1000.dp.
 *
 * @return True if the device size is large, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isLarge() = this.maxHeight > 1000.dp || this.maxWidth > 1000.dp

/**
 * Determines if the layout is compact, based on orientation-specific thresholds under 750.dp.
 *
 * @return True if the layout is compact, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isCompact() = (this.maxHeight < 750.dp && this.isPortrait()) || (this.maxWidth < 750.dp && this.isLandscape())

/**
 * Determines if the layout is neither large nor compact.
 *
 * @return True if the layout size is medium, false otherwise.
 */
@Composable
fun BoxWithConstraintsScope.isMedium() = !this.isLarge() && !this.isCompact()

/**
 * Calculates a scaling factor ratio relative to a baseline size for larger devices.
 *
 * @param baseLine The baseline threshold height or width.
 * @return The scale ratio as a Float.
 */
@Composable
fun BoxWithConstraintsScope.scaleRatio(baseLine: Dp = BIGGER_DEVICE_TRIGGER_HEIGHT) =
    if (isLandscape()) {
        if (maxWidth > baseLine) maxWidth / baseLine else 1f
    }
    else {
        if (maxHeight >baseLine) maxHeight / baseLine else 1f
    }

internal val BIGGER_DEVICE_TRIGGER_HEIGHT = 750.dp