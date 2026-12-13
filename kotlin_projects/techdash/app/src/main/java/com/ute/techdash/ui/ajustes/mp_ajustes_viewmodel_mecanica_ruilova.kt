// ──────────────────────────────────────────────────────────────────
// ViewModel de la pantalla de Ajustes del taller.
// Expone los Flows del repositorio y lanza coroutines para las escrituras.
// La factory recibe Context para construir MpPreferenciasRepository.
// ──────────────────────────────────────────────────────────────────
package com.ute.techdash.ui.ajustes

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ute.techdash.utils.MpPreferenciasRepository
import kotlinx.coroutines.launch

class MpAjustesViewModel(
    private val repositorio: MpPreferenciasRepository
) : ViewModel() {

    val modoOscuro    by lazy { repositorio.modoOscuro }
    val nombreMecanico by lazy { repositorio.nombreMecanico }
    val tamanioFuente by lazy { repositorio.tamanioFuente }

    fun toggleModoOscuro(activo: Boolean) {
        viewModelScope.launch { repositorio.setModoOscuro(activo) }
    }

    fun actualizarNombre(nombre: String) {
        viewModelScope.launch { repositorio.setNombreMecanico(nombre) }
    }

    fun actualizarFuente(tamano: Int) {
        viewModelScope.launch { repositorio.setTamanioFuente(tamano) }
    }

    fun cerrarSesion() {
        viewModelScope.launch { repositorio.cerrarSesion() }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                MpAjustesViewModel(MpPreferenciasRepository(context)) as T
        }
    }
}
