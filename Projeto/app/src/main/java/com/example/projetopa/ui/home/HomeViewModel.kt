package com.example.projetopa.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.HealthcareRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    private val repository: HealthcareRepository = HealthcareRepository.instance
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        repository.patientProfile,
        repository.morningMedication,
        repository.schedule,
        repository.isAudioSpeaking,
        repository.isLargeFontEnabled
    ) { profile, medication, schedule, isAudio, isLarge ->
        val nextAct = schedule.firstOrNull { !it.isCompleted } ?: schedule.firstOrNull()
        HomeUiState(
            patientName = profile.name,
            patientInitial = profile.initial,
            greeting = "Bom dia, ${profile.greetingName}",
            dateText = profile.currentDateText,
            medicationTitle = medication.name,
            medicationTimeText = medication.timeText,
            isMedicationConfirmed = medication.isConfirmed,
            nextActivityTime = nextAct?.time ?: "15h00",
            nextActivityTitle = nextAct?.title ?: "Caminhada com apoio",
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState()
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
