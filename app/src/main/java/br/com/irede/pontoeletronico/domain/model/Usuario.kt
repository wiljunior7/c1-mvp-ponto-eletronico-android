package br.com.irede.pontoeletronico.domain.model

/**
 * Funcionario autenticado no app (o que o Perfil exibe).
 */
data class Usuario(
    val nome: String,
    val email: String,
)
