package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaFondoEmergencia : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.saldoTotal < 100 && contexto.saldoTotal > 0) {
            Consejo(
                id = "fondo_emergencia",
                titulo = "🚩 Alerta Roja",
                mensaje = "Tu fondo de emergencia es casi inexistente. Cualquier imprevisto será un problema serio.",
                tipo = TipoConsejo.PELIGRO,
                prioridad = 10
            )
        } else null
    }
}
