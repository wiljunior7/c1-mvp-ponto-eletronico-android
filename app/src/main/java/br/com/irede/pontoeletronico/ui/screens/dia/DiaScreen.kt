package br.com.irede.pontoeletronico.ui.screens.dia

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.ui.components.CalendarioSemana
import br.com.irede.pontoeletronico.ui.components.DiaCalendario
import br.com.irede.pontoeletronico.ui.components.ItemRegistro
import br.com.irede.pontoeletronico.ui.components.RegistroSkeleton
import br.com.irede.pontoeletronico.ui.components.RegistrosVazio
import br.com.irede.pontoeletronico.ui.components.SeletorMesAno
import br.com.irede.pontoeletronico.ui.components.semanaExemplo
import br.com.irede.pontoeletronico.ui.themes.AppTheme
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import br.com.irede.pontoeletronico.ui.components.TipoRegistro as TipoRegistroUi

/**
 * Tela Dia (Ponto Eletrônico): título, calendário da semana, lista dos
 * registros do dia (com estados de carregamento e vazio) e o FAB para
 * registrar ponto.
 *
 * Esta é a camada ligada ao [DiaViewModel]; o desenho fica em [DiaContent]
 * para manter a tela testável e previewável sem ViewModel.
 */
@Composable
fun DiaScreen(
    onRegistroPonto: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DiaViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    DiaContent(
        carregando = uiState.carregando,
        registros = uiState.registros,
        mesAno = uiState.mesAno,
        dias = uiState.dias,
        diaSelecionadoId = uiState.diaSelecionadoId,
        ano = uiState.ano,
        mes = uiState.mes,
        onDiaSelecionado = viewModel::selecionarDia,
        onSemanaAnterior = viewModel::semanaAnterior,
        onProximaSemana = viewModel::proximaSemana,
        onMesAnoSelecionado = viewModel::irParaMesAno,
        onRegistroPonto = onRegistroPonto,
        modifier = modifier,
    )
}

/**
 * Desenho da tela Dia, sem dependência de ViewModel: recebe tudo por
 * parâmetro para facilitar preview e testes.
 */
@Composable
fun DiaContent(
    carregando: Boolean,
    registros: List<RegistroPonto>,
    mesAno: String,
    dias: List<DiaCalendario>,
    diaSelecionadoId: String,
    ano: Int,
    mes: Int,
    onDiaSelecionado: (String) -> Unit,
    onSemanaAnterior: () -> Unit,
    onProximaSemana: () -> Unit,
    onMesAnoSelecionado: (ano: Int, mes: Int) -> Unit,
    onRegistroPonto: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var mostrarSeletorMesAno by rememberSaveable { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = AppTheme.spacing.md, vertical = AppTheme.spacing.md),
            verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
        ) {
            Text(
                text = "Ponto Eletrônico",
                style = AppTheme.typography.titulo1,
                color = AppTheme.colors.primary,
            )

            CalendarioSemana(
                mesAno = mesAno,
                dias = dias,
                diaSelecionadoId = diaSelecionadoId,
                onDiaSelecionado = onDiaSelecionado,
                onSemanaAnterior = onSemanaAnterior,
                onProximaSemana = onProximaSemana,
                onMesAnoClick = { mostrarSeletorMesAno = true },
            )

            if (mostrarSeletorMesAno) {
                SeletorMesAno(
                    anoInicial = ano,
                    mesInicial = mes,
                    onConfirmar = { anoEscolhido, mesEscolhido ->
                        mostrarSeletorMesAno = false
                        onMesAnoSelecionado(anoEscolhido, mesEscolhido)
                    },
                    onDismiss = { mostrarSeletorMesAno = false },
                )
            }

            when {
                carregando -> {
                    Column(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md)) {
                        repeat(QTD_SKELETONS) { RegistroSkeleton() }
                    }
                }

                registros.isEmpty() -> {
                    RegistrosVazio()
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
                    ) {
                        items(registros, key = { it.id }) { registro ->
                            ItemRegistro(
                                tipo =
                                    if (registro.tipo == TipoRegistro.ENTRADA) {
                                        TipoRegistroUi.ENTRADA
                                    } else {
                                        TipoRegistroUi.SAIDA
                                    },
                                horario = registro.dataHora.toLocalTime().format(HORA_FORMATTER),
                            )
                        }
                    }
                }
            }
        }

        // FAB de registrar ponto, sobreposto no canto inferior direito.
        FloatingActionButton(
            onClick = onRegistroPonto,
            containerColor = AppTheme.colors.primary,
            contentColor = AppTheme.colors.onPrimary,
            shape = AppTheme.shapes.large,
            modifier =
                Modifier
                    .align(Alignment.BottomEnd)
                    .padding(AppTheme.spacing.md),
        ) {
            Icon(imageVector = Icons.Filled.Add, contentDescription = "Registrar ponto")
        }
    }
}

private const val QTD_SKELETONS = 3
private const val MES_ANO_PLACEHOLDER = "Outubro de 2026"
private const val DIA_SELECIONADO_PLACEHOLDER = "2026-04-15"

// Formata a hora da batida (HH:mm) para exibicao a partir do dataHora do dominio.
private val HORA_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")

private val registrosExemplo =
    listOf(
        RegistroPonto(id = 1, tipo = TipoRegistro.ENTRADA, dataHora = LocalDateTime.of(2026, 4, 15, 8, 30)),
        RegistroPonto(id = 2, tipo = TipoRegistro.SAIDA, dataHora = LocalDateTime.of(2026, 4, 15, 12, 0)),
        RegistroPonto(id = 3, tipo = TipoRegistro.ENTRADA, dataHora = LocalDateTime.of(2026, 4, 15, 13, 30)),
        RegistroPonto(id = 4, tipo = TipoRegistro.SAIDA, dataHora = LocalDateTime.of(2026, 4, 15, 17, 30)),
    )

@Preview(showBackground = true, name = "Dia - com registros")
@Composable
private fun DiaContentPreview() {
    AppTheme {
        DiaContent(
            carregando = false,
            registros = registrosExemplo,
            mesAno = MES_ANO_PLACEHOLDER,
            dias = semanaExemplo,
            diaSelecionadoId = DIA_SELECIONADO_PLACEHOLDER,
            ano = 2026,
            mes = 4,
            onDiaSelecionado = {},
            onSemanaAnterior = {},
            onProximaSemana = {},
            onMesAnoSelecionado = { _, _ -> },
            onRegistroPonto = {},
        )
    }
}

@Preview(showBackground = true, name = "Dia - vazio")
@Composable
private fun DiaContentVazioPreview() {
    AppTheme {
        DiaContent(
            carregando = false,
            registros = emptyList(),
            mesAno = MES_ANO_PLACEHOLDER,
            dias = semanaExemplo,
            diaSelecionadoId = DIA_SELECIONADO_PLACEHOLDER,
            ano = 2026,
            mes = 4,
            onDiaSelecionado = {},
            onSemanaAnterior = {},
            onProximaSemana = {},
            onMesAnoSelecionado = { _, _ -> },
            onRegistroPonto = {},
        )
    }
}
