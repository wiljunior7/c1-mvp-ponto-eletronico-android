package br.com.irede.pontoeletronico.ui.screens.perfil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.session.DefaultSessionManager
import br.com.irede.pontoeletronico.session.SessionManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado observavel da tela Meu perfil.
 */
data class PerfilUiState(
    val carregando: Boolean = true,
    val usuario: Usuario? = null,
)

/**
 * ViewModel da tela Perfil (MVVM): exibe o usuario da sessao e, ao sair,
 * encerra a sessao (#41).
 *
 * O construtor sem argumentos usa uma sessao em memoria com um usuario de
 * exemplo (@Preview / viewModel() padrao).
 */
class PerfilViewModel(
    private val session: SessionManager,
) : ViewModel() {
    constructor() : this(DefaultSessionManager(Usuario(id = 1, nome = "Mariana Souza Oliveira", funcao = "Analista de RH")))

    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val usuario = session.usuarioLogado()
            _uiState.update { it.copy(carregando = false, usuario = usuario) }
        }
    }

    fun sair(aoSair: () -> Unit) {
        viewModelScope.launch {
            session.encerrar()
            aoSair()
        }
    }
}
