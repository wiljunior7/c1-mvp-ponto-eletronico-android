package br.com.irede.pontoeletronico.domain.model

/**
 * Resumo de um dia no historico de ponto: a data, o total trabalhado e as
 * batidas daquele dia.
 *
 * Obs: data/total como String nesta fase de mock (ver nota em RegistroPonto).
 */
data class RegistroDia(
    val data: String,
    val totalTrabalhado: String,
    val registros: List<RegistroPonto>,
)
