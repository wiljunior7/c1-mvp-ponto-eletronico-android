package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryFake
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import br.com.irede.pontoeletronico.ui.components.DiaCalendario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado observavel da tela Dia (Ponto Eletronico): o mes exibido, os dias da
 * semana, o dia selecionado e os registros desse dia, alem do carregamento.
 */
data class DiaUiState(
    val carregando: Boolean = true,
    val mesAno: String = "",
    val dias: List<DiaCalendario> = emptyList(),
    val diaSelecionadoId: String = "",
    val registros: List<RegistroPonto> = emptyList(),
)

/**
 * ViewModel da tela Dia (MVVM). Mantem a semana e o dia selecionado e busca os
 * registros do dia no repositorio.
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

    // Registros por dia (chave = id do DiaCalendario). Na fase de mock, so o
    // dia padrao tem batidas; os demais exercitam o estado vazio da tela.
    private var registrosPorDia: Map<String, List<RegistroPonto>> = emptyMap()

    init {
        carregarSemana()
    }

    private fun carregarSemana() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    carregando = true,
                    mesAno = MES_ANO,
                    dias = SEMANA,
                    diaSelecionadoId = DIA_PADRAO,
                )
            }
            val registros = repository.registrosDoDia()
            registrosPorDia = mapOf(DIA_PADRAO to registros)
            _uiState.update { it.copy(carregando = false, registros = registros) }
        }
    }

    /** Seleciona um dia da semana e mostra os registros correspondentes. */
    fun selecionarDia(id: String) {
        _uiState.update {
            it.copy(diaSelecionadoId = id, registros = registrosPorDia[id].orEmpty())
        }
    }

    // TODO(data): a paginacao de mes/semana depende de datas reais (java.time);
    //  enquanto o mock usa String, as setas apenas ancoram a navegacao futura.
    fun mesAnterior() = Unit

    fun proximoMes() = Unit

    private companion object {
        const val MES_ANO = "Outubro de 2026"
        const val DIA_PADRAO = "2026-10-02"

        // Semana mockada espelhando o prototipo (Dom 30 .. Sab 06).
        val SEMANA =
            listOf(
                DiaCalendario(id = "2026-09-30", sigla = "Dom", numero = "30"),
                DiaCalendario(id = "2026-10-01", sigla = "Seg", numero = "01"),
                DiaCalendario(id = "2026-10-02", sigla = "Ter", numero = "02"),
                DiaCalendario(id = "2026-10-03", sigla = "Qua", numero = "03"),
                DiaCalendario(id = "2026-10-04", sigla = "Qui", numero = "04"),
                DiaCalendario(id = "2026-10-05", sigla = "Sex", numero = "05"),
                DiaCalendario(id = "2026-10-06", sigla = "Sab", numero = "06"),
            )
    }
}
