package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun LoginScreen(
    onEntrar: () -> Unit,
    onCriarConta: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Login", modifier = modifier) {
        Button(onClick = onEntrar) { Text("Entrar") }
        TextButton(onClick = onCriarConta) { Text("Criar uma conta") }
    }
}
