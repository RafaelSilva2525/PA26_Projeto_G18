package com.example.projetopa.ui.home

data class HomeUiState(
    val patientName: String = "Maria",
    val patientInitial: String = "M",
    val greeting: String = "Bom dia, Maria",
    val dateText: String = "Domingo, 13 de dezembro",
    val medicationTitle: String = "Medicação da manhã",
    val medicationTimeText: String = "8h00 · toque para confirmar",
    val isMedicationConfirmed: Boolean = false,
    val nextActivityTime: String = "15h00",
    val nextActivityTitle: String = "Caminhada com apoio",
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)
