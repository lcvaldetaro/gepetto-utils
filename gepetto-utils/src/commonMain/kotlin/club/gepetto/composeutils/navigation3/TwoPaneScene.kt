package club.gepetto.composeutils.navigation3

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene

/**
 * A [Scene] that displays a list and a detail [NavEntry] side-by-side in a 50/50 split.
 *
 */
internal class TwoPaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val leftEntry: NavEntry<T>,
    val rightEntry: NavEntry<T>? = null,
    val resizeable : Boolean = false,
    val sliderMinPercent: Float,
    val sliderMaxPercent: Float,
    val leftPercent: Float,
    val applyE2ePaddings: Boolean = false,
    val leftBackButton: Boolean = true,
    val rightBackButton: Boolean = false,
    val leftMinWidth: Dp = 0.dp,
    val rightMinWidth: Dp = 0.dp,
    val leftType: GcPaneType = GcPaneType.LIST,
    val rightType: GcPaneType = GcPaneType.DETAIL,
    val iproc: SceneStrategyIntentProcessor,
    val placeholder: ( @Composable () -> Unit) = {}
) : Scene<T> {
    override val entries: List<NavEntry<T>> = if (rightEntry != null) listOf(leftEntry, rightEntry) else listOf(leftEntry)
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override val content: @Composable (() -> Unit) = {
        if (resizeable) {
            TwoPaneAdjustableScreen(
                leftEntry = leftEntry,
                rightEntry = rightEntry,
                sliderMinPercent = sliderMinPercent,
                sliderMaxPercent = sliderMaxPercent,
                applyE2ePaddings = applyE2ePaddings,
                leftPercent = leftPercent,
                leftBackButton = leftBackButton,
                rightBackButton = rightBackButton,
                leftMinWidth = leftMinWidth,
                rightMinWidth = rightMinWidth,
                iproc = iproc,
                placeholder = placeholder,
                leftType = leftType,
                rightType = rightType,
            )
        } else {
            TwoPaneScreen(
                leftEntry = leftEntry,
                rightEntry = rightEntry,
                leftPercent = leftPercent,
                applyE2ePaddings = applyE2ePaddings,
                leftBackButton = leftBackButton,
                rightBackButton = rightBackButton,
                placeholder = placeholder,
                leftType = leftType,
                rightType = rightType,
            )
        }
    }
}
