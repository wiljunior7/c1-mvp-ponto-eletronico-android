package br.com.irede.pontoeletronico.domain.model

/**
 * Uma batida de ponto do funcionario.
 *
 * Obs: horario esta como String nesta fase de mock. Ao ligar dados reais,
 * migrar para java.time.LocalTime (habilitando core library desugaring para
 * manter o minSdk 24).
 */
data class RegistroPonto(
    val id: Long,
    val tipo: TipoRegistro,
    val horario: String,
)
