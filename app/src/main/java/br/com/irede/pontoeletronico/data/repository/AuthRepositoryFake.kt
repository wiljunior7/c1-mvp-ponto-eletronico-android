package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.domain.repository.AuthRepository
import kotlinx.coroutines.delay

/**
 * Autenticacao FAKE em memoria, ate existir o back end. Comeca com uma conta
 * de demonstracao ([EMAIL_DEMO]/[SENHA_DEMO]); a tela Criar conta adiciona outras.
 *
 * shortcut: contas criadas somem ao fechar o app (so a sessao persiste); trocar
 * pela implementacao de rede na integracao com o back end.
 */
class AuthRepositoryFake(
    private val latenciaMs: Long = LATENCIA_MOCK,
) : AuthRepository {
    private data class Conta(
        val usuario: Usuario,
        val senha: String,
    )

    private val contas =
        mutableMapOf(
            EMAIL_DEMO to Conta(Usuario(nome = "Mariana Souza Oliveira", email = EMAIL_DEMO), SENHA_DEMO),
        )

    override suspend fun entrar(
        email: String,
        senha: String,
    ): Usuario? {
        delay(latenciaMs)
        return contas[email.lowercase()]?.takeIf { it.senha == senha }?.usuario
    }

    override suspend fun cadastrar(
        nome: String,
        email: String,
        senha: String,
    ): Boolean {
        delay(latenciaMs)
        val chave = email.lowercase()
        if (chave in contas) return false
        contas[chave] = Conta(Usuario(nome = nome, email = email), senha)
        return true
    }

    companion object {
        const val EMAIL_DEMO = "mariana@empresa.com"
        const val SENHA_DEMO = "12345678"
        private const val LATENCIA_MOCK = 600L
    }
}
