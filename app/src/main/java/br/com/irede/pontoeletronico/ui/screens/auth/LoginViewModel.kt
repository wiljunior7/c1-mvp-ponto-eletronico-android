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
    /** Vira true ao tocar em ENTRAR: a partir dai os campos mostram seus erros. */
    val tentouEntrar: Boolean = false,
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

    /** E-mail invalido: aparece ao digitar algo errado ou apos tocar em ENTRAR com ele vazio. */
    val emailInvalido: Boolean
        get() =
            (email.text.isNotEmpty() || _uiState.value.tentouEntrar) &&
                !ValidacaoAuth.emailValido(email.text.toString())

    /** Senha vazia so e acusada depois de tocar em ENTRAR. */
    val senhaVazia: Boolean
        get() = _uiState.value.tentouEntrar && senha.text.isEmpty()

    /**
     * ENTRAR fica sempre ativo (botao primario cheio, como no Figma); com o
     * formulario invalido o toque so revela os erros nos campos.
     */
    fun entrar(aoEntrar: () -> Unit) {
        if (_uiState.value.carregando) return
        _uiState.update { it.copy(tentouEntrar = true) }
        if (!formularioValido) return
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
