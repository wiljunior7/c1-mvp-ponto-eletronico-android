package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import br.com.irede.pontoeletronico.ui.themes.AppTheme

private val MESES_CURTOS =
    listOf("Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez")

private const val COLUNAS = 3
private const val LINHAS = 4

/**
 * Diálogo de filtro de mês/ano do calendário: um seletor de ano (setas) e uma
 * grade com os doze meses. Confirmar dispara [onConfirmar] com o ano e o mês
 * (1..12) escolhidos. Lê apenas de [AppTheme] e reusa o cartão [AppDialog].
 */
@Composable
fun SeletorMesAno(
    anoInicial: Int,
    mesInicial: Int,
    onConfirmar: (ano: Int, mes: Int) -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        var ano by remember { mutableIntStateOf(anoInicial) }
        var mes by remember { mutableIntStateOf(mesInicial) }

        AppDialog(
            titulo = "Selecionar mês",
            modifier = modifier.padding(horizontal = AppTheme.spacing.xl),
            conteudo = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(onClick = { ano-- }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Ano anterior",
                            tint = AppTheme.colors.onBackground,
                        )
                    }
                    Text(
                        text = ano.toString(),
                        style = AppTheme.typography.titulo3,
                        color = AppTheme.colors.onBackground,
                    )
                    IconButton(onClick = { ano++ }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Próximo ano",
                            tint = AppTheme.colors.onBackground,
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm)) {
                    repeat(LINHAS) { linha ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
                        ) {
                            repeat(COLUNAS) { coluna ->
                                val indice = linha * COLUNAS + coluna
                                MesChip(
                                    texto = MESES_CURTOS[indice],
                                    selecionado = mes == indice + 1,
                                    onClick = { mes = indice + 1 },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            },
            acoes = { PrimaryButton(action = { onConfirmar(ano, mes) }, text = "Ver", enable = true) },
        )
    }
}

@Composable
private fun RowScope.MesChip(
    texto: String,
    selecionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val corFundo =
        if (selecionado) {
            AppTheme.colors.secondary.copy(alpha = 0.25f)
        } else {
            AppTheme.colors.surfaceVariant
        }
    val corTexto = if (selecionado) AppTheme.colors.primary else AppTheme.colors.onSurface

    Surface(
        modifier = modifier.selectable(selected = selecionado, onClick = onClick),
        shape = AppTheme.shapes.medium,
        color = corFundo,
    ) {
        Text(
            text = texto,
            style = AppTheme.typography.titulo3,
            color = corTexto,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = AppTheme.spacing.sm),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SeletorMesAnoPreview() {
    AppTheme {
        SeletorMesAno(
            anoInicial = 2026,
            mesInicial = 10,
            onConfirmar = { _, _ -> },
            onDismiss = {},
        )
    }
}
