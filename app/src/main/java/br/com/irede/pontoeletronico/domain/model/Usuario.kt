package br.com.irede.pontoeletronico.domain.model

/**
 * Funcionario autenticado no app.
 */
data class Usuario(
    val nome: String,
    val email: String,
    val cargo: String,
)
