package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun DiaScreen(
    onRegistroPonto: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DiaViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Ponto Eletrônico", modifier = modifier) {
        PrimaryButton(action = onRegistroPonto, text = "Registrar ponto", enable = !uiState.carregando)
    }
}
