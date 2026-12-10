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
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import club.gepetto.composeutils.GcSlider
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.sysBackgroundColor

/**
 * A three-pane screen component with adjustable sliders to resize the panes.
 *
 * @param sliderMinPercent The minimum width percentage for adjustable panes.
 * @param sliderMaxPercent The maximum width percentage for adjustable panes.
 * @param leftEntry The navigation entry for the left pane.
 * @param centerEntry The navigation entry for the center pane.
 * @param rightEntry The navigation entry for the right pane.
 * @param leftPercent The default width percentage for the left pane.
 * @param centerPercent The default width percentage for the center pane.
 * @param rightPercent The default width percentage for the right pane.
 * @param applyE2ePaddings Whether to apply edge-to-edge system paddings.
 * @param leftBackButton Whether to display a back button in the left pane.
 * @param centerBackButton Whether to display a back button in the center pane.
 * @param rightBackButton Whether to display a back button in the right pane.
 * @param leftType The layout/pane type of the left pane.
 * @param centerType The layout/pane type of the center pane.
 * @param rightType The layout/pane type of the right pane.
 * @param iproc The intent processor handling slider state persistence.
 */
@Composable
internal fun <T: Any>ThreePaneAdjustableScreen(
    sliderMinPercent: Float,
    sliderMaxPercent: Float,
    leftEntry: NavEntry<T>,
    centerEntry: NavEntry<T>,
    rightEntry: NavEntry<T>,
    leftPercent: Float,
    centerPercent: Float,
    rightPercent: Float,
    applyE2ePaddings: Boolean,
    leftBackButton: Boolean,
    centerBackButton: Boolean,
    rightBackButton: Boolean,
    leftType: GcPaneType,
    centerType: GcPaneType,
    rightType: GcPaneType,
    iproc: SceneStrategyIntentProcessor,
) {
    val state by iproc.collectState(SceneStrategyState.Saved())

    val boxModifier = if (applyE2ePaddings)
        Modifier.fillMaxSize().background(sysBackgroundColor()).displayCutoutPadding().statusBarsPadding().systemBarsPadding()
    else
        Modifier.fillMaxSize().background(sysBackgroundColor())

    BoxWithConstraints(modifier = boxModifier) {
        val widthScreen = this.maxWidth
        val sliderMinPos = widthScreen * sliderMinPercent
        val sliderMaxPos = widthScreen * sliderMaxPercent

        val savedState = if (state is SceneStrategyState.Saved) state as SceneStrategyState.Saved else SceneStrategyState.Saved()
        val initialLeftWidth = if (savedState.leftSliderPos > 0.dp) savedState.leftSliderPos else widthScreen * leftPercent
        val initialRightWidth = if (savedState.rightSliderPos > 0.dp) savedState.rightSliderPos else widthScreen * rightPercent

        var leftWidth by remember { mutableStateOf(initialLeftWidth) }
        var rightWidth by remember { mutableStateOf(initialRightWidth) }

        var leftDraggingOffset by remember { mutableStateOf(Offset.Zero) }
        var leftDragging by remember { mutableStateOf(false) }
        var rightDraggingOffset by remember { mutableStateOf(Offset.Zero) }
        var rightDragging by remember { mutableStateOf(false) }

        iproc.onIntentCommand(SceneStrategyIntent.SaveSliders(leftSliderPos = leftWidth, rightSliderPos = rightWidth), savedState)

        Row(modifier = Modifier.padding(bottom = if (this.isLandscape()) 4.dp else 0.dp).fillMaxSize()) {
            LocalVariables(1, GcPanePosition.LEFT,  leftBackButton, leftType) {
                Column(modifier = Modifier.width(leftWidth)) { leftEntry.Content() }
            }

            GcSlider(
                Modifier.pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        leftDragging = dragAmount != leftDraggingOffset
                        leftDraggingOffset = dragAmount
                        leftWidth =
                            (leftWidth + dragAmount.x.toDp()).coerceIn(sliderMinPos, sliderMaxPos)
                    }
                },
                selected = leftDragging
            )

            LocalVariables(2, GcPanePosition.CENTER, centerBackButton, centerType) {
                Column(modifier = Modifier.weight(centerPercent)) { centerEntry.Content() }
            }

            GcSlider(
                Modifier.pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        rightDragging = dragAmount != rightDraggingOffset
                        rightDraggingOffset = dragAmount
                        rightWidth =
                            (rightWidth - dragAmount.x.toDp()).coerceIn(sliderMinPos, sliderMaxPos)
                    }
                },
                selected = rightDragging
            )

            LocalVariables(3, GcPanePosition.RIGHT, rightBackButton, rightType) {
                Column(modifier = Modifier.width(rightWidth)) {
                    rightEntry.Content()
                }
            }
        }
    }
}

