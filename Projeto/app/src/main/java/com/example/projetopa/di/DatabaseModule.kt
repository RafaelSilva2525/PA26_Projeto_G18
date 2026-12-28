package com.example.projetopa.di

import android.content.Context
import com.example.projetopa.data.db.AppDatabase
import com.example.projetopa.data.db.dao.LembreteDao
import com.example.projetopa.data.db.dao.PerfilDao
import com.example.projetopa.data.db.dao.ProgressoGuiaDao
import com.example.projetopa.data.db.dao.TarefaPlanoDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase = AppDatabase.getInstance(context)

    @Provides
    fun providePerfilDao(db: AppDatabase): PerfilDao = db.perfilDao()

    @Provides
    fun provideProgressoGuiaDao(db: AppDatabase): ProgressoGuiaDao = db.progressoGuiaDao()

    @Provides
    fun provideTarefaPlanoDao(db: AppDatabase): TarefaPlanoDao = db.tarefaPlanoDao()

    @Provides
    fun provideLembreteDao(db: AppDatabase): LembreteDao = db.lembreteDao()
}