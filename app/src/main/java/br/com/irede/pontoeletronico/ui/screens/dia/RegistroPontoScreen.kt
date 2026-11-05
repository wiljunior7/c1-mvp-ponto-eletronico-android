package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.ui.components.AppDialog
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.components.SeletorTipoRegistro
import br.com.irede.pontoeletronico.ui.components.TipoRegistro
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Modal de Registro de Ponto, apresentado como diálogo sobre a tela Dia (o
 * destino de navegação fornece a janela/scrim). Mostra a data, a hora atual e
 * o seletor Entrada/Saída, confirmando a batida no botão Registrar.
 *
 * A data e a hora atuais e o tipo selecionado vêm do [RegistroPontoViewModel].
 */
@Composable
fun RegistroPontoScreen(
    onPontoRegistrado: () -> Unit,
    onRegistroFalhou: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RegistroPontoViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    // VM reusado entre aberturas: recalcula hora/tipo sempre que o modal abre.
    LaunchedEffect(Unit) { viewModel.aoAbrir() }
    RegistroPontoModal(
        data = uiState.data,
        hora = uiState.hora,
        tipoSelecionado = uiState.tipoSelecionado,
        onConfirmar = { viewModel.registrar(aoSucesso = onPontoRegistrado, aoFalhar = onRegistroFalhou) },
        modifier = modifier,
        // O tipo e definido pela regra de alternancia (#40); seletor so exibe.
        seletorHabilitado = false,
    )
}

/**
 * Desenho do modal, sem dependência de ViewModel: recebe tudo por parâmetro
 * para facilitar preview e testes.
 */
@Composable
fun RegistroPontoModal(
    data: String,
    hora: String,
    tipoSelecionado: TipoRegistro,
    onConfirmar: () -> Unit,
    modifier: Modifier = Modifier,
    onSelecionarTipo: (TipoRegistro) -> Unit = {},
    seletorHabilitado: Boolean = true,
) {
    AppDialog(
        titulo = "Registro de Ponto",
        modifier = modifier.padding(horizontal = AppTheme.spacing.xl),
        conteudo = {
            Text(
                text = data,
                style = AppTheme.typography.legenda,
                color = AppTheme.colors.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Text(
                text = hora,
                style = AppTheme.typography.hora,
                color = AppTheme.colors.primary,
                textAlign = TextAlign.Center,
            )
            SeletorTipoRegistro(
                tipoSelecionado = tipoSelecionado,
                onSelecionar = onSelecionarTipo,
                modifier = Modifier.fillMaxWidth(),
                enabled = seletorHabilitado,
            )
        },
        acoes = { PrimaryButton(action = onConfirmar, text = "Registrar", enable = true) },
    )
}

private const val DATA_PLACEHOLDER = "Qua. 14 Abr. 2026"
private const val HORA_PLACEHOLDER = "08:30"

@Preview(showBackground = true)
@Composable
private fun RegistroPontoModalPreview() {
    AppTheme {
        var tipo by remember { mutableStateOf(TipoRegistro.ENTRADA) }
        RegistroPontoModal(
            data = DATA_PLACEHOLDER,
            hora = HORA_PLACEHOLDER,
            tipoSelecionado = tipo,
            onSelecionarTipo = { tipo = it },
            onConfirmar = {},
            modifier = Modifier.padding(AppTheme.spacing.md),
        )
    }
}
