package br.com.irede.pontoeletronico.data.repository

import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.domain.repository.UsuarioRepository
import kotlinx.coroutines.delay

/**
 * Implementacao FAKE do repositorio de usuario: devolve um usuario mockado.
 */
class UsuarioRepositoryFake : UsuarioRepository {
    override suspend fun usuarioAtual(): Usuario {
        delay(LATENCIA_MOCK)
        return Usuario(
            nome = "Maria Oliveira",
            email = "maria.oliveira@email.com",
            cargo = "Desenvolvedora Android",
        )
    }

    private companion object {
        const val LATENCIA_MOCK = 800L
    }
}
