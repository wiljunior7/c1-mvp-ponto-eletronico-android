package br.com.irede.pontoeletronico.ui.themes.brand

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import br.com.irede.pontoeletronico.ui.themes.tokens.Typography

/**
 * Fontes CONCRETAS da marca: preenche o contrato Typography.
 * Comeca na fonte do sistema (FontFamily.Default, implicito);
 * trocar por uma fonte custom e uma tarefa isolada, so aqui.
 */
val brandType =
    Typography(
        titulo1 = TextStyle(fontSize = 28.sp, fontWeight = FontWeight.Bold),
        titulo2 = TextStyle(fontSize = 22.sp, fontWeight = FontWeight.SemiBold),
        corpo = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Normal),
        legenda = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.Normal),
    )
