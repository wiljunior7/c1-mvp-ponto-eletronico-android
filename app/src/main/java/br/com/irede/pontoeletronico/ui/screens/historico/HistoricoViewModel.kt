package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryFake
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado observavel da tela Historico de Ponto.
 */
data class HistoricoUiState(
    val carregando: Boolean = true,
    val dias: List<RegistroDia> = emptyList(),
)

/**
 * ViewModel da tela Historico (MVVM). Busca o historico no repositorio.
 */
class HistoricoViewModel(
    private val repository: RegistroPontoRepository,
) : ViewModel() {
    constructor() : this(RegistroPontoRepositoryFake())

    private val _uiState = MutableStateFlow(HistoricoUiState())
    val uiState: StateFlow<HistoricoUiState> = _uiState.asStateFlow()

    init {
        carregarHistorico()
    }

    private fun carregarHistorico() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            val dias = repository.historico()
            _uiState.update { it.copy(carregando = false, dias = dias) }
        }
    }
}
