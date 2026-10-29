package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado observavel da tela Dia (Ponto Eletronico).
 */
data class DiaUiState(
    val carregando: Boolean = true,
)

/**
 * ViewModel da tela Dia (MVVM). Simula um carregamento inicial para exibir o
 * skeleton; aqui depois entra a busca real dos registros do dia no repositorio.
 */
class DiaViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DiaUiState())
    val uiState: StateFlow<DiaUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            delay(DURACAO_CARREGAMENTO_SIMULADO)
            _uiState.update { it.copy(carregando = false) }
        }
    }

    private companion object {
        const val DURACAO_CARREGAMENTO_SIMULADO = 1500L
    }
}
