package br.com.irede.pontoeletronico.domain.usecase

import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDateTime

/**
 * Testes da regra pura de ponto (#40): alternancia igual a da API e janela de duplicado.
 */
class RegistrarPontoUseCaseTest {
    @Test
    fun `sem batida anterior, a proxima e Entrada`() {
        assertEquals(TipoRegistro.ENTRADA, RegistrarPontoUseCase.proximoTipo(null))
    }

    @Test
    fun `apos Entrada, a proxima e Saida`() {
        val ultimo = registro(TipoRegistro.ENTRADA, LocalDateTime.of(2026, 4, 15, 8, 0))
        assertEquals(TipoRegistro.SAIDA, RegistrarPontoUseCase.proximoTipo(ultimo))
    }

    @Test
    fun `apos Saida, a proxima e Entrada`() {
        val ultimo = registro(TipoRegistro.SAIDA, LocalDateTime.of(2026, 4, 15, 12, 0))
        assertEquals(TipoRegistro.ENTRADA, RegistrarPontoUseCase.proximoTipo(ultimo))
    }

    @Test
    fun `Entrada aberta de ontem pede Saida hoje, como a API (senao daria 409)`() {
        val ultimo = registro(TipoRegistro.ENTRADA, LocalDateTime.of(2026, 4, 14, 18, 0))
        val agora = LocalDateTime.of(2026, 4, 15, 8, 0)
        assertEquals(RegistrarPontoUseCase.Decisao.Permitido(TipoRegistro.SAIDA), RegistrarPontoUseCase.decidir(ultimo, agora))
    }

    @Test
    fun `sem batida anterior, decidir permite Entrada`() {
        val decisao = RegistrarPontoUseCase.decidir(ultimo = null, agora = LocalDateTime.of(2026, 4, 15, 8, 0))
        assertEquals(RegistrarPontoUseCase.Decisao.Permitido(TipoRegistro.ENTRADA), decisao)
    }

    @Test
    fun `batida dentro da janela e recusada como duplicado`() {
        val ultimo = registro(TipoRegistro.ENTRADA, LocalDateTime.of(2026, 4, 15, 8, 0, 0))
        val agora = LocalDateTime.of(2026, 4, 15, 8, 0, 30) // 30s depois, < 1 min
        val decisao = RegistrarPontoUseCase.decidir(ultimo, agora)
        assertEquals(RegistrarPontoUseCase.Decisao.Rejeitado(MotivoFalha.DUPLICADO_JANELA), decisao)
    }

    @Test
    fun `batida fora da janela alterna para Saida`() {
        val ultimo = registro(TipoRegistro.ENTRADA, LocalDateTime.of(2026, 4, 15, 8, 0))
        val agora = LocalDateTime.of(2026, 4, 15, 8, 5) // 5 min depois
        val decisao = RegistrarPontoUseCase.decidir(ultimo, agora)
        assertEquals(RegistrarPontoUseCase.Decisao.Permitido(TipoRegistro.SAIDA), decisao)
    }

    @Test
    fun `exatamente na janela nao e duplicado`() {
        val ultimo = registro(TipoRegistro.ENTRADA, LocalDateTime.of(2026, 4, 15, 8, 0, 0))
        val agora = LocalDateTime.of(2026, 4, 15, 8, 1, 0) // exatamente 1 min
        val decisao = RegistrarPontoUseCase.decidir(ultimo, agora)
        assertTrue(decisao is RegistrarPontoUseCase.Decisao.Permitido)
    }

    private fun registro(
        tipo: TipoRegistro,
        dataHora: LocalDateTime,
    ) = RegistroPonto(id = 1, tipo = tipo, dataHora = dataHora)
}
