package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun CadastroSucessoScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Conta criada com sucesso!", modifier = modifier) {
        Button(onClick = onConcluir) { Text("Continuar") }
    }
}
