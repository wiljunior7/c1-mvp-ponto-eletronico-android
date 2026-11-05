package br.com.irede.pontoeletronico.domain.usecase

import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime

/** Resultado de uma tentativa de registrar ponto. */
sealed interface ResultadoRegistro {
    /** Batida gravada; [tipo] e a batida efetivada (alternada). */
    data class Sucesso(
        val tipo: TipoRegistro,
    ) : ResultadoRegistro

    /** Batida recusada pela regra; [motivo] diz o porque. */
    data class Falha(
        val motivo: MotivoFalha,
    ) : ResultadoRegistro
}

/** Motivos de recusa da regra de ponto. */
enum class MotivoFalha { DUPLICADO_JANELA, }

/**
 * Regra de negocio do registro de ponto (#40): a batida ALTERNA a partir da
 * ultima do dia (primeira do dia = Entrada; apos Entrada vem Saida e vice-versa).
 * A cada novo dia a contagem zera: a primeira batida e sempre Entrada, mesmo que
 * a ultima do dia anterior tenha sido Entrada (jornada nao fechada). Nao se
 * permite outra batida dentro da [JANELA_DUPLICADO] da anterior, e o horario
 * e carimbado no momento do registro.
 *
 * A decisao da regra ([decidir]/[proximoTipo]) e pura e sincrona (sem IO), para
 * ser testada diretamente; o [invoke] so orquestra a leitura e a gravacao.
 */
class RegistrarPontoUseCase(
    private val repository: RegistroPontoRepository,
    private val relogio: () -> LocalDateTime = { LocalDateTime.now() },
) {
    /** Tipo que a proxima batida teria agora (para o modal exibir, ja travado). */
    suspend fun tipoSugerido(): TipoRegistro = proximoTipo(repository.ultimoRegistro(), relogio().toLocalDate())

    /** Aplica a regra sobre a ultima batida e grava se permitido. */
    suspend operator fun invoke(): ResultadoRegistro {
        val ultimo = repository.ultimoRegistro()
        val agora = relogio()
        return when (val decisao = decidir(ultimo, agora)) {
            is Decisao.Rejeitado -> {
                ResultadoRegistro.Falha(decisao.motivo)
            }

            is Decisao.Permitido -> {
                repository.registrar(RegistroPonto(id = 0, tipo = decisao.tipo, dataHora = agora))
                ResultadoRegistro.Sucesso(decisao.tipo)
            }
        }
    }

    /** Decisao pura da regra, sem IO. */
    sealed interface Decisao {
        data class Permitido(
            val tipo: TipoRegistro,
        ) : Decisao

        data class Rejeitado(
            val motivo: MotivoFalha,
        ) : Decisao
    }

    companion object {
        /** Janela minima entre duas batidas (anti toque-duplo). */
        val JANELA_DUPLICADO: Duration = Duration.ofMinutes(1)

        /**
         * Alterna a partir da ultima batida do dia: so vem Saida apos uma Entrada
         * do proprio [hoje]. Sem ultima, apos Saida, ou com a ultima em outro dia
         * (jornada do dia anterior nao fechada), a proxima e Entrada.
         */
        fun proximoTipo(
            ultimo: RegistroPonto?,
            hoje: LocalDate,
        ): TipoRegistro =
            if (ultimo?.tipo == TipoRegistro.ENTRADA && ultimo.dataHora.toLocalDate() == hoje) {
                TipoRegistro.SAIDA
            } else {
                TipoRegistro.ENTRADA
            }

        /**
         * Regra pura: recusa se [agora] estiver dentro da [janela] da ultima
         * batida; caso contrario permite a batida alternada.
         */
        fun decidir(
            ultimo: RegistroPonto?,
            agora: LocalDateTime,
            janela: Duration = JANELA_DUPLICADO,
        ): Decisao {
            if (ultimo != null && Duration.between(ultimo.dataHora, agora) < janela) {
                return Decisao.Rejeitado(MotivoFalha.DUPLICADO_JANELA)
            }
            return Decisao.Permitido(proximoTipo(ultimo, agora.toLocalDate()))
        }
    }
}
