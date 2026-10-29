package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun HistoricoDetalheScreen(
    onContestar: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Detalhes do Registro", modifier = modifier) {
        Button(onClick = onContestar) { Text("Contestar") }
        TextButton(onClick = onVoltar) { Text("Voltar") }
    }
}
