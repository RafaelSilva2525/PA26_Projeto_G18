package com.example.projetopa.ui.ajuda

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.repository.PerfilRepository
import com.example.projetopa.data.repository.PlanoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class AjudaViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val planoRepository: PlanoRepository
) : ViewModel() {

    private val _isAlertSent = MutableStateFlow(false)
    private val _alertMessage = MutableStateFlow("")

    private val _alertState = combine(_isAlertSent, _alertMessage) { alertSent, alertMsg ->
        Pair(alertSent, alertMsg)
    }

    val uiState: StateFlow<AjudaUiState> = combine(
        perfilRepository.currentProfileFlow,
        planoRepository.contacts,
        _alertState,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
    ) { profile, contacts, alert, isAudio, isLarge ->
        AjudaUiState(
            patientName = profile.name,
            patientInitial = profile.initial,
            contacts = contacts,
            isAlertSent = alert.first,
            alertMessage = alert.second,
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AjudaUiState()
    )

    fun sendCaregiverAlert() {
        _isAlertSent.value = true
        _alertMessage.value = "Alerta de apoio enviado para Ana Silva às 14:22!"
    }

    fun dismissAlert() {
        _isAlertSent.value = false
        _alertMessage.value = ""
    }

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}
