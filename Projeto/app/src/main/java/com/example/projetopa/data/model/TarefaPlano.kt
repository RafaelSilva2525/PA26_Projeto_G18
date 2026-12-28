package com.example.projetopa.data.model

sealed class TarefaPlano {
    abstract val id: Long
    abstract val perfilId: Long
    abstract val titulo: String
    abstract val hora: String
    abstract val dias: String

    data class Cuidado(
        override val id: Long,
        override val perfilId: Long,
        override val titulo: String,
        override val hora: String,
        override val dias: String = "Todos os dias",
        val guiaId: String? = null
    ) : TarefaPlano()

    data class Medicamento(
        override val id: Long,
        override val perfilId: Long,
        override val titulo: String,
        override val hora: String,
        override val dias: String = "Todos os dias",
        val dose: String? = null,
        val isConfirmed: Boolean = false
    ) : TarefaPlano()
}
