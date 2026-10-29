package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun HistoricoScreen(
    onDetalhe: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HistoricoViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Histórico de Ponto", modifier = modifier) {
        Button(onClick = onDetalhe, enabled = !uiState.carregando) { Text("Ver detalhes") }
    }
}
