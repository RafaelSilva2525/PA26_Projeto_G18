package com.example.projetopa.ui.crianca

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.PerfilRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CriancaHomeUiState(
    val childName: String = "Criança",
    val childInitial: String = "C",
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)

@HiltViewModel
class CriancaHomeViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val progresso: ProgressoCriancaRepository
) : ViewModel() {

    val uiState: StateFlow<CriancaHomeUiState> = combine(
        perfilRepository.currentProfileFlow,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
    ) { profile, isAudio, isLarge ->
        CriancaHomeUiState(profile.name, profile.initial, isAudio, isLarge)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), CriancaHomeUiState())

    val concluidos: StateFlow<Set<String>> = combine(
        perfilRepository.currentProfileFlow,
        progresso.alteracoes
    ) { profile, _ ->
        progresso.concluidos("${profile.id}")
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    fun concluir(guiaId: String) {
        viewModelScope.launch {
            val profile = perfilRepository.currentProfileFlow.first()
            progresso.concluir("${profile.id}", guiaId)
        }
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}