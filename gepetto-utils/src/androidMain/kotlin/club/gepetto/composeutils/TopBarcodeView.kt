package club.gepetto.composeutils

import android.content.Context
import android.graphics.Rect
import android.util.AttributeSet
import com.journeyapps.barcodescanner.BarcodeView

class TopBarcodeView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : BarcodeView(context, attrs) {
    override fun calculateFramingRect(container: Rect?, surface: Rect?): Rect? {
        val rect = super.calculateFramingRect(container, surface)
        if (rect != null) {
            // Move the framing rect closer to the top.
            // For example, move it up by 1/4 of its original top position.
            val offset = (rect.top / 1.5F).toInt()
            rect.offset(0, -offset)
        }
        return rect
    }
}
