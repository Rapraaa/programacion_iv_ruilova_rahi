package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

// Ejercicio básico: órdenes de trabajo, las pares van al elevador A y las impares al B
@Composable
fun MpEjercicioBasicoLazyColumn() {
    val ordenes = (1..1000).toList()

    LazyColumn(
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(ordenes) { orden ->
            // Condicional simple por cada elemento de la lista
            val esPar = orden % 2 == 0
            Text(
                text  = "Orden $orden → ${if (esPar) "Elevador A" else "Elevador B"}",
                color = if (esPar) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error
            )
        }
    }
}
