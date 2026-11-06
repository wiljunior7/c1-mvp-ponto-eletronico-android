package br.com.irede.pontoeletronico.ui.screens.historico

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.CallMade
import androidx.compose.material.icons.filled.CallReceived
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.irede.pontoeletronico.R
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.ui.components.PrimaryButton
import br.com.irede.pontoeletronico.ui.themes.AppTheme
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun HistoricoDetalheScreen(
    onContestar: () -> Unit,
    onVoltar: () -> Unit,
    modifier: Modifier = Modifier,
    dia: RegistroDia,
    @DrawableRes iconRes: Int = R.drawable.ic_clock_4421068,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(AppTheme.spacing.md),
        verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                contentDescription = "Voltar",
                tint = AppTheme.colors.primary,
                modifier = Modifier.size(28.dp).align(Alignment.CenterStart).clickable(onClick = onVoltar),
            )

            Text(text = "Detalhes do Registro", style = AppTheme.typography.texto)
        }

        Spacer(modifier = Modifier.height(AppTheme.spacing.xl))

        Column(modifier = Modifier.background(AppTheme.colors.surface, shape = AppTheme.shapes.large).padding(AppTheme.spacing.md)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column {
                    Text(text = dia.data.formatarData(), style = AppTheme.typography.titulo3)
                    Text(text = dia.totalTrabalhado.formatarTotal(), style = AppTheme.typography.hora)
                }
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = "Ícone de relógio",
                    modifier = Modifier.size(52.dp),
                )
            }

            // linha lilás conectando as setas.
            Box {
                Box(
                    modifier =
                        Modifier
                            .matchParentSize()
                            .padding(vertical = 52.dp / 2),
                ) {
                    Box(
                        modifier =
                            Modifier
                                .width(52.dp)
                                .fillMaxHeight(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Box(
                            Modifier
                                .fillMaxHeight()
                                .width(3.dp)
                                .background(AppTheme.colors.primary.copy(alpha = 0.3f)),
                        )
                    }
                }

                LazyColumn(verticalArrangement = Arrangement.spacedBy(AppTheme.spacing.md)) {
                    items(dia.registros, key = { it.id }) { registro ->
                        RegistroCard(registro = registro)
                    }
                }
            }

            Spacer(modifier = Modifier.height(AppTheme.spacing.lg))
            PrimaryButton(onContestar, "Contestar ponto", true)
        }
    }
}

@Composable
fun RegistroCard(registro: RegistroPonto) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(AppTheme.spacing.xs),
    ) {
        Box(
            modifier =
                Modifier
                    .size(52.dp)
                    .background(AppTheme.colors.background, CircleShape)
                    .border(2.dp, AppTheme.colors.primary, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = if (registro.tipo == TipoRegistro.ENTRADA) Icons.Default.CallMade else Icons.Default.CallReceived,
                contentDescription = "Icone de seta",
                tint = if (registro.tipo == TipoRegistro.ENTRADA) AppTheme.colors.success else AppTheme.colors.error,
                modifier = Modifier.size(36.dp),
            )
        }

        Column {
            Text(
                text = if (registro.tipo == TipoRegistro.ENTRADA) "Entrada" else "Saída",
                style = AppTheme.typography.legenda,
                color = AppTheme.colors.primary,
            )
            Text(text = registro.dataHora.format(HORA_FORMATTER), style = AppTheme.typography.titulo2)
        }
    }
}

private val diaPreview =
    RegistroDia(
        data = LocalDate.of(2026, 4, 14),
        totalTrabalhado = Duration.ofHours(7).plusMinutes(30),
        registros =
            listOf(
                RegistroPonto(id = 1, tipo = TipoRegistro.ENTRADA, dataHora = LocalDateTime.of(2026, 4, 14, 8, 30)),
                RegistroPonto(id = 2, tipo = TipoRegistro.SAIDA, dataHora = LocalDateTime.of(2026, 4, 14, 12, 0)),
                RegistroPonto(id = 3, tipo = TipoRegistro.ENTRADA, dataHora = LocalDateTime.of(2026, 4, 14, 13, 30)),
                RegistroPonto(id = 4, tipo = TipoRegistro.SAIDA, dataHora = LocalDateTime.of(2026, 4, 14, 17, 30)),
            ),
    )

@Preview
@Composable
fun HistoricoDetalheScreenPreview() {
    AppTheme {
        HistoricoDetalheScreen({}, {}, dia = diaPreview)
    }
}

private val HORA_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
