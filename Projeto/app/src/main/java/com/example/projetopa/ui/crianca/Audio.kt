package com.example.projetopa.ui.crianca

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale

class Narrador(context: Context) {

    var pronto by mutableStateOf(false)
        private set

    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(context.applicationContext) { estado ->
            if (estado == TextToSpeech.SUCCESS) {
                val r = tts?.setLanguage(Locale("pt", "PT")) ?: TextToSpeech.LANG_NOT_SUPPORTED
                tts?.setSpeechRate(0.85f) // mais devagar, para crianças
                pronto = r >= TextToSpeech.LANG_AVAILABLE
            }
        }
    }

    fun falar(texto: String) {
        if (pronto) tts?.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "zona_crianca")
    }

    fun desligar() {
        tts?.stop()
        tts?.shutdown()
    }
}