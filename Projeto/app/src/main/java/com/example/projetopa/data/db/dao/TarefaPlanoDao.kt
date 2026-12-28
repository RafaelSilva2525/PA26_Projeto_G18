package com.example.projetopa.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projetopa.data.db.entity.TarefaPlanoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TarefaPlanoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTarefa(tarefa: TarefaPlanoEntity): Long

    @Query("SELECT * FROM tarefa_plano WHERE perfilId = :perfilId")
    fun getTarefasForPerfil(perfilId: Long): Flow<List<TarefaPlanoEntity>>

    @Query("SELECT * FROM tarefa_plano WHERE id = :id LIMIT 1")
    fun getTarefaById(id: Long): Flow<TarefaPlanoEntity?>
}
