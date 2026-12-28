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
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChildCare
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.example.projetopa.data.db.enums.TipoPerfil
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page

@Composable
fun CreateProfileScreen(
    viewModel: CreateProfileViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {},
    onProfileCreatedSenior: () -> Unit = {},
    onProfileCreatedCrianca: () -> Unit = {},
    onProfileCreatedCuidador: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    CreateProfileScreenContent(
        name = state.name,
        selectedTipo = state.selectedTipo,
        onNameChange = { viewModel.updateName(it) },
        onTipoSelect = { viewModel.selectTipo(it) },
        onBackClick = onBackClick,
        onSubmit = {
            viewModel.createProfile { tipo ->
                when (tipo) {
                    TipoPerfil.UTENTE -> onProfileCreatedSenior()
                    TipoPerfil.CRIANCA -> onProfileCreatedCrianca()
                    TipoPerfil.CUIDADOR -> onProfileCreatedCuidador()
                }
            }
        }
    )
}

@Composable
fun CreateProfileScreenContent(
    name: String,
    selectedTipo: TipoPerfil,
    onNameChange: (String) -> Unit = {},
    onTipoSelect: (TipoPerfil) -> Unit = {},
    onBackClick: () -> Unit = {},
    onSubmit: () -> Unit = {}
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(Page)
    ) {
        // Top Header
        Surface(color = Color.White, border = BorderStroke(1.dp, Line)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Voltar",
                        tint = Ink
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Criar Perfil",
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
                    text = "Novo Utilizador",
                    color = Ink,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "Introduza o nome e selecione o tipo de perfil.",
                    color = Muted,
                    fontSize = 17.sp
                )
            }

            // Name Input Box
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, Line),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Nome do Utilizador",
                        color = Ink,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = name,
                        onValueChange = onNameChange,
                        placeholder = { Text("Ex.: Maria, Lucas ou Ana", color = Muted) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Green,
                            unfocusedBorderColor = Line
                        ),
                        singleLine = true
                    )
                }
            }

            Text(
                text = "Tipo de Utilizador",
                color = Ink,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            // 3 Option Cards
            TipoSelectionCard(
                tipo = TipoPerfil.UTENTE,
                title = "Sénior",
                description = "Acesso às tarefas de saúde, rotina diária e medicação.",
                icon = Icons.Outlined.Person,
                accentColor = Green,
                bgColor = GreenSoft,
                isSelected = selectedTipo == TipoPerfil.UTENTE,
                onSelect = { onTipoSelect(TipoPerfil.UTENTE) }
            )

            TipoSelectionCard(
                tipo = TipoPerfil.CRIANCA,
                title = "Criança",
                description = "Interface simplificada e adaptada para crianças.",
                icon = Icons.Outlined.ChildCare,
                accentColor = Color(0xFFEA580C),
                bgColor = Color(0xFFFFF7ED),
                isSelected = selectedTipo == TipoPerfil.CRIANCA,
                onSelect = { onTipoSelect(TipoPerfil.CRIANCA) }
            )

            TipoSelectionCard(
                tipo = TipoPerfil.CUIDADOR,
                title = "Cuidador",
                description = "Painel de acompanhamento, relatórios e gestão.",
                icon = Icons.Outlined.MedicalServices,
                accentColor = Color(0xFF0284C7),
                bgColor = Color(0xFFEFF6FF),
                isSelected = selectedTipo == TipoPerfil.CUIDADOR,
                onSelect = { onTipoSelect(TipoPerfil.CUIDADOR) }
            )
        }

        // Bottom Action Button
        Surface(
            color = Color.White,
            border = BorderStroke(1.dp, Line),
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                Button(
                    onClick = onSubmit,
                    enabled = name.isNotBlank(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                ) {
                    Text(
                        text = "Criar Perfil e Entrar",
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
private fun TipoSelectionCard(
    tipo: TipoPerfil,
    title: String,
    description: String,
    icon: ImageVector,
    accentColor: Color,
    bgColor: Color,
    isSelected: Boolean,
    onSelect: () -> Unit
) {
    val borderColor = if (isSelected) accentColor else Line
    val cardBg = if (isSelected) bgColor else Color.White

    Surface(
        onClick = onSelect,
        color = cardBg,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, borderColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = if (isSelected) Color.White else bgColor,
                shape = CircleShape,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    color = Ink,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = description,
                    color = Muted,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 380, heightDp = 780)
@Composable
private fun CreateProfileScreenPreview() {
    MaterialTheme {
        CreateProfileScreenContent(
            name = "Lucas",
            selectedTipo = TipoPerfil.CRIANCA
        )
    }
}
