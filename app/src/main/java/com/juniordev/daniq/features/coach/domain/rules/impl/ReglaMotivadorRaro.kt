package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaMotivadorRaro : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.porcentajeGastos < 0.1f && contexto.saldoTotal > 0 && contexto.totalMovimientosMes > 5) {
            Consejo(
                "motivador_raro",
                "👀 Te estoy vigilando",
                "Llevas un ritmo de gasto sospechosamente bueno. O eres un genio de las finanzas o me estás ocultando algo...",
                TipoConsejo.MOTIVADOR,
                5
            )
        } else null
    }
}
