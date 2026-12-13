package com.ute.catalogo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ute.catalogo.model.Repuesto
import com.ute.catalogo.viewmodel.MpDetalleViewModel
import com.ute.catalogo.viewmodel.MpUiState

// MpPantallaDetalle: el NavHost llama a este composable con el id
// El viewModel() aquí crea el MpDetalleViewModel con SavedStateHandle automático
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MpPantallaDetalle(
    onVolver: () -> Unit = {},
    vm:       MpDetalleViewModel = viewModel()
) {
    val uiState by vm.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle de repuesto") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier         = Modifier.padding(paddingValues).fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (val estado = uiState) {
                is MpUiState.Loading -> CircularProgressIndicator()

                is MpUiState.Error -> Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.Error, null, Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.error)
                    Text(estado.message, color = MaterialTheme.colorScheme.error)
                    OutlinedButton(onClick = onVolver) { Text("Volver") }
                }

                is MpUiState.Success -> MpContenidoDetalle(
                    repuesto = estado.data,
                    onVolver = onVolver
                )
            }
        }
    }
}

@Composable
private fun MpContenidoDetalle(repuesto: Repuesto, onVolver: () -> Unit) {
    Column(
        modifier            = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Avatar grande con inicial
        Box(
            modifier         = Modifier
                .size(100.dp)
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                shape  = RoundedCornerShape(16.dp),
                color  = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxSize()
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        repuesto.nombre.first().uppercase(),
                        style      = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        color      = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        Text(
            repuesto.nombre,
            style      = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier   = Modifier.align(Alignment.CenterHorizontally)
        )

        HorizontalDivider()

        MpFilaDetalle("Categoría",  repuesto.categoria)
        MpFilaDetalle("Precio",     "$${"%.2f".format(repuesto.precio)}")
        MpFilaDetalle("Stock",      "${repuesto.stock} unidades")
        MpFilaDetalle("Estado",     if (repuesto.activo) "Activo ✓" else "Inactivo")

        Spacer(Modifier.height(8.dp))

        Button(
            onClick  = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(Icons.Default.ArrowBack, null)
            Spacer(Modifier.width(8.dp))
            Text("Volver a la lista")
        }
    }
}

@Composable
private fun MpFilaDetalle(etiqueta: String, valor: String) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor,
            style      = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold)
    }
}

// Preview independiente — usa id=1 de los datos de muestra
@Preview(showBackground = true)
@Composable
fun MpPaso04_Preview() {
    MaterialTheme {
        // No podemos previsualizar directamente MpPantallaDetalle porque necesita
        // SavedStateHandle — previewamos el contenido directamente
        MpContenidoDetalle(
            repuesto = com.ute.catalogo.model.repuestosDeMuestra.first(),
            onVolver = {}
        )
    }
}
