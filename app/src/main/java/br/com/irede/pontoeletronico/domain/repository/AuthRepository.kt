package br.com.irede.pontoeletronico.domain.repository

import br.com.irede.pontoeletronico.domain.model.Usuario

/** Resultado de um login aceito: o usuario e o token JWT da API. */
data class SessaoAutenticada(
    val usuario: Usuario,
    val token: String,
)

/**
 * Contrato de autenticacao (#41), espelhando a API Java:
 * - [entrar] → `POST /auth/login` `{ cpf, senha }`
 * - [cadastrar] → `POST /usuarios` `{ cpf, funcao, nome, senha }`
 *
 * Hoje implementado por um fake em memoria; a versao de rede entra no lugar
 * dele no AppContainer (issue de integracao).
 */
interface AuthRepository {
    /** Sessao do usuario, ou null se o CPF ou a senha forem invalidos (HTTP 401). */
    suspend fun entrar(
        cpf: String,
        senha: String,
    ): SessaoAutenticada?

    /** Cria a conta; false se o CPF ja estiver cadastrado. */
    suspend fun cadastrar(
        nome: String,
        cpf: String,
        funcao: String,
        senha: String,
    ): Boolean
}
