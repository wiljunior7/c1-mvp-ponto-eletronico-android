package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.ui.components.HistoricoRegistro
import br.com.irede.pontoeletronico.ui.components.StatusTag
import br.com.irede.pontoeletronico.ui.components.TipoStatus
import br.com.irede.pontoeletronico.ui.themes.AppTheme

@Composable
fun HistoricoScreen(
    onDetalhe: (RegistroDia) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HistoricoViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(AppTheme.spacing.md),
    ) {
        Text(text = "Histórico de Ponto", style = AppTheme.typography.titulo1)
        Spacer(modifier = Modifier.height(AppTheme.spacing.sm))
        Text(text = "Histórico com as batidas de ponto", style = AppTheme.typography.legenda)
        Spacer(modifier = Modifier.height(AppTheme.spacing.md))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        ) {
            items(uiState.dias, key = { it.data }) { dia ->
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
                ) {
                    HistoricoRegistro(
                        data = dia.data,
                        horario = if (dia.registros.isEmpty()) "Sem registro" else dia.totalTrabalhado,
                        modifier = Modifier.clickable { onDetalhe(dia) },
                    )
                    StatusTag(tipo = TipoStatus.JORNADA_COMPLETA)
                }
            }
        }
    }
}

@Preview
@Composable
fun HistoricoScreenPreview() {
    AppTheme {
        HistoricoScreen(onDetalhe = {})
    }
}
