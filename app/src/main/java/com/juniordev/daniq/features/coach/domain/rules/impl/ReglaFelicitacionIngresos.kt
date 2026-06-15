package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaFelicitacionIngresos : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.ingresosDelMes > 0 && contexto.gastosDelMes == 0) {
            Consejo(
                id = "bienvenida_dinero",
                titulo = "💰 ¡Lluvia de dinero!",
                mensaje = "Acabas de recibir ingresos. Es el momento perfecto para planificar antes de empezar a gastar.",
                tipo = TipoConsejo.MOTIVADOR,
                prioridad = 7
            )
        } else null
    }
}
