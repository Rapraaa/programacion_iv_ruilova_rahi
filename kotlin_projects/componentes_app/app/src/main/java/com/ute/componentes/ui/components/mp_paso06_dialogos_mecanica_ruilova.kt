package com.ute.componentes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.ute.componentes.models.Cliente
import com.ute.componentes.models.clientesDeMuestra

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MpPaso06_DialogosScreen() {
    var clientes        by remember { mutableStateOf(clientesDeMuestra) }
    var busqueda         by remember { mutableStateOf("") }
    var filtro           by remember { mutableStateOf("Todos") }
    var destinoActual    by remember { mutableStateOf("clientes") }

    // Estado de los diálogos — cada booleano controla visibilidad de un dialog
    var mostrarNuevo     by remember { mutableStateOf(false) }
    var clienteAEliminar by remember { mutableStateOf<Cliente?>(null) }

    // Snackbar: un String nullable — null = nada que mostrar
    var mensajeSnack     by remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    // LaunchedEffect: ejecuta el bloque cada vez que 'mensajeSnack' cambia
    // Es una coroutine — showSnackbar() suspende hasta que el snackbar desaparece
    LaunchedEffect(mensajeSnack) {
        mensajeSnack?.let {
            snackbarHostState.showSnackbar(it)
            mensajeSnack = null
        }
    }

    val clientesFiltrados = clientes
        .filter { c -> if (filtro == "Frecuentes") c.frecuente else true }
        .filter { c -> busqueda.isBlank() || c.nombre.contains(busqueda, ignoreCase = true) }

    val destinos = listOf(
        MpDestinoNav("clientes", "Clientes", Icons.Filled.People,       Icons.Outlined.People),
        MpDestinoNav("frecuentes", "Frecuentes", Icons.Filled.Favorite,     Icons.Outlined.FavoriteBorder),
        MpDestinoNav("perfil",    "Perfil",    Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Taller Ruilova (${clientes.size})", fontWeight = FontWeight.Bold)
                },
                actions = {
                    IconButton(onClick = {
                        filtro = if (filtro == "Frecuentes") "Todos" else "Frecuentes"
                    }) {
                        Icon(
                            imageVector = if (filtro == "Frecuentes")
                                Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Filtrar frecuentes",
                            tint = if (filtro == "Frecuentes")
                                MaterialTheme.colorScheme.error
                            else
                                MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                destinos.forEach { destino ->
                    val sel = destinoActual == destino.ruta
                    NavigationBarItem(
                        selected = sel,
                        onClick  = { destinoActual = destino.ruta },
                        icon     = {
                            Icon(if (sel) destino.iconoActivo else destino.iconoInactivo,
                                destino.etiqueta)
                        },
                        label = { Text(destino.etiqueta) }
                    )
                }
            }
        },
        floatingActionButton = {
            if (destinoActual == "clientes") {
                FloatingActionButton(onClick = { mostrarNuevo = true }) {
                    Icon(Icons.Default.PersonAdd, "Nuevo cliente")
                }
            }
        },
        // snackbarHost conecta el SnackbarHostState con el Scaffold
        snackbarHost = { SnackbarHost(snackbarHostState) }

    ) { paddingValues ->
        when (destinoActual) {
            "clientes" -> MpContenidoClientes(
                clientes    = clientesFiltrados,
                busqueda     = busqueda,
                filtro       = filtro,
                onBusqueda   = { busqueda = it },
                onFiltro     = { filtro = it },
                onFrecuente   = { id ->
                    clientes = clientes.map { c ->
                        if (c.id == id) c.copy(frecuente = !c.frecuente) else c
                    }
                },
                onLlamar     = { nombre -> mensajeSnack = "📞 Llamando a $nombre..." },
                onEliminar   = { cliente -> clienteAEliminar = cliente },
                modifier     = Modifier.padding(paddingValues)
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

    // ── Diálogo 1: Nuevo cliente (Dialog personalizado) ────────────────────
    // Usamos Dialog (no AlertDialog) para tener control total del contenido
    if (mostrarNuevo) {
        MpDialogNuevoCliente(
            onDismiss = { mostrarNuevo = false },
            onGuardar = { nuevo ->
                clientes    = clientes + nuevo
                mostrarNuevo = false
                mensajeSnack = "✅ ${nuevo.nombre} agregado"
            }
        )
    }

    // ── Diálogo 2: Confirmar eliminación (AlertDialog estándar) ─────────────
    // clienteAEliminar != null → mostrar dialog; null → ocultarlo
    clienteAEliminar?.let { cliente ->
        AlertDialog(
            onDismissRequest = { clienteAEliminar = null },
            icon    = {
                Icon(Icons.Default.Warning, null,
                    tint = MaterialTheme.colorScheme.error)
            },
            title   = { Text("Eliminar cliente") },
            text    = {
                Text("¿Seguro que quieres eliminar a ${cliente.nombre}? " +
                        "Esta acción no se puede deshacer.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        clientes         = clientes.filter { it.id != cliente.id }
                        mensajeSnack      = "🗑 ${cliente.nombre} eliminado"
                        clienteAEliminar = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Eliminar") }
            },
            dismissButton = {
                OutlinedButton(onClick = { clienteAEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

// ── Contenido de la pestaña Clientes ───────────────────────────────────────

@Composable
private fun MpContenidoClientes(
    clientes:  List<Cliente>,
    busqueda:   String,
    filtro:     String,
    onBusqueda: (String) -> Unit,
    onFiltro:   (String) -> Unit,
    onFrecuente: (Int) -> Unit,
    onLlamar:   (String) -> Unit,
    onEliminar: (Cliente) -> Unit,
    modifier:   Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        OutlinedTextField(
            value         = busqueda,
            onValueChange = onBusqueda,
            placeholder   = { Text("Buscar cliente...") },
            leadingIcon   = { Icon(Icons.Default.Search, null) },
            trailingIcon  = {
                if (busqueda.isNotEmpty())
                    IconButton(onClick = { onBusqueda("") }) {
                        Icon(Icons.Default.Clear, "Limpiar")
                    }
            },
            singleLine = true,
            modifier   = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding        = PaddingValues(horizontal = 16.dp)
        ) {
            items(listOf("Todos", "Frecuentes")) { opcion ->
                FilterChip(
                    selected    = filtro == opcion,
                    onClick     = { onFiltro(opcion) },
                    label       = { Text(opcion) },
                    leadingIcon = if (filtro == opcion) {{
                        Icon(Icons.Default.Check, null,
                            Modifier.size(FilterChipDefaults.IconSize))
                    }} else null
                )
            }
        }

        Spacer(Modifier.height(4.dp))

        if (clientes.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.SearchOff, null, Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Text("Sin resultados",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        } else {
            LazyColumn(
                contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text("${clientes.size} cliente(s)",
                        style    = MaterialTheme.typography.labelSmall,
                        color    = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 4.dp))
                }
                items(clientes, key = { it.id }) { cliente ->
                    // MpTarjetaCliente ahora con TODOS los callbacks conectados
                    MpTarjetaClienteCompleta(
                        cliente   = cliente,
                        onFrecuente = { onFrecuente(cliente.id) },
                        onLlamar   = { onLlamar(cliente.nombre) },
                        onEliminar = { onEliminar(cliente) }
                    )
                }
                item { Spacer(Modifier.height(100.dp)) }
            }
        }
    }
}

// MpTarjetaCliente extendida con botón de eliminar
@Composable
private fun MpTarjetaClienteCompleta(
    cliente:  Cliente,
    onFrecuente: () -> Unit,
    onLlamar:  () -> Unit,
    onEliminar: () -> Unit
) {
    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier          = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    cliente.nombre.first().uppercase(),
                    style      = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color      = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(cliente.nombre, fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.titleSmall)
                Text(cliente.vehiculo,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(cliente.telefono,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            IconButton(onClick = onFrecuente) {
                Icon(
                    if (cliente.frecuente) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    null,
                    tint = if (cliente.frecuente) MaterialTheme.colorScheme.error
                    else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onLlamar) {
                Icon(Icons.Default.Phone, null,
                    tint = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onEliminar) {
                Icon(Icons.Default.Delete, null,
                    tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}

// ── Diálogo personalizado: formulario de nuevo cliente ──────────────────────
@Composable
private fun MpDialogNuevoCliente(
    onDismiss: () -> Unit,
    onGuardar: (Cliente) -> Unit
) {
    var nombre   by remember { mutableStateOf("") }
    var vehiculo    by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    val nombreValido   = nombre.trim().length >= 2
    val vehiculoValido    = vehiculo.trim().length >= 3
    val telefonoValido = telefono.length >= 7
    val valido         = nombreValido && vehiculoValido && telefonoValido

    // Dialog (no AlertDialog) → contenido completamente personalizado
    Dialog(onDismissRequest = onDismiss) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier            = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Nuevo cliente",
                    style      = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold)

                OutlinedTextField(
                    value           = nombre,
                    onValueChange   = { nombre = it },
                    label           = { Text("Nombre") },
                    leadingIcon     = { Icon(Icons.Default.Person, null) },
                    isError         = nombre.isNotEmpty() && !nombreValido,
                    singleLine      = true,
                    modifier        = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                )

                OutlinedTextField(
                    value           = vehiculo,
                    onValueChange   = { vehiculo = it },
                    label           = { Text("Vehículo") },
                    leadingIcon     = { Icon(Icons.Default.DirectionsCar, null) },
                    isError         = vehiculo.isNotEmpty() && !vehiculoValido,
                    singleLine      = true,
                    modifier        = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction    = ImeAction.Next
                    )
                )

                OutlinedTextField(
                    value           = telefono,
                    onValueChange   = { telefono = it },
                    label           = { Text("Teléfono") },
                    leadingIcon     = { Icon(Icons.Default.Phone, null) },
                    isError         = telefono.isNotEmpty() && !telefonoValido,
                    singleLine      = true,
                    modifier        = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone,
                        imeAction    = ImeAction.Done
                    )
                )

                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onDismiss) { Text("Cancelar") }
                    Spacer(Modifier.width(8.dp))
                    Button(
                        onClick  = {
                            onGuardar(
                                Cliente(
                                    id       = System.currentTimeMillis().toInt(),
                                    nombre   = nombre.trim(),
                                    vehiculo    = vehiculo.trim(),
                                    telefono = telefono.trim()
                                )
                            )
                        },
                        enabled  = valido
                    ) { Text("Guardar") }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MpPaso06_Preview() {
    MaterialTheme { MpPaso06_DialogosScreen() }
}
