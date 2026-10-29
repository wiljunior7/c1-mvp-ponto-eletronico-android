package br.com.irede.pontoeletronico.domain.repository

import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto

/**
 * CONTRATO de acesso aos registros de ponto. A UI (via ViewModels) depende
 * desta interface, nunca da implementacao concreta. Hoje e atendida por um
 * fake com dados mockados; depois entra a fonte real (API/Room).
 */
interface RegistroPontoRepository {
    suspend fun registrosDoDia(): List<RegistroPonto>

    suspend fun historico(): List<RegistroDia>
}
