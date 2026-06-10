package ni.edu.uam.gestortarea

import ni.edu.uam.gestortarea.data.GestorTareas
import ni.edu.uam.gestortarea.model.EstadoTarea
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GestorTareasTest {

    @Test
    fun agregarTarea_incrementaListaEnUno() {
        val gestor = GestorTareas()

        gestor.agregarTarea("Estudiar Kotlin")

        assertEquals(1, gestor.obtenerTareas().size)
    }

    @Test
    fun eliminarTarea_tareaDesapareceDeLaLista() {
        val gestor = GestorTareas()
        val tarea = gestor.agregarTarea("Hacer tarea")

        gestor.eliminarTarea(tarea!!.id)

        assertFalse(gestor.obtenerTareas().contains(tarea))
    }

    @Test
    fun completarTarea_estadoCambiaACompletada() {
        val gestor = GestorTareas()
        val tarea = gestor.agregarTarea("Leer documento")

        gestor.marcarTareaComoCompletada(tarea!!.id)

        val tareaActualizada = gestor.obtenerTareas().first()
        assertEquals(EstadoTarea.COMPLETADA, tareaActualizada.estado)
    }

    @Test
    fun contarTareasPendientes_retornaValorCorrecto() {
        val gestor = GestorTareas()

        val tarea1 = gestor.agregarTarea("Tarea 1")
        gestor.agregarTarea("Tarea 2")

        gestor.marcarTareaComoCompletada(tarea1!!.id)

        assertEquals(1, gestor.contarTareasPendientes())
    }

    @Test
    fun listaVacia_retornaCeroPendientes() {
        val gestor = GestorTareas()

        assertEquals(0, gestor.contarTareasPendientes())
    }
}