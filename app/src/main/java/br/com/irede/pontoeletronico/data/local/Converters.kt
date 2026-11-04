package br.com.irede.pontoeletronico.data.local

import androidx.room.TypeConverter
import java.time.LocalDateTime

/**
 * Conversores de tipos do Room. [LocalDateTime] e persistido como texto ISO-8601
 * (ex.: 2026-04-15T08:30), que ordena cronologicamente de forma lexicografica.
 */
class Converters {
    @TypeConverter
    fun fromLocalDateTime(valor: LocalDateTime?): String? = valor?.toString()

    @TypeConverter
    fun toLocalDateTime(valor: String?): LocalDateTime? = valor?.let(LocalDateTime::parse)
}
