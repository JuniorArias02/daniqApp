package com.juniordev.daniq.features.coach.domain.rules.impl

import com.juniordev.daniq.features.coach.domain.model.Consejo
import com.juniordev.daniq.features.coach.domain.model.ContextoFinanciero
import com.juniordev.daniq.features.coach.domain.model.TipoConsejo
import com.juniordev.daniq.features.coach.domain.rules.ReglaCoach

class ReglaSinIngresos : ReglaCoach {
    override fun evaluar(contexto: ContextoFinanciero): Consejo? {
        return if (contexto.ingresosDelMes == 0 && contexto.diaRestanteMes < 20 && contexto.totalMovimientosMes > 0) {
            Consejo(
                id = "sin_ingresos",
                titulo = "❓ ¿Y los ingresos?",
                mensaje = "Aún no has registrado ingresos este mes. ¿Olvidaste anotarlos o estamos en racha de ahorro extremo?",
                tipo = TipoConsejo.INFORMATIVO,
                prioridad = 5
            )
        } else null
    }
}
