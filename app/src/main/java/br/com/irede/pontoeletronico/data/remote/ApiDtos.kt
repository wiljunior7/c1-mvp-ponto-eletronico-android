package br.com.irede.pontoeletronico.data.remote

import br.com.irede.pontoeletronico.domain.model.RegistroPonto
import br.com.irede.pontoeletronico.domain.model.TipoRegistro
import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.domain.repository.SessaoAutenticada
import com.google.gson.annotations.SerializedName
import java.time.LocalDateTime

/*
 * DTOs da API Java (repositorio c1-mvp-ponto-eletronico-java), com os nomes de
 * campo exatos do JSON. So a camada data conhece estes tipos; o resto do app usa
 * os modelos de dominio, via os mapeadores no fim do arquivo.
 */

/** `POST /auth/login` */
data class LoginRequest(
    val cpf: String,
    val senha: String,
)

data class LoginResponse(
    val token: String,
    val tipo: String,
    val id: Long,
    val nome: String,
    val funcao: String,
)

/** `POST /usuarios` (rota publica, sem token) */
data class UsuarioRequest(
    val cpf: String,
    val funcao: String,
    val nome: String,
    val senha: String,
)

data class UsuarioResponse(
    val cpf: String,
    val id: Long,
    val funcao: String,
    val nome: String,
)

/** `POST /registros`: a API decide a hora; o app so manda o tipo ("ENTRADA" ou "SAIDA"). */
data class RegistroRequest(
    val tipo: String,
)

/** Resposta de `POST /registros` e de `GET /registros`. `dataHora` vem sem fuso: "2026-11-06T14:25:00". */
data class RegistroResponse(
    val id: Long,
    val tipo: String,
    val dataHora: String,
    @SerializedName("usuario_id") val usuarioId: Long,
)

fun TipoRegistro.toRequest(): RegistroRequest = RegistroRequest(tipo = name)

fun LoginResponse.toSessao(): SessaoAutenticada = SessaoAutenticada(Usuario(id = id, nome = nome, funcao = funcao), token = token)

fun RegistroResponse.toDomain(): RegistroPonto =
    RegistroPonto(id = id, tipo = TipoRegistro.valueOf(tipo), dataHora = LocalDateTime.parse(dataHora))
