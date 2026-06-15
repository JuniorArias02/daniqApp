package com.juniordev.daniq.features.configuracion.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juniordev.daniq.core.common.utils.AppConfig

@Composable
fun PrivacidadPage(onBack: () -> Unit) {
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
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.05f), CircleShape)
                        .border(1.dp, Color.White.copy(alpha = 0.1f), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Privacidad y Datos", color = Color(0xFFFAFAFA), fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text("MANIFESTO TÉCNICO", color = Color(0xFF22C55E), fontSize = 10.sp, letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 48.dp)
        ) {
            item {
                Text(
                    text = "Arquitectura de Privacidad Absoluta",
                    color = Color(0xFFFAFAFA),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    lineHeight = 34.sp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Daniq ha sido diseñado bajo el paradigma 'Local-First'. Esto significa que el control total de la información reside exclusivamente en el hardware de tu dispositivo.",
                    color = Color(0xFFA1A1AA),
                    fontSize = 15.sp,
                    lineHeight = 22.sp
                )
            }

            item {
                SeccionTecnica(
                    icon = Icons.Default.Dns,
                    titulo = "Persistencia de Datos Estructural",
                    descripcion = "Toda la información financiera se almacena en una base de datos SQLite relacional gestionada por Room Persistence Library. Los archivos de base de datos residen en el directorio de almacenamiento privado de la aplicación, inaccesible para otras aplicaciones del sistema.",
                    colorAceto = Color(0xFF22C55E)
                )
            }

            item {
                SeccionTecnica(
                    icon = Icons.Default.CloudOff,
                    titulo = "Cero Conectividad Externa",
                    descripcion = "El manifiesto de la aplicación prohíbe explícitamente el uso del permiso 'INTERNET'. Esto garantiza que Daniq es incapaz de realizar peticiones HTTPS o enviar telemetría a servidores externos. Tu dinero no es un dato de marketing.",
                    colorAceto = Color(0xFF3B82F6)
                )
            }

            item {
                SeccionTecnica(
                    icon = Icons.Default.Fingerprint,
                    titulo = "Criptografía y Biometría",
                    descripcion = "La autenticación utiliza la API BiometricPrompt de Android, vinculada al Keystore del sistema. Las credenciales de acceso se validan mediante algoritmos de hashing seguros y se protegen contra ataques de fuerza bruta.",
                    colorAceto = Color(0xFFA855F7)
                )
            }

            item {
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
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text(
                            text = "Compromiso Daniq",
                            color = Color(0xFFFAFAFA),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                             text = "Tu privacidad no es una opción, es nuestra base estructural. Daniq nace con la convicción de que las herramientas financieras deben ser privadas por diseño, garantizando que tu información personal nunca salga de tu control.",
                            color = Color(0xFFA1A1AA),
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
            
            item {
                Text(
                    text = AppConfig.versionCompleta,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color(0xFF22C55E).copy(alpha = 0.5f),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }
        }
    }
}

@Composable
fun SeccionTecnica(
    icon: ImageVector,
    titulo: String,
    descripcion: String,
    colorAceto: Color
) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(colorAceto.copy(alpha = 0.1f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = colorAceto, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = titulo,
                color = Color(0xFFFAFAFA),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = descripcion,
            color = Color(0xFFA1A1AA),
            fontSize = 14.sp,
            lineHeight = 22.sp
        )
    }
}
