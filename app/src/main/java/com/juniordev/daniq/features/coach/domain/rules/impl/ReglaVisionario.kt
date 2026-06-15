package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaVisionario : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.saldoTotal > 5000) {
            Consejo(
                "visionario",
                "💎 El Visionario",
                "Ese saldo ya tiene nombre y apellido: Inversión. Estás en un nivel donde el dinero debería trabajar para ti.",
                TipoConsejo.MOTIVADOR,
                9
            )
        } else null
    }
}
