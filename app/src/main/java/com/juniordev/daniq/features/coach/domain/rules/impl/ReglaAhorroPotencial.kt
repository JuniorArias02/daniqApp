package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaAhorroPotencial : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.saldoTotal > 1000 && contexto.porcentajeGastos < 0.5f) {
            Consejo(
                id = "ahorro_potencial",
                titulo = "📈 Oportunidad de Inversión",
                mensaje = "Tienes un saldo saludable acumulado. ¿Has pensado en mover parte a un bolsillo de ahorro?",
                tipo = TipoConsejo.INFORMATIVO,
                prioridad = 4
            )
        } else null
    }
}
