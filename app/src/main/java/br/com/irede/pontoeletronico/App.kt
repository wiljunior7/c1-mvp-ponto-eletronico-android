package br.com.irede.pontoeletronico

import android.app.Application
import br.com.irede.pontoeletronico.di.AppContainer

/**
 * Application do app. Cria o [AppContainer] (ServiceLocator simples) uma vez,
 * disponibilizando o banco e o repositorio para a Factory dos ViewModels.
 */
class App : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
