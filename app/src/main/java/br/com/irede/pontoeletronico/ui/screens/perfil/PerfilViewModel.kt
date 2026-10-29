package br.com.irede.pontoeletronico.ui.screens.perfil

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Estado observavel da tela Meu perfil.
 */
data class PerfilUiState(
    val nome: String = "",
    val email: String = "",
    val carregando: Boolean = false,
)

/**
 * ViewModel da tela Perfil (MVVM): futuramente carrega os dados do usuario.
 */
class PerfilViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PerfilUiState())
    val uiState: StateFlow<PerfilUiState> = _uiState.asStateFlow()
}
