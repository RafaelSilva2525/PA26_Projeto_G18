package com.example.projetopa.ui.ajuda

import com.example.projetopa.data.model.CaregiverContact

data class AjudaUiState(
    val patientName: String = "Maria",
    val patientInitial: String = "M",
    val contacts: List<CaregiverContact> = emptyList(),
    val isAlertSent: Boolean = false,
    val alertMessage: String = "",
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)
