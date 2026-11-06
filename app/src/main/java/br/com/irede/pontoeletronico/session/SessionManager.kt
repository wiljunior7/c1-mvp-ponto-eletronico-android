package br.com.irede.pontoeletronico.session

import br.com.irede.pontoeletronico.domain.model.Usuario

/**
 * Gerenciador de sessao do usuario (#41): guarda quem esta logado, para a
 * Splash decidir entre Login e Main, o Perfil exibir os dados e o Sair limpar.
 */
interface SessionManager {
    suspend fun hasActiveSession(): Boolean

    /** Usuario logado, ou null sem sessao. */
    suspend fun usuarioLogado(): Usuario?

    /** Abre a sessao apos um login bem-sucedido. */
    suspend fun iniciar(usuario: Usuario)

    /** Encerra a sessao (logout). */
    suspend fun encerrar()
}

/**
 * Sessao em memoria, para @Preview e testes. O app usa o SessionDataStore.
 */
class DefaultSessionManager(
    private var usuario: Usuario? = null,
) : SessionManager {
    override suspend fun hasActiveSession(): Boolean = usuario != null

    override suspend fun usuarioLogado(): Usuario? = usuario

    override suspend fun iniciar(usuario: Usuario) {
        this.usuario = usuario
    }

    override suspend fun encerrar() {
        usuario = null
    }
}
