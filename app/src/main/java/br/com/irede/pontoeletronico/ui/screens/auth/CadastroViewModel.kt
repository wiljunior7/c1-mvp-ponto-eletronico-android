package br.com.irede.pontoeletronico.ui.screens.auth

import androidx.compose.foundation.text.input.TextFieldState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.irede.pontoeletronico.data.repository.AuthRepositoryFake
import br.com.irede.pontoeletronico.domain.auth.CampoCadastro
import br.com.irede.pontoeletronico.domain.auth.ValidacaoAuth
import br.com.irede.pontoeletronico.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Estado observavel da tela de Criar conta: os erros por campo aparecem depois
 * da primeira tentativa de criar a conta.
 */
data class CadastroUiState(
    val carregando: Boolean = false,
    val erros: Map<CampoCadastro, String> = emptyMap(),
)

/**
 * ViewModel da tela de Criar conta (MVVM): valida o formulario
 * ([ValidacaoAuth.errosCadastro]) e cria a conta no [AuthRepository].
 *
 * O construtor sem argumentos usa o fake (@Preview / viewModel() padrao).
 */
class CadastroViewModel(
    private val auth: AuthRepository,
) : ViewModel() {
    constructor() : this(AuthRepositoryFake())

    val nome = TextFieldState()
    val cpf = TextFieldState()
    val funcao = TextFieldState()
    val senha = TextFieldState()
    val confirmarSenha = TextFieldState()

    private val _uiState = MutableStateFlow(CadastroUiState())
    val uiState: StateFlow<CadastroUiState> = _uiState.asStateFlow()

    fun criarConta(aoCriar: () -> Unit) {
        if (_uiState.value.carregando) return
        val erros =
            ValidacaoAuth.errosCadastro(
                nome = nome.text.toString(),
                cpf = cpf.text.toString(),
                funcao = funcao.text.toString(),
                senha = senha.text.toString(),
                confirmarSenha = confirmarSenha.text.toString(),
            )
        _uiState.update { it.copy(erros = erros) }
        if (erros.isNotEmpty()) return

        viewModelScope.launch {
            _uiState.update { it.copy(carregando = true) }
            val criada =
                auth.cadastrar(
                    nome = nome.text.toString().trim(),
                    cpf = ValidacaoAuth.soDigitos(cpf.text.toString()),
                    funcao = funcao.text.toString().trim(),
                    senha = senha.text.toString(),
                )
            if (criada) {
                _uiState.update { it.copy(carregando = false) }
                aoCriar()
            } else {
                _uiState.update {
                    it.copy(carregando = false, erros = mapOf(CampoCadastro.CPF to "Este CPF já está cadastrado."))
                }
            }
        }
    }
}
