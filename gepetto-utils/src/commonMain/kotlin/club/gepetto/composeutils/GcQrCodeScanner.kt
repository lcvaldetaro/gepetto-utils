package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * A Composable function that scans a QR Code / barcode.
 * On Android, this uses the device camera; on other platforms it compiles as a stub placeholder.
 *
 * @param modifier The modifier to be applied to the layout.
 * @param processResult Callback invoked when a QR code token is successfully scanned.
 */
@Composable
expect fun GcQrCodeScanner(
    modifier: Modifier = Modifier,
    processResult: (String) -> Unit
)
