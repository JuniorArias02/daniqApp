package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaPaydayParty : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.porcentajeGastos > 0.4f && contexto.diaRestanteMes > 25) {
            Consejo(
                "payday_party",
                "🎉 ¿Día de pago y ya?",
                "Recién cobrarte y ya te gastaste casi la mitad. El mes es largo, amigo, respira un poco.",
                TipoConsejo.ADVERTENCIA,
                9
            )
        } else null
    }
}
