package club.gepetto.composeutils

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp
import androidx.core.graphics.createBitmap
import androidx.core.graphics.set
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * A Composable function that generates and displays a QR Code for the given string data.
 *
 * @param data the String data to encode into the QR Code
 * @param modifier the Modifier to be applied to the layout
 */
@Composable
actual fun QrCodeView(
    data: String,
    modifier: Modifier,
) {
    var qrBitmap by remember(data) { mutableStateOf<ImageBitmap?>(null) }

    LaunchedEffect(data) {
        qrBitmap = withContext(Dispatchers.Default) {
            try {
                val size = 256
                val bitMatrix = QRCodeWriter().encode(data, BarcodeFormat.QR_CODE, size, size)
                val bitmap = createBitmap(size, size, Bitmap.Config.ARGB_8888)
                for (x in 0 until size) {
                    for (y in 0 until size) {
                        bitmap[x, y] = if (bitMatrix.get(x, y)) Color.BLACK else Color.WHITE
                    }
                }
                bitmap.asImageBitmap()
            } catch (e: Exception) {
                null
            }
        }
    }

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        if (qrBitmap != null) {
            Image(
                bitmap = qrBitmap!!,
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            CircularProgressIndicator(modifier = Modifier.size(48.dp))
        }
    }
}