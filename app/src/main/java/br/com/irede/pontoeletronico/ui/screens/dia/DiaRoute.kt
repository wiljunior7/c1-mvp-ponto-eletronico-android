package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.di.AppViewModelProvider

/**
 * Etapas do fluxo de registro de ponto sobre a tela Dia.
 */
private enum class EtapaRegistro { NENHUMA, FORMULARIO, SUCESSO, FALHA }

/**
 * Liga a tela Dia ao fluxo do modal de Registro de Ponto: o FAB abre o modal e
 * confirmar mostra o feedback de sucesso. Enquanto a regra de ponto (#40) nao
 * existe, o caminho de falha fica ligado mas ainda nao e disparado.
 */
@Composable
fun DiaRoute(modifier: Modifier = Modifier) {
    var etapa by rememberSaveable { mutableStateOf(EtapaRegistro.NENHUMA) }

    DiaScreen(
        onRegistroPonto = { etapa = EtapaRegistro.FORMULARIO },
        modifier = modifier,
        viewModel = viewModel(factory = AppViewModelProvider.Factory),
    )

    when (etapa) {
        EtapaRegistro.NENHUMA -> {
            Unit
        }

        EtapaRegistro.FORMULARIO -> {
            // O AppDialog do modal e so o cartao; a janela/scrim centralizada vem
            // daqui (Dialog), como nas variantes de sucesso/erro.
            Dialog(
                onDismissRequest = { etapa = EtapaRegistro.NENHUMA },
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                RegistroPontoScreen(
                    onPontoRegistrado = { etapa = EtapaRegistro.SUCESSO },
                    onRegistroFalhou = { etapa = EtapaRegistro.FALHA },
                    onVoltar = { etapa = EtapaRegistro.NENHUMA },
                    viewModel = viewModel(factory = AppViewModelProvider.Factory),
                )
            }
        }

        EtapaRegistro.SUCESSO -> {
            PontoRegistradoScreen(onConcluir = { etapa = EtapaRegistro.NENHUMA })
        }

        EtapaRegistro.FALHA -> {
            RegistroFalhouScreen(onConcluir = { etapa = EtapaRegistro.NENHUMA })
        }
    }
}
