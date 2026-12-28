package com.example.projetopa.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.projetopa.data.db.enums.TipoTarefa

@Entity(tableName = "tarefa_plano")
data class TarefaPlanoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val perfilId: Long,
    val tipo: TipoTarefa,
    val titulo: String,
    val hora: String,
    val dias: String = "Todos os dias",
    val dose: String? = null,
    val guiaId: String? = null
)
