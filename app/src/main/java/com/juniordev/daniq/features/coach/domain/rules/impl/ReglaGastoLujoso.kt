package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaGastoLujoso : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.gastoMasAlto > (contexto.saldoTotal * 0.5) && contexto.saldoTotal > 0) {
            Consejo(
                "gasto_lujoso",
                "💅 ¿Viviendo como influencer?",
                "Ese gasto de $${contexto.gastoMasAlto} representa la mitad de lo que te queda. Espero que haya valido la pena.",
                TipoConsejo.ADVERTENCIA,
                10
            )
        } else null
    }
}
