package club.gepetto.composeutils.scaffold

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
import club.gepetto.composeutils.image.gCgetImagesBaseUrl
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import club.gepetto.composeutils.Res
import club.gepetto.composeutils.*

/**
 * A standard navigation drawer item composable that shows an icon and text inside a clickable card row.
 *
 * @param text The text label of the drawer item.
 * @param modifier The modifier to apply to the card container.
 * @param iconVector Optional vector asset for the icon.
 * @param iconFile Optional image file path/URL on server for the icon.
 * @param iconResource Optional legacy resource ID for the icon.
 * @param iconResourceRes Optional drawable resource reference for the icon.
 * @param iconBitmap Optional platform bitmap for the icon.
 * @param size The size of the icon inside the row.
 * @param contentDescription Accessibility description for the icon.
 * @param onClick Callback invoked when the drawer item is clicked.
 */
@Composable
fun GcDrawerItem (
    text : String,
    modifier: Modifier = Modifier,
    iconVector: ImageVector? = null,
    iconFile : String? = null,
    iconResource: Int = 0,
    iconResourceRes: DrawableResource? = null,
    iconBitmap: PlatformBitmap? = null,
    size : Dp = 48.dp,
    contentDescription: String? = null,
    onClick : () -> Unit = {}
) {
    Card (
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(corner = CornerSize(4.dp)),
        border = BorderStroke(1.dp, color = MaterialTheme.colorScheme.surface)
    ){
        Column(modifier = Modifier.background(sysBackgroundColor()).padding(top = 16.dp, bottom = 16.dp)) {
            Row(modifier = Modifier.clickable(onClick = onClick).background(sysBackgroundColor())) {
                if (iconResourceRes != null) {
                    Image(
                        painter = painterResource(iconResourceRes),
                        contentDescription = contentDescription,
                        modifier = Modifier
                            .size(size)
                            .align(Alignment.CenterVertically)
                    )
                }
                else if (iconResource != 0) {
                    club.gepetto.composeutils.image.LegacyImageResource(
                        resId = iconResource,
                        modifier = Modifier
                            .size(size)
                            .align(Alignment.CenterVertically),
                        contentDescription = contentDescription,
                        contentScale = ContentScale.Fit
                    )
                }
                else
                if (iconFile != null) {
                    Image(
                        painter = rememberAsyncImagePainter(gCgetImagesBaseUrl() + iconFile, placeholder = painterResource(Res.drawable.gepetto_icon)),
                        contentDescription = contentDescription,
                        modifier = Modifier
                            .size(size)
                            .align(Alignment.CenterVertically)
                    )
                }
                else
                if (iconBitmap != null) {
                    Image(
                        iconBitmap.toImageBitmap(),
                        contentDescription = contentDescription,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .size(size)
                            .align(Alignment.CenterVertically)
                    )
                }
                else
                if (iconVector != null) {
                    Icon(
                        imageVector = iconVector,
                        contentDescription = contentDescription,
                        modifier = Modifier
                            .size(size)
                            .align(Alignment.CenterVertically)
                    )
                }
                else {
                    Icon(
                        painter = painterResource(Res.drawable.gepetto_menu),
                        contentDescription = contentDescription,
                        modifier = Modifier
                            .size(size)
                            .align(Alignment.CenterVertically)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(modifier = Modifier
                    .weight(5f)
                    .padding(end = 8.dp)
                    .align(Alignment.CenterVertically), text = text)
            }
        }
    }
}
