package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.data.local.RegistroDao
import br.com.irede.pontoeletronico.data.local.toDomain
import br.com.irede.pontoeletronico.data.local.toEntity
import br.com.irede.pontoeletronico.domain.model.RegistroDia
import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import br.com.irede.pontoeletronico.domain.usecase.AgruparRegistrosUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Implementacao real do repositorio sobre o Room. Fonte unica de verdade: le o
 * [RegistroDao] de forma reativa e mapeia entidade -> dominio. O agrupamento do
 * historico por dia (com total trabalhado) fica no [AgruparRegistrosUseCase]
 * (#42), que o historico delega.
 */
class RegistroPontoRepositoryRoom(
    private val dao: RegistroDao,
    private val agruparRegistros: AgruparRegistrosUseCase = AgruparRegistrosUseCase(),
) : RegistroPontoRepository {
    override fun observarHistorico(): Flow<List<RegistroDia>> =
        dao.observarTodos().map { entidades ->
            agruparRegistros(entidades.map { it.toDomain() })
        }

    override fun observarDia(dia: LocalDate): Flow<List<RegistroPonto>> =
        dao.observarTodos().map { entidades ->
            entidades
                .map { it.toDomain() }
                .filter { it.dataHora.toLocalDate() == dia }
                .sortedBy { it.dataHora }
        }

    override suspend fun ultimoRegistro(): RegistroPonto? = dao.ultimo()?.toDomain()

    override suspend fun registrar(tipo: TipoRegistro): RegistroPonto {
        val registro = RegistroPonto(id = 0, tipo = tipo, dataHora = LocalDateTime.now())
        return registro.copy(id = dao.inserir(registro.toEntity()))
    }
}
