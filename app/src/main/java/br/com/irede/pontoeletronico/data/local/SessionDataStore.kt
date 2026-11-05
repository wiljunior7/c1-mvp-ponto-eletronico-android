package br.com.irede.pontoeletronico.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sessaoDataStore: DataStore<Preferences> by preferencesDataStore(name = "sessao")

/**
 * Fonte de dados da sessao via DataStore Preferences: persiste o usuario logado
 * e expoe de forma reativa se ha sessao ativa. O login e a biometria reais (e a
 * ligacao com o SessionManager) entram no #41.
 */
class SessionDataStore(
    private val context: Context,
) {
    /** Id do usuario logado, ou null quando nao ha sessao. */
    val usuarioId: Flow<String?> = context.sessaoDataStore.data.map { prefs -> prefs[CHAVE_USUARIO_ID] }

    /** Ha sessao ativa quando existe um usuario salvo. */
    val sessaoAtiva: Flow<Boolean> = context.sessaoDataStore.data.map { prefs -> prefs.contains(CHAVE_USUARIO_ID) }

    suspend fun salvarSessao(usuarioId: String) {
        context.sessaoDataStore.edit { prefs -> prefs[CHAVE_USUARIO_ID] = usuarioId }
    }

    suspend fun limparSessao() {
        context.sessaoDataStore.edit { prefs -> prefs.remove(CHAVE_USUARIO_ID) }
    }

    private companion object {
        val CHAVE_USUARIO_ID = stringPreferencesKey("usuario_id")
    }
}
