package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaInflacionRealista : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.gastosDelMes > 500) {
            Consejo(
                "inflacion_real",
                "📉 Economía salvaje",
                "Todo está subiendo de precio, ¿verdad? No eres tú, es el mundo. Pero igual cuida esas monedas.",
                TipoConsejo.INFORMATIVO,
                4
            )
        } else null
    }
}
