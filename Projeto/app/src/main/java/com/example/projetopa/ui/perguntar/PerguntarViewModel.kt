package com.example.projetopa.ui.perguntar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.HealthcareRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class PerguntarViewModel(
    private val repository: HealthcareRepository = HealthcareRepository.instance
) : ViewModel() {

    val uiState: StateFlow<PerguntarUiState> = combine(
        repository.patientProfile,
        repository.chatMessages,
        repository.isAudioSpeaking,
        repository.isLargeFontEnabled
    ) { profile, messages, isAudio, isLarge ->
        PerguntarUiState(
            patientName = profile.name,
            patientInitial = profile.initial,
            messages = messages,
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PerguntarUiState()
    )

    fun sendMessage(text: String) {
        repository.sendQuestion(text)
    }

    fun toggleAudio() {
        repository.toggleAudioReading()
    }

    fun toggleFontScale() {
        repository.toggleLargeFont()
    }
}
