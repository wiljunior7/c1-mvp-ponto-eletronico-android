package br.com.irede.pontoeletronico.session

import br.com.irede.pontoeletronico.domain.model.Usuario

/**
 * Gerenciador de sessao do usuario (#41): guarda quem esta logado e o token
 * JWT da API, para a Splash decidir entre Login e Main, o Perfil exibir os
 * dados, o cliente HTTP autenticar as chamadas e o Sair limpar.
 */
interface SessionManager {
    suspend fun hasActiveSession(): Boolean

    /** Usuario logado, ou null sem sessao. */
    suspend fun usuarioLogado(): Usuario?

    /**
     * Token JWT da sessao, para o cabecalho `Authorization: Bearer`. Nao suspende
     * porque e lido pelo interceptor do OkHttp a cada chamada.
     */
    fun tokenAtual(): String?

    /** Abre a sessao apos um login bem-sucedido. */
    suspend fun iniciar(
        usuario: Usuario,
        token: String,
    )

    /** Encerra a sessao (logout ou token expirado). */
    suspend fun encerrar()
}

/**
 * Sessao em memoria, para @Preview e testes. O app usa o SessionDataStore.
 */
class DefaultSessionManager(
    private var usuario: Usuario? = null,
    private var token: String? = null,
) : SessionManager {
    override suspend fun hasActiveSession(): Boolean = usuario != null

    override suspend fun usuarioLogado(): Usuario? = usuario

    override fun tokenAtual(): String? = token

    override suspend fun iniciar(
        usuario: Usuario,
        token: String,
    ) {
        this.usuario = usuario
        this.token = token
    }

    override suspend fun encerrar() {
        usuario = null
        token = null
    }
}
