package com.juniordev.daniq.features.onboarding.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OnboardingPage(onFinalizar: (String) -> Unit) {
    var pasoActual by remember { mutableStateOf(1) }
    var nombreUsuario by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D0F11))
            .padding(24.dp)
    ) {
        when (pasoActual) {
            1 -> PantallaBienvenida(onSiguiente = { pasoActual = 2 })
            2 -> PantallaBeneficios(onSiguiente = { pasoActual = 3 })
            3 -> PantallaRegistro(
                nombre = nombreUsuario,
                onNombreChange = { nombreUsuario = it },
                onFinalizar = { onFinalizar(nombreUsuario) },
                onVolver = { pasoActual = 2 }
            )
        }
    }
}

@Composable
fun PantallaBienvenida(onSiguiente: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Logo DQ
        Box(
            modifier = Modifier
                .size(150.dp)
                .background(Color(0xFF2E7D32), RoundedCornerShape(40.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "DQ",
                color = Color.White,
                fontSize = 60.sp,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Text(
            text = "Daniq",
            color = Color.White,
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "CONTROL INTELIGENTE DE GASTOS",
            color = Color(0xFF4CAF50),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "La herramienta definitiva para dominar tus finanzas personales con elegancia.",
            color = Color.Gray,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        
        Spacer(modifier = Modifier.height(64.dp))
        
        Button(
            onClick = onSiguiente,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
            shape = RoundedCornerShape(24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Empezar ahora", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
fun PantallaBeneficios(onSiguiente: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            text = "Tu dinero, tu libertad.",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Daniq ha sido diseñado para que el control financiero no sea una carga, sino un hábito placentero.",
            color = Color.Gray,
            fontSize = 16.sp,
            modifier = Modifier.padding(top = 16.dp)
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        ItemBeneficio(
            icono = Icons.Default.Shield,
            titulo = "Privacidad Total",
            descripcion = "Tus datos son 100% locales. Nada sale de tu teléfono.",
            colorIcono = Color(0xFF4CAF50)
        )
        ItemBeneficio(
            icono = Icons.Default.Timeline,
            titulo = "Control Real",
            descripcion = "Visualiza tus gastos y ahorros con claridad absoluta.",
            colorIcono = Color(0xFF2196F3)
        )
        ItemBeneficio(
            icono = Icons.Default.Bolt,
            titulo = "Rapidez Zen",
            descripcion = "Registra tus movimientos en segundos, sin complicaciones.",
            colorIcono = Color(0xFFFFC107)
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Indicador de pasos
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(20.dp, 4.dp).background(Color.Gray.copy(alpha = 0.3f), CircleShape))
                Box(modifier = Modifier.size(30.dp, 4.dp).background(Color(0xFF4CAF50), CircleShape))
            }
            
            FloatingActionButton(
                onClick = onSiguiente,
                containerColor = Color(0xFF4CAF50),
                shape = CircleShape
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Siguiente")
            }
        }
    }
}

@Composable
fun PantallaRegistro(
    nombre: String,
    onNombreChange: (String) -> Unit,
    onFinalizar: () -> Unit,
    onVolver: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        TextButton(onClick = onVolver) {
            Text("VOLVER A BENEFICIOS", color = Color(0xFF4CAF50), fontSize = 12.sp)
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFF2E7D32).copy(alpha = 0.2f), RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Bolt, contentDescription = null, tint = Color(0xFF4CAF50), modifier = Modifier.size(40.dp))
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Text(
            text = "El paso final.",
            color = Color.White,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Solo necesitamos un nombre para personalizar tu tablero y darte la bienvenida oficial.",
            color = Color.Gray,
            fontSize = 16.sp
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1C1E)),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("IDENTIDAD DIGITAL", color = Color.Gray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                TextField(
                    value = nombre,
                    onValueChange = onNombreChange,
                    placeholder = { Text("Tu nombre o apodo...", color = Color.DarkGray) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = Color(0xFF4CAF50)
                    )
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = onFinalizar,
                    enabled = nombre.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1B5E20),
                        disabledContainerColor = Color.DarkGray
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Check, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Finalizar Registro")
                }
            }
        }
    }
}

@Composable
fun ItemBeneficio(icono: ImageVector, titulo: String, descripcion: String, colorIcono: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(colorIcono.copy(alpha = 0.1f), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icono, contentDescription = null, tint = colorIcono)
        }
        Spacer(modifier = Modifier.width(20.dp))
        Column {
            Text(text = titulo, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = descripcion, color = Color.Gray, fontSize = 14.sp)
        }
    }
}
