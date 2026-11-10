package br.com.irede.pontoeletronico.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

/**
 * Rotas da API Java. Erros chegam como `retrofit2.HttpException` (com o codigo
 * HTTP) e falhas de rede como `java.io.IOException`; quem trata e o repositorio
 * de rede. As rotas de registro exigem o token, que o [AuthInterceptor] envia.
 */
interface PontoApi {
    /** 200 com token; 401 = CPF ou senha invalidos. */
    @POST("auth/login")
    suspend fun login(
        @Body body: LoginRequest,
    ): LoginResponse

    /** 201 com o usuario criado. */
    @POST("usuarios")
    suspend fun cadastrar(
        @Body body: UsuarioRequest,
    ): UsuarioResponse

    /** 201 com a batida; 409 = tipo igual ao ultimo; 400 = Saida sem Entrada; 401 = token invalido/expirado. */
    @POST("registros")
    suspend fun registrar(
        @Body body: RegistroRequest,
    ): RegistroResponse

    /** Batidas registradas. Atencao: hoje a API devolve as de TODOS os usuarios (filtrar por usuarioId). */
    @GET("registros")
    suspend fun listarRegistros(): List<RegistroResponse>
}
