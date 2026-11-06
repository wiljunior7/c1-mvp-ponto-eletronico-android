package br.com.irede.pontoeletronico.ui.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Catálogo do Design System exibindo cores do tema, tipografia e tokens de forma.
 */
@Composable
fun DesignSystemCatalog() {
    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(48.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(text = "Cores", style = AppTheme.typography.titulo1)
            Text(
                style = AppTheme.typography.texto,
                text = "Paleta primitiva e tokens semânticos consolidados a partir dos preenchimentos e contornos recorrentes.",
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.primary).border(1.dp, Color.Black)) {}
                Text(text = "Primary color ")
                Text(text = String.format("#%08X", AppTheme.colors.primary.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.onPrimary).border(1.dp, Color.Black)) {}
                Text(text = "onPrimary color ")
                Text(text = String.format("#%08X", AppTheme.colors.onPrimary.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.background).border(1.dp, Color.Black)) {}
                Text(text = "background color ")
                Text(text = String.format("#%08X", AppTheme.colors.background.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.onBackground).border(1.dp, Color.Black)) {}
                Text(text = "onBackground color ")
                Text(text = String.format("#%08X", AppTheme.colors.onBackground.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.surface).border(1.dp, Color.Black)) {}
                Text(text = "surface color ")
                Text(text = String.format("#%08X", AppTheme.colors.surface.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.onSurface).border(1.dp, Color.Black)) {}
                Text(text = "onSurface color ")
                Text(text = String.format("#%08X", AppTheme.colors.onSurface.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.error).border(1.dp, Color.Black)) {}
                Text(text = "error color ")
                Text(text = String.format("#%08X", AppTheme.colors.error.toArgb()))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(modifier = Modifier.size(30.dp).background(AppTheme.colors.onError).border(1.dp, Color.Black)) {}
                Text(text = "onError color ")
                Text(text = String.format("#%08X", AppTheme.colors.onError.toArgb()))
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(text = "Tipografia", style = AppTheme.typography.titulo1)
            Text(
                style = AppTheme.typography.texto,
                text = "Escala Roboto organizada por função, preservando os pesos e tamanhos dominantes das telas.",
            )
            Row { Text(text = "Titulo 1 - Capacita Brasil.", style = AppTheme.typography.titulo1) }
            Row { Text(text = "Titulo 2 - Capacita Brasil Ponto Eletrônico.", style = AppTheme.typography.titulo2) }
            Row { Text(text = "Corpo - Capacita Brasil Ponto Eletrônico Desevolvimento Android.", style = AppTheme.typography.texto) }
            Row { Text(text = "BOTÃO - ENTRAR", style = AppTheme.typography.botao) }
            Row {
                Text(
                    text = "Legenda - Capacita Brasil Ponto Eletrônico Desevolvimento Android MVP 5.",
                    style = AppTheme.typography.legenda,
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(text = "Forma e contorno", style = AppTheme.typography.titulo1)
            Text(
                text = "Raios e espessuras recorrentes em campos, cartões, botões, modais e estados ativos.",
                style = AppTheme.typography.texto,
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier =
                        Modifier
                            .size(30.dp)
                            .clip(AppTheme.shapes.small)
                            .background(AppTheme.colors.primary),
                )
                Text(text = "small")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier =
                        Modifier
                            .size(30.dp)
                            .clip(AppTheme.shapes.medium)
                            .background(AppTheme.colors.primary),
                )
                Text(text = "medium")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier =
                        Modifier
                            .size(30.dp)
                            .clip(AppTheme.shapes.large)
                            .background(AppTheme.colors.primary),
                )
                Text(text = "large")
            }
        }
        Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            Text(text = "Espaçamento", style = AppTheme.typography.titulo1)
            Text(
                text = "Escala consolidada para gaps, paddings e ritmo entre elementos. Base principal de 4 px.",
                style = AppTheme.typography.texto,
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/2")
                Text(text = "2px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing2).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/4")
                Text(text = "4px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing4).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/8")
                Text(text = "8px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing8).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/12")
                Text(text = "12px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing12).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/16")
                Text(text = "16px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing16).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/20")
                Text(text = "20px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing20).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/24")
                Text(text = "24px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing24).background(AppTheme.colors.primary)) {}
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "spacing/32")
                Text(text = "32px")
                Box(modifier = Modifier.height(10.dp).width(AppTheme.spacing.spacing32).background(AppTheme.colors.primary)) {}
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DesignSystemCatalogPreview() {
    AppTheme {
        DesignSystemCatalog()
    }
}
