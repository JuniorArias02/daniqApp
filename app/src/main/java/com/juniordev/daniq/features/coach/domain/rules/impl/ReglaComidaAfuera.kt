package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaComidaAfuera : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val promedio = contexto.promedioGastoDiario
        return if (promedio > 30 && contexto.porcentajeGastos > 0.6f) {
            Consejo(
                "comida_afuera",
                "🍲 ¿Cocinamos hoy?",
                "Tu promedio de gasto diario está subiendo. Comer afuera es rico, pero ver tu saldo en cero no tanto.",
                TipoConsejo.ADVERTENCIA,
                7
            )
        } else null
    }
}
