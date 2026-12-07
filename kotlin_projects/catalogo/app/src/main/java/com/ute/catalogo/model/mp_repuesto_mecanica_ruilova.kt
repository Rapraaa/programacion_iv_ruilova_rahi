package com.ute.catalogo.model

// Repuesto local — usado en los pasos 1 al 4
data class Repuesto(
    val id:        Int,
    val nombre:    String,
    val precio:    Double,
    val categoria: String,
    val stock:     Int,
    val activo:    Boolean = true
)

// Repuesto de la API — mapea el JSON de los pasos 5 y 6
data class RepuestoApi(
    val id:            Int,
    val name:          String,
    val slug:          String,
    val price:         String,
    val stock:         Int,
    val is_active:     Boolean,
    val url_image:     String,
    val category_name: String
)

data class MpPaginatedResponse(
    val count:    Int,
    val next:     String?,
    val previous: String?,
    val results:  List<RepuestoApi>
)

// Datos locales de muestra para los primeros pasos
val repuestosDeMuestra = listOf(
    Repuesto(1, "Pastillas de freno", 45.99, "Frenos", 15),
    Repuesto(2, "Batería 12V",       129.99, "Eléctrico",   8),
    Repuesto(3, "Filtro de aceite",  8.99,   "Motor", 42, activo = false),
    Repuesto(4, "Amortiguador",      89.99,  "Suspensión",       23),
    Repuesto(5, "Faro delantero",    74.99,  "Eléctrico",     11),
    Repuesto(6, "Bujías x4",         24.99,  "Motor",  30),
    Repuesto(7, "Llanta R15",        95.00,  "Llantas", 19),
    Repuesto(8, "Disco de freno",    59.99,  "Frenos", 55),
)
