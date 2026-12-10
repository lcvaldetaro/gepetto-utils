package club.gepetto.composeutils.navigation3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.sysBackgroundColor

/**
 * A [Scene] that displays a list and a detail [NavEntry] side-by-side in a 50/50 split.
 *
 */
internal class FlipPaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val firstEntry: NavEntry<T>,
    val secondEntry: NavEntry<T>,
    val bottomPercent: Float,
    val rightPercent: Float,
    val applyE2ePaddings: Boolean = false,
    val leftBackButton: Boolean = true,
    val rightBackButton: Boolean = false,
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOf(firstEntry, secondEntry)
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override val content: @Composable (() -> Unit) = {

        val boxModifier = if (applyE2ePaddings)
            Modifier.fillMaxSize().background(sysBackgroundColor()).displayCutoutPadding().statusBarsPadding().systemBarsPadding()
        else
            Modifier.fillMaxSize().background(sysBackgroundColor())

        BoxWithConstraints(boxModifier) {
            val landscape = this.isLandscape()

            if (landscape) {
                Row(Modifier.fillMaxSize()) {
                    LocalVariables(1, GcPanePosition.LEFT,  leftBackButton, GcPaneType.NONE) {
                        Column(Modifier.weight(1f - rightPercent)) {
                            firstEntry.Content()
                        }
                    }
                    LocalVariables(2, GcPanePosition.RIGHT, rightBackButton, GcPaneType.FLIP) {
                        Column(Modifier.weight(rightPercent)) {
                            secondEntry.Content()
                        }
                    }
                }
            }
            else {
                Column(Modifier.fillMaxSize()) {
                    LocalVariables(2, GcPanePosition.UP, leftBackButton, GcPaneType.NONE) {
                        Row(Modifier.weight(1f - bottomPercent)) {
                            firstEntry.Content()
                        }
                    }
                    LocalVariables(2, GcPanePosition.DOWN, rightBackButton, GcPaneType.FLIP) {
                        Row(Modifier.weight(bottomPercent)) {
                            secondEntry.Content()
                        }
                    }
                }
            }
        }
    }
}
