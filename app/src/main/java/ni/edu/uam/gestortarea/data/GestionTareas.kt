package ni.edu.uam.gestortarea.data

import ni.edu.uam.gestortarea.model.EstadoTarea
import ni.edu.uam.gestortarea.model.Tarea

class GestorTareas {

    private val tareas = mutableListOf<Tarea>()
    private var siguienteId = 1

    fun agregarTarea(titulo: String, descripcion: String = ""): Tarea? {
        if (titulo.isBlank()) return null

        val tarea = Tarea(
            id = siguienteId++,
            titulo = titulo.trim(),
            descripcion = descripcion.trim()
        )

        tareas.add(tarea)
        return tarea
    }

    fun obtenerTareas(): List<Tarea> {
        return tareas.toList()
    }

    fun eliminarTarea(id: Int): Boolean {
        return tareas.removeIf { it.id == id }
    }

    fun marcarTareaComoCompletada(id: Int): Boolean {
        val posicion = tareas.indexOfFirst { it.id == id }

        if (posicion == -1) return false

        tareas[posicion] = tareas[posicion].copy(
            estado = EstadoTarea.COMPLETADA
        )

        return true
    }

    fun obtenerTareasPendientes(): List<Tarea> {
        return tareas.filter { it.estado == EstadoTarea.PENDIENTE }
    }

    fun obtenerTareasCompletadas(): List<Tarea> {
        return tareas.filter { it.estado == EstadoTarea.COMPLETADA }
    }

    fun contarTareasPendientes(): Int {
        return obtenerTareasPendientes().size
    }

    fun ordenarAlfabeticamente(): List<Tarea> {
        return tareas.sortedBy { it.titulo.lowercase() }
    }

    fun porcentajeCompletadas(): Double {
        if (tareas.isEmpty()) return 0.0

        val completadas = obtenerTareasCompletadas().size
        return completadas * 100.0 / tareas.size
    }
}