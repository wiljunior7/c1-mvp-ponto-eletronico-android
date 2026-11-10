package br.com.irede.pontoeletronico.data.remote

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Envia `Authorization: Bearer <token>` em toda chamada quando ha sessao.
 * Login e cadastro sao rotas publicas: sem token, a chamada segue sem o cabecalho.
 */
class AuthInterceptor(
    private val token: () -> String?,
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val atual = token() ?: return chain.proceed(chain.request())
        return chain.proceed(chain.request().newBuilder().header("Authorization", "Bearer $atual").build())
    }
}

/** Monta o cliente da [PontoApi] (Retrofit + OkHttp + Gson). */
object ApiClient {
    fun criar(
        baseUrl: String,
        token: () -> String?,
    ): PontoApi =
        Retrofit
            .Builder()
            .baseUrl(baseUrl)
            .client(OkHttpClient.Builder().addInterceptor(AuthInterceptor(token)).build())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PontoApi::class.java)
}
