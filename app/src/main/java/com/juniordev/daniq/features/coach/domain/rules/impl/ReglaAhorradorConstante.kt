package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaAhorradorConstante : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.saldoTotal > (contexto.ingresosDelMes * 3) && contexto.ingresosDelMes > 0) {
            Consejo(
                id = "ahorro_pro",
                titulo = "🌟 Nivel Leyenda",
                mensaje = "Tienes ahorrado más de 3 meses de sueldo. Estás en el top 1% de la responsabilidad financiera.",
                tipo = TipoConsejo.MOTIVADOR,
                prioridad = 9
            )
        } else null
    }
}
