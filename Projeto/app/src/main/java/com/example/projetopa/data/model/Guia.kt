package com.example.projetopa.data.model

data class Guia(
    val id: String,
    val titulo: String,
    val descricao: String,
    val categoria: String,
    val passos: List<Passo> = emptyList()
)

data class Passo(
    val numeroPasso: Int,
    val titulo: String,
    val descricao: String,
    val itensChecklist: List<ItemChecklist> = emptyList(),
    val audioUrl: String? = null
)

data class ItemChecklist(
    val id: String,
    val texto: String,
    val isMarcado: Boolean = false
)
