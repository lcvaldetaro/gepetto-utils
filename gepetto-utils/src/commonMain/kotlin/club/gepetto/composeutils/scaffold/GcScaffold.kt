package club.gepetto.composeutils.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import club.gepetto.composeutils.image.gCurlForImagesStorage
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysScrimColor


/**
 * A customized Scaffold layout that supports responsive placement of navigation bar, 
 * drawer layout based on screen orientation, and integration with modal bottom sheets.
 *
 * @param modifier The modifier to apply to the root layout container.
 * @param urlForImages Global image server base URL parameter to set.
 * @param drawerUsed Whether navigation drawer is enabled.
 * @param drawerState State of the navigation drawer.
 * @param drawerGesturesEnabled Whether swipe gestures are enabled to control the drawer.
 * @param drawerContent Composable content to display inside the navigation drawer.
 * @param modalBottomSheetState State of the modal bottom sheet.
 * @param sheetShape The shape of the bottom sheet.
 * @param sheetElevation Tonal elevation of the bottom sheet.
 * @param sheetContent Composable content to display inside the bottom sheet.
 * @param scrimColor Color of the background scrim overlays (scaffold / sheet / drawer).
 * @param containerColor Background color of the main scaffold container.
 * @param sheetBackgroundColor Background color of the bottom sheet.
 * @param sheetContentColor Content color of the bottom sheet.
 * @param topBar Composable top bar slot.
 * @param bottomBar Composable bottom bar slot.
 * @param navbar Composable navigation bar/rail slot.
 * @param snackBarHost Composable snackbar host slot.
 * @param floatingActionButton Composable Floating Action Button slot.
 * @param floatingActionButtonPosition Placement of the Floating Action Button.
 * @param content The main inner content composable.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GcScaffold (
    modifier: Modifier = Modifier,
    urlForImages: String = "",
    drawerUsed: Boolean = false,
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    drawerGesturesEnabled: Boolean = true,
    drawerContent: (@Composable () -> Unit) = {},
    modalBottomSheetState: SheetState = rememberModalBottomSheetState(),
    sheetShape: Shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    sheetElevation: Dp = 0.dp,
    sheetContent: (@Composable ()-> Unit) = {},
    scrimColor: Color = sysScrimColor(),
    containerColor: Color = sysBackgroundColor(),
    sheetBackgroundColor: Color = sysBackgroundColor(),
    sheetContentColor: Color = androidx.compose.material3.contentColorFor(sheetBackgroundColor),
    topBar : (@Composable ()-> Unit)  = {},
    bottomBar : (@Composable ()-> Unit)  = {},
    navbar : (@Composable ()-> Unit) = {},
    snackBarHost: (@Composable () -> Unit) = {},
    floatingActionButton: (@Composable () -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    content: (@Composable (PaddingValues) -> Unit)
) {
    val useBottomSheet = sheetContent != {}
    val navBarUsed = navbar != {}

    if (urlForImages.isNotEmpty()) gCurlForImagesStorage = urlForImages

    val content = @Composable {
        Scaffold(
            modifier = Modifier.background(Color.Transparent),
            topBar = topBar,
            bottomBar = bottomBar,
            snackbarHost = snackBarHost,
            containerColor = containerColor,
            floatingActionButton = floatingActionButton,
            floatingActionButtonPosition = floatingActionButtonPosition,
        ) {
            content(it)

            if (useBottomSheet && modalBottomSheetState.isVisible) {
                ModalBottomSheet(
                    sheetState = modalBottomSheetState,
                    content = { sheetContent() },
                    shape = sheetShape,
                    tonalElevation = sheetElevation,
                    containerColor = sheetBackgroundColor,
                    contentColor = sheetContentColor,
                    scrimColor = scrimColor,
                    onDismissRequest = {},
                )
            }
        }
    }

    BoxWithConstraints (modifier) {
        if (!this.isLandscape()) {
            Column {
                if (drawerUsed)
                    ModalNavigationDrawer(
                        modifier = Modifier,
                        drawerState = drawerState,
                        drawerContent = { drawerContent() },
                        scrimColor = scrimColor,
                        gesturesEnabled = drawerGesturesEnabled,
                        content = content,
                    )
                else
                    content()
                if (navBarUsed)
                    navbar()
            }
        }
        else {
            Row {
                if (navBarUsed)
                    navbar()
                if (drawerUsed)
                    ModalNavigationDrawer(
                        modifier = Modifier,
                        drawerState = drawerState,
                        drawerContent = { drawerContent() },
                        scrimColor = scrimColor,
                        gesturesEnabled = drawerGesturesEnabled,
                        content = content,
                    )
                else
                    content()
            }
        }
    }
}