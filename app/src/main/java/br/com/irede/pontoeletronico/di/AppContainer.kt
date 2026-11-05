package br.com.irede.pontoeletronico.di

import android.content.Context
import androidx.room.Room
import br.com.irede.pontoeletronico.data.local.AppDatabase
import br.com.irede.pontoeletronico.data.repository.RegistroPontoRepositoryRoom
import br.com.irede.pontoeletronico.domain.repository.RegistroPontoRepository

/**
 * ServiceLocator simples (sem lib de DI): monta o banco (Room) e o repositorio
 * uma unica vez para o app. Trocar por Hilt depois e direto, pois as telas
 * dependem da interface [RegistroPontoRepository], nunca desta classe.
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

    private companion object {
        const val NOME_BANCO = "ponto.db"
    }
}
