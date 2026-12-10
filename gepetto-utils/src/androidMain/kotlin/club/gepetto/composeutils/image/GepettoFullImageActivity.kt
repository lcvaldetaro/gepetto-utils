package club.gepetto.composeutils.image

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import club.gepetto.R
import club.gepetto.composeutils.GcTheme
import club.gepetto.composeutils.scaffold.GcScaffold
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.utils.GcBaseActivity
import java.io.File
import kotlin.jvm.java

class GepettoFullImageActivity : GcBaseActivity() {
    companion object {
        var thisImageFile : String? = null
        var thisImageResource : Int = 0
        var thisImageBitmap : Bitmap? = null
        var thisImageVector : ImageVector? = null
        var thisFiles: Array<String>? = null
        var thisFolder : String? = null
        var thisUrlForImages: String? = null
        var thisErrorImage = R.drawable.gepetto_icon
        var thisFallbackImage = R.drawable.gepetto_icon
        var thisPlaceHolderImage = R.drawable.gepetto_hourglass

        /**
         * Sets up the static properties and starts the GepettoFullImageActivity.
         *
         * @param context the Context to start the activity from
         * @param imageFile the name/path of the image file to display
         * @param imageResource the drawable resource ID of the image
         * @param imageBitmap the Bitmap object of the image
         * @param imageVector the ImageVector object of the image
         * @param errorImage the drawable resource ID for error placeholder
         * @param fallbackImage the drawable resource ID for fallback placeholder
         * @param placeHolderImage the drawable resource ID for progress placeholder
         * @param folder the folder where the image is stored
         * @param urlForImages the base URL for fetching the image over the network
         * @param files list of image filenames if displaying multiple images
         */
        fun start(
            context: Context,
            imageFile: String? = null,
            imageResource : Int = 0,
            imageBitmap : Bitmap? = null,
            imageVector : ImageVector? = null,
            errorImage: Int = R.drawable.gepetto_icon,
            fallbackImage: Int = R.drawable.gepetto_icon,
            placeHolderImage: Int = R.drawable.gepetto_hourglass,
            folder: String? = null,
            urlForImages: String? = null,
            files: Array<String>? = null
        ) {
            thisImageFile = imageFile
            thisImageResource = imageResource
            thisImageVector = imageVector
            thisImageBitmap = imageBitmap
            thisFiles = files
            thisFolder = folder
            thisUrlForImages = urlForImages
            thisErrorImage = errorImage
            thisFallbackImage = fallbackImage
            thisPlaceHolderImage = placeHolderImage
            val intent = Intent(context, GepettoFullImageActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            context.startActivity(intent)
        }
    }

    /**
     * Called when the activity is starting. Sets up the Compose UI content with GcTheme and GcScaffold.
     *
     * @param savedInstanceState if the activity is being re-initialized after previously being shut down then this Bundle contains the data it most recently supplied
     */
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GcTheme {
                Box(Modifier.background(sysBackgroundColor())) {
                    GcScaffold(
                        modifier = Modifier
                            .safeContentPadding()
                            .align(Alignment.Companion.Center),
                    ) {
                        GcZoomableFullSizeImage(
                            imageFile = thisImageFile,
                            imageResource = thisImageResource,
                            imageBitmap = thisImageBitmap,
                            files = thisFiles,
                            folder = if (thisImageFile != null && File(thisImageFile).exists()) null else thisFolder,
                            urlForImages = thisUrlForImages,
                            errorImage = thisErrorImage,
                            fallbackImage = thisFallbackImage,
                            placeHolderImage = thisPlaceHolderImage,
                        )
                    }
                }
            }
        }
    }
}

