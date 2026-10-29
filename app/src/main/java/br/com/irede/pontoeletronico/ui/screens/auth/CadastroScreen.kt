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
fun CadastroScreen(
    onContaCriada: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CadastroViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Criar conta", modifier = modifier) {
        Button(onClick = onContaCriada, enabled = !uiState.carregando) { Text("Criar conta") }
        TextButton(onClick = onVoltar) { Text("Voltar") }
    }
}
