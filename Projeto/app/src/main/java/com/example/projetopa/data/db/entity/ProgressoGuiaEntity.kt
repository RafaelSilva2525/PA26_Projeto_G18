package com.example.projetopa.data.db.entity

import androidx.room.Entity
import com.example.projetopa.data.db.enums.EstadoGuia

@Entity(
    tableName = "progresso_guia",
    primaryKeys = ["perfilId", "guiaId"]
)
data class ProgressoGuiaEntity(
    val perfilId: Long,
    val guiaId: String,
    val estado: EstadoGuia = EstadoGuia.NAO_INICIADO,
    val passoAtual: Int = 1,
    val itensMarcados: String = ""
)
