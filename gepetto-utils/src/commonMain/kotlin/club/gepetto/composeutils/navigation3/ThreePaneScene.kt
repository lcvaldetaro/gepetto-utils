package club.gepetto.composeutils.navigation3

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene

/**
 * A [Scene] that displays a list, a detail and an Extra [NavEntry] side-by-side split 30/35/35.
 *
 */
internal class ThreePaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val resizeable : Boolean,
    val sliderMinPercent: Float,
    val sliderMaxPercent: Float,
    val leftEntry: NavEntry<T>,
    val centerEntry: NavEntry<T>,
    val rightEntry: NavEntry<T>,
    val leftPercent: Float,
    val centerPercent: Float,
    val rightPercent: Float,
    val applyE2ePaddings: Boolean = false,
    val leftBackButton: Boolean = true,
    val centerBackButton: Boolean = false,
    val rightBackButton: Boolean = false,
    val leftType: GcPaneType = GcPaneType.LIST,
    val centerType: GcPaneType = GcPaneType.DETAIL,
    val rightType: GcPaneType = GcPaneType.EXTRA,
    val iproc: SceneStrategyIntentProcessor,
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOf(leftEntry, centerEntry, rightEntry)
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override val content: @Composable (() -> Unit) = {
        if (resizeable) {
            ThreePaneAdjustableScreen(
                sliderMinPercent = sliderMinPercent,
                sliderMaxPercent = sliderMaxPercent,
                leftEntry = leftEntry,
                centerEntry = centerEntry,
                rightEntry = rightEntry,
                leftPercent = leftPercent,
                centerPercent = centerPercent,
                rightPercent = rightPercent,
                applyE2ePaddings = applyE2ePaddings,
                leftBackButton = leftBackButton,
                centerBackButton = centerBackButton,
                rightBackButton = rightBackButton,
                leftType = leftType,
                centerType = centerType,
                rightType = rightType,
                iproc = iproc
            )
        } else {
            ThreePaneScreen(
                leftEntry = leftEntry,
                centerEntry = centerEntry,
                rightEntry = rightEntry,
                leftPercent = leftPercent,
                applyE2ePaddings = applyE2ePaddings,
                leftBackButton = leftBackButton,
                centerBackButton = centerBackButton,
                rightBackButton = rightBackButton,
                leftType = leftType,
                centerType = centerType,
                rightType = rightType,
            )
        }
    }
}

