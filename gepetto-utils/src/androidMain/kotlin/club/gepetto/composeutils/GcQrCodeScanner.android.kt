package club.gepetto.composeutils

import android.content.Context
import android.content.ContextWrapper
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.journeyapps.barcodescanner.CaptureManager
import com.journeyapps.barcodescanner.CompoundBarcodeView

// Recursive traversal helper to resolve activity safely from context wrappers
private fun Context.findActivity(): ComponentActivity? {
    var context = this
    while (context is ContextWrapper) {
        if (context is ComponentActivity) {
            return context
        }
        context = context.baseContext
    }
    return null
}

@Composable
actual fun GcQrCodeScanner(
    modifier: Modifier,
    processResult: (String) -> Unit
) {
    val context = LocalContext.current
    val scanFlag = remember { mutableStateOf(false) }

    val activity = remember(context) { context.findActivity() }

    if (activity != null) {
        Column(modifier = modifier) {
            val compoundBarcodeView = remember(activity) {
                (android.view.LayoutInflater.from(context).inflate(
                    club.gepetto.R.layout.layout_compound_barcode, null
                ) as CompoundBarcodeView).apply {
                    val capture = CaptureManager(activity, this)
                    activity.intent.putExtra(com.google.zxing.client.android.Intents.Scan.ORIENTATION_LOCKED, false)
                    capture.initializeFromIntent(activity.intent, null)
                    this.setStatusText("")
                    capture.decode()
                    this.decodeContinuous { result ->
                        if (scanFlag.value) {
                            return@decodeContinuous
                        }
                        scanFlag.value = true
                        result.text?.let { text ->
                            barcodeView.pause()
                            processResult(text)
                            barcodeView.resume()
                        }
                        scanFlag.value = false
                    }
                    this.resume()
                }
            }
            AndroidView(factory = { compoundBarcodeView })
        }
    }
}
