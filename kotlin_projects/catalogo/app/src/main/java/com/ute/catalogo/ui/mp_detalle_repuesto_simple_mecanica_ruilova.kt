package com.ute.catalogo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun MpDetalleRepuestoSimple(repuestoId: Int, onVolver: () -> Unit) {
    // En el Paso 4 esto vendrá de un MpDetalleViewModel
    val repuesto = com.ute.catalogo.model.repuestosDeMuestra
        .find { it.id == repuestoId }

    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        if (repuesto == null) {
            Text("Repuesto #$repuestoId no encontrado")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(repuesto.nombre, style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold)
                Text("Categoría: ${repuesto.categoria}")
                Text("Precio: $${"%.2f".format(repuesto.precio)}",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary)
                Text("Stock: ${repuesto.stock}")
                OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.ArrowBack, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Volver a la lista")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MpDetalleRepuestoSimple_Preview() {
    MaterialTheme { MpPaso03_NavigationScreen() }
}
