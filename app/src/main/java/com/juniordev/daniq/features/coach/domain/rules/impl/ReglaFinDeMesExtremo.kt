package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaFinDeMesExtremo : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.diaRestanteMes <= 5 && contexto.saldoTotal < (contexto.ingresosDelMes * 0.05)) {
            Consejo(
                id = "modo_supervivencia",
                titulo = "🏜️ Desierto Financiero",
                mensaje = "Quedan pocos días y casi no hay saldo. Es hora de comer en casa y evitar hasta el último centavo de gasto.",
                tipo = TipoConsejo.PELIGRO,
                prioridad = 10
            )
        } else null
    }
}
