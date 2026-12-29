package com.example.projetopa.ui.crianca

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

// Guarda no telemóvel as estrelas de cada criança.
@Singleton
class ProgressoCriancaRepository @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs = context.getSharedPreferences("zona_crianca", Context.MODE_PRIVATE)

    private val _alteracoes = MutableStateFlow(0)
    val alteracoes = _alteracoes.asStateFlow()

    fun concluidos(perfilId: String): Set<String> =
        prefs.getStringSet(perfilId, emptySet()).orEmpty().toSet()

    fun concluir(perfilId: String, guiaId: String) {
        prefs.edit().putStringSet(perfilId, concluidos(perfilId) + guiaId).apply()
        _alteracoes.value++
    }
}