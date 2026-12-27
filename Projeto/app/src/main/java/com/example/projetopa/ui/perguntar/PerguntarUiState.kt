package com.example.projetopa.ui.perguntar

import com.example.projetopa.data.model.ChatMessage

data class PerguntarUiState(
    val patientName: String = "Maria",
    val patientInitial: String = "M",
    val messages: List<ChatMessage> = emptyList(),
    val quickPrompts: List<String> = listOf(
        "Como tomar a medicação?",
        "Qual a próxima consulta?",
        "Quem é o meu cuidador?"
    ),
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)
