package com.example.projetopa.ui.cuidados

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Healing
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page

@Composable
fun CuidadosScreen(
    viewModel: CuidadosViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    CuidadosScreenContent(
        state = state,
        onBackClick = onBackClick,
        onAudioClick = { viewModel.toggleAudio() },
        onFontClick = { viewModel.toggleFontScale() }
    )
}

@Composable
fun CuidadosScreenContent(
    state: CuidadosUiState,
    onBackClick: () -> Unit = {},
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {}
) {
    val titleFontSize = if (state.isLargeFont) 34.sp else 28.sp
    val descriptionFontSize = if (state.isLargeFont) 22.sp else 18.sp

    Column(
        Modifier
            .fillMaxSize()
            .background(Page)
    ) {
        TopBar(
            isAudioSpeaking = state.isAudioSpeaking,
            isLargeFont = state.isLargeFont,
            onBackClick = onBackClick,
            onAudioClick = onAudioClick,
            onFontClick = onFontClick
        )
        Column(
            Modifier
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                Text(
                    "Cuidados",
                    color = Ink,
                    fontSize = titleFontSize,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Escolha o tipo de cuidado. Cada guia explica passo a passo, com áudio.",
                    color = Muted,
                    fontSize = descriptionFontSize,
                    lineHeight = if (state.isLargeFont) 29.sp else 25.sp
                )
            }
            ContinueCard(
                title = state.continueTitle,
                stepText = state.continueStepText,
                progressFraction = state.continueProgressFraction
            )
            Row(
                Modifier.height(IntrinsicSize.Max),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CareCard(
                    title = "Pós-operatório",
                    description = "Antes e depois da cirurgia"
                ) {
                    CareIcon(Icons.Outlined.Landscape)
                }
                CareCard(
                    title = "Desinfetar feridas",
                    description = "Limpar, proteger, vigiar"
                ) {
                    CareIcon(Icons.Outlined.Healing)
                }
            }
            Row(
                Modifier.height(IntrinsicSize.Max),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CareCard(
                    title = "Risco de queda",
                    description = "Casa segura e exercícios"
                ) {
                    CareIcon(Icons.Outlined.AccessibilityNew)
                }
                CareCard(
                    title = "Cuidados em casa",
                    description = "Higiene, posição, alimentação"
                ) {
                    HomeCareIcon()
                }
            }
        }
    }
}

@Composable
private fun TopBar(
    isAudioSpeaking: Boolean,
    isLargeFont: Boolean,
    onBackClick: () -> Unit,
    onAudioClick: () -> Unit,
    onFontClick: () -> Unit
) {
    Surface(color = Color.White, border = BorderStroke(1.dp, Line)) {
        Row(
            Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = onBackClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.textButtonColors(containerColor = Page, contentColor = Ink),
                modifier = Modifier.height(48.dp)
            ) {
                Icon(Icons.Outlined.Home, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text("Início", fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(
                onClick = onAudioClick,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, Green),
                modifier = Modifier.height(48.dp),
                colors = if (isAudioSpeaking) {
                    ButtonDefaults.outlinedButtonColors(containerColor = GreenSoft)
                } else {
                    ButtonDefaults.outlinedButtonColors()
                }
            ) {
                Icon(
                    imageVector = if (isAudioSpeaking) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Outlined.VolumeUp,
                    contentDescription = null,
                    tint = Green
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = if (isAudioSpeaking) "A Ler..." else "Ouvir",
                    color = Green,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(
                onClick = onFontClick,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, if (isLargeFont) Green else Ink),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.size(48.dp),
                colors = if (isLargeFont) {
                    ButtonDefaults.outlinedButtonColors(containerColor = GreenSoft)
                } else {
                    ButtonDefaults.outlinedButtonColors()
                }
            ) {
                Text("A+", color = if (isLargeFont) Green else Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun ContinueCard(
    title: String,
    stepText: String,
    progressFraction: Float
) {
    Surface(
        onClick = {},
        color = GreenSoft,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(14.dp)) {
            Text("CONTINUAR", color = Green, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(title, color = Ink, fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text(stepText, color = Muted, fontSize = 16.sp)
            Spacer(Modifier.height(8.dp))
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            ) {
                Box(
                    Modifier
                        .fillMaxWidth(progressFraction)
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(Green)
                )
            }
        }
    }
}

@Composable
private fun RowScope.CareCard(
    title: String,
    description: String,
    icon: @Composable () -> Unit
) {
    Surface(
        onClick = {},
        color = Color.White,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, Line),
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
    ) {
        Column(Modifier.padding(14.dp)) {
            icon()
            Spacer(Modifier.height(10.dp))
            Text(title, color = Ink, fontSize = 18.sp, lineHeight = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(description, color = Muted, fontSize = 16.sp, lineHeight = 21.sp)
        }
    }
}

@Composable
private fun CareIcon(icon: ImageVector) {
    Icon(icon, contentDescription = null, modifier = Modifier.size(30.dp), tint = Green)
}

@Composable
private fun HomeCareIcon() {
    Box(contentAlignment = Alignment.Center) {
        CareIcon(Icons.Outlined.Home)
        Icon(
            Icons.Outlined.FavoriteBorder,
            contentDescription = null,
            modifier = Modifier
                .padding(top = 4.dp)
                .size(11.dp),
            tint = Green
        )
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 780)
@Composable
private fun CuidadosScreenPreview() {
    MaterialTheme {
        CuidadosScreenContent(state = CuidadosUiState())
    }
}
