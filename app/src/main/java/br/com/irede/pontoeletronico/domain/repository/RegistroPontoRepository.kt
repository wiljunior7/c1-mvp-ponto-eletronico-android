package br.com.irede.pontoeletronico.domain.repository

import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

/**
 * CONTRATO de acesso aos registros de ponto. A UI (via ViewModels) depende
 * desta interface, nunca da implementacao concreta.
 *
 * As leituras sao reativas ([Flow]): a fonte real (Room) emite de novo a cada
 * mudanca no banco, entao a tela se atualiza sozinha apos um [registrar].
 */
interface RegistroPontoRepository {
    /** Historico agrupado por dia, do mais recente para o mais antigo. */
    fun observarHistorico(): Flow<List<RegistroDia>>

    /** Batidas de um dia especifico, em ordem cronologica. */
    fun observarDia(dia: LocalDate): Flow<List<RegistroPonto>>

    /** Ultima batida registrada (a mais recente), ou null se nao ha nenhuma. */
    suspend fun ultimoRegistro(): RegistroPonto?

    /**
     * Grava uma batida do [tipo] e devolve o registro salvo, com o id e a hora
     * carimbados por quem gravou (o banco local hoje; o servidor na integracao,
     * via `POST /registros { tipo }`). A regra de ponto vive no RegistrarPontoUseCase (#40).
     */
    suspend fun registrar(tipo: TipoRegistro): RegistroPonto
}
