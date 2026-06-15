package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaMiedoAlExito : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.porcentajeGastos > 0.5f && contexto.porcentajeGastos < 0.6f) {
            Consejo(
                "miedo_exito",
                "😱 ¿Miedo al éxito?",
                "Íbamos muy bien, pero este último gasto me dolió hasta a mí. No te sabotees, ¡puedes ahorrar más!",
                TipoConsejo.ADVERTENCIA,
                6
            )
        } else null
    }
}
