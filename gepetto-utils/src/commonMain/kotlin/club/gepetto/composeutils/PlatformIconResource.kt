package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter

import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource

typealias PlatformIconResource = DrawableResource

/**
 * Loads a [Painter] from a platform-specific [PlatformIconResource].
 *
 * @param resource The platform-specific icon resource to load.
 * @return A [Painter] representation of the icon resource.
 */
@Composable
fun platformPainterResource(resource: PlatformIconResource): Painter =
    painterResource(resource)
