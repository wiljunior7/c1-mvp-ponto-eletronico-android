package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.data.local.RegistroDao
import br.com.irede.pontoeletronico.data.local.toDomain
import br.com.irede.pontoeletronico.data.local.toEntity
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Implementacao real do repositorio sobre o Room. Fonte unica de verdade: le o
 * [RegistroDao] de forma reativa e mapeia entidade -> dominio. O agrupamento do
 * historico por dia (com total trabalhado) e feito aqui (#39); o refinamento de
 * casos de borda fica para o #42.
 */
class RegistroPontoRepositoryRoom(
    private val dao: RegistroDao,
) : RegistroPontoRepository {
    override fun observarHistorico(): Flow<List<RegistroDia>> =
        dao.observarTodos().map { entidades ->
            entidades
                .map { it.toDomain() }
                .groupBy { it.dataHora.toLocalDate() }
                .map { (data, registros) ->
                    val ordenados = registros.sortedBy { it.dataHora }
                    RegistroDia(
                        data = data,
                        totalTrabalhado = totalTrabalhado(ordenados),
                        registros = ordenados,
                    )
                }.sortedByDescending { it.data }
        }

    override fun observarDia(dia: LocalDate): Flow<List<RegistroPonto>> =
        dao.observarTodos().map { entidades ->
            entidades
                .map { it.toDomain() }
                .filter { it.dataHora.toLocalDate() == dia }
                .sortedBy { it.dataHora }
        }

    override suspend fun ultimoRegistro(): RegistroPonto? = dao.ultimo()?.toDomain()

    override suspend fun registrar(registro: RegistroPonto) {
        dao.inserir(registro.toEntity())
    }

    /**
     * Soma os intervalos ENTRADA -> SAIDA do dia. Pareamento direto na ordem
     * cronologica; batidas impares ou fora de ordem ficam para o #42.
     */
    private fun totalTrabalhado(registros: List<RegistroPonto>): Duration {
        var total = Duration.ZERO
        var entradaAberta: LocalDateTime? = null
        for (registro in registros) {
            when (registro.tipo) {
                TipoRegistro.ENTRADA -> {
                    entradaAberta = registro.dataHora
                }

                TipoRegistro.SAIDA -> {
                    val entrada = entradaAberta
                    if (entrada != null) {
                        total = total.plus(Duration.between(entrada, registro.dataHora))
                        entradaAberta = null
                    }
                }
            }
        }
        return total
    }
}
