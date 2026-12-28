package com.example.projetopa.ui.meudia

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
class MeuDiaViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val planoRepository: PlanoRepository
) : ViewModel() {

    val uiState: StateFlow<MeuDiaUiState> = combine(
        perfilRepository.currentProfileFlow,
        planoRepository.schedule,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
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
        planoRepository.toggleScheduleItem(id)
    }

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
