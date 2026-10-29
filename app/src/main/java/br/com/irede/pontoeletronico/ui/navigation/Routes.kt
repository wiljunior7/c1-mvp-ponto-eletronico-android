package br.com.irede.pontoeletronico.ui.navigation

/**
 * Rotas de navegacao do app, centralizadas para evitar strings soltas.
 *
 * Estrutura espelha o prototipo:
 * - Fluxo de autenticacao (sem bottom bar): login, cadastro, sucesso.
 * - App principal (com bottom bar): abas Dia / Historico / Perfil e as telas
 *   de detalhe alcancadas a partir delas.
 *
 * As rotas das abas vivem no enum [br.com.irede.pontoeletronico.ui.components.Destination].
 */
object Routes {
    // Fluxo de autenticacao.
    const val LOGIN = "login"
    const val CADASTRO = "cadastro"
    const val CADASTRO_SUCESSO = "cadastro_sucesso"

    // Container do app principal (abas + bottom bar).
    const val MAIN = "main"

    // Telas de detalhe dentro do app principal.
    const val REGISTRO_PONTO = "registro_ponto"
    const val HISTORICO_DETALHE = "historico_detalhe"

    // Estados de resultado (telas de feedback do prototipo).
    const val PONTO_REGISTRADO = "ponto_registrado"
    const val REGISTRO_FALHOU = "registro_falhou"
    const val CONTESTACAO_ANALISE = "contestacao_analise"
}
