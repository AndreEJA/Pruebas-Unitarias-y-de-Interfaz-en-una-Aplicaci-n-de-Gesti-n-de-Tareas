package ni.edu.uam.gestortarea.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import ni.edu.uam.gestortarea.model.EstadoTarea
import ni.edu.uam.gestortarea.model.Tarea
import java.util.Locale

enum class FiltroTareas {
    TODAS,
    PENDIENTES,
    COMPLETADAS
}

@Composable
fun TareaScreen(
    modifier: Modifier = Modifier
) {
    var titulo by remember { mutableStateOf("") }
    var tareas by remember { mutableStateOf(listOf<Tarea>()) }
    var siguienteId by remember { mutableIntStateOf(1) }
    var filtro by remember { mutableStateOf(FiltroTareas.TODAS) }

    val pendientes = tareas.count { it.estado == EstadoTarea.PENDIENTE }

    val porcentajeCompletadas = if (tareas.isEmpty()) {
        0.0
    } else {
        tareas.count { it.estado == EstadoTarea.COMPLETADA } * 100.0 / tareas.size
    }

    val tareasFiltradas = when (filtro) {
        FiltroTareas.TODAS -> tareas
        FiltroTareas.PENDIENTES -> tareas.filter { it.estado == EstadoTarea.PENDIENTE }
        FiltroTareas.COMPLETADAS -> tareas.filter { it.estado == EstadoTarea.COMPLETADA }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Gestión de Tareas",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título de la tarea") },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("campoTitulo")
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                if (titulo.isNotBlank()) {
                    val nuevaTarea = Tarea(
                        id = siguienteId++,
                        titulo = titulo.trim()
                    )

                    tareas = tareas + nuevaTarea
                    titulo = ""
                }
            },
            modifier = Modifier.testTag("btnAgregar")
        ) {
            Text("Agregar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Pendientes: $pendientes",
            modifier = Modifier.testTag("textoPendientes")
        )

        Text(
            text = "Completadas: ${String.format(Locale.US, "%.0f", porcentajeCompletadas)}%",
            modifier = Modifier.testTag("textoPorcentaje")
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { filtro = FiltroTareas.TODAS },
                modifier = Modifier.testTag("btnTodas")
            ) {
                Text("Todas")
            }

            Button(
                onClick = { filtro = FiltroTareas.PENDIENTES },
                modifier = Modifier.testTag("btnPendientes")
            ) {
                Text("Pendientes")
            }

            Button(
                onClick = { filtro = FiltroTareas.COMPLETADAS },
                modifier = Modifier.testTag("btnCompletadas")
            ) {
                Text("Completadas")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                tareas = tareas.sortedBy { it.titulo.lowercase() }
            },
            modifier = Modifier.testTag("btnOrdenar")
        ) {
            Text("Ordenar A-Z")
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.testTag("listaTareas")
        ) {
            items(tareasFiltradas, key = { it.id }) { tarea ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(8.dp)
                    ) {
                        Checkbox(
                            checked = tarea.estado == EstadoTarea.COMPLETADA,
                            onCheckedChange = {
                                tareas = tareas.map {
                                    if (it.id == tarea.id) {
                                        it.copy(estado = EstadoTarea.COMPLETADA)
                                    } else {
                                        it
                                    }
                                }
                            },
                            modifier = Modifier.testTag("check_${tarea.id}")
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(text = tarea.titulo)

                            Text(
                                text = if (tarea.estado == EstadoTarea.COMPLETADA) {
                                    "Completada"
                                } else {
                                    "Pendiente"
                                }
                            )
                        }

                        Button(
                            onClick = {
                                tareas = tareas.filter { it.id != tarea.id }
                            },
                            modifier = Modifier.testTag("btnEliminar_${tarea.id}")
                        ) {
                            Text("Eliminar")
                        }
                    }
                }
            }
        }
    }
}