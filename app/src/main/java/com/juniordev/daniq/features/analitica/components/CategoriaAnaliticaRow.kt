package com.juniordev.daniq.features.analitica.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CategoriaAnaliticaRow(nombre: String, monto: String, porcentaje: Float, color: Color) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.03f)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(color, CircleShape)
                            .border(2.dp, color.copy(alpha = 0.3f), CircleShape)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(nombre, color = Color(0xFFFAFAFA), fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                }
                Text(monto, color = Color(0xFFFAFAFA), fontSize = 15.sp, fontWeight = FontWeight.Black)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .background(Color.White.copy(alpha = 0.05f), CircleShape)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(porcentaje.coerceIn(0.01f, 1f))
                        .fillMaxHeight()
                        .background(
                            brush = Brush.horizontalGradient(listOf(color.copy(alpha = 0.6f), color)),
                            shape = CircleShape
                        )
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    "${(porcentaje * 100).toInt()}% del total", 
                    color = Color(0xFFA1A1AA), 
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}
