package com.example.projetopa.ui.perguntar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.ConteudoRepository
import com.example.projetopa.data.repository.PerfilRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class PerguntarViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val conteudoRepository: ConteudoRepository
) : ViewModel() {

    val uiState: StateFlow<PerguntarUiState> = combine(
        perfilRepository.currentProfileFlow,
        conteudoRepository.chatMessages,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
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
        conteudoRepository.sendQuestion(text)
    }

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
