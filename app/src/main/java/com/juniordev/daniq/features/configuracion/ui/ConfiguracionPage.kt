package com.juniordev.daniq.features.configuracion.ui

import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.juniordev.daniq.features.configuracion.components.ConfigurarPasswordView
import com.juniordev.daniq.features.configuracion.components.ConfigurarPatronView
import com.juniordev.daniq.features.configuracion.components.SeleccionSeguridadView
import com.juniordev.daniq.features.configuracion.components.TecladoPinView
import com.juniordev.daniq.features.configuracion.domain.model.TipoSeguridad
import com.juniordev.daniq.features.configuracion.viewmodel.ConfiguracionViewModel
import com.juniordev.daniq.core.common.utils.AppConfig

@Composable
fun ConfiguracionPage(
    onOpenMenu: () -> Unit,
    viewModel: ConfiguracionViewModel = hiltViewModel()
) {
    val estado by viewModel.estadoConfiguracion.collectAsState()
    var subPantallaActual by remember { mutableStateOf<String?>(null) }
    val context = androidx.compose.ui.platform.LocalContext.current

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF09090B))) {
        AnimatedContent(
            targetState = subPantallaActual,
            label = "NavegacionInternaConfig",
            modifier = Modifier.fillMaxSize()
        ) { pantalla ->
            when (pantalla) {
                "metodo_bloqueo" -> {
                    SeleccionSeguridadView(
                        tipoActual = estado?.tipoSeguridadActual ?: TipoSeguridad.NINGUNO,
                        onBack = { subPantallaActual = null },
                        onSelect = { nuevoTipo ->
                            if (nuevoTipo == TipoSeguridad.NINGUNO) {
                                viewModel.cambiarTipoSeguridad(nuevoTipo, null)
                                subPantallaActual = null
                            } else {
                                subPantallaActual = "configurar_${nuevoTipo.name.lowercase()}"
                            }
                        }
                    )
                }
                "configurar_pin" -> {
                    TecladoPinView(
                        isConfiguracion = true,
                        onBack = { subPantallaActual = "metodo_bloqueo" },
                        onConfirm = { pin ->
                            viewModel.cambiarTipoSeguridad(TipoSeguridad.PIN, pin)
                            subPantallaActual = null
                        }
                    )
                }
                "configurar_contrasena" -> {
                    ConfigurarPasswordView(
                        isConfiguracion = true,
                        onBack = { subPantallaActual = "metodo_bloqueo" },
                        onConfirm = { pass ->
                            viewModel.cambiarTipoSeguridad(TipoSeguridad.CONTRASENA, pass)
                            subPantallaActual = null
                        }
                    )
                }
                "configurar_patron" -> {
                    ConfigurarPatronView(
                        isConfiguracion = true,
                        onBack = { subPantallaActual = "metodo_bloqueo" },
                        onConfirm = { patron ->
                            viewModel.cambiarTipoSeguridad(TipoSeguridad.PATRON, patron)
                            subPantallaActual = null
                        }
                    )
                }
                "privacidad" -> {
                    PrivacidadPage(onBack = { subPantallaActual = null })
                }
                else -> {
                    PantallaPrincipalConfig(
                        onOpenMenu = onOpenMenu,
                        tipoSeguridad = estado?.tipoSeguridadActual?.descripcion ?: "Ninguna",
                        biometriaHabilitada = estado?.biometriaHabilitada ?: false,
                        onNavigateToSeguridad = { subPantallaActual = "metodo_bloqueo" },
                        onNavigateToPrivacidad = { subPantallaActual = "privacidad" },
                        onBiometriaChange = { habilitar ->
                            if (habilitar) {
                                var c = context
                                while (c is android.content.ContextWrapper) {
                                    if (c is androidx.fragment.app.FragmentActivity) break
                                    c = c.baseContext
                                }
                                val fragmentActivity = c as? androidx.fragment.app.FragmentActivity
                                
                                if (fragmentActivity != null) {
                                    com.juniordev.daniq.core.common.utils.BiometricHelper.showBiometricPrompt(
                                        activity = fragmentActivity,
                                        onSuccess = { viewModel.cambiarBiometria(true) },
                                        onError = { }
                                    )
                                }
                            } else {
                                viewModel.cambiarBiometria(false)
                            }
                        },
                        coachHabilitado = estado?.coachHabilitado ?: true,
                        onCoachChange = { viewModel.cambiarEstadoCoach(it) },
                        onDeleteAll = { 
                            viewModel.borrarTodo()
                            Toast.makeText(context, "Todos los datos han sido eliminados", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaPrincipalConfig(
    onOpenMenu: () -> Unit,
    tipoSeguridad: String,
    biometriaHabilitada: Boolean,
    coachHabilitado: Boolean,
    onNavigateToSeguridad: () -> Unit,
    onNavigateToPrivacidad: () -> Unit,
    onBiometriaChange: (Boolean) -> Unit,
    onCoachChange: (Boolean) -> Unit,
    onDeleteAll: () -> Unit
) {
    var mostrarConfirmacion by remember { mutableStateOf(false) }

    if (mostrarConfirmacion) {
        AlertDialog(
            onDismissRequest = { mostrarConfirmacion = false },
            containerColor = Color(0xFF121214),
            shape = RoundedCornerShape(32.dp),
            title = { Text("¿Eliminar todos los datos?", color = Color.White, fontWeight = FontWeight.Black) },
            text = { 
                Text(
                    "Esta acción no se puede deshacer. Se borrarán todos tus ingresos, gastos, bolsillos y configuraciones.",
                    color = Color(0xFFA1A1AA)
                ) 
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDeleteAll()
                        mostrarConfirmacion = false
                    }
                ) {
                    Text("ELIMINAR TODO", color = Color(0xFFEF4444), fontWeight = FontWeight.Black)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarConfirmacion = false }) {
                    Text("CANCELAR", color = Color.White)
                }
            }
        )
    }

    Scaffold(
        containerColor = Color(0xFF09090B),
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(top = 16.dp, start = 20.dp, end = 20.dp, bottom = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onOpenMenu,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.05f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Configuración", color = Color(0xFFFAFAFA), fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text("SISTEMA Y SEGURIDAD", color = Color(0xFF22C55E), fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 40.dp)
        ) {
            item { SeccionTitulo(titulo = "SEGURIDAD") }

            item {
                ConfiguracionItem(
                    icon = Icons.Default.Lock,
                    titulo = "Método de Bloqueo",
                    subtitulo = tipoSeguridad,
                    onClick = onNavigateToSeguridad
                )
            }

            item {
                ConfiguracionSwitchItem(
                    icon = Icons.Default.Fingerprint,
                    titulo = "Usar Biometría",
                    subtitulo = "Desbloquear con huella o rostro",
                    activado = biometriaHabilitada,
                    onCheckedChange = onBiometriaChange
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                SeccionTitulo(titulo = "EXPERIENCIA")
            }

            item {
                ConfiguracionSwitchItem(
                    icon = Icons.Default.AutoAwesome,
                    titulo = "Coach Daniq",
                    subtitulo = "Recibir consejos financieros inteligentes",
                    activado = coachHabilitado,
                    onCheckedChange = onCoachChange
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                SeccionTitulo(titulo = "INFORMACIÓN")
            }

            item {
                ConfiguracionItem(
                    icon = Icons.Default.Info,
                    titulo = "Versión de la App",
                    subtitulo = AppConfig.versionCompleta,
                    onClick = {}
                )
            }
            
            item {
                ConfiguracionItem(
                    icon = Icons.Default.PrivacyTip,
                    titulo = "Privacidad y Datos",
                    subtitulo = "Gestionar almacenamiento local",
                    onClick = onNavigateToPrivacidad
                )
            }

            item {
                Spacer(modifier = Modifier.height(8.dp))
                SeccionTitulo(titulo = "ZONA DE PELIGRO")
            }

            item {
                ConfiguracionItem(
                    icon = Icons.Default.DeleteForever,
                    titulo = "Eliminar Todo",
                    subtitulo = "Borrar permanentemente toda la información",
                    colorIcono = Color(0xFFEF4444),
                    onClick = { mostrarConfirmacion = true }
                )
            }
        }
    }
}

@Composable
fun SeccionTitulo(titulo: String) {
    Text(
        text = titulo,
        color = Color(0xFF22C55E),
        fontSize = 11.sp,
        fontWeight = FontWeight.Black,
        letterSpacing = 1.5.sp,
        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
    )
}

@Composable
fun ConfiguracionItem(
    icon: ImageVector,
    titulo: String,
    subtitulo: String,
    colorIcono: Color = Color.White,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                ),
                shape = RoundedCornerShape(24.dp)
            ),
        color = Color.White.copy(alpha = 0.05f),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = colorIcono, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, color = Color(0xFFFAFAFA), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text(subtitulo, color = Color(0xFFA1A1AA), fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color(0xFFA1A1AA).copy(alpha = 0.5f))
        }
    }
}

@Composable
fun ConfiguracionSwitchItem(
    icon: ImageVector,
    titulo: String,
    subtitulo: String,
    activado: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color.White.copy(alpha = 0.08f), Color.White.copy(alpha = 0.02f))
                ),
                shape = RoundedCornerShape(24.dp)
            ),
        color = Color.White.copy(alpha = 0.05f),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.05f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, color = Color(0xFFFAFAFA), fontSize = 15.sp, fontWeight = FontWeight.Bold)
                Text(subtitulo, color = Color(0xFFA1A1AA), fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Switch(
                checked = activado,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.Black,
                    checkedTrackColor = Color(0xFF22C55E),
                    uncheckedThumbColor = Color(0xFFA1A1AA),
                    uncheckedTrackColor = Color.White.copy(alpha = 0.05f)
                )
            )
        }
    }
}
