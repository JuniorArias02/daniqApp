package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaMetaLejana : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.gastosDelMes > contexto.saldoTotal && contexto.saldoTotal > 0) {
            Consejo(
                "meta_lejos",
                "🔭 ¿Y la meta?",
                "Gastas más de lo que tienes ahorrado. A este ritmo, tu meta de viaje llegará en el año 2099.",
                TipoConsejo.ADVERTENCIA,
                8
            )
        } else null
    }
}
