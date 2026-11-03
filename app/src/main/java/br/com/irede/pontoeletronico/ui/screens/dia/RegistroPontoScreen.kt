package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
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
 * Nesta etapa (junção) a data/hora são de exemplo e o tipo vive em estado
 * local; a hora atual real e a confirmação entram com o ViewModel no próximo
 * commit.
 */
@Composable
fun RegistroPontoScreen(
    onPontoRegistrado: () -> Unit,
    onRegistroFalhou: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var tipo by remember { mutableStateOf(TipoRegistro.ENTRADA) }
    RegistroPontoModal(
        data = DATA_PLACEHOLDER,
        hora = HORA_PLACEHOLDER,
        tipoSelecionado = tipo,
        onSelecionarTipo = { tipo = it },
        onConfirmar = onPontoRegistrado,
        modifier = modifier,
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
    onSelecionarTipo: (TipoRegistro) -> Unit,
    onConfirmar: () -> Unit,
    modifier: Modifier = Modifier,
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
