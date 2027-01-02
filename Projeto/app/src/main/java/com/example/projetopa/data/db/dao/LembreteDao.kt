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

    @Query(
        "SELECT lembrete.* FROM lembrete " +
                "INNER JOIN tarefa_plano ON tarefa_plano.id = lembrete.tarefaId " +
                "WHERE tarefa_plano.perfilId = :perfilId " +
                "AND lembrete.dataHora >= :inicio AND lembrete.dataHora < :fim"
    )
    fun getLembretesDoPerfil(perfilId: Long, inicio: Long, fim: Long): Flow<List<LembreteEntity>>
}
