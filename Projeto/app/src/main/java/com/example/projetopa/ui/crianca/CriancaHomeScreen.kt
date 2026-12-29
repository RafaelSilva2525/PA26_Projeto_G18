package com.example.projetopa.ui.crianca

import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun CriancaHomeScreen(
    viewModel: CriancaHomeViewModel = hiltViewModel(),
    onChangeProfileClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()
    val concluidos by viewModel.concluidos.collectAsState()
    val letraGrande = state.isLargeFont

    var guiaId by rememberSaveable { mutableStateOf<String?>(null) }
    var passo by rememberSaveable { mutableStateOf(0) }
    var aLavar by rememberSaveable { mutableStateOf(false) }
    val guia = guiasCrianca.find { it.id == guiaId }
    val fim = guia != null && passo >= guia.passos.size

    val context = LocalContext.current
    val narrador = remember { Narrador(context) }
    DisposableEffect(Unit) { onDispose { narrador.desligar() } }

    val fala = when {
        guia == null -> "Olá, ${state.childName}! Toca num desenho."
        fim -> "Muito bem! Tens a estrela deste desenho."
        guia.automatico && !aLavar -> "Vamos lavar as mãos. Toca em começar e põe as mãos na água."
        else -> guia.passos[passo].frase
    }
    LaunchedEffect(fala, narrador.pronto) { narrador.falar(fala) }

    // Avanço automático (lavar as mãos): a criança não precisa de tocar no telemóvel.
    val view = LocalView.current
    DisposableEffect(aLavar) {
        view.keepScreenOn = aLavar
        onDispose { view.keepScreenOn = false }
    }
    LaunchedEffect(aLavar, guiaId, passo) {
        val atual = guia ?: return@LaunchedEffect
        val segundos = atual.passos.getOrNull(passo)?.duracaoSegundos ?: return@LaunchedEffect
        if (!aLavar) return@LaunchedEffect
        // Só conta o tempo com a app à vista, para não dar a estrela em segundo plano.
        (context as? ComponentActivity)?.lifecycle?.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            delay(segundos * 1000L)
            if (passo == atual.passos.lastIndex) {
                viewModel.concluir(atual.id)
                aLavar = false
            }
            passo++
        }
    }

    fun abrir(id: String?) {
        aLavar = false
        passo = 0
        guiaId = id
    }

    fun voltar() {
        when {
            guia == null -> onChangeProfileClick()
            !guia.automatico && passo > 0 && !fim -> passo--
            else -> abrir(null)
        }
    }
    BackHandler(enabled = guia != null) { voltar() }

    val tamanho = if (letraGrande) 30.sp else 24.sp

    Column(Modifier.fillMaxSize().background(Page)) {
        MainTopBar(
            patientName = state.childName,
            patientInitial = state.childInitial,
            isLargeFont = letraGrande,
            onAudioClick = { narrador.falar(fala) },
            onFontClick = { viewModel.toggleFontScale() },
            onBackClick = { voltar() }
        )
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when {
                guia == null -> {
                    Estrelas(concluidos)
                    guiasCrianca.forEach { g ->
                        val feito = g.id in concluidos
                        Surface(
                            onClick = { abrir(g.id) },
                            color = g.corSuave,
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(3.dp, g.cor),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                                Surface(color = Color.White, shape = CircleShape, modifier = Modifier.size(96.dp)) {
                                    Box(contentAlignment = Alignment.Center) { Text(g.emoji, fontSize = 52.sp) }
                                }
                                Spacer(Modifier.width(16.dp))
                                Text(
                                    g.titulo,
                                    color = Ink,
                                    fontSize = tamanho,
                                    lineHeight = tamanho * 1.2f,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(if (feito) "⭐" else "☆", color = g.cor, fontSize = 40.sp)
                            }
                        }
                    }
                }
                fim -> {
                    Animacao(PassoCrianca(fala, "🌟", Movimento.PULSAR))
                    Text("Muito bem!", color = Ink, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                    BotaoGrande("Voltar aos desenhos", guia.cor) { abrir(null) }
                }
                else -> {
                    LinearProgressIndicator(
                        progress = { (passo + 1f) / guia.passos.size },
                        color = guia.cor,
                        trackColor = guia.corSuave,
                        modifier = Modifier.fillMaxWidth().height(12.dp)
                    )
                    Surface(color = guia.corSuave, shape = CircleShape) {
                        Box(Modifier.padding(16.dp)) { Animacao(guia.passos[passo]) }
                    }
                    Text(
                        guia.passos[passo].frase,
                        color = Ink,
                        fontSize = tamanho,
                        lineHeight = tamanho * 1.3f,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                    if (!guia.automatico) {
                        val ultimo = passo == guia.passos.lastIndex
                        BotaoGrande(if (ultimo) "Acabei! ⭐" else "Percebi! 👍", guia.cor) {
                            if (ultimo) viewModel.concluir(guia.id)
                            passo++
                        }
                    } else if (!aLavar) {
                        BotaoGrande("Começar ▶", guia.cor) { aLavar = true }
                    }
                }
            }
        }
    }
}

@Composable
private fun Animacao(passo: PassoCrianca) {
    val t by rememberInfiniteTransition(label = "passo").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "t"
    )
    Box(
        Modifier
            .size(240.dp)
            .graphicsLayer {
                when (passo.movimento) {
                    Movimento.ABANAR -> translationX = (t - 0.5f) * 60.dp.toPx()
                    Movimento.DESCER -> translationY = (t - 0.5f) * 50.dp.toPx()
                    Movimento.PULSAR -> {
                        scaleX = 0.9f + 0.2f * t
                        scaleY = scaleX
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        if (passo.imagem != null) {
            Image(painterResource(passo.imagem), contentDescription = passo.frase, Modifier.fillMaxSize())
        } else {
            Text(passo.emoji, fontSize = 140.sp)
        }
    }
}

@Composable
private fun BotaoGrande(texto: String, cor: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = cor),
        modifier = Modifier.fillMaxWidth().heightIn(min = 80.dp)
    ) {
        Text(texto, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}

// Uma estrela por desenho; conta apenas os guias que existem.
@Composable
private fun Estrelas(concluidos: Set<String>) {
    val total = guiasCrianca.size
    val ganhas = guiasCrianca.count { it.id in concluidos }
    Surface(color = Color(0xFFFFF4CC), shape = RoundedCornerShape(24.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("⭐".repeat(ganhas) + "☆".repeat(total - ganhas), color = Ink, fontSize = 44.sp)
            Text(
                if (ganhas == total) "Ganhaste todas as estrelas!" else "$ganhas de $total estrelas",
                color = Ink,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}