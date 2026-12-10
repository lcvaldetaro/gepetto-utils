@file:kotlin.jvm.JvmName("GcBannerKt")
@file:kotlin.jvm.JvmMultifileClass
package club.gepetto.composeutils

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.image.GcImage

import org.jetbrains.compose.resources.DrawableResource

/**
 * A custom banner composable that overlays text or custom content on top of a background image banner.
 *
 * @param modifier The modifier to be applied to the banner.
 * @param text The text string to show in the banner. If null, [bannerContent] will be rendered instead.
 * @param startTextPadding Extra padding on the start of the text content.
 * @param endTextPadding Extra padding on the end of the text content.
 * @param topTextPadding Extra padding on the top of the text content.
 * @param bottomTextPadding Extra padding on the bottom of the text content.
 * @param imageInnerVerticalPadding Vertical padding around the image inside the banner container.
 * @param imageInnerHorizontalPadding Horizontal padding around the image inside the banner container.
 * @param fontSize Font size for the text string.
 * @param lineHeigth Line height for the text string.
 * @param imageResource The background image resource of the banner.
 * @param bannerContent Composable slot to run when [text] is null.
 */
@Composable
fun GcBanner(
    modifier: Modifier = Modifier,
    text : String? = null,
    startTextPadding: Dp = 0.dp,
    endTextPadding: Dp = 0.dp,
    topTextPadding: Dp = 0.dp,
    bottomTextPadding: Dp = 0.dp,
    imageInnerVerticalPadding: Dp = 64.dp,
    imageInnerHorizontalPadding: Dp = 48.dp,
    fontSize: TextUnit = 12.sp,
    lineHeigth: TextUnit = 16.sp,
    imageResource: DrawableResource = Res.drawable.gepetto_parchment,
    bannerContent: (@Composable BoxScope.()-> Unit) = {},
) {
    var width by remember { mutableStateOf(0.dp) }
    var height by remember { mutableStateOf(0.dp) }
    var vpadding by remember { mutableStateOf(imageInnerVerticalPadding)}
    var hpadding by remember { mutableStateOf(imageInnerHorizontalPadding)}
    val density = LocalDensity.current
    val scrollState = rememberScrollState()

    Box(modifier = modifier.background(Color.Transparent)) {
        GcImage(
            modifier = Modifier
                .width(width)
                .height(height)
                .align(Alignment.Center),
            imageResourceRes = imageResource,
            contentScale = ContentScale.FillBounds
        )
        Column (
            modifier = Modifier
                .verticalScroll(scrollState)
                .onSizeChanged { size ->
                   with(density) {
                       if (size.width.toDp() > 700.dp)
                           hpadding = imageInnerHorizontalPadding * 2
                       else
                           hpadding = imageInnerHorizontalPadding

                       if (size.height.toDp() > 700.dp)
                           vpadding = imageInnerVerticalPadding * 2
                       else
                           vpadding = imageInnerVerticalPadding

                       width = size.width.toDp() + hpadding; height = size.height.toDp() + vpadding
                   }
                }
                .align(Alignment.Center)
                .padding(
                    start = hpadding + startTextPadding,
                    end =  hpadding + endTextPadding,
                    top =  vpadding + topTextPadding,
                    bottom = vpadding + bottomTextPadding,
                )
        ) {
            if (text != null) {
                Text(
                    text = text,
                    color = Color.Black,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Bold,
                    fontSize = fontSize,
                    lineHeight = lineHeigth,
                )
            }
            else {
                Box { bannerContent() }
            }
        }
    }
}