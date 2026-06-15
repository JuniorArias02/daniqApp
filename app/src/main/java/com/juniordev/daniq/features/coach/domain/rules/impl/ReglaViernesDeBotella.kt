package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaViernesDeBotella : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.esFinDeSemana && contexto.porcentajeGastos > 0.9f) {
            Consejo(
                "viernes_botella",
                "🍻 Fin de semana en seco",
                "Te gastaste todo antes del viernes. Este fin de semana toca ver Netflix y tomar agua del grifo.",
                TipoConsejo.PELIGRO,
                10
            )
        } else null
    }
}
