package club.gepetto.composeutils.image

import android.graphics.Bitmap
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import club.gepetto.R
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysForegroundColor
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.rememberPagerState
import kotlinx.coroutines.launch

/**
 * A Composable function that displays a zoomable full-size image, supporting multiple images via horizontal pager.
 *
 * @param modifier the Modifier to be applied to the layout
 * @param imageFile the name/path of the image file
 * @param imageResource the drawable resource ID of the image
 * @param imageBitmap the Bitmap object of the image
 * @param files list of image filenames if displaying multiple images
 * @param urlForImages the base URL for fetching the image over the network
 * @param errorImage the drawable resource ID for error placeholder
 * @param fallbackImage the drawable resource ID for fallback placeholder
 * @param placeHolderImage the drawable resource ID for progress placeholder
 * @param folder the folder where the image is stored
 */
@OptIn(ExperimentalPagerApi::class)
@Composable
fun GcZoomableFullSizeImage (
    modifier: Modifier = Modifier,
    imageFile: String? = null,
    imageResource : Int = 0,
    imageBitmap : Bitmap? = null,
    files : Array<String>? = null,
    urlForImages: String? = null,
    errorImage: Int = R.drawable.gepetto_icon,
    fallbackImage: Int = R.drawable.gepetto_icon,
    placeHolderImage: Int = R.drawable.gepetto_hourglass,
    folder : String? = null
) {
    if (files != null) {
        var initialPage = 0
        val size = files.size
        var i = 0
        while (i < files.size) {
            if (files[i].equals(imageFile)) {
                initialPage = i
                break
            }
            i++
        }

        val pagerState = rememberPagerState(initialPage = initialPage)
        val coroutineScope = rememberCoroutineScope()

        Surface (modifier = modifier) {
            Column {
                Card(
                    modifier = Modifier.weight(90f),
                    colors = CardDefaults.cardColors(containerColor = sysBackgroundColor()),
                ) {
                    HorizontalPager(count = size, state = pagerState) { page ->
                        GcZoomableSingleFullSizeImage(imageFile = files[page], folder = folder)
                    }
                }

                Row (modifier = Modifier
                    .padding(0.dp)
                    .background(sysBackgroundColor())
                ) {
                    if (pagerState.currentPage > 0) {
                        Icon(
                            painter = painterResource(id = R.drawable.gepetto_chevronbackward),
                            contentDescription = "Scroll left",
                            tint = sysForegroundColor(),
                            modifier = Modifier
                                .width(50.dp)
                                .height(50.dp)
                                .padding(4.dp)
                                .clickable { coroutineScope.launch { pagerState.scrollToPage(pagerState.currentPage - 1) } },
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    if (pagerState.currentPage < (size - 1)) {
                        Icon(
                            painter = painterResource(id = R.drawable.gepetto_chevronforward),
                            contentDescription = "Scroll right",
                            tint = sysForegroundColor(),
                            modifier = Modifier
                                .width(50.dp)
                                .height(50.dp)
                                .padding(4.dp)
                                .clickable { coroutineScope.launch { pagerState.scrollToPage(pagerState.currentPage + 1) } },
                        )
                    }
                }

            }
        }

    }
    else {
        GcZoomableSingleFullSizeImage(
            imageFile = imageFile,
            imageResource = imageResource,
            imageBitmap = imageBitmap,
            folder = folder,
            urlForImages = urlForImages,
            errorImage = errorImage,
            fallbackImage = fallbackImage,
            placeHolderImage = placeHolderImage
        )
    }
}


