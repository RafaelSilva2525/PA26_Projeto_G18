package com.example.projetopa.ui.perguntar

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Send
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projetopa.data.model.ChatMessage
import com.example.projetopa.ui.components.MainTopBar
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Muted
import com.example.projetopa.ui.theme.Page

@Composable
fun PerguntarScreen(
    viewModel: PerguntarViewModel = hiltViewModel(),
    onBackClick: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    PerguntarScreenContent(
        state = state,
        onBackClick = onBackClick,
        onAudioClick = { viewModel.toggleAudio() },
        onFontClick = { viewModel.toggleFontScale() },
        onSendMessage = { viewModel.sendMessage(it) }
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PerguntarScreenContent(
    state: PerguntarUiState,
    onBackClick: () -> Unit = {},
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onSendMessage: (String) -> Unit = {}
) {
    var inputText by remember { mutableStateOf("") }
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
                .weight(1f)
                .padding(horizontal = 18.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.ChatBubbleOutline,
                    contentDescription = null,
                    tint = Green,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Perguntar ao Assistente",
                        color = Ink,
                        fontSize = titleFontSize,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Escreva ou toque numa questão rápida",
                        color = Muted,
                        fontSize = 15.sp
                    )
                }
            }

            // Quick Prompt Chips
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            ) {
                state.quickPrompts.forEach { prompt ->
                    Surface(
                        onClick = { onSendMessage(prompt) },
                        color = GreenSoft,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Green)
                    ) {
                        Text(
                            text = prompt,
                            color = Green,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            // Messages list
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.messages) { msg ->
                    ChatBubble(message = msg)
                }
            }
        }

        // Bottom Input Row
        Surface(
            color = Color.White,
            border = BorderStroke(1.dp, Line),
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        onSendMessage("Gostava de saber mais informações sobre as minhas atividades de hoje.")
                    }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Mic,
                        contentDescription = "Voz",
                        tint = Green,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(Modifier.width(4.dp))

                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Escreva a sua dúvida...", color = Muted) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Green,
                        unfocusedBorderColor = Line
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(
                        onSend = {
                            if (inputText.isNotBlank()) {
                                onSendMessage(inputText)
                                inputText = ""
                            }
                        }
                    )
                )

                Spacer(Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            onSendMessage(inputText)
                            inputText = ""
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Green),
                    modifier = Modifier.height(52.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Send,
                        contentDescription = "Enviar",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage) {
    val isUser = message.isUser
    val alignment = if (isUser) Alignment.End else Alignment.Start
    val bgColor = if (isUser) Green else GreenSoft
    val textColor = if (isUser) Color.White else Ink

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Surface(
            color = bgColor,
            shape = RoundedCornerShape(
                topStart = 14.dp,
                topEnd = 14.dp,
                bottomStart = if (isUser) 14.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 14.dp
            ),
            border = if (!isUser) BorderStroke(1.dp, Line) else null
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = message.text,
                    color = textColor,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = message.timestamp,
                    color = if (isUser) Color.White.copy(alpha = 0.8f) else Muted,
                    fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}
