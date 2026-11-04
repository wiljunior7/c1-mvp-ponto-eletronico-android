package br.com.irede.pontoeletronico.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

/**
 * Banco local (Room) do app. Guarda o historico de registros de ponto.
 * exportSchema=false nesta fase de MVP (sem migracoes versionadas ainda).
 */
@Database(entities = [RegistroEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun registroDao(): RegistroDao
}
