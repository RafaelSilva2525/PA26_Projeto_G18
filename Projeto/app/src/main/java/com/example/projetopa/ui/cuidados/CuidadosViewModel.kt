package com.example.projetopa.ui.cuidados

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.ConteudoRepository
import com.example.projetopa.data.repository.PerfilRepository
import com.example.projetopa.data.repository.ProgressoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class CuidadosViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val progressoRepository: ProgressoRepository,
    private val conteudoRepository: ConteudoRepository
) : ViewModel() {

    val uiState: StateFlow<CuidadosUiState> = combine(
        perfilRepository.currentProfileFlow,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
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
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
