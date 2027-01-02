package com.example.projetopa.ui.cuidador

import com.example.projetopa.data.db.entity.PerfilEntity

data class ItemDoDia(
    val tarefaId: Long,
    val hora: String,
    val titulo: String,
    val detalhe: String
)

data class CuidadorHomeUiState(
    val isLoading: Boolean = false,
    val caregiverName: String = "",
    val caregiverInitial: String = "",
    val utentes: List<PerfilEntity> = emptyList(),
    val selecionado: PerfilEntity? = null,
    val semCuidador: List<PerfilEntity> = emptyList(),
    val porConfirmar: List<ItemDoDia> = emptyList(),
    val porFazer: List<ItemDoDia> = emptyList(),
    val feitas: List<ItemDoDia> = emptyList(),
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false,
    val altoContraste: Boolean = false
)
