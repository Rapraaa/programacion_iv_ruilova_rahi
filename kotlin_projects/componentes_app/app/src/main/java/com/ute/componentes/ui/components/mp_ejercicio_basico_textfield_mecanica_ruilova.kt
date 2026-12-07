package com.ute.componentes.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp




// Ejercicio básico: promedio de la revisión técnica con condicional
@Composable
fun MpEjercicioBasicoTextField() {
    var frenos by remember { mutableStateOf("") }
    var motor by remember { mutableStateOf("") }

    // toDoubleOrNull() evita que la app truene si el campo está vacío o
    // tiene texto no numérico — devuelve null y usamos 0.0 como respaldo
    val n1 = frenos.toDoubleOrNull() ?: 0.0
    val n2 = motor.toDoubleOrNull() ?: 0.0
    val promedio = (n1 + n2) / 2
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Revisión técnica del vehículo", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = frenos,
            onValueChange = { frenos = it },
            label = { Text("Calificación de frenos") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = motor,
            onValueChange = { motor = it },
            label = { Text("Calificación de motor") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text("Promedio: %.2f".format(promedio))
        // Condicional simple: el texto y el color dependen del valor calculado
        Text(
            text  = if (promedio >= 7.0) "Apto para circular ✓" else "Requiere reparación ✗",
            color = if (promedio >= 7.0) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.error
        )
    }
}
