package com.example.projetopa.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.VolumeUp as OutlinedVolumeUp
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Ink
import com.example.projetopa.ui.theme.Line
import com.example.projetopa.ui.theme.Page

@Composable
fun MainTopBar(
    patientName: String = "Maria",
    patientInitial: String = "M",
    isAudioSpeaking: Boolean = false,
    isLargeFont: Boolean = false,
    onAudioClick: () -> Unit = {},
    onFontClick: () -> Unit = {},
    onProfileClick: (() -> Unit)? = null,
    onBackClick: (() -> Unit)? = null
) {
    Surface(color = Color.White, border = BorderStroke(1.dp, Line)) {
        Row(
            Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBackClick != null) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Voltar",
                        tint = Ink
                    )
                }
                Spacer(Modifier.width(4.dp))
            }

            Surface(
                color = Page,
                shape = RoundedCornerShape(12.dp),
                modifier = if (onProfileClick != null) {
                    Modifier.clickable { onProfileClick() }
                } else {
                    Modifier
                }
            ) {
                Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = GreenSoft, shape = CircleShape, modifier = Modifier.size(32.dp)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(patientInitial, color = Green, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                    Text(patientName, color = Ink, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(
                onClick = onAudioClick,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.5.dp, Green),
                modifier = Modifier.height(48.dp),
                colors = if (isAudioSpeaking) {
                    ButtonDefaults.outlinedButtonColors(
                        containerColor = GreenSoft
                    )
                } else {
                    ButtonDefaults.outlinedButtonColors()
                }
            ) {
                Icon(
                    imageVector = if (isAudioSpeaking) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Outlined.OutlinedVolumeUp,
                    contentDescription = "Ouvir",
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
                    ButtonDefaults.outlinedButtonColors(
                        containerColor = GreenSoft
                    )
                } else {
                    ButtonDefaults.outlinedButtonColors()
                }
            ) {
                Text("A+", color = if (isLargeFont) Green else Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
