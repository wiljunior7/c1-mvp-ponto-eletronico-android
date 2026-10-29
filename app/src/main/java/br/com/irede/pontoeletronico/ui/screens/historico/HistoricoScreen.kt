package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun HistoricoScreen(
    onDetalhe: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Histórico de Ponto", modifier = modifier) {
        Button(onClick = onDetalhe) { Text("Ver detalhes") }
    }
}
