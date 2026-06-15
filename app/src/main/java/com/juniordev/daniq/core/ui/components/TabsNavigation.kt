package com.juniordev.daniq.core.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.core.navigation.DestinoTab

@Composable
fun TabsNavigation(seleccionada: DestinoTab, onTabClick: (DestinoTab) -> Unit) {
    val tabs = listOf(
        DestinoTab.Inicio,
        DestinoTab.Bolsillos,
        DestinoTab.Reportes,
        DestinoTab.Perfil
    )

    // Contenedor principal con fondo oscuro oficial
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF09090B))
            .padding(start = 24.dp, end = 24.dp, bottom = 24.dp, top = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        // Barra Flotante con Glassmorphism
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.1f),
                            Color.White.copy(alpha = 0.02f)
                        )
                    ),
                    shape = RoundedCornerShape(24.dp)
                ),
            color = Color.White.copy(alpha = 0.05f),
            shape = RoundedCornerShape(24.dp),
            tonalElevation = 0.dp
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEach { tab ->
                    TabItem(
                        tab = tab,
                        esSeleccionado = seleccionada == tab,
                        onClick = { onTabClick(tab) }
                    )
                }
            }
        }
    }
}

@Composable
fun TabItem(
    tab: DestinoTab,
    esSeleccionado: Boolean,
    onClick: () -> Unit
) {
    val colorContenido by animateColorAsState(
        targetValue = if (esSeleccionado) Color(0xFF22C55E) else Color(0xFFA1A1AA),
        label = "colorContenido"
    )
    
    val bgAlpha by animateColorAsState(
        targetValue = if (esSeleccionado) Color(0xFF22C55E).copy(alpha = 0.1f) else Color.Transparent,
        label = "bgAlpha"
    )

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bgAlpha)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(vertical = 8.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = tab.icono,
                contentDescription = tab.titulo,
                tint = colorContenido,
                modifier = Modifier.size(24.dp)
            )
            
            if (esSeleccionado) {
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = tab.titulo,
                    color = Color(0xFF22C55E),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
        }
    }
}
