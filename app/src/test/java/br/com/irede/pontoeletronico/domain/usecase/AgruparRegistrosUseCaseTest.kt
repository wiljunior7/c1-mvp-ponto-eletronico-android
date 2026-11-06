package br.com.irede.pontoeletronico.domain.usecase

import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Testes do agrupamento por dia e soma de horas (#42).
 */
class AgruparRegistrosUseCaseTest {
    private val agrupar = AgruparRegistrosUseCase()

    @Test
    fun `agrupa por dia, do mais recente para o mais antigo`() {
        val registros =
            listOf(
                ponto(1, TipoRegistro.ENTRADA, 2026, 4, 14, 8, 0),
                ponto(2, TipoRegistro.ENTRADA, 2026, 4, 15, 8, 0),
            )
        val dias = agrupar(registros)
        assertEquals(2, dias.size)
        assertEquals(LocalDate.of(2026, 4, 15), dias[0].data)
        assertEquals(LocalDate.of(2026, 4, 14), dias[1].data)
    }

    @Test
    fun `soma um par entrada-saida`() {
        val registros =
            listOf(
                ponto(1, TipoRegistro.ENTRADA, 2026, 4, 15, 8, 0),
                ponto(2, TipoRegistro.SAIDA, 2026, 4, 15, 12, 0),
            )
        assertEquals(Duration.ofHours(4), agrupar(registros).single().totalTrabalhado)
    }

    @Test
    fun `soma multiplos pares no mesmo dia`() {
        val registros =
            listOf(
                ponto(1, TipoRegistro.ENTRADA, 2026, 4, 15, 8, 0),
                ponto(2, TipoRegistro.SAIDA, 2026, 4, 15, 12, 0),
                ponto(3, TipoRegistro.ENTRADA, 2026, 4, 15, 13, 0),
                ponto(4, TipoRegistro.SAIDA, 2026, 4, 15, 17, 0),
            )
        assertEquals(Duration.ofHours(8), agrupar(registros).single().totalTrabalhado)
    }

    @Test
    fun `ordena cronologicamente antes de somar`() {
        val registros =
            listOf(
                ponto(2, TipoRegistro.SAIDA, 2026, 4, 15, 12, 0),
                ponto(1, TipoRegistro.ENTRADA, 2026, 4, 15, 8, 0),
            )
        val dia = agrupar(registros).single()
        assertEquals(Duration.ofHours(4), dia.totalTrabalhado)
        assertEquals(TipoRegistro.ENTRADA, dia.registros.first().tipo)
    }

    @Test
    fun `soma em minutos cheios, ignorando os segundos ocultos na tela`() {
        // Caso real: na tela 21:45-21:54 (9) + 21:56-22:04 (8) = 17 min; com segundos daria 16.
        val registros =
            listOf(
                RegistroPonto(1, TipoRegistro.ENTRADA, LocalDateTime.of(2026, 11, 5, 21, 45, 36)),
                RegistroPonto(2, TipoRegistro.SAIDA, LocalDateTime.of(2026, 11, 5, 21, 54, 39)),
                RegistroPonto(3, TipoRegistro.ENTRADA, LocalDateTime.of(2026, 11, 5, 21, 56, 25)),
                RegistroPonto(4, TipoRegistro.SAIDA, LocalDateTime.of(2026, 11, 5, 22, 4, 0)),
            )
        assertEquals(Duration.ofMinutes(17), agrupar(registros).single().totalTrabalhado)
    }

    @Test
    fun `entrada sem saida nao conta no total`() {
        val registros = listOf(ponto(1, TipoRegistro.ENTRADA, 2026, 4, 15, 8, 0))
        assertEquals(Duration.ZERO, agrupar(registros).single().totalTrabalhado)
    }

    @Test
    fun `lista vazia devolve vazio`() {
        assertEquals(emptyList<Any>(), agrupar(emptyList()))
    }

    private fun ponto(
        id: Long,
        tipo: TipoRegistro,
        ano: Int,
        mes: Int,
        dia: Int,
        hora: Int,
        minuto: Int,
    ) = RegistroPonto(id = id, tipo = tipo, dataHora = LocalDateTime.of(ano, mes, dia, hora, minuto))
}
