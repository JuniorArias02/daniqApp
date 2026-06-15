package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaBalanceSaludable : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.ingresosDelMes > 0 && contexto.porcentajeGastos < 0.3f && contexto.diaRestanteMes < 15) {
            Consejo(
                id = "excelente_balance",
                titulo = "⚖️ Balance Perfecto",
                mensaje = "Vas a mitad de mes y solo has gastado el 30%. ¡Tu yo de fin de mes te lo agradecerá!",
                tipo = TipoConsejo.MOTIVADOR,
                prioridad = 6
            )
        } else null
    }
}
