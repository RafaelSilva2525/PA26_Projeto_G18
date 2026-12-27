package com.example.projetopa.ui.medication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.HealthcareRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class MedicationViewModel(
    private val repository: HealthcareRepository = HealthcareRepository.instance
) : ViewModel() {

    val uiState: StateFlow<MedicationUiState> = combine(
        repository.patientProfile,
        repository.medications,
        repository.isAudioSpeaking,
        repository.isLargeFontEnabled
    ) { profile, meds, isAudio, isLarge ->
        MedicationUiState(
            patientName = profile.name,
            patientInitial = profile.initial,
            medications = meds,
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MedicationUiState()
    )

    fun confirmMedication() {
        repository.confirmMorningMedication()
    }

    fun toggleAudio() {
        repository.toggleAudioReading()
    }

    fun toggleFontScale() {
        repository.toggleLargeFont()
    }
}
