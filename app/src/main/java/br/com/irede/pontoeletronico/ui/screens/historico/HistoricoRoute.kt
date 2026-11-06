package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.di.AppViewModelProvider
import java.time.LocalDate

/**
 * Liga a aba Historico ao Detalhe do Registro (#34): tocar num dia abre o
 * detalhe; Voltar (botao ou sistema) retorna a lista. Contestar abre o modal
 * de contestacao em analise (#32) sobre o detalhe.
 */
@Composable
fun HistoricoRoute(modifier: Modifier = Modifier) {
    val viewModel: HistoricoViewModel = viewModel(factory = AppViewModelProvider.Factory)
    val uiState by viewModel.uiState.collectAsState()
    // So a data e salva (sobrevive a rotacao); o dia vem ao vivo do ViewModel.
    var dataDetalhe by rememberSaveable { mutableStateOf<LocalDate?>(null) }
    var contestacaoAberta by rememberSaveable { mutableStateOf(false) }
    val dia = uiState.dias.firstOrNull { it.data == dataDetalhe }

    if (dia == null) {
        HistoricoScreen(onDetalhe = { dataDetalhe = it.data }, modifier = modifier, viewModel = viewModel)
    } else {
        BackHandler { dataDetalhe = null }
        HistoricoDetalheScreen(
            onContestar = { contestacaoAberta = true },
            onVoltar = { dataDetalhe = null },
            modifier = modifier,
            dia = dia,
        )
        if (contestacaoAberta) {
            ContestacaoAnaliseScreen(onConcluir = { contestacaoAberta = false })
        }
    }
}
