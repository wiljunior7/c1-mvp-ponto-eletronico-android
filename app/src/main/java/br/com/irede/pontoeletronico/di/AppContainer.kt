package br.com.irede.pontoeletronico.di

import android.content.Context
import androidx.room.Room
import br.com.irede.pontoeletronico.BuildConfig
import br.com.irede.pontoeletronico.data.local.AppDatabase
import br.com.irede.pontoeletronico.data.local.SessionDataStore
import br.com.irede.pontoeletronico.data.remote.ApiClient
import br.com.irede.pontoeletronico.data.remote.PontoApi
import br.com.irede.pontoeletronico.data.repository.AuthRepositoryFake
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryRoom
import br.com.irede.pontoeletronico.domain.repository.AuthRepository
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository
import br.com.irede.pontoeletronico.session.SessionManager

/**
 * ServiceLocator simples (sem lib de DI): monta o banco (Room), a sessao e os
 * repositorios uma unica vez para o app. Trocar por Hilt depois e direto, pois
 * as telas dependem das interfaces, nunca desta classe. Na integracao com o
 * back end, e aqui que o [AuthRepositoryFake] vira a implementacao de rede.
 */
class AppContainer(
    context: Context,
) {
    private val database: AppDatabase =
        Room
            .databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                NOME_BANCO,
            ).build()

    val registroPontoRepository: RegistroPontoRepository =
        RegistroPontoRepositoryRoom(database.registroDao())

    val sessionManager: SessionManager = SessionDataStore(context.applicationContext)

    val authRepository: AuthRepository = AuthRepositoryFake()

    /**
     * Cliente da API Java, pronto para os repositorios de rede (integracao #85).
     * O token sai da sessao a cada chamada.
     */
    val api: PontoApi by lazy { ApiClient.criar(BuildConfig.API_BASE_URL, sessionManager::tokenAtual) }

    private companion object {
        const val NOME_BANCO = "ponto.db"
    }
}
