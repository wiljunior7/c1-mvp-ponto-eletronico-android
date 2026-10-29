package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Estado observavel da tela Historico de Ponto.
 */
data class HistoricoUiState(
    val carregando: Boolean = false,
)

/**
 * ViewModel da tela Historico (MVVM): futuramente carrega o historico de pontos.
 */
class HistoricoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HistoricoUiState())
    val uiState: StateFlow<HistoricoUiState> = _uiState.asStateFlow()
}
