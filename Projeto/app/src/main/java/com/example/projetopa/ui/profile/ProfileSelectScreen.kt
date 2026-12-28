package com.example.projetopa.ui.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page

@Composable
fun ProfileSelectScreen(
    viewModel: ProfileSelectViewModel = hiltViewModel(),
    onNavigateToSenior: () -> Unit = {},
    onNavigateToCrianca: () -> Unit = {},
    onNavigateToCuidador: () -> Unit = {},
    onCreateNewProfile: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    ProfileSelectScreenContent(
        profiles = state.profiles,
        onSelectProfile = { perfil ->
            viewModel.selectProfile(perfil)
            when (perfil.tipo) {
                TipoPerfil.UTENTE -> onNavigateToSenior()
                TipoPerfil.CRIANCA -> onNavigateToCrianca()
                TipoPerfil.CUIDADOR -> onNavigateToCuidador()
            }
        },
        onCreateNewProfile = onCreateNewProfile
    )
}

@Composable
fun ProfileSelectScreenContent(
    profiles: List<PerfilEntity>,
    onSelectProfile: (PerfilEntity) -> Unit = {},
    onCreateNewProfile: () -> Unit = {}
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Page)
    ) {
        // Top Header
        Surface(color = Color.White, border = BorderStroke(1.dp, Line)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Seleção de Perfil",
                    color = Ink,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column {
                Text(
                    text = "Quem vai utilizar?",
                    color = Ink,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Escolha um perfil existente ou crie um novo.",
                    color = Muted,
                    fontSize = 17.sp
                )
            }

            if (profiles.isEmpty()) {
                Surface(
                    color = Color.White,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, Line),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Nenhum perfil encontrado.",
                            color = Muted,
                            fontSize = 16.sp
                        )
                    }
                }
            } else {
                profiles.forEach { perfil ->
                    ProfileCard(perfil = perfil, onClick = { onSelectProfile(perfil) })
                }
            }
        }

        // Bottom Create Button
        Surface(
            color = Color.White,
            border = BorderStroke(1.dp, Line),
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                Button(
                    onClick = onCreateNewProfile,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Add,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = "Criar Novo Perfil",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileCard(
    perfil: PerfilEntity,
    onClick: () -> Unit
) {
    val (icon, typeLabel, bgColor) = when (perfil.tipo) {
        TipoPerfil.UTENTE -> Triple(Icons.Outlined.Person, "Sénior", GreenSoft)
        TipoPerfil.CRIANCA -> Triple(Icons.Outlined.ChildCare, "Criança", Color(0xFFFFF7ED))
        TipoPerfil.CUIDADOR -> Triple(Icons.Outlined.MedicalServices, "Cuidador", Color(0xFFEFF6FF))
    }

    val accentColor = when (perfil.tipo) {
        TipoPerfil.UTENTE -> Green
        TipoPerfil.CRIANCA -> Color(0xFFEA580C)
        TipoPerfil.CUIDADOR -> Color(0xFF0284C7)
    }

    Surface(
        onClick = onClick,
        color = Color.White,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.5.dp, Line),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = bgColor,
                shape = CircleShape,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = perfil.nome,
                    color = Ink,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Perfil $typeLabel",
                    color = accentColor,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Surface(
                color = bgColor,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Entrar",
                    color = accentColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 780)
@Composable
private fun ProfileSelectScreenPreview() {
    MaterialTheme {
        ProfileSelectScreenContent(
            profiles = listOf(
                PerfilEntity(id = 1, nome = "Maria Silva", tipo = TipoPerfil.UTENTE),
                PerfilEntity(id = 2, nome = "Lucas (Neto)", tipo = TipoPerfil.CRIANCA),
                PerfilEntity(id = 3, nome = "Ana (Cuidadora)", tipo = TipoPerfil.CUIDADOR)
            )
        )
    }
}
