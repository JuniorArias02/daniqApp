package com.juniordev.daniq.core.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.juniordev.daniq.features.perfil.domain.model.UsuarioUI
import com.juniordev.daniq.core.navigation.DestinoSidebar
import com.juniordev.daniq.core.common.utils.AppConfig

@Composable
fun SidebarContent(
    usuario: UsuarioUI,
    onItemClick: (DestinoSidebar) -> Unit
) {
    val itemsPrincipales = listOf(
        DestinoSidebar.Inicio,
        DestinoSidebar.Categoria,
        DestinoSidebar.Movimientos,
        DestinoSidebar.HistorialBolsillos,
        DestinoSidebar.Analisis
    )
    
    val itemsAvanzados = listOf(
        DestinoSidebar.Configuracion
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF09090B)) // Background Oficial 2026
            .verticalScroll(rememberScrollState())
    ) {
        // --- HEADER DE ALTO IMPACTO ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {
            // Imagen de Perfil como Fondo con Blur sutil
            if (!usuario.fotoPerfil.isNullOrEmpty()) {
                AsyncImage(
                    model = usuario.fotoPerfil,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop,
                    alpha = 0.6f
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFF22C55E).copy(alpha = 0.15f), Color(0xFF09090B))
                            )
                        )
                )
            }

            // Gradiente de Inmersión (Funde la imagen con el fondo de la lista)
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color(0xFF09090B).copy(alpha = 0.5f),
                                Color(0xFF09090B)
                            ),
                            startY = 0f
                        )
                    )
            )

            // Información del Usuario
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 28.dp, vertical = 32.dp)
            ) {
                Spacer(modifier = Modifier.height(12.dp))
                
                Text(
                    text = usuario.nombre,
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-1).sp
                )
                Text(
                    text = usuario.correo ?: "usuario@daniq.ai",
                    color = Color(0xFFA1A1AA),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- SECCIONES DE MENÚ ---
        MenuSection(titulo = "EXPLORAR") {
            itemsPrincipales.forEach { item ->
                SidebarMenuItem(item, onItemClick)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        MenuSection(titulo = "HERRAMIENTAS") {
            itemsAvanzados.forEach { item ->
                SidebarMenuItem(item, onItemClick)
            }
        }

        Spacer(modifier = Modifier.height(64.dp))

        // --- FOOTER LUXURY ---
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                onClick = { /* Web */ },
                color = Color.White.copy(alpha = 0.03f),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.05f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.Language, 
                        contentDescription = null, 
                        tint = Color(0xFF22C55E), 
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "DANIQ.AI", 
                        color = Color.White, 
                        fontSize = 12.sp, 
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Daniq v${AppConfig.VERSION} • 2026 Edition",
                color = Color(0xFFA1A1AA).copy(alpha = 0.5f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
        }
    }
}

@Composable
fun MenuSection(
    titulo: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = titulo,
            color = Color(0xFFA1A1AA),
            fontSize = 11.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(start = 12.dp, bottom = 12.dp)
        )
        Column(content = content)
    }
}

@Composable
fun SidebarMenuItem(
    item: DestinoSidebar,
    onClick: (DestinoSidebar) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick(item) },
        color = Color.Transparent,
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono con contenedor glassmorphic
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(14.dp))
                    .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(14.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icono,
                    contentDescription = null,
                    tint = if (item == DestinoSidebar.Inicio) Color(0xFF22C55E) else Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Text(
                text = item.titulo,
                color = Color(0xFFFAFAFA),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = (-0.3).sp
            )
            
            if (item == DestinoSidebar.Analisis) {
                Spacer(modifier = Modifier.weight(1f))
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color(0xFF22C55E), CircleShape)
                )
            }
        }
    }
}
