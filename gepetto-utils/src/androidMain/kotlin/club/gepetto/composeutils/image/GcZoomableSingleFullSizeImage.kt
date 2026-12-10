package club.gepetto.composeutils.image

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import club.gepetto.R
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.GcCoil2Image
import kotlin.math.roundToInt

/**
 * A zoomable full-size image component that supports gestures (zoom, pan, rotate).
 *
 * @param modifier the Modifier to be applied to the layout
 * @param imageFile the name/path of the image file to be loaded
 * @param imageResource the drawable resource ID of the image
 * @param imageBitmap the Bitmap object of the image
 * @param folder the folder where the image is stored
 * @param urlForImages the base URL for fetching the image over the network
 * @param errorImage the drawable resource ID for error placeholder
 * @param fallbackImage the drawable resource ID for fallback placeholder
 * @param placeHolderImage the drawable resource ID for progress placeholder
 * @param cornerSize the corner size for clipping the image
 * @param onUpdate callback triggered when the image bitmap updates
 */
@Composable
fun GcZoomableSingleFullSizeImage (
    modifier : Modifier = Modifier,
    imageFile: String? = null,
    imageResource : Int = 0,
    imageBitmap : Bitmap? = null,
    folder: String? = null,
    urlForImages: String? = null,
    errorImage: Int = R.drawable.gepetto_icon,
    fallbackImage: Int = R.drawable.gepetto_icon,
    placeHolderImage: Int = R.drawable.gepetto_hourglass,
    cornerSize: Dp = 0.dp,
    onUpdate: (Long) -> Unit = {},
) {
    val thisTimeStamp = remember { mutableStateOf(0L) }

    val imageVariableBitmap = gCgetBitmap(
        imageFile = imageFile,
        imageResource = imageResource,
        imageBitmap = imageBitmap,
        folder = folder,
        onUpdate = {
            thisTimeStamp.value = System.currentTimeMillis()
            onUpdate(thisTimeStamp.value)
        }
    )

    var angle by remember { mutableStateOf(0f) }
    var zoom by remember { mutableStateOf(1f) }
    var offsetX by remember { mutableStateOf(0f) }
    var offsetY by remember { mutableStateOf(0f) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(sysBackgroundColor())
    ) {
        val thisModifier = Modifier
            .padding(8.dp)
            .clip(RoundedCornerShape(corner = CornerSize(cornerSize)))
            .offset { IntOffset(offsetX.roundToInt(), offsetY.roundToInt()) }
            .graphicsLayer(
                scaleX = zoom,
                scaleY = zoom,
                rotationZ = angle
            )
            .pointerInput(Unit) {
                detectTransformGestures(
                    onGesture = { _, pan, gestureZoom, gestureRotate ->
                        angle += gestureRotate
                        zoom *= gestureZoom
                        val x = pan.x * zoom
                        val y = pan.y * zoom
                        val angleRad = angle * Math.PI / 180.0
                        offsetX += (x * Math.cos(angleRad) - y * Math.sin(angleRad)).toFloat()
                        offsetY += (x * Math.sin(angleRad) + y * Math.cos(angleRad)).toFloat()
                    }
                )
            }
            .fillMaxSize()


        if (imageVariableBitmap != null) {
            Image(
                imageVariableBitmap.asImageBitmap(),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = thisModifier
            )
        }
        else {
            if (imageFile != null) {
                GcCoil2Image(
                    url = if (urlForImages != null) urlForImages + imageFile else gCgetImagesBaseUrl() + imageFile,
                    contentScale = ContentScale.Fit,
                    contentDescription = null,
                    modifier = thisModifier,
                    errorImage = errorImage,
                    fallbackImage = fallbackImage,
                    placeHolderImage = placeHolderImage,
                )
            }
        }
    }
}
