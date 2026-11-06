package br.com.irede.pontoeletronico.domain.model

import java.time.Duration
import java.time.LocalDate

/**
 * Resumo de um dia no historico de ponto: a [data], o [totalTrabalhado] e as
 * batidas daquele dia.
 *
 * A formatacao para exibicao (ex.: "Segunda-feira, 14/04/2026" e "08h05min")
 * fica na camada de UI.
 */
data class RegistroDia(
    val data: LocalDate,
    val totalTrabalhado: Duration,
    val registros: List<RegistroPonto>,
)
