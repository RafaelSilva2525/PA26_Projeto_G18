package com.example.projetopa.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.projetopa.data.db.enums.TipoPerfil

@Entity(tableName = "perfil")
data class PerfilEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val nome: String,
    val tipo: TipoPerfil = TipoPerfil.UTENTE,
    val cuidadorId: Long? = null,
    val tamanhoLetra: Int = 18,
    val altoContraste: Boolean = false
)
