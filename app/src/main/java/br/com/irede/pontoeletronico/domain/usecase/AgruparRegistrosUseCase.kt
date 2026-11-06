package br.com.irede.pontoeletronico.domain.usecase

import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import java.time.Duration
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

/**
 * Agrupa as batidas por dia e calcula o total trabalhado de cada dia (#42),
 * para o Historico. Funcao pura (sem IO): dada a lista de registros, devolve os
 * [RegistroDia] do mais recente para o mais antigo, com as batidas de cada dia
 * em ordem cronologica. Entrada sem horario de referencia da UI fica na camada
 * de tela.
 */
class AgruparRegistrosUseCase {
    operator fun invoke(registros: List<RegistroPonto>): List<RegistroDia> =
        registros
            .groupBy { it.dataHora.toLocalDate() }
            .map { (data, doDia) ->
                val ordenados = doDia.sortedBy { it.dataHora }
                RegistroDia(
                    data = data,
                    totalTrabalhado = totalTrabalhado(ordenados),
                    registros = ordenados,
                )
            }.sortedByDescending { it.data }

    /**
     * Soma os intervalos ENTRADA -> SAIDA de um dia (lista ja em ordem
     * cronologica). Refino do #42: uma ENTRADA sem SAIDA nao conta; ENTRADAs
     * repetidas antes de uma SAIDA mantem a primeira em aberto; uma SAIDA sem
     * ENTRADA aberta e ignorada.
     */
    private fun totalTrabalhado(ordenados: List<RegistroPonto>): Duration {
        var total = Duration.ZERO
        var entradaAberta: LocalDateTime? = null
        for (registro in ordenados) {
            // Minutos cheios: o total bate com os horarios exibidos (HH:mm), sem segundos ocultos.
            val horario = registro.dataHora.truncatedTo(ChronoUnit.MINUTES)
            when (registro.tipo) {
                TipoRegistro.ENTRADA -> {
                    if (entradaAberta == null) entradaAberta = horario
                }

                TipoRegistro.SAIDA -> {
                    val entrada = entradaAberta
                    if (entrada != null) {
                        total = total.plus(Duration.between(entrada, horario))
                        entradaAberta = null
                    }
                }
            }
        }
        return total
    }
}
