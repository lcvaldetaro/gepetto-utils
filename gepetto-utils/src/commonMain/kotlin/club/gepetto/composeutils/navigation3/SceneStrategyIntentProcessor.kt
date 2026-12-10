package club.gepetto.composeutils.navigation3

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import club.gepetto.circum.CircumEffect
import club.gepetto.circum.CircumIntentProcessor

class SceneStrategyIntentProcessor  : CircumIntentProcessor<SceneStrategyState, SceneStrategyIntent, CircumEffect>() {
    /**
     * Processes incoming navigation intents to update the scene strategy state.
     *
     * @param intent The intent to be processed.
     * @param state The current state before processing.
     */
    override fun onIntentCommand(intent: SceneStrategyIntent, state: SceneStrategyState?) {
        when (intent) {
            is SceneStrategyIntent.SaveSliders -> {
                setState {
                    SceneStrategyState.Saved(
                        if (intent.leftSliderPos > 0.dp) intent.leftSliderPos else (state as SceneStrategyState.Saved).leftSliderPos,
                        if (intent.rightSliderPos > 0.dp) intent.rightSliderPos else (state as SceneStrategyState.Saved).rightSliderPos,
                    )
                }
            }
        }
    }
}

sealed interface SceneStrategyState {
    data class Saved(
        val leftSliderPos: Dp = 0.dp,
        val rightSliderPos: Dp = 0.dp,
    ) : SceneStrategyState
}

sealed interface SceneStrategyIntent {
    data class SaveSliders(
        val leftSliderPos: Dp = 0.dp,
        val rightSliderPos: Dp = 0.dp,
    ) : SceneStrategyIntent
}

