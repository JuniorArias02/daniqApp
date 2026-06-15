package com.juniordev.daniq.features.bolsillos.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.features.bolsillos.domain.model.MovimientoBolsilloUI

@Composable
fun MovimientoBolsilloItem(movimiento: MovimientoBolsilloUI) {
    val colorIcono = when (movimiento.tipo) {
        "APORTE" -> Color(0xFF22C55E)
        "RETIRO" -> Color(0xFFEF4444)
        else -> Color(0xFF3B82F6) // GASTO en reserva
    }

    val icono = when (movimiento.tipo) {
        "APORTE" -> Icons.Default.ArrowUpward
        "RETIRO" -> Icons.Default.ArrowDownward
        else -> Icons.Default.ShoppingBag
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.03f)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(colorIcono.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icono,
                        contentDescription = null,
                        tint = colorIcono,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = movimiento.descripcion,
                        color = Color(0xFFFAFAFA),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = movimiento.fechaStr,
                        color = Color(0xFFA1A1AA),
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }
            }

            Text(
                text = (if (movimiento.esPositivo) "+" else "-") + " " + movimiento.montoStr,
                color = if (movimiento.esPositivo) Color(0xFF22C55E) else Color(0xFFFAFAFA),
                fontSize = 16.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}
