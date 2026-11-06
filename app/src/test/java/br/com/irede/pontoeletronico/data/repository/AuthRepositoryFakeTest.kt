package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Testes do fluxo de autenticacao fake e da sessao em memoria (#41).
 */
class AuthRepositoryFakeTest {
    private val auth = AuthRepositoryFake(latenciaMs = 0)

    @Test
    fun `conta demo entra com a senha certa`() =
        runBlocking {
            val usuario = auth.entrar(AuthRepositoryFake.EMAIL_DEMO, AuthRepositoryFake.SENHA_DEMO)
            assertEquals(AuthRepositoryFake.EMAIL_DEMO, usuario?.email)
        }

    @Test
    fun `senha errada ou e-mail inexistente nao entram`() =
        runBlocking {
            assertNull(auth.entrar(AuthRepositoryFake.EMAIL_DEMO, "errada"))
            assertNull(auth.entrar("ninguem@empresa.com", "12345678"))
        }

    @Test
    fun `conta criada consegue entrar, e-mail repetido e recusado`() =
        runBlocking {
            assertTrue(auth.cadastrar("Joao", "Joao@Empresa.com", "senha1234"))
            assertEquals("Joao", auth.entrar("joao@empresa.com", "senha1234")?.nome)
            assertFalse(auth.cadastrar("Outro", "joao@empresa.com", "outra1234"))
        }

    @Test
    fun `sessao abre e encerra`() =
        runBlocking {
            val sessao = DefaultSessionManager()
            assertFalse(sessao.hasActiveSession())
            sessao.iniciar(Usuario(nome = "Mariana", email = "mariana@empresa.com"))
            assertTrue(sessao.hasActiveSession())
            sessao.encerrar()
            assertNull(sessao.usuarioLogado())
        }
}
