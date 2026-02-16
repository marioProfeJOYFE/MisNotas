package com.mrh.misnotas.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrh.misnotas.data.entity.NotasEntity
import com.mrh.misnotas.data.repository.NotasRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotasViewModel(private val notasRepository: NotasRepository): ViewModel() {

    // Convertir el Flow (Osea el flujo de datos de la BD) en un StateFlow para la UI
    val notasState: StateFlow<List<NotasEntity>> = notasRepository.notas.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addNota(nota: NotasEntity){
        viewModelScope.launch(Dispatchers.IO) {
            notasRepository.addNota(nota)
            // No hace falta actualizar la lista manualmente, Room de forma automática
            // actualiza la lista
        }
    }
}

