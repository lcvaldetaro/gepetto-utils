package club.gepetto.composeutils.navigation3

import club.gepetto.composeutils.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor
import androidx.compose.foundation.clickable
import club.gepetto.composeutils.isDark

/**
 * A [Scene] that displays a list and a detail [NavEntry] side-by-side in a 50/50 split.
 *
 */
internal class DialogPaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val onBack: () -> Unit,
    val bottomEntry: NavEntry<T>,
    val dialogEntry: NavEntry<T>,
    val applyE2ePaddings: Boolean = false,
    val dialogBackButton: Boolean = true,
    val scrim: Boolean = true,
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOf(bottomEntry, dialogEntry)
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override val content: @Composable (() -> Unit) = {

        val boxModifier = if (applyE2ePaddings)
            Modifier.fillMaxSize().background(sysBackgroundColor()).displayCutoutPadding().statusBarsPadding().systemBarsPadding()
        else
            Modifier.fillMaxSize().background(sysBackgroundColor())

        val interactionSource = androidx.compose.runtime.remember { androidx.compose.foundation.interaction.MutableInteractionSource() }

        BackHandler { onBack() }

        Box(boxModifier, contentAlignment = Alignment.Center) {
            LocalVariables(1, GcPanePosition.NONE, dialogBackButton, GcPaneType.NONE) {
                bottomEntry.Content()
            }

            val baseScrimColor = club.gepetto.composeutils.sysScrimColor()
            Box(
                Modifier
                    .fillMaxSize()
                    .let {
                        if (scrim) {
                            val alpha = baseScrimColor.alpha * (if (isDark()) 0.5f else 1f)
                            it.background(baseScrimColor.copy(alpha = alpha))
                        } else it
                    }
                    .clickable(interactionSource = interactionSource, indication = null) { onBack() },
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().padding(top = 64.dp, bottom = 64.dp),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Surface(
                        modifier = Modifier
                            .padding(horizontal = 24.dp)
                            .border(width = 1.dp, color = sysForegroundColor(), shape = AlertDialogDefaults.shape)
                            .clickable(interactionSource = interactionSource, indication = null) { /* intercept clicks inside dialog */ },
                        shape = AlertDialogDefaults.shape,
                        color = sysBackgroundColor(),
                        contentColor = sysForegroundColor(),
                        tonalElevation = 4.dp
                    ) {
                        Box(modifier = Modifier.padding(24.dp)) {
                            LocalVariables(2, GcPanePosition.NONE, dialogBackButton, GcPaneType.DIALOG) {
                                Column {
                                    dialogEntry.Content()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
