package br.com.irede.pontoeletronico.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.session.SessionManager
import kotlinx.coroutines.flow.first

private val Context.sessaoDataStore: DataStore<Preferences> by preferencesDataStore(name = "sessao")

/**
 * Sessao persistida via DataStore Preferences (#41): guarda o usuario logado
 * (nome e e-mail), entao a sessao sobrevive ao fechar o app. Ha sessao ativa
 * quando existe um e-mail salvo.
 */
class SessionDataStore(
    private val context: Context,
) : SessionManager {
    override suspend fun hasActiveSession(): Boolean = usuarioLogado() != null

    override suspend fun usuarioLogado(): Usuario? {
        val prefs = context.sessaoDataStore.data.first()
        val email = prefs[CHAVE_EMAIL] ?: return null
        return Usuario(nome = prefs[CHAVE_NOME].orEmpty(), email = email)
    }

    override suspend fun iniciar(usuario: Usuario) {
        context.sessaoDataStore.edit { prefs ->
            prefs[CHAVE_NOME] = usuario.nome
            prefs[CHAVE_EMAIL] = usuario.email
        }
    }

    override suspend fun encerrar() {
        context.sessaoDataStore.edit { prefs -> prefs.clear() }
    }

    private companion object {
        val CHAVE_NOME = stringPreferencesKey("usuario_nome")
        val CHAVE_EMAIL = stringPreferencesKey("usuario_email")
    }
}
