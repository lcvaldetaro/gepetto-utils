package club.gepetto.composeutils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.saveable.rememberSaveable
import kotlinx.coroutines.CoroutineScope
import kotlin.concurrent.atomics.AtomicBoolean
import kotlin.concurrent.atomics.ExperimentalAtomicApi

/**
 * Runs a side effect exactly once when the composable is first initialized, surviving recompositions.
 *
 * @param lambdaBlock The suspend function block to run.
 */
@OptIn(ExperimentalAtomicApi::class)
@Composable
fun GcInitialEffect(lambdaBlock: suspend CoroutineScope.() -> Unit) {
    val isInitialized = rememberSaveable { AtomicBoolean(false) }
    LaunchedEffect(Unit) {
        if (!isInitialized.exchange(true)) {
            lambdaBlock()
        }
    }
}
