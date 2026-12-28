package com.example.projetopa.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.projetopa.data.db.dao.LembreteDao
import com.example.projetopa.data.db.dao.PerfilDao
import com.example.projetopa.data.db.dao.ProgressoGuiaDao
import com.example.projetopa.data.db.dao.TarefaPlanoDao
import com.example.projetopa.data.db.entity.LembreteEntity
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.db.entity.ProgressoGuiaEntity
import com.example.projetopa.data.db.entity.TarefaPlanoEntity
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.data.db.enums.TipoTarefa
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        PerfilEntity::class,
        ProgressoGuiaEntity::class,
        TarefaPlanoEntity::class,
        LembreteEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun perfilDao(): PerfilDao
    abstract fun progressoGuiaDao(): ProgressoGuiaDao
    abstract fun tarefaPlanoDao(): TarefaPlanoDao
    abstract fun lembreteDao(): LembreteDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                lateinit var database: AppDatabase
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "projeto_pa_database"
                )
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            seedInitialData(database)
                        }
                    }
                })
                .fallbackToDestructiveMigration()
                .build()

                database = instance
                INSTANCE = instance
                instance
            }
        }

        suspend fun seedInitialData(database: AppDatabase) {
            runCatching {
                val perfilDao = database.perfilDao()
                if (perfilDao.getFirstPerfilSync() == null) {
                    val testUser = PerfilEntity(
                        id = 1L,
                        nome = "Maria Silva",
                        tipo = TipoPerfil.UTENTE,
                        cuidadorId = null,
                        tamanhoLetra = 18,
                        altoContraste = false
                    )
                    perfilDao.insertPerfil(testUser)

                    val tarefaDao = database.tarefaPlanoDao()
                    tarefaDao.insertTarefa(
                        TarefaPlanoEntity(
                            id = 1L,
                            perfilId = 1L,
                            tipo = TipoTarefa.MEDICAMENTO,
                            titulo = "Medicação da manhã",
                            hora = "08:00",
                            dose = "1x Anti-hipertensivo"
                        )
                    )
                    tarefaDao.insertTarefa(
                        TarefaPlanoEntity(
                            id = 2L,
                            perfilId = 1L,
                            tipo = TipoTarefa.CUIDADO,
                            titulo = "Caminhada com apoio",
                            hora = "15:00",
                            guiaId = "pos_op"
                        )
                    )
                }
            }
        }
    }
}
