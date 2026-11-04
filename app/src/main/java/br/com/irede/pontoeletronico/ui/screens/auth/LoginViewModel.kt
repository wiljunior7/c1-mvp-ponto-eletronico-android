package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Estado observavel da tela de Login.
 */
data class LoginUiState(
    val email: String = "",
    val senha: String = "",
    val carregando: Boolean = false,
)

/**
 * ViewModel da tela de Login (MVVM): guarda o estado do formulario e expoe
 * acoes. A logica real de autenticacao entra aqui depois.
 */
class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(valor: String) = _uiState.update { it.copy(email = valor) }

    fun onSenhaChange(valor: String) = _uiState.update { it.copy(senha = valor) }
}
