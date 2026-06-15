package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaGastoHormiga : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val promedioGastos =
            if (contexto.ultimosGastos.isNotEmpty()) contexto.ultimosGastos.average() else 0.0
        return if (promedioGastos > 0 && promedioGastos < 10 && contexto.ultimosGastos.size >= 5) {
            Consejo(
                id = "gasto_hormiga",
                titulo = "🐜 Ataque de hormigas",
                mensaje = "Muchos gastos pequeños detectados. Esos 'antojitos' diarios suman más de lo que crees.",
                tipo = TipoConsejo.ADVERTENCIA,
                prioridad = 7
            )
        } else null
    }
}
