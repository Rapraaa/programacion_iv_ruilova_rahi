package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MpEjercicioBasicoScaffold() {
    var frenos by remember { mutableStateOf("") }
    var motor by remember { mutableStateOf("") }
    val promedio = ((frenos.toDoubleOrNull() ?: 0.0) + (motor.toDoubleOrNull() ?: 0.0)) / 2

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Revisión técnica") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = frenos,
                onValueChange = { frenos = it },
                label = { Text("Calificación de frenos") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            OutlinedTextField(
                value = motor,
                onValueChange = { motor = it },
                label = { Text("Calificación de motor") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            Text(
                if (promedio >= 7.0) "Apto para circular ✓ (${"%.2f".format(promedio)})"
                else "Requiere reparación ✗ (${"%.2f".format(promedio)})"
            )
        }
    }
}
