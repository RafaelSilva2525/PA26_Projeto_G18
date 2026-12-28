package com.example.projetopa.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.PerfilRepository
import com.example.projetopa.data.repository.PlanoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val planoRepository: PlanoRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        perfilRepository.currentProfileFlow,
        planoRepository.morningMedication,
        planoRepository.schedule,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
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
        planoRepository.confirmMorningMedication()
    }

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
