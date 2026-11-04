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
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

/**
 * Estado observavel da tela Dia (Ponto Eletronico): o mes exibido, os dias da
 * semana, o dia selecionado e os registros desse dia, alem do carregamento.
 */
data class DiaUiState(
    val carregando: Boolean = true,
    val mesAno: String = "",
    val ano: Int = 0,
    val mes: Int = 0,
    val dias: List<DiaCalendario> = emptyList(),
    val diaSelecionadoId: String = "",
    val registros: List<RegistroPonto> = emptyList(),
)

/**
 * ViewModel da tela Dia (MVVM). Monta a semana real (Dom..Sab) a partir do dia
 * selecionado via java.time, iniciando no dia atual, e busca os registros do
 * dia no repositorio. As setas navegam de semana em semana.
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

    private val hoje: LocalDate = LocalDate.now()
    private var diaSelecionado: LocalDate = hoje

    // Batidas do dia atual vindas do repositorio. Na fase de mock, so "hoje"
    // tem registros; os demais dias exercitam o estado vazio da tela. Troca
    // pela fonte real (keyed por data) no #39.
    private var registrosDeHoje: List<RegistroPonto> = emptyList()

    init {
        renderizar(carregando = true)
        carregarRegistros()
    }

    private fun carregarRegistros() {
        viewModelScope.launch {
            registrosDeHoje = repository.registrosDoDia()
            renderizar(carregando = false)
        }
    }

    /** Seleciona um dia da semana exibida e mostra os registros desse dia. */
    fun selecionarDia(id: String) {
        diaSelecionado = LocalDate.parse(id)
        renderizar(carregando = _uiState.value.carregando)
    }

    /** Recua uma semana, mantendo o mesmo dia da semana selecionado. */
    fun semanaAnterior() {
        diaSelecionado = diaSelecionado.minusWeeks(1)
        renderizar(carregando = _uiState.value.carregando)
    }

    /** Avanca uma semana, mantendo o mesmo dia da semana selecionado. */
    fun proximaSemana() {
        diaSelecionado = diaSelecionado.plusWeeks(1)
        renderizar(carregando = _uiState.value.carregando)
    }

    /**
     * Salta para um mes/ano escolhido no filtro. Se for o mes atual, mantem o
     * dia de hoje selecionado; senao, seleciona o dia 1 daquele mes.
     */
    fun irParaMesAno(
        ano: Int,
        mes: Int,
    ) {
        diaSelecionado =
            if (ano == hoje.year && mes == hoje.monthValue) {
                hoje
            } else {
                LocalDate.of(ano, mes, 1)
            }
        renderizar(carregando = _uiState.value.carregando)
    }

    private fun renderizar(carregando: Boolean) {
        val inicioSemana = diaSelecionado.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY))
        val dias =
            (0L until DIAS_NA_SEMANA).map { offset ->
                val data = inicioSemana.plusDays(offset)
                DiaCalendario(
                    id = data.toString(),
                    sigla = SIGLAS.getValue(data.dayOfWeek),
                    numero = "%02d".format(data.dayOfMonth),
                )
            }
        _uiState.update {
            it.copy(
                carregando = carregando,
                mesAno = "${MESES[diaSelecionado.monthValue - 1]} de ${diaSelecionado.year}",
                ano = diaSelecionado.year,
                mes = diaSelecionado.monthValue,
                dias = dias,
                diaSelecionadoId = diaSelecionado.toString(),
                registros = if (diaSelecionado == hoje) registrosDeHoje else emptyList(),
            )
        }
    }

    private companion object {
        const val DIAS_NA_SEMANA = 7L

        val SIGLAS =
            mapOf(
                DayOfWeek.SUNDAY to "Dom",
                DayOfWeek.MONDAY to "Seg",
                DayOfWeek.TUESDAY to "Ter",
                DayOfWeek.WEDNESDAY to "Qua",
                DayOfWeek.THURSDAY to "Qui",
                DayOfWeek.FRIDAY to "Sex",
                DayOfWeek.SATURDAY to "Sáb",
            )

        val MESES =
            listOf(
                "Janeiro",
                "Fevereiro",
                "Março",
                "Abril",
                "Maio",
                "Junho",
                "Julho",
                "Agosto",
                "Setembro",
                "Outubro",
                "Novembro",
                "Dezembro",
            )
    }
}
