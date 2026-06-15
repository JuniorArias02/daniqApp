package com.juniordev.daniq.features.perfil.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.juniordev.daniq.core.common.storage.guardarImagenInterna
import com.juniordev.daniq.features.perfil.viewmodel.PerfilViewModel
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import com.airbnb.lottie.compose.*

@Composable
fun PerfilPage(
    onOpenMenu: () -> Unit = {},
    viewModel: PerfilViewModel = viewModel()
) {
    val usuario by viewModel.usuarioActual.collectAsState()
    val mensajeExito by viewModel.mensajeExito.collectAsState(initial = null)
    val context = LocalContext.current
    
    var mostrarExito by remember { mutableStateOf(false) }
    var mensajeMostrado by remember { mutableStateOf("") }

    // Observar mensajes de éxito para mostrar el diálogo premium
    LaunchedEffect(mensajeExito) {
        mensajeExito?.let {
            mensajeMostrado = it
            mostrarExito = true
        }
    }

    // Estados locales para la edición
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var fotoUri by remember { mutableStateOf<String?>(null) }

    // Sincronizar datos cuando el usuario cargue
    LaunchedEffect(usuario) {
        usuario?.let {
            nombre = it.nombre
            email = it.correo ?: ""
            telefono = it.telefono ?: ""
            fotoUri = it.fotoPerfil
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { 
            val rutaLocal = guardarImagenInterna(context, it)
            if (rutaLocal != null) {
                fotoUri = rutaLocal
                viewModel.cambiarFoto(rutaLocal)
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF09090B))) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // HEADER PREMIUM
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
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
                    Text(
                        text = "Mi Perfil",
                        color = Color(0xFFFAFAFA),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "IDENTIDAD DANIQ",
                        color = Color(0xFF22C55E),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // FOTO DE PERFIL (AVATAR 2026)
            Box(
                contentAlignment = Alignment.BottomEnd,
                modifier = Modifier.padding(bottom = 32.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .size(160.dp)
                        .border(
                            width = 2.dp,
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFF22C55E), Color(0xFF22C55E).copy(alpha = 0.1f))
                            ),
                            shape = RoundedCornerShape(56.dp)
                        ),
                    shape = RoundedCornerShape(56.dp),
                    color = Color.White.copy(alpha = 0.05f)
                ) {
                    if (!fotoUri.isNullOrEmpty()) {
                        AsyncImage(
                            model = fotoUri,
                            contentDescription = "Foto de perfil",
                            modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(56.dp)),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            Icons.Default.Person, 
                            contentDescription = null, 
                            tint = Color(0xFFA1A1AA), 
                            modifier = Modifier.size(80.dp).padding(40.dp)
                        )
                    }
                }
                
                Box(
                    modifier = Modifier
                        .offset(x = 4.dp, y = 4.dp)
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF22C55E))
                        .border(4.dp, Color(0xFF09090B), RoundedCornerShape(16.dp))
                        .clickable { galleryLauncher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PhotoCamera, contentDescription = null, tint = Color.Black, modifier = Modifier.size(20.dp))
                }
            }

            Text(
                text = nombre.ifEmpty { "Usuario Daniq" },
                color = Color(0xFFFAFAFA),
                fontSize = 28.sp,
                fontWeight = FontWeight.Black
            )
            Surface(
                modifier = Modifier.padding(top = 8.dp),
                color = Color(0xFF22C55E).copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp),
                border = androidx.compose.foundation.BorderStroke(0.5.dp, Color(0xFF22C55E).copy(alpha = 0.3f))
            ) {
                Text(
                    text = "MIEMBRO PREMIUM",
                    color = Color(0xFF22C55E),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 2.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // FORMULARIO GLASSMORPHIC
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 1.dp,
                        color = Color.White.copy(alpha = 0.05f),
                        shape = RoundedCornerShape(32.dp)
                    ),
                shape = RoundedCornerShape(32.dp),
                color = Color.White.copy(alpha = 0.03f)
            ) {
                Column(modifier = Modifier.padding(vertical = 12.dp)) {
                    PerfilField(
                        label = "Nombre de usuario",
                        value = nombre,
                        onValueChange = { nombre = it },
                        icon = Icons.Default.PersonOutline
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        thickness = 0.5.dp,
                        color = Color.White.copy(alpha = 0.05f)
                    )
                    PerfilField(
                        label = "Correo electrónico",
                        value = email,
                        onValueChange = { email = it },
                        icon = Icons.Default.MailOutline
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 24.dp),
                        thickness = 0.5.dp,
                        color = Color.White.copy(alpha = 0.05f)
                    )
                    PerfilField(
                        label = "Número telefónico",
                        value = telefono,
                        onValueChange = { telefono = it },
                        icon = Icons.Default.PhoneIphone
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { viewModel.actualizarPerfil(nombre, email, telefono, fotoUri) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF22C55E),
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(20.dp),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
            ) {
                Text(
                    text = "GUARDAR CAMBIOS",
                    fontWeight = FontWeight.Black,
                    fontSize = 16.sp,
                    letterSpacing = 1.sp
                )
            }

            Spacer(modifier = Modifier.height(120.dp))
        }

        // --- OVERLAY DE ÉXITO PREMIUM ---
        AnimatedVisibility(
            visible = mostrarExito,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut()
        ) {
            SuccessOverlay(
                mensaje = mensajeMostrado,
                onDismiss = { mostrarExito = false }
            )
        }
    }
}

@Composable
fun SuccessOverlay(mensaje: String, onDismiss: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.8f))
            .clickable { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            color = Color(0xFF121214)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val composition by rememberLottieComposition(LottieCompositionSpec.Url("https://assets10.lottiefiles.com/packages/lf20_kz9pjc2p.json"))
                val progress by animateLottieCompositionAsState(composition)
                
                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier.size(120.dp)
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = mensaje,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("ENTENDIDO", color = Color.Black, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
fun PerfilField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    icon: ImageVector
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF22C55E), modifier = Modifier.size(20.dp))
        }
        
        Spacer(modifier = Modifier.width(20.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label.uppercase(),
                color = Color(0xFFA1A1AA),
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.sp
            )
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                textStyle = TextStyle(
                    color = Color(0xFFFAFAFA),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                cursorBrush = SolidColor(Color(0xFF22C55E)),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            text = "Escribe aquí...",
                            color = Color.White.copy(alpha = 0.2f),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}
