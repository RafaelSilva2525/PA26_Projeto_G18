package com.example.projetopa.ui.components

import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

@Composable
fun LerEmVozAlta(ativo: Boolean, texto: String, onTerminou: () -> Unit) {
    val context = LocalContext.current
    val terminou by rememberUpdatedState(onTerminou)
    var pronto by remember { mutableStateOf(false) }

    val tts = remember {
        TextToSpeech(context.applicationContext) { status ->
            pronto = status == TextToSpeech.SUCCESS
        }
    }

    DisposableEffect(tts) {
        val main = Handler(Looper.getMainLooper())
        tts.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit
            override fun onDone(utteranceId: String?) {
                main.post { terminou() }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                main.post { terminou() }
            }
        })
        onDispose { tts.shutdown() }
    }

    LaunchedEffect(ativo, pronto) {
        if (!pronto) return@LaunchedEffect
        if (ativo) {
            tts.language = Locale("pt", "PT")
            tts.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "ecra")
        } else {
            tts.stop()
        }
    }
}
