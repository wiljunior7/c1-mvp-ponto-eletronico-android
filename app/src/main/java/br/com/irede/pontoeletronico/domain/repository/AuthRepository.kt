package br.com.irede.pontoeletronico.domain.repository

import br.com.irede.pontoeletronico.domain.model.Usuario

/**
 * Contrato de autenticacao (#41). Hoje implementado por um fake em memoria;
 * na integracao, a versao de rede chama o back end (login e cadastro).
 */
interface AuthRepository {
    /** Usuario das credenciais, ou null se nao existe conta com esse e-mail e senha. */
    suspend fun entrar(
        email: String,
        senha: String,
    ): Usuario?

    /** Cria a conta; false se o e-mail ja estiver cadastrado. */
    suspend fun cadastrar(
        nome: String,
        email: String,
        senha: String,
    ): Boolean
}
