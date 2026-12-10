package club.gepetto.composeutils.navigation3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.layout.PaneAdaptedValue
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.sysBackgroundColor

/**
 * A three-pane screen component that manages and displays three distinct content panes.
 *
 * @param leftEntry The navigation entry for the left pane.
 * @param centerEntry The navigation entry for the center pane.
 * @param rightEntry The navigation entry for the right pane.
 * @param leftPercent The width percentage allocated to the left pane.
 * @param applyE2ePaddings Whether to apply edge-to-edge system paddings.
 * @param leftBackButton Whether to display a back button in the left pane.
 * @param centerBackButton Whether to display a back button in the center pane.
 * @param rightBackButton Whether to display a back button in the right pane.
 * @param leftType The layout/pane type of the left pane.
 * @param centerType The layout/pane type of the center pane.
 * @param rightType The layout/pane type of the right pane.
 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
internal fun <T: Any>ThreePaneScreen(
    leftEntry: NavEntry<T>,
    centerEntry: NavEntry<T>,
    rightEntry: NavEntry<T>,
    leftPercent: Float,
    applyE2ePaddings: Boolean,
    leftBackButton: Boolean,
    centerBackButton: Boolean,
    rightBackButton: Boolean,
    leftType: GcPaneType,
    centerType: GcPaneType,
    rightType: GcPaneType,
    ) {
    val boxModifier = if (applyE2ePaddings)
        Modifier.fillMaxSize().background(sysBackgroundColor()).displayCutoutPadding().statusBarsPadding().systemBarsPadding()
    else
        Modifier.fillMaxSize().background(sysBackgroundColor())

    BoxWithConstraints(boxModifier) {
        val width = this.maxWidth
        val scaffoldDirective = calculatePaneScaffoldDirective(currentWindowAdaptiveInfo())
        val navigator = rememberListDetailPaneScaffoldNavigator<T>(scaffoldDirective = scaffoldDirective)
        val isMultiPane = navigator.scaffoldValue.primary == PaneAdaptedValue.Expanded &&
                navigator.scaffoldValue.secondary == PaneAdaptedValue.Expanded
        val adaptiveScaffoldState = if (isMultiPane) GcAdaptiveScaffoldState.EXPANDED else GcAdaptiveScaffoldState.NOT_EXPANDED

        LaunchedEffect(Unit) { navigator.navigateTo(ListDetailPaneScaffoldRole.Extra) }

        ListDetailPaneScaffold(
            modifier = Modifier.padding(bottom = if (this.isLandscape()) 4.dp else 0.dp),
            directive = navigator.scaffoldDirective,
            value = navigator.scaffoldValue,
            listPane = {
                LocalVariables(
                    pane = 1,
                    position = if (isMultiPane) GcPanePosition.LEFT else GcPanePosition.NONE,
                    backButton = leftBackButton,
                    type = leftType,
                    adaptiveScaffoldState = adaptiveScaffoldState
                ) {
                    AnimatedPane(Modifier.preferredWidth(width * leftPercent)) { leftEntry.Content() }
                }
            },
            detailPane = {
                LocalVariables(
                    pane = if (isMultiPane) 2 else 1,
                    position = if (isMultiPane) GcPanePosition.CENTER else GcPanePosition.NONE,
                    backButton = centerBackButton || !isMultiPane,
                    type = centerType,
                    adaptiveScaffoldState= adaptiveScaffoldState
                ) {
                    AnimatedPane(Modifier.preferredWidth(width - width * leftPercent)) { centerEntry.Content() }
                }
            },
            extraPane = {
                LocalVariables(
                    pane = if (isMultiPane) 3 else 1,
                    position = if (isMultiPane) GcPanePosition.RIGHT else GcPanePosition.NONE,
                    backButton = rightBackButton || !isMultiPane,
                    type = rightType,
                    adaptiveScaffoldState = adaptiveScaffoldState
                ) {
                    AnimatedPane(Modifier.preferredWidth(width - width * leftPercent)) { rightEntry.Content() }
                }
            },
        )
    }
}