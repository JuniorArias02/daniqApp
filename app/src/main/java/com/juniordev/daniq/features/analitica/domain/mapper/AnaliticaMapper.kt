package com.juniordev.daniq.features.analitica.domain.mapper

import com.juniordev.daniq.core.database.dao.GastoPorBolsillo
import com.juniordev.daniq.core.database.dao.GastoPorCategoria
import com.juniordev.daniq.features.analitica.domain.model.GastoPorBolsilloUI
import com.juniordev.daniq.features.analitica.domain.model.GastoPorCategoriaUI

fun GastoPorCategoria.toUI(): GastoPorCategoriaUI {
    return GastoPorCategoriaUI(
        nombre = this.categoriaNombre,
        color = this.categoriaColor,
        total = this.total
    )
}

fun GastoPorBolsillo.toUI(): GastoPorBolsilloUI {
    return GastoPorBolsilloUI(
        nombre = this.bolsilloNombre,
        color = this.bolsilloColor,
        total = this.total
    )
}
