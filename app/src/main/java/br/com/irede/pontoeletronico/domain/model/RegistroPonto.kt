package br.com.irede.pontoeletronico.domain.model

import java.time.LocalDateTime

/**
 * Uma batida de ponto do funcionario.
 *
 * [dataHora] e o carimbo (timestamp) do momento da batida. A data e a hora do
 * prototipo derivam dele: `dataHora.toLocalDate()` e `dataHora.toLocalTime()`.
 * A formatacao para exibicao (ex.: "08:30") fica na camada de UI.
 */
data class RegistroPonto(
    val id: Long,
    val tipo: TipoRegistro,
    val dataHora: LocalDateTime,
)
