package com.juniordev.daniq.features.configuracion.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.NoEncryption
import androidx.compose.material.icons.filled.Password
import androidx.compose.material.icons.filled.Pattern
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeleccionSeguridadView(
    tipoActual: TipoSeguridad,
    onBack: () -> Unit,
    onSelect: (TipoSeguridad) -> Unit
) {
    Scaffold(
        containerColor = Color(0xFF09090B),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Método de Bloqueo", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text("SEGURIDAD", color = Color.Gray, fontSize = 10.sp, letterSpacing = 1.sp)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF09090B))
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
        ) {
            item {
                OpcionSeguridadCard(
                    titulo = "Ninguno",
                    descripcion = "Sin protección al abrir la aplicación.",
                    icon = Icons.Default.NoEncryption,
                    seleccionado = tipoActual == TipoSeguridad.NINGUNO,
                    onClick = { onSelect(TipoSeguridad.NINGUNO) }
                )
            }

            item {
                OpcionSeguridadCard(
                    titulo = "PIN de Seguridad",
                    descripcion = "Código numérico de 4 a 6 dígitos.",
                    icon = Icons.Default.Lock,
                    seleccionado = tipoActual == TipoSeguridad.PIN,
                    onClick = { onSelect(TipoSeguridad.PIN) }
                )
            }

            item {
                OpcionSeguridadCard(
                    titulo = "Contraseña",
                    descripcion = "Combinación alfanumérica compleja.",
                    icon = Icons.Default.Password,
                    seleccionado = tipoActual == TipoSeguridad.CONTRASENA,
                    onClick = { onSelect(TipoSeguridad.CONTRASENA) }
                )
            }

            item {
                OpcionSeguridadCard(
                    titulo = "Patrón",
                    descripcion = "Dibujo de puntos en pantalla.",
                    icon = Icons.Default.Pattern,
                    seleccionado = tipoActual == TipoSeguridad.PATRON,
                    onClick = { onSelect(TipoSeguridad.PATRON) }
                )
            }
        }
    }
}
