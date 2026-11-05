package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryFake
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import br.com.irede.pontoeletronico.ui.components.DiaCalendario
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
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
 * selecionado via java.time, iniciando no dia atual, e observa os registros do
 * dia no repositorio (fonte reativa): ao trocar de dia/semana a lista se
 * atualiza sozinha. As setas navegam de semana em semana.
 *
 * O construtor sem argumentos usa o fake e serve ao viewModel() do Compose nos
 * @Preview; o construtor com o repositorio recebe a fonte real via injecao
 * (ServiceLocator/Factory) e serve aos testes.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class DiaViewModel(
    private val repository: RegistroPontoRepository,
) : ViewModel() {
    constructor() : this(RegistroPontoRepositoryFake())

    private val hoje: LocalDate = LocalDate.now()
    private val diaSelecionado = MutableStateFlow(hoje)

    private val _uiState = MutableStateFlow(DiaUiState())
    val uiState: StateFlow<DiaUiState> = _uiState.asStateFlow()

    init {
        // O calendario reage ao dia selecionado.
        viewModelScope.launch {
            diaSelecionado.collect { dia -> renderizarCalendario(dia) }
        }
        // Os registros do dia selecionado vem do repositorio (reativo).
        viewModelScope.launch {
            diaSelecionado
                .flatMapLatest { dia -> repository.observarDia(dia) }
                .collect { registros ->
                    _uiState.update { it.copy(carregando = false, registros = registros) }
                }
        }
    }

    /** Seleciona um dia da semana exibida e mostra os registros desse dia. */
    fun selecionarDia(id: String) {
        diaSelecionado.value = LocalDate.parse(id)
    }

    /** Recua uma semana, mantendo o mesmo dia da semana selecionado. */
    fun semanaAnterior() {
        diaSelecionado.value = diaSelecionado.value.minusWeeks(1)
    }

    /** Avanca uma semana, mantendo o mesmo dia da semana selecionado. */
    fun proximaSemana() {
        diaSelecionado.value = diaSelecionado.value.plusWeeks(1)
    }

    /**
     * Salta para um mes/ano escolhido no filtro. Se for o mes atual, mantem o
     * dia de hoje selecionado; senao, seleciona o dia 1 daquele mes.
     */
    fun irParaMesAno(
        ano: Int,
        mes: Int,
    ) {
        diaSelecionado.value =
            if (ano == hoje.year && mes == hoje.monthValue) {
                hoje
            } else {
                LocalDate.of(ano, mes, 1)
            }
    }

    private fun renderizarCalendario(dia: LocalDate) {
        val inicioSemana = dia.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY))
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
                mesAno = "${MESES[dia.monthValue - 1]} de ${dia.year}",
                ano = dia.year,
                mes = dia.monthValue,
                dias = dias,
                diaSelecionadoId = dia.toString(),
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
