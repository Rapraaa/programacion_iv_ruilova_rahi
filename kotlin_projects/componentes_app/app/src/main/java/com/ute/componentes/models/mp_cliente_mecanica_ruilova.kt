package com.ute.componentes.models
data class Cliente(
    val id:       Int,
    val nombre:   String,
    val vehiculo: String,
    val telefono: String,
    val frecuente: Boolean = false
)

// Lista de muestra — la usamos en todos los pasos
val clientesDeMuestra = listOf(
    Cliente(1, "Ana García",    "Toyota Hilux",    "+593 99 111 2222", frecuente = true),
    Cliente(2, "Luis Martínez", "Kia Rio",   "+593 99 333 4444"),
    Cliente(3, "María López",   "Chevrolet Aveo",  "+593 99 555 6666", frecuente = true),
    Cliente(4, "Carlos Ruiz",   "Hyundai Tucson", "+593 99 777 8888"),
    Cliente(5, "Sofía Torres",  "Mazda BT-50",  "+593 99 999 0000"),
    Cliente(6, "Pedro Mora",    "Nissan Sentra",  "+593 98 111 2222"),
    Cliente(7, "Elena Vega",    "Renault Duster",  "+593 98 333 4444", frecuente = true),
    Cliente(8, "Diego Paz",     "Great Wall",  "+593 98 555 6666"),
)
