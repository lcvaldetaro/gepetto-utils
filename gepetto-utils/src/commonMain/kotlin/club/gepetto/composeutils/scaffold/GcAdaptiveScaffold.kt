package club.gepetto.composeutils.scaffold

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.material3.contentColorFor
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import club.gepetto.composeutils.navbar.GcNavButton
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.isLarge
import club.gepetto.composeutils.navbar.GcDrawNavButtons
import club.gepetto.composeutils.sysScrimColor
import club.gepetto.composeutils.sysForegroundColor
import club.gepetto.composeutils.sysBackgroundColor


/**
 * An adaptive scaffold composable that automatically switches between a Navigation Bar 
 * and a Navigation Rail depending on the screen size, orientation, and adaptive layout configuration.
 *
 * @param modifier The modifier to apply to the root layout.
 * @param foregroundColor The foreground color of the scaffold layout.
 * @param backgroundColor The background color of the scaffold container.
 * @param barBackgroundColor The background color of the navigation bars/rails.
 * @param iconBackgroundColor The background color for the navigation icons.
 * @param iconTitleColor The text color for the navigation item labels.
 * @param iconSize The size of the navigation icons.
 * @param fontSize The font size of the navigation item labels.
 * @param navChoice The current selected navigation label.
 * @param gcNavButtons The list of navigation buttons/destinations.
 * @param customNav Explicit override for navigation layout suite type.
 * @param layoutType The default layout adaptation rules (e.g. portrait uses bar vs rail).
 * @param railColumns Number of columns to show inside the navigation rail.
 * @param topBar Composable slot for the top bar.
 * @param bottomBar Composable slot for the bottom bar (deprecated).
 * @param scrimColor Scrim overlay color for sheet and drawer views.
 * @param floatingActionButton Composable slot for Floating Action Button.
 * @param floatingActionButtonPosition The position of the Floating Action Button.
 * @param snackBarUsed Deprecated snackbar flag.
 * @param snackBarHost Composable slot for snackbar host.
 * @param modalBottomSheetState State of the modal bottom sheet.
 * @param bottomSheetUsed Whether modal bottom sheet is used.
 * @param sheetBackgroundColor Background color of the bottom sheet.
 * @param sheetContentColor Content color of the bottom sheet.
 * @param sheetContent Composable slot for the bottom sheet content.
 * @param sheetShape The corner shape of the bottom sheet.
 * @param sheetElevation Elevation depth of the bottom sheet.
 * @param drawerUsed Whether navigation drawer is enabled.
 * @param drawerState State of the navigation drawer.
 * @param drawerGesturesEnabled Whether swipe gestures are enabled for the drawer.
 * @param drawerContent Composable slot for navigation drawer content.
 * @param content Composable main slot, receives landscape orientation flag.
 */
@Suppress("UnusedMaterial3ScaffoldPaddingParameter") // when using Scaffold to Wrap NavigationSuiteScaffold we must ignore padding
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GcAdaptiveScaffold(
    modifier: Modifier = Modifier,
    foregroundColor: Color = sysForegroundColor(),
    backgroundColor: Color = Color.Transparent,
    barBackgroundColor:  Color = backgroundColor,
    iconBackgroundColor: Color = backgroundColor,
    iconTitleColor: Color = foregroundColor,
    iconSize: Dp = 32.dp,
    fontSize: TextUnit = 10.sp,
    navChoice: String? = null,
    gcNavButtons: List<GcNavButton> = listOf(),
    customNav: NavigationSuiteType? = null,
    layoutType : GcAdaptiveLayoutType = GcAdaptiveLayoutType.PORTRAIT_USES_BAR,
    railColumns: Int = 1,
    topBar: (@Composable () -> Unit) = {},
    bottomBar: (@Composable () -> Unit) = {}, // TODO deprecate this
    scrimColor: Color = sysScrimColor(),
    floatingActionButton: (@Composable () -> Unit) = {},
    floatingActionButtonPosition: FabPosition = FabPosition.End,
    snackBarUsed: Boolean = false, // TODO deprecate this
    snackBarHost: (@Composable () -> Unit) = {},
    modalBottomSheetState: SheetState = rememberModalBottomSheetState(),
    bottomSheetUsed: Boolean = false,
    sheetBackgroundColor: Color = backgroundColor,
    sheetContentColor: Color = contentColorFor(sheetBackgroundColor),
    sheetContent: (@Composable ()-> Unit) = {},
    sheetShape: Shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    sheetElevation: Dp = 0.dp,
    drawerUsed: Boolean = false,
    drawerState: DrawerState = rememberDrawerState(DrawerValue.Closed),
    drawerGesturesEnabled: Boolean = true,
    drawerContent: (@Composable () -> Unit) = {},
    content: (@Composable (Boolean) -> Unit) = {},
) {
    val bottomSheetContent = @Composable {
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

    val currentDestinationChoice = rememberSaveable { mutableStateOf(-1) }
    val interactionSources = remember(gcNavButtons) {
        List(gcNavButtons.size) { MutableInteractionSource() }
    }
    /**
     * Resolves the selected status of a navigation button at the specified index.
     *
     * @param index The index of the navigation button.
     * @return The updated [GcNavButton] instance with its selected state.
     */
    fun buttonSelected(index:Int ) : GcNavButton {
        return if (currentDestinationChoice.value == index) gcNavButtons[index].copy(navChoice = gcNavButtons[index].label) else gcNavButtons[index]
    }

    /**
     * Generates the list of buttons to display in a row/rail segment based on page count and layout constraints.
     *
     * @param index The current button index.
     * @param total The total number of navigation buttons.
     * @param railUsed Whether the rail is currently active.
     * @param isLarge Whether screen size is considered large.
     * @return A list of [GcNavButton]s for the target row segment.
     */
    fun rowButtonList(index: Int, total: Int, railUsed: Boolean, isLarge: Boolean) : List<GcNavButton> {
        val buttons =
            if (total <= 8 && (railColumns == 1 || !railUsed || isLarge))
                listOf(buttonSelected(index))
            else
                if (index == 0 || (index) % 2 == 0) {
                    if (index == gcNavButtons.size - 1)
                        listOf(buttonSelected(index))
                    else
                        listOf(buttonSelected(index), buttonSelected(index+1))
                }
                else
                    listOf()
        return buttons
    }

    val adaptiveScaffoldContent: (@Composable (Modifier) -> Unit)  = { modifier ->
        BoxWithConstraints(modifier) {
            val landscape = this.isLandscape()
            val isLarge = this.isLarge()
            val adaptiveInfo = currentWindowAdaptiveInfo()
            val customNavSuiteType =
                if (customNav != null)
                    customNav
                else
                if (layoutType == GcAdaptiveLayoutType.PORTRAIT_USES_BAR)
                    with(adaptiveInfo) { if (landscape) NavigationSuiteType.NavigationRail else NavigationSuiteType.NavigationBar }
                else
                    with(adaptiveInfo) { if (landscape) NavigationSuiteType.NavigationBar else NavigationSuiteType.NavigationRail }

            val railUsed = customNavSuiteType == NavigationSuiteType.NavigationRail

            Column {
                topBar()
                NavigationSuiteScaffold(
                    modifier = Modifier,
                    layoutType = customNavSuiteType,
                    containerColor = backgroundColor,
                    contentColor = foregroundColor,
                    navigationSuiteColors = NavigationSuiteDefaults.colors(
                        navigationBarContainerColor = barBackgroundColor,
                        navigationRailContainerColor = barBackgroundColor
                    ),
                    navigationSuiteItems = {
                        gcNavButtons.forEachIndexed { index, gcButton ->
                            val rowButtons = rowButtonList(index, gcNavButtons.size, railUsed, isLarge)
                            if (rowButtons.isNotEmpty()) {
                                val itemInteractionSource = interactionSources[index]
                                item(
                                    icon = {
                                        val itemIsFocused by itemInteractionSource.collectIsFocusedAsState()
                                        GcDrawNavButtons(
                                            foregroundColor = foregroundColor,
                                            backgroundColor = backgroundColor,
                                            iconBackgroundColor = iconBackgroundColor,
                                            iconTitleColor = iconTitleColor,
                                            gcButtons = rowButtons,
                                            navChoice = navChoice,
                                            railColumns = railColumns,
                                            isFocused = itemIsFocused,
                                        )
                                    },
                                    interactionSource = itemInteractionSource,
                                    selected = currentDestinationChoice.value == index,
                                    onClick = {
                                        currentDestinationChoice.value = index; gcButton.onClick(gcButton)
                                    },
                                )
                            }
                        }
                    }
                ) {
                    Column {
                        content(landscape)
                        //bottomBar()
                    }
                }
            }
        }
    }

    if (drawerUsed && bottomSheetUsed) {
        ModalNavigationDrawer(
            modifier = modifier,
            drawerState = drawerState,
            drawerContent = { drawerContent() },
            scrimColor = scrimColor,
            gesturesEnabled = drawerGesturesEnabled,
        ) {
            Scaffold(
                modifier = Modifier,
                //bottomBar = bottomBar,
                snackbarHost = snackBarHost,
                containerColor = backgroundColor,
                floatingActionButton = floatingActionButton,
                floatingActionButtonPosition = floatingActionButtonPosition,
                content = {
                    adaptiveScaffoldContent(Modifier)
                    if (bottomSheetUsed && modalBottomSheetState.isVisible) {
                        bottomSheetContent()
                    }
                },
            )
        }
    }
    else
    if (drawerUsed) {
        ModalNavigationDrawer(
            modifier = modifier,
            drawerState = drawerState,
            drawerContent = { drawerContent() },
            scrimColor = scrimColor,
            gesturesEnabled = drawerGesturesEnabled,
            content = { adaptiveScaffoldContent(Modifier)},
        )
    }
    else
    if (bottomSheetUsed) {
        Scaffold(
            modifier = modifier,
            //bottomBar = bottomBar,
            snackbarHost = snackBarHost,
            containerColor = backgroundColor,
            floatingActionButton = floatingActionButton,
            floatingActionButtonPosition = floatingActionButtonPosition,
            content = {
                adaptiveScaffoldContent(Modifier)
                if (bottomSheetUsed && modalBottomSheetState.isVisible) {
                    bottomSheetContent()
                }
            },
        )
    }
    else {
        adaptiveScaffoldContent(modifier)
    }
}

enum class GcAdaptiveLayoutType { PORTRAIT_USES_BAR, PORTRAIT_USES_RAIL }