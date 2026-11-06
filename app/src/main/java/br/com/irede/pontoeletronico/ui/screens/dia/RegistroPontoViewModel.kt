package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryFake
import br.com.irede.pontoeletronico.domain.usecase.RegistrarPontoUseCase
import br.com.irede.pontoeletronico.domain.usecase.ResultadoRegistro
import br.com.irede.pontoeletronico.ui.components.TipoRegistro
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import br.com.irede.pontoeletronico.domain.model.TipoRegistro as TipoRegistroDominio

/**
 * Estado observavel do modal de Registro de Ponto: a data e a hora atuais
 * (capturadas ao abrir) e o tipo de batida (Entrada/Saida) ja definido pela
 * regra de alternancia (#40) - exibido travado, o usuario nao escolhe.
 */
data class RegistroPontoUiState(
    val data: String = "",
    val hora: String = "",
    val tipoSelecionado: TipoRegistro = TipoRegistro.ENTRADA,
)

/**
 * ViewModel do modal de Registro de Ponto (MVVM). Captura a hora ao abrir,
 * exibe o tipo que a regra vai aplicar (alternancia) e, ao confirmar, grava via
 * [RegistrarPontoUseCase], sinalizando sucesso ou falha.
 *
 * O construtor sem argumentos usa o fake (@Preview / viewModel() padrao); o
 * construtor com o use case recebe a fonte real via ServiceLocator/Factory.
 */
class RegistroPontoViewModel(
    private val registrarPonto: RegistrarPontoUseCase,
) : ViewModel() {
    constructor() : this(RegistrarPontoUseCase(RegistroPontoRepositoryFake()))

    private val _uiState = MutableStateFlow(RegistroPontoUiState())
    val uiState: StateFlow<RegistroPontoUiState> = _uiState.asStateFlow()

    init {
        aoAbrir()
    }

    /**
     * Recarrega data/hora atuais e recalcula o tipo pela regra de alternancia.
     * O VM fica preso ao NavBackStackEntry e e reusado entre aberturas do modal,
     * entao a tela chama isto a cada abertura (senao o tipo ficaria congelado).
     */
    fun aoAbrir() {
        val agora = Date()
        _uiState.update {
            it.copy(data = formatar(FORMATO_DATA, agora), hora = formatar(FORMATO_HORA, agora))
        }
        // Tipo automatico (alternancia a partir da ultima batida), so para exibir.
        viewModelScope.launch {
            _uiState.update { it.copy(tipoSelecionado = registrarPonto.tipoSugerido().paraUi()) }
        }
    }

    /** Aplica a regra e grava; sinaliza sucesso ou falha para a navegacao do modal. */
    fun registrar(
        aoSucesso: () -> Unit,
        aoFalhar: () -> Unit,
    ) {
        viewModelScope.launch {
            when (registrarPonto()) {
                is ResultadoRegistro.Sucesso -> aoSucesso()
                is ResultadoRegistro.Falha -> aoFalhar()
            }
        }
    }

    private fun formatar(
        padrao: String,
        data: Date,
    ): String {
        val texto = SimpleDateFormat(padrao, LOCALE).format(data)
        return texto.replaceFirstChar { it.uppercase(LOCALE) }
    }

    private fun TipoRegistroDominio.paraUi(): TipoRegistro =
        if (this == TipoRegistroDominio.ENTRADA) TipoRegistro.ENTRADA else TipoRegistro.SAIDA

    private companion object {
        val LOCALE = Locale.forLanguageTag("pt-BR")
        const val FORMATO_DATA = "EEE dd MMM yyyy"
        const val FORMATO_HORA = "HH:mm"
    }
}
