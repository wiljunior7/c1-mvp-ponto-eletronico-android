package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.TextButtonComponent
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun CadastroScreen(
    onContaCriada: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CadastroViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Criar conta", modifier = modifier) {
        PrimaryButton(action = onContaCriada, text = "Criar conta", enable = !uiState.carregando)
        TextButtonComponent(action = onVoltar, text = "Voltar", enable = true)
    }
}
