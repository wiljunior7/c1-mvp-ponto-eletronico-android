package br.com.irede.pontoeletronico.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

/**
 * Registro de ponto persistido no Room (tabela "registros"). [tipo] guarda o
 * nome do TipoRegistro do dominio; a conversao fica nos mappers. [id] 0 deixa o
 * Room gerar o identificador.
 */
@Entity(tableName = "registros")
data class RegistroEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tipo: String,
    val dataHora: LocalDateTime,
)
