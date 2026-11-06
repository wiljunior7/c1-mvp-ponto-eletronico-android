package br.com.irede.pontoeletronico.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * Acesso aos registros de ponto no banco. As leituras sao expostas como [Flow]
 * (fonte reativa), consumidas pelo repositorio (#39).
 */
@Dao
interface RegistroDao {
    @Query("SELECT * FROM registros ORDER BY dataHora DESC")
    fun observarTodos(): Flow<List<RegistroEntity>>

    @Query("SELECT * FROM registros ORDER BY dataHora DESC LIMIT 1")
    suspend fun ultimo(): RegistroEntity?

    @Insert
    suspend fun inserir(registro: RegistroEntity): Long

    @Query("DELETE FROM registros")
    suspend fun limpar()
}
