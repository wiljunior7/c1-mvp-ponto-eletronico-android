package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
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
        Button(onClick = onEntrar, enabled = !uiState.carregando) { Text("Entrar") }
        TextButton(onClick = onCriarConta) { Text("Criar uma conta") }
    }
}
