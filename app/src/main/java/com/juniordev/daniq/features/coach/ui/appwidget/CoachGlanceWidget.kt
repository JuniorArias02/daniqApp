package com.juniordev.daniq.features.coach.ui.appwidget

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.*
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.*
import androidx.glance.text.*
import androidx.glance.unit.ColorProvider
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.color.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.appwidget.appWidgetBackground
import androidx.glance.appwidget.cornerRadius
import com.juniordev.daniq.MainActivity
import com.juniordev.daniq.R
import com.juniordev.daniq.core.di.WidgetEntryPoint
import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import dagger.hilt.android.EntryPointAccessors
import kotlinx.coroutines.flow.first

class CoachGlanceWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val appContext = context.applicationContext
        val entryPoint = EntryPointAccessors.fromApplication(appContext, WidgetEntryPoint::class.java)
        val repository = entryPoint.coachRepository()
        val engine = entryPoint.ruleEngine()

        val contexto = repository.obtenerContextoFinanciero().first()
        val mejorConsejo = engine.obtenerMejorConsejo(contexto)
        
        provideContent {
            CoachWidgetContent(mejorConsejo)
        }
    }

    @Composable
    private fun CoachWidgetContent(consejo: Consejo) {
        // Colores Modernos (Paleta Dark Premium)
        val colorFondo = Color(0xFF0D1117)
        
        val (colorAcento, iconRes) = when (consejo.tipo) {
            TipoConsejo.INFORMATIVO -> Color(0xFF3B82F6) to android.R.drawable.ic_menu_info_details
            TipoConsejo.PELIGRO -> Color(0xFFEF4444) to android.R.drawable.stat_notify_error
            TipoConsejo.ADVERTENCIA -> Color(0xFFF59E0B) to android.R.drawable.stat_sys_warning
            TipoConsejo.MOTIVADOR -> Color(0xFF22C55E) to android.R.drawable.btn_star_big_on
        }

        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(colorFondo)
                .appWidgetBackground()
                .cornerRadius(24.dp)
                .clickable(actionStartActivity<MainActivity>())
        ) {
            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // HEADER: Logo + Brand
                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "DANIQ",
                        style = TextStyle(
                            color = ColorProvider(Color.White.copy(alpha = 0.5f)),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    Spacer(modifier = GlanceModifier.width(8.dp))
                    Image(
                        provider = ImageProvider(R.mipmap.ic_launcher),
                        contentDescription = null,
                        modifier = GlanceModifier.size(20.dp)
                    )
                }

                Spacer(modifier = GlanceModifier.height(8.dp))

                // CONTENT: Icono + Título
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        provider = ImageProvider(iconRes),
                        contentDescription = null,
                        modifier = GlanceModifier.size(18.dp),
                        colorFilter = ColorFilter.tint(ColorProvider(colorAcento))
                    )
                    Spacer(modifier = GlanceModifier.width(8.dp))
                    Text(
                        text = consejo.titulo.uppercase(),
                        style = TextStyle(
                            color = ColorProvider(colorAcento),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Spacer(modifier = GlanceModifier.height(8.dp))

                // MESSAGE
                Text(
                    text = consejo.mensaje,
                    style = TextStyle(
                        color = ColorProvider(Color.White),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    maxLines = 3
                )
            }
        }
    }
}
