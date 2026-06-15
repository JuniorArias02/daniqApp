package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaRicoPobre : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.saldoTotal > 1000 && contexto.ingresosDelMes < 500 && contexto.ingresosDelMes > 0) {
            Consejo(
                "rico_pobre",
                "🎭 Una mentira piadosa",
                "Tienes mucho saldo acumulado pero este mes no has ganado casi nada. No te acostumbres a gastar lo que no está entrando.",
                TipoConsejo.ADVERTENCIA,
                7
            )
        } else null
    }
}
