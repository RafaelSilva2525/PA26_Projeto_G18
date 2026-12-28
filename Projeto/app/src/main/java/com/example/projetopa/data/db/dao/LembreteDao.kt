package com.example.projetopa.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.projetopa.data.db.entity.LembreteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LembreteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLembrete(lembrete: LembreteEntity): Long

    @Query("SELECT * FROM lembrete WHERE tarefaId = :tarefaId")
    fun getLembretesForTarefa(tarefaId: Long): Flow<List<LembreteEntity>>
}
