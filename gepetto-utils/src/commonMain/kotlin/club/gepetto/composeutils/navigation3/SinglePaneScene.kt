package club.gepetto.composeutils.navigation3

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene

/**
 * A [Scene] that displays a list and a detail [NavEntry] side-by-side in a 50/50 split.
 *
 */
internal class SinglePaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val entry: NavEntry<T>
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOf(entry)
    @OptIn(ExperimentalMaterial3AdaptiveApi::class)
    override val content: @Composable (() -> Unit) = {
        entry.Content()
    }
}
