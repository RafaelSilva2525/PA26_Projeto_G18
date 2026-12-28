package com.example.projetopa.ui.meudia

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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projetopa.data.model.ScheduleItem
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page
import com.example.projetopa.ui.theme.Rust
import com.example.projetopa.ui.theme.RustSoft

@Composable
fun MeuDiaScreen(
    viewModel: MeuDiaViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    MeuDiaScreenContent(
        state = state,
        onBackClick = onBackClick,
        onAudioClick = { viewModel.toggleAudio() },
        onFontClick = { viewModel.toggleFontScale() },
        onToggleItem = { viewModel.toggleScheduleItem(it) }
    )
}

@Composable
fun MeuDiaScreenContent(
    state: MeuDiaUiState,
    onBackClick: () -> Unit = {},
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onToggleItem: (String) -> Unit = {}
) {
    val titleFontSize = if (state.isLargeFont) 32.sp else 26.sp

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
            onFontClick = onFontClick,
            onBackClick = onBackClick
        )

        Column(
            Modifier
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.CalendarToday,
                    contentDescription = null,
                    tint = Green,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = "O meu dia",
                        color = Ink,
                        fontSize = titleFontSize,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = state.dateText,
                        color = Muted,
                        fontSize = 16.sp
                    )
                }
            }

            Text(
                text = "Horário & Atividades",
                color = Muted,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            state.items.forEach { item ->
                ScheduleRowCard(
                    item = item,
                    onToggle = { onToggleItem(item.id) }
                )
            }
        }
    }
}

@Composable
private fun ScheduleRowCard(
    item: ScheduleItem,
    onToggle: () -> Unit
) {
    val borderColor = when {
        item.isCurrentOrNext -> Rust
        item.isCompleted -> Green
        else -> Line
    }
    val containerColor = when {
        item.isCurrentOrNext -> RustSoft
        item.isCompleted -> GreenSoft
        else -> Color.White
    }

    Surface(
        onClick = onToggle,
        color = containerColor,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.5.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = if (item.isCompleted) Green else if (item.isCurrentOrNext) Rust else Line,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = item.time,
                    color = if (item.isCompleted || item.isCurrentOrNext) Color.White else Ink,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    color = Ink,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (item.isCurrentOrNext) "A seguir · ${item.category}" else item.category,
                    color = if (item.isCurrentOrNext) Rust else Muted,
                    fontSize = 14.sp,
                    fontWeight = if (item.isCurrentOrNext) FontWeight.SemiBold else FontWeight.Normal
                )
            }

            IconButton(onClick = onToggle) {
                Icon(
                    imageVector = if (item.isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                    contentDescription = null,
                    tint = if (item.isCompleted) Green else if (item.isCurrentOrNext) Rust else Muted,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}
