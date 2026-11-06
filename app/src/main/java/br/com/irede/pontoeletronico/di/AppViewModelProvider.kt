package br.com.irede.pontoeletronico.di

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import br.com.irede.pontoeletronico.App
import br.com.irede.pontoeletronico.domain.usecase.RegistrarPontoUseCase
import br.com.irede.pontoeletronico.ui.screens.auth.CadastroViewModel
import br.com.irede.pontoeletronico.ui.screens.auth.LoginViewModel
import br.com.irede.pontoeletronico.ui.screens.dia.DiaViewModel
import br.com.irede.pontoeletronico.ui.screens.dia.RegistroPontoViewModel
import br.com.irede.pontoeletronico.ui.screens.historico.HistoricoViewModel
import br.com.irede.pontoeletronico.ui.screens.perfil.PerfilViewModel

/**
 * Factory unica dos ViewModels do app, injetando o repositorio real vindo do
 * [AppContainer]. As telas usam viewModel(factory = AppViewModelProvider.Factory)
 * para receber a fonte real; os @Preview continuam no construtor sem-arg (fake).
 */
object AppViewModelProvider {
    val Factory =
        viewModelFactory {
            initializer { DiaViewModel(app().container.registroPontoRepository) }
            initializer { HistoricoViewModel(app().container.registroPontoRepository) }
            initializer { RegistroPontoViewModel(RegistrarPontoUseCase(app().container.registroPontoRepository)) }
            initializer { LoginViewModel(app().container.authRepository, app().container.sessionManager) }
            initializer { CadastroViewModel(app().container.authRepository) }
            initializer { PerfilViewModel(app().container.sessionManager) }
        }
}

/** Recupera a [App] a partir das extras de criacao do ViewModel. */
private fun CreationExtras.app(): App = this[APPLICATION_KEY] as App
