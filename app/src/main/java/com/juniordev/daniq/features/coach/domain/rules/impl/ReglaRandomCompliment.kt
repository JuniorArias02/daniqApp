package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaRandomCompliment : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        // Esta regla tiene baja prioridad y sale de vez en cuando si todo está bien
        return if (contexto.porcentajeGastos < 0.5f && contexto.saldoTotal > 100) {
            Consejo(
                "random_nice",
                "✨ Estás brillando",
                "Me gusta cómo estás manejando todo hoy. No es por nada, pero eres mi humano favorito.",
                TipoConsejo.MOTIVADOR,
                3
            )
        } else null
    }
}
