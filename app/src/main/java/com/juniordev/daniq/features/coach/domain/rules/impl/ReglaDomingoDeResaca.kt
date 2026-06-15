package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach
import java.util.*

class ReglaDomingoDeResaca : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val dia = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        return if (dia == Calendar.SUNDAY && contexto.porcentajeGastos > 0.7f) {
            Consejo(
                "domingo_resaca",
                "🤕 Domingo de Reflexión",
                "Hoy es un buen día para descansar y NO tocar la tarjeta. Tu bolsillo necesita recuperarse del fin de semana.",
                TipoConsejo.INFORMATIVO,
                6
            )
        } else null
    }
}
