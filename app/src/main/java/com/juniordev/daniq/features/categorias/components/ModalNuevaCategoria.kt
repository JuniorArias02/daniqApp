package com.juniordev.daniq.features.categorias.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalNuevaCategoria(
    onDismiss: () -> Unit,
    onGuardar: (nombre: String, icono: String, color: String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState()
    var nombre by remember { mutableStateOf("") }
    var colorSeleccionado by remember { mutableStateOf("#22C55E") }
    var iconoSeleccionado by remember { mutableStateOf("Category") }

    val iconosDisponibles = listOf(
        "ShoppingCart" to Icons.Default.ShoppingCart,
        "Restaurant" to Icons.Default.Restaurant,
        "DirectionsCar" to Icons.Default.DirectionsCar,
        "Home" to Icons.Default.Home,
        "Bolt" to Icons.Default.Bolt,
        "MedicalServices" to Icons.Default.MedicalServices,
        "School" to Icons.Default.School,
        "Payments" to Icons.Default.Payments,
        "LocalMovies" to Icons.Default.LocalMovies,
        "Checkroom" to Icons.Default.Checkroom,
        "FitnessCenter" to Icons.Default.FitnessCenter,
        "Redeem" to Icons.Default.Redeem
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFF161B22),
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .size(width = 40.dp, height = 4.dp)
                    .background(Color(0xFF30363D), CircleShape)
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 48.dp)
                .navigationBarsPadding()
                .imePadding()
        ) {
            Text(
                "Nueva Categoría",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                "PERSONALIZA TU CLASIFICACIÓN",
                color = Color(0xFF22C55E),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )
            
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                "NOMBRE DE LA CATEGORÍA",
                color = Color.Gray,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 4.dp, bottom = 8.dp)
            )
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                placeholder = { Text("Ej. Compras, Salud...", color = Color.Gray.copy(alpha = 0.5f)) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF0D1117),
                    unfocusedContainerColor = Color(0xFF0D1117),
                    focusedBorderColor = Color(0xFF22C55E),
                    unfocusedBorderColor = Color(0xFF30363D),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color(0xFF22C55E)
                ),
                shape = RoundedCornerShape(16.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text("SELECCIONA UN ICONO", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 4.dp, bottom = 12.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(6),
                modifier = Modifier.height(110.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(iconosDisponibles) { (nombreIcono, icon) ->
                    Box(
                        modifier = Modifier
                            .aspectRatio(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (iconoSeleccionado == nombreIcono) Color(0xFF22C55E).copy(alpha = 0.15f)
                                else Color(0xFF30363D).copy(alpha = 0.2f)
                            )
                            .border(
                                1.dp,
                                if (iconoSeleccionado == nombreIcono) Color(0xFF22C55E) else Color.Transparent,
                                RoundedCornerShape(12.dp)
                            )
                            .clickable { iconoSeleccionado = nombreIcono },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (iconoSeleccionado == nombreIcono) Color(0xFF22C55E) else Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("COLOR DE IDENTIFICACIÓN", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 4.dp, bottom = 12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                val colores = listOf("#22C55E", "#3B82F6", "#EF4444", "#F59E0B", "#8B5CF6", "#EC4899")
                colores.forEach { hex ->
                    val colorHex = try { Color(android.graphics.Color.parseColor(hex)) } catch (e: Exception) { Color(0xFF22C55E) }
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(colorHex)
                            .border(
                                2.dp,
                                if (colorSeleccionado == hex) Color.White else Color.Transparent,
                                CircleShape
                            )
                            .clickable { colorSeleccionado = hex }
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { if (nombre.isNotEmpty()) onGuardar(nombre, iconoSeleccionado, colorSeleccionado) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF22C55E),
                    contentColor = Color.Black,
                    disabledContainerColor = Color(0xFF22C55E).copy(alpha = 0.2f)
                ),
                shape = RoundedCornerShape(16.dp),
                enabled = nombre.isNotEmpty()
            ) {
                Text("Crear Categoría", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}
