package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach
import java.util.*

class ReglaLunesDeGanar : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val dia = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        return if (dia == Calendar.MONDAY) {
            Consejo(
                "lunes_vibe",
                "🚀 Lunes de Poder",
                "Nueva semana, nuevas oportunidades para no gastar en tonterías. ¡Vamos con toda!",
                TipoConsejo.MOTIVADOR,
                4
            )
        } else null
    }
}
