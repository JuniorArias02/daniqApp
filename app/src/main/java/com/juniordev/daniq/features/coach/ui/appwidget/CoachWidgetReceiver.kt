package com.juniordev.daniq.features.coach.ui.appwidget

import android.content.Context
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.updateAll
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class CoachWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CoachGlanceWidget()

    companion object {
        fun update(context: Context) {
            val appContext = context.applicationContext
            MainScope().launch {
                CoachGlanceWidget().updateAll(appContext)
            }
        }
    }
}
