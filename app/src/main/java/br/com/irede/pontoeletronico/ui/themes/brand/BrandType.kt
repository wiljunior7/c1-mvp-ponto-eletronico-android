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
        titulo1 = TextStyle(fontWeight = FontWeight.Medium, fontSize = 22.sp),
        titulo2 = TextStyle(fontWeight = FontWeight.Medium, fontSize = 19.sp),
        titulo3 = TextStyle(fontWeight = FontWeight.Medium, fontSize = 16.sp),
        texto = TextStyle(fontWeight = FontWeight.Normal, fontSize = 15.sp),
        legenda = TextStyle(fontWeight = FontWeight.Normal, fontSize = 13.sp),
        hora =
            TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                fontFeatureSettings = "tnum", // dígitos de largura fixa.
            ),
        botao = TextStyle(fontWeight = FontWeight.Bold, fontSize = 14.sp),
    )
