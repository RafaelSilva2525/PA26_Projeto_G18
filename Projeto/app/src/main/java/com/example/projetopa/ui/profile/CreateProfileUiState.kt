package com.example.projetopa.ui.profile

import com.example.projetopa.data.db.enums.TipoPerfil

data class CreateProfileUiState(
    val name: String = "",
    val selectedTipo: TipoPerfil = TipoPerfil.UTENTE,
    val isLoading: Boolean = false
)
