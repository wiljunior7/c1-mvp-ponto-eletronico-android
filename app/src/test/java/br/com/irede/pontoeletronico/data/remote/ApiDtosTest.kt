package br.com.irede.pontoeletronico.data.remote

import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDateTime

/**
 * Garante que os DTOs leem e escrevem o JSON exatamente como a API Java (#85).
 */
class ApiDtosTest {
    private val gson = Gson()

    @Test
    fun `login devolve sessao com token, id, nome e funcao`() {
        val json = """{"token":"jwt.abc","tipo":"Bearer","id":7,"nome":"Mariana","funcao":"Analista de RH"}"""
        val sessao = gson.fromJson(json, LoginResponse::class.java).toSessao()
        assertEquals("jwt.abc", sessao.token)
        assertEquals(7L, sessao.usuario.id)
        assertEquals("Analista de RH", sessao.usuario.funcao)
    }

    @Test
    fun `registro le usuario_id e dataHora sem fuso`() {
        val json = """{"id":3,"tipo":"SAIDA","dataHora":"2026-11-06T14:25:00","usuario_id":7}"""
        val resposta = gson.fromJson(json, RegistroResponse::class.java)
        assertEquals(7L, resposta.usuarioId)
        val registro = resposta.toDomain()
        assertEquals(TipoRegistro.SAIDA, registro.tipo)
        assertEquals(LocalDateTime.of(2026, 11, 6, 14, 25), registro.dataHora)
    }

    @Test
    fun `registro envia o tipo pelo nome do enum`() {
        assertEquals("""{"tipo":"ENTRADA"}""", gson.toJson(TipoRegistro.ENTRADA.toRequest()))
    }

    @Test
    fun `login envia cpf e senha`() {
        assertEquals("""{"cpf":"12345678909","senha":"x"}""", gson.toJson(LoginRequest(cpf = "12345678909", senha = "x")))
    }
}
