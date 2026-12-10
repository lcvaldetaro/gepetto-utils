package club.gepetto.composeutils.navigation3

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import club.gepetto.composeutils.GcSlider
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.sysBackgroundColor

/**
 * A two-pane screen component with an adjustable slider to resize the panes.
 *
 * @param leftEntry The navigation entry for the left pane.
 * @param rightEntry The navigation entry for the right pane.
 * @param sliderMinPercent The minimum width percentage for the left pane.
 * @param sliderMaxPercent The maximum width percentage for the left pane.
 * @param leftPercent The default width percentage for the left pane.
 * @param applyE2ePaddings Whether to apply edge-to-edge system paddings.
 * @param leftBackButton Whether to display a back button in the left pane.
 * @param rightBackButton Whether to display a back button in the right pane.
 * @param leftMinWidth The minimum width constraint for the left pane.
 * @param rightMinWidth The minimum width constraint for the right pane.
 * @param leftType The layout/pane type of the left pane.
 * @param rightType The layout/pane type of the right pane.
 * @param iproc The intent processor handling slider state persistence.
 * @param placeholder Composable content to display in the right pane when rightEntry is null.
 */
@Composable
internal fun <T: Any>TwoPaneAdjustableScreen(
    leftEntry: NavEntry<T>,
    rightEntry: NavEntry<T>?,
    sliderMinPercent: Float,
    sliderMaxPercent: Float,
    leftPercent: Float,
    applyE2ePaddings: Boolean,
    leftBackButton: Boolean,
    rightBackButton: Boolean,
    leftMinWidth: Dp,
    rightMinWidth: Dp,
    leftType: GcPaneType,
    rightType: GcPaneType,
    iproc: SceneStrategyIntentProcessor,
    placeholder: ( @Composable () -> Unit)
) {
    val state by iproc.collectState(SceneStrategyState.Saved())
    val boxModifier = if (applyE2ePaddings)
        Modifier.fillMaxSize().background(sysBackgroundColor()).displayCutoutPadding().statusBarsPadding().systemBarsPadding()
    else
        Modifier.fillMaxSize().background(sysBackgroundColor())

    BoxWithConstraints(modifier = boxModifier) {
        val screenWidth = this.maxWidth
        val sliderMinPos = screenWidth * sliderMinPercent
        val sliderMaxPos = screenWidth * sliderMaxPercent
        val savedState = if (state is SceneStrategyState.Saved) state as SceneStrategyState.Saved else SceneStrategyState.Saved()
        val initialLeftWidth = if (savedState.leftSliderPos > 0.dp) savedState.leftSliderPos else screenWidth * leftPercent
        var leftWidth by remember { mutableStateOf(initialLeftWidth) }
        var draggingOffset by remember { mutableStateOf(Offset.Zero) }
        var dragging by remember { mutableStateOf(false) }

        iproc.onIntentCommand(SceneStrategyIntent.SaveSliders(leftSliderPos = leftWidth), savedState)

        Row(modifier = Modifier.padding(bottom = if (this.isLandscape()) 4.dp else 0.dp).fillMaxSize()) {
            LocalVariables(1, GcPanePosition.LEFT,  leftBackButton, leftType) {
                val width = if (leftMinWidth == 0.dp) leftWidth else if (leftWidth < leftMinWidth) leftMinWidth else leftWidth
                Column(modifier = Modifier.width(width)) {
                    leftEntry.Content()
                }
            }

            GcSlider(
                Modifier.pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        dragging = dragAmount != draggingOffset
                        draggingOffset = dragAmount
                        leftWidth =
                            (leftWidth + dragAmount.x.toDp()).coerceIn(sliderMinPos, sliderMaxPos)
                    }
                },
                selected = dragging
            )

            LocalVariables(2, GcPanePosition.RIGHT, rightBackButton, rightType) {
                val rightWidth = screenWidth - leftWidth
                val width = if (rightMinWidth == 0.dp) rightWidth else if (rightWidth < rightMinWidth) rightMinWidth else rightWidth
                Column(modifier = Modifier.width(width)) {
                    if (rightEntry != null)
                        rightEntry.Content()
                    else
                        placeholder()
                }
            }
        }
    }
}
