package com.example.projetopa.ui.meudia

import com.example.projetopa.data.model.ScheduleItem

data class MeuDiaUiState(
    val patientName: String = "Maria",
    val patientInitial: String = "M",
    val dateText: String = "Domingo, 13 de dezembro",
    val items: List<ScheduleItem> = emptyList(),
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)
