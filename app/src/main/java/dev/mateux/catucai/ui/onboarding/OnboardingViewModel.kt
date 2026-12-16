package dev.mateux.catucai.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.mateux.catucai.data.scale.ScaleSource
import dev.mateux.catucai.model.ScaleReading
import dev.mateux.catucai.model.ScaleState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class OnboardingUiState(
    val scale: ScaleState = ScaleState.Idle,
    val reading: ScaleReading? = null,
    val log: List<String> = emptyList(),
)

class OnboardingViewModel(private val scale: ScaleSource, private val markDone: () -> Unit) : ViewModel() {
    val uiState: StateFlow<OnboardingUiState> = combine(scale.state, scale.reading, scale.log, ::OnboardingUiState)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), OnboardingUiState(scale.state.value, scale.reading.value))

    fun retry() {
        scale.stop()
        scale.start()
    }

    fun finish() = markDone()
}
