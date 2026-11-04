package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.lifecycle.ViewModel
import br.com.irede.pontoeletronico.ui.components.TipoRegistro
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Estado observavel do modal de Registro de Ponto: a data e a hora atuais
 * (capturadas ao abrir) e o tipo de batida escolhido (Entrada/Saida).
 */
data class RegistroPontoUiState(
    val data: String = "",
    val hora: String = "",
    val tipoSelecionado: TipoRegistro = TipoRegistro.ENTRADA,
)

/**
 * ViewModel do modal de Registro de Ponto (MVVM). Captura a hora atual ao
 * abrir e mantem o tipo selecionado.
 *
 * Obs: data/hora formatadas de Date nesta fase de mock. A regra de ponto
 * (entrada/saida valida) e o sucesso/falha reais entram com D4 (#40).
 */
class RegistroPontoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RegistroPontoUiState())
    val uiState: StateFlow<RegistroPontoUiState> = _uiState.asStateFlow()

    init {
        val agora = Date()
        _uiState.update {
            it.copy(data = formatar(FORMATO_DATA, agora), hora = formatar(FORMATO_HORA, agora))
        }
    }

    /** Alterna entre Entrada e Saida. */
    fun selecionarTipo(tipo: TipoRegistro) {
        _uiState.update { it.copy(tipoSelecionado = tipo) }
    }

    private fun formatar(
        padrao: String,
        data: Date,
    ): String {
        val texto = SimpleDateFormat(padrao, LOCALE).format(data)
        return texto.replaceFirstChar { it.uppercase(LOCALE) }
    }

    private companion object {
        val LOCALE = Locale.forLanguageTag("pt-BR")
        const val FORMATO_DATA = "EEE dd MMM yyyy"
        const val FORMATO_HORA = "HH:mm"
    }
}
