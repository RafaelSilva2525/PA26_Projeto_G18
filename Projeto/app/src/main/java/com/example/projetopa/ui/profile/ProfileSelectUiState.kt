package com.example.projetopa.ui.profile

import com.example.projetopa.data.db.entity.PerfilEntity

data class ProfileSelectUiState(
    val profiles: List<PerfilEntity> = emptyList(),
    val isLoading: Boolean = false
)
