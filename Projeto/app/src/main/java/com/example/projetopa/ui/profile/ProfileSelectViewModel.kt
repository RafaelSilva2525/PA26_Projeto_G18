package com.example.projetopa.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.repository.PerfilRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ProfileSelectViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository
) : ViewModel() {

    val uiState: StateFlow<ProfileSelectUiState> = perfilRepository.allProfilesFlow.map { list ->
        ProfileSelectUiState(profiles = list)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ProfileSelectUiState(isLoading = true)
    )

    fun selectProfile(perfil: PerfilEntity) {
        perfilRepository.selectPerfil(perfil.id)
    }
}
