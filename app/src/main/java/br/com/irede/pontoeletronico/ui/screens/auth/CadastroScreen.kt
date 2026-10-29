package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun CadastroScreen(
    onContaCriada: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Criar conta", modifier = modifier) {
        Button(onClick = onContaCriada) { Text("Criar conta") }
        TextButton(onClick = onVoltar) { Text("Voltar") }
    }
}
