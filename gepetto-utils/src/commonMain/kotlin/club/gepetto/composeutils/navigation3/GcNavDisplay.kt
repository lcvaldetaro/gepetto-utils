package club.gepetto.composeutils.navigation3

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavEntryDecorator
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.scene.Scene
import androidx.navigation3.scene.SceneStrategy
import androidx.navigation3.scene.SinglePaneSceneStrategy
import androidx.navigation3.ui.NavDisplay
import androidx.navigationevent.NavigationEvent

/**
 * A navigation display wrapper that automatically configures decorators and transitions.
 *
 * @param KEY The key type for navigation entries.
 * @param backStack The list of navigation keys representing the backstack.
 * @param onBack Callback triggered when navigating back.
 * @param modifier The modifier to apply to the layout.
 * @param contentAlignment The alignment for content inside the display.
 * @param sizeTransform Size transform animation specification.
 * @param sharedTransitionScope Shared transition scope if shared elements are used.
 * @param transitionSpec Custom content transition specification.
 * @param popTransitionSpec Custom pop transition specification.
 * @param predictivePopTransitionSpec Custom predictive pop transition specification.
 * @param entryDecorators The decorators to apply to each navigation entry.
 * @param sceneStrategies Custom list of scene strategies.
 * @param sceneStrategy A custom scene strategy to apply.
 * @param entryProvider Provider function that maps keys to navigation entries.
 */
@Composable
fun <KEY : Any>GcNavDisplay(
    backStack: List<KEY>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    contentAlignment: Alignment = Alignment.TopStart,
    sizeTransform: SizeTransform? = null,
    sharedTransitionScope: SharedTransitionScope? = null,
    transitionSpec: AnimatedContentTransitionScope<Scene<KEY>>.() -> ContentTransform = gCrightTransitionSpec(),
    popTransitionSpec:  AnimatedContentTransitionScope<Scene<KEY>>.() -> ContentTransform = gCleftTransitionSpec(),
    predictivePopTransitionSpec: AnimatedContentTransitionScope<Scene<KEY>>.(@NavigationEvent.SwipeEdge Int) -> ContentTransform = {
        // Slide in from left when navigating back
        slideInHorizontally(
            initialOffsetX = { -it },
            animationSpec = tween(1000)
        ) togetherWith slideOutHorizontally(
            targetOffsetX = { it },
            animationSpec = tween(1000)
        )
    },
    entryDecorators: List<NavEntryDecorator<KEY>> = listOf(
        rememberSaveableStateHolderNavEntryDecorator(),
        rememberViewModelStoreNavEntryDecorator(),
    ),
    sceneStrategies: List<SceneStrategy<KEY>>? = null,
    sceneStrategy: SceneStrategy<KEY>? = null,
    entryProvider: (key: KEY) -> NavEntry<KEY>,
) {
    val navigationEntries = rememberDecoratedNavEntries(
        backStack = backStack,
        entryDecorators = entryDecorators,
        entryProvider = entryProvider,
    )

    val strategyParameter =
        if (sceneStrategy != null)
            listOf(sceneStrategy)
        else
        if (sceneStrategies != null)
            sceneStrategies
        else
            listOf(SinglePaneSceneStrategy())

    SharedTransitionLayout {
        NavDisplay(
            modifier = modifier,
            entries = navigationEntries,
            sceneStrategies = strategyParameter,
            //sharedTransitionScope = sharedTransitionScope,
            contentAlignment = contentAlignment,
            sizeTransform = sizeTransform,
            transitionSpec = transitionSpec,
            popTransitionSpec = popTransitionSpec,
            predictivePopTransitionSpec = predictivePopTransitionSpec,
            onBack = onBack,
        )
    }
}

internal object Easing {
    val Decelerate = CubicBezierEasing(0f, 0.7f, 0.1f, 1f)
    val Accelerate = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
}

/**
 * Creates an enter transition spec for sliding content in the specified direction.
 *
 * @param direction The slide direction for entering content.
 * @return The combined enter transition.
 */
internal fun AnimatedContentTransitionScope<*>.enterTransitionSpec(direction: AnimatedContentTransitionScope.SlideDirection) = fadeIn(
    animationSpec = tween(
        delayMillis = 150,
        durationMillis = 300,
        easing = Easing.Decelerate,
    ),
) + slideIntoContainer(
    towards = direction,
    animationSpec = tween(
        durationMillis = 150 + 300,
        easing = Easing.Decelerate,
    ),
    initialOffset = { it }
)

/**
 * Creates an exit transition spec for sliding content in the specified direction.
 *
 * @param direction The slide direction for exiting content.
 * @return The combined exit transition.
 */
internal fun AnimatedContentTransitionScope<*>.exitTransitionSpec(direction: AnimatedContentTransitionScope.SlideDirection) = fadeOut(
    animationSpec = tween(
        durationMillis = 300,
        easing = Easing.Accelerate,
    ),
) + slideOutOfContainer(
    towards = direction,
    animationSpec = tween(
        durationMillis = 150 + 300,
        easing = Easing.Accelerate,
    ),
    targetOffset = { it }
)

/**
 * Generates the standard content transition specification for entering to the left.
 *
 * @return The content transform function.
 */
internal fun <T:Any>gCtransitionSpec(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    ContentTransform(
        targetContentEnter = enterTransitionSpec(AnimatedContentTransitionScope.SlideDirection.Left),
        initialContentExit = exitTransitionSpec(AnimatedContentTransitionScope.SlideDirection.Left),
    )
}

/**
 * Generates the standard content transition specification for popping (entering to the right).
 *
 * @return The content transform function.
 */
internal fun <T:Any>gCpopTransitionSpec(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    ContentTransform(
        targetContentEnter = enterTransitionSpec(AnimatedContentTransitionScope.SlideDirection.Right),
        initialContentExit = exitTransitionSpec(AnimatedContentTransitionScope.SlideDirection.Right),
    )
}

/**
 * Generates a transition specification for sliding in from the right.
 *
 * @return The content transform function.
 */
fun <T:Any>gCrightTransitionSpec(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform =  {
    // Slide in from right when navigating forward
    slideInHorizontally(
        initialOffsetX = { it },
        animationSpec = tween(1000)
    ) togetherWith slideOutHorizontally(
        targetOffsetX = { -it },
        animationSpec = tween(1000)
    )
}

/**
 * Generates a transition specification for sliding in from the left.
 *
 * @return The content transform function.
 */
internal fun <T:Any>gCleftTransitionSpec(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    // Slide in from left when navigating back
    slideInHorizontally(
        initialOffsetX = { -it },
        animationSpec = tween(1000)
    ) togetherWith slideOutHorizontally(
        targetOffsetX = { it },
        animationSpec = tween(1000)
    )
}

/**
* Fade-in transition for forward navigation.
* The target (new) screen fades in, while the initial (old) screen fades out.
*/
fun <T : Any> gCFadeInTransition(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    fadeIn(
        animationSpec = tween(500)
    ) togetherWith fadeOut(
        animationSpec = tween(500)
    )
}

/**
 * Fade-out transition for backward (pop) navigation.
 * Usually, for a "pop" fade, you might use the same logic or a slightly faster duration.
 */
fun <T : Any> gCPopFadeTransition(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    fadeIn(
        animationSpec = tween(300)
    ) togetherWith fadeOut(
        animationSpec = tween(300)
    )
}

/**
 * Generates a transition specification for predictive back gestures.
 *
 * @return The content transform function.
 */
internal fun <T:Any>gCPredictiveTransition(): AnimatedContentTransitionScope<Scene<T>>.() -> ContentTransform = {
    // Slide in from left when navigating back
    slideInHorizontally(
        initialOffsetX = { -it },
        animationSpec = tween(1000)
    ) togetherWith slideOutHorizontally(
        targetOffsetX = { it },
        animationSpec = tween(1000)
    )
}

val gCNoTransitionSpec = { EnterTransition.None togetherWith ExitTransition.None }

val gCSlideRightTransitionSpec = {
    // Slide in from right when navigating forward
    slideInHorizontally(
        initialOffsetX = { it },
        animationSpec = tween(1000)
    ) togetherWith slideOutHorizontally(
        targetOffsetX = { -it },
        animationSpec = tween(1000)
    )
}

val gCSlideLeftTransitionSpec = {
    // Slide in from left when navigating back
    slideInHorizontally(
        initialOffsetX = { -it },
        animationSpec = tween(1000)
    ) togetherWith slideOutHorizontally(
        targetOffsetX = { it },
        animationSpec = tween(1000)
    )
}

val gcFadeInTransitionSpec = {
    fadeIn(
        animationSpec = tween(500)
    ) togetherWith fadeOut(
        animationSpec = tween(500)
    )
}

val gCFadeOutTransitionSpec = {
    fadeIn(
        animationSpec = tween(300)
    ) togetherWith fadeOut(
        animationSpec = tween(300)
    )
}
