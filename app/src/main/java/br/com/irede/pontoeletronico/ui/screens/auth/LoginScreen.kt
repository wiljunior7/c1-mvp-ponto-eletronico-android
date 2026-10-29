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
fun LoginScreen(
    onEntrar: () -> Unit,
    onCriarConta: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Login", modifier = modifier) {
        PrimaryButton(action = onEntrar, text = "Entrar", enable = !uiState.carregando)
        TextButtonComponent(action = onCriarConta, text = "Criar uma conta", enable = true)
    }
}
