package com.mrh.misnotas.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mrh.misnotas.data.entity.NotasEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NotasDao {
    //Insertar una nota en nuestra tabla
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarNota(nota: NotasEntity)

    //Eliminar una nota
    @Delete
    suspend fun eliminarNota(nota: NotasEntity)

    //Consultar todas las notas de la tabla
    // Flow es un flujo de datos, no necesita Suspend
    @Query("SELECT * FROM notas ORDER BY fechaCreacion DESC")
    fun obtenerTodasLasNotas(): Flow<List<NotasEntity>>
}