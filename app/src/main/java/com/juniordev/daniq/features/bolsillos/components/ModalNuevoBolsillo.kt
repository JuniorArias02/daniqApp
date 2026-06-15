package com.juniordev.daniq.features.bolsillos.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.github.skydoves.colorpicker.compose.HsvColorPicker
import com.github.skydoves.colorpicker.compose.rememberColorPickerController
import com.juniordev.daniq.core.common.formatters.extraerMontoNumerico
import com.juniordev.daniq.core.common.formatters.formatearSinSimbolo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ModalNuevoBolsillo(
    bolsilloId: Int? = null,
    nombreInicial: String = "",
    colorInicial: String = "#22C55E",
    imagenInicial: String? = null,
    metaMontoInicial: Double = 0.0,
    onDismiss: () -> Unit,
    onGuardar: (nombre: String, color: String, imagenUri: String?, metaMonto: Double) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var nombre by remember { mutableStateOf(nombreInicial) }
    var metaMontoText by remember { 
        mutableStateOf(if (metaMontoInicial > 0) metaMontoInicial.formatearSinSimbolo() else "") 
    }
    
    val controller = rememberColorPickerController()
    var colorSeleccionado by remember { 
        mutableStateOf(
            try { Color(android.graphics.Color.parseColor(colorInicial)) } catch (e: Exception) { Color(0xFF22C55E) }
        )
    }
    var imagenUri by remember { 
        mutableStateOf<Uri?>(imagenInicial?.let { Uri.parse(it) }) 
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) imagenUri = uri
    }

    val coloresPredefinidos = listOf(
        Color(0xFF22C55E), Color(0xFF3B82F6), Color(0xFFEF4444), 
        Color(0xFFF59E0B), Color(0xFF7C3AED), Color(0xFFEC4899),
        Color(0xFF06B6D4), Color(0xFF8B5CF6), Color(0xFF10B981)
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = Color(0xFF121214),
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = if (bolsilloId != null) "Editar Reserva" else "Nueva Reserva",
                        color = Color(0xFFFAFAFA),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "ORGANIZA TUS METAS",
                        color = Color(0xFFA1A1AA),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.05f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                        .size(40.dp)
                ) {
                    Icon(Icons.Default.Close, contentDescription = "Cerrar", tint = Color.White, modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Nombre Input
            SectionTitle(titulo = "¿CÓMO SE LLAMARÁ ESTA RESERVA?")
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                placeholder = { Text("Ej. Viaje, Fondo de Emergencia...", color = Color(0xFFA1A1AA).copy(alpha = 0.5f)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF22C55E),
                    unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
                    focusedContainerColor = Color.White.copy(alpha = 0.03f),
                    unfocusedContainerColor = Color.White.copy(alpha = 0.03f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Meta Monto Input
            SectionTitle(titulo = "¿CUÁNTO DINERO ESPERAS AHORRAR?")
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = metaMontoText,
                onValueChange = { nuevoValor ->
                    val numerico = nuevoValor.extraerMontoNumerico()
                    metaMontoText = if (numerico > 0) numerico.formatearSinSimbolo() else ""
                },
                placeholder = { Text("Ej. 2.000.000", color = Color(0xFFA1A1AA).copy(alpha = 0.5f)) },
                prefix = { Text("$ ", color = Color(0xFF22C55E), fontWeight = FontWeight.Bold) },
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF22C55E),
                    unfocusedBorderColor = Color.White.copy(alpha = 0.1f),
                    focusedContainerColor = Color.White.copy(alpha = 0.03f),
                    unfocusedContainerColor = Color.White.copy(alpha = 0.03f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Color Picker
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                SectionTitle(titulo = "COLOR IDENTIFICADOR")
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(colorSeleccionado, CircleShape)
                        .border(2.dp, Color.White.copy(alpha = 0.2f), CircleShape)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.03f))
                    .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(24.dp))
                    .padding(16.dp)
            ) {
                HsvColorPicker(
                    modifier = Modifier.fillMaxSize(),
                    controller = controller,
                    onColorChanged = { colorEnvelope ->
                        colorSeleccionado = colorEnvelope.color
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(coloresPredefinidos) { color ->
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(color, CircleShape)
                            .border(
                                width = if (colorSeleccionado.toArgb() == color.toArgb()) 2.dp else 0.dp,
                                color = Color.White,
                                shape = CircleShape
                            )
                            .clickable { 
                                colorSeleccionado = color
                                controller.selectByColor(color, true)
                            }
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Imagen
            SectionTitle(titulo = "IMAGEN PERSONALIZADA (OPCIONAL)")
            Spacer(modifier = Modifier.height(12.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.03f))
                    .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(24.dp))
                    .clickable { launcher.launch("image/*") },
                contentAlignment = Alignment.Center
            ) {
                if (imagenUri != null) {
                    AsyncImage(
                        model = imagenUri,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("CAMBIAR IMAGEN", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Black)
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Default.Image, contentDescription = null, tint = Color(0xFFA1A1AA).copy(alpha = 0.3f), modifier = Modifier.size(40.dp))
                        Text("SUBIR FOTO", color = Color(0xFFA1A1AA).copy(alpha = 0.3f), fontSize = 11.sp, fontWeight = FontWeight.Black)
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Botón Guardar
            Button(
                onClick = {
                    if (nombre.isNotBlank()) {
                        val colorHex = String.format("#%06X", 0xFFFFFF and colorSeleccionado.toArgb())
                        onGuardar(nombre, colorHex, imagenUri?.toString(), metaMontoText.extraerMontoNumerico())
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = if (bolsilloId != null) "GUARDAR CAMBIOS" else "CREAR RESERVA",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.Black
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun SectionTitle(titulo: String) {
    Text(
        text = titulo,
        color = Color(0xFFA1A1AA),
        fontSize = 11.sp,
        fontWeight = FontWeight.Black,
        letterSpacing = 1.sp
    )
}
