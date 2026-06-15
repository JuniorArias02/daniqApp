package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaIngresoExtra : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.porcentajeGastos > 0.95f && contexto.saldoTotal < 50) {
            Consejo(
                "busca_chamba",
                "💼 Necesitas un ascenso",
                "Tus gastos ya alcanzaron tus ingresos. Tal vez es hora de buscar un ingreso extra o dejar de comprar cosas que no necesitas.",
                TipoConsejo.PELIGRO,
                10
            )
        } else null
    }
}
