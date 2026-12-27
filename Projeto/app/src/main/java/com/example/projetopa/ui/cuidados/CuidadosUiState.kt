package com.example.projetopa.ui.cuidados

data class CareGuideCardItem(
    val id: String,
    val title: String,
    val description: String
)

data class CuidadosUiState(
    val patientName: String = "Maria",
    val patientInitial: String = "M",
    val continueTitle: String = "Limpar e desinfetar a ferida",
    val continueStepText: String = "Passo 3 de 6",
    val continueProgressFraction: Float = 0.5f,
    val careGuides: List<CareGuideCardItem> = listOf(
        CareGuideCardItem("pos_op", "Pós-operatório", "Antes e depois da cirurgia"),
        CareGuideCardItem("desinfetar", "Desinfetar feridas", "Limpar, proteger, vigiar"),
        CareGuideCardItem("queda", "Risco de queda", "Casa segura e exercícios"),
        CareGuideCardItem("em_casa", "Cuidados em casa", "Higiene, posição, alimentação")
    ),
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)
