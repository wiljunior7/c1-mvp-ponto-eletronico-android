package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

/**
 * Implementacao FAKE do repositorio: devolve dados mockados de forma reativa.
 * Continua servindo aos @Preview e ao viewModel() padrao das telas; a fonte
 * real do app e a [RegistroPontoRepositoryRoom].
 */
class RegistroPontoRepositoryFake : RegistroPontoRepository {
    override fun observarHistorico(): Flow<List<RegistroDia>> =
        flowOf(
            listOf(
                diaMock(LocalDate.of(2026, 4, 14), Duration.ofHours(8).plusMinutes(5)),
                diaMock(LocalDate.of(2026, 4, 15), Duration.ofHours(7).plusMinutes(58)),
                diaMock(LocalDate.of(2026, 4, 16), Duration.ofHours(8).plusMinutes(10)),
            ),
        )

    override fun observarDia(dia: LocalDate): Flow<List<RegistroPonto>> = flowOf(registrosPadrao(dia))

    override suspend fun ultimoRegistro(): RegistroPonto? = null

    // No-op no fake (so serve aos previews): devolve a batida sem guardar.
    override suspend fun registrar(tipo: TipoRegistro): RegistroPonto = RegistroPonto(id = 0, tipo = tipo, dataHora = LocalDateTime.now())

    private fun diaMock(
        data: LocalDate,
        total: Duration,
    ) = RegistroDia(
        data = data,
        totalTrabalhado = total,
        registros = registrosPadrao(data),
    )

    private fun registrosPadrao(data: LocalDate) =
        listOf(
            RegistroPonto(id = 1, tipo = TipoRegistro.ENTRADA, dataHora = data.atTime(LocalTime.of(8, 30))),
            RegistroPonto(id = 2, tipo = TipoRegistro.SAIDA, dataHora = data.atTime(LocalTime.of(12, 0))),
            RegistroPonto(id = 3, tipo = TipoRegistro.ENTRADA, dataHora = data.atTime(LocalTime.of(13, 30))),
            RegistroPonto(id = 4, tipo = TipoRegistro.SAIDA, dataHora = data.atTime(LocalTime.of(17, 30))),
        )
}
