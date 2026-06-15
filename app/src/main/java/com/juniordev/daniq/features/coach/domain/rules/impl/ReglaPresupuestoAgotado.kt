package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaPresupuestoAgotado : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.porcentajeGastos >= 1.0f) {
            Consejo(
                "presupuesto_cero",
                "💸 Game Over",
                "Has gastado el 100% de lo que entró este mes. Estamos en números rojos emocionales y financieros.",
                TipoConsejo.PELIGRO,
                10
            )
        } else null
    }
}
