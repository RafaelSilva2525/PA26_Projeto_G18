package com.example.projetopa.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.projetopa.data.db.entity.PerfilEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PerfilDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerfil(perfil: PerfilEntity): Long

    @Update
    suspend fun updatePerfil(perfil: PerfilEntity)

    @Query("SELECT * FROM perfil WHERE id = :id LIMIT 1")
    fun getPerfilById(id: Long): Flow<PerfilEntity?>

    @Query("SELECT * FROM perfil WHERE id = :id LIMIT 1")
    suspend fun getPerfilByIdSync(id: Long): PerfilEntity?

    @Query("SELECT * FROM perfil ORDER BY id ASC LIMIT 1")
    fun getFirstPerfil(): Flow<PerfilEntity?>

    @Query("SELECT * FROM perfil ORDER BY id ASC LIMIT 1")
    suspend fun getFirstPerfilSync(): PerfilEntity?

    @Query("SELECT * FROM perfil ORDER BY id DESC")
    fun getAllPerfis(): Flow<List<PerfilEntity>>

    @Query("SELECT * FROM perfil WHERE cuidadorId = :cuidadorId ORDER BY nome")
    fun getUtentesDoCuidador(cuidadorId: Long): Flow<List<PerfilEntity>>
}