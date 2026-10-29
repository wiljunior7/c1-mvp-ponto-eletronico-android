package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.ui.components.ItemRegistro
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.RegistroSkeleton
import br.com.irede.pontoeletronico.ui.screens.PlaceholderScreen
import br.com.irede.pontoeletronico.ui.components.TipoRegistro as TipoRegistroUi

@Composable
fun DiaScreen(
    onRegistroPonto: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DiaViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    PlaceholderScreen(titulo = "Ponto Eletrônico", modifier = modifier) {
        if (uiState.carregando) {
            // Estado de carregamento: skeletons no formato dos registros.
            repeat(QTD_SKELETONS) { RegistroSkeleton() }
        } else {
            PrimaryButton(action = onRegistroPonto, text = "Registrar ponto", enable = true)
            uiState.registros.forEach { registro ->
                ItemRegistro(
                    tipo =
                        if (registro.tipo == TipoRegistro.ENTRADA) {
                            TipoRegistroUi.ENTRADA
                        } else {
                            TipoRegistroUi.SAIDA
                        },
                    horario = registro.horario,
                )
            }
        }
    }
}

private const val QTD_SKELETONS = 3
