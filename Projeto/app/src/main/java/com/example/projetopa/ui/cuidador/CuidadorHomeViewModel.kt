package com.example.projetopa.ui.cuidador

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.data.model.MedicationItem
import com.example.projetopa.data.model.PatientProfile
import com.example.projetopa.data.model.ScheduleItem
import com.example.projetopa.data.repository.PerfilRepository
import com.example.projetopa.data.repository.PlanoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class CuidadorHomeUiState(
    val caregiverName: String = "Ana",
    val caregiverInitial: String = "A",
    val patients: List<PerfilEntity> = emptyList(),
    val selectedPatient: PerfilEntity? = null,
    val morningMedicationConfirmed: Boolean = false,
    val morningMedicationStatusText: String = "Medicação da manhã pendente (08:00)",
    val pendingScheduleCount: Int = 0,
    val isAudioSpeaking: Boolean = false,
    val isLargeFont: Boolean = false
)

@HiltViewModel
class CuidadorHomeViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val planoRepository: PlanoRepository
) : ViewModel() {

    private val selectedPatientId = MutableStateFlow<Long?>(null)

    val uiState: StateFlow<CuidadorHomeUiState> = combine(
        perfilRepository.currentProfileFlow,
        perfilRepository.allProfilesFlow,
        selectedPatientId,
        planoRepository.morningMedication,
        planoRepository.schedule,
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
    ) { values ->
        val profile = values[0] as PatientProfile
        @Suppress("UNCHECKED_CAST")
        val allProfiles = values[1] as List<PerfilEntity>
        val chosenId = values[2] as Long?
        val morningMed = values[3] as MedicationItem
        @Suppress("UNCHECKED_CAST")
        val schedule = values[4] as List<ScheduleItem>
        val isAudio = values[5] as Boolean
        val isLarge = values[6] as Boolean

        // Include both UTENTE and CRIANCA (or swap to allProfiles.filter { it.tipo != TipoPerfil.CUIDADOR })
        val selectablePatients = allProfiles.filter { perfil ->
            perfil.tipo == TipoPerfil.UTENTE || perfil.tipo == TipoPerfil.CRIANCA
        }.ifEmpty {
            allProfiles.filter { it.tipo != TipoPerfil.CUIDADOR }
        }

        val activePatient = selectablePatients.firstOrNull { it.id == chosenId }
            ?: selectablePatients.firstOrNull()

        val statusText = if (morningMed.isConfirmed) {
            morningMed.timeText
        } else {
            "Medicação da manhã pendente · ${morningMed.timeText}"
        }

        CuidadorHomeUiState(
            caregiverName = profile.name,
            caregiverInitial = profile.initial,
            patients = selectablePatients,
            selectedPatient = activePatient,
            morningMedicationConfirmed = morningMed.isConfirmed,
            morningMedicationStatusText = statusText,
            pendingScheduleCount = schedule.count { !it.isCompleted },
            isAudioSpeaking = isAudio,
            isLargeFont = isLarge
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CuidadorHomeUiState()
    )

    fun selectPatient(patientId: Long) {
        selectedPatientId.value = patientId
    }

    fun toggleAudio() {
        perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() {
        perfilRepository.toggleLargeFont()
    }
}