package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Testes do fluxo de autenticacao fake e da sessao em memoria (#41).
 */
class AuthRepositoryFakeTest {
    private val auth = AuthRepositoryFake(latenciaMs = 0)

    @Test
    fun `conta demo entra com a senha certa e recebe token`() =
        runBlocking {
            val sessao = auth.entrar(AuthRepositoryFake.CPF_DEMO, AuthRepositoryFake.SENHA_DEMO)
            assertEquals("Analista de RH", sessao?.usuario?.funcao)
            assertNotNull(sessao?.token)
        }

    @Test
    fun `senha errada ou CPF inexistente nao entram`() =
        runBlocking {
            assertNull(auth.entrar(AuthRepositoryFake.CPF_DEMO, "errada"))
            assertNull(auth.entrar("00000000000", "12345678"))
        }

    @Test
    fun `conta criada consegue entrar, CPF repetido e recusado`() =
        runBlocking {
            assertTrue(auth.cadastrar("Joao", "11122233344", "Vendedor", "senha1234"))
            assertEquals("Joao", auth.entrar("11122233344", "senha1234")?.usuario?.nome)
            assertFalse(auth.cadastrar("Outro", "11122233344", "Caixa", "outra1234"))
        }

    @Test
    fun `sessao guarda o token e encerra limpando tudo`() =
        runBlocking {
            val sessao = DefaultSessionManager()
            assertFalse(sessao.hasActiveSession())
            sessao.iniciar(Usuario(id = 1, nome = "Mariana", funcao = "Analista de RH"), token = "abc")
            assertTrue(sessao.hasActiveSession())
            assertEquals("abc", sessao.tokenAtual())
            sessao.encerrar()
            assertNull(sessao.usuarioLogado())
            assertNull(sessao.tokenAtual())
        }
}
