package br.com.irede.pontoeletronico.domain.auth

/**
 * Regras de validacao dos formularios de Login e Criar conta (#29), alinhadas
 * a API: o CPF vai so com os 11 digitos (`@Pattern("\\d{11}")` no back end).
 * Funcoes puras, testadas em ValidacaoAuthTest.
 */
object ValidacaoAuth {
    const val SENHA_MINIMA = 8
    private const val DIGITOS_CPF = 11

    /** CPF como a API espera: so os digitos (aceita o usuario digitar pontos e traco). */
    fun soDigitos(cpf: String): String = cpf.filter { it.isDigit() }

    fun cpfValido(cpf: String): Boolean = soDigitos(cpf).length == DIGITOS_CPF

    fun senhaValida(senha: String): Boolean = senha.length >= SENHA_MINIMA

    /** Login so precisa de CPF valido e alguma senha. */
    fun loginValido(
        cpf: String,
        senha: String,
    ): Boolean = cpfValido(cpf) && senha.isNotEmpty()

    /** Erros do cadastro por campo; vazio = formulario valido. */
    fun errosCadastro(
        nome: String,
        cpf: String,
        funcao: String,
        senha: String,
        confirmarSenha: String,
    ): Map<CampoCadastro, String> =
        buildMap {
            if (nome.isBlank()) put(CampoCadastro.NOME, "Informe seu nome completo.")
            if (!cpfValido(cpf)) put(CampoCadastro.CPF, "Informe um CPF com 11 dígitos.")
            if (funcao.isBlank()) put(CampoCadastro.FUNCAO, "Informe sua função.")
            if (!senhaValida(senha)) put(CampoCadastro.SENHA, "A senha precisa ter no mínimo $SENHA_MINIMA caracteres.")
            if (confirmarSenha != senha) put(CampoCadastro.CONFIRMAR_SENHA, "As senhas não coincidem.")
        }
}

enum class CampoCadastro { NOME, CPF, FUNCAO, SENHA, CONFIRMAR_SENHA }
