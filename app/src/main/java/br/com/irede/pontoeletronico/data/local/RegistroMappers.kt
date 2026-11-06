package br.com.irede.pontoeletronico.data.local

import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro

/** Converte a entidade do Room para o modelo de dominio. */
fun RegistroEntity.toDomain(): RegistroPonto =
    RegistroPonto(
        id = id,
        tipo = TipoRegistro.valueOf(tipo),
        dataHora = dataHora,
    )

/** Converte o modelo de dominio para a entidade do Room. */
fun RegistroPonto.toEntity(): RegistroEntity =
    RegistroEntity(
        id = id,
        tipo = tipo.name,
        dataHora = dataHora,
    )
