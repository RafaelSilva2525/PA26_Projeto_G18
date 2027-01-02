package com.example.projetopa.data.repository

import com.example.projetopa.data.db.dao.LembreteDao
import com.example.projetopa.data.db.dao.TarefaPlanoDao
import com.example.projetopa.data.db.entity.LembreteEntity
import com.example.projetopa.data.db.entity.TarefaPlanoEntity
import com.example.projetopa.data.model.CareItem
import com.example.projetopa.data.model.CaregiverContact
import com.example.projetopa.data.model.HealthMetric
import com.example.projetopa.data.model.MedicationItem
import com.example.projetopa.data.model.ScheduleItem
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Singleton
class PlanoRepository @Inject constructor(
    private val tarefaPlanoDao: TarefaPlanoDao,
    private val lembreteDao: LembreteDao
) {
    private val _morningMedication = MutableStateFlow(
        MedicationItem(
            id = "med_1",
            name = "Medicação da manhã",
            timeText = "8h00 · toque para confirmar",
            dosage = "1 Comprimido de Anti-hipertensivo + 1 Vitamina D",
            notes = "Tomar com um copo de água após a refeição.",
            isConfirmed = false
        )
    )
    val morningMedication: StateFlow<MedicationItem> = _morningMedication.asStateFlow()

    private val _medications = MutableStateFlow(
        listOf(
            MedicationItem("med_1", "Medicação da manhã", "8h00", "1x Anti-hipertensivo, 1x Vitamina D", "Após o pequeno-almoço", isConfirmed = false),
            MedicationItem("med_2", "Medicação da tarde", "14h00", "1x Protetor Gástrico", "Antes do lanche", isConfirmed = false),
            MedicationItem("med_3", "Medicação da noite", "21h00", "1x Colesterol", "Antes de deitar", isConfirmed = false)
        )
    )
    val medications: StateFlow<List<MedicationItem>> = _medications.asStateFlow()

    private val _schedule = MutableStateFlow(
        listOf(
            ScheduleItem("s1", "08h00", "Pequeno-almoço e Medicação", "Refeição", isCompleted = true),
            ScheduleItem("s2", "10h30", "Exercícios de mobilidade suave", "Saúde", isCompleted = true),
            ScheduleItem("s3", "13h00", "Almoço em família", "Refeição", isCompleted = true),
            ScheduleItem("s4", "15h00", "Caminhada com apoio", "Atividade física", isCompleted = false, isCurrentOrNext = true),
            ScheduleItem("s5", "18h00", "Lanche e Medicação da tarde", "Refeição", isCompleted = false),
            ScheduleItem("s6", "20h00", "Jantar", "Refeição", isCompleted = false)
        )
    )
    val schedule: StateFlow<List<ScheduleItem>> = _schedule.asStateFlow()

    private val _careItems = MutableStateFlow(
        listOf(
            CareItem("c1", "Tensão Arterial", "Medição das 09:00", "120/80 mmHg (Normal)", isCompleted = true),
            CareItem("c2", "Hidratação", "Meta de 1.5L diários", "1.0L consumido", isCompleted = false),
            CareItem("c3", "Exercícios de Alongamento", "15 minutos recomendados", "Concluído às 10:30", isCompleted = true),
            CareItem("c4", "Registo de Bem-Estar", "Avaliação diária de sintomas", "Pendente", isCompleted = false)
        )
    )
    val careItems: StateFlow<List<CareItem>> = _careItems.asStateFlow()

    private val _healthMetrics = MutableStateFlow(
        listOf(
            HealthMetric("h1", "Pressão Arterial", "120 / 80", "Normal", isNormal = true),
            HealthMetric("h2", "Frequência Cardíaca", "72 bpm", "Estável", isNormal = true),
            HealthMetric("h3", "Glicémia (Jejum)", "95 mg/dL", "Bom", isNormal = true)
        )
    )
    val healthMetrics: StateFlow<List<HealthMetric>> = _healthMetrics.asStateFlow()

    private val _contacts = MutableStateFlow(
        listOf(
            CaregiverContact("cnt1", "Ana Silva", "Filha / Cuidadora Principal", "912 345 678", isPrimary = true),
            CaregiverContact("cnt2", "Dr. António Rocha", "Médico de Família", "210 987 654", isPrimary = false),
            CaregiverContact("cnt3", "Enf.ª Teresa", "Apoio Domiciliário", "965 432 100", isPrimary = false)
        )
    )
    val contacts: StateFlow<List<CaregiverContact>> = _contacts.asStateFlow()

    fun confirmMorningMedication() {
        _morningMedication.update {
            it.copy(isConfirmed = true, timeText = "Confirmado às 8h05 ✓")
        }
        _medications.update { list ->
            list.map { if (it.id == "med_1") it.copy(isConfirmed = true) else it }
        }
    }

    fun toggleScheduleItem(id: String) {
        _schedule.update { list ->
            list.map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }

    fun toggleCareItem(id: String) {
        _careItems.update { list ->
            list.map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
        }
    }

    fun getTarefasForPerfil(perfilId: Long): Flow<List<TarefaPlanoEntity>> =
        tarefaPlanoDao.getTarefasForPerfil(perfilId)

    fun getTarefaById(id: Long): Flow<TarefaPlanoEntity?> =
        tarefaPlanoDao.getTarefaById(id)

    suspend fun saveTarefa(tarefa: TarefaPlanoEntity): Long =
        tarefaPlanoDao.insertTarefa(tarefa)

    fun getLembretesDoDia(perfilId: Long, inicio: Long, fim: Long): Flow<List<LembreteEntity>> =
        lembreteDao.getLembretesDoPerfil(perfilId, inicio, fim)
}