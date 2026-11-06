package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.AuthRepositoryFake
import br.com.irede.pontoeletronico.domain.auth.ValidacaoAuth
import br.com.irede.pontoeletronico.domain.repository.AuthRepository
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import br.com.irede.pontoeletronico.session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado observavel da tela de Login.
 */
data class LoginUiState(
    val carregando: Boolean = false,
    val credenciaisInvalidas: Boolean = false,
)

/**
 * ViewModel da tela de Login (#29/#41): guarda os campos, valida o formulario
 * ([ValidacaoAuth]) e, ao entrar, autentica no [AuthRepository] e abre a sessao.
 *
 * O construtor sem argumentos usa os fakes (@Preview / viewModel() padrao).
 */
class LoginViewModel(
    private val auth: AuthRepository,
    private val session: SessionManager,
) : ViewModel() {
    constructor() : this(AuthRepositoryFake(), DefaultSessionManager())

    val email = TextFieldState()
    val senha = TextFieldState()

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    /** Le os campos (estado do Compose), entao recompõe a cada digitacao. */
    val formularioValido: Boolean
        get() = ValidacaoAuth.loginValido(email.text.toString(), senha.text.toString())

    /** E-mail digitado e invalido (vazio nao mostra erro). */
    val emailInvalido: Boolean
        get() = email.text.isNotEmpty() && !ValidacaoAuth.emailValido(email.text.toString())

    fun entrar(aoEntrar: () -> Unit) {
        if (!formularioValido || _uiState.value.carregando) return
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            val usuario = auth.entrar(email.text.toString().trim(), senha.text.toString())
            if (usuario == null) {
                _uiState.update { it.copy(carregando = false, credenciaisInvalidas = true) }
            } else {
                session.iniciar(usuario)
                _uiState.update { it.copy(carregando = false) }
                aoEntrar()
            }
        }
    }

    fun fecharErro() = _uiState.update { it.copy(credenciaisInvalidas = false) }
}
