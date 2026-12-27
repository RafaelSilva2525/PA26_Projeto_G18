package com.example.projetopa.ui.medication

import com.example.projetopa.data.model.MedicationItem

data class MedicationUiState(
    val patientName: String = "Maria",
    val patientInitial: String = "M",
    val medications: List<MedicationItem> = emptyList(),
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)
