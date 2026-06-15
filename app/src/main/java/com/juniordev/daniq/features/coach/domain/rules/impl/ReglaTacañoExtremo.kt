package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaTacañoExtremo : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.totalMovimientosMes > 10 && contexto.gastosDelMes < 20) {
            Consejo(
                "tacaño_pro",
                "🧐 El Rey del Ahorro",
                "Llevas muchos registros pero casi no gastas. ¿Estás ahorrando para comprar una isla o se te olvidó cómo comer?",
                TipoConsejo.MOTIVADOR,
                6
            )
        } else null
    }
}
