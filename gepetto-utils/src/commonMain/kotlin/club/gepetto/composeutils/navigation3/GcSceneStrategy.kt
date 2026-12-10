package club.gepetto.composeutils.navigation3

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.metadata
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SceneStrategyScope
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.WindowWidthSizeClass


/**
 * A [SceneStrategy] that returns a [StackableScene], a [TwoPaneScene] or a [ThreePaneScene]:
 *
 * Notably, when the detail entry changes the scene's key does not change. This allows the scene,
 * rather than the NavDisplay, to handle animations when the detail entry changes.
 */
class GcSceneStrategy<T : Any>(
    val windowSizeClass: WindowSizeClass,
    val iproc: SceneStrategyIntentProcessor
) : SceneStrategy<T> {
    companion object {
        const val LIST_KEY = "GcListDetailExtraScene-List"
        const val DETAIL_KEY = "GcListDetailExtraScene-Detail"
        const val EXTRA_KEY = "GcListDetailExtraScene-Extra"
        const val PERCENT_KEY = "GcListDetailExtraScene-Percent"
        const val RIGHT_PERCENT_KEY = "GcListDetailExtraScene-PercentRight"
        const val BOTTOM_PERCENT_KEY = "GcListDetailExtraScene-PercentBottom"
        const val MIN_WIDTH_KEY = "GcListDetailExtraScene-MinWidth"
        const val MIN_SLIDER_KEY = "GcListDetailExtraScene-MinSlider"
        const val MAX_SLIDER_KEY = "GcListDetailExtraScene-MaxSlider"
        const val RESIZEABLE_KEY = "GcListDetailExtraScene-Resizeable"
        const val STACKABLE_KEY = "GcListDetailExtraScene-Stackable"
        const val USE_3_PANES_KEY = "GcListDetailExtraScene-Use3Panes"
        const val PLACEHOLDER_KEY = "GcListDetailExtraScene-placeholder"
        const val BOTTOMSHEET_KEY = "GcListDetailExtraScene-bottomSheet"
        const val SCRIM_KEY = "GcListDetailExtraScene-Scrim"
        const val CLOSEICON_KEY = "GcListDetailExtraScene-closeIconKey"
        const val E2E_KEY = "GcListDetailExtraScene-e2e"
        const val FLIP_KEY = "GcListDetailExtraScene-flip"
        const val DIALOG_KEY = "GcListDetailExtraScene-dialog"

        /**
         * Creates a metadata object specifying that no transition animations should be used.
         *
         * @return The transition metadata.
         */
        fun noTransition() = metadata {
            put(NavDisplay.TransitionKey) {
                EnterTransition.None togetherWith ExitTransition.None
            }
            put(NavDisplay.PopTransitionKey) {
                EnterTransition.None togetherWith ExitTransition.None
            }
        }

        /**
         * Creates a metadata object specifying a horizontal slide transition.
         *
         * @return The transition metadata.
         */
        fun slideTransition() = metadata {
            put(NavDisplay.TransitionKey) {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(1000)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { -it },
                    animationSpec = tween(1000)
                )
            }
            put(NavDisplay.PopTransitionKey) {
                slideInHorizontally(
                    initialOffsetX = { -it },
                    animationSpec = tween(1000)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(1000)
                )
            }
        }

        /**
         * Creates a metadata object specifying a fade-in and fade-out transition.
         *
         * @return The transition metadata.
         */
        fun fadeTransition( ) = metadata {
            put(NavDisplay.TransitionKey) {
                fadeIn(
                    animationSpec = tween(500)
                ) togetherWith fadeOut(
                    animationSpec = tween(500)
                )
            }
            put(NavDisplay.PopTransitionKey) {
                fadeIn(
                    animationSpec = tween(300)
                ) togetherWith fadeOut(
                    animationSpec = tween(300)
                )
            }
        }

        /**
         * Creates a map defining a stackable pane.
         *
         * @return The configuration map.
         */
        fun stackablePane() = mapOf(STACKABLE_KEY to true)

        /**
         * Creates a map defining a bottom sheet pane.
         *
         * @param closeIcon Whether to show a close icon.
         * @param scrim Whether to show a background scrim.
         * @return The configuration map.
         */
        fun bottomSheetPane(closeIcon: Boolean = false, scrim: Boolean = true) = mapOf(
            BOTTOMSHEET_KEY to true,
            CLOSEICON_KEY to closeIcon,
            SCRIM_KEY to scrim,
        )

        /**
         * Creates a map defining a flip pane layout.
         *
         * @param rightPercent The width percentage for the right pane.
         * @param bottomPercent The height percentage for the bottom pane.
         * @return The configuration map.
         */
        fun flipPane(
            rightPercent: Float = DEFAULT_FLIP_RIGHT_PERCENT,
            bottomPercent: Float = DEFAULT_FLIP_BOTTOM_PERCENT,
        ) = mapOf(
            FLIP_KEY to true,
            RIGHT_PERCENT_KEY to rightPercent,
            BOTTOM_PERCENT_KEY to bottomPercent,
        )

        /**
         * Creates a map defining a dialog pane layout.
         *
         * @param closeIcon Whether to show a close icon.
         * @param scrim Whether to show a background scrim.
         * @return The configuration map.
         */
        fun dialogPane(closeIcon: Boolean = false, scrim: Boolean = true) = mapOf(
            DIALOG_KEY to true,
            CLOSEICON_KEY to closeIcon,
            SCRIM_KEY to scrim,
        )

        /**
         * Creates a map defining a list pane layout.
         *
         * @param percent The width percentage.
         * @param resizeable Whether the pane is resizable.
         * @param useThreePanes Whether to allow three-pane layout.
         * @param applyE2ePaddings Whether to apply edge-to-edge system paddings.
         * @param minWidth The minimum width constraint.
         * @param sliderMinPercent The minimum slider percentage.
         * @param placeholder Optional composable placeholder content.
         * @return The configuration map.
         */
        fun listPane(
            percent: Float = DEFAULT_LEFT_PERCENT,
            resizeable: Boolean = false,
            useThreePanes: Boolean = true,
            applyE2ePaddings: Boolean = false,
            minWidth : Dp = 0.dp,
            sliderMinPercent: Float = DEFAULT_SLIDER_MIN_PERCENT,
            placeholder: (@Composable () -> Unit)? = null,
        ) : Map<String, Any> {
            if (placeholder != null)
                return mapOf(
                    LIST_KEY to true,
                    PERCENT_KEY to percent,
                    MIN_WIDTH_KEY to minWidth,
                    RESIZEABLE_KEY to resizeable,
                    USE_3_PANES_KEY to useThreePanes,
                    MIN_SLIDER_KEY to sliderMinPercent,
                    PLACEHOLDER_KEY to placeholder,
                    E2E_KEY to applyE2ePaddings,
                )
            return mapOf(
                LIST_KEY to true,
                PERCENT_KEY to percent,
                MIN_WIDTH_KEY to minWidth,
                RESIZEABLE_KEY to resizeable,
                USE_3_PANES_KEY to useThreePanes,
                MIN_SLIDER_KEY to sliderMinPercent,
                E2E_KEY to applyE2ePaddings,
            )
        }

        /**
         * Creates a map defining a detail pane layout.
         *
         * @param percent The width percentage.
         * @param resizeable Whether the pane is resizable.
         * @param minWidth The minimum width constraint.
         * @param applyE2ePaddings Whether to apply edge-to-edge system paddings.
         * @param sliderMinPercent The minimum slider percentage.
         * @param sliderMaxPercent The maximum slider percentage.
         * @return The configuration map.
         */
        fun detailPane(
            percent: Float = DEFAULT_DETAIL_PERCENT,
            resizeable: Boolean = false,
            minWidth: Dp = 0.dp,
            applyE2ePaddings: Boolean = false,
            sliderMinPercent: Float = DEFAULT_SLIDER_MIN_PERCENT,
            sliderMaxPercent: Float = DEFAULT_SLIDER_MAX_PERCENT,
        ) = mapOf(
            DETAIL_KEY to true,
            PERCENT_KEY to percent,
            MIN_WIDTH_KEY to minWidth,
            RESIZEABLE_KEY to resizeable,
            MIN_SLIDER_KEY to sliderMinPercent,
            MAX_SLIDER_KEY to sliderMaxPercent,
            E2E_KEY to applyE2ePaddings,
        )

        /**
         * Creates a map defining an extra pane layout.
         *
         * @param minWidth The minimum width constraint.
         * @param resizeable Whether the pane is resizable.
         * @param sliderMaxPercent The maximum slider percentage.
         * @return The configuration map.
         */
        fun extraPane(
            minWidth: Dp = 0.dp,
            resizeable: Boolean = false,
            sliderMaxPercent: Float = DEFAULT_SLIDER_MAX_PERCENT
        ) = mapOf(
            EXTRA_KEY to true,
            MIN_WIDTH_KEY to minWidth,
            MAX_SLIDER_KEY to sliderMaxPercent,
            RESIZEABLE_KEY to resizeable,
        )
    }

    /**
     * Calculates the appropriate scene based on the current backstack and entry metadata.
     *
     * @param entries The list of navigation entries in the backstack.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    override fun SceneStrategyScope<T>.calculateScene(entries: List<NavEntry<T>>): Scene<T>? {
        val lastEntry = entries.last()
        when {
            lastEntry.metadata.containsKey(LIST_KEY) -> return calculateListScene(entries, lastEntry)
            lastEntry.metadata.containsKey(DETAIL_KEY) -> return calculateDetailScene(entries, lastEntry)
            lastEntry.metadata.containsKey(EXTRA_KEY) -> return calculateExtraScene(entries, lastEntry)
            lastEntry.metadata.containsKey(FLIP_KEY) -> return calculateFlipScene(entries, lastEntry)
            lastEntry.metadata.containsKey(DIALOG_KEY) -> return calculateDialogScene(entries, lastEntry, onBack)
            lastEntry.metadata.containsKey(BOTTOMSHEET_KEY) -> return calculateBottomSheetScene(entries, lastEntry, onBack)
            lastEntry.metadata.containsKey(STACKABLE_KEY) -> return null 

            else -> return null
        }
    }

    /**
     * Calculates the scene to display when the last entry is an extra pane.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param extraEntry The navigation entry for the extra pane.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateExtraScene(entries: List<NavEntry<T>>, extraEntry: NavEntry<T>) : Scene<T>? {
        val square = false
        val useThreePane = extraEntry.metadata[USE_3_PANES_KEY] as? Boolean ?: true

        if (!square && useThreePane && windowSizeClass.isWidthAtLeastExpanded) {
            val detailEntry = entries.dropLast(1).lastOrNull()?.takeIf { it.metadata.containsKey(DETAIL_KEY) }
            val listEntry = entries.dropLast(2).lastOrNull()?.takeIf { it.metadata.containsKey(LIST_KEY) }

            if (detailEntry != null && listEntry != null) {
                return ThreePaneScene(
                    key = listEntry.contentKey,
                    previousEntries = entries.dropLast(1), 
                    leftEntry = listEntry,
                    centerEntry = detailEntry,
                    rightEntry = extraEntry,
                    leftPercent = DEFAULT_LEFT_PERCENT,
                    centerPercent = DEFAULT_CENTER_PERCENT,
                    rightPercent = DEFAULT_RIGHT_PERCENT,
                    resizeable = extraEntry.metadata[RESIZEABLE_KEY] as? Boolean ?: false,
                    applyE2ePaddings = listEntry.metadata[E2E_KEY] as? Boolean ?: false,
                    iproc = iproc,
                    sliderMinPercent = listEntry.metadata[MIN_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MIN_PERCENT,
                    sliderMaxPercent = extraEntry.metadata[MAX_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MAX_PERCENT,
                )
            }
        }

        return calculateDetailExtraScene(entries, extraEntry)
    }

    /**
     * Calculates the scene to display when only detail and extra entries are present on a medium screen.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param extraEntry The navigation entry for the extra pane.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateDetailExtraScene(entries: List<NavEntry<T>>, extraEntry: NavEntry<T>) : Scene<T>? {
        val detailEntry = entries.dropLast(1).lastOrNull()?.takeIf { it.metadata.containsKey(DETAIL_KEY) }

        if (detailEntry != null && windowSizeClass.isWidthAtLeastMedium) {
            return TwoPaneScene(
                key = detailEntry.contentKey,
                previousEntries = entries.dropLast(1), 
                leftEntry = detailEntry,
                rightEntry = extraEntry,
                resizeable = extraEntry.metadata[RESIZEABLE_KEY] as? Boolean ?: false,
                sliderMinPercent = detailEntry.metadata[MIN_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MIN_PERCENT,
                sliderMaxPercent = extraEntry.metadata[MAX_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MAX_PERCENT,
                leftPercent = detailEntry.metadata[PERCENT_KEY] as? Float ?: DEFAULT_DETAIL_PERCENT,
                leftMinWidth = detailEntry.metadata[MIN_WIDTH_KEY] as? Dp ?: 0.dp,
                rightMinWidth = extraEntry.metadata[MIN_WIDTH_KEY] as? Dp ?: 0.dp,
                leftType = GcPaneType.DETAIL,
                rightType = GcPaneType.EXTRA,
                iproc = iproc,
            )
        }
        return null
    }

    /**
     * Calculates the scene to display when the last entry is a detail pane.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param detailEntry The navigation entry for the detail pane.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateDetailScene(entries: List<NavEntry<T>>, detailEntry: NavEntry<T>) : Scene<T>? {
        val listEntry = entries.dropLast(1).lastOrNull()?.takeIf { it.metadata.containsKey(LIST_KEY) }

        if (listEntry != null && windowSizeClass.isWidthAtLeastMedium) {
            return TwoPaneScene(
                key = listEntry.contentKey,
                previousEntries = entries.dropLast(2), 
                leftEntry = listEntry,
                rightEntry = detailEntry,
                applyE2ePaddings = listEntry.metadata[E2E_KEY] as? Boolean ?: false,
                resizeable = detailEntry.metadata[RESIZEABLE_KEY] as? Boolean ?: false,
                sliderMinPercent = listEntry.metadata[MIN_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MIN_PERCENT,
                sliderMaxPercent = detailEntry.metadata[MAX_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MAX_PERCENT,
                leftPercent = listEntry.metadata[PERCENT_KEY] as? Float ?: DEFAULT_LEFT_PERCENT,
                leftMinWidth = listEntry.metadata[MIN_WIDTH_KEY] as? Dp ?: 0.dp,
                rightMinWidth = detailEntry.metadata[MIN_WIDTH_KEY] as? Dp ?: 0.dp,
                iproc = iproc,
            )
        }
        return null
    }

    /**
     * Calculates the scene to display when the last entry is a list pane.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param listEntry The navigation entry for the list pane.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateListScene(entries: List<NavEntry<T>>, listEntry: NavEntry<T>) : Scene<T>? {
        if (listEntry.metadata[PLACEHOLDER_KEY] != null && windowSizeClass.isWidthAtLeastMedium) {
            return TwoPaneScene(
                key = listEntry.contentKey,
                applyE2ePaddings = listEntry.metadata[E2E_KEY] as? Boolean ?: false,
                previousEntries = entries.dropLast(1),
                leftEntry = listEntry,
                placeholder = listEntry.metadata[PLACEHOLDER_KEY] as? (@Composable () -> Unit) ?: {},
                resizeable = listEntry.metadata[RESIZEABLE_KEY] as? Boolean ?: false,
                sliderMinPercent = listEntry.metadata[MIN_SLIDER_KEY] as? Float ?: DEFAULT_SLIDER_MIN_PERCENT,
                sliderMaxPercent = DEFAULT_SLIDER_MAX_PERCENT,
                leftPercent = listEntry.metadata[PERCENT_KEY] as? Float ?: DEFAULT_LEFT_PERCENT,
                leftMinWidth = listEntry.metadata[MIN_WIDTH_KEY] as? Dp ?: 0.dp,
                rightType = GcPaneType.PLACEHOLDER,
                iproc = iproc,
            )
        }
        return null
    }

    /**
     * Calculates the scene to display when the last entry is a flip pane.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param flipEntry The navigation entry for the flip pane.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateFlipScene(entries: List<NavEntry<T>>, flipEntry: NavEntry<T>) : Scene<T>? {
        val otherEntry = entries.dropLast(1).lastOrNull()

        if (otherEntry != null) {
            return FlipPaneScene(
                key = otherEntry.contentKey,
                previousEntries = entries.dropLast(2), 
                firstEntry = otherEntry,
                secondEntry = flipEntry,
                bottomPercent = flipEntry.metadata[BOTTOM_PERCENT_KEY] as? Float ?: DEFAULT_FLIP_BOTTOM_PERCENT,
                rightPercent = flipEntry.metadata[RIGHT_PERCENT_KEY] as? Float ?: DEFAULT_FLIP_RIGHT_PERCENT,
                applyE2ePaddings = flipEntry.metadata[E2E_KEY] as? Boolean ?: false,
            )
        }
        return null
    }

    /**
     * Calculates the scene to display when the last entry is a dialog pane.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param dialogEntry The navigation entry for the dialog pane.
     * @param onBack Callback triggered when navigating back.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateDialogScene(entries: List<NavEntry<T>>, dialogEntry: NavEntry<T>, onBack: () -> Unit) : Scene<T>? {
        val otherEntry = entries.dropLast(1).lastOrNull()

        if (otherEntry != null) {
            return DialogPaneScene(
                key = otherEntry.contentKey,
                previousEntries = entries.dropLast(2), 
                bottomEntry = otherEntry,
                dialogEntry = dialogEntry,
                onBack = onBack,
                applyE2ePaddings = dialogEntry.metadata[E2E_KEY] as? Boolean ?: false,
                dialogBackButton = dialogEntry.metadata[CLOSEICON_KEY] as? Boolean ?: false,
                scrim = dialogEntry.metadata[SCRIM_KEY] as? Boolean ?: true,
            )
        }
        return null
    }

    /**
     * Calculates the scene to display when the last entry is a bottom sheet pane.
     *
     * @param entries The list of navigation entries in the backstack.
     * @param bottomSheetEntry The navigation entry for the bottom sheet pane.
     * @param onBack Callback triggered when navigating back.
     * @return The calculated scene, or null if no scene could be calculated.
     */
    fun calculateBottomSheetScene(entries: List<NavEntry<T>>, bottomSheetEntry: NavEntry<T>, onBack: () -> Unit) : Scene<T>? {
        var cnt = 1
        var otherEntry:  NavEntry<T>?

        while (true) {
            otherEntry = entries.dropLast(cnt).lastOrNull()
            if (otherEntry == null)
                return null
            if (!otherEntry.metadata.containsKey(BOTTOMSHEET_KEY))
                break
            cnt++
        }

        return BottomSheetPaneScene(
            key = otherEntry.contentKey,
            previousEntries = entries.dropLast(2), 
            mainEntry = otherEntry,
            bottomSheetEntry = bottomSheetEntry,
            mediumScreen = windowSizeClass.isWidthAtLeastMedium,
            onBack = onBack,
            applyE2ePaddings = bottomSheetEntry.metadata[E2E_KEY] as? Boolean ?: false,
            bottomSheetBackButton = bottomSheetEntry.metadata[CLOSEICON_KEY] as? Boolean ?: false,
            scrim = bottomSheetEntry.metadata[SCRIM_KEY] as? Boolean ?: true,
        )
    }
}

/**
 * Obtains the back button visibility status from the current local adaptive information.
 *
 * @return True if the back button should be visible, false otherwise.
 */
@Composable
fun backButtonVisibility() = LocalGcAdaptiveInfo.current.backButtonVisibility

enum class GcPanePosition { LEFT, RIGHT, CENTER, UP, DOWN, NONE }
enum class GcPaneType { LIST, DETAIL, EXTRA, PLACEHOLDER, STACKABLE, BOTTOMSHEET, DIALOG, FLIP, NONE }
enum class GcAdaptiveScaffoldState { EXPANDED, NOT_EXPANDED, NONE }
data class GcAdaptiveInfo(
    val panePosition: GcPanePosition = GcPanePosition.NONE,
    val type: GcPaneType = GcPaneType.NONE,
    val backButtonVisibility: Boolean = true,
    val pane: Int = 1,
    val stackPosition: Int = 0,
    val adaptiveScaffoldState: GcAdaptiveScaffoldState = GcAdaptiveScaffoldState.NONE,
)

val LocalGcAdaptiveInfo = compositionLocalOf { GcAdaptiveInfo() }

/**
 * Remembers a [GcSceneStrategy] instance across recompositions.
 *
 * @param T The type of keys used in the backstack.
 * @return A remembered [GcSceneStrategy] instance.
 */
@Composable
fun <T : Any> rememberGcSceneStrategy(): GcSceneStrategy<T> {
    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val iproc = remember { SceneStrategyIntentProcessor() }

    return remember(windowSizeClass) {
        GcSceneStrategy(
            windowSizeClass = windowSizeClass,
            iproc = iproc,
        )
    }
}

private val WindowSizeClass.isWidthAtLeastMedium: Boolean
    get() = this.windowWidthSizeClass == WindowWidthSizeClass.MEDIUM ||
            this.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

private val WindowSizeClass.isWidthAtLeastExpanded: Boolean
    get() = this.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

private const val DEFAULT_LEFT_PERCENT = 0.3f
private const val DEFAULT_CENTER_PERCENT = 0.35f
private const val DEFAULT_RIGHT_PERCENT = 0.35f
private const val DEFAULT_FLIP_RIGHT_PERCENT = 0.5f
private const val DEFAULT_FLIP_BOTTOM_PERCENT = 0.5f
private const val DEFAULT_DETAIL_PERCENT = 0.7f
private const val DEFAULT_SLIDER_MIN_PERCENT = 0.2f
private const val DEFAULT_SLIDER_MAX_PERCENT = 0.8f
