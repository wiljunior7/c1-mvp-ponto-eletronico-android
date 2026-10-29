package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import kotlinx.coroutines.delay

/**
 * Implementacao FAKE do repositorio de ponto: devolve dados mockados com uma
 * pequena latencia para exercitar os estados de carregamento (skeleton).
 * Trocar pela fonte real (API/Room) sem mexer na UI nem nos ViewModels.
 */
class RegistroPontoRepositoryFake : RegistroPontoRepository {
    override suspend fun registrosDoDia(): List<RegistroPonto> {
        delay(LATENCIA_MOCK)
        return listOf(
            RegistroPonto(id = 1, tipo = TipoRegistro.ENTRADA, horario = "08:30"),
            RegistroPonto(id = 2, tipo = TipoRegistro.SAIDA, horario = "12:00"),
            RegistroPonto(id = 3, tipo = TipoRegistro.ENTRADA, horario = "13:30"),
            RegistroPonto(id = 4, tipo = TipoRegistro.SAIDA, horario = "17:30"),
        )
    }

    override suspend fun historico(): List<RegistroDia> {
        delay(LATENCIA_MOCK)
        return listOf(
            RegistroDia(
                data = "Segunda-feira, 14/04/2026",
                totalTrabalhado = "08h05min",
                registros = registrosPadrao(),
            ),
            RegistroDia(
                data = "Terça-feira, 15/04/2026",
                totalTrabalhado = "07h58min",
                registros = registrosPadrao(),
            ),
            RegistroDia(
                data = "Quarta-feira, 16/04/2026",
                totalTrabalhado = "08h10min",
                registros = registrosPadrao(),
            ),
        )
    }

    private fun registrosPadrao() =
        listOf(
            RegistroPonto(id = 1, tipo = TipoRegistro.ENTRADA, horario = "08:30"),
            RegistroPonto(id = 2, tipo = TipoRegistro.SAIDA, horario = "12:00"),
            RegistroPonto(id = 3, tipo = TipoRegistro.ENTRADA, horario = "13:30"),
            RegistroPonto(id = 4, tipo = TipoRegistro.SAIDA, horario = "17:30"),
        )

    private companion object {
        const val LATENCIA_MOCK = 1500L
    }
}
