package com.ute.techdash.utils
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

// Extensión de Context — crea una sola instancia del DataStore
val Context.mpDataStore: DataStore<Preferences> by preferencesDataStore(name = "preferencias_taller")

// Claves tipadas para cada preferencia
object MpPreferenciasKeys {
    val MODO_OSCURO      = booleanPreferencesKey("modo_oscuro")
    val NOMBRE_MECANICO   = stringPreferencesKey("nombre_mecanico")
    val TAMANO_FUENTE    = intPreferencesKey("tamano_fuente")
    val PRIMERA_VEZ      = booleanPreferencesKey("primera_vez")
    val TOKEN_SESION     = stringPreferencesKey("token_sesion")
    val ULTIMA_BUSQUEDA  = stringPreferencesKey("ultima_busqueda")
}

class MpPreferenciasRepository(private val context: Context) {

    // ── Lectura ──────────────────────────────────────────────────────

    val modoOscuro: Flow<Boolean> = context.mpDataStore.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[MpPreferenciasKeys.MODO_OSCURO] ?: false }

    val nombreMecanico: Flow<String> = context.mpDataStore.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[MpPreferenciasKeys.NOMBRE_MECANICO] ?: "" }

    val tamanioFuente: Flow<Int> = context.mpDataStore.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[MpPreferenciasKeys.TAMANO_FUENTE] ?: 16 }

    val esPrimeraVez: Flow<Boolean> = context.mpDataStore.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[MpPreferenciasKeys.PRIMERA_VEZ] ?: true }

    val tokenSesion: Flow<String?> = context.mpDataStore.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[MpPreferenciasKeys.TOKEN_SESION] }

    // ── Escritura ────────────────────────────────────────────────────

    suspend fun setModoOscuro(activo: Boolean) {
        context.mpDataStore.edit { prefs ->
            prefs[MpPreferenciasKeys.MODO_OSCURO] = activo
        }
    }

    suspend fun setNombreMecanico(nombre: String) {
        context.mpDataStore.edit { prefs ->
            prefs[MpPreferenciasKeys.NOMBRE_MECANICO] = nombre
        }
    }

    suspend fun setTamanioFuente(tamano: Int) {
        context.mpDataStore.edit { prefs ->
            prefs[MpPreferenciasKeys.TAMANO_FUENTE] = tamano.coerceIn(12, 24)
        }
    }

    suspend fun marcarPrimeraVezCompletada() {
        context.mpDataStore.edit { prefs ->
            prefs[MpPreferenciasKeys.PRIMERA_VEZ] = false
        }
    }

    suspend fun guardarToken(token: String) {
        context.mpDataStore.edit { prefs ->
            prefs[MpPreferenciasKeys.TOKEN_SESION] = token
        }
    }

    suspend fun cerrarSesion() {
        context.mpDataStore.edit { prefs ->
            prefs.remove(MpPreferenciasKeys.TOKEN_SESION)
            prefs.remove(MpPreferenciasKeys.NOMBRE_MECANICO)
        }
    }

    // Limpiar todas las preferencias
    suspend fun limpiarTodo() {
        context.mpDataStore.edit { it.clear() }
    }
}
