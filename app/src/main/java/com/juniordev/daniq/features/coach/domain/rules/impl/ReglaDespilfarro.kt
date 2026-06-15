package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaDespilfarro : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.porcentajeGastos > 0.7f && contexto.diaRestanteMes > 15) {
            Consejo(
                id = "despilfarro_temprano",
                titulo = "💸 ¡Frena los gastos!",
                mensaje = "Has gastado la mayor parte de tus ingresos y no vamos ni por la mitad del mes. Toca apretarse el cinturón.",
                tipo = TipoConsejo.PELIGRO,
                prioridad = 10
            )
        } else null
    }
}
