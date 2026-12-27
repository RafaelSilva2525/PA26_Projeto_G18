package com.example.projetopa.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.projetopa.ui.theme.Ink

@Composable
fun RowScope.Tile(
    label: String,
    icon: ImageVector,
    accent: Color,
    filled: Boolean = false,
    textColor: Color = Ink,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        color = if (filled) accent else Color.White,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.5.dp, accent),
        modifier = Modifier
            .weight(1f)
            .heightIn(min = 136.dp)
    ) {
        Column(
            Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, null, Modifier.size(42.dp), tint = if (filled) Color.White else accent)
            Spacer(Modifier.height(12.dp))
            Text(
                label,
                color = if (filled) Color.White else textColor,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
