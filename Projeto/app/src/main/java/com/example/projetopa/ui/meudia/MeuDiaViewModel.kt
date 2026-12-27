package com.example.projetopa.ui.meudia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.HealthcareRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class MeuDiaViewModel(
    private val repository: HealthcareRepository = HealthcareRepository.instance
) : ViewModel() {

    val uiState: StateFlow<MeuDiaUiState> = combine(
        repository.patientProfile,
        repository.schedule,
        repository.isAudioSpeaking,
        repository.isLargeFontEnabled
    ) { profile, schedule, isAudio, isLarge ->
        MeuDiaUiState(
            patientName = profile.name,
            patientInitial = profile.initial,
            dateText = profile.currentDateText,
            items = schedule,
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = MeuDiaUiState()
    )

    fun toggleScheduleItem(id: String) {
        repository.toggleScheduleItem(id)
    }

    fun toggleAudio() {
        repository.toggleAudioReading()
    }

    fun toggleFontScale() {
        repository.toggleLargeFont()
    }
}
