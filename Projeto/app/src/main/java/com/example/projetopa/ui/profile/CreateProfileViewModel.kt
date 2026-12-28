package com.example.projetopa.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.data.repository.PerfilRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateProfileViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CreateProfileUiState())
    val uiState: StateFlow<CreateProfileUiState> = _uiState.asStateFlow()

    fun updateName(name: String) {
        _uiState.update { it.copy(name = name) }
    }

    fun selectTipo(tipo: TipoPerfil) {
        _uiState.update { it.copy(selectedTipo = tipo) }
    }

    fun createProfile(onSuccess: (TipoPerfil) -> Unit) {
        val currentName = _uiState.value.name.trim()
        if (currentName.isEmpty()) return

        val currentTipo = _uiState.value.selectedTipo
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            perfilRepository.createPerfil(currentName, currentTipo)
            _uiState.update { it.copy(isLoading = false) }
            onSuccess(currentTipo)
        }
    }
}
