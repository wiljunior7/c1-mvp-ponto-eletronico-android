package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Base reutilizável de diálogo (a "carta" do modal): surface arredondada com
 * um ícone opcional, título, um bloco de conteúdo e um bloco de ações, todos
 * centralizados. Lê apenas de [AppTheme].
 *
 * Este componente é só o cartão: a janela/scrim é fornecida por quem o usa —
 * pelas variantes ([AppDialogSucesso], [AppDialogErro]) via `Dialog`, ou pela
 * navegação (destino `dialog`) no modal de registro. Assim o mesmo visual
 * serve tanto a diálogos abertos por estado quanto a modais de rota.
 */
@Composable
fun AppDialog(
    titulo: String?,
    modifier: Modifier = Modifier,
    icone: ImageVector? = null,
    corIcone: Color = AppTheme.colors.primary,
    conteudo: (@Composable ColumnScope.() -> Unit)? = null,
    acoes: (@Composable ColumnScope.() -> Unit)? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = AppTheme.shapes.large,
        color = AppTheme.colors.surface,
        contentColor = AppTheme.colors.onSurface,
    ) {
        Column(
            modifier = Modifier.padding(AppTheme.spacing.lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        ) {
            if (icone != null) {
                Icon(
                    imageVector = icone,
                    contentDescription = null,
                    tint = corIcone,
                    modifier = Modifier.size(48.dp),
                )
            }
            if (titulo != null) {
                Text(
                    text = titulo,
                    style = AppTheme.typography.titulo2,
                    color = AppTheme.colors.primary,
                    textAlign = TextAlign.Center,
                )
            }
            conteudo?.invoke(this)
            acoes?.invoke(this)
        }
    }
}

/**
 * Variante de sucesso: diálogo com ícone de confirmação e título. Usado no
 * feedback de ponto registrado e na contestação em análise. [onConcluir] é
 * disparado ao fechar ou, se houver [textoAcao], pelo botão de ação.
 */
@Composable
fun AppDialogSucesso(
    onConcluir: () -> Unit,
    modifier: Modifier = Modifier,
    titulo: String = "Ponto registrado",
    descricao: String? = null,
    textoAcao: String? = null,
) {
    Dialog(
        onDismissRequest = onConcluir,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        AppDialog(
            titulo = titulo,
            modifier = modifier.padding(horizontal = AppTheme.spacing.xl),
            icone = Icons.Filled.CheckCircle,
            corIcone = AppTheme.colors.success,
            conteudo = descricao?.let { texto -> { DialogDescricao(texto) } },
            acoes = textoAcao?.let { texto -> { SecundaryButton(action = onConcluir, text = texto, enable = true) } },
        )
    }
}

/**
 * Variante de erro: diálogo com ícone de falha, título opcional, descrição e
 * uma ação de confirmação (ex.: "OK"). Usado quando o registro ou o login falham.
 */
@Composable
fun AppDialogErro(
    onConfirmar: () -> Unit,
    descricao: String,
    modifier: Modifier = Modifier,
    titulo: String? = "Registro falhou",
    textoAcao: String = "OK",
) {
    Dialog(
        onDismissRequest = onConfirmar,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        AppDialog(
            titulo = titulo,
            modifier = modifier.padding(horizontal = AppTheme.spacing.xl),
            icone = Icons.Filled.Cancel,
            corIcone = AppTheme.colors.error,
            conteudo = { DialogDescricao(descricao) },
            acoes = { SecundaryButton(action = onConfirmar, text = textoAcao, enable = true) },
        )
    }
}

/** Texto de apoio padrão (descrição) usado dentro dos diálogos. */
@Composable
private fun DialogDescricao(texto: String) {
    Text(
        text = texto,
        style = AppTheme.typography.legenda,
        color = AppTheme.colors.onSurfaceVariant,
        textAlign = TextAlign.Center,
    )
}

@Preview(showBackground = true, name = "Diálogo - registro")
@Composable
private fun AppDialogRegistroPreview() {
    AppTheme {
        AppDialog(
            titulo = "Registro de Ponto",
            modifier = Modifier.padding(AppTheme.spacing.lg),
            conteudo = {
                Text(
                    text = "Qua. 14 Abr. 2026",
                    style = AppTheme.typography.legenda,
                    color = AppTheme.colors.onSurfaceVariant,
                )
                Text(
                    text = "08:30",
                    style = AppTheme.typography.hora,
                    color = AppTheme.colors.primary,
                )
            },
            acoes = { PrimaryButton(action = {}, text = "Registrar", enable = true) },
        )
    }
}

@Preview(showBackground = true, name = "Diálogo - sucesso")
@Composable
private fun AppDialogSucessoPreview() {
    AppTheme {
        AppDialog(
            titulo = "Ponto registrado",
            modifier = Modifier.padding(AppTheme.spacing.lg),
            icone = Icons.Filled.CheckCircle,
            corIcone = AppTheme.colors.success,
        )
    }
}

@Preview(showBackground = true, name = "Diálogo - erro")
@Composable
private fun AppDialogErroPreview() {
    AppTheme {
        AppDialog(
            titulo = "Registro falhou",
            modifier = Modifier.padding(AppTheme.spacing.lg),
            icone = Icons.Filled.Cancel,
            corIcone = AppTheme.colors.error,
            conteudo = { DialogDescricao("Entre em contato com a empresa para mais detalhes.") },
            acoes = { SecundaryButton(action = {}, text = "OK", enable = true) },
        )
    }
}
