package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun RegistroPontoScreen(
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Registro de Ponto", modifier = modifier) {
        TextButton(onClick = onVoltar) { Text("Voltar") }
    }
}
