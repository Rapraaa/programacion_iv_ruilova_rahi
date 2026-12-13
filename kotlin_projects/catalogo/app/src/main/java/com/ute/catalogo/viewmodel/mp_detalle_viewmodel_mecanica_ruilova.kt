package com.ute.catalogo.viewmodel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.Repuesto
import com.ute.catalogo.model.repuestosDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MpDetalleViewModel(
    // SavedStateHandle: mapa persistente que Navigation llena con los
    // argumentos de la ruta. Sobrevive a rotaciones y process death.
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    // checkNotNull lanza excepción si el argumento no existe en la ruta
    // — falla rápido en lugar de comportamiento impredecible
    private val repuestoId: Int = checkNotNull(savedStateHandle["id"])

    private val _uiState = MutableStateFlow<MpUiState<Repuesto>>(MpUiState.Loading)
    val uiState: StateFlow<MpUiState<Repuesto>> = _uiState.asStateFlow()

    init { cargarDetalle() }

    private fun cargarDetalle() {
        viewModelScope.launch {
            _uiState.value = MpUiState.Loading
            delay(400) // simula latencia
            val repuesto = repuestosDeMuestra.find { it.id == repuestoId }
            _uiState.value = if (repuesto != null) {
                MpUiState.Success(repuesto)
            } else {
                MpUiState.Error("Repuesto #$repuestoId no encontrado")
            }
        }
    }
}
