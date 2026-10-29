package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen

@Composable
fun RegistroPontoScreen(
    onPontoRegistrado: () -> Unit,
    onRegistroFalhou: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    PlaceholderScreen(titulo = "Registro de Ponto", modifier = modifier) {
        Button(onClick = onPontoRegistrado) { Text("Registrar") }
        Button(onClick = onRegistroFalhou) { Text("Simular falha") }
        TextButton(onClick = onVoltar) { Text("Voltar") }
    }
}
