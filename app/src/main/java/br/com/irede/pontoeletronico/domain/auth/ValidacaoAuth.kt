package br.com.irede.pontoeletronico.domain.auth

/**
 * Regras de validacao dos formularios de Login e Criar conta (#29). Funcoes
 * puras, testadas em ValidacaoAuthTest.
 */
object ValidacaoAuth {
    const val SENHA_MINIMA = 8

    private val REGEX_EMAIL = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")

    fun emailValido(email: String): Boolean = REGEX_EMAIL.matches(email.trim())

    fun senhaValida(senha: String): Boolean = senha.length >= SENHA_MINIMA

    /** Login so precisa de e-mail valido e alguma senha. */
    fun loginValido(
        email: String,
        senha: String,
    ): Boolean = emailValido(email) && senha.isNotEmpty()

    /** Erros do cadastro por campo; vazio = formulario valido. */
    fun errosCadastro(
        nome: String,
        email: String,
        senha: String,
        confirmarSenha: String,
    ): Map<CampoCadastro, String> =
        buildMap {
            if (nome.isBlank()) put(CampoCadastro.NOME, "Informe seu nome completo.")
            if (!emailValido(email)) put(CampoCadastro.EMAIL, "Informe um e-mail válido.")
            if (!senhaValida(senha)) put(CampoCadastro.SENHA, "A senha precisa ter no mínimo $SENHA_MINIMA caracteres.")
            if (confirmarSenha != senha) put(CampoCadastro.CONFIRMAR_SENHA, "As senhas não coincidem.")
        }
}

enum class CampoCadastro { NOME, EMAIL, SENHA, CONFIRMAR_SENHA }
