package com.example.projetopa.data.repository

import com.example.projetopa.data.model.ChatMessage
import com.example.projetopa.data.model.Guia
import com.example.projetopa.data.model.ItemChecklist
import com.example.projetopa.data.model.Passo
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@Singleton
class ConteudoRepository @Inject constructor() {

    private val _chatMessages = MutableStateFlow(
        listOf(
            ChatMessage("m1", "Olá Maria! Como se está a sentir hoje?", isUser = false, timestamp = "09:00"),
            ChatMessage("m2", "Sinto-me bem, já fiz a caminhada matinal.", isUser = true, timestamp = "09:02"),
            ChatMessage("m3", "Excelente! Lembre-se de tomar água e descansar antes das 15h.", isUser = false, timestamp = "09:03")
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val sampleGuias = listOf(
        Guia(
            id = "pos_op",
            titulo = "Pós-operatório",
            descricao = "Antes e depois da cirurgia",
            categoria = "Cuidados Médicos",
            passos = listOf(
                Passo(1, "Higienização das mãos", "Lave bem as mãos com sabão neutro.", listOf(ItemChecklist("i1", "Água e sabão", true))),
                Passo(2, "Troca de penso", "Remova o penso antigo com cuidado.", listOf(ItemChecklist("i2", "Compressas esterilizadas", false)))
            )
        ),
        Guia(
            id = "desinfetar",
            titulo = "Desinfetar feridas",
            descricao = "Limpar, proteger, vigiar",
            categoria = "Primeiros Socorros",
            passos = listOf(
                Passo(1, "Limpeza com soro", "Aplique soro fisiológico abundantemente.", listOf(ItemChecklist("i3", "Soro fisiológico", false))),
                Passo(2, "Aplicação de antisséptico", "Passe o antisséptico na periferia da ferida.", listOf(ItemChecklist("i4", "Antisséptico", false)))
            )
        )
    )

    fun getGuiaById(id: String): Guia? = sampleGuias.firstOrNull { it.id == id }

    fun getAllGuias(): List<Guia> = sampleGuias

    fun sendQuestion(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return

        val userMsg = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = trimmed,
            isUser = true,
            timestamp = "Agora"
        )
        _chatMessages.update { it + userMsg }

        val replyText = when {
            trimmed.contains("medicação", ignoreCase = true) ->
                "A próxima medicação é às 18h00. Lembre-se de tomar com água."
            trimmed.contains("consulta", ignoreCase = true) ->
                "A sua próxima consulta é com o Dr. António no dia 24 de Outubro."
            trimmed.contains("caminhada", ignoreCase = true) || trimmed.contains("atividade", ignoreCase = true) ->
                "A caminhada com apoio está agendada para as 15h00."
            else ->
                "Recebi a sua pergunta: '$trimmed'. O seu cuidador também foi notificado se precisar de apoio!"
        }
        val assistantMsg = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = replyText,
            isUser = false,
            timestamp = "Agora"
        )
        _chatMessages.update { it + assistantMsg }
    }
}