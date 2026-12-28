package com.example.projetopa.ui.ajuda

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
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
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
import com.example.projetopa.data.model.CaregiverContact
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page
import com.example.projetopa.ui.theme.Red
import com.example.projetopa.ui.theme.RustSoft

@Composable
fun AjudaScreen(
    viewModel: AjudaViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    AjudaScreenContent(
        state = state,
        onBackClick = onBackClick,
        onAudioClick = { viewModel.toggleAudio() },
        onFontClick = { viewModel.toggleFontScale() },
        onSendAlert = { viewModel.sendCaregiverAlert() }
    )
}

@Composable
fun AjudaScreenContent(
    state: AjudaUiState,
    onBackClick: () -> Unit = {},
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onSendAlert: () -> Unit = {}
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
                    imageVector = Icons.Outlined.Call,
                    contentDescription = null,
                    tint = Red,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Ajuda & Emergência",
                        color = Ink,
                        fontSize = titleFontSize,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Contactos diretos e apoio rápido",
                        color = Muted,
                        fontSize = 15.sp
                    )
                }
            }

            if (state.isAlertSent) {
                Surface(
                    color = GreenSoft,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, Green),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            tint = Green,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = state.alertMessage,
                            color = Green,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Big 112 Emergency Button
            Surface(
                onClick = {},
                color = RustSoft,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, Red),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Call,
                        contentDescription = null,
                        tint = Red,
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Ligar para o 112",
                            color = Red,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Emergência Médica Nacional",
                            color = Ink,
                            fontSize = 15.sp
                        )
                    }
                }
            }

            // Send Quick Caregiver Alert Button
            Button(
                onClick = onSendAlert,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Red),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.NotificationsActive,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "Enviar Alerta de Apoio",
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(4.dp))
            Text(
                text = "Contactos de Apoio",
                color = Muted,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            state.contacts.forEach { contact ->
                ContactCard(contact = contact)
            }
        }
    }
}

@Composable
private fun ContactCard(contact: CaregiverContact) {
    Surface(
        color = Color.White,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Line),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.AccountCircle,
                contentDescription = null,
                tint = Green,
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = contact.name,
                    color = Ink,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = contact.role,
                    color = Muted,
                    fontSize = 14.sp
                )
            }
            OutlinedButton(
                onClick = {},
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, Green),
                modifier = Modifier.height(44.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.Call,
                    contentDescription = null,
                    tint = Green,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Ligar",
                    color = Green,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}
