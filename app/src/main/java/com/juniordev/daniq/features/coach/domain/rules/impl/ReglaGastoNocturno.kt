package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach
import java.util.*

class ReglaGastoNocturno : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return if (hora >= 23 || hora <= 4) {
            Consejo(
                "noche_peligrosa",
                "🌙 Compras nocturnas",
                "Las mejores decisiones no se toman después de las 11 PM. ¿Seguro que necesitabas eso?",
                TipoConsejo.ADVERTENCIA,
                7
            )
        } else null
    }
}
