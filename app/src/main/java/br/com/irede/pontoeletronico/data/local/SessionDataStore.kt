package br.com.irede.pontoeletronico.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import br.com.irede.pontoeletronico.domain.model.Usuario
import br.com.irede.pontoeletronico.session.SessionManager
import kotlinx.coroutines.flow.first

private val Context.sessaoDataStore: DataStore<Preferences> by preferencesDataStore(name = "sessao")

/**
 * Sessao persistida via DataStore Preferences (#41): guarda o usuario logado
 * (id, nome e funcao) e o token JWT da API, entao a sessao sobrevive ao fechar
 * o app. Ha sessao ativa quando existe um token salvo.
 */
class SessionDataStore(
    private val context: Context,
) : SessionManager {
    // Copia em memoria do token: o interceptor HTTP le a cada chamada sem tocar no disco.
    @Volatile private var token: String? = null

    override suspend fun hasActiveSession(): Boolean = usuarioLogado() != null

    override suspend fun usuarioLogado(): Usuario? {
        val prefs = context.sessaoDataStore.data.first()
        val tokenSalvo = prefs[CHAVE_TOKEN] ?: return null
        token = tokenSalvo
        return Usuario(
            id = prefs[CHAVE_ID] ?: 0L,
            nome = prefs[CHAVE_NOME].orEmpty(),
            funcao = prefs[CHAVE_FUNCAO].orEmpty(),
        )
    }

    override fun tokenAtual(): String? = token

    override suspend fun iniciar(
        usuario: Usuario,
        token: String,
    ) {
        context.sessaoDataStore.edit { prefs ->
            prefs[CHAVE_ID] = usuario.id
            prefs[CHAVE_NOME] = usuario.nome
            prefs[CHAVE_FUNCAO] = usuario.funcao
            prefs[CHAVE_TOKEN] = token
        }
        this.token = token
    }

    override suspend fun encerrar() {
        context.sessaoDataStore.edit { prefs -> prefs.clear() }
        token = null
    }

    private companion object {
        val CHAVE_ID = longPreferencesKey("usuario_id")
        val CHAVE_NOME = stringPreferencesKey("usuario_nome")
        val CHAVE_FUNCAO = stringPreferencesKey("usuario_funcao")
        val CHAVE_TOKEN = stringPreferencesKey("token")
    }
}
