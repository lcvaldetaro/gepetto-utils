package club.gepetto.composeutils.image

class GepettoFullImageActivity {
    companion object {
        /**
         * Starts the full image view activity/stub on desktop.
         *
         * @param context The platform-specific context object.
         * @param imageFile The file path of the image.
         * @param imageResource The resource ID of the image.
         * @param imageBitmap The bitmap representation of the image.
         * @param imageVector The vector representation of the image.
         * @param errorImage The resource ID to display if an error occurs.
         * @param fallbackImage The resource ID to display if the primary image is null.
         * @param placeHolderImage The resource ID to display while loading.
         * @param folder The folder path where the image is stored.
         * @param urlForImages The URL pointing to the images.
         * @param files An array of file paths for a carousel/multiple images.
         */
        fun start(
            context: Any,
            imageFile: String? = null,
            imageResource: Int = 0,
            imageBitmap: Any? = null,
            imageVector: Any? = null,
            errorImage: Int = 0,
            fallbackImage: Int = 0,
            placeHolderImage: Int = 0,
            folder: String? = null,
            urlForImages: String? = null,
            files: Array<String>? = null
        ) {
            // Stub
        }
    }
}
