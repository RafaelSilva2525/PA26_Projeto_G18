package com.example.projetopa.data.repository

import com.example.projetopa.data.db.dao.PerfilDao
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.data.model.PatientProfile
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

@OptIn(ExperimentalCoroutinesApi::class)
@Singleton
class PerfilRepository @Inject constructor(
    private val perfilDao: PerfilDao
) {
    private val _isAudioSpeaking = MutableStateFlow(false)
    val isAudioSpeaking: StateFlow<Boolean> = _isAudioSpeaking.asStateFlow()

    private val _isLargeFontManualToggle = MutableStateFlow<Boolean?>(null)
    private val _selectedPerfilId = MutableStateFlow<Long?>(null)

    val allProfilesFlow: Flow<List<PerfilEntity>> =
        perfilDao.getAllPerfis().distinctUntilChanged()

    val activePerfilEntityFlow: Flow<PerfilEntity?> = _selectedPerfilId
        .flatMapLatest { id ->
            if (id != null) perfilDao.getPerfilById(id) else perfilDao.getFirstPerfil()
        }
        .distinctUntilChanged()

    val isLargeFontEnabled: Flow<Boolean> = combine(
        activePerfilEntityFlow,
        _isLargeFontManualToggle
    ) { entity, manualToggle ->
        manualToggle ?: ((entity?.tamanhoLetra ?: 18) > 20)
    }.distinctUntilChanged()

    val currentProfileFlow: Flow<PatientProfile> = activePerfilEntityFlow
        .map { entity ->
            if (entity != null) {
                val firstName = entity.nome.split(" ").firstOrNull().orEmpty()
                PatientProfile(
                    id = entity.id.toString(),
                    name = firstName,
                    initial = firstName.take(1).uppercase(),
                    greetingName = firstName
                )
            } else {
                PatientProfile()
            }
        }
        .distinctUntilChanged()

    fun selectPerfil(id: Long) {
        _selectedPerfilId.value = id
    }

    suspend fun createPerfil(nome: String, tipo: TipoPerfil): Long {
        val newEntity = PerfilEntity(
            nome = nome,
            tipo = tipo,
            tamanhoLetra = if (tipo == TipoPerfil.UTENTE) 18 else 16,
            altoContraste = false
        )
        val insertedId = perfilDao.insertPerfil(newEntity)
        _selectedPerfilId.value = insertedId
        return insertedId
    }

    fun utentesDoCuidador(cuidadorId: Long): Flow<List<PerfilEntity>> =
        perfilDao.getUtentesDoCuidador(cuidadorId)

    /** Cria um utente ligado ao cuidador, sem mudar o perfil ativo. */
    suspend fun criarUtente(nome: String, cuidadorId: Long): Long =
        perfilDao.insertPerfil(
            PerfilEntity(nome = nome, tipo = TipoPerfil.UTENTE, cuidadorId = cuidadorId)
        )

    suspend fun associarUtente(utenteId: Long, cuidadorId: Long) {
        val utente = perfilDao.getPerfilByIdSync(utenteId) ?: return
        perfilDao.updatePerfil(utente.copy(cuidadorId = cuidadorId))
    }

    suspend fun definirAltoContraste(perfilId: Long, ativo: Boolean) {
        val perfil = perfilDao.getPerfilByIdSync(perfilId) ?: return
        perfilDao.updatePerfil(perfil.copy(altoContraste = ativo))
    }

    fun toggleAudioReading() {
        _isAudioSpeaking.value = !_isAudioSpeaking.value
    }

    fun toggleLargeFont() {
        val currentManual = _isLargeFontManualToggle.value ?: false
        _isLargeFontManualToggle.value = !currentManual
    }
}