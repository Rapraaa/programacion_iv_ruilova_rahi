package com.ute.catalogo.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.Repuesto
import com.ute.catalogo.model.repuestosDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// sealed class en el mismo archivo del ViewModel — alternativa: archivo propio
sealed class MpUiState<out T> {
    object Loading                        : MpUiState<Nothing>()
    data class Success<T>(val data: T)    : MpUiState<T>()
    data class Error(val message: String) : MpUiState<Nothing>()
}

class MpRepuestosViewModelPaso2 : ViewModel() {

    // Un solo StateFlow con todos los estados posibles
    private val _uiState = MutableStateFlow<MpUiState<List<Repuesto>>>(MpUiState.Loading)
    val uiState: StateFlow<MpUiState<List<Repuesto>>> = _uiState.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private var todosLosRepuestos: List<Repuesto> = emptyList()

    init { cargarRepuestos() }

    fun cargarRepuestos(simularError: Boolean = false) {
        viewModelScope.launch {
            _uiState.value = MpUiState.Loading
            delay(800)

            if (simularError) {
                // En el Paso 5 esto vendrá de una excepción real de Retrofit
                _uiState.value = MpUiState.Error("Error de conexión (simulado)")
                return@launch
            }

            try {
                todosLosRepuestos = repuestosDeMuestra
                _uiState.value = MpUiState.Success(todosLosRepuestos)
            } catch (e: Exception) {
                _uiState.value = MpUiState.Error(e.message ?: "Error desconocido")
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        val actual = _uiState.value
        if (actual is MpUiState.Success) {
            _uiState.value = MpUiState.Success(
                if (query.isBlank()) todosLosRepuestos
                else todosLosRepuestos.filter {
                    it.nombre.contains(query, ignoreCase = true) ||
                            it.categoria.contains(query, ignoreCase = true)
                }
            )
        }
    }

    fun recargar() { cargarRepuestos() }
}
