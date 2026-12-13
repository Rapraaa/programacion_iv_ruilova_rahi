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

class MpRepuestosViewModel : ViewModel() {

    // Estado privado mutable — solo el ViewModel lo modifica
    private val _repuestos = MutableStateFlow<List<Repuesto>>(emptyList())
    // Estado público de solo lectura — la UI lo observa
    val repuestos: StateFlow<List<Repuesto>> = _repuestos.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    // Lista completa en memoria — la fuente de verdad local
    private var todosLosRepuestos: List<Repuesto> = emptyList()

    // init se ejecuta cuando el ViewModel se crea por primera vez
    init {
        cargarRepuestos()
    }

    private fun cargarRepuestos() {
        // viewModelScope.launch: coroutine segura atada al ViewModel
        viewModelScope.launch {
            _cargando.value = true
            delay(800) // simula latencia de red — en Paso 5 será una llamada real
            todosLosRepuestos = repuestosDeMuestra
            _repuestos.value = todosLosRepuestos
            _cargando.value = false
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        // Filtra la lista local sin llamar a la red
        _repuestos.value = if (query.isBlank()) {
            todosLosRepuestos
        } else {
            todosLosRepuestos.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                        it.categoria.contains(query, ignoreCase = true)
            }
        }
    }

    fun recargar() { cargarRepuestos() }
}
