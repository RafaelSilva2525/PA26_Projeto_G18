package com.example.projetopa.data.repository

import com.example.projetopa.data.db.dao.ProgressoGuiaDao
import com.example.projetopa.data.db.entity.ProgressoGuiaEntity
import com.example.projetopa.data.db.enums.EstadoGuia
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class ProgressoRepository @Inject constructor(
    private val progressoGuiaDao: ProgressoGuiaDao
) {
    fun getProgresso(perfilId: Long, guiaId: String): Flow<ProgressoGuiaEntity?> =
        progressoGuiaDao.getProgresso(perfilId, guiaId)

    fun getAllProgressoForPerfil(perfilId: Long): Flow<List<ProgressoGuiaEntity>> =
        progressoGuiaDao.getAllProgressoForPerfil(perfilId)

    suspend fun updateProgresso(
        perfilId: Long,
        guiaId: String,
        passoAtual: Int,
        estado: EstadoGuia,
        itensMarcados: String
    ) {
        val entity = ProgressoGuiaEntity(
            perfilId = perfilId,
            guiaId = guiaId,
            passoAtual = passoAtual,
            estado = estado,
            itensMarcados = itensMarcados
        )
        progressoGuiaDao.insertOrUpdate(entity)
    }
}