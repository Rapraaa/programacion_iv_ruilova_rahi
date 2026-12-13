package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ute.componentes.models.Cliente
import com.ute.componentes.models.clientesDeMuestra

// Modelo del destino de navegación
// Separar datos de presentación es buena práctica (SRP)
data class MpDestinoNav(
    val ruta:          String,
    val etiqueta:      String,
    val iconoActivo:   ImageVector,
    val iconoInactivo: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MpPaso05_NavBarScreen() {
    var destinoActual by remember { mutableStateOf("clientes") }
    var clientes     by remember { mutableStateOf(clientesDeMuestra) }

    val destinos = listOf(
        MpDestinoNav("clientes", "Clientes", Icons.Filled.People,       Icons.Outlined.People),
        MpDestinoNav("frecuentes", "Frecuentes", Icons.Filled.Favorite,     Icons.Outlined.FavoriteBorder),
        MpDestinoNav("perfil",    "Perfil",    Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Taller Ruilova", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        // ── NavigationBar ──────────────────────────────────────────────────
        bottomBar = {
            NavigationBar {
                destinos.forEach { destino ->
                    val seleccionado = destinoActual == destino.ruta
                    NavigationBarItem(
                        selected = seleccionado,
                        onClick  = { destinoActual = destino.ruta },
                        icon     = {
                            // Convención M3: relleno = activo, contorno = inactivo
                            Icon(
                                imageVector        = if (seleccionado) destino.iconoActivo
                                else destino.iconoInactivo,
                                contentDescription = destino.etiqueta
                            )
                        },
                        label = { Text(destino.etiqueta) }
                    )
                }
            }
        },

        floatingActionButton = {
            // FAB solo visible en la pestaña de clientes
            if (destinoActual == "clientes") {
                FloatingActionButton(onClick = { /* Paso 6 */ }) {
                    Icon(Icons.Default.PersonAdd, "Nuevo cliente")
                }
            }
        }

    ) { paddingValues ->
        // when actúa como router simple — en pág. 13 usaremos NavHost
        when (destinoActual) {
            "clientes" -> MpPantallaClientesContent(
                clientes  = clientes,
                onFrecuente = { id ->
                    clientes = clientes.map { c ->
                        if (c.id == id) c.copy(frecuente = !c.frecuente) else c
                    }
                },
                modifier   = Modifier.padding(paddingValues)
            )
            "frecuentes" -> MpPantallaFrecuentesContent(
                frecuentes = clientes.filter { it.frecuente },
                modifier  = Modifier.padding(paddingValues)
            )
            "perfil"    -> MpPantallaPerfilContent(
                modifier  = Modifier.padding(paddingValues)
            )
        }
    }
}

// ── Contenido de cada pestaña ────────────────────────────────────────────────

@Composable
private fun MpPantallaClientesContent(
    clientes:  List<Cliente>,
    onFrecuente: (Int) -> Unit,
    modifier:   Modifier = Modifier
) {
    LazyColumn(
        modifier            = modifier,
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(clientes, key = { it.id }) { cliente ->
            MpTarjetaCliente(
                cliente   = cliente,
                onFrecuente = { onFrecuente(cliente.id) }
            )
        }
        item { Spacer(Modifier.height(80.dp)) }
    }
}

@Composable
fun MpPantallaFrecuentesContent(
    frecuentes: List<Cliente>,
    modifier:  Modifier = Modifier
) {
    if (frecuentes.isEmpty()) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.FavoriteBorder, null,
                    Modifier.size(56.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                Text("Sin frecuentes aún",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Toca el corazón en un cliente",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    } else {
        LazyColumn(
            modifier            = modifier,
            contentPadding      = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(frecuentes, key = { it.id }) { cliente ->
                MpTarjetaCliente(cliente = cliente)
            }
        }
    }
}

@Composable
fun MpPantallaPerfilContent(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.AccountCircle, null, Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(12.dp))
            Text("Perfil del mecánico", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold)
            Text("Rahi Ruilova",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MpPaso05_Preview() {
    MaterialTheme { MpPaso05_NavBarScreen() }
}
