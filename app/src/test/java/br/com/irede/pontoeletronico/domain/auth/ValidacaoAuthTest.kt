package br.com.irede.pontoeletronico.domain.auth

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Testes das regras dos formularios de Login e Criar conta (#29), alinhadas a API.
 */
class ValidacaoAuthTest {
    @Test
    fun `CPF vale com 11 digitos, com ou sem pontuacao`() {
        assertTrue(ValidacaoAuth.cpfValido("12345678909"))
        assertTrue(ValidacaoAuth.cpfValido("123.456.789-09"))
        assertFalse(ValidacaoAuth.cpfValido("1234567890"))
        assertFalse(ValidacaoAuth.cpfValido("123456789012"))
        assertFalse(ValidacaoAuth.cpfValido(""))
    }

    @Test
    fun `CPF vai para a API so com os digitos`() {
        assertEquals("12345678909", ValidacaoAuth.soDigitos("123.456.789-09"))
    }

    @Test
    fun `login exige CPF valido e senha preenchida`() {
        assertTrue(ValidacaoAuth.loginValido("12345678909", "x"))
        assertFalse(ValidacaoAuth.loginValido("12345678909", ""))
        assertFalse(ValidacaoAuth.loginValido("123", "12345678"))
    }

    @Test
    fun `cadastro valido nao tem erros`() {
        val erros = ValidacaoAuth.errosCadastro("Mariana", "12345678909", "Analista de RH", "12345678", "12345678")
        assertTrue(erros.isEmpty())
    }

    @Test
    fun `senhas diferentes acusam so a confirmacao`() {
        val erros = ValidacaoAuth.errosCadastro("Mariana", "12345678909", "Analista de RH", "12345678", "1234567")
        assertEquals(setOf(CampoCadastro.CONFIRMAR_SENHA), erros.keys)
        assertEquals("As senhas não coincidem.", erros[CampoCadastro.CONFIRMAR_SENHA])
    }

    @Test
    fun `cadastro vazio acusa nome, CPF, funcao e senha`() {
        val erros = ValidacaoAuth.errosCadastro("", "", "", "", "")
        assertEquals(setOf(CampoCadastro.NOME, CampoCadastro.CPF, CampoCadastro.FUNCAO, CampoCadastro.SENHA), erros.keys)
    }

    @Test
    fun `senha abaixo do minimo e invalida`() {
        assertFalse(ValidacaoAuth.senhaValida("1234567"))
        assertTrue(ValidacaoAuth.senhaValida("12345678"))
    }
}
