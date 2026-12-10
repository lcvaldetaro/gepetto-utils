@file:JvmName("GcBannerKt")
@file:JvmMultifileClass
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
import club.gepetto.R
import club.gepetto.composeutils.image.GcImage

/**
 * A Composable banner component, deprecated for binary compatibility.
 *
 * @param modifier the Modifier to be applied to the layout
 * @param text the text to display in the banner
 * @param startTextPadding starting padding for the banner text
 * @param endTextPadding ending padding for the banner text
 * @param topTextPadding top padding for the banner text
 * @param bottomTextPadding bottom padding for the banner text
 * @param imageInnerVerticalPadding vertical padding between the text and banner image boundaries
 * @param imageInnerHorizontalPadding horizontal padding between the text and banner image boundaries
 * @param fontSize the size of the font used for the text
 * @param lineHeigth the height of each text line
 * @param imageResource the drawable resource ID of the banner background image
 * @param bannerContent custom Composable content to display in the banner if text is null
 */
@Composable
@Deprecated("Binary compatibility", level = DeprecationLevel.HIDDEN)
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
    imageResource: Int = R.drawable.gepetto_parchment,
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
            imageResource = imageResource,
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
