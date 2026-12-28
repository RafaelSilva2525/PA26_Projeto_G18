package com.example.projetopa.ui.medication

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
class MedicationViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val planoRepository: PlanoRepository
) : ViewModel() {

    val uiState: StateFlow<MedicationUiState> = combine(
        perfilRepository.currentProfileFlow,
        planoRepository.medications,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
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
        planoRepository.confirmMorningMedication()
    }

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
