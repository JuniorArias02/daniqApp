package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaSaldoBajo : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        val limitePeligro = contexto.ingresosDelMes * 0.10

        return if (contexto.saldoTotal < limitePeligro && contexto.saldoTotal > 0){
            Consejo(
                id = "saldo_bajo",
                titulo = "Saldo Insuficiente",
                mensaje = "Tu saldo es bajo",
                tipo = TipoConsejo.PELIGRO,
                prioridad = 1
            )
        }else null
    }
}