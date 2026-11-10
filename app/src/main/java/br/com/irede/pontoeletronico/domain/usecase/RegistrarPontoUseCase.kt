package br.com.irede.pontoeletronico.domain.usecase

import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import java.time.Duration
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
 * Regra de negocio do registro de ponto (#40), igual a da API Java: a batida
 * ALTERNA a partir da ultima do usuario (sem ultima = Entrada; apos Entrada vem
 * Saida e vice-versa), sem reiniciar por dia. Assim o app nunca manda um tipo
 * que o servidor recusa (tipo igual ao ultimo = 409; Saida sem Entrada = 400).
 * Nao se permite outra batida dentro da [JANELA_DUPLICADO] da anterior (so no
 * app, contra toque duplo). Quem grava carimba a hora: o servidor ou o banco local.
 *
 * A decisao da regra ([decidir]/[proximoTipo]) e pura e sincrona (sem IO), para
 * ser testada diretamente; o [invoke] so orquestra a leitura e a gravacao.
 */
class RegistrarPontoUseCase(
    private val repository: RegistroPontoRepository,
    private val relogio: () -> LocalDateTime = { LocalDateTime.now() },
) {
    /** Tipo que a proxima batida teria agora (para o modal exibir, ja travado). */
    suspend fun tipoSugerido(): TipoRegistro = proximoTipo(repository.ultimoRegistro())

    /** Aplica a regra sobre a ultima batida e grava se permitido. */
    suspend operator fun invoke(): ResultadoRegistro {
        val ultimo = repository.ultimoRegistro()
        val agora = relogio()
        return when (val decisao = decidir(ultimo, agora)) {
            is Decisao.Rejeitado -> {
                ResultadoRegistro.Falha(decisao.motivo)
            }

            is Decisao.Permitido -> {
                ResultadoRegistro.Sucesso(repository.registrar(decisao.tipo).tipo)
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

        /** Alterna a partir da ultima batida: sem ultima ou apos Saida -> Entrada; apos Entrada -> Saida. */
        fun proximoTipo(ultimo: RegistroPonto?): TipoRegistro =
            if (ultimo?.tipo == TipoRegistro.ENTRADA) TipoRegistro.SAIDA else TipoRegistro.ENTRADA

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
            return Decisao.Permitido(proximoTipo(ultimo))
        }
    }
}
