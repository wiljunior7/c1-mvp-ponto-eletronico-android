package br.com.irede.pontoeletronico.ui.screens.perfil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.UsuarioRepositoryFake
import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.domain.repository.UsuarioRepository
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
 * ViewModel da tela Perfil (MVVM). Busca os dados do usuario no repositorio.
 */
class PerfilViewModel(
    private val repository: UsuarioRepository,
) : ViewModel() {
    constructor() : this(UsuarioRepositoryFake())

    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()

    init {
        carregarUsuario()
    }

    private fun carregarUsuario() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            val usuario = repository.usuarioAtual()
            _uiState.update { it.copy(carregando = false, usuario = usuario) }
        }
    }

    fun sair(onConcluido: () -> Unit) {
        viewModelScope.launch {
            repository.limparSessao()
            onConcluido()
        }
    }
}
