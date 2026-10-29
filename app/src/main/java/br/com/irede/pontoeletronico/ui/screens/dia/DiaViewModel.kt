package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryFake
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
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
    val registros: List<RegistroPonto> = emptyList(),
)

/**
 * ViewModel da tela Dia (MVVM). Busca os registros do dia no repositorio.
 *
 * O construtor sem argumentos usa o fake e serve ao viewModel() do Compose;
 * o construtor com o repositorio serve a injecao (Hilt) e aos testes.
 */
class DiaViewModel(
    private val repository: RegistroPontoRepository,
) : ViewModel() {
    constructor() : this(RegistroPontoRepositoryFake())

    private val _uiState = MutableStateFlow(DiaUiState())
    val uiState: StateFlow<DiaUiState> = _uiState.asStateFlow()

    init {
        carregarRegistros()
    }

    private fun carregarRegistros() {
        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            val registros = repository.registrosDoDia()
            _uiState.update { it.copy(carregando = false, registros = registros) }
        }
    }
}
