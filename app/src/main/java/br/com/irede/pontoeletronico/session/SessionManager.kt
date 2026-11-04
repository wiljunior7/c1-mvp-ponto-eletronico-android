package br.com.irede.pontoeletronico.session

/**
 * Gerenciador de sessão do usuário.
 * Identifica se existe uma sessão ativa no aplicativo.
 */
interface SessionManager {
    fun hasActiveSession(): Boolean
}

/**
 * Implementação de demonstração / mock para gerenciar a sessão.
 */
class DefaultSessionManager(
    private val hasSession: Boolean = false,
) : SessionManager {
    override fun hasActiveSession(): Boolean = hasSession
}
