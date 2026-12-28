package com.example.projetopa.ui.cuidador

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import com.example.projetopa.data.db.entity.PerfilEntity
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.components.Tile
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Page

private val BlueAccent = Color(0xFF0284C7)
private val BlueSoft = Color(0xFFEFF6FF)

@Composable
fun CuidadorHomeScreen(
    viewModel: CuidadorHomeViewModel = hiltViewModel(),
    onChangeProfileClick: () -> Unit = {},
    onCarePlanClick: (Long?) -> Unit = {},
    onMedicationClick: (Long?) -> Unit = {},
    onGuidesClick: () -> Unit = {},
    onAlertsClick: (Long?) -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()
    val selectedId = state.selectedPatient?.id

    CuidadorHomeScreenContent(
        state = state,
        onSelectPatient = viewModel::selectPatient,
        onAudioClick = viewModel::toggleAudio,
        onFontClick = viewModel::toggleFontScale,
        onChangeProfileClick = onChangeProfileClick,
        onCarePlanClick = { onCarePlanClick(selectedId) },
        onMedicationClick = { onMedicationClick(selectedId) },
        onGuidesClick = onGuidesClick,
        onAlertsClick = { onAlertsClick(selectedId) }
    )
}

@Composable
fun CuidadorHomeScreenContent(
    state: CuidadorHomeUiState,
    onSelectPatient: (Long) -> Unit = {},
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onChangeProfileClick: () -> Unit = {},
    onCarePlanClick: () -> Unit = {},
    onMedicationClick: () -> Unit = {},
    onGuidesClick: () -> Unit = {},
    onAlertsClick: () -> Unit = {}
) {
    val activePatientName = state.selectedPatient?.nome ?: "Nenhum utente registado"

    Column(
        Modifier
            .fillMaxSize()
            .background(Page)
    ) {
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
            Column {
                Text(
                    text = "Painel do Cuidador",
                    color = Ink,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Acompanhamento de $activePatientName",
                    color = BlueAccent,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (state.patients.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Utentes registados",
                        color = Ink,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 2.dp)
                    ) {
                        items(state.patients, key = { it.id }) { patient ->
                            val isSelected = patient.id == state.selectedPatient?.id
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectPatient(patient.id) },
                                label = { Text(patient.nome, maxLines = 1) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = BlueAccent,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // Status Overview Banner (non-clinical routine summary)
            Surface(
                color = BlueSoft,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.5.dp, BlueAccent),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (state.morningMedicationConfirmed) {
                            Icons.Outlined.CheckCircle
                        } else {
                            Icons.Outlined.Schedule
                        },
                        contentDescription = null,
                        tint = BlueAccent,
                        modifier = Modifier.size(36.dp)
                    )
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            text = if (state.selectedPatient != null) {
                                "Rotina de ${state.selectedPatient.nome}"
                            } else {
                                "Sem utente selecionado"
                            },
                            color = Ink,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = state.morningMedicationStatusText,
                            color = BlueAccent,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "${state.pendingScheduleCount} atividades pendentes hoje",
                            color = Ink,
                            fontSize = 13.sp
                        )
                    }
                }
            }

            // 2x2 Grid Tiles aligned with caregiver permissions
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile(
                    label = "Plano Cuidados",
                    icon = Icons.Outlined.MedicalServices,
                    accent = BlueAccent,
                    filled = true,
                    onClick = onCarePlanClick
                )
                Tile(
                    label = "Medicação",
                    icon = Icons.Outlined.Medication,
                    accent = BlueAccent,
                    onClick = onMedicationClick
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Tile(
                    label = "Guias",
                    icon = Icons.Outlined.AutoStories,
                    accent = BlueAccent,
                    onClick = onGuidesClick
                )
                Tile(
                    label = "Alertas",
                    icon = Icons.Outlined.Notifications,
                    accent = BlueAccent,
                    onClick = onAlertsClick
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 780)
@Composable
private fun CuidadorHomeScreenPreview() {
    val samplePatients = listOf(
        PerfilEntity(id = 1, nome = "Maria Silva", tipo = TipoPerfil.UTENTE, tamanhoLetra = 20, altoContraste = false),
        PerfilEntity(id = 2, nome = "João Costa", tipo = TipoPerfil.UTENTE, tamanhoLetra = 18, altoContraste = false)
    )
    MaterialTheme {
        CuidadorHomeScreenContent(
            state = CuidadorHomeUiState(
                caregiverName = "Ana",
                patients = samplePatients,
                selectedPatient = samplePatients.first(),
                pendingScheduleCount = 3
            )
        )
    }
}