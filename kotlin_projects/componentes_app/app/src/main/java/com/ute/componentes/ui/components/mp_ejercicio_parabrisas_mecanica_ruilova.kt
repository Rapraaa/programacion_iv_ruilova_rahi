package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Ejercicio: cálculo del área de un parabrisas (trapecio) mediante un botón

fun areaParabrisas(baseInferior: String, baseSuperior: String, altura: String): String {
    val bInferior = baseInferior.toDoubleOrNull()
    val bSuperior = baseSuperior.toDoubleOrNull()
    val h = altura.toDoubleOrNull()

    return if (bInferior != null && bSuperior != null && h != null &&
        bInferior > 0.0 && bSuperior > 0.0 && h > 0.0
    ) {
        // Fórmula del área del trapecio
        val area = ((bInferior + bSuperior) * h) / 2.0
        "Área del parabrisas: %.2f m²".format(area)
    } else {
        "Ingrese valores numéricos mayores que cero"
    }
}

@Composable
fun MpEjercicioParabrisas() {
    var baseInferior by remember { mutableStateOf("") }
    var baseSuperior by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Calculadora de área del parabrisas",
            style = MaterialTheme.typography.titleMedium
        )
        OutlinedTextField(
            value = baseInferior,
            onValueChange = { baseInferior = it },
            label = { Text("Base inferior (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = baseSuperior,
            onValueChange = { baseSuperior = it },
            label = { Text("Base superior (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                resultado = areaParabrisas(baseInferior, baseSuperior, altura)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular área")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = resultado,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
