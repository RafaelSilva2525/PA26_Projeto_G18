package com.example.projetopa.ui.crianca

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.components.Tile
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page

private val OrangeAccent = Color(0xFFEA580C)
private val OrangeSoft = Color(0xFFFFF7ED)

@Composable
fun CriancaHomeScreen(
    viewModel: CriancaHomeViewModel = hiltViewModel(),
    onChangeProfileClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    CriancaHomeScreenContent(
        state = state,
        onAudioClick = { viewModel.toggleAudio() },
        onFontClick = { viewModel.toggleFontScale() },
        onChangeProfileClick = onChangeProfileClick
    )
}

@Composable
fun CriancaHomeScreenContent(
    state: CriancaHomeUiState,
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onChangeProfileClick: () -> Unit = {}
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Page)
    ) {
        MainTopBar(
            patientName = state.childName,
            patientInitial = state.childInitial,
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
            Column {
                Text(
                    text = "Olá, ${state.childName}! 🌟",
                    color = Ink,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Bem-vindo ao teu espaço divertido!",
                    color = Muted,
                    fontSize = 18.sp
                )
            }

            // Friendly Welcome Banner
            Surface(
                color = OrangeSoft,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.5.dp, OrangeAccent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.EmojiEvents,
                        contentDescription = null,
                        tint = OrangeAccent,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            text = "Desafio do Dia",
                            color = Ink,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Concluiu 2 de 3 tarefas hoje!",
                            color = OrangeAccent,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // 2x2 Grid Tiles for Children
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile(
                    label = "Atividades",
                    icon = Icons.Outlined.ColorLens,
                    accent = OrangeAccent,
                    filled = true
                )
                Tile(
                    label = "Remédios",
                    icon = Icons.Outlined.Medication,
                    accent = OrangeAccent
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile(
                    label = "Conquistas",
                    icon = Icons.Outlined.EmojiEvents,
                    accent = OrangeAccent
                )
                Tile(
                    label = "Apoio",
                    icon = Icons.Outlined.Call,
                    accent = Color(0xFFB3261E),
                    textColor = Color(0xFFB3261E)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 780)
@Composable
private fun CriancaHomeScreenPreview() {
    MaterialTheme {
        CriancaHomeScreenContent(state = CriancaHomeUiState(childName = "Lucas"))
    }
}
