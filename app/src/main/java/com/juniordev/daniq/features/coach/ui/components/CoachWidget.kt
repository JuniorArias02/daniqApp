package com.juniordev.daniq.features.coach.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Warning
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
import androidx.hilt.navigation.compose.hiltViewModel
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.viewmodel.CoachViewModel

@Composable
fun CoachWidget(
    viewModel: CoachViewModel = hiltViewModel()
) {
    val consejo by viewModel.consejoActual.collectAsState()

    AnimatedContent(
        targetState = consejo,
        label = "CoachAnimation",
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
    ) { item ->
        item?.let { consejoItem ->
            val colorPrincipal = when (consejoItem.tipo) {
                TipoConsejo.INFORMATIVO -> Color(0xFF3B82F6)
                TipoConsejo.PELIGRO -> Color(0xFFEF4444)
                TipoConsejo.ADVERTENCIA -> Color(0xFFF59E0B)
                TipoConsejo.MOTIVADOR -> Color(0xFF22C55E)
            }

            // Animación de respiración para el brillo sutil
            val infiniteTransition = rememberInfiniteTransition(label = "Glow")
            val alpha by infiniteTransition.animateFloat(
                initialValue = 0.05f,
                targetValue = 0.15f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1500),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "AlphaGlow"
            )

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        brush = Brush.verticalGradient(
                            listOf(
                                colorPrincipal.copy(alpha = 0.5f),
                                colorPrincipal.copy(alpha = 0.1f)
                            )
                        ),
                        shape = RoundedCornerShape(28.dp)
                    ),
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(28.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(colorPrincipal.copy(alpha = alpha), Color.Transparent),
                                center = Alignment.TopStart.let { androidx.compose.ui.geometry.Offset(0f, 0f) }
                            )
                        )
                ) {
                    Row(
                        modifier = Modifier
                            .padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Icono con efecto de "Portal"
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(colorPrincipal.copy(alpha = 0.1f))
                                .border(0.5.dp, colorPrincipal.copy(alpha = 0.3f), RoundedCornerShape(18.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when(consejoItem.tipo) {
                                    TipoConsejo.PELIGRO -> Icons.Default.Warning
                                    TipoConsejo.INFORMATIVO -> Icons.Default.Info
                                    TipoConsejo.ADVERTENCIA -> Icons.Default.Lightbulb
                                    else -> Icons.Default.AutoAwesome
                                },
                                contentDescription = null,
                                tint = colorPrincipal,
                                modifier = Modifier.size(26.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "CONSEJO DEL COACH",
                                    color = colorPrincipal,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = 1.5.sp
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .background(colorPrincipal, CircleShape)
                                )
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = consejoItem.mensaje,
                                color = Color(0xFFFAFAFA),
                                fontSize = 15.sp,
                                lineHeight = 22.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}