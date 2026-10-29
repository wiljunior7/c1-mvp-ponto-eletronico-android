package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado observavel da tela de Criar conta.
 */
data class CadastroUiState(
    val nome: String = "",
    val email: String = "",
    val senha: String = "",
    val confirmarSenha: String = "",
    val carregando: Boolean = false,
)

/**
 * ViewModel da tela de Criar conta (MVVM).
 */
class CadastroViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CadastroUiState())
    val uiState: StateFlow<CadastroUiState> = _uiState.asStateFlow()

    fun onNomeChange(valor: String) = _uiState.update { it.copy(nome = valor) }

    fun onEmailChange(valor: String) = _uiState.update { it.copy(email = valor) }

    fun onSenhaChange(valor: String) = _uiState.update { it.copy(senha = valor) }

    fun onConfirmarSenhaChange(valor: String) = _uiState.update { it.copy(confirmarSenha = valor) }
}
