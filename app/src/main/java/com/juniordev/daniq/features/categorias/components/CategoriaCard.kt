package com.juniordev.daniq.features.categorias.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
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
fun CategoriaCard(
    id: Int,
    nombre: String,
    icono: String,
    colorHex: String,
    onDelete: () -> Unit
) {
    val colorBase = try {
        Color(android.graphics.Color.parseColor(colorHex))
    } catch (e: Exception) {
        Color(0xFF22C55E)
    }

    val iconVector = when (icono) {
        "ShoppingCart" -> Icons.Default.ShoppingCart
        "Restaurant" -> Icons.Default.Restaurant
        "DirectionsCar" -> Icons.Default.DirectionsCar
        "Home" -> Icons.Default.Home
        "Bolt" -> Icons.Default.Bolt
        "MedicalServices" -> Icons.Default.MedicalServices
        "School" -> Icons.Default.School
        "Payments" -> Icons.Default.Payments
        "LocalMovies" -> Icons.Default.LocalMovies
        "Checkroom" -> Icons.Default.Checkroom
        "FitnessCenter" -> Icons.Default.FitnessCenter
        "Redeem" -> Icons.Default.Redeem
        else -> Icons.Default.Category
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                ),
                shape = RoundedCornerShape(24.dp)
            ),
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.05f)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(colorBase.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = iconVector,
                        contentDescription = null,
                        tint = colorBase,
                        modifier = Modifier.size(22.dp)
                    )
                }
                
                if (id != 99) { // Solo mostrar botón de eliminar si no es de sistema
                    IconButton(
                        onClick = onDelete, 
                        modifier = Modifier
                            .size(28.dp)
                            .background(Color.White.copy(alpha = 0.05f), CircleShape)
                    ) {
                        Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color(0xFFEF4444).copy(alpha = 0.5f), modifier = Modifier.size(14.dp))
                    }
                }
            }

            Column {
                Text(
                    text = nombre,
                    color = Color(0xFFFAFAFA),
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = (-0.5).sp
                )
                Text(
                    text = "CATEGORÍA",
                    color = Color(0xFFA1A1AA),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
