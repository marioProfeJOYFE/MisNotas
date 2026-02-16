package com.mrh.misnotas.data.repository

import com.mrh.misnotas.data.dao.NotasDao
import com.mrh.misnotas.data.entity.NotasEntity
import kotlinx.coroutines.flow.Flow

class NotasRepository(private val notasDao: NotasDao){

    val notas: Flow<List<NotasEntity>> = notasDao.obtenerTodasLasNotas()

    suspend fun addNota(nota: NotasEntity){
        notasDao.insertarNota(nota)
    }

    suspend fun deleteNota(nota: NotasEntity){
        notasDao.eliminarNota(nota)
    }
}