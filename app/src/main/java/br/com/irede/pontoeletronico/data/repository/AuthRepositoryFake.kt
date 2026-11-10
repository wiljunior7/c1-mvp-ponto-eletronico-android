package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.domain.repository.AuthRepository
import br.com.irede.pontoeletronico.domain.repository.SessaoAutenticada
import kotlinx.coroutines.delay

/**
 * Autenticacao FAKE em memoria, ate a integracao com a API. Comeca com uma
 * conta de demonstracao ([CPF_DEMO]/[SENHA_DEMO]); a tela Criar conta adiciona outras.
 *
 * shortcut: contas criadas somem ao fechar o app (so a sessao persiste); trocar
 * pela implementacao de rede no AppContainer na integracao com o back end.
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
            CPF_DEMO to Conta(Usuario(id = 1, nome = "Mariana Souza Oliveira", funcao = "Analista de RH"), SENHA_DEMO),
        )

    override suspend fun entrar(
        cpf: String,
        senha: String,
    ): SessaoAutenticada? {
        delay(latenciaMs)
        val conta = contas[cpf]?.takeIf { it.senha == senha } ?: return null
        return SessaoAutenticada(conta.usuario, token = "token-fake-${conta.usuario.id}")
    }

    override suspend fun cadastrar(
        nome: String,
        cpf: String,
        funcao: String,
        senha: String,
    ): Boolean {
        delay(latenciaMs)
        if (cpf in contas) return false
        contas[cpf] = Conta(Usuario(id = contas.size + 1L, nome = nome, funcao = funcao), senha)
        return true
    }

    companion object {
        const val CPF_DEMO = "12345678909"
        const val SENHA_DEMO = "12345678"
        private const val LATENCIA_MOCK = 600L
    }
}
