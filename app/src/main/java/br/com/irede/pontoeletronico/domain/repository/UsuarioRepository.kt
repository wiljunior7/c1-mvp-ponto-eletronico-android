package br.com.irede.pontoeletronico.domain.repository

import br.com.irede.pontoeletronico.domain.model.Usuario

/**
 * CONTRATO de acesso aos dados do usuario autenticado.
 */
interface UsuarioRepository {
    suspend fun usuarioAtual(): Usuario

    suspend fun limparSessao()
}
