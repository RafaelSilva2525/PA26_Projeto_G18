package com.example.projetopa.ui.cuidador

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Contrast
import androidx.compose.material.icons.outlined.EditCalendar
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.ui.components.LerEmVozAlta
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.components.Tile
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Page

@Composable
fun CuidadorHomeScreen(
    viewModel: CuidadorHomeViewModel = hiltViewModel(),
    onChangeProfileClick: () -> Unit = {},
    onPlanoClick: (Long) -> Unit = {},
    onGuidesClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    LerEmVozAlta(
        ativo = state.isAudioSpeaking,
        texto = textoDoEcra(state),
        onTerminou = viewModel::pararAudio
    )

    CuidadorHomeContent(
        state = state,
        onSelectPatient = viewModel::selectPatient,
        onCriarUtente = viewModel::criarUtente,
        onAssociarUtente = viewModel::associarUtente,
        onAudioClick = viewModel::toggleAudio,
        onFontClick = viewModel::toggleFontScale,
        onContrasteClick = viewModel::toggleContraste,
        onChangeProfileClick = {
            viewModel.pararAudio()
            onChangeProfileClick()
        },
        onPlanoClick = {
            viewModel.pararAudio()
            state.selecionado?.let { onPlanoClick(it.id) }
        },
        onGuidesClick = {
            viewModel.pararAudio()
            onGuidesClick()
        }
    )
}

private fun textoDoEcra(state: CuidadorHomeUiState): String {
    val utente = state.selecionado ?: return "Ainda não tem utentes. Adicione um utente."
    fun lista(titulo: String, itens: List<ItemDoDia>) =
        if (itens.isEmpty()) "$titulo: nada."
        else "$titulo: " + itens.joinToString(". ") { "${it.titulo}, às ${it.hora}" } + "."
    return listOf(
        "Dia de ${utente.nome}.",
        lista("Por confirmar", state.porConfirmar),
        lista("Por fazer", state.porFazer),
        lista("Feito", state.feitas)
    ).joinToString(" ")
}

@Composable
fun CuidadorHomeContent(
    state: CuidadorHomeUiState,
    onSelectPatient: (Long) -> Unit = {},
    onCriarUtente: (String) -> Unit = {},
    onAssociarUtente: (Long) -> Unit = {},
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onContrasteClick: () -> Unit = {},
    onChangeProfileClick: () -> Unit = {},
    onPlanoClick: () -> Unit = {},
    onGuidesClick: () -> Unit = {}
) {
    var aAdicionar by rememberSaveable { mutableStateOf(false) }
    val texto = if (state.altoContraste) Color.Black else Ink
    val destaque = if (state.altoContraste) Color(0xFF003A66) else Color(0xFF075985)
    val fundo = if (state.altoContraste) Color.White else Page
    val densidade = LocalDensity.current
    val escala = if (state.isLargeFont) 1.25f else 1f

    CompositionLocalProvider(
        LocalDensity provides Density(densidade.density, densidade.fontScale * escala)
    ) {
        Column(Modifier.fillMaxSize().background(fundo)) {
            MainTopBar(
                patientName = state.caregiverName,
                patientInitial = state.caregiverInitial,
                isAudioSpeaking = state.isAudioSpeaking,
                isLargeFont = state.isLargeFont,
                onAudioClick = onAudioClick,
                onFontClick = onFontClick,
                onBackClick = onChangeProfileClick
            )

            Column(
                Modifier
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                val utente = state.selecionado

                Text(
                    text = utente?.let { "Dia de ${it.nome}" } ?: "Os meus utentes",
                    color = texto,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                if (state.utentes.size > 1) {
                    state.utentes.forEach { u ->
                        val escolhido = u.id == utente?.id
                        Botao(
                            texto = u.nome,
                            icone = if (escolhido) Icons.Outlined.CheckCircle else Icons.Outlined.Schedule,
                            cor = destaque,
                            preenchido = escolhido,
                            onClick = { onSelectPatient(u.id) }
                        )
                    }
                }

                if (utente != null) {
                    Seccao("Por confirmar", state.porConfirmar, Icons.Outlined.Warning, texto, destaque)
                    Seccao("Por fazer", state.porFazer, Icons.Outlined.Schedule, texto, destaque)
                    Seccao("Feito", state.feitas, Icons.Outlined.CheckCircle, texto, destaque)

                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Tile(
                            label = "Mudar plano",
                            icon = Icons.Outlined.EditCalendar,
                            accent = destaque,
                            filled = true,
                            onClick = onPlanoClick
                        )
                        Tile(
                            label = "Guias",
                            icon = Icons.Outlined.AutoStories,
                            accent = destaque,
                            textColor = texto,
                            onClick = onGuidesClick
                        )
                    }
                } else if (!state.isLoading) {
                    Text("Ainda não tem utentes.", color = texto, fontSize = 20.sp)
                }

                Botao("Adicionar utente", Icons.Outlined.PersonAdd, destaque) { aAdicionar = true }
                Botao(
                    texto = if (state.altoContraste) "Contraste normal" else "Alto contraste",
                    icone = Icons.Outlined.Contrast,
                    cor = destaque,
                    onClick = onContrasteClick
                )
            }
        }

        if (aAdicionar) {
            AdicionarUtenteDialog(
                semCuidador = state.semCuidador,
                onFechar = { aAdicionar = false },
                onCriar = { onCriarUtente(it); aAdicionar = false },
                onAssociar = { onAssociarUtente(it); aAdicionar = false }
            )
        }
    }
}

@Composable
private fun Seccao(
    titulo: String,
    itens: List<ItemDoDia>,
    icone: ImageVector,
    texto: Color,
    destaque: Color
) {
    Text("$titulo (${itens.size})", color = texto, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    if (itens.isEmpty()) Text("Nada.", color = texto, fontSize = 20.sp)
    itens.forEach { item ->
        Surface(
            color = Color.White,
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.5.dp, destaque),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icone, contentDescription = null, tint = destaque, modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        "${item.hora} · ${item.titulo}",
                        color = texto, fontSize = 20.sp, fontWeight = FontWeight.Bold
                    )
                    Text(item.detalhe, color = texto, fontSize = 20.sp)
                }
            }
        }
    }
}

@Composable
private fun Botao(
    texto: String,
    icone: ImageVector,
    cor: Color,
    preenchido: Boolean = false,
    onClick: () -> Unit
) {
    val corConteudo = if (preenchido) Color.White else cor
    Surface(
        onClick = onClick,
        color = if (preenchido) cor else Color.White,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.5.dp, cor),
        modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icone, contentDescription = null, tint = corConteudo)
            Spacer(Modifier.width(10.dp))
            Text(texto, color = corConteudo, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun AdicionarUtenteDialog(
    semCuidador: List<PerfilEntity>,
    onFechar: () -> Unit,
    onCriar: (String) -> Unit,
    onAssociar: (Long) -> Unit
) {
    var nome by rememberSaveable { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onFechar,
        title = { Text("Adicionar utente") },
        text = {
            Column(
                Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                semCuidador.forEach { u ->
                    OutlinedButton(
                        onClick = { onAssociar(u.id) },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp)
                    ) {
                        Icon(Icons.Outlined.PersonAdd, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Associar ${u.nome}", fontSize = 20.sp)
                    }
                }
                Text("Ou criar uma pessoa nova:", fontSize = 20.sp)
                OutlinedTextField(
                    value = nome,
                    onValueChange = { nome = it },
                    label = { Text("Nome") },
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = { onCriar(nome) },
                enabled = nome.isNotBlank(),
                modifier = Modifier.heightIn(min = 56.dp)
            ) { Text("Criar", fontSize = 20.sp) }
        },
        dismissButton = {
            TextButton(onClick = onFechar, modifier = Modifier.heightIn(min = 56.dp)) {
                Text("Cancelar", fontSize = 20.sp)
            }
        }
    )
}

@Preview(showBackground = true, widthDp = 380, heightDp = 900)
@Composable
private fun CuidadorHomePreview() {
    val maria = PerfilEntity(id = 1, nome = "Maria Silva", tipo = TipoPerfil.UTENTE)
    CuidadorHomeContent(
        state = CuidadorHomeUiState(
            caregiverName = "Carla",
            caregiverInitial = "C",
            utentes = listOf(maria),
            selecionado = maria,
            porConfirmar = listOf(ItemDoDia(1, "08:00", "Medicação da manhã", "Medicamento")),
            porFazer = listOf(ItemDoDia(2, "15:00", "Caminhada com apoio", "Cuidado"))
        )
    )
}