package com.juniordev.daniq.features.inicio.domain.usecases

import com.juniordev.daniq.core.database.repository.MovimientoRepository
import com.juniordev.daniq.core.database.repository.UsuarioRepository
import com.juniordev.daniq.core.database.repository.CategoriaRepository
import com.juniordev.daniq.features.bolsillos.domain.repository.BolsilloRepository
import com.juniordev.daniq.features.inicio.domain.mapper.toUI
import com.juniordev.daniq.features.inicio.domain.model.InicioEstado
import com.juniordev.daniq.features.inicio.domain.model.MovimientoUI
import com.juniordev.daniq.features.bolsillos.domain.mapper.toUIList
import com.juniordev.daniq.features.categorias.domain.mapper.toUI as toCategoriaUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ObtenerEstadoInicioUseCase @Inject constructor(
    private val usuarioRepo: UsuarioRepository,
    private val movimientoRepo: MovimientoRepository,
    private val bolsilloRepo: BolsilloRepository,
    private val categoriaRepo: CategoriaRepository
) {
    operator fun invoke(): Flow<InicioEstado> {
        return combine(
            usuarioRepo.obtenerUsuario(),
            movimientoRepo.obtenerTotalIngresos().map { it ?: 0 },
            movimientoRepo.obtenerTotalGastos().map { it ?: 0 },
            movimientoRepo.obtenerTodosLosIngresos(),
            movimientoRepo.obtenerTodosLosGastos(),
            bolsilloRepo.obtenerBolsillosActivos(),
            categoriaRepo.obtenerTodasLasCategorias()
        ) { array ->
            @Suppress("UNCHECKED_CAST")
            val usuario = array[0] as? com.juniordev.daniq.core.database.entities.UsuarioEntity
            val ingresosTotales = array[1] as Int
            val gastosTotales = array[2] as Int
            @Suppress("UNCHECKED_CAST")
            val ingresos = array[3] as List<com.juniordev.daniq.core.database.entities.IngresoEntity>
            @Suppress("UNCHECKED_CAST")
            val gastos = array[4] as List<com.juniordev.daniq.core.database.entities.GastoEntity>
            @Suppress("UNCHECKED_CAST")
            val bolsillosDomain = array[5] as List<com.juniordev.daniq.features.bolsillos.domain.model.BolsilloDomainModel>
            @Suppress("UNCHECKED_CAST")
            val categorias = array[6] as List<com.juniordev.daniq.core.database.entities.CategoriaEntity>

            val movimientosUI = mutableListOf<MovimientoUI>()
            movimientosUI.addAll(ingresos.map { it.toUI() })
            movimientosUI.addAll(gastos.map { gasto ->
                val cat = categorias.find { it.id == gasto.categoriaId }
                gasto.toUI(cat?.nombre, cat?.color)
            })

            // Ordenar por fecha (descendente)
            val movimientosOrdenados = movimientosUI.sortedByDescending { it.fecha }

            val totalEnReservas = bolsillosDomain.sumOf { it.saldoActual }

            InicioEstado(
                nombreUsuario = usuario?.nombre ?: "Usuario",
                fotoPerfil = usuario?.fotoPerfil,
                saldoTotal = ingresosTotales - gastosTotales - totalEnReservas, // Saldo disponible real
                ingresosTotales = ingresosTotales,
                gastosTotales = gastosTotales,
                movimientosRecientes = movimientosOrdenados.take(10),
                bolsillos = bolsillosDomain.toUIList(),
                categorias = categorias.map { it.toCategoriaUI() }
            )
        }
    }
}
