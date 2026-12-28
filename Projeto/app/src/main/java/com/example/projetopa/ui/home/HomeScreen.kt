package com.example.projetopa.ui.home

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
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Notifications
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.components.Tile
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page
import com.example.projetopa.ui.theme.Red
import com.example.projetopa.ui.theme.Rust
import com.example.projetopa.ui.theme.RustSoft

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onNavigateToCuidados: () -> Unit = {},
    onNavigateToMeuDia: () -> Unit = {},
    onNavigateToPerguntar: () -> Unit = {},
    onNavigateToAjuda: () -> Unit = {},
    onNavigateToMedication: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    HomeScreenContent(
        state = state,
        onAudioClick = { viewModel.toggleAudio() },
        onFontClick = { viewModel.toggleFontScale() },
        onConfirmMedication = { viewModel.confirmMedication() },
        onNavigateToCuidados = onNavigateToCuidados,
        onNavigateToMeuDia = onNavigateToMeuDia,
        onNavigateToPerguntar = onNavigateToPerguntar,
        onNavigateToAjuda = onNavigateToAjuda,
        onNavigateToMedication = onNavigateToMedication
    )
}

@Composable
fun HomeScreenContent(
    state: HomeUiState,
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onConfirmMedication: () -> Unit = {},
    onNavigateToCuidados: () -> Unit = {},
    onNavigateToMeuDia: () -> Unit = {},
    onNavigateToPerguntar: () -> Unit = {},
    onNavigateToAjuda: () -> Unit = {},
    onNavigateToMedication: () -> Unit = {}
) {
    val titleFontSize = if (state.isLargeFont) 34.sp else 28.sp
    val subtitleFontSize = if (state.isLargeFont) 22.sp else 18.sp

    Column(
        Modifier
            .fillMaxSize()
            .background(Page)
    ) {
        MainTopBar(
            patientName = state.patientName,
            patientInitial = state.patientInitial,
            isAudioSpeaking = state.isAudioSpeaking,
            isLargeFont = state.isLargeFont,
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
                    text = state.greeting,
                    color = Ink,
                    fontSize = titleFontSize,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = state.dateText,
                    color = Muted,
                    fontSize = subtitleFontSize
                )
            }

            MedicationAlertCard(
                title = state.medicationTitle,
                timeText = state.medicationTimeText,
                isConfirmed = state.isMedicationConfirmed,
                onClick = {
                    if (!state.isMedicationConfirmed) {
                        onConfirmMedication()
                    }
                    onNavigateToMedication()
                }
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile(
                    label = "Cuidados",
                    icon = Icons.Outlined.FavoriteBorder,
                    accent = Green,
                    filled = true,
                    onClick = onNavigateToCuidados
                )
                Tile(
                    label = "O meu dia",
                    icon = Icons.Outlined.CalendarToday,
                    accent = Green,
                    onClick = onNavigateToMeuDia
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile(
                    label = "Perguntar",
                    icon = Icons.Outlined.ChatBubbleOutline,
                    accent = Green,
                    onClick = onNavigateToPerguntar
                )
                Tile(
                    label = "Ajuda",
                    icon = Icons.Outlined.Call,
                    accent = Red,
                    textColor = Red,
                    onClick = onNavigateToAjuda
                )
            }

            NextActivityCard(
                timeText = state.nextActivityTime,
                activityTitle = state.nextActivityTitle,
                onClick = onNavigateToMeuDia
            )
        }
    }
}

@Composable
private fun MedicationAlertCard(
    title: String,
    timeText: String,
    isConfirmed: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (isConfirmed) GreenSoft else RustSoft
    val borderColor = if (isConfirmed) Green else Rust
    val iconTint = if (isConfirmed) Green else Rust

    Surface(
        onClick = onClick,
        color = bgColor,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.5.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = if (isConfirmed) Icons.Outlined.CheckCircle else Icons.Outlined.Notifications,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = iconTint
            )
            Spacer(Modifier.width(14.dp))
            Column {
                Text(
                    text = title,
                    color = Ink,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = timeText,
                    color = borderColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun NextActivityCard(
    timeText: String,
    activityTitle: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = Color.White,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Line),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("A seguir", color = Muted, fontSize = 15.sp)
            Spacer(Modifier.height(2.dp))
            Text(
                text = "$timeText · $activityTitle",
                color = Ink,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 780)
@Composable
private fun HomeScreenPreview() {
    MaterialTheme {
        HomeScreenContent(state = HomeUiState())
    }
}
