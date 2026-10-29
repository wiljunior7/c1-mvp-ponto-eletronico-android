package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Estado observavel da tela Dia (Ponto Eletronico).
 */
data class DiaUiState(
    val carregando: Boolean = false,
)

/**
 * ViewModel da tela Dia (MVVM): futuramente carrega os registros do dia.
 */
class DiaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DiaUiState())
    val uiState: StateFlow<DiaUiState> = _uiState.asStateFlow()
}
