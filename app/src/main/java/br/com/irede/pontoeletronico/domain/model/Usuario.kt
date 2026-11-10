package br.com.irede.pontoeletronico.domain.model

/**
 * Funcionario autenticado, no formato que a API devolve no login
 * (`POST /auth/login` → `id`, `nome`, `funcao`).
 */
data class Usuario(
    val id: Long,
    val nome: String,
    val funcao: String,
)
