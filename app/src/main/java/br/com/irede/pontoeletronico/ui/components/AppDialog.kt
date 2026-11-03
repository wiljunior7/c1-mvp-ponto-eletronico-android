package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
    titulo: String,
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
            Text(
                text = titulo,
                style = AppTheme.typography.titulo2,
                color = AppTheme.colors.primary,
                textAlign = TextAlign.Center,
            )
            conteudo?.invoke(this)
            acoes?.invoke(this)
        }
    }
}

@Preview(showBackground = true, name = "AppDialog base")
@Composable
private fun AppDialogPreview() {
    AppTheme {
        AppDialog(
            titulo = "Título do diálogo",
            modifier = Modifier.padding(AppTheme.spacing.lg),
            conteudo = {
                Text(
                    text = "Conteúdo de exemplo do diálogo.",
                    style = AppTheme.typography.texto,
                    color = AppTheme.colors.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            },
            acoes = {
                PrimaryButton(action = {}, text = "Ação", enable = true)
            },
        )
    }
}
