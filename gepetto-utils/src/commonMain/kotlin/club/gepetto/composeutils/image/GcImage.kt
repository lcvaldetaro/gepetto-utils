@file:kotlin.jvm.JvmName("GcImageKt")
@file:kotlin.jvm.JvmMultifileClass
package club.gepetto.composeutils.image

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.isDark
import club.gepetto.composeutils.PlatformBitmap
import club.gepetto.composeutils.toImageBitmap
import org.jetbrains.compose.resources.DrawableResource
import club.gepetto.composeutils.PlatformFile
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.type
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.Key
import kotlinx.coroutines.launch

/**
 * A versatile image composable that can load image resources, vector assets, files, 
 * bitmaps, or network URLs, with options for custom corners, sizing, padding, and click actions.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param size The size of the image. If 0.dp, no size modifier is applied.
 * @param cornerSize The corner radius of the image.
 * @param paddingSize The padding size around the image.
 * @param contentScale The content scaling strategy to use.
 * @param contentDescription The description of the image content for accessibility.
 * @param imageFile The filename or path of the image on local storage.
 * @param imageResource The legacy resource identifier.
 * @param imageResourceRes The drawable resource reference.
 * @param imageBitmap The platform-specific bitmap.
 * @param imageVector The image vector asset.
 * @param imageFromUrl The direct network URL of the image.
 * @param urlForImages The base URL used for resolving relative paths in [imageFile].
 * @param errorImage The fallback image in case of loading error.
 * @param fallbackImage The fallback image when target data is null.
 * @param placeHolderImage The placeholder image to display while loading.
 * @param files The array of files for gallery/carousel display.
 * @param fullImageOnClick Whether to show the full image in a popup when clicked.
 * @param folder The base folder to resolve local files.
 * @param needsDownload Callback invoked when a local file is missing and needs download.
 * @param onClick Callback invoked when the image is clicked.
 * @param onUpdate Callback invoked when the image updates.
 */
@Composable
fun GcImage (
    modifier: Modifier = Modifier,
    size: Dp = 0.dp,
    cornerSize: Dp = 0.dp,
    paddingSize: Dp = 0.dp,
    contentScale: ContentScale = ContentScale.FillBounds,
    contentDescription: String? = null,
    imageFile: String? = null,
    imageResource: Int  = 0,
    imageResourceRes: DrawableResource? = null,
    imageBitmap : PlatformBitmap? = null,
    imageVector: ImageVector? = null,
    imageFromUrl: String? = null,
    urlForImages: String? = null,
    errorImage: DrawableResource? = null,
    fallbackImage: DrawableResource? = null,
    placeHolderImage: DrawableResource? = null,
    files: Array<String>? = null,
    fullImageOnClick : Boolean = false,
    folder: String? = null,
    needsDownload: () -> Unit = {},
    onClick: () -> Unit = {},
    onUpdate: () -> Unit = {},
) {
    val context = coil3.compose.LocalPlatformContext.current
    var imageClickedForFull by androidx.compose.runtime.remember { androidx.compose.runtime.mutableStateOf(false) }

    val directoryFile =
        if (folder != null)
            PlatformFile(folder)
        else
            PlatformFile(".")

    val aModifier = modifier
        .padding(paddingSize)
        .clip(RoundedCornerShape(corner = CornerSize(cornerSize)))
        .clickable { if (fullImageOnClick) imageClickedForFull = true else onClick() }

    if (imageClickedForFull) {
        GcFullImagePopup(
            imageFile = imageFile,
            imageResource = imageResource,
            imageResourceRes = imageResourceRes,
            imageBitmap = imageBitmap,
            files = files,
            folder = directoryFile.absolutePath,
            urlForImages = urlForImages,
            errorImage = errorImage,
            fallbackImage = fallbackImage,
            placeHolderImage = placeHolderImage,
            onDismiss = { imageClickedForFull = false }
        )
    }

    val iModifier = if (size != 0.dp) aModifier.size(size) else aModifier

    when {
        imageVector != null ->
            Image(
                imageVector = imageVector,
                contentDescription = contentDescription,
                contentScale = ContentScale.FillBounds,
                modifier = iModifier
            )

        imageResource != 0 ->
            LegacyImageResource(
                resId = imageResource,
                modifier = iModifier,
                contentDescription = contentDescription,
                contentScale = contentScale
            )
        
        imageResourceRes != null ->
            Image(
                painter = org.jetbrains.compose.resources.painterResource(imageResourceRes),
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = iModifier
            )

        imageBitmap != null ->
            Image(
                imageBitmap.toImageBitmap(),
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = iModifier
            )

        imageFromUrl != null -> {
            val request = ImageRequest.Builder(context)
                .data(imageFromUrl)
                .build()
            AsyncImage(
                model = request,
                contentDescription = contentDescription,
                modifier = iModifier,
                contentScale = contentScale
            )
        }

        imageFile != null -> {
            if (imageFile.startsWith("word")) {
                val words = imageFile.split(" ")
                if (words.size > 1) {
                    val textVal = words[1]
                    Box(
                        modifier = iModifier,
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = textVal,
                            color = if (isDark()) androidx.compose.ui.graphics.Color.White else androidx.compose.ui.graphics.Color.Black,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            else {
                val localFile = PlatformFile(imageFile)
                val resolvedFile = if (localFile.exists()) {
                    localFile
                } else {
                    val fallbackFile = PlatformFile(directoryFile, imageFile)
                    if (fallbackFile.exists()) fallbackFile else null
                }

                if (resolvedFile != null) {
                    val request = ImageRequest.Builder(context)
                        .data(resolvedFile.absolutePath)
                        .build()
                    AsyncImage(
                        model = request,
                        contentDescription = contentDescription,
                        modifier = iModifier,
                        contentScale = contentScale
                    )
                } else {
                    needsDownload()
                    val remoteUrl = if (urlForImages != null) urlForImages + imageFile else gCgetImagesBaseUrl() + imageFile
                    val request = ImageRequest.Builder(context)
                        .data(remoteUrl)
                        .build()
                    AsyncImage(
                        model = request,
                        contentDescription = contentDescription,
                        modifier = iModifier,
                        contentScale = contentScale
                    )
                }
            }
        }
    }
}

/**
 * Renders a legacy Android-specific image resource if applicable.
 *
 * @param resId The legacy resource ID.
 * @param modifier The modifier to apply to the layout.
 * @param contentDescription Accessibility description.
 * @param contentScale Content scaling strategy.
 */
@Composable
expect fun LegacyImageResource(
    resId: Int,
    modifier: Modifier,
    contentDescription: String?,
    contentScale: ContentScale
)

/**
 * A platform-specific full-screen image preview popup.
 *
 * @param imageFile The file path of the image to display.
 * @param imageResource The legacy resource ID.
 * @param imageResourceRes The drawable resource to render.
 * @param imageBitmap The platform bitmap.
 * @param files Array of files to navigate through in the preview.
 * @param folder Base folder path.
 * @param urlForImages Remote image server base URL.
 * @param errorImage Error state drawable.
 * @param fallbackImage Fallback state drawable.
 * @param placeHolderImage Loading placeholder.
 * @param onDismiss Callback invoked when the popup is dismissed.
 */
@Composable
expect fun GcFullImagePopup(
    imageFile: String? = null,
    imageResource: Int = 0,
    imageResourceRes: DrawableResource? = null,
    imageBitmap: PlatformBitmap? = null,
    files: Array<String>? = null,
    folder: String? = null,
    urlForImages: String? = null,
    errorImage: DrawableResource? = null,
    fallbackImage: DrawableResource? = null,
    placeHolderImage: DrawableResource? = null,
    onDismiss: () -> Unit,
)

/**
 * A full-screen horizontal pager carousel allowing navigation between multiple images.
 *
 * @param imageFile The current image file path.
 * @param imageResource The current legacy resource ID.
 * @param imageResourceRes The current drawable resource.
 * @param imageBitmap The current platform bitmap.
 * @param files The list of image files to display in the carousel.
 * @param folder The folder path where images are located.
 * @param urlForImages Base URL for fetching remote images.
 * @param onDismiss Callback invoked to close the carousel view.
 */
@Composable
fun GcFullImageCarousel(
    imageFile: String?,
    imageResource: Int,
    imageResourceRes: org.jetbrains.compose.resources.DrawableResource?,
    imageBitmap: club.gepetto.composeutils.PlatformBitmap?,
    files: Array<String>?,
    folder: String?,
    urlForImages: String?,
    onDismiss: () -> Unit,
) {
    val coroutineScope = androidx.compose.runtime.rememberCoroutineScope()
    
    val initialPage = if (files != null && imageFile != null) {
        val idx = files.indexOf(imageFile)
        if (idx >= 0) idx else 0
    } else {
        0
    }

    val pageCount = files?.size ?: 1
    val pagerState = androidx.compose.foundation.pager.rememberPagerState(
        initialPage = initialPage,
        pageCount = { pageCount }
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.ui.graphics.Color.Black)
            .onKeyEvent { keyEvent ->
                if (keyEvent.type == androidx.compose.ui.input.key.KeyEventType.KeyDown) {
                    when (keyEvent.key) {
                        androidx.compose.ui.input.key.Key.DirectionLeft -> {
                            if (pagerState.currentPage > 0) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                                }
                            }
                            true
                        }
                        androidx.compose.ui.input.key.Key.DirectionRight -> {
                            if (pagerState.currentPage < pageCount - 1) {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                                }
                            }
                            true
                        }
                        androidx.compose.ui.input.key.Key.Escape -> {
                            onDismiss()
                            true
                        }
                        else -> false
                    }
                } else {
                    false
                }
            },
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.pager.HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            val currentFile = files?.getOrNull(page) ?: imageFile
            GcImage(
                modifier = Modifier.fillMaxSize(),
                imageFile = currentFile,
                imageResource = if (files == null) imageResource else 0,
                imageResourceRes = if (files == null) imageResourceRes else null,
                imageBitmap = if (files == null) imageBitmap else null,
                folder = folder,
                urlForImages = urlForImages,
                contentScale = ContentScale.Fit,
                fullImageOnClick = false
            )
        }

        if (pageCount > 1 && pagerState.currentPage > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.5f))
                    .clickable {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage - 1)
                        }
                    }
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(24.dp)) {
                    val strokeWidth = 3.dp.toPx()
                    val w = this.size.width
                    val h = this.size.height
                    drawLine(
                        color = androidx.compose.ui.graphics.Color.White,
                        start = Offset(w * 0.7f, h * 0.2f),
                        end = Offset(w * 0.3f, h * 0.5f),
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = androidx.compose.ui.graphics.Color.White,
                        start = Offset(w * 0.3f, h * 0.5f),
                        end = Offset(w * 0.7f, h * 0.8f),
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        if (pageCount > 1 && pagerState.currentPage < pageCount - 1) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.5f))
                    .clickable {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(24.dp)) {
                    val strokeWidth = 3.dp.toPx()
                    val w = this.size.width
                    val h = this.size.height
                    drawLine(
                        color = androidx.compose.ui.graphics.Color.White,
                        start = Offset(w * 0.3f, h * 0.2f),
                        end = Offset(w * 0.7f, h * 0.5f),
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = androidx.compose.ui.graphics.Color.White,
                        start = Offset(w * 0.7f, h * 0.5f),
                        end = Offset(w * 0.3f, h * 0.8f),
                        strokeWidth = strokeWidth,
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        if (pageCount > 1) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 24.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.5f))
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "${pagerState.currentPage + 1} / $pageCount",
                    color = androidx.compose.ui.graphics.Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.5f))
                .clickable { onDismiss() }
                .padding(12.dp)
        ) {
            Canvas(modifier = Modifier.size(24.dp)) {
                val strokeWidth = 3.dp.toPx()
                val w = this.size.width
                val h = this.size.height
                drawLine(
                    color = androidx.compose.ui.graphics.Color.White,
                    start = Offset(0f, 0f),
                    end = Offset(w, h),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = androidx.compose.ui.graphics.Color.White,
                    start = Offset(0f, h),
                    end = Offset(w, 0f),
                    strokeWidth = strokeWidth,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
