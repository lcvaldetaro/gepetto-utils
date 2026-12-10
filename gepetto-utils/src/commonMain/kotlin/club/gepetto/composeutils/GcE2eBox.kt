@file:kotlin.jvm.JvmName("GcE2eBoxKt")
@file:kotlin.jvm.JvmMultifileClass
package club.gepetto.composeutils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.BoxWithConstraintsScope
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import club.gepetto.composeutils.image.GcImage
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import club.gepetto.composeutils.PlatformBitmap
import club.gepetto.composeutils.toImageBitmap
import org.jetbrains.compose.resources.DrawableResource

/**
 * An end-to-end container box that supports full screen content, status/system bars padding, 
 * background image overlays with light/dark/force-dark styling, shading, and progress indicator.
 *
 * @param modifier The modifier to be applied to the box.
 * @param imageResource The resource ID for the background image in light mode.
 * @param imageResourceRes The drawable resource for the background image in light mode.
 * @param imageBitmap The platform bitmap for the background image in light mode.
 * @param imageFile The file path of the background image in light mode.
 * @param darkImageResource The resource ID for the background image in dark mode.
 * @param darkImageResourceRes The drawable resource for the background image in dark mode.
 * @param darkImageBitmap The platform bitmap for the background image in dark mode.
 * @param darkImageFile The file path of the background image in dark mode.
 * @param contentScale How to scale the background image.
 * @param backgroundColor Optional background color overlay.
 * @param shaded Whether to show a semi-transparent gray overlay.
 * @param progress Whether to display a loading circular progress indicator in the center.
 * @param forceDark Whether to force dark mode rendering.
 * @param defaultImages Whether to fallback to library default icons/images.
 * @param content The inner content of the box.
 */
@Composable
fun GcE2eBox(
    modifier: Modifier = Modifier,
    imageResource: Int = 0,
    imageResourceRes: DrawableResource? = null,
    imageBitmap: PlatformBitmap? = null,
    imageFile: String? = null,
    darkImageResource: Int = 0,
    darkImageResourceRes: DrawableResource? = null,
    darkImageBitmap: PlatformBitmap? = null,
    darkImageFile: String? = null,
    contentScale: ContentScale = if (isSystemInLandscape()) ContentScale.FillHeight else ContentScale.Crop,
    backgroundColor: Color? = null,
    shaded: Boolean = false,
    progress: Boolean = false,
    forceDark: Boolean = false,
    defaultImages: Boolean = false,
    applyDisplayCutoutPadding: Boolean = true,
    applyStatusBarsPadding: Boolean = true,
    applySystemBarsPadding: Boolean = true,
    content: @Composable BoxWithConstraintsScope.() -> Unit = {},
) {
    val bColor = if (backgroundColor != null)
            backgroundColor
        else
        if (forceDark || isDark())
            darkbackgroundColor
        else
            lightbackgroundColor

    BoxWithConstraints (
        modifier = modifier.fillMaxSize().background(bColor)) {
        val imageResourceResUsed = if (defaultImages) Res.drawable.gepetto_icon else imageResourceRes
        val darkImageResourceResUsed = if (defaultImages) Res.drawable.gepetto_darkicon else if (darkImageResourceRes != null) darkImageResourceRes else imageResourceRes
        val imageModifier = Modifier
            .align(Alignment.BottomCenter)
            .fillMaxWidth()
            .height(maxHeight - 48.dp)

        setTabletMode(isLarge())
        setCompactMode(isCompact())

        if (forceDark || isDark()) {
            GcImage(
                modifier = imageModifier,
                imageFile = if (darkImageFile != null) darkImageFile else imageFile,
                imageBitmap = if (darkImageBitmap != null) darkImageBitmap else imageBitmap,
                imageResource = darkImageResource,
                imageResourceRes = darkImageResourceResUsed ?: imageResourceRes,
                contentScale = contentScale
            )
        } else {
            GcImage(
                modifier = imageModifier,
                imageFile = imageFile,
                imageBitmap = imageBitmap,
                imageResource = imageResource,
                imageResourceRes = imageResourceResUsed,
                contentScale = contentScale
            )
        }

        if (shaded)
            Box(Modifier.fillMaxSize().background(Color.Gray.copy(alpha = 0.75f)))

        if (progress) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = sysTextColor()
            )
        }

        BoxWithConstraints (
            Modifier
                .fillMaxSize()
                .background(sysBackgroundColor().copy(alpha = 0f))
                .let { if (applyDisplayCutoutPadding) it.displayCutoutPadding() else it }
                .let { if (applyStatusBarsPadding) it.statusBarsPadding() else it }
                .let { if (applySystemBarsPadding) it.systemBarsPadding() else it }
        ) {
            content()
        }
    }
}