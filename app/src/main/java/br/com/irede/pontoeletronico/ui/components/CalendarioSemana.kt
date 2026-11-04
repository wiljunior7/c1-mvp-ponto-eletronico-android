package br.com.irede.pontoeletronico.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.irede.pontoeletronico.ui.themes.AppTheme

/**
 * Um dia exibido no calendário da semana. [id] identifica o dia de forma
 * estável (para seleção); [sigla] é o dia da semana (Dom, Seg...) e [numero]
 * o dia do mês.
 */
data class DiaCalendario(
    val id: String,
    val sigla: String,
    val numero: String,
)

/**
 * Calendário da semana da tela Dia: cabeçalho com o mês/ano e setas de
 * navegação, seguido da faixa de sete dias ([CalendarioDiaItem]).
 *
 * Componente controlado: recebe os dias e o dia selecionado e delega a
 * navegação de mês e a seleção de dia via callbacks.
 */
@Composable
fun CalendarioSemana(
    mesAno: String,
    dias: List<DiaCalendario>,
    diaSelecionadoId: String,
    onDiaSelecionado: (String) -> Unit,
    onSemanaAnterior: () -> Unit,
    onProximaSemana: () -> Unit,
    onMesAnoClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.sm),
    ) {
        // Cabeçalho: mês/ano centralizado entre as setas de navegação.
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onSemanaAnterior) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Semana anterior",
                    tint = AppTheme.colors.onBackground,
                )
            }
            Text(
                text = mesAno,
                style = AppTheme.typography.titulo3,
                color = AppTheme.colors.onBackground,
                modifier = Modifier.clickable(onClick = onMesAnoClick),
            )
            IconButton(onClick = onProximaSemana) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Próxima semana",
                    tint = AppTheme.colors.onBackground,
                )
            }
        }

        // Faixa dos sete dias da semana.
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            dias.forEach { dia ->
                CalendarioDiaItem(
                    diaSemana = dia.sigla,
                    diaMes = dia.numero,
                    selecionado = dia.id == diaSelecionadoId,
                    onClick = { onDiaSelecionado(dia.id) },
                )
            }
        }
    }
}

/** Semana de exemplo para previews e para o estado inicial da tela. */
internal val semanaExemplo =
    listOf(
        DiaCalendario(id = "2026-04-13", sigla = "Dom", numero = "30"),
        DiaCalendario(id = "2026-04-14", sigla = "Seg", numero = "01"),
        DiaCalendario(id = "2026-04-15", sigla = "Ter", numero = "02"),
        DiaCalendario(id = "2026-04-16", sigla = "Qua", numero = "03"),
        DiaCalendario(id = "2026-04-17", sigla = "Qui", numero = "04"),
        DiaCalendario(id = "2026-04-18", sigla = "Sex", numero = "05"),
        DiaCalendario(id = "2026-04-19", sigla = "Sab", numero = "06"),
    )

@Preview(showBackground = true)
@Composable
private fun CalendarioSemanaPreview() {
    AppTheme {
        CalendarioSemana(
            mesAno = "Outubro de 2026",
            dias = semanaExemplo,
            diaSelecionadoId = "2026-04-15",
            onDiaSelecionado = {},
            onSemanaAnterior = {},
            onProximaSemana = {},
            onMesAnoClick = {},
            modifier = Modifier.padding(AppTheme.spacing.md),
        )
    }
}
