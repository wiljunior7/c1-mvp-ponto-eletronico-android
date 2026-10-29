package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun DiaScreen(
    onRegistroPonto: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Ponto Eletrônico", modifier = modifier) {
        Button(onClick = onRegistroPonto) { Text("Registrar ponto") }
    }
}
