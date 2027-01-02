package com.example.projetopa.ui.cuidador

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projetopa.data.db.entity.LembreteEntity
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.db.entity.TarefaPlanoEntity
import com.example.projetopa.data.db.enums.EstadoLembrete
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.data.db.enums.TipoTarefa
import com.example.projetopa.data.repository.PerfilRepository
import com.example.projetopa.data.repository.PlanoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private data class Dia(
    val porConfirmar: List<ItemDoDia> = emptyList(),
    val porFazer: List<ItemDoDia> = emptyList(),
    val feitas: List<ItemDoDia> = emptyList()
)

private data class Painel(
    val utentes: List<PerfilEntity>,
    val selecionado: PerfilEntity?,
    val dia: Dia
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class CuidadorHomeViewModel @Inject constructor(
    private val perfilRepository: PerfilRepository,
    private val planoRepository: PlanoRepository
) : ViewModel() {

    private val selectedId = MutableStateFlow<Long?>(null)
    private val cuidador = perfilRepository.activePerfilEntityFlow

    // Atualiza a cada minuto, para "por fazer" passar a "por confirmar"
    private val agora: Flow<Long> = flow {
        while (true) {
            emit(System.currentTimeMillis())
            delay(60_000)
        }
    }

    private val utentes: Flow<List<PerfilEntity>> = cuidador.flatMapLatest { perfil ->
        if (perfil?.tipo == TipoPerfil.CUIDADOR) {
            perfilRepository.utentesDoCuidador(perfil.id)
        } else {
            flowOf(emptyList())
        }
    }

    private val painel: Flow<Painel> = combine(utentes, selectedId) { lista, id ->
        lista to (lista.firstOrNull { it.id == id } ?: lista.firstOrNull())
    }.flatMapLatest { (lista, utente) ->
        val dia = if (utente == null) flowOf(Dia()) else diaDe(utente.id)
        dia.map { Painel(lista, utente, it) }
    }

    private val semCuidador = perfilRepository.allProfilesFlow.map { lista ->
        lista.filter { it.tipo != TipoPerfil.CUIDADOR && it.cuidadorId == null }
    }

    private val acessibilidade = combine(
        perfilRepository.isAudioSpeaking,
        perfilRepository.isLargeFontEnabled
    ) { audio, letra -> audio to letra }

    val uiState: StateFlow<CuidadorHomeUiState> = combine(
        cuidador, painel, semCuidador, acessibilidade
    ) { perfil, p, livres, (audio, letra) ->
        val nome = perfil?.nome?.substringBefore(" ").orEmpty()
        CuidadorHomeUiState(
            caregiverName = nome,
            caregiverInitial = nome.take(1).uppercase(),
            utentes = p.utentes,
            selecionado = p.selecionado,
            semCuidador = livres,
            porConfirmar = p.dia.porConfirmar,
            porFazer = p.dia.porFazer,
            feitas = p.dia.feitas,
            isAudioSpeaking = audio,
            isLargeFont = letra,
            altoContraste = perfil?.altoContraste ?: false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CuidadorHomeUiState(isLoading = true)
    )

    private fun diaDe(perfilId: Long): Flow<Dia> = agora.flatMapLatest { momento ->
        val inicio = Calendar.getInstance().apply {
            timeInMillis = momento
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val fim = (inicio.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, 1) }

        combine(
            planoRepository.getTarefasForPerfil(perfilId),
            planoRepository.getLembretesDoDia(perfilId, inicio.timeInMillis, fim.timeInMillis)
        ) { tarefas, lembretes -> organizar(tarefas, lembretes, momento) }
    }

    private fun organizar(
        tarefas: List<TarefaPlanoEntity>,
        lembretes: List<LembreteEntity>,
        momento: Long
    ): Dia {
        val cal = Calendar.getInstance().apply { timeInMillis = momento }
        val horaAtual = String.format(
            Locale.ROOT, "%02d:%02d",
            cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE)
        )
        val porConfirmar = mutableListOf<ItemDoDia>()
        val porFazer = mutableListOf<ItemDoDia>()
        val feitas = mutableListOf<ItemDoDia>()

        tarefas.sortedBy { it.hora }.forEach { tarefa ->
            val lembrete = lembretes.filter { it.tarefaId == tarefa.id }.maxByOrNull { it.dataHora }
            val item = ItemDoDia(
                tarefaId = tarefa.id,
                hora = tarefa.hora,
                titulo = tarefa.titulo,
                detalhe = if (tarefa.tipo == TipoTarefa.MEDICAMENTO) {
                    listOfNotNull("Medicamento", tarefa.dose).joinToString(": ")
                } else {
                    "Cuidado"
                }
            )
            when (lembrete?.estado) {
                EstadoLembrete.FEITO -> feitas += item
                EstadoLembrete.CANCELADO -> Unit
                EstadoLembrete.A_TOCAR, EstadoLembrete.FALHADO -> porConfirmar += item
                EstadoLembrete.ADIADO -> porConfirmar += item.copy(detalhe = "${item.detalhe} (adiado)")
                EstadoLembrete.AGENDADO, null ->
                    if (tarefa.hora <= horaAtual) porConfirmar += item else porFazer += item
            }
        }
        return Dia(porConfirmar, porFazer, feitas)
    }

    fun selectPatient(id: Long) {
        selectedId.value = id
    }

    fun criarUtente(nome: String) {
        val limpo = nome.trim()
        if (limpo.isEmpty()) return
        viewModelScope.launch {
            val id = cuidadorAtualId() ?: return@launch
            selectedId.value = perfilRepository.criarUtente(limpo, id)
        }
    }

    fun associarUtente(utenteId: Long) {
        viewModelScope.launch {
            val id = cuidadorAtualId() ?: return@launch
            perfilRepository.associarUtente(utenteId, id)
            selectedId.value = utenteId
        }
    }

    private var cuidadorId: Long? = null

    init {
        viewModelScope.launch {
            cuidador.collect { perfil ->
                cuidadorId = perfil?.takeIf { it.tipo == TipoPerfil.CUIDADOR }?.id
            }
        }
    }

    private fun cuidadorAtualId(): Long? = cuidadorId

    fun toggleContraste() {
        val id = cuidadorId ?: return
        val novo = !uiState.value.altoContraste
        viewModelScope.launch { perfilRepository.definirAltoContraste(id, novo) }
    }

    fun toggleAudio() = perfilRepository.toggleAudioReading()

    fun pararAudio() {
        if (perfilRepository.isAudioSpeaking.value) perfilRepository.toggleAudioReading()
    }

    fun toggleFontScale() = perfilRepository.toggleLargeFont()
}