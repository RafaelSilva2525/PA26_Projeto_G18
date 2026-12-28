package com.example.projetopa.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projetopa.data.db.entity.ProgressoGuiaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressoGuiaDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(progresso: ProgressoGuiaEntity)

    @Query("SELECT * FROM progresso_guia WHERE perfilId = :perfilId AND guiaId = :guiaId LIMIT 1")
    fun getProgresso(perfilId: Long, guiaId: String): Flow<ProgressoGuiaEntity?>

    @Query("SELECT * FROM progresso_guia WHERE perfilId = :perfilId")
    fun getAllProgressoForPerfil(perfilId: Long): Flow<List<ProgressoGuiaEntity>>
}
