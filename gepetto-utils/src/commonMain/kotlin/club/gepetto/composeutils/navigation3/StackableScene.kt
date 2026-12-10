package club.gepetto.composeutils.navigation3

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene

/**
 * A [Scene] that displays a top and a bottom [NavEntry] stacked on top of each other.
 *
 */
internal class StackableScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val stackableEntryTop: NavEntry<T>? = null,
    val stackableEntryBottom: NavEntry<T>,
) : Scene<T> {
    override val entries: List<NavEntry<T>> = if (stackableEntryTop == null) listOf(stackableEntryBottom) else listOf(stackableEntryTop, stackableEntryBottom)

    override val content: @Composable (() -> Unit) = {
       Box(modifier = Modifier.fillMaxSize()) {
           LocalVariables(type = GcPaneType.STACKABLE, stackPosition = 1) { stackableEntryBottom.Content() }
           if (stackableEntryTop != null)
              LocalVariables(type = GcPaneType.STACKABLE, stackPosition = 0) { stackableEntryTop.Content() }
       }
    }
}
