package club.gepetto.composeutils.navigation3

import club.gepetto.composeutils.BackHandler
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.displayCutoutPadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.scene.Scene
import club.gepetto.composeutils.isDark
import club.gepetto.composeutils.isLandscape
import club.gepetto.composeutils.sysBackgroundColor
import club.gepetto.composeutils.sysScrimColor

private enum class SheetState { HIDDEN, PEEK, PARTIAL, FULL }

/**
 * A [Scene] that displays a main [NavEntry] and a bottom/side sheet [NavEntry].
 *
 */
internal class BottomSheetPaneScene<T : Any>(
    override val key: Any,
    override val previousEntries: List<NavEntry<T>>,
    val mainEntry: NavEntry<T>,
    val bottomSheetEntry: NavEntry<T>,
    val mediumScreen: Boolean,
    val onBack: () -> Unit,
    val applyE2ePaddings: Boolean = false,
    val bottomSheetBackButton: Boolean = false,
    val scrim: Boolean = true,
) : Scene<T> {
    override val entries: List<NavEntry<T>> = listOf(mainEntry, bottomSheetEntry)
    @OptIn(ExperimentalMaterial3AdaptiveApi::class, ExperimentalMaterial3Api::class)
    override val content: @Composable (() -> Unit) = {
        val interactionSource = remember { MutableInteractionSource() }

        val boxModifier = if (applyE2ePaddings)
            Modifier.fillMaxSize().background(sysBackgroundColor()).displayCutoutPadding().statusBarsPadding().systemBarsPadding()
        else
            Modifier.fillMaxSize().background(sysBackgroundColor())

        var internalSheetState by rememberSaveable { mutableStateOf(SheetState.HIDDEN) }

        LaunchedEffect(Unit) {
            if (internalSheetState == SheetState.HIDDEN) {
                internalSheetState = SheetState.PARTIAL
            }
        }

        val dismiss = { internalSheetState = SheetState.HIDDEN }

        BackHandler { dismiss() }

        BoxWithConstraints(boxModifier) {
            val scopeMaxWidth = this.maxWidth
            val scopeMaxHeight = this.maxHeight
            val landscape = this.isLandscape()

            Box(Modifier.fillMaxSize()) {
                // Main Content - Always fills the screen
                Column(Modifier.fillMaxSize()) {
                    LocalVariables(1, GcPanePosition.NONE, true, GcPaneType.NONE) {
                        mainEntry.Content()
                    }
                }

                // Scrim / Clickable area to dismiss when clicking outside the sheet
                val scrimAlpha by animateFloatAsState(
                    targetValue = if (internalSheetState == SheetState.HIDDEN) 0f else 1f,
                    animationSpec = tween(durationMillis = 300),
                    label = "scrimAlpha"
                )
                val baseScrimColor = sysScrimColor()
                Box(
                    Modifier
                        .fillMaxSize()
                        .let {
                            if (scrim) {
                                val alpha = baseScrimColor.alpha * (if (isDark()) 0.5f else 1f) * scrimAlpha
                                it.background(baseScrimColor.copy(alpha = alpha))
                            } else it
                        }
                        .clickable(interactionSource = interactionSource, indication = null) { dismiss() }
                )

                if (landscape && mediumScreen) {
                    // Side Sheet (Right aligned)
                    val peekWidth = 56.dp
                    val partialWidth = scopeMaxWidth / 2
                    val fullWidth = scopeMaxWidth

                    var dragOffset by remember { mutableStateOf(0.dp) }
                    val density = LocalDensity.current

                    val targetWidth = when (internalSheetState) {
                        SheetState.HIDDEN -> 0.dp
                        SheetState.PEEK -> peekWidth
                        SheetState.PARTIAL -> partialWidth
                        SheetState.FULL -> fullWidth
                    }

                    val sheetWidth by animateDpAsState(
                        targetValue = if (dragOffset != 0.dp) (targetWidth + dragOffset).coerceIn(peekWidth, fullWidth) else targetWidth,
                        animationSpec = if (dragOffset != 0.dp) snap() else tween(durationMillis = 300),
                        label = "sideSheetWidth",
                        finishedListener = { if (it == 0.dp) onBack() }
                    )

                    Surface(
                        modifier = Modifier
                            .fillMaxHeight()
                            .let { if (!applyE2ePaddings) it.navigationBarsPadding().displayCutoutPadding() else it }
                            .width(sheetWidth)
                            .align(Alignment.CenterEnd)
                            .zIndex(1f)
                            .let {
                                if (isDark()) it.border(
                                    1.dp,
                                    Color(0xFF666666),
                                    RoundedCornerShape(topStart = 28.dp, bottomStart = 28.dp)
                                ) else it
                            }
                            .pointerInput(internalSheetState) {
                                detectHorizontalDragGestures(
                                    onDragEnd = {
                                        val finalWidth = (targetWidth + dragOffset).coerceIn(peekWidth, fullWidth)
                                        val iState = when {
                                            finalWidth < (peekWidth + partialWidth) / 2 -> SheetState.PEEK
                                            finalWidth < (partialWidth + fullWidth) / 2 -> SheetState.PARTIAL
                                            else -> SheetState.FULL
                                        }
                                        if (iState == SheetState.PEEK) dismiss() else internalSheetState = iState

                                        dragOffset = 0.dp
                                    },
                                    onDragCancel = { dragOffset = 0.dp },
                                    onHorizontalDrag = { change, dragAmount ->
                                        change.consume()
                                        dragOffset -= (dragAmount / density.density).dp
                                    }
                                )
                            }
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null
                            ) {},
                        shape = RoundedCornerShape(topStart = 28.dp, bottomStart = 28.dp),
                        color = sysBackgroundColor(),
                        tonalElevation = 8.dp,
                        shadowElevation = 8.dp
                    ) {
                        Row(Modifier.fillMaxSize()) {
                            // Vertical handle / Peek area
                            Box(
                                Modifier
                                    .fillMaxHeight()
                                    .width(56.dp)
                                    .background(Color.Transparent)
                                    .clickable {
                                        val iState = when (internalSheetState) {
                                            SheetState.HIDDEN -> SheetState.HIDDEN
                                            SheetState.PEEK -> SheetState.PARTIAL
                                            SheetState.PARTIAL -> SheetState.FULL
                                            SheetState.FULL -> SheetState.PEEK
                                        }
                                        if (iState == SheetState.PEEK) dismiss() else internalSheetState = iState
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    Modifier
                                        .width(4.dp)
                                        .height(32.dp)
                                        .background(
                                            color = MaterialTheme.colorScheme.outline,
                                            shape = MaterialTheme.shapes.extraLarge
                                        )
                                )
                            }
                            // Content
                            Column(Modifier.fillMaxHeight().width(scopeMaxWidth - 56.dp)) {
                                LocalVariables(2, GcPanePosition.RIGHT, bottomSheetBackButton, GcPaneType.BOTTOMSHEET) {
                                    bottomSheetEntry.Content()
                                }
                            }
                        }
                    }
                }
                else {
                    // Custom Bottom Sheet (Portrait)
                    val peekHeight = 56.dp
                    val partialHeight = scopeMaxHeight / 2
                    val fullHeight = scopeMaxHeight

                    var dragOffset by remember { mutableStateOf(0.dp) }
                    val density = LocalDensity.current

                    val targetHeight = when (internalSheetState) {
                        SheetState.HIDDEN -> 0.dp
                        SheetState.PEEK -> peekHeight
                        SheetState.PARTIAL -> partialHeight
                        SheetState.FULL -> fullHeight
                    }

                    val sheetHeight by animateDpAsState(
                        targetValue = if (dragOffset != 0.dp) (targetHeight + dragOffset).coerceIn(peekHeight, fullHeight) else targetHeight,
                        animationSpec = if (dragOffset != 0.dp) snap() else tween(durationMillis = 300),
                        label = "bottomSheetHeight",
                        finishedListener = { if (it == 0.dp) onBack() }
                    )

                    val nestedScrollConnection = remember(internalSheetState, targetHeight, scopeMaxHeight) {
                        object : NestedScrollConnection {
                            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                                val delta = available.y
                                if (delta < 0 && internalSheetState != SheetState.FULL) {
                                    dragOffset -= (delta / density.density).dp
                                    return available
                                }
                                return Offset.Zero
                            }

                            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                                val delta = available.y
                                if (delta > 0 && (consumed.y == 0f || dragOffset != 0.dp)) {
                                    dragOffset -= (delta / density.density).dp
                                    return available
                                }
                                return Offset.Zero
                            }

                            override suspend fun onPreFling(available: Velocity): Velocity {
                                if (dragOffset != 0.dp) {
                                    val finalHeight = (targetHeight + dragOffset).coerceIn(peekHeight, fullHeight)
                                    val iState = when {
                                        finalHeight < (peekHeight + partialHeight) / 2 -> SheetState.PEEK
                                        finalHeight < (partialHeight + fullHeight) / 2 -> SheetState.PARTIAL
                                        else -> SheetState.FULL
                                    }
                                    if (iState == SheetState.PEEK) dismiss() else internalSheetState = iState
                                    dragOffset = 0.dp
                                }
                                return Velocity.Zero
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .let { if (!applyE2ePaddings) it.navigationBarsPadding().displayCutoutPadding() else it }
                            .height(sheetHeight)
                            .align(Alignment.BottomCenter)
                            .zIndex(1f)
                            .let {
                                if (isDark()) it.border(
                                    1.dp,
                                    Color(0xFF666666),
                                    RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                                ) else it
                            }
                            .nestedScroll(nestedScrollConnection)
                            .pointerInput(internalSheetState) {
                                detectVerticalDragGestures(
                                    onDragEnd = {
                                        val finalHeight = (targetHeight + dragOffset).coerceIn(peekHeight, fullHeight)
                                        val iState = when {
                                            finalHeight < (peekHeight + partialHeight) / 2 -> SheetState.PEEK
                                            finalHeight < (partialHeight + fullHeight) / 2 -> SheetState.PARTIAL
                                            else -> SheetState.FULL
                                        }
                                        if (iState == SheetState.PEEK) dismiss() else internalSheetState = iState
                                        dragOffset = 0.dp
                                    },
                                    onDragCancel = { dragOffset = 0.dp },
                                    onVerticalDrag = { change, dragAmount ->
                                        if (internalSheetState != SheetState.FULL) {
                                            change.consume()
                                            dragOffset -= (dragAmount / density.density).dp
                                        }
                                    }
                                )
                            }
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null
                            ) {},
                        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                        color = sysBackgroundColor(),
                        tonalElevation = 8.dp,
                        shadowElevation = 8.dp
                    ) {
                        Column(Modifier.fillMaxSize()) {
                            // Horizontal handle / Peek area
                            Box(
                                Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .background(Color.Transparent)
                                    .pointerInput(internalSheetState) {
                                        detectVerticalDragGestures(
                                            onDragEnd = {
                                                val finalHeight = (targetHeight + dragOffset).coerceIn(peekHeight, fullHeight)
                                                val iState = when {
                                                    finalHeight < (peekHeight + partialHeight) / 2 -> SheetState.PEEK
                                                    finalHeight < (partialHeight + fullHeight) / 2 -> SheetState.PARTIAL
                                                    else -> SheetState.FULL
                                                }
                                                if (iState == SheetState.PEEK) dismiss() else internalSheetState = iState
                                                dragOffset = 0.dp
                                            },
                                            onDragCancel = { dragOffset = 0.dp },
                                            onVerticalDrag = { change, dragAmount ->
                                                change.consume()
                                                dragOffset -= (dragAmount / density.density).dp
                                            }
                                        )
                                    }
                                    .clickable {
                                        internalSheetState = when (internalSheetState) {
                                            SheetState.HIDDEN -> SheetState.HIDDEN
                                            SheetState.PEEK -> SheetState.PARTIAL
                                            SheetState.PARTIAL -> SheetState.FULL
                                            SheetState.FULL -> SheetState.PEEK
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Box(
                                    Modifier
                                        .width(32.dp)
                                        .height(4.dp)
                                        .background(
                                            color = MaterialTheme.colorScheme.outline,
                                            shape = MaterialTheme.shapes.extraLarge
                                        )
                                )
                            }
                            // Content
                            Column(Modifier.fillMaxWidth().height(scopeMaxHeight - 56.dp)) {
                                LocalVariables(2, GcPanePosition.DOWN, false, GcPaneType.BOTTOMSHEET) {
                                    bottomSheetEntry.Content()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
