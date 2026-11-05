package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryFake
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * Estado observavel da tela Historico de Ponto.
 */
data class HistoricoUiState(
    val carregando: Boolean = true,
    val dias: List<RegistroDia> = emptyList(),
)

/**
 * ViewModel da tela Historico (MVVM). Observa o historico agrupado no
 * repositorio (fonte reativa) e o expoe como estado da tela.
 *
 * O construtor sem argumentos usa o fake (@Preview / viewModel() padrao); o
 * construtor com o repositorio recebe a fonte real via ServiceLocator/Factory.
 */
class HistoricoViewModel(
    private val repository: RegistroPontoRepository,
) : ViewModel() {
    constructor() : this(RegistroPontoRepositoryFake())

    val uiState: StateFlow<HistoricoUiState> =
        repository
            .observarHistorico()
            .map { dias -> HistoricoUiState(carregando = false, dias = dias) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_ASSINATURA_MS),
                initialValue = HistoricoUiState(carregando = true),
            )

    private companion object {
        const val TIMEOUT_ASSINATURA_MS = 5_000L
    }
}
