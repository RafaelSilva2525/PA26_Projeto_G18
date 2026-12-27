package com.example.projetopa.ui.cuidados

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.HealthcareRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class CuidadosViewModel(
    private val repository: HealthcareRepository = HealthcareRepository.instance
) : ViewModel() {

    val uiState: StateFlow<CuidadosUiState> = combine(
        repository.patientProfile,
        repository.isAudioSpeaking,
        repository.isLargeFontEnabled
    ) { profile, isAudio, isLarge ->
        CuidadosUiState(
            patientName = profile.name,
            patientInitial = profile.initial,
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CuidadosUiState()
    )

    fun toggleAudio() {
        repository.toggleAudioReading()
    }

    fun toggleFontScale() {
        repository.toggleLargeFont()
    }
}
