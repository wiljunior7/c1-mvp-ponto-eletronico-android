package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun PontoRegistradoScreen(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Ponto Registrado", modifier = modifier) {
        Button(onClick = onConcluir) { Text("Concluir") }
    }
}
