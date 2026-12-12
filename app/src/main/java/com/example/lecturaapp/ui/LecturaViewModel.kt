package com.example.lecturaapp.ui
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LecturaViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(LecturaUiState())
    val uiState = _uiState.asStateFlow()

    fun sumarLibro() {
        _uiState.update { it.copy(librosLeidos = it.librosLeidos + 1) }
    }

    fun restarLibro() {
        _uiState.update {
            if (it.librosLeidos > 0) {
                it.copy(librosLeidos = it.librosLeidos - 1)
            } else {
                it
            }
        }
    }
}