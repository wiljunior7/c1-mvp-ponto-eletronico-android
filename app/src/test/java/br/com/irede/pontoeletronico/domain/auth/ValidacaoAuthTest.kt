package br.com.irede.pontoeletronico.domain.auth

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Testes das regras dos formularios de Login e Criar conta (#29).
 */
class ValidacaoAuthTest {
    @Test
    fun `e-mail valido e invalido`() {
        assertTrue(ValidacaoAuth.emailValido("mariana@empresa.com"))
        assertTrue(ValidacaoAuth.emailValido("  mariana@empresa.com  "))
        assertFalse(ValidacaoAuth.emailValido("mariana@"))
        assertFalse(ValidacaoAuth.emailValido("mariana.empresa.com"))
        assertFalse(ValidacaoAuth.emailValido(""))
    }

    @Test
    fun `login exige e-mail valido e senha preenchida`() {
        assertTrue(ValidacaoAuth.loginValido("mariana@empresa.com", "x"))
        assertFalse(ValidacaoAuth.loginValido("mariana@empresa.com", ""))
        assertFalse(ValidacaoAuth.loginValido("mariana", "12345678"))
    }

    @Test
    fun `cadastro valido nao tem erros`() {
        val erros = ValidacaoAuth.errosCadastro("Mariana", "mariana@empresa.com", "12345678", "12345678")
        assertTrue(erros.isEmpty())
    }

    @Test
    fun `senhas diferentes acusam so a confirmacao`() {
        val erros = ValidacaoAuth.errosCadastro("Mariana", "mariana@empresa.com", "12345678", "1234567")
        assertEquals(setOf(CampoCadastro.CONFIRMAR_SENHA), erros.keys)
        assertEquals("As senhas não coincidem.", erros[CampoCadastro.CONFIRMAR_SENHA])
    }

    @Test
    fun `cadastro vazio acusa nome, e-mail e senha`() {
        val erros = ValidacaoAuth.errosCadastro("", "", "", "")
        assertEquals(setOf(CampoCadastro.NOME, CampoCadastro.EMAIL, CampoCadastro.SENHA), erros.keys)
    }

    @Test
    fun `senha abaixo do minimo e invalida`() {
        assertFalse(ValidacaoAuth.senhaValida("1234567"))
        assertTrue(ValidacaoAuth.senhaValida("12345678"))
    }
}
