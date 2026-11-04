package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import kotlinx.coroutines.delay
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

/**
 * Implementacao FAKE do repositorio de ponto: devolve dados mockados com uma
 * pequena latencia para exercitar os estados de carregamento (skeleton).
 * Trocar pela fonte real (API/Room) sem mexer na UI nem nos ViewModels.
 */
class RegistroPontoRepositoryFake : RegistroPontoRepository {
    override suspend fun registrosDoDia(): List<RegistroPonto> {
        delay(LATENCIA_MOCK)
        return registrosPadrao(DIA_PADRAO)
    }

    override suspend fun historico(): List<RegistroDia> {
        delay(LATENCIA_MOCK)
        return listOf(
            diaMock(LocalDate.of(2026, 4, 14), Duration.ofHours(8).plusMinutes(5)),
            diaMock(LocalDate.of(2026, 4, 15), Duration.ofHours(7).plusMinutes(58)),
            diaMock(LocalDate.of(2026, 4, 16), Duration.ofHours(8).plusMinutes(10)),
        )
    }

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

    private companion object {
        const val LATENCIA_MOCK = 1500L
        val DIA_PADRAO: LocalDate = LocalDate.of(2026, 10, 2)
    }
}
