package com.example.projetopa.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.projetopa.data.db.enums.EstadoLembrete

@Entity(tableName = "lembrete")
data class LembreteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val tarefaId: Long,
    val dataHora: Long,
    val estado: EstadoLembrete = EstadoLembrete.AGENDADO,
    val adiadoAte: Long? = null
)
