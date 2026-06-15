package com.juniordev.daniq.features.movimientos.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.core.common.formatters.formatearAMoneda
import com.juniordev.daniq.core.common.formatters.formatearFechaCorta
import com.juniordev.daniq.features.movimientos.domain.model.MovimientoUI
import com.juniordev.daniq.features.movimientos.domain.model.TipoMovimiento

@Composable
fun MovimientoItem(movimiento: MovimientoUI) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.03f)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono segun tipo
            val colorTipo = if (movimiento.tipo == TipoMovimiento.INGRESO) Color(0xFF22C55E) else Color(0xFFEF4444)
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(colorTipo.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (movimiento.tipo == TipoMovimiento.INGRESO) Icons.AutoMirrored.Filled.TrendingUp else Icons.AutoMirrored.Filled.TrendingDown,
                    contentDescription = null,
                    tint = colorTipo,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = movimiento.descripcion,
                    color = Color(0xFFFAFAFA),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp
                )
                
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 2.dp)) {
                    Text(
                        text = movimiento.fecha.formatearFechaCorta(),
                        color = Color(0xFFA1A1AA),
                        fontSize = 12.sp
                    )
                    
                    if (movimiento.bolsilloNombre != null) {
                        Text(" • ", color = Color(0xFFA1A1AA).copy(alpha = 0.5f), fontSize = 12.sp)
                        Text(
                            text = movimiento.bolsilloNombre.uppercase(),
                            color = (movimiento.bolsilloColor ?: Color(0xFF3B82F6)).copy(alpha = 0.8f),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                    }
                }
            }

            // Monto
            Text(
                text = (if (movimiento.tipo == TipoMovimiento.INGRESO) "+" else "-") + " " + movimiento.monto.formatearAMoneda(),
                color = if (movimiento.tipo == TipoMovimiento.INGRESO) Color(0xFF22C55E) else Color(0xFFFAFAFA),
                fontWeight = FontWeight.Black,
                fontSize = 16.sp
            )
        }
    }
}
