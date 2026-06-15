package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach
import java.util.*

class ReglaPeligroFinDeSemana : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val diaSemana = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        val esFinde = diaSemana == Calendar.FRIDAY || diaSemana == Calendar.SATURDAY
        return if (esFinde && contexto.porcentajeGastos > 0.8f) {
            Consejo(
                id = "peligro_finde",
                titulo = "🍻 Cuidado con el finde",
                mensaje = "Es fin de semana y ya gastaste casi todo. Evita las salidas impulsivas o el lunes será muy difícil.",
                tipo = TipoConsejo.ADVERTENCIA,
                prioridad = 9
            )
        } else null
    }
}
