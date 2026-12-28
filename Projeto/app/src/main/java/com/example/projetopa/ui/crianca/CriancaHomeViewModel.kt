package com.example.projetopa.ui.crianca

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.PerfilRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class CriancaHomeUiState(
    val childName: String = "Criança",
    val childInitial: String = "C",
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)

@HiltViewModel
class CriancaHomeViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository
) : ViewModel() {

    val uiState: StateFlow<CriancaHomeUiState> = combine(
        perfilRepository.currentProfileFlow,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
    ) { profile, isAudio, isLarge ->
        CriancaHomeUiState(
            childName = profile.name,
            childInitial = profile.initial,
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CriancaHomeUiState()
    )

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
